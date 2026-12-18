package finanmadrid.dominio.operacionesFinanmadrid;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.commons.lang.time.DateUtils;

import finanmadrid.beans.amortizador.PagoBean;
import finanmadrid.comun.dominio.decora.AmortizaDeco;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.amortizador.AmortizacionService;
import finanmadrid.dominio.cat.CATGenerico;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.Amortizaciones;
import finanmadrid.persistencia.pojo.FmatfTBitComisionInteres;
import finanmadrid.persistencia.pojo.SqlAmortizaciones;
import finanmadrid.persistencia.pojo.SqlCotizacionSeguro;
import finanmadrid.persistencia.pojo.VariantesExtra;

public class CostoAnualTotalManejador extends SiafaManejador implements CostoAnualTotalService {
	private AmortizacionService amortizacionManejador;
	/**
	 * generar el cat de operaciones activas o cotizadas
	 * 		El monto Inicial (del Credito) se toma como Negativo
	 * 		Argumento a estimar Inicial (para Xb) es del 10%
	 * 		Argumento a estimar Inicial (para Xa) es del -10%, el mismo que Xb pero con signo negativo
	 * 		Comparamos si el TIR (xB) es el correcto, comparando si el Valor Presente Neto es = 0 "Cero" (o Casi Cero)
	 * 		Obtenemos el Porcentaje "%" de exactitud de la Suma de Mensualidades 
	 * 		reitera el cálculo hasta que el resultado obtenido tenga una exactitud de 0,00001%.
	 * 		Asingamos xB en un temporal
			Obtenemos por Interpolacion el siguiente valor para la CATxB
			Asingamos a xA y Ya , lo que tenia ante xB y Yb antes
			El monto Inicial (del Credito) se toma como Negativo
			Sacamos Yb otra vez
			Comparamos si el TIR (xB) es el correcto,
			Comparando si el Valor Presente Neto es = 0 "Cero" (o Casi Cero)
			Obtenemos el Porcentaje "%" de exactitud de la Suma de Mensualidades
			Si TIR no llega a un resultado después de 20 intentos, devuelve el valor de error 
			Aplicamos el redondeo y devolvemos el valor
	 * @param montoCredito
	 * @param lstVwTabla estructura de los pagos a la fecha operaciones vivas
	 * @param pagos estructura de los pagos operaciones cotizadas
	 * @return
	 */
	public double mkCat(double montoCredito, List <SqlAmortizaciones>lstVwTabla, List<PagoBean> pagos)
	{
		List<Double> lstMensualidades = new ArrayList<Double>();
		if(pagos != null)
			lstMensualidades = catPagos(pagos);
		else if(lstVwTabla != null)
			lstMensualidades = catAmortizacion(lstVwTabla);
		double montoYb = -1 * montoCredito;
		double montoYa = montoYb;
		double catXB = 0.1;  
		double catXA = -0.1; 		
		int intentos = 0;
		double sumaMensualidades = 0;
		for(int i = 0; i < lstMensualidades.size(); i++)
		{
			montoYb += lstMensualidades.get(i) / Math.pow(1.0 + catXB,((double)i + 1.0) / 12.0);
			sumaMensualidades += lstMensualidades.get(i); 
		}
		for(int i = 0; i < lstMensualidades.size(); i++)
			montoYa +=lstMensualidades.get(i) / Math.pow(1.0 + catXA,((double)i + 1.0) / 12.0); 

		int comparacion = Double.compare(Math.abs(montoYb),3.6E-8);
		
		double exactitud = Math.abs((montoCredito - sumaMensualidades) / montoCredito) * 100.0; 
		
		while(comparacion > 0 && intentos < 20 && exactitud > 0.00001)
		{	
			double xTemp = catXB;
			catXB = mkInterpolacion(catXA,montoYa,catXB,montoYb);
			catXA = xTemp;
			montoYa = montoYb;
			montoYb = -1 * montoCredito;
			sumaMensualidades = 0;
			for(int i = 0; i < lstMensualidades.size(); i++)
			{
				double mensualidad = lstMensualidades.get(i) / Math.pow(1.0 + catXB,((double)i + 1.0) / 12.0);
				montoYb += mensualidad;
				sumaMensualidades += mensualidad; 
			}
			comparacion = Double.compare(Math.abs(montoYb),3.6E-8);
			exactitud = Math.abs((montoCredito - sumaMensualidades) / montoCredito) * 100.0;
			intentos++;
		}
		return mkRedondeoCAT(catXB);
	}
	
