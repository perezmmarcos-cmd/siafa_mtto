package finanmadrid.dominio.apertura;

import java.util.List;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.pojo.FmatFtRelReestructurados;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;

public interface RestructurarImpresoService {
	
	/**
	 * 
	 * @param prospectoList
	 * @param idCotizacion
	 * @return
	 * @throws FinanMadridException
	 */
	public List<Prospecto> guardarSolicitudProspectoReestructura(List<Prospecto> prospectoList,Long idCotizacion, String usuario, ProspectoOperaciones prspectoOperaciones, Long idPersona, Long tipoPersona)throws FinanMadridException;
	/**
	 * 
	 * @param prospectoOperaciones
	 * @param nuevaSolicitud
	 * @throws FinanMadridException
	 */
	public void guardarSolicitudProspectoOperacionesReestructura(ProspectoOperaciones prospectoOperaciones, Long nuevaSolicitud)throws FinanMadridException;
	
	/**
	 * 
	 * @param idProsOper
	 * @throws FinanMadridException
	 */
	public void guardarCancelarOperacionReestructura(Long idProsOper)throws FinanMadridException;

	/**
	 * 
	 * @param idProsOper
	 * @param solicitudNueva
	 * @return
	 * @throws FinanMadridException
	 */
	public List<Prospecto> consultarProspectoReestructura(Long idProsOper, Long solicitudNueva)throws FinanMadridException;

	/**
	 * 
	 * @param idProsOper
	 * @param solicitudNueva
	 * @return
	 * @throws FinanMadridException
	 */
	public List<Prospecto> consultarProspecto(Long idProsOper, Long solicitudNueva)throws FinanMadridException;
	/**
	 * 
	 * @param idProsOper
	 * @param solicitudNueva
	 * @return
	 * @throws FinanMadridException
	 */
	public ProspectoOperaciones consultarProspectoOperaciones(Long idProsOper, Long solicitudNueva)throws FinanMadridException;
	/**
	 * 
	 * @param prospectoList
	 * @throws FinanMadridException
	 */
	public void guardarSolicitudProspecto(List<Prospecto> prospectoList)throws FinanMadridException;
	/**
	 * 
	 * @param prospectoOperaciones
	 * @param nuevaSolicitud
	 * @throws FinanMadridException
	 */
	public void guardarSolicitudProspectoOperaciones(ProspectoOperaciones prospectoOperaciones, Long nuevaSolicitud)throws FinanMadridException;
	/**
	 * 
	 * @param idProsOper
	 * @throws FinanMadridException
	 */
	public void guardarCancelarOperacion(Long idProsOper)throws FinanMadridException;
	/**
	 * 
	 * @param idProsOper
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	public void guardarCancelarPolizas(Long idProsOper)throws FinanMadridException, ValidationException;
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public Long consultarSolicitudNueva(Long idProsOper)throws FinanMadridException;
	
	/**
	 * 
	 * @param idCotizacion
	 * @return
	 * @throws FinanMadridException
	 */
	public Long consultarCotizacionNueva(Long idCotizacion)throws FinanMadridException;
	
	/**
	 * 
	 * @param fmatFtRelReestructurados
	 * @param idOper
	 * @throws FinanMadridException
	 */
	public void guardarContingenciaDetalleReestructurado(FmatFtRelReestructurados fmatFtRelReestructurados, Long idOper)throws FinanMadridException;
	
	/**
	 * 
	 * @param idProsOper
	 * @param idProsOperNuevo
	 * @throws FinanMadridException
	 */
	public void guardarVinculoReestructuraEspejo(final Long idProsOper,final String numeroContrato ,final Long idProsOperNuevo)throws FinanMadridException;
}
