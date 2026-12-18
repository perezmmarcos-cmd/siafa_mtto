package finanmadrid.persistencia.filters.reportes;

import java.util.Date;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.dominio.archivos.ArchivoConstantes.ArchivosExcelHoja;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SeguimientoComercialDiarioCuadroDiario;

/**
 * 
 * @author MCHAVEZ
 *
 */
public class SeguimientoComercialDiarioCuadroDiarioSqlFilter extends SqlFilter{

	private Date fechaInicio;
	private ArchivosExcelHoja reporte;
	
	public SeguimientoComercialDiarioCuadroDiarioSqlFilter(ArchivosExcelHoja reporte, Date fechaInicio) {
		super();
		this.fechaInicio = fechaInicio;
		this.reporte = reporte;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append("select  cn.nombre OFICINA, ");
		stringSqlQuery.append("        case when (select (1 + TRUNC (:fechaInicio)  - TRUNC (:fechaInicio, 'IW'))from dual) <> 7 ");
		stringSqlQuery.append("             then (select count (asp.id_pros_oper) ");
		stringSqlQuery.append("                     from ASIGNA_SOL_PRESCRIPTOR asp,  ");
		stringSqlQuery.append("                          prospecto_operaciones pr_op, ");
		stringSqlQuery.append("                          datos_per_niveles dpn, ");
		stringSqlQuery.append("                          cat_nivel_1 cn1 ");
		stringSqlQuery.append("                    WHERE asp.id_pros_oper = pr_op.id_pros_oper ");
		stringSqlQuery.append("                      and pr_op.id_datos_per_nivel = dpn.id_datos_per_nivel ");
		stringSqlQuery.append("                      and dpn.id_nivel_1 = cn1.id_nivel_1  ");
		stringSqlQuery.append("                      and cn1.id_nivel_1 = cn.id_nivel_1 ");
		stringSqlQuery.append("                      and to_char(asp.fecha_asignacion,'YYYY/MM/DD') = to_char(:fechaInicio,'YYYY/MM/DD') ");
		stringSqlQuery.append("                  )     ");
		stringSqlQuery.append("             else ");
		stringSqlQuery.append("                  (select count (asp.id_pros_oper) ");
		stringSqlQuery.append("                     from ASIGNA_SOL_PRESCRIPTOR asp,  ");
		stringSqlQuery.append("                          prospecto_operaciones pr_op, ");
		stringSqlQuery.append("                          datos_per_niveles dpn, ");
		stringSqlQuery.append("                          cat_nivel_1 cn1 ");
		stringSqlQuery.append("                    WHERE asp.id_pros_oper = pr_op.id_pros_oper ");
		stringSqlQuery.append("                     and pr_op.id_datos_per_nivel = dpn.id_datos_per_nivel ");
		stringSqlQuery.append("                     and dpn.id_nivel_1 = cn1.id_nivel_1  ");
		stringSqlQuery.append("                     and cn1.id_nivel_1 = cn.id_nivel_1 ");
		stringSqlQuery.append("                     and to_char(asp.fecha_asignacion,'YYYY/MM/DD') >=  ");
		stringSqlQuery.append("                         to_char(:fechaInicio - 2,'YYYY/MM/DD') ");
		stringSqlQuery.append("                     and to_char(asp.fecha_asignacion,'YYYY/MM/DD') <=                          ");
		stringSqlQuery.append("                         to_char(:fechaInicio,'YYYY/MM/DD') ");
		stringSqlQuery.append("                     and to_char(asp.fecha_asignacion,'YYYY/MM') = to_char(:fechaInicio,'YYYY/MM')  ");
		stringSqlQuery.append("                  )       ");
		stringSqlQuery.append("        end SOLICITUDES_DIARIO,  ");
		stringSqlQuery.append("        case when (select (1 + TRUNC (:fechaInicio)  - TRUNC (:fechaInicio, 'IW'))from dual) <> 7 ");
		stringSqlQuery.append("             then (select count(oper.id_pros_oper)      ");
		stringSqlQuery.append("                     from operaciones oper, ");
		stringSqlQuery.append("                          prospecto_operaciones pr_op, ");
		stringSqlQuery.append("                          datos_per_niveles dpn, ");
		stringSqlQuery.append("                          cat_nivel_1 cn1 ");
		stringSqlQuery.append("                    where oper.id_pros_oper = pr_op.id_pros_oper ");
		stringSqlQuery.append("                      and pr_op.id_datos_per_nivel = dpn.id_datos_per_nivel ");
		stringSqlQuery.append("                      and dpn.id_nivel_1 = cn1.id_nivel_1  ");
		stringSqlQuery.append("                      and cn1.id_nivel_1 = cn.id_nivel_1  ");
		stringSqlQuery.append("                      and pr_op.cve_status not in (24,16)   ");
		stringSqlQuery.append("                      and to_char(oper.fecha_activacion,'YYYY/MM/DD') = to_char(:fechaInicio,'YYYY/MM/DD')  ");
		//
		stringSqlQuery.append("    and substr (oper.numero_contrato,0,3) <> '004' ");
		stringSqlQuery.append("                  ) ");
		stringSqlQuery.append("             else (select count(oper.id_pros_oper)      ");
		stringSqlQuery.append("                     from operaciones oper, ");
		stringSqlQuery.append("                          prospecto_operaciones pr_op, ");
		stringSqlQuery.append("                          datos_per_niveles dpn, ");
		stringSqlQuery.append("                          cat_nivel_1 cn1 ");
		stringSqlQuery.append("                    where oper.id_pros_oper = pr_op.id_pros_oper ");
		stringSqlQuery.append("                      and pr_op.id_datos_per_nivel = dpn.id_datos_per_nivel ");
		stringSqlQuery.append("                      and dpn.id_nivel_1 = cn1.id_nivel_1  ");
		stringSqlQuery.append("                      and cn1.id_nivel_1 = cn.id_nivel_1  ");
		stringSqlQuery.append("                      and pr_op.cve_status not in (24,16) ");
		stringSqlQuery.append("                      and to_char(oper.fecha_activacion,'YYYY/MM/DD') >=  ");
		stringSqlQuery.append("                          to_char(:fechaInicio - 2,'YYYY/MM/DD') ");
		stringSqlQuery.append("                      and to_char(oper.fecha_activacion,'YYYY/MM/DD') <=  ");
		stringSqlQuery.append("                          to_char(:fechaInicio,'YYYY/MM/DD') ");
		stringSqlQuery.append("                      and to_char(oper.fecha_activacion,'YYYY/MM') = to_char(:fechaInicio,'YYYY/MM')      ");
		//
		stringSqlQuery.append("    and substr (oper.numero_contrato,0,3) <> '004' ");
		stringSqlQuery.append("                  )    ");
		stringSqlQuery.append("        end CONTRATO_PAGADOS_DIARIO, ");
		stringSqlQuery.append("        (select count (asp.id_pros_oper) ");
		stringSqlQuery.append("           from ASIGNA_SOL_PRESCRIPTOR asp,  ");
		stringSqlQuery.append("                prospecto_operaciones pr_op, ");
		stringSqlQuery.append("                datos_per_niveles dpn, ");
		stringSqlQuery.append("                cat_nivel_1 cn1 ");
		stringSqlQuery.append("          WHERE asp.id_pros_oper = pr_op.id_pros_oper ");
		stringSqlQuery.append("            and pr_op.id_datos_per_nivel = dpn.id_datos_per_nivel ");
		stringSqlQuery.append("            and dpn.id_nivel_1 = cn1.id_nivel_1  ");
		stringSqlQuery.append("            and cn1.id_nivel_1 = cn.id_nivel_1 ");
		stringSqlQuery.append("            and to_char(asp.fecha_asignacion,'YYYY/MM/DD') >=  ");
		stringSqlQuery.append("                to_char(:fechaInicio -(TRUNC (:fechaInicio) - TRUNC (:fechaInicio, 'IW')),'YYYY/MM/DD') ");
		stringSqlQuery.append("            and to_char(asp.fecha_asignacion,'YYYY/MM/DD') <=  ");
		stringSqlQuery.append("                to_char(:fechaInicio,'YYYY/MM/DD') ");
		stringSqlQuery.append("            and to_char(asp.fecha_asignacion,'YYYY/MM') = to_char(:fechaInicio,'YYYY/MM')   ");
		stringSqlQuery.append("        ) SOLICITUDES_SEMANAL, ");
		stringSqlQuery.append("        (select count(oper.id_pros_oper)      ");
		stringSqlQuery.append("           from operaciones oper, ");
		stringSqlQuery.append("                prospecto_operaciones pr_op, ");
		stringSqlQuery.append("                datos_per_niveles dpn, ");
		stringSqlQuery.append("                cat_nivel_1 cn1 ");
		stringSqlQuery.append("          where oper.id_pros_oper = pr_op.id_pros_oper ");
		stringSqlQuery.append("            and pr_op.id_datos_per_nivel = dpn.id_datos_per_nivel ");
		stringSqlQuery.append("            and dpn.id_nivel_1 = cn1.id_nivel_1  ");
		stringSqlQuery.append("            and cn1.id_nivel_1 = cn.id_nivel_1   ");
		stringSqlQuery.append("            and pr_op.cve_status not in (24,16)  ");
		stringSqlQuery.append("            and to_char(oper.fecha_activacion,'YYYY/MM/DD') >=  ");
		stringSqlQuery.append("                to_char(:fechaInicio -(TRUNC (:fechaInicio) - TRUNC (:fechaInicio, 'IW')),'YYYY/MM/DD') ");
		stringSqlQuery.append("            and to_char(oper.fecha_activacion,'YYYY/MM/DD') <=  ");
		stringSqlQuery.append("                to_char(:fechaInicio,'YYYY/MM/DD')  ");
		stringSqlQuery.append("            and to_char(oper.fecha_activacion,'YYYY/MM') = to_char(:fechaInicio,'YYYY/MM')   ");
		//
		stringSqlQuery.append("    and substr (oper.numero_contrato,0,3) <> '004' ");
		stringSqlQuery.append("        ) CONTRATO_PAGADOS_SEMANAL, ");
		stringSqlQuery.append("        (select count (asp.id_pros_oper) ");
		stringSqlQuery.append("           from ASIGNA_SOL_PRESCRIPTOR asp,  ");
		stringSqlQuery.append("                prospecto_operaciones pr_op, ");
		stringSqlQuery.append("                datos_per_niveles dpn, ");
		stringSqlQuery.append("                 cat_nivel_1 cn1 ");
		stringSqlQuery.append("          WHERE asp.id_pros_oper = pr_op.id_pros_oper ");
		stringSqlQuery.append("            and pr_op.id_datos_per_nivel = dpn.id_datos_per_nivel ");
		stringSqlQuery.append("            and dpn.id_nivel_1 = cn1.id_nivel_1  ");
		stringSqlQuery.append("            and cn1.id_nivel_1 = cn.id_nivel_1 ");
		stringSqlQuery.append("            and to_char(asp.fecha_asignacion,'YYYY/MM') = to_char(:fechaInicio,'YYYY/MM') ");
		stringSqlQuery.append("            and to_char(asp.fecha_asignacion,'YYYY/MM/DD') <= to_char(:fechaInicio,'YYYY/MM/DD') ");
		stringSqlQuery.append("        ) SOLICITUDES_MENSUAL,       ");
		stringSqlQuery.append("        (select count(oper.id_pros_oper)      ");
		stringSqlQuery.append("           from operaciones oper, ");
		stringSqlQuery.append("                prospecto_operaciones pr_op, ");
		stringSqlQuery.append("                datos_per_niveles dpn, ");
		stringSqlQuery.append("                cat_nivel_1 cn1 ");
		stringSqlQuery.append("          where oper.id_pros_oper = pr_op.id_pros_oper ");
		stringSqlQuery.append("            and pr_op.id_datos_per_nivel = dpn.id_datos_per_nivel ");
		stringSqlQuery.append("            and dpn.id_nivel_1 = cn1.id_nivel_1  ");
		stringSqlQuery.append("            and cn1.id_nivel_1 = cn.id_nivel_1  ");
		stringSqlQuery.append("            and pr_op.cve_status not in (24,16) ");
		stringSqlQuery.append("            and to_char(oper.fecha_activacion,'YYYY/MM') = to_char(:fechaInicio,'YYYY/MM')   ");
		stringSqlQuery.append("            and to_char(oper.fecha_activacion,'YYYY/MM/DD') <= to_char(:fechaInicio,'YYYY/MM/DD')       ");
		//
		stringSqlQuery.append("    and substr (oper.numero_contrato,0,3) <> '004' ");
		stringSqlQuery.append("        ) CONTRATO_PAGADOS_MENSUAL, ");
/*		stringSqlQuery.append("        (select sum(paf.Auto + paf.Seguro_Vida + paf.Seguro_Auto + paf.Comision_Apertura + paf.Localizador + ");
		stringSqlQuery.append("                    paf.Garantia_Extendida +paf.Accesorios + paf.Otros_Gastos +  paf.asistencia_integral + paf.GARANTIA_ESTETICA)      ");
		stringSqlQuery.append("           from operaciones oper, ");
		stringSqlQuery.append("                prospecto_operaciones pr_op, ");
		stringSqlQuery.append("                datos_per_niveles dpn, ");
		stringSqlQuery.append("                cat_nivel_1 cn1, ");
		stringSqlQuery.append("                vw_pros_accesorios_financiados paf ");
		stringSqlQuery.append("          where oper.id_pros_oper = pr_op.id_pros_oper ");
		stringSqlQuery.append("            and pr_op.id_datos_per_nivel = dpn.id_datos_per_nivel ");
		stringSqlQuery.append("            and dpn.id_nivel_1 = cn1.id_nivel_1  ");
		stringSqlQuery.append("            and cn1.id_nivel_1 = cn.id_nivel_1  ");
		stringSqlQuery.append("            and oper.id_pros_oper = paf.id_pros_oper ");
		stringSqlQuery.append("            and pr_op.cve_status not in (24,16)  ");
		stringSqlQuery.append("            and to_char(oper.fecha_activacion,'YYYY/MM') = to_char(:fechaInicio,'YYYY/MM')   ");
		stringSqlQuery.append("            and to_char(oper.fecha_activacion,'YYYY/MM/DD') <= to_char(:fechaInicio,'YYYY/MM/DD')       ");
		stringSqlQuery.append("        ) MONTO_PAGADO_MENSUAL,         "); */
		stringSqlQuery.append("        0 MONTO_PAGADO_MENSUAL,         ");
		stringSqlQuery.append("        round ");
		stringSqlQuery.append("        ((       ");
		stringSqlQuery.append("          ((select to_number(to_char(:fechaInicio,'DD'))/  ");
		stringSqlQuery.append("                   to_number(to_char(last_day(:fechaInicio),'DD'))   ");
		stringSqlQuery.append("              from dual) *  ");
		stringSqlQuery.append("           (select pco.porc_meta ");
		stringSqlQuery.append("              from cat_periodos_contables cpc, ");
		stringSqlQuery.append("                   fmatf_t_presup_comer_oficina pco ");
		stringSqlQuery.append("             where cpc.periodo = to_char(:fechaInicio,'YYYYMM')  ");
		stringSqlQuery.append("               and pco.id_periodo = cpc.id_periodo ");
		stringSqlQuery.append("               and pco.id_nivel_1 = cn.id_nivel_1) *   ");
		stringSqlQuery.append("           (select pc.numero_operaciones ");
		stringSqlQuery.append("              from cat_periodos_contables cpc, ");
		stringSqlQuery.append("                   fmatf_t_presupuesto_comercial pc ");
		stringSqlQuery.append("             where cpc.periodo = to_char(:fechaInicio,'YYYYMM')  ");
		stringSqlQuery.append("               and pc.id_periodo = cpc.id_periodo)  ");
		stringSqlQuery.append("          )      ");
		stringSqlQuery.append("         ),0) META_SUGERIDA,  ");
		stringSqlQuery.append("        round  ");
		stringSqlQuery.append("        (( ");
		stringSqlQuery.append("          ((select count(oper.id_pros_oper)      ");
		stringSqlQuery.append("              from operaciones oper, ");
		stringSqlQuery.append("                   prospecto_operaciones pr_op, ");
		stringSqlQuery.append("                   datos_per_niveles dpn, ");
		stringSqlQuery.append("                   cat_nivel_1 cn1 ");
		stringSqlQuery.append("             where oper.id_pros_oper = pr_op.id_pros_oper ");
		stringSqlQuery.append("               and pr_op.id_datos_per_nivel = dpn.id_datos_per_nivel ");
		stringSqlQuery.append("               and dpn.id_nivel_1 = cn1.id_nivel_1  ");
		stringSqlQuery.append("               and cn1.id_nivel_1 = cn.id_nivel_1  ");
		stringSqlQuery.append("               and pr_op.cve_status not in (24,16)  ");
		stringSqlQuery.append("               and to_char(oper.fecha_activacion,'YYYY/MM') = to_char(:fechaInicio,'YYYY/MM') ");
		stringSqlQuery.append("               and to_char(oper.fecha_activacion,'YYYY/MM/DD') <= to_char(:fechaInicio,'YYYY/MM/DD')   ");
		//
		stringSqlQuery.append("    and substr (oper.numero_contrato,0,3) <> '004' ");
		stringSqlQuery.append("           )/ ");
		stringSqlQuery.append("           round ");
		stringSqlQuery.append("           ((       ");
		stringSqlQuery.append("             ((select to_number(to_char(:fechaInicio,'DD'))/  ");
		stringSqlQuery.append("                      to_number(to_char(last_day(:fechaInicio),'DD'))   ");
		stringSqlQuery.append("                  from dual) * ");
		stringSqlQuery.append("              (select pco.porc_meta ");
		stringSqlQuery.append("                 from cat_periodos_contables cpc, ");
		stringSqlQuery.append("                      fmatf_t_presup_comer_oficina pco ");
		stringSqlQuery.append("                where cpc.periodo = to_char(:fechaInicio,'YYYYMM')  ");
		stringSqlQuery.append("                  and pco.id_periodo = cpc.id_periodo ");
		stringSqlQuery.append("                  and pco.id_nivel_1 = cn.id_nivel_1) *  ");
		stringSqlQuery.append("              (select pc.numero_operaciones ");
		stringSqlQuery.append("                 from cat_periodos_contables cpc, ");
		stringSqlQuery.append("                      fmatf_t_presupuesto_comercial pc ");
		stringSqlQuery.append("                where cpc.periodo = to_char(:fechaInicio,'YYYYMM')  ");
		stringSqlQuery.append("                  and pc.id_periodo = cpc.id_periodo) ");
		stringSqlQuery.append("             )      ");
		stringSqlQuery.append("            ),6)  ");
		stringSqlQuery.append("          ) ");
		stringSqlQuery.append("         ),4)CUMP_POR,                     ");
		
		stringSqlQuery.append("        round((select pc.numero_operaciones ");
		stringSqlQuery.append("                from cat_periodos_contables cpc, ");
		stringSqlQuery.append("                     fmatf_t_presupuesto_comercial pc ");
		stringSqlQuery.append("       where cpc.periodo = to_char(:fechaInicio,'YYYYMM') "); 
		stringSqlQuery.append("                 and pc.id_periodo = cpc.id_periodo ");
		stringSqlQuery.append("		) * ");
		stringSqlQuery.append("		(select pco.porc_meta ");
		stringSqlQuery.append("        from cat_periodos_contables cpc, ");
		stringSqlQuery.append("                     fmatf_t_presup_comer_oficina pco ");
		stringSqlQuery.append("               where cpc.periodo = to_char(:fechaInicio,'YYYYMM') "); 
		stringSqlQuery.append("                 and pco.id_periodo = cpc.id_periodo ");
		stringSqlQuery.append("                 and pco.id_nivel_1 = cn.id_nivel_1 ");
		stringSqlQuery.append("             )                ");
		stringSqlQuery.append("       ,0) META_ESPERADA_MES, ");    		
		
		stringSqlQuery.append("        (select pc.numero_operaciones ");
		stringSqlQuery.append("           from cat_periodos_contables cpc, ");
		stringSqlQuery.append("                fmatf_t_presupuesto_comercial pc ");
		stringSqlQuery.append("          where cpc.periodo = to_char(:fechaInicio,'YYYYMM')  ");
		stringSqlQuery.append("            and pc.id_periodo = cpc.id_periodo ");
		stringSqlQuery.append("        ) META_ESPERADA, ");
		stringSqlQuery.append("        (select pco.porc_meta ");
		stringSqlQuery.append("           from cat_periodos_contables cpc, ");
		stringSqlQuery.append("                fmatf_t_presup_comer_oficina pco ");
		stringSqlQuery.append("          where cpc.periodo = to_char(:fechaInicio,'YYYYMM')  ");
		stringSqlQuery.append("            and pco.id_periodo = cpc.id_periodo ");
		stringSqlQuery.append("            and pco.id_nivel_1 = cn.id_nivel_1 ");
		stringSqlQuery.append("        ) OFICINA_POR, ");
		stringSqlQuery.append("        to_number(to_char(last_day(:fechaInicio),'DD')) DIAS_TOTALES_DEL_MES, ");
		stringSqlQuery.append("        to_number(to_char(:fechaInicio,'DD')) DIAS_TRANSCURRIDOS ");

	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {

		stringSqlQuery.append("from datos_per_niveles cn, ");
		stringSqlQuery.append("cat_nivel_1 cn_1 ");
	
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append("where cn.id_nivel_1 = cn_1.id_nivel_1 ");
		stringSqlQuery.append("and cn_1.visible = 'S' ");
		stringSqlQuery.append("and cn.id_nivel_2 is null ");
	}

	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("fechaInicio", fechaInicio);
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("order by cn.id_nivel_1 ");
	}

	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SeguimientoComercialDiarioCuadroDiario.class);
		
	}
}

