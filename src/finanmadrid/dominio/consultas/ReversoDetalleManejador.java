package finanmadrid.dominio.consultas;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.archivos.carga.ArchivoCargado;
import org.fmm.archivos.carga.BitacoraCargaArchivo;
import org.fmm.archivos.excel.LectorExcel;

import finanmadrid.beans.procesos.renovacionesSeguros.ReversoRenovacionSeguroBean;
import finanmadrid.comun.dominio.contabilidad.ImpuestosService;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes.TipoPolizaCotizador;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.amortizador.AmortizacionService;
import finanmadrid.dominio.amortizador.BitacoraAmortizacionesService;
import finanmadrid.dominio.amortizador.ConsultasAmortizacionesService;
import finanmadrid.dominio.amortizador.MensualidadService;
import finanmadrid.dominio.amortizador.detalle.AmortizacionDetalleService;
import finanmadrid.dominio.amortizador.detalle.metodologias.AmortizacionProporcionesService;
import finanmadrid.dominio.apertura.cotizador.CotizacionesService;
import finanmadrid.dominio.archivos.ArchivoConstantes.ArchivosExcelHoja;
import finanmadrid.dominio.archivos.ArchivosService;
import finanmadrid.dominio.contabilidad.ContabilidadService;
import finanmadrid.dominio.operaciones.AccesoriosFinanService;
import finanmadrid.dominio.seguros.ConstantesSeguros;
import finanmadrid.dominio.seguros.ConstantesSeguros.TipoRenovacion;
import finanmadrid.dominio.seguros.ConstantesSeguros.TipoSeguro;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.amortizaciones.ConsultaRealNiveladaRecibosPorFechaSqlFilter;
import finanmadrid.persistencia.pojo.Amortizaciones;
import finanmadrid.persistencia.pojo.AsientosContables;
import finanmadrid.persistencia.pojo.CobrosAmortizacion;
import finanmadrid.persistencia.pojo.Contabilidad;
import finanmadrid.persistencia.pojo.FmatFtNiveladaRangosCoberturas;
import finanmadrid.persistencia.pojo.FmatfTBitAmortizaModifica;
import finanmadrid.persistencia.pojo.FmatfTContingenciaDetalle;
import finanmadrid.persistencia.pojo.FmatfTSeguroAccFusionados;
import finanmadrid.persistencia.pojo.FmatftMensualidadNivelada;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.SqlDatosOperacion;
import finanmadrid.persistencia.pojo.amortizacion.SqlRecibosRealNivelada;
import finanmadrid.persistencia.pojo.seguros.FmatfTCotizacionSeguro;
import finanmadrid.persistencia.pojo.seguros.FmatfTPolizaSeguros;
import finanmadrid.persistencia.pojo.seguros.FmatfTRelAmortizaSeguro;
import finanmadrid.persistencia.servicios.FilterService;
import hildebrando.framework.util.FechaUtil;

public class ReversoDetalleManejador extends SiafaManejador implements ReversoDetalleService{
	
	private static Log log = LogFactory.getLog(ReversoDetalleManejador.class);
	
