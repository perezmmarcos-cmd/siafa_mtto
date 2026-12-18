package finanmadrid.dominio.procesos.cobros;

import finanmadrid.comun.dominio.ICatalogaError;
import finanmadrid.persistencia.pojo.DetCobros;

public interface CobrosService 
{
	public abstract void cargar(Object obj);
	public abstract void validaGuarda(Object obj);
	public abstract void limpiar(Object obj);
	public abstract void verificaBancoTipoArchivo(Object obj);
	public abstract DetCobros verificaTipoAplicacion(String referencia, Double impPago);
	
	public ICatalogaError getCatalogaError();
}