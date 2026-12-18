package finanmadrid.dominio.operaciones;

import java.util.Date;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.Filter.SortDirection;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.autorizaciones.DatosProspectoVehiculoSqlFilter;
import finanmadrid.persistencia.filters.operaciones.OperacionClienteSqlFilter;
import finanmadrid.persistencia.filters.operaciones.OperacionesLiquidadasFilter;
import finanmadrid.persistencia.pojo.SqlDatosOperacion;
import finanmadrid.persistencia.pojo.SqlDatosProspectoVehiculo;
import finanmadrid.persistencia.pojo.SqlOperacionCliente;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * @author amarroquin
 * @version 1.0.0 06-01-2017
 */
@SuppressWarnings("unchecked")
public class ConsultasOperacionesManejador extends SiafaManejador implements ConsultasOperacionesService {
	private static final Log log = LogFactory.getLog(ConsultasOperacionesManejador.class);
	
	
	private FilterService filterService;

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.operaciones.ConsultasOperacionesService#consultarDatosIniciales(java.util.Date, java.util.Date)
	 */
	@Override
	public List<SqlDatosOperacion> consultarDatosIniciales(final Date fechaInicio, final Date fechaFin) throws FinanMadridException {
		log.debug("Consultando contratos liquidados...");
		try {
			SqlFilter filter = new OperacionesLiquidadasFilter(fechaInicio, fechaFin);
			List<SqlDatosOperacion> operacionesList = (List<SqlDatosOperacion>) filterService.findBySqlFilter(filter);
			return operacionesList;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al consultar contratos liquidados.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.operaciones.estadisticas.OperacionesEstadisticasService#consultarLiquidados(java.util.Date, java.util.Date)
	 */
	@Override
	public List<SqlDatosOperacion> consultarLiquidados(final Date fechaInicio, final Date fechaFin) throws FinanMadridException {
		log.debug("Consultando contratos liquidados...");
		try {
			SqlFilter filter = new OperacionesLiquidadasFilter(fechaInicio, fechaFin);
			List<SqlDatosOperacion> operacionesList = (List<SqlDatosOperacion>) filterService.findBySqlFilter(filter);
			return operacionesList;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al consultar contratos liquidados.");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.operaciones.ConsultasOperacionesService#consultarOperacionesDatosCliente(java.lang.String, java.lang.String, java.lang.String, java.lang.String)
	 */
	@Override
	public List<SqlOperacionCliente> consultarOperacionesDatosCliente(String numeroContrato, String nombre, String paterno, String materno) throws FinanMadridException {
		log.debug("Consultando contratos con información basica del cliente...");
		try {
			SqlFilter filter = new OperacionClienteSqlFilter(numeroContrato, nombre, paterno, materno);
			filter.setSort("op.fecha_activacion", SortDirection.ASCENDENTE);
			List<SqlOperacionCliente> operacionesList = (List<SqlOperacionCliente>) filterService.findBySqlFilter(filter);
			return operacionesList;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al consultar contratos con información basica del cliente.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.operaciones.ConsultasOperacionesService#consultarOperacionesDatosCliente(java.lang.Long)
	 */
	@Override
	public SqlOperacionCliente consultarOperacionesDatosCliente(final Long idOper) throws FinanMadridException {
		log.debug("Consultando contratos con información basica del cliente...");
		try {
			SqlFilter filter = new OperacionClienteSqlFilter(idOper);
			filter.setUniqueOperation(UniqueOperation.single());
			SqlOperacionCliente operacionCliente = (SqlOperacionCliente) filterService.getUniqueResultBySqlFilter(filter);
			return operacionCliente;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al consultar contrato con información basica del cliente.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.operaciones.ConsultasOperacionesService#consultarDatosVehiculo(java.lang.Long)
	 */
	@Override
	public SqlDatosProspectoVehiculo consultarDatosVehiculo(final Long idProsOper) throws FinanMadridException {
		log.debug("Consultando datos de vehiculo de solicitud " +idProsOper+ "...");
		try {
			SqlFilter filter = new DatosProspectoVehiculoSqlFilter(idProsOper);
			filter.setUniqueOperation(UniqueOperation.single());
			SqlDatosProspectoVehiculo operacionCliente = (SqlDatosProspectoVehiculo) filterService.getUniqueResultBySqlFilter(filter);
			return operacionCliente;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al consultar datos de vehiculo de solicitud " +idProsOper);
		}
	}
	
	
	public SqlDatosProspectoVehiculo consultarDatosSeguros(final Long idProsOper) throws FinanMadridException {
		log.debug("Consultando datos de vehiculo de solicitud " +idProsOper+ "...");
		try {
			SqlFilter filter = new DatosProspectoVehiculoSqlFilter(idProsOper);
			filter.setUniqueOperation(UniqueOperation.single());
			SqlDatosProspectoVehiculo operacionCliente = (SqlDatosProspectoVehiculo) filterService.getUniqueResultBySqlFilter(filter);
			return operacionCliente;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al consultar datos de vehiculo de solicitud " +idProsOper);
		}
	}
	

	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

}
