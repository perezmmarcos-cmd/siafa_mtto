package finanmadrid.persistencia.filters.regulatorios.rug;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportesCIBanco.SqlDatosRepRUG;

/**
 * Regresa los contratos activados a partir de la fecha que se pasa como parametro.
 * 
 * 
 * @author mpm 
 * @version 1.0 12/02/2014
 * 
 * 
 */
public class RugSqlReporteFilter extends SqlFilter {

	private boolean fisica;
	private String fechaInicioAct;
	private String fechaFinAct;
	private Integer statusInscripcion;
	
	public RugSqlReporteFilter(Integer status, String fechaInicioAct, String fechaFinAct, boolean fisica) {
		this.statusInscripcion = status;
		this.fechaInicioAct = fechaInicioAct;
		this.fechaFinAct = fechaFinAct;
		this.fisica = fisica;
	}

	
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		
        stringSqlQuery.append(" SELECT to_number(ope.numero_contrato) contrato,    ");
        stringSqlQuery.append("        TO_CHAR(ope.fecha_activacion, 'DD/MM/YYYY') fecha_activacion,           ");
        
        if(fisica){
            stringSqlQuery.append("        TRIM(fis.nombre) nombre,    ");
            stringSqlQuery.append("        TRIM(fis.paterno) apellido_paterno,    ");
            stringSqlQuery.append("        TRIM(fis.materno) apellido_materno,    ");        	
            stringSqlQuery.append("        '' razon_social,    ");
        }else{
            stringSqlQuery.append("        '' nombre,    ");
            stringSqlQuery.append("        '' apellido_paterno,    ");
            stringSqlQuery.append("        '' apellido_materno,    ");             	
        	stringSqlQuery.append("        mo.razon_social razon_social, ");	
        }
        
        stringSqlQuery.append("        cso.descripcion estatus_credito,    ");
        stringSqlQuery.append("        m_financiado.monto  importe_financiado,   ");
//        stringSqlQuery.append("        VAL_FACT_VEI.valor_vehiculo valor_vehiculo,   ");
        stringSqlQuery.append("        VAL_FACT_VEI.valor_vehiculo + MONTOS.ACCESORIOS +     ");
        stringSqlQuery.append("        MONTOS.LOCALIZADOR+ MONTOS.GARANTIA_EXTENDIDA   valor_Garantia ,    ");
        stringSqlQuery.append("        vehi.descVehiculo desc_vehiculo,    ");
        stringSqlQuery.append("        case when ope.id_propietario  = 1 then 'FINANMADRID' else (    ");
        stringSqlQuery.append("             case when ope.id_propietario  > 1 AND ope.id_propietario <80 then 'CIBANCO' ELSE 'MULTIVA' END  ) END PROPIETARIO ,           ");
        stringSqlQuery.append("        nvl(GAR.id_garantia,null) folio_RUG ,     ");
        stringSqlQuery.append("        nvl(GAR.fecha_insc,null) fecha_inscripcion,    ");
        stringSqlQuery.append("        nvl(to_char(GAR.DESC_STATUS_GARANTIA ),'NO INSCRITO') ESTATUS_RUG,    ");
        stringSqlQuery.append("		   nvl(GAR.STATUS_GARANTIA,0) STATUS_GARANTIA,    ");
        stringSqlQuery.append("		   nvl(GAR.id_garantia,0) id_garantia    ");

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
		query.addEntity(SqlDatosRepRUG.class);
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
        stringSqlQuery.append("   FROM operaciones ope    ");
        stringSqlQuery.append("  INNER JOIN prospecto_operaciones poo    ");
        stringSqlQuery.append("     ON ope.id_pros_oper = poo.id_pros_oper    ");
        
        stringSqlQuery.append("    AND to_date(to_char(ope.fecha_activacion, 'dd/mm/yyyy'), 'dd/mm/yyyy') between    ");
        stringSqlQuery.append("        to_date('"+this.fechaInicioAct+"', 'dd/mm/yyyy') and to_date('"+this.fechaFinAct+"', 'dd/mm/yyyy')    ");
        
        stringSqlQuery.append("  inner join cat_status_operacion cso    ");
        stringSqlQuery.append("     on poo.cve_status = cso.cve_status    ");
        
        
        if(fisica){
        	stringSqlQuery.append("  INNER JOIN fisicas fis    ");
            stringSqlQuery.append("     ON TRIM(poo.rfc) = TRIM(fis.rfc)    ");	
        }else{
        	stringSqlQuery.append("  inner join morales mo    ");
            stringSqlQuery.append("     ON TRIM(poo.rfc) = TRIM(mo.rfc)      ");	
        }
        
