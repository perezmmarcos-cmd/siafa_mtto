package hildebrando.framework.util;

/**
 * <p>Título: </p>
 *
 * <p>Descripción: </p>
 *
 * <p>Copyright: Copyright (c) 2004</p>
 *
 * <p>Empresa: </p>
 *
 * @author not attributable
 * @version 1.0
 */

import hildebrando.framework.logging.Logger;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

/**
 * <p>
 * Título: Clase Fechas.
 * </p>
 * <p>
 * Descripción: Clase que se encarga de dar formato a los datos de tipo Date
 * para la B.D.
 * </p>
 * <p>
 * Contiene los métodos strFechaDMA, strFechaMDA, strFechaMDATN,
 * </p>
 * <p>
 * strFechaDMATN, strFormateaFecha, strGetDia, strGetMes, strGetAnio,
 * datConvierteFecha,
 * </p>
 * <p>
 * datAgrega y formatParamFechas.
 * </p>
 */
public class Fechas { // extend Mensajes pero ahora se implementara lo de los
						// loger

	public Fechas() {
	}

	/**
	 * <p>
	 * Descripción: Ejecuta el método para dar formato de una fecha con el mes
	 * abreviado.
	 * </p>
	 * <p>
	 * Ejemplo: "01/ENE/2001"
	 * </p>
	 * 
	 * @param pstrFecha
	 *            Fecha a formatear.
	 * @return strFechaAux Fecha con el nuevo formato.
	 */
	static public String strFechaDMA(String pstrFecha) {
		String strFechaAux;
		String strFechaDia;
		String strFechaMes;
		String strFechaAnio;

		if (pstrFecha.equals("") || pstrFecha.equals("NULL")) {
			return "";
		}

		pstrFecha = pstrFecha.trim();

		strFechaDia = pstrFecha.substring(3, 5);
		strFechaMes = pstrFecha.substring(0, 2);
		strFechaAnio = pstrFecha.substring(6, 10);

		strFechaAux = "strFechaDia : " + strFechaDia + "\n strFechaMes :--->"
				+ strFechaMes + "\n strFechaAnio : --->" + strFechaAnio;

		String strMesAux = null;
		int intMesConv = Integer.parseInt(strFechaMes);
		switch (intMesConv) {
		case 1:
			strMesAux = "ENE";
			break;
		case 2:
			strMesAux = "FEB";
			break;
		case 3:
			strMesAux = "MAR";
			break;
		case 4:
			strMesAux = "ABR";
			break;
		case 5:
			strMesAux = "MAY";
			break;
		case 6:
			strMesAux = "JUN";
			break;
		case 7:
			strMesAux = "JUL";
			break;
		case 8:
			strMesAux = "AGO";
			break;
		case 9:
			strMesAux = "SEP";
			break;
		case 10:
			strMesAux = "OCT";
			break;
		case 11:
			strMesAux = "NOV";
			break;
		case 12:
			strMesAux = "DIC";
			break;
		}
		strFechaAux = strFechaDia + "/" + strMesAux + "/" + strFechaAnio;
		return strFechaAux;
	}

	/**
	 * <p>
	 * Descripción: Ejecuta el método para dar formato de una fecha con el mes
	 * abreviado.
	 * </p>
	 * <p>
	 * Ejemplo: "ENE/01/2001"
	 * </p>
	 * 
	 * @param pstrFecha
	 *            Fecha a formatear.
	 * @return strFechaAux Fecha con el nuevo formato.
	 */
	static public String strFechaMDA(String pstrFecha) {
		String strFechaAux;
		String strFechaDia;
		String strFechaMes;
		String strFechaAnio;

		pstrFecha = pstrFecha.trim();

		if (pstrFecha.equals("") || pstrFecha.equals("NULL")) {
			return "";
		}

		strFechaDia = pstrFecha.substring(3, 5);
		strFechaMes = pstrFecha.substring(0, 2);
		strFechaAnio = pstrFecha.substring(6, 10);
		strFechaAux = "strFechaDia : " + strFechaDia + "\n strFechaMes :--->"
				+ strFechaMes + "\n strFechaAnio : --->" + strFechaAnio;

		String strMesAux = null;
		int intMesConv = Integer.parseInt(strFechaMes);
		switch (intMesConv) {
		case 1:
			strMesAux = "ENE";
			break;
		case 2:
			strMesAux = "FEB";
			break;
		case 3:
			strMesAux = "MAR";
			break;
		case 4:
			strMesAux = "ABR";
			break;
		case 5:
			strMesAux = "MAY";
			break;
		case 6:
			strMesAux = "JUN";
			break;
		case 7:
			strMesAux = "JUL";
			break;
		case 8:
			strMesAux = "AGO";
			break;
		case 9:
			strMesAux = "SEP";
			break;
		case 10:
			strMesAux = "OCT";
			break;
		case 11:
			strMesAux = "NOV";
			break;
		case 12:
			strMesAux = "DIC";
			break;
		}
		strFechaAux = strMesAux + "/" + strFechaDia + "/" + strFechaAnio;
		return strFechaAux;
	}

