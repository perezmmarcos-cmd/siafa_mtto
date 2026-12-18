package finanmadrid.persistencia.pojo;

import java.util.Date;

/**
 * VwBitacora entity.
 * 
 * @author MyEclipse Persistence Tools
 */

@SuppressWarnings("serial")
public class VwBitacora implements java.io.Serializable {

	// Fields

	private Long idProceso;
	private String descripcion;
	private Date ultimaEjecucion;
	//private String ejecutable;
	private String ejecutar;

	// Constructors
	
	public String getEjecutar() {
		return ejecutar;
	}

	public void setEjecutar(String ejecutar) {
		this.ejecutar = ejecutar;
	}

	/** default constructor */
	public VwBitacora() {
	}

	/** full constructor */
	public VwBitacora(Long idProceso) {
		this.idProceso = idProceso;
	}

	// Property accessors

	public Long getIdProceso() {
		return this.idProceso;
	}

	public void setIdProceso(Long idProceso) {
		this.idProceso = idProceso;
	}

	public String getDescripcion() {
		return this.descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public Date getUltimaEjecucion() {
		return this.ultimaEjecucion;
	}

	public void setUltimaEjecucion(Date ultimaEjecucion) {
		this.ultimaEjecucion = ultimaEjecucion;
	}
	public boolean equals(Object other) {
		if ((this == other))
			return true;
		if ((other == null))
			return false;
		if (!(other instanceof VwBitacora))
			return false;
		VwBitacora castOther = (VwBitacora) other;

		return ((this.getIdProceso() == castOther.getIdProceso()) || (this
				.getIdProceso() != null
				&& castOther.getIdProceso() != null && this.getIdProceso()
				.equals(castOther.getIdProceso())))
				&& ((this.getDescripcion() == castOther.getDescripcion()) || (this
						.getDescripcion() != null
						&& castOther.getDescripcion() != null && this
						.getDescripcion().equals(castOther.getDescripcion())))
				&& ((this.getUltimaEjecucion() == castOther
						.getUltimaEjecucion()) || (this.getUltimaEjecucion() != null
						&& castOther.getUltimaEjecucion() != null && this
						.getUltimaEjecucion().equals(
								castOther.getUltimaEjecucion())));
	}

	public int hashCode() {
		int result = 17;

		result = 37 * result
				+ (getIdProceso() == null ? 0 : this.getIdProceso().hashCode());
		result = 37
				* result
				+ (getDescripcion() == null ? 0 : this.getDescripcion()
						.hashCode());
		result = 37
				* result
				+ (getUltimaEjecucion() == null ? 0 : this.getUltimaEjecucion().hashCode());
		return result;
	}
}