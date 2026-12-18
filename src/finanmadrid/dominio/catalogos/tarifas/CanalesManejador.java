package finanmadrid.dominio.catalogos.tarifas;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.HqlFilter;
import finanmadrid.persistencia.filters.catalogos.tarifas.CanalTarifasHqlFilter;
import finanmadrid.persistencia.filters.catalogos.tarifas.TarifaCanalesHqlFilter;
import finanmadrid.persistencia.pojo.tarifas.RelTarifaCanal;
import finanmadrid.persistencia.servicios.FilterService;
/**
 * 
 * @author AMARROQUIN
 * @since 20170914
 */
@SuppressWarnings("unchecked")
public class CanalesManejador extends SiafaManejador implements CanalesService {
	private static final Log log = LogFactory.getLog(CanalesManejador.class);	
	
	private FilterService filterService;
	

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.catalogos.tarifas.CanalesService#consultarCanalesTarifa(java.lang.Long, java.lang.Boolean)
	 */
	@Override
	public List<ClaveDescripcion> consultarCanalesTarifa(final Long cveTarifa, final Boolean existe) throws FinanMadridException {
		log.debug("Consultando canales...");
		try {
			HqlFilter filter = new TarifaCanalesHqlFilter(cveTarifa, existe);
			List<ClaveDescripcion> tarifasList = (List<ClaveDescripcion>) filterService.findByHqlFilter(filter);
			return tarifasList;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.catalogos.tarifas.CanalesService#consultarTarifas(java.lang.Long, java.lang.Boolean)
	 */
	@Override
	public List<ClaveDescripcion> consultarTarifas(final Long cveCanal, final Boolean existe) throws FinanMadridException {
		log.debug("Consultando tarifas...");
		try {
			HqlFilter filter = new CanalTarifasHqlFilter(cveCanal, existe);
			List<ClaveDescripcion> tarifasList = (List<ClaveDescripcion>) filterService.findByHqlFilter(filter);
			return tarifasList;	
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al consultar tarifas");
		}
	}

	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.catalogos.tarifas.CanalesService#guardarTarifas(java.lang.Long, java.lang.Long[])
	 */
	@Override
	public void guardarTarifas(final Long cveCanal, final Long... cveTarifas) throws FinanMadridException {
		log.debug("Guardardando relacion entrea canal y tarifas...");
		try {
			
			eliminar(RelTarifaCanal.class, "id.catCanales.cveCanal = ?", cveCanal);
			if (cveTarifas != null && cveTarifas.length > 0 ) {
				for (Long cveTarifa : cveTarifas) {
					RelTarifaCanal  rel = new RelTarifaCanal(cveTarifa, cveCanal);
					guardar(rel);
				}
			}
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al guardar relacion entrea canal y tarifas");
		}
	}
	
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

}
