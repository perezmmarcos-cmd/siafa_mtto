/**
 * 
 */
package finanmadrid.dominio.cobros.historico;

import java.util.Date;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.archivos.batch.LoteableService;
import org.fmm.archivos.batch.ProcesadorLote;
import org.fmm.logger.RegistroTiempos;

import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.operaciones.ConsultasOperacionesService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.filters.operaciones.OperacionDatosInicialesSqlFilter;
import finanmadrid.persistencia.pojo.SqlDatosOperacion;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * @author AMARROQUIN
 *
 */
@SuppressWarnings("unchecked")
public class CobrosDetalleBatchManejador extends SiafaManejador implements CobrosDetalleBatchService, LoteableService {
	
	private static Log log = LogFactory.getLog(CobrosDetalleBatchManejador.class);

	private FilterService filterService;
	private CobrosDetalleService cobrosDetalleManejador;
	private ConsultasOperacionesService consultasOperacionesManejador;
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobros.CobrosDetalleBatchService#generarDetalleHistoricoPorLote(java.lang.Long[], java.lang.Long[])
	 */
	@Override
	public void generarDetalleHistoricoPorLote(Long[] idPropietarioArray, Long[] idEstatusArray) throws FinanMadridException {
		log.debug("Procesando generación de detalle...");
		try {
			RegistroTiempos tiempo = new RegistroTiempos("CONSTRUCCION HISTORICA DETALLE COBROS","GUARDAR");
			SqlFilter filter = new OperacionDatosInicialesSqlFilter(idPropietarioArray, idEstatusArray);
			List<SqlDatosOperacion> operacionesList = (List<SqlDatosOperacion>) filterService.findBySqlFilter(filter);
			
			ProcesadorLote.procesar(this, operacionesList);
			tiempo.imprimir();
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general", "Al procesar geracion de detalle en tablas de amortizacion.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobros.CobrosDetalleBatchService#generarDetalleHistoricoLiquidados(java.util.Date, java.util.Date)
	 */
	@Override
	public void generarDetalleHistoricoLiquidados(final Date fechaInicio, final Date fechaFin) throws FinanMadridException {
		log.debug("Procesando generación de detalle...");
		try {
			
			RegistroTiempos tiempo = new RegistroTiempos("CONSTRUCCION HISTORICA DETALLE COBROS LIQUIDADOS","GUARDAR");
			List<SqlDatosOperacion> operacionesList = consultasOperacionesManejador.consultarLiquidados(fechaInicio, fechaFin);
			ProcesadorLote.procesar(this, operacionesList);
			tiempo.imprimir();
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general", "Al procesar geracion de detalle en tablas de amortizacion.");
		}
	}
	
	
	
	@Override
	public void procesarObjecto(Long consecutivo, Object... param) throws FinanMadridException {
		SqlDatosOperacion operacion = (SqlDatosOperacion) param[0];
		cobrosDetalleManejador.guardarDetalleHistoricoDeCobro(operacion.getIdOper());
	}


	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	public void setCobrosDetalleManejador(CobrosDetalleService cobrosDetalleManejador) {
		this.cobrosDetalleManejador = cobrosDetalleManejador;
	}

	public void setConsultasOperacionesManejador(ConsultasOperacionesService consultasOperacionesManejador) {
		this.consultasOperacionesManejador = consultasOperacionesManejador;
	}

}
