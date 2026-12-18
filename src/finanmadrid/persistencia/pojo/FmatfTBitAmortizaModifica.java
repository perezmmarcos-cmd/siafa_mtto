package finanmadrid.persistencia.pojo;

import java.math.BigDecimal;
import java.util.Date;


/**
 * FmatfTBitAmortizaModifica entity. @author MyEclipse Persistence Tools
 */

public class FmatfTBitAmortizaModifica implements java.io.Serializable {

	// Fields

	/**
	 * 
	 */
	private static final long serialVersionUID = -1968492334623619977L;
	
	private Integer idBitacora;
	private CatUsuarios catUsuarios;
	private Amortizaciones amortizaciones;
	private BigDecimal mensualidadAnt;
	private Long plazoAnt;
	private BigDecimal mensualidad;
	private Long plazo;
	private Date fechaCreacion;
	private BigDecimal comisionCarAnterior;
	private BigDecimal comisionCarActual;
	// Constructors

	/** default constructor */
	public FmatfTBitAmortizaModifica() {
		this.fechaCreacion = new Date();
	}

	/** minimal constructor */
	public FmatfTBitAmortizaModifica(Integer idBitacora,
			CatUsuarios catUsuarios, Amortizaciones amortizaciones,
			Date fechaCreacion) {
		this.idBitacora = idBitacora;
		this.catUsuarios = catUsuarios;
		this.amortizaciones = amortizaciones;
		this.fechaCreacion = fechaCreacion;
	}
	public FmatfTBitAmortizaModifica(Integer idBitacora) {
		this.idBitacora = idBitacora;
	}
	/** full constructor */
	public FmatfTBitAmortizaModifica(Integer idBitacora,
			CatUsuarios catUsuarios, Amortizaciones amortizaciones,
			BigDecimal mensualidadAnt, Long plazoAnt, BigDecimal mensualidad,
			Long plazo, Date fechaCreacion) {
		this.idBitacora = idBitacora;
		this.catUsuarios = catUsuarios;
		this.amortizaciones = amortizaciones;
		this.mensualidadAnt = mensualidadAnt;
		this.plazoAnt = plazoAnt;
		this.mensualidad = mensualidad;
		this.plazo = plazo;
		this.fechaCreacion = fechaCreacion;
	}

	// Property accessors

	public Integer getIdBitacora() {
		return this.idBitacora;
	}

	public void setIdBitacora(Integer idBitacora) {
		this.idBitacora = idBitacora;
	}

	public CatUsuarios getCatUsuarios() {
		return this.catUsuarios;
	}

	public void setCatUsuarios(CatUsuarios catUsuarios) {
		this.catUsuarios = catUsuarios;
	}

	public Amortizaciones getAmortizaciones() {
		return this.amortizaciones;
	}

	public void setAmortizaciones(Amortizaciones amortizaciones) {
		this.amortizaciones = amortizaciones;
	}

	public BigDecimal getMensualidadAnt() {
		return this.mensualidadAnt;
	}

	public void setMensualidadAnt(BigDecimal mensualidadAnt) {
		this.mensualidadAnt = mensualidadAnt;
	}

	public Long getPlazoAnt() {
		return this.plazoAnt;
	}

	public void setPlazoAnt(Long plazoAnt) {
		this.plazoAnt = plazoAnt;
	}

	public BigDecimal getMensualidad() {
		return this.mensualidad;
	}

	public void setMensualidad(BigDecimal mensualidad) {
		this.mensualidad = mensualidad;
	}

	public Long getPlazo() {
		return this.plazo;
	}

	public void setPlazo(Long plazo) {
		this.plazo = plazo;
	}

	public Date getFechaCreacion() {
		return this.fechaCreacion;
	}

	public void setFechaCreacion(Date fechaCreacion) {
		this.fechaCreacion = fechaCreacion;
	}

	public BigDecimal getComisionCarAnterior() {
		if(comisionCarAnterior!= null)
			return comisionCarAnterior;
		else
			return new BigDecimal(0.0);
		
	}

	public void setComisionCarAnterior(BigDecimal comisionCarAnterior) {
		this.comisionCarAnterior = comisionCarAnterior;
	}

	public BigDecimal getComisionCarActual() {
		if(comisionCarActual!= null)
			return comisionCarActual;
		else
			return new BigDecimal(0.0);
	}

	public void setComisionCarActual(BigDecimal comisionCarActual) {
		this.comisionCarActual = comisionCarActual;
	}

}