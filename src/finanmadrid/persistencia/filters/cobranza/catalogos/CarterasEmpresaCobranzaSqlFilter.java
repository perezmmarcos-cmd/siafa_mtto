package finanmadrid.persistencia.filters.cobranza.catalogos;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlCartera;

/**
 * 
 * @author amarroqu
 */
public class CarterasEmpresaCobranzaSqlFilter extends SqlFilter {

	private Integer idEmpresaCartera;
	
	public CarterasEmpresaCobranzaSqlFilter(final Integer idEmpresaCartera) {
		this.idEmpresaCartera = idEmpresaCartera;		
	}
	
	@Override
	protected void addProjection(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("select ec.id_empresa_cartera ,  c.id_cartera ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringHqlQuery) {
	    stringHqlQuery.append("from cartera c ");
	    stringHqlQuery.append("left outer join rel_cartera_empresa rce on c.id_cartera  = rce.id_cartera "); 
	    stringHqlQuery.append("left outer join EMPRESAS_CARTERA ec  on rce.id_empresa_cartera = ec.id_empresa_cartera "); 
	}
	

	@Override
	protected void addOptionalRestrictions(StringBuilder stringHqlQuery) {
		String prefix = "where ";
		if (idEmpresaCartera != null){
			stringHqlQuery.append(prefix + "ec.id_empresa_cartera = :idEmpresaCartera ");
		}			
	}

	@Override
	protected void addOptionalParameters(Query query) {
		if (idEmpresaCartera != null){
			 query.setParameter("idEmpresaCartera",idEmpresaCartera);
		 }
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlCartera.class);
		
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {}
	
}
