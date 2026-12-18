package finanmadrid.dominio.cobros;

import finanmadrid.comun.dominio.ICatalogaError;
import finanmadrid.persistencia.pojo.DetCobros;

public interface CargaCobrosService {

	public abstract void cargar(Object obj);
	public abstract void validaGuarda(Object obj);
	public abstract void limpiar(Object obj);
	public abstract void verificaBancoTipoArchivo(Object obj);
	
	public ICatalogaError getCatalogaError();
	
	public DetCobros verificaTipoAplicacion(String referencia, Double impPago);
}
