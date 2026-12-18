package finanmadrid.dominio.autorizaciones.detalleSolicitud.observaciones;

import java.util.List;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.ObservacionOperaciones;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.SqlObservacionPerfil;

/**
 * 
 * @author flagunas
 *
 */
public interface ObservacionesService {
	
	/**
	 * Entrega la lista de las Observaciones
	 * @param prospectoOperaciones
	 * @param idPersona
	 * @param tipoPersona
	 * @return
	 * @throws FinanMadridException
	 */
	public List<ObservacionOperaciones> consultaObservaciones(final Long idProsOper) throws FinanMadridException;

	/**
	 * Entrega la lista de las Observaciones con el perfil del usuario que las guardó
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlObservacionPerfil> consultaObservacionesPerfil(final Long idProsOper, final Long cvePerfil) throws FinanMadridException;
	
	/**
	 * Guarda una observacion en al tabla Observacion_Operaciones
	 * 
	 * @param idObservacionOperacion
	 * @param observacion
	 * @param usuario
	 * @throws FinanMadridException
	 */
	public void guardarObservaciones(final ObservacionOperaciones observacionOperaciones,final Prospecto prospecto) throws FinanMadridException;
	
	/**
	 * 
	 * @param observacionOperaciones
	 * @param prospecto
	 * @throws FinanMadridException
	 */
	public void guardarNotas(final ObservacionOperaciones observacionOperaciones,final Prospecto prospecto) throws FinanMadridException;

	/**
	 * 
	 * @param observacion
	 * @param idUsuario
	 * @return
	 * @throws FinanMadridException
	 */
	public ObservacionOperaciones observacionGeneral(final String observacion, final Long idUsuario) throws FinanMadridException;
	
}