        stringSqlQuery.append("   LEFT JOIN prospecto pro    ");
        stringSqlQuery.append("     ON poo.id_pros_oper = pro.id_pros_oper    ");
        stringSqlQuery.append("    AND pro.tipo_accesorio = 14    ");
        stringSqlQuery.append("    AND pro.status_activo = 'S'    ");
        stringSqlQuery.append("   LEFT JOIN (SELECT ope.numero_contrato,    ");
        stringSqlQuery.append("                     cot.valor_vehiculo valor_vehiculo    ");
        stringSqlQuery.append("                FROM operaciones ope    ");
        stringSqlQuery.append("               INNER JOIN prospecto_operaciones poo    ");
        stringSqlQuery.append("                  ON ope.id_pros_oper = poo.id_pros_oper    ");
        stringSqlQuery.append("               INNER JOIN prospecto pro    ");
        stringSqlQuery.append("                  ON poo.id_pros_oper = pro.id_pros_oper    ");
        stringSqlQuery.append("                 AND pro.tipo_accesorio = 8     ");
        stringSqlQuery.append("                 AND pro.status_activo = 'S'    ");
        stringSqlQuery.append("               INNER JOIN cotizaciones cot    ");
        stringSqlQuery.append("                  ON pro.id_accesorio = cot.id_cotizacion    ");
        stringSqlQuery.append("               INNER JOIN amortizaciones amo    ");
        stringSqlQuery.append("                  ON ope.id_oper = amo.id_oper    ");
        stringSqlQuery.append("                 AND amo.numero_recibo = 1) VAL_FACT_VEI    ");
        stringSqlQuery.append("     ON ope.numero_contrato = VAL_FACT_VEI.numero_contrato    ");
        stringSqlQuery.append("  INNER JOIN (select v.id_pros_oper,    ");
        stringSqlQuery.append("                     SUM(case when coa.id_accesorio_financiado = 5     ");
        stringSqlQuery.append("                           then '' || t.monto || ''    ");
        stringSqlQuery.append("                           else'0.0'    ");
        stringSqlQuery.append("                     end) LOCALIZADOR,    ");
        stringSqlQuery.append("                     SUM(case when coa.id_accesorio_financiado = 6     ");
        stringSqlQuery.append("                           then t.monto    ");
        stringSqlQuery.append("                           else 0.0    ");
        stringSqlQuery.append("                     end) GARANTIA_EXTENDIDA,    ");
        stringSqlQuery.append("                     SUM(case when coa.id_accesorio_financiado = 7     ");
        stringSqlQuery.append("                           then t.monto    ");
        stringSqlQuery.append("                           else 0.0    ");
        stringSqlQuery.append("                     end) ACCESORIOS    ");
        stringSqlQuery.append("              from vw_pros_vehiculo_cotizacion v    ");
        stringSqlQuery.append("              inner join residencia_movtos_cotizacion t    ");
        stringSqlQuery.append("                    on v.id_cotizacion = t.id_cotizacion    ");
        stringSqlQuery.append("              inner join CAT_OPCIONES_ACCESORIOS coa    ");
        stringSqlQuery.append("                  on t.id_opcion_accesorio = coa.id_opcion_accesorio    ");
        stringSqlQuery.append("              inner join cat_accesorios_financiados caf    ");
        stringSqlQuery.append("                  on coa.id_accesorio_financiado =    ");
        stringSqlQuery.append("                     caf.id_accesorio_financiado    ");
        stringSqlQuery.append("              group by v.id_pros_oper) MONTOS    ");
        stringSqlQuery.append("     on MONTOS.id_pros_oper = ope.id_pros_oper    ");
        stringSqlQuery.append("  inner join (select vpvc.id_pros_oper,    ");
        stringSqlQuery.append("                     cam.descripcion ||' '|| cm.descripcion    ||' '|| TO_CHAR(vh.anio) descVehiculo    ");
        stringSqlQuery.append("                from VEHICULOS vh    ");
        stringSqlQuery.append("               inner join vw_pros_vehiculo_cotizacion vpvc    ");
        stringSqlQuery.append("                  on vpvc.id_vehiculo = vh.id_vehiculo    ");
        stringSqlQuery.append("               inner join cat_modelos cm    ");
        stringSqlQuery.append("                  on cm.cve_modelo = vh.cve_modelo    ");
        stringSqlQuery.append("                 and cm.cve_marca = vh.cve_marca    ");
        stringSqlQuery.append("                 and cm.cve_ramo = vh.cve_ramo    ");
        stringSqlQuery.append("                 and cm.anio = vh.anio    ");
        stringSqlQuery.append("               inner join cat_marcas cam    ");
        stringSqlQuery.append("                  on cam.cve_marca = vh.cve_marca    ");
        stringSqlQuery.append("              ) vehi    ");
        stringSqlQuery.append("     on vehi.id_pros_oper = ope.id_pros_oper    ");
        stringSqlQuery.append("     inner join (select ID_PROS_OPER , monto            ");
        stringSqlQuery.append("                 from VW_MONTO_FINANCIADO     ");
        stringSqlQuery.append("     ) m_financiado    ");
        stringSqlQuery.append("     on  m_financiado.id_pros_oper = ope.id_pros_oper    ");
        stringSqlQuery.append("  left  join (    ");
        stringSqlQuery.append("             select fgr.clave_rastreo, fgr.id_garantia, TO_CHAR(fgr.fecha_asiento, 'DD/MM/YYYY') fecha_insc , "
        					 +"						fgr.STATUS_GARANTIA, "
        					 + "                   case when fgr.STATUS_GARANTIA = 2 then   'CANCELADO' else 'INSCRITO' end DESC_STATUS_GARANTIA      ");
        stringSqlQuery.append("             from Fmatf_t_Garantia_Rugm fgr     ");
        stringSqlQuery.append("  ) GAR    ");
        stringSqlQuery.append("  ON GAR.clave_rastreo = ope.numero_contrato    ");
        
        stringSqlQuery.append("  where poo.cve_status IN (7, 8, 19, 20, 23, 25,58,9,18,21,24)    ");
        if(this.statusInscripcion==1 || this.statusInscripcion==2){
        	stringSqlQuery.append("     and STATUS_GARANTIA = " + this.statusInscripcion.toString() + " ");
        }else if(this.statusInscripcion==3){
            	stringSqlQuery.append("  AND ope.numero_contrato  NOT IN    ");
                stringSqlQuery.append("        (select clave_rastreo from Fmatf_t_Garantia_Rugm)     ");	
        }else{
        	stringSqlQuery.append("     and STATUS_GARANTIA in (1,2) ");        	
        }
        	
        stringSqlQuery.append(" ORDER BY OPE.NUMERO_CONTRATO DESC    ");
        
//		System.out.println(stringSqlQuery.toString());
	}

}