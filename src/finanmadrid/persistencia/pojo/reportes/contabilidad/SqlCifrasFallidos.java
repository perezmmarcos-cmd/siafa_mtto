package finanmadrid.persistencia.pojo.reportes.contabilidad;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;

import org.hibernate.annotations.Immutable;


@SuppressWarnings("serial")
@Entity
@Immutable
public class SqlCifrasFallidos implements Serializable{

	private Long idTipoCartera;
	private Long idPropietario;
	private Long contrato;
	private Long cveStatus;
//	private Long idContabilidad;
	private Double c14010309;
	private Double c51030001;
	private Double c51400000;
	private Double c24030806;
	
	public SqlCifrasFallidos() {
		super();
	}

	
	@Column(name="id_tipo_cartera")
	public Long getIdTipoCartera() {
		return idTipoCartera;
	}

	public void setIdTipoCartera(Long idTipoCartera) {
		this.idTipoCartera = idTipoCartera;
	}

	@Column(name="id_propietario")
	public Long getIdPropietario() {
		return idPropietario;
	}

	public void setIdPropietario(Long idPropietario) {
		this.idPropietario = idPropietario;
	}

	@Id
	@Column(name="contrato")
	public Long getContrato() {
		return contrato;
	}

	public void setContrato(Long contrato) {
		this.contrato = contrato;
	}

	@Column(name="cve_status")
	public Long getCveStatus() {
		return cveStatus;
	}

	public void setCveStatus(Long cveStatus) {
		this.cveStatus = cveStatus;
	}

//	
//	@Column(name="id_contabilidad")
//	public Long getIdContabilidad() {
//		return idContabilidad;
//	}
//
//	public void setIdContabilidad(Long idContabilidad) {
//		this.idContabilidad = idContabilidad;
//	}
	
	@Column(name="c_14010309")
	public Double getC14010309() {
		return c14010309;
	}

	public void setC14010309(Double c14010309) {
		this.c14010309 = c14010309;
	}

	@Column(name="c_51030001")
	public Double getC51030001() {
		return c51030001;
	}

	public void setC51030001(Double c51030001) {
		this.c51030001 = c51030001;
	}

	@Column(name="c_51400000")
	public Double getC51400000() {
		return c51400000;
	}

	public void setC51400000(Double c51400000) {
		this.c51400000 = c51400000;
	}

	@Column(name="c_24030806")
	public Double getC24030806() {
		return c24030806;
	}

	public void setC24030806(Double c24030806) {
		this.c24030806 = c24030806;
	}
	
}