	static public String strFechaMA(String pstrFecha) {
		String strFechaAux;
		String strFechaMes;
		String strFechaAnio;

		pstrFecha = pstrFecha.trim();

		if (pstrFecha.equals("") || pstrFecha.equals("NULL")) {
			return "";
		}
		strFechaMes = pstrFecha.substring(4, 6);
		strFechaAnio = pstrFecha.substring(0, 4);

		strFechaAux = "strFechaDia : " + strFechaMes + "\n strFechaAnio : --->"
				+ strFechaAnio;

		String strMesAux = null;
		int intMesConv = Integer.parseInt(strFechaMes);
		switch (intMesConv) {
		case 1:
			strMesAux = "ENERO";
			break;
		case 2:
			strMesAux = "FEBRERO";
			break;
		case 3:
			strMesAux = "MARZO";
			break;
		case 4:
			strMesAux = "ABRIL";
			break;
		case 5:
			strMesAux = "MAYO";
			break;
		case 6:
			strMesAux = "JUNIO";
			break;
		case 7:
			strMesAux = "JULIO";
			break;
		case 8:
			strMesAux = "AGOSTO";
			break;
		case 9:
			strMesAux = "SEPTIEMBRE";
			break;
		case 10:
			strMesAux = "OCTUBRE";
			break;
		case 11:
			strMesAux = "NOVIEMBRE";
			break;
		case 12:
			strMesAux = "DICIEMBRE";
			break;
		}
		strFechaAux = " " + strMesAux + " " + strFechaAnio;
		return strFechaAux;
	}

	/**
	 * <p>
	 * Descripción: Ejecuta el método para dar formato de una fecha que recibe
	 * con el
	 * </p>
	 * <p>
	 * mes abreviado y lo cambia por el mes entero.
	 * </p>
	 * <p>
	 * Ejemplo: Valor que recibe "18/ENE/2001" y regresa "01/18/2001"
	 * </p>
	 * 
	 * @param pstrFecha
	 *            Fecha a formatear.
	 * @return strFechaAux Fecha con el nuevo formato.
	 */
	static public String strFechaMDATN(String pstrFecha) {
		String strFechaAux;
		String strFechaDia;
		String strFechaMes;
		String strFechaAnio;

		pstrFecha = pstrFecha.trim();

		if (pstrFecha.equals("")) {
			return "";
		}

		strFechaDia = pstrFecha.substring(0, 2);
		strFechaMes = pstrFecha.substring(3, 6);
		strFechaAnio = pstrFecha.substring(7, 11);
		strFechaAux = "strFechaDia : " + strFechaDia + "\n strFechaMes :--->"
				+ strFechaMes + "\n strFechaAnio : --->" + strFechaAnio;

		String strMesAux = null;
		strFechaMes = strFechaMes.trim();
		if (strFechaMes.equals("ENE")) {
			strMesAux = "01";
		}
		if (strFechaMes.equals("FEB")) {
			strMesAux = "02";
		}
		if (strFechaMes.equals("MAR")) {
			strMesAux = "03";
		}
		if (strFechaMes.equals("ABR")) {
			strMesAux = "04";
		}
		if (strFechaMes.equals("MAY")) {
			strMesAux = "05";
		}
		if (strFechaMes.equals("JUN")) {
			strMesAux = "06";
		}
		if (strFechaMes.equals("JUL")) {
			strMesAux = "07";
		}
		if (strFechaMes.equals("AGO")) {
			strMesAux = "08";
		}
		if (strFechaMes.equals("SEP")) {
			strMesAux = "09";
		}
		if (strFechaMes.equals("OCT")) {
			strMesAux = "10";
		}
		if (strFechaMes.equals("NOV")) {
			strMesAux = "11";
		}
		if (strFechaMes.equals("DIC")) {
			strMesAux = "12";
		}
		strFechaAux = strMesAux + "/" + strFechaDia + "/" + strFechaAnio;
		return strFechaAux;
	}

