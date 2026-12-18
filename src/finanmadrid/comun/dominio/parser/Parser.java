package finanmadrid.comun.dominio.parser;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.comun.dominio.Str;
import finanmadrid.constantes.SiafaConstantes.GeneracionArchivosOmni;
import finanmadrid.constantes.SiafaConstantes.ArchivosOmniFinasist;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import hildebrando.framework.logging.Logger;
import hildebrando.framework.util.ConversionNumeroALetra;
import hildebrando.framework.util.FechaUtil;

import java.io.File;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.net.URL;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.regex.Matcher;

import org.apache.commons.lang.StringUtils;

public class Parser 
{
	public static String fitSubstring(String cade, int length)
	{
		if(cade.length()<length)
		{
			return rpad(cade, ' ', 30);
		}
		return cade.substring(0,length);
	}
	
	public static Date trunc(Date date)
	{
		Calendar time = Calendar.getInstance();
		time.setTime(date);
		time.set(Calendar.HOUR_OF_DAY, 0);
		time.set(Calendar.MINUTE, 0);
		time.set(Calendar.SECOND, 0);
		time.set(Calendar.MILLISECOND, 0);
		return time.getTime();
	}
	
	public static String convertLetter(double valor)
	{
		valor = round(valor);
		ConversionNumeroALetra cantidadLetra = new ConversionNumeroALetra();
		return cantidadLetra.convertirLetras(toInt(valor)) + " pesos " + (getDecimal(valor)<10 ? "0" : "") + getDecimal(valor) + "/100 M.N. ";
	}

	public static Date getVence(Date fechaFin)
	{
		if(fechaFin == null)
			return null;
		Calendar cal = Calendar.getInstance();
		cal.setTime(fechaFin);
		cal.add(Calendar.DAY_OF_MONTH, 1);
		return cal.getTime();
	}
	
	public static String shYear(Date date)
	{
		return mkSFDate(date, "yyyy");
	}
	
	public static String mkLCDate(Date date)
	{
		return mkSFDate(date, "yyyyMMdd");
	}
	
	public static String mkAnioMes(Date date)
	{
		return mkSFDate(date, "yyyyMM");
	}
	public static String mkAnioMesDia(Date date)
	{
		return mkSFDate(date, "yyyyMMDD");
	}
	
	public static String mkDiaMesAnio(Date date){
		return mkSFDate(date, "ddMMyyyy");
	}
	
	public static String mkMesAnio(Date date){
		return mkSFDate(date, "MMyyyy");
	}
	
	public static String mkSFDate(Date date, String fto)
	{
		if(date == null || !Parser.isCad(fto))
			return "";
		SimpleDateFormat sFormat = new SimpleDateFormat(fto);
		return sFormat.format(date);
	}
	
	public static String getPathApp(String path) 
	{
		try {
			URL url;
			StringBuffer sb = new StringBuffer("");
//			Class<?> c = Class.forName((Parser.class).getName());
			ClassLoader cl = (Parser.class).getClassLoader();
			if (cl != null) 
				url = cl.getResource(sb.toString());
			else 
				url = ClassLoader.getSystemResource(sb.toString());
			String s = url.toString();
			if (s.indexOf("/")!= -1)
				s = s.replace("/",File.separator);
			if (s.indexOf(":")!= -1)
				s = s.substring(6);
			if (s.indexOf("%20")!= -1)
				s = s.replace("%20"," ");
			if(s.indexOf("WEB-INF\\classes") != -1)
				s = s.replace("WEB-INF\\classes",path);
			return s;
						
		} catch (Exception ex) {
			return null;
		}
	}

	/*
	 * param cade: string data
	 * param large: size of needed string
	 * param item: string to fit size
	 * param set: location data
	 * */
	public static String strXL(String cade, int large, String item, int set)
	{
		String fit = "";
		while(fit.length() < large)
		{
			fit += item;
		}
		fit = fit.substring(0,large);
		//0 left
		if(set == 0)
		{
			fit = cade + fit;
			return fit.substring(0,large);
		}
		//1 right
		if(set == 1)
		{
			int off = cade.length();
			fit += cade;
			return fit.substring(off);
		}
		return fit;
	}
	
	public static void orderLNV(List<NombreValor> lnv)
	{
		orderLNV(lnv, true);
	}
	
	public static void orderLNV(List<NombreValor> lnv, boolean titulo) {
		if (lnv == null || lnv.isEmpty())
			return;
		List<String> order = new ArrayList<String>();
		for (NombreValor nv : lnv) {
			order.add(nv.getNombre() + "#" + nv.getValor());
		}
		Collections.sort(order);
		lnv.clear();
		if (titulo)
			lnv.add(new NombreValor("Seleccione", ""));
		for (String vo : order) {
			String data[] = vo.split("#");
			if (data.length != 2)
				continue;
			lnv.add(new NombreValor(data[0], data[1]));
		}
	}
 
	public static boolean isId(String num)
	{
		Long id = null;
		if(!isCad(num))
			return false;
		id = new Long(num);
		if(id > 0)
			return true;
		return false;
	}
	public static Double mkDouble(String num)
	{
		if(!isCad(num))
			return null;
		try{
			return new Double(num);	
		}catch(Exception e){
			return null;
		}
	}
	
	public static Long mkLong(String num)
	{
		if(!isCad(num))
			return null;
		try{
			return new Long(num.trim());	
		}catch(Exception e){
			//e.printStackTrace();
			return null;
		}
		
	}
	
	public static Short mkShort(String num)
	{
		if(!isCad(num))
			return null;
		try{
			return new Short(num.trim());	
		}catch(Exception e){
			//e.printStackTrace();
			return null;
		}
		
	}

	public static Integer mkInteger(String num)
	{
		if(!isCad(num))
			return null;
		try{
			return new Integer(num.trim());	
		}catch(Exception e){
			return null;
		}
		
	}
	
	public static String[] inAStr(int i)
	{
		String cade[]= new String[i];
		for(int k=0; k<cade.length; k++)
		{
			cade[k] = null;
		}
		return cade;
	}
	
