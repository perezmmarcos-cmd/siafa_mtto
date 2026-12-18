package finanmadrid.dominio.autorizaciones.detalleSolicitud.scoring;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.criterion.Order;

import finanmadrid.beans.apertura.CtasScoringBean;
import finanmadrid.beans.autorizaciones.PrescriptorBean;
import finanmadrid.beans.autorizaciones.SolicitudAsignadaBean;
import finanmadrid.beans.autorizaciones.SolicitudBean;
import finanmadrid.beans.cliente.ClienteBean;
import finanmadrid.comun.dominio.Str;
import finanmadrid.comun.dominio.buroCredito.BuroCreditoService;
import finanmadrid.comun.dominio.buroCredito.ParserRespuesta;
import finanmadrid.comun.dominio.buroCredito.autenticacion.elementosRespuesta.ConsultasEfectuadasVO;
import finanmadrid.comun.dominio.buroCredito.autenticacion.elementosRespuesta.CuentasVO;
import finanmadrid.comun.dominio.buroCredito.autenticacion.elementosRespuesta.RespuestaReporteVO;
import finanmadrid.comun.dominio.buroCredito.autenticacion.elementosRespuesta.ResumendelExpedienteVO;
import finanmadrid.comun.dominio.buroCredito.autenticacion.elementosRespuesta.ScoreVO;
import finanmadrid.comun.dominio.buroCredito.autenticacion.util.AutenticaBuroUtil;
import finanmadrid.comun.dominio.buroCredito.scoring.CuentasSolicitanteVO;
import finanmadrid.comun.dominio.buroCredito.scoring.DatosScoringVO;
import finanmadrid.comun.dominio.buroCredito.scoring.DatosSolicitanteVO;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.AutorizacionesConstantes;
import finanmadrid.constantes.AutorizacionesConstantes.CveDatoBuro;
import finanmadrid.constantes.AutorizacionesConstantes.TipoScoring;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.EstatusOperacion;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.catalogos.IndicadoresFinancierosManejador.IndicadorFinanciero;
import finanmadrid.dominio.catalogos.IndicadoresFinancierosService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.autorizaciones.detalleSolicitud.ScoringForm;
import finanmadrid.persistencia.filters.Filter.SortDirection;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.cliente.ProspectoFisicoSqlFilter;
import finanmadrid.persistencia.filters.credito.ConsultaValorBuroSqlFilter;
import finanmadrid.persistencia.filters.credito.ConsultaValorBuroUtilizacionLrFormalizaSqlFilter;
import finanmadrid.persistencia.filters.credito.ConsultaValorBuroUtilizacionLrSqlFilter;
import finanmadrid.persistencia.filters.credito.ConsultarRepetitivoEnTripartitoSqlFilter;
import finanmadrid.persistencia.filters.credito.ConsultasRecientesAperturaFormalizaSqlFilter;
import finanmadrid.persistencia.filters.credito.ConsultasRecientesAperturaSqlFilter;
import finanmadrid.persistencia.filters.credito.DetalleConsultaBuroFormalizaSqlFilter;
import finanmadrid.persistencia.filters.credito.DetalleConsultaBuroSqlFilter;
import finanmadrid.persistencia.filters.solicitud.ConsultaSolicitudesAperturaSqlFilter;
import finanmadrid.persistencia.filters.solicitud.SolicitudesPorCriterioPbaSqlFilter;
import finanmadrid.persistencia.filters.solicitud.solicitantes.SolicitantesFisicosSqlFilter;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatRoles;
import finanmadrid.persistencia.pojo.Cotizaciones;
import finanmadrid.persistencia.pojo.DatosPerNiveles;
import finanmadrid.persistencia.pojo.DetalleCartera;
import finanmadrid.persistencia.pojo.Domicilios;
import finanmadrid.persistencia.pojo.Empleos;
import finanmadrid.persistencia.pojo.Fisicas;
import finanmadrid.persistencia.pojo.FmatFtBurosAutentFormaliza;
import finanmadrid.persistencia.pojo.FmatFtCatTipoScoring;
import finanmadrid.persistencia.pojo.FmatFtControlScoring;
import finanmadrid.persistencia.pojo.FmatFtDetalleConsultasFormal;
import finanmadrid.persistencia.pojo.FmatFtScoringTripartito;
import finanmadrid.persistencia.pojo.FmatFtValorDatoBuroFormaliza;
import finanmadrid.persistencia.pojo.FmatfTCatMop;
import finanmadrid.persistencia.pojo.FmatfTCatNvoDictamen;
import finanmadrid.persistencia.pojo.FmatfTCruceDictamenes;
import finanmadrid.persistencia.pojo.FmatfTCruceDictamenesId;
import finanmadrid.persistencia.pojo.FmatfTCtasScoringIndiv;
import finanmadrid.persistencia.pojo.FmatfTCtasScoringIndivId;
import finanmadrid.persistencia.pojo.FmatfTMatrizBCScore;
import finanmadrid.persistencia.pojo.FmatfTParametrosScoring;
import finanmadrid.persistencia.pojo.FmatfTScoringIndividual;
import finanmadrid.persistencia.pojo.FmatftTDetalleConsultasBuro;
import finanmadrid.persistencia.pojo.FmatftTDetalleConsultasBuroAval;
import finanmadrid.persistencia.pojo.NvoScoringOperacion;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.SqlAperturaConsulta;
import finanmadrid.persistencia.pojo.SqlConsultaRepetitivos;
import finanmadrid.persistencia.pojo.SqlIndicadorFinancieroCotizacion;
import finanmadrid.persistencia.pojo.SqlSolicitudAsignada;
import finanmadrid.persistencia.pojo.ValorDatoBuro;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.pojo.VwConsultaAvales;
import finanmadrid.persistencia.pojo.VwMontoFinanciado;
import finanmadrid.persistencia.pojo.VwProsAccesoriosFinanciados;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;
import finanmadrid.persistencia.pojo.VwSolicitanteFisico;
import finanmadrid.persistencia.pojo.VwSolicitud;
import finanmadrid.persistencia.pojo.cliente.SqlProspectosFisicos;
import finanmadrid.persistencia.pojo.reportes.SqlConsultaValor;
import finanmadrid.persistencia.pojo.reportes.SqlConsultaValorUtilizacionLr;
import finanmadrid.persistencia.pojo.reportes.SqlConsultasRecientesApertura;
import finanmadrid.persistencia.pojo.reportes.SqlDetalleConsultaBuro;
import finanmadrid.persistencia.pojo.tarifas.CondicionesTarifa;
import finanmadrid.persistencia.pojo.tarifas.RelTarifaVariante;
import finanmadrid.persistencia.servicios.FilterService;
import finanmadrid.util.Tool;
import hildebrando.framework.util.FechaUtil;
/**
 * 
 * 
 * @author 
 */
@SuppressWarnings("unchecked")
public class NvoScoringManejador extends SiafaManejador implements NvoScoringService {
	private static final Log log = LogFactory.getLog(NvoScoringManejador.class);

	private FilterService filterService;
	private IndicadoresFinancierosService indicadoresFinancierosManejador;
	private BuroCreditoService buroCreditoManejador;
	
	
	 public List<SqlAperturaConsulta> consultarSolicitudes( final SolicitudBean solicitudBean) throws FinanMadridException {
		 
		 final PrescriptorBean prescriptorBean = new PrescriptorBean();
		 final ClienteBean clienteBean =new ClienteBean (); 
		 final boolean restringeOficina = false;
		 List<SqlAperturaConsulta> solicitudesList = new ArrayList<SqlAperturaConsulta>();
			log.debug("Consultando solicitudes...");
		 
			try {
				DatosPerNiveles nivelesUsuario = new DatosPerNiveles();
				clienteBean.setTipoPersona(1L);
				 
				ConsultaSolicitudesAperturaSqlFilter sqlfilter = new ConsultaSolicitudesAperturaSqlFilter(solicitudBean, prescriptorBean, clienteBean, nivelesUsuario,restringeOficina);
				sqlfilter.setSort("po.fecha_entrada", SortDirection.DESCENDENTE);
				solicitudesList = (List<SqlAperturaConsulta>) filterService.findBySqlFilter(sqlfilter);
			}catch(Exception e){
				throw new FinanMadridException(e, "error.general", "Error al consultar estatus solicitud");
			}
		return solicitudesList;
			
		}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.autorizaciones.detalleSolicitud.scoring.ScoringService#consultarScoring(java.lang.Long)
	 */
//	@Override
	public Double consultarMontoFinanciado(final Long idProsOper) throws FinanMadridException {
		log.debug("Consultando monto financiado");
		try {
			VwMontoFinanciado vwMontoFinanciado = (VwMontoFinanciado)findUniqueByProperty("idProsOper", idProsOper, VwMontoFinanciado.class); 
			if(vwMontoFinanciado!=null && vwMontoFinanciado.getMonto()!=null)
				return vwMontoFinanciado.getMonto();
			else
				return 0.0;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error al consultar scorig");
		}
	}
	
	/**
	 * 
	 * @param idProsOper
	 * @throws ValidationException
	 * @throws FinanMadridException
	 */

	
	public FmatfTParametrosScoring obtenerParametrosScoring(){
		FmatfTParametrosScoring parametros = (FmatfTParametrosScoring) findById(1L, FmatfTParametrosScoring.class);
		FmatfTParametrosScoring resultado  = new FmatfTParametrosScoring();
		
		resultado.setCapacidadPago(parametros.getCapacidadPago());
		resultado.setIngresosMinimos(parametros.getIngresosMinimos());
		resultado.setMontoCredCtasPre(parametros.getMontoCredCtasPre());
		resultado.setPctMinAmex(parametros.getPctMinAmex()/100);
		resultado.setPctMinHipotecario(parametros.getPctMinHipotecario()/100);
		resultado.setPctMinPagosFijos(parametros.getPctMinPagosFijos()/100);
		resultado.setPctMinRevolvente(parametros.getPctMinRevolvente()/100);
		resultado.setPctNumCuentasRech(parametros.getPctNumCuentasRech()/100);
		resultado.setPctRiesgoVivoRech(parametros.getPctRiesgoVivoRech()/100);
		return resultado;
	}
	public String validarDatosRequeridosScoring(Long idProsOper) throws ValidationException, FinanMadridException {
		String respuesta="";;
		SolicitantesFisicosSqlFilter solicitantesSqlFilter = new SolicitantesFisicosSqlFilter(idProsOper, Rol.TITULAR.getIdLong(), Rol.AVAL.getIdLong());
		List<VwSolicitanteFisico> solicitantesList = (List<VwSolicitanteFisico>) filterService.findBySqlFilter(solicitantesSqlFilter);

		VwSolicitud solicitud = (VwSolicitud) findById(idProsOper, VwSolicitud.class);
		if(solicitud==null ||solicitud.getCotizacion()==null)
			return "Esta operacion no tiene inf. de cotizacion, no se puede realizar el scoring";
		for (VwSolicitanteFisico solicitanteFisico : solicitantesList) {
			if (solicitanteFisico.getProspectoFisico() != null) {
				if(solicitanteFisico.getBurosAutenticados() == null ||solicitanteFisico.getBurosAutenticados().getIdAutenticacion()==null)
					return "La operacion no tiene inf. de consulta a Buro del solicitante: "+solicitanteFisico.getId().getFisica().getRfc()+", debe ejecutar consulta primero";
				if(solicitanteFisico.getInfEconomica()==null)
					return "Esta operacion no tiene inf. de ingresos, no se puede realizar el scoring";
				if(solicitanteFisico.getEmpleo().getIdEmpleo()==null)
					return "Esta operacion no tiene inf. de empleos, no se puede realizar el scoring";
				if(solicitanteFisico.getDomicilio()==null)
					return "Esta operacion no tiene inf. de domicilio, no se puede realizar el scoring";
			}
		}
		return respuesta;
	}
	/**
	 * Se consulta la información enviada por buro de credito y se deposita, en
	 * formato propuesto por AIS, en la BD.
	 * 
	 * @throws FinanMadridException
	 */
	public DatosScoringVO construirDatosSolicitante(Long idProsOper) throws ValidationException, FinanMadridException {
		DatosScoringVO datosScoring = new DatosScoringVO();
		
		SolicitantesFisicosSqlFilter solicitantesSqlFilter = new SolicitantesFisicosSqlFilter(idProsOper, Rol.TITULAR.getIdLong(), Rol.AVAL.getIdLong());
		List<VwSolicitanteFisico> solicitantesList = (List<VwSolicitanteFisico>) filterService.findBySqlFilter(solicitantesSqlFilter);

		VwSolicitud solicitud = (VwSolicitud) findById(idProsOper, VwSolicitud.class);
		
		for (VwSolicitanteFisico solicitanteFisico : solicitantesList) {
			if (solicitanteFisico.getProspectoFisico() != null) {
				datosScoring.getSolicitantes().add(crearDatosPersonaFisica(idProsOper, solicitanteFisico));
			}
		}
		
		datosScoring.setProspectoOperaciones(solicitud.getProspectoOperacion());
		datosScoring.setMensualidad(solicitud.getCotizacion().getMensualidad());
		log.debug("Mensualidad de la solicitud:" +datosScoring.getMensualidad().toString() );
		return datosScoring;
	}
	private Integer consultaBCScore(Long idProsOper, Long idPersona) throws ValidationException, FinanMadridException {
		Integer bcScore= null;
		
		SolicitantesFisicosSqlFilter solicitantesSqlFilter = new SolicitantesFisicosSqlFilter(idProsOper, Rol.TITULAR.getIdLong(), Rol.AVAL.getIdLong());
		List<VwSolicitanteFisico> solicitantesList = (List<VwSolicitanteFisico>) filterService.findBySqlFilter(solicitantesSqlFilter);

		for (VwSolicitanteFisico solicitanteFisico : solicitantesList) {
			if (solicitanteFisico.getProspectoFisico() != null) 
				if(solicitanteFisico.getId().getFisica().getIdPersona().longValue() == idPersona.longValue())
					if(solicitanteFisico.getBurosAutenticados()!=null){
						RespuestaReporteVO respuestaReporteVO = ParserRespuesta.parsea(solicitanteFisico.getBurosAutenticados().getCadRecibida());
						for (ScoreVO score : respuestaReporteVO.getScores()) 
							bcScore = new Integer(score.getValordeScore());
					}
		}
		return bcScore; 
	}
	void eliminarRegistrosScoring(Long idProsOper) throws FinanMadridException, ValidationException {
//		Elimina scoring operacion
		List<FmatfTScoringIndividual> listScoringIndivAnt = (List<FmatfTScoringIndividual>) findByProperty("scoringOperacion.prospectoOperaciones.idProsOper", idProsOper, FmatfTScoringIndividual.class);
		for (FmatfTScoringIndividual scoringIndividual : listScoringIndivAnt) {
			eliminar(scoringIndividual);
		}

//		this.flush();
	}
	/**
	 * 
	 * @param idProsOper
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	@Override
	public NvoScoringOperacion ejecutarNvoScoringApertura(final Long idProsOper, DatosScoringVO datosScoring ) throws FinanMadridException, ValidationException {
		log.debug("Ejecutando Scoring Operacional de la solicitud " + idProsOper + "...");
		NvoScoringOperacion scoringOperacion =null;
		boolean solicitanteFallecido = false;
		try {
			FmatfTParametrosScoring parametrosScoring = obtenerParametrosScoring();
			
			List<FmatfTScoringIndividual> scoringIndivList  = (List<FmatfTScoringIndividual>)new ArrayList();
			for (DatosSolicitanteVO solicitante : datosScoring.getSolicitantes()){
				solicitante.setCapacidadPago( calcularCapacidadPago(solicitante,false) );
				FmatfTScoringIndividual scoring = calcularScoringIndiv(solicitante, idProsOper,parametrosScoring, solicitante.getCapacidadPago());
				solicitante.setDictamen(new FmatfTCatNvoDictamen(scoring.getDictamen().getIdDictamen()));
				
				scoringIndivList.add(scoring);
				if(solicitante.getBcScore().intValue() ==-1)//uno de los solicitantes esta fallecido
					solicitanteFallecido= true;
			}
			
			scoringOperacion = (NvoScoringOperacion) findUniqueByProperty("prospectoOperaciones.idProsOper", idProsOper, NvoScoringOperacion.class);
			if (scoringOperacion == null) {
				scoringOperacion = new NvoScoringOperacion();
				scoringOperacion.setProspectoOperaciones(datosScoring.getProspectoOperaciones());
			}
			scoringOperacion.setMensualidad(datosScoring.getMensualidad());
			
			DatosSolicitanteVO mejorAval = buscarMejorAval(datosScoring);
			DatosSolicitanteVO titular = buscarTitular(datosScoring);
			
//			si hay mejor aval el dictamen de la operacion es el resultado del cruce con los dos dictamenes
			if(mejorAval!=null){
				FmatfTCatNvoDictamen dictamenTitular   = new FmatfTCatNvoDictamen (titular.getDictamen().getIdDictamen());
				FmatfTCatNvoDictamen dictamenAval	= new FmatfTCatNvoDictamen (mejorAval.getDictamen().getIdDictamen());
				FmatfTCruceDictamenesId id = new FmatfTCruceDictamenesId(dictamenTitular,dictamenAval);   
				FmatfTCruceDictamenes cruce = (FmatfTCruceDictamenes) this.findById(id, FmatfTCruceDictamenes.class);
				
				scoringOperacion.setDictamen(cruce.getDictamenFinal());
				scoringOperacion.setMejorAvalista(mejorAval.getSolicitante());
			}else{
				scoringOperacion.setDictamen(titular.getDictamen());
				scoringOperacion.setMejorAvalista(null);
			}
			
			//aunque tenga aval por ser la primera vez, los datos se quedan en cero 
//			scoringOperacion.setMensualidad(0.0);
			scoringOperacion.setIngresos(0.0);
			scoringOperacion.setCompromisosBuro(0.0);
			scoringOperacion.setCapacidadPago(0.0);
			
			//Elimina registros anteriores de cuentas y scoring individual 
			List<FmatfTScoringIndividual> listScoringIndivAnt = (List<FmatfTScoringIndividual>) findByProperty("scoringOperacion.prospectoOperaciones.idProsOper", 
					idProsOper, FmatfTScoringIndividual.class);
			for (FmatfTScoringIndividual scoringIndividual : listScoringIndivAnt) {
				List<FmatfTCtasScoringIndiv> listCuentas = (List<FmatfTCtasScoringIndiv>) findByProperty("id.idScoringIndividual", scoringIndividual.getIdScoringIndividual(), FmatfTCtasScoringIndiv.class);
				for(FmatfTCtasScoringIndiv cta: listCuentas){
					eliminar(cta);
				}
				eliminar(scoringIndividual);
			}

			//si hay algun solicitante fallecido el dictamen de la operacion se va a rechazado
			if(solicitanteFallecido)
				scoringOperacion.setDictamen(new FmatfTCatNvoDictamen (3L));
			guardar(scoringOperacion);
			
			for(FmatfTScoringIndividual scoringInd: scoringIndivList){
				scoringInd.setScoringOperacion(scoringOperacion);
				//guarda scoring individual
				guardar(scoringInd);
				log.debug("IDPERSONA "  + scoringInd.getSolicitante().getIdPersona().toString());
				List<CuentasSolicitanteVO> cuentas = recuperaCuentas(scoringInd.getSolicitante().getIdPersona(),
						datosScoring.getSolicitantes(),idProsOper);
				//guarda cuentas de scoring individual
				guardaCuentas(scoringInd.getIdScoringIndividual(), cuentas);
			}
			
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			log.error("Error al ejecutar scoring operacional", e);
			throw new FinanMadridException(e, "error.general", "al ejecutar scoring operacional");
		}
			return scoringOperacion;
	}
	private List <CtasScoringBean> consulta3PeoresCuentas(FmatfTScoringIndividual scoringIndiv, Long idRol){
		List <CtasScoringBean> listaCuentas = new ArrayList<CtasScoringBean>();
		
				List <FmatfTCtasScoringIndiv> listaCtasScoring = new ArrayList<FmatfTCtasScoringIndiv>();
				
				listaCtasScoring= (List<FmatfTCtasScoringIndiv>) findByProperty("id.idScoringIndividual", scoringIndiv.getIdScoringIndividual(), 
						FmatfTCtasScoringIndiv.class, Order.desc("mop"));
				int contador =1;
				for(FmatfTCtasScoringIndiv cta: listaCtasScoring){
					CtasScoringBean ctaScoring = new CtasScoringBean();
					FmatfTCatMop mop = (FmatfTCatMop) findById(cta.getMop(), FmatfTCatMop.class);
					ctaScoring.setMop(mop.getDescripcion());
					
					ctaScoring.setSaldoVencido((cta.getSaldoVencido()==null?0.0:cta.getSaldoVencido()));
					ctaScoring.setTipoCuenta(cta.getTipoCuenta());
					listaCuentas.add(ctaScoring);
					if (contador ==3)
						break;
					else
						contador++;
				}
		return listaCuentas;
	}
	private void buscarIdsSolicitantes( List <DatosSolicitanteVO>  solicitantes,Long idScoring ){
		for (DatosSolicitanteVO solicitante : solicitantes ){
			List<FmatfTScoringIndividual> listScoreInd = (List<FmatfTScoringIndividual>) new ArrayList<FmatfTScoringIndividual>();
			listScoreInd = (List<FmatfTScoringIndividual>) findByProperties(FmatfTScoringIndividual.class, "scoringOperacion.idScoring = ? and solicitante.idPersona=?", 
					idScoring,solicitante.getSolicitante().getIdPersona());
			
			for(FmatfTScoringIndividual scoreInd :listScoreInd)
				solicitante.setIdScoringIndividual( scoreInd.getIdScoringIndividual());
		}
	}
	/**
	 * 
	 * @param idProsOper
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	@Override
	public void ejecutarNvoScoringAutor(final Long idProsOper, DatosScoringVO datosScoring,boolean mancomunar) throws FinanMadridException, ValidationException {
		log.debug("Ejecutando Scoring Operacional de la solicitud " + idProsOper + "...");
		try {
			FmatfTParametrosScoring parametrosScoring = obtenerParametrosScoring();;

			NvoScoringOperacion scoringOperacion = (NvoScoringOperacion) findUniqueByProperty("prospectoOperaciones.idProsOper", idProsOper, NvoScoringOperacion.class);
			
			if (scoringOperacion == null) {
				scoringOperacion = new NvoScoringOperacion();
				scoringOperacion.setProspectoOperaciones(datosScoring.getProspectoOperaciones());
			}else{
				buscarIdsSolicitantes(datosScoring.getSolicitantes(),scoringOperacion.getIdScoring() );
			}
			scoringOperacion.setMensualidad(datosScoring.getMensualidad());
			
			//calculo el escoring individual 
			List<FmatfTScoringIndividual> scoringIndivList  = (List<FmatfTScoringIndividual>)new ArrayList();
			
			//En el calculo del buro se utiliza 
			for (DatosSolicitanteVO solicitante : datosScoring.getSolicitantes()){
				solicitante.setCapacidadPago( calcularCapacidadPago(solicitante,true));
				FmatfTScoringIndividual scoring = calcularScoringIndiv(solicitante, idProsOper,parametrosScoring, solicitante.getCapacidadPago());
				solicitante.setDictamen(new FmatfTCatNvoDictamen(scoring.getDictamen().getIdDictamen()));
				scoringIndivList.add(scoring);
			}
			
			DatosSolicitanteVO mejorAval = buscarMejorAval(datosScoring);
			DatosSolicitanteVO titular = buscarTitular(datosScoring);
			FmatfTCatNvoDictamen dictamenMancomunados = null;
			if(mancomunar){
				//se calcula capacidad de pago de la operacion 
				scoringOperacion.setIngresos(titular.getIngresosNetos()+ mejorAval.getIngresosNetos());
				scoringOperacion.setCompromisosBuro(titular.getCompromisosMensuales()+mejorAval.getCompromisosMensuales());
				Double capacidadPagoOperacion=(scoringOperacion.getIngresos()-scoringOperacion.getCompromisosBuro())/scoringOperacion.getMensualidad();
				
				if(capacidadPagoOperacion.doubleValue() >= 1000)
					scoringOperacion.setCapacidadPago(999.00);
				else
					scoringOperacion.setCapacidadPago(capacidadPagoOperacion);
				
				
				for (DatosSolicitanteVO solicitante : datosScoring.getSolicitantes()){
					if(solicitante.getRol().getIdRol().intValue() == Rol.TITULAR.getIdLong().intValue() ){
						
						//Si ya se tiene una capacidad de pago se asigna para determinar el dictamen del titular 
						FmatfTScoringIndividual scoring = calcularScoringIndiv(solicitante, idProsOper,parametrosScoring, capacidadPagoOperacion);
						dictamenMancomunados = new FmatfTCatNvoDictamen(scoring.getDictamen().getIdDictamen());
					}
				}
			}else{
				scoringOperacion.setIngresos(0.0);
				scoringOperacion.setCompromisosBuro(0.0);
				scoringOperacion.setCapacidadPago(0.0);
			}
			
			//si hay mejor aval
			if(mejorAval!=null){
				FmatfTCatNvoDictamen dictamenTitular   =null;
				if(mancomunar)//si mancomuna ingresos debe utilizar el dictamen actualizado 
					dictamenTitular = dictamenMancomunados;
				else 
					dictamenTitular = new FmatfTCatNvoDictamen (titular.getDictamen().getIdDictamen());
				
				FmatfTCatNvoDictamen dictamenAval	= new FmatfTCatNvoDictamen (mejorAval.getDictamen().getIdDictamen());
				FmatfTCruceDictamenesId id = new FmatfTCruceDictamenesId(dictamenTitular,dictamenAval);   
				FmatfTCruceDictamenes cruce = (FmatfTCruceDictamenes) this.findById(id, FmatfTCruceDictamenes.class);

				scoringOperacion.setDictamen(cruce.getDictamenFinal());
				scoringOperacion.setMejorAvalista(mejorAval.getSolicitante());	
			}else{
				scoringOperacion.setDictamen(titular.getDictamen());
				scoringOperacion.setMejorAvalista(null);
			}
			
			
			List<FmatfTScoringIndividual> listScoringIndivAnt = (List<FmatfTScoringIndividual>) findByProperty("scoringOperacion.prospectoOperaciones.idProsOper", 
					idProsOper, FmatfTScoringIndividual.class);
			for (FmatfTScoringIndividual scoringIndividual : listScoringIndivAnt) {
				
				List<FmatfTCtasScoringIndiv> listCuentas = (List<FmatfTCtasScoringIndiv>) findByProperty("id.idScoringIndividual", scoringIndividual.getIdScoringIndividual(), FmatfTCtasScoringIndiv.class);
				for(FmatfTCtasScoringIndiv cta: listCuentas)
					eliminar(cta);
				eliminar(scoringIndividual);
			}
				
			scoringOperacion.setFechaProceso(new Date());
			guardar(scoringOperacion);
			
			for(FmatfTScoringIndividual scoringInd: scoringIndivList){
				scoringInd.setScoringOperacion(scoringOperacion);
				
				guardar(scoringInd);
				log.debug("IDPERSONA "  + scoringInd.getSolicitante().getIdPersona().toString());
				List<CuentasSolicitanteVO> cuentas = recuperaCuentas(scoringInd.getSolicitante().getIdPersona(),
						datosScoring.getSolicitantes(),idProsOper);
				guardaCuentas(scoringInd.getIdScoringIndividual(), cuentas);
			}
			
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			log.error("Error al ejecutar scoring operacional", e);
			throw new FinanMadridException(e, "error.general", "al ejecutar scoring operacional");
		}
	}
	@Override
	public void ejecutarNvoScoringRepro(final Long idProsOper, DatosScoringVO datosScoring,boolean mancomunar) throws FinanMadridException, ValidationException {
		log.debug("Ejecutando Scoring Operacional de la solicitud " + idProsOper + "...");
		try {
			FmatfTParametrosScoring parametrosScoring = obtenerParametrosScoring();;

			NvoScoringOperacion scoringOperacion = (NvoScoringOperacion) findUniqueByProperty("prospectoOperaciones.idProsOper", idProsOper, NvoScoringOperacion.class);
			
			if (scoringOperacion == null) {
				scoringOperacion = new NvoScoringOperacion();
				scoringOperacion.setProspectoOperaciones(datosScoring.getProspectoOperaciones());
			}else{
				buscarIdsSolicitantes(datosScoring.getSolicitantes(),scoringOperacion.getIdScoring() );
			}
			scoringOperacion.setMensualidad(datosScoring.getMensualidad());
			
			//calculo el escoring individual 
			List<FmatfTScoringIndividual> scoringIndivList  = (List<FmatfTScoringIndividual>)new ArrayList();
			
			//En el calculo del buro se utiliza 
			for (DatosSolicitanteVO solicitante : datosScoring.getSolicitantes()){
				solicitante.setCapacidadPago( calcularCapacidadPago(solicitante,true));
				FmatfTScoringIndividual scoring =calcularScoringIndivRep(solicitante, idProsOper,parametrosScoring, solicitante.getCapacidadPago());
				System.out.println("OBTIENE SCORING INDIVIDUAL ID PERSONA:" + solicitante.getSolicitante().getIdPersona() + "SOLICITUD: "+idProsOper);
				solicitante.setDictamen(new FmatfTCatNvoDictamen(scoring.getDictamen().getIdDictamen()));
				scoringIndivList.add(scoring);
			}
			
			DatosSolicitanteVO mejorAval = buscarMejorAval(datosScoring);
			DatosSolicitanteVO titular = buscarTitular(datosScoring);
			FmatfTCatNvoDictamen dictamenMancomunados = null;
			if(mancomunar && mejorAval!=null){
				//se calcula capacidad de pago de la operacion 
				scoringOperacion.setIngresos(titular.getIngresosNetos()+ mejorAval.getIngresosNetos());
				scoringOperacion.setCompromisosBuro(titular.getCompromisosMensuales()+mejorAval.getCompromisosMensuales());
				Double capacidadPagoOperacion=(scoringOperacion.getIngresos()-scoringOperacion.getCompromisosBuro())/scoringOperacion.getMensualidad();
				
				if(capacidadPagoOperacion.doubleValue() >= 1000)
					scoringOperacion.setCapacidadPago(999.00);
				else
					scoringOperacion.setCapacidadPago(capacidadPagoOperacion);
				
				
				for (DatosSolicitanteVO solicitante : datosScoring.getSolicitantes()){
					if(solicitante.getRol().getIdRol().intValue() == Rol.TITULAR.getIdLong().intValue() ){
						
						//Si ya se tiene una capacidad de pago se asigna para determinar el dictamen del titular 
						FmatfTScoringIndividual scoring = calcularScoringIndivRep(solicitante, idProsOper,parametrosScoring, capacidadPagoOperacion);
						dictamenMancomunados = new FmatfTCatNvoDictamen(scoring.getDictamen().getIdDictamen());
					}
				}
			}else{
				scoringOperacion.setIngresos(0.0);
				scoringOperacion.setCompromisosBuro(0.0);
				scoringOperacion.setCapacidadPago(0.0);
			}
			
			//si hay mejor aval
			if(mejorAval!=null){
				FmatfTCatNvoDictamen dictamenTitular   =null;
				if(mancomunar)//si mancomuna ingresos debe utilizar el dictamen actualizado 
					dictamenTitular = dictamenMancomunados;
				else 
					dictamenTitular = new FmatfTCatNvoDictamen (titular.getDictamen().getIdDictamen());
				
				FmatfTCatNvoDictamen dictamenAval	= new FmatfTCatNvoDictamen (mejorAval.getDictamen().getIdDictamen());
				FmatfTCruceDictamenesId id = new FmatfTCruceDictamenesId(dictamenTitular,dictamenAval);   
				FmatfTCruceDictamenes cruce = (FmatfTCruceDictamenes) this.findById(id, FmatfTCruceDictamenes.class);

				scoringOperacion.setDictamen(cruce.getDictamenFinal());
				scoringOperacion.setMejorAvalista(mejorAval.getSolicitante());	
			}else{
				scoringOperacion.setDictamen(titular.getDictamen());
				scoringOperacion.setMejorAvalista(null);
			}
			
			
			List<FmatfTScoringIndividual> listScoringIndivAnt = (List<FmatfTScoringIndividual>) findByProperty("scoringOperacion.prospectoOperaciones.idProsOper", 
					idProsOper, FmatfTScoringIndividual.class);
			for (FmatfTScoringIndividual scoringIndividualBD : listScoringIndivAnt) {
				for(FmatfTScoringIndividual scoringIndCalc: scoringIndivList){
					
					if(scoringIndCalc.getSolicitante().getIdPersona() == scoringIndividualBD.getSolicitante().getIdPersona().intValue()){
						if(scoringIndCalc.getMop12()!=null &&scoringIndCalc.getMop12().length()>0)
							scoringIndividualBD.setMop12(new String(scoringIndCalc.getMop12()));
						else
							scoringIndividualBD.setMop12(null);
						
						if(scoringIndCalc.getCtaMasAnt()!=null &&scoringIndCalc.getCtaMasAnt().length()>0)
							scoringIndividualBD.setCtaMasAnt(new String(scoringIndCalc.getCtaMasAnt()));
						else
							scoringIndividualBD.setCtaMasAnt(null);
						
						if(scoringIndCalc.getTresCtas()!=null &&scoringIndCalc.getTresCtas().length()>0)
							scoringIndividualBD.setTresCtas(new String(scoringIndCalc.getTresCtas()));
						else
							scoringIndividualBD.setTresCtas(null);
						
						if(scoringIndCalc.getAprobAutom()!=null &&scoringIndCalc.getAprobAutom().length()>0)
							scoringIndividualBD.setAprobAutom( new String(scoringIndCalc.getAprobAutom()));
						else
							scoringIndividualBD.setAprobAutom(null);
						
						if(scoringIndCalc.getMop34567()!=null &&scoringIndCalc.getMop34567().length()>0)
							scoringIndividualBD.setMop34567(new String(scoringIndCalc.getMop34567()));
						else
							scoringIndividualBD.setMop34567(null);
						
						if(scoringIndCalc.getRiesgoVivo()!=null &&scoringIndCalc.getRiesgoVivo().length()>0)
							scoringIndividualBD.setRiesgoVivo(new String(scoringIndCalc.getRiesgoVivo()));
						else
							scoringIndividualBD.setRiesgoVivo(null);
						
						if(scoringIndCalc.getMopRech()!=null &&scoringIndCalc.getMopRech().length()>0)
							scoringIndividualBD.setMopRech(new String(scoringIndCalc.getMopRech()));
						else
							scoringIndividualBD.setMopRech(null);
						
						if(scoringIndCalc.getBcscore()!=null )
							scoringIndividualBD.setBcscore(new Integer(scoringIndCalc.getBcscore()));
						else
							scoringIndividualBD.setBcscore(null);
					}
				}
//				List<FmatfTCtasScoringIndiv> listCuentas = (List<FmatfTCtasScoringIndiv>) findByProperty("id.idScoringIndividual", scoringIndividual.getIdScoringIndividual(), FmatfTCtasScoringIndiv.class);
//				for(FmatfTCtasScoringIndiv cta: listCuentas)
//					eliminar(cta);
//				eliminar(scoringIndividual);
			}
				
//			guardar(scoringOperacion);
			
			for(FmatfTScoringIndividual scoringInd: listScoringIndivAnt){
				scoringInd.setScoringOperacion(scoringOperacion);
				
				guardar(scoringInd);
//				log.debug("IDPERSONA "  + scoringInd.getSolicitante().getIdPersona().toString());
//				List<CuentasSolicitanteVO> cuentas = recuperaCuentas(scoringInd.getSolicitante().getIdPersona(),
//						datosScoring.getSolicitantes());
////				guardaCuentas(scoringInd.getIdScoringIndividual(), cuentas);
			}
			
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			log.error("Error al ejecutar scoring operacional", e);
			throw new FinanMadridException(e, "error.general", "al ejecutar scoring operacional");
		}
	}
	private Double  calcularCapacidadPago(DatosSolicitanteVO solicitante,boolean consultarMontos){
		//aqui recupera los compromisos por solicitante
		solicitante.setCompromisosMensuales( calculaCompromisosBuro(solicitante, consultarMontos));
		
		//se calcula la capacidad individual y se guarda
		Double capacidadPago = (solicitante.getIngresosNetos() - solicitante.getCompromisosMensuales() ) / solicitante.getMensualidad();
		
		if(capacidadPago.doubleValue() >= 1000)
			capacidadPago = 999.00;
		if(capacidadPago.doubleValue() <= -1000)
			capacidadPago = -999.00;
			
		log.debug("La capacidad de pago calculada es: " + capacidadPago);
		return(capacidadPago);
	}
	
	/**
	 * 
	 * @param idPersona
	 * @param solicitantes
	 * @param idProsOper
	 * @return
	 */
	private List<CuentasSolicitanteVO>  recuperaCuentas(Long idPersona,List<DatosSolicitanteVO> solicitantes, Long idProsOper){
		List<CuentasSolicitanteVO> cuentas = new ArrayList<CuentasSolicitanteVO>();
		for(DatosSolicitanteVO solicitante: solicitantes){
			if(idPersona.intValue()== solicitante.getSolicitante().getIdPersona().intValue()){
				cuentas = solicitante.getCuentas();
				break;
			}
		}
		return cuentas;
	}
	
