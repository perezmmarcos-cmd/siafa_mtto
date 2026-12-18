package finanmadrid.persistencia.pojo;

import java.util.Date;

/**
 * AsientosTxt entity. @author MyEclipse Persistence Tools
 */
@SuppressWarnings("serial")
public class AsientosTxt implements java.io.Serializable {
	
	
	private Long idCuenta;
	private Long periodo;
	private Date fecha;
	private Double importe;
	private String naturaleza;
	private Long referencia;
	private String descripcion;
	private Long contrato;
	private Long centroCostos;
	private String usuario;
	private String rfc;
	private String nombreArchivo;
	private Long idContable;
	private Long idTxt;
	
	
	public AsientosTxt() {
	}

	public AsientosTxt(Long periodo, String nombreArchivo) {
		this.periodo = periodo;
		this.nombreArchivo = nombreArchivo;
	}

	

	public Long getIdCuenta() {
		return idCuenta;
	}

	public void setIdCuenta(Long idCuenta) {
		this.idCuenta = idCuenta;
	}

	public Long getPeriodo() {
		return periodo;
	}

	public void setPeriodo(Long periodo) {
		this.periodo = periodo;
	}

	public Date getFecha() {
		return fecha;
	}

	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}

	public Double getImporte() {
		return importe;
	}

	public void setImporte(Double importe) {
		this.importe = importe;
	}

	public String getNaturaleza() {
		return naturaleza;
	}

	public void setNaturaleza(String naturaleza) {
		this.naturaleza = naturaleza;
	}

	public Long getReferencia() {
		return referencia;
	}

	public void setReferencia(Long referencia) {
		this.referencia = referencia;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public Long getContrato() {
		return contrato;
	}

	public void setContrato(Long contrato) {
		this.contrato = contrato;
	}

	public Long getCentroCostos() {
		return centroCostos;
	}

	public void setCentroCostos(Long centroCostos) {
		this.centroCostos = centroCostos;
	}

	public String getUsuario() {
		return usuario;
	}

	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}

	public String getRfc() {
		return rfc;
	}

	public void setRfc(String rfc) {
		this.rfc = rfc;
	}

	public String getNombreArchivo() {
		return nombreArchivo;
	}

	public void setNombreArchivo(String nombreArchivo) {
		this.nombreArchivo = nombreArchivo;
	}

	public Long getIdContable() {
		return idContable;
	}

	public void setIdContable(Long idContable) {
		this.idContable = idContable;
	}

	public Long getIdTxt() {
		return idTxt;
	}

	public void setIdTxt(Long idTxt) {
		this.idTxt = idTxt;
	}

}
