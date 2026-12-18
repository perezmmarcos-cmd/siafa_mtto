/**
 * 
 */
package finanmadrid.dominio.contabilidad.cierre;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.constantes.ConstantesContable.DireccionContable;
import finanmadrid.constantes.ConstantesContable.Transaccion;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.contabilidad.ContabilidadLoteService;
import finanmadrid.dominio.contabilidad.ContabilidadService;
import finanmadrid.dominio.procesos.contables.GuiableOperacion;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.filters.procesos.comisiones.apertura.ComisionAperturaSaneamientoSqlFilter;
import finanmadrid.persistencia.pojo.Contabilidad;
import finanmadrid.persistencia.servicios.FilterService;
import finanmadrid.persistencia.storeProcedure.SPCaller;
import finanmadrid.persistencia.storeProcedure.contabilidad.SaneamientoSPCaller;

/**
 * @author AMARROQUIN
 *
 */
@SuppressWarnings("unchecked")
public class SaneamientoManejador extends SiafaManejador implements SaneamientoService {
	private static Log log = LogFactory.getLog(SaneamientoManejador.class);
	
	private FilterService filterService;
	private ContabilidadLoteService contabilidadLoteManejador;
	private ContabilidadService contabilidadManejador;
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.procesos.cierre.SaneamientoService#ejecutarSaneamientoGeneral()
	 */
	@Override
	public void ejecutarSaneamientoGeneral() throws FinanMadridException {
		log.debug("Ejecutando saneamiento general....");
		try {
			
//			Contabilidad contabilidad = contabilidadManejador.guardarContabilidad();			
//			ejecutarSaneamientoComisionApertura(contabilidad);
//			ejecutarSaneamientoComisionCedida(contabilidad);
			ejecutarSaneamientoCarteraLiquidadosFallidos();
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general", "Al ejecutar saneamiento general");
		}
	}
	
	/**
	 * 
	 * @throws FinanMadridException
	 */
	private void ejecutarSaneamientoCarteraLiquidadosFallidos() throws FinanMadridException {
		log.debug("Ejecutando saneamiento cartera, liquidados y fallidos....");
		try {
			SPCaller spCaller = new SaneamientoSPCaller(0L, 0L);	
			ejecutarSP(spCaller);
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general", "Al ejecutar saneamiento cartera, liquidados y fallidos");
		}
		
	}
	
	/**
	 * 
	 * @param contabilidad
	 * @throws FinanMadridException
	 */
	private void ejecutarSaneamientoComisionApertura(Contabilidad contabilidad) throws FinanMadridException {
		log.debug("Ejecutando saneamiento de comision por apertura....");
		try {
			SqlFilter sqlFilter = new ComisionAperturaSaneamientoSqlFilter();
			List<GuiableOperacion> guiableList = (List<GuiableOperacion>) filterService.findBySqlFilter(sqlFilter);
			contabilidadLoteManejador.generarContabilidad(contabilidad, guiableList, DireccionContable.ORDINARIO, Transaccion.AJUSTE_PROV_COM_APERTURA.getId());
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general", "Al ejecutar saneamiento comision por apertura");
		}
		
	}

	/**
	 * 
	 * @param contabilidad
	 * @throws FinanMadridException
	 */
	private void ejecutarSaneamientoComisionCedida(Contabilidad contabilidad) throws FinanMadridException {
		log.debug("Ejecutando saneamiento de comision por cedida....");
		try {
			SqlFilter sqlFilter = new ComisionAperturaSaneamientoSqlFilter();
			List<GuiableOperacion> guiableList = (List<GuiableOperacion>) filterService.findBySqlFilter(sqlFilter);
			contabilidadLoteManejador.generarContabilidad(contabilidad, guiableList, DireccionContable.ORDINARIO, Transaccion.AJUSTE_PROV_COM_APERTURA.getId());			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general", "Al ejecutar saneamiento comision por cedida");
		}
	}



	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	public void setContabilidadLoteManejador(ContabilidadLoteService contabilidadLoteManejador) {
		this.contabilidadLoteManejador = contabilidadLoteManejador;
	}



	public void setContabilidadManejador(ContabilidadService contabilidadManejador) {
		this.contabilidadManejador = contabilidadManejador;
	}

	
}
