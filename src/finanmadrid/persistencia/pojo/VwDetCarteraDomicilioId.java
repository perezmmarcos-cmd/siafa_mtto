package finanmadrid.persistencia.pojo;

import java.io.Serializable;
@SuppressWarnings("serial")
public class VwDetCarteraDomicilioId implements Serializable 
{
	private RelDetalleCartera relDetalleCartera;
	private Domicilios domicilios;
	
	public VwDetCarteraDomicilioId() {
		super();
	}
	public Domicilios getDomicilios() {
		return domicilios;
	}
	public void setDomicilios(Domicilios domicilios) {
		this.domicilios = domicilios;
	}
	public RelDetalleCartera getRelDetalleCartera() {
		return relDetalleCartera;
	}
	public void setRelDetalleCartera(RelDetalleCartera relDetalleCartera) {
		this.relDetalleCartera = relDetalleCartera;
	}
	public VwDetCarteraDomicilioId(RelDetalleCartera relDetalleCartera,
			Domicilios domicilios) {
		super();
		this.relDetalleCartera = relDetalleCartera;
		this.domicilios = domicilios;
	}
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result
				+ ((domicilios == null) ? 0 : domicilios.hashCode());
		result = prime
				* result
				+ ((relDetalleCartera == null) ? 0 : relDetalleCartera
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
		VwDetCarteraDomicilioId other = (VwDetCarteraDomicilioId) obj;
		if (domicilios == null) {
			if (other.domicilios != null)
				return false;
		} else if (!domicilios.equals(other.domicilios))
			return false;
		if (relDetalleCartera == null) {
			if (other.relDetalleCartera != null)
				return false;
		} else if (!relDetalleCartera.equals(other.relDetalleCartera))
			return false;
		return true;
	}
}
