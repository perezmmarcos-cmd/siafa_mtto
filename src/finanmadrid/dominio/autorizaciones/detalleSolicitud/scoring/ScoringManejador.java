package finanmadrid.dominio.autorizaciones.detalleSolicitud.scoring;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.w3c.dom.Node;

import ais.reactivo.autos.Scoring;
import finanmadrid.comun.dominio.Str;
import finanmadrid.comun.dominio.buroCredito.BuroCreditoService;
import finanmadrid.comun.dominio.buroCredito.ParserRespuesta;
import finanmadrid.comun.dominio.buroCredito.autenticacion.elementosRespuesta.CuentasVO;
import finanmadrid.comun.dominio.buroCredito.autenticacion.elementosRespuesta.RespuestaReporteVO;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.AutorizacionesConstantes;
import finanmadrid.constantes.AutorizacionesConstantes.CveDatoBuro;
import finanmadrid.constantes.AutorizacionesConstantes.Dictamen;
import finanmadrid.constantes.AutorizacionesConstantes.DictamenBalanceCaja;
import finanmadrid.constantes.AutorizacionesConstantes.TipoCalculadoraSubprime;
import finanmadrid.constantes.AutorizacionesConstantes.TipoOperacionSubprime;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.Parentesco;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.catalogos.IndicadoresFinancierosManejador.IndicadorFinanciero;
import finanmadrid.dominio.catalogos.IndicadoresFinancierosService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.credito.ConsultaValorBuroCalculaSubprimeDosSqlFilter;
import finanmadrid.persistencia.filters.credito.ConsultaValorBuroCalculaSubprimeUnoSqlFilter;
import finanmadrid.persistencia.filters.credito.ConteoOperacionesSubprimeSqlFilter;
import finanmadrid.persistencia.filters.operaciones.OperacionesSqlFilter;
import finanmadrid.persistencia.filters.operaciones.estadisticas.IncidenciasEnOperacionesSqlFilter;
import finanmadrid.persistencia.filters.solicitud.solicitantes.SolicitantesFisicosSqlFilter;
import finanmadrid.persistencia.pojo.Base100Buro;
import finanmadrid.persistencia.pojo.CDictamenburo;
import finanmadrid.persistencia.pojo.CatDictamen;
import finanmadrid.persistencia.pojo.CatDictamenBalanceCaja;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.Cotizaciones;
import finanmadrid.persistencia.pojo.Domicilios;
import finanmadrid.persistencia.pojo.Empleos;
import finanmadrid.persistencia.pojo.Fisicas;
import finanmadrid.persistencia.pojo.FmatFtEleccionEngancheSubprime;
import finanmadrid.persistencia.pojo.FmatFtScoringTripartito;
import finanmadrid.persistencia.pojo.FmatfTRelScoringIFinanci;
import finanmadrid.persistencia.pojo.FmatfTSbSolicitante;
import finanmadrid.persistencia.pojo.FmatfTSbSolicitud;
import finanmadrid.persistencia.pojo.FmatfTScoringDictamenConf;
import finanmadrid.persistencia.pojo.Fronteras;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ScoringOperacion;
import finanmadrid.persistencia.pojo.ScoringPerfil;
import finanmadrid.persistencia.pojo.ScoringReglas;
import finanmadrid.persistencia.pojo.SqlCalculadoraSubprime;
import finanmadrid.persistencia.pojo.SqlConteoSubprime;
import finanmadrid.persistencia.pojo.SqlIndicadorFinancieroCotizacion;
import finanmadrid.persistencia.pojo.ValorDatoBuro;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.pojo.VwConsultaAvales;
import finanmadrid.persistencia.pojo.VwMontoFinanciado;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;
import finanmadrid.persistencia.pojo.VwSolicitanteFisico;
import finanmadrid.persistencia.pojo.VwSolicitud;
import finanmadrid.persistencia.servicios.FilterService;
import finanmadrid.persistencia.storeProcedure.autorizaciones.ScoringSPCaller;
import finanmadrid.util.Tool;
import finanmadrid.util.xml.BuildXml;
import finanmadrid.util.xml.ParserXml;
import finanmadrid.util.xml.ScoreXml;
import finanmadrid.util.xml.nodes.AutoXml;
import finanmadrid.util.xml.nodes.PerfilXml;
import finanmadrid.util.xml.nodes.PoliticaNoRevolvingXml;
import finanmadrid.util.xml.nodes.PropuestaXml;
import hildebrando.framework.util.FechaUtil;

/**
 * 
 * 
 * @author amarroqu
 */
@SuppressWarnings("unchecked")
public class ScoringManejador extends SiafaManejador implements ScoringService {
	private static final Log log = LogFactory.getLog(ScoringManejador.class);

	private FilterService filterService;
	private IndicadoresFinancierosService indicadoresFinancierosManejador;
	private BuroCreditoService buroCreditoManejador;
	private NvoScoringService nvoScoringManejador;

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.autorizaciones.detalleSolicitud.scoring.ScoringService#consultarScoring(java.lang.Long)
	 */
	@Override
	public ScoringOperacion consultarScoring(final Long idProsOper) throws FinanMadridException {
		log.debug("Consultando scoring buro");
		try {
			return (ScoringOperacion) findUniqueByProperty("prospectoOperaciones.idProsOper", idProsOper, ScoringOperacion.class);	
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error al consultar scorig");
		}
	}

	
	/*
	 * .(non-Javadoc)
	 * @see finanmadrid.dominio.autorizaciones.detalleSolicitud.scoring.ScoringService#ejecutarScoring(java.lang.Long)
	 */
	@Override
	public void calificarScoring(final Long idProsOper) throws ValidationException, FinanMadridException {
		log.debug("Ejecutando calculo de Scoring para la solicitud " + idProsOper + "...");
		try {
			ejecutarExtraccionScoringBuro(idProsOper);			
			ejecutarScoringBuro(idProsOper);
			ejecutarScoringOperacional(idProsOper);
		} catch (ValidationException e) {
			throw e;
		} catch (FinanMadridException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "notificacion.general", "Scoring Buro se ejecuto con errores, favor de reportar a soporte técnico.");
		}
	}
	
	
	
	/**
	 * 
	 * @param idProsOper
	 * @throws ValidationException
	 * @throws FinanMadridException
	 */
	public void ejecutarScoringBuro(final Long idProsOper) throws ValidationException, FinanMadridException {
		log.debug("Ejecutando scoring Buro de Crédito para la solicitud " + idProsOper + "...");
		try {
			List<ValorDatoBuro> valorList = (List<ValorDatoBuro>) findByProperty("prospectoOperaciones.idProsOper", idProsOper, ValorDatoBuro.class);
			if (!valorList.isEmpty()) {
				ScoringSPCaller scoringSPCaller = new ScoringSPCaller(idProsOper, 0l);			
				ejecutarSP(scoringSPCaller);
				if (!scoringSPCaller.isOutEvaluacion()) {
					System.out.println("Error al ejecutar el sp \"envsolpersona\"" + scoringSPCaller.getOutException());
					throw new FinanMadridException("error.general", "Error \"" + scoringSPCaller.getOutException() + "\" el ejecutar scoring buro de la solicitud.");
				}
			}
			
		} catch (FinanMadridException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "notificacion.general", "Scoring Buro se ejecuto con errores, favor de reportar a soporte técnico.");
		}
	}

	/**
	 * 
	 * @param idProsOper
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	public void ejecutarScoringOperacional(final Long idProsOper) throws FinanMadridException, ValidationException {
		log.debug("Ejecutando Scoring Operacional de la solicitud " + idProsOper + "...");
		try {
			
			SolicitantesFisicosSqlFilter solicitantesSqlFilter = new SolicitantesFisicosSqlFilter(idProsOper, Rol.TITULAR.getIdLong(), Rol.AVAL.getIdLong());
			List<VwSolicitanteFisico> solicitantesList = (List<VwSolicitanteFisico>) filterService.findBySqlFilter(solicitantesSqlFilter);

			VwSolicitud solicitud = (VwSolicitud) findById(idProsOper, VwSolicitud.class);
			BuildXml buildXml = construirXmlParaScoringOperacional(solicitud, solicitantesList);
			String xmlParam = buildXml.print();
			log.info(xmlParam);
			Scoring score = new Scoring(xmlParam);
			String xmlResult = score.scoreXml();
			log.info(xmlResult);
			buildXml.mkXML(xmlResult);
			

			List<ScoringPerfil> perfilAnteriores = (List<ScoringPerfil>) findByProperty("scoringOperacion.prospectoOperaciones.idProsOper", idProsOper, ScoringPerfil.class);
			for (ScoringPerfil scoringPerfil : perfilAnteriores) {
				for (ScoringReglas scoringReglas : scoringPerfil.getScoringReglases()) {
					eliminar(scoringReglas);
				}
				for (FmatfTRelScoringIFinanci relScoringIFinanci : scoringPerfil.getRelScoringIFinancies()) {
					eliminar(relScoringIFinanci);
				}
				scoringPerfil.setScoringReglases(null);
				scoringPerfil.setRelScoringIFinancies(null);
				eliminar(scoringPerfil);
			}
			
			
			ScoringOperacion scoringOperacion = construirScoringOperacion(solicitud, buildXml);
			scoringOperacion.setScoringPerfils(construirScoringPerfil(scoringOperacion, solicitantesList, buildXml));
			evaluarScoringOperacion(scoringOperacion);
			
			guardar(scoringOperacion);
			for (ScoringPerfil scoringPerfil : scoringOperacion.getScoringPerfils()) {
				scoringPerfil.setScoringOperacion(scoringOperacion);
				guardar(scoringPerfil);
				
				for (ScoringReglas scoringReglas : scoringPerfil.getScoringReglases()) {
					scoringReglas.setScoringPerfil(scoringPerfil);
					guardar(scoringReglas);
				}
				
				for (FmatfTRelScoringIFinanci relScoringIFinanci : scoringPerfil.getRelScoringIFinancies()) {
					relScoringIFinanci.getId().setIdScoringPerfil(scoringPerfil.getIdScoringPerfil());
					guardar(relScoringIFinanci);
				}
			}
			
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			log.error("Error al ejecutar scoring operacional", e);
			throw new FinanMadridException(e, "error.general", "al ejecutar scoring operacional");
		}
	}

	
	/**
	 * 
	 * @param scoringOperacion
	 * @throws FinanMadridException
	 */
	private void evaluarScoringOperacion(ScoringOperacion scoringOperacion) throws FinanMadridException {
		
		Long idDictamenTitular = obtenerDictamenTitular(scoringOperacion.getScoringPerfils());
		Long idDictamenMejorAval = obtenerDictamenMejorAval(scoringOperacion.getScoringPerfils());
		
		CatDictamen dictamenFinal = new CatDictamen(idDictamenTitular);
		
		if (idDictamenMejorAval != null) {
			FmatfTScoringDictamenConf dictamenConf = (FmatfTScoringDictamenConf) findUniqueByProperties(FmatfTScoringDictamenConf.class, "tipoDictamen.cveTipoDictamen = ? and dictamenUno.idDictamen = ? and dictamenDos.idDictamen = ?", 2l, idDictamenTitular, idDictamenMejorAval);
			dictamenFinal = dictamenConf.getDictamenFinal();
		}
		
//		CatDictamen dictamenFinal = reglaCapacidadPagoOperacion(scoringOperacion.getScoringPerfils(), scoringOperacion.getDictamenFinal()); 
//		scoringOperacion.setDictamenFinal(dictamenFinal);
		
		scoringOperacion.setDictamenFinal(dictamenFinal);
	}
	
	
	/**
	 * 
	 * @param perfilesSet
	 * @param dictamen
	 * @return
	 * @throws FinanMadridException
	 */
