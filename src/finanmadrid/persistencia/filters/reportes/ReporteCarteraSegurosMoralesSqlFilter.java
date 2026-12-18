package finanmadrid.persistencia.filters.reportes;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlReporteCarteraSeguros;

public class ReporteCarteraSegurosMoralesSqlFilter extends SqlFilter{

	private String fechaIni = null;
	private String fechaFin = null;
	
	public ReporteCarteraSegurosMoralesSqlFilter(){
		super();
	}
	
	public ReporteCarteraSegurosMoralesSqlFilter(String fechaIni, String fechaFin){
		super();
		this.fechaIni = fechaIni;
		this.fechaFin = fechaFin;
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlReporteCarteraSeguros.class);
		
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select oper.numero_contrato CREDITO, ");
		stringSqlQuery.append("       ceo.descripcion STATUS_CREDITO, ");
		stringSqlQuery.append("       oper.poliza POLIZA_AUTO, ");
		stringSqlQuery.append("       to_char(oper.fecha_firma,'DD/MM/YYYY') INIVIGPOL_MULTI, "); 
		stringSqlQuery.append("       case when oper.fecha_vencimiento_poliza is not null then ");
		stringSqlQuery.append("                 to_char(oper.fecha_vencimiento_poliza,'DD/MM/YYYY') ");
		stringSqlQuery.append("            else "); 
		stringSqlQuery.append("                 to_char(oper.fecha_firma + (((select  co.plazo from cotizaciones co "); 
		stringSqlQuery.append("                              where  co.id_cotizacion = ve_co.id_cotizacion)/12) * 365),'DD/MM/YYYY') ");     
		stringSqlQuery.append("            end FINVIGPOL_MULTI, ");
//		stringSqlQuery.append("       to_char(oper.fecha_firma + (((select  co.plazo from cotizaciones co "); 
//		stringSqlQuery.append("                              where  co.id_cotizacion = ve_co.id_cotizacion)/12) * 365),'DD/MM/YYYY') FINCREDITO, "); 
		stringSqlQuery.append("		  to_char(AMORTIZA.fecha_fin,'YYYY/MM/DD')  FINCREDITO, ");
		stringSqlQuery.append("       pi.plazo_actual PLAZO, "); 
//		stringSqlQuery.append("         where  co.id_cotizacion = ve_co.id_cotizacion) PLAZO, ");
		stringSqlQuery.append("       null PATERNO, ");
		stringSqlQuery.append("       null MATERNO, ");
		stringSqlQuery.append("       null NOMBRE, ");
		stringSqlQuery.append("       (select ij.representante_legal "); 
		stringSqlQuery.append("          from  inf_juridica ij, prospecto pro "); 
		stringSqlQuery.append("          where pro.id_pros_oper = pr.id_pros_oper ");
		stringSqlQuery.append("             and pro.id_persona = pr.id_persona "); 
		stringSqlQuery.append("             and pro.tipo_accesorio = 12 ");
		stringSqlQuery.append("             and pro.id_rol = 1  "); 
		stringSqlQuery.append("             and pro.status_activo = 'S' "); 
		stringSqlQuery.append("             and ij.id_inf_juridica = pro.id_accesorio) COMPLETO, ");
		stringSqlQuery.append("        (select ij.fecha_escritura_publica ");
		stringSqlQuery.append("          from  inf_juridica ij, prospecto pro  ");
		stringSqlQuery.append("          where pro.id_pros_oper = pr.id_pros_oper ");
		stringSqlQuery.append("             and pro.id_persona = pr.id_persona "); 
		stringSqlQuery.append("             and pro.tipo_accesorio = 12 ");
		stringSqlQuery.append("             and pro.id_rol = 1  "); 
		stringSqlQuery.append("             and pro.status_activo = 'S'  "); 
		stringSqlQuery.append("             and ij.id_inf_juridica = pro.id_accesorio)FECHA_NACIM, ");   
		stringSqlQuery.append("        (select  trunc (months_between(sysdate,in_ju.fecha_escritura_publica)/12) ");
		stringSqlQuery.append("                  from prospecto pro, ");
		stringSqlQuery.append("                       inf_juridica in_ju ");
		stringSqlQuery.append("                 where pro.id_pros_oper = pr.id_pros_oper ");
		stringSqlQuery.append("                   and pro.tipo_accesorio = 12  ");
		stringSqlQuery.append("                   and pro.id_rol = 1  ");
		stringSqlQuery.append("                   and pro.status_activo = 'S' ");
		stringSqlQuery.append("                   AND in_ju.id_inf_juridica = pro.id_accesorio) EDAD, ");
		stringSqlQuery.append("       null GENERO, ");   
		stringSqlQuery.append("       (select trim (dom.calle) || ' ' || trim (dom.numero_ext) || ' ' || trim(dom.numero_int) ");  
		stringSqlQuery.append("           from domicilios dom, prospecto pro ");
		stringSqlQuery.append("           where pro.id_pros_oper = pr.id_pros_oper ");
		stringSqlQuery.append("             and pro.id_persona = pr.id_persona "); 
		stringSqlQuery.append("             and pro.tipo_accesorio = 1  ");
		stringSqlQuery.append("             and pro.id_rol = 1  ");
		stringSqlQuery.append("             and pro.status_activo = 'S'  "); 
		stringSqlQuery.append("             and dom.id_domicilio = pro.id_accesorio) DOMICILIO, ");
		stringSqlQuery.append("       (select  CASE WHEN cp.asenta IS NOT NULL    ");
		stringSqlQuery.append("                     THEN cp.asenta   ");
		stringSqlQuery.append("                     ELSE dom.colonia   ");
		stringSqlQuery.append("                     END   ");
		stringSqlQuery.append("                     from prospecto pro ");  
		stringSqlQuery.append("                     inner join domicilios do on pro.id_accesorio = do.id_domicilio ");   
		stringSqlQuery.append("                     LEFT JOIN domicilios                  dom  ON   do.id_domicilio  =  dom.id_domicilio ");     
		stringSqlQuery.append("                     LEFT JOIN cp                           cp  ON    cp.id_cp        =  fmatf_f_es_numerico(dom.colonia) ");   
		stringSqlQuery.append("                     where pro.id_pros_oper = pr.id_pros_oper ");
		stringSqlQuery.append("                     and pro.tipo_accesorio = 1 ");
		stringSqlQuery.append("                     and pro.id_rol = 1   ");
		stringSqlQuery.append("                     and pro.status_activo = 'S') COLONIA, ");               
		stringSqlQuery.append("       (select ct_cd.descripcion ");
		stringSqlQuery.append("        from cat_ciudades ct_cd ");
		stringSqlQuery.append("        where cve_ciudad =  ");
		stringSqlQuery.append("           (select dom.cve_ciudad ");
		stringSqlQuery.append("           from domicilios dom, prospecto pro ");
		stringSqlQuery.append("           where pro.id_pros_oper = pr.id_pros_oper ");
		stringSqlQuery.append("             and pro.id_persona = pr.id_persona  ");
		stringSqlQuery.append("             and pro.tipo_accesorio = 1  ");
		stringSqlQuery.append("             and pro.id_rol = 1  ");
		stringSqlQuery.append("             and pro.status_activo = 'S'  ");
		stringSqlQuery.append("             and dom.id_domicilio = pro.id_accesorio)) POBLACION, ");    
		stringSqlQuery.append("       (select case when length (trim (dom.CP)) = 5 then trim (dom.cp) ");
		stringSqlQuery.append("             else null end ");
		stringSqlQuery.append("           from domicilios dom, prospecto pro ");
		stringSqlQuery.append("           where pro.id_pros_oper = pr.id_pros_oper ");
		stringSqlQuery.append("             and pro.id_persona = pr.id_persona  ");
		stringSqlQuery.append("             and pro.tipo_accesorio = 1  ");
		stringSqlQuery.append("             and pro.id_rol = 1  "); 
		stringSqlQuery.append("             and pro.status_activo = 'S'  "); 
		stringSqlQuery.append("             and dom.id_domicilio = pro.id_accesorio) CP, ");
		stringSqlQuery.append("       (select ct_es.descripcion ");
		stringSqlQuery.append("        from cat_estados ct_es ");
		stringSqlQuery.append("        where ct_es.cve_estado =  ");
		stringSqlQuery.append("           (select dom.cve_estado ");
		stringSqlQuery.append("           from domicilios dom, prospecto pro ");
		stringSqlQuery.append("           where pro.id_pros_oper = pr.id_pros_oper ");
		stringSqlQuery.append("             and pro.id_persona = pr.id_persona  ");
		stringSqlQuery.append("             and pro.tipo_accesorio = 1  ");
		stringSqlQuery.append("             and pro.id_rol = 1  ");
		stringSqlQuery.append("             and pro.status_activo = 'S'  ");
		stringSqlQuery.append("             and dom.id_domicilio = pro.id_accesorio)) ESTADO, "); 
		stringSqlQuery.append("       ve.cve_marca || ve.cve_modelo || trim(to_char(ve.cve_tipo_vehiculo,'00')) CVE_MAPFRE, "); 
		stringSqlQuery.append("       (select cm.descripcion  ");
		stringSqlQuery.append("          from cat_marcas cm  ");
		stringSqlQuery.append("          where cm.cve_marca = ve.cve_marca) MARCA, ");
		stringSqlQuery.append("       (select ctv.descripcion ");
		stringSqlQuery.append("          from cat_tipo_vehiculo ctv ");
		stringSqlQuery.append("          where ctv.cve_tipo_vehiculo = ve.cve_tipo_vehiculo) TIPO, ");       
		stringSqlQuery.append("       (select cmo.descripcion ");
		stringSqlQuery.append("          from cat_modelos cmo  ");
		stringSqlQuery.append("          where cmo.cve_modelo = ve.cve_modelo ");
		stringSqlQuery.append("            and cmo.anio = ve.anio ");
		stringSqlQuery.append("            and cmo.cve_ramo = ve.cve_ramo ");
		stringSqlQuery.append("            and cmo.cve_marca = ve.cve_marca) SUB_TIPO, ");
		stringSqlQuery.append("       null TRANSM, ");
		stringSqlQuery.append("       null PUERTAS, ");
		stringSqlQuery.append("       null OPCIONAL, ");
		stringSqlQuery.append("       null CILIND, ");
		stringSqlQuery.append("       (select cmo.descripcion ");
		stringSqlQuery.append("          from cat_modelos cmo "); 
		stringSqlQuery.append("          where cmo.cve_modelo = ve.cve_modelo ");
		stringSqlQuery.append("            and cmo.anio = ve.anio ");
		stringSqlQuery.append("            and cmo.cve_ramo = ve.cve_ramo ");
		stringSqlQuery.append("            and cmo.cve_marca = ve.cve_marca) AUTO, ");
		stringSqlQuery.append("       ve.anio MODELO, ");
		stringSqlQuery.append("       ve.num_motor MOTOR, ");
		stringSqlQuery.append("       ve.serie SERIE, ");
		/*stringSqlQuery.append("       (select ca.descripcion ");
		stringSqlQuery.append("          from fmatf_t_cat_aseguradoras ca ");
		stringSqlQuery.append("          where ca.id_aseguradora = oper.id_aseguradora) SEGURADORA, "); */
		stringSqlQuery.append("		  ASEGURA.ASEGURADORA_AUTO_CERRO SEGURADORA, ");			
		stringSqlQuery.append("       to_char (case when oper.fecha_vencimiento_poliza is not null then oper.fecha_vencimiento_poliza ");
		stringSqlQuery.append("                     else (oper.fecha_firma + (((select  co.plazo from cotizaciones co "); 
		stringSqlQuery.append("                                   where  co.id_cotizacion = ve_co.id_cotizacion)/12) * 365)) ");
		stringSqlQuery.append("                     end ");              
		stringSqlQuery.append("                ,'YYYY/MM') TIPREG, ");           
		stringSqlQuery.append("       (select case when count(id_telefono)= 0 ");
		stringSqlQuery.append("               then 'S' ");
		stringSqlQuery.append("               else null end ");
		stringSqlQuery.append("          from telefonos tel, prospecto pro ");
		stringSqlQuery.append("         where pro.id_pros_oper = pr.id_pros_oper "); 
		stringSqlQuery.append("           and pro.id_persona = pr.id_persona   ");
		stringSqlQuery.append("           and pro.tipo_accesorio = 2  ");
		stringSqlQuery.append("           and pro.id_rol = 1  ");
		stringSqlQuery.append("           and pro.status_activo = 'S' "); 
		stringSqlQuery.append("           and tel.id_telefono = pro.id_accesorio) ");
		stringSqlQuery.append("       sin_tel, ");
		stringSqlQuery.append("       lower(trim (pr_mo.correo))  email, ");
		stringSqlQuery.append("             (select case  ");
		stringSqlQuery.append("               when length (REGEXP_REPLACE (trim (lada)||trim (telefono),'([[:punct:][:alpha:][:blank:]]{1})','')) < 10 ");
		stringSqlQuery.append("               then        (REGEXP_REPLACE (trim (lada)||trim (telefono),'([[:punct:][:alpha:][:blank:]]{1})','')) ");
		stringSqlQuery.append("               else substr (REGEXP_REPLACE (trim (lada)||trim (telefono),'([[:punct:][:alpha:][:blank:]]{1})',''), ");
		stringSqlQuery.append("                    length (REGEXP_REPLACE (trim (lada)||trim (telefono),'([[:punct:][:alpha:][:blank:]]{1})',''))-9) ");
		stringSqlQuery.append("               end ");
		stringSqlQuery.append("           from telefonos ");
		stringSqlQuery.append("           where id_telefono = ( ");
		stringSqlQuery.append("                 select min(id_telefono) ");
		stringSqlQuery.append("                 from telefonos tel, prospecto pro ");
		stringSqlQuery.append("                 where pro.id_pros_oper = pr.id_pros_oper "); 
		stringSqlQuery.append("                 and pro.id_persona = pr.id_persona ");  
		stringSqlQuery.append("                 and pro.tipo_accesorio = 2 ");  
		stringSqlQuery.append("                 and pro.id_rol = 1 "); 
		stringSqlQuery.append("                 and pro.status_activo = 'S' "); 
		stringSqlQuery.append("                 and tel.id_telefono = pro.id_accesorio ");
		stringSqlQuery.append("                 and tel.cve_tipo_telefono = 1 "); 
		stringSqlQuery.append("                 ) ");      
		stringSqlQuery.append("       )  CASA, ");
		stringSqlQuery.append("       (select case "); 
		stringSqlQuery.append("               when length (REGEXP_REPLACE (trim (lada)||trim (telefono),'([[:punct:][:alpha:][:blank:]]{1})','')) < 10 ");
		stringSqlQuery.append("               then        (REGEXP_REPLACE (trim (lada)||trim (telefono),'([[:punct:][:alpha:][:blank:]]{1})','')) ");
		stringSqlQuery.append("               else substr (REGEXP_REPLACE (trim (lada)||trim (telefono),'([[:punct:][:alpha:][:blank:]]{1})',''), ");
		stringSqlQuery.append("                    length (REGEXP_REPLACE (trim (lada)||trim (telefono),'([[:punct:][:alpha:][:blank:]]{1})',''))-9) ");
		stringSqlQuery.append("               end ");
		stringSqlQuery.append("           from telefonos ");
		stringSqlQuery.append("           where id_telefono = ( ");
		stringSqlQuery.append("                 select min(id_telefono) ");
		stringSqlQuery.append("                 from telefonos tel, prospecto pro ");
		stringSqlQuery.append("                 where pro.id_pros_oper = pr.id_pros_oper "); 
		stringSqlQuery.append("                 and pro.id_persona = pr.id_persona   ");
		stringSqlQuery.append("                 and pro.tipo_accesorio = 2   ");
		stringSqlQuery.append("                 and pro.id_rol = 1 "); 
		stringSqlQuery.append("                 and pro.status_activo = 'S' "); 
		stringSqlQuery.append("                 and tel.id_telefono = pro.id_accesorio ");
		stringSqlQuery.append("                 and tel.cve_tipo_telefono = 2  ");
		stringSqlQuery.append("                 )       ");
		stringSqlQuery.append("       ) OFICINA, ");
		stringSqlQuery.append("       (select case "); 
		stringSqlQuery.append("               when length (REGEXP_REPLACE (trim (lada)||trim (telefono),'([[:punct:][:alpha:][:blank:]]{1})','')) < 10 ");
		stringSqlQuery.append("               then        (REGEXP_REPLACE (trim (lada)||trim (telefono),'([[:punct:][:alpha:][:blank:]]{1})','')) ");
		stringSqlQuery.append("               else substr (REGEXP_REPLACE (trim (lada)||trim (telefono),'([[:punct:][:alpha:][:blank:]]{1})',''), ");
		stringSqlQuery.append("                    length (REGEXP_REPLACE (trim (lada)||trim (telefono),'([[:punct:][:alpha:][:blank:]]{1})',''))-9) ");
		stringSqlQuery.append("               end ");
		stringSqlQuery.append("           from telefonos ");
		stringSqlQuery.append("           where id_telefono = ( ");
		stringSqlQuery.append("                 select min(id_telefono) ");
		stringSqlQuery.append("                 from telefonos tel, prospecto pro ");
		stringSqlQuery.append("                 where pro.id_pros_oper = pr.id_pros_oper "); 
		stringSqlQuery.append("                 and pro.id_persona = pr.id_persona   ");
		stringSqlQuery.append("                 and pro.tipo_accesorio = 2  ");
		stringSqlQuery.append("                 and pro.id_rol = 1  ");
		stringSqlQuery.append("                 and pro.status_activo = 'S'  ");
		stringSqlQuery.append("                 and tel.id_telefono = pro.id_accesorio ");
		stringSqlQuery.append("                 and tel.cve_tipo_telefono = 3  ");
		stringSqlQuery.append("                 )       ");
		stringSqlQuery.append("       ) CELULAR, ");
		stringSqlQuery.append("       null CASA2, ");  
		stringSqlQuery.append("       (select case  ");
		stringSqlQuery.append("               when length (REGEXP_REPLACE (trim (lada)||trim (telefono),'([[:punct:][:alpha:][:blank:]]{1})','')) < 10 ");
		stringSqlQuery.append("               then        (REGEXP_REPLACE (trim (lada)||trim (telefono),'([[:punct:][:alpha:][:blank:]]{1})','')) ");
		stringSqlQuery.append("               else substr (REGEXP_REPLACE (trim (lada)||trim (telefono),'([[:punct:][:alpha:][:blank:]]{1})',''), ");
		stringSqlQuery.append("                    length (REGEXP_REPLACE (trim (lada)||trim (telefono),'([[:punct:][:alpha:][:blank:]]{1})',''))-9) ");
		stringSqlQuery.append("               end ");
		stringSqlQuery.append("           from telefonos ");
		stringSqlQuery.append("           where id_telefono = ( ");
		stringSqlQuery.append("                 select min(id_telefono) ");
		stringSqlQuery.append("                 from telefonos tel, prospecto pro ");
		stringSqlQuery.append("                 where pro.id_pros_oper = pr.id_pros_oper "); 
		stringSqlQuery.append("                 and pro.id_persona = pr.id_persona ");  
		stringSqlQuery.append("                 and pro.tipo_accesorio = 2  "); 
		stringSqlQuery.append("                 and pro.id_rol = 1  ");
		stringSqlQuery.append("                 and pro.status_activo = 'S'  ");
		stringSqlQuery.append("                 and tel.id_telefono = pro.id_accesorio ");
		stringSqlQuery.append("                 and tel.cve_tipo_telefono in (4)  ");
		stringSqlQuery.append("                 )       ");
		stringSqlQuery.append("       ) NEXTEL,   ");
		stringSqlQuery.append("       (select case  ");
		stringSqlQuery.append("               when length (REGEXP_REPLACE (trim (lada)||trim (telefono),'([[:punct:][:alpha:][:blank:]]{1})','')) < 10 ");
		stringSqlQuery.append("               then        (REGEXP_REPLACE (trim (lada)||trim (telefono),'([[:punct:][:alpha:][:blank:]]{1})','')) ");
		stringSqlQuery.append("               else substr (REGEXP_REPLACE (trim (lada)||trim (telefono),'([[:punct:][:alpha:][:blank:]]{1})',''), ");
		stringSqlQuery.append("                    length (REGEXP_REPLACE (trim (lada)||trim (telefono),'([[:punct:][:alpha:][:blank:]]{1})',''))-9) ");
		stringSqlQuery.append("               end ");
		stringSqlQuery.append("           from telefonos ");
		stringSqlQuery.append("           where id_telefono = ( ");
		stringSqlQuery.append("                 select min(id_telefono) ");
		stringSqlQuery.append("                 from telefonos tel, prospecto pro ");
		stringSqlQuery.append("                 where pro.id_pros_oper = pr.id_pros_oper "); 
		stringSqlQuery.append("                 and pro.id_persona = pr.id_persona   ");
		stringSqlQuery.append("                 and pro.tipo_accesorio = 2  "); 
		stringSqlQuery.append("                 and pro.id_rol = 1  ");
		stringSqlQuery.append("                 and pro.status_activo = 'S'  ");
		stringSqlQuery.append("                 and tel.id_telefono = pro.id_accesorio ");
		stringSqlQuery.append("                 and tel.cve_tipo_telefono in (5)  ");
		stringSqlQuery.append("                 )       ");
		stringSqlQuery.append("       ) OTRO3, ");
		stringSqlQuery.append("       'M' Persona_Juridica, ");
		stringSqlQuery.append("       trim(mo.razon_social) Nombre_Empresa, ");
		stringSqlQuery.append("       case when (select rmc.monto ");
		stringSqlQuery.append("                  from residencia_movtos_cotizacion rmc ");
		stringSqlQuery.append("                  where rmc.id_cotizacion = ve_co.id_cotizacion ");
		stringSqlQuery.append("                    and rmc.id_opcion_accesorio in (3) ");
		stringSqlQuery.append("                  ) is not null ");
		stringSqlQuery.append("            then ");
		stringSqlQuery.append("                (select rmc.monto ");
		stringSqlQuery.append("                  from residencia_movtos_cotizacion rmc ");
		stringSqlQuery.append("                  where rmc.id_cotizacion = ve_co.id_cotizacion ");
		stringSqlQuery.append("                    and rmc.id_opcion_accesorio in (3) "); 
		stringSqlQuery.append("                  ) ");
		stringSqlQuery.append("            else       ");
		stringSqlQuery.append("                (select rmc.monto ");
		stringSqlQuery.append("                  from residencia_movtos_cotizacion rmc ");
		stringSqlQuery.append("                  where rmc.id_cotizacion = ve_co.id_cotizacion ");
		stringSqlQuery.append("                    and rmc.id_opcion_accesorio in (8) ");
		stringSqlQuery.append("                ) ");
		stringSqlQuery.append("      end Prima_Seguro_Auto, ");
		stringSqlQuery.append("      asegura.derecho_poliza, asegura.prima_neta,asegura.iva, asegura.prima_total,asegura.monto_anual, ");
		stringSqlQuery.append("      case when (select rmc.id_forma_liquidacion ");
		stringSqlQuery.append("                  from residencia_movtos_cotizacion rmc ");
		stringSqlQuery.append("                  where rmc.id_cotizacion = ve_co.id_cotizacion ");
		stringSqlQuery.append("                    and rmc.id_opcion_accesorio in (3) ");
		stringSqlQuery.append("                  ) is not null ");
		stringSqlQuery.append("            then ");
		stringSqlQuery.append("                case when (select rmc.id_forma_liquidacion ");
		stringSqlQuery.append("                             from residencia_movtos_cotizacion rmc ");
		stringSqlQuery.append("                            where rmc.id_cotizacion = ve_co.id_cotizacion ");
		stringSqlQuery.append("                              and rmc.id_opcion_accesorio in (3) "); 
		stringSqlQuery.append("                          ) = 1 ");
		stringSqlQuery.append("                     then 'SI' ");
		stringSqlQuery.append("                     else 'NO' end ");
		stringSqlQuery.append("            else       ");
		stringSqlQuery.append("                case when (select rmc.id_forma_liquidacion ");
		stringSqlQuery.append("                             from residencia_movtos_cotizacion rmc ");
		stringSqlQuery.append("                            where rmc.id_cotizacion = ve_co.id_cotizacion ");
		stringSqlQuery.append("                              and rmc.id_opcion_accesorio in (8) ");
		stringSqlQuery.append("                          ) = 1 ");
		stringSqlQuery.append("                     then 'SI' ");
		stringSqlQuery.append("                     else 'NO' end  ");
		stringSqlQuery.append("      end SEG_AUTO_FIN, "); 
		stringSqlQuery.append("      case when (select rmc.monto ");
		stringSqlQuery.append("                  from residencia_movtos_cotizacion rmc ");
		stringSqlQuery.append("                  where rmc.id_cotizacion = ve_co.id_cotizacion ");
		stringSqlQuery.append("                    and rmc.id_opcion_accesorio in (3) ");
		stringSqlQuery.append("                  ) is not null ");
		stringSqlQuery.append("            then 'Interno' ");
		stringSqlQuery.append("            else ");
		stringSqlQuery.append("                 'Externo' ");      
		stringSqlQuery.append("      end ORIGEN_SEGURO_AUTO, ");
		stringSqlQuery.append("      (select rmc.monto ");
		stringSqlQuery.append("                  from residencia_movtos_cotizacion rmc ");
		stringSqlQuery.append("                  where rmc.id_cotizacion = ve_co.id_cotizacion ");
		stringSqlQuery.append("                    and rmc.id_opcion_accesorio in (2)  ");
		stringSqlQuery.append("      ) Prima_Seguro_Vida, ");
		stringSqlQuery.append("      NULL SEG_VIDA_FINAN, ");
		stringSqlQuery.append("      'MORAL_NO_POLIZA' POLIZA_VIDA, ");
		stringSqlQuery.append("      NULL INIVIG_VIDA, ");
		stringSqlQuery.append("      NULL FINVIG_VIDA, ");
		stringSqlQuery.append("      paf.Auto Valor_factura_Vehiculo, ");

