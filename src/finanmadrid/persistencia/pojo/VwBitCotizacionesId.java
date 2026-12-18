package finanmadrid.persistencia.pojo;

import java.io.Serializable;

public class VwBitCotizacionesId implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private ProspectoOperaciones prospectoOperaciones;
    private Vehiculos vehiculos;
    private Long idCotiza;
	public VwBitCotizacionesId() {
		super();
	}
	public VwBitCotizacionesId(ProspectoOperaciones prospectoOperaciones,
			Vehiculos vehiculos, Long idCotiza) {
		super();
		this.prospectoOperaciones = prospectoOperaciones;
		this.vehiculos = vehiculos;
		this.idCotiza = idCotiza;
	}
	public ProspectoOperaciones getProspectoOperaciones() {
		return prospectoOperaciones;
	}
	public void setProspectoOperaciones(ProspectoOperaciones prospectoOperaciones) {
		this.prospectoOperaciones = prospectoOperaciones;
	}
	public Vehiculos getVehiculos() {
		return vehiculos;
	}
	public void setVehiculos(Vehiculos vehiculos) {
		this.vehiculos = vehiculos;
	}
	public Long getIdCotiza() {
		return idCotiza;
	}
	public void setIdCotiza(Long idCotiza) {
		this.idCotiza = idCotiza;
	}
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result
				+ ((idCotiza == null) ? 0 : idCotiza.hashCode());
		result = prime
				* result
				+ ((prospectoOperaciones == null) ? 0 : prospectoOperaciones
						.hashCode());
		result = prime * result
				+ ((vehiculos == null) ? 0 : vehiculos.hashCode());
		return result;
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		final VwBitCotizacionesId other = (VwBitCotizacionesId) obj;
		if (idCotiza == null) {
			if (other.idCotiza != null)
				return false;
		} else if (!idCotiza.equals(other.idCotiza))
			return false;
		if (prospectoOperaciones == null) {
			if (other.prospectoOperaciones != null)
				return false;
		} else if (!prospectoOperaciones.equals(other.prospectoOperaciones))
			return false;
		if (vehiculos == null) {
			if (other.vehiculos != null)
				return false;
		} else if (!vehiculos.equals(other.vehiculos))
			return false;
		return true;
	}
}
