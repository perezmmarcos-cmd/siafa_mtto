package finanmadrid.persistencia.filters.reportes.contabilidad;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.persistencia.ext.dao.CatParametrosExtDAO;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.reportes.SqlRptFeeDetalle;

/**
 * 
 *  
 * @author 
 *
 */
public class RptFeeDetalleSqlFilter extends SqlFilter {
	private Integer periodoFinal;
	private Long idPropietarios;

	public RptFeeDetalleSqlFilter( Integer periodoFinal, Long idPropietarios) {
		super();
		this.periodoFinal = periodoFinal;
		this.idPropietarios = idPropietarios;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" select op.id_propietario  ");
		stringSqlQuery.append(" , tot.contrato CONTRATO  ");
		stringSqlQuery.append(" , to_char (op.fecha_activacion, 'dd-mm-yyyy' ) FECHA_ACTIVACION  ");
		stringSqlQuery.append(" , cso.descripcion ESTATUS  ");
		stringSqlQuery.append(" , ftcp.descripcion CARTERA  ");
		stringSqlQuery.append(" , vmf.monto MONTO_FINANCIADO  ");
		stringSqlQuery.append(" , vcp.tp  TIPO_PERSONA  ");
		stringSqlQuery.append("   ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-15),'yyyymm') then tot.insoluto else 0 end) t14_insoluto  ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-15),'yyyymm') then tot.exigible_mes else 0 end) t14_exigible   ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-15),'yyyymm') then tot.monto_exigible_acumulado else 0 end) t14_exigible_mas_pendiente   ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-15),'yyyymm') then tot.pago else 0 end) t14_pago   ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-15),'yyyymm') then tot.voluntad_pago else 0 end) t14_vol_pago   ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-15),'yyyymm') then tot.pendiente else 0 end) t14_pendiente   ");
		stringSqlQuery.append("   ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-14),'yyyymm') then tot.insoluto else 0 end) t13_insoluto  ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-14),'yyyymm') then tot.exigible_mes else 0 end) t13_exigible   ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-14),'yyyymm') then tot.monto_exigible_acumulado else 0 end) t13_exigible_mas_pendiente   ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-14),'yyyymm') then tot.pago else 0 end) t13_pago   ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-14),'yyyymm') then tot.voluntad_pago else 0 end) t13_vol_pago   ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-14),'yyyymm') then tot.pendiente else 0 end) t13_pendiente   ");
		stringSqlQuery.append("   ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-13),'yyyymm') then tot.insoluto else 0 end) t12_insoluto  ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-13),'yyyymm') then tot.exigible_mes else 0 end) t12_exigible   ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-13),'yyyymm') then tot.monto_exigible_acumulado else 0 end) t12_exigible_mas_pendiente   ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-13),'yyyymm') then tot.pago else 0 end) t12_pago   ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-13),'yyyymm') then tot.voluntad_pago else 0 end) t12_vol_pago   ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-13),'yyyymm') then tot.pendiente else 0 end) t12_pendiente   ");
		stringSqlQuery.append("   ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-12),'yyyymm') then tot.insoluto else 0 end) t11_insoluto  ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-12),'yyyymm') then tot.exigible_mes else 0 end) t11_exigible   ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-12),'yyyymm') then tot.monto_exigible_acumulado else 0 end) t11_exigible_mas_pendiente   ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-12),'yyyymm') then tot.pago else 0 end) t11_pago   ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-12),'yyyymm') then tot.voluntad_pago else 0 end) t11_vol_pago   ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-12),'yyyymm') then tot.pendiente else 0 end) t11_pendiente   ");
		stringSqlQuery.append("   ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-11),'yyyymm') then tot.insoluto else 0 end) t10_insoluto  ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-11),'yyyymm') then tot.exigible_mes else 0 end) t10_exigible   ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-11),'yyyymm') then tot.monto_exigible_acumulado else 0 end) t10_exigible_mas_pendiente   ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-11),'yyyymm') then tot.pago else 0 end) t10_pago   ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-11),'yyyymm') then tot.voluntad_pago else 0 end) t10_vol_pago   ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-11),'yyyymm') then tot.pendiente else 0 end) t10_pendiente   ");
		stringSqlQuery.append("   ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-10),'yyyymm') then tot.insoluto else 0 end) t9_insoluto  ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-10),'yyyymm') then tot.exigible_mes else 0 end) t9_exigible   ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-10),'yyyymm') then tot.monto_exigible_acumulado else 0 end) t9_exigible_mas_pendiente   ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-10),'yyyymm') then tot.pago else 0 end) t9_pago   ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-10),'yyyymm') then tot.voluntad_pago else 0 end) t9_vol_pago   ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-10),'yyyymm') then tot.pendiente else 0 end) t9_pendiente   ");
		stringSqlQuery.append("   ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-9),'yyyymm') then tot.insoluto else 0 end) t8_insoluto  ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-9),'yyyymm') then tot.exigible_mes else 0 end) t8_exigible   ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-9),'yyyymm') then tot.monto_exigible_acumulado else 0 end) t8_exigible_mas_pendiente   ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-9),'yyyymm') then tot.pago else 0 end) t8_pago   ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-9),'yyyymm') then tot.voluntad_pago else 0 end) t8_vol_pago   ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-9),'yyyymm') then tot.pendiente else 0 end) t8_pendiente   ");
		stringSqlQuery.append("   ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-8),'yyyymm') then tot.insoluto else 0 end) t7_insoluto       ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-8),'yyyymm') then tot.exigible_mes else 0 end) t7_exigible   ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-8),'yyyymm') then tot.monto_exigible_acumulado else 0 end) t7_exigible_mas_pendiente   ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-8),'yyyymm') then tot.pago else 0 end) t7_pago   ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-8),'yyyymm') then tot.voluntad_pago else 0 end) t7_vol_pago   ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-8),'yyyymm') then tot.pendiente else 0 end) t7_pendiente   ");
		stringSqlQuery.append("   ");
		stringSqlQuery.append("   ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-7),'yyyymm') then tot.insoluto else 0 end) t6_insoluto  ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-7),'yyyymm') then tot.exigible_mes else 0 end) t6_exigible   ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-7),'yyyymm') then tot.monto_exigible_acumulado else 0 end) t6_exigible_mas_pendiente   ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-7),'yyyymm') then tot.pago else 0 end) t6_pago   ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-7),'yyyymm') then tot.voluntad_pago else 0 end) t6_vol_pago   ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-7),'yyyymm') then tot.pendiente else 0 end) t6_pendiente   ");
		stringSqlQuery.append("   ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-6),'yyyymm') then tot.insoluto else 0 end) t5_insoluto  ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-6),'yyyymm') then tot.exigible_mes else 0 end) t5_exigible   ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-6),'yyyymm') then tot.monto_exigible_acumulado else 0 end) t5_exigible_mas_pendiente   ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-6),'yyyymm') then tot.pago else 0 end) t5_pago   ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-6),'yyyymm') then tot.voluntad_pago else 0 end) t5_vol_pago   ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-6),'yyyymm') then tot.pendiente else 0 end) t5_pendiente   ");
		stringSqlQuery.append("   ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-5),'yyyymm') then tot.insoluto else 0 end) t4_insoluto  ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-5),'yyyymm') then tot.exigible_mes else 0 end) t4_exigible   ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-5),'yyyymm') then tot.monto_exigible_acumulado else 0 end) t4_exigible_mas_pendiente   ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-5),'yyyymm') then tot.pago else 0 end) t4_pago   ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-5),'yyyymm') then tot.voluntad_pago else 0 end) t4_vol_pago   ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-5),'yyyymm') then tot.pendiente else 0 end) t4_pendiente   ");
		stringSqlQuery.append("   ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-4),'yyyymm') then tot.insoluto else 0 end) t3_insoluto  ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-4),'yyyymm') then tot.exigible_mes else 0 end) t3_exigible   ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-4),'yyyymm') then tot.monto_exigible_acumulado else 0 end) t3_exigible_mas_pendiente   ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-4),'yyyymm') then tot.pago else 0 end) t3_pago   ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-4),'yyyymm') then tot.voluntad_pago else 0 end) t3_vol_pago   ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-4),'yyyymm') then tot.pendiente else 0 end) t3_pendiente   ");
		stringSqlQuery.append("   ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-3),'yyyymm') then tot.insoluto else 0 end) t2_insoluto  ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-3),'yyyymm') then tot.exigible_mes else 0 end) t2_exigible   ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-3),'yyyymm') then tot.monto_exigible_acumulado else 0 end) t2_exigible_mas_pendiente   ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-3),'yyyymm') then tot.pago else 0 end) t2_pago   ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-3),'yyyymm') then tot.voluntad_pago else 0 end) t2_vol_pago   ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-3),'yyyymm') then tot.pendiente else 0 end) t2_pendiente   ");
		stringSqlQuery.append("   ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-2),'yyyymm') then tot.insoluto else 0 end) t1_insoluto  ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-2),'yyyymm') then tot.exigible_mes else 0 end) t1_exigible   ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-2),'yyyymm') then tot.monto_exigible_acumulado else 0 end) t1_exigible_mas_pendiente   ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-2),'yyyymm') then tot.pago else 0 end) t1_pago   ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-2),'yyyymm') then tot.voluntad_pago else 0 end) t1_vol_pago   ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-2),'yyyymm') then tot.pendiente else 0 end) t1_pendiente   ");
		stringSqlQuery.append("   ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-1),'yyyymm') then tot.insoluto else 0 end) t0_insoluto  ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-1),'yyyymm') then tot.exigible_mes else 0 end) t0_exigible   ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-1),'yyyymm') then tot.monto_exigible_acumulado else 0 end) t0_exigible_mas_pendiente   ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-1),'yyyymm') then tot.pago else 0 end) t0_pago   ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-1),'yyyymm') then tot.voluntad_pago else 0 end) t0_vol_pago   ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  to_char(add_months(to_date(cpc.periodo,'yyyymm'),-1),'yyyymm') then tot.pendiente else 0 end) t0_pendiente   ");
		stringSqlQuery.append("   ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  cpc.periodo then tot.insoluto else 0 end) tA_insoluto   ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  cpc.periodo then tot.exigible_mes else 0 end) tA_exigible   ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  cpc.periodo then tot.monto_exigible_acumulado else 0 end) tA_exigible_mas_pendiente  ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  cpc.periodo then tot.pago else 0 end) tA_pago   ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  cpc.periodo then tot.voluntad_pago else 0 end) tA_vol_pago   ");
		stringSqlQuery.append(" , max(case when  tot.periodo =  cpc.periodo then tot.pendiente else 0 end) tA_pendiente   ");
		
		
		
