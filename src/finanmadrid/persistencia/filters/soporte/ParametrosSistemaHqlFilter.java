package finanmadrid.persistencia.filters.soporte;

import org.hibernate.Query;

import finanmadrid.comun.dominio.catalogos.StringUtils;
import finanmadrid.persistencia.filters.HqlFilter;

/**
 * 
 * 
 * @author amarroqu
 * 
 * @since 20180522
 */
public final class ParametrosSistemaHqlFilter extends HqlFilter {
	
	private Long idParametro;
	private String valor;
	private String descripcion;

	public ParametrosSistemaHqlFilter(Long idParametro, String valor, String descripcion) {
		super();
		this.idParametro = idParametro;
		this.valor = valor;
		this.descripcion = descripcion;
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.HqlFilter#addProjection(java.lang.StringBuilder)
	 */
	@Override
	protected void addProjection(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("select cp ");
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.HqlFilter#addRequiredRestrictions(java.lang.StringBuilder)
	 */
	@Override
	protected void addRequiredRestrictions(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("from CatParametros cp ");
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.HqlFilter#addOptionalRestrictions(java.lang.StringBuilder)
	 */
	@Override
	protected void addOptionalRestrictions(StringBuilder stringHqlQuery) {
		
		String aux = "where ";
		if (idParametro != null){
			stringHqlQuery.append(aux + "idParametro = :idParametro ");
			aux = " and ";
		}
		if (StringUtils.isNotEmpty(valor)){
			stringHqlQuery.append(aux + "valor like :valor ");
			aux = " and ";
		}
		if (StringUtils.isNotEmpty(descripcion)){
			stringHqlQuery.append(aux + "descripcion like :descripcion ");
		}
		
		
		stringHqlQuery.append("order by cp.descripcion ");
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.HqlFilter#addOptionalParameters(org.hibernate.Query)
	 */
	@Override
	protected void addOptionalParameters(Query query) {
		if (idParametro != null){
			query.setParameter("idParametro", idParametro);
		}
		if (StringUtils.isNotEmpty(valor)){
			query.setParameter("valor", "%"+valor+"%");
		}
		if (StringUtils.isNotEmpty(descripcion)){
			query.setParameter("descripcion", "%"+descripcion+"%");
		}
		
	}
	
	
}
