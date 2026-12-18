/**
 * @file
 * @author 
 * archivo de creación y modificación :
 * creado 	 
 * Revision History:
 * ==========================================================================================================
 *										
 *	Fecha       	Por					Versión		Descripción
 *	---------- 		---------------	 	--------   	------------------------------------------------------
 *
 */
package hildebrando.framework.util;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang.ArrayUtils;

public class StringUtils {

	/**
	 * Utilizado para manipular nombres canonicos de clases
	 * 
	 * @param nombreCanonico
	 * @return
	 */
	public static String quitarUltimo(String nombreCanonico) {
		String nombre = "";
		String[] nombreArray = nombreCanonico.split("\\.");		
		
		nombreArray = (String[]) ArrayUtils.remove(nombreArray, nombreArray.length-1);
		
		for (int i = 0; i < nombreArray.length; i++) {
			nombre += nombreArray[i];
			if (i < nombreArray.length -1) {
				nombre += ".";
			}
		}
		return nombre;
	}
	
	
	public static String replaceString(String aSearch, String aFind, String aReplace) {
		String result = aSearch;
		if (result != null && result.length() > 0) {
			int a = 0;
			int b = 0;
			while (true) {
				a = result.indexOf(aFind, b);
				if (a != -1) {
					result = result.substring(0, a) + aReplace
							+ result.substring(a + aFind.length());
					b = a + aReplace.length();
				}
				else
					break;
			}
		}
		return result;
	}
	
	public static String fill(String sOriginal, String sFillWith, int num, boolean left){
		String sTmp ="";
		String sFill="";
		for (int i=sOriginal.length();i<num;i++){
			sFill += sFillWith;
		}
		
		if (left)
			sTmp = sFill + sOriginal;
		else
			sTmp = sOriginal + sFill;
				
		return sTmp;
	}
	
	public static String FormatearCadenaHttpRequest(String texto) {
		return texto.replace(" ", "%20");
	}
	
	
	/**
	 * Metodo privado que convierte un arreglo de String´s a una Lista de Long´s. Auxiliar en el manejo de claves provenientes de el tag select
	 * 
	 * @param clavesArray
	 * @return
	 */
	public static List<Long> convertir(final String[] clavesArray) {
		List<Long> clavesList = new ArrayList<Long>();
		for (String claveString : clavesArray) {
			clavesList.add(new Long(claveString));
		}
		return clavesList;
	}
}
