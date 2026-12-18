/**
 * ICatalogaError.java  1.0	28/09/2004
 *
 * Copyright 2004 Hildebrando S.A. Todos los derechos reservados.
 */
package finanmadrid.comun.dominio;




/**
 * Interface para clases manejadoras
 *
 * @author Oliver Murillo Cornejo
 * @version 1.0 Sep 28, 2004
 */
public interface ICatalogaError {
    /**
     * Asignar el valor de los errores
     *
     * @param errores Valor
     */
    public void setErrores(Object errores);
    public boolean isError();
    /**
     * Obtener los errores generados
     *
     * @return Documentar
     */
    public Object getErrores();
    
    /**
     * Catalogar los errores en base a la excepcion y al nombre del campo
     *
     * @param e Excepcion
     * @param nombreCampos Nombres de los campos relacionados con el error
     */
    public void catalogaError(Exception e, String[] nombreCampos);
    
    /**
     * Catalogar los errores en base a la excepcion y al nombre del campo
     *
     * @param e Excepcion
     * @param nombreCampo Nombre del campo relacionado con el error
     */
    public void catalogaError(Exception e, String nombreCampo);
    public void catalogaSiafaErrorParam(Exception e, String... params);
}