	private void guardaCuentas(Long idScoringIndividual, List<CuentasSolicitanteVO> cuentas){
		for(CuentasSolicitanteVO cuenta: cuentas){
			FmatfTCtasScoringIndivId id = new FmatfTCtasScoringIndivId(idScoringIndividual,cuenta.getIdCredito()) ;
			String tipoDeCuentaDesc;
			
			if("I".equals( cuenta.getIdTipodeCuenta())){//pagos minimos
				tipoDeCuentaDesc="PAGOS FIJOS";
			}else  if("M".equals( cuenta.getIdTipodeCuenta())){
				tipoDeCuentaDesc="HIPOTECARIO";
			}else if("R".equals( cuenta.getIdTipodeCuenta())){
				tipoDeCuentaDesc="REVOLVENTE";
			}else if("O".equals( cuenta.getIdTipodeCuenta())){
				tipoDeCuentaDesc="SIN LIMITE PREST";
			}
			else
				tipoDeCuentaDesc=null;
			
			FmatfTCtasScoringIndiv ctaIndiv = new FmatfTCtasScoringIndiv(id, cuenta.getMontoaPagar(),cuenta.getPagoMinimo(), cuenta.getSaldoVencido(),
									cuenta.getSaldoActual(),cuenta.getIdMOPActual(),tipoDeCuentaDesc,cuenta.getFechadeCierre());
			
			guardar(ctaIndiv); 
		}
	}
	
	public DatosSolicitanteVO buscarMejorAval(DatosScoringVO datosScoring){
		DatosSolicitanteVO solicitanteTemp = null;//new DatosSolicitanteVO();
		for (DatosSolicitanteVO solicitante : datosScoring.getSolicitantes()){
			//si es aval checa cual tiene mejor scoring 
			if( solicitante.getRol().getIdRol().intValue()!= Rol.TITULAR.getIdLong().intValue()){
				if(solicitanteTemp!= null){
					if(solicitante.getDictamen().getIdDictamen().intValue() < solicitanteTemp.getDictamen().getIdDictamen().intValue()){
						solicitante.setMejorScoring(true);
						solicitanteTemp = solicitante;
					}
				}else{
					solicitante.setMejorScoring(true);
					solicitanteTemp = solicitante;
				}
				solicitanteTemp.setDictamen((FmatfTCatNvoDictamen) findById(solicitanteTemp.getDictamen().getIdDictamen(), FmatfTCatNvoDictamen.class));
			}
		}
		return solicitanteTemp;
	}
	
	public DatosSolicitanteVO buscarTitular(DatosScoringVO datosScoring){
		DatosSolicitanteVO  titular= new DatosSolicitanteVO(); 
		for (DatosSolicitanteVO solicitante : datosScoring.getSolicitantes()){
			if( solicitante.getRol().getIdRol().intValue() ==  Rol.TITULAR.getIdLong().intValue()){
				titular = solicitante;
				titular.setDictamen((FmatfTCatNvoDictamen) findById(titular.getDictamen().getIdDictamen(), FmatfTCatNvoDictamen.class));
			}
		}
		return titular;
	}
	public NvoScoringOperacion buscarDatosDictamenOp(Long idProsOper){
		NvoScoringOperacion scoringOperacion = null;
		  
		List<NvoScoringOperacion> listScoringOperacion = (List<NvoScoringOperacion>) findByProperty("prospectoOperaciones", new ProspectoOperaciones(idProsOper) , NvoScoringOperacion.class);
		for(NvoScoringOperacion scoring: listScoringOperacion ){
			 scoringOperacion = scoring; 
		}
		return scoringOperacion;
	}
	public boolean validarStatusesOp(Long idProsOper){
		List<ProspectoOperaciones> ProspectoOperaciones = (List<ProspectoOperaciones>) findByWhere("idProsOper="+idProsOper+" and catStatusOperacion.cveStatus in ("+ 
											EstatusOperacion.INGRESADA.getClave() + " , "+
											EstatusOperacion.CONDICIONADA.getClave() + " , "+
											EstatusOperacion.PRE_APROBADA.getClave() + " , "+
											EstatusOperacion.RECHAZADO.getClave() + " , "+
											EstatusOperacion.RECONCIDERAR.getClave() 
											+")", ProspectoOperaciones.class);
		
		if(ProspectoOperaciones.size() >0 )
			return true;
		else 
			return false;
	}
	
	public List<SqlSolicitudAsignada> consultarSolicitudes(final SolicitudAsignadaBean solicitudAsignadaBean, final int index, final int tamanioPagina) throws FinanMadridException {
		log.debug("Consultando solicitudes...");
		try {
			SolicitudesPorCriterioPbaSqlFilter sqlFilter = new SolicitudesPorCriterioPbaSqlFilter(solicitudAsignadaBean);
			sqlFilter.setSort("po.id_pros_oper", SortDirection.DESCENDENTE);
			return (List<SqlSolicitudAsignada>) filterService.findBySqlFilter(sqlFilter);
		} catch (Exception e){
			throw new FinanMadridException(e,"error.general", "Al consultar solicitudes");
		}
	}

	public DatosSolicitanteVO buscarDatosDictamenInd(NvoScoringOperacion scoringOperacion, Long idRol){
		DatosSolicitanteVO datosSolicitante = null;
		
		FmatfTScoringIndividual scoreInd = null;
		
		if(idRol.intValue() == Rol.TITULAR.getIdLong().intValue()){
			List <FmatfTScoringIndividual> listscoreInd = new ArrayList<FmatfTScoringIndividual>();
			listscoreInd = (List<FmatfTScoringIndividual>) findByProperties(FmatfTScoringIndividual.class, "scoringOperacion.idScoring = ? and rol.idRol =?", 
																			scoringOperacion.getIdScoring(),idRol);
			for (FmatfTScoringIndividual score :listscoreInd ){
				scoreInd = score;
			}
		}else{
			//no tiene avales
			if(scoringOperacion.getMejorAvalista()!= null){
				List <FmatfTScoringIndividual> listscoreInd = new ArrayList<FmatfTScoringIndividual>();
				listscoreInd = (List<FmatfTScoringIndividual>) findByProperties(FmatfTScoringIndividual.class, "scoringOperacion.idScoring = ? and rol.idRol =?", 
																				scoringOperacion.getIdScoring(),idRol);
				for (FmatfTScoringIndividual score :listscoreInd ){
					if(score.getSolicitante().getIdPersona().intValue() == scoringOperacion.getMejorAvalista().getIdPersona().intValue())
						scoreInd = score;
				}
			}
		}
		Integer bcScore = null;
				

		
		if(scoreInd !=null){
			datosSolicitante = new DatosSolicitanteVO ();
			FmatfTCatNvoDictamen dictamenInicial  = new FmatfTCatNvoDictamen(0L,"PENDIENTE"); 
			datosSolicitante.getRol().setIdRol(idRol);
			datosSolicitante.setIdScoringIndividual(scoreInd.getIdScoringIndividual());
			datosSolicitante.setListCtasVenc(consulta3PeoresCuentas(scoreInd, idRol));
			
			Double saldo =0.0;
			for(CtasScoringBean cuenta:  datosSolicitante.getListCtasVenc()){
				saldo = saldo + cuenta.getSaldoVencido();
			}
			datosSolicitante.setTotalSaldoVencido(saldo);
		
			datosSolicitante.setCapacidadPago(scoreInd.getCapacidadPago());
			datosSolicitante.setAntiguedadEmpleo(scoreInd.getAntiguedadEmpleo().toString());
			datosSolicitante.setAntiguedadResidencia(scoreInd.getAntiguedadDomicilio().toString());
			datosSolicitante.setDictamen(scoreInd.getDictamen());
			if(scoreInd.getDictamenInicial() ==null)
				datosSolicitante.setDictamenInicial(dictamenInicial);
			else
				datosSolicitante.setDictamenInicial(scoreInd.getDictamenInicial());
			
			datosSolicitante.setIngresosNetos(scoreInd.getIngresos());
			datosSolicitante.setCompromisosMensuales(scoreInd.getCompromisosBuro());
			datosSolicitante.setMensualidad(scoringOperacion.getMensualidad());
			if(scoreInd.getSolicitante().getNombreCompletoN()!=null)
				datosSolicitante.setNombreCompleto(scoreInd.getSolicitante().getNombreCompletoN());
			
			datosSolicitante.setAttrColor(datosSolicitante.getDictamen().getAttrColor());
			datosSolicitante.setAttrColorDicIni(datosSolicitante.getDictamenInicial().getAttrColor());
			
			datosSolicitante.setAttrColorCP(this.generaAtributoColorCP(datosSolicitante.getCapacidadPago()));
			if(scoreInd.getBcscore()!=null)
				datosSolicitante.setBcScore(scoreInd.getBcscore());
			else{
				try {
					
					bcScore = consultaBCScore(scoringOperacion.getProspectoOperaciones().getIdProsOper(), scoreInd.getSolicitante().getIdPersona());
				} catch (Exception e) {
					// TODO Auto-generated catch block
					bcScore= null;
					e.printStackTrace();
				}
				datosSolicitante.setBcScore(bcScore);	
			}
			
		}
	
		return datosSolicitante;
	}
	public List <CuentasSolicitanteVO> buscarCuentasSolicitante(Long idScoringIndividual){
		List <CuentasSolicitanteVO>  cuentasSolicitantes = new ArrayList<CuentasSolicitanteVO>();
				
		List <FmatfTCtasScoringIndiv> ctaIndiv = new  ArrayList<FmatfTCtasScoringIndiv>();
			
		ctaIndiv = (List<FmatfTCtasScoringIndiv>) findByProperty("id.idScoringIndividual",idScoringIndividual,
								FmatfTCtasScoringIndiv.class,Order.asc("id.idCredito") );
		for(FmatfTCtasScoringIndiv cuenta: ctaIndiv ){
			CuentasSolicitanteVO cuentaSolicitante = new CuentasSolicitanteVO();
			
			cuentaSolicitante.setIdCredito(cuenta.getId().getIdCredito());
			cuentaSolicitante.setIdTipodeCuenta(cuenta.getTipoCuenta());
			cuentaSolicitante.setSaldoActual(cuenta.getSaldoActual());
			cuentaSolicitante.setSaldoVencido(cuenta.getSaldoVencido());
			cuentaSolicitante.setMontoaPagar(cuenta.getMontoOriginal());
			cuentaSolicitante.setPagoMinimo(cuenta.getMontoMinimo());
			cuentaSolicitante.setFechadeCierre(cuenta.getFechaCierre());
			
			cuentasSolicitantes.add(cuentaSolicitante);
		}
		return cuentasSolicitantes;
	}
	
	public FmatfTScoringIndividual calcularScoringIndiv(DatosSolicitanteVO solicitante, Long idProsOper, 
														FmatfTParametrosScoring parametrosScoring, Double capacidadPago) throws FinanMadridException, ValidationException {
		FmatfTScoringIndividual scoring = new FmatfTScoringIndividual();
		log.debug("\nCalcula el scoring para el rol:" + solicitante.getRol().getIdRol() + ", Solicitante: "+ solicitante.getRfc());
		log.debug("TOTAL de cuentas:" + solicitante.getCuentas().size());
		if (solicitante.getIngresosNetos() <= 0)
			throw new ValidationException("error.validacion","no se ha capturado el ingreso del solicitante "+solicitante.getRfc());
			
		//Validacion capacidad de pago. se actualizan los datos de 
		log.debug("Los ingresos netos son: " +solicitante.getIngresosNetos().toString());
		
		Long dictamen =null;
		if( solicitante.getCuentas().size() ==0){//si no tiene cuentas se va directo a revision
			dictamen =2L;
			scoring.setDictamen(new FmatfTCatNvoDictamen(dictamen));
			scoring.setDictamenInicial(new FmatfTCatNvoDictamen(dictamen));
		}else{
			//Si en la primer serie de evaluaciones se va a revision valida las 4 cuentas (Originalmente era la regla 5) 
			if(validarAprobacionAutom(solicitante,parametrosScoring,scoring)){
				if(solicitante.getRol().getIdRol().longValue()==1){
					dictamen =4l; //aprobacion automatica
					scoring.setDictamenInicial(new FmatfTCatNvoDictamen(dictamen));
				}else{
					dictamen = 1l;
					scoring.setDictamenInicial(new FmatfTCatNvoDictamen(dictamen));
				}
					
			}
			else{
				//verifica que tenga capacidad de pago             
				if(capacidadPago > parametrosScoring.getCapacidadPago() ){
					//validacion  buro de credito
					if(validarEstadoBuroCredito(solicitante, scoring)) {
						//Validacion antguedad mayor a un año     
						if( validarAntiguedadCtas(solicitante,scoring) ){ 
							 //validacion tres o mas cuentas (abiertas o cerradas)
							if(solicitante.getCuentas().size() > 2){
									scoring.setTresCtas("NumCtasAbiertasCerradas:" + solicitante.getCuentas().size());
								//Arraigo en empleo a un año 			  Y 
								if(new Integer(solicitante.getAntiguedadEmpleo()).intValue()  > 1 ){
									//Arraigo en domicilio a un año
									if(Integer.parseInt( solicitante.getAntiguedadResidencia()) > 1 ){
										//queda como preaprobada
										dictamen= 1l;
										log.debug("Cumplio todas las validaciones de segundo bloque");
									}else{
										dictamen = 2l;
										log.debug("No cumplio Arraigo en domicilio a un año");
									}
								}else{
									dictamen = 2l;
									log.debug("No cumplio Arraigo en empleo a un año");
								}
							}else{
								dictamen = 2l;
								log.debug("No cumplio validacion tres o mas cuentas (abiertas o cerradas)");
							}
						}else{
							dictamen = 2l;
							log.debug("No cumplio Validacion antguedad mayor a un año");
						}
					}else{
						dictamen = 2l;
						log.debug("No cumplio validacion  buro de credito");
					}
					log.debug("segundo bloque dictamen: " + dictamen);
				}else{
					log.debug("No cumplio validacion de capacidad de pago");
					dictamen = 2l;
					
					log.debug("segundo bloque dictamen: " +dictamen);
				}
				//valida si se rechaza 
				if(validarCuentasRechazo(solicitante.getCuentas(),parametrosScoring,scoring)|| validarSaldoVencido(solicitante.getCuentas(), parametrosScoring,scoring)||
						validarMOP99(solicitante.getCuentas(),scoring)){
					dictamen = 3l;
				}
				log.debug("despues de tercer bloque dictamen: " + dictamen);
				scoring.setDictamenInicial(new FmatfTCatNvoDictamen(dictamen));
			}
			if(dictamen.longValue() !=4){
				//verifica bcscore y dictamen inicial para obtener dictamen final
				  List <FmatfTMatrizBCScore> matrizList = (List<FmatfTMatrizBCScore>) this.findByWhere("id.dictamenBase.idDictamen =" +
						  											dictamen.toString() +" and " + 
																	solicitante.getBcScore().toString() +" between id.puntajeInicial and id.puntajeFinal " + 
																	" and id.idRol = " + solicitante.getRol().getIdRol().toString()  
																	, FmatfTMatrizBCScore.class);
				 for(FmatfTMatrizBCScore matriz:matrizList){
					 log.debug("dictamen base :" + matriz.getId().getDictamenBase().getDescripcion()+ ":"+ 
				 					" bcscore: "+solicitante.getBcScore().toString()+ " dictamen final:"+ matriz.getDictamenFinal().getDescripcion() );
				 	scoring.setDictamen(new FmatfTCatNvoDictamen( matriz.getDictamenFinal().getIdDictamen()));
				 }
				 if(scoring.getDictamen()==null)
				 	throw new ValidationException("error.validacion","no se pudo determinar el scoring final de "+ solicitante.getSolicitante().getRfc()
				 				+	" bcscore: "+ solicitante.getBcScore() + " dictamen:"+ dictamen);
			}else{
				scoring.setDictamen(new FmatfTCatNvoDictamen(dictamen));
			}
		}
		
		scoring.setBcscore(solicitante.getBcScore());
		scoring.setAntiguedadEmpleo(new Long(solicitante.getAntiguedadEmpleo()));
		scoring.setAntiguedadDomicilio(new Long( solicitante.getAntiguedadResidencia()));
		scoring.setCapacidadPago(solicitante.getCapacidadPago());
		scoring.setCompromisosBuro(solicitante.getCompromisosMensuales());
		scoring.setNumeroControBC( solicitante.getNumeroControlBC());
		
		scoring.setFechaRegistroBuro(solicitante.getFechaRegistroBuro());
		if(solicitante.getNumConsultas12m()!=null )
			scoring.setNumConsultas12m(solicitante.getNumConsultas12m() );
		else
			scoring.setNumConsultas12m(new Integer(0));
		
		if(solicitante.getNumConsConsumidorFinal()!=null)
			scoring.setNumConsConsumidorFinal(solicitante.getNumConsConsumidorFinal());
		else
			scoring.setNumConsConsumidorFinal(new Integer(0));
		
		
		
		scoring.setIngresos(solicitante.getIngresosNetos());
		scoring.setRol( new CatRoles(solicitante.getRol().getIdRol()));
		
		scoring.setSolicitante(new Fisicas(solicitante.getSolicitante().getIdPersona()));
		return scoring;
	}
	
	public FmatfTScoringIndividual calcularScoringIndivRep(DatosSolicitanteVO solicitante, Long idProsOper,
			FmatfTParametrosScoring parametrosScoring, Double capacidadPago)
			throws FinanMadridException, ValidationException {
		FmatfTScoringIndividual scoring = new FmatfTScoringIndividual();
		log.debug("\nCalcula el scoring para el rol:"
				+ solicitante.getRol().getIdRol() + ", Solicitante: "
				+ solicitante.getRfc());
		log.debug("TOTAL de cuentas:" + solicitante.getCuentas().size());
		if (solicitante.getIngresosNetos() <= 0)
			throw new ValidationException("error.validacion",
					"no se ha capturado el ingreso del solicitante "
							+ solicitante.getRfc());

		// Validacion capacidad de pago. se actualizan los datos de
		log.debug("Los ingresos netos son: "
				+ solicitante.getIngresosNetos().toString());

		Long dictamen = null;
		if (solicitante.getCuentas().size() == 0) {// si no tiene cuentas se va
													// directo a revision
			dictamen = 2L;
			scoring.setDictamen(new FmatfTCatNvoDictamen(dictamen));
			scoring.setDictamenInicial(new FmatfTCatNvoDictamen(dictamen));
		} else {
			// Si en la primer serie de evaluaciones se va a revision valida las
			// 4 cuentas (Originalmente era la regla 5)
			
			if (validarAprobacionAutom(solicitante, parametrosScoring,scoring)) {
				if (solicitante.getRol().getIdRol().longValue() == 1) {
					dictamen = 4l; // aprobacion automatica
					scoring.setDictamenInicial(new FmatfTCatNvoDictamen(
							dictamen));
				} else {
					dictamen = 1l;
					scoring.setDictamenInicial(new FmatfTCatNvoDictamen(
							dictamen));
				}

			} else {
				// verifica que tenga capacidad de pago
				if (capacidadPago > parametrosScoring.getCapacidadPago()) {
					// validacion buro de credito
					if (validarEstadoBuroCredito(solicitante, scoring)) {
						// Validacion antguedad mayor a un año
						if (validarAntiguedadCtas(solicitante, scoring)) {
							// validacion tres o mas cuentas (abiertas o
							// cerradas)
							if (solicitante.getCuentas().size() > 2) {
								scoring.setTresCtas("NumCtasAbiertasCerradas:" + solicitante.getCuentas().size());
								// Arraigo en empleo a un año Y
								if (new Integer(
										solicitante.getAntiguedadEmpleo())
										.intValue() > 1) {
									// Arraigo en domicilio a un año
									if (Integer.parseInt(solicitante
											.getAntiguedadResidencia()) > 1) {
										// queda como preaprobada
										dictamen = 1l;
										log.debug("Cumplio todas las validaciones de segundo bloque");
									} else {
										dictamen = 2l;
										log.debug("No cumplio Arraigo en domicilio a un año");
									}
								} else {
									dictamen = 2l;
									log.debug("No cumplio Arraigo en empleo a un año");
								}
							} else {
								dictamen = 2l;
								log.debug("No cumplio validacion tres o mas cuentas (abiertas o cerradas)");
							}
						} else {
							dictamen = 2l;
							log.debug("No cumplio Validacion antguedad mayor a un año");
						}
					} else {
						dictamen = 2l;
						log.debug("No cumplio validacion  buro de credito");
					}
					log.debug("segundo bloque dictamen: " + dictamen);
				} else {
					log.debug("No cumplio validacion de capacidad de pago");
					dictamen = 2l;

					log.debug("segundo bloque dictamen: " + dictamen);
				}
				// valida si se rechaza
				if (validarCuentasRechazo(solicitante.getCuentas(),
						parametrosScoring,scoring)
						|| validarSaldoVencido(solicitante.getCuentas(),
								parametrosScoring, scoring)
						|| validarMOP99(solicitante.getCuentas(),scoring)) {
					dictamen = 3l;
				}
				log.debug("despues de tercer bloque dictamen: " + dictamen);
				scoring.setDictamenInicial(new FmatfTCatNvoDictamen(dictamen));
			}
			if (dictamen.longValue() != 4) {
				// verifica bcscore y dictamen inicial para obtener dictamen
				// final
				List<FmatfTMatrizBCScore> matrizList = (List<FmatfTMatrizBCScore>) this
						.findByWhere(
								"id.dictamenBase.idDictamen ="
										+ dictamen.toString()
										+ " and "
										+ solicitante.getBcScore().toString()
										+ " between id.puntajeInicial and id.puntajeFinal "
										+ " and id.idRol = "
										+ solicitante.getRol().getIdRol()
												.toString(),
								FmatfTMatrizBCScore.class);
				for (FmatfTMatrizBCScore matriz : matrizList) {
					log.debug("dictamen base :"
							+ matriz.getId().getDictamenBase().getDescripcion()
							+ ":" + " bcscore: "
							+ solicitante.getBcScore().toString()
							+ " dictamen final:"
							+ matriz.getDictamenFinal().getDescripcion());
					scoring.setDictamen(new FmatfTCatNvoDictamen(matriz
							.getDictamenFinal().getIdDictamen()));
				}
				if (scoring.getDictamen() == null)
					throw new ValidationException("error.validacion",
							"no se pudo determinar el scoring final de "
									+ solicitante.getSolicitante().getRfc()
									+ " bcscore: " + solicitante.getBcScore()
									+ " dictamen:" + dictamen);
			} else {
				scoring.setDictamen(new FmatfTCatNvoDictamen(dictamen));
			}
		}

		scoring.setBcscore(solicitante.getBcScore());
		scoring.setAntiguedadEmpleo(new Long(solicitante.getAntiguedadEmpleo()));
		scoring.setAntiguedadDomicilio(new Long(solicitante
				.getAntiguedadResidencia()));
		scoring.setCapacidadPago(solicitante.getCapacidadPago());
		scoring.setCompromisosBuro(solicitante.getCompromisosMensuales());

		scoring.setIngresos(solicitante.getIngresosNetos());
		scoring.setRol(new CatRoles(solicitante.getRol().getIdRol()));

		scoring.setSolicitante(new Fisicas(solicitante.getSolicitante()
				.getIdPersona()));
		return scoring;
	}
	
	private Double calculaCompromisosBuro(DatosSolicitanteVO solicitante, boolean consultarMontos ){
			Double totalCompromisos = 0.0;
			
			if (consultarMontos == true) {//se Obtienen los montos de lo que se tiene actualizado en BD
				log.debug("se Obtienen los montos de lo que se tiene actualizado en BD");
				 actualizarMontosdeBD( solicitante);
			} else {
				log.debug("se obtienen los montos de lo calculado originalmente de la consulta a Buro");
			}
			for (CuentasSolicitanteVO cuenta : solicitante.getCuentas()) {
				if(cuenta.getPagoMinimo()==null)
					cuenta.setPagoMinimo(0.0);
				if(cuenta.getFechadeCierre()!=null)//no considera para los compromisos el pago minimo de cuentas cerradas
					cuenta.setPagoMinimo(0.0);
				totalCompromisos = totalCompromisos + cuenta.getPagoMinimo();
				
				log.debug("Cuenta:\t:" + cuenta.getIdCredito() 	+ "\tMonto a pagar mensual:\t"
						+ cuenta.getMontoaPagar()				+ "\tpago minimo calculado:\t"
						+ cuenta.getPagoMinimo());
			}
			log.debug("El total de compromisos a buro es :"		+ totalCompromisos.toString());
			return totalCompromisos;
	}
	private void actualizarMontosdeBD(DatosSolicitanteVO solicitante){
		List <CuentasSolicitanteVO> cuentasBD = buscarCuentasSolicitante(solicitante.getIdScoringIndividual());
		for(CuentasSolicitanteVO cuentaSol:solicitante.getCuentas()){
			if(cuentasBD.size() > 0){//si encontramos cuentas en bd las asignamos para el calculo 
				Double montoMinimoBD = devuelveMontoMinimo( cuentasBD, cuentaSol.getIdCredito());
				cuentaSol.setPagoMinimo(montoMinimoBD);	
			}
		}
	}
	private Double devuelveMontoMinimo(List <CuentasSolicitanteVO> cuentasBD, int idCredito){
		Double monto =0.0;
		for(CuentasSolicitanteVO cuentaSol:cuentasBD){
			if(cuentaSol.getIdCredito() == idCredito){
				monto =cuentaSol.getPagoMinimo(); 
				break;
			}
		}
		return monto;
	}

	boolean validarEstadoBuroCreditoAnt(DatosSolicitanteVO solicitante){
		int contadorCumple =0;
		//Regla: que todas las cuentas abiertas o cerradas hayan tenido en los ultimos 6 meses de credito MOP 1 y 2
		//CAMBIO LA REGLA, SI AL MENOS UNA CUENTA CUMPLE CON SEIS MESES O MENOS Y MOP1 Y MOP2
		for (CuentasSolicitanteVO cuenta : solicitante.getCuentas()){
			if(cuenta.getHistoricodePagos()==null)
				log.debug("Cuenta sin historico");
			if(cuenta.getHistoricodePagos()!=null && cuenta.getHistoricodePagos().length() > 0 ){
				String historicoSeisMeses =  cuenta.getHistoricodePagos().length() >= 6? 
													cuenta.getHistoricodePagos().substring(0, 6):cuenta.getHistoricodePagos();
				if(historicoSeisMeses.length() ==6 ){
					if(historicoSeisMeses.contains("3") ||
							historicoSeisMeses.contains("4")||
								historicoSeisMeses.contains("5") ||
									historicoSeisMeses.contains("6") ||
										historicoSeisMeses.contains("7") ||
											historicoSeisMeses.contains("8") ||
												historicoSeisMeses.contains("9") ){
						log.debug("En el historico de buro tiene MOP distinto a 1 y 2");
					}else
						contadorCumple++;	
				}
			}//si no tiene historico no se considera
		}
		if(contadorCumple> 0){
			log.debug("CUMPLIO AL MENOS UNA CUENTA CUMPLE CON SEIS MESES O MENOS Y MOP1 Y MOP2");
			return true;
		}
		else{
			log.debug("NO CUMPLIO AL MENOS UNA CUENTA CUMPLE CON SEIS MESES O MENOS Y MOP1 Y MOP2");
			return false;
		}
			
	}
	boolean validarEstadoBuroCredito(DatosSolicitanteVO solicitante, FmatfTScoringIndividual scorInd){
		int contadorCumple =0;
		//Regla: que todas las cuentas abiertas o cerradas hayan tenido en los ultimos 6 meses de credito MOP 1 y 2
		//CAMBIO LA REGLA, SI AL MENOS UNA CUENTA CUMPLE CON SEIS MESES O MENOS Y MOP1 Y MOP2
		for (CuentasSolicitanteVO cuenta : solicitante.getCuentas()){
			if(cuenta.getHistoricodePagos()==null)
				log.debug("Cuenta sin historico");
			if(cuenta.getHistoricodePagos()!=null && cuenta.getHistoricodePagos().length() > 0 ){
				String historicoSeisMeses =  cuenta.getHistoricodePagos().length() >= 6? 
													cuenta.getHistoricodePagos().substring(0, 6):cuenta.getHistoricodePagos();
				if(historicoSeisMeses.length() ==6 ){
					if(historicoSeisMeses.contains("3") ||
							historicoSeisMeses.contains("4")||
								historicoSeisMeses.contains("5") ||
									historicoSeisMeses.contains("6") ||
										historicoSeisMeses.contains("7") ||
											historicoSeisMeses.contains("8") ||
												historicoSeisMeses.contains("9") ){
						log.debug("En el historico de buro tiene MOP distinto a 1 y 2");
					}else{
						contadorCumple++;
						
						scorInd.setMop12((scorInd.getMop12()==null ?"Cuentas:" : scorInd.getMop12()+",") +cuenta.getIdCredito() );
					}
				}
			}//si no tiene historico no se considera
		}
		if(contadorCumple> 0){
			if(scorInd.getMop12().length()>150)
				scorInd.setMop12(scorInd.getMop12().substring(0, 150));
			
			log.debug("CUMPLIO AL MENOS UNA CUENTA CUMPLE CON SEIS MESES O MENOS Y MOP1 Y MOP2");
			return true;
		}
		else{
			log.debug("NO CUMPLIO AL MENOS UNA CUENTA CUMPLE CON SEIS MESES O MENOS Y MOP1 Y MOP2");
			return false;
		}
			
	}
	boolean validarAntiguedadCtasAnt(DatosSolicitanteVO solicitante){
		boolean resultado= false;
		if(solicitante.getCuentas().size()==0)
			return false;
		//Regla: que la cuenta mas antigua tenga mas de un año (cualquier cuenta con mas de un año )
		for (CuentasSolicitanteVO cuenta : solicitante.getCuentas()){
			if(FechaUtil.calcularMeses(cuenta.getFechadeApertura()) >12) {
				log.debug("Cumplio regla que la cuenta mas antigua tenga mas de un año (cualquier cuenta con mas de un año )");
				return true;
			}
		}
		log.debug("NO Cumplio regla que la cuenta mas antigua tenga mas de un año (cualquier cuenta con mas de un año )");
		return resultado ;
	}
	boolean validarAntiguedadCtas(DatosSolicitanteVO solicitante,FmatfTScoringIndividual scorInd){
		boolean resultado= false;
		if(solicitante.getCuentas().size()==0)
			return false;
		//Regla: que la cuenta mas antigua tenga mas de un año (cualquier cuenta con mas de un año )
		for (CuentasSolicitanteVO cuenta : solicitante.getCuentas()){
			if(FechaUtil.calcularMeses(cuenta.getFechadeApertura()) >12) {
				log.debug("Cumplio regla que la cuenta mas antigua tenga mas de un año (cualquier cuenta con mas de un año )");
				scorInd.setCtaMasAnt("CtaMmayor1Anio:"+cuenta.getIdCredito());
				return true;
			}
		}
		log.debug("NO Cumplio regla que la cuenta mas antigua tenga mas de un año (cualquier cuenta con mas de un año )");
		return resultado ;
	}
	boolean validarAprobacionAutom(DatosSolicitanteVO solicitante, FmatfTParametrosScoring parametrosScoring
			,FmatfTScoringIndividual scorInd) throws FinanMadridException{
		
		CatParametros catParametrosC = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.CANDADO_CALIFICACION_AUTOMATICA);
		//if("ACTIVO".equals(catParametrosC.getValor())){

		//primero valida que todas las cuentas tengan MOP 1
		for (CuentasSolicitanteVO cuenta : solicitante.getCuentas()){//recorre cada cuenta
			if(cuenta.getHistoricodePagos()!=null){//Si la cuenta tiene historial de pagos 
				if(cuenta.getHistoricodePagos().length() >0){
					if("ACTIVO".equals(catParametrosC.getValor())){
					
						if(validarMOPUnos(cuenta))
							continue;//valida la siguiente cuenta 
						else	//si hay alguna cuenta con MOP distinto a 1 ya no aplica para AA
							return false;
					
					}else{
						
						if(validarMOPUnos(cuenta))
							return false; //para activar aprobacion automatica comenta esta linea
							//continue;//valida la siguiente cuenta //para activar aprobacion automatica descomenta esta linea 
						else	//si hay alguna cuenta con MOP distinto a 1 ya no aplica para AA
							return false;
						
						
					}
					
				}
			}// else, no considera esa cuenta para validacion 
		}
		return validar4Cuentas(solicitante, parametrosScoring, scorInd);
	}
