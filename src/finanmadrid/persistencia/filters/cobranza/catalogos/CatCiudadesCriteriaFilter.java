/**
 * 
 */
package finanmadrid.persistencia.filters.cobranza.catalogos;

import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.Expression;

import finanmadrid.persistencia.filters.CriteriaFilter;
import finanmadrid.persistencia.pojo.CatCiudades;

/**
 * Regresa una colección de CatCiudades. Filtrando la consulta con los parametros introducidos desde el constructor. 
 * 
 * 
 * @author AMARROQU
 */
public class CatCiudadesCriteriaFilter extends CriteriaFilter {

	private Long cveEstado;
	private boolean incluye;
	private Long[] cveCiudades;
	
	public CatCiudadesCriteriaFilter(final Long cveEstado) {
		setClase(CatCiudades.class);
		this.cveEstado = cveEstado;
	}
	
	public CatCiudadesCriteriaFilter(final Long cveEstado, final boolean incluye, final Long... cveCiudades) {
		setClase(CatCiudades.class);
		this.cveEstado = cveEstado;
		this.incluye = incluye;
		this.cveCiudades = cveCiudades;
	}

	@Override
	protected void addProjection(DetachedCriteria dc) {
	}
	
	@Override
	protected void addOptionalRestrictions(DetachedCriteria dc) {
		if (cveCiudades != null && cveCiudades.length > 0){
			if (incluye){
				dc.add(Expression.in("cveCiudad", cveCiudades));
			} else {
				dc.add(Expression.not(Expression.in("cveCiudad", cveCiudades)));
			}
		}
	}

	@Override
	protected void addRequiredRestrictions(DetachedCriteria dc) {
		dc.add(Expression.eq("catEstados.cveEstado", cveEstado));
	}

}
