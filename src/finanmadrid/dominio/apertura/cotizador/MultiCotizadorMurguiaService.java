package finanmadrid.dominio.apertura.cotizador;

import java.util.List;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.Cotizaciones;
import finanmadrid.persistencia.pojo.SqlComplementoMurguia;
import finanmadrid.persistencia.pojo.SqlDatosOperacionDomicilio;
import finanmadrid.persistencia.pojo.Telefonos;
import finanmadrid.persistencia.pojo.Vehiculos;

public interface MultiCotizadorMurguiaService {
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public SqlComplementoMurguia obtenerComplementoDatosGenerales(Long idProsOper)throws FinanMadridException;
	/**
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
	public String obtenerUsuarioAutenticacionMurguia()throws FinanMadridException;
	/**
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
	public String obtenerClaveMurguia()throws FinanMadridException;
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public String obtenerClaveAutomovilMurguia(Long idProsOper)throws FinanMadridException;
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public String obtenerCpMurguia(Long idProsOper)throws FinanMadridException;
	/**
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
	public String obtenerDanioMaterial()throws FinanMadridException;
	/**
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
	public String obtenerRoboTotal()throws FinanMadridException;
	/**
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
	public String obtenerFormaPago()throws FinanMadridException;
	/**
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
	public String obtenerPlazoPago()throws FinanMadridException;
	/**
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
	public String obtenerTipoSumaAsegurada()throws FinanMadridException;
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public Double obtenerValorFactura(Long idProsOper)throws FinanMadridException;
	
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public List<Telefonos> obtenerTelefonoTitularCasaOficina(Long idProsOper)throws FinanMadridException;
	
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public String obtenerEquipoEspecial(Long idProsOper)throws FinanMadridException;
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
	public Cotizaciones obtenerCotizacion(Long idProsOper)throws FinanMadridException;
	/**
	 * obtenerIdUso
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public Long obtenerIdUso(Long idProsOper)throws FinanMadridException;
	
	/**
	 * obtener el
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlDatosOperacionDomicilio> obtenerDatosProspectoDomicilio(Long idProsOper)throws FinanMadridException;
	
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
	
	
	/**
	 * 
	 * @param idProsOper
	 * @param cadenaEntrada
	 * @param cadenaSalida
	 * @param cadenaSalidaComplemento
	 * @param idTipoTraza
	 * @param idUsuario
	 * @param idTipoBroker
	 * @throws FinanMadridException
	 */
	public void guardarTrazaSeguros(Long idProsOper,String cadenaEntrada,String cadenaSalida,String cadenaSalidaComplemento, Long idTipoTraza, Long idUsuario, Long idTipoBroker) throws FinanMadridException;

	public String obtenerMetodoWSMurguiaProd() throws FinanMadridException;
}