	@Override
	public double mkCatOpGenerico(
			List<VariantesExtra> catExtra,
			Date fechaCotizacion, 
			String tipoPoliza, 
			Double importeSeguroVida, 
			Double importeSeguroAuto,
			Double importeSeguroExterno,
			boolean seguroExternoActivo, 
			boolean seguroGratisActivo, 
			boolean seguroContadoActivo,
			Double importeAsistFuneraria,
			Double montoSubsecuente,
			int plazo,
			Double montoFinanciadoCompleto,
			Double tasaBase,
			Double IVA,
			Double comisionApertura, Long anualidadesAdelantadas
			) throws FinanMadridException {
//		log.debug("Calculando CAT de la cotizacion...");
		try {
//			System.out.println("fechaCotizacion:" +fechaCotizacion);
//			System.out.println("tipoPoliza:"+tipoPoliza);
//			System.out.println("importeSeguroVida:"+importeSeguroVida);
//			System.out.println("importeSeguroAuto:"+importeSeguroAuto);
//			System.out.println("seguroExternoActivo:"+seguroExternoActivo);
//			System.out.println("seguroGratisActivo:"+seguroGratisActivo);
//			System.out.println("seguroContadoActivo:"+seguroContadoActivo);
//			System.out.println("importeAsistFuneraria:"+importeAsistFuneraria);
//			System.out.println("montoSubsecuente::"+montoSubsecuente );
			tasaBase = tasaBase*100;
//			System.out.println("tasaBase:"+tasaBase);
			
//			System.out.println("IVA:"+IVA);
//			System.out.println("comisionApertura:"+comisionApertura);
			
			Double importeVida = importeSeguroVida;
			Double importeAuto = importeSeguroAuto;
			
			if(anualidadesAdelantadas > SiafaConstantes.CERO_LONG) {
					Double vidaTemp =importeSeguroVida/(anualidadesAdelantadas + 1);
					Double autoTemp =importeSeguroAuto/(anualidadesAdelantadas + 1);
					
					importeVida = (vidaTemp)*((plazo/12L));
					importeAuto = (autoTemp)*((plazo/12L));
			}
			
			
			List<Amortizaciones> recibosSinIvaList = amortizacionManejador.construirTablaAmortizacionSinIva(
					catExtra,
					fechaCotizacion, 
					montoFinanciadoCompleto,
					tipoPoliza,
					importeVida,
					importeAuto,
					seguroExternoActivo,
					seguroGratisActivo,
					(seguroContadoActivo==false?true:false),
					montoSubsecuente,
					plazo,
					tasaBase,
					IVA,
					comisionApertura
					);
			List<BigDecimal> lstMensualidades = new ArrayList<BigDecimal>();;
			Date vencimientoRecibo1 = null;
			for (Amortizaciones recibo : recibosSinIvaList) {
				
				BigDecimal mensualidad = new BigDecimal(recibo.getAmortizacion() + recibo.getExtra() + recibo.getInteres());//+buscaComisionCarencia(reciboscomisionList, recibo.getNumeroRecibo().intValue()));
				lstMensualidades.add(mensualidad);	
				System.out.println("Saldo insoluto: "+recibo.getInsoluto() +" Amortizacion: "+recibo.getAmortizacion() +" Interes: "+recibo.getInteres()+" Mensualidad: "+mensualidad);
				if (Long.valueOf(1l).equals(recibo.getNumeroRecibo())) {
					vencimientoRecibo1 = DateUtils.addDays(recibo.getFechaFin(), 1);
				}
			}
						
			SqlCotizacionSeguro sqlCotizacionSeguroAuto = new SqlCotizacionSeguro();
			SqlCotizacionSeguro sqlCotizacionSeguroVida = new SqlCotizacionSeguro();
			List<SqlCotizacionSeguro> segurosList = new ArrayList<SqlCotizacionSeguro>();
			
			
//			1-Tipo seguro
			sqlCotizacionSeguroAuto.setTipoSeguro(1L);
			sqlCotizacionSeguroVida.setTipoSeguro(2L);

			
			//			2-Forma de pago
			if(!seguroContadoActivo) {
				sqlCotizacionSeguroAuto.setIdFormaPago(2L);
			}else {
				sqlCotizacionSeguroAuto.setIdFormaPago(1L);
			}
			sqlCotizacionSeguroVida.setIdFormaPago(1L);
			
			
			//3-PROPIETARIO
			if(seguroExternoActivo) {
				sqlCotizacionSeguroAuto.setIdPropietarioSeg(2L);	
				
			}else {
				sqlCotizacionSeguroAuto.setIdPropietarioSeg(1L);
				importeAuto = importeSeguroExterno;
			}
			
//			sqlCotizacionSeguroVida.setIdPropietarioSeg(1L);
			Double  anios = new Double(plazo/12);
			
			String tipoPolizaFinal = "";
			tipoPolizaFinal = tipoPoliza;
			
			Double funerarioFinal = 0.0;
			funerarioFinal = importeAsistFuneraria;
			
			if(anualidadesAdelantadas > SiafaConstantes.CERO_LONG) {
				if("ANUAL".equals(tipoPolizaFinal)) {
					tipoPolizaFinal = "MULTIANUAL";
				}
				
				
				Double funerarioTemp =importeAsistFuneraria/(anualidadesAdelantadas + 1);
				Double importeFunerario = (funerarioTemp)*((plazo/12L));
				funerarioFinal = importeFunerario;

			}
			
			//4-Tipo poliza 
			if("MULTIANUAL".equals(tipoPolizaFinal)) {
				
				
				sqlCotizacionSeguroAuto.setTipoFinanciamiento(2L);
				sqlCotizacionSeguroVida.setTipoFinanciamiento(2L);
				
				sqlCotizacionSeguroVida.setMontoAnual(importeVida + funerarioFinal);
				sqlCotizacionSeguroVida.setMontoTotal((importeVida + funerarioFinal)*anios.intValue());	
				
				sqlCotizacionSeguroAuto.setMontoTotal(importeAuto);
				sqlCotizacionSeguroAuto.setMontoAnual(importeAuto);
				
				sqlCotizacionSeguroVida.setFechaInicioVig(new Date());
				sqlCotizacionSeguroVida.setFechaFinVig(Parser.sumarRestarDiasFecha(sqlCotizacionSeguroVida.getFechaInicioVig(), 365*anios.intValue()));

				sqlCotizacionSeguroAuto.setFechaInicioVig(new Date());
				sqlCotizacionSeguroAuto.setFechaFinVig(Parser.sumarRestarDiasFecha(sqlCotizacionSeguroAuto.getFechaInicioVig(), 365*anios.intValue()));
				
			}else {
				sqlCotizacionSeguroAuto.setTipoFinanciamiento(1L);
				sqlCotizacionSeguroVida.setTipoFinanciamiento(1L);
				
				sqlCotizacionSeguroVida.setMontoAnual(importeVida + funerarioFinal);
				sqlCotizacionSeguroVida.setMontoTotal(importeVida + funerarioFinal);				

				sqlCotizacionSeguroAuto.setMontoTotal(importeAuto);
				sqlCotizacionSeguroAuto.setMontoAnual(importeAuto);
				
				sqlCotizacionSeguroVida.setFechaInicioVig(new Date());
				sqlCotizacionSeguroVida.setFechaFinVig(Parser.sumarRestarDiasFecha(sqlCotizacionSeguroVida.getFechaInicioVig(), 365));

				sqlCotizacionSeguroAuto.setFechaInicioVig(new Date());
				sqlCotizacionSeguroAuto.setFechaFinVig(Parser.sumarRestarDiasFecha(sqlCotizacionSeguroAuto.getFechaInicioVig(), 365));
			}
			
			if("NIVELADO".equals(tipoPolizaFinal)) {
				sqlCotizacionSeguroAuto.setTipoFinanciamiento(1L);
				sqlCotizacionSeguroVida.setTipoFinanciamiento(1L);
				
				sqlCotizacionSeguroVida.setFechaInicioVig(new Date());
				sqlCotizacionSeguroVida.setFechaFinVig(Parser.sumarRestarDiasFecha(sqlCotizacionSeguroVida.getFechaInicioVig(), 365));

				sqlCotizacionSeguroAuto.setFechaInicioVig(new Date());
				sqlCotizacionSeguroAuto.setFechaFinVig(Parser.sumarRestarDiasFecha(sqlCotizacionSeguroAuto.getFechaInicioVig(), 365));
				
			}
			segurosList.add(sqlCotizacionSeguroAuto);
			segurosList.add(sqlCotizacionSeguroVida);
				
			
			if(anualidadesAdelantadas > SiafaConstantes.CERO_LONG) {
				if(!segurosList.isEmpty()) {
						for (SqlCotizacionSeguro element : segurosList) {
								element.setTipoFinanciamiento(2L);
								if(element.getTipoSeguro().equals(1L)) {
									
									if(seguroExternoActivo) {
										element.setMontoAnual(element.getMontoTotal()/(plazo/12L));
									}else {
										element.setMontoAnual(importeAuto/(plazo/12L));
										element.setMontoTotal(importeAuto);
									}
								}
						}						
				}
			}
				//En cotizador de agencias no hay seguro gratis
			
			double tasa = tasaBase/100;
			for (SqlCotizacionSeguro sqlCotizacionSeguro : segurosList) {
				System.out.println(sqlCotizacionSeguro.toString());
			}
//			System.out.println("tasa:" +tasa);
//			System.out.println("vencimientoRecibo1:"+ vencimientoRecibo1.toString());
//			System.out.println("montoFinanciadoCompleto:"+ montoFinanciadoCompleto);
				return CATGenerico.calcularCAT(
						tasa, 
						vencimientoRecibo1, 
						montoFinanciadoCompleto, 
						0.0, 
						lstMensualidades, 
						segurosList.toArray(new SqlCotizacionSeguro[0]));			
			
		} catch (FinanMadridException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al calcular CAT de la cotizacion");
		}
		
		
	}

