package finanmadrid.persistencia.pojo;

import java.io.Serializable;
@SuppressWarnings("serial")
public class RelModalidadTipoId implements Serializable 
{
	private CatModalidades catModalidades;
    private CatTipoVehiculo catTipoVehiculo;
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result
				+ ((catModalidades == null) ? 0 : catModalidades.hashCode());
		result = prime * result
				+ ((catTipoVehiculo == null) ? 0 : catTipoVehiculo.hashCode());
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
		final RelModalidadTipoId other = (RelModalidadTipoId) obj;
		if (catModalidades == null) {
			if (other.catModalidades != null)
				return false;
		} else if (!catModalidades.equals(other.catModalidades))
			return false;
		if (catTipoVehiculo == null) {
			if (other.catTipoVehiculo != null)
				return false;
		} else if (!catTipoVehiculo.equals(other.catTipoVehiculo))
			return false;
		return true;
	}
	public CatModalidades getCatModalidades() {
		return catModalidades;
	}
	public void setCatModalidades(CatModalidades catModalidades) {
		this.catModalidades = catModalidades;
	}
	public CatTipoVehiculo getCatTipoVehiculo() {
		return catTipoVehiculo;
	}
	public void setCatTipoVehiculo(CatTipoVehiculo catTipoVehiculo) {
		this.catTipoVehiculo = catTipoVehiculo;
	}
	public RelModalidadTipoId() {
		super();
	}
	public RelModalidadTipoId(CatModalidades catModalidades,
			CatTipoVehiculo catTipoVehiculo) {
		super();
		this.catModalidades = catModalidades;
		this.catTipoVehiculo = catTipoVehiculo;
	}
}
