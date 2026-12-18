package finanmadrid.beans.procesos.conta;

import java.util.List;

import finanmadrid.persistencia.pojo.AsientosContables;

@Deprecated
public interface Reversable 
{
	public List<AsientosContables> getAsiensSrc();
	public void setAsiensSrc(List<AsientosContables> asiensSrc);
	public List<AsientosContables> getAsiensTar();
	public void setAsiensTar(List<AsientosContables> asiensTar);
}
