package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

public class FmatfTConfigPolOracle implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -8523573038463906794L;
	
	private FmatfTConfigPolOracleId id;
	private String 	proceso;
	private String 	columnaTabla;
	private String 	descripcion;
	private String 	naturaleza;
	private String 	condicion;
	
	
	
	public FmatfTConfigPolOracleId getId() {
		return id;
	}
	public void setId(FmatfTConfigPolOracleId id) {
		this.id = id;
	}
	public String getProceso() {
		return proceso;
	}
	public void setProceso(String proceso) {
		this.proceso = proceso;
	}
	public String getColumnaTabla() {
		return columnaTabla;
	}
	public void setColumnaTabla(String columnaTabla) {
		this.columnaTabla = columnaTabla;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	public String getNaturaleza() {
		return naturaleza;
	}
	public void setNaturaleza(String naturaleza) {
		this.naturaleza = naturaleza;
	}
	public String getCondicion() {
		return condicion;
	}
	public void setCondicion(String condicion) {
		this.condicion = condicion;
	}
	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	

	
	
}
