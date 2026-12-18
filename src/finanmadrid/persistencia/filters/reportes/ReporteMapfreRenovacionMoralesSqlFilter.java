package finanmadrid.persistencia.filters.reportes;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.ReporteMapfreRenovaciones;

public class ReporteMapfreRenovacionMoralesSqlFilter extends SqlFilter {

	private String fecha;
	
	public ReporteMapfreRenovacionMoralesSqlFilter(String fecha){
		this.fecha = fecha;
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(ReporteMapfreRenovaciones.class);
		
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" select oper.numero_contrato credito,                                                                                                                     ");
		stringSqlQuery.append(" ceo.descripcion STATUS_CREDITO,                                                                                                                     ");
		
		stringSqlQuery.append("        oper.poliza poliza,                                                                                                                               ");
		stringSqlQuery.append("        to_char(oper.fecha_firma,'DD/MM/YYYY') iniVigPolMulti,                                                                                           ");
		stringSqlQuery.append("        to_char(oper.fecha_vencimiento_poliza,'DD/MM/YYYY') finVigPolMulti,                                                                              ");
		stringSqlQuery.append("        to_char(oper.fecha_firma + (((select  co.plazo from cotizaciones co                                                                                 ");
		stringSqlQuery.append("                               where  co.id_cotizacion = oper.id_pros_oper)/12) * 365),'DD/MM/YYYY') finCredito,                                          ");
		stringSqlQuery.append("        null paterno,                                                                                                                                     ");
		stringSqlQuery.append("        null materno,                                                                                                                                     ");
		stringSqlQuery.append("        null nombre,                                                                                                                                      ");
		stringSqlQuery.append("        (select ij.representante_legal                                                                                                                      ");
		stringSqlQuery.append("           from  inf_juridica ij, prospecto pro                                                                                                             ");
		stringSqlQuery.append("           where pro.id_pros_oper = pr.id_pros_oper                                                                                                         ");
		stringSqlQuery.append("              and pro.id_persona = pr.id_persona                                                                                                            ");
		stringSqlQuery.append("              and pro.tipo_accesorio = 12                                                                                    ");
		stringSqlQuery.append("              and pro.id_rol = 1                                                                                                                 ");
		stringSqlQuery.append("              and pro.status_activo = 'S'                                                                                                         ");
		stringSqlQuery.append("              and ij.id_inf_juridica = pro.id_accesorio) completo,                                                                                        ");
		stringSqlQuery.append("        (select trim (dom.calle) || ' ' || trim (dom.numero_ext) || ' ' || trim(dom.numero_int)                                                             ");
		stringSqlQuery.append("            from domicilios dom, prospecto pro                                                                                                              ");
		stringSqlQuery.append("            where pro.id_pros_oper = pr.id_pros_oper                                                                                                        ");
		stringSqlQuery.append("              and pro.id_persona = pr.id_persona                                                                                                            ");
		stringSqlQuery.append("              and pro.tipo_accesorio = 1                                                                                                       ");
		stringSqlQuery.append("              and pro.id_rol = 1                                                                                                                ");
		stringSqlQuery.append("              and pro.status_activo = 'S'                                                                                                          ");
		stringSqlQuery.append("              and dom.id_domicilio = pro.id_accesorio) domicilio,                                                                                         ");
		stringSqlQuery.append("        (select  CASE WHEN cp.asenta IS NOT NULL                                                                                                            ");
		stringSqlQuery.append("                      THEN cp.asenta                                                                                                                        ");
		stringSqlQuery.append("                      ELSE dom.colonia                                                                                                                      ");
		stringSqlQuery.append("                      END                                                                                                                                   ");
		stringSqlQuery.append("                      from prospecto pro                                                                                                                    ");
		stringSqlQuery.append("                      inner join domicilios do on pro.id_accesorio = do.id_domicilio                                                                        ");
		stringSqlQuery.append("                      LEFT JOIN domicilios                  dom  ON   do.id_domicilio  =  dom.id_domicilio                                                  ");
		stringSqlQuery.append("                      LEFT JOIN cp                           cp  ON    cp.id_cp        =  fmatf_f_es_numerico(dom.colonia)                                  ");
		stringSqlQuery.append("                      where pro.id_pros_oper = pr.id_pros_oper                                                                                              ");
		stringSqlQuery.append("                      and pro.tipo_accesorio = 1                                                                                                ");
		stringSqlQuery.append("                      and pro.id_rol = 1                                                                                                         ");
		stringSqlQuery.append("                      and pro.status_activo = 'S') colonia,                                                                                               ");
		stringSqlQuery.append("        (select ct_cd.descripcion                                                                                                                           ");
		stringSqlQuery.append("         from cat_ciudades ct_cd                                                                                                                            ");
		stringSqlQuery.append("         where cve_ciudad =                                                                                                                                 ");
		stringSqlQuery.append("            (select dom.cve_ciudad                                                                                                                          ");
		stringSqlQuery.append("            from domicilios dom, prospecto pro                                                                                                              ");
		stringSqlQuery.append("            where pro.id_pros_oper = pr.id_pros_oper                                                                                                        ");
		stringSqlQuery.append("              and pro.id_persona = pr.id_persona                                                                                                            ");
		stringSqlQuery.append("              and pro.tipo_accesorio = 1                                                                                                        ");
		stringSqlQuery.append("              and pro.id_rol = 1                                                                                                                  ");
		stringSqlQuery.append("              and pro.status_activo = 'S'                                                                                                          ");
		stringSqlQuery.append("              and dom.id_domicilio = pro.id_accesorio)) poblacion,                                                                                        ");
		stringSqlQuery.append("        (select case when length (trim (dom.CP)) = 5 then trim (dom.cp)                                                                                     ");
		stringSqlQuery.append("              else null end                                                                                                                                 ");
		stringSqlQuery.append("            from domicilios dom, prospecto pro                                                                                                              ");
		stringSqlQuery.append("            where pro.id_pros_oper = pr.id_pros_oper                                                                                                        ");
		stringSqlQuery.append("              and pro.id_persona = pr.id_persona                                                                                                            ");
		stringSqlQuery.append("              and pro.tipo_accesorio = 1                                                                                                        ");
		stringSqlQuery.append("              and pro.id_rol = 1                                                                                                                 ");
		stringSqlQuery.append("              and pro.status_activo = 'S'                                                                                                         ");
		stringSqlQuery.append("              and dom.id_domicilio = pro.id_accesorio) cp,                                                                                                ");
		stringSqlQuery.append("        (select ct_es.descripcion                                                                                                                           ");
		stringSqlQuery.append("         from cat_estados ct_es                                                                                                                             ");
		stringSqlQuery.append("         where ct_es.cve_estado =                                                                                                                           ");
		stringSqlQuery.append("            (select dom.cve_estado                                                                                                                          ");
		stringSqlQuery.append("            from domicilios dom, prospecto pro                                                                                                              ");
		stringSqlQuery.append("            where pro.id_pros_oper = pr.id_pros_oper                                                                                                        ");
		stringSqlQuery.append("              and pro.id_persona = pr.id_persona                                                                                                            ");
		stringSqlQuery.append("              and pro.tipo_accesorio = 1                                                                                                        ");
		stringSqlQuery.append("              and pro.id_rol = 1                                                                                                                  ");
		stringSqlQuery.append("              and pro.status_activo = 'S'                                                                                                          ");
		stringSqlQuery.append("              and dom.id_domicilio = pro.id_accesorio)) estado,                                                                                           ");
		stringSqlQuery.append("        ve.cve_marca || ve.cve_modelo || trim(to_char(ve.cve_tipo_vehiculo,'00')) cveMapfre,                                                             ");
		stringSqlQuery.append("        (select cm.descripcion                                                                                                                              ");
		stringSqlQuery.append("           from cat_marcas cm                                                                                                                               ");
		stringSqlQuery.append("           where cm.cve_marca = ve.cve_marca) marca,                                                                                                      ");
		stringSqlQuery.append("        (select ctv.descripcion                                                                                                                             ");
		stringSqlQuery.append("           from cat_tipo_vehiculo ctv                                                                                                                       ");
		stringSqlQuery.append("           where ctv.cve_tipo_vehiculo = ve.cve_tipo_vehiculo) tipo,                                                                                      ");
		stringSqlQuery.append("        (select cmo.descripcion                                                                                                                             ");
		stringSqlQuery.append("           from cat_modelos cmo                                                                                                                             ");
		stringSqlQuery.append("           where cmo.cve_modelo = ve.cve_modelo                                                                                                             ");
		stringSqlQuery.append("             and cmo.anio = ve.anio                                                                                                                         ");
		stringSqlQuery.append("             and cmo.cve_ramo = ve.cve_ramo                                                                                                                 ");
		stringSqlQuery.append("             and cmo.cve_marca = ve.cve_marca) subTipo,                                                                                                  ");
		stringSqlQuery.append("        null transm,                                                                                                                                      ");
		stringSqlQuery.append("        null puertas,                                                                                                                                     ");
		stringSqlQuery.append("        null opcional,                                                                                                                                    ");
		stringSqlQuery.append("        null cilind,                                                                                                                                      ");
		stringSqlQuery.append("        (select cmo.descripcion                                                                                                                             ");
		stringSqlQuery.append("           from cat_modelos cmo                                                                                                                             ");
		stringSqlQuery.append("           where cmo.cve_modelo = ve.cve_modelo                                                                                                             ");
		stringSqlQuery.append("             and cmo.anio = ve.anio                                                                                                                         ");
		stringSqlQuery.append("             and cmo.cve_ramo = ve.cve_ramo                                                                                                                 ");
		stringSqlQuery.append("             and cmo.cve_marca = ve.cve_marca) auto,                                                                                                      ");
		stringSqlQuery.append("        ve.anio modelo,                                                                                                                                   ");
		stringSqlQuery.append("        ve.num_motor motor,                                                                                                                               ");
		stringSqlQuery.append("        ve.serie serie,                                                                                                                                   ");
		stringSqlQuery.append("        (select ca.descripcion                                                                                                                              ");
		stringSqlQuery.append("           from fmatf_t_cat_aseguradoras ca                                                                                                                 ");
		stringSqlQuery.append("           where ca.id_aseguradora = oper.id_aseguradora) seguradora,                                                                                     ");
		stringSqlQuery.append("        to_char (case when oper.fecha_vencimiento_poliza is not null then oper.fecha_vencimiento_poliza                                                     ");
		stringSqlQuery.append("                      else (oper.fecha_firma + (((select  co.plazo from cotizaciones co                                                                     ");
		stringSqlQuery.append("                                    where  co.id_cotizacion = oper.id_pros_oper)/12) * 365))                                                                ");
		stringSqlQuery.append("                      end                                                                                                                                   ");
		stringSqlQuery.append("                 ,'YYYY/MM') tipReg,                                                                                                                      ");
		stringSqlQuery.append("        case when oper.fecha_vencimiento_poliza is not null                                                                                                 ");
		stringSqlQuery.append("              and oper.fecha_vencimiento_poliza < (oper.fecha_firma + (                                                                                     ");
		stringSqlQuery.append("                            ((select  co.plazo from cotizaciones co                                                                                         ");
		stringSqlQuery.append("                              where  co.id_cotizacion = oper.id_pros_oper)/12) * 365))                                                                      ");
		stringSqlQuery.append("             then 'S'                                                                                                                                       ");
		stringSqlQuery.append("             else null end renovacion,                                                                                                                    ");
		stringSqlQuery.append("        case when pr_op.cve_status in (9,21)                                                                  ");
		stringSqlQuery.append("             then 'S'                                                                                                                                       ");
		stringSqlQuery.append("             else null end excredito,                                                                                                                     ");
		stringSqlQuery.append("        (select case when count(id_telefono)= 0                                                                                                             ");
		stringSqlQuery.append("                then 'S'                                                                                                                                    ");
		stringSqlQuery.append("                else null end                                                                                                                               ");
		stringSqlQuery.append("           from telefonos tel, prospecto pro                                                                                                                ");
		stringSqlQuery.append("          where pro.id_pros_oper = pr.id_pros_oper                                                                                                          ");
		stringSqlQuery.append("            and pro.id_persona = pr.id_persona                                                                                                              ");
		stringSqlQuery.append("            and pro.tipo_accesorio = 2                                                                                                          ");
		stringSqlQuery.append("            and pro.id_rol = 1                                                                                                                    ");
		stringSqlQuery.append("            and pro.status_activo = 'S'                                                                                                            ");
		stringSqlQuery.append("            and tel.id_telefono = pro.id_accesorio)                                                                                                         ");
		stringSqlQuery.append("        sinTel,                                                                                                                                          ");
		stringSqlQuery.append("        lower(trim (pr_mo.correo))  email,                                                                                                                ");
		stringSqlQuery.append("              (select case                                                                                                                                  ");
		stringSqlQuery.append("                when length (REGEXP_REPLACE (trim (lada)||trim (telefono),'([[:punct:][:alpha:][:blank:]]{1})','')) < 10                                    ");
		stringSqlQuery.append("                then        (REGEXP_REPLACE (trim (lada)||trim (telefono),'([[:punct:][:alpha:][:blank:]]{1})',''))                                         ");
		stringSqlQuery.append("                else substr (REGEXP_REPLACE (trim (lada)||trim (telefono),'([[:punct:][:alpha:][:blank:]]{1})',''),                                         ");
		stringSqlQuery.append("                     length (REGEXP_REPLACE (trim (lada)||trim (telefono),'([[:punct:][:alpha:][:blank:]]{1})',''))-9)                                      ");
		stringSqlQuery.append("                end                                                                                                                                         ");
		stringSqlQuery.append("            from telefonos                                                                                                                                  ");
		stringSqlQuery.append("            where id_telefono = (                                                                                                                           ");
		stringSqlQuery.append("                  select min(id_telefono)                                                                                                                   ");
		stringSqlQuery.append("                  from telefonos tel, prospecto pro                                                                                                         ");
		stringSqlQuery.append("                  where pro.id_pros_oper = pr.id_pros_oper                                                                                                  ");
		stringSqlQuery.append("                  and pro.id_persona = pr.id_persona                                                                                                        ");
		stringSqlQuery.append("                  and pro.tipo_accesorio = 2                                                                                                    ");
		stringSqlQuery.append("                  and pro.id_rol = 1                                                                                                              ");
		stringSqlQuery.append("                  and pro.status_activo = 'S'                                                                                                      ");
		stringSqlQuery.append("                  and tel.id_telefono = pro.id_accesorio                                                                                                    ");
		stringSqlQuery.append("                  and tel.cve_tipo_telefono = 1                                                                                                  ");
		stringSqlQuery.append("                  )                                                                                                                                         ");
		stringSqlQuery.append("        )  casa,                                                                                                                                          ");
		stringSqlQuery.append("        (select case                                                                                                                                        ");
		stringSqlQuery.append("                when length (REGEXP_REPLACE (trim (lada)||trim (telefono),'([[:punct:][:alpha:][:blank:]]{1})','')) < 10                                    ");
		stringSqlQuery.append("                then        (REGEXP_REPLACE (trim (lada)||trim (telefono),'([[:punct:][:alpha:][:blank:]]{1})',''))                                         ");
		stringSqlQuery.append("                else substr (REGEXP_REPLACE (trim (lada)||trim (telefono),'([[:punct:][:alpha:][:blank:]]{1})',''),                                         ");
		stringSqlQuery.append("                     length (REGEXP_REPLACE (trim (lada)||trim (telefono),'([[:punct:][:alpha:][:blank:]]{1})',''))-9)                                      ");
		stringSqlQuery.append("                end                                                                                                                                         ");
		stringSqlQuery.append("            from telefonos                                                                                                                                  ");
		stringSqlQuery.append("            where id_telefono = (                                                                                                                           ");
		stringSqlQuery.append("                  select min(id_telefono)                                                                                                                   ");
		stringSqlQuery.append("                  from telefonos tel, prospecto pro                                                                                                         ");
		stringSqlQuery.append("                  where pro.id_pros_oper = pr.id_pros_oper                                                                                                  ");
		stringSqlQuery.append("                  and pro.id_persona = pr.id_persona                                                                                                        ");
		stringSqlQuery.append("                  and pro.tipo_accesorio = 2                                                                                                    ");
		stringSqlQuery.append("                  and pro.id_rol = 1                                                                                                              ");
		stringSqlQuery.append("                  and pro.status_activo = 'S'                                                                                                      ");
		stringSqlQuery.append("                  and tel.id_telefono = pro.id_accesorio                                                                                                    ");
		stringSqlQuery.append("                  and tel.cve_tipo_telefono = 2                                                                                               ");
		stringSqlQuery.append("                  )                                                                                                                                         ");
		stringSqlQuery.append("        ) oficina,                                                                                                                                        ");
		stringSqlQuery.append("        (select case                                                                                                                                        ");
		stringSqlQuery.append("                when length (REGEXP_REPLACE (trim (lada)||trim (telefono),'([[:punct:][:alpha:][:blank:]]{1})','')) < 10                                    ");
		stringSqlQuery.append("                then        (REGEXP_REPLACE (trim (lada)||trim (telefono),'([[:punct:][:alpha:][:blank:]]{1})',''))                                         ");
		stringSqlQuery.append("                else substr (REGEXP_REPLACE (trim (lada)||trim (telefono),'([[:punct:][:alpha:][:blank:]]{1})',''),                                         ");
		stringSqlQuery.append("                     length (REGEXP_REPLACE (trim (lada)||trim (telefono),'([[:punct:][:alpha:][:blank:]]{1})',''))-9)                                      ");
		stringSqlQuery.append("                end                                                                                                                                         ");
		stringSqlQuery.append("            from telefonos                                                                                                                                  ");
		stringSqlQuery.append("            where id_telefono = (                                                                                                                           ");
		stringSqlQuery.append("                  select min(id_telefono)                                                                                                                   ");
		stringSqlQuery.append("                  from telefonos tel, prospecto pro                                                                                                         ");
		stringSqlQuery.append("                  where pro.id_pros_oper = pr.id_pros_oper                                                                                                  ");
		stringSqlQuery.append("                  and pro.id_persona = pr.id_persona                                                                                                        ");
		stringSqlQuery.append("                  and pro.tipo_accesorio = 2                                                                                                    ");
		stringSqlQuery.append("                  and pro.id_rol = 1                                                                                                              ");
		stringSqlQuery.append("                  and pro.status_activo = 'S'                                                                                                      ");
		stringSqlQuery.append("                  and tel.id_telefono = pro.id_accesorio                                                                                                    ");
		stringSqlQuery.append("                  and tel.cve_tipo_telefono = 3                                                                                               ");
		stringSqlQuery.append("                  )                                                                                                                                         ");
		stringSqlQuery.append("        ) celular,                                                                                                                                        ");
		stringSqlQuery.append("        null casa2,                                                                                                                                       ");
		stringSqlQuery.append("        (select case                                                                                                                                        ");
		stringSqlQuery.append("                when length (REGEXP_REPLACE (trim (lada)||trim (telefono),'([[:punct:][:alpha:][:blank:]]{1})','')) < 10                                    ");
		stringSqlQuery.append("                then        (REGEXP_REPLACE (trim (lada)||trim (telefono),'([[:punct:][:alpha:][:blank:]]{1})',''))                                         ");
		stringSqlQuery.append("                else substr (REGEXP_REPLACE (trim (lada)||trim (telefono),'([[:punct:][:alpha:][:blank:]]{1})',''),                                         ");
		stringSqlQuery.append("                     length (REGEXP_REPLACE (trim (lada)||trim (telefono),'([[:punct:][:alpha:][:blank:]]{1})',''))-9)                                      ");
		stringSqlQuery.append("                end                                                                                                                                         ");
		stringSqlQuery.append("            from telefonos                                                                                                                                  ");
		stringSqlQuery.append("            where id_telefono = (                                                                                                                           ");
		stringSqlQuery.append("                  select min(id_telefono)                                                                                                                   ");
		stringSqlQuery.append("                  from telefonos tel, prospecto pro                                                                                                         ");
		stringSqlQuery.append("                  where pro.id_pros_oper = pr.id_pros_oper                                                                                                  ");
		stringSqlQuery.append("                  and pro.id_persona = pr.id_persona                                                                                                        ");
		stringSqlQuery.append("                  and pro.tipo_accesorio = 2                                                                                                    ");
		stringSqlQuery.append("                  and pro.id_rol = 1                                                                                                              ");
		stringSqlQuery.append("                  and pro.status_activo = 'S'                                                                                                      ");
		stringSqlQuery.append("                  and tel.id_telefono = pro.id_accesorio                                                                                                    ");
		stringSqlQuery.append("                  and tel.cve_tipo_telefono in (4)                                                                                             ");
		stringSqlQuery.append("                  )                                                                                                                                         ");
		stringSqlQuery.append("        ) nextel,                                                                                                                                         ");
		stringSqlQuery.append("        (select case                                                                                                                                        ");
		stringSqlQuery.append("                when length (REGEXP_REPLACE (trim (lada)||trim (telefono),'([[:punct:][:alpha:][:blank:]]{1})','')) < 10                                    ");
		stringSqlQuery.append("                then        (REGEXP_REPLACE (trim (lada)||trim (telefono),'([[:punct:][:alpha:][:blank:]]{1})',''))                                         ");
		stringSqlQuery.append("                else substr (REGEXP_REPLACE (trim (lada)||trim (telefono),'([[:punct:][:alpha:][:blank:]]{1})',''),                                         ");
		stringSqlQuery.append("                     length (REGEXP_REPLACE (trim (lada)||trim (telefono),'([[:punct:][:alpha:][:blank:]]{1})',''))-9)                                      ");
		stringSqlQuery.append("                end                                                                                                                                         ");
		stringSqlQuery.append("            from telefonos                                                                                                                                  ");
		stringSqlQuery.append("            where id_telefono = (                                                                                                                           ");
		stringSqlQuery.append("                  select min(id_telefono)                                                                                                                   ");
		stringSqlQuery.append("                  from telefonos tel, prospecto pro                                                                                                         ");
		stringSqlQuery.append("                  where pro.id_pros_oper = pr.id_pros_oper                                                                                                  ");
		stringSqlQuery.append("                  and pro.id_persona = pr.id_persona                                                                                                        ");
		stringSqlQuery.append("                  and pro.tipo_accesorio = 2                                                                                                    ");
		stringSqlQuery.append("                  and pro.id_rol = 1                                                                                                              ");
		stringSqlQuery.append("                  and pro.status_activo = 'S'                                                                                                      ");
		stringSqlQuery.append("                  and tel.id_telefono = pro.id_accesorio                                                                                                    ");
		stringSqlQuery.append("                  and tel.cve_tipo_telefono in (5)                                                                                                   ");
		stringSqlQuery.append("                  )                                                                                                                                         ");
		stringSqlQuery.append("        ) otro3,                                                                                                                                          ");
		stringSqlQuery.append("        'M' personaJuridica,                                                                                                                       ");
		stringSqlQuery.append("        trim(mo.razon_social) nombreEmpresa,                                                                                                              ");
		stringSqlQuery.append("        (select to_char( rmc.monto)                                                                                                                        ");
	    stringSqlQuery.append("        from residencia_movtos_cotizacion rmc                                                                                                                        ");
	    stringSqlQuery.append("        where rmc.id_cotizacion = ve_co.id_cotizacion                                                                                                                        ");
	    stringSqlQuery.append("        and rmc.id_opcion_accesorio in (3, 8)                                                                                                                         ");
	    stringSqlQuery.append("        ) Prima_Seguro_Auto                                                                                                                         ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" from operaciones oper,                                                                                                                                      ");
		stringSqlQuery.append("      prospecto_operaciones pr_op,                                                                                                                           ");
		stringSqlQuery.append("      prospecto pr,                                                                                                                                          ");
		stringSqlQuery.append("      morales mo,                                                                                                                                            ");
		stringSqlQuery.append("      prospectos_morales pr_mo,                                                                                                                              ");
		stringSqlQuery.append("      vw_pros_vehiculo_cotizacion ve_co,                                                                                                                     ");
		stringSqlQuery.append("      vehiculos ve,                                                                                                                                           ");
		stringSqlQuery.append("      cat_status_operacion        ceo                                                                                                                         ");
	    
		stringSqlQuery.append(" where oper.id_pros_oper = pr_op.id_pros_oper                                                                                                                ");
		stringSqlQuery.append("   and oper.id_pros_oper =  pr.id_pros_oper                                                                                                                  ");
		stringSqlQuery.append("   and pr_op.cve_status = ceo.cve_status     ");
		stringSqlQuery.append("   and pr.tipo_accesorio in (9)                                                                                                              ");
		stringSqlQuery.append("   and pr.id_rol = 1                                                                                                                               ");
		stringSqlQuery.append("   and pr.status_activo = 'S'                                                                                                                       ");
		stringSqlQuery.append("   and pr.id_persona = mo.id_persona                                                                                                                         ");
		stringSqlQuery.append("   and pr.id_accesorio = pr_mo.id_pros_moral                                                                                                                 ");
		stringSqlQuery.append("   and ve_co.id_pros_oper = oper.id_pros_oper                                                                                                                ");
		stringSqlQuery.append("   and ve.id_vehiculo = ve_co.id_vehiculo                                                                                                                    ");
		stringSqlQuery.append("   and pr_op.cve_status in (7,8,19,20,23,25)                                                                         ");
		stringSqlQuery.append("   and (  (    oper.fecha_vencimiento_poliza is not null                                                                                                     ");
		stringSqlQuery.append("           and oper.fecha_vencimiento_poliza >= TO_DATE ('"+ fecha +"','DD/MM/YYYY')                            ");
		stringSqlQuery.append("           and oper.fecha_vencimiento_poliza < TO_DATE (TO_CHAR(ADD_MONTHS(TO_DATE('"+ fecha +"','DD/MM/YYYY'),3),'DD/MM/YYYY'),'DD/MM/YYYY')                              ");
		stringSqlQuery.append("          )                                                                                                                                                  ");
//		stringSqlQuery.append("        or                                                                                                                                                   ");
//		stringSqlQuery.append("          (                                                                                                                                                  ");
//		stringSqlQuery.append("            (oper.fecha_firma + (((select  co.plazo from cotizaciones co                                                                                     ");
//		stringSqlQuery.append("              where  co.id_cotizacion = oper.id_pros_oper)/12) * 365)) >= TO_DATE ('"+ fecha +"','DD/MM/YYYY')  ");
//		stringSqlQuery.append("            and                                                                                                                                              ");
//		stringSqlQuery.append("            (oper.fecha_firma + (((select  co.plazo from cotizaciones co                                                                                     ");
//		stringSqlQuery.append("              where  co.id_cotizacion = oper.id_pros_oper)/12) * 365)) < TO_DATE (TO_CHAR(ADD_MONTHS(TO_DATE('"+ fecha +"','DD/MM/YYYY'),3),'DD/MM/YYYY'),'DD/MM/YYYY')    ");
//		stringSqlQuery.append("          )                                                                                                                                                  ");
		stringSqlQuery.append("       )                                                                                                                                                     ");
		stringSqlQuery.append(" order by tipReg, credito                                                                                                                                 ");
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
