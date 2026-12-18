package finanmadrid.persistencia.filters.reportes;

import java.util.Date;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.dominio.archivos.ArchivoConstantes.ArchivosExcelHoja;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SeguimientoComercialDiarioDetalleMarca;

/**
 * 
 * @author MCHAVEZ
 *
 */
public class SeguimientoComercialDiarioDetalleMarcaSqlFilter extends SqlFilter{

	private Date fechaInicio;
	private ArchivosExcelHoja reporte;
	
	public SeguimientoComercialDiarioDetalleMarcaSqlFilter(ArchivosExcelHoja reporte, Date fechaInicio) {
		super();
		this.fechaInicio = fechaInicio;
		this.reporte = reporte;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select cm.descripcion MARCA, ");
		stringSqlQuery.append(" cmo.descripcion SUB_TIPO, ");
		stringSqlQuery.append(" count(*) NUMERO, ");
		stringSqlQuery.append(" sum(cot.valor_vehiculo) VALOR_FACTURA, ");
		stringSqlQuery.append(" sum(paf.Auto + paf.Seguro_Vida + paf.Seguro_Auto + paf.Comision_Apertura + paf.Localizador + ");
		stringSqlQuery.append(" paf.Garantia_Extendida +paf.Accesorios + paf.Otros_Gastos + paf.asistencia_integral + paf.GARANTIA_ESTETICA + paf.plus_key + paf.cero_deducible + paf.llanta_rin + paf.asistencia_funeraria + paf.car_cover) IMPORTE_FINANCIADO, ");
		stringSqlQuery.append(" sum(cot.enganche) ENGANCHE, ");
		stringSqlQuery.append(" round (sum(cot.enganche) / "); 
		stringSqlQuery.append(" sum(cot.valor_vehiculo),4) ENGANCHE_POR, ");
		stringSqlQuery.append(" round(count(*)/ ");
		stringSqlQuery.append(" (select count(*) ");
		stringSqlQuery.append(" from operaciones opera, ");
		stringSqlQuery.append(" prospecto_operaciones pr_opera ");
		stringSqlQuery.append(" where opera.id_pros_oper = pr_opera.id_pros_oper ");
		stringSqlQuery.append(" and pr_opera.cve_status not in (24,16) ");
		stringSqlQuery.append(" and to_char(opera.fecha_activacion,'YYYY/MM') = to_char(:fechaInicio,'YYYY/MM') ");
		stringSqlQuery.append(" and to_char(opera.fecha_activacion,'YYYY/MM/DD') <= to_char(:fechaInicio,'YYYY/MM/DD') ");
		//
		stringSqlQuery.append("    and substr (opera.numero_contrato,0,3) <> '004' ");
		stringSqlQuery.append(" ),4) CANT_POR, ");
		stringSqlQuery.append(" round(sum(paf.Auto + paf.Seguro_Vida + paf.Seguro_Auto + paf.Comision_Apertura + paf.Localizador + ");
		stringSqlQuery.append(" paf.Garantia_Extendida +paf.Accesorios + paf.Otros_Gastos + paf.asistencia_integral + paf.GARANTIA_ESTETICA + paf.plus_key + paf.cero_deducible + paf.llanta_rin + paf.asistencia_funeraria + paf.car_cover) / ");
		stringSqlQuery.append(" (select sum(pafi.Auto + pafi.Seguro_Vida + pafi.Seguro_Auto + pafi.Comision_Apertura + pafi.Localizador + ");
		stringSqlQuery.append(" pafi.Garantia_Extendida +pafi.Accesorios + pafi.Otros_Gastos + pafi.asistencia_integral + pafi.GARANTIA_ESTETICA + pafi.plus_key + pafi.cero_deducible + pafi.llanta_rin + pafi.asistencia_funeraria + pafi.car_cover) ");
		stringSqlQuery.append(" from operaciones opera, ");
		stringSqlQuery.append(" prospecto_operaciones pr_opera, ");
		stringSqlQuery.append(" vw_pros_accesorios_financiados pafi ");
		stringSqlQuery.append(" where opera.id_pros_oper = pr_opera.id_pros_oper ");
		stringSqlQuery.append(" and opera.id_pros_oper = pafi.id_pros_oper ");
		stringSqlQuery.append(" and pr_opera.cve_status not in (24,16) ");
		stringSqlQuery.append(" and to_char(opera.fecha_activacion,'YYYY/MM') = to_char(:fechaInicio,'YYYY/MM') ");
		stringSqlQuery.append(" and to_char(opera.fecha_activacion,'YYYY/MM/DD') <= to_char(:fechaInicio,'YYYY/MM/DD') ");
		//
		stringSqlQuery.append(" and substr (opera.numero_contrato,0,3) <> '004' ");
		stringSqlQuery.append(" ),4) MONTO_POR ");

	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {

		stringSqlQuery.append(" from operaciones oper, ");
		stringSqlQuery.append(" prospecto_operaciones pr_op, ");
		stringSqlQuery.append(" vw_pros_accesorios_financiados paf, ");
		stringSqlQuery.append(" vw_pros_vehiculo_cotizacion ve_co, ");
		stringSqlQuery.append(" cotizaciones cot, ");
		stringSqlQuery.append(" vehiculos ve, ");
		stringSqlQuery.append(" cat_marcas cm, ");
		stringSqlQuery.append(" cat_modelos cmo ");
	
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("where oper.id_pros_oper = pr_op.id_pros_oper ");
		stringSqlQuery.append(" and oper.id_pros_oper = paf.id_pros_oper ");
		stringSqlQuery.append(" and oper.id_pros_oper = ve_co.id_pros_oper ");
		stringSqlQuery.append(" and cot.id_cotizacion = ve_co.id_cotizacion "); 
		stringSqlQuery.append(" and ve.id_vehiculo = ve_co.id_vehiculo "); 
		stringSqlQuery.append(" and cm.cve_marca = ve.cve_marca ");
		stringSqlQuery.append(" and cmo.cve_modelo = ve.cve_modelo ");
		stringSqlQuery.append(" and cmo.anio = ve.anio ");
		stringSqlQuery.append(" and cmo.cve_ramo = ve.cve_ramo ");
		stringSqlQuery.append(" and cmo.cve_marca = ve.cve_marca ");
		stringSqlQuery.append(" and pr_op.cve_status not in (24,16) ");
		stringSqlQuery.append(" and to_char(oper.fecha_activacion,'YYYY/MM') = to_char(:fechaInicio,'YYYY/MM') ");
		stringSqlQuery.append(" and to_char(oper.fecha_activacion,'YYYY/MM/DD') <= to_char(:fechaInicio,'YYYY/MM/DD') ");
		//
		stringSqlQuery.append("    and substr (oper.numero_contrato,0,3) <> '004' ");
	}

	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("fechaInicio", fechaInicio);
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" group by cm.descripcion,cmo.descripcion ");
		stringSqlQuery.append(" order by cm.descripcion,cmo.descripcion ");
	}

	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SeguimientoComercialDiarioDetalleMarca.class);
		
	}
}