	private List<Double> catPagos(List<PagoBean> pagos)
	{
		List<Double>cat = new ArrayList<Double>(); 
		for(int x=0;x<pagos.size();x++)	
		{
			cat.add(pagos.get(x).getAmor() + pagos.get(x).getExtra() + pagos.get(x).getInter());// Monto + Extra + Intereses			
		}
		return cat;
	}

	/**
	 * montos de cat por mensualidad
	 * 	pagos no exigibles monto de amortizacion sin iva
	 * 	pagos exigibles monto de pago amortizacion y moratorios sin iva 
	 * @param lstAmortiza
	 * @return
	 */
	@SuppressWarnings("unchecked")
	private List<Double> catAmortizacion(List<SqlAmortizaciones>lstAmortiza)
	{
		List<Double> tablaAmortizaCAT = new ArrayList<Double>();
		for(SqlAmortizaciones recibo : lstAmortiza){
			Double comisionTotalParcial = 0.0;
			List<FmatfTBitComisionInteres> fmatfTBitComisionInteresLista = (List<FmatfTBitComisionInteres>) 
			findByProperties(FmatfTBitComisionInteres.class, "prospectoOperaciones.idProsOper = ? and recibo = ? order by recibo asc  ",
					recibo.getAmortizaciones().getIdOper(),recibo.getAmortizaciones().getNumeroRecibo());
			if(!fmatfTBitComisionInteresLista.isEmpty()){
				for (FmatfTBitComisionInteres element : fmatfTBitComisionInteresLista) {
					comisionTotalParcial = (element.getComision()==null?0.0:element.getComision())+(element.getIva_comision()==null?0.0:element.getIva_comision());
				}
			}
			//ARREGLAR_PARAMETRO
			if(((int)AmortizaDeco.getCobradoAmortiza(recibo)) < ((int)AmortizaDeco.getPagoNominal(recibo.getAmortizaciones(), true,comisionTotalParcial)))
			{
				tablaAmortizaCAT.add(recibo.getAmortizaciones().getAmortizacion() + recibo.getAmortizaciones().getExtra() + recibo.getAmortizaciones().getInteres());
			}else{
				double cobro = 0; 
				cobro += recibo.getCobroAmortizacionIn() != null ? recibo.getCobroAmortizacionIn().doubleValue() : 0; 
				cobro += recibo.getCobroInteresIn() != null ? recibo.getCobroInteresIn() : 0; 
				cobro += recibo.getCobroAmortizacionOut() != null ? recibo.getCobroAmortizacionOut() : 0; 
				cobro += recibo.getCobroInteresOut() != null ? recibo.getCobroInteresOut() : 0; 
				cobro += recibo.getCobroPenaIn() != null ? recibo.getCobroPenaIn() : 0; 
				cobro += recibo.getCobroPenaOut() != null ? recibo.getCobroPenaOut() : 0;
				tablaAmortizaCAT.add(cobro);	
			}
			  
				
		}
		return tablaAmortizaCAT;
	}
	/*
	private List<Double> catAmortizacion(List <VwTablaAmortiza>lstVwTabla)
	{		
		List<Double> tablaAmortizaCAT = new ArrayList<Double>();
		for(VwTablaAmortiza recibo : lstVwTabla)
		{			
			tablaAmortizaCAT.add((recibo.getDescStatusRecibo().equals("Parcial") || recibo.getDescStatusRecibo().equals("Impagado") || recibo.getDescStatusRecibo().equals("-")) 
				? recibo.getAmortizacion() + recibo.getExtra() + recibo.getInteres() // Monto + Extra + Intereses (pago pendiente cuadro amortizacion)
				: recibo.getPagoCapital() + recibo.getPagoInteres() + recibo.getPagoInteresMora()); // Pago Capital + Pago Intereses + Pago Interes Moratorio (pago hecho pago hecho) 
				
		}
		return tablaAmortizaCAT;
	}
	*/
	
	/**
	 *  Formula de Interpolacion Lineal, buscando un 3er punto Y = 0, (es decir un Monto Final = 0 Cero)  
		para sacar el valor de X;
	 */
	private static double mkInterpolacion(double xA, double Ya, double xB, double Yb)
	{ 
		return xA - Ya * (xB - xA) / (Yb - Ya) ; 
	}	
	
	private static double mkRedondeoCAT(double cat)
	{
		return Parser.round((double)((int)(cat * 10000))/ 100);
	}
	public void setAmortizacionManejador(AmortizacionService amortizacionManejador) {
		this.amortizacionManejador = amortizacionManejador;
	}
}
