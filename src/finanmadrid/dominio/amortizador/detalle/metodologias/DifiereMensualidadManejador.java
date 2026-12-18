package finanmadrid.dominio.amortizador.detalle.metodologias;

import java.io.InputStream;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.archivos.carga.ArchivoCargado;
import org.fmm.archivos.carga.BitacoraCargaArchivo;
import org.fmm.archivos.excel.LectorExcel;
import org.fmm.logger.RegistroTiempos;
import org.hibernate.criterion.Order;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes.TipoPolizaCotizador;
import finanmadrid.constantes.CobrosConstantes.AccesoriosAmortizacion;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.amortizador.ConsultasAmortizacionesService;
import finanmadrid.dominio.amortizador.detalle.AmortizacionDetalleManejador;
import finanmadrid.dominio.amortizador.detalle.ConsultasAmortizacionesDetalleService;
import finanmadrid.dominio.archivos.ArchivoConstantes.ArchivosExcelHoja;
import finanmadrid.dominio.archivos.ArchivosService;
import finanmadrid.dominio.operaciones.AccesoriosFinanService;
import finanmadrid.dominio.seguros.ConstantesSeguros.ProcesosMensualidadNivelada;
import finanmadrid.dominio.solicitud.DatosUnidadService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.Amortizaciones;
import finanmadrid.persistencia.pojo.AmortizacionesId;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatStatusRecibo;
import finanmadrid.persistencia.pojo.CatTiposAmortizacion;
import finanmadrid.persistencia.pojo.FmatFtAmortizaMensualidadNivelada;
import finanmadrid.persistencia.pojo.FmatFtCatProcesoMensNivelada;
import finanmadrid.persistencia.pojo.FmatFtNiveladaRangosCoberturas;
import finanmadrid.persistencia.pojo.FmatfTAmortizacionesDetalle;
import finanmadrid.persistencia.pojo.FmatfTContingenciaDetalle;
import finanmadrid.persistencia.pojo.FmatfTContingenciaDetalleId;
import finanmadrid.persistencia.pojo.FmatfTContingencias;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.SqlDatosOperacion;
import finanmadrid.persistencia.pojo.SqlDatosTablaAmortizacion;
import finanmadrid.persistencia.pojo.VariantesExtra;
import finanmadrid.persistencia.pojo.VwFechaPeriodoConta;
import finanmadrid.persistencia.pojo.VwRecibosPendientes;
import finanmadrid.persistencia.pojo.amortizacion.SqlIncrementoId;
import finanmadrid.persistencia.pojo.amortizacion.SqlReciboDetalle;
import finanmadrid.persistencia.pojo.amortizacion.SqlReciboIncremento;
import finanmadrid.persistencia.pojo.catalogos.BeneficiadosCOVID19;
import finanmadrid.persistencia.pojo.cobros.FmatfTCobroAmortizaDetalle;
import finanmadrid.persistencia.servicios.FilterService;
import hildebrando.framework.util.FechaUtil;
/**
 * 
 * @author AMARROQUIN
 *
 */
@SuppressWarnings("unchecked")
public class DifiereMensualidadManejador extends SiafaManejador implements DifiereMensualidadService {
	private static Log log = LogFactory.getLog(AmortizacionDetalleManejador.class);
	
	protected FilterService filterService;
	private ConsultasAmortizacionesDetalleService consultasAmortizacionesDetalleManejador;
	private ConsultasAmortizacionesService consultasAmortizacionesManejador;
	private DatosUnidadService datosUnidadManejador;
	private LectorExcel<BeneficiadosCOVID19> lectorExcel;
	private ArchivosService archivosManejador;
	private AccesoriosFinanService accesoriosFinanManejador;  
	private AmortizacionProporcionesService amortizacionProporcionesManejador;

	public void procesarObjecto(BeneficiadosCOVID19 datosBenef) throws FinanMadridException {
		String contrato = datosBenef.getContrato();
		
		Long idOper = null;
		int meses= 0;
		if(contrato.length()>4){
			idOper = new Long(contrato.substring(contrato.length()-5));
			meses = new Integer(datosBenef.getMeses()).intValue();
		}
		if(idOper!=null){
			Operaciones operacion = new Operaciones(idOper);
			
			VwFechaPeriodoConta peridoActivo = (VwFechaPeriodoConta) findByProperty("abierto", "S", VwFechaPeriodoConta.class).get(0);
			if(peridoActivo== null)
				throw new FinanMadridException("error.general","No existe periodo activo");
			
			guardarFechasDiferidas(operacion, peridoActivo, meses);
			
		}else {
			throw new FinanMadridException("error.general","Error con el contrato a procesar");
		}
	}
	
	
	
	public Long procesarContratos (String nombreArchivo, InputStream contenido, Long idUsuario) throws FinanMadridException {
		log.debug("Procesando generación de detalle...");
		try {
			RegistroTiempos tiempo = new RegistroTiempos("CAMBIO DE FECHAS CONTRATOS CON BENEFICIO","GUARDAR");
			idUsuario=2686L;
			BitacoraCargaArchivo bitacora = new BitacoraCargaArchivo();
			List<BeneficiadosCOVID19> list = lectorExcel.leerExcel(ArchivosExcelHoja.BENEFICIADOS_COVID, 
					nombreArchivo, contenido, BeneficiadosCOVID19.class, idUsuario, bitacora);
			
			ArchivoCargado 	cargaArchivo = (ArchivoCargado) findUniqueByProperties(ArchivoCargado.class, "nombreArchivo = ? ", nombreArchivo);
			
			for(BeneficiadosCOVID19 bean: list){
				try {
					procesarObjecto(bean);
					System.out.println("Termino");
				}catch (FinanMadridException e) {
					bitacora.restarExito();
					Exception ex = new Exception("GENERAL - "+e.getArgs()[0]);
					bitacora.agregarMensajeError(ex, "Fila 0");
					archivosManejador.guardarErroresCargaArchivo(cargaArchivo.getIdCargaArchivo(), bitacora);
				}catch (Exception e) {
					bitacora.restarExito();
					Exception ex = new Exception("GENERAL - "+e.getLocalizedMessage());
					bitacora.agregarMensajeError(ex, "Fila 0");
					archivosManejador.guardarErroresCargaArchivo(cargaArchivo.getIdCargaArchivo(), bitacora);
				}
				
			}
			tiempo.imprimir();
			return cargaArchivo.getIdCargaArchivo();
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general", "Al procesar geracion de detalle en tablas de amortizacion.");
		}
	}
	
