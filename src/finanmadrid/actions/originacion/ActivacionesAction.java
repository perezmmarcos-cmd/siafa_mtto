package finanmadrid.actions.originacion;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.fmm.archivos.ArchivoException;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.constantes.AperturaConstantes.NivelesVentas;
import finanmadrid.dominio.activacion.ActivacionesManejador;
import finanmadrid.dominio.archivos.ArchivoConstantes.Archivos;
import finanmadrid.dominio.comercial.EstructuraVentasService;
import finanmadrid.dominio.originacion.PagoOperacionesService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.originacion.ActivacionesForm;
import finanmadrid.persistencia.pojo.SqlFormatoPago;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class ActivacionesAction extends MenuSiafaAction {
	
	private static final Log log = LogFactory.getLog(ActivacionesAction.class);
	
	private PagoOperacionesService pagoOperacionesManejador; 
	private ActivacionesManejador  activacionesManejador;
	private EstructuraVentasService estructuraVentasManejador;

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.MenuSiafaAction#guardar(org.apache.struts.action.ActionMapping, org.apache.struts.action.ActionForm, javax.servlet.http.HttpServletRequest, javax.servlet.http.HttpServletResponse)
	 */
	@Override
	protected void guardar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException {
		ActivacionesForm forma = (ActivacionesForm) form;
		log.debug("Activando operacion...");
		activacionesManejador.ejecutarActivacionOperacion(forma.getIdOper(), forma.getIdUsr());
	}
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.MenuSiafaAction#consultar(org.apache.struts.action.ActionMapping, org.apache.struts.action.ActionForm, javax.servlet.http.HttpServletRequest, javax.servlet.http.HttpServletResponse)
	 */
	@Override
	protected void consultar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException {
		log.debug("Consultando operaciones pagadas...");
		ActivacionesForm forma = (ActivacionesForm) form;
		forma.setOperacionesPagadasList(pagoOperacionesManejador.consultaOperacionesPagadas(forma.getContrato(),forma.getCliente(), forma.getIdOficina()));
		
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.MenuSiafaAction#generarArchivo(org.apache.struts.action.ActionMapping, org.apache.struts.action.ActionForm, javax.servlet.http.HttpServletRequest, javax.servlet.http.HttpServletResponse)
	 */
	@Override
	protected void generarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException, ArchivoException {
		log.debug("Exportando reporte a excel...");
		ActivacionesForm forma = (ActivacionesForm) form;
		
		List<SqlFormatoPago> operacionesPagadasList = pagoOperacionesManejador.consultaOperacionesPagadas(forma.getContrato(), forma.getCliente(), forma.getIdOficina());
		generadorExcel.generarArchivo(Archivos.PENDIENTES_TESORERIA, response, operacionesPagadasList);
		
		forma.setForward(null);
		
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.MenuSiafaAction#obtenerDatosInicilizacionPantalla(finanmadrid.forms.BaseForm, javax.servlet.http.HttpServletRequest)
	 */
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		ActivacionesForm forma = (ActivacionesForm) form;
		
		List<SqlFormatoPago> operacionesPagadasList = pagoOperacionesManejador.consultaOperacionesPagadas(forma.getContrato(), forma.getCliente(), forma.getIdOficina());
		forma.setOperacionesPagadasList(operacionesPagadasList);
		forma.setOficinasList(estructuraVentasManejador.consultarCatalogoNivel(NivelesVentas.OFICINA));
	}


	
	public void setPagoOperacionesManejador(PagoOperacionesService pagoOperacionesManejador) {
		this.pagoOperacionesManejador = pagoOperacionesManejador;
	}

	public void setActivacionesManejador(ActivacionesManejador activacionesManejador) {
		this.activacionesManejador = activacionesManejador;
	}

	public void setEstructuraVentasManejador(EstructuraVentasService estructuraVentasManejador) {
		this.estructuraVentasManejador = estructuraVentasManejador;
	}

}
