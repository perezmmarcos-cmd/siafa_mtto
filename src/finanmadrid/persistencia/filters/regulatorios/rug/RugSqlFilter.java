package finanmadrid.persistencia.filters.regulatorios.rug;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlDatosInscripcion;

/**
 * Regresa los contratos activados a partir de la fecha que se pasa como parametro.
 * 
 * 
 * @author mpm 
 * @version 1.0 12/02/2014
 * 
 * 
 */
public class RugSqlFilter extends SqlFilter {

	private boolean fisica;
	private String fechaActivacion;
	
	public RugSqlFilter() {

	}

	public RugSqlFilter(boolean fisica, String fechaActivacion) {
		this.fisica = fisica;
		this.fechaActivacion = fechaActivacion;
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
									"       ,''  	 										  folio  			"
								+ "         ,poo.rfc rfc  ");
			stringSqlQuery.append("         ,TO_CHAR(ope.fecha_firma, 'DD/MM/YYYY')    fecha_celebracion  ");
			stringSqlQuery.append("         ,VAL_FACT_VEI.valor_vehiculo + MONTOS.ACCESORIOS + "
								+ "MONTOS.LOCALIZADOR+ MONTOS.GARANTIA_EXTENDIDA                      monto_maximo ");	          
			stringSqlQuery.append("         ,ope.numero_contrato                              acto_contrato      ");
			stringSqlQuery.append("         ,TO_CHAR(VAL_FACT_VEI.fch_vto_cnto, 'DD/MM/YYYY') fecha_terminacion  ");
			stringSqlQuery.append("         ,VAL_FACT_VEI.plazo                               plazo,              "
								+ "         datos_auto.serie, "
								+ "         datos_auto.anio, "
								+ "         datos_auto.marca, "
								+ "         datos_auto.modelo ");	
		}else{
			stringSqlQuery.append("  SELECT " +
									" 	     ''				                                  nombre   			 "+
									" 	    ,''                                				  apellido_paterno   "+
									" 	    ,''                                				  apellido_materno   "+
									" 	    ,''                                       		  CURP               "+
									"		,mo.razon_social									razon_social,  		");
			stringSqlQuery.append("         INFO_JURIDICA.FOLIO_MERCANTIL 						folio,  			"
								+ "         poo.rfc rfc,");
			stringSqlQuery.append("         TO_CHAR(ope.fecha_firma, 'DD/MM/YYYY') 		fecha_celebracion,  ");
			stringSqlQuery.append("         VAL_FACT_VEI.valor_vehiculo + MONTOS.ACCESORIOS + "
					+ "MONTOS.LOCALIZADOR+ MONTOS.GARANTIA_EXTENDIDA                      monto_maximo, ");			
			stringSqlQuery.append("         ope.numero_contrato 								acto_contrato,  	");
			stringSqlQuery.append("         TO_CHAR(VAL_FACT_VEI.fch_vto_cnto, 'DD/MM/YYYY') 	fecha_terminacion,  ");
			stringSqlQuery.append("         VAL_FACT_VEI.plazo 									plazo,  "
								+ "         datos_auto.serie, "
								+ "         datos_auto.anio, "
								+ "         datos_auto.marca, "
								+ "         datos_auto.modelo ");
		}
				
		//System.out.println(stringSqlQuery.toString());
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
		query.addEntity(SqlDatosInscripcion.class);
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		if(fisica){
			stringSqlQuery.append(" FROM       operaciones           ope  ");
			stringSqlQuery.append(" INNER JOIN prospecto_operaciones poo ON ope.id_pros_oper = poo.id_pros_oper AND to_date(to_char(ope.fecha_activacion, 'dd/mm/yyyy'), 'dd/mm/yyyy') > to_date('"
					+ this.fechaActivacion + "', 'dd/mm/yyyy') ");
			stringSqlQuery.append(" INNER JOIN fisicas               fis ON TRIM(poo.rfc)    = TRIM(fis.rfc)     ");
			stringSqlQuery.append("  LEFT JOIN prospecto             pro ON poo.id_pros_oper = pro.id_pros_oper AND  pro.tipo_accesorio = 14 AND  pro.status_activo = 'S'    ");
			// ------------------------------- CURP por contrato
			stringSqlQuery.append("  LEFT JOIN (SELECT  ope.numero_contrato   ");
			stringSqlQuery.append("                     ,ope.id_pros_oper     ");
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
			stringSqlQuery.append("      on MONTOS.id_pros_oper = ope.id_pros_oper  "
					+ " inner join  ("
					+ "        select hh.ID_PROS_OPER,"
					+ "               nvl(ve.serie, ' ') serie,"
					+ "               ve.anio, "
					+ "               cam.descripcion as marca, "
					+ "               camo.descripcion as modelo "
					+ "        from vw_pros_vehiculo_cotizacion hh "
					+ "         inner join vehiculos ve "
					+ "            on hh.id_vehiculo = ve.id_vehiculo "
					+ "         inner join cat_modelos camo "
					+ "            on ve.cve_modelo = camo.cve_modelo "
					+ "           and ve.cve_marca = camo.cve_marca "
					+ "           and ve.cve_ramo = camo.cve_ramo "
					+ "           and ve.anio = camo.anio "
					+ "         inner join cat_marcas cam "
					+ "            on ve.cve_marca = cam.cve_marca "
					+ "    ) datos_auto    "
					+ "    on datos_auto.id_pros_oper = ope.id_pros_oper ");
			// -------------------------------------------------------------------------------------------------------------
			stringSqlQuery.append(" WHERE   "); // -- 1 = Finanmadrid 2 = CI BANCO
			stringSqlQuery.append("     ope.id_propietario = 1 AND poo.cve_status IN (7, 8, 19, 20, 23, 25)  ");

			stringSqlQuery.append(" AND ope.numero_contrato not in ( ");
			stringSqlQuery.append(" select clave_rastreo from Fmatf_t_Garantia_Rugm)");
			stringSqlQuery.append(" ORDER BY VAL_FACT_VEI.fch_firma, ope.numero_contrato desc");
			//stringSqlQuery.append(" ORDER BY ope.numero_contrato");			
		}else{
			stringSqlQuery.append("    FROM operaciones ope  ");
			stringSqlQuery.append("   INNER JOIN prospecto_operaciones poo  ");
			stringSqlQuery.append("      ON ope.id_pros_oper = poo.id_pros_oper  ");

			stringSqlQuery.append("  AND to_date(to_char(ope.fecha_activacion, 'dd/mm/yyyy'), 'dd/mm/yyyy') > to_date('"
					+ fechaActivacion + "', 'dd/mm/yyyy') ");
			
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
			stringSqlQuery.append("      on MONTOS.id_pros_oper = ope.id_pros_oper  "
								+ " inner join  ("
								+ "        select hh.ID_PROS_OPER,"
								+ "               nvl(ve.serie, ' ') serie,"
								+ "               ve.anio, "
								+ "               cam.descripcion as marca, "
								+ "               camo.descripcion as modelo "
								+ "        from vw_pros_vehiculo_cotizacion hh "
								+ "         inner join vehiculos ve "
								+ "            on hh.id_vehiculo = ve.id_vehiculo "
								+ "         inner join cat_modelos camo "
								+ "            on ve.cve_modelo = camo.cve_modelo "
								+ "           and ve.cve_marca = camo.cve_marca "
								+ "           and ve.cve_ramo = camo.cve_ramo "
								+ "           and ve.anio = camo.anio "
								+ "         inner join cat_marcas cam "
								+ "            on ve.cve_marca = cam.cve_marca "
								+ "    ) datos_auto    "
								+ "    on datos_auto.id_pros_oper = ope.id_pros_oper ");	
			stringSqlQuery.append("   WHERE ope.id_propietario = 1  ");
			stringSqlQuery.append("     AND poo.cve_status IN (7, 8, 19, 20, 23, 25)  ");
			stringSqlQuery.append(" AND ope.numero_contrato not in ( ");
			stringSqlQuery.append(" select clave_rastreo from Fmatf_t_Garantia_Rugm)");
			
			stringSqlQuery.append("   ORDER BY ope.fecha_activacion,ope.numero_contrato desc  ");
		}
			
//		System.out.println(stringSqlQuery.toString());
	}

}