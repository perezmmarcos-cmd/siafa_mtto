package finanmadrid.actions.reportes.finanzas;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.action.ActionMessage;
import org.fmm.archivos.ArchivoException;
import org.fmm.logger.impl.Log;
import org.fmm.logger.impl.LogFactory;
import org.hibernate.criterion.Order;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.dominio.archivos.ArchivoConstantes.Archivos;
import finanmadrid.dominio.reportes.finanzas.FahService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.reportes.finanzas.FahForm;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.CatProcesos;
import finanmadrid.persistencia.pojo.CatTransacciones;
import finanmadrid.persistencia.pojo.reportes.transacciones.SqlFah;

/**
 * Generador de archivo transaccional formato FAH 
 * 
 * Responsable: Administracion y Finanzas 
 * 
 * @author AMARROQUIN
 *
 */
@SuppressWarnings("unchecked")
public class FahAction extends MenuSiafaAction {
	private static Log log = LogFactory.getInstance(FahAction.class);
	private FahService fahManejador;
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.MenuSiafaAction#generarArchivo(org.apache.struts.action.ActionMapping, org.apache.struts.action.ActionForm, javax.servlet.http.HttpServletRequest, javax.servlet.http.HttpServletResponse)
	 */
	@Override
	public void generarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException, ArchivoException {
		FahForm forma = (FahForm) form;
		
		if("FAHEnviarTxt".equals(forma.getSubOp())) {
			String nombreArchivo = fahManejador.enviarArchivoTransaccional(forma.getCboPeriodo(), forma.getCboProceso(), forma.getCboTransaccion(), forma.getContrato());
			forma.getMensajes().add(ActionErrors.GLOBAL_MESSAGE, new ActionMessage("exito.enviado",nombreArchivo));
		
		} else if("FAHGenerarExcel".equals(forma.getSubOp())) {
			List<SqlFah> contenidoList = fahManejador.consultarArchivoTransaccional(forma.getCboPeriodo(), forma.getCboProceso(), forma.getCboTransaccion(), forma.getContrato());
			generadorExcel.generarArchivo(Archivos.FAH, response, contenidoList);
			forma.setForward(null);
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.reportes.ReportesSiafaAction#obtenerDatosInicilizacionPantalla(finanmadrid.forms.reportes.ReportesSiafaForm, javax.servlet.http.HttpServletRequest)
	 */
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		FahForm forma = (FahForm) form;
		
		List<CatPeriodosContables> periodosContables = (List<CatPeriodosContables>) getCatalogosService().findCatalog(CatPeriodosContables.class, Order.desc("periodo"));
		forma.setPeriodosContables(periodosContables);
		
		List<CatProcesos> procesosList = (List<CatProcesos>) getCatalogosService().findCatalog(CatProcesos.class, Order.asc("descripcion"), false, "idProceso", 5L, 11L, 9L);
		forma.setProcesosList(procesosList);
		if (forma.getCboProceso() != null){
			forma.setLstTransaccion((List<ClaveDescripcion>) getCatalogosService().getCatalogoComoClaveDescripcion(CatTransacciones.class, "idTransaccion", "descripcion", true, "catProcesos.idProceso", forma.getCboProceso()));	
		}
		
		
	}

	public void setFahManejador(FahService fahManejador) {
		this.fahManejador = fahManejador;
	}

}
