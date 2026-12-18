package finanmadrid.persistencia.filters.cobranza;

import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.Restrictions;

import finanmadrid.persistencia.filters.CriteriaFilter;
import finanmadrid.persistencia.pojo.FmatfTRptCobranza;

/**
 * 
 * @author JEVEGA
 *
 */
public final class RptCobranzaCriteriaFilter extends CriteriaFilter {

	private Long propietario;
	private Long periodo;
	private Integer tipoCartera;
	
	public RptCobranzaCriteriaFilter(Long propietario, Long periodo, Integer tipoCartera) {
		super(FmatfTRptCobranza.class,"rpt");
		this.propietario = propietario;
		this.periodo = periodo;
		this.tipoCartera = tipoCartera;
	}

	@Override
	protected void addProjection(DetachedCriteria dc) {}
	
	@Override
	protected void addRequiredRestrictions(DetachedCriteria dc) {
		dc.createAlias("rpt.Operaciones", "op");
		dc.createAlias("op.VwClientesProspecto", "vw");
		dc.add(Restrictions.eq("rpt.idPropietario", propietario));
		dc.add(Restrictions.eq("rpt.idPeriodo", periodo));
		dc.add(Restrictions.eq("op", tipoCartera));
	}
	
	@Override
	protected void addOptionalRestrictions(DetachedCriteria dc) {
	}
}