	public static int mkDays(Date init, Date fin)// days Ago
	{
		if(init == null && fin == null)
			return 0;
		Calendar calEnd = Calendar.getInstance();
		Calendar calNow = Calendar.getInstance();
		calEnd.setTime(init);
		calNow.setTime(fin);
		calNow.add(Calendar.DAY_OF_MONTH,-1);
		return calculate(calEnd,calNow);
	}
	
	public static int mkDays(Date date)// days Ago
	{
		if(date == null)
			return 0;
		Calendar calEnd = Calendar.getInstance();
		Calendar calNow = Calendar.getInstance();
		calEnd.setTime(date);
		calNow.setTime(new Date());
		calNow.set(Calendar.DAY_OF_MONTH,0);
		return calculate(calEnd,calNow);
	}

	/**
	 * calculate months between two months
	 * @param init
	 * @param end
	 * @return
	 */
	public static int bmonths(Calendar init, Calendar end)
	{
		return Math.abs(end.get(Calendar.MONTH) - init.get(Calendar.MONTH) + ((end.get(Calendar.YEAR) - init.get(Calendar.YEAR)) * 12) + 1);
	}
	/**
	 * Calculate the number of days between TWO dates.
	 * @param calEnd
	 * @param calInit
	 * @return
	 */
	public static int calculate(Calendar calEnd, Calendar calInit)
	{ 
		int ndays = 0; 
		if (calInit.get(Calendar.YEAR) < calEnd.get(Calendar.YEAR)) 
		{
			ndays += (366 - calInit.get(Calendar.DAY_OF_YEAR));
			for (int n = calEnd.get(Calendar.YEAR) + 1; n <= calEnd.get(Calendar.YEAR) - 1; n++)
			{
				ndays+=365;
			} 
		} 
		ndays += calEnd.get(Calendar.DAY_OF_YEAR);
		if (calEnd.get(Calendar.YEAR) == calInit.get(Calendar.YEAR)) 
		{	
			ndays =  calInit.get(Calendar.DAY_OF_YEAR) - calEnd.get(Calendar.DAY_OF_YEAR); 
		}       
		return ndays; 
	}   

	public static Date mkDate(String date){
		return mkDate(date, "dd/MM/yyyy");
	}
	
	public static Date mkDateCompleto(String date){
		return mkDate(date, "yyyy-MM-dd'T'hh:mm:ss");
	}

	
	public static Date mkDate(String strFecha, String formato) {
		if(isCad(formato) && isCad(strFecha)){
			SimpleDateFormat format = new SimpleDateFormat(formato);
			try {
				return format.parse(strFecha);
			} catch (ParseException e) {
				Logger.log(Logger.INFO, e.toString());
		    	return null;
			}
		}else{
			return null;
		}
	}

	public static Date mkDatePeriod(String date)
	{
		if(!isCad(date))
			return null;
	    SimpleDateFormat dateFormat = new SimpleDateFormat("yyyyMM");
	    try {
	    	return dateFormat.parse(date);
	    } catch (ParseException e) {
	    	Logger.log(Logger.INFO, e.toString());
	    	return null;
	    }
	}

	public static boolean isCad(String cade)
	{
		if(cade == null || cade.trim().equals(""))
			return false;
		return true;
	}
	public static Long getAge(Date birth)
	{
		
		if(birth == null)
			return new Long(0);
		Calendar cal = Calendar.getInstance();
		cal.setTime(birth);
		return calcularEdad(cal);
	}
	
	public static Long getMeses(Date birth)
	{
		
		if(birth == null)
			return new Long(0);
		Calendar cal = Calendar.getInstance();
		cal.setTime(birth);
		return calcularMeses(cal);
	}
	
	public static String strMonth(int month)
	{
		if(month == 0) return "Enero";
		if(month == 1) return "Febrero";
		if(month == 2) return "Marzo";
		if(month == 3) return "Abril";
		if(month == 4) return "Mayo";
		if(month == 5) return "Junio";
		if(month == 6) return "Julio";
		if(month == 7) return "Agosto";
		if(month == 8) return "Septiembre";
		if(month == 9) return "Octubre";
		if(month == 10) return "Noviembre";
		if(month == 11) return "Diciembre";
		return "";
	}

	public static String getDate(int field, Date date) // 0 day 1 name month 2 month 3 year
	{
		Calendar cal = Calendar.getInstance();
		cal.setTime(date);
		if(field == 0)
		{
			return Integer.toString(cal.get(Calendar.DAY_OF_MONTH));
		}
		if(field == 1)
		{
			return strMonth(cal.get(Calendar.MONTH));
		}
		if(field == 2)
		{
			return Integer.toString(cal.get(Calendar.MONTH));
		}
		return Integer.toString(cal.get(Calendar.YEAR));
	}

	public static int getDateInt(int field) // 0 day 1 name month 2 month 3 year
	{
		if(field == 0)
		{
			return Calendar.getInstance().get(Calendar.DAY_OF_MONTH);
		}
		if(field == 1)
		{
			return Calendar.getInstance().get(Calendar.MONTH);
		}
		if(field == 2)
		{
			return Calendar.getInstance().get(Calendar.MONTH);
		}
		return Calendar.getInstance().get(Calendar.YEAR);
	}
	
	public static String getDate(int field) // 0 day 1 name month 2 month 3 year
	{
		if(field == 0)
		{
			return Integer.toString(getDateInt(field));
		}
		if(field == 1)
		{
			return strMonth(getDateInt(field));
		}
		if(field == 2)
		{
			return Integer.toString(getDateInt(field));
		}
		return Integer.toString(getDateInt(field));
	}

	public static String lnDate()
	{
		Calendar cal = Calendar.getInstance();
		return cal.get(Calendar.DAY_OF_MONTH) + " " + strMonth(cal.get(Calendar.MONTH)) + " " + 
			cal.get(Calendar.YEAR);
	}
	public static String lnDate(Date date)
	{
		if(date == null)
			return "";
		Calendar cal = Calendar.getInstance();
		cal.setTime(date);
		return cal.get(Calendar.DAY_OF_MONTH) + " " + strMonth(cal.get(Calendar.MONTH)) + " " + 
			cal.get(Calendar.YEAR);
	}
	
