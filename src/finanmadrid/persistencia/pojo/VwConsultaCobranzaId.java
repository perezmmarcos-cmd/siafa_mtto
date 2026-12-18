package finanmadrid.persistencia.pojo;

import java.io.Serializable;
@SuppressWarnings("serial")
public class VwConsultaCobranzaId implements Serializable 
{
	private DetalleCartera detalleCartera;
	private VwClientesProspecto vwClientesProspecto;
	
	public VwConsultaCobranzaId() {
		super();
	}
	public VwConsultaCobranzaId(DetalleCartera detalleCartera,
			VwClientesProspecto vwClientesProspecto) {
		super();
		this.detalleCartera = detalleCartera;
		this.vwClientesProspecto = vwClientesProspecto;
	}
	public DetalleCartera getDetalleCartera() {
		return detalleCartera;
	}
	public void setDetalleCartera(DetalleCartera detalleCartera) {
		this.detalleCartera = detalleCartera;
	}
	public VwClientesProspecto getVwClientesProspecto() {
		return vwClientesProspecto;
	}
	public void setVwClientesProspecto(VwClientesProspecto vwClientesProspecto) {
		this.vwClientesProspecto = vwClientesProspecto;
	}
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result
				+ ((detalleCartera == null) ? 0 : detalleCartera.hashCode());
		result = prime
				* result
				+ ((vwClientesProspecto == null) ? 0 : vwClientesProspecto
						.hashCode());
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
		VwConsultaCobranzaId other = (VwConsultaCobranzaId) obj;
		if (detalleCartera == null) {
			if (other.detalleCartera != null)
				return false;
		} else if (!detalleCartera.equals(other.detalleCartera))
			return false;
		if (vwClientesProspecto == null) {
			if (other.vwClientesProspecto != null)
				return false;
		} else if (!vwClientesProspecto.equals(other.vwClientesProspecto))
			return false;
		return true;
	}
}
