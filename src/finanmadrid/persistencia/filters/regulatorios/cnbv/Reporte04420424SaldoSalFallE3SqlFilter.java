package finanmadrid.persistencia.filters.regulatorios.cnbv;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SEntE2E3;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SEntIntE3;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SSalFallE3;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SSalLiqE3;


/**
 *
 * @author MCHAVEZ
 * @since 17/03/2025
 *
 */
public class Reporte04420424SaldoSalFallE3SqlFilter extends SqlFilter {
	
	private Long periodo;
	
	public Reporte04420424SaldoSalFallE3SqlFilter(Long periodo) {
		super();
		this.periodo = periodo;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" select CASE WHEN tipo_ca.descripcion = 'CONSUMO' THEN 1 ELSE 2 END id_tipo_cartera,  ");
		stringSqlQuery.append(" round(sum(masc.SUMA_TOTAL_INTERES + masc.SUMA_TOTAL_CAPITAL + masc.total_comision_apertura + masc.total_iva_comision_apertura),0) saldo_salidas ");
		
	    		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" from operaciones o  ");
		stringSqlQuery.append(" inner join FMATF_T_CAT_PROPIETARIO prop on o.ID_PROPIETARIO = prop.ID_PROPIETARIO ");
		stringSqlQuery.append(" inner join fmatf_t_cat_tipos_cartera tipo_ca on o.id_tipo_cartera = tipo_ca.id_tipo_cartera ");
		stringSqlQuery.append(" inner join fmatf_t_fallidos_sub_estatus masc on o.id_oper = masc.id_oper ");
		stringSqlQuery.append(" left join fmatf_cat_sub_estatus catm on masc.id_sub_estatus_actual = catm.id_sub_estatus ");
		stringSqlQuery.append(" left join fmatf_cat_sub_estatus catm_ant on masc.id_sub_estatus_anterior = catm_ant.id_sub_estatus ");
		stringSqlQuery.append(" left join CAT_PERIODOS_CONTABLES peri on masc.id_periodo = peri.id_periodo ");
		stringSqlQuery.append(" where o.id_pros_oper is not null and masc.id_periodo = :periodo and o.id_propietario = 1 and catm_ant.descripcion = 'ETAPA 3' ");
		stringSqlQuery.append(" group by CASE WHEN tipo_ca.descripcion = 'CONSUMO' THEN 1 ELSE 2 END ");
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("periodo", periodo);
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {

	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlReporte420424SSalFallE3.class);
	}

}
