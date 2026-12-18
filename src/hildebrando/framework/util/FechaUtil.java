package hildebrando.framework.util;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Locale;
import java.util.StringTokenizer;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.exceptions.FinanMadridException;


public class FechaUtil {

	// Atributos ------------------------------------------
	private static FechaUtil fechaUtil = null;
	public static Locale DEFAULT_LOCALE = new Locale("es", "MX");
	private static SimpleDateFormat sDF;
	/** Contiene el Formato de la fecha a usar **/
	private String formatoFecha;
	private boolean stringFechaNull = true;
	/** Contiene la fecha creada **/
	private Date Fecha;
	private java.util.Date dt2;
	private static final long ANIO = 1000 * 60 * 60 * 24 * 365L;
	private static final long MES = 1000 * 60 * 60 * 24 * 30L;
	private static final long MILLSECS_POR_DIA = 24 * 60 * 60 * 1000;

	// Metodos -----------------------------------------
	/**
	 * Method <b>getInstance</b>
	 * 
	 * @return FechaUtil
	 */
	public static FechaUtil getInstance() {
		if (fechaUtil == null) {
			fechaUtil = new FechaUtil();
		}
		return fechaUtil;
	}// fin del metodo getInstance

	/**
	 * Method <b>getDEFAULT_LOCALE</b>
	 * 
	 * @return Locale
	 */
	public Locale getDEFAULT_LOCALE() {
		return DEFAULT_LOCALE;
	}

	/**
	 * Method <b>setDefaulLocale</b>
	 * 
	 * @param languaje
	 *            , country
	 */
	public void setDefaulLocale(String language, String country) {
		DEFAULT_LOCALE = new Locale(language, country);
	}

	/**
	 * Method <b>getTimestamp</b>
	 * 
	 * @author JESUSECHN
	 * @return Timestamp
	 */
	public Timestamp getTimestamp() {
		Timestamp timeStampDate = new Timestamp(Fecha.getTime());
		return timeStampDate;
	}

	/**
	 * Method <b>getTimestamp</b>
	 * 
	 * @author JESUSECHN
	 * @param date
	 * @return Timestamp
	 */
	public static Timestamp getTimestamp(Date date) {
		Timestamp timeStampDate = new Timestamp(date.getTime());
		return timeStampDate;
	}

	/**
	 * Constructor que inicializa el formato de la fecha cuando se es
	 * instanciada, por default ser&aacute; dd/MM/yyyy kk:mm:ss
	 **/

	/**
	 * Method <b>getFechaFormateada</b>
	 * 
	 * @author JESUSECHN
	 * @return String
	 */
	public static synchronized String getFechaFormateada(final String formato, final Locale local) {
		sDF = new SimpleDateFormat(formato, local);
		return sDF.format(new Date());
	}
	
	

	

	/**
	 * Method <b>getFechaFormateada</b>
	 * 
	 * @author JESUSECHN
	 * @return String
	 */
	public static synchronized String getFechaFormateada(final String formato) {
		sDF = new SimpleDateFormat(formato, DEFAULT_LOCALE);
		return sDF.format(new Date());
	}

	/**
	 * Method <b>getFechaFormateada</b>
	 * 
	 * @return String
	 * @param fecha
	 *            , formato, local
	 */
	public static synchronized String getFechaFormateada(final Date fecha, final String formato, final Locale local) {
		sDF = new SimpleDateFormat(formato, local);
		return sDF.format(fecha);
	}

	/**
	 * Method <b>getFechaFormateada</b>
	 * 
	 * @return String
	 * @param fecha
	 *            , formato, local
	 */
	public static synchronized String getFechaFormateada(final Date fecha, final String formato) {
		sDF = new SimpleDateFormat(formato, DEFAULT_LOCALE);
		return sDF.format(fecha);
	}

	/**
	 * Method <b>FechaUtil</b>
	 */
	public FechaUtil() {
		this.formatoFecha = "dd/MM/yyyy"; // kk:mm:ss";
	}

	/**
	 * Method <b>setFormato</b> Coloca el nuevo formato de fecha a usar
	 * 
	 * @param Formato
	 *            de fecha
	 **/
	public void setFormato(final String Formato) {
		this.formatoFecha = Formato;
	}

	/**
	 * Method <b>getFormato</b> Retorna el Formato que se a estado usando
	 * 
	 * @return Formato
	 **/
	public String getFormato() {
		return this.formatoFecha;
	}

	/**
	 * Method <b>setFecha</b> Inserta la fecha
	 * 
	 * @param Date
	 *            Fecha
	 **/
	public void setFecha(final Date Fec) {
		this.Fecha = Fec;
	}

	/**
	 * Method <b>setNow</b>
	 */
	public void setNow() {
		this.Fecha = new Date();
	}

	/**
	 * Method <b>setNow</b>
	 * 
	 * @return Date
	 */
	public Date getFechaDate() {
		return this.Fecha;
	}

	/**
	 * Method <b>getFechaHastaReporte</b>
	 * 
	 * @return String
	 * @param fechaConsulta
	 */
	public String getFechaHastaReporte(String fechaConsulta) {
		setFecha(fechaConsulta);
		Calendar calResultado = Calendar.getInstance();
		calResultado.setTime(new Date());
		if (this.getMonth() != calResultado.get(Calendar.MONTH) || this.getYear() != calResultado.get(Calendar.YEAR)) {
			calResultado.set(this.getYear(), this.getMonth(), this.getLastDay());
		}
		this.Fecha = calResultado.getTime();
		return getFecha();
	}// fin del metodo getFechaHastaReporte