		stringSqlQuery.append(" from operaciones op  ");
		stringSqlQuery.append(" inner join prospecto_operaciones proo on op.id_pros_oper = proo.id_pros_oper  ");
		stringSqlQuery.append(" left join fmatf_t_rel_reestructurados ree on op.id_pros_oper = ree.id_pros_oper   ");
		
		CatParametrosExtDAO dato = new CatParametrosExtDAO();
		CatParametros catParametros= dato.findParam(SiafaConstantes.OMISION_REPORTE_FEE);
		
		if("ACTIVO".equals(catParametros.getValor().trim())){
			stringSqlQuery.append(" inner join fmatf_t_cat_propietario ftcp on op.id_propietario = ftcp.id_propietario  and proo.cve_status not in(16,11,24) ");
		}else{
			stringSqlQuery.append(" inner join fmatf_t_cat_propietario ftcp on op.id_propietario = ftcp.id_propietario ");
		} 
		
		stringSqlQuery.append(" inner join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper   ");
		stringSqlQuery.append(" inner join cat_status_operacion cso on po.cve_status = cso.cve_status  ");
		stringSqlQuery.append(" inner join vw_monto_financiado vmf on op.id_pros_oper = vmf.id_pros_oper  ");
		stringSqlQuery.append(" inner join vw_clientes_prospecto vcp on op.id_pros_oper = vcp.ID_PROS_OPER  ");
		stringSqlQuery.append(" inner join (  ");
		stringSqlQuery.append("              ");
		stringSqlQuery.append("    select t.contrato , t.periodo   ");
		stringSqlQuery.append("    , t.insoluto  ");
		stringSqlQuery.append("    , t.exigible_mes , t.monto_exigible monto_exigible_acumulado   ");
		stringSqlQuery.append("    , t.pago , t.monto_exigible - t.pago pendiente   ");
		stringSqlQuery.append("    , ROUND(CASE WHEN t.monto_exigible = 0 THEN 1  ELSE t.pago / t.monto_exigible END,2) voluntad_pago   ");
		stringSqlQuery.append("    from (   ");
		stringSqlQuery.append("         select ov.contrato , ov.periodo   ");
		stringSqlQuery.append("         , nvl(exg.insoluto,0)  insoluto  ");
		stringSqlQuery.append("         , nvl(exg.mensualidad,0)  exigible_mes   ");
		stringSqlQuery.append("         , nvl(cbr.pago,0) pago   ");
		stringSqlQuery.append("         , nvl(exg.mensualidad,0) + (sum( nvl(exg.mensualidad,0) - nvl(cbr.pago,0)) over (partition by ov.contrato order by ov.periodo asc rows unbounded preceding)  - ( nvl(exg.mensualidad,0) - nvl(cbr.pago,0))) monto_exigible   ");
		stringSqlQuery.append("         from  (   ");
		stringSqlQuery.append("               select v.periodo, op.id_oper, op.contrato   ");
		stringSqlQuery.append("               from (   ");
		stringSqlQuery.append("                    select o.id_oper, to_number(o.numero_contrato) contrato   ");
		stringSqlQuery.append("                    from operaciones o   ");
		stringSqlQuery.append("                    where o.id_propietario > 1  ");
		stringSqlQuery.append("                    ) op , ( select v.ID_PERIODO, v.PERIODO   ");
		stringSqlQuery.append("                            from vw_fecha_periodo_conta v   ");
		stringSqlQuery.append("                            union   ");
		stringSqlQuery.append("                            select 0 ID_PERIODO , '200806' periodo   ");
		stringSqlQuery.append("                            from cat_periodos_contables cpc   ");
		stringSqlQuery.append("                            where cpc.id_periodo = 1  ) v   ");
		stringSqlQuery.append("          ) ov left outer join (   ");
		
