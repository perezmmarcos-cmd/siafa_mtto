package finanmadrid.dominio.cobranza;

import java.util.Date;
import java.util.List;

import finanmadrid.dominio.cobranza.SegCobraManejador.SearchSeg;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.forms.cobranza.AccionCobraForm;
import finanmadrid.forms.cobranza.SegCobranzaForm;
import finanmadrid.persistencia.pojo.AccionesCobranza;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.CobradorNombre;
import finanmadrid.persistencia.pojo.SqlAccionesCobranza;
import finanmadrid.persistencia.pojo.SqlGestionesAutomaticas;
import finanmadrid.persistencia.pojo.SqlSeguimientoCobranza;

public interface SegCobraService extends CobranzaService {

	/**
	 * Regresa un conteo de contratos con atrasos clasificados por tipo de cartera cobranza (Seguimiento cobranza)
	 * 
	 * @param contrato - numero de contrato
	 * @param nombre - nombre de cliente
	 * @param paterno - apellido paterno
	 * @param materno - apellido materno
	 * @param idCartera - id cartera de cobranza  del catalogo
	 * @param idEmpresaCobranza - id empresa externa de cobranza del catalogo 
	 * @param idCobrador - id cobrador (usuario de sistema asignado al area de cobranza)
	 * @param fechaGestion - fecha de gestion de cobranza
	 * @param pendiente - acciones de cobranza pendientes
	 * @param carteraActiva - indica si el tipo de cartera cobraza esta activa
	 * @return
	 * @throws FinanMadridException
	 */
	public Integer contarSeguimientoCobranza(final String contrato, final String nombre, final String paterno, final String materno, final Long idCartera, final Long idEmpresaCobranza, final Long idCobrador, final Date fechaGestion, final boolean pendiente, final boolean carteraActiva) throws FinanMadridException;
	
	/**
	 * Regresa una coleccion segmentada de contratos con atrasos clasificados por tipo de cartera cobranza (Seguimiento cobranza)
	 * 
	 * 
	 * @param contrato - numero de contrato
	 * @param nombre - nombre de cliente
	 * @param paterno - apellido paterno
	 * @param materno - apellido materno
	 * @param idCartera - id cartera de cobranza  del catalogo
	 * @param idEmpresaCobranza - id empresa externa de cobranza del catalogo 
	 * @param idCobrador - id cobrador (usuario de sistema asignado al area de cobranza)
	 * @param fechaGestion - fecha de gestion de cobranza
	 * @param pendiente - acciones de cobranza pendientes
	 * @param carteraActiva - indica si el tipo de cartera cobraza esta activa
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlSeguimientoCobranza> consultarSeguimientoCobranza(final String contrato, final String nombre, final String paterno, final String materno, final Long idCartera, final Long idEmpresaCobranza, final Long idCobrador, final Date fechaGestion, final boolean pendiente, final boolean carteraActiva, final int index, final int maxRows) throws FinanMadridException;
	
	public String validSeg(Date date);

//	public List<AccionesCobranza> lstPendAct(Long idUser);

	public void mkLstOperas(SegCobranzaForm bean, SearchSeg ss) throws FinanMadridException;

	public void mkContext(AccionCobraForm bean) throws FinanMadridException;

	public void mkDataOper(SegCobranzaForm bean);

	public List<SqlAccionesCobranza> mkLstAccOper(Long idOper);

	public void mkRelAct(AccionCobraForm fb) throws Exception;

	public void addAction(AccionCobraForm fb) throws FinanMadridException;

	public AccionesCobranza getLastAction(Long idOper);

	public List<CobradorNombre> getVisitadores(Long cvePerfil);

	public void asignaVisitadorAction(AccionCobraForm fb) throws FinanMadridException;

	public String getConsultarRetiroVehiculo(String idOper) throws FinanMadridException;

	public Long getConsultarDefinitivo(String idOper) throws FinanMadridException;

	public Long getConsultarGarantia(String idOper) throws FinanMadridException;

	public void eliminarGestionPagos();
	/***
	 * Busca el estatus de la operacion por medio de el numero de contrato
	 * 
	 * @param contrato
	 * @return
	 * @throws FinanMadridException
	 */
	public Long getConsultarOperacion(String contrato) throws FinanMadridException;

	/**
	 * 
	 * @param idOper
	 * @return
	 * @throws FinanMadridException
	 */
	public Integer contarGestionesAutomaticas(Long idOper) throws FinanMadridException;
	
