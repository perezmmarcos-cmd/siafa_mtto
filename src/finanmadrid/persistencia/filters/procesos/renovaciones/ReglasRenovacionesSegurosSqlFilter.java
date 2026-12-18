package finanmadrid.persistencia.filters.procesos.renovaciones;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlReglasRenovacionesSeguros;

public class ReglasRenovacionesSegurosSqlFilter extends SqlFilter {
	private Long idOper;
	
	
	public ReglasRenovacionesSegurosSqlFilter(Long idOper) {
		super();
		this.idOper = idOper;
	}

	
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		 stringSqlQuery.append("select si.id_oper   ");
//		 stringSqlQuery.append(", (sum(si.amortiza) + sum(si.pena)) - (sum(si.cobro_amortiza) + sum(si.cobro_pena)) saldo   ");
		 stringSqlQuery.append(", count(si.numero_recibo) numero_recibo   ");
//		 stringSqlQuery.append(", min(si.numero_recibo) ria    ");
//		 stringSqlQuery.append(", min(si.fecha_fin) fecha_fin   ");
	}
	
	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		 stringSqlQuery.append("from ( ");
		 stringSqlQuery.append("        select a.id_oper   ");
		 stringSqlQuery.append("        , a.numero_recibo   ");
		 stringSqlQuery.append("        , a.amortizacion + a.extra + a.interes + a.iva amortiza   ");
		 stringSqlQuery.append("        , nvl(cobro_amortizacion,0) + nvl(cobro_interes,0) + nvl(cobro_iva,0) cobro_amortiza   ");
		 stringSqlQuery.append("        , nvl(p.importe,0) + nvl(p.iva,0) pena, nvl(cobro_pena,0) + nvl(cobro_iva_pena,0) cobro_pena   ");
		 stringSqlQuery.append("        , a.fecha_fin     ");
		 stringSqlQuery.append("        from amortizaciones a    ");
		 stringSqlQuery.append("        inner join operaciones o on a.id_oper = o.id_oper    ");
		 stringSqlQuery.append("        inner join prospecto_operaciones po on o.id_pros_oper = po.id_pros_oper     ");
		 stringSqlQuery.append("        left join (    ");
		 stringSqlQuery.append("              select ca.id_oper, ca.numero_recibo   ");
		 stringSqlQuery.append("              , sum(ca.amortizacion) cobro_amortizacion   ");
		 stringSqlQuery.append("              , sum(ca.interes) cobro_interes   ");
		 stringSqlQuery.append("              , sum(ca.iva) cobro_iva    ");
		 stringSqlQuery.append("              from cobros_amortizacion ca    ");
		 stringSqlQuery.append("              inner join amortizaciones a on ca.id_oper = a.id_oper and ca.numero_recibo = a.numero_recibo    ");
		 stringSqlQuery.append("              inner join det_cobros dc ON ca.id_det_cobro = dc.id_det_cobro and dc.id_tipo_aplicacion_cobro in ( 1, 2, 3, 4, 5, 6, 10, 11, 12)    ");
		 stringSqlQuery.append("              group by ca.id_oper, ca.numero_recibo    ");
		 stringSqlQuery.append("        ) cca on cca.id_oper = a.id_oper and cca.numero_recibo = a.numero_recibo    ");
		 stringSqlQuery.append("        left join penalizaciones p on p.id_oper = a.id_oper and p.aux_1 = a.numero_recibo    ");
		 stringSqlQuery.append("        left join (    ");
		 stringSqlQuery.append("              select p.id_oper, aux_1 numero_recibo     ");
		 stringSqlQuery.append("              , max(p.id_penalizacion) id_penalizacion           ");
		 stringSqlQuery.append("              , sum(cp.importe) cobro_pena   ");
		 stringSqlQuery.append("              , sum(cp.iva) cobro_iva_pena    ");
		 stringSqlQuery.append("              from penalizaciones p    ");
		 stringSqlQuery.append("              left join cobros_penalizacion cp on cp.id_penalizacion = p.id_penalizacion    ");
		 stringSqlQuery.append("              inner join det_cobros dc on dc.id_det_cobro = cp.id_det_cobro and dc.id_tipo_aplicacion_cobro in ( 1, 2, 3, 4, 5, 6, 10, 11, 12)    ");
		 stringSqlQuery.append("              group by p.id_oper, aux_1    ");
		 stringSqlQuery.append("        )ccp on ccp.id_penalizacion = p.id_penalizacion    ");
		 stringSqlQuery.append("        where round(a.amortizacion + a.extra + a.interes + a.iva,2) > round(nvl(cobro_amortizacion,0) + nvl(cobro_interes,0) + nvl(cobro_iva,0),2) ");
		 stringSqlQuery.append("        and fecha_fin + 1 < sysdate    ");
		 stringSqlQuery.append(") si     ");
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("where si.id_oper = :idOper   ");
		 
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("idOper", idOper);
	}		



	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("group by si.id_oper ");
	}


	@Override
	protected void addEntidad(SQLQuery query) {
			query.addEntity(SqlReglasRenovacionesSeguros.class);
	}
	
}