	/**
	 * <p>
	 * Descripción: Ejecuta el método para dar formato de una fecha que recibe
	 * con el
	 * </p>
	 * <p>
	 * mes abreviado y lo cambia por el mes entero.
	 * </p>
	 * <p>
	 * Ejemplo: Valor que recibe "18/ENE/2001" y regresa "18/01/2001"
	 * </p>
	 * 
	 * @param pstrFecha
	 *            Fecha a formatear.
	 * @return strFechaAux Fecha con el nuevo formato.
	 */
	static public String strFechaDMATN(String pstrFecha) {
		String strFechaAux;
		String strFechaDia;
		String strFechaMes;
		String strFechaAnio;

		pstrFecha = pstrFecha.trim();

		if (pstrFecha.equals("") || pstrFecha.equals("NULL")) {
			return "";
		}

		strFechaDia = pstrFecha.substring(0, 2);
		strFechaMes = pstrFecha.substring(3, 6);
		strFechaAnio = pstrFecha.substring(7, 11);

		strFechaAux = "strFechaDia : " + strFechaDia + "\n strFechaMes :--->"
				+ strFechaMes + "\n strFechaAnio : --->" + strFechaAnio;
		String strMesAux = null;
		strFechaMes = strFechaMes.trim();
		if (strFechaMes.equals("ENE")) {
			strMesAux = "01";
		}
		if (strFechaMes.equals("FEB")) {
			strMesAux = "02";
		}
		if (strFechaMes.equals("MAR")) {
			strMesAux = "03";
		}
		if (strFechaMes.equals("ABR")) {
			strMesAux = "04";
		}
		if (strFechaMes.equals("MAY")) {
			strMesAux = "05";
		}
		if (strFechaMes.equals("JUN")) {
			strMesAux = "06";
		}
		if (strFechaMes.equals("JUL")) {
			strMesAux = "07";
		}
		if (strFechaMes.equals("AGO")) {
			strMesAux = "08";
		}
		if (strFechaMes.equals("SEP")) {
			strMesAux = "09";
		}
		if (strFechaMes.equals("OCT")) {
			strMesAux = "10";
		}
		if (strFechaMes.equals("NOV")) {
			strMesAux = "11";
		}
		if (strFechaMes.equals("DIC")) {
			strMesAux = "12";
		}
		strFechaAux = strFechaDia + "/" + strMesAux + "/" + strFechaAnio;
		return strFechaAux;
	}

	/**
	 * <p>
	 * Descripción: Ejecuta el método para cambiar el valor de una variable de
	 * tipo fecha
	 * </p>
	 * <p>
	 * por una de tipo string.
	 * </p>
	 * 
	 * @param pdatFecha
	 *            Fecha de tipo date.
	 * @param pstrFormato
	 *            Fecha de tipo string.
	 * @param pbollFormatLargo
	 *            Valor booleano.
	 * @return strFechaAux Fecha tipo string.
	 */
	static public String strFormateaFecha(Date pdatFecha, String pstrFormato,
			boolean pbollFormatLargo) {
		String strFechaAux = null;
//		String strFechaMDA;
		String strPatron;

		if (pdatFecha == null) { // Si viene la fecha en nulo
			return "";
		}

		if (pbollFormatLargo) {
			pstrFormato = pstrFormato.trim() + " h:mm a";
		}

		if (pstrFormato.equals("dd/MMM/yyyy")) {
			strPatron = "MM/dd/yyyy";
		} else {
			strPatron = pstrFormato;
		}

		SimpleDateFormat dateFormato = new SimpleDateFormat(strPatron);

		if (pstrFormato.equals("dd/MMM/yyyy")) {
			strFechaAux = dateFormato.format(pdatFecha);
			strFechaAux = strFechaDMA(strFechaAux);
		} else {
			strFechaAux = dateFormato.format(pdatFecha);
		}
		strFechaAux = strFechaAux.toUpperCase();
		return strFechaAux;
	}

	static public String strFormateaFechaPeriodo(Date pdatFecha) {
		String strFechaAux = null;

		if (pdatFecha == null) { // Si viene la fecha en nulo
			return "";
		}

		SimpleDateFormat dateFormato = new SimpleDateFormat("yyyyMM");

		strFechaAux = dateFormato.format(pdatFecha);
		strFechaAux = strFechaDMA(strFechaAux);

		// strFechaAux = strFechaAux.toUpperCase();
		return strFechaAux;
	}

	/**
	 * <p>
	 * Descripción: Ejecuta el método para cambiar el valor de una variable de
	 * tipo fecha
	 * </p>
	 * <p>
	 * por una de tipo string.
	 * </p>
	 * 
	 * @param pdatFecha
	 *            Fecha de tipo date.
	 * @return strFechaAux Fecha tipo string.
	 */
	static public String strFormateaFechaL(Date pdatFecha) {
		String strFechaAux = null;
//		String strFechaMDA;
//		String strPatron;
		String strFormato;

		if (pdatFecha == null) { // Si viene la fecha en nulo
			return "";
		}

		strFormato = "MM/dd/yyyy h:mm:ss a";

		SimpleDateFormat dateFormato = new SimpleDateFormat(strFormato);
		strFechaAux = dateFormato.format(pdatFecha);
		return strFechaAux;
	}