	public static String shDateTime(Date time)
	{
		return shDate(time) + " " + shHour(time);
	}
	
	public static String shDate()
	{
		SimpleDateFormat sFormat = new SimpleDateFormat("dd/MM/yyyy");
		return sFormat.format(new Date());
	}
	/*
	public static String shHour()
	{
		SimpleDateFormat sFormat = new SimpleDateFormat("HH:mm");
		return sFormat.format(new Date());
	}
	*/
	public static String smpNumber(Double monto)
	{
		if(monto == null)
			return "0";
		return monto.toString();
	}
	
	public static String shHour(Date date)
	{
		if(date == null)
			return "";
		SimpleDateFormat sFormat = new SimpleDateFormat("HH:mm");
		return sFormat.format(date);
	}
	
	public static String shDate(Date date)
	{
		if(date == null)
			return "";
		SimpleDateFormat sFormat = new SimpleDateFormat("dd/MM/yyyy");
		return sFormat.format(date);
	}
	
	//'at' HH:mm:ss z"
	public static String shDateHhMmm(Date date)
	{
		if(date == null)
			return "";
		SimpleDateFormat sFormat = new SimpleDateFormat("dd/MM/yyyy hh:mm");
		return sFormat.format(date);
	}
	
	public static String convertirDateFormatoCompleto(Date date)
	{
		if(date == null)
			return "";
		SimpleDateFormat sFormat = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
		return sFormat.format(date);
	}
	
	public static String obtenerHhMmmGuion(Date date)
	{
		if(date == null)
			return "";
		SimpleDateFormat sFormat = new SimpleDateFormat("dd-MM-yyyy hh:mm");
		return sFormat.format(date);
	}
	
	public static String shDateFormato(Date date,String formato)
	{
		if(date == null)
			return "";
		SimpleDateFormat sFormat = new SimpleDateFormat(formato);
		return sFormat.format(date);
	}
	
	
	public static double round(double valor)
	{
		return Math.round(valor*Math.pow(10,3))/Math.pow(10,3);
	}
	
	public static double round2(double valor)
	{
		return Math.round(valor*Math.pow(10,2))/Math.pow(10,2);
	}
	
	public static double round0(double valor)
	{
		return Math.round(valor*Math.pow(10,0))/Math.pow(10,0);
	}
	
	public static double round6(double valor)
	{
		return Math.round(valor*Math.pow(10,6))/Math.pow(10,6);
	}
	
	public static int toInt(double valor)
	{	
		return (int) valor;
	}
	public static int getDecimal(double valor)
	{	
		return (int)((valor - toInt(valor)) * 100);
	}
	public static double numeraStr(String strNum)
	{
		if(strNum == null || strNum.equals(""))
			return 0.0;
		return Double.parseDouble(strNum);
	}
	public static double doubleStr(String strNum)
	{
		if(strNum == null || strNum.equals(""))
			return 0.0;
		return Double.parseDouble(strNum);
	}
	public static int intStr(String strNum)
	{
		if(strNum == null || strNum.equals(""))
			return 0;
		return Integer.parseInt(strNum);
	}
	
	public static String toMoneda(Double valor)
	{
		if(valor == null)
			valor = 0D;
		return toFmtMoneda(valor);
	}

	public static String toFmtMoneda(Double valor)
	{
		if(valor == null)
			valor = 0D;
		return toFmtMoneda(valor.doubleValue());
	}
	public static String toFmtMoneda(double valor)
	{
		String cash = Str.toMoneda(valor);
		if(valor < 0)
			return "( " + cash + " )";
		return cash;
	}
	public static String mkStr(String cade)
	{
		if(cade == null)
			return "";
		return cade;
	}
	public static String polizaDate(Date date)
	{	
		SimpleDateFormat sFormat = new SimpleDateFormat("ddMMyyyy");
		if(date == null)
			return sFormat.format(new Date());
		return sFormat.format(date);
	}

	public static long calcularEdad(Date fechaNac)
	{
		if(fechaNac == null)
			return 0;
		Calendar cfnac = Calendar.getInstance();
		cfnac.setTime(fechaNac);
	    return calcularEdad(cfnac);
	}

	public static long calcularEdad(Calendar fechaNac){
	    Calendar today = Calendar.getInstance();
	    
	    long diff_year = today.get(Calendar.YEAR) - fechaNac.get(Calendar.YEAR);
	    long diff_month = today.get(Calendar.MONTH) - fechaNac.get(Calendar.MONTH);
	    long diff_day = today.get(Calendar.DAY_OF_MONTH) - fechaNac.get(Calendar.DAY_OF_MONTH);

	    //Si está en ese año pero todavía no los ha cumplido
	    if(diff_month<0 || (diff_month==0 && diff_day<0)){
	        diff_year = diff_year - 1; //no aparecían los dos guiones del postincremento :|
	    }
	    return diff_year;
	}
	
	//MACA 09/11/2015
	public static long calcularMeses(Calendar fechaNac){
	    Calendar today = Calendar.getInstance();
	    
	    long diff_year = today.get(Calendar.YEAR) - fechaNac.get(Calendar.YEAR);
	    long diff_month = diff_year*12 + today.get(Calendar.MONTH) - fechaNac.get(Calendar.MONTH);
	    @SuppressWarnings("unused")
		long diff_day = today.get(Calendar.DAY_OF_MONTH) - fechaNac.get(Calendar.DAY_OF_MONTH);

	    //Si está en ese año pero todavía no los ha cumplido
//	    if(diff_month<0 || (diff_month==0 && diff_day<0)){
//	        diff_year = diff_year - 1; //no aparecían los dos guiones del postincremento :|
//	    }
	    return diff_month;
	}
	
	/**
	 * completa la cadena por la derecha con el caracter dato segun la longitud especificada
	 * @param strString 
	 * @param chPad
	 * @param intLength
	 * @return
	 */
	public static String rpad(String strString , char chPad, int intLength )
	{
		if(strString.length() > intLength)
		{
			return strString.substring(0, intLength);
		}
		while (strString.length() < intLength) {
			strString += chPad;
		}
		return strString;
	}
	/**
	 * completa la cadena por la izquierda con el caracter dato segun la longitud especificada
	 * @param strString 
	 * @param chPad
	 * @param intLength
	 * @return
	 */
	public static String lpad(String strString , char chPad, int intLength )
	{
		if(strString.length() > intLength)
		{
			return strString.substring(0, intLength);
		}
		while (strString.length() < intLength) {
			strString = chPad+strString;
		}
		return strString;
	}