//	boolean validar4CuentasAnt(DatosSolicitanteVO solicitante, FmatfTParametrosScoring parametrosScoring){
//		int numCtasMay50milyUnAnio= 0;
//		int contadorMOP1= 0;
//		int contadorDoce=0;
//		int totalCuentas=0;
//		for (CuentasSolicitanteVO cuenta : solicitante.getCuentas()){
//			if(cuenta.getHistoricodePagos()!=null){//considera solo cuentas con historial
//				if(cuenta.getHistoricodePagos().length() >0)
//				{
//					log.debug("Cuenta no: " + cuenta.getIdCredito());
//					totalCuentas++;					
//					if(validarMOPUnosDoce(cuenta)){//valida que tenga historico de 12 meses y con mop 1
//						contadorDoce++;
//						log.debug("cumple regla hasta doce meses con MOP1 ");
//						//Si es mayor  a un año con creditos mayores a 50000
//						if(FechaUtil.calcularMeses(cuenta.getFechadeApertura()) >12)
//							if( Double.parseDouble(cuenta.getCreditoMaximo()) >	parametrosScoring.getMontoCredCtasPre()){
//									log.debug("Cumple regla de los doce meses y monto credito max mayor a 50000");
//									numCtasMay50milyUnAnio++;
//							}else if(cuenta.getLimiteCredito() != null){
//								if(cuenta.getLimiteCredito() >	parametrosScoring.getMontoCredCtasPre()){
//									log.debug("Cumple regla de los doce meses y monto credito max mayor a 50000");
//									numCtasMay50milyUnAnio++;	
//								}
//							}
//					}
//					else{
//						continue;
//					}	
//				}
//			}else 
//				log.debug("No tiene historico, no se puede validar 4cuentas");
//		}
//		log.debug("totalCuentas:" + totalCuentas + ",contadorMOP1:" +contadorMOP1+ ", numCtasMay50milyUnAnio:"+numCtasMay50milyUnAnio+ ",contadorDoce:" + contadorDoce);
//		if(totalCuentas ==contadorDoce  && numCtasMay50milyUnAnio >= 4 ){
//			log.debug("Cumple regla validar4Cuentas");
//			return true;
//		}else{
//			log.debug("No cumple regla validar4Cuentas");
//			return false;
//		}
//			
//	}
	boolean validar4Cuentas(DatosSolicitanteVO solicitante, FmatfTParametrosScoring parametrosScoring
										,FmatfTScoringIndividual scorInd){
		int numCtasMay50milyUnAnio= 0;
		int contadorDoce=0;
		int totalCuentas=0;
		for (CuentasSolicitanteVO cuenta : solicitante.getCuentas()){
			if(cuenta.getHistoricodePagos()!=null){//considera solo cuentas con historial
				if(cuenta.getHistoricodePagos().length() >0)
				{
					log.debug("Cuenta no: " + cuenta.getIdCredito());
					totalCuentas++;					
					if(validarMOPUnosDoce(cuenta) && validarNumCodigosEspeciales(cuenta)){//valida que tenga historico de 12 meses y con mop 1
						contadorDoce++;
						log.debug("cumple regla hasta doce meses con MOP1 ");
						//Si es mayor  a un año con creditos mayores a 50000
						if(FechaUtil.calcularMeses(cuenta.getFechadeApertura()) >12)
							if( Double.parseDouble(cuenta.getCreditoMaximo()) >	parametrosScoring.getMontoCredCtasPre()){
									log.debug("Cumple regla de los doce meses y monto credito max mayor a 50000");
//									log.info("Cuenta:" +cuenta.getIdCredito() + " Cumple regla de los doce meses y monto credito max mayor a 50000");
									numCtasMay50milyUnAnio++;
							}else if(cuenta.getLimiteCredito() != null){
								if(cuenta.getLimiteCredito() >	parametrosScoring.getMontoCredCtasPre()){
									log.debug("Cumple regla de los doce meses y monto credito max mayor a 50000");
//									log.info("Cuenta:" +cuenta.getIdCredito() + " Cumple regla de los doce meses y monto limite de credito mayor a 50000");
									numCtasMay50milyUnAnio++;	
								}
							}
					}
					else{
						continue;
					}	
				}
			}else 
				log.debug("No tiene historico, no se puede validar 4cuentas");
		}
		log.debug("totalCuentas:" + totalCuentas + ", numCtasMay50milyUnAnio:"+numCtasMay50milyUnAnio+ ",contadorDoce:" + contadorDoce);
//		if(totalCuentas ==contadorDoce  && numCtasMay50milyUnAnio >= 4 ){
		if(numCtasMay50milyUnAnio >= 4 ){
			scorInd.setAprobAutom("TotalCuentas:" + totalCuentas + ", numCtasMay50milyUnAnio:"+numCtasMay50milyUnAnio+ ",cuentas12MesesyMop1:" + contadorDoce);
			log.debug("Cumple regla validar4Cuentas");

//			log.info("Cumple regla validar4Cuentas: "  + scorInd.getAprobAutom());
			return true;
		}else{
			log.debug("No cumple regla validar4Cuentas");
			return false;
		}
			
	}
	boolean validarMOPUnosDoce(CuentasSolicitanteVO cuenta){
		final int meses = 12;
		//toma hasta doces meses
		String historico =  cuenta.getHistoricodePagos().length() > meses? 
											cuenta.getHistoricodePagos().substring(0, meses):cuenta.getHistoricodePagos();
		//Ahora es indispensable que tenga historico de 12 meses como minimo
		if(historico.length() != 12)
			return false;
											
		log.debug("El historico a revisar hasta doce meses es: " +historico);
		// Debe aplicar la regla de los 12 meses con MOP1
			if(historico.contains("2") ||
					historico.contains("3") ||
						historico.contains("4")||
							historico.contains("5") ||
								historico.contains("6") ||
									historico.contains("7") ||
										historico.contains("8") ||
											historico.contains("9") ){
				return false;
			}else{
				return true;
			}
	}
	boolean validarMOPUnos(CuentasSolicitanteVO cuenta){
		// si no tiene mop1 falla, sin importar la longitud del historico
		if(cuenta.getHistoricodePagos().contains("2") ||
				cuenta.getHistoricodePagos().contains("3") ||
					cuenta.getHistoricodePagos().contains("4")||
						cuenta.getHistoricodePagos().contains("5") ||
							cuenta.getHistoricodePagos().contains("6") ||
								cuenta.getHistoricodePagos().contains("7") ||
									cuenta.getHistoricodePagos().contains("8") ||
										cuenta.getHistoricodePagos().contains("9") ){
				return false;
		}else
				return true;
	}
	boolean validarNumCodigosEspeciales(CuentasSolicitanteVO cuenta){
		// si no tiene mop1 falla, sin importar la longitud del historico
		char[] historico = cuenta.getHistoricodePagos().toCharArray();
		String codigoU= "U";
		String codigoX= "X";
		String codigoGuion= "-";
		
		int contadorU=0;
		int contadorX=0;
		int contadorGuion=0;
		
		
		for (int i=0; i< historico.length; i++){
			if( codigoU.contains(""+ historico[i]))
				contadorU++;
			if( codigoX.contains(""+ historico[i]))
				contadorX++;
			if( codigoGuion.contains(""+ historico[i]))
				contadorGuion++;
		}
		if(contadorU > 6 || contadorX > 6 || contadorGuion > 6)
			return false;
		else
			return true;
			
	}
	

	boolean validarCuentasRechazo(List<CuentasSolicitanteVO> cuentas,FmatfTParametrosScoring parametrosScoring
										,FmatfTScoringIndividual scorInd){

		Float numCuentasPct = new Float((cuentas.size()) * parametrosScoring.getPctNumCuentasRech());
		 int contadorCtasMOP1= 0;
		 log.debug("Entra a validacion de rechazo por MOP");
		 for (CuentasSolicitanteVO cuenta : cuentas){//System.out.println("MOP ACTUAL:" + cuenta.getIdMOPActual());
			 if("01".equals(cuenta.getIdMOPActual()) ||
					 "1".equals(cuenta.getIdMOPActual())||
					 "UR".equals(cuenta.getIdMOPActual())||
					 "00".equals(cuenta.getIdMOPActual())||
					 "02".equals(cuenta.getIdMOPActual())
					 ){
				 log.debug("Validacion ctas rechazo, cuenta tiene MOP actual 1 o 2");
				 contadorCtasMOP1++;
			 }else{
				 log.debug("Validacion ctas rechazo, cuenta tiene MOP actual distinto a 1 o 2");
			 }
		 }
		 int contadorMOPMayor3 = cuentas.size() - contadorCtasMOP1;
		 //si el numero de cuentas con MOP3 o mas es igual o mayor al porcentaje     
		 if(contadorMOPMayor3 >= Math.ceil(new Double (numCuentasPct)) ){
			 log.debug("devuevle true");
			 scorInd.setMop34567("CuentasRechazoMopMayor03:" +contadorMOPMayor3 );
			 return true;
		 }
		 else{
			 log.debug("devuevle false");
			 return false;
		 }
			 
	}

	boolean validarSaldoVencido(List<CuentasSolicitanteVO> cuentas,FmatfTParametrosScoring parametrosScoring
									,FmatfTScoringIndividual scorInd){
		//primero obtiene el total de saldo actual
		Double saldoActual=0.0;
		Double saldoVencido=0.0;

		
		for (CuentasSolicitanteVO cuenta : cuentas){
			saldoActual =  saldoActual + cuenta.getSaldoActual() ;//Double.parseDouble(cuenta.getSaldoActual());
		}
		Float numCuentasPct = (float) (saldoActual * parametrosScoring.getPctRiesgoVivoRech());
		 
		 for (CuentasSolicitanteVO cuenta : cuentas){
			 if("01".equals(cuenta.getIdMOPActual()) ||
					 "1".equals(cuenta.getIdMOPActual())||
					 "UR".equals(cuenta.getIdMOPActual())||
					 "00".equals(cuenta.getIdMOPActual())||
					 "02".equals(cuenta.getIdMOPActual())
					 ){
				 log.debug("Validacion ctas rechazo, cuenta tiene MOP actual 1 o 2");
				 
			 }else{
				 log.debug("Validacion ctas rechazo, cuenta tiene MOP actual distinto a 1 o 2");
				 saldoVencido = saldoVencido + cuenta.getSaldoVencido();
			 }
		 }
		 //si el numero de cuentas vencidas es igual o mayor al pct indicado 
		 if(saldoVencido> numCuentasPct ){
			 scorInd.setRiesgoVivo("SaldoVencido:" + saldoVencido);
			 return true;
		 }
		 else{
			 log.debug("En cuentas vencidas devuelve false");
			 return false;
		 }
			 
	}
	
//	boolean validarMOP99Ant(List<CuentasSolicitanteVO> cuentas){
//		 for (CuentasSolicitanteVO cuenta : cuentas){
//			 //Si alguna cuenta tiene MOP 99
//			 if("99".equals(cuenta.getIdMOPActual()) ){
//				 log.debug("Cuenta con MOP 99");
//				 return true;
//			 }
//			 if("96".equals(cuenta.getIdMOPActual()) ){
//				 log.debug("Cuenta con MOP 99");
//				 return true;
//			 }
//			 if("97".equals(cuenta.getIdMOPActual()) ){
//				 log.debug("Cuenta con MOP 99");
//				 return true;
//			 }
//		 }
//		 return false;
//	}
	boolean validarMOP99(List<CuentasSolicitanteVO> cuentas,FmatfTScoringIndividual scorInd){
		 for (CuentasSolicitanteVO cuenta : cuentas){
			 //Si alguna cuenta tiene MOP 99
			 if("99".equals(cuenta.getIdMOPActual()) ){
				 log.debug("Cuenta con MOP 99");
				 scorInd.setMopRech("CuentaConMop99:" + cuenta.getIdCredito());
				 return true;
			 }
			 if("96".equals(cuenta.getIdMOPActual()) ){
				 log.debug("Cuenta con MOP 99");
				 scorInd.setMopRech("Cuenta con mop96:" + cuenta.getIdCredito());
				 return true;
			 }
			 if("97".equals(cuenta.getIdMOPActual()) ){
				 log.debug("Cuenta con MOP 99");
				 scorInd.setMopRech("Cuenta con mop97:" + cuenta.getIdCredito());
				 return true;
			 }
		 }
		 return false;
	}

	
	/**
	 * 
	 * @param perfilesSet
	 * @param dictamen
	 * @return
	 * @throws FinanMadridException
	 */

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.autorizaciones.detalleSolicitud.scoring.ScoringService#ejecutarExtraccionScoringBuro(java.lang.Long)
	 */
	@Override
	public void extraeDatosBurosAut(Long idProsOper, String parametroPrueba) throws ValidationException, FinanMadridException {
		try {
			SolicitantesFisicosSqlFilter solicitantesSqlFilter = new SolicitantesFisicosSqlFilter(idProsOper, Rol.TITULAR.getIdLong(), Rol.AVAL.getIdLong());
			List<VwSolicitanteFisico> solicitantesList = (List<VwSolicitanteFisico>) filterService.findBySqlFilter(solicitantesSqlFilter);
			List<ValorDatoBuro> valorDatoBuroList = estructurarDatosParaCalculo(idProsOper, solicitantesList);
				
			List<ValorDatoBuro> valorList = (List<ValorDatoBuro>) findByProperty("prospectoOperaciones.idProsOper", idProsOper, ValorDatoBuro.class);
			for (ValorDatoBuro valorDatoBuro : valorList) {
				eliminar(valorDatoBuro);
			}
			
			for (ValorDatoBuro valorDatoBuro : valorDatoBuroList) {
				//System.out.println("sol:"+valorDatoBuro.getProspectoOperaciones().getIdProsOper() + " | " + valorDatoBuro.getFisicas().getIdPersona()+ " | " + valorDatoBuro.getIdCredito()+ " | " + valorDatoBuro.getCveDatoBuro()+ " | " + valorDatoBuro.getValor());
				guardar(valorDatoBuro);
			}
			
			
			if(parametroPrueba == null){
				//QUITAR PARA PRUEBAS
				validarCotizacionIdicadoresFianacieros(idProsOper,IndicadorFinanciero.UDI);
				
				validarCotizacionIdicadoresFianacieros(idProsOper,IndicadorFinanciero.DOLAR_EUA);
			}

				
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			log.error("Error al guardar ValorDatoBuro en la solicitud:" + idProsOper, e);
			throw new FinanMadridException(e);
		}
	}
	
	@Override
	public void extraeDatosBurosAutFormaliza(Long idProsOper, String parametroPrueba) throws ValidationException, FinanMadridException {
		try {
			SolicitantesFisicosSqlFilter solicitantesSqlFilter = new SolicitantesFisicosSqlFilter(idProsOper, Rol.TITULAR.getIdLong(), Rol.AVAL.getIdLong());
			List<VwSolicitanteFisico> solicitantesList = (List<VwSolicitanteFisico>) filterService.findBySqlFilter(solicitantesSqlFilter);
			List<FmatFtValorDatoBuroFormaliza> valorDatoBuroList = estructurarDatosParaCalculoFormalizacion(idProsOper, solicitantesList);
				
			List<FmatFtValorDatoBuroFormaliza> valorList = (List<FmatFtValorDatoBuroFormaliza>) findByProperty("prospectoOperaciones.idProsOper", idProsOper, FmatFtValorDatoBuroFormaliza.class);
			for (FmatFtValorDatoBuroFormaliza valorDatoBuro : valorList) {
				eliminar(valorDatoBuro);
			}
			
			for (FmatFtValorDatoBuroFormaliza valorDatoBuro : valorDatoBuroList) {
				guardar(valorDatoBuro);
			}
				
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			log.error("Error al guardar extraeDatosBurosAutFormaliza en la solicitud:" + idProsOper, e);
			throw new FinanMadridException(e);
		}
	}
	
	private void validarCotizacionIdicadoresFianacieros(Long idProsOper, IndicadorFinanciero iFinanciero) throws ValidationException, FinanMadridException {
		try {
		
			List<ValorDatoBuro> datoBuroUDIList = (List<ValorDatoBuro>) findByProperties(ValorDatoBuro.class, "prospectoOperaciones.idProsOper = ? and cveDatoBuro = ? and valor = ?", idProsOper,CveDatoBuro.TIPO_MONEDA.getClave(),iFinanciero.getTiposMonedaBuro().getSimbolos());
			SqlIndicadorFinancieroCotizacion indicador = indicadoresFinancierosManejador.consultarMercadoFinancieroHoy(iFinanciero.getId());		
			if (!datoBuroUDIList.isEmpty() && indicador == null) {
				throw new ValidationException("error.validacion","alguno de los solicitantes tiene deuda en "+iFinanciero.name()+", es necesario capturar el precio del indicador financiero.");
			}
			
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general","Al validar cotizacoin de indicadores Financieros");
		}
	}
	
