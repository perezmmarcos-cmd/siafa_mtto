package finanmadrid.persistencia.filters.reportes;

import java.util.Date;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.dominio.archivos.ArchivoConstantes.ArchivosExcelHoja;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SeguimientoComercialDiarioSegurosOficina;

/**
 * 
 * @author MCHAVEZ
 *
 */
public class SeguimientoComercialDiarioSegurosOficinaSqlFilter extends SqlFilter{

	private Date fechaInicio;
	private ArchivosExcelHoja reporte;
	
	public SeguimientoComercialDiarioSegurosOficinaSqlFilter(ArchivosExcelHoja reporte, Date fechaInicio) {
		super();
		this.fechaInicio = fechaInicio;
		this.reporte = reporte;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" select  cn.nombre OFICINA, ");
		stringSqlQuery.append(" (select count(oper.id_pros_oper) ");
		stringSqlQuery.append(" from operaciones oper, ");
		stringSqlQuery.append(" prospecto_operaciones pr_op, ");
		stringSqlQuery.append(" datos_per_niveles dpn, ");
		stringSqlQuery.append(" cat_nivel_1 cn1 ");
		stringSqlQuery.append(" where oper.id_pros_oper = pr_op.id_pros_oper ");
		stringSqlQuery.append(" and pr_op.id_datos_per_nivel = dpn.id_datos_per_nivel ");
		stringSqlQuery.append(" and dpn.id_nivel_1 = cn1.id_nivel_1  ");
		stringSqlQuery.append(" and cn1.id_nivel_1 = cn.id_nivel_1  ");
		stringSqlQuery.append(" and pr_op.cve_status not in (24,16)  ");
		stringSqlQuery.append("             and to_char(oper.fecha_activacion,'YYYY/MM') = to_char(:fechaInicio,'YYYY/MM')   ");
		stringSqlQuery.append("             and to_char(oper.fecha_activacion,'YYYY/MM/DD') <= to_char(:fechaInicio,'YYYY/MM/DD')  ");
		//
		stringSqlQuery.append("    and substr (oper.numero_contrato,0,3) <> '004' ");
		stringSqlQuery.append("         ) TOTAL_MENSUAL, ");
		stringSqlQuery.append("         (select count(oper.id_pros_oper) ");
		stringSqlQuery.append("            from operaciones oper, ");
		stringSqlQuery.append("                 prospecto_operaciones pr_op, ");
		stringSqlQuery.append("                 datos_per_niveles dpn, ");
		stringSqlQuery.append("                 cat_nivel_1 cn1, ");
		stringSqlQuery.append("                 vw_pros_vehiculo_cotizacion ve_co, ");
		stringSqlQuery.append("                 residencia_movtos_cotizacion re, ");
		stringSqlQuery.append("                 cat_opciones_accesorios coa, ");
		stringSqlQuery.append("                 cat_accesorios_financiados caf ");
		stringSqlQuery.append("           where oper.id_pros_oper = pr_op.id_pros_oper ");
		stringSqlQuery.append("             and pr_op.id_datos_per_nivel = dpn.id_datos_per_nivel ");
		stringSqlQuery.append("             and dpn.id_nivel_1 = cn1.id_nivel_1  ");
		stringSqlQuery.append("             and cn1.id_nivel_1 = cn.id_nivel_1  ");
		stringSqlQuery.append("             and oper.id_pros_oper = ve_co.id_pros_oper ");
		stringSqlQuery.append("             and re.id_cotizacion =  ve_co.id_cotizacion  ");
		stringSqlQuery.append("             and re.id_opcion_accesorio = coa.id_opcion_accesorio ");
		stringSqlQuery.append("             and coa.id_accesorio_financiado = caf.id_accesorio_financiado  ");
		stringSqlQuery.append("             and coa.id_accesorio_financiado = 3  ");
		stringSqlQuery.append("             and re.id_forma_liquidacion = 1  ");
		stringSqlQuery.append("             and pr_op.seguro_gratis is null ");
		stringSqlQuery.append("             and pr_op.cve_status not in (24,16) "); 
		stringSqlQuery.append("             and (oper.fecha_vencimiento_poliza - oper.fecha_activacion) < 375  ");
		stringSqlQuery.append("             and to_char(oper.fecha_activacion,'YYYY/MM') = to_char(:fechaInicio,'YYYY/MM')   ");
		stringSqlQuery.append("             and to_char(oper.fecha_activacion,'YYYY/MM/DD') <= to_char(:fechaInicio,'YYYY/MM/DD')  ");
		//
		stringSqlQuery.append("    and substr (oper.numero_contrato,0,3) <> '004' ");
		stringSqlQuery.append("         ) FINANMADRID_ANUAL, ");
		stringSqlQuery.append("         (select count(oper.id_pros_oper) ");
		stringSqlQuery.append("            from operaciones oper, ");
		stringSqlQuery.append("                 prospecto_operaciones pr_op, ");
		stringSqlQuery.append("                 datos_per_niveles dpn, ");
		stringSqlQuery.append("                 cat_nivel_1 cn1, ");
		stringSqlQuery.append("                 vw_pros_vehiculo_cotizacion ve_co, ");
		stringSqlQuery.append("                 residencia_movtos_cotizacion re, ");
		stringSqlQuery.append("                 cat_opciones_accesorios coa, ");
		stringSqlQuery.append("                 cat_accesorios_financiados caf ");
		stringSqlQuery.append("           where oper.id_pros_oper = pr_op.id_pros_oper ");
		stringSqlQuery.append("             and pr_op.id_datos_per_nivel = dpn.id_datos_per_nivel ");
		stringSqlQuery.append("             and dpn.id_nivel_1 = cn1.id_nivel_1  ");
		stringSqlQuery.append("             and cn1.id_nivel_1 = cn.id_nivel_1 ");
		stringSqlQuery.append("             and oper.id_pros_oper = ve_co.id_pros_oper ");
		stringSqlQuery.append("             and re.id_cotizacion =  ve_co.id_cotizacion ");
		stringSqlQuery.append("             and re.id_opcion_accesorio = coa.id_opcion_accesorio  ");
		stringSqlQuery.append("             and coa.id_accesorio_financiado = caf.id_accesorio_financiado  ");
		stringSqlQuery.append("             and coa.id_accesorio_financiado = 3 ");
		stringSqlQuery.append("             and re.id_forma_liquidacion = 1 ");
		stringSqlQuery.append("             and pr_op.seguro_gratis is null ");
		stringSqlQuery.append("             and pr_op.cve_status not in (24,16) ");
		stringSqlQuery.append("             and (oper.fecha_vencimiento_poliza - oper.fecha_activacion) >= 375 ");
		stringSqlQuery.append("             and to_char(oper.fecha_activacion,'YYYY/MM') = to_char(:fechaInicio,'YYYY/MM')  ");
		stringSqlQuery.append("             and to_char(oper.fecha_activacion,'YYYY/MM/DD') <= to_char(:fechaInicio,'YYYY/MM/DD')  ");
		//
		stringSqlQuery.append("    and substr (oper.numero_contrato,0,3) <> '004' ");
		stringSqlQuery.append("         ) FINANMADRID_MULTIANUAL, ");
		stringSqlQuery.append("         (select count(oper.id_pros_oper) ");
		stringSqlQuery.append("            from operaciones oper, ");
		stringSqlQuery.append("                 prospecto_operaciones pr_op, ");
		stringSqlQuery.append("                 datos_per_niveles dpn, ");
		stringSqlQuery.append("                 cat_nivel_1 cn1, ");
		stringSqlQuery.append("                 vw_pros_vehiculo_cotizacion ve_co, ");
		stringSqlQuery.append("                 residencia_movtos_cotizacion re,  ");
		stringSqlQuery.append("                 cat_opciones_accesorios coa, ");
		stringSqlQuery.append("                 cat_accesorios_financiados caf ");
		stringSqlQuery.append("           where oper.id_pros_oper = pr_op.id_pros_oper ");
		stringSqlQuery.append("             and pr_op.id_datos_per_nivel = dpn.id_datos_per_nivel ");
		stringSqlQuery.append("             and dpn.id_nivel_1 = cn1.id_nivel_1 ");
		stringSqlQuery.append("             and cn1.id_nivel_1 = cn.id_nivel_1 ");
		stringSqlQuery.append("             and oper.id_pros_oper = ve_co.id_pros_oper ");
		stringSqlQuery.append("             and re.id_cotizacion =  ve_co.id_cotizacion ");
		stringSqlQuery.append("             and re.id_opcion_accesorio = coa.id_opcion_accesorio  ");
		stringSqlQuery.append("             and coa.id_accesorio_financiado = caf.id_accesorio_financiado ");
		stringSqlQuery.append("             and coa.id_accesorio_financiado = 3 ");
		stringSqlQuery.append("             and re.id_forma_liquidacion = 2 ");
		stringSqlQuery.append("             and pr_op.seguro_gratis is null ");
		stringSqlQuery.append("             and pr_op.cve_status not in (24,16)  ");
		stringSqlQuery.append("             and to_char(oper.fecha_activacion,'YYYY/MM') = to_char(:fechaInicio,'YYYY/MM')  ");
		stringSqlQuery.append("             and to_char(oper.fecha_activacion,'YYYY/MM/DD') <= to_char(:fechaInicio,'YYYY/MM/DD') ");
		//
		stringSqlQuery.append("    and substr (oper.numero_contrato,0,3) <> '004' ");
		stringSqlQuery.append("         ) FINANMADRID_CONTADO, ");
		stringSqlQuery.append("         (select count(oper.id_pros_oper) ");
		stringSqlQuery.append("            from operaciones oper, ");
		stringSqlQuery.append("                 prospecto_operaciones pr_op, ");
		stringSqlQuery.append("                 datos_per_niveles dpn, ");
		stringSqlQuery.append("                 cat_nivel_1 cn1 ");
		stringSqlQuery.append("           where oper.id_pros_oper = pr_op.id_pros_oper ");
		stringSqlQuery.append("             and pr_op.id_datos_per_nivel = dpn.id_datos_per_nivel ");
		stringSqlQuery.append("             and dpn.id_nivel_1 = cn1.id_nivel_1 ");
		stringSqlQuery.append("             and cn1.id_nivel_1 = cn.id_nivel_1 ");
		stringSqlQuery.append("             and pr_op.cve_status not in (24,16) ");
		stringSqlQuery.append("             and pr_op.seguro_gratis is not null ");
		stringSqlQuery.append("             and to_char(oper.fecha_activacion,'YYYY/MM') = to_char(:fechaInicio,'YYYY/MM')  ");
		stringSqlQuery.append("             and to_char(oper.fecha_activacion,'YYYY/MM/DD') <= to_char(:fechaInicio,'YYYY/MM/DD') ");
		//
		stringSqlQuery.append("    and substr (oper.numero_contrato,0,3) <> '004' ");
		stringSqlQuery.append("         ) GRATIS,  ");
		stringSqlQuery.append("         (select count(oper.id_pros_oper)  ");
		stringSqlQuery.append("            from operaciones oper, ");
		stringSqlQuery.append("                 prospecto_operaciones pr_op, ");
		stringSqlQuery.append("                 datos_per_niveles dpn, ");
		stringSqlQuery.append("                 cat_nivel_1 cn1, ");
		stringSqlQuery.append("                 vw_pros_vehiculo_cotizacion ve_co, ");
		stringSqlQuery.append("                 residencia_movtos_cotizacion re,  ");
		stringSqlQuery.append("                 cat_opciones_accesorios coa, ");
		stringSqlQuery.append("                 cat_accesorios_financiados caf ");
		stringSqlQuery.append("           where oper.id_pros_oper = pr_op.id_pros_oper ");
		stringSqlQuery.append("             and pr_op.id_datos_per_nivel = dpn.id_datos_per_nivel ");
		stringSqlQuery.append("             and dpn.id_nivel_1 = cn1.id_nivel_1 ");
		stringSqlQuery.append("             and cn1.id_nivel_1 = cn.id_nivel_1 ");
		stringSqlQuery.append("             and oper.id_pros_oper = ve_co.id_pros_oper ");
		stringSqlQuery.append("             and re.id_cotizacion =  ve_co.id_cotizacion ");
		stringSqlQuery.append("             and re.id_opcion_accesorio = coa.id_opcion_accesorio ");
		stringSqlQuery.append("             and coa.id_accesorio_financiado = caf.id_accesorio_financiado  ");
		stringSqlQuery.append("             and coa.id_accesorio_financiado = 8  ");
		stringSqlQuery.append("             and re.id_forma_liquidacion = 1   ");
		stringSqlQuery.append("             and pr_op.cve_status not in (24,16)  ");
		stringSqlQuery.append("             and to_char(oper.fecha_activacion,'YYYY/MM') = to_char(:fechaInicio,'YYYY/MM')  ");
		stringSqlQuery.append("             and to_char(oper.fecha_activacion,'YYYY/MM/DD') <= to_char(:fechaInicio,'YYYY/MM/DD')  ");
		//
		stringSqlQuery.append("    and substr (oper.numero_contrato,0,3) <> '004' ");
		stringSqlQuery.append("         ) SEGURO_EXTERNO_FINANCIADO, ");
		stringSqlQuery.append("         (select count(oper.id_pros_oper) ");     
		stringSqlQuery.append("            from operaciones oper, ");
		stringSqlQuery.append("                 prospecto_operaciones pr_op, ");
		stringSqlQuery.append("                 datos_per_niveles dpn, ");
		stringSqlQuery.append("                 cat_nivel_1 cn1, ");
		stringSqlQuery.append("                 vw_pros_vehiculo_cotizacion ve_co, ");
		stringSqlQuery.append("                 residencia_movtos_cotizacion re,  ");
		stringSqlQuery.append("                 cat_opciones_accesorios coa, ");
		stringSqlQuery.append("                 cat_accesorios_financiados caf ");
		stringSqlQuery.append("           where oper.id_pros_oper = pr_op.id_pros_oper ");
		stringSqlQuery.append("             and pr_op.id_datos_per_nivel = dpn.id_datos_per_nivel ");
		stringSqlQuery.append("             and dpn.id_nivel_1 = cn1.id_nivel_1  ");
		stringSqlQuery.append("             and cn1.id_nivel_1 = cn.id_nivel_1 ");
		stringSqlQuery.append("             and oper.id_pros_oper = ve_co.id_pros_oper ");
		stringSqlQuery.append("             and re.id_cotizacion =  ve_co.id_cotizacion ");
		stringSqlQuery.append("             and re.id_opcion_accesorio = coa.id_opcion_accesorio ");
		stringSqlQuery.append("             and coa.id_accesorio_financiado = caf.id_accesorio_financiado ");
		stringSqlQuery.append("             and coa.id_accesorio_financiado = 8 ");
		stringSqlQuery.append("             and re.id_forma_liquidacion = 2 ");
		stringSqlQuery.append("             and pr_op.cve_status not in (24,16) ");
		stringSqlQuery.append("             and to_char(oper.fecha_activacion,'YYYY/MM') = to_char(:fechaInicio,'YYYY/MM') ");
		stringSqlQuery.append("             and to_char(oper.fecha_activacion,'YYYY/MM/DD') <= to_char(:fechaInicio,'YYYY/MM/DD') ");
		//
		stringSqlQuery.append("    and substr (oper.numero_contrato,0,3) <> '004' ");
		stringSqlQuery.append("         ) SEGURO_EXTERNO_CONTADO, ");
		stringSqlQuery.append("         round((select count(oper.id_pros_oper) ");
		stringSqlQuery.append("                  from operaciones oper, ");
		stringSqlQuery.append("                       prospecto_operaciones pr_op, ");
		stringSqlQuery.append("                       datos_per_niveles dpn, ");
		stringSqlQuery.append("                       cat_nivel_1 cn1, ");
		stringSqlQuery.append("                       vw_pros_vehiculo_cotizacion ve_co, ");
		stringSqlQuery.append("                       residencia_movtos_cotizacion re,  ");
		stringSqlQuery.append("                       cat_opciones_accesorios coa, ");
		stringSqlQuery.append("                       cat_accesorios_financiados caf ");
		stringSqlQuery.append("                 where oper.id_pros_oper = pr_op.id_pros_oper ");
		stringSqlQuery.append("                   and pr_op.id_datos_per_nivel = dpn.id_datos_per_nivel ");
		stringSqlQuery.append("                   and dpn.id_nivel_1 = cn1.id_nivel_1 ");
		stringSqlQuery.append("                   and cn1.id_nivel_1 = cn.id_nivel_1 ");
		stringSqlQuery.append("                   and oper.id_pros_oper = ve_co.id_pros_oper ");
		stringSqlQuery.append("                   and re.id_cotizacion =  ve_co.id_cotizacion ");
		stringSqlQuery.append("                   and re.id_opcion_accesorio = coa.id_opcion_accesorio ");
		stringSqlQuery.append("                   and coa.id_accesorio_financiado = caf.id_accesorio_financiado ");
		stringSqlQuery.append("                   and coa.id_accesorio_financiado = 3 ");
		stringSqlQuery.append("                   and pr_op.seguro_gratis is null ");
		stringSqlQuery.append("                   and pr_op.cve_status not in (24,16) ");
		stringSqlQuery.append("                   and to_char(oper.fecha_activacion,'YYYY/MM') = to_char(:fechaInicio,'YYYY/MM') ");
		stringSqlQuery.append("                   and to_char(oper.fecha_activacion,'YYYY/MM/DD') <= to_char(:fechaInicio,'YYYY/MM/DD') ");
		//
		stringSqlQuery.append("    and substr (oper.numero_contrato,0,3) <> '004' ");
		stringSqlQuery.append("               )/   ");
        stringSqlQuery.append("               (select case when count(oper.id_pros_oper)= 0 ");
        stringSqlQuery.append("                        then .00000001 ");
        stringSqlQuery.append("                        else count(oper.id_pros_oper) ");
        stringSqlQuery.append("                        end ");	
		stringSqlQuery.append("                  from operaciones oper, ");
		stringSqlQuery.append("                       prospecto_operaciones pr_op, ");
		stringSqlQuery.append("                       datos_per_niveles dpn, ");
		stringSqlQuery.append("                       cat_nivel_1 cn1 ");
		stringSqlQuery.append("                 where oper.id_pros_oper = pr_op.id_pros_oper ");
		stringSqlQuery.append("                   and pr_op.id_datos_per_nivel = dpn.id_datos_per_nivel ");
		stringSqlQuery.append("                   and dpn.id_nivel_1 = cn1.id_nivel_1  ");
		stringSqlQuery.append("                   and cn1.id_nivel_1 = cn.id_nivel_1  ");
		stringSqlQuery.append("                   and pr_op.cve_status not in (24,16)  ");
		stringSqlQuery.append("                   and to_char(oper.fecha_activacion,'YYYY/MM') = to_char(:fechaInicio,'YYYY/MM')  ");
		stringSqlQuery.append("                   and to_char(oper.fecha_activacion,'YYYY/MM/DD') <= to_char(:fechaInicio,'YYYY/MM/DD')  ");
		//
		stringSqlQuery.append("    and substr (oper.numero_contrato,0,3) <> '004' ");
		stringSqlQuery.append("               ),4) PENETRACION_POR "); 

	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {

		stringSqlQuery.append(" from datos_per_niveles cn, ");
		stringSqlQuery.append(" cat_nivel_1 cn_1 ");
	
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" where cn.id_nivel_1 = cn_1.id_nivel_1  ");
		stringSqlQuery.append(" and cn_1.visible = 'S' ");
		stringSqlQuery.append(" and cn.id_nivel_2 is null ");
	}

	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("fechaInicio", fechaInicio);
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" order by cn.id_nivel_1 ");
	}

	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SeguimientoComercialDiarioSegurosOficina.class);
		
	}
}

