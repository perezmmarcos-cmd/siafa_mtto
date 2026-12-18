package finanmadrid.persistencia.pojo;

/**
 * FmatfTRefPolizasId entity. @author MyEclipse Persistence Tools
 */
@SuppressWarnings("serial")
public class FmatfTRefPolizasId implements java.io.Serializable {

	// Fields

	private Cotizaciones cotizaciones;
	private CatAccesoriosFinanciados catAccesoriosFinanciados;

	// Constructors

	/** default constructor */
	public FmatfTRefPolizasId() {
	}

	/** full constructor */
	public FmatfTRefPolizasId(Cotizaciones cotizaciones,
			CatAccesoriosFinanciados catAccesoriosFinanciados) {
		this.cotizaciones = cotizaciones;
		this.catAccesoriosFinanciados = catAccesoriosFinanciados;
	}

	// Property accessors

	public Cotizaciones getCotizaciones() {
		return this.cotizaciones;
	}

	public void setCotizaciones(Cotizaciones cotizaciones) {
		this.cotizaciones = cotizaciones;
	}

	public CatAccesoriosFinanciados getCatAccesoriosFinanciados() {
		return this.catAccesoriosFinanciados;
	}

	public void setCatAccesoriosFinanciados(
			CatAccesoriosFinanciados catAccesoriosFinanciados) {
		this.catAccesoriosFinanciados = catAccesoriosFinanciados;
	}

	public boolean equals(Object other) {
		if ((this == other))
			return true;
		if ((other == null))
			return false;
		if (!(other instanceof FmatfTRefPolizasId))
			return false;
		FmatfTRefPolizasId castOther = (FmatfTRefPolizasId) other;

		return ((this.getCotizaciones() == castOther.getCotizaciones()) || (this
				.getCotizaciones() != null
				&& castOther.getCotizaciones() != null && this
				.getCotizaciones().equals(castOther.getCotizaciones())))
				&& ((this.getCatAccesoriosFinanciados() == castOther
						.getCatAccesoriosFinanciados()) || (this
						.getCatAccesoriosFinanciados() != null
						&& castOther.getCatAccesoriosFinanciados() != null && this
						.getCatAccesoriosFinanciados().equals(
								castOther.getCatAccesoriosFinanciados())));
	}

	public int hashCode() {
		int result = 17;

		result = 37
				* result
				+ (getCotizaciones() == null ? 0 : this.getCotizaciones()
						.hashCode());
		result = 37
				* result
				+ (getCatAccesoriosFinanciados() == null ? 0 : this
						.getCatAccesoriosFinanciados().hashCode());
		return result;
	}

}