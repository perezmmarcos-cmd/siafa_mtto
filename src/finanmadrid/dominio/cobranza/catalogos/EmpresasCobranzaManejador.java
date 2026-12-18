/**
 * 
 */
package finanmadrid.dominio.cobranza.catalogos;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.Filter.SortDirection;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.cobranza.catalogos.EmpresasCobranzaHqlFilter;
import finanmadrid.persistencia.filters.cobranza.catalogos.SubzonasClavesHqlFilter;
import finanmadrid.persistencia.filters.cobranza.catalogos.SubzonasHqlFilter;
import finanmadrid.persistencia.filters.cobranza.catalogos.ZonasClavesCriteriaFilter;
import finanmadrid.persistencia.filters.cobranza.catalogos.ZonasHqlFilter;
import finanmadrid.persistencia.pojo.Cartera;
import finanmadrid.persistencia.pojo.CatCiudades;
import finanmadrid.persistencia.pojo.CatEstados;
import finanmadrid.persistencia.pojo.EmpresaCarteraSubzona;
import finanmadrid.persistencia.pojo.EmpresaCarteraSubzonaId;
import finanmadrid.persistencia.pojo.EmpresaCarteraZona;
import finanmadrid.persistencia.pojo.EmpresaCarteraZonaId;
import finanmadrid.persistencia.pojo.EmpresasCartera;
import finanmadrid.persistencia.pojo.RelCarteraEmpresa;
import finanmadrid.persistencia.pojo.RelCarteraEmpresaId;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * 
 * @author amarroqu
 * @since 18/01/2011
 */
@SuppressWarnings("unchecked")
public class EmpresasCobranzaManejador extends SiafaManejador implements EmpresasCobranzaService {
	private static Log log = LogFactory.getLog(EmpresasCobranzaManejador.class);
	
	private FilterService filterService;
	
	
	@Override
	public List<EmpresasCartera> consutlarEmpresas(final EmpresasCartera empresasCartera, final Short idCartera, final int index, final int pageSize) throws FinanMadridException {
		log.debug("Consultando empresas de cobranza...");		
		try {
			EmpresasCobranzaHqlFilter hqlFilter = new EmpresasCobranzaHqlFilter(empresasCartera.getNombre(), idCartera);
			hqlFilter.setSort("ec.nombre", SortDirection.ASCENDENTE);
			return  (List<EmpresasCartera>) filterService.findByHqlFilter(hqlFilter,index,pageSize);
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error al consultar empresas de cobranza.");
		}
	}
	
	@Override
	public Integer consutlarTotalEmpresas(final EmpresasCartera empresasCartera, final Short idCartera) throws FinanMadridException {
		log.debug("Consultando empresas de cobranza...");		
		try {
			EmpresasCobranzaHqlFilter criteriaFilter = new EmpresasCobranzaHqlFilter(empresasCartera.getNombre(), idCartera);
			criteriaFilter.setUniqueOperation(UniqueOperation.count("distinct ec "));
			return ((Long) filterService.getUniqueResultByHqlFilter(criteriaFilter)).intValue();
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error al consultar empresas de cobranza.");
		}
	}

	@Override
	public void eliminarRelCarteras(final Integer idEmpresaCartera) throws FinanMadridException {
		log.debug("Eliminando empresa de cobranza...");		
		try {
			EmpresasCartera empresasCobranza = (EmpresasCartera) findById(idEmpresaCartera, EmpresasCartera.class);
			for (RelCarteraEmpresa relCarteraEmpresa : empresasCobranza.getRelCarteraEmpresas()) {
				eliminar(relCarteraEmpresa);
			}
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error al eliminar empresa de cobranza.");
		}
		
	}

	@Override
	public void guardarEmpresa(EmpresasCartera empresasCobranza) throws FinanMadridException {
		log.debug("Guardando empresa de cobranza...");
		try {
			guardar(empresasCobranza);
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error al guradar empresa de cobranza.");
		}
	}

