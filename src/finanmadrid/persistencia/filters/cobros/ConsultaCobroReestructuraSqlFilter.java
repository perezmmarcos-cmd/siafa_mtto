	package finanmadrid.persistencia.filters.cobros;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.cobros.SqlReestructuraCobro;

public class ConsultaCobroReestructuraSqlFilter extends SqlFilter {
	
	private String signo;
	private Long idOper;
	
	
	public ConsultaCobroReestructuraSqlFilter(String signo,Long idOper) {
		super();
		this.signo = signo;
		this.idOper = idOper;

	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {

		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" a.amortizacion, a.extra, a.interes, a.iva, a.numero_recibo,a.fecha_inicio, ");
		stringSqlQuery.append(" COBRO.amortizacion_cobrado, COBRO.interes_cobrado, COBRO.iva_cobrado ");
		stringSqlQuery.append(" ,a.id_oper ");
		stringSqlQuery.append(" , (a.amortizacion+a.extra+a.interes+a.iva+nvl(COVID_DEBER.comision,0)+nvl(COVID_DEBER.iva_comision,0)) total_amortiza ");
		stringSqlQuery.append(" , (COBRO.amortizacion_cobrado+COBRO.interes_cobrado+COBRO.iva_cobrado +NVL(COVID_PAGADO.comision,0) + NVL(COVID_PAGADO.iva_comision,0) ) total_cobro ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append(" from amortizaciones a ");
		stringSqlQuery.append(" left join( ");
		stringSqlQuery.append(" select sum(nvl(co.amortizacion,0)) amortizacion_cobrado, sum(nvl(co.interes,0))interes_cobrado, sum(nvl(co.iva,0))iva_cobrado,a.id_oper, a.numero_recibo ");
		stringSqlQuery.append(" from amortizaciones a ");
		stringSqlQuery.append(" left join cobros_amortizacion co on a.id_oper = co.id_oper and a.numero_recibo = co.numero_recibo ");
		stringSqlQuery.append(" where a.id_oper = "+idOper+" ");
		stringSqlQuery.append(" group by a.id_oper, a.numero_recibo ");
		stringSqlQuery.append(" order by a.numero_recibo asc ");
		stringSqlQuery.append(" )COBRO on a.id_oper = COBRO.id_oper and a.numero_recibo = COBRO.numero_recibo ");
		
		
		stringSqlQuery.append("	left join( ");
		stringSqlQuery.append("	select sum(aa.comision)comision,sum(aa.iva_comision)iva_comision, aa.id_oper, aa.recibo  ");
		stringSqlQuery.append("	from fmatf_t_saldo_comision_interes aa ");
		stringSqlQuery.append("	group by aa.id_oper, aa.recibo ");
		stringSqlQuery.append("	)COVID_PAGADO on a.id_oper = COVID_PAGADO.id_oper and a.numero_recibo = COVID_PAGADO.recibo ");
		stringSqlQuery.append("	left join(   ");
		stringSqlQuery.append("	select    ");
		stringSqlQuery.append("	bit.recibo   ");
		stringSqlQuery.append("	,bit.comision   ");
		stringSqlQuery.append("	,bit.iva_comision   ");
		stringSqlQuery.append("	,bit.ID_OPER   ");
		stringSqlQuery.append("	from fmatf_t_bit_comision_interes bit   ");
		stringSqlQuery.append("	)COVID_DEBER on a.id_oper = COVID_DEBER.id_oper and a.numero_recibo = COVID_DEBER.recibo ");
		
		stringSqlQuery.append(" where a.id_oper = "+idOper+" ");
		stringSqlQuery.append(" and trunc(a.fecha_fin)+1  "+signo+" =   trunc(sysdate) ");
		
		stringSqlQuery.append("  and ((a.amortizacion+a.extra+a.interes+a.iva+nvl(COVID_DEBER.comision,0)+nvl(COVID_DEBER.iva_comision,0))  -  ");
				stringSqlQuery.append(" 	     (COBRO.amortizacion_cobrado+COBRO.interes_cobrado+COBRO.iva_cobrado+NVL(COVID_PAGADO.comision,0) + NVL(COVID_PAGADO.iva_comision,0)) > (1))  ");
		
		//stringSqlQuery.append(" and ((a.amortizacion+a.extra+a.interes+a.iva)  -  (COBRO.amortizacion_cobrado+COBRO.interes_cobrado+COBRO.iva_cobrado) > (1)) ");
		stringSqlQuery.append(" order by a.numero_recibo asc ");
		
	}


	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {

	}
	
	@Override
	protected void addOptionalParameters(Query query) {
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {

	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlReestructuraCobro.class);

	}
	
}
