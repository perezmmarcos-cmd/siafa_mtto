package finanmadrid.dominio.cobros;

import finanmadrid.comun.dominio.ICatalogaError;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.forms.procesos.cobros.GeneraDomiciliadoForm;
import finanmadrid.persistencia.pojo.CatUsuarios;

public interface GeneraDomisService {

	public void cargar(Object obj) throws FinanMadridException;
	public void limpiar(Object obj) throws FinanMadridException;
	public void consultar(GeneraDomiciliadoForm forma) throws FinanMadridException;
	public ICatalogaError getCatalogaError();
	public void generaArchivo(GeneraDomiciliadoForm bean) throws FinanMadridException;
	public void generaArchivo2(GeneraDomiciliadoForm bean) throws FinanMadridException;
	public void generaArchivoCECOBAN(GeneraDomiciliadoForm bean) throws FinanMadridException;
	public String[] genRDom(String cades[][], String idBancoDom, CatUsuarios user) throws FinanMadridException;
	public void generaArchivoBanco(GeneraDomiciliadoForm bean) throws FinanMadridException;
}
