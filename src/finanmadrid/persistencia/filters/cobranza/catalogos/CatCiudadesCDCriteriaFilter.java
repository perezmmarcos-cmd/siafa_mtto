/**
 * 
 */
package finanmadrid.persistencia.filters.cobranza.catalogos;

import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Property;
import org.hibernate.transform.Transformers;

import finanmadrid.comun.dominio.ClaveDescripcion;

/**
 * Regresa una colección de ClaveDescripcion. Filtrando la consulta con los parametros introducidos desde el constructor.
 * 
 * @author AMARROQU
 */
public class CatCiudadesCDCriteriaFilter extends CatCiudadesCriteriaFilter {

	
	public CatCiudadesCDCriteriaFilter(final Long cveEstado) {
		super(cveEstado);
	}
	
	public CatCiudadesCDCriteriaFilter(final Long cveEstado, final boolean incluye, final Long... cveCiudades) {
		super(cveEstado, incluye, cveCiudades);
	}

	@Override
	protected void addProjection(DetachedCriteria dc) {
		dc.setProjection(Projections.projectionList().add(
				Property.forName("cveCiudad").as("clave")).add(
				Property.forName("descripcion").as("descripcion")));
		dc.setResultTransformer(Transformers.aliasToBean(ClaveDescripcion.class));
	}
	
}
