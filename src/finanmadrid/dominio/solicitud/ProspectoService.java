package finanmadrid.dominio.solicitud;

import java.sql.SQLException;
import java.util.List;

import finanmadrid.dominio.SiafaService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.Prospecto;

public interface ProspectoService extends SiafaService{

	/**
	 * Regresa un Prospecto, el parametro debe contener como minimo tolos los elementos de ProspectoId no nulos.
	 * 
	 * @param prospectoId
	 * @return
	 * @throws FinanMadridException
	 */
	public Prospecto findUniqueByEntity(final Prospecto prospecto) throws FinanMadridException;
	
	/**
	 * Regresa una lista de Prospecto
	 * 
	 * @param prospecto
	 * @return
	 * @throws SQLException
	 */
	public List<Prospecto> findByEntity(final Prospecto prospecto) throws FinanMadridException;
	
}
