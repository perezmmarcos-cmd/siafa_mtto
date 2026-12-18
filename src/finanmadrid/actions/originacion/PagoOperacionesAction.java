package finanmadrid.actions.originacion;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.fmm.archivos.ArchivoException;
import org.fmm.parametros.ParametrosSistema;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.constantes.AperturaConstantes.NivelesVentas;
import finanmadrid.dominio.archivos.ArchivoConstantes.Archivos;
import finanmadrid.dominio.comercial.EstructuraVentasService;
import finanmadrid.dominio.originacion.PagoOperacionesService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.originacion.PagoOperacionesForm;
import finanmadrid.persistencia.pojo.SqlFormatoPago;

/**
 * Controlador (MVC) direcciona requests de Pago de operaciones en modulo de originación 
 *  
 * @author AMARROQUIN
 *
 *
 */
public class PagoOperacionesAction extends MenuSiafaAction {
	private static final Log log = LogFactory.getLog(PagoOperacionesAction.class);
	
	private PagoOperacionesService pagoOperacionesManejador;  
	private EstructuraVentasService estructuraVentasManejador;
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.MenuSiafaAction#consultar(org.apache.struts.action.ActionMapping, org.apache.struts.action.ActionForm, javax.servlet.http.HttpServletRequest, javax.servlet.http.HttpServletResponse)
	 */
	@Override
	protected void consultar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException {
		
		log.debug("Exportando reporte a excel...");
		PagoOperacionesForm forma = (PagoOperacionesForm) form;
		forma.setOperacionesPendientesList(pagoOperacionesManejador.consultaOperacionesPendientes(forma.getContrato(),forma.getCliente(), forma.getIdOficina()));
		
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.MenuSiafaAction#generarArchivo(org.apache.struts.action.ActionMapping, org.apache.struts.action.ActionForm, javax.servlet.http.HttpServletRequest, javax.servlet.http.HttpServletResponse)
	 */
	@Override
	protected void generarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException, ArchivoException {
		
		PagoOperacionesForm forma = (PagoOperacionesForm) form;
		if ("Exportar".equals(forma.getSubOp())) {
			log.debug("Exportando reporte a excel...");
			
			List<SqlFormatoPago> list = pagoOperacionesManejador.consultaOperacionesPendientes(forma.getContrato(), forma.getCliente(), forma.getIdOficina());
			generadorExcel.generarArchivo(Archivos.PENDIENTES_TESORERIA, response, list);
			forma.setForward(null);
			
		} else if ("Enviar".equals(forma.getSubOp())) {
			log.debug("Enviando layouts de pago a angecias a carpeta compartida...");
			
			
			if("1".equals(forma.getRadBanco())) {
				pagoOperacionesManejador.generarLayoutPagoCibInterbancario(forma.getSolicitudesArray());
			}else {
				pagoOperacionesManejador.generarLayoutPagoBancomer(forma.getSolicitudesArray());
				pagoOperacionesManejador.generarLayoutPagoInterbancario(forma.getSolicitudesArray());
			}
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.MenuSiafaAction#obtenerDatosInicilizacionPantalla(finanmadrid.forms.BaseForm, javax.servlet.http.HttpServletRequest)
	 */
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		PagoOperacionesForm forma = (PagoOperacionesForm) form;
		
		forma.setOperacionesPendientesList(pagoOperacionesManejador.consultaOperacionesPendientes(forma.getContrato(),forma.getCliente(), forma.getIdOficina()));
		forma.setOficinasList(estructuraVentasManejador.consultarCatalogoNivel(NivelesVentas.OFICINA));
		
		String param = ParametrosSistema.obtenerValor("LAYOUT_CIBANCO_ACT");
		if(param!=null && !param.isEmpty()) {
			if("ACTIVO".equals(param)) {
				forma.setRadBanco("1");	
			}else {
				forma.setRadBanco("2");
			}
		}else {
			forma.setRadBanco("2");
		}
	}

	
	public void setPagoOperacionesManejador(PagoOperacionesService pagoOperacionesManejador) {
		this.pagoOperacionesManejador = pagoOperacionesManejador;
	}

	public void setEstructuraVentasManejador(EstructuraVentasService estructuraVentasManejador) {
		this.estructuraVentasManejador = estructuraVentasManejador;
	}
	

	
}