//	private CatDictamen reglaCapacidadPagoOperacion(Set<ScoringPerfil> perfilesSet, CatDictamen dictamen) throws FinanMadridException {
//		try {
//			boolean regla = false;
//			for (ScoringPerfil scoringPerfil : perfilesSet) {
//				
//				if (ReglasElicitadas.CAPACIDAD_PAGO.getParametro().compareTo(scoringPerfil.getCapacidadPago()) < 0) {
//					regla = true;
//					break;
//				}
//			}
//			
//			if (!regla){
//				dictamen = (CatDictamen) findById(Dictamen.RECHAZO.getValue(), CatDictamen.class);
//			}
//			return dictamen; 
//		} catch (Exception e) {
//			e.printStackTrace();
//			throw new FinanMadridException("error.general","al evaluar la capacidad de pago");
//		}
//	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.autorizaciones.detalleSolicitud.scoring.ScoringService#ejecutarExtraccionScoringBuro(java.lang.Long)
	 */
	@Override
	public void ejecutarExtraccionScoringBuro(Long idProsOper) throws ValidationException, FinanMadridException {
		try {
			SolicitantesFisicosSqlFilter solicitantesSqlFilter = new SolicitantesFisicosSqlFilter(idProsOper, Rol.TITULAR.getIdLong(), Rol.AVAL.getIdLong());
			List<VwSolicitanteFisico> solicitantesList = (List<VwSolicitanteFisico>) filterService.findBySqlFilter(solicitantesSqlFilter);
			List<ValorDatoBuro> valorDatoBuroList = estructurarDatosBuroDeCredito(idProsOper, solicitantesList);
				
			List<ValorDatoBuro> valorList = (List<ValorDatoBuro>) findByProperty("prospectoOperaciones.idProsOper", idProsOper, ValorDatoBuro.class);
			for (ValorDatoBuro valorDatoBuro : valorList) {
				eliminar(valorDatoBuro);
			}
			
			List<Base100Buro> base100BuroList = (List<Base100Buro>) findByProperty("id.idProsOper", idProsOper, Base100Buro.class);
			for (Base100Buro base100Buro : base100BuroList) {
				eliminar(base100Buro);
			}

			List<FmatfTSbSolicitud> scoringBuroList = (List<FmatfTSbSolicitud>) findByProperty("prospectoOperaciones.idProsOper", idProsOper, FmatfTSbSolicitud.class);
			for (FmatfTSbSolicitud scoringBuro : scoringBuroList) {
				List<FmatfTSbSolicitante> sbSolicitantesList = (List<FmatfTSbSolicitante>) findByProperty("fmatfTSbSolicitud.prospectoOperaciones.idProsOper", idProsOper, FmatfTSbSolicitante.class);
				for (FmatfTSbSolicitante sbSolicitante : sbSolicitantesList) {
					eliminar(sbSolicitante);
				}
				eliminar(scoringBuro);
			}
			
			for (ValorDatoBuro valorDatoBuro : valorDatoBuroList) {
				//System.out.println("sol:"+valorDatoBuro.getProspectoOperaciones().getIdProsOper() + " | " + valorDatoBuro.getFisicas().getIdPersona()+ " | " + valorDatoBuro.getIdCredito()+ " | " + valorDatoBuro.getCveDatoBuro()+ " | " + valorDatoBuro.getValor());
				guardar(valorDatoBuro);
			}
			
			validarCotizacionIdicadoresFianacieros(idProsOper,IndicadorFinanciero.UDI);
			validarCotizacionIdicadoresFianacieros(idProsOper,IndicadorFinanciero.DOLAR_EUA);
				
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			log.error("Error al guardar ValorDatoBuro en la solicitud:" + idProsOper, e);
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
	
	private void guardarCotizacionIdicadoresFianacieros(ScoringPerfil scoringPerfil, IndicadorFinanciero iFinanciero) throws ValidationException, FinanMadridException {
		try {
		
			List<ValorDatoBuro> datoBuroUDIList = (List<ValorDatoBuro>) findByProperties(ValorDatoBuro.class, "prospectoOperaciones.idProsOper = ? and cveDatoBuro = ? and valor = ?", scoringPerfil.getScoringOperacion().getProspectoOperaciones().getIdProsOper(),CveDatoBuro.TIPO_MONEDA.getClave(),iFinanciero.getTiposMonedaBuro().getSimbolos());
			
			SqlIndicadorFinancieroCotizacion indicador = indicadoresFinancierosManejador.consultarMercadoFinancieroHoy(iFinanciero.getId());		
			if (!datoBuroUDIList.isEmpty() && indicador != null) {
				scoringPerfil.getRelScoringIFinancies().add(new FmatfTRelScoringIFinanci(scoringPerfil.getIdScoringPerfil(), indicador.getIdCotizacion()));
			}

		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al guardar relacion cotizacion de indicadores Financieros y scoring");
		}
	}
	
	/**
	 * 
	 * @param solicitud
	 * @param build
	 * @return
	 */
	private ScoringOperacion construirScoringOperacion(VwSolicitud solicitud, BuildXml build) throws FinanMadridException {
		
		ScoringOperacion scoringOperacion = (ScoringOperacion) findUniqueByProperty("prospectoOperaciones.idProsOper", solicitud.getProspectoOperacion().getIdProsOper(), ScoringOperacion.class);
		if (scoringOperacion == null) {
			scoringOperacion = new ScoringOperacion();
			scoringOperacion.setProspectoOperaciones(solicitud.getProspectoOperacion());
		}
		
		ParserXml parser = new ParserXml();
		Node node = parser.findTarget(build.getDoc(), "EvaluacionPropuesta");
		
		scoringOperacion.setMejorTitular(new Fisicas(Tool.mkLong(parser.findValue(node, "MejorTitularID"))));
		scoringOperacion.setMejorTitularIndex(Tool.mkByte(parser.findValue(node, "MejorTitular")));

		Long idAval = Tool.mkLong(parser.findValue(node, "MejorAvalistaID"));
		if (idAval != null  && idAval > 0) {
			scoringOperacion.setMejorAvalista(new Fisicas(idAval));
		}
		scoringOperacion.setMejorAvalistaIndex(Tool.mkByte(parser.findValue(node, "MejorAvalista")));
		scoringOperacion.setTipoPrescriptor(Tool.mkDouble(parser.findValue(node, "TipoPrescriptor")));
		scoringOperacion.setEstadoDestinoPrestamo(Tool.mkDouble(parser.findValue(node, "EstadoDestinoPrestamo")));
		scoringOperacion.setAntiguedadVehiculoFinPlazo(Tool.mkDouble(parser.findValue(node, "AntiguedadVehiculoFinPlazo")));
		scoringOperacion.setRatioFinanciacion(Tool.mkDouble(parser.findValue(node, "RatioFinanciacion")));
		scoringOperacion.setPuntosOperacion(Tool.mkDouble(parser.findValue(node, "PuntosOperacion")));
		scoringOperacion.setProbabilidadFinal(Tool.mkDouble(parser.findValue(node, "ProbabilidadFinal")));
		
		Long idDictamen = Tool.mkLong(parser.findValue(node, "DictamenFinalAntesDeBuro"));
		if (idDictamen != null) {
			scoringOperacion.setDictamenAntesDeBuro((CatDictamen) findById(idDictamen, CatDictamen.class));
		}

		scoringOperacion.setAvalistaUtil(parser.findValue(node, "AvalistaUtil"));

		Long idDictamenBuro = Parser.mkLong(parser.findValue(node, "DictamenBuroCredito"));
		if (idDictamenBuro != null) {
			scoringOperacion.setDictamenBuroCredito((CDictamenburo) findById(idDictamenBuro, CDictamenburo.class));
		} else {
			scoringOperacion.setDictamenBuroCredito((CDictamenburo) findById(2L, CDictamenburo.class));
		}
//		Long idDictamenFinal = Tool.mkLong(parser.findValue(node, "DictamenFinal"));
		
//		Long idDictamenTitular = obtenerDictamenTitular(scoringOperacion.getScoringPerfils());
//		Long idDictamenMejorAval = obtenerDictamenMejorAval(scoringOperacion.getScoringPerfils());
//		
//		CatDictamen dictamenFinal = new CatDictamen(idDictamenTitular);
//		
//		if (idDictamenMejorAval != null) {
//			FmatfTScoringDictamenConf dictamenConf = (FmatfTScoringDictamenConf) findUniqueByProperties(FmatfTScoringDictamenConf.class, "tipoDictamen.cveTipoDictamen = ? and dictamenUno.idDictamen = ? and dictamenDos.idDictamen = ?", 2l, idDictamenTitular, idDictamenMejorAval);
//			dictamenFinal = dictamenConf.getDictamenFinal();
//		}
//		
//		scoringOperacion.setDictamenFinal(dictamenFinal);
		return scoringOperacion;
	}

	private Long obtenerDictamenTitular(Set<ScoringPerfil> perfilesSet) {
		CatDictamen dictamen = new CatDictamen();
		for (ScoringPerfil scoringPerfil : perfilesSet) {
			if (Rol.TITULAR.getIdLong().equals(scoringPerfil.getRol().getIdRol())){
				dictamen = scoringPerfil.getDictamenFinal();
				break;
			}
		}
		return dictamen.getIdDictamen();
	}
	
	private Long obtenerDictamenMejorAval(Set<ScoringPerfil> perfilesSet) {
		CatDictamen mejorDictamen = new CatDictamen();
		Long idMejorDictamen = 9L;
		for (ScoringPerfil scoringPerfil : perfilesSet) {
			if (Rol.AVAL.getIdLong().equals(scoringPerfil.getRol().getIdRol())) {
				if (idMejorDictamen >= scoringPerfil.getDictamenFinal().getIdDictamen()) {
					idMejorDictamen = scoringPerfil.getDictamenFinal().getIdDictamen();
					mejorDictamen = scoringPerfil.getDictamenFinal();
				}
			}
		}
		return mejorDictamen.getIdDictamen();
	}
	
	/**
	 * 
	 * @param scoringOperacion
	 * @param solicitantesList
	 * @param build
	 * @return
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	private Set<ScoringPerfil> construirScoringPerfil(final ScoringOperacion scoringOperacion, final List<VwSolicitanteFisico> solicitantesList, BuildXml build) throws FinanMadridException,ValidationException {
		log.debug("Construyendo scoring de los solicitantes...");
		Set<ScoringPerfil> scoringPerfilList = new HashSet<ScoringPerfil>();
		try {
			ParserXml parser = new ParserXml();
			Node node = parser.findTarget(build.getDoc(), "Perfiles");
			for (VwSolicitanteFisico vwSolicitanteFisico : solicitantesList) {
				
				ScoringPerfil scoringPerfil = new ScoringPerfil();
				scoringPerfil.setScoringOperacion(scoringOperacion);
				scoringPerfil.setSolicitante(vwSolicitanteFisico.getId().getFisica());
				scoringPerfil.setRol(vwSolicitanteFisico.getId().getRol());
				
				Node perfilNd = parser.findValueAtt(node, "IDName", "Perfil", vwSolicitanteFisico.getId().getFisica().getIdPersona().toString());
				scoringPerfil.setEdad(Tool.mkDouble(parser.findValue(perfilNd, "Edad")));
				scoringPerfil.setEstadoCivil(Tool.mkDouble(parser.findValue(perfilNd, "EstadoCivil")));
				scoringPerfil.setSituacionViviendaActual(Tool.mkDouble(parser.findValue(perfilNd, "SituacionViviendaActual")));
				scoringPerfil.setSituacionLaboral(Tool.mkDouble(parser.findValue(perfilNd, "SituacionLaboral")));
				scoringPerfil.setAntiguedadEmpleo(Tool.mkDouble(parser.findValue(perfilNd, "AntiguedadEmpleo")));
				scoringPerfil.setSituacionProfesion(Tool.mkDouble(parser.findValue(perfilNd, "SituacionProfesion")));
				scoringPerfil.setActividadEconomica(Tool.mkDouble(parser.findValue(perfilNd, "ActividadEconomica")));
				scoringPerfil.setRatioCobertura(Tool.mkDouble(parser.findValue(perfilNd, "RatioCobertura")));
				scoringPerfil.setProbabilidadPerfil(Tool.mkDouble(parser.findValue(perfilNd, "ProbabilidadPerfil")));
				scoringPerfil.setPuntosPerfil(Tool.mkDouble(parser.findValue(perfilNd, "PuntosPerfil")));
				scoringPerfil.setScoringReglases(construirReglas(scoringPerfil, perfilNd));
				scoringPerfil.setBalanceCaja(Tool.mkDouble(parser.findValue(perfilNd, "BalanceCaja")));
				
				Long idDictamen = Tool.mkLong(parser.findValue(perfilNd, "DictamenPerfil"));
				if (idDictamen != null) {
					scoringPerfil.setDictamenPerfil((CatDictamen) findById(idDictamen, CatDictamen.class));
				}

				Long idDictamenBalanceCaja = Tool.mkLong(parser.findValue(perfilNd, "DictamenBalanceCaja"));
				if (idDictamenBalanceCaja != null) {
					scoringPerfil.setDictamenBalanceCaja((CatDictamenBalanceCaja) findById(idDictamenBalanceCaja, CatDictamenBalanceCaja.class));
				}
				
				Long idDictamenBuro = Tool.mkLong(parser.findValue(perfilNd, "DictamenBuroCredito"));
				if (idDictamenBuro != null) {
					scoringPerfil.setDictamenBuroCredito((CDictamenburo) findById(idDictamenBuro, CDictamenburo.class));
				} else {
					scoringPerfil.setDictamenBuroCredito((CDictamenburo) findById(2l, CDictamenburo.class));
				}
				
				CatDictamen dictamenAutomatico = calcularDictamenAutomatico(scoringPerfil.getDictamenPerfil(), scoringPerfil.getDictamenBalanceCaja());
				
				scoringPerfil.setDictamenAutomatico(dictamenAutomatico);
				
				reglaCapacidadPagoPerfil(scoringOperacion, vwSolicitanteFisico, scoringPerfil, dictamenAutomatico);
				
				guardarCotizacionIdicadoresFianacieros(scoringPerfil,IndicadorFinanciero.DOLAR_EUA);
				guardarCotizacionIdicadoresFianacieros(scoringPerfil,IndicadorFinanciero.UDI);
												
				FmatfTScoringDictamenConf dictamenFinal = (FmatfTScoringDictamenConf) findUniqueByProperties(FmatfTScoringDictamenConf.class, "tipoDictamen.cveTipoDictamen = ? and dictamenUno.idDictamen = ? and dictamenDos.idDictamen = ?", 1l, dictamenAutomatico.getIdDictamen(), scoringPerfil.getDictamenBuroCredito().getCatDictamen().getIdDictamen());
				scoringPerfil.setDictamenFinal(dictamenFinal.getDictamenFinal());
				
				scoringPerfilList.add(scoringPerfil);
			}
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			log.error("Error al construir scoring de los solicitantes", e);
			throw new FinanMadridException("error.general", "Error al construir scoring del solicitante");
		}
		return scoringPerfilList;
	}
	
	/**
	 * 
	 * @param scoringOperacion
	 * @param vwSolicitanteFisico
	 * @param scoringPerfil
	 * @return
	 * @throws FinanMadridException
	 * @throws ValidationException - Si no se ha capturado el ingreso del solicitante
	 */
	private void reglaCapacidadPagoPerfil(ScoringOperacion scoringOperacion, VwSolicitanteFisico vwSolicitanteFisico, ScoringPerfil scoringPerfil, CatDictamen dictamenPerfil) throws FinanMadridException,ValidationException {
		try {
			
			if (vwSolicitanteFisico.getInfEconomica() == null || (vwSolicitanteFisico.getInfEconomica().getIngresoFijo()+ vwSolicitanteFisico.getInfEconomica().getIngresoBienRaiz()) <= 0){
				throw new ValidationException("error.validacion","no se ha capturado el ingreso del solicitante "+vwSolicitanteFisico.getId().getFisica().getRfc());
			}

			BigDecimal ingresos = new BigDecimal (vwSolicitanteFisico.getInfEconomica().getIngresoFijo() + vwSolicitanteFisico.getInfEconomica().getIngresoBienRaiz());
			scoringPerfil.setIngresos(ingresos.doubleValue());
			
			VwProsVehiculoCotizacion cotizacion = (VwProsVehiculoCotizacion) findById(scoringOperacion.getProspectoOperaciones().getIdProsOper(), VwProsVehiculoCotizacion.class);
			BigDecimal mensualidad = new BigDecimal (cotizacion.getCotizaciones().getMensualidad());					
			scoringOperacion.setMensualidad(mensualidad.doubleValue());
			
			Double compromisosBuro = buroCreditoManejador.consultarMontoCompromisosBuro(scoringOperacion.getProspectoOperaciones().getIdProsOper(), vwSolicitanteFisico.getId().getRol().getIdRol(), vwSolicitanteFisico.getId().getFisica().getIdPersona());
			scoringPerfil.setCompromisosBuro(compromisosBuro);							
			
			BigDecimal capacidadPago = ingresos.subtract(new BigDecimal(compromisosBuro)).divide(mensualidad, 2, RoundingMode.HALF_UP);
			if (BigDecimal.ZERO.compareTo(capacidadPago) > 0) {
				capacidadPago = BigDecimal.ZERO; 
			}
			
			scoringPerfil.setCapacidadPago(capacidadPago.doubleValue());			
			
//			if (new BigDecimal(ReglasElicitadas.CAPACIDAD_PAGO.getParametro()).compareTo(capacidadPago) > 0) {
//				CatDictamen dictamenAntesRegla = dictamenPerfil;	
//				dictamenPerfil = (CatDictamen) findById(Dictamen.RECHAZO.getValue(), CatDictamen.class);
//				ScoringReglas scoringReglaElicitada =  new ScoringReglas(dictamenPerfil, scoringPerfil, dictamenAntesRegla, ReglasElicitadas.CAPACIDAD_PAGO.getClave(), ReglasElicitadas.CAPACIDAD_PAGO.getNombre(), ReglasElicitadas.CAPACIDAD_PAGO.getParametro().toString());
//				scoringPerfil.getScoringReglases().add(scoringReglaElicitada);
//			}
				
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","al evaluar capacidad de pago");
		}
	}

	/**
	 * 
	 * @param scoringPerfil
	 * @param perfilNd
	 * @return
	 * @throws FinanMadridException
	 */
	private Set<ScoringReglas> construirReglas(final ScoringPerfil scoringPerfil, final Node perfilNd) throws FinanMadridException {
		try {
			log.debug("Construyendo regla elicitada...");
			ParserXml parser = new ParserXml();
			Set<ScoringReglas> scoringReglasSet = new HashSet<ScoringReglas>();
			Node reglasNd = parser.findNode(perfilNd, "Reglas");
			for (int i = 0; i < reglasNd.getChildNodes().getLength(); i++) {
				Node reglaNode = reglasNd.getChildNodes().item(i);
				ScoringReglas scoringRegla = new ScoringReglas();
				scoringRegla.setIdRegla(Parser.mkLong(reglaNode.getAttributes().getNamedItem("Id").getNodeValue()));
				scoringRegla.setNombre(reglaNode.getAttributes().getNamedItem("Nombre").getNodeValue());
				scoringRegla.setCatDictamenByDictamenAntesRegla((CatDictamen) findById(Parser.mkLong(reglaNode.getAttributes().getNamedItem("DicAntesRegla").getNodeValue()), CatDictamen.class));
				scoringRegla.setCatDictamenByDictamenDespuesRegla((CatDictamen) findById(Parser.mkLong(reglaNode.getAttributes().getNamedItem("DicDespuesRegla").getNodeValue()), CatDictamen.class));
				scoringRegla.setValor(reglaNode.getFirstChild().getNodeValue());
				scoringReglasSet.add(scoringRegla);
			}
			return scoringReglasSet;
		} catch (Exception e) {
			log.error("Error al construir regla elicitada", e);
			throw new FinanMadridException("error.general", "Error al construir regla elicitada");
		}
	}

	/**
	 * 
	 * @param dictamenPerfil
	 * @param dictamenBalance
	 * @return
	 */
	private CatDictamen calcularDictamenAutomatico(CatDictamen dictamenPerfil, CatDictamenBalanceCaja dictamenBalance) {
		CatDictamen dictamenAutomatico = null;
		if (dictamenPerfil != null && dictamenBalance != null) {
			switch (Dictamen.getDictamenById(dictamenPerfil.getIdDictamen())) {
			case CONCEDER:
				switch (DictamenBalanceCaja.getDictamenById(dictamenBalance.getIdDictamen())) {
				case SUFICIENTE:
					dictamenAutomatico = (CatDictamen) findById(Dictamen.CONCEDER.getValue(), CatDictamen.class);
					break;
				case JUSTA:
					dictamenAutomatico = (CatDictamen) findById(Dictamen.DUDOSO.getValue(), CatDictamen.class);
					break;
				case JUSTA2:
					dictamenAutomatico = (CatDictamen) findById(Dictamen.DUDOSO.getValue(), CatDictamen.class);
					break;
				case INSUFICIENTE:
					dictamenAutomatico = (CatDictamen) findById(Dictamen.RECHAZO.getValue(), CatDictamen.class);
					break;
				}
				break;
			case DUDOSO:
				switch (DictamenBalanceCaja.getDictamenById(dictamenBalance.getIdDictamen())) {
				case SUFICIENTE:
					dictamenAutomatico = (CatDictamen) findById(Dictamen.DUDOSO.getValue(), CatDictamen.class);
					break;
				case JUSTA:
					dictamenAutomatico = (CatDictamen) findById(Dictamen.DUDOSO.getValue(), CatDictamen.class);
					break;
				case JUSTA2:
					dictamenAutomatico = (CatDictamen) findById(Dictamen.DUDOSO.getValue(), CatDictamen.class);
					break;
				case INSUFICIENTE:
					dictamenAutomatico = (CatDictamen) findById(Dictamen.RECHAZO.getValue(), CatDictamen.class);
					break;
				}
				break;
			case RECHAZO:
				switch (DictamenBalanceCaja.getDictamenById(dictamenBalance.getIdDictamen())) {
				case SUFICIENTE:
					dictamenAutomatico = (CatDictamen) findById(Dictamen.RECHAZO.getValue(), CatDictamen.class);
					break;
				case JUSTA:
					dictamenAutomatico = (CatDictamen) findById(Dictamen.RECHAZO.getValue(), CatDictamen.class);
					break;
				case JUSTA2:
					dictamenAutomatico = (CatDictamen) findById(Dictamen.RECHAZO.getValue(), CatDictamen.class);
					break;
				case INSUFICIENTE:
					dictamenAutomatico = (CatDictamen) findById(Dictamen.RECHAZO.getValue(), CatDictamen.class);
					break;
				}
				break;
			}
		}
		return dictamenAutomatico;
	}

	

	/**
	 * Se consulta la información enviada por buro de credito y se deposita, en
	 * formato propuesto por AIS, en la BD.
	 * 
	 * @throws FinanMadridException
	 */
	private BuildXml construirXmlParaScoringOperacional(final VwSolicitud solicitud, final List<VwSolicitanteFisico> solicitantesList) throws ValidationException, FinanMadridException {
		BuildXml build = new BuildXml();
		ScoreXml scoreXml = new ScoreXml();
		scoreXml.setNumeroContrato("000000001");
		scoreXml.setPnr(crearFrontera());
		scoreXml.setPropuesta(new PropuestaXml());
		scoreXml.getPropuesta().setTipo("2");
		scoreXml.setAuto(crearAuto(solicitud));
		scoreXml.setPerfiles(new ArrayList<PerfilXml>());
		Integer perfilId = 1;
		for (VwSolicitanteFisico solicitanteFisico : solicitantesList) {
			if (solicitanteFisico.getProspectoFisico() != null) {
				scoreXml.getPerfiles().add(crearPerfilPersonaFisica(solicitud.getIdProsOper(), solicitanteFisico, perfilId));
				perfilId++;
			}
		}
		build.createDOMTree(scoreXml);
		return build;
	}

	/**
	 * 
	 */
	private PoliticaNoRevolvingXml crearFrontera() {
		PoliticaNoRevolvingXml politicaNoRevolvingXml = new PoliticaNoRevolvingXml();
		Fronteras frontera = null;
		List<Fronteras> fronterasList = (List<Fronteras>) findByProperty("vigencia", SiafaConstantes.ACTIVO, Fronteras.class);
		if (!fronterasList.isEmpty()) {
			frontera = (Fronteras) fronterasList.get(0);
		}
		if (frontera != null) {
			if (frontera.getFrontAprob() != null)
				politicaNoRevolvingXml.setFronteraAprobacion(frontera.getFrontAprob().toString());
			if (frontera.getFrontDeneg() != null)
				politicaNoRevolvingXml.setFronteraDenegacion(frontera.getFrontDeneg().toString());
			if (frontera.getRatioCajaad() != null)
				politicaNoRevolvingXml.setAprobacionRatioCobertura(frontera.getRatioCajaad().toString());
			if (frontera.getRatioCajade() != null)
				politicaNoRevolvingXml.setDenegacionRatioCobertura(frontera.getRatioCajade().toString());
		}
		return politicaNoRevolvingXml;
	}

	/**
	 * 
	 * @param solicitud
	 */
	private AutoXml crearAuto(final VwSolicitud solicitud) throws FinanMadridException {
		AutoXml auto = new AutoXml();
		auto.setProcedencia("01");
		auto.setDestino("11");
		auto.setTipoPrescriptor("B");// Bueno

		int antiguedad = 0;
		int destino = 0;
		if (SiafaConstantes.ACTIVO.equals(solicitud.getVehiculo().getUsado()) && solicitud.getVehiculo().getFechaFactura() != null) {
			antiguedad = FechaUtil.calcularMeses(solicitud.getVehiculo().getFechaFactura());
			if (antiguedad > 36) {
				destino = 2;
			} else {
				destino = 1;
			}
		}
		auto.setEstadoDestinoPrestamo("" + destino);
		long antiguedadFinal = antiguedad + solicitud.getCotizacion().getPlazo().longValue();
		long antiguedadAutos = 1;
		if (antiguedadFinal <= 24) {
			antiguedadAutos = 1;
		} else if (antiguedadFinal <= 36) {
			antiguedadAutos = 2;
		} else if (antiguedadFinal <= 60) {
			antiguedadAutos = 3;
		} else {
			antiguedadAutos = 4;
		}
		auto.setAntiguedadVehiculoFinPlazo("" + antiguedadAutos);

		auto.setImporteBienFinanciar(solicitud.getCotizacion().getValorVehiculo().longValue() + "");
		VwMontoFinanciado vwMontoFinanciado = (VwMontoFinanciado) findById(solicitud.getIdProsOper(), VwMontoFinanciado.class);
		auto.setImportePrestamo(vwMontoFinanciado.getMonto().longValue() + "");
		auto.setPlazo(solicitud.getCotizacion().getPlazo().toString());
		auto.setCuota(solicitud.getCotizacion().getMensualidad().longValue() + "");
		auto.setTipoInteres(solicitud.getCotizacion().getCondicionesTarifa().getTasaBase().toString());

		FmatfTSbSolicitud sbSolicitud = (FmatfTSbSolicitud) findUniqueByProperty("prospectoOperaciones.idProsOper", solicitud.getIdProsOper(), FmatfTSbSolicitud.class);
		if (sbSolicitud != null) {
			if (sbSolicitud.getPesoDictamen() != null && sbSolicitud.getPesoDictamen() > 0) {
				auto.setDictamenBuroCredito(sbSolicitud.getPesoDictamen().toString());
			}
		}
		return auto;
	}

	/**
	 * 
	 * @throws FinanMadridException
	 */
	private PerfilXml crearPerfilPersonaFisica(final Long idProsOper, final VwSolicitanteFisico vwSolicitanteFisico, Integer perfilId) throws FinanMadridException {
		PerfilXml perfil = new PerfilXml();
		perfil.setId(perfilId.toString());
		perfil.setIdName(vwSolicitanteFisico.getId().getFisica().getIdPersona().toString());

		perfil.setTipoTitular(vwSolicitanteFisico.getId().getRol().getDescripcion().subSequence(0, 1).toString());
		String relacion = "";
		if (Rol.AVAL.getIdLong().equals(vwSolicitanteFisico.getId().getRol().getIdRol())) {
			if (vwSolicitanteFisico.getRelacionConTitular().getCatParentescos().getCveParentesco() >= Parentesco.OTROS.getClave()) {
				relacion = Parentesco.OTROS.getClave().toString();
			} else {
				relacion = vwSolicitanteFisico.getRelacionConTitular().getCatParentescos().getCveParentesco().toString();
			}
		}
		perfil.setRelacionTitular(relacion);
		perfil.setNacionalidad(vwSolicitanteFisico.getProspectoFisico().getCatNacionalidades().getCveNacionalidad().toString());
		perfil.setSexo(vwSolicitanteFisico.getProspectoFisico().getSexo() == "M" ? "1" : "2");
		perfil.setEdad(Parser.calcularEdad(vwSolicitanteFisico.getId().getFisica().getFechaNacimiento()) + "");
		perfil.setEstadoCivil(vwSolicitanteFisico.getProspectoFisico().getCatEstadosCivil().getCveEdoCivil().toString());
		perfil.setComponentesUnidadFamiliar(vwSolicitanteFisico.getProspectoFisico().getDependientes().toString());
		perfil.setSituacionViviendaHabitual(vwSolicitanteFisico.getProspectoFisico().getCatSituacionVivienda().getCveVivienda().toString());
		perfil.setAntiguedadResidencia(vwSolicitanteFisico.getDomicilio().getAniosResidencia() + "");
		perfil.setCodigoPostal(vwSolicitanteFisico.getDomicilio().getCp());
		perfil.setSituacionLaboral(vwSolicitanteFisico.getEmpleo().getCatTiposContrato().getCveContrato().toString());
		perfil.setAntiguedadEmpleo(vwSolicitanteFisico.getEmpleo().getAniosLaborados().toString());
		perfil.setProfesion(vwSolicitanteFisico.getProspectoFisico().getCatProfesiones().getValorProfesion().toString());
		perfil.setActividadEconomica(vwSolicitanteFisico.getEmpleo().getCatActividades().getDescripcion().substring(0, 2));
		
//		Double ingresos = vwSolicitanteFisico.getInfEconomica().getIngresoFijo() * 1.30; // Regla solicitada por el usuario FM0005
		Double ingresos = vwSolicitanteFisico.getInfEconomica().getIngresoFijo();
		perfil.setIngresosFijos(ingresos.longValue() + "");
		perfil.setIngresosVariables(vwSolicitanteFisico.getInfEconomica().getIngresoBienRaiz().longValue() + "");
		perfil.setIngresosNoJustificables(vwSolicitanteFisico.getInfEconomica().getOtroIngreso().toString());
		
		Double compromisosBuro = buroCreditoManejador.consultarMontoCompromisosBuro(idProsOper, vwSolicitanteFisico.getId().getRol().getIdRol(), vwSolicitanteFisico.getId().getFisica().getIdPersona());
		if (compromisosBuro == null) {
			compromisosBuro = 0.0;
		}
		
//		double gastosFijos = compromisosBuro + vwSolicitanteFisico.getInfEconomica().getEgresoFijo();
		double gastosFijos =  vwSolicitanteFisico.getInfEconomica().getEgresoFijo();
		
		perfil.setGastosFijos(gastosFijos + "");
		
		double gastosAlquiler =  compromisosBuro +  vwSolicitanteFisico.getInfEconomica().getEgresoBienRaiz();
		
		perfil.setGastosAlquiler(gastosAlquiler + "");

		perfil.setExperienciaOperacionesAnteriores(calificarSolicitudesAnteriores(vwSolicitanteFisico.getId().getFisica().getIdPersona())); // Sin
																																			// problemas

		Double ingresosConyu = 0.0;
		if (Rol.TITULAR.getIdLong().equals(vwSolicitanteFisico.getId().getRol().getIdRol())) {
			SolicitantesFisicosSqlFilter solicitantesSqlFilter = new SolicitantesFisicosSqlFilter(idProsOper, Rol.CONYUGE.getIdLong());
			solicitantesSqlFilter.setUniqueOperation(UniqueOperation.single());
			VwSolicitanteFisico conyugue = (VwSolicitanteFisico) filterService.getUniqueResultBySqlFilter(solicitantesSqlFilter);
			if (conyugue != null && conyugue.getInfEconomica() != null) {
				ingresosConyu = conyugue.getInfEconomica().getIngresoFijo().doubleValue() + conyugue.getInfEconomica().getOtroIngreso().doubleValue() + conyugue.getInfEconomica().getIngresoBienRaiz().doubleValue();
			}
		}
		perfil.setIngresosFijosConyuge(Math.ceil(ingresosConyu) + "");

		List<FmatfTSbSolicitud> scoringList = (List<FmatfTSbSolicitud>) findByProperty("prospectoOperaciones.idProsOper", idProsOper, FmatfTSbSolicitud.class);
		if (!scoringList.isEmpty() && (scoringList.get(0).getPesoDictamen() != null && scoringList.get(0).getPesoDictamen() > 0)) {
			perfil.setDictamenBuroCredito(scoringList.get(0).getPesoDictamen().toString());
		}
		return perfil;
	}

	/**
	 * 
	 * @param idPersona
	 * @return
	 * @throws FinanMadridException
	 */
	private String calificarSolicitudesAnteriores(Long idPersona) throws FinanMadridException {
		log.debug("Calificando las solicitudes anteriores del solicitante " + idPersona + "...");
		final String SI_SIN_PROBLEMAS = "4";
		final String NO_TIENE = "3";
		final String SI_CON_PROBLEMAS_LEVES = "2";
		final String SI_CON_PROBLEMAS_GRAVES = "1";

		try {
			String calificacion = NO_TIENE;
			OperacionesSqlFilter sqlFilter = new OperacionesSqlFilter(idPersona);
			BigDecimal totalIncidencias = new BigDecimal(0);
			List<Operaciones> operacionesList = (List<Operaciones>) filterService.findBySqlFilter(sqlFilter);
			if (!operacionesList.isEmpty()) {
				for (Operaciones operacion : operacionesList) {
					IncidenciasEnOperacionesSqlFilter incidenciasSqlFilter = new IncidenciasEnOperacionesSqlFilter(operacion.getIdOper());
					incidenciasSqlFilter.setUniqueOperation(UniqueOperation.count());
					totalIncidencias = totalIncidencias.add((BigDecimal) filterService.getUniqueResultBySqlFilter(incidenciasSqlFilter));
				}

				int incicenciasProm = (new Double(Math.ceil(totalIncidencias.doubleValue() / operacionesList.size()))).intValue();
				if (incicenciasProm > 0 && incicenciasProm <= 5) {
					calificacion = SI_SIN_PROBLEMAS;
				} else if (incicenciasProm > 5 && incicenciasProm <= 10) {
					calificacion = SI_CON_PROBLEMAS_LEVES;
				} else if (incicenciasProm > 10) {
					calificacion = SI_CON_PROBLEMAS_GRAVES;
				}
			}
			return calificacion;
		} catch (Exception e) {
			e.printStackTrace();
			log.error("Error al calificar las solicitudes anteriores del solicitante:" + idPersona, e);
			throw new FinanMadridException(e, "error.general", "Error al calificar las solicitudes anteriores del solicitante:" + idPersona);
		}
	}

	/**
	 * Construye ValorDatoBuro a apartir del historial de crédito enviado por
	 * Buró de Crédito y la información general de la solicitud.
	 * 
	 * @throws FinanMadridException
	 */
	private List<ValorDatoBuro> estructurarDatosBuroDeCredito(Long idProsOper, List<VwSolicitanteFisico> solicitantesList) throws finanmadrid.exceptions.ValidationException, FinanMadridException {
		log.debug("Estructurar datos de ValorDatoBuro en la solicitud " + idProsOper + "...");
		try {
			boolean conBuro = false;
			List<ValorDatoBuro> valorDatoBuroList = new ArrayList<ValorDatoBuro>();
			for (VwSolicitanteFisico sqlSolicitante : solicitantesList) {
				if (sqlSolicitante.getBurosAutenticados() != null && sqlSolicitante.getProspectoFisico() != null) {
					conBuro = true;
					RespuestaReporteVO respuestaReporteVO = ParserRespuesta.parsea(sqlSolicitante.getBurosAutenticados().getCadRecibida());
					Long idCredito = 2L;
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
								++idCredito;
							} 
						}
					} else {
						System.out.println(sqlSolicitante.getProspectoOperacion().getIdProsOper()+": Buro SIN cuentas");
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
	
	
	public String[] obtenerCalculadoraSubprime(final Long idProsOper, final String idRol) throws FinanMadridException {
		try {
			
			String dictamen = "";
			String dictamenDos = "PERFIL FUERA DE POLITICAS NO VIABLE PARA SUBPRIME";
			String descriptorAcciones = "";
			String descriptorSoporte = "";
			
			CatParametros calc1AutomotrizHipotecaMopmayora3MontomaximoMayora = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALC_1_AUTOMOTRIZ_HIPOTECA_MOPMAYORA3_MONTOMAXIMO_MAYORA);
			CatParametros calc1RevolvPagosfijosMop97MontomaximoMayora  = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALC_1_REVOLV_PAGOSFIJOS_MOP97_MONTOMAXIMO_MAYORA);
			CatParametros calc1RevolvPagosfijosMop97MontomaximoMenora   = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALC_1_REVOLV_PAGOSFIJOS_MOP97_MONTOMAXIMO_MENORA);
			CatParametros calc1RevolvPagosfijosMop96MontomaximoMayora   = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALC_1_REVOLV_PAGOSFIJOS_MOP96_MONTOMAXIMO_MAYORA);
			CatParametros calc1RevolvPagosfijosMop96MontomaximoMenora    = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALC_1_REVOLV_PAGOSFIJOS_MOP96_MONTOMAXIMO_MENORA);
			CatParametros calc1RevolvPagosfijosMopmayor3MontomaximoMayora     = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALC_1_REVOLV_PAGOSFIJOS_MOPMAYOR3_MONTOMAXIMO_MAYORA);
			CatParametros calcSoportePagosFijosPorcentajeEnganche      = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALC_SOPORTE_PAGOS_FIJOS_PORCENTAJE_ENGANCHE);
			CatParametros calcValidafinalMesesLaboradosConBcscorecero       = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALC_VALIDAFINAL_MESES_LABORADOS_CON_BCSCORECERO);
			CatParametros calcValidafinalMontofinanciadoMenor       = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALC_VALIDAFINAL_MONTOFINANCIADO_MENOR);

			CatParametros catParametrosMontoMaximo = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALCULADORA_MONTO_MAXIMO_PAGOS_FIJOS);
			CatParametros catParametrosMops = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALCULADORA_HISTORICO_MOP);
			CatParametros catParametrosMopsPagosFijos = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALCULADORA_HISTORICO_MOP_PAGOS_FIJOS);

			
