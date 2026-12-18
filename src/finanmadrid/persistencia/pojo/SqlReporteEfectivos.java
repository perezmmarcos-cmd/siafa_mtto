package finanmadrid.persistencia.pojo;

import java.io.Serializable;
import java.util.Date;

public class SqlReporteEfectivos implements Serializable {

	private static final long serialVersionUID = 1L;

	private Long   idDetCobro;
	private Long   idProsOper;
	private String nombre;
	private String paterno;
	private String materno;
	private String numeroContrato;
	private String referencia;
	private Double impCobro;
	private Date   fechaAplicacion;
	private Double impCobroEfectivo;
	
	private String   tipoPago;
	private String   tipoAplicacion;
	private String   banco;
	private Date     fechaCobro;
	private String   propietario;
	
	




	public SqlReporteEfectivos(Long idDetCobro, Long idProsOper, String nombre,
			String paterno, String materno, String numeroContrato,
			String referencia, Double impCobro, Date fechaAplicacion,
			Double impCobroEfectivo, String tipoPago, String tipoAplicacion,
			String banco, Date fechaCobro, String propietario) {
		super();
		this.idDetCobro = idDetCobro;
		this.idProsOper = idProsOper;
		this.nombre = nombre;
		this.paterno = paterno;
		this.materno = materno;
		this.numeroContrato = numeroContrato;
		this.referencia = referencia;
		this.impCobro = impCobro;
		this.fechaAplicacion = fechaAplicacion;
		this.impCobroEfectivo = impCobroEfectivo;
		this.tipoPago = tipoPago;
		this.tipoAplicacion = tipoAplicacion;
		this.banco = banco;
		this.fechaCobro = fechaCobro;
		this.propietario = propietario;
	}

	public SqlReporteEfectivos() {
		super();
	}

	public String getCliente() {
		return (nombre==null?"":nombre)+" "+(paterno==null?"":paterno)+" "+(materno==null?"":materno);
	}
	
	

	public String getPropietario() {
		return propietario;
	}



	public void setPropietario(String propietario) {
		this.propietario = propietario;
	}



	public Date getFechaCobro() {
		return fechaCobro;
	}



	public void setFechaCobro(Date fechaCobro) {
		this.fechaCobro = fechaCobro;
	}



	public Long getIdDetCobro() {
		return idDetCobro;
	}

	public void setIdDetCobro(Long idDetCobro) {
		this.idDetCobro = idDetCobro;
	}

	public Long getIdProsOper() {
		return idProsOper;
	}

	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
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

	public String getNumeroContrato() {
		return numeroContrato;
	}

	public void setNumeroContrato(String numeroContrato) {
		this.numeroContrato = numeroContrato;
	}

	public String getReferencia() {
		return referencia;
	}

	public void setReferencia(String referencia) {
		this.referencia = referencia;
	}

	public Double getImpCobro() {
		return impCobro;
	}

	public void setImpCobro(Double impCobro) {
		this.impCobro = impCobro;
	}

	public Date getFechaAplicacion() {
		return fechaAplicacion;
	}

	public void setFechaAplicacion(Date fechaAplicacion) {
		this.fechaAplicacion = fechaAplicacion;
	}

	public Double getImpCobroEfectivo() {
		return impCobroEfectivo;
	}

	public void setImpCobroEfectivo(Double impCobroEfectivo) {
		this.impCobroEfectivo = impCobroEfectivo;
	}

	public String getTipoPago() {
		return tipoPago;
	}

	public void setTipoPago(String tipoPago) {
		this.tipoPago = tipoPago;
	}

	public String getTipoAplicacion() {
		return tipoAplicacion;
	}

	public void setTipoAplicacion(String tipoAplicacion) {
		this.tipoAplicacion = tipoAplicacion;
	}

	public String getBanco() {
		return banco;
	}

	public void setBanco(String banco) {
		this.banco = banco;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	
	
	
	
	
	
}
