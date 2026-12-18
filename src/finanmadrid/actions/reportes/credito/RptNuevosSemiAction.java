package finanmadrid.actions.reportes.credito;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.fmm.archivos.ArchivoException;
import org.hibernate.criterion.Order;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.constantes.ReportesConstantes.RptUniverso;
import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.dominio.archivos.ArchivoConstantes.Archivos;
import finanmadrid.dominio.reportes.credito.ReporteCarterasService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.reportes.credito.RptNuevosSeminuevosForm;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.reportes.RptNuevosSeminuevos;

/**
 * Controlador de pantalla "Reporte Nuevos y Seminuevos"
 * 
 * Responsable: Credito 
 * 
 * @author AMARROQUIN
 *
 */
public class RptNuevosSemiAction extends MenuSiafaAction {
	
	private ReporteCarterasService reporteCarterasManejador;
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.MenuSiafaAction#generarArchivo(org.apache.struts.action.ActionMapping, org.apache.struts.action.ActionForm, javax.servlet.http.HttpServletRequest, javax.servlet.http.HttpServletResponse)
	 */
	@Override
	public void generarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException, ArchivoException {
		RptNuevosSeminuevosForm forma = (RptNuevosSeminuevosForm) form;
		
		Propietario propietario = Propietario.getById(forma.getPropietario());
		RptUniverso universo = RptUniverso.getByClave(forma.getCboUniverso());
		List<RptNuevosSeminuevos> contenidoList = reporteCarterasManejador.consultarNuevosSeminuevos(propietario, forma.getCboPeriodo(), universo);
		
		if (contenidoList.isEmpty()) {
			throw new ValidationException("msg.rpt.noRegistros");
		}
		
		generadorExcel.generarArchivo(Archivos.NUEVOS_SEMI,response, contenidoList);
	}
	

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.reportes.ReportesSiafaAction#obtenerDatosInicilizacionPantalla(finanmadrid.forms.reportes.ReportesSiafaForm, javax.servlet.http.HttpServletRequest)
	 */
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		RptNuevosSeminuevosForm forma = (RptNuevosSeminuevosForm) form;
		for (Propietario propietario : Propietario.values()) {
			forma.getLstPropietarios().add(new ClaveDescripcion(propietario.getId(),propietario.name()));
		}	
		forma.setLstPeriodos((List<ClaveDescripcion>) getCatalogosService().getCatalogoComoClaveDescripcion(CatPeriodosContables.class, "idPeriodo", "periodo", Order.desc("idPeriodo")));
		
		for (RptUniverso universo : RptUniverso.values()) {
			forma.getUniversoList().add(new ClaveDescripcion(universo.getClave(),universo.getDescripcion()));
		}
	}
	

	public void setReporteCarterasManejador(ReporteCarterasService reporteCarterasManejador) {
		this.reporteCarterasManejador = reporteCarterasManejador;
	}

}
