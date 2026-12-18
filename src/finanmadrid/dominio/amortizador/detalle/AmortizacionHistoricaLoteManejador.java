package finanmadrid.dominio.amortizador.detalle;

import java.util.Date;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.archivos.batch.LoteableService;
import org.fmm.archivos.batch.ProcesadorLote;
import org.fmm.logger.RegistroTiempos;

import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.amortizador.detalle.metodologias.AmortizacionHistoricaService;
import finanmadrid.dominio.operaciones.ConsultasOperacionesService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.filters.operaciones.OperacionDatosInicialesSqlFilter;
import finanmadrid.persistencia.pojo.SqlDatosOperacion;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * 
 * @author AMARROQUIN
 *
 */
@SuppressWarnings("unchecked")
public class AmortizacionHistoricaLoteManejador extends SiafaManejador implements AmortizacionHistoricaLoteService, LoteableService {
	private static Log log = LogFactory.getLog(AmortizacionHistoricaLoteManejador.class);
	
	
	private FilterService filterService;
	private AmortizacionHistoricaService amortizacionHistoricaManejador;  
	private ConsultasOperacionesService consultasOperacionesManejador;
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.amortizador.BatchAmortizacionDetalleService#generarDetalleHistoricoLote(java.util.Date, java.lang.Long[], java.lang.Long[])
	 */
	@Override
	public void generarDetalleHistorico(Long[] idPropietarioArray, Long[] idEstatusArray) throws FinanMadridException {
		log.debug("Procesando generación de detalle...");
		try {
			RegistroTiempos tiempo = new RegistroTiempos("CONSTRUCCION HISTORICA DETALLE TABLAS","GUARDAR");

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
	 * @see finanmadrid.dominio.amortizador.detalle.AmortizacionHistoricaLoteService#generarDetalleHistoricoLiquidados(java.util.Date, java.util.Date, java.util.Date)
	 */
	@Override
	public void generarDetalleHistoricoLiquidados(final Date fechaInicio, final Date fechaFin) throws FinanMadridException {
		log.debug("Procesando generación de detalle...");
		try {
			
			RegistroTiempos tiempo = new RegistroTiempos("CONSTRUCCION HISTORICA DETALLE TABLAS  LIQUIDADOS","GUARDAR");
			List<SqlDatosOperacion> operacionesList = consultasOperacionesManejador.consultarLiquidados(fechaInicio, fechaFin);
			ProcesadorLote.procesar(this, operacionesList);
			
			tiempo.imprimir();
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general", "Al procesar geracion de detalle en tablas de amortizacion.");
		}
	}
	
	
	
	
	/*
	 * (non-Javadoc)
	 * @see org.fmm.archivos.batch.LoteService#procesarObjecto(java.lang.Object)
	 */
	@Override
	public void procesarObjecto(Long consecutivo, Object... param) throws FinanMadridException {
		SqlDatosOperacion operacion = (SqlDatosOperacion) param[0];
		amortizacionHistoricaManejador.guardarDetalleTablaAmortizacion(operacion);
	}
	
	
	public void setAmortizacionHistoricaManejador(AmortizacionHistoricaService amortizacionHistoricaManejador) {
		this.amortizacionHistoricaManejador = amortizacionHistoricaManejador;
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	public void setConsultasOperacionesManejador(ConsultasOperacionesService consultasOperacionesManejador) {
		this.consultasOperacionesManejador = consultasOperacionesManejador;
	}
	
}
