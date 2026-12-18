package finanmadrid.persistencia.filters.reportes;

import java.util.Date;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.dominio.archivos.ArchivoConstantes.ArchivosExcelHoja;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SeguimientoComercialDiarioCuadroDiarioMontoPagado;

/**
 * 
 * @author MCHAVEZ
 * @since 05/10/2018
 * 
 */
public class SeguimientoComercialDiarioCuadroDiarioMontoPagadoSqlFilter extends SqlFilter{

	private Date fechaInicio;
	private ArchivosExcelHoja reporte;
	
	public SeguimientoComercialDiarioCuadroDiarioMontoPagadoSqlFilter(ArchivosExcelHoja reporte, Date fechaInicio) {
		super();
		this.fechaInicio = fechaInicio;
		this.reporte = reporte;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append(" select dpn.nombre OFICINA, ");
		stringSqlQuery.append("    sum(case when pr_op.cve_status not in (24,16) "); 
		stringSqlQuery.append("              and to_char(oper.fecha_activacion,'YYYY/MM') = to_char(:fechaInicio,'YYYY/MM') ");  
		stringSqlQuery.append("              and to_char(oper.fecha_activacion,'YYYY/MM/DD') <= to_char(:fechaInicio,'YYYY/MM/DD') "); 
		stringSqlQuery.append(" 	           then paf.Auto + paf.Seguro_Vida + paf.Seguro_Auto + paf.Comision_Apertura + paf.Localizador + ");
		stringSqlQuery.append(" 	                paf.Garantia_Extendida + paf.Accesorios + paf.Otros_Gastos + paf.asistencia_integral + paf.garantia_estetica + paf.plus_key + paf.cero_deducible + paf.llanta_rin + paf.asistencia_funeraria + paf.car_cover  ");  
		stringSqlQuery.append(" 	           else 0 end)  MONTO_PAGADO_MENSUAL   ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {

		stringSqlQuery.append(" from datos_per_niveles dpn, ");
		stringSqlQuery.append("  cat_nivel_1 cn_1, ");
		stringSqlQuery.append("  datos_per_niveles dpn_op, ");
		stringSqlQuery.append("  prospecto_operaciones pr_op, ");
		stringSqlQuery.append("  operaciones oper, ");
		stringSqlQuery.append(" vw_pros_accesorios_financiados paf ");
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append(" where dpn.id_nivel_1 = cn_1.id_nivel_1 ");
		stringSqlQuery.append(" and dpn.id_nivel_2 is null ");
		stringSqlQuery.append(" and cn_1.visible = 'S' ");
		stringSqlQuery.append(" and dpn_op.id_nivel_1 (+) = dpn.id_nivel_1 ");
		stringSqlQuery.append(" and pr_op.id_datos_per_nivel (+) = dpn_op.id_datos_per_nivel ");
		stringSqlQuery.append(" and oper.id_pros_oper (+) = pr_op.id_pros_oper ");
		stringSqlQuery.append(" and oper.id_pros_oper = paf.id_pros_oper (+) ");
		//
		stringSqlQuery.append("    and substr (oper.numero_contrato,0,3) <> '004' ");
		stringSqlQuery.append(" group by dpn.id_nivel_1, dpn.nombre ");
	}

	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("fechaInicio", fechaInicio);
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("order by dpn.id_nivel_1 ");
	}

	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SeguimientoComercialDiarioCuadroDiarioMontoPagado.class);
		
	}
}

