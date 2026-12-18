package finanmadrid.persistencia.pojo;

import java.io.Serializable;

public class SqlTraspasoACarteraVigente implements Serializable {
	private static final long serialVersionUID = 1L;

	private Long idOper;
	private CatTiposReneg catTiposReneg;
	private Double t0VolPago;
	private Double t1VolPago;
	private Double t2VolPago;
	
	public Long getIdOper() {
		return idOper;
	}
	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}
	public CatTiposReneg getCatTiposReneg() {
		return catTiposReneg;
	}
	public void setCatTiposReneg(CatTiposReneg catTiposReneg) {
		this.catTiposReneg = catTiposReneg;
	}
	public Double getT0VolPago() {
		return t0VolPago;
	}
	public void setT0VolPago(Double t0VolPago) {
		this.t0VolPago = t0VolPago;
	}
	public Double getT1VolPago() {
		return t1VolPago;
	}
	public void setT1VolPago(Double t1VolPago) {
		this.t1VolPago = t1VolPago;
	}
	public Double getT2VolPago() {
		return t2VolPago;
	}
	public void setT2VolPago(Double t2VolPago) {
		this.t2VolPago = t2VolPago;
	}
	
}
