package finanmadrid.persistencia.autorizaciones;

import java.sql.SQLException;
import java.util.List;

import org.hibernate.HibernateException;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.Prospecto;

/**
 * 
 * @author amarroqu
 */
public interface ProspectoDAO {

	/**
	 * Regresa un Prospecto, el parametro debe contener como minimo tolos los elementos de Prospecto no nulos.
	 * 
	 * @param prospecto
	 * @return
	 * @throws FinanMadridException
	 */
	public Prospecto findUniqueByEntity(Prospecto pros) throws HibernateException, SQLException ;
	
	/**
	 * Regresa una lista de Prospecto
	 * 
	 * @param prospecto
	 * @return
	 * @throws HibernateException
	 * @throws SQLException
	 */
	public List<Prospecto> findBy(final Prospecto prospecto) throws HibernateException, SQLException;  

}
