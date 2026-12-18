package hildebrando.framework.exception;

@SuppressWarnings("serial")
public class WebServiceException extends Exception{
  public WebServiceException() {
    super("Error en el WebService");
  }
}