	/**
	 * <p>
	 * Descripción: Ejecuta el método para cambiar el valor de una variable de
	 * tipo fecha
	 * </p>
	 * <p>
	 * por una de tipo string.
	 * </p>
	 * 
	 * @param pdatFecha
	 *            Fecha de tipo date.
	 * @return strFechaAux Fecha tipo string.
	 */
	static public String strFormateaFechaC(Date pdatFecha) {
		String strFechaAux = null;
//		String strFechaMDA;
//		String strPatron;
		String strFormato;

		if (pdatFecha == null) { // Si viene la fecha en nulo
			return "";
		}

		strFormato = "dd/MM/yyyy";

		SimpleDateFormat dateFormato = new SimpleDateFormat(strFormato);
		strFechaAux = dateFormato.format(pdatFecha);
		return strFechaAux;
	}

	static public String strFechaSinSeparador(Date pdatFecha) {
		String strFechaAux = null;
//		String strFechaMDA;
//		String strPatron;
		String strFormato;

		if (pdatFecha == null) { // Si viene la fecha en nulo
			return "";
		}

		strFormato = "ddMMyy";

		SimpleDateFormat dateFormato = new SimpleDateFormat(strFormato);
		strFechaAux = dateFormato.format(pdatFecha);
		return strFechaAux;
	}

	/**
	 * <p>
	 * Descripción: Ejecuta el método para extraer los días a partir de la fecha
	 * del parámetro.
	 * </p>
	 * 
	 * @param pdatFecha
	 *            Fecha de tipo date.
	 * @return strDiaAux Contiene los días extraidos.
	 */
	static public String strGetDia(Date pdatFecha) {
		String strFecAux = null;
		String strDiaAux = null;
		String strFormatoAux = "dd/MM/yyyy";

		strFormatoAux = strFormatoAux.trim();

		SimpleDateFormat dateFormato = new SimpleDateFormat(strFormatoAux);
		strFecAux = dateFormato.format(pdatFecha);
		strDiaAux = strFecAux.substring(0, 2);
		strDiaAux = strDiaAux.trim();

		return strDiaAux;
	}

