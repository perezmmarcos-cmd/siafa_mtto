package hildebrando.framework.logging;

import org.apache.logging.log4j.LogManager;
/**
 * Convertidor para la utilidad de registro Log4J
 *
 * <p>Adquiere la funcionalidad Log4J</p>
 *
 * @version 1.0
 * @author  Ing. Gerardo Guerrero
 * @since   JDK 1.4
 */

public class Logger
{

  /**
   * Constante Static para DEBUG para el log
   */
  public static final int DEBUG = 0;
  /**
   * Constante Static para INFO para el log
   */
  public static final int INFO = 1;
  /**
   * Constante Static para WARN para el log
   */
  public static final int WARN = 2;
  /**
   * Constante Static para ERROR para el log
   */
  public static final int ERROR = 3;
  /**
   * Constante Static para FATAL para el log
   */
  public static final int FATAL = 4;

  /**
   * Category para el mensaje al log
   */
//  public static Category cat =  org.apache.log4j.Logger.getLogger("framework");
  private static  org.apache.logging.log4j.Logger cat = LogManager.getLogger("framework");
/*
  static
  {
    try {
    	SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
    	BasicConfigurator.configure(new FileAppender(new SimpleLayout(), "c:\\data\\log\\" + sdf.format(new Date()) + "log.txt"));
    } catch (IOException e) {
      
    }
  }
*/
  /**
   * Metodo Static  para el mensaje al log
   *
   * @param _level int
   * @param _msg String
   */
  public static void log(int level, String msg)
  {
    switch (level) {
      case DEBUG:
        cat.debug(msg);
        break;
      case INFO:
        cat.info(msg);
        break;
      case WARN:
        cat.warn(msg);
        break;
        case ERROR:
       cat.error(msg);
        break;
      case FATAL:
        cat.fatal(msg);
        break;
      default:
        cat.warn("Problem using Logger class");
    }
  }
}
