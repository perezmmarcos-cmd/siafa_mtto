package finanmadrid.persistencia.filters.reportes;

import java.util.Date;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.dominio.archivos.ArchivoConstantes.ArchivosExcelHoja;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SeguimientoComercialDiarioSegurosOrigen;

/**
 * 
 * @author MCHAVEZ
 *
 */
public class SeguimientoComercialDiarioSegurosOrigenSqlFilter extends SqlFilter{

	private Date fechaInicio;
	private ArchivosExcelHoja reporte;
	
	public SeguimientoComercialDiarioSegurosOrigenSqlFilter(ArchivosExcelHoja reporte, Date fechaInicio) {
		super();
		this.fechaInicio = fechaInicio;
		this.reporte = reporte;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" select tabla2.ORIGEN, "); 
		stringSqlQuery.append(" tabla2.ASEGURADORA, ");
		stringSqlQuery.append(" count(*) NO_POLIZAS ");
		stringSqlQuery.append(" from ( ");
		stringSqlQuery.append(" select case when pr_op.seguro_gratis is not null ");
		stringSqlQuery.append(" then pr_op.seguro_gratis ");
		stringSqlQuery.append(" when (select caf.descripcion ");  
		stringSqlQuery.append(" from residencia_movtos_cotizacion re,  ");
		stringSqlQuery.append(" cat_opciones_accesorios coa, ");
		stringSqlQuery.append(" cat_accesorios_financiados caf ");
		stringSqlQuery.append(" where re.id_cotizacion =  ve_co.id_cotizacion  ");
		stringSqlQuery.append(" and re.id_opcion_accesorio = coa.id_opcion_accesorio  ");
		stringSqlQuery.append(" and coa.id_accesorio_financiado = caf.id_accesorio_financiado ");
		stringSqlQuery.append(" and coa.id_accesorio_financiado = 8 ");
		stringSqlQuery.append(" ) is not null ");
		stringSqlQuery.append(" then 'Seguro Especial' ");
		stringSqlQuery.append(" else 'FinanMadrid' ");
		stringSqlQuery.append(" end ORIGEN, ");
		stringSqlQuery.append(" case when (select caf.descripcion  ");
		stringSqlQuery.append(" from  residencia_movtos_cotizacion re, ");
		stringSqlQuery.append(" cat_opciones_accesorios coa, ");
		stringSqlQuery.append(" cat_accesorios_financiados caf ");
		stringSqlQuery.append(" where re.id_cotizacion =  ve_co.id_cotizacion  ");
		stringSqlQuery.append(" and re.id_opcion_accesorio = coa.id_opcion_accesorio    ");
		stringSqlQuery.append(" and coa.id_accesorio_financiado = caf.id_accesorio_financiado    ");
		stringSqlQuery.append(" and coa.id_accesorio_financiado = 8) is not null  ");
		stringSqlQuery.append(" then 'Externas'  ");
		stringSqlQuery.append(" else pr_op.nombre_aseguradora ");
		stringSqlQuery.append(" end ASEGURADORA ");

	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {

		stringSqlQuery.append(" from operaciones oper, ");
		stringSqlQuery.append(" prospecto_operaciones pr_op, ");
		stringSqlQuery.append(" prospecto pr, ");
		stringSqlQuery.append(" datos_per_niveles dpn, ");
		stringSqlQuery.append(" cat_nivel_1 cn1, ");
		stringSqlQuery.append(" fmatf_t_cat_aseguradoras ca, ");
		stringSqlQuery.append(" fmatf_t_cat_tipo_broker ctb, ");
		stringSqlQuery.append(" vw_pros_accesorios_financiados paf, ");
		stringSqlQuery.append(" vw_pros_vehiculo_cotizacion ve_co, ");
		stringSqlQuery.append(" cotizaciones cot, ");
		stringSqlQuery.append(" FMATF_T_REF_POLIZAS poliv ");
		stringSqlQuery.append(" where oper.id_pros_oper = pr_op.id_pros_oper ");
		stringSqlQuery.append(" and oper.id_pros_oper = pr.id_pros_oper ");
		stringSqlQuery.append(" and oper.id_aseguradora = ca.id_aseguradora ");
		stringSqlQuery.append(" and pr_op.id_tipo_broker = ctb.id_tipo_broker (+) ");
		stringSqlQuery.append(" and ve_co.id_cotizacion = poliv.id_cotizacion (+) ");
		stringSqlQuery.append(" and pr.tipo_accesorio in (4,9)  ");
		stringSqlQuery.append(" and pr.id_rol = 1  ");
		stringSqlQuery.append(" and pr.status_activo = 'S'  ");
		stringSqlQuery.append(" and pr_op.id_datos_per_nivel = dpn.id_datos_per_nivel ");
		stringSqlQuery.append(" and dpn.id_nivel_1 = cn1.id_nivel_1  ");
		stringSqlQuery.append(" and oper.id_pros_oper = paf.id_pros_oper "); 
		stringSqlQuery.append(" and oper.id_pros_oper = ve_co.id_pros_oper ");
		stringSqlQuery.append(" and cot.id_cotizacion = ve_co.id_cotizacion  ");
		stringSqlQuery.append(" and pr_op.cve_status not in (24,16) ");
		stringSqlQuery.append(" and to_char(oper.fecha_activacion,'YYYY/MM') = to_char(:fechaInicio,'YYYY/MM') ");
		stringSqlQuery.append(" and to_char(oper.fecha_activacion,'YYYY/MM/DD') <= to_char(:fechaInicio,'YYYY/MM/DD') ");
		//
		stringSqlQuery.append("    and substr (oper.numero_contrato,0,3) <> '004' ");
		stringSqlQuery.append(" ) tabla2 ");
	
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
		stringSqlQuery.append(" group by tabla2.ORIGEN,tabla2.ASEGURADORA ");
		stringSqlQuery.append(" order by tabla2.ORIGEN,tabla2.ASEGURADORA ");
	}

	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SeguimientoComercialDiarioSegurosOrigen.class);
		
	}
}

