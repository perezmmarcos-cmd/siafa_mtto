package finanmadrid.persistencia.filters.reportes;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.ReporteGarantiaEstetica;

public class ReporteGarantiaEsteticaSqlFilter  extends SqlFilter {

	private String fechaInicial;
	private String fechaFinal;
	
	public ReporteGarantiaEsteticaSqlFilter(String fechaIni, String fechaFin){
		this.fechaInicial = fechaIni;
		this .fechaFinal=  fechaFin;
		
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(ReporteGarantiaEstetica.class);
		
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		  stringSqlQuery.append("  /*Fisicas*/   ");
		  stringSqlQuery.append("  select oper.numero_contrato                                      as CONTRATO,   ");
		  stringSqlQuery.append("	to_char(oper.fecha_activacion,'DD/MM/YYYY')                     as FECHA_ACTIVACION, ");
		  stringSqlQuery.append("         ceo.descripcion                                           as STATUS,   ");
		  stringSqlQuery.append("         to_char(oper.fecha_firma,'DD/MM/YYYY')                    as INI_CREDITO,   ");
		  stringSqlQuery.append("         to_char(oper.fecha_firma + (((select  co.plazo from cotizaciones co    ");
		  stringSqlQuery.append("           where  co.id_cotizacion = oper.id_pros_oper)/12) * 365),'DD/MM/YYYY') as FIN_CREDITO,   ");
		  stringSqlQuery.append("         (select co.plazo from cotizaciones co    ");
		  stringSqlQuery.append("           where  co.id_cotizacion = ve_co.id_cotizacion)            as PLAZO_CREDITO,   ");
		  stringSqlQuery.append("         vsi.insoluto                                              as SALDO_INSOLUTO,     ");
		  stringSqlQuery.append("         cn1.descripcion                                           as OFICINA,   ");
		  stringSqlQuery.append("         rmc.monto                                                 as MONTO_LOCALIZADOR,   ");
		  stringSqlQuery.append("         (select substr(cpr.nombre,0,2)   ");
		  stringSqlQuery.append("            from cat_pagos_localizador plo,   ");
		  stringSqlQuery.append("                 cat_proveedores cpr,   ");
		  stringSqlQuery.append("                 rel_acc_finan_prov rafp   ");
		  stringSqlQuery.append("            where plo.monto = rmc.monto   ");
		  stringSqlQuery.append("              and plo.id_proveedor = cpr.id_proveedor   ");
		  stringSqlQuery.append("              and cpr.id_proveedor = rafp.id_proveedor   ");
		  stringSqlQuery.append("              and rafp.id_accesorio_financiado = rmc.id_opcion_accesorio      ");
		  stringSqlQuery.append("         )                                                         as PLAZO_LOCALIZADOR,   ");
		  stringSqlQuery.append("         case when rmc.id_forma_liquidacion = 1   ");
		  stringSqlQuery.append("              then 'SI'   ");
		  stringSqlQuery.append("              else 'NO'    ");
		  stringSqlQuery.append("         end                                                       as LOCALIZADOR_FINAN,     ");
		  stringSqlQuery.append("         to_char(oper.fecha_firma,'DD/MM/YYYY') as INI_VIG_LOC, ");
		  stringSqlQuery.append("         'F'                                                       as PERSONA_JURIDICA,   ");
		  stringSqlQuery.append("         trim(fi.nombre) || ' ' ||trim(fi.paterno) || ' ' || trim (fi.materno) as NOMBRE_CLIENTE,   ");
		  stringSqlQuery.append("         fi.rfc                                                    as RFC,   ");
		  stringSqlQuery.append("         NULL                                                      as REP_LEGAL,   ");
		  stringSqlQuery.append("         (select trim (dom.calle) || ' ' || trim (dom.numero_ext) || ' ' || trim(dom.numero_int)     ");
		  stringSqlQuery.append("             from domicilios dom, prospecto pro   ");
		  stringSqlQuery.append("             where pro.id_pros_oper = pr.id_pros_oper   ");
		  stringSqlQuery.append("               and pro.id_persona = pr.id_persona    ");
		  stringSqlQuery.append("               and pro.tipo_accesorio = 1 /*domicilio*/   ");
		  stringSqlQuery.append("               and pro.id_rol = 1 /*titular */   ");
		  stringSqlQuery.append("               and pro.status_activo = 'S' /*activo*/   ");
		  stringSqlQuery.append("               and dom.id_domicilio = pro.id_accesorio)            as DOMICILIO,    ");
		  stringSqlQuery.append("         (select  CASE WHEN cp.asenta IS NOT NULL      ");
		  stringSqlQuery.append("                       THEN cp.asenta     ");
		  stringSqlQuery.append("                       ELSE dom.colonia     ");
		  stringSqlQuery.append("                       END     ");
		  stringSqlQuery.append("                       from prospecto pro     ");
		  stringSqlQuery.append("                       inner join domicilios do on pro.id_accesorio = do.id_domicilio      ");
		  stringSqlQuery.append("                       LEFT JOIN domicilios                  dom  ON   do.id_domicilio  =  dom.id_domicilio        ");
		  stringSqlQuery.append("                       LEFT JOIN cp                           cp  ON    cp.id_cp        =  fmatf_f_es_numerico(dom.colonia)      ");
		  stringSqlQuery.append("                       where pro.id_pros_oper = pr.id_pros_oper   ");
		  stringSqlQuery.append("                       and pro.tipo_accesorio = 1 /*domicilio*/   ");
		  stringSqlQuery.append("                       and pro.id_rol = 1  /*titular*/   ");
		  stringSqlQuery.append("                       and pro.status_activo = 'S')                as COLONIA, ");
		  stringSqlQuery.append("         (select ct_cd.descripcion   ");
		  stringSqlQuery.append("          from cat_ciudades ct_cd   ");
		  stringSqlQuery.append("          where cve_ciudad =    ");
		  stringSqlQuery.append("             (select dom.cve_ciudad   ");
		  stringSqlQuery.append("             from domicilios dom, prospecto pro   ");
		  stringSqlQuery.append("             where pro.id_pros_oper = pr.id_pros_oper   ");
		  stringSqlQuery.append("               and pro.id_persona = pr.id_persona    ");
		  stringSqlQuery.append("               and pro.tipo_accesorio = 1 /*domicilio*/   ");
		  stringSqlQuery.append("               and pro.id_rol = 1 /*titular*/   ");
		  stringSqlQuery.append("               and pro.status_activo = 'S' /*activo*/   ");
		  stringSqlQuery.append("               and dom.id_domicilio = pro.id_accesorio))           as POBLACION, ");
		  stringSqlQuery.append("         (select case when length (trim (dom.CP)) = 5 then trim (dom.cp)   ");
		  stringSqlQuery.append("               else null end   ");
		  stringSqlQuery.append("             from domicilios dom, prospecto pro   ");
		  stringSqlQuery.append("             where pro.id_pros_oper = pr.id_pros_oper   ");
		  stringSqlQuery.append("               and pro.id_persona = pr.id_persona    ");
		  stringSqlQuery.append("               and pro.tipo_accesorio = 1  /*domicilio*/   ");
		  stringSqlQuery.append("               and pro.id_rol = 1 /*titular*/   ");
		  stringSqlQuery.append("               and pro.status_activo = 'S' /*activo*/   ");
		  stringSqlQuery.append("               and dom.id_domicilio = pro.id_accesorio)            as CP,    ");
		  stringSqlQuery.append("         (select ct_es.descripcion   ");
		  stringSqlQuery.append("          from cat_estados ct_es   ");
		  stringSqlQuery.append("          where ct_es.cve_estado =    ");
		  stringSqlQuery.append("             (select dom.cve_estado   ");
		  stringSqlQuery.append("             from domicilios dom, prospecto pro   ");
		  stringSqlQuery.append("             where pro.id_pros_oper = pr.id_pros_oper   ");
		  stringSqlQuery.append("               and pro.id_persona = pr.id_persona    ");
		  stringSqlQuery.append("               and pro.tipo_accesorio = 1 /*domicilio*/   ");
		  stringSqlQuery.append("               and pro.id_rol = 1 /*titular*/   ");
		  stringSqlQuery.append("               and pro.status_activo = 'S' /*activo*/   ");
		  stringSqlQuery.append("               and dom.id_domicilio = pro.id_accesorio))           as ESTADO,    ");
		  stringSqlQuery.append("         (select cm.descripcion    ");
		  stringSqlQuery.append("            from cat_marcas cm    ");
		  stringSqlQuery.append("            where cm.cve_marca = ve.cve_marca)                     as MARCA,   ");
		  stringSqlQuery.append("         (select ctv.descripcion   ");
		  stringSqlQuery.append("            from cat_tipo_vehiculo ctv   ");
		  stringSqlQuery.append("            where ctv.cve_tipo_vehiculo = ve.cve_tipo_vehiculo)    as TIPO,          ");
		  stringSqlQuery.append("         (select cmo.descripcion   ");
		  stringSqlQuery.append("            from cat_modelos cmo    ");
		  stringSqlQuery.append("            where cmo.cve_modelo = ve.cve_modelo   ");
		  stringSqlQuery.append("              and cmo.anio = ve.anio   ");
		  stringSqlQuery.append("              and cmo.cve_ramo = ve.cve_ramo   ");
		  stringSqlQuery.append("              and cmo.cve_marca = ve.cve_marca)                    as VEHICULO,   ");
		  stringSqlQuery.append("         ve.anio                                                   as MODELO,   ");
		  stringSqlQuery.append("         ve.serie                                                  as SERIE,   ");
		  stringSqlQuery.append("         lower(trim (pr_fi.correo))                                as email,   ");
		  stringSqlQuery.append("         (select case    ");
		  stringSqlQuery.append("                 when length (REGEXP_REPLACE (trim (lada)||trim (telefono),'([[:punct:][:alpha:][:blank:]]{1})','')) < 10   ");
		  stringSqlQuery.append("                 then        (REGEXP_REPLACE (trim (lada)||trim (telefono),'([[:punct:][:alpha:][:blank:]]{1})',''))   ");
		  stringSqlQuery.append("                 else substr (REGEXP_REPLACE (trim (lada)||trim (telefono),'([[:punct:][:alpha:][:blank:]]{1})',''),   ");
		  stringSqlQuery.append("                      length (REGEXP_REPLACE (trim (lada)||trim (telefono),'([[:punct:][:alpha:][:blank:]]{1})',''))-9)   ");
		  stringSqlQuery.append("                 end   ");
		  stringSqlQuery.append("             from telefonos   ");
		  stringSqlQuery.append("             where id_telefono = (   ");
		  stringSqlQuery.append("                   select min(id_telefono)   ");
		  stringSqlQuery.append("                   from telefonos tel, prospecto pro   ");
		  stringSqlQuery.append("                   where pro.id_pros_oper = pr.id_pros_oper    ");
		  stringSqlQuery.append("                   and pro.id_persona = pr.id_persona     ");
		  stringSqlQuery.append("                   and pro.tipo_accesorio = 2 /*telefono*/    ");
		  stringSqlQuery.append("                   and pro.id_rol = 1 /*titular*/   ");
		  stringSqlQuery.append("                   and pro.status_activo = 'S' /*activo*/   ");
		  stringSqlQuery.append("                   and tel.id_telefono = pro.id_accesorio   ");
		  stringSqlQuery.append("                   and tel.cve_tipo_telefono = 1 /*tel casa*/   ");
		  stringSqlQuery.append("                   )         ");
		  stringSqlQuery.append("         )                                                         as TEL_CASA,   ");
		  stringSqlQuery.append("         (select case    ");
		  stringSqlQuery.append("                 when length (REGEXP_REPLACE (trim (lada)||trim (telefono),'([[:punct:][:alpha:][:blank:]]{1})','')) < 10   ");
		  stringSqlQuery.append("                 then        (REGEXP_REPLACE (trim (lada)||trim (telefono),'([[:punct:][:alpha:][:blank:]]{1})',''))   ");
		  stringSqlQuery.append("                 else substr (REGEXP_REPLACE (trim (lada)||trim (telefono),'([[:punct:][:alpha:][:blank:]]{1})',''),   ");
		  stringSqlQuery.append("                      length (REGEXP_REPLACE (trim (lada)||trim (telefono),'([[:punct:][:alpha:][:blank:]]{1})',''))-9)   ");
		  stringSqlQuery.append("                 end   ");
		  stringSqlQuery.append("             from telefonos   ");
		  stringSqlQuery.append("             where id_telefono = (   ");
		  stringSqlQuery.append("                   select min(id_telefono)   ");
		  stringSqlQuery.append("                   from telefonos tel, prospecto pro   ");
		  stringSqlQuery.append("                   where pro.id_pros_oper = pr.id_pros_oper    ");
		  stringSqlQuery.append("                   and pro.id_persona = pr.id_persona     ");
		  stringSqlQuery.append("                   and pro.tipo_accesorio = 2 /*telefono*/    ");
		  stringSqlQuery.append("                   and pro.id_rol = 1 /*titular*/   ");
		  stringSqlQuery.append("                   and pro.status_activo = 'S' /*activo*/   ");
		  stringSqlQuery.append("                   and tel.id_telefono = pro.id_accesorio   ");
		  stringSqlQuery.append("                   and tel.cve_tipo_telefono = 2 /*tel oficina*/   ");
		  stringSqlQuery.append("                   )         ");
		  stringSqlQuery.append("         )                                                         as TEL_OFICINA,   ");
		  stringSqlQuery.append("         (select case    ");
		  stringSqlQuery.append("                 when length (REGEXP_REPLACE (trim (lada)||trim (telefono),'([[:punct:][:alpha:][:blank:]]{1})','')) < 10   ");
		  stringSqlQuery.append("                 then        (REGEXP_REPLACE (trim (lada)||trim (telefono),'([[:punct:][:alpha:][:blank:]]{1})',''))   ");
		  stringSqlQuery.append("                 else substr (REGEXP_REPLACE (trim (lada)||trim (telefono),'([[:punct:][:alpha:][:blank:]]{1})',''),   ");
		  stringSqlQuery.append("                      length (REGEXP_REPLACE (trim (lada)||trim (telefono),'([[:punct:][:alpha:][:blank:]]{1})',''))-9)   ");
		  stringSqlQuery.append("                 end   ");
		  stringSqlQuery.append("             from telefonos   ");
		  stringSqlQuery.append("             where id_telefono = (   ");
		  stringSqlQuery.append("                   select min(id_telefono)   ");
		  stringSqlQuery.append("                   from telefonos tel, prospecto pro   ");
		  stringSqlQuery.append("                   where pro.id_pros_oper = pr.id_pros_oper    ");
		  stringSqlQuery.append("                   and pro.id_persona = pr.id_persona     ");
		  stringSqlQuery.append("                   and pro.tipo_accesorio = 2 /*telefono*/    ");
		  stringSqlQuery.append("                   and pro.id_rol = 1 /*titular*/   ");
		  stringSqlQuery.append("                   and pro.status_activo = 'S' /*activo*/   ");
		  stringSqlQuery.append("                   and tel.id_telefono = pro.id_accesorio   ");
		  stringSqlQuery.append("                   and tel.cve_tipo_telefono = 3 /*tel CELULAR*/   ");
		  stringSqlQuery.append("                   )         ");
		  stringSqlQuery.append("         )                                                         as CELULAR   ");
		  stringSqlQuery.append("  from operaciones oper,   ");
		  stringSqlQuery.append("       prospecto_operaciones pr_op,   ");
		  stringSqlQuery.append("       prospecto pr,   ");
		  stringSqlQuery.append("       fisicas fi,   ");
		  stringSqlQuery.append("       prospectos_fisicos pr_fi,   ");
		  stringSqlQuery.append("       vw_pros_vehiculo_cotizacion ve_co,   ");
		  stringSqlQuery.append("       vehiculos ve,   ");
		  stringSqlQuery.append("       cat_status_operacion ceo,   ");
		  stringSqlQuery.append("       residencia_movtos_cotizacion rmc,   ");
		  stringSqlQuery.append("       datos_per_niveles dpn,   ");
		  stringSqlQuery.append("       cat_nivel_1 cn1,   ");
		  stringSqlQuery.append("       vw_saldo_insoluto vsi   ");
		  stringSqlQuery.append("  where oper.id_pros_oper = pr_op.id_pros_oper   ");
		  stringSqlQuery.append("    and oper.id_pros_oper =  pr.id_pros_oper   ");
		  stringSqlQuery.append("    and pr_op.cve_status = ceo.cve_status   ");
		  stringSqlQuery.append("    and pr.tipo_accesorio in (4) /*persona fisica*/   ");
		  stringSqlQuery.append("    and pr.id_rol = 1 /*titular*/   ");
		  stringSqlQuery.append("    and pr.status_activo = 'S'  /*activo*/   ");
		  stringSqlQuery.append("    and pr.id_persona = fi.id_persona   ");
		  stringSqlQuery.append("    and pr.id_accesorio = pr_fi.id_pros_fisico   ");
		  stringSqlQuery.append("    and ve_co.id_pros_oper = oper.id_pros_oper   ");
		  stringSqlQuery.append("    and ve.id_vehiculo = ve_co.id_vehiculo    ");
		  stringSqlQuery.append("    and rmc.id_cotizacion = ve_co.id_cotizacion   ");
		  stringSqlQuery.append("    and pr_op.id_datos_per_nivel = dpn.id_datos_per_nivel   ");
		  stringSqlQuery.append("    and dpn.id_nivel_1 = cn1.id_nivel_1   ");
		  stringSqlQuery.append("    and pr_op.id_pros_oper = vsi.id_pros_oper   ");
		  stringSqlQuery.append("    and rmc.id_opcion_accesorio in (10) /*Garantia Estetica*/    ");
		  stringSqlQuery.append("    and pr_op.cve_status in (7,8,19,20,23,25) /*status catera viva ,9,21) status cartera viva y liquidados */    ");
		  //
		  stringSqlQuery.append("    and substr (oper.numero_contrato,0,3) <> '004' ");			  
		  stringSqlQuery.append("    AND oper.fecha_activacion between to_date('");
		  stringSqlQuery.append(this.fechaInicial);
		  stringSqlQuery.append("', 'dd/mm/yyyy') and to_date('");
		  stringSqlQuery.append(this.fechaFinal);
		  stringSqlQuery.append("','dd/mm/yyyy')   ");
		  stringSqlQuery.append("  union /*morales */    ");
		  stringSqlQuery.append("  select oper.numero_contrato                                      as CONTRATO,   ");
		  stringSqlQuery.append("	to_char(oper.fecha_activacion,'DD/MM/YYYY')                     as FECHA_ACTIVACION, ");
		  stringSqlQuery.append("         ceo.descripcion                                           as STATUS,   ");
		  stringSqlQuery.append("         to_char(oper.fecha_firma,'DD/MM/YYYY')                    as INI_CREDITO,   ");
		  stringSqlQuery.append("         to_char(oper.fecha_firma + (((select  co.plazo from cotizaciones co    ");
		  stringSqlQuery.append("                                where  co.id_cotizacion = oper.id_pros_oper)/12) * 365),'DD/MM/YYYY') as FIN_CREDITO,    ");
		  stringSqlQuery.append("         (select co.plazo from cotizaciones co    ");
		  stringSqlQuery.append("           where  co.id_cotizacion = ve_co.id_cotizacion)            as PLAZO_CREDITO,   ");
		  stringSqlQuery.append("         vsi.insoluto                                              as SALDO_INSOLUTO,     ");
		  stringSqlQuery.append("         cn1.descripcion                                           as OFICINA,     ");
		  stringSqlQuery.append("         rmc.monto                                                 as MONTO_LOCALIZADOR,   ");
		  stringSqlQuery.append("         (select substr(cpr.nombre,0,2)   ");
		  stringSqlQuery.append("            from cat_pagos_localizador plo,   ");
		  stringSqlQuery.append("                 cat_proveedores cpr,   ");
		  stringSqlQuery.append("                 rel_acc_finan_prov rafp   ");
		  stringSqlQuery.append("            where plo.monto = rmc.monto   ");
		  stringSqlQuery.append("              and plo.id_proveedor = cpr.id_proveedor   ");
		  stringSqlQuery.append("              and cpr.id_proveedor = rafp.id_proveedor   ");
		  stringSqlQuery.append("              and rafp.id_accesorio_financiado = rmc.id_opcion_accesorio      ");
		  stringSqlQuery.append("         )                                                         as PLAZO_LOCALIZADOR,   ");
		  stringSqlQuery.append("         case when rmc.id_forma_liquidacion = 1   ");
		  stringSqlQuery.append("              then 'SI'   ");
		  stringSqlQuery.append("              else 'NO'    ");
		  stringSqlQuery.append("         end                                                       as LOCALIZADOR_FINAN,            ");
		  stringSqlQuery.append("         to_char(oper.fecha_firma,'DD/MM/YYYY') as INI_VIG_LOC, ");
		  stringSqlQuery.append("         'M'                                                       as PERSONA_JURIDICA,   ");
		  stringSqlQuery.append("         trim(mo.razon_social)                                     as NOMBRE_CLIENTE,   ");
		  stringSqlQuery.append("         mo.rfc                                                    as RFC,   ");
		  stringSqlQuery.append("         (select ij.representante_legal    ");
		  stringSqlQuery.append("            from  inf_juridica ij, prospecto pro    ");
		  stringSqlQuery.append("            where pro.id_pros_oper = pr.id_pros_oper   ");
		  stringSqlQuery.append("               and pro.id_persona = pr.id_persona    ");
		  stringSqlQuery.append("               and pro.tipo_accesorio = 12 /*informacion juridica morales*/   ");
		  stringSqlQuery.append("               and pro.id_rol = 1 /*titular*/    ");
		  stringSqlQuery.append("               and pro.status_activo = 'S' /*activo*/    ");
		  stringSqlQuery.append("               and ij.id_inf_juridica = pro.id_accesorio)          as REP_LEGAL,   ");
		  stringSqlQuery.append("         (select trim (dom.calle) || ' ' || trim (dom.numero_ext) || ' ' || trim(dom.numero_int)     ");
		  stringSqlQuery.append("             from domicilios dom, prospecto pro   ");
		  stringSqlQuery.append("             where pro.id_pros_oper = pr.id_pros_oper   ");
		  stringSqlQuery.append("               and pro.id_persona = pr.id_persona    ");
		  stringSqlQuery.append("               and pro.tipo_accesorio = 1 /*domicilio*/   ");
		  stringSqlQuery.append("               and pro.id_rol = 1 /*titular*/   ");
		  stringSqlQuery.append("               and pro.status_activo = 'S' /*activo*/    ");
		  stringSqlQuery.append("               and dom.id_domicilio = pro.id_accesorio)            as DOMICILIO,   ");
		  stringSqlQuery.append("         (select  CASE WHEN cp.asenta IS NOT NULL      ");
		  stringSqlQuery.append("                       THEN cp.asenta     ");
		  stringSqlQuery.append("                       ELSE dom.colonia     ");
		  stringSqlQuery.append("                       END     ");
		  stringSqlQuery.append("                       from prospecto pro     ");
		  stringSqlQuery.append("                       inner join domicilios do on pro.id_accesorio = do.id_domicilio      ");
		  stringSqlQuery.append("                       LEFT JOIN domicilios                  dom  ON   do.id_domicilio  =  dom.id_domicilio        ");
		  stringSqlQuery.append("                       LEFT JOIN cp                           cp  ON    cp.id_cp        =  fmatf_f_es_numerico(dom.colonia)      ");
		  stringSqlQuery.append("                       where pro.id_pros_oper = pr.id_pros_oper   ");
		  stringSqlQuery.append("                       and pro.tipo_accesorio = 1 /*domicilio*/    ");
		  stringSqlQuery.append("                       and pro.id_rol = 1  /*titular*/   ");
		  stringSqlQuery.append("                       and pro.status_activo = 'S')                as COLONIA,                  ");
		  stringSqlQuery.append("         (select ct_cd.descripcion   ");
		  stringSqlQuery.append("          from cat_ciudades ct_cd   ");
		  stringSqlQuery.append("          where cve_ciudad =    ");
		  stringSqlQuery.append("             (select dom.cve_ciudad   ");
		  stringSqlQuery.append("             from domicilios dom, prospecto pro   ");
		  stringSqlQuery.append("             where pro.id_pros_oper = pr.id_pros_oper   ");
		  stringSqlQuery.append("               and pro.id_persona = pr.id_persona    ");
		  stringSqlQuery.append("               and pro.tipo_accesorio = 1 /*domicilio*/   ");
		  stringSqlQuery.append("               and pro.id_rol = 1 /*titular*/   ");
		  stringSqlQuery.append("               and pro.status_activo = 'S' /*activo*/   ");
		  stringSqlQuery.append("               and dom.id_domicilio = pro.id_accesorio))           as POBLACION,       ");
		  stringSqlQuery.append("         (select case when length (trim (dom.CP)) = 5 then trim (dom.cp)   ");
		  stringSqlQuery.append("               else null end   ");
		  stringSqlQuery.append("             from domicilios dom, prospecto pro   ");
		  stringSqlQuery.append("             where pro.id_pros_oper = pr.id_pros_oper   ");
		  stringSqlQuery.append("               and pro.id_persona = pr.id_persona    ");
		  stringSqlQuery.append("               and pro.tipo_accesorio = 1  /*domicilio*/   ");
		  stringSqlQuery.append("               and pro.id_rol = 1 /*titular*/    ");
		  stringSqlQuery.append("               and pro.status_activo = 'S' /*activo*/    ");
		  stringSqlQuery.append("               and dom.id_domicilio = pro.id_accesorio)            as CP,   ");
		  stringSqlQuery.append("         (select ct_es.descripcion   ");
		  stringSqlQuery.append("          from cat_estados ct_es   ");
		  stringSqlQuery.append("          where ct_es.cve_estado =    ");
		  stringSqlQuery.append("             (select dom.cve_estado   ");
		  stringSqlQuery.append("             from domicilios dom, prospecto pro   ");
		  stringSqlQuery.append("             where pro.id_pros_oper = pr.id_pros_oper   ");
		  stringSqlQuery.append("               and pro.id_persona = pr.id_persona    ");
		  stringSqlQuery.append("               and pro.tipo_accesorio = 1 /*domicilio*/   ");
		  stringSqlQuery.append("               and pro.id_rol = 1 /*titular*/   ");
		  stringSqlQuery.append("               and pro.status_activo = 'S' /*activo*/   ");
		  stringSqlQuery.append("               and dom.id_domicilio = pro.id_accesorio))           as ESTADO,    ");
		  stringSqlQuery.append("         (select cm.descripcion    ");
		  stringSqlQuery.append("            from cat_marcas cm    ");
		  stringSqlQuery.append("            where cm.cve_marca = ve.cve_marca)                     as MARCA,   ");
		  stringSqlQuery.append("         (select ctv.descripcion   ");
		  stringSqlQuery.append("            from cat_tipo_vehiculo ctv   ");
		  stringSqlQuery.append("            where ctv.cve_tipo_vehiculo = ve.cve_tipo_vehiculo)    as TIPO,          ");
		  stringSqlQuery.append("         (select cmo.descripcion   ");
		  stringSqlQuery.append("            from cat_modelos cmo    ");
		  stringSqlQuery.append("            where cmo.cve_modelo = ve.cve_modelo   ");
		  stringSqlQuery.append("              and cmo.anio = ve.anio   ");
		  stringSqlQuery.append("              and cmo.cve_ramo = ve.cve_ramo   ");
		  stringSqlQuery.append("              and cmo.cve_marca = ve.cve_marca)                    as VEHICULO,    ");
		  stringSqlQuery.append("         ve.anio                                                   as MODELO,   ");
		  stringSqlQuery.append("         ve.serie                                                  as SERIE,           ");
		  stringSqlQuery.append("         lower(trim (pr_mo.correo))                                as email,   ");
		  stringSqlQuery.append("               (select case    ");
		  stringSqlQuery.append("                 when length (REGEXP_REPLACE (trim (lada)||trim (telefono),'([[:punct:][:alpha:][:blank:]]{1})','')) < 10   ");
		  stringSqlQuery.append("                 then        (REGEXP_REPLACE (trim (lada)||trim (telefono),'([[:punct:][:alpha:][:blank:]]{1})',''))   ");
		  stringSqlQuery.append("                 else substr (REGEXP_REPLACE (trim (lada)||trim (telefono),'([[:punct:][:alpha:][:blank:]]{1})',''),   ");
		  stringSqlQuery.append("                      length (REGEXP_REPLACE (trim (lada)||trim (telefono),'([[:punct:][:alpha:][:blank:]]{1})',''))-9)   ");
		  stringSqlQuery.append("                 end   ");
		  stringSqlQuery.append("             from telefonos   ");
		  stringSqlQuery.append("             where id_telefono = (   ");
		  stringSqlQuery.append("                   select min(id_telefono)   ");
		  stringSqlQuery.append("                   from telefonos tel, prospecto pro   ");
		  stringSqlQuery.append("                   where pro.id_pros_oper = pr.id_pros_oper    ");
		  stringSqlQuery.append("                   and pro.id_persona = pr.id_persona     ");
		  stringSqlQuery.append("                   and pro.tipo_accesorio = 2 /*telefono*/    ");
		  stringSqlQuery.append("                   and pro.id_rol = 1 /*titular*/   ");
		  stringSqlQuery.append("                   and pro.status_activo = 'S' /*activo*/   ");
		  stringSqlQuery.append("                   and tel.id_telefono = pro.id_accesorio   ");
		  stringSqlQuery.append("                   and tel.cve_tipo_telefono = 1 /*tel casa*/   ");
		  stringSqlQuery.append("                   )         ");
		  stringSqlQuery.append("         )                                                         as TEL_CASA,   ");
		  stringSqlQuery.append("         (select case    ");
		  stringSqlQuery.append("                 when length (REGEXP_REPLACE (trim (lada)||trim (telefono),'([[:punct:][:alpha:][:blank:]]{1})','')) < 10   ");
		  stringSqlQuery.append("                 then        (REGEXP_REPLACE (trim (lada)||trim (telefono),'([[:punct:][:alpha:][:blank:]]{1})',''))   ");
		  stringSqlQuery.append("                 else substr (REGEXP_REPLACE (trim (lada)||trim (telefono),'([[:punct:][:alpha:][:blank:]]{1})',''),   ");
		  stringSqlQuery.append("                      length (REGEXP_REPLACE (trim (lada)||trim (telefono),'([[:punct:][:alpha:][:blank:]]{1})',''))-9)   ");
		  stringSqlQuery.append("                 end   ");
		  stringSqlQuery.append("             from telefonos   ");
		  stringSqlQuery.append("             where id_telefono = (   ");
		  stringSqlQuery.append("                   select min(id_telefono)   ");
		  stringSqlQuery.append("                   from telefonos tel, prospecto pro   ");
		  stringSqlQuery.append("                   where pro.id_pros_oper = pr.id_pros_oper    ");
		  stringSqlQuery.append("                   and pro.id_persona = pr.id_persona     ");
		  stringSqlQuery.append("                   and pro.tipo_accesorio = 2 /*telefono*/    ");
		  stringSqlQuery.append("                   and pro.id_rol = 1 /*titular*/   ");
		  stringSqlQuery.append("                   and pro.status_activo = 'S' /*activo*/   ");
		  stringSqlQuery.append("                   and tel.id_telefono = pro.id_accesorio   ");
		  stringSqlQuery.append("                   and tel.cve_tipo_telefono = 2 /*tel oficina*/   ");
		  stringSqlQuery.append("                   )         ");
		  stringSqlQuery.append("         )                                                         as TEL_OFICINA,   ");
		  stringSqlQuery.append("         (select case    ");
		  stringSqlQuery.append("                 when length (REGEXP_REPLACE (trim (lada)||trim (telefono),'([[:punct:][:alpha:][:blank:]]{1})','')) < 10   ");
		  stringSqlQuery.append("                 then        (REGEXP_REPLACE (trim (lada)||trim (telefono),'([[:punct:][:alpha:][:blank:]]{1})',''))   ");
		  stringSqlQuery.append("                 else substr (REGEXP_REPLACE (trim (lada)||trim (telefono),'([[:punct:][:alpha:][:blank:]]{1})',''),   ");
		  stringSqlQuery.append("                      length (REGEXP_REPLACE (trim (lada)||trim (telefono),'([[:punct:][:alpha:][:blank:]]{1})',''))-9)   ");
		  stringSqlQuery.append("                 end   ");
		  stringSqlQuery.append("             from telefonos   ");
		  stringSqlQuery.append("             where id_telefono = (   ");
		  stringSqlQuery.append("                   select min(id_telefono)   ");
		  stringSqlQuery.append("                   from telefonos tel, prospecto pro   ");
		  stringSqlQuery.append("                   where pro.id_pros_oper = pr.id_pros_oper    ");
		  stringSqlQuery.append("                   and pro.id_persona = pr.id_persona     ");
		  stringSqlQuery.append("                   and pro.tipo_accesorio = 2 /*telefono*/    ");
		  stringSqlQuery.append("                   and pro.id_rol = 1 /*titular*/   ");
		  stringSqlQuery.append("                   and pro.status_activo = 'S' /*activo*/   ");
		  stringSqlQuery.append("                   and tel.id_telefono = pro.id_accesorio   ");
		  stringSqlQuery.append("                   and tel.cve_tipo_telefono = 3 /*tel CELULAR*/   ");
		  stringSqlQuery.append("                   )         ");
		  stringSqlQuery.append("         )                                                         as CELULAR     ");
		  stringSqlQuery.append("  from operaciones oper,   ");
		  stringSqlQuery.append("       prospecto_operaciones pr_op,   ");
		  stringSqlQuery.append("       prospecto pr,   ");
		  stringSqlQuery.append("       morales mo,   ");
		  stringSqlQuery.append("       prospectos_morales pr_mo,   ");
		  stringSqlQuery.append("       vw_pros_vehiculo_cotizacion ve_co,   ");
		  stringSqlQuery.append("       vehiculos ve,   ");
		  stringSqlQuery.append("       cat_status_operacion ceo,   ");
		  stringSqlQuery.append("       residencia_movtos_cotizacion rmc,   ");
		  stringSqlQuery.append("       datos_per_niveles dpn,   ");
		  stringSqlQuery.append("       cat_nivel_1 cn1,   ");
		  stringSqlQuery.append("       vw_saldo_insoluto vsi   ");
		  stringSqlQuery.append("  where oper.id_pros_oper = pr_op.id_pros_oper   ");
		  stringSqlQuery.append("    and oper.id_pros_oper =  pr.id_pros_oper   ");
		  stringSqlQuery.append("    and pr_op.cve_status = ceo.cve_status   ");
		  stringSqlQuery.append("    and pr.tipo_accesorio in (9) /*persona moral*/   ");
		  stringSqlQuery.append("    and pr.id_rol = 1 /*titular*/   ");
		  stringSqlQuery.append("    and pr.status_activo = 'S'  /*activo*/   ");
		  stringSqlQuery.append("    and pr.id_persona = mo.id_persona   ");
		  stringSqlQuery.append("    and pr.id_accesorio = pr_mo.id_pros_moral   ");
		  stringSqlQuery.append("    and ve_co.id_pros_oper = oper.id_pros_oper   ");
		  stringSqlQuery.append("    and ve.id_vehiculo = ve_co.id_vehiculo     ");
		  stringSqlQuery.append("    and rmc.id_cotizacion = ve_co.id_cotizacion   ");
		  stringSqlQuery.append("    and pr_op.id_datos_per_nivel = dpn.id_datos_per_nivel   ");
		  stringSqlQuery.append("    and dpn.id_nivel_1 = cn1.id_nivel_1    ");
		  stringSqlQuery.append("    and pr_op.id_pros_oper = vsi.id_pros_oper    ");
		  stringSqlQuery.append("    and rmc.id_opcion_accesorio in (10) /*Garantia Estetica*/      ");
		  stringSqlQuery.append("    and pr_op.cve_status in (7,8,19,20,23,25) /*status cartera viva ,9,21) status cartera viva y liquidado*/    ");
		  //
		  stringSqlQuery.append("    and substr (oper.numero_contrato,0,3) <> '004' ");		  
		  stringSqlQuery.append("    AND oper.fecha_activacion between to_date('");
		  stringSqlQuery.append(this.fechaInicial);
		  stringSqlQuery.append("', 'dd/mm/yyyy') and to_date('");
		  stringSqlQuery.append(this.fechaFinal);
		  stringSqlQuery.append("','dd/mm/yyyy')   ");		  
		  stringSqlQuery.append(" order by FECHA_ACTIVACION asc ");

		  
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
	
//		System.out.println("Reporte localizador:"+ stringSqlQuery);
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
