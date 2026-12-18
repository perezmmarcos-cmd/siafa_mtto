package finanmadrid.persistencia.filters.cobranza;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.cobranza.SqlMasivoAsignaCondonaMoratorios;

public class ConsultarCondonacionMoratoriosReciboSqlFilter extends SqlFilter {
	private Long idOper;
	private Long numeroRecibo;
	private String fechaEntrada;
		

	public ConsultarCondonacionMoratoriosReciboSqlFilter(Long idOper,
			Long numeroRecibo, String fechaEntrada) {
		super();
		this.idOper = idOper;
		this.numeroRecibo = numeroRecibo;
		this.fechaEntrada = fechaEntrada;
	}


	public ConsultarCondonacionMoratoriosReciboSqlFilter() {
	
	}
	
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlMasivoAsignaCondonaMoratorios.class);
		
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

		stringSqlQuery.append("	select   ");
		stringSqlQuery.append("	a.id_oper oid_oper  ");
		stringSqlQuery.append("	, a.id_oper  ");

		stringSqlQuery.append("	, round(((nvl(tabla_total.mensualidad,0) + nvl(covid_deber.comision,0) + nvl(covid_deber.iva_comision,0)) - ");
		stringSqlQuery.append("	(nvl(tabla_total.pago_nominal,0)  + nvl(covid.comision,0) + nvl(covid.iva_comision,0))),2)  pendiente_total  ");
		stringSqlQuery.append("	,a.NUMERO_RECIBO ");

		stringSqlQuery.append("	,round(((((  ");
		stringSqlQuery.append("	((nvl(tabla_total.mensualidad,0) + nvl(covid_deber.comision,0) + nvl(covid_deber.iva_comision,0)) - ");
		stringSqlQuery.append("	(nvl(tabla_total.pago_nominal,0)  + nvl(covid.comision,0) + nvl(covid.iva_comision,0))) ");
		stringSqlQuery.append("	* (0.6))/(360))*(to_date('"+getFechaEntrada()+"','dd/mm/yy') - to_date((a.FECHA_FIN+1),'dd/mm/yy')))*(0.16))+  ");
		stringSqlQuery.append("	((( ");
		stringSqlQuery.append("	((nvl(tabla_total.mensualidad,0) + nvl(covid_deber.comision,0) + nvl(covid_deber.iva_comision,0)) - ");
		stringSqlQuery.append("	(nvl(tabla_total.pago_nominal,0)  + nvl(covid.comision,0) + nvl(covid.iva_comision,0))) ");
		stringSqlQuery.append("	* (0.6))/(360))*(to_date('"+getFechaEntrada()+"','dd/mm/yy') - to_date((a.FECHA_FIN+1),'dd/mm/yy'))),2) monto_calculado_al_vuelo  ");
		
		stringSqlQuery.append("	,case when o.id_tipo_cartera = 2 then    ");
		stringSqlQuery.append("	round(((((   ");
		stringSqlQuery.append("	((nvl(tabla_total.mensualidad,0) + nvl(covid_deber.comision,0) + nvl(covid_deber.iva_comision,0)) -  ");
		stringSqlQuery.append("	(nvl(tabla_total.pago_nominal,0)  + nvl(covid.comision,0) + nvl(covid.iva_comision,0)))  ");
		stringSqlQuery.append("	* (0.6))/(360))*(to_date('"+getFechaEntrada()+"','dd/mm/yy') - to_date((a.FECHA_FIN+1),'dd/mm/yy')))*(0.16))+   ");
		stringSqlQuery.append("	(((  ");
		stringSqlQuery.append("	((nvl(tabla_total.mensualidad,0) + nvl(covid_deber.comision,0) + nvl(covid_deber.iva_comision,0)) -  ");
		stringSqlQuery.append("	(nvl(tabla_total.pago_nominal,0)  + nvl(covid.comision,0) + nvl(covid.iva_comision,0)))  ");
		stringSqlQuery.append("	* (0.6))/(360))*(to_date('"+getFechaEntrada()+"','dd/mm/yy') - to_date((a.FECHA_FIN+1),'dd/mm/yy'))),2) ");
		stringSqlQuery.append("	else ");
		stringSqlQuery.append("	round(((round(((((   ");
		stringSqlQuery.append("	((nvl(tabla_total.mensualidad,0) + nvl(covid_deber.comision,0) + nvl(covid_deber.iva_comision,0)) -  ");
		stringSqlQuery.append("	(nvl(tabla_total.pago_nominal,0)  + nvl(covid.comision,0) + nvl(covid.iva_comision,0)))  ");
		stringSqlQuery.append("	* (0.6))/(360))*(to_date('"+getFechaEntrada()+"','dd/mm/yy') - to_date((a.FECHA_FIN+1),'dd/mm/yy')))*(0.16))+   ");
		stringSqlQuery.append("	(((  ");
		stringSqlQuery.append("	((nvl(tabla_total.mensualidad,0) + nvl(covid_deber.comision,0) + nvl(covid_deber.iva_comision,0)) -  ");
		stringSqlQuery.append("	(nvl(tabla_total.pago_nominal,0)  + nvl(covid.comision,0) + nvl(covid.iva_comision,0)))  ");
		stringSqlQuery.append("	* (0.6))/(360))*(to_date('"+getFechaEntrada()+"','dd/mm/yy') - to_date((a.FECHA_FIN+1),'dd/mm/yy'))),2)) / (1.16)),2)  ");
		stringSqlQuery.append("	end importe  ");

		stringSqlQuery.append("	,case when o.id_tipo_cartera = 2 then  ");
		stringSqlQuery.append("	0.0 ");
		stringSqlQuery.append("	else ");
		stringSqlQuery.append("	round((((round(((((   ");
		stringSqlQuery.append("	((nvl(tabla_total.mensualidad,0) + nvl(covid_deber.comision,0) + nvl(covid_deber.iva_comision,0)) -  ");
		stringSqlQuery.append("	(nvl(tabla_total.pago_nominal,0)  + nvl(covid.comision,0) + nvl(covid.iva_comision,0)))  ");
		stringSqlQuery.append("	* (0.6))/(360))*(to_date('"+getFechaEntrada()+"','dd/mm/yy') - to_date((a.FECHA_FIN+1),'dd/mm/yy')))*(0.16))+   ");
		stringSqlQuery.append("	(((  ");
		stringSqlQuery.append("	((nvl(tabla_total.mensualidad,0) + nvl(covid_deber.comision,0) + nvl(covid_deber.iva_comision,0)) -  ");
		stringSqlQuery.append("	(nvl(tabla_total.pago_nominal,0)  + nvl(covid.comision,0) + nvl(covid.iva_comision,0)))  ");
		stringSqlQuery.append("	* (0.6))/(360))*(to_date('"+getFechaEntrada()+"','dd/mm/yy') - to_date((a.FECHA_FIN+1),'dd/mm/yy'))),2)) / (1.16))* (0.16)),2)  ");
		stringSqlQuery.append("	end iva  ");
		
		
		
		
		stringSqlQuery.append("	  ,(nvl(p.Importe,0) + nvl(p.Iva,0)) deber_mora ");
		stringSqlQuery.append("	  ,nvl(tabla_total.pago_moratorio,0)      pagar_mora ");    

		stringSqlQuery.append("	,(nvl(p.Importe,0) + nvl(p.Iva,0)) - (tabla_total.pago_moratorio) deuda_recibo_moratorio ");
		
		stringSqlQuery.append("	,round(nvl(ULTIMO_DATO.monto_calculado_anterior,0),2) monto_calculado_anterior ");
		stringSqlQuery.append("	,ULTIMO_DATO.numero_recibo_anterior ");
		stringSqlQuery.append("	,round(nvl(ULTIMO_DATO.pendiente_anterior,0),2) pendiente_anterior ");
		stringSqlQuery.append("	,ULTIMO_DATO.id_impago_mora_calculado id_impago_mora_calculado_anterior ");
		stringSqlQuery.append("	,ULTIMO_DATO.id_oper_anterior ");
		
		stringSqlQuery.append("	,case when o.id_tipo_cartera = 2 then ");
		stringSqlQuery.append("	(round(((((    ");
		stringSqlQuery.append("	((nvl(tabla_total.mensualidad,0) + nvl(covid_deber.comision,0) + nvl(covid_deber.iva_comision,0)) -   ");
		stringSqlQuery.append("	(nvl(tabla_total.pago_nominal,0)  + nvl(covid.comision,0) + nvl(covid.iva_comision,0)))   ");
		stringSqlQuery.append("	* (0.6))/(360))*(to_date('"+getFechaEntrada()+"','dd/mm/yy') - to_date((a.FECHA_FIN+1),'dd/mm/yy')))*(0.16))+    ");
		stringSqlQuery.append("	(((   ");
		stringSqlQuery.append("	((nvl(tabla_total.mensualidad,0) + nvl(covid_deber.comision,0) + nvl(covid_deber.iva_comision,0)) -   ");
		stringSqlQuery.append("	(nvl(tabla_total.pago_nominal,0)  + nvl(covid.comision,0) + nvl(covid.iva_comision,0)))   ");
		stringSqlQuery.append("	* (0.6))/(360))*(to_date('"+getFechaEntrada()+"','dd/mm/yy') - to_date((a.FECHA_FIN+1),'dd/mm/yy'))),2)) +(nvl(MONTO_SUMADO_RECIBO.monto_total_por_recibo_interes,0))  ");
		stringSqlQuery.append("	else  ");
		stringSqlQuery.append("	(round(((round(((((    ");
		stringSqlQuery.append("	((nvl(tabla_total.mensualidad,0) + nvl(covid_deber.comision,0) + nvl(covid_deber.iva_comision,0)) -   ");
		stringSqlQuery.append("	(nvl(tabla_total.pago_nominal,0)  + nvl(covid.comision,0) + nvl(covid.iva_comision,0)))   ");
		stringSqlQuery.append("	* (0.6))/(360))*(to_date('"+getFechaEntrada()+"','dd/mm/yy') - to_date((a.FECHA_FIN+1),'dd/mm/yy')))*(0.16))+    ");
		stringSqlQuery.append("	(((   ");
		stringSqlQuery.append("	((nvl(tabla_total.mensualidad,0) + nvl(covid_deber.comision,0) + nvl(covid_deber.iva_comision,0)) -   ");
		stringSqlQuery.append("	(nvl(tabla_total.pago_nominal,0)  + nvl(covid.comision,0) + nvl(covid.iva_comision,0)))   ");
		stringSqlQuery.append("	* (0.6))/(360))*(to_date('"+getFechaEntrada()+"','dd/mm/yy') - to_date((a.FECHA_FIN+1),'dd/mm/yy'))),2)) / (1.16)),2)) +(nvl(MONTO_SUMADO_RECIBO.monto_total_por_recibo_interes,0))  ");
		stringSqlQuery.append("	end  monto_total_por_recibo_interes   ");

		stringSqlQuery.append("	,case when o.id_tipo_cartera = 2 then  ");
		stringSqlQuery.append("	0.0 ");
		stringSqlQuery.append("	else  ");
		stringSqlQuery.append("	(round((((round(((((    ");
		stringSqlQuery.append("	((nvl(tabla_total.mensualidad,0) + nvl(covid_deber.comision,0) + nvl(covid_deber.iva_comision,0)) -   ");
		stringSqlQuery.append("	(nvl(tabla_total.pago_nominal,0)  + nvl(covid.comision,0) + nvl(covid.iva_comision,0)))   ");
		stringSqlQuery.append("	* (0.6))/(360))*(to_date('"+getFechaEntrada()+"','dd/mm/yy') - to_date((a.FECHA_FIN+1),'dd/mm/yy')))*(0.16))+    ");
		stringSqlQuery.append("	(((   ");
		stringSqlQuery.append("	((nvl(tabla_total.mensualidad,0) + nvl(covid_deber.comision,0) + nvl(covid_deber.iva_comision,0)) -   ");
		stringSqlQuery.append("	(nvl(tabla_total.pago_nominal,0)  + nvl(covid.comision,0) + nvl(covid.iva_comision,0)))   ");
		stringSqlQuery.append("	* (0.6))/(360))*(to_date('"+getFechaEntrada()+"','dd/mm/yy') - to_date((a.FECHA_FIN+1),'dd/mm/yy'))),2)) / (1.16))* (0.16)),2))+ (nvl(MONTO_SUMADO_RECIBO.monto_total_por_recibo_iva,0))  ");
		stringSqlQuery.append("	end monto_total_por_recibo_iva   ");
		
		
		
		stringSqlQuery.append("	,nvl(MONTO_ULTIMA.importe_a_restar,0) importe_a_restar ");
		stringSqlQuery.append("	,nvl(MONTO_ULTIMA.iva_a_restar,0) iva_a_restar ");
		
		stringSqlQuery.append("	 , round((nvl(MONTO_SUMADO_RECIBO.monto_total_por_recibo_interes,0)) - nvl(MONTO_ULTIMA.importe_a_restar,0),2) saneador_interes_total_recibo ");
		stringSqlQuery.append("	  , round((nvl(MONTO_SUMADO_RECIBO.monto_total_por_recibo_iva,0)) - nvl(MONTO_ULTIMA.iva_a_restar,0),2)    saneador_iva_total_recibo       ");
	 

		stringSqlQuery.append("	  ,(to_date('"+getFechaEntrada()+"','dd/mm/yy') - to_date((a.FECHA_FIN+1),'dd/mm/yy')) dias_calculo ");
		stringSqlQuery.append("	  ,to_date((a.FECHA_FIN+1),'dd/mm/yy') fecha_inicio_calculo ");
		stringSqlQuery.append("	  ,to_date('"+getFechaEntrada()+"','dd/mm/yy') fecha_fin_calculo ");
		
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {


		
		stringSqlQuery.append("	from amortizaciones a   ");
		stringSqlQuery.append("	inner join detalle_cartera deta on a.id_oper = deta.id_oper    ");
		stringSqlQuery.append("	inner join rel_detalle_cartera rela on a.id_oper = rela.id_oper and deta.id_cobranza = rela.id_cobranza    ");
		stringSqlQuery.append("	inner join fmatf_t_historico_cartera h on deta.id_cobranza = h.id_cobranza and h.activa = 'S'    ");
		stringSqlQuery.append("	inner join cartera ca on deta.id_cartera = ca.id_cartera   ");

		stringSqlQuery.append("	inner join operaciones o on a.id_oper = o.id_oper   ");
		stringSqlQuery.append("	inner join vw_pros_vehiculo_cotizacion vw on o.id_pros_oper = vw.id_pros_oper  ");
		stringSqlQuery.append("	inner join cotizaciones co on vw.id_cotizacion = co.id_cotizacion  ");
		
		stringSqlQuery.append("	inner join prospecto_operaciones po on o.id_pros_oper = po.id_pros_oper    ");
		stringSqlQuery.append("	left join   ");
		stringSqlQuery.append("	(   ");
		stringSqlQuery.append("	select ca.id_oper, ca.numero_recibo, sum(ca.amortizacion) cobro_amortizacion, sum(ca.interes) cobro_interes, sum(ca.iva) cobro_iva   ");
		stringSqlQuery.append("	from cobros_amortizacion ca   ");
		stringSqlQuery.append("	inner join amortizaciones a on ca.id_oper = a.id_oper and ca.numero_recibo = a.numero_recibo   ");
		stringSqlQuery.append("	inner join det_cobros dc ON ca.id_det_cobro = dc.id_det_cobro and dc.id_tipo_aplicacion_cobro in ( 1, 2, 3, 4, 5, 6, 10, 11, 12)   ");
		stringSqlQuery.append("	group by ca.id_oper, ca.numero_recibo   ");
		stringSqlQuery.append("	)cca on cca.id_oper = a.id_oper and cca.numero_recibo = a.numero_recibo   ");

		stringSqlQuery.append("	left join   ");
		stringSqlQuery.append("	(   ");
		stringSqlQuery.append("	Select   ");
		stringSqlQuery.append("	Id_Oper  ");
		stringSqlQuery.append("	, Max(Id_Penalizacion) Id_Penalizacion  ");
		stringSqlQuery.append("	, Aux_1  ");
		stringSqlQuery.append("	, Sum(Importe) Importe  ");
		stringSqlQuery.append("	, Sum(Iva) Iva   ");
		stringSqlQuery.append("	From Penalizaciones Ip   ");
		stringSqlQuery.append("	group by Id_Oper, Aux_1   ");
		stringSqlQuery.append("	) p on p.id_oper = a.id_oper and p.aux_1 = a.numero_recibo   ");

		stringSqlQuery.append("	left join   ");
		stringSqlQuery.append("	(   ");
		stringSqlQuery.append("	select   ");
		stringSqlQuery.append("	p.id_oper  ");
		stringSqlQuery.append("	, p.id_penalizacion  ");
		stringSqlQuery.append("	, aux_1 numero_recibo  ");
		stringSqlQuery.append("	, sum(cp.importe) cobro_pena  ");
		stringSqlQuery.append("	, sum(cp.iva) cobro_iva_pena   ");
		stringSqlQuery.append("	from   ");
		stringSqlQuery.append("	(   ");
		stringSqlQuery.append("	Select   ");
		stringSqlQuery.append("	Id_Oper  ");
		stringSqlQuery.append("	, Max(Id_Penalizacion) Id_Penalizacion  ");
		stringSqlQuery.append("	, Aux_1, Sum(Importe) Importe  ");
		stringSqlQuery.append("	, Sum(Iva) Iva   ");
		stringSqlQuery.append("	From Penalizaciones Ip   ");
		stringSqlQuery.append("	group by Id_Oper, Aux_1   ");
		stringSqlQuery.append("	) p   ");
		stringSqlQuery.append("	left join cobros_penalizacion cp on cp.id_penalizacion = p.id_penalizacion   ");
		stringSqlQuery.append("	inner join det_cobros dc on dc.id_det_cobro = cp.id_det_cobro and dc.id_tipo_aplicacion_cobro in ( 1, 2, 3, 4, 5, 6, 10, 11, 12)   ");
		stringSqlQuery.append("	group by p.id_oper, p.id_penalizacion, aux_1   ");
		stringSqlQuery.append("	)ccp on ccp.id_penalizacion = p.id_penalizacion   ");

		stringSqlQuery.append("	left join(  ");
		stringSqlQuery.append("	select  ");
		stringSqlQuery.append("	inte.id_oper  ");
		stringSqlQuery.append("	,inte.recibo  ");
		stringSqlQuery.append("	,sum(nvl(inte.comision,0)) comision  ");
		stringSqlQuery.append("	,sum(nvl(inte.iva_comision,0))iva_comision  ");
		stringSqlQuery.append("	from fmatf_t_saldo_comision_interes inte  ");
		stringSqlQuery.append("	group by inte.id_oper  ");
		stringSqlQuery.append("	,inte.recibo  ");
		stringSqlQuery.append("	order by inte.recibo asc  ");
		stringSqlQuery.append("	)covid on covid.id_oper = a.id_oper and covid.recibo = a.numero_recibo  ");

		stringSqlQuery.append("	left join(   ");
		stringSqlQuery.append("	select   ");
		stringSqlQuery.append("	inte.id_oper   ");
		stringSqlQuery.append("	,inte.recibo   ");
		stringSqlQuery.append("	,sum(nvl(inte.comision,0)) comision   ");
		stringSqlQuery.append("	,sum(nvl(inte.iva_comision,0))iva_comision   ");
		stringSqlQuery.append("	from fmatf_t_bit_comision_interes inte   ");
		stringSqlQuery.append("	group by inte.id_oper   ");
		stringSqlQuery.append("	,inte.recibo   ");
		stringSqlQuery.append("	order by inte.recibo asc   ");
		stringSqlQuery.append("	)covid_deber on covid_deber.id_oper = a.id_oper and covid_deber.recibo = a.numero_recibo   ");

		stringSqlQuery.append("	inner join (  ");
		stringSqlQuery.append("	select   ");
		stringSqlQuery.append("	dd.id_oper  ");
		stringSqlQuery.append("	,dd.numero_recibo   ");
		stringSqlQuery.append("	,nvl(mensualidad,0) mensualidad  ");
		stringSqlQuery.append("	,nvl(dd.pago_nominal,0) pago_nominal  ");
		stringSqlQuery.append("	,(nvl(mensualidad,0)) - (nvl(dd.pago_nominal,0)) pendiente_nominal  ");
		stringSqlQuery.append("	,nvl(dd.pago_moratorio,0) pago_moratorio  ");
		
		stringSqlQuery.append("	from VW_TABLA_AMORTIZA dd  ");
		stringSqlQuery.append("	)tabla_total on tabla_total.id_oper = a.id_oper and tabla_total.numero_recibo = a.numero_recibo  ");
		stringSqlQuery.append("	left join vw_fecha_periodo_conta vfpc on vfpc.abierto = 'S' ");
		
		
		stringSqlQuery.append("	left join ( ");
		
		stringSqlQuery.append("	select  ");
		stringSqlQuery.append("	de.id_oper id_oper_anterior ");
		stringSqlQuery.append("	,de.monto_calculado monto_calculado_anterior ");
		stringSqlQuery.append("	,de.numero_recibo numero_recibo_anterior ");
		stringSqlQuery.append("	,de.pendiente  pendiente_anterior ");
		stringSqlQuery.append("	,de.id_impago_mora_calculado id_impago_mora_calculado ");
		stringSqlQuery.append("	from fmatf_t_impago_mora_calculado de ");
		stringSqlQuery.append("	inner join( ");
		stringSqlQuery.append("	select ");
		stringSqlQuery.append("	aa.id_oper ");
		stringSqlQuery.append("	,aa.numero_recibo  ");
		stringSqlQuery.append("	,max(aa.id_impago_mora_calculado) id_impago_mora_calculado ");
		stringSqlQuery.append("	from fmatf_t_impago_mora_calculado aa ");
		stringSqlQuery.append("	group by aa.id_oper,aa.numero_recibo ");
		stringSqlQuery.append("	)ALTO on de.id_oper = ALTO.id_oper and de.id_impago_mora_calculado = ALTO.id_impago_mora_calculado ");
		
		stringSqlQuery.append("	)ULTIMO_DATO on ULTIMO_DATO.id_oper_anterior = a.id_oper and ULTIMO_DATO.numero_recibo_anterior = a.numero_recibo  ");
		
		stringSqlQuery.append("	left join ( ");
		stringSqlQuery.append("	select  ");
		stringSqlQuery.append("	de.id_oper  ");
		stringSqlQuery.append("	,sum(de.importe)  monto_total_por_recibo_interes ");
		stringSqlQuery.append("	,sum(de.iva)      monto_total_por_recibo_iva ");
		stringSqlQuery.append("	,de.numero_recibo  ");
		stringSqlQuery.append("	from fmatf_t_impago_mora_calculado de ");
		stringSqlQuery.append("	group by de.id_oper,de.numero_recibo ");
		stringSqlQuery.append("	)MONTO_SUMADO_RECIBO on MONTO_SUMADO_RECIBO.id_oper = a.id_oper and MONTO_SUMADO_RECIBO.numero_recibo = a.numero_recibo  ");
		
		stringSqlQuery.append("	left join ( ");
		stringSqlQuery.append("	select  ");
		stringSqlQuery.append("	de.id_oper  ");
		stringSqlQuery.append("	,de.importe importe_a_restar ");
		stringSqlQuery.append("	,de.iva   iva_a_restar ");
		stringSqlQuery.append("	,de.numero_recibo  ");
		stringSqlQuery.append("	,de.monto_calculado ");
		stringSqlQuery.append("	,de.id_impago_mora_calculado ");
		stringSqlQuery.append("	from fmatf_t_impago_mora_calculado de ");
		stringSqlQuery.append("	inner join ( ");
		stringSqlQuery.append("	select  ");
		stringSqlQuery.append("	yy.id_oper ");
		stringSqlQuery.append("	,yy.numero_recibo ");
		stringSqlQuery.append("	,max(yy.id_impago_mora_calculado) id_impago_mora_calculado ");
		stringSqlQuery.append("	from fmatf_t_impago_mora_calculado yy ");
		stringSqlQuery.append("	group by yy.id_oper ");
		stringSqlQuery.append("	,yy.numero_recibo ");
		stringSqlQuery.append("	)DATOSS on de.id_oper =DATOSS.id_oper and de.id_impago_mora_calculado = DATOSS.id_impago_mora_calculado ");
		stringSqlQuery.append("	)MONTO_ULTIMA on MONTO_ULTIMA.id_oper = a.id_oper and MONTO_ULTIMA.numero_recibo = a.numero_recibo  ");
		
		stringSqlQuery.append("	where ( a.amortizacion + a.extra + a.interes + a.iva ) - ( nvl(cca.cobro_amortizacion,0) + nvl(cca.cobro_interes,0) + nvl(cca.cobro_iva,0) ) > 0.1  ");
		
		stringSqlQuery.append("	and po.cve_status in( 7,8,19,20,23,25) ");
		stringSqlQuery.append("	and a.fecha_fin + 1 < sysdate  ");
		stringSqlQuery.append("	and a.fecha_fin + 1 <= vfpc.fecha_fin  ");
		stringSqlQuery.append("	and o.id_oper = "+getIdOper()+"   ");
		stringSqlQuery.append("	and a.numero_recibo = "+getNumeroRecibo()+" ");
		stringSqlQuery.append("	order by a.numero_recibo asc  ");
		
		
		
		
		
	}
	
	
	public String getFechaEntrada() {
		return fechaEntrada;
	}


	public void setFechaEntrada(String fechaEntrada) {
		this.fechaEntrada = fechaEntrada;
	}


	public Long getIdOper() {
		return idOper;
	}


	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}


	public Long getNumeroRecibo() {
		return numeroRecibo;
	}


	public void setNumeroRecibo(Long numeroRecibo) {
		this.numeroRecibo = numeroRecibo;
	}

	
	
}
