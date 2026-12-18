package finanmadrid.dominio.autorizaciones.detalleSolicitud;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.pojo.CatStatusOperacion;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.DatosPerNiveles;
import finanmadrid.persistencia.pojo.FmatftCatMotivoExcepcion;
import finanmadrid.persistencia.pojo.FmatftCatPerfilExcepcion;
import finanmadrid.persistencia.pojo.FmatftRegistroExcepciones;
import finanmadrid.persistencia.pojo.InfEconomicaMoral;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;

/**
 * Comportamiento general del modulo autorizaciones
 *  
 * @author amarroqu
 */
public interface CalificarService {
	
	
	/**
	 * Guarda el nuevo estatus de la solicitud (calificación) y agrega una observación a la solicitud.
	 * 
	 * @param idProsOper
	 * @param idPersona
	 * @param tipoPersona
	 * @param totalFinanciado
	 * @param cveEstatusObjetivo
	 * @param cveCausaEstatus
	 * @param observacion
	 * @param usuario
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	public void validarUsuarioCalificador(Long idProsOper, TipoPersona tipoPersona, Long cveEstatusObjetivo, CatUsuarios usuario) throws FinanMadridException,ValidationException;
	/**
	 * Guarda el nuevo estatus de la solicitud (calificación) y agrega una observación a la solicitud.
	 * 
	 * @param prospectoOperacion
	 * @param idPersona
	 * @param tipoPersona
	 * @param totalFinanciado
	 * @param cveEstatusObjetivo
	 * @param cveCausaEstatus
	 * @param observacion
	 * @param usuario
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	public void guardarCalificacion(Long idProsOper, Long idPersona, TipoPersona tipoPersona, Long cveEstatusObjetivo, int [] cveCausaEstatus, String observacion, CatUsuarios usuario,String referenciasPersonales, String referenciasLaborales, String referenciasAval, String referenciasEstudio,String resultadoBuroMoral,String resultadoTelefonicoMoral,String modoAprobacion) throws FinanMadridException,ValidationException;

	/**
	 * Regresa una coleccion de estatus valido según el estatus actual.
	 * 
	 * @param catEstatusOperacion
	 * @return
	 * @throws FinanMadridException
	 */
	public List<CatStatusOperacion> obtenerEstatusValidoPorEstatus(final CatStatusOperacion catEstatusOperacion) throws FinanMadridException;
	
	
	/**
	 * Regresa true si, de acuerdo al perfil, el cambio de estatus es valido, false si no los és. 
	 * 
	 * @param perfil
	 * @return
	 * @throws FinanMadridException
	 */
	public void validarCambioDeEstatusPorPerfilAutorizaciones(final Long  cvePerfil, final Long cveEstatusActual,final Long cveEstatusObjetivo) throws FinanMadridException,ValidationException;
	
	/**
	 * Regresa true si está autenticado por Buró de Crédito, false si no tiene registro y/o no está autenticado por Buró de Crédito
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public boolean validarAutenticadoBuroCredito(final Long idProsOper)throws FinanMadridException,ValidationException;
	
	/**
	 * Regresa true si ya fue ejecutado el scoring, de lo contrario es false
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public boolean validarScoring(Long idProsOper) throws FinanMadridException,ValidationException;

	/**
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
	public List<FmatftCatPerfilExcepcion> obtenerCatalogoPerfiles() throws FinanMadridException;
	
	/**
	 * 
	 * @param tipoPersona
	 * @return
	 * @throws FinanMadridException
	 */
	public List<FmatftCatMotivoExcepcion> obtenerCatalogoMotivos(int tipoPersona) throws FinanMadridException;
	
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	public List <FmatftRegistroExcepciones> validarExcepcionesExistentes(Long idProsOper) throws FinanMadridException,ValidationException;
	
	/**
	 * 
	 * @param idProsOper
	 * @param idUsuario
	 * @param perfilSeleccionado
	 * @param idExcepcion
	 * @param clasificacion
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	public void guardarExcepcion(Long idProsOper, Long idUsuario,Long perfilSeleccionado, Long idExcepcion, Long clasificacion) throws FinanMadridException,ValidationException;
	
	/**
	 * 
	 * @param idProsOper
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	public void eliminarExcepcionesExistentes(Long idProsOper) throws FinanMadridException,ValidationException;
	
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	public HashMap<String, Long>  obtenerExcepciones(Long idProsOper) throws FinanMadridException,ValidationException;
	
	/**
	 * 
	 * @param idPerfil
	 * @return
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	public int validarMaxMotivos(Integer idPerfil) throws FinanMadridException,ValidationException;
	
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	ArrayList<String> obtenerDescExcepciones (Long idProsOper) throws FinanMadridException,ValidationException ;
	
	/**
	 * 
	 * @param prescriptor
	 * @param incluye
	 * @param estatusOperacionId
	 * @return
	 * @throws FinanMadridException
	 */
	public int contarOperaciones(final DatosPerNiveles prescriptor, final boolean incluye, final Long... estatusOperacionId) throws FinanMadridException;
	
	/**
	 * 
	 * @param prescriptor
	 * @param incluye
	 * @param estatusOperacionId
	 * @return
	 * @throws FinanMadridException
	 */
	public double consultarSaldoInsoluto(final DatosPerNiveles prescriptor, final boolean incluye, final Long... estatusOperacionId) throws FinanMadridException;
	
	/**
	 * 
	 * @param operacion
	 * @param prescriptor
	 * @param incluye
	 * @param estatusOperacionId
	 * @return
	 * @throws FinanMadridException
	 */
	public Number consultarImpagados(final UniqueOperation operacion, final DatosPerNiveles prescriptor, final boolean incluye, final Long... estatusOperacionId) throws FinanMadridException; 
	
	/**
	 * 
	 * @param prescriptor
	 * @param incluye
	 * @param estatusOperacionId
	 * @return
	 * @throws FinanMadridException
	 */
	public int contarSolicitudes(final DatosPerNiveles prescriptor, final boolean incluye, final Long... estatusOperacionId) throws FinanMadridException ;
	
	/**
	 * 
	 * @param operacion
	 * @param prescriptor
	 * @param incluye
	 * @param estatusOperacionId
	 * @return
	 * @throws FinanMadridException
	 */
	public Double consultarMontoFinanciado(final UniqueOperation operacion, final DatosPerNiveles prescriptor, final boolean incluye, final Long... estatusOperacionId) throws FinanMadridException ;
	
	/**
	 * 
	 * @param prospectoOperacion
	 * @param idPersona
	 * @param idRol
	 * @return
	 * @throws FinanMadridException
	 */
	public InfEconomicaMoral consultarInfomacionEconomicaMoral(ProspectoOperaciones prospectoOperacion, Long idPersona,
			Long idRol) throws FinanMadridException;
	
	/**
	 * 
	 * @param capacidadPago
	 * @return
	 */
	public String generaAtributoColorCP( Double capacidadPago);
	
	/**
	 * 
	 * @param idProsOper
	 * @param usuario
	 * @throws FinanMadridException
	 */
	public void enviarCorreoContrato( Long idProsOper, String usuario) throws FinanMadridException;
	
	/**
	 * 
	 * @param idProsOper
	 * @param tipoAprobacion
	 * @throws FinanMadridException
	 */
	public void guardarTipoAprobacion(final Long idProsOper, final Long tipoAprobacion) throws FinanMadridException;
	
	/**
	 * 
	 * @param idProsOper
	 * @throws FinanMadridException
	 */
	public void eliminarTipoAprobacion(final Long idProsOper) throws FinanMadridException;
		
}