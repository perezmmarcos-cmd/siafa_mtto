package finanmadrid.persistencia.filters.cobranza;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlReporteCondonacionMoratorios;

public class ReporteCondonacionMoratoriosSqlFilter extends SqlFilter {
	private String fechaInicialMes;
	private String fechaFinalMes;
	private Long idCartera;

	public ReporteCondonacionMoratoriosSqlFilter(String fechaInicialMes,
			String fechaFinalMes) {
		super();
		this.fechaInicialMes = fechaInicialMes;
		this.fechaFinalMes = fechaFinalMes;
	}

	public ReporteCondonacionMoratoriosSqlFilter() {
	
	}
	
	public ReporteCondonacionMoratoriosSqlFilter(String fechaInicialMes,
			String fechaFinalMes, Long idCartera) {
		super();
		this.fechaInicialMes = fechaInicialMes;
		this.fechaFinalMes = fechaFinalMes;
		this.idCartera = idCartera;
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlReporteCondonacionMoratorios.class);
		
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
		stringSqlQuery.append("	rownum identificador  ");
		stringSqlQuery.append("	,o.id_oper   ");
		stringSqlQuery.append("	,o.numero_contrato  ");
		stringSqlQuery.append("	,nvl(vw_pro.nombre,'')||' '||nvl(vw_pro.paterno,'')||' '||nvl(vw_pro.MATERNO,'') nombre_completo  ");
		stringSqlQuery.append("	,BASE.fecha_exigibilidad ");
		stringSqlQuery.append("	,BASE.numero_recibo ");
		stringSqlQuery.append("	,round(BASE.pendiente_total,2) pendiente_total ");
		stringSqlQuery.append("	, to_date(sysdate,'dd/mm/yyyy') - to_date(BASE.fecha_exigibilidad,'dd/mm/yyyy') DIAS ");

		stringSqlQuery.append("	,case when round(BASE.pendiente_total,2) > 0.0 then round(((((BASE.pendiente_total * (0.6))/(360))*(to_date(sysdate,'dd/mm/yyyy') - to_date(BASE.fecha_exigibilidad,'dd/mm/yyyy')))*(0.16))+ ");
		stringSqlQuery.append("	(((BASE.pendiente_total * (0.6))/(360))*(to_date(sysdate,'dd/mm/yyyy') - to_date(BASE.fecha_exigibilidad,'dd/mm/yyyy'))),2) ");
		stringSqlQuery.append("	else   calc.monto_calculado  end  demora_calculada ");

		stringSqlQuery.append("	,nvl(calc.monto_calculado,0) monto_calculado_guardado ");

		stringSqlQuery.append("	,round(((((BASE.pendiente_total * (0.6))/(360))*(to_date(sysdate,'dd/mm/yyyy') - to_date(BASE.fecha_exigibilidad,'dd/mm/yyyy')))*(0.16))+ ");
		stringSqlQuery.append("	(((BASE.pendiente_total * (0.6))/(360))*(to_date(sysdate,'dd/mm/yyyy') - to_date(BASE.fecha_exigibilidad,'dd/mm/yyyy'))),2) monto_calculado_al_vuelo ");

		stringSqlQuery.append("	,BASE.pago_moratorio ");

		stringSqlQuery.append("	, case when round(BASE.pendiente_total,2) > 0.0 then  ((round(((((BASE.pendiente_total * (0.6))/(360))*(to_date(sysdate,'dd/mm/yyyy') - to_date(BASE.fecha_exigibilidad,'dd/mm/yyyy')))*(0.16))+ ");
		stringSqlQuery.append("	(((BASE.pendiente_total * (0.6))/(360))*(to_date(sysdate,'dd/mm/yyyy') - to_date(BASE.fecha_exigibilidad,'dd/mm/yyyy'))),2)) - BASE.pago_moratorio)  ");
		stringSqlQuery.append("	else  (calc.monto_calculado - BASE.pago_moratorio) end  diferencia ");
		
		stringSqlQuery.append("	, case when round(BASE.pendiente_total,2) > 0.0 then  round(nvl(calc.monto_calculado,0) - BASE.pago_moratorio,2)   ");
		stringSqlQuery.append("	else  round(nvl(calc.monto_calculado,0) - BASE.pago_moratorio,2) end  diferencia_dos ");
		
		stringSqlQuery.append("	,nvl(base.debe_moratorio,0) MORATORIO_ASIGNADO ");
		stringSqlQuery.append("	,catt.DESCRIPCION estatus ");
		
