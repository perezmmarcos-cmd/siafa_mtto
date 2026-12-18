package finanmadrid.persistencia.ext.dao;

import java.util.List;

import finanmadrid.persistencia.DAO.CatCiudadesDAO;
import finanmadrid.persistencia.pojo.CatCiudades;
public class CatCiudadesExtDAO extends CatCiudadesDAO 
{
	/**
	 * Busqueda de ciudades por estado
	 * @param edo clave del estado 
	 * @return Coleccion de ciudades
	 */
	public List<CatCiudades> findByEdo(Object edo)
	{
		return findByProperty("catEstados.cveEstado", edo);
	}
	
	
}
