package finanmadrid.dominio.procesos.cobros;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.constantes.ConstantesContable.ModoSaldo;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.dml.Updater;
import finanmadrid.persistencia.dml.saldos.SaldosImpagadosUpdater;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.operaciones.SaldosImpagadosFilter;
import finanmadrid.persistencia.filters.operaciones.SaldosImpagadosFilter.ModeProcess;
import finanmadrid.persistencia.filters.operaciones.estadisticas.SaldosImpagadosSqlFilter;
import finanmadrid.persistencia.pojo.SaldosImpagados;
import finanmadrid.persistencia.pojo.SqlSaldosImpagados;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class SaldosImpagadosManejador extends SiafaManejador implements SaldosImpagadosService {
	private static Log log = LogFactory.getLog(SaldosImpagadosManejador.class);
	
	private FilterService filterService;

	public void ejecutarSaldos(String status, ModoSaldo mode) throws FinanMadridException {
		ejecutarSaldos(status, mode, null);
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.procesos.cobros.SaldosImpagadosService#ejecutarSaldos(java.lang.String, finanmadrid.constantes.ConstantesContable.ModoSaldo, java.lang.Long)
	 */
	@Override
	public void ejecutarSaldos(String status, ModoSaldo mode, Long idOper) throws FinanMadridException {
		try {
			SaldosImpagadosFilter filter = new SaldosImpagadosFilter();
			filter.setPsts(status);
			filter.setMode(mode);
			filter.setProcess(ModeProcess.DELETE);
			filterService.executeBySqlFilter(filter);
			filter.setProcess(ModeProcess.INSERT);
			filterService.executeBySqlFilter(filter);
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Al actualizar saldos impagados");
		}

	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.procesos.cobros.SaldosImpagadosService#consultar(java.lang.Long)
	 */
	@Override
	public SqlSaldosImpagados consultar(final Long idOper) throws FinanMadridException {
		log.debug("Consultar registro de saldos impagados del credito "+idOper);
		try {
			SqlFilter sqlfilter = new SaldosImpagadosSqlFilter(idOper);
			sqlfilter.setUniqueOperation(UniqueOperation.single());
			SqlSaldosImpagados saldosImpagados  = (SqlSaldosImpagados) filterService.getUniqueResultBySqlFilter(sqlfilter);
			return saldosImpagados;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Al consultar saldos impagados");
		}
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.procesos.cobros.SaldosImpagadosService#eliminar(java.lang.Long)
	 */
	@Override
	public void eliminar(final Long idOper) throws FinanMadridException {
		log.debug("Eliminando registro de saldos impagados del credito "+idOper);
		try {
			eliminar(SaldosImpagados.class, "idOper = ?", idOper);
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Al eliminar saldos impagados");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.procesos.cobros.SaldosImpagadosService#guardar(java.lang.Long)
	 */
	@Override
	public void guardar(final SqlSaldosImpagados saldosImpagados) throws FinanMadridException {
		log.debug("Guardando registro de saldos impagados del credito ");
		try {
			if (saldosImpagados != null) {
				Long idOper = (Long) findUniqueByProperty(UniqueOperation.max("idOper"), "idOper", saldosImpagados.getIdOper(), SaldosImpagados.class);
				if (idOper != null) {
					Updater updater = new SaldosImpagadosUpdater(saldosImpagados.getIdOper(), saldosImpagados.getSaldosImpagados(), saldosImpagados.getRecibosImpagados(), saldosImpagados.getNumReciboRia());
					filterService.executeBySqlFilter(updater);
				} else {
					SqlFilter sqlfilter = new SaldosImpagadosSqlFilter(saldosImpagados.getIdOper(), SaldosImpagadosSqlFilter.INSERT);
					filterService.executeBySqlFilter(sqlfilter);
				}
			}
			
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Al actualizar saldos impagados");
		}
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

}
