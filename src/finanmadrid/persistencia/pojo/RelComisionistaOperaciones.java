package finanmadrid.persistencia.pojo;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

/**
 * RelComisionistaOperaciones entity. @author MyEclipse Persistence Tools
 */

@SuppressWarnings("serial")
public class RelComisionistaOperaciones implements java.io.Serializable {

	// Fields
	private RelComisionistaOperacionesId id;
	private Double importeAsignado;
	private Date fechaAsignacion;
	private String activo;
	private Set<PagoComisiones> pagoComisioneses = new HashSet<PagoComisiones>(0);

	// Constructors

	/** default constructor */
	public RelComisionistaOperaciones() {
	}

	/** minimal constructor */
	public RelComisionistaOperaciones(RelComisionistaOperacionesId id) {
		this.id = id;
	}
	
	public RelComisionistaOperaciones(Double importeAsignado) {
		this.importeAsignado = importeAsignado;
	}

	/** full constructor */
	public RelComisionistaOperaciones(RelComisionistaOperacionesId id,
			Double importeAsignado, Date fechaAsignacion, String activo,
			Set<PagoComisiones> pagoComisioneses) {
		this.id = id;
		this.importeAsignado = importeAsignado;
		this.fechaAsignacion = fechaAsignacion;
		this.activo = activo;
		this.pagoComisioneses = pagoComisioneses;
	}

	// Property accessors

	public RelComisionistaOperacionesId getId() {
		return this.id;
	}

	public void setId(RelComisionistaOperacionesId id) {
		this.id = id;
	}

	public Double getImporteAsignado() {
		if (importeAsignado == null){
			importeAsignado = 0.0;
		}
		return this.importeAsignado;
	}

	public void setImporteAsignado(Double importeAsignado) {
		this.importeAsignado = importeAsignado;
	}

	public Date getFechaAsignacion() {
		return this.fechaAsignacion;
	}

	public void setFechaAsignacion(Date fechaAsignacion) {
		this.fechaAsignacion = fechaAsignacion;
	}

	public String getActivo() {
		return this.activo;
	}

	public void setActivo(String activo) {
		this.activo = activo;
	}

	public Set<PagoComisiones> getPagoComisioneses() {
		return this.pagoComisioneses;
	}

	public void setPagoComisioneses(Set<PagoComisiones> pagoComisioneses) {
		this.pagoComisioneses = pagoComisioneses;
	}

}