package finanmadrid.dominio.solicitud.estadisticas;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.comercial.RptHistoriaSolicitudesSqlFilter;
import finanmadrid.persistencia.filters.solicitud.SolicitudesCriteriaFilter;
import finanmadrid.persistencia.filters.solicitud.estadisticas.MontoFinanciadoCriteriaFilter;
import finanmadrid.persistencia.pojo.DatosPerNiveles;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.SqlSolicitantes;
import finanmadrid.persistencia.pojo.reportes.SqlRptHistoriaSolicitudes;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * @author amarroqu
 * @version 1.0.0 28-06-2010
 */
@SuppressWarnings("unchecked")
public class SolicitudesEstadisticasManejador extends SiafaManejador implements SolicitudesEstadisticasService {
	private static final Log log = LogFactory.getLog(SolicitudesEstadisticasManejador.class);
	
	private FilterService filterService;

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.solicitud.estadisticas.SolicitudesEstadisticasService#contarSolicitudes(finanmadrid.persistencia.pojo.DatosPerNiveles, boolean, java.lang.Long[])
	 */
	@Override
	public int contarSolicitudes(final DatosPerNiveles prescriptor, final boolean incluye, final Long... estatusOperacionId) throws FinanMadridException {
		log.debug("Calculando el número de operaciones asociadas al prescriptor...");
		try {
			Integer saldoInsolutoTotal = 0;
			SolicitudesCriteriaFilter criteriaFilter = new SolicitudesCriteriaFilter(prescriptor,incluye, estatusOperacionId);
			criteriaFilter.setUniqueOperation(UniqueOperation.count());
			saldoInsolutoTotal = (Integer) filterService.getUniqueResultByCriteriaFilter(criteriaFilter);

			if (saldoInsolutoTotal != null) {
				return saldoInsolutoTotal;
			} else {
				return 0;
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error al calcular el número de operaciones asociadas al prescriptor.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.solicitud.estadisticas.SolicitudesEstadisticasService#consultarMontoFinanciado(finanmadrid.persistencia.filters.UniqueOperation, finanmadrid.persistencia.pojo.DatosPerNiveles, boolean, java.lang.Long[])
	 */
	@Override
	public Double consultarMontoFinanciado(final UniqueOperation operacion, final DatosPerNiveles prescriptor, final boolean incluye, final Long... estatusOperacionId) throws FinanMadridException {
		log.debug("Calculando el saldo del prescriptor...");
		try {
			BigDecimal saldoInsolutoTotal = new BigDecimal(0);
			MontoFinanciadoCriteriaFilter montoFinanciadoCriteriaFilter = new MontoFinanciadoCriteriaFilter(prescriptor, incluye, estatusOperacionId);
			montoFinanciadoCriteriaFilter.setUniqueOperation(operacion);
			Double saldoInsoluto = (Double) filterService.getUniqueResultByCriteriaFilter(montoFinanciadoCriteriaFilter);
			if (saldoInsoluto != null) {
				saldoInsolutoTotal = saldoInsolutoTotal.add(new BigDecimal(saldoInsoluto));
			}
			if (saldoInsolutoTotal != null) {
				return saldoInsolutoTotal.doubleValue();
			} else {
				return 0.0;
			}
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error al calcular el saldo del prescriptor.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.solicitud.estadisticas.SolicitudesEstadisticasService#consultarMontoFinanciado(finanmadrid.persistencia.filters.UniqueOperation, finanmadrid.persistencia.pojo.ProspectoOperaciones)
	 */
	@Override
	public double consultarMontoFinanciado(final UniqueOperation operacion, final ProspectoOperaciones prospectoOperacion) throws FinanMadridException {
		log.debug("Calculando saldo insoluto de los solicitantes...");
		try {
			Double montoFinanciado = new Double(0);
			if (prospectoOperacion != null){
				MontoFinanciadoCriteriaFilter montoFinanciadoCriteriaFilter = new MontoFinanciadoCriteriaFilter(prospectoOperacion);
				montoFinanciadoCriteriaFilter.setUniqueOperation(operacion);
				montoFinanciado = (Double) filterService.getUniqueResultByCriteriaFilter(montoFinanciadoCriteriaFilter);
			}
			if (montoFinanciado != null){
				return montoFinanciado;
			} else {
				return 0.0;
			}	
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Error al calcular el saldo insoluto de los solicitantes.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.solicitud.estadisticas.SolicitudesEstadisticasService#consultarMontoFinanciado(finanmadrid.persistencia.filters.UniqueOperation, finanmadrid.persistencia.pojo.ProspectoOperaciones, boolean, java.lang.Long[])
	 */
	@Override
	public double consultarMontoFinanciado(final UniqueOperation operacion, final ProspectoOperaciones prospectoOperacion, final boolean incluye, final Long... estatusOperacionId) throws FinanMadridException {
		log.debug("Calculando saldo insoluto de los solicitantes...");
		try {
			Double montoFinanciado = new Double(0);
			if (prospectoOperacion != null){
				MontoFinanciadoCriteriaFilter montoFinanciadoCriteriaFilter = new MontoFinanciadoCriteriaFilter(prospectoOperacion,incluye,estatusOperacionId);
				montoFinanciadoCriteriaFilter.setUniqueOperation(operacion);
				montoFinanciado = (Double) filterService.getUniqueResultByCriteriaFilter(montoFinanciadoCriteriaFilter);
			}
			if (montoFinanciado != null){
				return montoFinanciado;
			} else {
				return 0.0;
			}	
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general", "Error al calcular el saldo insoluto de los solicitantes.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.solicitud.estadisticas.SolicitudesEstadisticasService#consultarMontoFinanciado(finanmadrid.persistencia.filters.UniqueOperation, finanmadrid.persistencia.pojo.SqlSolicitantes, java.lang.Long[])
	 */
	@Override
	public double consultarMontoFinanciado(final UniqueOperation operacion, final SqlSolicitantes solicitante, final Long... estatusOperacionId) throws FinanMadridException {
		log.debug("Calculando saldo insoluto de los solicitantes...");
		try {
			Double montoFinanciado = new Double(0);
			SolicitudesCriteriaFilter criteriaFilter = new SolicitudesCriteriaFilter(solicitante.getIdPersona(),TipoPersona.getTipoPersonaById(solicitante.getTipoPersona()),true, estatusOperacionId);
			List<ProspectoOperaciones> solicitudesList = (List<ProspectoOperaciones>) filterService.findByCriteriaFilter(criteriaFilter);
			
			if (!solicitudesList.isEmpty()){
				MontoFinanciadoCriteriaFilter montoFinanciadoCriteriaFilter = new MontoFinanciadoCriteriaFilter(solicitudesList.toArray(new ProspectoOperaciones[0]));
				montoFinanciadoCriteriaFilter.setUniqueOperation(operacion);
				montoFinanciado = (Double) filterService.getUniqueResultByCriteriaFilter(montoFinanciadoCriteriaFilter);
			}
			if (montoFinanciado != null){
				return montoFinanciado;
			} else {
				return 0.0;
			}	
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Error al calcular el saldo insoluto de los solicitantes.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.solicitud.estadisticas.SolicitudesEstadisticasService#consultarMontoFinanciado(finanmadrid.persistencia.filters.UniqueOperation, java.util.List, java.lang.Long[])
	 */
	@Override
	public double consultarMontoFinanciado(final UniqueOperation operacion, final List<SqlSolicitantes> solicitantesList, final Long... estatusOperacionId) throws FinanMadridException {
		log.debug("Calculando saldo insoluto de los solicitantes...");
		try {
			BigDecimal montoFinanciadoTotal = new BigDecimal(0);
			for (SqlSolicitantes solicitante : solicitantesList) {
				montoFinanciadoTotal = montoFinanciadoTotal.add(new BigDecimal(consultarMontoFinanciado(operacion, solicitante, estatusOperacionId)));
			}
			if (montoFinanciadoTotal != null){
				return montoFinanciadoTotal.doubleValue();	
			} else {
				return 0.0;
			}	
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general", "Error al calcular el saldo insoluto de los solicitantes.");
		}
	}
	

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.solicitud.SolicitudesService#consultarHistoriaSolicitudes(java.lang.Long)
	 */
	@Override
	public List<SqlRptHistoriaSolicitudes> consultarHistoriaSolicitudes(final Long idPeriodoInicio, final Long idPeriodoFin) throws FinanMadridException {
		log.debug("Consultando historia de las solicitudes...");
		try {
			SqlFilter sqlFilter = new RptHistoriaSolicitudesSqlFilter(idPeriodoInicio, idPeriodoFin);
			List<SqlRptHistoriaSolicitudes> historiaSolicitudesList = (List<SqlRptHistoriaSolicitudes>) filterService.findBySqlFilter(sqlFilter);
			return historiaSolicitudesList;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general","al consultar historia de las solicitudes.");			
		}
	}
	
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

}