		stringSqlQuery.append("      paf.Auto + paf.Comision_Apertura + paf.Accesorios + paf.Localizador + paf.Garantia_Extendida + paf.asistencia_integral + PAF.GARANTIA_ESTETICA + paf.PLUS_KEY + paf.CERO_DEDUCIBLE "
								+ "  + paf.llanta_rin + paf.asistencia_funeraria  Insoluto_sin_seguros, "); 
		stringSqlQuery.append("      ve_co.id_cotizacion id_Cotizacion, ");
		stringSqlQuery.append("      (select ctb.descripcion ");
		stringSqlQuery.append("         from cotizaciones cot, fmatf_t_cat_tipo_broker ctb ");
		stringSqlQuery.append("        where cot.id_cotizacion = ve_co.id_cotizacion ");
		stringSqlQuery.append("          and ctb.id_tipo_broker = cot.id_tipo_broker "); 
		stringSqlQuery.append("      ) Broker ");                 
     
		//stringSqlQuery.append("	,to_char(pi.ULTIMO_EXIGIBLE,'DD/MM/YYYY') fecha_fin_real_contrato ");
		stringSqlQuery.append("	,to_char(ADD_MONTHS(pi.FECHA_INICIO, (select cot.plazo from cotizaciones cot where cot.id_cotizacion = ve_co.id_cotizacion)),'DD/MM/YYYY') fecha_fin_real_contrato ");
		stringSqlQuery.append("	       ,case when pr_op.id_tipo_poliza = 3 then 'NIVELADA' else 'TRADICIONAL' end tipo_poliza  ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from operaciones oper ");
		
