package finanmadrid.persistencia.filters.amortizaciones;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.amortizacion.SqlReciboProvision;

/**
 * 
 * @author amarroqu
 *
 */
public class RecibosAbonautoSqlFilter extends SqlFilter {

	private Long idOper;

	public RecibosAbonautoSqlFilter(Long idOper) {
		super();
		this.idOper = idOper;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("        select am.id_oper, am.numero_recibo, am.fecha_inicio, am.fecha_fin ");
		stringSqlQuery.append("        , am.insoluto ");
		stringSqlQuery.append("        , am.capital  ");
		stringSqlQuery.append("        , am.extraordinario  ");
		stringSqlQuery.append("        , am.interes ");
		stringSqlQuery.append("        , am.iva ");
		stringSqlQuery.append("        , nvl(rmc.monto/ (ci.valor + 1),0) + (-1 * nvl(s.c_53050002,0) / am.total) - sum((-1 * nvl(s.c_53050002,0) / am.total)) over (partition by am.id_oper order by am.numero_recibo asc rows unbounded preceding) pendiente  ");
		stringSqlQuery.append("        , nvl((rmc.monto/ (ci.valor + 1))* ci.valor,0) + (-1 * nvl(s.c_53050002,0) / am.total) * ci.valor - sum((-1 * nvl(s.c_53050002,0) / am.total) * ci.valor) over (partition by am.id_oper order by am.numero_recibo asc rows unbounded preceding) pendiente_iva  ");
		stringSqlQuery.append("        , (-1 * nvl(s.c_53050002,0) / am.total) provision ");
		stringSqlQuery.append("        , (-1 * nvl(s.c_53050002,0) / am.total) * ci.valor  provision_iva ");		
		stringSqlQuery.append("        , null Incremento_Seguro_Auto ");
		stringSqlQuery.append("        , null Incremento_Seguro_vida ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("        from operaciones op ");
		stringSqlQuery.append("        inner join (   ");
		stringSqlQuery.append("              select a.id_oper, a.numero_recibo ");
		stringSqlQuery.append("              , a.fecha_inicio, a.fecha_fin ");
		stringSqlQuery.append("              , a.insoluto ");
		stringSqlQuery.append("              , a.amortizacion capital ");
		stringSqlQuery.append("              , a.extra extraordinario  ");
		stringSqlQuery.append("              , a.interes ");
		stringSqlQuery.append("              , a.iva ");
		stringSqlQuery.append("              , COUNT(*) OVER () total ");
		stringSqlQuery.append("              from amortizaciones a ");
		stringSqlQuery.append("              left join ( ");
		stringSqlQuery.append("                    select ac.id_oper, vf.Fecha_fin       ");
		stringSqlQuery.append("                    from contabilidad co ");
		stringSqlQuery.append("                    inner join asientos_contables ac on ac.id_contabilidad = co.id_contabilidad ");
		stringSqlQuery.append("                    inner join vw_fecha_periodo_conta vf on co.id_periodo = vf.ID_PERIODO       ");
		stringSqlQuery.append("                    where ac.id_cuenta in (53050002,14080200,24030702,14080201)  and ac.id_transaccion in (114,214)  ");
		stringSqlQuery.append("                    and ac.id_oper = :idOper  ");
		stringSqlQuery.append("              ) cm on a.id_oper = cm.id_oper and a.fecha_fin = cm.fecha_fin  ");
		//stringSqlQuery.append("              where cm.id_oper is null and trunc(a.fecha_fin) < to_date('31082009','ddmmrrrr') and a.interes > 0 ");
		stringSqlQuery.append("              where cm.id_oper is null and trunc(a.fecha_fin) < to_date('31122008','ddmmrrrr') ");
		stringSqlQuery.append("              and a.id_oper = :idOper  ");
		stringSqlQuery.append("        ) am on op.id_oper = am.id_oper  ");
		stringSqlQuery.append("        inner join vw_pros_vehiculo_cotizacion vpvc on op.id_pros_oper = vpvc.id_pros_oper  ");
		stringSqlQuery.append("        inner join cotizaciones cot on vpvc.id_cotizacion = cot.id_cotizacion  ");
		stringSqlQuery.append("        left join saldos_iniciales_diciembre s on op.id_oper = s.id_oper ");
		stringSqlQuery.append("        left outer join residencia_movtos_cotizacion rmc on vpvc.id_cotizacion = rmc.id_cotizacion and rmc.id_opcion_accesorio = 4 ");
		stringSqlQuery.append("        left join cat_iva ci on cot.cve_iva = ci.cve_iva		 ");
	}
	

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		
	}

	@Override
	protected void addOptionalParameters(Query query) {
		if (idOper != null) {
			query.setParameter("idOper",idOper);
		}
		 
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlReciboProvision.class);
		
	}

}
