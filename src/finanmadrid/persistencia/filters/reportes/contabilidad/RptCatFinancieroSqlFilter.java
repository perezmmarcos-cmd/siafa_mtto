package finanmadrid.persistencia.filters.reportes.contabilidad;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlRptCatFinanciero;

public class RptCatFinancieroSqlFilter extends SqlFilter {
	
	private Long idPeriodo;
	private Long[] idPropietarios;

	public RptCatFinancieroSqlFilter(Long idPeriodo) {
		super();
		this.idPeriodo = idPeriodo;
	}
	
	public RptCatFinancieroSqlFilter(Long idPeriodo, Long... idPropietarios) {
		super();
		this.idPeriodo = idPeriodo;
		this.idPropietarios = idPropietarios;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("	select  ");
		stringSqlQuery.append("	op.id_oper ");
		stringSqlQuery.append("	, to_number(op.numero_contrato) contrato ");
		stringSqlQuery.append("	, catt.descripcion tipo_cartera ");
		stringSqlQuery.append("	, catp.descripcion propietario ");
		stringSqlQuery.append("	, nvl(vwc.nombre,'')||' '||nvl(vwc.paterno,'')||' '||nvl(vwc.materno,'') titular ");
		stringSqlQuery.append("	, cats.descripcion estatus_contrato ");
		stringSqlQuery.append("	, op.fecha_activacion ");
		stringSqlQuery.append("	,nvl(ca.cat*100,cot.cat) cat ");

	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("	from operaciones op ");
		stringSqlQuery.append("	inner join fmatf_t_cat_tipos_cartera catt on op.id_tipo_cartera = catt.id_tipo_cartera ");
		stringSqlQuery.append("	inner join FMATF_T_CAT_PROPIETARIO catp on op.id_propietario = catp.id_propietario ");
		stringSqlQuery.append("	inner join vw_clientes_prospecto vwc on op.id_pros_oper = vwc.ID_PROS_OPER  ");
		stringSqlQuery.append("	inner join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper and  po.cve_status in (7,8,19,20,23,25,9,18,21) ");
		stringSqlQuery.append("	inner join cat_status_operacion cats on po.cve_status = cats.cve_status ");

		stringSqlQuery.append("	inner join vw_pros_vehiculo_cotizacion vpvc on op.id_pros_oper = vpvc.id_pros_oper ");
		stringSqlQuery.append("	inner join cotizaciones cot on vpvc.id_cotizacion = cot.id_cotizacion ");
		stringSqlQuery.append("	left join ( ");
		stringSqlQuery.append("	select ccd.id_oper ");
		stringSqlQuery.append("	, max(ccd.cat) keep (dense_rank last order by cc.fecha) cat ");
		stringSqlQuery.append("	from FMATF_T_CALCULO_CAT_DETALLE ccd ");
		stringSqlQuery.append("	left join FMATF_T_CALCULO_CAT cc on ccd.id_cat = cc.id_cat ");
		stringSqlQuery.append("	where cc.id_periodo <= "+idPeriodo+" ");
		stringSqlQuery.append("	group by ccd.id_oper ");
		stringSqlQuery.append("	) ca on op.id_oper = ca.id_oper ");
		
		if(idPropietarios != null){
			stringSqlQuery.append("	where op.id_propietario in (:idPropietarios)  ");
		}
		
		stringSqlQuery.append("	order by op.fecha_activacion desc ");
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {		
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		if(idPropietarios != null){
			query.setParameterList("idPropietarios", idPropietarios);
		}
		
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlRptCatFinanciero.class);
	}


}
