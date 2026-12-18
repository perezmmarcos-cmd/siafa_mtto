package finanmadrid.comun.dominio.catalogos;

import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

/**
 * @author hilde
 * 
 */
public class StringUtils {

	/**
	 * Regresa true si la cadena esta vacia
	 * 
	 * @param str
	 * @return
	 */
	public static boolean isEmpty(String str) {
		if (str == null || str.equals("")) {
			return true;
		}
		return false;
	}

	/**
	 * Regresa true si la cadena tiene algun valor
	 * 
	 * @param str
	 * @return
	 */
	public static boolean isNotEmpty(String str) {
		return !isEmpty(str);
	}

	/**
	 * Regresa un List<String> de la cadena dividida.
	 * 
	 * @param objectsString
	 * @param delim
	 * @return
	 */
	public static List<String> splitString(String objectsString, String delim) {
		List<String> tokenList = new ArrayList<String>();
		StringTokenizer tokens = new StringTokenizer(objectsString, delim);
		while (tokens.hasMoreTokens()) {
			tokenList.add(tokens.nextToken());
		}
		return tokenList;
	}
	
	/**
	 * Regresa un arreglo de tipo Long de la cadena dada. Se asume que los elementos de la cadena deben ser numericos, caso contrario se lanzara un NumberFormatException.
	 * 
	 * 
	 * @param objectsString
	 * @param delim
	 * @return
	 */
	public static Long[] splitStringToLongList(String objectsString, String delim) {
		StringTokenizer tokens = new StringTokenizer(objectsString, delim);
		Long[] tokenArray = new Long[tokens.countTokens()];
		int cont = 0;
		while (tokens.hasMoreTokens()) {
			tokenArray[cont] = Long.valueOf(tokens.nextToken());
			cont++;
		}
		return tokenArray;
	}
	

}
