package finanmadrid.dominio.autorizaciones.detalleSolicitud.scoring;

import java.util.List;

import finanmadrid.beans.autorizaciones.SolicitudAsignadaBean;
import finanmadrid.beans.autorizaciones.SolicitudBean;
import finanmadrid.comun.dominio.buroCredito.scoring.CuentasSolicitanteVO;
import finanmadrid.comun.dominio.buroCredito.scoring.DatosScoringVO;
import finanmadrid.comun.dominio.buroCredito.scoring.DatosSolicitanteVO;
import finanmadrid.constantes.AutorizacionesConstantes.TipoScoring;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.autorizaciones.detalleSolicitud.ScoringForm;
import finanmadrid.persistencia.pojo.FmatFtValorDatoBuroFormaliza;
import finanmadrid.persistencia.pojo.FmatfTParametrosScoring;
import finanmadrid.persistencia.pojo.NvoScoringOperacion;
import finanmadrid.persistencia.pojo.SqlAperturaConsulta;
import finanmadrid.persistencia.pojo.SqlSolicitudAsignada;
import finanmadrid.persistencia.pojo.VwSolicitanteFisico;

/**
 * 
 * @author amarroqu
 */
public interface NvoScoringService {
	/**
	 * Guarda los datos de ValorDatoBuro, en caso de que ya existan elementos
	 * con el mismo idProsOper en las tablas ValorDatoBuro, Base100Buro y
	 * ScoringBuro los elimina.
	 * 
	 * @param idProsOper
	 * @throws FinanMadridException
	 */
	public void extraeDatosBurosAut(Long idProsOper, String parametroPrueba) throws ValidationException, FinanMadridException;
	
	public DatosScoringVO construirDatosSolicitante(Long idProsOper) throws ValidationException, FinanMadridException ;

	public NvoScoringOperacion ejecutarNvoScoringApertura(Long idProsOper, DatosScoringVO datosScoring)	throws FinanMadridException, ValidationException;
	public DatosSolicitanteVO buscarMejorAval(DatosScoringVO datosScoring);
	public DatosSolicitanteVO buscarTitular(DatosScoringVO datosScoring);
	
	public DatosSolicitanteVO buscarDatosDictamenInd(NvoScoringOperacion scoringOperacion, Long idRol);
	public NvoScoringOperacion buscarDatosDictamenOp(Long idProsOper);
	public boolean validarStatusesOp(Long idProsOper);
	public FmatfTParametrosScoring obtenerParametrosScoring();
	public void ejecutarNvoScoringAutor(final Long idProsOper, DatosScoringVO datosScoring,boolean mancomunar) throws FinanMadridException, ValidationException;
	public List <CuentasSolicitanteVO> buscarCuentasSolicitante(Long idScoringIndividual);
	public String validarDatosRequeridosScoring(Long idProsOper) throws ValidationException, FinanMadridException;
	public String generaAtributoColorCP( Double capacidadPago);
	public Double consultarMontoFinanciado(final Long idProsOper) throws FinanMadridException;
	public List<SqlAperturaConsulta> consultarSolicitudes ( final SolicitudBean solicitudBean) throws FinanMadridException ;

	void ejecutarNvoScoringRepro(Long idProsOper, DatosScoringVO datosScoring,
			boolean mancomunar) throws FinanMadridException,
			ValidationException;
	public List<SqlSolicitudAsignada> consultarSolicitudes(final SolicitudAsignadaBean solicitudAsignadaBean, final int index, final int tamanioPagina) throws FinanMadridException ;


	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public String obtenerVariablesCuentasRecientesAperturaTitular (Long idProsOper,String rol, Long idPersona, ScoringForm forma) throws FinanMadridException;
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public String obtenerVariablesDeRiesgoUtilizacionLrTitular (Long idProsOper,String rol, Long idPersona, ScoringForm forma) throws FinanMadridException;
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public String obtenerVariablesDeRiesgoConsumidorFinalTitular (Long idProsOper,String rol, Long idPersona, ScoringForm forma) throws FinanMadridException;
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public String obtenerVariablesDeRiesgoConsultasBcTitular (Long idProsOper,String rol, Long idPersona, ScoringForm forma) throws FinanMadridException;
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public String obtenerVariablesCreditoTitular (Long idProsOper,String rol, Long idPersona, ScoringForm forma) throws FinanMadridException;
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public Long obtenerEvaluacionFinalScoreTitular (Long idProsOper, String engancgeVariable, ScoringForm forma) throws FinanMadridException;
	/**
	 * 
	 * @param idProsOper
	 * @param oficina
	 * @return
	 * @throws FinanMadridException
	 */
	public Long obtenerEstadoScoreTitular (Long idProsOper, ScoringForm forma) throws FinanMadridException;
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public Long obtenerBCScoreTitular (Long idProsOper, ScoringForm forma) throws FinanMadridException;
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public Long obtenerCapacidadPagoScoreTitular (Long idProsOper, ScoringForm forma) throws FinanMadridException;
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public Long obtenerEngancheScoreTitular (Long idProsOper, String engancheVariable, ScoringForm forma) throws FinanMadridException;
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public Long obtenerArraigoLaboralScoreTitular (Long idProsOper, ScoringForm forma) throws FinanMadridException;
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public Long obtenerTipoEmpleoScoreTitular (Long idProsOper, ScoringForm forma) throws FinanMadridException;
	/**
	 * 
	 * @param idProsOper
	 * @param rol
	 * @param idPersona
	 * @param forma
	 * @return
	 * @throws FinanMadridException
	 */
	public String obtenerEvaluacionFinalVariablesRiesgoTitular (Long idProsOper,String rol, Long idPersona, ScoringForm forma) throws FinanMadridException;
	/**
	 * 
	 * @param idProsOper
	 * @param forma
	 * @return
	 * @throws FinanMadridException
	 */
	public Long obtenerMontoFinanciarTitular (Long idProsOper, ScoringForm forma) throws FinanMadridException;

	/**
	 * 
	 * @param fmatFtControlScoringNuevo
	 * @return
	 * @throws FinanMadridException
	 */
	public void guardarControlScoringSubprime(Long idProsOper, TipoScoring tipoScoring) throws FinanMadridException;
	
	/**
	 * 
	 * @param idProsOper
	 * @param rol
	 * @param idPersona
	 * @param forma
	 * @return
	 * @throws FinanMadridException
	 */
	public String obtenerEvaluacionFinalVariablesRiesgoTitularFormaliza(Long idProsOper,String rol, Long idPersona, ScoringForm forma) throws FinanMadridException;

	/**
	 * 
	 * @param idProsOper
	 * @param parametroPrueba
	 * @throws ValidationException
	 * @throws FinanMadridException
	 */
	public void extraeDatosBurosAutFormaliza(Long idProsOper, String parametroPrueba) throws ValidationException, FinanMadridException;
	
	/**
	 * 
	 * @param idProsOper
	 * @param solicitantesList
	 * @return
	 * @throws finanmadrid.exceptions.ValidationException
	 * @throws FinanMadridException
	 */
	public List<FmatFtValorDatoBuroFormaliza> estructurarDatosParaCalculoFormalizacion(Long idProsOper, List<VwSolicitanteFisico> solicitantesList) throws finanmadrid.exceptions.ValidationException, FinanMadridException;
	
}
