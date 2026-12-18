package finanmadrid.persistencia.filters.cobranza;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlReporteCobranzaPicosFinMes;

public class ReporteCobranzaPicosFinMesSqlFilter extends SqlFilter {
	private Long   idCartera;
	private Double importeEntrada;
	
	public ReporteCobranzaPicosFinMesSqlFilter(Long idCartera,
			Double importeEntrada) {
		super();
		this.idCartera = idCartera;
		this.importeEntrada = importeEntrada;
	}

	public ReporteCobranzaPicosFinMesSqlFilter() {
	
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlReporteCobranzaPicosFinMes.class);
		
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
		stringSqlQuery.append("	rownum identificador ");
		stringSqlQuery.append("	,o.id_oper  ");
		stringSqlQuery.append("	,o.numero_contrato ");
		stringSqlQuery.append("	,nvl(vw_pro.nombre,'')||' '||nvl(vw_pro.paterno,'')||' '||nvl(vw_pro.MATERNO,'') nombre_completo ");
		stringSqlQuery.append("	,BASE.banco ");
		stringSqlQuery.append("	,to_char(last_day(ADD_MONTHS(sysdate,-1)),'dd/mm/yyyy') FECHA ");
		stringSqlQuery.append("	,BASE.tipo_aplicacion_pago tipo_aplicacion ");
		stringSqlQuery.append("	,BASE.pendiente_total ");
		stringSqlQuery.append("	,BASE.BUCKET ");
		stringSqlQuery.append("	,propi.DESCRIPCION propietario ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {

		stringSqlQuery.append("	from operaciones o ");
		stringSqlQuery.append("	inner join FMATF_T_CAT_PROPIETARIO propi on o.id_propietario = propi.id_propietario ");
		stringSqlQuery.append("	inner join vw_clientes_prospecto vw_pro on o.id_pros_oper = vw_pro.id_pros_oper ");
		stringSqlQuery.append("	inner join ( ");
		stringSqlQuery.append("	select  ");
		stringSqlQuery.append("	dd.id_oper  ");
		stringSqlQuery.append("	,'BBVA BANCOMER PAGOS' banco ");
		stringSqlQuery.append("	,NULL FECHA ");
		stringSqlQuery.append("	,'ORDINARIO' tipo_aplicacion_pago ");
		stringSqlQuery.append("	,(nvl(mensualidad,0) + nvl(covid_deber.comision,0) + nvl(covid_deber.iva_comision,0)) - ");
		stringSqlQuery.append("	(nvl(dd.pago_nominal,0) + nvl(covid_cobrado.comision,0) + nvl(covid_cobrado.iva_comision,0)) pendiente_total ");
		stringSqlQuery.append("	,ca.ID_CARTERA ");
		stringSqlQuery.append("	,ca.DESCRIPCION BUCKET ");
		stringSqlQuery.append("	,ria.numero_recibo   ");
		stringSqlQuery.append("	,nvl(mensualidad,0) mensualidad  ");
		stringSqlQuery.append("	,nvl(dd.pago_nominal,0) pago_nominal  ");
		stringSqlQuery.append("	,(nvl(mensualidad,0)) - (nvl(dd.pago_nominal,0)) pendiente_nominal  ");
		stringSqlQuery.append("	,nvl(pena.debe_moratorio,0) + nvl(pena.debe_iva_motarorio,0) debe_moratorio ");
		stringSqlQuery.append("	,dd.pago_moratorio  ");
		stringSqlQuery.append("	,nvl(covid_deber.comision,0) + nvl(covid_deber.iva_comision,0)  debe_covid ");
		stringSqlQuery.append("	,nvl(covid_cobrado.comision,0) + nvl(covid_cobrado.iva_comision,0) pago_covid ");
		stringSqlQuery.append("	,nvl(mensualidad,0) + nvl(pena.debe_moratorio,0) + nvl(pena.debe_iva_motarorio,0) + nvl(covid_deber.comision,0) + nvl(covid_deber.iva_comision,0) total_deber ");
		stringSqlQuery.append("	,nvl(dd.pago_nominal,0) + nvl(dd.pago_moratorio,0) +  nvl(covid_cobrado.comision,0) + nvl(covid_cobrado.iva_comision,0) total_pagado ");

		stringSqlQuery.append("	from VW_TABLA_AMORTIZA dd ");
		stringSqlQuery.append("	inner join detalle_cartera deta on dd.id_oper = deta.id_oper  ");
		stringSqlQuery.append("	inner join rel_detalle_cartera rela on dd.id_oper = rela.id_oper and deta.id_cobranza = rela.id_cobranza  ");
		stringSqlQuery.append("	inner join fmatf_t_historico_cartera h on deta.id_cobranza = h.id_cobranza and h.activa = 'S'  ");
		stringSqlQuery.append("	inner join cartera ca on deta.id_cartera = ca.id_cartera ");

		stringSqlQuery.append("	left join ( ");
		stringSqlQuery.append("	Select  ");
		stringSqlQuery.append("	Id_Oper ");
		stringSqlQuery.append("	, Max(Id_Penalizacion) Id_Penalizacion ");
		stringSqlQuery.append("	, Aux_1 ");
		stringSqlQuery.append("	, Sum(Importe) debe_moratorio ");
		stringSqlQuery.append("	, Sum(Iva)     debe_iva_motarorio  ");
		stringSqlQuery.append("	From Penalizaciones Ip  ");
		stringSqlQuery.append("	group by Id_Oper, Aux_1  ");
		stringSqlQuery.append("	)pena on pena.id_oper = dd.id_oper and pena.aux_1 = dd.numero_recibo  ");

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
		stringSqlQuery.append("	)covid_cobrado on covid_cobrado.id_oper = dd.id_oper and covid_cobrado.recibo = dd.numero_recibo ");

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
		stringSqlQuery.append("	)covid_deber on covid_deber.id_oper = dd.id_oper and covid_deber.recibo = dd.numero_recibo  ");

		stringSqlQuery.append("	inner join ( ");
		stringSqlQuery.append("	select a.id_oper  ");
		stringSqlQuery.append("	, min(a.fecha_fin + 1) fecha_exigibilidad ");
		stringSqlQuery.append("	, min(a.numero_recibo) numero_recibo ");
		stringSqlQuery.append("	, MONTHS_BETWEEN(ADD_MONTHS((select conta.fecha_inicio from VW_FECHA_PERIODO_CONTA conta where conta.abierto = 'S'),-2) ");
		stringSqlQuery.append("	,min(a.fecha_fin)) meses_vencimiento  ");
		stringSqlQuery.append("	from  amortizaciones a  ");
		stringSqlQuery.append("	inner join operaciones op on a.id_oper = op.id_oper  ");
		stringSqlQuery.append("	inner join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper and po.cve_status in (7,8,19,20,23,25,31)          ");
		stringSqlQuery.append("	left outer join (  ");
		stringSqlQuery.append("	select ca.id_oper, ca.numero_recibo  ");
		stringSqlQuery.append("	, sum(ca.amortizacion) capital  ");
		stringSqlQuery.append("	, sum(ca.interes) interes  ");
		stringSqlQuery.append("	, sum(ca.iva) iva  ");
		stringSqlQuery.append("	from cobros_amortizacion ca  ");
		stringSqlQuery.append("	inner join det_cobros dc on ca.id_det_cobro = dc.id_det_cobro  ");
		stringSqlQuery.append("	inner join cobros c on dc.id_cobro = c.id_cobro and trunc(c.fecha_cobro) <= (select conta.fecha_inicio from VW_FECHA_PERIODO_CONTA conta where conta.abierto = 'S')   ");
		stringSqlQuery.append("	group by ca.id_oper, ca.numero_recibo  ");
		stringSqlQuery.append("	) cobros_a on cobros_a.id_oper = a.id_oper and cobros_a.numero_recibo = a.numero_recibo  ");
		stringSqlQuery.append("	where round(nvl(cobros_a.capital,0) + nvl(cobros_a.interes,0) + nvl(cobros_a.iva,0) ,2) <  ");
		stringSqlQuery.append("	round(nvl(a.amortizacion,0) + nvl(a.interes,0) + nvl(a.iva,0) + nvl(a.extra,0),2)  ");
		stringSqlQuery.append("	group by a.id_oper  ");
		stringSqlQuery.append("	) ria on dd.id_oper = ria.id_oper and ria.numero_recibo = dd.numero_recibo ");
		stringSqlQuery.append("	where (nvl(dd.mensualidad,0) + nvl(covid_deber.comision,0) + nvl(covid_deber.iva_comision,0) ) - ");
		stringSqlQuery.append("	( nvl(dd.pago_nominal,0) +  nvl(covid_cobrado.comision,0) + nvl(covid_cobrado.iva_comision,0)  ) > 0.1  ");
		stringSqlQuery.append("	and dd.fecha_fin + 1 < sysdate     ");
		stringSqlQuery.append("	and ca.id_cartera = "+getIdCartera()+" ");

		stringSqlQuery.append("	)BASE on BASE.id_oper = o.id_oper ");
		
		stringSqlQuery.append("	where BASE.pendiente_total <= "+getImporteEntrada()+" ");

		
		
	}

	public Long getIdCartera() {
		return idCartera;
	}

	public void setIdCartera(Long idCartera) {
		this.idCartera = idCartera;
	}

	public Double getImporteEntrada() {
		return importeEntrada;
	}

	public void setImporteEntrada(Double importeEntrada) {
		this.importeEntrada = importeEntrada;
	}
	
}
