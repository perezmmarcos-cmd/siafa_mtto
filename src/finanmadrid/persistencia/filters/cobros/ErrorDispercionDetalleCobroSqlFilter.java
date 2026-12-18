	package finanmadrid.persistencia.filters.cobros;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.amortizacion.SqlRecibo;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class ErrorDispercionDetalleCobroSqlFilter extends SqlFilter {
	
	
	

	public ErrorDispercionDetalleCobroSqlFilter() {
		super();
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("        select a.id_oper, a.numero_recibo ");
		stringSqlQuery.append("        , null fecha_Inicio ");
		stringSqlQuery.append("        , null fecha_Fin ");	
		stringSqlQuery.append("        , null insoluto ");
		stringSqlQuery.append("        , null capital ");
		stringSqlQuery.append("        , null extraordinario ");
		stringSqlQuery.append("        , null interes ");
		stringSqlQuery.append("        , null iva ");
		stringSqlQuery.append("        , null mensualidad ");
		
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append("        From FMATF_T_AMORTIZACIONES_DETALLE A ");
		stringSqlQuery.append("        Inner Join Operaciones Op On A.Id_Oper = Op.Id_Oper  ");
		stringSqlQuery.append("        Inner Join Prospecto_Operaciones po on op.id_pros_oper = po.id_pros_oper and po.cve_status in (7,8,19,20,23,25) ");
		stringSqlQuery.append("        left join ( ");
		stringSqlQuery.append("            select ad.id_oper, ad.numero_recibo, ad.id_accesorio ");
		stringSqlQuery.append("            , sum(ad.capital) capital                   ");
		stringSqlQuery.append("            , sum(ad.interes) interes ");
		stringSqlQuery.append("            , sum(ad.iva) iva  ");
		stringSqlQuery.append("            from FMATF_T_COBRO_AMORTIZA_DETALLE ad                          ");
		stringSqlQuery.append("            group by ad.id_oper, ad.numero_recibo, ad.id_accesorio  ");
		stringSqlQuery.append("        ) Det On A.Id_Oper = Det.Id_Oper And A.Numero_Recibo = Det.Numero_Recibo and A.id_accesorio = Det.id_accesorio ");
		stringSqlQuery.append("        left outer join (  ");
		stringSqlQuery.append("        			SELECT a.id_oper, a.numero_recibo, cobros_a.num_pagos			 ");
		stringSqlQuery.append("        			FROM amortizaciones a ");
		stringSqlQuery.append("              Inner Join Operaciones Op On A.Id_Oper = Op.Id_Oper  ");
		stringSqlQuery.append("              Inner Join Prospecto_Operaciones po on op.id_pros_oper = po.id_pros_oper and po.cve_status in (7,8,19,20,23,25) ");
		stringSqlQuery.append("        			LEFT OUTER JOIN (  ");
		stringSqlQuery.append("                      SELECT ca.id_oper, ca.numero_recibo  ");
		stringSqlQuery.append("                      , count(*) num_pagos ");
		stringSqlQuery.append("                      , SUM(NVL(ca.amortizacion,0) + NVL(ca.interes,0) + NVL(ca.iva,0)) importe   ");
		stringSqlQuery.append("                      FROM cobros_amortizacion ca  ");
		stringSqlQuery.append("                      Inner Join Operaciones Op On cA.Id_Oper = Op.Id_Oper  ");
		stringSqlQuery.append("                      Inner Join Prospecto_Operaciones po on op.id_pros_oper = po.id_pros_oper and po.cve_status in (7,8,19,20,23,25) ");
		stringSqlQuery.append("                      left join det_cobros dc on ca.id_det_cobro = dc.id_det_cobro  ");
		stringSqlQuery.append("                      left join cobros c on dc.id_cobro = c.id_cobro  ");
		stringSqlQuery.append("                      GROUP BY ca.id_oper, ca.numero_recibo  ");
		stringSqlQuery.append("        			) cobros_a ON a.id_oper = cobros_a.id_oper AND a.numero_recibo = cobros_a.numero_recibo ");
		stringSqlQuery.append("              where abs((a.amortizacion + a.extra + a.interes + a.iva) - cobros_a.importe) <= 0 ");
		stringSqlQuery.append("        ) pgdo on a.id_oper = pgdo.id_oper and A.Numero_Recibo = pgdo.Numero_Recibo ");
		
		
	}


	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append("        Where pgdo.id_oper is not null and  ");
		stringSqlQuery.append("        (  (Abs((a.capital + a.extraordinario) - nvl(det.capital,0)) >  0) ");
		stringSqlQuery.append("                Or (Abs(a.interes - nvl(det.interes,0)) > 0) ");
		stringSqlQuery.append("                or (Abs(a.iva - nvl(det.iva,0)) >  0) ");
		stringSqlQuery.append("        ) ");
		
		
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("        group by a.id_oper, a.numero_recibo ");
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlRecibo.class);

	}
	
}
