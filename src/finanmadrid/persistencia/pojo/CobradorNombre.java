package finanmadrid.persistencia.pojo;

import java.io.Serializable;

public class CobradorNombre implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = -5368487895626348438L;
	/**
	 * 
	 */
	private long idCobrador;
	private String nombreCompleto;
	/**
	 * @return the idCobrador
	 */
	public long getIdCobrador() {
		return idCobrador;
	}
	/**
	 * @param idCobrador the idCobrador to set
	 */
	public void setIdCobrador(long idCobrador) {
		this.idCobrador = idCobrador;
	}
	/**
	 * @return the nombreCompleto
	 */
	public String getNombreCompleto() {
		return nombreCompleto;
	}
	/**
	 * @param nombreCompleto the nombreCompleto to set
	 */
	public void setNombreCompleto(String nombreCompleto) {
		this.nombreCompleto = nombreCompleto;
	}
}
