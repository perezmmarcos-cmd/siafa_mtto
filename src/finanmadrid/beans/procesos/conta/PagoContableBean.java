package finanmadrid.beans.procesos.conta;

import finanmadrid.bo.VO.ValueObject;
import finanmadrid.persistencia.pojo.CatTiposReferencia;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.Contabilidad;
import finanmadrid.persistencia.pojo.DetCobros;

public class PagoContableBean implements Contable, ValueObject
{
	private static final long serialVersionUID = 1L;
//	private PagosBean pago;
	private Long idOper;
	private Contabilidad conta;
	private DetCobros detCobros;
	private CatTiposReferencia catReferencia;
	private CatUsuarios usr;
//	private List<AsientosContables> asientos;
	
	
	public PagoContableBean() {
		super();
	}
	
	
	public PagoContableBean(Long idOper, Contabilidad conta, DetCobros detCobros, CatTiposReferencia catReferencia, CatUsuarios usr) {
		super();
		this.idOper = idOper;
		this.conta = conta;
		this.detCobros = detCobros;
		this.catReferencia = catReferencia;
		this.usr = usr;
	}


//	public PagoContableBean(PagosBean pago, Contabilidad conta, DetCobros detCobros, CatUsuarios usr,CatTiposReferencia tiposReferencia) {
//		super();
//		this.pago = pago;
//		this.conta = conta;
//		this.detCobros = detCobros;
//		this.usr = usr;
//		this.catReferencia = tiposReferencia;
//	}

//	public List<AsientosContables> getAsientos() {
//		return asientos;
//	}
//	public void setAsientos(List<AsientosContables> asientos) {
//		this.asientos = asientos;
//	}
	
//	public PagosBean getPago() {
//		return pago;
//	}
//	public void setPago(PagosBean pago) {
//		this.pago = pago;
//	}
	public DetCobros getDetCobros() {
		return detCobros;
	}
	public void setDetCobros(DetCobros detCobros) {
		this.detCobros = detCobros;
	}
	public Contabilidad getConta() {
		return conta;
	}
	public void setConta(Contabilidad conta) {
		this.conta = conta;
	}
	public CatTiposReferencia getCatReferencia() {
		return catReferencia;
	}
	public void setCatReferencia(CatTiposReferencia catReferencia) {
		this.catReferencia = catReferencia;
	}
	public Long getAudUser() {
		if(usr != null)
			return usr.getIdUsuario();
		return null;
	}
	public CatUsuarios getUsr() {
		return usr;
	}
	public void setUsr(CatUsuarios usr) {
		this.usr = usr;
	}
	public Long getIdOper() {
		return idOper;
	}
	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}
	
}
