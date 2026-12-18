/**
 * 
 */
package finanmadrid.dominio.cobros.historico;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.archivos.batch.LoteableService;
import org.fmm.archivos.batch.ProcesadorLote;
import org.fmm.logger.RegistroTiempos;

import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.filters.cobros.ErrorDispercionDetalleCobroSqlFilter;
import finanmadrid.persistencia.pojo.amortizacion.SqlRecibo;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * @author AMARROQUIN
 *
 */
public class CobrosDetalleBatchManejador2 extends SiafaManejador implements CobrosDetalleBatchService2, LoteableService {
	
	private static Log log = LogFactory.getLog(CobrosDetalleBatchManejador2.class);

	private CobrosDetalleService2 cobrosDetalleManejador2;
	private FilterService filterService;
	
	public void generarDetalleHistoricoPorLote(Long[][] recibosArray) throws FinanMadridException {
		log.info("Procesando generación de detalle...");
		try {
			
			List<SqlRecibo> recibosList = new ArrayList<SqlRecibo>(); 
			for (Long[] recibo : recibosArray) {
				SqlRecibo SqlRecibo = new SqlRecibo(recibo[0], recibo[1]); 
				recibosList.add(SqlRecibo);
			}
			
			ProcesadorLote.procesar(this, recibosList);
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general", "Al procesar geracion de detalle en tablas de amortizacion.");
		}
	}
	
	@SuppressWarnings("unchecked")
	public void generarDetalleHistoricoPorLote() throws FinanMadridException {
		log.info("Procesando generación de detalle...");
		try {
			RegistroTiempos tiempo = new RegistroTiempos("CONSTRUCCION HISTORICA DETALLE COBROS","GUARDAR");
			SqlFilter filter = new ErrorDispercionDetalleCobroSqlFilter();
			List<SqlRecibo> recibosList = (List<SqlRecibo>) filterService.findBySqlFilter(filter);
			
			ProcesadorLote.procesar(this, recibosList);
			tiempo.imprimir();
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general", "Al procesar geracion de detalle en tablas de amortizacion.");
		}
	}
	
	
	
	
	@Override
	public void procesarObjecto(Long consecutivo, Object... param) throws FinanMadridException {
		SqlRecibo recibo = (SqlRecibo) param[0];
		
		cobrosDetalleManejador2.eliminarDetalleCobro(recibo.getIdOper(), recibo.getNumeroRecibo());
		cobrosDetalleManejador2.guardarDetalleHistoricoDeCobro(recibo.getIdOper(), recibo.getNumeroRecibo());
	}



	public void setCobrosDetalleManejador2(CobrosDetalleService2 cobrosDetalleManejador2) {
		this.cobrosDetalleManejador2 = cobrosDetalleManejador2;
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
	
}