		if("ACTIVO".equals(catParametros.getValor().trim())){
			stringSqlQuery.append(" select a.id_oper    ");
			stringSqlQuery.append(" , to_char(case when last_day(a.fecha_fin) <= to_date('30/06/2008','dd/mm/yyyy') then to_date('30/06/2008','dd/mm/yyyy') else last_day(a.fecha_fin) end,'yyyymm') periodo    ");
			stringSqlQuery.append(" , max(a.insoluto) insoluto   ");
			stringSqlQuery.append(" , sum(case when a.fecha_inicio < a.fecha_fin then a.amortizacion + a.extra else 0 end) mensualidad    ");
			stringSqlQuery.append(" from  amortizaciones a    ");
			stringSqlQuery.append(" left join fmatf_t_rel_reestructurados ree on a.id_oper = ree.id_oper ");
			stringSqlQuery.append(" where to_char(ree.fecha,'yyyymm') >  to_char(case when last_day(a.fecha_fin) <= to_date('30/06/2008','dd/mm/yyyy') then to_date('30/06/2008','dd/mm/yyyy') else last_day(a.fecha_fin) end,'yyyymm')  ");
			stringSqlQuery.append(" group by a.id_oper                 ");
			stringSqlQuery.append(" , to_char(case when last_day(a.fecha_fin) <= to_date('30/06/2008','dd/mm/yyyy') then to_date('30/06/2008','dd/mm/yyyy') else last_day(a.fecha_fin) end,'yyyymm')    ");
			stringSqlQuery.append(" UNION  ");
			stringSqlQuery.append(" select a.id_oper    ");
			stringSqlQuery.append(" , to_char(case when last_day(a.fecha_fin) <= to_date('30/06/2008','dd/mm/yyyy') then to_date('30/06/2008','dd/mm/yyyy') else last_day(a.fecha_fin) end,'yyyymm') periodo    ");
			stringSqlQuery.append(" , max(a.insoluto) insoluto   ");
			stringSqlQuery.append(" , sum(case when a.fecha_inicio < a.fecha_fin then a.amortizacion + a.extra else 0 end) mensualidad    ");
			stringSqlQuery.append(" from  amortizaciones a    ");
			stringSqlQuery.append(" left join fmatf_t_rel_reestructurados ree on a.id_oper = ree.id_oper ");
			stringSqlQuery.append(" where ree.id_oper is null ");
			stringSqlQuery.append("        group by a.id_oper ");                
			stringSqlQuery.append("         , to_char(case when last_day(a.fecha_fin) <= to_date('30/06/2008','dd/mm/yyyy') then to_date('30/06/2008','dd/mm/yyyy') else last_day(a.fecha_fin) end,'yyyymm')   ");   
		}else{
			stringSqlQuery.append("               select a.id_oper   ");
			stringSqlQuery.append("               , to_char(case when last_day(a.fecha_fin) <= to_date('30/06/2008','dd/mm/yyyy') then to_date('30/06/2008','dd/mm/yyyy') else last_day(a.fecha_fin) end,'yyyymm') periodo   ");
			stringSqlQuery.append("               , max(a.insoluto) insoluto  ");
			stringSqlQuery.append("               , sum(case when a.fecha_inicio < a.fecha_fin then a.amortizacion + a.extra else 0 end) mensualidad   ");
			stringSqlQuery.append("               from  amortizaciones a   ");
			stringSqlQuery.append("               group by a.id_oper                ");
			stringSqlQuery.append("               , to_char(case when last_day(a.fecha_fin) <= to_date('30/06/2008','dd/mm/yyyy') then to_date('30/06/2008','dd/mm/yyyy') else last_day(a.fecha_fin) end,'yyyymm')   ");
		}
		
