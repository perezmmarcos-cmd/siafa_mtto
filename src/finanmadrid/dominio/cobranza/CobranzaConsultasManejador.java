package finanmadrid.dominio.cobranza;

import hildebrando.framework.util.file.FileCobra;

import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.fmm.archivos.ArchivoUtil;
import org.fmm.logger.impl.Log;
import org.fmm.logger.impl.LogFactory;
import org.fmm.logger.impl.ProcesosLog;
import org.fmm.sc.ftp.FtpSClient;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.EstatusOperacion;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.serverClients.ws.ServerClientLocator;
import finanmadrid.dominio.serverClients.ws.WSConfiguracion.ProveedorServicio;
import finanmadrid.dominio.serverClients.ws.WSConfiguracion.Servicios;
import finanmadrid.dominio.serverClients.ws.WSConfiguracion.TipoServicio;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.filters.cobranza.IndividualAsignaCondonaMoratoriosSqlFilter;
import finanmadrid.persistencia.filters.cobranza.MasivoAsignaCondonaMoratoriosSqlFilter;
import finanmadrid.persistencia.filters.cobranza.RepartoCobranzaSqlFilter;
import finanmadrid.persistencia.filters.cobranza.SqlCargaInicialCobranzaSqlFilter;
import finanmadrid.persistencia.filters.cobranza.SqlDemograficosCobranzaSqlFilter;
import finanmadrid.persistencia.filters.cobranza.SqlSaldosCobranzaSqlFilter;
import finanmadrid.persistencia.filters.cobranza.catalogos.WelcomeCarteraCobranzaSqlFilter;
import finanmadrid.persistencia.pojo.AccionesCobranza;
import finanmadrid.persistencia.pojo.Cartera;
import finanmadrid.persistencia.pojo.CatActividadCobranza;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatRespuestaCliente;
import finanmadrid.persistencia.pojo.CatSeguimientoCobranza;
import finanmadrid.persistencia.pojo.CatTiposPenalizacion;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.DetalleCartera;
import finanmadrid.persistencia.pojo.DetalleCarteraId;
import finanmadrid.persistencia.pojo.EmpresasCartera;
import finanmadrid.persistencia.pojo.FmatfTCatCobranza;
import finanmadrid.persistencia.pojo.FmatfTHistoricoCartera;
import finanmadrid.persistencia.pojo.FmatfTPromesasCobranza;
import finanmadrid.persistencia.pojo.FmatfTimpagoMoraCalculado;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.Penalizaciones;
import finanmadrid.persistencia.pojo.RelDetalleCartera;
import finanmadrid.persistencia.pojo.SqlCargaInicialCobranza;
import finanmadrid.persistencia.pojo.SqlDemograficosCobranza;
import finanmadrid.persistencia.pojo.SqlRepartoCobranza;
import finanmadrid.persistencia.pojo.SqlSaldosCobranza;
import finanmadrid.persistencia.pojo.cobranza.SqlMasivoAsignaCondonaMoratorios;
import finanmadrid.persistencia.pojo.reportes.SqlWelcomeCarteraCobranza;
import finanmadrid.persistencia.servicios.FilterService;

