package finanmadrid.persistencia.filters.regulatorios.cnbv;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SEntReesE1;


/**
 *
 * @author MCHAVEZ
 * @since 06/06/2025
 *
 */
public class Reporte04420424SaldoEntReesE1SqlFilter extends SqlFilter {
	
	private Long periodo;
	private String fechaIni;
	private String fechaFin;
	
	public Reporte04420424SaldoEntReesE1SqlFilter(Long periodo, String fechaIni, String fechaFin) {
		super();
		this.periodo = periodo;
		this.fechaIni = fechaIni;
		this.fechaFin = fechaFin;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" select 3 id_tipo_cartera, ");
		stringSqlQuery.append(" round(nvl(sum(zz.cartera_total),0),0) + round(nvl(sum(yy.saldo_cartera),0),0) saldo_entradas ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" from operaciones op ");
		stringSqlQuery.append(" left join Fmatf_t_Eprc_Consumo zz on zz.id_oper = op.id_oper and zz.id_periodo = :periodo ");
		stringSqlQuery.append(" left join Fmatf_t_Eprc_Comercial yy on yy.id_oper = op.id_oper and yy.id_periodo = :periodo ");
		stringSqlQuery.append(" inner join fmatf_t_rel_reestructurados rel on rel.id_pros_oper = op.id_pros_oper  ");
		stringSqlQuery.append(" where op.id_propietario = 1  ");
		stringSqlQuery.append(" and rel.fecha between TO_DATE(:fechaIni,'dd/mm/yyyy') and TO_DATE(:fechaFin,'dd/mm/yyyy') ");
		stringSqlQuery.append(" union ");
		stringSqlQuery.append(" select 1 id_tipo_cartera, round(nvl(sum(z.cartera_total),0),0) saldo_entradas ");
		stringSqlQuery.append(" from Fmatf_t_Eprc_Consumo z ");
		stringSqlQuery.append(" inner join operaciones o on o.id_oper = z.id_oper ");
		stringSqlQuery.append(" inner join fmatf_t_rel_reestructurados re on re.id_pros_oper = o.id_pros_oper ");
		stringSqlQuery.append(" where z.id_periodo = :periodo and o.id_propietario = 1  ");
		stringSqlQuery.append(" and re.fecha between TO_DATE(:fechaIni,'dd/mm/yyyy') and TO_DATE(:fechaFin,'dd/mm/yyyy') ");
		stringSqlQuery.append(" union ");
		stringSqlQuery.append(" select 2 id_tipo_cartera, round(nvl(sum(y.saldo_cartera),0),0) saldo_entradas ");
		stringSqlQuery.append(" from Fmatf_t_Eprc_Comercial y ");
		stringSqlQuery.append(" inner join operaciones oo on oo.id_oper = y.id_oper ");
		stringSqlQuery.append(" inner join fmatf_t_rel_reestructurados ree on ree.id_pros_oper = oo.id_pros_oper ");
		stringSqlQuery.append(" where y.id_periodo = :periodo and oo.id_propietario = 1  ");
		stringSqlQuery.append(" and ree.fecha between TO_DATE(:fechaIni,'dd/mm/yyyy') and TO_DATE(:fechaFin,'dd/mm/yyyy') ");
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("periodo", periodo);
		query.setParameter("fechaIni", fechaIni);
		query.setParameter("fechaFin", fechaFin);
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {

	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlReporte420424SEntReesE1.class);
	}

}
