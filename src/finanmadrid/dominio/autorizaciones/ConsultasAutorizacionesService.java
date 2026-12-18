package finanmadrid.dominio.autorizaciones;

import java.util.List;

import finanmadrid.beans.autorizaciones.SolicitudAsignadaBean;
import finanmadrid.constantes.AutorizacionesConstantes.TipoCargaListasNegras;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.SqlSolicitudAsignada;

/**
 * 
 * @author AMARROQUIN
 *
 */
public interface ConsultasAutorizacionesService {
	
	/**
	 * 
	 * @param solicitudAsignadaBean
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlSolicitudAsignada> consultarSolicitudes(final SolicitudAsignadaBean solicitudAsignadaBean, final int index, final int tamanioPagina) throws FinanMadridException;
	
	/**
	 * 
	 * @param solicitudAsignadaBean
	 * @return
	 * @throws FinanMadridException
	 */
	public int contarSolicitudes(final SolicitudAsignadaBean solicitudAsignadaBean) throws FinanMadridException;

	/**
	 * 
	 * @param idRol
	 * @param idProsOper
	 * @param tipoCargaListasNegras
	 * @param idUsuario
	 * @param presuntamente
	 * @param institucionBancaria
	 * @param identificacion
	 * @param comprobanteIngresos
	 * @param comprobanteDomicilio
	 * @param estudioVisita
	 * @param comentariosRelevantes
	 * @throws FinanMadridException
	 */
	public void guardarListasNegrasAutorizaciones(Long idRol, Long idProsOper,TipoCargaListasNegras tipoCargaListasNegras, Long idUsuario, Long presuntamente,
			String institucionBancaria, String identificacion, String comprobanteIngresos, String comprobanteDomicilio, String estudioVisita, String comentariosRelevantes) throws FinanMadridException;
	
	/**
	 * 
	 * @param idListasNegras
	 * @throws FinanMadridException
	 */
	public void eliminarListasNegrasIndividual(Long idListasNegras) throws FinanMadridException;
	
	/**
	 * 
	 * @param idProsOper
	 * @param idPersona
	 * @param idUsuario
	 * @throws FinanMadridException
	 */
	public void guardarClienteRepetitivoFisicas(Long idProsOper, Long idPersona, Long idUsuario) throws FinanMadridException;
	
	/**
	 * 
	 * @param idProsOper
	 * @throws FinanMadridException
	 */
	public void guardarEstatusPorCambioDeDatos(Long idProsOper) throws FinanMadridException;
	
	/**
	 * 
	 * @param idProsOper
	 * @param usuario
	 * @return
	 * @throws FinanMadridException
	 */
	public Boolean validarCondicionadaTipoReconsideracion(final Long idProsOper, final String usuario) throws FinanMadridException;
}
