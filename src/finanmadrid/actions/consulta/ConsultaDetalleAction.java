package finanmadrid.actions.consulta;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.lang.StringUtils;
import org.fmm.logger.RegistroTiempos;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.beans.apertura.cotizador.SqlAccesorioFinanciadoGenerico;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.cat.Cat2015Service;
import finanmadrid.dominio.consultas.ConsultaDetalleOperacionService;
import finanmadrid.dominio.operaciones.ConsultasOperacionesService;
import finanmadrid.dominio.seguros.SegurosService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.consulta.CriteriosConsultaDetalleForm;
import finanmadrid.persistencia.enums.TipoPersonaFisica;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.pojo.Cotizaciones;
import finanmadrid.persistencia.pojo.Fisicas;
import finanmadrid.persistencia.pojo.FmatFtRelReestructurados;
import finanmadrid.persistencia.pojo.FmatfTSaldoComisionInteres;
import finanmadrid.persistencia.pojo.FmatfTSeguroExterno;
import finanmadrid.persistencia.pojo.FmatfTfallidosSubEstatus;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.ResidenciaMovtosCotizacion;
import finanmadrid.persistencia.pojo.SqlCobranza;
import finanmadrid.persistencia.pojo.SqlDatosCotizacion;
import finanmadrid.persistencia.pojo.SqlDatosProspectoVehiculo;
import finanmadrid.persistencia.pojo.SqlOperacionCliente;
import finanmadrid.persistencia.pojo.SqlPolizaSeguro;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;
import hildebrando.framework.util.FechaUtil;

public class ConsultaDetalleAction extends SiafaBaseAction {
	
	
	private ConsultaDetalleOperacionService consultaDetalleOperacionManejador;
	private SegurosService segurosManejador;
	private Cat2015Service catManejador;
	private ConsultasOperacionesService consultasOperacionesManejador;

	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
		CriteriosConsultaDetalleForm forma = (CriteriosConsultaDetalleForm) baseForm;		
		if (forma.getIdOper() == null){
			Long idOper = (Long) siafaManejador.findUniqueByProperties(Operaciones.class, UniqueOperation.max("idOper"), "prospectoOperaciones.idProsOper = ?", forma.getIdProsOper());
			forma.setIdOper(idOper);
		}
		
		VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) siafaManejador.findUniqueByProperties(VwClientesProspecto.class, "prospectoOperaciones.idProsOper = ? ",forma.getIdProsOper());
		forma.setTp(vwClientesProspecto.getTp());
		
		forma.setFisicoAe("");
		if(vwClientesProspecto !=null) {
			if( TipoPersona.FISICA.getId().equals(vwClientesProspecto.getTp())) {
				Fisicas fisicas = (Fisicas) siafaManejador.findUniqueByProperties(Fisicas.class, "idPersona = ? ", vwClientesProspecto.getIdPersona());
				if(fisicas != null) {
					if(fisicas.getActividad() != null) {
							if(TipoPersonaFisica.PFAE.getId().equals(fisicas.getActividad())) {
								forma.setFisicoAe(" (PFAE)");
							}
					}
				}
			}
		}
		
		
	}	

	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
		CriteriosConsultaDetalleForm forma = (CriteriosConsultaDetalleForm) baseForm;

		RegistroTiempos tiempo1 = new RegistroTiempos("DETALLE_OPERACION_construirOperacionCliente","CONSULTAR");
		tiempo1.start();
		construirOperacionCliente(forma.getIdOper(), forma);
		tiempo1.detener();
		tiempo1.imprimir();
		
		RegistroTiempos tiempo2 = new RegistroTiempos("DETALLE_OPERACION_construirVehiculo","CONSULTAR");
		tiempo2.start();
		construirVehiculo(forma.getIdProsOper(), forma);
		tiempo2.detener();
		tiempo2.imprimir();
		
		RegistroTiempos tiempo3 = new RegistroTiempos("DETALLE_OPERACION_construirDatosCotizacion","CONSULTAR");
		tiempo3.start();
		construirDatosCotizacion(forma.getIdProsOper(), forma);
		tiempo3.detener();
		tiempo3.imprimir();
		
		RegistroTiempos tiempo4 = new RegistroTiempos("DETALLE_OPERACION_construirDatosCobranza","CONSULTAR");
		tiempo4.start();
		construirDatosCobranza(forma.getIdOper(), forma);
		tiempo4.detener();
		tiempo4.imprimir();
		
		RegistroTiempos tiempo5 = new RegistroTiempos("DETALLE_OPERACION_construirDatosSeguros","CONSULTAR");
		tiempo5.start();
		construirDatosSeguros(forma.getIdOper(), forma);
		tiempo5.detener();
		tiempo5.imprimir();
	}


	@Override
	protected void ejecutarOperacion(BaseForm form, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws ValidationException, FinanMadridException, Exception {
		
	}

	/**
	 * Setea los datos correspondientes a la Operación, incluyendo datos de poliza de auto
	 * @param idProsOper
	 * @param forma
	 * @throws FinanMadridException
	 */
	@SuppressWarnings("unchecked")
	private void construirOperacionCliente(Long idOper, CriteriosConsultaDetalleForm forma) throws FinanMadridException {
		 try {
			
			 SqlOperacionCliente operacionCliente = consultasOperacionesManejador.consultarOperacionesDatosCliente(idOper);
			 
			forma.setTxtContrato(operacionCliente.getNumeroContrato());
			forma.setTxtReferencia(operacionCliente.getReferencia());
			forma.setPropietario(operacionCliente.getPropietario());
			forma.setTxtStatus(operacionCliente.getEstatus());
			forma.setTipoCartera(operacionCliente.getTipoCartera());
			forma.setFechaActivacion(operacionCliente.getFechaActivacion());
			forma.setFechaFirma(operacionCliente.getFechaFirma());
			
			forma.setClabeSTP(operacionCliente.getClabeStp());
			forma.setContratoLD(operacionCliente.getContratoLD());
			
			StringBuilder nombre = new StringBuilder();
			
			if (StringUtils.isNotBlank(operacionCliente.getNombre())){
				nombre.append(operacionCliente.getNombre());
			}
			if (StringUtils.isNotBlank(operacionCliente.getPaterno())){
				nombre.append(" " + operacionCliente.getPaterno());
			}
			if (StringUtils.isNotBlank(operacionCliente.getMaterno())){
				nombre.append(" " + operacionCliente.getMaterno());
			}
			forma.setTxtNombre(nombre.toString());
			forma.setTxtRFC(operacionCliente.getRfc());
			forma.setTxtDireccion(operacionCliente.getDomicilio());
			forma.setTxtTel1(operacionCliente.getTelefonos());
			forma.setMail(operacionCliente.getCorreo());
			forma.setEtapaActual((operacionCliente.getEtapaActual()==null?"":operacionCliente.getEtapaActual()));
			
			forma.setHistoricoFallidoManual("");
			List<FmatfTfallidosSubEstatus> fmatfTfallidosSubEstatusLista = (List<FmatfTfallidosSubEstatus>) siafaManejador.findByProperties(FmatfTfallidosSubEstatus.class, "operaciones.idOper = ? order by idFallidosSubEstatus  asc ",idOper);
			if(!fmatfTfallidosSubEstatusLista.isEmpty()) {
				for (FmatfTfallidosSubEstatus element : fmatfTfallidosSubEstatusLista) {
					if(element.getCatPeriodosContables() != null) {
						if(SiafaConstantes.UNO_LONG.equals(element.getCatPeriodosContables().getIdPeriodo())) {
							forma.setHistoricoFallidoManual("HISTORICO MANUAL");
						}						
					}
					break;
				}
			}
			
			
			 
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al construir datos de operación");
		}
	 }
	
	 
	 /**
	  * Setea información de vehiculo
	  * @param idProsOper
	  * @param forma
	  * @throws FinanMadridException
	  */
	 private void construirVehiculo(Long idProsOper,CriteriosConsultaDetalleForm forma)throws FinanMadridException {
		 try {
			 
			SqlDatosProspectoVehiculo vehiculo = consultasOperacionesManejador.consultarDatosVehiculo(idProsOper);
			forma.setTxtPrescriptor(vehiculo.getPrescriptor());
			forma.setTxtProveedor(vehiculo.getProveedor());
			forma.setTxtMarca(vehiculo.getMarca());
			forma.setTxtModelo(vehiculo.getModelo());
			forma.setTxtYear(vehiculo.getAnio());
			forma.setTxtPvehiculo(Parser.toMoneda(vehiculo.getValorVehiculo()));
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al construir datos de vehiculo");
		}
		
	 }
	 
	 private void construirDatosCotizacion(Long idProsOper, CriteriosConsultaDetalleForm forma) throws FinanMadridException {
		 try {
			 SqlDatosCotizacion datosCotizacion = consultaDetalleOperacionManejador.obtenerDatosGeneralesCotizacion(idProsOper);
			 List<SqlAccesorioFinanciadoGenerico> accesoriosFinanciados= (List<SqlAccesorioFinanciadoGenerico>) consultaDetalleOperacionManejador.obtenerDatosAccesoriosFinan(idProsOper);
			 forma.setAccesoriosFinanciados(accesoriosFinanciados);
			 
			 forma.setTasa(datosCotizacion.getTasa()/100);
			 forma.setIva(datosCotizacion.getIva());
			 forma.setNombreTarifa(datosCotizacion.getNombreTarifa());
			 Double cat = null;
			 /*List<Operaciones> ope = (List<Operaciones>) siafaManejador.findByProperty("prospectoOperaciones.idProsOper", idProsOper, Operaciones.class);
			 SqlOperacionCliente operacionCliente = consultasOperacionesManejador.consultarOperacionesDatosCliente(ope.get(0).getIdOper());
			 
			 if (datosCotizacion.getCat() != null) {
				 //cat = datosCotizacion.getCat()/100;
				 cat = catManejador.mkCatOpGenerico(datosCotizacion.getIdCotizacion(), operacionCliente.getFechaFirma());
			 }*/
			 if (datosCotizacion.getCat() != null) {
				 cat = datosCotizacion.getCat()/100;
			 }
			 
			 forma.setCatOrigen(cat);
			 forma.setPlan(datosCotizacion.getPlan());
			 
			 BigDecimal	porcentaje = BigDecimal.ONE;
			 if (datosCotizacion.getEnganche() > 0) {
				 porcentaje = new BigDecimal(1- (datosCotizacion.getEnganche()/datosCotizacion.getValorVehiculo()));
			 }
			 forma.setPfinanciado(porcentaje.setScale(5, RoundingMode.HALF_UP).doubleValue());
			 forma.setComisionCedida(datosCotizacion.getComisionCedida());
			 forma.setPlazo(datosCotizacion.getPlazoInicial());
			 forma.setMensualidadInicial(datosCotizacion.getMensualidadInicial());
			 
			 forma.setTxtBanco(datosCotizacion.getBanco());
			 forma.setTxtCuenta(datosCotizacion.getNumCuenta());
			 forma.setTxtFormapago(datosCotizacion.getDomiciliado());
			 
//			 forma.setAuto(datosCotizacion.getAuto());
//			 forma.setSeguroVida(datosCotizacion.getSeguroVida());
//			 forma.setSeguroAuto(datosCotizacion.getSeguroAuto());
//			 forma.setComisionApertura(datosCotizacion.getComisionAperturaConIVA());
//			 forma.setLocalizador(datosCotizacion.getLocalizador());
//			 forma.setGarantiaExtendida(datosCotizacion.getGarantiaExtendida());
//			 forma.setAccesorios(datosCotizacion.getAccesorios());
//			 forma.setOtrosGastos(datosCotizacion.getSeguroEspecial());
//			 forma.setAsistenciaIntegral(datosCotizacion.getAsistenciaIntegral());
//			 forma.setGarantiaEstetica(datosCotizacion.getGarantiaEstetica());
//			 forma.setPlusKey(datosCotizacion.getPlusKey());
//			 forma.setCeroDeducible(datosCotizacion.getCeroDeducible());
//			 forma.setLlantaRin(datosCotizacion.getLlantaRin());
			 String formaPago = "REFERENCIADO";
			if(datosCotizacion.getDomiciliado() != null && SiafaConstantes.ACTIVO.equals(datosCotizacion.getDomiciliado())) {
				formaPago = "DOMICILIADO";
			}
			forma.setTxtFormapago(formaPago);
			 
//			 forma.setVencimientoContratoActual(vencimientoContratoActual);
			
			FmatFtRelReestructurados reestructuradosActualizar = (FmatFtRelReestructurados)siafaManejador.
			findUniqueByProperties(FmatFtRelReestructurados.class, "prospectoOperaciones.idProsOper = ? ",forma.getIdProsOper());
			if(reestructuradosActualizar!= null){
				forma.setContratoAntiguoReestructurado(reestructuradosActualizar.getOperaciones().getNumeroContrato());
				forma.setReestructuraEstatus("ACTIVA");
			} else{
				forma.setContratoAntiguoReestructurado("NO APLICA");
				forma.setReestructuraEstatus("NO APLICA");
			} 
			
			 
		 } catch (Exception e) {
				throw new FinanMadridException(e,"error.general","Al construir datos de cotización");
		}
	 }
	 
	 private void construirDatosCobranza(Long idOper,CriteriosConsultaDetalleForm forma) throws FinanMadridException {
			try {
				
				SqlCobranza cobranza = consultaDetalleOperacionManejador.obtenerDatosCobranza(idOper);
					
				forma.setMensualidadActual(cobranza.getMensualidadActual());
				forma.setVencimientoContratoActual(cobranza.getUltimoExigible());
				forma.setPlazoActual(cobranza.getPlazoActual());
				
				forma.setTotalfinancear(cobranza.getInsultoInicial());
				forma.setPagosrealizados(cobranza.getAmortizaciones());
				forma.setNoDevengado(cobranza.getInsoluto());
				forma.setVencido(Parser.redondear(cobranza.getCapitalVencido(), 2));
				forma.setPendienteCapital(Parser.redondear(cobranza.getInsoluto(), 2));
				
				if("LIQUIDADO".equals(forma.getTxtStatus())|| 
						"LIQUIDACION POR SINIESTRO".equals(forma.getTxtStatus())||
						"LIQUIDACION X REFINANCIAMIENTO".equals(forma.getTxtStatus())){
					forma.setPendienteInteres(Parser.redondear(0.0, 2));
					forma.setPendienteIva(Parser.redondear(0.0, 2));
				}else {
					forma.setPendienteInteres(Parser.redondear(cobranza.getInteresMes(), 2));
					forma.setPendienteIva(Parser.redondear(cobranza.getIvaMes(), 2));	
				}
				
				
				forma.setFechaImpagado(cobranza.getFechaVencimientoPago());
				
				forma.setNumeroCobros(cobranza.getNumeroCobros());	
				forma.setIncidencias(cobranza.getIncidencias());
				forma.setPeorCartera(cobranza.getPeorCartera());
				forma.setNumeroImpagos(cobranza.getFactuacionesImpagadas());
				
				forma.setImporteImpagado(Parser.redondear(cobranza.getSaldoImpagado(), 2));
				forma.setPendienteTotalMora(Parser.redondear(cobranza.getMoratorios(), 2));
				forma.setPendienteTotal(Parser.redondear(cobranza.getTotalLiquidar(), 2));
				
//				double cat = catManejador.mkCatOpGenerico(forma.getIdOper());
//				forma.setCat(new BigDecimal(cat).setScale(3, RoundingMode.HALF_UP).doubleValue());
				
				forma.setVencimientoContrato(FechaUtil.sumarMeses(cobranza.getFechaInicio(), forma.getPlazo().intValue()));
				

				Double pendienteComisionInteres =0.0; 
				Double pendienteComisionIva =0.0;
				Double totalComisionCobrada = (Double) siafaManejador.findUniqueByProperties(FmatfTSaldoComisionInteres.class, UniqueOperation.sum("comision"), "operaciones.idOper = ? ", idOper);
				Double totalComisionCobradaIva = (Double) siafaManejador.findUniqueByProperties(FmatfTSaldoComisionInteres.class, UniqueOperation.sum("iva_comision"), "operaciones.idOper = ? ", idOper);
				Operaciones operaciones = 
					(Operaciones) siafaManejador.findUniqueByProperties(Operaciones.class, "idOper = ? ", idOper);
				VwProsVehiculoCotizacion vwProsVehiculoCotizacion = 
					(VwProsVehiculoCotizacion) siafaManejador.findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());
				Cotizaciones cotizaciones = 
					(Cotizaciones) siafaManejador.findUniqueByProperties(Cotizaciones.class, "idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
				
				pendienteComisionInteres = (cotizaciones.getComisionInteresTotal()==null?0.0:cotizaciones.getComisionInteresTotal())- (totalComisionCobrada==null?0.0:totalComisionCobrada);
				pendienteComisionIva = (cotizaciones.getComisionIvaTotal()==null?0.0:cotizaciones.getComisionIvaTotal()) - (totalComisionCobradaIva==null?0.0:totalComisionCobradaIva);
				
				forma.setPendienteComisionInteres((pendienteComisionInteres==null?0.0:pendienteComisionInteres));
				forma.setPendienteComisionIva((pendienteComisionIva==null?0.0:pendienteComisionIva));
				forma.setCobradoComisionInteres((totalComisionCobrada==null?0.0:totalComisionCobrada));
				forma.setCobradoComisionIva((totalComisionCobradaIva==null?0.0:totalComisionCobradaIva));
				forma.setOrigenComisionInteres((cotizaciones.getComisionInteresTotal()==null?0.0:cotizaciones.getComisionInteresTotal()));
				forma.setOrigenComisionIva((cotizaciones.getComisionIvaTotal()==null?0.0:cotizaciones.getComisionIvaTotal()));
				
				forma.setLiquidarTotalConCovid((cobranza.getTotalLiquidar()==null?0.0:cobranza.getTotalLiquidar())+(pendienteComisionInteres==null?0.0:pendienteComisionInteres)+(pendienteComisionIva==null?0.0:pendienteComisionIva));
				
				
			} catch (Exception e) {
				throw new FinanMadridException(e,"error.general","Al construir datos de cobranza");
			}
		}
	 
	 
	 
	 
	
	 private void construirDatosSeguros(Long idOper,CriteriosConsultaDetalleForm forma) throws FinanMadridException {
			try {
				SqlPolizaSeguro polizaSeguro = segurosManejador.consultarPolizaAutoOriginacion(idOper);
				
				if (polizaSeguro != null) {
					forma.setPoliza(polizaSeguro.getPoliza());
					forma.setFechaVencimientoPoliza(polizaSeguro.getFechaFinVigencia());
					forma.setAseguradora(polizaSeguro.getAseguradora());
					forma.setFormaLiquidacion(polizaSeguro.getFormaLiquidacion());
					forma.setImporteSeguro(polizaSeguro.getImporte());
				}
				
				VwProsVehiculoCotizacion vwProsVehiculoCotizacion = (VwProsVehiculoCotizacion) siafaManejador.findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", forma.getIdProsOper());
				ResidenciaMovtosCotizacion residenciaMovtosCotizacion = (ResidenciaMovtosCotizacion) siafaManejador.findUniqueByProperties(ResidenciaMovtosCotizacion.class, "id.catOpcionesAccesorios.idOpcionAccesorio = 3 and id.cotizaciones.idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
				
				if(residenciaMovtosCotizacion != null) {
					ProspectoOperaciones prospectoOperaciones= (ProspectoOperaciones)siafaManejador.findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ", forma.getIdProsOper());
					forma.setAseguradoraExterno(prospectoOperaciones.getNombreAseguradora());
					forma.setBrokerExterno((prospectoOperaciones.getFmatfTCatTipoBroker()==null?"":prospectoOperaciones.getFmatfTCatTipoBroker().getDescripcion()));
					forma.setOrigenExtrerno("FINANMADRID");
				
				}else {
					FmatfTSeguroExterno fmatfTSeguroExterno= (FmatfTSeguroExterno)siafaManejador.findUniqueByProperties(FmatfTSeguroExterno.class, "prospectoOperaciones.idProsOper = ? ", new Long(forma.getIdProsOper()));
					
					if(fmatfTSeguroExterno != null ){
						if(fmatfTSeguroExterno.getFmatfTCatAseguradoras()!=null){
							forma.setAseguradoraExterno(fmatfTSeguroExterno.getFmatfTCatAseguradoras().getDescripcion());
						}
						if(fmatfTSeguroExterno.getFmatfCatBrokerSeguroExterno()!=null){
							forma.setBrokerExterno(fmatfTSeguroExterno.getFmatfCatBrokerSeguroExterno().getDescripcion());
						}
						if(fmatfTSeguroExterno.getFmatfCatOrigenSeguroExterno()!=null){
							forma.setOrigenExtrerno(fmatfTSeguroExterno.getFmatfCatOrigenSeguroExterno().getDescripcion());
						}
					}
				}
				


				
			} catch (Exception e) { 
				throw new FinanMadridException(e,"error.general","Al construir datos de seguros");
			}
		}
	 
	
	public void setConsultaDetalleOperacionManejador(ConsultaDetalleOperacionService consultaDetalleOperacionManejador) {
		this.consultaDetalleOperacionManejador = consultaDetalleOperacionManejador;
	}

	public void setCatManejador(Cat2015Service catManejador) {
		this.catManejador = catManejador;
	}

	public void setSegurosManejador(SegurosService segurosManejador) {
		this.segurosManejador = segurosManejador;
	}

	public void setConsultasOperacionesManejador( ConsultasOperacionesService consultasOperacionesManejador) {
		this.consultasOperacionesManejador = consultasOperacionesManejador;
	}

	
}
