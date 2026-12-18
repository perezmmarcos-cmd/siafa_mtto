package finanmadrid.dominio.apertura.cotizador;

import java.util.List;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.forms.apertura.cotizador.DatosVehiculoForm;

public interface DatosVehiculoService {
	
	/**
	 * 
	 * @param bean
	 * @throws FinanMadridException
	 */
	public void inserta(DatosVehiculoForm bean) throws FinanMadridException;
	
	
	/**
	 * 
	 * @param ramo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<ClaveDescripcion> mkCboTpVehiculo(long ramo) throws FinanMadridException;
	
}
