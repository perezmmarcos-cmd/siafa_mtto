package finanmadrid.persistencia.filters.cobranza;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlMalasAplicacionesCobro;

public class ConsultaMalasAplicacionesCobroCobranzaSqlFilter extends SqlFilter {
	
	public ConsultaMalasAplicacionesCobroCobranzaSqlFilter() {
		super();
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlMalasAplicacionesCobro.class);
		
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}

	@Override
	protected void addOptionalParameters(Query query) {
		
				
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {

		stringSqlQuery.append("	select  ");
		
		stringSqlQuery.append("	rownum indicador ");
		stringSqlQuery.append("	,a.id_oper ");
//		stringSqlQuery.append("	,nvl(ccp.cobro_pena,0) + nvl(ccp.cobro_iva_pena,0) cobrado_moratorio ");
//		stringSqlQuery.append("	,nvl(p.Importe,0) + nvl(p.Iva,0) deber_ser_moratorio ");
//		stringSqlQuery.append("	,COBROS.cobrado_x_recibo ");
//		stringSqlQuery.append("	,COBROS.deber_ser_x_recibo ");
//		stringSqlQuery.append("	,nvl(covid_pagado.comision,0) + nvl(covid_pagado.iva_comision,0) covid_cobrado ");
//		stringSqlQuery.append("	,nvl(covid_deber.comision,0)  + nvl(covid_deber.iva_comision,0) covid_deber_ser ");
//		stringSqlQuery.append("	,COBROS.cobrado_x_recibo + (nvl(covid_pagado.comision,0) + nvl(covid_pagado.iva_comision,0)) total_cobrado ");
//		stringSqlQuery.append("	,COBROS.deber_ser_x_recibo + (nvl(covid_deber.comision,0)  + nvl(covid_deber.iva_comision,0)) total_deber_ser ");
		stringSqlQuery.append("	,RECIBO_PENDIENTE.ID_TIPO_APLICACION_COBRO ");
		stringSqlQuery.append("	,RECIBO_PENDIENTE.id_det_cobro ");
		stringSqlQuery.append("	,a.numero_recibo ");
		//stringSqlQuery.append("	,pro.cve_status ");

	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append("	from AMORTIZACIONES a ");
		stringSqlQuery.append("	inner join operaciones o on a.id_oper =o.id_oper ");
		stringSqlQuery.append("	inner join prospecto_operaciones pro on o.id_pros_oper = pro.id_pros_oper ");
		stringSqlQuery.append("	left join(    ");
		stringSqlQuery.append("	Select    ");
		stringSqlQuery.append("	Id_Oper   ");
		stringSqlQuery.append("	, Max(Id_Penalizacion) Id_Penalizacion   ");
		stringSqlQuery.append("	, Aux_1   ");
		stringSqlQuery.append("	, Sum(Importe) Importe   ");
		stringSqlQuery.append("	, Sum(Iva) Iva    ");
		stringSqlQuery.append("	From Penalizaciones Ip    ");
		stringSqlQuery.append("	group by Id_Oper, Aux_1    ");
		stringSqlQuery.append("	) p on p.id_oper = a.id_oper and p.aux_1 = a.numero_recibo    ");
		stringSqlQuery.append("	left join(    ");
		stringSqlQuery.append("	select    ");
		stringSqlQuery.append("	p.id_oper   ");
		stringSqlQuery.append("	, p.id_penalizacion   ");
		stringSqlQuery.append("	, aux_1 numero_recibo   ");
		stringSqlQuery.append("	, sum(cp.importe) cobro_pena   ");
		stringSqlQuery.append("	, sum(cp.iva) cobro_iva_pena    ");
		stringSqlQuery.append("	from    ");
		stringSqlQuery.append("	(    ");
		stringSqlQuery.append("	Select    ");
		stringSqlQuery.append("	Id_Oper   ");
		stringSqlQuery.append("	, Max(Id_Penalizacion) Id_Penalizacion   ");
		stringSqlQuery.append("	, Aux_1, Sum(Importe) Importe   ");
		stringSqlQuery.append("	, Sum(Iva) Iva    ");
		stringSqlQuery.append("	From Penalizaciones Ip    ");
		stringSqlQuery.append("	group by Id_Oper, Aux_1    ");
		stringSqlQuery.append("	) p    ");
		stringSqlQuery.append("	left join cobros_penalizacion cp on cp.id_penalizacion = p.id_penalizacion    ");
		stringSqlQuery.append("	inner join det_cobros dc on dc.id_det_cobro = cp.id_det_cobro and dc.id_tipo_aplicacion_cobro in ( 1, 2, 3, 4, 5, 6, 10, 11, 12   ,0,9,10)    ");
		stringSqlQuery.append("	group by p.id_oper, p.id_penalizacion, aux_1    ");
		stringSqlQuery.append("	)ccp on ccp.id_penalizacion = p.id_penalizacion   ");
		stringSqlQuery.append("	inner join ( ");
		stringSqlQuery.append("	select  ca.id_oper  ");
		stringSqlQuery.append("	,ca.numero_recibo ");
		stringSqlQuery.append("	,round(sum(ca.amortizacion)+sum(ca.interes)+sum(ca.iva),2)  cobrado_x_recibo ");
		stringSqlQuery.append("	,round(amm.amortizacion+amm.extra+amm.interes+amm.iva,2) deber_ser_x_recibo ");
		stringSqlQuery.append("	from det_cobros dc1 ");
		stringSqlQuery.append("	inner join cobros_amortizacion ca on dc1.id_det_cobro = ca.id_det_cobro ");
		stringSqlQuery.append("	inner join AMORTIZACIONES amm on ca.ID_OPER = amm.id_oper and ca.numero_recibo = amm.NUMERO_RECIBO  ");
		stringSqlQuery.append("	where dc1.id_tipo_aplicacion_cobro in (1, 2, 3, 4, 5, 6, 11, 12  ,0,9,10) ");
		stringSqlQuery.append("	and (round(ca.amortizacion,2) >= 0.01 or round(ca.interes,2) >= 0.01 or round(ca.iva,2) >= 0.01) ");
		stringSqlQuery.append("	group by   ca.id_oper  ");
		stringSqlQuery.append("	,ca.numero_recibo ");
		stringSqlQuery.append("	,amm.amortizacion,amm.extra,amm.interes,amm.iva ");
		stringSqlQuery.append("	order by ca.numero_recibo        ");
		stringSqlQuery.append("	)COBROS on a.id_oper = COBROS.id_oper and a.numero_recibo = COBROS.numero_recibo ");
		stringSqlQuery.append("	left join( ");
		stringSqlQuery.append("	select  ");
		stringSqlQuery.append("	am.id_oper ");
		stringSqlQuery.append("	,am.numero_recibo ");
		stringSqlQuery.append("	,det.ID_TIPO_APLICACION_COBRO ");
		stringSqlQuery.append("	,det.id_det_cobro ");
		stringSqlQuery.append("	from amortizaciones am ");
		stringSqlQuery.append("	inner join COBROS_AMORTIZACION coo on am.id_oper = coo.id_oper and am.numero_recibo = coo.numero_recibo ");
		stringSqlQuery.append("	inner join det_cobros det on coo.id_det_cobro = det.id_det_cobro ");
		stringSqlQuery.append("	and det.ID_TIPO_APLICACION_COBRO in (0,9,10) ");
		stringSqlQuery.append("	)RECIBO_PENDIENTE on a.id_oper = RECIBO_PENDIENTE.id_oper and a.numero_recibo = RECIBO_PENDIENTE.numero_recibo ");
		stringSqlQuery.append("	left join(   ");
		stringSqlQuery.append("	select   ");
		stringSqlQuery.append("	inte.id_oper   ");
		stringSqlQuery.append("	,inte.recibo   ");
		stringSqlQuery.append("	,sum(nvl(inte.comision,0)) comision   ");
		stringSqlQuery.append("	,sum(nvl(inte.iva_comision,0))iva_comision   ");
		stringSqlQuery.append("	from fmatf_t_saldo_comision_interes inte  ");
		stringSqlQuery.append("	inner join det_cobros det on inte.id_det_cobro = det.id_det_cobro ");
		stringSqlQuery.append("	where det.id_tipo_aplicacion_cobro in ( 1, 2, 3, 4, 5, 6, 10, 11, 12   ,0,9,10)   ");
		stringSqlQuery.append("	group by inte.id_oper   ");
		stringSqlQuery.append("	,inte.recibo   ");
		stringSqlQuery.append("	order by inte.recibo asc   ");
		stringSqlQuery.append("	)covid_pagado on covid_pagado.id_oper = a.id_oper and covid_pagado.recibo = a.numero_recibo   ");
		stringSqlQuery.append("	left join(    ");
		stringSqlQuery.append("	select    ");
		stringSqlQuery.append("	inte.id_oper    ");
		stringSqlQuery.append("	,inte.recibo    ");
		stringSqlQuery.append("	,sum(nvl(inte.comision,0)) comision    ");
		stringSqlQuery.append("	,sum(nvl(inte.iva_comision,0))iva_comision    ");
		stringSqlQuery.append("	from fmatf_t_bit_comision_interes inte    ");
		stringSqlQuery.append("	group by inte.id_oper    ");
		stringSqlQuery.append("	,inte.recibo    ");
		stringSqlQuery.append("	order by inte.recibo asc    ");
		stringSqlQuery.append("	)covid_deber on covid_deber.id_oper = a.id_oper and covid_deber.recibo = a.numero_recibo    ");
		stringSqlQuery.append("	where (COBROS.cobrado_x_recibo + (nvl(covid_pagado.comision,0) + nvl(covid_pagado.iva_comision,0))) >= ");
		stringSqlQuery.append("	(COBROS.deber_ser_x_recibo + (nvl(covid_deber.comision,0)  + nvl(covid_deber.iva_comision,0)))  ");
		stringSqlQuery.append("	and RECIBO_PENDIENTE.ID_TIPO_APLICACION_COBRO is not null           ");
		stringSqlQuery.append("	order by a.numero_recibo ");

	}

}