	/**
	 * Formatea Date para colocar en CEROS hora, minuto, segundo y milisegundo
	 * @param date
	 * @return
	 */
	public static Date mkDateIni(Date date){
		if(date == null)
			return null;
		Calendar fecha = Calendar.getInstance(); 
		fecha.setTime(date);
		fecha.set(Calendar.HOUR_OF_DAY, 0);
		fecha.set(Calendar.MINUTE, 0);
		fecha.set(Calendar.SECOND, 0);
		fecha.set(Calendar.MILLISECOND, 0);
		return fecha.getTime();
	}
	
	public static Date mkDateTime(Date date,int hora, int min, int seg, int mili){
		if(date == null)
			return null;
		Calendar fecha = Calendar.getInstance(); 
		fecha.setTime(date);
		fecha.set(Calendar.HOUR_OF_DAY, hora);
		fecha.set(Calendar.MINUTE, min);
		fecha.set(Calendar.SECOND, seg);
		fecha.set(Calendar.MILLISECOND, mili);
		return fecha.getTime();
	}
	
	public static Date mkDateFin(Date date){
		if(date == null)
			return null;
		Calendar fecha = Calendar.getInstance(); 
		fecha.setTime(date);
		fecha.set(Calendar.HOUR_OF_DAY, 23);
		fecha.set(Calendar.MINUTE, 59);
		fecha.set(Calendar.SECOND, 59);
		fecha.set(Calendar.MILLISECOND, 59);	
		return fecha.getTime();
	}
	
	public static double truncate(double x)
	{
	    long y=(long)(x*100);
	    return (double)y/100;
	}
	
	public static String handlingNum(double num,int numlength)
	{
	      Double Num;
	      String NumString;
	      int iPoint;
	      int iMore;
	      int i;
	      
	      Num=new Double(num);
	            NumString=Num.toString();
	            iPoint=NumString.indexOf(".");
	            iMore=NumString.length()-(iPoint+numlength+1);
	            
	      //judging fact length whether is small than wanted result length
	      if(iMore<0)
	      {
	            for(i=0;i<(-iMore);i++)
	            {
	            NumString=NumString+"0";
	                  }
	            }
	      else
	      {
	                  NumString=NumString.substring(0,iPoint+numlength+1);
	      }
	      return NumString;
	}
	
	 /**
     * Función que elimina acentos y caracteres especiales de
     * una cadena de texto.
     * @param input
     * @return cadena de texto limpia de acentos y caracteres especiales.
     */
    public static String strQuitaAcentos(String input) {
        // Cadena de caracteres original a sustituir.
        String original = "áàäéèëíìïóòöúùuñÁÀÄÉÈËÍÌÏÓÒÖÚÙÜÑçÇ";
        // Cadena de caracteres ASCII que reemplazarán los originales.
        String ascii = "aaaeeeiiiooouuunAAAEEEIIIOOOUUUNcC";
        String output = input;
        for (int i=0; i<original.length(); i++) {
            // Reemplazamos los caracteres especiales.
            output = output.replace(original.charAt(i), ascii.charAt(i));
        }
        return output;
    }
	
	public static String strQuitaCarac(String cadena) {
		  if(cadena == null)
			  return null;
		  cadena = cadena.replace(".", " ");
		  cadena = cadena.replace(",", " ");
		  cadena = cadena.replace("Ñ", "N");
		  cadena = cadena.replace("ñ", "ñ");
		  return cadena;
	}
	
	public static String strPonComas(String pstrEnteros) {
	    double bytBandera = 0;
	    String strDato = "", strDecimales = "000";
	    int intl = 0, int2 = 0;
	    if (pstrEnteros.indexOf(".") > 0) {
	      intl = pstrEnteros.indexOf(".");
	      int2 = pstrEnteros.indexOf("."); ;
	    }
	    else {
	      intl = pstrEnteros.length();
	      int2 = pstrEnteros.length();
	    }
	    for (; intl > 0; intl--) {
	      strDato = pstrEnteros.substring(intl - 1, intl) + strDato;
	      bytBandera++;
	      if ( (bytBandera % 3) == 0) {
	        if (bytBandera < int2) {
	          if ("0123456789".indexOf(pstrEnteros.substring(intl - 1, intl)) > -1) {
	            if ( (bytBandera % 6) == 0) {
	              strDato = "'" + strDato;
	            }
	            else {
	              strDato = "," + strDato;
	            }
	          }
	        }
	      }
	    }
	    if (pstrEnteros.length() != int2) {
	      if (pstrEnteros.length() - int2 < 3) {
	        pstrEnteros = pstrEnteros + strDecimales;
	        strDato = strDato + pstrEnteros.substring(int2, int2 + 3);
	      }
	      else {
	        strDato = strDato + pstrEnteros.substring(int2);
	      }
	    }
	    else {
	      strDato = strDato + ".00";

	    }
	    strDato = "$" + strDato;
	    return strDato;
	  }
	
	static public String strQuitaComas(String pstrEnteros) {
		  if(pstrEnteros == null)
			  return null;
		  pstrEnteros = pstrEnteros.replace("$", "");
		  pstrEnteros = pstrEnteros.replace("'", "");
		  pstrEnteros = pstrEnteros.replace(",", "");
		  return pstrEnteros;
	  }
	
	static public double redondear( double numero, int decimales ) {
//	    return Math.round(numero*Math.pow(10,decimales))/Math.pow(10,decimales);
		return new BigDecimal(numero).setScale(decimales, RoundingMode.HALF_UP).doubleValue();
	  }
	/**
	 * Redondea a d 2 decimales con modo de redondeo  half up
	 * 
	 * @param numero
	 * @param decimales
	 * @return
	 */
	static public double redondear( double numero) {
//	    return Math.round(numero*Math.pow(10,decimales))/Math.pow(10,decimales);
		return new BigDecimal(numero).setScale(2, RoundingMode.HALF_UP).doubleValue();
	  }
	
