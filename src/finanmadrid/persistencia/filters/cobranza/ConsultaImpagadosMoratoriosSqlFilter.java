package finanmadrid.persistencia.filters.cobranza;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlPendientes;

public class ConsultaImpagadosMoratoriosSqlFilter extends SqlFilter {
	private Long idOper;
	
	public ConsultaImpagadosMoratoriosSqlFilter(Long idOper) {
		this.idOper = idOper;
	}
	
	public ConsultaImpagadosMoratoriosSqlFilter() {
	
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlPendientes.class);
		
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

		stringSqlQuery.append("	  select  ");
		stringSqlQuery.append("	  a.id_oper oid_oper , a.id_oper ");
		stringSqlQuery.append("	, a.numero_recibo ");
		stringSqlQuery.append("	, nvl(cca.cobro_amortizacion,0) cobro_amortiza ");
		stringSqlQuery.append("	, nvl(cca.cobro_interes,0) cobro_amortiza_interes ");
		stringSqlQuery.append("	, nvl(cca.cobro_iva,0) cobro_amortiza_iva ");
		stringSqlQuery.append("	, p.id_penalizacion ");
		stringSqlQuery.append("	, nvl(ccp.cobro_pena,0) cobro_pena ");
		stringSqlQuery.append("	, nvl(ccp.cobro_iva_pena,0) cobro_pena_iva  ");
		stringSqlQuery.append("	, nvl(covid.comision,0) comision_cobro ");
		stringSqlQuery.append("	, nvl(covid.iva_comision,0) iva_comision_cobro ");
		
		stringSqlQuery.append("	 , nvl(covid_deber.comision,0) comision_deber ");
		stringSqlQuery.append("	 , nvl(covid_deber.iva_comision,0) iva_comision_deber ");
		stringSqlQuery.append("	 , nvl(tabla_total.mensualidad,0) mensualidad_nominal ");
		stringSqlQuery.append("	 , nvl(tabla_total.mensualidad,0) + nvl(covid_deber.comision,0) + nvl(covid_deber.iva_comision,0)  mensualidad_nominal_covid ");
		stringSqlQuery.append("	 , nvl(p.Importe,0) + nvl(p.Iva,0) penalizacion_deber ");
		stringSqlQuery.append("	 , nvl(ccp.cobro_pena,0) + nvl(ccp.cobro_iva_pena,0) penalizacion_cobrado ");
		
