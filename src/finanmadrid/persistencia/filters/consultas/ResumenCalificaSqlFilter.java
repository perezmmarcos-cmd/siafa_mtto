package finanmadrid.persistencia.filters.consultas;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlConsultaInfoCarteraConsumo;

/**
 * @since 18/05/2017
 * @version 1.0.0
 * @author MCHAVEZ
 */
public class ResumenCalificaSqlFilter extends SqlFilter {

	private Long idPeriodo;
	private String tipo;
	
	public ResumenCalificaSqlFilter() {
		super();
	}

	public ResumenCalificaSqlFilter(String tipo) {
		super();
		this.tipo = tipo;
	}

	public ResumenCalificaSqlFilter(Long idPeriodo) {
		super();
		this.idPeriodo = idPeriodo;
	}

	public ResumenCalificaSqlFilter(Long idPeriodo, String tipo) {
		super();
		this.idPeriodo = idPeriodo;
		this.tipo = tipo;
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlConsultaInfoCarteraConsumo.class);
		
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("group by cb.id_periodo ");
		stringSqlQuery.append("order by cb.id_periodo ");
		
	}

	@Override
	protected void addOptionalParameters(Query query) {
		if (idPeriodo != null) {
			query.setParameter("idPeriodo", idPeriodo);
		}
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		String aux = "where";
		
		if (idPeriodo != null && tipo != null) {
			stringSqlQuery.append(aux + " cb.id_periodo = :idPeriodo ");
		}else if(tipo != null){
			//stringSqlQuery.append(aux + " identificador = :tipo ");
		}else if(idPeriodo != null){
			stringSqlQuery.append(aux + " cb.id_periodo = :idPeriodo ");
		}
		
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select 'CALIFICA' tipo ");
		stringSqlQuery.append(", 1 as identificador ");
		stringSqlQuery.append(", 'CONSUMO' cartera ");
		stringSqlQuery.append(", cb.id_periodo ");
		stringSqlQuery.append(", count(*) operaciones ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from fmatf_t_califica_buro_consumo cb ");
		
	}

	
	
}
