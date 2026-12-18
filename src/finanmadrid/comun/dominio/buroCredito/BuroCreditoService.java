package finanmadrid.comun.dominio.buroCredito;

import java.util.Date;
import java.util.List;

import finanmadrid.beans.autorizaciones.temp.BuroSolicitudesAnteriores;
import finanmadrid.comun.dominio.buroCredito.autenticacion.elementosConsulta.beans.AutenticacionBean;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.BurosAutenticados;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.Fisicas;
import finanmadrid.persistencia.pojo.FmatFtBurosAutentFormaliza;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.RefBuro;
import finanmadrid.persistencia.pojo.SqlReporteBuroAutorizaciones;
import finanmadrid.persistencia.pojo.SqlSolicitantes;

/**
 * 
 * @author flagunas
 *
 */
public interface BuroCreditoService  {
	
	/**
	 * Regresa autenticacion a buro de credito
	 * 
	 * @param idProsOper
	 * @param solicitante
	 * @return
	 * @throws FinanMadridException
	 */
	public BurosAutenticados buscarAutenticacion(Long idProsOper, SqlSolicitantes solicitante)throws FinanMadridException;
	
	/**
	 * 	Regresa autenticación a  buro de credito
	 * 
	 * @param idAutorizacionSelected
	 * @return
	 */
	public BurosAutenticados getAutenticacion(Long idAutorizacionSelected) throws FinanMadridException;

	/**
	 * 	Regresa un Lista con solicitudes anteriores
	 * 
	 * @param idPersona
	 * @return
	 * @throws FinanMadridException
	 */
	public List<BuroSolicitudesAnteriores> getBuroSolicitudesAnteriores(Long idPersona, Long idProsOper) throws FinanMadridException ;
	
	/**
	 * Guarda consulta a buro de credito
	 * 
	 * @param idUsuario
	 * @param prospecto
	 * @param consultaBuro
	 * @throws FinanMadridException
	 */
	public BurosAutenticados guardarConsultaBuro(final String idUsuario,final  Prospecto prospecto,final  ConsultaBuro consultaBuro) throws FinanMadridException;
	
	
	/**
	 * Guarda o actualiza el password de buro de crédito 
	 * 
	 * @param password
	 * @throws FinanMadridException
	 */
	public void guardarPasswordBuro(final CatParametros passwordParam, final String nuevaContrasenia) throws FinanMadridException;

	
	/**
	 * Regresa lista de consultas al buro de credito
	 * 
	 * @param fechaInicial
	 * @param fechaFinal
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlReporteBuroAutorizaciones> consultaHistorico(Date fechaInicial, Date fechaFinal)throws FinanMadridException;
	
	/**
	 * Consulta el numero de consultas al buro de credito
	 * 
	 * @param fechaInicial
	 * @param fechaFinal
	 * @return
	 * @throws FinanMadridException
	 */
	public int consultaTotal(Date fechaInicial, Date fechaFinal)throws FinanMadridException;
	
	/**
	 * 
	 * @param idProsOper
	 * @param idRol
	 * @param idPersona
	 * @return
	 * @throws FinanMadridException
	 */
	public Double consultarMontoCompromisosBuro(final Long idProsOper, final Long idRol, final Long idPersona) throws FinanMadridException;
	public Double consultarMontoAPagarReal(final Long idProsOper, final Long idRol, final Long idPersona, final Long idCredito) throws FinanMadridException;
	public void deshabilitaBuroActual(Prospecto prospectoAc, Long idAutenticacion)throws FinanMadridException ;
	public BurosAutenticados buscarAutenticacion(Long idProsOper,Long idRol,Long idPersona) throws FinanMadridException;
	public BurosAutenticados guardarConsultaBuro(final String idUsuario, final Prospecto prospecto, final ConsultaBuro consultaBuro,long formaAutenticacion) throws FinanMadridException ;
	public RefBuro buscarReferenciasBuro(Long idProsOper, Long idPersona,Long idRol) throws Exception ;
	public String consultaBuroOriginal( Long idProsOper, Long idRol, Long idPersona, CatUsuarios usuario, Long idTipoPersona,
			AutenticacionBean autenticacionBean) throws Exception;
	public String consultaBuroPorAutenticacion( Long idProsOper, Long idRol, Long idPersona, CatUsuarios usuario, Long idTipoPersona,
			AutenticacionBean autenticacionBean) throws Exception;
	public Fisicas getPersonaFisicaById(Long idFisca);
	
	/**
	 * 
	 * @param idUsuario
	 * @param prospecto
	 * @param consultaBuro
	 * @return
	 * @throws FinanMadridException
	 */
	public FmatFtBurosAutentFormaliza guardarConsultaBuroFormalizador(final String idUsuario, final Prospecto prospecto, final ConsultaBuro consultaBuro) throws FinanMadridException;
	
	
}