//			Double totalIngresos = 0.0;
//			List<Prospecto> prospectoLista = (List<Prospecto>) findByProperties(Prospecto.class, "id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio = 6  and id.prospectoOperaciones.idProsOper = ? and statusActivo = 'S' ",idProsOper);
//			if(!prospectoLista.isEmpty()) {
//				for (Prospecto element : prospectoLista) {
//					InfEconomicaFisica infEconomicaFisica = (InfEconomicaFisica) findUniqueByProperties(InfEconomicaFisica.class, " idIef = ? ",element.getId().getIdAccesorio());
//					totalIngresos = (infEconomicaFisica.getIngresoFijo()==null?0.0:infEconomicaFisica.getIngresoFijo())+(infEconomicaFisica.getIngresoBienRaiz()==null?0.0:infEconomicaFisica.getIngresoBienRaiz())+(infEconomicaFisica.getOtroIngreso()==null?0.0:infEconomicaFisica.getOtroIngreso());
//				}
//			}
			
			VwProsVehiculoCotizacion vwProsVehiculoCotizacion = (VwProsVehiculoCotizacion) findUniqueByProperties(VwProsVehiculoCotizacion.class, " idProsOper = ? ",idProsOper);
			Cotizaciones cotizaciones = (Cotizaciones) findUniqueByProperties(Cotizaciones.class, " idCotizacion = ? ",vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
			
			Long bcScoreTripartito = 0L;
					
			ConsultaValorBuroCalculaSubprimeUnoSqlFilter filter =new ConsultaValorBuroCalculaSubprimeUnoSqlFilter(idProsOper,idRol,TipoOperacionSubprime.CALCULADORA);
			List <SqlCalculadoraSubprime> lista = (List <SqlCalculadoraSubprime>) filterService.findBySqlFilter(filter);
			if(!lista.isEmpty()){
				for (SqlCalculadoraSubprime element : lista) {
					if(element != null){
						if(element.getId() != null){
							
							if("AUTOMOTRIZ HIPOTECA".contains(element.getOtorganteCuenta())) {
								
								if(Parser.mkLong(element.getMop()) >= 2) {
									dictamen = "CUENTAS EN MOP CON ATRASO";
									break;
								}else if(Parser.mkLong(element.getMop()) < 2) {
									dictamen = "VIABLE";
									descriptorAcciones = descriptorAcciones +   "mop: "+element.getMop()+" monto: "+element.getMontoMaximo()+" tipoCuenta: "+element.getOtorganteCuenta()+" cuenta "+element.getId().getIdCredito()+",\n";
								}
								
								if(Parser.mkLong(element.getMop()) >= 3 && element.getMontoMaximo() > Parser.mkDouble(calc1AutomotrizHipotecaMopmayora3MontomaximoMayora.getValor())  ) {
									dictamen = "CUENTAS EN MOP CON ATRASO";
									break;
								}
								
								if( new Long(3).equals(Parser.mkLong(element.getMop())) ||
									new Long(4).equals(Parser.mkLong(element.getMop())) || 
									new Long(5).equals(Parser.mkLong(element.getMop())) || 
									new Long(6).equals(Parser.mkLong(element.getMop())) || 
									new Long(7).equals(Parser.mkLong(element.getMop())) || 
									new Long(96).equals(Parser.mkLong(element.getMop())) || 
									new Long(97).equals(Parser.mkLong(element.getMop())) || 
									new Long(99).equals(Parser.mkLong(element.getMop()))) {
										dictamen = "CUENTAS EN MOP CON ATRASO";
										break;
									
								}
								
							}else if("REVOLVENTE PAGOS FIJOS".contains(element.getOtorganteCuenta())) {
								
								if(Parser.mkLong(element.getMop()) == 97) {
									
									if(element.getMontoMaximo() > Parser.mkDouble(calc1RevolvPagosfijosMop97MontomaximoMayora.getValor()) ) {
										dictamen = "CUENTAS EN MOP CON ATRASO";
										break;
									}else if(element.getMontoMaximo() <= Parser.mkDouble(calc1RevolvPagosfijosMop97MontomaximoMenora.getValor()) ) {
										dictamen = "VIABLE";
										descriptorAcciones = descriptorAcciones +   "mop: "+element.getMop()+" monto: "+element.getMontoMaximo()+" tipoCuenta: "+element.getOtorganteCuenta()+" cuenta "+element.getId().getIdCredito()+",\n";
									}
									
								}else if(Parser.mkLong(element.getMop()) == 96) {
									
									if(element.getMontoMaximo() > Parser.mkDouble(calc1RevolvPagosfijosMop96MontomaximoMayora.getValor())  ) {
										dictamen = "CUENTAS EN MOP CON ATRASO";
										break;
									}else if(element.getMontoMaximo() <= Parser.mkDouble(calc1RevolvPagosfijosMop96MontomaximoMenora.getValor())  ) {
										dictamen = "VIABLE";
										descriptorAcciones = descriptorAcciones +   "mop: "+element.getMop()+" monto: "+element.getMontoMaximo()+" tipoCuenta: "+element.getOtorganteCuenta()+" cuenta "+element.getId().getIdCredito()+",\n";
									}
								}
								 
								if(Parser.mkLong(element.getMop()) >= 3 && element.getMontoMaximo() > Parser.mkDouble(calc1RevolvPagosfijosMopmayor3MontomaximoMayora.getValor())  ) {
									dictamen = "CUENTAS EN MOP CON ATRASO";
									break;
								}
							}
						}
					}
				}
			}
			
			FmatFtScoringTripartito fmatFtScoringTripartito = (FmatFtScoringTripartito) findUniqueByProperties(FmatFtScoringTripartito.class, " prospectoOperaciones.idProsOper = ? ",idProsOper);
			if(fmatFtScoringTripartito != null) {
				bcScoreTripartito = (fmatFtScoringTripartito.getBc_score()==null?0L:fmatFtScoringTripartito.getBc_score());
			}
			
			CatParametros catParametrosBcScore = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALCULADORA_BC_SCORE);
			if(bcScoreTripartito < Parser.mkLong(catParametrosBcScore.getValor())) {
				dictamen = "CUENTAS EN MOP CON ATRASO";
			}
						
			//NvoScoringOperacion scoringOperacionNvo=  nvoScoringManejador.buscarDatosDictamenOp(idProsOper);
			//DatosSolicitanteVO titular = nvoScoringManejador.buscarDatosDictamenInd(scoringOperacionNvo, Rol.TITULAR.getIdLong());
			
			CatParametros catParametrosCapacidadPago = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALCULADORA_CAPACIDAD_DE_PAGO);
			Double capacidad =  (fmatFtScoringTripartito.getCapacidad_pago()==null?0.0:fmatFtScoringTripartito.getCapacidad_pago());
			
			if(capacidad < Parser.mkDouble(catParametrosCapacidadPago.getValor())) {
				dictamen = "CUENTAS EN MOP CON ATRASO";
			}
			
			if(lista.isEmpty()){
				dictamen = "";
			}
			
			
