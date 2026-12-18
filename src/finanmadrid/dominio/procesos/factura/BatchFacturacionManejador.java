package finanmadrid.dominio.procesos.factura;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.archivos.batch.LoteableService;
import org.fmm.archivos.batch.ProcesadorLote;
import org.fmm.logger.RegistroTiempos;

import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.contabilidad.ContabilidadService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.filters.proceso.factura.ConsultaIdFacturaSqlFilter;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.SqlFactura;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * @author MCHAVEZ
 * @version 1.0
 */

public class BatchFacturacionManejador extends SiafaManejador implements BatchFacturacionService, LoteableService {

	private static Log log = LogFactory.getLog(BatchFacturacionManejador.class);
	
	private FilterService filterService;
	private FacturaService facturaManejador;
	private ContabilidadService contabilidadManejador;
	
	@SuppressWarnings("unchecked")
	@Override
	public void generarFacturacion(Long idUsuario) throws FinanMadridException {
		log.debug("Procesando Facturación...");
		
		try{
			RegistroTiempos tiempo = new RegistroTiempos("FACTURACION ","GUARDAR");

			//Obtener periodo actual
			CatPeriodosContables catPeriodosContables = contabilidadManejador.findActivePeriod();
			
			//Obtener lista con facturas
			SqlFilter sqlFilter = new ConsultaIdFacturaSqlFilter(catPeriodosContables.getIdPeriodo());
			List<SqlFactura> lstFacturas = (List<SqlFactura>) filterService.findBySqlFilter(sqlFilter);
			
			ProcesadorLote.procesar(this, lstFacturas);
			
			facturaManejador.actualizarProcesoFacturacion(catPeriodosContables.getIdPeriodo(), null, SiafaConstantes.PrevioFacturacionOk);
			
			tiempo.imprimir();
		}catch (Exception e) {
				throw new FinanMadridException(e,"error.general", "Al procesar Facturación.");
		}


	}
	
	/*
	 * (non-Javadoc)
	 * @see org.fmm.archivos.batch.LoteableService#procesarObjecto(java.lang.Long, java.lang.Object[])
	 */
	@Override
	public void procesarObjecto(Long consecutivo, Object... param) throws FinanMadridException {
		try {
			SqlFactura factura = (SqlFactura) param[0];
			
			facturaManejador.generarFacturacion(factura.getIdFactura(),factura.getCat());
			
		} catch (FinanMadridException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Al procesar Facturación ");
		}
		
	}
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	public void setFacturaManejador(FacturaService facturaManejador) {
		this.facturaManejador = facturaManejador;
	}

	public void setContabilidadManejador(ContabilidadService contabilidadManejador) {
		this.contabilidadManejador = contabilidadManejador;
	}

	
}
