package finanmadrid.comun.dominio.catalogos;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * @author Andres Dominguez (ADM1) andres.dominguez@softtek.com
 */
public class DateConverter
{
	/**
	 * formato para fechas sin diagonales (20050130)
	 */
	public static final String FECHA_SIN_DIAGONAL = "yyyyMMdd";
	/**
	 * formato para fechas en español (00/00/0000)
	 */
	public static final String FECHA_ESP = "dd/MM/yyyy";
	
	/**
	 * Transforms a date in a String representation into an SQL Date object
	 * @param value value to be transformed
	 * @param pattern pattern to be applied
	 * @return an Object with date representation
	 * @throws ParseException in case of parse error
	 */
	public static Date getDate(String value, String pattern) throws ParseException
	{
		SimpleDateFormat simpleDateFormat;
		
		simpleDateFormat = new SimpleDateFormat(pattern);
		return new Date(simpleDateFormat.parse(value).getTime());
	}
	
	public static Date getDateEsp(String value) throws ParseException {
		return getDate(value, FECHA_ESP);
	}
	
	/**
	 * Regresa una fecha en formato espanol (dd/MM/yyyy)
	 * @param fecha
	 * @return
	 */
	public static String getFechaEsp(Date fecha){
		SimpleDateFormat sd = new SimpleDateFormat(FECHA_ESP);
		return sd.format(fecha);
	}
	
}