	/**
	 * 
	 * @param idOper
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlGestionesAutomaticas> consultarGestionesAutomaticas(Long idOper) throws FinanMadridException;
	
	/**
	 * 
	 * @param idOper
	 * @param currentIndex
	 * @param pageSize
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlGestionesAutomaticas> consultarGestionesAutomaticas(Long idOper, Integer currentIndex, Integer pageSize) throws FinanMadridException;
	
	
	/**
	 * 
	 * @param idOper
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlGestionesAutomaticas> consultarPagosCobranza(Long idOper) throws FinanMadridException;

	
	/***
	 * devuelve cero en caso de que el contrato no sea existente
	 * @param conatrato
	 * @return
	 * @throws FinanMadridException
	 */
	public Long getConsultarContratoValido(String contrato) throws FinanMadridException;
	
	/***
	 * me regresa el idOper, porque en autorizaciones no existe idOper debido al negocio
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public Long getConsultarContratoValido(Long idProsOper)throws FinanMadridException;
	
	/**
	 * validar el pamatero de la solicitud
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public Long getConsultarSolicitudValida(Long idProsOper)throws FinanMadridException;
	
    /***
     * proporciona el tipo de persona fisico o moral
     * 
      * @param idProsOper
     * @return
     * @throws FinanMadridException
     */
     public Long getConsultarTipoPersona(Long idProsOper) throws FinanMadridException;
	
 	/**
 	 * 
 	 * @param idProsOper
 	 * @return
 	 * @throws FinanMadridException
 	 */
 	public String getFisicoExistente(Long idProsOper)throws FinanMadridException;
 	
 	/**
 	 * 
 	 * @param idProsOper
 	 * @return
 	 * @throws FinanMadridException
 	 */
 	public boolean getUsuarioRfcValido(Long idUsuario)throws FinanMadridException;
 	
 	/**
 	 * 
 	 * @param idProsOper
 	 * @return
 	 * @throws FinanMadridException
 	 */
 	public boolean getExisteBuroCredito(Long idProsOper)throws FinanMadridException;
 	
 	/**
 	 * 
 	 * @param idPersona
 	 * @return
 	 * @throws FinanMadridException
 	 */
 	public String getRfcPersona(Long idPersona)throws FinanMadridException;
 	
	/**
	 * 
	 * @param proceso
	 * @return
	 * @throws FinanMadridException
	 */
	public Long getValidaPeriodos(Long proceso)throws FinanMadridException;
	
 	/**
 	 * 
 	 * @param proceso
 	 * @return
 	 * @throws FinanMadridException
 	 */
 	public Long getIdPeriodo(Long proceso)throws FinanMadridException;
 	
 	
 	/**
 	 * 
 	 * @param idUsuario
 	 * @param idProsOper
 	 * @return
 	 * @throws FinanMadridException
 	 */
 	public boolean getPerfilValidoEliminaDocumentum(Long idUsuario, Long idProsOper)throws FinanMadridException;
 	
 	/**
 	 * 
 	 * @param idProsOper
 	 * @return
 	 * @throws FinanMadridException
 	 */
 	public boolean getActualizarPerfilControlaExpedientes(Long idProsOper)throws FinanMadridException;
 	
 	/**
 	 * 
 	 * @param idProsOper
 	 * @return
 	 * @throws FinanMadridException
 	 */
 	public boolean getActualizarPerfilAnalista(Long idProsOper)throws FinanMadridException; 	
 	
 	/**
 	 * 
 	 * @param idProsOper
 	 * @return
 	 * @throws FinanMadridException
 	 */
 	public boolean getPerfilUpExpediente(Long idProsOper)throws FinanMadridException;
 	
 	
 	/**
 	 * 
 	 * @param idProsOper
 	 * @return
 	 * @throws FinanMadridException
 	 */
 	public boolean getSeguroAutoExterno(Long idProsOper)throws FinanMadridException;
 	
 	/**
 	 * 
 	 * @param fecha
 	 * @return
 	 * @throws FinanMadridException
 	 */
 	public Long getEdad(String fecha)throws FinanMadridException;
 	
 	/**
 	 * 
 	 * @param fecha
 	 * @param idProsOper
 	 * @return
 	 * @throws FinanMadridException
 	 */
 	public String getVigenciaPoliza(String fecha, Long idProsOper) throws FinanMadridException;
 	/**
 	 * 
 	 * @param catUsuarios
 	 * @return
 	 * @throws FinanMadridException
 	 */
 	public Long getDeterminarTipoPantalla(CatUsuarios catUsuarios)throws FinanMadridException;
 	
 	/**
 	 * 
 	 * @param catUsuarios
 	 * @return
 	 * @throws FinanMadridException
 	 */
 	public boolean getControlPantallaContrasenia(CatUsuarios catUsuarios)throws FinanMadridException;
 	
 	/**
 	 * 
 	 * @param idRptConfidencial
 	 * @return
 	 * @throws FinanMadridException
 	 */
 	public String getInusualPreocupante(Long idRptConfidencial)throws FinanMadridException;
 	
