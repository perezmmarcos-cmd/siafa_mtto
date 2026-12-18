package finanmadrid.dominio.amortizador;


/**
 * objeto para manejo del Costo Anual Totalizado CAT
 * 
 * Usar CalculoCat2015Manejador
 * 
 */
@Deprecated
public class CatManejador //extends Manejador 
{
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
//	public double mkCat(double montoCredito, List <SqlAmortizaciones>lstVwTabla, List<PagoBean> pagos)
//	{
//		List<Double> lstMensualidades = new ArrayList<Double>();
//		if(pagos != null)
//			lstMensualidades = catPagos(pagos);
//		else if(lstVwTabla != null)
//			lstMensualidades = catAmortizacion(lstVwTabla);
//		double montoYb = -1 * montoCredito;
//		double montoYa = montoYb;
//		double catXB = 0.1;  
//		double catXA = -0.1; 		
//		int intentos = 0;
//		double sumaMensualidades = 0;
//		for(int i = 0; i < lstMensualidades.size(); i++)
//		{
//			montoYb += lstMensualidades.get(i) / Math.pow(1.0 + catXB,((double)i + 1.0) / 12.0);
//			sumaMensualidades += lstMensualidades.get(i); 
//		}
//		for(int i = 0; i < lstMensualidades.size(); i++)
//			montoYa +=lstMensualidades.get(i) / Math.pow(1.0 + catXA,((double)i + 1.0) / 12.0); 
//
//		int comparacion = Double.compare(Math.abs(montoYb),3.6E-8);
//		
//		double exactitud = Math.abs((montoCredito - sumaMensualidades) / montoCredito) * 100.0; 
//		
//		while(comparacion > 0 && intentos < 20 && exactitud > 0.00001)
//		{	
//			double xTemp = catXB;
//			catXB = mkInterpolacion(catXA,montoYa,catXB,montoYb);
//			catXA = xTemp;
//			montoYa = montoYb;
//			montoYb = -1 * montoCredito;
//			sumaMensualidades = 0;
//			for(int i = 0; i < lstMensualidades.size(); i++)
//			{
//				double mensualidad = lstMensualidades.get(i) / Math.pow(1.0 + catXB,((double)i + 1.0) / 12.0);
//				montoYb += mensualidad;
//				sumaMensualidades += mensualidad; 
//			}
//			comparacion = Double.compare(Math.abs(montoYb),3.6E-8);
//			exactitud = Math.abs((montoCredito - sumaMensualidades) / montoCredito) * 100.0;
//			intentos++;
//		}
//		return mkRedondeoCAT(catXB);
//	}

//	private List<Double> catPagos(List<PagoBean> pagos)
//	{
//		List<Double>cat = new ArrayList<Double>(); 
//		for(int x=0;x<pagos.size();x++)	
//		{
//			cat.add(pagos.get(x).getAmor() + pagos.get(x).getExtra() + pagos.get(x).getInter());// Monto + Extra + Intereses			
//		}
//		return cat;
//	}

	/**
	 * montos de cat por mensualidad
	 * 	pagos no exigibles monto de amortizacion sin iva
	 * 	pagos exigibles monto de pago amortizacion y moratorios sin iva 
	 * @param lstAmortiza
	 * @return
	 */
//	private List<Double> catAmortizacion(List<SqlAmortizaciones>lstAmortiza)
//	{
//		List<Double> tablaAmortizaCAT = new ArrayList<Double>();
//		for(SqlAmortizaciones recibo : lstAmortiza)
//		{
//			if(((int)AmortizaDeco.getCobradoAmortiza(recibo)) < ((int)AmortizaDeco.getPagoNominal(recibo.getAmortizaciones(), true)))
//			{
//				tablaAmortizaCAT.add(recibo.getAmortizaciones().getAmortizacion() + recibo.getAmortizaciones().getIva() + recibo.getAmortizaciones().getExtra() + recibo.getAmortizaciones().getInteres());
//			}else{
//				double cobro = 0; 
//				cobro += recibo.getCobroAmortizacionIn() != null ? recibo.getCobroAmortizacionIn().doubleValue() : 0; 
//				cobro += recibo.getCobroInteresIn() != null ? recibo.getCobroInteresIn() : 0;
//				cobro += recibo.getCobroIvaIn() != null ? recibo.getCobroIvaIn() : 0; 
//				cobro += recibo.getCobroAmortizacionOut() != null ? recibo.getCobroAmortizacionOut() : 0; 
//				cobro += recibo.getCobroInteresOut() != null ? recibo.getCobroInteresOut() : 0;
//				cobro += recibo.getCobroIvaOut() != null ? recibo.getCobroIvaOut() : 0;
//				cobro += recibo.getCobroPenaIn() != null ? recibo.getCobroPenaIn() : 0; 
//				cobro += recibo.getCobroPenaOut() != null ? recibo.getCobroPenaOut() : 0;
//				tablaAmortizaCAT.add(cobro);	
//			}
//			  
//				
//		}
//		return tablaAmortizaCAT;
//	}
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
//	private static double mkInterpolacion(double xA, double Ya, double xB, double Yb)
//	{ 
//		return xA - Ya * (xB - xA) / (Yb - Ya) ; 
//	}	
	
//	private static double mkRedondeoCAT(double cat)
//	{
//		return Parser.round((double)((int)(cat * 10000))/ 100);
//	}
	
//	public double mkCatOp(double monto, List<SqlAmortizaciones> amortiza) {
//        List<Double> lstMensualidades = new ArrayList<Double>();
//        if(amortiza != null)
//              lstMensualidades = catAmortizacion(amortiza);
//        double montoNegativo = -1 * monto;
//        lstMensualidades.add(0, montoNegativo);
//        Double[] arrayIrr = lstMensualidades.toArray((new Double[lstMensualidades.size()]));
//        double[] d = ArrayUtils.toPrimitive(arrayIrr);
//        double tir = 0.0;
//        double cat = 0.0;
//        double catE = 0.0;
//        int plazo = lstMensualidades.size() - 1;
//        //Irr irr = new Irr();
//        tir = Irr.irr(d, -0.1d);
//        cat = Math.pow(1+tir,12)-1;
//        catE = Math.pow((1+(cat/plazo)),plazo)-1;
//        return mkRedondeoCAT(catE);
//  }
}
