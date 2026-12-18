package finanmadrid.persistencia.filters.operadores;

import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.Expression;

import finanmadrid.persistencia.filters.CriteriaFilter;
import finanmadrid.persistencia.pojo.RelUsuarioNivel;

public class RelDatosUsuariosCriteriaFilter extends CriteriaFilter {

	private RelUsuarioNivel run;
		
	public RelDatosUsuariosCriteriaFilter(RelUsuarioNivel run){
		setClase(RelUsuarioNivel.class);
		this.run = run;
	}
	
	@Override
	protected void addOptionalRestrictions(DetachedCriteria dc) {
		if (run.getCatUsuarios() != null)
			dc.add(Expression.eq("catUsuarios", run.getCatUsuarios()));
		if (run.getDatosPerNiveles() != null)
			dc.add(Expression.eq("datosPerNiveles", run.getDatosPerNiveles()));
		
	}

	@Override
	protected void addProjection(DetachedCriteria dc) {
		
	}

	@Override
	protected void addRequiredRestrictions(DetachedCriteria dc) {
		
	}

}