//	private void guardarCotizacionIdicadoresFianacieros(ScoringIndividual scoringIndividual, IndicadorFinanciero iFinanciero) throws ValidationException, FinanMadridException {
//		try {
//		
//			List<ValorDatoBuro> datoBuroUDIList = (List<ValorDatoBuro>) findByProperties(ValorDatoBuro.class, "prospectoOperaciones.idProsOper = ? and cveDatoBuro = ? and valor = ?", scoringIndividual.getScoringOperacion().getProspectoOperaciones().getIdProsOper(),CveDatoBuro.TIPO_MONEDA.getClave(),iFinanciero.getTiposMonedaBuro().getSimbolos());
//			
//			SqlIndicadorFinancieroCotizacion indicador = indicadoresFinancierosManejador.consultarMercadoFinancieroHoy(iFinanciero.getId());		
//			if (!datoBuroUDIList.isEmpty() && indicador != null) {
//				scoringIndividual.getRelScoringIFinancies().add(new FmatfTRelScoringIFinanci(scoringIndividual.getIdScoringPerfil(), indicador.getIdCotizacion()));
//			}
//
//		} catch (Exception e) {
//			throw new FinanMadridException(e, "error.general", "Al guardar relacion cotizacion de indicadores Financieros y scoring");
//		}
//	}
	
	private SqlProspectosFisicos consultarProspectoFisico(Long idProsOper,final Long idPersona, Rol rol) throws FinanMadridException {
		log.debug("Consultando prospecto fisico...");
		try {
			SqlFilter sqlfilter = new ProspectoFisicoSqlFilter(idProsOper, idPersona, rol);
			sqlfilter.setUniqueOperation(UniqueOperation.single());
			SqlProspectosFisicos prospectoFisico = (SqlProspectosFisicos) filterService.getUniqueResultBySqlFilter(sqlfilter);
			return prospectoFisico;	
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al consultar prospecto fisico");
		}
	}
	/**
	 * 
	 * @throws FinanMadridException
	 */
	private DatosSolicitanteVO crearDatosPersonaFisica(final Long idProsOper, final VwSolicitanteFisico vwSolicitanteFisico) throws FinanMadridException,ValidationException {
		
		DatosSolicitanteVO solicitante = new DatosSolicitanteVO();
		FmatfTParametrosScoring parametrosScoring = obtenerParametrosScoring();

		
		VwProsVehiculoCotizacion vwProsVehiculoCotizacion = 
			(VwProsVehiculoCotizacion) findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", idProsOper);
		Cotizaciones cotizaciones = 
			(Cotizaciones) findUniqueByProperties(Cotizaciones.class, "idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
		CondicionesTarifa condicionesTarifa = 
			(CondicionesTarifa) findUniqueByProperties(CondicionesTarifa.class, "idCondicion = ? ", cotizaciones.getCondicionesTarifa().getIdCondicion());
		List<RelTarifaVariante> relTarifaVarianteList = (List<RelTarifaVariante>) findByProperties(RelTarifaVariante.class
				, "id.cveTarifa = ? and id.catVariantes.idVariante = 4  ",condicionesTarifa.getCatTarifas().getCveTarifa());

		
		//recupera la cotizacion
		VwProsVehiculoCotizacion cotizacion = (VwProsVehiculoCotizacion) findById(idProsOper, VwProsVehiculoCotizacion.class);
		
		if (cotizacion==null){
			throw new ValidationException("error.validacion","no se ha cotizado el vehiculo "+vwSolicitanteFisico.getId().getFisica().getRfc());
		}
		
		if(vwSolicitanteFisico.getBurosAutenticados()!=null){
			RespuestaReporteVO respuestaReporteVO = ParserRespuesta.parsea(vwSolicitanteFisico.getBurosAutenticados().getCadRecibida());
			if(respuestaReporteVO.getScores().size()==0){
				throw new ValidationException("error.validacion","No existen BC Score para el solicitante: "+vwSolicitanteFisico.getId().getFisica().getRfc());
			}

			for (ScoreVO score : respuestaReporteVO.getScores()) {
				try {
					solicitante.setBcScore(new Integer(score.getValordeScore()));
				} catch (Exception e) {
					throw new ValidationException("error.validacion","No contiene dato valido el BC Score para el solicitante(): "+vwSolicitanteFisico.getId().getFisica().getRfc());
				}
					
			}
			//EN CASOS DE EXCLUSION, carecen de BC SCORE por alguna razon especifica. El area de credito solicito ajustar el bc score a cero  
			if(solicitante.getBcScore().intValue() == -5||solicitante.getBcScore().intValue() == -6 ||solicitante.getBcScore().intValue() == -7||
					solicitante.getBcScore().intValue() == -8 ||solicitante.getBcScore().intValue() == -9)
				solicitante.setBcScore(new Integer(0));
			
//			SE EXTRAE EL NUMERO DE CONTROLO DE BC
			solicitante.setNumeroControlBC(AutenticaBuroUtil.numeroControl(vwSolicitanteFisico.getBurosAutenticados().getCadRecibida()));
			
			if(respuestaReporteVO.getResumenes().get(0)!=null)
				if(respuestaReporteVO.getResumenes().get(0).getFechadeingresoalaBasedeDatos()!=null)
					solicitante.setFechaRegistroBuro(respuestaReporteVO.getResumenes().get(0).getFechadeingresoalaBasedeDatos());
			
			List<ConsultasEfectuadasVO> listaConsultas = new ArrayList<ConsultasEfectuadasVO>();
			listaConsultas = respuestaReporteVO.getConsultas();
					
			int contadorConsumidorFinal=0;
			int contadorConsultas12m=0;
			
			for (ConsultasEfectuadasVO consulta: listaConsultas) {
				int meses =FechaUtil.calcularMeses(consulta.getFechadeenqueBuroregistrolaconsulta()); 
				if(meses <= 12)
					contadorConsultas12m++;
				
				if(consulta.getNombredelOtorgante().contains("CONSUMIDOR FINAL"))
					contadorConsumidorFinal++;
						
			}
			solicitante.setNumConsultas12m(contadorConsultas12m);
			solicitante.setNumConsConsumidorFinal(contadorConsumidorFinal);
//			respuestaReporteVO.getConsultas().get(0).getNombredelOtorgante().toString
					
		}
		else{
			throw new ValidationException("error.validacion","No existen datos de buro para el solicitante: "+vwSolicitanteFisico.getId().getFisica().getRfc());
		}
		
		solicitante.setMensualidad( cotizacion.getCotizaciones().getMensualidad());
		log.debug("Mensualidad de la cotizacion:" + solicitante.getMensualidad().toString());
		
		solicitante.setRfc(vwSolicitanteFisico.getId().getFisica().getRfc());
		solicitante.setAntiguedadResidencia(vwSolicitanteFisico.getDomicilio().getAniosResidencia() + "");
	
		
		SqlProspectosFisicos  prospectoFisico = consultarProspectoFisico(
														cotizacion.getProspectoOperaciones().getIdProsOper(),
														vwSolicitanteFisico.getId().getFisica().getIdPersona(), 
														Rol.getRolById(vwSolicitanteFisico.getId().getRol().getIdRol().toString())) ;
		
		int meses= FechaUtil.calcularMeses(prospectoFisico.getContratoActual());
		
		int antiguedadEmpleo =vwSolicitanteFisico.getEmpleo().getAniosLaborados().intValue();
		
		antiguedadEmpleo = meses/12;
		log.debug("Antiguedad empleo antes: "  +  solicitante.getAntiguedadEmpleo() + ", nueva: " + antiguedadEmpleo);
		solicitante.setAntiguedadEmpleo(new Integer(antiguedadEmpleo).toString());
		solicitante.setRol(vwSolicitanteFisico.getId().getRol());
		if(vwSolicitanteFisico.getInfEconomica()==null)
			throw new ValidationException("error.validacion","No existen inf. de ingresos para el solicitante: "+vwSolicitanteFisico.getId().getFisica().getRfc());
		Double ingresos = vwSolicitanteFisico.getInfEconomica().getIngresoFijo() +vwSolicitanteFisico.getInfEconomica().getIngresoBienRaiz()+
								vwSolicitanteFisico.getInfEconomica().getOtroIngreso();
		solicitante.setIngresosNetos(ingresos);
		log.debug("Ingresos netos del solicitante : "  +  solicitante.getIngresosNetos() + ", rol:" + solicitante.getRol().getIdRol()) ;
		
		solicitante.setSolicitante(vwSolicitanteFisico.getId().getFisica());
		//asigna cuentas
		List<CuentasSolicitanteVO> cuentas = new ArrayList<CuentasSolicitanteVO>();
		CuentasSolicitanteVO cuenta = new CuentasSolicitanteVO();
		List<ValorDatoBuro> valorList = (List<ValorDatoBuro>) 
				findByProperty( "prospectoOperaciones.idProsOper", idProsOper,ValorDatoBuro.class,Order.asc("idCredito"));
		Short idCredito = 0;
		double divisaDolares = consultarDivisa(IndicadorFinanciero.DOLAR_EUA); 
		double divisaUDIS	= consultarDivisa(IndicadorFinanciero.UDI);

		if(!valorList.isEmpty()){
			idCredito = valorList.get(0).getIdCredito(); 
			cuenta = new CuentasSolicitanteVO();
			Double montoAPagar;
			log.debug("Calcula Monto a pagar:");
			for(ValorDatoBuro cuentaBD :valorList){
				if(cuentaBD.getFisicas().getIdPersona().intValue() == vwSolicitanteFisico.getId().getFisica().getIdPersona().intValue() ){
					if(cuentaBD.getIdCredito().intValue() != idCredito.intValue()){
						cuenta.setIdCredito(idCredito.intValue());
						
						montoAPagar= buroCreditoManejador.consultarMontoAPagarReal(idProsOper, solicitante.getRol().getIdRol(), 
								 solicitante.getSolicitante().getIdPersona(),new Long(cuenta.getIdCredito()));
						
						calcularMontoXDivisa( cuenta,IndicadorFinanciero.DOLAR_EUA,  divisaDolares);
						calcularMontoXDivisa( cuenta,IndicadorFinanciero.UDI,  divisaUDIS);
						
						if(montoAPagar!=null){
							cuenta.setMontoaPagar(montoAPagar);
						}
						//calcula el pago minimo
						cuenta.setPagoMinimo(obtenerPagoMinimo(cuenta,parametrosScoring,relTarifaVarianteList));
						
						log.debug("Frecuencia de pago: " + cuenta.getIdFrecuenciadePagos() +" Clave Moneda: "+ cuenta.getClaveMoneda());
						log.debug("Cuenta:\t:"+cuenta.getIdCredito()+"\tMonto a pagar mensual:\t"+cuenta.getMontoaPagar()+"\tpago minimo calculado:\t"+cuenta.getPagoMinimo());
						cuentas.add(cuenta);
						cuenta = new CuentasSolicitanteVO();
						idCredito = cuentaBD.getIdCredito();
					}
					
					if(CveDatoBuro.TIPO_DE_CREDITO.getClave().equals( cuentaBD.getCveDatoBuro()))
						cuenta.setIdTipodeContrato(cuentaBD.getValor());
					if(CveDatoBuro.CREDITO_MAXIMO.getClave().equals( cuentaBD.getCveDatoBuro()))
						cuenta.setCreditoMaximo(cuentaBD.getValor());
					if(CveDatoBuro.SALDO_ACTUAL.getClave().equals( cuentaBD.getCveDatoBuro())){
						if(cuentaBD.getValor().contains("-")||cuentaBD.getValor()==null) 
							cuenta.setSaldoActual(0.0);
						else
							cuenta.setSaldoActual(Tool.mkDouble(cuentaBD.getValor().replace("+", ""))) ;
					}
						
					if(CveDatoBuro.FECHA_APERTURA.getClave().equals( cuentaBD.getCveDatoBuro()))
						cuenta.setFechadeApertura(Parser.mkDate(cuentaBD.getValor(),"dd-MM-yyyy"));
					if(CveDatoBuro.HISTORICO_PAGOS.getClave().equals( cuentaBD.getCveDatoBuro()))
						cuenta.setHistoricodePagos(cuentaBD.getValor());
					if(CveDatoBuro.FECHA_CIERRE.getClave().equals( cuentaBD.getCveDatoBuro()))
						cuenta.setFechadeCierre(Parser.mkDate(cuentaBD.getValor(),"dd-MM-yyyy"));
					if(CveDatoBuro.MONTO_PAGAR.getClave().equals( cuentaBD.getCveDatoBuro()))
						cuenta.setMontoaPagar(Tool.mkDouble(cuentaBD.getValor()));
					if(CveDatoBuro.TIPO_MONEDA.getClave().equals( cuentaBD.getCveDatoBuro()))
						cuenta.setClaveMoneda(cuentaBD.getValor());
					if(CveDatoBuro.FRECUENCIA_PAGO.getClave().equals( cuentaBD.getCveDatoBuro()))
						cuenta.setIdFrecuenciadePagos(cuentaBD.getValor());
					if(CveDatoBuro.TIPO_CUENTA.getClave().equals( cuentaBD.getCveDatoBuro()))
						cuenta.setIdTipodeCuenta(cuentaBD.getValor());
					if(CveDatoBuro.SALDO_VENCIDO.getClave().equals( cuentaBD.getCveDatoBuro())){
						if(cuentaBD.getValor()==null)
							cuenta.setSaldoVencido(0.0);
						else
							cuenta.setSaldoVencido(Tool.mkDouble(cuentaBD.getValor().replace("+", ""))) ;
					}
					if(CveDatoBuro.NOMBRE_OTORGANTE.getClave().equals( cuentaBD.getCveDatoBuro()))
						cuenta.setNombredelOtorgante(cuentaBD.getValor());
					if(CveDatoBuro.FORMA_DE_PAGO.getClave().equals( cuentaBD.getCveDatoBuro()))
						cuenta.setIdMOPActual(cuentaBD.getValor());
					
					if( CveDatoBuro.LIMITE_CREDITO.getClave().equals(cuentaBD.getCveDatoBuro() )&& cuentaBD.getValor()!=null ){
						cuenta.setLimiteCredito((Tool.mkDouble(cuentaBD.getValor().replace("+", ""))) );
					}
					
				}
			}
			
			if(cuenta.getFechadeApertura()!=null){
				cuenta.setIdCredito(idCredito.intValue());
				montoAPagar= buroCreditoManejador.consultarMontoAPagarReal(idProsOper, solicitante.getRol().getIdRol(), 
						 solicitante.getSolicitante().getIdPersona(),new Long(cuenta.getIdCredito()));
				
				if(montoAPagar!=null){
					cuenta.setMontoaPagar(montoAPagar);
				}
				calcularMontoXDivisa( cuenta,IndicadorFinanciero.DOLAR_EUA,  divisaDolares);
				calcularMontoXDivisa( cuenta,IndicadorFinanciero.UDI,  divisaUDIS);
				
				//calcula el pago minimo para casos especiales
				cuenta.setPagoMinimo(obtenerPagoMinimo(cuenta,parametrosScoring,relTarifaVarianteList));
				
				log.debug("Frecuencia de pago: " + cuenta.getIdFrecuenciadePagos() +" Clave Moneda: "+ cuenta.getClaveMoneda());
				log.debug("Cuenta:\t:"+cuenta.getIdCredito()+"\tMonto a pagar mensual:\t"+cuenta.getMontoaPagar()+"\tpago minimo calculado:\t"+cuenta.getPagoMinimo());
				cuentas.add(cuenta);				
			}
			solicitante.setCuentas(cuentas);
		}
		
		solicitante.setCompromisosMensuales(0.0);
		return solicitante;
	}
//	IndicadorFinanciero.UDI
//	IndicadorFinanciero.DOLAR_EUA
	@SuppressWarnings("finally")
	double  consultarDivisa(IndicadorFinanciero iFinanciero){
		double res=0.0;	
		try {
			SqlIndicadorFinancieroCotizacion indicador = indicadoresFinancierosManejador.consultarMercadoFinancieroHoy(iFinanciero.getId());
			if(indicador!=null){
				res= indicador.getValor().doubleValue();
			}
		} catch (FinanMadridException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}finally{
			return res;
		}
	}
	@SuppressWarnings("finally")
	double  consultarDivisaFecha(IndicadorFinanciero iFinanciero, String sFecha){
		double res=0.0;	
		try {
			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
			Date fecha = sdf.parse(sFecha);
			SqlIndicadorFinancieroCotizacion indicador = indicadoresFinancierosManejador.
					consultarMercadoFinanciero(iFinanciero.getId(), fecha);
			if(indicador!=null){
				res= indicador.getValor().doubleValue();
			}
		} catch (FinanMadridException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}finally{
			return res;
		}
	}
	void calcularMontoXDivisa(CuentasSolicitanteVO cuenta,IndicadorFinanciero iFinanciero, Double divisa){
		
		if(iFinanciero.getTiposMonedaBuro().name().contains(cuenta.getClaveMoneda())){
			Double saldoVencido = (cuenta.getSaldoVencido()==null ?0.0:cuenta.getSaldoVencido()*divisa);
			cuenta.setSaldoVencido(saldoVencido); 
			
			Double saldoActual= (cuenta.getSaldoActual()==null ?0.0:cuenta.getSaldoActual()*divisa);
			cuenta.setSaldoActual(saldoActual);
		}
	}
	
	Double obtenerPagoMinimo(CuentasSolicitanteVO cuenta,FmatfTParametrosScoring parametrosScoring, List<RelTarifaVariante> relTarifaVarianteList) throws FinanMadridException,ValidationException {
		Double  pago =cuenta.getMontoaPagar();
		if(cuenta.getSaldoActual()==null)
			log.debug("Cuenta sin monto");
		
		Double saldo= cuenta.getSaldoActual();
		Double saldoVencido = (cuenta.getSaldoVencido()==null ?0.0:cuenta.getSaldoVencido());
		if((saldo >0 && pago ==0.0)||(saldo.doubleValue() ==pago.doubleValue() )){
			
			if("I".equals( cuenta.getIdTipodeCuenta())){//pagos minimos
					if(saldoVencido ==0.0){
						
						if(!relTarifaVarianteList.isEmpty()){
								if("00".equals(cuenta.getIdMOPActual())){
									pago = new Double (saldo*parametrosScoring.getPctMinPagosFijos());
								}else if("01".equals(cuenta.getIdMOPActual())){
									pago = new Double (saldo*parametrosScoring.getPctMinPagosFijos());
								}else if("02".equals(cuenta.getIdMOPActual())){
									pago = new Double (saldo*parametrosScoring.getPctMinPagosFijos());
								}else if("UR".equals(cuenta.getIdMOPActual())){
									pago = new Double (saldo*parametrosScoring.getPctMinPagosFijos());
								}else{
									CatParametros catParametrosA = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.SUBPRIME_PORCENTAJE_MINIMO_PAGOS_FIJOS);
									pago = new Double (saldo* Parser.mkDouble(catParametrosA.getValor()));
								}	
						  }else{
							    pago = new Double (saldo*parametrosScoring.getPctMinPagosFijos());
						  }
						
					}else{
						pago = saldoVencido;
					}
			}
			if("M".equals( cuenta.getIdTipodeCuenta())){
				if(saldoVencido ==0.0)
					pago = new Double (saldo*parametrosScoring.getPctMinHipotecario());
				else
					pago = saldoVencido;
			}
			if("R".equals( cuenta.getIdTipodeCuenta())){
					if(saldoVencido ==0.0){
						
						if(!relTarifaVarianteList.isEmpty()){
							if("00".equals(cuenta.getIdMOPActual())){
								pago = new Double (saldo*parametrosScoring.getPctMinRevolvente());
							}else if("01".equals(cuenta.getIdMOPActual())){
								pago = new Double (saldo*parametrosScoring.getPctMinRevolvente());
							}else if("02".equals(cuenta.getIdMOPActual())){
								pago = new Double (saldo*parametrosScoring.getPctMinRevolvente());
							}else if("UR".equals(cuenta.getIdMOPActual())){
								pago = new Double (saldo*parametrosScoring.getPctMinRevolvente());
							}else{
								CatParametros catParametrosA = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.SUBPRIME_PORCENTAJE_MINIMO_REVOLVENTE);
								pago = new Double (saldo* Parser.mkDouble(catParametrosA.getValor()));
							}	
					  }else{
						    pago = new Double (saldo*parametrosScoring.getPctMinRevolvente());
					  }
						
						
					}else{
						pago = saldoVencido;
					}
			}	
			
		}
		
		Double pagoAMEX= calcularMinimoAMEX( cuenta,parametrosScoring);
		//Si encontro monto por American Express toma ese valor, sino el que ya habia calculado
		pago = ( pagoAMEX > 0.0 ? pagoAMEX : pago);
		return pago;
	}
	
	
	
	
	Double calcularMinimoAMEX(CuentasSolicitanteVO cuenta,FmatfTParametrosScoring parametrosScoring){
		Double saldo =cuenta.getSaldoActual();//Tool.mkDouble(cuenta.getSaldoActual().replace("+", "")) ;
		Double saldoVencido = (cuenta.getSaldoVencido()==null ?0.0:cuenta.getSaldoVencido());
	
		if(cuenta.getNombredelOtorgante().contains("CIA Q' OTORGA")==true && saldo > 0.0  )
			if(saldoVencido ==0.0)
				return saldo *parametrosScoring.getPctMinAmex();
			else
				return saldoVencido ;
		else 
			return 0.0;
	}

	/**
	 * Construye ValorDatoBuro a apartir del historial de crédito enviado por
	 * Buró de Crédito y la información general de la solicitud.
	 * 
	 * @throws FinanMadridException
	 */
	private List<ValorDatoBuro> estructurarDatosParaCalculo(Long idProsOper, List<VwSolicitanteFisico> solicitantesList) throws finanmadrid.exceptions.ValidationException, FinanMadridException {
		log.debug("Estructurar datos de ValorDatoBuro en la solicitud " + idProsOper + "...");
		try {
			boolean conBuro = false;
			List<ValorDatoBuro> valorDatoBuroList = new ArrayList<ValorDatoBuro>();
			for (VwSolicitanteFisico sqlSolicitante : solicitantesList) {
				if (sqlSolicitante.getBurosAutenticados() != null && sqlSolicitante.getProspectoFisico() != null) {
					conBuro = true;
					RespuestaReporteVO respuestaReporteVO = ParserRespuesta.parsea(sqlSolicitante.getBurosAutenticados().getCadRecibida());
					String fechadeingresoalaBasedeDatos = null;
					if(!respuestaReporteVO.getResumenes().isEmpty()){
						for (ResumendelExpedienteVO element : respuestaReporteVO.getResumenes()) {
							fechadeingresoalaBasedeDatos = Parser.mkSFDate(element.getFechadeingresoalaBasedeDatos(),"dd-MM-yyyy");
						}
					}
					
					if(SiafaConstantes.UNO_LONG.equals(sqlSolicitante.getId().getRol().getIdRol())){
						List<FmatftTDetalleConsultasBuro> fmatftTDetalleConsultasBuroLista = (List<FmatftTDetalleConsultasBuro>) findByProperties(FmatftTDetalleConsultasBuro.class, "prospectoOperaciones.idProsOper = ?",idProsOper);
						if(!fmatftTDetalleConsultasBuroLista.isEmpty()){
							for (FmatftTDetalleConsultasBuro element : fmatftTDetalleConsultasBuroLista) {
								eliminar(element);
							}
						}
					}
					
					
					//////////////////
					if(SiafaConstantes.UNO_LONG.equals(sqlSolicitante.getId().getRol().getIdRol())){
						List<ConsultasEfectuadasVO> listaCuentas = (List<ConsultasEfectuadasVO>) respuestaReporteVO.getConsultas();
						for (ConsultasEfectuadasVO element : listaCuentas) {
							FmatftTDetalleConsultasBuro fmatftTDetalleConsultasBuro= new FmatftTDetalleConsultasBuro();
							if(element.getFechadeenqueBuroregistrolaconsulta()!=null){
								fmatftTDetalleConsultasBuro.setFechaConsulta(Parser.mkSFDate(element.getFechadeenqueBuroregistrolaconsulta(),"dd-MM-yyyy"));
							}else{
								fmatftTDetalleConsultasBuro.setFechaConsulta(null);
							}
							fmatftTDetalleConsultasBuro.setImporte((element.getImporteContrato()==null?"":element.getImporteContrato()));
							fmatftTDetalleConsultasBuro.setOtorgante((element.getNombredelOtorgante()==null?"":element.getNombredelOtorgante()));
							fmatftTDetalleConsultasBuro.setTipoContrato((element.getTipodeContrato()==null?"":element.getTipodeContrato()));
							fmatftTDetalleConsultasBuro.setResponsabilidad((element.getIndicadorTipodeResponsabilidad()==null?"":element.getIndicadorTipodeResponsabilidad()));
							//System.out.println(element.getImporteContrato()+": importeContrato"+element.getNombredelOtorgante()+": otorgante"+element.getTipodeContrato()+": tipoContrato"+element.getIndicadorTipodeResponsabilidad()+": tipoResponsabilidad");
							fmatftTDetalleConsultasBuro.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
							guardar(fmatftTDetalleConsultasBuro);
						}
					}
					String observacion = "";
					String mopFinal = "";
					Long idCredito = 1L;
					if (!respuestaReporteVO.getCuentas().isEmpty()) {
						for (CuentasVO cuenta : respuestaReporteVO.getCuentas()) {
							if (!Str.esVacio(cuenta.getTipodeCuenta()) && !Str.esVacio(cuenta.getFormadePagoMOPActual()) && (cuenta.getFechadeApertura() != null) && !Str.esVacio(cuenta.getNombredelotorgante())) {
								valorDatoBuroList.add(new ValorDatoBuro(null, sqlSolicitante.getId().getRol(), sqlSolicitante.getProspectoOperacion(), sqlSolicitante.getId().getFisica(), 0, idCredito.shortValue(), CveDatoBuro.TIPO_DE_CREDITO.getClave(), cuenta.getIdTipodeContrato()));
								valorDatoBuroList.add(new ValorDatoBuro(null, sqlSolicitante.getId().getRol(), sqlSolicitante.getProspectoOperacion(), sqlSolicitante.getId().getFisica(), 0, idCredito.shortValue(), CveDatoBuro.FORMA_DE_PAGO.getClave(), cuenta.getIdFormadePagoMOPActual()));														
								valorDatoBuroList.add(new ValorDatoBuro(null, sqlSolicitante.getId().getRol(), sqlSolicitante.getProspectoOperacion(), sqlSolicitante.getId().getFisica(), 0, idCredito.shortValue(), CveDatoBuro.CREDITO_MAXIMO.getClave(), cuenta.getCreditoMaximo()!= null ? cuenta.getCreditoMaximo().toString():"0"));
								valorDatoBuroList.add(new ValorDatoBuro(null, sqlSolicitante.getId().getRol(), sqlSolicitante.getProspectoOperacion(), sqlSolicitante.getId().getFisica(), 0, idCredito.shortValue(), CveDatoBuro.SALDO_ACTUAL.getClave(), cuenta.getSaldoActual()!= null ? cuenta.getSaldoActual().toString():"0"));
								valorDatoBuroList.add(new ValorDatoBuro(null, sqlSolicitante.getId().getRol(), sqlSolicitante.getProspectoOperacion(), sqlSolicitante.getId().getFisica(), 0, idCredito.shortValue(), CveDatoBuro.FECHA_APERTURA.getClave(), Parser.mkSFDate(cuenta.getFechadeApertura(),"dd-MM-yyyy")));
								valorDatoBuroList.add(new ValorDatoBuro(null, sqlSolicitante.getId().getRol(), sqlSolicitante.getProspectoOperacion(), sqlSolicitante.getId().getFisica(), 0, idCredito.shortValue(), CveDatoBuro.HISTORICO_PAGOS.getClave(), cuenta.getHistoricodePagos()));
								valorDatoBuroList.add(new ValorDatoBuro(null, sqlSolicitante.getId().getRol(), sqlSolicitante.getProspectoOperacion(), sqlSolicitante.getId().getFisica(), 0, idCredito.shortValue(), CveDatoBuro.CLAVES_OBSERVACION.getClave(), cuenta.getClavedeObservacion()));
								valorDatoBuroList.add(new ValorDatoBuro(null, sqlSolicitante.getId().getRol(), sqlSolicitante.getProspectoOperacion(), sqlSolicitante.getId().getFisica(), 0, idCredito.shortValue(), CveDatoBuro.FECHA_CIERRE.getClave(), Parser.mkSFDate(cuenta.getFechadeCierre(),"dd-MM-yyyy")));
								valorDatoBuroList.add(new ValorDatoBuro(null, sqlSolicitante.getId().getRol(), sqlSolicitante.getProspectoOperacion(), sqlSolicitante.getId().getFisica(), 0, idCredito.shortValue(), CveDatoBuro.TIPO_OTORGANTE.getClave(), cuenta.getNombredelotorgante()));
								valorDatoBuroList.add(new ValorDatoBuro(null, sqlSolicitante.getId().getRol(), sqlSolicitante.getProspectoOperacion(), sqlSolicitante.getId().getFisica(), 0, idCredito.shortValue(), CveDatoBuro.MONTO_PAGAR.getClave(), cuenta.getMontoaPagar()!= null ? cuenta.getMontoaPagar().toString():"0"));
								valorDatoBuroList.add(new ValorDatoBuro(null, sqlSolicitante.getId().getRol(), sqlSolicitante.getProspectoOperacion(), sqlSolicitante.getId().getFisica(), 0, idCredito.shortValue(), CveDatoBuro.TIPO_MONEDA.getClave(), cuenta.getClaveMoneda()));
								valorDatoBuroList.add(new ValorDatoBuro(null, sqlSolicitante.getId().getRol(), sqlSolicitante.getProspectoOperacion(), sqlSolicitante.getId().getFisica(), 0, idCredito.shortValue(), CveDatoBuro.FRECUENCIA_PAGO.getClave(), cuenta.getIdFrecuenciadePagos()));
								//nuevos
								valorDatoBuroList.add(new ValorDatoBuro(null, sqlSolicitante.getId().getRol(), sqlSolicitante.getProspectoOperacion(), sqlSolicitante.getId().getFisica(), 0, idCredito.shortValue(), CveDatoBuro.NOMBRE_OTORGANTE.getClave(), cuenta.getNombredelotorgante()));
								valorDatoBuroList.add(new ValorDatoBuro(null, sqlSolicitante.getId().getRol(), sqlSolicitante.getProspectoOperacion(), sqlSolicitante.getId().getFisica(), 0, idCredito.shortValue(), CveDatoBuro.TIPO_CUENTA.getClave(), cuenta.getIdTipodeCuenta()));
								valorDatoBuroList.add(new ValorDatoBuro(null, sqlSolicitante.getId().getRol(), sqlSolicitante.getProspectoOperacion(), sqlSolicitante.getId().getFisica(), 0, idCredito.shortValue(), CveDatoBuro.SALDO_VENCIDO.getClave(), cuenta.getSaldoVencido()));
								valorDatoBuroList.add(new ValorDatoBuro(null, sqlSolicitante.getId().getRol(), sqlSolicitante.getProspectoOperacion(), sqlSolicitante.getId().getFisica(), 0, idCredito.shortValue(), CveDatoBuro.LIMITE_CREDITO.getClave(), cuenta.getLimitedeCredito()));
								if(cuenta.getObservacionCuenta()!=null){
									if(cuenta.getObservacionCuenta().length() > 35){
										System.out.println(cuenta.getObservacionCuenta()+": observacion");
										observacion = cuenta.getObservacionCuenta().substring(0, 34);
									} 
								} 
								valorDatoBuroList.add(new ValorDatoBuro(null, sqlSolicitante.getId().getRol(), sqlSolicitante.getProspectoOperacion(), sqlSolicitante.getId().getFisica(), 0, idCredito.shortValue(), CveDatoBuro.OBSERVACION_CUENTA.getClave(), observacion));
								valorDatoBuroList.add(new ValorDatoBuro(null, sqlSolicitante.getId().getRol(), sqlSolicitante.getProspectoOperacion(), sqlSolicitante.getId().getFisica(), 0, idCredito.shortValue(), CveDatoBuro.FECHA_HISTORIAL.getClave(), Parser.mkSFDate(cuenta.getFechaRecientedelHistoricodePagos(),"dd-MM-yyyy")));
								valorDatoBuroList.add(new ValorDatoBuro(null, sqlSolicitante.getId().getRol(), sqlSolicitante.getProspectoOperacion(), sqlSolicitante.getId().getFisica(), 0, idCredito.shortValue(), CveDatoBuro.FECHA_BURO.getClave(), fechadeingresoalaBasedeDatos));
								
								valorDatoBuroList.add(new ValorDatoBuro(null, sqlSolicitante.getId().getRol(), sqlSolicitante.getProspectoOperacion(), sqlSolicitante.getId().getFisica(), 0, idCredito.shortValue(), CveDatoBuro.TIPO_DE_CONTRATO.getClave(), cuenta.getTipodeContrato()));
								valorDatoBuroList.add(new ValorDatoBuro(null, sqlSolicitante.getId().getRol(), sqlSolicitante.getProspectoOperacion(), sqlSolicitante.getId().getFisica(), 0, idCredito.shortValue(), CveDatoBuro.TIPO_DE_CUENTA.getClave(), cuenta.getTipodeCuenta()));
								valorDatoBuroList.add(new ValorDatoBuro(null, sqlSolicitante.getId().getRol(), sqlSolicitante.getProspectoOperacion(), sqlSolicitante.getId().getFisica(), 0, idCredito.shortValue(), CveDatoBuro.TIPO_DE_RESPONSABILIDAD.getClave(), cuenta.getTipodeResponsabilidad()));
								
								
								if(cuenta.getHistoricodePagos()!=null){
									if(cuenta.getHistoricodePagos().length() > 2){	
										mopFinal = cuenta.getHistoricodePagos().substring(0,1);
									}
								}
								valorDatoBuroList.add(new ValorDatoBuro(null, sqlSolicitante.getId().getRol(), sqlSolicitante.getProspectoOperacion(), sqlSolicitante.getId().getFisica(), 0, idCredito.shortValue(), CveDatoBuro.HISTORICO_PAGOS_ULTIMO.getClave(), mopFinal));
									
								++idCredito;
							} 
						}
						System.out.println("Fin de ciclo");
					} else {
						System.out.println(sqlSolicitante.getProspectoOperacion().getIdProsOper()+": Buro SIN cuentas");
					}
					
					////////////////////////////
					
					if(SiafaConstantes.DOS_LONG.equals(sqlSolicitante.getId().getRol().getIdRol())){
						
						List<FmatftTDetalleConsultasBuroAval> fmatftTDetalleConsultasBuroListaAval = (List<FmatftTDetalleConsultasBuroAval>) 
						findByProperties(FmatftTDetalleConsultasBuroAval.class, "fisicas.idPersona = ? and prospectoOperaciones.idProsOper = ?",sqlSolicitante.getId().getFisica().getIdPersona(),idProsOper);
						if(!fmatftTDetalleConsultasBuroListaAval.isEmpty()){
							for (FmatftTDetalleConsultasBuroAval element : fmatftTDetalleConsultasBuroListaAval) {
								eliminar(element);
							}
						}
						
						List<ConsultasEfectuadasVO> listaCuentasAval = (List<ConsultasEfectuadasVO>) respuestaReporteVO.getConsultas();
						for (ConsultasEfectuadasVO element : listaCuentasAval) {
							FmatftTDetalleConsultasBuroAval fmatftTDetalleConsultasBuro= new FmatftTDetalleConsultasBuroAval();
							if(element.getFechadeenqueBuroregistrolaconsulta()!=null){
								fmatftTDetalleConsultasBuro.setFechaConsulta(Parser.mkSFDate(element.getFechadeenqueBuroregistrolaconsulta(),"dd-MM-yyyy"));
							}else{
								fmatftTDetalleConsultasBuro.setFechaConsulta(null);
							}
							fmatftTDetalleConsultasBuro.setImporte((element.getImporteContrato()==null?"":element.getImporteContrato()));
							fmatftTDetalleConsultasBuro.setOtorgante((element.getNombredelOtorgante()==null?"":element.getNombredelOtorgante()));
							fmatftTDetalleConsultasBuro.setTipoContrato((element.getTipodeContrato()==null?"":element.getTipodeContrato()));
							fmatftTDetalleConsultasBuro.setResponsabilidad((element.getIndicadorTipodeResponsabilidad()==null?"":element.getIndicadorTipodeResponsabilidad()));
							fmatftTDetalleConsultasBuro.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
							fmatftTDetalleConsultasBuro.setFisicas(new Fisicas(sqlSolicitante.getId().getFisica().getIdPersona()));
							guardar(fmatftTDetalleConsultasBuro);
						}
			
					
					}
					
					
					
				} 
			}
			
			if (!conBuro) {
				throw new ValidationException("error.validacion","La solcitud no tiene datos de buro");
			}	
			
			return valorDatoBuroList;
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			log.error("Error al estructurar datos de ValorDatoBuro en la solicitud:" + idProsOper, e);
			throw new FinanMadridException(e, "error.general", "Error al estructurar datos de ValorDatoBuro en la solicitud:" + idProsOper);
		}
	}
	
	
	public List<FmatFtValorDatoBuroFormaliza> estructurarDatosParaCalculoFormalizacion(Long idProsOper, List<VwSolicitanteFisico> solicitantesList) throws finanmadrid.exceptions.ValidationException, FinanMadridException {
		log.debug("Estructurar datos de ValorDatoBuro en la solicitud " + idProsOper + "...");
		try {
			boolean conBuro = false;
			List<FmatFtValorDatoBuroFormaliza> valorDatoBuroList = new ArrayList<FmatFtValorDatoBuroFormaliza>();
			
			Prospecto prospecto = (Prospecto) findUniqueByProperties(Prospecto.class, " id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio = 28  and id.prospectoOperaciones.idProsOper = ? and statusActivo = 'S' ",idProsOper);
			if(prospecto != null) {
				if(prospecto.getId() != null) {
					if(prospecto.getId().getIdAccesorio() != null) {
						
						FmatFtBurosAutentFormaliza fmatFtBurosAutentFormaliza = (FmatFtBurosAutentFormaliza) findUniqueByProperties(FmatFtBurosAutentFormaliza.class, " idAutentFormaliza = ? ",prospecto.getId().getIdAccesorio());
						
						if(fmatFtBurosAutentFormaliza != null) {
							if(fmatFtBurosAutentFormaliza.getNumControlBc() != null) {
								if(fmatFtBurosAutentFormaliza.getCadRecibida() != null) {
									for (VwSolicitanteFisico sqlSolicitante : solicitantesList) {
										if (fmatFtBurosAutentFormaliza != null && sqlSolicitante.getProspectoFisico() != null) {
											conBuro = true;
											RespuestaReporteVO respuestaReporteVO = ParserRespuesta.parsea(fmatFtBurosAutentFormaliza.getCadRecibida());
											String fechadeingresoalaBasedeDatos = null;
											if(!respuestaReporteVO.getResumenes().isEmpty()){
												for (ResumendelExpedienteVO element : respuestaReporteVO.getResumenes()) {
													fechadeingresoalaBasedeDatos = Parser.mkSFDate(element.getFechadeingresoalaBasedeDatos(),"dd-MM-yyyy");
												}
											}
											
											if(SiafaConstantes.UNO_LONG.equals(sqlSolicitante.getId().getRol().getIdRol())){
												List<FmatFtDetalleConsultasFormal> fmatftTDetalleConsultasBuroLista = (List<FmatFtDetalleConsultasFormal>) findByProperties(FmatFtDetalleConsultasFormal.class, "prospectoOperaciones.idProsOper = ?",idProsOper);
												if(!fmatftTDetalleConsultasBuroLista.isEmpty()){
													for (FmatFtDetalleConsultasFormal element : fmatftTDetalleConsultasBuroLista) {
														eliminar(element);
													}
												}
											}
											
											
											//////////////////
											if(SiafaConstantes.UNO_LONG.equals(sqlSolicitante.getId().getRol().getIdRol())){
												List<ConsultasEfectuadasVO> listaCuentas = (List<ConsultasEfectuadasVO>) respuestaReporteVO.getConsultas();
												for (ConsultasEfectuadasVO element : listaCuentas) {
													FmatFtDetalleConsultasFormal fmatftTDetalleConsultasBuro= new FmatFtDetalleConsultasFormal();
													if(element.getFechadeenqueBuroregistrolaconsulta()!=null){
														fmatftTDetalleConsultasBuro.setFechaConsulta(Parser.mkSFDate(element.getFechadeenqueBuroregistrolaconsulta(),"dd-MM-yyyy"));
													}else{
														fmatftTDetalleConsultasBuro.setFechaConsulta(null);
													}
													fmatftTDetalleConsultasBuro.setImporte((element.getImporteContrato()==null?"":element.getImporteContrato()));
													fmatftTDetalleConsultasBuro.setOtorgante((element.getNombredelOtorgante()==null?"":element.getNombredelOtorgante()));
													fmatftTDetalleConsultasBuro.setTipoContrato((element.getTipodeContrato()==null?"":element.getTipodeContrato()));
													fmatftTDetalleConsultasBuro.setResponsabilidad((element.getIndicadorTipodeResponsabilidad()==null?"":element.getIndicadorTipodeResponsabilidad()));
													//System.out.println(element.getImporteContrato()+": importeContrato"+element.getNombredelOtorgante()+": otorgante"+element.getTipodeContrato()+": tipoContrato"+element.getIndicadorTipodeResponsabilidad()+": tipoResponsabilidad");
													fmatftTDetalleConsultasBuro.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
													guardar(fmatftTDetalleConsultasBuro);
												}
											}
											String observacion = "";
											String mopFinal = "";
											Long idCredito = 1L;
											if (!respuestaReporteVO.getCuentas().isEmpty()) {
												for (CuentasVO cuenta : respuestaReporteVO.getCuentas()) {
													if (!Str.esVacio(cuenta.getTipodeCuenta()) && !Str.esVacio(cuenta.getFormadePagoMOPActual()) && (cuenta.getFechadeApertura() != null) && !Str.esVacio(cuenta.getNombredelotorgante())) {
														valorDatoBuroList.add(new FmatFtValorDatoBuroFormaliza(null, sqlSolicitante.getId().getRol(), sqlSolicitante.getProspectoOperacion(), sqlSolicitante.getId().getFisica(), 0, idCredito.shortValue(), CveDatoBuro.TIPO_DE_CREDITO.getClave(), cuenta.getIdTipodeContrato()));
														valorDatoBuroList.add(new FmatFtValorDatoBuroFormaliza(null, sqlSolicitante.getId().getRol(), sqlSolicitante.getProspectoOperacion(), sqlSolicitante.getId().getFisica(), 0, idCredito.shortValue(), CveDatoBuro.FORMA_DE_PAGO.getClave(), cuenta.getIdFormadePagoMOPActual()));														
														valorDatoBuroList.add(new FmatFtValorDatoBuroFormaliza(null, sqlSolicitante.getId().getRol(), sqlSolicitante.getProspectoOperacion(), sqlSolicitante.getId().getFisica(), 0, idCredito.shortValue(), CveDatoBuro.CREDITO_MAXIMO.getClave(), cuenta.getCreditoMaximo()!= null ? cuenta.getCreditoMaximo().toString():"0"));
														valorDatoBuroList.add(new FmatFtValorDatoBuroFormaliza(null, sqlSolicitante.getId().getRol(), sqlSolicitante.getProspectoOperacion(), sqlSolicitante.getId().getFisica(), 0, idCredito.shortValue(), CveDatoBuro.SALDO_ACTUAL.getClave(), cuenta.getSaldoActual()!= null ? cuenta.getSaldoActual().toString():"0"));
														valorDatoBuroList.add(new FmatFtValorDatoBuroFormaliza(null, sqlSolicitante.getId().getRol(), sqlSolicitante.getProspectoOperacion(), sqlSolicitante.getId().getFisica(), 0, idCredito.shortValue(), CveDatoBuro.FECHA_APERTURA.getClave(), Parser.mkSFDate(cuenta.getFechadeApertura(),"dd-MM-yyyy")));
														valorDatoBuroList.add(new FmatFtValorDatoBuroFormaliza(null, sqlSolicitante.getId().getRol(), sqlSolicitante.getProspectoOperacion(), sqlSolicitante.getId().getFisica(), 0, idCredito.shortValue(), CveDatoBuro.HISTORICO_PAGOS.getClave(), cuenta.getHistoricodePagos()));
														valorDatoBuroList.add(new FmatFtValorDatoBuroFormaliza(null, sqlSolicitante.getId().getRol(), sqlSolicitante.getProspectoOperacion(), sqlSolicitante.getId().getFisica(), 0, idCredito.shortValue(), CveDatoBuro.CLAVES_OBSERVACION.getClave(), cuenta.getClavedeObservacion()));
														valorDatoBuroList.add(new FmatFtValorDatoBuroFormaliza(null, sqlSolicitante.getId().getRol(), sqlSolicitante.getProspectoOperacion(), sqlSolicitante.getId().getFisica(), 0, idCredito.shortValue(), CveDatoBuro.FECHA_CIERRE.getClave(), Parser.mkSFDate(cuenta.getFechadeCierre(),"dd-MM-yyyy")));
														valorDatoBuroList.add(new FmatFtValorDatoBuroFormaliza(null, sqlSolicitante.getId().getRol(), sqlSolicitante.getProspectoOperacion(), sqlSolicitante.getId().getFisica(), 0, idCredito.shortValue(), CveDatoBuro.TIPO_OTORGANTE.getClave(), cuenta.getNombredelotorgante()));
														valorDatoBuroList.add(new FmatFtValorDatoBuroFormaliza(null, sqlSolicitante.getId().getRol(), sqlSolicitante.getProspectoOperacion(), sqlSolicitante.getId().getFisica(), 0, idCredito.shortValue(), CveDatoBuro.MONTO_PAGAR.getClave(), cuenta.getMontoaPagar()!= null ? cuenta.getMontoaPagar().toString():"0"));
														valorDatoBuroList.add(new FmatFtValorDatoBuroFormaliza(null, sqlSolicitante.getId().getRol(), sqlSolicitante.getProspectoOperacion(), sqlSolicitante.getId().getFisica(), 0, idCredito.shortValue(), CveDatoBuro.TIPO_MONEDA.getClave(), cuenta.getClaveMoneda()));
														valorDatoBuroList.add(new FmatFtValorDatoBuroFormaliza(null, sqlSolicitante.getId().getRol(), sqlSolicitante.getProspectoOperacion(), sqlSolicitante.getId().getFisica(), 0, idCredito.shortValue(), CveDatoBuro.FRECUENCIA_PAGO.getClave(), cuenta.getIdFrecuenciadePagos()));
														//nuevos
														valorDatoBuroList.add(new FmatFtValorDatoBuroFormaliza(null, sqlSolicitante.getId().getRol(), sqlSolicitante.getProspectoOperacion(), sqlSolicitante.getId().getFisica(), 0, idCredito.shortValue(), CveDatoBuro.NOMBRE_OTORGANTE.getClave(), cuenta.getNombredelotorgante()));
														valorDatoBuroList.add(new FmatFtValorDatoBuroFormaliza(null, sqlSolicitante.getId().getRol(), sqlSolicitante.getProspectoOperacion(), sqlSolicitante.getId().getFisica(), 0, idCredito.shortValue(), CveDatoBuro.TIPO_CUENTA.getClave(), cuenta.getIdTipodeCuenta()));
														valorDatoBuroList.add(new FmatFtValorDatoBuroFormaliza(null, sqlSolicitante.getId().getRol(), sqlSolicitante.getProspectoOperacion(), sqlSolicitante.getId().getFisica(), 0, idCredito.shortValue(), CveDatoBuro.SALDO_VENCIDO.getClave(), cuenta.getSaldoVencido()));
														valorDatoBuroList.add(new FmatFtValorDatoBuroFormaliza(null, sqlSolicitante.getId().getRol(), sqlSolicitante.getProspectoOperacion(), sqlSolicitante.getId().getFisica(), 0, idCredito.shortValue(), CveDatoBuro.LIMITE_CREDITO.getClave(), cuenta.getLimitedeCredito()));
														if(cuenta.getObservacionCuenta()!=null){
															if(cuenta.getObservacionCuenta().length() > 35){
																System.out.println(cuenta.getObservacionCuenta()+": observacion");
																observacion = cuenta.getObservacionCuenta().substring(0, 34);
															} 
														} 
														valorDatoBuroList.add(new FmatFtValorDatoBuroFormaliza(null, sqlSolicitante.getId().getRol(), sqlSolicitante.getProspectoOperacion(), sqlSolicitante.getId().getFisica(), 0, idCredito.shortValue(), CveDatoBuro.OBSERVACION_CUENTA.getClave(), observacion));
														valorDatoBuroList.add(new FmatFtValorDatoBuroFormaliza(null, sqlSolicitante.getId().getRol(), sqlSolicitante.getProspectoOperacion(), sqlSolicitante.getId().getFisica(), 0, idCredito.shortValue(), CveDatoBuro.FECHA_HISTORIAL.getClave(), Parser.mkSFDate(cuenta.getFechaRecientedelHistoricodePagos(),"dd-MM-yyyy")));
														valorDatoBuroList.add(new FmatFtValorDatoBuroFormaliza(null, sqlSolicitante.getId().getRol(), sqlSolicitante.getProspectoOperacion(), sqlSolicitante.getId().getFisica(), 0, idCredito.shortValue(), CveDatoBuro.FECHA_BURO.getClave(), fechadeingresoalaBasedeDatos));
														
														valorDatoBuroList.add(new FmatFtValorDatoBuroFormaliza(null, sqlSolicitante.getId().getRol(), sqlSolicitante.getProspectoOperacion(), sqlSolicitante.getId().getFisica(), 0, idCredito.shortValue(), CveDatoBuro.TIPO_DE_CONTRATO.getClave(), cuenta.getTipodeContrato()));
														valorDatoBuroList.add(new FmatFtValorDatoBuroFormaliza(null, sqlSolicitante.getId().getRol(), sqlSolicitante.getProspectoOperacion(), sqlSolicitante.getId().getFisica(), 0, idCredito.shortValue(), CveDatoBuro.TIPO_DE_CUENTA.getClave(), cuenta.getTipodeCuenta()));
														valorDatoBuroList.add(new FmatFtValorDatoBuroFormaliza(null, sqlSolicitante.getId().getRol(), sqlSolicitante.getProspectoOperacion(), sqlSolicitante.getId().getFisica(), 0, idCredito.shortValue(), CveDatoBuro.TIPO_DE_RESPONSABILIDAD.getClave(), cuenta.getTipodeResponsabilidad()));
														
														
														if(cuenta.getHistoricodePagos()!=null){
															if(cuenta.getHistoricodePagos().length() > 2){	
																mopFinal = cuenta.getHistoricodePagos().substring(0,1);
															}
														}
														valorDatoBuroList.add(new FmatFtValorDatoBuroFormaliza(null, sqlSolicitante.getId().getRol(), sqlSolicitante.getProspectoOperacion(), sqlSolicitante.getId().getFisica(), 0, idCredito.shortValue(), CveDatoBuro.HISTORICO_PAGOS_ULTIMO.getClave(), mopFinal));
															
														++idCredito;
													} 
												}
												System.out.println("Fin de ciclo");
											} else {
												System.out.println(sqlSolicitante.getProspectoOperacion().getIdProsOper()+": Buro SIN cuentas");
											}
											
											////////////////////////////
											
										} 
									}
								}
							}
						}
					}
				}
			}
			
			if (!conBuro) {
				throw new ValidationException("error.validacion","La solcitud no tiene datos de buro");
			}	
			
			return valorDatoBuroList;
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			log.error("Error al estructurar datos de ValorDatoBuro en la solicitud:" + idProsOper, e);
			throw new FinanMadridException(e, "error.general", "Error al estructurar datos de ValorDatoBuro en la solicitud:" + idProsOper);
		}
	}
	
	
	public String generaAtributoColorCP( Double capacidadPago){
		FmatfTParametrosScoring parametrosScoring = this.obtenerParametrosScoring();
		
		if(capacidadPago <=0){
			 return "color:red";
		}else if(capacidadPago>0 && capacidadPago< parametrosScoring.getCapacidadPago() ){
			return "color:yellow";
		}else if(capacidadPago>=parametrosScoring.getCapacidadPago() ){
			return "color:green";
		}else return "";
	}

	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.autorizaciones.detalleSolicitud.scoring.NvoScoringService#obtenerTipoEmpleoScoreTitular(java.lang.Long)
	 */
	public Long obtenerTipoEmpleoScoreTitular (Long idProsOper, ScoringForm forma) throws FinanMadridException{
		Empleos empleos = null;
		List<Prospecto> prospectoLista = (List<Prospecto>) findByProperties(Prospecto.class, "id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio = 3" +
				"  and statusActivo = 'S' and id.prospectoOperaciones.idProsOper =  ?",idProsOper);
		if(!prospectoLista.isEmpty()){
			for (Prospecto element : prospectoLista) {
				empleos = (Empleos) findUniqueByProperties(Empleos.class, " idEmpleo = ? ",element.getId().getIdAccesorio());
			}
		}
		System.out.println("obtenerTipoEmpleoScoreTitular: "+empleos.getCatTiposContrato().getDescripcion() +" peso: "+empleos.getCatTiposContrato().getPesoScore()+"");
		
		forma.setTipo_empleo(empleos.getCatTiposContrato().getDescripcion());
		forma.setTipo_empleo_puntos(empleos.getCatTiposContrato().getPesoScore());
		if("".equals(forma.getEngancheVariable())){
				FmatFtScoringTripartito fmatFtScoringTripartitoInicial = (FmatFtScoringTripartito) findUniqueByProperties(FmatFtScoringTripartito.class, "prospectoOperaciones.idProsOper = ?  ", idProsOper);
				if(fmatFtScoringTripartitoInicial!= null){
					fmatFtScoringTripartitoInicial.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
					
					if("20240109".equals(forma.getDeterminaTipoCiScore())) {
						fmatFtScoringTripartitoInicial.setFecha(new Date());
					}
					
					fmatFtScoringTripartitoInicial.setTipo_empleo(empleos.getCatTiposContrato().getDescripcion());
					fmatFtScoringTripartitoInicial.setTipo_empleo_puntos(empleos.getCatTiposContrato().getPesoScore());
					
					fmatFtScoringTripartitoInicial.setImporteFinanciado(null);
					fmatFtScoringTripartitoInicial.setImporteFinanciadoPuntos(null);
					fmatFtScoringTripartitoInicial.setEdad(null);
					fmatFtScoringTripartitoInicial.setEdadPuntos(null);
					fmatFtScoringTripartitoInicial.setClienteRepetitivo(null);
					fmatFtScoringTripartitoInicial.setClienteRepetitivoPuntos(null);
					
					guardar(fmatFtScoringTripartitoInicial);
				}
		}
		return (empleos.getCatTiposContrato()==null?66L:empleos.getCatTiposContrato().getPesoScore());
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.autorizaciones.detalleSolicitud.scoring.NvoScoringService#obtenerArraigoLaboralScoreTitular(java.lang.Long)
	 */
	public Long obtenerArraigoLaboralScoreTitular (Long idProsOper, ScoringForm forma) throws FinanMadridException{
		Empleos empleos = null;
		Domicilios domicilios = null;
		Long anios = 0L;
		Long meses = 0L;

		
		CatParametros catParametrosSofipo = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", 
				AutorizacionesConstantes.SWITCH_PROPIETARIO_SOFIPO);
		if("ACTIVO".equals(catParametrosSofipo.getValor())) {
			
			List<Prospecto> prospectoLista = (List<Prospecto>) findByProperties(Prospecto.class, "id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio = 1" +
					"  and statusActivo = 'S' and id.prospectoOperaciones.idProsOper =  ?",idProsOper);
			if(!prospectoLista.isEmpty()){
				for (Prospecto element : prospectoLista) {
					domicilios = (Domicilios) findUniqueByProperties(Domicilios.class, " idDomicilio = ? ",element.getId().getIdAccesorio());
				}
			}
			
			anios = domicilios.getAniosResidencia()* 12L;
			meses = domicilios.getMesesResidencia();

			
		}else {
			
			List<Prospecto> prospectoLista = (List<Prospecto>) findByProperties(Prospecto.class, "id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio = 3" +
					"  and statusActivo = 'S' and id.prospectoOperaciones.idProsOper =  ?",idProsOper);
			if(!prospectoLista.isEmpty()){
				for (Prospecto element : prospectoLista) {
					empleos = (Empleos) findUniqueByProperties(Empleos.class, " idEmpleo = ? ",element.getId().getIdAccesorio());
				}
			}
			
			anios = empleos.getAniosLaborados()* 12L;
			meses = empleos.getMesesLaborados();

		}
		

		 
		Long totalmeses = anios + meses ;
		
		Long puntosScore = SiafaConstantes.CERO_LONG;
		
		if("20230101".equals(forma.getDeterminaTipoCiScore())) {
		
			CatParametros catParametrosBase = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.PESO_SCORING_RANGO_90);
			puntosScore= new Long(catParametrosBase.getValor());
			
			if(totalmeses > 0 && totalmeses <= 12){
				CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.PESO_SCORING_RANGO_90);
				puntosScore = new Long(catParametros.getValor());
				//puntosScore =90L;
			}else if(totalmeses >= 13 && totalmeses <= 24){
				CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.PESO_SCORING_RANGO_134);
				puntosScore = new Long(catParametros.getValor());
				//puntosScore = 134L;
			}else if(totalmeses >= 25 && totalmeses <= 48){
				CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.PESO_SCORING_RANGO_115);
				puntosScore = new Long(catParametros.getValor());
				//puntosScore = 115L;
			}else if(totalmeses >= 49 && totalmeses <= 84){
				CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.PESO_SCORING_RANGO_95);
				puntosScore = new Long(catParametros.getValor());
				//puntosScore = 95L;
			}else if(totalmeses >= 85 && totalmeses <= 144){
				CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.PESO_SCORING_RANGO_102);
				puntosScore = new Long(catParametros.getValor());
				//puntosScore = 102L;
			}else if(totalmeses >= 145 && totalmeses <= 180){
				CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.PESO_SCORING_RANGO_107);
				puntosScore = new Long(catParametros.getValor());
				//puntosScore = 107L;
			}else if(totalmeses >= 181 && totalmeses <= 240){
				CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.PESO_SCORING_RANGO_132);
				puntosScore = new Long(catParametros.getValor());
				//puntosScore = 132L;
			}else if(totalmeses > 240){
				CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.PESO_SCORING_RANGO_154);
				puntosScore = new Long(catParametros.getValor());
				//puntosScore = 154L;
			}
		
		}else if("20240109".equals(forma.getDeterminaTipoCiScore())) {
		
			
			if("ACTIVO".equals(catParametrosSofipo.getValor())) {
				
				puntosScore= 0L;
				
				if(totalmeses > 0 && totalmeses <= 24){
					puntosScore = 123L;
				}else if(totalmeses >= 25 && totalmeses <= 60){
					puntosScore = 106L;
				}else if(totalmeses >= 61 && totalmeses <= 180){
					puntosScore = 109L;
				}else if(totalmeses >= 181){
					puntosScore = 147L;
				}else{
					puntosScore= 0L;
				}
				
			}else {
				
				puntosScore= 69L;
				
				if(totalmeses > 0 && totalmeses <= 36){
					puntosScore = 74L;
				}else if(totalmeses >= 37 && totalmeses <= 60){
					puntosScore = 79L;
				}else if(totalmeses >= 61 && totalmeses <= 120){
					puntosScore = 81L;
				}else if(totalmeses >= 121 && totalmeses <= 180){
					puntosScore = 83L;
				}else if(totalmeses >= 181 && totalmeses <= 240){
					puntosScore = 95L;
				}else if(totalmeses >= 241 && totalmeses <= 420){
					puntosScore = 102L;
				}else if(totalmeses >= 421){
					puntosScore = 108L;
				}else {
					puntosScore= 69L;
				}
				
			}
			
			

			
			
			
			
			
		
		}else{
		
			puntosScore= 69L;
		
			if(totalmeses > 0 && totalmeses <= 36){
				puntosScore = 74L;
			}else if(totalmeses >= 37 && totalmeses <= 60){
				puntosScore = 79L;
			}else if(totalmeses >= 61 && totalmeses <= 120){
				puntosScore = 81L;
			}else if(totalmeses >= 121 && totalmeses <= 180){
				puntosScore = 83L;
			}else if(totalmeses >= 181 && totalmeses <= 240){
				puntosScore = 95L;
			}else if(totalmeses >= 241 && totalmeses <= 420){
				puntosScore = 102L;
			}else if(totalmeses >= 421){
				puntosScore = 108L;
			}else {
				puntosScore= 69L;
			}
		
		}
		
		if("ACTIVO".equals(catParametrosSofipo.getValor())) {
			forma.setArraigo_laboral(domicilios.getAniosResidencia()+" Años "+domicilios.getMesesResidencia()+" Meses");
		}else {
			forma.setArraigo_laboral(empleos.getAniosLaborados()+" Años "+empleos.getMesesLaborados()+" Meses");
		}
		
		forma.setArraigo_laboral_puntos(puntosScore);
		
		if("".equals(forma.getEngancheVariable())){
				FmatFtScoringTripartito fmatFtScoringTripartitoInicial = (FmatFtScoringTripartito) findUniqueByProperties(FmatFtScoringTripartito.class, "prospectoOperaciones.idProsOper = ?  ", idProsOper);
				if(fmatFtScoringTripartitoInicial!= null){
					fmatFtScoringTripartitoInicial.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
					
					if("20240109".equals(forma.getDeterminaTipoCiScore())) {
							fmatFtScoringTripartitoInicial.setFecha(new Date());
					}
					
					fmatFtScoringTripartitoInicial.setArraigo_laboral(totalmeses);
					fmatFtScoringTripartitoInicial.setArraigo_laboral_puntos(puntosScore);
					
					fmatFtScoringTripartitoInicial.setImporteFinanciado(null);
					fmatFtScoringTripartitoInicial.setImporteFinanciadoPuntos(null);
					fmatFtScoringTripartitoInicial.setEdad(null);
					fmatFtScoringTripartitoInicial.setEdadPuntos(null);
					fmatFtScoringTripartitoInicial.setClienteRepetitivo(null);
					fmatFtScoringTripartitoInicial.setClienteRepetitivoPuntos(null);
					
					guardar(fmatFtScoringTripartitoInicial);
				}
		}
		System.out.println("obtenerArraigoLaboralScoreTitular totalmeses: "+totalmeses +"puntosScore: "+puntosScore);
		return puntosScore;
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.autorizaciones.detalleSolicitud.scoring.NvoScoringService#obtenerEngancheScoreTitular(java.lang.Long)
	 */
	public Long obtenerEngancheScoreTitular (Long idProsOper, String engancheVariable, ScoringForm forma) throws FinanMadridException{
		VwProsVehiculoCotizacion vwProsVehiculoCotizacion = (VwProsVehiculoCotizacion) findUniqueByProperties(VwProsVehiculoCotizacion.class, " idProsOper = ? ",
				idProsOper);
		Cotizaciones cotizaciones = (Cotizaciones) findUniqueByProperties(Cotizaciones.class, " idCotizacion = ? ",
				vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
		
		Long puntosScore = SiafaConstantes.CERO_LONG;
		Double valorVehiculo = cotizaciones.getValorVehiculo();
		Double enganche = 0.0;
		Double porcentajeEnganche = 0.0; 
		//Double enganchePorcentajeFormulario = 0.0;
		
		if("".equals(engancheVariable) || engancheVariable == null){
			enganche = cotizaciones.getEnganche();
			porcentajeEnganche = enganche *100 / valorVehiculo;
			porcentajeEnganche = Parser.round2(porcentajeEnganche);
		}else{
			porcentajeEnganche = new Double(engancheVariable);
		}
		
	
		
		if("20230101".equals(forma.getDeterminaTipoCiScore())) {
		
			if(porcentajeEnganche >= 0.0 && porcentajeEnganche <= 20.0){
	//			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.PESO_SCORING_ENGANCHE_90);
	//			puntosScore = new Long(catParametros.getValor());
				puntosScore =95L;
			}else if(porcentajeEnganche >= 20.01 && porcentajeEnganche <= 30.0){
	//			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.PESO_SCORING_ENGANCHE_134);
	//			puntosScore = new Long(catParametros.getValor());
				puntosScore = 105L;
			}else if(porcentajeEnganche >= 30.01 && porcentajeEnganche <= 40.0){
	//			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.PESO_SCORING_ENGANCHE_115);
	//			puntosScore = new Long(catParametros.getValor());
				puntosScore = 134L;
			}else if(porcentajeEnganche >= 40.01 && porcentajeEnganche <= 55.0){
	//			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.PESO_SCORING_ENGANCHE_95);
	//			puntosScore = new Long(catParametros.getValor());
				puntosScore = 188L;
			}else if(porcentajeEnganche > 55.0){
	//			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.PESO_SCORING_ENGANCHE_154);
	//			puntosScore = new Long(catParametros.getValor());
				puntosScore = 231L;
			}
		}else if("20240109".equals(forma.getDeterminaTipoCiScore())) {
			
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", 
					AutorizacionesConstantes.SWITCH_PROPIETARIO_SOFIPO);
			if("ACTIVO".equals(catParametros.getValor())) {
				
				if(porcentajeEnganche >= 0.0 && porcentajeEnganche <= 20.0){
					puntosScore =99L;
				}else if(porcentajeEnganche >= 20.01 && porcentajeEnganche <= 30.0){
					puntosScore = 121L;
				}else if(porcentajeEnganche >= 30.01 && porcentajeEnganche <= 40.0){
					puntosScore = 151L;
				}else if(porcentajeEnganche >= 40.01 && porcentajeEnganche <= 50.0){
					puntosScore = 158L;
				}else if(porcentajeEnganche >= 50.01){
					puntosScore = 158L;
				}
				
			}else {
				
				if(porcentajeEnganche >= 0.0 && porcentajeEnganche <= 15.0){
					puntosScore =56L;
				}else if(porcentajeEnganche >= 15.01 && porcentajeEnganche <= 20.0){
					puntosScore = 66L;
				}else if(porcentajeEnganche >= 20.01 && porcentajeEnganche <= 30.0){
					puntosScore = 85L;
				}else if(porcentajeEnganche >= 30.01 && porcentajeEnganche <= 35.0){
					puntosScore = 97L;
				}else if(porcentajeEnganche >= 35.01 && porcentajeEnganche <= 50.0){
					puntosScore = 126L;
				}else if(porcentajeEnganche >= 50.01 && porcentajeEnganche <= 70.0){
					puntosScore = 140L;
				}else if(porcentajeEnganche >= 70.01){
					puntosScore = 204L;
				}
			}
					
		}else{
			
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", 
					AutorizacionesConstantes.SWITCH_PROPIETARIO_SOFIPO);
			if("ACTIVO".equals(catParametros.getValor())) {
				
				if(porcentajeEnganche >= 0.0 && porcentajeEnganche <= 20.0){
					puntosScore =99L;
				}else if(porcentajeEnganche >= 20.01 && porcentajeEnganche <= 30.0){
					puntosScore = 121L;
				}else if(porcentajeEnganche >= 30.01 && porcentajeEnganche <= 40.0){
					puntosScore = 151L;
				}else if(porcentajeEnganche >= 40.01 && porcentajeEnganche <= 50.0){
					puntosScore = 158L;
				}else if(porcentajeEnganche >= 50.01){
					puntosScore = 158L;
				}
				
			}else {
				
				if(porcentajeEnganche >= 0.0 && porcentajeEnganche <= 15.0){
					puntosScore =56L;
				}else if(porcentajeEnganche >= 15.01 && porcentajeEnganche <= 20.0){
					puntosScore = 66L;
				}else if(porcentajeEnganche >= 20.01 && porcentajeEnganche <= 30.0){
					puntosScore = 85L;
				}else if(porcentajeEnganche >= 30.01 && porcentajeEnganche <= 35.0){
					puntosScore = 97L;
				}else if(porcentajeEnganche >= 35.01 && porcentajeEnganche <= 50.0){
					puntosScore = 126L;
				}else if(porcentajeEnganche >= 50.01 && porcentajeEnganche <= 70.0){
					puntosScore = 140L;
				}else if(porcentajeEnganche >= 70.01){
					puntosScore = 204L;
				}
				
			}
		}
		
		
		
		
		forma.setEnganche(porcentajeEnganche);
		forma.setEnganche_puntos(puntosScore);

		if("".equals(forma.getEngancheVariable())){
				FmatFtScoringTripartito fmatFtScoringTripartitoInicial = (FmatFtScoringTripartito) findUniqueByProperties(FmatFtScoringTripartito.class, "prospectoOperaciones.idProsOper = ?  ", idProsOper);
				if(fmatFtScoringTripartitoInicial!= null){
					fmatFtScoringTripartitoInicial.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
					
					if("20240109".equals(forma.getDeterminaTipoCiScore())) {
						fmatFtScoringTripartitoInicial.setFecha(new Date());
					}
					
					fmatFtScoringTripartitoInicial.setEnganche(porcentajeEnganche);
					fmatFtScoringTripartitoInicial.setEnganche_puntos(puntosScore);
					
					fmatFtScoringTripartitoInicial.setImporteFinanciado(null);
					fmatFtScoringTripartitoInicial.setImporteFinanciadoPuntos(null);
					fmatFtScoringTripartitoInicial.setEdad(null);
					fmatFtScoringTripartitoInicial.setEdadPuntos(null);
					fmatFtScoringTripartitoInicial.setClienteRepetitivo(null);
					fmatFtScoringTripartitoInicial.setClienteRepetitivoPuntos(null);
					
					guardar(fmatFtScoringTripartitoInicial);
				}
		}
		
		System.out.println("obtenerEngancheScoreTitular  porcentajeEnganche: "+porcentajeEnganche+" puntosScore:"+puntosScore);
		return puntosScore;
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.autorizaciones.detalleSolicitud.scoring.NvoScoringService#obtenerCapacidadPagoScoreTitular(java.lang.Long)
	 */
	public Long obtenerCapacidadPagoScoreTitular (Long idProsOper, ScoringForm forma) throws FinanMadridException{
		
		NvoScoringOperacion nvoScoringOperacion = (NvoScoringOperacion) findUniqueByProperties(NvoScoringOperacion.class, " prospectoOperaciones.idProsOper = ? ",
				idProsOper);
		FmatfTScoringIndividual fmatfTScoringIndividual = (FmatfTScoringIndividual) findUniqueByProperties(FmatfTScoringIndividual.class, " scoringOperacion.idScoring = ? and rol.idRol = 1 ",
				nvoScoringOperacion.getIdScoring());
		
		Double capacidadPago = fmatfTScoringIndividual.getCapacidadPago();
		
		Long puntosScore = SiafaConstantes.CERO_LONG;

		if("20230101".equals(forma.getDeterminaTipoCiScore())) {
			if(capacidadPago <= 0){
				CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.PESO_SCORING_CAPACIDAD_100);
				puntosScore = new Long(catParametros.getValor());
			}else if(capacidadPago >= 0.01 && capacidadPago <= 2.49){
				CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.PESO_SCORING_CAPACIDAD_105);
				puntosScore = new Long(catParametros.getValor());
			}else if(capacidadPago >= 2.50 && capacidadPago <= 12){
				CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.PESO_SCORING_CAPACIDAD_122);
				puntosScore = new Long(catParametros.getValor());
			}else if(capacidadPago >= 12.01){
				CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.PESO_SCORING_CAPACIDAD_161);
				puntosScore = new Long(catParametros.getValor());
			}else{
				CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.PESO_SCORING_CAPACIDAD_100);
				puntosScore = new Long(catParametros.getValor());
			}
		}else if("20240109".equals(forma.getDeterminaTipoCiScore())) {
		
			if(capacidadPago < 0){
				puntosScore = 56L;
			}else if(capacidadPago >= 0.0 && capacidadPago <= 2.4){
				puntosScore = 61L;
			}else if(capacidadPago >= 2.41 && capacidadPago <= 10){
				puntosScore = 82L;
			}else if(capacidadPago >= 10.01){
				puntosScore = 92L;
			}else{
				puntosScore = 56L;
			}
		}else{
		
			if(capacidadPago < 0){
				puntosScore = 56L;
			}else if(capacidadPago >= 0.0 && capacidadPago <= 2.4){
				puntosScore = 61L;
			}else if(capacidadPago >= 2.41 && capacidadPago <= 10){
				puntosScore = 82L;
			}else if(capacidadPago >= 10.01){
				puntosScore = 92L;
			}else{
				puntosScore = 56L;
			}
		}
		
		forma.setCapacidad_pago(capacidadPago);
		forma.setCapacidad_pago_puntos(puntosScore);
		
		if("".equals(forma.getEngancheVariable())){
				FmatFtScoringTripartito fmatFtScoringTripartitoInicial = (FmatFtScoringTripartito) findUniqueByProperties(FmatFtScoringTripartito.class, "prospectoOperaciones.idProsOper = ?  ", idProsOper);
				if(fmatFtScoringTripartitoInicial!= null){
					fmatFtScoringTripartitoInicial.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
					
					if("20240109".equals(forma.getDeterminaTipoCiScore())) {
						fmatFtScoringTripartitoInicial.setFecha(new Date());
					}
					
					fmatFtScoringTripartitoInicial.setCapacidad_pago(capacidadPago);
					fmatFtScoringTripartitoInicial.setCapacidad_pago_puntos(puntosScore);
					
					fmatFtScoringTripartitoInicial.setImporteFinanciado(null);
					fmatFtScoringTripartitoInicial.setImporteFinanciadoPuntos(null);
					fmatFtScoringTripartitoInicial.setEdad(null);
					fmatFtScoringTripartitoInicial.setEdadPuntos(null);
					fmatFtScoringTripartitoInicial.setClienteRepetitivo(null);
					fmatFtScoringTripartitoInicial.setClienteRepetitivoPuntos(null);
					
					guardar(fmatFtScoringTripartitoInicial);
				}
		}
		
		System.out.println("obtenerCapacidadPagoScoreTitular  capacidadPago: "+capacidadPago+"puntosScore: "+puntosScore);
		return puntosScore;
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.autorizaciones.detalleSolicitud.scoring.NvoScoringService#obtenerBCScoreTitular(java.lang.Long)
	 */
	public Long obtenerBCScoreTitular (Long idProsOper, ScoringForm forma) throws FinanMadridException{
		
		NvoScoringOperacion nvoScoringOperacion = (NvoScoringOperacion) findUniqueByProperties(NvoScoringOperacion.class, " prospectoOperaciones.idProsOper = ? ",
				idProsOper);
		FmatfTScoringIndividual fmatfTScoringIndividual = (FmatfTScoringIndividual) findUniqueByProperties(FmatfTScoringIndividual.class, " scoringOperacion.idScoring = ? and rol.idRol = 1 ",
				nvoScoringOperacion.getIdScoring());
		
		Long BC = (fmatfTScoringIndividual.getBcscore()==null?SiafaConstantes.CERO_LONG:fmatfTScoringIndividual.getBcscore().intValue());
		
		Long puntosScore = SiafaConstantes.CERO_LONG;
	
		
		CatParametros catParametrosFecha = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.FECHA_BCSCORE_NUEVO_CALCULO_BURO);
		//ProspectoOperaciones prospectoOperacion = (ProspectoOperaciones) findById(idProsOper, ProspectoOperaciones.class);
		
		Date fechaHoy = new Date();
		
		if(fechaHoy.after(Parser.mkDate(catParametrosFecha.getValor())) ||
				fechaHoy.equals(Parser.mkDate(catParametrosFecha.getValor()))   ) {
		
//		if(Parser.mkDate(Parser.shDate(prospectoOperacion.getFechaEntrada())).after(Parser.mkDate(catParametrosFecha.getValor())) ||
//				Parser.mkDate(Parser.shDate(prospectoOperacion.getFechaEntrada())).equals(Parser.mkDate(catParametrosFecha.getValor()))   ) {
			
			
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", 
					AutorizacionesConstantes.SWITCH_PROPIETARIO_SOFIPO);
			if("ACTIVO".equals(catParametros.getValor())) {
				
				if(BC < 0){
					puntosScore = 53L;
				}else if(BC >= 0 && BC <=625){
					puntosScore = 53L;
				}else if(BC >= 626 && BC <= 650){
					puntosScore = 75L;
				}else if(BC >= 651 && BC <= 675){
					puntosScore = 110L;
				}else if(BC >= 676 && BC <= 700){
					puntosScore = 138L;
				}else if(BC >= 701 && BC <= 725){
					puntosScore = 156L;
				}else if(BC >= 726 && BC <= 850){
					puntosScore = 210L;
				}else{
					puntosScore = 53L;
				}
			}else {
				
				if(BC < 0){
					puntosScore = 70L;
				}else if(BC >= 0 && BC <=660){
					puntosScore = 75L;
				}else if(BC >= 661 && BC <= 675){
					puntosScore = 85L;
				}else if(BC >= 676 && BC <= 695){
					puntosScore = 93L;
				}else if(BC >= 696 && BC <= 725){
					puntosScore = 100L;
				}else if(BC >= 726 && BC <= 735){
					puntosScore = 120L;
				}else if(BC >= 736 && BC <= 805){
					puntosScore = 189L;
				}else{
					puntosScore = 70L;
				}
			}
			
		}else {
			
			if("20230101".equals(forma.getDeterminaTipoCiScore())) {
				
				if(BC <= 0){
					CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.PESO_SCORING_BC_66);
					puntosScore = new Long(catParametros.getValor());
				}else if(BC >= 1 && BC <=600){
					CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.PESO_SCORING_BC_71);
					puntosScore = new Long(catParametros.getValor());
				}else if(BC >= 601 && BC <= 625){
					CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.PESO_SCORING_BC_81);
					puntosScore = new Long(catParametros.getValor());
				}else if(BC >= 626 && BC <= 650){
					CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.PESO_SCORING_BC_89);
					puntosScore = new Long(catParametros.getValor());
				}else if(BC >= 651 && BC <= 675){
					CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.PESO_SCORING_BC_134);
					puntosScore = new Long(catParametros.getValor());
				}else if(BC >= 676 && BC <= 700){
					CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.PESO_SCORING_BC_167);
					puntosScore = new Long(catParametros.getValor());
				}else if(BC >= 701 && BC <= 725){
					CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.PESO_SCORING_BC_202);
					puntosScore = new Long(catParametros.getValor());
				}else if(BC >= 726 && BC <= 850){
					CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.PESO_SCORING_BC_207);
					puntosScore = new Long(catParametros.getValor());
				}else{
					CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.PESO_SCORING_BC_66);
					puntosScore = new Long(catParametros.getValor());
				}
			
			}else if("20240109".equals(forma.getDeterminaTipoCiScore())) {
			
				
				CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", 
						AutorizacionesConstantes.SWITCH_PROPIETARIO_SOFIPO);
				if("ACTIVO".equals(catParametros.getValor())) {
					
					if(BC < 0){
						puntosScore = 53L;
					}else if(BC >= 0 && BC <=625){
						puntosScore = 53L;
					}else if(BC >= 626 && BC <= 650){
						puntosScore = 75L;
					}else if(BC >= 651 && BC <= 675){
						puntosScore = 110L;
					}else if(BC >= 676 && BC <= 700){
						puntosScore = 138L;
					}else if(BC >= 701 && BC <= 725){
						puntosScore = 156L;
					}else if(BC >= 726 && BC <= 850){
						puntosScore = 210L;
					}else{
						puntosScore = 53L;
					}
				}else {
					if(BC < 0){
						puntosScore = 70L;
					}else if(BC >= 0 && BC <=650){
						puntosScore = 75L;
					}else if(BC >= 651 && BC <= 675){
						puntosScore = 85L;
					}else if(BC >= 676 && BC <= 700){
						puntosScore = 93L;
					}else if(BC >= 701 && BC <= 725){
						puntosScore = 100L;
					}else if(BC >= 726 && BC <= 750){
						puntosScore = 120L;
					}else if(BC >= 751 && BC <= 800){
						puntosScore = 189L;
					}else{
						puntosScore = 70L;
					}
				}
				

			
			}else{
			
				if(BC < 0){
					puntosScore = 70L;
				}else if(BC >= 0 && BC <=650){
					puntosScore = 75L;
				}else if(BC >= 651 && BC <= 675){
					puntosScore = 85L;
				}else if(BC >= 676 && BC <= 700){
					puntosScore = 93L;
				}else if(BC >= 701 && BC <= 725){
					puntosScore = 100L;
				}else if(BC >= 726 && BC <= 750){
					puntosScore = 120L;
				}else if(BC >= 751 && BC <= 800){
					puntosScore = 189L;
				}else{
					puntosScore = 70L;
				}
			
			}
			
		}
		
		

		
		forma.setBc_score(BC);
		forma.setBc_score_puntos(puntosScore);

		if("".equals(forma.getEngancheVariable())){	
				FmatFtScoringTripartito fmatFtScoringTripartitoInicial = (FmatFtScoringTripartito) findUniqueByProperties(FmatFtScoringTripartito.class, "prospectoOperaciones.idProsOper = ?  ", idProsOper);
				if(fmatFtScoringTripartitoInicial!= null){
					fmatFtScoringTripartitoInicial.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
					
					if("20240109".equals(forma.getDeterminaTipoCiScore())) {
						fmatFtScoringTripartitoInicial.setFecha(new Date());
					}
					
					fmatFtScoringTripartitoInicial.setBc_score(BC);
					fmatFtScoringTripartitoInicial.setBc_score_puntos(puntosScore);
					
					fmatFtScoringTripartitoInicial.setImporteFinanciado(null);
					fmatFtScoringTripartitoInicial.setImporteFinanciadoPuntos(null);
					fmatFtScoringTripartitoInicial.setEdad(null);
					fmatFtScoringTripartitoInicial.setEdadPuntos(null);
					fmatFtScoringTripartitoInicial.setClienteRepetitivo(null);
					fmatFtScoringTripartitoInicial.setClienteRepetitivoPuntos(null);
					
					guardar(fmatFtScoringTripartitoInicial);
				}
		}
		
		
		System.out.println("obtenerBCScoreTitular BC: "+BC+"puntosScore "+puntosScore);
		return puntosScore;
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.autorizaciones.detalleSolicitud.scoring.NvoScoringService#obtenerEstadoScoreTitular(java.lang.Long)
	 */
	public Long obtenerEstadoScoreTitular (Long idProsOper, ScoringForm forma) throws FinanMadridException{
		
		Long puntosScore = SiafaConstantes.CERO_LONG;
		Domicilios domicilios = null;
		List<Prospecto> prospectoLista = (List<Prospecto>) findByProperties(Prospecto.class, "id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio = 1 " +
				"  and statusActivo = 'S' and id.prospectoOperaciones.idProsOper =  ?",idProsOper);
		if(!prospectoLista.isEmpty()){
			for (Prospecto element : prospectoLista) {
				domicilios = (Domicilios) findUniqueByProperties(Domicilios.class, " idDomicilio = ? ",element.getId().getIdAccesorio());
			}
		}
		Long estadoPeso = SiafaConstantes.CERO_LONG;
		
		if("20230101".equals(forma.getDeterminaTipoCiScore())) {
		
			if(new Long(1L).equals(domicilios.getCatEstados().getCveEstado())) {
				estadoPeso = 195L;
			}else if(new Long(2L).equals(domicilios.getCatEstados().getCveEstado())) {
				estadoPeso = 195L;
			}else if(new Long(3L).equals(domicilios.getCatEstados().getCveEstado())) {
				estadoPeso = 195L;
			}else if(new Long(4L).equals(domicilios.getCatEstados().getCveEstado())) {
				estadoPeso = 57L;
			}else if(new Long(5L).equals(domicilios.getCatEstados().getCveEstado())) {
				estadoPeso = 195L;
			}else if(new Long(6L).equals(domicilios.getCatEstados().getCveEstado())) {
				estadoPeso = 195L;
			}else if(new Long(7L).equals(domicilios.getCatEstados().getCveEstado())) {
				estadoPeso = 195L;
			}else if(new Long(8L).equals(domicilios.getCatEstados().getCveEstado())) {
				estadoPeso = 57L;
			}else if(new Long(9L).equals(domicilios.getCatEstados().getCveEstado())) {
				estadoPeso = 121L;
			}else if(new Long(10L).equals(domicilios.getCatEstados().getCveEstado())) {
				estadoPeso = 195L;
			}else if(new Long(11L).equals(domicilios.getCatEstados().getCveEstado())) {
				estadoPeso = 57L;
			}else if(new Long(12L).equals(domicilios.getCatEstados().getCveEstado())) {
				estadoPeso = 195L;
			}else if(new Long(13L).equals(domicilios.getCatEstados().getCveEstado())) {
				estadoPeso = 57L;
			}else if(new Long(14L).equals(domicilios.getCatEstados().getCveEstado())) {
				estadoPeso = 121L;
			}else if(new Long(15L).equals(domicilios.getCatEstados().getCveEstado())) {
				estadoPeso = 106L;
			}else if(new Long(16L).equals(domicilios.getCatEstados().getCveEstado())) {
				estadoPeso = 195L;
			}else if(new Long(17L).equals(domicilios.getCatEstados().getCveEstado())) {
				estadoPeso = 195L;
			}else if(new Long(18L).equals(domicilios.getCatEstados().getCveEstado())) {
				estadoPeso = 195L;
			}else if(new Long(19L).equals(domicilios.getCatEstados().getCveEstado())) {
				estadoPeso = 57L;
			}else if(new Long(20L).equals(domicilios.getCatEstados().getCveEstado())) {
				estadoPeso = 195L;
			}else if(new Long(21L).equals(domicilios.getCatEstados().getCveEstado())) {
				estadoPeso = 109L;
			}else if(new Long(22L).equals(domicilios.getCatEstados().getCveEstado())) {
				estadoPeso = 195L;
			}else if(new Long(23L).equals(domicilios.getCatEstados().getCveEstado())) {
				estadoPeso = 57L;
			}else if(new Long(24L).equals(domicilios.getCatEstados().getCveEstado())) {
				estadoPeso = 195L;
			}else if(new Long(25L).equals(domicilios.getCatEstados().getCveEstado())) {
				estadoPeso = 195L;
			}else if(new Long(26L).equals(domicilios.getCatEstados().getCveEstado())) {
				estadoPeso = 195L;
			}else if(new Long(27L).equals(domicilios.getCatEstados().getCveEstado())) {
				estadoPeso = 57L;
			}else if(new Long(28L).equals(domicilios.getCatEstados().getCveEstado())) {
				estadoPeso = 195L;
			}else if(new Long(29L).equals(domicilios.getCatEstados().getCveEstado())) {
				estadoPeso = 195L;
			}else if(new Long(30L).equals(domicilios.getCatEstados().getCveEstado())) {
				estadoPeso = 195L;
			}else if(new Long(31L).equals(domicilios.getCatEstados().getCveEstado())) {
				estadoPeso = 195L;
			}else if(new Long(32L).equals(domicilios.getCatEstados().getCveEstado())) {
				estadoPeso = 195L;
			}else if(new Long(33L).equals(domicilios.getCatEstados().getCveEstado())) {
				estadoPeso = 222L;
			}
		
			puntosScore = estadoPeso;
			
		}else if("20240109".equals(forma.getDeterminaTipoCiScore())) {
		
			
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", 
					AutorizacionesConstantes.SWITCH_PROPIETARIO_SOFIPO);
			if("ACTIVO".equals(catParametros.getValor())) {
				
				if(new Long(1L).equals(domicilios.getCatEstados().getCveEstado())) {
					estadoPeso = 183L;
				}else if(new Long(2L).equals(domicilios.getCatEstados().getCveEstado())) {
					estadoPeso = 178L;
				}else if(new Long(3L).equals(domicilios.getCatEstados().getCveEstado())) {
					estadoPeso = 178L;
				}else if(new Long(4L).equals(domicilios.getCatEstados().getCveEstado())) {
					estadoPeso = 140L;
				}else if(new Long(5L).equals(domicilios.getCatEstados().getCveEstado())) {
					estadoPeso = 97L;
				}else if(new Long(6L).equals(domicilios.getCatEstados().getCveEstado())) {
					estadoPeso = 154L;
				}else if(new Long(7L).equals(domicilios.getCatEstados().getCveEstado())) {
					estadoPeso = 140L;
				}else if(new Long(8L).equals(domicilios.getCatEstados().getCveEstado())) {
					estadoPeso = 114L;
				}else if(new Long(9L).equals(domicilios.getCatEstados().getCveEstado())) {
					estadoPeso = 129L;
				}else if(new Long(10L).equals(domicilios.getCatEstados().getCveEstado())) {
					estadoPeso = 97L;
				}else if(new Long(11L).equals(domicilios.getCatEstados().getCveEstado())) {
					estadoPeso = 183L;
				}else if(new Long(12L).equals(domicilios.getCatEstados().getCveEstado())) {
					estadoPeso = 129L;
				}else if(new Long(13L).equals(domicilios.getCatEstados().getCveEstado())) {
					estadoPeso = 129L;
				}else if(new Long(14L).equals(domicilios.getCatEstados().getCveEstado())) {
					estadoPeso = 154L;
				}else if(new Long(15L).equals(domicilios.getCatEstados().getCveEstado())) {
					estadoPeso = 129L;
				}else if(new Long(16L).equals(domicilios.getCatEstados().getCveEstado())) {
					estadoPeso = 154L;
				}else if(new Long(17L).equals(domicilios.getCatEstados().getCveEstado())) {
					estadoPeso = 129L;
				}else if(new Long(18L).equals(domicilios.getCatEstados().getCveEstado())) {
					estadoPeso = 154L;
				}else if(new Long(19L).equals(domicilios.getCatEstados().getCveEstado())) {
					estadoPeso = 114L;
				}else if(new Long(20L).equals(domicilios.getCatEstados().getCveEstado())) {
					estadoPeso = 70L;
				}else if(new Long(21L).equals(domicilios.getCatEstados().getCveEstado())) {
					estadoPeso = 70L;
				}else if(new Long(22L).equals(domicilios.getCatEstados().getCveEstado())) {
					estadoPeso = 183L;
				}else if(new Long(23L).equals(domicilios.getCatEstados().getCveEstado())) {
					estadoPeso = 140L;
				}else if(new Long(24L).equals(domicilios.getCatEstados().getCveEstado())) {
					estadoPeso = 183L;
				}else if(new Long(25L).equals(domicilios.getCatEstados().getCveEstado())) {
					estadoPeso = 97L;
				}else if(new Long(26L).equals(domicilios.getCatEstados().getCveEstado())) {
					estadoPeso = 178L;
				}else if(new Long(27L).equals(domicilios.getCatEstados().getCveEstado())) {
					estadoPeso = 70L;
				}else if(new Long(28L).equals(domicilios.getCatEstados().getCveEstado())) {
					estadoPeso = 114L;
				}else if(new Long(29L).equals(domicilios.getCatEstados().getCveEstado())) {
					estadoPeso = 70L;
				}else if(new Long(30L).equals(domicilios.getCatEstados().getCveEstado())) {
					estadoPeso = 70L;
				}else if(new Long(31L).equals(domicilios.getCatEstados().getCveEstado())) {
					estadoPeso = 140L;
				}else if(new Long(32L).equals(domicilios.getCatEstados().getCveEstado())) {
					estadoPeso = 183L;
				}else if(new Long(33L).equals(domicilios.getCatEstados().getCveEstado())) {
					estadoPeso = 0L;
				}
				puntosScore = estadoPeso;
				
			}else {
				
				estadoPeso = domicilios.getCatEstados().getPesoScore();
				puntosScore = estadoPeso;
			} 
			

		
		}else{
			
			estadoPeso = domicilios.getCatEstados().getPesoScore();
			puntosScore = estadoPeso;	
		}
		
		
		forma.setEstado_domicilio(domicilios.getCatEstados().getDescripcion());
		forma.setEstado_domicilio_puntos(puntosScore);

		if("".equals(forma.getEngancheVariable())){	
//				forma.setEstado_domicilio(domicilios.getCatEstados().getDescripcion());
//				forma.setEstado_domicilio_puntos(puntosScore);
		
				FmatFtScoringTripartito fmatFtScoringTripartitoInicial = (FmatFtScoringTripartito) findUniqueByProperties(FmatFtScoringTripartito.class, "prospectoOperaciones.idProsOper = ?  ", idProsOper);
				if(fmatFtScoringTripartitoInicial!= null){
					fmatFtScoringTripartitoInicial.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
					
					if("20240109".equals(forma.getDeterminaTipoCiScore())) {
						fmatFtScoringTripartitoInicial.setFecha(new Date());
					}
					
					fmatFtScoringTripartitoInicial.setEstado_domicilio(domicilios.getCatEstados().getDescripcion());
					fmatFtScoringTripartitoInicial.setEstado_domicilio_puntos(puntosScore);
					
					fmatFtScoringTripartitoInicial.setImporteFinanciado(null);
					fmatFtScoringTripartitoInicial.setImporteFinanciadoPuntos(null);
					fmatFtScoringTripartitoInicial.setEdad(null);
					fmatFtScoringTripartitoInicial.setEdadPuntos(null);
					fmatFtScoringTripartitoInicial.setClienteRepetitivo(null);
					fmatFtScoringTripartitoInicial.setClienteRepetitivoPuntos(null);
					
					guardar(fmatFtScoringTripartitoInicial);
				}
		}
		
		System.out.println("obtenerEstadoScoreTitular estadoPeso: "+domicilios.getCatEstados().getDescripcion()+"puntosScore: "+puntosScore);
		return puntosScore;
	}
	
	
	public Long obtenerMontoFinanciarTitular (Long idProsOper, ScoringForm forma) throws FinanMadridException{
		
		Long puntosMontoFinanciar = SiafaConstantes.CERO_LONG;

		
		VwProsAccesoriosFinanciados vwProsAccesoriosFinanciados = (VwProsAccesoriosFinanciados) findUniqueByProperties(VwProsAccesoriosFinanciados.class, 
				"prospectoOperaciones.idProsOper = ? ",idProsOper);
		
		Double montoFinanciado = 0.0;
		montoFinanciado = vwProsAccesoriosFinanciados.getAccesorios() + vwProsAccesoriosFinanciados.getAsistenciaIntegral() + vwProsAccesoriosFinanciados.getAuto() +vwProsAccesoriosFinanciados.getCeroDeducible() +
		vwProsAccesoriosFinanciados.getComisionApertura() +vwProsAccesoriosFinanciados.getGarantiaEstetica() +vwProsAccesoriosFinanciados.getGarantiaExtendida() +vwProsAccesoriosFinanciados.getLlantaRin() +
		vwProsAccesoriosFinanciados.getLocalizador() +vwProsAccesoriosFinanciados.getOtrosGastos() +vwProsAccesoriosFinanciados.getPlusKey() +vwProsAccesoriosFinanciados.getSeguroAuto() +
		vwProsAccesoriosFinanciados.getSeguroVida()+vwProsAccesoriosFinanciados.getAsistenciaFuneraria()+ vwProsAccesoriosFinanciados.getCarCover();
		
		montoFinanciado = Parser.round2(montoFinanciado); 
		
		
		CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", 
				AutorizacionesConstantes.SWITCH_PROPIETARIO_SOFIPO);
		if("ACTIVO".equals(catParametros.getValor())) {
			
			if(montoFinanciado >= 0 && montoFinanciado <=150000 ) {
				puntosMontoFinanciar = 138L;
			}else if(montoFinanciado >= 150001 && montoFinanciado <=200000 ) {
				puntosMontoFinanciar = 132L;
			}else if(montoFinanciado >= 200001 && montoFinanciado <=250000 ) {
				puntosMontoFinanciar = 130L;
			}else if(montoFinanciado >= 250001 && montoFinanciado <=300000 ) {
				puntosMontoFinanciar = 109L;
			}else if(montoFinanciado >= 300001 && montoFinanciado <=350000 ) {
				puntosMontoFinanciar = 104L;
			}else if(montoFinanciado >= 350001){
				puntosMontoFinanciar = 90L;
			}
		}else {
			
			if(montoFinanciado >= 50000 && montoFinanciado <=150000 ) {
				puntosMontoFinanciar = 111L;
			}else if(montoFinanciado >= 150001 && montoFinanciado <=175000 ) {
				puntosMontoFinanciar = 89L;
			}else if(montoFinanciado >= 175001 && montoFinanciado <=200000 ) {
				puntosMontoFinanciar = 87L;
			}else if(montoFinanciado >= 200001 && montoFinanciado <=225000 ) {
				puntosMontoFinanciar = 85L;
			}else if(montoFinanciado >= 225001 && montoFinanciado <=250000 ) {
				puntosMontoFinanciar = 81L;
			}else if(montoFinanciado >= 250001 && montoFinanciado <=300000 ) {
				puntosMontoFinanciar = 80L;
			}else if(montoFinanciado >= 300001 && montoFinanciado <=425000 ) {
				puntosMontoFinanciar = 76L;
			}else if(montoFinanciado >= 425001){
				puntosMontoFinanciar = 73L;
			}
			
		}

		
		

		
		forma.setMontoFinanciar(montoFinanciado.toString());
		forma.setMontoFinanciarPuntos(puntosMontoFinanciar);

		if("".equals(forma.getEngancheVariable())){	
		
				FmatFtScoringTripartito fmatFtScoringTripartitoInicial = (FmatFtScoringTripartito) findUniqueByProperties(FmatFtScoringTripartito.class, "prospectoOperaciones.idProsOper = ?  ", idProsOper);
				if(fmatFtScoringTripartitoInicial!= null){
					fmatFtScoringTripartitoInicial.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
					
					if("20240109".equals(forma.getDeterminaTipoCiScore())) {
						fmatFtScoringTripartitoInicial.setFecha(new Date());
					}
					fmatFtScoringTripartitoInicial.setImporteFinanciado(montoFinanciado);
					fmatFtScoringTripartitoInicial.setImporteFinanciadoPuntos(puntosMontoFinanciar);
					guardar(fmatFtScoringTripartitoInicial);
				}
		}
		
		System.out.println("obtenerMontoFinanciarTitular montoFinanciar: "+montoFinanciado+"puntosMontoFinanciar: "+puntosMontoFinanciar);
		return puntosMontoFinanciar;
	}
	
	public Long obtenerEdadTitular (Long idProsOper, ScoringForm forma) throws FinanMadridException{
		
		VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) findUniqueByProperties(VwClientesProspecto.class,"prospectoOperaciones.idProsOper = ? ",idProsOper);
		Fisicas fisicas = (Fisicas) findUniqueByProperties(Fisicas.class, " idPersona = ? ",vwClientesProspecto.getIdPersona());
		
		Long edad = Parser.getMeses(fisicas.getFechaNacimiento());
		Long edadAnios = Parser.getAge(fisicas.getFechaNacimiento());
		Long puntosEdad = SiafaConstantes.CERO_LONG;
		
		if(edad >= 216L && edad <= 300L){
			puntosEdad =69L;
		}else if(edad >= 301L && edad <= 360L){
			puntosEdad =79L;
		}else if(edad >= 361L && edad <= 420L){
			puntosEdad =74L;
		}else if(edad >= 421L && edad <= 480L){
			puntosEdad =77L;
		}else if(edad >= 481L && edad <= 540L){
			puntosEdad =85L;
		}else if(edad >= 541L && edad <= 600L){
			puntosEdad =91L;
		}else if(edad >= 601L && edad <= 720L){
			puntosEdad =92L;
		}else if(edad >= 721L) {
			puntosEdad =100L;
		}else {
			puntosEdad =64L;
		}
		
		forma.setEdad(edad.toString());
		forma.setEdadPuntos(puntosEdad);
		
		if("".equals(forma.getEngancheVariable())){	
		
				FmatFtScoringTripartito fmatFtScoringTripartitoInicial = (FmatFtScoringTripartito) findUniqueByProperties(FmatFtScoringTripartito.class, "prospectoOperaciones.idProsOper = ?  ", idProsOper);
				if(fmatFtScoringTripartitoInicial!= null){
					fmatFtScoringTripartitoInicial.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));

					if("20240109".equals(forma.getDeterminaTipoCiScore())) {
						fmatFtScoringTripartitoInicial.setFecha(new Date());
					}
					
					fmatFtScoringTripartitoInicial.setEdad(edadAnios);
					fmatFtScoringTripartitoInicial.setEdadPuntos(puntosEdad);
					guardar(fmatFtScoringTripartitoInicial);
				}
		}
		
		System.out.println("obtenerEdadTitular edad: "+edad+"puntosEdad: "+puntosEdad);
		return puntosEdad;
	}
	
	
	public Long obtenerRepetitivosTitular (Long idProsOper, ScoringForm forma) throws FinanMadridException{
		
		VwClientesProspecto vwclientesProspecto = (VwClientesProspecto) findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ? ",idProsOper);
		
		Long conteoLiquidado =SiafaConstantes.CERO_LONG;
		Long conteoTresMeses = SiafaConstantes.CERO_LONG;
		Long conteaSolicitudes = SiafaConstantes.CERO_LONG;
		Long conteoAmortizaDoceMeses = SiafaConstantes.CERO_LONG;
		
		String liquidado ="";
		String liquidarAntesTresMeses = "";
		String amortizaAlMenosDoceMeses = "";
		
		
		CatParametros catParametrosEstatus = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CI_SCORE_ESTATUS_REPETITIVOS);
		
		ConsultarRepetitivoEnTripartitoSqlFilter  filter =new ConsultarRepetitivoEnTripartitoSqlFilter(vwclientesProspecto.getIdPersona(),catParametrosEstatus.getValor());
		List <SqlConsultaRepetitivos> lista = (List <SqlConsultaRepetitivos>) filterService.findBySqlFilter(filter);
		if(!lista.isEmpty()) {
			for (SqlConsultaRepetitivos element : lista) {
				
				conteoLiquidado = (element.getConteoLiquida()==null?0L:element.getConteoLiquida());
				conteoTresMeses = (element.getConteoTresMeses()==null?0L:element.getConteoTresMeses());
				conteaSolicitudes = (element.getContarSolicitudes()==null?0L:element.getContarSolicitudes());
				conteoAmortizaDoceMeses = (element.getConteoAmortizaMasDeDoce()==null?0L:element.getConteoAmortizaMasDeDoce());
				
				liquidado = (element.getConteoLiquidaResult()==null?"NO":element.getConteoLiquidaResult());
				liquidarAntesTresMeses = (element.getConteoTresMesesResult()==null?"NO":element.getConteoTresMesesResult());
				amortizaAlMenosDoceMeses = (element.getDoceMesesResult()==null?"NO":element.getDoceMesesResult());
				
			}
		}
		
		Long puntosRepetitivo = 81L;
		String repetitivo = "NO";
		Boolean carteraNegativaMayor30 = false;
		
		CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.SWITCH_RULE_CI_SCORE_MAYOR_30_DIAS_IMPAGOS);

		if("ACTIVO".equals(catParametros.getValor())){
			VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ? and tp = 1 ", idProsOper);
			if(vwClientesProspecto.getIdPersona() != null) {
				List<VwClientesProspecto> VwClientesProspectoList = (List<VwClientesProspecto>) findByProperties(VwClientesProspecto.class, "idPersona =  ?   ", vwClientesProspecto.getIdPersona());
				if(!VwClientesProspectoList.isEmpty()) {
					for (VwClientesProspecto element : VwClientesProspectoList) {
						List<DetalleCartera> detalleCarteraList = (List<DetalleCartera>) findByProperties(DetalleCartera.class, "id.operaciones.prospectoOperaciones.idProsOper =  ?  and cartera.idCartera in(7) ", element.getIdProsOper());
						if(!detalleCarteraList.isEmpty()) {
							carteraNegativaMayor30 = true;
						}
					}
				}
			}
					
			
			if(carteraNegativaMayor30) {
				puntosRepetitivo =81L;
				repetitivo = "NO";
			}else {
				if("SI".equals(liquidado)) {
					puntosRepetitivo =97L;
					repetitivo = "SI";
				}else if("SI".equals(liquidarAntesTresMeses)) {
					puntosRepetitivo =97L;
					repetitivo = "SI";
				}else if("SI".equals(amortizaAlMenosDoceMeses)) {
					puntosRepetitivo =97L;
					repetitivo = "SI";
				}else {
					puntosRepetitivo =81L;
					repetitivo = "NO";
				}		
			}
		
		}else {
			
			if("SI".equals(liquidado)) {
				puntosRepetitivo =97L;
				repetitivo = "SI";
			}else if("SI".equals(liquidarAntesTresMeses)) {
				puntosRepetitivo =97L;
				repetitivo = "SI";
			}else if("SI".equals(amortizaAlMenosDoceMeses)) {
				puntosRepetitivo =97L;
				repetitivo = "SI";
			}else {
				puntosRepetitivo =81L;
				repetitivo = "NO";
			}	
		}	

		
		
		
		

		

		
		forma.setClienteRepetitivo(repetitivo);
		forma.setClienteRepetitivoPuntos(puntosRepetitivo);

		
		
		if("".equals(forma.getEngancheVariable())){	
		
				FmatFtScoringTripartito fmatFtScoringTripartitoInicial = (FmatFtScoringTripartito) findUniqueByProperties(FmatFtScoringTripartito.class, "prospectoOperaciones.idProsOper = ?  ", idProsOper);
				if(fmatFtScoringTripartitoInicial!= null){
					fmatFtScoringTripartitoInicial.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
					
					if("20240109".equals(forma.getDeterminaTipoCiScore())) {
						fmatFtScoringTripartitoInicial.setFecha(new Date());
					}
					
					fmatFtScoringTripartitoInicial.setClienteRepetitivo(repetitivo);
					fmatFtScoringTripartitoInicial.setClienteRepetitivoPuntos(puntosRepetitivo);
					guardar(fmatFtScoringTripartitoInicial);
				}
		}
		
		System.out.println("obtenerRepetitivosTitular conteoLiquidado: "+conteoLiquidado+" conteoTresMeses: "+conteoTresMeses+" conteaSolicitudes: "+conteaSolicitudes+" conteoAmortizaDoceMeses:"+conteoAmortizaDoceMeses
				+"\nliquidadoResultado "+liquidado+"liquidarAntesTresMeses:"+liquidarAntesTresMeses+"amortizaAlMenosDoceMeses: "+amortizaAlMenosDoceMeses );
		return puntosRepetitivo;
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.autorizaciones.detalleSolicitud.scoring.NvoScoringService#obtenerEvaluacionFinalScoreTitular(java.lang.Long)
	 */
	public Long obtenerEvaluacionFinalScoreTitular (Long idProsOper, String engancheVariable, ScoringForm forma) throws FinanMadridException{
		Long puntosScore = SiafaConstantes.CERO_LONG;
				
		if("20230101".equals(forma.getDeterminaTipoCiScore())) {		
				
			puntosScore =obtenerTipoEmpleoScoreTitular(idProsOper,forma)+
			obtenerArraigoLaboralScoreTitular(idProsOper,forma)+
			obtenerEngancheScoreTitular(idProsOper,engancheVariable,forma)+
			obtenerCapacidadPagoScoreTitular(idProsOper,forma)+
			obtenerBCScoreTitular(idProsOper,forma)+
			obtenerEstadoScoreTitular(idProsOper,forma);	
				
		}else if("20240109".equals(forma.getDeterminaTipoCiScore())) {
			
			CatParametros catParametrosSofipo = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", 
					AutorizacionesConstantes.SWITCH_PROPIETARIO_SOFIPO);
			if("ACTIVO".equals(catParametrosSofipo.getValor())) {
				
				puntosScore =
						obtenerArraigoLaboralScoreTitular(idProsOper,forma)+
						obtenerEngancheScoreTitular(idProsOper,engancheVariable,forma)+
						obtenerBCScoreTitular(idProsOper,forma)+
						obtenerEstadoScoreTitular(idProsOper,forma)+
						obtenerMontoFinanciarTitular(idProsOper, forma)+
						obtenerObligadoSolidario(idProsOper, forma);
				
			}else {
				puntosScore =obtenerArraigoLaboralScoreTitular(idProsOper,forma)+
						obtenerEngancheScoreTitular(idProsOper,engancheVariable,forma)+
						obtenerCapacidadPagoScoreTitular(idProsOper,forma)+
						obtenerBCScoreTitular(idProsOper,forma)+
						obtenerEstadoScoreTitular(idProsOper,forma)+
						obtenerMontoFinanciarTitular(idProsOper, forma)+
						obtenerEdadTitular(idProsOper, forma)+
						obtenerRepetitivosTitular(idProsOper, forma);
				
			}
		
		}else{
		
			puntosScore =obtenerArraigoLaboralScoreTitular(idProsOper,forma)+
			obtenerEngancheScoreTitular(idProsOper,engancheVariable,forma)+
			obtenerCapacidadPagoScoreTitular(idProsOper,forma)+
			obtenerBCScoreTitular(idProsOper,forma)+
			obtenerEstadoScoreTitular(idProsOper,forma)+
			obtenerMontoFinanciarTitular(idProsOper, forma)+
			obtenerEdadTitular(idProsOper, forma)+
			obtenerRepetitivosTitular(idProsOper, forma);
		
		}
