package finanmadrid.persistencia.pojo.reportes.cobros.referenciaStp;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;

import org.hibernate.annotations.Immutable;


@SuppressWarnings("serial")
@Entity
@Immutable
public class RptContratoReferenciaStp implements Serializable{

	private String propietario;
	private String contrato;
	private String contratoPanel;
	private String fechaActivacion;
	private String tipoCartera;
	private String titular;
	private String ctaClabeStp;
	private String ctaClabeStpBncpl;
	private String idProsOper;
	
	public RptContratoReferenciaStp() {
		super();
	}

	@Column(name="propietario")
	public String getPropietario() {
		return propietario;
	}

	public void setPropietario(String propietario) {
		this.propietario = propietario;
	}
	
	@Id
	@Column(name="numero_contrato")
	public String getContrato() {
		return contrato;
	}

	public void setContrato(String contrato) {
		this.contrato = contrato;
	}
	
	@Column(name="fecha_activacion")
	public String getFechaActivacion() {
		return fechaActivacion;
	}

	public void setFechaActivacion(String fechaActivacion) {
		this.fechaActivacion = fechaActivacion;
	}

	@Column(name="tipo_cartera")
	public String getTipoCartera() {
		return tipoCartera;
	}

	public void setTipoCartera(String tipoCartera) {
		this.tipoCartera = tipoCartera;
	}

	@Column(name="titular")
	public String getTitular() {
		return titular;
	}

	public void setTitular(String titular) {
		this.titular = titular;
	}

	@Column(name="referencia_stp")
	public String getCtaClabeStp() {
		return ctaClabeStp;
	}

	public void setCtaClabeStp(String ctaClabeStp) {
		this.ctaClabeStp = ctaClabeStp;
	}

	@Column(name="referencia_bcpl")
	public String getCtaClabeStpBncpl() {
		return ctaClabeStpBncpl;
	}

	public void setCtaClabeStpBncpl(String ctaClabeStpBncpl) {
		this.ctaClabeStpBncpl = ctaClabeStpBncpl;
	}

	@Column(name="id_pros_oper")
	public String getIdProsOper() {
		return idProsOper;
	}

	public void setIdProsOper(String idProsOper) {
		this.idProsOper = idProsOper;
	}

	@Override
	public String toString() {
		return  propietario +
				",AUTO" +  
				"," + idProsOper+  
				"," + contrato+ 
				"," + (fechaActivacion==null?"":fechaActivacion) + 
				"," + tipoCartera + 
				"," + titular + 
				",'"	+ ctaClabeStp +
				",'"	+ (ctaClabeStpBncpl!=null?ctaClabeStpBncpl:"") ;
	}

}
