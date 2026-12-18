package finanmadrid.persistencia.filters.procesos.comisiones;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.beans.comision.ConsultaComisionistasBean;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlConsultaComisionistas;

public class ConsultaComisionistasSqlFilter  extends SqlFilter{
	private ConsultaComisionistasBean consultaComisionistasBean;
	
	public ConsultaComisionistasSqlFilter(ConsultaComisionistasBean consultaComisionistasBean) {
		this.consultaComisionistasBean = consultaComisionistasBean;
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlConsultaComisionistas.class);
		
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

		stringSqlQuery.append("	select op.id_oper ");
		stringSqlQuery.append("	,op.numero_contrato ");
		stringSqlQuery.append("	,TO_DATE(op.fecha_activacion, 'dd/mm/rrrr') fecha_activacion ");
		stringSqlQuery.append("	,vcp.nombre || ' ' || vcp.paterno || ' ' || vcp.materno cliente ");
		stringSqlQuery.append("	,pre.nombre || ' ' || pre.paterno || ' ' || pre.materno prescriptor ");
		stringSqlQuery.append("	,ase.nombre || ' ' || ase.paterno || ' ' || ase.materno asesor ");
		stringSqlQuery.append("	,ofi.nombre || ' ' || ofi.paterno || ' ' || ofi.materno oficina ");
		stringSqlQuery.append("	,tar.nombre tarifa ");
		stringSqlQuery.append("	,ct.tasa_base tasa ");
		stringSqlQuery.append("	,ct.comision_prescriptor ");
		stringSqlQuery.append("	,c.plazo plazo_final ");
		stringSqlQuery.append("	,nvl(vmf.monto, 0) monto_financiado ");
		stringSqlQuery.append("	,nvl(op.comision_cedida, 0) comision_cedida ");
		stringSqlQuery.append("	,cc.nombre || ' ' || cc.paterno || ' ' || cc.materno comisionista ");
		stringSqlQuery.append("	, pago.fecha_pago ");
		stringSqlQuery.append("	, nvl(pago.IMPORTE_PAGO, 0) importe_pago ");
		stringSqlQuery.append("	,accs.descripcion_auto ");
		stringSqlQuery.append("	,accs.monto_auto ");
		stringSqlQuery.append("	,accs.descripcion_Segvida ");
		stringSqlQuery.append("	,accs.monto_Segvida ");
		stringSqlQuery.append("	,accs.descripcion_SegAuto ");
		stringSqlQuery.append("	,accs.monto_SegAuto ");
		stringSqlQuery.append("	,accs.descripcion_ComiApe ");
		stringSqlQuery.append("	,accs.monto_ComiApe ");
		stringSqlQuery.append("	,accs.monto_GaraExt ");
		stringSqlQuery.append("	,accs.monto_Accesorios ");
		
