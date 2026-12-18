package hildebrando.framework.internacional;

import hildebrando.framework.logging.Logger;

import java.util.Locale;
import java.util.ResourceBundle;
/**
 * Obtiene los valores del archivo MessagesBundle.properties
 * para realizar la internacionalizacion.
 *
 * <p>Implementacion de las clases de i18n </p>
 *
 * @version 1.0
 * @author  Ing. Gerardo Guerrero
 * @since   JDK 1.4
 */
public class Mensajes {
  static Locale currentLocale = Locale.getDefault();
  private static String strIdioma = "";
  private static String strLocalidad = "";

  public Mensajes() {
  }
  /**
   * Obtiene un mensaje especificado del MessagesBundle
   * @param _msg que contiene el nombre de la variable a obtener
   * @return String
   */
  public static String getMensaje(String _msg) {
    return obtenCadena(_msg);
  }

  /* Obtiene un mensaje especificado del MessagesBundle, remplazando los comodines %S,
  * por la posicion i-esima del arrRemplazo
  * @param _msg que contiene el nombre de la variable a obtener
  * @param arrRemplazo[] que contiene el nombre de la variable a obtener
  * @return String
  */
  public static String getMensaje(String _msg, String [] arrRemplazo) {
    String mensaje = obtenCadena(_msg);
    for(int i = 0 ; i < arrRemplazo.length; i++){
      mensaje = mensaje.replaceFirst("%S",arrRemplazo[i]);
    }
    return mensaje;
  }

  /* Obtiene un mensaje de properties, si no se especifica un idioma y localidad,
   * Lee el Locale actual de sistema.
   * @param _msg que contiene el nombre de la variable a obtener
   * @return String
   */
  public static String obtenCadena(String _msg) {
    ResourceBundle messages = null;
    try {

      if (!strIdioma.equals("") && !strLocalidad.equals(""))
        currentLocale = new Locale(strIdioma, strLocalidad);

      messages = ResourceBundle.getBundle("MessagesBundle", currentLocale);
    }catch (Exception e) {
    	e.printStackTrace();
      Logger.log(Logger.INFO , "Exception in Mensajes.java method obtenCadena()");
    }
    return messages.getString(_msg);
  }

  /**
   * <P>El metodo obtiene el valor de la variable strIdioma</P>
   * @return String
   */
  public String getStrIdioma() {
    return strIdioma;
  }

  /**
     * <P>El metodo asigna el valor de la variable strIdioma con el valor que se le asigne.</P>
     * @param strIdioma String
     */
  public void setStrIdioma(String strIdioma) {
    this.strIdioma = strIdioma;
  }

  /**
   * El metodo le asigna el valor del parametro de entrada a strLocalidad
   * @param strLocalidad String
   */
  public void setStrLocalidad(String strLocalidad) {
    this.strLocalidad = strLocalidad;
  }

  /**
   * <P> Obtiene el valor de la variable strLocalidad</P>
   * @return String
   */
  public String getStrLocalidad() {
    return strLocalidad;
  }

}
