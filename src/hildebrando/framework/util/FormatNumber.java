package hildebrando.framework.util;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Clase utilizada para el formateo de numeros telefonicos
 * @author Julieta Gonzàlez
 *
 * Toma el string y quita cualquier caràcter que sea diferente de nùmero
 * incluyendo espacios
 */

public class FormatNumber {
  public FormatNumber() {
  }

  public static String formatPhone(String numero){
    String menosEsp = "";
    String menosIzq="";
    String menosDer="";
    String menosGui="";
    String soloDiez="";

    for(int j = 0; j < numero.length(); j++){
      if(numero.charAt(j) != ' ')
        menosEsp+= numero.charAt(j);
    }
    for(int j = 0; j < menosEsp.length(); j++){
      if(menosEsp.charAt(j) != '(')
        menosIzq+= menosEsp.charAt(j);
    }
    for(int j = 0; j < menosIzq.length(); j++){
      if(menosIzq.charAt(j) != ')')
        menosDer+= menosIzq.charAt(j);
    }
    for(int j = 0; j < menosDer.length(); j++){
      if(menosDer.charAt(j) != '-')
        menosGui+= menosDer.charAt(j);
    }
    if(menosGui.length() >10){
      if(menosGui.length()== 11)
        soloDiez = menosGui.substring(1,11);
      if(menosGui.length()== 12)
        soloDiez = menosGui.substring(2,12);
      if(menosGui.length()== 13)
        soloDiez = menosGui.substring(3,13);
      if(menosGui.length()== 14)
        soloDiez = menosGui.substring(4,14);
      if(menosGui.length()== 15)
        soloDiez = menosGui.substring(5,15);
    }
    else
      soloDiez=menosGui;

    return soloDiez;
  }
  
  
  /**
   * 
   * 
   * @param numero
   * @param escala
   * @return
   */
	public static double porcentaje(double numero, int escala) {
		BigDecimal redondo = new BigDecimal(numero).multiply(new BigDecimal(100));
		return redondo.setScale(escala, RoundingMode.HALF_UP).doubleValue();
	}

}