		stringSqlQuery.append("	,BASE.usuario_individual ");
		stringSqlQuery.append("	,BASE.usuario_masivo ");

		
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {

		stringSqlQuery.append("	from operaciones o  ");
		
		stringSqlQuery.append("	inner join prospecto_operaciones pro on o.id_pros_oper = pro.id_pros_oper ");
		stringSqlQuery.append("	inner join CAT_STATUS_OPERACION catt on pro.cve_status = catt.CVE_STATUS ");
		
		stringSqlQuery.append("	inner join vw_clientes_prospecto vw_pro on o.id_pros_oper = vw_pro.id_pros_oper ");
		stringSqlQuery.append("	inner join ( ");

		stringSqlQuery.append("	select   ");
		stringSqlQuery.append("	dd.id_oper   ");
		stringSqlQuery.append("	,'BBVA BANCOMER PAGOS' banco  ");
		stringSqlQuery.append("	,NULL FECHA  ");
		stringSqlQuery.append("	,'ORDINARIO' tipo_aplicacion_pago  ");
		stringSqlQuery.append("	,(nvl(mensualidad,0) + nvl(covid_deber.comision,0) + nvl(covid_deber.iva_comision,0)) -  ");
		stringSqlQuery.append("	(nvl(dd.pago_nominal,0) + nvl(covid_cobrado.comision,0) + nvl(covid_cobrado.iva_comision,0)) pendiente_total  ");
		stringSqlQuery.append("	,ca.ID_CARTERA  ");
		stringSqlQuery.append("	,ca.DESCRIPCION BUCKET  ");
		stringSqlQuery.append("	,nvl(mensualidad,0) mensualidad   ");
		stringSqlQuery.append("	,(nvl(mensualidad,0)) - (nvl(dd.pago_nominal,0)) pendiente_nominal   ");
		stringSqlQuery.append("	,nvl(pena.debe_moratorio,0) + nvl(pena.debe_iva_motarorio,0) debe_moratorio  ");
		
		//stringSqlQuery.append("	,dd.pago_moratorio   ");
		stringSqlQuery.append("	,case when CRUZAR.id_oper is not null then nvl(dd.pago_moratorio,0.0) - nvl(CRUZAR.mora_liquidacion,0.0) else dd.pago_moratorio end pago_moratorio   ");
		stringSqlQuery.append("	,pena.usuario_individual   ");
		stringSqlQuery.append("	,pena.usuario_masivo    ");
		
		stringSqlQuery.append("	,nvl(covid_deber.comision,0) + nvl(covid_deber.iva_comision,0)  debe_covid  ");
		stringSqlQuery.append("	,nvl(covid_cobrado.comision,0) + nvl(covid_cobrado.iva_comision,0) pago_covid  ");
		stringSqlQuery.append("	,nvl(mensualidad,0) + nvl(pena.debe_moratorio,0) + nvl(pena.debe_iva_motarorio,0) + nvl(covid_deber.comision,0) + nvl(covid_deber.iva_comision,0) total_deber  ");
		stringSqlQuery.append("	,nvl(dd.pago_nominal,0) + nvl(dd.pago_moratorio,0) +  nvl(covid_cobrado.comision,0) + nvl(covid_cobrado.iva_comision,0) total_pagado  ");
		stringSqlQuery.append("	,ria.fecha_exigibilidad ");
		stringSqlQuery.append("	,dd.numero_recibo ");
		stringSqlQuery.append("	from VW_TABLA_AMORTIZA dd  ");
		
		stringSqlQuery.append(" left join( ");
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" pe.id_oper ");
		stringSqlQuery.append(" ,pe.aux_1 ");
		stringSqlQuery.append(" ,nvl(pe.importe,0.0)+nvl(pe.iva,0.0) mora_liquidacion ");
		stringSqlQuery.append(" from penalizaciones pe  ");
		stringSqlQuery.append(" where pe.ID_TIPO_PENALIZACION = 3  ");
		stringSqlQuery.append(" )CRUZAR on dd.id_oper = CRUZAR.id_oper and dd.numero_recibo = CRUZAR.aux_1 ");
		
		
		stringSqlQuery.append("	inner join detalle_cartera deta on dd.id_oper = deta.id_oper   ");
		stringSqlQuery.append("	inner join rel_detalle_cartera rela on dd.id_oper = rela.id_oper and deta.id_cobranza = rela.id_cobranza   ");
		stringSqlQuery.append("	inner join fmatf_t_historico_cartera h on deta.id_cobranza = h.id_cobranza and h.activa = 'S'   ");
		stringSqlQuery.append("	inner join cartera ca on deta.id_cartera = ca.id_cartera  ");
		stringSqlQuery.append("	and deta.id_cartera = "+getIdCartera()+" ");
		
