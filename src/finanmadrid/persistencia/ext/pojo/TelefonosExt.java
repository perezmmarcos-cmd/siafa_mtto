package finanmadrid.persistencia.ext.pojo;

import finanmadrid.comun.dominio.decora.TelDeco;
import finanmadrid.persistencia.pojo.Telefonos;

public class TelefonosExt 
{
	Telefonos tel = null;
	boolean printed = false;
	public TelefonosExt()
	{
	}
	public TelefonosExt( Telefonos tel)
	{
		this.tel = tel;
	}
	public Telefonos getTel() {
		return tel;
	}
	public void setTel(Telefonos tel) {
		this.tel = tel;
	}
	public String getNETele()
	{
		return TelDeco.getNETele(tel);
	}

	public String getTele()
	{
		return TelDeco.getTele(tel);
	}
	public boolean isPrinted() {
		return printed;
	}
	public void setPrinted(boolean printed) {
		this.printed = printed;
	}
}
