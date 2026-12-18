package finanmadrid.dominio.procesos.renovacionSeguros;

import java.util.List;

import org.fmm.archivos.carga.ArchivoCargado;

import finanmadrid.beans.procesos.renovacionesSeguros.RenovacionesSegurosBean;
import finanmadrid.dominio.seguros.ConstantesSeguros.TipoRenovacion;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.SqlConsultaRangosNivelada;
import finanmadrid.persistencia.pojo.seguros.FmatfTPolizaSeguros;

/**
 * 
 * @author DHERNANDEZ
 * @author MCHAVEZ
 * @author AMARROQUIN
 *
 */
public interface RenovacionesSegurosService {

	/**
	 * 
	 * @param cargaArchivo
	 * @param renovacionesSegurosBean
	 * @param usuario
	 * @param IdNiveladaRangos
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	public void ejecutarRenovacionSeguro(ArchivoCargado cargaArchivo, RenovacionesSegurosBean renovacionesSegurosBean, CatUsuarios usuario,Long IdNiveladaRangos) throws FinanMadridException, ValidationException;
	
	/**
	 * Carga un lote de seguros para su renovación de manera retroactiva (dada una fecha) 
	 * 
	 * @param nombreArchivo
	 * @param contenido
	 * @param idUsuario
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	public void ejecutarRenovacionSeguroRetro(ArchivoCargado cargaArchivo, RenovacionesSegurosBean renovacionesSegurosBean, CatUsuarios usuario, String fechaRetro, Long idNiveladaRangos) throws FinanMadridException, ValidationException;
	
	/**
	 * 
	 * @param idOper
	 * @param idEstatusCartera
	 * @param idBroker
	 * @param bean
	 * @return
	 * @throws FinanMadridException
	 */
	public FmatfTPolizaSeguros guardarRenovacionSeguro(Long idOper, Long idEstatusCartera, Long idBroker, RenovacionesSegurosBean bean, CatUsuarios usuario, Long idNiveladaRangos) throws FinanMadridException, ValidationException;

	/**
	 * 
	 * @param idOper
	 * @param idEstatusCartera
	 * @param idBroker
	 * @param recibo
	 * @param bean
	 * @return
	 * @throws FinanMadridException
	 */
	public FmatfTPolizaSeguros guardarRenovacionSeguroRetroactivo(Long idOper, Long idEstatusCartera, Long idBroker, Long recibo, String fechaAplicacion, RenovacionesSegurosBean bean, CatUsuarios usuario) throws FinanMadridException, ValidationException;
	
	/**
	 * @author MCHAVEZ
	 * Consulta que verifica estatus en tabla de Seguimiento de Renovación de Seguros y actualiza la misma
	 */
	public void consultaVencimientoCampania() throws FinanMadridException;
	
	/**
	 * @author MCHAVEZ
	 * Carga un registro de seguro para su renovación 
	 * 
	 * @param nombreArchivo
	 * @param idUsuario
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	public void ejecutarRenovacionSeguroRetroactivo(ArchivoCargado cargaArchivo, RenovacionesSegurosBean renovacionesSegurosBean, Long recibo, String fechaAplicacion, CatUsuarios usuario) throws FinanMadridException, ValidationException;
	
	/**
	 * 
	 * @param idOper
	 * @param idEstatusCartera
	 * @param idBroker
	 * @param recibo
	 * @param bean
	 * @param usuario
	 * @param fechaRetro
	 * @return
	 * @throws FinanMadridException
	 */
	public FmatfTPolizaSeguros guardarRenovacionSeguroRetro(Long idOper, Long idEstatusCartera, Long idBroker, RenovacionesSegurosBean bean, CatUsuarios usuario, String fechaRetro, Long idNiveladaRangos) throws FinanMadridException, ValidationException;

	/**
	 * 
	 * @param numeroContrato
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlConsultaRangosNivelada> consultaRangosRenovacionNiveladaContrato(String numeroContrato) throws FinanMadridException;
	
	/**
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlConsultaRangosNivelada> consultaRangosRenovacionNiveladaCandidatosVida() throws FinanMadridException;
	
	/**
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlConsultaRangosNivelada> consultaRangosRenovacionNiveladaRetroactivosVida() throws FinanMadridException;
	
	/**
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlConsultaRangosNivelada> consultaRangosRenovacionNiveladaCandidatosAuto() throws FinanMadridException;
	
	/**
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlConsultaRangosNivelada> consultaRangosRenovacionNiveladaRetroactivosAuto() throws FinanMadridException;
	
	/**
	 * 
	 * @param idOper
	 * @param idNiveladaRangos
	 * @param lista
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	public void ejecutarRenovacionNiveladaVida(Long idOper, Long idNiveladaRangos,List<SqlConsultaRangosNivelada> lista,TipoRenovacion tipoRenovacion) throws FinanMadridException, ValidationException;
	
	/**
	 * 
	 * @param idOper
	 * @param idNiveladaRangos
	 * @param lista
	 * @throws FinanMadridException
	 */
	public void ejecutarRenovacionNiveladaAuto(Long idOper, Long idNiveladaRangos,List<SqlConsultaRangosNivelada> lista,TipoRenovacion tipoRenovacion) throws FinanMadridException, ValidationException;
	
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public String actualizarModoAutomaticoVida(Long idProsOper) throws FinanMadridException;
	
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public String actualizarModoAutomaticoAuto(Long idProsOper) throws FinanMadridException;
	
	/**
	 * 
	 * @param idOper
	 * @param tipoSeguro
	 * @throws FinanMadridException
	 */	
	public void actualizarEstatusRangoFinalNivelado(Long idOper, Long tipoSeguro) throws FinanMadridException;
	
	/**
	 * 
	 * @param idOper
	 * @param tipoSeguro
	 * @throws FinanMadridException
	 */
	public void actualizarPolizaExtraNivelado(Long idOper, Long tipoSeguro) throws FinanMadridException;
}
