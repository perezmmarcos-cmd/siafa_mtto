package finanmadrid.persistencia.filters.reportes;

import java.util.Date;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.dominio.archivos.ArchivoConstantes.ArchivosExcelHoja;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SeguimientoComercialDiarioCuadroAnual;

/**
 * 
 * @author MCHAVEZ
 *
 */
public class SeguimientoComercialDiarioCuadroAnualSqlFilter extends SqlFilter{

	private Date fechaInicio;
	private ArchivosExcelHoja reporte;
	
	public SeguimientoComercialDiarioCuadroAnualSqlFilter(ArchivosExcelHoja reporte, Date fechaInicio) {
		super();
		this.fechaInicio = fechaInicio;
		this.reporte = reporte;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append("select to_char(oper.fecha_activacion,'YYYY/MM') MES, ");
		stringSqlQuery.append("       count(oper.numero_contrato) NO_CREDITOS, ");
		stringSqlQuery.append("       sum(paf.Auto + paf.Seguro_Vida + paf.Seguro_Auto + paf.Comision_Apertura + paf.Localizador + ");
		stringSqlQuery.append("           paf.Garantia_Extendida + paf.Accesorios + paf.Otros_Gastos + paf.asistencia_integral + paf.GARANTIA_ESTETICA + paf.plus_key + paf.cero_deducible + paf.llanta_rin + paf.asistencia_funeraria + paf.car_cover)  ");
		stringSqlQuery.append("       SALDO_MENSUAL_DE_COLOCACION,  ");
		stringSqlQuery.append("       round  ");
		stringSqlQuery.append("       ((       ");
		stringSqlQuery.append("          (sum(paf.Auto + paf.Seguro_Vida + paf.Seguro_Auto + paf.Comision_Apertura + paf.Localizador + ");
		stringSqlQuery.append("               paf.Garantia_Extendida +paf.Accesorios + paf.Otros_Gastos + paf.asistencia_integral + paf.GARANTIA_ESTETICA + paf.plus_key + paf.cero_deducible + paf.llanta_rin + paf.asistencia_funeraria + paf.car_cover) / ");
		stringSqlQuery.append("           count(oper.numero_contrato) ");
//		stringSqlQuery.append("           (select count(opera.numero_contrato) ");
//		stringSqlQuery.append("              from operaciones opera, ");
//		stringSqlQuery.append("                    prospecto_operaciones pr_opera ");
//		stringSqlQuery.append("             where opera.id_pros_oper = pr_opera.id_pros_oper ");
//		stringSqlQuery.append("               and pr_opera.cve_status not in (24,16) ");
//		stringSqlQuery.append("               and to_char(opera.fecha_activacion,'YYYY/MM') = to_char(oper.fecha_activacion,'YYYY/MM') ");
//		stringSqlQuery.append("               and to_char(opera.fecha_activacion,'YYYY/MM/DD') <= to_char(:fechaInicio,'YYYY/MM/DD')) ");
		stringSqlQuery.append("           ) ");
		stringSqlQuery.append("          ),2) MONTO_PROMEDIO_FINANCIADO, ");
		stringSqlQuery.append("       round((sum(ct.tasa_base)/count(oper.numero_contrato)/100),4) TASA_PROMEDIO, ");
		stringSqlQuery.append("       round (FMATF_F_CALCULO_TPP_COLO_MES(to_char(oper.fecha_activacion,'YYYY/MM'))/100,4) TASA_PROMEDIO_PONDERADA, ");
		stringSqlQuery.append("       round((sum(cot.plazo)/count(oper.numero_contrato)),2) PLAZO_PROMEDIO,   ");
		stringSqlQuery.append("       round((sum((select case when pr.tipo_accesorio = 4 ");
		//TODO: Validar factor IVA
		stringSqlQuery.append("                               then (select pafi.Comision_Apertura/1.16  ");
		stringSqlQuery.append("                                       from vw_pros_accesorios_financiados pafi ");
		stringSqlQuery.append("                                      where pafi.id_pros_oper = oper.id_pros_oper) ");
		stringSqlQuery.append("                               else (select pafi.Comision_Apertura ");
		stringSqlQuery.append("                                       from vw_pros_accesorios_financiados pafi ");
		stringSqlQuery.append("                                      where pafi.id_pros_oper = oper.id_pros_oper) ");
		stringSqlQuery.append("                               end       ");
		stringSqlQuery.append("                   from dual))/ ");
		stringSqlQuery.append("              sum(paf.Auto + paf.Seguro_Vida + paf.Seguro_Auto + paf.Comision_Apertura + paf.Localizador + ");
		stringSqlQuery.append("                  paf.Garantia_Extendida + paf.Accesorios + paf.Otros_Gastos + paf.asistencia_integral + paf.GARANTIA_ESTETICA + paf.plus_key + paf.cero_deducible + paf.llanta_rin + paf.asistencia_funeraria + paf.car_cover) ");
		stringSqlQuery.append("              ),4) ");
		stringSqlQuery.append("       COMISION_COBRADA_POR,              ");
		stringSqlQuery.append("       sum((select case when pr.tipo_accesorio = 4 ");
		//TODO: Validar factor IVA
		stringSqlQuery.append("                        then (select pafi.Comision_Apertura/1.16  ");
		stringSqlQuery.append("                                from vw_pros_accesorios_financiados pafi ");
		stringSqlQuery.append("                               where pafi.id_pros_oper = oper.id_pros_oper) ");
		stringSqlQuery.append("                        else (select pafi.Comision_Apertura ");
		stringSqlQuery.append("                                from vw_pros_accesorios_financiados pafi ");
		stringSqlQuery.append("                              where pafi.id_pros_oper = oper.id_pros_oper) ");
		stringSqlQuery.append("                        end       ");
		stringSqlQuery.append("            from dual)) COMISION_COBRADA,                ");
		stringSqlQuery.append("       round(sum(nvl(vwcc.monto,0))/  ");
//		stringSqlQuery.append("       round((sum((ct.comision_prescriptor/100) *  ");
//		stringSqlQuery.append("                  (paf.Auto + paf.Seguro_Vida + paf.Seguro_Auto + paf.Comision_Apertura + paf.Localizador + ");
//		stringSqlQuery.append("                   paf.Garantia_Extendida +paf.Accesorios + paf.Otros_Gastos + paf.asistencia_integral + paf.GARANTIA_ESTETICA)) / ");
		stringSqlQuery.append("              sum(paf.Auto + paf.Accesorios ),4) ");
//		stringSqlQuery.append("                  ");
		stringSqlQuery.append("       COMISION_PAGADA_POR, ");
		
		stringSqlQuery.append("        sum(nvl(vwcc.monto,0)) COMISION_PAGADA ");
//		stringSqlQuery.append("       sum((ct.comision_prescriptor/100) *  ");
//		stringSqlQuery.append("           (paf.Auto + paf.Seguro_Vida + paf.Seguro_Auto + paf.Comision_Apertura + paf.Localizador + ");
//		stringSqlQuery.append("            paf.Garantia_Extendida +paf.Accesorios + paf.Otros_Gastos + paf.asistencia_integral + paf.GARANTIA_ESTETICA)) ");
//		stringSqlQuery.append("       COMISION_PAGADA  ");

	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {

		stringSqlQuery.append("from operaciones oper, ");
		stringSqlQuery.append("     prospecto_operaciones pr_op, ");
		stringSqlQuery.append("     prospecto pr, ");
		stringSqlQuery.append("     vw_pros_accesorios_financiados paf, ");
		stringSqlQuery.append("     vw_pros_vehiculo_cotizacion ve_co, ");
		stringSqlQuery.append("     cotizaciones cot, ");
		stringSqlQuery.append("     condiciones_tarifa ct ");
		stringSqlQuery.append("     ,vw_comision_cedida_inicial     vwcc ");
		
	
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append("where oper.id_pros_oper = paf.id_pros_oper  ");
		stringSqlQuery.append("  and oper.id_pros_oper = pr_op.id_pros_oper  ");
		stringSqlQuery.append("  and oper.id_pros_oper = pr.id_pros_oper ");
		stringSqlQuery.append("  and pr.tipo_accesorio in (4,9)  ");
		stringSqlQuery.append("  and pr.id_rol = 1 ");
		stringSqlQuery.append("  and pr.status_activo = 'S' ");
		stringSqlQuery.append("  and oper.id_pros_oper = ve_co.id_pros_oper ");
		stringSqlQuery.append("  and cot.id_cotizacion = ve_co.id_cotizacion  ");
		stringSqlQuery.append("  and ct.id_condicion = cot.id_condicion   ");
		stringSqlQuery.append("  and pr_op.cve_status not in (24,16) ");
		stringSqlQuery.append("  and to_char(oper.fecha_activacion,'YYYY/MM') >= (to_char(:fechaInicio - 365,'YYYY') || '/01') ");
		stringSqlQuery.append("  and to_char(oper.fecha_activacion,'YYYY/MM/DD') <= (to_char(:fechaInicio,'YYYY/MM/DD')) ");
		stringSqlQuery.append("  and vwcc.id_pros_oper (+) = oper.id_pros_oper ");
		//
		stringSqlQuery.append("    and substr (oper.numero_contrato,0,3) <> '004' ");
		
	}

	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("fechaInicio", fechaInicio);
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append("group by to_char(oper.fecha_activacion,'YYYY/MM') ");
		stringSqlQuery.append("order by to_char(oper.fecha_activacion,'YYYY/MM') ");
		
	}

	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SeguimientoComercialDiarioCuadroAnual.class);
		
	}
}

