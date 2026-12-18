package finanmadrid.beans.procesos.conta;

import finanmadrid.persistencia.pojo.CatTiposReferencia;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.Contabilidad;
import finanmadrid.persistencia.pojo.Operaciones;

public class ActivaContaBean implements Contable
{
	private Long idProceso;
	private String tipoMovimiento;
	private Long referencia;
	//private Long idOper;
	//private Long idUser;
	private CatTiposReferencia ref;
	private Contabilidad conta;
//	private List<AsientosContables> asientos;
	private Operaciones opera;
	private CatUsuarios usr;
	
//	public List<AsientosContables> getAsientos() {
//		return asientos;
//	}
//	public void setAsientos(List<AsientosContables> asientos) {
//		this.asientos = asientos;
//	}
	public Long getIdProceso() {
		return idProceso;
	}
	public void setIdProceso(Long idProceso) {
		this.idProceso = idProceso;
	}
	public String getTipoMovimiento() {
		return tipoMovimiento;
	}
	public void setTipoMovimiento(String tipoMovimiento) {
		this.tipoMovimiento = tipoMovimiento;
	}
	public Long getReferencia() {
		return referencia;
	}
	public void setReferencia(Long referencia) {
		this.referencia = referencia;
	}
	public CatTiposReferencia getRef() {
		return ref;
	}
	public void setRef(CatTiposReferencia ref) {
		this.ref = ref;
	}
	public Contabilidad getConta() {
		return conta;
	}
	public void setConta(Contabilidad conta) {
		this.conta = conta;
	}
	public Operaciones getOpera() {
		return opera;
	}
	public void setOpera(Operaciones opera) {
		this.opera = opera;
	}
	public CatUsuarios getUsr() {
		return usr;
	}
	public void setUsr(CatUsuarios usr) {
		this.usr = usr;
	}
}
