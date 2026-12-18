package finanmadrid.comun.dominio;


/**
 * Interface para clases manejadoras
 *
 * @author jbalderas
 * @version 1.0 dec 21, 2009
 */
public interface ICatalogaMensaje {
    /**
     * Catalogar los mensajes 
     *
     * @param mensaje mensaje
     */
    public void catalogaMensaje(String mensaje);
    public void catalogaSiafaMsgParam(String... nombreCampo);

    /**
     * Asignar el valor de los mensajes
     *
     * @param mensajes Valor
     */
    public void setMensajes(Object mensajes);

    /**
     * Obtener los mensajes generados
     *
     * @return Documentar
     */
    public Object getMensajes();
    
    /**
     * Catalogar los errores en base a la excepcion y al nombre del campo
     *
     * @param e Excepcion
     * @param nombreCampos Nombres de los campos relacionados con el error
     */
    //public void catalogaMensaje(Exception e, String[] nombreCampos);
}