	@Override
	public void eliminarRelCartera(final Integer idEmpresaCartera, final Short idCartera) throws FinanMadridException {
		log.debug("Eliminando cartera "+idCartera+" de la empresa de cobranza "+idEmpresaCartera+ "...");
		try {
			RelCarteraEmpresa relCarteraEmpresa = (RelCarteraEmpresa)  findById(new RelCarteraEmpresaId(idCartera, idEmpresaCartera), RelCarteraEmpresa.class);
			List<EmpresaCarteraZona> zonasList = (List<EmpresaCarteraZona>)findByProperties(EmpresaCarteraZona.class,"id.empresasCartera.idEmpresaCartera = ? and id.cartera.idCartera = ?",idEmpresaCartera,idCartera);
			for (EmpresaCarteraZona empresaCarteraZona : zonasList) {
				List<EmpresaCarteraSubzona> subZonasList = (List<EmpresaCarteraSubzona>)findByProperties(EmpresaCarteraSubzona.class,"id.empresaCarteraZona.id.empresasCartera.idEmpresaCartera = ? and id.empresaCarteraZona.id.cartera.idCartera = ? and id.empresaCarteraZona.id.catEstados = ?",idEmpresaCartera,idCartera,empresaCarteraZona.getId().getCatEstados());
				for (EmpresaCarteraSubzona empresaCarteraSubzona : subZonasList) {
					eliminar(empresaCarteraSubzona);
				}
				eliminar(empresaCarteraZona);
			}
			eliminar(relCarteraEmpresa);
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error al eliminaar la cartera "+idCartera+" de la empresa de cobranza "+idEmpresaCartera);
		}
	}

	@Override
	public void guardarCartera(final Integer idEmpresaCartera, final  Short idCartera) throws FinanMadridException {
		log.debug("Guardando relacion entre la cartera "+idCartera+" y la empresa de cobranza "+idEmpresaCartera+"...");
		try {
			RelCarteraEmpresa carteraEmpresa = new RelCarteraEmpresa(new RelCarteraEmpresaId((Cartera)findById(idCartera, Cartera.class),(EmpresasCartera)findById(idEmpresaCartera, EmpresasCartera.class)));
			guardar(carteraEmpresa);
			if (carteraEmpresa.getId().getCartera().getCatCartera().getIdTipoCartera() == 2){
				EmpresaCarteraZona zona = new EmpresaCarteraZona(carteraEmpresa.getId().getEmpresasCartera(), carteraEmpresa.getId().getCartera(), new CatEstados(carteraEmpresa.getId().getCartera().getParametro().longValue()));
				guardar(zona);
			}
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error al guradar relacion entre la cartera "+idCartera+" y la empresa de cobranza "+idEmpresaCartera);
		}
	}
	
	@Override
	public void guardarCartera(final Integer idEmpresaCartera, final  Short idCartera, final List<Long> cvesZona) throws FinanMadridException {
		log.debug("Guardando relacion entre la cartera "+idCartera+" y la empresa de cobranza "+idEmpresaCartera+"...");
		try {
			guardarCartera(idEmpresaCartera, idCartera);
			for (Long cveZona : cvesZona) {
				EmpresaCarteraZona zona = new EmpresaCarteraZona(idEmpresaCartera, idCartera,cveZona);
				guardar(zona);
			}
			
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error al guradar relacion entre la cartera "+idCartera+" y la empresa de cobranza "+idEmpresaCartera);
		}
	}
	
	@Override
	public void guardarCartera(final Integer idEmpresaCartera, final  Short idCartera, final List<Long> cvesZona, final List<Long> cvesZonaEliminar) throws FinanMadridException{
		log.debug("Guardando relacion entre la cartera "+idCartera+" y la empresa de cobranza "+idEmpresaCartera+"...");
		try {
			RelCarteraEmpresa relCarteraEmpresa = new RelCarteraEmpresa(new RelCarteraEmpresaId(new Cartera(idCartera),new EmpresasCartera(idEmpresaCartera)));
			guardar(relCarteraEmpresa);
			if (cvesZonaEliminar != null && !cvesZonaEliminar.isEmpty()){
				eliminarZonas(idEmpresaCartera, idCartera, cvesZonaEliminar);
			}
			if (cvesZona != null && !cvesZona.isEmpty()){
				guardarZonas(relCarteraEmpresa, cvesZona);	
			}
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error al guradar relacion entre la cartera "+idCartera+" y la empresa de cobranza "+idEmpresaCartera);
		}
	}
	
