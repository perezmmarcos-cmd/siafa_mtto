package finanmadrid.persistencia.pojo.reportes;

import finanmadrid.persistencia.pojo.FmatfTCatTiposCartera;

/**
 * FmatfTCalificacionCartera entity. @author MyEclipse Persistence Tools
 */

public class FmatfTCatRangosCalCartera implements java.io.Serializable {

	private static final long serialVersionUID = 8980998770860283094L;
	
	private Long idRangosCalCartera;
	private Double rangoDe;
	private Double rangoHasta;
	private String calificacion;
	private FmatfTCatTiposCartera fmatfTCatTiposCartera;

	// Constructors

	/** default constructor */
	public FmatfTCatRangosCalCartera() {
	}

	public FmatfTCatRangosCalCartera(Long idRangosCalCartera, Double rangoDe,
			Double rangoHasta, String calificacion, FmatfTCatTiposCartera fmatfTCatTiposCartera) {
		super();
		this.idRangosCalCartera = idRangosCalCartera;
		this.rangoDe = rangoDe;
		this.rangoHasta = rangoHasta;
		this.calificacion = calificacion;
		this.fmatfTCatTiposCartera = fmatfTCatTiposCartera;
	}

	// Property accessors

	public Long getIdRangosCalCartera() {
		return idRangosCalCartera;
	}

	public void setIdRangosCalCartera(Long idRangosCalCartera) {
		this.idRangosCalCartera = idRangosCalCartera;
	}

	public Double getRangoDe() {
		return rangoDe;
	}

	public void setRangoDe(Double rangoDe) {
		this.rangoDe = rangoDe;
	}

	public Double getRangoHasta() {
		return rangoHasta;
	}

	public void setRangoHasta(Double rangoHasta) {
		this.rangoHasta = rangoHasta;
	}

	public String getCalificacion() {
		return calificacion;
	}

	public void setCalificacion(String calificacion) {
		this.calificacion = calificacion;
	}

	public FmatfTCatTiposCartera getFmatfTCatTiposCartera() {
		return fmatfTCatTiposCartera;
	}

	public void setFmatfTCatTiposCartera(FmatfTCatTiposCartera fmatfTCatTiposCartera) {
		this.fmatfTCatTiposCartera = fmatfTCatTiposCartera;
	}

	
}