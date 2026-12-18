package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;
import java.util.Date;

@SuppressWarnings("serial")
public class SqlRptCatFinanciero implements Serializable {

	private Long idOper;
	private String contrato;
	private String tipoCartera;
	private String propietario;
	private String titular;
	private String estatusContrato;
	private Date fechaActivacion;
	private Double cat;
	
	public SqlRptCatFinanciero() {
		super();
	}

	public SqlRptCatFinanciero(Long idOper, String contrato,
			String tipoCartera, String propietario, String titular,
			String estatusContrato, Date fechaActivacion, Double cat) {
		super();
		this.idOper = idOper;
		this.contrato = contrato;
		this.tipoCartera = tipoCartera;
		this.propietario = propietario;
		this.titular = titular;
		this.estatusContrato = estatusContrato;
		this.fechaActivacion = fechaActivacion;
		this.cat = cat;
	}

	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	public String getContrato() {
		return contrato;
	}

	public void setContrato(String contrato) {
		this.contrato = contrato;
	}

	public String getTipoCartera() {
		return tipoCartera;
	}

	public void setTipoCartera(String tipoCartera) {
		this.tipoCartera = tipoCartera;
	}

	public String getPropietario() {
		return propietario;
	}

	public void setPropietario(String propietario) {
		this.propietario = propietario;
	}

	public String getTitular() {
		return titular;
	}

	public void setTitular(String titular) {
		this.titular = titular;
	}

	public String getEstatusContrato() {
		return estatusContrato;
	}

	public void setEstatusContrato(String estatusContrato) {
		this.estatusContrato = estatusContrato;
	}

	public Date getFechaActivacion() {
		return fechaActivacion;
	}

	public void setFechaActivacion(Date fechaActivacion) {
		this.fechaActivacion = fechaActivacion;
	}

	public Double getCat() {
		return cat;
	}

	public void setCat(Double cat) {
		this.cat = cat;
	}
	
}
