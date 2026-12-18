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
 * @author amarroqu
 * @version 1.0.0, 07/07/2010
 */
public class ClaveDescripcion implements Serializable,Comparable<ClaveDescripcion> {
	private static final long serialVersionUID = 1L;
	
	public static final String DESCRIPCION = "descripcion";
	public static final String CLAVE = "clave";

	private Long clave = null;
    private String descripcion = null;
    

    public ClaveDescripcion(){
    	super();
    }
    
    public ClaveDescripcion(Long clave) {
		super();
		this.clave = clave;
	}

    public ClaveDescripcion(String descripcion) {
		super();
		this.descripcion = descripcion;
	}
    
	public ClaveDescripcion(Long clave, String descripcion) {
		super();
		this.clave = clave;
		this.descripcion = descripcion;
	}

	/**
	 * FIXME: Solo para efecto de cambio de arquitectura. Hibernate no puede convertir a nombre valor debido a los tipos de datos
	 * @return
	 */
	public String getNombre() {
		String result = "";
		if (descripcion != null){
			result = descripcion;
		}
		return result;
	}
	
	/**
	 * FIXME: Solo para efecto de cambio de arquitectura. Hibernate no puede convertir a nombre valor debido a los tipos de datos
	 * @return
	 */
	public String getValor() {
		String result = "";
		if (clave != null){
			result = clave.toString();
		}
		return result;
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

	@Override
	public int compareTo(ClaveDescripcion o) {
		return descripcion.compareToIgnoreCase(o.getDescripcion());
	}

}
