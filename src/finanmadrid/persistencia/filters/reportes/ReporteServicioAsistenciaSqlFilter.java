package finanmadrid.persistencia.filters.reportes;

import java.util.Date;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.ReporteServicioAsistencia;

public class ReporteServicioAsistenciaSqlFilter  extends SqlFilter {

	private Date fechaInicio;
	
	public ReporteServicioAsistenciaSqlFilter(Date fechaInicio){
		this.fechaInicio = fechaInicio;
	}
	

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" select oper.numero_contrato as CONTRATO, ");
		stringSqlQuery.append("        to_char(oper.fecha_activacion, 'DD/MM/YYYY') as FECHA_ACTIVACION, ");
		stringSqlQuery.append("        ceo.descripcion as STATUS, ");
		stringSqlQuery.append("        to_char(oper.fecha_firma, 'DD/MM/YYYY') as INI_CREDITO, ");
		stringSqlQuery.append("        to_char(oper.fecha_firma + ");
		stringSqlQuery.append("                (((select co.plazo ");
		stringSqlQuery.append("                     from cotizaciones co ");
		stringSqlQuery.append("                    where co.id_cotizacion = oper.id_pros_oper) / 12) * 365), ");
		stringSqlQuery.append("                'DD/MM/YYYY') as FIN_CREDITO, ");
		stringSqlQuery.append("        (select co.plazo ");
		stringSqlQuery.append("           from cotizaciones co ");
		stringSqlQuery.append("          where co.id_cotizacion = ve_co.id_cotizacion) as PLAZO_CREDITO, ");
		stringSqlQuery.append("        vsi.insoluto as SALDO_INSOLUTO, ");
		stringSqlQuery.append("        (select dpn_a.nombre || ' ' || dpn_a.paterno || ' ' || dpn_a.materno ");
		stringSqlQuery.append("        from datos_per_niveles dpn_a ");
		stringSqlQuery.append("        where dpn_a.id_nivel_1 = dpn.id_nivel_1 ");
		stringSqlQuery.append("        and dpn_a.id_nivel_2 = dpn.id_nivel_2 ");
		stringSqlQuery.append("        and dpn_a.id_nivel_3 is null) ASESOR_FMM, ");
		stringSqlQuery.append("        cn1.descripcion as OFICINA, ");
		stringSqlQuery.append("        rmc.monto as MONTO_LOCALIZADOR, ");
		stringSqlQuery.append("        (select co.plazo ");
		stringSqlQuery.append("           from cotizaciones co ");
		stringSqlQuery.append("          where co.id_cotizacion = ve_co.id_cotizacion) as PLAZO_SERVICIO, ");
		stringSqlQuery.append("        case ");
		stringSqlQuery.append("          when rmc.id_forma_liquidacion = 1 then ");
		stringSqlQuery.append("           'SI' "); 
		stringSqlQuery.append("          else ");
		stringSqlQuery.append("           'NO' ");
		stringSqlQuery.append("        end as LOCALIZADOR_FINAN, ");
		stringSqlQuery.append("        to_char(oper.fecha_firma, 'DD/MM/YYYY') as INI_VIG_LOC, ");
		stringSqlQuery.append("        'F' as PERSONA_JURIDICA, ");
		stringSqlQuery.append("        trim(fi.nombre) || ' ' || trim(fi.paterno) || ' ' || ");
		stringSqlQuery.append("        trim(fi.materno) as NOMBRE_CLIENTE, ");
		stringSqlQuery.append("        fi.rfc as RFC, ");
		stringSqlQuery.append("        NULL as REP_LEGAL, ");
		stringSqlQuery.append("        (select cm.descripcion ");
		stringSqlQuery.append("           from cat_marcas cm ");
		stringSqlQuery.append("          where cm.cve_marca = ve.cve_marca) as MARCA, ");
		stringSqlQuery.append("        (select ctv.descripcion ");
		stringSqlQuery.append("           from cat_tipo_vehiculo ctv ");
		stringSqlQuery.append("          where ctv.cve_tipo_vehiculo = ve.cve_tipo_vehiculo) as TIPO, ");
		stringSqlQuery.append("        (select cmo.descripcion ");
		stringSqlQuery.append("           from cat_modelos cmo ");
		stringSqlQuery.append("          where cmo.cve_modelo = ve.cve_modelo ");
		stringSqlQuery.append("            and cmo.anio = ve.anio ");
		stringSqlQuery.append("            and cmo.cve_ramo = ve.cve_ramo ");
		stringSqlQuery.append("            and cmo.cve_marca = ve.cve_marca) as VEHICULO, ");
		stringSqlQuery.append("        ve.anio as MODELO, ");
		stringSqlQuery.append("        lower(trim(pr_fi.correo)) as email ");
		stringSqlQuery.append("   from operaciones                  oper, ");
		stringSqlQuery.append("        prospecto_operaciones        pr_op, ");
		stringSqlQuery.append("        prospecto                    pr, ");
		stringSqlQuery.append("        fisicas                      fi, ");
		stringSqlQuery.append("        prospectos_fisicos           pr_fi, ");
		stringSqlQuery.append("        vw_pros_vehiculo_cotizacion  ve_co, ");
		stringSqlQuery.append("        vehiculos                    ve, ");
		stringSqlQuery.append("        cat_status_operacion         ceo, ");
		stringSqlQuery.append("        residencia_movtos_cotizacion rmc, ");
		stringSqlQuery.append("        datos_per_niveles            dpn, ");
		stringSqlQuery.append("        cat_nivel_1                  cn1, ");
		stringSqlQuery.append("        vw_saldo_insoluto            vsi ");
		stringSqlQuery.append(" where oper.id_pros_oper = pr_op.id_pros_oper ");
		stringSqlQuery.append("    and oper.id_pros_oper = pr.id_pros_oper ");
		stringSqlQuery.append("    and pr_op.cve_status = ceo.cve_status ");
		stringSqlQuery.append("    and pr.tipo_accesorio in (4) /*persona fisica*/ ");
		stringSqlQuery.append("    and pr.id_rol = 1 /*titular*/ ");
		stringSqlQuery.append("    and pr.status_activo = 'S' /*activo*/ ");
		stringSqlQuery.append("    and pr.id_persona = fi.id_persona ");
		stringSqlQuery.append("    and pr.id_accesorio = pr_fi.id_pros_fisico ");
		stringSqlQuery.append("    and ve_co.id_pros_oper = oper.id_pros_oper ");
		stringSqlQuery.append("    and ve.id_vehiculo = ve_co.id_vehiculo ");
		stringSqlQuery.append("    and rmc.id_cotizacion = ve_co.id_cotizacion ");
		stringSqlQuery.append("    and pr_op.id_datos_per_nivel = dpn.id_datos_per_nivel ");
		stringSqlQuery.append("    and dpn.id_nivel_1 = cn1.id_nivel_1 ");
		stringSqlQuery.append("    and pr_op.id_pros_oper = vsi.id_pros_oper ");
		stringSqlQuery.append("    and rmc.id_opcion_accesorio in (9) /*Asistencia Integral*/ ");
		stringSqlQuery.append("    and pr_op.cve_status in (7, 8, 19, 20, 23, 25) /*status catera viva ,9,21) status cartera viva y liquidados */ ");
		stringSqlQuery.append("	   and to_char(oper.fecha_activacion,'YYYY/MM') = to_char(:fechaInicio,'YYYY/MM') ");
		stringSqlQuery.append("    and to_char(oper.fecha_activacion,'YYYY/MM/DD') <= to_char(:fechaInicio,'YYYY/MM/DD') ");
		//
		stringSqlQuery.append("    and substr (oper.numero_contrato,0,3) <> '004' ");
		stringSqlQuery.append(" union  ");
		stringSqlQuery.append(" select oper.numero_contrato as CONTRATO, ");
		stringSqlQuery.append("        to_char(oper.fecha_activacion, 'DD/MM/YYYY') as FECHA_ACTIVACION, ");
		stringSqlQuery.append("        ceo.descripcion as STATUS, ");
		stringSqlQuery.append("        to_char(oper.fecha_firma, 'DD/MM/YYYY') as INI_CREDITO, ");
		stringSqlQuery.append("        to_char(oper.fecha_firma + ");
		stringSqlQuery.append("                (((select co.plazo ");
		stringSqlQuery.append("                     from cotizaciones co "); 
		stringSqlQuery.append("                    where co.id_cotizacion = oper.id_pros_oper) / 12) * 365), ");
		stringSqlQuery.append("                'DD/MM/YYYY') as FIN_CREDITO, ");
		stringSqlQuery.append("        (select co.plazo ");
		stringSqlQuery.append("           from cotizaciones co ");
		stringSqlQuery.append("          where co.id_cotizacion = ve_co.id_cotizacion) as PLAZO_CREDITO, ");
		stringSqlQuery.append("        vsi.insoluto as SALDO_INSOLUTO, ");
		stringSqlQuery.append("        (select dpn_a.nombre || ' ' || dpn_a.paterno || ' ' || dpn_a.materno ");
		stringSqlQuery.append("        from datos_per_niveles dpn_a ");
		stringSqlQuery.append("        where dpn_a.id_nivel_1 = dpn.id_nivel_1 ");
		stringSqlQuery.append("        and dpn_a.id_nivel_2 = dpn.id_nivel_2 ");
		stringSqlQuery.append("        and dpn_a.id_nivel_3 is null) ASESOR_FMM, ");
		stringSqlQuery.append("        cn1.descripcion as OFICINA, ");
		stringSqlQuery.append("        rmc.monto as MONTO_LOCALIZADOR, ");
		stringSqlQuery.append("        (select co.plazo ");
		stringSqlQuery.append("           from cotizaciones co ");
		stringSqlQuery.append("          where co.id_cotizacion = ve_co.id_cotizacion) as PLAZO_SERVICIO, ");
		stringSqlQuery.append("        case ");
		stringSqlQuery.append("          when rmc.id_forma_liquidacion = 1 then ");
		stringSqlQuery.append("           'SI' ");
		stringSqlQuery.append("          else ");
		stringSqlQuery.append("           'NO' ");
		stringSqlQuery.append("        end as LOCALIZADOR_FINAN, ");
		stringSqlQuery.append("        to_char(oper.fecha_firma, 'DD/MM/YYYY') as INI_VIG_LOC, ");
		stringSqlQuery.append("        'M' as PERSONA_JURIDICA, ");
		stringSqlQuery.append("        trim(mo.razon_social) as NOMBRE_CLIENTE, ");
		stringSqlQuery.append("        mo.rfc as RFC, ");
		stringSqlQuery.append("        (select ij.representante_legal ");
		stringSqlQuery.append("           from inf_juridica ij, prospecto pro ");
		stringSqlQuery.append("          where pro.id_pros_oper = pr.id_pros_oper ");
		stringSqlQuery.append("            and pro.id_persona = pr.id_persona ");
		stringSqlQuery.append("            and pro.tipo_accesorio = 12 and pro.id_rol = 1 and pro.status_activo = 'S'  ");
		stringSqlQuery.append("            and ij.id_inf_juridica = pro.id_accesorio) as REP_LEGAL, ");
		stringSqlQuery.append("        (select cm.descripcion ");
		stringSqlQuery.append("           from cat_marcas cm ");
		stringSqlQuery.append("          where cm.cve_marca = ve.cve_marca) as MARCA, ");
		stringSqlQuery.append("        (select ctv.descripcion ");
		stringSqlQuery.append("           from cat_tipo_vehiculo ctv ");
		stringSqlQuery.append("          where ctv.cve_tipo_vehiculo = ve.cve_tipo_vehiculo) as TIPO, ");
		stringSqlQuery.append("        (select cmo.descripcion ");
		stringSqlQuery.append("           from cat_modelos cmo ");
		stringSqlQuery.append("          where cmo.cve_modelo = ve.cve_modelo ");
		stringSqlQuery.append("            and cmo.anio = ve.anio ");
		stringSqlQuery.append("            and cmo.cve_ramo = ve.cve_ramo ");
		stringSqlQuery.append("            and cmo.cve_marca = ve.cve_marca) as VEHICULO, ");
		stringSqlQuery.append("        ve.anio as MODELO, ");
		stringSqlQuery.append("        lower(trim(pr_mo.correo)) as email ");
		stringSqlQuery.append("   from operaciones                  oper, ");
		stringSqlQuery.append("        prospecto_operaciones        pr_op, ");
		stringSqlQuery.append("        prospecto                    pr, ");
		stringSqlQuery.append("        morales                      mo, ");
		stringSqlQuery.append("        prospectos_morales           pr_mo, ");
		stringSqlQuery.append("        vw_pros_vehiculo_cotizacion  ve_co, ");
		stringSqlQuery.append("        vehiculos                    ve, ");
		stringSqlQuery.append("        cat_status_operacion         ceo, ");
		stringSqlQuery.append("        residencia_movtos_cotizacion rmc, ");
		stringSqlQuery.append("        datos_per_niveles            dpn, ");
		stringSqlQuery.append("        cat_nivel_1                  cn1, ");
		stringSqlQuery.append("        vw_saldo_insoluto            vsi ");
		stringSqlQuery.append(" where oper.id_pros_oper = pr_op.id_pros_oper ");
		stringSqlQuery.append("    and oper.id_pros_oper = pr.id_pros_oper ");
		stringSqlQuery.append("    and pr_op.cve_status = ceo.cve_status ");
		stringSqlQuery.append("    and pr.tipo_accesorio in (9) ");
		stringSqlQuery.append("    and pr.id_rol = 1 ");
		stringSqlQuery.append("    and pr.status_activo = 'S' ");
		stringSqlQuery.append("    and pr.id_persona = mo.id_persona ");
		stringSqlQuery.append("    and pr.id_accesorio = pr_mo.id_pros_moral ");
		stringSqlQuery.append("    and ve_co.id_pros_oper = oper.id_pros_oper ");
		stringSqlQuery.append("    and ve.id_vehiculo = ve_co.id_vehiculo ");
		stringSqlQuery.append("    and rmc.id_cotizacion = ve_co.id_cotizacion ");
		stringSqlQuery.append("    and pr_op.id_datos_per_nivel = dpn.id_datos_per_nivel ");
		stringSqlQuery.append("    and dpn.id_nivel_1 = cn1.id_nivel_1 ");
		stringSqlQuery.append("    and pr_op.id_pros_oper = vsi.id_pros_oper ");
		stringSqlQuery.append("    and rmc.id_opcion_accesorio in (9) ");
		stringSqlQuery.append("    and pr_op.cve_status in (7, 8, 19, 20, 23, 25) ");
		stringSqlQuery.append("	   and to_char(oper.fecha_activacion,'YYYY/MM') = to_char(:fechaInicio,'YYYY/MM') ");
		stringSqlQuery.append("    and to_char(oper.fecha_activacion,'YYYY/MM/DD') <= to_char(:fechaInicio,'YYYY/MM/DD') ");
		//
		stringSqlQuery.append("    and substr (oper.numero_contrato,0,3) <> '004' ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
	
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
		stringSqlQuery.append(" order by FECHA_ACTIVACION asc ");
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(ReporteServicioAsistencia.class);
		
	}

}
