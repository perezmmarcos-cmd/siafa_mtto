/**
 * 
 */
package finanmadrid.persistencia.filters.cobranza.catalogos;

import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.Expression;
import org.hibernate.criterion.MatchMode;

import finanmadrid.comun.dominio.catalogos.StringUtils;
import finanmadrid.persistencia.filters.CriteriaFilter;
import finanmadrid.persistencia.pojo.Cartera;

/**
 * Regresa una colección de CatCiudades. Filtrando la consulta con los parametros introducidos desde el constructor. 
 * 
 * 
 * @author AMARROQU
 */
public class CarterasCobranzaCriteriaFilter extends CriteriaFilter {

	private Long tipoCartera;
	private String descripcion;
	
	
	public CarterasCobranzaCriteriaFilter(final Long tipoCartera, final String descripcion) {
		setClase(Cartera.class);
		this.tipoCartera = tipoCartera;
		this.descripcion = descripcion;
	}

	@Override
	protected void addProjection(DetachedCriteria dc) {
	}
	
	@Override
	protected void addOptionalRestrictions(DetachedCriteria dc) {
		if (tipoCartera != null && tipoCartera > 0){
			dc.add(Expression.eq("catCartera.idTipoCartera", tipoCartera));
		}
		if (StringUtils.isNotEmpty(descripcion)){
			dc.add(Expression.ilike("descripcion", descripcion, MatchMode.ANYWHERE));
		}
	}

	@Override
	protected void addRequiredRestrictions(DetachedCriteria dc) {
	}

}
