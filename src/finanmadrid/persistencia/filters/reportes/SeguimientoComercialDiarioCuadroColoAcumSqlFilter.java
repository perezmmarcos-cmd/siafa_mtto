package finanmadrid.persistencia.filters.reportes;

import java.util.Date;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.dominio.archivos.ArchivoConstantes.ArchivosExcelHoja;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SeguimientoComercialDiarioCuadroColoAcum;

/**
 * 
 * @author MCHAVEZ
 *
 */
public class SeguimientoComercialDiarioCuadroColoAcumSqlFilter extends SqlFilter{

	private Date fechaInicio;
	private ArchivosExcelHoja reporte;
	
	public SeguimientoComercialDiarioCuadroColoAcumSqlFilter(ArchivosExcelHoja reporte, Date fechaInicio) {
		super();
		this.fechaInicio = fechaInicio;
		this.reporte = reporte;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append("select tc.fecha FECHA, ");
		stringSqlQuery.append("       (select count(opera.numero_contrato) ");
		stringSqlQuery.append("          from operaciones opera, ");
		stringSqlQuery.append("               prospecto_operaciones pr_opera  ");
		stringSqlQuery.append("         where opera.id_pros_oper = pr_opera.id_pros_oper ");
		stringSqlQuery.append("           and pr_opera.cve_status not in (24,16)  ");
		stringSqlQuery.append("           and to_char(opera.fecha_activacion,'YYYY/MM/DD') <= tc.fecha ");
		stringSqlQuery.append("           and to_char(opera.fecha_activacion,'YYYY/MM/DD') >= to_char(:fechaInicio,'YYYY/MM') || '/01'   ");
		//
		stringSqlQuery.append("    and substr (opera.numero_contrato,0,3) <> '004' ");
		stringSqlQuery.append("        ) NO_CREDITOS_DIARIOS_ACUM, ");
		stringSqlQuery.append("       (select sum(pafi.Auto + pafi.Seguro_Vida + pafi.Seguro_Auto + pafi.Comision_Apertura + pafi.Localizador + ");
		stringSqlQuery.append("                   pafi.Garantia_Extendida + pafi.Accesorios + pafi.Otros_Gastos + pafi.asistencia_integral + pafi.GARANTIA_ESTETICA + pafi.plus_key + pafi.cero_deducible + pafi.llanta_rin + pafi.asistencia_funeraria + pafi.car_cover)  ");
		stringSqlQuery.append("          from operaciones opera, ");
		stringSqlQuery.append("               prospecto_operaciones pr_opera, ");
		stringSqlQuery.append("                vw_pros_accesorios_financiados pafi ");
		stringSqlQuery.append("         where opera.id_pros_oper = pr_opera.id_pros_oper ");
		stringSqlQuery.append("           and opera.id_pros_oper = pafi.id_pros_oper   ");
		stringSqlQuery.append("           and pr_opera.cve_status not in (24,16)  ");
		stringSqlQuery.append("           and to_char(opera.fecha_activacion,'YYYY/MM/DD') <= tc.fecha ");
		stringSqlQuery.append("           and to_char(opera.fecha_activacion,'YYYY/MM/DD') >= to_char(:fechaInicio,'YYYY/MM') || '/01'   ");
		//
		stringSqlQuery.append("    and substr (opera.numero_contrato,0,3) <> '004' ");
		stringSqlQuery.append("       ) MONTO_DIARIO_COLOCACION_ACUM, ");
		stringSqlQuery.append("       round ");
		stringSqlQuery.append("       ((      ");
		stringSqlQuery.append("         ((select pc.numero_operaciones ");
		stringSqlQuery.append("             from cat_periodos_contables cpc, ");
		stringSqlQuery.append("                  fmatf_t_presupuesto_comercial pc ");
		stringSqlQuery.append("            where cpc.periodo = to_char(:fechaInicio,'YYYYMM')  ");
		stringSqlQuery.append("              and pc.id_periodo = cpc.id_periodo ");
		stringSqlQuery.append("          ) *   ");
		stringSqlQuery.append("          (select to_number(substr(tc.fecha,9,2))/  ");
		stringSqlQuery.append("                  to_number(to_char(last_day(:fechaInicio),'DD')) ");
		stringSqlQuery.append("             from dual) ");
		stringSqlQuery.append("         ) ");
		stringSqlQuery.append("       ),0) NO_CREDITOS_META,  ");
		stringSqlQuery.append("       round ");
		stringSqlQuery.append("       ((      ");
		stringSqlQuery.append("          ((select pc.importe ");
		stringSqlQuery.append("              from cat_periodos_contables cpc, ");
		stringSqlQuery.append("                   fmatf_t_presupuesto_comercial pc ");
		stringSqlQuery.append("             where cpc.periodo = to_char(:fechaInicio,'YYYYMM') ");
		stringSqlQuery.append("            and pc.id_periodo = cpc.id_periodo ");
		stringSqlQuery.append("           ) *   ");
		stringSqlQuery.append("           (select to_number(substr(tc.fecha,9,2))/  ");
		stringSqlQuery.append("                   to_number(to_char(last_day(:fechaInicio),'DD')) ");
		stringSqlQuery.append("              from dual) ");
		stringSqlQuery.append("          )      ");
		stringSqlQuery.append("       ),2) SALDO_META,          ");
		stringSqlQuery.append("       (select pc.numero_operaciones ");
		stringSqlQuery.append("          from cat_periodos_contables cpc, ");
		stringSqlQuery.append("               fmatf_t_presupuesto_comercial pc ");
		stringSqlQuery.append("         where cpc.periodo = to_char(:fechaInicio,'YYYYMM')  ");
		stringSqlQuery.append("           and pc.id_periodo = cpc.id_periodo ");
		stringSqlQuery.append("       ) META_ESPERADA_CREDITOS,      ");
		stringSqlQuery.append("       (select pc.importe ");
		stringSqlQuery.append("          from cat_periodos_contables cpc, ");
		stringSqlQuery.append("               fmatf_t_presupuesto_comercial pc ");
		stringSqlQuery.append("         where cpc.periodo = to_char(:fechaInicio,'YYYYMM')  ");
		stringSqlQuery.append("           and pc.id_periodo = cpc.id_periodo ");
		stringSqlQuery.append("       ) SALDO_ESPERADO, ");
		stringSqlQuery.append("       to_number(to_char(last_day(:fechaInicio),'DD')) DIAS_TOTALES_DEL_MES, ");
		stringSqlQuery.append("       to_number(substr(tc.fecha,9,2)) DIAS_TRANSCURRIDOS  ");

	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {

		stringSqlQuery.append("from (select to_char(oper.fecha_activacion,'YYYY/MM/DD') FECHA  ");
		stringSqlQuery.append("        from operaciones oper, ");
		stringSqlQuery.append("             prospecto_operaciones pr_op, ");
		stringSqlQuery.append("             vw_pros_accesorios_financiados paf ");
		stringSqlQuery.append("       where oper.id_pros_oper = pr_op.id_pros_oper ");
		stringSqlQuery.append("         and oper.id_pros_oper = paf.id_pros_oper   ");
		stringSqlQuery.append("         and pr_op.cve_status not in (24,16)  ");
		stringSqlQuery.append("         and to_char(oper.fecha_activacion,'YYYY/MM') = to_char(:fechaInicio,'YYYY/MM') ");
		stringSqlQuery.append("         and to_char(oper.fecha_activacion,'YYYY/MM/DD') <= to_char(:fechaInicio,'YYYY/MM/DD') ");
		//
		stringSqlQuery.append("    and substr (oper.numero_contrato,0,3) <> '004' ");
		stringSqlQuery.append("      group by to_char(oper.fecha_activacion,'YYYY/MM/DD') ");
		stringSqlQuery.append("     ) tc ");
	
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		
	}

	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("fechaInicio", fechaInicio);
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append("order by tc.fecha ");
		
	}

	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SeguimientoComercialDiarioCuadroColoAcum.class);
		
	}
}

