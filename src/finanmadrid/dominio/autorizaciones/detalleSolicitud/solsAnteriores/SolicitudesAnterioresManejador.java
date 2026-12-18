package finanmadrid.dominio.autorizaciones.detalleSolicitud.solsAnteriores;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.forms.autorizaciones.detalleSolicitud.SolicitudesAnteriores;
import finanmadrid.persistencia.ext.dao.VwIncidenciasExtDAO;
import finanmadrid.persistencia.filters.Filter.SortDirection;
import finanmadrid.persistencia.filters.autorizaciones.solicitudesAnteriores.ConsultaAmortizacionesSqlFilter;
import finanmadrid.persistencia.filters.autorizaciones.solicitudesAnteriores.ConsultaSolicitudesAnterioresSqlFilter;
import finanmadrid.persistencia.pojo.SqlConsultaAmortizaciones;
import finanmadrid.persistencia.pojo.SqlConsultaSolicitudesAnteriores;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * 
 * @author flagunas
 *
 */
@SuppressWarnings("unchecked")
public class SolicitudesAnterioresManejador extends SiafaManejador implements SolicitudesAnterioresService {
	private static Log log = LogFactory.getLog(SolicitudesAnterioresManejador.class);
	
	private FilterService filterService;
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.autorizaciones.detalleSolicitud.solsAnteriores.SolicitudesAnterioresService#consultaSolicitudesAnteriores(java.lang.Long, java.lang.Long, finanmadrid.constantes.SiafaConstantes.TipoPersona)
	 */
	@Override
	public List<SolicitudesAnteriores> consultaSolicitudesAnteriores(final Long idProsOper, final Long idPersona, final TipoPersona tipoPersona) throws FinanMadridException {
		log.debug("Consultando solicitudes Anteriores...");
		List<SolicitudesAnteriores> lista = new ArrayList<SolicitudesAnteriores>();
		try {
			ConsultaSolicitudesAnterioresSqlFilter sqlfilter = new ConsultaSolicitudesAnterioresSqlFilter(idProsOper, idPersona,tipoPersona);
			sqlfilter.setSort("po.fecha_entrada", SortDirection.DESCENDENTE);
			List<SqlConsultaSolicitudesAnteriores> detalle = (List<SqlConsultaSolicitudesAnteriores>) filterService.findBySqlFilter(sqlfilter);
			for (SqlConsultaSolicitudesAnteriores consulta : detalle) {
				if (consulta != null) {
					SolicitudesAnteriores anterior = new SolicitudesAnteriores();
					anterior.setId(consulta.getIdProsOper());
					if (TipoPersona.FISICA.getId().equals(consulta.getTipoPersona())) {
						anterior.setCliente(consulta.getFisicas().getNombreCompletoN());
					}else if (TipoPersona.MORAL.getId().equals(consulta.getTipoPersona())) {
						anterior.setCliente(consulta.getMorales().getRazonSocial());
					}
					anterior.setEstatusSolicitud(consulta.getCatStatusOperacion().getDescripcion());
					anterior.setTipoCliente(consulta.getCatRoles().getDescripcion());
					anterior.setFecha(consulta.getFechaEntrada());
					anterior.setImporteOperacion(consulta.getImporteOperacion());
					anterior.setImporteImpagados(consulta.getImporteImpagados());
					anterior.setNumeroImpagados(consulta.getNumeroImpagados());
					anterior.setSaldoInsoluto(consulta.getSaldoInsoluto());
					
					if (consulta.getOperaciones() != null) {
						anterior.setNumeroIncidencias(totalIncidencias(consulta.getOperaciones().getIdOper()));
					} else {
						anterior.setNumeroIncidencias(null);
					}
					lista.add(anterior);
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Error al consultar solicitudes Anteriores");
		}
		return lista;
	}

	private Long totalIncidencias(Long idOper) {
		VwIncidenciasExtDAO vwIncidenciasExtDAO = new VwIncidenciasExtDAO();
		try {
			Long total = vwIncidenciasExtDAO.findIncideOper(idOper);
			return total;
		} catch (Exception ex) {
			ex.printStackTrace();
		}
		return 0L;
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.autorizaciones.detalleSolicitud.solsAnteriores.SolicitudesAnterioresService#consultaAmortizaciones(java.lang.Long)
	 */
	@Override
	public List<SqlConsultaAmortizaciones> consultaAmortizaciones(final Long idProsOper) throws FinanMadridException{
		log.debug("Consultando amortizaciones...");
		try{			
			ConsultaAmortizacionesSqlFilter sqlfilter = new ConsultaAmortizacionesSqlFilter(idProsOper);
			return (List<SqlConsultaAmortizaciones>) filterService.findBySqlFilter(sqlfilter);
		}
		catch(Exception e){
			throw new FinanMadridException(e, "error.general", "Error al consultar aamortizaciones");
		}
	}
	

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

}