	/**
	 * Method <b>setFecha</b> Inserta la fecha pero deber&aacute; de respetar el
	 * formato de la fecha para que no marque una Exception
	 * 
	 * @param Date
	 *            Fecha
	 **/
	public void setFecha(final String lFecha) {
		if (lFecha != null) {
			SimpleDateFormat lsdfFecha = new SimpleDateFormat(this.formatoFecha, DEFAULT_LOCALE);
			this.Fecha = lsdfFecha.parse(lFecha, new ParsePosition(0));
		} else {
			this.Fecha = null;
		}
	}// fin del metodo setFecha

	/**
	 * Method <b>getFecha</b> Obtiene la fecha en el formato solicitado
	 * 
	 * @param Formato
	 * @return String Fecha
	 **/
	public String getFecha(final String Formato) {
		SimpleDateFormat NewFecha = new SimpleDateFormat(Formato, DEFAULT_LOCALE);
		return (NewFecha.format(this.Fecha));
	}

	/**
	 * Method <b>getFecha</b> Obtiene la fecha en el formato que a sido
	 * configurado previamente
	 * 
	 * @author JESUSECHN
	 * @param Formato
	 * @return String Fecha
	 **/
	public String getFecha() {
		if (this.Fecha != null) {
			final SimpleDateFormat NewFecha = new SimpleDateFormat(this.formatoFecha, DEFAULT_LOCALE);
			return NewFecha.format(this.Fecha);
		} else {
			return new String();
		}
	}// fin del metodo getFecha

	/**
	 * Method <b>cambiaFormatoFecha</b> Realiza el cambio de formato de una
	 * fecha establecida
	 * 
	 * @author JESUSECHN
	 * @param String
	 *            fmtoOriginal Contiene el formato original la fecha a
	 *            transformar
	 * @param String
	 *            fmtoNuevo Contiene el formato al que se desea cambiar
	 * @param String
	 *            fechaCambia Fecha que se va a transformar
	 * @return String Fecha Transformada
	 **/
	public static String cambiaFormatoFecha(final String fmtoOriginal, final String fmtoNuevo, final String fechaCambia) {
		// "yyMMdd" //"dd/MM/yyyy"
		SimpleDateFormat fmtoFechaActual = new SimpleDateFormat(fmtoOriginal, DEFAULT_LOCALE);
		java.util.Date lfecOriginal = fmtoFechaActual.parse(fechaCambia, new ParsePosition(0));
		SimpleDateFormat fechaNueva = new SimpleDateFormat(fmtoNuevo, DEFAULT_LOCALE);
		return (fechaNueva.format(lfecOriginal));
	}

	/**
	 * Method <b>obtenerSemanasMes</b>
	 */
	public void obtenerSemanasMes() {
	}

	/**
	 * Method <b>getFechaHoy</b> Regresa la fecha del Sistema
	 * 
	 * @return fecha del sistema
	 **/
	public String getFechaHoy() {
		SimpleDateFormat NewFecha = new SimpleDateFormat(this.formatoFecha, DEFAULT_LOCALE);
		return (NewFecha.format(new Date()));
	}

	/**
	 * Method <b>getFechaHoy</b> Regresa la fecha del Sistema con un formato
	 * 
	 * @return fecha del sistema
	 **/
	public String getFechaHoy(final String formato) {
		SimpleDateFormat NewFecha = new SimpleDateFormat(formato, DEFAULT_LOCALE);
		return (NewFecha.format(new Date()));
	}

	/**
	 * Method <b>getFechaAyer</b> Regresa la fecha de un dia anterior al del
	 * Sistema
	 * 
	 * @author JESUSECHN
	 * @return String
	 **/
	public String getFechaAyer() {
		String lstrFormato = this.formatoFecha;
		this.formatoFecha = "yyyy D";
		int liDia = (new Integer(this.getFechaHoy().substring(4).trim())).intValue() - 1;
		String fechaHoy = this.getFechaHoy().substring(0, 4) + " " + liDia;
		this.setFecha(fechaHoy);
		this.setFormato(lstrFormato);
		return getFecha();
	}

	/**
	 * Method <b>comparaFecha</b> Compara Fecha
	 * 
	 * @param String
	 *            Fecha1 Base
	 *@param String
	 *            Formato de la Fecha1
	 *@param String
	 *            Fecha2 a Comparar
	 *@param String
	 *            Formato de la Fecha2
	 *@author JESUSECHN
	 *@return int 0 si son iguales, n&uacute;mero negativo si es menor,
	 *         n&uacute;mero positivo si es mayor
	 **/
	public int comparaFecha(final String lstrFec1, final String lstrFormato1, final String lstrFec2, final String lstrFormato2) {
		FechaUtil lobjFec1 = new FechaUtil();
		FechaUtil lobjFec2 = new FechaUtil();

		lobjFec1.setFormato(lstrFormato1);
		lobjFec1.setFecha(lstrFec1);

		lobjFec2.setFormato(lstrFormato2);
		lobjFec2.setFecha(lstrFec2);
		return (lobjFec1.getFechaDate().compareTo(lobjFec2.getFechaDate()));
	}

	/**
	 * Method <b>comparaFecha</b> Compara Fecha
	 * 
	 * @param Date
	 *            Fecha a comparar con este Objeto
	 * 
	 *@return int 0 si son iguales, n&uacute;mero negativo si es menor,
	 *         n&uacute;mero positivo si es mayor
	 **/
	public int comparaFecha(final Date lobjFecha) {
		return (this.getFechaDate().compareTo(lobjFecha));
	}

