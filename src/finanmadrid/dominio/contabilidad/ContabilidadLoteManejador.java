/**
 * 
 */
package finanmadrid.dominio.contabilidad;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.archivos.batch.LoteableService;
import org.fmm.archivos.batch.ProcesadorLote;

import finanmadrid.constantes.ConstantesContable.DireccionContable;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.procesos.contables.GuiableOperacion;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.contabilidad.GuiaContableFilter;
import finanmadrid.persistencia.pojo.CatGuias;
import finanmadrid.persistencia.pojo.Contabilidad;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * @author AMARROQUIN
 *
 */
@SuppressWarnings("unchecked")
public class ContabilidadLoteManejador extends SiafaManejador implements ContabilidadLoteService, LoteableService {
	private static Log log = LogFactory.getLog(ContabilidadLoteManejador.class);
	
	private FilterService filterService;
	private ContabilidadService contabilidadManejador;
	
	

	/* (non-Javadoc)
	 * @see finanmadrid.dominio.contabilidad.ContabilidadLoteService#ejecutarGeneradorContabilidad(java.util.List, finanmadrid.constantes.ConstantesContable.DireccionContable, java.lang.Long[])
	 */
	@Override
	public void generarContabilidad(List<GuiableOperacion> guiableList, DireccionContable direccionContable, Long... transaccionesArray) throws FinanMadridException {
		log.debug("Generando contabilidad...");
		try {
			if (!guiableList.isEmpty()) {
				Contabilidad contabilidad = contabilidadManejador.guardarContabilidad();
				generarContabilidad(contabilidad, guiableList, direccionContable, transaccionesArray);
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Error al generar contabilidad");
		}
	}

	/* (non-Javadoc)
	 * @see finanmadrid.dominio.contabilidad.ContabilidadLoteService#ejecutarGeneradorContabilidad(finanmadrid.persistencia.pojo.Contabilidad, java.util.List, finanmadrid.constantes.ConstantesContable.DireccionContable, java.lang.Long[])
	 */
	@Override
	public void generarContabilidad(Contabilidad contabilidad, List<GuiableOperacion> guiableList, DireccionContable direccionContable, Long... transaccionesArray) throws FinanMadridException {
		log.debug("Generando contabilidad...");
		try {
			if (!guiableList.isEmpty()) {
				GuiableOperacion guiable = guiableList.get(0);
				List<CatGuias> guiasList = (List<CatGuias>) filterService.findByCriteriaFilter(new GuiaContableFilter(guiable, transaccionesArray));
				ProcesadorLote.procesar(this, guiableList, contabilidad, direccionContable, guiasList);
			}			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Error al generar contabilidad");
		}
	}
	
	/* (non-Javadoc)
	 * @see org.fmm.archivos.batch.LoteableService#procesarObjecto(java.lang.Object[])
	 */
	@Override
	public void procesarObjecto(Long consecutivo, Object... param) throws FinanMadridException {
		
		GuiableOperacion guiableOperacion = (GuiableOperacion) param[0];
		Contabilidad contabilidad = (Contabilidad) param[1];
		DireccionContable direccionContable = (DireccionContable) param[2];
		List<CatGuias> guiasList = (List<CatGuias>) param[3];
		contabilidadManejador.ejecutarGeneradorContabilidad(contabilidad, guiableOperacion, direccionContable, guiasList);
	}

	public void setContabilidadManejador(ContabilidadService contabilidadManejador) {
		this.contabilidadManejador = contabilidadManejador;
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

}