	public void guardarFechasDiferidas(Operaciones operacion, VwFechaPeriodoConta peridoActivo, int meses) throws FinanMadridException {
		
		Date fechaInicioHuecoA=null;
		Date fechaInicioHuecoB=null;
		//int contadorFechas=0;
		
		
		final int ID_ESTATUS_CARTERA_VIG = 1; 
		final int CVE_ESTATUS_OPERACION_VIG = 7;
		
		log.debug("procesando tablas de amortizacion con fechas...");
		boolean modifica = false;
		boolean nuevo = true;
		
		Integer idOper = new Integer( operacion.getIdOper().toString());
		short idContingencia = 2;
		SimpleDateFormat objSDF = new SimpleDateFormat("MM-dd-yyyy"); 
		Date fechaCargaInicial = new Date();
		Date fechaFinPeriodo = new Date();
		Date fechaInicioPeriodo = new Date();
		
		List <FmatfTContingencias> contingencias =(List<FmatfTContingencias>) findAll(FmatfTContingencias.class,"id" );
		FmatfTContingencias contingencia=null;
		for (FmatfTContingencias element:contingencias) {
			contingencia = element;
		}
		idContingencia= contingencia.getId();
		try {
			CatParametros param =(CatParametros)findUniqueByProperty("descripcion" , "FECHA_CARGA_COVID", CatParametros.class);
			String fechaCarga = (String)param.getValor();
			fechaCargaInicial = objSDF.parse(fechaCarga); //"04-01-2020"//05-04-2020//05-29-2020
			fechaFinPeriodo 	= peridoActivo.getFechaFin();
			fechaInicioPeriodo	= peridoActivo.getFechaInicio();
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			System.out.println("No se pudo asignar fecha limite");
			e.printStackTrace();
		} 
		
		Date fechaFinRecibo= null;
		//busca contrato para meter validaciones
		Operaciones operaciones= (Operaciones) this.findById(operacion.getIdOper(), Operaciones.class);
		
		
		if(operaciones== null)
			throw new FinanMadridException("error.general","El contrato "+operacion.getIdOper()+"| No existe en SIAFA");				
		
		System.out.println("PROCESA CONTRATO: " + operaciones.getNumeroContrato());
		FmatfTContingenciaDetalleId idContingenciaDetalle = new FmatfTContingenciaDetalleId();;
		
		idContingenciaDetalle.setIdContingencia(idContingencia);//solo hay una contingencia
		idContingenciaDetalle.setIdOper(idOper);
		
		FmatfTContingenciaDetalle contingenciaDetalle =(FmatfTContingenciaDetalle) findById(idContingenciaDetalle, FmatfTContingenciaDetalle.class); 
			
		//Si ya existe y ya fue proesado o tiene fecha de aplicacion de 1-abr-2020
		if(contingenciaDetalle!=null ){					//"04-01-2020"
			int diferenciaDias=FechaUtil.diferenciaDias(fechaCargaInicial, contingenciaDetalle.getFechaAplicacion());
			nuevo = false;
			//sumar a los meses de la tabla dos meses mas de acuerdo al excel
					
			fechaInicioPeriodo =  FechaUtil.sumarMeses(contingenciaDetalle.getFechaInicio(), contingenciaDetalle.getMeses().intValue() );//sumar a la fecha de inicio los meses totales
			fechaFinPeriodo =FechaUtil.ultimoDiaMes( fechaInicioPeriodo);
			
			if(diferenciaDias!=0)//si ya fue procesado
				throw new FinanMadridException("El contrato "+operacion.getIdOper() +"| ya fue procesado anteriormente con fecha - " + FechaUtil.formateaFechas(contingenciaDetalle.getFechaAplicacion(), "dd/MM/yyyy") );		

			contingenciaDetalle.setLlamada(true);
			Integer nvoDuracion = contingenciaDetalle.getMeses().intValue()  +meses;
			contingenciaDetalle.setMeses(nvoDuracion.shortValue());
			contingenciaDetalle.setFechaFin(FechaUtil.sumarMeses(contingenciaDetalle.getFechaFin(),meses));
			contingenciaDetalle.setFechaFin(FechaUtil.ultimoDiaMes(contingenciaDetalle.getFechaFin() ));
		}
		else {//si es nuevo crea el registro
			nuevo =true;
			contingenciaDetalle = new  FmatfTContingenciaDetalle();
			contingenciaDetalle.setId(idContingenciaDetalle);
			
			contingenciaDetalle.setFechaInicio(fechaInicioPeriodo); 
			
			//SUMA EL NUMERO DE MESES DEL PARAMETRO 
			contingenciaDetalle.setFechaFin(FechaUtil.ultimoDiaMes( FechaUtil.sumarMeses(contingenciaDetalle.getFechaInicio(), meses-1)));
					
			//Setea datos iniciales
			contingenciaDetalle.setFechaAplicacion(new Date());
			contingenciaDetalle.setMeses((short) meses);
			contingenciaDetalle.setLlamada(true);
		}
		
		if(TipoPolizaCotizador.ANUAL_NIVELADO.getId().equals(operaciones.getProspectoOperaciones().getFmatfTCatTipoPoliza()
				.getIdTipoPoliza())){
		
			
			if(operaciones.getFmatfTCatEstatusCartera().getIdEstatusCartera().intValue() ==  ID_ESTATUS_CARTERA_VIG && 
					operaciones.getProspectoOperaciones().getCatStatusOperacion().getCveStatus().intValue() ==CVE_ESTATUS_OPERACION_VIG){
				
				///////////////////////////////////////////////////////////////////////////////////////////ARRANCA TABLA PRINCIPAL
				
				Long conteoEjecucion = SiafaConstantes.CERO_LONG;
				
				//determina el numero de la ultima ejecucion de tablas de amortizacion historica (conteoEjecucion)
				List<FmatFtAmortizaMensualidadNivelada> ultimoRegistroConteoEjecucionLista = (List<FmatFtAmortizaMensualidadNivelada>)findByProperties(FmatFtAmortizaMensualidadNivelada.class
						, "operaciones.idOper = ? order by idAmortizaMensualidadNivelada desc",operaciones.getIdOper());
				if(!ultimoRegistroConteoEjecucionLista.isEmpty()) {
					for (FmatFtAmortizaMensualidadNivelada element : ultimoRegistroConteoEjecucionLista) {
							if(element.getConteoEjecucion() != null){
								conteoEjecucion = element.getConteoEjecucion();
								break;
						}
					}
				}
				
				//copiar tablas historicas de principal
//				List<Amortizaciones> recibosList = new ArrayList<Amortizaciones>();
//				List<FmatFtAmortizaMensualidadNivelada> FmatFtAmortizaMensualidadNiveladaPrincipalList = 
//						(List<FmatFtAmortizaMensualidadNivelada>)findByProperties(FmatFtAmortizaMensualidadNivelada.class
//								, "operaciones.idOper = ? "
//										+ "and conteoEjecucion = ? "
//										+ "and fmatfTCatAccesorioAmortiza.idAccesorio = ? "
//										+ "order by idAmortizaMensualidadNivelada asc"
//						,operaciones.getIdOper(),conteoEjecucion,AccesoriosAmortizacion.PRINCIPAL.getId());
//				if(!FmatFtAmortizaMensualidadNiveladaPrincipalList.isEmpty()) {
//					for (FmatFtAmortizaMensualidadNivelada element : FmatFtAmortizaMensualidadNiveladaPrincipalList) {
//							if(element.getConteoEjecucion() != null){
//								Amortizaciones amortiza = new Amortizaciones();
//								amortiza.setId(new AmortizacionesId());
//								amortiza.getId().setIdOPer(element.getOperaciones().getIdOper());
//								amortiza.getId().setNumeroRecibo(element.getNumeroRecibo());
//								amortiza.getId().setOperaciones(element.getOperaciones());
//								amortiza.setInsoluto(element.getInsoluto());
//								amortiza.setAmortizacion(element.getAmortizacion());
//								amortiza.setInteres(element.getInteres());
//								amortiza.setIva(element.getIva());
//								if(element.getExtra() != null) {
//									amortiza.setExtra(element.getExtra());
//								}else{
//									amortiza.setExtra(0.0);
//								}
//								amortiza.setFechaInicio(element.getFechaInicio());
//								amortiza.setFechaFin(element.getFechaFinal());
//								
//								if(element.getCatStatusRecibo() != null) {
//									amortiza.setCatStatusRecibo(new CatStatusRecibo(element.getCatStatusRecibo().getIdStatusRecibo()));
//								}
//								if(element.getCatTiposAmortizacion() != null) {
//									amortiza.setCatTiposAmortizacion(new CatTiposAmortizacion(element.getCatTiposAmortizacion().getIdTipoAmortizacion()));
//								}
//								amortiza.setProvision(element.getProvision());
//								amortiza.setComisionApertura(element.getComisionApertura());
//								amortiza.setComisionCedida(element.getComisionCedida());
//								recibosList.add(amortiza);
//							}
//					}
//				}		
				List<Amortizaciones> amortizacionesLista = (List<Amortizaciones>) findByProperty("id.operaciones.idOper", operaciones.getIdOper(), Amortizaciones.class, Order.asc("id.numeroRecibo"));

				//List<Amortizaciones> amortizacionesLista = recibosList;
				
				for (Amortizaciones bean: amortizacionesLista){
					
					if(modifica== true || fechaFinPeriodo.equals(bean.getFechaFin())){
						
						if(bean.getInteres() ==0.0)
							continue;
						
						if(modifica == false){
							 for (int i=0;i<meses; i++){
									if(i==0) {
										fechaInicioHuecoA =bean.getFechaInicio();	
										fechaInicioHuecoB = (Parser.obtenerFechaRestandoOsumandoMeses(fechaInicioHuecoA, meses-1));
										
										Timestamp tiempo = new java.sql.Timestamp(fechaInicioHuecoB.getTime());
										fechaInicioHuecoB =tiempo;
									}
								bean.setFechaInicio(FechaUtil.sumarMeses(bean.getFechaInicio(), 1));
								bean.setFechaFin( FechaUtil.sumarDias(bean.getFechaFin(), 1));
								bean.setFechaFin(FechaUtil.ultimoDiaMes(bean.getFechaFin()));
							}
						}else{ 
							bean.setFechaInicio(FechaUtil.sumarDias(fechaFinRecibo, 1));
							bean.setFechaFin(FechaUtil.ultimoDiaMes(bean.getFechaInicio()));
						}
						fechaFinRecibo =bean.getFechaFin();
						
						modifica= true;
					}

				}
				
				if(modifica == true){
					
					List<FmatfTAmortizacionesDetalle> recibosDetalleList = (List<FmatfTAmortizacionesDetalle>)findByProperty("id.idOper", 
							operaciones.getIdOper(), FmatfTAmortizacionesDetalle.class, Order.asc("id.numeroRecibo"));
					
					
					System.out.println("amortiza...");
					
					for (Amortizaciones bean: amortizacionesLista){
						guardar(bean);
						System.out.println(":  "+": "+bean.getNumeroRecibo()+" : "+Parser.shDate(bean.getFechaInicio())+" : "+Parser.shDate(bean.getFechaFin())+" : "+""+" : "+Parser.round2(bean.getInsoluto())+" : "+Parser.round2(bean.getAmortizacion())+" : "+Parser.round2(bean.getInteres())+" : "+Parser.round2(bean.getIva())+" : "+Parser.round2(bean.getExtra())+" : "+Parser.round2(bean.getAmortizacion()+bean.getInteres()+bean.getIva()+bean.getExtra()));

						guardarDetalleAmortizacion(operaciones.getIdOper(),contingenciaDetalle.getFechaInicio(),bean,recibosDetalleList);
					}
					
					System.out.println("detalle...");
					
					for (FmatfTAmortizacionesDetalle detalleBean: recibosDetalleList){
						if(contingenciaDetalle.getFechaInicio().after(detalleBean.getFechaFin()) ){
							continue;
						}else{
							guardar(detalleBean);
							System.out.println(":  "+": "+detalleBean.getId().getNumeroRecibo()+" : "+detalleBean.getId().getIdAccesorio()+" : "+Parser.shDate(detalleBean.getFechaInicio())+" : "+Parser.shDate(detalleBean.getFechaFin())+" : "+Parser.round2(detalleBean.getInsoluto())+" : "+Parser.round2(detalleBean.getCapital())+" : "+Parser.round2(detalleBean.getInteres())+" : "+Parser.round2(detalleBean.getIva())+" : "+Parser.round2(detalleBean.getExtraordinario())+" : "+Parser.round2(detalleBean.getCapital()+Parser.round2(detalleBean.getInteres()+Parser.round2(detalleBean.getIva()+Parser.round2(detalleBean.getExtraordinario())))));
						}
					}
					
					
					List<VariantesExtra> pagosIrregulares = datosUnidadManejador.consultaPagosIrregulates(operaciones.getProspectoOperaciones().getIdProsOper());
					if(pagosIrregulares.size() > 0){
						guardarFechasExtraordinarios(contingenciaDetalle.getFechaInicio(),pagosIrregulares,meses );
						
						for(VariantesExtra extra: pagosIrregulares){
							if(contingenciaDetalle.getFechaInicio().after(extra.getFechaPago())){
								continue;
							}else{
								guardar(extra);
							}
						}
						
					}

				}
				
				///////////////////////////////////////////////////////////////////////////////////////////TERMINA TABLA PRINCIPAL
				
				
				////vida
				
				modifica = false;
//				Double montoInsolutoHuecoVidaTablaA = 0.0;
//				Double montoInsolutoHuecoVidaTablaB = 0.0;
//				Double montoAmortizaHuecoVidaTablaA = 0.0;
//				Double montoAmortizaHuecoVidaTablaB = 0.0;
//				Double montoInteresHuecoVidaTablaA = 0.0;
//				Double montoInteresHuecoVidaTablaB = 0.0;
//				Double montoIvaHuecoVidaTablaA = 0.0;
//				Double montoIvaHuecoVidaTablaB = 0.0;
				Long conteoMesesRealVidaA = 0L;
				Long conteoMesesRealVidaB = 0L;
				
				//recupera toda la consulta de nivelada amortiza vida
				List<Amortizaciones> tablaFinalVida = new ArrayList<Amortizaciones>();
				List<FmatFtAmortizaMensualidadNivelada> FmatFtAmortizaMensualidadNiveladaVidaList = (List<FmatFtAmortizaMensualidadNivelada>)
						findByProperties(FmatFtAmortizaMensualidadNivelada.class
								, "operaciones.idOper = ? "
										+ "and conteoEjecucion = ? and "
										+ "fmatfTCatAccesorioAmortiza.idAccesorio = ? "
										
										+ "order by idAmortizaMensualidadNivelada asc"
						,operaciones.getIdOper(),conteoEjecucion,AccesoriosAmortizacion.SEGURO_VIDA.getId());
				if(!FmatFtAmortizaMensualidadNiveladaVidaList.isEmpty()) {
					for (FmatFtAmortizaMensualidadNivelada element : FmatFtAmortizaMensualidadNiveladaVidaList) {
							if(element.getConteoEjecucion() != null){
								Amortizaciones amortiza = new Amortizaciones();
								amortiza.setId(new AmortizacionesId());
								amortiza.getId().setIdOPer(element.getOperaciones().getIdOper());
								amortiza.getId().setNumeroRecibo(element.getNumeroRecibo());
								amortiza.getId().setOperaciones(element.getOperaciones());
								amortiza.setInsoluto(element.getInsoluto());
								amortiza.setAmortizacion(element.getAmortizacion());
								amortiza.setInteres(element.getInteres());
								amortiza.setIva(element.getIva());
								if(element.getExtra() != null) {
									amortiza.setExtra(element.getExtra());
								}else{
									amortiza.setExtra(0.0);
								}
								amortiza.setFechaInicio(element.getFechaInicio());
								amortiza.setFechaFin(element.getFechaFinal());

								if(element.getCatStatusRecibo() != null) {
									amortiza.setCatStatusRecibo(new CatStatusRecibo(element.getCatStatusRecibo().getIdStatusRecibo()));
								}
								if(element.getCatTiposAmortizacion() != null) {
									amortiza.setCatTiposAmortizacion(new CatTiposAmortizacion(element.getCatTiposAmortizacion().getIdTipoAmortizacion()));
								}
								amortiza.setProvision(element.getProvision());
								amortiza.setComisionApertura(element.getComisionApertura());
								amortiza.setComisionCedida(element.getComisionCedida());
								tablaFinalVida.add(amortiza);
							}
					}
				}
				
				List<Amortizaciones> amortizacionesVidaLista = tablaFinalVida;
				Long idNiveladaRangoMemoriaVida = SiafaConstantes.CERO_LONG;
				Long controlRangoVida = SiafaConstantes.CERO_LONG;
				Date fechaVidaDiferenciar =null;
//				Date fechaVidaInicioHuecoAuno =null;
//				Date fechaVidaInicioHuecoAdos =null;
//				Date fechaVidaInicioHuecoBuno =null;
//				Date fechaVidaInicioHuecoBdos =null;

				
				//obtiene montos de cada rango y conteo de meses por tabla que toca la contingencia, pueden ser maximo dos tablas
				List<FmatFtNiveladaRangosCoberturas> fmatFtNiveladaRangosCoberturasVidaList = (List<FmatFtNiveladaRangosCoberturas>) 
						findByProperties(FmatFtNiveladaRangosCoberturas.class, "operaciones.idOper = ? order by reciboInicial asc "
								,operaciones.getIdOper());
				if(!fmatFtNiveladaRangosCoberturasVidaList.isEmpty()) {
					for (FmatFtNiveladaRangosCoberturas elementRango : fmatFtNiveladaRangosCoberturasVidaList) {
						
						if(!tablaFinalVida.isEmpty()) {
							for (Amortizaciones elementTabla : amortizacionesVidaLista) {
								
//								if( (fechaInicioHuecoA.after(elementRango.getFechaInicialRangoArranque()) &&  fechaInicioHuecoB.before(elementRango.getFechaInicialRangoTermino())) ||
//										(fechaInicioHuecoA.equals(elementRango.getFechaInicialRangoArranque())) || (fechaInicioHuecoA.equals(elementRango.getFechaInicialRangoTermino())) || 
//										(fechaInicioHuecoB.equals(elementRango.getFechaInicialRangoArranque())) || (fechaInicioHuecoB.equals(elementRango.getFechaInicialRangoTermino())) ) 
								
								if((  fechaInicioHuecoA.after(elementRango.getFechaInicialRangoTermino())   && fechaInicioHuecoB.after(elementRango.getFechaInicialRangoTermino())  ) ||
										(  fechaInicioHuecoA.before(elementRango.getFechaInicialRangoArranque()) && fechaInicioHuecoB.before(elementRango.getFechaInicialRangoArranque())  )){
									
									System.out.println("he vito maradona");

								}else {
									
									if( (elementTabla.getFechaInicio().after(fechaInicioHuecoA) &&  elementTabla.getFechaInicio().before(fechaInicioHuecoB)) ||
											(elementTabla.getFechaInicio().equals(fechaInicioHuecoA)) || (elementTabla.getFechaInicio().equals(fechaInicioHuecoB)) ) {
												
												if(controlRangoVida.equals(SiafaConstantes.CERO_LONG)) {
													
													idNiveladaRangoMemoriaVida = elementRango.getIdNiveladaRangos();
													if(fechaVidaDiferenciar == null) {
														fechaVidaDiferenciar = elementRango.getFechaInicialRangoTermino();
													}
													
													if(elementTabla.getFechaInicio().before(fechaVidaDiferenciar) || elementTabla.getFechaInicio().equals(fechaVidaDiferenciar) ) {
														
														//montoInsolutoHuecoVidaTablaA = montoInsolutoHuecoVidaTablaA + elementTabla.getInsoluto();
														//montoAmortizaHuecoVidaTablaA = montoAmortizaHuecoVidaTablaA + elementTabla.getAmortizacion();
														//montoInteresHuecoVidaTablaA = montoInteresHuecoVidaTablaA + elementTabla.getInteres();
														//montoIvaHuecoVidaTablaA = montoIvaHuecoVidaTablaA + elementTabla.getIva();
//														fechaVidaInicioHuecoAuno = elementTabla.getFechaInicio();
														conteoMesesRealVidaA++;
														controlRangoVida++;
														
													}
													
												}else if(!controlRangoVida.equals(SiafaConstantes.CERO_LONG)) {
													
													if(idNiveladaRangoMemoriaVida.equals(elementRango.getIdNiveladaRangos())) {
														
														if(elementTabla.getFechaInicio().before(fechaVidaDiferenciar) || elementTabla.getFechaInicio().equals(fechaVidaDiferenciar) ) {

															//montoInsolutoHuecoVidaTablaA = montoInsolutoHuecoVidaTablaA + elementTabla.getInsoluto();
															//montoAmortizaHuecoVidaTablaA = montoAmortizaHuecoVidaTablaA + elementTabla.getAmortizacion();
															//montoInteresHuecoVidaTablaA = montoInteresHuecoVidaTablaA + elementTabla.getInteres();
															//montoIvaHuecoVidaTablaA = montoIvaHuecoVidaTablaA + elementTabla.getIva();
//															fechaVidaInicioHuecoAdos = elementTabla.getFechaInicio();
															conteoMesesRealVidaA++;
														}
														
													}else {
														if(elementTabla.getFechaInicio().after(fechaVidaDiferenciar) ) {

															//montoInsolutoHuecoVidaTablaB = montoInsolutoHuecoVidaTablaB + elementTabla.getInsoluto();
															//montoAmortizaHuecoVidaTablaB = montoAmortizaHuecoVidaTablaB + elementTabla.getAmortizacion();
															//montoInteresHuecoVidaTablaB = montoInteresHuecoVidaTablaB + elementTabla.getInteres();
															//montoIvaHuecoVidaTablaB = montoIvaHuecoVidaTablaB + elementTabla.getIva();
//															if(fechaVidaInicioHuecoBuno == null) {
//																fechaVidaInicioHuecoBuno = elementTabla.getFechaInicio();
//															}
//															fechaVidaInicioHuecoBdos =elementTabla.getFechaInicio();
															conteoMesesRealVidaB++;
														}
													}
											   }
									}
								}
							}
						}
					}
				}
				
				////auto
				modifica = false;
//				Double montoInsolutoHuecoAutoTablaA = 0.0;
//				Double montoInsolutoHuecoAutoTablaB = 0.0;
//				Double montoAmortizaHuecoAutoTablaA = 0.0;
//				Double montoAmortizaHuecoAutoTablaB = 0.0;
//				Double montoInteresHuecoAutoTablaA = 0.0;
//				Double montoInteresHuecoAutoTablaB = 0.0;
//				Double montoIvaHuecoAutoTablaA = 0.0;
//				Double montoIvaHuecoAutoTablaB = 0.0;
				Long conteoMesesRealAutoA = 0L;
				Long conteoMesesRealAutoB = 0L;
				
				////recupera toda la consulta de nivelada amortiza auto
				List<Amortizaciones> tablaFinalAuto = new ArrayList<Amortizaciones>();
				List<FmatFtAmortizaMensualidadNivelada> FmatFtAmortizaMensualidadNiveladaAutoList = (List<FmatFtAmortizaMensualidadNivelada>)
						findByProperties(FmatFtAmortizaMensualidadNivelada.class, 
								"operaciones.idOper = ? "
								+ "and conteoEjecucion = ? "
								+ "and fmatfTCatAccesorioAmortiza.idAccesorio = ? "
								+ "order by idAmortizaMensualidadNivelada asc"
						,operaciones.getIdOper(),conteoEjecucion,AccesoriosAmortizacion.SEGURO_AUTO.getId());
				if(!FmatFtAmortizaMensualidadNiveladaAutoList.isEmpty()) {
					for (FmatFtAmortizaMensualidadNivelada element : FmatFtAmortizaMensualidadNiveladaAutoList) {
							if(element.getConteoEjecucion() != null){
								Amortizaciones amortiza = new Amortizaciones();
								amortiza.setId(new AmortizacionesId());
								amortiza.getId().setIdOPer(element.getOperaciones().getIdOper());
								amortiza.getId().setNumeroRecibo(element.getNumeroRecibo());
								amortiza.getId().setOperaciones(element.getOperaciones());
								amortiza.setInsoluto(element.getInsoluto());
								amortiza.setAmortizacion(element.getAmortizacion());
								amortiza.setInteres(element.getInteres());
								amortiza.setIva(element.getIva());
								if(element.getExtra() != null) {
									amortiza.setExtra(element.getExtra());
								}else{
									amortiza.setExtra(0.0);
								}
								amortiza.setFechaInicio(element.getFechaInicio());
								amortiza.setFechaFin(element.getFechaFinal());

								if(element.getCatStatusRecibo() != null) {
									amortiza.setCatStatusRecibo(new CatStatusRecibo(element.getCatStatusRecibo().getIdStatusRecibo()));
								}
								if(element.getCatTiposAmortizacion() != null) {
									amortiza.setCatTiposAmortizacion(new CatTiposAmortizacion(element.getCatTiposAmortizacion().getIdTipoAmortizacion()));
								}
								amortiza.setProvision(element.getProvision());
								amortiza.setComisionApertura(element.getComisionApertura());
								amortiza.setComisionCedida(element.getComisionCedida());
								tablaFinalAuto.add(amortiza);
							}
					}
				}

				
				List<Amortizaciones> amortizacionesAutoLista = tablaFinalAuto;
				Long idNiveladaRangoMemoriaAuto = SiafaConstantes.CERO_LONG;
				Long controlRangoAuto = SiafaConstantes.CERO_LONG;
				Date fechaAutoDiferenciar =null;
//				Date fechaAutoInicioHuecoAuno =null;
//				Date fechaAutoInicioHuecoAdos =null;
//				Date fechaAutoInicioHuecoBuno =null;
//				Date fechaAutoInicioHuecoBdos =null;
				
				//obtiene montos de cada rango y conteo de meses por tabla que toca la contingencia, pueden ser maximo dos tablas
				List<FmatFtNiveladaRangosCoberturas> fmatFtNiveladaRangosCoberturasAutoList = (List<FmatFtNiveladaRangosCoberturas>) findByProperties(FmatFtNiveladaRangosCoberturas.class, "operaciones.idOper = ? order by reciboInicial asc ",operaciones.getIdOper());
				if(!fmatFtNiveladaRangosCoberturasAutoList.isEmpty()) {
					for (FmatFtNiveladaRangosCoberturas elementRango : fmatFtNiveladaRangosCoberturasAutoList) {
						
						if(!tablaFinalAuto.isEmpty()) {
							for (Amortizaciones elementTabla : amortizacionesAutoLista) {
								
								
//								if( (fechaInicioHuecoA.after(elementRango.getFechaInicialRangoArranque()) &&  fechaInicioHuecoB.before(elementRango.getFechaInicialRangoTermino())) ||
//										(fechaInicioHuecoA.equals(elementRango.getFechaInicialRangoArranque())) || (fechaInicioHuecoA.equals(elementRango.getFechaInicialRangoTermino())) || 
//										(fechaInicioHuecoB.equals(elementRango.getFechaInicialRangoArranque())) || (fechaInicioHuecoB.equals(elementRango.getFechaInicialRangoTermino())) ) {
									
								if((  fechaInicioHuecoA.after(elementRango.getFechaInicialRangoTermino())   && fechaInicioHuecoB.after(elementRango.getFechaInicialRangoTermino())  ) ||
										(  fechaInicioHuecoA.before(elementRango.getFechaInicialRangoArranque()) && fechaInicioHuecoB.before(elementRango.getFechaInicialRangoArranque())  )){
									
									System.out.println("he vito maradona");

								}else {
									
									
									if( (elementTabla.getFechaInicio().after(fechaInicioHuecoA) &&  elementTabla.getFechaInicio().before(fechaInicioHuecoB)) ||
											(elementTabla.getFechaInicio().equals(fechaInicioHuecoA)) || (elementTabla.getFechaInicio().equals(fechaInicioHuecoB)) ) {
												
												if(controlRangoAuto.equals(SiafaConstantes.CERO_LONG)) {
													
													idNiveladaRangoMemoriaAuto = elementRango.getIdNiveladaRangos();
													if(fechaAutoDiferenciar == null) {
														fechaAutoDiferenciar = elementRango.getFechaInicialRangoTermino();
													}
													
													if(elementTabla.getFechaInicio().before(fechaAutoDiferenciar) || elementTabla.getFechaInicio().equals(fechaAutoDiferenciar) ) {
													
														idNiveladaRangoMemoriaAuto = elementRango.getIdNiveladaRangos();
														//montoInsolutoHuecoAutoTablaA = montoInsolutoHuecoAutoTablaA + elementTabla.getInsoluto();
														//montoAmortizaHuecoAutoTablaA = montoAmortizaHuecoAutoTablaA + elementTabla.getAmortizacion();
														//montoInteresHuecoAutoTablaA = montoInteresHuecoAutoTablaA + elementTabla.getInteres();
														//montoIvaHuecoAutoTablaA = montoIvaHuecoAutoTablaA + elementTabla.getIva();
//														fechaAutoInicioHuecoAuno =elementTabla.getFechaInicio();
														conteoMesesRealAutoA++;
														controlRangoAuto++;
													}
													
												}else if(!controlRangoAuto.equals(SiafaConstantes.CERO_LONG)) {
													
													if(idNiveladaRangoMemoriaAuto.equals(elementRango.getIdNiveladaRangos())) {
														
														if(elementTabla.getFechaInicio().before(fechaVidaDiferenciar) || elementTabla.getFechaInicio().equals(fechaVidaDiferenciar) ) {

															//montoInsolutoHuecoAutoTablaA = montoInsolutoHuecoAutoTablaA + elementTabla.getInsoluto();
															//montoAmortizaHuecoAutoTablaA = montoAmortizaHuecoAutoTablaA + elementTabla.getAmortizacion();
															//montoInteresHuecoAutoTablaA = montoInteresHuecoAutoTablaA + elementTabla.getInteres();
															//montoIvaHuecoAutoTablaA = montoIvaHuecoAutoTablaA + elementTabla.getIva();
//															fechaAutoInicioHuecoAdos = elementTabla.getFechaInicio();
															conteoMesesRealAutoA++;
														}
														
													}else {
														
														if(elementTabla.getFechaInicio().after(fechaVidaDiferenciar) ) {
															//montoInsolutoHuecoAutoTablaB = montoInsolutoHuecoAutoTablaB + elementTabla.getInsoluto();
															//montoAmortizaHuecoAutoTablaB = montoAmortizaHuecoAutoTablaB + elementTabla.getAmortizacion();
															//montoInteresHuecoAutoTablaB = montoInteresHuecoAutoTablaB + elementTabla.getInteres();
															//montoIvaHuecoAutoTablaB = montoIvaHuecoAutoTablaB + elementTabla.getIva();
//															if(fechaAutoInicioHuecoBuno == null) {
//																fechaAutoInicioHuecoBuno =elementTabla.getFechaInicio();
//															}
//															fechaAutoInicioHuecoBdos = elementTabla.getFechaInicio();
															conteoMesesRealAutoB++;
														}
													}
											   }
									}
									
								}
								}
						}
					}
				}
				
				
//				////vida
//				////////////////////// me indica obtener el primer cuadro de vida
				modifica = false;
//				FmatFtNiveladaRangosCoberturas fmatFtNiveladaRangosCoberturasVida = (FmatFtNiveladaRangosCoberturas) findUniqueByProperties(FmatFtNiveladaRangosCoberturas.class
//						, "idNiveladaRangos = ? ",idNiveladaRangoMemoriaVida);
//
//				//crea el corrmiento de la primera tabla de vida
//				//recupera tabla de vida del 1er rango de hueco y una tabla clon para hacer un defase de montos y eliminar los registros finales
//				List<Amortizaciones> tablaFinalVidaParcialA = new ArrayList<Amortizaciones>();
//				List<Amortizaciones> tablaFinalVidaParcialAclon = new ArrayList<Amortizaciones>();
//				List<Amortizaciones> tablaFinalVidaParcialBclon = new ArrayList<Amortizaciones>();
//
//				List<FmatFtAmortizaMensualidadNivelada> FmatFtAmortizaMensualidadNiveladaVidaParcialAList = (List<FmatFtAmortizaMensualidadNivelada>)findByProperties(FmatFtAmortizaMensualidadNivelada.class
//						, "operaciones.idOper = ? and conteoEjecucion = ? "
//								+ "and fmatfTCatAccesorioAmortiza.idAccesorio = ? and fechaInicio between ? and ?  "
//								+ "order by idAmortizaMensualidadNivelada asc"
//						,operaciones.getIdOper(),conteoEjecucion,AccesoriosAmortizacion.SEGURO_VIDA.getId()
//						,fmatFtNiveladaRangosCoberturasVida.getFechaInicialRangoArranque()
//						,fmatFtNiveladaRangosCoberturasVida.getFechaInicialRangoTermino());
//				if(!FmatFtAmortizaMensualidadNiveladaVidaParcialAList.isEmpty()) {
//					for (FmatFtAmortizaMensualidadNivelada element : FmatFtAmortizaMensualidadNiveladaVidaParcialAList) {
//							if(element.getConteoEjecucion() != null){
//								Amortizaciones amortiza = new Amortizaciones();
//								amortiza.setId(new AmortizacionesId());
//								amortiza.getId().setIdOPer(element.getOperaciones().getIdOper());
//								amortiza.getId().setNumeroRecibo(element.getNumeroRecibo());
//								amortiza.getId().setOperaciones(element.getOperaciones());
//								amortiza.setInsoluto(element.getInsoluto());
//								amortiza.setAmortizacion(element.getAmortizacion());
//								amortiza.setInteres(element.getInteres());
//								amortiza.setIva(element.getIva());
//								if(element.getExtra() != null) {
//									amortiza.setExtra(element.getExtra());
//								}else{
//									amortiza.setExtra(0.0);
//								}
//								amortiza.setFechaInicio(element.getFechaInicio());
//								amortiza.setFechaFin(element.getFechaFinal());
//
//								if(element.getCatStatusRecibo() != null) {
//									amortiza.setCatStatusRecibo(new CatStatusRecibo(element.getCatStatusRecibo().getIdStatusRecibo()));
//								}
//								if(element.getCatTiposAmortizacion() != null) {
//									amortiza.setCatTiposAmortizacion(new CatTiposAmortizacion(element.getCatTiposAmortizacion().getIdTipoAmortizacion()));
//								}
//								amortiza.setProvision(element.getProvision());
//								amortiza.setComisionApertura(element.getComisionApertura());
//								amortiza.setComisionCedida(element.getComisionCedida());
//								tablaFinalVidaParcialA.add(amortiza);
//								tablaFinalVidaParcialAclon.add(amortiza);
//							}
//					}
//				}
//							
//				Long contadorTamanioProrrateoVida = SiafaConstantes.CERO_LONG;
//				//determina si la fecha existe se opera o no el prorrateo
//				Date fechaInicioTerminaVigenciaVidaA = fmatFtNiveladaRangosCoberturasVida.getFechaInicialRangoTermino();
//
//				//tamanio de prorrateo
//				for (Amortizaciones element : tablaFinalVidaParcialA) {
//					if(fechaInicioHuecoB.before(element.getFechaInicio())) {
//						contadorTamanioProrrateoVida++;
//					}
//				}
//				
//				//crear hueco
//				if(!tablaFinalVidaParcialA.isEmpty()) {
//					for (Amortizaciones bean : tablaFinalVidaParcialA) {
//						if(modifica== true || fechaFinPeriodo.equals(bean.getFechaFin())){
//							
////							if(bean.getInteres() ==0.0) //pago adelantado no se hace nada.
////								continue;
//							if(modifica == false){
//								for (int i=0;i<conteoMesesRealVidaA.intValue(); i++){
//									bean.setFechaInicio(FechaUtil.sumarMeses(bean.getFechaInicio(), 1));
//									bean.setFechaFin( FechaUtil.sumarDias(bean.getFechaFin(), 1));
//									bean.setFechaFin(FechaUtil.ultimoDiaMes(bean.getFechaFin()));
//								}
//							}else{
//								bean.setFechaInicio(FechaUtil.sumarDias(fechaFinRecibo, 1));
//								bean.setFechaFin(FechaUtil.ultimoDiaMes(bean.getFechaInicio()));
//							}
//							fechaFinRecibo =bean.getFechaFin();
//							modifica= true;
//						}
//					}
//				}
//				
//				for (Amortizaciones element : tablaFinalVidaParcialA) {
//					element.setFechaInicio(new java.sql.Timestamp(element.getFechaInicio().getTime()));
//					element.setFechaFin(new java.sql.Timestamp(element.getFechaFin().getTime()));
//				}
//				for (Amortizaciones element : tablaFinalVidaParcialAclon) {
//					element.setFechaInicio(new java.sql.Timestamp(element.getFechaInicio().getTime()));
//					element.setFechaFin(new java.sql.Timestamp(element.getFechaFin().getTime()));
//				}
//				
//				// si la fecha del rango final esta, determina si se prorratea o se pasan ceros
//				Boolean prorrateoTablaVidaActivadoA =false;
//				
//				for (Amortizaciones element : tablaFinalVidaParcialAclon) {
//					if(fechaInicioTerminaVigenciaVidaA.equals(element.getFechaInicio())) {
//						prorrateoTablaVidaActivadoA = true;
//					}
//				}
//				
//				List<Amortizaciones> tablaFinalVidaParcialMemoriaA = new ArrayList<Amortizaciones>();
//				
//				if(prorrateoTablaVidaActivadoA) {
//					
////				     Long contadorVidaStoper = 0L;
////					 Long contadorRecuperaVida = 0L;
////				     contadorRecuperaVida = 12L - conteoMesesRealAutoA;
////					 
////					for (Amortizaciones element : tablaFinalVidaParcialA) {
////							contadorVidaStoper++;
////						    if(contadorVidaStoper > contadorRecuperaVida) {
//////								montoInsolutoHuecoVidaTablaA = montoInsolutoHuecoVidaTablaA + element.getInsoluto();
//////								montoAmortizaHuecoVidaTablaA = montoAmortizaHuecoVidaTablaA + element.getAmortizacion();
//////								montoInteresHuecoVidaTablaA = montoInteresHuecoVidaTablaA + element.getInteres();
//////								montoIvaHuecoVidaTablaA = montoIvaHuecoVidaTablaA + element.getIva();
////							}
////					}
//						
//				}else {
//						for (Amortizaciones element : tablaFinalVidaParcialA) {
//							if((fechaInicioHuecoA).before(element.getFechaInicio()) 
//									|| (fechaInicioHuecoA).equals(element.getFechaInicio()) ) {
//								tablaFinalVidaParcialMemoriaA.add(element);
//							}
//						}
//						
////						for (int i=1;i<=conteoMesesRealVidaA.intValue(); i++) {
////							if(i<=conteoMesesRealVidaA.intValue()) {
//////								montoInsolutoHuecoVidaTablaA = montoInsolutoHuecoVidaTablaA + tablaFinalVidaParcialA.get(i).getInsoluto();
//////								montoAmortizaHuecoVidaTablaA = montoAmortizaHuecoVidaTablaA + tablaFinalVidaParcialA.get(i).getAmortizacion();
//////								montoInteresHuecoVidaTablaA = montoInteresHuecoVidaTablaA + tablaFinalVidaParcialA.get(i).getInteres();
//////								montoIvaHuecoVidaTablaA = montoIvaHuecoVidaTablaA + tablaFinalVidaParcialA.get(i).getIva();
////							}					
////						}
//						
//						//eliminar recibos sobrantes
//						
//						for (int i=1;i<=conteoMesesRealVidaA.intValue(); i++) {
//							if(i<=conteoMesesRealVidaA.intValue()) {
//								tablaFinalVidaParcialA.remove(tablaFinalVidaParcialA.size()-1);
//							}
//						}
//				}
//				
//				
//				//////////////////////////////////////////////////////////////////////////termina vida
//				
//				////auto
//
//				modifica = false;
//				FmatFtNiveladaRangosCoberturas fmatFtNiveladaRangosCoberturasAuto = (FmatFtNiveladaRangosCoberturas) findUniqueByProperties(FmatFtNiveladaRangosCoberturas.class
//						, "idNiveladaRangos = ? ",idNiveladaRangoMemoriaAuto);
//
//				//recupera tabla de vida del 1er rango de hueco y una tabla clon para hacer un defase de montos y eliminar los registros finales
//				List<Amortizaciones> tablaFinalAutoParcialAclon = new ArrayList<Amortizaciones>();
//				List<Amortizaciones> tablaFinalAutoParcialA = new ArrayList<Amortizaciones>();
//				List<Amortizaciones> tablaFinalAutoParcialBclon = new ArrayList<Amortizaciones>();
//				
//				List<FmatFtAmortizaMensualidadNivelada> FmatFtAmortizaMensualidadNiveladaAutoParcialAList = (List<FmatFtAmortizaMensualidadNivelada>)findByProperties(FmatFtAmortizaMensualidadNivelada.class, "operaciones.idOper = ? and conteoEjecucion = ? and fmatfTCatAccesorioAmortiza.idAccesorio = ? and fechaInicio between ? and ?  order by idAmortizaMensualidadNivelada asc"
//						,operaciones.getIdOper(),conteoEjecucion,AccesoriosAmortizacion.SEGURO_AUTO.getId(),fmatFtNiveladaRangosCoberturasAuto.getFechaInicialRangoArranque(),fmatFtNiveladaRangosCoberturasAuto.getFechaInicialRangoTermino());
//				if(!FmatFtAmortizaMensualidadNiveladaAutoParcialAList.isEmpty()) {
//					for (FmatFtAmortizaMensualidadNivelada element : FmatFtAmortizaMensualidadNiveladaAutoParcialAList) {
//							if(element.getConteoEjecucion() != null){
//								Amortizaciones amortiza = new Amortizaciones();
//								amortiza.setId(new AmortizacionesId());
//								amortiza.getId().setIdOPer(element.getOperaciones().getIdOper());
//								amortiza.getId().setNumeroRecibo(element.getNumeroRecibo());
//								amortiza.getId().setOperaciones(element.getOperaciones());
//								amortiza.setInsoluto(element.getInsoluto());
//								amortiza.setAmortizacion(element.getAmortizacion());
//								amortiza.setInteres(element.getInteres());
//								amortiza.setIva(element.getIva());
//								if(element.getExtra() != null) {
//									amortiza.setExtra(element.getExtra());
//								}else{
//									amortiza.setExtra(0.0);
//								}
//								amortiza.setFechaInicio(element.getFechaInicio());
//								amortiza.setFechaFin(element.getFechaFinal());
//
//								if(element.getCatStatusRecibo() != null) {
//									amortiza.setCatStatusRecibo(new CatStatusRecibo(element.getCatStatusRecibo().getIdStatusRecibo()));
//								}
//								if(element.getCatTiposAmortizacion() != null) {
//									amortiza.setCatTiposAmortizacion(new CatTiposAmortizacion(element.getCatTiposAmortizacion().getIdTipoAmortizacion()));
//								}
//								amortiza.setProvision(element.getProvision());
//								amortiza.setComisionApertura(element.getComisionApertura());
//								amortiza.setComisionCedida(element.getComisionCedida());
//								tablaFinalAutoParcialA.add(amortiza);
//								tablaFinalAutoParcialAclon.add(amortiza);
//							}
//					}
//				}
//				
//				Long contadorTamanioProrrateoAuto = SiafaConstantes.CERO_LONG;
//				//determina si la fecha existe se opera o no el prorrateo
//				Date fechaInicioTerminaVigenciaAutoA = fmatFtNiveladaRangosCoberturasAuto.getFechaInicialRangoTermino();
//				
//				//tamanio de prorrateo
//				for (Amortizaciones element : tablaFinalAutoParcialA) {
//					if(fechaInicioHuecoB.before(element.getFechaInicio())) {
//						contadorTamanioProrrateoAuto++;
//					}
//				}
//								
//				//crear hueco
//				if(!tablaFinalAutoParcialA.isEmpty()) {
//					for (Amortizaciones bean : tablaFinalAutoParcialA) {
//						if(modifica== true || fechaFinPeriodo.equals(bean.getFechaFin())){
//							
////							if(bean.getInteres() ==0.0) //pago adelantado no se hace nada.
////								continue;
//							if(modifica == false){
//								for (int i=0;i<conteoMesesRealAutoA.intValue(); i++){
//									bean.setFechaInicio(FechaUtil.sumarMeses(bean.getFechaInicio(), 1));
//									bean.setFechaFin( FechaUtil.sumarDias(bean.getFechaFin(), 1));
//									bean.setFechaFin(FechaUtil.ultimoDiaMes(bean.getFechaFin()));
//								}
//							}else{
//								bean.setFechaInicio(FechaUtil.sumarDias(fechaFinRecibo, 1));
//								bean.setFechaFin(FechaUtil.ultimoDiaMes(bean.getFechaInicio()));
//							}
//							fechaFinRecibo =bean.getFechaFin();
//							modifica= true;
//						}
//					}
//				}
//				
//				for (Amortizaciones element : tablaFinalAutoParcialA) {
//					element.setFechaInicio(new java.sql.Timestamp(element.getFechaInicio().getTime()));
//					element.setFechaFin(new java.sql.Timestamp(element.getFechaFin().getTime()));
//				}
//				for (Amortizaciones element : tablaFinalAutoParcialAclon) {
//					element.setFechaInicio(new java.sql.Timestamp(element.getFechaInicio().getTime()));
//					element.setFechaFin(new java.sql.Timestamp(element.getFechaFin().getTime()));
//				}
//				
//				// si la fecha del rango final esta, determina si se prorratea o se pasan ceros
//				Boolean prorrateoTablaAutoActivadoA =false;
//				
//				for (Amortizaciones element : tablaFinalAutoParcialAclon) {
//					if(fechaInicioTerminaVigenciaAutoA.equals(element.getFechaInicio())) {
//						prorrateoTablaAutoActivadoA = true;
//					}
//				}
//				
//				List<Amortizaciones> tablaFinalAutoParcialMemoriaA = new ArrayList<Amortizaciones>();
//				
//				if(prorrateoTablaAutoActivadoA) {
//					
////						     Long contadorAutoStoper = 0L;
////							 Long contadorRecuperaAuto = 0L;
////						     contadorRecuperaAuto = 12L - conteoMesesRealAutoA;
////						  
////							for (Amortizaciones element : tablaFinalAutoParcialA) {
////								contadorAutoStoper++;
////								if(contadorAutoStoper > contadorRecuperaAuto) {
//////									montoInsolutoHuecoAutoTablaA = montoInsolutoHuecoAutoTablaA + element.getInsoluto();
//////									montoAmortizaHuecoAutoTablaA = montoAmortizaHuecoAutoTablaA + element.getAmortizacion();
//////									montoInteresHuecoAutoTablaA = montoInteresHuecoAutoTablaA + element.getInteres();
//////									montoIvaHuecoAutoTablaA = montoIvaHuecoAutoTablaA + element.getIva();
////								}
////							}
//						
//				}else {
//					for (Amortizaciones element : tablaFinalAutoParcialA) {
//						if((fechaInicioHuecoA).before(element.getFechaInicio()) 
//								|| (fechaInicioHuecoA).equals(element.getFechaInicio()) ) {
//							tablaFinalAutoParcialMemoriaA.add(element);
//						}
//					}
//					
////					for (int i=1;i<=conteoMesesRealAutoA.intValue(); i++) {
////						if(i<=conteoMesesRealAutoA.intValue()) {
//////							montoInsolutoHuecoAutoTablaA = montoInsolutoHuecoAutoTablaA + tablaFinalAutoParcialA.get(i).getInsoluto();
//////							montoAmortizaHuecoAutoTablaA = montoAmortizaHuecoAutoTablaA + tablaFinalAutoParcialA.get(i).getAmortizacion();
//////							montoInteresHuecoAutoTablaA = montoInteresHuecoAutoTablaA + tablaFinalAutoParcialA.get(i).getInteres();
//////							montoIvaHuecoAutoTablaA = montoIvaHuecoAutoTablaA + tablaFinalAutoParcialA.get(i).getIva();
////						}					
////					}
//					
//					//eliminar recibos sobrantes
//					for (int i=1;i<=conteoMesesRealAutoA.intValue(); i++) {
//						if(i<=conteoMesesRealAutoA.intValue()) {
//							tablaFinalAutoParcialA.remove(tablaFinalAutoParcialA.size()-1);
//						}
//					}
//				}
//				
//				////vida
//				
//				//entra en caso de tener monto en el hueco b
//				modifica = false;
//				FmatFtNiveladaRangosCoberturas fmatFtNiveladaRangosCoberturasVidaB = null;
//				
//				if(conteoMesesRealVidaB > 0 ) {
//					
//						Long ultimoReciboConSeguimiento = SiafaConstantes.CERO_LONG;
//						ultimoReciboConSeguimiento = tablaFinalVidaParcialA.get(tablaFinalVidaParcialA.size()-1).getId().getNumeroRecibo();
//					
//						fmatFtNiveladaRangosCoberturasVidaB = (FmatFtNiveladaRangosCoberturas) findUniqueByProperties(FmatFtNiveladaRangosCoberturas.class, "idNiveladaRangos = ? ",idNiveladaRangoMemoriaVida+SiafaConstantes.UNO_LONG);
//					
//						
//						List<Amortizaciones> tablaFinalVidaParcialB = new ArrayList<Amortizaciones>();
//						List<FmatFtAmortizaMensualidadNivelada> FmatFtAmortizaMensualidadNiveladaVidaParcialBList = (List<FmatFtAmortizaMensualidadNivelada>)findByProperties(FmatFtAmortizaMensualidadNivelada.class
//								, "operaciones.idOper = ? and conteoEjecucion = ? and fmatfTCatAccesorioAmortiza.idAccesorio = ? "
//										+ "and fechaInicio between ? and ?  "
//										+ "order by idAmortizaMensualidadNivelada asc"
//								,operaciones.getIdOper(),conteoEjecucion,AccesoriosAmortizacion.SEGURO_VIDA.getId()
//								,fmatFtNiveladaRangosCoberturasVidaB.getFechaInicialRangoArranque(),fmatFtNiveladaRangosCoberturasVidaB.getFechaInicialRangoTermino());
//						
//						if(!FmatFtAmortizaMensualidadNiveladaVidaParcialBList.isEmpty()) {
//							for (FmatFtAmortizaMensualidadNivelada element : FmatFtAmortizaMensualidadNiveladaVidaParcialBList) {
//									if(element.getConteoEjecucion() != null){
//										Amortizaciones amortiza = new Amortizaciones();
//										amortiza.setId(new AmortizacionesId());
//										amortiza.getId().setIdOPer(element.getOperaciones().getIdOper());
//										
//										//re ordenar el recibo en el que me quede
//										ultimoReciboConSeguimiento++;
//										amortiza.getId().setNumeroRecibo(ultimoReciboConSeguimiento);
//										
//										amortiza.getId().setOperaciones(element.getOperaciones());
//										amortiza.setInsoluto(element.getInsoluto());
//										amortiza.setAmortizacion(element.getAmortizacion());
//										amortiza.setInteres(element.getInteres());
//										amortiza.setIva(element.getIva());
//										if(element.getExtra() != null) {
//											amortiza.setExtra(element.getExtra());
//										}else{
//											amortiza.setExtra(0.0);
//										}
//										amortiza.setFechaInicio(element.getFechaInicio());
//										amortiza.setFechaFin(element.getFechaFinal());
//	
//										if(element.getCatStatusRecibo() != null) {
//											amortiza.setCatStatusRecibo(new CatStatusRecibo(element.getCatStatusRecibo().getIdStatusRecibo()));
//										}
//										if(element.getCatTiposAmortizacion() != null) {
//											amortiza.setCatTiposAmortizacion(new CatTiposAmortizacion(element.getCatTiposAmortizacion().getIdTipoAmortizacion()));
//										}
//										amortiza.setProvision(element.getProvision());
//										amortiza.setComisionApertura(element.getComisionApertura());
//										amortiza.setComisionCedida(element.getComisionCedida());
//										tablaFinalVidaParcialB.add(amortiza);
//									}
//							}
//						}
//						
//						if(!FmatFtAmortizaMensualidadNiveladaVidaParcialBList.isEmpty()) {
//							for (FmatFtAmortizaMensualidadNivelada element : FmatFtAmortizaMensualidadNiveladaVidaParcialBList) {
//									if(element.getConteoEjecucion() != null){
//										Amortizaciones amortiza = new Amortizaciones();
//										amortiza.setId(new AmortizacionesId());
//										amortiza.getId().setIdOPer(element.getOperaciones().getIdOper());
//										
//										//re ordenar el recibo en el que me quede
//										ultimoReciboConSeguimiento++;
//										amortiza.getId().setNumeroRecibo(ultimoReciboConSeguimiento);
//										
//										amortiza.getId().setOperaciones(element.getOperaciones());
//										amortiza.setInsoluto(element.getInsoluto());
//										amortiza.setAmortizacion(element.getAmortizacion());
//										amortiza.setInteres(element.getInteres());
//										amortiza.setIva(element.getIva());
//										if(element.getExtra() != null) {
//											amortiza.setExtra(element.getExtra());
//										}else{
//											amortiza.setExtra(0.0);
//										}
//										amortiza.setFechaInicio(element.getFechaInicio());
//										amortiza.setFechaFin(element.getFechaFinal());
//	
//										if(element.getCatStatusRecibo() != null) {
//											amortiza.setCatStatusRecibo(new CatStatusRecibo(element.getCatStatusRecibo().getIdStatusRecibo()));
//										}
//										if(element.getCatTiposAmortizacion() != null) {
//											amortiza.setCatTiposAmortizacion(new CatTiposAmortizacion(element.getCatTiposAmortizacion().getIdTipoAmortizacion()));
//										}
//										amortiza.setProvision(element.getProvision());
//										amortiza.setComisionApertura(element.getComisionApertura());
//										amortiza.setComisionCedida(element.getComisionCedida());
//										tablaFinalVidaParcialBclon.add(amortiza);
//									}
//							}
//						}
//						
//						Date fechaFinPeriodoVidaRecorrer= null;
//						fechaFinPeriodoVidaRecorrer = Parser.obtenerFechaRestandoOsumandoMeses(fechaInicioPeriodo,conteoMesesRealVidaA.intValue());
//						fechaFinPeriodoVidaRecorrer = Parser.obtenerFechaFin(fechaFinPeriodoVidaRecorrer);
//						fechaFinPeriodoVidaRecorrer = new java.sql.Timestamp(fechaFinPeriodoVidaRecorrer.getTime());
//						
//						if(!tablaFinalVidaParcialB.isEmpty()) {
//							for (Amortizaciones bean : tablaFinalVidaParcialB) {
//								if(modifica== true || fechaFinPeriodoVidaRecorrer.equals(bean.getFechaFin())){
//									
//	//								if(bean.getInteres() ==0.0) //pago adelantado no se hace nada.
//	//									continue;
//									if(modifica == false){
//										for (int i=0;i<conteoMesesRealVidaB.intValue(); i++){
//
//											bean.setFechaInicio(FechaUtil.sumarMeses(bean.getFechaInicio(), 1));
//											bean.setFechaFin( FechaUtil.sumarDias(bean.getFechaFin(), 1));
//											bean.setFechaFin(FechaUtil.ultimoDiaMes(bean.getFechaFin()));
//										}
//									}else{
//										bean.setFechaInicio(FechaUtil.sumarDias(fechaFinRecibo, 1));
//										bean.setFechaFin(FechaUtil.ultimoDiaMes(bean.getFechaInicio()));
//									}
//									fechaFinRecibo =bean.getFechaFin();
//									modifica= true;
//								}
//							}
//						}
//						
//						for (Amortizaciones element : tablaFinalVidaParcialB) {
//							element.setFechaInicio(new java.sql.Timestamp(element.getFechaInicio().getTime()));
//							element.setFechaFin(new java.sql.Timestamp(element.getFechaFin().getTime()));
//						}
//						
//						for (Amortizaciones receptor : tablaFinalVidaParcialB) {
//							for (Amortizaciones emisor : tablaFinalVidaParcialMemoriaA) {
//								if(emisor.getNumeroRecibo().equals(receptor.getNumeroRecibo())) {
//									receptor.setInsoluto(emisor.getInsoluto());
//									receptor.setAmortizacion(emisor.getAmortizacion());
//									receptor.setInteres(emisor.getInteres());
//									receptor.setIva(emisor.getIva());
//								}
//							}
//							
//						}
//	
//						System.out.print("1111");
//						
//						//eliminar recibos sobrantes
////						for (int i=0;i<conteoMesesRealVidaB.intValue(); i++) {
////							if(i<=conteoMesesRealVidaB.intValue()) {
//////								montoInsolutoHuecoVidaTablaB = montoInsolutoHuecoVidaTablaB + tablaFinalVidaParcialBclon.get(i).getInsoluto();
//////								montoAmortizaHuecoVidaTablaB = montoAmortizaHuecoVidaTablaB + tablaFinalVidaParcialBclon.get(i).getAmortizacion();
//////								montoInteresHuecoVidaTablaB = montoInteresHuecoVidaTablaB + tablaFinalVidaParcialBclon.get(i).getInteres();
//////								montoIvaHuecoVidaTablaB = montoIvaHuecoVidaTablaB + tablaFinalVidaParcialBclon.get(i).getIva();
////							}					
////						}
//						
//						for (int i=1;i<=conteoMesesRealVidaB.intValue(); i++) {
//							if(i<=conteoMesesRealVidaB.intValue()) {
//								tablaFinalVidaParcialB.remove(tablaFinalVidaParcialB.size()-1);
//							}
//						}
//						
//						System.out.print("1111");
//						
//						//unir tablas
//						for (Amortizaciones element : tablaFinalVidaParcialB) {
//							tablaFinalVidaParcialA.add(element);
//						}
//						
//						System.out.print("1111");
//						
//				}
//				//termina vida hueco b
//				
//				////auto
//				
//				//entra en caso de tener monto en el hueco b
//				modifica = false;
//				FmatFtNiveladaRangosCoberturas fmatFtNiveladaRangosCoberturasAutoB = null;
//				
//				if(conteoMesesRealAutoB > 0 ) {
//					
//					Long ultimoReciboConSeguimientoAuto = SiafaConstantes.CERO_LONG;
//					ultimoReciboConSeguimientoAuto = tablaFinalAutoParcialA.get(tablaFinalAutoParcialA.size()-1).getId().getNumeroRecibo();
//					
//						fmatFtNiveladaRangosCoberturasAutoB = (FmatFtNiveladaRangosCoberturas) findUniqueByProperties
//								(FmatFtNiveladaRangosCoberturas.class, "idNiveladaRangos = ? ",idNiveladaRangoMemoriaAuto+SiafaConstantes.UNO_LONG);
//						
//						
//						List<Amortizaciones> tablaFinalAutoParcialB = new ArrayList<Amortizaciones>();
//						
//						List<FmatFtAmortizaMensualidadNivelada> FmatFtAmortizaMensualidadNiveladaAutoParcialBList = 
//								(List<FmatFtAmortizaMensualidadNivelada>)findByProperties(FmatFtAmortizaMensualidadNivelada.class, 
//										"operaciones.idOper = ? "
//										+ "and conteoEjecucion = ? "
//										+ "and fmatfTCatAccesorioAmortiza.idAccesorio = ? "
//										+ "and fechaInicio between ? and ?  "
//										+ "order by idAmortizaMensualidadNivelada asc"
//								,operaciones.getIdOper(),conteoEjecucion,AccesoriosAmortizacion.SEGURO_AUTO.getId()
//								,fmatFtNiveladaRangosCoberturasAutoB.getFechaInicialRangoArranque(),fmatFtNiveladaRangosCoberturasAutoB.getFechaInicialRangoTermino());
//						
//						if(!FmatFtAmortizaMensualidadNiveladaAutoParcialBList.isEmpty()) {
//							for (FmatFtAmortizaMensualidadNivelada element : FmatFtAmortizaMensualidadNiveladaAutoParcialBList) {
//									if(element.getConteoEjecucion() != null){
//										Amortizaciones amortiza = new Amortizaciones();
//										amortiza.setId(new AmortizacionesId());
//										amortiza.getId().setIdOPer(element.getOperaciones().getIdOper());
//										
//										//re ordenar el recibo en el que me quede
//										ultimoReciboConSeguimientoAuto++;
//										amortiza.getId().setNumeroRecibo(ultimoReciboConSeguimientoAuto);
//										
//										amortiza.getId().setOperaciones(element.getOperaciones());
//										amortiza.setInsoluto(element.getInsoluto());
//										amortiza.setAmortizacion(element.getAmortizacion());
//										amortiza.setInteres(element.getInteres());
//										amortiza.setIva(element.getIva());
//										if(element.getExtra() != null) {
//											amortiza.setExtra(element.getExtra());
//										}else{
//											amortiza.setExtra(0.0);
//										}
//										amortiza.setFechaInicio(element.getFechaInicio());
//										amortiza.setFechaFin(element.getFechaFinal());
//	
//										if(element.getCatStatusRecibo() != null) {
//											amortiza.setCatStatusRecibo(new CatStatusRecibo(element.getCatStatusRecibo().getIdStatusRecibo()));
//										}
//										if(element.getCatTiposAmortizacion() != null) {
//											amortiza.setCatTiposAmortizacion(new CatTiposAmortizacion(element.getCatTiposAmortizacion().getIdTipoAmortizacion()));
//										}
//										amortiza.setProvision(element.getProvision());
//										amortiza.setComisionApertura(element.getComisionApertura());
//										amortiza.setComisionCedida(element.getComisionCedida());
//										tablaFinalAutoParcialB.add(amortiza);
//									}
//							}
//						}
//						
//						if(!FmatFtAmortizaMensualidadNiveladaAutoParcialBList.isEmpty()) {
//							for (FmatFtAmortizaMensualidadNivelada element : FmatFtAmortizaMensualidadNiveladaAutoParcialBList) {
//									if(element.getConteoEjecucion() != null){
//										Amortizaciones amortiza = new Amortizaciones();
//										amortiza.setId(new AmortizacionesId());
//										amortiza.getId().setIdOPer(element.getOperaciones().getIdOper());
//										
//										//re ordenar el recibo en el que me quede
//										ultimoReciboConSeguimientoAuto++;
//										amortiza.getId().setNumeroRecibo(ultimoReciboConSeguimientoAuto);
//										
//										amortiza.getId().setOperaciones(element.getOperaciones());
//										amortiza.setInsoluto(element.getInsoluto());
//										amortiza.setAmortizacion(element.getAmortizacion());
//										amortiza.setInteres(element.getInteres());
//										amortiza.setIva(element.getIva());
//										if(element.getExtra() != null) {
//											amortiza.setExtra(element.getExtra());
//										}else{
//											amortiza.setExtra(0.0);
//										}
//										amortiza.setFechaInicio(element.getFechaInicio());
//										amortiza.setFechaFin(element.getFechaFinal());
//	
//										if(element.getCatStatusRecibo() != null) {
//											amortiza.setCatStatusRecibo(new CatStatusRecibo(element.getCatStatusRecibo().getIdStatusRecibo()));
//										}
//										if(element.getCatTiposAmortizacion() != null) {
//											amortiza.setCatTiposAmortizacion(new CatTiposAmortizacion(element.getCatTiposAmortizacion().getIdTipoAmortizacion()));
//										}
//										amortiza.setProvision(element.getProvision());
//										amortiza.setComisionApertura(element.getComisionApertura());
//										amortiza.setComisionCedida(element.getComisionCedida());
//										tablaFinalAutoParcialBclon.add(amortiza);
//									}
//							}
//						}
//						
//						
//						Date fechaFinPeriodoAutoRecorrer= null;
//						fechaFinPeriodoAutoRecorrer = Parser.obtenerFechaRestandoOsumandoMeses(fechaInicioPeriodo,conteoMesesRealAutoA.intValue());
//						fechaFinPeriodoAutoRecorrer = Parser.obtenerFechaFin(fechaFinPeriodoAutoRecorrer);
//						fechaFinPeriodoAutoRecorrer = new java.sql.Timestamp(fechaFinPeriodoAutoRecorrer.getTime());
//						
//						if(!tablaFinalAutoParcialB.isEmpty()) {
//							for (Amortizaciones bean : tablaFinalAutoParcialB) {
//								if(modifica== true || fechaFinPeriodoAutoRecorrer.equals(bean.getFechaFin())){
//									
//	//								if(bean.getInteres() ==0.0)
//	//									continue;
//									if(modifica == false){
//										for (int i=0;i<conteoMesesRealAutoB.intValue(); i++){
//
//											bean.setFechaInicio(FechaUtil.sumarMeses(bean.getFechaInicio(), 1));
//											bean.setFechaFin( FechaUtil.sumarDias(bean.getFechaFin(), 1));
//											bean.setFechaFin(FechaUtil.ultimoDiaMes(bean.getFechaFin()));
//										}
//									}else{
//										bean.setFechaInicio(FechaUtil.sumarDias(fechaFinRecibo, 1));
//										bean.setFechaFin(FechaUtil.ultimoDiaMes(bean.getFechaInicio()));
//									}
//									fechaFinRecibo =bean.getFechaFin();
//									modifica= true;
//								}
//							}
//						}
//						
//						
//						for (Amortizaciones element : tablaFinalAutoParcialB) {
//							element.setFechaInicio(new java.sql.Timestamp(element.getFechaInicio().getTime()));
//							element.setFechaFin(new java.sql.Timestamp(element.getFechaFin().getTime()));
//						}
//						
//						for (Amortizaciones receptor : tablaFinalAutoParcialB) {
//							for (Amortizaciones emisor : tablaFinalAutoParcialMemoriaA) {
//								if(emisor.getNumeroRecibo().equals(receptor.getNumeroRecibo())) {
//									receptor.setInsoluto(emisor.getInsoluto());
//									receptor.setAmortizacion(emisor.getAmortizacion());
//									receptor.setInteres(emisor.getInteres());
//									receptor.setIva(emisor.getIva());
//								}
//							}
//							
//						}
//						
//						System.out.print("1111");
//
//						//eliminar recibos sobrantes
////						for (int i=0;i<conteoMesesRealAutoB.intValue(); i++) {
////							if(i<=conteoMesesRealAutoB.intValue()) {
//////								montoInsolutoHuecoAutoTablaB = montoInsolutoHuecoAutoTablaB + tablaFinalAutoParcialBclon.get(i).getInsoluto();
//////								montoAmortizaHuecoAutoTablaB = montoAmortizaHuecoAutoTablaB + tablaFinalAutoParcialBclon.get(i).getAmortizacion();
//////								montoInteresHuecoAutoTablaB = montoInteresHuecoAutoTablaB + tablaFinalAutoParcialBclon.get(i).getInteres();
//////								montoIvaHuecoAutoTablaB = montoIvaHuecoAutoTablaB + tablaFinalAutoParcialBclon.get(i).getIva();
////							}					
////						}
//						
//						for (int i=1;i<=conteoMesesRealAutoB.intValue(); i++) {
//							if(i<=conteoMesesRealAutoB.intValue()) {
//								tablaFinalAutoParcialB.remove(tablaFinalAutoParcialB.size()-1);
//							}
//						}
//						
//						System.out.print("1111");
//						
//						//unir tablas
//						for (Amortizaciones element : tablaFinalAutoParcialB) {
//							tablaFinalAutoParcialA.add(element);
//						}
//						
//						System.out.print("1111");
//					
//				}
//				//termina auto hueco b
				
				////cierre vida
				
//				Long ultimoReciboVida = tablaFinalVidaParcialA.get(tablaFinalVidaParcialA.size()-1).getId().getNumeroRecibo();
//				Date ultimoFechaInicioVida = tablaFinalVidaParcialA.get(tablaFinalVidaParcialA.size()-1).getFechaInicio();
//				Date ultimoFechaFinVida = tablaFinalVidaParcialA.get(tablaFinalVidaParcialA.size()-1).getFechaFin();
//				Long contadorVidaCierre = SiafaConstantes.CERO_LONG;
//				
//				if(conteoMesesRealVidaB > 0 ) {
//					
//					int i = 0; 
//					for (Amortizaciones element : tablaFinalVidaParcialBclon) {
//						i++;
//						Timestamp tiempoFin = new java.sql.Timestamp(Parser.obtenerFechaRestandoOsumandoMeses(ultimoFechaFinVida,i).getTime());
//						element.setFechaFin(tiempoFin);
//						Timestamp tiempoInicio = new java.sql.Timestamp(Parser.obtenerFechaRestandoOsumandoMeses(ultimoFechaInicioVida,i).getTime());
//						element.setFechaInicio(tiempoInicio);
//						element.getId().setNumeroRecibo(ultimoReciboVida+i);
//						tablaFinalVidaParcialA.add(element);
//					}
//					
//				}else {
//					Date ultimoFechaInicioVidaIgualar = null;
//					Timestamp tiempo = new java.sql.Timestamp(Parser.obtenerFechaRestandoOsumandoMeses(ultimoFechaInicioVida,-conteoMesesRealVidaA.intValue()).getTime());
//					ultimoFechaInicioVidaIgualar = tiempo;
//					
//					if(!tablaFinalVida.isEmpty()) {
//						for (Amortizaciones element : tablaFinalVida) {
//							
//							if(ultimoFechaInicioVidaIgualar.before(element.getFechaInicio())) {
//								contadorVidaCierre++;
//								Amortizaciones amortiza = new Amortizaciones();
//								
//								amortiza.setAmortizacion(element.getAmortizacion());
//								amortiza.setCatStatusRecibo(element.getCatStatusRecibo());
//								amortiza.setCatTiposAmortizacion(element.getCatTiposAmortizacion());
//								amortiza.setCobrosAmortizacions(element.getCobrosAmortizacions());
//								amortiza.setComisionApertura(element.getComisionApertura());
//								amortiza.setComisionCedida(element.getComisionCedida());
//								amortiza.setExtra(element.getExtra());
//								amortiza.setFechaFin(element.getFechaFin());
//								amortiza.setFechaInicio(element.getFechaInicio());
//								
//								amortiza.setId(new AmortizacionesId());
//								amortiza.getId().setIdOPer(element.getId().getIdOPer());
//								amortiza.getId().setNumeroRecibo(ultimoReciboVida+contadorVidaCierre);
//								amortiza.getId().setOperaciones(operaciones);
//								
//								amortiza.setInsoluto(element.getInsoluto());
//								amortiza.setInteres(element.getInteres());
//								amortiza.setIva(element.getIva());
//								amortiza.setProvision(element.getProvision());
//								
//								tablaFinalVidaParcialA.add(amortiza);
//							}
//						}
//					}
//				}
//				
//				////cierre auto
//				
//				Long ultimoReciboAuto = tablaFinalAutoParcialA.get(tablaFinalAutoParcialA.size()-1).getId().getNumeroRecibo();
//				Date ultimoFechaInicioAuto = tablaFinalAutoParcialA.get(tablaFinalAutoParcialA.size()-1).getFechaInicio();
//				Date ultimoFechaFinAuto = tablaFinalAutoParcialA.get(tablaFinalAutoParcialA.size()-1).getFechaFin();
//				Long contadorAutoCierre = SiafaConstantes.CERO_LONG;
//				
//				if(conteoMesesRealAutoB > 0 ) {
//					
//					int i = 0; 
//					for (Amortizaciones element : tablaFinalAutoParcialBclon) {
//						i++;
//						Timestamp tiempoFin = new java.sql.Timestamp(Parser.obtenerFechaRestandoOsumandoMeses(ultimoFechaFinAuto,i).getTime());
//						element.setFechaFin(tiempoFin);
//						Timestamp tiempoInicio = new java.sql.Timestamp(Parser.obtenerFechaRestandoOsumandoMeses(ultimoFechaInicioAuto,i).getTime());
//						element.setFechaInicio(tiempoInicio);
//						element.getId().setNumeroRecibo(ultimoReciboAuto+i);
//						tablaFinalAutoParcialA.add(element);
//					}
//					
//				}else {
//					
//					Date ultimoFechaInicioAutoIgualar = null;
//					Timestamp tiempo = new java.sql.Timestamp(Parser.obtenerFechaRestandoOsumandoMeses(ultimoFechaInicioAuto,-conteoMesesRealAutoA.intValue()).getTime());
//					ultimoFechaInicioAutoIgualar = tiempo;
//					
//					if(!tablaFinalAuto.isEmpty()) {
//						for (Amortizaciones element : tablaFinalAuto) {
//							
//							if(ultimoFechaInicioAutoIgualar.before(element.getFechaInicio())) {
//								contadorAutoCierre++;
//								Amortizaciones amortiza = new Amortizaciones();
//								
//								amortiza.setAmortizacion(element.getAmortizacion());
//								amortiza.setCatStatusRecibo(element.getCatStatusRecibo());
//								amortiza.setCatTiposAmortizacion(element.getCatTiposAmortizacion());
//								amortiza.setCobrosAmortizacions(element.getCobrosAmortizacions());
//								amortiza.setComisionApertura(element.getComisionApertura());
//								amortiza.setComisionCedida(element.getComisionCedida());
//								amortiza.setExtra(element.getExtra());
//								amortiza.setFechaFin(element.getFechaFin());
//								amortiza.setFechaInicio(element.getFechaInicio());
//								
//								amortiza.setId(new AmortizacionesId());
//								amortiza.getId().setIdOPer(element.getId().getIdOPer());
//								amortiza.getId().setNumeroRecibo(ultimoReciboAuto+contadorAutoCierre);
//								amortiza.getId().setOperaciones(operaciones);
//								
//								amortiza.setInsoluto(element.getInsoluto());
//								amortiza.setInteres(element.getInteres());
//								amortiza.setIva(element.getIva());
//								amortiza.setProvision(element.getProvision());
//								
//								//tablaFinalAutoParcialA.add(amortiza);
//							}
//						}
//					}
//				}
//				
				
				System.out.println("tabla normal");

				for (Amortizaciones element : amortizacionesLista) {
					System.out.println(": "+element.getNumeroRecibo()+" : "+Parser.shDate(element.getFechaInicio())+" : "+Parser.shDate(element.getFechaFin())+" "+""+"  : "+Parser.round2(element.getInsoluto())+" : "+Parser.round2(element.getAmortizacion())+" : "+Parser.round2(element.getInteres())+" : "+Parser.round2(element.getIva())+" : "+Parser.round2(element.getExtra())+" : "+Parser.round2(element.getAmortizacion()+element.getInteres()+element.getIva()+element.getExtra()));
				}
								
//				System.out.println("tabla vida");
//
//				for (Amortizaciones element : tablaFinalVidaParcialA) {
//					System.out.println(": "+element.getNumeroRecibo()+" : "+Parser.shDate(element.getFechaInicio())+" : "+Parser.shDate(element.getFechaFin())+" "+""+"  : "+Parser.round2(element.getInsoluto())+" : "+Parser.round2(element.getAmortizacion())+" : "+Parser.round2(element.getInteres())+" : "+Parser.round2(element.getIva())+" : "+Parser.round2(element.getExtra())+" : "+Parser.round2(element.getAmortizacion()+element.getInteres()+element.getIva()+element.getExtra()));
//				}
//				
//				System.out.println("tabla auto");
//
//				for (Amortizaciones element : tablaFinalAutoParcialA) {
//					System.out.println(": "+element.getNumeroRecibo()+" : "+Parser.shDate(element.getFechaInicio())+" : "+Parser.shDate(element.getFechaFin())+" "+""+"  : "+Parser.round2(element.getInsoluto())+" : "+Parser.round2(element.getAmortizacion())+" : "+Parser.round2(element.getInteres())+" : "+Parser.round2(element.getIva())+" : "+Parser.round2(element.getExtra())+" : "+Parser.round2(element.getAmortizacion()+element.getInteres()+element.getIva()+element.getExtra()));
//				}
//				
//				SqlDatosOperacion datosOperacion = accesoriosFinanManejador.consultarSaldosAccesoriosFinanciados(operacion.getIdOper(), tablaFinalAutoParcialA.get(0).getNumeroRecibo());
//				
//				List<FmatfTAmortizacionesDetalle> detalleListPrincipal = amortizacionProporcionesManejador.generarDetalleTablaAmortizacion(datosOperacion, amortizacionesLista,TipoAmortizacionDetalle.PRINCIPAL_NIVELADA_TABLA.getId());
//				List<FmatfTAmortizacionesDetalle> detalleListVida = amortizacionProporcionesManejador.generarDetalleTablaAmortizacion(datosOperacion, tablaFinalVidaParcialA,TipoAmortizacionDetalle.VIDA_NIVELADA_TABLA.getId());
//				List<FmatfTAmortizacionesDetalle> detalleListAuto = amortizacionProporcionesManejador.generarDetalleTablaAmortizacion(datosOperacion, tablaFinalAutoParcialA,TipoAmortizacionDetalle.AUTO_NIVELADA_TABLA.getId());
//
//	
//				for (FmatfTAmortizacionesDetalle element : detalleListPrincipal) {
//					System.out.println(": "+element.getId().getNumeroRecibo()+" : "+Parser.shDate(element.getFechaInicio())+" : "+Parser.shDate(element.getFechaFin())+" : "+element.getId().getIdAccesorio()+" : "+Parser.round2(element.getInsoluto())+" : "+Parser.round2(element.getCapital())+" : "+Parser.round2(element.getInteres())+" : "+Parser.round2(element.getIva())+" : "+Parser.round2(element.getExtraordinario())+" : "+Parser.round2(element.getCapital()+element.getInteres()+element.getIva()+element.getExtraordinario()));
//				}
//								
//				System.out.println("tabla vida");
//
//				for (FmatfTAmortizacionesDetalle element : detalleListVida) {
//					System.out.println(": "+element.getId().getNumeroRecibo()+" : "+Parser.shDate(element.getFechaInicio())+" : "+Parser.shDate(element.getFechaFin())+" : "+element.getId().getIdAccesorio()+" : "+Parser.round2(element.getInsoluto())+" : "+Parser.round2(element.getCapital())+" : "+Parser.round2(element.getInteres())+" : "+Parser.round2(element.getIva())+" : "+Parser.round2(element.getExtraordinario())+" : "+Parser.round2(element.getCapital()+element.getInteres()+element.getIva()+element.getExtraordinario()));
//				}
//				
//				System.out.println("tabla auto");
//
//				for (FmatfTAmortizacionesDetalle element : detalleListAuto) {
//					System.out.println(": "+element.getId().getNumeroRecibo()+" : "+Parser.shDate(element.getFechaInicio())+" : "+Parser.shDate(element.getFechaFin())+" : "+element.getId().getIdAccesorio()+" : "+Parser.round2(element.getInsoluto())+" : "+Parser.round2(element.getCapital())+" : "+Parser.round2(element.getInteres())+" : "+Parser.round2(element.getIva())+" : "+Parser.round2(element.getExtraordinario())+" : "+Parser.round2(element.getCapital()+element.getInteres()+element.getIva()+element.getExtraordinario()));
//				}
				
				//recuperar listas de amortizacion para pasarlas a tablas de nivelada amortizacion
				
//				List<FmatFtAmortizaMensualidadNivelada> amortizaMensualidadNivelada = new ArrayList<FmatFtAmortizaMensualidadNivelada>();
//
//				System.out.println("tabla amortiza principal");
//				
//				for (Amortizaciones element : amortizacionesLista) {
//					System.out.println(""+element.getId().getNumeroRecibo()+" : "+Parser.round2(element.getInsoluto())+" : "+Parser.round2(element.getAmortizacion())+" : "+Parser.round2(element.getInteres())+" : "+Parser.round2(element.getIva())+" : "+Parser.round2(element.getExtra())+" : "+Parser.round2(element.getAmortizacion()+Parser.round2(element.getInteres()+Parser.round2(element.getIva()+Parser.round2(element.getExtra())))));
//
//					FmatFtAmortizaMensualidadNivelada fmatFtAmortizaMensualidadNivelada = new FmatFtAmortizaMensualidadNivelada();
//					fmatFtAmortizaMensualidadNivelada.setOperaciones(new Operaciones(operaciones.getIdOper()));
//					fmatFtAmortizaMensualidadNivelada.setProspectoOperaciones(new ProspectoOperaciones(operaciones.getProspectoOperaciones().getIdProsOper()));
//					fmatFtAmortizaMensualidadNivelada.setNumeroRecibo(element.getNumeroRecibo());
//					fmatFtAmortizaMensualidadNivelada.setInsoluto(element.getInsoluto());
//					fmatFtAmortizaMensualidadNivelada.setAmortizacion(element.getAmortizacion());
//					fmatFtAmortizaMensualidadNivelada.setInteres(element.getInteres());
//					fmatFtAmortizaMensualidadNivelada.setIva(element.getIva());
//					fmatFtAmortizaMensualidadNivelada.setExtra(element.getExtra());
//					
//					if(element.getCatStatusRecibo() != null) {
//						fmatFtAmortizaMensualidadNivelada.setCatStatusRecibo(new CatStatusRecibo(element.getCatStatusRecibo().getIdStatusRecibo()));
//					}
//					if(element.getCatTiposAmortizacion() != null) {
//						fmatFtAmortizaMensualidadNivelada.setCatTiposAmortizacion(new CatTiposAmortizacion(element.getCatTiposAmortizacion().getIdTipoAmortizacion()));
//					}
//					fmatFtAmortizaMensualidadNivelada.setProvision(element.getProvision());
//					fmatFtAmortizaMensualidadNivelada.setComisionApertura(element.getComisionApertura());
//					fmatFtAmortizaMensualidadNivelada.setComisionCedida(element.getComisionCedida());
//					
//					fmatFtAmortizaMensualidadNivelada.setFmatfTCatAccesorioAmortiza(new FmatfTCatAccesorioAmortiza(AccesoriosAmortizacion.PRINCIPAL.getId()));
//					fmatFtAmortizaMensualidadNivelada.setFmatFtCatProcesoMensNivelada(new FmatFtCatProcesoMensNivelada(ProcesosMensualidadNivelada.CONTINGENCIA.getId()));
//					fmatFtAmortizaMensualidadNivelada.setConteoEjecucion(conteoEjecucion);
//					
//					fmatFtAmortizaMensualidadNivelada.setFechaInicio(element.getFechaInicio());
//					fmatFtAmortizaMensualidadNivelada.setFechaFinal(element.getFechaFin());
//					
//					amortizaMensualidadNivelada.add(fmatFtAmortizaMensualidadNivelada);
//				}
//				
//				System.out.println("tabla amortiza vida");
//				
//				for (Amortizaciones element : tablaFinalVidaParcialA) {
//					System.out.println(""+element.getId().getNumeroRecibo()+" : "+Parser.round2(element.getInsoluto())+" : "+Parser.round2(element.getAmortizacion())+" : "+Parser.round2(element.getInteres())+" : "+Parser.round2(element.getIva())+" : "+Parser.round2(element.getExtra())+" : "+Parser.round2(element.getAmortizacion()+Parser.round2(element.getInteres()+Parser.round2(element.getIva()+Parser.round2(element.getExtra())))));
//					
//					FmatFtAmortizaMensualidadNivelada fmatFtAmortizaMensualidadNivelada = new FmatFtAmortizaMensualidadNivelada();
//					fmatFtAmortizaMensualidadNivelada.setOperaciones(new Operaciones(operaciones.getIdOper()));
//					fmatFtAmortizaMensualidadNivelada.setProspectoOperaciones(new ProspectoOperaciones(operaciones.getProspectoOperaciones().getIdProsOper()));
//					fmatFtAmortizaMensualidadNivelada.setNumeroRecibo(element.getNumeroRecibo());
//					fmatFtAmortizaMensualidadNivelada.setInsoluto(element.getInsoluto());
//					fmatFtAmortizaMensualidadNivelada.setAmortizacion(element.getAmortizacion());
//					fmatFtAmortizaMensualidadNivelada.setInteres(element.getInteres());
//					fmatFtAmortizaMensualidadNivelada.setIva(element.getIva());
//					fmatFtAmortizaMensualidadNivelada.setExtra(element.getExtra());
//					
//					if(element.getCatStatusRecibo() != null) {
//						fmatFtAmortizaMensualidadNivelada.setCatStatusRecibo(new CatStatusRecibo(element.getCatStatusRecibo().getIdStatusRecibo()));
//					}
//					if(element.getCatTiposAmortizacion() != null) {
//						fmatFtAmortizaMensualidadNivelada.setCatTiposAmortizacion(new CatTiposAmortizacion(element.getCatTiposAmortizacion().getIdTipoAmortizacion()));
//					}
//					fmatFtAmortizaMensualidadNivelada.setProvision(element.getProvision());
//					fmatFtAmortizaMensualidadNivelada.setComisionApertura(element.getComisionApertura());
//					fmatFtAmortizaMensualidadNivelada.setComisionCedida(element.getComisionCedida());
//					
//					fmatFtAmortizaMensualidadNivelada.setFmatfTCatAccesorioAmortiza(new FmatfTCatAccesorioAmortiza(AccesoriosAmortizacion.SEGURO_VIDA.getId()));
//					fmatFtAmortizaMensualidadNivelada.setFmatFtCatProcesoMensNivelada(new FmatFtCatProcesoMensNivelada(ProcesosMensualidadNivelada.CONTINGENCIA.getId()));
//					fmatFtAmortizaMensualidadNivelada.setConteoEjecucion(conteoEjecucion);
//					
//					fmatFtAmortizaMensualidadNivelada.setFechaInicio(element.getFechaInicio());
//					fmatFtAmortizaMensualidadNivelada.setFechaFinal(element.getFechaFin());
//
//					amortizaMensualidadNivelada.add(fmatFtAmortizaMensualidadNivelada);
//				}
//				
//				System.out.println("tabla amortiza auto");
//				
//				for (Amortizaciones element : tablaFinalAutoParcialA) {
//					System.out.println(""+element.getId().getNumeroRecibo()+" : "+Parser.round2(element.getInsoluto())+" : "+Parser.round2(element.getAmortizacion())+" : "+Parser.round2(element.getInteres())+" : "+Parser.round2(element.getIva())+" : "+Parser.round2(element.getExtra())+" : "+Parser.round2(element.getAmortizacion()+Parser.round2(element.getInteres()+Parser.round2(element.getIva()+Parser.round2(element.getExtra())))));
//					
//					FmatFtAmortizaMensualidadNivelada fmatFtAmortizaMensualidadNivelada = new FmatFtAmortizaMensualidadNivelada();
//					fmatFtAmortizaMensualidadNivelada.setOperaciones(new Operaciones(operaciones.getIdOper()));
//					fmatFtAmortizaMensualidadNivelada.setProspectoOperaciones(new ProspectoOperaciones(operaciones.getProspectoOperaciones().getIdProsOper()));
//					fmatFtAmortizaMensualidadNivelada.setNumeroRecibo(element.getNumeroRecibo());
//					fmatFtAmortizaMensualidadNivelada.setInsoluto(element.getInsoluto());
//					fmatFtAmortizaMensualidadNivelada.setAmortizacion(element.getAmortizacion());
//					fmatFtAmortizaMensualidadNivelada.setInteres(element.getInteres());
//					fmatFtAmortizaMensualidadNivelada.setIva(element.getIva());
//					fmatFtAmortizaMensualidadNivelada.setExtra(element.getExtra());
//					
//					if(element.getCatStatusRecibo() != null) {
//						fmatFtAmortizaMensualidadNivelada.setCatStatusRecibo(new CatStatusRecibo(element.getCatStatusRecibo().getIdStatusRecibo()));
//					}
//					if(element.getCatTiposAmortizacion() != null) {
//						fmatFtAmortizaMensualidadNivelada.setCatTiposAmortizacion(new CatTiposAmortizacion(element.getCatTiposAmortizacion().getIdTipoAmortizacion()));
//					}
//					fmatFtAmortizaMensualidadNivelada.setProvision(element.getProvision());
//					fmatFtAmortizaMensualidadNivelada.setComisionApertura(element.getComisionApertura());
//					fmatFtAmortizaMensualidadNivelada.setComisionCedida(element.getComisionCedida());
//
//					fmatFtAmortizaMensualidadNivelada.setFmatfTCatAccesorioAmortiza(new FmatfTCatAccesorioAmortiza(AccesoriosAmortizacion.SEGURO_AUTO.getId()));
//					fmatFtAmortizaMensualidadNivelada.setFmatFtCatProcesoMensNivelada(new FmatFtCatProcesoMensNivelada(ProcesosMensualidadNivelada.CONTINGENCIA.getId()));
//					fmatFtAmortizaMensualidadNivelada.setConteoEjecucion(conteoEjecucion);
//
//					fmatFtAmortizaMensualidadNivelada.setFechaInicio(element.getFechaInicio());
//					fmatFtAmortizaMensualidadNivelada.setFechaFinal(element.getFechaFin());
//
//					amortizaMensualidadNivelada.add(fmatFtAmortizaMensualidadNivelada);
//				}
				
				//sumar tablas de amortizacion normal contra vida y auto
//				System.out.println("sumar tabla base con tabla vida y auto......................................");
//				
//				//suma por recibo de tabla base contra tabla de vida
//				for (Amortizaciones element : amortizacionesLista) {
//					for (Amortizaciones elementVida : tablaFinalVidaParcialA) {
//						if(element.getId().getNumeroRecibo().equals(elementVida.getId().getNumeroRecibo())){
//							
//							element.setAmortizacion((element.getAmortizacion())+elementVida.getAmortizacion());
//							element.setExtra((element.getExtra()+elementVida.getExtra()));
//							element.setInsoluto((element.getInsoluto()+elementVida.getInsoluto()));
//							element.setInteres((element.getInteres()+elementVida.getInteres()));
//							element.setIva((element.getIva()+elementVida.getIva()));
//						}
//					}
//				}
//		
//				//suma por recibo de tabla base contra tabla de auto
//				for (Amortizaciones element : amortizacionesLista) {
//					for (Amortizaciones elementAuto : tablaFinalAutoParcialA) {
//						if(element.getId().getNumeroRecibo().equals(elementAuto.getId().getNumeroRecibo())){
//							
//							element.setAmortizacion((element.getAmortizacion())+elementAuto.getAmortizacion());
//							element.setExtra((element.getExtra()+elementAuto.getExtra()));
//							element.setInsoluto((element.getInsoluto()+elementAuto.getInsoluto()));
//							element.setInteres((element.getInteres()+elementAuto.getInteres()));
//							element.setIva((element.getIva()+elementAuto.getIva()));
//						}
//					}
//				}
//				
//				//sumar tablas de detalle normal contra vida y auto
//				System.out.println("tabla amortizacion completa sumada");
//
//				for (Amortizaciones element : amortizacionesLista) {
//					System.out.println("recibo: "+element.getNumeroRecibo()+" inicio: "+Parser.shDate(element.getFechaInicio())+" fin: "+Parser.shDate(element.getFechaFin())+" "+""+" insoluto : "+Parser.round2(element.getInsoluto())+" : "+Parser.round2(element.getAmortizacion())+" : "+Parser.round2(element.getInteres())+" : "+Parser.round2(element.getIva())+" : "+Parser.round2(element.getExtra())+" : "+Parser.round2(element.getAmortizacion()+element.getInteres()+element.getIva()+element.getExtra()));
//				}
//				
//				if(!detalleListPrincipal.isEmpty()) {
//					if(!detalleListVida.isEmpty()) {
//						for (FmatfTAmortizacionesDetalle element : detalleListPrincipal) {
//							for (FmatfTAmortizacionesDetalle elementVida : detalleListVida) {
//								if(element.getId().getNumeroRecibo().equals(elementVida.getId().getNumeroRecibo())) {
//									if(element.getId().getIdAccesorio().equals(elementVida.getId().getIdAccesorio())) {
//										element.setCapital( element.getCapital() + elementVida.getCapital() );
//										element.setInsoluto( element.getInsoluto() + elementVida.getInsoluto() );
//										element.setInteres( element.getInteres() + elementVida.getInteres() );
//										element.setIva(element.getIva() + elementVida.getIva() );
//										element.setExtraordinario( element.getExtraordinario() + elementVida.getExtraordinario() );
//									}
//								}
//							}
//						}
//					}
//				}
//				
//				if(!detalleListPrincipal.isEmpty()) {
//					if(!detalleListAuto.isEmpty()) {
//						for (FmatfTAmortizacionesDetalle element : detalleListPrincipal) {
//							for (FmatfTAmortizacionesDetalle elementAuto : detalleListAuto) {
//								if(element.getId().getNumeroRecibo().equals(elementAuto.getId().getNumeroRecibo())) {
//									if(element.getId().getIdAccesorio().equals(elementAuto.getId().getIdAccesorio())) {
//										element.setCapital( element.getCapital() + elementAuto.getCapital() );
//										element.setInsoluto( element.getInsoluto() + elementAuto.getInsoluto() );
//										element.setInteres( element.getInteres() + elementAuto.getInteres() );
//										element.setIva(element.getIva() + elementAuto.getIva() );
//										element.setExtraordinario( element.getExtraordinario() + elementAuto.getExtraordinario() );
//									}
//								}
//							}
//						}
//					}
//				}
//				
//				System.out.println("tabla detalle completa sumada");
//				
//				for (FmatfTAmortizacionesDetalle element : detalleListPrincipal) {
//					System.out.println(""+element.getId().getNumeroRecibo()+" : "+Parser.shDate(element.getFechaInicio())+" : "+element.getId().getIdAccesorio()+" : "+Parser.round2(element.getInsoluto())+" : "+Parser.round2(element.getCapital())+" : "+Parser.round2(element.getInteres())+" : "+Parser.round2(element.getIva())+" : "+Parser.round2(element.getExtraordinario())+" : "+Parser.round2(element.getCapital()+Parser.round2(element.getInteres()+Parser.round2(element.getIva()+Parser.round2(element.getExtraordinario())))));
//				}
//				
				// base de datos
				
//				List<Amortizaciones> amortizacionesEliminaLista = (List<Amortizaciones>) findByProperties(Amortizaciones.class
//						, "id.operaciones.idOper = ? and fechaInicio >= ? "
//						,operacion.getIdOper(),fechaInicioHuecoA);
//				
//				if(!amortizacionesEliminaLista.isEmpty()) {
//					if(!amortizacionesLista.isEmpty()) {
//						
//						for (Amortizaciones elementReceptor : amortizacionesEliminaLista) {
//							for (Amortizaciones elementEmisor : amortizacionesLista) {
//								if(elementEmisor.getId().getNumeroRecibo().equals(elementReceptor.getId().getNumeroRecibo())) {
//									
////									elementReceptor.setAmortizacion(elementEmisor.getAmortizacion());
////									elementReceptor.setCatStatusRecibo(elementEmisor.getCatStatusRecibo());
////									elementReceptor.setCatTiposAmortizacion(elementEmisor.getCatTiposAmortizacion());
////									elementReceptor.setCobrosAmortizacions(elementEmisor.getCobrosAmortizacions());
////									elementReceptor.setComisionApertura(elementEmisor.getComisionApertura());
////									elementReceptor.setComisionCedida(elementEmisor.getComisionCedida());
////									elementReceptor.setExtra(elementEmisor.getExtra());
//									elementReceptor.setFechaFin(elementEmisor.getFechaFin());
//									elementReceptor.setFechaInicio(elementEmisor.getFechaInicio());
//									
////									elementReceptor.setInsoluto(elementEmisor.getInsoluto());
////									elementReceptor.setInteres(elementEmisor.getInteres());
////									elementReceptor.setIva(elementEmisor.getIva());
////									elementReceptor.setProvision(elementEmisor.getProvision());
//									
//									guardar(elementReceptor);
//									System.out.println(":  "+": "+elementReceptor.getId().getNumeroRecibo()+" : "+Parser.shDate(elementReceptor.getFechaInicio())+" : "+Parser.shDate(elementReceptor.getFechaFin())+" : "+Parser.round2(elementReceptor.getInsoluto())+" : "+Parser.round2(elementReceptor.getAmortizacion())+" : "+Parser.round2(elementReceptor.getInteres())+" : "+Parser.round2(elementReceptor.getIva())+" : "+Parser.round2(elementReceptor.getExtra())+" : "+Parser.round2(elementReceptor.getAmortizacion()+Parser.round2(elementReceptor.getInteres()+Parser.round2(elementReceptor.getIva()+Parser.round2(elementReceptor.getExtra())))));
//								}
//							}
//						}
//					}
//				}
				
				
//				List<FmatfTAmortizacionesDetalle> detalleListPrincipaEliminarlLista = (List<FmatfTAmortizacionesDetalle>) 
//						findByProperties(FmatfTAmortizacionesDetalle.class, "id.idOper = ? and fechaInicio >= ?  ",
//								operacion.getIdOper(),fechaInicioHuecoA);
//				
//				if(!detalleListPrincipaEliminarlLista.isEmpty()) {
//					if(!detalleListPrincipal.isEmpty()) {
//						
//						for (FmatfTAmortizacionesDetalle elementReceptor : detalleListPrincipaEliminarlLista) {
//							for (FmatfTAmortizacionesDetalle elementEmisor : detalleListPrincipal) {
//								if(elementEmisor.getId().getNumeroRecibo().equals(elementReceptor.getId().getNumeroRecibo()) && 
//										elementEmisor.getId().getIdAccesorio().equals(elementReceptor.getId().getIdAccesorio()) ) {
//									
////									elementReceptor.setCapital(elementEmisor.getCapital());
////									elementReceptor.setExtraordinario(elementEmisor.getExtraordinario());
//									elementReceptor.setFechaFin(elementEmisor.getFechaFin());
//									elementReceptor.setFechaInicio(elementEmisor.getFechaInicio());
////									elementReceptor.setInsoluto(elementEmisor.getInsoluto());
////									elementReceptor.setInteres(elementEmisor.getInteres());
////									elementReceptor.setIva(elementEmisor.getIva());
//									
//									guardar(elementReceptor);
//									System.out.println(":  "+": "+elementReceptor.getId().getNumeroRecibo()+" : "+elementReceptor.getId().getIdAccesorio()+" : "+Parser.shDate(elementReceptor.getFechaInicio())+" : "+Parser.shDate(elementReceptor.getFechaFin())+" : "+Parser.round2(elementReceptor.getInsoluto())+" : "+Parser.round2(elementReceptor.getCapital())+" : "+Parser.round2(elementReceptor.getInteres())+" : "+Parser.round2(elementReceptor.getIva())+" : "+Parser.round2(elementReceptor.getExtraordinario())+" : "+Parser.round2(elementReceptor.getCapital()+Parser.round2(elementReceptor.getInteres()+Parser.round2(elementReceptor.getIva()+Parser.round2(elementReceptor.getExtraordinario())))));
//
//								}
//							}
//						}
//					}
//				}
				
				
//				for (FmatFtAmortizaMensualidadNivelada element : amortizaMensualidadNivelada) {
//					System.out.println(":  "+": "+element.getNumeroRecibo()+" : "+element.getFmatfTCatAccesorioAmortiza().getIdAccesorio()+" : "+Parser.shDate(element.getFechaInicio())+" : "+Parser.shDate(element.getFechaFinal())+" : "+Parser.round2(element.getInsoluto())+" : "+Parser.round2(element.getAmortizacion())+" : "+Parser.round2(element.getInteres())+" : "+Parser.round2(element.getIva())+" : "+Parser.round2(element.getExtra())+" : "+Parser.round2(element.getAmortizacion()+Parser.round2(element.getInteres()+Parser.round2(element.getIva()+Parser.round2(element.getExtra())))));
//
//				}
				
//				if(!amortizaMensualidadNivelada.isEmpty()) {
//					List<FmatFtAmortizaMensualidadNivelada> fmatFtAmortizaMensualidadNiveladaPrincipal = (List<FmatFtAmortizaMensualidadNivelada>) 
//							findByProperties(FmatFtAmortizaMensualidadNivelada.class, 
//									"operaciones.idOper = ? "
//									+ "and fechaInicio >= ? "
//									+ "and conteoEjecucion = ? "
//									+ "and fmatfTCatAccesorioAmortiza.idAccesorio = ? "
//									,operacion.getIdOper(),fechaInicioHuecoA,conteoEjecucion,AccesoriosAmortizacion.PRINCIPAL.getId());
//						
//						if(!fmatFtAmortizaMensualidadNiveladaPrincipal.isEmpty()) {
//							if(!amortizaMensualidadNivelada.isEmpty()) {
//								
//								for (FmatFtAmortizaMensualidadNivelada elementReceptor : fmatFtAmortizaMensualidadNiveladaPrincipal) {
//									for (Amortizaciones elementEmisor : amortizacionesLista) {
//										if(elementEmisor.getNumeroRecibo().equals(elementReceptor.getNumeroRecibo())) {
//											elementReceptor.setFechaFinal(elementEmisor.getFechaFin());
//											elementReceptor.setFechaInicio(elementEmisor.getFechaInicio());
//											elementReceptor.setFmatFtCatProcesoMensNivelada(new FmatFtCatProcesoMensNivelada(ProcesosMensualidadNivelada.CONTINGENCIA.getId()));
//											guardar(elementReceptor);											
//											System.out.println(":  "+": "+elementReceptor.getNumeroRecibo()+" : "+Parser.shDate(elementReceptor.getFechaInicio())+" : "+Parser.shDate(elementReceptor.getFechaFinal())+" : "+elementReceptor.getFmatfTCatAccesorioAmortiza().getIdAccesorio()+" : "+Parser.round2(elementReceptor.getInsoluto())+" : "+Parser.round2(elementReceptor.getAmortizacion())+" : "+Parser.round2(elementReceptor.getInteres())+" : "+Parser.round2(elementReceptor.getIva())+" : "+Parser.round2(elementReceptor.getExtra())+" : "+Parser.round2(elementReceptor.getAmortizacion()+elementReceptor.getInteres()+elementReceptor.getIva()+elementReceptor.getExtra()));
//										}
//									}
//								}
//							}
//						}
//				}
				System.out.println("tabla principal nivelada");
				if(!amortizacionesLista.isEmpty()) {
					List<FmatFtAmortizaMensualidadNivelada> fmatFtAmortizaMensualidadNiveladaPrincipal = (List<FmatFtAmortizaMensualidadNivelada>) 
							findByProperties(FmatFtAmortizaMensualidadNivelada.class, 
									"operaciones.idOper = ? "
									+ "and fechaInicio >= ? "
									+ "and conteoEjecucion = ? "
									+ "and fmatfTCatAccesorioAmortiza.idAccesorio = ? "
									,operacion.getIdOper(),fechaInicioHuecoA,conteoEjecucion,AccesoriosAmortizacion.PRINCIPAL.getId());
						
						if(!fmatFtAmortizaMensualidadNiveladaPrincipal.isEmpty()) {
								
								for (FmatFtAmortizaMensualidadNivelada elementReceptor : fmatFtAmortizaMensualidadNiveladaPrincipal) {
									for (Amortizaciones elementEmisor : amortizacionesLista) {
										if(elementEmisor.getNumeroRecibo().equals(elementReceptor.getNumeroRecibo())) {
											elementReceptor.setFechaFinal(elementEmisor.getFechaFin());
											elementReceptor.setFechaInicio(elementEmisor.getFechaInicio());
											elementReceptor.setFmatFtCatProcesoMensNivelada(new FmatFtCatProcesoMensNivelada(ProcesosMensualidadNivelada.CONTINGENCIA.getId()));
											guardar(elementReceptor);											
											System.out.println(":  "+": "+elementReceptor.getNumeroRecibo()+" : "+Parser.shDate(elementReceptor.getFechaInicio())+" : "+Parser.shDate(elementReceptor.getFechaFinal())+" : "+elementReceptor.getFmatfTCatAccesorioAmortiza().getIdAccesorio()+" : "+Parser.round2(elementReceptor.getInsoluto())+" : "+Parser.round2(elementReceptor.getAmortizacion())+" : "+Parser.round2(elementReceptor.getInteres())+" : "+Parser.round2(elementReceptor.getIva())+" : "+Parser.round2(elementReceptor.getExtra())+" : "+Parser.round2(elementReceptor.getAmortizacion()+elementReceptor.getInteres()+elementReceptor.getIva()+elementReceptor.getExtra()));
										}
									}
								}
						}
				}
				
				System.out.println("tabla vida nivelada");
				if(!amortizacionesLista.isEmpty()) {
					List<FmatFtAmortizaMensualidadNivelada> fmatFtAmortizaMensualidadNiveladaVida = (List<FmatFtAmortizaMensualidadNivelada>) 
							findByProperties(FmatFtAmortizaMensualidadNivelada.class, 
									"operaciones.idOper = ? "
									+ "and fechaInicio >= ? "
									+ "and conteoEjecucion = ? "
									+ "and fmatfTCatAccesorioAmortiza.idAccesorio = ? "
									,operacion.getIdOper(),fechaInicioHuecoA,conteoEjecucion,AccesoriosAmortizacion.SEGURO_VIDA.getId());
						
						if(!fmatFtAmortizaMensualidadNiveladaVida.isEmpty()) {
								
								for (FmatFtAmortizaMensualidadNivelada elementReceptor : fmatFtAmortizaMensualidadNiveladaVida) {
									for (Amortizaciones elementEmisor : amortizacionesLista) {
										if(elementEmisor.getNumeroRecibo().equals(elementReceptor.getNumeroRecibo())) {
											elementReceptor.setFechaFinal(elementEmisor.getFechaFin());
											elementReceptor.setFechaInicio(elementEmisor.getFechaInicio());
											elementReceptor.setFmatFtCatProcesoMensNivelada(new FmatFtCatProcesoMensNivelada(ProcesosMensualidadNivelada.CONTINGENCIA.getId()));
											guardar(elementReceptor);											
											System.out.println(":  "+": "+elementReceptor.getNumeroRecibo()+" : "+Parser.shDate(elementReceptor.getFechaInicio())+" : "+Parser.shDate(elementReceptor.getFechaFinal())+" : "+elementReceptor.getFmatfTCatAccesorioAmortiza().getIdAccesorio()+" : "+Parser.round2(elementReceptor.getInsoluto())+" : "+Parser.round2(elementReceptor.getAmortizacion())+" : "+Parser.round2(elementReceptor.getInteres())+" : "+Parser.round2(elementReceptor.getIva())+" : "+Parser.round2(elementReceptor.getExtra())+" : "+Parser.round2(elementReceptor.getAmortizacion()+elementReceptor.getInteres()+elementReceptor.getIva()+elementReceptor.getExtra()));
										}
									}
								}
						}
				}
				
				System.out.println("tabla auto nivelada");
				if(!amortizacionesLista.isEmpty()) {
					List<FmatFtAmortizaMensualidadNivelada> fmatFtAmortizaMensualidadNiveladaAuto = (List<FmatFtAmortizaMensualidadNivelada>) 
							findByProperties(FmatFtAmortizaMensualidadNivelada.class, 
									"operaciones.idOper = ? "
									+ "and fechaInicio >= ? "
									+ "and conteoEjecucion = ? "
									+ "and fmatfTCatAccesorioAmortiza.idAccesorio = ? "
									,operacion.getIdOper(),fechaInicioHuecoA,conteoEjecucion,AccesoriosAmortizacion.SEGURO_AUTO.getId());
						
						if(!fmatFtAmortizaMensualidadNiveladaAuto.isEmpty()) {
								
								for (FmatFtAmortizaMensualidadNivelada elementReceptor : fmatFtAmortizaMensualidadNiveladaAuto) {
									for (Amortizaciones elementEmisor : amortizacionesLista) {
										if(elementEmisor.getNumeroRecibo().equals(elementReceptor.getNumeroRecibo())) {
											elementReceptor.setFechaFinal(elementEmisor.getFechaFin());
											elementReceptor.setFechaInicio(elementEmisor.getFechaInicio());
											elementReceptor.setFmatFtCatProcesoMensNivelada(new FmatFtCatProcesoMensNivelada(ProcesosMensualidadNivelada.CONTINGENCIA.getId()));
											guardar(elementReceptor);											
											System.out.println(":  "+": "+elementReceptor.getNumeroRecibo()+" : "+Parser.shDate(elementReceptor.getFechaInicio())+" : "+Parser.shDate(elementReceptor.getFechaFinal())+" : "+elementReceptor.getFmatfTCatAccesorioAmortiza().getIdAccesorio()+" : "+Parser.round2(elementReceptor.getInsoluto())+" : "+Parser.round2(elementReceptor.getAmortizacion())+" : "+Parser.round2(elementReceptor.getInteres())+" : "+Parser.round2(elementReceptor.getIva())+" : "+Parser.round2(elementReceptor.getExtra())+" : "+Parser.round2(elementReceptor.getAmortizacion()+elementReceptor.getInteres()+elementReceptor.getIva()+elementReceptor.getExtra()));
										}
									}
								}
						}
				}
				
				
				Boolean activaCorrimientoRangosAuto = false;
				
				List<FmatFtNiveladaRangosCoberturas> FmatFtNiveladaRangosCoberturasList = (List<FmatFtNiveladaRangosCoberturas>) 
						findByProperties(FmatFtNiveladaRangosCoberturas.class, "operaciones.idOper = ? ",operacion.getIdOper());
				if(!FmatFtNiveladaRangosCoberturasList.isEmpty()) {
					
					for (FmatFtNiveladaRangosCoberturas element : FmatFtNiveladaRangosCoberturasList) {
						
						
						if(activaCorrimientoRangosAuto) {
							
							Timestamp tiempoArranque = new java.sql.Timestamp(Parser.obtenerFechaRestandoOsumandoMeses(element.getFechaInicialRangoArranque(),+ meses).getTime());
							element.setFechaInicialRangoArranque(tiempoArranque);
							
							Timestamp tiempo = new java.sql.Timestamp(Parser.obtenerFechaRestandoOsumandoMeses(element.getFechaInicialRangoTermino(),+ meses).getTime());
							element.setFechaInicialRangoTermino(tiempo);
							activaCorrimientoRangosAuto = true;
						}
						if(idNiveladaRangoMemoriaAuto.equals(element.getIdNiveladaRangos())) {
							element.setMesesContingenciaAuto((conteoMesesRealAutoA==null?0L:conteoMesesRealAutoA));
							
							if(element.getFechaInicialRangoArranque().equals(fechaInicioHuecoA)) {
								Timestamp tiempo = new java.sql.Timestamp(Parser.obtenerFechaRestandoOsumandoMeses(element.getFechaInicialRangoArranque(),+ meses).getTime());
								element.setFechaInicialRangoArranque(tiempo);
							}
							
							Timestamp tiempo = new java.sql.Timestamp(Parser.obtenerFechaRestandoOsumandoMeses(element.getFechaInicialRangoTermino(),+ meses).getTime());
							element.setFechaInicialRangoTermino(tiempo);
							activaCorrimientoRangosAuto = true;
							
						}
						if(conteoMesesRealAutoB > 0) {
							if(element.getIdNiveladaRangos().equals(idNiveladaRangoMemoriaAuto+SiafaConstantes.UNO_LONG)) {
								element.setMesesContingenciaAuto((conteoMesesRealAutoB==null?0L:conteoMesesRealAutoB));
							}
						}
					
						
						
						if(idNiveladaRangoMemoriaVida.equals(element.getIdNiveladaRangos())) {
							element.setMesesContingenciaVida((conteoMesesRealVidaA==null?0L:conteoMesesRealVidaA));

						}
						if(conteoMesesRealVidaB > 0) {
							if(element.getIdNiveladaRangos().equals(idNiveladaRangoMemoriaVida+SiafaConstantes.UNO_LONG)) {
								element.setMesesContingenciaVida((conteoMesesRealVidaB==null?0L:conteoMesesRealVidaB));
							}
						}
						
						System.out.print("id: "+element.getIdNiveladaRangos()+"; fechaArranque: "+element.getFechaInicialRangoArranque()+"; fechaTermino: "+element.getFechaInicialRangoTermino()); 
						
						guardar(element);
					}
				}
				
				System.out.print("final");
				
				if(nuevo) {
					insertar(contingenciaDetalle);
				}else {
					guardar(contingenciaDetalle);
				}
				
				
				
			}
			
		}else {
			
			if(operaciones.getFmatfTCatEstatusCartera().getIdEstatusCartera().intValue() ==  ID_ESTATUS_CARTERA_VIG && 
					operaciones.getProspectoOperaciones().getCatStatusOperacion().getCveStatus().intValue() ==CVE_ESTATUS_OPERACION_VIG){
				
				List<Amortizaciones> amortizacionesLista = (List<Amortizaciones>) findByProperty("id.operaciones.idOper", operaciones.getIdOper(), Amortizaciones.class, Order.asc("id.numeroRecibo"));
				
				for (Amortizaciones bean: amortizacionesLista){
					
					if(modifica== true || fechaFinPeriodo.equals(bean.getFechaFin())){
						
						if(bean.getInteres() ==0.0) //pago adelantado no se hace nada.
							continue;
						
						if(modifica == false){
							//se recorre para los meses calculados
							for (int i=0;i<meses; i++){
								bean.setFechaInicio(FechaUtil.sumarMeses(bean.getFechaInicio(), 1));
								
								bean.setFechaFin( FechaUtil.sumarDias(bean.getFechaFin(), 1));//Me voy al mens inmediato superior
								bean.setFechaFin(FechaUtil.ultimoDiaMes(bean.getFechaFin()));
								
							}
							System.out.println("Registro con cambios :" + bean.getNumeroRecibo() +"\t FIni:"+ bean.getFechaInicio()+ "\t Ffin:" + bean.getFechaFin() );
						}else{//recorre fechas de los demas recibos 
							bean.setFechaInicio(FechaUtil.sumarDias(fechaFinRecibo, 1));
							bean.setFechaFin(FechaUtil.ultimoDiaMes(bean.getFechaInicio()));
						}
						fechaFinRecibo =bean.getFechaFin();
						
						
						System.out.println("Recibo con cambios:" + bean.getNumeroRecibo() +
											"\t FIni:"+ bean.getFechaInicio()+ 
											"\t Ffin:" + bean.getFechaFin() + 
								  			"\t Insoluto:" + bean.getInsoluto() +
								  			"\t Amortizacion:" + bean.getAmortizacion() +
											"\t Interes:" + bean.getInteres() + 
											"\t iva:" + bean.getIva() );
						modifica= true;
					}
//					else{
//						System.out.println("Recibo sin cambios:" + bean.getNumeroRecibo() +
//								"\t FIni:"+ bean.getFechaInicio()+ 
//								"\t Ffin:" + bean.getFechaFin() + 
//					  			"\t Insoluto:" + bean.getInsoluto() +
//					  			"\t Amortizacion:" + bean.getAmortizacion() +
//								"\t Interes:" + bean.getInteres() + 
//								"\t iva:" + bean.getIva() );
//					}
				}
				
				if(modifica == true){
					List<FmatfTAmortizacionesDetalle> recibosDetalleList = (List<FmatfTAmortizacionesDetalle>)findByProperty("id.idOper", 
							operaciones.getIdOper(), FmatfTAmortizacionesDetalle.class, Order.asc("id.numeroRecibo"));
					
					for (Amortizaciones bean: amortizacionesLista){
						guardar(bean);
						guardarDetalleAmortizacion(operaciones.getIdOper(),contingenciaDetalle.getFechaInicio(),bean,recibosDetalleList);
					}
					for (FmatfTAmortizacionesDetalle detalleBean: recibosDetalleList){
						if(contingenciaDetalle.getFechaInicio().after(detalleBean.getFechaFin()) ){
//							System.out.println("Recibo detalle sin cambios:" + detalleBean.getId().getNumeroRecibo() + "\t accesorio:"+ " "
//									+"\t FIni:"+ detalleBean.getFechaInicio()+ "\t Ffin:" + detalleBean.getFechaFin() );
							continue;
						}else{
							guardar(detalleBean);
						}
					}
					
					
					List<VariantesExtra> pagosIrregulares = datosUnidadManejador.consultaPagosIrregulates(operaciones.getProspectoOperaciones().getIdProsOper());
					if(pagosIrregulares.size() > 0){
						guardarFechasExtraordinarios(contingenciaDetalle.getFechaInicio(),pagosIrregulares,meses );
						
						for(VariantesExtra extra: pagosIrregulares){
							if(contingenciaDetalle.getFechaInicio().after(extra.getFechaPago())){
//								System.out.println("REcibo sin guardar:" + extra.getId().getNumeroPago() + "fechaPago:" + extra.getFechaPago());
								continue;
							}else{
								guardar(extra);
//								System.out.println("REcibo guardado   :" + extra.getId().getNumeroPago() + "fechaPago:" + extra.getFechaPago());
							}
						}
						
					}
						
					if(nuevo)
						insertar(contingenciaDetalle);
					else
						guardar(contingenciaDetalle);
				}
				
			}else{
				throw new FinanMadridException("error.general","No se puede cambiar fechas, estatus de la operacion/cartea no es vigente");
			}
			System.out.println("Termina alteracion a amortizaciones");
			
		}
		
		
		
			
	}
	public void ejecutarDatos( Long idOper,int recibo, int meses, boolean ajustaCont) throws FinanMadridException {
		

		final int ID_ESTATUS_CARTERA_VIG = 1;
		final int CVE_ESTATUS_OPERACION_VIG = 7;
		
		log.debug("procesando tablas de amortizacion con fechas...");
		boolean modifica = false;
		boolean nuevo = true;
		
		short idContingencia = 2;
		SimpleDateFormat objSDF = new SimpleDateFormat("MM-dd-yyyy"); 
		Date fechaInicioContingencia= new Date();
//		Date fechaInicioPeriodo = new Date();
		
		Date fechaFinRecibo= null;
		//busca contrato para meter validaciones
		Operaciones operaciones=(Operaciones) this.findById(idOper, Operaciones.class);
		
		List <FmatfTContingencias> contingencias =(List<FmatfTContingencias>) findAll(FmatfTContingencias.class,"id" );
		FmatfTContingencias contingencia=null;
		for (FmatfTContingencias element:contingencias) {
			contingencia = element;
		}
		idContingencia= contingencia.getId();	
		
		if(operaciones== null)
			throw new FinanMadridException("error.general","El contrato "+idOper+"| No existe en SIAFA");				
		
		System.out.println("PROCESA CONTRATO: " + operaciones.getNumeroContrato());
		FmatfTContingenciaDetalleId idContingenciaDetalle = new FmatfTContingenciaDetalleId();;
		
		idContingenciaDetalle.setIdContingencia(idContingencia);//solo hay una contingencia
		idContingenciaDetalle.setIdOper(new Integer(idOper.toString()));
		
		FmatfTContingenciaDetalle contingenciaDetalle =(FmatfTContingenciaDetalle) findById(idContingenciaDetalle, FmatfTContingenciaDetalle.class); 
			
		//Si ya existe y ya fue proesado o tiene fecha de aplicacion de 1-abr-2020
		if(contingenciaDetalle!=null ){					//"04-01-2020"
			nuevo = false;
			//sumar a los meses de la tabla dos meses mas de acuerdo al excel
//			fechaInicioPeriodo =  FechaUtil.sumarMeses(contingenciaDetalle.getFechaInicio(), contingenciaDetalle.getMeses().intValue() );//sumar a la fecha de inicio los meses totales
			fechaInicioContingencia =contingenciaDetalle.getFechaInicio();
			if(ajustaCont){
				contingenciaDetalle.setLlamada(true);
				Integer nvoDuracion = contingenciaDetalle.getMeses().intValue()  +meses;
				contingenciaDetalle.setMeses(nvoDuracion.shortValue());
				
				contingenciaDetalle.setFechaFin(FechaUtil.sumarMeses(contingenciaDetalle.getFechaFin(),meses));
				contingenciaDetalle.setFechaFin(FechaUtil.ultimoDiaMes(contingenciaDetalle.getFechaFin() ));	
			}
			
		}
		else //si es nuevo crea el registro
			throw new FinanMadridException("error.general","El contrato "+idOper+"| No es beneficiado covid");

		
		if(operaciones.getFmatfTCatEstatusCartera().getIdEstatusCartera().intValue() ==  ID_ESTATUS_CARTERA_VIG && 
				operaciones.getProspectoOperaciones().getCatStatusOperacion().getCveStatus().intValue() ==CVE_ESTATUS_OPERACION_VIG){
			
			List<Amortizaciones> amortizacionesLista = (List<Amortizaciones>) findByProperty("id.operaciones.idOper", operaciones.getIdOper(), Amortizaciones.class, Order.asc("id.numeroRecibo"));
			
			for (Amortizaciones bean: amortizacionesLista){
				if(modifica== true || bean.getNumeroRecibo().intValue() == recibo){
					
					if(bean.getInteres() ==0.0) //pago adelantado no se hace nada.
						continue;
					
					if(modifica == false){
						//se recorre para los meses calculados
						for (int i=0;i<Math.abs(meses); i++){
							if(meses > 0){
								bean.setFechaInicio(FechaUtil.sumarMeses(bean.getFechaInicio(), 1));
								bean.setFechaFin(FechaUtil.ultimoDiaMes(bean.getFechaInicio()));
//								bean.setFechaFin( FechaUtil.sumarDias(bean.getFechaFin(), 1));//Me voy al mens inmediato superior
//								bean.setFechaFin(FechaUtil.ultimoDiaMes(bean.getFechaFin()));
							}else{
								bean.setFechaInicio(FechaUtil.sumarMeses(bean.getFechaInicio(), -1));
								bean.setFechaFin(FechaUtil.ultimoDiaMes(bean.getFechaInicio()));
							}
							
						}
						System.out.println("Registro con cambios :" + bean.getNumeroRecibo() +"\t FIni:"+ bean.getFechaInicio()+ "\t Ffin:" + bean.getFechaFin() );
					}else{//recorre fechas de los demas recibos 
						bean.setFechaInicio(FechaUtil.sumarDias(fechaFinRecibo, 1));
						bean.setFechaFin(FechaUtil.ultimoDiaMes(bean.getFechaInicio()));
					}
					fechaFinRecibo =bean.getFechaFin();
					
					
					System.out.println("Recibo con cambios:" + bean.getNumeroRecibo() +
										"\t FIni:"+ bean.getFechaInicio()+ 
										"\t Ffin:" + bean.getFechaFin() + 
							  			"\t Insoluto:" + bean.getInsoluto() +
							  			"\t Amortizacion:" + bean.getAmortizacion() +
										"\t Interes:" + bean.getInteres() + 
										"\t iva:" + bean.getIva() );
					modifica= true;
				}
//				else{
//					System.out.println("Recibo sin cambios:" + bean.getNumeroRecibo() +
//							"\t FIni:"+ bean.getFechaInicio()+ 
//							"\t Ffin:" + bean.getFechaFin() + 
//				  			"\t Insoluto:" + bean.getInsoluto() +
//				  			"\t Amortizacion:" + bean.getAmortizacion() +
//							"\t Interes:" + bean.getInteres() + 
//							"\t iva:" + bean.getIva() );
//				}
			}
			
			if(modifica == true){
				List<FmatfTAmortizacionesDetalle> recibosDetalleList = (List<FmatfTAmortizacionesDetalle>)findByProperty("id.idOper", 
						operaciones.getIdOper(), FmatfTAmortizacionesDetalle.class, Order.asc("id.numeroRecibo"));
				
				for (Amortizaciones bean: amortizacionesLista){
					guardar(bean);
					guardarDetalleAmortizacion(operaciones.getIdOper(),fechaInicioContingencia,bean,recibosDetalleList);
				}
				for (FmatfTAmortizacionesDetalle detalleBean: recibosDetalleList){
					if(fechaInicioContingencia.after(detalleBean.getFechaFin()) ){
//						System.out.println("Recibo detalle sin cambios:" + detalleBean.getId().getNumeroRecibo() + "\t accesorio:"+ " "
//								+"\t FIni:"+ detalleBean.getFechaInicio()+ "\t Ffin:" + detalleBean.getFechaFin() );
						continue;
					}else{
						guardar(detalleBean);
					}
				}
				
				
				List<VariantesExtra> pagosIrregulares = datosUnidadManejador.consultaPagosIrregulates(operaciones.getProspectoOperaciones().getIdProsOper());
				if(pagosIrregulares.size() > 0){
					guardarFechasExtraordinarios(fechaInicioContingencia,pagosIrregulares,meses );
					
					for(VariantesExtra extra: pagosIrregulares){
						if(fechaInicioContingencia.after(extra.getFechaPago())){
//							System.out.println("REcibo sin guardar:" + extra.getId().getNumeroPago() + "fechaPago:" + extra.getFechaPago());
							continue;
						}else{
							guardar(extra);
//							System.out.println("REcibo guardado   :" + extra.getId().getNumeroPago() + "fechaPago:" + extra.getFechaPago());
						}
					}
					
				}
				
				if(ajustaCont){
					guardar(contingenciaDetalle);	
				}
				
			}
			
		}else{
			throw new FinanMadridException("error.general","No se puede cambiar fechas, estatus de la operacion/cartea no es vigente");
		}
		System.out.println("Termina alteracion a amortizaciones");
				
	}
	public String verificarFechasDiferidas(Long  operacion) throws FinanMadridException {
		
		if(operacion== null)
			throw new FinanMadridException("error.general","El contrato "+operacion+"| No existe en SIAFA");				
		
		System.out.println("VERIFICA CONTRATO: " +operacion);
			
		List<Amortizaciones> amortizacionesLista = (List<Amortizaciones>) findByProperty("id.operaciones.idOper", operacion, Amortizaciones.class, Order.asc("id.numeroRecibo"));
		String respuesta ="";
		short idContingencia = 2;
		Integer opera=  new Integer(operacion.toString());
		
		List <FmatfTContingencias> contingencias =(List<FmatfTContingencias>) findAll(FmatfTContingencias.class,"id" );
		FmatfTContingencias contingencia=null;
		for (FmatfTContingencias element:contingencias) {
			contingencia = element;
		}
		idContingencia= contingencia.getId();
		
		FmatfTContingenciaDetalleId idContingenciaDetalle = new  FmatfTContingenciaDetalleId(idContingencia,opera);
		FmatfTContingenciaDetalle contingenciaDetalle =(FmatfTContingenciaDetalle) findById(idContingenciaDetalle, FmatfTContingenciaDetalle.class); 

		if(contingenciaDetalle==null)
			respuesta ="El contrato: "+operacion+ " No tiene beneficio por Covid";
//			throw new FinanMadridException("error.general","El contrato: "+operacion+ "No tiene beneficio por Covid" );
		else{
			respuesta = FechaUtil.formateaFechas(contingenciaDetalle.getFechaAplicacion(), "dd MMMM yyyy")+"@"
					+ contingenciaDetalle.getMeses() +"@"
					+ FechaUtil.formateaFechas(contingenciaDetalle.getFechaInicio(), "dd MMMM yyyy")+"@"
					+ FechaUtil.formateaFechas(contingenciaDetalle.getFechaFin(), "dd MMMM yyyy") ;
			 
			
			for (Amortizaciones bean: amortizacionesLista){
				
				if(FechaUtil.diferenciaMeses(contingenciaDetalle.getFechaInicio(), bean.getFechaInicio()) >0){
					if(bean.getInteres() >0 && bean.getIva() > 0  && FechaUtil.anterior(bean.getFechaInicio(), bean.getFechaFin() )  ){
						System.out.println("Primer REcibo con corrimiento:" + bean.getNumeroRecibo() + " fechas: " + bean.getFechaInicio() + "--" + bean.getFechaFin());
						respuesta = respuesta + "@" + bean.getNumeroRecibo() + "@" + FechaUtil.formateaFechas(bean.getFechaInicio(), "dd MMMM yyyy")+ "@" + FechaUtil.formateaFechas(bean.getFechaFin(), "dd MMMM yyyy");
						break;
					}
				}
					System.out.println("REcibo:" + bean.getNumeroRecibo() + " fechas: " + bean.getFechaInicio() + "--" + bean.getFechaFin());
			}	
		}
		

	System.out.println("Termina verificacion a amortizaciones");
	return respuesta;
	}

