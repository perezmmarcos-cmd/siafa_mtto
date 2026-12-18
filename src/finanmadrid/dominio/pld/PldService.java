package finanmadrid.dominio.pld;

import java.util.Date;
import java.util.List;

import finanmadrid.beans.pld.ConsultaAltoRiesgoPldBean;
import finanmadrid.beans.pld.ConsultaPldBean;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.pojo.DetCobros;
import finanmadrid.persistencia.pojo.Fisicas;
import finanmadrid.persistencia.pojo.FmatfTpldValidacion;
import finanmadrid.persistencia.pojo.Morales;
import finanmadrid.persistencia.pojo.SqlAccounts;
import finanmadrid.persistencia.pojo.SqlAddresses;
import finanmadrid.persistencia.pojo.SqlConsultaAltoRiesgoPld;
import finanmadrid.persistencia.pojo.SqlConsultaPld;
import finanmadrid.persistencia.pojo.SqlCustomers;
import finanmadrid.persistencia.pojo.SqlScoringPld;
import finanmadrid.persistencia.pojo.SqlTransactions;
import finanmadrid.persistencia.pojo.reportes.SqlReporteScreening;

public interface PldService {
	/**
	 * Consulta la informacion de TODAS solicitudes
	 */
	public List<SqlReporteScreening> consultaScreening() throws FinanMadridException;	
	/**
	 * Consulta la informacion de avales y titulares, junto a informacion de datos_per_niveles
	 */
	public List<SqlConsultaPld> consultaAvalesTitulares(ConsultaPldBean bean) throws FinanMadridException;
	/**
	 * Guarda el dictamen del pld 'prevencion de lavado de dinero'
	 */
	public void guardarDictamenPLD(FmatfTpldValidacion fmatfTpldValidacion) throws FinanMadridException;
	
	/**
	 * consultaAccounts para layout de omni  
	 * @param fechaInicial
	 * @param fechaFinal
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlAccounts> consultaAccounts(String fechaInicial, String fechaFinal) throws FinanMadridException ;
	
	/**
	 * consultaAddresses para layout de omni
	 * @param fechaInicial
	 * @param fechaFinal
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlAddresses> consultaAddresses(String fechaInicial, String fechaFinal) throws FinanMadridException ;
	/**
	 * consultaCustomers para layout de omni
	 * @param fechaInicial
	 * @param fechaFinal
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlCustomers> consultaCustomers(String fechaInicial, String fechaFinal) throws FinanMadridException ;
	/**
	 *  consultaTransactions para layout de omni
	 * @param fechaInicial
	 * @param fechaFinal
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlTransactions> consultaTransactions(String fechaInicial, String fechaFinal) throws FinanMadridException ;
	
	/**
	 * cargarArchivoAccounts para layout de omni
	 * @param path
	 * @param listaAccounts
	 * @throws FinanMadridException
	 */
	public void cargarArchivoAccounts(String path,List<SqlAccounts> listaAccounts, Date fechaNombreArchivo)throws FinanMadridException;
	/**
	 * cargarArchivoAddresses para layout de omni
	 * @param path
	 * @param listaAddresses
	 * @param fechaNombreArchivo
	 * @throws FinanMadridException
	 */
	public void cargarArchivoAddresses(String path, List<SqlAddresses> listaAddresses, Date fechaNombreArchivo)throws FinanMadridException;
	/**
	 * cargarArchivoCustomers para layout de omni
	 * @param path
	 * @param listaCustomers
	 * @param fechaNombreArchivo
	 * @throws FinanMadridException
	 */
	public void cargarArchivoCustomers(String path ,List<SqlCustomers> listaCustomers, Date fechaNombreArchivo)throws FinanMadridException;
	/**
	 * cargarArchivoTransactions para layout de omni
	 * @param path
	 * @param listaTransactions
	 * @param fechaNombreArchivo
	 * @throws FinanMadridException
	 */
	public void cargarArchivoTransactions(String path, List<SqlTransactions> listaTransactions, Date fechaNombreArchivo)throws FinanMadridException;
	/**
	 * consultarPathArchivos para layout de omni
	 * @return
	 * @throws FinanMadridException
	 */
	public String consultarPathArchivos() throws FinanMadridException;
	/**
	 * ejecutarSpTransaction de archivos de omni
	 * @param fechaInicial
	 * @param fechaFinal
	 * @throws FinanMadridException
	 */
//	public void ejecutarSpTransaction(String fechaInicial, String fechaFinal)  throws FinanMadridException;
	
	/**
	 * consultarEncabezadosOmni
	 * @param idParametro
	 * @return
	 * @throws FinanMadridException
	 */
	public String consultarEncabezadosOmni(Long idParametro) throws FinanMadridException ;
	
