package hildebrando.framework.request;

import java.io.IOException;
import java.sql.Connection;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Interfaz para los objetos Action
 *
 * <p>Esta interfaz se usa para proporcionar
 * una interfaz generica a sus objetos Action, que se utilizan para
 * implementar una acción de solicitud.</p>
 *
 * @version 1.0
 * @author  Ing. Gerardo Guerrero
 * @since   JDK 1.4
 */

public interface Action {

  /**
   * Establese la conexion a la base de Datos local
   * @param _db Connection
   */
  public void setDatabase(Connection _db);

  /**
   * Ejecuta la Logica del negocio
   * @param _req HttpServletRequest
   * @param _res HttpServletResponse
   * @throws ServletException
   * @throws IOException
   * @return boolean
   */
  public boolean execute(HttpServletRequest _req, HttpServletResponse _res)
    throws ServletException, IOException;

  /**
   * Retorna los nombres de las paginas (y el path) para mostrar la vista
   * @return String
   */
  public String getView();

  /**
   * Retorna el JavaBean contiene el modelo (data)
   *
   * @return Object
   */
  public Object getModel();

}
