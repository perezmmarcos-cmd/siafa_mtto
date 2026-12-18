package finanmadrid.beans.procesos;

import java.io.Serializable;

import finanmadrid.persistencia.pojo.Amortizaciones;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.Contabilidad;
import finanmadrid.persistencia.pojo.SqlProvisionIntereses;

public class ProveeInteresBean implements Serializable 
{
	private static final long serialVersionUID = 1L;
	private Contabilidad conta;
	private CatUsuarios user;
	private SqlProvisionIntereses provision;
	private Amortizaciones amortizaciones;
	/*
	public PagoContableBean getConta() {
		return conta;
	}
	public void setConta(PagoContableBean conta) {
		this.conta = conta;
	}*/
	public Amortizaciones getAmortizaciones() {
		return amortizaciones;
	}
	public void setAmortizaciones(Amortizaciones amortizaciones) {
		this.amortizaciones = amortizaciones;
	}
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
	public SqlProvisionIntereses getProvision() {
		return provision;
	}
	public void setProvision(SqlProvisionIntereses provision) {
		this.provision = provision;
	}
}
