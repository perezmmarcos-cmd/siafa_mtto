package finanmadrid.dominio.consultas;

import java.util.Date;
import java.util.List;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.VwAutenticaciones;

/**
 * 
 * @author amarroqu
 *
 */
public interface AutenticacionesService {

	/**
	 * 
	 * @param nombre
	 * @param paterno
	 * @param materno
	 * @param nombrePres
	 * @param paternoPres
	 * @param maternoPres
	 * @param fechaIni
	 * @param fechaFin
	 * @return
	 * @throws FinanMadridException
	 */
	public List<VwAutenticaciones> consultaAutenticaciones(String nombre,String paterno, String materno, String nombrePres, String paternoPres, String maternoPres, Date fechaIni, Date fechaFin) throws FinanMadridException;
}
