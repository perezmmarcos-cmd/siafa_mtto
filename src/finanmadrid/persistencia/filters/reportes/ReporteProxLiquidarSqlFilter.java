package finanmadrid.persistencia.filters.reportes;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.ReporteProxLiquidar;

public class ReporteProxLiquidarSqlFilter  extends SqlFilter {

	private String fecha;
	
	public ReporteProxLiquidarSqlFilter(String fecha){
		this.fecha = fecha;
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(ReporteProxLiquidar.class);
		
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("SELECT rownum                                             as fila, ");
		stringSqlQuery.append("        ope.numero_contrato                               as contrato, ");
		stringSqlQuery.append("        to_char(fin_amortiza.fecha_fin,'dd/mm/yyyy')      as fecha_liquida, ");
		stringSqlQuery.append("        pro.id_pros_oper, ");
		stringSqlQuery.append("        ope.id_oper, ");
		stringSqlQuery.append("        vwCP.nombre||' '||vwCP.paterno ");
		stringSqlQuery.append("        ||' '||vwCP.materno                               as Cliente,  ");
		stringSqlQuery.append("        vehi.descVehiculo                                 as unidad, ");
		stringSqlQuery.append("        co.valor_vehiculo                                 as valor_factura, ");
		stringSqlQuery.append("        nvl(vw_monto.monto,0) as monto_a_financiar, ");
		stringSqlQuery.append("        (select count(1)  ");
		stringSqlQuery.append("           from vw_tabla_amortiza VWTA  ");
		stringSqlQuery.append("           where id_oper = ope.id_oper )                  as plazo_actual, ");
		stringSqlQuery.append("        co.enganche                                       as enganche, ");
		stringSqlQuery.append("        (select VWTA.mensualidad  ");
		stringSqlQuery.append("           from vw_tabla_amortiza VWTA  ");
		stringSqlQuery.append("           where id_oper = ope.id_oper  ");
		stringSqlQuery.append("           AND NUMERO_RECIBO =  ");
		stringSqlQuery.append("           (select MAX(NUMERO_RECIBO) - 1  ");
		stringSqlQuery.append("              from vw_tabla_amortiza  ");
		stringSqlQuery.append("              where id_oper = ope.id_oper ))              as mensualidad_actual, ");
		stringSqlQuery.append("        catp.nombre                                       as proveedor, ");
		stringSqlQuery.append("        (select case when length(REGEXP_REPLACE( ");
		stringSqlQuery.append("            trim(lada) || trim(telefono), ");
		stringSqlQuery.append("            '([[:punct:][:alpha:][:blank:]]{1})','')) < 10  ");
		stringSqlQuery.append("            then (REGEXP_REPLACE(trim(lada)||trim(telefono), ");
		stringSqlQuery.append("              '([[:punct:][:alpha:][:blank:]]{1})','')) ");
		stringSqlQuery.append("            else ");
		stringSqlQuery.append("              substr(REGEXP_REPLACE(trim(lada)|| trim(telefono), ");
		stringSqlQuery.append("              '([[:punct:][:alpha:][:blank:]]{1})',''), ");
		stringSqlQuery.append("              length(REGEXP_REPLACE(trim(lada) || trim(telefono), ");
		stringSqlQuery.append("              '([[:punct:][:alpha:][:blank:]]{1})','')) - 9) ");
		stringSqlQuery.append("            end ");
		stringSqlQuery.append("            from telefonos ");
		stringSqlQuery.append("            where id_telefono = (select min(id_telefono) ");
		stringSqlQuery.append("                 from telefonos tel, prospecto pros ");
		stringSqlQuery.append("                 where pros.id_pros_oper = pro.id_pros_oper ");
		stringSqlQuery.append("                 and pros.id_persona = pro.id_persona ");
		stringSqlQuery.append("                 and pros.tipo_accesorio = 2 /*telefono*/  ");
		stringSqlQuery.append("                 and pros.id_rol = 1 /*titular*/ ");
		stringSqlQuery.append("                 and pros.status_activo = 'S' /*activo*/ ");
		stringSqlQuery.append("                 and tel.id_telefono = pros.id_accesorio ");
		stringSqlQuery.append("                 and tel.cve_tipo_telefono = 1 /*tel casa*/ ");
		stringSqlQuery.append("                 ))                                       as telefono_casa, ");
		stringSqlQuery.append("        (select case when length(REGEXP_REPLACE( ");
		stringSqlQuery.append("            trim(lada) || trim(telefono), ");
		stringSqlQuery.append("            '([[:punct:][:alpha:][:blank:]]{1})','')) < 10  ");
		stringSqlQuery.append("            then (REGEXP_REPLACE(trim(lada)||trim(telefono), ");
		stringSqlQuery.append("              '([[:punct:][:alpha:][:blank:]]{1})','')) ");
		stringSqlQuery.append("            else ");
		stringSqlQuery.append("              substr(REGEXP_REPLACE(trim(lada)|| trim(telefono), ");
		stringSqlQuery.append("              '([[:punct:][:alpha:][:blank:]]{1})',''), ");
		stringSqlQuery.append("              length(REGEXP_REPLACE(trim(lada) || trim(telefono), ");
		stringSqlQuery.append("              '([[:punct:][:alpha:][:blank:]]{1})','')) - 9) ");
		stringSqlQuery.append("            end ");
		stringSqlQuery.append("            from telefonos ");
		stringSqlQuery.append("            where id_telefono = (select min(id_telefono) ");
		stringSqlQuery.append("                 from telefonos tel, prospecto pros ");
		stringSqlQuery.append("                 where pros.id_pros_oper = pro.id_pros_oper ");
		stringSqlQuery.append("                 and pros.id_persona = pro.id_persona ");
		stringSqlQuery.append("                 and pros.tipo_accesorio = 2 /*telefono*/  ");
		stringSqlQuery.append("                 and pros.id_rol = 1 /*titular*/ ");
		stringSqlQuery.append("                 and pros.status_activo = 'S' /*activo*/ ");
		stringSqlQuery.append("                 and tel.id_telefono = pros.id_accesorio ");
		stringSqlQuery.append("                 and tel.cve_tipo_telefono = 2 /*tel oficina*/ ");
		stringSqlQuery.append("                 ))                                       as telefono_oficina, ");
		stringSqlQuery.append("        tar.nombre                                        as tarifa, ");
		stringSqlQuery.append("        vwPAF.Comision_Apertura                           as comision_apertura ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" FROM operaciones ope ");
		stringSqlQuery.append(" inner join VW_CLIENTES_PROSPECTO vwCP  ");
		stringSqlQuery.append("    on ope.id_pros_oper = vwCP.ID_PROS_OPER ");
		stringSqlQuery.append(" inner join VW_PROS_ACCESORIOS_FINANCIADOS vwPAF  ");
		stringSqlQuery.append("    on ope.id_pros_oper = vwPAF.id_pros_oper ");
		stringSqlQuery.append(" inner join vw_pros_vehiculo_cotizacion vwPVC  ");
		stringSqlQuery.append("    on ope.id_pros_oper = vwPVC.id_pros_oper ");
		stringSqlQuery.append(" inner join VW_PROSPECTO_PROVEEDOR vwCProv  ");
		stringSqlQuery.append("    on ope.id_pros_oper = vwCProv.id_pros_oper  ");
		stringSqlQuery.append(" inner join cat_proveedores catp  ");
		stringSqlQuery.append("    on vwCProv.id_proveedor = catp.id_proveedor     ");
		stringSqlQuery.append(" inner join cotizaciones co  ");
		stringSqlQuery.append("    on vwPVC.id_cotizacion = co.id_cotizacion ");
		stringSqlQuery.append(" left outer join condiciones_tarifa ct  ");
		stringSqlQuery.append("    on co.id_condicion = ct.id_condicion   ");
		stringSqlQuery.append(" left outer join cat_tarifas tar  ");
		stringSqlQuery.append("    on ct.cve_tarifa = tar.cve_tarifa   ");
		stringSqlQuery.append(" INNER JOIN prospecto_operaciones poo ");
		stringSqlQuery.append("   ON ope.id_pros_oper = poo.id_pros_oper ");
		stringSqlQuery.append(" LEFT JOIN prospecto pro ");
		stringSqlQuery.append("   ON poo.id_pros_oper = pro.id_pros_oper ");
		stringSqlQuery.append("   AND pro.tipo_accesorio = 14 ");
		stringSqlQuery.append("   AND pro.status_activo = 'S' ");
		stringSqlQuery.append(" inner join (select vpvc.id_pros_oper, ");
		stringSqlQuery.append("                cam.descripcion ||' '|| cm.descripcion     ");
		stringSqlQuery.append("                ||' '|| TO_CHAR(vh.anio) descVehiculo ");
		stringSqlQuery.append("             from VEHICULOS vh ");
		stringSqlQuery.append("             inner join vw_pros_vehiculo_cotizacion vpvc ");
		stringSqlQuery.append("                on vpvc.id_vehiculo = vh.id_vehiculo ");
		stringSqlQuery.append("             inner join cat_modelos cm ");
		stringSqlQuery.append("                on cm.cve_modelo = vh.cve_modelo ");
		stringSqlQuery.append("                and cm.cve_marca = vh.cve_marca ");
		stringSqlQuery.append("                and cm.cve_ramo = vh.cve_ramo ");
		stringSqlQuery.append("                and cm.anio = vh.anio ");
		stringSqlQuery.append("             inner join cat_marcas cam ");
		stringSqlQuery.append("                on cam.cve_marca = vh.cve_marca) vehi ");
		stringSqlQuery.append("    on vehi.id_pros_oper = ope.id_pros_oper ");
		stringSqlQuery.append(" inner join ( select amort.fecha_fin+1 fecha_fin,  ");
		stringSqlQuery.append("                 amort.id_oper from amortizaciones amort ");
		stringSqlQuery.append("              inner join (select a.id_oper,  ");
		stringSqlQuery.append("                             max(a.numero_recibo) ultimo_recibo ");
		stringSqlQuery.append("                          from amortizaciones a ");
		stringSqlQuery.append("                          group by a.id_oper) am ");
		stringSqlQuery.append("                 on am.id_oper = amort.id_oper  ");
		stringSqlQuery.append("                 and am.ultimo_recibo = amort.numero_recibo ");
		stringSqlQuery.append("            ) fin_amortiza ");
		stringSqlQuery.append("    on fin_amortiza.id_oper  = ope.id_oper ");
		stringSqlQuery.append("    and fin_amortiza.fecha_fin  between sysdate and add_months( sysdate, +3) "
							+ "   left join vw_monto_financiado vw_monto on poo.id_pros_oper = vw_monto.id_pros_oper   ");
		stringSqlQuery.append(" WHERE poo.cve_status = 7 ");
		stringSqlQuery.append("    and vwCProv.id_opcion_accesorio = 1      ");
		stringSqlQuery.append(" ORDER BY fila");
//		System.out.println("Reporte Fisicas:"+ stringSqlQuery);
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		// TODO Auto-generated method stub
		
	}

	@Override
	protected void addOptionalParameters(Query query) {
		// TODO Auto-generated method stub
		
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		// TODO Auto-generated method stub
		
	}

}
