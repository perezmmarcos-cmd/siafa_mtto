package hildebrando.framework.util;

import hildebrando.framework.logging.Logger;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * Constantes de Aplicación
 *
 * <p>Busca en las constantes de aplicación un archivo
 * de propiedad y las carga en un objeto
 * java.util.Properties</p>
 *
 * @version 1.0
 * @author  Ing. Gerardo Guerrero
 * @since   JDK 1.4
 */

public class AppConstants
{
  private static Properties appProps;

  public static String getProperty(String _property)
  {
    if (appProps == null) {
      try {
        appProps = new Properties();
        appProps.load(new FileInputStream(new File("\\","app.props")));

      }
      catch (IOException e) {
        Logger.log(Logger.ERROR, e.toString());
      }
    }
    appProps.getProperty(_property);
    return appProps.getProperty(_property);
  }
}