		stringSqlQuery.append("	  ,tabla_total.pendiente_nominal ");
		stringSqlQuery.append("	  ,(nvl(covid_deber.comision,0) + nvl(covid_deber.iva_comision,0) ) - ( nvl(covid.comision,0) + nvl(covid.iva_comision,0) ) pendiente_covid ");
		stringSqlQuery.append("	  ,(nvl(p.Importe,0) + nvl(p.Iva,0)) - (nvl(cobro_pena,0) + nvl(cobro_iva_pena,0)) pendiente_penalizacion ");
		stringSqlQuery.append("	  ,(nvl(tabla_total.pendiente_nominal,0))+((nvl(covid_deber.comision,0) + nvl(covid_deber.iva_comision,0) ) - ( nvl(covid.comision,0) + nvl(covid.iva_comision,0) ))+(( nvl(p.Importe,0) + nvl(p.Iva,0)) - (nvl(ccp.cobro_pena,0) + nvl(ccp.cobro_iva_pena,0)))   pendiente_total ");


	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {


		stringSqlQuery.append("	from amortizaciones a  ");
		stringSqlQuery.append("	inner join operaciones o on a.id_oper = o.id_oper  ");
		stringSqlQuery.append("	inner join prospecto_operaciones po on o.id_pros_oper = po.id_pros_oper   ");
		stringSqlQuery.append("	left join  ");
		stringSqlQuery.append("	(  ");
		stringSqlQuery.append("	select ca.id_oper, ca.numero_recibo, sum(ca.amortizacion) cobro_amortizacion, sum(ca.interes) cobro_interes, sum(ca.iva) cobro_iva  ");
		stringSqlQuery.append("	from cobros_amortizacion ca  ");
		stringSqlQuery.append("	inner join amortizaciones a on ca.id_oper = a.id_oper and ca.numero_recibo = a.numero_recibo  ");
		stringSqlQuery.append("	inner join det_cobros dc ON ca.id_det_cobro = dc.id_det_cobro and dc.id_tipo_aplicacion_cobro in ( 1, 2, 3, 4, 5, 6, 10, 11, 12)  ");
		stringSqlQuery.append("	group by ca.id_oper, ca.numero_recibo  ");
		stringSqlQuery.append("	)cca on cca.id_oper = a.id_oper and cca.numero_recibo = a.numero_recibo  ");
		
		stringSqlQuery.append("	left join  ");
		stringSqlQuery.append("	(  ");
		stringSqlQuery.append("	Select  ");
		stringSqlQuery.append("	Id_Oper ");
		stringSqlQuery.append("	, Max(Id_Penalizacion) Id_Penalizacion ");
		stringSqlQuery.append("	, Aux_1 ");
		stringSqlQuery.append("	, Sum(Importe) Importe ");
		stringSqlQuery.append("	, Sum(Iva) Iva  ");
		stringSqlQuery.append("	From Penalizaciones Ip  ");
		stringSqlQuery.append("	group by Id_Oper, Aux_1  ");
		stringSqlQuery.append("	) p on p.id_oper = a.id_oper and p.aux_1 = a.numero_recibo  ");
		
		stringSqlQuery.append("	left join  ");
		stringSqlQuery.append("	(  ");
		stringSqlQuery.append("	select  ");
		stringSqlQuery.append("	p.id_oper ");
		stringSqlQuery.append("	, p.id_penalizacion ");
		stringSqlQuery.append("	, aux_1 numero_recibo ");
		stringSqlQuery.append("	, sum(cp.importe) cobro_pena ");
		stringSqlQuery.append("	, sum(cp.iva) cobro_iva_pena  ");
		stringSqlQuery.append("	from  ");
		stringSqlQuery.append("	(  ");
		stringSqlQuery.append("	Select  ");
		stringSqlQuery.append("	Id_Oper ");
		stringSqlQuery.append("	, Max(Id_Penalizacion) Id_Penalizacion ");
		stringSqlQuery.append("	, Aux_1, Sum(Importe) Importe ");
		stringSqlQuery.append("	, Sum(Iva) Iva  ");
		stringSqlQuery.append("	From Penalizaciones Ip  ");
		stringSqlQuery.append("	group by Id_Oper, Aux_1  ");
		stringSqlQuery.append("	) p  ");
		stringSqlQuery.append("	left join cobros_penalizacion cp on cp.id_penalizacion = p.id_penalizacion  ");
		stringSqlQuery.append("	inner join det_cobros dc on dc.id_det_cobro = cp.id_det_cobro and dc.id_tipo_aplicacion_cobro in ( 1, 2, 3, 4, 5, 6, 10, 11, 12)  ");
		stringSqlQuery.append("	group by p.id_oper, p.id_penalizacion, aux_1  ");
		stringSqlQuery.append("	)ccp on ccp.id_penalizacion = p.id_penalizacion  ");
		
		stringSqlQuery.append("	left join( ");
		stringSqlQuery.append("	select ");
		stringSqlQuery.append("	inte.id_oper ");
		stringSqlQuery.append("	,inte.recibo ");
		stringSqlQuery.append("	,sum(nvl(inte.comision,0)) comision ");
		stringSqlQuery.append("	,sum(nvl(inte.iva_comision,0))iva_comision ");
		stringSqlQuery.append("	from fmatf_t_saldo_comision_interes inte ");
		stringSqlQuery.append("	group by inte.id_oper ");
		stringSqlQuery.append("	,inte.recibo ");
		stringSqlQuery.append("	order by inte.recibo asc ");
		stringSqlQuery.append("	)covid on covid.id_oper = a.id_oper and covid.recibo = a.numero_recibo ");
		
		stringSqlQuery.append("	left join(  ");
		stringSqlQuery.append("	select  ");
		stringSqlQuery.append("	inte.id_oper  ");
		stringSqlQuery.append("	,inte.recibo  ");
		stringSqlQuery.append("	,sum(nvl(inte.comision,0)) comision  ");
		stringSqlQuery.append("	,sum(nvl(inte.iva_comision,0))iva_comision  ");
		stringSqlQuery.append("	from fmatf_t_bit_comision_interes inte  ");
		stringSqlQuery.append("	group by inte.id_oper  ");
		stringSqlQuery.append("	,inte.recibo  ");
		stringSqlQuery.append("	order by inte.recibo asc  ");
		stringSqlQuery.append("	)covid_deber on covid_deber.id_oper = a.id_oper and covid_deber.recibo = a.numero_recibo  ");
		
		stringSqlQuery.append("	left join ( ");
		stringSqlQuery.append("	select  ");
		stringSqlQuery.append("	 dd.id_oper ");
		stringSqlQuery.append("	 ,dd.numero_recibo  ");
		stringSqlQuery.append("	 ,nvl(mensualidad,0) mensualidad ");
		stringSqlQuery.append("	 ,nvl(dd.pago_nominal,0) pago_nominal ");
		stringSqlQuery.append("	 ,(nvl(mensualidad,0)) - (nvl(dd.pago_nominal,0)) pendiente_nominal ");
		stringSqlQuery.append("	from VW_TABLA_AMORTIZA dd ");
		stringSqlQuery.append("	)tabla_total on tabla_total.id_oper = a.id_oper and tabla_total.numero_recibo = a.numero_recibo ");
	
		stringSqlQuery.append("	where ( a.amortizacion + a.extra + a.interes + a.iva ) - ( nvl(cca.cobro_amortizacion,0) + nvl(cca.cobro_interes,0) + nvl(cca.cobro_iva,0) ) > 0.1 ");
		stringSqlQuery.append("	and fecha_fin + 1 < sysdate  ");
		stringSqlQuery.append("	and a.id_oper = "+getIdOper()+" ");
		stringSqlQuery.append("	order by a.numero_recibo asc ");
		
		
	}

	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	
	
	
	
}
