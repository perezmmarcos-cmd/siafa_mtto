package finanmadrid.persistencia.filters.operadores;

import org.hibernate.Query;

import finanmadrid.persistencia.filters.HqlFilter;
import finanmadrid.persistencia.pojo.CatPagosLocalizador;

public class LocalizadoresHqlFilter extends HqlFilter {

	private CatPagosLocalizador find;
	
	public LocalizadoresHqlFilter(CatPagosLocalizador find) {
		super();
		this.find = find;
		
	}

	@Override
	protected void addProjection(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("select loc ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("from CatPagosLocalizador as loc ");
		
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("where plazoMax = (select min(plazoMax) from CatPagosLocalizador where plazoMax >= :plMax and catProveedores.idProveedor = :idProv) and catProveedores.idProveedor = :idProv ");
		
	}

	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("plMax", find.getPlazoMax());
		query.setParameter("idProv", find.getCatProveedores().getIdProveedor());
		
	}

}
