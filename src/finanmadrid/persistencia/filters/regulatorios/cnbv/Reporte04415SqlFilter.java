package finanmadrid.persistencia.filters.regulatorios.cnbv;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlReporte0415;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class Reporte04415SqlFilter extends SqlFilter {
	
	private Long periodo;
	private boolean totales;
	private boolean detalle;

	public Reporte04415SqlFilter(Long periodo, boolean totales, boolean detalle) {
		super();
		this.periodo = periodo;
		this.totales = totales;
		this.detalle = detalle;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select r.id_tipo_cartera, r.id_estatus_cartera ");
		
		if (detalle) {
			stringSqlQuery.append(", r.dia ");
			stringSqlQuery.append(", nvl(r.cartera,0) cartera ");
//			stringSqlQuery.append(", nvl(r.prov_interes,0) intereses ");
			stringSqlQuery.append(", nvl(r.prov_interes,0) + nvl(r.moratorios,0) + nvl(r.interes_quita,0) intereses ");
//			stringSqlQuery.append(", nvl(r.com_provision,0) + nvl(r.com_provision_iva,0) comisiones ");
			stringSqlQuery.append(", nvl(r.com_provision,0) comisiones ");
			stringSqlQuery.append(", nvl(r.sldo_cartera,0) sldo_promedio ");
		} else {
			stringSqlQuery.append(", trunc(sysdate) dia ");
			stringSqlQuery.append(", 0 cartera ");
			stringSqlQuery.append(", ROUND(avg(nvl(r.sldo_cartera,0))) sldo_promedio ");
//			stringSqlQuery.append(", ROUND(sum(nvl(r.prov_interes,0))) intereses ");
			stringSqlQuery.append(", ROUND(sum(nvl(r.prov_interes,0) + nvl(r.moratorios,0) + nvl(r.interes_quita,0)) ) intereses ");
//			stringSqlQuery.append(", ROUND(sum(nvl(r.com_provision,0) + nvl(r.com_provision_iva,0))) comisiones ");
			stringSqlQuery.append(", ROUND(sum(nvl(r.com_provision,0))) comisiones ");
		}
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from ( ");
		if (totales) {
			stringSqlQuery.append("      select u.id_tipo_cartera, 3 id_estatus_cartera, u.dia ");
		} else {
			stringSqlQuery.append("      select u.id_tipo_cartera, u.id_estatus_cartera, u.dia ");
		}
		
		stringSqlQuery.append("      , nvl(c.cartera,0) cartera ");
		stringSqlQuery.append("      , nvl(c.prov_interes,0) prov_interes ");
		stringSqlQuery.append("      , nvl(c.moratorios,0) moratorios ");
		stringSqlQuery.append("      , nvl(c.interes_quita,0) interes_quita ");
		stringSqlQuery.append("      , nvl(c.com_provision,0) com_provision ");
		stringSqlQuery.append("      , nvl(c.com_provision_iva,0) com_provision_iva ");
		stringSqlQuery.append("      , sum(nvl(c.cartera,0)) over (partition by u.id_tipo_cartera, u.id_estatus_cartera order by u.dia asc rows unbounded preceding) sldo_cartera ");
		stringSqlQuery.append("      from ( ");
		stringSqlQuery.append("            select t.id_tipo_cartera, t.id_estatus_cartera,m.dia ");
		stringSqlQuery.append("            from  ( ");
		stringSqlQuery.append("                select trunc(fe.ultimo_dia) - level +1 dia ");
		stringSqlQuery.append("                from ( ");
		stringSqlQuery.append("                    select  min(c.fecha_contable) primer_dia, max(c.fecha_contable) ultimo_dia ");
		stringSqlQuery.append("                    from contabilidad c  ");
		stringSqlQuery.append("                    inner join asientos_contables ac on c.id_contabilidad = ac.id_contabilidad ");
		stringSqlQuery.append("                ) fe ");
		stringSqlQuery.append("                connect by level <= (fe.ultimo_dia - to_date('01012015','ddmmrrrr')) + 1 ");
		stringSqlQuery.append("       ) m , ( ");
		
		if (totales) {
			stringSqlQuery.append("                    select ctc.id_tipo_cartera, 3 id_estatus_cartera ");
			stringSqlQuery.append("                    from fmatf_t_cat_tipos_cartera ctc ");			
		} else {
			stringSqlQuery.append("                    select ctc.id_tipo_cartera, cec.id_estatus_cartera ");
			stringSqlQuery.append("                    from fmatf_t_cat_tipos_cartera ctc, fmatf_t_cat_estatus_cartera cec ");
		}
		
		
		stringSqlQuery.append("             ) t ");
		stringSqlQuery.append("      ) u  ");
		stringSqlQuery.append("      left join ( ");
		stringSqlQuery.append("            select cnt.id_tipo_cartera ");
		if (!totales) {
			stringSqlQuery.append("                  , cnt.id_estatus_cartera ");
		} 
		stringSqlQuery.append("                  , cnt.fecha_contable ");
		stringSqlQuery.append("                  , sum(nvl(cnt.cartera,0)) cartera ");
		stringSqlQuery.append("                  , sum(nvl(cnt.capital,0)) capital ");
		stringSqlQuery.append("                  , sum(nvl(cnt.interes,0)) interes ");
		stringSqlQuery.append("                  , sum(nvl(cnt.comision,0)) comision ");
		stringSqlQuery.append("                  , sum(nvl(cnt.prov_interes,0)) prov_interes ");
		stringSqlQuery.append("                  , sum(nvl(cnt.com_provision,0)) com_provision ");
		stringSqlQuery.append("                  , sum(nvl(cnt.com_provision_iva,0)) com_provision_iva ");
		stringSqlQuery.append("                  , sum(nvl(cnt.moratorios,0)) moratorios ");
		stringSqlQuery.append("                  , sum(nvl(cnt.interes_quita,0)) interes_quita ");
		stringSqlQuery.append("            from ( ");
		stringSqlQuery.append("                  select co.id_periodo, op.id_tipo_cartera, op.id_estatus_cartera, op.id_oper, trunc(co.fecha_contable) fecha_contable ");
		stringSqlQuery.append("                  , sum(nvl(case when ac.id_cuenta in (13120200,13533200,13120100,13530300,13190500,13720200,13190800,13720100) then case ac.naturaleza when 'C' then -ac.importe else ac.importe  end else 0 end,0)) cartera ");
		stringSqlQuery.append("                  , sum(nvl(case when ac.id_cuenta in (13120200,13533200,13120100,13530300) then case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe  end else 0 end,0)) capital ");
		stringSqlQuery.append("                  , sum(nvl(case when ac.id_cuenta in (13190500,13720200,13190800,13720100) then case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe  end else 0 end,0)) interes ");
		
		stringSqlQuery.append("                  , sum(nvl(case when ac.id_cuenta in (14080200,14080201) then case when ac.naturaleza = 'D' then ac.importe else ac.importe * -1 end else 0 end,0))  comision ");
		stringSqlQuery.append("                  , sum(nvl(case when ac.id_cuenta in (51400000) and ct.id_proceso in (2,6) and op.id_propietario = :propietario and co.id_periodo = :periodo then case ac.naturaleza when 'C' then ac.importe else -ac.importe  end else 0 end,0)) prov_interes   ");
		stringSqlQuery.append("                  , sum(nvl(case when ac.id_cuenta in (53050002) and ac.id_transaccion in (114,214) and op.id_propietario = :propietario and co.id_periodo = :periodo then case when ac.naturaleza = 'D' then -1 * ac.importe else ac.importe end else 0 end,0)) com_provision ");
		stringSqlQuery.append("                  , sum(nvl(case when ac.id_cuenta in (24030702) and ac.id_transaccion in (114,214) and op.id_propietario = :propietario and co.id_periodo = :periodo then case when ac.naturaleza = 'D' then -1 * ac.importe else ac.importe end else 0 end,0)) com_provision_iva ");
		stringSqlQuery.append("                  , sum(nvl(case when ac.id_cuenta in (51420000,51460000) and ac.id_transaccion in (211,230) and op.id_propietario = :propietario and co.id_periodo = :periodo then case when ac.naturaleza = 'D' then -1 * ac.importe else ac.importe end else 0 end,0)) moratorios ");
		stringSqlQuery.append(" 				 , sum(nvl(case when ac.id_cuenta in (13190500,13720200,13190800,13720100) and ac.id_transaccion = 257  then case when ac.naturaleza = 'D' then ac.importe else -ac.importe end else 0 end,0)) interes_quita ");
		stringSqlQuery.append("                  from contabilidad co  ");
		stringSqlQuery.append("                  inner join asientos_contables ac on co.id_contabilidad = ac.id_contabilidad            ");
		stringSqlQuery.append("                  inner join cat_transacciones ct on ac.id_transaccion = ct.id_transaccion  ");
		stringSqlQuery.append("                  inner join operaciones op on ac.id_oper = op.id_oper and op.fecha_activacion > to_date('01012015','ddmmrrrr') ");
		stringSqlQuery.append("                  inner join fmatf_t_cat_propietario cp on op.id_propietario = cp.id_propietario  ");
		stringSqlQuery.append("                  where ac.id_cuenta in (13120200,13533200,13120100,13530300,13190500,13720200,13190800,13720100,51400000,51420000,51460000,14080200,14080201,53050002,24030702)   ");
		stringSqlQuery.append("                  and trunc(co.fecha_contable) < nvl(cp.fecha_venta,sysdate) ");
		stringSqlQuery.append("                  group by co.id_periodo, op.id_tipo_cartera, op.id_estatus_cartera, op.id_oper, trunc(co.fecha_contable) ");
		stringSqlQuery.append("                  union all ");
		stringSqlQuery.append("                  select max(vfpc.ID_PERIODO), op.id_tipo_cartera, op.id_estatus_cartera, op.id_oper, nvl(cp.fecha_venta,sysdate) fecha_contable ");
		stringSqlQuery.append("                  , sum(nvl(case when op.id_propietario > 1 and ac.id_cuenta in (13120200,13533200,13120100,13530300,13190500,13720200,13190800,13720100) then case ac.naturaleza when 'C' then ac.importe else ac.importe * -1 end else 0 end,0)) cartera ");
		stringSqlQuery.append("                  , sum(nvl(case when op.id_propietario > 1 and ac.id_cuenta in (13120200,13533200,13120100,13530300) then case ac.naturaleza when 'C' then ac.importe else ac.importe * -1 end else 0 end,0)) capital ");
		stringSqlQuery.append("                  , sum(nvl(case when op.id_propietario > 1 and ac.id_cuenta in (13190500,13720200,13190800,13720100) then case ac.naturaleza when 'C' then ac.importe else ac.importe * -1 end else 0 end,0)) interes ");
		stringSqlQuery.append("                  , sum(nvl(case when op.id_propietario > 1 and ac.id_cuenta in (14080200,14080201) then case when ac.naturaleza = 'D' then ac.importe * -1 else ac.importe end else 0 end,0))  comision ");
		stringSqlQuery.append("                  , 0 prov_interes ");
		stringSqlQuery.append("                  , 0 com_provision ");
		stringSqlQuery.append("                  , 0 com_provision_iva ");
		stringSqlQuery.append("                  , 0 moratorios ");
		stringSqlQuery.append("                  , 0 interes_quita ");
		stringSqlQuery.append("                  from contabilidad co ");
		stringSqlQuery.append("                  inner join asientos_contables ac on co.id_contabilidad = ac.id_contabilidad ");
		stringSqlQuery.append("                  inner join operaciones op on ac.id_oper = op.id_oper and op.fecha_activacion > to_date('01012015','ddmmrrrr')  ");
		stringSqlQuery.append("                  inner join cat_transacciones ct on ac.id_transaccion = ct.id_transaccion  ");		
		stringSqlQuery.append("                  inner join fmatf_t_cat_propietario cp on op.id_propietario = cp.id_propietario  ");
		stringSqlQuery.append("                  inner join vw_fecha_periodo_conta vfpc on cp.fecha_venta between vfpc.Fecha_inicio and vfpc.Fecha_fin ");
		stringSqlQuery.append("                  where ac.id_cuenta in (13120200,13533200,13120100,13530300,13190500,13720200,13190800,13720100,51400000,14080200,14080201,53050002,24030702)   ");
		stringSqlQuery.append("                  and trunc(co.fecha_contable) < nvl(cp.fecha_venta,sysdate) ");
		stringSqlQuery.append("                  group by op.id_tipo_cartera, op.id_estatus_cartera, op.id_oper, cp.fecha_venta ");
		stringSqlQuery.append("            ) cnt ");
		stringSqlQuery.append("            where cnt.id_periodo <= :periodo ");
		
		stringSqlQuery.append("            group by cnt.id_tipo_cartera ");
		if (!totales) {
			stringSqlQuery.append("            , cnt.id_estatus_cartera");
		}
		stringSqlQuery.append("                , cnt.fecha_contable  ");
		
		
		stringSqlQuery.append("      ) c on u.id_tipo_cartera = c.id_tipo_cartera   ");
		if (!totales) {
			stringSqlQuery.append("       and  u.id_estatus_cartera = c.id_estatus_cartera ");
		}
		stringSqlQuery.append("      	  and  u.dia = c.fecha_contable  ");
		
		
		stringSqlQuery.append(") r ");
		stringSqlQuery.append("left join ( ");
		stringSqlQuery.append("    select  c.id_periodo, min(trunc(c.fecha_contable)) primer_dia, max(trunc(c.fecha_contable)) ultimo_dia ");
		stringSqlQuery.append("    from contabilidad c  ");
		stringSqlQuery.append("    inner join asientos_contables ac on c.id_contabilidad = ac.id_contabilidad ");
		stringSqlQuery.append("    group by c.id_periodo ");
		stringSqlQuery.append(") fe on fe.id_periodo = :periodo ");
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("where r.dia between fe.primer_dia and ultimo_dia ");
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("periodo", periodo);		
		query.setParameter("propietario", Propietario.FINANMADRID.getId());
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		if (!detalle) {
			stringSqlQuery.append("group by r.id_tipo_cartera, r.id_estatus_cartera ");
		}
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlReporte0415.class);
	}

}
