package finanmadrid.dominio.pld;

import java.util.Date;
import java.util.List;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.SqlRptAdminConfid;

public interface ReporteConfidencialService {

	/**
	 * 
	 * @param tipoReporte
	 * @param numeroContrato
	 * @param idProsOper
	 * @param inusualidadPrincipal
	 * @param descripcion
	 * @throws FinanMadridException
	 */
	public void guardarReporteConfidencial(Long tipoReporte, String numeroContrato, Long idProsOper, Long inusualidadPrincipal, String descripcion)throws FinanMadridException;
	/**
	 * 
	 * @param numeroReporte
	 * @param fechaInicial
	 * @param fechaFinal
	 * @param tipoReporte
	 * @param estatus
	 * @return
	 * @throws FinanMadridException
	 */
	public List <SqlRptAdminConfid> consultarReporteConfidAdmin(Long numeroReporte, Date fechaInicial, Date fechaFinal, Long tipoReporte, Long estatus)throws FinanMadridException;
	/**
	 * 
	 * @param idBitacoraConf
	 * @param idEstatus
	 * @param dictamenFinal
	 * @throws FinanMadridException
	 */
	public void guardarDictamen(Long idBitacoraConf, Long idEstatus, String dictamenFinal, String usuario, Date fechaDictamen)throws FinanMadridException;
	
	/**
	 * 	
	 * @return
	 * @throws FinanMadridException
	 */
	public String consultarTitularCorreosAlerta()throws FinanMadridException;
	
	/**
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
	public String [] consultarCopiaCorreosAlerta()throws FinanMadridException;
	
	
	
	
}