//			if(((totalIngresos - (titular.getCompromisosMensuales()==null?0.0:titular.getCompromisosMensuales()))/titular.getMensualidad()) < Parser.mkDouble(catParametrosBcScore.getValor())) {
//				dictamen = "CUENTAS EN MOP CON ATRASO";
//			}
			
			ConsultaValorBuroCalculaSubprimeDosSqlFilter filterDos =new ConsultaValorBuroCalculaSubprimeDosSqlFilter(idProsOper,idRol,TipoCalculadoraSubprime.PRINCIPALES_OTORGANTE_TIPOCUENTA,Parser.mkDouble(catParametrosMontoMaximo.getValor()), Parser.mkLong(catParametrosMops.getValor()),Parser.mkLong(catParametrosMopsPagosFijos.getValor()));
			List <SqlCalculadoraSubprime> listaDosPrimaria = (List <SqlCalculadoraSubprime>) filterService.findBySqlFilter(filterDos);
			if(!listaDosPrimaria.isEmpty()){
				
					for (SqlCalculadoraSubprime element : listaDosPrimaria) {
						if(element != null){
							if(element.getId() != null){

								if("AUTOMOTRIZ".equals(element.getOtorganteCuenta()) 
										|| "HIPOTECAGOBIERNO".equals(element.getOtorganteCuenta()) 
										|| "HIPOTECARIA".equals(element.getOtorganteCuenta())
										|| "HIPOTECA".equals(element.getOtorganteCuenta())) {
									if("SI".equals(element.getMeses())) {
										dictamenDos = "PERFIL VIABLE PARA SUBPRIME I CON LOCALIZADOR";
										descriptorSoporte = descriptorSoporte +   "mop: "+element.getMop()+" monto: "+element.getMontoMaximo()+" tipoCuenta: "+element.getOtorganteCuenta()+" cuenta "+element.getId().getIdCredito()+",";
										break;
									}else {
										dictamenDos = "PERFIL FUERA DE POLITICAS NO VIABLE PARA SUBPRIME";
									}
									
								}else if("PAGOS FIJOS".equals(element.getOtorganteCuenta())) {
									
									if("SI".equals(element.getMeses()) &&  element.getMontoMaximo() >=  Parser.mkDouble(catParametrosMontoMaximo.getValor())) {
										dictamenDos = "PERFIL VIABLE PARA SUBPRIME I CON LOCALIZADOR";
										descriptorSoporte = descriptorSoporte +   "mop: "+element.getMop()+" monto: "+element.getMontoMaximo()+" tipoCuenta: "+element.getOtorganteCuenta()+" cuenta "+element.getId().getIdCredito()+",";
										break;
									}else {
										if("SI".equals(element.getMeses()) &&  Parser.round2((cotizaciones.getEnganche()*100)/(cotizaciones.getValorVehiculo())) >= Parser.mkLong(calcSoportePagosFijosPorcentajeEnganche.getValor())) {
											dictamenDos = "PERFIL VIABLE PARA SUBPRIME I CON LOCALIZADOR";
											descriptorSoporte = descriptorSoporte +   "mop: "+element.getMop()+" monto: "+element.getMontoMaximo()+" tipoCuenta: "+element.getOtorganteCuenta()+" cuenta "+element.getId().getIdCredito()+",";
											break;
										}else {
											dictamenDos = "PERFIL FUERA DE POLITICAS NO VIABLE PARA SUBPRIME";
										}
									}
								}else if("REVOLVENTE".equals(element.getOtorganteCuenta())) {
									if("SI".equals(element.getMeses())) {
										dictamenDos = "PERFIL VIABLE PARA SUBPRIME II CON LOCALIZADOR";
										descriptorSoporte = descriptorSoporte +   "mop: "+element.getMop()+" monto: "+element.getMontoMaximo()+" tipoCuenta: "+element.getOtorganteCuenta()+" cuenta "+element.getId().getIdCredito()+",";
										break;
									}else {
										dictamenDos = "PERFIL FUERA DE POLITICAS NO VIABLE PARA SUBPRIME";
									}
								}
							}
						}
					}
							
			}else {
				
				String cadenaEvaluar = "";
				ConsultaValorBuroCalculaSubprimeDosSqlFilter filterDosSecund =new ConsultaValorBuroCalculaSubprimeDosSqlFilter(idProsOper,idRol,TipoCalculadoraSubprime.SECUNDARIAS_OTORGANTE_TIPOCUENTA,Parser.mkDouble(catParametrosMontoMaximo.getValor()), Parser.mkLong(catParametrosMops.getValor()),Parser.mkLong(catParametrosMopsPagosFijos.getValor()));
				List <SqlCalculadoraSubprime> listaDosSecund = (List <SqlCalculadoraSubprime>) filterService.findBySqlFilter(filterDosSecund);
				if(!listaDosSecund.isEmpty()){
		
					for (SqlCalculadoraSubprime element : listaDosSecund) {
						if(element != null){
							if(element.getId() != null){
								
								if(element.getMopHistorico() != null) {
									
									cadenaEvaluar = element.getMopHistorico();
								    if (cadenaEvaluar == null) {
								    	dictamenDos = "PERFIL FUERA DE POLITICAS NO VIABLE PARA SUBPRIME";
								    }
								    
								    int contador = 0;
								    for (int i = 0; i < cadenaEvaluar.length(); i++) {
								        if (cadenaEvaluar.charAt(i) == '1') {
								            contador++;
								        }
								    }
								    
								    cadenaEvaluar = cadenaEvaluar.replaceAll("[XU]", "");
								    
								    if(contador >= 6 && cadenaEvaluar.matches("^1+$")) {
								    	dictamenDos = "PERFIL VIABLE PARA SUBPRIME III CON LOCALIZADOR";
								    	descriptorSoporte = descriptorSoporte +   "mop: "+element.getMop()+" monto: "+element.getMontoMaximo()+" tipoCuenta: "+element.getOtorganteCuenta()+" cuenta "+element.getId().getIdCredito()+",";
								    	break;
								    }
								}
							}
						}
					}
				}
			}
			
			
			VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) findUniqueByProperties(VwClientesProspecto.class, " idProsOper = ? ",idProsOper);
			Fisicas fisicas = (Fisicas) findUniqueByProperties(Fisicas.class, " idPersona = ? ",vwClientesProspecto.getIdPersona());
			
			if(SiafaConstantes.CERO_LONG.equals(bcScoreTripartito)) {
				if(Parser.round2((cotizaciones.getEnganche()*100)/(cotizaciones.getValorVehiculo())) >=30) {
					
					if(Parser.getAge(fisicas.getFechaNacimiento()) >= 22L) {
						
						Prospecto prospecto = (Prospecto) findUniqueByProperties(Prospecto.class, "statusActivo = 'S' and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio = 3  and id.prospectoOperaciones.idProsOper = ?  ",idProsOper);
						Empleos empleos = (Empleos) findUniqueByProperties(Empleos.class, " idEmpleo = ? ",prospecto.getId().getIdAccesorio());
						
						if(empleos.getAniosLaborados() != null) {
							if(empleos.getAniosLaborados() >= Parser.mkLong(calcValidafinalMesesLaboradosConBcscorecero.getValor())) {
								
								VwMontoFinanciado vwMontoFinanciado = (VwMontoFinanciado) findUniqueByProperties(VwMontoFinanciado.class, " idProsOper = ? ",idProsOper);
								if(vwMontoFinanciado.getMonto() <= Parser.mkDouble(calcValidafinalMontofinanciadoMenor.getValor())) {
									dictamenDos = "PERFIL VIABLE PARA SUBPRIME I CON LOCALIZADOR";
									
								}
							}
						}
						
					}
				}
			}
			
			if("".equals(dictamen)) {
				dictamenDos = "";
			}
			
			
			String[] dato = new String[2];
			
			dato[0]= dictamen;
			dato[1]= dictamenDos;
			
			return dato;
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e);
		}
	}

	
	public String[] obtenerEngancheMinimoSubprime(final Long idProsOper, final String idRol) throws FinanMadridException {
		try {
			
			String planSubprime = "NA";
								
			Long   conteMopNoventaSeis = 0L;
			Double sumaMontoSieteNoventaySiete = 0.0;
			Double sumaMontoTresAseis = 0.0;
			Double sumaMontoSeis = 0.0;
			Double sumaMontoGeneral = 0.0;
			Long   peorMop = 0L;
			
			ConsultaValorBuroCalculaSubprimeUnoSqlFilter filterConteoSeis =new ConsultaValorBuroCalculaSubprimeUnoSqlFilter(idProsOper,idRol,TipoOperacionSubprime.ENGANCHE_MINIMO);
			List <SqlCalculadoraSubprime> listaConteoSeis = (List <SqlCalculadoraSubprime>) filterService.findBySqlFilter(filterConteoSeis);
			
			if(!listaConteoSeis.isEmpty()) {
				for (SqlCalculadoraSubprime element : listaConteoSeis) {
					if(element != null){
						if(element.getId() != null){
							if(Parser.mkLong(element.getMop()).equals(96L)) {
								conteMopNoventaSeis++;
							}
						}
					}
				}
			}
			
			
			if(!listaConteoSeis.isEmpty()) {
				for (SqlCalculadoraSubprime element : listaConteoSeis) {
					if(element != null){
						if(element.getId() != null){
							if( !Parser.mkLong(element.getMop()).equals(96L) ) {
								peorMop = Parser.mkLong(element.getMop());
							}
						}
					}
				}
			}
			
			if(conteMopNoventaSeis > 0L) {
				peorMop = 96L;
			}
			
			if(!listaConteoSeis.isEmpty()) {
				for (SqlCalculadoraSubprime element : listaConteoSeis) {
					if(element != null){
						if(element.getId() != null){
							if(element.getMontoMaximo() != null) {
								sumaMontoGeneral = sumaMontoGeneral + element.getMontoMaximo();
							}
						}
					}
				}
			}
			
			if(peorMop.equals(7L) || peorMop.equals(97L)) {
				sumaMontoSieteNoventaySiete = sumaMontoGeneral;
			}
			if(peorMop.equals(3L) || peorMop.equals(4L) ||
					peorMop.equals(5L) || peorMop.equals(6L)) {
				sumaMontoTresAseis = sumaMontoGeneral;
			}
			if(peorMop.equals(96L)) {
				sumaMontoSeis = sumaMontoGeneral;
			}
			
			
			String cuentaMasValiosa = "";
			CatParametros catParametrosMontoMaximo = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALCULADORA_MONTO_MAXIMO_PAGOS_FIJOS);
			CatParametros catParametrosMops = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALCULADORA_HISTORICO_MOP);
			CatParametros catParametrosMopsPagosFijos = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALCULADORA_HISTORICO_MOP_PAGOS_FIJOS);

			ConsultaValorBuroCalculaSubprimeDosSqlFilter filterSoporte =new ConsultaValorBuroCalculaSubprimeDosSqlFilter(idProsOper,idRol,TipoCalculadoraSubprime.PRINCIPALES_OTORGANTE_TIPOCUENTA,Parser.mkDouble(catParametrosMontoMaximo.getValor()), Parser.mkLong(catParametrosMops.getValor()),Parser.mkLong(catParametrosMopsPagosFijos.getValor()));
			List <SqlCalculadoraSubprime> listaDosPrimaria = (List <SqlCalculadoraSubprime>) filterService.findBySqlFilter(filterSoporte);
			if(!listaDosPrimaria.isEmpty()){
				
				for (SqlCalculadoraSubprime element : listaDosPrimaria) {
					if(element != null) {
						if(element.getMeses() != null) {
							if("SI".equals(element.getMeses())) {
								cuentaMasValiosa = element.getOtorganteCuenta();
								break;
							}
						}
					}
				}
				
				
			}else {
				
				ConsultaValorBuroCalculaSubprimeDosSqlFilter filterDosSecund =new ConsultaValorBuroCalculaSubprimeDosSqlFilter(idProsOper,idRol,TipoCalculadoraSubprime.SECUNDARIAS_OTORGANTE_TIPOCUENTA,Parser.mkDouble(catParametrosMontoMaximo.getValor()), Parser.mkLong(catParametrosMops.getValor()),Parser.mkLong(catParametrosMopsPagosFijos.getValor()));
				List <SqlCalculadoraSubprime> listaDosSecund = (List <SqlCalculadoraSubprime>) filterService.findBySqlFilter(filterDosSecund);
				if(!listaDosSecund.isEmpty()){
					
					for (SqlCalculadoraSubprime element : listaDosSecund) {
						if(element != null) {
							if(element.getMeses() != null) {
								if("SI".equals(element.getMeses())) {
									cuentaMasValiosa = "OTRAS CUENTAS";
									break;
								}
							}
						}
					}
				}
				
			}
			
			if(SiafaConstantes.CERO_LONG.equals(conteMopNoventaSeis)) {
				planSubprime = "SP1_7_y_97";
			}else if(SiafaConstantes.CERO_LONG.equals(conteMopNoventaSeis) && sumaMontoSieteNoventaySiete > 0.0  ) {
				planSubprime = "SP2_3_a_6";
			}else if(conteMopNoventaSeis > 0  ) {
				planSubprime = "SP3_96";
			}
			
			CatParametros catParametrosMop3a6Uno = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.ELECCION_MOP_3_A_6_UNO);
			CatParametros catParametrosMop3a6Dos = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.ELECCION_MOP_3_A_6_DOS);
			CatParametros catParametrosMop3a6Tres = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.ELECCION_MOP_3_A_6_TRES);
			CatParametros catParametrosMop3a6Cuatro = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.ELECCION_MOP_3_A_6_CUATRO);
			CatParametros catParametrosMop3a6Cinco = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.ELECCION_MOP_3_A_6_CINCO);

			CatParametros catParametrosMop7y9Uno = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.ELECCION_MOP_7_y_9_UNO);
			CatParametros catParametrosMop7y9Dos = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.ELECCION_MOP_7_y_9_DOS);

			CatParametros catParametrosMop96Uno = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.ELECCION_MOP_96_UNO);
			CatParametros catParametrosMop96Dos = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.ELECCION_MOP_96_DOS);
			
			String engancheMinimo = "";
			
			List<FmatFtEleccionEngancheSubprime> fmatFtEleccionEngancheSubprimeList = (List<FmatFtEleccionEngancheSubprime>) findByProperties(FmatFtEleccionEngancheSubprime.class, "tipoCuenta = ? ", cuentaMasValiosa);
			if(!fmatFtEleccionEngancheSubprimeList.isEmpty()) {
				for (FmatFtEleccionEngancheSubprime element : fmatFtEleccionEngancheSubprimeList) {
					if(planSubprime.equals("SP1_7_y_97")) {
						
						if(sumaMontoSieteNoventaySiete <=   Parser.mkDouble(catParametrosMop7y9Uno.getValor())) {
							engancheMinimo = element.getEleccionMop7y97Uno();
						}else if(Parser.mkDouble(catParametrosMop7y9Uno.getValor())+0.1 >= sumaMontoSieteNoventaySiete || sumaMontoSieteNoventaySiete<= Parser.mkDouble(catParametrosMop7y9Dos.getValor())) {
							engancheMinimo = element.getEleccionMop7y97Dos();
						}
						
					}else if(planSubprime.equals("SP2_3_a_6")) {
						
						if(sumaMontoTresAseis <=  Parser.mkDouble(catParametrosMop3a6Uno.getValor()) ) {
							engancheMinimo = element.getEleccionMop3a6Uno();
						}else if(Parser.mkDouble(catParametrosMop3a6Uno.getValor())+0.1 >= sumaMontoTresAseis || sumaMontoTresAseis <= Parser.mkDouble(catParametrosMop3a6Dos.getValor())) {
							engancheMinimo = element.getEleccionMop3a6Dos();
						}else if(Parser.mkDouble(catParametrosMop3a6Dos.getValor())+0.1 >= sumaMontoTresAseis || sumaMontoTresAseis <=  Parser.mkDouble(catParametrosMop3a6Tres.getValor())) {
							engancheMinimo = element.getEleccionMop3a6Tres();
						}else if(Parser.mkDouble(catParametrosMop3a6Tres.getValor())+0.1 >= sumaMontoTresAseis || sumaMontoTresAseis <=  Parser.mkDouble(catParametrosMop3a6Cuatro.getValor())) {
							engancheMinimo = element.getEleccionMop3a6Cuatro();
						}else if(Parser.mkDouble(catParametrosMop3a6Cuatro.getValor())+0.1 >= sumaMontoTresAseis || sumaMontoTresAseis <=  Parser.mkDouble(catParametrosMop3a6Cinco.getValor())) {
							engancheMinimo = element.getEleccionMop3a6Cinco();
						}
						
					}else if(planSubprime.equals("SP3_96")) {
						
						if(sumaMontoSeis <= Parser.mkDouble(catParametrosMop96Uno.getValor())) {
							engancheMinimo = element.getEleccionMop96Uno();
						}else if(Parser.mkDouble(catParametrosMop96Uno.getValor())+0.1 >= sumaMontoSeis || sumaMontoSeis <= Parser.mkDouble(catParametrosMop96Dos.getValor())) {
							engancheMinimo = element.getEleccionMop96Dos();
						}
						
					}
					
					
				}
			}
			
			
			
			String montoMaximoFinanciar = "";
			
			if("0.3".equals(engancheMinimo)) {
				
				Long bcScoreTripartito = 0L;
				FmatFtScoringTripartito fmatFtScoringTripartito = (FmatFtScoringTripartito) findUniqueByProperties(FmatFtScoringTripartito.class, " prospectoOperaciones.idProsOper = ? ",idProsOper);
				if(fmatFtScoringTripartito != null) {
					bcScoreTripartito = (fmatFtScoringTripartito.getBc_score()==null?0L:fmatFtScoringTripartito.getBc_score());
				}
				
				if(bcScoreTripartito < 1L) {
					montoMaximoFinanciar = "350000";
				}else {
					montoMaximoFinanciar = "400000";
				}
				
				
			}else {
				montoMaximoFinanciar = "350000";
			}
			
			
			if("".equals(cuentaMasValiosa)) {
				
				Long bcScoreTripartito = 0L;
				
				FmatFtScoringTripartito fmatFtScoringTripartito = (FmatFtScoringTripartito) findUniqueByProperties(FmatFtScoringTripartito.class, " prospectoOperaciones.idProsOper = ? ",idProsOper);
				if(fmatFtScoringTripartito != null) {
					bcScoreTripartito = (fmatFtScoringTripartito.getBc_score()==null?0L:fmatFtScoringTripartito.getBc_score());
				}
				
				if( new Long(-9).equals(bcScoreTripartito)  ||  new Long(-8).equals(bcScoreTripartito) || new Long(0).equals(bcScoreTripartito) ) {
				
					engancheMinimo = "0.3";
					montoMaximoFinanciar = "350000";
				}
			}
			

			String[] dato = new String[4];
			
			if("".equals(engancheMinimo)) {
				montoMaximoFinanciar = "";
			}
			
			String[] datoReglas = new String[2];
			
			datoReglas = obtenerReglasConParametros(idProsOper, idRol,(engancheMinimo.equals("")?0.0:Parser.mkDouble(engancheMinimo)),(montoMaximoFinanciar.equals("")?0.0:Parser.mkDouble(montoMaximoFinanciar)));
			
			dato[0]= "Enganche minimo: "+engancheMinimo;
			dato[1]= "Monto max financiar: "+montoMaximoFinanciar;
			dato[2]=  datoReglas[0];
			dato[3]=  datoReglas[1];
			
			return dato;
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e);
		}
	}

	
	public String[] obtenerReglasConParametros(final Long idProsOper, final String idRol, final Double engancheMinimo, final Double montoMaximoFinanciar) throws FinanMadridException {
		try {
			
			//String stoper = "CONTINUAR";
			String leyenda = "";
			
			VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) findUniqueByProperties(VwClientesProspecto.class, " idProsOper = ? ",idProsOper);
			Fisicas fisicas = (Fisicas) findUniqueByProperties(Fisicas.class, " idPersona = ? ",vwClientesProspecto.getIdPersona());

			CatParametros catParametrosEdadMinimo = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALCULADORA_ANIOS_MINIMO);
			CatParametros catParametrosEdadMaximo = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALCULADORA_ANIOS_MAXIMO);
			
			if( Parser.getAge(fisicas.getFechaNacimiento()) < Parser.mkLong(catParametrosEdadMinimo.getValor()) ||   Parser.getAge(fisicas.getFechaNacimiento()) >= Parser.mkLong(catParametrosEdadMaximo.getValor())) {
				//stoper = "detener";
				leyenda = leyenda + " edad fuera de rango; ";
			}
			
			VwProsVehiculoCotizacion vwProsVehiculoCotizacion = (VwProsVehiculoCotizacion) findUniqueByProperties(VwProsVehiculoCotizacion.class, " idProsOper = ? ",idProsOper);
			Cotizaciones cotizaciones = (Cotizaciones) findUniqueByProperties(Cotizaciones.class, " idCotizacion = ? ",vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
			
			CatParametros catParametrosPlazoMinimo = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALCULADORA_PLAZO_MINIMO);
			CatParametros catParametrosPlazoMaximo = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALCULADORA_PLAZO_MAXIMO);
			
			if(cotizaciones.getPlazo() < Parser.mkLong(catParametrosPlazoMinimo.getValor()) || cotizaciones.getPlazo() > Parser.mkLong(catParametrosPlazoMaximo.getValor()) ) {
				//stoper = "detener";
				leyenda = leyenda + " plazo fuera de rango; ";
			}
			
			CatParametros catParametrosSubprimeVigente = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALCULADORA_CLIENTE_SUBPRIME_VIGENTE);
			
			ConteoOperacionesSubprimeSqlFilter filterConteo =new ConteoOperacionesSubprimeSqlFilter(vwClientesProspecto.getIdPersona());
			List <SqlConteoSubprime> listConteo = (List <SqlConteoSubprime>) filterService.findBySqlFilter(filterConteo);
			if(!listConteo.isEmpty()){
				if(Parser.mkLong(catParametrosSubprimeVigente.getValor()) > Long.valueOf(listConteo.size())) {
					//stoper = "detener";
					leyenda = leyenda + " ya cuenta con operaciones subprime vigentes; ";
				}
			}

			Long bcScoreTripartito = 0L;
			FmatFtScoringTripartito fmatFtScoringTripartito = (FmatFtScoringTripartito) findUniqueByProperties(FmatFtScoringTripartito.class, " prospectoOperaciones.idProsOper = ? ",idProsOper);
			if(fmatFtScoringTripartito != null) {
				bcScoreTripartito = (fmatFtScoringTripartito.getBc_score()==null?0L:fmatFtScoringTripartito.getBc_score());
			}
			
			
			Long mesesLaboral = 0L;
			List<Prospecto> prospectoLista = (List<Prospecto>) findByProperties(Prospecto.class, "id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio = 3  and id.prospectoOperaciones.idProsOper = ?",idProsOper);
			if(!prospectoLista.isEmpty()) {
				for (Prospecto prospecto : prospectoLista) {
					Empleos empleos = (Empleos) findUniqueByProperties(Empleos.class, "idEmpleo = ? ", prospecto.getId().getIdAccesorio());
					
					CatParametros catParametrosLaboral = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALCULADORA_MESES_LABORAL);
					mesesLaboral = empleos.getAniosLaborados() * 12L;
					
					if(mesesLaboral < Parser.mkLong(catParametrosLaboral.getValor())) {
						//stoper = "detener";
						leyenda = leyenda + " fuera de rango en meses laborales; ";
					}
				}
			}
			
			
			CatParametros catParametrosLaboralSinBc = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALCULADORA_MESES_LABORAL_SIN_BC);
			if(bcScoreTripartito < 1) {
				if(mesesLaboral < Parser.mkLong(catParametrosLaboralSinBc.getValor())) {
					//stoper = "detener";
					leyenda = leyenda + " fuera de rango en meses laborales sin bc; ";
				}
			}
			
			List<Prospecto> prospectoListaDom = (List<Prospecto>) findByProperties(Prospecto.class, "id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio = 1  and id.prospectoOperaciones.idProsOper = ?",idProsOper);
			if(!prospectoListaDom.isEmpty()) {
				for (Prospecto prospecto : prospectoListaDom) {
					Domicilios domicilios = (Domicilios) findUniqueByProperties(Domicilios.class, "idDomicilio = ? ", prospecto.getId().getIdAccesorio());
					
					CatParametros catParametrosDomi = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALCULADORA_MESES_DOMICIILIO);
					Long meses = domicilios.getAniosResidencia() * 12L;
					
					if(meses < Parser.mkLong(catParametrosDomi.getValor())) {
						//stoper = "detener";
						leyenda = leyenda + " fuera de rango en meses en domicilio particular; ";
					}
				}
			}
			