	/**
	 * Method <b>getNumDays</b> Obtiene el número de dias entre dos fechas
	 * 
	 * @param Date
	 *            Fecha Inicial
	 *@param Date
	 *            Fecha Final
	 *@author JESUSECHN
	 *@return long Número de días entre las 2 fechas
	 **/
	public long getNumDays(final Date fecIni, final Date fecFin) {
		int oneMinute = 60 * 1000;
		int oneHour = oneMinute * 60;
		int oneDay = oneHour * 24;
		long diff = fecFin.getTime() - fecIni.getTime();
		if (diff >= oneDay) {
			diff = diff / oneDay;
			return diff + 1;
		} else {
			return 0;
		}
	}

	/**
	 * Method <b>getMonth</b> Obtiene el dia de la semana para una fecha
	 * 
	 *@param Date
	 *            Fecha
	 *@author JESUSECHN
	 *@return int Número de día de la semana 0-Domingo, 6-Sábado
	 **/
	public int getMonth() {
		Calendar fecha = Calendar.getInstance();
		fecha.setTime(this.Fecha);
		return fecha.get(Calendar.MONTH);
	}

	/**
	 * Method <b>getYear</b> Obtiene el dia de la semana para una fecha
	 * 
	 *@param Date
	 *            Fecha
	 *@author JESUSECHN
	 *@return int Número de día de la semana 0-Domingo, 6-Sábado
	 **/
	public int getYear() {
		if (this.Fecha != null) {
			Calendar fecha = Calendar.getInstance();
			fecha.setTime(this.Fecha);
			return fecha.get(Calendar.YEAR);
		} else {
			return 0;
		}
	}

	/**
	 * Method <b>getDia</b>
	 * 
	 * @return int
	 */
	public int getDia() {
		if (this.Fecha != null) {
			Calendar fecha = Calendar.getInstance();
			fecha.setTime(this.Fecha);
			return fecha.get(Calendar.DAY_OF_MONTH);
		} else {
			return 0;
		}
	}

	/**
	 * Method <b>getHora</b>
	 * 
	 * @return int
	 */
	public int getHora() {
		if (this.Fecha != null) {
			Calendar fecha = Calendar.getInstance();
			fecha.setTime(this.Fecha);
			return fecha.get(Calendar.HOUR_OF_DAY);
		} else {
			return 0;
		}
	}

	/**
	 * Method <b>getMinuto</b>
	 * 
	 * @return int
	 */
	public int getMinuto() {
		if (this.Fecha != null) {
			Calendar fecha = Calendar.getInstance();
			fecha.setTime(this.Fecha);
			return fecha.get(Calendar.MINUTE);
		} else {
			return 0;
		}
	}

	/**
	 * Method <b>getHoraString</b>
	 * 
	 * @return String
	 */
	public String getHoraString() {
		int hora = getHora();
		if (hora < 10) {
			return "0" + Integer.toString(hora);
		} else {
			return Integer.toString(hora);
		}
	}

	/**
	 * Method <b>getMinutoString</b>
	 * 
	 * @return String
	 */
	public String getMinutoString() {
		int minuto = getMinuto();
		if (minuto < 10) {
			return "0" + Integer.toString(minuto);
		} else {
			return Integer.toString(minuto);
		}
	}

	/**
	 * Method <b>getDayOfWeek</b> Obtiene el dia de la semana para una fecha
	 * 
	 *@param Date
	 *            Fecha
	 *@author JESUSECHN
	 *@return int Número de día de la semana 0-Domingo, 6-Sábado
	 **/
	public int getDayOfWeek(final Date fecD) {
		Calendar fecha = Calendar.getInstance();
		fecha.setTime(fecD);
		return fecha.get(Calendar.DAY_OF_WEEK);
	}

	/**
	 * Method <b>getDay</b> Obtiene el dia de la semana para una fecha
	 * 
	 *@param Date
	 *            Fecha
	 *@author JESUSECHN
	 *@return int Número de día de la semana 0-Domingo, 6-Sábado
	 **/
	public int getDay(final Date fecD) {
		Calendar fecha = Calendar.getInstance();
		fecha.setTime(fecD);
		return fecha.get(Calendar.DAY_OF_MONTH);
	}

	/**
	 * Method <b>weekofYear</b> obtine las semanas de un año
	 * 
	 * @param FecD
	 * @author JESUSECHN
	 * @return int
	 * 
	 */
	public static int weekofYear(final Date fecD) {
		Calendar fecha = Calendar.getInstance();
		fecha.setTime(fecD);
		return fecha.get(Calendar.WEEK_OF_YEAR);
	}

	/**
	 * Method <b>getNumDaysNoSun</b> Obtiene el número de dias entre dos fechas
	 * sin contar los domingos
	 * 
	 * @author JESUSECHN
	 *@param String
	 *            Fecha Inicial
	 *@param String
	 *            Fecha Final
	 * 
	 *@return long Número de días sin contar los domingos
	 **/
	public long getNumDaysNoSun(final String lstrFecI, final String lstrFecF) {
		SimpleDateFormat lsdfFecha = new SimpleDateFormat("dd/MM/yyyy", DEFAULT_LOCALE);
		java.util.Date fecIni = lsdfFecha.parse(lstrFecI, new ParsePosition(0));
		java.util.Date fecFin = lsdfFecha.parse(lstrFecF, new ParsePosition(0));
		long numDays = getNumDays(fecIni, fecFin);
		long numSun = (numDays / 7);
		long numOth = numDays % 7;
		int nDayWk = getDayOfWeek(fecIni);
		int numDysForSD = 7 - nDayWk;
		if (numOth > numDysForSD) {
			numSun++;
		}
		return numDays - numSun;
	}

