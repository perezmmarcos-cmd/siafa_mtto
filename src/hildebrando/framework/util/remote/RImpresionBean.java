package hildebrando.framework.util.remote;

import hildebrando.framework.util.FechaUtil;

import java.util.Date;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.activacion.ImpresionService;
import finanmadrid.exceptions.ValidationException;

/**
 * Validaciones al front del impresion de contrato mediante llamadas remotas vía DWR (AJAX)
 * 
 * @author AMARROQUIN
 * @since 20190213
 *
 */
public class RImpresionBean {
	private static Log log =  LogFactory.getLog(RImpresionBean.class);
	
	private ImpresionService impresionManejador;  


	/**
	 * Valida estatus permitidos para realizar la impresión del contrato
	 * 
	 */
	public String  validarEstatus(Long idProsOper) {
		log.debug("Validando estatus permitido para relizar impresión de contrato...");
		String mensaje = "";
		try {
			impresionManejador.validarEstatus(idProsOper);
		} catch (ValidationException e) {
			mensaje = e.getArgs()[0];
		} catch (Exception e) {
			e.printStackTrace();
		}
		return mensaje;
	}
	
	/**
	 * Valida rango permitido para asignación de fecha firma
	 * 
	 * @param date
	 * @return
	 */
	public String validarRangoFechaFirma(String dateString) {
		log.debug("Validando rango permitido para asignación de fecha firma...");
		String mensaje = "";
		try {
			Date date = Parser.mkDate(dateString);
			impresionManejador.validarRangoFechaFirma(date);
		} catch (ValidationException e) {
			mensaje = e.getArgs()[0];
		} catch (Exception e) {
			e.printStackTrace();
		}
		return mensaje;
	}
	
	
	public String validarRangoFechaFirmaImpresion(String dateString) {
		log.debug("Validando rango permitido para asignación de fecha firma...");
		String mensaje = "";
		try {
			Date date = Parser.mkDate(dateString);
			mensaje = impresionManejador.validarRangoFechaFirmaImpresion(date);
		} catch (ValidationException e) {
			mensaje = e.getArgs()[0];
		} catch (Exception e) {
			e.printStackTrace();
		}
		return mensaje;
	}
	
	public void setImpresionManejador(ImpresionService impresionManejador) {
		this.impresionManejador = impresionManejador;
	}

	
}
