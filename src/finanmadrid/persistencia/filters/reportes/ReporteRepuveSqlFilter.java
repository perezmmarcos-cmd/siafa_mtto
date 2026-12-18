package finanmadrid.persistencia.filters.reportes;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.ReporteRepuve;

public class ReporteRepuveSqlFilter  extends SqlFilter {

	private String fechaInicial;
	private String fechaFinal;
	boolean sinCargar;
	
	public ReporteRepuveSqlFilter(String fechaIni, String fechaFin, boolean sinCargar){
		this.fechaInicial = fechaIni;
		this.fechaFinal=  fechaFin;
		this.sinCargar = sinCargar;
	}
	
	public boolean isSinCargar() {
		return sinCargar;
	}

	public void setSinCargar(boolean sinCargar) {
		this.sinCargar = sinCargar;
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(ReporteRepuve.class);
		
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		  stringSqlQuery.append("    select ve.serie                                                                       as NIV, ");
		  stringSqlQuery.append("    pr_op.id_pros_oper                                                                    as id_pros_oper,");		  
		  stringSqlQuery.append("           ve.nci_repuve                                                                  as NCI, ");
		  stringSqlQuery.append("       (SELECT VALOR FROM CAT_PARAMETROS WHERE DESCRIPCION = 'CLAVE_INSTITUCION_REPUVE' ) as CLAVE_INSTITUCION,");
		  stringSqlQuery.append("           (select to_char(dom.cve_estado,'09') ");
		  stringSqlQuery.append("              from domicilios dom, prospecto pro ");
		  stringSqlQuery.append("              where pro.id_pros_oper = pr.id_pros_oper ");
		  stringSqlQuery.append("                and pro.id_persona = pr.id_persona  ");
		  stringSqlQuery.append("                and pro.tipo_accesorio = 1 /*domicilio*/ ");
		  stringSqlQuery.append("                and pro.id_rol = 1 /*titular*/ ");
		  stringSqlQuery.append("                and pro.status_activo = 'S' /*activo*/ ");
		  stringSqlQuery.append("                and dom.id_domicilio = pro.id_accesorio)                                  as ENTIDAD_FEDERATIVA, ");
		  stringSqlQuery.append("           '1'                                                                            as TIPO_MOVIMIENTO,  /* 1 ALTA 2 CANCELACION 3 ACTUALIZACION*/ ");
		  stringSqlQuery.append("           case when ve.usado = 'N'  ");
		  stringSqlQuery.append("                then '1'  /*nuevo*/ ");
		  stringSqlQuery.append("                when ve.usado = 'S' ");
		  stringSqlQuery.append("                then '2'  ");
		  stringSqlQuery.append("                else '2'  /*usado*/ ");
		  stringSqlQuery.append("           end                                                                            as CLASIFICACION_VEHICULO, ");
		  stringSqlQuery.append("           to_char(sysdate,'DD/MM/YYYY')                                                  as FECHA_MOVIMIENTO, ");
		  stringSqlQuery.append("           to_char((select co.plazo from cotizaciones co  ");
		  stringSqlQuery.append("                     where  co.id_cotizacion = oper.id_pros_oper) ");
		  stringSqlQuery.append("           ,'09')                                                                         as VIGENCIA_CREDITO, ");
		  stringSqlQuery.append("           to_char(oper.fecha_activacion,'DD/MM/YYYY')                                    as FECHA_OPERACION, ");
		  stringSqlQuery.append("           null                                                                           as OBSERVACIONES, ");
		  stringSqlQuery.append("            ");
		  stringSqlQuery.append("           oper.numero_contrato                                                           as CREDITO, ");
		  stringSqlQuery.append("           ceo.descripcion                                                                as STATUS_CREDITO, ");
		  stringSqlQuery.append("           (select cpr.descripcion ");
		  stringSqlQuery.append("              from fmatf_t_cat_propietario  cpr ");
		  stringSqlQuery.append("             where cpr.id_propietario = oper.id_propietario)                              as DUEÑO_CARTERA, ");
		  stringSqlQuery.append("           case when pr.tipo_accesorio = 9 then  ");
		  stringSqlQuery.append("                    (select mo.razon_social  ");
		  stringSqlQuery.append("                       from morales mo  ");
		  stringSqlQuery.append("                      where pr.id_persona = mo.id_persona) ");
		  stringSqlQuery.append("                else ");
		  stringSqlQuery.append("                    (select trim(fi.nombre) || ' ' ||trim(fi.paterno) || ' ' || trim (fi.materno)  ");
		  stringSqlQuery.append("                       from fisicas fi  ");
		  stringSqlQuery.append("                      where pr.id_persona = fi.id_persona)             ");
		  stringSqlQuery.append("           end                                                                            as TITULAR, ");
		  stringSqlQuery.append("           case when pr.tipo_accesorio = 9 then  ");
		  stringSqlQuery.append("                    (select mo.rfc  ");
		  stringSqlQuery.append("                       from morales mo  ");
		  stringSqlQuery.append("                      where pr.id_persona = mo.id_persona) ");
		  stringSqlQuery.append("                else ");
		  stringSqlQuery.append("                    (select fi.rfc ");
		  stringSqlQuery.append("                       from fisicas fi  ");
		  stringSqlQuery.append("                      where pr.id_persona = fi.id_persona)             ");
		  stringSqlQuery.append("           end                                                                            as RFC,          ");
		  stringSqlQuery.append("           (select trim (dom.calle)  ");
		  stringSqlQuery.append("               from domicilios dom, prospecto pro ");
		  stringSqlQuery.append("               where pro.id_pros_oper = pr.id_pros_oper ");
		  stringSqlQuery.append("                 and pro.id_persona = pr.id_persona  ");
		  stringSqlQuery.append("                 and pro.tipo_accesorio = 1 /*domicilio*/ ");
		  stringSqlQuery.append("                 and pro.id_rol = 1 /*titular */ ");
		  stringSqlQuery.append("                 and pro.status_activo = 'S' /*actvio */ ");
		  stringSqlQuery.append("                 and dom.id_domicilio = pro.id_accesorio)                                 as CALLE,  ");
		  stringSqlQuery.append("           (select trim (dom.numero_ext) ");
		  stringSqlQuery.append("               from domicilios dom, prospecto pro ");
		  stringSqlQuery.append("               where pro.id_pros_oper = pr.id_pros_oper ");
		  stringSqlQuery.append("                 and pro.id_persona = pr.id_persona  ");
		  stringSqlQuery.append("                 and pro.tipo_accesorio = 1 /*domicilio*/ ");
		  stringSqlQuery.append("                 and pro.id_rol = 1 /*titular */ ");
		  stringSqlQuery.append("                 and pro.status_activo = 'S' /*actvio */ ");
		  stringSqlQuery.append("                 and dom.id_domicilio = pro.id_accesorio)                                 as NO_EXT,               ");
		  stringSqlQuery.append("           (select trim(dom.numero_int)  ");
		  stringSqlQuery.append("               from domicilios dom, prospecto pro ");
		  stringSqlQuery.append("               where pro.id_pros_oper = pr.id_pros_oper ");
		  stringSqlQuery.append("                 and pro.id_persona = pr.id_persona  ");
		  stringSqlQuery.append("                 and pro.tipo_accesorio = 1 /*domicilio*/ ");
		  stringSqlQuery.append("                 and pro.id_rol = 1 /*titular */ ");
		  stringSqlQuery.append("                 and pro.status_activo = 'S' /*actvio */ ");
		  stringSqlQuery.append("                 and dom.id_domicilio = pro.id_accesorio)                                 as NO_INT,                      ");
		  stringSqlQuery.append("           (select  CASE WHEN cp.asenta IS NOT NULL    ");
		  stringSqlQuery.append("                         THEN cp.asenta   ");
		  stringSqlQuery.append("                         ELSE dom.colonia   ");
		  stringSqlQuery.append("                         END   ");
		  stringSqlQuery.append("                         from prospecto pro   ");
		  stringSqlQuery.append("                         inner join domicilios do on pro.id_accesorio = do.id_domicilio    ");
		  stringSqlQuery.append("                         LEFT JOIN domicilios                  dom  ON   do.id_domicilio  =  dom.id_domicilio      ");
		  stringSqlQuery.append("                         LEFT JOIN cp                           cp  ON    cp.id_cp        =  fmatf_f_es_numerico(dom.colonia)    ");
		  stringSqlQuery.append("                         where pro.id_pros_oper = pr.id_pros_oper ");
		  stringSqlQuery.append("                         and pro.tipo_accesorio = 1 /*domicilio */ ");
		  stringSqlQuery.append("                         and pro.id_rol = 1  /*titular*/ ");
		  stringSqlQuery.append("                         and pro.status_activo = 'S')                                     as COLONIA,                 ");
		  stringSqlQuery.append("           (select ct_cd.descripcion ");
		  stringSqlQuery.append("            from cat_ciudades ct_cd ");
		  stringSqlQuery.append("            where cve_ciudad =  ");
		  stringSqlQuery.append("               (select dom.cve_ciudad ");
		  stringSqlQuery.append("               from domicilios dom, prospecto pro ");
		  stringSqlQuery.append("               where pro.id_pros_oper = pr.id_pros_oper ");
		  stringSqlQuery.append("                 and pro.id_persona = pr.id_persona  ");
		  stringSqlQuery.append("                 and pro.tipo_accesorio = 1 /*domicilio*/ ");
		  stringSqlQuery.append("                 and pro.id_rol = 1 /*titular*/ ");
		  stringSqlQuery.append("                 and pro.status_activo = 'S' /*activo*/ ");
		  stringSqlQuery.append("                 and dom.id_domicilio = pro.id_accesorio))                                 as POBLACION,               ");
		  stringSqlQuery.append("           (select case when length (trim (dom.CP)) = 5 then trim (dom.cp) ");
		  stringSqlQuery.append("                 else null end ");
		  stringSqlQuery.append("               from domicilios dom, prospecto pro ");
		  stringSqlQuery.append("               where pro.id_pros_oper = pr.id_pros_oper ");
		  stringSqlQuery.append("                 and pro.id_persona = pr.id_persona  ");
		  stringSqlQuery.append("                 and pro.tipo_accesorio = 1  /*domicilio*/ ");
		  stringSqlQuery.append("                 and pro.id_rol = 1 /*titular */ ");
		  stringSqlQuery.append("                 and pro.status_activo = 'S' /*actvio */ ");
		  stringSqlQuery.append("                 and dom.id_domicilio = pro.id_accesorio)                                 as CP,  ");
		  stringSqlQuery.append("           (select ct_es.descripcion ");
		  stringSqlQuery.append("            from cat_estados ct_es ");
		  stringSqlQuery.append("            where ct_es.cve_estado =  ");
		  stringSqlQuery.append("               (select dom.cve_estado ");
		  stringSqlQuery.append("               from domicilios dom, prospecto pro ");
		  stringSqlQuery.append("               where pro.id_pros_oper = pr.id_pros_oper ");
		  stringSqlQuery.append("                 and pro.id_persona = pr.id_persona  ");
		  stringSqlQuery.append("                 and pro.tipo_accesorio = 1 /*domicilio*/ ");
		  stringSqlQuery.append("                 and pro.id_rol = 1 /*titular*/ ");
		  stringSqlQuery.append("                 and pro.status_activo = 'S' /*activo*/ ");
		  stringSqlQuery.append("                 and dom.id_domicilio = pro.id_accesorio))                                 as ESTADO                            ");
		  stringSqlQuery.append("    from operaciones oper, ");
		  stringSqlQuery.append("         prospecto_operaciones pr_op ");
		  if(isSinCargar()){
			  stringSqlQuery.append(" left outer join FMATF_T_REGISTRO_REPUVE repuve1 ");
			  stringSqlQuery.append(" on pr_op.id_pros_oper = repuve1.id_pros_oper ");  
		  }
		  stringSqlQuery.append("         ,prospecto pr, ");
		  stringSqlQuery.append("         vw_pros_vehiculo_cotizacion ve_co, ");
		  stringSqlQuery.append("         vehiculos ve  ");
		  if(isSinCargar()){
			  stringSqlQuery.append("  left outer join FMATF_T_REGISTRO_REPUVE repuve ");
			  stringSqlQuery.append("  on repuve.niv = ve.serie ");
			  stringSqlQuery.append("  and repuve.nci = ve.nci_repuve ");
		  }
		  stringSqlQuery.append("         ,cat_status_operacion ceo, ");
		  stringSqlQuery.append("         vw_pros_accesorios_financiados paf      ");
		  
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
	
		
		  stringSqlQuery.append("    where oper.id_pros_oper = pr_op.id_pros_oper ");
		  stringSqlQuery.append("      and oper.id_pros_oper =  pr.id_pros_oper ");
		  stringSqlQuery.append("      and paf.id_pros_oper = oper.id_pros_oper   ");
		  stringSqlQuery.append("      and pr_op.cve_status = ceo.cve_status ");
		  stringSqlQuery.append("      and pr.tipo_accesorio in (4,9) /*persona fisica y moral*/ ");
		  stringSqlQuery.append("      and pr.id_rol = 1 /*titular*/ ");
		  stringSqlQuery.append("      and pr.status_activo = 'S'  /*activo*/ ");
		  stringSqlQuery.append("      and ve_co.id_pros_oper = oper.id_pros_oper ");
		  stringSqlQuery.append("      and ve.id_vehiculo = ve_co.id_vehiculo     ");
		  stringSqlQuery.append("      and ve.nci_repuve is not null       ");
		  stringSqlQuery.append("      and pr_op.cve_status in (7,8,19,20,23,25) /*status cartera viva y liquidado */ ");
		  
		  stringSqlQuery.append("    AND oper.fecha_activacion between to_date('");
		  stringSqlQuery.append(this.fechaInicial);
		  stringSqlQuery.append("', 'dd/mm/yyyy') and to_date('");
		  stringSqlQuery.append(this.fechaFinal);
		  stringSqlQuery.append("','dd/mm/yyyy')   ");
		  if(this.isSinCargar()){
			  stringSqlQuery.append(" AND REPUVE.NIV IS NULL ");
			  stringSqlQuery.append(" and repuve.nci is null ");
			  stringSqlQuery.append(" and repuve.id_pros_oper is null ");
		  }
		  stringSqlQuery.append(" order by FECHA_ACTIVACION asc ");
		  
//		  System.out.println("Reporte Repuve:"+ stringSqlQuery);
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
