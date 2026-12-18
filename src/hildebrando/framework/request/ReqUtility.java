package hildebrando.framework.request;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;

/**
 * Utilidad de ayuda de solicitud
 *
 * <p>Utilizada simplemente para extraer el parámetro de acción
 * y devolver la clase Action adecuada
 * utilizando ActionFactory. Esta clase
 * podria ser utilizada para ayudar en cualquier
 * actividad de administración de solicitud que pueda
 * ser descargada del servlet.</p>
 *
 * @version 1.0
 * @author  Ing. Gerardo Guerrero
 * @since   JDK 1.4
 */

public class ReqUtility {

  /**
   * Copia local del objeto request.
   */
  HttpServletRequest request;

  /**
   * Constructor. Usa el objeto request de forma local.
   *
   * @param _req HttpServletRequest
   * @throws ServletException
   * @throws IOException
   */
  public ReqUtility(HttpServletRequest _req)
    throws ServletException, IOException
  {
    request = _req;
  }

  /**
   * Crea un action basado en los parametros del request
   *
   * @return Action
   */
  public Action getAction()
  {
    String action = (String) request.getParameter("actionClass");
    return ActionFactory.createAction(action);
  }

}
