//
package finanmadrid.persistencia.pojo;

import java.io.Serializable;
import java.util.Date;

/**
 * 
 * @author mpm
 */
public class SqlSolicitudACancelar implements Serializable{
	private static final long serialVersionUID = 1L;
	
	private Long idProsOper;
	private Date fechaEntrada;
	private Double monto;;
	private String nombre;
	private String paterno;
	private String 	materno;
	private String nombreOficina;
	private String descripcion;
	private Long cveStatus;
	
	
	public SqlSolicitudACancelar() {
		super();
	}

		public Long getCveStatus() {
		return cveStatus;
	}


	public void setCveStatus(Long cveStatus) {
		this.cveStatus = cveStatus;
	}

		public Double getMonto() {
		return monto;
	}

	public void setMonto(Double monto) {
		this.monto = monto;
	}

	public Long getIdProsOper() {
		return idProsOper;
	}

	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}

	public Date getFechaEntrada() {
		return fechaEntrada;
	}

	public void setFechaEntrada(Date fechaEntrada) {
		this.fechaEntrada = fechaEntrada;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getPaterno() {
		return paterno;
	}

	public void setPaterno(String paterno) {
		this.paterno = paterno;
	}

	public String getMaterno() {
		return materno;
	}

	public void setMaterno(String materno) {
		this.materno = materno;
	}

	public String getNombreOficina() {
		return nombreOficina;
	}

	public void setNombreOficina(String nombreOficina) {
		this.nombreOficina = nombreOficina;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	
}