//			Double totalIngresos = 0.0;
//			List<Prospecto> prospectoList = (List<Prospecto>) findByProperties(Prospecto.class, "id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio = 6  and id.prospectoOperaciones.idProsOper = ? and statusActivo = 'S' ",idProsOper);
//			if(!prospectoLista.isEmpty()) {
//				for (Prospecto element : prospectoLista) {
//					InfEconomicaFisica infEconomicaFisica = (InfEconomicaFisica) findUniqueByProperties(InfEconomicaFisica.class, " idIef = ? ",element.getId().getIdAccesorio());
//					totalIngresos = (infEconomicaFisica.getIngresoFijo()==null?0.0:infEconomicaFisica.getIngresoFijo())+(infEconomicaFisica.getIngresoBienRaiz()==null?0.0:infEconomicaFisica.getIngresoBienRaiz())+(infEconomicaFisica.getOtroIngreso()==null?0.0:infEconomicaFisica.getOtroIngreso());
//				}
//			}
			
//			NvoScoringOperacion scoringOperacionNvo=  nvoScoringManejador.buscarDatosDictamenOp(idProsOper);
//			DatosSolicitanteVO titular = nvoScoringManejador.buscarDatosDictamenInd(scoringOperacionNvo, Rol.TITULAR.getIdLong());
			
			CatParametros catParametrosCapacidadPago = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALCULADORA_CAPACIDAD_DE_PAGO);
			
			Double capacidad =  (fmatFtScoringTripartito.getCapacidad_pago()==null?0.0:fmatFtScoringTripartito.getCapacidad_pago());
			
			if(capacidad < Parser.mkDouble(catParametrosCapacidadPago.getValor())) {
				//stoper = "detener";
				leyenda = leyenda + " fuera de rango en capacidad de pago; ";
			}
			
