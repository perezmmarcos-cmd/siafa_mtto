package hildebrando.framework.request;

import hildebrando.framework.logging.Logger;

/**
 * Factory class para objetos Action
 *
 * <p>Genera un objeto que implementa
 * la interfaz Action. Se llama al método createAction
 * desde el objeto ReqUtility para instanciar
 * un objeto Action para administrar una solicitud web.</p>
 *
 * @version 1.0
 * @author  Ing. Gerardo Guerrero
 * @since   JDK 1.4
 */

abstract class ActionFactory {

  /**
   * Instancia y regresa el objeto Action apropiado
   *
   * @param _actionClass String
   * @return Action
   */
  public static Action createAction(String _actionClass)
  {
    Class<?> actionObj = null;
    Action action = null;
    try {
      actionObj = Class.forName(_actionClass);
      action = (Action) actionObj.newInstance();
    }
    catch (Exception e) {
      Logger.log(Logger.ERROR, e.toString());
    }

    return action;
  }

}
