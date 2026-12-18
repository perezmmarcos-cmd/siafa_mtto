package finanmadrid.dominio.autorizaciones.operadores;

import finanmadrid.beans.autorizaciones.OperadorBean;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.pojo.CatPerfiles;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.SqlSolicitantes;

/**
 * Definición de operaciones del Sub-modulo Operador del modulo autorizaciones
 * 
 * @version 1.0.0 16-02-2010 
 * @author amarroqu
 */
public interface OperadorService {
	
	/**
	 * Almacena en BD un analista
	 * 
	 * @param idOperador - id de persona del analista
	 * @param idPerfil - perfil del analista
	 * @param idOficina - oficina en la que se encuentra asignado el analista
	 * @param montoFisicas - limite permitido para autorizacion de personas fisicas
	 * @param montoMorales - limite permitido para autorizacion de personas morales
	 * @return
	 * @throws ValidationException
	 * @throws FinanMadridException
	 */
	 
	public OperadorBean guardarOperador(final Long idOperador, final Long idPerfil, final Long idOficina, final Long montoFisicas, final Long montoMorales) throws ValidationException, FinanMadridException;
	
	/**
	 * Elimina de la BD un analista mediante su id (id_datos_per_nivel)
	 * 
	 * @param idOperador
	 * @throws ValidationException
	 * @throws FinanMadridException
	 */
	public void eliminarOperador(final Long idOperador) throws FinanMadridException;
	
	/**
	 * Verifica que el usuario tenga atribuciones para el tipo de persona especificado.
	 * 
	 * @param usuario
	 * @param solicitante - Firmante de la solicitud con mayor capital den riesgo.
	 * @param tipoPersona
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	public void validarAtribucionesOperador(final CatUsuarios usuario, final SqlSolicitantes solicitante, final TipoPersona tipoPersona) throws FinanMadridException, ValidationException; 

	/**
	 * Desasigna todas las solicitudes asociadas al operador
	 * 
	 * @param idDatosPerNivel - id del operador (LimiteAutorizadoAnalista)
	 * @throws FinanMadridException
	 */
	public void desasignarSolicitudes(final Long idDatosPerNivel) throws FinanMadridException;
	
	/**
	 * Regresa el perfil como operador de autorizaciones de la persona de ventas
	 * 
	 * @param datosPerNivel - Persona de ventas
	 * @return
	 * @throws FinanMadridException
	 */
	
	/**
	 * Regresa el perfil como operador de autorizaciones del usuario
	 * 
	 * @param usuario - usuario siafa
	 * @return
	 * @throws FinanMadridException
	 */
	public CatPerfiles getPerfilOperador(CatUsuarios usuario) throws FinanMadridException;
	
	/**
	 * Verifica si la persona es un operador activo
	 * 
	 * @param idDatosPerNivel - id de la persona
	 * @return
	 * @throws FinanMadridException
	 */
}
