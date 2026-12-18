package finanmadrid.dominio.cobranza;

import java.util.Date;
import java.util.List;

import finanmadrid.beans.cobranza.CarteraBean;
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.dominio.cobranza.CarteraManejador.CollectTrack;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.cobranza.CobranzaForm;
import finanmadrid.persistencia.pojo.Cartera;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.SqlCartera;

public interface CarteraService extends RulesCobranzaService 
{	
	public String[] mkReasignaOper(Long idOper);
	
	public void ejecutarAutoAsigna(Date dend) throws FinanMadridException;
	
	public void guardarAsignaLote(CobranzaForm bean) throws FinanMadridException;
	public void guardarAsignaPend(List<CarteraBean> lstPend)throws FinanMadridException;
	
	public boolean manualAsigna(String contrato, Integer idEmpresa, Integer idCobrador) throws FinanMadridException;
	public List<CarteraBean> autoPend(/*CobranzaForm bean*/) throws FinanMadridException;
	
	public void search(CobranzaForm bean) throws FinanMadridException;
	public Date getLastCollect(CollectTrack ct)throws FinanMadridException;
	
	public String getDateServidor()throws FinanMadridException;
	public String getFechaFin()throws FinanMadridException;
	public String getUpFechaIni() throws FinanMadridException;

	/**
	 * 
	 * @param catEmpresasCobranza
	 * @throws FinanMadridException
	 */
	public List<SqlCartera> consutlarCarterasByEmpresa(final Integer idEmpresaCartera) throws FinanMadridException;
	
	/**
	 * 
	 * @param incluye
	 * @param idEmpresa
	 * @param idCartera
	 * @param idZona
	 * @param cveCiudades
	 * @return
	 * @throws FinanMadridException
	 */
	public List<ClaveDescripcion> findSubzonasAsignadas(final boolean incluye, final Integer idEmpresa, final Short idCartera, final Long idZona, final Long... cveCiudades) throws FinanMadridException;
	
	/**
	 * 
	 * @param idCartera
	 * @return
	 * @throws FinanMadridException
	 */
	public String getTipoCartera(final short idCartera) throws FinanMadridException;
	
	/**
	 * 
	 * @param incluye
	 * @param idZona
	 * @param cveCiudades
	 * @return
	 * @throws FinanMadridException
	 */
	public List<ClaveDescripcion> findSubzonas(final boolean incluye, final Long idZona, final Long... cveCiudades) throws FinanMadridException;

	/**
	 * 
	 * 
	 * @param idEmpresa
	 * @param idCartera
	 * @return
	 * @throws FinanMadridException
	 */
	public List<ClaveDescripcion> findZonasAsignadas(final Integer idEmpresa, final Short idCartera) throws FinanMadridException;
	
	/**
	 * 
	 * @param cartera
	 * @throws ValidationException
	 * @throws FinanMadridException
	 */
	public void eliminarCartera(final Cartera cartera) throws ValidationException,FinanMadridException;
	
	/**
	 * 
	 * @param idCartera
	 * @throws ValidationException
	 * @throws FinanMadridException
	 */
	public void eliminarCartera(final Short idCartera) throws ValidationException,FinanMadridException;
	
	/**
	 * 
	 * @param cartera
	 * @throws ValidationException
	 * @throws FinanMadridException
	 */
	public void guardarCartera(final Cartera cartera) throws ValidationException,FinanMadridException;
	
	/**
	 * 
	 * @param tipoCartera
	 * @param descripcion
	 * @return
	 * @throws FinanMadridException
	 */
	public List<Cartera> consultarCatalogoCarteras(final Long tipoCartera,final String descripcion) throws FinanMadridException;
	
	/**
	 * Valida si la cartera tiene operaciones asociadas. Regresa true si hay operaciones y en caso contrario regresa false.
	 * 
	 * @param cartera
	 * @return
	 * @throws FinanMadridException
	 */
	public boolean validarSiHayOperacionesEnCarteras(final Short cartera) throws FinanMadridException;
	
	/**
	 * guarda solamente las operaciones que estan en estatus de siniestro debido a que la asignacion de cartera no lo toma en cuenta
	 * @param periodoActivo
	 * @param idOper
	 * @throws FinanMadridException
	 */
	public void guardarSiniestrosEnRetirados(Long periodoActivo ,List<Operaciones> idOper) throws FinanMadridException;
	
	/**
	 * guarda la fecha de el periodo activo de la cobranza
	 * @param fecha
	 * @throws FinanMadridException
	 */
	public void guardarFechaPeriodoCobranza(Date fecha) throws FinanMadridException;
	
	/**
	 * 
	 * @param periodoActivo
	 * @param idOper
	 * @throws FinanMadridException
	 */
	public void guardarFallidos(Long periodoActivo ,List<Operaciones> idOper) throws FinanMadridException;
	
	/**
	 * 
	 * @param fecha
	 * @param idUsuario
	 * @throws FinanMadridException
	 */
	public void guardarMasivoMoratoriosMensual(Long idUsuario)throws FinanMadridException;
	
	/**
	 * 
	 * @param fecha
	 * @param idUsuario
	 * @throws FinanMadridException
	 */
	public void guardarMasivoMoratoriosDiario(Long idUsuario)throws FinanMadridException;
	
	
	/**
	 * 
	 * @param idUsuario
	 * @throws FinanMadridException
	 */
	public void guardarCerosMoratorios(Long idUsuario)throws FinanMadridException;
	
}
