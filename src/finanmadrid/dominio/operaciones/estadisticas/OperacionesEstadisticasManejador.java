package finanmadrid.dominio.operaciones.estadisticas;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.dao.InvalidDataAccessResourceUsageException;

import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.operaciones.OperacionesCriteriaFilter;
import finanmadrid.persistencia.filters.solicitud.estadisticas.ImpagadosCriteriaFilter;
import finanmadrid.persistencia.filters.solicitud.estadisticas.SaldosPendientesSqlFilter;
import finanmadrid.persistencia.pojo.DatosPerNiveles;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.SqlSolicitantes;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * @author amarroqu
 * @version 1.0.0 28-06-2010
 */
@SuppressWarnings("unchecked")
public class OperacionesEstadisticasManejador extends SiafaManejador implements OperacionesEstadisticasService {
	private static final Log log = LogFactory.getLog(OperacionesEstadisticasManejador.class);
	
	
	private FilterService filterService;

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.operaciones.estadisticas.OperacionesEstadisticasService#contarOperaciones(finanmadrid.persistencia.pojo.DatosPerNiveles, boolean, java.lang.Long[])
	 */
	@Override
	public int contarOperaciones(final DatosPerNiveles prescriptor, final boolean incluye, final Long... estatusOperacionId) throws FinanMadridException {
		log.debug("Calculando el número de operaciones asociadas al prescriptor...");
		try {
			OperacionesCriteriaFilter criteriaFilter = new OperacionesCriteriaFilter(prescriptor, incluye, estatusOperacionId);
			criteriaFilter.setUniqueOperation(UniqueOperation.count());
			Object saldoInsoluto = filterService.getUniqueResultByCriteriaFilter(criteriaFilter);
			if (saldoInsoluto != null) {
				return (Integer) saldoInsoluto;
			} else {
				return 0;
			}
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error al calcular el número de operaciones asociadas al prescriptor.");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.operaciones.estadisticas.OperacionesEstadisticasService#calcularSaldoInsoluto(finanmadrid.persistencia.pojo.DatosPerNiveles, boolean, java.lang.Long[])
	 */
	@Override
	public double consultarSaldoInsoluto(final DatosPerNiveles prescriptor, final boolean incluye, final Long... estatusOperacionId) throws FinanMadridException {
		log.debug("Calculando el saldo del prescriptor...");
		try {
			BigDecimal total = new BigDecimal(0.0);
			
			SaldosPendientesSqlFilter saldosCriteriaFilter = new SaldosPendientesSqlFilter(prescriptor, incluye, estatusOperacionId);
			saldosCriteriaFilter.setUniqueOperation(UniqueOperation.count());			
			BigDecimal cantidad = (BigDecimal) filterService.getUniqueResultBySqlFilter(saldosCriteriaFilter);
			
			if (cantidad.intValue() > 0){
				saldosCriteriaFilter = new SaldosPendientesSqlFilter(prescriptor, incluye, estatusOperacionId);
				saldosCriteriaFilter.setUniqueOperation(UniqueOperation.sum("INSOLUTO"));			
				BigDecimal saldo = (BigDecimal) filterService.getUniqueResultBySqlFilter(saldosCriteriaFilter);
				if (saldo != null) {
					total = saldo;
				}
			}
			return total.doubleValue();
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error al calcular el saldo del prescriptor.");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.operaciones.estadisticas.OperacionesEstadisticasService#calcularSaldoInsoluto(java.util.List, java.lang.Long[])
	 */
	@Override
	public double consultarSaldoInsoluto(final List<SqlSolicitantes> solicitantesList, final Long... estatusOperacionId) throws FinanMadridException {
		log.debug("Calculando saldo insoluto de los solicitantes...");
		try {
			Double total = 0.0;
			for (SqlSolicitantes sqlSolicitantes : solicitantesList) {
				OperacionesCriteriaFilter criteriaFilter = new OperacionesCriteriaFilter(sqlSolicitantes.getIdPersona(),TipoPersona.getTipoPersonaById(sqlSolicitantes.getTipoPersona()),true,estatusOperacionId);
				List<Operaciones> operacionesList = (List<Operaciones>) filterService.findByCriteriaFilter(criteriaFilter);
				if (!operacionesList.isEmpty()){
					
					SaldosPendientesSqlFilter saldosCriteriaFilter = new SaldosPendientesSqlFilter(operacionesList.toArray(new Operaciones[0]));
					saldosCriteriaFilter.setUniqueOperation(UniqueOperation.count());			
					BigDecimal cantidad = (BigDecimal) filterService.getUniqueResultBySqlFilter(saldosCriteriaFilter);
					
					if (cantidad.intValue() > 0){
						saldosCriteriaFilter = new SaldosPendientesSqlFilter(operacionesList.toArray(new Operaciones[0]));
						saldosCriteriaFilter.setUniqueOperation(UniqueOperation.sum("INSOLUTO"));
						Number saldo = (Number) filterService.getUniqueResultBySqlFilter(saldosCriteriaFilter);
						if (saldo != null){
							total = total.doubleValue() + saldo.doubleValue();
						}
					}
					
				}
			}
			return total;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Error al calcular el saldo insoluto de los solicitantes.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.operaciones.estadisticas.OperacionesEstadisticasService#calcularCapitalExigible(finanmadrid.persistencia.pojo.SqlSolicitantes, java.lang.Long[])
	 */
	@Override
	public double consultarCapitalExigible(SqlSolicitantes solicitante, Long... estatusOperacionId) throws FinanMadridException {
		log.debug("Calculando saldo insoluto de los solicitantes...");
		try {
			Double total = 0.0;
			OperacionesCriteriaFilter criteriaFilter = new OperacionesCriteriaFilter(solicitante.getIdPersona(),TipoPersona.getTipoPersonaById(solicitante.getTipoPersona()),true,estatusOperacionId);
			List<Operaciones> operacionesList = (List<Operaciones>) filterService.findByCriteriaFilter(criteriaFilter);
			if (!operacionesList.isEmpty()){
				
				SaldosPendientesSqlFilter saldosCriteriaFilter = new SaldosPendientesSqlFilter(operacionesList.toArray(new Operaciones[0]));
				saldosCriteriaFilter.setUniqueOperation(UniqueOperation.count());			
				BigDecimal cantidad = (BigDecimal) filterService.getUniqueResultBySqlFilter(saldosCriteriaFilter);
				
				if (cantidad.intValue() > 0){
					saldosCriteriaFilter = new SaldosPendientesSqlFilter(operacionesList.toArray(new Operaciones[0]));
					saldosCriteriaFilter.setUniqueOperation(UniqueOperation.sum("CAPITAL_EXIGIBLE"));
					Number saldo = (Number) filterService.getUniqueResultBySqlFilter(saldosCriteriaFilter);
					if (saldo != null) {
						total = total.doubleValue() + saldo.doubleValue();	
					}
				}
			}
			return total;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Error al calcular el saldo insoluto de los solicitantes.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.operaciones.estadisticas.OperacionesEstadisticasService#calcularCapitalNoExigible(finanmadrid.persistencia.pojo.SqlSolicitantes, java.lang.Long[])
	 */
	@Override
	public double consultarCapitalNoExigible(SqlSolicitantes solicitante, Long... estatusOperacionId) throws FinanMadridException {
		log.debug("Calculando saldo insoluto de los solicitantes...");
		try {
			Double total = 0.0;
			OperacionesCriteriaFilter criteriaFilter = new OperacionesCriteriaFilter(solicitante.getIdPersona(),TipoPersona.getTipoPersonaById(solicitante.getTipoPersona()),true,estatusOperacionId);
			
			List<Operaciones> operacionesList = (List<Operaciones>) filterService.findByCriteriaFilter(criteriaFilter);
			if (!operacionesList.isEmpty()){
				
				SaldosPendientesSqlFilter saldosCriteriaFilter = new SaldosPendientesSqlFilter(operacionesList.toArray(new Operaciones[0]));
				saldosCriteriaFilter.setUniqueOperation(UniqueOperation.count());			
				BigDecimal cantidad = (BigDecimal) filterService.getUniqueResultBySqlFilter(saldosCriteriaFilter);
				
				if (cantidad.intValue() > 0){
					saldosCriteriaFilter = new SaldosPendientesSqlFilter(operacionesList.toArray(new Operaciones[0]));
					saldosCriteriaFilter.setUniqueOperation(UniqueOperation.sum("CAPITAL_NO_EXIGIBLE"));
					Number saldo = (Number) filterService.getUniqueResultBySqlFilter(saldosCriteriaFilter);
					if (saldo != null) {
						total = total.doubleValue() + saldo.doubleValue();	
					}
				}
			}
			return total;
		} catch (InvalidDataAccessResourceUsageException e) {
			return 0.0;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Error al calcular el saldo insoluto de los solicitantes.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.operaciones.estadisticas.OperacionesEstadisticasService#consultarImpagados(finanmadrid.persistencia.filters.UniqueOperation, java.util.List, java.lang.Long[])
	 */
	@Override
	public Number consultarImpagados(final UniqueOperation operacion, final List<SqlSolicitantes> solicitantesList, final Long... estatusOperacionId) throws FinanMadridException {
		log.debug("Calculando saldo insoluto de los solicitantes...");
		try {
			Number total = 0.0;
			for (SqlSolicitantes sqlSolicitantes : solicitantesList) {
				OperacionesCriteriaFilter criteriaFilter = new OperacionesCriteriaFilter(sqlSolicitantes.getIdPersona(),TipoPersona.getTipoPersonaById(sqlSolicitantes.getTipoPersona()),true,estatusOperacionId);
				List<Operaciones> operacionesList = (List<Operaciones>) filterService.findByCriteriaFilter(criteriaFilter);
				if (!operacionesList.isEmpty()){
					ImpagadosCriteriaFilter impagadosCriteriaFilter = new ImpagadosCriteriaFilter(operacionesList.toArray(new Operaciones[0]));
					impagadosCriteriaFilter.setUniqueOperation(operacion);
					Number saldo = (Number) filterService.getUniqueResultByCriteriaFilter(impagadosCriteriaFilter);
					if (saldo != null){
						total = total.doubleValue() + saldo.doubleValue();
					}
				}
			}
			return total;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Error al calcular el saldo insoluto de los solicitantes.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.operaciones.estadisticas.OperacionesEstadisticasService#calcularImpagados(finanmadrid.persistencia.filters.UniqueOperation, java.util.List, finanmadrid.constantes.AperturaConstantes.Rol, java.lang.Long[])
	 */
	@Override
	public Number consultarImpagados(final UniqueOperation operacion, final List<SqlSolicitantes> sqlSolicitantesList,final Rol rol, final Long... estatusOperacionId) throws FinanMadridException {
		log.debug("Calculando impagados de los solicitantes con rol "+rol.name()+"...");
		try {
			Number total = 0.0;
			for (SqlSolicitantes sqlSolicitantes : sqlSolicitantesList) {
				if (rol.name().equals(sqlSolicitantes.getId().getTipoSolicitante())){
					OperacionesCriteriaFilter criteriaFilter = new OperacionesCriteriaFilter(sqlSolicitantes.getIdPersona(),TipoPersona.getTipoPersonaById(sqlSolicitantes.getTipoPersona()),true,estatusOperacionId);
					List<Operaciones> operacionesList = (List<Operaciones>) filterService.findByCriteriaFilter(criteriaFilter);
					if (!operacionesList.isEmpty()){
						ImpagadosCriteriaFilter impagadosCriteriaFilter = new ImpagadosCriteriaFilter(operacionesList.toArray(new Operaciones[0]));
						impagadosCriteriaFilter.setUniqueOperation(operacion);
						Number saldo = (Number) filterService.getUniqueResultByCriteriaFilter(impagadosCriteriaFilter);
						if (saldo != null){
							total = total.doubleValue() + saldo.doubleValue();	
						}
					}
				}
			}
			return total;
		} catch (Exception e) {			
			throw new FinanMadridException(e,"error.general", "Error al calcular impagados de los solicitantes.");
		}
	}
	

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.operaciones.estadisticas.OperacionesEstadisticasService#calcularImpagados(finanmadrid.persistencia.filters.UniqueOperation, finanmadrid.persistencia.pojo.DatosPerNiveles, boolean, java.lang.Long[])
	 */
	@Override
	public Number consultarImpagados(final UniqueOperation operacion, final DatosPerNiveles prescriptor, final boolean incluye, final Long... estatusOperacionId) throws FinanMadridException {
		log.debug("Calculando el saldo del prescriptor...");
		try {
			Number total = 0.0;
			ImpagadosCriteriaFilter impagadosCriteriaFilter = new ImpagadosCriteriaFilter(prescriptor, incluye, estatusOperacionId);
			impagadosCriteriaFilter.setUniqueOperation(operacion);
			Number saldo = (Number) filterService.getUniqueResultByCriteriaFilter(impagadosCriteriaFilter);
			if (saldo != null) {
				total = saldo;
			}
			return total;
		} catch (Exception e) {
			log.error("Error al calcular el saldo del prescriptor",e);
			throw new FinanMadridException(e, "error.general", "Al calcular el saldo del prescriptor.");
		}
	}

	
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
}