	/**
	 *Formato de Fecha hora minuto
	 */
	static public String formatoFechaHoraMinuto(String fecha, String hora, String minuto) {
		try {
			if (Parser.isCad(fecha)) {
				if (hora == "" || hora == null ) {
					hora = "00";
				}
				if (minuto == "" || minuto == null) {
					minuto = "00";
				}
				return fecha + " " + hora + ":" + minuto;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "";
	}

	
	public static Date addMinutesToDate(Date date, int minutes) {   
	       Calendar calendarDate = Calendar.getInstance();   
	       calendarDate.setTime(date);   
	       calendarDate.add(Calendar.MINUTE, minutes);   
	       return calendarDate.getTime();   
	}  
	
	public static Date addDaysToDate(Date date, int days) {   
		       return addMinutesToDate(date, 60 * 24 * days);   
	}  
	/**
	 * 
	 * @param numero  pasa el valor a parsear
	 * @param digitos pasa el numero de decimales que se requiera
	 * @return
	 */
	public static double obtenerRedondeoDecimales(double numero,int digitos) {
		int cifras=(int) Math.pow(10,digitos);       
		return Math.rint(numero*cifras)/cifras; 
	} 

	/**
	 * regresa la fecha con el ultimo dia del mes q se parametrizo
	 * @param fecha
	 * @return
	 */
	
	public static Date obtenerUltimoDiaXmes(Date fecha){
		if(fecha == null){
			return null;
		}
        Calendar calendar = Calendar.getInstance();  
        calendar.setTime(fecha);  

        calendar.add(Calendar.MONTH, 1);  
        calendar.set(Calendar.DAY_OF_MONTH, 1);  
        calendar.add(Calendar.DATE, -1);  

        Date firstDayOfMonth = calendar.getTime();  
        return firstDayOfMonth;
	}
	
	 
	public static String obtenerDiaActual(){
		String dia; 
		Calendar c = Calendar.getInstance();
		dia = Integer.toString(c.get(Calendar.DATE));
		if(dia.length()>1){
			dia= "0"+dia;
		}
		return dia;
		
	}
	
	public static String obtenerMesActual(){
		String mes; 
		Calendar c = Calendar.getInstance();
		mes = Integer.toString(c.get(Calendar.MONTH)+1);
		if(mes.length()<=1){
			mes= "0"+mes;
		}
		return mes;
	}
	
	public static String obtenerAnioActual(){
		String annio; 
		Calendar c = Calendar.getInstance();
		annio = Integer.toString(c.get(Calendar.YEAR));
		return annio;
	}
	
	public static String obtenerDiaParametro(Date fecha){
		String dia; 
		Calendar c = Calendar.getInstance();
		c.setTime(fecha); 
		dia = Integer.toString(c.get(Calendar.DATE));
		if(dia.length()<=1){
			dia= "0"+dia;
		}
		return dia;
		
	}
	
	public static String obtenerMesParametro(Date fecha){
		String mes; 
		Calendar c = Calendar.getInstance();
		c.setTime(fecha); 
		mes = Integer.toString(c.get(Calendar.MONTH)+1);
		if(mes.length()>1){
			mes= "0"+mes;
		}
		return mes;
	}
	
	public static String obtenerAnioParametro(Date fecha){
		String annio; 
		Calendar c = Calendar.getInstance();
		c.setTime(fecha);  
		annio = Integer.toString(c.get(Calendar.YEAR));
		return annio;
	}
	
	/**
	 * 
	 * Restar o sumar dias en segundo parametro
	 * @param fecha
	 * @return
	 */
	public static Date obtenerFechaRestandoOsumandoDias(Date fecha, int dias){
		Calendar c = Calendar.getInstance();
		c.setTime(fecha);
		c.add(Calendar.DATE,dias);
		c.get(Calendar.MONTH);
		c.get(Calendar.YEAR);
		return c.getTime();
	}
	
	public static Date obtenerFechaRestandoOsumandoMeses(Date fecha, int meses){
		Calendar c = Calendar.getInstance();
		c.setTime(fecha);
		c.get(Calendar.DATE);
		c.add(Calendar.MONTH,meses);
		c.get(Calendar.YEAR);
		return c.getTime();
	}
	
	public static String obtenerAbreviaturaMesIngles(int month){
		if(month == 0) return "JAN";
		if(month == 1) return "FEB";
		if(month == 2) return "MAR";
		if(month == 3) return "APR";
		if(month == 4) return "MAY";
		if(month == 5) return "JUN";
		if(month == 6) return "JUL";
		if(month == 7) return "AUG";
		if(month == 8) return "SEP";
		if(month == 9) return "OCT";
		if(month == 10) return "NOV";
		if(month == 11) return "DEC";
		return "";
	}

	public static String obtenerNombreArchivo(GeneracionArchivosOmni generacionArchivosOmni,Date fechaNombreArchivo)throws FinanMadridException{
		try {
			String nombreArchivo = "";
			if(GeneracionArchivosOmni.Addresses.getId().equals(generacionArchivosOmni.getId())){
				nombreArchivo = GeneracionArchivosOmni.Addresses.getDescripcion();
			}else if(GeneracionArchivosOmni.Customers.getId().equals(generacionArchivosOmni.getId())){
				nombreArchivo = GeneracionArchivosOmni.Customers.getDescripcion();
			}else if(GeneracionArchivosOmni.Transactions.getId().equals(generacionArchivosOmni.getId())){
				nombreArchivo = GeneracionArchivosOmni.Transactions.getDescripcion();
			}else if(GeneracionArchivosOmni.Accounts.getId().equals(generacionArchivosOmni.getId())){
				nombreArchivo = GeneracionArchivosOmni.Accounts.getDescripcion();
			}else if(GeneracionArchivosOmni.LookUp.getId().equals(generacionArchivosOmni.getId())){
				nombreArchivo = GeneracionArchivosOmni.LookUp.getDescripcion();
			}else if(GeneracionArchivosOmni.Branches.getId().equals(generacionArchivosOmni.getId())){
				nombreArchivo = GeneracionArchivosOmni.Branches.getDescripcion();
			}else if(GeneracionArchivosOmni.Totalizador.getId().equals(generacionArchivosOmni.getId())){
				nombreArchivo = GeneracionArchivosOmni.Totalizador.getDescripcion();
			}
			
			return nombreArchivo+""+Parser.obtenerfechaXarchivo(fechaNombreArchivo);
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "obtenerNombreArchivo.");
		}
	}
	public static String obtenerNombreArchivoFinasist(ArchivosOmniFinasist generacionArchivosOmni,Date fechaNombreArchivo)throws FinanMadridException{
		try {
			Calendar c = Calendar.getInstance();
			Date now = c.getTime();
			c.add(Calendar.DATE, -1);
			Date nowMinus15 = c.getTime();
			
			String nombreArchivo = "";
			if(ArchivosOmniFinasist.Addresses.getId().equals(generacionArchivosOmni.getId())){
				nombreArchivo = ArchivosOmniFinasist.Addresses.getDescripcion();
			}else if(ArchivosOmniFinasist.Customers.getId().equals(generacionArchivosOmni.getId())){
				nombreArchivo = ArchivosOmniFinasist.Customers.getDescripcion();
			}else if(ArchivosOmniFinasist.Transactions.getId().equals(generacionArchivosOmni.getId())){
				nombreArchivo = ArchivosOmniFinasist.Transactions.getDescripcion();
			}else if(ArchivosOmniFinasist.Accounts.getId().equals(generacionArchivosOmni.getId())){
				nombreArchivo = ArchivosOmniFinasist.Accounts.getDescripcion();
			}else if(ArchivosOmniFinasist.LookUp.getId().equals(generacionArchivosOmni.getId())){
				nombreArchivo = ArchivosOmniFinasist.LookUp.getDescripcion();
			}else if(ArchivosOmniFinasist.Branches.getId().equals(generacionArchivosOmni.getId())){
				nombreArchivo = ArchivosOmniFinasist.Branches.getDescripcion();
			}else if(ArchivosOmniFinasist.Totalizador.getId().equals(generacionArchivosOmni.getId())){
				nombreArchivo = ArchivosOmniFinasist.Totalizador.getDescripcion();
			}
			
			return nombreArchivo+""+Parser.obtenerfechaXarchivo(fechaNombreArchivo);
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "obtenerNombreArchivo.");
		}
	}
	
	
	
