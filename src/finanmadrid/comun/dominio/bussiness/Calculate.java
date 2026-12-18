package finanmadrid.comun.dominio.bussiness;

import java.util.Calendar;
import java.util.Date;

import finanmadrid.persistencia.pojo.Amortizaciones;

public class Calculate {

//	public static double mkCat(double tasa)
//	{
//		double cat = tasa/1200;
//		cat*=1 + OperacionesManejador.getIva(null,null,null,null);
//		cat = Math.pow(1+cat, 12) -1;
//		return Parser.round(cat*100);
//	}	
	
//	public static double mkCat(double montoCredito, List<Double> lstMensualidades)
//	{
//		// Convertimos la Lista en Arreglo
//		double[] mensualidades = new double[lstMensualidades.size()];
//		for(int i = 0; i < lstMensualidades.size(); i++)
//			mensualidades[i] = lstMensualidades.get(i).doubleValue();
//		// Ejecutamos el metodo que ya existe
//		return mkCat(montoCredito,mensualidades);
//	}
	
//	public static double mkCat(double montoCredito, double[] mensualidades)
//	{		 
//		// El monto Inicial (del Credito) se toma como Negativo
//		double MontoYb = -1 * montoCredito;
//		double MontoYa = MontoYb;
//		double CATxB = 0.1; // Argumento a estimar Inicial (para Xb) es del 10%
//		double CATxA = -0.1; // Argumento a estimar Inicial (para Xa) es del -10%, el mismo que Xb pero con signo negativo		
//		int intentos = 0;
//		double Mensualidad;
//		double SumaMensualidades = 0;
//		// Por 1a Vez Sacamos:
//		// Yb
//		for(int i = 0; i < mensualidades.length; i++){
//			Mensualidad = mensualidades[i] / Math.pow(1.0 + CATxB,((double)i + 1.0) / 12.0);
//			MontoYb += Mensualidad;
//			SumaMensualidades += Mensualidad; 
//		}
//			//MontoYb += mensualidades[i] / Math.pow(1.0 + CATxB,((double)i + 1.0) / 12.0);
//		// Ya
//		for(int i = 0; i < mensualidades.length; i++)
//			MontoYa +=mensualidades[i] / Math.pow(1.0 + CATxA,((double)i + 1.0) / 12.0); 
//
//		// Comparamos si el TIR (xB) es el correcto,
//		// comparando si el Valor Presente Neto es = 0 "Cero" (o Casi Cero)
//		int comparacion = Double.compare(Math.abs(MontoYb),3.6E-8);
//		
//		// Obtenemos el Porcentaje "%" de exactitud de la Suma de Mensualidades
//		double exactitud = Math.abs((montoCredito - SumaMensualidades) / montoCredito) * 100.0; 
//		
//		//reitera el cálculo hasta que el resultado obtenido tenga una exactitud de 0,00001%.
//		while(comparacion > 0 && intentos < 20 && exactitud > 0.00001)
//		{	
//			// Asingamos xB en un temporal
//			double xTemp = CATxB;			
//			
//			// Obtenemos por Interpolacion el siguiente valor para la CATxB
//			CATxB = mkInterpolacion(CATxA,MontoYa,CATxB,MontoYb);
//
//			// Asingamos a xA y Ya , lo que tenia ante xB y Yb antes
//			CATxA = xTemp;
//			MontoYa = MontoYb;
//
//			// El monto Inicial (del Credito) se toma como Negativo
//			MontoYb = -1 * montoCredito;
//			// Sacamos Yb otra vez
//			SumaMensualidades = 0;
//			for(int i = 0; i < mensualidades.length; i++){
//				Mensualidad = mensualidades[i] / Math.pow(1.0 + CATxB,((double)i + 1.0) / 12.0);
//				MontoYb += Mensualidad;
//				SumaMensualidades += Mensualidad; 
//			}
//
//			// Comparamos si el TIR (xB) es el correcto,
//			// Comparando si el Valor Presente Neto es = 0 "Cero" (o Casi Cero)
//			comparacion = Double.compare(Math.abs(MontoYb),3.6E-8);
//			
//			// Obtenemos el Porcentaje "%" de exactitud de la Suma de Mensualidades
//			exactitud = Math.abs((montoCredito - SumaMensualidades) / montoCredito) * 100.0;
//
//			intentos++;
//		};
//		// Si TIR no llega a un resultado después de 20 intentos, devuelve el valor de error 
//		/*if(intentos >= 20 & comparacion > 0)
//			return 0;*/
//
//		// Aplicamos el redondeo y devolvemos el valor		
//		return mkRedondeoCAT(CATxB);
//	}
	
//	private static double mkInterpolacion(double xA, double Ya, double xB, double Yb)
//	{
//		// Formula de Interpolacion Lineal, buscando un 3er punto Y = 0, (es decir un Monto Final = 0 Cero)  
//		// para sacar el valor de X;
//		return xA - Ya * (xB - xA) / (Yb - Ya) ; 
//	}	
	
//	private static double mkRedondeoCAT(double CAT)
//	{
//		String sCAT = String.valueOf(CAT);
//		int indiceSeparador = sCAT.indexOf(".");
//		// Obtenmos los digitos desde la posicion 4 (o sea "0.000#...") 
//		// y lo convertimos a un doble, con parte entera y el resto con decimales		
//		double decimales = Double.parseDouble(sCAT.substring(indiceSeparador + 4,indiceSeparador + 5) 
//				+ "." + sCAT.substring(indiceSeparador + 5,sCAT.length()));
//		// Dejamos el CAT con precision de 3 (o sea "0.###")
//		CAT = Double.parseDouble(sCAT.substring(0,indiceSeparador + 4));
//		// Si el entero con decimales es Mayot > 5.0 se redondea hacia arriba.
//		if(decimales > 5)
//			CAT += 0.001;
//		return CAT;
//	}

	public static Date venceAmor(Object vo)
	{
		if(vo == null)
			return null;
		Date date = null;
		if(vo instanceof Date)
			date = (Date)vo;
		if(vo instanceof Amortizaciones)
			date = ((Amortizaciones)vo).getFechaFin();
		if(date == null)
			return null;
		Calendar cal = Calendar.getInstance();
		cal.setTime(date);
		cal.add(Calendar.DAY_OF_MONTH, 1);
		return cal.getTime();
	}
	
//	public static Date venceIniAmor(Object vo)
//	{
//		Date date = null;
//		if(vo instanceof Date)
//			date = (Date)vo;
//		if(vo instanceof Amortizaciones)
//			date = ((Amortizaciones)vo).getFechaInicio();
//		Calendar cal = Calendar.getInstance();
//		cal.setTime(date);
//		cal.add(Calendar.MONTH, 1);
//		return cal.getTime();
//	}

}