		stringSqlQuery.append("          ) exg on ov.id_oper = exg.id_oper and ov.periodo = exg.periodo   ");
		stringSqlQuery.append("          left join (   ");
		stringSqlQuery.append("               select ant.id_oper   ");
		stringSqlQuery.append("               , to_char(case when ant.mes_aplicacion <= to_date('30/06/2008','dd/mm/yyyy') then to_date('30/06/2008','dd/mm/yyyy') else ant.mes_aplicacion end,'yyyymm') periodo   ");
		stringSqlQuery.append("               , sum(case when ant.tipo_cobro = 'cuenta' then ant.cobro_disperso else 0 end + case when ant.tipo_cobro = 'normal' then ant.cobro_disperso else 0 end) pago   ");
		stringSqlQuery.append("               from (   ");
		stringSqlQuery.append("                          select ca.id_oper                                    ");
		stringSqlQuery.append("                          , last_day(case when c.fecha_cobro < add_months(a.fecha_fin+1,-1) then add_months(c.fecha_cobro,1)   ");
		stringSqlQuery.append("                                          else   ");
		stringSqlQuery.append("                                                         ");
		stringSqlQuery.append("                                               case when c.fecha_cobro > a.fecha_fin   ");
		stringSqlQuery.append("                                                    then add_months(c.fecha_cobro,-1)                                                              ");
		stringSqlQuery.append("                                                    else c.fecha_cobro   ");
		stringSqlQuery.append("                                               end   ");
		stringSqlQuery.append("                                                         ");
		stringSqlQuery.append("                                                         ");
		stringSqlQuery.append("                                          end)  mes_aplicacion   ");
		stringSqlQuery.append("                          , c.fecha_cobro                  ");
		stringSqlQuery.append("                          , case when trunc(a.fecha_inicio) = trunc(a.fecha_fin) then 'capital' else case when c.fecha_cobro < a.fecha_inicio then 'cuenta' else 'normal' end end tipo_cobro   ");
		stringSqlQuery.append("                          , nvl(ca.amortizacion,0)  cobro_disperso   ");
		stringSqlQuery.append("                          from cobros_amortizacion ca   ");
		stringSqlQuery.append("                          inner join amortizaciones a on ca.id_oper = a.id_oper and ca.numero_recibo = a.numero_recibo   ");
		stringSqlQuery.append("                          inner join det_cobros dc on ca.id_det_cobro = dc.id_det_cobro   ");
		stringSqlQuery.append("                          inner join cobros c on dc.id_cobro = c.id_cobro   ");
		stringSqlQuery.append("                          order by c.fecha_cobro desc  ");
		stringSqlQuery.append("                ) ant   ");
		stringSqlQuery.append("                group by ant.id_oper   ");
		stringSqlQuery.append("                , to_char(case when ant.mes_aplicacion <= to_date('30/06/2008','dd/mm/yyyy') then to_date('30/06/2008','dd/mm/yyyy') else ant.mes_aplicacion end,'yyyymm')   ");
		stringSqlQuery.append("           ) cbr on ov.id_oper = cbr.id_oper and ov.periodo = cbr.periodo  ");
		stringSqlQuery.append("       ) t   ");
		stringSqlQuery.append(" ) tot on op.numero_contrato = tot.contrato  ");
		stringSqlQuery.append(" left join VW_FECHA_PERIODO_CONTA cpc on cpc.id_periodo = :periodo");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		
		if(idPropietarios != null){
			if(idPropietarios.equals(0L)){
				stringSqlQuery.append(" where op.id_propietario > 1 or op.id_propietario = :idPropietarios ");
				//stringSqlQuery.append("                   and proo.cve_status not in(16,11,31) ");
				//stringSqlQuery.append("                   and ree.id_pros_oper is null  ");

			}else {
				stringSqlQuery.append(" where op.id_propietario = :idPropietarios ");
				//stringSqlQuery.append("                   and proo.cve_status not in(16,11,31) ");
				//stringSqlQuery.append("                   and ree.id_pros_oper is null  ");

			}
		}
		//stringSqlQuery.append(" where op.id_propietario in (:idPropietarios)  ");
		//stringSqlQuery.append(" where op.id_propietario = :idPropietarios  ");
		stringSqlQuery.append(" group by op.id_propietario  ");
		stringSqlQuery.append(" , tot.contrato   ");
		stringSqlQuery.append(" , op.fecha_activacion   ");
		stringSqlQuery.append(" , cso.descripcion   ");
		stringSqlQuery.append(" , ftcp.descripcion                 ");
		stringSqlQuery.append(" , vmf.monto   ");
		stringSqlQuery.append(" , vcp.tp   ");

//		System.out.println("Query Detalle:"+stringSqlQuery.toString());
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {			
		
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("periodo", periodoFinal);
		query.setParameter("idPropietarios", idPropietarios);
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlRptFeeDetalle.class);
	}


	



}