		stringSqlQuery.append("left join FMATF_V_PAGOS_IMPAGOS pi on pi.id_oper = oper.id_oper");
		
		stringSqlQuery.append(" left join( ");
		stringSqlQuery.append("          select max(pol.id_poliza_seguros) id_poliza, pol.id_oper  ");
		stringSqlQuery.append("          from fmatf_t_poliza_seguros pol ");
		stringSqlQuery.append("          where pol.id_tipo_seguro=1   ");
		stringSqlQuery.append("          group by pol.id_oper) poliza  on oper.id_oper =poliza.id_oper ");
		
		stringSqlQuery.append(" left join ( ");
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append("  amort.id_oper  ");
		stringSqlQuery.append(" ,max(amort.fecha_fin)+1 fecha_fin ");
		stringSqlQuery.append(" from amortizaciones amort ");
		stringSqlQuery.append(" group by amort.id_oper ");
		stringSqlQuery.append(" )AMORTIZA on oper.id_oper = AMORTIZA.id_oper ");
		
		stringSqlQuery.append(" inner join( ");
		stringSqlQuery.append(" select ps.id_poliza_seguros,  ");
		stringSqlQuery.append(" cab.descripcion_broker ASEGURADORA_AUTO_CERRO ");
		stringSqlQuery.append(" ,o.id_oper, ps.fecha_aplicacion fecha_aplicacion "
				+ " ,cse.derecho_poliza, cse.prima_neta,cse.iva, cse.prima_total, cse.monto_anual ");
		stringSqlQuery.append(" from operaciones o ");
		//stringSqlQuery.append(" inner join fmatf_t_cat_aseguradoras asef on o.id_aseguradora = asef.id_aseguradora ");
		stringSqlQuery.append(" inner join prospecto_operaciones proo on o.id_pros_oper = proo.id_pros_oper ");
		stringSqlQuery.append(" inner join vw_pros_vehiculo_cotizacion vwwz on proo.id_pros_oper = vwwz.id_pros_oper  ");
		stringSqlQuery.append(" left join residencia_movtos_cotizacion ree on vwwz.id_cotizacion = ree.id_cotizacion and (ree.id_opcion_accesorio = 8 and ree.id_opcion_accesorio = 3) ");
		//stringSqlQuery.append(" left join cat_opciones_accesorios coa on ree.id_opcion_accesorio = coa.id_opcion_accesorio ");
		//stringSqlQuery.append(" left join cat_accesorios_financiados caf on coa.id_accesorio_financiado = caf.id_accesorio_financiado ");
		stringSqlQuery.append(" left join fmatf_t_poliza_seguros ps on ps.id_oper = o.id_oper and ps.id_tipo_seguro = 1 ");
		stringSqlQuery.append(" left join fmatf_t_cotizacion_seguro cse on cse.id_cotizacion_seguro = ps.id_cotizacion_seguro ");
		stringSqlQuery.append(" inner join fmatf_t_cat_aseguradora_broker cab on cab.id_tipo_broker = cse.id_tipo_broker and cab.id_aseguradora = cse.id_aseguradora ");
		//stringSqlQuery.append(" group by cab.descripcion_broker, o.id_oper ,cse.derecho_poliza, cse.prima_neta,cse.iva, cse.prima_total,  cse.monto_anual ");
		stringSqlQuery.append(" )ASEGURA on oper.id_oper = ASEGURA.id_oper and poliza.id_poliza =ASEGURA.id_poliza_seguros, ");		
		
