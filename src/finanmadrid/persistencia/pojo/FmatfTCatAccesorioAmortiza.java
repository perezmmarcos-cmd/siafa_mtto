package finanmadrid.persistencia.pojo;

import java.util.HashSet;
import java.util.Set;

import finanmadrid.persistencia.pojo.cobros.FmatfTCobroAmortizaDetalle;

/**
 * FmatfTCatAccesorioAmortiza entity. @author MyEclipse Persistence Tools
 */

public class FmatfTCatAccesorioAmortiza implements java.io.Serializable {


	private static final long serialVersionUID = 6260729642523100885L;
	
	private Long idAccesorio;
	private String descripcion;
	private Set<FmatfTCobroAmortizaDetalle> fmatfTCobroAmortizaDetalles = new HashSet<FmatfTCobroAmortizaDetalle>(0);
	private Set<FmatfTAmortizacionesDetalle> fmatfTAmortizacionesDetalles = new HashSet<FmatfTAmortizacionesDetalle>(0);

	// Constructors

	/** default constructor */
	public FmatfTCatAccesorioAmortiza() {
	}

	public FmatfTCatAccesorioAmortiza(Long idAccesorio) {
		this.idAccesorio = idAccesorio;
	
	}
	
	/** minimal constructor */
	public FmatfTCatAccesorioAmortiza(Long idAccesorio, String descripcion) {
		this.idAccesorio = idAccesorio;
		this.descripcion = descripcion;
	}

	/** full constructor */
	public FmatfTCatAccesorioAmortiza(Long idAccesorio, String descripcion, Set<FmatfTAmortizacionesDetalle> fmatfTAmortizacionesDetalles) {
		this.idAccesorio = idAccesorio;
		this.descripcion = descripcion;
		this.fmatfTAmortizacionesDetalles = fmatfTAmortizacionesDetalles;
	}

	
	public FmatfTCatAccesorioAmortiza(Long idAccesorio, String descripcion, Set<FmatfTCobroAmortizaDetalle> fmatfTCobroAmortizaDetalles, Set<FmatfTAmortizacionesDetalle> fmatfTAmortizacionesDetalles) {
		super();
		this.idAccesorio = idAccesorio;
		this.descripcion = descripcion;
		this.fmatfTCobroAmortizaDetalles = fmatfTCobroAmortizaDetalles;
		this.fmatfTAmortizacionesDetalles = fmatfTAmortizacionesDetalles;
	}

	public Long getIdAccesorio() {
		return this.idAccesorio;
	}

	public void setIdAccesorio(Long idAccesorio) {
		this.idAccesorio = idAccesorio;
	}

	public String getDescripcion() {
		return this.descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public Set<FmatfTCobroAmortizaDetalle> getFmatfTCobroAmortizaDetalles() {
		return fmatfTCobroAmortizaDetalles;
	}

	public void setFmatfTCobroAmortizaDetalles(Set<FmatfTCobroAmortizaDetalle> fmatfTCobroAmortizaDetalles) {
		this.fmatfTCobroAmortizaDetalles = fmatfTCobroAmortizaDetalles;
	}

	public Set<FmatfTAmortizacionesDetalle> getFmatfTAmortizacionesDetalles() {
		return this.fmatfTAmortizacionesDetalles;
	}

	public void setFmatfTAmortizacionesDetalles(Set<FmatfTAmortizacionesDetalle> fmatfTAmortizacionesDetalles) {
		this.fmatfTAmortizacionesDetalles = fmatfTAmortizacionesDetalles;
	}

}