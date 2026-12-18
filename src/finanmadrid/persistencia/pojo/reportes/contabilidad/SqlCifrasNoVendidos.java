package finanmadrid.persistencia.pojo.reportes.contabilidad;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;

import org.hibernate.annotations.Immutable;


@SuppressWarnings("serial")
@Entity
@Immutable
public class SqlCifrasNoVendidos implements Serializable{

	private Long contrato;
	private Double provinteres1506;
	private Double interes1506;
	private Double provinteres1511;
	private Double interes1511;
	private Double provinteres1512;
	private Double interes1512;
	private Double provinteres1607;
	private Double interes1607;
	private Double provinteres1612;
	private Double interes1612;
	
	public SqlCifrasNoVendidos() {
		super();
	}

	@Id
	@Column(name="contrato")
	public Long getContrato() {
		return contrato;
	}

	public void setContrato(Long contrato) {
		this.contrato = contrato;
	}

	@Column(name="PROV_INTERES_1506")
	public Double getProvinteres1506() {
		return provinteres1506;
	}

	public void setProvinteres1506(Double provinteres1506) {
		this.provinteres1506 = provinteres1506;
	}

	@Column(name="INTERES_1506")
	public Double getInteres1506() {
		return interes1506;
	}

	public void setInteres1506(Double interes1506) {
		this.interes1506 = interes1506;
	}

	@Column(name="PROV_INTERES_1511")
	public Double getProvinteres1511() {
		return provinteres1511;
	}

	public void setProvinteres1511(Double provinteres1511) {
		this.provinteres1511 = provinteres1511;
	}

	@Column(name="INTERES_1511")
	public Double getInteres1511() {
		return interes1511;
	}

	public void setInteres1511(Double interes1511) {
		this.interes1511 = interes1511;
	}

	@Column(name="PROV_INTERES_1512")
	public Double getProvinteres1512() {
		return provinteres1512;
	}

	public void setProvinteres1512(Double provinteres1512) {
		this.provinteres1512 = provinteres1512;
	}

	@Column(name="INTERES_1512")
	public Double getInteres1512() {
		return interes1512;
	}

	public void setInteres1512(Double interes1512) {
		this.interes1512 = interes1512;
	}

	@Column(name="PROV_INTERES_1607")
	public Double getProvinteres1607() {
		return provinteres1607;
	}

	public void setProvinteres1607(Double provinteres1607) {
		this.provinteres1607 = provinteres1607;
	}

	@Column(name="INTERES_1607")
	public Double getInteres1607() {
		return interes1607;
	}

	public void setInteres1607(Double interes1607) {
		this.interes1607 = interes1607;
	}

	@Column(name="PROV_INTERES_1612")
	public Double getProvinteres1612() {
		return provinteres1612;
	}

	public void setProvinteres1612(Double provinteres1612) {
		this.provinteres1612 = provinteres1612;
	}

	@Column(name="INTERES_1612")
	public Double getInteres1612() {
		return interes1612;
	}

	public void setInteres1612(Double interes1612) {
		this.interes1612 = interes1612;
	}

}
