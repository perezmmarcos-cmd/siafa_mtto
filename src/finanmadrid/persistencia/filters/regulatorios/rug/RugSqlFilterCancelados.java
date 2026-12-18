package finanmadrid.persistencia.filters.regulatorios.rug;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlDatosCancelaPropietario;

/**
 * Regresa los contratos activados y designados a cancelar
 * 
 * 
 * @author mpm 
 * @version 1.0 12/02/2014
 * 
 * 
 */
public class RugSqlFilterCancelados extends SqlFilter {

	private boolean fisica;
	private Integer propietario;
	
	public RugSqlFilterCancelados() {

	}

	public RugSqlFilterCancelados(boolean fisica, Integer propietario) {
		this.fisica = fisica;
		this.propietario = propietario;
	}
	
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		if(fisica){
			stringSqlQuery.append(" SELECT  ");
			stringSqlQuery.append(" 	     TRIM(fis.nombre)                                 nombre   			 ");
			stringSqlQuery.append(" 	    ,TRIM(fis.paterno)                                apellido_paterno   ");
			stringSqlQuery.append(" 	    ,TRIM(fis.materno)                                apellido_materno   ");
			stringSqlQuery.append(" 	    ,DCURP.CURP                                       CURP               "+
									"		,''												  razon_social  		"+
									"       ,''  	 										  folio  			");			
			stringSqlQuery.append("         ,TO_CHAR(ope.fecha_firma, 'DD/MM/YYYY')    fecha_celebracion  ");
			stringSqlQuery.append("         ,VAL_FACT_VEI.valor_vehiculo + MONTOS.ACCESORIOS + "
								+ "MONTOS.LOCALIZADOR+ MONTOS.GARANTIA_EXTENDIDA                      monto_maximo ");	          
			stringSqlQuery.append("         ,ope.numero_contrato                              acto_contrato      ");
			stringSqlQuery.append("         ,TO_CHAR(VAL_FACT_VEI.fch_vto_cnto, 'DD/MM/YYYY') fecha_terminacion  ");
			stringSqlQuery.append("         ,VAL_FACT_VEI.plazo                               plazo,              ");	
		}else{
			stringSqlQuery.append("  SELECT " +
									" 	     ''				                                  nombre   			 "+
									" 	    ,''                                				  apellido_paterno   "+
									" 	    ,''                                				  apellido_materno   "+
									" 	    ,''                                       		  CURP               "+
									"		,mo.razon_social									razon_social,  		");
			stringSqlQuery.append("         INFO_JURIDICA.FOLIO_MERCANTIL 						folio,  			");
			stringSqlQuery.append("         TO_CHAR(ope.fecha_firma, 'DD/MM/YYYY') 		fecha_celebracion,  ");
//			stringSqlQuery.append("         VAL_FACT_VEI.valor_vehiculo 						monto_maximo,  		");
			stringSqlQuery.append("         VAL_FACT_VEI.valor_vehiculo + MONTOS.ACCESORIOS + "
					+ "MONTOS.LOCALIZADOR+ MONTOS.GARANTIA_EXTENDIDA                      monto_maximo, ");			
			stringSqlQuery.append("         ope.numero_contrato 								acto_contrato,  	");
			stringSqlQuery.append("         TO_CHAR(VAL_FACT_VEI.fch_vto_cnto, 'DD/MM/YYYY') 	fecha_terminacion,  ");
			stringSqlQuery.append("         VAL_FACT_VEI.plazo 									plazo,  ");
			//stringSqlQuery.append("         ope.fecha_activacion  ");
			
			
		}
//	   stringSqlQuery.append("	         VAL_FACT_VEI.plazo          plazo,  	 ");
	   stringSqlQuery.append("	       cancela.id_garantia,	 ");
	   stringSqlQuery.append("	       cancela.fecha_inicio,	 ");
//	   stringSqlQuery.append("	       cancela.desc_estatus,	 ");
	   stringSqlQuery.append("	       cancela.cve_status,	 ");
	   stringSqlQuery.append("	       cancela.plazo_restante,	 ");
	   stringSqlQuery.append("	       cancela.plazo_actual,	 ");
	   stringSqlQuery.append("	       cancela.vencimiento_actual,	 ");
	   stringSqlQuery.append("	       cancela.vencimiento_originacion	 ");

//		System.out.println(stringSqlQuery.toString());
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
	}

	@Override
	protected void addOptionalParameters(Query query) {
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlDatosCancelaPropietario.class);
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		if(fisica){
			stringSqlQuery.append(" FROM       operaciones           ope  ");
			stringSqlQuery.append(" INNER JOIN prospecto_operaciones poo ON ope.id_pros_oper = poo.id_pros_oper ");
			stringSqlQuery.append(" INNER JOIN fisicas               fis ON TRIM(poo.rfc)    = TRIM(fis.rfc)     ");
//			stringSqlQuery.append("  LEFT JOIN prospecto             pro ON poo.id_pros_oper = pro.id_pros_oper AND  pro.tipo_accesorio = 14 AND  pro.status_activo = 'S'    ");
			// ------------------------------- CURP por contrato
			stringSqlQuery.append("  LEFT JOIN (SELECT  ope.numero_contrato   ");
//			stringSqlQuery.append("                     ,ope.id_pros_oper     ");
			stringSqlQuery.append("                     ,pfi.curp       curp  ");
			stringSqlQuery.append("                FROM      operaciones           ope    ");
			stringSqlQuery.append("               INNER JOIN prospecto_operaciones poo ON ope.id_pros_oper = poo.id_pros_oper      ");
			stringSqlQuery.append("               INNER JOIN prospecto             pro ON poo.id_pros_oper = pro.id_pros_oper AND pro.tipo_accesorio = 4 AND  pro.id_rol = 1 AND pro.status_activo = 'S'   ");
			stringSqlQuery.append("               INNER JOIN prospectos_fisicos    pfi ON pro.id_accesorio = pfi.id_pros_fisico                                                 ");
			stringSqlQuery.append("             ) DCURP ON ope.numero_contrato  =  DCURP.numero_contrato       ");
			// -------------------------------------------- Valor Vehiculo
			stringSqlQuery.append("  LEFT JOIN (SELECT  ope.numero_contrato           ");
			stringSqlQuery.append("                     ,ope.id_pros_oper      ");
			stringSqlQuery.append("                     ,cot.fecha_inicio   fch_firma      ");
			stringSqlQuery.append("                     ,cot.valor_vehiculo valor_vehiculo      ");
			stringSqlQuery.append("                     ,cot.plazo          plazo      ");
			stringSqlQuery.append("                     ,ADD_MONTHS(amo.fecha_fin + 1, NVL(cot.plazo - 1, 0)) fch_vto_cnto      ");
			stringSqlQuery.append("                 FROM      operaciones           ope      ");
			stringSqlQuery.append("                INNER JOIN prospecto_operaciones poo ON ope.id_pros_oper = poo.id_pros_oper      ");
			stringSqlQuery.append("                INNER JOIN prospecto             pro ON poo.id_pros_oper = pro.id_pros_oper AND pro.tipo_accesorio = 8 AND pro.status_activo = 'S'  ");
			stringSqlQuery.append("                INNER JOIN cotizaciones          cot ON pro.id_accesorio = cot.id_cotizacion         ");
			stringSqlQuery.append("                INNER JOIN amortizaciones        amo ON ope.id_oper      = amo.id_oper AND amo.numero_recibo = 1      ");
			stringSqlQuery.append("              ) VAL_FACT_VEI   ON  ope.numero_contrato  =  VAL_FACT_VEI.numero_contrato      ");
			stringSqlQuery.append("  INNER JOIN (select v.id_pros_oper,   ");
			stringSqlQuery.append("                      SUM(case when coa.id_accesorio_financiado = 5    ");
			stringSqlQuery.append("                            then '' || t.monto || ''   ");
			stringSqlQuery.append("                            else'0.0'   ");
			stringSqlQuery.append("                      end) LOCALIZADOR,   ");
			stringSqlQuery.append("                      SUM(case when coa.id_accesorio_financiado = 6    ");
			stringSqlQuery.append("                            then t.monto   ");
			stringSqlQuery.append("                            else 0.0   ");
			stringSqlQuery.append("                      end) GARANTIA_EXTENDIDA,   ");
			stringSqlQuery.append("                      SUM(case when coa.id_accesorio_financiado = 7    ");
			stringSqlQuery.append("                            then t.monto   ");
			stringSqlQuery.append("                            else 0.0   ");
			stringSqlQuery.append("                      end) ACCESORIOS   ");
			stringSqlQuery.append("               from vw_pros_vehiculo_cotizacion v   ");
			stringSqlQuery.append("               inner join residencia_movtos_cotizacion t   ");
			stringSqlQuery.append("                     on v.id_cotizacion = t.id_cotizacion   ");
			stringSqlQuery.append("               inner join CAT_OPCIONES_ACCESORIOS coa   ");
			stringSqlQuery.append("                   on t.id_opcion_accesorio = coa.id_opcion_accesorio   ");
			stringSqlQuery.append("               inner join cat_accesorios_financiados caf   ");
			stringSqlQuery.append("                   on coa.id_accesorio_financiado =   ");
			stringSqlQuery.append("                      caf.id_accesorio_financiado   ");
			stringSqlQuery.append("               group by v.id_pros_oper) MONTOS   ");
			stringSqlQuery.append("      on MONTOS.id_pros_oper = ope.id_pros_oper   ");			
			// -------------------------------------------------------------------------------------------------------------
		   stringSqlQuery.append("	 INNER JOIN (select am.fecha_inicio,	 ");
		   stringSqlQuery.append("	                    fgr.id_garantia,	 ");
		   stringSqlQuery.append("	                    fgr.clave_rastreo CONTRA,	 ");
		   stringSqlQuery.append("	                    poo.cve_status,	 ");
		   stringSqlQuery.append("	                    cso.descripcion desc_estatus,	 ");
		   stringSqlQuery.append("	                    ceil(months_between(am.ultimo_exigible, add_months(am.primer_exigible, -1))) plazo_actual,	 ");
		   stringSqlQuery.append("	                    ceil(months_between(am.ultimo_exigible, add_months(sysdate, 0))) plazo_restante,	 ");
		   stringSqlQuery.append("	                    add_months(am.fecha_inicio, c.plazo) vencimiento_originacion,	 ");
		   stringSqlQuery.append("	                    am.ultimo_exigible vencimiento_actual	 ");
		   stringSqlQuery.append("	               from FMATF_T_GARANTIA_RUGM fgr	 ");
		   stringSqlQuery.append("	              inner join operaciones ope on fgr.clave_rastreo = ope.numero_contrato ");
		   //and ope.id_propietario > 2	 
		   stringSqlQuery.append("	              INNER JOIN prospecto_operaciones poo ON ope.id_pros_oper = poo.id_pros_oper and poo.cve_status IN (7, 8, 19, 20, 23, 25)	 ");
		   stringSqlQuery.append("	              inner join cat_status_operacion cso on poo.cve_status = cso.cve_status	 ");
		   stringSqlQuery.append("	              inner join vw_pros_vehiculo_cotizacion vpvc on ope.id_pros_oper = vpvc.id_pros_oper	 ");
		   stringSqlQuery.append("	              inner join cotizaciones c on vpvc.id_cotizacion = c.id_cotizacion	 ");
		   stringSqlQuery.append("	               left outer join (SELECT a.id_oper,	 ");
		   stringSqlQuery.append("	                                      max(CASE WHEN a.NUMERO_RECIBO = 1 THEN add_months(a.FECHA_FIN + 1, -1)	 ");
		   stringSqlQuery.append("	                                          END) fecha_inicio, max(CASE WHEN a.NUMERO_RECIBO = 1 THEN a.FECHA_FIN + 1	 ");
		   stringSqlQuery.append("	                                          END) primer_exigible, max(a.FECHA_FIN + 1) ultimo_exigible	 ");
		   stringSqlQuery.append("	FROM amortizaciones a	 ");
		   stringSqlQuery.append("	                                 LEFT OUTER JOIN (SELECT ca.id_oper,	 ");
		   stringSqlQuery.append("	                                                        ca.numero_recibo,	 ");
		   stringSqlQuery.append("	                                                        SUM(NVL(ca.amortizacion,0))           capital,	 ");
		   stringSqlQuery.append("	                                                        SUM(NVL(ca.amortizacion,0) 	 ");
		   stringSqlQuery.append("	                                                        +NVL(ca.interes,0) + NVL(ca.iva, 0))  importe	 ");
		   stringSqlQuery.append("	                                                   FROM cobros_amortizacion ca	 ");
		   stringSqlQuery.append("	                                                  inner join det_cobros dc on ca.id_det_cobro = dc.id_det_cobro	 ");
		   stringSqlQuery.append("	                                                  inner join cobros c on dc.id_cobro = c.id_cobro	 ");
		   stringSqlQuery.append("	                                                  GROUP BY ca.id_oper, ca.numero_recibo) cobros_a	 ");
		   stringSqlQuery.append("	                                   ON a.id_oper = cobros_a.id_oper AND a.numero_recibo = cobros_a.numero_recibo	 ");
		   stringSqlQuery.append("	                                group by a.id_oper) am on ope.id_oper = am.id_oper	 "
		   		+ " group by am.fecha_inicio, "
		   		+ "                    fgr.id_garantia, fgr.clave_rastreo , "
		   		+ "                    poo.cve_status,cso.descripcion , "
		   		+ "                    ceil(months_between(am.ultimo_exigible,add_months(am.primer_exigible, -1))) ,"
		   		+ "                    ceil(months_between(am.ultimo_exigible,add_months(sysdate, 0))) ,"
		   		+ "                    add_months(am.fecha_inicio, c.plazo) , am.ultimo_exigible "
		   		+ " having count(fgr.id_garantia) = 1 " );
		   stringSqlQuery.append("	              ) CANCELA  ON CANCELA.CONTRA = OPE.NUMERO_CONTRATO	 ");
		   if(propietario != 0 )
			   stringSqlQuery.append("	     where ope.id_propietario = " + this.propietario.toString() +  " ");
		   else
			   stringSqlQuery.append("	     where ope.id_propietario > 2	 ");
		   stringSqlQuery.append("	 ORDER BY VAL_FACT_VEI.fch_firma, ope.numero_contrato desc	 ");
		
		}else{
			stringSqlQuery.append("    FROM operaciones ope  ");
			stringSqlQuery.append("   INNER JOIN prospecto_operaciones poo  ");
			stringSqlQuery.append("      ON ope.id_pros_oper = poo.id_pros_oper  ");

/*			stringSqlQuery.append("  AND to_date(to_char(ope.fecha_activacion, 'dd/mm/yyyy'), 'dd/mm/yyyy') > to_date('"
					+ fechaActivacion + "', 'dd/mm/yyyy') ");
	*/		
			stringSqlQuery.append("   inner join morales mo   ");
			stringSqlQuery.append("         ON TRIM(poo.rfc) = TRIM(mo.rfc)  ");
			stringSqlQuery.append("    inner JOIN prospecto pro  ");
			stringSqlQuery.append("      ON poo.id_pros_oper = pro.id_pros_oper  ");
			stringSqlQuery.append("     AND pro.tipo_accesorio = 9  ");
			stringSqlQuery.append("     AND pro.status_activo = 'S'  ");
			stringSqlQuery.append("     and pro.id_rol = 1   ");
			stringSqlQuery.append("    LEFT JOIN (SELECT ope.numero_contrato,  ");
			stringSqlQuery.append("                      ope.id_pros_oper,  ");
			stringSqlQuery.append("                      cot.fecha_inicio fch_firma,  ");
			stringSqlQuery.append("                      cot.valor_vehiculo valor_vehiculo,  ");
			stringSqlQuery.append("                      cot.plazo plazo,  ");
			stringSqlQuery.append("                      ADD_MONTHS(amo.fecha_fin + 1, NVL(cot.plazo - 1, 0)) fch_vto_cnto  ");
			stringSqlQuery.append("                 FROM operaciones ope  ");
			stringSqlQuery.append("                INNER JOIN prospecto_operaciones poo  ");
			stringSqlQuery.append("                   ON ope.id_pros_oper = poo.id_pros_oper  ");
			stringSqlQuery.append("                INNER JOIN prospecto pro  ");
			stringSqlQuery.append("                   ON poo.id_pros_oper = pro.id_pros_oper  ");
			stringSqlQuery.append("                  AND pro.tipo_accesorio = 8  ");
			stringSqlQuery.append("                  AND pro.status_activo = 'S'  ");
			stringSqlQuery.append("                INNER JOIN cotizaciones cot  ");
			stringSqlQuery.append("                   ON pro.id_accesorio = cot.id_cotizacion  ");
			stringSqlQuery.append("                INNER JOIN amortizaciones amo  ");
			stringSqlQuery.append("                   ON ope.id_oper = amo.id_oper  ");
			stringSqlQuery.append("                  AND amo.numero_recibo = 1) VAL_FACT_VEI      ");
			stringSqlQuery.append("      ON ope.numero_contrato = VAL_FACT_VEI.numero_contrato  ");
			stringSqlQuery.append("      inner join (select ij.folio_mercantil, pro.id_pros_oper  ");
			stringSqlQuery.append("                  from inf_juridica ij  ");
			stringSqlQuery.append("                  inner join prospecto pro  ");
			stringSqlQuery.append("                  on ij.id_inf_juridica = pro.id_accesorio  ");
			stringSqlQuery.append("                  where tipo_persona = 2 and id_rol =1 and tipo_accesorio = 12   ");
			stringSqlQuery.append("      ) INFO_JURIDICA      ");
			stringSqlQuery.append("      ON INFO_JURIDICA.ID_PROS_OPER = poo.id_pros_oper  ");
			stringSqlQuery.append("  INNER JOIN (select v.id_pros_oper,   ");
			stringSqlQuery.append("                      SUM(case when coa.id_accesorio_financiado = 5    ");
			stringSqlQuery.append("                            then '' || t.monto || ''   ");
			stringSqlQuery.append("                            else'0.0'   ");
			stringSqlQuery.append("                      end) LOCALIZADOR,   ");
			stringSqlQuery.append("                      SUM(case when coa.id_accesorio_financiado = 6    ");
			stringSqlQuery.append("                            then t.monto   ");
			stringSqlQuery.append("                            else 0.0   ");
			stringSqlQuery.append("                      end) GARANTIA_EXTENDIDA,   ");
			stringSqlQuery.append("                      SUM(case when coa.id_accesorio_financiado = 7    ");
			stringSqlQuery.append("                            then t.monto   ");
			stringSqlQuery.append("                            else 0.0   ");
			stringSqlQuery.append("                      end) ACCESORIOS   ");
			stringSqlQuery.append("               from vw_pros_vehiculo_cotizacion v   ");
			stringSqlQuery.append("               inner join residencia_movtos_cotizacion t   ");
			stringSqlQuery.append("                     on v.id_cotizacion = t.id_cotizacion   ");
			stringSqlQuery.append("               inner join CAT_OPCIONES_ACCESORIOS coa   ");
			stringSqlQuery.append("                   on t.id_opcion_accesorio = coa.id_opcion_accesorio   ");
			stringSqlQuery.append("               inner join cat_accesorios_financiados caf   ");
			stringSqlQuery.append("                   on coa.id_accesorio_financiado =   ");
			stringSqlQuery.append("                      caf.id_accesorio_financiado   ");
			stringSqlQuery.append("               group by v.id_pros_oper) MONTOS   ");
			stringSqlQuery.append("      on MONTOS.id_pros_oper = ope.id_pros_oper   ");
		    stringSqlQuery.append("	 INNER JOIN (select ope.id_oper,	 ");
		    stringSqlQuery.append("	                    am.fecha_inicio,	 ");
		    stringSqlQuery.append("	                    fgr.id_garantia,	 ");
		    stringSqlQuery.append("	                    ope.numero_contrato ,	 ");
		    stringSqlQuery.append("	                    poo.cve_status,	 ");
		    stringSqlQuery.append("	                    cso.descripcion desc_estatus,	 ");
		    stringSqlQuery.append("	                    ceil(months_between(am.ultimo_exigible,	 ");
		    stringSqlQuery.append("	                                        add_months(am.primer_exigible, -1))) plazo_actual,	 ");
		    stringSqlQuery.append("	                    ceil(months_between(am.ultimo_exigible,	 ");
		    stringSqlQuery.append("	                                        add_months(sysdate, 0))) plazo_restante,	 ");
		    stringSqlQuery.append("	                    add_months(am.fecha_inicio, c.plazo) vencimiento_originacion,	 ");
		    stringSqlQuery.append("	                    am.ultimo_exigible vencimiento_actual	 ");
		    stringSqlQuery.append("	               from FMATF_T_GARANTIA_RUGM fgr	 ");
		    stringSqlQuery.append("	              inner join operaciones ope	 ");
		    stringSqlQuery.append("	                 on fgr.clave_rastreo = ope.numero_contrato	 ");
//		    stringSqlQuery.append("	                 and ope.id_propietario > 2	 ");
		    stringSqlQuery.append("	              INNER JOIN prospecto_operaciones poo	 ");
		    stringSqlQuery.append("	                 ON ope.id_pros_oper = poo.id_pros_oper	 ");
		    stringSqlQuery.append("	                and poo.cve_status IN (7, 8, 19, 20, 23, 25)	 ");
		    stringSqlQuery.append("	              inner join cat_status_operacion cso	 ");
		    stringSqlQuery.append("	                 on pOo.cve_status = cso.cve_status	 ");
		    stringSqlQuery.append("	              inner join vw_pros_vehiculo_cotizacion vpvc	 ");
		    stringSqlQuery.append("	                 on ope.id_pros_oper = vpvc.id_pros_oper	 ");
		    stringSqlQuery.append("	              inner join cotizaciones c	 ");
		    stringSqlQuery.append("	                 on vpvc.id_cotizacion = c.id_cotizacion	 ");
		    stringSqlQuery.append("	               left outer join (SELECT a.id_oper,	 ");
		    stringSqlQuery.append("	                                      max(CASE	 ");
		    stringSqlQuery.append("	                                            WHEN a.NUMERO_RECIBO = 1 THEN	 ");
		    stringSqlQuery.append("	                                             add_months(a.FECHA_FIN + 1, -1)	 ");
		    stringSqlQuery.append("	                                          END) fecha_inicio,	 ");
		    stringSqlQuery.append("	                                      max(CASE	 ");
		    stringSqlQuery.append("	                                            WHEN a.NUMERO_RECIBO = 1 THEN	 ");
		    stringSqlQuery.append("	                                             a.FECHA_FIN + 1	 ");
		    stringSqlQuery.append("	                                          END) primer_exigible,	 ");
		    stringSqlQuery.append("	                                      max(a.FECHA_FIN + 1) ultimo_exigible	 ");
		    stringSqlQuery.append("	                                 FROM amortizaciones a	 ");
		    stringSqlQuery.append("	                                 LEFT OUTER JOIN (SELECT ca.id_oper,	 ");
		    stringSqlQuery.append("	                                                        ca.numero_recibo,	 ");
		    stringSqlQuery.append("	                                                        SUM(NVL(ca.amortizacion,0))           capital,	 ");
		    stringSqlQuery.append("	                                                        SUM(NVL(ca.amortizacion,0) 	 ");
		    stringSqlQuery.append("	                                                        +NVL(ca.interes,0) + NVL(ca.iva, 0))  importe	 ");
		    stringSqlQuery.append("	                                                   FROM cobros_amortizacion ca	 ");
		    stringSqlQuery.append("	                                                  inner join det_cobros dc	 ");
		    stringSqlQuery.append("	                                                     on ca.id_det_cobro =	 ");
		    stringSqlQuery.append("	                                                        dc.id_det_cobro	 ");
		    stringSqlQuery.append("	                                                  inner join cobros c	 ");
		    stringSqlQuery.append("	                                                     on dc.id_cobro =	 ");
		    stringSqlQuery.append("	                                                        c.id_cobro	 ");
		    stringSqlQuery.append("	                                                  GROUP BY ca.id_oper,	 ");
		    stringSqlQuery.append("	                                                           ca.numero_recibo) cobros_a	 ");
		    stringSqlQuery.append("	                                   ON a.id_oper = cobros_a.id_oper	 ");
		    stringSqlQuery.append("	                                  AND a.numero_recibo =	 ");
		    stringSqlQuery.append("	                                      cobros_a.numero_recibo	 ");
		    stringSqlQuery.append("	                                group by a.id_oper) am	 ");
		    stringSqlQuery.append("	                 on ope.id_oper = am.id_oper	 "
			   		+ " group by ope.id_oper, am.fecha_inicio,"
			   		+ "                    fgr.id_garantia, ope.numero_contrato , "
			   		+ "                    poo.cve_status,cso.descripcion , "
			   		+ "                    ceil(months_between(am.ultimo_exigible,add_months(am.primer_exigible, -1))) ,"
			   		+ "                    ceil(months_between(am.ultimo_exigible,add_months(sysdate, 0))) ,"
			   		+ "                    add_months(am.fecha_inicio, c.plazo) , am.ultimo_exigible "
			   		+ " having count(fgr.id_garantia) = 1 " );
		    stringSqlQuery.append("	              ) CANCELA	 ");
		    stringSqlQuery.append("	    ON CANCELA.numero_contrato = OPE.NUMERO_CONTRATO	 ");
//		    stringSqlQuery.append("	 --    and cancela.id_oper = ope.id_oper	 ");
			   if(propietario != 0 )
				   stringSqlQuery.append("	     where ope.id_propietario = " + this.propietario.toString() +  " ");
			   else
				   stringSqlQuery.append("	     where ope.id_propietario > 2	 ");
		    stringSqlQuery.append("	 ORDER BY VAL_FACT_VEI.fch_firma, ope.numero_contrato desc	 ");
	
		}
			
		System.out.println(stringSqlQuery.toString());
	}

}