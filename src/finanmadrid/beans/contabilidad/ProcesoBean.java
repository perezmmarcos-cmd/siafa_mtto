package finanmadrid.beans.contabilidad;

import java.util.List;

import finanmadrid.beans.procesos.conta.Contable;
import finanmadrid.persistencia.pojo.Contabilidad;

@Deprecated
public class ProcesoBean  implements Contable
{
	private Long audUser;
	private Contabilidad conta;
	private List<ContaBean> vosContable;
	public Contabilidad getConta() {
		return conta;
	}
	public void setConta(Contabilidad conta) {
		this.conta = conta;
	}
	public List<ContaBean> getVosContable() {
		return vosContable;
	}
	public void setVosContable(List<ContaBean> vosContable) {
		this.vosContable = vosContable;
	}
	public Long getAudUser() {
		return audUser;
	}
	public void setAudUser(Long audUser) {
		this.audUser = audUser;
	}
}
