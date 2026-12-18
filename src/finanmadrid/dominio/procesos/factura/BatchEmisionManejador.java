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
import finanmadrid.persistencia.filters.HqlFilter;
import finanmadrid.persistencia.filters.proceso.factura.IdFacturaHqlFilter;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * @author MCHAVEZ
 * @version 1.0
 */

public class BatchEmisionManejador extends SiafaManejador implements BatchEmisionService, LoteableService {

	private static Log log = LogFactory.getLog(BatchEmisionManejador.class);
	
	private FilterService filterService;
	private FacturaService facturaManejador;
	private ContabilidadService contabilidadManejador;
	
	@SuppressWarnings("unchecked")
	@Override
	public void generarEmision(Long idUsuario, Long idPropietario) throws FinanMadridException {
		log.debug("Procesando Facturación...");
		
		try{
			RegistroTiempos tiempo = new RegistroTiempos("FACTURACION ","GUARDAR");

			//Obtener periodo actual
			CatPeriodosContables catPeriodosContables = contabilidadManejador.findActivePeriod();
			
			//Obtener lista con facturas
			HqlFilter hqlFilter = new IdFacturaHqlFilter(catPeriodosContables.getIdPeriodo(), idPropietario);
			List<Long> lstIdFacturas = (List<Long>) filterService.findByHqlFilter(hqlFilter);
			
			CatParametros cpe = (CatParametros) findById(SiafaConstantes.EmisionEntity, CatParametros.class);
			CatParametros cpc = (CatParametros) findById(SiafaConstantes.EmisionCountry, CatParametros.class);
			CatParametros cpr = (CatParametros) findById(SiafaConstantes.EmisionRequestor, CatParametros.class);
			CatParametros cpd = (CatParametros) findById(SiafaConstantes.EmisionData2, CatParametros.class);
			CatParametros cpu = (CatParametros) findById(SiafaConstantes.EmisionUserName, CatParametros.class);
			
			ProcesadorLote.procesar(this, lstIdFacturas, cpe.getValor(), cpc.getValor(), cpr.getValor(), cpd.getValor(), cpu.getValor());
			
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
			Long idFactura 		= (Long) param[0];
			String entidad 		= (String) param[1];
			String country 		= (String) param[2];
			String requestor 	= (String) param[3];
			String data2 		= (String) param[4];
			String userName 	= (String) param[5];
			
			facturaManejador.guardarEmision(idFactura, entidad, country, requestor, data2,userName);
			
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
