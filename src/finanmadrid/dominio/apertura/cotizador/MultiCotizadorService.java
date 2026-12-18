package finanmadrid.dominio.apertura.cotizador;

import java.util.List;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.Cotizaciones;
import finanmadrid.persistencia.pojo.SqlDatosOperacionDomicilio;
import finanmadrid.persistencia.pojo.Telefonos;
import finanmadrid.persistencia.pojo.Vehiculos;

public interface MultiCotizadorService {

	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public List<Telefonos> obtenerTelefonoTitularCasaOficina(Long idProsOper)throws FinanMadridException;
	/**
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
	public String obtenerUsuarioAutenticacion()throws FinanMadridException;
	/**
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
	public String obtenerPasswordAutenticacion()throws FinanMadridException;
	/**
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
	public String obtenerTipoPaquete()throws FinanMadridException;
	
	/**
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
	public String obtenerIdNuevas()throws FinanMadridException;
	
	/**
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
	public String obtenerIdEmpleado()throws FinanMadridException;
	
	
	/**
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
	public String obtenerIdOperacion()throws FinanMadridException;
	
	/**
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
	public String obtenerIdFormaPago(Long plazo)throws FinanMadridException;
	
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public String obtenerAccesorios(Long idProsOper)throws FinanMadridException;
	
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public String obtenerEquipoEspecial(Long idProsOper)throws FinanMadridException;
	
	/**
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
	public String obtenerIdClienteNuevo()throws FinanMadridException;
	
	
	
	public String obtenerIdClienteSemiNuevo()throws FinanMadridException;
	/**
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
	public String obtenerPrimaTotal()throws FinanMadridException;
	
	/**
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
	public String obtenerIdAseguradora()throws FinanMadridException;
	
	/**
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
	public String obtenerNumeroAgencia()throws FinanMadridException;
	
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */

	public Long obtenerIdPlazoFinanciado(Long idProsOper)throws FinanMadridException;
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public Long obtenerIdEstado(Long idProsOper)throws FinanMadridException;
	/**
	 * 
	 * @param idEstado
	 * @return
	 * @throws FinanMadridException
	 */	
	public Long obtenerIdEstadoLorantExt(Long idEstado)throws FinanMadridException;
    /**
     * 
     * @param idProsOper
     * @return
     * @throws FinanMadridException
     */
	public Long obtenerIdTipoUnidad(Long idProsOper)throws FinanMadridException;
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public String obtenerIdDescripcionVehiculo(Long idProsOper)throws FinanMadridException;
    /**
     * 
     * @param idProsOper
     * @return
     * @throws FinanMadridException
     */
	public Long obtenerAnioVehiculo(Long idProsOper)throws FinanMadridException;
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public Double obtenerValorVehiculo(Long idProsOper)throws FinanMadridException;
    
	/**
	 * 
	 * @param ivaCotiza
	 * @return
	 * @throws FinanMadridException
	 */
	public Integer obtenerIdTipoIva(String ivaCotiza)throws FinanMadridException;
	/**
	 * obtenerIdCliente
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public Long obtenerIdCliente(Long idProsOper)throws FinanMadridException;
		
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public Cotizaciones obtenerCotizacion(Long idProsOper)throws FinanMadridException;
	
	/**
	 * 
	 * @param idProsOper
	 * @param importeFinanciado
	 * @return
	 * @throws FinanMadridException
	 */
	public Double obtenerSaldoInsolutoSinSeguros(Long idProsOper, Double importeFinanciado)throws FinanMadridException;
	
	/**
	 * obtenerIdUso
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public Long obtenerIdUso(Long idProsOper)throws FinanMadridException;
	
	/**
	 * obtenerCp
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public String obtenerCp(Long idProsOper)throws FinanMadridException;
	
	/**
	 * obtener el
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlDatosOperacionDomicilio> obtenerDatosProspectoDomicilio(Long idProsOper)throws FinanMadridException;
	
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public Long obtenerTipoEmision(Long idProsOper)throws FinanMadridException;
	
	/**
	 * obtener numero de poliza
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public String obtenerPoliza(Long idProsOper)throws FinanMadridException;

	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public Vehiculos obtenerDatosVehiculo(Long idProsOper) throws FinanMadridException;
}
