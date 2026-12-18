package finanmadrid.persistencia.pojo.reportes.cobros.panel;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;

import org.hibernate.annotations.Immutable;


@SuppressWarnings("serial")
@Entity
@Immutable
public class RptContratoReferenciaPanel implements Serializable{

	private String propietario;
	private String contrato;
	private String fechaActivacion;
	private String tipoCartera;
	private String titular;
	private String ctaClabeStp;
	private String contratoPanel;
	private String idProsOper;
	private String producto;
	
//	@Column(name="id_tipo_cartera")
	
	
	public RptContratoReferenciaPanel() {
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

	@Column(name="CLABE")
	public String getCtaClabeStp() {
		return ctaClabeStp;
	}

	public void setCtaClabeStp(String ctaClabeStp) {
		this.ctaClabeStp = ctaClabeStp;
	}
	
	@Column(name="contrato_panel")
	public String getContratoPanel() {
		return contratoPanel;
	}

	public void setContratoPanel(String contratoPanel) {
		this.contratoPanel = contratoPanel;
	}
	@Column(name="id_pros_oper")
	public String getIdProsOper() {
		return idProsOper;
	}
	
	public void setIdProsOper(String idProsOper) {
		this.idProsOper = idProsOper;
	}
	@Column(name="producto")
	public String getProducto() {
		return producto;
	}

	public void setProducto(String producto) {
		this.producto = producto;
	}

	@Override
	public String toString() {
		String lproducto ="";
		if("3".equals(producto)){
			lproducto="Cred Personal";
		}else if("2".equals(producto)){
			lproducto="Cred auto";
		}else {
			lproducto="Panel";
		}
//		this.producto= lproducto;
		return  propietario +
				
				"," + lproducto+
				"," + idProsOper+ 
				"," + contrato+ 
				"," + (fechaActivacion==null?"":fechaActivacion) + 
				"," + tipoCartera + 
				"," + titular.replace(",","") + 
				",'"	+ ctaClabeStp +
				",'"	+  (contratoPanel==null?"":contratoPanel)   ;
	}

}
