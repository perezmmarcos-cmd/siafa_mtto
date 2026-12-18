package finanmadrid.persistencia.filters.reportes;

import java.util.Date;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.dominio.archivos.ArchivoConstantes.ArchivosExcelHoja;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SeguimientoComercialDiarioCuadroColocacion;

/**
 * 
 * @author MCHAVEZ
 *
 */
public class SeguimientoComercialDiarioCuadroColocacionSqlFilter extends SqlFilter{

	private Date fechaInicio;
	private ArchivosExcelHoja reporte;
	
	public SeguimientoComercialDiarioCuadroColocacionSqlFilter(ArchivosExcelHoja reporte, Date fechaInicio) {
		super();
		this.fechaInicio = fechaInicio;
		this.reporte = reporte;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append("select to_char(oper.fecha_activacion,'YYYY/MM/DD') FECHA_PAGO, ");
		stringSqlQuery.append("       count(oper.numero_contrato) NO_CREDITOS_DIARIO, ");
		stringSqlQuery.append("       sum(paf.Auto + paf.Seguro_Vida + paf.Seguro_Auto + paf.Comision_Apertura + paf.Localizador + ");
		stringSqlQuery.append("           paf.Garantia_Extendida + paf.Accesorios + paf.Otros_Gastos + paf.asistencia_integral + paf.GARANTIA_ESTETICA + paf.plus_key + paf.cero_deducible + paf.llanta_rin + paf.asistencia_funeraria + paf.car_cover)  ");
		stringSqlQuery.append("       MONTO_DIARIO_DE_COLOCACION,    ");
		stringSqlQuery.append("       round((sum(paf.Auto + paf.Seguro_Vida + paf.Seguro_Auto + paf.Comision_Apertura + paf.Localizador + ");
		stringSqlQuery.append("                  paf.Garantia_Extendida + paf.Accesorios + paf.Otros_Gastos + paf.asistencia_integral + paf.GARANTIA_ESTETICA + paf.plus_key + paf.cero_deducible + paf.llanta_rin + paf.asistencia_funeraria + paf.car_cover) / ");
		stringSqlQuery.append("             count(oper.numero_contrato) ");
//		stringSqlQuery.append("             (select count(opera.numero_contrato) ");
//		stringSqlQuery.append("                from operaciones opera, ");
//		stringSqlQuery.append("                     prospecto_operaciones pr_opera ");
//		stringSqlQuery.append("               where opera.id_pros_oper = pr_opera.id_pros_oper ");
//		stringSqlQuery.append("                 and pr_opera.cve_status not in (24,16)  ");
//		stringSqlQuery.append("                 and to_char(opera.fecha_activacion,'YYYY/MM/DD') = to_char(oper.fecha_activacion,'YYYY/MM/DD')) ");
		stringSqlQuery.append("          ),2) ");
		stringSqlQuery.append("       PROMEDIO_DIARIO_DE_COLOCACION ");

	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {

		stringSqlQuery.append("from operaciones oper, ");
		stringSqlQuery.append("     prospecto_operaciones pr_op, ");
		stringSqlQuery.append("     vw_pros_accesorios_financiados paf ");
	
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append("where oper.id_pros_oper = paf.id_pros_oper   ");
		stringSqlQuery.append("  and oper.id_pros_oper = pr_op.id_pros_oper ");
		stringSqlQuery.append("  and pr_op.cve_status not in (24,16)  ");
		stringSqlQuery.append("  and to_char(oper.fecha_activacion,'YYYY/MM') = to_char(:fechaInicio,'YYYY/MM') ");
		stringSqlQuery.append("  and to_char(oper.fecha_activacion,'YYYY/MM/DD') <= to_char(:fechaInicio,'YYYY/MM/DD') ");
		//
		stringSqlQuery.append("    and substr (oper.numero_contrato,0,3) <> '004' ");
	}

	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("fechaInicio", fechaInicio);
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append("group by to_char(oper.fecha_activacion,'YYYY/MM/DD') ");
		stringSqlQuery.append("order by to_char(oper.fecha_activacion,'YYYY/MM/DD') ");
		
	}

	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SeguimientoComercialDiarioCuadroColocacion.class);
		
	}
}

