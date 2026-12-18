package finanmadrid.persistencia.pojo;

@SuppressWarnings("serial")
public class VwProspectoProveedorId implements java.io.Serializable  
{
	private ProspectoOperaciones prospectoOperaciones; 
	private CatOpcionesAccesorios catOpcionesAccesorios;
	public VwProspectoProveedorId() {
		super();
	}
	public VwProspectoProveedorId(ProspectoOperaciones prospectoOperaciones,
			CatOpcionesAccesorios catOpcionesAccesorios) {
		super();
		this.prospectoOperaciones = prospectoOperaciones;
		this.catOpcionesAccesorios = catOpcionesAccesorios;
	}
	public ProspectoOperaciones getProspectoOperaciones() {
		return prospectoOperaciones;
	}
	public void setProspectoOperaciones(ProspectoOperaciones prospectoOperaciones) {
		this.prospectoOperaciones = prospectoOperaciones;
	}
	public CatOpcionesAccesorios getCatOpcionesAccesorios() {
		return catOpcionesAccesorios;
	}
	public void setCatOpcionesAccesorios(CatOpcionesAccesorios catOpcionesAccesorios) {
		this.catOpcionesAccesorios = catOpcionesAccesorios;
	}
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime
				* result
				+ ((catOpcionesAccesorios == null) ? 0 : catOpcionesAccesorios
						.hashCode());
		result = prime
				* result
				+ ((prospectoOperaciones == null) ? 0 : prospectoOperaciones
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
		final VwProspectoProveedorId other = (VwProspectoProveedorId) obj;
		if (catOpcionesAccesorios == null) {
			if (other.catOpcionesAccesorios != null)
				return false;
		} else if (!catOpcionesAccesorios.equals(other.catOpcionesAccesorios))
			return false;
		if (prospectoOperaciones == null) {
			if (other.prospectoOperaciones != null)
				return false;
		} else if (!prospectoOperaciones.equals(other.prospectoOperaciones))
			return false;
		return true;
	}

}
