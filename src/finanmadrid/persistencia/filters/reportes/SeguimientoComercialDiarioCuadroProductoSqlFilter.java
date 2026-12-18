package finanmadrid.persistencia.filters.reportes;

import java.util.Date;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.dominio.archivos.ArchivoConstantes.ArchivosExcelHoja;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SeguimientoComercialDiarioCuadroProducto;


/**
 * 
 * @author MCHAVEZ
 *
 */
public class SeguimientoComercialDiarioCuadroProductoSqlFilter extends SqlFilter{

	private Date fechaInicio;
	private ArchivosExcelHoja reporte;
	
	public SeguimientoComercialDiarioCuadroProductoSqlFilter(ArchivosExcelHoja reporte, Date fechaInicio) {
		super();
		this.fechaInicio = fechaInicio;
		this.reporte = reporte;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append("select cat.nombre PRODUCTO,  ");
		stringSqlQuery.append("       count(cat.nombre) NO_CONTRATOS,    ");
		stringSqlQuery.append("       sum(paf.Auto + paf.Seguro_Vida + paf.Seguro_Auto + paf.Comision_Apertura + paf.Localizador + ");
		stringSqlQuery.append("           paf.Garantia_Extendida + paf.Accesorios + paf.Otros_Gastos + paf.asistencia_integral + paf.GARANTIA_ESTETICA + paf.plus_key + paf.cero_deducible + paf.llanta_rin + paf.asistencia_funeraria + paf.car_cover)  ");
		stringSqlQuery.append("           MONTO_COLOCACION, ");
		stringSqlQuery.append("       round((count(cat.nombre) /  ");
		stringSqlQuery.append("                           (select count(*) ");
		stringSqlQuery.append("                              from operaciones opera, ");
		stringSqlQuery.append("                                   prospecto_operaciones pr_opera ");
		stringSqlQuery.append("                             where opera.id_pros_oper = pr_opera.id_pros_oper ");
		stringSqlQuery.append("                               and pr_opera.cve_status not in (24,16) ");
		stringSqlQuery.append("                               and to_char(opera.fecha_activacion,'YYYY/MM') = to_char(:fechaInicio,'YYYY/MM') ");
		stringSqlQuery.append("                               and to_char(opera.fecha_activacion,'YYYY/MM/DD') <= to_char(:fechaInicio,'YYYY/MM/DD')  ");
		//
		stringSqlQuery.append("    and substr (opera.numero_contrato,0,3) <> '004' ");
		stringSqlQuery.append("                           )),4) ");
		stringSqlQuery.append("      CANT_POR,    ");
		stringSqlQuery.append("       round((sum(paf.Auto + paf.Seguro_Vida + paf.Seguro_Auto + paf.Comision_Apertura + paf.Localizador + ");
		stringSqlQuery.append("                  paf.Garantia_Extendida + paf.Accesorios + paf.Otros_Gastos + paf.asistencia_integral + paf.GARANTIA_ESTETICA + paf.plus_key + paf.cero_deducible + paf.llanta_rin + paf.asistencia_funeraria + paf.car_cover) /  ");
		stringSqlQuery.append("                           (select sum(pa.Auto + pa.Seguro_Vida + pa.Seguro_Auto + pa.Comision_Apertura + pa.Localizador + ");
		stringSqlQuery.append("                                       pa.Garantia_Extendida + pa.Accesorios + pa.Otros_Gastos+ + pa.asistencia_integral + pa.GARANTIA_ESTETICA + pa.plus_key + pa.cero_deducible + pa.llanta_rin + pa.asistencia_funeraria + pa.car_cover) ");
		stringSqlQuery.append("                              from operaciones opera, ");
		stringSqlQuery.append("                                   prospecto_operaciones pr_opera, ");
		stringSqlQuery.append("                                   vw_pros_accesorios_financiados pa ");
		stringSqlQuery.append("                             where opera.id_pros_oper = pr_opera.id_pros_oper ");
		stringSqlQuery.append("                               and opera.id_pros_oper = pa.id_pros_oper  ");
		stringSqlQuery.append("                               and pr_opera.cve_status not in (24,16) ");
		stringSqlQuery.append("                               and to_char(opera.fecha_activacion,'YYYY/MM') = to_char(:fechaInicio,'YYYY/MM') ");
		stringSqlQuery.append("                               and to_char(opera.fecha_activacion,'YYYY/MM/DD') <= to_char(:fechaInicio,'YYYY/MM/DD')  ");
		//
		stringSqlQuery.append("    and substr (opera.numero_contrato,0,3) <> '004' ");
		stringSqlQuery.append("                           )),4) ");
		stringSqlQuery.append("      MONTO_POR ");

	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {

		stringSqlQuery.append("from operaciones oper, ");
		stringSqlQuery.append("     prospecto_operaciones pr_op, ");
		stringSqlQuery.append("     vw_pros_vehiculo_cotizacion ve_co, ");
		stringSqlQuery.append("     cotizaciones cot, ");
		stringSqlQuery.append("     condiciones_tarifa ct, ");
		stringSqlQuery.append("     cat_tarifas cat, ");
		stringSqlQuery.append("     vw_pros_accesorios_financiados paf ");
	
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append("where oper.id_pros_oper = ve_co.id_pros_oper ");
		stringSqlQuery.append("  and oper.id_pros_oper = pr_op.id_pros_oper ");
		stringSqlQuery.append("  and oper.id_pros_oper = paf.id_pros_oper  ");
		stringSqlQuery.append("  and cot.id_cotizacion = ve_co.id_cotizacion  ");
		stringSqlQuery.append("  and ct.id_condicion = cot.id_condicion ");
		stringSqlQuery.append("  and cat.cve_tarifa = ct.cve_tarifa ");
		stringSqlQuery.append("  and pr_op.cve_status not in (24,16) ");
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
		
		stringSqlQuery.append("group by cat.nombre ");
		stringSqlQuery.append("order by cat.nombre ");
		
	}

	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SeguimientoComercialDiarioCuadroProducto.class);
		
	}
}

