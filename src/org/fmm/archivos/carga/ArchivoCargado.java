package org.fmm.archivos.carga;

import java.util.Date;

import org.fmm.archivos.Archivo;

import finanmadrid.persistencia.pojo.CatUsuarios;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class ArchivoCargado implements java.io.Serializable {

	private static final long serialVersionUID = -2551041182250532276L;
	
	private Long idCargaArchivo;
	private EstatusArchivoCargado estatusArchivoCargado;
	private Archivo Archivo;
	private CatUsuarios catUsuarios;
	private TipoCarga tipoCarga;
	private String nombreArchivo;
	private Long registrosCorrectos;
	private Long registrosIncorrectos;
	private Date fechaCreacion;


	public ArchivoCargado() {
	}

	public ArchivoCargado(Long idCargaArchivo) {
		this.idCargaArchivo = idCargaArchivo;
	}

	public ArchivoCargado(Long idCargaArchivo, EstatusArchivoCargado estatusArchivoCargado, Archivo Archivo, CatUsuarios catUsuarios, TipoCarga tipoCarga, String nombreArchivo,
			Long registrosCorrectos, Long registrosIncorrectos, Date fechaCreacion) {
		this.idCargaArchivo = idCargaArchivo;
		this.estatusArchivoCargado = estatusArchivoCargado;
		this.Archivo = Archivo;
		this.catUsuarios = catUsuarios;
		this.tipoCarga = tipoCarga;
		this.nombreArchivo = nombreArchivo;
		this.registrosCorrectos = registrosCorrectos;
		this.registrosIncorrectos = registrosIncorrectos;
		this.fechaCreacion = fechaCreacion;
	}


	public Long getIdCargaArchivo() {
		return this.idCargaArchivo;
	}

	public void setIdCargaArchivo(Long idCargaArchivo) {
		this.idCargaArchivo = idCargaArchivo;
	}

	public EstatusArchivoCargado getEstatusArchivoCargado() {
		return estatusArchivoCargado;
	}

	public void setEstatusArchivoCargado(EstatusArchivoCargado estatusArchivoCargado) {
		this.estatusArchivoCargado = estatusArchivoCargado;
	}

	public TipoCarga getTipoCarga() {
		return tipoCarga;
	}

	public void setTipoCarga(TipoCarga tipoCarga) {
		this.tipoCarga = tipoCarga;
	}

	public Archivo getArchivo() {
		return this.Archivo;
	}

	public void setArchivo(Archivo Archivo) {
		this.Archivo = Archivo;
	}

	public CatUsuarios getCatUsuarios() {
		return this.catUsuarios;
	}

	public void setCatUsuarios(CatUsuarios catUsuarios) {
		this.catUsuarios = catUsuarios;
	}

	public String getNombreArchivo() {
		return this.nombreArchivo;
	}

	public void setNombreArchivo(String nombreArchivo) {
		this.nombreArchivo = nombreArchivo;
	}

	public Long getRegistrosCorrectos() {
		return this.registrosCorrectos;
	}

	public void setRegistrosCorrectos(Long registrosCorrectos) {
		this.registrosCorrectos = registrosCorrectos;
	}

	public Long getRegistrosIncorrectos() {
		return this.registrosIncorrectos;
	}

	public void setRegistrosIncorrectos(Long registrosIncorrectos) {
		this.registrosIncorrectos = registrosIncorrectos;
	}

	public Date getFechaCreacion() {
		return this.fechaCreacion;
	}

	public void setFechaCreacion(Date fechaCreacion) {
		this.fechaCreacion = fechaCreacion;
	}


}