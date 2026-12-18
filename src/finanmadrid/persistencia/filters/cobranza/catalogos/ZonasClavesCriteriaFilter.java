/**
 * 
 */
package finanmadrid.persistencia.filters.cobranza.catalogos;

import java.util.List;

import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.Expression;
import org.hibernate.criterion.Projections;

import finanmadrid.persistencia.filters.CriteriaFilter;
import finanmadrid.persistencia.pojo.EmpresaCarteraZona;

/**
 * 
 * 
 * @author AMARROQU
 */
public class ZonasClavesCriteriaFilter extends CriteriaFilter {

	private Integer idEmpresasCartera;
	private Short idCartera;
	private List<Long> cvesZonas;
	
	public ZonasClavesCriteriaFilter(final Integer idEmpresasCartera, final  Short idCartera) {
		setClase(EmpresaCarteraZona.class);
		this.idEmpresasCartera = idEmpresasCartera;
		this.idCartera = idCartera;
	}
	
	public ZonasClavesCriteriaFilter(final Integer idEmpresasCartera, final  Short idCartera, final List<Long> cvesZonas) {
		setClase(EmpresaCarteraZona.class);
		this.idEmpresasCartera = idEmpresasCartera;
		this.idCartera = idCartera;
		this.cvesZonas = cvesZonas;
	}

	@Override
	protected void addProjection(DetachedCriteria dc) {
		dc.setProjection(Projections.property("id.catEstados.cveEstado"));
	}
	
	@Override
	protected void addOptionalRestrictions(DetachedCriteria dc) {
		if (cvesZonas != null && !cvesZonas.isEmpty()) {
			dc.add(Expression.in("id.catEstados.cveEstado", cvesZonas));
		}
	}

	@Override
	protected void addRequiredRestrictions(DetachedCriteria dc) {
		dc.add(Expression.eq("id.empresasCartera.idEmpresaCartera", idEmpresasCartera));
		dc.add(Expression.eq("id.cartera.idCartera", idCartera));
	}

}