	/**
	 * <p>
	 * Descripción: Ejecuta el método para extraer el día de la semana en
	 * español a partir de la fecha del parámetro.
	 * </p>
	 * 
	 * @param pdatFecha
	 *            Fecha de tipo date.
	 * @param pstrFormato
	 *            Fecha de tipo string.
	 * @param pstrRegreso
	 *            Contiene el parámetro de fechas F, M, D
	 * @return straDias Contiene el día de la semana en español.
	 */
	static public String strGetFecha(java.sql.Timestamp pdatFecha,
			String pstrFormato, String pstrRegreso) {
		Calendar calendar = Calendar.getInstance();
		calendar.setTime(pdatFecha);

		String strDia = "";
		String strMes = "";
		String strHora = "";
		String strMinuto = "";
		String strRegreso = "";
		String strAMPM = "";
		String[] straDiaL = { "Domingo", "Lunes", "Martes", "Miércoles",
				"Jueves", "Viernes", "Sábado" };
		String[] straDiaC = { "DOM", "LUN", "MAR", "MIE", "JUE", "VIE", "SAB" };
		String[] straMesL = { "Enero", "Febrero", "Marzo", "Abril", "Mayo",
				"Junio", "Julio", "Agosto", "Septiembre", "Octubre",
				"Noviembre", "Diciembre" };
		String[] straMesC = { "ENE", "FEB", "MAR", "ABR", "MAY", "JUN", "JUL",
				"AGO", "SEPT", "OCT", "NOV", "DIC" };

		strMes = Integer.toString((calendar.get(Calendar.MONTH)) + 1);
		if (Integer.toString(calendar.get(Calendar.MONTH)).length() == 1) {
			strMes = "0" + (calendar.get(Calendar.MONTH) + 1);
		}

		strDia = Integer.toString(calendar.get(Calendar.DAY_OF_MONTH));
		if (Integer.toString(calendar.get(Calendar.DAY_OF_MONTH)).length() == 1) {
			strDia = "0" + calendar.get(Calendar.DAY_OF_MONTH);
		}

		strHora = Integer.toString(calendar.get(Calendar.HOUR));
		if (Integer.toString(calendar.get(Calendar.HOUR)).length() == 1) {
			strHora = "0" + calendar.get(Calendar.HOUR);
		}

		strMinuto = Integer.toString(calendar.get(Calendar.MINUTE));
		if (Integer.toString(calendar.get(Calendar.MINUTE)).length() == 1) {
			strMinuto = "0" + calendar.get(Calendar.MINUTE);
		}

		strAMPM = " PM";
		if (calendar.get(Calendar.AM_PM) == 0) {
			strAMPM = " AM";
		}

		if (pstrRegreso.equals("F")) {
			if (pstrFormato.equals("H")) {
				strRegreso = straDiaL[calendar.get(Calendar.DAY_OF_WEEK) - 1]
						+ " " + calendar.get(Calendar.DAY_OF_MONTH) + " de "
						+ straMesL[calendar.get(Calendar.MONTH)] + " de "
						+ calendar.get(Calendar.YEAR) + " a las " + strHora
						+ ":" + strMinuto + strAMPM;
			} else if (pstrFormato.equals("L")) {
				strRegreso = straDiaL[calendar.get(Calendar.DAY_OF_WEEK) - 1]
						+ " " + calendar.get(Calendar.DAY_OF_MONTH) + " de "
						+ straMesL[calendar.get(Calendar.MONTH)] + " de "
						+ calendar.get(Calendar.YEAR);
			} else if (pstrFormato.equals("C")) {
				strRegreso = strDia + "/"
						+ straMesC[calendar.get(Calendar.MONTH)] + "/"
						+ calendar.get(Calendar.YEAR);
			} else if (pstrFormato.equals("S")) {
				strRegreso = strMes + "/" + strDia + "/"
						+ calendar.get(Calendar.YEAR) + " " + strHora + ":"
						+ strMinuto;
			}

		} else if (pstrRegreso.equals("M")) {
			if (pstrFormato.equals("L")) {
				strRegreso = straMesL[calendar.get(Calendar.MONTH)];
			} else {
				strRegreso = straMesC[calendar.get(Calendar.MONTH)];
			}
		} else if (pstrRegreso.equals("D")) {
			if (pstrFormato.equals("L")) {
				strRegreso = straDiaL[calendar.get(Calendar.DAY_OF_WEEK)];
			} else {
				strRegreso = straDiaC[calendar.get(Calendar.DAY_OF_WEEK)];
			}
		}
		return strRegreso;
	}

	/**
	 * <p>
	 * Descripción: Ejecuta el método para extraer los meses a partir de la
	 * fecha del parámetro.
	 * </p>
	 * 
	 * @param pdatFecha
	 *            Fecha de tipo date.
	 * @return strMesAux Contiene los meses extraidos.
	 */
	static public String strGetMes(Date pdatFecha) {
		String strFecAux = null;
		String strMesAux = null;
		String strFormatoAux = "dd/MM/yyyy";

		strFormatoAux = strFormatoAux.trim();

		SimpleDateFormat dateFormato = new SimpleDateFormat(strFormatoAux);

		strFecAux = dateFormato.format(pdatFecha);
		strMesAux = strFecAux.substring(3, 5);
		strMesAux = strMesAux.trim();

		return strMesAux;
	}

	/**
	 * <p>
	 * Descripción: Ejecuta el método para extraer los años a partir de la fecha
	 * del parámetro.
	 * </p>
	 * 
	 * @param pdatFecha
	 *            Fecha de tipo date.
	 * @return strAnioAux Contiene los años extraidos.
	 */
	static public String strGetAnio(Date pdatFecha) {
		String strFecAux = null;
		String strAnioAux = null;
		String strFormatoAux = "dd/MM/yyyy";

		strFormatoAux = strFormatoAux.trim();

		SimpleDateFormat dateFormato = new SimpleDateFormat(strFormatoAux);

		strFecAux = dateFormato.format(pdatFecha);
		strAnioAux = strFecAux.substring(6, 10);
		strAnioAux = strAnioAux.trim();

		return strAnioAux;
	}

	/**
	 * <p>
	 * Descripción: Ejecuta el método para convertir el valor de una variable
	 * con formato de fecha
	 * </p>
	 * tipo String a una de tipo Date.
	 * 
	 * @param pstrFecha
	 *            Fecha a convertir.
	 * @param strFormato
	 *            Formato a utilizar "dd/MM/yyyy" o "MM/dd/yyyy".
	 * @return datFecha Fecha de tipo Date.
	 */
	static public Date datConvierteFecha(String pstrFecha, String strFormato) {
		Date datFecha = null;

		SimpleDateFormat dateFormat = new SimpleDateFormat(strFormato);

		try {
			datFecha = dateFormat.parse(pstrFecha);
		} catch (ParseException e) {
			Logger.log(Logger.INFO,
					"Class Fechas method datConvierteFechafomat():"
							+ e.toString());

		}
		return datFecha;
	}

