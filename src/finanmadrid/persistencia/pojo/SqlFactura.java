package finanmadrid.persistencia.pojo;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;

import org.hibernate.annotations.Immutable;

/**
 * @author MCHAVEZ
 * @since 15/08/2017
 */
@Entity
@Immutable
public class SqlFactura implements java.io.Serializable {

	private static final long serialVersionUID = 7504661382581790068L;

	private Long idFactura;
	private String xml;
	private Date fechaEmision;
	private Long idPropietario;
	private Long idPeriodo;
	private Double cat;
	private Long idOper;

	@Id
	@Column(name="id_factura")
	public Long getIdFactura() {
		return idFactura;
	}

	public void setIdFactura(Long idFactura) {
		this.idFactura = idFactura;
	}
	@Column(name="xml")
	public String getXml() {
		return xml;
	}

	public void setXml(String xml) {
		this.xml = xml;
	}

	@Column(name="fecha_emision")
	public Date getFechaEmision() {
		return fechaEmision;
	}

	public void setFechaEmision(Date fechaEmision) {
		this.fechaEmision = fechaEmision;
	}

	@Column(name="id_propietario")
	public Long getIdPropietario() {
		return idPropietario;
	}

	public void setIdPropietario(Long idPropietario) {
		this.idPropietario = idPropietario;
	}

	@Column(name="id_periodo")
	public Long getIdPeriodo() {
		return idPeriodo;
	}

	public void setIdPeriodo(Long idPeriodo) {
		this.idPeriodo = idPeriodo;
	}

	@Column(name="cat")
	public Double getCat() {
		return cat;
	}

	public void setCat(Double cat) {
		this.cat = cat;
	}

	@Column(name="id_oper")
	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}
}