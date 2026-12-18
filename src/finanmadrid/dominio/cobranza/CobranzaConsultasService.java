package finanmadrid.dominio.cobranza;

import java.util.Date;
import java.util.List;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.pojo.FmatfTHistoricoCartera;
import finanmadrid.persistencia.pojo.SqlDemograficosCobranza;
import finanmadrid.persistencia.pojo.SqlRepartoCobranza;
import finanmadrid.persistencia.pojo.SqlSaldosCobranza;
import finanmadrid.persistencia.pojo.reportes.SqlWelcomeCarteraCobranza;

public interface CobranzaConsultasService {

	/**
	 * 
	 * @param dend
	 * @param lista
	 * @throws FinanMadridException
	 */
	public void guardarRepartoDeCartera(Date dend, List<SqlRepartoCobranza> lista)throws FinanMadridException;
	
	/**
	 * 
	 * @param dend
	 * @return
	 * @throws FinanMadridException
	 */
	public FmatfTHistoricoCartera guardarCambioPeriodoCobranza(Date dend) throws FinanMadridException;
	
	/**
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
	public List <SqlRepartoCobranza> consultarUniversoRepartoCobranza()throws FinanMadridException;

	/**
	 * 
	 * @param lista
	 * @param maxIDhistorico
	 * @throws FinanMadridException
	 */
	public void guardarRepartoDetalleCobranza(List <SqlRepartoCobranza> lista, Long maxIDhistorico) throws FinanMadridException;
	
	/**
	 * 
	 * @param lista
	 * @param maxIDhistorico
	 * @throws FinanMadridException
	 */
	public void guardarRepartoRelacionDetalleCobranza(List <SqlRepartoCobranza> lista, Long maxIDhistorico) throws FinanMadridException;
	
	/**
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
	public List <SqlWelcomeCarteraCobranza> consultarCurrentUniverso() throws FinanMadridException;
	/**
	 * 
	 * @param lista
	 * @param maxIDhistorico
	 * @throws FinanMadridException
	 */
	public void guardarCurrentRepartoDetalleCobranza(List <SqlWelcomeCarteraCobranza> lista, Long maxIDhistorico) throws FinanMadridException;
	/**
	 * 
	 * @param lista
	 * @param maxIDhistorico
	 * @throws FinanMadridException
	 */
	public void guardarCurrentRepartoRelacionDetalleCobranza(List <SqlWelcomeCarteraCobranza> lista, Long maxIDhistorico) throws FinanMadridException;

	/**
	 * 
	 * @param idCobranza
	 * @param lista
	 * @throws FinanMadridException
	 */
	public void guardarRepartoCurrent(Long idCobranza,List <SqlWelcomeCarteraCobranza> lista) throws FinanMadridException;

	/**
	 * 
	 * @param 
	 * @throws FinanMadridException
	 */
	public void guardarCronCurrent() throws FinanMadridException;
	
	/**
	 * 
	 * @param idOper
	 * @param ActividadCobranza
	 * @param RespuestaCliente
	 * @param SeguimientoCobranza
	 * @param Usuarios
	 * @param comentario
	 * @param fecha
	 * @param fechaPromesa
	 * @param montoPromesa
	 * @throws ValidationException
	 * @throws FinanMadridException
	 */
	public void guardarMasivoCobranza(
			 final Long idOper
			,final String ActividadCobranza
			,final String RespuestaCliente
			,final String SeguimientoCobranza
			,final String Usuarios
			,final String comentario
			,final String fecha
			,final String fechaPromesa
			,final String montoPromesa
			
	) throws ValidationException,FinanMadridException;
	
	public List<SqlSaldosCobranza> consultaSaldosCob() throws FinanMadridException;
	public List<SqlDemograficosCobranza> consultaDemograficosCob() throws FinanMadridException;
	public String consultarPathArchivos(String clave) throws FinanMadridException ;
	public String cargarArchivoCobra(boolean envioFtp,String path, String pathFtp, Date fechaNombreArchivo,String tipoArchivo,boolean completo)throws FinanMadridException;
	/**
	 * 
	 * @param idUsuario
	 * @param idBucket
	 * @param fechaEntrada
	 * @throws ValidationException
	 * @throws FinanMadridException
	 */
	public void guardarMasivoCalculadoAsignado(Long idUsuario, Long idBucket,String fechaEntrada) throws ValidationException,FinanMadridException;
	/**
	 * 
	 * @param idUsuario
	 * @param idBucket
	 * @throws ValidationException
	 * @throws FinanMadridException
	 */
	public void guardarMasivoCondonado(Long idUsuario, Long idBucket) throws ValidationException,FinanMadridException;
	
	
	/**
	 * 
	 * @param idOper
	 * @param numeroRecibo
	 * @param idUsuario
	 * @param pendienteActual
	 * @param actualMoratorioPagado
	 * @return
	 * @throws ValidationException
	 * @throws FinanMadridException
	 */
	public boolean guardarIndicadorReversosMoratorios(Long idOper, Long numeroRecibo, Long idUsuario, Double pendienteActual, Double actualMoratorioPagado) throws ValidationException,FinanMadridException;

	/**
	 * 
	 * @param idUsuario
	 * @param fechaEntrada
	 * @param idOper
	 * @param numeroRecibo
	 * @throws ValidationException
	 * @throws FinanMadridException
	 */
	public void guardarIndividualCalculadoAsignado(Long idUsuario, String fechaEntrada,Long idOper, Long numeroRecibo) throws ValidationException,FinanMadridException;
}
