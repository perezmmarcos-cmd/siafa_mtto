package finanmadrid.persistencia.filters.regulatorios.cnbv;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlReporte04630468;

/**
 * 
 * @author MCHAVEZ
 *
 */

public class SqlReporte0468SqlFilter extends SqlFilter {
	
	private Long periodo;

	public SqlReporte0468SqlFilter(Long periodo) {
		super();
		this.periodo = periodo;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" select 468 REPORTE, ");
		stringSqlQuery.append(" rownum NUMERO_SECUENCIA, ");
		stringSqlQuery.append(" vcp.id_persona || decode(vcp.tp, 1, 'F', 'M') ID_ACREDITADO, ");
		stringSqlQuery.append(" decode(vcp.tp, 2, '_', '') || vcp.rfc RFC_ACREDITADO, ");
		stringSqlQuery.append(" vcp.tp TIPO_PERSONA, ");
		stringSqlQuery.append(" CASE WHEN vcp.TP = 1 THEN vcp.PATERNO || ' ' || vcp.MATERNO || ' ' || vcp.NOMBRE else FMATF_F_QUITAR_PALABRA_RSOCIAL(vcp.NOMBRE) END NOMBRE_ACREDITADO, ");
		stringSqlQuery.append(" CASE WHEN vcp.TP = 1 THEN 320 else 310 END TIPO_CARTERA, ");
		stringSqlQuery.append(" act.idactcnbv ACTIVIDAD_ECONOMICA, ");
		stringSqlQuery.append(" CASE WHEN vcp.TP = 1 THEN vcp.PATERNO || ' ' || vcp.MATERNO || ' ' || vcp.NOMBRE else FMATF_F_QUITAR_PALABRA_RSOCIAL(vcp.NOMBRE) END GRUPO_RIESGO, ");
		stringSqlQuery.append(" nvl(CCECP.localidad, 0) LOCALIDAD_ACREDITADO, ");
		stringSqlQuery.append(" CCECP.municipio MUNICIPIO_ACREDITADO, ");
		stringSqlQuery.append(" CCECP.estado ESTADO_ACREDITADO, ");
		stringSqlQuery.append(" 484 NACIONALIDAD_ACREDITADO, ");
		stringSqlQuery.append(" null NUMERO_CONSULTA, ");
		stringSqlQuery.append(" null CURP_ACREDITADO, ");
		stringSqlQuery.append(" null CLAVE_LEI, ");
		stringSqlQuery.append(" CASE WHEN DACEC.Num_Emp_Acreditado <= 10 THEN 1 WHEN DACEC.Num_Emp_Acreditado > 10 THEN 2 ELSE 1 END TAMANIO_ACREDITADO, ");
		stringSqlQuery.append(" 132 TIPO_ALTA_CREDITO, ");
		stringSqlQuery.append(" 9999 TIPO_PRODUCTO, ");
		stringSqlQuery.append(" 486 TIPO_OPERACION, ");
		stringSqlQuery.append(" 313 DESTINO_CREDITO, ");
		stringSqlQuery.append(" ope.numero_contrato ID_CREDITO_ASIG_SOC, ");
		stringSqlQuery.append(" trim(ope.identificador_cnbv) || case when length(to_char(ope.consecutivo_cnbv)) < 4 then lpad(to_char(ope.consecutivo_cnbv), 3, '0') else to_char(ope.consecutivo_cnbv) end ID_CREDITO_ASIG_CNBV, ");
		stringSqlQuery.append(" null ID_CREDITO_LINEA_GRUPAL, ");
		stringSqlQuery.append(" ROUND(NVL(vmf.monto, 0) - NVL(rmc.monto, 0), 0) MONTO_LINEA_CAP, ");
		stringSqlQuery.append(" ROUND(NVL(vmf.monto, 0) - NVL(rmc.monto, 0), 0) MONTO_LINEA_CAO, ");
		stringSqlQuery.append(" TO_CHAR(ope.fecha_firma, 'YYYYMM') FECHA_DISP_RECURSOS, ");
		stringSqlQuery.append(" TO_CHAR(FCH_ULT_CRE.fecha_ult_cred, 'YYYYMM') FECHA_VENC_LINEA_CREDITO, ");
		stringSqlQuery.append(" 0 MONEDA_LINEA_CREDITO, ");
		stringSqlQuery.append(" 101 FORMA_DISP, ");
		stringSqlQuery.append(" 1 LINEA_CREDITO, ");
		stringSqlQuery.append(" 1 PRELACION_PAGO, ");
		//stringSqlQuery.append(" rug.id_garantia NUMERO_REGISTRO_UNICO, ");
		stringSqlQuery.append(" CASE WHEN rug.id_garantia is null THEN 0 ELSE rug.id_garantia END NUMERO_REGISTRO_UNICO, ");
		stringSqlQuery.append(" CASE WHEN vcp.tp = 2 THEN 8 ELSE 10 END ACREDITADO_RELACIONADO, ");
		stringSqlQuery.append(" 0 CVE_INST_AGENCIA_EXT, ");
		stringSqlQuery.append(" 100 TASA_INTERES_LINEA_CREDITO, ");
		stringSqlQuery.append(" 0 DIF_TASA_REFERENCIADA, ");
		stringSqlQuery.append(" 110 OPER_DIF_TASA_REFERENCIADA, ");
		stringSqlQuery.append(" 0 FCIA_REVISION_TASA, ");
		stringSqlQuery.append(" 5 PERIOD_PAGOS_CAPITAL, ");
		stringSqlQuery.append(" 5 PERIOD_PAGO_INTERESES, ");
		stringSqlQuery.append(" 0 NUM_MESES_GRACIA_AMORT, ");
		stringSqlQuery.append(" 0 NUM_MESES_GRACIA_INTS, ");
		stringSqlQuery.append(" cta.comision_apertura COMISION_APERTURA_CT, ");
		stringSqlQuery.append(" ROUND(NVL(rmc.monto, 0), 0) COMISION_APERTURA_CM, ");
		stringSqlQuery.append(" null COMISION_DISP_CT, ");
		stringSqlQuery.append(" null COMISION_DISP_CM, ");
		stringSqlQuery.append(" cot.cat CAT_LINEA_CREDITO, ");
		stringSqlQuery.append(" vpaf.Auto MONTO_CREDITO_SIMPLE, ");
		stringSqlQuery.append(" null MONTO_PRIMAS_ANUALES, ");
		stringSqlQuery.append(" nvl(CCECP.localidad, 0) LOCAL_DESTINO_CRED, ");
		stringSqlQuery.append(" CCECP.municipio MUNICIPIO_DESTINO_CRED, ");
		stringSqlQuery.append(" CCECP.estado ESTADO_DESTINO_CRED, ");
		stringSqlQuery.append(" act.idactcnbv ACTIVIDAD_ECON_DESTINO_CRED ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" from operaciones ope ");
		stringSqlQuery.append(" inner join prospecto_operaciones poo ON ope.id_pros_oper = poo.id_pros_oper and poo.cve_status in (7, 8, 19, 20, 23, 25) ");
		//stringSqlQuery.append(" left join fisicas fis ON TRIM(poo.rfc) = TRIM(fis.rfc) AND fis.actividad_empresarial = 1 ");
		stringSqlQuery.append(" inner join vw_clientes_prospecto vcp on poo.id_pros_oper = vcp.ID_PROS_OPER ");
		stringSqlQuery.append(" left join vw_fecha_periodo_conta vfpc on vfpc.id_periodo = :periodo ");
		stringSqlQuery.append(" INNER JOIN prospecto pro ON poo.id_pros_oper = pro.id_pros_oper AND pro.tipo_accesorio = 8 AND pro.status_activo = 'S' ");
		stringSqlQuery.append(" INNER JOIN cotizaciones cot ON pro.id_accesorio = cot.id_cotizacion ");
		stringSqlQuery.append(" INNER JOIN condiciones_tarifa cta ON cot.id_condicion = cta.id_condicion ");
		stringSqlQuery.append(" left join VW_MONTO_FINANCIADO vmf on ope.id_pros_oper = vmf.id_pros_oper ");
		stringSqlQuery.append(" left join residencia_movtos_cotizacion rmc ON cot.id_cotizacion = rmc.id_cotizacion AND rmc.id_opcion_accesorio = 4 ");
		stringSqlQuery.append(" LEFT JOIN (SELECT pro.id_pros_oper, ");
		stringSqlQuery.append(" 	pro.id_persona, ");
		//stringSqlQuery.append(" 	cnbv.idactcnbv Act_Economica, ");
		stringSqlQuery.append(" 	iem.num_empleados Num_Emp_Acreditado, ");
		//stringSqlQuery.append(" 	cba.clave_banxico, ");
		//stringSqlQuery.append("     iem.facturacion_ultimo_ejercicio Ing_Bru_Acreditado, ");
		//stringSqlQuery.append("     pf.curp curp, ");
		stringSqlQuery.append("     pf.cve_nacionalidad nacionalidad_Acreditado ");
		stringSqlQuery.append("     FROM prospecto pro ");
		stringSqlQuery.append("     inner JOIN inf_economica_moral iem ON pro.id_accesorio = iem.id_iem ");
		/*stringSqlQuery.append("     INNER JOIN cat_claves_banxico cba ON iem.cve_clave_banxico = cba.cve_clave_banxico ");
		stringSqlQuery.append("     left join (select abc.cve_clave_banxico, ");
		stringSqlQuery.append(" 	    max(abc.idactcnbv) idactcnbv ");
		stringSqlQuery.append("         from FMATF_T_ACTECO_BANXICO_CNBV abc ");
		stringSqlQuery.append("         group by abc.cve_clave_banxico) cnbv ");
		stringSqlQuery.append("     on cba.cve_clave_banxico = cnbv.cve_clave_banxico "); */
		stringSqlQuery.append("     LEFT JOIN prospectos_fisicos pf ON pf.id_pros_fisico = pro.id_accesorio ");
		stringSqlQuery.append("     where pro.tipo_persona = 2 AND pro.tipo_accesorio = 15 AND pro.id_rol = 1 AND pro.status_activo = 'S') DACEC ");
		stringSqlQuery.append(" 	ON ope.id_pros_oper = DACEC.id_pros_oper and vcp.id_persona = DACEC.id_persona ");
		stringSqlQuery.append("    LEFT JOIN (select vcp.ID_PROS_OPER ");
		stringSqlQuery.append(" 		             , vcp.nombre ");
		stringSqlQuery.append("    					 , case when vcp.tp = 2 then act.nombre_banxico else act2.nombre_banxico end actividad ");
		stringSqlQuery.append("    					 , case when vcp.tp = 2 then act.clave_banxico else act2.clave_banxico end clave_banxico ");
		stringSqlQuery.append(" 		             , cnbv.idactcnbv ");
		stringSqlQuery.append(" 		             from vw_clientes_prospecto vcp ");
		stringSqlQuery.append(" 		             inner join prospecto_operaciones po on vcp.id_pros_oper = po.id_pros_oper and po.cve_status in (7,8,19,20,23,25) ");
		stringSqlQuery.append(" inner join operaciones op on po.id_pros_oper = op.id_pros_oper and op.id_tipo_cartera = 2 and op.id_propietario = 1 ");
		stringSqlQuery.append(" left outer join ( ");
		stringSqlQuery.append(" 	select vcp.ID_PROS_OPER, vcp.id_persona, t.cve_clave_banxico, ctb.tipo_banxico,t.clave_banxico, t.nombre_banxico "); 
		stringSqlQuery.append(" 	from vw_clientes_prospecto vcp ");
		stringSqlQuery.append(" 	left outer join prospecto p on vcp.id_pros_oper = p.id_pros_oper and p.tipo_accesorio = 15 and p.status_activo = 'S' and p.id_rol = 1 and p.tipo_persona = 2 ");
		stringSqlQuery.append(" 	left outer join inf_economica_moral iem on p.id_accesorio = iem.id_iem ");
		stringSqlQuery.append(" 	left outer join cat_claves_banxico t on iem.cve_clave_banxico = t.cve_clave_banxico ");        
		stringSqlQuery.append(" 	left outer join cat_tipos_banxico ctb on t.cve_tipo_banxico = ctb.cve_tipo_banxico ");
		stringSqlQuery.append(" ) act on vcp.ID_PROS_OPER = act.id_pros_oper and  vcp.id_persona = act.id_persona ");
		stringSqlQuery.append(" left outer join fisicas f on vcp.id_persona = f.id_persona ");
		stringSqlQuery.append(" left outer join ( ");
		stringSqlQuery.append(" 	select t.cve_clave_banxico, ctb.tipo_banxico,t.clave_banxico, t.nombre_banxico "); 
		stringSqlQuery.append(" 	from cat_claves_banxico t ");
		stringSqlQuery.append(" 	inner join cat_tipos_banxico ctb on t.cve_tipo_banxico = ctb.cve_tipo_banxico ");
		stringSqlQuery.append(" ) act2 on f.cve_clave_banxico = act2.cve_clave_banxico ");
		stringSqlQuery.append(" left join ( ");
		stringSqlQuery.append(" select abc.cve_clave_banxico, ");
		stringSqlQuery.append(" max(abc.idactcnbv) idactcnbv ");
		stringSqlQuery.append(" from FMATF_T_ACTECO_BANXICO_CNBV abc ");
		stringSqlQuery.append(" group by abc.cve_clave_banxico) cnbv on act2.cve_clave_banxico = cnbv.cve_clave_banxico or act.cve_clave_banxico = cnbv.cve_clave_banxico ");
		stringSqlQuery.append(" ) act on ope.id_pros_oper = act.id_pros_oper ");		
		stringSqlQuery.append(" LEFT JOIN (SELECT vpdp.id_pros_oper, ");
		stringSqlQuery.append(" 	vpdp.id_persona, ");
		stringSqlQuery.append("     nvl(ciu.localidad_cnbv, 0) localidad, ");
		stringSqlQuery.append("     nvl(ciu.municipio_cnbv, 0) municipio, ");
		stringSqlQuery.append("     dom.calle || ' No. ' || dom.numero_ext calle, ");
		stringSqlQuery.append("     dom.numero_int interior, ");
		stringSqlQuery.append("     CASE WHEN cp.asenta IS NOT NULL THEN cp.asenta ELSE dom.colonia END colonia, ");
		stringSqlQuery.append("     dom.cp ciudad, ");
		stringSqlQuery.append("     ces.cve_estado estado, ");
		stringSqlQuery.append("     CASE WHEN cp.cp IS NOT NULL THEN cp.cp ELSE dom.cp END cp ");
		stringSqlQuery.append("     FROM vw_pros_domicilio_persona vpdp ");
		stringSqlQuery.append(" 	LEFT JOIN domicilios dom ON vpdp.id_domicilio = dom.id_domicilio ");
		stringSqlQuery.append("    	LEFT JOIN cat_estados ces ON dom.cve_estado = ces.cve_estado ");
		stringSqlQuery.append(" 	LEFT JOIN cat_ciudades ciu ON dom.cve_ciudad = ciu.cve_ciudad AND dom.cve_estado = ciu.cve_estado ");
		stringSqlQuery.append("     LEFT JOIN cp cp ON cp.id_cp = fmatf_f_es_numerico(dom.colonia)) CCECP ");
		stringSqlQuery.append(" 	ON ope.id_pros_oper = CCECP.id_pros_oper and vcp.id_persona = CCECP.id_persona ");
		stringSqlQuery.append(" LEFT JOIN (SELECT amo.id_oper, MAX(amo.fecha_fin + 1) fecha_ult_cred ");
		stringSqlQuery.append(" 	FROM amortizaciones amo ");
		stringSqlQuery.append("     GROUP BY amo.id_oper) FCH_ULT_CRE ");
		stringSqlQuery.append(" 	ON ope.id_oper = FCH_ULT_CRE.id_oper ");
		stringSqlQuery.append(" LEFT JOIN fmatf_t_garantia_rugm rug on rug.id_oper = ope.id_oper ");
//		stringSqlQuery.append(" LEFT JOIN (select cca.cat, cca.id_cat, cca.id_oper ");
//		stringSqlQuery.append(" 	from fmatf_t_calculo_cat_detalle cca ");
//		stringSqlQuery.append(" 	where cca.id_cat = (select max(cat.id_cat) from fmatf_t_calculo_cat cat)) ");
//		stringSqlQuery.append(" 	cc on cc.id_oper = ope.id_oper ");
		stringSqlQuery.append(" left join vw_pros_accesorios_financiados vpaf on vpaf.id_pros_oper = poo.id_pros_oper ");
		stringSqlQuery.append(" left join ( ");
		stringSqlQuery.append("		select ef.id_persona, ef.tipo_persona ");  
		stringSqlQuery.append(" 	, min(ef.VENTAS_ANUALES) keep (dense_rank last order by ef.id_periodo) VENTAS_ANUALES ");  
		stringSqlQuery.append(" 	from fmatf_t_edos_financieros ef ");
		stringSqlQuery.append(" 	where ef.id_periodo <= :periodo ");
		stringSqlQuery.append(" 	group by  ef.id_persona, ef.tipo_persona "); 
		stringSqlQuery.append(") edf on vcp.id_persona = edf.id_persona and vcp.tp = edf.tipo_persona ");		
		stringSqlQuery.append("left join ( ");
		stringSqlQuery.append("    select last_day(mcv.fecha_cotizacion) fecha_ult_cot ");
		stringSqlQuery.append("    , max(mcv.valor) keep (dense_rank last order by mcv.fecha_cotizacion) valor  ");
		stringSqlQuery.append("    from fmatf_t_mercado_cambi_val mcv  ");
		stringSqlQuery.append("    where mcv.id_indicador = 3  ");
		stringSqlQuery.append("    group by last_day(mcv.fecha_cotizacion) ");
		stringSqlQuery.append(") udi on vfpc.fecha_fin = udi.fecha_ult_cot ");
		
		
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" where ope.id_propietario = 1 AND TRUNC(ope.fecha_activacion) BETWEEN vfpc.Fecha_inicio and vfpc.Fecha_fin ");
		stringSqlQuery.append(" and ope.id_tipo_cartera = 2 ");
		stringSqlQuery.append(" and (nvl(edf.VENTAS_ANUALES,0) / udi.valor) >= 14000000 ");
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
		query.addEntity(SqlReporte04630468.class);
	}

}
