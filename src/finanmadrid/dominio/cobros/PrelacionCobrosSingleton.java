package finanmadrid.dominio.cobros;

import java.util.List;

import org.hibernate.criterion.Order;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.cobros.FmatfTPrelacionCobro;
import finanmadrid.persistencia.servicios.CatalogosService;

/**
 * 
 * @author AMARROQUIN
 *
 */
@SuppressWarnings("unchecked")
public class PrelacionCobrosSingleton implements PrelacionCobrosService {

	
	private CatalogosService catalogosService;
	
	private List<FmatfTPrelacionCobro> prelacionList;
	
	
	public void cargarSingleton() throws FinanMadridException {
		try {
			prelacionList = (List<FmatfTPrelacionCobro>) catalogosService.findCatalog(FmatfTPrelacionCobro.class, Order.asc("numSecuencia"));
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","al incializar singleton prelacion de cobros");
		}
		
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobros.PrelacionCobrosService#obtenerTotalConceptos()
	 */
	@Override
	public int obtenerTotalConceptos() throws FinanMadridException {
		try {
			return prelacionList.size();
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","al obtener proximo concepto a cobrar");
		}
	}
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobros.PrelacionCobrosService#obtenerProximoConcepto(int)
	 */
	@Override
	public FmatfTPrelacionCobro obtenerConcepto(int numSecuencia) throws FinanMadridException {	
		try {
			FmatfTPrelacionCobro guia = null;
			if (numSecuencia <= prelacionList.size() ) {
				 guia = prelacionList.get(numSecuencia-1);
			}
			return guia;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","al obtener proximo concepto a cobrar");
		}
	}

	public void setCatalogosService(CatalogosService catalogosService) {
		this.catalogosService = catalogosService;
	}

}
