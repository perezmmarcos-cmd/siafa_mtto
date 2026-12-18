package finanmadrid.persistencia.pojo;

import java.io.Serializable;

@SuppressWarnings("serial")
public class SqlProveedoresPagoId implements Serializable 
{
	private Cotizaciones cotizaciones;
	private CatOpcionesAccesorios catOpcionesAccesorios;
	
	public SqlProveedoresPagoId() 
	{
		super();
	}
	
	public SqlProveedoresPagoId(Cotizaciones cotizaciones, CatOpcionesAccesorios catOpcionesAccesorios) 
	{
		super();
		this.cotizaciones = cotizaciones;
		this.catOpcionesAccesorios = catOpcionesAccesorios;
	}
	
	public CatOpcionesAccesorios getCatOpcionesAccesorios() {
		return catOpcionesAccesorios;
	}
	public void setCatOpcionesAccesorios(CatOpcionesAccesorios catOpcionesAccesorios) {
		this.catOpcionesAccesorios = catOpcionesAccesorios;
	}
	public Cotizaciones getCotizaciones() {
		return cotizaciones;
	}
	public void setCotizaciones(Cotizaciones cotizaciones) {
		this.cotizaciones = cotizaciones;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime
				* result
				+ ((catOpcionesAccesorios == null) ? 0 : catOpcionesAccesorios
						.hashCode());
		result = prime * result
				+ ((cotizaciones == null) ? 0 : cotizaciones.hashCode());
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
		SqlProveedoresPagoId other = (SqlProveedoresPagoId) obj;
		if (catOpcionesAccesorios == null) {
			if (other.catOpcionesAccesorios != null)
				return false;
		} else if (!catOpcionesAccesorios.equals(other.catOpcionesAccesorios))
			return false;
		if (cotizaciones == null) {
			if (other.cotizaciones != null)
				return false;
		} else if (!cotizaciones.equals(other.cotizaciones))
			return false;
		return true;
	}
}
