package finanmadrid.persistencia.pojo;

import java.util.Date;

/**
 * VwBitacoraId entity.
 * 
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("serial")
public class VwBitacoraId implements java.io.Serializable {

	// Fields

	private Long idTransaccion;
	private String descripcion;
	private Date fechaHora;
	private String status;

	// Constructors

	/** default constructor */
	public VwBitacoraId() {
	}

	/** minimal constructor */
	public VwBitacoraId(Long idTransaccion) {
		this.idTransaccion = idTransaccion;
	}

	/** full constructor */
	public VwBitacoraId(Long idTransaccion, String descripcion, Date fechaHora,
			String status) {
		this.idTransaccion = idTransaccion;
		this.descripcion = descripcion;
		this.fechaHora = fechaHora;
		this.status = status;
	}

	// Property accessors

	public Long getIdTransaccion() {
		return this.idTransaccion;
	}

	public void setIdTransaccion(Long idTransaccion) {
		this.idTransaccion = idTransaccion;
	}

	public String getDescripcion() {
		return this.descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public Date getFechaHora() {
		return this.fechaHora;
	}

	public void setFechaHora(Date fechaHora) {
		this.fechaHora = fechaHora;
	}

	public String getStatus() {
		return this.status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public boolean equals(Object other) {
		if ((this == other))
			return true;
		if ((other == null))
			return false;
		if (!(other instanceof VwBitacoraId))
			return false;
		VwBitacoraId castOther = (VwBitacoraId) other;

		return ((this.getIdTransaccion() == castOther.getIdTransaccion()) || (this
				.getIdTransaccion() != null
				&& castOther.getIdTransaccion() != null && this
				.getIdTransaccion().equals(castOther.getIdTransaccion())))
				&& ((this.getDescripcion() == castOther.getDescripcion()) || (this
						.getDescripcion() != null
						&& castOther.getDescripcion() != null && this
						.getDescripcion().equals(castOther.getDescripcion())))
				&& ((this.getFechaHora() == castOther.getFechaHora()) || (this
						.getFechaHora() != null
						&& castOther.getFechaHora() != null && this
						.getFechaHora().equals(castOther.getFechaHora())))
				&& ((this.getStatus() == castOther.getStatus()) || (this
						.getStatus() != null
						&& castOther.getStatus() != null && this.getStatus()
						.equals(castOther.getStatus())));
	}

	public int hashCode() {
		int result = 17;

		result = 37
				* result
				+ (getIdTransaccion() == null ? 0 : this.getIdTransaccion()
						.hashCode());
		result = 37
				* result
				+ (getDescripcion() == null ? 0 : this.getDescripcion()
						.hashCode());
		result = 37 * result
				+ (getFechaHora() == null ? 0 : this.getFechaHora().hashCode());
		result = 37 * result
				+ (getStatus() == null ? 0 : this.getStatus().hashCode());
		return result;
	}

}