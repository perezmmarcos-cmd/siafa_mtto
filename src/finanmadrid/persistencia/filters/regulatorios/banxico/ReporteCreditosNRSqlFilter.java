package finanmadrid.persistencia.filters.regulatorios.banxico;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportesCIBanco.ReporteBIBM;
/***
 * @author jeanvega
 **/
public class ReporteCreditosNRSqlFilter extends SqlFilter {
	private Long periodo;
	private int propietario;
//	private String fechaAct;
	
	public ReporteCreditosNRSqlFilter(Long periodo, int propietario, String fechaAct) {
		this.periodo = periodo;
		this.propietario= propietario;
//		this.fechaAct = fechaAct;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("SELECT CASE WHEN vh.usado = 'S' THEN 300 ELSE 100 END c1_id_producto ");
		stringSqlQuery.append(", rep.num_contrato c2_num_contrato  ");
		stringSqlQuery.append(", rep.NUM_CTE c3_num_cliente  ");
		stringSqlQuery.append(", (CASE  WHEN (rst.folio_credito_reestructura IS NOT NULL) THEN '200' ELSE '050' END) c4_reestructura  ");
		stringSqlQuery.append(", to_char(opers.FECHA_ACTIVACION,'yyyy/mm/dd') c5_fecha_reg  ");
		stringSqlQuery.append(", to_char(FECHA_VTO,'yyyy/mm/dd') c6_fecha_vto  ");
		stringSqlQuery.append(", '50' c7_periodos  ");
		stringSqlQuery.append(", rep.VIGENCIA c8_plazo_total  ");
		stringSqlQuery.append(", IMPORTE_FINANCIADO c9_importe_credito  ");
		
		stringSqlQuery.append(", rep.vbf c10_VB  ");
		
		stringSqlQuery.append(", ct.TASA_BASE c11_tasa_interes  ");
		stringSqlQuery.append(", CASE WHEN cot.DOMICILIADO = 'S' THEN '10' ELSE '80' END c12_mecanismo_pago  ");
		stringSqlQuery.append(", dom.cp c13_cp  ");
		stringSqlQuery.append(", to_char(vfpc.Fecha_fin,'yyyy/MM/dd') c14_fecha_corte  ");
		stringSqlQuery.append(", months_between(FECHA_VTO - 1,vfpc.Fecha_fin) c15_plazo_remanente  ");
		stringSqlQuery.append(", cartera_total c16_saldo_credito ");
		stringSqlQuery.append(", EXIGIBLE_SP_T0 c17_monto_exigible ");
		stringSqlQuery.append(", PAGO_T0 c18_pago_realizado ");
		stringSqlQuery.append(", PORC_PAGO  c19_promedio_porcentaje_pago ");
		stringSqlQuery.append(", DIAS_ATRASO c20_dias_atraso ");
		stringSqlQuery.append(", ATR c21_atr ");
		stringSqlQuery.append(", 0 c22_max_numero_atrasos ");
		stringSqlQuery.append(", 0 c23_indicador_retraso ");
		stringSqlQuery.append(", rep.PPA c24_suma_exigibles_teoricos ");
		
		stringSqlQuery.append(", 40 c25_tipo_garantia ");
		
		stringSqlQuery.append(", rep.vbf c26_importe_garantia ");
		
		stringSqlQuery.append(", rug.id_garantia c27_reg_garantias_mob ");
		stringSqlQuery.append(", rep.PI c28_pi ");
		stringSqlQuery.append(", rep.SP c29_sp_no_cubierta ");
		stringSqlQuery.append(", 60 c30_sp_cubierta  ");
		stringSqlQuery.append(", rep.EI_EXPUESTO c31_exp_incumplimiento_pnoc  ");
		stringSqlQuery.append(", rep.EI_CUBIERTO c32_exp_incumplimiento_pc  ");
		stringSqlQuery.append(", rep.MONTO_RESERVA c33_monto_reserva  ");
		stringSqlQuery.append(", CASE WHEN atr > 3 THEN 5 ELSE 1 END c34_clasificacion_credito  ");
		stringSqlQuery.append(", 0 c35_qcbd  ");
		
		stringSqlQuery.append(", CASE WHEN racr.nombre LIKE '%FINANMADRID%' THEN CASE  ");
		stringSqlQuery.append("	 WHEN (racr.puesto LIKE '%RESPONSABLE%') OR (racr.puesto like '%DIRECTOR%') OR (racr.puesto like '%GERENTE%') THEN 7 ELSE 5 END  ");
		stringSqlQuery.append("	 ELSE 1 END c36_rel_acreditado ");		
		stringSqlQuery.append(", buro.num_control_bc c37_clave_consulta ");		
		stringSqlQuery.append(", 0 c38_metodologia ");
		stringSqlQuery.append(", 0 c39_pi_interna ");
		stringSqlQuery.append(", 0 c40_severidad_perd_interna ");
		stringSqlQuery.append(", 0 c41_exp_incumplimiento_interna ");
		stringSqlQuery.append(", 0 c42_MR_constituir ");
		stringSqlQuery.append(", nvl(paf.Auto,0) +  nvl(paf.Localizador,0) +  nvl(paf.Garantia_Extendida,0) +  nvl(paf.Accesorios,0) c43_aforo ");
		stringSqlQuery.append(", cot.enganche c44_enganche  ");
		
		stringSqlQuery.append(", rep.vbf c45_valor_total_bien  ");
		
		stringSqlQuery.append(", ROUND(case when cat.cat >=55 then 54.9 else cat.cat*100 end,1) c46_cat_calculado  ");
		stringSqlQuery.append(", ROUND((((100 * paf.Auto / vmf.monto) * rep.Exigible_sp_T0) / 100),2) c47_monto_exigible_ssyc  ");
		stringSqlQuery.append(", 1 c48_catalogo_calculo_cat  ");
		stringSqlQuery.append(", segs.monto_vida c49_prima_seg_obligatorio ");
		stringSqlQuery.append(", segs.monto_auto c50_prima_seg_daño ");
	}
	
	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("FROM FMATF_T_EST_RESERV_PREV rep   ");
		stringSqlQuery.append("INNER JOIN operaciones opers  ON opers.NUMERO_CONTRATO=rep.NUM_CONTRATO ");
		stringSqlQuery.append("INNER JOIN PROSPECTO pros ON pros.ID_PROS_OPER = opers.ID_PROS_OPER ");
		stringSqlQuery.append("INNER JOIN COTIZACIONES cot ON cot.ID_COTIZACION = pros.ID_ACCESORIO AND pros.STATUS_ACTIVO='S' AND pros.ID_ROL = 8 and pros.tipo_accesorio = 8 ");
		stringSqlQuery.append("INNER JOIN condiciones_tarifa ct ON ct.id_condicion = cot.id_condicion     ");
		stringSqlQuery.append("INNER JOIN vw_monto_financiado vmf on vmf.id_pros_oper = pros.id_pros_oper  ");
		stringSqlQuery.append("INNER JOIN (    ");
		stringSqlQuery.append("   SELECT  pros.id_pros_oper, d.CP    ");
		stringSqlQuery.append("   FROM PROSPECTO pros    ");
		stringSqlQuery.append("   INNER JOIN DOMICILIOS d ON d.ID_DOMICILIO = pros.ID_ACCESORIO AND pros.STATUS_ACTIVO = 'S' AND pros.ID_ROL = 1    ");
		stringSqlQuery.append("   WHERE pros.TIPO_ACCESORIO = 1    ");
		stringSqlQuery.append(") dom ON dom.id_pros_oper = pros.ID_PROS_OPER    ");
		stringSqlQuery.append("INNER JOIN prospecto_operaciones po ON po.id_pros_oper=opers.id_pros_oper    ");
		stringSqlQuery.append("INNER JOIN vw_pros_vehiculo_cotizacion vpvc on vpvc.id_pros_oper=opers.id_pros_oper   ");
		stringSqlQuery.append("INNER JOIN vehiculos vh on vh.id_vehiculo=vpvc.id_vehiculo   ");
		stringSqlQuery.append("LEFT JOIN fmatf_t_garantia_rugm rug on rug.id_oper=opers.id_oper            ");
		stringSqlQuery.append("LEFT JOIN(   ");
		stringSqlQuery.append("    SELECT em.nombre,em.puesto,p.id_pros_oper  ");
		stringSqlQuery.append("    FROM prospecto p   ");
		stringSqlQuery.append("    inner join empleos em on em.id_empleo = p.id_accesorio   ");
		stringSqlQuery.append("    WHERE p.tipo_accesorio=3 AND p.status_activo='S' AND p.id_rol = 1 AND em.nombre LIKE '%FINANMADRID%'   ");
		stringSqlQuery.append(") racr ON racr.id_pros_oper = po.id_pros_oper  ");
		stringSqlQuery.append("LEFT JOIN (   ");
		stringSqlQuery.append("	 Select se.numero_contrato folio_credito_original, se.id_oper id_oper_se, cr.numero_contrato folio_credito_reestructura, cr.id_oper id_oper_cr   ");
		stringSqlQuery.append("	 from operaciones ops   ");
		stringSqlQuery.append("	 inner join prospecto pr on pr.id_pros_oper = ops.id_pros_oper   ");
		stringSqlQuery.append("	 inner join (   ");
		stringSqlQuery.append("		   select opr.id_oper,  pr.id_persona , opr.numero_contrato, vh.serie, po.cve_status, opr.id_propietario   ");
		stringSqlQuery.append("		   from operaciones opr   ");
		stringSqlQuery.append("		   inner join prospecto pr on pr.id_pros_oper = opr.id_pros_oper   ");
		stringSqlQuery.append("		   inner join vehiculos vh on  vh.id_vehiculo = pr.id_accesorio    ");
		stringSqlQuery.append("		   inner join prospecto_operaciones po  on po.id_pros_oper = pr.id_pros_oper   ");
		stringSqlQuery.append("		   inner join (   ");
		stringSqlQuery.append("				 select     ");
		stringSqlQuery.append("				 count(vhs.serie) total, vhs.serie    ");
		stringSqlQuery.append("				 from prospecto prp   ");
		stringSqlQuery.append("				 inner join operaciones op on op.id_pros_oper = prp.id_pros_oper   ");
		stringSqlQuery.append("				 inner join vehiculos vhs on vhs.id_vehiculo = prp.id_accesorio    ");
		stringSqlQuery.append("				 inner join prospecto_operaciones po  on po.id_pros_oper = prp.id_pros_oper   ");
		stringSqlQuery.append("				 where  prp.tipo_accesorio = 14   ");
		stringSqlQuery.append("				 and prp.status_activo ='S'   ");
		stringSqlQuery.append("				 and po.CVE_STATUS IN (7, 8, 19, 20, 21, 23, 25, 58)    ");
		stringSqlQuery.append("				 and vhs.serie is not null and vhs.serie not like '%null%'      ");
		stringSqlQuery.append("				 group by vhs.serie    ");
		stringSqlQuery.append("				 order by total desc ");
		stringSqlQuery.append("		   ) series on series.serie = vh.serie and series.total > 1   ");
		stringSqlQuery.append("		   where pr.tipo_accesorio = 14   ");
		stringSqlQuery.append("		   and pr.status_activo ='S'   ");
		stringSqlQuery.append("		   and po.CVE_STATUS IN (7, 8, 19, 20, 21, 23, 25, 58)    ");
		stringSqlQuery.append("		   and vh.serie is not null   ");
		stringSqlQuery.append("		   and vh.serie not like '%null%'   ");
		stringSqlQuery.append("		   order by vh.serie ");
		stringSqlQuery.append("	 ) se on se.id_oper = ops.id_oper and se.id_persona = pr.id_persona              ");
		stringSqlQuery.append("	 inner join (   ");
		stringSqlQuery.append("			 select se.id_oper, se.numero_contrato, se.serie, se.id_persona, pr.tipo_persona, pr.id_pros_oper, se.id_propietario   ");
		stringSqlQuery.append("			 from operaciones ops   ");
		stringSqlQuery.append("			 inner join prospecto pr on pr.id_pros_oper = ops.id_pros_oper   ");
		stringSqlQuery.append("			 inner join (   ");
		stringSqlQuery.append("				   select opr.id_oper,  pr.id_persona , opr.numero_contrato, vh.serie, opr.id_propietario   ");
		stringSqlQuery.append("				   from operaciones opr   ");
		stringSqlQuery.append("				   inner join prospecto pr on pr.id_pros_oper = opr.id_pros_oper   ");
		stringSqlQuery.append("				   inner join vehiculos vh on  vh.id_vehiculo = pr.id_accesorio    ");
		stringSqlQuery.append("				   inner join prospecto_operaciones po  on po.id_pros_oper = pr.id_pros_oper   ");
		stringSqlQuery.append("				   inner join (   ");
		stringSqlQuery.append("						 select count(vhs.serie) total,vhs.serie    ");
		stringSqlQuery.append("						 from prospecto prp   ");
		stringSqlQuery.append("						 inner join operaciones op on op.id_pros_oper = prp.id_pros_oper   ");
		stringSqlQuery.append("						 inner join vehiculos vhs on vhs.id_vehiculo = prp.id_accesorio    ");
		stringSqlQuery.append("						 inner join prospecto_operaciones po  on po.id_pros_oper = prp.id_pros_oper   ");
		stringSqlQuery.append("						 where  prp.tipo_accesorio = 14   ");
		stringSqlQuery.append("						 and prp.status_activo ='S'   ");
		stringSqlQuery.append("						 and po.CVE_STATUS IN (7, 8, 19, 20, 21, 23, 25, 58)    ");
		stringSqlQuery.append("						 and vhs.serie is not null   ");
		stringSqlQuery.append("						 and vhs.serie not like '%null%'      ");
		stringSqlQuery.append("						 group by vhs.serie    ");
		stringSqlQuery.append("						 order by total desc    ");
		stringSqlQuery.append("				   ) series on series.serie = vh.serie and series.total > 1   ");
		stringSqlQuery.append("				   where pr.tipo_accesorio = 14   ");
		stringSqlQuery.append("				   and pr.status_activo ='S'   ");
		stringSqlQuery.append("				   and po.CVE_STATUS IN (7, 8, 19, 20, 21, 23, 25, 58)    ");
		stringSqlQuery.append("				   and vh.serie is not null   ");
		stringSqlQuery.append("				   and vh.serie not like '%null%'      ");
		stringSqlQuery.append("				   order by vh.serie   ");
		stringSqlQuery.append("			 ) se on se.id_oper = ops.id_oper and se.id_persona = pr.id_persona   ");
		stringSqlQuery.append("			 where pr.tipo_accesorio  in ( 4, 9)   ");
		stringSqlQuery.append("	 )  cr on cr.serie = se.serie and cr.id_persona=  se.id_persona and cr.tipo_persona = pr.tipo_persona and cr.id_oper > se.id_oper  ");
		stringSqlQuery.append("	 where pr.tipo_accesorio = 4 and cr.id_propietario=1  ");
		stringSqlQuery.append(") rst ON rst.folio_credito_reestructura = rep.num_contrato   ");
		stringSqlQuery.append("LEFT JOIN vw_pros_accesorios_financiados paf on paf.id_pros_oper = opers.id_pros_oper  ");
		stringSqlQuery.append("LEFT JOIN (  ");
			stringSqlQuery.append("select op.id_pros_oper ");
			stringSqlQuery.append(", sum(nvl(case when rmc.id_opcion_accesorio in (3,8) then rmc.monto else 0 end,0)) monto_auto ");
			stringSqlQuery.append(", sum(nvl(case when rmc.id_opcion_accesorio = 2 then rmc.monto else 0 end,0)) monto_vida ");
			stringSqlQuery.append("from residencia_movtos_cotizacion rmc ");
			stringSqlQuery.append("inner join vw_pros_vehiculo_cotizacion vc on rmc.id_cotizacion = vc.id_cotizacion ");
			stringSqlQuery.append("inner join operaciones op on vc.id_pros_oper = op.id_pros_oper ");
			stringSqlQuery.append("where rmc.id_opcion_accesorio in (2,3,8) ");
			stringSqlQuery.append("group by op.id_pros_oper  ");
		stringSqlQuery.append(") segs on opers.id_pros_oper = segs.id_pros_oper ");
		stringSqlQuery.append("LEFT JOIN ( ");
		// ----------------------------- Número Autenticación ------------------------- 
			stringSqlQuery.append("select p.id_pros_oper ");
			stringSqlQuery.append(", min(ba.fecha_autenticacion) keep (dense_rank last order by ba.fecha_autenticacion) fecha_autenticacion ");
			stringSqlQuery.append(", min(ba.id_estatus_autenticacion) keep (dense_rank last order by ba.fecha_autenticacion) id_estatus_autenticacion ");
			stringSqlQuery.append(", min(ba.num_control_bc) keep (dense_rank last order by ba.fecha_autenticacion) num_control_bc               ");
			stringSqlQuery.append("from buros_autenticados ba ");
			stringSqlQuery.append("inner join prospecto p on ba.id_autenticacion = p.id_accesorio and  p.id_rol = 1 and p.status_activo = 'S' and p.tipo_accesorio = 11 ");
			stringSqlQuery.append("where ba.id_estatus_autenticacion = 1 "); 
			stringSqlQuery.append("group by p.id_pros_oper ");
		stringSqlQuery.append(") buro on opers.id_pros_oper = buro.id_pros_oper 	");
		
		stringSqlQuery.append("left join ( ");
		
			stringSqlQuery.append("select  ccd.id_oper, max(ccd.cat) keep (dense_rank first order by cc.fecha desc) cat "); 
			stringSqlQuery.append("from fmatf_t_calculo_cat_detalle ccd ");
			stringSqlQuery.append("inner join fmatf_t_calculo_cat cc on ccd.id_cat = cc.id_cat "); 
			stringSqlQuery.append("group by ccd.id_oper ");
		stringSqlQuery.append(") cat on opers.id_oper = cat.id_oper ");
		
		stringSqlQuery.append("left join vw_fecha_periodo_conta vfpc on vfpc.ID_PERIODO = :periodo ");
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("WHERE rep.id_propietario = :propietario ");
		stringSqlQuery.append("AND rep.id_periodo = :periodo ");
		stringSqlQuery.append("AND rep.id_tipo_cartera = :tipoCartera ");
		stringSqlQuery.append("order by rep.num_contrato ");
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("propietario", propietario);
		query.setParameter("periodo", periodo);
		query.setParameter("tipoCartera", 1l);
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(ReporteBIBM.class);
	}


}