	@Override
	public List<Long> consultarClavesDeZonas(final Integer idEmpresasCartera, final  Short idCartera)  throws FinanMadridException {
		try {
			List<Long> clavesList = new ArrayList<Long>();
			clavesList = (List<Long>) filterService.findByCriteriaFilter(new ZonasClavesCriteriaFilter(idEmpresasCartera, idCartera));
			return clavesList;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error al consultar zonas ");
		}
		
	}
	
	@Override
	public List<Long> consultarClavesDeZonas(final Integer idEmpresasCartera, final  Short idCartera, final List<Long> cvesZonas)  throws FinanMadridException {
		try {
			List<Long> clavesList = new ArrayList<Long>();
			clavesList = (List<Long>) filterService.findByCriteriaFilter(new ZonasClavesCriteriaFilter(idEmpresasCartera, idCartera));
			return clavesList;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error al consultar zonas ");
		}
		
	}
	
	@Override
	public List<EmpresaCarteraZona> consultarZonas(final Integer idEmpresasCartera, final  Short idCartera)  throws FinanMadridException {
		try {
			List<EmpresaCarteraZona> clavesList = new ArrayList<EmpresaCarteraZona>();
			clavesList = (List<EmpresaCarteraZona>) filterService.findByHqlFilter(new ZonasHqlFilter(idEmpresasCartera, idCartera));
			return clavesList;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error al consultar zonas ");
		}
		
	}
	
	@Override
	public List<EmpresaCarteraZona> consultarZonas(final Integer idEmpresasCartera, final  Short idCartera, final List<Long> cvesZonas)  throws FinanMadridException {
		try {
			List<EmpresaCarteraZona> clavesList = new ArrayList<EmpresaCarteraZona>();
			clavesList = (List<EmpresaCarteraZona>) filterService.findByHqlFilter(new ZonasHqlFilter(idEmpresasCartera, idCartera, cvesZonas.toArray(new Long[0])));
			return clavesList;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error al consultar zonas ");
		}
		
	}
	
	@Override
	public List<CatEstados> consultarEstadosPorZonas(final Integer idEmpresasCartera, final  Short idCartera)  throws FinanMadridException {
		try {
			List<CatEstados> clavesList = new ArrayList<CatEstados>();
			clavesList = (List<CatEstados>) filterService.findByHqlFilter(new ZonasHqlFilter(idEmpresasCartera, idCartera));
			return clavesList;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error al consultar zonas ");
		}
		
	}
	
	@Override
	public List<CatEstados> consultarEstadosPorZonas(final Integer idEmpresasCartera, final  Short idCartera, final List<Long> cvesZonas)  throws FinanMadridException {
		try {
			List<CatEstados> clavesList = new ArrayList<CatEstados>();
			clavesList = (List<CatEstados>) filterService.findByHqlFilter(new ZonasHqlFilter(idEmpresasCartera, idCartera, cvesZonas.toArray(new Long[0])));
			return clavesList;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error al consultar zonas ");
		}
		
	}
	
	@Override
	public void eliminarZonas(final Integer idEmpresaCartera, final Short idCartera, final List<Long> cvesZona)  throws FinanMadridException {
		try {
			for (Long cveEstado : cvesZona) {
				eliminar(new EmpresaCarteraZona(new EmpresaCarteraZonaId(idEmpresaCartera, idCartera, cveEstado)));
			}
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error al eliminar zonas ");
		}
		
	}
	
	
	
	@Override
	public void guardarZonas(final Integer idEmpresaCartera, final Short idCartera, final List<Long> cvesZona) throws FinanMadridException {
		try {
			RelCarteraEmpresa relCarteraEmpresa = new RelCarteraEmpresa(new RelCarteraEmpresaId(new Cartera(idCartera),new EmpresasCartera(idEmpresaCartera)));
			for (Long cveZona : cvesZona) {
				EmpresaCarteraZona zona = new EmpresaCarteraZona(new EmpresaCarteraZonaId(relCarteraEmpresa.getId().getEmpresasCartera(), relCarteraEmpresa.getId().getCartera(), new CatEstados(cveZona)));
				guardar(zona);
			}
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error al guradar zonas ");
		}
	}
	
