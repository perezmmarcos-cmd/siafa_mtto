package finanmadrid.persistencia.pojo;

import java.util.Date;

/**
 * FmatfTBitEstatusCartera entity. @author MyEclipse Persistence Tools
 */

public class FmatfTBitEstatusCartera implements java.io.Serializable {

	// Fields

	private Integer idBit;
	private FmatfTCatEstatusCartera fmatfTCatEstatusCarteraByIdEstatusPosterior;
	private CatPeriodosContables catPeriodosContables;
	private FmatfTCatEstatusCartera fmatfTCatEstatusCarteraByIdEstatusAnterior;
	private Operaciones operaciones;
	private Date fechaCreacion;

	// Constructors

	/** default constructor */
	public FmatfTBitEstatusCartera() {
	}

	/** full constructor */
	public FmatfTBitEstatusCartera(
			FmatfTCatEstatusCartera fmatfTCatEstatusCarteraByIdEstatusPosterior,
			CatPeriodosContables catPeriodosContables,
			FmatfTCatEstatusCartera fmatfTCatEstatusCarteraByIdEstatusAnterior,
			Operaciones operaciones, Date fechaCreacion) {
		this.fmatfTCatEstatusCarteraByIdEstatusPosterior = fmatfTCatEstatusCarteraByIdEstatusPosterior;
		this.catPeriodosContables = catPeriodosContables;
		this.fmatfTCatEstatusCarteraByIdEstatusAnterior = fmatfTCatEstatusCarteraByIdEstatusAnterior;
		this.operaciones = operaciones;
		this.fechaCreacion = fechaCreacion;
	}

	// Property accessors

	public Integer getIdBit() {
		return this.idBit;
	}

	public void setIdBit(Integer idBit) {
		this.idBit = idBit;
	}

	public FmatfTCatEstatusCartera getFmatfTCatEstatusCarteraByIdEstatusPosterior() {
		return this.fmatfTCatEstatusCarteraByIdEstatusPosterior;
	}

	public void setFmatfTCatEstatusCarteraByIdEstatusPosterior(
			FmatfTCatEstatusCartera fmatfTCatEstatusCarteraByIdEstatusPosterior) {
		this.fmatfTCatEstatusCarteraByIdEstatusPosterior = fmatfTCatEstatusCarteraByIdEstatusPosterior;
	}

	public CatPeriodosContables getCatPeriodosContables() {
		return this.catPeriodosContables;
	}

	public void setCatPeriodosContables(
			CatPeriodosContables catPeriodosContables) {
		this.catPeriodosContables = catPeriodosContables;
	}

	public FmatfTCatEstatusCartera getFmatfTCatEstatusCarteraByIdEstatusAnterior() {
		return this.fmatfTCatEstatusCarteraByIdEstatusAnterior;
	}

	public void setFmatfTCatEstatusCarteraByIdEstatusAnterior(
			FmatfTCatEstatusCartera fmatfTCatEstatusCarteraByIdEstatusAnterior) {
		this.fmatfTCatEstatusCarteraByIdEstatusAnterior = fmatfTCatEstatusCarteraByIdEstatusAnterior;
	}

	public Operaciones getOperaciones() {
		return this.operaciones;
	}

	public void setOperaciones(Operaciones operaciones) {
		this.operaciones = operaciones;
	}

	public Date getFechaCreacion() {
		return this.fechaCreacion;
	}

	public void setFechaCreacion(Date fechaCreacion) {
		this.fechaCreacion = fechaCreacion;
	}

}