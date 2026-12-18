package finanmadrid.persistencia.pojo;

import java.util.HashSet;
import java.util.Set;

/**
 * RelDetalleCartera entity. @author MyEclipse Persistence Tools
 */

public class RelDetalleCartera implements java.io.Serializable 
{
	private static final long serialVersionUID = 1L;
	// Fields

	private Long idRelDetalleCartera;
	private Cobradores cobradores;
	private EmpresasCartera empresasCartera;
	private FmatfTCatCobranza fmatfTCatCobranza;
	private DetalleCartera detalleCartera;
	private Set<AccionesCobranza> accionesCobranzas = new HashSet<AccionesCobranza>(0);
	private Set<SeguimientosVehiculo> seguimientosVehiculos = new HashSet<SeguimientosVehiculo>(0);
	
	public RelDetalleCartera(Long idRelDetalleCartera, Cobradores cobradores,
			EmpresasCartera empresasCartera,
			FmatfTCatCobranza fmatfTCatCobranza, DetalleCartera detalleCartera,
			Set<AccionesCobranza> accionesCobranzas, Set<SeguimientosVehiculo> seguimientosVehiculos) {
		super();
		this.idRelDetalleCartera = idRelDetalleCartera;
		this.cobradores = cobradores;
		this.empresasCartera = empresasCartera;
		this.fmatfTCatCobranza = fmatfTCatCobranza;
		this.detalleCartera = detalleCartera;
		this.accionesCobranzas = accionesCobranzas;
		this.seguimientosVehiculos = seguimientosVehiculos;
	}

	public FmatfTCatCobranza getFmatfTCatCobranza() {
		return fmatfTCatCobranza;
	}

	public void setFmatfTCatCobranza(FmatfTCatCobranza fmatfTCatCobranza) {
		this.fmatfTCatCobranza = fmatfTCatCobranza;
	}

	// Constructors

	/** default constructor */
	public RelDetalleCartera() {
	}

	/** minimal constructor */
	public RelDetalleCartera(Long idRelDetalleCartera) {
		this.idRelDetalleCartera = idRelDetalleCartera;
	}

	/** full constructor */
	public RelDetalleCartera(Long idRelDetalleCartera, Cobradores cobradores,
			EmpresasCartera empresasCartera,
			DetalleCartera detalleCartera, 
			Set<AccionesCobranza> accionesCobranzas, Set<SeguimientosVehiculo> seguimientosVehiculos) {
		this.idRelDetalleCartera = idRelDetalleCartera;
		this.cobradores = cobradores;
		this.empresasCartera = empresasCartera;
		this.detalleCartera = detalleCartera;
		this.accionesCobranzas = accionesCobranzas;
		this.seguimientosVehiculos = seguimientosVehiculos;
	}

	// Property accessors

	public Long getIdRelDetalleCartera() {
		return this.idRelDetalleCartera;
	}

	public void setIdRelDetalleCartera(Long idRelDetalleCartera) {
		this.idRelDetalleCartera = idRelDetalleCartera;
	}

	public Cobradores getCobradores() {
		return this.cobradores;
	}

	public void setCobradores(Cobradores cobradores) {
		this.cobradores = cobradores;
	}

	public EmpresasCartera getEmpresasCartera() {
		return this.empresasCartera;
	}

	public void setEmpresasCartera(EmpresasCartera empresasCartera) {
		this.empresasCartera = empresasCartera;
	}
	public DetalleCartera getDetalleCartera() {
		return this.detalleCartera;
	}

	public void setDetalleCartera(DetalleCartera detalleCartera) {
		this.detalleCartera = detalleCartera;
	}

	public Set<AccionesCobranza> getAccionesCobranzas() {
		return this.accionesCobranzas;
	}

	public void setAccionesCobranzas(Set<AccionesCobranza> accionesCobranzas) {
		this.accionesCobranzas = accionesCobranzas;
	}

	public Set<SeguimientosVehiculo> getSeguimientosVehiculos() {
		return this.seguimientosVehiculos;
	}

	public void setSeguimientosVehiculos(Set<SeguimientosVehiculo> seguimientosVehiculos) {
		this.seguimientosVehiculos = seguimientosVehiculos;
	}

}