	@Override
	public void guardarZonas(final RelCarteraEmpresa relCarteraEmpresa, final List<Long> cvesZona) throws FinanMadridException {
//		log.debug("Guardando relacion entre la cartera "+idCartera+" y la empresa de cobranza "+idEmpresasCartera+"...");
		try {
			for (Long cveZona : cvesZona) {
				EmpresaCarteraZona zona = new EmpresaCarteraZona(new EmpresaCarteraZonaId(relCarteraEmpresa.getId().getEmpresasCartera(), relCarteraEmpresa.getId().getCartera(), new CatEstados(cveZona)));
				guardar(zona);
			}
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error al guradar relacion entre la cartera  y la empresa de cobranza ");
		}
	}	
	
	@Override
	public List<Long> consultarClavesDeSubzonas(final Integer idEmpresasCartera, final  Short idCartera, final Long cveZona)  throws FinanMadridException {
		try {
			List<Long> clavesList = new ArrayList<Long>();
			clavesList = (List<Long>) filterService.findByHqlFilter(new SubzonasClavesHqlFilter(idEmpresasCartera, idCartera, cveZona));
			return clavesList;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error al consultar zonas ");
		}
		
	}
	
	@Override
	public List<EmpresaCarteraSubzona> consultarSubzonas(final Integer idEmpresasCartera, final  Short idCartera, final Long cveZona, final List<Long> cvesSubzonas)  throws FinanMadridException {
		try {
			List<EmpresaCarteraSubzona> clavesList = new ArrayList<EmpresaCarteraSubzona>();
			clavesList = (List<EmpresaCarteraSubzona>) filterService.findByHqlFilter(new SubzonasHqlFilter(idEmpresasCartera, idCartera,cveZona));
			return clavesList;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error al consultar zonas ");
		}
		
	}
	
	@Override
	public void eliminarSubzonas(final Integer idEmpresaCartera, final Short idCartera, final Long cveZona, final List<Long> cvesSubzona)  throws FinanMadridException {
		try {
			for (Long cveCiudad : cvesSubzona) {
				eliminar(new EmpresaCarteraSubzona(new EmpresaCarteraSubzonaId(idEmpresaCartera, idCartera, cveZona, cveCiudad)));
			}
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error al eliminar zonas ");
		}
		
	}
	
	
	
	@Override
	public void guardarSubzonas(final Integer idEmpresaCartera, final Short idCartera, final Long cveZona, final List<Long> cvesSubzona) throws FinanMadridException {
		try {
			for (Long cveCiudad : cvesSubzona) {
				guardar(new EmpresaCarteraSubzona(new EmpresaCarteraSubzonaId(idEmpresaCartera, idCartera, cveZona, cveCiudad)));
			}
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error al guradar zonas ");
		}
	}
	
	
	@Override
	public void guardarSubzonas(final EmpresaCarteraZona empresaCarteraZona, final List<Long> cveSubzonas) throws FinanMadridException {
//		log.debug("Guardando relacion entre la cartera "+idCartera+" y la empresa de cobranza "+idEmpresasCartera+"...");
		try {
			for (Long cveSubzona : cveSubzonas) {
				EmpresaCarteraSubzona zona = new EmpresaCarteraSubzona(new EmpresaCarteraSubzonaId(empresaCarteraZona, new CatCiudades(cveSubzona)));
				guardar(zona);
			}
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error al guradar relacion entre la cartera  y la empresa de cobranza ");
		}
	}

	@Override
	public void guardarSubzonas(final Integer idEmpresaCartera, final  Short idCartera, final Long cveZona, final List<Long> cvesSubzona, final List<Long> cvesSubzonaEliminar) throws FinanMadridException {
		log.debug("Guardando relacion entre la cartera "+idCartera+" y la empresa de cobranza "+idEmpresaCartera+"...");
		try {
			if (cvesSubzonaEliminar != null && !cvesSubzonaEliminar.isEmpty()){
				eliminarSubzonas(idEmpresaCartera, idCartera, cveZona, cvesSubzonaEliminar);
			}
			if (cvesSubzona != null && !cvesSubzona.isEmpty()){
				guardarSubzonas(idEmpresaCartera, idCartera, cveZona, cvesSubzona);
			}
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error al guradar relacion entre la cartera "+idCartera+" y la empresa de cobranza "+idEmpresaCartera);
		}
	}
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

}