	 void guardarFechasExtraordinarios(Date fechaInicial, List<VariantesExtra> pagosIrregulares,int meses ) throws FinanMadridException {
		try{	
			for (VariantesExtra extra: pagosIrregulares){
				if( extra.getFechaPago().after(fechaInicial) ) {
					extra.setFechaPago(FechaUtil.sumarMeses(extra.getFechaPago() , meses));
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al guardar pagos extraordinarios");
		}
	}
	
	 void guardarDetalleAmortizacion(Long idOPer,Date fechaInicialDetalle,Amortizaciones amortizacionesBean,List<FmatfTAmortizacionesDetalle> recibosDetalleList) throws FinanMadridException {
		try{	
			Date fechaFinRecibo= null;
			Date fechaInicioRecibo= null;
			
				fechaFinRecibo = amortizacionesBean.getFechaFin();
				fechaInicioRecibo = amortizacionesBean.getFechaInicio();
			
					for (FmatfTAmortizacionesDetalle beanDetalle : recibosDetalleList) {
						if(beanDetalle.getId().getNumeroRecibo().intValue() == amortizacionesBean.getNumeroRecibo().intValue()){ 
							if(FechaUtil.anterior(fechaInicialDetalle, fechaInicioRecibo ) ){
								beanDetalle.setFechaInicio( fechaInicioRecibo);
								beanDetalle.setFechaFin(fechaFinRecibo);
//								System.out.println("Recibo det con cambios:" + beanDetalle.getId().getNumeroRecibo() + "\t accesorio:"+ beanDetalle.getId().getIdAccesorio() 
//										+"\t FIni:"+ beanDetalle.getFechaInicio()+ "\t Ffin:" + beanDetalle.getFechaFin() );	
							}
							
						}
						
					}	
			//System.out.println("Termino detalle");
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al guardar pagos extraordinarios");
		}
	}

	 public SqlDatosOperacion  consultarCapitalCobrado(Long idOPer,Long recibo) throws FinanMadridException {
		 SqlDatosOperacion datosOperacion = new SqlDatosOperacion(idOPer,0.0,0.0,0.0,0.0,0.0);
		 SqlDatosOperacion impagados= consultarImpagados( idOPer,  recibo);
		 try{	
				List<FmatfTCobroAmortizaDetalle> recibosDetalleList
						 = (List<FmatfTCobroAmortizaDetalle>)findByProperty("id.idOper", 
								 idOPer, FmatfTCobroAmortizaDetalle.class, Order.asc("id.numeroRecibo"));
				
				
				for (FmatfTCobroAmortizaDetalle beanDetalle : recibosDetalleList) {
					switch (beanDetalle.getId().getIdAccesorio().intValue()){
					case 1:
							datosOperacion.setPrincipal(datosOperacion.getPrincipal()+beanDetalle.getCapital());
							break;
							
					case 2:
						datosOperacion.setSeguroAuto(datosOperacion.getSeguroAuto()+beanDetalle.getCapital());
						break;
							
					case 3:
						datosOperacion.setSeguroVida(datosOperacion.getSeguroVida()+beanDetalle.getCapital());
						break;
							
					case 4:
						datosOperacion.setComisionApertura(datosOperacion.getComisionApertura()+beanDetalle.getCapital());
						break;
							
					case 5:
							datosOperacion.setIvaComisionApertura(datosOperacion.getIvaComisionApertura()+beanDetalle.getCapital());
							break;
					}
//							System.out.println("Datos: capital-" +  beanDetalle.getCapital() +" interes-"+ beanDetalle.getInteres() +" IVA-"+
//									beanDetalle.getIva() +" ACC-"+ beanDetalle.getId().getIdAccesorio() +" RECIBO-"+ beanDetalle.getId().getNumeroRecibo());
				}
				datosOperacion.setPrincipal(datosOperacion.getPrincipal()+impagados.getPrincipal());//86354.13084
				datosOperacion.setSeguroAuto(datosOperacion.getSeguroAuto()+impagados.getSeguroAuto());//8489.616306
				datosOperacion.setSeguroVida(datosOperacion.getSeguroVida()+impagados.getSeguroVida());//657.097704
				datosOperacion.setComisionApertura(datosOperacion.getComisionApertura()+impagados.getComisionApertura());//2849.8581369999997
				datosOperacion.setIvaComisionApertura(datosOperacion.getIvaComisionApertura()+impagados.getIvaComisionApertura());//455.977304
				
				
			} catch (Exception e) {
				e.printStackTrace();
				throw new FinanMadridException("error.general","Al guardar pagos extraordinarios");
			}
		 return  datosOperacion ;
		}
	 public SqlDatosOperacion  consultarImpagados(Long idOper, Long recibo)throws FinanMadridException {
		 SqlDatosOperacion detalle = new SqlDatosOperacion(idOper,0.0,0.0,0.0,0.0,0.0);

		List<VwRecibosPendientes> list=(List<VwRecibosPendientes>) findByProperties(VwRecibosPendientes.class, "id.operaciones.idOper=?", idOper);
		for(VwRecibosPendientes vwRecibosPendientes:list) {
			List<SqlReciboDetalle> listaRecibos= (List<SqlReciboDetalle>)consultasAmortizacionesManejador.consultarImpagadosDetalle(idOper, vwRecibosPendientes.getId().getNumeroRecibo());
			for (SqlReciboDetalle  beanDetalle : listaRecibos) {
				 if((beanDetalle.getCapital()+beanDetalle.getInteres()+beanDetalle.getIva())/100 <0.01)
					 continue;
				 switch (beanDetalle.getIdAccesorio().intValue()){
						case 1:
							detalle.setPrincipal(detalle.getPrincipal()+beanDetalle.getCapital());
								break;
								
						case 2:
							detalle.setSeguroAuto(detalle.getSeguroAuto()+beanDetalle.getCapital());
							break;
								
						case 3:
							detalle.setSeguroVida(detalle.getSeguroVida()+beanDetalle.getCapital());
							break;
								
						case 4:
							detalle.setComisionApertura(detalle.getComisionApertura()+beanDetalle.getCapital());
							break;
								
						case 5:
							detalle.setIvaComisionApertura(detalle.getIvaComisionApertura()+beanDetalle.getCapital());
								break;
						}
					}
			}
		 return detalle;
	 }
	 public SqlReciboIncremento consultaIncrementosSeguros(Long idOper, Long numeroRecibo) throws FinanMadridException {
		 SqlReciboIncremento reciboIncrementoTotal = new SqlReciboIncremento(new SqlIncrementoId(idOper,0L),0.0,0.0);
		 Double montoAuto=0.0;
		 Double montoVida=0.0;
		 SqlDatosTablaAmortizacion datosAmortizacion= consultasAmortizacionesDetalleManejador.consultarPlazoActual(idOper);
		 for (int i=1;i<datosAmortizacion.getPlazoActual().intValue();i++){
			 SqlReciboIncremento reciboIncremento = consultasAmortizacionesDetalleManejador.consultarIncremento(idOper, new Long(i));
			 if(reciboIncremento!=null){
				 System.out.println("monto Auto: "+reciboIncremento.getMontoAuto());
				 System.out.println("monto vida: "+reciboIncremento.getMontoVida());
				 montoAuto= montoAuto +reciboIncremento.getMontoAuto();
				 montoVida = montoVida+reciboIncremento.getMontoVida();
			 }
			 
			 
		 }
		 reciboIncrementoTotal.setMontoAuto(montoAuto);
		 reciboIncrementoTotal.setMontoVida(montoVida);
		return reciboIncrementoTotal;
		 
	 }

	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	public void setConsultasAmortizacionesDetalleManejador(ConsultasAmortizacionesDetalleService consultasAmortizacionesDetalleManejador) {
		this.consultasAmortizacionesDetalleManejador = consultasAmortizacionesDetalleManejador;
	}
	public void setConsultasAmortizacionesManejador(ConsultasAmortizacionesService consultasAmortizacionesManejador) {
		this.consultasAmortizacionesManejador = consultasAmortizacionesManejador;
	}

	public void setDatosUnidadManejador(DatosUnidadService datosUnidadManejador) {
		this.datosUnidadManejador = datosUnidadManejador;
	}
	public void setLectorExcel(LectorExcel<BeneficiadosCOVID19> lectorExcel) {
		this.lectorExcel = lectorExcel;
	}
	public void setArchivosManejador(ArchivosService archivosManejador) {
		this.archivosManejador = archivosManejador;
	}
	public void setAccesoriosFinanManejador(AccesoriosFinanService accesoriosFinanManejador) {
		this.accesoriosFinanManejador = accesoriosFinanManejador;
	}
	public void setAmortizacionProporcionesManejador(AmortizacionProporcionesService amortizacionProporcionesManejador) {
		this.amortizacionProporcionesManejador = amortizacionProporcionesManejador;
	}
}
