package finanmadrid.persistencia.filters.consultas;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.eprc.SqlInfoCarteraComercial;

/**
 * @author MCHAVEZ
 *
 */
public class ResumenEstadosFinancierosSqlFilter extends SqlFilter {

	private Long idPeriodo;
	private String tipo;
	
	public ResumenEstadosFinancierosSqlFilter() {
		super();
	}
	
	public ResumenEstadosFinancierosSqlFilter(Long idPeriodo) {
		super();
		this.idPeriodo = idPeriodo;
	}

	public ResumenEstadosFinancierosSqlFilter(String tipo) {
		super();
		this.tipo = tipo;
	}
	
	public ResumenEstadosFinancierosSqlFilter(Long idPeriodo, String tipo) {
		super();
		this.idPeriodo = idPeriodo;
		this.tipo = tipo;
	}
	
	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.SqlFilter#addProjection(java.lang.StringBuilder)
	 */
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select 'ESTADOS FINANCIEROS' tipo ");
		stringSqlQuery.append(", 3 identificador ");
		stringSqlQuery.append(", 'COMERCIAL' cartera ");
		stringSqlQuery.append(", cb.id_periodo ");
		stringSqlQuery.append(", count(*) operaciones ");
	 
	}

	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.SqlFilter#addRequiredRestrictions(java.lang.StringBuilder)
	 */
	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from fmatf_t_edos_financieros cb ");
	}

	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.SqlFilter#addOptionalRestrictions(java.lang.StringBuilder)
	 */
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		String aux = "where";
		
		if (idPeriodo != null && tipo != null) {
			stringSqlQuery.append(aux + " cb.id_periodo = :idPeriodo ");
		}else if(tipo != null){
			//stringSqlQuery.append(aux + " cb.identificador = :tipo ");
		}else if(idPeriodo != null){
			stringSqlQuery.append(aux + " cb.id_periodo = :idPeriodo ");
		}
		
	}

	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.SqlFilter#addOptionalParameters(org.hibernate.Query)
	 */
	@Override
	protected void addOptionalParameters(Query query) {
		
		if (idPeriodo != null) {
			query.setParameter("idPeriodo", idPeriodo);
		}
//		if(tipo != null){
//			query.setParameter("tipo", tipo);
//		}
	}

	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.SqlFilter#addGrouping(java.lang.StringBuilder)
	 */
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("group by cb.id_periodo ");
		stringSqlQuery.append("order by cb.id_periodo ");
	}

	
	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.SqlFilter#addEntidad(org.hibernate.SQLQuery)
	 */
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlInfoCarteraComercial.class);

	}
	
}
