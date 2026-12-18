package finanmadrid.dominio.amortizador.detalle;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes;
import finanmadrid.constantes.AperturaConstantes.AccesoriosFinanciados;
import finanmadrid.constantes.AperturaConstantes.TipoPolizaCotizador;
import finanmadrid.constantes.CobrosConstantes.AccesoriosAmortizacion;
import finanmadrid.constantes.CobrosConstantes.TipoAmortizacionDetalle;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.amortizador.AmortizacionManejador;
import finanmadrid.dominio.amortizador.detalle.metodologias.AmortizacionProporcionesService;
import finanmadrid.dominio.operaciones.AccesoriosFinanService;
import finanmadrid.dominio.seguros.ConstantesSeguros;
import finanmadrid.dominio.seguros.ConstantesSeguros.ProcesosMensualidadNivelada;
import finanmadrid.dominio.seguros.ConstantesSeguros.TipoRenovacion;
import finanmadrid.dominio.seguros.ConstantesSeguros.TipoSeguro;
import finanmadrid.dominio.seguros.SegurosService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.amortizaciones.SaldosTablaReversoMemoriaNiveladosSqlFilter;
import finanmadrid.persistencia.pojo.Amortizaciones;
import finanmadrid.persistencia.pojo.AmortizacionesId;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatStatusRecibo;
import finanmadrid.persistencia.pojo.CatTiposAmortizacion;
import finanmadrid.persistencia.pojo.Cotizaciones;
import finanmadrid.persistencia.pojo.DetCobros;
import finanmadrid.persistencia.pojo.FmatFtAmortizaMensualidadNivelada;
import finanmadrid.persistencia.pojo.FmatFtBitMensualidadNivelada;
import finanmadrid.persistencia.pojo.FmatFtCatProcesoMensNivelada;
import finanmadrid.persistencia.pojo.FmatFtNiveladaRangosCoberturas;
import finanmadrid.persistencia.pojo.FmatFtRelReestructurados;
import finanmadrid.persistencia.pojo.FmatfTAmortizacionesDetalle;
import finanmadrid.persistencia.pojo.FmatfTCatAccesorioAmortiza;
import finanmadrid.persistencia.pojo.FmatfTContingenciaDetalle;
import finanmadrid.persistencia.pojo.FmatfTRelCarenciaTarifa;
import finanmadrid.persistencia.pojo.FmatftMensualidadNivelada;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.ResidenciaMovtosCotizacion;
import finanmadrid.persistencia.pojo.SqlAccesorios;
import finanmadrid.persistencia.pojo.SqlDatosOperacion;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;
import finanmadrid.persistencia.pojo.amortizacion.FmatfTComisionCarenciaMensual;
import finanmadrid.persistencia.pojo.amortizacion.FmatfTComisionCarenciaMensualId;
import finanmadrid.persistencia.pojo.amortizacion.SqlSaldosVidaAutoCapital;
import finanmadrid.persistencia.pojo.seguros.FmatfTRelAmortizaSeguro;
import finanmadrid.persistencia.pojo.tarifas.CatTarifas;
import hildebrando.framework.util.FechaUtil;
/**
 * 
 * @author AMARROQUIN
 *
 */
public class AmortizacionDetalleManejador extends AmortizacionManejador implements AmortizacionDetalleService {
	private static Log log = LogFactory.getLog(AmortizacionDetalleManejador.class);
	
	private AmortizacionProporcionesService amortizacionProporcionesManejador;
	private AccesoriosFinanService accesoriosFinanManejador;
	private SegurosService segurosManejador;
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.amortizador.detalle.AmortizacionDetalleService#guardarTablasAmortizacion(java.lang.Long, java.lang.Long, java.util.Date, java.lang.Double, java.lang.Double, java.lang.Long)
	 */
	@Override
	public void guardarTablasAmortizacion(Long idOper, Long reciboInicial, Date fechaInicio, Long plazo, Double tasaInteresAnual, Double tasaIva, boolean valorInicial) throws FinanMadridException, ValidationException {
		log.debug("Generando tabla de amortización...");
		try {
			
			Long idProsOper = (Long) findUniqueByProperty(UniqueOperation.max("prospectoOperaciones.idProsOper"), "idOper", idOper, Operaciones.class);
			SqlAccesorios accesorios = accesoriosFinanManejador.consultarAccesoriosFinanciados(idProsOper);
			
			FmatFtRelReestructurados fmatFtRelReestructurados = (FmatFtRelReestructurados) findUniqueByProperties(FmatFtRelReestructurados.class, "prospectoOperaciones.idProsOper = ? ",idProsOper);

			Double principal =0.0; 
			Double seguroVida =0.0;
			Double seguroAuto =0.0;
			Double comisionApertura =0.0;
			Double ivaComisionApertura =0.0;
			
			if(fmatFtRelReestructurados!=null){  
				principal = fmatFtRelReestructurados.getImportePrincipal();
				seguroVida = fmatFtRelReestructurados.getImporteSeguroVida();
				seguroAuto = fmatFtRelReestructurados.getImporteSeguroAuto();
				comisionApertura = fmatFtRelReestructurados.getImporteComiApertura();
				ivaComisionApertura = fmatFtRelReestructurados.getImporteIvaApertura();
			}else{  
				principal = accesorios.getAuto() + accesorios.getGarantiaExtendida() + accesorios.getLocalizador() + accesorios.getAccesorios()+
				accesorios.getAsistenciaIntegral() +accesorios.getGarantiaEstetica()+accesorios.getPlusKey()+accesorios.getCeroDeducible()+
				accesorios.getLlantaRin() +accesorios.getAsistenciaFuneraria()+ accesorios.getCarCover();
				seguroVida = accesorios.getSeguroVida();
				seguroAuto = accesorios.getSeguroAuto() + accesorios.getSeguroEspecial();
				comisionApertura = accesorios.getComisionApertura();
				ivaComisionApertura = accesorios.getIvaComisionApertura();
			} 
			
						
			SqlDatosOperacion datosOperacion = new SqlDatosOperacion(idOper, plazo, null, tasaIva, tasaInteresAnual, principal, seguroAuto, seguroVida, comisionApertura, ivaComisionApertura);
			guardarTablasAmortizacion(datosOperacion, reciboInicial, fechaInicio, plazo,valorInicial);
			System.out.print("fin de metodo..");
		} catch (ValidationException e) {
			throw e;
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al guardar tabla de amortización");
		}
	}
	//REDUCCION_PLAZO
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.amortizador.detalle.AmortizacionDetalleService#guardarTablasAmortizacion(finanmadrid.persistencia.pojo.SqlDatosOperacion, java.lang.Long, java.util.Date, java.lang.Double)
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void guardarTablasAmortizacion(SqlDatosOperacion datosOperacion, Long reciboInicial, Date fechaInicio, Double mensualidad) throws FinanMadridException, ValidationException {
		log.debug("Generando tabla de amortización...");
		try {
			
			Double insoluto = 0.0;
			
			Operaciones operaciones =  (Operaciones) findUniqueByProperties(Operaciones.class, "idOper = ? ", datosOperacion.getIdOper());
			ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ",operaciones.getProspectoOperaciones().getIdProsOper());
			if(TipoPolizaCotizador.ANUAL_NIVELADO.getId().equals(prospectoOperaciones.getFmatfTCatTipoPoliza().getIdTipoPoliza())){
				
				Double mensualidadSeguroVidaResiduo = 0.0;
				Double mensualidadSeguroAutoResiduo = 0.0;

				Double mensualidadVidaCompleta = 0.0;
				Double mensualidadAutoCompleta = 0.0;
				
				Double montoRecibosSubsecuentes = 0.0;
				Double montoUnitarioVida = 0.0;
				Double montoUnitarioAuto = 0.0;
				Double montoReciboAutoIncompleto = 0.0;
				
				Map<Date,Double> extraordinariosDoceMesesVacio = new HashMap<Date, Double>();
								
				List<Amortizaciones> recibosListVidaIncompleta = new ArrayList<Amortizaciones>();
				List<Amortizaciones> recibosListVidaCompleta = new ArrayList<Amortizaciones>();
				
				List<Amortizaciones> recibosListAutoIncompleta = new ArrayList<Amortizaciones>();
				List<Amortizaciones> recibosListAutoCompleta = new ArrayList<Amortizaciones>();
				
				List<Amortizaciones> recibosListVidaResiduo = new ArrayList<Amortizaciones>();
				List<Amortizaciones> recibosListAutoResiduo = new ArrayList<Amortizaciones>();
				
				List<FmatFtAmortizaMensualidadNivelada> amortizaMensualidadNivelada = new ArrayList<FmatFtAmortizaMensualidadNivelada>();
				
				Double mensualidadNormal = 0.0;
				
				Date fechaEntradaLimiteInicioVidaCompletar = null;
				Date fechaEntradaLimiteFinalVidaCompletar = null;
				
				Date fechaEntradaLimiteInicioAutoCompletar = null;
				Date fechaEntradaLimiteFinalAutoCompletar = null;
				
				Double capitalVidaCobradoReciboCompletar = 0.0;
				Double capitalAutoCobradoReciboCompletar = 0.0;
			
				Double deudaVidaReciboIncompleta = 0.0;
				Double deudaAutoReciboIncompleta = 0.0;
				
				
				Long numeroRecibosPreviosVida12 = 0L;
				Long numeroRecibosPreviosAuto12 = 0L;
				Date fechaInicioReciboVidaCompletar = null;
				Date fechaInicioReciboAutoCompletar = null;
				
				Double montoUnitarioVidaParaTablaIncompleta = 0.0;
				Double montoUnitarioAutoParaTablaIncompleta = 0.0;
				
				CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", ConstantesSeguros.ANUALIDAD_RESIDUAL_NIVELADA);
								
				//buscar ultima fecha_inicio pagada ordinaria vida y auto
				List<FmatfTAmortizacionesDetalle> ultimaFechaPagadaOrdinarioVidaList = (List<FmatfTAmortizacionesDetalle>) findByProperties(FmatfTAmortizacionesDetalle.class
						, "id.idOper = ? and id.idAccesorio in(3)  order by id.numeroRecibo desc ",datosOperacion.getIdOper());
				if(!ultimaFechaPagadaOrdinarioVidaList.isEmpty()) {
					for (FmatfTAmortizacionesDetalle element : ultimaFechaPagadaOrdinarioVidaList) {
						if(new Long(3L).equals(element.getId().getIdAccesorio())) {
							if((element.getInteres()==null?0.0:element.getInteres()) + (element.getIva()==null?0.0:element.getIva()) > 0 ) {
								fechaInicioReciboVidaCompletar = element.getFechaInicio();
								break; 
							}
						}
					}
				}
				List<FmatfTAmortizacionesDetalle> ultimaFechaPagadaOrdinarioAutoList = (List<FmatfTAmortizacionesDetalle>) findByProperties(FmatfTAmortizacionesDetalle.class
						, "id.idOper = ? and id.idAccesorio in(2)  order by id.numeroRecibo desc ",datosOperacion.getIdOper());
				if(!ultimaFechaPagadaOrdinarioAutoList.isEmpty()) {
					for (FmatfTAmortizacionesDetalle element : ultimaFechaPagadaOrdinarioAutoList) {
						if(new Long(2L).equals(element.getId().getIdAccesorio())) {
							if((element.getInteres()==null?0.0:element.getInteres()) + (element.getIva()==null?0.0:element.getIva()) > 0) {
								fechaInicioReciboAutoCompletar = element.getFechaInicio();
								break;
							}
						}
					}
				}
				
				
				//fechas de entrada que coincide con el historico de incrementos activos x rangos
				List<FmatFtNiveladaRangosCoberturas> fmatFtNiveladaRangosCoberturasList = (List<FmatFtNiveladaRangosCoberturas>) findByProperties(FmatFtNiveladaRangosCoberturas.class, "operaciones.idOper = ? order by reciboInicial asc ",datosOperacion.getIdOper());
				if(!fmatFtNiveladaRangosCoberturasList.isEmpty()) {
					for (FmatFtNiveladaRangosCoberturas element : fmatFtNiveladaRangosCoberturasList) {
						//fechaInicioReciboVidaCompletar es mayor a getFechaInicialRangoArranque y fechaInicioReciboVidaCompletar es menor a getFechaInicialRangoTermino
						if(fechaInicioReciboVidaCompletar != null) {
							if((fechaInicioReciboVidaCompletar.after(element.getFechaInicialRangoArranque()) && fechaInicioReciboVidaCompletar.before(element.getFechaInicialRangoTermino())) || (fechaInicioReciboVidaCompletar.equals(element.getFechaInicialRangoArranque())) || (fechaInicioReciboVidaCompletar.equals(element.getFechaInicialRangoTermino()))) {
								if("S".equals(element.getSeguroVidaActivo())) {
									fechaEntradaLimiteInicioVidaCompletar = element.getFechaInicialRangoArranque();
									fechaEntradaLimiteFinalVidaCompletar = element.getFechaInicialRangoTermino();
									montoUnitarioVidaParaTablaIncompleta =element.getMontoVida();
									//idRangoNiveladoVida = element.getIdNiveladaRangos();
								}	
							}
						}
						if(fechaInicioReciboAutoCompletar != null) {
							if((fechaInicioReciboAutoCompletar.after(element.getFechaInicialRangoArranque()) && fechaInicioReciboAutoCompletar.before(element.getFechaInicialRangoTermino())) || (fechaInicioReciboAutoCompletar.equals(element.getFechaInicialRangoArranque())) || (fechaInicioReciboAutoCompletar.equals(element.getFechaInicialRangoTermino()))) {
								if("S".equals(element.getSeguroAutoActivo())) {
									fechaEntradaLimiteInicioAutoCompletar = element.getFechaInicialRangoArranque();
									fechaEntradaLimiteFinalAutoCompletar = element.getFechaInicialRangoTermino();
									montoUnitarioAutoParaTablaIncompleta =element.getMontoAuto();
									//idRangoNiveladoA = element.getIdNiveladaRangos();
								}							
							}
						}
					}
				}
				
				//mediante fechas de historico de incrementos activos determina cual es la deuda de la ultima tabla incompleta
				if(fechaEntradaLimiteInicioVidaCompletar!= null && fechaEntradaLimiteFinalVidaCompletar != null ) {
					List<FmatfTAmortizacionesDetalle> deudaIncompletaList = (List<FmatfTAmortizacionesDetalle>) findByProperties(FmatfTAmortizacionesDetalle.class, "id.idOper = ? and id.idAccesorio in(3) and fechaInicio between ? and ? order by id.numeroRecibo asc ",datosOperacion.getIdOper(),fechaEntradaLimiteInicioVidaCompletar,fechaEntradaLimiteFinalVidaCompletar);
					if(!deudaIncompletaList.isEmpty()) {
						for (FmatfTAmortizacionesDetalle element : deudaIncompletaList) {
							if(new Long(3L).equals(element.getId().getIdAccesorio())) {
								capitalVidaCobradoReciboCompletar = capitalVidaCobradoReciboCompletar + element.getCapital();	
								numeroRecibosPreviosVida12++;
								if(element.getInteres().equals(0.0) && element.getIva().equals(0.0)) {
									numeroRecibosPreviosVida12--;	
								}
							}
						}
					}
			    }
				if(fechaEntradaLimiteInicioAutoCompletar!= null && fechaEntradaLimiteFinalAutoCompletar != null ) {
					List<FmatfTAmortizacionesDetalle> deudaIncompletaList = (List<FmatfTAmortizacionesDetalle>) findByProperties(FmatfTAmortizacionesDetalle.class, "id.idOper = ? and id.idAccesorio in(2) and fechaInicio between ? and ? order by id.numeroRecibo asc ",datosOperacion.getIdOper(),fechaEntradaLimiteInicioAutoCompletar,fechaEntradaLimiteFinalAutoCompletar);
					if(!deudaIncompletaList.isEmpty()) {
						for (FmatfTAmortizacionesDetalle element : deudaIncompletaList) {
							if(new Long(2L).equals(element.getId().getIdAccesorio())) {
								capitalAutoCobradoReciboCompletar = capitalAutoCobradoReciboCompletar + element.getCapital();	
								numeroRecibosPreviosAuto12++;
								if(element.getInteres().equals(0.0) && element.getIva().equals(0.0)) {
									numeroRecibosPreviosAuto12--;	
								}
							}
						}
					}
			    }
			

				FmatftMensualidadNivelada fmatftMensualidadNivelada = (FmatftMensualidadNivelada) findUniqueByProperties(FmatftMensualidadNivelada.class, "prospectoOperaciones.idProsOper = ? ",operaciones.getProspectoOperaciones().getIdProsOper());
					if(fmatftMensualidadNivelada != null) {
						if(fmatftMensualidadNivelada.getMontoSubsecuentes() != null) {
							montoRecibosSubsecuentes = (fmatftMensualidadNivelada.getMontoSubsecuentes()==null?0.0:fmatftMensualidadNivelada.getMontoSubsecuentes());
							montoUnitarioVida =  (fmatftMensualidadNivelada.getMontoUnitarioVida()==null?0.0:fmatftMensualidadNivelada.getMontoUnitarioVida());
							montoUnitarioAuto =  (fmatftMensualidadNivelada.getMontoUnitarioAuto()==null?0.0:fmatftMensualidadNivelada.getMontoUnitarioAuto());
						}
				}
					
				Date   fechaInicioPrimerRecibo =null;
				List<FmatFtBitMensualidadNivelada> obtenerMensualidadesList = (List<FmatFtBitMensualidadNivelada>) findByProperties(FmatFtBitMensualidadNivelada.class, "prospectoOperaciones.idProsOper = ? order by idBitMensualidadNivelada desc ",prospectoOperaciones.getIdProsOper());
				if(!obtenerMensualidadesList.isEmpty()) {
					for (FmatFtBitMensualidadNivelada element : obtenerMensualidadesList) {
							mensualidadNormal = element.getMensualidadNormalActual();
							fechaInicioPrimerRecibo = element.getFechaInicioPrimerAnio();
							break;	
					}
				}
						
	
				if(fechaInicio.after(fechaInicioPrimerRecibo)) {
					montoReciboAutoIncompleto = montoUnitarioAutoParaTablaIncompleta;
				}else if(fechaInicio.equals(fechaInicioPrimerRecibo)) {
					montoReciboAutoIncompleto = montoUnitarioAuto;
				}else if(fechaInicio.before(fechaInicioPrimerRecibo)) {
					montoReciboAutoIncompleto = montoUnitarioAuto;
				}
				
				deudaVidaReciboIncompleta = 	montoUnitarioVidaParaTablaIncompleta - capitalVidaCobradoReciboCompletar;
				deudaVidaReciboIncompleta = Parser.round2(deudaVidaReciboIncompleta);
				
				deudaAutoReciboIncompleta = 	montoReciboAutoIncompleto - capitalAutoCobradoReciboCompletar;
				deudaAutoReciboIncompleta = Parser.round2(deudaAutoReciboIncompleta);
				insoluto = datosOperacion.getPrincipal() + datosOperacion.getComisionApertura() + datosOperacion.getIvaComisionApertura();
				
				if (Parser.redondear(insoluto) > 0) {
						
						Map<Date,Double> extraordinarios = consultasAmortizacionesManejador.obtenerPagosExtraordinadios(datosOperacion.getIdOper(), fechaInicio);									
						List<Amortizaciones> recibosList = super.generarTablaAmortizacion(datosOperacion.getIdOper(), reciboInicial, fechaInicio, mensualidadNormal, datosOperacion.getTasaInteres(), datosOperacion.getTasaIva(), insoluto, extraordinarios);
						
						
						Long tamanioTablaPrincipal = 0L;
						tamanioTablaPrincipal = Long.valueOf(recibosList.size());
						Long plazo = tamanioTablaPrincipal;
						
						Double mensualidadVidaIncompleta = 0.0;
						Long   tamanioTablaVidaIncompleta = ConstantesSeguros.TAMANIO_TABLA_ANUAL_NIVELADO - numeroRecibosPreviosVida12;
						Double mensualidadAutoIncompleta = 0.0;
						Long   tamanioTablaAutoIncompleta = ConstantesSeguros.TAMANIO_TABLA_ANUAL_NIVELADO - numeroRecibosPreviosAuto12;
						
						Long restaVida = 0L;
						Long restaAuto = 0L;
						Long divisionVida = 0L;
						Long divisionAuto = 0L;
						Long sumaVida = 0L;
						Long sumaAuto = 0L;
						Long multiVida = 0L;
						Long multiAuto = 0L;
						
						Long numerotablasCompletasVida = 0L;
						Long numerotablasCompletasAuto = 0L;
						Long numeroRecibosResidualVida = 0L;
						Long numeroRecibosResidualAuto = 0L;
						
						
						restaVida =  tamanioTablaPrincipal - tamanioTablaVidaIncompleta;
						if(restaVida < 12) {
							
							numerotablasCompletasVida = 0L;
							numeroRecibosResidualVida = restaVida;
						}else {
							
							divisionVida = restaVida / 12L;
							multiVida = divisionVida *12L;
							
							sumaVida = tamanioTablaVidaIncompleta + multiVida;
							numerotablasCompletasVida = multiVida;
							numerotablasCompletasVida =  numerotablasCompletasVida / 12L;
							numeroRecibosResidualVida = tamanioTablaPrincipal - sumaVida;
						}
						
						
						restaAuto =  tamanioTablaPrincipal - tamanioTablaAutoIncompleta;
						if(restaAuto < 12) {
							
							numerotablasCompletasAuto = 0L;
							numeroRecibosResidualAuto = restaAuto;
						}else {
							
							divisionAuto = restaAuto / 12L;
							multiAuto = divisionAuto *12L;
							
							sumaAuto = tamanioTablaAutoIncompleta + multiAuto;
							numerotablasCompletasAuto = multiAuto;
							numerotablasCompletasAuto = numerotablasCompletasAuto / 12L;
							numeroRecibosResidualAuto = tamanioTablaPrincipal - sumaAuto;
						}
						
						if(tamanioTablaPrincipal < tamanioTablaVidaIncompleta) {
							tamanioTablaVidaIncompleta = tamanioTablaPrincipal;
						}
						
						if(tamanioTablaPrincipal < tamanioTablaAutoIncompleta) {
							tamanioTablaAutoIncompleta = tamanioTablaPrincipal;
						}
						
						//mensualidad y tabla incompleta
						if(deudaVidaReciboIncompleta > 0.0){
							if(tamanioTablaVidaIncompleta > 0){
								mensualidadVidaIncompleta = mensualidadManejador.calcularMensualidad(deudaVidaReciboIncompleta, tamanioTablaVidaIncompleta, datosOperacion.getTasaInteres(),datosOperacion.getTasaIva(),0.0,SiafaConstantes.CERO_LONG,0.0);	
							}	
						}
						if(deudaVidaReciboIncompleta > 0.0) {
							if(tamanioTablaVidaIncompleta > 0){
								recibosListVidaIncompleta = super.generarTablaAmortizacionDoceMeses(datosOperacion.getIdOper(), reciboInicial, fechaInicio, mensualidadVidaIncompleta, datosOperacion.getTasaInteres(), datosOperacion.getTasaIva()
										, deudaVidaReciboIncompleta, extraordinariosDoceMesesVacio);
							}	
						}
						if(deudaAutoReciboIncompleta > 0.0){
							if(tamanioTablaAutoIncompleta > 0){
								mensualidadAutoIncompleta = mensualidadManejador.calcularMensualidad(deudaAutoReciboIncompleta, tamanioTablaAutoIncompleta, datosOperacion.getTasaInteres(),datosOperacion.getTasaIva(),0.0,SiafaConstantes.CERO_LONG,0.0);	
							}	
						}
						if(deudaAutoReciboIncompleta > 0.0) {
							if(tamanioTablaAutoIncompleta > 0){
								recibosListAutoIncompleta = super.generarTablaAmortizacionDoceMeses(datosOperacion.getIdOper(), reciboInicial, fechaInicio, mensualidadAutoIncompleta, datosOperacion.getTasaInteres(), datosOperacion.getTasaIva()
										, deudaAutoReciboIncompleta, extraordinariosDoceMesesVacio);
							}
						}
						
						//mensualidad y tablas completas
						if(montoUnitarioVida > 0.0){
							mensualidadVidaCompleta = mensualidadManejador.calcularMensualidad(montoUnitarioVida, ConstantesSeguros.TAMANIO_TABLA_ANUAL_NIVELADO, datosOperacion.getTasaInteres(),datosOperacion.getTasaIva(),0.0,SiafaConstantes.CERO_LONG,0.0);	
						}
						if(numerotablasCompletasVida > SiafaConstantes.CERO_LONG ) {
							if(montoUnitarioVida > 0.0) {
								recibosListVidaCompleta = super.generarTablaAmortizacionDoceMeses(datosOperacion.getIdOper(), reciboInicial, fechaInicio, mensualidadVidaCompleta, datosOperacion.getTasaInteres(), datosOperacion.getTasaIva()
										, montoUnitarioVida, extraordinariosDoceMesesVacio);
							}							
						}
						if(montoRecibosSubsecuentes > 0.0){
							mensualidadAutoCompleta = mensualidadManejador.calcularMensualidad(montoRecibosSubsecuentes, ConstantesSeguros.TAMANIO_TABLA_ANUAL_NIVELADO, datosOperacion.getTasaInteres(),datosOperacion.getTasaIva(),0.0,SiafaConstantes.CERO_LONG,0.0);	
						}
						if(numerotablasCompletasAuto > SiafaConstantes.CERO_LONG ) {
							if(montoRecibosSubsecuentes > 0.0) {
								recibosListAutoCompleta = super.generarTablaAmortizacionDoceMeses(datosOperacion.getIdOper(), reciboInicial, fechaInicio, mensualidadAutoCompleta, datosOperacion.getTasaInteres(), datosOperacion.getTasaIva()
										, montoRecibosSubsecuentes, extraordinariosDoceMesesVacio);
							}							
						}

						//mensualidad residual
						if(numeroRecibosResidualAuto >= 1 || numeroRecibosResidualVida >= 1 ) {
							
							if(numeroRecibosResidualVida >= Parser.mkLong(catParametros.getValor())) {
								if(montoUnitarioVida > 0.0){
									if(numeroRecibosResidualVida > 0){
										mensualidadSeguroVidaResiduo = mensualidadManejador.calcularMensualidad(montoUnitarioVida, numeroRecibosResidualVida, datosOperacion.getTasaInteres()
												, datosOperacion.getTasaIva(), 0.0,SiafaConstantes.CERO_LONG,0.0);	
									}	
								}
							}else {
								if(montoUnitarioVida > 0.0){
									if(numeroRecibosResidualVida > 0){
										mensualidadSeguroVidaResiduo = mensualidadManejador.calcularMensualidad(0.0, numeroRecibosResidualVida, datosOperacion.getTasaInteres()
												, datosOperacion.getTasaIva(), 0.0,SiafaConstantes.CERO_LONG,0.0);	
										mensualidadSeguroVidaResiduo = (mensualidadSeguroVidaResiduo==1?0.0:mensualidadSeguroVidaResiduo);	
									}	
								}
							}
							
							if(numeroRecibosResidualAuto >= Parser.mkLong(catParametros.getValor())) {
								
							if(montoUnitarioAuto > 0.0){
									if(numeroRecibosResidualAuto > 0){
												mensualidadSeguroAutoResiduo = mensualidadManejador.calcularMensualidad(montoUnitarioAuto, numeroRecibosResidualAuto, datosOperacion.getTasaInteres()
														, datosOperacion.getTasaIva(), 0.0,SiafaConstantes.CERO_LONG,0.0);		
									}	
								}
							}else {
								if(montoUnitarioAuto > 0.0){
									if(numeroRecibosResidualAuto > 0){
										mensualidadSeguroAutoResiduo = mensualidadManejador.calcularMensualidad(0.0, numeroRecibosResidualAuto, datosOperacion.getTasaInteres()
												, datosOperacion.getTasaIva(), 0.0,SiafaConstantes.CERO_LONG,0.0);		
										mensualidadSeguroAutoResiduo = (mensualidadSeguroAutoResiduo==1?0.0:mensualidadSeguroAutoResiduo);
									}	
								}
							}
							
						}
						
						//tabla residual
						if(numeroRecibosResidualAuto >= 1 || numeroRecibosResidualVida >= 1 ) {
							
							if(numeroRecibosResidualVida >= Parser.mkLong(catParametros.getValor()) ) {
								if(mensualidadSeguroVidaResiduo > 0.0){
									recibosListVidaResiduo= super.generarTablaAmortizacionDoceMeses(datosOperacion.getIdOper(), reciboInicial, fechaInicio, mensualidadSeguroVidaResiduo, datosOperacion.getTasaInteres(), datosOperacion.getTasaIva()
											, montoUnitarioVida, extraordinariosDoceMesesVacio);
								}

							}else {
								if(mensualidadSeguroVidaResiduo > 0.0){
									recibosListVidaResiduo= super.generarTablaAmortizacionDoceMeses(datosOperacion.getIdOper(), reciboInicial, fechaInicio, mensualidadSeguroVidaResiduo, datosOperacion.getTasaInteres(), datosOperacion.getTasaIva()
											, 0.0, extraordinariosDoceMesesVacio);
								}

							}
							
							if(numeroRecibosResidualAuto >= Parser.mkLong(catParametros.getValor()) ) {
								if(mensualidadSeguroAutoResiduo > 0.0){
									recibosListAutoResiduo= super.generarTablaAmortizacionDoceMeses(datosOperacion.getIdOper(), reciboInicial, fechaInicio, mensualidadSeguroAutoResiduo, datosOperacion.getTasaInteres(), datosOperacion.getTasaIva()
											, montoUnitarioAuto, extraordinariosDoceMesesVacio);
								}
							}else {
								if(mensualidadSeguroAutoResiduo > 0.0){
									recibosListAutoResiduo= super.generarTablaAmortizacionDoceMeses(datosOperacion.getIdOper(), reciboInicial, fechaInicio, mensualidadSeguroAutoResiduo, datosOperacion.getTasaInteres(), datosOperacion.getTasaIva()
											, 0.0, extraordinariosDoceMesesVacio);
								}
							}
						}
						
						//tablas de vida
						List<Amortizaciones> tablaFinalVida = new ArrayList<Amortizaciones>();
						List<Amortizaciones> tablaIntermediaVida12 = new ArrayList<Amortizaciones>();
						tablaIntermediaVida12.addAll(recibosListVidaIncompleta);
						
						int controlRecibosVida = reciboInicial.intValue()-1;
						int controlRecibosVidaMemoria = 0;
						
							for (Amortizaciones element : tablaIntermediaVida12) {
								
								Amortizaciones pagoBean = new Amortizaciones();
								controlRecibosVida++;
								
								pagoBean.setId(new AmortizacionesId());
								pagoBean.getId().setNumeroRecibo(new Long(controlRecibosVida));
								pagoBean.getId().setOperaciones((element.getId().getOperaciones()));
								pagoBean.getId().setIdOPer(element.getIdOper());
								pagoBean.setInsoluto(element.getInsoluto());
								pagoBean.setAmortizacion(element.getAmortizacion());
								pagoBean.setInteres(element.getInteres());
								pagoBean.setIva(element.getIva());
								pagoBean.setExtra(element.getExtra());
								pagoBean.setFechaFin(null);
								pagoBean.setFechaInicio(null);
								pagoBean.setCatStatusRecibo(element.getCatStatusRecibo());
								pagoBean.setCatTiposAmortizacion(element.getCatTiposAmortizacion());
								pagoBean.setProvision(element.getProvision());
								pagoBean.setComisionApertura(element.getComisionApertura());
								pagoBean.setComisionCedida(element.getComisionCedida());
								tablaFinalVida.add(controlRecibosVidaMemoria,pagoBean);
								controlRecibosVidaMemoria++;
							}
							
							List<Amortizaciones> tablaIntermediaVidaCompleta = new ArrayList<Amortizaciones>();
							tablaIntermediaVidaCompleta.addAll(recibosListVidaCompleta);
				
								if(!tablaIntermediaVidaCompleta.isEmpty()){
									for (int i = 0; i < numerotablasCompletasVida; i++) {
										for (Amortizaciones element : tablaIntermediaVidaCompleta) {
											
											Amortizaciones pagoBean = new Amortizaciones();
											controlRecibosVida++;
											
											pagoBean.setId(new AmortizacionesId());
											pagoBean.getId().setNumeroRecibo(new Long(controlRecibosVida));
											pagoBean.getId().setOperaciones((element.getId().getOperaciones()));
											pagoBean.getId().setIdOPer(element.getIdOper());
											pagoBean.setInsoluto(element.getInsoluto());
											pagoBean.setAmortizacion(element.getAmortizacion());
											pagoBean.setInteres(element.getInteres());
											pagoBean.setIva(element.getIva());
											pagoBean.setExtra(element.getExtra());
											pagoBean.setFechaFin(null);
											pagoBean.setFechaInicio(null);
											pagoBean.setCatStatusRecibo(element.getCatStatusRecibo());
											pagoBean.setCatTiposAmortizacion(element.getCatTiposAmortizacion());
											pagoBean.setProvision(element.getProvision());
											pagoBean.setComisionApertura(element.getComisionApertura());
											pagoBean.setComisionCedida(element.getComisionCedida());
											tablaFinalVida.add(controlRecibosVidaMemoria,pagoBean);
											controlRecibosVidaMemoria++;
										}
									}
								}
							//}
						List<Amortizaciones> tablaIntermediaVidaResiduo = new ArrayList<Amortizaciones>();
						tablaIntermediaVidaResiduo.addAll(recibosListVidaResiduo);
		
						if(!tablaIntermediaVidaResiduo.isEmpty()){
							for (Amortizaciones element : tablaIntermediaVidaResiduo) {
								
								Amortizaciones pagoBean = new Amortizaciones();
								controlRecibosVida++;
								
								pagoBean.setId(new AmortizacionesId());
								pagoBean.getId().setNumeroRecibo(new Long(controlRecibosVida));
								pagoBean.getId().setOperaciones((element.getId().getOperaciones()));
								pagoBean.getId().setIdOPer(element.getIdOper());
								pagoBean.setInsoluto(element.getInsoluto());
								pagoBean.setAmortizacion(element.getAmortizacion());
								pagoBean.setInteres(element.getInteres());
								pagoBean.setIva(element.getIva());
								pagoBean.setExtra(element.getExtra());
								pagoBean.setFechaFin(null);
								pagoBean.setFechaInicio(null);
								pagoBean.setCatStatusRecibo(element.getCatStatusRecibo());
								pagoBean.setCatTiposAmortizacion(element.getCatTiposAmortizacion());
								pagoBean.setProvision(element.getProvision());
								pagoBean.setComisionApertura(element.getComisionApertura());
								pagoBean.setComisionCedida(element.getComisionCedida());
								tablaFinalVida.add(controlRecibosVidaMemoria,pagoBean);
								controlRecibosVidaMemoria++;
							}
						}
						
						
						
						Date fechaInicioVida = recibosList.get(0).getFechaInicio();
						Date fechaFinalVida = null;
						
						for (Amortizaciones element : tablaFinalVida) {
							
							fechaInicioVida = recorrrerFechasContingencia(operaciones.getIdOper(), fechaInicioVida);
							fechaFinalVida = mensualidadManejador.obtenerFechaFin(fechaInicioVida);
							
							element.setFechaInicio(fechaInicioVida);
							element.setFechaFin(fechaFinalVida);
							
							fechaInicioVida = FechaUtil.sumarDias(fechaFinalVida, 1);
							fechaInicioVida = recorrrerFechasContingencia(operaciones.getIdOper(), fechaInicioVida);
							fechaFinalVida = FechaUtil.ultimoDiaMes(fechaInicioVida);
						}
						
						
						List<FmatFtNiveladaRangosCoberturas> fmatFtNiveladaRangosCoberturasInactivosVidaList = (List<FmatFtNiveladaRangosCoberturas>) findByProperties(FmatFtNiveladaRangosCoberturas.class, "operaciones.idOper = ? and seguroVidaActivo = 'N' order by reciboInicial asc ",datosOperacion.getIdOper());
						if(!fmatFtNiveladaRangosCoberturasInactivosVidaList.isEmpty()) {
							for (FmatFtNiveladaRangosCoberturas element : fmatFtNiveladaRangosCoberturasInactivosVidaList) {
								
								for (Amortizaciones elementVida : tablaFinalVida) {
									if((elementVida.getFechaInicio().after(element.getFechaInicialRangoArranque()) && elementVida.getFechaInicio().before(element.getFechaInicialRangoTermino())) || (elementVida.getFechaInicio().equals(element.getFechaInicialRangoArranque())) || (elementVida.getFechaInicio().equals(element.getFechaInicialRangoTermino()))) {
										
										elementVida.setInsoluto(0.0);
										elementVida.setAmortizacion(0.0);
										elementVida.setInteres(0.0);
										elementVida.setIva(0.0);
										elementVida.setExtra(0.0);
										
									}
								}
							}
						}
						
						
						//tablas de auto
						List<Amortizaciones> tablaFinalAuto = new ArrayList<Amortizaciones>();
						List<Amortizaciones> tablaIntermediaAuto12 = new ArrayList<Amortizaciones>();
						tablaIntermediaAuto12.addAll(recibosListAutoIncompleta);
						
						int controlRecibosAuto = reciboInicial.intValue()-1;
						int controlRecibosAutoMemoria = 0;
						
							for (Amortizaciones element : tablaIntermediaAuto12) {
								
								Amortizaciones pagoBean = new Amortizaciones();
								controlRecibosAuto++;
								
								pagoBean.setId(new AmortizacionesId());
								pagoBean.getId().setNumeroRecibo(new Long(controlRecibosAuto));
								pagoBean.getId().setOperaciones((element.getId().getOperaciones()));
								pagoBean.getId().setIdOPer(element.getIdOper());
								pagoBean.setInsoluto(element.getInsoluto());
								pagoBean.setAmortizacion(element.getAmortizacion());
								pagoBean.setInteres(element.getInteres());
								pagoBean.setIva(element.getIva());
								pagoBean.setExtra(element.getExtra());
								pagoBean.setFechaFin(null);
								pagoBean.setFechaInicio(null);
								pagoBean.setCatStatusRecibo(element.getCatStatusRecibo());
								pagoBean.setCatTiposAmortizacion(element.getCatTiposAmortizacion());
								pagoBean.setProvision(element.getProvision());
								pagoBean.setComisionApertura(element.getComisionApertura());
								pagoBean.setComisionCedida(element.getComisionCedida());
								tablaFinalAuto.add(controlRecibosAutoMemoria,pagoBean);
								controlRecibosAutoMemoria++;
							}
							
							List<Amortizaciones> tablaIntermediaAutoCompleta = new ArrayList<Amortizaciones>();
							tablaIntermediaAutoCompleta.addAll(recibosListAutoCompleta);
			
							if(!tablaIntermediaAutoCompleta.isEmpty()){
								for (int i = 0; i < numerotablasCompletasAuto; i++) {
									for (Amortizaciones element : tablaIntermediaAutoCompleta) {
										
										Amortizaciones pagoBean = new Amortizaciones();
										controlRecibosAuto++;
										
										pagoBean.setId(new AmortizacionesId());
										pagoBean.getId().setNumeroRecibo(new Long(controlRecibosAuto));
										pagoBean.getId().setOperaciones((element.getId().getOperaciones()));
										pagoBean.getId().setIdOPer(element.getIdOper());
										pagoBean.setInsoluto(element.getInsoluto());
										pagoBean.setAmortizacion(element.getAmortizacion());
										pagoBean.setInteres(element.getInteres());
										pagoBean.setIva(element.getIva());
										pagoBean.setExtra(element.getExtra());
										pagoBean.setFechaFin(null);
										pagoBean.setFechaInicio(null);
										pagoBean.setCatStatusRecibo(element.getCatStatusRecibo());
										pagoBean.setCatTiposAmortizacion(element.getCatTiposAmortizacion());
										pagoBean.setProvision(element.getProvision());
										pagoBean.setComisionApertura(element.getComisionApertura());
										pagoBean.setComisionCedida(element.getComisionCedida());
										tablaFinalAuto.add(controlRecibosAutoMemoria,pagoBean);
										controlRecibosAutoMemoria++;
									}
								}
							}
							
							List<Amortizaciones> tablaIntermediaAutoResiduo = new ArrayList<Amortizaciones>();
							tablaIntermediaAutoResiduo.addAll(recibosListAutoResiduo);
			
							if(!tablaIntermediaAutoResiduo.isEmpty()){
								for (Amortizaciones element : tablaIntermediaAutoResiduo) {
									
									Amortizaciones pagoBean = new Amortizaciones();
									controlRecibosAuto++;
									
									pagoBean.setId(new AmortizacionesId());
									pagoBean.getId().setNumeroRecibo(new Long(controlRecibosAuto));
									pagoBean.getId().setOperaciones((element.getId().getOperaciones()));
									pagoBean.getId().setIdOPer(element.getIdOper());
									pagoBean.setInsoluto(element.getInsoluto());
									pagoBean.setAmortizacion(element.getAmortizacion());
									pagoBean.setInteres(element.getInteres());
									pagoBean.setIva(element.getIva());
									pagoBean.setExtra(element.getExtra());
									pagoBean.setFechaFin(null);
									pagoBean.setFechaInicio(null);
									pagoBean.setCatStatusRecibo(element.getCatStatusRecibo());
									pagoBean.setCatTiposAmortizacion(element.getCatTiposAmortizacion());
									pagoBean.setProvision(element.getProvision());
									pagoBean.setComisionApertura(element.getComisionApertura());
									pagoBean.setComisionCedida(element.getComisionCedida());
									tablaFinalAuto.add(controlRecibosAutoMemoria,pagoBean);
									controlRecibosAutoMemoria++;
								}
							}
							
							
							
							Date fechaInicioAuto = recibosList.get(0).getFechaInicio();
							Date fechaFinalAuto = null;
							
							for (Amortizaciones element : tablaFinalAuto) {
								fechaInicioAuto = recorrrerFechasContingencia(operaciones.getIdOper(), fechaInicioAuto);
								fechaFinalAuto = mensualidadManejador.obtenerFechaFin(fechaInicioAuto);
								
								element.setFechaInicio(fechaInicioAuto);
								element.setFechaFin(fechaFinalAuto);
								
								fechaInicioAuto = FechaUtil.sumarDias(fechaFinalAuto, 1);
								
								fechaInicioAuto = recorrrerFechasContingencia(operaciones.getIdOper(), fechaInicioAuto);
								fechaFinalAuto =  FechaUtil.ultimoDiaMes(fechaInicioAuto);
							}
							
							
							List<FmatFtNiveladaRangosCoberturas> fmatFtNiveladaRangosCoberturasInactivosAutoList = (List<FmatFtNiveladaRangosCoberturas>) findByProperties(FmatFtNiveladaRangosCoberturas.class, "operaciones.idOper = ? and seguroAutoActivo = 'N' order by reciboInicial asc ",datosOperacion.getIdOper());
							if(!fmatFtNiveladaRangosCoberturasInactivosAutoList.isEmpty()) {
								for (FmatFtNiveladaRangosCoberturas element : fmatFtNiveladaRangosCoberturasInactivosAutoList) {
									
									for (Amortizaciones elementAuto : tablaFinalAuto) {
										if((elementAuto.getFechaInicio().after(element.getFechaInicialRangoArranque()) && elementAuto.getFechaInicio().before(element.getFechaInicialRangoTermino())) || (elementAuto.getFechaInicio().equals(element.getFechaInicialRangoArranque())) || (elementAuto.getFechaInicio().equals(element.getFechaInicialRangoTermino()))) {
											
											elementAuto.setInsoluto(0.0);
											elementAuto.setAmortizacion(0.0);
											elementAuto.setInteres(0.0);
											elementAuto.setIva(0.0);
											elementAuto.setExtra(0.0);
											
										}
									}
								}
							}
							
						
						System.out.println("tabla base......................................");
						////////////////////////////////////////////////////////////////////////////////tabla base para pegar en tabla de historico
						Long conteoEjecucion = SiafaConstantes.CERO_LONG;
						List<FmatFtAmortizaMensualidadNivelada> ultimoRegistroConteoEjecucionLista = (List<FmatFtAmortizaMensualidadNivelada>)findByProperties(FmatFtAmortizaMensualidadNivelada.class, "operaciones.idOper = ? order by idAmortizaMensualidadNivelada desc",datosOperacion.getIdOper());
						if(!ultimoRegistroConteoEjecucionLista.isEmpty()) {
							for (FmatFtAmortizaMensualidadNivelada element : ultimoRegistroConteoEjecucionLista) {
									if(element.getConteoEjecucion() != null){
										conteoEjecucion = element.getConteoEjecucion();
										break;
								}
							}
						}
						
						conteoEjecucion++;
		
						for (Amortizaciones element : recibosList) {
							System.out.println(""+element.getId().getNumeroRecibo()+" : "+Parser.round2(element.getInsoluto())+" : "+Parser.round2(element.getAmortizacion())+" : "+Parser.round2(element.getInteres())+" : "+Parser.round2(element.getIva())+" : "+Parser.round2(element.getExtra())+" : "+Parser.round2(element.getAmortizacion()+Parser.round2(element.getInteres()+Parser.round2(element.getIva()+Parser.round2(element.getExtra())))));
		
							FmatFtAmortizaMensualidadNivelada fmatFtAmortizaMensualidadNivelada = new FmatFtAmortizaMensualidadNivelada();
							fmatFtAmortizaMensualidadNivelada.setOperaciones(new Operaciones(operaciones.getIdOper()));
							fmatFtAmortizaMensualidadNivelada.setProspectoOperaciones(new ProspectoOperaciones(operaciones.getProspectoOperaciones().getIdProsOper()));
							fmatFtAmortizaMensualidadNivelada.setNumeroRecibo(element.getNumeroRecibo());
							fmatFtAmortizaMensualidadNivelada.setInsoluto(element.getInsoluto());
							fmatFtAmortizaMensualidadNivelada.setAmortizacion(element.getAmortizacion());
							fmatFtAmortizaMensualidadNivelada.setInteres(element.getInteres());
							fmatFtAmortizaMensualidadNivelada.setIva(element.getIva());
							fmatFtAmortizaMensualidadNivelada.setExtra(element.getExtra());
							
							if(element.getCatStatusRecibo() != null) {
								fmatFtAmortizaMensualidadNivelada.setCatStatusRecibo(new CatStatusRecibo(element.getCatStatusRecibo().getIdStatusRecibo()));
							}
							if(element.getCatTiposAmortizacion() != null) {
								fmatFtAmortizaMensualidadNivelada.setCatTiposAmortizacion(new CatTiposAmortizacion(element.getCatTiposAmortizacion().getIdTipoAmortizacion()));
							}
							fmatFtAmortizaMensualidadNivelada.setProvision(element.getProvision());
							fmatFtAmortizaMensualidadNivelada.setComisionApertura(element.getComisionApertura());
							fmatFtAmortizaMensualidadNivelada.setComisionCedida(element.getComisionCedida());
							
							fmatFtAmortizaMensualidadNivelada.setFmatfTCatAccesorioAmortiza(new FmatfTCatAccesorioAmortiza(AccesoriosAmortizacion.PRINCIPAL.getId()));
							fmatFtAmortizaMensualidadNivelada.setFmatFtCatProcesoMensNivelada(new FmatFtCatProcesoMensNivelada(ProcesosMensualidadNivelada.REDUCCION_PLAZO.getId()));
							fmatFtAmortizaMensualidadNivelada.setConteoEjecucion(conteoEjecucion);
							
							amortizaMensualidadNivelada.add(fmatFtAmortizaMensualidadNivelada);
						}
						
						////////////////////////////////////////////////////////////////////////////////tabla base para pegar en tabla clon
						List<Amortizaciones> tablaBaseClonada = new ArrayList<Amortizaciones>();
						
						if(!recibosList.isEmpty()){
							for (Amortizaciones element : recibosList) {
								
								Amortizaciones pagoBean = new Amortizaciones();
								
								pagoBean.setId(new AmortizacionesId());
								pagoBean.getId().setNumeroRecibo(element.getNumeroRecibo());
								pagoBean.getId().setOperaciones((element.getId().getOperaciones()));
								pagoBean.getId().setIdOPer(element.getIdOper());
								pagoBean.setInsoluto(element.getInsoluto());
								pagoBean.setAmortizacion(element.getAmortizacion());
								pagoBean.setInteres(element.getInteres());
								pagoBean.setIva(element.getIva());
								pagoBean.setExtra(element.getExtra());
								pagoBean.setFechaFin(element.getFechaFin());
								pagoBean.setFechaInicio(element.getFechaInicio());
								pagoBean.setCatStatusRecibo(element.getCatStatusRecibo());
								pagoBean.setCatTiposAmortizacion(element.getCatTiposAmortizacion());
								pagoBean.setProvision(element.getProvision());
								pagoBean.setComisionApertura(element.getComisionApertura());
								pagoBean.setComisionCedida(element.getComisionCedida());
								tablaBaseClonada.add(pagoBean);
							}
						}
		
						System.out.println("tabla vida 12......................................");
						////////////////////////////////////////////////////////////////////////////////tabla vida para pegar en tabla de historico
						
						if(!tablaFinalVida.isEmpty()) {
						
								for (Amortizaciones element : tablaFinalVida) {
									System.out.println(""+element.getId().getNumeroRecibo()+" : "+Parser.round2(element.getInsoluto())+" : "+Parser.round2(element.getAmortizacion())+" : "+Parser.round2(element.getInteres())+" : "+Parser.round2(element.getIva())+" : "+Parser.round2(element.getExtra())+" : "+Parser.round2(element.getAmortizacion()+Parser.round2(element.getInteres()+Parser.round2(element.getIva()+Parser.round2(element.getExtra())))));
				
									FmatFtAmortizaMensualidadNivelada fmatFtAmortizaMensualidadNivelada = new FmatFtAmortizaMensualidadNivelada();
									fmatFtAmortizaMensualidadNivelada.setOperaciones(new Operaciones(operaciones.getIdOper()));
									fmatFtAmortizaMensualidadNivelada.setProspectoOperaciones(new ProspectoOperaciones(operaciones.getProspectoOperaciones().getIdProsOper()));
									fmatFtAmortizaMensualidadNivelada.setNumeroRecibo(element.getNumeroRecibo());
									fmatFtAmortizaMensualidadNivelada.setInsoluto(element.getInsoluto());
									fmatFtAmortizaMensualidadNivelada.setAmortizacion(element.getAmortizacion());
									fmatFtAmortizaMensualidadNivelada.setInteres(element.getInteres());
									fmatFtAmortizaMensualidadNivelada.setIva(element.getIva());
									fmatFtAmortizaMensualidadNivelada.setExtra(element.getExtra());
									
									if(element.getCatStatusRecibo() != null) {
										fmatFtAmortizaMensualidadNivelada.setCatStatusRecibo(new CatStatusRecibo(element.getCatStatusRecibo().getIdStatusRecibo()));
									}
									if(element.getCatTiposAmortizacion() != null) {
										fmatFtAmortizaMensualidadNivelada.setCatTiposAmortizacion(new CatTiposAmortizacion(element.getCatTiposAmortizacion().getIdTipoAmortizacion()));
									}
									fmatFtAmortizaMensualidadNivelada.setProvision(element.getProvision());
									fmatFtAmortizaMensualidadNivelada.setComisionApertura(element.getComisionApertura());
									fmatFtAmortizaMensualidadNivelada.setComisionCedida(element.getComisionCedida());
									
									fmatFtAmortizaMensualidadNivelada.setFmatfTCatAccesorioAmortiza(new FmatfTCatAccesorioAmortiza(AccesoriosAmortizacion.SEGURO_VIDA.getId()));
									fmatFtAmortizaMensualidadNivelada.setFmatFtCatProcesoMensNivelada(new FmatFtCatProcesoMensNivelada(ProcesosMensualidadNivelada.REDUCCION_PLAZO.getId()));
									fmatFtAmortizaMensualidadNivelada.setConteoEjecucion(conteoEjecucion);
									
									amortizaMensualidadNivelada.add(fmatFtAmortizaMensualidadNivelada);
								}
						}else {
							
							for (Amortizaciones element : tablaFinalAuto) {
								System.out.println(""+element.getId().getNumeroRecibo()+" : "+Parser.round2(element.getInsoluto())+" : "+Parser.round2(element.getAmortizacion())+" : "+Parser.round2(element.getInteres())+" : "+Parser.round2(element.getIva())+" : "+Parser.round2(element.getExtra())+" : "+Parser.round2(element.getAmortizacion()+Parser.round2(element.getInteres()+Parser.round2(element.getIva()+Parser.round2(element.getExtra())))));
								
								FmatFtAmortizaMensualidadNivelada fmatFtAmortizaMensualidadNivelada = new FmatFtAmortizaMensualidadNivelada();
								fmatFtAmortizaMensualidadNivelada.setOperaciones(new Operaciones(operaciones.getIdOper()));
								fmatFtAmortizaMensualidadNivelada.setProspectoOperaciones(new ProspectoOperaciones(operaciones.getProspectoOperaciones().getIdProsOper()));
								fmatFtAmortizaMensualidadNivelada.setNumeroRecibo(element.getNumeroRecibo());
								fmatFtAmortizaMensualidadNivelada.setInsoluto(0.0);
								fmatFtAmortizaMensualidadNivelada.setAmortizacion(0.0);
								fmatFtAmortizaMensualidadNivelada.setInteres(0.0);
								fmatFtAmortizaMensualidadNivelada.setIva(0.0);
								fmatFtAmortizaMensualidadNivelada.setExtra(0.0);
								
								if(element.getCatStatusRecibo() != null) {
									fmatFtAmortizaMensualidadNivelada.setCatStatusRecibo(new CatStatusRecibo(element.getCatStatusRecibo().getIdStatusRecibo()));
								}
								if(element.getCatTiposAmortizacion() != null) {
									fmatFtAmortizaMensualidadNivelada.setCatTiposAmortizacion(new CatTiposAmortizacion(element.getCatTiposAmortizacion().getIdTipoAmortizacion()));
								}
								fmatFtAmortizaMensualidadNivelada.setProvision(element.getProvision());
								fmatFtAmortizaMensualidadNivelada.setComisionApertura(element.getComisionApertura());
								fmatFtAmortizaMensualidadNivelada.setComisionCedida(element.getComisionCedida());
								
								fmatFtAmortizaMensualidadNivelada.setFmatfTCatAccesorioAmortiza(new FmatfTCatAccesorioAmortiza(AccesoriosAmortizacion.SEGURO_VIDA.getId()));
								fmatFtAmortizaMensualidadNivelada.setFmatFtCatProcesoMensNivelada(new FmatFtCatProcesoMensNivelada(ProcesosMensualidadNivelada.REDUCCION_PLAZO.getId()));
								fmatFtAmortizaMensualidadNivelada.setConteoEjecucion(conteoEjecucion);
								
								amortizaMensualidadNivelada.add(fmatFtAmortizaMensualidadNivelada);
							
						}
					}
					
						
						
						
						System.out.println("tabla auto 12......................................");
						////////////////////////////////////////////////////////////////////////////////tabla auto para pegar en tabla de historico
						for (Amortizaciones element : tablaFinalAuto) {
							System.out.println(""+element.getId().getNumeroRecibo()+" : "+Parser.round2(element.getInsoluto())+" : "+Parser.round2(element.getAmortizacion())+" : "+Parser.round2(element.getInteres())+" : "+Parser.round2(element.getIva())+" : "+Parser.round2(element.getExtra())+" : "+Parser.round2(element.getAmortizacion()+Parser.round2(element.getInteres()+Parser.round2(element.getIva()+Parser.round2(element.getExtra())))));
							
							FmatFtAmortizaMensualidadNivelada fmatFtAmortizaMensualidadNivelada = new FmatFtAmortizaMensualidadNivelada();
							fmatFtAmortizaMensualidadNivelada.setOperaciones(new Operaciones(operaciones.getIdOper()));
							fmatFtAmortizaMensualidadNivelada.setProspectoOperaciones(new ProspectoOperaciones(operaciones.getProspectoOperaciones().getIdProsOper()));
							fmatFtAmortizaMensualidadNivelada.setNumeroRecibo(element.getNumeroRecibo());
							fmatFtAmortizaMensualidadNivelada.setInsoluto(element.getInsoluto());
							fmatFtAmortizaMensualidadNivelada.setAmortizacion(element.getAmortizacion());
							fmatFtAmortizaMensualidadNivelada.setInteres(element.getInteres());
							fmatFtAmortizaMensualidadNivelada.setIva(element.getIva());
							fmatFtAmortizaMensualidadNivelada.setExtra(element.getExtra());
							
							if(element.getCatStatusRecibo() != null) {
								fmatFtAmortizaMensualidadNivelada.setCatStatusRecibo(new CatStatusRecibo(element.getCatStatusRecibo().getIdStatusRecibo()));
							}
							if(element.getCatTiposAmortizacion() != null) {
								fmatFtAmortizaMensualidadNivelada.setCatTiposAmortizacion(new CatTiposAmortizacion(element.getCatTiposAmortizacion().getIdTipoAmortizacion()));
							}
							fmatFtAmortizaMensualidadNivelada.setProvision(element.getProvision());
							fmatFtAmortizaMensualidadNivelada.setComisionApertura(element.getComisionApertura());
							fmatFtAmortizaMensualidadNivelada.setComisionCedida(element.getComisionCedida());
							
							fmatFtAmortizaMensualidadNivelada.setFmatfTCatAccesorioAmortiza(new FmatfTCatAccesorioAmortiza(AccesoriosAmortizacion.SEGURO_AUTO.getId()));
							fmatFtAmortizaMensualidadNivelada.setFmatFtCatProcesoMensNivelada(new FmatFtCatProcesoMensNivelada(ProcesosMensualidadNivelada.REDUCCION_PLAZO.getId()));
							fmatFtAmortizaMensualidadNivelada.setConteoEjecucion(conteoEjecucion);
							
							amortizaMensualidadNivelada.add(fmatFtAmortizaMensualidadNivelada);
						}
						
						
						System.out.println("sumar tabla base con tabla vida......................................");
						
						////////////////////////////////////////////////////////////////////////////////suma por recibo de tabla base contra tabla de vida
						for (Amortizaciones element : recibosList) {
							for (Amortizaciones elementVida : tablaFinalVida) {
								if(element.getId().getNumeroRecibo().equals(elementVida.getId().getNumeroRecibo())){
									
									element.setAmortizacion((element.getAmortizacion())+elementVida.getAmortizacion());
									element.setExtra((element.getExtra()+elementVida.getExtra()));
									element.setInsoluto((element.getInsoluto()+elementVida.getInsoluto()));
									element.setInteres((element.getInteres()+elementVida.getInteres()));
									element.setIva((element.getIva()+elementVida.getIva()));
								}
							}
						}
				
						System.out.println("sumar tabla base con tabla auto......................................");
		
						////////////////////////////////////////////////////////////////////////////////suma por recibo de tabla base contra tabla de auto
						for (Amortizaciones element : recibosList) {
							for (Amortizaciones elementAuto : tablaFinalAuto) {
								if(element.getId().getNumeroRecibo().equals(elementAuto.getId().getNumeroRecibo())){
									
									element.setAmortizacion((element.getAmortizacion())+elementAuto.getAmortizacion());
									element.setExtra((element.getExtra()+elementAuto.getExtra()));
									element.setInsoluto((element.getInsoluto()+elementAuto.getInsoluto()));
									element.setInteres((element.getInteres()+elementAuto.getInteres()));
									element.setIva((element.getIva()+elementAuto.getIva()));
								}
							}
						}
						
						System.out.println("tabla FINAL sumada");
						////////////////////////////////////////////////////////////////////////////////tabla base coloca fechas en tabla de historico
						for (Amortizaciones element : recibosList) {
							System.out.println(""+element.getId().getNumeroRecibo()+" : "+(element.getInsoluto())+" : "+(element.getAmortizacion())+" : "+(element.getInteres())+" : "+(element.getIva())+" : "+Parser.round2(element.getExtra())+" : "+(element.getAmortizacion()+(element.getInteres()+(element.getIva()+(element.getExtra())))));
							for (FmatFtAmortizaMensualidadNivelada element_dos : amortizaMensualidadNivelada) {
								if(element_dos.getNumeroRecibo().equals(element.getNumeroRecibo())) {
									element_dos.setFechaInicio(element.getFechaInicio());
									element_dos.setFechaFinal(element.getFechaFin());
								}
							}
						}
						
						
						
						if(!amortizaMensualidadNivelada.isEmpty()) {
							for (FmatFtAmortizaMensualidadNivelada element : amortizaMensualidadNivelada) {
									guardar(element);
							}
						}
						
						System.out.println("termino juego de tablas");
						
						
						//MEMORIA DE MENSUALIDADES
						List<FmatFtBitMensualidadNivelada> FmatFtBitMensualidadNiveladaList = (List<FmatFtBitMensualidadNivelada>) findByProperties(FmatFtBitMensualidadNivelada.class, "prospectoOperaciones.idProsOper = ? order by idBitMensualidadNivelada desc ",prospectoOperaciones.getIdProsOper());
						if(!FmatFtBitMensualidadNiveladaList.isEmpty()) {
							
							FmatFtBitMensualidadNivelada ultimoRegistroBitacora = FmatFtBitMensualidadNiveladaList.get(0);
							
							FmatFtBitMensualidadNivelada fmatFtBitMensualidadNivelada = new FmatFtBitMensualidadNivelada();
							
							fmatFtBitMensualidadNivelada.setFecha(new Date());
							fmatFtBitMensualidadNivelada.setFmatFtCatProcesoMensNivelada(new FmatFtCatProcesoMensNivelada(ProcesosMensualidadNivelada.REDUCCION_PLAZO.getId()));
							fmatFtBitMensualidadNivelada.setNumeroRecibo(reciboInicial);
							fmatFtBitMensualidadNivelada.setOperaciones(new Operaciones(operaciones.getIdOper()));
							fmatFtBitMensualidadNivelada.setProspectoOperaciones(new ProspectoOperaciones(prospectoOperaciones.getIdProsOper()));
		
							fmatFtBitMensualidadNivelada.setPlazoActual(plazo);
							fmatFtBitMensualidadNivelada.setPlazoAnterior(ultimoRegistroBitacora.getPlazoActual());
							
							fmatFtBitMensualidadNivelada.setMensualidadAutoActual((mensualidadAutoCompleta==null?0.0:mensualidadAutoCompleta));
							//fmatFtBitMensualidadNivelada.setMensualidadAutoActual((mensualidadSeguroAutoDoceMeses==null?0.0:mensualidadSeguroAutoDoceMeses));
							fmatFtBitMensualidadNivelada.setMensualidadAutoAnterior(ultimoRegistroBitacora.getMensualidadAutoActual());
							
							fmatFtBitMensualidadNivelada.setMensualidadNormalActual((mensualidadNormal==null?0.0:mensualidadNormal));
							fmatFtBitMensualidadNivelada.setMensualidadNormalAnterior(ultimoRegistroBitacora.getMensualidadNormalActual());
							
							Double mensualidadTotalSumada = (mensualidadAutoCompleta==null?0.0:mensualidadAutoCompleta) + (mensualidadVidaCompleta==null?0.0:mensualidadVidaCompleta)+(mensualidadNormal==null?0.0:mensualidadNormal);
							//Double mensualidadTotalSumada = (mensualidadSeguroAutoDoceMeses==null?0.0:mensualidadSeguroAutoDoceMeses) + (mensualidadSeguroVidaDoceMeses==null?0.0:mensualidadSeguroVidaDoceMeses)+(mensualidadNormal==null?0.0:mensualidadNormal);
							
							fmatFtBitMensualidadNivelada.setMensualidadTotalActual(mensualidadTotalSumada);
							fmatFtBitMensualidadNivelada.setMensualidadTotalAnterior(ultimoRegistroBitacora.getMensualidadTotalActual());
							
							fmatFtBitMensualidadNivelada.setMensualidadVidaActual((mensualidadVidaCompleta==null?0.0:mensualidadVidaCompleta));
							//fmatFtBitMensualidadNivelada.setMensualidadVidaActual((mensualidadSeguroVidaDoceMeses==null?0.0:mensualidadSeguroVidaDoceMeses));
							fmatFtBitMensualidadNivelada.setMensualidadVidaAnterior(ultimoRegistroBitacora.getMensualidadVidaActual());
							
							fmatFtBitMensualidadNivelada.setInsolutoPrincipal(datosOperacion.getPrincipal());
							fmatFtBitMensualidadNivelada.setInsolutoComisionApertura(datosOperacion.getComisionApertura());
							fmatFtBitMensualidadNivelada.setInsolutoComisionAperturaIva(datosOperacion.getIvaComisionApertura());
							
							fmatFtBitMensualidadNivelada.setFechaInicioPrimerAnio(ultimoRegistroBitacora.getFechaInicioPrimerAnio());
							fmatFtBitMensualidadNivelada.setFechaFinPrimerAnio(ultimoRegistroBitacora.getFechaFinPrimerAnio());
							
							insertar(fmatFtBitMensualidadNivelada);
							
						}
						
						  
						    List<FmatfTAmortizacionesDetalle> detalleList = new ArrayList<FmatfTAmortizacionesDetalle>();
							
							List<FmatfTAmortizacionesDetalle> detalleListPrincipal = amortizacionProporcionesManejador.generarDetalleTablaAmortizacion(datosOperacion, tablaBaseClonada,TipoAmortizacionDetalle.PRINCIPAL_NIVELADA_TABLA.getId());
							List<FmatfTAmortizacionesDetalle> detalleListVida = amortizacionProporcionesManejador.generarDetalleTablaAmortizacion(datosOperacion, tablaFinalVida,TipoAmortizacionDetalle.VIDA_NIVELADA_TABLA.getId());
							List<FmatfTAmortizacionesDetalle> detalleListAuto = amortizacionProporcionesManejador.generarDetalleTablaAmortizacion(datosOperacion, tablaFinalAuto,TipoAmortizacionDetalle.AUTO_NIVELADA_TABLA.getId());
							
							
							System.out.println("PINTA EL DETALLE DE PRINCIPAL");
							
							for (FmatfTAmortizacionesDetalle element : detalleListPrincipal) {
								System.out.println(""+element.getId().getNumeroRecibo()+" : "+element.getId().getIdAccesorio()+" : "+Parser.round2(element.getInsoluto())+" : "+Parser.round2(element.getCapital())+" : "+Parser.round2(element.getInteres())+" : "+Parser.round2(element.getIva())+" : "+Parser.round2(element.getExtraordinario())+" : "+Parser.round2(element.getCapital()+Parser.round2(element.getInteres()+Parser.round2(element.getIva()+Parser.round2(element.getExtraordinario())))));
							}
							
							//SUMA DE TABLA DETALLE PRINCIPAL CONTRA TABLA DETALLE VIDA
							if(!detalleListPrincipal.isEmpty()) {
								if(!detalleListVida.isEmpty()) {
									for (FmatfTAmortizacionesDetalle element : detalleListPrincipal) {
										for (FmatfTAmortizacionesDetalle elementVida : detalleListVida) {
											if(element.getId().getNumeroRecibo().equals(elementVida.getId().getNumeroRecibo())) {
												if(element.getId().getIdAccesorio().equals(elementVida.getId().getIdAccesorio())) {
													element.setCapital( element.getCapital() + elementVida.getCapital() );
													element.setInsoluto( element.getInsoluto() + elementVida.getInsoluto() );
													element.setInteres( element.getInteres() + elementVida.getInteres() );
													element.setIva(element.getIva() + elementVida.getIva() );
													element.setExtraordinario( element.getExtraordinario() + elementVida.getExtraordinario() );
												}
											}
										}
									}
								}
							}
							//SUMA DE TABLA DETALLE PRINCIPAL CONTRA TABLA DETALLE VIDA
							if(!detalleListPrincipal.isEmpty()) {
								if(!detalleListAuto.isEmpty()) {
									for (FmatfTAmortizacionesDetalle element : detalleListPrincipal) {
										for (FmatfTAmortizacionesDetalle elementAuto : detalleListAuto) {
											if(element.getId().getNumeroRecibo().equals(elementAuto.getId().getNumeroRecibo())) {
												if(element.getId().getIdAccesorio().equals(elementAuto.getId().getIdAccesorio())) {
													element.setCapital( element.getCapital() + elementAuto.getCapital() );
													element.setInsoluto( element.getInsoluto() + elementAuto.getInsoluto() );
													element.setInteres( element.getInteres() + elementAuto.getInteres() );
													element.setIva(element.getIva() + elementAuto.getIva() );
													element.setExtraordinario( element.getExtraordinario() + elementAuto.getExtraordinario() );
												}
											}
										}
									}
								}
							}
							
							System.out.println("PINTA EL DETALLE DE VIDA");
		
							for (FmatfTAmortizacionesDetalle element : detalleListVida) {
								System.out.println(""+element.getId().getNumeroRecibo()+" : "+element.getId().getIdAccesorio()+" : "+Parser.round2(element.getInsoluto())+" : "+Parser.round2(element.getCapital())+" : "+Parser.round2(element.getInteres())+" : "+Parser.round2(element.getIva())+" : "+Parser.round2(element.getExtraordinario())+" : "+Parser.round2(element.getCapital()+Parser.round2(element.getInteres()+Parser.round2(element.getIva()+Parser.round2(element.getExtraordinario())))));
							}
							System.out.println("PINTA EL DETALLE DE AUTO");
							
							for (FmatfTAmortizacionesDetalle element : detalleListAuto) {
								System.out.println(""+element.getId().getNumeroRecibo()+" : "+element.getId().getIdAccesorio()+" : "+Parser.round2(element.getInsoluto())+" : "+Parser.round2(element.getCapital())+" : "+Parser.round2(element.getInteres())+" : "+Parser.round2(element.getIva())+" : "+Parser.round2(element.getExtraordinario())+" : "+Parser.round2(element.getCapital()+Parser.round2(element.getInteres()+Parser.round2(element.getIva()+Parser.round2(element.getExtraordinario())))));
							}
							System.out.println("PINTA EL DETALLE DE SUMADO FINAL");
							
							for (FmatfTAmortizacionesDetalle element : detalleListPrincipal) {
								System.out.println(""+element.getId().getNumeroRecibo()+" : "+element.getId().getIdAccesorio()+" : "+Parser.round2(element.getInsoluto())+" : "+Parser.round2(element.getCapital())+" : "+Parser.round2(element.getInteres())+" : "+Parser.round2(element.getIva())+" : "+Parser.round2(element.getExtraordinario())+" : "+Parser.round2(element.getCapital()+Parser.round2(element.getInteres()+Parser.round2(element.getIva()+Parser.round2(element.getExtraordinario())))));
							}
							
							detalleList = detalleListPrincipal;
						
							for (Amortizaciones amortizaciones : recibosList) {
								insertar(amortizaciones);
							}
							
							for (FmatfTAmortizacionesDetalle fmatfTAmortizacionesDetalle : detalleList) {
								insertar(fmatfTAmortizacionesDetalle);
							}
						
							System.out.println("termino proceso de aplicacion de cobros reduccion de plazo");
					}else {
					
						
						List<FmatFtBitMensualidadNivelada> FmatFtBitMensualidadNiveladaList = (List<FmatFtBitMensualidadNivelada>) findByProperties(FmatFtBitMensualidadNivelada.class, "prospectoOperaciones.idProsOper = ? order by idBitMensualidadNivelada desc ",prospectoOperaciones.getIdProsOper());
						if(!FmatFtBitMensualidadNiveladaList.isEmpty()) {
							
							FmatFtBitMensualidadNivelada ultimoRegistroBitacora = FmatFtBitMensualidadNiveladaList.get(0);
							
							if(!ProcesosMensualidadNivelada.LIQUIDACION.getId().equals(ultimoRegistroBitacora.getFmatFtCatProcesoMensNivelada().getIdProcesoMensNivelada())) {
								FmatFtBitMensualidadNivelada fmatFtBitMensualidadNivelada = new FmatFtBitMensualidadNivelada();
								
								fmatFtBitMensualidadNivelada.setFecha(new Date());
								fmatFtBitMensualidadNivelada.setFmatFtCatProcesoMensNivelada(new FmatFtCatProcesoMensNivelada(ProcesosMensualidadNivelada.LIQUIDACION.getId()));
								fmatFtBitMensualidadNivelada.setNumeroRecibo((reciboInicial==null?SiafaConstantes.CERO_LONG:reciboInicial-SiafaConstantes.UNO_LONG));
								fmatFtBitMensualidadNivelada.setOperaciones(new Operaciones(operaciones.getIdOper()));
								fmatFtBitMensualidadNivelada.setProspectoOperaciones(new ProspectoOperaciones(prospectoOperaciones.getIdProsOper()));
			
								fmatFtBitMensualidadNivelada.setPlazoActual((ultimoRegistroBitacora.getPlazoActual()==null?SiafaConstantes.CERO_LONG:ultimoRegistroBitacora.getPlazoActual()+SiafaConstantes.UNO_LONG));
								fmatFtBitMensualidadNivelada.setPlazoAnterior(ultimoRegistroBitacora.getPlazoActual());
								
								fmatFtBitMensualidadNivelada.setMensualidadAutoActual((mensualidadAutoCompleta==null?0.0:mensualidadAutoCompleta));
								//fmatFtBitMensualidadNivelada.setMensualidadAutoActual((mensualidadSeguroAutoDoceMeses==null?0.0:mensualidadSeguroAutoDoceMeses));
								fmatFtBitMensualidadNivelada.setMensualidadAutoAnterior(ultimoRegistroBitacora.getMensualidadAutoActual());
								
								fmatFtBitMensualidadNivelada.setMensualidadNormalActual((mensualidadNormal==null?0.0:mensualidadNormal));
								fmatFtBitMensualidadNivelada.setMensualidadNormalAnterior(ultimoRegistroBitacora.getMensualidadNormalActual());
								
								Double mensualidadTotalSumada = (mensualidadAutoCompleta==null?0.0:mensualidadAutoCompleta) + (mensualidadVidaCompleta==null?0.0:mensualidadVidaCompleta)+(mensualidadNormal==null?0.0:mensualidadNormal);
								//Double mensualidadTotalSumada = (mensualidadSeguroAutoDoceMeses==null?0.0:mensualidadSeguroAutoDoceMeses) + (mensualidadSeguroVidaDoceMeses==null?0.0:mensualidadSeguroVidaDoceMeses)+(mensualidadNormal==null?0.0:mensualidadNormal);
								
								fmatFtBitMensualidadNivelada.setMensualidadTotalActual(mensualidadTotalSumada);
								fmatFtBitMensualidadNivelada.setMensualidadTotalAnterior(ultimoRegistroBitacora.getMensualidadTotalActual());
								
								fmatFtBitMensualidadNivelada.setMensualidadVidaActual((mensualidadVidaCompleta==null?0.0:mensualidadVidaCompleta));
								//fmatFtBitMensualidadNivelada.setMensualidadVidaActual((mensualidadSeguroVidaDoceMeses==null?0.0:mensualidadSeguroVidaDoceMeses));
								fmatFtBitMensualidadNivelada.setMensualidadVidaAnterior(ultimoRegistroBitacora.getMensualidadVidaActual());
								
								fmatFtBitMensualidadNivelada.setInsolutoPrincipal(datosOperacion.getPrincipal());
								fmatFtBitMensualidadNivelada.setInsolutoComisionApertura(datosOperacion.getComisionApertura());
								fmatFtBitMensualidadNivelada.setInsolutoComisionAperturaIva(datosOperacion.getIvaComisionApertura());
								
								fmatFtBitMensualidadNivelada.setFechaInicioPrimerAnio(ultimoRegistroBitacora.getFechaInicioPrimerAnio());
								fmatFtBitMensualidadNivelada.setFechaFinPrimerAnio(ultimoRegistroBitacora.getFechaFinPrimerAnio());
								
								insertar(fmatFtBitMensualidadNivelada);
							} 
							
							
							
						}
						
						Long tipoProcesoNivelada = null;
						Long conteoEjecucion = SiafaConstantes.CERO_LONG;
						List<FmatFtAmortizaMensualidadNivelada> ultimoRegistroConteoEjecucionLista = (List<FmatFtAmortizaMensualidadNivelada>)findByProperties(FmatFtAmortizaMensualidadNivelada.class, "operaciones.idOper = ? order by idAmortizaMensualidadNivelada desc",datosOperacion.getIdOper());
						if(!ultimoRegistroConteoEjecucionLista.isEmpty()) {
							for (FmatFtAmortizaMensualidadNivelada element : ultimoRegistroConteoEjecucionLista) {
									if(element.getConteoEjecucion() != null){
										tipoProcesoNivelada = element.getFmatFtCatProcesoMensNivelada().getIdProcesoMensNivelada();
										conteoEjecucion = element.getConteoEjecucion();
										break;
								}
							}
						}
						
						conteoEjecucion++;
						
						
						if(!ProcesosMensualidadNivelada.LIQUIDACION.getId().equals(tipoProcesoNivelada)) {

							FmatFtAmortizaMensualidadNivelada fmatFtAmortizaMensualidadNiveladaPrincipal = new FmatFtAmortizaMensualidadNivelada();
							fmatFtAmortizaMensualidadNiveladaPrincipal.setOperaciones(new Operaciones(operaciones.getIdOper()));
							fmatFtAmortizaMensualidadNiveladaPrincipal.setProspectoOperaciones(new ProspectoOperaciones(operaciones.getProspectoOperaciones().getIdProsOper()));
							fmatFtAmortizaMensualidadNiveladaPrincipal.setNumeroRecibo((reciboInicial==null?SiafaConstantes.CERO_LONG:reciboInicial-SiafaConstantes.UNO_LONG));
							fmatFtAmortizaMensualidadNiveladaPrincipal.setInsoluto(0.0);
							fmatFtAmortizaMensualidadNiveladaPrincipal.setAmortizacion(0.0);
							fmatFtAmortizaMensualidadNiveladaPrincipal.setInteres(0.0);
							fmatFtAmortizaMensualidadNiveladaPrincipal.setIva(0.0);
							fmatFtAmortizaMensualidadNiveladaPrincipal.setExtra(0.0);
							fmatFtAmortizaMensualidadNiveladaPrincipal.setCatStatusRecibo(null);
							fmatFtAmortizaMensualidadNiveladaPrincipal.setCatTiposAmortizacion(null);
							fmatFtAmortizaMensualidadNiveladaPrincipal.setProvision(null);
							fmatFtAmortizaMensualidadNiveladaPrincipal.setComisionApertura(null);
							fmatFtAmortizaMensualidadNiveladaPrincipal.setComisionCedida(null);
							fmatFtAmortizaMensualidadNiveladaPrincipal.setFmatfTCatAccesorioAmortiza(new FmatfTCatAccesorioAmortiza(AccesoriosAmortizacion.PRINCIPAL.getId()));
							fmatFtAmortizaMensualidadNiveladaPrincipal.setFmatFtCatProcesoMensNivelada(new FmatFtCatProcesoMensNivelada(ProcesosMensualidadNivelada.LIQUIDACION.getId()));
							fmatFtAmortizaMensualidadNiveladaPrincipal.setConteoEjecucion(conteoEjecucion);
							guardar(fmatFtAmortizaMensualidadNiveladaPrincipal);
							
							FmatFtAmortizaMensualidadNivelada fmatFtAmortizaMensualidadNiveladaVida = new FmatFtAmortizaMensualidadNivelada();
							fmatFtAmortizaMensualidadNiveladaVida.setOperaciones(new Operaciones(operaciones.getIdOper()));
							fmatFtAmortizaMensualidadNiveladaVida.setProspectoOperaciones(new ProspectoOperaciones(operaciones.getProspectoOperaciones().getIdProsOper()));
							fmatFtAmortizaMensualidadNiveladaVida.setNumeroRecibo((reciboInicial==null?SiafaConstantes.CERO_LONG:reciboInicial-SiafaConstantes.UNO_LONG));
							fmatFtAmortizaMensualidadNiveladaVida.setInsoluto(0.0);
							fmatFtAmortizaMensualidadNiveladaVida.setAmortizacion(0.0);
							fmatFtAmortizaMensualidadNiveladaVida.setInteres(0.0);
							fmatFtAmortizaMensualidadNiveladaVida.setIva(0.0);
							fmatFtAmortizaMensualidadNiveladaVida.setExtra(0.0);
							fmatFtAmortizaMensualidadNiveladaVida.setCatStatusRecibo(null);
							fmatFtAmortizaMensualidadNiveladaVida.setCatTiposAmortizacion(null);
							fmatFtAmortizaMensualidadNiveladaVida.setProvision(null);
							fmatFtAmortizaMensualidadNiveladaVida.setComisionApertura(null);
							fmatFtAmortizaMensualidadNiveladaVida.setComisionCedida(null);
							fmatFtAmortizaMensualidadNiveladaVida.setFmatfTCatAccesorioAmortiza(new FmatfTCatAccesorioAmortiza(AccesoriosAmortizacion.SEGURO_VIDA.getId()));
							fmatFtAmortizaMensualidadNiveladaVida.setFmatFtCatProcesoMensNivelada(new FmatFtCatProcesoMensNivelada(ProcesosMensualidadNivelada.LIQUIDACION.getId()));
							fmatFtAmortizaMensualidadNiveladaVida.setConteoEjecucion(conteoEjecucion);
							guardar(fmatFtAmortizaMensualidadNiveladaVida);
							
							FmatFtAmortizaMensualidadNivelada fmatFtAmortizaMensualidadNiveladaAuto = new FmatFtAmortizaMensualidadNivelada();
							fmatFtAmortizaMensualidadNiveladaAuto.setOperaciones(new Operaciones(operaciones.getIdOper()));
							fmatFtAmortizaMensualidadNiveladaAuto.setProspectoOperaciones(new ProspectoOperaciones(operaciones.getProspectoOperaciones().getIdProsOper()));
							fmatFtAmortizaMensualidadNiveladaAuto.setNumeroRecibo((reciboInicial==null?SiafaConstantes.CERO_LONG:reciboInicial-SiafaConstantes.UNO_LONG));
							fmatFtAmortizaMensualidadNiveladaAuto.setInsoluto(0.0);
							fmatFtAmortizaMensualidadNiveladaAuto.setAmortizacion(0.0);
							fmatFtAmortizaMensualidadNiveladaAuto.setInteres(0.0);
							fmatFtAmortizaMensualidadNiveladaAuto.setIva(0.0);
							fmatFtAmortizaMensualidadNiveladaAuto.setExtra(0.0);
							fmatFtAmortizaMensualidadNiveladaAuto.setCatStatusRecibo(null);
							fmatFtAmortizaMensualidadNiveladaAuto.setCatTiposAmortizacion(null);
							fmatFtAmortizaMensualidadNiveladaAuto.setProvision(null);
							fmatFtAmortizaMensualidadNiveladaAuto.setComisionApertura(null);
							fmatFtAmortizaMensualidadNiveladaAuto.setComisionCedida(null);
							fmatFtAmortizaMensualidadNiveladaAuto.setFmatfTCatAccesorioAmortiza(new FmatfTCatAccesorioAmortiza(AccesoriosAmortizacion.SEGURO_AUTO.getId()));
							fmatFtAmortizaMensualidadNiveladaAuto.setFmatFtCatProcesoMensNivelada(new FmatFtCatProcesoMensNivelada(ProcesosMensualidadNivelada.LIQUIDACION.getId()));
							fmatFtAmortizaMensualidadNiveladaAuto.setConteoEjecucion(conteoEjecucion);
							guardar(fmatFtAmortizaMensualidadNiveladaAuto);
						}
						
						
						System.out.println("termino proceso de aplicacion de cobros reduccion de plazo en modo liquidacion");
					}
				
				
			}else {
				
				insoluto = datosOperacion.getPrincipal() + datosOperacion.getSeguroVida() + datosOperacion.getSeguroAuto() + datosOperacion.getComisionApertura() + datosOperacion.getIvaComisionApertura(); 
				
				if (Parser.redondear(insoluto) > 0) {
					
					Map<Date,Double> extraordinarios = consultasAmortizacionesManejador.obtenerPagosExtraordinadios(datosOperacion.getIdOper(), fechaInicio);									
					List<Amortizaciones> recibosList = super.generarTablaAmortizacion(datosOperacion.getIdOper(), reciboInicial, fechaInicio, mensualidad, datosOperacion.getTasaInteres(), datosOperacion.getTasaIva(), insoluto, extraordinarios);
					
					List<FmatfTAmortizacionesDetalle> detalleList = amortizacionProporcionesManejador.generarDetalleTablaAmortizacion(datosOperacion, recibosList,TipoAmortizacionDetalle.NORMAL_TABLA.getId());
					
					for (Amortizaciones amortizaciones : recibosList) {
						insertar(amortizaciones);
					}
					
					for (FmatfTAmortizacionesDetalle fmatfTAmortizacionesDetalle : detalleList) {
						insertar(fmatfTAmortizacionesDetalle);
					}
				}	
				
			}
//		} catch (ValidationException e) {
//			throw e;
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al guardar tabla de amortización");
		}
	}
	//ORIGINACION
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.amortizador.detalle.AmortizacionDetalleService#guardarTablasAmortizacion(finanmadrid.persistencia.pojo.SqlDatosOperacion, java.lang.Long, java.util.Date, java.lang.Long)
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void guardarTablasAmortizacion(SqlDatosOperacion datosOperacion, Long reciboInicial, Date fechaInicio, Long plazo, boolean valorInicial) throws FinanMadridException, ValidationException {
		log.debug("Generando tabla de amortización...");
		try {
			Double insoluto = 0.0;
			Double insolutoSubsecuente = 0.0;
			Operaciones operaciones =  (Operaciones) findUniqueByProperties(Operaciones.class, "idOper = ? ", datosOperacion.getIdOper());
			FmatFtRelReestructurados fmatFtRelReestructurados = (FmatFtRelReestructurados) findUniqueByProperties(FmatFtRelReestructurados.class, "prospectoOperaciones.idProsOper = ? ",operaciones.getProspectoOperaciones().getIdProsOper());

			if(valorInicial == true){
				if(fmatFtRelReestructurados!=null){ 
					insoluto = fmatFtRelReestructurados.getImporteFinanciado();
				}else{ 
					insoluto = datosOperacion.getPrincipal() + datosOperacion.getSeguroVida() + datosOperacion.getSeguroAuto() + datosOperacion.getComisionApertura() + datosOperacion.getIvaComisionApertura();
				} 
				
			}else if(valorInicial == false){
				insoluto = datosOperacion.getPrincipal() + datosOperacion.getSeguroVida() + datosOperacion.getSeguroAuto() + datosOperacion.getComisionApertura() + datosOperacion.getIvaComisionApertura();
			}
			
			VwProsVehiculoCotizacion vwProsVehiculoCotizacion = 
				(VwProsVehiculoCotizacion) findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());
			Cotizaciones cotizaciones = 
				(Cotizaciones) findUniqueByProperties(Cotizaciones.class, "idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
			CatTarifas catTarifas = 
				(CatTarifas) findUniqueByProperties(CatTarifas.class, "cveTarifa = ? ", cotizaciones.getCondicionesTarifa().getCatTarifas().getCveTarifa());
			FmatfTRelCarenciaTarifa fmatfTRelCarenciaTarifa = 
				(FmatfTRelCarenciaTarifa) findUniqueByProperties(FmatfTRelCarenciaTarifa.class, "id.catTarifas.cveTarifa = ? ", catTarifas.getCveTarifa());
			List<DetCobros> detCobrosLista = (List<DetCobros>) findByProperties(DetCobros.class, "referencia = ? order by idDetCobro desc ",operaciones.getReferenciaUnica().trim());
			if(detCobrosLista.isEmpty()){
				
				if(fmatfTRelCarenciaTarifa!=null){
					
					Date fechaInicioCarencia = new Date();
					Date fechaFinCarencia = new Date();
					Long plazoCarencia =  fmatfTRelCarenciaTarifa.getId().getFmatfTCatCarenciaPlazo().getIdCarenciaPlazo();
					
					Date fechaFin = new Date();
					fechaInicio = Parser.obtenerFechaSumandoMes(fechaInicio,plazoCarencia);
					plazo = plazo - fmatfTRelCarenciaTarifa.getId().getFmatfTCatCarenciaPlazo().getIdCarenciaPlazo();
					
					long day = FechaUtil.obtenerDia(fechaInicio);
					if (day < 24) {
						fechaFin = FechaUtil.ultimoDiaMes(fechaInicio);
					} else {
						fechaFin = FechaUtil.sumarMeses(fechaInicio, 1);
						fechaFin = FechaUtil.ultimoDiaMes(fechaFin);
					}
					
//					System.out.println("PARAMETROS CALCULO COMISION:");
//					System.out.println("tasa: "+datosOperacion.getTasaInteres() +"IVA: "+datosOperacion.getTasaIva()+"insoluto: "+ insoluto+"fechaInicioCarencia: "+  fechaInicioCarencia+"fechaFin: "+ fechaFinCarencia);
					
					Double comisionIntPrimerRecibo  = super.calculaInteresRecibo1(datosOperacion.getTasaInteres(),datosOperacion.getTasaIva(),insoluto,true,
							fechaInicio,fechaFin);
					comisionIntPrimerRecibo = Parser.round2(comisionIntPrimerRecibo);
					
					Double ivaComisionPrimerRec = comisionIntPrimerRecibo*datosOperacion.getTasaIva();
					ivaComisionPrimerRec =Parser.round2(ivaComisionPrimerRec);
					
					Double comision = super.calculaInteresRecibo1(datosOperacion.getTasaInteres(),datosOperacion.getTasaIva(),insoluto,false,
							fechaInicio,fechaFin);
					comision=Parser.round2(comision);
					
					Double ivaComision = comision*datosOperacion.getTasaIva();
					ivaComision=Parser.round2(ivaComision);
					
					fechaInicioCarencia = Parser.obtenerFechaSumandoMes(fechaInicio,plazoCarencia*(-1l));
					fechaFinCarencia = Parser.obtenerFechaSumandoMes(fechaFin,plazoCarencia*(-1l));
					
					FmatfTComisionCarenciaMensualId id= new FmatfTComisionCarenciaMensualId(datosOperacion.getIdOper(),1);
					FmatfTComisionCarenciaMensual comision1 =new  FmatfTComisionCarenciaMensual(id,fechaInicioCarencia,fechaFinCarencia,comisionIntPrimerRecibo,ivaComisionPrimerRec);
					guardar(comision1);
					
//					System.out.println("Interes mensualidad : " +comision );
					
					for(int i=2; i<= plazoCarencia.intValue();i++){
						FmatfTComisionCarenciaMensualId idComMes= new FmatfTComisionCarenciaMensualId(datosOperacion.getIdOper(),i);
						fechaInicioCarencia =Parser.sumarRestarDiasFecha(fechaFinCarencia,1);
						fechaFinCarencia = Parser.obtenerUltimoDiaXmes(fechaInicioCarencia);
						
						FmatfTComisionCarenciaMensual comisionMes =new  FmatfTComisionCarenciaMensual(idComMes,fechaInicioCarencia,fechaFinCarencia,comision,ivaComision);
						guardar(comisionMes);
					}
				}				
			}
			

			
			
			if (Parser.redondear(insoluto) > 0) {
				Map<Date,Double> extraordinarios = consultasAmortizacionesManejador.obtenerPagosExtraordinadios(datosOperacion.getIdOper(), fechaInicio);						
				Double varianza = 0.0;
				
				
				if(valorInicial == true){
					if(fmatFtRelReestructurados!=null){ 
						varianza = mensualidadManejador.calcularVarianzaReestructura(fechaInicio, plazo, datosOperacion.getTasaInteres(), datosOperacion.getTasaIva(), extraordinarios );
					}else{ 
						varianza = mensualidadManejador.calcularVarianza(fechaInicio, plazo, datosOperacion.getTasaInteres(), datosOperacion.getTasaIva(), extraordinarios );
					} 
				
				}else if(valorInicial == false){
					varianza = mensualidadManejador.calcularVarianza(fechaInicio, plazo, datosOperacion.getTasaInteres(), datosOperacion.getTasaIva(), extraordinarios );
				}

				Long plazoCarencia = 0L;
				Double mensualidad = 0.0;
				List<Amortizaciones> recibosList = new ArrayList<Amortizaciones>();
					
				ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ",operaciones.getProspectoOperaciones().getIdProsOper());
				
				double constante12 = 0;
				double divisionResultado = 0.0; 
				long   determinaDecimal = 0;
				long   valorEntero = 0;
				long   tamanioUltimaTabla = 0;
				long   totalTablasParaConstruir = 0;
				
				Double mensualidadBase =0.0;
				Double mensualidadSeguroVidaDoceMeses =0.0;
				Double mensualidadSeguroAutoDoceMeses =0.0;
				Double mensualidadSeguroVidaResiduo =0.0;
				Double mensualidadSeguroAutoResiduo =0.0;

				Double mensualidadSeguroAutoDoceMesesSubsecuente =0.0;

				List<Amortizaciones> recibosListVidaDoceMeses = new ArrayList<Amortizaciones>();
				List<Amortizaciones> recibosListAutoDoceMeses = new ArrayList<Amortizaciones>();
				List<Amortizaciones> recibosListVidaResiduo = new ArrayList<Amortizaciones>();
				List<Amortizaciones> recibosListAutoResiduo = new ArrayList<Amortizaciones>();
				List<Amortizaciones> recibosListAutoDoceMesesSubsecuente = new ArrayList<Amortizaciones>();
				List<FmatFtAmortizaMensualidadNivelada> amortizaMensualidadNivelada = new ArrayList<FmatFtAmortizaMensualidadNivelada>();
				
				List<Amortizaciones> tablaBaseClonada = new ArrayList<Amortizaciones>();
				List<Amortizaciones> tablaFinalVida = new ArrayList<Amortizaciones>();
				List<Amortizaciones> tablaFinalAuto = new ArrayList<Amortizaciones>();

				
				//////////////////////////////////GENERO LA MENSUALIDAD NIVELADA
				if(TipoPolizaCotizador.ANUAL_NIVELADO.getId().equals(prospectoOperaciones.getFmatfTCatTipoPoliza().getIdTipoPoliza())){
								
						constante12 = ConstantesSeguros.TAMANIO_TABLA_ANUAL_NIVELADO.intValue();
						divisionResultado = plazo /constante12;
						determinaDecimal = (long)divisionResultado;
						valorEntero = determinaDecimal * (long)constante12;
						tamanioUltimaTabla = plazo - valorEntero;
						totalTablasParaConstruir = determinaDecimal; 
						
						FmatftMensualidadNivelada fmatftMensualidadNivelada = (FmatftMensualidadNivelada) findUniqueByProperties(FmatftMensualidadNivelada.class, "prospectoOperaciones.idProsOper = ? ",operaciones.getProspectoOperaciones().getIdProsOper());
						
						insoluto = insoluto - (datosOperacion.getSeguroVida()==null?0.0:datosOperacion.getSeguroVida());
						insoluto = insoluto - (datosOperacion.getSeguroAuto()==null?0.0:datosOperacion.getSeguroAuto());
						if(insoluto > 0.0){
							insoluto = Parser.round2(insoluto);
						}
						 
						//INSOLTO Y MENSUALIDAD PRINCIPAL
						mensualidadBase = mensualidadManejador.calcularMensualidad(insoluto, plazo, datosOperacion.getTasaInteres(), datosOperacion.getTasaIva(), varianza,plazoCarencia,0.0);	
						mensualidadBase = (mensualidadBase==1?0.0:mensualidadBase);
						
						//INSOLTOS Y MENSUALIDADES 12 MESES
						if(datosOperacion.getSeguroVida() > 0.0){
							mensualidadSeguroVidaDoceMeses = mensualidadManejador.calcularMensualidad((datosOperacion.getSeguroVida()==null?0.0:datosOperacion.getSeguroVida()), ConstantesSeguros.TAMANIO_TABLA_ANUAL_NIVELADO, datosOperacion.getTasaInteres()
									, datosOperacion.getTasaIva(), 0.0,plazoCarencia,0.0);	
							mensualidadSeguroVidaDoceMeses = (mensualidadSeguroVidaDoceMeses==1?0.0:mensualidadSeguroVidaDoceMeses);
						}
						
						if(datosOperacion.getSeguroAuto() > 0.0){
							mensualidadSeguroAutoDoceMeses = mensualidadManejador.calcularMensualidad((datosOperacion.getSeguroAuto()==null?0.0:datosOperacion.getSeguroAuto()), ConstantesSeguros.TAMANIO_TABLA_ANUAL_NIVELADO, datosOperacion.getTasaInteres()
									, datosOperacion.getTasaIva(), 0.0,plazoCarencia,0.0);	
							mensualidadSeguroAutoDoceMeses = (mensualidadSeguroAutoDoceMeses==1?0.0:mensualidadSeguroAutoDoceMeses);							
						}
						
						
						//mensualidad de residuos vida y auto
						//se parametriza CERO en el importe de la tabla variable en meses de vida y auto

						if(tamanioUltimaTabla >= 1 ) {
						
							if(tamanioUltimaTabla >= 1 ) {
								
								//en mensualidad residual de VIDA se coloca el importe de seguro de vida a 12 meses
								if(datosOperacion.getSeguroVida() > 0.0){
									if(tamanioUltimaTabla > 0){
										mensualidadSeguroVidaResiduo = mensualidadManejador.calcularMensualidad((datosOperacion.getSeguroVida()==null?0.0:datosOperacion.getSeguroVida()), tamanioUltimaTabla, datosOperacion.getTasaInteres()
												, datosOperacion.getTasaIva(), 0.0,plazoCarencia,0.0);	
										mensualidadSeguroVidaResiduo = (mensualidadSeguroVidaResiduo==1?0.0:mensualidadSeguroVidaResiduo);	
									}	
								}
								//en mensualidad residual de AUTO se coloca el importe de seguro de auto a 12 subsecuentes
								if(datosOperacion.getSeguroAuto() > 0.0){
									if(tamanioUltimaTabla > 0){
										
										//FmatftMensualidadNivelada fmatftMensualidadNivelada = (FmatftMensualidadNivelada) findUniqueByProperties(FmatftMensualidadNivelada.class, "prospectoOperaciones.idProsOper = ? ",operaciones.getProspectoOperaciones().getIdProsOper());
										if(fmatftMensualidadNivelada != null) {
											if(fmatftMensualidadNivelada.getMontoSubsecuentes() != null) {
												mensualidadSeguroAutoResiduo = mensualidadManejador.calcularMensualidad(fmatftMensualidadNivelada.getMontoSubsecuentes()==null?0.0:fmatftMensualidadNivelada.getMontoSubsecuentes(), tamanioUltimaTabla, datosOperacion.getTasaInteres()
														, datosOperacion.getTasaIva(), 0.0,plazoCarencia,0.0);		
												mensualidadSeguroAutoResiduo = (mensualidadSeguroAutoResiduo==1?0.0:mensualidadSeguroAutoResiduo);
											}
										}
										
									}	
								}
								
							}else {
								//en mensualidad residual de VIDA se coloca CERO PARA QUE SEGUROS RENUEVE LA POLIZA
								if(datosOperacion.getSeguroVida() > 0.0){
									if(tamanioUltimaTabla > 0){
										mensualidadSeguroVidaResiduo = mensualidadManejador.calcularMensualidad(0.0, tamanioUltimaTabla, datosOperacion.getTasaInteres()
												, datosOperacion.getTasaIva(), 0.0,plazoCarencia,0.0);	
										mensualidadSeguroVidaResiduo = (mensualidadSeguroVidaResiduo==1?0.0:mensualidadSeguroVidaResiduo);	
									}	
								}
								//en mensualidad residual de AUTO se coloca CERO PARA QUE SEGUROS RENUEVE LA POLIZA
								if(datosOperacion.getSeguroAuto() > 0.0){
									if(tamanioUltimaTabla > 0){
										mensualidadSeguroAutoResiduo = mensualidadManejador.calcularMensualidad(0.0, tamanioUltimaTabla, datosOperacion.getTasaInteres()
												, datosOperacion.getTasaIva(), 0.0,plazoCarencia,0.0);		
										mensualidadSeguroAutoResiduo = (mensualidadSeguroAutoResiduo==1?0.0:mensualidadSeguroAutoResiduo);
									}	
								}
							}
						}

						
						//INSOLTOS Y MENSUALIDADES 12 MESES SUBSECUENTES
						
						//FmatftMensualidadNivelada fmatftMensualidadNivelada = (FmatftMensualidadNivelada) findUniqueByProperties(FmatftMensualidadNivelada.class, "prospectoOperaciones.idProsOper = ? ",operaciones.getProspectoOperaciones().getIdProsOper());
							if(fmatftMensualidadNivelada != null) {
								if(fmatftMensualidadNivelada.getMontoSubsecuentes() != null) {
									insolutoSubsecuente = (fmatftMensualidadNivelada.getMontoSubsecuentes()==null?0.0:fmatftMensualidadNivelada.getMontoSubsecuentes());
									mensualidadSeguroAutoDoceMesesSubsecuente = mensualidadManejador.calcularMensualidad((fmatftMensualidadNivelada.getMontoSubsecuentes()==null?0.0:fmatftMensualidadNivelada.getMontoSubsecuentes()), ConstantesSeguros.TAMANIO_TABLA_ANUAL_NIVELADO, datosOperacion.getTasaInteres()
													, datosOperacion.getTasaIva(), 0.0,plazoCarencia,0.0);	
								}
							}

						
				}else{
					
						mensualidad = mensualidadManejador.calcularMensualidad(insoluto, plazo, datosOperacion.getTasaInteres()
							, datosOperacion.getTasaIva(), varianza,plazoCarencia,0.0);	
				}
				
				
				if(TipoPolizaCotizador.ANUAL_NIVELADO.getId().equals(prospectoOperaciones.getFmatfTCatTipoPoliza().getIdTipoPoliza())){
					
					recibosList = super.generarTablaAmortizacion(datosOperacion.getIdOper(), reciboInicial, fechaInicio, mensualidadBase, datosOperacion.getTasaInteres(), datosOperacion.getTasaIva(), insoluto, extraordinarios);
					
					Date fechaInicioPrimerAnio = null;
					Date fechaFinPrimerAnio = null;
					
					if(Long.valueOf(recibosList.size()) > 11) {
						fechaInicioPrimerAnio = recibosList.get(11).getFechaInicio();
						fechaFinPrimerAnio = recibosList.get(11).getFechaFin();
					}
					
					List<FmatFtBitMensualidadNivelada> FmatFtBitMensualidadNiveladaList = (List<FmatFtBitMensualidadNivelada>) findByProperties(FmatFtBitMensualidadNivelada.class, "prospectoOperaciones.idProsOper = ? order by idBitMensualidadNivelada desc ",prospectoOperaciones.getIdProsOper());
					if(!FmatFtBitMensualidadNiveladaList.isEmpty()) {
						
						FmatFtBitMensualidadNivelada ultimoRegistroBitacora = FmatFtBitMensualidadNiveladaList.get(0);
						
						FmatFtBitMensualidadNivelada fmatFtBitMensualidadNivelada = new FmatFtBitMensualidadNivelada();
						fmatFtBitMensualidadNivelada.setFecha(new Date());
						fmatFtBitMensualidadNivelada.setFmatFtCatProcesoMensNivelada(new FmatFtCatProcesoMensNivelada(ProcesosMensualidadNivelada.ORIGINACION.getId()));
						fmatFtBitMensualidadNivelada.setMensualidadAutoActual((mensualidadSeguroAutoDoceMesesSubsecuente==null?0.0:mensualidadSeguroAutoDoceMesesSubsecuente));
						fmatFtBitMensualidadNivelada.setMensualidadAutoAnterior(ultimoRegistroBitacora.getMensualidadAutoActual());
						fmatFtBitMensualidadNivelada.setMensualidadNormalActual((mensualidadBase==null?0.0:mensualidadBase));
						fmatFtBitMensualidadNivelada.setMensualidadNormalAnterior(ultimoRegistroBitacora.getMensualidadNormalActual());
						Double mensualidadTotal = (mensualidadSeguroAutoDoceMesesSubsecuente==null?0.0:mensualidadSeguroAutoDoceMesesSubsecuente) + (mensualidadSeguroVidaDoceMeses==null?0.0:mensualidadSeguroVidaDoceMeses)+(mensualidadBase==null?0.0:mensualidadBase);
						fmatFtBitMensualidadNivelada.setMensualidadTotalActual(mensualidadTotal);
						fmatFtBitMensualidadNivelada.setMensualidadTotalAnterior(ultimoRegistroBitacora.getMensualidadTotalActual());
						fmatFtBitMensualidadNivelada.setMensualidadVidaActual((mensualidadSeguroVidaDoceMeses==null?0.0:mensualidadSeguroVidaDoceMeses));
						fmatFtBitMensualidadNivelada.setMensualidadVidaAnterior(ultimoRegistroBitacora.getMensualidadVidaActual());
						fmatFtBitMensualidadNivelada.setNumeroRecibo(reciboInicial);
						fmatFtBitMensualidadNivelada.setOperaciones(new Operaciones(operaciones.getIdOper()));
						fmatFtBitMensualidadNivelada.setPlazoActual(plazo);
						fmatFtBitMensualidadNivelada.setPlazoAnterior(SiafaConstantes.CERO_LONG);
						fmatFtBitMensualidadNivelada.setProspectoOperaciones(new ProspectoOperaciones(prospectoOperaciones.getIdProsOper()));
						
						fmatFtBitMensualidadNivelada.setInsolutoPrincipal(datosOperacion.getPrincipal());
						fmatFtBitMensualidadNivelada.setInsolutoComisionApertura(datosOperacion.getComisionApertura());
						fmatFtBitMensualidadNivelada.setInsolutoComisionAperturaIva(datosOperacion.getIvaComisionApertura());
						
						fmatFtBitMensualidadNivelada.setFechaInicioPrimerAnio(fechaInicioPrimerAnio);
						fmatFtBitMensualidadNivelada.setFechaFinPrimerAnio(fechaFinPrimerAnio);
						
						insertar(fmatFtBitMensualidadNivelada);
						
					}else {
						
						FmatFtBitMensualidadNivelada fmatFtBitMensualidadNivelada = new FmatFtBitMensualidadNivelada();
						fmatFtBitMensualidadNivelada.setFecha(new Date());
						fmatFtBitMensualidadNivelada.setFmatFtCatProcesoMensNivelada(new FmatFtCatProcesoMensNivelada(ProcesosMensualidadNivelada.ORIGINACION.getId()));
						fmatFtBitMensualidadNivelada.setMensualidadAutoActual((mensualidadSeguroAutoDoceMesesSubsecuente==null?0.0:mensualidadSeguroAutoDoceMesesSubsecuente));
						fmatFtBitMensualidadNivelada.setMensualidadAutoAnterior(0.0);
						fmatFtBitMensualidadNivelada.setMensualidadNormalActual((mensualidadBase==null?0.0:mensualidadBase));
						fmatFtBitMensualidadNivelada.setMensualidadNormalAnterior(0.0);
						Double mensualidadTotal = (mensualidadSeguroAutoDoceMesesSubsecuente==null?0.0:mensualidadSeguroAutoDoceMesesSubsecuente) + (mensualidadSeguroVidaDoceMeses==null?0.0:mensualidadSeguroVidaDoceMeses)+(mensualidadBase==null?0.0:mensualidadBase);
						fmatFtBitMensualidadNivelada.setMensualidadTotalActual(mensualidadTotal);
						fmatFtBitMensualidadNivelada.setMensualidadTotalAnterior(0.0);
						fmatFtBitMensualidadNivelada.setMensualidadVidaActual((mensualidadSeguroVidaDoceMeses==null?0.0:mensualidadSeguroVidaDoceMeses));
						fmatFtBitMensualidadNivelada.setMensualidadVidaAnterior(0.0);
						fmatFtBitMensualidadNivelada.setNumeroRecibo(reciboInicial);
						fmatFtBitMensualidadNivelada.setOperaciones(new Operaciones(operaciones.getIdOper()));
						fmatFtBitMensualidadNivelada.setPlazoActual(plazo);
						fmatFtBitMensualidadNivelada.setPlazoAnterior(SiafaConstantes.CERO_LONG);
						fmatFtBitMensualidadNivelada.setProspectoOperaciones(new ProspectoOperaciones(prospectoOperaciones.getIdProsOper()));
						
						fmatFtBitMensualidadNivelada.setInsolutoPrincipal(datosOperacion.getPrincipal());
						fmatFtBitMensualidadNivelada.setInsolutoComisionApertura(datosOperacion.getComisionApertura());
						fmatFtBitMensualidadNivelada.setInsolutoComisionAperturaIva(datosOperacion.getIvaComisionApertura());

						fmatFtBitMensualidadNivelada.setFechaInicioPrimerAnio(fechaInicioPrimerAnio);
						fmatFtBitMensualidadNivelada.setFechaFinPrimerAnio(fechaFinPrimerAnio);

						insertar(fmatFtBitMensualidadNivelada);
					}
					
					FmatftMensualidadNivelada fmatftMensualidadNivelada = (FmatftMensualidadNivelada) findUniqueByProperties(FmatftMensualidadNivelada.class, "prospectoOperaciones.idProsOper = ? ",operaciones.getProspectoOperaciones().getIdProsOper());

					//Guardar rangos de coberturas
					 
					Long   idOperRango = null;
					Long   idProsOperRango = null;
					Long   reciboInicialRango = null;
					Date   fechaInicialRangoArranqueRango= null;
					Double montoAutoRango= null;
					Double montoVidaRango= null;
					Date   fechaFinRangoArranqueRango= null;
					String seguroVidaActivoRango= null;
					String seguroAutoActivoRango= null;
					
					Long   reciboFinalRango= null;
					Date   fechaInicialRangoTerminoRango= null;
					Date   fechaFinRangoTerminoRango= null;
					
					Long controladorPersistencia = SiafaConstantes.CERO_LONG;
					if(!recibosList.isEmpty()) {
						for (Amortizaciones element : recibosList) {
									
									if(SiafaConstantes.UNO_LONG.equals(element.getNumeroRecibo()) || new Long(12L).equals(element.getNumeroRecibo())) {
										
										if(SiafaConstantes.UNO_LONG.equals(element.getNumeroRecibo())) {
											
											idOperRango = element.getIdOper();
											idProsOperRango = prospectoOperaciones.getIdProsOper();
											reciboInicialRango = element.getNumeroRecibo();
											fechaInicialRangoArranqueRango= element.getFechaInicio();
											montoAutoRango = (datosOperacion.getSeguroAuto()==null?0.0:datosOperacion.getSeguroAuto());
											montoVidaRango = (datosOperacion.getSeguroVida())==null?0.0:datosOperacion.getSeguroVida();
											fechaFinRangoArranqueRango = element.getFechaFin();
											if(datosOperacion.getSeguroVida() > 0.0) {
												seguroVidaActivoRango = "S";
											}else {
												seguroVidaActivoRango ="N";
											}
											if(datosOperacion.getSeguroAuto()> 0.0) {
												seguroAutoActivoRango = "S";
											}else {
												seguroAutoActivoRango = "N";
											}
											controladorPersistencia++;
										}
										
										if(new Long(12L).equals(element.getNumeroRecibo())) {
											
											reciboFinalRango= element.getNumeroRecibo();
											fechaInicialRangoTerminoRango= element.getFechaInicio();
											fechaFinRangoTerminoRango= element.getFechaFin();
											controladorPersistencia++;
										}
										
										if(controladorPersistencia.equals(SiafaConstantes.DOS_LONG)) {
											
											FmatFtNiveladaRangosCoberturas fmatFtNiveladaRangosCoberturas = new FmatFtNiveladaRangosCoberturas();
											
											fmatFtNiveladaRangosCoberturas.setOperaciones(new Operaciones(idOperRango));
											fmatFtNiveladaRangosCoberturas.setProspectoOperaciones(new ProspectoOperaciones(idProsOperRango));
											fmatFtNiveladaRangosCoberturas.setReciboInicial(reciboInicialRango);
											fmatFtNiveladaRangosCoberturas.setFechaInicialRangoArranque(fechaInicialRangoArranqueRango);
											fmatFtNiveladaRangosCoberturas.setMontoAuto(montoAutoRango);
											fmatFtNiveladaRangosCoberturas.setMontoVida(montoVidaRango);
											fmatFtNiveladaRangosCoberturas.setFechaFinRangoArranque(fechaFinRangoArranqueRango);
											fmatFtNiveladaRangosCoberturas.setSeguroVidaActivo(seguroVidaActivoRango);
											fmatFtNiveladaRangosCoberturas.setSeguroAutoActivo(seguroAutoActivoRango);
											
											fmatFtNiveladaRangosCoberturas.setReciboFinal(reciboFinalRango);
											fmatFtNiveladaRangosCoberturas.setFechaInicialRangoTermino(fechaInicialRangoTerminoRango);
											fmatFtNiveladaRangosCoberturas.setFechaFinRangoTermino(fechaFinRangoTerminoRango);
											
											guardar(fmatFtNiveladaRangosCoberturas);
											controladorPersistencia = SiafaConstantes.CERO_LONG;
											fmatFtNiveladaRangosCoberturas = null;
											
											idOperRango = null;
											idProsOperRango = null;
											reciboInicialRango = null;
											fechaInicialRangoArranqueRango= null;
											montoAutoRango= null;
											montoVidaRango= null;
											fechaFinRangoArranqueRango= null;
											seguroVidaActivoRango= null;
											seguroAutoActivoRango= null;
											reciboFinalRango= null;
											fechaInicialRangoTerminoRango= null;
											fechaFinRangoTerminoRango= null;
										}
										
									}
									
									
									if(new Long(13L).equals(element.getNumeroRecibo())  || new Long(24L).equals(element.getNumeroRecibo())) {
										
										if(new Long(13L).equals(element.getNumeroRecibo())) {
											idOperRango = element.getIdOper();
											idProsOperRango = prospectoOperaciones.getIdProsOper();
											reciboInicialRango = element.getNumeroRecibo();
											fechaInicialRangoArranqueRango= element.getFechaInicio();
											montoAutoRango = (fmatftMensualidadNivelada.getMontoSubsecuentes()==null?0.0:fmatftMensualidadNivelada.getMontoSubsecuentes());
											montoVidaRango = (datosOperacion.getSeguroVida())==null?0.0:datosOperacion.getSeguroVida();
											fechaFinRangoArranqueRango = element.getFechaFin();
											if(datosOperacion.getSeguroVida() > 0.0) {
												seguroVidaActivoRango = "N";
											}else {
												seguroVidaActivoRango ="N";
											}
											if(datosOperacion.getSeguroAuto()> 0.0) {
												seguroAutoActivoRango = "N";
											}else {
												seguroAutoActivoRango = "N";
											}
											controladorPersistencia++;
											
										}
										if(new Long(24L).equals(element.getNumeroRecibo())) {
											reciboFinalRango= element.getNumeroRecibo();
											fechaInicialRangoTerminoRango= element.getFechaInicio();
											fechaFinRangoTerminoRango= element.getFechaFin();
											controladorPersistencia++;
										}
										if(controladorPersistencia.equals(SiafaConstantes.DOS_LONG)) {
											
											FmatFtNiveladaRangosCoberturas fmatFtNiveladaRangosCoberturas = new FmatFtNiveladaRangosCoberturas();
											
											fmatFtNiveladaRangosCoberturas.setOperaciones(new Operaciones(idOperRango));
											fmatFtNiveladaRangosCoberturas.setProspectoOperaciones(new ProspectoOperaciones(idProsOperRango));
											fmatFtNiveladaRangosCoberturas.setReciboInicial(reciboInicialRango);
											fmatFtNiveladaRangosCoberturas.setFechaInicialRangoArranque(fechaInicialRangoArranqueRango);
											fmatFtNiveladaRangosCoberturas.setMontoAuto(montoAutoRango);
											fmatFtNiveladaRangosCoberturas.setMontoVida(montoVidaRango);
											fmatFtNiveladaRangosCoberturas.setFechaFinRangoArranque(fechaFinRangoArranqueRango);
											fmatFtNiveladaRangosCoberturas.setSeguroVidaActivo(seguroVidaActivoRango);
											fmatFtNiveladaRangosCoberturas.setSeguroAutoActivo(seguroAutoActivoRango);
											
											fmatFtNiveladaRangosCoberturas.setReciboFinal(reciboFinalRango);
											fmatFtNiveladaRangosCoberturas.setFechaInicialRangoTermino(fechaInicialRangoTerminoRango);
											fmatFtNiveladaRangosCoberturas.setFechaFinRangoTermino(fechaFinRangoTerminoRango);
											
											guardar(fmatFtNiveladaRangosCoberturas);
											controladorPersistencia = SiafaConstantes.CERO_LONG;
											fmatFtNiveladaRangosCoberturas = null;
											
											idOperRango = null;
											idProsOperRango = null;
											reciboInicialRango = null;
											fechaInicialRangoArranqueRango= null;
											montoAutoRango= null;
											montoVidaRango= null;
											fechaFinRangoArranqueRango= null;
											seguroVidaActivoRango= null;
											seguroAutoActivoRango= null;
											reciboFinalRango= null;
											fechaInicialRangoTerminoRango= null;
											fechaFinRangoTerminoRango= null;
											
											
										}
									}
									
									
									if((new Long(25L).equals(element.getNumeroRecibo())  || new Long(36L).equals(element.getNumeroRecibo()))) {
										
										if(new Long(25L).equals(element.getNumeroRecibo())) {
											idOperRango = element.getIdOper();
											idProsOperRango = prospectoOperaciones.getIdProsOper();
											reciboInicialRango = element.getNumeroRecibo();
											fechaInicialRangoArranqueRango= element.getFechaInicio();
											montoAutoRango = (fmatftMensualidadNivelada.getMontoSubsecuentes()==null?0.0:fmatftMensualidadNivelada.getMontoSubsecuentes());
											montoVidaRango = (datosOperacion.getSeguroVida())==null?0.0:datosOperacion.getSeguroVida();
											fechaFinRangoArranqueRango = element.getFechaFin();
											if(datosOperacion.getSeguroVida() > 0.0) {
												seguroVidaActivoRango = "N";
											}else {
												seguroVidaActivoRango ="N";
											}
											if(datosOperacion.getSeguroAuto()> 0.0) {
												seguroAutoActivoRango = "N";
											}else {
												seguroAutoActivoRango = "N";
											}
											controladorPersistencia++;
											
										}
										if(new Long(36L).equals(element.getNumeroRecibo())) {
											reciboFinalRango= element.getNumeroRecibo();
											fechaInicialRangoTerminoRango= element.getFechaInicio();
											fechaFinRangoTerminoRango= element.getFechaFin();
											controladorPersistencia++;
										}
										if(controladorPersistencia.equals(SiafaConstantes.DOS_LONG)) {
											FmatFtNiveladaRangosCoberturas fmatFtNiveladaRangosCoberturas = new FmatFtNiveladaRangosCoberturas();
											
											fmatFtNiveladaRangosCoberturas.setOperaciones(new Operaciones(idOperRango));
											fmatFtNiveladaRangosCoberturas.setProspectoOperaciones(new ProspectoOperaciones(idProsOperRango));
											fmatFtNiveladaRangosCoberturas.setReciboInicial(reciboInicialRango);
											fmatFtNiveladaRangosCoberturas.setFechaInicialRangoArranque(fechaInicialRangoArranqueRango);
											fmatFtNiveladaRangosCoberturas.setMontoAuto(montoAutoRango);
											fmatFtNiveladaRangosCoberturas.setMontoVida(montoVidaRango);
											fmatFtNiveladaRangosCoberturas.setFechaFinRangoArranque(fechaFinRangoArranqueRango);
											fmatFtNiveladaRangosCoberturas.setSeguroVidaActivo(seguroVidaActivoRango);
											fmatFtNiveladaRangosCoberturas.setSeguroAutoActivo(seguroAutoActivoRango);
											
											fmatFtNiveladaRangosCoberturas.setReciboFinal(reciboFinalRango);
											fmatFtNiveladaRangosCoberturas.setFechaInicialRangoTermino(fechaInicialRangoTerminoRango);
											fmatFtNiveladaRangosCoberturas.setFechaFinRangoTermino(fechaFinRangoTerminoRango);
											
											guardar(fmatFtNiveladaRangosCoberturas);
											controladorPersistencia = SiafaConstantes.CERO_LONG;
											fmatFtNiveladaRangosCoberturas = null;
											
											idOperRango = null;
											idProsOperRango = null;
											reciboInicialRango = null;
											fechaInicialRangoArranqueRango= null;
											montoAutoRango= null;
											montoVidaRango= null;
											fechaFinRangoArranqueRango= null;
											seguroVidaActivoRango= null;
											seguroAutoActivoRango= null;
											reciboFinalRango= null;
											fechaInicialRangoTerminoRango= null;
											fechaFinRangoTerminoRango= null;
										}
									}
									
									
									if((new Long(37L).equals(element.getNumeroRecibo())  || new Long(48L).equals(element.getNumeroRecibo()))) {
										
										if(new Long(37L).equals(element.getNumeroRecibo())) {
											idOperRango = element.getIdOper();
											idProsOperRango = prospectoOperaciones.getIdProsOper();
											reciboInicialRango = element.getNumeroRecibo();
											fechaInicialRangoArranqueRango= element.getFechaInicio();
											montoAutoRango = (fmatftMensualidadNivelada.getMontoSubsecuentes()==null?0.0:fmatftMensualidadNivelada.getMontoSubsecuentes());
											montoVidaRango = (datosOperacion.getSeguroVida())==null?0.0:datosOperacion.getSeguroVida();
											fechaFinRangoArranqueRango = element.getFechaFin();
											if(datosOperacion.getSeguroVida() > 0.0) {
												seguroVidaActivoRango = "N";
											}else {
												seguroVidaActivoRango ="N";
											}
											if(datosOperacion.getSeguroAuto()> 0.0) {
												seguroAutoActivoRango = "N";
											}else {
												seguroAutoActivoRango = "N";
											}
											controladorPersistencia++;
											
										}
										if(new Long(48L).equals(element.getNumeroRecibo())) {
											reciboFinalRango= element.getNumeroRecibo();
											fechaInicialRangoTerminoRango= element.getFechaInicio();
											fechaFinRangoTerminoRango= element.getFechaFin();
											controladorPersistencia++;
										}
										if(controladorPersistencia.equals(SiafaConstantes.DOS_LONG)) {
											FmatFtNiveladaRangosCoberturas fmatFtNiveladaRangosCoberturas = new FmatFtNiveladaRangosCoberturas();
											
											fmatFtNiveladaRangosCoberturas.setOperaciones(new Operaciones(idOperRango));
											fmatFtNiveladaRangosCoberturas.setProspectoOperaciones(new ProspectoOperaciones(idProsOperRango));
											fmatFtNiveladaRangosCoberturas.setReciboInicial(reciboInicialRango);
											fmatFtNiveladaRangosCoberturas.setFechaInicialRangoArranque(fechaInicialRangoArranqueRango);
											fmatFtNiveladaRangosCoberturas.setMontoAuto(montoAutoRango);
											fmatFtNiveladaRangosCoberturas.setMontoVida(montoVidaRango);
											fmatFtNiveladaRangosCoberturas.setFechaFinRangoArranque(fechaFinRangoArranqueRango);
											fmatFtNiveladaRangosCoberturas.setSeguroVidaActivo(seguroVidaActivoRango);
											fmatFtNiveladaRangosCoberturas.setSeguroAutoActivo(seguroAutoActivoRango);
											
											fmatFtNiveladaRangosCoberturas.setReciboFinal(reciboFinalRango);
											fmatFtNiveladaRangosCoberturas.setFechaInicialRangoTermino(fechaInicialRangoTerminoRango);
											fmatFtNiveladaRangosCoberturas.setFechaFinRangoTermino(fechaFinRangoTerminoRango);
											
											guardar(fmatFtNiveladaRangosCoberturas);
											controladorPersistencia = SiafaConstantes.CERO_LONG;
											fmatFtNiveladaRangosCoberturas = null;
											
											idOperRango = null;
											idProsOperRango = null;
											reciboInicialRango = null;
											fechaInicialRangoArranqueRango= null;
											montoAutoRango= null;
											montoVidaRango= null;
											fechaFinRangoArranqueRango= null;
											seguroVidaActivoRango= null;
											seguroAutoActivoRango= null;
											reciboFinalRango= null;
											fechaInicialRangoTerminoRango= null;
											fechaFinRangoTerminoRango= null;
										}
									}
									
									
									if((new Long(49L).equals(element.getNumeroRecibo())  || new Long(60L).equals(element.getNumeroRecibo()))) {

										if(new Long(49L).equals(element.getNumeroRecibo())) {
											idOperRango = element.getIdOper();
											idProsOperRango = prospectoOperaciones.getIdProsOper();
											reciboInicialRango = element.getNumeroRecibo();
											fechaInicialRangoArranqueRango= element.getFechaInicio();
											montoAutoRango = (fmatftMensualidadNivelada.getMontoSubsecuentes()==null?0.0:fmatftMensualidadNivelada.getMontoSubsecuentes());
											montoVidaRango = (datosOperacion.getSeguroVida())==null?0.0:datosOperacion.getSeguroVida();
											fechaFinRangoArranqueRango = element.getFechaFin();
											if(datosOperacion.getSeguroVida() > 0.0) {
												seguroVidaActivoRango = "N";
											}else {
												seguroVidaActivoRango ="N";
											}
											if(datosOperacion.getSeguroAuto()> 0.0) {
												seguroAutoActivoRango = "N";
											}else {
												seguroAutoActivoRango = "N";
											}
											controladorPersistencia++;
											
										}
										if(new Long(60L).equals(element.getNumeroRecibo())) {
											reciboFinalRango= element.getNumeroRecibo();
											fechaInicialRangoTerminoRango= element.getFechaInicio();
											fechaFinRangoTerminoRango= element.getFechaFin();
											controladorPersistencia++;
										}
										if(controladorPersistencia.equals(SiafaConstantes.DOS_LONG)) {
											FmatFtNiveladaRangosCoberturas fmatFtNiveladaRangosCoberturas = new FmatFtNiveladaRangosCoberturas();
											
											fmatFtNiveladaRangosCoberturas.setOperaciones(new Operaciones(idOperRango));
											fmatFtNiveladaRangosCoberturas.setProspectoOperaciones(new ProspectoOperaciones(idProsOperRango));
											fmatFtNiveladaRangosCoberturas.setReciboInicial(reciboInicialRango);
											fmatFtNiveladaRangosCoberturas.setFechaInicialRangoArranque(fechaInicialRangoArranqueRango);
											fmatFtNiveladaRangosCoberturas.setMontoAuto(montoAutoRango);
											fmatFtNiveladaRangosCoberturas.setMontoVida(montoVidaRango);
											fmatFtNiveladaRangosCoberturas.setFechaFinRangoArranque(fechaFinRangoArranqueRango);
											fmatFtNiveladaRangosCoberturas.setSeguroVidaActivo(seguroVidaActivoRango);
											fmatFtNiveladaRangosCoberturas.setSeguroAutoActivo(seguroAutoActivoRango);
											
											fmatFtNiveladaRangosCoberturas.setReciboFinal(reciboFinalRango);
											fmatFtNiveladaRangosCoberturas.setFechaInicialRangoTermino(fechaInicialRangoTerminoRango);
											fmatFtNiveladaRangosCoberturas.setFechaFinRangoTermino(fechaFinRangoTerminoRango);
											
											guardar(fmatFtNiveladaRangosCoberturas);
											controladorPersistencia = SiafaConstantes.CERO_LONG;
											fmatFtNiveladaRangosCoberturas = null;
											
											idOperRango = null;
											idProsOperRango = null;
											reciboInicialRango = null;
											fechaInicialRangoArranqueRango= null;
											montoAutoRango= null;
											montoVidaRango= null;
											fechaFinRangoArranqueRango= null;
											seguroVidaActivoRango= null;
											seguroAutoActivoRango= null;
											reciboFinalRango= null;
											fechaInicialRangoTerminoRango= null;
											fechaFinRangoTerminoRango= null;
										}
									}
									
									
									if((new Long(61L).equals(element.getNumeroRecibo())  || new Long(72L).equals(element.getNumeroRecibo()))) {
										
										if(new Long(61L).equals(element.getNumeroRecibo())) {
											idOperRango = element.getIdOper();
											idProsOperRango = prospectoOperaciones.getIdProsOper();
											reciboInicialRango = element.getNumeroRecibo();
											fechaInicialRangoArranqueRango= element.getFechaInicio();
											montoAutoRango = (fmatftMensualidadNivelada.getMontoSubsecuentes()==null?0.0:fmatftMensualidadNivelada.getMontoSubsecuentes());
											montoVidaRango = (datosOperacion.getSeguroVida())==null?0.0:datosOperacion.getSeguroVida();
											fechaFinRangoArranqueRango = element.getFechaFin();
											if(datosOperacion.getSeguroVida() > 0.0) {
												seguroVidaActivoRango = "N";
											}else {
												seguroVidaActivoRango ="N";
											}
											if(datosOperacion.getSeguroAuto()> 0.0) {
												seguroAutoActivoRango = "N";
											}else {
												seguroAutoActivoRango = "N";
											}
											controladorPersistencia++;
											
										}
										if(new Long(72L).equals(element.getNumeroRecibo())) {
											reciboFinalRango= element.getNumeroRecibo();
											fechaInicialRangoTerminoRango= element.getFechaInicio();
											fechaFinRangoTerminoRango= element.getFechaFin();
											controladorPersistencia++;
										}
										if(controladorPersistencia.equals(SiafaConstantes.DOS_LONG)) {
											FmatFtNiveladaRangosCoberturas fmatFtNiveladaRangosCoberturas = new FmatFtNiveladaRangosCoberturas();
											
											fmatFtNiveladaRangosCoberturas.setOperaciones(new Operaciones(idOperRango));
											fmatFtNiveladaRangosCoberturas.setProspectoOperaciones(new ProspectoOperaciones(idProsOperRango));
											fmatFtNiveladaRangosCoberturas.setReciboInicial(reciboInicialRango);
											fmatFtNiveladaRangosCoberturas.setFechaInicialRangoArranque(fechaInicialRangoArranqueRango);
											fmatFtNiveladaRangosCoberturas.setMontoAuto(montoAutoRango);
											fmatFtNiveladaRangosCoberturas.setMontoVida(montoVidaRango);
											fmatFtNiveladaRangosCoberturas.setFechaFinRangoArranque(fechaFinRangoArranqueRango);
											fmatFtNiveladaRangosCoberturas.setSeguroVidaActivo(seguroVidaActivoRango);
											fmatFtNiveladaRangosCoberturas.setSeguroAutoActivo(seguroAutoActivoRango);
											
											fmatFtNiveladaRangosCoberturas.setReciboFinal(reciboFinalRango);
											fmatFtNiveladaRangosCoberturas.setFechaInicialRangoTermino(fechaInicialRangoTerminoRango);
											fmatFtNiveladaRangosCoberturas.setFechaFinRangoTermino(fechaFinRangoTerminoRango);
											
											guardar(fmatFtNiveladaRangosCoberturas);
											controladorPersistencia = SiafaConstantes.CERO_LONG;
											fmatFtNiveladaRangosCoberturas = null;
											
											idOperRango = null;
											idProsOperRango = null;
											reciboInicialRango = null;
											fechaInicialRangoArranqueRango= null;
											montoAutoRango= null;
											montoVidaRango= null;
											fechaFinRangoArranqueRango= null;
											seguroVidaActivoRango= null;
											seguroAutoActivoRango= null;
											reciboFinalRango= null;
											fechaInicialRangoTerminoRango= null;
											fechaFinRangoTerminoRango= null;
										}
										
									}
						}
					}
					
					//GENERO TABLAS NIVELADAS
					
					Map<Date,Double> extraordinariosDoceMesesVacio = new HashMap<Date, Double>();
					
					if(datosOperacion.getSeguroVida() > 0.0) {
						recibosListVidaDoceMeses = super.generarTablaAmortizacionDoceMeses(datosOperacion.getIdOper(), reciboInicial, fechaInicio, mensualidadSeguroVidaDoceMeses, datosOperacion.getTasaInteres(), datosOperacion.getTasaIva(), (datosOperacion.getSeguroVida()==null?0.0:datosOperacion.getSeguroVida()), extraordinariosDoceMesesVacio);
					}

					if(datosOperacion.getSeguroAuto() > 0.0) {
						recibosListAutoDoceMeses = super.generarTablaAmortizacionDoceMeses(datosOperacion.getIdOper(), reciboInicial, fechaInicio, mensualidadSeguroAutoDoceMeses, datosOperacion.getTasaInteres(), datosOperacion.getTasaIva(), (datosOperacion.getSeguroAuto()==null?0.0:datosOperacion.getSeguroAuto()), extraordinariosDoceMesesVacio);
					}
					//mensualidad de residuos vida y auto
					if(tamanioUltimaTabla >= 1 ) {
						
						if(tamanioUltimaTabla >= 1 ) {
							
							//en mensualidad residual de VIDA se coloca el importe de seguro de vida a 12 meses
							if(mensualidadSeguroVidaResiduo > 0.0){
								recibosListVidaResiduo= super.generarTablaAmortizacionDoceMeses(datosOperacion.getIdOper(), reciboInicial, fechaInicio, mensualidadSeguroVidaResiduo, datosOperacion.getTasaInteres(), datosOperacion.getTasaIva(), (datosOperacion.getSeguroVida()==null?0.0:datosOperacion.getSeguroVida()), extraordinariosDoceMesesVacio);
							}
							//en mensualidad residual de AUTO se coloca el importe de seguro de auto a 12 subsecuentes
							if(mensualidadSeguroAutoResiduo > 0.0){
								recibosListAutoResiduo= super.generarTablaAmortizacionDoceMeses(datosOperacion.getIdOper(), reciboInicial, fechaInicio, mensualidadSeguroAutoResiduo, datosOperacion.getTasaInteres(), datosOperacion.getTasaIva(), insolutoSubsecuente, extraordinariosDoceMesesVacio);
							}
							
						}else {
							//en mensualidad residual de VIDA se coloca CERO PARA QUE SEGUROS RENUEVE LA POLIZA
							if(mensualidadSeguroVidaResiduo > 0.0){
								recibosListVidaResiduo= super.generarTablaAmortizacionDoceMeses(datosOperacion.getIdOper(), reciboInicial, fechaInicio, mensualidadSeguroVidaResiduo, datosOperacion.getTasaInteres(), datosOperacion.getTasaIva(), 0.0, extraordinariosDoceMesesVacio);
							}
							//en mensualidad residual de AUTO se coloca CERO PARA QUE SEGUROS RENUEVE LA POLIZA
							if(mensualidadSeguroAutoResiduo > 0.0){
								recibosListAutoResiduo= super.generarTablaAmortizacionDoceMeses(datosOperacion.getIdOper(), reciboInicial, fechaInicio, mensualidadSeguroAutoResiduo, datosOperacion.getTasaInteres(), datosOperacion.getTasaIva(), 0.0, extraordinariosDoceMesesVacio);
							}
						
						}
					}
					
					
					//tabla auto subsecuentes
					if(mensualidadSeguroAutoDoceMesesSubsecuente > 0.0) {
						recibosListAutoDoceMesesSubsecuente = super.generarTablaAmortizacionDoceMeses(datosOperacion.getIdOper(), reciboInicial, fechaInicio, mensualidadSeguroAutoDoceMesesSubsecuente, datosOperacion.getTasaInteres(), datosOperacion.getTasaIva(), insolutoSubsecuente, extraordinariosDoceMesesVacio);
					}
					
					//tabla completa vida mediante segmentos de tabla corta de 12 meses
					//List<Amortizaciones> tablaFinalVida = new ArrayList<Amortizaciones>();
					List<Amortizaciones> tablaIntermediaVidaDoce = new ArrayList<Amortizaciones>();
					tablaIntermediaVidaDoce.addAll(recibosListVidaDoceMeses);
					
					int controlRecibosVida = 0;
					int controlRecibosVidaMemoria = 0;
					
					
					if(!tablaIntermediaVidaDoce.isEmpty()) {
					
					for (int i = 0; i < totalTablasParaConstruir; i++) {
						for (Amortizaciones element : tablaIntermediaVidaDoce) {
							
							Amortizaciones pagoBean = new Amortizaciones();
							controlRecibosVida++;
							
							pagoBean.setId(new AmortizacionesId());
							pagoBean.getId().setNumeroRecibo(new Long(controlRecibosVida));
							pagoBean.getId().setOperaciones((element.getId().getOperaciones()));
							pagoBean.getId().setIdOPer(element.getIdOper());
							pagoBean.setInsoluto(element.getInsoluto());
							pagoBean.setAmortizacion(element.getAmortizacion());
							pagoBean.setInteres(element.getInteres());
							pagoBean.setIva(element.getIva());
							pagoBean.setExtra(element.getExtra());
							pagoBean.setFechaFin(null);
							pagoBean.setFechaInicio(null);
							pagoBean.setCatStatusRecibo(element.getCatStatusRecibo());
							pagoBean.setCatTiposAmortizacion(element.getCatTiposAmortizacion());
							pagoBean.setProvision(element.getProvision());
							pagoBean.setComisionApertura(element.getComisionApertura());
							pagoBean.setComisionCedida(element.getComisionCedida());
							tablaFinalVida.add(controlRecibosVidaMemoria,pagoBean);
							controlRecibosVidaMemoria++;
						}
						
					}	
					
					
					}else {
						
						for (int i = 1; i<=plazo; i++) {
							
							Amortizaciones pagoBean = new Amortizaciones();
							controlRecibosVida++;
							
							pagoBean.setId(new AmortizacionesId());
							pagoBean.getId().setNumeroRecibo(new Long(controlRecibosVida));
							pagoBean.getId().setOperaciones(new Operaciones(datosOperacion.getIdOper()));
							pagoBean.getId().setIdOPer(datosOperacion.getIdOper());
							pagoBean.setInsoluto(0.0);
							pagoBean.setAmortizacion(0.0);
							pagoBean.setInteres(0.0);
							pagoBean.setIva(0.0);
							pagoBean.setExtra(0.0);
							pagoBean.setFechaFin(null);
							pagoBean.setFechaInicio(null);
							pagoBean.setCatStatusRecibo(null);
							pagoBean.setCatTiposAmortizacion(new CatTiposAmortizacion(SiafaConstantes.UNO_LONG));
							pagoBean.setProvision("N");
							pagoBean.setComisionApertura(null);
							pagoBean.setComisionCedida(null);
							tablaFinalVida.add(controlRecibosVidaMemoria,pagoBean);
							controlRecibosVidaMemoria++;
						}
						
					}
					
					
					//tabla completa vida mediante segmentos de tabla corta de residuo
					List<Amortizaciones> tablaIntermediaVidaResiduo = new ArrayList<Amortizaciones>();
					tablaIntermediaVidaResiduo.addAll(recibosListVidaResiduo);

					if(!tablaIntermediaVidaResiduo.isEmpty()){
						for (Amortizaciones element : tablaIntermediaVidaResiduo) {
							
							Amortizaciones pagoBean = new Amortizaciones();
							controlRecibosVida++;
							
							pagoBean.setId(new AmortizacionesId());
							pagoBean.getId().setNumeroRecibo(new Long(controlRecibosVida));
							pagoBean.getId().setOperaciones((element.getId().getOperaciones()));
							pagoBean.getId().setIdOPer(element.getIdOper());
							pagoBean.setInsoluto(element.getInsoluto());
							pagoBean.setAmortizacion(element.getAmortizacion());
							pagoBean.setInteres(element.getInteres());
							pagoBean.setIva(element.getIva());
							pagoBean.setExtra(element.getExtra());
							pagoBean.setFechaFin(null);
							pagoBean.setFechaInicio(null);
							pagoBean.setCatStatusRecibo(element.getCatStatusRecibo());
							pagoBean.setCatTiposAmortizacion(element.getCatTiposAmortizacion());
							pagoBean.setProvision(element.getProvision());
							pagoBean.setComisionApertura(element.getComisionApertura());
							pagoBean.setComisionCedida(element.getComisionCedida());
							tablaFinalVida.add(controlRecibosVidaMemoria,pagoBean);
							controlRecibosVidaMemoria++;
						}
					}
					
					//limpia montos desde recibo 13 en seguros de vida
					if(!tablaFinalVida.isEmpty()){
						for (Amortizaciones pagoBean : tablaFinalVida) {
							if(pagoBean.getNumeroRecibo() >= 13){
								pagoBean.setAmortizacion(0.0);
								pagoBean.setExtra(0.0);
								pagoBean.setInsoluto(0.0);
								pagoBean.setInteres(0.0);
								pagoBean.setIva(0.0);
							}
						}
					}
					
					//tabla completa auto mediante segmentos de tabla corta de 12 meses
					List<Amortizaciones> tablaIntermediaAutoDoce = new ArrayList<Amortizaciones>();
					tablaIntermediaAutoDoce.addAll(recibosListAutoDoceMeses);
					
					int controlRecibosAuto = 0;
					int controlRecibosAutoMemoria = 0;
					
					if(!tablaIntermediaAutoDoce.isEmpty()) {
						
						for (int i = 0; i < SiafaConstantes.UNO_LONG; i++) {
							for (Amortizaciones element : tablaIntermediaAutoDoce) {
								
								Amortizaciones pagoBean = new Amortizaciones();
								controlRecibosAuto++;
								
								pagoBean.setId(new AmortizacionesId());
								pagoBean.getId().setNumeroRecibo(new Long(controlRecibosAuto));
								pagoBean.getId().setOperaciones((element.getId().getOperaciones()));
								pagoBean.getId().setIdOPer(element.getIdOper());
								pagoBean.setInsoluto(element.getInsoluto());
								pagoBean.setAmortizacion(element.getAmortizacion());
								pagoBean.setInteres(element.getInteres());
								pagoBean.setIva(element.getIva());
								pagoBean.setExtra(element.getExtra());
								pagoBean.setFechaFin(null);
								pagoBean.setFechaInicio(null);
								pagoBean.setCatStatusRecibo(element.getCatStatusRecibo());
								pagoBean.setCatTiposAmortizacion(element.getCatTiposAmortizacion());
								pagoBean.setProvision(element.getProvision());
								pagoBean.setComisionApertura(element.getComisionApertura());
								pagoBean.setComisionCedida(element.getComisionCedida());
								tablaFinalAuto.add(controlRecibosAutoMemoria,pagoBean);
								controlRecibosAutoMemoria++;
							}
						}	
						
					}else {
						
						for (int i = 1; i<=12; i++) {
							
							Amortizaciones pagoBean = new Amortizaciones();
							controlRecibosAuto++;
							
							pagoBean.setId(new AmortizacionesId());
							pagoBean.getId().setNumeroRecibo(new Long(controlRecibosAuto));
							pagoBean.getId().setOperaciones(new Operaciones(datosOperacion.getIdOper()));
							pagoBean.getId().setIdOPer(datosOperacion.getIdOper());
							pagoBean.setInsoluto(0.0);
							pagoBean.setAmortizacion(0.0);
							pagoBean.setInteres(0.0);
							pagoBean.setIva(0.0);
							pagoBean.setExtra(0.0);
							pagoBean.setFechaFin(null);
							pagoBean.setFechaInicio(null);
							pagoBean.setCatStatusRecibo(null);
							pagoBean.setCatTiposAmortizacion(new CatTiposAmortizacion(SiafaConstantes.UNO_LONG));
							pagoBean.setProvision("N");
							pagoBean.setComisionApertura(null);
							pagoBean.setComisionCedida(null);
							tablaFinalAuto.add(controlRecibosAutoMemoria,pagoBean);
							controlRecibosAutoMemoria++;
						}
						
					}
					

					
					List<Amortizaciones> tablaIntermediaAutoDoceSubsecuente = new ArrayList<Amortizaciones>();
					tablaIntermediaAutoDoceSubsecuente.addAll(recibosListAutoDoceMesesSubsecuente);
					
					for (int i = 0; i < totalTablasParaConstruir-SiafaConstantes.UNO_LONG; i++) {
						for (Amortizaciones element : tablaIntermediaAutoDoceSubsecuente) {
							
							Amortizaciones pagoBean = new Amortizaciones();
							controlRecibosAuto++;
							
							pagoBean.setId(new AmortizacionesId());
							pagoBean.getId().setNumeroRecibo(new Long(controlRecibosAuto));
							pagoBean.getId().setOperaciones((element.getId().getOperaciones()));
							pagoBean.getId().setIdOPer(element.getIdOper());
							pagoBean.setInsoluto(element.getInsoluto());
							pagoBean.setAmortizacion(element.getAmortizacion());
							pagoBean.setInteres(element.getInteres());
							pagoBean.setIva(element.getIva());
							pagoBean.setExtra(element.getExtra());
							pagoBean.setFechaFin(null);
							pagoBean.setFechaInicio(null);
							pagoBean.setCatStatusRecibo(element.getCatStatusRecibo());
							pagoBean.setCatTiposAmortizacion(element.getCatTiposAmortizacion());
							pagoBean.setProvision(element.getProvision());
							pagoBean.setComisionApertura(element.getComisionApertura());
							pagoBean.setComisionCedida(element.getComisionCedida());
							tablaFinalAuto.add(controlRecibosAutoMemoria,pagoBean);
							controlRecibosAutoMemoria++;
						}
						
					}	
					
					//tabla completa auto mediante segmentos de tabla corta residuo
					List<Amortizaciones> tablaIntermediaAutoResiduo = new ArrayList<Amortizaciones>();
					tablaIntermediaAutoResiduo.addAll(recibosListAutoResiduo);

					if(!tablaIntermediaAutoResiduo.isEmpty()){
						for (Amortizaciones element : tablaIntermediaAutoResiduo) {
							
							Amortizaciones pagoBean = new Amortizaciones();
							controlRecibosAuto++;
							
							pagoBean.setId(new AmortizacionesId());
							pagoBean.getId().setNumeroRecibo(new Long(controlRecibosAuto));
							pagoBean.getId().setOperaciones((element.getId().getOperaciones()));
							pagoBean.getId().setIdOPer(element.getIdOper());
							pagoBean.setInsoluto(element.getInsoluto());
							pagoBean.setAmortizacion(element.getAmortizacion());
							pagoBean.setInteres(element.getInteres());
							pagoBean.setIva(element.getIva());
							pagoBean.setExtra(element.getExtra());
							pagoBean.setFechaFin(null);
							pagoBean.setFechaInicio(null);
							pagoBean.setCatStatusRecibo(element.getCatStatusRecibo());
							pagoBean.setCatTiposAmortizacion(element.getCatTiposAmortizacion());
							pagoBean.setProvision(element.getProvision());
							pagoBean.setComisionApertura(element.getComisionApertura());
							pagoBean.setComisionCedida(element.getComisionCedida());
							tablaFinalAuto.add(controlRecibosAutoMemoria,pagoBean);
							controlRecibosAutoMemoria++;
						}
					}
					
					boolean seguroContadoActivo = false;
					boolean seguroExternoNoFinanciadoActivo = false;
					boolean seguroExternoSiFinanciadoActivo = false;
					boolean seguroGratisActivo = false;
					
					ResidenciaMovtosCotizacion residenciaMovtosCotizacionExernoNoFinanciado = (ResidenciaMovtosCotizacion) findUniqueByProperties(ResidenciaMovtosCotizacion.class, "id.catOpcionesAccesorios.idOpcionAccesorio = "+AccesoriosFinanciados.SEGURO_ESPECIAL.getIdAcc()+"  and catFormaLiquidacion.idFormaLiquidacion = 2  and id.cotizaciones.idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
					ResidenciaMovtosCotizacion residenciaMovtosCotizacionExernoSiFinanciado = (ResidenciaMovtosCotizacion) findUniqueByProperties(ResidenciaMovtosCotizacion.class, "id.catOpcionesAccesorios.idOpcionAccesorio = "+AccesoriosFinanciados.SEGURO_ESPECIAL.getIdAcc()+"  and catFormaLiquidacion.idFormaLiquidacion = 1  and id.cotizaciones.idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());

					ResidenciaMovtosCotizacion residenciaMovtosCotizacionInterno = (ResidenciaMovtosCotizacion) findUniqueByProperties(ResidenciaMovtosCotizacion.class, "id.catOpcionesAccesorios.idOpcionAccesorio = "+AccesoriosFinanciados.SEGURO_AUTO.getIdAcc()+"  and catFormaLiquidacion.idFormaLiquidacion = 2  and id.cotizaciones.idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
					
					if(residenciaMovtosCotizacionExernoNoFinanciado != null ) {
						seguroExternoNoFinanciadoActivo = true;
					}
					if(residenciaMovtosCotizacionExernoSiFinanciado != null ) {
						seguroExternoSiFinanciadoActivo = true;
					}
					
					if(AperturaConstantes.SEGURO_GRATIS.equals(prospectoOperaciones.getSeguroGratis()) ) {
						seguroGratisActivo = true;
					}
					
					if(residenciaMovtosCotizacionInterno != null) {
						seguroContadoActivo = true;
					}
					
					
					//FmatftMensualidadNivelada fmatftMensualidadNivelada = (FmatftMensualidadNivelada) findUniqueByProperties(FmatftMensualidadNivelada.class, "prospectoOperaciones.idProsOper = ? ",operaciones.getProspectoOperaciones().getIdProsOper());
					
					//exentar los primeros 12 meses de tabla de auto
					if(seguroContadoActivo == true || seguroExternoNoFinanciadoActivo == true  || seguroGratisActivo== true || seguroExternoSiFinanciadoActivo == true){
//						if(!tablaFinalAuto.isEmpty()){
//							for (Amortizaciones pagoBean : tablaFinalAuto) {
//								if(pagoBean.getId().getNumeroRecibo().intValue() == 1 || pagoBean.getId().getNumeroRecibo().intValue() == 2 ||pagoBean.getId().getNumeroRecibo().intValue() == 3 ||pagoBean.getId().getNumeroRecibo().intValue() == 4 ||pagoBean.getId().getNumeroRecibo().intValue() == 5 ||pagoBean.getId().getNumeroRecibo().intValue() == 6 ||
//										pagoBean.getId().getNumeroRecibo().intValue() == 7 ||pagoBean.getId().getNumeroRecibo().intValue() == 8 ||pagoBean.getId().getNumeroRecibo().intValue() == 9 ||pagoBean.getId().getNumeroRecibo().intValue() == 10 ||pagoBean.getId().getNumeroRecibo().intValue() == 11 ||pagoBean.getId().getNumeroRecibo().intValue() == 12){
//									pagoBean.setAmortizacion(0.0);
//									pagoBean.setExtra(0.0);
//									//pagoBean.setFin(element.getFin());
//									//pagoBean.setInit(element.getInit());
//									pagoBean.setInsoluto(0.0);
//									pagoBean.setInteres(0.0);
//									//pagoBean.setInx(controlRecibosAuto);
//									pagoBean.setIva(0.0);
//									//pagoBean.setMensual(0.0);
//								}
//							}
//						}
						
						if(seguroExternoNoFinanciadoActivo == true  || seguroGratisActivo== true || seguroExternoSiFinanciadoActivo == true ){
							fmatftMensualidadNivelada.setModoAutomaticoAuto(SiafaConstantes.NO_ACTIVO);
							fmatftMensualidadNivelada.setModoAutomaticoVida(SiafaConstantes.ACTIVO);
							guardar(fmatftMensualidadNivelada);
						}else if(seguroContadoActivo == true){
							fmatftMensualidadNivelada.setModoAutomaticoAuto(SiafaConstantes.ACTIVO);
							fmatftMensualidadNivelada.setModoAutomaticoVida(SiafaConstantes.ACTIVO);
							guardar(fmatftMensualidadNivelada);
						}
					}else {
						fmatftMensualidadNivelada.setModoAutomaticoAuto(SiafaConstantes.ACTIVO);
						fmatftMensualidadNivelada.setModoAutomaticoVida(SiafaConstantes.ACTIVO);
						guardar(fmatftMensualidadNivelada);
					}
					
					
					//limpia montos desde recibo 13 en seguros de auto subsecuentes
					if(!tablaFinalAuto.isEmpty()){
						for (Amortizaciones pagoBean : tablaFinalAuto) {
							if(pagoBean.getNumeroRecibo() >= 13){
								pagoBean.setAmortizacion(0.0);
								pagoBean.setExtra(0.0);
								pagoBean.setInsoluto(0.0);
								pagoBean.setInteres(0.0);
								pagoBean.setIva(0.0);
							}
						}
					}
					
					System.out.println("tabla base......................................");
					
					Long conteoEjecucion = SiafaConstantes.CERO_LONG;
					List<FmatFtAmortizaMensualidadNivelada> ultimoRegistroConteoEjecucionLista = (List<FmatFtAmortizaMensualidadNivelada>)findByProperties(FmatFtAmortizaMensualidadNivelada.class, "operaciones.idOper = ? order by idAmortizaMensualidadNivelada desc",datosOperacion.getIdOper());
					if(!ultimoRegistroConteoEjecucionLista.isEmpty()) {
						for (FmatFtAmortizaMensualidadNivelada element : ultimoRegistroConteoEjecucionLista) {
								if(element.getConteoEjecucion() != null){
									conteoEjecucion = element.getConteoEjecucion();
									break;
							}
						}
					}
					
					conteoEjecucion++;
					
					for (Amortizaciones element : recibosList) {
						System.out.println(""+element.getId().getNumeroRecibo()+" : "+Parser.round2(element.getInsoluto())+" : "+Parser.round2(element.getAmortizacion())+" : "+Parser.round2(element.getInteres())+" : "+Parser.round2(element.getIva())+" : "+Parser.round2(element.getExtra())+" : "+Parser.round2(element.getAmortizacion()+Parser.round2(element.getInteres()+Parser.round2(element.getIva()+Parser.round2(element.getExtra())))));

						FmatFtAmortizaMensualidadNivelada fmatFtAmortizaMensualidadNivelada = new FmatFtAmortizaMensualidadNivelada();
						fmatFtAmortizaMensualidadNivelada.setOperaciones(new Operaciones(operaciones.getIdOper()));
						fmatFtAmortizaMensualidadNivelada.setProspectoOperaciones(new ProspectoOperaciones(operaciones.getProspectoOperaciones().getIdProsOper()));
						fmatFtAmortizaMensualidadNivelada.setNumeroRecibo(element.getNumeroRecibo());
						fmatFtAmortizaMensualidadNivelada.setInsoluto(element.getInsoluto());
						fmatFtAmortizaMensualidadNivelada.setAmortizacion(element.getAmortizacion());
						fmatFtAmortizaMensualidadNivelada.setInteres(element.getInteres());
						fmatFtAmortizaMensualidadNivelada.setIva(element.getIva());
						fmatFtAmortizaMensualidadNivelada.setExtra(element.getExtra());
						
						if(element.getCatStatusRecibo() != null) {
							fmatFtAmortizaMensualidadNivelada.setCatStatusRecibo(new CatStatusRecibo(element.getCatStatusRecibo().getIdStatusRecibo()));
						}
						if(element.getCatTiposAmortizacion() != null) {
							fmatFtAmortizaMensualidadNivelada.setCatTiposAmortizacion(new CatTiposAmortizacion(element.getCatTiposAmortizacion().getIdTipoAmortizacion()));
						}
						fmatFtAmortizaMensualidadNivelada.setProvision(element.getProvision());
						fmatFtAmortizaMensualidadNivelada.setComisionApertura(element.getComisionApertura());
						fmatFtAmortizaMensualidadNivelada.setComisionCedida(element.getComisionCedida());
						
						fmatFtAmortizaMensualidadNivelada.setFmatfTCatAccesorioAmortiza(new FmatfTCatAccesorioAmortiza(AccesoriosAmortizacion.PRINCIPAL.getId()));
						fmatFtAmortizaMensualidadNivelada.setFmatFtCatProcesoMensNivelada(new FmatFtCatProcesoMensNivelada(ProcesosMensualidadNivelada.ORIGINACION.getId()));
						fmatFtAmortizaMensualidadNivelada.setConteoEjecucion(conteoEjecucion);
						
						amortizaMensualidadNivelada.add(fmatFtAmortizaMensualidadNivelada);
					}
					
					
					if(!recibosList.isEmpty()){
						for (Amortizaciones element : recibosList) {
							
							Amortizaciones pagoBean = new Amortizaciones();
							
							pagoBean.setId(new AmortizacionesId());
							pagoBean.getId().setNumeroRecibo(element.getNumeroRecibo());
							pagoBean.getId().setOperaciones((element.getId().getOperaciones()));
							pagoBean.getId().setIdOPer(element.getIdOper());
							pagoBean.setInsoluto(element.getInsoluto());
							pagoBean.setAmortizacion(element.getAmortizacion());
							pagoBean.setInteres(element.getInteres());
							pagoBean.setIva(element.getIva());
							pagoBean.setExtra(element.getExtra());
							pagoBean.setFechaFin(element.getFechaFin());
							pagoBean.setFechaInicio(element.getFechaInicio());
							pagoBean.setCatStatusRecibo(element.getCatStatusRecibo());
							pagoBean.setCatTiposAmortizacion(element.getCatTiposAmortizacion());
							pagoBean.setProvision(element.getProvision());
							pagoBean.setComisionApertura(element.getComisionApertura());
							pagoBean.setComisionCedida(element.getComisionCedida());
							tablaBaseClonada.add(pagoBean);
						}
					}
					
					
					System.out.println("tabla vida 12......................................");
					
					for (Amortizaciones element : tablaFinalVida) {
						System.out.println(""+element.getId().getNumeroRecibo()+" : "+Parser.round2(element.getInsoluto())+" : "+Parser.round2(element.getAmortizacion())+" : "+Parser.round2(element.getInteres())+" : "+Parser.round2(element.getIva())+" : "+Parser.round2(element.getExtra())+" : "+Parser.round2(element.getAmortizacion()+Parser.round2(element.getInteres()+Parser.round2(element.getIva()+Parser.round2(element.getExtra())))));
						
						FmatFtAmortizaMensualidadNivelada fmatFtAmortizaMensualidadNivelada = new FmatFtAmortizaMensualidadNivelada();
						fmatFtAmortizaMensualidadNivelada.setOperaciones(new Operaciones(operaciones.getIdOper()));
						fmatFtAmortizaMensualidadNivelada.setProspectoOperaciones(new ProspectoOperaciones(operaciones.getProspectoOperaciones().getIdProsOper()));
						fmatFtAmortizaMensualidadNivelada.setNumeroRecibo(element.getNumeroRecibo());
						fmatFtAmortizaMensualidadNivelada.setInsoluto(element.getInsoluto());
						fmatFtAmortizaMensualidadNivelada.setAmortizacion(element.getAmortizacion());
						fmatFtAmortizaMensualidadNivelada.setInteres(element.getInteres());
						fmatFtAmortizaMensualidadNivelada.setIva(element.getIva());
						fmatFtAmortizaMensualidadNivelada.setExtra(element.getExtra());
						
						if(element.getCatStatusRecibo() != null) {
							fmatFtAmortizaMensualidadNivelada.setCatStatusRecibo(new CatStatusRecibo(element.getCatStatusRecibo().getIdStatusRecibo()));
						}
						if(element.getCatTiposAmortizacion() != null) {
							fmatFtAmortizaMensualidadNivelada.setCatTiposAmortizacion(new CatTiposAmortizacion(element.getCatTiposAmortizacion().getIdTipoAmortizacion()));
						}
						fmatFtAmortizaMensualidadNivelada.setProvision(element.getProvision());
						fmatFtAmortizaMensualidadNivelada.setComisionApertura(element.getComisionApertura());
						fmatFtAmortizaMensualidadNivelada.setComisionCedida(element.getComisionCedida());
						
						fmatFtAmortizaMensualidadNivelada.setFmatfTCatAccesorioAmortiza(new FmatfTCatAccesorioAmortiza(AccesoriosAmortizacion.SEGURO_VIDA.getId()));
						fmatFtAmortizaMensualidadNivelada.setFmatFtCatProcesoMensNivelada(new FmatFtCatProcesoMensNivelada(ProcesosMensualidadNivelada.ORIGINACION.getId()));
						fmatFtAmortizaMensualidadNivelada.setConteoEjecucion(conteoEjecucion);
						
						amortizaMensualidadNivelada.add(fmatFtAmortizaMensualidadNivelada);
					}
					
					System.out.println("tabla auto 12......................................");
					
					for (Amortizaciones element : tablaFinalAuto) {
						System.out.println(""+element.getId().getNumeroRecibo()+" : "+Parser.round2(element.getInsoluto())+" : "+Parser.round2(element.getAmortizacion())+" : "+Parser.round2(element.getInteres())+" : "+Parser.round2(element.getIva())+" : "+Parser.round2(element.getExtra())+" : "+Parser.round2(element.getAmortizacion()+Parser.round2(element.getInteres()+Parser.round2(element.getIva()+Parser.round2(element.getExtra())))));
						
						FmatFtAmortizaMensualidadNivelada fmatFtAmortizaMensualidadNivelada = new FmatFtAmortizaMensualidadNivelada();
						fmatFtAmortizaMensualidadNivelada.setOperaciones(new Operaciones(operaciones.getIdOper()));
						fmatFtAmortizaMensualidadNivelada.setProspectoOperaciones(new ProspectoOperaciones(operaciones.getProspectoOperaciones().getIdProsOper()));
						fmatFtAmortizaMensualidadNivelada.setNumeroRecibo(element.getNumeroRecibo());
						fmatFtAmortizaMensualidadNivelada.setInsoluto(element.getInsoluto());
						fmatFtAmortizaMensualidadNivelada.setAmortizacion(element.getAmortizacion());
						fmatFtAmortizaMensualidadNivelada.setInteres(element.getInteres());
						fmatFtAmortizaMensualidadNivelada.setIva(element.getIva());
						fmatFtAmortizaMensualidadNivelada.setExtra(element.getExtra());
						
						if(element.getCatStatusRecibo() != null) {
							fmatFtAmortizaMensualidadNivelada.setCatStatusRecibo(new CatStatusRecibo(element.getCatStatusRecibo().getIdStatusRecibo()));
						}
						if(element.getCatTiposAmortizacion() != null) {
							fmatFtAmortizaMensualidadNivelada.setCatTiposAmortizacion(new CatTiposAmortizacion(element.getCatTiposAmortizacion().getIdTipoAmortizacion()));
						}
						fmatFtAmortizaMensualidadNivelada.setProvision(element.getProvision());
						fmatFtAmortizaMensualidadNivelada.setComisionApertura(element.getComisionApertura());
						fmatFtAmortizaMensualidadNivelada.setComisionCedida(element.getComisionCedida());

						fmatFtAmortizaMensualidadNivelada.setFmatfTCatAccesorioAmortiza(new FmatfTCatAccesorioAmortiza(AccesoriosAmortizacion.SEGURO_AUTO.getId()));
						fmatFtAmortizaMensualidadNivelada.setFmatFtCatProcesoMensNivelada(new FmatFtCatProcesoMensNivelada(ProcesosMensualidadNivelada.ORIGINACION.getId()));
						fmatFtAmortizaMensualidadNivelada.setConteoEjecucion(conteoEjecucion);

						amortizaMensualidadNivelada.add(fmatFtAmortizaMensualidadNivelada);
					}
					
					System.out.println("sumar tabla base con tabla vida......................................");
					
					//suma por recibo de tabla base contra tabla de vida
					for (Amortizaciones element : recibosList) {
						for (Amortizaciones elementVida : tablaFinalVida) {
							if(element.getId().getNumeroRecibo().equals(elementVida.getId().getNumeroRecibo())){
								if(element.getId().getNumeroRecibo() <= 12L) {
									element.setAmortizacion((element.getAmortizacion())+elementVida.getAmortizacion());
									element.setExtra((element.getExtra()+elementVida.getExtra()));
									element.setInsoluto((element.getInsoluto()+elementVida.getInsoluto()));
									element.setInteres((element.getInteres()+elementVida.getInteres()));
									element.setIva((element.getIva()+elementVida.getIva()));
								}
							}
						}
					}
			
					System.out.println("sumar tabla base con tabla auto......................................");

					
					//suma por recibo de tabla base contra tabla de auto
					for (Amortizaciones element : recibosList) {
						for (Amortizaciones elementAuto : tablaFinalAuto) {
							if(element.getId().getNumeroRecibo().equals(elementAuto.getId().getNumeroRecibo())){
								if(element.getId().getNumeroRecibo() <= 12L) {
									element.setAmortizacion((element.getAmortizacion())+elementAuto.getAmortizacion());
									element.setExtra((element.getExtra()+elementAuto.getExtra()));
									element.setInsoluto((element.getInsoluto()+elementAuto.getInsoluto()));
									element.setInteres((element.getInteres()+elementAuto.getInteres()));
									element.setIva((element.getIva()+elementAuto.getIva()));
								}
							}
						}
					}
					
					
					System.out.println("tabla FINAL sumada");
					
					for (Amortizaciones element : recibosList) {
						System.out.println(""+element.getId().getNumeroRecibo()+" : "+(element.getInsoluto())+" : "+(element.getAmortizacion())+" : "+(element.getInteres())+" : "+(element.getIva())+" : "+Parser.round2(element.getExtra())+" : "+(element.getAmortizacion()+(element.getInteres()+(element.getIva()+(element.getExtra())))));
						for (FmatFtAmortizaMensualidadNivelada element_dos : amortizaMensualidadNivelada) {
							if(element_dos.getNumeroRecibo().equals(element.getNumeroRecibo())) {
								element_dos.setFechaInicio(element.getFechaInicio());
								element_dos.setFechaFinal(element.getFechaFin());
								
							}
						}
					}
					
					System.out.println("tabla nivelada amortizada");

					
//					for (FmatFtAmortizaMensualidadNivelada element : amortizaMensualidadNivelada) {
//						System.out.println("fecha_inicio: "+element.getFechaInicio()+" fecha_final: "+element.getFechaFinal()+" > "+element.getNumeroRecibo()+" : "+(element.getInsoluto())+" : "+(element.getAmortizacion())+" : "+(element.getInteres())+" : "+(element.getIva())+" : "+" : "+(element.getAmortizacion()+(element.getInteres()+(element.getIva()))));
//					}
						
					if(!amortizaMensualidadNivelada.isEmpty()) {
						for (FmatFtAmortizaMensualidadNivelada element : amortizaMensualidadNivelada) {
								guardar(element);
						}
					}
					
					System.out.println("final");
					
				}else{
					
					recibosList = super.generarTablaAmortizacion(datosOperacion.getIdOper(), reciboInicial, fechaInicio, mensualidad, datosOperacion.getTasaInteres(), datosOperacion.getTasaIva(), insoluto, extraordinarios);
					
					System.out.println("final");
				
				}
				
				List<FmatfTAmortizacionesDetalle> detalleList = new ArrayList<FmatfTAmortizacionesDetalle>();
				
				if(TipoPolizaCotizador.ANUAL_NIVELADO.getId().equals(prospectoOperaciones.getFmatfTCatTipoPoliza().getIdTipoPoliza())){
					
					List<FmatfTAmortizacionesDetalle> detalleListPrincipal = amortizacionProporcionesManejador.generarDetalleTablaAmortizacion(datosOperacion, tablaBaseClonada,TipoAmortizacionDetalle.PRINCIPAL_NIVELADA_TABLA.getId());
					List<FmatfTAmortizacionesDetalle> detalleListVida = amortizacionProporcionesManejador.generarDetalleTablaAmortizacion(datosOperacion, tablaFinalVida,TipoAmortizacionDetalle.VIDA_NIVELADA_TABLA.getId());
					List<FmatfTAmortizacionesDetalle> detalleListAuto = amortizacionProporcionesManejador.generarDetalleTablaAmortizacion(datosOperacion, tablaFinalAuto,TipoAmortizacionDetalle.AUTO_NIVELADA_TABLA.getId());
					
					
					if(!detalleListPrincipal.isEmpty()) {
						if(!detalleListVida.isEmpty()) {
							for (FmatfTAmortizacionesDetalle element : detalleListPrincipal) {
								for (FmatfTAmortizacionesDetalle elementVida : detalleListVida) {
									if(element.getId().getNumeroRecibo().equals(elementVida.getId().getNumeroRecibo())) {
										if(element.getId().getIdAccesorio().equals(elementVida.getId().getIdAccesorio())) {
											element.setCapital( element.getCapital() + elementVida.getCapital() );
											element.setInsoluto( element.getInsoluto() + elementVida.getInsoluto() );
											element.setInteres( element.getInteres() + elementVida.getInteres() );
											element.setIva(element.getIva() + elementVida.getIva() );
											element.setExtraordinario( element.getExtraordinario() + elementVida.getExtraordinario() );
										}
									}
								}
							}
						}
					}
					
					if(!detalleListPrincipal.isEmpty()) {
						if(!detalleListAuto.isEmpty()) {
							for (FmatfTAmortizacionesDetalle element : detalleListPrincipal) {
								for (FmatfTAmortizacionesDetalle elementAuto : detalleListAuto) {
									if(element.getId().getNumeroRecibo().equals(elementAuto.getId().getNumeroRecibo())) {
										if(element.getId().getIdAccesorio().equals(elementAuto.getId().getIdAccesorio())) {
											element.setCapital( element.getCapital() + elementAuto.getCapital() );
											element.setInsoluto( element.getInsoluto() + elementAuto.getInsoluto() );
											element.setInteres( element.getInteres() + elementAuto.getInteres() );
											element.setIva(element.getIva() + elementAuto.getIva() );
											element.setExtraordinario( element.getExtraordinario() + elementAuto.getExtraordinario() );
										}
									}
								}
							}
						}
					}
					
					System.out.println("vida");

					for (FmatfTAmortizacionesDetalle element : detalleListVida) {
						System.out.println(""+element.getId().getNumeroRecibo()+" : "+element.getId().getIdAccesorio()+" : "+Parser.round2(element.getInsoluto())+" : "+Parser.round2(element.getCapital())+" : "+Parser.round2(element.getInteres())+" : "+Parser.round2(element.getIva())+" : "+Parser.round2(element.getExtraordinario())+" : "+Parser.round2(element.getCapital()+Parser.round2(element.getInteres()+Parser.round2(element.getIva()+Parser.round2(element.getExtraordinario())))));
					}
					System.out.println("auto");
					
					for (FmatfTAmortizacionesDetalle element : detalleListAuto) {
						System.out.println(""+element.getId().getNumeroRecibo()+" : "+element.getId().getIdAccesorio()+" : "+Parser.round2(element.getInsoluto())+" : "+Parser.round2(element.getCapital())+" : "+Parser.round2(element.getInteres())+" : "+Parser.round2(element.getIva())+" : "+Parser.round2(element.getExtraordinario())+" : "+Parser.round2(element.getCapital()+Parser.round2(element.getInteres()+Parser.round2(element.getIva()+Parser.round2(element.getExtraordinario())))));
					}
					System.out.println("principal");
					
					for (FmatfTAmortizacionesDetalle element : detalleListPrincipal) {
						System.out.println(""+element.getId().getNumeroRecibo()+" : "+element.getId().getIdAccesorio()+" : "+Parser.round2(element.getInsoluto())+" : "+Parser.round2(element.getCapital())+" : "+Parser.round2(element.getInteres())+" : "+Parser.round2(element.getIva())+" : "+Parser.round2(element.getExtraordinario())+" : "+Parser.round2(element.getCapital()+Parser.round2(element.getInteres()+Parser.round2(element.getIva()+Parser.round2(element.getExtraordinario())))));
					}
					
					detalleList = detalleListPrincipal;
					System.out.println("fin");
				}else {
					detalleList = amortizacionProporcionesManejador.generarDetalleTablaAmortizacion(datosOperacion, recibosList,TipoAmortizacionDetalle.NORMAL_TABLA.getId());
				}
				
				
				List<FmatfTRelAmortizaSeguro> lstRelAmorSeg = (List<FmatfTRelAmortizaSeguro>) findByProperties(FmatfTRelAmortizaSeguro.class, "id.idOper = ? and id.numeroRecibo = ? ", datosOperacion.getIdOper(), reciboInicial);
				
				for (Amortizaciones amortizaciones : recibosList) {	
					
					if(!lstRelAmorSeg.isEmpty()){
						if(amortizaciones.getId().getNumeroRecibo().equals(lstRelAmorSeg.get(0).getId().getNumeroRecibo())){
							fusionar(amortizaciones);
						}else{
							insertar(amortizaciones);							
						}
					}else{
						insertar(amortizaciones);
					}

				}
				
				for (FmatfTAmortizacionesDetalle fmatfTAmortizacionesDetalle : detalleList) {
					
					if(!lstRelAmorSeg.isEmpty()){
						if(fmatfTAmortizacionesDetalle.getId().getNumeroRecibo().equals(lstRelAmorSeg.get(0).getId().getNumeroRecibo())){
							fusionar(fmatfTAmortizacionesDetalle);
						}else{
							insertar(fmatfTAmortizacionesDetalle);							
						}
					}else{
						insertar(fmatfTAmortizacionesDetalle);
					}
					
					//insertar(fmatfTAmortizacionesDetalle);
				}
				
			}
		} catch (ValidationException e) {	
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al guardar tabla de amortización");
		}
	}
	
	
	//REDUCCION_CUOTA
	@SuppressWarnings("unchecked")
	public void guardarTablasAmortizacionCuotaNivelada(SqlDatosOperacion datosOperacion, Long reciboInicial, Date fechaInicio, Long plazo, boolean valorInicial) throws FinanMadridException, ValidationException {
		log.debug("Generando tabla de amortización...");
		try {
			Double insoluto = 0.0;
			Operaciones operaciones =  (Operaciones) findUniqueByProperties(Operaciones.class, "idOper = ? ", datosOperacion.getIdOper());
			ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ",operaciones.getProspectoOperaciones().getIdProsOper());
			FmatFtRelReestructurados fmatFtRelReestructurados = (FmatFtRelReestructurados) findUniqueByProperties(FmatFtRelReestructurados.class, "prospectoOperaciones.idProsOper = ? ",operaciones.getProspectoOperaciones().getIdProsOper());
			
			Double mensualidadSeguroVidaResiduo = 0.0;
			Double mensualidadSeguroAutoResiduo = 0.0;

			Double mensualidadVidaCompleta = 0.0;
			Double mensualidadAutoCompleta = 0.0;
			
			Double montoRecibosSubsecuentes = 0.0;
			Double montoUnitarioVida = 0.0;
			Double montoUnitarioAuto = 0.0;
			Double montoReciboAutoIncompleto = 0.0;
			
			Double montoUnitarioVidaParaTablaIncompleta = 0.0;
			Double montoUnitarioAutoParaTablaIncompleta = 0.0;
			
			Map<Date,Double> extraordinariosDoceMesesVacio = new HashMap<Date, Double>();
							
			List<Amortizaciones> recibosListVidaIncompleta = new ArrayList<Amortizaciones>();
			List<Amortizaciones> recibosListVidaCompleta = new ArrayList<Amortizaciones>();
			
			List<Amortizaciones> recibosListAutoIncompleta = new ArrayList<Amortizaciones>();
			List<Amortizaciones> recibosListAutoCompleta = new ArrayList<Amortizaciones>();
			
			List<Amortizaciones> recibosListVidaResiduo = new ArrayList<Amortizaciones>();
			List<Amortizaciones> recibosListAutoResiduo = new ArrayList<Amortizaciones>();
			
			List<FmatFtAmortizaMensualidadNivelada> amortizaMensualidadNivelada = new ArrayList<FmatFtAmortizaMensualidadNivelada>();
			
			Double mensualidadNormal = 0.0;
			
			Date fechaEntradaLimiteInicioVidaCompletar = null;
			Date fechaEntradaLimiteFinalVidaCompletar = null;
			
			Date fechaEntradaLimiteInicioAutoCompletar = null;
			Date fechaEntradaLimiteFinalAutoCompletar = null;
			
			Double capitalVidaCobradoReciboCompletar = 0.0;
			Double capitalAutoCobradoReciboCompletar = 0.0;
		
			Double deudaVidaReciboIncompleta = 0.0;
			Double deudaAutoReciboIncompleta = 0.0;
			
			Long numeroRecibosPreviosVida12 = 0L;
			Long numeroRecibosPreviosAuto12 = 0L;
			Date fechaInicioReciboVidaCompletar = null;
			Date fechaInicioReciboAutoCompletar = null;
			
			Long plazoCarencia = 0L;
			//Double mensualidad = 0.0;
			List<Amortizaciones> recibosList = new ArrayList<Amortizaciones>();
			Double mensualidadBase =0.0;
			List<Amortizaciones> tablaBaseClonada = new ArrayList<Amortizaciones>();
			List<Amortizaciones> tablaFinalVida = new ArrayList<Amortizaciones>();
			List<Amortizaciones> tablaFinalAuto = new ArrayList<Amortizaciones>();
			
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", ConstantesSeguros.ANUALIDAD_RESIDUAL_NIVELADA);
			
			if(valorInicial == true){
				if(fmatFtRelReestructurados!=null){ 
					insoluto = fmatFtRelReestructurados.getImporteFinanciado();
				}else{ 
					insoluto = datosOperacion.getPrincipal() + datosOperacion.getSeguroVida() + datosOperacion.getSeguroAuto() + datosOperacion.getComisionApertura() + datosOperacion.getIvaComisionApertura();
				} 
				
			}else if(valorInicial == false){
				insoluto = datosOperacion.getPrincipal() + datosOperacion.getSeguroVida() + datosOperacion.getSeguroAuto() + datosOperacion.getComisionApertura() + datosOperacion.getIvaComisionApertura();
			}
			
			VwProsVehiculoCotizacion vwProsVehiculoCotizacion = 
				(VwProsVehiculoCotizacion) findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());
			Cotizaciones cotizaciones = 
				(Cotizaciones) findUniqueByProperties(Cotizaciones.class, "idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
			CatTarifas catTarifas = 
				(CatTarifas) findUniqueByProperties(CatTarifas.class, "cveTarifa = ? ", cotizaciones.getCondicionesTarifa().getCatTarifas().getCveTarifa());
			FmatfTRelCarenciaTarifa fmatfTRelCarenciaTarifa = 
				(FmatfTRelCarenciaTarifa) findUniqueByProperties(FmatfTRelCarenciaTarifa.class, "id.catTarifas.cveTarifa = ? ", catTarifas.getCveTarifa());
			List<DetCobros> detCobrosLista = (List<DetCobros>) findByProperties(DetCobros.class, "referencia = ? order by idDetCobro desc ",operaciones.getReferenciaUnica().trim());
			if(detCobrosLista.isEmpty()){
				
				if(fmatfTRelCarenciaTarifa!=null){
					
					Date fechaInicioCarencia = new Date();
					Date fechaFinCarencia = new Date();
					plazoCarencia =  fmatfTRelCarenciaTarifa.getId().getFmatfTCatCarenciaPlazo().getIdCarenciaPlazo();
					
					Date fechaFin = new Date();
					fechaInicio = Parser.obtenerFechaSumandoMes(fechaInicio,plazoCarencia);
					plazo = plazo - fmatfTRelCarenciaTarifa.getId().getFmatfTCatCarenciaPlazo().getIdCarenciaPlazo();
					
					long day = FechaUtil.obtenerDia(fechaInicio);
					if (day < 24) {
						fechaFin = FechaUtil.ultimoDiaMes(fechaInicio);
					} else {
						fechaFin = FechaUtil.sumarMeses(fechaInicio, 1);
						fechaFin = FechaUtil.ultimoDiaMes(fechaFin);
					}
					
//					System.out.println("PARAMETROS CALCULO COMISION:");
//					System.out.println("tasa: "+datosOperacion.getTasaInteres() +"IVA: "+datosOperacion.getTasaIva()+"insoluto: "+ insoluto+"fechaInicioCarencia: "+  fechaInicioCarencia+"fechaFin: "+ fechaFinCarencia);
					
					Double comisionIntPrimerRecibo  = super.calculaInteresRecibo1(datosOperacion.getTasaInteres(),datosOperacion.getTasaIva(),insoluto,true,
							fechaInicio,fechaFin);
					comisionIntPrimerRecibo = Parser.round2(comisionIntPrimerRecibo);
					
					Double ivaComisionPrimerRec = comisionIntPrimerRecibo*datosOperacion.getTasaIva();
					ivaComisionPrimerRec =Parser.round2(ivaComisionPrimerRec);
					
					Double comision = super.calculaInteresRecibo1(datosOperacion.getTasaInteres(),datosOperacion.getTasaIva(),insoluto,false,
							fechaInicio,fechaFin);
					comision=Parser.round2(comision);
					
					Double ivaComision = comision*datosOperacion.getTasaIva();
					ivaComision=Parser.round2(ivaComision);
					
					fechaInicioCarencia = Parser.obtenerFechaSumandoMes(fechaInicio,plazoCarencia*(-1l));
					fechaFinCarencia = Parser.obtenerFechaSumandoMes(fechaFin,plazoCarencia*(-1l));
					
					FmatfTComisionCarenciaMensualId id= new FmatfTComisionCarenciaMensualId(datosOperacion.getIdOper(),1);
					FmatfTComisionCarenciaMensual comision1 =new  FmatfTComisionCarenciaMensual(id,fechaInicioCarencia,fechaFinCarencia,comisionIntPrimerRecibo,ivaComisionPrimerRec);
					guardar(comision1);
					
//					System.out.println("Interes mensualidad : " +comision );
					
					for(int i=2; i<= plazoCarencia.intValue();i++){
						FmatfTComisionCarenciaMensualId idComMes= new FmatfTComisionCarenciaMensualId(datosOperacion.getIdOper(),i);
						fechaInicioCarencia =Parser.sumarRestarDiasFecha(fechaFinCarencia,1);
						fechaFinCarencia = Parser.obtenerUltimoDiaXmes(fechaInicioCarencia);
						
						FmatfTComisionCarenciaMensual comisionMes =new  FmatfTComisionCarenciaMensual(idComMes,fechaInicioCarencia,fechaFinCarencia,comision,ivaComision);
						guardar(comisionMes);
					}
				}				
			}
			
			
			
			insoluto = insoluto - (datosOperacion.getSeguroVida()==null?0.0:datosOperacion.getSeguroVida());
			insoluto = insoluto - (datosOperacion.getSeguroAuto()==null?0.0:datosOperacion.getSeguroAuto());
			
			if (Parser.redondear(insoluto) > 0) {
				
				
				//buscar ultima fecha_inicio pagada ordinaria vida y auto
				List<FmatfTAmortizacionesDetalle> ultimaFechaPagadaOrdinarioVidaList = (List<FmatfTAmortizacionesDetalle>) findByProperties(FmatfTAmortizacionesDetalle.class
						, "id.idOper = ? and id.idAccesorio in(3)  order by id.numeroRecibo desc ",datosOperacion.getIdOper());
				if(!ultimaFechaPagadaOrdinarioVidaList.isEmpty()) {
					for (FmatfTAmortizacionesDetalle element : ultimaFechaPagadaOrdinarioVidaList) {
						if(new Long(3L).equals(element.getId().getIdAccesorio())) {
							if((element.getInteres()==null?0.0:element.getInteres()) + (element.getIva()==null?0.0:element.getIva()) > 0 ) {
								fechaInicioReciboVidaCompletar = element.getFechaInicio();
								break; 
							}
						}
					}
				}
				List<FmatfTAmortizacionesDetalle> ultimaFechaPagadaOrdinarioAutoList = (List<FmatfTAmortizacionesDetalle>) findByProperties(FmatfTAmortizacionesDetalle.class
						, "id.idOper = ? and id.idAccesorio in(2)  order by id.numeroRecibo desc ",datosOperacion.getIdOper());
				if(!ultimaFechaPagadaOrdinarioAutoList.isEmpty()) {
					for (FmatfTAmortizacionesDetalle element : ultimaFechaPagadaOrdinarioAutoList) {
						if(new Long(2L).equals(element.getId().getIdAccesorio())) {
							if((element.getInteres()==null?0.0:element.getInteres()) + (element.getIva()==null?0.0:element.getIva()) > 0) {
								fechaInicioReciboAutoCompletar = element.getFechaInicio();
								break;
							}
						}
					}
				}
				
				//fechas de entrada que coincide con el historico de incrementos activos x rangos
				List<FmatFtNiveladaRangosCoberturas> fmatFtNiveladaRangosCoberturasList = (List<FmatFtNiveladaRangosCoberturas>) findByProperties(FmatFtNiveladaRangosCoberturas.class, "operaciones.idOper = ? order by reciboInicial asc ",datosOperacion.getIdOper());
				if(!fmatFtNiveladaRangosCoberturasList.isEmpty()) {
					for (FmatFtNiveladaRangosCoberturas element : fmatFtNiveladaRangosCoberturasList) {
						//fechaInicioReciboVidaCompletar es mayor a getFechaInicialRangoArranque y fechaInicioReciboVidaCompletar es menor a getFechaInicialRangoTermino
						
						if(fechaInicioReciboVidaCompletar != null) {
							if((fechaInicioReciboVidaCompletar.after(element.getFechaInicialRangoArranque()) && fechaInicioReciboVidaCompletar.before(element.getFechaInicialRangoTermino())) || (fechaInicioReciboVidaCompletar.equals(element.getFechaInicialRangoArranque())) || (fechaInicioReciboVidaCompletar.equals(element.getFechaInicialRangoTermino()))) {
								if("S".equals(element.getSeguroVidaActivo())) {
									fechaEntradaLimiteInicioVidaCompletar = element.getFechaInicialRangoArranque();
									fechaEntradaLimiteFinalVidaCompletar = element.getFechaInicialRangoTermino();
									montoUnitarioVidaParaTablaIncompleta =element.getMontoVida();
								}	
							}							
						}
						
						if(fechaInicioReciboAutoCompletar != null) {
							if((fechaInicioReciboAutoCompletar.after(element.getFechaInicialRangoArranque()) && fechaInicioReciboAutoCompletar.before(element.getFechaInicialRangoTermino())) || (fechaInicioReciboAutoCompletar.equals(element.getFechaInicialRangoArranque())) || (fechaInicioReciboAutoCompletar.equals(element.getFechaInicialRangoTermino()))) {
								if("S".equals(element.getSeguroAutoActivo())) {
									fechaEntradaLimiteInicioAutoCompletar = element.getFechaInicialRangoArranque();
									fechaEntradaLimiteFinalAutoCompletar = element.getFechaInicialRangoTermino();
									montoUnitarioAutoParaTablaIncompleta =element.getMontoAuto();
								}							
							}							
						}
					}
				}
				
				//mediante fechas de historico de incrementos activos determina cual es la deuda de la ultima tabla incompleta
				if(fechaEntradaLimiteInicioVidaCompletar!= null && fechaEntradaLimiteFinalVidaCompletar != null ) {
					List<FmatfTAmortizacionesDetalle> deudaIncompletaList = (List<FmatfTAmortizacionesDetalle>) findByProperties(FmatfTAmortizacionesDetalle.class, "id.idOper = ? and id.idAccesorio in(3) and fechaInicio between ? and ? order by id.numeroRecibo asc ",datosOperacion.getIdOper(),fechaEntradaLimiteInicioVidaCompletar,fechaEntradaLimiteFinalVidaCompletar);
					if(!deudaIncompletaList.isEmpty()) {
						for (FmatfTAmortizacionesDetalle element : deudaIncompletaList) {
							if(new Long(3L).equals(element.getId().getIdAccesorio())) {
								capitalVidaCobradoReciboCompletar = capitalVidaCobradoReciboCompletar + element.getCapital();	
								numeroRecibosPreviosVida12++;
								if(element.getInteres().equals(0.0) && element.getIva().equals(0.0)) {
									numeroRecibosPreviosVida12--;	
								}
							}
						}
					}
			    }
				if(fechaEntradaLimiteInicioAutoCompletar!= null && fechaEntradaLimiteFinalAutoCompletar != null ) {
					List<FmatfTAmortizacionesDetalle> deudaIncompletaList = (List<FmatfTAmortizacionesDetalle>) findByProperties(FmatfTAmortizacionesDetalle.class, "id.idOper = ? and id.idAccesorio in(2) and fechaInicio between ? and ? order by id.numeroRecibo asc ",datosOperacion.getIdOper(),fechaEntradaLimiteInicioAutoCompletar,fechaEntradaLimiteFinalAutoCompletar);
					if(!deudaIncompletaList.isEmpty()) {
						for (FmatfTAmortizacionesDetalle element : deudaIncompletaList) {
							if(new Long(2L).equals(element.getId().getIdAccesorio())) {
								capitalAutoCobradoReciboCompletar = capitalAutoCobradoReciboCompletar + element.getCapital();	
								numeroRecibosPreviosAuto12++;
								if(element.getInteres().equals(0.0) && element.getIva().equals(0.0)) {
									numeroRecibosPreviosAuto12--;	
								}
							}
						}
					}
			    }
				
				

				FmatftMensualidadNivelada fmatftMensualidadNivelada = (FmatftMensualidadNivelada) findUniqueByProperties(FmatftMensualidadNivelada.class, "prospectoOperaciones.idProsOper = ? ",operaciones.getProspectoOperaciones().getIdProsOper());
					if(fmatftMensualidadNivelada != null) {
						if(fmatftMensualidadNivelada.getMontoSubsecuentes() != null) {
							montoRecibosSubsecuentes = (fmatftMensualidadNivelada.getMontoSubsecuentes()==null?0.0:fmatftMensualidadNivelada.getMontoSubsecuentes());
							montoUnitarioVida =  (fmatftMensualidadNivelada.getMontoUnitarioVida()==null?0.0:fmatftMensualidadNivelada.getMontoUnitarioVida());
							montoUnitarioAuto =  (fmatftMensualidadNivelada.getMontoUnitarioAuto()==null?0.0:fmatftMensualidadNivelada.getMontoUnitarioAuto());
						}
				}
					
				
					Date   fechaInicioPrimerRecibo =null;
					List<FmatFtBitMensualidadNivelada> obtenerMensualidadesList = (List<FmatFtBitMensualidadNivelada>) findByProperties(FmatFtBitMensualidadNivelada.class, "prospectoOperaciones.idProsOper = ? order by idBitMensualidadNivelada desc ",prospectoOperaciones.getIdProsOper());
					if(!obtenerMensualidadesList.isEmpty()) {
						for (FmatFtBitMensualidadNivelada element : obtenerMensualidadesList) {
								//mensualidadNormal = element.getMensualidadNormalActual();
								fechaInicioPrimerRecibo = element.getFechaInicioPrimerAnio();
								break;	
						}
					}
				
				
					if(fechaInicio.after(fechaInicioPrimerRecibo)) {
						montoReciboAutoIncompleto = montoUnitarioAutoParaTablaIncompleta;
					}else if(fechaInicio.equals(fechaInicioPrimerRecibo)) {
						montoReciboAutoIncompleto = montoUnitarioAuto;
					}else if(fechaInicio.before(fechaInicioPrimerRecibo)) {
						montoReciboAutoIncompleto = montoUnitarioAuto;
					}
					capitalVidaCobradoReciboCompletar = Parser.round2(capitalVidaCobradoReciboCompletar);
					deudaVidaReciboIncompleta = 	montoUnitarioVidaParaTablaIncompleta - capitalVidaCobradoReciboCompletar;
					deudaVidaReciboIncompleta = Parser.round2(deudaVidaReciboIncompleta);
					deudaAutoReciboIncompleta = 	montoReciboAutoIncompleto - capitalAutoCobradoReciboCompletar;
					deudaAutoReciboIncompleta = Parser.round2(deudaAutoReciboIncompleta);
					
				
				
				Map<Date,Double> extraordinarios = consultasAmortizacionesManejador.obtenerPagosExtraordinadios(datosOperacion.getIdOper(), fechaInicio);						
				Double varianza = 0.0;
				
				
				if(valorInicial == true){
					if(fmatFtRelReestructurados!=null){ 
						varianza = mensualidadManejador.calcularVarianzaReestructura(fechaInicio, plazo, datosOperacion.getTasaInteres(), datosOperacion.getTasaIva(), extraordinarios );
					}else{ 
						varianza = mensualidadManejador.calcularVarianza(fechaInicio, plazo, datosOperacion.getTasaInteres(), datosOperacion.getTasaIva(), extraordinarios );
					} 
				
				}else if(valorInicial == false){
					varianza = mensualidadManejador.calcularVarianza(fechaInicio, plazo, datosOperacion.getTasaInteres(), datosOperacion.getTasaIva(), extraordinarios );
				}
				
				if(TipoPolizaCotizador.ANUAL_NIVELADO.getId().equals(prospectoOperaciones.getFmatfTCatTipoPoliza().getIdTipoPoliza())){
						
						if(insoluto > 0.0){
							insoluto = Parser.round2(insoluto);
						}
						
						if (Parser.redondear(insoluto) > 0) {
							mensualidadBase = mensualidadManejador.calcularMensualidad(insoluto, plazo, datosOperacion.getTasaInteres(), datosOperacion.getTasaIva(), varianza,plazoCarencia,0.0);	
							mensualidadBase = (mensualidadBase==1?0.0:mensualidadBase);
						}
						
				}else{
					
//						mensualidad = mensualidadManejador.calcularMensualidad(insoluto, plazo, datosOperacion.getTasaInteres()
//							, datosOperacion.getTasaIva(), varianza,plazoCarencia,0.0);	
				}
				
				
				
				if(TipoPolizaCotizador.ANUAL_NIVELADO.getId().equals(prospectoOperaciones.getFmatfTCatTipoPoliza().getIdTipoPoliza())){
					
					if (Parser.redondear(insoluto) > 0) {
					
						recibosList = super.generarTablaAmortizacion(datosOperacion.getIdOper(), reciboInicial, fechaInicio, mensualidadBase, datosOperacion.getTasaInteres(), datosOperacion.getTasaIva(), insoluto, extraordinarios);
						mensualidadNormal = mensualidadBase;

						//SE AGREGA FUNCIONALIDAD PARA OBTENER EL PLAZO DE LAS NUEVAS TABLAS 
						Long tamanioTablaPrincipal = 0L;
						tamanioTablaPrincipal = Long.valueOf(recibosList.size());
						//Long plazo = tamanioTablaPrincipal;
						
						Double mensualidadVidaIncompleta = 0.0;
						Long   tamanioTablaVidaIncompleta = ConstantesSeguros.TAMANIO_TABLA_ANUAL_NIVELADO - numeroRecibosPreviosVida12;
						Double mensualidadAutoIncompleta = 0.0;
						Long   tamanioTablaAutoIncompleta = ConstantesSeguros.TAMANIO_TABLA_ANUAL_NIVELADO - numeroRecibosPreviosAuto12;
						
						Long restaVida = 0L;
						Long restaAuto = 0L;
						Long divisionVida = 0L;
						Long divisionAuto = 0L;
						Long sumaVida = 0L;
						Long sumaAuto = 0L;
						Long multiVida = 0L;
						Long multiAuto = 0L;
						
						Long numerotablasCompletasVida = 0L;
						Long numerotablasCompletasAuto = 0L;
						Long numeroRecibosResidualVida = 0L;
						Long numeroRecibosResidualAuto = 0L;
						
						
						restaVida =  tamanioTablaPrincipal - tamanioTablaVidaIncompleta;
						if(restaVida < 12) {
							
							numerotablasCompletasVida = 0L;
							numeroRecibosResidualVida = restaVida;
						}else {
							
							divisionVida = restaVida / 12L;
							multiVida = divisionVida *12L;
							
							sumaVida = tamanioTablaVidaIncompleta + multiVida;
							numerotablasCompletasVida = multiVida;
							numerotablasCompletasVida =  numerotablasCompletasVida / 12L;
							numeroRecibosResidualVida = tamanioTablaPrincipal - sumaVida;
						}
						
						
						restaAuto =  tamanioTablaPrincipal - tamanioTablaAutoIncompleta;
						if(restaAuto < 12) {
							
							numerotablasCompletasAuto = 0L;
							numeroRecibosResidualAuto = restaAuto;
						}else {
							
							divisionAuto = restaAuto / 12L;
							multiAuto = divisionAuto *12L;
							
							sumaAuto = tamanioTablaAutoIncompleta + multiAuto;
							numerotablasCompletasAuto = multiAuto;
							numerotablasCompletasAuto = numerotablasCompletasAuto / 12L;
							numeroRecibosResidualAuto = tamanioTablaPrincipal - sumaAuto;
						}
						
						if(tamanioTablaPrincipal < tamanioTablaVidaIncompleta) {
							tamanioTablaVidaIncompleta = tamanioTablaPrincipal;
						}
						
						if(tamanioTablaPrincipal < tamanioTablaAutoIncompleta) {
							tamanioTablaAutoIncompleta = tamanioTablaPrincipal;
						}
						
						//mensualidad y tabla incompleta
						if(deudaVidaReciboIncompleta > 0.0){
							if(tamanioTablaVidaIncompleta > 0){
								mensualidadVidaIncompleta = mensualidadManejador.calcularMensualidad(deudaVidaReciboIncompleta, tamanioTablaVidaIncompleta, datosOperacion.getTasaInteres(),datosOperacion.getTasaIva(),0.0,SiafaConstantes.CERO_LONG,0.0);	
							}	
						}
						if(deudaVidaReciboIncompleta > 0.0) {
							recibosListVidaIncompleta = super.generarTablaAmortizacionDoceMeses(datosOperacion.getIdOper(), reciboInicial, fechaInicio, mensualidadVidaIncompleta, datosOperacion.getTasaInteres(), datosOperacion.getTasaIva()
									, deudaVidaReciboIncompleta, extraordinariosDoceMesesVacio);
						}
						if(deudaAutoReciboIncompleta > 0.0){
							if(tamanioTablaAutoIncompleta > 0){
								mensualidadAutoIncompleta = mensualidadManejador.calcularMensualidad(deudaAutoReciboIncompleta, tamanioTablaAutoIncompleta, datosOperacion.getTasaInteres(),datosOperacion.getTasaIva(),0.0,SiafaConstantes.CERO_LONG,0.0);	
							}	
						}
						if(deudaAutoReciboIncompleta > 0.0) {
							recibosListAutoIncompleta = super.generarTablaAmortizacionDoceMeses(datosOperacion.getIdOper(), reciboInicial, fechaInicio, mensualidadAutoIncompleta, datosOperacion.getTasaInteres(), datosOperacion.getTasaIva()
									, deudaAutoReciboIncompleta, extraordinariosDoceMesesVacio);
						}

						
						//mensualidad y tablas completas
						if(montoUnitarioVida > 0.0){
							mensualidadVidaCompleta = mensualidadManejador.calcularMensualidad(montoUnitarioVida, ConstantesSeguros.TAMANIO_TABLA_ANUAL_NIVELADO, datosOperacion.getTasaInteres(),datosOperacion.getTasaIva(),0.0,SiafaConstantes.CERO_LONG,0.0);	
						}
						
						if(numerotablasCompletasVida > SiafaConstantes.CERO_LONG ) {
							if(montoUnitarioVida > 0.0) {
								recibosListVidaCompleta = super.generarTablaAmortizacionDoceMeses(datosOperacion.getIdOper(), reciboInicial, fechaInicio, mensualidadVidaCompleta, datosOperacion.getTasaInteres(), datosOperacion.getTasaIva()
										, montoUnitarioVida, extraordinariosDoceMesesVacio);
							}							
						}
						if(montoRecibosSubsecuentes > 0.0){
							mensualidadAutoCompleta = mensualidadManejador.calcularMensualidad(montoRecibosSubsecuentes, ConstantesSeguros.TAMANIO_TABLA_ANUAL_NIVELADO, datosOperacion.getTasaInteres(),datosOperacion.getTasaIva(),0.0,SiafaConstantes.CERO_LONG,0.0);	
						}
						if(numerotablasCompletasAuto > SiafaConstantes.CERO_LONG ) {
							if(montoRecibosSubsecuentes > 0.0) {
								recibosListAutoCompleta = super.generarTablaAmortizacionDoceMeses(datosOperacion.getIdOper(), reciboInicial, fechaInicio, mensualidadAutoCompleta, datosOperacion.getTasaInteres(), datosOperacion.getTasaIva()
										, montoRecibosSubsecuentes, extraordinariosDoceMesesVacio);
							}							
						}

						


						
						//mensualidad residual
						if(numeroRecibosResidualAuto >= 1 ||  numeroRecibosResidualVida >=1  ) {
							if(numeroRecibosResidualVida >= Parser.mkLong(catParametros.getValor()) ) {
								if(montoUnitarioVida > 0.0){
									if(numeroRecibosResidualVida > 0){
										mensualidadSeguroVidaResiduo = mensualidadManejador.calcularMensualidad(montoUnitarioVida, numeroRecibosResidualVida, datosOperacion.getTasaInteres()
												, datosOperacion.getTasaIva(), 0.0,SiafaConstantes.CERO_LONG,0.0);	
									}	
								}

							}else {
								if(montoUnitarioVida > 0.0){
									if(numeroRecibosResidualVida > 0){
										mensualidadSeguroVidaResiduo = mensualidadManejador.calcularMensualidad(0.0, numeroRecibosResidualVida, datosOperacion.getTasaInteres()
												, datosOperacion.getTasaIva(), 0.0,SiafaConstantes.CERO_LONG,0.0);	
										mensualidadSeguroVidaResiduo = (mensualidadSeguroVidaResiduo==1?0.0:mensualidadSeguroVidaResiduo);	
									}	
								}
							}
							
							if(numeroRecibosResidualAuto >= Parser.mkLong(catParametros.getValor()) ) {
								if(montoUnitarioAuto > 0.0){
									if(numeroRecibosResidualAuto > 0){
												mensualidadSeguroAutoResiduo = mensualidadManejador.calcularMensualidad(montoUnitarioAuto, numeroRecibosResidualAuto, datosOperacion.getTasaInteres()
														, datosOperacion.getTasaIva(), 0.0,SiafaConstantes.CERO_LONG,0.0);		
									}	
								}
							}else {
								if(montoUnitarioAuto > 0.0){
									if(numeroRecibosResidualAuto > 0){
										mensualidadSeguroAutoResiduo = mensualidadManejador.calcularMensualidad(0.0, numeroRecibosResidualAuto, datosOperacion.getTasaInteres()
												, datosOperacion.getTasaIva(), 0.0,SiafaConstantes.CERO_LONG,0.0);		
										mensualidadSeguroAutoResiduo = (mensualidadSeguroAutoResiduo==1?0.0:mensualidadSeguroAutoResiduo);
									}	
								}
							}
						}
						
						//tabla residual
						if(numeroRecibosResidualAuto >= 1 || numeroRecibosResidualVida >= 1 ) {
							if(numeroRecibosResidualVida >= Parser.mkLong(catParametros.getValor()) ) {
								if(mensualidadSeguroVidaResiduo > 0.0){
									recibosListVidaResiduo= super.generarTablaAmortizacionDoceMeses(datosOperacion.getIdOper(), reciboInicial, fechaInicio, mensualidadSeguroVidaResiduo, datosOperacion.getTasaInteres(), datosOperacion.getTasaIva()
											, montoUnitarioVida, extraordinariosDoceMesesVacio);
								}

							}else {
								if(mensualidadSeguroVidaResiduo > 0.0){
									recibosListVidaResiduo= super.generarTablaAmortizacionDoceMeses(datosOperacion.getIdOper(), reciboInicial, fechaInicio, mensualidadSeguroVidaResiduo, datosOperacion.getTasaInteres(), datosOperacion.getTasaIva()
											, 0.0, extraordinariosDoceMesesVacio);
								}

							}
							
							if(numeroRecibosResidualAuto >= Parser.mkLong(catParametros.getValor()) ) {

								if(mensualidadSeguroAutoResiduo > 0.0){
									recibosListAutoResiduo= super.generarTablaAmortizacionDoceMeses(datosOperacion.getIdOper(), reciboInicial, fechaInicio, mensualidadSeguroAutoResiduo, datosOperacion.getTasaInteres(), datosOperacion.getTasaIva()
											, montoUnitarioAuto, extraordinariosDoceMesesVacio);
								}
							}else {

								if(mensualidadSeguroAutoResiduo > 0.0){
									recibosListAutoResiduo= super.generarTablaAmortizacionDoceMeses(datosOperacion.getIdOper(), reciboInicial, fechaInicio, mensualidadSeguroAutoResiduo, datosOperacion.getTasaInteres(), datosOperacion.getTasaIva()
											, 0.0, extraordinariosDoceMesesVacio);
								}
							}
							
							
						}
						
						
						//tablas de vida
						List<Amortizaciones> tablaIntermediaVida12 = new ArrayList<Amortizaciones>();
						tablaIntermediaVida12.addAll(recibosListVidaIncompleta);
						
						int controlRecibosVida = reciboInicial.intValue()-1;
						int controlRecibosVidaMemoria = 0;
						
							for (Amortizaciones element : tablaIntermediaVida12) {
								
								Amortizaciones pagoBean = new Amortizaciones();
								controlRecibosVida++;
								
								pagoBean.setId(new AmortizacionesId());
								pagoBean.getId().setNumeroRecibo(new Long(controlRecibosVida));
								pagoBean.getId().setOperaciones((element.getId().getOperaciones()));
								pagoBean.getId().setIdOPer(element.getIdOper());
								pagoBean.setInsoluto(element.getInsoluto());
								pagoBean.setAmortizacion(element.getAmortizacion());
								pagoBean.setInteres(element.getInteres());
								pagoBean.setIva(element.getIva());
								pagoBean.setExtra(element.getExtra());
								pagoBean.setFechaFin(null);
								pagoBean.setFechaInicio(null);
								pagoBean.setCatStatusRecibo(element.getCatStatusRecibo());
								pagoBean.setCatTiposAmortizacion(element.getCatTiposAmortizacion());
								pagoBean.setProvision(element.getProvision());
								pagoBean.setComisionApertura(element.getComisionApertura());
								pagoBean.setComisionCedida(element.getComisionCedida());
								tablaFinalVida.add(controlRecibosVidaMemoria,pagoBean);
								controlRecibosVidaMemoria++;
							}
							
						List<Amortizaciones> tablaIntermediaVidaCompleta = new ArrayList<Amortizaciones>();
						tablaIntermediaVidaCompleta.addAll(recibosListVidaCompleta);
		
						if(!tablaIntermediaVidaCompleta.isEmpty()){
							for (int i = 0; i < numerotablasCompletasVida; i++) {
								for (Amortizaciones element : tablaIntermediaVidaCompleta) {
									
									Amortizaciones pagoBean = new Amortizaciones();
									controlRecibosVida++;
									
									pagoBean.setId(new AmortizacionesId());
									pagoBean.getId().setNumeroRecibo(new Long(controlRecibosVida));
									pagoBean.getId().setOperaciones((element.getId().getOperaciones()));
									pagoBean.getId().setIdOPer(element.getIdOper());
									pagoBean.setInsoluto(element.getInsoluto());
									pagoBean.setAmortizacion(element.getAmortizacion());
									pagoBean.setInteres(element.getInteres());
									pagoBean.setIva(element.getIva());
									pagoBean.setExtra(element.getExtra());
									pagoBean.setFechaFin(null);
									pagoBean.setFechaInicio(null);
									pagoBean.setCatStatusRecibo(element.getCatStatusRecibo());
									pagoBean.setCatTiposAmortizacion(element.getCatTiposAmortizacion());
									pagoBean.setProvision(element.getProvision());
									pagoBean.setComisionApertura(element.getComisionApertura());
									pagoBean.setComisionCedida(element.getComisionCedida());
									tablaFinalVida.add(controlRecibosVidaMemoria,pagoBean);
									controlRecibosVidaMemoria++;
								}
							}
						}
						
						List<Amortizaciones> tablaIntermediaVidaResiduo = new ArrayList<Amortizaciones>();
						tablaIntermediaVidaResiduo.addAll(recibosListVidaResiduo);
		
						if(!tablaIntermediaVidaResiduo.isEmpty()){
							for (Amortizaciones element : tablaIntermediaVidaResiduo) {
								
								Amortizaciones pagoBean = new Amortizaciones();
								controlRecibosVida++;
								
								pagoBean.setId(new AmortizacionesId());
								pagoBean.getId().setNumeroRecibo(new Long(controlRecibosVida));
								pagoBean.getId().setOperaciones((element.getId().getOperaciones()));
								pagoBean.getId().setIdOPer(element.getIdOper());
								pagoBean.setInsoluto(element.getInsoluto());
								pagoBean.setAmortizacion(element.getAmortizacion());
								pagoBean.setInteres(element.getInteres());
								pagoBean.setIva(element.getIva());
								pagoBean.setExtra(element.getExtra());
								pagoBean.setFechaFin(null);
								pagoBean.setFechaInicio(null);
								pagoBean.setCatStatusRecibo(element.getCatStatusRecibo());
								pagoBean.setCatTiposAmortizacion(element.getCatTiposAmortizacion());
								pagoBean.setProvision(element.getProvision());
								pagoBean.setComisionApertura(element.getComisionApertura());
								pagoBean.setComisionCedida(element.getComisionCedida());
								tablaFinalVida.add(controlRecibosVidaMemoria,pagoBean);
								controlRecibosVidaMemoria++;
							}
						}
						
						
						
						Date fechaInicioVida = recibosList.get(0).getFechaInicio();
						Date fechaFinalVida = null;
						
						for (Amortizaciones element : tablaFinalVida) {
							
							fechaInicioVida = recorrrerFechasContingencia(operaciones.getIdOper(), fechaInicioVida);
							fechaFinalVida = mensualidadManejador.obtenerFechaFin(fechaInicioVida);
							
							element.setFechaInicio(fechaInicioVida);
							element.setFechaFin(fechaFinalVida);
							
							fechaInicioVida = FechaUtil.sumarDias(fechaFinalVida, 1);
							fechaInicioVida = recorrrerFechasContingencia(operaciones.getIdOper(), fechaInicioVida);
							fechaFinalVida = FechaUtil.ultimoDiaMes(fechaInicioVida);
						}
						
						
						List<FmatFtNiveladaRangosCoberturas> fmatFtNiveladaRangosCoberturasInactivosVidaList = (List<FmatFtNiveladaRangosCoberturas>) findByProperties(FmatFtNiveladaRangosCoberturas.class, "operaciones.idOper = ? and seguroVidaActivo = 'N' order by reciboInicial asc ",datosOperacion.getIdOper());
						if(!fmatFtNiveladaRangosCoberturasInactivosVidaList.isEmpty()) {
							for (FmatFtNiveladaRangosCoberturas element : fmatFtNiveladaRangosCoberturasInactivosVidaList) {
								
								for (Amortizaciones elementVida : tablaFinalVida) {
									if((elementVida.getFechaInicio().after(element.getFechaInicialRangoArranque()) && elementVida.getFechaInicio().before(element.getFechaInicialRangoTermino())) || (elementVida.getFechaInicio().equals(element.getFechaInicialRangoArranque())) || (elementVida.getFechaInicio().equals(element.getFechaInicialRangoTermino()))) {
										
										elementVida.setInsoluto(0.0);
										elementVida.setAmortizacion(0.0);
										elementVida.setInteres(0.0);
										elementVida.setIva(0.0);
										elementVida.setExtra(0.0);
										
									}
								}
							}
						}
						
						
						//tablas de auto
						List<Amortizaciones> tablaIntermediaAuto12 = new ArrayList<Amortizaciones>();
						tablaIntermediaAuto12.addAll(recibosListAutoIncompleta);
						
						int controlRecibosAuto = reciboInicial.intValue()-1;
						int controlRecibosAutoMemoria = 0;
						
							for (Amortizaciones element : tablaIntermediaAuto12) {
								
								Amortizaciones pagoBean = new Amortizaciones();
								controlRecibosAuto++;
								
								pagoBean.setId(new AmortizacionesId());
								pagoBean.getId().setNumeroRecibo(new Long(controlRecibosAuto));
								pagoBean.getId().setOperaciones((element.getId().getOperaciones()));
								pagoBean.getId().setIdOPer(element.getIdOper());
								pagoBean.setInsoluto(element.getInsoluto());
								pagoBean.setAmortizacion(element.getAmortizacion());
								pagoBean.setInteres(element.getInteres());
								pagoBean.setIva(element.getIva());
								pagoBean.setExtra(element.getExtra());
								pagoBean.setFechaFin(null);
								pagoBean.setFechaInicio(null);
								pagoBean.setCatStatusRecibo(element.getCatStatusRecibo());
								pagoBean.setCatTiposAmortizacion(element.getCatTiposAmortizacion());
								pagoBean.setProvision(element.getProvision());
								pagoBean.setComisionApertura(element.getComisionApertura());
								pagoBean.setComisionCedida(element.getComisionCedida());
								tablaFinalAuto.add(controlRecibosAutoMemoria,pagoBean);
								controlRecibosAutoMemoria++;
							}
							
							List<Amortizaciones> tablaIntermediaAutoCompleta = new ArrayList<Amortizaciones>();
							tablaIntermediaAutoCompleta.addAll(recibosListAutoCompleta);
			
							if(!tablaIntermediaAutoCompleta.isEmpty()){
								for (int i = 0; i < numerotablasCompletasAuto; i++) {
									for (Amortizaciones element : tablaIntermediaAutoCompleta) {
										
										Amortizaciones pagoBean = new Amortizaciones();
										controlRecibosAuto++;
										
										pagoBean.setId(new AmortizacionesId());
										pagoBean.getId().setNumeroRecibo(new Long(controlRecibosAuto));
										pagoBean.getId().setOperaciones((element.getId().getOperaciones()));
										pagoBean.getId().setIdOPer(element.getIdOper());
										pagoBean.setInsoluto(element.getInsoluto());
										pagoBean.setAmortizacion(element.getAmortizacion());
										pagoBean.setInteres(element.getInteres());
										pagoBean.setIva(element.getIva());
										pagoBean.setExtra(element.getExtra());
										pagoBean.setFechaFin(null);
										pagoBean.setFechaInicio(null);
										pagoBean.setCatStatusRecibo(element.getCatStatusRecibo());
										pagoBean.setCatTiposAmortizacion(element.getCatTiposAmortizacion());
										pagoBean.setProvision(element.getProvision());
										pagoBean.setComisionApertura(element.getComisionApertura());
										pagoBean.setComisionCedida(element.getComisionCedida());
										tablaFinalAuto.add(controlRecibosAutoMemoria,pagoBean);
										controlRecibosAutoMemoria++;
									}
								}
							}
							
							List<Amortizaciones> tablaIntermediaAutoResiduo = new ArrayList<Amortizaciones>();
							tablaIntermediaAutoResiduo.addAll(recibosListAutoResiduo);
			
							if(!tablaIntermediaAutoResiduo.isEmpty()){
								for (Amortizaciones element : tablaIntermediaAutoResiduo) {
									
									Amortizaciones pagoBean = new Amortizaciones();
									controlRecibosAuto++;
									
									pagoBean.setId(new AmortizacionesId());
									pagoBean.getId().setNumeroRecibo(new Long(controlRecibosAuto));
									pagoBean.getId().setOperaciones((element.getId().getOperaciones()));
									pagoBean.getId().setIdOPer(element.getIdOper());
									pagoBean.setInsoluto(element.getInsoluto());
									pagoBean.setAmortizacion(element.getAmortizacion());
									pagoBean.setInteres(element.getInteres());
									pagoBean.setIva(element.getIva());
									pagoBean.setExtra(element.getExtra());
									pagoBean.setFechaFin(null);
									pagoBean.setFechaInicio(null);
									pagoBean.setCatStatusRecibo(element.getCatStatusRecibo());
									pagoBean.setCatTiposAmortizacion(element.getCatTiposAmortizacion());
									pagoBean.setProvision(element.getProvision());
									pagoBean.setComisionApertura(element.getComisionApertura());
									pagoBean.setComisionCedida(element.getComisionCedida());
									tablaFinalAuto.add(controlRecibosAutoMemoria,pagoBean);
									controlRecibosAutoMemoria++;
								}
							}
							
							
							
							Date fechaInicioAuto = recibosList.get(0).getFechaInicio();
							Date fechaFinalAuto = null;
							
							for (Amortizaciones element : tablaFinalAuto) {
								fechaInicioAuto = recorrrerFechasContingencia(operaciones.getIdOper(), fechaInicioAuto);
								fechaFinalAuto = mensualidadManejador.obtenerFechaFin(fechaInicioAuto);
								
								element.setFechaInicio(fechaInicioAuto);
								element.setFechaFin(fechaFinalAuto);
								
								fechaInicioAuto = FechaUtil.sumarDias(fechaFinalAuto, 1);
								
								fechaInicioAuto = recorrrerFechasContingencia(operaciones.getIdOper(), fechaInicioAuto);
								fechaFinalAuto =  FechaUtil.ultimoDiaMes(fechaInicioAuto);
							}
							
							
							List<FmatFtNiveladaRangosCoberturas> fmatFtNiveladaRangosCoberturasInactivosAutoList = (List<FmatFtNiveladaRangosCoberturas>) findByProperties(FmatFtNiveladaRangosCoberturas.class, "operaciones.idOper = ? and seguroAutoActivo = 'N' order by reciboInicial asc ",datosOperacion.getIdOper());
							if(!fmatFtNiveladaRangosCoberturasInactivosAutoList.isEmpty()) {
								for (FmatFtNiveladaRangosCoberturas element : fmatFtNiveladaRangosCoberturasInactivosAutoList) {
									
									for (Amortizaciones elementAuto : tablaFinalAuto) {
										if((elementAuto.getFechaInicio().after(element.getFechaInicialRangoArranque()) && elementAuto.getFechaInicio().before(element.getFechaInicialRangoTermino())) || (elementAuto.getFechaInicio().equals(element.getFechaInicialRangoArranque())) || (elementAuto.getFechaInicio().equals(element.getFechaInicialRangoTermino()))) {
											
											elementAuto.setInsoluto(0.0);
											elementAuto.setAmortizacion(0.0);
											elementAuto.setInteres(0.0);
											elementAuto.setIva(0.0);
											elementAuto.setExtra(0.0);
											
										}
									}
								}
							}
							
						
						System.out.println("tabla base......................................");
						////////////////////////////////////////////////////////////////////////////////tabla base para pegar en tabla de historico
						Long conteoEjecucion = SiafaConstantes.CERO_LONG;
						List<FmatFtAmortizaMensualidadNivelada> ultimoRegistroConteoEjecucionLista = (List<FmatFtAmortizaMensualidadNivelada>)findByProperties(FmatFtAmortizaMensualidadNivelada.class, "operaciones.idOper = ? order by idAmortizaMensualidadNivelada desc",datosOperacion.getIdOper());
						if(!ultimoRegistroConteoEjecucionLista.isEmpty()) {
							for (FmatFtAmortizaMensualidadNivelada element : ultimoRegistroConteoEjecucionLista) {
									if(element.getConteoEjecucion() != null){
										conteoEjecucion = element.getConteoEjecucion();
										break;
								}
							}
						}
						
						conteoEjecucion++;
		
						for (Amortizaciones element : recibosList) {
							System.out.println(""+element.getId().getNumeroRecibo()+" : "+Parser.round2(element.getInsoluto())+" : "+Parser.round2(element.getAmortizacion())+" : "+Parser.round2(element.getInteres())+" : "+Parser.round2(element.getIva())+" : "+Parser.round2(element.getExtra())+" : "+Parser.round2(element.getAmortizacion()+Parser.round2(element.getInteres()+Parser.round2(element.getIva()+Parser.round2(element.getExtra())))));
		
							FmatFtAmortizaMensualidadNivelada fmatFtAmortizaMensualidadNivelada = new FmatFtAmortizaMensualidadNivelada();
							fmatFtAmortizaMensualidadNivelada.setOperaciones(new Operaciones(operaciones.getIdOper()));
							fmatFtAmortizaMensualidadNivelada.setProspectoOperaciones(new ProspectoOperaciones(operaciones.getProspectoOperaciones().getIdProsOper()));
							fmatFtAmortizaMensualidadNivelada.setNumeroRecibo(element.getNumeroRecibo());
							fmatFtAmortizaMensualidadNivelada.setInsoluto(element.getInsoluto());
							fmatFtAmortizaMensualidadNivelada.setAmortizacion(element.getAmortizacion());
							fmatFtAmortizaMensualidadNivelada.setInteres(element.getInteres());
							fmatFtAmortizaMensualidadNivelada.setIva(element.getIva());
							fmatFtAmortizaMensualidadNivelada.setExtra(element.getExtra());
							
							if(element.getCatStatusRecibo() != null) {
								fmatFtAmortizaMensualidadNivelada.setCatStatusRecibo(new CatStatusRecibo(element.getCatStatusRecibo().getIdStatusRecibo()));
							}
							if(element.getCatTiposAmortizacion() != null) {
								fmatFtAmortizaMensualidadNivelada.setCatTiposAmortizacion(new CatTiposAmortizacion(element.getCatTiposAmortizacion().getIdTipoAmortizacion()));
							}
							fmatFtAmortizaMensualidadNivelada.setProvision(element.getProvision());
							fmatFtAmortizaMensualidadNivelada.setComisionApertura(element.getComisionApertura());
							fmatFtAmortizaMensualidadNivelada.setComisionCedida(element.getComisionCedida());
							
							fmatFtAmortizaMensualidadNivelada.setFmatfTCatAccesorioAmortiza(new FmatfTCatAccesorioAmortiza(AccesoriosAmortizacion.PRINCIPAL.getId()));
							fmatFtAmortizaMensualidadNivelada.setFmatFtCatProcesoMensNivelada(new FmatFtCatProcesoMensNivelada(ProcesosMensualidadNivelada.REDUCCION_CUOTA.getId()));
							fmatFtAmortizaMensualidadNivelada.setConteoEjecucion(conteoEjecucion);
							
							amortizaMensualidadNivelada.add(fmatFtAmortizaMensualidadNivelada);
						}
						
						////////////////////////////////////////////////////////////////////////////////tabla base para pegar en tabla clon
						//List<Amortizaciones> tablaBaseClonada = new ArrayList<Amortizaciones>();
						
						if(!recibosList.isEmpty()){
							for (Amortizaciones element : recibosList) {
								
								Amortizaciones pagoBean = new Amortizaciones();
								
								pagoBean.setId(new AmortizacionesId());
								pagoBean.getId().setNumeroRecibo(element.getNumeroRecibo());
								pagoBean.getId().setOperaciones((element.getId().getOperaciones()));
								pagoBean.getId().setIdOPer(element.getIdOper());
								pagoBean.setInsoluto(element.getInsoluto());
								pagoBean.setAmortizacion(element.getAmortizacion());
								pagoBean.setInteres(element.getInteres());
								pagoBean.setIva(element.getIva());
								pagoBean.setExtra(element.getExtra());
								pagoBean.setFechaFin(element.getFechaFin());
								pagoBean.setFechaInicio(element.getFechaInicio());
								pagoBean.setCatStatusRecibo(element.getCatStatusRecibo());
								pagoBean.setCatTiposAmortizacion(element.getCatTiposAmortizacion());
								pagoBean.setProvision(element.getProvision());
								pagoBean.setComisionApertura(element.getComisionApertura());
								pagoBean.setComisionCedida(element.getComisionCedida());
								tablaBaseClonada.add(pagoBean);
							}
						}
		
						System.out.println("tabla vida 12......................................");
						////////////////////////////////////////////////////////////////////////////////tabla vida para pegar en tabla de historico
						
						if(!tablaFinalVida.isEmpty()) {
							for (Amortizaciones element : tablaFinalVida) {
								System.out.println(""+element.getId().getNumeroRecibo()+" : "+Parser.round2(element.getInsoluto())+" : "+Parser.round2(element.getAmortizacion())+" : "+Parser.round2(element.getInteres())+" : "+Parser.round2(element.getIva())+" : "+Parser.round2(element.getExtra())+" : "+Parser.round2(element.getAmortizacion()+Parser.round2(element.getInteres()+Parser.round2(element.getIva()+Parser.round2(element.getExtra())))));
			
								FmatFtAmortizaMensualidadNivelada fmatFtAmortizaMensualidadNivelada = new FmatFtAmortizaMensualidadNivelada();
								fmatFtAmortizaMensualidadNivelada.setOperaciones(new Operaciones(operaciones.getIdOper()));
								fmatFtAmortizaMensualidadNivelada.setProspectoOperaciones(new ProspectoOperaciones(operaciones.getProspectoOperaciones().getIdProsOper()));
								fmatFtAmortizaMensualidadNivelada.setNumeroRecibo(element.getNumeroRecibo());
								fmatFtAmortizaMensualidadNivelada.setInsoluto(element.getInsoluto());
								fmatFtAmortizaMensualidadNivelada.setAmortizacion(element.getAmortizacion());
								fmatFtAmortizaMensualidadNivelada.setInteres(element.getInteres());
								fmatFtAmortizaMensualidadNivelada.setIva(element.getIva());
								fmatFtAmortizaMensualidadNivelada.setExtra(element.getExtra());
								
								if(element.getCatStatusRecibo() != null) {
									fmatFtAmortizaMensualidadNivelada.setCatStatusRecibo(new CatStatusRecibo(element.getCatStatusRecibo().getIdStatusRecibo()));
								}
								if(element.getCatTiposAmortizacion() != null) {
									fmatFtAmortizaMensualidadNivelada.setCatTiposAmortizacion(new CatTiposAmortizacion(element.getCatTiposAmortizacion().getIdTipoAmortizacion()));
								}
								fmatFtAmortizaMensualidadNivelada.setProvision(element.getProvision());
								fmatFtAmortizaMensualidadNivelada.setComisionApertura(element.getComisionApertura());
								fmatFtAmortizaMensualidadNivelada.setComisionCedida(element.getComisionCedida());
								
								fmatFtAmortizaMensualidadNivelada.setFmatfTCatAccesorioAmortiza(new FmatfTCatAccesorioAmortiza(AccesoriosAmortizacion.SEGURO_VIDA.getId()));
								fmatFtAmortizaMensualidadNivelada.setFmatFtCatProcesoMensNivelada(new FmatFtCatProcesoMensNivelada(ProcesosMensualidadNivelada.REDUCCION_CUOTA.getId()));
								fmatFtAmortizaMensualidadNivelada.setConteoEjecucion(conteoEjecucion);
								
								amortizaMensualidadNivelada.add(fmatFtAmortizaMensualidadNivelada);
							}
							
						}else {
							
								for (Amortizaciones element : tablaFinalAuto) {
									System.out.println(""+element.getId().getNumeroRecibo()+" : "+Parser.round2(element.getInsoluto())+" : "+Parser.round2(element.getAmortizacion())+" : "+Parser.round2(element.getInteres())+" : "+Parser.round2(element.getIva())+" : "+Parser.round2(element.getExtra())+" : "+Parser.round2(element.getAmortizacion()+Parser.round2(element.getInteres()+Parser.round2(element.getIva()+Parser.round2(element.getExtra())))));
									
									FmatFtAmortizaMensualidadNivelada fmatFtAmortizaMensualidadNivelada = new FmatFtAmortizaMensualidadNivelada();
									fmatFtAmortizaMensualidadNivelada.setOperaciones(new Operaciones(operaciones.getIdOper()));
									fmatFtAmortizaMensualidadNivelada.setProspectoOperaciones(new ProspectoOperaciones(operaciones.getProspectoOperaciones().getIdProsOper()));
									fmatFtAmortizaMensualidadNivelada.setNumeroRecibo(element.getNumeroRecibo());
									fmatFtAmortizaMensualidadNivelada.setInsoluto(0.0);
									fmatFtAmortizaMensualidadNivelada.setAmortizacion(0.0);
									fmatFtAmortizaMensualidadNivelada.setInteres(0.0);
									fmatFtAmortizaMensualidadNivelada.setIva(0.0);
									fmatFtAmortizaMensualidadNivelada.setExtra(0.0);
									
									if(element.getCatStatusRecibo() != null) {
										fmatFtAmortizaMensualidadNivelada.setCatStatusRecibo(new CatStatusRecibo(element.getCatStatusRecibo().getIdStatusRecibo()));
									}
									if(element.getCatTiposAmortizacion() != null) {
										fmatFtAmortizaMensualidadNivelada.setCatTiposAmortizacion(new CatTiposAmortizacion(element.getCatTiposAmortizacion().getIdTipoAmortizacion()));
									}
									fmatFtAmortizaMensualidadNivelada.setProvision(element.getProvision());
									fmatFtAmortizaMensualidadNivelada.setComisionApertura(element.getComisionApertura());
									fmatFtAmortizaMensualidadNivelada.setComisionCedida(element.getComisionCedida());
									
									fmatFtAmortizaMensualidadNivelada.setFmatfTCatAccesorioAmortiza(new FmatfTCatAccesorioAmortiza(AccesoriosAmortizacion.SEGURO_VIDA.getId()));
									fmatFtAmortizaMensualidadNivelada.setFmatFtCatProcesoMensNivelada(new FmatFtCatProcesoMensNivelada(ProcesosMensualidadNivelada.REDUCCION_CUOTA.getId()));
									fmatFtAmortizaMensualidadNivelada.setConteoEjecucion(conteoEjecucion);
									
									amortizaMensualidadNivelada.add(fmatFtAmortizaMensualidadNivelada);
								
							}
						}
						
						System.out.println("tabla auto 12......................................");
						////////////////////////////////////////////////////////////////////////////////tabla auto para pegar en tabla de historico
						for (Amortizaciones element : tablaFinalAuto) {
							System.out.println(""+element.getId().getNumeroRecibo()+" : "+Parser.round2(element.getInsoluto())+" : "+Parser.round2(element.getAmortizacion())+" : "+Parser.round2(element.getInteres())+" : "+Parser.round2(element.getIva())+" : "+Parser.round2(element.getExtra())+" : "+Parser.round2(element.getAmortizacion()+Parser.round2(element.getInteres()+Parser.round2(element.getIva()+Parser.round2(element.getExtra())))));
							
							FmatFtAmortizaMensualidadNivelada fmatFtAmortizaMensualidadNivelada = new FmatFtAmortizaMensualidadNivelada();
							fmatFtAmortizaMensualidadNivelada.setOperaciones(new Operaciones(operaciones.getIdOper()));
							fmatFtAmortizaMensualidadNivelada.setProspectoOperaciones(new ProspectoOperaciones(operaciones.getProspectoOperaciones().getIdProsOper()));
							fmatFtAmortizaMensualidadNivelada.setNumeroRecibo(element.getNumeroRecibo());
							fmatFtAmortizaMensualidadNivelada.setInsoluto(element.getInsoluto());
							fmatFtAmortizaMensualidadNivelada.setAmortizacion(element.getAmortizacion());
							fmatFtAmortizaMensualidadNivelada.setInteres(element.getInteres());
							fmatFtAmortizaMensualidadNivelada.setIva(element.getIva());
							fmatFtAmortizaMensualidadNivelada.setExtra(element.getExtra());
							
							if(element.getCatStatusRecibo() != null) {
								fmatFtAmortizaMensualidadNivelada.setCatStatusRecibo(new CatStatusRecibo(element.getCatStatusRecibo().getIdStatusRecibo()));
							}
							if(element.getCatTiposAmortizacion() != null) {
								fmatFtAmortizaMensualidadNivelada.setCatTiposAmortizacion(new CatTiposAmortizacion(element.getCatTiposAmortizacion().getIdTipoAmortizacion()));
							}
							fmatFtAmortizaMensualidadNivelada.setProvision(element.getProvision());
							fmatFtAmortizaMensualidadNivelada.setComisionApertura(element.getComisionApertura());
							fmatFtAmortizaMensualidadNivelada.setComisionCedida(element.getComisionCedida());
							
							fmatFtAmortizaMensualidadNivelada.setFmatfTCatAccesorioAmortiza(new FmatfTCatAccesorioAmortiza(AccesoriosAmortizacion.SEGURO_AUTO.getId()));
							fmatFtAmortizaMensualidadNivelada.setFmatFtCatProcesoMensNivelada(new FmatFtCatProcesoMensNivelada(ProcesosMensualidadNivelada.REDUCCION_CUOTA.getId()));
							fmatFtAmortizaMensualidadNivelada.setConteoEjecucion(conteoEjecucion);
							
							amortizaMensualidadNivelada.add(fmatFtAmortizaMensualidadNivelada);
						}
						
						
						System.out.println("sumar tabla base con tabla vida......................................");
						
						////////////////////////////////////////////////////////////////////////////////suma por recibo de tabla base contra tabla de vida
						for (Amortizaciones element : recibosList) {
							for (Amortizaciones elementVida : tablaFinalVida) {
								if(element.getId().getNumeroRecibo().equals(elementVida.getId().getNumeroRecibo())){
									
									element.setAmortizacion((element.getAmortizacion())+elementVida.getAmortizacion());
									element.setExtra((element.getExtra()+elementVida.getExtra()));
									element.setInsoluto((element.getInsoluto()+elementVida.getInsoluto()));
									element.setInteres((element.getInteres()+elementVida.getInteres()));
									element.setIva((element.getIva()+elementVida.getIva()));
								}
							}
						}
				
						System.out.println("sumar tabla base con tabla auto......................................");
		
						////////////////////////////////////////////////////////////////////////////////suma por recibo de tabla base contra tabla de auto
						for (Amortizaciones element : recibosList) {
							for (Amortizaciones elementAuto : tablaFinalAuto) {
								if(element.getId().getNumeroRecibo().equals(elementAuto.getId().getNumeroRecibo())){
									
									element.setAmortizacion((element.getAmortizacion())+elementAuto.getAmortizacion());
									element.setExtra((element.getExtra()+elementAuto.getExtra()));
									element.setInsoluto((element.getInsoluto()+elementAuto.getInsoluto()));
									element.setInteres((element.getInteres()+elementAuto.getInteres()));
									element.setIva((element.getIva()+elementAuto.getIva()));
								}
							}
						}
						
						System.out.println("tabla FINAL sumada");
						////////////////////////////////////////////////////////////////////////////////tabla base coloca fechas en tabla de historico
						for (Amortizaciones element : recibosList) {
							System.out.println(""+element.getId().getNumeroRecibo()+" : "+(element.getInsoluto())+" : "+(element.getAmortizacion())+" : "+(element.getInteres())+" : "+(element.getIva())+" : "+Parser.round2(element.getExtra())+" : "+(element.getAmortizacion()+(element.getInteres()+(element.getIva()+(element.getExtra())))));
							for (FmatFtAmortizaMensualidadNivelada element_dos : amortizaMensualidadNivelada) {
								if(element_dos.getNumeroRecibo().equals(element.getNumeroRecibo())) {
									element_dos.setFechaInicio(element.getFechaInicio());
									element_dos.setFechaFinal(element.getFechaFin());
								}
							}
						}
						
						
						
						if(!amortizaMensualidadNivelada.isEmpty()) {
							for (FmatFtAmortizaMensualidadNivelada element : amortizaMensualidadNivelada) {
									guardar(element);
							}
						}
						
						System.out.println("termino juego de tablas");
						
						
						
						//MEMORIA DE MENSUALIDADES
						List<FmatFtBitMensualidadNivelada> FmatFtBitMensualidadNiveladaList = (List<FmatFtBitMensualidadNivelada>) findByProperties(FmatFtBitMensualidadNivelada.class, "prospectoOperaciones.idProsOper = ? order by idBitMensualidadNivelada desc ",prospectoOperaciones.getIdProsOper());
						if(!FmatFtBitMensualidadNiveladaList.isEmpty()) {
							
							FmatFtBitMensualidadNivelada ultimoRegistroBitacora = FmatFtBitMensualidadNiveladaList.get(0);
							
							FmatFtBitMensualidadNivelada fmatFtBitMensualidadNivelada = new FmatFtBitMensualidadNivelada();
							
							fmatFtBitMensualidadNivelada.setFecha(new Date());
							fmatFtBitMensualidadNivelada.setFmatFtCatProcesoMensNivelada(new FmatFtCatProcesoMensNivelada(ProcesosMensualidadNivelada.REDUCCION_CUOTA.getId()));
							fmatFtBitMensualidadNivelada.setNumeroRecibo(reciboInicial);
							fmatFtBitMensualidadNivelada.setOperaciones(new Operaciones(operaciones.getIdOper()));
							fmatFtBitMensualidadNivelada.setProspectoOperaciones(new ProspectoOperaciones(prospectoOperaciones.getIdProsOper()));
		
							fmatFtBitMensualidadNivelada.setPlazoActual(plazo);
							fmatFtBitMensualidadNivelada.setPlazoAnterior(ultimoRegistroBitacora.getPlazoActual());
							
							fmatFtBitMensualidadNivelada.setMensualidadAutoActual((mensualidadAutoCompleta==null?0.0:mensualidadAutoCompleta));
							//fmatFtBitMensualidadNivelada.setMensualidadAutoActual((mensualidadSeguroAutoDoceMeses==null?0.0:mensualidadSeguroAutoDoceMeses));
							fmatFtBitMensualidadNivelada.setMensualidadAutoAnterior(ultimoRegistroBitacora.getMensualidadAutoActual());
							
							fmatFtBitMensualidadNivelada.setMensualidadNormalActual((mensualidadNormal==null?0.0:mensualidadNormal));
							fmatFtBitMensualidadNivelada.setMensualidadNormalAnterior(ultimoRegistroBitacora.getMensualidadNormalActual());
							
							Double mensualidadTotalSumada = (mensualidadAutoCompleta==null?0.0:mensualidadAutoCompleta) + (mensualidadVidaCompleta==null?0.0:mensualidadVidaCompleta)+(mensualidadNormal==null?0.0:mensualidadNormal);
							//Double mensualidadTotalSumada = (mensualidadSeguroAutoDoceMeses==null?0.0:mensualidadSeguroAutoDoceMeses) + (mensualidadSeguroVidaDoceMeses==null?0.0:mensualidadSeguroVidaDoceMeses)+(mensualidadNormal==null?0.0:mensualidadNormal);
							
							fmatFtBitMensualidadNivelada.setMensualidadTotalActual(mensualidadTotalSumada);
							fmatFtBitMensualidadNivelada.setMensualidadTotalAnterior(ultimoRegistroBitacora.getMensualidadTotalActual());
							
							fmatFtBitMensualidadNivelada.setMensualidadVidaActual((mensualidadVidaCompleta==null?0.0:mensualidadVidaCompleta));
							//fmatFtBitMensualidadNivelada.setMensualidadVidaActual((mensualidadSeguroVidaDoceMeses==null?0.0:mensualidadSeguroVidaDoceMeses));
							fmatFtBitMensualidadNivelada.setMensualidadVidaAnterior(ultimoRegistroBitacora.getMensualidadVidaActual());
							
							fmatFtBitMensualidadNivelada.setInsolutoPrincipal(datosOperacion.getPrincipal());
							fmatFtBitMensualidadNivelada.setInsolutoComisionApertura(datosOperacion.getComisionApertura());
							fmatFtBitMensualidadNivelada.setInsolutoComisionAperturaIva(datosOperacion.getIvaComisionApertura());
							
							fmatFtBitMensualidadNivelada.setFechaInicioPrimerAnio(ultimoRegistroBitacora.getFechaInicioPrimerAnio());
							fmatFtBitMensualidadNivelada.setFechaFinPrimerAnio(ultimoRegistroBitacora.getFechaFinPrimerAnio());
							
							insertar(fmatFtBitMensualidadNivelada);
							
						}
						
						
						
				}
					
				}else{
					
//					recibosList = super.generarTablaAmortizacion(datosOperacion.getIdOper(), reciboInicial, fechaInicio, mensualidad, datosOperacion.getTasaInteres(), datosOperacion.getTasaIva(), insoluto, extraordinarios);
//				
//				
//					for (Amortizaciones element : recibosList) {
//						System.out.println(""+element.getId().getNumeroRecibo()+" : "+Parser.round2(element.getInsoluto())+" : "+Parser.round2(element.getAmortizacion())+" : "+Parser.round2(element.getInteres())+" : "+Parser.round2(element.getIva())+" : "+Parser.round2(element.getExtra())+" : "+Parser.round2(element.getAmortizacion()+Parser.round2(element.getInteres()+Parser.round2(element.getIva()+Parser.round2(element.getExtra())))));
//					}
//					
//					System.out.println("final");
				
				}
				
				List<FmatfTAmortizacionesDetalle> detalleList = new ArrayList<FmatfTAmortizacionesDetalle>();
				
				if(TipoPolizaCotizador.ANUAL_NIVELADO.getId().equals(prospectoOperaciones.getFmatfTCatTipoPoliza().getIdTipoPoliza())){
					
					if (Parser.redondear(insoluto) > 0) {
						
							List<FmatfTAmortizacionesDetalle> detalleListPrincipal = amortizacionProporcionesManejador.generarDetalleTablaAmortizacion(datosOperacion, tablaBaseClonada,TipoAmortizacionDetalle.PRINCIPAL_NIVELADA_TABLA.getId());
							List<FmatfTAmortizacionesDetalle> detalleListVida = amortizacionProporcionesManejador.generarDetalleTablaAmortizacion(datosOperacion, tablaFinalVida,TipoAmortizacionDetalle.VIDA_NIVELADA_TABLA.getId());
							List<FmatfTAmortizacionesDetalle> detalleListAuto = amortizacionProporcionesManejador.generarDetalleTablaAmortizacion(datosOperacion, tablaFinalAuto,TipoAmortizacionDetalle.AUTO_NIVELADA_TABLA.getId());
							
							
							System.out.println("PINTA EL DETALLE DE PRINCIPAL");
							
							for (FmatfTAmortizacionesDetalle element : detalleListPrincipal) {
								System.out.println(""+element.getId().getNumeroRecibo()+" : "+element.getId().getIdAccesorio()+" : "+Parser.round2(element.getInsoluto())+" : "+Parser.round2(element.getCapital())+" : "+Parser.round2(element.getInteres())+" : "+Parser.round2(element.getIva())+" : "+Parser.round2(element.getExtraordinario())+" : "+Parser.round2(element.getCapital()+Parser.round2(element.getInteres()+Parser.round2(element.getIva()+Parser.round2(element.getExtraordinario())))));
							}
							
							//SUMA DE TABLA DETALLE PRINCIPAL CONTRA TABLA DETALLE VIDA
							if(!detalleListPrincipal.isEmpty()) {
								if(!detalleListVida.isEmpty()) {
									for (FmatfTAmortizacionesDetalle element : detalleListPrincipal) {
										for (FmatfTAmortizacionesDetalle elementVida : detalleListVida) {
											if(element.getId().getNumeroRecibo().equals(elementVida.getId().getNumeroRecibo())) {
												if(element.getId().getIdAccesorio().equals(elementVida.getId().getIdAccesorio())) {
													element.setCapital( element.getCapital() + elementVida.getCapital() );
													element.setInsoluto( element.getInsoluto() + elementVida.getInsoluto() );
													element.setInteres( element.getInteres() + elementVida.getInteres() );
													element.setIva(element.getIva() + elementVida.getIva() );
													element.setExtraordinario( element.getExtraordinario() + elementVida.getExtraordinario() );
												}
											}
										}
									}
								}
							}
							//SUMA DE TABLA DETALLE PRINCIPAL CONTRA TABLA DETALLE VIDA
							if(!detalleListPrincipal.isEmpty()) {
								if(!detalleListAuto.isEmpty()) {
									for (FmatfTAmortizacionesDetalle element : detalleListPrincipal) {
										for (FmatfTAmortizacionesDetalle elementAuto : detalleListAuto) {
											if(element.getId().getNumeroRecibo().equals(elementAuto.getId().getNumeroRecibo())) {
												if(element.getId().getIdAccesorio().equals(elementAuto.getId().getIdAccesorio())) {
													element.setCapital( element.getCapital() + elementAuto.getCapital() );
													element.setInsoluto( element.getInsoluto() + elementAuto.getInsoluto() );
													element.setInteres( element.getInteres() + elementAuto.getInteres() );
													element.setIva(element.getIva() + elementAuto.getIva() );
													element.setExtraordinario( element.getExtraordinario() + elementAuto.getExtraordinario() );
												}
											}
										}
									}
								}
							}
							
							System.out.println("PINTA EL DETALLE DE VIDA");
		
							for (FmatfTAmortizacionesDetalle element : detalleListVida) {
								System.out.println(""+element.getId().getNumeroRecibo()+" : "+element.getId().getIdAccesorio()+" : "+Parser.round2(element.getInsoluto())+" : "+Parser.round2(element.getCapital())+" : "+Parser.round2(element.getInteres())+" : "+Parser.round2(element.getIva())+" : "+Parser.round2(element.getExtraordinario())+" : "+Parser.round2(element.getCapital()+Parser.round2(element.getInteres()+Parser.round2(element.getIva()+Parser.round2(element.getExtraordinario())))));
							}
							System.out.println("PINTA EL DETALLE DE AUTO");
							
							for (FmatfTAmortizacionesDetalle element : detalleListAuto) {
								System.out.println(""+element.getId().getNumeroRecibo()+" : "+element.getId().getIdAccesorio()+" : "+Parser.round2(element.getInsoluto())+" : "+Parser.round2(element.getCapital())+" : "+Parser.round2(element.getInteres())+" : "+Parser.round2(element.getIva())+" : "+Parser.round2(element.getExtraordinario())+" : "+Parser.round2(element.getCapital()+Parser.round2(element.getInteres()+Parser.round2(element.getIva()+Parser.round2(element.getExtraordinario())))));
							}
							System.out.println("PINTA EL DETALLE DE SUMADO FINAL");
							
							for (FmatfTAmortizacionesDetalle element : detalleListPrincipal) {
								System.out.println(""+element.getId().getNumeroRecibo()+" : "+element.getId().getIdAccesorio()+" : "+Parser.round2(element.getInsoluto())+" : "+Parser.round2(element.getCapital())+" : "+Parser.round2(element.getInteres())+" : "+Parser.round2(element.getIva())+" : "+Parser.round2(element.getExtraordinario())+" : "+Parser.round2(element.getCapital()+Parser.round2(element.getInteres()+Parser.round2(element.getIva()+Parser.round2(element.getExtraordinario())))));
							}
							
							detalleList = detalleListPrincipal;
						
							for (Amortizaciones amortizaciones : recibosList) {
								insertar(amortizaciones);
							}
							
							for (FmatfTAmortizacionesDetalle fmatfTAmortizacionesDetalle : detalleList) {
								insertar(fmatfTAmortizacionesDetalle);
							}
						
							System.out.println("termino proceso de aplicacion de cobros reduccion de plazo");
						
				
				}
				
				}else {
					detalleList = amortizacionProporcionesManejador.generarDetalleTablaAmortizacion(datosOperacion, recibosList,TipoAmortizacionDetalle.NORMAL_TABLA.getId());
				}
				
				
				List<FmatfTRelAmortizaSeguro> lstRelAmorSeg = (List<FmatfTRelAmortizaSeguro>) findByProperties(FmatfTRelAmortizaSeguro.class, "id.idOper = ? and id.numeroRecibo = ? ", datosOperacion.getIdOper(), reciboInicial);
				
				for (Amortizaciones amortizaciones : recibosList) {	
					
					if(!lstRelAmorSeg.isEmpty()){
						if(amortizaciones.getId().getNumeroRecibo().equals(lstRelAmorSeg.get(0).getId().getNumeroRecibo())){
							fusionar(amortizaciones);
						}else{
							insertar(amortizaciones);							
						}
					}else{
						insertar(amortizaciones);
					}

				}
				
				for (FmatfTAmortizacionesDetalle fmatfTAmortizacionesDetalle : detalleList) {
					
					if(!lstRelAmorSeg.isEmpty()){
						if(fmatfTAmortizacionesDetalle.getId().getNumeroRecibo().equals(lstRelAmorSeg.get(0).getId().getNumeroRecibo())){
							fusionar(fmatfTAmortizacionesDetalle);
						}else{
							insertar(fmatfTAmortizacionesDetalle);							
						}
					}else{
						insertar(fmatfTAmortizacionesDetalle);
					}
					
					//insertar(fmatfTAmortizacionesDetalle);
				}

			}else {
				
				
				List<FmatFtBitMensualidadNivelada> FmatFtBitMensualidadNiveladaList = (List<FmatFtBitMensualidadNivelada>) findByProperties(FmatFtBitMensualidadNivelada.class, "prospectoOperaciones.idProsOper = ? order by idBitMensualidadNivelada desc ",prospectoOperaciones.getIdProsOper());
				if(!FmatFtBitMensualidadNiveladaList.isEmpty()) {
					
					FmatFtBitMensualidadNivelada ultimoRegistroBitacora = FmatFtBitMensualidadNiveladaList.get(0);
					
					if(!ProcesosMensualidadNivelada.LIQUIDACION.getId().equals(ultimoRegistroBitacora.getFmatFtCatProcesoMensNivelada().getIdProcesoMensNivelada())) {
						FmatFtBitMensualidadNivelada fmatFtBitMensualidadNivelada = new FmatFtBitMensualidadNivelada();
						
						fmatFtBitMensualidadNivelada.setFecha(new Date());
						fmatFtBitMensualidadNivelada.setFmatFtCatProcesoMensNivelada(new FmatFtCatProcesoMensNivelada(ProcesosMensualidadNivelada.LIQUIDACION.getId()));
						fmatFtBitMensualidadNivelada.setNumeroRecibo((reciboInicial==null?SiafaConstantes.CERO_LONG:reciboInicial-SiafaConstantes.UNO_LONG));
						fmatFtBitMensualidadNivelada.setOperaciones(new Operaciones(operaciones.getIdOper()));
						fmatFtBitMensualidadNivelada.setProspectoOperaciones(new ProspectoOperaciones(prospectoOperaciones.getIdProsOper()));
	
						fmatFtBitMensualidadNivelada.setPlazoActual((ultimoRegistroBitacora.getPlazoActual()==null?SiafaConstantes.CERO_LONG:ultimoRegistroBitacora.getPlazoActual()+SiafaConstantes.UNO_LONG));
						fmatFtBitMensualidadNivelada.setPlazoAnterior(ultimoRegistroBitacora.getPlazoActual());
						
						fmatFtBitMensualidadNivelada.setMensualidadAutoActual((mensualidadAutoCompleta==null?0.0:mensualidadAutoCompleta));
						//fmatFtBitMensualidadNivelada.setMensualidadAutoActual((mensualidadSeguroAutoDoceMeses==null?0.0:mensualidadSeguroAutoDoceMeses));
						fmatFtBitMensualidadNivelada.setMensualidadAutoAnterior(ultimoRegistroBitacora.getMensualidadAutoActual());
						
						fmatFtBitMensualidadNivelada.setMensualidadNormalActual((mensualidadNormal==null?0.0:mensualidadNormal));
						fmatFtBitMensualidadNivelada.setMensualidadNormalAnterior(ultimoRegistroBitacora.getMensualidadNormalActual());
						
						Double mensualidadTotalSumada = (mensualidadAutoCompleta==null?0.0:mensualidadAutoCompleta) + (mensualidadVidaCompleta==null?0.0:mensualidadVidaCompleta)+(mensualidadNormal==null?0.0:mensualidadNormal);
						//Double mensualidadTotalSumada = (mensualidadSeguroAutoDoceMeses==null?0.0:mensualidadSeguroAutoDoceMeses) + (mensualidadSeguroVidaDoceMeses==null?0.0:mensualidadSeguroVidaDoceMeses)+(mensualidadNormal==null?0.0:mensualidadNormal);
						
						fmatFtBitMensualidadNivelada.setMensualidadTotalActual(mensualidadTotalSumada);
						fmatFtBitMensualidadNivelada.setMensualidadTotalAnterior(ultimoRegistroBitacora.getMensualidadTotalActual());
						
						fmatFtBitMensualidadNivelada.setMensualidadVidaActual((mensualidadVidaCompleta==null?0.0:mensualidadVidaCompleta));
						//fmatFtBitMensualidadNivelada.setMensualidadVidaActual((mensualidadSeguroVidaDoceMeses==null?0.0:mensualidadSeguroVidaDoceMeses));
						fmatFtBitMensualidadNivelada.setMensualidadVidaAnterior(ultimoRegistroBitacora.getMensualidadVidaActual());
						
						fmatFtBitMensualidadNivelada.setInsolutoPrincipal(datosOperacion.getPrincipal());
						fmatFtBitMensualidadNivelada.setInsolutoComisionApertura(datosOperacion.getComisionApertura());
						fmatFtBitMensualidadNivelada.setInsolutoComisionAperturaIva(datosOperacion.getIvaComisionApertura());
						
						fmatFtBitMensualidadNivelada.setFechaInicioPrimerAnio(ultimoRegistroBitacora.getFechaInicioPrimerAnio());
						fmatFtBitMensualidadNivelada.setFechaFinPrimerAnio(ultimoRegistroBitacora.getFechaFinPrimerAnio());
						
						insertar(fmatFtBitMensualidadNivelada);
					} 
					
					
					
				}
				
				Long tipoProcesoNivelada = null;
				Long conteoEjecucion = SiafaConstantes.CERO_LONG;
				List<FmatFtAmortizaMensualidadNivelada> ultimoRegistroConteoEjecucionLista = (List<FmatFtAmortizaMensualidadNivelada>)findByProperties(FmatFtAmortizaMensualidadNivelada.class, "operaciones.idOper = ? order by idAmortizaMensualidadNivelada desc",datosOperacion.getIdOper());
				if(!ultimoRegistroConteoEjecucionLista.isEmpty()) {
					for (FmatFtAmortizaMensualidadNivelada element : ultimoRegistroConteoEjecucionLista) {
							if(element.getConteoEjecucion() != null){
								tipoProcesoNivelada = element.getFmatFtCatProcesoMensNivelada().getIdProcesoMensNivelada();
								conteoEjecucion = element.getConteoEjecucion();
								break;
						}
					}
				}
				
				conteoEjecucion++;
				
				
				if(!ProcesosMensualidadNivelada.LIQUIDACION.getId().equals(tipoProcesoNivelada)) {

					FmatFtAmortizaMensualidadNivelada fmatFtAmortizaMensualidadNiveladaPrincipal = new FmatFtAmortizaMensualidadNivelada();
					fmatFtAmortizaMensualidadNiveladaPrincipal.setOperaciones(new Operaciones(operaciones.getIdOper()));
					fmatFtAmortizaMensualidadNiveladaPrincipal.setProspectoOperaciones(new ProspectoOperaciones(operaciones.getProspectoOperaciones().getIdProsOper()));
					fmatFtAmortizaMensualidadNiveladaPrincipal.setNumeroRecibo((reciboInicial==null?SiafaConstantes.CERO_LONG:reciboInicial-SiafaConstantes.UNO_LONG));
					fmatFtAmortizaMensualidadNiveladaPrincipal.setInsoluto(0.0);
					fmatFtAmortizaMensualidadNiveladaPrincipal.setAmortizacion(0.0);
					fmatFtAmortizaMensualidadNiveladaPrincipal.setInteres(0.0);
					fmatFtAmortizaMensualidadNiveladaPrincipal.setIva(0.0);
					fmatFtAmortizaMensualidadNiveladaPrincipal.setExtra(0.0);
					fmatFtAmortizaMensualidadNiveladaPrincipal.setCatStatusRecibo(null);
					fmatFtAmortizaMensualidadNiveladaPrincipal.setCatTiposAmortizacion(null);
					fmatFtAmortizaMensualidadNiveladaPrincipal.setProvision(null);
					fmatFtAmortizaMensualidadNiveladaPrincipal.setComisionApertura(null);
					fmatFtAmortizaMensualidadNiveladaPrincipal.setComisionCedida(null);
					fmatFtAmortizaMensualidadNiveladaPrincipal.setFmatfTCatAccesorioAmortiza(new FmatfTCatAccesorioAmortiza(AccesoriosAmortizacion.PRINCIPAL.getId()));
					fmatFtAmortizaMensualidadNiveladaPrincipal.setFmatFtCatProcesoMensNivelada(new FmatFtCatProcesoMensNivelada(ProcesosMensualidadNivelada.LIQUIDACION.getId()));
					fmatFtAmortizaMensualidadNiveladaPrincipal.setConteoEjecucion(conteoEjecucion);
					guardar(fmatFtAmortizaMensualidadNiveladaPrincipal);
					
					FmatFtAmortizaMensualidadNivelada fmatFtAmortizaMensualidadNiveladaVida = new FmatFtAmortizaMensualidadNivelada();
					fmatFtAmortizaMensualidadNiveladaVida.setOperaciones(new Operaciones(operaciones.getIdOper()));
					fmatFtAmortizaMensualidadNiveladaVida.setProspectoOperaciones(new ProspectoOperaciones(operaciones.getProspectoOperaciones().getIdProsOper()));
					fmatFtAmortizaMensualidadNiveladaVida.setNumeroRecibo((reciboInicial==null?SiafaConstantes.CERO_LONG:reciboInicial-SiafaConstantes.UNO_LONG));
					fmatFtAmortizaMensualidadNiveladaVida.setInsoluto(0.0);
					fmatFtAmortizaMensualidadNiveladaVida.setAmortizacion(0.0);
					fmatFtAmortizaMensualidadNiveladaVida.setInteres(0.0);
					fmatFtAmortizaMensualidadNiveladaVida.setIva(0.0);
					fmatFtAmortizaMensualidadNiveladaVida.setExtra(0.0);
					fmatFtAmortizaMensualidadNiveladaVida.setCatStatusRecibo(null);
					fmatFtAmortizaMensualidadNiveladaVida.setCatTiposAmortizacion(null);
					fmatFtAmortizaMensualidadNiveladaVida.setProvision(null);
					fmatFtAmortizaMensualidadNiveladaVida.setComisionApertura(null);
					fmatFtAmortizaMensualidadNiveladaVida.setComisionCedida(null);
					fmatFtAmortizaMensualidadNiveladaVida.setFmatfTCatAccesorioAmortiza(new FmatfTCatAccesorioAmortiza(AccesoriosAmortizacion.SEGURO_VIDA.getId()));
					fmatFtAmortizaMensualidadNiveladaVida.setFmatFtCatProcesoMensNivelada(new FmatFtCatProcesoMensNivelada(ProcesosMensualidadNivelada.LIQUIDACION.getId()));
					fmatFtAmortizaMensualidadNiveladaVida.setConteoEjecucion(conteoEjecucion);
					guardar(fmatFtAmortizaMensualidadNiveladaVida);
					
					FmatFtAmortizaMensualidadNivelada fmatFtAmortizaMensualidadNiveladaAuto = new FmatFtAmortizaMensualidadNivelada();
					fmatFtAmortizaMensualidadNiveladaAuto.setOperaciones(new Operaciones(operaciones.getIdOper()));
					fmatFtAmortizaMensualidadNiveladaAuto.setProspectoOperaciones(new ProspectoOperaciones(operaciones.getProspectoOperaciones().getIdProsOper()));
					fmatFtAmortizaMensualidadNiveladaAuto.setNumeroRecibo((reciboInicial==null?SiafaConstantes.CERO_LONG:reciboInicial-SiafaConstantes.UNO_LONG));
					fmatFtAmortizaMensualidadNiveladaAuto.setInsoluto(0.0);
					fmatFtAmortizaMensualidadNiveladaAuto.setAmortizacion(0.0);
					fmatFtAmortizaMensualidadNiveladaAuto.setInteres(0.0);
					fmatFtAmortizaMensualidadNiveladaAuto.setIva(0.0);
					fmatFtAmortizaMensualidadNiveladaAuto.setExtra(0.0);
					fmatFtAmortizaMensualidadNiveladaAuto.setCatStatusRecibo(null);
					fmatFtAmortizaMensualidadNiveladaAuto.setCatTiposAmortizacion(null);
					fmatFtAmortizaMensualidadNiveladaAuto.setProvision(null);
					fmatFtAmortizaMensualidadNiveladaAuto.setComisionApertura(null);
					fmatFtAmortizaMensualidadNiveladaAuto.setComisionCedida(null);
					fmatFtAmortizaMensualidadNiveladaAuto.setFmatfTCatAccesorioAmortiza(new FmatfTCatAccesorioAmortiza(AccesoriosAmortizacion.SEGURO_AUTO.getId()));
					fmatFtAmortizaMensualidadNiveladaAuto.setFmatFtCatProcesoMensNivelada(new FmatFtCatProcesoMensNivelada(ProcesosMensualidadNivelada.LIQUIDACION.getId()));
					fmatFtAmortizaMensualidadNiveladaAuto.setConteoEjecucion(conteoEjecucion);
					guardar(fmatFtAmortizaMensualidadNiveladaAuto);
				}
				
				
				System.out.println("termino proceso de aplicacion de cobros reduccion de plazo en modo liquidacion");
				
				
			}
			
		} catch (ValidationException e) {	
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al guardar tabla de amortización");
		}
	}
	
	//INCREMENTO
	@SuppressWarnings("unchecked")
	@Override
	public void guardarTablasAmortizacionNiveladaIncremento(SqlDatosOperacion datosOperacion, Long reciboInicial, Date fechaInicio, Long plazo
			, TipoSeguro tipoSeguro,TipoRenovacion tipoRenovacion,Double montoPrimaPolizaExterna, Long idNiveladaRangos, Long idNumeroRealTablaIncremento) throws FinanMadridException, ValidationException {
		log.debug("Generando tabla de guardarTablasAmortizacionNiveladaIncremento...");
		try {
			
			Long conteoEjecucion = SiafaConstantes.CERO_LONG;
			Double montoRecibosSubsecuentes =0.0;
			Double montoUnitarioVida =0.0;
			Double mensualidadVidaCompleta = 0.0;
			Double mensualidadAutoCompleta = 0.0;
			Map<Date,Double> extraordinariosDoceMesesVacio = new HashMap<Date, Double>();
			List<Amortizaciones> recibosListVidaCompleta = new ArrayList<Amortizaciones>();
			List<Amortizaciones> recibosListAutoCompleta = new ArrayList<Amortizaciones>();

			Operaciones operaciones =  (Operaciones) findUniqueByProperties(Operaciones.class, "idOper = ? ", datosOperacion.getIdOper());
			ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ",operaciones.getProspectoOperaciones().getIdProsOper());

			Long idContingencia =(Long) getMax(FmatfTContingenciaDetalle.class,"id.idContingencia","operaciones.idOper = "+operaciones.getIdOper());
			FmatfTContingenciaDetalle fmatfTContingenciaDetalle =  (FmatfTContingenciaDetalle) findUniqueByProperties(FmatfTContingenciaDetalle.class, "operaciones.idOper = ?  and id.idContingencia = ?  ", operaciones.getIdOper(),idContingencia.shortValue());

			FmatftMensualidadNivelada fmatftMensualidadNivelada = (FmatftMensualidadNivelada) findUniqueByProperties(FmatftMensualidadNivelada.class, "prospectoOperaciones.idProsOper = ? ",operaciones.getProspectoOperaciones().getIdProsOper());
			if(fmatftMensualidadNivelada != null) {
				if(fmatftMensualidadNivelada.getMontoSubsecuentes() != null) {
					montoRecibosSubsecuentes = (fmatftMensualidadNivelada.getMontoSubsecuentes()==null?0.0:fmatftMensualidadNivelada.getMontoSubsecuentes());
					montoUnitarioVida =  (fmatftMensualidadNivelada.getMontoUnitarioVida()==null?0.0:fmatftMensualidadNivelada.getMontoUnitarioVida());
				}
			}
			
					
			//determina el numero de la ultima ejecucion de tablas de amortizacion historica (conteoEjecucion)
			List<FmatFtAmortizaMensualidadNivelada> ultimoRegistroConteoEjecucionLista = (List<FmatFtAmortizaMensualidadNivelada>)findByProperties(FmatFtAmortizaMensualidadNivelada.class
					, "operaciones.idOper = ? order by idAmortizaMensualidadNivelada desc",datosOperacion.getIdOper());
			if(!ultimoRegistroConteoEjecucionLista.isEmpty()) {
				for (FmatFtAmortizaMensualidadNivelada element : ultimoRegistroConteoEjecucionLista) {
						if(element.getConteoEjecucion() != null){
							conteoEjecucion = element.getConteoEjecucion();
							break;
					}
				}
			}
					
			// consulta y seteo de saldos de vida y auto
			SaldosTablaReversoMemoriaNiveladosSqlFilter  filter =new SaldosTablaReversoMemoriaNiveladosSqlFilter(datosOperacion.getIdOper(), reciboInicial,conteoEjecucion);
			List <SqlSaldosVidaAutoCapital> datosAutoVidaCapitalSumadoList = (List <SqlSaldosVidaAutoCapital>) filterService.findBySqlFilter(filter);
			
			if(!datosAutoVidaCapitalSumadoList.isEmpty()) {
				for (SqlSaldosVidaAutoCapital element : datosAutoVidaCapitalSumadoList) {
					datosOperacion.setSeguroAuto(element.getSaldoCapitalAuto()==null?0.0:element.getSaldoCapitalAuto());
					datosOperacion.setSeguroVida(element.getSaldoCapitalVida()==null?0.0:element.getSaldoCapitalVida());
				}
			}
					
			//copiar tablas historicas de principal, vida y auto
			List<Amortizaciones> recibosList = new ArrayList<Amortizaciones>();
			List<FmatFtAmortizaMensualidadNivelada> FmatFtAmortizaMensualidadNiveladaPrincipalList = (List<FmatFtAmortizaMensualidadNivelada>)findByProperties(FmatFtAmortizaMensualidadNivelada.class, "operaciones.idOper = ? and conteoEjecucion = ? and fmatfTCatAccesorioAmortiza.idAccesorio = ? and numeroRecibo >= ? order by idAmortizaMensualidadNivelada asc"
					,datosOperacion.getIdOper(),conteoEjecucion,AccesoriosAmortizacion.PRINCIPAL.getId(),reciboInicial);
			if(!FmatFtAmortizaMensualidadNiveladaPrincipalList.isEmpty()) {
				for (FmatFtAmortizaMensualidadNivelada element : FmatFtAmortizaMensualidadNiveladaPrincipalList) {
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
							recibosList.add(amortiza);
						}
				}
			}		
					
			List<Amortizaciones> tablaFinalVida = new ArrayList<Amortizaciones>();
			List<FmatFtAmortizaMensualidadNivelada> FmatFtAmortizaMensualidadNiveladaVidaList = (List<FmatFtAmortizaMensualidadNivelada>)findByProperties(FmatFtAmortizaMensualidadNivelada.class, "operaciones.idOper = ? and conteoEjecucion = ? and fmatfTCatAccesorioAmortiza.idAccesorio = ? and numeroRecibo >= ? order by idAmortizaMensualidadNivelada asc"
					,datosOperacion.getIdOper(),conteoEjecucion,AccesoriosAmortizacion.SEGURO_VIDA.getId(),reciboInicial);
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
					
					
			if(TipoSeguro.VIDA.getId().equals(tipoSeguro.getId())) {
				
				Long tamanioTablaRenovada  = SiafaConstantes.CERO_LONG;
			    tamanioTablaRenovada = idNumeroRealTablaIncremento;
				
				
				if(TipoRenovacion.INCREMENTO_NORMAL.getId().equals(tipoRenovacion.getId())) {
					
					if(SiafaConstantes.ACTIVO.equals(fmatftMensualidadNivelada.getModoAutomaticoVida())) {
						if(montoUnitarioVida > 0.0){
							mensualidadVidaCompleta = mensualidadManejador.calcularMensualidad(montoUnitarioVida, tamanioTablaRenovada, datosOperacion.getTasaInteres(),datosOperacion.getTasaIva(),0.0,SiafaConstantes.CERO_LONG,0.0);	
						}
						if(montoUnitarioVida > 0.0) {
							recibosListVidaCompleta = generarTablaAmortizacionDoceMeses(datosOperacion.getIdOper(), reciboInicial, fechaInicio, mensualidadVidaCompleta, datosOperacion.getTasaInteres(), datosOperacion.getTasaIva()
									, montoUnitarioVida, extraordinariosDoceMesesVacio);
						}			
						datosOperacion.setSeguroVida(montoUnitarioVida);
						
					}else if(SiafaConstantes.NO_ACTIVO.equals(fmatftMensualidadNivelada.getModoAutomaticoVida())) {
						
						if(montoPrimaPolizaExterna > 0.0){
							mensualidadVidaCompleta = mensualidadManejador.calcularMensualidad(montoPrimaPolizaExterna, tamanioTablaRenovada, datosOperacion.getTasaInteres(),datosOperacion.getTasaIva(),0.0,SiafaConstantes.CERO_LONG,0.0);	
						}
						if(montoPrimaPolizaExterna > 0.0) {
							recibosListVidaCompleta = generarTablaAmortizacionDoceMeses(datosOperacion.getIdOper(), reciboInicial, fechaInicio, mensualidadVidaCompleta, datosOperacion.getTasaInteres(), datosOperacion.getTasaIva()
									, montoPrimaPolizaExterna, extraordinariosDoceMesesVacio);
						}	
						datosOperacion.setSeguroVida(montoPrimaPolizaExterna);
					}
					
				}else if(TipoRenovacion.INCREMENTO_REVERSO.getId().equals(tipoRenovacion.getId())) {
				
					if(montoPrimaPolizaExterna > 0.0){
						mensualidadVidaCompleta = mensualidadManejador.calcularMensualidad(montoPrimaPolizaExterna, tamanioTablaRenovada, datosOperacion.getTasaInteres(),datosOperacion.getTasaIva(),0.0,SiafaConstantes.CERO_LONG,0.0);	
					}
					if(montoPrimaPolizaExterna > 0.0) {
						recibosListVidaCompleta = generarTablaAmortizacionDoceMeses(datosOperacion.getIdOper(), reciboInicial, fechaInicio, mensualidadVidaCompleta, datosOperacion.getTasaInteres(), datosOperacion.getTasaIva()
								, montoPrimaPolizaExterna, extraordinariosDoceMesesVacio);
					}	
					datosOperacion.setSeguroVida(montoPrimaPolizaExterna);
					
				}
								
					Date fechaInicioVida = fechaInicio;
					Date fechaFinalVida = null;

					for (Amortizaciones element : recibosListVidaCompleta) {
						fechaInicioVida = recorrrerFechasContingencia(operaciones.getIdOper(), fechaInicioVida);
						fechaFinalVida = mensualidadManejador.obtenerFechaFin(fechaInicioVida);
						element.setFechaInicio(fechaInicioVida);
						element.setFechaFin(fechaFinalVida);
						fechaInicioVida = FechaUtil.sumarDias(fechaFinalVida, 1);
						fechaInicioVida = recorrrerFechasContingencia(operaciones.getIdOper(), fechaInicioVida);
						fechaFinalVida = FechaUtil.ultimoDiaMes(fechaInicioVida);
					}
					
					if(TipoRenovacion.INCREMENTO_NORMAL.getId().equals(tipoRenovacion.getId())) {
						
						if(!tablaFinalVida.isEmpty()) {
							for (Amortizaciones element : tablaFinalVida) {
									for (Amortizaciones elementVida : recibosListVidaCompleta) {
										if(element.getId().getNumeroRecibo().equals(elementVida.getId().getNumeroRecibo())){
											
											element.setAmortizacion((element.getAmortizacion())+elementVida.getAmortizacion());
											element.setExtra((element.getExtra()+elementVida.getExtra()));
											element.setInsoluto((element.getInsoluto()+elementVida.getInsoluto()));
											element.setInteres((element.getInteres()+elementVida.getInteres()));
											element.setIva((element.getIva()+elementVida.getIva()));
										}
									}
							}
						}
					
					}else if(TipoRenovacion.INCREMENTO_REVERSO.getId().equals(tipoRenovacion.getId())) {
						
						
						
						if(fmatfTContingenciaDetalle != null) {
							
							Long idNiveladaMaximo = 0L;
							
							List<FmatFtNiveladaRangosCoberturas> fmatFtNiveladaRangosCoberturasList = (List<FmatFtNiveladaRangosCoberturas>) findByProperties(FmatFtNiveladaRangosCoberturas.class
									, "operaciones.idOper = ? order by idNiveladaRangos desc  ", datosOperacion.getIdOper());
							if(!fmatFtNiveladaRangosCoberturasList.isEmpty()) {
								for (FmatFtNiveladaRangosCoberturas element : fmatFtNiveladaRangosCoberturasList) {
									idNiveladaMaximo = element.getIdNiveladaRangos();  break;
								}
							}
							
							if(idNiveladaMaximo.equals(idNiveladaRangos)) {
								if(!tablaFinalVida.isEmpty()) {
									for (Amortizaciones element : tablaFinalVida) {
											for (Amortizaciones elementVida : recibosListVidaCompleta) {
												if(element.getId().getNumeroRecibo().equals(elementVida.getId().getNumeroRecibo())){
													
													element.setAmortizacion((element.getAmortizacion())-elementVida.getAmortizacion());
													element.setExtra((element.getExtra()-elementVida.getExtra()));
													element.setInsoluto((element.getInsoluto()-elementVida.getInsoluto()));
													element.setInteres((element.getInteres()-elementVida.getInteres()));
													element.setIva((element.getIva()-elementVida.getIva()));
												}
											}
									}
								}								
							}else {
								
								if(!tablaFinalVida.isEmpty()) {
									for (Amortizaciones element : tablaFinalVida) {
											for (Amortizaciones elementVida : recibosListVidaCompleta) {
												if(element.getId().getNumeroRecibo().equals(elementVida.getId().getNumeroRecibo())){
													
													element.setAmortizacion(0.0);
													element.setExtra(0.0);
													element.setInsoluto(0.0);
													element.setInteres(0.0);
													element.setIva(0.0);
												}
											}
									}
								}
							}

							
						}else {

							if(!tablaFinalVida.isEmpty()) {
								for (Amortizaciones element : tablaFinalVida) {
										for (Amortizaciones elementVida : recibosListVidaCompleta) {
											if(element.getId().getNumeroRecibo().equals(elementVida.getId().getNumeroRecibo())){
												
												element.setAmortizacion(0.0);
												element.setExtra(0.0);
												element.setInsoluto(0.0);
												element.setInteres(0.0);
												element.setIva(0.0);
											}
										}
								}
							}
							
						}
					}
					
					if(!tablaFinalVida.isEmpty()) {
						if(!FmatFtAmortizaMensualidadNiveladaVidaList.isEmpty()) {
							for (FmatFtAmortizaMensualidadNivelada element : FmatFtAmortizaMensualidadNiveladaVidaList) {
								for (Amortizaciones elementVida : tablaFinalVida) {
									if(element.getNumeroRecibo().equals(elementVida.getId().getNumeroRecibo())){
										
										element.setAmortizacion(elementVida.getAmortizacion());
										element.setExtra(elementVida.getExtra());
										element.setInsoluto(elementVida.getInsoluto());
										element.setInteres(elementVida.getInteres());
										element.setIva(elementVida.getIva());
										guardar(element);
									}
								}
							}
						}
					}
			}
										
					
					
			List<Amortizaciones> tablaFinalAuto = new ArrayList<Amortizaciones>();
			List<FmatFtAmortizaMensualidadNivelada> FmatFtAmortizaMensualidadNiveladaAutoList = (List<FmatFtAmortizaMensualidadNivelada>)findByProperties(FmatFtAmortizaMensualidadNivelada.class, "operaciones.idOper = ? and conteoEjecucion = ? and fmatfTCatAccesorioAmortiza.idAccesorio = ? and numeroRecibo >= ? order by idAmortizaMensualidadNivelada asc"
					,datosOperacion.getIdOper(),conteoEjecucion,AccesoriosAmortizacion.SEGURO_AUTO.getId(),reciboInicial);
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
					
					
			if(TipoSeguro.AUTO.getId().equals(tipoSeguro.getId())) {
				
				Long tamanioTablaRenovada  = SiafaConstantes.CERO_LONG;
			    tamanioTablaRenovada = idNumeroRealTablaIncremento;
				
				
				if(TipoRenovacion.INCREMENTO_NORMAL.getId().equals(tipoRenovacion.getId())) {
					
					if(SiafaConstantes.ACTIVO.equals(fmatftMensualidadNivelada.getModoAutomaticoAuto())) {
						if(montoRecibosSubsecuentes > 0.0){
							mensualidadAutoCompleta = mensualidadManejador.calcularMensualidad(montoRecibosSubsecuentes, tamanioTablaRenovada, datosOperacion.getTasaInteres(),datosOperacion.getTasaIva(),0.0,SiafaConstantes.CERO_LONG,0.0);	
						}
						if(montoRecibosSubsecuentes > 0.0) {
							recibosListAutoCompleta = generarTablaAmortizacionDoceMeses(datosOperacion.getIdOper(), reciboInicial, fechaInicio, mensualidadAutoCompleta, datosOperacion.getTasaInteres(), datosOperacion.getTasaIva()
									, montoRecibosSubsecuentes, extraordinariosDoceMesesVacio);
						}		
						datosOperacion.setSeguroAuto(montoRecibosSubsecuentes);
					}else if(SiafaConstantes.NO_ACTIVO.equals(fmatftMensualidadNivelada.getModoAutomaticoAuto())) {
						
						if(montoPrimaPolizaExterna > 0.0){
							mensualidadAutoCompleta = mensualidadManejador.calcularMensualidad(montoPrimaPolizaExterna, tamanioTablaRenovada, datosOperacion.getTasaInteres(),datosOperacion.getTasaIva(),0.0,SiafaConstantes.CERO_LONG,0.0);	
						}
						if(montoPrimaPolizaExterna > 0.0) {
							recibosListAutoCompleta = generarTablaAmortizacionDoceMeses(datosOperacion.getIdOper(), reciboInicial, fechaInicio, mensualidadAutoCompleta, datosOperacion.getTasaInteres(), datosOperacion.getTasaIva()
									, montoPrimaPolizaExterna, extraordinariosDoceMesesVacio);
						}
						datosOperacion.setSeguroAuto(montoPrimaPolizaExterna);
						
					}
					
				}else if(TipoRenovacion.INCREMENTO_REVERSO.getId().equals(tipoRenovacion.getId())) {
					
					if(montoPrimaPolizaExterna > 0.0){
						mensualidadAutoCompleta = mensualidadManejador.calcularMensualidad(montoPrimaPolizaExterna, tamanioTablaRenovada, datosOperacion.getTasaInteres(),datosOperacion.getTasaIva(),0.0,SiafaConstantes.CERO_LONG,0.0);	
					}
					if(montoPrimaPolizaExterna > 0.0) {
						recibosListAutoCompleta = generarTablaAmortizacionDoceMeses(datosOperacion.getIdOper(), reciboInicial, fechaInicio, mensualidadAutoCompleta, datosOperacion.getTasaInteres(), datosOperacion.getTasaIva()
								, montoPrimaPolizaExterna, extraordinariosDoceMesesVacio);
					}
					datosOperacion.setSeguroAuto(montoPrimaPolizaExterna);
				}
								
				Date fechaInicioAuto = fechaInicio;
				Date fechaFinalAuto = null;

				for (Amortizaciones element : recibosListAutoCompleta) {
					fechaInicioAuto = recorrrerFechasContingencia(operaciones.getIdOper(), fechaInicioAuto);
					fechaFinalAuto = mensualidadManejador.obtenerFechaFin(fechaInicioAuto);
					element.setFechaInicio(fechaInicioAuto);
					element.setFechaFin(fechaFinalAuto);
					fechaInicioAuto = FechaUtil.sumarDias(fechaFinalAuto, 1);
					fechaInicioAuto = recorrrerFechasContingencia(operaciones.getIdOper(), fechaInicioAuto);
					fechaFinalAuto = FechaUtil.ultimoDiaMes(fechaInicioAuto);
				}
				
				if(TipoRenovacion.INCREMENTO_NORMAL.getId().equals(tipoRenovacion.getId())) {
					
					if(!tablaFinalAuto.isEmpty()) {
						for (Amortizaciones element : tablaFinalAuto) {
								for (Amortizaciones elementAuto : recibosListAutoCompleta) {
									if(element.getId().getNumeroRecibo().equals(elementAuto.getId().getNumeroRecibo())){
										
										element.setAmortizacion((element.getAmortizacion())+elementAuto.getAmortizacion());
										element.setExtra((element.getExtra()+elementAuto.getExtra()));
										element.setInsoluto((element.getInsoluto()+elementAuto.getInsoluto()));
										element.setInteres((element.getInteres()+elementAuto.getInteres()));
										element.setIva((element.getIva()+elementAuto.getIva()));
									}
								}
						}
					}
				
				}else if(TipoRenovacion.INCREMENTO_REVERSO.getId().equals(tipoRenovacion.getId())) {
		
					if(fmatfTContingenciaDetalle != null) {
						
						Long idNiveladaMaximo = 0L;
						
						List<FmatFtNiveladaRangosCoberturas> fmatFtNiveladaRangosCoberturasList = (List<FmatFtNiveladaRangosCoberturas>) findByProperties(FmatFtNiveladaRangosCoberturas.class
								, "operaciones.idOper = ? order by idNiveladaRangos desc  ", datosOperacion.getIdOper());
						if(!fmatFtNiveladaRangosCoberturasList.isEmpty()) {
							for (FmatFtNiveladaRangosCoberturas element : fmatFtNiveladaRangosCoberturasList) {
								idNiveladaMaximo = element.getIdNiveladaRangos();  break;
							}
						}
						
						if(idNiveladaMaximo.equals(idNiveladaRangos)) {
							if(!tablaFinalAuto.isEmpty()) {
								for (Amortizaciones element : tablaFinalAuto) {
										for (Amortizaciones elementAuto : recibosListAutoCompleta) {
											if(element.getId().getNumeroRecibo().equals(elementAuto.getId().getNumeroRecibo())){
												
												element.setAmortizacion((element.getAmortizacion())-elementAuto.getAmortizacion());
												element.setExtra((element.getExtra()-elementAuto.getExtra()));
												element.setInsoluto((element.getInsoluto()-elementAuto.getInsoluto()));
												element.setInteres((element.getInteres()-elementAuto.getInteres()));
												element.setIva((element.getIva()-elementAuto.getIva()));
											}
										}
								}
							}								
						}else {
							
							if(!tablaFinalAuto.isEmpty()) {
								for (Amortizaciones element : tablaFinalAuto) {
										for (Amortizaciones elementAuto : recibosListAutoCompleta) {
											if(element.getId().getNumeroRecibo().equals(elementAuto.getId().getNumeroRecibo())){
												
												element.setAmortizacion(0.0);
												element.setExtra(0.0);
												element.setInsoluto(0.0);
												element.setInteres(0.0);
												element.setIva(0.0);
											}
										}
								}
							}
					}
				}else {
					
					if(!tablaFinalAuto.isEmpty()) {
						for (Amortizaciones element : tablaFinalAuto) {
								for (Amortizaciones elementAuto : recibosListAutoCompleta) {
									if(element.getId().getNumeroRecibo().equals(elementAuto.getId().getNumeroRecibo())){
										
										element.setAmortizacion(0.0);
										element.setExtra(0.0);
										element.setInsoluto(0.0);
										element.setInteres(0.0);
										element.setIva(0.0);
									}
								}
						}
					}	
				}
				}
					
				
				if(!tablaFinalAuto.isEmpty()) {
					if(!FmatFtAmortizaMensualidadNiveladaAutoList.isEmpty()) {
						for (FmatFtAmortizaMensualidadNivelada element : FmatFtAmortizaMensualidadNiveladaAutoList) {
							for (Amortizaciones elementAuto : tablaFinalAuto) {
								if(element.getNumeroRecibo().equals(elementAuto.getId().getNumeroRecibo())){
									
									element.setAmortizacion(elementAuto.getAmortizacion());
									element.setExtra(elementAuto.getExtra());
									element.setInsoluto(elementAuto.getInsoluto());
									element.setInteres(elementAuto.getInteres());
									element.setIva(elementAuto.getIva());
									guardar(element);
								}
							}
						}
					}
				}
				
				
			}
					
			//tabla principal base para pegar en tabla clon
			List<Amortizaciones> tablaBaseClonada = new ArrayList<Amortizaciones>();
			
			if(!recibosList.isEmpty()){
				for (Amortizaciones element : recibosList) {
					
					Amortizaciones pagoBean = new Amortizaciones();
					
					pagoBean.setId(new AmortizacionesId());
					pagoBean.getId().setNumeroRecibo(element.getNumeroRecibo());
					pagoBean.getId().setOperaciones((element.getId().getOperaciones()));
					pagoBean.getId().setIdOPer(element.getIdOper());
					pagoBean.setInsoluto(element.getInsoluto());
					pagoBean.setAmortizacion(element.getAmortizacion());
					pagoBean.setInteres(element.getInteres());
					pagoBean.setIva(element.getIva());
					pagoBean.setExtra(element.getExtra());
					pagoBean.setFechaFin(element.getFechaFin());
					pagoBean.setFechaInicio(element.getFechaInicio());
					pagoBean.setCatStatusRecibo(element.getCatStatusRecibo());
					pagoBean.setCatTiposAmortizacion(element.getCatTiposAmortizacion());
					pagoBean.setProvision(element.getProvision());
					pagoBean.setComisionCedida(element.getComisionCedida());
					tablaBaseClonada.add(pagoBean);
				}
			}
			System.out.println("sumar tabla base con tabla vida......................................");
						
			//suma por recibo de tabla base contra tabla de vida
			for (Amortizaciones element : recibosList) {
				for (Amortizaciones elementVida : tablaFinalVida) {
					if(element.getId().getNumeroRecibo().equals(elementVida.getId().getNumeroRecibo())){
						element.setAmortizacion((element.getAmortizacion())+elementVida.getAmortizacion());
						if(element.getExtra() !=null) {
							if(elementVida.getExtra() !=null) {
								element.setExtra((element.getExtra()+elementVida.getExtra()));
							}	
						}
						element.setInsoluto((element.getInsoluto()+elementVida.getInsoluto()));
						element.setInteres((element.getInteres()+elementVida.getInteres()));
						element.setIva((element.getIva()+elementVida.getIva()));
					}
				}
			}
	
			System.out.println("sumar tabla base con tabla auto......................................");
	
			//suma por recibo de tabla base contra tabla de auto
			for (Amortizaciones element : recibosList) {
				for (Amortizaciones elementAuto : tablaFinalAuto) {
					if(element.getId().getNumeroRecibo().equals(elementAuto.getId().getNumeroRecibo())){
						element.setAmortizacion((element.getAmortizacion())+elementAuto.getAmortizacion());
						if(element.getExtra() !=null) {
							if(elementAuto.getExtra() !=null) {
								element.setExtra((element.getExtra()+elementAuto.getExtra()));
							}	
						}
						element.setInsoluto((element.getInsoluto()+elementAuto.getInsoluto()));
						element.setInteres((element.getInteres()+elementAuto.getInteres()));
						element.setIva((element.getIva()+elementAuto.getIva()));
					}
				}
			}
						
					
			//setear saldos de penultimo registro de memoria para principal, comsion x apertura de forma separada
			List<FmatFtBitMensualidadNivelada> FmatFtBitMensualidadNiveladaRemoverRegistroList = (List<FmatFtBitMensualidadNivelada>) findByProperties(FmatFtBitMensualidadNivelada.class
					, "prospectoOperaciones.idProsOper = ? order by idBitMensualidadNivelada desc ",prospectoOperaciones.getIdProsOper());
			if(!FmatFtBitMensualidadNiveladaRemoverRegistroList.isEmpty()) {
				for (FmatFtBitMensualidadNivelada element : FmatFtBitMensualidadNiveladaRemoverRegistroList) {
					if(element.getInsolutoPrincipal() != null) {
						datosOperacion.setPrincipal(element.getInsolutoPrincipal()==null?0.0:element.getInsolutoPrincipal());
					}
					if(element.getInsolutoComisionApertura() != null) {
						datosOperacion.setComisionApertura(element.getInsolutoComisionApertura()==null?0.0:element.getInsolutoComisionApertura());
					}
					if(element.getInsolutoComisionAperturaIva() != null) {
						datosOperacion.setIvaComisionApertura(element.getInsolutoComisionAperturaIva()==null?0.0:element.getInsolutoComisionAperturaIva());
					}
					break;	
				}
			}
					
					
		    List<FmatfTAmortizacionesDetalle> detalleList = new ArrayList<FmatfTAmortizacionesDetalle>();
		    
			List<FmatfTAmortizacionesDetalle> detalleListPrincipal = amortizacionProporcionesManejador.generarDetalleTablaAmortizacion(datosOperacion, tablaBaseClonada,TipoAmortizacionDetalle.PRINCIPAL_NIVELADA_TABLA.getId());
			List<FmatfTAmortizacionesDetalle> detalleListVida = amortizacionProporcionesManejador.generarDetalleTablaAmortizacion(datosOperacion, tablaFinalVida,TipoAmortizacionDetalle.VIDA_NIVELADA_TABLA.getId());
			List<FmatfTAmortizacionesDetalle> detalleListAuto = amortizacionProporcionesManejador.generarDetalleTablaAmortizacion(datosOperacion, tablaFinalAuto,TipoAmortizacionDetalle.AUTO_NIVELADA_TABLA.getId());
			
			
			System.out.println("PINTA EL DETALLE DE PRINCIPAL");
			
			for (FmatfTAmortizacionesDetalle element : detalleListPrincipal) {
				System.out.println(""+element.getId().getNumeroRecibo()+" : "+element.getId().getIdAccesorio()+" : "+Parser.round2(element.getInsoluto())+" : "+Parser.round2(element.getCapital())+" : "+Parser.round2(element.getInteres())+" : "+Parser.round2(element.getIva())+" : "+Parser.round2(element.getExtraordinario())+" : "+Parser.round2(element.getCapital()+Parser.round2(element.getInteres()+Parser.round2(element.getIva()+Parser.round2(element.getExtraordinario())))));
			}
				
			//SUMA DE TABLA DETALLE PRINCIPAL CONTRA TABLA DETALLE VIDA
			if(!detalleListPrincipal.isEmpty()) {
				if(!detalleListVida.isEmpty()) {
					for (FmatfTAmortizacionesDetalle element : detalleListPrincipal) {
						for (FmatfTAmortizacionesDetalle elementVida : detalleListVida) {
							if(element.getId().getNumeroRecibo().equals(elementVida.getId().getNumeroRecibo())) {
								if(element.getId().getIdAccesorio().equals(elementVida.getId().getIdAccesorio())) {
									element.setCapital( element.getCapital() + elementVida.getCapital() );
									element.setInsoluto( element.getInsoluto() + elementVida.getInsoluto() );
									element.setInteres( element.getInteres() + elementVida.getInteres() );
									element.setIva(element.getIva() + elementVida.getIva() );
									element.setExtraordinario( element.getExtraordinario() + elementVida.getExtraordinario() );
								}
							}
						}
					}
				}
			}
			//SUMA DE TABLA DETALLE PRINCIPAL CONTRA TABLA DETALLE VIDA
			if(!detalleListPrincipal.isEmpty()) {
				if(!detalleListAuto.isEmpty()) {
					for (FmatfTAmortizacionesDetalle element : detalleListPrincipal) {
						for (FmatfTAmortizacionesDetalle elementAuto : detalleListAuto) {
							if(element.getId().getNumeroRecibo().equals(elementAuto.getId().getNumeroRecibo())) {
								if(element.getId().getIdAccesorio().equals(elementAuto.getId().getIdAccesorio())) {
									element.setCapital( element.getCapital() + elementAuto.getCapital() );
									element.setInsoluto( element.getInsoluto() + elementAuto.getInsoluto() );
									element.setInteres( element.getInteres() + elementAuto.getInteres() );
									element.setIva(element.getIva() + elementAuto.getIva() );
									element.setExtraordinario( element.getExtraordinario() + elementAuto.getExtraordinario() );
								}
							}
						}
					}
				}
			}
				
			System.out.println("PINTA EL DETALLE DE VIDA");
		
			for (FmatfTAmortizacionesDetalle element : detalleListVida) {
				System.out.println(""+element.getId().getNumeroRecibo()+" : "+element.getId().getIdAccesorio()+" : "+Parser.round2(element.getInsoluto())+" : "+Parser.round2(element.getCapital())+" : "+Parser.round2(element.getInteres())+" : "+Parser.round2(element.getIva())+" : "+Parser.round2(element.getExtraordinario())+" : "+Parser.round2(element.getCapital()+Parser.round2(element.getInteres()+Parser.round2(element.getIva()+Parser.round2(element.getExtraordinario())))));
			}
			System.out.println("PINTA EL DETALLE DE AUTO");
			
			for (FmatfTAmortizacionesDetalle element : detalleListAuto) {
				System.out.println(""+element.getId().getNumeroRecibo()+" : "+element.getId().getIdAccesorio()+" : "+Parser.round2(element.getInsoluto())+" : "+Parser.round2(element.getCapital())+" : "+Parser.round2(element.getInteres())+" : "+Parser.round2(element.getIva())+" : "+Parser.round2(element.getExtraordinario())+" : "+Parser.round2(element.getCapital()+Parser.round2(element.getInteres()+Parser.round2(element.getIva()+Parser.round2(element.getExtraordinario())))));
			}
			System.out.println("PINTA EL DETALLE DE SUMADO FINAL");
			
			for (FmatfTAmortizacionesDetalle element : detalleListPrincipal) {
				System.out.println(""+element.getId().getNumeroRecibo()+" : "+element.getId().getIdAccesorio()+" : "+Parser.round2(element.getInsoluto())+" : "+Parser.round2(element.getCapital())+" : "+Parser.round2(element.getInteres())+" : "+Parser.round2(element.getIva())+" : "+Parser.round2(element.getExtraordinario())+" : "+Parser.round2(element.getCapital()+Parser.round2(element.getInteres()+Parser.round2(element.getIva()+Parser.round2(element.getExtraordinario())))));
			}
			
			detalleList = detalleListPrincipal;
			
			List<FmatfTRelAmortizaSeguro> lstRelAmorSeg = (List<FmatfTRelAmortizaSeguro>) findByProperties(FmatfTRelAmortizaSeguro.class, "id.idOper = ? and id.numeroRecibo = ? ", datosOperacion.getIdOper(), reciboInicial);
			
			for (Amortizaciones amortizaciones : recibosList) {	
				
				if(!lstRelAmorSeg.isEmpty()){
					if(amortizaciones.getId().getNumeroRecibo().equals(lstRelAmorSeg.get(0).getId().getNumeroRecibo())){
						fusionar(amortizaciones);
					}else{
						insertar(amortizaciones);							
					}
				}else{
					insertar(amortizaciones);
				}
		
			}
			
			for (FmatfTAmortizacionesDetalle fmatfTAmortizacionesDetalle : detalleList) {
				
				if(!lstRelAmorSeg.isEmpty()){
					if(fmatfTAmortizacionesDetalle.getId().getNumeroRecibo().equals(lstRelAmorSeg.get(0).getId().getNumeroRecibo())){
						fusionar(fmatfTAmortizacionesDetalle);
					}else{
						insertar(fmatfTAmortizacionesDetalle);							
					}
				}else{
					insertar(fmatfTAmortizacionesDetalle);
				}
				
			}			
			
			System.out.println("termino proceso de guardarTablasAmortizacionNiveladaIncremento");
				
			

		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al guardar tabla de guardarTablasAmortizacionNiveladaIncremento");
		}
	}
	
	
	
	
	
	
	
	
	
	
	//REVERSO
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.amortizador.detalle.AmortizacionDetalleService#guardarTablasAmortizacion(finanmadrid.persistencia.pojo.SqlDatosOperacion, java.lang.Long, java.util.Date, java.lang.Long, java.lang.Double)
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void guardarTablasAmortizacion(SqlDatosOperacion datosOperacion, Long reciboInicial, Date fechaInicio, Long plazo, Double mensualidad) throws FinanMadridException, ValidationException {
		log.debug("Generando tabla de amortización...");
		try {
			
			Double insoluto = 0.0;
			
			Operaciones operaciones =  (Operaciones) findUniqueByProperties(Operaciones.class, "idOper = ? ", datosOperacion.getIdOper());
			ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ",operaciones.getProspectoOperaciones().getIdProsOper());
			
			Long conteoEjecucion = SiafaConstantes.CERO_LONG;
			
			if(TipoPolizaCotizador.ANUAL_NIVELADO.getId().equals(prospectoOperaciones.getFmatfTCatTipoPoliza().getIdTipoPoliza())){
					
					// control de ultima ejecucion de tablas de amortizacion historica
					List<FmatFtAmortizaMensualidadNivelada> ultimoRegistroConteoEjecucionLista = (List<FmatFtAmortizaMensualidadNivelada>)findByProperties(FmatFtAmortizaMensualidadNivelada.class, "operaciones.idOper = ? order by idAmortizaMensualidadNivelada desc",datosOperacion.getIdOper());
					if(!ultimoRegistroConteoEjecucionLista.isEmpty()) {
						for (FmatFtAmortizaMensualidadNivelada element : ultimoRegistroConteoEjecucionLista) {
								if(element.getConteoEjecucion() != null){
									conteoEjecucion = element.getConteoEjecucion();
									break;
							}
						}
					}
					
					// consulta y seteo de saldos de vida y auto
					SaldosTablaReversoMemoriaNiveladosSqlFilter  filter =new SaldosTablaReversoMemoriaNiveladosSqlFilter(datosOperacion.getIdOper(), reciboInicial,conteoEjecucion-SiafaConstantes.UNO_LONG);
					List <SqlSaldosVidaAutoCapital> datosAutoVidaCapitalSumadoList = (List <SqlSaldosVidaAutoCapital>) filterService.findBySqlFilter(filter);
					
					if(!datosAutoVidaCapitalSumadoList.isEmpty()) {
						for (SqlSaldosVidaAutoCapital element : datosAutoVidaCapitalSumadoList) {
							datosOperacion.setSeguroAuto(element.getSaldoCapitalAuto()==null?0.0:element.getSaldoCapitalAuto());
							datosOperacion.setSeguroVida(element.getSaldoCapitalVida()==null?0.0:element.getSaldoCapitalVida());
						}
					}
					
					//copiar tablas historicas de principal, vida y auto
					List<Amortizaciones> recibosList = new ArrayList<Amortizaciones>();
					List<FmatFtAmortizaMensualidadNivelada> FmatFtAmortizaMensualidadNiveladaPrincipalList = (List<FmatFtAmortizaMensualidadNivelada>)findByProperties(FmatFtAmortizaMensualidadNivelada.class, "operaciones.idOper = ? and conteoEjecucion = ? and fmatfTCatAccesorioAmortiza.idAccesorio = ? and numeroRecibo >= ? order by idAmortizaMensualidadNivelada asc",datosOperacion.getIdOper(),conteoEjecucion-SiafaConstantes.UNO_LONG,AccesoriosAmortizacion.PRINCIPAL.getId(),reciboInicial);
					if(!FmatFtAmortizaMensualidadNiveladaPrincipalList.isEmpty()) {
						for (FmatFtAmortizaMensualidadNivelada element : FmatFtAmortizaMensualidadNiveladaPrincipalList) {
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
									recibosList.add(amortiza);
								}
						}
					}		
					
					List<Amortizaciones> tablaFinalVida = new ArrayList<Amortizaciones>();
					List<FmatFtAmortizaMensualidadNivelada> FmatFtAmortizaMensualidadNiveladaVidaList = (List<FmatFtAmortizaMensualidadNivelada>)findByProperties(FmatFtAmortizaMensualidadNivelada.class, "operaciones.idOper = ? and conteoEjecucion = ? and fmatfTCatAccesorioAmortiza.idAccesorio = ? and numeroRecibo >= ? order by idAmortizaMensualidadNivelada asc",datosOperacion.getIdOper(),conteoEjecucion-SiafaConstantes.UNO_LONG,AccesoriosAmortizacion.SEGURO_VIDA.getId(),reciboInicial);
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
					
					List<Amortizaciones> tablaFinalAuto = new ArrayList<Amortizaciones>();
					List<FmatFtAmortizaMensualidadNivelada> FmatFtAmortizaMensualidadNiveladaAutoList = (List<FmatFtAmortizaMensualidadNivelada>)findByProperties(FmatFtAmortizaMensualidadNivelada.class, "operaciones.idOper = ? and conteoEjecucion = ? and fmatfTCatAccesorioAmortiza.idAccesorio = ? and numeroRecibo >= ? order by idAmortizaMensualidadNivelada asc",datosOperacion.getIdOper(),conteoEjecucion-SiafaConstantes.UNO_LONG,AccesoriosAmortizacion.SEGURO_AUTO.getId(),reciboInicial);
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
	
					//tabla principal base para pegar en tabla clon
					List<Amortizaciones> tablaBaseClonada = new ArrayList<Amortizaciones>();
					
					if(!recibosList.isEmpty()){
						for (Amortizaciones element : recibosList) {
							
							Amortizaciones pagoBean = new Amortizaciones();
							
							pagoBean.setId(new AmortizacionesId());
							pagoBean.getId().setNumeroRecibo(element.getNumeroRecibo());
							pagoBean.getId().setOperaciones((element.getId().getOperaciones()));
							pagoBean.getId().setIdOPer(element.getIdOper());
							pagoBean.setInsoluto(element.getInsoluto());
							pagoBean.setAmortizacion(element.getAmortizacion());
							pagoBean.setInteres(element.getInteres());
							pagoBean.setIva(element.getIva());
							pagoBean.setExtra(element.getExtra());
							pagoBean.setFechaFin(element.getFechaFin());
							pagoBean.setFechaInicio(element.getFechaInicio());
							pagoBean.setCatStatusRecibo(element.getCatStatusRecibo());
							pagoBean.setCatTiposAmortizacion(element.getCatTiposAmortizacion());
							pagoBean.setProvision(element.getProvision());
							pagoBean.setComisionCedida(element.getComisionCedida());
							tablaBaseClonada.add(pagoBean);
						}
					}
					System.out.println("sumar tabla base con tabla vida......................................");
					
					//suma por recibo de tabla base contra tabla de vida
					for (Amortizaciones element : recibosList) {
						for (Amortizaciones elementVida : tablaFinalVida) {
							if(element.getId().getNumeroRecibo().equals(elementVida.getId().getNumeroRecibo())){
								element.setAmortizacion((element.getAmortizacion())+elementVida.getAmortizacion());
								if(element.getExtra() !=null) {
									if(elementVida.getExtra() !=null) {
										element.setExtra((element.getExtra()+elementVida.getExtra()));
									}	
								}
								element.setInsoluto((element.getInsoluto()+elementVida.getInsoluto()));
								element.setInteres((element.getInteres()+elementVida.getInteres()));
								element.setIva((element.getIva()+elementVida.getIva()));
							}
						}
					}
			
					System.out.println("sumar tabla base con tabla auto......................................");
	
					//suma por recibo de tabla base contra tabla de auto
					for (Amortizaciones element : recibosList) {
						for (Amortizaciones elementAuto : tablaFinalAuto) {
							if(element.getId().getNumeroRecibo().equals(elementAuto.getId().getNumeroRecibo())){
								element.setAmortizacion((element.getAmortizacion())+elementAuto.getAmortizacion());
								if(element.getExtra() !=null) {
									if(elementAuto.getExtra() !=null) {
										element.setExtra((element.getExtra()+elementAuto.getExtra()));
									}	
								}
								element.setInsoluto((element.getInsoluto()+elementAuto.getInsoluto()));
								element.setInteres((element.getInteres()+elementAuto.getInteres()));
								element.setIva((element.getIva()+elementAuto.getIva()));
							}
						}
					}
					
					System.out.println("remover tablas con memoria ");
					//REMOVER ultima ejecucion tabla de historico
				
					List<FmatFtAmortizaMensualidadNivelada> amortizaMensualidadNiveladaRemover = new ArrayList<FmatFtAmortizaMensualidadNivelada>();
					amortizaMensualidadNiveladaRemover = (List<FmatFtAmortizaMensualidadNivelada>)findByProperties(FmatFtAmortizaMensualidadNivelada.class, "operaciones.idOper = ? and conteoEjecucion = ? order by idAmortizaMensualidadNivelada asc",datosOperacion.getIdOper(),conteoEjecucion);

					if(!amortizaMensualidadNiveladaRemover.isEmpty()) {
						for (FmatFtAmortizaMensualidadNivelada element : amortizaMensualidadNiveladaRemover) {
								eliminar(element);
						}
					}
						
					//REMOVER ultima ejecucion de tabla de memoria
					//setear saldos de penultimo registro de memoria para principal, comsion x apertura de forma separada
					Long conteoBitacora = SiafaConstantes.CERO_LONG;
					List<FmatFtBitMensualidadNivelada> FmatFtBitMensualidadNiveladaRemoverRegistroList = (List<FmatFtBitMensualidadNivelada>) findByProperties(FmatFtBitMensualidadNivelada.class, "prospectoOperaciones.idProsOper = ? order by idBitMensualidadNivelada desc ",prospectoOperaciones.getIdProsOper());
					if(!FmatFtBitMensualidadNiveladaRemoverRegistroList.isEmpty()) {
						for (FmatFtBitMensualidadNivelada element : FmatFtBitMensualidadNiveladaRemoverRegistroList) {

								conteoBitacora++;
								
								if(conteoBitacora.equals(SiafaConstantes.UNO_LONG)) {
									eliminar(element);	
								}
								if(conteoBitacora.equals(SiafaConstantes.DOS_LONG)) {
									
									if(element.getInsolutoPrincipal() != null) {
										datosOperacion.setPrincipal(element.getInsolutoPrincipal()==null?0.0:element.getInsolutoPrincipal());
									}
									if(element.getInsolutoComisionApertura() != null) {
										datosOperacion.setComisionApertura(element.getInsolutoComisionApertura()==null?0.0:element.getInsolutoComisionApertura());
									}
									if(element.getInsolutoComisionAperturaIva() != null) {
										datosOperacion.setIvaComisionApertura(element.getInsolutoComisionAperturaIva()==null?0.0:element.getInsolutoComisionAperturaIva());
									}
									break;	
								}
						}
					}
					  
					for (Amortizaciones element : recibosList) {
						System.out.println(""+element.getId().getNumeroRecibo()+" : "+"1"+" : "+Parser.round2(element.getInsoluto())+" : "+Parser.round2(element.getAmortizacion())+" : "+Parser.round2(element.getInteres())+" : "+Parser.round2(element.getIva())+" : "+Parser.round2(element.getExtra())+" : "+Parser.round2(element.getAmortizacion()+Parser.round2(element.getInteres()+Parser.round2(element.getIva()+Parser.round2(element.getExtra())))));
					}
					
				    List<FmatfTAmortizacionesDetalle> detalleList = new ArrayList<FmatfTAmortizacionesDetalle>();
				    
					List<FmatfTAmortizacionesDetalle> detalleListPrincipal = amortizacionProporcionesManejador.generarDetalleTablaAmortizacion(datosOperacion, tablaBaseClonada,TipoAmortizacionDetalle.PRINCIPAL_NIVELADA_TABLA.getId());
					List<FmatfTAmortizacionesDetalle> detalleListVida = amortizacionProporcionesManejador.generarDetalleTablaAmortizacion(datosOperacion, tablaFinalVida,TipoAmortizacionDetalle.VIDA_NIVELADA_TABLA.getId());
					List<FmatfTAmortizacionesDetalle> detalleListAuto = amortizacionProporcionesManejador.generarDetalleTablaAmortizacion(datosOperacion, tablaFinalAuto,TipoAmortizacionDetalle.AUTO_NIVELADA_TABLA.getId());
					
					
					System.out.println("PINTA EL DETALLE DE PRINCIPAL");
					
					for (FmatfTAmortizacionesDetalle element : detalleListPrincipal) {
						System.out.println(""+element.getId().getNumeroRecibo()+" : "+element.getId().getIdAccesorio()+" : "+Parser.round2(element.getInsoluto())+" : "+Parser.round2(element.getCapital())+" : "+Parser.round2(element.getInteres())+" : "+Parser.round2(element.getIva())+" : "+Parser.round2(element.getExtraordinario())+" : "+Parser.round2(element.getCapital()+Parser.round2(element.getInteres()+Parser.round2(element.getIva()+Parser.round2(element.getExtraordinario())))));
					}
						
					//SUMA DE TABLA DETALLE PRINCIPAL CONTRA TABLA DETALLE VIDA
					if(!detalleListPrincipal.isEmpty()) {
						if(!detalleListVida.isEmpty()) {
							for (FmatfTAmortizacionesDetalle element : detalleListPrincipal) {
								for (FmatfTAmortizacionesDetalle elementVida : detalleListVida) {
									if(element.getId().getNumeroRecibo().equals(elementVida.getId().getNumeroRecibo())) {
										if(element.getId().getIdAccesorio().equals(elementVida.getId().getIdAccesorio())) {
											element.setCapital( element.getCapital() + elementVida.getCapital() );
											element.setInsoluto( element.getInsoluto() + elementVida.getInsoluto() );
											element.setInteres( element.getInteres() + elementVida.getInteres() );
											element.setIva(element.getIva() + elementVida.getIva() );
											element.setExtraordinario( element.getExtraordinario() + elementVida.getExtraordinario() );
										}
									}
								}
							}
						}
					}
					//SUMA DE TABLA DETALLE PRINCIPAL CONTRA TABLA DETALLE VIDA
					if(!detalleListPrincipal.isEmpty()) {
						if(!detalleListAuto.isEmpty()) {
							for (FmatfTAmortizacionesDetalle element : detalleListPrincipal) {
								for (FmatfTAmortizacionesDetalle elementAuto : detalleListAuto) {
									if(element.getId().getNumeroRecibo().equals(elementAuto.getId().getNumeroRecibo())) {
										if(element.getId().getIdAccesorio().equals(elementAuto.getId().getIdAccesorio())) {
											element.setCapital( element.getCapital() + elementAuto.getCapital() );
											element.setInsoluto( element.getInsoluto() + elementAuto.getInsoluto() );
											element.setInteres( element.getInteres() + elementAuto.getInteres() );
											element.setIva(element.getIva() + elementAuto.getIva() );
											element.setExtraordinario( element.getExtraordinario() + elementAuto.getExtraordinario() );
										}
									}
								}
							}
						}
					}
						
						System.out.println("PINTA EL DETALLE DE VIDA");
	
						for (FmatfTAmortizacionesDetalle element : detalleListVida) {
							System.out.println(""+element.getId().getNumeroRecibo()+" : "+element.getId().getIdAccesorio()+" : "+Parser.round2(element.getInsoluto())+" : "+Parser.round2(element.getCapital())+" : "+Parser.round2(element.getInteres())+" : "+Parser.round2(element.getIva())+" : "+Parser.round2(element.getExtraordinario())+" : "+Parser.round2(element.getCapital()+Parser.round2(element.getInteres()+Parser.round2(element.getIva()+Parser.round2(element.getExtraordinario())))));
						}
						System.out.println("PINTA EL DETALLE DE AUTO");
						
						for (FmatfTAmortizacionesDetalle element : detalleListAuto) {
							System.out.println(""+element.getId().getNumeroRecibo()+" : "+element.getId().getIdAccesorio()+" : "+Parser.round2(element.getInsoluto())+" : "+Parser.round2(element.getCapital())+" : "+Parser.round2(element.getInteres())+" : "+Parser.round2(element.getIva())+" : "+Parser.round2(element.getExtraordinario())+" : "+Parser.round2(element.getCapital()+Parser.round2(element.getInteres()+Parser.round2(element.getIva()+Parser.round2(element.getExtraordinario())))));
						}
						System.out.println("PINTA EL DETALLE DE SUMADO FINAL");
						
						for (FmatfTAmortizacionesDetalle element : detalleListPrincipal) {
							System.out.println(""+element.getId().getNumeroRecibo()+" : "+element.getId().getIdAccesorio()+" : "+Parser.round2(element.getInsoluto())+" : "+Parser.round2(element.getCapital())+" : "+Parser.round2(element.getInteres())+" : "+Parser.round2(element.getIva())+" : "+Parser.round2(element.getExtraordinario())+" : "+Parser.round2(element.getCapital()+Parser.round2(element.getInteres()+Parser.round2(element.getIva()+Parser.round2(element.getExtraordinario())))));
						}
						
						detalleList = detalleListPrincipal;
						
						List<FmatfTRelAmortizaSeguro> lstRelAmorSeg = (List<FmatfTRelAmortizaSeguro>) findByProperties(FmatfTRelAmortizaSeguro.class, "id.idOper = ? and id.numeroRecibo = ? ", datosOperacion.getIdOper(), reciboInicial);
						
						for (Amortizaciones amortizaciones : recibosList) {	
							
							if(!lstRelAmorSeg.isEmpty()){
								if(amortizaciones.getId().getNumeroRecibo().equals(lstRelAmorSeg.get(0).getId().getNumeroRecibo())){
									fusionar(amortizaciones);
								}else{
									insertar(amortizaciones);							
								}
							}else{
								insertar(amortizaciones);
							}
	
						}
						
						for (FmatfTAmortizacionesDetalle fmatfTAmortizacionesDetalle : detalleList) {
							
							if(!lstRelAmorSeg.isEmpty()){
								if(fmatfTAmortizacionesDetalle.getId().getNumeroRecibo().equals(lstRelAmorSeg.get(0).getId().getNumeroRecibo())){
									fusionar(fmatfTAmortizacionesDetalle);
								}else{
									insertar(fmatfTAmortizacionesDetalle);							
								}
							}else{
								insertar(fmatfTAmortizacionesDetalle);
							}
							
						}			
						
						System.out.println("termino proceso de aplicacion de cobros reduccion de plazo");
				
			}else {
			
			insoluto = datosOperacion.getPrincipal() + datosOperacion.getSeguroVida() + datosOperacion.getSeguroAuto() + datosOperacion.getComisionApertura() + datosOperacion.getIvaComisionApertura(); 

			if (Parser.redondear(insoluto) > 0) {
				
				Map<Date,Double> extraordinarios = consultasAmortizacionesManejador.obtenerPagosExtraordinadios(datosOperacion.getIdOper(), fechaInicio);						
				List<Amortizaciones> recibosList = super.generarTablaAmortizacion(datosOperacion.getIdOper(), reciboInicial, fechaInicio, mensualidad, datosOperacion.getTasaInteres(), datosOperacion.getTasaIva(), insoluto, extraordinarios);
				
				List<FmatfTAmortizacionesDetalle> detalleList = amortizacionProporcionesManejador.generarDetalleTablaAmortizacion(datosOperacion, recibosList,TipoAmortizacionDetalle.NORMAL_TABLA.getId());
				
				List<FmatfTRelAmortizaSeguro> lstRelAmorSeg = (List<FmatfTRelAmortizaSeguro>) findByProperties(FmatfTRelAmortizaSeguro.class, "id.idOper = ? and id.numeroRecibo = ? ", datosOperacion.getIdOper(), reciboInicial);
				
				for (Amortizaciones amortizaciones : recibosList) {	
					
					if(!lstRelAmorSeg.isEmpty()){
						if(amortizaciones.getId().getNumeroRecibo().equals(lstRelAmorSeg.get(0).getId().getNumeroRecibo())){
							fusionar(amortizaciones);
						}else{
							insertar(amortizaciones);							
						}
					}else{
						insertar(amortizaciones);
					}

				}
				
				for (FmatfTAmortizacionesDetalle fmatfTAmortizacionesDetalle : detalleList) {
					
					if(!lstRelAmorSeg.isEmpty()){
						if(fmatfTAmortizacionesDetalle.getId().getNumeroRecibo().equals(lstRelAmorSeg.get(0).getId().getNumeroRecibo())){
							fusionar(fmatfTAmortizacionesDetalle);
						}else{
							insertar(fmatfTAmortizacionesDetalle);							
						}
					}else{
						insertar(fmatfTAmortizacionesDetalle);
					}
					
				}				
				
			
			}
			
			System.out.println("termino proceso de aplicacion de cobros reduccion de plazo");
			
			}

		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al guardar tabla de amortización");
		}
	}
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.amortizador.AmortizacionDetalleService#guardarReciboReduccionCapital(java.lang.Long, java.lang.Long, java.util.Date, java.math.BigDecimal)
	 */
	@Override
	public Amortizaciones guardarReciboReduccionCapital(SqlDatosOperacion datosOperacion, Long numeroRecibo, Date fechaCobro, BigDecimal importePago, Long tipoAmortizaDetalle
			, Double saldoAutoCapitalSuma, Double saldoVidaCapitalSuma) throws FinanMadridException, ValidationException {
		log.debug("Generando recibo de reducción a capital...");
		try {
			
		    Operaciones operaciones =(Operaciones) findUniqueByProperties(Operaciones.class, "idOper = ?", datosOperacion.getIdOper());
		    ProspectoOperaciones prospectoOperaciones =(ProspectoOperaciones) findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ?", operaciones.getProspectoOperaciones().getIdProsOper());
			
			Double insoluto = datosOperacion.getPrincipal() + datosOperacion.getSeguroVida() + datosOperacion.getSeguroAuto() + datosOperacion.getComisionApertura() + datosOperacion.getIvaComisionApertura(); 
			Amortizaciones recibo = super.construirReciboReduccionCapital(datosOperacion.getIdOper(), numeroRecibo, insoluto, fechaCobro, importePago.doubleValue());
			insertar(recibo);
			
			List<FmatfTAmortizacionesDetalle> detalleList = amortizacionProporcionesManejador.generarDetalleRecibo(datosOperacion, numeroRecibo, recibo,tipoAmortizaDetalle);
			for (FmatfTAmortizacionesDetalle amortizacionDetalle : detalleList) {
				
				switch (AccesoriosAmortizacion.getById(amortizacionDetalle.getId().getIdAccesorio())) {
					case PRINCIPAL:
						datosOperacion.setPrincipal(datosOperacion.getPrincipal() - amortizacionDetalle.getCapital());
						break;
					case SEGURO_AUTO:
						   if(AperturaConstantes.TipoPolizaCotizador.ANUAL_NIVELADO.getId().equals(prospectoOperaciones.getFmatfTCatTipoPoliza().getIdTipoPoliza())) {
								datosOperacion.setSeguroAuto(saldoAutoCapitalSuma - amortizacionDetalle.getCapital());
								
						  }else {
								datosOperacion.setSeguroAuto(datosOperacion.getSeguroAuto() - amortizacionDetalle.getCapital());
						  }
						break;
					case SEGURO_VIDA:
						  if(AperturaConstantes.TipoPolizaCotizador.ANUAL_NIVELADO.getId().equals(prospectoOperaciones.getFmatfTCatTipoPoliza().getIdTipoPoliza())) {
								datosOperacion.setSeguroVida(saldoVidaCapitalSuma - amortizacionDetalle.getCapital());
						  }else {
								datosOperacion.setSeguroVida(datosOperacion.getSeguroVida() - amortizacionDetalle.getCapital());
						  }
						break;
					case COMISION_APERTURA:
						datosOperacion.setComisionApertura(datosOperacion.getComisionApertura() - amortizacionDetalle.getCapital());
						break;
					case IVA_COMISION_APERTURA:
						datosOperacion.setIvaComisionApertura(datosOperacion.getIvaComisionApertura() - amortizacionDetalle.getCapital());
						break;
				}
				
				insertar(amortizacionDetalle);
			}
			
			return recibo;
//		} catch (ValidationException e) {
//			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new  FinanMadridException("error.general","Al generar recibo de reduccion a capital.");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.amortizador.AmortizacionDetalleService#guardarReciboLiquidacion(java.lang.Long, java.lang.Long, java.util.Date, java.math.BigDecimal, java.math.BigDecimal)
	 */
	@Override
	public Amortizaciones guardarReciboLiquidacion(SqlDatosOperacion datosOperacion, Long numeroRecibo, Date fechaLiqudacion, Double tasa, Double tasaIva) throws FinanMadridException, ValidationException {
		log.debug("Generando recibo de reducción a capital...");
		try {
			
			Double insoluto = datosOperacion.getPrincipal() + datosOperacion.getSeguroVida() + datosOperacion.getSeguroAuto() + datosOperacion.getComisionApertura() + datosOperacion.getIvaComisionApertura();
			Amortizaciones recibo = super.construirLiquidacion(datosOperacion.getIdOper(), numeroRecibo,insoluto, fechaLiqudacion, tasa, tasaIva);
			insertar(recibo);
			
			List<FmatfTAmortizacionesDetalle> detalleList = amortizacionProporcionesManejador.generarDetalleRecibo(datosOperacion, numeroRecibo, recibo,TipoAmortizacionDetalle.NORMAL_TABLA.getId());
			for (FmatfTAmortizacionesDetalle fmatfTAmortizacionesDetalle : detalleList) {
				insertar(fmatfTAmortizacionesDetalle);
			}
			
			return recibo;
//		} catch (ValidationException e) {
//			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new  FinanMadridException("error.general","Al generar recibo de reduccion a capital.");
		}
	}

	/**
	 * 
	 * @param idOper
	 * @param reciboInicial
	 * @param detalleList
	 */
	@SuppressWarnings("unused")
	private List<Amortizaciones> consolidarDetalle(Long idOper, Long reciboInicial, List<FmatfTAmortizacionesDetalle> detalleList) throws FinanMadridException {
		log.debug("Consolidando y guardar detalle de tabla ed amortización...");
		try {
			
			List<Amortizaciones> tablaConsolidada = new ArrayList<Amortizaciones>();
			
			Long numeroRecibo = reciboInicial;
			Double insoluto = 0.0;
			Double amortizacion = 0.0;
			Double extra = 0.0;
			Double interes = 0.0;
			Double iva = 0.0;
			Date fechaInicioR = null;
			Date fechaFinR = null;
			for (FmatfTAmortizacionesDetalle detalle : detalleList) {
				
				if (numeroRecibo < detalle.getId().getNumeroRecibo()) {
					
					Amortizaciones recibo = new Amortizaciones(numeroRecibo, idOper);
					recibo.setCatStatusRecibo(new CatStatusRecibo(1L));
					recibo.setFechaInicio(fechaFinR);
					recibo.setFechaFin(fechaFinR);
					recibo.setInsoluto(Parser.redondear(insoluto));
					recibo.setAmortizacion(Parser.redondear(amortizacion));
					recibo.setExtra(Parser.redondear(extra));
					recibo.setInteres(Parser.redondear(interes));
					recibo.setIva(Parser.redondear(iva));
					
					tablaConsolidada.add(recibo);
					
					numeroRecibo = detalle.getId().getNumeroRecibo();
					fechaInicioR = null;
					fechaFinR = null;					
					insoluto = 0.0;
					amortizacion = 0.0;
					extra = 0.0;
					interes = 0.0;
					iva = 0.0;
				}
				fechaInicioR = detalle.getFechaInicio();
				fechaFinR =	detalle.getFechaFin();	
				insoluto += detalle.getInsoluto();
				amortizacion += detalle.getCapital();
				extra += detalle.getExtraordinario();
				interes += detalle.getInteres();
				iva += detalle.getIva();
				
			}
			
			Amortizaciones recibo = new Amortizaciones(numeroRecibo, idOper);
			recibo.setCatStatusRecibo(new CatStatusRecibo(1L));
			recibo.setFechaInicio(fechaInicioR);
			recibo.setFechaFin(fechaFinR);
			recibo.setInsoluto(Parser.redondear(insoluto));
			recibo.setAmortizacion(Parser.redondear(amortizacion));
			recibo.setExtra(Parser.redondear(extra));
			recibo.setInteres(Parser.redondear(interes));
			recibo.setIva(Parser.redondear(iva));
			
			tablaConsolidada.add(recibo);
			
			return tablaConsolidada;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al consolidar y guardar detalle de tabla ed amortizacion.");
		}
	}
	
	
	@SuppressWarnings({ "unchecked" })
	private Date recorrrerFechasContingencia(Long idOper, Date fechaTabla){
		Long meses = 0L;
		String fechaTope = "01/07/2020";
		Date   fechaTopeDate = Parser.mkDate(fechaTope);
		List<FmatfTContingenciaDetalle> consultalist = (List<FmatfTContingenciaDetalle>) findByProperties(FmatfTContingenciaDetalle.class, "id.idContingencia = 1 and id.idOper not in(35390,35400) and meses = 4 and operaciones.idOper = ? and fechaInicio = ? ",+idOper,Parser.mkDate("01/03/2020"));
		if(!consultalist.isEmpty()){
			for (FmatfTContingenciaDetalle element : consultalist) {
				//cuento numero de meses entre fecha de beneficio(element.getFechaInicio()) y fecha topo(fechaTopeDate)
				meses = Parser.diferenciaMesesFecha(fechaTopeDate,element.getFechaInicio());		
				if(Parser.shDate(fechaTabla).equals(Parser.shDate(element.getFechaInicio()))){
					fechaTabla = Parser.obtenerFechaSumandoMes(fechaTabla,Math.abs(meses));
				}		
			}
		}
		Long mesesSub = 0L;
		String fechaTopeSub = "01/09/2020";
		Date   fechaTopeDateSub = Parser.mkDate(fechaTopeSub);
		List<FmatfTContingenciaDetalle> consultalistSub = (List<FmatfTContingenciaDetalle>) findByProperties(FmatfTContingenciaDetalle.class, "id.idContingencia = 1 and id.idOper not in(35390,35400) and meses = 6 and operaciones.idOper = ? and fechaInicio = ? ",+idOper,Parser.mkDate("01/03/2020"));
		if(!consultalistSub.isEmpty()){
			for (FmatfTContingenciaDetalle element : consultalistSub) {
				//cuento numero de meses entre fecha de beneficio(element.getFechaInicio()) y fecha topo(fechaTopeDate)
				mesesSub = Parser.diferenciaMesesFecha(fechaTopeDateSub,element.getFechaInicio());		
				if(Parser.shDate(fechaTabla).equals(Parser.shDate(element.getFechaInicio()))){
					fechaTabla = Parser.obtenerFechaSumandoMes(fechaTabla,Math.abs(mesesSub));
				}		
			}
		}
		Long mesesSub2 = 0L;
		String fechaTopeSub2 = "01/09/2020";
		Date   fechaTopeDateSub2 = Parser.mkDate(fechaTopeSub2);
		List<FmatfTContingenciaDetalle> consultalistSub2 = (List<FmatfTContingenciaDetalle>) findByProperties(FmatfTContingenciaDetalle.class, "id.idContingencia = 1 and id.idOper in(35390,35400) and meses = 4 and operaciones.idOper = ? and fechaInicio = ? ",+idOper,Parser.mkDate("01/03/2020"));
		if(!consultalistSub2.isEmpty()){
			for (FmatfTContingenciaDetalle element : consultalistSub2) {
				//cuento numero de meses entre fecha de beneficio(element.getFechaInicio()) y fecha topo(fechaTopeDate)
				mesesSub2 = Parser.diferenciaMesesFecha(fechaTopeDateSub2,element.getFechaInicio());		
				if(Parser.shDate(fechaTabla).equals(Parser.shDate(element.getFechaInicio()))){
					fechaTabla = Parser.obtenerFechaSumandoMes(fechaTabla,Math.abs(mesesSub2));
				}		
			}
		}
		//////
		Long meses2 = 0L;
		String fechaTope2 = "01/08/2020";
		Date   fechaTopeDate2 = Parser.mkDate(fechaTope2);
		List<FmatfTContingenciaDetalle> consultalist2 = (List<FmatfTContingenciaDetalle>) findByProperties(FmatfTContingenciaDetalle.class, "id.idContingencia = 1 and meses = 4 and operaciones.idOper = ? and fechaInicio = ? ",+idOper,Parser.mkDate("01/04/2020"));
		if(!consultalist2.isEmpty()){
			for (FmatfTContingenciaDetalle element2 : consultalist2) {
				//cuento numero de meses entre fecha de beneficio(element.getFechaInicio()) y fecha topo(fechaTopeDate)
				meses2 = Parser.diferenciaMesesFecha(fechaTopeDate2,element2.getFechaInicio());		
				if(Parser.shDate(fechaTabla).equals(Parser.shDate(element2.getFechaInicio()))){
					fechaTabla = Parser.obtenerFechaSumandoMes(fechaTabla,Math.abs(meses2));
				}		
			}
		}
		Long meses2Sub = 0L;
		String fechaTope2Sub = "01/10/2020";
		Date   fechaTopeDate2Sub = Parser.mkDate(fechaTope2Sub);
		List<FmatfTContingenciaDetalle> consultalist2Sub = (List<FmatfTContingenciaDetalle>) findByProperties(FmatfTContingenciaDetalle.class, "id.idContingencia = 1 and meses = 6 and operaciones.idOper = ? and fechaInicio = ? ",+idOper,Parser.mkDate("01/04/2020"));
		if(!consultalist2Sub.isEmpty()){
			for (FmatfTContingenciaDetalle element2 : consultalist2Sub) {
				//cuento numero de meses entre fecha de beneficio(element.getFechaInicio()) y fecha topo(fechaTopeDate)
				meses2Sub = Parser.diferenciaMesesFecha(fechaTopeDate2Sub,element2.getFechaInicio());		
				if(Parser.shDate(fechaTabla).equals(Parser.shDate(element2.getFechaInicio()))){
					fechaTabla = Parser.obtenerFechaSumandoMes(fechaTabla,Math.abs(meses2Sub));
				}		
			}
		}
		////////
		Long meses3 = 0L;
		String fechaTope3 = "01/09/2020";
		Date   fechaTopeDate3 = Parser.mkDate(fechaTope3);
		List<FmatfTContingenciaDetalle> consultalist3 = (List<FmatfTContingenciaDetalle>) findByProperties(FmatfTContingenciaDetalle.class, "id.idContingencia = 1 and operaciones.idOper = ? and fechaInicio = ? ",+idOper,Parser.mkDate("01/05/2020"));
		if(!consultalist3.isEmpty()){
			for (FmatfTContingenciaDetalle element3 : consultalist3) {
				//cuento numero de meses entre fecha de beneficio(element.getFechaInicio()) y fecha topo(fechaTopeDate)
				meses3 = Parser.diferenciaMesesFecha(fechaTopeDate3,element3.getFechaInicio());		
				if(Parser.shDate(fechaTabla).equals(Parser.shDate(element3.getFechaInicio()))){
					fechaTabla = Parser.obtenerFechaSumandoMes(fechaTabla,Math.abs(meses3));
				}		
			}
		}
		
		//// OTIS
		Long mesesOtis5 = 0L;
		String fechaTopeOtis = "01/04/2024";
		Date   fechaTopeDateOtis = Parser.mkDate(fechaTopeOtis);
		List<FmatfTContingenciaDetalle> consultalistOtis = (List<FmatfTContingenciaDetalle>) findByProperties(FmatfTContingenciaDetalle.class, "id.idContingencia = 2 and operaciones.idOper = ? and fechaInicio = ? ",+idOper,Parser.mkDate("01/11/2023"));
		if(!consultalistOtis.isEmpty()){
			for (FmatfTContingenciaDetalle elementOtis : consultalistOtis) {
				//cuento numero de meses entre fecha de beneficio(element.getFechaInicio()) y fecha topo(fechaTopeDate)
				mesesOtis5 = Parser.diferenciaMesesFecha(fechaTopeDateOtis,elementOtis.getFechaInicio());		
				if(Parser.shDate(fechaTabla).equals(Parser.shDate(elementOtis.getFechaInicio()))){
					fechaTabla = Parser.obtenerFechaSumandoMes(fechaTabla,Math.abs(mesesOtis5));
				}		
			}
		}
		
		//// NUEVO
//		Long mesesNuevo6 = 0L;
//		String fechaTopeNuevo = "01/05/2024";
//		Date   fechaTopeDateNuevo = Parser.mkDate(fechaTopeNuevo);
//		List<FmatfTContingenciaDetalle> consultalistNuevo = (List<FmatfTContingenciaDetalle>) findByProperties(FmatfTContingenciaDetalle.class, "id.idContingencia = 2 and operaciones.idOper = ? and fechaInicio = ? ",+idOper,Parser.mkDate("01/11/2023"));
//		if(!consultalistNuevo.isEmpty()){
//			for (FmatfTContingenciaDetalle elementNuevo : consultalistNuevo) {
//				//cuento numero de meses entre fecha de beneficio(element.getFechaInicio()) y fecha topo(fechaTopeDate)
//				mesesNuevo6 = Parser.diferenciaMesesFecha(fechaTopeDateNuevo,elementNuevo.getFechaInicio());		
//				if(Parser.shDate(fechaTabla).equals(Parser.shDate(elementNuevo.getFechaInicio()))){
//					fechaTabla = Parser.obtenerFechaSumandoMes(fechaTabla,Math.abs(mesesNuevo6));
//				}		
//			}
//		}
		
		System.out.println(fechaTabla);
		return fechaTabla;
	}
	
	private Date recorrrerFechasCarencia(Long idOper, Date fechaTabla){
		Long meses = 0L;
		Date fechaArranqueCarencia = null;
		FmatfTRelCarenciaTarifa fmatfTRelCarenciaTarifa = null;
		Operaciones operaciones = null;
		Cotizaciones cotizaciones = null;
		try {
			operaciones = 
				(Operaciones) findUniqueByProperties(Operaciones.class, "idOper = ? ", idOper);
			VwProsVehiculoCotizacion vwProsVehiculoCotizacion = 
				(VwProsVehiculoCotizacion) findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());
			cotizaciones = 
				(Cotizaciones) findUniqueByProperties(Cotizaciones.class, "idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
			CatTarifas catTarifas = 
				(CatTarifas) findUniqueByProperties(CatTarifas.class, "cveTarifa = ? ", cotizaciones.getCondicionesTarifa().getCatTarifas().getCveTarifa());
			fmatfTRelCarenciaTarifa = 
				(FmatfTRelCarenciaTarifa) findUniqueByProperties(FmatfTRelCarenciaTarifa.class, "id.catTarifas.cveTarifa = ? ", catTarifas.getCveTarifa());
		} catch (Exception e) {
			e.printStackTrace();
		}
		fechaArranqueCarencia  = cotizaciones.getFechaInicioCarencia();
		if(fmatfTRelCarenciaTarifa!=null){
			
			 fechaArranqueCarencia = Parser.trunc(fechaArranqueCarencia);
			 Calendar calendar2 = Calendar.getInstance();
			 calendar2.setTime(fechaArranqueCarencia);
			 calendar2.set(Calendar.DATE, 1);
			 fechaArranqueCarencia = calendar2.getTime();
			 
			 Calendar calendar3 = Calendar.getInstance();
			 calendar3.setTime(fechaTabla);
			 int day = calendar3.get(Calendar.DAY_OF_MONTH);
			 calendar3.set(Calendar.DATE, 1);
			 fechaTabla = calendar3.getTime();
			 
			 if(fechaTabla.before(fechaArranqueCarencia)){
					meses = Parser.diferenciaMesesFecha(fechaTabla,fechaArranqueCarencia);
					fechaTabla = Parser.obtenerFechaSumandoMes(fechaTabla,Math.abs(meses));
			 }
			
			 Calendar calendar4 = Calendar.getInstance();
			 calendar4.setTime(fechaTabla);
			 calendar4.set(Calendar.DATE, day);
			 fechaTabla = calendar4.getTime();
		}

		System.out.println(fechaTabla);
		return fechaTabla;
	}

	public void setAmortizacionProporcionesManejador(AmortizacionProporcionesService amortizacionProporcionesManejador) {
		this.amortizacionProporcionesManejador = amortizacionProporcionesManejador;
	}

	public void setAccesoriosFinanManejador(AccesoriosFinanService accesoriosFinanManejador) {
		this.accesoriosFinanManejador = accesoriosFinanManejador;
	}

	public void setSegurosManejador(SegurosService segurosManejador) {
		this.segurosManejador = segurosManejador;
	}

	
	
}
