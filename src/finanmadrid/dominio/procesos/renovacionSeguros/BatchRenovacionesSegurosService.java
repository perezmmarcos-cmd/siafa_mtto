package finanmadrid.dominio.procesos.renovacionSeguros;

import java.io.InputStream;
import java.util.List;

import finanmadrid.beans.procesos.renovacionesSeguros.RenovacionesSegurosBean;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.pojo.FmatfTBitAmortizaModifica;
import finanmadrid.persistencia.pojo.seguros.FmatfTPolizaSeguros;
import finanmadrid.persistencia.pojo.seguros.FmatfTRelAmortizaSeguro;

/**
 * 
 * @author DHERNANDEZ
 * @author MCHAVEZ
 * @author AMARROQUIN
 *
 */
public interface BatchRenovacionesSegurosService {

	/**
	 * Carga un lote de seguros para su renovación 
	 * 
	 * @param nombreArchivo
	 * @param contenido
	 * @param idUsuario
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	public void cargaRenovacionesSeguros(String nombreArchivo, InputStream contenido, Long idUsuario) throws FinanMadridException, ValidationException;

	/**
	 * Carga un lote de seguros para su renovación de manera retroactiva (dada una fecha) 
	 * 
	 * @param nombreArchivo
	 * @param contenido
	 * @param idUsuario
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	public void cargaRenovacionesSegurosRetroactivo(String nombreArchivo, InputStream contenido, Long idUsuario, String fechaRetro) throws FinanMadridException, ValidationException;
	
	/**
	 * Carga un lote de avisos de seguros para su renovación 
	 * 
	 * @param nombreArchivo
	 * @param contenido
	 * @param idUsuario
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	public void cargaAvisoRenovacionesSeguros(String nombreArchivo, InputStream contenido, Long idUsuario) throws FinanMadridException, ValidationException;
	
	/**
	 * Carga Incremento Retroactivo 
	 * 
	 * @param renovacionSeguroBean
	 * @param idUsuario
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	public void cargaRenovacionSeguroRetroactivo(RenovacionesSegurosBean renovacionesSegurosBean, Long idUsuario, Long recibo, String fechaAplicacion, String archivo) throws FinanMadridException, ValidationException;
	
	/**
	 * Carga Bitacora Retroactivo 
	 * 
	 * @param contrato
	 * @param idUsuario
	 * @throws FinanMadridException
	 */
	public void cargaBitacoraRetroactivo(Long idUsuario, Long recibo, String contrato, String fechaAplicacion, String mensAnt, String mensAct, String plazoAnt, String plazoAct) throws FinanMadridException;
	
	/**
	 * Carga Bitacora Retroactivo 
	 * 
	 * @param contrato
	 * @throws ValidationException
	 */
	public List<FmatfTBitAmortizaModifica> consultaBitacoraRetroactivo(String contrato) throws FinanMadridException;

	/**
	 * Consulta Poliza Seguros 
	 * 
	 * @param contrato
	 * @throws ValidationException
	 */
	public List<FmatfTPolizaSeguros> consultaPolizaSeguros(String contrato)	throws FinanMadridException;

	/**
	 * Actualiza Estatus Poliza Seguros 
	 * 
	 * @param idPolizaSeguro
	 * @param idCatEstatusPoliza
	 * @throws ValidationException
	 */
	public void actualizaEstatusPoliza(Long idPolizaSeguro, Long idCatEstatusPoliza) throws FinanMadridException;
	
	/**
	 * Inserta Recibo Poliza 
	 * 
	 * @param idOper
	 * @param numeroRecibo
	 * @param idPolizaSeguros
	 * @throws ValidationException
	 */
	public void insertaReciboPoliza(String idOper, Long numeroRecibo, Long idPolizaSeguros) throws FinanMadridException;
	
	/**
	 * Consulta Rel Amortiza Seguros 
	 * 
	 * @param contrato
	 * @throws ValidationException
	 */
	public List<FmatfTRelAmortizaSeguro> consultaReciboPolizas(String contrato) throws FinanMadridException;

	/**
	 * Actualiza Bitacora 
	 * 
	 * @param txtIdBit
	 * @param txtMensAnt
	 * @param txtMensAct
	 * @param txtPlazoAnt
	 * @param txtPlazoAct
	 * @throws FinanMadridException
	 */
	public void actualizaBitacora(String txtIdBit, String txtMensAnt, String txtMensAct, String txtPlazoAnt, String txtPlazoAct, String txtRecibo) throws FinanMadridException;
	
	
	public void eliminaRenglonBitacora(Long idBitacora) throws FinanMadridException;
	
}
