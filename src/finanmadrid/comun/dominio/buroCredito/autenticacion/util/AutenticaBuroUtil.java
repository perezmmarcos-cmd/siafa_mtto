package finanmadrid.comun.dominio.buroCredito.autenticacion.util;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class AutenticaBuroUtil {

	/**
	 * Obtiene la longitud de la cadena enviada a buro de credito (trailer) en
	 * formato de 5 digitos
	 * 
	 * @param cadena -
	 *            cadena enviada a buró de crédito
	 * @return
	 */
	public static String longitudCadena(String cadenaEnviada) {
		int longitud = cadenaEnviada.length() + 15;
		String cadena2;
		String cadena = new StringBuffer("00000" + longitud).reverse()
				.substring(0, 5);
		cadena2 = new StringBuffer(cadena).reverse().toString();
		return cadena2;
	}

	/**
	 * Obtiene el número de control de buró
	 * 
	 * @param respuesta -
	 *            Cadena de respuesta de buró de crédito
	 * @return
	 */
	public static Long numeroControl(String respuesta) {
		Long numeroControl=null;
		try{
			Pattern pattern = Pattern.compile("ES\\d*0102\\*\\*");
			Matcher matcher = pattern.matcher(respuesta);
			if (matcher.find()) {
				
				String segFinal = matcher.group(0);				
				
				Integer longitudCadena = Integer.valueOf(segFinal.substring(2, 4));
				segFinal = segFinal.substring(4 + longitudCadena);
				
				Integer longitudNumeroControl = Integer.valueOf(segFinal.substring(2, 4));
				segFinal = segFinal.substring(4, 4 + longitudNumeroControl);
				
				numeroControl=Long.valueOf(segFinal);
			}
//			if(respuesta!=null && respuesta.length() >= 28) {
//				int localizaFin=respuesta.indexOf("0102**");
//				localizaFin-=22;
//				respuesta=respuesta.substring(localizaFin, localizaFin+28);
//				int inicioSegmentoFin= respuesta.length()-28;
//				String segmentoFin= respuesta.substring(inicioSegmentoFin);
//				if(segmentoFin.startsWith("ES") &&segmentoFin.endsWith("0102**")){
//					
//						numeroControl=Long.valueOf(segmentoFin.substring(13, 22));
//				}
//			}
		}catch(NumberFormatException nfe){
			numeroControl=null;
		}catch(Exception e){
			numeroControl=null;
		}
		return numeroControl;
	}

}
