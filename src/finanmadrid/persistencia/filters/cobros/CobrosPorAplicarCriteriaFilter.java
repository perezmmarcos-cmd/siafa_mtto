package finanmadrid.persistencia.filters.cobros;

import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.Restrictions;

import finanmadrid.persistencia.filters.CriteriaFilter;
import finanmadrid.persistencia.pojo.DetCobros;

/**
 * 
 * @author AMARROQUIN
 *
 */
public final class CobrosPorAplicarCriteriaFilter extends CriteriaFilter {

	private Long[] tipoCobroArray;
	
	public CobrosPorAplicarCriteriaFilter(Long[] tipoCobroArray) {
		super(DetCobros.class,"dc");
		
		this.tipoCobroArray = tipoCobroArray;
	}

	@Override
	protected void addProjection(DetachedCriteria dc) {}
	
	@Override
	protected void addRequiredRestrictions(DetachedCriteria dc) {
		dc.createAlias("dc.cobros", "c");
		dc.add(Restrictions.eq("dc.aplicar", "S"));
		dc.add(Restrictions.isNull("dc.fechaAplicacion"));
		dc.add(Restrictions.in("dc.catTipoAplicacionCobro.idTipoAplicacionCobro", tipoCobroArray));
	}
	
	@Override
	protected void addOptionalRestrictions(DetachedCriteria dc) {
	}
	
	
}
