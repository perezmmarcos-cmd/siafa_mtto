package finanmadrid.beans.procesos;

import java.util.List;

import finanmadrid.persistencia.pojo.CatGuias;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.Contabilidad;

public class ContaProcesoBean 
{
	private Contabilidad conta;
	private CatUsuarios user;
	private List<CatGuias> guia;
	public Contabilidad getConta() {
		return conta;
	}
	public void setConta(Contabilidad conta) {
		this.conta = conta;
	}
	public CatUsuarios getUser() {
		return user;
	}
	public void setUser(CatUsuarios user) {
		this.user = user;
	}
	public List<CatGuias> getGuia() {
		return guia;
	}
	public void setGuia(List<CatGuias> guia) {
		this.guia = guia;
	}

}
