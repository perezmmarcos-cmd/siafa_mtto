package finanmadrid.persistencia.filters.regulatorios.cnbv;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlReporte442;

/**
 * 
 * @author mpm
 *
 */

public class Reporte442SqlFilter extends SqlFilter {
	
	private Long periodo;

	public Reporte442SqlFilter(Long periodo) {
		super();
		this.periodo = periodo;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		 
		stringSqlQuery.append("SELECT 442 c01_Clave_Formulario  ");
		stringSqlQuery.append(", rownum c02_Numero_Secuencia  ");
		stringSqlQuery.append(", vcp.id_persona || decode(vcp.tp,1,'F','M') c03_Identificador_Acreditado  ");
		stringSqlQuery.append(", decode(vcp.tp,2,'_','') || vcp.rfc c04_RFC  ");
		stringSqlQuery.append(", CASE WHEN vcp.TP = 1 THEN vcp.PATERNO || ' ' || vcp.MATERNO || ' ' || vcp.NOMBRE else FMATF_F_QUITAR_PALABRA_RSOCIAL(vcp.NOMBRE) END c05_Nombre_Acreditado ");
		stringSqlQuery.append(", CASE WHEN vcp.TP = 1 THEN vcp.PATERNO || ' ' || vcp.MATERNO || ' ' || vcp.NOMBRE else FMATF_F_QUITAR_PALABRA_RSOCIAL(vcp.NOMBRE) END c06_Gpo_Riesgo_Comun_Pertenece ");
		stringSqlQuery.append(", 8 c07_Tipo_Acreditado  ");
		stringSqlQuery.append(", CASE WHEN trim(vcp.rfc) is not null then 2 else 1 END c08_Per_Juridica ");
		stringSqlQuery.append(", CASE WHEN trim(vcp.rfc) is not null then 10 else 11 END c09_Sector_Economico ");
		stringSqlQuery.append(", DACEC.Act_Economica c10_Actividad_Economica  ");
		stringSqlQuery.append(", CASE WHEN DACEC.Num_Emp_Acreditado is not null then DACEC.Num_Emp_Acreditado else 1 END c11_Num_Empleados ");
		stringSqlQuery.append(", CASE WHEN ROUND(DACEC.Ing_Bru_Acreditado, 0) is not null then ROUND(DACEC.Ing_Bru_Acreditado, 0) else round(nvl(DAFEC.Ing_Bru_Acreditado_Fis,0),0) END c12_Ingresos_brutos ");
		stringSqlQuery.append(", nvl(CCECP.localidad,0) c13_Localidad  ");
		//stringSqlQuery.append(", CASE when BUR.NUM_BURO is not null then BUR.NUM_BURO else 0 END c14_Num_Consulta_Buro  ");			
		stringSqlQuery.append(", null c14_Num_Consulta_Buro  ");
		stringSqlQuery.append(", 2 c15_Tipo_Alta_Credito  ");
		stringSqlQuery.append(", 6 c16_Carac_Dispo_Credito  ");
		stringSqlQuery.append(", ope.numero_contrato c17_Ident_Credito  ");
		stringSqlQuery.append(", trim(ope.identificador_cnbv) || case when length(to_char(ope.consecutivo_cnbv)) < 4 then lpad(to_char(ope.consecutivo_cnbv),3,'0') else to_char(ope.consecutivo_cnbv) end  c18_Ident_Credito_CNBV  ");
		stringSqlQuery.append(", 0 c19_Ident_Agrup_Asignado  ");
		stringSqlQuery.append(", '22' c20_Destino_Credito  ");
		stringSqlQuery.append(", ROUND( NVL(vmf.monto, 0) - NVL(rmc.monto, 0), 0) c21_Monto_Credito  ");
		stringSqlQuery.append(", 0 c22_Deno_Credito  ");
		stringSqlQuery.append(", TO_CHAR(FCH_ULT_CRE.fecha_ult_cred, 'YYYYMM') c23_Fecha_Vto_credito  ");
		stringSqlQuery.append(", 5 c24_Per_Pagos_Cap  ");
		stringSqlQuery.append(", 5 c25_Per_Pagos_Int  ");
		stringSqlQuery.append(", 600 c26_Tasa_Referencia  ");
		stringSqlQuery.append(", 0 c27_Ajuste_Tasa_Ref  ");
		stringSqlQuery.append(", 0 c28_Frec_Rev_Tasa  ");
		stringSqlQuery.append(", 0 c29_Monto_Apoyo  ");
		stringSqlQuery.append(", 0 c30_Inst_Banca_Desa  ");
		stringSqlQuery.append(", ROUND( NVL(rmc.monto, 0), 0) c31_Monto_Com_Grabadas ");
		stringSqlQuery.append(", 100 c32_Por_Tot_Cubierto_Cred  ");
		stringSqlQuery.append(", 0 c33_Porc_cubierto_garant_fond ");
		stringSqlQuery.append(", 0 c34_Fondo_fomento  ");
		stringSqlQuery.append(", 0 c35_Por_cubierto_por_aval  ");
		stringSqlQuery.append(", 3 c36_Tipo_garantia  ");
		stringSqlQuery.append(", CCECP.ciudad c37_ciudad ");
		stringSqlQuery.append(", CCECP.estado c38_estado ");
		stringSqlQuery.append(", vfpc.id_periodo c39_Periodo ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from operaciones ope  ");
		stringSqlQuery.append("inner join prospecto_operaciones poo ON ope.id_pros_oper = poo.id_pros_oper and poo.cve_status in (7,8,19,20,23,25)  ");
		stringSqlQuery.append("left join fisicas fis ON TRIM(poo.rfc) = TRIM(fis.rfc) AND fis.actividad_empresarial = 1  ");
		stringSqlQuery.append("inner join vw_clientes_prospecto vcp on poo.id_pros_oper = vcp.ID_PROS_OPER and (vcp.tp = 2 or (vcp.tp = 1 and fis.actividad_empresarial = 1 ))      ");
		stringSqlQuery.append("INNER JOIN prospecto pro ON poo.id_pros_oper = pro.id_pros_oper AND pro.tipo_accesorio = 8 AND pro.status_activo = 'S' ");
		stringSqlQuery.append("INNER JOIN cotizaciones cot ON pro.id_accesorio = cot.id_cotizacion  ");
		stringSqlQuery.append("left join VW_MONTO_FINANCIADO vmf on ope.id_pros_oper = vmf.id_pros_oper ");
		stringSqlQuery.append("left join residencia_movtos_cotizacion rmc ON cot.id_cotizacion  = rmc.id_cotizacion AND rmc.id_opcion_accesorio = 4   ");
		stringSqlQuery.append("left join vw_fecha_periodo_conta vfpc on vfpc.id_periodo = :periodo ");
		stringSqlQuery.append("LEFT JOIN ( ");
		//----------------------- Actividad economica, Ingresos brutos y Numero de empleados ------------------------   
		stringSqlQuery.append("		SELECT pro.id_pros_oper, pro.id_persona   ");
		stringSqlQuery.append(" 	, cnbv.idactcnbv Act_Economica   ");
		stringSqlQuery.append(" 	, iem.num_empleados Num_Emp_Acreditado   ");
		stringSqlQuery.append(" 	, cba.clave_banxico ");
		stringSqlQuery.append(" 	, iem.facturacion_ultimo_ejercicio Ing_Bru_Acreditado   ");
		stringSqlQuery.append(" 	FROM prospecto pro   ");
		stringSqlQuery.append(" 	inner JOIN inf_economica_moral iem ON pro.id_accesorio = iem.id_iem   ");
		stringSqlQuery.append(" 	INNER JOIN cat_claves_banxico cba ON iem.cve_clave_banxico = cba.cve_clave_banxico   ");
		stringSqlQuery.append(" 	left join ( ");
		stringSqlQuery.append("    		select abc.cve_clave_banxico, max(abc.idactcnbv) idactcnbv ");
		stringSqlQuery.append("    		from FMATF_T_ACTECO_BANXICO_CNBV abc  ");
		stringSqlQuery.append("    		group by abc.cve_clave_banxico ");
		stringSqlQuery.append(" 	) cnbv on cba.cve_clave_banxico = cnbv.cve_clave_banxico  ");
		stringSqlQuery.append(" 	where pro.tipo_persona = 2 AND pro.tipo_accesorio = 15 AND pro.id_rol = 1 AND pro.status_activo = 'S' ");
		stringSqlQuery.append(") DACEC ON ope.id_pros_oper = DACEC.id_pros_oper and vcp.id_persona = DACEC.id_persona and vcp.tp = 2       ");
		stringSqlQuery.append("left JOIN ( ");
		// --------------------------- Personas físicas con Actividad Empresarial --------------------------------  
		stringSqlQuery.append("      SELECT pro.id_pros_oper, pro.id_persona ");
		stringSqlQuery.append("      ,case when ief.ingreso_fijo <> 0 then ief.ingreso_fijo * 12 else ief.ingreso_bien_raiz * 12 end Ing_Bru_Acreditado_Fis  ");
		stringSqlQuery.append("      FROM prospecto pro  ");
		stringSqlQuery.append("      LEFT JOIN inf_economica_fisica  ief ON pro.id_accesorio  = ief.id_ief  ");
		stringSqlQuery.append("      WHERE pro.tipo_persona = 1 AND pro.tipo_accesorio  = 6 AND pro.id_rol = 1 AND pro.status_activo  = 'S'  ");
		stringSqlQuery.append("             ");
		stringSqlQuery.append(")  DAFEC ON ope.id_pros_oper = DAFEC.id_pros_oper and vcp.id_persona = DAFEC.id_persona and vcp.tp = 1 ");
		stringSqlQuery.append("LEFT JOIN ( ");
		// ------------------------------- Ciudad, Estado y CP por persona Moral -----------------------------------         
		stringSqlQuery.append("     SELECT vpdp.id_pros_oper, vpdp.id_persona           ");
		stringSqlQuery.append("     ,nvl(ciu.localidad_cnbv, 0)  localidad  ");
		stringSqlQuery.append("     ,dom.calle || ' No. ' || dom.numero_ext calle   ");
		stringSqlQuery.append("     ,dom.numero_int  interior  ");
		stringSqlQuery.append("     ,CASE WHEN cp.asenta IS NOT NULL THEN cp.asenta ELSE dom.colonia END  colonia  ");
		stringSqlQuery.append("     , dom.cp  ciudad  ");
		stringSqlQuery.append("     , ces.cve_estado  estado  ");
		stringSqlQuery.append("     ,CASE WHEN cp.cp IS NOT NULL THEN cp.cp ELSE dom.cp END  cp  ");
		stringSqlQuery.append("     FROM  vw_pros_domicilio_persona vpdp  ");
		stringSqlQuery.append("     LEFT JOIN domicilios dom ON vpdp.id_domicilio = dom.id_domicilio  ");
		stringSqlQuery.append("     LEFT JOIN cat_estados ces ON dom.cve_estado  = ces.cve_estado  ");
		stringSqlQuery.append("     LEFT JOIN cat_ciudades ciu ON dom.cve_ciudad  = ciu.cve_ciudad AND dom.cve_estado  = ciu.cve_estado  ");
		stringSqlQuery.append("     LEFT JOIN cp cp ON cp.id_cp = fmatf_f_es_numerico(dom.colonia)  ");
		stringSqlQuery.append("            ");
		stringSqlQuery.append(")  CCECP ON ope.id_pros_oper = CCECP.id_pros_oper and vcp.id_persona = CCECP.id_persona              ");
		// ----------------------------- Número Autenticación ------------------------- 
//		stringSqlQuery.append("LEFT JOIN (  ");
//		stringSqlQuery.append("      SELECT p.id_pros_oper, ba.num_control_bc  NUM_BURO  ");
//		stringSqlQuery.append("      FROM prospecto p   ");
//		stringSqlQuery.append("      INNER JOIN buros_autenticados ba on ba.id_autenticacion = p.id_accesorio and p.tipo_accesorio = 11 and p.id_rol = 1 and p.status_activo = 'S'  ");
//		stringSqlQuery.append(") BUR on ope.id_pros_oper = bur.id_pros_oper       ");
		stringSqlQuery.append("LEFT JOIN ( ");
		//  -------------- Fecha exigible ultimo recibo de la operacion---------------------- 
		stringSqlQuery.append("     SELECT amo.id_oper ");
		stringSqlQuery.append("     , MAX(amo.fecha_fin + 1) fecha_ult_cred  ");
		stringSqlQuery.append("     FROM  amortizaciones amo ");
		stringSqlQuery.append("     GROUP BY amo.id_oper            ");
		stringSqlQuery.append(") FCH_ULT_CRE ON ope.id_oper = FCH_ULT_CRE.id_oper      ");
		
		
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" WHERE ope.id_propietario = 1  ");
		stringSqlQuery.append(" AND TRUNC(ope.fecha_activacion) BETWEEN vfpc.Fecha_inicio and vfpc.Fecha_fin ");
		stringSqlQuery.append("order by ope.fecha_activacion ");

	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("periodo", periodo);
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlReporte442.class);
	}

}
