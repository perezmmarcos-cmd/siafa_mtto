package finanmadrid.dominio.contabilidad;

import java.util.List;

import finanmadrid.beans.procesos.conta.reporte.ContableRptBean;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.ext.pojo.VwLayoutContables;
import finanmadrid.persistencia.pojo.FmatfTSCI;
import finanmadrid.persistencia.pojo.SqlConsultaMapeoFallido;
import finanmadrid.persistencia.pojo.SqlLayoutContablesSci;

/**
 * 
 * @author amarroqu
 * 
 */
public interface ExtraccionContableService {

	/**
	 * 
	 * @param conta
	 * @return
	 * @throws FinanMadridException
	 */
	public String mkRegister(VwLayoutContables conta) throws FinanMadridException;

	/**
	 * 
	 * @param idPropietario
	 * @param bean
	 * @param tipoPersona
	 * @param relacionAsientosConSci
	 * @param datosXcliente
	 * @param tipoCartera
	 * @return
	 * @throws FinanMadridException
	 */
	public List<VwLayoutContables> queryLayoutContable(Long[] idPropietario,ContableRptBean bean, final Long tipoPersona,boolean relacionAsientosConSci ,boolean datosXcliente, Long tipoCartera)  throws FinanMadridException;

	/**
	 * 
	 * @param idPropietario
	 * @param bean
	 * @param tipoPersona
	 * @param tipoCartera
	 * @return
	 * @throws FinanMadridException
	 */
	public List<VwLayoutContables> queryLayoutContableTXT(Long[] idPropietario,ContableRptBean bean, Long tipoPersona, Long tipoCartera)  throws FinanMadridException;
	
	/**
	 * 
	 * @param conta
	 * @param length
	 * @return
	 * @throws FinanMadridException
	 */
	public String mkRFC(VwLayoutContables conta, int length) throws FinanMadridException;

	/**
	 * 
	 * @param conta
	 * @param length
	 * @return
	 * @throws FinanMadridException
	 */
	public String mkDescConta(VwLayoutContables conta, int length) throws FinanMadridException;

	
	/**
	 * genera el layout del sci
	 * @param conta
	 * @param idPeriodoPoliza
	 * @param consecutivoRenglon
	 * @return
	 * @throws FinanMadridException
	 */
	public StringBuilder cargarArchivoSCI(List<VwLayoutContables> lstactividades, Long idPeriodoPoliza, String fechaPeriodoContable) throws FinanMadridException;

	/**
	 * guarda el registro por generacion de archivo
	 * @param fmatfTSCI
	 * @throws FinanMadridException
	 */
	public void guardarPeriodoXpoliza(FmatfTSCI fmatfTSCI)throws FinanMadridException;
	
	/**
	 * guarda el estatus de envio a 'S', confirmando que el archivo se genero
	 * @param fmatfTSCI
	 * @throws FinanMadridException
	 */
	public void guardarEstatusEnviado(FmatfTSCI fmatfTSCI)throws FinanMadridException;
	
	/**
	 * determina el numero de rows que se obtendrán para realizar un batch de informacion sin inconvenientes con el heap de jvm
	 * @param bean
	 * @param tipoPersona
	 * @throws FinanMadridException
	 */
	public void paginadorBitacoraContabilidad(Long[] idPropietario,ContableRptBean bean, Long tipoPersona, Long tipoCartera)throws FinanMadridException;
	
	
	/**
	 * guarda la transacción correspondiente al indice de bitacora SCI con la tabla de asientos contables
	 * @param layoutContablesSci
	 * @param idBitacora
	 * @throws FinanMadridException
	 */
	public void guardarBitacoraContabilidad(List<SqlLayoutContablesSci> layoutContablesSci,Long idBitacora)throws FinanMadridException;
	
	
	/**
	 * proporciona los indices que se guardaran en la tabla relacional del asiento contable y el periodo del SCI
	 * @param bean
	 * @param tipoPersona
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlLayoutContablesSci> obtenerAsientoContable(Long[] idPropietario,ContableRptBean bean, Long tipoPersona, Long tipoCartera)throws FinanMadridException;

	
	/**
	 * Obtiene mapeo de las cuentas de finanmadrid a las cuentas comerciales y consumo de sci
	 * @param idCuenta
	 * @param cartera
	 * @param estatus
	 * @return
	 * @throws FinanMadridException
	 */
	public String obtenerMapeoXcuenta(Long idCuenta, String cartera, Long estatus)throws FinanMadridException;

	public String obtenerMapeoXcuenta2(Long idCuenta, Long idTipoCartera, Long idEstatusCartera) throws FinanMadridException;
	
	/**
	 * 
	 * @param lstactividades
	 * @param idPeriodoPoliza
	 * @param fechaPeriodoContable
	 * @return
	 * @throws FinanMadridException
	 */
	public String cargarArchivoSCIPrueba(VwLayoutContables conta, Long idPeriodoPoliza, Long consecutivoRenglon, String fechaPeriodoContable) throws FinanMadridException ;

	/**
	 * 
	 * @param conta
	 * @param idPeriodoPoliza
	 * @param consecutivoRenglon
	 * @param fechaPeriodoContable
	 * @return
	 * @throws FinanMadridException
	 */
	public String cargarArchivoSCIPruebaMapeado(SqlConsultaMapeoFallido conta, Long idPeriodoPoliza, Long consecutivoRenglon, String fechaPeriodoContable, Long conteoTreceElementos) throws FinanMadridException;
	
	/**
	 * 
	 * @param agente
	 * @return
	 * @throws FinanMadridException
	 */
	public String formatAgente(String agente) throws FinanMadridException;
	//public List<SqlLayoutContablesSci> queryLayoutContableXTrans(Long[] idPropietario,ContableRptBean bean, Long tipoPersona,boolean relacionAsientosConSci ,boolean datosXcliente, Long tipoCartera)  throws FinanMadridException ;

	public Long obtenerMapeoXcuenta3(Long idCuenta, Long idTipoCartera, Long idEstatusCartera) throws FinanMadridException ;
	/**
	 * 
	 * @param idPropietario
	 * @param bean
	 * @param tipoPersona
	 * @param relacionAsientosConSci
	 * @param datosXcliente
	 * @param tipoCartera
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlConsultaMapeoFallido> queryLayoutContableMapeo(Long[] idPropietario,ContableRptBean bean, final Long tipoPersona,boolean relacionAsientosConSci ,boolean datosXcliente, Long tipoCartera)  throws FinanMadridException;
	/**
	 * 
	 * @param lstactividades
	 * @param idPeriodoPoliza
	 * @param fechaPeriodoContable
	 * @return
	 * @throws FinanMadridException
	 */
	public StringBuilder cargarArchivoMapeadoSCI(List<SqlConsultaMapeoFallido> lstactividades, Long idPeriodoPoliza,String fechaPeriodoContable) throws FinanMadridException;



	/**
	 * 
	 * @param conta
	 * @param idPeriodoPoliza
	 * @param consecutivoRenglon
	 * @param fechaPeriodoContable
	 * @param conteoTreceElementos
	 * @return
	 * @throws FinanMadridException
	 */
	public String cargarArchivoSCIPruebaMapeadoParaCsv(SqlConsultaMapeoFallido conta, Long idPeriodoPoliza, Long consecutivoRenglon
			, String fechaPeriodoContable, Long conteoTreceElementos) throws FinanMadridException;
	
	/**
	 * 
	 * @param idBitacoraSci
	 * @throws FinanMadridException
	 */
	public void guardarBitacoraSci(Long idBitacoraSci)throws FinanMadridException;


}
