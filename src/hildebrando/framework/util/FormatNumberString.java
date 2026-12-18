package hildebrando.framework.util;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

/**
 * Clase utilizada para el formateo de numeros
 * @author Julieta Gonzalez
 *
 */
public class FormatNumberString {
  static Locale loc_mx = new Locale("es", "MX");

  private static DecimalFormatSymbols dfs = new DecimalFormatSymbols(loc_mx);

//  private static String default_pattern = "#,##0.00";
  private static String default_pattern = "$#,##0.00";
  private static String default_pattern_without_comma = "###0.00";
  private static String formato_moneda = "$ ###,##0.00";

  /**
   * Formatea el numero con el patron descrito por pattern
   * @param pattern
   * @param value
   * @return
   */

  public static String format(String pattern, double value) {
    DecimalFormat myFormatter = new DecimalFormat(pattern, dfs);
    return myFormatter.format(value);
  }

  /**
   * Formatea el numero con el patron descrito por pattern
   * @param pattern
   * @param value
   * @return
   */
  public static String format(String pattern, Double value) {
    return format(pattern, value.doubleValue());
  }

  /**
   * Formatea el numero con el patron #,##0.00
   * @param value
   * @return
   */
  public static String format(double value) {
    DecimalFormat myFormatter = new DecimalFormat(default_pattern, dfs);
    return myFormatter.format(value);
  }

  public static String formatWithOutComma(double value) {
    DecimalFormat myFormatter = new DecimalFormat(default_pattern_without_comma,
                                                  dfs);
    return myFormatter.format(value);
  }

  /**
   * Formatea el numero con el patron #,##0.00
   * @param value
   * @return
   */
  public static String format(Double value) {
    return format(value.doubleValue());
  }

  public static String formatWithOutComma(Double value) {
    return formatWithOutComma(value.doubleValue());
  }

  public static String format(String pattern, String svalue) {
    double value = parse(svalue);
    DecimalFormat myFormatter = new DecimalFormat(pattern, dfs);
    return myFormatter.format(value);
  }

  /**
   * Identifica de un String el numero con el patron #,##0.00
   * @param value
   * @return
   */
  public static double parse(String value) {
    try {

      DecimalFormat myFormatter = new DecimalFormat(default_pattern, dfs);
      Number num = myFormatter.parse(value);
      return num.doubleValue();
    }
    catch (Exception e) {
      return 0;
    }
  }

  public static String obtieneNumeroSerie(String numSerie) {
    String Serie = "";
    try {
      for (int i = 0; i < numSerie.length(); i++) {
        if (numSerie.charAt(i) == 'I' || numSerie.charAt(i) == 'O' ||
            numSerie.charAt(i) == 'Q') {
          if (numSerie.charAt(i) == 'I') {
            Serie = Serie + "1";
          }
          else if (numSerie.charAt(i) == 'O') {
            Serie = Serie + "0";
          }
          else if (numSerie.charAt(i) == 'Q') {
            Serie = Serie + "0";
          }
        }
        else {
          Serie = Serie + numSerie.charAt(i);
        }
      }
      return Serie;
    }
    catch (Exception e) {
      return "0";
    }
  }

  
  /**
   * Obtiene un string y lo transforma al formato $ #,##0.00
   * @author flagunas
   * @param String
   * @return String
   */
  public static String formatMoneda(String valor){
	  DecimalFormat df=new DecimalFormat(formato_moneda);
	  return df.format(Integer.parseInt(valor));
}

}