public class CobranzaConsultasManejador extends SiafaManejador implements CobranzaConsultasService {
	private Log log = LogFactory.getInstance(CobranzaConsultasManejador.class);
	private FilterService filterService;
	private ServerClientLocator serverClientLocator;
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobranza.CobranzaConsultasService#guardarMasivoCobranza(java.lang.Long, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String)
	 */
	@SuppressWarnings("unchecked")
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
			
			) throws ValidationException,FinanMadridException {
		try {
   		    
			   Short idSeguimiento = null;			
			   List<CatSeguimientoCobranza> catSeguimientoCobranzalist = (List<CatSeguimientoCobranza>) findByProperties(CatSeguimientoCobranza.class, "descripcion = ? ",SeguimientoCobranza.trim());
			   for (CatSeguimientoCobranza element : catSeguimientoCobranzalist) {
				   idSeguimiento = element.getIdSeguimiento();
			   }			

			   Short idRespuesta = null;			
			   List<CatRespuestaCliente> catRespuestaClientelist = (List<CatRespuestaCliente>) findByProperties(CatRespuestaCliente.class, "descripcion = ? ",RespuestaCliente.trim());
			   for (CatRespuestaCliente element : catRespuestaClientelist) {
				   idRespuesta = element.getIdRespCliente();
			   }

			   Long idActividad = null;			
			   List<CatActividadCobranza> catActividadCobranzalist = (List<CatActividadCobranza>) findByProperties(CatActividadCobranza.class, "descripcion = ? ",ActividadCobranza.trim());
			   for (CatActividadCobranza element : catActividadCobranzalist) {
				   idActividad = element.getIdActividad();
			   }
			
			
			
			if(new Long(7L).equals(RespuestaCliente)){
				FmatfTPromesasCobranza fmatfTPromesasCobranza = new FmatfTPromesasCobranza();
				CatUsuarios catUsuarios = (CatUsuarios) findUniqueByProperties(CatUsuarios.class, "usuario = ? ", Usuarios.trim());
				fmatfTPromesasCobranza.setCatUsuarios(new CatUsuarios(catUsuarios.getIdUsuario()));
				fmatfTPromesasCobranza.setComentario(comentario);
				fmatfTPromesasCobranza.setFechaCaptura(new Date());
				fmatfTPromesasCobranza.setFechaPromesa(Parser.mkDate(fechaPromesa));
				fmatfTPromesasCobranza.setMontoPromesa(Parser.mkDouble(montoPromesa));
				fmatfTPromesasCobranza.setOperaciones(new Operaciones(idOper));
				CatSeguimientoCobranza catSeguimientoCobranza = (CatSeguimientoCobranza) findUniqueByProperties(CatSeguimientoCobranza.class, " idSeguimiento = ? ", new Short(SeguimientoCobranza));
				fmatfTPromesasCobranza.setSeguimiento(catSeguimientoCobranza.getDescripcion());
			}else{
				
				FmatfTHistoricoCartera periodo = (FmatfTHistoricoCartera) findUniqueByProperties(FmatfTHistoricoCartera.class, "activa = ? ", "S");
				Long idRelDetalleCartera =(Long) getMax(RelDetalleCartera.class,"idRelDetalleCartera","detalleCartera.id.fmatfTHistoricoCartera.idCobranza = "+periodo.getIdCobranza()+" and detalleCartera.id.operaciones.idOper = "+idOper+" ");
				Long idAcccionCobranza = getMaxID(AccionesCobranza.class, "idAcccionCobranza");
				AccionesCobranza accionesCobranza = new AccionesCobranza();
				accionesCobranza.setCatActividadCobranza(new CatActividadCobranza(new Long(idActividad)));
				accionesCobranza.setCatRespuestaCliente(new CatRespuestaCliente(new Short(idRespuesta)));
				accionesCobranza.setCatSeguimientoCobranza(new CatSeguimientoCobranza(new Short(idSeguimiento)));
				CatUsuarios catUsuarios = (CatUsuarios) findUniqueByProperties(CatUsuarios.class, "usuario = ? ", Usuarios.trim());
		  		accionesCobranza.setCatUsuarios(new CatUsuarios(catUsuarios.getIdUsuario()));
		  		accionesCobranza.setComentario(comentario);
				accionesCobranza.setFecha(Parser.mkDate(fecha));
				accionesCobranza.setIdAcccionCobranza(idAcccionCobranza);
				accionesCobranza.setMontoCondonacion(null);
				accionesCobranza.setReciboCondonacion(null);
				accionesCobranza.setRelDetalleCartera(new RelDetalleCartera(idRelDetalleCartera));
				guardar(accionesCobranza);
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"Error al guardar al ejecutarMasivoCobranza en el id_oper: " +idOper);
		}
	}
	
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobranza.CobranzaConsultasService#guardarCronCurrent()
	 */
	@SuppressWarnings("unchecked")
	public void guardarCronCurrent() throws FinanMadridException {
		try{
			Short currentCartera = 34;
			Integer currentEmpresa = 32;

			FmatfTHistoricoCartera fmatfTHistoricoCartera = (FmatfTHistoricoCartera) findUniqueByProperties(FmatfTHistoricoCartera.class, "activa = ? ", SiafaConstantes.ACTIVO);
			
			Date   fechaInicial = Parser.obtenerFechaRestandoOsumandoDias(new Date(), -1);
			String fechaString =  Parser.mkSFDate(fechaInicial, "dd/MM/yyyy");
			Date   fechaFinal =   Parser.mkDate(fechaString,"dd/MM/yyyy");
			
			List<Operaciones> consultalist = (List<Operaciones>) findByProperties(Operaciones.class, "trunc(fechaActivacion) = ? ",fechaFinal);
		
			for (Operaciones element : consultalist) {
				DetalleCartera detalleCarteraValidador = (DetalleCartera) findUniqueByProperties(DetalleCartera.class, "id.operaciones.idOper = ? and id.fmatfTHistoricoCartera.activa = ?  ", element.getIdOper(),SiafaConstantes.ACTIVO);
				if(detalleCarteraValidador == null){
					DetalleCartera detalleCartera = new DetalleCartera();

					detalleCartera.setCartera(new Cartera(currentCartera));
					log.info("current_cartera: "+currentCartera,ProcesosLog.IMPRIMIR_XML);
					
					detalleCartera.setId(new DetalleCarteraId());
					detalleCartera.getId().setFmatfTHistoricoCartera(new FmatfTHistoricoCartera(fmatfTHistoricoCartera.getIdCobranza()));
					detalleCartera.getId().setOperaciones(new Operaciones(element.getIdOper()));
					detalleCartera.setFechaVencimiento(null);
					detalleCartera.setMonto(0.0);
					detalleCartera.setImpagados(0L);
					guardar(detalleCartera);					
				}
			}
			Long maxIdRel = getMaxID(RelDetalleCartera.class, "idRelDetalleCartera");
			for (Operaciones element : consultalist) {
				RelDetalleCartera relDetalleCarteraValidador = (RelDetalleCartera) findUniqueByProperties(RelDetalleCartera.class, "detalleCartera.id.operaciones.idOper = ? and detalleCartera.id.fmatfTHistoricoCartera.activa = ? ", element.getIdOper(),SiafaConstantes.ACTIVO);
				if(relDetalleCarteraValidador == null){
					RelDetalleCartera relDetalleCartera = new RelDetalleCartera();
					relDetalleCartera.setIdRelDetalleCartera(maxIdRel++);
					relDetalleCartera.setDetalleCartera(new DetalleCartera());
					relDetalleCartera.getDetalleCartera().setId(new DetalleCarteraId());
					relDetalleCartera.getDetalleCartera().getId().setOperaciones(new Operaciones());
					relDetalleCartera.getDetalleCartera().getId().getOperaciones().setIdOper(element.getIdOper());
					relDetalleCartera.setFmatfTCatCobranza(new FmatfTCatCobranza((short) 1));
					relDetalleCartera.getDetalleCartera().getId().setFmatfTHistoricoCartera(new FmatfTHistoricoCartera(fmatfTHistoricoCartera.getIdCobranza()));
					relDetalleCartera.setEmpresasCartera(new EmpresasCartera());
					relDetalleCartera.getEmpresasCartera().setIdEmpresaCartera(currentEmpresa);
					log.info("current_empresa: "+currentEmpresa,ProcesosLog.IMPRIMIR_XML);
					fusionar(relDetalleCartera);		
				}
				
			}
			
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "msg.errSaveData");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobranza.CobranzaConsultasService#guardarRepartoCurrent(java.lang.Long, java.util.List)
	 */
	public void guardarRepartoCurrent(Long idCobranza,List <SqlWelcomeCarteraCobranza> lista) throws FinanMadridException {
		try{
			log.info("Guardado de Currrent RepartoDetalleCobranza..."+"||||||||",ProcesosLog.IMPRIMIR_XML);
			guardarCurrentRepartoDetalleCobranza(lista, idCobranza);
			log.info("Guardado de Currrent RelacionDetalleCobranza..."+"||||||||",ProcesosLog.IMPRIMIR_XML);
			guardarCurrentRepartoRelacionDetalleCobranza(lista, idCobranza);
			log.info("Reparto de  Currrent Cartera Finalizado con exito..."+"||||||||",ProcesosLog.IMPRIMIR_XML);

		} catch (Exception e) {
			throw new FinanMadridException(e, "msg.errSaveData");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobranza.CobranzaConsultasService#consultarCurrentUniverso()
	 */
	@SuppressWarnings("unchecked")
	public List <SqlWelcomeCarteraCobranza> consultarCurrentUniverso() throws FinanMadridException  {
		log.debug("consultarCurrentUniverso...");
		WelcomeCarteraCobranzaSqlFilter filter = new WelcomeCarteraCobranzaSqlFilter();
		List <SqlWelcomeCarteraCobranza> listaConsulta= (List <SqlWelcomeCarteraCobranza>) filterService.findBySqlFilter(filter);
		return listaConsulta;
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobranza.CobranzaConsultasService#guardarCurrentRepartoDetalleCobranza(java.util.List, java.lang.Long)
	 */
	public void guardarCurrentRepartoDetalleCobranza(List <SqlWelcomeCarteraCobranza> lista, Long maxIDhistorico) throws FinanMadridException  {
		log.debug("guardarCurrentRepartoDetalleCobranza...");
		Short current = 34;
		
		for (SqlWelcomeCarteraCobranza element : lista) {
			DetalleCartera detalleCartera = new DetalleCartera();

			detalleCartera.setCartera(new Cartera(current));
			log.info("current_cartera: "+current,ProcesosLog.IMPRIMIR_XML);
			
			detalleCartera.setId(new DetalleCarteraId());
			detalleCartera.getId().setFmatfTHistoricoCartera(new FmatfTHistoricoCartera(maxIDhistorico));
			detalleCartera.getId().setOperaciones(new Operaciones(element.getIdOper()));
			detalleCartera.setFechaVencimiento(null);
			detalleCartera.setMonto(0.0);
			detalleCartera.setImpagados(0L);
			guardar(detalleCartera);
		}
		
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobranza.CobranzaConsultasService#guardarCurrentRepartoRelacionDetalleCobranza(java.util.List, java.lang.Long)
	 */
	public void guardarCurrentRepartoRelacionDetalleCobranza(List <SqlWelcomeCarteraCobranza> lista, Long maxIDhistorico) throws FinanMadridException  {
		log.debug("guardarCurrentRepartoRelacionDetalleCobranza...");
		Long maxIdRel = getMaxID(RelDetalleCartera.class, "idRelDetalleCartera");;
		
		Integer current = 32;
		
		for (SqlWelcomeCarteraCobranza element : lista) {
			RelDetalleCartera relDetalleCartera = new RelDetalleCartera();
			relDetalleCartera.setIdRelDetalleCartera(maxIdRel++);
			relDetalleCartera.setDetalleCartera(new DetalleCartera());
			relDetalleCartera.getDetalleCartera().setId(new DetalleCarteraId());
			relDetalleCartera.getDetalleCartera().getId().setOperaciones(new Operaciones());
			relDetalleCartera.getDetalleCartera().getId().getOperaciones().setIdOper(element.getIdOper());
			relDetalleCartera.setFmatfTCatCobranza(new FmatfTCatCobranza((short) 1));
			relDetalleCartera.getDetalleCartera().getId().setFmatfTHistoricoCartera(new FmatfTHistoricoCartera(maxIDhistorico));
			relDetalleCartera.setEmpresasCartera(new EmpresasCartera());
			relDetalleCartera.getEmpresasCartera().setIdEmpresaCartera(current);
			log.info("current_empresa: "+current,ProcesosLog.IMPRIMIR_XML);
			fusionar(relDetalleCartera);
		}
		
	}
	
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobranza.CobranzaConsultasService#guardarRepartoDeCartera(java.util.Date, java.util.List)
	 */
	public void guardarRepartoDeCartera(Date dend,List <SqlRepartoCobranza> lista) throws FinanMadridException {
		try{
			log.info("Guardado de periodo cobranza... "+"||||||||",ProcesosLog.IMPRIMIR_XML);
				FmatfTHistoricoCartera fmatfTHistoricoCartera = guardarCambioPeriodoCobranza(dend);
			log.info("Guardado de RepartoDetalleCobranza..."+"||||||||",ProcesosLog.IMPRIMIR_XML);
				guardarRepartoDetalleCobranza(lista, fmatfTHistoricoCartera.getIdCobranza());
			log.info("Guardado de RelacionDetalleCobranza..."+"||||||||",ProcesosLog.IMPRIMIR_XML);
				guardarRepartoRelacionDetalleCobranza(lista, fmatfTHistoricoCartera.getIdCobranza());
			log.info("Reparto de Cartera Finalizado con exito..."+"||||||||",ProcesosLog.IMPRIMIR_XML);

		} catch (Exception e) {
			throw new FinanMadridException(e, "msg.errSaveData");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobranza.CobranzaConsultasService#guardarCambioPeriodoCobranza(java.util.Date)
	 */
	public FmatfTHistoricoCartera guardarCambioPeriodoCobranza(Date dend) throws FinanMadridException {
		try{
			closeCarteras();
			if (dend == null){
				Calendar cal = Calendar.getInstance();
				cal.add(Calendar.DAY_OF_MONTH, 30);
				dend = cal.getTime();
			}
			FmatfTHistoricoCartera icart = initCarteras(dend);
			return icart; 
		} catch (Exception e) {
			throw new FinanMadridException(e, "msg.errSaveData");
		}
	}
	
	/**
	 * cierra el periodo de la cobranza
	 */
	@SuppressWarnings("unchecked")
	private void closeCarteras() {
		List<FmatfTHistoricoCartera> hcends = (List<FmatfTHistoricoCartera>) findByProperty("activa", "S", FmatfTHistoricoCartera.class);
		for (FmatfTHistoricoCartera hcend : hcends) {
			hcend.setFechaSalida(new Date());
			hcend.setActiva("N");
			guardar(hcend);
		}
	}

	/**
	 * abre el periodo de la cobranza
	 * @param dend
	 * @return
	 * @throws FinanMadridException
	 */
	private FmatfTHistoricoCartera initCarteras(Date dend) throws FinanMadridException {
		FmatfTHistoricoCartera hcini = new FmatfTHistoricoCartera();
		hcini.setFechaEntrada(new Date());
		hcini.setFechaSalida(dend);
		hcini.setActiva(AperturaConstantes.ACTIVO);
		hcini.setIdCobranza(getMaxID(FmatfTHistoricoCartera.class, "idCobranza"));
		guardar(hcini);
		return hcini;
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobranza.CobranzaConsultasService#consultarUniversoRepartoCobranza()
	 */
	@SuppressWarnings("unchecked")
	public List <SqlRepartoCobranza> consultarUniversoRepartoCobranza() throws FinanMadridException  {
		log.debug("consultarUniversoRepartoCobranza...");
		CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.CREDITOS_SIN_ASIGNACION_MORATORIA);
		RepartoCobranzaSqlFilter filter = new RepartoCobranzaSqlFilter(catParametros.getValor());
		List <SqlRepartoCobranza> listaConsulta= (List <SqlRepartoCobranza>) filterService.findBySqlFilter(filter);
		return listaConsulta;
	}
	
	

	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobranza.CobranzaConsultasService#ejecutarRepartoDetalleCobranza(java.util.List, java.lang.Long)
	 */
	public void guardarRepartoDetalleCobranza(List <SqlRepartoCobranza> lista, Long maxIDhistorico) throws FinanMadridException  {
		log.debug("guardarRepartoDetalleCobranza...");
		Short finanmadrid30 = 7;
		Short finanmadrid60 = 8;
		Short finanmadrid90 = 9;
		Short cuotaMinima = 5;
		Short aclaracionDePagos = 30;
		Short mayorTresImpagos = 6;
		Short retirados = 12;
		Short fallidos = 31;
		
		
		for (SqlRepartoCobranza element : lista) {
			DetalleCartera detalleCartera = new DetalleCartera();

			
			// evaluamos el uico estatus y el resto se trata conforme al nuevo algoritmo
			if(EstatusOperacion.VEHICULO_RETIRADO.getClave().equals(element.getCveStatus())){
				detalleCartera.setCartera(new Cartera(retirados));
				log.info("retirados_cartera: "+retirados,ProcesosLog.IMPRIMIR_XML);

			}else if(EstatusOperacion.FALLIDO.getClave().equals(element.getCveStatus())){ 
				detalleCartera.setCartera(new Cartera(fallidos));
				log.info("fallidos: "+fallidos,ProcesosLog.IMPRIMIR_XML);

			}else{
				// la validacion se asegura de omitir los montos menos a 100 pesos y los contratos de cartera CARTERA_NO_UTIL; mientars que
				// dependiendo del numero de recibos se asentaran en las condiciones de RecibosImpagados
				
				if(SiafaConstantes.UNO_LONG.equals(element.getRecibosImpagados()) && 
						element.getSaldosImpagados() >= SiafaConstantes.MONTO_MINIMO_COBRANZA && 
							SiafaConstantes.CARTERA_UTIL.equals(element.getDeterminarVolumenCartera())){
					
					detalleCartera.setCartera(new Cartera(finanmadrid30));
					log.info("finanmadrid30_cartera: "+finanmadrid30,ProcesosLog.IMPRIMIR_XML);
					
				}else if(SiafaConstantes.DOS_LONG.equals(element.getRecibosImpagados())&& 
							element.getSaldosImpagados() >= SiafaConstantes.MONTO_MINIMO_COBRANZA && 
								SiafaConstantes.CARTERA_UTIL.equals(element.getDeterminarVolumenCartera())){
					
					detalleCartera.setCartera(new Cartera(finanmadrid60));
					log.info("finanmadrid60_cartera: "+finanmadrid60,ProcesosLog.IMPRIMIR_XML);

				}else if(SiafaConstantes.TRES_LONG.equals(element.getRecibosImpagados()) && 
							element.getSaldosImpagados() >= SiafaConstantes.MONTO_MINIMO_COBRANZA && 
								SiafaConstantes.CARTERA_UTIL.equals(element.getDeterminarVolumenCartera())){
					
					detalleCartera.setCartera(new Cartera(finanmadrid90));
					log.info("finanmadrid90_cartera: "+finanmadrid90,ProcesosLog.IMPRIMIR_XML);

				}else if(SiafaConstantes.TRES_LONG < element.getRecibosImpagados() && 
						element.getSaldosImpagados() >= SiafaConstantes.MONTO_MINIMO_COBRANZA && 
						SiafaConstantes.CARTERA_UTIL.equals(element.getDeterminarVolumenCartera())){
			
					detalleCartera.setCartera(new Cartera(mayorTresImpagos));
					log.info("mayorTresImpagos_cartera: "+mayorTresImpagos,ProcesosLog.IMPRIMIR_XML);

				}else if(element.getSaldosImpagados() < SiafaConstantes.MONTO_MINIMO_COBRANZA && 
							SiafaConstantes.CARTERA_UTIL.equals(element.getDeterminarVolumenCartera())){
					
					detalleCartera.setCartera(new Cartera(cuotaMinima));
					log.info("cuotaMinima_cartera: "+cuotaMinima,ProcesosLog.IMPRIMIR_XML);

				}else if(SiafaConstantes.CARTERA_NO_UTIL.equals(element.getDeterminarVolumenCartera())){
					
					detalleCartera.setCartera(new Cartera(aclaracionDePagos));
					log.info("aclaracionDePagos_cartera: "+aclaracionDePagos,ProcesosLog.IMPRIMIR_XML);
					
				}
				
			}
			
			
//			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.CANDADO_COBRANZA_CURRENT_COVID_ABRIL);
//			if("ACTIVO".equals(catParametros.getValor())){
//				FmatfTContingenciaDetalle fmatfTContingenciaDetalle = (FmatfTContingenciaDetalle) findUniqueByProperties(FmatfTContingenciaDetalle.class, "operaciones.idOper = ? and fechaInicio = ? and meses = 6 ", element.getIdOper(),Parser.mkDate("01/04/2020"));
//				if(fmatfTContingenciaDetalle != null){
//					Short current = 34;
//					detalleCartera.setCartera(new Cartera(current));
//					log.info("current_cartera: "+current,ProcesosLog.IMPRIMIR_XML);
//				}				
//			}
//			CatParametros catParametros2 = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.CANDADO_COBRANZA_CURRENT_COVID_MAYO);
//			if("ACTIVO".equals(catParametros2.getValor())){
//				FmatfTContingenciaDetalle fmatfTContingenciaDetalle = (FmatfTContingenciaDetalle) findUniqueByProperties(FmatfTContingenciaDetalle.class, "operaciones.idOper = ? and fechaInicio = ? and meses = 6 ", element.getIdOper(),Parser.mkDate("01/05/2020"));
//				if(fmatfTContingenciaDetalle != null){
//					Short current = 34;
//					detalleCartera.setCartera(new Cartera(current));
//					log.info("current_cartera: "+current,ProcesosLog.IMPRIMIR_XML);
//				}				
//			}
			detalleCartera.setId(new DetalleCarteraId());
			detalleCartera.getId().setFmatfTHistoricoCartera(new FmatfTHistoricoCartera(maxIDhistorico));
			detalleCartera.getId().setOperaciones(new Operaciones(element.getIdOper()));
			detalleCartera.setFechaVencimiento(element.getFechaRia());
			detalleCartera.setMonto(element.getSaldosImpagados());
			detalleCartera.setImpagados(element.getRecibosImpagados());
			guardar(detalleCartera);
		}
		
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobranza.CobranzaConsultasService#ejecutarRepartoRelacionDetalleCobranza(java.util.List, java.lang.Long)
	 */
	public void guardarRepartoRelacionDetalleCobranza(List <SqlRepartoCobranza> lista, Long maxIDhistorico) throws FinanMadridException  {
		log.debug("guardarRepartoRelacionDetalleCobranza...");
		Long maxIdRel = getMaxID(RelDetalleCartera.class, "idRelDetalleCartera");;
		
		Integer finanmadrid30 = 1;
		Integer finanmadrid60 = 2;
		Integer finanmadrid90 = 3;
		Integer cuotaMinima = 9;
		Integer aclaracionDePagos = 28;
		Integer mayorTresImpagos = 14;
		Integer retirados = 16;
		Integer fallidos = 29;
		
		for (SqlRepartoCobranza element : lista) {
			RelDetalleCartera relDetalleCartera = new RelDetalleCartera();
			relDetalleCartera.setIdRelDetalleCartera(maxIdRel++);
			relDetalleCartera.setDetalleCartera(new DetalleCartera());
			relDetalleCartera.getDetalleCartera().setId(new DetalleCarteraId());
			relDetalleCartera.getDetalleCartera().getId().setOperaciones(new Operaciones());
			relDetalleCartera.getDetalleCartera().getId().getOperaciones().setIdOper(element.getIdOper());
			relDetalleCartera.setFmatfTCatCobranza(new FmatfTCatCobranza((short) 1));
			relDetalleCartera.getDetalleCartera().getId().setFmatfTHistoricoCartera(new FmatfTHistoricoCartera(maxIDhistorico));
			relDetalleCartera.setEmpresasCartera(new EmpresasCartera());
			
					
			// evaluamos el uico estatus y el resto se trata conforme al nuevo algoritmo
			if(EstatusOperacion.VEHICULO_RETIRADO.getClave().equals(element.getCveStatus())){
				relDetalleCartera.getEmpresasCartera().setIdEmpresaCartera(retirados);
				log.info("retirados_empresa: "+retirados,ProcesosLog.IMPRIMIR_XML);

			}else if(EstatusOperacion.FALLIDO.getClave().equals(element.getCveStatus())){
				relDetalleCartera.getEmpresasCartera().setIdEmpresaCartera(fallidos);
				log.info("fallidos: "+fallidos,ProcesosLog.IMPRIMIR_XML);

			}else{
			
			
					if(SiafaConstantes.FINAN_30.equals(element.getRecibosImpagados()) && 
							element.getSaldosImpagados() >= SiafaConstantes.MONTO_MINIMO_COBRANZA && 
							SiafaConstantes.CARTERA_UTIL.equals(element.getDeterminarVolumenCartera()) ){
						
						relDetalleCartera.getEmpresasCartera().setIdEmpresaCartera(finanmadrid30);
						log.info("finanmadrid30_empresa: "+finanmadrid30,ProcesosLog.IMPRIMIR_XML);
						
					}else if(SiafaConstantes.FINAN_60.equals(element.getRecibosImpagados()) && 
							element.getSaldosImpagados() >= SiafaConstantes.MONTO_MINIMO_COBRANZA && 
								SiafaConstantes.CARTERA_UTIL.equals(element.getDeterminarVolumenCartera())){
						
						relDetalleCartera.getEmpresasCartera().setIdEmpresaCartera(finanmadrid60);
						log.info("finanmadrid60_empresa: "+finanmadrid60,ProcesosLog.IMPRIMIR_XML);
						
					}else if(SiafaConstantes.FINAN_90.equals(element.getRecibosImpagados()) && 
							element.getSaldosImpagados() >= SiafaConstantes.MONTO_MINIMO_COBRANZA && 
								SiafaConstantes.CARTERA_UTIL.equals(element.getDeterminarVolumenCartera())){
						
						relDetalleCartera.getEmpresasCartera().setIdEmpresaCartera(finanmadrid90);
						log.info("finanmadrid90_empresa: "+finanmadrid90,ProcesosLog.IMPRIMIR_XML);
							
					}else if(SiafaConstantes.TRES_LONG < element.getRecibosImpagados() && 
							element.getSaldosImpagados() >= SiafaConstantes.MONTO_MINIMO_COBRANZA && 
							SiafaConstantes.CARTERA_UTIL.equals(element.getDeterminarVolumenCartera())){
					
						relDetalleCartera.getEmpresasCartera().setIdEmpresaCartera(mayorTresImpagos);
						log.info("mayorTresImpagos_empresa: "+mayorTresImpagos,ProcesosLog.IMPRIMIR_XML);
					
					}else if(element.getSaldosImpagados() < SiafaConstantes.MONTO_MINIMO_COBRANZA && 
							SiafaConstantes.CARTERA_UTIL.equals(element.getDeterminarVolumenCartera())){
					
						relDetalleCartera.getEmpresasCartera().setIdEmpresaCartera(cuotaMinima);
						log.info("cuotaMinima_empresa: "+cuotaMinima,ProcesosLog.IMPRIMIR_XML);
						
					}else if(SiafaConstantes.CARTERA_NO_UTIL.equals(element.getDeterminarVolumenCartera())){
						
						relDetalleCartera.getEmpresasCartera().setIdEmpresaCartera(aclaracionDePagos);
						log.info("aclaracionDePagos_empresa: "+aclaracionDePagos,ProcesosLog.IMPRIMIR_XML);
		
					}
			
			}
		 	
//			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.CANDADO_COBRANZA_CURRENT_COVID_ABRIL);
//			if("ACTIVO".equals(catParametros.getValor())){
//				FmatfTContingenciaDetalle fmatfTContingenciaDetalle = (FmatfTContingenciaDetalle) findUniqueByProperties(FmatfTContingenciaDetalle.class, "operaciones.idOper = ? and fechaInicio = ? and meses = 6 ", element.getIdOper(),Parser.mkDate("01/04/2020"));
//					if(fmatfTContingenciaDetalle != null){
//					Integer current = 32;
//					relDetalleCartera.getEmpresasCartera().setIdEmpresaCartera(current);
//					log.info("current_empresa: "+current,ProcesosLog.IMPRIMIR_XML);
//					
//				}				
//			}
//			
//			CatParametros catParametros2 = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.CANDADO_COBRANZA_CURRENT_COVID_MAYO);
//			if("ACTIVO".equals(catParametros2.getValor())){
//				FmatfTContingenciaDetalle fmatfTContingenciaDetalle = (FmatfTContingenciaDetalle) findUniqueByProperties(FmatfTContingenciaDetalle.class, "operaciones.idOper = ? and fechaInicio = ? and meses = 6 ", element.getIdOper(),Parser.mkDate("01/05/2020"));
//					if(fmatfTContingenciaDetalle != null){
//					Integer current = 32;
//					relDetalleCartera.getEmpresasCartera().setIdEmpresaCartera(current);
//					log.info("current_empresa: "+current,ProcesosLog.IMPRIMIR_XML);
//				}				
//			}
			
			
			//relDetalleCartera.setCobradores(new Cobradores());
			fusionar(relDetalleCartera);
		}
		
	}
	@SuppressWarnings({ "finally", "unchecked" })
	public List<SqlSaldosCobranza> consultaSaldosCob() throws FinanMadridException {
		log.debug("Consultando consultaCustomers...");
		List <SqlSaldosCobranza> listaCustomers =new ArrayList<SqlSaldosCobranza>();
		try {
			SqlSaldosCobranzaSqlFilter filter = new SqlSaldosCobranzaSqlFilter();
			listaCustomers = (List <SqlSaldosCobranza>) filterService.findBySqlFilter(filter);
			log.info("lista con "+listaCustomers.size()+": Elementos...");
		} catch (Exception e) {
			e.printStackTrace();
//			throw new FinanMadridException(e, "error.general", "Error en consultaCustomers.");
		}finally{
			if(listaCustomers!=null && listaCustomers.size()>0)
				return listaCustomers;
			else
				return new ArrayList<SqlSaldosCobranza>();
		}
	}	
	@SuppressWarnings({ "finally", "unchecked" })
	public List<SqlDemograficosCobranza> consultaDemograficosCob() throws FinanMadridException {
		log.debug("Consultando consultaCustomers...");
		List <SqlDemograficosCobranza> listaCustomers =new ArrayList<SqlDemograficosCobranza>();
		try {
			SqlDemograficosCobranzaSqlFilter filter = new SqlDemograficosCobranzaSqlFilter();
			listaCustomers =(List <SqlDemograficosCobranza>) filterService.findBySqlFilter(filter);
			log.info("lista con "+listaCustomers.size()+": Elementos...");
//			return listaCustomers;
		} catch (Exception e) {
			e.printStackTrace();
//			throw new FinanMadridException(e, "error.general", "Error en consultaCustomers.");
		}finally{
			if(listaCustomers!=null && listaCustomers.size()>0)
				return listaCustomers;
			else
				return new ArrayList<SqlDemograficosCobranza>();
		}
	}
	public String consultarPathArchivos(String clave) throws FinanMadridException {
		log.debug("consultarPathArchivos Reportes Pld...");
		
		try {
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", clave);
			if(catParametros==null)
				return "";
			else
				return catParametros.getValor();
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en guardarDictamenPLD.");
		}
	}
	public String convertirFechaString(Date date){
		   return new SimpleDateFormat("yyyyMMdd").format(date);
		}
	@SuppressWarnings({ "finally", "unchecked" })
	public List<SqlCargaInicialCobranza> consultaDatosIniciales() throws FinanMadridException {
		log.debug("Consultando consultaCustomers...");
		List <SqlCargaInicialCobranza> listaCustomers =new ArrayList<SqlCargaInicialCobranza>();
		try {
			SqlCargaInicialCobranzaSqlFilter filter = new SqlCargaInicialCobranzaSqlFilter();
			listaCustomers =(List <SqlCargaInicialCobranza>) filterService.findBySqlFilter(filter);
			log.info("lista con "+listaCustomers.size()+": Elementos...");
//			return listaCustomers;
		} catch (Exception e) {
			e.printStackTrace();
//			throw new FinanMadridException(e, "error.general", "Error en consultaCustomers.");
		}finally{
			if(listaCustomers!=null && listaCustomers.size()>0)
				return listaCustomers;
			else
				return new ArrayList<SqlCargaInicialCobranza>();
		}
	}
	@SuppressWarnings("finally")
	public String cargarArchivoCobra(boolean envioFtp, String path, String pathFtp, Date fechaNombreArchivo,String tipoArchivo,boolean completo)throws FinanMadridException{
		System.out.println("Generando archivo COBRA: " + tipoArchivo );
		int respuesta=0;
		String nombreArchivo ="";
		List<SqlSaldosCobranza> listaSaldos = new ArrayList<SqlSaldosCobranza>(); 
		List <SqlDemograficosCobranza> listaDemog = new ArrayList<SqlDemograficosCobranza>(); 
		List <SqlCargaInicialCobranza> listaInicial = new ArrayList<SqlCargaInicialCobranza>(); 
		try {
				if("Saldo".equals(tipoArchivo)){
					listaSaldos=(List<SqlSaldosCobranza>)consultaSaldosCob();
					System.out.println("Consulta Saldo devuelve : " + listaSaldos.size() + "registros " );
					if(listaSaldos.size()>0){
						nombreArchivo= "FNMSALDOS.COBRANZA."+ convertirFechaString(fechaNombreArchivo) ;
						respuesta =FileCobra.generarArchivoTxt("",path,nombreArchivo , listaSaldos,completo);
					}else 
						respuesta =2;
				}else if("Inicial".equals(tipoArchivo)){
					listaInicial=(List<SqlCargaInicialCobranza>)consultaDatosIniciales() ;
					System.out.println("Consulta Inicial devuelve : " + listaInicial.size() + "registros " );
					if(listaInicial.size()>0){
						nombreArchivo="FNMCARGAINICIAL.COBRANZA."+ convertirFechaString(fechaNombreArchivo) ;
						respuesta =FileCobra.generarArchivoIniTxt("",path,nombreArchivo , listaInicial);
					}else{
						respuesta =2;;
					}
					
				}else{
					listaDemog=(List<SqlDemograficosCobranza>)consultaDemograficosCob() ;
					System.out.println("Consulta Demog devuelve : " + listaDemog.size() + "registros " );
					if(listaDemog.size()>0){
						nombreArchivo="FNMDEMOGRAFICOSCOBRANZA."+ convertirFechaString(fechaNombreArchivo) ;
						respuesta =FileCobra.generarArchivoDemoTxt("",path,nombreArchivo , listaDemog);
					}else{
						respuesta =2;;
					}
					
				}
				
				if (respuesta==0 &&envioFtp){
					InputStream input = null;
					log.info("PROCESO: ARCHIVO COBRA" + "GENERA ARCHIVO:" + nombreArchivo + " CORRECTO");
					try {
						input = ArchivoUtil.obtenerInputStream(path, nombreArchivo+".txt");

						FtpSClient ftpServiceClient = (FtpSClient) serverClientLocator.getService(Servicios.COBRA, TipoServicio.SFTP,ProveedorServicio.CIBANCO);
						ftpServiceClient.enviarArchivo(pathFtp,  nombreArchivo+ ".txt", input);;
						log.info("PROCESO: ARCHIVO COBRA" + "ENVIA FTP ARCHIVO:" + nombreArchivo + " CORRECTO");
						
					} finally {
						if (input != null) {
							input.close();
						}
					}
				}
			
		} catch (Exception e) {
			e.printStackTrace();
			respuesta =2;
		}finally{

			if(respuesta==0)
				return path+nombreArchivo+".txt";
			else
				return "ERROR_ARCHIVO";
		}
	}
	/*
	 * 
	 */
	@SuppressWarnings("unchecked")
	public void guardarIndividualCalculadoAsignado(Long idUsuario, String fechaEntrada,Long idOper, Long numeroRecibo) throws ValidationException,FinanMadridException {
		try {
 			Long conteoOperaciones = SiafaConstantes.CERO_LONG;
			
 			
 			IndividualAsignaCondonaMoratoriosSqlFilter  filter =new IndividualAsignaCondonaMoratoriosSqlFilter(fechaEntrada,idOper,numeroRecibo);
			List <SqlMasivoAsignaCondonaMoratorios> lista = (List <SqlMasivoAsignaCondonaMoratorios>) filterService.findBySqlFilter(filter);
			if(!lista.isEmpty()){
				
				for (SqlMasivoAsignaCondonaMoratorios element : lista) {
					
					conteoOperaciones++;
		
							if(	element.getId().getNumeroRecibo().equals(element.getNumeroReciboAnterior()) && 
									element.getPendienteTotal().equals(element.getPendienteAnterior()) &&
									element.getId().getIdOper().equals(element.getIdOperAnterior()) ){
								
								
								
								FmatfTimpagoMoraCalculado consultaCalculado =(FmatfTimpagoMoraCalculado)findUniqueByProperties(FmatfTimpagoMoraCalculado.class
										, "idImpagoMoraCalculado = ?  ", element.getIdImpagoMoraCalculadoAnterior());
								
										consultaCalculado.setCatUsuarios(new CatUsuarios(idUsuario));
										consultaCalculado.setFecha(new Date());
										consultaCalculado.setImporte(element.getImporte());
										consultaCalculado.setIva(element.getIva());
										consultaCalculado.setMontoCalculado(element.getMontoCalculadoAlVuelo());
										consultaCalculado.setNumeroRecibo(element.getId().getNumeroRecibo());
										consultaCalculado.setOperaciones(new Operaciones(element.getId().getIdOper()));
										consultaCalculado.setPendiente(element.getPendienteTotal());
										consultaCalculado.setDiasCalculo(element.getDiasCalculo());
										consultaCalculado.setFechaInicioCalculo(element.getFechaInicioCalculo());
										consultaCalculado.setFechaFinCalculo(element.getFechaFinCalculo());
										guardar(consultaCalculado);								
										
							}else{

									FmatfTimpagoMoraCalculado fmatfTimpagoMoraCalculado = new FmatfTimpagoMoraCalculado();
									fmatfTimpagoMoraCalculado.setCatUsuarios(new CatUsuarios(idUsuario));
									fmatfTimpagoMoraCalculado.setFecha(new Date());
									fmatfTimpagoMoraCalculado.setImporte(element.getImporte());
									fmatfTimpagoMoraCalculado.setIva(element.getIva());
									fmatfTimpagoMoraCalculado.setMontoCalculado(element.getMontoCalculadoAlVuelo());
									fmatfTimpagoMoraCalculado.setNumeroRecibo(element.getId().getNumeroRecibo());
									fmatfTimpagoMoraCalculado.setOperaciones(new Operaciones(element.getId().getIdOper()));
									fmatfTimpagoMoraCalculado.setPendiente(element.getPendienteTotal());
									fmatfTimpagoMoraCalculado.setDiasCalculo(element.getDiasCalculo());
									fmatfTimpagoMoraCalculado.setFechaInicioCalculo(element.getFechaInicioCalculo());
									fmatfTimpagoMoraCalculado.setFechaFinCalculo(element.getFechaFinCalculo());
									guardar(fmatfTimpagoMoraCalculado);			
							}
						}
				System.out.println("Operacion ejecutada con "+conteoOperaciones+" datos");				
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"Error guardarMasivoCalculadoAsignado ");
		}
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobranza.CobranzaConsultasService#guardarMasivoCalculadoAsignado(java.lang.Long, java.lang.Long, java.lang.String)
	 */
	@SuppressWarnings("unchecked")
	public void guardarMasivoCalculadoAsignado(Long idUsuario, Long idBucket, String fechaEntrada) throws ValidationException,FinanMadridException {
		try {
 			Long conteoOperaciones = SiafaConstantes.CERO_LONG;
			
 			MasivoAsignaCondonaMoratoriosSqlFilter  filter =new MasivoAsignaCondonaMoratoriosSqlFilter(idBucket,fechaEntrada);
			List <SqlMasivoAsignaCondonaMoratorios> lista = (List <SqlMasivoAsignaCondonaMoratorios>) filterService.findBySqlFilter(filter);
			if(!lista.isEmpty()){
				
				for (SqlMasivoAsignaCondonaMoratorios element : lista) {
					
					Double interesRestado = 0.0;
					Double ivaRestado = 0.0;
					
//					Double importePenalizaciones = 0.0;
					Penalizaciones consultaPenalizaciones = null;
					
							conteoOperaciones++;
		
							if(	element.getId().getNumeroRecibo().equals(element.getNumeroReciboAnterior()) && 
									element.getPendienteTotal().equals(element.getPendienteAnterior()) &&
									element.getId().getIdOper().equals(element.getIdOperAnterior()) ){
								
								
								
								FmatfTimpagoMoraCalculado consultaCalculado =(FmatfTimpagoMoraCalculado)findUniqueByProperties(FmatfTimpagoMoraCalculado.class
										, "idImpagoMoraCalculado = ?  ", element.getIdImpagoMoraCalculadoAnterior());
								
										consultaCalculado.setCatUsuarios(new CatUsuarios(idUsuario));
										consultaCalculado.setFecha(new Date());
										consultaCalculado.setImporte(element.getImporte());
										consultaCalculado.setIva(element.getIva());
										consultaCalculado.setMontoCalculado(element.getMontoCalculadoAlVuelo());
										consultaCalculado.setNumeroRecibo(element.getId().getNumeroRecibo());
										consultaCalculado.setOperaciones(new Operaciones(element.getId().getIdOper()));
										consultaCalculado.setPendiente(element.getPendienteTotal());
										consultaCalculado.setDiasCalculo(element.getDiasCalculo());
										consultaCalculado.setFechaInicioCalculo(element.getFechaInicioCalculo());
										consultaCalculado.setFechaFinCalculo(element.getFechaFinCalculo());
										guardar(consultaCalculado);								
										
										interesRestado = element.getMontoTotalPorReciboInteres() - element.getImportEaRestar();
										ivaRestado = element.getMontoTotalPorReciboIva() - element.getIvAaRestar();
										
										if(interesRestado != null){
											interesRestado = Parser.round2(interesRestado);
										}
										if(ivaRestado != null){
											ivaRestado = Parser.round2(ivaRestado);
										}
										
										consultaPenalizaciones =(Penalizaciones)findUniqueByProperties(Penalizaciones.class
												, "operaciones.idOper = ? and aux1 = ?  ", element.getId().getIdOper(),element.getId().getNumeroRecibo());
										
										
										if(consultaPenalizaciones != null){
											if(consultaPenalizaciones.getAudUsuario() == null){
												if(consultaPenalizaciones != null){
														consultaPenalizaciones.setAudFecha(new Date());
														consultaPenalizaciones.setAudUsuario(null);
														consultaPenalizaciones.setAux1(element.getId().getNumeroRecibo());
														consultaPenalizaciones.setCatTiposPenalizacion(new CatTiposPenalizacion(SiafaConstantes.DOS_LONG ));
														consultaPenalizaciones.setFechaVigencia(new Date());
														consultaPenalizaciones.setImporte(interesRestado);
														consultaPenalizaciones.setImporteAnterior(0.0);
														consultaPenalizaciones.setIva(ivaRestado);
														consultaPenalizaciones.setOperaciones(new Operaciones(element.getId().getIdOper()));
														consultaPenalizaciones.setAudUsuarioMasivo(idUsuario);
														guardar(consultaPenalizaciones);
													
												}else{
													Penalizaciones penalizaciones = new Penalizaciones();
													
													penalizaciones.setAudFecha(new Date());
													penalizaciones.setAudUsuario(null);
													penalizaciones.setAux1(element.getId().getNumeroRecibo());
													penalizaciones.setCatTiposPenalizacion(new CatTiposPenalizacion(SiafaConstantes.DOS_LONG ));
													penalizaciones.setFechaVigencia(new Date());
													penalizaciones.setImporte(interesRestado);
													penalizaciones.setImporteAnterior(0.0);
													penalizaciones.setIva(ivaRestado);
													penalizaciones.setOperaciones(new Operaciones(element.getId().getIdOper()));
													penalizaciones.setAudUsuarioMasivo(idUsuario);
													guardar(penalizaciones);
												}
											}
										}else{
													Penalizaciones penalizaciones = new Penalizaciones();
													
													penalizaciones.setAudFecha(new Date());
													penalizaciones.setAudUsuario(null);
													penalizaciones.setAux1(element.getId().getNumeroRecibo());
													penalizaciones.setCatTiposPenalizacion(new CatTiposPenalizacion(SiafaConstantes.DOS_LONG ));
													penalizaciones.setFechaVigencia(new Date());
													penalizaciones.setImporte(interesRestado);
													penalizaciones.setImporteAnterior(0.0);
													penalizaciones.setIva(ivaRestado);
													penalizaciones.setOperaciones(new Operaciones(element.getId().getIdOper()));
													penalizaciones.setAudUsuarioMasivo(idUsuario);
													guardar(penalizaciones);
										}
										

										
										
										
										
//										importePenalizaciones = Parser.round2(consultaPenalizaciones.getImporte());
//										
//										if(importePenalizaciones.equals(0.0)){
//													if(consultaPenalizaciones != null){
//														consultaPenalizaciones.setAudFecha(new Date());
//														consultaPenalizaciones.setAudUsuario(null);
//														consultaPenalizaciones.setAux1(element.getId().getNumeroRecibo());
//														consultaPenalizaciones.setCatTiposPenalizacion(new CatTiposPenalizacion(SiafaConstantes.DOS_LONG ));
//														consultaPenalizaciones.setFechaVigencia(new Date());
//														consultaPenalizaciones.setImporte(interesRestado);
//														consultaPenalizaciones.setImporteAnterior(0.0);
//														consultaPenalizaciones.setIva(ivaRestado);
//														consultaPenalizaciones.setOperaciones(new Operaciones(element.getId().getIdOper()));
//														guardar(consultaPenalizaciones);
//													
//												}else{
//													Penalizaciones penalizaciones = new Penalizaciones();
//													
//													penalizaciones.setAudFecha(new Date());
//													penalizaciones.setAudUsuario(null);
//													penalizaciones.setAux1(element.getId().getNumeroRecibo());
//													penalizaciones.setCatTiposPenalizacion(new CatTiposPenalizacion(SiafaConstantes.DOS_LONG ));
//													penalizaciones.setFechaVigencia(new Date());
//													penalizaciones.setImporte(interesRestado);
//													penalizaciones.setImporteAnterior(0.0);
//													penalizaciones.setIva(ivaRestado);
//													penalizaciones.setOperaciones(new Operaciones(element.getId().getIdOper()));
//													guardar(penalizaciones);
//												}
//										}else if(interesRestado > Parser.round2(importePenalizaciones)){
//											System.out.println("no se actualiza porque el asignado es menor al calculado por la pantalla individual");					
//										}else{
//												if(consultaPenalizaciones != null){
//														consultaPenalizaciones.setAudFecha(new Date());
//														consultaPenalizaciones.setAudUsuario(null);
//														consultaPenalizaciones.setAux1(element.getId().getNumeroRecibo());
//														consultaPenalizaciones.setCatTiposPenalizacion(new CatTiposPenalizacion(SiafaConstantes.DOS_LONG ));
//														consultaPenalizaciones.setFechaVigencia(new Date());
//														consultaPenalizaciones.setImporte(interesRestado);
//														consultaPenalizaciones.setImporteAnterior(0.0);
//														consultaPenalizaciones.setIva(ivaRestado);
//														consultaPenalizaciones.setOperaciones(new Operaciones(element.getId().getIdOper()));
//														guardar(consultaPenalizaciones);
//													
//												}else{
//													Penalizaciones penalizaciones = new Penalizaciones();
//													
//													penalizaciones.setAudFecha(new Date());
//													penalizaciones.setAudUsuario(null);
//													penalizaciones.setAux1(element.getId().getNumeroRecibo());
//													penalizaciones.setCatTiposPenalizacion(new CatTiposPenalizacion(SiafaConstantes.DOS_LONG ));
//													penalizaciones.setFechaVigencia(new Date());
//													penalizaciones.setImporte(interesRestado);
//													penalizaciones.setImporteAnterior(0.0);
//													penalizaciones.setIva(ivaRestado);
//													penalizaciones.setOperaciones(new Operaciones(element.getId().getIdOper()));
//													guardar(penalizaciones);
//												}
//										}
										
										
					

					
							}else{

									FmatfTimpagoMoraCalculado fmatfTimpagoMoraCalculado = new FmatfTimpagoMoraCalculado();
									fmatfTimpagoMoraCalculado.setCatUsuarios(new CatUsuarios(idUsuario));
									fmatfTimpagoMoraCalculado.setFecha(new Date());
									fmatfTimpagoMoraCalculado.setImporte(element.getImporte());
									fmatfTimpagoMoraCalculado.setIva(element.getIva());
									fmatfTimpagoMoraCalculado.setMontoCalculado(element.getMontoCalculadoAlVuelo());
									fmatfTimpagoMoraCalculado.setNumeroRecibo(element.getId().getNumeroRecibo());
									fmatfTimpagoMoraCalculado.setOperaciones(new Operaciones(element.getId().getIdOper()));
									fmatfTimpagoMoraCalculado.setPendiente(element.getPendienteTotal());
									fmatfTimpagoMoraCalculado.setDiasCalculo(element.getDiasCalculo());
									fmatfTimpagoMoraCalculado.setFechaInicioCalculo(element.getFechaInicioCalculo());
									fmatfTimpagoMoraCalculado.setFechaFinCalculo(element.getFechaFinCalculo());
									guardar(fmatfTimpagoMoraCalculado);			
									
									
									consultaPenalizaciones =(Penalizaciones)findUniqueByProperties(Penalizaciones.class
											, "operaciones.idOper = ? and aux1 = ?  ", element.getId().getIdOper(),element.getId().getNumeroRecibo());
									
									if(consultaPenalizaciones != null){
										if(consultaPenalizaciones.getAudUsuario() == null){
											if(consultaPenalizaciones != null){
												consultaPenalizaciones.setAudFecha(new Date());
												consultaPenalizaciones.setAudUsuario(null);
												consultaPenalizaciones.setAux1(element.getId().getNumeroRecibo());
												consultaPenalizaciones.setCatTiposPenalizacion(new CatTiposPenalizacion(SiafaConstantes.DOS_LONG ));
												consultaPenalizaciones.setFechaVigencia(new Date());
												consultaPenalizaciones.setImporte(element.getMontoTotalPorReciboInteres());
												consultaPenalizaciones.setImporteAnterior(0.0);
												consultaPenalizaciones.setIva(element.getMontoTotalPorReciboIva());
												consultaPenalizaciones.setOperaciones(new Operaciones(element.getId().getIdOper()));
												consultaPenalizaciones.setAudUsuarioMasivo(idUsuario);
												guardar(consultaPenalizaciones);
											}else{
												Penalizaciones penalizaciones = new Penalizaciones();
												
												penalizaciones.setAudFecha(new Date());
												penalizaciones.setAudUsuario(null);
												penalizaciones.setAux1(element.getId().getNumeroRecibo());
												penalizaciones.setCatTiposPenalizacion(new CatTiposPenalizacion(SiafaConstantes.DOS_LONG ));
												penalizaciones.setFechaVigencia(new Date());
												penalizaciones.setImporte(element.getMontoTotalPorReciboInteres());
												penalizaciones.setImporteAnterior(0.0);
												penalizaciones.setIva(element.getMontoTotalPorReciboIva());
												penalizaciones.setOperaciones(new Operaciones(element.getId().getIdOper()));
												penalizaciones.setAudUsuarioMasivo(idUsuario);
												guardar(penalizaciones);
											}
										
										}
									}else{
												Penalizaciones penalizaciones = new Penalizaciones();
												
												penalizaciones.setAudFecha(new Date());
												penalizaciones.setAudUsuario(null);
												penalizaciones.setAux1(element.getId().getNumeroRecibo());
												penalizaciones.setCatTiposPenalizacion(new CatTiposPenalizacion(SiafaConstantes.DOS_LONG ));
												penalizaciones.setFechaVigencia(new Date());
												penalizaciones.setImporte(element.getMontoTotalPorReciboInteres());
												penalizaciones.setImporteAnterior(0.0);
												penalizaciones.setIva(element.getMontoTotalPorReciboIva());
												penalizaciones.setOperaciones(new Operaciones(element.getId().getIdOper()));
												penalizaciones.setAudUsuarioMasivo(idUsuario);
												guardar(penalizaciones);
									}
									

									
//									importePenalizaciones = Parser.round2(consultaPenalizaciones.getImporte());
//									
//									if(importePenalizaciones.equals(0.0)){
//												if(consultaPenalizaciones != null){
//													consultaPenalizaciones.setAudFecha(new Date());
//													consultaPenalizaciones.setAudUsuario(null);
//													consultaPenalizaciones.setAux1(element.getId().getNumeroRecibo());
//													consultaPenalizaciones.setCatTiposPenalizacion(new CatTiposPenalizacion(SiafaConstantes.DOS_LONG ));
//													consultaPenalizaciones.setFechaVigencia(new Date());
//													consultaPenalizaciones.setImporte(element.getMontoTotalPorReciboInteres());
//													consultaPenalizaciones.setImporteAnterior(0.0);
//													consultaPenalizaciones.setIva(element.getMontoTotalPorReciboIva());
//													consultaPenalizaciones.setOperaciones(new Operaciones(element.getId().getIdOper()));
//													guardar(consultaPenalizaciones);
//												}else{
//													Penalizaciones penalizaciones = new Penalizaciones();
//													
//													penalizaciones.setAudFecha(new Date());
//													penalizaciones.setAudUsuario(null);
//													penalizaciones.setAux1(element.getId().getNumeroRecibo());
//													penalizaciones.setCatTiposPenalizacion(new CatTiposPenalizacion(SiafaConstantes.DOS_LONG ));
//													penalizaciones.setFechaVigencia(new Date());
//													penalizaciones.setImporte(element.getMontoTotalPorReciboInteres());
//													penalizaciones.setImporteAnterior(0.0);
//													penalizaciones.setIva(element.getMontoTotalPorReciboIva());
//													penalizaciones.setOperaciones(new Operaciones(element.getId().getIdOper()));
//													guardar(penalizaciones);
//												}			
//									}else if(element.getMontoTotalPorReciboInteres() > Parser.round2(importePenalizaciones)){
//										System.out.println("no se actualiza porque el asignado es menor al calculado por la pantalla individual");					
//									}else{
//											if(consultaPenalizaciones != null){
//												consultaPenalizaciones.setAudFecha(new Date());
//												consultaPenalizaciones.setAudUsuario(null);
//												consultaPenalizaciones.setAux1(element.getId().getNumeroRecibo());
//												consultaPenalizaciones.setCatTiposPenalizacion(new CatTiposPenalizacion(SiafaConstantes.DOS_LONG ));
//												consultaPenalizaciones.setFechaVigencia(new Date());
//												consultaPenalizaciones.setImporte(element.getMontoTotalPorReciboInteres());
//												consultaPenalizaciones.setImporteAnterior(0.0);
//												consultaPenalizaciones.setIva(element.getMontoTotalPorReciboIva());
//												consultaPenalizaciones.setOperaciones(new Operaciones(element.getId().getIdOper()));
//												guardar(consultaPenalizaciones);
//											}else{
//												Penalizaciones penalizaciones = new Penalizaciones();
//												
//												penalizaciones.setAudFecha(new Date());
//												penalizaciones.setAudUsuario(null);
//												penalizaciones.setAux1(element.getId().getNumeroRecibo());
//												penalizaciones.setCatTiposPenalizacion(new CatTiposPenalizacion(SiafaConstantes.DOS_LONG ));
//												penalizaciones.setFechaVigencia(new Date());
//												penalizaciones.setImporte(element.getMontoTotalPorReciboInteres());
//												penalizaciones.setImporteAnterior(0.0);
//												penalizaciones.setIva(element.getMontoTotalPorReciboIva());
//												penalizaciones.setOperaciones(new Operaciones(element.getId().getIdOper()));
//												guardar(penalizaciones);
//											}									
//									
//									}		
													
									
							}
						}
				System.out.println("Operacion ejecutada con "+conteoOperaciones+" datos");				
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"Error guardarMasivoCalculadoAsignado ");
		}
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobranza.CobranzaConsultasService#guardarMasivoCondonado(java.lang.Long, java.lang.Long)
	 */
	@SuppressWarnings("unchecked")
	public void guardarMasivoCondonado(Long idUsuario, Long idBucket) throws ValidationException,FinanMadridException {
		try {
			
			Long conteoOperaciones = SiafaConstantes.CERO_LONG;
			
			MasivoAsignaCondonaMoratoriosSqlFilter  filter =new MasivoAsignaCondonaMoratoriosSqlFilter(idBucket,Parser.shDate(new Date()));
			List <SqlMasivoAsignaCondonaMoratorios> lista = (List <SqlMasivoAsignaCondonaMoratorios>) filterService.findBySqlFilter(filter);
			if(!lista.isEmpty()){
				
					for (SqlMasivoAsignaCondonaMoratorios element : lista) {
						conteoOperaciones++;
						
						if(	element.getId().getNumeroRecibo().equals(element.getNumeroReciboAnterior()) && 
								element.getPendienteTotal().equals(element.getPendienteAnterior()) &&
								element.getId().getIdOper().equals(element.getIdOperAnterior()) ){
							
							FmatfTimpagoMoraCalculado consultaCalculado =(FmatfTimpagoMoraCalculado)findUniqueByProperties(FmatfTimpagoMoraCalculado.class
									, "idImpagoMoraCalculado = ?  ", element.getIdImpagoMoraCalculadoAnterior());
							
							consultaCalculado.setCatUsuarios(new CatUsuarios(idUsuario));
							consultaCalculado.setFecha(new Date());
							consultaCalculado.setImporte(element.getImporte());
							consultaCalculado.setIva(element.getIva());
							consultaCalculado.setMontoCalculado(element.getMontoCalculadoAlVuelo());
							consultaCalculado.setNumeroRecibo(element.getId().getNumeroRecibo());
							consultaCalculado.setOperaciones(new Operaciones(element.getId().getIdOper()));
							consultaCalculado.setPendiente(element.getPendienteTotal());
							consultaCalculado.setDiasCalculo(element.getDiasCalculo());
							consultaCalculado.setFechaInicioCalculo(element.getFechaInicioCalculo());
							consultaCalculado.setFechaFinCalculo(element.getFechaFinCalculo());
							guardar(consultaCalculado);								
							
							System.out.println("contrato: "+element.getId().getIdOper()+" con, Recibo: "+element.getId().getNumeroRecibo()+" ( "+element.getNumeroReciboAnterior()+") Pendiente: "+element.getPendienteTotal()+""+"("+element.getPendienteAnterior()+") SE ACTUALIZA..");

						}else{

							FmatfTimpagoMoraCalculado fmatfTimpagoMoraCalculado = new FmatfTimpagoMoraCalculado();
							fmatfTimpagoMoraCalculado.setCatUsuarios(new CatUsuarios(idUsuario));
							fmatfTimpagoMoraCalculado.setFecha(new Date());
							fmatfTimpagoMoraCalculado.setImporte(element.getImporte());
							fmatfTimpagoMoraCalculado.setIva(element.getIva());
							fmatfTimpagoMoraCalculado.setMontoCalculado(element.getMontoCalculadoAlVuelo());
							fmatfTimpagoMoraCalculado.setNumeroRecibo(element.getId().getNumeroRecibo());
							fmatfTimpagoMoraCalculado.setOperaciones(new Operaciones(element.getId().getIdOper()));
							fmatfTimpagoMoraCalculado.setPendiente(element.getPendienteTotal());
							fmatfTimpagoMoraCalculado.setDiasCalculo(element.getDiasCalculo());
							fmatfTimpagoMoraCalculado.setFechaInicioCalculo(element.getFechaInicioCalculo());
							fmatfTimpagoMoraCalculado.setFechaFinCalculo(element.getFechaFinCalculo());
							guardar(fmatfTimpagoMoraCalculado);
						}
	
						
						  if(element.getPagarMora().equals(0.0)){	
								Penalizaciones consultaPenalizaciones =(Penalizaciones)findUniqueByProperties(Penalizaciones.class
										, "operaciones.idOper = ? and aux1 = ?  ", element.getId().getIdOper(),element.getId().getNumeroRecibo());
			
								if(consultaPenalizaciones != null){
										consultaPenalizaciones.setAudFecha(new Date());
										consultaPenalizaciones.setAudUsuario(null);
										consultaPenalizaciones.setAux1(element.getId().getNumeroRecibo());
										consultaPenalizaciones.setCatTiposPenalizacion(new CatTiposPenalizacion(SiafaConstantes.DOS_LONG ));
										consultaPenalizaciones.setFechaVigencia(new Date());
										consultaPenalizaciones.setImporte(0.0);
										consultaPenalizaciones.setImporteAnterior(0.0);
										consultaPenalizaciones.setIva(0.0);
										consultaPenalizaciones.setOperaciones(new Operaciones(element.getId().getIdOper()));
										consultaPenalizaciones.setAudUsuarioMasivo(idUsuario);
										guardar(consultaPenalizaciones);
								}else{
									Penalizaciones penalizaciones = new Penalizaciones();
									
									penalizaciones.setAudFecha(new Date());
									penalizaciones.setAudUsuario(null);
									penalizaciones.setAux1(element.getId().getNumeroRecibo());
									penalizaciones.setCatTiposPenalizacion(new CatTiposPenalizacion(SiafaConstantes.DOS_LONG ));
									penalizaciones.setFechaVigencia(new Date());
									penalizaciones.setImporte(0.0);
									penalizaciones.setImporteAnterior(0.0);
									penalizaciones.setIva(0.0);
									penalizaciones.setOperaciones(new Operaciones(element.getId().getIdOper()));
									penalizaciones.setAudUsuarioMasivo(idUsuario);
									guardar(penalizaciones);
								}
						
						
						}

				}
				
				System.out.println("Operacion ejecutada con"+conteoOperaciones+" datos");
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"Error guardarMasivoCondonado");
		}
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobranza.CobranzaConsultasService#guardarIndicadorReversosMoratorios(java.lang.Long, java.lang.Long, java.lang.Long, java.lang.Double, java.lang.Double)
	 */
	@SuppressWarnings("unchecked")
	public boolean guardarIndicadorReversosMoratorios(Long idOper, Long numeroRecibo, Long idUsuario, Double pendienteActual, Double actualMoratorioPagado) throws ValidationException,FinanMadridException {
		try {
			boolean validador = false; 
			List<FmatfTimpagoMoraCalculado> cuadrarCalculadoList = new ArrayList<FmatfTimpagoMoraCalculado>();
			
			Double sumarImporte = 0.0;
			Double sumarIva = 0.0;
			
			Double restarImporte = 0.0;
			Double restarIva = 0.0;
			
			Double montoFinalPenzaliciones = 0.0;
			Double ivaFinalPenalizaciones = 0.0;
			
			if(pendienteActual != 0.0){
					
				List<FmatfTimpagoMoraCalculado> fmatfTimpagoMoraCalculadoList = (List<FmatfTimpagoMoraCalculado>) findByProperties
					(FmatfTimpagoMoraCalculado.class, "operaciones.idOper = ? and numeroRecibo = ? order by idImpagoMoraCalculado desc "
							,idOper,numeroRecibo);
					
				
				if(!fmatfTimpagoMoraCalculadoList.isEmpty()){
					for (FmatfTimpagoMoraCalculado element : fmatfTimpagoMoraCalculadoList) {
						sumarImporte = sumarImporte + element.getImporte();
						sumarIva = sumarIva + element.getIva();
					}
				}

				
				
					if(!fmatfTimpagoMoraCalculadoList.isEmpty()){
						for (FmatfTimpagoMoraCalculado element : fmatfTimpagoMoraCalculadoList) {
							if(Parser.round2(element.getPendiente()) == (Parser.round2(pendienteActual))){
									cuadrarCalculadoList.add(element);
									eliminar(element);
									validador = true;
							}
						}
					}
					
					
					if(validador = true){
						if(!cuadrarCalculadoList.isEmpty()){
							for (FmatfTimpagoMoraCalculado elementCuadra : fmatfTimpagoMoraCalculadoList) {
								if(elementCuadra != null){
									if(Parser.round2(elementCuadra.getPendiente()) == (Parser.round2(pendienteActual))){
										restarImporte = elementCuadra.getImporte();
										restarIva = elementCuadra.getIva();
									}
								}
							}
						}
						
						
						
						Penalizaciones consultaPenalizaciones =(Penalizaciones)findUniqueByProperties(Penalizaciones.class
								, "operaciones.idOper = ? and aux1 = ?  ", idOper,numeroRecibo);
						 
//						Double importePenalizaciones = consultaPenalizaciones.getImporte();

						montoFinalPenzaliciones =  (sumarImporte==null?0.0:sumarImporte) - (restarImporte==null?0.0:restarImporte);
						ivaFinalPenalizaciones = (sumarIva==null?0.0:sumarIva) - (restarIva==null?0.0:restarIva);
						
						montoFinalPenzaliciones = Parser.round2(montoFinalPenzaliciones);
						ivaFinalPenalizaciones = Parser.round2(ivaFinalPenalizaciones);
						
						//sumarImporte = Parser.round2(sumarImporte);
						//importePenalizaciones = Parser.round2(importePenalizaciones);
						
						if(consultaPenalizaciones != null){
							if(consultaPenalizaciones.getAudUsuario() == null){
								if(consultaPenalizaciones != null){
									consultaPenalizaciones.setAudFecha(new Date());
									consultaPenalizaciones.setAudUsuario(null);
									consultaPenalizaciones.setAux1(numeroRecibo);
									consultaPenalizaciones.setCatTiposPenalizacion(new CatTiposPenalizacion(SiafaConstantes.DOS_LONG ));
									consultaPenalizaciones.setFechaVigencia(new Date());
									consultaPenalizaciones.setImporte(montoFinalPenzaliciones);
									consultaPenalizaciones.setImporteAnterior(0.0);
									consultaPenalizaciones.setIva(ivaFinalPenalizaciones);
									consultaPenalizaciones.setOperaciones(new Operaciones(idOper));
									guardar(consultaPenalizaciones);
								
								}else{
									Penalizaciones penalizaciones = new Penalizaciones();
									
									penalizaciones.setAudFecha(new Date());
									penalizaciones.setAudUsuario(null);
									penalizaciones.setAux1(numeroRecibo);
									penalizaciones.setCatTiposPenalizacion(new CatTiposPenalizacion(SiafaConstantes.DOS_LONG ));
									penalizaciones.setFechaVigencia(new Date());
									penalizaciones.setImporte(montoFinalPenzaliciones);
									penalizaciones.setImporteAnterior(0.0);
									penalizaciones.setIva(ivaFinalPenalizaciones);
									penalizaciones.setOperaciones(new Operaciones(idOper));
									guardar(penalizaciones);
								}	
							}
						}else{
							Penalizaciones penalizaciones = new Penalizaciones();
							
							penalizaciones.setAudFecha(new Date());
							penalizaciones.setAudUsuario(null);
							penalizaciones.setAux1(numeroRecibo);
							penalizaciones.setCatTiposPenalizacion(new CatTiposPenalizacion(SiafaConstantes.DOS_LONG ));
							penalizaciones.setFechaVigencia(new Date());
							penalizaciones.setImporte(montoFinalPenzaliciones);
							penalizaciones.setImporteAnterior(0.0);
							penalizaciones.setIva(ivaFinalPenalizaciones);
							penalizaciones.setOperaciones(new Operaciones(idOper));
							guardar(penalizaciones);
						}
						

						
						
//						if(importePenalizaciones.equals(0.0)){
//							
//									if(consultaPenalizaciones != null){
//										consultaPenalizaciones.setAudFecha(new Date());
//										consultaPenalizaciones.setAudUsuario(null);
//										consultaPenalizaciones.setAux1(numeroRecibo);
//										consultaPenalizaciones.setCatTiposPenalizacion(new CatTiposPenalizacion(SiafaConstantes.DOS_LONG ));
//										consultaPenalizaciones.setFechaVigencia(new Date());
//										consultaPenalizaciones.setImporte(montoFinalPenzaliciones);
//										consultaPenalizaciones.setImporteAnterior(0.0);
//										consultaPenalizaciones.setIva(ivaFinalPenalizaciones);
//										consultaPenalizaciones.setOperaciones(new Operaciones(idOper));
//										guardar(consultaPenalizaciones);
//									
//									}else{
//										Penalizaciones penalizaciones = new Penalizaciones();
//										
//										penalizaciones.setAudFecha(new Date());
//										penalizaciones.setAudUsuario(null);
//										penalizaciones.setAux1(numeroRecibo);
//										penalizaciones.setCatTiposPenalizacion(new CatTiposPenalizacion(SiafaConstantes.DOS_LONG ));
//										penalizaciones.setFechaVigencia(new Date());
//										penalizaciones.setImporte(montoFinalPenzaliciones);
//										penalizaciones.setImporteAnterior(0.0);
//										penalizaciones.setIva(ivaFinalPenalizaciones);
//										penalizaciones.setOperaciones(new Operaciones(idOper));
//										guardar(penalizaciones);
//									}		
//						}else if(sumarImporte > importePenalizaciones){
//								System.out.println("no se actualiza porque el asignado es menor al calculado por la pantalla individual");					
//						}else{
//									if(consultaPenalizaciones != null){
//										consultaPenalizaciones.setAudFecha(new Date());
//										consultaPenalizaciones.setAudUsuario(null);
//										consultaPenalizaciones.setAux1(numeroRecibo);
//										consultaPenalizaciones.setCatTiposPenalizacion(new CatTiposPenalizacion(SiafaConstantes.DOS_LONG ));
//										consultaPenalizaciones.setFechaVigencia(new Date());
//										consultaPenalizaciones.setImporte(montoFinalPenzaliciones);
//										consultaPenalizaciones.setImporteAnterior(0.0);
//										consultaPenalizaciones.setIva(ivaFinalPenalizaciones);
//										consultaPenalizaciones.setOperaciones(new Operaciones(idOper));
//										guardar(consultaPenalizaciones);
//									
//									}else{
//										Penalizaciones penalizaciones = new Penalizaciones();
//										
//										penalizaciones.setAudFecha(new Date());
//										penalizaciones.setAudUsuario(null);
//										penalizaciones.setAux1(numeroRecibo);
//										penalizaciones.setCatTiposPenalizacion(new CatTiposPenalizacion(SiafaConstantes.DOS_LONG ));
//										penalizaciones.setFechaVigencia(new Date());
//										penalizaciones.setImporte(montoFinalPenzaliciones);
//										penalizaciones.setImporteAnterior(0.0);
//										penalizaciones.setIva(ivaFinalPenalizaciones);
//										penalizaciones.setOperaciones(new Operaciones(idOper));
//										guardar(penalizaciones);
//									}		
//						}
						
						
							
						
						
						
					}
					
				}
			return validador;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"Error guardarIndicadorReversosMoratorios");
		}
	}
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
	public void setServerClientLocator(ServerClientLocator serverClientLocator) {
		this.serverClientLocator = serverClientLocator;
	}
}