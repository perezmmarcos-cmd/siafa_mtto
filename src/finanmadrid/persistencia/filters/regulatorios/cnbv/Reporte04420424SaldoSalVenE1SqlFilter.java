package finanmadrid.persistencia.filters.regulatorios.cnbv;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SSalVenE1;


/**
 *
 * @author MCHAVEZ
 * @since 05/08/2025
 *
 */
public class Reporte04420424SaldoSalVenE1SqlFilter extends SqlFilter {
	
	private Long periodo;
	
	public Reporte04420424SaldoSalVenE1SqlFilter(Long periodo) {
		super();
		this.periodo = periodo;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" select op.id_tipo_cartera id_tipo_cartera  ");
		stringSqlQuery.append(" , sum(nvl(c.capital_valor + c.intereses_devengados,0)) saldo_salidas ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" from fmatf_t_calificacion_cartera c  ");
		stringSqlQuery.append(" inner join operaciones op on op.id_oper = c.id_oper ");
		stringSqlQuery.append(" inner join Fmatf_t_Cat_Propietario cp on cp.id_propietario = op.id_propietario ");
		stringSqlQuery.append(" left join fmatf_t_eprc_consumo ep on ep.id_oper = op.id_oper and ep.id_periodo = :periodo - 1 ");
		stringSqlQuery.append(" where c.id_periodo = :periodo - 1 and cp.id_propietario = ( ");
		stringSqlQuery.append(" select max(p.id_propietario) from fmatf_t_cat_propietario p ");
		stringSqlQuery.append(" where p.fecha_venta between ");
		stringSqlQuery.append(" (select vf.fecha_inicio from vw_fecha_periodo_conta vf where vf.ID_PERIODO = :periodo) ");
		stringSqlQuery.append(" and (select vp.Fecha_fin from vw_fecha_periodo_conta vp where vp.ID_PERIODO = :periodo)) ");
		stringSqlQuery.append(" and ep.etapa_actual = 1 ");
		stringSqlQuery.append(" group by op.id_tipo_cartera ");
		stringSqlQuery.append(" order by op.id_tipo_cartera ");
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
		query.addEntity(SqlReporte420424SSalVenE1.class);
	}

}