	/**
	 * <p>
	 * Descripción: Ejecuta el método para agregar días, meses o años a la fecha
	 * que recibe.
	 * </p>
	 * 
	 * @param pdatFecha
	 *            Fecha que se va a calcular.
	 * @param strTipo
	 *            Indica si el cambio va hacer a los días, meses o años.
	 * @param intCantidad
	 *            Indica la cantidad a agregar, ya sea a los días, meses o años.
	 * @return datFechaCalculada Fecha calculada con base a la cantidad
	 *         requerida.
	 */
	static public Date datAgrega(Date pdatFecha, String strTipo, int intCantidad) {
		Date datFechaCalculada = null;
		Calendar FechaA = Calendar.getInstance();
		FechaA.setTime(pdatFecha);

		strTipo = strTipo.trim();

		if (strTipo.equals("D")) {
			FechaA.add(Calendar.DATE, intCantidad);
		}
		if (strTipo.equals("M")) {
			FechaA.add(Calendar.MONTH, intCantidad);
		}
		if (strTipo.equals("A")) {
			FechaA.add(Calendar.YEAR, intCantidad);
		}
		datFechaCalculada = FechaA.getTime();
		return datFechaCalculada;
	}

	/**
	 * Regresa la fecha con el dia habil siguiente. 
	 * Considera como dia habil de lunes a viernes.
	 * @param pdatFecha
	 * @return
	 */
	public static Date getFechaNextDiaHabil(Date pdatFecha) {
		Date nextfechaHabil = null;
		Calendar FechaA = Calendar.getInstance();
		FechaA.setTime(pdatFecha);
		FechaA.add(Calendar.DAY_OF_MONTH, 1);
		if (FechaA.get(Calendar.DAY_OF_WEEK) == Calendar.SATURDAY) {
			FechaA.add(Calendar.DAY_OF_MONTH, 2);
		} else if (FechaA.get(Calendar.DAY_OF_WEEK) == Calendar.SUNDAY) {
			FechaA.add(Calendar.DAY_OF_MONTH, 1);
		}
		nextfechaHabil = FechaA.getTime();
		return nextfechaHabil;
	}

	/**
	 * <p>
	 * Descripción: Ejecuta el método para formatear parametros de tipo
	 * dd/MM/yyyy,dd/MM/yyyy,dd/MM/yyyy
	 * </p>
	 * <p>
	 * a tipo mm/dd/yyyy HH:MM AM,mm/dd/yyyy HH:MM AM,mm/dd/yyyy HH:MM AM para
	 * insertar a la B.D.
	 * </p>
	 * 
	 * @param Parametros
	 *            String 02/FEB/2004,03/MAY/2005
	 * @param numParametros
	 *            int numero de fechas en los parametros
	 * @return strFormato Contiene la cadena formateada
	 */
	static public String formatParamFechas(String Parametros, int numParametros) {
		// Formato con el que se recibe cada parametro
		SimpleDateFormat datFormato = new SimpleDateFormat("dd/MM/yyyy");
		java.util.Date datFechas = null;
		String strAux = "";
		String strFormato = "";

		int i = 0;
		int ini = 0;
		int fin = 0;

		// Si la cadena de parametros es vacia
		if (Parametros.equals("")) {
			return "";
		}

		try {
			if (Parametros.indexOf(",") >= 0) {
				ini = 0;
				for (i = 0; i < numParametros; i++) {
					strAux = Parametros.substring(ini, Parametros.length());
					fin = strAux.indexOf(",");
					if (fin > 0) {
						strAux = strAux.substring(0, fin);
						ini = ini + strAux.length() + 1;
						if (!strAux.equals("")) {
							strAux = Fechas.strFechaDMATN(strAux);
							datFechas = datFormato.parse(strAux);
							strAux = Fechas.strFormateaFecha(datFechas,
									"MM/dd/yyyy", true);
						}
					} else if (fin < 0) {
						if (!strAux.equals("")) {
							strAux = Fechas.strFechaDMATN(strAux);
							datFechas = datFormato.parse(strAux);
							strAux = Fechas.strFormateaFecha(datFechas,
									"MM/dd/yyyy", true);
						}
					} else {
						strAux = "";
						ini++;
					}
					if (i == 0) {
						strFormato = strAux + ",";
					} else if (i == (numParametros - 1)) {
						strFormato = strFormato + strAux;
					} else if (i > 0 && i < (numParametros - 1)) {
						strFormato = strFormato + strAux + ",";
					}
				} // fin de for
			} // fin de if cuando Parametros.indexOf(",")>=0

			// Si solo es un parametro
			else if (Parametros.indexOf(",") < 0) {
				strFormato = Parametros;
				Parametros = Fechas.strFechaDMATN(strFormato);
				datFechas = datFormato.parse(Parametros);
				strFormato = Fechas.strFormateaFecha(datFechas, "MM/dd/yyyy",
						true);
			}
			return strFormato;
		} catch (Exception e) {
			// Aqui debe de implementarce lo de loguer ... importante no ddejar
			// de quitar este ò algun otro comentario
			Logger.log(Logger.ERROR,
					"Class FormatDate method formatParamFechas():"
							+ e.toString());

			return "";
		}
	}

