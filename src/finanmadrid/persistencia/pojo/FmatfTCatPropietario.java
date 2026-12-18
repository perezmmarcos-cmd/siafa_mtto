package finanmadrid.persistencia.pojo;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

public class FmatfTCatPropietario implements java.io.Serializable {

	private static final long serialVersionUID = 4644786863417424951L;
	private Long idPropietario;
	private String descripcion;
	private String estatus;
	private Date fechaVenta;
	private Date fechaInicioCartera;
	private Set<Operaciones> operacioneses = new HashSet<Operaciones>(0);

	public FmatfTCatPropietario() {
		
	}

	public FmatfTCatPropietario(Long idPropietario) {
		this.idPropietario = idPropietario;
	}

	public FmatfTCatPropietario(Long idPropietario, String descripcion, Set<Operaciones> operacioneses) {
		this.idPropietario = idPropietario;
		this.descripcion = descripcion;
		this.operacioneses = operacioneses;
	}

	public String getDescripcion() {
		return this.descripcion;
	}

	public Long getIdPropietario() {
		return idPropietario;
	}

	public void setIdPropietario(Long idPropietario) {
		this.idPropietario = idPropietario;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public String getEstatus() {
		return estatus;
	}

	public void setEstatus(String estatus) {
		this.estatus = estatus;
	}

	public Set<Operaciones> getOperacioneses() {
		return this.operacioneses;
	}

	public void setOperacioneses(Set<Operaciones> operacioneses) {
		this.operacioneses = operacioneses;
	}

	public Date getFechaVenta() {
		return fechaVenta;
	}

	public void setFechaVenta(Date fechaVenta) {
		this.fechaVenta = fechaVenta;
	}

	public Date getFechaInicioCartera() {
		return fechaInicioCartera;
	}

	public void setFechaInicioCartera(Date fechaInicioCartera) {
		this.fechaInicioCartera = fechaInicioCartera;
	}
	
}