		stringSqlQuery.append("	left join (  ");
		
		stringSqlQuery.append("	Select   ");
		stringSqlQuery.append("	Id_Oper  ");
		stringSqlQuery.append("	, Max(Id_Penalizacion) Id_Penalizacion  ");
		stringSqlQuery.append("	, Aux_1  ");
		stringSqlQuery.append("	, Sum(Importe) debe_moratorio  ");
		stringSqlQuery.append("	, Sum(Iva)     debe_iva_motarorio   ");
		stringSqlQuery.append("	, cat.usuario usuario_individual  ");
		stringSqlQuery.append("	, cat2.usuario usuario_masivo  ");
		stringSqlQuery.append("	From Penalizaciones Ip   ");
		stringSqlQuery.append("	left join cat_usuarios cat on Ip.AUD_USUARIO = cat.id_usuario  ");
		stringSqlQuery.append("	left join cat_usuarios cat2 on Ip.AUD_USUARIO_MASIVO = cat2.id_usuario  ");
		stringSqlQuery.append("	where Ip.ID_TIPO_PENALIZACION = 2  ");
		stringSqlQuery.append("	group by Id_Oper, Aux_1  , cat.usuario ,cat2.usuario  ");
		
		stringSqlQuery.append("	)pena on pena.id_oper = dd.id_oper and pena.aux_1 = dd.numero_recibo   ");

		stringSqlQuery.append("	left join(   ");
		stringSqlQuery.append("	select   ");
		stringSqlQuery.append("	inte.id_oper   ");
		stringSqlQuery.append("	,inte.recibo   ");
		stringSqlQuery.append("	,sum(nvl(inte.comision,0)) comision   ");
		stringSqlQuery.append("	,sum(nvl(inte.iva_comision,0))iva_comision   ");
		stringSqlQuery.append("	from fmatf_t_saldo_comision_interes inte   ");
		stringSqlQuery.append("	group by inte.id_oper   ");
		stringSqlQuery.append("	,inte.recibo   ");
		stringSqlQuery.append("	order by inte.recibo asc   ");
		stringSqlQuery.append("	)covid_cobrado on covid_cobrado.id_oper = dd.id_oper and covid_cobrado.recibo = dd.numero_recibo  ");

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
		stringSqlQuery.append("	)covid_deber on covid_deber.id_oper = dd.id_oper and covid_deber.recibo = dd.numero_recibo   ");

		stringSqlQuery.append("	left join (  ");

		stringSqlQuery.append("	select a.id_oper   ");
		stringSqlQuery.append("	, a.fecha_fin + 1 fecha_exigibilidad  ");
		stringSqlQuery.append("	, a.numero_recibo numero_recibo  ");
		stringSqlQuery.append("	, MONTHS_BETWEEN(ADD_MONTHS((select conta.fecha_inicio from VW_FECHA_PERIODO_CONTA conta where conta.abierto = 'S'),-2)  ");
		stringSqlQuery.append("	,(a.fecha_fin)) meses_vencimiento   ");
		stringSqlQuery.append("	from  amortizaciones a   ");
		stringSqlQuery.append("	inner join operaciones op on a.id_oper = op.id_oper   ");
		stringSqlQuery.append("	inner join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper and po.cve_status in (7,8,19,20,23,25,31)           ");
		stringSqlQuery.append("	left outer join (   ");
		stringSqlQuery.append("	select ca.id_oper, ca.numero_recibo   ");
		stringSqlQuery.append("	, sum(ca.amortizacion) capital   ");
		stringSqlQuery.append("	, sum(ca.interes) interes   ");
		stringSqlQuery.append("	, sum(ca.iva) iva   ");
		stringSqlQuery.append("	from cobros_amortizacion ca   ");
		stringSqlQuery.append("	inner join det_cobros dc on ca.id_det_cobro = dc.id_det_cobro   ");
		stringSqlQuery.append("	inner join cobros c on dc.id_cobro = c.id_cobro and trunc(c.fecha_cobro) <= (select conta.fecha_inicio from VW_FECHA_PERIODO_CONTA conta where conta.abierto = 'S')    ");
		stringSqlQuery.append("	group by ca.id_oper, ca.numero_recibo   ");
		stringSqlQuery.append("	) cobros_a on cobros_a.id_oper = a.id_oper and cobros_a.numero_recibo = a.numero_recibo   ");