	/**
	 * <p>
	 * Descripción: Este método Formatea los campos numericos
	 * </p>
	 */

	static public String strPonComas(String pstrEnteros) {
		double bytBandera = 0;
		String strDato = "", strDecimales = "000";
		int intl = 0, int2 = 0;
		if (pstrEnteros.indexOf(".") > 0) {
			intl = pstrEnteros.indexOf(".");
			int2 = pstrEnteros.indexOf(".");
			;
		} else {
			intl = pstrEnteros.length();
			int2 = pstrEnteros.length();
		}
		for (; intl > 0; intl--) {
			strDato = pstrEnteros.substring(intl - 1, intl) + strDato;
			bytBandera++;
			if ((bytBandera % 3) == 0) {
				if (bytBandera < int2) {
					if ("0123456789".indexOf(pstrEnteros.substring(intl - 1,
							intl)) > -1) {
						if ((bytBandera % 6) == 0) {
							strDato = "'" + strDato;
						} else {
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
			} else {
				strDato = strDato + pstrEnteros.substring(int2);
			}
		} else {
			strDato = strDato + ".00";

		}
		strDato = "$" + strDato;
		return strDato;
	}

	static public String strGetFechaL(Date pdatFecha, String pstrFormato,
			String pstrRegreso) {
		Calendar calendar = Calendar.getInstance();
		calendar.setTime(pdatFecha);

		String strDia = "";
		String strMes = "";
		String strHora = "";
		String strMinuto = "";
		String strRegreso = "";
		String strAMPM = "";
		String[] straDiaL = { "Domingo", "Lunes", "Martes", "Miércoles",
				"Jueves", "Viernes", "Sábado" };
		String[] straDiaC = { "DOM", "LUN", "MAR", "MIE", "JUE", "VIE", "SAB" };
		String[] straMesL = { "Enero", "Febrero", "Marzo", "Abril", "Mayo",
				"Junio", "Julio", "Agosto", "Septiembre", "Octubre",
				"Noviembre", "Diciembre" };
		String[] straMesC = { "ENE", "FEB", "MAR", "ABR", "MAY", "JUN", "JUL",
				"AGO", "SEPT", "OCT", "NOV", "DIC" };

		strMes = Integer.toString((calendar.get(Calendar.MONTH)) + 1);
		if (Integer.toString(calendar.get(Calendar.MONTH)).length() == 1) {
			strMes = "0" + (calendar.get(Calendar.MONTH) + 1);
		}

		strDia = Integer.toString(calendar.get(Calendar.DAY_OF_MONTH));
		if (Integer.toString(calendar.get(Calendar.DAY_OF_MONTH)).length() == 1) {
			strDia = "0" + calendar.get(Calendar.DAY_OF_MONTH);
		}

		strHora = Integer.toString(calendar.get(Calendar.HOUR));
		if (Integer.toString(calendar.get(Calendar.HOUR)).length() == 1) {
			strHora = "0" + calendar.get(Calendar.HOUR);
		}

		strMinuto = Integer.toString(calendar.get(Calendar.MINUTE));
		if (Integer.toString(calendar.get(Calendar.MINUTE)).length() == 1) {
			strMinuto = "0" + calendar.get(Calendar.MINUTE);
		}

		strAMPM = " PM";
		if (calendar.get(Calendar.AM_PM) == 0) {
			strAMPM = " AM";
		}

		if (pstrRegreso.equals("F")) {
			if (pstrFormato.equals("H")) {
				strRegreso = straDiaL[calendar.get(Calendar.DAY_OF_WEEK) - 1]
						+ " " + calendar.get(Calendar.DAY_OF_MONTH) + " de "
						+ straMesL[calendar.get(Calendar.MONTH)] + " de "
						+ calendar.get(Calendar.YEAR) + " a las " + strHora
						+ ":" + strMinuto + strAMPM;
			} else if (pstrFormato.equals("L")) {
				strRegreso = straDiaL[calendar.get(Calendar.DAY_OF_WEEK) - 1]
						+ " " + calendar.get(Calendar.DAY_OF_MONTH) + " de "
						+ straMesL[calendar.get(Calendar.MONTH)] + " de "
						+ calendar.get(Calendar.YEAR);
			} else if (pstrFormato.equals("C")) {
				strRegreso = strDia + "/"
						+ straMesC[calendar.get(Calendar.MONTH)] + "/"
						+ calendar.get(Calendar.YEAR);
			} else if (pstrFormato.equals("S")) {
				strRegreso = strMes + "/" + strDia + "/"
						+ calendar.get(Calendar.YEAR) + " " + strHora + ":"
						+ strMinuto;
			}

		} else if (pstrRegreso.equals("M")) {
			if (pstrFormato.equals("L")) {
				strRegreso = straMesL[calendar.get(Calendar.MONTH)];
			} else {
				strRegreso = straMesC[calendar.get(Calendar.MONTH)];
			}
		} else if (pstrRegreso.equals("D")) {
			if (pstrFormato.equals("L")) {
				strRegreso = straDiaL[calendar.get(Calendar.DAY_OF_WEEK)];
			} else {
				strRegreso = straDiaC[calendar.get(Calendar.DAY_OF_WEEK)];
			}
		}
		return strRegreso;
	}

	static public boolean comparaFechasFinMayor(String FechaInicio,String FechaFin) {
		int diaIni = Integer.parseInt(FechaInicio.substring(0, 2));
		int mesIni = Integer.parseInt(FechaInicio.substring(3, 5));
		int anioIni = Integer.parseInt(FechaInicio.substring(6, 10));
		int diaFin = Integer.parseInt(FechaFin.substring(0, 2));
		int mesFin = Integer.parseInt(FechaFin.substring(3, 5));
		int anioFin = Integer.parseInt(FechaFin.substring(6, 10));

		if (anioIni < anioFin) {
			return true;
		}

		if (anioIni == anioFin && mesIni < mesFin) {
			return true;
		}

		if (anioIni == anioFin && mesIni == mesFin && diaIni <= diaFin) {
			return true;
		}

		return false;
	}

	/**
	 * <p>
	 * Descripción: Este método reporta el versionamiento de la clase Fechas.
	 * </p>
	 */
	// private void ver_Fechas() { final String drversion_Fechas =
	// "@(#)ANAC04321JU_:4.0 MODULO Fechas.java";}

	static public boolean vString(String str) {
		if (str == null || str.equals(""))
			return false;
		else
			return true;
	}

	static public String strFechaDMA_2(String pstrFecha) {
		String strFechaAux;
		String strFechaDia;
		String strFechaMes;
		String strFechaAnio;

		if (pstrFecha.equals("") || pstrFecha.equals("NULL")) {
			return "";
		}

		pstrFecha = pstrFecha.trim();

		strFechaDia = pstrFecha.substring(0, 2);
		strFechaMes = pstrFecha.substring(3, 5);
		strFechaAnio = pstrFecha.substring(6, 10);

		strFechaAux = "strFechaDia : " + strFechaDia + "\n strFechaMes :--->"
				+ strFechaMes + "\n strFechaAnio : --->" + strFechaAnio;

		String strMesAux = null;
		int intMesConv = Integer.parseInt(strFechaMes);
		switch (intMesConv) {
		case 1:
			strMesAux = "ENE";
			break;
		case 2:
			strMesAux = "FEB";
			break;
		case 3:
			strMesAux = "MAR";
			break;
		case 4:
			strMesAux = "ABR";
			break;
		case 5:
			strMesAux = "MAY";
			break;
		case 6:
			strMesAux = "JUN";
			break;
		case 7:
			strMesAux = "JUL";
			break;
		case 8:
			strMesAux = "AGO";
			break;
		case 9:
			strMesAux = "SEP";
			break;
		case 10:
			strMesAux = "OCT";
			break;
		case 11:
			strMesAux = "NOV";
			break;
		case 12:
			strMesAux = "DIC";
			break;
		}
		strFechaAux = strFechaDia + "/" + strMesAux + "/" + strFechaAnio;
		return strFechaAux;
	}

	static public String strQuitaComas(String pstrEnteros) {
		if (pstrEnteros == null)
			return null;
		pstrEnteros = pstrEnteros.replace("$", "");
		pstrEnteros = pstrEnteros.replace("'", "");
		pstrEnteros = pstrEnteros.replace(",", "");
		return pstrEnteros;
	}
}