	private FilterService filterService;
	private BitacoraAmortizacionesService bitacoraAmortizacionesManejador;
	private AccesoriosFinanService accesoriosFinanManejador; 
	private ImpuestosService impuestosManejador;
	private CotizacionesService cotizacionesManejador;
	private ConsultasAmortizacionesService consultasAmortizacionesManejador;
	private AmortizacionService amortizacionManejador;
    private AmortizacionDetalleService amortizacionDetalleManejador;
	private AmortizacionProporcionesService amortizacionProporcionesManejador;
	private ContabilidadService contabilidadManejador;
	private LectorExcel<ReversoRenovacionSeguroBean> lectorExcel;
	private ArchivosService archivosManejador;
	private MensualidadService mensualidadManejador;

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.consultas.ReversoDetalleService#consultarSimuladorReversoIncrementos(java.lang.Long, java.lang.Long)
	 */
	@SuppressWarnings("unchecked")
	public List<Amortizaciones> consultarSimuladorReversoIncrementos(Long idOper, Long recibo, Long idPolizaSeguros)throws FinanMadridException{
		try {
			SqlDatosOperacion datosOperacion = accesoriosFinanManejador.consultarSaldosAccesoriosFinanciados(idOper, recibo);
			
			FmatfTPolizaSeguros seguro = (FmatfTPolizaSeguros) findById(idPolizaSeguros, FmatfTPolizaSeguros.class);
			
			Double incremento = seguro.getFmatfTCotizacionSeguro().getPrimaTotal();
			
			Operaciones operaciones = (Operaciones) findUniqueByProperties(Operaciones.class, "idOper = ?", idOper);
			ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ",operaciones.getProspectoOperaciones().getIdProsOper());
			
			if(!TipoPolizaCotizador.ANUAL_NIVELADO.getId().equals(prospectoOperaciones.getFmatfTCatTipoPoliza().getIdTipoPoliza())){
				if (TipoSeguro.AUTO.getId().equals(seguro.getFmatfTCatTipoSeguro().getIdTipoSeguro())) {
					datosOperacion.setSeguroAuto(datosOperacion.getSeguroAuto() - incremento);	
				} else if (TipoSeguro.VIDA.getId().equals(seguro.getFmatfTCatTipoSeguro().getIdTipoSeguro()))  {
					datosOperacion.setSeguroVida(datosOperacion.getSeguroVida() - incremento);
				}
			}
			
			Double tasaIva = impuestosManejador.obtenerIvaAcreditable(idOper, new Date());
			Double tasaInteres = cotizacionesManejador.consultaTasaBaseInteres(idOper)/100;
			datosOperacion.setTasaInteres(tasaInteres);
			datosOperacion.setTasaIva(tasaIva);

			
			Date fechaInicio = consultasAmortizacionesManejador.obtenerSiguienteFechaInicio(operaciones, recibo);

			FmatfTBitAmortizaModifica amortMod = bitacoraAmortizacionesManejador.validarBitacora(idOper, recibo);

			
			Map<Date,Double> extraordinarios = consultasAmortizacionesManejador.obtenerPagosExtraordinadios(datosOperacion.getIdOper(), fechaInicio);						
			
			List<Amortizaciones> recibosList = new ArrayList<Amortizaciones>();
			
			if(TipoPolizaCotizador.ANUAL_NIVELADO.getId().equals(prospectoOperaciones.getFmatfTCatTipoPoliza().getIdTipoPoliza())){
				
					Double montoRecibosSubsecuentes =0.0;
					Double montoUnitarioVida =0.0;
					Double mensualidadVidaCompleta = 0.0;
					Double mensualidadAutoCompleta = 0.0;
					Map<Date,Double> extraordinariosDoceMesesVacio = new HashMap<Date, Double>();
					List<Amortizaciones> recibosListVidaCompleta = new ArrayList<Amortizaciones>();
					List<Amortizaciones> recibosListAutoCompleta = new ArrayList<Amortizaciones>();

					FmatftMensualidadNivelada fmatftMensualidadNivelada = (FmatftMensualidadNivelada) findUniqueByProperties(FmatftMensualidadNivelada.class, "prospectoOperaciones.idProsOper = ? ",operaciones.getProspectoOperaciones().getIdProsOper());
					if(fmatftMensualidadNivelada != null) {
						if(fmatftMensualidadNivelada.getMontoSubsecuentes() != null) {
							montoRecibosSubsecuentes = (fmatftMensualidadNivelada.getMontoSubsecuentes()==null?0.0:fmatftMensualidadNivelada.getMontoSubsecuentes());
							montoUnitarioVida =  (fmatftMensualidadNivelada.getMontoUnitarioVida()==null?0.0:fmatftMensualidadNivelada.getMontoUnitarioVida());
						}
					}
					
					List<Amortizaciones> amortizacionesList = (List<Amortizaciones>) findByProperties(Amortizaciones.class
							, "id.operaciones.idOper = ? and fechaInicio >= ? order by id.numeroRecibo asc ",datosOperacion.getIdOper(),fechaInicio);
				
					if (TipoSeguro.AUTO.getId().equals(seguro.getFmatfTCatTipoSeguro().getIdTipoSeguro())) {
						
						if(montoRecibosSubsecuentes > 0.0){
							mensualidadAutoCompleta = mensualidadManejador.calcularMensualidad(montoRecibosSubsecuentes, ConstantesSeguros.TAMANIO_TABLA_ANUAL_NIVELADO, datosOperacion.getTasaInteres(),datosOperacion.getTasaIva(),0.0,SiafaConstantes.CERO_LONG,0.0);	
						}
						
						if(montoRecibosSubsecuentes > 0.0) {
							recibosListAutoCompleta = amortizacionManejador.generarTablaAmortizacionDoceMeses(datosOperacion.getIdOper(), recibo, fechaInicio, mensualidadAutoCompleta, datosOperacion.getTasaInteres(), datosOperacion.getTasaIva()
									, montoRecibosSubsecuentes, extraordinariosDoceMesesVacio);
						
						}
						
						Date fechaInicioAuto = fechaInicio;
						Date fechaFinalAuto = null;
						
						for (Amortizaciones element : recibosListAutoCompleta) {
							fechaInicioAuto = recorrrerFechasContingencia(operaciones.getIdOper(), fechaInicioAuto);
							fechaFinalAuto = mensualidadManejador.obtenerFechaFin(fechaInicioAuto);
							element.setFechaInicio(fechaInicioAuto);
							element.setFechaFin(fechaInicioAuto);
							fechaInicioAuto = FechaUtil.sumarDias(fechaFinalAuto, 1);
							fechaInicioAuto = recorrrerFechasContingencia(operaciones.getIdOper(), fechaInicioAuto);
							fechaFinalAuto = FechaUtil.ultimoDiaMes(fechaInicioAuto);
						}
						
						if(!amortizacionesList.isEmpty()) {
							for (Amortizaciones element : amortizacionesList) {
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
						
						recibosList = amortizacionesList;
					
					} else if (TipoSeguro.VIDA.getId().equals(seguro.getFmatfTCatTipoSeguro().getIdTipoSeguro()))  {
						
						if(montoUnitarioVida > 0.0){
							mensualidadVidaCompleta = mensualidadManejador.calcularMensualidad(montoUnitarioVida, ConstantesSeguros.TAMANIO_TABLA_ANUAL_NIVELADO, datosOperacion.getTasaInteres(),datosOperacion.getTasaIva(),0.0,SiafaConstantes.CERO_LONG,0.0);	
						}
						
						if(montoUnitarioVida > 0.0) {
							recibosListVidaCompleta = amortizacionManejador.generarTablaAmortizacionDoceMeses(datosOperacion.getIdOper(), recibo, fechaInicio, mensualidadVidaCompleta, datosOperacion.getTasaInteres(), datosOperacion.getTasaIva()
									, montoUnitarioVida, extraordinariosDoceMesesVacio);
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
						
						if(!amortizacionesList.isEmpty()) {
							for (Amortizaciones element : amortizacionesList) {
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
						recibosList = amortizacionesList;
					}
					
			
			}else {

					recibosList = amortizacionManejador.generarTablaAmortizacion(
							datosOperacion.getIdOper()
							, recibo
							, fechaInicio
							, amortMod.getMensualidadAnt().doubleValue()
							, datosOperacion.getTasaInteres(), datosOperacion.getTasaIva(), datosOperacion.getPrincipal()+datosOperacion.getSeguroAuto()+datosOperacion.getSeguroVida()+
							  datosOperacion.getComisionApertura()+datosOperacion.getIvaComisionApertura()
							, extraordinarios);
			}
			return recibosList;
			

		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en consultarSimuladorReversoIncrementos.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.consultas.ReversoDetalleService#guardarEliminacionReverso(java.lang.Long, java.lang.Long)
	 */
	@SuppressWarnings("unchecked")
	public void guardarEliminacionReverso(Long idOper, Long recibo, Long idPolizaSeguros, Long idUser)throws FinanMadridException{
		try {
			Double montoPrimaAsis = 0.0;
			SqlDatosOperacion datosOperacion = accesoriosFinanManejador.consultarSaldosAccesoriosFinanciados(idOper, recibo);
			Double tasaIva = impuestosManejador.obtenerIvaAcreditable(idOper, new Date());
			Double tasaInteres = cotizacionesManejador.consultaTasaBaseInteres(idOper)/100;
			datosOperacion.setTasaInteres(tasaInteres);
			datosOperacion.setTasaIva(tasaIva);		
			
			FmatfTPolizaSeguros seguro = (FmatfTPolizaSeguros) findById(idPolizaSeguros, FmatfTPolizaSeguros.class);
			
			Double incremento = seguro.getFmatfTCotizacionSeguro().getPrimaTotal();
			
			Operaciones operaciones = (Operaciones) findUniqueByProperties(Operaciones.class, "idOper = ?", idOper);
			ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ",operaciones.getProspectoOperaciones().getIdProsOper());
			
			//Se valida que el contrato a Renovar tenga sistencia funeraria en su Seguro de Vida
			List<FmatfTSeguroAccFusionados> asis = new ArrayList<FmatfTSeguroAccFusionados>();
			asis = (List<FmatfTSeguroAccFusionados>) findByProperties(FmatfTSeguroAccFusionados.class, "id.idProsOper = ?", operaciones.getProspectoOperaciones().getIdProsOper());
			if(!asis.isEmpty()) {
				for (FmatfTSeguroAccFusionados fmatfTSeguroAccFusionados : asis) {
					if(fmatfTSeguroAccFusionados != null) {
						montoPrimaAsis = (fmatfTSeguroAccFusionados.getMontoTotal()==null?0.0:fmatfTSeguroAccFusionados.getMontoTotal());
					}				
				}	
			}	
			if(!TipoPolizaCotizador.ANUAL_NIVELADO.getId().equals(prospectoOperaciones.getFmatfTCatTipoPoliza().getIdTipoPoliza())){
				if (TipoSeguro.AUTO.getId().equals(seguro.getFmatfTCatTipoSeguro().getIdTipoSeguro())) {
					datosOperacion.setSeguroAuto(datosOperacion.getSeguroAuto() - incremento);	
				} else if (TipoSeguro.VIDA.getId().equals(seguro.getFmatfTCatTipoSeguro().getIdTipoSeguro()))  {
					datosOperacion.setSeguroVida(datosOperacion.getSeguroVida() - incremento - montoPrimaAsis);
				}
			}
			
			
			if(TipoPolizaCotizador.ANUAL_NIVELADO.getId().equals(prospectoOperaciones.getFmatfTCatTipoPoliza().getIdTipoPoliza())){
				
				if (TipoSeguro.AUTO.getId().equals(seguro.getFmatfTCatTipoSeguro().getIdTipoSeguro())) {
					
					Double primaTotalReverso = 0.0;				
					List<FmatfTRelAmortizaSeguro> fmatfTRelAmortizaSeguro = (List<FmatfTRelAmortizaSeguro>) findByProperties(FmatfTRelAmortizaSeguro.class, "id.idOper = ? order by id.idPolizaSeguros desc ",datosOperacion.getIdOper());
					if(!fmatfTRelAmortizaSeguro.isEmpty()) {
						for (FmatfTRelAmortizaSeguro element : fmatfTRelAmortizaSeguro) {
							if(element.getId().getIdPolizaSeguros() != null) {
								FmatfTPolizaSeguros fmatfTPolizaSeguros =(FmatfTPolizaSeguros)findUniqueByProperties(FmatfTPolizaSeguros.class, "idPolizaSeguros = ?", element.getId().getIdPolizaSeguros());
								FmatfTCotizacionSeguro fmatfTCotizacionSeguro =(FmatfTCotizacionSeguro)findUniqueByProperties(FmatfTCotizacionSeguro.class, "idCotizacionSeguro = ? ", fmatfTPolizaSeguros.getFmatfTCotizacionSeguro().getIdCotizacionSeguro());
								if(TipoSeguro.AUTO.getId().equals(fmatfTCotizacionSeguro.getFmatfTCatTipoSeguro().getIdTipoSeguro())) {
									primaTotalReverso = fmatfTCotizacionSeguro.getPrimaTotal();
									break;
								}
							}
						}
					}
					
					incremento =primaTotalReverso;
					
				} else if (TipoSeguro.VIDA.getId().equals(seguro.getFmatfTCatTipoSeguro().getIdTipoSeguro()))  {
					
					Double primaTotalReverso = 0.0;				
					List<FmatfTRelAmortizaSeguro> fmatfTRelAmortizaSeguro = (List<FmatfTRelAmortizaSeguro>) findByProperties(FmatfTRelAmortizaSeguro.class, "id.idOper = ? order by id.idPolizaSeguros desc ",datosOperacion.getIdOper());
					if(!fmatfTRelAmortizaSeguro.isEmpty()) {
						for (FmatfTRelAmortizaSeguro element : fmatfTRelAmortizaSeguro) {
							if(element.getId().getIdPolizaSeguros() != null) {
								FmatfTPolizaSeguros fmatfTPolizaSeguros =(FmatfTPolizaSeguros)findUniqueByProperties(FmatfTPolizaSeguros.class, "idPolizaSeguros = ?", element.getId().getIdPolizaSeguros());
								FmatfTCotizacionSeguro fmatfTCotizacionSeguro =(FmatfTCotizacionSeguro)findUniqueByProperties(FmatfTCotizacionSeguro.class, "idCotizacionSeguro = ? ", fmatfTPolizaSeguros.getFmatfTCotizacionSeguro().getIdCotizacionSeguro());
								if(TipoSeguro.VIDA.getId().equals(fmatfTCotizacionSeguro.getFmatfTCatTipoSeguro().getIdTipoSeguro())) {
									primaTotalReverso = fmatfTCotizacionSeguro.getPrimaTotal();
									break;
								}
							}
						}
					}
					incremento =primaTotalReverso;
				}
				
			}

			
			Date fechaInicio = consultasAmortizacionesManejador.obtenerSiguienteFechaInicio(operaciones, recibo);
			
			Long idContingencia =(Long) getMax(FmatfTContingenciaDetalle.class,"id.idContingencia","operaciones.idOper = "+operaciones.getIdOper());
			FmatfTContingenciaDetalle fmatfTContingenciaDetalle =  (FmatfTContingenciaDetalle) findUniqueByProperties(FmatfTContingenciaDetalle.class, "operaciones.idOper = ?  and id.idContingencia = ?  ", operaciones.getIdOper(),idContingencia.shortValue());
			
			if(TipoPolizaCotizador.ANUAL_NIVELADO.getId().equals(prospectoOperaciones.getFmatfTCatTipoPoliza().getIdTipoPoliza())){
				if(fmatfTContingenciaDetalle != null){
					List<Amortizaciones> obtenerFechaInicioContingenciaNivelada  = (List<Amortizaciones>) findByProperties(Amortizaciones.class, "id.operaciones.idOper = ? and id.numeroRecibo = ?", idOper, recibo);
					if(!obtenerFechaInicioContingenciaNivelada.isEmpty()) {
						for (Amortizaciones element : obtenerFechaInicioContingenciaNivelada) {
							if(element != null) {
								if(element.getFechaInicio() != null) {
									fechaInicio = element.getFechaInicio();
								}
							}
						}
					}
				}
			}
			
			Long contadorTamanioReal = 0L;
			Date fechaTermino = null;
			Long idNivelada = null;
			if(TipoPolizaCotizador.ANUAL_NIVELADO.getId().equals(prospectoOperaciones.getFmatfTCatTipoPoliza().getIdTipoPoliza())){
				
				List<FmatFtNiveladaRangosCoberturas> rangosTamanioTablaList = (List<FmatFtNiveladaRangosCoberturas>) findByProperties(FmatFtNiveladaRangosCoberturas.class
						, "operaciones.idOper = ? order by idNiveladaRangos desc ", idOper);
				if(!rangosTamanioTablaList.isEmpty()) {
					for (FmatFtNiveladaRangosCoberturas element : rangosTamanioTablaList) {
						if(fechaInicio.equals(element.getFechaInicialRangoArranque()) || fechaInicio.equals(element.getFechaInicialRangoTermino()) ||
								fechaInicio.after(element.getFechaInicialRangoArranque()) && fechaInicio.before(element.getFechaInicialRangoTermino())  ) {
							fechaTermino = element.getFechaInicialRangoTermino();
							idNivelada = element.getIdNiveladaRangos();
						}
					}
				}
				
				Long tipoTabla = 0L;
				if (TipoSeguro.AUTO.getId().equals(seguro.getFmatfTCatTipoSeguro().getIdTipoSeguro())) {
					tipoTabla = 2L;	
				} else if (TipoSeguro.VIDA.getId().equals(seguro.getFmatfTCatTipoSeguro().getIdTipoSeguro())) {
					tipoTabla = 3L;
				}
				
				ConsultaRealNiveladaRecibosPorFechaSqlFilter filterReal = new ConsultaRealNiveladaRecibosPorFechaSqlFilter(operaciones.getIdOper(),tipoTabla,Parser.shDate(fechaInicio), Parser.shDate(fechaTermino));
				List <SqlRecibosRealNivelada> listaReal = (List<SqlRecibosRealNivelada>) filterService.findBySqlFilter(filterReal);
				if(!listaReal.isEmpty()) {
					for (SqlRecibosRealNivelada element : listaReal) {
						contadorTamanioReal++;
					}
				}
			}

			FmatfTBitAmortizaModifica amortMod = bitacoraAmortizacionesManejador.validarBitacora(idOper, recibo);

			//TODO Si el Recibo Pivote es el mismo que max numero recibo en relación amortiza-seguro, se tiene que sumar +1
			List<FmatfTRelAmortizaSeguro> lstRelAmorSeg = (List<FmatfTRelAmortizaSeguro>) findByProperties(FmatfTRelAmortizaSeguro.class, "id.idOper = ? and id.numeroRecibo = ? ", idOper, recibo);
			Long numReciboDs = null;
			Long numReciboUs = null;
			
			if(!lstRelAmorSeg.isEmpty()){
				if(lstRelAmorSeg.size() >= 2){
					if(recibo.equals(lstRelAmorSeg.get(0).getId().getNumeroRecibo())){
						numReciboDs = lstRelAmorSeg.get(0).getId().getNumeroRecibo();
					}
				}else{
					if(recibo.equals(lstRelAmorSeg.get(0).getId().getNumeroRecibo())){
						numReciboUs = lstRelAmorSeg.get(0).getId().getNumeroRecibo();
					}					
				}
					
			}
			
			//eliminar(new FmatfTRelAmortizaSeguro(idOper, recibo, idPolizaSeguros));
			amortizacionDetalleManejador.eliminarRelAmoSeg(idOper, recibo, idPolizaSeguros);
			amortizacionDetalleManejador.eliminarBitacora(idOper, recibo);
			
			if(numReciboDs != null){
				if(recibo.equals(numReciboDs)){
					amortizacionDetalleManejador.eliminarTablaDesde(idOper, recibo + 1);
				}else{
					amortizacionDetalleManejador.eliminarTablaDesde(idOper, recibo);
				}
			}else{
				amortizacionDetalleManejador.eliminarTablaDesde(idOper, recibo);
			}			
			
			//amortizacionDetalleManejador.eliminarTablaDesde(idOper, recibo);			
			
			
			if(TipoPolizaCotizador.ANUAL_NIVELADO.getId().equals(prospectoOperaciones.getFmatfTCatTipoPoliza().getIdTipoPoliza())){
				
				Double montoRecibosSubsecuentes = 0.0;
				Double montoUnitarioVida = 0.0;
				
				FmatftMensualidadNivelada fmatftMensualidadNivelada = (FmatftMensualidadNivelada) findUniqueByProperties(FmatftMensualidadNivelada.class, "prospectoOperaciones.idProsOper = ? ",operaciones.getProspectoOperaciones().getIdProsOper());
				if(fmatftMensualidadNivelada != null) {
					if(fmatftMensualidadNivelada.getMontoSubsecuentes() != null) {
						montoRecibosSubsecuentes = (fmatftMensualidadNivelada.getMontoSubsecuentes()==null?0.0:fmatftMensualidadNivelada.getMontoSubsecuentes());
						montoUnitarioVida =  (fmatftMensualidadNivelada.getMontoUnitarioVida()==null?0.0:fmatftMensualidadNivelada.getMontoUnitarioVida());
					}
				}

				List<FmatFtNiveladaRangosCoberturas> fmatFtNiveladaRangosCoberturasList = (List<FmatFtNiveladaRangosCoberturas>) findByProperties(FmatFtNiveladaRangosCoberturas.class
						, "operaciones.idOper = ? and idNiveladaRangos = ? ", idOper, idNivelada);
				if(!fmatFtNiveladaRangosCoberturasList.isEmpty()) {
					for (FmatFtNiveladaRangosCoberturas element : fmatFtNiveladaRangosCoberturasList) {
						if (TipoSeguro.AUTO.getId().equals(seguro.getFmatfTCatTipoSeguro().getIdTipoSeguro())) {
							element.setSeguroAutoActivo("N");	
							element.setMontoAuto(montoRecibosSubsecuentes);
							guardar(element);
							amortizacionDetalleManejador.guardarTablasAmortizacionNiveladaIncremento(datosOperacion, recibo, fechaInicio, amortMod.getPlazo()
									,TipoSeguro.AUTO,TipoRenovacion.INCREMENTO_REVERSO,incremento,element.getIdNiveladaRangos(),contadorTamanioReal);
						} else if (TipoSeguro.VIDA.getId().equals(seguro.getFmatfTCatTipoSeguro().getIdTipoSeguro())) {
							element.setSeguroVidaActivo("N");
							element.setMontoVida(montoUnitarioVida);
							guardar(element);
							amortizacionDetalleManejador.guardarTablasAmortizacionNiveladaIncremento(datosOperacion, recibo, fechaInicio, amortMod.getPlazo()
									,TipoSeguro.VIDA,TipoRenovacion.INCREMENTO_REVERSO,incremento,element.getIdNiveladaRangos(),contadorTamanioReal);
						}
					}
				}
				
			}else{
				amortizacionDetalleManejador.guardarTablasAmortizacion(datosOperacion, recibo, fechaInicio, amortMod.getPlazo(), amortMod.getMensualidadAnt().doubleValue());

			}
			
			
//			Map<Date,Double> extraordinarios = consultasAmortizacionesManejador.obtenerPagosExtraordinadios(datosOperacion.getIdOper(), fechaInicio);						
//			List<Amortizaciones> recibosList = amortizacionManejador.generarTablaAmortizacion(
//					datosOperacion.getIdOper()
//					, recibo
//					, fechaInicio
//					, amortMod.getMensualidadAnt().doubleValue()
//					, datosOperacion.getTasaInteres(), datosOperacion.getTasaIva(), datosOperacion.getPrincipal()+datosOperacion.getSeguroAuto()+datosOperacion.getSeguroVida()+
//					  datosOperacion.getComisionApertura()+datosOperacion.getIvaComisionApertura()
//					, extraordinarios);
//			
//			List<FmatfTAmortizacionesDetalle> detalleList = amortizacionProporcionesManejador.generarDetalleTablaAmortizacion(datosOperacion, recibosList);
//
//			for (Amortizaciones amortizaciones : recibosList) {	
//				insertar(amortizaciones);
//			}
//			
//			for (FmatfTAmortizacionesDetalle fmatfTAmortizacionesDetalle : detalleList) {
//				insertar(fmatfTAmortizacionesDetalle);
//			}
//			
			
			Contabilidad contabilidad = contabilidadManejador.guardarContabilidad(idUser);
			List<AsientosContables>	asientoslst = (List<AsientosContables>) findByProperties(AsientosContables.class, "referencia = ? and numeroRecibo = ? and operaciones.idOper = ? ",idPolizaSeguros, recibo, idOper);
			contabilidadManejador.ejecutarReverso(contabilidad, asientoslst);
			
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en guardarEliminacionReverso.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.consultas.ReversoDetalleService#consultarRecibosPagados(java.lang.Long)
	 */
	@SuppressWarnings("unchecked")
	public boolean consultarRecibosPagados(Long idOper, Long numRecibo)throws FinanMadridException{
		try {
			//FmatfTRelAmortizaSeguro fmatfTRelAmortizaSeguro = (FmatfTRelAmortizaSeguro) findUniqueByProperties(FmatfTRelAmortizaSeguro.class, "id.idOper = ? and id.numeroRecibo = ?", idOper,numRecibo);
			Long idPolizaSeguro = (Long) findUniqueByProperties(FmatfTRelAmortizaSeguro.class, UniqueOperation.max("id.idPolizaSeguros"), "id.idOper = ? and id.numeroRecibo = ?", idOper,numRecibo);
			List<FmatfTRelAmortizaSeguro> lstfmatfTRelAmortizaSeguro = (List<FmatfTRelAmortizaSeguro>) findByProperties(FmatfTRelAmortizaSeguro.class, "id.idOper = ? and id.numeroRecibo = ? and id.idPolizaSeguros = ?", idOper,numRecibo, idPolizaSeguro);
			FmatfTRelAmortizaSeguro fmatfTRelAmortizaSeguro = lstfmatfTRelAmortizaSeguro.get(0);
			
			if(fmatfTRelAmortizaSeguro!=null){
				List<CobrosAmortizacion> consultalist = (List<CobrosAmortizacion>) findByProperties(CobrosAmortizacion.class, "id.amortizaciones.id.operaciones.idOper like ? and id.amortizaciones.id.numeroRecibo >= ? ",idOper,fmatfTRelAmortizaSeguro.getId().getNumeroRecibo());
				if(!consultalist.isEmpty()){
					return true;
				}
			}
			return false;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en consultarRenovacionesSeguros.");

		}
	}

	@Override
	public void cargaReversosRenovacionesSeguros(String nombreArchivo,InputStream contenido, Long idUsuario) throws FinanMadridException, ValidationException {
		log.debug("Cargando Bitacora de Archivos para Reversos de Seguros...");
		try {
			BitacoraCargaArchivo bitacora = new BitacoraCargaArchivo();
			
			//List<ReversoRenovacionSeguroBean> list = lectorExcel.leerExcel(ArchivosExcelHoja.RENOVACIONES_SEGUROS,nombreArchivo, contenido, ReversoRenovacionSeguroBean.class, idUsuario, bitacora );
			List<ReversoRenovacionSeguroBean> list = lectorExcel.leerExcel(ArchivosExcelHoja.REVERSOS_RENOVACION_SEGUROS, nombreArchivo, contenido, ReversoRenovacionSeguroBean.class, idUsuario, bitacora);
			ArchivoCargado 	cargaArchivo = (ArchivoCargado) findUniqueByProperties(ArchivoCargado.class, "nombreArchivo = ? ", nombreArchivo);
			
			if(cargaArchivo == null) {
				throw new ValidationException("error.validacion", "No se registró la carga de archivo en la base de datos");
			}
			
			int i = 1;
			int total = list.size();
			
			for (ReversoRenovacionSeguroBean element : list) {
				log.info(i +" de "+total+": "+element.getContrato()); 
				try {
					//TODO Ejecución de los Reversos
					//renovacionesSegurosManejador.ejecutarRenovacionSeguro(cargaArchivo, element, new CatUsuarios(idUsuario));
					ejecutarReversoRenovacion(element.getContrato(), idUsuario);
				} catch (Exception e) {
					bitacora.restarExito();
					String mensaje = SiafaHandlerException.obtenerMensaje(e);
					Exception ex = new Exception("GENERAL - Contrato "+element.getContrato()+" | "+ mensaje);
					bitacora.agregarMensajeError(ex, "Fila 0");
				}
				i++;
			}
			archivosManejador.guardarErroresCargaArchivo(cargaArchivo.getIdCargaArchivo(), bitacora);
			
		} catch (Exception e) {
			// TODO: handle exception
		}
	}
	
	public void ejecutarReversoRenovacion(String contrato, Long idUsuario) throws FinanMadridException, ValidationException{
		log.debug("Ejecución de Reversos de Seguros...");

		Operaciones operaciones = (Operaciones) findUniqueByProperties(Operaciones.class, "numeroContrato like ?", "%"+contrato+"%");

		Long numRecibo = (Long) findUniqueByProperties(FmatfTRelAmortizaSeguro.class, UniqueOperation.max("id.numeroRecibo"), "id.idOper = ? order by id.idPolizaSeguros desc", operaciones.getIdOper());
		
		Long idPolizaSeguro = (Long) findUniqueByProperties(FmatfTRelAmortizaSeguro.class, UniqueOperation.max("id.idPolizaSeguros"), "id.idOper = ? and id.numeroRecibo = ?", operaciones.getIdOper(),numRecibo);
		List<FmatfTRelAmortizaSeguro> lstfmatfTRelAmortizaSeguro = (List<FmatfTRelAmortizaSeguro>) findByProperties(FmatfTRelAmortizaSeguro.class, "id.idOper = ? and id.numeroRecibo = ? and id.idPolizaSeguros = ?", operaciones.getIdOper(),numRecibo, idPolizaSeguro);
		FmatfTRelAmortizaSeguro fmatfTRelAmortizaSeguro = lstfmatfTRelAmortizaSeguro.get(0);			
		//FmatfTRelAmortizaSeguro fmatfTRelAmortizaSeguro = (FmatfTRelAmortizaSeguro) getSiafaManejador().findUniqueByProperties(FmatfTRelAmortizaSeguro.class, "id.idOper = ? and id.numeroRecibo = ? order by id.idPolizaSeguros desc", operaciones.getIdOper(),numRecibo);

//		FmatfTRelAmortizaSeguro fmatfTRelAmortizaSeguro = (FmatfTRelAmortizaSeguro) getSiafaManejador().findUniqueByProperties(FmatfTRelAmortizaSeguro.class, "id.idOper = ? order by id.idPolizaSeguros desc", operaciones.getIdOper());
		Long numeroRecibo = 0L; 
		if(fmatfTRelAmortizaSeguro != null){
			if(fmatfTRelAmortizaSeguro.getId() != null){
				if(fmatfTRelAmortizaSeguro.getId().getNumeroRecibo() != null){
					numeroRecibo = fmatfTRelAmortizaSeguro.getId().getNumeroRecibo();
					//forma.setMensajeReciboIncremento("El numero de recibo de Incremento es: "+numeroRecibo);			
				}else{
					//forma.setMensajeReciboIncremento(" ");
				}
			}
		}
		
		if(consultarRecibosPagados(operaciones.getIdOper(),numRecibo)){
			//forma.setMensajeExistenPagosAReversar("Existen Recibos Con Pagos a Reversar");
			throw new ValidationException("error.validacion"," Existen Recibos Con Pagos a Reversar ", "");
		}else{
			//forma.setMensajeExistenPagosAReversar(" ");
		}
		
		guardarEliminacionReverso(operaciones.getIdOper(), numeroRecibo,fmatfTRelAmortizaSeguro.getId().getIdPolizaSeguros(),idUsuario);		
		
	}
	
	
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
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	public void setBitacoraAmortizacionesManejador(
			BitacoraAmortizacionesService bitacoraAmortizacionesManejador) {
		this.bitacoraAmortizacionesManejador = bitacoraAmortizacionesManejador;
	}

	public void setAccesoriosFinanManejador(
			AccesoriosFinanService accesoriosFinanManejador) {
		this.accesoriosFinanManejador = accesoriosFinanManejador;
	}

	public void setImpuestosManejador(ImpuestosService impuestosManejador) {
		this.impuestosManejador = impuestosManejador;
	}

	public void setCotizacionesManejador(CotizacionesService cotizacionesManejador) {
		this.cotizacionesManejador = cotizacionesManejador;
	}

	public void setConsultasAmortizacionesManejador(
			ConsultasAmortizacionesService consultasAmortizacionesManejador) {
		this.consultasAmortizacionesManejador = consultasAmortizacionesManejador;
	}

	public void setAmortizacionManejador(AmortizacionService amortizacionManejador) {
		this.amortizacionManejador = amortizacionManejador;
	}

	public void setAmortizacionDetalleManejador(
			AmortizacionDetalleService amortizacionDetalleManejador) {
		this.amortizacionDetalleManejador = amortizacionDetalleManejador;
	}

	public void setAmortizacionProporcionesManejador(
			AmortizacionProporcionesService amortizacionProporcionesManejador) {
		this.amortizacionProporcionesManejador = amortizacionProporcionesManejador;
	}

	public void setContabilidadManejador(ContabilidadService contabilidadManejador) {
		this.contabilidadManejador = contabilidadManejador;
	}

	public void setLectorExcel(LectorExcel<ReversoRenovacionSeguroBean> lectorExcel) {
		this.lectorExcel = lectorExcel;
	}

	public void setArchivosManejador(ArchivosService archivosManejador) {
		this.archivosManejador = archivosManejador;
	}

	public void setMensualidadManejador(MensualidadService mensualidadManejador) {
		this.mensualidadManejador = mensualidadManejador;
	}
	
}