 	/**
 	 * 
 	 * @param numeroContrato
 	 * @return
 	 * @throws FinanMadridException
 	 */
 	public String getNombreClienteXcontrato(String numeroContrato)throws FinanMadridException;
 	
 	/**
 	 * 
 	 * @param idProsOper
 	 * @return
 	 * @throws FinanMadridException
 	 */
 	public String getNombreClienteXsolicitud(Long idProsOper)throws FinanMadridException;
 	
 	/**
 	 * 
 	 * @param idUsuario
 	 * @return
 	 * @throws FinanMadridException
 	 */
 	public Long getNumeroSesiones(Long idUsuario)throws FinanMadridException;
 	
 	
 	/**
 	 * obtener el estatus de la solicitud, para validar en activaciones si se pinta o no el boton de IMPRESIÓN
 	 * @param tipo
 	 * @return
 	 * @throws FinanMadridException
 	 */
 	public boolean getEstatusValidoImpresion(Long tipo)throws FinanMadridException;
 	
 	/**
 	 * 
 	 * @param tipo
 	 * @return
 	 * @throws FinanMadridException
 	 */
 	public boolean getIdTipoBroker(Long tipo)throws FinanMadridException;
 	
 	/**
 	 * 
 	 * @param idProsOper
 	 * @return
 	 * @throws FinanMadridException
 	 */
 	public String getCaratulaPolizaAuto(Long idProsOper)throws FinanMadridException;
 	
 	/**
 	 * 
 	 * @param idProsOper
 	 * @return
 	 * @throws FinanMadridException
 	 */
 	public String getCaratulaPolizaVida(Long idProsOper)throws FinanMadridException;
 	
  	/**
 	 * 
 	 * @param idProsOper
 	 * @return
 	 * @throws FinanMadridException
 	 */
 	public boolean getSeguroGratisValida(Long idProsOper)throws FinanMadridException;

 	/**
 	 * 
 	 * @param idProsOper
 	 * @return
 	 * @throws FinanMadridException
 	 */
 	public Long getIdBroker(Long idProsOper) throws FinanMadridException;
 	public void actualizaStatusLlamada(AccionCobraForm fb) throws FinanMadridException ; 	
 	
 	public String getParticularFiscalActualDomici(Long idProsOper,String tipoDomicilio) throws FinanMadridException;	

 	/**
 	 * 
 	 * @param idUsuario
 	 * @return
 	 * @throws FinanMadridException
 	 */
 	public boolean getobtenerIdPerfil(Long idUsuario) throws FinanMadridException;

 	public boolean getobtenerCodigoPostal(Long idProsOper, String cp) throws FinanMadridException;
 	
 	public String getValidaCuentas(Long idProsOper) throws FinanMadridException;
 	
 	public String getPolizaPagada(String contrato) throws FinanMadridException;
 	
 	public String  getGuardarControlExpediente(Long idProsOper, Long idUsuario)throws FinanMadridException;
 	
	public Long  getConsultarTipoSolicitud(Long idProsOper)throws FinanMadridException;
	
 	
 	public Integer contarGestionesAutomaticasWelcome(Long idOper) throws FinanMadridException;
 	
	public List<SqlGestionesAutomaticas> consultarGestionesAutomaticasWelcome(Long idOper) throws FinanMadridException;

	public boolean getFormatoMoral(Long idProsOper, Long idPersona)throws FinanMadridException;

	public Long getAccion1(Long idProsOper)throws FinanMadridException;
	
	public Long getAccion2(Long idProsOper)throws FinanMadridException;

	public Long getAccion3(Long idProsOper)throws FinanMadridException;

	public Long getAccion4(Long idProsOper)throws FinanMadridException;

	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public String getBotonRecursos(Long idProsOper)throws FinanMadridException;
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public String getBotonPeps(Long idProsOper)throws FinanMadridException;
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public Long getPerfilXusuario(Long idProsOper)throws FinanMadridException;
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public String getTipoReestructura(Long idProsOper, Long idUsuario)throws FinanMadridException;

	
	public boolean getValidaCartaSeguroVida(Long idProsOper)throws FinanMadridException;
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public boolean getValidaDomicilioReestructura(Long idProsOper)throws FinanMadridException;
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public boolean getValidaFormaPago(Long idProsOper)throws FinanMadridException;
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public boolean getLaboralReestructura(Long idProsOper)throws FinanMadridException;
	
	/**
	 * 
	 * @param idProsOper
	 * @param idUsuario
	 * @return
	 * @throws FinanMadridException
	 */
	public boolean getPerfilValidoRevisado(Long idProsOper, Long idUsuario)throws FinanMadridException;

}
