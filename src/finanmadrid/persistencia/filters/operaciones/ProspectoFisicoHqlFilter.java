package finanmadrid.persistencia.filters.operaciones;

import org.hibernate.Query;

import finanmadrid.persistencia.filters.HqlFilter;

public class ProspectoFisicoHqlFilter extends HqlFilter{
	private Long idProsFisico;
	
	public ProspectoFisicoHqlFilter() {
	}
	
	public ProspectoFisicoHqlFilter(Long idProsFisico) {
		this.idProsFisico = idProsFisico;
	}

	@Override
	protected void addProjection(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("select caf ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("from ProspectosFisicos as caf ");
	}
	
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("where idProsFisico = :idProsFisico ");
		stringHqlQuery.append("order by caf.idProsFisico ");
	}

	
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("idProsFisico", getIdProsFisico());
		
	}

	public Long getIdProsFisico() {
		return idProsFisico;
	}

	public void setIdProsFisico(Long idProsFisico) {
		this.idProsFisico = idProsFisico;
	}
	
	
}
