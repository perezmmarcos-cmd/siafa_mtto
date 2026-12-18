package finanmadrid.persistencia.filters.seguros;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlSeguros;

/**
 * Regresa Monto de Seguros de vida y auto Financiados y No financiados
 * 
 * @author AMARROQUIN
 *
 */
public class ConsultaSegurosPorCotizacionSqlFilter extends SqlFilter{

	private Long idCotizacion;
	
	public ConsultaSegurosPorCotizacionSqlFilter(Long idCotizacion){
		super();
		this.idCotizacion = idCotizacion;
	}
	
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select rmc.id_cotizacion id ");
		stringSqlQuery.append(", sum(decode(rmc.id_forma_liquidacion, 1,rmc.monto,0))  monto_financiado ");
		stringSqlQuery.append(", null id_tipo_poliza ");
		stringSqlQuery.append(", sum(decode(rmc.id_forma_liquidacion, 2,decode(rmc.id_opcion_accesorio, 3, rmc.monto, 0),0))   ");
		stringSqlQuery.append("+ sum(decode(rmc.id_forma_liquidacion, 2,decode(rmc.id_opcion_accesorio, 8, rmc.monto, 0),0)) Seguro_Auto_no_financiado ");
		stringSqlQuery.append(", sum(decode(rmc.id_forma_liquidacion, 1,decode(rmc.id_opcion_accesorio, 3, rmc.monto, 0),0))   ");
		stringSqlQuery.append("+ sum(decode(rmc.id_forma_liquidacion, 1,decode(rmc.id_opcion_accesorio, 8, rmc.monto, 0),0)) Seguro_Auto_Financiado ");
		stringSqlQuery.append(", sum(decode(rmc.id_forma_liquidacion, 2,decode(rmc.id_opcion_accesorio, 2, rmc.monto, 0),0)) Seguro_Vida_no_financiado ");
		stringSqlQuery.append(", sum(decode(rmc.id_forma_liquidacion, 1,decode(rmc.id_opcion_accesorio, 2, rmc.monto, 0),0)) Seguro_Vida_Financiado ");
		stringSqlQuery.append(", null mensualidades ");
		
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from residencia_movtos_cotizacion rmc ");
		stringSqlQuery.append("where rmc.id_cotizacion = :idCotizacion ");
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		
	}

	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("idCotizacion", idCotizacion);
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("group by rmc.id_cotizacion ");
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlSeguros.class);
		
	}

}
