package finanmadrid.persistencia.filters.reportes;

import java.util.Date;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.dominio.archivos.ArchivoConstantes.ArchivosExcelHoja;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SeguimientoComercialDiarioSegurosMensual;

/**
 * 
 * @author MCHAVEZ
 *
 */
public class SeguimientoComercialDiarioSegurosMensualSqlFilter extends SqlFilter{

	private Date fechaInicio;
	private ArchivosExcelHoja reporte;
	
	public SeguimientoComercialDiarioSegurosMensualSqlFilter(ArchivosExcelHoja reporte, Date fechaInicio) {
		super();
		this.fechaInicio = fechaInicio;
		this.reporte = reporte;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select distinct to_char(oper.fecha_activacion,'YYYY/MM') MES, ");
	
		stringSqlQuery.append("    (select count(opera.numero_contrato)  "); 
		stringSqlQuery.append("    from operaciones opera, ");
		stringSqlQuery.append("         prospecto_operaciones pr_opera ");
		stringSqlQuery.append("    where opera.id_pros_oper = pr_opera.id_pros_oper "); 
		stringSqlQuery.append("      and pr_opera.cve_status not in (24,16) ");// ---no cancelado o anulado 
		stringSqlQuery.append("      and to_char(opera.fecha_activacion,'YYYY/MM') >= (to_char(sysdate - 1 - 365,'YYYY') || '/01') ");
		stringSqlQuery.append("      and to_char(opera.fecha_activacion,'YYYY/MM/DD') <= (to_char(sysdate - 1,'YYYY/MM/DD')) ");
		stringSqlQuery.append("      and to_char(opera.fecha_activacion,'YYYY/MM') = to_char(oper.fecha_activacion,'YYYY/MM') ");
		//
		stringSqlQuery.append("    and substr (opera.numero_contrato,0,3) <> '004' ");
		stringSqlQuery.append("   ) NO_CREDITOS, ");

//		stringSqlQuery.append("       count(oper.numero_contrato) NO_CREDITOS, ");
		stringSqlQuery.append("       (select count(opera.id_pros_oper) ");
		stringSqlQuery.append("          from operaciones opera, ");
		stringSqlQuery.append("               prospecto_operaciones pr_opera, ");
		stringSqlQuery.append("               vw_pros_vehiculo_cotizacion ve_co, ");
		stringSqlQuery.append("               residencia_movtos_cotizacion re ");
		stringSqlQuery.append("         where opera.id_pros_oper = pr_opera.id_pros_oper ");
		stringSqlQuery.append("           and opera.id_pros_oper = ve_co.id_pros_oper ");
		stringSqlQuery.append("           and re.id_cotizacion =  ve_co.id_cotizacion ");
		stringSqlQuery.append("           and re.id_opcion_accesorio = 3 ");
		stringSqlQuery.append("           and pr_opera.seguro_gratis is null "); 
		stringSqlQuery.append("           and pr_opera.cve_status not in (24,16)  ");
		stringSqlQuery.append("           and pr_opera.nombre_aseguradora like '%HDI%' ");
		stringSqlQuery.append("           and to_char(opera.fecha_activacion,'YYYY/MM') = to_char(oper.fecha_activacion,'YYYY/MM') ");
		stringSqlQuery.append("           and to_char(opera.fecha_activacion,'YYYY/MM/DD') <= to_char(:fechaInicio,'YYYY/MM/DD') ");
		//
		stringSqlQuery.append("    and substr (opera.numero_contrato,0,3) <> '004' ");
		stringSqlQuery.append("       ) HDI_SEGUROS, ");
		stringSqlQuery.append("       (select count(opera.id_pros_oper) ");
		stringSqlQuery.append("          from operaciones opera, ");
		stringSqlQuery.append("               prospecto_operaciones pr_opera, ");
		stringSqlQuery.append("               vw_pros_vehiculo_cotizacion ve_co, ");
		stringSqlQuery.append("               residencia_movtos_cotizacion re ");
		stringSqlQuery.append("         where opera.id_pros_oper = pr_opera.id_pros_oper ");
		stringSqlQuery.append("           and opera.id_pros_oper = ve_co.id_pros_oper ");
		stringSqlQuery.append("           and re.id_cotizacion =  ve_co.id_cotizacion ");
		stringSqlQuery.append("           and re.id_opcion_accesorio = 3 ");
		stringSqlQuery.append("           and pr_opera.seguro_gratis is null ");
		stringSqlQuery.append("           and pr_opera.cve_status not in (24,16) ");
		stringSqlQuery.append("           and (pr_opera.nombre_aseguradora like '%MAPFRE%' or pr_opera.nombre_aseguradora is null) ");
		stringSqlQuery.append("           and to_char(opera.fecha_activacion,'YYYY/MM') = to_char(oper.fecha_activacion,'YYYY/MM') ");
		stringSqlQuery.append("           and to_char(opera.fecha_activacion,'YYYY/MM/DD') <= to_char(:fechaInicio,'YYYY/MM/DD') ");
		//
		stringSqlQuery.append("    and substr (opera.numero_contrato,0,3) <> '004' ");
		stringSqlQuery.append("       ) MAPFRE, ");
		stringSqlQuery.append("       (select count(opera.id_pros_oper) ");    
		stringSqlQuery.append("          from operaciones opera, ");
		stringSqlQuery.append("               prospecto_operaciones pr_opera, ");
		stringSqlQuery.append("               vw_pros_vehiculo_cotizacion ve_co, ");
		stringSqlQuery.append("               residencia_movtos_cotizacion re ");
		stringSqlQuery.append("         where opera.id_pros_oper = pr_opera.id_pros_oper ");
		stringSqlQuery.append("           and opera.id_pros_oper = ve_co.id_pros_oper ");
		stringSqlQuery.append("           and re.id_cotizacion =  ve_co.id_cotizacion ");
		stringSqlQuery.append("           and re.id_opcion_accesorio = 3 ");
		stringSqlQuery.append("           and pr_opera.seguro_gratis is null ");
		stringSqlQuery.append("           and pr_opera.cve_status not in (24,16) "); 
		stringSqlQuery.append("           and pr_opera.nombre_aseguradora like '%QUALITAS%' ");
		stringSqlQuery.append("           and to_char(opera.fecha_activacion,'YYYY/MM') = to_char(oper.fecha_activacion,'YYYY/MM') ");
		stringSqlQuery.append("           and to_char(opera.fecha_activacion,'YYYY/MM/DD') <= to_char(:fechaInicio,'YYYY/MM/DD')  ");
		//
		stringSqlQuery.append("    and substr (opera.numero_contrato,0,3) <> '004' ");
		stringSqlQuery.append("       ) QUALITAS, ");
		stringSqlQuery.append("       (select count(opera.id_pros_oper) ");
		stringSqlQuery.append("          from operaciones opera, ");
		stringSqlQuery.append("               prospecto_operaciones pr_opera, ");
		stringSqlQuery.append("               vw_pros_vehiculo_cotizacion ve_co, ");
		stringSqlQuery.append("               residencia_movtos_cotizacion re ");
		stringSqlQuery.append("         where opera.id_pros_oper = pr_opera.id_pros_oper ");
		stringSqlQuery.append("           and opera.id_pros_oper = ve_co.id_pros_oper ");
		stringSqlQuery.append("           and re.id_cotizacion =  ve_co.id_cotizacion ");
		stringSqlQuery.append("           and re.id_opcion_accesorio = 3 ");
		stringSqlQuery.append("           and pr_opera.seguro_gratis is null ");
		stringSqlQuery.append("           and pr_opera.cve_status not in (24,16) ");
		stringSqlQuery.append("           and pr_opera.nombre_aseguradora like '%AXA%' ");
		stringSqlQuery.append("           and to_char(opera.fecha_activacion,'YYYY/MM') = to_char(oper.fecha_activacion,'YYYY/MM') ");
		stringSqlQuery.append("           and to_char(opera.fecha_activacion,'YYYY/MM/DD') <= to_char(:fechaInicio,'YYYY/MM/DD') ");
		//
		stringSqlQuery.append("    and substr (opera.numero_contrato,0,3) <> '004' ");
		stringSqlQuery.append("       ) AXA, ");

		stringSqlQuery.append("       	       (select count(opera.id_pros_oper) ");     
		stringSqlQuery.append("       	          from operaciones opera, ");
		stringSqlQuery.append("       	               prospecto_operaciones pr_opera, ");
		stringSqlQuery.append("       	               vw_pros_vehiculo_cotizacion ve_co, ");
		stringSqlQuery.append("       	               residencia_movtos_cotizacion re ");
		stringSqlQuery.append("       	         where opera.id_pros_oper = pr_opera.id_pros_oper ");
		stringSqlQuery.append("       	           and opera.id_pros_oper = ve_co.id_pros_oper ");
		stringSqlQuery.append("       	           and re.id_cotizacion =  ve_co.id_cotizacion  ");
		stringSqlQuery.append("       	           and re.id_opcion_accesorio = 3  ");
		stringSqlQuery.append("       	           and pr_opera.seguro_gratis is null  ");
		stringSqlQuery.append("       	           and pr_opera.cve_status not in (24,16)  ");
		stringSqlQuery.append("       	           and pr_opera.nombre_aseguradora like '%ABA%' ");
		stringSqlQuery.append("                and to_char(opera.fecha_activacion,'YYYY/MM') = to_char(oper.fecha_activacion,'YYYY/MM') ");
		stringSqlQuery.append("       	           and to_char(opera.fecha_activacion,'YYYY/MM/DD') <= to_char(:fechaInicio,'YYYY/MM/DD')      ");
		//
		stringSqlQuery.append("    and substr (opera.numero_contrato,0,3) <> '004' ");
		stringSqlQuery.append("       	       ) ABA,        ");
		
		stringSqlQuery.append("       (select count(opera.id_pros_oper) ");   
		stringSqlQuery.append("           from operaciones opera, ");
		stringSqlQuery.append("                prospecto_operaciones pr_opera, ");
		stringSqlQuery.append("                vw_pros_vehiculo_cotizacion ve_co, ");
		stringSqlQuery.append("                residencia_movtos_cotizacion re ");
		stringSqlQuery.append("          where opera.id_pros_oper = pr_opera.id_pros_oper ");
		stringSqlQuery.append("            and opera.id_pros_oper = ve_co.id_pros_oper ");
		stringSqlQuery.append("            and re.id_cotizacion (+) = ve_co.id_cotizacion ");
		stringSqlQuery.append("            and re.id_opcion_accesorio (+) in (8) ");
		stringSqlQuery.append("            and pr_opera.cve_status not in (24,16) ");
		stringSqlQuery.append("            and( pr_opera.seguro_gratis is not null or re.monto <= 1) ");
		stringSqlQuery.append("            and to_char(opera.fecha_activacion,'YYYY/MM') = to_char(oper.fecha_activacion,'YYYY/MM') ");
		stringSqlQuery.append("            and to_char(opera.fecha_activacion,'YYYY/MM/DD') <= to_char(:fechaInicio,'YYYY/MM/DD')  ");
		//
		stringSqlQuery.append("    and substr (opera.numero_contrato,0,3) <> '004' ");
		stringSqlQuery.append("       ) GRATIS, ");
		stringSqlQuery.append("       (select count(opera.id_pros_oper) ");
		stringSqlQuery.append("          from operaciones opera, ");
		stringSqlQuery.append("               prospecto_operaciones pr_opera, ");
		stringSqlQuery.append("               vw_pros_vehiculo_cotizacion ve_co, ");
		stringSqlQuery.append("               residencia_movtos_cotizacion re ");
		stringSqlQuery.append("         where opera.id_pros_oper = pr_opera.id_pros_oper ");
		stringSqlQuery.append("           and opera.id_pros_oper = ve_co.id_pros_oper ");
		stringSqlQuery.append("           and re.id_cotizacion =  ve_co.id_cotizacion  ");
		stringSqlQuery.append("           and re.id_opcion_accesorio  = 8 ");
		stringSqlQuery.append("           and re.id_forma_liquidacion = 1 ");
		stringSqlQuery.append("           and pr_opera.seguro_gratis is null  ");
		stringSqlQuery.append("           and re.monto > 1 ");
		stringSqlQuery.append("           and pr_opera.cve_status not in (24,16)  ");
		stringSqlQuery.append("           and to_char(opera.fecha_activacion,'YYYY/MM') = to_char(oper.fecha_activacion,'YYYY/MM') ");
		stringSqlQuery.append("           and to_char(opera.fecha_activacion,'YYYY/MM/DD') <= to_char(:fechaInicio,'YYYY/MM/DD')  ");
		//
		stringSqlQuery.append("    and substr (opera.numero_contrato,0,3) <> '004' ");
		stringSqlQuery.append("       ) SEGURO_EXTERNO_FINANCIADO, ");
		stringSqlQuery.append("       (select count(opera.id_pros_oper) ");
		stringSqlQuery.append("          from operaciones opera, ");
		stringSqlQuery.append("               prospecto_operaciones pr_opera, ");
		stringSqlQuery.append("               vw_pros_vehiculo_cotizacion ve_co, ");
		stringSqlQuery.append("               residencia_movtos_cotizacion re ");
		stringSqlQuery.append("         where opera.id_pros_oper = pr_opera.id_pros_oper ");
		stringSqlQuery.append("           and opera.id_pros_oper = ve_co.id_pros_oper ");
		stringSqlQuery.append("           and re.id_cotizacion =  ve_co.id_cotizacion  ");
		stringSqlQuery.append("           and re.id_opcion_accesorio  = 8   ");
		stringSqlQuery.append("           and re.id_forma_liquidacion = 2   ");
		stringSqlQuery.append("           and pr_opera.seguro_gratis is null  ");
		stringSqlQuery.append("           and re.monto > 1  ");
		stringSqlQuery.append("           and pr_opera.cve_status not in (24,16) ");
		stringSqlQuery.append("           and to_char(opera.fecha_activacion,'YYYY/MM') = to_char(oper.fecha_activacion,'YYYY/MM') ");
		stringSqlQuery.append("           and to_char(opera.fecha_activacion,'YYYY/MM/DD') <= to_char(:fechaInicio,'YYYY/MM/DD') ");
		//
		stringSqlQuery.append("    and substr (opera.numero_contrato,0,3) <> '004' ");
		stringSqlQuery.append("       ) SEGURO_EXTERNO_CONTADO, ");
		
		
		
		
		stringSqlQuery.append(" round(( case when  ");
		stringSqlQuery.append(" (select count(opera.numero_contrato)    ");
		stringSqlQuery.append(" from operaciones opera,  ");
		stringSqlQuery.append(" prospecto_operaciones pr_opera  ");
		stringSqlQuery.append(" where opera.id_pros_oper = pr_opera.id_pros_oper   ");
		stringSqlQuery.append(" and pr_opera.cve_status not in (24,16)  ");
		stringSqlQuery.append(" and to_char(opera.fecha_activacion,'YYYY/MM') >= (to_char(sysdate - 1 - 365,'YYYY') || '/01')  ");
		stringSqlQuery.append(" and to_char(opera.fecha_activacion,'YYYY/MM/DD') <= (to_char(sysdate - 1,'YYYY/MM/DD'))  ");
		stringSqlQuery.append(" and to_char(opera.fecha_activacion,'YYYY/MM') = to_char(oper.fecha_activacion,'YYYY/MM')  ");
		//
		stringSqlQuery.append("    and substr (opera.numero_contrato,0,3) <> '004' ");
		stringSqlQuery.append(" ) > 0   ");
		stringSqlQuery.append(" then ");
		stringSqlQuery.append(" (select count(opera.id_pros_oper)   ");
		stringSqlQuery.append(" from operaciones opera,  ");
		stringSqlQuery.append(" prospecto_operaciones pr_opera,  ");
		stringSqlQuery.append(" vw_pros_vehiculo_cotizacion ve_co,  ");
		stringSqlQuery.append(" residencia_movtos_cotizacion re  ");
		stringSqlQuery.append(" where opera.id_pros_oper = pr_opera.id_pros_oper  ");
		stringSqlQuery.append(" and opera.id_pros_oper = ve_co.id_pros_oper  ");
		stringSqlQuery.append(" and re.id_cotizacion =  ve_co.id_cotizacion  ");
		stringSqlQuery.append(" and re.id_opcion_accesorio = 3   ");
		stringSqlQuery.append(" and pr_opera.seguro_gratis is null   ");
		stringSqlQuery.append(" and pr_opera.cve_status not in (24,16)   ");
		stringSqlQuery.append(" and to_char(opera.fecha_activacion,'YYYY/MM') = to_char(oper.fecha_activacion,'YYYY/MM')  ");
		stringSqlQuery.append(" and to_char(opera.fecha_activacion,'YYYY/MM/DD') <= to_char(to_date('2018/12/31','YYYY/MM/DD'),'YYYY/MM/DD')  ");
		//
		stringSqlQuery.append("    and substr (opera.numero_contrato,0,3) <> '004' ");
		stringSqlQuery.append(" )/   ");
		stringSqlQuery.append(" (select count(opera.numero_contrato)    ");
		stringSqlQuery.append(" from operaciones opera,  ");
		stringSqlQuery.append(" prospecto_operaciones pr_opera  ");
		stringSqlQuery.append(" where opera.id_pros_oper = pr_opera.id_pros_oper   ");
		stringSqlQuery.append(" and pr_opera.cve_status not in (24,16)  ");
		stringSqlQuery.append(" and to_char(opera.fecha_activacion,'YYYY/MM') >= (to_char(sysdate - 1 - 365,'YYYY') || '/01')  ");
		stringSqlQuery.append(" and to_char(opera.fecha_activacion,'YYYY/MM/DD') <= (to_char(sysdate - 1,'YYYY/MM/DD'))  ");
		stringSqlQuery.append(" and to_char(opera.fecha_activacion,'YYYY/MM') = to_char(oper.fecha_activacion,'YYYY/MM')  ");
		//
		stringSqlQuery.append("    and substr (opera.numero_contrato,0,3) <> '004' ");
		stringSqlQuery.append(" )  ");
		stringSqlQuery.append(" else 0 end ");
		stringSqlQuery.append(" ),4) PENETRACION_POR   ");
		
		
//		stringSqlQuery.append("       round(((select count(opera.id_pros_oper)  ");
//		stringSqlQuery.append("           from operaciones opera, ");
//		stringSqlQuery.append("                prospecto_operaciones pr_opera, ");
//		stringSqlQuery.append("                vw_pros_vehiculo_cotizacion ve_co, ");
//		stringSqlQuery.append("                residencia_movtos_cotizacion re ");
//		stringSqlQuery.append("          where opera.id_pros_oper = pr_opera.id_pros_oper ");
//		stringSqlQuery.append("            and opera.id_pros_oper = ve_co.id_pros_oper ");
//		stringSqlQuery.append("            and re.id_cotizacion =  ve_co.id_cotizacion ");
//		stringSqlQuery.append("            and re.id_opcion_accesorio = 3  ");
//		stringSqlQuery.append("            and pr_opera.seguro_gratis is null  ");
//		stringSqlQuery.append("            and pr_opera.cve_status not in (24,16)  ");
//		stringSqlQuery.append("            and to_char(opera.fecha_activacion,'YYYY/MM') = to_char(oper.fecha_activacion,'YYYY/MM') ");
//		stringSqlQuery.append("            and to_char(opera.fecha_activacion,'YYYY/MM/DD') <= to_char(:fechaInicio,'YYYY/MM/DD') ");
//		stringSqlQuery.append("        )/  ");
//		stringSqlQuery.append("        (select count(opera.numero_contrato) ");  
//		stringSqlQuery.append("        from operaciones opera, ");
//		stringSqlQuery.append("             prospecto_operaciones pr_opera ");
//		stringSqlQuery.append("        where opera.id_pros_oper = pr_opera.id_pros_oper "); 
//		stringSqlQuery.append("          and pr_opera.cve_status not in (24,16) ");// ---no cancelado o anulado 
//		stringSqlQuery.append("          and to_char(opera.fecha_activacion,'YYYY/MM') >= (to_char(sysdate - 1 - 365,'YYYY') || '/01') ");
//		stringSqlQuery.append("          and to_char(opera.fecha_activacion,'YYYY/MM/DD') <= (to_char(sysdate - 1,'YYYY/MM/DD')) ");
//		stringSqlQuery.append("          and to_char(opera.fecha_activacion,'YYYY/MM') = to_char(oper.fecha_activacion,'YYYY/MM') ");
//		stringSqlQuery.append("        ) ");
//
//		stringSqlQuery.append("       ),4) PENETRACION_POR "); 

	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {

		stringSqlQuery.append("from operaciones oper, ");
		stringSqlQuery.append("     prospecto_operaciones pr_op ");
	
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("where oper.id_pros_oper = pr_op.id_pros_oper  ");
		stringSqlQuery.append("  and pr_op.cve_status not in (24,16)  ");
		stringSqlQuery.append("  and to_char(oper.fecha_activacion,'YYYY/MM') >= (to_char(:fechaInicio - 365,'YYYY') || '/01') ");
		stringSqlQuery.append("  and to_char(oper.fecha_activacion,'YYYY/MM/DD') <= (to_char(:fechaInicio,'YYYY/MM/DD')) ");
		//
		stringSqlQuery.append("    and substr (oper.numero_contrato,0,3) <> '004' ");
	}

	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("fechaInicio", fechaInicio);
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("group by to_char(oper.fecha_activacion,'YYYY/MM'),oper.fecha_activacion ");
		stringSqlQuery.append("order by to_char(oper.fecha_activacion,'YYYY/MM') ");
	}

	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SeguimientoComercialDiarioSegurosMensual.class);	
		
	}
}