	/**
	 * generacion inicial de folios para cobros
	 * @param referencia
	 * @throws FinanMadridException
	 */
	public void guardarIdentificadorCobroCnbv(String referencia) throws FinanMadridException;
	
	/**
	 * obtención de los registros que no han sido actualizados por el proceso de secuencia incremental de indices de la cnbv
	 * @param
	 * @return
	 * @throws FinanMadridException
	 */
	public List<DetCobros> consultarRegistrosSinConsecutivo() throws FinanMadridException;

	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlScoringPld> consultarScoringPld(Long idProsOper) throws FinanMadridException;
	
	/**
	 * 
	 * @param idProsOper
	 * @param lista
	 * @return
	 * @throws FinanMadridException
	 */
	public Double consultarCalificacionScoringPld(Long idProsOper, List<SqlScoringPld> lista) throws FinanMadridException,ValidationException;
	
	/**
	 * 
	 * @param score
	 * @return
	 * @throws FinanMadridException
	 */
	public Long consultarRangoScoringPld(Double score) throws FinanMadridException;
	
	/**
	 * 
	 * @param idProsOper
	 * @param scoreRango
	 * @param calificacionScoring
	 * @throws FinanMadridException
	 */
	public void guardarRangoScoringPld(Long idProsOper, Long scoreRango, Double calificacionScoring) throws FinanMadridException;
	
	/**
	 * 
	 * @param idProsOper
	 * @throws FinanMadridException
	 */
	public void guardarPesoActividad(Long idProsOper) throws FinanMadridException;
	
	/**
	 * 
	 * @param idProsOper
	 * @throws FinanMadridException
	 */
	public void guardarPesoLocalidad(Long idProsOper, Long localidad, Long locSugerida) throws FinanMadridException;	
	
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public String consultarImpresionDictamenPld(Long idProsOper) throws FinanMadridException;
	
	/**
	 * Consulta la informacion de titulares de alto riesgo
	 */
	public List<SqlConsultaAltoRiesgoPld> consultaAltoRiesgo(ConsultaAltoRiesgoPldBean bean) throws FinanMadridException;
	
	/**
	 * Consulta la informacion de titulares de alto riesgo con estatus Vigente
	 */
	public List<SqlConsultaAltoRiesgoPld> consultaAltoRiesgo() throws FinanMadridException;
	
	/**
	 * Envía un correo electrónico al grupo PLD cuando se registra una operación inusual y/o preocupante
	 */
	public void envioCorreoOperaciones(Long tipo, String idProsOper, Long inusualidad, String descripcion) throws FinanMadridException;
	
	public void validarLocalidad(Long localidad) throws FinanMadridException;
	
	
	public void guardarPldApertura(
			Long   OrigenRecursosTitular,
			
			String TipoManejoEfectivo,
			String RecursoDestinatario,
			String RelacionClienteTercero,
			String RazonTercero,
			String AportacionUnicaTercero,
			String ClientePoliExpuesto,
			String NombreAsociaExpuesto,

			Long   OrigenRecursosAval,
			String AvalPoliExpuesto,
			String NombreAsociaExpuestoAval,
			
			Long   IdProsOper,
			
			String politiExpTitular_SI_NO,
			String politiExpSocio_SI_NO,
			String politiExpAval_SI_NO,
			String politiExpSocio_aval_SI_NO,
			
			String EfectivoOtros,
			String PropiedadClientesTerceros,
			
			String CargoAsociaExpuesto,
			String CargoAsociaExpuestoAval,
			String entidad,
			
			String nombre,
			String paterno,
			String materno,
			Long cboParientesPep,
			Long cboPuestoPepExtranjero,
			String relacionExtranjero,
			Long idPuestoPep
			
			) throws FinanMadridException;
	
	
	
	public List<Fisicas> consultarFisicas(String nombre, String  paterno, String materno, String rfc) throws FinanMadridException;
	public void guardarFisicas(String nombre, String  paterno, String materno, String rfc, Long idPersona,String fechaNacimiento) throws FinanMadridException;
	
	public void eliminarAutorizacionPld(Long idProsOper) throws FinanMadridException;
	
	public void guardarProspectoOpera(Long idProsOper, String rfc) throws FinanMadridException;

	public List<Morales> consultarMorales(String razonSoacial, String rfc) throws FinanMadridException;
	
	public void guardarMorales(String razonSoacial, String rfc, Long idPersonaMoral) throws FinanMadridException;
	void envioCorreoOmni(String descripcion) throws FinanMadridException;	
}
