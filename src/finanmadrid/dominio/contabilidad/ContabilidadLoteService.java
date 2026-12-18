package finanmadrid.dominio.contabilidad;

import java.util.List;

import finanmadrid.constantes.ConstantesContable.DireccionContable;
import finanmadrid.dominio.procesos.contables.GuiableOperacion;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.Contabilidad;

/**
 * 
 * @author AMARROQUIN
 *
 */
public interface ContabilidadLoteService {

	/**
	 * 
	 * @param guiableList
	 * @param direccionContable
	 * @param transaccionesArray
	 * @throws FinanMadridException
	 */
	public void generarContabilidad(final List<GuiableOperacion> guiableList, final DireccionContable direccionContable, final Long... transaccionesArray) throws FinanMadridException;
	
	/**
	 * 
	 * @param contabilidad
	 * @param guiableList
	 * @param direccionContable
	 * @param transaccionesArray
	 * @throws FinanMadridException
	 */
	public void generarContabilidad(final Contabilidad contabilidad, final List<GuiableOperacion> guiableList, DireccionContable direccionContable, final Long... transaccionesArray) throws FinanMadridException;
	
}
