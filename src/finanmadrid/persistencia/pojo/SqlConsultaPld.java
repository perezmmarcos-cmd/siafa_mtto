package finanmadrid.persistencia.pojo;

import java.io.Serializable;
import java.util.Date;

import finanmadrid.comun.dominio.Str;
import finanmadrid.comun.dominio.parser.Parser;

public class SqlConsultaPld implements Serializable {

	private static final long serialVersionUID = 1L;

	private Long   idPersona;
	private Date   fechaEntrada;
	private Double monto;
	private String tipoPersona;
	private String nombreCompleto;
	private String beneficiario;
	private String rfc;
	private String estatus;
	private Long   idClasificacion;
	private Long   cveStatus;
	
	private SqlConsultaPldId id;
	
	public SqlConsultaPld() {
		super();
	}
	
	public String getFechaFormateada() {
		if(fechaEntrada==null){
			return "";
		}
		return Parser.shDate(fechaEntrada);
	}
	
	public String getMontoFormateada() {
		if(monto==null){
			return "";
		}
		return  Str.toMoneda(monto);
	}
	
	public Date getFechaEntrada() {
		return fechaEntrada;
	}
	public void setFechaEntrada(Date fechaEntrada) {
		this.fechaEntrada = fechaEntrada;
	}

	public Double getMonto() {
		return monto;
	}

	public void setMonto(Double monto) {
		this.monto = monto;
	}

	public String getTipoPersona() {
		return tipoPersona;
	}

	public void setTipoPersona(String tipoPersona) {
		this.tipoPersona = tipoPersona;
	}

	public String getNombreCompleto() {
		return nombreCompleto;
	}
	public void setNombreCompleto(String nombreCompleto) {
		this.nombreCompleto = nombreCompleto;
	}
	public String getRfc() {
		return rfc;
	}
	public void setRfc(String rfc) {
		this.rfc = rfc;
	}
	public String getEstatus() {
		return estatus;
	}
	public void setEstatus(String estatus) {
		this.estatus = estatus;
	}

	public SqlConsultaPldId getId() {
		return id;
	}

	public void setId(SqlConsultaPldId id) {
		this.id = id;
	}

	public Long getIdPersona() {
		return idPersona;
	}

	public void setIdPersona(Long idPersona) {
		this.idPersona = idPersona;
	}

	public String getBeneficiario() {
		return beneficiario;
	}

	public void setBeneficiario(String beneficiario) {
		this.beneficiario = beneficiario;
	}

	public Long getIdClasificacion() {
		return idClasificacion;
	}

	public void setIdClasificacion(Long idClasificacion) {
		this.idClasificacion = idClasificacion;
	}

	public Long getCveStatus() {
		return cveStatus;
	}

	public void setCveStatus(Long cveStatus) {
		this.cveStatus = cveStatus;
	}
	
	
}
