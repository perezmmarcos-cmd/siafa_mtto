package finanmadrid.dominio.comercial;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.beans.autorizaciones.PrescriptorBean;
import finanmadrid.beans.solicitud.PersonaVentasBean;
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.constantes.AperturaConstantes.NivelesVentas;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.CriteriaFilter;
import finanmadrid.persistencia.filters.Filter.SortDirection;
import finanmadrid.persistencia.filters.HqlFilter;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.estructuraVentas.CatalogoPorNivelCF;
import finanmadrid.persistencia.filters.estructuraVentas.PersonaVentasHF;
import finanmadrid.persistencia.filters.estructuraVentas.PersonaVentasHF.ObjetoFiltro;
import finanmadrid.persistencia.filters.estructuraVentas.PrescriptorCF;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * 
 * @author amarroqu
 *
 */
@SuppressWarnings("unchecked")
public class EstructuraVentasManejador extends SiafaManejador implements EstructuraVentasService {
	private static final Log log = LogFactory.getLog(EstructuraVentasManejador.class);
	
	private FilterService filterService;
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.comercial.EstructuraVentasService#consultarCatalogoNivel(finanmadrid.constantes.AperturaConstantes.NivelesVentas, java.lang.Long[])
	 */
	@Override
	public List<ClaveDescripcion> consultarCatalogoNivel(final NivelesVentas nivelesVentas, final Long... idNivel) throws FinanMadridException {
		log.debug("Consultando cataologo nivel");
		try {
			List<ClaveDescripcion>  personalList = new ArrayList<ClaveDescripcion>();
			if (NivelesVentas.OFICINA.equals(nivelesVentas) 
					|| (NivelesVentas.ASESOR.equals(nivelesVentas) && (idNivel.length >= 1 && idNivel[0] != null))
					|| (NivelesVentas.PRESCRIPTOR.equals(nivelesVentas) && (idNivel.length >= 2 && idNivel[1] != null))
					|| (NivelesVentas.AGENTE.equals(nivelesVentas) && (idNivel.length >= 3 && idNivel[2] != null))
					|| (NivelesVentas.TRAMITADOR.equals(nivelesVentas) && (idNivel.length >= 4 && idNivel[3] != null))
				) {
				CriteriaFilter filter = new CatalogoPorNivelCF(nivelesVentas,idNivel);
				filter.setSort("dpn.nombre", SortDirection.ASCENDENTE);
				personalList = (List<ClaveDescripcion>) filterService.findByCriteriaFilter(filter);
			}
			return personalList;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al consultar catalogo nivel");
		}
	}

	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.comercial.EstructuraVentasService#consultarPersonaVentas(java.lang.Long)
	 */
	@Override
	public PersonaVentasBean consultarPersonaVentas(final Long id, final ObjetoFiltro objetoFiltro) throws FinanMadridException {
		log.debug("Consultando vendedor... ");
		try {
			HqlFilter filter = new PersonaVentasHF(objetoFiltro,id );
			filter.setUniqueOperation(UniqueOperation.singleProjection());
			PersonaVentasBean vendedor = (PersonaVentasBean) filterService.getUniqueResultByHqlFilter(filter);
			return vendedor;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error al consultar vendedor");
		}
	}
	
	@Override
	public PersonaVentasBean consultarPersonaVentas(final Long idNivel1, final Long idNivel2, final Long idNivel3, final Long idNivel4, final Long idNivel5) throws FinanMadridException {
		log.debug("Consultando vendedor... ");
		try {
			HqlFilter filter = new PersonaVentasHF(ObjetoFiltro.NIVEL, idNivel1,idNivel2,idNivel3,idNivel4,idNivel5);
			filter.setUniqueOperation(UniqueOperation.singleProjection());
			PersonaVentasBean vendedor = (PersonaVentasBean) filterService.getUniqueResultByHqlFilter(filter);
			return vendedor;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error al consultar vendedor");
		}
	}
	
	
	
	/* (non-Javadoc)
	 * @see finanmadrid.dominio.solicitud.SolicitudesService#consultarPrescriptor(java.lang.Long)
	 */
	@Override
	public PrescriptorBean consultarPrescriptor(Long idProsOper) throws FinanMadridException {
		log.debug("Consultando prescriptor de solicitud "+idProsOper);
		try {
			PrescriptorCF filter = new PrescriptorCF(idProsOper);
			filter.setUniqueOperation(UniqueOperation.single());
			PrescriptorBean prescriptorBean = (PrescriptorBean) filterService.getUniqueResultByCriteriaFilter(filter);
			return prescriptorBean;
			
		} catch (Exception e) {
			e.fillInStackTrace();
			throw new FinanMadridException(e,"error.general","Al consultar prescriptor");
		}
	}
	
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	
}