		stringSqlQuery.append("     prospecto_operaciones pr_op, ");
		stringSqlQuery.append("     prospecto pr, ");
		stringSqlQuery.append("     morales mo, ");
		stringSqlQuery.append("     prospectos_morales pr_mo, ");
		stringSqlQuery.append("     vw_pros_vehiculo_cotizacion ve_co, ");
		stringSqlQuery.append("     vehiculos ve,  ");
		stringSqlQuery.append("     cat_status_operacion ceo, ");
		stringSqlQuery.append("     vw_pros_accesorios_financiados paf ");
		
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("where oper.id_pros_oper = pr_op.id_pros_oper ");
		stringSqlQuery.append("  and oper.id_pros_oper =  pr.id_pros_oper ");
		stringSqlQuery.append("  and paf.id_pros_oper = oper.id_pros_oper ");  
		stringSqlQuery.append("  and pr_op.cve_status = ceo.cve_status ");
		stringSqlQuery.append("  and pr.tipo_accesorio in (9)  ");
		stringSqlQuery.append("  and pr.id_rol = 1  ");
		stringSqlQuery.append("  and pr.status_activo = 'S'  ");
		stringSqlQuery.append("  and pr.id_persona = mo.id_persona ");
		stringSqlQuery.append("  and pr.id_accesorio = pr_mo.id_pros_moral ");
		stringSqlQuery.append("  and ve_co.id_pros_oper = oper.id_pros_oper ");
		stringSqlQuery.append("  and ve.id_vehiculo = ve_co.id_vehiculo ");
		stringSqlQuery.append("  and pr_op.cve_status in (7,8,19,20,23,25) "); 
		if(fechaIni != null && fechaFin != null){
			stringSqlQuery.append("  and oper.fecha_activacion >=  to_date ('"+fechaIni+"','dd/mm/yyyy') ");
			stringSqlQuery.append("  and oper.fecha_activacion < to_date ('"+fechaFin+"','dd/mm/yyyy')	 ");
			//stringSqlQuery.append("  and oper.fecha_activacion <  :fechaIni ");
			//stringSqlQuery.append("  and oper.fecha_activacion >= :fechaFin	 ");
		}
		stringSqlQuery.append("  order by CREDITO ");
	}

	@Override
	protected void addOptionalParameters(Query query) {
		
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
	}

}