//			CatParametros catParametrosBcScore = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALCULADORA_BC_SCORE);
//			if(Parser.mkLong(catParametrosBcScore.getValor()) >=  bcScoreTripartito) {
//				//stoper = "detener";
//				leyenda = leyenda + " fuera de rango en bc; ";
//			}
			
			CatParametros catParametrosMontoMaximo = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALCULADORA_MONTO_MAXIMO_RULE_1);

			VwMontoFinanciado vwMontoFinanciado = (VwMontoFinanciado) findUniqueByProperties(VwMontoFinanciado.class, " prospectoOperaciones.idProsOper = ? ",idProsOper);
			
			if(bcScoreTripartito < 1) {
				if(vwMontoFinanciado.getMonto() != null) {
					if(vwMontoFinanciado.getMonto() >=  Parser.mkDouble(catParametrosMontoMaximo.getValor())) {
						//stoper = "detener";
						leyenda = leyenda + " monto maximo a financiar excede los : "+catParametrosMontoMaximo.getValor()+" y bc score: "+bcScoreTripartito+";" ;					
					}
				}
			}
			
			String reglaFinal = "";
			if(bcScoreTripartito < 1) {
				reglaFinal = "BC SCORE 0 ENGANCHE MINIMO 30, MONTO MAXIMO 350 MIL, LOCALIZADOR;" ;					
			}
			
			CatParametros catParametrosEngancheMinimoAval = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALCULADORA_ENGANCHE_MINIMO_AVAL);
			
			List<VwConsultaAvales> vwAvalesProspectoList = (List<VwConsultaAvales>) findByProperties(VwConsultaAvales.class 
					, "id.idProsOper = ? and id.statusActivo = 'S' order by id.idPersona asc  ",idProsOper);
			if(!vwAvalesProspectoList.isEmpty()){
				if(engancheMinimo < Parser.mkDouble(catParametrosEngancheMinimoAval.getValor())) {
					//stoper = "detener";
					leyenda = leyenda + " tiene avales y enganche minimo: "+engancheMinimo+";";
				}
			}
			
			CatParametros catParametrosEngancheMinimo5 = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CALCULADORA_ENGANCHE_MINIMO_RULE_5);
			
			if( engancheMinimo >= Parser.mkDouble(catParametrosEngancheMinimo5.getValor())) {
				if(Parser.mkLong("0").equals(bcScoreTripartito) || Parser.mkLong("-008").equals(bcScoreTripartito) || Parser.mkLong("-009").equals(bcScoreTripartito)) {
					if(mesesLaboral < 24L) {
						if( Parser.getAge(fisicas.getFechaNacimiento()) < 22L  ) {
							//stoper = "detener";
							leyenda = leyenda + "fuera de rango en meses laboral: "+mesesLaboral+" y edad: "+Parser.getAge(fisicas.getFechaNacimiento())+";";
						}
					}
				}
			}
			
			String[] dato = new String[2];
			dato[0]= leyenda;
			dato[1]= reglaFinal;
			
			return dato;
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e);
		}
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

	public void setNvoScoringManejador(NvoScoringService nvoScoringManejador) {
		this.nvoScoringManejador = nvoScoringManejador;
	}
}
