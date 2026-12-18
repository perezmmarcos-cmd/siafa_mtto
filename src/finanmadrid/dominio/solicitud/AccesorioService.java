package finanmadrid.dominio.solicitud;

import java.util.List;

import finanmadrid.beans.cobranza.AccionCobraBean;
import finanmadrid.beans.solicitud.AccesorioBean;
import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.AperturaConstantes.TipoAccesorio;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.pojo.AccionesCobranza;
import finanmadrid.persistencia.pojo.CatActividadCobranza;
import finanmadrid.persistencia.pojo.CatRespuestaCliente;
import finanmadrid.persistencia.pojo.CatSeguimientoCobranza;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectoId;
import finanmadrid.persistencia.pojo.RelDetalleCartera;

public interface AccesorioService {

	public List<AccesorioBean> findBy(Rol rol, TipoAccesorio tacc, Long idProsOper, String activo) throws FinanMadridException;

	public AccesorioBean mkAccessBean(Prospecto map);
	
	/**
	 * 
	 * @param idProsOper
	 * @param idPersona
	 * @param tipoPersona
	 * @param rol
	 * @param tipoAccesorio
	 * @param idAccesorio
	 * @param activo
	 * @return
	 * @throws FinanMadridException
	 */
	public Prospecto consultarAccesorio(final Long idProsOper, final Long idPersona, final TipoPersona tipoPersona, final Rol rol, final TipoAccesorio tipoAccesorio, final Long idAccesorio, final String activo) throws FinanMadridException;
	
	/**
	 * 
	 * @param prospectoId
	 * @param activo
	 * @throws FinanMadridException
	 */
	public void guardarAccesorio(ProspectoId prospectoId, final String activo)  throws ValidationException, FinanMadridException;
	
	/**
	 * 
	 * @param prospectoId
	 * @throws FinanMadridException
	 */
	public void guardarAccesorio(ProspectoId prospectoId)  throws ValidationException, FinanMadridException;
	
	/**
	 * 
	 * @param idProsOper
	 * @param idPersona
	 * @param tipoPersona
	 * @param rol
	 * @param tipoAccesorio
	 * @param idAccesorio
	 * @param activo
	 * @throws FinanMadridException
	 */
	public void guardarAccesorio(final Long idProsOper, final Long idPersona, final TipoPersona tipoPersona, final Rol rol, final TipoAccesorio tipoAccesorio, final Long idAccesorio, final String activo)  throws ValidationException, FinanMadridException;
	
	/**
	 * 
	 * @param idProsOper
	 * @param idPersona
	 * @param tipoPersona
	 * @param rol
	 * @param tipoAccesorio
	 * @param idAccesorio
	 * @throws FinanMadridException
	 */
	public void guardarAccesorio(final Long idProsOper, final Long idPersona, final TipoPersona tipoPersona, final Rol rol, final TipoAccesorio tipoAccesorio, final Long idAccesorio)  throws ValidationException, FinanMadridException;
	/**
	 * 
	 * @param idProsOper
	 * @param idPersona
	 * @param tipoPersona
	 * @param rol
	 * @param tipoAccesorio
	 * @param idAccesorio
	 * @throws FinanMadridException
	 */
	public void eliminarAccesorio(final Long idProsOper, final Long idPersona, final TipoPersona tipoPersona, final Rol rol, final TipoAccesorio tipoAccesorio, final Long idAccesorio)  throws FinanMadridException;
	
	/**
	 * 
	 * @param prospectoId
	 * @throws FinanMadridException
	 */
	public void eliminarAccesorio(ProspectoId prospectoId)  throws FinanMadridException;
	
	
	/**
	 * 
	 * @param id
	 * @return
	 * @throws FinanMadridException
	 */
	public RelDetalleCartera findByIdRelDetalleCartera(java.lang.Long id);
	/**
	 * 
	 * @param id
	 * @return
	 * @throws FinanMadridException
	 */
	public CatActividadCobranza findByIdCatActividadCobranza(java.lang.Long id);
	/**
	 * 
	 * @param id
	 * @return
	 * @throws FinanMadridException
	 */
	public CatRespuestaCliente findByIdCatRespuestaCliente(java.lang.Short id);
	/**
	 * 
	 * @param id
	 * @return
	 * @throws FinanMadridException
	 */
	public CatSeguimientoCobranza findByIdCatSeguimientoCobranza(java.lang.Short id);

	/**
	 * 
	 * @param idRdc
	 * @return
	 */
	public AccionesCobranza findNext(Long idRdc);
	
	/**
	 * 
	 * @param datos
	 * @param idOper
	 * @param idUser
	 */
	public boolean guardarAccionesCobranza(AccionCobraBean datos,Long idOper,Long idUser);
	
}