		stringSqlQuery.append("	) ria on dd.id_oper = ria.id_oper and ria.numero_recibo = dd.numero_recibo  ");

		stringSqlQuery.append("	where 	( nvl(dd.pago_nominal,0) +  nvl(covid_cobrado.comision,0) + nvl(covid_cobrado.iva_comision,0)  ) > 0.1 ");
		stringSqlQuery.append("	and dd.fecha_fin + 1 < sysdate      ");


		stringSqlQuery.append("	)BASE on BASE.id_oper = o.id_oper  ");
		
		
		stringSqlQuery.append("		      left join( ");
		stringSqlQuery.append("		    	        select  ");
		stringSqlQuery.append("		    	         sum(dat.monto_calculado) monto_calculado ");
		stringSqlQuery.append("		    	        ,sum(dat.importe) importe ");
		stringSqlQuery.append("		    	        ,sum(dat.iva) iva ");
		stringSqlQuery.append("		    	        ,dat.id_oper ");
		stringSqlQuery.append("		    	        ,dat.numero_recibo ");
		stringSqlQuery.append("		    	        from fmatf_t_impago_mora_calculado dat ");
		stringSqlQuery.append("		    	        group by dat.id_oper ,dat.numero_recibo ");
		stringSqlQuery.append("		    	      ) calc on o.id_oper = calc.id_oper and calc.numero_recibo = BASE.numero_recibo ");
		
		
		stringSqlQuery.append("	left join(  ");
		stringSqlQuery.append("	select  ");
		stringSqlQuery.append("	ca.id_oper ");
		stringSqlQuery.append("	,ca.numero_recibo ");
		stringSqlQuery.append("	,max(c.fecha_cobro) fecha_cobro ");
		stringSqlQuery.append("	from cobros_amortizacion ca   ");
		stringSqlQuery.append("	inner join det_cobros dc on ca.id_det_cobro = dc.id_det_cobro  ");
		stringSqlQuery.append("	inner join cobros c on dc.id_cobro = c.id_cobro ");
		stringSqlQuery.append("	group by ca.id_oper ");
		stringSqlQuery.append("	,ca.numero_recibo ");
		stringSqlQuery.append("	order by ca.numero_recibo asc ");
		stringSqlQuery.append("	)FECHA_CORTE on FECHA_CORTE.id_oper = BASE.id_oper and FECHA_CORTE.numero_recibo = BASE.numero_recibo  ");
		
		/*
		stringSqlQuery.append("	left join(   ");
		stringSqlQuery.append("	          select  ");
		stringSqlQuery.append("	           aa.id_oper ");
		stringSqlQuery.append("	         ,max(aa.numero_recibo) numero_recibo ");
		stringSqlQuery.append("	          from amortizaciones aa ");
		stringSqlQuery.append("	          group by aa.id_oper  ");
		stringSqlQuery.append("	)SALDO_FAVOR_PENA on SALDO_FAVOR_PENA.id_oper = BASE.id_oper and SALDO_FAVOR_PENA.numero_recibo = BASE.numero_recibo   ");
		*/
		
		stringSqlQuery.append("	where  trunc(FECHA_CORTE.fecha_cobro) between to_date('"+getFechaInicialMes()+"','dd/mm/yyyy') and to_date('"+getFechaFinalMes()+"','dd/mm/yyyy')  ");
		stringSqlQuery.append("	and round(BASE.pendiente_total,2) = 0 ");
		
		//stringSqlQuery.append("	and SALDO_FAVOR_PENA.numero_recibo is null ");
		
		
		stringSqlQuery.append("	order by BASE.numero_recibo ");

		
		
	}

	public String getFechaInicialMes() {
		return fechaInicialMes;
	}

	public void setFechaInicialMes(String fechaInicialMes) {
		this.fechaInicialMes = fechaInicialMes;
	}

	public String getFechaFinalMes() {
		return fechaFinalMes;
	}

	public void setFechaFinalMes(String fechaFinalMes) {
		this.fechaFinalMes = fechaFinalMes;
	}

	public Long getIdCartera() {
		return idCartera;
	}

	public void setIdCartera(Long idCartera) {
		this.idCartera = idCartera;
	}
	
}