	/**
	 * Method <b>diferenciaDias</b> Calcula la diferencia de Dias entre una
	 * fecha NOTA: el tiempo esta en milisegundos con getTime(): long,
	 * representando los milisegundos transcurridos desde el 1/1/1970. Con lo
	 * que para restar dos fechas basta con restar los long y la diferencia son
	 * los milisegundos de diferencia, que en horas seria dividir por 3600000 y
	 * en dias en 3600000 * 24 horas
	 * 
	 * @author JESUSECHN
	 * @param clsIFecha
	 *            lobjFec Fecha a Comparar
	 * @return int Numero de Dias de Diferencia
	 **/
	public int diferenciaDias(final FechaUtil lobjFec) {
		long lDiferencia = this.Fecha.getTime() - (lobjFec.getFechaDate().getTime());
		return ((int) lDiferencia / 86400000);
	}

	/**
	 * Method <b>diferenciaDias</b> Calcula la diferencia de Dias entre una
	 * fecha NOTA: el tiempo esta en milisegundos con getTime(): long,
	 * representando los milisegundos transcurridos desde el 1/1/1970. Con lo
	 * que para restar dos fechas basta con restar los long y la diferencia son
	 * los milisegundos de diferencia, que en horas seria dividir por 3600000 y
	 * en dias en 3600000 * 24 horas
	 * 
	 * @author JESUSECHN
	 * @param Date
	 *            lobjFec Fecha a Comparar
	 * @return int Numero de Dias de Diferencia
	 **/
	public int diferenciaDias(final Date lobjFec) {
		long lDiferencia = this.Fecha.getTime() - lobjFec.getTime();
		return ((int) lDiferencia / 86400000);
	}
	
	/**
	 * Calcula la diferencia en dias de dos fechas fecha1 - fecha2, el calculo se basa en 
	 * 
	 * @param fecha1
	 * @param fecha2
	 * @return
	 */
	public static int diferenciaDias(final Date fecha1, final Date fecha2) {
				
		int dias = 0;
		if (fecha1.getTime() != fecha2.getTime()){
			long lDiferencia = fecha1.getTime() - fecha2.getTime();
			
			dias = new BigDecimal(lDiferencia).divide(new BigDecimal(MILLSECS_POR_DIA),1,RoundingMode.HALF_UP).intValue();			
		}
		return dias;				 
	}
	
	/**
	 * Calcula la diferencia en dias de dos fechas fechaIni - fechaFin
	 * Elimnando hora
	 * 
	 * @param fecha1
	 * @param fecha2
	 * @return
	 */
	public static int diferenciaDias2(Date fechaFinal, Date fechaInicial) {
		int dias = 0;
		if (fechaFinal.getTime() != fechaInicial.getTime()){
			long lDiferencia = fechaFinal.getTime() - fechaInicial.getTime();
			
			dias = new BigDecimal(lDiferencia).divide(new BigDecimal(MILLSECS_POR_DIA),1,RoundingMode.HALF_UP).intValue();			
		}
		return dias;
	}
	
	
	/**
	 *  Calcula la diferencia en meses de dos fechas fechaFin - fechaIni
	 * 
	 * @param fechaIni
	 * @param fechaFin
	 * @return
	 */
	public static int diferenciaMeses(final Date fechaIni, final Date fechaFin) {
		Calendar startCalendar = new GregorianCalendar();
		startCalendar.setTime(fechaIni);
		Calendar endCalendar = new GregorianCalendar();
		endCalendar.setTime(fechaFin);

		int diffYear = endCalendar.get(Calendar.YEAR) - startCalendar.get(Calendar.YEAR);
		int diffMonth = diffYear * 12 + endCalendar.get(Calendar.MONTH) - startCalendar.get(Calendar.MONTH);
		return diffMonth;
	}

	/**
	 * Method <b>fechaValida</b>
	 * 
	 * @author JESUSECHN
	 * @param lstrIn
	 * @return boolean
	 */
	public boolean fechaValida(final String lstrIn) {
		String fdt = "dd/MM/yyyy";
		StringTokenizer lobjST = new StringTokenizer(lstrIn, "/");
		String[] lstrTmp = new String[3];
		int i = 0;
		try {
			while (lobjST.hasMoreTokens()) {
				lstrTmp[i] = lobjST.nextToken();
				i++;
			}
			if (lstrTmp[0].length() < 1 || lstrTmp[1].length() < 1 || lstrTmp[2].length() != 4) {
				return false;
			}
			i = Integer.parseInt(lstrTmp[0]);
			i = Integer.parseInt(lstrTmp[1]);
			i = Integer.parseInt(lstrTmp[2]);
		} catch (Exception e) {
			return false;
		}
		try {
			SimpleDateFormat sdf = new SimpleDateFormat(fdt, DEFAULT_LOCALE);
			sdf.setLenient(false);
			dt2 = sdf.parse(lstrIn);
			return true;
		} catch (ParseException e) {
			return false;
		} catch (IllegalArgumentException e) {
			return false;
		}
	}// fin del metodo fechaValida

	/**
	 * Method <b>fechaValida</b>
	 * 
	 * @author JESUSECHN
	 * @param lstrIn
	 * @param fdt
	 * @return boolean
	 */
	public boolean fechaValida(final String lstrIn, final String fdt) {
		try {
			SimpleDateFormat sdf = new SimpleDateFormat(fdt, DEFAULT_LOCALE);
			sdf.setLenient(false);
			setDt2(sdf.parse(lstrIn));
			return true;
		} catch (ParseException e) {
			return false;
		} catch (IllegalArgumentException e) {
			return false;
		}
	}// fin del metodo fechaValida

