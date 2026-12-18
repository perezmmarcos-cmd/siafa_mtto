package finanmadrid.persistencia.DAO;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.Expression;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Property;
import org.hibernate.transform.AliasToBeanResultTransformer;
import org.hibernate.transform.Transformers;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.exceptions.FinanMadridException;

/**
 * 
 * @author amarroqu
 */
@SuppressWarnings("unchecked")
public class CatalogosDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory.getLog(CatalogosDAO.class);

	
	public List<?> findCatalog(final Class<?> catalogo) throws FinanMadridException {
		log.debug("Obteniendo catalogo: " + catalogo.getName());
		DetachedCriteria dc = DetachedCriteria.forClass(catalogo);
		return dc.getExecutableCriteria(getSession()).list();
	}
	
	
	public List<?> findCatalog(Class<?> catalogo, Order order) throws FinanMadridException {	
		DetachedCriteria dc = DetachedCriteria.forClass(catalogo);		
		dc.addOrder(order);
		return dc.getExecutableCriteria(getSession()).list();
	}
	
	
	public List<?> findCatalog(final Class<?> catalogo, final Boolean incluye, final String nombreCampo, final Long... param) throws FinanMadridException {
		DetachedCriteria dc = DetachedCriteria.forClass(catalogo);
		if (incluye) {
			dc.add(Expression.in(nombreCampo, param));
		} else {
			dc.add(Expression.not(Expression.in(nombreCampo, param)));
		}
		return dc.getExecutableCriteria(getSession()).list();
	}
	
	
	public List<?> findCatalog(Class<?> catalogo, Order order, Boolean incluye, String nombreCampo, Long... param) throws FinanMadridException {
		DetachedCriteria dc = DetachedCriteria.forClass(catalogo);
		if (incluye) {
			dc.add(Expression.in(nombreCampo, param));
		} else {
			dc.add(Expression.not(Expression.in(nombreCampo, param)));
		}
		dc.addOrder(order);
		return dc.getExecutableCriteria(getSession()).list();
	}

	public Object findUniqueFromCatalog(final Class<?> catalogo, final Long id) throws FinanMadridException {
		return getSession().get(catalogo, id);
	}
	
	
	public List<ClaveDescripcion> getCatalogoComoClaveDescripcion(final Class<?> catalogo, final String campoClave, final String campoDescripcion) throws FinanMadridException {
		DetachedCriteria dc = DetachedCriteria.forClass(catalogo);				
		dc.setProjection( Projections.projectionList()
				.add(Projections.property(campoClave).as("clave"))
				.add(Projections.property(campoDescripcion).as("descripcion"))
				);
		dc.setResultTransformer(new AliasToBeanResultTransformer(ClaveDescripcion.class));
		return (List<ClaveDescripcion>) dc.getExecutableCriteria(getSession()).list();
	}

	
	public List<NombreValor> getCatalogoComoNombreValor(Class<?> catalogo, String campoClave, String campoDescripcion, Order order) throws FinanMadridException {
		DetachedCriteria dc = DetachedCriteria.forClass(catalogo);				
		dc.setProjection( Projections.projectionList()
				.add( Property.forName(campoClave).as(NombreValor.VALOR) )
				.add( Property.forName(campoDescripcion).as(NombreValor.NOMBRE) )
				);
		dc.setResultTransformer(Transformers.aliasToBean(NombreValor.class));
		dc.addOrder(order);
		return (List<NombreValor>) dc.getExecutableCriteria(getSession()).list();
	}
	
	
	public List<NombreValor> getCatalogoComoNombreValor(Class<?> catalogo, String campoClave, String campoDescripcion, Boolean incluye, String nombreCampo, Long... param) throws FinanMadridException {
		DetachedCriteria dc = DetachedCriteria.forClass(catalogo);				
		if (incluye) {
			dc.add(Expression.in(nombreCampo, param));
		} else {
			dc.add(Expression.not(Expression.in(nombreCampo, param)));
		}		
		dc.setProjection( Projections.projectionList()
				.add( Property.forName(campoClave).as(NombreValor.VALOR))
				.add( Property.forName(campoDescripcion).as(NombreValor.NOMBRE))
				);
		dc.setResultTransformer(Transformers.aliasToBean(NombreValor.class));
		return (List<NombreValor>) dc.getExecutableCriteria(getSession()).list();
	}

	
	public List<NombreValor> getCatalogoComoNombreValor(Class<?> catalogo, String campoClave, String campoDescripcion, Order order, Boolean incluye, String nombreCampo, Long... param) throws FinanMadridException {
		DetachedCriteria dc = DetachedCriteria.forClass(catalogo);				
		if (incluye) {
			dc.add(Expression.in(nombreCampo, param));
		} else {
			dc.add(Expression.not(Expression.in(nombreCampo, param)));
		}		
		dc.setProjection( Projections.projectionList()
				.add( Property.forName(campoClave).as(NombreValor.VALOR))
				.add( Property.forName(campoDescripcion).as(NombreValor.NOMBRE))
				);
		dc.setResultTransformer(Transformers.aliasToBean(NombreValor.class));
		dc.addOrder(order);
		return (List<NombreValor>) dc.getExecutableCriteria(getSession()).list();
	}
}