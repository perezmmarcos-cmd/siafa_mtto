package finanmadrid.dominio.cat;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang.time.DateUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.poi.ss.formula.functions.Irr;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes;
import finanmadrid.constantes.AperturaConstantes.TipoFinanciamiento;
import finanmadrid.constantes.AperturaConstantes.TipoPolizaCotizador;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.amortizador.AmortizacionService;
import finanmadrid.dominio.amortizador.detalle.AmortizacionDetalleService;
import finanmadrid.dominio.consultas.ConsultaDetalleOperacionService;
import finanmadrid.dominio.seguros.ConstantesSeguros.TipoSeguro;
import finanmadrid.dominio.seguros.SegurosService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.pojo.Amortizaciones;
import finanmadrid.persistencia.pojo.Cotizaciones;
import finanmadrid.persistencia.pojo.FmatFtRelReestructurados;
import finanmadrid.persistencia.pojo.FmatfTCalculoCat;
import finanmadrid.persistencia.pojo.FmatfTCalculoCatDetalle;
import finanmadrid.persistencia.pojo.FmatfTSeguroAccFusionados;
import finanmadrid.persistencia.pojo.FmatftAnualesAdelantados;
import finanmadrid.persistencia.pojo.FmatftMensualidadNivelada;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.ResidenciaMovtosCotizacion;
import finanmadrid.persistencia.pojo.SqlCotizacionSeguro;
import finanmadrid.persistencia.pojo.SqlDatosOperacionCAT;
import finanmadrid.persistencia.pojo.SqlSeguros;
import finanmadrid.persistencia.pojo.VwConsultaComisionCarencia;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;
import finanmadrid.persistencia.pojo.seguros.FmatfTCotizacionSeguro;
import finanmadrid.persistencia.pojo.seguros.FmatfTSegurosGratis;

/**
 * Objeto para manejo del Costo Anual Totalizado CAT
 * 
 */
@SuppressWarnings("unchecked")
public class Cat2015Manejador extends SiafaManejador implements Cat2015Service {
	private static final Log log = LogFactory.getLog(Cat2015Manejador.class);
	
	private static final Long TIPO_POLIZA_ANUAL = 1L;
	private static final Long TIPO_POLIZA_MULTIANUAL = 2L;
	private static final BigDecimal MESES_POR_ANIO = new BigDecimal(12);
	