	/**
	 * Method <b>comparaFechas</b>
	 * 
	 * @author JESUSECHN
	 * @param lstrFecha1
	 * @param lstrForamto1
	 * @param lstrFecha2
	 * @param lstrForamto2
	 * @return
	 */
	public long comparaFechas(final String lstrFecha1, final String lstrForamto1, final String lstrFecha2, final String lstrForamto2) {
		SimpleDateFormat lsdfFecha = new SimpleDateFormat(lstrForamto1, DEFAULT_LOCALE);
		Date ldatFecha1 = lsdfFecha.parse(lstrFecha1, new ParsePosition(0));
		lsdfFecha = new SimpleDateFormat(lstrForamto2, DEFAULT_LOCALE);
		Date ldatFecha2 = lsdfFecha.parse(lstrFecha2, new ParsePosition(0));
		return ldatFecha2.getTime() - ldatFecha1.getTime();
	}

	/**
	 * Method <b>diferenciaDias</b>
	 * 
	 * @author JESUSECHN
	 * @param lstrFecha1
	 * @param lstrForamto1
	 * @param lstrFecha2
	 * @param lstrForamto2
	 * @return long
	 */
	public long diferenciaDias(final String lstrFecha1, final String lstrForamto1, final String lstrFecha2, final String lstrForamto2) {
		SimpleDateFormat lsdfFecha = new SimpleDateFormat(lstrForamto1, DEFAULT_LOCALE);
		Date ldatFecha1 = lsdfFecha.parse(lstrFecha1, new ParsePosition(0));
		lsdfFecha = new SimpleDateFormat(lstrForamto2, DEFAULT_LOCALE);
		Date ldatFecha2 = lsdfFecha.parse(lstrFecha2, new ParsePosition(0));
		return (ldatFecha2.getTime() - ldatFecha1.getTime()) / 86400000;
	}

	/**
	 * Method <b>isDentroRango</b>
	 * 
	 * @author JESUSECHN
	 * @param lstrFecha1
	 * @param lstrForamto1
	 * @param lstrFecha2
	 * @param lstrForamto2
	 * @param lstrFecha3
	 * @param lstrForamto3
	 * @return boolean
	 */
	public boolean isDentroRango(final String lstrFecha1, final String lstrForamto1, final String lstrFecha2, final String lstrForamto2, String lstrFecha3, String lstrForamto3) {
		SimpleDateFormat lsdfFecha = new SimpleDateFormat(lstrForamto1, DEFAULT_LOCALE);
		Date ldatFecha1 = lsdfFecha.parse(lstrFecha1, new ParsePosition(0));
		lsdfFecha = new SimpleDateFormat(lstrForamto2, DEFAULT_LOCALE);
		Date ldatFecha2 = lsdfFecha.parse(lstrFecha2, new ParsePosition(0));
		lsdfFecha = new SimpleDateFormat(lstrForamto3, DEFAULT_LOCALE);
		Date ldatFecha3 = lsdfFecha.parse(lstrFecha3, new ParsePosition(0));

		if (ldatFecha3.getTime() < ldatFecha1.getTime()) {
			return false;
		}
		if (ldatFecha3.getTime() > ldatFecha2.getTime()) {
			return false;
		}
		return true;
	}