		stringSqlQuery.append("	,case when vc.importe_pagado=0 then 0 else (pago.IMPORTE_PAGO / vc.importe_pagado) * 100 end porcentaje ");
		
		
		

	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {

		stringSqlQuery.append("	from operaciones op ");
		stringSqlQuery.append("	left outer join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper ");
		stringSqlQuery.append("	left outer join vw_clientes_prospecto vcp on op.ID_PROS_OPER = vcp.ID_PROS_OPER ");
		stringSqlQuery.append("	left outer join datos_per_niveles pre on po.id_datos_per_nivel = pre.id_datos_per_nivel ");
		stringSqlQuery.append("	left outer join ( ");
		stringSqlQuery.append("	select dp1.id_datos_per_nivel, dp1.id_nivel_1, dp1.rfc, dp1.nombre, dp1.paterno, dp1.materno ");
		stringSqlQuery.append("	from Datos_Per_Niveles dp1 ");
		stringSqlQuery.append("	where dp1.id_nivel_2 is null ");
		stringSqlQuery.append("	and dp1.id_nivel_3 is null ");
		stringSqlQuery.append("	and dp1.id_nivel_4 is null ");
		stringSqlQuery.append("	and dp1.id_nivel_5 is null ");
		stringSqlQuery.append("	) ofi on ofi.id_nivel_1 = pre.id_nivel_1 ");
		stringSqlQuery.append("	left outer join (select dp.id_datos_per_nivel, ");
		stringSqlQuery.append("	dp.id_nivel_1, ");
		stringSqlQuery.append("	dp.id_nivel_2, ");
		stringSqlQuery.append("	dp.rfc, ");
		stringSqlQuery.append("	dp.nombre, ");
		stringSqlQuery.append("	dp.paterno, ");
		stringSqlQuery.append("	dp.materno ");
		stringSqlQuery.append("	from Datos_Per_Niveles dp ");
		stringSqlQuery.append("	where dp.id_nivel_3 is null ");
		stringSqlQuery.append("	and dp.id_nivel_4 is null ");
		stringSqlQuery.append("	and dp.id_nivel_5 is null ");
		stringSqlQuery.append("	) ase on ase.id_nivel_1 = pre.id_nivel_1 and ase.id_nivel_2 = pre.id_nivel_2 ");
		stringSqlQuery.append("	left outer join vw_monto_financiado vmf on op.ID_PROS_OPER = vmf.id_pros_oper ");
		stringSqlQuery.append("	left outer join prospecto p on op.id_pros_oper = p.id_pros_oper and p.tipo_accesorio = 8 and p.status_activo = 'S' ");
		stringSqlQuery.append("	left outer join cotizaciones c on p.id_accesorio = c.id_cotizacion ");
		stringSqlQuery.append("	left outer join condiciones_tarifa ct on c.id_condicion = ct.id_condicion ");
		stringSqlQuery.append("	left outer join cat_tarifas tar on ct.cve_tarifa = tar.cve_tarifa ");
		stringSqlQuery.append("	left outer join rel_comisionista_operaciones rco on op.id_oper = rco.id_oper ");
		stringSqlQuery.append("	left outer join cat_comisionistas cc on rco.id_comisionista = cc.id_comisionista ");
		stringSqlQuery.append("	left outer join pago_comisiones pago on cc.id_comisionista = pago.id_comisionista and op.id_oper = pago.id_oper ");
		stringSqlQuery.append("	left outer join vw_comision_pagado vc on op.id_oper = vc.id_oper ");
		stringSqlQuery.append("	left outer join ( ");
		stringSqlQuery.append("	select v.id_pros_oper ");
		stringSqlQuery.append("	,max(case when coa.id_opcion_accesorio = 1 then caf.descripcion end) descripcion_auto  ");
		stringSqlQuery.append("	,max(case when coa.id_opcion_accesorio = 1 then rmc.monto end)       monto_auto ");
		stringSqlQuery.append("	,max(case when coa.id_opcion_accesorio = 2 then caf.descripcion end) descripcion_Segvida ");
		stringSqlQuery.append("	,max(case when coa.id_opcion_accesorio = 2 then rmc.monto end)       monto_Segvida ");
		stringSqlQuery.append("	,max(case when coa.id_opcion_accesorio = 3 then caf.descripcion end) descripcion_SegAuto ");
		stringSqlQuery.append("	,max(case when coa.id_opcion_accesorio = 3 then rmc.monto end)       monto_SegAuto ");
		stringSqlQuery.append("	,max(case when coa.id_opcion_accesorio = 4 then caf.descripcion end) descripcion_ComiApe        ");
		stringSqlQuery.append("	,max(case when coa.id_opcion_accesorio = 4 then rmc.monto end)       monto_ComiApe ");
		stringSqlQuery.append("	,max(case when coa.id_opcion_accesorio = 6 then rmc.monto end)       monto_GaraExt ");
		stringSqlQuery.append("	,max(case when coa.id_opcion_accesorio = 7 then rmc.monto end)       monto_Accesorios ");
		
		stringSqlQuery.append("	from Vw_Pros_Vehiculo_Cotizacion v ");
		stringSqlQuery.append("	left outer join Residencia_Movtos_Cotizacion rmc on v.id_cotizacion = rmc.id_cotizacion ");
		stringSqlQuery.append("	left outer join cat_opciones_accesorios coa on rmc.id_opcion_accesorio = coa.id_opcion_accesorio ");
		stringSqlQuery.append("	left outer join cat_accesorios_financiados caf on coa.id_accesorio_financiado = caf.id_accesorio_financiado ");
		stringSqlQuery.append("	group by v.id_pros_oper ");
		stringSqlQuery.append("	)  accs on op.id_pros_oper = accs.id_pros_oper  ");
		stringSqlQuery.append(" where op.id_oper is not null  and pago.aux = 1 ");

	if(consultaComisionistasBean.getFechaI() != "")
		{	
			if(consultaComisionistasBean.getFechaI() != null){
				stringSqlQuery.append(" and pago.fecha_pago > to_date('"+consultaComisionistasBean.getFechaI()+"','DD/MM/YYYY HH24:MI')  ");
			}
		}
		if(consultaComisionistasBean.getFechaF() != "")
		{	
			if(consultaComisionistasBean.getFechaF() != null){
				stringSqlQuery.append(" and pago.fecha_pago < to_date('"+consultaComisionistasBean.getFechaF()+"','DD/MM/YYYY HH24:MI')  ");
			}
		}
		if(consultaComisionistasBean.getNombreComi() != ""){
			stringSqlQuery.append(" and cc.nombre like '%"+consultaComisionistasBean.getNombreComi()+"%' ");
		}
		if(consultaComisionistasBean.getPaternoComi()  != ""){
			stringSqlQuery.append(" and cc.paterno like '%"+consultaComisionistasBean.getPaternoComi() +"%' ");
		}
		if(consultaComisionistasBean.getMaternoComi() != ""){
			stringSqlQuery.append(" and cc.materno like '%"+consultaComisionistasBean.getMaternoComi()+"%' ");
		}
		if(consultaComisionistasBean.getNombrePres() != ""){
			stringSqlQuery.append(" and pre.nombre like '%"+consultaComisionistasBean.getNombrePres()+"%' ");
		}
		if(consultaComisionistasBean.getMaternoPres() != ""){
			stringSqlQuery.append(" and pre.materno like '%"+consultaComisionistasBean.getMaternoPres()+"%' ");
		}
		if(consultaComisionistasBean.getPaternoPres() != ""){
			stringSqlQuery.append(" and pre.paterno like '%"+consultaComisionistasBean.getPaternoPres()+"%' ");
		}
		if(consultaComisionistasBean.getContrato() != ""){
			stringSqlQuery.append(" and op.numero_contrato like '%"+consultaComisionistasBean.getContrato()+"%' ");
		}
		stringSqlQuery.append(" order by op.fecha_activacion desc ");
	}

	public ConsultaComisionistasBean getConsultaComisionistasBean() {
		return consultaComisionistasBean;
	}

	public void setConsultaComisionistasBean(ConsultaComisionistasBean consultaComisionistasBean) {
		this.consultaComisionistasBean = consultaComisionistasBean;
	}

	
	

}
