package finanmadrid.persistencia.filters.credito;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlConsultaRepetitivos;

public class ConsultarRepetitivoEnTripartitoSqlFilter extends SqlFilter {
	private Long idPersona;
	private String estatusCadena;
	
	public ConsultarRepetitivoEnTripartitoSqlFilter(Long idPersona, String estatusCadena) {
		super();
		this.idPersona = idPersona;
		this.estatusCadena = estatusCadena;
	}

	public ConsultarRepetitivoEnTripartitoSqlFilter() {
		super();
	}
	

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append("	select   ");
		stringSqlQuery.append("	fi.id_persona  ");

		stringSqlQuery.append("	,liquida.conteo_liquida  ");
		stringSqlQuery.append("	,tres.conteo_tres_meses  ");
		stringSqlQuery.append("	,amortizados.contar_solicitudes  ");
		stringSqlQuery.append("	,amortizados.conteo_amortiza_mas_de_doce  ");
		
		stringSqlQuery.append("	,case when nvl(liquida.conteo_liquida,0) >= 1 then 'SI' else 'NO' end  conteo_liquida_result  ");
		stringSqlQuery.append("	,case when nvl(amortizados.contar_solicitudes,0) >= 2 and nvl(tres.conteo_tres_meses,0) in(1,2,3) then 'SI' else 'NO' end  conteo_tres_meses_result  ");
		stringSqlQuery.append("	,case when nvl(amortizados.contar_solicitudes,0) >= 2 and nvl(amortizados.conteo_amortiza_mas_de_doce,0) >= 1 then 'SI' else 'NO' end doce_meses_result  ");		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {

		stringSqlQuery.append("	from fisicas fi  ");
		stringSqlQuery.append("	left join(  ");
		stringSqlQuery.append("	select   ");
		stringSqlQuery.append("	count(vww.id_persona)conteo_liquida  ");
		stringSqlQuery.append("	,vww.id_persona  ");
		stringSqlQuery.append("	,vww.rfc  ");
		stringSqlQuery.append("	from operaciones o  ");
		stringSqlQuery.append("	inner join prospecto_operaciones pro on o.id_pros_oper = pro.id_pros_oper  ");
		stringSqlQuery.append("	inner join vw_clientes_prospecto vww on o.id_pros_oper = vww.id_pros_oper  ");
		stringSqlQuery.append("	where pro.cve_status in(9,18,21)  ");
		stringSqlQuery.append("	and vww.tp = 1  ");
		stringSqlQuery.append("	group by vww.id_persona,vww.rfc  ");
		stringSqlQuery.append("	order by vww.id_persona desc  ");
		stringSqlQuery.append("	)liquida on fi.id_persona = liquida.id_persona  ");
		stringSqlQuery.append("	left join(  ");
		stringSqlQuery.append("	select   ");
		stringSqlQuery.append("	fi.id_persona  ");
		stringSqlQuery.append("	,min(unir.conteo_tres_meses) conteo_tres_meses  ");
		stringSqlQuery.append("	from fisicas fi  ");
		stringSqlQuery.append("	left join(  ");
		stringSqlQuery.append("	select   ");
		stringSqlQuery.append("	count(*) conteo_tres_meses  ");
		stringSqlQuery.append("	,vww.id_persona  ");
		stringSqlQuery.append("	from VW_TABLA_AMORTIZA ext  ");
		stringSqlQuery.append("	inner join operaciones o on ext.id_oper = o.id_oper  ");
		stringSqlQuery.append("	inner join vw_clientes_prospecto vww on o.id_pros_oper = vww.id_pros_oper  ");
		stringSqlQuery.append("	and vww.tp = 1  ");
		stringSqlQuery.append("	where ext.desc_status_recibo != 'Pagado'  ");
		stringSqlQuery.append("	group by ext.id_oper,vww.id_persona  ");
		stringSqlQuery.append("	)unir on fi.id_persona = unir.id_persona  ");
		stringSqlQuery.append("	group by fi.id_persona  ");
		stringSqlQuery.append("	)tres on fi.id_persona = tres.id_persona    ");
		stringSqlQuery.append("	left join(  ");
		stringSqlQuery.append("	select   ");
		stringSqlQuery.append("	fi.id_persona  ");
		stringSqlQuery.append("	,solici.contar_solicitudes  ");
		stringSqlQuery.append("	,doce_meses.conteo_amortiza_mas_de_doce  ");
		stringSqlQuery.append("	from fisicas fi  ");
		stringSqlQuery.append("	left join(  ");
		stringSqlQuery.append("	select   ");
		stringSqlQuery.append("	vww.id_persona  ");
		stringSqlQuery.append("	,count(*) contar_solicitudes  ");
		stringSqlQuery.append("	from vw_clientes_prospecto vww  ");
		stringSqlQuery.append("	inner join prospecto_operaciones pro on vww.id_pros_oper = pro.id_pros_oper  ");
		stringSqlQuery.append("	where vww.tp = 1  ");
		stringSqlQuery.append("	and pro.cve_status in("+estatusCadena+") ");
		stringSqlQuery.append("	group by vww.id_persona  ");
		stringSqlQuery.append("	)solici on fi.id_persona = solici.id_persona  ");
		stringSqlQuery.append("	left join(  ");
		stringSqlQuery.append("	select   ");
		stringSqlQuery.append("	count(*) conteo_amortiza_mas_de_doce  ");
		stringSqlQuery.append("	,vww.id_persona  ");
		stringSqlQuery.append("	from vw_clientes_prospecto vww  ");
		stringSqlQuery.append("	inner join(  ");
		stringSqlQuery.append("	select   ");
		stringSqlQuery.append("	count(*) conteo_amortizados_recibos  ");
		stringSqlQuery.append("	,aa.id_oper  ");
		stringSqlQuery.append("	,vww.id_persona  ");
		stringSqlQuery.append("	,vww.rfc  ");
		stringSqlQuery.append("	,vww.id_pros_oper  ");
		stringSqlQuery.append("	from amortizaciones aa  ");
		stringSqlQuery.append("	inner join operaciones o on aa.id_oper = o.id_oper  ");
		stringSqlQuery.append("	inner join vw_clientes_prospecto vww on o.id_pros_oper = vww.id_pros_oper  ");
		stringSqlQuery.append("	where trunc(aa.fecha_fin+1) <= trunc(sysdate)  ");
		stringSqlQuery.append("	and vww.tp = 1  ");
		stringSqlQuery.append("	having count(*) >= 12   ");
		stringSqlQuery.append("	group by aa.id_oper,vww.id_persona,vww.rfc,vww.id_pros_oper  ");
		stringSqlQuery.append("	)conteo_amortiza on vww.id_persona =conteo_amortiza.id_persona and vww.id_pros_oper =conteo_amortiza.id_pros_oper  ");
		stringSqlQuery.append("	where vww.tp = 1  ");
		stringSqlQuery.append("	group by vww.id_persona  ");
		stringSqlQuery.append("	)doce_meses on fi.id_persona = doce_meses.id_persona  ");
		stringSqlQuery.append("	)amortizados on fi.id_persona = amortizados.id_persona      ");
		stringSqlQuery.append("	where fi.id_persona =   "+idPersona+"  ");
		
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
		query.addEntity(SqlConsultaRepetitivos.class);

	}
	
}
