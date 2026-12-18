package finanmadrid.persistencia.filters.cobranza.catalogos;

import org.hibernate.Query;

import finanmadrid.comun.dominio.catalogos.StringUtils;
import finanmadrid.persistencia.filters.HqlFilter;
import finanmadrid.persistencia.filters.UniqueOperation;

/**
 * 
 * @author amarroqu
 *
 */
public class EmpresasCobranzaHqlFilter extends HqlFilter {

	private String empresa;
	private Short idCartera;
	
	public EmpresasCobranzaHqlFilter(final String empresa, final Short idCartera){
		this.empresa = empresa;
		this.idCartera = idCartera;
	}
	@Override
	protected void addProjection(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("select ec ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("from EmpresasCartera as ec ");
		if (getUniqueOperation() == null || !UniqueOperation.Operation.COUNT.equals(getUniqueOperation().getOperacion())){
			stringHqlQuery.append("left join fetch ec.relCarteraEmpresas as rce ");
		}else {
			stringHqlQuery.append("left join ec.relCarteraEmpresas as rce ");
		}
	}
	

	@Override
	protected void addOptionalRestrictions(StringBuilder stringHqlQuery) {
		String prefix = "where ";
		if (StringUtils.isNotEmpty(empresa)){
			stringHqlQuery.append(prefix + "lower(ec.nombre) like lower(:empresa) ");
			prefix = "and ";
		} 
		if (idCartera != null){
			stringHqlQuery.append(prefix + "rce.id.cartera.idCartera = :idCartera ");
		}			
	}

	@Override
	protected void addOptionalParameters(Query query) {
		if (StringUtils.isNotEmpty(empresa)){
			 query.setParameter("empresa","%" + empresa + "%");
		 }
		if (idCartera != null){
			 query.setParameter("idCartera",idCartera);
		 }
	}
	
	
	
	

	

}
