package finanmadrid.persistencia.pojo;

import java.util.Date;

/**
 * FmatfTRelCostosAccesorios entity. @author MyEclipse Persistence Tools
 */

public class FmatfTRelCostosAccesorios implements java.io.Serializable {

	// Fields

	/**
	 * 
	 */
	private static final long serialVersionUID = -821363776873179954L;
	private FmatfTRelCostosAccesoriosId id;
	private CatOpcionesAccesorios catOpcionesAccesorios;
	private Double costoTotal;
	private Double pctComision;
	private Date fechaIniVig;
	private Date fechaFinVig;
	private Long plazo;

	// Constructors

	/** default constructor */
	public FmatfTRelCostosAccesorios() {
	}

	/** minimal constructor */
	public FmatfTRelCostosAccesorios(FmatfTRelCostosAccesoriosId id,
			CatOpcionesAccesorios catOpcionesAccesorios, Double costoTotal,
			Double pctComision, Date fechaIniVig) {
		this.id = id;
		this.catOpcionesAccesorios = catOpcionesAccesorios;
		this.costoTotal = costoTotal;
		this.pctComision = pctComision;
		this.fechaIniVig = fechaIniVig;
	}

	/** full constructor */
	public FmatfTRelCostosAccesorios(FmatfTRelCostosAccesoriosId id,
			CatOpcionesAccesorios catOpcionesAccesorios, Double costoTotal,
			Double pctComision, Date fechaIniVig, Date fechaFinVig, Long plazo) {
		this.id = id;
		this.catOpcionesAccesorios = catOpcionesAccesorios;
		this.costoTotal = costoTotal;
		this.pctComision = pctComision;
		this.fechaIniVig = fechaIniVig;
		this.fechaFinVig = fechaFinVig;
		this.plazo = plazo;
	}

	// Property accessors

	public FmatfTRelCostosAccesoriosId getId() {
		return this.id;
	}

	public void setId(FmatfTRelCostosAccesoriosId id) {
		this.id = id;
	}

	public CatOpcionesAccesorios getCatOpcionesAccesorios() {
		return this.catOpcionesAccesorios;
	}

	public void setCatOpcionesAccesorios(
			CatOpcionesAccesorios catOpcionesAccesorios) {
		this.catOpcionesAccesorios = catOpcionesAccesorios;
	}

	public Double getCostoTotal() {
		return this.costoTotal;
	}

	public void setCostoTotal(Double costoTotal) {
		this.costoTotal = costoTotal;
	}

	public Double getPctComision() {
		return this.pctComision;
	}

	public void setPctComision(Double pctComision) {
		this.pctComision = pctComision;
	}

	public Date getFechaIniVig() {
		return this.fechaIniVig;
	}

	public void setFechaIniVig(Date fechaIniVig) {
		this.fechaIniVig = fechaIniVig;
	}

	public Date getFechaFinVig() {
		return this.fechaFinVig;
	}

	public void setFechaFinVig(Date fechaFinVig) {
		this.fechaFinVig = fechaFinVig;
	}

	public Long getPlazo() {
		return plazo;
	}

	public void setPlazo(Long plazo) {
		this.plazo = plazo;
	}

}