package finanmadrid.actions.cobranza.masivo;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.logger.RegistroTiempos;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.beans.activacion.DocumentPdfBean;
import finanmadrid.beans.activacion.OperacionBean;
import finanmadrid.beans.amortizador.AmortizadorBean;
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.comun.dominio.Mensajes;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes;
import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.AperturaConstantes.TipoPolizaCotizador;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.EstatusOperacion;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.activacion.ActivacionService;
import finanmadrid.dominio.activacion.ImpresionService;
import finanmadrid.dominio.amortizador.AmortizadorManejador;
import finanmadrid.dominio.apertura.RestructurarImpresoService;
import finanmadrid.dominio.catalogos.tarifas.ConsultasTarifasService;
import finanmadrid.dominio.consultas.ConsultaDetalleOperacionService;
import finanmadrid.dominio.contabilidad.ContabilidadService;
import finanmadrid.dominio.domicilios.DomiciliosService;
import finanmadrid.dominio.operacionesFinanmadrid.TarifaService;
import finanmadrid.dominio.seguros.SegurosService;
import finanmadrid.dominio.solicitud.solicitante.fisico.DatosLaboralesService;
import finanmadrid.dominio.telefonos.TelefonosService;
import finanmadrid.exceptions.CotizadorException;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.activacion.ActivacionForm;
import finanmadrid.forms.cobranza.masivo.ReestructuraCobranzaForm;
import finanmadrid.forms.menu.MenuForm;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.amortizaciones.SaldosAccesoriosFinanNiveladosSqlFilter;
import finanmadrid.persistencia.filters.cobros.ConsultaCobroReestructuraSqlFilter;
import finanmadrid.persistencia.pojo.Amortizaciones;
import finanmadrid.persistencia.pojo.AsientosContables;
import finanmadrid.persistencia.pojo.CatCuentasContables;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatPerfiles;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.CatStatusOperacion;
import finanmadrid.persistencia.pojo.CatTransacciones;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.Contabilidad;
import finanmadrid.persistencia.pojo.Cotizaciones;
import finanmadrid.persistencia.pojo.Domicilios;
import finanmadrid.persistencia.pojo.Empleos;
import finanmadrid.persistencia.pojo.FmatFtExpedienteCibanco;
import finanmadrid.persistencia.pojo.FmatFtRelReestructurados;
import finanmadrid.persistencia.pojo.FmatfTAmortizacionesDetalle;
import finanmadrid.persistencia.pojo.FmatfTCatPropietario;
import finanmadrid.persistencia.pojo.FmatfTCatStatusFormatopago;
import finanmadrid.persistencia.pojo.FmatfTContingenciaDetalle;
import finanmadrid.persistencia.pojo.FmatfTRefPolizas;
import finanmadrid.persistencia.pojo.FmatfTSaldoComisionInteres;
import finanmadrid.persistencia.pojo.FmatftMensualidadNivelada;
import finanmadrid.persistencia.pojo.InfEconomicaFisica;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.RelPagoProveedor;
import finanmadrid.persistencia.pojo.RelUsuarioPerfiles;
import finanmadrid.persistencia.pojo.ResidenciaMovtosCotizacion;
import finanmadrid.persistencia.pojo.SqlCobranza;
import finanmadrid.persistencia.pojo.SqlDatosCotizacion;
import finanmadrid.persistencia.pojo.Telefonos;
import finanmadrid.persistencia.pojo.VariantesExtra;
import finanmadrid.persistencia.pojo.Vehiculos;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;
import finanmadrid.persistencia.pojo.amortizacion.SqlSaldosVidaAutoCapital;
import finanmadrid.persistencia.pojo.cobros.SqlReestructuraCobro;
import finanmadrid.persistencia.pojo.tarifas.CatTarifas;
import finanmadrid.persistencia.pojo.tarifas.CondicionesTarifa;
import finanmadrid.persistencia.servicios.FilterService;
import hildebrando.framework.util.mail.SMTPTempPLD;

public class ReestructuraCobranzaAction extends SiafaBaseAction {
	private static final Log log = LogFactory.getLog(ReestructuraCobranzaAction.class);
	private FilterService filterService;
	private ConsultaDetalleOperacionService consultaDetalleOperacionManejador;
	@SuppressWarnings("unused")
	private ConsultasTarifasService consultasTarifasManejador;
	private DomiciliosService domicilioManejador;
	private TelefonosService telefonosManejador;
	private DatosLaboralesService datosLaboralesManejador;
	private RestructurarImpresoService restructurarImpresoManejador;
	private ImpresionService impresionManejador;
	private TarifaService tarifaManejador;
	private ActivacionService activacionManejador;
	private ContabilidadService contabilidadManejador; 
	private SegurosService segurosManejador;

