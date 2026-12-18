/**
 * NombreValor.java  1.0	06/01/2005
 *
 * Copyright 2004 Hildebrando S.A. Todos los derechos reservados.
 */
package finanmadrid.comun.dominio;

import java.io.Serializable;

import finanmadrid.comun.dominio.catalogos.StringUtils;


/**
 * Clase contenedora de pares de campos valores
 *
 * @author Oliver Murillo Cornejo
 * @version 1.0.0, 30/09/2003
 */
public class NombreValor implements Serializable {
	private static final long serialVersionUID = 1L;

	public static final String NOMBRE = "nombre";
	public static final String VALOR = "valor";

	/**
     * Nombre asociado
     */
    private String nombre = null;

    /**
     * Valor
     */
    private String valor = null;

    /**
     * Crear un nuevo objeto de tipo NombreValor.
     *
     * @param nombre
     * @param string
     */
    public NombreValor(String nombre, String string) {
        this.nombre = nombre;
        this.valor = string;
    }
    
    public NombreValor(String nombre, Integer valor) {
        this.nombre = nombre;
        this.valor = valor.toString();
    }
    
    public NombreValor(String nombre, Long valor) {
        this.nombre = nombre;
        this.valor = valor.toString();
    }

    /**
     * 
     * @param clave
     * @param descripcion
     */
    public NombreValor (final Long clave, final String descripcion){
        this.valor = clave.toString();
        this.nombre = descripcion;
    }
    
    /**
     * Crear un nuevo objeto de tipo NombreValor.
     *
     * @param nombre
     * @param string
     */
    public NombreValor(final Long idDatosPerNivel, final String paterno, final String materno, final String nombre) {
    	StringBuilder nombreBuilder = new StringBuilder();
    	if (StringUtils.isEmpty(paterno) && StringUtils.isEmpty(materno)){
    		nombreBuilder.append(nombre);	
    	}else{
    		nombreBuilder.append(StringUtils.isEmpty(paterno)?"":paterno);
        	nombreBuilder.append(StringUtils.isEmpty(materno)?"":" " + materno);
        	nombreBuilder.append(" " + nombre);
    	}
        this.nombre = nombreBuilder.toString();
        this.valor = idDatosPerNivel.toString();
    }
    
    
    
    /**
     * Crear un nuevo objeto de tipo NombreValor.
     */
    public NombreValor() {
        super();
    }

    /**
     * Asignar el valor
     *
     * @param nombre Valor
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Obtener el nombre
     *
     * @return Valor
     */
    public String getNombre() {
        return nombre;
    }

    
    public void setValor(Long valor) {
        this.valor = valor + "";
    }
    
    /**
     * Asignar el valor
     *
     * @param valor el valor
     */
    public void setValor(String valor) {
        this.valor = valor;
    }

   
    /**
     * Obtener el valor
     *
     * @return valor
     */
    public String getValor() {
        return valor;
    }

    
    /** 
     * (non-Javadoc)
     * @see java.lang.Object#toString()
     */
    public String toString() {
        StringBuffer buffer = new StringBuffer();
        buffer.append("[NombreValor:");
        buffer.append(" nombre: ");
        buffer.append(nombre);
        buffer.append(" valor: ");
        buffer.append(valor);
        buffer.append("]");

        return buffer.toString();
    }
}
