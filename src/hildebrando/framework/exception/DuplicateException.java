package hildebrando.framework.exception;

@SuppressWarnings("serial")
public class DuplicateException extends Exception{
  public DuplicateException(String dato) {
       super("El elemento: "+dato+" ya existe");
  }
}