	/**
	 * Method <b>getDate</b>
	 * 
	 * @author JESUSECHN
	 * @param date
	 * @param amoutn
	 * @param field
	 * @param indicate
	 * @return Date
	 * @see Calendar
	 */
	public static Date addParamDate(final Date date, final int amount, final int field) {
		Calendar cal = Calendar.getInstance();
		try {
			cal.setTime(date);
			cal.add(field, amount);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return cal.getTime();
	}

	/**
	 * Method <b>getWeek</b> obtiene la semana de ese año si boolean es false
	 * obtiene la semana anterior
	 * 
	 * @author JESUSECHN
	 * @param date
	 * @param week
	 * @param indicate
	 * @return Date
	 */
	public Date getWeek(final Date date, final int week) {
		Calendar cal = Calendar.getInstance();
		try {
			cal.setTime(date);
			cal.add(Calendar.WEEK_OF_YEAR, week);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return cal.getTime();
	}

	/**
	 * Method <b>getNamesMonths</b>
	 * 
	 * @author JESUSECHN
	 * @param language
	 * @param country
	 * @return List<Object>
	 */
	public List<Object> getNamesMonths(String fechaInicial, String formato) {
		List<Object> lista = new ArrayList<Object>();
		final String fechaInit = fechaInicial;
		final String formatMonth = formato;

		setFecha(fechaInit);
		Calendar calendar = Calendar.getInstance();
		calendar.setTime(this.Fecha);
		sDF = new SimpleDateFormat(formatMonth, DEFAULT_LOCALE);

		for (int i = 0; i < 12; i++) {
			if (i == 0) {
				calendar.add(Calendar.MONTH, 0);
				lista.add(sDF.format(calendar.getTime()));
			} else {
				calendar.add(Calendar.MONTH, 1);
				lista.add(sDF.format(calendar.getTime()));
			}
		}
		return lista;
	}

	/**
	 * Method <b>getYears</b>
	 * 
	 * @author JESUSECHN
	 * @param language
	 * @param country
	 * @return List<Object>
	 */
	public List<Object> getYears(String initYear, String finalYear) {
		List<Object> lista = new ArrayList<Object>();
		Integer temporal = Integer.valueOf(initYear);
		Integer temporal2 = Integer.valueOf(finalYear);
		if (temporal.intValue() > temporal2.intValue()) {
			return lista;
		} else {
			int i = temporal.intValue();
			for (; i <= temporal2.intValue(); i++) {
				lista.add(new Integer(i));
			}
		}
		return lista;
	}

	/**
	 * Method <b>getYearsCat</b>
	 * 
	 * @author JESUSECHN
	 * @param language
	 * @param country
	 * @return List<Object>
	 */
	public List<Object> getYearsCat(String initYear, String finalYear) {
		List<Object> lista = new ArrayList<Object>();
		Integer temporal = Integer.valueOf(initYear);
		Integer temporal2 = Integer.valueOf(finalYear);
		if (temporal > temporal2) {
			return lista;
		} else {
			int i = temporal.intValue();
			for (; i < temporal2.intValue(); i++) {
				lista.add(new Integer(i));
			}
		}
		return lista;
	}

	/**
	 * Method <b>getYears</b>
	 * 
	 * @author JESUSECHN
	 * @param language
	 * @param country
	 * @return List<Object>
	 */
	public List<Object> getYears(String initYear, Integer numYear) {
		List<Object> lista = new ArrayList<Object>();
		Integer temporal = Integer.valueOf(initYear);
		if (numYear <= 0) {
			return lista;
		} else {
			for (int i = 0; i <= numYear.intValue(); i++) {
				if (i == 0) {
					lista.add(new Integer(temporal.intValue()));
				} else {
					temporal = new Integer(temporal.intValue() + 1);
					lista.add(temporal);
				}
			}
		}
		return lista;
	}

	/**
	 * Method <b>getMonth</b>
	 * 
	 * @author JESUSECHN
	 * @param date
	 * @param month
	 * @param indicate
	 * @return Date
	 */
	public static Date getMonth(final Date date, final int month) {
		Calendar cal = Calendar.getInstance();
		try {
			// substract months from current date using Calendar.add method
			cal.setTime(date);
			cal.add(Calendar.MONTH, month);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return cal.getTime();
	}
	
	/**
	 * 
	 * 
	 * @param date
	 * @param month
	 * @return
	 */
	public static Date sumarDias(final Date date, final int dia) {
		Calendar cal = Calendar.getInstance();
		try {
			cal.setTime(date);
			cal.add(Calendar.DAY_OF_MONTH, dia);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return cal.getTime();
	}
	
	

	/**
	 * Method <b>isStringFechaNull</b>
	 * 
	 * @return boolean
	 */
	public boolean isStringFechaNull() {
		return stringFechaNull;
	}

	/**
	 * Method <b>setStringFechaNull</b>
	 * 
	 * @param stringFechaNull
	 */
	public void setStringFechaNull(final boolean stringFechaNull) {
		this.stringFechaNull = stringFechaNull;
	}

	/**
	 * Method <b>setDt2</b>
	 * 
	 * @param dt2
	 */
	public void setDt2(java.util.Date dt2) {
		this.dt2 = dt2;
	}

	/**
	 * Method <b>getDt2</b>
	 * 
	 * @return Date
	 */
	public java.util.Date getDt2() {
		return dt2;
	}

	/**
	 * Method <b>isInMonth</b>
	 * 
	 * @param date1
	 * @param format1
	 * @param date2
	 * @param format2
	 * @return boolean
	 */
	public boolean isInMonth(String date1, String format1, String date2, String format2) {
		String fecha1 = "01/" + cambiaFormatoFecha(format1, "MM/yyyy", date1);
		String fecha2 = "01/" + cambiaFormatoFecha(format2, "MM/yyyy", date2);

		if (comparaFecha(fecha1, formatoFecha, fecha2, formatoFecha) == 0) {
			return true;
		}
		return false;
	}

	/**
	 * Method <b>fechaTimeHoy</b>
	 * 
	 * @return Timestamp
	 */
	public static Timestamp fechaTimeHoy() {
		Date date = new Date();
		Timestamp timeStampDate = new Timestamp(date.getTime());
		return timeStampDate;
	}

	/**
	 * Method <b>getLastDayCalendar</b>
	 * 
	 * @param fecha
	 * @return Calendar
	 */
	public Calendar getLastDayCalendar(String fecha) {
		Calendar calendar = Calendar.getInstance();
		SimpleDateFormat lsdfFecha = new SimpleDateFormat(formatoFecha);
		Date date = lsdfFecha.parse(fecha, new ParsePosition(0));
		calendar.setTime(date);
		int lastDate = calendar.getActualMaximum(Calendar.DATE);
		calendar.set(Calendar.DATE, lastDate);
		return calendar;
	}

	/**
	 * Method <b>getLastDayWeek</b> obtiene el dia en que cae el ultimo dia del
	 * mes
	 * 
	 * @param fecha
	 * @return int
	 */
	public int getLastDayWeek(String fecha) {
		Calendar calendar = getLastDayCalendar(fecha);
		return calendar.get(Calendar.DAY_OF_WEEK);
	}

	/**
	 * Method <b>getLastDay</b> obtiene el dia en que cae el ultimo dia del mes
	 * 
	 * @param fecha
	 * @return int
	 */
	public int getLastDay() {
		Calendar calendar = Calendar.getInstance();
		calendar.setTime(this.Fecha);
		return calendar.getActualMaximum(Calendar.DATE);
	}

	/**
	 * Method <b>getLastDay</b> obtiene el dia en que cae el ultimo dia del mes
	 * 
	 * @param fecha
	 * @return
	 */
	public int getLastDay(String fecha) {
		Calendar calendar = getLastDayCalendar(fecha);
		return calendar.getActualMaximum(Calendar.DATE);
	}

	/**
	 * @deprecated En su lugar usar: {@link #Parser.calcularEdad(Date fechaNac)}
	 */
	@Deprecated
	public static int calculaEdad(Date fNacimiento) {

		Date actual = new Date();
		SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
		String fecha = formato.format(actual);
		String[] fActual = fecha.split("/");
		fecha = formato.format(fNacimiento);
		String[] fNacim = fecha.split("/");

		int anhos = Integer.parseInt(fActual[2]) - Integer.parseInt(fNacim[2]);
		int meses = Integer.parseInt(fActual[1]) - Integer.parseInt(fNacim[1]);

		if (meses < 0) {
			anhos--;
		} else if (meses == 0) {
			int dia = Integer.parseInt(fActual[0]) - Integer.parseInt(fNacim[0]);
			if (dia > 0) {
				anhos--;
			}
		}

		return anhos;
	}

	/**
	 * @deprecated En su lugar usar: {@link #Parser.calcularEdad(Date fechaNac)}
	 */
	@Deprecated
	public static Integer calcularEdad(Date fNacimiento) {
		Long anios = new Long(((new Date()).getTime() / ANIO) - (fNacimiento.getTime() / ANIO));
		return anios.intValue();
	}

	public static Integer calcularMeses(Date fNacimiento) {
		Long meses = new Long(((new Date()).getTime() / MES) - (fNacimiento.getTime() / MES));
		return meses.intValue();
	}

	public static Integer calcularDias(Date fecha) {
		Long dias = new Long(((new Date().getTime()) - (fecha.getTime())) / MILLSECS_POR_DIA);
		return dias.intValue();
	}

	public static String formateaFechas(Date fecha, String formato) {
		SimpleDateFormat forma = new SimpleDateFormat(formato);
		return forma.format(fecha);
	}

	public static String formFechaAutorizaciones(String fecha) {
		String meses[][] = { { "ene", "01" }, { "feb", "02" }, { "mar", "03" }, { "abr", "04" }, { "may", "05" }, { "jun", "06" }, { "jul", "07" }, { "ago", "08" }, { "sep", "09" }, { "oct", "10" }, { "nov", "11" }, { "dic", "12" }, };
		String dia = fecha.substring(0, 2);
		String mes = fecha.substring(3, 6);
		String an = fecha.substring(7, 11);
		String hora = fecha.substring(12, 17);

		for (int c = 0; c < 12; c++) {
			System.out.println(meses[c][0]);
			if (meses[c][0].equals(mes.toLowerCase())) {
				mes = meses[c][1];
			}
		}
		System.out.println(mes);

		String nfecha = dia + "/" + mes + "/" + an + " " + hora;
		return nfecha;
	}
	public static String formatearFechaPeriodo(String fecha) {
		String meses[][] = { { "ENERO", "01" }, { "FEBRERO", "02" }, { "MARZO", "03" }, { "ABRIL", "04" }, { "MAYO", "05" }, { "JUNIO", "06" }, { "JULIO", "07" }, { "AGOSTO", "08" }, { "SEPTIEMBRE", "09" }, { "OCTUBRE", "10" }, { "NOVIEMBRE", "11" }, { "DICIEMBRE", "12" }, };
		String mes = fecha.substring(0, 2);
		String anio = fecha.substring(3, 7);

		for (int c = 0; c < 12; c++) {
//			System.out.println(meses[c][0]);
			if (meses[c][1].equals(mes)) {
				mes = meses[c][0];
			}
		}
//		System.out.println(mes);

		String nfecha =  " "+mes + " " + anio;
		return nfecha;
	}
	/**
	 * Regresa la fecha fin del periodo dato en formato yyyymm
	 * 
	 * @param periodo
	 * @return
	 * @throws FinanMadridException
	 */
	public static Date obtenerFechaPeriodo(String periodo) throws FinanMadridException {
		try {
			String anio = periodo.substring(0, 4);
			String mes = periodo.substring(4, 6);
			String fecha = "01/" + mes + "/" + anio;
			Calendar cal = Calendar.getInstance();
			cal.setTime(Parser.mkDate(fecha));
			cal.set(cal.get(Calendar.YEAR), cal.get(Calendar.MONTH) + 1, cal.get(Calendar.DAY_OF_MONTH));
			cal.set(cal.get(Calendar.YEAR), cal.get(Calendar.MONTH), cal.get(Calendar.DAY_OF_MONTH) - 1);
			return cal.getTime();

		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error al Obtener Combo Periodos.");
		}

	}
	
	/**
	 * Regresa la fecha menos el número de meses indicados.
	 * 
	 * @param fecRestar
	 * @param meses
	 * @return Exception
	 */
	public static Date sumarMeses(final Date fecRestar, int meses){
		
		Calendar cal = Calendar.getInstance();
		try {
			cal.setTime(fecRestar);
			cal.add(Calendar.MONTH, meses);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return cal.getTime();
	}
	
	/**
	 * 
	 * @param fechaInicial
	 * @param fechaFinal
	 * @return
	 */
	public static boolean validaFechaMayor(Date fechaInicial, Date fechaFinal) {
		return fechaInicial.compareTo(fechaFinal) > 0;
	}
	
	/**
	 * 
	 * @param fechaInicial
	 * @param fechaFinal
	 * @return
	 */
	public static boolean validaDiasAnio(Date f1, Date f2) {
		int numeroDias = 0;
		if (f1.before(f2)) {
			long f3 = f1.getTime();
			long f4 = f2.getTime();
			long resta = f4 - f3;
			double dias = Math.floor(resta / (1000 * 60 * 60 * 24));
			numeroDias = (int) dias;
		}
		if (numeroDias <= 365) {
			return true;
		} else {
			return false;
		}
	}
	
	public static boolean validaDiasParametrizados(Date f1, Date f2,int diasTotales) {
		int numeroDias = 0;
		if (f1.before(f2)) {
			long f3 = f1.getTime();
			long f4 = f2.getTime();
			long resta = f4 - f3;
			double dias = Math.floor(resta / (1000 * 60 * 60 * 24));
			numeroDias = (int) dias;
		}
		if (numeroDias <= diasTotales) {
			return true;
		} else {
			return false;
		}
	}
	
	
	/**
	 * 
	 * @param fecha
	 * @return
	 */
	public static boolean validaCalendarioDia(Date d2) {
		int diferenciaDias = 0;
		Date d1 = new Date();
		long d3 = d1.getTime();
		long d4 = d2.getTime();
		long resta = d4 - d3;
		
		double dias = Math.floor(resta / (1000 * 60 * 60 * 24));
		
		diferenciaDias = (int) dias;
		if (diferenciaDias > 0) {
			return true;
		} else {
			return false;
		}
	}
	
	
	/**
	 * 
	 * @param fecha
	 * @return
	 */
	public static boolean validaDiasCalendarioMayoresAnio(Date f1, Date f2) {
		int numeroDias = 0;
		if (f1.before(f2)) {
			long f3 = f1.getTime();
			long f4 = f2.getTime();
			long resta = f4 - f3;
			double dias = Math.floor(resta / (1000 * 60 * 60 * 24));
			numeroDias = (int) dias;
		}
		if (numeroDias < 365) {
			return false;
		} else {
			return true;
		}
	}
	
	public static int obtenerDiaDeMes(int mes, int anio) {
		
		switch(mes){
			case 1:  // Enero
			case 3:  // Marzo
			case 5:  // Mayo
			case 7:  // Julio
			case 8:  // Agosto
			case 10:  // Octubre
			case 12: // Diciembre
				return 31;
			case 4:  // Abril
			case 6:  // Junio
			case 9:  // Septiembre
			case 11: // Noviembre
				return 30;
			case 2:  // Febrero
				if (((anio%100 == 0) && (anio%400 == 0)) ||((anio%100 != 0) && (anio%  4 == 0)))
					return 29;  // Año Bisiesto
				else
					return 28;
			default:
				throw new java.lang.IllegalArgumentException("El mes debe estar entre 0 y 11");
		}
		
	}
	
	/**
	 * Regresa el dia de la fecha dada
	 * 
	 * @param mes
	 * @param anio
	 * @return
	 */
	public static int obtenerDia(Date fecha) {
		Calendar cal = Calendar.getInstance();
		cal.setTime(fecha);
		int day = cal.get(Calendar.DAY_OF_MONTH);
		return day;
	}
	
	public static int obtenerMes(Date fecha) {
		Calendar cal = Calendar.getInstance();
		cal.setTime(fecha);
		int day = cal.get(Calendar.MONTH) +1;
		return day;
	}
	
	
	public static Date ultimoDiaMes(Date fecha) {
		Calendar cal = Calendar.getInstance();
		cal.setTime(fecha);
		cal.set(Calendar.DAY_OF_MONTH, cal.getActualMaximum(Calendar.DAY_OF_MONTH));
		return cal.getTime();
	}
	
	public static Date primerDiaMes(Date fecha) {
		Calendar cal = Calendar.getInstance();
		cal.setTime(fecha);
		cal.set(Calendar.DAY_OF_MONTH, 1);		
		return cal.getTime();
	}
	
	public static boolean compararMesYAnio(Date date1, Date date2) {
		Calendar cal1 = Calendar.getInstance();
		Calendar cal2 = Calendar.getInstance();
		cal1.setTime(date1);
		cal2.setTime(date2);
		return cal1.get(Calendar.YEAR) == cal2.get(Calendar.YEAR) && cal1.get(Calendar.MONTH) == cal2.get(Calendar.MONTH);
	}
	
	/**
	 * Regresa tru si date1 es anterior date2
	 * 
	 * @param date1
	 * @param date2
	 * @return
	 */
	public static boolean anterior(Date date1, Date date2) {
		Calendar cal1 = Calendar.getInstance();
		Calendar cal2 = Calendar.getInstance();
		cal1.setTime(date1);
		cal2.setTime(date2);
		return cal1.before(cal2);
	}
	
	/**
	 * Regresa tru si date1 es anterior date2
	 * 
	 * @param date1
	 * @param date2
	 * @return
	 */
	public static boolean mismoDia(Date date1, Date date2) {
		Calendar cal1 = Calendar.getInstance();
		cal1.set(Calendar.HOUR, 0);
		cal1.set(Calendar.MINUTE, 0);
		cal1.set(Calendar.SECOND, 0);
		cal1.set(Calendar.MILLISECOND, 0);
		cal1.setTime(date1);
		
		Calendar cal2 = Calendar.getInstance();
		cal2.set(Calendar.HOUR, 0);
		cal2.set(Calendar.MINUTE, 0);
		cal2.set(Calendar.SECOND, 0);
		cal2.set(Calendar.MILLISECOND, 0);
		cal2.setTime(date2);
		
		return cal1.equals(cal2);
	}

}