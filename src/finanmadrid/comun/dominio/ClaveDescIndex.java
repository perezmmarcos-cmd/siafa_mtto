/**
 * NombreValor.java  1.0	06/01/2005
 *
 * Copyright 2004 Hildebrando S.A. Todos los derechos reservados.
 */
package finanmadrid.comun.dominio;

import java.io.Serializable;


/**
 * Clase contenedora de pares de campos valores
 * 
 * En colecciones se puede aplicar ordenamiento lexicografico por su descripcion
 *
 * @author MPM
 * @version 1.0.0,
 */
public class ClaveDescIndex implements Serializable,Comparable<ClaveDescIndex> {
	private static final long serialVersionUID = 1L;
	
	private Long 	clave = null;
    private String 	descripcion = null;
    private int 	index = -1;
    

    public ClaveDescIndex(){
    	super();
    	this.clave =0L;
    	this.descripcion = "";
    	this.index = -1;
    }
    
    public ClaveDescIndex(Long clave) {
		super();
		this.clave = clave;
	}

	public ClaveDescIndex(Long clave, String descripcion) {
		super();
		this.clave = clave;
		this.descripcion = descripcion;
	}
	
	public ClaveDescIndex(Long clave, String descripcion, int index) {
		super();
		this.clave = clave;
		this.descripcion = descripcion;
		this.index = index;
	}
	
	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public Long getClave() {
		return clave;
	}

	public void setClave(Long clave) {
		this.clave = clave;
	}
	
	public int getIndex() {
		return index;
	}

	public void setIndex(int index) {
		this.index = index;
	}

	@Override
	public int compareTo(ClaveDescIndex o) {
		return descripcion.compareToIgnoreCase(o.getDescripcion());
	}

}