	private AmortizacionService amortizacionManejador;
	private AmortizacionDetalleService amortizacionDetalleManejador;
	private SegurosService segurosManejador;
	private ConsultaDetalleOperacionService consultaDetalleOperacionManejador;
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cat.Cat2015Service#guardarCat(finanmadrid.persistencia.pojo.FmatfTCalculoCat, java.lang.Long)
	 */
	@Override
	public void guardarCat(FmatfTCalculoCat fmatfTCalculoCat, Long idOper) throws FinanMadridException {
		log.debug("Guardando CAT actualizado del contrato...");
		try {
			double cat = mkCatOpGenerico(idOper);
			FmatfTCalculoCatDetalle calculoCatDetalle = new FmatfTCalculoCatDetalle(fmatfTCalculoCat, new Operaciones(idOper), cat);
			insertar(calculoCatDetalle);
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al guargar CAT del contrato");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cat.Cat2015Service#mkCatOpGenerico(java.lang.Long)
	 */
//	@Override
//	public double mkCatOpGenerico(Long idOper) throws FinanMadridException {
//		log.debug("Calculando CAT actualizado del contrato...");
//		try {
//			
//			Operaciones operacion = (Operaciones) findById(idOper, Operaciones.class);
//			VwProsVehiculoCotizacion vehiCotizacion = (VwProsVehiculoCotizacion) findById(operacion.getProspectoOperaciones().getIdProsOper(), VwProsVehiculoCotizacion.class);
//			Double montoFinanciado =  (Double) findUniqueByProperties(ResidenciaMovtosCotizacion.class,UniqueOperation.sum("monto"), "id.cotizaciones.idCotizacion = ? and catFormaLiquidacion.idFormaLiquidacion = ? ", vehiCotizacion.getCotizaciones().getIdCotizacion(), 1l);
//			
//			SqlSeguros seguros = segurosManejador.obtenerSegurosPorOperacion(idOper);
//			String tablaAmortizacionString = seguros.getMensualidades(); 
//			
//			double tasa = vehiCotizacion.getCotizaciones().getCondicionesTarifa().getTasaBase()/100;
//
//			
//			Amortizaciones recibo1 = (Amortizaciones) findById(new AmortizacionesId(1l, idOper), Amortizaciones.class);
//			List<SqlCotizacionSeguro> segurosList = segurosManejador.consultarSegurosXOperacion(idOper);
//			
//			
//			return CATGenerico.calcularCAT(tasa, DateUtils.addDays(recibo1.getFechaFin(), 1), montoFinanciado, vehiCotizacion.getCotizaciones().getCondicionesTarifa().getComisionApertura(), convertirMensualidades(tablaAmortizacionString), segurosList.toArray(new SqlCotizacionSeguro[0]));
//		} catch (FinanMadridException e) {
//			throw e;
//		} catch (Exception e) {
//			e.printStackTrace();
//			throw new FinanMadridException("error.general","Al calcular CAT actualizado del contrato");
//		}
//	}
	
	
	public double mkCatOpGenerico(Long idOper) throws FinanMadridException {
		log.debug("Calculando CAT actualizado del contrato...");
		try {
//			Double montoFinanciadoCompleto = 0.0;
			Long idProsOper = (Long) findUniqueByProperties(Operaciones.class, UniqueOperation.max("prospectoOperaciones.idProsOper"), "idOper = ?", idOper);
//			Operaciones oper = (Operaciones) findById(idOper, Operaciones.class);
			//Operaciones oper = (Operaciones)findUniqueByProperties(Operaciones.class, "idOper = ?", idOper);
			//Prospecto pros = (Prospecto)findUniqueByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and statusActivo = 'S' and id.catAccesorios.tipoAccesorio = 8 ", oper.getProspectoOperaciones().getIdProsOper());
//			Cotizaciones cot = (Cotizaciones)findUniqueByProperties(Cotizaciones.class, "idCotizacion = ?", pros.getId().getIdAccesorio());
			
			//montoFinanciadoCompleto = getMontoFinanciado(cot.getIdCotizacion());
			
			/*List<Amortizaciones> recibosSinIvaLists = amortizacionManejador.construirTablaAmortizacionSinIva(cot, new Date(), montoFinanciadoCompleto);
			List<BigDecimal> lstMensualidadess = new ArrayList<BigDecimal>();
			Date vencimientoRecibo1 = null;
			//System.out.println("Amortizaci�n Nueva ");
			for (Amortizaciones recibo : recibosSinIvaLists) {
				BigDecimal mensualidad = new BigDecimal(recibo.getAmortizacion() + recibo.getExtra() + recibo.getInteres());
				lstMensualidadess.add(mensualidad);	
				//System.out.println("Saldo insoluto: "+recibo.getInsoluto() +" Amortizacion: "+recibo.getAmortizacion() +" Interes: "+recibo.getInteres()+" Mensualidad: "+mensualidad);
				if (Long.valueOf(1l).equals(recibo.getNumeroRecibo())) {
					vencimientoRecibo1 = DateUtils.addDays(recibo.getFechaFin(), 1);
				}				
			}*/
			
			SqlDatosOperacionCAT datosOperacion = consultaDetalleOperacionManejador.obtenerDatosOperacionCAT(idOper);
			
			double tasa = datosOperacion.getTasaBaseInteres()/100;
			
//			Amortizaciones recibo1 = (Amortizaciones) findById(new AmortizacionesId(1l, idOper), Amortizaciones.class);
			
			List<SqlCotizacionSeguro> segurosList = segurosManejador.consultarSegurosXOperacion(idOper);
			
			ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ",idProsOper);
			if(TipoPolizaCotizador.ANUAL_NIVELADO.getId().equals(prospectoOperaciones.getFmatfTCatTipoPoliza().getIdTipoPoliza())){
				if(!segurosList.isEmpty()) {
					for (SqlCotizacionSeguro element : segurosList) {
						if(element != null) {
							if(element.getTipoSeguro() != null) {
								if(TipoSeguro.AUTO.getId().equals(element.getTipoSeguro())) {
									element.setTipoFinanciamiento(TipoPolizaCotizador.ANUAL.getId());
								}    							
							}
						}
					}
				}
			}
			
			if(segurosList.size() == 1){
				//Seguro Gratis
				ProspectoOperaciones prospecto = (ProspectoOperaciones) findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ?",idProsOper);
				if(prospecto.getSeguroGratis() != null && prospecto.getSeguroGratis().equals(AperturaConstantes.SEGURO_GRATIS)){
					List<Prospecto> lstPros = (List<Prospecto>)findByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and statusActivo = 'N' and id.catAccesorios.tipoAccesorio = 25 ", idProsOper);
					//Prospecto pro = (Prospecto)findUniqueByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and statusActivo = 'N' and id.catAccesorios.tipoAccesorio = 25 ", oper.getProspectoOperaciones().getIdProsOper());
					if(lstPros != null && lstPros.size() != 0){
						FmatfTCotizacionSeguro cotSeg = (FmatfTCotizacionSeguro) findById(lstPros.get(0).getId().getIdAccesorio(), FmatfTCotizacionSeguro.class);
						SqlCotizacionSeguro sqlCot = new SqlCotizacionSeguro();
						sqlCot.setId(2L);
						sqlCot.setIdFormaPago(3L);
						sqlCot.setFechaFinVig(cotSeg.getFechaInicioVigencia());
						sqlCot.setFechaFinVig(cotSeg.getFechaFinVigencia());
						sqlCot.setTipoFinanciamiento(prospecto.getFmatfTCatTipoPoliza().getIdTipoPoliza());
						sqlCot.setMontoAnual(cotSeg.getMontoAnual());
						segurosList.add(sqlCot);						
					}				
				}
				else {
					if(prospecto.getSeguroGratis() != null){
						FmatfTSegurosGratis segGratis = (FmatfTSegurosGratis)findUniqueByProperties(FmatfTSegurosGratis.class, "idOper = ?", prospecto.getIdProsOper());
						if(segGratis != null){
							SqlCotizacionSeguro sqlCot = new SqlCotizacionSeguro();
							sqlCot.setId(2L);
							sqlCot.setIdFormaPago(3L);
							sqlCot.setFechaFinVig(segGratis.getFechaInicioSeguroGratis());
							sqlCot.setFechaFinVig(segGratis.getFechaFinalSeguroGratis());
							sqlCot.setTipoFinanciamiento(prospecto.getFmatfTCatTipoPoliza().getIdTipoPoliza());
							sqlCot.setMontoAnual(segGratis.getMontoSeguroGratis());
							segurosList.add(sqlCot);
						}

					}

				}
			}
			
			datosOperacion.getMontoFinanciado();
			
			List<VwConsultaComisionCarencia> reciboscomisionList = (List<VwConsultaComisionCarencia>) findByProperty("idOper", idOper, VwConsultaComisionCarencia.class);
			
			List<BigDecimal> mensualidadesList = new ArrayList<BigDecimal>();
			mensualidadesList =convertirMensualidades(datosOperacion.getMensualidades());
			
			if(reciboscomisionList!=null &&reciboscomisionList.size()>0){
				Cotizaciones cot = (Cotizaciones)findUniqueByProperties(Cotizaciones.class, "idCotizacion = ?", reciboscomisionList.get(0).getIdCotizacion());
				for(int i=0;i < cot.getPlazoCarencia();i++){
					mensualidadesList.add(new BigDecimal("0.0"));
				}
			}
//			datosOperacion.setMensualidades( );
			
			return CATGenerico.calcularCAT(tasa, datosOperacion.getPrimerVencimiento(), datosOperacion.getMontoFinanciado(), datosOperacion.getComisionApertura(), mensualidadesList, segurosList.toArray(new SqlCotizacionSeguro[0]));
			//return CATGenerico.calcularCAT(tasa, vencimientoRecibo1, montoFinanciadoCompleto, datosOperacion.getComisionApertura(), lstMensualidadess, segurosList.toArray(new SqlCotizacionSeguro[0]));
		} catch (FinanMadridException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al calcular CAT actualizado del contrato");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cat.Cat2015Service#mkCatOpGenerico(java.lang.Long, java.util.Date)
	 */
	@Override
	public double mkCatOpGenerico(Long idCotizacion, Date fechaCotizacion, FmatFtRelReestructurados fmatFtRelReestructurados,String tipoPoliza, 
			Double importeSeguroVida, Double importeSeguroAuto
			, boolean seguroExternoActivo, boolean seguroGratisActivo, boolean seguroContadoActivo) throws FinanMadridException {
		log.debug("Calculando CAT de la cotizacion...");
		try {
			
			Double importeVida = importeSeguroVida;
			Double importeAuto = importeSeguroAuto;
			
			Double montoFinanciadoCompleto = 0.0;
			Cotizaciones cotizacion = (Cotizaciones) findById(idCotizacion, Cotizaciones.class);
			VwProsVehiculoCotizacion prosCot = (VwProsVehiculoCotizacion) findUniqueByProperties(VwProsVehiculoCotizacion.class, "cotizaciones.idCotizacion = ?", idCotizacion);

			FmatftAnualesAdelantados fmatftAnualesAdelantados = (FmatftAnualesAdelantados) findUniqueByProperties(FmatftAnualesAdelantados.class, "prospectoOperaciones.idProsOper = ?", prosCot.getIdProsOper());
			Long anualidadesAdelantadas = null;

			if(fmatftAnualesAdelantados != null) {
				if(fmatftAnualesAdelantados.getAnualidades() != null) {
					anualidadesAdelantadas = fmatftAnualesAdelantados.getAnualidades();
					
					Double vidaTemp =importeSeguroVida/(anualidadesAdelantadas + 1);
					Double autoTemp =importeSeguroAuto/(anualidadesAdelantadas + 1);
					
					importeVida = (vidaTemp)*((cotizacion.getPlazo()/12L));
					importeAuto = (autoTemp)*((cotizacion.getPlazo()/12L));
				}
			}
			
			montoFinanciadoCompleto = getMontoFinanciado(cotizacion.getIdCotizacion(),anualidadesAdelantadas,importeVida,importeAuto,cotizacion.getPlazo());
			
			DecimalFormat dfc = new DecimalFormat("####0.00");
			montoFinanciadoCompleto = Double.valueOf(dfc.format(montoFinanciadoCompleto));
			
//			List<Amortizaciones> recibosList = amortizacionManejador.construirTablaAmortizacion(cotizacion, fechaCotizacion);
//			System.out.println("Amortizaci�n Actual");
//			for (Amortizaciones amortizaciones : recibosList) {
//				BigDecimal mensualidad = new BigDecimal(amortizaciones.getAmortizacion() + amortizaciones.getExtra() + amortizaciones.getInteres());
//				System.out.println("Saldo insoluto: "+amortizaciones.getInsoluto() +" Amortizacion: "+amortizaciones.getAmortizacion() +" Interes: "+amortizaciones.getInteres()+" Mensualidad: "+mensualidad);
//			}
			//TODO Generar nuevo m�todo para tirar tabla de amotizaci�n sin IVA en SA, SV, CA.
			
			Double montoSubsecuente = 0.0;
			FmatftMensualidadNivelada fmatftMensualidadNivelada = null;
			if("ACTIVO".equals(segurosManejador.consultarApagarAnualNivelado())) {
				fmatftMensualidadNivelada = (FmatftMensualidadNivelada) findUniqueByProperties(FmatftMensualidadNivelada.class, "prospectoOperaciones.idProsOper = ? ",prosCot.getProspectoOperaciones().getIdProsOper());
			}
			
			if(fmatftMensualidadNivelada != null) {
				montoSubsecuente = (fmatftMensualidadNivelada.getMontoSubsecuentes()==null?0.0:fmatftMensualidadNivelada.getMontoSubsecuentes());
			}
			
			List<Amortizaciones> recibosSinIvaList = amortizacionManejador.construirTablaAmortizacionSinIva(cotizacion, fechaCotizacion, montoFinanciadoCompleto,(fmatftAnualesAdelantados==null?tipoPoliza:"MULTIANUAL"),importeVida,importeAuto,seguroExternoActivo,seguroGratisActivo,(seguroContadoActivo==false?true:false),montoSubsecuente);
			
			List<BigDecimal> lstMensualidades = new ArrayList<BigDecimal>();
			Date vencimientoRecibo1 = null;
			//Se usa la comision calculada con el monto a financiar completo, es decir como se presenta en pantalla
			List<VwConsultaComisionCarencia> reciboscomisionList = (List<VwConsultaComisionCarencia>) findByProperty("idCotizacion", idCotizacion, VwConsultaComisionCarencia.class);
			if(cotizacion.getPlazoCarencia()!=null)
				if(reciboscomisionList!=null &&reciboscomisionList.size()>0){
					for(int i=0;i < cotizacion.getPlazoCarencia();i++){
						lstMensualidades.add(new BigDecimal(0));	
					}
				}
					
			//System.out.println("Amortizaci�n Modificada");
			for (Amortizaciones recibo : recibosSinIvaList) {
				
				BigDecimal mensualidad = new BigDecimal(recibo.getAmortizacion() + recibo.getExtra() + recibo.getInteres()+buscaComisionCarencia(reciboscomisionList, recibo.getNumeroRecibo().intValue()));
				lstMensualidades.add(mensualidad);	
				System.out.println("Saldo insoluto: "+recibo.getInsoluto() +" Amortizacion: "+recibo.getAmortizacion() +" Interes: "+recibo.getInteres()+" Mensualidad: "+mensualidad);
				if (Long.valueOf(1l).equals(recibo.getNumeroRecibo())) {
					vencimientoRecibo1 = DateUtils.addDays(recibo.getFechaFin(), 1);
				}
			}
			
			List<SqlCotizacionSeguro> segurosList = segurosManejador.consultarSegurosXCotizacion(idCotizacion);
			
			if(anualidadesAdelantadas != null) {
				if(!segurosList.isEmpty()) {
						for (SqlCotizacionSeguro element : segurosList) {
								element.setTipoFinanciamiento(2L);
								if(element.getTipoSeguro().equals(1L)) {
									
									if(seguroExternoActivo) {
										element.setMontoAnual(element.getMontoTotal()/(cotizacion.getPlazo()/12L));
									}else {
										element.setMontoAnual(importeAuto/(cotizacion.getPlazo()/12L));
										element.setMontoTotal(importeAuto);

									}
									
								}
						}						
				}
			}
			
			//Si trae información en la tabla FMATFTSEGUROACCFUSIONADOS agregar el monto de Asistencia Funeraria al Seguro de Vida
			FmatfTSeguroAccFusionados fusion = (FmatfTSeguroAccFusionados)findUniqueByProperty("id.idProsOper", prosCot.getIdProsOper(), FmatfTSeguroAccFusionados.class);
			
			if(fusion != null) {
				
				if(anualidadesAdelantadas != null) {
				
					anualidadesAdelantadas = fmatftAnualesAdelantados.getAnualidades();
					Double funerarioTemp =fusion.getMontoTotal()/(anualidadesAdelantadas + 1);
					
					Double funerario = (funerarioTemp)*((cotizacion.getPlazo()/12L));
					funerario = Parser.round2(funerario);
					fusion.setMontoTotal(funerario); 
				}
				
				for (SqlCotizacionSeguro sqlCotizacionSeguro : segurosList) {
					if(sqlCotizacionSeguro.getTipoSeguro().equals(2L)) {
						if(sqlCotizacionSeguro.getTipoFinanciamiento().equals(TipoFinanciamiento.MULTIANUAL.getId())) {
							
							sqlCotizacionSeguro.setMontoAnual(importeVida + fusion.getMontoTotal());
							sqlCotizacionSeguro.setMontoTotal((importeVida + fusion.getMontoTotal())*cotizacion.getPlazo());	
						}else {
							sqlCotizacionSeguro.setMontoAnual(importeVida + fusion.getMontoTotal());
							sqlCotizacionSeguro.setMontoTotal(importeVida + fusion.getMontoTotal());
						}

					}
				}
			}
			
			ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ",prosCot.getProspectoOperaciones().getIdProsOper());
			if(TipoPolizaCotizador.ANUAL_NIVELADO.getId().equals(prospectoOperaciones.getFmatfTCatTipoPoliza().getIdTipoPoliza())){
				if(!segurosList.isEmpty()) {
					for (SqlCotizacionSeguro element : segurosList) {
						if(element != null) {
							if(element.getTipoSeguro() != null) {
								if(TipoSeguro.AUTO.getId().equals(element.getTipoSeguro())) {
									element.setTipoFinanciamiento(TipoPolizaCotizador.ANUAL.getId());
								}    							
							}
						}
					}
				}
			}
			
			if(segurosList.size() == 1){
				//Seguro Gratis
				//VwProsVehiculoCotizacion prosCot = (VwProsVehiculoCotizacion) findUniqueByProperties(VwProsVehiculoCotizacion.class, "cotizaciones.idCotizacion = ?", idCotizacion);
				ProspectoOperaciones prospecto = (ProspectoOperaciones) findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ?", prosCot.getIdProsOper());
				//Prospecto pro = (Prospecto)findUniqueByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and statusActivo = 'N' and id.catAccesorios.tipoAccesorio = 25 ", prosCot.getIdProsOper());
				if(prospecto.getSeguroGratis() != null && prospecto.getSeguroGratis().equals(AperturaConstantes.SEGURO_GRATIS)){
					List<Prospecto> lstPros = (List<Prospecto>)findByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and statusActivo = 'N' and id.catAccesorios.tipoAccesorio = 25 ", prosCot.getIdProsOper());
					//Prospecto pro = (Prospecto)findUniqueByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and statusActivo = 'N' and id.catAccesorios.tipoAccesorio = 25 ", oper.getProspectoOperaciones().getIdProsOper());
					if(lstPros != null && lstPros.size() != 0){
					//if(pro != null){
						FmatfTCotizacionSeguro cotSeg = (FmatfTCotizacionSeguro) findById(lstPros.get(0).getId().getIdAccesorio(), FmatfTCotizacionSeguro.class);
						SqlCotizacionSeguro sqlCot = new SqlCotizacionSeguro();
						sqlCot.setId(2L);
						sqlCot.setIdFormaPago(3L);
						sqlCot.setFechaFinVig(cotSeg.getFechaInicioVigencia());
						sqlCot.setFechaFinVig(cotSeg.getFechaFinVigencia());
						if(fmatftAnualesAdelantados != null) {
							sqlCot.setTipoFinanciamiento(2L);
						}else {
							sqlCot.setTipoFinanciamiento(prospecto.getFmatfTCatTipoPoliza().getIdTipoPoliza());
						}
						sqlCot.setMontoAnual(cotSeg.getMontoAnual());
						segurosList.add(sqlCot);						
					}else{
						FmatfTSegurosGratis segGratis = (FmatfTSegurosGratis)findUniqueByProperties(FmatfTSegurosGratis.class, "prospectoOperaciones.idProsOper = ?", prospecto.getIdProsOper());
						if(segGratis != null){
							SqlCotizacionSeguro sqlCot = new SqlCotizacionSeguro();
							sqlCot.setId(2L);
							sqlCot.setIdFormaPago(3L);
							sqlCot.setFechaFinVig(segGratis.getFechaInicioSeguroGratis());
							sqlCot.setFechaFinVig(segGratis.getFechaFinalSeguroGratis());
							if(fmatftAnualesAdelantados != null) {
								sqlCot.setTipoFinanciamiento(2L);
							}else {
								sqlCot.setTipoFinanciamiento(prospecto.getFmatfTCatTipoPoliza().getIdTipoPoliza());
							}
							sqlCot.setMontoAnual(segGratis.getMontoSeguroGratis());
							segurosList.add(sqlCot);
						}
					}
				}
				else {
					if(prospecto.getSeguroGratis() != null){
						FmatfTSegurosGratis segGratis = (FmatfTSegurosGratis)findUniqueByProperties(FmatfTSegurosGratis.class, "prospectoOperaciones.idProsOper = ?", prospecto.getIdProsOper());
						if(segGratis != null){
							SqlCotizacionSeguro sqlCot = new SqlCotizacionSeguro();
							sqlCot.setId(2L);
							sqlCot.setIdFormaPago(3L);
							sqlCot.setFechaFinVig(segGratis.getFechaInicioSeguroGratis());
							sqlCot.setFechaFinVig(segGratis.getFechaFinalSeguroGratis());
							if(fmatftAnualesAdelantados != null) {
								sqlCot.setTipoFinanciamiento(2L);
							}else {
								sqlCot.setTipoFinanciamiento(prospecto.getFmatfTCatTipoPoliza().getIdTipoPoliza());
							}
							sqlCot.setMontoAnual(segGratis.getMontoSeguroGratis());
							segurosList.add(sqlCot);
						}
					}
				}
			}
			
			double tasa = cotizacion.getCondicionesTarifa().getTasaBase()/100;
			
			if(fmatFtRelReestructurados != null){
				VwProsVehiculoCotizacion vwProsVehiculoCotizacion = (VwProsVehiculoCotizacion) findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", fmatFtRelReestructurados.getOperaciones().getProspectoOperaciones().getIdProsOper());
				Cotizaciones cotizaciones = (Cotizaciones) findUniqueByProperties(Cotizaciones.class, "idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
				return cotizaciones.getCat();
				
			}else{
				return CATGenerico.calcularCAT(tasa, vencimientoRecibo1, montoFinanciadoCompleto, cotizacion.getCondicionesTarifa().getComisionApertura(), lstMensualidades, segurosList.toArray(new SqlCotizacionSeguro[0]));
			}
			
			
		
		} catch (FinanMadridException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al calcular CAT de la cotizacion");
		}

		
	}
	Double buscaComisionCarencia(List<VwConsultaComisionCarencia> reciboscomisionList, int numeroRecibo){
		if(reciboscomisionList!=null)
			for (VwConsultaComisionCarencia elemento : reciboscomisionList){
				if(elemento.getId().getRecibo().intValue()==numeroRecibo)
					return elemento.getComision();
			}
			return 0.0;
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cat.Cat2015Service#mkCatOp(java.lang.Long, java.lang.Long, java.util.Date)
	 * 
	 * @Deprecated usar mkCatOpGenerico(Long idCotizacion, Date fechaCotizacion)
	 */
//	@Deprecated 
//	@Override
//	public double mkCatOp(Long idTipoPoliza, Long idCotizacion, Date fechaCotizacion) throws FinanMadridException {
//		log.debug("Calculando CAT de la cotizacion...");
//		try {
//			Cotizaciones cotizacion = (Cotizaciones) findById(idCotizacion, Cotizaciones.class);
//			List<Amortizaciones> recibosList = amortizacionManejador.construirTablaAmortizacion(cotizacion, fechaCotizacion);
//			List<BigDecimal> lstMensualidades = new ArrayList<BigDecimal>();
//			for (Amortizaciones recibo : recibosList) {
//				BigDecimal mensualidad = new BigDecimal(recibo.getAmortizacion() + recibo.getExtra() + recibo.getInteres());
//				lstMensualidades.add(mensualidad);
//			}
//			
//			SqlSeguros seguros = segurosManejador.obtenerSegurosPorCotizacion(cotizacion.getIdCotizacion());
//			seguros.setIdTipoPoliza(idTipoPoliza);
//			return calcularCAT2015(seguros, lstMensualidades);
//		
//		} catch (FinanMadridException e) {
//			throw e;
//		} catch (Exception e) {
//			e.printStackTrace();
//			throw new FinanMadridException("error.general","Al calcular CAT de la cotizacion");
//		}
//	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cat.Cat2015Service#mkCatOp(java.lang.Long)
	 * 
	 * @Deprecated usar mkCatOpGenerico(Long idOper)
	 */
	@Deprecated 
	@Override
	public double mkCatOp(Long idOper) throws FinanMadridException {
		log.debug("Calculando CAT actualizado del contrato...");
		try {
			SqlSeguros seguros = segurosManejador.obtenerSegurosPorOperacion(idOper);
			return calcularCAT2015(seguros, convertirMensualidades(seguros.getMensualidades()));
			
		} catch (FinanMadridException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al calcular CAT actualizado del contrato");
		}
	}
	
	
//	public double mkCatOp(SqlSeguros seguros) throws FinanMadridException {
//		log.debug("Calculando CAT actualizado del contrato...");
//		try {
//			return calcularCAT2015(seguros,  convertirMensualidades(seguros.getMensualidades()));
//		} catch (FinanMadridException e) {
//			throw e;
//		} catch (Exception e) {
//			e.printStackTrace();
//			throw new FinanMadridException("error.general","Al calcular CAT actualizado del contrato");
//		}
//	}
	
	/**
	 * Transforma tabla de amortizacion modo texto a un Arreglo tipo BigDecimal+
	 * 
	 * @param mensualidades
	 * @return
	 */
	private List<BigDecimal> convertirMensualidades(String mensualidades) {
		List<BigDecimal> mensualidadesList = new ArrayList<BigDecimal>();
		String[] mensualidadesArray = mensualidades.split("\\|");
		for (String mensualidad : mensualidadesArray) {
			if (StringUtils.isNotBlank(mensualidad)) {
				Double monto = Double.valueOf(mensualidad);
				if (monto != null && monto > 0) {
					mensualidadesList.add(new BigDecimal(monto));
				}
			}
		}
		return mensualidadesList;
	}
	
	/**
	 * 
	 * @param seguros
	 * @param lstMensualidades
	 * @return
	 * @throws FinanMadridException
	 */
	private double calcularCAT2015(SqlSeguros seguros, List<BigDecimal> lstMensualidades) throws FinanMadridException {
		log.debug("Calculando CAT mensual..."); 
		try {
			
			BigDecimal montoNegativo = new BigDecimal(seguros.getMontoFinanciado()).multiply(BigDecimal.ONE.negate());        
	        			
			BigDecimal plazo = new BigDecimal(lstMensualidades.size());
	
	        BigDecimal montoFinanciadoSAuto = BigDecimal.ZERO; // seguro de auto Financiado monto anual 
	        BigDecimal montoNoFinanciadoSAuto = BigDecimal.ZERO; // seguro de auto NO financiadomonto anual
	        
	        Long tipoPoliza = TIPO_POLIZA_MULTIANUAL;
	        if (seguros.getIdTipoPoliza() != null) {
	        	tipoPoliza = seguros.getIdTipoPoliza();
	        }
	        
	        BigDecimal factorPlazo = plazo.divide(MESES_POR_ANIO, 4, RoundingMode.HALF_EVEN);
	        if (TIPO_POLIZA_ANUAL.equals(tipoPoliza)) {
	        	factorPlazo = BigDecimal.ONE;
	        }
	        
	    	if (seguros.getSeguroAutoFinanciado() > 0) {
				montoFinanciadoSAuto = new BigDecimal(seguros.getSeguroAutoFinanciado()).divide(factorPlazo, 4, RoundingMode.HALF_EVEN);
			} else if (seguros.getSeguroAutoNoFinanciado() > 0) {
				montoNoFinanciadoSAuto = new BigDecimal(seguros.getSeguroAutoNoFinanciado()).divide(factorPlazo, 4, RoundingMode.HALF_EVEN); 
			}
	         
	        
	    	if(TIPO_POLIZA_MULTIANUAL.equals(tipoPoliza) &&  (BigDecimal.ZERO.compareTo(montoFinanciadoSAuto) < 0 || BigDecimal.ZERO.compareTo(montoNoFinanciadoSAuto) >= 0) && (seguros.getSeguroVidaFinanciado() > 0 || seguros.getSeguroVidaNoFinanciado() <= Double.valueOf(0.0) )) {
        		lstMensualidades.add(0, montoNegativo);
        		
        	} else {
        		
        		BigDecimal factor = calcularFactorProporcional(plazo, BigDecimal.ONE);
        		
        		if(BigDecimal.ZERO.compareTo(montoNoFinanciadoSAuto) < 0 ) {
        			montoNegativo = montoNegativo.add(montoNoFinanciadoSAuto.multiply(factor));
        		}
        		
        		if(seguros.getSeguroVidaNoFinanciado() > 0) {
        			montoNegativo = montoNegativo.add(new BigDecimal(seguros.getSeguroVidaNoFinanciado()).multiply(factor));
        		}
        		
        		lstMensualidades.add(0, montoNegativo);

        		int i = 0;        		
	    		for (BigDecimal mensualidad : lstMensualidades) {
						    			
	    			if (i > 1 && i%MESES_POR_ANIO.intValue() == 1) {
	    				
	    				factor = calcularFactorProporcional(plazo, new BigDecimal(i));	    				
	    				
	    				if(BigDecimal.ZERO.compareTo(montoFinanciadoSAuto) < 0) {
	    					mensualidad = mensualidad.add(montoFinanciadoSAuto.multiply(factor));
						} else if(BigDecimal.ZERO.compareTo(montoNoFinanciadoSAuto) < 0) {
							mensualidad = mensualidad.add(montoNoFinanciadoSAuto.multiply(factor));
						}

						if(seguros.getSeguroVidaNoFinanciado() > 0) { 
							mensualidad = mensualidad.add(new BigDecimal(seguros.getSeguroVidaNoFinanciado()).multiply(factor));
						}
	    				
	    				lstMensualidades.set(i, mensualidad);
					}
	    			i++;
				}
        	}
	    	
			double[] d = convertirColeccion(lstMensualidades);
			double tir = Irr.irr(d, -0.1d);
			double cat = Math.pow(1 + tir, MESES_POR_ANIO.doubleValue()) - 1;
			
			return cat;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al calcular CAT mensual");
		}
	}
	

	
	
	private BigDecimal calcularFactorProporcional(BigDecimal plazo, BigDecimal mes) {
		
		BigDecimal factor = BigDecimal.ONE;
		if(plazo.subtract(mes.subtract(BigDecimal.ONE)).compareTo(MESES_POR_ANIO) < 0) {
			factor = plazo.subtract(mes.subtract(BigDecimal.ONE)).divide(MESES_POR_ANIO, 4, RoundingMode.HALF_EVEN);
		}
		return factor;
	}
	
	
	
	private double[] convertirColeccion(List<BigDecimal> mensualidadList) {
		
		double[] mensualidadArray = new double[mensualidadList.size()];
		int i = 0;
		for (BigDecimal mensualidad : mensualidadList) {
			mensualidadArray[i++] = mensualidad.doubleValue();
		}
		return mensualidadArray;
	}
	
	
	private Double getMontoFinanciado(Long idCot,Long anualidadesAdelantadas,Double vidaTemp,Double autoTemp,Long plazo){
		
		Double montoFinanciadoCompleto = 0.0;
		List<ResidenciaMovtosCotizacion> movtosCotCompleto = (List<ResidenciaMovtosCotizacion>) findByProperty("id.cotizaciones.idCotizacion", idCot, ResidenciaMovtosCotizacion.class);
		
		if(movtosCotCompleto.size() != 0){
			for (ResidenciaMovtosCotizacion residenciaMovtosCotizacion : movtosCotCompleto) {
				if(residenciaMovtosCotizacion.getId().getCatOpcionesAccesorios().getIdOpcionAccesorio().equals(1L)
					&& residenciaMovtosCotizacion.getCatFormaLiquidacion().getIdFormaLiquidacion().equals(1L)){
					montoFinanciadoCompleto += residenciaMovtosCotizacion.getMonto(); 
				}else if(residenciaMovtosCotizacion.getId().getCatOpcionesAccesorios().getIdOpcionAccesorio().equals(2L)
					&& residenciaMovtosCotizacion.getCatFormaLiquidacion().getIdFormaLiquidacion().equals(1L)){
						if(anualidadesAdelantadas != null) {
							montoFinanciadoCompleto += vidaTemp;
						}else {
							montoFinanciadoCompleto += residenciaMovtosCotizacion.getMonto();
						}
						
				}else if(residenciaMovtosCotizacion.getId().getCatOpcionesAccesorios().getIdOpcionAccesorio().equals(3L)
					&& residenciaMovtosCotizacion.getCatFormaLiquidacion().getIdFormaLiquidacion().equals(1L)){
					if(anualidadesAdelantadas != null) {
						montoFinanciadoCompleto += autoTemp/1.16;
					}else {
						montoFinanciadoCompleto += residenciaMovtosCotizacion.getMonto()/1.16;
					}
						
				}else if(residenciaMovtosCotizacion.getId().getCatOpcionesAccesorios().getIdOpcionAccesorio().equals(4L)
					&& residenciaMovtosCotizacion.getCatFormaLiquidacion().getIdFormaLiquidacion().equals(1L)){
					montoFinanciadoCompleto += residenciaMovtosCotizacion.getMonto()/1.16;
				}else if(residenciaMovtosCotizacion.getId().getCatOpcionesAccesorios().getIdOpcionAccesorio().equals(5L)
					&& residenciaMovtosCotizacion.getCatFormaLiquidacion().getIdFormaLiquidacion().equals(1L)){
					montoFinanciadoCompleto += residenciaMovtosCotizacion.getMonto()/1.16;
				}else if(residenciaMovtosCotizacion.getId().getCatOpcionesAccesorios().getIdOpcionAccesorio().equals(6L)
					&& residenciaMovtosCotizacion.getCatFormaLiquidacion().getIdFormaLiquidacion().equals(1L)){
					montoFinanciadoCompleto += residenciaMovtosCotizacion.getMonto()/1.16;
				}else if(residenciaMovtosCotizacion.getId().getCatOpcionesAccesorios().getIdOpcionAccesorio().equals(7L)
					&& residenciaMovtosCotizacion.getCatFormaLiquidacion().getIdFormaLiquidacion().equals(1L)){
						montoFinanciadoCompleto += residenciaMovtosCotizacion.getMonto()/1.16;
				}else if(residenciaMovtosCotizacion.getId().getCatOpcionesAccesorios().getIdOpcionAccesorio().equals(8L)
					&& residenciaMovtosCotizacion.getCatFormaLiquidacion().getIdFormaLiquidacion().equals(1L)){
					montoFinanciadoCompleto += residenciaMovtosCotizacion.getMonto()/1.16;
				}else if(residenciaMovtosCotizacion.getId().getCatOpcionesAccesorios().getIdOpcionAccesorio().equals(9L)
					&& residenciaMovtosCotizacion.getCatFormaLiquidacion().getIdFormaLiquidacion().equals(1L)){
					montoFinanciadoCompleto += residenciaMovtosCotizacion.getMonto()/1.16;
				}else if(residenciaMovtosCotizacion.getId().getCatOpcionesAccesorios().getIdOpcionAccesorio().equals(10L)
						&& residenciaMovtosCotizacion.getCatFormaLiquidacion().getIdFormaLiquidacion().equals(1L)){
						montoFinanciadoCompleto += residenciaMovtosCotizacion.getMonto()/1.16;
				}else if(residenciaMovtosCotizacion.getId().getCatOpcionesAccesorios().getIdOpcionAccesorio().equals(11L)
						&& residenciaMovtosCotizacion.getCatFormaLiquidacion().getIdFormaLiquidacion().equals(1L)){
						montoFinanciadoCompleto += residenciaMovtosCotizacion.getMonto()/1.16;
				}else if(residenciaMovtosCotizacion.getId().getCatOpcionesAccesorios().getIdOpcionAccesorio().equals(12L)
						&& residenciaMovtosCotizacion.getCatFormaLiquidacion().getIdFormaLiquidacion().equals(1L)){
						montoFinanciadoCompleto += residenciaMovtosCotizacion.getMonto()/1.16;
				}else if(residenciaMovtosCotizacion.getId().getCatOpcionesAccesorios().getIdOpcionAccesorio().equals(13L)
						&& residenciaMovtosCotizacion.getCatFormaLiquidacion().getIdFormaLiquidacion().equals(1L)){
						montoFinanciadoCompleto += residenciaMovtosCotizacion.getMonto()/1.16;
				}else if(residenciaMovtosCotizacion.getId().getCatOpcionesAccesorios().getIdOpcionAccesorio().equals(14L)
						&& residenciaMovtosCotizacion.getCatFormaLiquidacion().getIdFormaLiquidacion().equals(1L)){
					if(anualidadesAdelantadas != null) {
								
						Double funerarioTemp =residenciaMovtosCotizacion.getMonto()/(anualidadesAdelantadas + 1);
						Double importeFunerario = (funerarioTemp)*((plazo/12L));
						montoFinanciadoCompleto += importeFunerario/1.16;
					}else {
						montoFinanciadoCompleto += residenciaMovtosCotizacion.getMonto()/1.16;
					}
						
				}else if(residenciaMovtosCotizacion.getId().getCatOpcionesAccesorios().getIdOpcionAccesorio().equals(15L)
						&& residenciaMovtosCotizacion.getCatFormaLiquidacion().getIdFormaLiquidacion().equals(1L)){
						montoFinanciadoCompleto += residenciaMovtosCotizacion.getMonto()/1.16;
				}
				
				System.out.println("Accesorio: "+residenciaMovtosCotizacion.getId().getCatOpcionesAccesorios().getCatAccesoriosFinanciados().getDescripcion() +": "+residenciaMovtosCotizacion.getMonto()+" sin IVA: "+residenciaMovtosCotizacion.getMonto()/1.16);
			}
		}			
		
		DecimalFormat dfc = new DecimalFormat("####0.00");
		montoFinanciadoCompleto = Double.valueOf(dfc.format(montoFinanciadoCompleto));			
		
		return montoFinanciadoCompleto;
		
	}
	
	public void setAmortizacionManejador(AmortizacionService amortizacionManejador) {
		this.amortizacionManejador = amortizacionManejador;
	}

	public void setAmortizacionDetalleManejador(AmortizacionDetalleService amortizacionDetalleManejador) {
		this.amortizacionDetalleManejador = amortizacionDetalleManejador;
	}

	public void setSegurosManejador(SegurosService segurosManejador) {
		this.segurosManejador = segurosManejador;
	}

	public void setConsultaDetalleOperacionManejador(ConsultaDetalleOperacionService consultaDetalleOperacionManejador) {
		this.consultaDetalleOperacionManejador = consultaDetalleOperacionManejador;
	}

}