//		String dictamen = "";
//		
//		if(puntosScore <= 630L){
//			dictamen = "Rechazado";
//		}else if(puntosScore >= 631L && puntosScore <= 675L){
//			dictamen = "Aprobado_con_Excepcion";
//		}else if(puntosScore >= 676L){
//			dictamen = "Aprobado";
//		}
		return puntosScore;
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.autorizaciones.detalleSolicitud.scoring.NvoScoringService#obtenerVariablesCreditoTitular(java.lang.Long)
	 */
	public String obtenerVariablesCreditoTitular (Long idProsOper, String rol, Long idPersona, ScoringForm forma) throws FinanMadridException{
		
		NvoScoringOperacion nvoScoringOperacion = (NvoScoringOperacion) findUniqueByProperties(NvoScoringOperacion.class, 
				"  prospectoOperaciones.idProsOper = ? ",idProsOper);
		FmatfTScoringIndividual fmatfTScoringIndividual = (FmatfTScoringIndividual) findUniqueByProperties(FmatfTScoringIndividual.class, 
				"solicitante.idPersona = "+idPersona+" and scoringOperacion.idScoring = ? and rol.idRol = "+rol+" ",nvoScoringOperacion.getIdScoring());
		
		Double capacidadPago = fmatfTScoringIndividual.getCapacidadPago();
		String ScoringParcialCapacidad = "";
		
		if(capacidadPago >= 2.5){
			ScoringParcialCapacidad ="Credito_Viable";
		}else if(capacidadPago >= 1 && capacidadPago <= 2.49){
			ScoringParcialCapacidad ="Sujeto_a_Revision";
		}else if(capacidadPago < 1){
			ScoringParcialCapacidad ="Rechazo";
		}
		System.out.println("ScoringParcialCapacidad: "+ScoringParcialCapacidad+" capacidadPago: "+capacidadPago);
		
		Domicilios domicilios = null;
		List<Prospecto> prospectoLista = (List<Prospecto>) findByProperties(Prospecto.class, "id.catRoles.idRol = "+rol+" and id.catAccesorios.tipoAccesorio = 1 " +
				"  and statusActivo = 'S' and id.prospectoOperaciones.idProsOper =  ?",idProsOper);
		if(!prospectoLista.isEmpty()){
			for (Prospecto element : prospectoLista) {
				domicilios = (Domicilios) findUniqueByProperties(Domicilios.class, " idDomicilio = ? ",element.getId().getIdAccesorio());
			}
		}

		Long anios = domicilios.getAniosResidencia() * 12L;
		Long meses = domicilios.getMesesResidencia();
		Long totalmeses = (anios==null?SiafaConstantes.CERO_LONG:anios) + (meses==null?SiafaConstantes.CERO_LONG:meses) ;
		String ScoringParcialArraigoVivienda = "";

		if(totalmeses >= 12L){
			ScoringParcialArraigoVivienda ="Credito_Viable";
		}else if(totalmeses >= 6L && totalmeses <= 11L){
			ScoringParcialArraigoVivienda ="Sujeto_a_Revision";
		}else if(totalmeses < 6L){
			ScoringParcialArraigoVivienda ="Rechazo";
		}
		System.out.println("ScoringParcialArraigoVivienda: "+ScoringParcialArraigoVivienda+" totalmeses: "+totalmeses);
		
		Empleos empleos = null;
		List<Prospecto> prospectoListaB = (List<Prospecto>) findByProperties(Prospecto.class, "id.catRoles.idRol = "+rol+" and id.catAccesorios.tipoAccesorio = 3" +
				"  and statusActivo = 'S' and id.prospectoOperaciones.idProsOper =  ?",idProsOper);
		if(!prospectoListaB.isEmpty()){
			for (Prospecto element : prospectoListaB) {
				empleos = (Empleos) findUniqueByProperties(Empleos.class, " idEmpleo = ? ",element.getId().getIdAccesorio());
			}
		}
		Long aniosB = empleos.getAniosLaborados()* 12L;
		Long mesesB = empleos.getMesesLaborados();
		Long totalmesesB = aniosB + mesesB ;
		String ScoringParcialArraigoEmpleo = "";
		
		if(totalmesesB >= 12L){
			ScoringParcialArraigoEmpleo ="Credito_Viable";
		}else if(totalmesesB >= 6L && totalmesesB <= 11L){
			ScoringParcialArraigoEmpleo ="Sujeto_a_Revision";
		}else if(totalmesesB < 6L){
			ScoringParcialArraigoEmpleo ="Rechazo";
		}
		
		System.out.println("ScoringParcialArraigoEmpleo: "+ScoringParcialArraigoEmpleo+" totalmesesB: "+totalmesesB);
		
		
		Fisicas fisicas = (Fisicas) findUniqueByProperties(Fisicas.class, " idPersona = ? ",idPersona);
		
		Long edad = Parser.getAge(fisicas.getFechaNacimiento());
		String ScoringParcialEdad = "";
		if(edad >= 23L && edad < 70L){
			ScoringParcialEdad ="Credito_Viable";
		}else if(edad >= 18L && edad < 23L){
			ScoringParcialEdad ="Sujeto_a_Revision";
		}else if(edad >= 70L){
			ScoringParcialEdad ="Rechazo";
		}
	
		System.out.println("ScoringParcialEdad: "+ScoringParcialEdad+"  edad: "+edad);
		
		
		String ScoringParcialMop = "Credito_Viable";
		String mopet = "01";
		ConsultaValorBuroSqlFilter  filter = new ConsultaValorBuroSqlFilter(idProsOper,"FULL",rol);
		List <SqlConsultaValor> lista = (List <SqlConsultaValor>) filterService.findBySqlFilter(filter);
		if(!lista.isEmpty()){
			for (SqlConsultaValor element : lista) {
				if(element.getMopActual().equals("03") || element.getMopActual().equals("04")  ||element.getMopActual().equals("05") || element.getMopActual().equals("06")  || element.getMopActual().equals("07") || element.getMopActual().equals("96") || element.getMopActual().equals("97") || element.getMopActual().equals("99")){
					ScoringParcialMop = "Rechazo";
					mopet = element.getMopActual();
					break;
				}else{
					
					if("UR".equals(element.getMopActual())){
						element.setMopActual("01");
					}else if("00".equals(element.getMopActual())){
						element.setMopActual("01");
					}
					
					ScoringParcialMop = "Credito_Viable";
					mopet = element.getMopActual();
				}
			}	
		}else{
				ConsultaValorBuroSqlFilter  filterEmpty = new ConsultaValorBuroSqlFilter(idProsOper,"EMPTY",rol);
				List <SqlConsultaValor> listaEmpty = (List <SqlConsultaValor>) filterService.findBySqlFilter(filterEmpty);
				if(!listaEmpty.isEmpty()){
					for (SqlConsultaValor element : listaEmpty) {
						if(element.getMopActual().equals("03") || element.getMopActual().equals("04")  ||element.getMopActual().equals("05") || element.getMopActual().equals("06")  || element.getMopActual().equals("07")  || element.getMopActual().equals("96")|| element.getMopActual().equals("97") || element.getMopActual().equals("99")  ){
							ScoringParcialMop = "Rechazo";
							mopet = element.getMopActual();
							break;
						}else{
							if("UR".equals(element.getMopActual())){
								element.setMopActual("01");
							}else if("00".equals(element.getMopActual())){
								element.setMopActual("01");
							}

							ScoringParcialMop = "Credito_Viable";
							mopet = element.getMopActual();
						}
					}	
				}
	   }
		
		if("1".equals(rol)){
			forma.setCredito_arraigo_empleo(empleos.getAniosLaborados()+" Años "+(empleos.getMesesLaborados()==null?"0":empleos.getMesesLaborados())+" Meses");
			forma.setCredito_arraigo_empleo_puntos(ScoringParcialArraigoEmpleo);
			forma.setCredito_arraigo_vivienda(domicilios.getAniosResidencia()+""+" Años "+(domicilios.getMesesResidencia()==null?"0":domicilios.getMesesResidencia())+" Meses ");
			forma.setCredito_arraigo_vivienda_puntos(ScoringParcialArraigoVivienda);
			forma.setCredito_capacidad_pago(capacidadPago);
			forma.setCredito_capacidad_pago_puntos(ScoringParcialCapacidad);
			forma.setCredito_comportamiento_bc(mopet);
			forma.setCredito_comportamiento_bc_puntos(ScoringParcialMop);
			forma.setCredito_edad(fisicas.getFechaNacimiento()==null?"":(Parser.calcularEdad(fisicas.getFechaNacimiento()))+" Anios");
		}
		forma.setCredito_edad_puntos(ScoringParcialEdad);
		if("2".equals(rol)){
			forma.setAval_credito_arraigo_empleo(empleos.getAniosLaborados()+" Años "+(empleos.getMesesLaborados()==null?"0":empleos.getMesesLaborados())+" Meses");
			forma.setAval_credito_arraigo_empleo_puntos(ScoringParcialArraigoEmpleo);
			forma.setAval_credito_arraigo_vivienda(domicilios.getAniosResidencia()+""+" Años "+(domicilios.getMesesResidencia()==null?"0":domicilios.getMesesResidencia())+" Meses ");
			forma.setAval_credito_arraigo_vivienda_puntos(ScoringParcialArraigoVivienda);
			forma.setAval_credito_capacidad_pago(capacidadPago);
			forma.setAval_credito_capacidad_pago_puntos(ScoringParcialCapacidad);
			forma.setAval_credito_comportamiento_bc(mopet);
			forma.setAval_credito_comportamiento_bc_puntos(ScoringParcialMop);
			forma.setAval_credito_edad(fisicas.getFechaNacimiento()==null?"":(Parser.calcularEdad(fisicas.getFechaNacimiento()))+" Anios");
			forma.setAval_credito_edad_puntos(ScoringParcialEdad);
		}
		
		if("".equals(forma.getEngancheVariable())){	
					if("1".equals(rol)){
//						forma.setCredito_arraigo_empleo(empleos.getAniosLaborados()+" Años "+empleos.getMesesLaborados()+" Meses");
//						forma.setCredito_arraigo_empleo_puntos(ScoringParcialArraigoEmpleo);
//						forma.setCredito_arraigo_vivienda(domicilios.getAniosResidencia()+""+" Años "+domicilios.getMesesResidencia()+" Meses ");
//						forma.setCredito_arraigo_vivienda_puntos(ScoringParcialArraigoVivienda);
//						forma.setCredito_capacidad_pago(capacidadPago);
//						forma.setCredito_capacidad_pago_puntos(ScoringParcialCapacidad);
//						forma.setCredito_comportamiento_bc(mopet);
//						forma.setCredito_comportamiento_bc_puntos(ScoringParcialMop);
//						forma.setCredito_edad(fisicas.getFechaNacimiento()==null?"":(Parser.calcularEdad(fisicas.getFechaNacimiento()))+" Anios");
//						forma.setCredito_edad_puntos(ScoringParcialEdad);
			
						FmatFtScoringTripartito fmatFtScoringTripartitoInicial = (FmatFtScoringTripartito) findUniqueByProperties(FmatFtScoringTripartito.class, "prospectoOperaciones.idProsOper = ?  ", idProsOper);
						if(fmatFtScoringTripartitoInicial!= null){
							fmatFtScoringTripartitoInicial.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
							
							if("20240109".equals(forma.getDeterminaTipoCiScore())) {
								fmatFtScoringTripartitoInicial.setFecha(new Date());
							}
							
							fmatFtScoringTripartitoInicial.setCredito_arraigo_empleo(totalmesesB);
							fmatFtScoringTripartitoInicial.setCredito_arraigo_empleo_puntos(ScoringParcialArraigoEmpleo);
							fmatFtScoringTripartitoInicial.setCredito_arraigo_vivienda(totalmeses);
							fmatFtScoringTripartitoInicial.setCredito_arraigo_vivienda_puntos(ScoringParcialArraigoVivienda);
							fmatFtScoringTripartitoInicial.setCredito_capacidad_pago(capacidadPago);
							fmatFtScoringTripartitoInicial.setCredito_capacidad_pago_puntos(ScoringParcialCapacidad);
							fmatFtScoringTripartitoInicial.setCredito_comportamiento_bc(mopet);
							fmatFtScoringTripartitoInicial.setCredito_comportamiento_bc_puntos(ScoringParcialMop);
							fmatFtScoringTripartitoInicial.setCredito_edad(edad);
							fmatFtScoringTripartitoInicial.setCredito_edad_puntos(ScoringParcialEdad);
							guardar(fmatFtScoringTripartitoInicial);
						}
						
					}else if("2".equals(rol)){
//						forma.setAval_credito_arraigo_empleo(empleos.getAniosLaborados()+" Años "+empleos.getMesesLaborados()+" Meses");
//						forma.setAval_credito_arraigo_empleo_puntos(ScoringParcialArraigoEmpleo);
//						forma.setAval_credito_arraigo_vivienda(domicilios.getAniosResidencia()+""+" Años "+domicilios.getMesesResidencia()+" Meses ");
//						forma.setAval_credito_arraigo_vivienda_puntos(ScoringParcialArraigoVivienda);
//						forma.setAval_credito_capacidad_pago(capacidadPago);
//						forma.setAval_credito_capacidad_pago_puntos(ScoringParcialCapacidad);
//						forma.setAval_credito_comportamiento_bc(mopet);
//						forma.setAval_credito_comportamiento_bc_puntos(ScoringParcialMop);
//						forma.setAval_credito_edad(fisicas.getFechaNacimiento()==null?"":(Parser.calcularEdad(fisicas.getFechaNacimiento()))+" Anios");
//						forma.setAval_credito_edad_puntos(ScoringParcialEdad);
			
						FmatFtScoringTripartito fmatFtScoringTripartitoInicial = (FmatFtScoringTripartito) findUniqueByProperties(FmatFtScoringTripartito.class, "prospectoOperaciones.idProsOper = ?  ", idProsOper);
						if(fmatFtScoringTripartitoInicial!= null){
							fmatFtScoringTripartitoInicial.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
							if("20240109".equals(forma.getDeterminaTipoCiScore())) {
								fmatFtScoringTripartitoInicial.setFecha(new Date());
							}
							
							fmatFtScoringTripartitoInicial.setAval_credito_arraigo_empleo(totalmesesB);
							fmatFtScoringTripartitoInicial.setAval_credito_arraigo_empleo_puntos(ScoringParcialArraigoEmpleo);
							fmatFtScoringTripartitoInicial.setAval_credito_arraigo_vivienda(totalmeses);
							fmatFtScoringTripartitoInicial.setAval_credito_arraigo_vivienda_puntos(ScoringParcialArraigoVivienda);
							fmatFtScoringTripartitoInicial.setAval_credito_capacidad_pago(capacidadPago);
							fmatFtScoringTripartitoInicial.setAval_credito_capacidad_pago_puntos(ScoringParcialCapacidad);
							fmatFtScoringTripartitoInicial.setAval_credito_comportamiento_bc(mopet);
							fmatFtScoringTripartitoInicial.setAval_credito_comportamiento_bc_puntos(ScoringParcialMop);
							fmatFtScoringTripartitoInicial.setAval_credito_edad(edad);
							fmatFtScoringTripartitoInicial.setAval_credito_edad_puntos(ScoringParcialEdad);
							guardar(fmatFtScoringTripartitoInicial);
						}
						
					}
		
		}

		
		
		
		System.out.println("ScoringParcialMop: "+ScoringParcialMop+ "ScoringParcialMop: "+ScoringParcialMop);
		
		String ScoringDictamen = "";
	

		if( ScoringParcialCapacidad.equals("Credito_Viable") &&
			ScoringParcialArraigoVivienda.equals("Credito_Viable") &&
			ScoringParcialArraigoEmpleo.equals("Credito_Viable") &&
			ScoringParcialEdad.equals("Credito_Viable") &&
			ScoringParcialMop.equals("Credito_Viable")){
			
				ScoringDictamen = "Credito_Viable";
	
		}else if(ScoringParcialCapacidad.equals("Rechazo") ||
				ScoringParcialArraigoVivienda.equals("Rechazo") ||
				ScoringParcialArraigoEmpleo.equals("Rechazo") ||
				ScoringParcialEdad.equals("Rechazo") ||
				ScoringParcialMop.equals("Rechazo")){
			
			ScoringDictamen = "Rechazo";
		
			
			
			
			
		}else if(ScoringParcialCapacidad.equals("Sujeto_a_Revision") &&
				ScoringParcialArraigoVivienda.equals("Credito_Viable") &&
				ScoringParcialArraigoEmpleo.equals("Credito_Viable") &&
				ScoringParcialEdad.equals("Credito_Viable") &&
				ScoringParcialMop.equals("Credito_Viable")){
			
			ScoringDictamen = "Sujeto_a_Revision";
			
		}else if(ScoringParcialCapacidad.equals("Credito_Viable") &&
				ScoringParcialArraigoVivienda.equals("Sujeto_a_Revision") &&
				ScoringParcialArraigoEmpleo.equals("Credito_Viable") &&
				ScoringParcialEdad.equals("Credito_Viable") &&
				ScoringParcialMop.equals("Credito_Viable")){
			
			ScoringDictamen = "Sujeto_a_Revision";
			
		}else if(ScoringParcialCapacidad.equals("Credito_Viable") &&
				ScoringParcialArraigoVivienda.equals("Credito_Viable") &&
				ScoringParcialArraigoEmpleo.equals("Sujeto_a_Revision") &&
				ScoringParcialEdad.equals("Credito_Viable") &&
				ScoringParcialMop.equals("Credito_Viable")){
			
			ScoringDictamen = "Sujeto_a_Revision";
			
		}else if(ScoringParcialCapacidad.equals("Credito_Viable") &&
				ScoringParcialArraigoVivienda.equals("Credito_Viable") &&
				ScoringParcialArraigoEmpleo.equals("Credito_Viable") &&
				ScoringParcialEdad.equals("Sujeto_a_Revision") &&
				ScoringParcialMop.equals("Credito_Viable")){
			
			ScoringDictamen = "Sujeto_a_Revision";
			
		}else if(ScoringParcialCapacidad.equals("Credito_Viable") &&
				ScoringParcialArraigoVivienda.equals("Credito_Viable") &&
				ScoringParcialArraigoEmpleo.equals("Credito_Viable") &&
				ScoringParcialEdad.equals("Credito_Viable") &&
				ScoringParcialMop.equals("Sujeto_a_Revision")){
			
			ScoringDictamen = "Sujeto_a_Revision";
			
		}else if(ScoringParcialCapacidad.equals("Sujeto_a_Revision") &&
				ScoringParcialArraigoVivienda.equals("Sujeto_a_Revision") &&
				ScoringParcialArraigoEmpleo.equals("Credito_Viable") &&
				ScoringParcialEdad.equals("Credito_Viable") &&
				ScoringParcialMop.equals("Credito_Viable")){
			
			ScoringDictamen = "Sujeto_a_Revision";
			
		}else if(ScoringParcialCapacidad.equals("Sujeto_a_Revision") &&
				ScoringParcialArraigoVivienda.equals("Sujeto_a_Revision") &&
				ScoringParcialArraigoEmpleo.equals("Sujeto_a_Revision") &&
				ScoringParcialEdad.equals("Credito_Viable") &&
				ScoringParcialMop.equals("Credito_Viable")){
			
			ScoringDictamen = "Sujeto_a_Revision";
			
		}else if(ScoringParcialCapacidad.equals("Sujeto_a_Revision") &&
				ScoringParcialArraigoVivienda.equals("Sujeto_a_Revision") &&
				ScoringParcialArraigoEmpleo.equals("Sujeto_a_Revision") &&
				ScoringParcialEdad.equals("Sujeto_a_Revision") &&
				ScoringParcialMop.equals("Credito_Viable")){
			
			ScoringDictamen = "Sujeto_a_Revision";
			
		}else if(ScoringParcialCapacidad.equals("Sujeto_a_Revision") &&
				ScoringParcialArraigoVivienda.equals("Sujeto_a_Revision") &&
				ScoringParcialArraigoEmpleo.equals("Sujeto_a_Revision") &&
				ScoringParcialEdad.equals("Sujeto_a_Revision") &&
				ScoringParcialMop.equals("Sujeto_a_Revision")){
			
			ScoringDictamen = "Sujeto_a_Revision";
			
		}else if(ScoringParcialCapacidad.equals("Credito_Viable") &&
				ScoringParcialArraigoVivienda.equals("Credito_Viable") &&
				ScoringParcialArraigoEmpleo.equals("Credito_Viable") &&
				ScoringParcialEdad.equals("Sujeto_a_Revision") &&
				ScoringParcialMop.equals("Sujeto_a_Revision")){
			
			ScoringDictamen = "Sujeto_a_Revision";
			
		}else if(ScoringParcialCapacidad.equals("Credito_Viable") &&
				ScoringParcialArraigoVivienda.equals("Credito_Viable") &&
				ScoringParcialArraigoEmpleo.equals("Sujeto_a_Revision") &&
				ScoringParcialEdad.equals("Sujeto_a_Revision") &&
				ScoringParcialMop.equals("Sujeto_a_Revision")){
			
			ScoringDictamen = "Sujeto_a_Revision";
			
		}else if(ScoringParcialCapacidad.equals("Sujeto_a_Revision") &&
				ScoringParcialArraigoVivienda.equals("Credito_Viable") &&
				ScoringParcialArraigoEmpleo.equals("Credito_Viable") &&
				ScoringParcialEdad.equals("Sujeto_a_Revision") &&
				ScoringParcialMop.equals("Credito_Viable")){
			
			ScoringDictamen = "Sujeto_a_Revision";
			
		}else if(ScoringParcialCapacidad.equals("Credito_Viable") &&
				ScoringParcialArraigoVivienda.equals("Sujeto_a_Revision") &&
				ScoringParcialArraigoEmpleo.equals("Credito_Viable") &&
				ScoringParcialEdad.equals("Credito_Viable") &&
				ScoringParcialMop.equals("Credito_Viable")){
			
			ScoringDictamen = "Sujeto_a_Revision";
			
		}else if(ScoringParcialCapacidad.equals("Credito_Viable") &&
				ScoringParcialArraigoVivienda.equals("Credito_Viable") &&
				ScoringParcialArraigoEmpleo.equals("Sujeto_a_Revision") &&
				ScoringParcialEdad.equals("Credito_Viable") &&
				ScoringParcialMop.equals("Credito_Viable")){
			
			ScoringDictamen = "Sujeto_a_Revision";
			
		}else if(ScoringParcialCapacidad.equals("Sujeto_a_Revision") &&
				ScoringParcialArraigoVivienda.equals("Credito_Viable") &&
				ScoringParcialArraigoEmpleo.equals("Credito_Viable") &&
				ScoringParcialEdad.equals("Sujeto_a_Revision") &&
				ScoringParcialMop.equals("Credito_Viable")){
			
			ScoringDictamen = "Sujeto_a_Revision";
			
		}
		
		System.out.println("ScoringDictamen: "+ScoringDictamen);
		
		return ScoringDictamen;
	}
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.autorizaciones.detalleSolicitud.scoring.NvoScoringService#obtenerVariablesDeRiesgoConsultasBcTitular(java.lang.Long)
	 */
	public String obtenerVariablesDeRiesgoConsultasBcTitular (Long idProsOper,String rol, Long idPersona, ScoringForm forma) throws FinanMadridException{
		String ScoringParcialMop = "";
		String fechaConsultada = "";
		String fechaConsultada2 = "";
		Long   conteoNumeroConsultas = SiafaConstantes.CERO_LONG;
		Date   fechaConsultadaFinalRango =null;
		Date   fechaConsulta90Inicioango = null;
		Date   fechaConsultadaPivote = null;
		
		Long idMasAltoBasadoEnFecha = SiafaConstantes.CERO_LONG;
		if("1".equals(rol)){
			
			DetalleConsultaBuroSqlFilter filter = new DetalleConsultaBuroSqlFilter(idProsOper,rol);
			List<SqlDetalleConsultaBuro> fechaMasRecienteLista  = (List<SqlDetalleConsultaBuro>) filterService.findBySqlFilter(filter);
			if(!fechaMasRecienteLista.isEmpty()){
				for (SqlDetalleConsultaBuro element : fechaMasRecienteLista) {
					if(element.getOtorgante().equals("FINANMADRID")){
						idMasAltoBasadoEnFecha = element.getIdDetalleBuro();
						break;
					}
				}
			}
			
			List<FmatftTDetalleConsultasBuro> prospectoListaB = (List<FmatftTDetalleConsultasBuro>) findByProperties(FmatftTDetalleConsultasBuro.class, "prospectoOperaciones.idProsOper =  ?",idProsOper);
			if(!prospectoListaB.isEmpty()){
				for (FmatftTDetalleConsultasBuro element : prospectoListaB) {
					if(element.getFechaConsulta() != null){
						if(element.getIdDetalleBuro().equals(idMasAltoBasadoEnFecha)){
					
							fechaConsultada = element.getFechaConsulta().replace("-", "/");
							fechaConsultadaFinalRango = Parser.mkDate(fechaConsultada);
							fechaConsulta90Inicioango = Parser.obtenerFechaRestandoOsumandoDias(Parser.mkDate(fechaConsultada), -90);
						
							for (FmatftTDetalleConsultasBuro element2 : prospectoListaB) {
								fechaConsultada2 = element2.getFechaConsulta().replace("-", "/");
								if(!element2.getIdDetalleBuro().equals(element.getIdDetalleBuro())){
									fechaConsultadaPivote = Parser.mkDate(fechaConsultada2);
									if( fechaConsultadaPivote.after(fechaConsulta90Inicioango) && fechaConsultadaPivote.before(fechaConsultadaFinalRango)){
										System.out.println("RANGOS: "+"fechaConsulta90Inicioango: "+Parser.shDate(fechaConsulta90Inicioango)+" fechaConsultadaFinalRango: "+Parser.shDate(fechaConsultadaFinalRango)+" fechaConsultadaPivote: "+Parser.shDate(fechaConsultadaPivote));	
										conteoNumeroConsultas++;
									}
								}
							}
						
						
						}
					}
					
				}
			}
		}else if("2".equals(rol)){

			DetalleConsultaBuroSqlFilter filter = new DetalleConsultaBuroSqlFilter(idProsOper,rol);
			List<SqlDetalleConsultaBuro> fechaMasRecienteLista  = (List<SqlDetalleConsultaBuro>) filterService.findBySqlFilter(filter);
			if(!fechaMasRecienteLista.isEmpty()){
				for (SqlDetalleConsultaBuro element : fechaMasRecienteLista) {
					if(element.getOtorgante().equals("FINANMADRID")){
						idMasAltoBasadoEnFecha = element.getIdDetalleBuro();
						break;
					}
				}
			}
			
			List<FmatftTDetalleConsultasBuroAval> prospectoListaB = (List<FmatftTDetalleConsultasBuroAval>) 
			findByProperties(FmatftTDetalleConsultasBuroAval.class, "prospectoOperaciones.idProsOper =  ?",idProsOper);
			if(!prospectoListaB.isEmpty()){
				for (FmatftTDetalleConsultasBuroAval element : prospectoListaB) {
					if(element.getFechaConsulta() != null){
						if(element.getIdDetalleBuro().equals(idMasAltoBasadoEnFecha)){
					
							fechaConsultada = element.getFechaConsulta().replace("-", "/");
							fechaConsultadaFinalRango = Parser.mkDate(fechaConsultada);
							fechaConsulta90Inicioango = Parser.obtenerFechaRestandoOsumandoDias(Parser.mkDate(fechaConsultada), -90);
						
							for (FmatftTDetalleConsultasBuroAval element2 : prospectoListaB) {
								fechaConsultada2 = element2.getFechaConsulta().replace("-", "/");
								if(!element2.getIdDetalleBuro().equals(element.getIdDetalleBuro())){
									fechaConsultadaPivote = Parser.mkDate(fechaConsultada2);
									if( fechaConsultadaPivote.after(fechaConsulta90Inicioango) && fechaConsultadaPivote.before(fechaConsultadaFinalRango)){
										System.out.println("RANGOS: "+"fechaConsulta90Inicioango: "+Parser.shDate(fechaConsulta90Inicioango)+" fechaConsultadaFinalRango: "+Parser.shDate(fechaConsultadaFinalRango)+" fechaConsultadaPivote: "+Parser.shDate(fechaConsultadaPivote));	
										conteoNumeroConsultas++;
									}
								}
							}
						
						
						}
					}
					
				}
			}
			
		
		}
		
		
		
		if(conteoNumeroConsultas >= 0L && conteoNumeroConsultas <=6L){
			ScoringParcialMop = "Perfil_Bueno";
		}else if (conteoNumeroConsultas >= 7L && conteoNumeroConsultas <=10L){
			ScoringParcialMop = "Perfil_Medio";
		}else if (conteoNumeroConsultas >=11L){
			ScoringParcialMop = "Perfil_Riesgoso";
		}
		if("1".equals(rol)){
			forma.setRiesgo_consulta_3_ultimos_meses(conteoNumeroConsultas);
			forma.setRiesgo_consulta_3_ultimos_meses_puntos(ScoringParcialMop);
		}
		if("2".equals(rol)){
			forma.setAval_riesgo_consulta_3_ultimos_meses(conteoNumeroConsultas);
			forma.setAval_riesgo_consulta_3_ultimos_meses_puntos(ScoringParcialMop);
		}

		if("".equals(forma.getEngancheVariable())){
			if("1".equals(rol)){
//				forma.setRiesgo_consulta_3_ultimos_meses(conteoNumeroConsultas);
//				forma.setRiesgo_consulta_3_ultimos_meses_puntos(ScoringParcialMop);
	
				
				FmatFtScoringTripartito fmatFtScoringTripartitoInicial = (FmatFtScoringTripartito) findUniqueByProperties(FmatFtScoringTripartito.class, "prospectoOperaciones.idProsOper = ?  ", idProsOper);
				if(fmatFtScoringTripartitoInicial!= null){
					fmatFtScoringTripartitoInicial.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
					
					if("20240109".equals(forma.getDeterminaTipoCiScore())) {
						fmatFtScoringTripartitoInicial.setFecha(new Date());
					}
					
					fmatFtScoringTripartitoInicial.setRiesgo_consulta_3_ultimos_meses(conteoNumeroConsultas);
					fmatFtScoringTripartitoInicial.setRiesgo_consulta_3_ultimos_meses_puntos(ScoringParcialMop);
					guardar(fmatFtScoringTripartitoInicial);
				}
			}else if("2".equals(rol)){
//				forma.setAval_riesgo_consulta_3_ultimos_meses(conteoNumeroConsultas);
//				forma.setAval_riesgo_consulta_3_ultimos_meses_puntos(ScoringParcialMop);
	
				
				FmatFtScoringTripartito fmatFtScoringTripartitoInicial = (FmatFtScoringTripartito) findUniqueByProperties(FmatFtScoringTripartito.class, "prospectoOperaciones.idProsOper = ?  ", idProsOper);
				if(fmatFtScoringTripartitoInicial!= null){
					fmatFtScoringTripartitoInicial.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
					
					if("20240109".equals(forma.getDeterminaTipoCiScore())) {
						fmatFtScoringTripartitoInicial.setFecha(new Date());
					}
					
					fmatFtScoringTripartitoInicial.setAval_riesgo_consulta_3_ultimos_meses(conteoNumeroConsultas);
					fmatFtScoringTripartitoInicial.setAval_riesgo_consulta_3_ultimos_meses_puntos(ScoringParcialMop);
					guardar(fmatFtScoringTripartitoInicial);
				}
			}
		
	}
		
		System.out.println("ScoringParcialMop: "+ScoringParcialMop+" conteoNumeroConsultas: "+conteoNumeroConsultas);
		return ScoringParcialMop;
	}
	
	
	public String obtenerVariablesDeRiesgoConsultasBcTitularFormaliza (Long idProsOper,String rol, Long idPersona, ScoringForm forma) throws FinanMadridException{
		String ScoringParcialMop = "";
		String fechaConsultada = "";
		String fechaConsultada2 = "";
		Long   conteoNumeroConsultas = SiafaConstantes.CERO_LONG;
		Date   fechaConsultadaFinalRango =null;
		Date   fechaConsulta90Inicioango = null;
		Date   fechaConsultadaPivote = null;
		
		Long idMasAltoBasadoEnFecha = SiafaConstantes.CERO_LONG;
		if("1".equals(rol)){
			
			DetalleConsultaBuroFormalizaSqlFilter filter = new DetalleConsultaBuroFormalizaSqlFilter(idProsOper,rol);
			List<SqlDetalleConsultaBuro> fechaMasRecienteLista  = (List<SqlDetalleConsultaBuro>) filterService.findBySqlFilter(filter);
			if(!fechaMasRecienteLista.isEmpty()){
				for (SqlDetalleConsultaBuro element : fechaMasRecienteLista) {
					if(element.getOtorgante().equals("FINANMADRID")){
						idMasAltoBasadoEnFecha = element.getIdDetalleBuro();
						break;
					}
				}
			}
			
			List<FmatFtDetalleConsultasFormal> prospectoListaB = (List<FmatFtDetalleConsultasFormal>) findByProperties(FmatFtDetalleConsultasFormal.class, "prospectoOperaciones.idProsOper =  ?",idProsOper);
			if(!prospectoListaB.isEmpty()){
				for (FmatFtDetalleConsultasFormal element : prospectoListaB) {
					if(element.getFechaConsulta() != null){
						if(element.getIdDetalleBuroFormal().equals(idMasAltoBasadoEnFecha)){
					
							fechaConsultada = element.getFechaConsulta().replace("-", "/");
							fechaConsultadaFinalRango = Parser.mkDate(fechaConsultada);
							fechaConsulta90Inicioango = Parser.obtenerFechaRestandoOsumandoDias(Parser.mkDate(fechaConsultada), -90);
						
							for (FmatFtDetalleConsultasFormal element2 : prospectoListaB) {
								fechaConsultada2 = element2.getFechaConsulta().replace("-", "/");
								if(!element2.getIdDetalleBuroFormal().equals(element.getIdDetalleBuroFormal())){
									fechaConsultadaPivote = Parser.mkDate(fechaConsultada2);
									if( fechaConsultadaPivote.after(fechaConsulta90Inicioango) && fechaConsultadaPivote.before(fechaConsultadaFinalRango)){
										System.out.println("RANGOS: "+"fechaConsulta90Inicioango: "+Parser.shDate(fechaConsulta90Inicioango)+" fechaConsultadaFinalRango: "+Parser.shDate(fechaConsultadaFinalRango)+" fechaConsultadaPivote: "+Parser.shDate(fechaConsultadaPivote));	
										conteoNumeroConsultas++;
									}
								}
							}
						
						
						}
					}
					
				}
			}
		}
		
		if(conteoNumeroConsultas >= 0L && conteoNumeroConsultas <=6L){
			ScoringParcialMop = "Perfil_Bueno";
		}else if (conteoNumeroConsultas >= 7L && conteoNumeroConsultas <=10L){
			ScoringParcialMop = "Perfil_Medio";
		}else if (conteoNumeroConsultas >=11L){
			ScoringParcialMop = "Perfil_Riesgoso";
		}
		
		if("1".equals(rol)){
			forma.setRiesgoConsulta3UltimosMesesFormaliza(conteoNumeroConsultas);
			forma.setRiesgoConsulta3UltimosMesesFormalizaPuntos(ScoringParcialMop);
		}

		if("".equals(forma.getEngancheVariable())){
			if("1".equals(rol)){
				
				FmatFtScoringTripartito fmatFtScoringTripartitoInicial = (FmatFtScoringTripartito) findUniqueByProperties(FmatFtScoringTripartito.class, "prospectoOperaciones.idProsOper = ?  ", idProsOper);
				if(fmatFtScoringTripartitoInicial!= null){
					fmatFtScoringTripartitoInicial.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
					
					if("20240109".equals(forma.getDeterminaTipoCiScore())) {
						fmatFtScoringTripartitoInicial.setFecha(new Date());
					}
					
					fmatFtScoringTripartitoInicial.setRiesgoConsulta3UltimosMesesFormaliza(conteoNumeroConsultas);
					fmatFtScoringTripartitoInicial.setRiesgoConsulta3UltimosMesesFormalizaPuntos(ScoringParcialMop);
					guardar(fmatFtScoringTripartitoInicial);
				}
			}
		}
		
		System.out.println("ScoringParcialMop: "+ScoringParcialMop+" conteoNumeroConsultas: "+conteoNumeroConsultas);
		return ScoringParcialMop;
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.autorizaciones.detalleSolicitud.scoring.NvoScoringService#obtenerVariablesDeRiesgoConsumidorFinalTitular(java.lang.Long)
	 */
	public String obtenerVariablesDeRiesgoConsumidorFinalTitular (Long idProsOper,String rol, Long idPersona, ScoringForm forma) throws FinanMadridException{
		String ScoringParcialMop = "";
		String fechaConsultada = "";
		Long   conteoNumeroConsultas = SiafaConstantes.CERO_LONG;
		Date   fechaConsultadaFinalRango =null;
		Date   fechaConsulta60Inicioango = null;
		Date   fechaConsultadaPivote = null;
		String fechaConsultadaPivoteCadena = "";
		Long idMasAltoBasadoEnFecha = SiafaConstantes.CERO_LONG;
		Date fechaPivote = null;
		if("1".equals(rol)){
			DetalleConsultaBuroSqlFilter filter = new DetalleConsultaBuroSqlFilter(idProsOper,rol);
			List<SqlDetalleConsultaBuro> fechaMasRecienteLista  = (List<SqlDetalleConsultaBuro>) filterService.findBySqlFilter(filter);
			if(!fechaMasRecienteLista.isEmpty()){
				for (SqlDetalleConsultaBuro element : fechaMasRecienteLista) {
					if(element.getOtorgante().equals("FINANMADRID")){
						fechaPivote = element.getFechaConsulta();
						idMasAltoBasadoEnFecha = element.getIdDetalleBuro();
						break;
					}
				}
			}
	
			
			List<FmatftTDetalleConsultasBuro> prospectoListaB = (List<FmatftTDetalleConsultasBuro>) findByProperties(FmatftTDetalleConsultasBuro.class, "prospectoOperaciones.idProsOper =  ?",idProsOper);
			if(!prospectoListaB.isEmpty()){
				for (FmatftTDetalleConsultasBuro element : prospectoListaB) {
					if(element.getOtorgante() != null){
						if(!element.getIdDetalleBuro().equals(idMasAltoBasadoEnFecha)){
							//if(element.getOtorgante().equals("CONSUMIDOR FINAL")){
							fechaConsultada = Parser.shDate(fechaPivote);
							fechaConsultadaPivoteCadena = element.getFechaConsulta().replace("-","/");
							fechaConsultadaFinalRango = Parser.mkDate(fechaConsultada);
							fechaConsulta60Inicioango = Parser.obtenerFechaRestandoOsumandoDias(Parser.mkDate(fechaConsultada), -60);
							fechaConsultadaPivote = Parser.mkDate(fechaConsultadaPivoteCadena);
//									for (FmatftTDetalleConsultasBuro element2 : prospectoListaB) {
//										fechaConsultada2 = element2.getFechaConsulta().replace("-", "/");
//										if(!element2.getIdDetalleBuro().equals(element.getIdDetalleBuro())){
//											fechaConsultadaPivote = Parser.mkDate(fechaConsultada2);
											
											if(element.getOtorgante().equals("CONSUMIDOR FINAL")){
												if( fechaConsultadaPivote.after(fechaConsulta60Inicioango) && fechaConsultadaPivote.before(fechaConsultadaFinalRango) || fechaConsultadaPivote.equals(fechaConsulta60Inicioango) || fechaConsultadaPivote.equals(fechaConsultadaFinalRango)){
													System.out.println("RANGOS: "+"fechaConsulta90Inicioango: "+Parser.shDate(fechaConsulta60Inicioango)+" fechaConsultadaFinalRango: "+Parser.shDate(fechaConsultadaFinalRango)+" fechaConsultadaPivote: "+Parser.shDate(fechaConsultadaPivote));	
													conteoNumeroConsultas++;
												}
											}
											
										//}
									//}
							
								//}
						 	}
						}
					
				}
			}
			
		}else if("2".equals(rol)){
			
			DetalleConsultaBuroSqlFilter filter = new DetalleConsultaBuroSqlFilter(idProsOper,rol);
			List<SqlDetalleConsultaBuro> fechaMasRecienteLista  = (List<SqlDetalleConsultaBuro>) filterService.findBySqlFilter(filter);
			if(!fechaMasRecienteLista.isEmpty()){
				for (SqlDetalleConsultaBuro element : fechaMasRecienteLista) {
					if(element.getOtorgante().equals("FINANMADRID")){
						fechaPivote = element.getFechaConsulta();
						idMasAltoBasadoEnFecha = element.getIdDetalleBuro();
						break;
					}
				}
			}
	
			
			List<FmatftTDetalleConsultasBuroAval> prospectoListaB = (List<FmatftTDetalleConsultasBuroAval>) findByProperties(FmatftTDetalleConsultasBuroAval.class, "prospectoOperaciones.idProsOper =  ?",idProsOper);
			if(!prospectoListaB.isEmpty()){
				for (FmatftTDetalleConsultasBuroAval element : prospectoListaB) {
					
					if(element.getOtorgante() != null){
						if(!element.getIdDetalleBuro().equals(idMasAltoBasadoEnFecha)){
							//if(element.getOtorgante().equals("CONSUMIDOR FINAL")){
							fechaConsultada = Parser.shDate(fechaPivote);
							fechaConsultadaPivoteCadena = element.getFechaConsulta().replace("-","/");
							fechaConsultadaFinalRango = Parser.mkDate(fechaConsultada);
							fechaConsulta60Inicioango = Parser.obtenerFechaRestandoOsumandoDias(Parser.mkDate(fechaConsultada), -60);
							fechaConsultadaPivote = Parser.mkDate(fechaConsultadaPivoteCadena);
//									for (FmatftTDetalleConsultasBuro element2 : prospectoListaB) {
//										fechaConsultada2 = element2.getFechaConsulta().replace("-", "/");
//										if(!element2.getIdDetalleBuro().equals(element.getIdDetalleBuro())){
//											fechaConsultadaPivote = Parser.mkDate(fechaConsultada2);
											
											if(element.getOtorgante().equals("CONSUMIDOR FINAL")){
												if( fechaConsultadaPivote.after(fechaConsulta60Inicioango) && fechaConsultadaPivote.before(fechaConsultadaFinalRango) || fechaConsultadaPivote.equals(fechaConsulta60Inicioango) || fechaConsultadaPivote.equals(fechaConsultadaFinalRango)){
													System.out.println("RANGOS: "+"fechaConsulta90Inicioango: "+Parser.shDate(fechaConsulta60Inicioango)+" fechaConsultadaFinalRango: "+Parser.shDate(fechaConsultadaFinalRango)+" fechaConsultadaPivote: "+Parser.shDate(fechaConsultadaPivote));	
													conteoNumeroConsultas++;
												}
											}
											
										//}
									//}
							
								//}
						 	}
						}
					
					
					
					
					
					
				}
			}
			
		}
		
		
		
		if(conteoNumeroConsultas.equals(SiafaConstantes.CERO_LONG)){
			ScoringParcialMop = "Perfil_Bueno";
		}else if (conteoNumeroConsultas.equals(SiafaConstantes.UNO_LONG)){
			ScoringParcialMop = "Perfil_Medio";
		}else if (conteoNumeroConsultas >= SiafaConstantes.DOS_LONG){
			ScoringParcialMop = "Perfil_Riesgoso";
		}
		if("1".equals(rol)){
			forma.setRiesgo_consumidor_final_60_dias(conteoNumeroConsultas);
			forma.setRiesgo_consumidor_final_60_diasc_puntos(ScoringParcialMop);
		}
		if("2".equals(rol)){
			forma.setAval_riesgo_consumidor_final_60_dias(conteoNumeroConsultas);
			forma.setAval_riesgo_consumidor_final_60_diasc_puntos(ScoringParcialMop);
		}

		if("".equals(forma.getEngancheVariable())){	
				if("1".equals(rol)){
//					forma.setRiesgo_consumidor_final_60_dias(conteoNumeroConsultas);
//					forma.setRiesgo_consumidor_final_60_diasc_puntos(ScoringParcialMop);
		
					FmatFtScoringTripartito fmatFtScoringTripartitoInicial = (FmatFtScoringTripartito) findUniqueByProperties(FmatFtScoringTripartito.class, "prospectoOperaciones.idProsOper = ?  ", idProsOper);
					if(fmatFtScoringTripartitoInicial!= null){
						fmatFtScoringTripartitoInicial.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
						if("20240109".equals(forma.getDeterminaTipoCiScore())) {
							fmatFtScoringTripartitoInicial.setFecha(new Date());
						}
						
						fmatFtScoringTripartitoInicial.setRiesgo_consumidor_final_60_dias(conteoNumeroConsultas);
						fmatFtScoringTripartitoInicial.setRiesgo_consumidor_final_60_diasc_puntos(ScoringParcialMop);
						guardar(fmatFtScoringTripartitoInicial);
					}
					
				}else if("2".equals(rol)){
//					forma.setAval_riesgo_consumidor_final_60_dias(conteoNumeroConsultas);
//					forma.setAval_riesgo_consumidor_final_60_diasc_puntos(ScoringParcialMop);
		
					FmatFtScoringTripartito fmatFtScoringTripartitoInicial = (FmatFtScoringTripartito) findUniqueByProperties(FmatFtScoringTripartito.class, "prospectoOperaciones.idProsOper = ?  ", idProsOper);
					if(fmatFtScoringTripartitoInicial!= null){
						fmatFtScoringTripartitoInicial.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
						
						if("20240109".equals(forma.getDeterminaTipoCiScore())) {
							fmatFtScoringTripartitoInicial.setFecha(new Date());
						}
						
						fmatFtScoringTripartitoInicial.setAval_riesgo_consumidor_final_60_dias(conteoNumeroConsultas);
						fmatFtScoringTripartitoInicial.setAval_riesgo_consumidor_final_60_diasc_puntos(ScoringParcialMop);
						guardar(fmatFtScoringTripartitoInicial);
					}
				}
		}
		System.out.println("ScoringParcialMop: "+ScoringParcialMop+" conteoNumeroConsultas: "+conteoNumeroConsultas);
		return ScoringParcialMop;
	}
	
	
	
	public String obtenerVariablesDeRiesgoConsumidorFinalTitularFormaliza(Long idProsOper,String rol, Long idPersona, ScoringForm forma) throws FinanMadridException{
		String ScoringParcialMop = "";
		String fechaConsultada = "";
		Long   conteoNumeroConsultas = SiafaConstantes.CERO_LONG;
		Date   fechaConsultadaFinalRango =null;
		Date   fechaConsulta60Inicioango = null;
		Date   fechaConsultadaPivote = null;
		String fechaConsultadaPivoteCadena = "";
		Long idMasAltoBasadoEnFecha = SiafaConstantes.CERO_LONG;
		Date fechaPivote = null;
		
		if("1".equals(rol)){
			DetalleConsultaBuroFormalizaSqlFilter filter = new DetalleConsultaBuroFormalizaSqlFilter(idProsOper,rol);
			List<SqlDetalleConsultaBuro> fechaMasRecienteLista  = (List<SqlDetalleConsultaBuro>) filterService.findBySqlFilter(filter);
			if(!fechaMasRecienteLista.isEmpty()){
				for (SqlDetalleConsultaBuro element : fechaMasRecienteLista) {
					if(element.getOtorgante().equals("FINANMADRID")){
						fechaPivote = element.getFechaConsulta();
						idMasAltoBasadoEnFecha = element.getIdDetalleBuro();
						break;
					}
				}
			}
	
			
			List<FmatFtDetalleConsultasFormal> prospectoListaB = (List<FmatFtDetalleConsultasFormal>) findByProperties(FmatFtDetalleConsultasFormal.class, "prospectoOperaciones.idProsOper =  ?",idProsOper);
			if(!prospectoListaB.isEmpty()){
				for (FmatFtDetalleConsultasFormal element : prospectoListaB) {
					if(element.getOtorgante() != null){
						if(!element.getIdDetalleBuroFormal().equals(idMasAltoBasadoEnFecha)){
							fechaConsultada = Parser.shDate(fechaPivote);
							fechaConsultadaPivoteCadena = element.getFechaConsulta().replace("-","/");
							fechaConsultadaFinalRango = Parser.mkDate(fechaConsultada);
							fechaConsulta60Inicioango = Parser.obtenerFechaRestandoOsumandoDias(Parser.mkDate(fechaConsultada), -60);
							fechaConsultadaPivote = Parser.mkDate(fechaConsultadaPivoteCadena);
											if(element.getOtorgante().equals("CONSUMIDOR FINAL")){
												if( fechaConsultadaPivote.after(fechaConsulta60Inicioango) && fechaConsultadaPivote.before(fechaConsultadaFinalRango) || fechaConsultadaPivote.equals(fechaConsulta60Inicioango) || fechaConsultadaPivote.equals(fechaConsultadaFinalRango)){
													System.out.println("RANGOS: "+"fechaConsulta90Inicioango: "+Parser.shDate(fechaConsulta60Inicioango)+" fechaConsultadaFinalRango: "+Parser.shDate(fechaConsultadaFinalRango)+" fechaConsultadaPivote: "+Parser.shDate(fechaConsultadaPivote));	
													conteoNumeroConsultas++;
												}
											}
						 	}
						}
					
				}
			}
			
		}
		
		
		if(conteoNumeroConsultas.equals(SiafaConstantes.CERO_LONG)){
			ScoringParcialMop = "Perfil_Bueno";
		}else if (conteoNumeroConsultas.equals(SiafaConstantes.UNO_LONG)){
			ScoringParcialMop = "Perfil_Medio";
		}else if (conteoNumeroConsultas >= SiafaConstantes.DOS_LONG){
			ScoringParcialMop = "Perfil_Riesgoso";
		}
		
		if("1".equals(rol)){
			forma.setRiesgoConsumidorFinal60DiasFormaliza(conteoNumeroConsultas);
			forma.setRiesgoConsumidorFinal60DiasFormalizaPuntos(ScoringParcialMop);
		}


		if("".equals(forma.getEngancheVariable())){	
				if("1".equals(rol)){
		
					FmatFtScoringTripartito fmatFtScoringTripartitoInicial = (FmatFtScoringTripartito) findUniqueByProperties(FmatFtScoringTripartito.class, "prospectoOperaciones.idProsOper = ?  ", idProsOper);
					if(fmatFtScoringTripartitoInicial!= null){
						fmatFtScoringTripartitoInicial.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
						if("20240109".equals(forma.getDeterminaTipoCiScore())) {
							fmatFtScoringTripartitoInicial.setFecha(new Date());
						}
						
						fmatFtScoringTripartitoInicial.setRiesgoConsumidorFinal60DiasFormaliza(conteoNumeroConsultas);
						fmatFtScoringTripartitoInicial.setRiesgoConsumidorFinal60DiasFormalizaPuntos(ScoringParcialMop);
						guardar(fmatFtScoringTripartitoInicial);
					}
					
				}
		}
		System.out.println("ScoringParcialMop: "+ScoringParcialMop+" conteoNumeroConsultas: "+conteoNumeroConsultas);
		return ScoringParcialMop;
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.autorizaciones.detalleSolicitud.scoring.NvoScoringService#obtenerVariablesDeRiesgoUtilizacionLrTitular(java.lang.Long)
	 */
	public String obtenerVariablesDeRiesgoUtilizacionLrTitular (Long idProsOper,String rol, Long idPersona, ScoringForm forma) throws FinanMadridException{
		String ScoringParcialUtilizacion = "";
		Double limiteCreditoSuma = 0.0;
		Double saldoActualSuma = 0.0;
		Double utilizacionTotal = 0.0;
		
		ConsultaValorBuroUtilizacionLrSqlFilter  filter = new ConsultaValorBuroUtilizacionLrSqlFilter(idProsOper,rol);
		List <SqlConsultaValorUtilizacionLr> lista = (List <SqlConsultaValorUtilizacionLr>) filterService.findBySqlFilter(filter);
		if(!lista.isEmpty()){
			for (SqlConsultaValorUtilizacionLr element : lista) {
				
				
				if((element.getContrato().equals("LÍNEA DE CRÉDITO") && element.getCuenta().equals("REVOLVENTE")  && element.getResponsabilidad().equals("INDIVIDUAL")) || 
						(element.getContrato().equals("TARJETA DE CRÉDITO") && element.getCuenta().equals("REVOLVENTE")  && element.getResponsabilidad().equals("INDIVIDUAL"))){
					System.out.println(element.getContrato()+" ++ "+ element.getCuenta()+" ++ "+element.getResponsabilidad());
					limiteCreditoSuma = limiteCreditoSuma + element.getLimiteCredito();
					saldoActualSuma = saldoActualSuma + element.getSaldoCredito();
					System.out.println("idProsOper: "+idProsOper+" limiteSuma: "+limiteCreditoSuma+" saldoSuma: "+ saldoActualSuma);

				}
			}	
		}
		CatParametros catParametrosSolicitud = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.CANDADO_PILOTO_SCORING_UTILIZA_SOLICITUD);
		CatParametros catParametrosLimite = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.CANDADO_PILOTO_SCORING_UTILIZA_LIMITE);
		CatParametros catParametrosSaldo = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.CANDADO_PILOTO_SCORING_UTILIZA_SALDO);

		if(new Long(catParametrosSolicitud.getValor()).equals(idProsOper)){
			limiteCreditoSuma = new Double(catParametrosLimite.getValor());
			saldoActualSuma = new Double(catParametrosSaldo.getValor());
		}
		
		if(new Double(0.0).equals(limiteCreditoSuma)){
			utilizacionTotal=0.0;
		}else if(new Double(0).equals(limiteCreditoSuma)){
			utilizacionTotal =0.0;
		}else{
			utilizacionTotal = saldoActualSuma / limiteCreditoSuma;
			utilizacionTotal = Parser.round2(utilizacionTotal);
			utilizacionTotal = utilizacionTotal * (100);
		}

		
		if(utilizacionTotal >= 0.0 && utilizacionTotal <= 60.99){
			ScoringParcialUtilizacion = "Perfil_Bueno";
		}else if (utilizacionTotal >= 61.0 && utilizacionTotal <= 80.0){
			ScoringParcialUtilizacion = "Perfil_Medio";
		}else if (utilizacionTotal > 80.01){
			ScoringParcialUtilizacion = "Perfil_Riesgoso";
		}
		if("1".equals(rol)){
			forma.setRiesgo_lineas_revolventes(utilizacionTotal);
			forma.setRiesgo_lineas_revolventes_puntos(ScoringParcialUtilizacion);
		}
		
		if("2".equals(rol)){
			forma.setAval_riesgo_lineas_revolventes(utilizacionTotal);
			forma.setAval_riesgo_lineas_revolventes_puntos(ScoringParcialUtilizacion);
		}
		
		if("".equals(forma.getEngancheVariable())){	
				if("1".equals(rol)){
//					forma.setRiesgo_lineas_revolventes(utilizacionTotal);
//					forma.setRiesgo_lineas_revolventes_puntos(ScoringParcialUtilizacion);
		
					FmatFtScoringTripartito fmatFtScoringTripartitoInicial = (FmatFtScoringTripartito) findUniqueByProperties(FmatFtScoringTripartito.class, "prospectoOperaciones.idProsOper = ?  ", idProsOper);
					if(fmatFtScoringTripartitoInicial!= null){
						fmatFtScoringTripartitoInicial.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
						if("20240109".equals(forma.getDeterminaTipoCiScore())) {
							fmatFtScoringTripartitoInicial.setFecha(new Date());
						}
						fmatFtScoringTripartitoInicial.setRiesgo_lineas_revolventes((utilizacionTotal==null?0L:Parser.round2(utilizacionTotal)));
						fmatFtScoringTripartitoInicial.setRiesgo_lineas_revolventes_puntos(ScoringParcialUtilizacion);
						guardar(fmatFtScoringTripartitoInicial);
					}
				}else if("2".equals(rol)){
//					forma.setAval_riesgo_lineas_revolventes(utilizacionTotal);
//					forma.setAval_riesgo_lineas_revolventes_puntos(ScoringParcialUtilizacion);
		
					FmatFtScoringTripartito fmatFtScoringTripartitoInicial = (FmatFtScoringTripartito) findUniqueByProperties(FmatFtScoringTripartito.class, "prospectoOperaciones.idProsOper = ?  ", idProsOper);
					if(fmatFtScoringTripartitoInicial!= null){
						fmatFtScoringTripartitoInicial.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
						if("20240109".equals(forma.getDeterminaTipoCiScore())) {
							fmatFtScoringTripartitoInicial.setFecha(new Date());
						}
						fmatFtScoringTripartitoInicial.setAval_riesgo_lineas_revolventes((utilizacionTotal==null?0L:Parser.round2(utilizacionTotal)));
						fmatFtScoringTripartitoInicial.setAval_riesgo_lineas_revolventes_puntos(ScoringParcialUtilizacion);
						guardar(fmatFtScoringTripartitoInicial);
					}
				}
		
		
		}

		
		System.out.println("ScoringParcialUtilizacion: "+ScoringParcialUtilizacion+" utilizacionTotal: "+utilizacionTotal);
		return ScoringParcialUtilizacion;
	}
	
	
	public String obtenerVariablesDeRiesgoUtilizacionLrTitularFormaliza(Long idProsOper,String rol, Long idPersona, ScoringForm forma) throws FinanMadridException{
		String ScoringParcialUtilizacion = "";
		Double limiteCreditoSuma = 0.0;
		Double saldoActualSuma = 0.0;
		Double utilizacionTotal = 0.0;
		
		ConsultaValorBuroUtilizacionLrFormalizaSqlFilter  filter = new ConsultaValorBuroUtilizacionLrFormalizaSqlFilter(idProsOper,rol);
		List <SqlConsultaValorUtilizacionLr> lista = (List <SqlConsultaValorUtilizacionLr>) filterService.findBySqlFilter(filter);
		if(!lista.isEmpty()){
			for (SqlConsultaValorUtilizacionLr element : lista) {
				
				
				if((element.getContrato().equals("LÍNEA DE CRÉDITO") && element.getCuenta().equals("REVOLVENTE")  && element.getResponsabilidad().equals("INDIVIDUAL")) || 
						(element.getContrato().equals("TARJETA DE CRÉDITO") && element.getCuenta().equals("REVOLVENTE")  && element.getResponsabilidad().equals("INDIVIDUAL"))){
					System.out.println(element.getContrato()+" ++ "+ element.getCuenta()+" ++ "+element.getResponsabilidad());
					limiteCreditoSuma = limiteCreditoSuma + element.getLimiteCredito();
					saldoActualSuma = saldoActualSuma + element.getSaldoCredito();
					System.out.println("idProsOper: "+idProsOper+" limiteSuma: "+limiteCreditoSuma+" saldoSuma: "+ saldoActualSuma);

				}
			}	
		}
		CatParametros catParametrosSolicitud = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.CANDADO_PILOTO_SCORING_UTILIZA_SOLICITUD);
		CatParametros catParametrosLimite = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.CANDADO_PILOTO_SCORING_UTILIZA_LIMITE);
		CatParametros catParametrosSaldo = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.CANDADO_PILOTO_SCORING_UTILIZA_SALDO);

		if(new Long(catParametrosSolicitud.getValor()).equals(idProsOper)){
			limiteCreditoSuma = new Double(catParametrosLimite.getValor());
			saldoActualSuma = new Double(catParametrosSaldo.getValor());
		}
		
		if(new Double(0.0).equals(limiteCreditoSuma)){
			utilizacionTotal=0.0;
		}else if(new Double(0).equals(limiteCreditoSuma)){
			utilizacionTotal =0.0;
		}else{
			utilizacionTotal = saldoActualSuma / limiteCreditoSuma;
			utilizacionTotal = Parser.round2(utilizacionTotal);
			utilizacionTotal = utilizacionTotal * (100);
		}

		
		if(utilizacionTotal >= 0.0 && utilizacionTotal <= 60.99){
			ScoringParcialUtilizacion = "Perfil_Bueno";
		}else if (utilizacionTotal >= 61.0 && utilizacionTotal <= 80.0){
			ScoringParcialUtilizacion = "Perfil_Medio";
		}else if (utilizacionTotal > 80.01){
			ScoringParcialUtilizacion = "Perfil_Riesgoso";
		}
		if("1".equals(rol)){
			forma.setRiesgoLineasRevolventesFormaliza(utilizacionTotal);
			forma.setRiesgoLineasRevolventesFormalizaPuntos(ScoringParcialUtilizacion);
		}
		
		if("".equals(forma.getEngancheVariable())){	
				if("1".equals(rol)){
		
					FmatFtScoringTripartito fmatFtScoringTripartitoInicial = (FmatFtScoringTripartito) findUniqueByProperties(FmatFtScoringTripartito.class, "prospectoOperaciones.idProsOper = ?  ", idProsOper);
					if(fmatFtScoringTripartitoInicial!= null){
						fmatFtScoringTripartitoInicial.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
						if("20240109".equals(forma.getDeterminaTipoCiScore())) {
							fmatFtScoringTripartitoInicial.setFecha(new Date());
						}
						fmatFtScoringTripartitoInicial.setRiesgoLineasRevolventesFormaliza((utilizacionTotal==null?0L:Parser.round2(utilizacionTotal)));
						fmatFtScoringTripartitoInicial.setRiesgoLineasRevolventesFormalizaPuntos(ScoringParcialUtilizacion);
						guardar(fmatFtScoringTripartitoInicial);
					}
				}
		}

		
		System.out.println("ScoringParcialUtilizacion: "+ScoringParcialUtilizacion+" utilizacionTotal: "+utilizacionTotal);
		return ScoringParcialUtilizacion;
	}
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.autorizaciones.detalleSolicitud.scoring.NvoScoringService#obtenerVariablesCuentasRecientesAperturaTitular(java.lang.Long)
	 */
	
	//la fecha mas reciente fechapertura es la que se toma para hacer rango
	public String obtenerVariablesCuentasRecientesAperturaTitular (Long idProsOper,String rol, Long idPersona, ScoringForm forma) throws FinanMadridException{
		String ScoringParcialUtilizacion = "";
		Long conteoNumeroConsultas = SiafaConstantes.CERO_LONG;
		//Long idMasAltoBasadoEnFecha = SiafaConstantes.CERO_LONG;
//		ConsultasRecientesAperturaSqlFilter  filterBase = new ConsultasRecientesAperturaSqlFilter(idProsOper,rol);
//		List <SqlConsultasRecientesApertura> listaBase = (List <SqlConsultasRecientesApertura>) filterService.findBySqlFilter(filterBase);
		String fechaBaseRango = "";
//		if(!listaBase.isEmpty()){
//			for (SqlConsultasRecientesApertura element : listaBase) {
//				fechaBaseRango = element.getFechaApertura();
//				idMasAltoBasadoEnFecha = element.getIdentificador();
//				break;
//			}
//		}
		
		DetalleConsultaBuroSqlFilter filterBase = new DetalleConsultaBuroSqlFilter(idProsOper,rol);
		List<SqlDetalleConsultaBuro> listaBase  = (List<SqlDetalleConsultaBuro>) filterService.findBySqlFilter(filterBase);
		if(!listaBase.isEmpty()){
			for (SqlDetalleConsultaBuro element : listaBase) {
				//if(element.getOtorgante().equals("FINANMADRID")){
						 fechaBaseRango = Parser.shDate(element.getFechaConsulta());
						 //idMasAltoBasadoEnFecha = element.getIdDetalleBuro();
					break;
				//}
			}
		}

		
		
		String fechaConsultada = "";
		Date   fechaConsultadaFinalRango = null;
		Date   fechaConsulta90Inicioango = null;
		Date   fechaConsultadaPivote = null;
		ConsultasRecientesAperturaSqlFilter  filter = new ConsultasRecientesAperturaSqlFilter(idProsOper,rol);
		List <SqlConsultasRecientesApertura> lista = (List <SqlConsultasRecientesApertura>) filterService.findBySqlFilter(filter);
		if(!lista.isEmpty()){
			for (SqlConsultasRecientesApertura element : lista) {
				//if(!element.getIdentificador().equals(idMasAltoBasadoEnFecha)){
					if(element.getFechaApertura() != null){
						fechaConsultada = fechaBaseRango;
						fechaConsultada = fechaConsultada.replace("-","/");
						
						fechaConsultadaFinalRango = Parser.mkDate(fechaConsultada);
						fechaConsulta90Inicioango = Parser.obtenerFechaRestandoOsumandoDias(Parser.mkDate(fechaConsultada), -90);
						
						//if(!element.getIdentificador().equals(element.getIdentificador())){
							fechaConsultadaPivote = Parser.mkDate(Parser.shDate(element.getFechaAperturaDate()));
							if( fechaConsultadaPivote.after(fechaConsulta90Inicioango) && fechaConsultadaPivote.before(fechaConsultadaFinalRango)){
								if(element.getLimiteCredito() != null){
									if(element.getLimiteCredito()> 50000.00){
										System.out.println("RANGOS: "+"fechaConsulta90Inicioango: "+Parser.shDate(fechaConsulta90Inicioango)+" fechaConsultadaFinalRango: "+Parser.shDate(fechaConsultadaFinalRango)+" fechaConsultadaPivote: "+Parser.shDate(fechaConsultadaPivote));	
										conteoNumeroConsultas++;
									}
								}
							}	
						//}
						
					}
				//}	
			}	
		}
		CatParametros catParametrosSolicitud = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.CANDADO_PILOTO_SCORING_APERTURA_SOLICITUD);
		CatParametros catParametrosConteo = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.CANDADO_PILOTO_SCORING_APERTURA_CONTEO);

		
		if(new Long(catParametrosSolicitud.getValor()).equals(idProsOper)){
			conteoNumeroConsultas = new Long(catParametrosConteo.getValor());
		}

		if(conteoNumeroConsultas >= 0L && conteoNumeroConsultas <= 1L){
			ScoringParcialUtilizacion = "Perfil_Bueno";
		}else if (conteoNumeroConsultas.equals(2L)){
			ScoringParcialUtilizacion = "Perfil_Medio";
		}else if (conteoNumeroConsultas > 3L){
			ScoringParcialUtilizacion = "Perfil_Riesgoso";
		}
		
		forma.setRiesgo_cuentas_nuevas_3_meses(conteoNumeroConsultas);
		forma.setRiesgo_cuentas_nuevas_3_meses_puntos(ScoringParcialUtilizacion);

		forma.setAval_riesgo_cuentas_nuevas_3_meses(conteoNumeroConsultas);
		forma.setAval_riesgo_cuentas_nuevas_3_meses_puntos(ScoringParcialUtilizacion);

		if("".equals(forma.getEngancheVariable())){		
				if("1".equals(rol)){
//					forma.setRiesgo_cuentas_nuevas_3_meses(conteoNumeroConsultas);
//					forma.setRiesgo_cuentas_nuevas_3_meses_puntos(ScoringParcialUtilizacion);
		
					
					FmatFtScoringTripartito fmatFtScoringTripartitoInicial = (FmatFtScoringTripartito) findUniqueByProperties(FmatFtScoringTripartito.class, "prospectoOperaciones.idProsOper = ?  ", idProsOper);
					if(fmatFtScoringTripartitoInicial!= null){
						fmatFtScoringTripartitoInicial.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
						
						if("20240109".equals(forma.getDeterminaTipoCiScore())) {
							fmatFtScoringTripartitoInicial.setFecha(new Date());
						}
						
						fmatFtScoringTripartitoInicial.setRiesgo_cuentas_nuevas_3_meses(conteoNumeroConsultas);
						fmatFtScoringTripartitoInicial.setRiesgo_cuentas_nuevas_3_meses_puntos(ScoringParcialUtilizacion);
						guardar(fmatFtScoringTripartitoInicial);
					}
				}else if("2".equals(rol)){
//					forma.setAval_riesgo_cuentas_nuevas_3_meses(conteoNumeroConsultas);
//					forma.setAval_riesgo_cuentas_nuevas_3_meses_puntos(ScoringParcialUtilizacion);
		
					
					FmatFtScoringTripartito fmatFtScoringTripartitoInicial = (FmatFtScoringTripartito) findUniqueByProperties(FmatFtScoringTripartito.class, "prospectoOperaciones.idProsOper = ?  ", idProsOper);
					if(fmatFtScoringTripartitoInicial!= null){
						fmatFtScoringTripartitoInicial.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
						
						if("20240109".equals(forma.getDeterminaTipoCiScore())) {
							fmatFtScoringTripartitoInicial.setFecha(new Date());
						}
						
						fmatFtScoringTripartitoInicial.setAval_riesgo_cuentas_nuevas_3_meses(conteoNumeroConsultas);
						fmatFtScoringTripartitoInicial.setAval_riesgo_cuentas_nuevas_3_meses_puntos(ScoringParcialUtilizacion);
						guardar(fmatFtScoringTripartitoInicial);
					}
				}
		
		}

		
		System.out.println("ScoringParcialUtilizacion: "+ScoringParcialUtilizacion+" conteoNumeroConsultas: "+conteoNumeroConsultas);
		return ScoringParcialUtilizacion;
	}
	
	
	public String obtenerVariablesCuentasRecientesAperturaTitularFormaliza(Long idProsOper,String rol, Long idPersona, ScoringForm forma) throws FinanMadridException{
		String ScoringParcialUtilizacion = "";
		Long conteoNumeroConsultas = SiafaConstantes.CERO_LONG;
		String fechaBaseRango = "";
		DetalleConsultaBuroFormalizaSqlFilter filterBase = new DetalleConsultaBuroFormalizaSqlFilter(idProsOper,rol);
		List<SqlDetalleConsultaBuro> listaBase  = (List<SqlDetalleConsultaBuro>) filterService.findBySqlFilter(filterBase);
		if(!listaBase.isEmpty()){
			for (SqlDetalleConsultaBuro element : listaBase) {
						 fechaBaseRango = Parser.shDate(element.getFechaConsulta());
					break;
			}
		}
		
		String fechaConsultada = "";
		Date   fechaConsultadaFinalRango = null;
		Date   fechaConsulta90Inicioango = null;
		Date   fechaConsultadaPivote = null;
		ConsultasRecientesAperturaFormalizaSqlFilter  filter = new ConsultasRecientesAperturaFormalizaSqlFilter(idProsOper,rol);
		List <SqlConsultasRecientesApertura> lista = (List <SqlConsultasRecientesApertura>) filterService.findBySqlFilter(filter);
		if(!lista.isEmpty()){
			for (SqlConsultasRecientesApertura element : lista) {
					if(element.getFechaApertura() != null){
						fechaConsultada = fechaBaseRango;
						fechaConsultada = fechaConsultada.replace("-","/");
						
						fechaConsultadaFinalRango = Parser.mkDate(fechaConsultada);
						fechaConsulta90Inicioango = Parser.obtenerFechaRestandoOsumandoDias(Parser.mkDate(fechaConsultada), -90);
						
							fechaConsultadaPivote = Parser.mkDate(Parser.shDate(element.getFechaAperturaDate()));
							if( fechaConsultadaPivote.after(fechaConsulta90Inicioango) && fechaConsultadaPivote.before(fechaConsultadaFinalRango)){
								if(element.getLimiteCredito() != null){
									if(element.getLimiteCredito()> 50000.00){
										System.out.println("RANGOS: "+"fechaConsulta90Inicioango: "+Parser.shDate(fechaConsulta90Inicioango)+" fechaConsultadaFinalRango: "+Parser.shDate(fechaConsultadaFinalRango)+" fechaConsultadaPivote: "+Parser.shDate(fechaConsultadaPivote));	
										conteoNumeroConsultas++;
									}
								}
							}	
					}
			}	
		}
		CatParametros catParametrosSolicitud = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.CANDADO_PILOTO_SCORING_APERTURA_SOLICITUD);
		CatParametros catParametrosConteo = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.CANDADO_PILOTO_SCORING_APERTURA_CONTEO);

		
		if(new Long(catParametrosSolicitud.getValor()).equals(idProsOper)){
			conteoNumeroConsultas = new Long(catParametrosConteo.getValor());
		}

		if(conteoNumeroConsultas >= 0L && conteoNumeroConsultas <= 1L){
			ScoringParcialUtilizacion = "Perfil_Bueno";
		}else if (conteoNumeroConsultas.equals(2L)){
			ScoringParcialUtilizacion = "Perfil_Medio";
		}else if (conteoNumeroConsultas > 3L){
			ScoringParcialUtilizacion = "Perfil_Riesgoso";
		}
		
		forma.setRiesgoCuentasNuevas3MesesFormaliza(conteoNumeroConsultas);
		forma.setRiesgoCuentasNuevas3MesesFormalizaPuntos(ScoringParcialUtilizacion);

		if("".equals(forma.getEngancheVariable())){		
				if("1".equals(rol)){
					
					FmatFtScoringTripartito fmatFtScoringTripartitoInicial = (FmatFtScoringTripartito) findUniqueByProperties(FmatFtScoringTripartito.class, "prospectoOperaciones.idProsOper = ?  ", idProsOper);
					if(fmatFtScoringTripartitoInicial!= null){
						fmatFtScoringTripartitoInicial.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
						
						if("20240109".equals(forma.getDeterminaTipoCiScore())) {
							fmatFtScoringTripartitoInicial.setFecha(new Date());
						}
						
						fmatFtScoringTripartitoInicial.setRiesgoCuentasNuevas3MesesFormaliza(conteoNumeroConsultas);
						fmatFtScoringTripartitoInicial.setRiesgoCuentasNuevas3MesesFormalizaPuntos(ScoringParcialUtilizacion);
						guardar(fmatFtScoringTripartitoInicial);
					}
				}
		}

		
		System.out.println("ScoringParcialUtilizacion: "+ScoringParcialUtilizacion+" conteoNumeroConsultas: "+conteoNumeroConsultas);
		return ScoringParcialUtilizacion;
	}
	
	public String obtenerEvaluacionFinalVariablesRiesgoTitular (Long idProsOper,String rol, Long idPersona, ScoringForm forma) throws FinanMadridException{
		//Long puntosScore = SiafaConstantes.CERO_LONG;
		String consultasBc = obtenerVariablesDeRiesgoConsultasBcTitular(idProsOper,rol,idPersona,forma);
		String consumidorFinal= obtenerVariablesDeRiesgoConsumidorFinalTitular(idProsOper,rol,idPersona,forma);
		String utilizacion = obtenerVariablesDeRiesgoUtilizacionLrTitular(idProsOper,rol,idPersona,forma);
		String recientesAperturas= obtenerVariablesCuentasRecientesAperturaTitular(idProsOper,rol,idPersona,forma);
		String ScoringDictamen = "";

		if(
				consultasBc.equals("Perfil_Bueno") &&
				consumidorFinal.equals("Perfil_Bueno") &&
				utilizacion.equals("Perfil_Bueno") &&
				recientesAperturas.equals("Perfil_Bueno")){
			
					ScoringDictamen = "Perfil_Bueno";
		}else if(
				consultasBc.equals("Perfil_Riesgoso") ||
				consumidorFinal.equals("Perfil_Riesgoso") ||
				utilizacion.equals("Perfil_Riesgoso") ||
				recientesAperturas.equals("Perfil_Riesgoso")){
			
					ScoringDictamen = "Perfil_Riesgoso";
		}else if(
				consultasBc.equals("Perfil_Medio") &&
				consumidorFinal.equals("Perfil_Bueno") &&
				utilizacion.equals("Perfil_Bueno") &&
				recientesAperturas.equals("Perfil_Bueno")){
			
					ScoringDictamen = "Perfil_Medio";
		}else if(
				consultasBc.equals("Perfil_Bueno") &&
				consumidorFinal.equals("Perfil_Medio") &&
				utilizacion.equals("Perfil_Bueno") &&
				recientesAperturas.equals("Perfil_Bueno")){
			
					ScoringDictamen = "Perfil_Medio";
		}else if(
				consultasBc.equals("Perfil_Bueno") &&
				consumidorFinal.equals("Perfil_Bueno") &&
				utilizacion.equals("Perfil_Medio") &&
				recientesAperturas.equals("Perfil_Bueno")){
			
					ScoringDictamen = "Perfil_Medio";
		}else if(
				consultasBc.equals("Perfil_Bueno") &&
				consumidorFinal.equals("Perfil_Bueno") &&
				utilizacion.equals("Perfil_Bueno") &&
				recientesAperturas.equals("Perfil_Medio")){
			
					ScoringDictamen = "Perfil_Medio";
			
		}else if(
				consultasBc.equals("Perfil_Bueno") &&
				consumidorFinal.equals("Perfil_Bueno") &&
				utilizacion.equals("Perfil_Medio") &&
				recientesAperturas.equals("Perfil_Medio")){
			
					ScoringDictamen = "Perfil_Medio";
			
		}else if(
				consultasBc.equals("Perfil_Medio") &&
				consumidorFinal.equals("Perfil_Medio") &&
				utilizacion.equals("Perfil_Bueno") &&
				recientesAperturas.equals("Perfil_Bueno")){
			
					ScoringDictamen = "Perfil_Medio";
			
		}else if(
				consultasBc.equals("Perfil_Bueno") &&
				consumidorFinal.equals("Perfil_Medio") &&
				utilizacion.equals("Perfil_Medio") &&
				recientesAperturas.equals("Perfil_Medio")){
			
					ScoringDictamen = "Perfil_Medio";
			
		}else if(
				consultasBc.equals("Perfil_Medio") &&
				consumidorFinal.equals("Perfil_Medio") &&
				utilizacion.equals("Perfil_Medio") &&
				recientesAperturas.equals("Perfil_Medio")){
			
					ScoringDictamen = "Perfil_Medio";
			
		}else if(
				consultasBc.equals("Perfil_Medio") &&
				consumidorFinal.equals("Perfil_Medio") &&
				utilizacion.equals("Perfil_Medio") &&
				recientesAperturas.equals("Perfil_Bueno")){
			
					ScoringDictamen = "Perfil_Medio";
		}else if(
				consultasBc.equals("Perfil_Medio") &&
				consumidorFinal.equals("Perfil_Bueno") &&
				utilizacion.equals("Perfil_Medio") &&
				recientesAperturas.equals("Perfil_Bueno")){
			
					ScoringDictamen = "Perfil_Medio";
		}else if(
				consultasBc.equals("Perfil_Medio") &&
				consumidorFinal.equals("Perfil_Medio") &&
				utilizacion.equals("Perfil_Bueno") &&
				recientesAperturas.equals("Perfil_Medio")){
			
					ScoringDictamen = "Perfil_Medio";
		}else if(
				consultasBc.equals("Perfil_Medio") &&
				consumidorFinal.equals("Perfil_Medio") &&
				utilizacion.equals("Perfil_Medio") &&
				recientesAperturas.equals("Perfil_Bueno")){
			
					ScoringDictamen = "Perfil_Medio";
		}else if(
				consultasBc.equals("Perfil_Bueno") &&
				consumidorFinal.equals("Perfil_Medio") &&
				utilizacion.equals("Perfil_Bueno") &&
				recientesAperturas.equals("Perfil_Medio")){
			
					ScoringDictamen = "Perfil_Medio";
		}else if(
				consultasBc.equals("Perfil_Bueno") &&
				consumidorFinal.equals("Perfil_Medio") &&
				utilizacion.equals("Perfil_Medio") &&
				recientesAperturas.equals("Perfil_Bueno")){
			
					ScoringDictamen = "Perfil_Medio";
		}
		
		System.out.println("consultasBc: "+consultasBc+" consumidorFinal: "+consumidorFinal+" utilizacion: "+utilizacion+" recientesAperturas: "+recientesAperturas);
		return ScoringDictamen;
	}
	
	
	public String obtenerEvaluacionFinalVariablesRiesgoTitularFormaliza(Long idProsOper,String rol, Long idPersona, ScoringForm forma) throws FinanMadridException{
		String consultasBc = obtenerVariablesDeRiesgoConsultasBcTitularFormaliza(idProsOper,rol,idPersona,forma);
		String consumidorFinal= obtenerVariablesDeRiesgoConsumidorFinalTitularFormaliza(idProsOper,rol,idPersona,forma);
		String utilizacion = obtenerVariablesDeRiesgoUtilizacionLrTitularFormaliza(idProsOper,rol,idPersona,forma);
		String recientesAperturas= obtenerVariablesCuentasRecientesAperturaTitularFormaliza(idProsOper,rol,idPersona,forma);
		String ScoringDictamen = "";

		if(
				consultasBc.equals("Perfil_Bueno") &&
				consumidorFinal.equals("Perfil_Bueno") &&
				utilizacion.equals("Perfil_Bueno") &&
				recientesAperturas.equals("Perfil_Bueno")){
			
					ScoringDictamen = "Perfil_Bueno";
		}else if(
				consultasBc.equals("Perfil_Riesgoso") ||
				consumidorFinal.equals("Perfil_Riesgoso") ||
				utilizacion.equals("Perfil_Riesgoso") ||
				recientesAperturas.equals("Perfil_Riesgoso")){
			
					ScoringDictamen = "Perfil_Riesgoso";
		}else if(
				consultasBc.equals("Perfil_Medio") &&
				consumidorFinal.equals("Perfil_Bueno") &&
				utilizacion.equals("Perfil_Bueno") &&
				recientesAperturas.equals("Perfil_Bueno")){
			
					ScoringDictamen = "Perfil_Medio";
		}else if(
				consultasBc.equals("Perfil_Bueno") &&
				consumidorFinal.equals("Perfil_Medio") &&
				utilizacion.equals("Perfil_Bueno") &&
				recientesAperturas.equals("Perfil_Bueno")){
			
					ScoringDictamen = "Perfil_Medio";
		}else if(
				consultasBc.equals("Perfil_Bueno") &&
				consumidorFinal.equals("Perfil_Bueno") &&
				utilizacion.equals("Perfil_Medio") &&
				recientesAperturas.equals("Perfil_Bueno")){
			
					ScoringDictamen = "Perfil_Medio";
		}else if(
				consultasBc.equals("Perfil_Bueno") &&
				consumidorFinal.equals("Perfil_Bueno") &&
				utilizacion.equals("Perfil_Bueno") &&
				recientesAperturas.equals("Perfil_Medio")){
			
					ScoringDictamen = "Perfil_Medio";
			
		}else if(
				consultasBc.equals("Perfil_Bueno") &&
				consumidorFinal.equals("Perfil_Bueno") &&
				utilizacion.equals("Perfil_Medio") &&
				recientesAperturas.equals("Perfil_Medio")){
			
					ScoringDictamen = "Perfil_Medio";
			
		}else if(
				consultasBc.equals("Perfil_Medio") &&
				consumidorFinal.equals("Perfil_Medio") &&
				utilizacion.equals("Perfil_Bueno") &&
				recientesAperturas.equals("Perfil_Bueno")){
			
					ScoringDictamen = "Perfil_Medio";
			
		}else if(
				consultasBc.equals("Perfil_Bueno") &&
				consumidorFinal.equals("Perfil_Medio") &&
				utilizacion.equals("Perfil_Medio") &&
				recientesAperturas.equals("Perfil_Medio")){
			
					ScoringDictamen = "Perfil_Medio";
			
		}else if(
				consultasBc.equals("Perfil_Medio") &&
				consumidorFinal.equals("Perfil_Medio") &&
				utilizacion.equals("Perfil_Medio") &&
				recientesAperturas.equals("Perfil_Medio")){
			
					ScoringDictamen = "Perfil_Medio";
			
		}else if(
				consultasBc.equals("Perfil_Medio") &&
				consumidorFinal.equals("Perfil_Medio") &&
				utilizacion.equals("Perfil_Medio") &&
				recientesAperturas.equals("Perfil_Bueno")){
			
					ScoringDictamen = "Perfil_Medio";
		}else if(
				consultasBc.equals("Perfil_Medio") &&
				consumidorFinal.equals("Perfil_Bueno") &&
				utilizacion.equals("Perfil_Medio") &&
				recientesAperturas.equals("Perfil_Bueno")){
			
					ScoringDictamen = "Perfil_Medio";
		}else if(
				consultasBc.equals("Perfil_Medio") &&
				consumidorFinal.equals("Perfil_Medio") &&
				utilizacion.equals("Perfil_Bueno") &&
				recientesAperturas.equals("Perfil_Medio")){
			
					ScoringDictamen = "Perfil_Medio";
		}else if(
				consultasBc.equals("Perfil_Medio") &&
				consumidorFinal.equals("Perfil_Medio") &&
				utilizacion.equals("Perfil_Medio") &&
				recientesAperturas.equals("Perfil_Bueno")){
			
					ScoringDictamen = "Perfil_Medio";
		}else if(
				consultasBc.equals("Perfil_Bueno") &&
				consumidorFinal.equals("Perfil_Medio") &&
				utilizacion.equals("Perfil_Bueno") &&
				recientesAperturas.equals("Perfil_Medio")){
			
					ScoringDictamen = "Perfil_Medio";
		}else if(
				consultasBc.equals("Perfil_Bueno") &&
				consumidorFinal.equals("Perfil_Medio") &&
				utilizacion.equals("Perfil_Medio") &&
				recientesAperturas.equals("Perfil_Bueno")){
			
					ScoringDictamen = "Perfil_Medio";
		}
		
		System.out.println("consultasBc: "+consultasBc+" consumidorFinal: "+consumidorFinal+" utilizacion: "+utilizacion+" recientesAperturas: "+recientesAperturas);
		return ScoringDictamen;
	}
	
	public String obtenerEvaluacionFinalVariablesRiesgoTitularFormalizador (Long idProsOper,String rol, Long idPersona, ScoringForm forma) throws FinanMadridException{
		//Long puntosScore = SiafaConstantes.CERO_LONG;
		String consultasBc = obtenerVariablesDeRiesgoConsultasBcTitular(idProsOper,rol,idPersona,forma);
		String consumidorFinal= obtenerVariablesDeRiesgoConsumidorFinalTitular(idProsOper,rol,idPersona,forma);
		String utilizacion = obtenerVariablesDeRiesgoUtilizacionLrTitular(idProsOper,rol,idPersona,forma);
		String recientesAperturas= obtenerVariablesCuentasRecientesAperturaTitular(idProsOper,rol,idPersona,forma);
		String ScoringDictamen = "";

		if(
				consultasBc.equals("Perfil_Bueno") &&
				consumidorFinal.equals("Perfil_Bueno") &&
				utilizacion.equals("Perfil_Bueno") &&
				recientesAperturas.equals("Perfil_Bueno")){
			
					ScoringDictamen = "Perfil_Bueno";
		}else if(
				consultasBc.equals("Perfil_Riesgoso") ||
				consumidorFinal.equals("Perfil_Riesgoso") ||
				utilizacion.equals("Perfil_Riesgoso") ||
				recientesAperturas.equals("Perfil_Riesgoso")){
			
					ScoringDictamen = "Perfil_Riesgoso";
		}else if(
				consultasBc.equals("Perfil_Medio") &&
				consumidorFinal.equals("Perfil_Bueno") &&
				utilizacion.equals("Perfil_Bueno") &&
				recientesAperturas.equals("Perfil_Bueno")){
			
					ScoringDictamen = "Perfil_Medio";
		}else if(
				consultasBc.equals("Perfil_Bueno") &&
				consumidorFinal.equals("Perfil_Medio") &&
				utilizacion.equals("Perfil_Bueno") &&
				recientesAperturas.equals("Perfil_Bueno")){
			
					ScoringDictamen = "Perfil_Medio";
		}else if(
				consultasBc.equals("Perfil_Bueno") &&
				consumidorFinal.equals("Perfil_Bueno") &&
				utilizacion.equals("Perfil_Medio") &&
				recientesAperturas.equals("Perfil_Bueno")){
			
					ScoringDictamen = "Perfil_Medio";
		}else if(
				consultasBc.equals("Perfil_Bueno") &&
				consumidorFinal.equals("Perfil_Bueno") &&
				utilizacion.equals("Perfil_Bueno") &&
				recientesAperturas.equals("Perfil_Medio")){
			
					ScoringDictamen = "Perfil_Medio";
			
		}else if(
				consultasBc.equals("Perfil_Bueno") &&
				consumidorFinal.equals("Perfil_Bueno") &&
				utilizacion.equals("Perfil_Medio") &&
				recientesAperturas.equals("Perfil_Medio")){
			
					ScoringDictamen = "Perfil_Medio";
			
		}else if(
				consultasBc.equals("Perfil_Medio") &&
				consumidorFinal.equals("Perfil_Medio") &&
				utilizacion.equals("Perfil_Bueno") &&
				recientesAperturas.equals("Perfil_Bueno")){
			
					ScoringDictamen = "Perfil_Medio";
			
		}else if(
				consultasBc.equals("Perfil_Bueno") &&
				consumidorFinal.equals("Perfil_Medio") &&
				utilizacion.equals("Perfil_Medio") &&
				recientesAperturas.equals("Perfil_Medio")){
			
					ScoringDictamen = "Perfil_Medio";
			
		}else if(
				consultasBc.equals("Perfil_Medio") &&
				consumidorFinal.equals("Perfil_Medio") &&
				utilizacion.equals("Perfil_Medio") &&
				recientesAperturas.equals("Perfil_Medio")){
			
					ScoringDictamen = "Perfil_Medio";
			
		}else if(
				consultasBc.equals("Perfil_Medio") &&
				consumidorFinal.equals("Perfil_Medio") &&
				utilizacion.equals("Perfil_Medio") &&
				recientesAperturas.equals("Perfil_Bueno")){
			
					ScoringDictamen = "Perfil_Medio";
		}else if(
				consultasBc.equals("Perfil_Medio") &&
				consumidorFinal.equals("Perfil_Bueno") &&
				utilizacion.equals("Perfil_Medio") &&
				recientesAperturas.equals("Perfil_Bueno")){
			
					ScoringDictamen = "Perfil_Medio";
		}else if(
				consultasBc.equals("Perfil_Medio") &&
				consumidorFinal.equals("Perfil_Medio") &&
				utilizacion.equals("Perfil_Bueno") &&
				recientesAperturas.equals("Perfil_Medio")){
			
					ScoringDictamen = "Perfil_Medio";
		}else if(
				consultasBc.equals("Perfil_Medio") &&
				consumidorFinal.equals("Perfil_Medio") &&
				utilizacion.equals("Perfil_Medio") &&
				recientesAperturas.equals("Perfil_Bueno")){
			
					ScoringDictamen = "Perfil_Medio";
		}else if(
				consultasBc.equals("Perfil_Bueno") &&
				consumidorFinal.equals("Perfil_Medio") &&
				utilizacion.equals("Perfil_Bueno") &&
				recientesAperturas.equals("Perfil_Medio")){
			
					ScoringDictamen = "Perfil_Medio";
		}else if(
				consultasBc.equals("Perfil_Bueno") &&
				consumidorFinal.equals("Perfil_Medio") &&
				utilizacion.equals("Perfil_Medio") &&
				recientesAperturas.equals("Perfil_Bueno")){
			
					ScoringDictamen = "Perfil_Medio";
		}
		
		System.out.println("consultasBc: "+consultasBc+" consumidorFinal: "+consumidorFinal+" utilizacion: "+utilizacion+" recientesAperturas: "+recientesAperturas);
		return ScoringDictamen;
	}
	
	public void guardarControlScoringSubprime(Long idProsOper, TipoScoring tipoScoring) throws FinanMadridException{
		FmatFtControlScoring fmatFtControlScoringNuevo = new FmatFtControlScoring();
		fmatFtControlScoringNuevo.setFecha(new Date());
		fmatFtControlScoringNuevo.setFmatFtCatTipoScoring(new FmatFtCatTipoScoring(tipoScoring.getClave()));
		fmatFtControlScoringNuevo.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
		guardar(fmatFtControlScoringNuevo);
	}
	
	public Long obtenerObligadoSolidario(Long idProsOper, ScoringForm forma) throws FinanMadridException{
		
		Long puntosAval = 119L;
		String aval = "NO";
		List<VwConsultaAvales> vwAvalesProspectoList = (List<VwConsultaAvales>) findByProperties(VwConsultaAvales.class 
				, "id.idProsOper = ? and id.statusActivo = 'S' order by id.idPersona asc  ",idProsOper);
		if(!vwAvalesProspectoList.isEmpty()) {
			puntosAval = 160L;
			aval = "SI";
		}
		
		if("".equals(forma.getEngancheVariable())){	
		
				FmatFtScoringTripartito fmatFtScoringTripartitoInicial = (FmatFtScoringTripartito) findUniqueByProperties(FmatFtScoringTripartito.class, "prospectoOperaciones.idProsOper = ?  ", idProsOper);
				if(fmatFtScoringTripartitoInicial!= null){
					fmatFtScoringTripartitoInicial.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));

					if("20240109".equals(forma.getDeterminaTipoCiScore())) {
						fmatFtScoringTripartitoInicial.setFecha(new Date());
					}
					
					fmatFtScoringTripartitoInicial.setAval(aval);;
					fmatFtScoringTripartitoInicial.setAvalPuntos(puntosAval);
					guardar(fmatFtScoringTripartitoInicial);
				}
		}
		
		System.out.println("obtenerObligadoSolidario edad: "+aval+"puntosAval: "+puntosAval);
		return puntosAval;
	}
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	public void setIndicadoresFinancierosManejador(IndicadoresFinancierosService indicadoresFinancierosManejador) {
		this.indicadoresFinancierosManejador = indicadoresFinancierosManejador;
	}


	public void setBuroCreditoManejador(BuroCreditoService buroCreditoManejador) {
		this.buroCreditoManejador = buroCreditoManejador;
	}

}
