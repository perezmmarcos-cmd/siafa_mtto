package finanmadrid.persistencia.pojo;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;

import org.hibernate.annotations.Immutable;

/**
 * @author DHERNANDEZ
 * @author AMARROQUIN
 *
 */
@Entity
@Immutable
public class SqlCargaArchivos implements Serializable {

	private static final long serialVersionUID = -9019893969677105650L;
	
	private Long   idCargaArchivo;
	private String nombreArchivo;
	private Long   registrosCorrectos;
	private Long   registrosIncorrectos;
	private Date   fechaCreacion;
	private String archivoEstatus;
	private String tipoCarga;  
	
	public SqlCargaArchivos() {
	}

	public SqlCargaArchivos(Long idCargaArchivo, String nombreArchivo, Long registrosCorrectos, Long registrosIncorrectos, Date fechaCreacion, String archivoEstatus, String tipoCarga) {
		super();
		this.idCargaArchivo = idCargaArchivo;
		this.nombreArchivo = nombreArchivo;
		this.registrosCorrectos = registrosCorrectos;
		this.registrosIncorrectos = registrosIncorrectos;
		this.fechaCreacion = fechaCreacion;
		this.archivoEstatus = archivoEstatus;
		this.tipoCarga = tipoCarga;
	}

	@Id
	@Column(name="id_carga_archivo")
	public Long getIdCargaArchivo() {
		return idCargaArchivo;
	}

	public void setIdCargaArchivo(Long idCargaArchivo) {
		this.idCargaArchivo = idCargaArchivo;
	}

	@Column(name="nombre_archivo")
	public String getNombreArchivo() {
		return nombreArchivo;
	}

	public void setNombreArchivo(String nombreArchivo) {
		this.nombreArchivo = nombreArchivo;
	}

	@Column(name="registros_correctos")
	public Long getRegistrosCorrectos() {
		return registrosCorrectos;
	}

	public void setRegistrosCorrectos(Long registrosCorrectos) {
		this.registrosCorrectos = registrosCorrectos;
	}

	@Column(name="registros_incorrectos")
	public Long getRegistrosIncorrectos() {
		return registrosIncorrectos;
	}

	public void setRegistrosIncorrectos(Long registrosIncorrectos) {
		this.registrosIncorrectos = registrosIncorrectos;
	}

	@Column(name="fecha_creacion")
	public Date getFechaCreacion() {
		return fechaCreacion;
	}

	public void setFechaCreacion(Date fechaCreacion) {
		this.fechaCreacion = fechaCreacion;
	}

	@Column(name="archivo_estatus")
	public String getArchivoEstatus() {
		return archivoEstatus;
	}

	public void setArchivoEstatus(String archivoEstatus) {
		this.archivoEstatus = archivoEstatus;
	}

	@Column(name="tipo_carga")
	public String getTipoCarga() {
		return tipoCarga;
	}

	public void setTipoCarga(String tipoCarga) {
		this.tipoCarga = tipoCarga;
	}
	
}

