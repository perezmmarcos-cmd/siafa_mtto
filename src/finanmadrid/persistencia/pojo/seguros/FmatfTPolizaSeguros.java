package finanmadrid.persistencia.pojo.seguros;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import finanmadrid.persistencia.pojo.Operaciones;

/**
 * FmatfTPolizaSeguros entity. @author MyEclipse Persistence Tools
 */

public class FmatfTPolizaSeguros implements java.io.Serializable {

	private static final long serialVersionUID = -578049753163755936L;
	
	// Fields

	private Long idPolizaSeguros;
	private FmatfTCatEstatusPoliza fmatfTCatEstatusPoliza;
	private Operaciones operaciones;
	private FmatfTCotizacionSeguro fmatfTCotizacionSeguro;
	private FmatfTCatTipoSeguro fmatfTCatTipoSeguro;
	private FmatfTCatTipoBroker fmatfTCatTipoBroker;
	private String poliza;
	private Date fechaAplicacion;
	private Date fechaCreacion;
	private Set fmatfTSeguimientoRenSegs = new HashSet(0);

	// Constructors

	public FmatfTPolizaSeguros(Long idPolizaSeguros) {
		this.idPolizaSeguros =idPolizaSeguros;
	}

	/** default constructor */
	public FmatfTPolizaSeguros() {
	}

	/** minimal constructor */
	public FmatfTPolizaSeguros(Long idPolizaSeguros,
			FmatfTCatEstatusPoliza fmatfTCatEstatusPoliza,
			FmatfTCotizacionSeguro fmatfTCotizacionSeguro,
			FmatfTCatTipoSeguro fmatfTCatTipoSeguro,
			FmatfTCatTipoBroker fmatfTCatTipoBroker, String poliza,
			Date fechaAplicacion, Date fechaCreacion) {
		this.idPolizaSeguros = idPolizaSeguros;
		this.fmatfTCatEstatusPoliza = fmatfTCatEstatusPoliza;
		this.fmatfTCotizacionSeguro = fmatfTCotizacionSeguro;
		this.fmatfTCatTipoSeguro = fmatfTCatTipoSeguro;
		this.fmatfTCatTipoBroker = fmatfTCatTipoBroker;
		this.poliza = poliza;
		this.fechaAplicacion = fechaAplicacion;
		this.fechaCreacion = fechaCreacion;
	}

	/** full constructor */
	public FmatfTPolizaSeguros(Long idPolizaSeguros,
			FmatfTCatEstatusPoliza fmatfTCatEstatusPoliza,
			Operaciones operaciones,
			FmatfTCotizacionSeguro fmatfTCotizacionSeguro,
			FmatfTCatTipoSeguro fmatfTCatTipoSeguro,
			FmatfTCatTipoBroker fmatfTCatTipoBroker, String poliza,
			Date fechaAplicacion, Date fechaCreacion,
			Set fmatfTSeguimientoRenSegs) {
		this.idPolizaSeguros = idPolizaSeguros;
		this.fmatfTCatEstatusPoliza = fmatfTCatEstatusPoliza;
		this.operaciones = operaciones;
		this.fmatfTCotizacionSeguro = fmatfTCotizacionSeguro;
		this.fmatfTCatTipoSeguro = fmatfTCatTipoSeguro;
		this.fmatfTCatTipoBroker = fmatfTCatTipoBroker;
		this.poliza = poliza;
		this.fechaAplicacion = fechaAplicacion;
		this.fechaCreacion = fechaCreacion;
		this.fmatfTSeguimientoRenSegs = fmatfTSeguimientoRenSegs;
	}

	// Property accessors

	public Long getIdPolizaSeguros() {
		return this.idPolizaSeguros;
	}

	public void setIdPolizaSeguros(Long idPolizaSeguros) {
		this.idPolizaSeguros = idPolizaSeguros;
	}

	public FmatfTCatEstatusPoliza getFmatfTCatEstatusPoliza() {
		return this.fmatfTCatEstatusPoliza;
	}

	public void setFmatfTCatEstatusPoliza(
			FmatfTCatEstatusPoliza fmatfTCatEstatusPoliza) {
		this.fmatfTCatEstatusPoliza = fmatfTCatEstatusPoliza;
	}

	public Operaciones getOperaciones() {
		return this.operaciones;
	}

	public void setOperaciones(Operaciones operaciones) {
		this.operaciones = operaciones;
	}

	public FmatfTCotizacionSeguro getFmatfTCotizacionSeguro() {
		return this.fmatfTCotizacionSeguro;
	}

	public void setFmatfTCotizacionSeguro(
			FmatfTCotizacionSeguro fmatfTCotizacionSeguro) {
		this.fmatfTCotizacionSeguro = fmatfTCotizacionSeguro;
	}

	public FmatfTCatTipoSeguro getFmatfTCatTipoSeguro() {
		return this.fmatfTCatTipoSeguro;
	}

	public void setFmatfTCatTipoSeguro(FmatfTCatTipoSeguro fmatfTCatTipoSeguro) {
		this.fmatfTCatTipoSeguro = fmatfTCatTipoSeguro;
	}

	public FmatfTCatTipoBroker getFmatfTCatTipoBroker() {
		return this.fmatfTCatTipoBroker;
	}

	public void setFmatfTCatTipoBroker(FmatfTCatTipoBroker fmatfTCatTipoBroker) {
		this.fmatfTCatTipoBroker = fmatfTCatTipoBroker;
	}

	public String getPoliza() {
		return this.poliza;
	}

	public void setPoliza(String poliza) {
		this.poliza = poliza;
	}

	public Date getFechaAplicacion() {
		return this.fechaAplicacion;
	}

	public void setFechaAplicacion(Date fechaAplicacion) {
		this.fechaAplicacion = fechaAplicacion;
	}

	public Date getFechaCreacion() {
		return this.fechaCreacion;
	}

	public void setFechaCreacion(Date fechaCreacion) {
		this.fechaCreacion = fechaCreacion;
	}

	public Set getFmatfTSeguimientoRenSegs() {
		return this.fmatfTSeguimientoRenSegs;
	}

	public void setFmatfTSeguimientoRenSegs(Set fmatfTSeguimientoRenSegs) {
		this.fmatfTSeguimientoRenSegs = fmatfTSeguimientoRenSegs;
	}

}