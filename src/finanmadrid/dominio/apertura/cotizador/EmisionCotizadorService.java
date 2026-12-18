package finanmadrid.dominio.apertura.cotizador;

import java.util.Date;
import java.util.List;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.Vehiculos;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.pojo.VwConsultaAvales;

public interface EmisionCotizadorService {

	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public Long obtenerIdCotizacion(Long idProsOper)throws FinanMadridException;
	/**
	 * 
	 * @param idProsOper
	 * @param fecFirma
	 * @return
	 * @throws FinanMadridException
	 */
	public Date obtenerFechaVigenciaPoliza(Long idProsOper, String fecFirma)throws FinanMadridException;
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public Vehiculos obtenerVehiculo(Long idProsOper)throws FinanMadridException;
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public VwClientesProspecto obtenerDatosPersona(Long idProsOper)throws FinanMadridException;
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public Date obtenerFechaNacimiento(Long idProsOper)throws FinanMadridException;
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public String obtenerRfc(Long idProsOper)throws FinanMadridException;
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public Long obtenerSexoCliente(Long idProsOper)throws FinanMadridException;
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public Long obtenerEstadoCivil(Long idProsOper)throws FinanMadridException;
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public String obtenerGiro(Long idProsOper)throws FinanMadridException;
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public String obtenerApoderadoLegal(Long idProsOper)throws FinanMadridException;
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
//	public List<SqlDatosOperacionDomicilio> obtenerDomicilio(Long idProsOper)throws FinanMadridException;
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
//	public List<Telefonos> obtenerTelefono(Long idProsOper)throws FinanMadridException;
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public List<VwConsultaAvales> obtenerCoacreditado(Long idProsOper)throws FinanMadridException;
	
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public String obtenerActividadPrincipal(Long idProsOper)throws FinanMadridException;
	
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public List<VwClientesProspecto> obtenerTitular(Long idProsOper)throws FinanMadridException;
	
}

