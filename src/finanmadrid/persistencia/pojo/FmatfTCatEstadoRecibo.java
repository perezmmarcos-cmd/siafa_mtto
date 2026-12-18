package finanmadrid.persistencia.pojo;

import java.util.HashSet;
import java.util.Set;

/**
 * FmatfTCatEstadoRecibo entity. @author MyEclipse Persistence Tools
 */

public class FmatfTCatEstadoRecibo implements java.io.Serializable {

	private static final long serialVersionUID = 1096393266804645943L;
	
	private Long cveEstadoRecibo;
	private String descripcion;
	private Set<FmatfTAmortizacionesDetalle> fmatfTAmortizacionesDetalles = new HashSet<FmatfTAmortizacionesDetalle>(0);

	// Constructors

	/** default constructor */
	public FmatfTCatEstadoRecibo() {
	}

	public FmatfTCatEstadoRecibo(Long cveEstadoRecibo) {
		this.cveEstadoRecibo = cveEstadoRecibo;
	}
	
	/** minimal constructor */
	public FmatfTCatEstadoRecibo(Long cveEstadoRecibo, String descripcion) {
		this.cveEstadoRecibo = cveEstadoRecibo;
		this.descripcion = descripcion;
	}

	/** full constructor */
	public FmatfTCatEstadoRecibo(Long cveEstadoRecibo, String descripcion, Set<FmatfTAmortizacionesDetalle> fmatfTAmortizacionesDetalles) {
		this.cveEstadoRecibo = cveEstadoRecibo;
		this.descripcion = descripcion;
		this.fmatfTAmortizacionesDetalles = fmatfTAmortizacionesDetalles;
	}

	// Property accessors

	public Long getCveEstadoRecibo() {
		return this.cveEstadoRecibo;
	}

	public void setCveEstadoRecibo(Long cveEstadoRecibo) {
		this.cveEstadoRecibo = cveEstadoRecibo;
	}

	public String getDescripcion() {
		return this.descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public Set<FmatfTAmortizacionesDetalle> getFmatfTAmortizacionesDetalles() {
		return this.fmatfTAmortizacionesDetalles;
	}

	public void setFmatfTAmortizacionesDetalles(Set<FmatfTAmortizacionesDetalle> fmatfTAmortizacionesDetalles) {
		this.fmatfTAmortizacionesDetalles = fmatfTAmortizacionesDetalles;
	}

}