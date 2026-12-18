package finanmadrid.persistencia.pojo;

import java.io.Serializable;

public class SqlCargaContableId implements Serializable
{
	private static final long serialVersionUID = 1L;
	private CatCuentasContables cuenta;
	private String archivo;
	private Double saldo;
	public CatCuentasContables getCuenta() {
		return cuenta;
	}
	public void setCuenta(CatCuentasContables cuenta) {
		this.cuenta = cuenta;
	}
	public String getArchivo() {
		return archivo;
	}
	public void setArchivo(String archivo) {
		this.archivo = archivo;
	}
	public Double getSaldo() {
		return saldo;
	}
	public void setSaldo(Double saldo) {
		this.saldo = saldo;
	}
}