	@SuppressWarnings({ "unchecked" })
	@Override
	protected void ejecutarOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws ValidationException, FinanMadridException, Exception {
		ReestructuraCobranzaForm forma =  (ReestructuraCobranzaForm)baseForm;
		log.info("Usuario:"+forma.getUser().getUsuario()+" - Ingreso a Pantalla de Carga Masiva de Cobranza  ...");		
		RelUsuarioPerfiles relUsuarioPerfiles = (RelUsuarioPerfiles) siafaManejador.findUniqueByProperties(RelUsuarioPerfiles.class, "id.catUsuarios.idUsuario = ? ", forma.getUser().getIdUsuario());
		CatPerfiles catPerfiles = (CatPerfiles) siafaManejador.findUniqueByProperties(CatPerfiles.class, "cvePerfil = ? ", relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil());
		
		if (new Long(SiafaConstantes.PERFIL_ADMINISTRADOR).equals(catPerfiles.getCvePerfil()) || new Long(SiafaConstantes.GERENTE_COBRANZA).equals(catPerfiles.getCvePerfil()) ||
				new Long(SiafaConstantes.VISITADOR).equals(catPerfiles.getCvePerfil()) || new Long(SiafaConstantes.SUPERVISOR_COBRANZA).equals(catPerfiles.getCvePerfil()) ||
				new Long(SiafaConstantes.COBRADOR).equals(catPerfiles.getCvePerfil())){
			
			forma.setBotonCobranza("VISUALIZAR_OK");
			forma.setBotonAnalisis("BLOQUEAR");
			
		}
		if (new Long(SiafaConstantes.PERFIL_ADMINISTRADOR).equals(catPerfiles.getCvePerfil()) || new Long(SiafaConstantes.PERFIL_ANALISTA_CREDITO).equals(catPerfiles.getCvePerfil())  || 
				new Long(SiafaConstantes.FORMALIZADOR).equals(catPerfiles.getCvePerfil()) || new Long(SiafaConstantes.MESA_DE_CONTROL).equals(catPerfiles.getCvePerfil()) ||
				new Long(SiafaConstantes.SUPERVISOR_CREDITO).equals(catPerfiles.getCvePerfil())  || new Long(SiafaConstantes.GERENTE_CREDITO).equals(catPerfiles.getCvePerfil())  ){
			
			forma.setBotonFormalizacion("VISUALIZAR_OK");
		}
		
		if (forma.getOp() != null){
				if("generarSolicitud".equals(forma.getOp())){
					
					if(forma.getFechaFinNuevoContrato() == null || forma.getMensualidadNormal() == null|| forma.getMensualidadCovid() == null ){  
						forma.setMensajeReestructuras("Favor de Simular cotizacion, antes de generar/actualizar solicitud");
						return;	
					}
					
					log.info("Usuario:"+forma.getUser().getUsuario()+" - generarSolicitud ...");		
						    Long idCotizacionNueva = null;
						    Long idCotizacionViejo = null;
						    Double comisionBaseInteres = 0.0;
						    Double comisionBaseIva = 0.0;
						    Cotizaciones cotizacionVieja = null;
						    Date fechaInicio =null;
							Long reciboTabla = 0L; 
							Double diferenciaComisionInteres = 0.0;
							Double diferenciaComisionIva = 0.0;
							Long solicitudVieja =new Long(forma.getIdProsOper());
							Double importeFinanciado = 0.0;
							Long reciboPivote = null;
							CatTarifas tasaBaseDefault = null;
							Double tasaBaseDefaultDato = null;
							
					Operaciones operaciones = (Operaciones) siafaManejador.findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ? ", solicitudVieja);		
					FmatFtRelReestructurados reestructuradosActualizar = (FmatFtRelReestructurados)siafaManejador.findUniqueByProperties(FmatFtRelReestructurados.class, "operaciones.idOper = ? ",operaciones.getIdOper());
					
					if(reestructuradosActualizar!= null){
					
						if(reestructuradosActualizar.getProspectoOperaciones() != null){
							Operaciones operacionesValidaContratoMaterializado = (Operaciones) siafaManejador.findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ? ", reestructuradosActualizar.getProspectoOperaciones().getIdProsOper());		
							if(operacionesValidaContratoMaterializado != null){
								forma.setMensajeReestructuras("Ya se ha generado un contrato por lo que no se puede ejecutar la generacion de solicitud");
								return;	
							}
						}
						
						//Operaciones operaciones = (Operaciones) siafaManejador.findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ? ", solicitudVieja);
						ConsultaCobroReestructuraSqlFilter filter = new ConsultaCobroReestructuraSqlFilter(">",operaciones.getIdOper());
						List <SqlReestructuraCobro> listaPaso1 = (List <SqlReestructuraCobro>) filterService.findBySqlFilter(filter);
						if(!listaPaso1.isEmpty()) {
							for (SqlReestructuraCobro element : listaPaso1) {
								if(element.getTotalCobro() > 0.0){
									forma.setMensajeReestructuras("Existe pago adelantado, indicar a finanzas el reverso del cobro adelantado del contrato: "+operaciones.getIdOper());
									return;	
								}
								reciboPivote = element.getNumeroRecibo();
								if(SiafaConstantes.UNO_LONG.equals(reciboPivote)){
									forma.setMensajeReestructuras("No se puede generar solicitud reestructurada en recibo 1 del contrato original");
									return;	
								}
								break;
								
							}	
						}else{ 
							forma.setMensajeReestructuras("No hay recibos disponibles para la reestructura "+operaciones.getIdOper());
						}
						List<Amortizaciones> consultalist = (List<Amortizaciones>) siafaManejador.findByProperties(Amortizaciones.class , "id.operaciones.idOper = ? and id.numeroRecibo = ?  ",operaciones.getIdOper(),reciboPivote);
						if(!consultalist.isEmpty()){
							for (Amortizaciones element : consultalist) {
								fechaInicio = element.getFechaInicio();
								reciboTabla = element.getNumeroRecibo();
								importeFinanciado = element.getInsoluto();
								break;
							}
						}
						
						
						VwProsVehiculoCotizacion vwProsVehiculoCotizacionActualizar = (VwProsVehiculoCotizacion)siafaManejador.findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", reestructuradosActualizar.getProspectoOperaciones().getIdProsOper());
						idCotizacionNueva = vwProsVehiculoCotizacionActualizar.getCotizaciones().getIdCotizacion();
						Long solicitudNueva = vwProsVehiculoCotizacionActualizar.getProspectoOperaciones().getIdProsOper();
						reestructuradosActualizar.setImporteFinanciado(importeFinanciado);
					
						List<Amortizaciones> consultaTotallist = (List<Amortizaciones>) siafaManejador.findByProperties(Amortizaciones.class , "id.operaciones.idOper = ? ",operaciones.getIdOper());
						Long reciboTotal =  (consultaTotallist.size()-(reciboTabla-1)) + forma.getCboPlazoExtendido();
						
						VwProsVehiculoCotizacion vwProsVehiculoCotizacionViejo = (VwProsVehiculoCotizacion) siafaManejador.findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", solicitudVieja);
						Cotizaciones cotizacionViejoPuente = (Cotizaciones) siafaManejador.findUniqueByProperties(Cotizaciones.class, "idCotizacion = ? ", vwProsVehiculoCotizacionViejo.getCotizaciones().getIdCotizacion());
						cotizacionVieja = cotizacionViejoPuente;
						

						CondicionesTarifa condicionesTarifa = null;
						if("DEFAULT_TARIFA_ORIGEN".equals(forma.getTarifas())){ 
							tasaBaseDefault =  cotizacionVieja.getCondicionesTarifa().getCatTarifas();
							tasaBaseDefaultDato = cotizacionVieja.getCondicionesTarifa().getTasaBase();
						} else{
							condicionesTarifa = (CondicionesTarifa) siafaManejador.findUniqueByProperties (CondicionesTarifa.class, "catTarifas.cveTarifa = ? ", new Long(forma.getTarifas()));
							tasaBaseDefault = condicionesTarifa.getCatTarifas();
							tasaBaseDefaultDato = condicionesTarifa.getTasaBase();
						}
						
						reestructuradosActualizar = seteoImportesNuevos(reciboTabla, operaciones.getIdOper(), reestructuradosActualizar);
						reestructuradosActualizar.setFecha(fechaInicio);
						reestructuradosActualizar.setPlazoReestructura(reciboTotal);
						reestructuradosActualizar.setTasaReestructura(tasaBaseDefaultDato);
						reestructuradosActualizar.setCveTarifa(new Long(tasaBaseDefault.getCveTarifa()));
						reestructuradosActualizar.setPlazoIncrementado(forma.getCboPlazoExtendido());
						reestructuradosActualizar.setPeriodoMesAnio(Parser.mkMesAnio(new Date()));
						
						VwProsVehiculoCotizacion vwProsVehiculoCotizacioNuevo =  (VwProsVehiculoCotizacion) siafaManejador.findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", solicitudNueva);
						Cotizaciones cotizacionNueva =  (Cotizaciones) siafaManejador.findUniqueByProperties(Cotizaciones.class, "idCotizacion = ? ", vwProsVehiculoCotizacioNuevo.getCotizaciones().getIdCotizacion());

						
						Long idContingencia =(Long) siafaManejador.getMax(FmatfTContingenciaDetalle.class,"id.idContingencia","operaciones.idOper = "+operaciones.getIdOper());
						
						FmatfTContingenciaDetalle fmatfTContingenciaDetalle =  (FmatfTContingenciaDetalle) siafaManejador.findUniqueByProperties(FmatfTContingenciaDetalle.class, "operaciones.idOper = ?  and id.idContingencia = ?  ", operaciones.getIdOper(),idContingencia.shortValue());
						if(fmatfTContingenciaDetalle!= null){
							
							
							Double totalComisionCotizaciones = vwProsVehiculoCotizacionViejo.getCotizaciones().getOriginalComisionInteres();
							Double totalComisionIvaCotizaciones = vwProsVehiculoCotizacionViejo.getCotizaciones().getOriginalComisionIva();
					
							Double totalComisionCobrada = (Double) siafaManejador.findUniqueByProperties(FmatfTSaldoComisionInteres.class, UniqueOperation.sum("comision"), "prospectoOperaciones.idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());
							Double totalComisionCobradaIva = (Double) siafaManejador.findUniqueByProperties(FmatfTSaldoComisionInteres.class, UniqueOperation.sum("iva_comision"), "prospectoOperaciones.idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());
					
							diferenciaComisionInteres = (totalComisionCotizaciones==null?0.0:totalComisionCotizaciones) - (totalComisionCobrada==null?0.0:totalComisionCobrada);
							diferenciaComisionIva = (totalComisionIvaCotizaciones==null?0.0:totalComisionIvaCotizaciones) - (totalComisionCobradaIva==null?0.0:totalComisionCobradaIva);
							
							reestructuradosActualizar.setImporteCovidInteres(diferenciaComisionInteres);
							reestructuradosActualizar.setImporteCovidIva(diferenciaComisionIva);
							reestructuradosActualizar.setMensualidadCovid(forma.getMensualidadCovid());
					
							cotizacionNueva.setComisionInteresTotal(diferenciaComisionInteres);
							cotizacionNueva.setComisionIvaTotal(diferenciaComisionIva);
							cotizacionNueva.setOriginalComisionInteres(diferenciaComisionInteres);
							cotizacionNueva.setOriginalComisionIva(diferenciaComisionIva);
							
							Long idCondicion = null;
							List<CondicionesTarifa> condicionesTarifaNueva = (List<CondicionesTarifa>) siafaManejador.findByProperties(CondicionesTarifa.class, "catTarifas.cveTarifa = ? ",new Long(tasaBaseDefault.getCveTarifa()));
							if(!condicionesTarifaNueva.isEmpty()){
								for (CondicionesTarifa element : condicionesTarifaNueva) {
									idCondicion = element.getIdCondicion();
									break;
								}
									
							} 
							//CondicionesTarifa condicionesTarifaNueva =  (CondicionesTarifa) siafaManejador.findUniqueByProperties(CondicionesTarifa.class, "catTarifas.cveTarifa = ? ", new Long(tasaBaseDefault.getCveTarifa()));
							cotizacionNueva.setCondicionesTarifa(new CondicionesTarifa(idCondicion));
							tarifaManejador.guardarComisionInteresReestructura(solicitudNueva, reestructuradosActualizar.getImporteCovidInteres(), reestructuradosActualizar.getImporteCovidIva(), reciboTotal, reestructuradosActualizar.getFecha(), null, null ); 
							
						}
						cotizacionNueva.setMensualidad(forma.getMensualidadNormal());
						cotizacionNueva.setPlazo(reciboTotal);
						cotizacionNueva.setFechaInicio(fechaInicio);
						cotizacionNueva.setFechaFin(Parser.mkDate(forma.getFechaFinNuevoContrato()));
						siafaManejador.guardar(cotizacionNueva);
						
						reestructuradosActualizar.setMensualidadNormal(forma.getMensualidadNormal());
						reestructuradosActualizar.setFechaVencimiento(Parser.mkDate(forma.getFechaFinNuevoContrato()));
						siafaManejador.guardar(reestructuradosActualizar);
						ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) siafaManejador.findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ", solicitudNueva);
						prospectoOperaciones.setCatStatusOperacion(new CatStatusOperacion(EstatusOperacion.INGRESADA.getClave()));
						siafaManejador.guardar(prospectoOperaciones); 
						forma.setMensajeReestructuras("Se han actualizado los datos de la solicitud Reestructurada: "+solicitudNueva);
						
					}else{ 
						
//						if(reestructuradosActualizar != null){
//								if(reestructuradosActualizar.getProspectoOperaciones() != null){
//								Operaciones operacionesValidaContratoMaterializado = (Operaciones) siafaManejador.findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ? ", reestructuradosActualizar.getProspectoOperaciones().getIdProsOper());		
//									if(operacionesValidaContratoMaterializado != null){
//										forma.setMensajeReestructuras("Ya se ha generado un contrato por lo que no se puede ejecutar la generacion de solicitud");
//										return;	
//									}
//							}
//						}
						VwProsVehiculoCotizacion vwProsVehiculoCotizacionViejo = (VwProsVehiculoCotizacion) siafaManejador.findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", solicitudVieja);
						Cotizaciones cotizacionViejoPuente = (Cotizaciones) siafaManejador.findUniqueByProperties(Cotizaciones.class, "idCotizacion = ? ", vwProsVehiculoCotizacionViejo.getCotizaciones().getIdCotizacion());
						cotizacionVieja = cotizacionViejoPuente;
						comisionBaseInteres = cotizacionVieja.getOriginalComisionInteres();
						comisionBaseIva = cotizacionVieja.getOriginalComisionIva();
						idCotizacionViejo = cotizacionVieja.getIdCotizacion();
						
						//Operaciones operaciones = (Operaciones) siafaManejador.findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ? ", solicitudVieja);
						ConsultaCobroReestructuraSqlFilter filter = new ConsultaCobroReestructuraSqlFilter(">",operaciones.getIdOper());
						List <SqlReestructuraCobro> listaPaso1 = (List <SqlReestructuraCobro>) filterService.findBySqlFilter(filter);
						if(!listaPaso1.isEmpty()) {
							for (SqlReestructuraCobro element : listaPaso1) {
								if(element.getTotalCobro() > 0.0){
									forma.setMensajeReestructuras("Existe pago adelantado, indicar a finanzas el reverso del cobro adelantado del contrato: "+operaciones.getIdOper());
									return;	
								}
								reciboPivote = element.getNumeroRecibo();
								if(SiafaConstantes.UNO_LONG.equals(reciboPivote)){ 
									forma.setMensajeReestructuras("No se puede generar solicitud reestructurada en recibo 1 del contrato original");
									return;
								} 
								break;
							}							
						}else{ 
							forma.setMensajeReestructuras("No hay recibos disponibles para la reestructura"+operaciones.getIdOper());
							return;
						}
						
						List<Amortizaciones> consultalist = (List<Amortizaciones>) siafaManejador.findByProperties(Amortizaciones.class , "id.operaciones.idOper = ? and id.numeroRecibo = ?  ",operaciones.getIdOper(),reciboPivote);
						if(!consultalist.isEmpty()){
							for (Amortizaciones element : consultalist) {
								fechaInicio = element.getFechaInicio();
								reciboTabla = element.getNumeroRecibo();
								importeFinanciado = element.getInsoluto();
								break;
							}
						}
						
						idCotizacionNueva = configurarCotizacionNueva(cotizacionViejoPuente, idCotizacionViejo,reciboTabla);
						Long solicitudNueva = restructurarImpresoManejador.consultarSolicitudNueva(solicitudVieja);
						
						
						ProspectoOperaciones prospectoOperaciones = restructurarImpresoManejador.consultarProspectoOperaciones(solicitudVieja, solicitudNueva);
						List<Prospecto> prospectoList = restructurarImpresoManejador.consultarProspectoReestructura(solicitudVieja, solicitudNueva);
						restructurarImpresoManejador.guardarSolicitudProspectoOperacionesReestructura(prospectoOperaciones,solicitudNueva);
						restructurarImpresoManejador.guardarSolicitudProspectoReestructura(prospectoList,idCotizacionNueva,forma.getUser().getUsuario(),prospectoOperaciones,forma.getIdPersona(),forma.getTipoPersona());
						restructurarImpresoManejador.guardarCancelarOperacionReestructura(solicitudVieja);
						//restructurarImpresoManejador.guardarCancelarPolizas(new Long(forma.getIdProsOper()));
						
						configurarAccesorioProsOper(solicitudNueva);
						
						FmatFtRelReestructurados fmatFtRelReestructurados = new FmatFtRelReestructurados();
						fmatFtRelReestructurados.setOperaciones(new Operaciones(operaciones.getIdOper()));
						fmatFtRelReestructurados.setProspectoOperaciones(new ProspectoOperaciones(solicitudNueva));
						fmatFtRelReestructurados.setImporteFinanciado(importeFinanciado);
						fmatFtRelReestructurados.setPeriodoMesAnio(Parser.mkMesAnio(new Date()));
					
						List<Amortizaciones> consultaTotallist = (List<Amortizaciones>) siafaManejador.findByProperties(Amortizaciones.class , "id.operaciones.idOper = ? ",operaciones.getIdOper());
						Long reciboTotal =  (consultaTotallist.size()-(reciboTabla-1)) + forma.getCboPlazoExtendido();
						fmatFtRelReestructurados = seteoImportesNuevos(reciboTabla, operaciones.getIdOper(), fmatFtRelReestructurados);
						fmatFtRelReestructurados.setFecha(fechaInicio);
						fmatFtRelReestructurados.setPlazoReestructura(reciboTotal);
						fmatFtRelReestructurados.setPlazoIncrementado(forma.getCboPlazoExtendido());
						
						CondicionesTarifa condicionesTarifa = null;
						
						if("DEFAULT_TARIFA_ORIGEN".equals(forma.getTarifas())){ 
							tasaBaseDefault =  cotizacionVieja.getCondicionesTarifa().getCatTarifas();
							tasaBaseDefaultDato = cotizacionVieja.getCondicionesTarifa().getTasaBase();
						} else{
							condicionesTarifa = (CondicionesTarifa) siafaManejador.findUniqueByProperties (CondicionesTarifa.class, "catTarifas.cveTarifa = ? ", new Long(forma.getTarifas()));
							tasaBaseDefault = condicionesTarifa.getCatTarifas();
							tasaBaseDefaultDato = condicionesTarifa.getTasaBase();
						}
						
						fmatFtRelReestructurados.setCveTarifa(new Long(tasaBaseDefault.getCveTarifa()));
						fmatFtRelReestructurados.setTasaReestructura(tasaBaseDefaultDato);
						
						VwProsVehiculoCotizacion vwProsVehiculoCotizacioNuevo =  (VwProsVehiculoCotizacion) siafaManejador.findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", solicitudNueva);
						Cotizaciones cotizacionNueva =  (Cotizaciones) siafaManejador.findUniqueByProperties(Cotizaciones.class, "idCotizacion = ? ", vwProsVehiculoCotizacioNuevo.getCotizaciones().getIdCotizacion());

						Long idContingencia =(Long) siafaManejador.getMax(FmatfTContingenciaDetalle.class,"id.idContingencia","operaciones.idOper = "+operaciones.getIdOper());

						FmatfTContingenciaDetalle fmatfTContingenciaDetalle =  (FmatfTContingenciaDetalle) siafaManejador.findUniqueByProperties(FmatfTContingenciaDetalle.class, "operaciones.idOper = ?  and id.idContingencia = ? ", operaciones.getIdOper(),idContingencia.shortValue());
						if(fmatfTContingenciaDetalle!= null){
							
							
							Double totalComisionCotizaciones = comisionBaseInteres;
							Double totalComisionIvaCotizaciones = comisionBaseIva;
					
							Double totalComisionCobrada = (Double) siafaManejador.findUniqueByProperties(FmatfTSaldoComisionInteres.class, UniqueOperation.sum("comision"), "prospectoOperaciones.idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());
							Double totalComisionCobradaIva = (Double) siafaManejador.findUniqueByProperties(FmatfTSaldoComisionInteres.class, UniqueOperation.sum("iva_comision"), "prospectoOperaciones.idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());
					
							diferenciaComisionInteres = (totalComisionCotizaciones==null?0.0:totalComisionCotizaciones) - (totalComisionCobrada==null?0.0:totalComisionCobrada);
							diferenciaComisionIva = (totalComisionIvaCotizaciones==null?0.0:totalComisionIvaCotizaciones) - (totalComisionCobradaIva==null?0.0:totalComisionCobradaIva);
							
							fmatFtRelReestructurados.setImporteCovidInteres(diferenciaComisionInteres);
							fmatFtRelReestructurados.setImporteCovidIva(diferenciaComisionIva);
							fmatFtRelReestructurados.setMensualidadCovid(forma.getMensualidadCovid());
					
							cotizacionNueva.setComisionInteresTotal(diferenciaComisionInteres);
							cotizacionNueva.setComisionIvaTotal(diferenciaComisionIva);
							cotizacionNueva.setOriginalComisionInteres(diferenciaComisionInteres);
							cotizacionNueva.setOriginalComisionIva(diferenciaComisionIva);
							tarifaManejador.guardarComisionInteresReestructura(solicitudNueva, fmatFtRelReestructurados.getImporteCovidInteres(), fmatFtRelReestructurados.getImporteCovidIva(), reciboTotal, fmatFtRelReestructurados.getFecha(), null, null ); 
						}
						
						Long idCondicion = null;
						List<CondicionesTarifa> condicionesTarifaNueva = (List<CondicionesTarifa>) siafaManejador.findByProperties(CondicionesTarifa.class, "catTarifas.cveTarifa = ? ",new Long(tasaBaseDefault.getCveTarifa()));
						if(!condicionesTarifaNueva.isEmpty()){
							for (CondicionesTarifa element : condicionesTarifaNueva) {
								idCondicion = element.getIdCondicion();
								break;
							}
								
						} 
						//CondicionesTarifa condicionesTarifaNueva =  (CondicionesTarifa) siafaManejador.findUniqueByProperties(CondicionesTarifa.class, "catTarifas.cveTarifa = ? ", new Long(tasaBaseDefault.getCveTarifa()));
						cotizacionNueva.setCondicionesTarifa(new CondicionesTarifa(idCondicion));
						cotizacionNueva.setMensualidad(forma.getMensualidadNormal());
						cotizacionNueva.setPlazo(reciboTotal);
						cotizacionNueva.setFechaInicio(fechaInicio);
						cotizacionNueva.setFechaFin(Parser.mkDate(forma.getFechaFinNuevoContrato()));
						siafaManejador.guardar(cotizacionNueva);
						
						
						fmatFtRelReestructurados.setMensualidadNormal(forma.getMensualidadNormal());
						fmatFtRelReestructurados.setFechaVencimiento(Parser.mkDate(forma.getFechaFinNuevoContrato()));
						siafaManejador.guardar(fmatFtRelReestructurados);
						
						
						
						List<FmatFtExpedienteCibanco> fmatFtExpedienteCibancoLista = null;
						FmatFtExpedienteCibanco fmatFtExpedienteCibanco = null;
						
						CatParametros catParametros  = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.SWITCH_EXPEDIENTES_CIBANCO);
						
						if("ACTIVO".equals(catParametros.getValor())){
							fmatFtExpedienteCibancoLista = (List<FmatFtExpedienteCibanco>) siafaManejador.findByProperties(FmatFtExpedienteCibanco.class, "prospectoOperaciones.idProsOper = ? ",solicitudNueva);
							if(!fmatFtExpedienteCibancoLista.isEmpty()) {
								for (FmatFtExpedienteCibanco element : fmatFtExpedienteCibancoLista) {
									element.setCatUsuarios(new CatUsuarios(forma.getUser().getIdUsuario()));
									element.setProspectoOperaciones(new ProspectoOperaciones(solicitudNueva));
									element.setFecha(new Date());
									siafaManejador.guardar(element);
								}
							}else {
								fmatFtExpedienteCibanco = new FmatFtExpedienteCibanco();
								fmatFtExpedienteCibanco.setCatUsuarios(new CatUsuarios(forma.getUser().getIdUsuario()));
								fmatFtExpedienteCibanco.setProspectoOperaciones(new ProspectoOperaciones(solicitudNueva));
								fmatFtExpedienteCibanco.setFecha(new Date());
								siafaManejador.guardar(fmatFtExpedienteCibanco);
							}
						}
						
						
						forma.setMensajeReestructuras("Se ha generado solicitud Reestructurada: "+solicitudNueva);
						
						
					}
								

				}	
				
				
				if("generarContrato".equals(forma.getOp())){
					log.info("Usuario:"+forma.getUser().getUsuario()+" - generarContrato ...");	
					
					forma.setOpera("doctos");
					forma.setOp("saveSign");
					forma.setFecFirma(Parser.shDate(new Date()));
					forma.setFechaVigenciaPoliza(Parser.shDate(new Date()));
					MenuForm menu = new MenuForm();
					menu.setUser(forma.getUser());

					forma.setOper(new OperacionBean());
					forma.getOper().setUser(forma.getUser());
					forma.getOper().setDatos(usuarioManejador.getDatosPerNivelByUsuario(forma.getUser()));
						
					forma.setPdf(new ArrayList<DocumentPdfBean>());
					session.removeAttribute("bean");
					session.removeAttribute("pagos");
					
					if (forma.getOp() == null) {
						forma.setOp("");
					}

					
			 	    RegistroTiempos tiempo = new RegistroTiempos("REESTRUCTURA_IMPRESION","CONSULTAR");
					tiempo.start();
					
					Operaciones operacionesViejo = (Operaciones) siafaManejador.findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ? ", new Long(forma.getIdProsOper()));
					Long idPropietarioViejo = operacionesViejo.getFmatfTCatPropietario().getIdPropietario();
					
					FmatFtRelReestructurados fmatFtRelReestructurados = (FmatFtRelReestructurados)siafaManejador.findUniqueByProperties(FmatFtRelReestructurados.class, "operaciones.idOper = ? ",operacionesViejo.getIdOper());
					if(fmatFtRelReestructurados==null){
						forma.setMensajeReestructuras("No se ha generado la solicitud");
						return;
					} 
					if(fmatFtRelReestructurados!=null){
						if(!Parser.mkMesAnio(new Date()).equals(fmatFtRelReestructurados.getPeriodoMesAnio())){
							forma.setMensajeReestructuras("Estas generando contrato en un periodo distinto al de la generacion de solicitud ");
							return;
						}
					} 
					forma.setComboAseguradoras(operacionesViejo.getFmatfTCatAseguradoras().getIdAseguradora());
					forma.setFecFirma(Parser.shDate(fmatFtRelReestructurados.getFecha()));
					forma.setFechaVigenciaPoliza(Parser.shDate(fmatFtRelReestructurados.getFecha()));
				    forma.setSolicitudNuevo(fmatFtRelReestructurados.getProspectoOperaciones().getIdProsOper().toString());
					
				    if(!"".equals(forma.getSolicitudNuevo())){
						setearTipoBroker(forma, new Long(forma.getSolicitudNuevo()));
						setearIdCotizacion(forma, new Long(forma.getSolicitudNuevo()));
					}
					ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) siafaManejador.findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ", new Long(forma.getSolicitudNuevo()));
										
					if(operacionesViejo != null) {
						if(operacionesViejo.getProspectoOperaciones() != null) {
							if(operacionesViejo.getProspectoOperaciones().getIdProsOper() != null) {
								if(forma.getSolicitudNuevo() != null) {
									segurosManejador.guardarFusionadoFunerarioVidaReestructura(operacionesViejo.getProspectoOperaciones().getIdProsOper(),Parser.mkLong(forma.getSolicitudNuevo()));
								}
							}
						}
					}
					
					//GENERA CONTRATO
					if(EstatusOperacion.APROBADO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus()) ){
						if(!"emitirPolizasMultiple".equals(forma.getOp())){
							forma.setPolizaAuto("NO_POLIZA");
							forma.setUrlEmisionPolizaAuto("NO_POLIZA");
							forma.setPolizaVida("NO_POLIZA");
							forma.getOper().setPolizaVidaBean("NO_POLIZA");
							forma.setUrlEmisionPolizaVida("NO_POLIZA");
						}
						
					 	forma.setIdProsOper(forma.getSolicitudNuevo());
						impresionManejador.center(forma);		
						forma.setMensajeReestructuras("Se ha generado contrato.");
					}else{
						forma.setMensajeReestructuras("Para generar Contrato el estatus debe ser APROBADO");
					} 
					
					
					Operaciones operacionesNuevo = (Operaciones) siafaManejador.findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ? ", fmatFtRelReestructurados.getProspectoOperaciones().getIdProsOper());
					if(operacionesNuevo != null) {
						operacionesNuevo.setFmatfTCatPropietario(new FmatfTCatPropietario(idPropietarioViejo));
						siafaManejador.guardar(operacionesNuevo);
					} 
					tiempo.detener();
					tiempo.imprimir();
					
				}	
				
				if("generarFormalizacion".equals(forma.getOp())){ 
					Operaciones operacionesNuevo = (Operaciones) siafaManejador.findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ? ", new Long(forma.getSolicitudNuevo()));
					if(operacionesNuevo==null){ 
						forma.setMensajeReestructuras("Para pasar a Formalizacion se requiere generar solicitud y contrato");
						return;
					} 
						ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) siafaManejador.findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ", new Long(forma.getSolicitudNuevo()));
						prospectoOperaciones.setFmatfTCatStatusFormatopago(new FmatfTCatStatusFormatopago(SiafaConstantes.ESTATUS_MESACONTROL));
						siafaManejador.guardar(prospectoOperaciones);
						
						SMTPTempPLD smtpCobranza = new SMTPTempPLD();
						String contratos = ""; 
						String direccion= "eazuara@finanmadrid.com.mx";
						
						String ccp[] = new String[4];
						ccp[0] = "lfernandez@finanmadrid.com.mx";
						ccp[1] = "pgutierrez@cibanco.com";
						ccp[2] = "edjimenez@finanmadrid.com.mx";
						ccp[3] = "dhernandez@finanmadrid.com.mx";
						contratos += "La operacion reestructurada: "+operacionesNuevo.getNumeroContrato()+" se envio a formalizacion:  \n";
						String leyeda = "";
						smtpCobranza.sendReestructuraFormalizacion
						(contratos
								, direccion
								, ccp
								, null
								, null
								, false
								, null
								, null
								, leyeda
								, ""
								,null
								,new Long(0L));
						
						forma.setMensajeReestructuras("El contrato esta en Formalizacion");
						
				}
				
				if("generarSimulacion".equals(forma.getOp())){ 
					Double tasaBaseDefault = 0.0;
					Long reciboTabla = 0L; 
					Long solicitudVieja = new Long(forma.getIdProsOper());
					Operaciones operaciones = (Operaciones) siafaManejador.findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ? ", solicitudVieja);
					VwProsVehiculoCotizacion vwProsVehiculoCotizacionViejo = (VwProsVehiculoCotizacion) siafaManejador.findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", solicitudVieja);
					Cotizaciones cotizacionViejoPuente = (Cotizaciones) siafaManejador.findUniqueByProperties(Cotizaciones.class, "idCotizacion = ? ", vwProsVehiculoCotizacionViejo.getCotizaciones().getIdCotizacion());
					ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) siafaManejador.findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ", solicitudVieja);
					//VwProsAccesoriosFinanciados vwProsAccesoriosFinanciados = (VwProsAccesoriosFinanciados) siafaManejador.findUniqueByProperties(VwProsAccesoriosFinanciados.class, "idProsOper = ? ",solicitudVieja);
					
					List<ResidenciaMovtosCotizacion> internoResidenciaMovtosCotizacionList = (List<ResidenciaMovtosCotizacion>) siafaManejador.findByProperties(ResidenciaMovtosCotizacion.class, " id.catOpcionesAccesorios.idOpcionAccesorio = 3 and catFormaLiquidacion.idFormaLiquidacion = 2 and id.cotizaciones.idCotizacion = ? ",vwProsVehiculoCotizacionViejo.getCotizaciones().getIdCotizacion());
					List<ResidenciaMovtosCotizacion> externoResidenciaMovtosCotizacionList = (List<ResidenciaMovtosCotizacion>) siafaManejador.findByProperties(ResidenciaMovtosCotizacion.class, " id.catOpcionesAccesorios.idOpcionAccesorio = 8 and catFormaLiquidacion.idFormaLiquidacion = 2 and id.cotizaciones.idCotizacion = ? ",vwProsVehiculoCotizacionViejo.getCotizaciones().getIdCotizacion());

					
					//Long matchVariantes = 0L;
					
					Long reciboPivote = 0L;
					//Date fechaEntradaReferencia = null;
					ConsultaCobroReestructuraSqlFilter filter = new ConsultaCobroReestructuraSqlFilter(">",operaciones.getIdOper());
					List <SqlReestructuraCobro> listaPaso1 = (List <SqlReestructuraCobro>) filterService.findBySqlFilter(filter);
					if(!listaPaso1.isEmpty()) {
						for (SqlReestructuraCobro element : listaPaso1) {
//							if(element.getTotalCobro() > 0.0){
//								forma.setMensajeReestructuras("Existe pago adelantado, indicar a finanzas el reverso del cobro adelantado del contrato: "+operaciones.getIdOper());
//								return;	
//							}
							reciboPivote = element.getNumeroRecibo();
							if(SiafaConstantes.UNO_LONG.equals(reciboPivote)){ 
								forma.setMensajeReestructuras("No se puede generar solicitud reestructurada en recibo 1 del contrato original");
								return;
							}
							break;
							
						}	
					}else{ 
						forma.setMensajeReestructuras("No hay recibos disponibles para la reestructura "+operaciones.getIdOper());
						return;
					}
					
					Date fechaInicio =null;
					List<Amortizaciones> consultalist = (List<Amortizaciones>) siafaManejador.findByProperties(Amortizaciones.class , "id.operaciones.idOper = ? and id.numeroRecibo = ?  ",operaciones.getIdOper(),reciboPivote);
					if(!consultalist.isEmpty()){
						for (Amortizaciones element : consultalist) {
							fechaInicio = element.getFechaInicio();
							reciboTabla = element.getNumeroRecibo();
							break;
						}
					}
					
					List<Amortizaciones> consultaTotallist = (List<Amortizaciones>) siafaManejador.findByProperties(Amortizaciones.class , "id.operaciones.idOper = ? ",operaciones.getIdOper());
					Long reciboTotal =  (consultaTotallist.size()-(reciboTabla-1)) + forma.getCboPlazoExtendido();
					
					Long reciboTotalInteger = reciboTotal;
					forma.setFechaFinNuevoContrato(Parser.shDate(Parser.obtenerFechaRestandoOsumandoMeses(fechaInicio, reciboTotalInteger.intValue())));

					
					double[ ] vz = new double[reciboTotal.intValue()];
					Date[ ] vzFecha = new Date[reciboTotal.intValue()];
					String answer[] = new String[3];
					answer[0] = "";
					@SuppressWarnings("unused")
					int contadorVariantes = 0;
					Long contadorFechas = 0L;
					
					List<VariantesExtra> variantesExtralist = (List<VariantesExtra>) siafaManejador.findByProperties(VariantesExtra.class , "id.cotizaciones.idCotizacion = ? and id.numeroPago  >= ? ",vwProsVehiculoCotizacionViejo.getCotizaciones().getIdCotizacion(),reciboTabla);
					for (@SuppressWarnings("unused") Date elementFecha : vzFecha) {
						if(SiafaConstantes.CERO_LONG.equals(contadorFechas)){ 
							vzFecha[0] = fechaInicio;
							System.out.println(contadorFechas+"__"+fechaInicio);
						}else{ 
							fechaInicio = Parser.obtenerFechaSumandoMes(fechaInicio,SiafaConstantes.UNO_LONG);
							vzFecha[(int)(long)contadorFechas] = fechaInicio;
							System.out.println(contadorFechas+"__"+fechaInicio);
						}	
						contadorFechas++;
					}
							
					Long contadorColocarFecha = 0L;
					if(!variantesExtralist.isEmpty()){   
						for (VariantesExtra element : variantesExtralist) {
							for (Date elementFecha : vzFecha) {
								
								if(Parser.mkDate(Parser.shDate(elementFecha)).equals(Parser.mkDate(Parser.shDate(element.getFechaPago())))){  
									vz[(int)(long)contadorColocarFecha] = element.getImportePago();
									contadorColocarFecha = SiafaConstantes.CERO_LONG;
									break;
								}
								contadorColocarFecha++;
							}	
						}
					} 
					
					
					AmortizadorBean bean = new AmortizadorBean();
					bean.setPlazo((int) (long) reciboTotal);
					
					
					
					if(TipoPolizaCotizador.ANUAL_NIVELADO.getId().equals(prospectoOperaciones.getFmatfTCatTipoPoliza().getIdTipoPoliza())){
					
						Double saldoAutoCapitalTotal = 0.0;
						Double saldoVidaCapitalTotal = 0.0;
						
						SaldosAccesoriosFinanNiveladosSqlFilter  filterSaldo =new SaldosAccesoriosFinanNiveladosSqlFilter(operaciones.getIdOper(), reciboTabla);
						List <SqlSaldosVidaAutoCapital> datosAutoVidaCapitalSumadoList = (List <SqlSaldosVidaAutoCapital>) filterService.findBySqlFilter(filterSaldo);
						
						if(!datosAutoVidaCapitalSumadoList.isEmpty()) {
							for (SqlSaldosVidaAutoCapital element : datosAutoVidaCapitalSumadoList) {
								saldoAutoCapitalTotal = (element.getSaldoCapitalAuto()==null?0.0:element.getSaldoCapitalAuto());
								saldoVidaCapitalTotal = (element.getSaldoCapitalVida()==null?0.0:element.getSaldoCapitalVida());
							}
						}
						
						if(saldoVidaCapitalTotal > 0.0){
								bean.setImporteSeguroVidaDoceMeses(Parser.round2(saldoVidaCapitalTotal));
						}
						if(saldoAutoCapitalTotal > 0.0 ){
								bean.setImporteSeguroAutoDoceMeses(Parser.round2(saldoAutoCapitalTotal));
						}
						bean.setTipoPoliza(TipoPolizaCotizador.ANUAL.getDescripcion());
						
					}else {
					
						
						List<FmatfTAmortizacionesDetalle> tablaSeguroVida = (List<FmatfTAmortizacionesDetalle>) siafaManejador.findByProperties(FmatfTAmortizacionesDetalle.class
								, "id.numeroRecibo = ? and id.idOper = ? and id.idAccesorio = 2 ",reciboTabla,operaciones.getIdOper());
						List<FmatfTAmortizacionesDetalle> tablaSeguroAuto = (List<FmatfTAmortizacionesDetalle>) siafaManejador.findByProperties(FmatfTAmortizacionesDetalle.class
								, "id.numeroRecibo = ? and id.idOper = ? and id.idAccesorio = 3 ",reciboTabla,operaciones.getIdOper());
						

						
						if(!tablaSeguroVida.isEmpty()){
							for (FmatfTAmortizacionesDetalle element : tablaSeguroVida) {
								bean.setImporteSeguroVidaDoceMeses(element.getInsoluto());
							}
						}
						if(!tablaSeguroAuto.isEmpty()){
							for (FmatfTAmortizacionesDetalle element : tablaSeguroAuto) {
								bean.setImporteSeguroAutoDoceMeses(element.getInsoluto());
							}
						}
						bean.setTipoPoliza(prospectoOperaciones.getFmatfTCatTipoPoliza().getDescripcion());
						
					}


					if(!externoResidenciaMovtosCotizacionList.isEmpty()){
						bean.setSeguroExternoActivo(true);
					}else{
						bean.setSeguroExternoActivo(false);
					}
					
					if(prospectoOperaciones.getSeguroGratis() != null){
						if(AperturaConstantes.SEGURO_GRATIS.equals(prospectoOperaciones.getSeguroGratis())){
							bean.setSeguroGratisActivo(true);
						}else{
							bean.setSeguroGratisActivo(false);
						}
					}else{
						bean.setSeguroGratisActivo(false);
					}
					
					if(!internoResidenciaMovtosCotizacionList.isEmpty()){
						bean.setSeguroContadoActivo(true);
					}else{
						bean.setSeguroContadoActivo(false);
					}
					
					bean.setImporteSeguroAutoDoceMesesSubsecuente(0.0);
					if(TipoPolizaCotizador.ANUAL_NIVELADO.getId().equals(prospectoOperaciones.getFmatfTCatTipoPoliza().getIdTipoPoliza())){
						
						FmatftMensualidadNivelada fmatftMensualidadNivelada = (FmatftMensualidadNivelada) siafaManejador.findUniqueByProperties(FmatftMensualidadNivelada.class, "prospectoOperaciones.idProsOper = ? ",solicitudVieja);
						if(fmatftMensualidadNivelada != null) {
							if(fmatftMensualidadNivelada.getMontoSubsecuentes() != null) {
								bean.setImporteSeguroAutoDoceMesesSubsecuente(fmatftMensualidadNivelada.getMontoSubsecuentes());
							}
						}
					}
					
					if(!consultaTotallist.isEmpty()){   
						for (Amortizaciones element : consultaTotallist) {
							if(reciboTabla.equals(element.getId().getNumeroRecibo())){   
								bean.setMonFinan(element.getInsoluto());
								break;
							}
						}
					} 
					bean.setMensExt(0);
					CondicionesTarifa  condicionesTarifa = null;
					
					if("DEFAULT_TARIFA_ORIGEN".equals(forma.getTarifas())){ 
						tasaBaseDefault = cotizacionViejoPuente.getCondicionesTarifa().getTasaBase();
					} else{
						condicionesTarifa = (CondicionesTarifa) siafaManejador.findUniqueByProperties (CondicionesTarifa.class, "catTarifas.cveTarifa = ? ", new Long(forma.getTarifas()));
						tasaBaseDefault = condicionesTarifa.getTasaBase();
					}

					bean.setTasa(new Double(tasaBaseDefault) / 100);
					bean.setIva(cotizacionViejoPuente.getCatIva().getValor());
					AmortizadorManejador handler = new AmortizadorManejador();
					try {
						handler.iniInter(bean);
						if (vz == null) {
							
							handler.genMensual(bean, true,0,0.0);

						} else {
							handler.mkVaria(vz, bean);
							handler.mkVaria(bean);
							handler.genMensualExtra(bean, true,0,0.0);
						}
						handler.mkAmortiza(bean);
					} catch (CotizadorException e) {
						e.printStackTrace();
					}
					answer[1] = bean.getMensExt() + "";
					Double mensualidad = new Double(answer[1]);
					forma.setMensualidadCovid(0.0);
					
						Long idContingencia =(Long) siafaManejador.getMax(FmatfTContingenciaDetalle.class,"id.idContingencia","operaciones.idOper = "+operaciones.getIdOper());
					
						FmatfTContingenciaDetalle fmatfTContingenciaDetalle =  (FmatfTContingenciaDetalle) siafaManejador.findUniqueByProperties(FmatfTContingenciaDetalle.class, "operaciones.idOper = ? and id.idContingencia = ? ", operaciones.getIdOper(), idContingencia.shortValue());
						if(fmatfTContingenciaDetalle!= null){
							
							Double diferenciaComisionInteres = 0.0;
							Double diferenciaComisionIva = 0.0;
							
							Double totalComisionCotizaciones = cotizacionViejoPuente.getOriginalComisionInteres();
							Double totalComisionIvaCotizaciones = cotizacionViejoPuente.getOriginalComisionIva();
				
							Double totalComisionCobrada = (Double) siafaManejador.findUniqueByProperties(FmatfTSaldoComisionInteres.class, UniqueOperation.sum("comision"), "prospectoOperaciones.idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());
							Double totalComisionCobradaIva = (Double) siafaManejador.findUniqueByProperties(FmatfTSaldoComisionInteres.class, UniqueOperation.sum("iva_comision"), "prospectoOperaciones.idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());
	
							diferenciaComisionInteres = (totalComisionCotizaciones==null?0.0:totalComisionCotizaciones) - (totalComisionCobrada==null?0.0:totalComisionCobrada);
							diferenciaComisionIva = (totalComisionIvaCotizaciones==null?0.0:totalComisionIvaCotizaciones) - (totalComisionCobradaIva==null?0.0:totalComisionCobradaIva);
							
							Double mensualidadCovidSimulador=tarifaManejador.consultarComisionInteresReestructura
							(diferenciaComisionInteres
									, diferenciaComisionIva
									, reciboTotal);
							
							forma.setMensualidadCovid(mensualidadCovidSimulador);
						}
	
					forma.setMensualidadNormal(mensualidad);
					forma.setPlazoReestrucuturaTxt(reciboTotal);
					forma.setTarifaReestructuraTxt(tasaBaseDefault);
					forma.setMensajeReestructuras("Se ejecuto la Simulacion");

				}
				
				if("generarActivacion".equals(forma.getOp())){
					RegistroTiempos tiempo = new RegistroTiempos("REESTRUCTURA_ACTIVACION","CONSULTAR");
					forma.setOp("activaOpera");
					forma.setOpera("activa");
					FmatFtRelReestructurados fmatFtRelReestructurados = (FmatFtRelReestructurados) siafaManejador.findUniqueByProperties(FmatFtRelReestructurados.class, "prospectoOperaciones.idProsOper = ? ",new Long(forma.getSolicitudNuevo()));

					forma.setFecFirma(Parser.shDate(fmatFtRelReestructurados.getFecha()));
					forma.setFechaVigenciaPoliza(Parser.shDate(fmatFtRelReestructurados.getFecha()));
					MenuForm menu = new MenuForm();
					menu.setUser(forma.getUser());

					forma.setOper(new OperacionBean());
					forma.getOper().setUser(forma.getUser());
					forma.getOper().setDatos(usuarioManejador.getDatosPerNivelByUsuario(forma.getUser()));
						
					forma.setPdf(new ArrayList<DocumentPdfBean>());
					session.removeAttribute("bean");
					session.removeAttribute("pagos");
					
					ProspectoOperaciones prospectoOperacionesNuevo = (ProspectoOperaciones) siafaManejador.findUniqueByProperties
					(ProspectoOperaciones.class, "idProsOper = ? ",fmatFtRelReestructurados.getProspectoOperaciones().getIdProsOper());

					if(SiafaConstantes.ESTATUS_VIGENTE.equals(prospectoOperacionesNuevo.getCatStatusOperacion().getCveStatus())){
						forma.setMensajeReestructuras("El contrato reestructurado ya esta en vigente");
						return;
					}
					Operaciones operacionesPuenteValidaNuevo = (Operaciones)siafaManejador.findUniqueByProperties
					(Operaciones.class, "prospectoOperaciones.idProsOper = ? ",prospectoOperacionesNuevo.getIdProsOper());
					List<AsientosContables> consultalist = null;
					if(operacionesPuenteValidaNuevo != null){
						consultalist = (List<AsientosContables>) siafaManejador.findByProperties(AsientosContables.class, 
							" operaciones.idOper = ? ",operacionesPuenteValidaNuevo.getIdOper());
						
						if(!consultalist.isEmpty()){
							forma.setMensajeReestructuras("el contrato reestructurado ya tiene contabilidad");
							return;
						}
					}

					
					if (forma.getOp() == null) {
						forma.setOp("");
					}
					if (forma.getOp().equals(Mensajes.messages.getMessage("Accion.activaOpera"))) {
			
						guardarPolizasAutoVida(new Long(forma.getSolicitudNuevo()));
						forma.setIdProsOper(forma.getSolicitudNuevo());
					}
					
					forma.setPolizaSeguro("REESTRUCTURA");
					
					
					if(!determinarActivacionValidaXPeriodo()){
							forma.setMensajeReestructuras("No activado por cierre contable");
							return;
						}
					
					activacionManejador.center(forma);
					
					
					ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) siafaManejador.findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ",fmatFtRelReestructurados.getOperaciones().getProspectoOperaciones().getIdProsOper());
					prospectoOperaciones.setCatStatusOperacion(new CatStatusOperacion(EstatusOperacion.REESTRUCTURADO.getClave()));
					siafaManejador.guardar(prospectoOperaciones);
					
					prospectoOperacionesNuevo.setFmatfTCatStatusFormatopago(new FmatfTCatStatusFormatopago(5L));
					prospectoOperacionesNuevo.setCatStatusOperacion(new CatStatusOperacion(EstatusOperacion.VIGENTE.getClave()));
					siafaManejador.guardar(prospectoOperacionesNuevo);
					
					Operaciones Operaciones = (Operaciones)siafaManejador.findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ? ",fmatFtRelReestructurados.getProspectoOperaciones().getIdProsOper());
					if(fmatFtRelReestructurados != null){ 
						guardarRegistroContableReestructuras(Operaciones.getIdOper()
								,fmatFtRelReestructurados.getOperaciones().getIdOper()
								,fmatFtRelReestructurados.getProspectoOperaciones().getIdProsOper()
								,fmatFtRelReestructurados.getImporteFinanciado()
								,fmatFtRelReestructurados.getImporteComiApertura()
								,fmatFtRelReestructurados.getImporteIvaApertura()
								,fmatFtRelReestructurados.getImporteCovidInteres()
								,fmatFtRelReestructurados.getImporteCovidIva()
						);
					}
					
					restructurarImpresoManejador.guardarContingenciaDetalleReestructurado(fmatFtRelReestructurados,operacionesPuenteValidaNuevo.getIdOper());
										
					forma.setMensajeReestructuras("El contrato ha sido activado");
					forma.setIdProsOper("");
					tiempo.imprimir();
	
				}
				
				if("enviarCobranza".equals(forma.getOp())){
					
					SMTPTempPLD smtpCobranza = new SMTPTempPLD();
					
					String contratos = ""; 
					String direccion= "eazuara@finanmadrid.com.mx";
					
					String ccp[] = new String[4];
					ccp[0] = "vtenorio@finanmadrid.com.mx";
					ccp[1] = "juortiz@finanmadrid.com.mx";
					ccp[2] = "edjimenez@finanmadrid.com.mx";
					ccp[3] = "dhernandez@finanmadrid.com.mx";
					
					contratos += "La solicitud reestructurada: "+forma.getSolicitudNuevo()+" tiene faltantes:  \n";
					String leyeda = forma.getComentarioCobranza();
					smtpCobranza.sendReestructuraCobranza
					(contratos
							, direccion
							, ccp
							, null
							, null
							, false
							, null
							, null
							, leyeda
							, ""
							,null
							,new Long(0L));
					
					
				}
				if("enviarAnalisis".equals(forma.getOp())){
					
					String perfilValido = "";
					if (new Long(0L).equals(catPerfiles.getCvePerfil()) || new Long(102L).equals(catPerfiles.getCvePerfil()) ||
							new Long(103L).equals(catPerfiles.getCvePerfil())){
						perfilValido = "VALIDO";
					}
					if(!"VALIDO".equals(perfilValido)){
						forma.setMensajeReestructuras("Solo perfil de Analisis, gerente de analisis y administracion pueden enviar correos ");
						return;	
					}
					
					SMTPTempPLD smtpCobranza = new SMTPTempPLD();
					
					String contratos = ""; 
					String direccion= "saguirre@finanmadrid.com.mx";
					
					String ccp[] = new String[4];
					ccp[0] = "cobranza@cibanco.com";
					ccp[1] = "csantiago@cibanco.com";
					ccp[2] = "dhernandez@finanmadrid.com.mx";
					ccp[3] = "eazuara@finanmadrid.com.mx";
				
							contratos += "La solicitud reestructurada: "+forma.getSolicitudNuevo()+" tiene faltantes:  \n";
					String leyeda = forma.getComentarioAnalisis();
					smtpCobranza.sendEstatusAprobadoCalidad
					(contratos
							, direccion
							, ccp
							, null
							, null
							, false
							, null
							, null
							, leyeda
							, ""
							,null
							,new Long(0L));
					
				}
				
				if("liberarFolio".equals(forma.getOp())){
					
					
					String perfilValido = "";
					if (new Long(0L).equals(catPerfiles.getCvePerfil()) || new Long(102L).equals(catPerfiles.getCvePerfil()) ||
							new Long(103L).equals(catPerfiles.getCvePerfil())){
						perfilValido = "VALIDO";
					}
					if(!"VALIDO".equals(perfilValido)){
						forma.setMensajeReestructuras("Solo perfil de Analisis, gerente de analisis y administracion pueden enviar correos ");
						return;	
					}
			
					
						SMTPTempPLD smtpCalidad = new SMTPTempPLD();
						
						String contratos = ""; 
						String direccion= "saguirre@finanmadrid.com.mx";
						
						String ccp[] = new String[4];
						ccp[0] = "eledezma@cibanco.com";
						ccp[1] = "csantiago@cibanco.com";
						ccp[2] = "dhernandez@finanmadrid.com.mx";
						ccp[3] = "cobranza@cibanco.com";
		
						contratos += "La solicitud reestructurada: "+forma.getSolicitudNuevo()+" ha sido aprobada por Analisis  \n";
						String leyeda = " ";
						smtpCalidad.sendEstatusAprobadoCalidad
						(contratos
								, direccion
								, ccp
								, null
								, null
								, false
								, null
								, null
								, leyeda
								, ""
								,null
								,new Long(0L));
					
					
				}
				
				
		}
		
	}
	


	@SuppressWarnings("unchecked")
	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException, Exception {
		 ReestructuraCobranzaForm forma =  (ReestructuraCobranzaForm)baseForm;
		
		 Long idProsOperViejo = null;
		 FmatFtRelReestructurados fmatFtRelReestructurados = null;
		 if(!"".equals(forma.getIdProsOper())){
			    forma.setIdProsOper(request.getParameter("idProsOper"));
			    fmatFtRelReestructurados = (FmatFtRelReestructurados) 
				 siafaManejador.findUniqueByProperties(FmatFtRelReestructurados.class, "prospectoOperaciones.idProsOper = ? ",new Long(forma.getIdProsOper()));
				idProsOperViejo =  (fmatFtRelReestructurados==null?new Long(forma.getIdProsOper()):fmatFtRelReestructurados.getOperaciones().getProspectoOperaciones().getIdProsOper());  //new Long(forma.getIdProsOper());
		 }else if(forma.getSolicitudNuevo() != null){
				 fmatFtRelReestructurados = (FmatFtRelReestructurados) 
				 siafaManejador.findUniqueByProperties(FmatFtRelReestructurados.class, "prospectoOperaciones.idProsOper = ? ",new Long(forma.getSolicitudNuevo()));
				 if(fmatFtRelReestructurados==null){ 
						forma.setMensajeReestructuras("la solicitud NO es reestructurada");
					 return;
				 }else{
					 idProsOperViejo = fmatFtRelReestructurados.getOperaciones().getProspectoOperaciones().getIdProsOper();
				 }
				 
				Domicilios domiciliosViejoInactivo = null; 
				String domiInactivo = "";
				
				List<Prospecto> domicilioContratoViejoAnterior = (List<Prospecto>) siafaManejador.findByProperties
					(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 6 and id.catAccesorios.tipoAccesorio in (1) ",idProsOperViejo);
					if(!domicilioContratoViejoAnterior.isEmpty()){
						for (Prospecto element : domicilioContratoViejoAnterior) {
							if("N".equals(element.getStatusActivo())){
								domiciliosViejoInactivo = (Domicilios) siafaManejador.findUniqueByProperties(Domicilios.class, "idDomicilio = ? ", element.getId().getIdAccesorio());
							}
						}
						
					}
				if(domiciliosViejoInactivo!=null){
					domiInactivo =(domiciliosViejoInactivo.getCalle()==null?"":domiciliosViejoInactivo.getCalle())+" "+(domiciliosViejoInactivo.getNumeroExt()==null?"":domiciliosViejoInactivo.getNumeroExt())+" "+(domiciliosViejoInactivo.getNumeroInt()==null?"":domiciliosViejoInactivo.getNumeroInt())+" "+(domiciliosViejoInactivo.getColDescPuente()==null?"":domiciliosViejoInactivo.getColDescPuente())+" "+(domiciliosViejoInactivo.getCp()==null?"":domiciliosViejoInactivo.getCp())+" "+(domiciliosViejoInactivo.getCatCiudades() ==null?"":domiciliosViejoInactivo.getCatCiudades().getDescripcion())+" "+(domiciliosViejoInactivo.getCatEstados()==null?"":domiciliosViejoInactivo.getCatEstados().getDescripcion())+" "+(domiciliosViejoInactivo.getAniosResidencia()==null?"":"años residencia: "+domiciliosViejoInactivo.getAniosResidencia())+" "+(domiciliosViejoInactivo.getMesesResidencia()==null?"":"meses residencia: "+domiciliosViejoInactivo.getMesesResidencia());
				}	
	
				Empleos empleoViejoInactivo = null;
				String empleoInactivo = "";
				
				List<Prospecto> prospectoEmpleo = (List<Prospecto>) siafaManejador.findByProperties(Prospecto.class, "id.catRoles.idRol  in (1) and id.catAccesorios.tipoAccesorio = 3 and id.prospectoOperaciones.idProsOper = ? ",idProsOperViejo);
			    if(!prospectoEmpleo.isEmpty()) { 
			    	for (Prospecto element : prospectoEmpleo) {
						if("N".equals(element.getStatusActivo())){
							empleoViejoInactivo = (Empleos) siafaManejador.findUniqueByProperties(Empleos.class, "idEmpleo = ? ", element.getId().getIdAccesorio());
						}
					}
			    }
			    
				if(empleoViejoInactivo!=null){
					empleoInactivo =(empleoViejoInactivo.getNombre()==null?"":"Empresa: "+empleoViejoInactivo.getNombre())+" "+(empleoViejoInactivo.getPuesto()==null?"":"Puesto: "+empleoViejoInactivo.getPuesto())+" "+(empleoViejoInactivo.getAniosLaborados()==null?"":"Anios laborados: "+empleoViejoInactivo.getAniosLaborados())+" "+(empleoViejoInactivo.getMesesLaborados()==null?"":"Meses laborados: "+empleoViejoInactivo.getMesesLaborados())+" "+(empleoViejoInactivo.getCatTiposContrato()==null?"":"Tipo contrato: "+empleoViejoInactivo.getCatTiposContrato().getDescripcion());
				}	
	
				forma.setLaboralesAnterioresViejosInactivo((empleoViejoInactivo==null?"":"EMPLEO ANTERIOR ("+empleoInactivo)+")");
				forma.setLaboralesAnterioresViejosInactivoDirecion((domiciliosViejoInactivo==null?"":"DIRECCION ANTERIOR ("+domiInactivo)+") " );
		 }
		 
		 Operaciones operaciones = (Operaciones) siafaManejador.findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ? ", idProsOperViejo);

//		 FmatFtRelReestructurados reestructuradosActualizar = (FmatFtRelReestructurados)siafaManejador.findUniqueByProperties(FmatFtRelReestructurados.class, "operaciones.idOper = ? ",operaciones.getIdOper());
//		 if(reestructuradosActualizar!= null){ 
//			 forma.setFechaFinNuevoContrato(Parser.shDate(reestructuradosActualizar.getFechaVencimiento()));
//			 forma.setMensualidadCovid(reestructuradosActualizar.getMensualidadCovid());
//			 forma.setMensualidadNormal(reestructuradosActualizar.getMensualidadNormal());
//		 } 
		 if(operaciones!=null){
			 SqlCobranza cobranza = consultaDetalleOperacionManejador.obtenerDatosCobranza(operaciones.getIdOper());
			 forma.setPendienteCapital(Parser.redondear(cobranza.getInsoluto(), 2));
		 } 
		 SqlDatosCotizacion datosCotizacion = consultaDetalleOperacionManejador.obtenerDatosGeneralesCotizacion(idProsOperViejo);

		 FmatfTCatPropietario fmatfTCatPropietario = (FmatfTCatPropietario) siafaManejador.findUniqueByProperties(FmatfTCatPropietario.class, "idPropietario = ? ", operaciones.getFmatfTCatPropietario().getIdPropietario());
		
		 forma.setPropietario(fmatfTCatPropietario.getDescripcion());
		 forma.setAuto(datosCotizacion.getAuto());
		 forma.setSeguroVidaFinan(datosCotizacion.getSeguroVida());
		 forma.setSeguroAutoFinan(datosCotizacion.getSeguroAuto());
		 forma.setComisionApertura(datosCotizacion.getComisionAperturaConIVA());
		 forma.setLocalizador(datosCotizacion.getLocalizador());
		 forma.setGarantiaExtendida(datosCotizacion.getGarantiaExtendida());
		 forma.setAccesorios(datosCotizacion.getAccesorios());
		 forma.setOtrosGastos(datosCotizacion.getSeguroEspecial());
		 forma.setAsistenciaIntegral(datosCotizacion.getAsistenciaIntegral());
		 forma.setGarantiaEstetica(datosCotizacion.getGarantiaEstetica());
		 forma.setTotalFinanciado(
		 datosCotizacion.getAuto() + 
		 datosCotizacion.getSeguroVida() + 
		 datosCotizacion.getSeguroAuto() + 
		 datosCotizacion.getComisionAperturaConIVA()+
		 datosCotizacion.getLocalizador() + 
		 datosCotizacion.getGarantiaExtendida() + 
		 datosCotizacion.getAccesorios() +
		 datosCotizacion.getSeguroEspecial() + 
		 datosCotizacion.getAsistenciaIntegral() + 
		 datosCotizacion.getGarantiaEstetica()+
		 datosCotizacion.getCeroDeducible()+
		 datosCotizacion.getPlusKey() +
		 datosCotizacion.getLlantaRin()+
		 datosCotizacion.getAsistenciaFuneraria()+
		 datosCotizacion.getCarCover()
		 
		 );
	 
		Double pendienteComisionInteres =0.0; 
		Double pendienteComisionIva =0.0;
		Double totalComisionCobrada = (Double) siafaManejador.findUniqueByProperties(FmatfTSaldoComisionInteres.class, UniqueOperation.sum("comision"), "operaciones.idOper = ? ", operaciones.getIdOper());
		Double totalComisionCobradaIva = (Double) siafaManejador.findUniqueByProperties(FmatfTSaldoComisionInteres.class, UniqueOperation.sum("iva_comision"), "operaciones.idOper = ? ", operaciones.getIdOper());

		VwProsVehiculoCotizacion vwProsVehiculoCotizacion = 
			(VwProsVehiculoCotizacion) siafaManejador.findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", idProsOperViejo);
		Cotizaciones cotizaciones = 
			(Cotizaciones) siafaManejador.findUniqueByProperties(Cotizaciones.class, "idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
		Vehiculos vehiculos = 
			(Vehiculos) siafaManejador.findUniqueByProperties(Vehiculos.class, "idVehiculo = ? ", vwProsVehiculoCotizacion.getVehiculos().getIdVehiculo());
		VwClientesProspecto vwClientesProspecto = 
			(VwClientesProspecto) siafaManejador.findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ? ", idProsOperViejo);
		forma.setIdPersona(vwClientesProspecto.getIdPersona());
		
		pendienteComisionInteres = (cotizaciones.getComisionInteresTotal()==null?0.0:cotizaciones.getComisionInteresTotal())- (totalComisionCobrada==null?0.0:totalComisionCobrada);
		pendienteComisionIva = (cotizaciones.getComisionIvaTotal()==null?0.0:cotizaciones.getComisionIvaTotal()) - (totalComisionCobradaIva==null?0.0:totalComisionCobradaIva);
		
		forma.setPendienteComisionInteres((pendienteComisionInteres==null?0.0:pendienteComisionInteres)+(pendienteComisionIva==null?0.0:pendienteComisionIva));
		forma.setCobradoComisionInteres((totalComisionCobrada==null?0.0:totalComisionCobrada)+(totalComisionCobradaIva==null?0.0:totalComisionCobradaIva));
		forma.setOrigenComisionInteres((cotizaciones.getComisionInteresTotal()==null?0.0:cotizaciones.getComisionInteresTotal())+(cotizaciones.getComisionIvaTotal()==null?0.0:cotizaciones.getComisionIvaTotal()));
	
		
		//forma.setTotalDeuda((cobranza.getSaldoImpagado()==null?0.0:cobranza.getSaldoImpagado()) + (pendienteComisionInteres==null?0.0:pendienteComisionInteres)+(pendienteComisionIva==null?0.0:pendienteComisionIva));
		
		ProspectoOperaciones prospectoOpe = (ProspectoOperaciones) siafaManejador.findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ", idProsOperViejo);
		//RelUsuarioNivel relUsuarioNivel = (RelUsuarioNivel) siafaManejador.findUniqueByProperties(RelUsuarioNivel.class, "idDatosPerNivel = ? ", prospectoOpe.getDatosPerNiveles().getIdDatosPerNivel());
		//forma.setListaTarifas(consultasTarifasManejador.consultarTarifasCotizador(idProsOperViejo, new CatUsuarios(relUsuarioNivel.getCatUsuarios().getIdUsuario())));

		List<CatTarifas> consultaTarifaslist = (List<CatTarifas>) siafaManejador.findByProperties(CatTarifas.class, "SUBSTRB(nombre,0,12) like ? and fmatfTCatEstatusTarifa.idEstatus = ? ","REESTRUCTURA",SiafaConstantes.UNO_LONG);
		if(!consultaTarifaslist.isEmpty()){  
			for (CatTarifas element : consultaTarifaslist) {
				forma.getListaTarifas().add(new ClaveDescripcion(element.getCveTarifa(),element.getNombre()));
			}			
		}
		
		TipoPersona idTipoPersona = null;
		if(SiafaConstantes.UNO_LONG.equals(vwClientesProspecto.getTp())){
			idTipoPersona = TipoPersona.FISICA;
		}else{
			idTipoPersona = TipoPersona.MORAL;
		}
		
		CatStatusOperacion catStatusOperacion=(CatStatusOperacion) siafaManejador.findUniqueByProperties(CatStatusOperacion.class, "cveStatus = ? ", prospectoOpe.getCatStatusOperacion().getCveStatus());
		forma.setEstatus(catStatusOperacion.getDescripcion());
		
		forma.setDomicilios(domicilioManejador.consultarDomiciliosColonia(idProsOperViejo,Rol.TITULAR.getIdLong(), vwClientesProspecto.getIdPersona(), idTipoPersona));
		forma.setTelefonos(telefonosManejador.consultarTelefonos(idProsOperViejo, vwClientesProspecto.getIdPersona(), idTipoPersona, 1L));
		forma.setEmpleos(datosLaboralesManejador.getEmpleo(prospectoOpe, vwClientesProspecto.getIdPersona(), idTipoPersona, 1L));			

		forma.setCotizacion(cotizaciones);		
		forma.setVehiculo(vehiculos);
		
		forma.setTxtBanco(datosCotizacion.getBanco());
		forma.setTxtCuenta(cotizaciones.getNumCuenta());
		
		List<Prospecto> prospectoNuevoLista = (List<Prospecto>) siafaManejador.findByProperties
		(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio in (6) and statusActivo = 'S' ",idProsOperViejo);
		if(prospectoNuevoLista!=null){
			for (Prospecto element : prospectoNuevoLista) {
				if(!prospectoNuevoLista.isEmpty()){
					InfEconomicaFisica infEconomicaFisica = (InfEconomicaFisica) siafaManejador.findUniqueByProperties(InfEconomicaFisica.class, "idIef = ? ", element.getId().getIdAccesorio());
				    
					forma.setBrutosTxt(infEconomicaFisica.getIngresoBruto());
					forma.setNetoTxt(infEconomicaFisica.getIngresoFijo());
					forma.setVariableTxt(infEconomicaFisica.getIngresoBienRaiz());
					forma.setOtrosIngresosTxt(infEconomicaFisica.getOtroIngreso());
					forma.setIngresoBienRaizOtroConceptoTxt(infEconomicaFisica.getIngresoBienRaizConcepto());
					forma.setIngresoOtroConceptoTxt(infEconomicaFisica.getIngresoOtroConcepto());	
	}}}
		
		
		
		forma.getPlazoExtendidoLista().add(new ClaveDescripcion(0L,"0"));
		forma.getPlazoExtendidoLista().add(new ClaveDescripcion(12L,"12"));
		forma.getPlazoExtendidoLista().add(new ClaveDescripcion(18L,"18"));
		forma.getPlazoExtendidoLista().add(new ClaveDescripcion(24L,"24"));
		forma.getPlazoExtendidoLista().add(new ClaveDescripcion(30L,"30"));
		forma.getPlazoExtendidoLista().add(new ClaveDescripcion(36L,"36"));
//		forma.getPlazoExtendidoLista().add(new ClaveDescripcion(42L,"42"));
//		forma.getPlazoExtendidoLista().add(new ClaveDescripcion(48L,"48"));
//		forma.getPlazoExtendidoLista().add(new ClaveDescripcion(54L,"54"));
//		forma.getPlazoExtendidoLista().add(new ClaveDescripcion(60L,"60"));
		
		forma.setNombreCompleto(vwClientesProspecto.getNombreCompletoN());
		forma.setTipoPersona(vwClientesProspecto.getTp());
		
		
	
	}
	
	
	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException, Exception {
		
		ReestructuraCobranzaForm forma =  (ReestructuraCobranzaForm)baseForm;
		
		 Long idProsOperViejo = null;
		 
		 if(!"".equals(forma.getIdProsOper())){
			    forma.setIdProsOper(request.getParameter("idProsOper"));
			    FmatFtRelReestructurados fmatFtRelReestructurados = (FmatFtRelReestructurados) 
				 siafaManejador.findUniqueByProperties(FmatFtRelReestructurados.class, "prospectoOperaciones.idProsOper = ? ",new Long(forma.getIdProsOper()));
				idProsOperViejo =  (fmatFtRelReestructurados==null?new Long(forma.getIdProsOper()):fmatFtRelReestructurados.getOperaciones().getProspectoOperaciones().getIdProsOper());  //new Long(forma.getIdProsOper());
		 }else if(forma.getSolicitudNuevo() != null){
				 FmatFtRelReestructurados fmatFtRelReestructurados = (FmatFtRelReestructurados) 
				 siafaManejador.findUniqueByProperties(FmatFtRelReestructurados.class, "prospectoOperaciones.idProsOper = ? ",new Long(forma.getSolicitudNuevo()));
				 idProsOperViejo = fmatFtRelReestructurados.getOperaciones().getProspectoOperaciones().getIdProsOper();
				 forma.setIdProsOper((forma.getSolicitudNuevo()));
		 }
		
		Operaciones operaciones = (Operaciones)  siafaManejador.findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ? ",idProsOperViejo);
		
		FmatFtRelReestructurados fmatFtRelReestructurados = (FmatFtRelReestructurados) 
		siafaManejador.findUniqueByProperties(FmatFtRelReestructurados.class, "operaciones.idOper = ? ",operaciones.getIdOper());
		
		if(fmatFtRelReestructurados!=null){
			forma.setSolicitudNuevo((fmatFtRelReestructurados.getProspectoOperaciones()==null?"":fmatFtRelReestructurados.getProspectoOperaciones().getIdProsOper()+""));
			
			if(fmatFtRelReestructurados.getProspectoOperaciones()!= null){
				Operaciones operacionesNuevo = (Operaciones) siafaManejador.findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ? ", fmatFtRelReestructurados.getProspectoOperaciones().getIdProsOper());
				if(operacionesNuevo!= null){
					forma.setNumeroContratoNuevo(operacionesNuevo.getNumeroContrato());
				}
			}
			
			if(fmatFtRelReestructurados.getPlazoReestructura()!= null){
				if(!"generarSimulacion".equals(forma.getOp())){
					forma.setPlazoReestrucuturaTxt(fmatFtRelReestructurados.getPlazoReestructura());
				}
			}
			if(fmatFtRelReestructurados.getTasaReestructura()!= null){
				if(!"generarSimulacion".equals(forma.getOp())){
					forma.setTarifaReestructuraTxt(fmatFtRelReestructurados.getTasaReestructura());
				}
			}
		
			if(fmatFtRelReestructurados.getMensualidadCovid()!= null){
				if(!"generarSimulacion".equals(forma.getOp())){
					forma.setMensualidadCovid(fmatFtRelReestructurados.getMensualidadCovid());
				}
			}
			
			if(fmatFtRelReestructurados.getMensualidadNormal()!= null){
				if(!"generarSimulacion".equals(forma.getOp())){
					forma.setMensualidadNormal(fmatFtRelReestructurados.getMensualidadNormal());
				}
			}
			
			if(fmatFtRelReestructurados.getFechaVencimiento()!= null){
				if(!"generarSimulacion".equals(forma.getOp())){
					forma.setFechaFinNuevoContrato(Parser.shDate(fmatFtRelReestructurados.getFechaVencimiento()));
				}
			}
			
			if(fmatFtRelReestructurados.getCveTarifa() != null){  
				if(!"generarSimulacion".equals(forma.getOp())){
					forma.setTarifas((fmatFtRelReestructurados.getCveTarifa()==null?"":fmatFtRelReestructurados.getCveTarifa().toString()));
					forma.setCboPlazoExtendido((fmatFtRelReestructurados.getPlazoIncrementado()==null?0L:fmatFtRelReestructurados.getPlazoIncrementado()));
				}
			}
			
		}
		
	}
	
	/**
	 * 
	 * @param reciboTabla
	 * @param idOperViejo
	 * @param fmatFtRelReestructurados
	 * @return
	 */
	@SuppressWarnings("unchecked")
	private FmatFtRelReestructurados seteoImportesNuevos(Long reciboTabla,Long idOperViejo, FmatFtRelReestructurados fmatFtRelReestructurados)   {  
		try {
			
			List<FmatfTAmortizacionesDetalle> tablaPrincipal = (List<FmatfTAmortizacionesDetalle>) siafaManejador.findByProperties(FmatfTAmortizacionesDetalle.class
					, "id.numeroRecibo = ? and id.idOper = ? and id.idAccesorio = 1 ",reciboTabla,idOperViejo);
			List<FmatfTAmortizacionesDetalle> tablaSeguroVida = (List<FmatfTAmortizacionesDetalle>) siafaManejador.findByProperties(FmatfTAmortizacionesDetalle.class
					, "id.numeroRecibo = ? and id.idOper = ? and id.idAccesorio = 2 ",reciboTabla,idOperViejo);
			List<FmatfTAmortizacionesDetalle> tablaSeguroAuto = (List<FmatfTAmortizacionesDetalle>) siafaManejador.findByProperties(FmatfTAmortizacionesDetalle.class
					, "id.numeroRecibo = ? and id.idOper = ? and id.idAccesorio = 3 ",reciboTabla,idOperViejo);
			List<FmatfTAmortizacionesDetalle> tablaComiApertura = (List<FmatfTAmortizacionesDetalle>) siafaManejador.findByProperties(FmatfTAmortizacionesDetalle.class
					, "id.numeroRecibo = ? and id.idOper = ? and id.idAccesorio = 4 ",reciboTabla,idOperViejo);
			List<FmatfTAmortizacionesDetalle> tablaIvaApertura = (List<FmatfTAmortizacionesDetalle>) siafaManejador.findByProperties(FmatfTAmortizacionesDetalle.class
					, "id.numeroRecibo = ? and id.idOper = ? and id.idAccesorio = 5 ",reciboTabla,idOperViejo);

			if(!tablaPrincipal.isEmpty()){
				for (FmatfTAmortizacionesDetalle element : tablaPrincipal) {
					fmatFtRelReestructurados.setImportePrincipal(element.getInsoluto());
				}
			}
			if(!tablaSeguroVida.isEmpty()){
				for (FmatfTAmortizacionesDetalle element : tablaSeguroVida) {
					fmatFtRelReestructurados.setImporteSeguroVida(element.getInsoluto());
				}
			}
			if(!tablaSeguroAuto.isEmpty()){
				for (FmatfTAmortizacionesDetalle element : tablaSeguroAuto) {
					fmatFtRelReestructurados.setImporteSeguroAuto(element.getInsoluto());
				}
			}
			if(!tablaComiApertura.isEmpty()){
				for (FmatfTAmortizacionesDetalle element : tablaComiApertura) {
					fmatFtRelReestructurados.setImporteComiApertura(element.getInsoluto());
				}
			}
			if(!tablaIvaApertura.isEmpty()){
				for (FmatfTAmortizacionesDetalle element : tablaIvaApertura) {
					fmatFtRelReestructurados.setImporteIvaApertura(element.getInsoluto());
				}
			}
			return fmatFtRelReestructurados;
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return fmatFtRelReestructurados;
	}    
	
	/**
	 * 
	 * @param cotizacionViejo
	 * @param idCotizacionViejo
	 * @return
	 */
	@SuppressWarnings("unchecked")
	private Long configurarCotizacionNueva(Cotizaciones cotizacionViejo,Long idCotizacionViejo, Long reciboTabla)   {  
		Long idCotizacionNueva = null;
		try {
			Cotizaciones cotizacionBaseNueva = new Cotizaciones();
			idCotizacionNueva = restructurarImpresoManejador.consultarCotizacionNueva(null);
			cotizacionBaseNueva = cotizacionViejo;
			cotizacionBaseNueva.setIdCotizacion(idCotizacionNueva);
			cotizacionBaseNueva.setVariantesConfianzas(null);
			cotizacionBaseNueva.setVariantesExtras(null);
			cotizacionBaseNueva.setResidenciaMovtosCotizacions(null);
			siafaManejador.guardar(cotizacionBaseNueva);

			
			List<ResidenciaMovtosCotizacion> residenciaMovtosCotizacionLista = (List<ResidenciaMovtosCotizacion>) siafaManejador.findByProperties (ResidenciaMovtosCotizacion.class, "id.cotizaciones.idCotizacion = ? ", idCotizacionViejo);
			List<ResidenciaMovtosCotizacion> residenciaMovtosCotizacion = new ArrayList<ResidenciaMovtosCotizacion>();
			residenciaMovtosCotizacion = residenciaMovtosCotizacionLista;
			for (ResidenciaMovtosCotizacion element : residenciaMovtosCotizacion) {
				element.getId().getCotizaciones().setIdCotizacion(idCotizacionNueva);
				siafaManejador.guardar(element);
			}
			
			List<VariantesExtra> variantesExtraLista = (List<VariantesExtra>) siafaManejador.findByProperties (VariantesExtra.class, "id.cotizaciones.idCotizacion = ?  and id.numeroPago  >= ?  ", idCotizacionViejo,reciboTabla);
			List<VariantesExtra> variantesExtra = new ArrayList<VariantesExtra>();
			variantesExtra = variantesExtraLista;
			for (VariantesExtra element : variantesExtra) {
				element.getId().getCotizaciones().setIdCotizacion(idCotizacionNueva);
				siafaManejador.guardar(element);
			}
			
			List<RelPagoProveedor> relPagoProveedorLista = (List<RelPagoProveedor>) siafaManejador.findByProperties (RelPagoProveedor.class, "id.residenciaMovtosCotizacion.id.cotizaciones.idCotizacion = ? ", idCotizacionViejo);
			List<RelPagoProveedor> relPagoProveedorExtra = new ArrayList<RelPagoProveedor>();
			relPagoProveedorExtra = relPagoProveedorLista;
			for (RelPagoProveedor element : relPagoProveedorExtra) {
				element.getId().getResidenciaMovtosCotizacion().getId().getCotizaciones().setIdCotizacion(idCotizacionNueva);
				siafaManejador.guardar(element);
			}
			
			return idCotizacionNueva;
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return idCotizacionNueva;
		
	}    
	
	/**
	 * 
	 * @param idProsOper
	 */
	@SuppressWarnings({ "unchecked" })
	private void configurarAccesorioProsOper(Long idProsOper)   {  
		try {
		    List<Prospecto> prospectoLaboralDesactivar = (List<Prospecto>) siafaManejador.findByProperties(Prospecto.class, "id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio = 6 and statusActivo = 'S' and id.prospectoOperaciones.idProsOper = ? ",idProsOper);
		 	Long idInfEconomicaFisica =null;
			InfEconomicaFisica infEconomicaFisicaUnico = new InfEconomicaFisica();
		    Prospecto prospectoLaboral = (Prospecto) siafaManejador.findUniqueByProperties(Prospecto.class, "id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio = 6 and statusActivo = 'S' and id.prospectoOperaciones.idProsOper = ? ",idProsOper);
		    if(prospectoLaboral != null) { 
		    	
			    InfEconomicaFisica infEconomicaFisica = (InfEconomicaFisica) siafaManejador.findUniqueByProperties(InfEconomicaFisica.class, "idIef = ? ", prospectoLaboral.getId().getIdAccesorio());
			    infEconomicaFisicaUnico = infEconomicaFisica;
			    idInfEconomicaFisica = infEconomicaFisicaUnico.getIdIef();
			    idInfEconomicaFisica = siafaManejador.getMaxID(InfEconomicaFisica.class, "idIef");
			    infEconomicaFisicaUnico.setIdIef(idInfEconomicaFisica);
			    siafaManejador.guardar(infEconomicaFisica);
		
			    prospectoLaboral.getId().setIdAccesorio(idInfEconomicaFisica);
			    siafaManejador.guardar(prospectoLaboral);
		    } 
		    
		    if(!prospectoLaboralDesactivar.isEmpty()) { 
		    		for (Prospecto element : prospectoLaboralDesactivar) {
		    		    if(!idInfEconomicaFisica.equals(element.getId().getIdAccesorio())) {
		    		    	siafaManejador.eliminar(element);
		    		    }	
					}	
		    } 
		    
		    
		    Long idAccesorioParaPersona = 0L;


		    List<Prospecto> prospectoEmpleoDesactivar = (List<Prospecto>) siafaManejador.findByProperties(Prospecto.class, "id.catRoles.idRol in (1) and id.catAccesorios.tipoAccesorio = 3 and statusActivo = 'S' and id.prospectoOperaciones.idProsOper = ? ",idProsOper);
		    Long idEmpleo =null;
			List<Prospecto> prospectoEmpleo = (List<Prospecto>) siafaManejador.findByProperties(Prospecto.class, "id.catRoles.idRol  in (1) and id.catAccesorios.tipoAccesorio = 3 and statusActivo = 'S' and id.prospectoOperaciones.idProsOper = ? ",idProsOper);
		    if(!prospectoEmpleo.isEmpty()) { 
		    	for (Prospecto element : prospectoEmpleo) {
		    		Empleos empleosInterno = (Empleos) siafaManejador.findUniqueByProperties(Empleos.class, "idEmpleo = ?  ", element.getId().getIdAccesorio());					Empleos Empleos = new Empleos();
					Empleos = empleosInterno;
					idEmpleo = siafaManejador.getMaxID(Empleos.class, "idEmpleo");
					Empleos.setIdEmpleo(idEmpleo);
					siafaManejador.guardar(Empleos);
					
					idAccesorioParaPersona = idEmpleo;
					element.getId().setIdAccesorio(idEmpleo);
					siafaManejador.guardar(element);
		    	}
		    } 
		    
			
		    if(!prospectoEmpleoDesactivar.isEmpty()) { 
	    		for (Prospecto element : prospectoEmpleoDesactivar) {
	    		    if(element != null) {
	    		    	siafaManejador.eliminar(element);
	    		    }	
				}	
		    }
		    
		    
		    Long cont = SiafaConstantes.CERO_LONG;
		    List<Prospecto> prospectoDomicilioDesactivar = (List<Prospecto>) siafaManejador.findByProperties(Prospecto.class, "id.catRoles.idRol in (1,6) and id.catAccesorios.tipoAccesorio = 1 and statusActivo = 'S' and id.prospectoOperaciones.idProsOper = ? ",idProsOper);
		    Long idDomicilio =null;
			List<Prospecto> prospectoDomicilio = (List<Prospecto>) siafaManejador.findByProperties(Prospecto.class, "id.catRoles.idRol in(1,6) and id.catAccesorios.tipoAccesorio = 1 and statusActivo = 'S' and id.prospectoOperaciones.idProsOper = ? order by id.idAccesorio asc ",idProsOper);
		    if(!prospectoDomicilio.isEmpty()) { 
		    	for (Prospecto element : prospectoDomicilio) {
				    Domicilios domiciliosInterno = (Domicilios) siafaManejador.findUniqueByProperties(Domicilios.class, "idDomicilio = ? ", element.getId().getIdAccesorio());
		    		Domicilios Domicilios = new Domicilios();
		    		Domicilios = domiciliosInterno;
		    		idDomicilio = siafaManejador.getMaxID(Domicilios.class, "idDomicilio");
				    Domicilios.setIdDomicilio(idDomicilio);
		    	    siafaManejador.guardar(Domicilios);
		    	    
				    element.getId().setIdAccesorio(idDomicilio);
				    if(new Long(6L).equals(element.getId().getCatRoles().getIdRol())){
				    	if(SiafaConstantes.CERO_LONG.equals(cont)){
					    	element.getId().setIdPersona(idAccesorioParaPersona);
					    	cont++;
				    	} 
				    } 
				    siafaManejador.guardar(element);
		    	}
		    } 

		    if(!prospectoDomicilioDesactivar.isEmpty()) { 
	    		for (Prospecto element : prospectoDomicilioDesactivar) {
	    		    if(element != null) {
	    		    	siafaManejador.eliminar(element);
	    		    }	
				}	
		    }
		    
		    
		    cont = SiafaConstantes.CERO_LONG;
		    
		    List<Prospecto> prospectoTelefonoDesactivar = (List<Prospecto>) siafaManejador.findByProperties(Prospecto.class, "id.catRoles.idRol in (1,6) and id.catAccesorios.tipoAccesorio = 2 and statusActivo = 'S' and id.prospectoOperaciones.idProsOper = ? ",idProsOper);
		    Long idTelefono =null;
			List<Prospecto> prospectoTelefono = (List<Prospecto>) siafaManejador.findByProperties(Prospecto.class, "id.catRoles.idRol  in (1,6) and id.catAccesorios.tipoAccesorio = 2 and statusActivo = 'S' and id.prospectoOperaciones.idProsOper = ? ",idProsOper);
		    if(!prospectoTelefono.isEmpty()) { 
		    	for (Prospecto element : prospectoTelefono) {
					Telefonos telefonosInterno = (Telefonos) siafaManejador.findUniqueByProperties(Telefonos.class, "idTelefono = ? ", element.getId().getIdAccesorio());
					Telefonos Telefonos = new Telefonos();
					Telefonos = telefonosInterno;
					idTelefono = siafaManejador.getMaxID(Telefonos.class, "idTelefono");
					Telefonos.setIdTelefono(idTelefono);
					siafaManejador.guardar(Telefonos);
					
					element.getId().setIdAccesorio(idTelefono);
				    if(new Long(6L).equals(element.getId().getCatRoles().getIdRol())){
				    	if(SiafaConstantes.CERO_LONG.equals(cont)){
					    	element.getId().setIdPersona(idAccesorioParaPersona);
					    	cont++;
				    	} 
				    } 
					siafaManejador.guardar(element);
		    	}
		    } 
		    
		    if(!prospectoTelefonoDesactivar.isEmpty()) { 
	    		for (Prospecto element : prospectoTelefonoDesactivar) {
	    		    if(element != null) {
	    		    	siafaManejador.eliminar(element);
	    		    }	
				}	
		    }
		    
		    
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}   
	
	/**
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
	public boolean determinarActivacionValidaXPeriodo()throws FinanMadridException{
		try {
			String fechaServidorFormateada = Parser.mkAnioMes(new Date()).substring(4,6);
			CatPeriodosContables catPeriodosContables= (CatPeriodosContables) siafaManejador.findUniqueByProperties(CatPeriodosContables.class, "abierto = ? ", SiafaConstantes.ACTIVO);
			String fechaContableFormateada = catPeriodosContables.getPeriodo().substring(4,6);
			
			if(fechaContableFormateada.equals(fechaServidorFormateada)){
				return true;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}
	
	
	/**
	 * 
	 * @param forma
	 * @param idProsOper
	 * @throws FinanMadridException
	 */
	private void setearIdCotizacion(ActivacionForm forma, Long idProsOper)throws FinanMadridException{
		try {
			VwProsVehiculoCotizacion vwProsVehiculoCotizacion = (VwProsVehiculoCotizacion) siafaManejador.findUniqueByProperties(VwProsVehiculoCotizacion.class, "prospectoOperaciones.idProsOper = ? ", idProsOper);
			forma.setIdCotizacion(vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	/**
	 * 
	 * @param forma
	 * @param idProsOper
	 * @throws FinanMadridException
	 */
	private void setearTipoBroker(ActivacionForm forma, Long idProsOper)throws FinanMadridException{
		try {
			ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) siafaManejador.findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ", idProsOper);
			forma.setIdTipoBroker(prospectoOperaciones.getFmatfTCatTipoBroker().getIdTipoBroker());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	/**
	 * 
	 * @param idProsOper
	 * @param poliza
	 */
	private void guardarPolizasAutoVida(Long idProsOper){
		try {
			Operaciones operaciones = (Operaciones) siafaManejador.findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ? ",idProsOper );
			operaciones.setPoliza("POLIZA_REESTRUCTURA");
			siafaManejador.guardar(operaciones);
			
			VwProsVehiculoCotizacion vwProsVehiculoCotizacion = (VwProsVehiculoCotizacion) siafaManejador.findUniqueByProperties(VwProsVehiculoCotizacion.class, "prospectoOperaciones.idProsOper = ? ", idProsOper);
			if(vwProsVehiculoCotizacion!=null){
				if(vwProsVehiculoCotizacion.getCotizaciones()!=null){
					FmatfTRefPolizas fmatfTRefPolizas= (FmatfTRefPolizas) siafaManejador.findUniqueByProperties(FmatfTRefPolizas.class, "id.cotizaciones.idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
					fmatfTRefPolizas.setRefPoliza(idProsOper.toString());
					siafaManejador.guardar(fmatfTRefPolizas);
				}
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	@SuppressWarnings("unchecked")
	public void guardarRegistroContableReestructuras(Long idOperNuevo, Long idOperViejo, Long idProsOperNuevo, Double principal
			, Double comisionApertura, Double ivaComisionApertura, Double covidInteres, Double covidIva ) throws FinanMadridException {
		log.debug("Guardando registro contable de Alta de Credito...");
		try {
			CatParametros catParametros2 = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.ALTA_CONTABILIDAD_REESTRUCTURAS);
			if("ACTIVO".equals(catParametros2.getValor())){
				
				Contabilidad contabilidad = contabilidadManejador.guardarContabilidad();
				
				Double montoPeriodificacionComi = 0.0;
				List<AsientosContables> consultalist = (List<AsientosContables>) siafaManejador.findByProperties
				(AsientosContables.class, "catTransacciones.idTransaccion in (122,115,215,422) and catCuentasContables.idCuenta = 24020500 and  operaciones.idOper = ? ",idOperViejo);
				if(!consultalist.isEmpty()){
					for (AsientosContables element : consultalist) {
						if("C".equals(element.getNaturaleza())){ 
							montoPeriodificacionComi = montoPeriodificacionComi + (element.getImporte() * -1);
						}else if("D".equals(element.getNaturaleza())){ 
							montoPeriodificacionComi = montoPeriodificacionComi + (element.getImporte());
						}
					}
				}
				/////////////////////////////////////////////////////////////////////////////////////////////
				///////////////////////////////VIEJO
				/////////////////////////////////////////////////////////////////////////////////////////////

				AsientosContables asientosAreverso = new AsientosContables(); 
				asientosAreverso.setCatCuentasContables(new CatCuentasContables(13120200L));
				asientosAreverso.setCatTransacciones(new CatTransacciones(100L));
				asientosAreverso.setContabilidad(contabilidad);
				asientosAreverso.setImporte((principal-((comisionApertura==null?0.0:comisionApertura)+(ivaComisionApertura==null?0.0:ivaComisionApertura))));
				asientosAreverso.setNaturaleza("C");
				asientosAreverso.setNumeroRecibo(null);
				asientosAreverso.setOperaciones(new Operaciones(idOperViejo));
				asientosAreverso.setReferencia(null);
				asientosAreverso.setReverso(SiafaConstantes.DOS_LONG);
				siafaManejador.guardar(asientosAreverso);

				AsientosContables asientosDreverso = new AsientosContables(); 
				asientosDreverso.setCatCuentasContables(new CatCuentasContables(13720600L));
				asientosDreverso.setCatTransacciones(new CatTransacciones(163L));
				asientosDreverso.setContabilidad(contabilidad);
				asientosDreverso.setImporte((covidInteres==null?0.0:covidInteres));
				asientosDreverso.setNaturaleza("C");
				asientosDreverso.setNumeroRecibo(null);
				asientosDreverso.setOperaciones(new Operaciones(idOperViejo));
				asientosDreverso.setReferencia(null);
				asientosDreverso.setReverso(SiafaConstantes.DOS_LONG);
				siafaManejador.guardar(asientosDreverso);
				
				AsientosContables asientosEreverso = new AsientosContables(); 
				asientosEreverso.setCatCuentasContables(new CatCuentasContables(14080205L));
				asientosEreverso.setCatTransacciones(new CatTransacciones(163L));
				asientosEreverso.setContabilidad(contabilidad);
				asientosEreverso.setImporte((covidIva==null?0.0:covidIva));
				asientosEreverso.setNaturaleza("C");
				asientosEreverso.setNumeroRecibo(null);
				asientosEreverso.setOperaciones(new Operaciones(idOperViejo));
				asientosEreverso.setReferencia(null);
				asientosEreverso.setReverso(SiafaConstantes.DOS_LONG);
				siafaManejador.guardar(asientosEreverso);
				
				AsientosContables asientosGreverso = new AsientosContables(); 
				asientosGreverso.setCatCuentasContables(new CatCuentasContables(24020500L));
				asientosGreverso.setCatTransacciones(new CatTransacciones(422L));
				asientosGreverso.setContabilidad(contabilidad);
				asientosGreverso.setImporte((montoPeriodificacionComi==null?0.0:montoPeriodificacionComi));
				asientosGreverso.setNaturaleza("C");
				asientosGreverso.setNumeroRecibo(null);
				asientosGreverso.setOperaciones(new Operaciones(idOperViejo));
				asientosGreverso.setReferencia(null);
				asientosGreverso.setReverso(SiafaConstantes.DOS_LONG);
				siafaManejador.guardar(asientosGreverso);
				
				AsientosContables asientosHreverso = new AsientosContables(); 
				asientosHreverso.setCatCuentasContables(new CatCuentasContables(24030701L));
				asientosHreverso.setCatTransacciones(new CatTransacciones(114L));
				asientosHreverso.setContabilidad(contabilidad);
				asientosHreverso.setImporte((ivaComisionApertura==null?0.0:ivaComisionApertura));
				asientosHreverso.setNaturaleza("D");
				asientosHreverso.setNumeroRecibo(null);
				asientosHreverso.setOperaciones(new Operaciones(idOperViejo));
				asientosHreverso.setReferencia(null);
				asientosHreverso.setReverso(SiafaConstantes.DOS_LONG);
				siafaManejador.guardar(asientosHreverso);

				AsientosContables asientosIreverso = new AsientosContables(); 
				asientosIreverso.setCatCuentasContables(new CatCuentasContables(53050001L));
				asientosIreverso.setCatTransacciones(new CatTransacciones(114L));
				asientosIreverso.setContabilidad(contabilidad);
				asientosIreverso.setImporte((comisionApertura==null?0.0:comisionApertura));
				asientosIreverso.setNaturaleza("D");
				asientosIreverso.setNumeroRecibo(null);
				asientosIreverso.setOperaciones(new Operaciones(idOperViejo));
				asientosIreverso.setReferencia(null);
				asientosIreverso.setReverso(SiafaConstantes.DOS_LONG);
				siafaManejador.guardar(asientosIreverso);
				
				AsientosContables asientosJreverso = new AsientosContables(); 
				asientosJreverso.setCatCuentasContables(new CatCuentasContables(14080200L));
				asientosJreverso.setCatTransacciones(new CatTransacciones(114L));
				asientosJreverso.setContabilidad(contabilidad);
				asientosJreverso.setImporte((comisionApertura==null?0.0:comisionApertura));
				asientosJreverso.setNaturaleza("C");
				asientosJreverso.setNumeroRecibo(null);
				asientosJreverso.setOperaciones(new Operaciones(idOperViejo));
				asientosJreverso.setReferencia(null);
				asientosJreverso.setReverso(SiafaConstantes.DOS_LONG);
				siafaManejador.guardar(asientosJreverso);
				
				AsientosContables asientosKreverso = new AsientosContables(); 
				asientosKreverso.setCatCuentasContables(new CatCuentasContables(14080201L));
				asientosKreverso.setCatTransacciones(new CatTransacciones(114L));
				asientosKreverso.setContabilidad(contabilidad);
				asientosKreverso.setImporte((ivaComisionApertura==null?0.0:ivaComisionApertura));
				asientosKreverso.setNaturaleza("C");
				asientosKreverso.setNumeroRecibo(null);
				asientosKreverso.setOperaciones(new Operaciones(idOperViejo));
				asientosKreverso.setReferencia(null);
				asientosKreverso.setReverso(SiafaConstantes.DOS_LONG);
				siafaManejador.guardar(asientosKreverso);

				/////////////////////////////////////////////////////////////////////////////////////////////
				///////////////////////////////NUEVO
				/////////////////////////////////////////////////////////////////////////////////////////////
				
				AsientosContables asientosA = new AsientosContables(); 
				asientosA.setCatCuentasContables(new CatCuentasContables(13120200L));
				asientosA.setCatTransacciones(new CatTransacciones(100L));
				asientosA.setContabilidad(contabilidad);
				asientosA.setImporte((principal-((comisionApertura==null?0.0:comisionApertura)+(ivaComisionApertura==null?0.0:ivaComisionApertura))));
				asientosA.setNaturaleza("D");
				asientosA.setNumeroRecibo(null);
				asientosA.setOperaciones(new Operaciones(idOperNuevo));
				asientosA.setReferencia(null);
				asientosA.setReverso(SiafaConstantes.UNO_LONG);
				siafaManejador.guardar(asientosA);
				
				
				AsientosContables asientosD = new AsientosContables(); 
				asientosD.setCatCuentasContables(new CatCuentasContables(13720600L));
				asientosD.setCatTransacciones(new CatTransacciones(163L));
				asientosD.setContabilidad(contabilidad);
				asientosD.setImporte((covidInteres==null?0.0:covidInteres));
				asientosD.setNaturaleza("D");
				asientosD.setNumeroRecibo(null);
				asientosD.setOperaciones(new Operaciones(idOperNuevo));
				asientosD.setReferencia(null);
				asientosD.setReverso(SiafaConstantes.UNO_LONG);
				siafaManejador.guardar(asientosD);
				
				AsientosContables asientosE = new AsientosContables(); 
				asientosE.setCatCuentasContables(new CatCuentasContables(14080205L));
				asientosE.setCatTransacciones(new CatTransacciones(163L));
				asientosE.setContabilidad(contabilidad);
				asientosE.setImporte((covidIva==null?0.0:covidIva));
				asientosE.setNaturaleza("D");
				asientosE.setNumeroRecibo(null);
				asientosE.setOperaciones(new Operaciones(idOperNuevo));
				asientosE.setReferencia(null);
				asientosE.setReverso(SiafaConstantes.UNO_LONG);
				siafaManejador.guardar(asientosE);
				
				AsientosContables asientosG = new AsientosContables(); 
				asientosG.setCatCuentasContables(new CatCuentasContables(24020500L));
				asientosG.setCatTransacciones(new CatTransacciones(100L));
				asientosG.setContabilidad(contabilidad);
				asientosG.setImporte((montoPeriodificacionComi==null?0.0:montoPeriodificacionComi));
				asientosG.setNaturaleza("D");
				asientosG.setNumeroRecibo(null);
				asientosG.setOperaciones(new Operaciones(idOperNuevo));
				asientosG.setReferencia(null);
				asientosG.setReverso(SiafaConstantes.UNO_LONG);
				siafaManejador.guardar(asientosG);
				
				AsientosContables asientosH = new AsientosContables(); 
				asientosH.setCatCuentasContables(new CatCuentasContables(24020300L));
				asientosH.setCatTransacciones(new CatTransacciones(100L));
				asientosH.setContabilidad(contabilidad);
				asientosH.setImporte((montoPeriodificacionComi==null?0.0:montoPeriodificacionComi));
				asientosH.setNaturaleza("C");
				asientosH.setNumeroRecibo(null);
				asientosH.setOperaciones(new Operaciones(idOperNuevo));
				asientosH.setReferencia(null);
				asientosH.setReverso(SiafaConstantes.UNO_LONG);
				siafaManejador.guardar(asientosH);
				
				AsientosContables asientosI = new AsientosContables(); 
				asientosI.setCatCuentasContables(new CatCuentasContables(24020300L));
				asientosI.setCatTransacciones(new CatTransacciones(403L));
				asientosI.setContabilidad(contabilidad);
				asientosI.setImporte((montoPeriodificacionComi==null?0.0:montoPeriodificacionComi));
				asientosI.setNaturaleza("D");
				asientosI.setNumeroRecibo(null);
				asientosI.setOperaciones(new Operaciones(idOperNuevo));
				asientosI.setReferencia(null);
				asientosI.setReverso(SiafaConstantes.UNO_LONG);
				siafaManejador.guardar(asientosI);
				
				AsientosContables asientosJ = new AsientosContables(); 
				asientosJ.setCatCuentasContables(new CatCuentasContables(14080200L));
				asientosJ.setCatTransacciones(new CatTransacciones(100L));
				asientosJ.setContabilidad(contabilidad);
				asientosJ.setImporte((comisionApertura==null?0.0:comisionApertura));
				asientosJ.setNaturaleza("D");
				asientosJ.setNumeroRecibo(null);
				asientosJ.setOperaciones(new Operaciones(idOperNuevo));
				asientosJ.setReferencia(null);
				asientosJ.setReverso(SiafaConstantes.UNO_LONG);
				siafaManejador.guardar(asientosJ);
				
				AsientosContables asientosK = new AsientosContables(); 
				asientosK.setCatCuentasContables(new CatCuentasContables(14080201L));
				asientosK.setCatTransacciones(new CatTransacciones(100L));
				asientosK.setContabilidad(contabilidad);
				asientosK.setImporte((ivaComisionApertura==null?0.0:ivaComisionApertura));
				asientosK.setNaturaleza("D");
				asientosK.setNumeroRecibo(null);
				asientosK.setOperaciones(new Operaciones(idOperNuevo));
				asientosK.setReferencia(null);
				asientosK.setReverso(SiafaConstantes.UNO_LONG);
				siafaManejador.guardar(asientosK);
				
				AsientosContables asientosL = new AsientosContables(); 
				asientosL.setCatCuentasContables(new CatCuentasContables(24030701L));
				asientosL.setCatTransacciones(new CatTransacciones(100L));
				asientosL.setContabilidad(contabilidad);
				asientosL.setImporte((ivaComisionApertura==null?0.0:ivaComisionApertura));
				asientosL.setNaturaleza("C");
				asientosL.setNumeroRecibo(null);
				asientosL.setOperaciones(new Operaciones(idOperNuevo));
				asientosL.setReferencia(null);
				asientosL.setReverso(SiafaConstantes.UNO_LONG);
				siafaManejador.guardar(asientosL);
				
				AsientosContables asientosM = new AsientosContables(); 
				asientosM.setCatCuentasContables(new CatCuentasContables(53050001L));
				asientosM.setCatTransacciones(new CatTransacciones(100L));
				asientosM.setContabilidad(contabilidad);
				asientosM.setImporte((comisionApertura==null?0.0:comisionApertura));
				asientosM.setNaturaleza("C");
				asientosM.setNumeroRecibo(null);
				asientosM.setOperaciones(new Operaciones(idOperNuevo));
				asientosM.setReferencia(null);
				asientosM.setReverso(SiafaConstantes.UNO_LONG);
				siafaManejador.guardar(asientosM);
				
			}
			
			
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general", "Al guardar registro conable");
		}
	}
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	public void setConsultaDetalleOperacionManejador(ConsultaDetalleOperacionService consultaDetalleOperacionManejador) {
		this.consultaDetalleOperacionManejador = consultaDetalleOperacionManejador;
	}
	
	public void setConsultasTarifasManejador(ConsultasTarifasService consultasTarifasManejador) {
		this.consultasTarifasManejador = consultasTarifasManejador;
	}
	
	public void setDomicilioManejador(DomiciliosService domicilioManejador) {
		this.domicilioManejador = domicilioManejador;
	}
	public void setTelefonosManejador(TelefonosService telefonosManejador) {
		this.telefonosManejador = telefonosManejador;
	}
	
	public void setDatosLaboralesManejador(DatosLaboralesService datosLaboralesManejador) {
		this.datosLaboralesManejador = datosLaboralesManejador;
	}
	
	public void setRestructurarImpresoManejador(
			RestructurarImpresoService restructurarImpresoManejador) {
		this.restructurarImpresoManejador = restructurarImpresoManejador;
	}
	public void setImpresionManejador(ImpresionService impresionManejador) {
		this.impresionManejador = impresionManejador;
	}
	public void setTarifaManejador(TarifaService tarifaManejador) {
		this.tarifaManejador = tarifaManejador;
	}
	public void setActivacionManejador(ActivacionService activacionManejador) {
		this.activacionManejador = activacionManejador;
	}
	public void setContabilidadManejador(ContabilidadService contabilidadManejador) {
		this.contabilidadManejador = contabilidadManejador;
	}
	public void setSegurosManejador(SegurosService segurosManejador) {
		this.segurosManejador = segurosManejador;
	}
	
}