	private static String obtenerfechaXarchivo(Date fecha)throws FinanMadridException{
		try {
			int mes = 0;
			Integer dia = 0;
			int anio = 0;
			String diaCadena = "";
			String mesCadena = "";
			
			Calendar ca = Calendar.getInstance();
			if(fecha != null){
				ca.setTime(fecha);
				ca.add(Calendar.DATE, -1);
				dia  = ca.get(Calendar.DATE);
				mes =  ca.get(Calendar.MONTH);
				anio = ca.get(Calendar.YEAR);
				mesCadena = Parser.obtenerAbreviaturaMesIngles(mes);
			}else{
				mes = ca.get(Calendar.MONTH);
				ca.add(Calendar.DATE, -1);
				dia  = ca.get(Calendar.DATE);
				mes =  ca.get(Calendar.MONTH);
				anio = ca.get(Calendar.YEAR);
				mesCadena = Parser.obtenerAbreviaturaMesIngles(mes);
			}
			
			diaCadena = dia.toString(); 
			if(diaCadena.length()<=1){
				diaCadena = "0"+diaCadena;
			}
			
			return diaCadena+""+mesCadena+""+anio;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "obtenerfechaXarchivo.");
		}
	} 

	public static int obtenerDiaSemanaXentero(Date fecha){
		GregorianCalendar cal= new GregorianCalendar();
		cal.setTime(fecha);
		return cal.get(Calendar.DAY_OF_WEEK);
	}
	
	/**
	 * obtener dias de la semana en descripcion parametrizado x dato entero
	 * @param dia
	 * @return
	 */
	public static String obtenerDiaSemana(int dia){
		if(dia == 1) return "DOMINGO";
		if(dia == 2) return "LUNES";
		if(dia == 3) return "MARTES";
		if(dia == 4) return "MIERCOLES";
		if(dia == 5) return "JUEVES";
		if(dia == 6) return "VIERNES";
		if(dia == 7) return "SABADO";
		return "";
	}
	
    /**
     * sumar meses a la fecha parametrizada
     * @param fecha
     * @param mes
     * @return
     */
	public static Date obtenerFechaSumandoMes(Date fecha, Long mes){
		Calendar calendar = Calendar.getInstance();
		calendar.setTime(fecha);
		calendar.add(Calendar.MONTH,mes.intValue());
		return calendar.getTime();
	}
		

	public static Long sumarRestarDiasFecha(Date fecha){	
		long aniosTotal;
		Calendar parametro = Calendar.getInstance();
		parametro.setTime(fecha);
	    Calendar today = Calendar.getInstance();
	    long diff_year = today.get(Calendar.YEAR) - parametro.get(Calendar.YEAR);
	    long diff_month = today.get(Calendar.MONTH) - parametro.get(Calendar.MONTH);
	    long diff_day = today.get(Calendar.DAY_OF_MONTH) - parametro.get(Calendar.DAY_OF_MONTH);
	    //Si está en ese año pero todavía no los ha cumplido (NEGATIVOS [ya cumplen anios])
	    
	    if(diff_day == 0 && diff_month < 0 ){//  	   [mes menor y dia igual-->distancia positiva]
	    	diff_year = diff_year - 1;
	    	aniosTotal = diff_year;
	    }else if(diff_day > 0 && diff_month < 0 ){//   [mes menor y dia menor-->distancia positiva]
	    	diff_year = diff_year - 1;
	    	aniosTotal = diff_year;
	    }else if(diff_day < 0 && diff_month < 0 ){//   [mes menor y dia mayor-->distancia positiva]
	    	diff_year = diff_year - 1;
	    	aniosTotal = diff_year;
	    }else if(diff_day < 0 && diff_month == 0 ){//  [mismo mes; dia menor-->distancia positiva]
	    	diff_year = diff_year - 1;
	    	aniosTotal = diff_year;
	    }else{
	    	aniosTotal = diff_year;
	    }
	    return aniosTotal;
		
	}
		 
	public static Date obtenerFormatoDiagonales(String date){
		return mkDate(date, "dd/MM/yyyy");

	}

	public static Date sumarRestarDiasFecha(Date fecha, int dias){
	       Calendar calendar = Calendar.getInstance();
	       calendar.setTime(fecha);
	       calendar.add(Calendar.DAY_OF_YEAR, dias);  
	       return calendar.getTime(); 
	}
		
	public static Date mkDateHoraMinutos(String date){
		return mkDate(date, "dd/MM/yyyy hh:mm");
	}
	
	/**
	 * obtener diferencia de dos fechas
	 * @param fechaMayor
	 * @param fechaMenor
	 * @return
	 */
	public static int obtenerDiferenciaDias(Date fechaMayor, Date fechaMenor) {
		long diferenciaEn_ms = fechaMayor.getTime() - fechaMenor.getTime();
		long dias = diferenciaEn_ms / (1000 * 60 * 60 * 24);
		return (int) dias;
	}
	
	/**
	 * obtener diferenciaa de dos fechas (con considerar sabados o domingos)
	 * @param fechaInicia
	 * @param fechaFinaliza
	 * @return
	 */
	public static int getDiasHabiles(Date fechaInicia, Date fechaFinaliza) {
		
		   Calendar fechaInicial= new GregorianCalendar();
		   Calendar fechaFinal= new GregorianCalendar();
		   fechaInicial.setTime(fechaInicia);
		   fechaFinal.setTime(fechaFinaliza);
		    
		   int diffDays= 0;
		    
		       //mientras la fecha inicial sea menor o igual que la fecha final se cuentan los dias
		       while (fechaInicial.before(fechaFinal) || fechaInicial.equals(fechaFinal)) {
		    
		                   //si el dia de la semana de la fecha minima es diferente de sabado o domingo
		                   if ((fechaInicial.get(Calendar.DAY_OF_WEEK) != Calendar.SUNDAY) ) {
		                	   		if((fechaInicial.get(Calendar.DAY_OF_WEEK) != Calendar.SATURDAY)){
		                	   			//se aumentan los dias de diferencia entre min y max
		                	   			diffDays++;
		     		           }
		                	   
		                   }
		                   //se suma 1 dia para hacer la validacion del siguiente dia.
		                   fechaInicial.add(Calendar.DATE, 1);
		    
		               }
		    
		         return diffDays;
	}
	
	
	
	public static void ordenarListaAsenta(List<ClaveDescripcion> lnv, boolean titulo) {
		if (lnv == null || lnv.isEmpty())
			return;
		List<String> order = new ArrayList<String>();
		for (ClaveDescripcion nv : lnv) {
			order.add(nv.getNombre() + "#" + nv.getValor());
		}
		Collections.sort(order);
		lnv.clear();
//		if (titulo)
//			lnv.add(new ClaveDescripcion("Seleccione", ""));
		for (String vo : order) {
			String data[] = vo.split("#");
			if (data.length != 2)
				continue;
			String clave = data[1];
			String descripcion = data[0];
			lnv.add(new ClaveDescripcion(Long.parseLong(clave), descripcion));
		}
	}
	
	/**
	 * remover espacios intermedios en String
	 * @param texto
	 * @return
	 */
    public String quitaEspacios(String texto) {
        java.util.StringTokenizer tokens = new java.util.StringTokenizer(texto);
        StringBuilder buff = new StringBuilder();
        while (tokens.hasMoreTokens()) {
            buff.append(" ").append(tokens.nextToken());
        }
        return buff.toString().trim();
    }
	
    
    public static Date obtenerFechaFormatoDiagonales(String dateInString) throws FinanMadridException {
    	try {
    		Date date = null;
    		
    		if (StringUtils.isNotBlank(dateInString)){
		    	SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
				date = formatter.parse(dateInString);
    		}
			return date;
			
    	} catch (Exception e) {
    		throw new FinanMadridException(e,"error.general","Al obtener formato fecha con diagonales "+dateInString);
    	}
    	
    }
    
	
	static public Date datConvierteFecha(String fecha) throws ParseException {
		
		SimpleDateFormat dateParser = new SimpleDateFormat("dd/mm/yyyy");
		// Parsing the date
		Date date = dateParser.parse(fecha);
		
		return date;
		
	}
    
    /**
     * nos devuelve verdadero en caso de que la cadena este limpia y el archivo pueda ser utilizado para
     * la subida a los servicios de DOCUMENTUM
     * @param nombreArchivoConExtension
     * @return
     */
	static public boolean validarNombreArchivo(String nombreArchivoConExtension){
		String nombreArchivoSinExtension = nombreArchivoConExtension;
		nombreArchivoSinExtension = nombreArchivoSinExtension.substring(0,nombreArchivoSinExtension.lastIndexOf("."));
		
		java.util.regex.Pattern p = java.util.regex.Pattern.compile("[$%&/\\\\='´´+{}¿!¡;,:.?#@()]");
		Matcher m = p.matcher(nombreArchivoSinExtension);
		if (m.find()){
			return false;
		}else{
			//System.out.print("es cadena limpia");
			return true;
		}
		
	} 
	
	/**
	 * Regresa un Lista de longs recibiendo como insumo una cadena de numeros se parados por comas
	 * 
	 * Ej.  12,3,4,5,123
	 * 
	 * @param se
	 * @return
	 */
	public static List<Long> cadenaAListaLongs(String param) {
		
		List<Long> numerosList= new ArrayList<Long>();
		String sids[] = param.split(",");
		for(String sid : sids) {
			if (StringUtils.isNotBlank(sid)){
				Long id = Parser.mkLong(sid);
				if(id != null) {
					numerosList.add(id);
				}
			}
		}
		return numerosList;
		
	}
	
	
	
	public static Long diferenciaMesesFecha(Date fechaInicial, Date fechaFinal){
		Calendar inicio = new GregorianCalendar();
        Calendar fin = new GregorianCalendar();
        inicio.setTime(fechaInicial);
        fin.setTime(fechaFinal);
        int difA = fin.get(Calendar.YEAR) - inicio.get(Calendar.YEAR);
        int difM = difA * 12 + fin.get(Calendar.MONTH) - inicio.get(Calendar.MONTH);
        System.out.println(difM);
		return new Long(difM);
	}
	
	public static String eliminarUltimoCaracter(String cadena,char caracter) {
		return cadena.substring(0, cadena.length() - 1);
	}
		
	 public static Date obtenerFechaEntrada(Date fecha){
		 Calendar calendar = Calendar.getInstance();
		 calendar.setTime(fecha);
		 calendar.set(Calendar.DATE, 1);
		 return calendar.getTime();
	 }
	 
	 public static Date obtenerFechaFin(Date fechaInicio) {
			try {
				Date fechaFin = new Date();
				
				long day = FechaUtil.obtenerDia(fechaInicio);
				if (day < 24) {
					fechaFin = FechaUtil.ultimoDiaMes(fechaInicio);
				} else {
					fechaFin = FechaUtil.sumarMeses(fechaInicio, 1);
					fechaFin = FechaUtil.ultimoDiaMes(fechaFin);
				}
				
				return fechaFin;
			} catch (Exception e) {
				e.printStackTrace();
			}
			return fechaInicio;
		}
	 
	 public static Date obtenerFechaFinReestructura(Date fechaInicio) {
			try {
				Date fechaFin = new Date();
				fechaFin = FechaUtil.ultimoDiaMes(fechaInicio);
				return fechaFin;
			} catch (Exception e) {
				e.printStackTrace();
			}
			return fechaInicio;
		}
	 

	 public static boolean contieneSoloLetras(String cadena) {
		    for (int x = 0; x < cadena.length(); x++) {
		        char c = cadena.charAt(x);
		        // Si no está entre a y z, ni entre A y Z, ni es un espacio
		        if (!((c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z') || c == ' ')) {
		            return false;
		        }
		    }
		    return true;
	}
	 
	 
	 public static boolean isNumericEntero(String s){
	        if (s == null || s.equals("")) {
	            return false;
	        }
	 
	        for (int i = 0; i < s.length(); i++)
	        {
	            char c = s.charAt(i);
	            if (c < '0' || c > '9') {
	                return false;
	            }
	        }
	        return true;
	    }
	 
	 
	 public static boolean isNumericDecimal(String cad){
		 try
		 {
		   Double.parseDouble(cad);
		   return true;
		 }catch(NumberFormatException nfe){
		   return false;
		 }
	 }
	 

	 /**
	  * determina con boolean si es numero entero o decimal
	  * @param strNumero
	  * @return
	  */
	 public static boolean esDecimal(String strNumero) {
	    	
	        boolean existePunto;
	        int cantidadDigitos;
	        int cantidadDigitosEnteros;
	        int cantidadDigitosDecimales;
	        int posicionDelPunto;
	        String parteEntera;
	        String parteDecimal;
	    	 
	        existePunto = false;
	        cantidadDigitos = strNumero.length();
	        cantidadDigitosEnteros = 0;
	        cantidadDigitosDecimales = 0;
	        posicionDelPunto = 0;
	        parteEntera = "";
	        parteDecimal = "";
	        boolean respuesta = true;
	 
	        existePunto = strNumero.contains(".");
	 
	        if (existePunto) {
	            posicionDelPunto = strNumero.indexOf('.');
	        } else {
	            respuesta = false; //Si no hay punto; no es decimal
	        }
	 
	        if (posicionDelPunto == strNumero.length() - 1 || posicionDelPunto == 0) {
	            //Si el punto esta al final o al principio no es un decimal
	            respuesta = false;
	        }
	 
	        //Guardar la parte entera en una variable
	        parteEntera = strNumero.substring(0, posicionDelPunto);
	 
	        for (int i = 0; i < parteEntera.length(); i++) {
	            //Si alguno de los caracteres de la parte entera no son digitos no es decimal
	            if (!Character.isDigit(parteEntera.charAt(i))) {
	                respuesta = false;
	            }
	        }
	 
	        parteDecimal = strNumero.substring(posicionDelPunto+1, strNumero.length());
	 
	        for (int i = 0; i < parteDecimal.length(); i++) {
	            //Si alguno de los caracteres de la parte decimal no es un digito no es decimal
	            //Incluye el caso en el que la cadena tenga dos o mas puntos
	            if (!Character.isDigit(parteDecimal.charAt(i))) {
	                respuesta = false;
	            }
	        }
	 
	        cantidadDigitosEnteros = parteEntera.length();
	        cantidadDigitosDecimales = parteDecimal.length();
	 
	        return respuesta;
	    }
	 
	 
		public static boolean validaFormatoFecha(String dato){
		      boolean resultado= false;
		      java.util.regex.Pattern p = java.util.regex.Pattern.compile("[0-9]{2}/[0-9]{2}/[0-9]{4}");
		      Matcher m = p.matcher(dato);
		      if (m.find())
		        resultado = true;
		      return resultado; 
		}
		
		
		public static void validarCadenaOpers(String cadenaOpers) throws ValidationException {
			String valida = null;
			cadenaOpers.trim();
			String[] arregloOpers = cadenaOpers.split(",");
			
			if(arregloOpers.length==0){
				valida = "El campo operaciones no puede ser vacio"; 
			}
			else if(arregloOpers.length==1){
				try{
					Long.parseLong(cadenaOpers.trim());
				}catch(Exception e){
					valida = "Se esperaba un numero";
					e.printStackTrace();
				}
			}else if(arregloOpers.length>1){
				for(int i = 0 ; i<arregloOpers.length; i++){
					try{
						Long.parseLong(arregloOpers[i].trim());
					}catch(Exception e){
						valida = "Alguno de los valores no es un numero";
						e.printStackTrace();
						break;
					}
				}
			}
			
			if (Str.tieneValor(valida)){
				throw new ValidationException("error.validacion",valida);
			}
		}
	 
}

