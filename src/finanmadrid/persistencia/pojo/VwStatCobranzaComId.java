package finanmadrid.persistencia.pojo;

import java.io.Serializable;
@SuppressWarnings("serial")
public class VwStatCobranzaComId implements Serializable
{
	private Cartera cartera;
	private EmpresasCartera empresasCartera;
	
	public VwStatCobranzaComId() {
		super();
	}
	public VwStatCobranzaComId(Cartera cartera, EmpresasCartera empresasCartera) {
		super();
		this.cartera = cartera;
		this.empresasCartera = empresasCartera;
	}
	public Cartera getCartera() {
		return cartera;
	}
	public void setCartera(Cartera cartera) {
		this.cartera = cartera;
	}
	public EmpresasCartera getEmpresasCartera() {
		return empresasCartera;
	}
	public void setEmpresasCartera(EmpresasCartera empresasCartera) {
		this.empresasCartera = empresasCartera;
	}
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((cartera == null) ? 0 : cartera.hashCode());
		result = prime * result
				+ ((empresasCartera == null) ? 0 : empresasCartera.hashCode());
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
		VwStatCobranzaComId other = (VwStatCobranzaComId) obj;
		if (cartera == null) {
			if (other.cartera != null)
				return false;
		} else if (!cartera.equals(other.cartera))
			return false;
		if (empresasCartera == null) {
			if (other.empresasCartera != null)
				return false;
		} else if (!empresasCartera.equals(other.empresasCartera))
			return false;
		return true;
	} 
}
