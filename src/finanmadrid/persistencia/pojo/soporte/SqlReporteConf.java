package finanmadrid.persistencia.pojo.soporte;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;

import org.hibernate.annotations.Immutable;

@SuppressWarnings("serial")
@Entity
@Immutable
public class SqlReporteConf implements Serializable {

	private Long idReporte;
	private Long idArchivo;
		
	private Long id;
	private String nombre;
	private String extension;
	private String nombreArchivo;
	private String descripcion;
	private String titulo;
	private Short columnas;
	private Short numFilasEncabezado;
	private String encabezado;
	private String contenido;
	private String clase;
	
	private String asentamiento;
	private String tipoAsentamiento;
	private String municipio;
	private String ciudad;
	private String estado;
	private Long conteo;
	
	
	@Id
	@Column(name="id_reporte")
	public Long getIdReporte() {
		return idReporte;
	}
	public void setIdReporte(Long idReporte) {
		this.idReporte = idReporte;
	}
	public Long getIdArchivo() {
		return idArchivo;
	}
	public void setIdArchivo(Long idArchivo) {
		this.idArchivo = idArchivo;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getExtension() {
		return extension;
	}
	public void setExtension(String extension) {
		this.extension = extension;
	}
	public String getNombreArchivo() {
		return nombreArchivo;
	}
	public void setNombreArchivo(String nombreArchivo) {
		this.nombreArchivo = nombreArchivo;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	public String getTitulo() {
		return titulo;
	}
	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}
	public Short getColumnas() {
		return columnas;
	}
	public void setColumnas(Short columnas) {
		this.columnas = columnas;
	}
	public Short getNumFilasEncabezado() {
		return numFilasEncabezado;
	}
	public void setNumFilasEncabezado(Short numFilasEncabezado) {
		this.numFilasEncabezado = numFilasEncabezado;
	}
	public String getEncabezado() {
		return encabezado;
	}
	public void setEncabezado(String encabezado) {
		this.encabezado = encabezado;
	}
	public String getContenido() {
		return contenido;
	}
	public void setContenido(String contenido) {
		this.contenido = contenido;
	}
	public String getClase() {
		return clase;
	}
	public void setClase(String clase) {
		this.clase = clase;
	}
	public String getAsentamiento() {
		return asentamiento;
	}
	public void setAsentamiento(String asentamiento) {
		this.asentamiento = asentamiento;
	}
	public String getTipoAsentamiento() {
		return tipoAsentamiento;
	}
	public void setTipoAsentamiento(String tipoAsentamiento) {
		this.tipoAsentamiento = tipoAsentamiento;
	}
	public String getMunicipio() {
		return municipio;
	}
	public void setMunicipio(String municipio) {
		this.municipio = municipio;
	}
	public String getCiudad() {
		return ciudad;
	}
	public void setCiudad(String ciudad) {
		this.ciudad = ciudad;
	}
	public String getEstado() {
		return estado;
	}
	public void setEstado(String estado) {
		this.estado = estado;
	}
	public Long getConteo() {
		return conteo;
	}
	public void setConteo(Long conteo) {
		this.conteo = conteo;
	}

	
	
	
}


