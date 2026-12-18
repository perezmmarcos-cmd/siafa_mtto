package finanmadrid.beans.apertura;

import java.util.List;

import finanmadrid.comun.dominio.NombreValor;

//@SuppressWarnings("unchecked")
public interface Nivelable 
{
	public String getCboNivel1();
	public String getCboNivel2();
	public String getCboNivel3();
	public String getCboNivel4();
	public String getCboNivel5();

	public void setCboNivel1(String nv1);
	public void setCboNivel2(String nv2);
	public void setCboNivel3(String nv3);
	public void setCboNivel4(String nv4);
	public void setCboNivel5(String nv5);

	public List<NombreValor> getLstNivel1();
	public List<NombreValor> getLstNivel2();
	public List<NombreValor> getLstNivel3();
	public List<NombreValor> getLstNivel4();
	public List<NombreValor> getLstNivel5();

	public void setLstNivel1(List<NombreValor> lstNivel1);
	public void setLstNivel2(List<NombreValor> lstNivel2);
	public void setLstNivel3(List<NombreValor> lstNivel3);
	public void setLstNivel4(List<NombreValor> lstNivel4);
	public void setLstNivel5(List<NombreValor> lstNivel5);

	public void setTxtDatos(String txtDatos);
	public void setHdDatosNvl(String hdDatosNvl);	
}
