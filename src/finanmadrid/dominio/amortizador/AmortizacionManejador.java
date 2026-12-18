package finanmadrid.dominio.amortizador;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.comun.dominio.contabilidad.ImpuestosService;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.CobrosConstantes.TipoAmortizacion;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.apertura.cotizador.CotizacionesService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.filters.HqlFilter;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.cobros.ReduccionCuotaMasRecienteHqlFilter;
import finanmadrid.persistencia.pojo.Amortizaciones;
import finanmadrid.persistencia.pojo.AmortizacionesId;
import finanmadrid.persistencia.pojo.CatStatusRecibo;
import finanmadrid.persistencia.pojo.CatTiposAmortizacion;
import finanmadrid.persistencia.pojo.Cotizaciones;
import finanmadrid.persistencia.pojo.FmatFtLdAutoControl;
import finanmadrid.persistencia.pojo.FmatFtPanelControl;
import finanmadrid.persistencia.pojo.FmatFtRelReestructurados;
import finanmadrid.persistencia.pojo.FmatfTAmortizacionesDetalle;
import finanmadrid.persistencia.pojo.FmatfTBitAmortizaModifica;
import finanmadrid.persistencia.pojo.FmatfTContingenciaDetalle;
import finanmadrid.persistencia.pojo.FmatfTRelCarenciaTarifa;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.VariantesExtra;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;
import finanmadrid.persistencia.pojo.amortizacion.SqlPlazos;
import finanmadrid.persistencia.pojo.seguros.FmatfTRelAmortizaSeguro;
import finanmadrid.persistencia.pojo.tarifas.CatTarifas;
import finanmadrid.persistencia.servicios.FilterService;
import hildebrando.framework.util.FechaUtil;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class AmortizacionManejador extends SiafaManejador implements AmortizacionService {
	private static Log log = LogFactory.getLog(AmortizacionManejador.class);
	
	private static final BigDecimal DIAS_TASA = new BigDecimal(30);
	protected final Integer PRESICION_DETALLE = 6;
	protected final Integer PRESICION_MONEDA = 2;
	
	protected FilterService filterService;
	protected ImpuestosService impuestosManejador;
	protected CotizacionesService cotizacionesManejador;
	protected ConsultasAmortizacionesService consultasAmortizacionesManejador;
	protected MensualidadService mensualidadManejador;
	protected InteresesService interesesManejador;
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.amortizador.AmortizacionService#construirTablaAmortizacion(finanmadrid.persistencia.pojo.Cotizaciones, java.util.Date)
	 */
	@Override
	
	public List<Amortizaciones> construirTablaAmortizacionSinIva(
			List<VariantesExtra> catExtra,
			Date fechaCotizacion, 
			Double montoFinanciado,
			String tipoPoliza, 
			Double importeSeguroVida, 
			Double importeSeguroAuto,
			boolean seguroExternoActivo, 
			boolean seguroGratisActivo, 
			boolean seguroContadoActivo,
			Double montoSubsecuente,
			int plazo,
			Double tasaBase,
			Double IVA,
			Double comisionApertura
			) throws FinanMadridException {
		log.debug("Generando tabla de amortizacion nuevo CAT...");
		try {
//			System.out.println("fechaCotizacion:" +fechaCotizacion);
//			System.out.println("montoFinanciado:" +montoFinanciado); 
//			System.out.println("tipoPoliza:"+ tipoPoliza);
//			System.out.println("importeSeguroVida:"+importeSeguroVida); 
//			System.out.println("importeSeguroAuto:"+importeSeguroAuto);
//			System.out.println("seguroExternoActivo:"+seguroExternoActivo); 
//			System.out.println("seguroGratisActivo:"+seguroGratisActivo); 
//			System.out.println("seguroContadoActivo:"+seguroContadoActivo);
			
			AmortizadorManejador manage = new AmortizadorManejador();
			List<Amortizaciones> amortizacionesList = manage.mkAmortiza(catExtra, 
					montoFinanciado,
					fechaCotizacion,
					tipoPoliza,
					importeSeguroVida,
					importeSeguroAuto,
					seguroExternoActivo,
					seguroGratisActivo,
					seguroContadoActivo,
					montoSubsecuente,
					plazo,
					tasaBase,
					IVA,
					comisionApertura
					);
			
			return amortizacionesList;
		} catch (FinanMadridException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al generar tabla de amortizacions nuevo CAT");
		}
	}

	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.amortizador.AmortizacionService#guardarTablaAmortizacion(java.lang.Long, java.lang.Long, java.util.Date, java.lang.Double, java.lang.Double)
	 */
	@Override
	public void guardarTablaAmortizacion(Long idOper, Long numeroRecibo, Date fechaInicio, Double importeFinanciado, Double mensualidad) throws FinanMadridException {
		try {
			
			List<Amortizaciones> recibosList = generarTablaAmortizacion(idOper, numeroRecibo, fechaInicio, importeFinanciado, mensualidad);
			for (Amortizaciones amortizaciones : recibosList) {
				insertar(amortizaciones);
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "al guardar tabla de amortización.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.amortizador.AmortizacionService#guardarTablaAmortizacion(java.lang.Long, java.lang.Long, java.util.Date, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double)
	 */
	@Override
	public void guardarTablaAmortizacion(Long idOper, Long numeroRecibo, Date fechaInicio, Double importeFinanciado, Double mensualidad, Double tasaAnual, Double tasaIva) throws FinanMadridException {
		try {
			Map<Date,Double> extraordinarios = consultasAmortizacionesManejador.obtenerPagosExtraordinadios(idOper, fechaInicio);
			List<Amortizaciones> recibosList = generarTablaAmortizacion(idOper, numeroRecibo, fechaInicio, mensualidad, tasaAnual, tasaIva, importeFinanciado, extraordinarios);
			for (Amortizaciones amortizaciones : recibosList) {
				insertar(amortizaciones);
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "al guardar tabla de amortización.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.amortizador.AmortizacionService#generarTablaAmortizacion(java.lang.Long, java.lang.Long, java.util.Date, java.lang.Double, java.lang.Double)
	 */
	@Override
	public List<Amortizaciones> generarTablaAmortizacion(Long idOper, Long numeroRecibo, Date fechaInicio, Double importeFinanciado, Double mensualidad) throws FinanMadridException {
		log.debug("Generando tabla de amortización...");
		try {
			Double tasa = cotizacionesManejador.consultaTasaBaseInteres(idOper);
			Double tasaIva = impuestosManejador.obtenerIvaAcreditable(idOper, fechaInicio);
			Map<Date,Double> extraordinarios = consultasAmortizacionesManejador.obtenerPagosExtraordinadios(idOper, fechaInicio);
			
			return generarTablaAmortizacion(idOper, numeroRecibo, fechaInicio, mensualidad, tasa/100, tasaIva, importeFinanciado, extraordinarios);
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "al generar tabla de amortización.");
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
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.amortizador.AmortizacionService#generarTablaAmortizacion(java.lang.Long, java.lang.Long, java.util.Date, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double)
	 */
	//@SuppressWarnings("unchecked")
	@Override
	public List<Amortizaciones> generarTablaAmortizacion(Long idOper, Long numeroRecibo, Date fechaInicio, 
			Double mensualidad, Double tasaAnual, Double tasaIva, 
			Double importeFinanciado, Map<Date,Double> extraordinarios) throws FinanMadridException {
		log.debug("Generando tabla de amortización...");
		try {

			mensualidad=Parser.round2(mensualidad);
			
			Operaciones operaciones = (Operaciones) findUniqueByProperties(Operaciones.class, "idOper = ? ",idOper);
			FmatFtRelReestructurados fmatFtRelReestructurados = (FmatFtRelReestructurados) 
			findUniqueByProperties(FmatFtRelReestructurados.class, "prospectoOperaciones.idProsOper = ? ",operaciones.getProspectoOperaciones().getIdProsOper());
			
			FmatFtPanelControl fmatFtPanelControl = (FmatFtPanelControl) findUniqueByProperties(FmatFtPanelControl.class, "prospectoOperaciones.idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());
			FmatFtLdAutoControl fmatFtLdAutoControl = (FmatFtLdAutoControl) findUniqueByProperties(FmatFtLdAutoControl.class, "prospectoOperaciones.idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());

			Date fechaFin = null;

			Double tasaAnualInteres = tasaAnual;
			
			if(fmatFtRelReestructurados!= null || fmatFtPanelControl != null || fmatFtLdAutoControl != null){
			
			}else{
				fechaInicio = recorrrerFechasContingencia(idOper, fechaInicio);
				fechaInicio = recorrrerFechasCarencia(idOper, fechaInicio);

			}    
			
			if(fmatFtRelReestructurados!= null || fmatFtPanelControl != null || fmatFtLdAutoControl != null){  
				fechaFin = mensualidadManejador.obtenerFechaFinReestructura(fechaInicio);
			}else{  
				fechaFin = mensualidadManejador.obtenerFechaFin(fechaInicio);
			}    
			
			List<Amortizaciones> recibosPendientesList = new ArrayList<Amortizaciones>();
			Amortizaciones ultimoRecibo = null;
			
			Double insoluto = importeFinanciado;
			Double mensualidadCalc=0.0;
			int i = 0;
			System.out.println("Recibo\tinsoluto\tamortiza\tinteres\tiva:\tmensualidad");
			while(Parser.redondear(insoluto,PRESICION_MONEDA) > 0) {
									
				//crear bean que tenga fecha y recibo 
				//el recibo nos dices cuantas vueltas se le dan al intres para ser acumulado en uno solo
				Double interes = interesesManejador.calcularInteres(tasaAnualInteres, insoluto, DIAS_TASA.doubleValue());
				
				Double iva = interes * tasaIva;
				Double capital = mensualidad - interes - iva;// - comision - ivaComision;
				
				
				
				Double extra = obtenerExtraOrdinario(fechaFin, extraordinarios);
				
				if (i == 0) {
					
					extra = Parser.round2(extra);
					capital = Parser.round2(capital);

					interes = interesesManejador.ajusteInteres(fechaInicio, fechaFin, tasaAnualInteres, insoluto);
					interes = Parser.round2(interes);
					
					iva = interes * tasaIva;
					iva = Parser.round2(iva);
				} 
				
				Amortizaciones	recibo = new Amortizaciones(numeroRecibo + i, idOper);
				
				recibo.setFechaInicio(fechaInicio);
				recibo.setFechaFin(fechaFin);
				recibo.setInsoluto(Parser.redondear(insoluto,PRESICION_DETALLE));
				recibo.setAmortizacion(Parser.redondear(capital,PRESICION_DETALLE));
				recibo.setExtra(Parser.redondear(extra,PRESICION_DETALLE));
				
				recibo.setInteres(Parser.redondear(interes,PRESICION_DETALLE));
				recibo.setIva(Parser.redondear(iva,PRESICION_DETALLE));
				
				recibo.setProvision(SiafaConstantes.NO_ACTIVO);
				recibo.setCatStatusRecibo(new CatStatusRecibo(0L));
				recibo.setCatTiposAmortizacion(new CatTiposAmortizacion(1L));
				
				//Ajustar en capital redondeo por imprec
				Double capitalD = mensualidad - (recibo.getAmortizacion() + recibo.getInteres() + recibo.getIva());// + ((interes+iva)>0.0?(comision+ivaComision):0.0));
				if (Math.abs(capitalD) > 0 && i > 0) {
					recibo.setAmortizacion(recibo.getAmortizacion() + capitalD);
				} 
				
				recibosPendientesList.add(recibo);
				mensualidadCalc =recibo.getAmortizacion()+recibo.getInteres()+recibo.getIva()+ recibo.getExtra();
				System.out.println("Recibo: "+recibo.getNumeroRecibo()+" Insoluto: "+recibo.getInsoluto()+" Amortiza: "+recibo.getAmortizacion()+" Interes: "+recibo.getInteres()+" Iva: "+recibo.getIva()+" Extra: "+recibo.getExtra()+" Mensu: "+mensualidadCalc);
				ultimoRecibo = recibo;
				
				insoluto = insoluto - (capital + extra);
				
				
				fechaInicio = FechaUtil.sumarDias(fechaFin, 1);
				
				if(fmatFtRelReestructurados!= null || fmatFtPanelControl != null || fmatFtLdAutoControl != null){  
					
				}else{  
					fechaInicio = recorrrerFechasContingencia(idOper, fechaInicio);
					fechaInicio = recorrrerFechasCarencia(idOper, fechaInicio);
				}   
				
				fechaFin = FechaUtil.ultimoDiaMes(fechaInicio);
				i++;
				
			}
			
			//Ajuste por redondeo en el ultimo recibo
			ultimoRecibo.setAmortizacion(Parser.redondear(ultimoRecibo.getInsoluto(),PRESICION_DETALLE));
			
			mensualidadCalc =ultimoRecibo.getAmortizacion()+ultimoRecibo.getInteres()+ultimoRecibo.getIva()+ ultimoRecibo.getExtra();
			System.out.println("DATO\t"+ultimoRecibo.getNumeroRecibo()+"\t"+ultimoRecibo.getInsoluto()+"\t"+ultimoRecibo.getAmortizacion()+"\t"+ultimoRecibo.getInteres()+"\t"+ultimoRecibo.getIva()+"\t"+mensualidadCalc);
			
			recibosPendientesList.set(recibosPendientesList.indexOf(ultimoRecibo), ultimoRecibo);
			return recibosPendientesList;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "al generar tabla de amortización.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.amortizador.AmortizacionService#generarTablaAmortizacionDoceMeses(java.lang.Long, java.lang.Long, java.util.Date, java.lang.Double, java.lang.Double, java.lang.Double, java.lang.Double, java.util.Map)
	 */
	@Override
	public List<Amortizaciones> generarTablaAmortizacionDoceMeses(Long idOper, Long numeroRecibo, Date fechaInicio, 
			Double mensualidad, Double tasaAnual, Double tasaIva, 
			Double importeFinanciado, Map<Date,Double> extraordinarios) throws FinanMadridException {
		log.debug("Generando tabla de amortización...");
		try {

			mensualidad=Parser.round2(mensualidad);
			
			Operaciones operaciones = (Operaciones) findUniqueByProperties(Operaciones.class, "idOper = ? ",idOper);
			FmatFtRelReestructurados fmatFtRelReestructurados = (FmatFtRelReestructurados) 
			findUniqueByProperties(FmatFtRelReestructurados.class, "prospectoOperaciones.idProsOper = ? ",operaciones.getProspectoOperaciones().getIdProsOper());
			Date fechaFin = null;

			Double tasaAnualInteres = tasaAnual;
			
			if(fmatFtRelReestructurados!= null){  
			
			}else{  
				fechaInicio = recorrrerFechasContingencia(idOper, fechaInicio);
				fechaInicio = recorrrerFechasCarencia(idOper, fechaInicio);

			}    
			
			if(fmatFtRelReestructurados!= null){  
				fechaFin = mensualidadManejador.obtenerFechaFinReestructura(fechaInicio);
			}else{  
				fechaFin = mensualidadManejador.obtenerFechaFin(fechaInicio);
			}    
			
			List<Amortizaciones> recibosPendientesList = new ArrayList<Amortizaciones>();
			Amortizaciones ultimoRecibo = null;
			
			Double insoluto = importeFinanciado;
			Double mensualidadCalc=0.0;
			int i = 0;
			System.out.println("Recibo\tinsoluto\tamortiza\tinteres\tiva:\tmensualidad");
			while(Parser.redondear(insoluto,PRESICION_MONEDA) > 0) {
									
				//crear bean que tenga fecha y recibo 
				//el recibo nos dices cuantas vueltas se le dan al intres para ser acumulado en uno solo
				Double interes = interesesManejador.calcularInteres(tasaAnualInteres, insoluto, DIAS_TASA.doubleValue());
				
				Double iva = interes * tasaIva;
				Double capital = mensualidad - interes - iva;// - comision - ivaComision;
				
				
				
				Double extra = obtenerExtraOrdinario(fechaFin, extraordinarios);
				
//				if (i == 0) {
//					
//					extra = Parser.round2(extra);
//					capital = Parser.round2(capital);
//
//					interes = interesesManejador.ajusteInteres(fechaInicio, fechaFin, tasaAnualInteres, insoluto);
//					interes = Parser.round2(interes);
//					
//					iva = interes * tasaIva;
//					iva = Parser.round2(iva);
//				} 
				
				Amortizaciones	recibo = new Amortizaciones(numeroRecibo + i, idOper);
				
				recibo.setFechaInicio(null);
				recibo.setFechaFin(null);
				recibo.setInsoluto(Parser.redondear(insoluto,PRESICION_DETALLE));
				recibo.setAmortizacion(Parser.redondear(capital,PRESICION_DETALLE));
				recibo.setExtra(Parser.redondear(extra,PRESICION_DETALLE));
				
				recibo.setInteres(Parser.redondear(interes,PRESICION_DETALLE));
				recibo.setIva(Parser.redondear(iva,PRESICION_DETALLE));
				
				recibo.setProvision(SiafaConstantes.NO_ACTIVO);
				recibo.setCatStatusRecibo(new CatStatusRecibo(0L));
				recibo.setCatTiposAmortizacion(new CatTiposAmortizacion(1L));
				
				//Ajustar en capital redondeo por imprec
				Double capitalD = mensualidad - (recibo.getAmortizacion() + recibo.getInteres() + recibo.getIva());// + ((interes+iva)>0.0?(comision+ivaComision):0.0));
				if (Math.abs(capitalD) > 0 && i > 0) {
					recibo.setAmortizacion(recibo.getAmortizacion() + capitalD);
				} 
				
				recibosPendientesList.add(recibo);
				mensualidadCalc =recibo.getAmortizacion()+recibo.getInteres()+recibo.getIva()+ recibo.getExtra();
				System.out.println("DATO\t"+recibo.getNumeroRecibo()+"\t"+recibo.getInsoluto()+"\t"+recibo.getAmortizacion()+"\t"+recibo.getInteres()+"\t"+recibo.getIva()+"\t"+mensualidadCalc);
				ultimoRecibo = recibo;
				
				insoluto = insoluto - (capital + extra);
				
				
				fechaInicio = FechaUtil.sumarDias(fechaFin, 1);
				
				if(fmatFtRelReestructurados!= null){  
					
				}else{  
					fechaInicio = recorrrerFechasContingencia(idOper, fechaInicio);
					fechaInicio = recorrrerFechasCarencia(idOper, fechaInicio);
				}   
				
				fechaFin = FechaUtil.ultimoDiaMes(fechaInicio);
				i++;
				
			}
			
			//Ajuste por redondeo en el ultimo recibo
			ultimoRecibo.setAmortizacion(Parser.redondear(ultimoRecibo.getInsoluto(),PRESICION_DETALLE));
			
			mensualidadCalc =ultimoRecibo.getAmortizacion()+ultimoRecibo.getInteres()+ultimoRecibo.getIva()+ ultimoRecibo.getExtra();
			System.out.println("DATO\t"+ultimoRecibo.getNumeroRecibo()+"\t"+ultimoRecibo.getInsoluto()+"\t"+ultimoRecibo.getAmortizacion()+"\t"+ultimoRecibo.getInteres()+"\t"+ultimoRecibo.getIva()+"\t"+mensualidadCalc);
			
			recibosPendientesList.set(recibosPendientesList.indexOf(ultimoRecibo), ultimoRecibo);
			return recibosPendientesList;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "generarTablaAmortizacionDoceMeses.");
		}
	}
	
	
	
	
	public Double calculaInteresRecibo1( Double tasaAnualInteres, Double tasaIva,Double insoluto,boolean parcial,Date fechaInicio, Date fechaFin  ){
		Double interes =0.0;
		try {
			if (parcial) {
				

				interes = interesesManejador.ajusteInteres(fechaInicio, fechaFin, tasaAnualInteres, insoluto);
				interes = Parser.round2(interes);
				
			} else{
				interes= interesesManejador.calcularInteres(tasaAnualInteres, insoluto, DIAS_TASA.doubleValue());
			}
		} catch (FinanMadridException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (ValidationException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return interes;  
	}
	public Double calculaComisionCarencia (int intPlazoCarencia, Double tasaInt, Double tasaIva,Double insoluto,Date fechaInicio, Date fechaFin ){
		Double comisionIntPrimerRecibo  = this.calculaInteresRecibo1(tasaInt, tasaIva, insoluto, true, fechaInicio, fechaFin);
		System.out.println("Interes primer recibo: " +comisionIntPrimerRecibo);
		Double comision =0.0;
		
		comision = this.calculaInteresRecibo1(tasaInt, tasaIva, insoluto, false, fechaInicio, fechaFin);
		System.out.println("Interes mensualidad : " +comision );
		
		if(intPlazoCarencia!=0)
			intPlazoCarencia=intPlazoCarencia-1;
				
		comision =comisionIntPrimerRecibo+(comision*intPlazoCarencia);
		System.out.println("Comision total : " +comision );
		return comision;
	}
	
	protected Double obtenerExtraOrdinario(Date fechaRecibo, Map<Date,Double> extraordinariosMap) throws FinanMadridException {
		try {
			Double monto = 0.0;
			for (Date fechaExtra : extraordinariosMap.keySet()) {
				if(FechaUtil.compararMesYAnio(fechaRecibo, fechaExtra)) {
					monto = extraordinariosMap.get(fechaExtra);
					break;
				}
			}
			return monto;
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al obtener pago extraordinario");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.amortizador.AmortizacionService#obtenerMensualidadActual(java.lang.Long)
	 */
	@Override
	public Double obtenerMensualidadActual(Long idOper) throws FinanMadridException,ValidationException {
		log.debug("Obteniendo mensualidad...");
		try {
			Double mensualidad = null;
			
			//List<FmatfTBitAmortizaModifica> lstBitacora = (List<FmatfTBitAmortizaModifica>) findByWhere("amortizaciones.id.operaciones.idOper = " +idOper+" and amortizaciones.id.numeroRecibo = " +recibo+" order by idBitacora desc", FmatfTBitAmortizaModifica.class);
			Integer numBitacora = (Integer) findUniqueByProperties(FmatfTBitAmortizaModifica.class, UniqueOperation.max("idBitacora"), "amortizaciones.id.operaciones.idOper = ? ", idOper);
			if (numBitacora != null) {
				//TODO Verificar casos de bitacora
				FmatfTBitAmortizaModifica bitacora = (FmatfTBitAmortizaModifica) findUniqueByProperty("idBitacora", numBitacora, FmatfTBitAmortizaModifica.class);
				//List<FmatfTBitAmortizaModifica> lstBitacora = (List<FmatfTBitAmortizaModifica>) findByWhere("amortizaciones.id.operaciones.idOper = " +idOper+" and amortizaciones.id.numeroRecibo = " +recibo+" order by idBitacora desc", FmatfTBitAmortizaModifica.class);
				//FmatfTBitAmortizaModifica bitacora = lstBitacora.get(0);
				//FmatfTBitAmortizaModifica bitacora = (FmatfTBitAmortizaModifica) findUniqueByProperties(FmatfTBitAmortizaModifica.class, "amortizaciones.id.operaciones.idOper = ? and amortizaciones.id.numeroRecibo = ?", idOper,numBitacora );
				if (bitacora.getMensualidad() != null) {
					mensualidad = bitacora.getMensualidad().doubleValue();
				} else if (bitacora.getMensualidadAnt() != null) {
					mensualidad = bitacora.getMensualidadAnt().doubleValue();
				} else {
					throw new ValidationException("error.validacion","la bitacora de cambios en tabla tiene datos inconsistes en el recibo "+numBitacora);
				}
				mensualidad = bitacora.getMensualidad().doubleValue();
			} else {
				HqlFilter filter = new ReduccionCuotaMasRecienteHqlFilter(idOper);
				filter.setUniqueOperation(UniqueOperation.single());
				Long numReciboCuota = (Long) filterService.getUniqueResultByHqlFilter(filter);
				
				Long numIncremento = (Long) findUniqueByProperties(FmatfTRelAmortizaSeguro.class, UniqueOperation.max("id.numeroRecibo"), "id.idOper = ? ", idOper);			
	
				if (numReciboCuota == null && numIncremento == null) {
					mensualidad = (Double) findUniqueByProperty(UniqueOperation.sum("mensualidad"), "idOper", idOper, Operaciones.class);
				} else {
					if (numReciboCuota == null) {
						numReciboCuota = 0L;
					}
					
					if (numIncremento == null) {
						numIncremento = 0L;
					}
				
					if (numReciboCuota < numIncremento) {
						numReciboCuota = numIncremento;
					}
					
					Long numReciboMensualidad = (Long) findUniqueByProperties(Amortizaciones.class, UniqueOperation.min("id.numeroRecibo"), "id.operaciones.idOper = ? and interes > 0 and id.numeroRecibo > ? ", idOper,numReciboCuota+1);				
					
					Amortizaciones recibo = (Amortizaciones) findById(new AmortizacionesId(numReciboMensualidad,idOper), Amortizaciones.class);
					
					if (recibo == null) {
						recibo = (Amortizaciones) findById(new AmortizacionesId(numReciboCuota+1,idOper), Amortizaciones.class);
					} 
					
					if (recibo == null) {
						Long ultimoRecibo = (Long) findUniqueByProperties( Amortizaciones.class, UniqueOperation.max("id.numeroRecibo"), "id.operaciones.idOper = ? and interes > 0", idOper);
						recibo = (Amortizaciones) findById(new AmortizacionesId(ultimoRecibo,idOper), Amortizaciones.class);
					}							
					
					if (recibo != null) {
						mensualidad = recibo.getAmortizacion() + recibo.getInteres() + recibo.getIva();
					} else {
						throw new ValidationException("error.validacion","no se puede obtener mensualidad debido a inconsistencias en la tabla de amortización");
					}
				}
			}
			//quitar mpm
//			return Math.rint(mensualidad);	
			return mensualidad;	
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "al obtener mensualidad.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.amortizador.AmortizacionService#obtenerPlazoActual(java.lang.Long, java.util.Date)
	 */
	@Override
	public Long obtenerPlazoActual(Long idOper, Date fecha) throws FinanMadridException,ValidationException {
		try {
			SqlPlazos plazos = consultasAmortizacionesManejador.consultarPlazos(idOper, fecha);
			return plazos.getPlazoRemanente();
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "al obtener plazo.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.amortizador.AmortizacionService#construirTablaAmortizacion(finanmadrid.persistencia.pojo.Cotizaciones, java.util.Date)
	 */
//	@Override
//	public List<Amortizaciones> construirTablaAmortizacion(Cotizaciones cotizacion, Date fechaCotizacion) throws FinanMadridException {
//		log.debug("Generando tabla de amortizacion...");
//		try {
//			Double montoFinanciado =  (Double) findUniqueByProperties(ResidenciaMovtosCotizacion.class,UniqueOperation.sum("monto"), "id.cotizaciones.idCotizacion = ? and catFormaLiquidacion.idFormaLiquidacion = ? ", cotizacion.getIdCotizacion(), 1l);
//			
//			AmortizadorManejador manage = new AmortizadorManejador();
//			List<Amortizaciones> amortizacionesList = manage.mkAmortiza(cotizacion, montoFinanciado,fechaCotizacion);
//			
//			return amortizacionesList;
//		} catch (FinanMadridException e) {
//			throw e;
//		} catch (Exception e) {
//			e.printStackTrace();
//			throw new FinanMadridException("error.general","Al generar tabla de amortizacions");
//		}
//	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.amortizador.AmortizacionService#construirTablaAmortizacion(finanmadrid.persistencia.pojo.Cotizaciones, java.util.Date)
	 */
	@Override
	public List<Amortizaciones> construirTablaAmortizacionSinIva(Cotizaciones cotizacion, Date fechaCotizacion, Double montoFinanciado,
			String tipoPoliza, Double importeSeguroVida, Double importeSeguroAuto,boolean seguroExternoActivo, 
			boolean seguroGratisActivo, boolean seguroContadoActivo,Double montoSubsecuente) throws FinanMadridException {
		log.debug("Generando tabla de amortizacion nuevo CAT...");
		try {
			
			AmortizadorManejador manage = new AmortizadorManejador();
			List<Amortizaciones> amortizacionesList = manage.mkAmortiza(cotizacion, montoFinanciado,fechaCotizacion,tipoPoliza,importeSeguroVida,importeSeguroAuto,seguroExternoActivo,seguroGratisActivo,seguroContadoActivo,montoSubsecuente);
			
			return amortizacionesList;
		} catch (FinanMadridException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al generar tabla de amortizacions nuevo CAT");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.amortizador.AmortizacionService#eliminarTablaDesde(java.lang.Long, java.lang.Long)
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void eliminarTablaDesde( final Long idOper, final Long recibo) throws FinanMadridException {	
		log.debug(idOper+":Eliminando tabla de amortizacion desde recibo "+recibo+"...");
		try {
			
			List<FmatfTAmortizacionesDetalle> amortizacionesDetalleList = (List<FmatfTAmortizacionesDetalle>) findByProperties(FmatfTAmortizacionesDetalle.class, "id.idOper = ? and id.numeroRecibo >= ? ", idOper,recibo);
			for (FmatfTAmortizacionesDetalle amortizacionDetalle : amortizacionesDetalleList) {
				eliminar(amortizacionDetalle);
			}
			
			List<Amortizaciones> amortizacionesList = (List<Amortizaciones>) findByProperties(Amortizaciones.class, "id.operaciones.idOper = ? and id.numeroRecibo >= ? ", idOper,recibo);
			for (Amortizaciones amortizaciones : amortizacionesList) {
				//System.out.println("Recibo: "+amortizaciones.getNumeroRecibo());
				eliminar(amortizaciones);
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new  FinanMadridException("error.general","Al eliminar recibos de tabla de amortizacion desde"); 
		}
	}
	
	public void eliminarBitacora(final Long idOper, final Long recibo) throws FinanMadridException {
		log.debug(idOper+":Eliminando bitacra de cambios de amortizacion en recibo "+recibo+"...");
		try {
			//TODO Cambiar forma de obtener Bitacora Amortiza Modifica
			//FmatfTBitAmortizaModifica bitacora = (FmatfTBitAmortizaModifica) findUniqueByProperties(FmatfTBitAmortizaModifica.class, "amortizaciones.id.operaciones.idOper = ? and amortizaciones.id.numeroRecibo = ? ", idOper,recibo);
			List<FmatfTBitAmortizaModifica> lstBitacora = (List<FmatfTBitAmortizaModifica>) findByWhere("amortizaciones.id.operaciones.idOper = " +idOper+" and amortizaciones.id.numeroRecibo = " +recibo+" order by idBitacora desc", FmatfTBitAmortizaModifica.class);
			FmatfTBitAmortizaModifica bitacora = lstBitacora.get(0);
			
			if (bitacora != null) {
				eliminar(bitacora);
			}
		} catch (Exception e) {
			log.error("Error al eliminar bitacora de cambios de tabla de amortizacion",e);
			throw new  FinanMadridException("error.general","Al eliminar bitacora de cambios de tabla de amortizacion");
		}
	}
	
	public void eliminarRelAmoSeg(final Long idOper, final Long recibo, final Long idPolizaSeguro) throws FinanMadridException {
		log.debug(idOper+":Eliminando rel amortiza seguro en recibo "+recibo+" y poliza "+idPolizaSeguro+" ...");
		try {

			List<FmatfTRelAmortizaSeguro> lstRelAmoSeg = (List<FmatfTRelAmortizaSeguro>) findByWhere("id.idOper = " +idOper+" and id.numeroRecibo = " +recibo+" and id.idPolizaSeguros = "+idPolizaSeguro+" order by id.idPolizaSeguros desc", FmatfTRelAmortizaSeguro.class);
			FmatfTRelAmortizaSeguro relAmoSeg = lstRelAmoSeg.get(0);
			
			if (relAmoSeg != null) {
				eliminar(relAmoSeg);
			}
		} catch (Exception e) {
			log.error("Error al eliminar rel amortiza seguro de tabla de amortizacion",e);
			throw new  FinanMadridException("error.general","Al eliminar rel amortiza seguro de tabla de amortizacion");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.amortizador.AmortizacionService#construirReciboReduccionCapital(java.lang.Long, java.lang.Long, java.util.Date, java.lang.Double)
	 */
	@Override
	public Amortizaciones construirReciboReduccionCapital(Long idOper, Long numeroRecibo, Double insoluto, Date fechaCobro, Double importePago) throws FinanMadridException {
		log.debug("Generando recibo de reduccion a capital...");
		try {
			
			Double insolutoR = Parser.redondear(insoluto);
			Double importePagoR  = Parser.redondear(importePago);
			
			Amortizaciones recibo = new Amortizaciones(new AmortizacionesId(numeroRecibo, idOper));
			
			recibo.setCatTiposAmortizacion(new CatTiposAmortizacion(TipoAmortizacion.ENTREGA_A_CUENTA.getId()));
			recibo.setFechaInicio(fechaCobro);
			recibo.setFechaFin(fechaCobro);
			recibo.setInsoluto(insolutoR);
			
			if (insolutoR < importePagoR) {
				recibo.setAmortizacion(insolutoR);
			} else {
				recibo.setAmortizacion(importePagoR);
			}
			recibo.setExtra(0.0);
			recibo.setInteres(0.0);
			recibo.setIva(0.0);
			
			return recibo;
		} catch (Exception e) {
			e.printStackTrace();
			throw new  FinanMadridException("error.general","Al generar recibo de reduccion a capital.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.amortizador.AmortizacionService#construirLiquidacion(java.lang.Long, java.lang.Long, java.util.Date, java.math.BigDecimal, java.math.BigDecimal)
	 */
	@Override
	public Amortizaciones construirLiquidacion(Long idOper, Long numeroRecibo, Double insoluto, Date fechaLiqudacion, Double tasa, Double tasaIva) throws FinanMadridException {
		log.debug("Generando recibo de liquidacion anticipada...");
		try {
			
			Amortizaciones recibo = new Amortizaciones(new AmortizacionesId(numeroRecibo, idOper));
			recibo.setCatTiposAmortizacion(new CatTiposAmortizacion(TipoAmortizacion.ENTREGA_A_CUENTA.getId()));
			recibo.setFechaInicio(fechaLiqudacion);
			recibo.setFechaFin(fechaLiqudacion);
			recibo.setInsoluto(Parser.redondear(insoluto));
			recibo.setExtra(0.0);
			recibo.setAmortizacion(Parser.redondear(insoluto));
			
			Double interes = interesesManejador.calcularInteres(tasa, recibo.getInsoluto(), fechaLiqudacion);
			recibo.setInteres(Parser.redondear(interes));
			
			Double iva = interes * tasaIva;
			recibo.setIva(Parser.redondear(iva));
			
			return recibo;
		} catch (Exception e) {
			e.printStackTrace();
			throw new  FinanMadridException("error.general","Al generar recibo de lioquidacion anticipada.");
		}
	}
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	public void setImpuestosManejador(ImpuestosService impuestosManejador) {
		this.impuestosManejador = impuestosManejador;
	}

	public void setCotizacionesManejador(CotizacionesService cotizacionesManejador) {
		this.cotizacionesManejador = cotizacionesManejador;
	}

	public void setConsultasAmortizacionesManejador(ConsultasAmortizacionesService consultasAmortizacionesManejador) {
		this.consultasAmortizacionesManejador = consultasAmortizacionesManejador;
	}

	public void setMensualidadManejador(MensualidadService mensualidadManejador) {
		this.mensualidadManejador = mensualidadManejador;
	}

	public void setInteresesManejador(InteresesService interesesManejador) {
		this.interesesManejador = interesesManejador;
	}

}
