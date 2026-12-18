package finanmadrid.persistencia.filters.procesos.comisiones.cedida;

import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.Expression;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.persistencia.filters.CriteriaFilter;
import finanmadrid.persistencia.pojo.RelComisionistaOperaciones;

/**
 * 
 * 
 * @author amarroqu
 *
 */
public class ComisionistasCriteriaFilter extends CriteriaFilter {

	private Long idOper;
	private String activo;
	
	public ComisionistasCriteriaFilter(Long idOper) {
		super(RelComisionistaOperaciones.class);
		this.idOper = idOper;
	}
	

	public ComisionistasCriteriaFilter(Long idOper, String activo) {
		super(RelComisionistaOperaciones.class);
		this.idOper = idOper;
		this.activo = activo;
	}



	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.CriteriaFilter#addProjection(org.hibernate.criterion.DetachedCriteria)
	 */
	@Override
	protected void addProjection(DetachedCriteria dc) {
	}

	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.CriteriaFilter#addRequiredRestrictions(org.hibernate.criterion.DetachedCriteria)
	 */
	@Override
	protected void addRequiredRestrictions(DetachedCriteria dc) {
	}
	
	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.CriteriaFilter#addOptionalRestrictions(org.hibernate.criterion.DetachedCriteria)
	 */
	@Override
	protected void addOptionalRestrictions(DetachedCriteria dc) {
		if (idOper != null){
			dc.add(Expression.eq("id.operaciones.idOper", idOper));
		}
		if (Parser.isCad(activo)){
			dc.add(Expression.eq("activo", activo));
		}
			

	}

}
