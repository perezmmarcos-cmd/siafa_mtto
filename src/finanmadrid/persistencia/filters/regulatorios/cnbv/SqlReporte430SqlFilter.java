package finanmadrid.persistencia.filters.regulatorios.cnbv;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlReporte430;

/**
 * @author MCHAVEZ
 * @since 17/05/2024
 */

public class SqlReporte430SqlFilter extends SqlFilter {
	
	private Long periodo;

	public SqlReporte430SqlFilter(Long periodo) {
		super();
		this.periodo = periodo;
	}

	
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" select 430 REPORTE, ");
		stringSqlQuery.append("        rownum NUMERO_SECUENCIA, ");
		stringSqlQuery.append("        vcp.id_persona || decode(vcp.tp, 1, 'F', 'M') ID_ACREDITADO, ");
		stringSqlQuery.append("        CASE WHEN vcp.TP = 1 THEN vcp.PATERNO || ' ' || vcp.MATERNO || ' ' || vcp.NOMBRE else FMATF_F_QUITAR_PALABRA_RSOCIAL(vcp.NOMBRE) END NOMBRE_ACREDITADO,        ");
		stringSqlQuery.append("        decode(vcp.tp, 2, '_', '') || vcp.rfc RFC_ACREDITADO, ");
		stringSqlQuery.append("        curppf.curp CURP_ACREDITADO, ");
		stringSqlQuery.append("        nvl(CCECP.localidad, 0) LOCALIDAD_ACREDITADO, ");
		stringSqlQuery.append("        CCECP.municipio MUNICIPIO_ACREDITADO, ");
		stringSqlQuery.append("        CCECP.estado ESTADO_ACREDITADO,  ");
		stringSqlQuery.append("        223 NACIONALIDAD_ACREDITADO,        ");
		stringSqlQuery.append("        act.idactcnbv ACTIVIDAD_ECONOMICA, ");
		stringSqlQuery.append("        CASE WHEN vcp.TP = 1 THEN vcp.PATERNO || ' ' || vcp.MATERNO || ' ' || vcp.NOMBRE else FMATF_F_QUITAR_PALABRA_RSOCIAL(vcp.NOMBRE) END GRUPO_RIESGO, ");
		stringSqlQuery.append("        CASE WHEN vcp.TP = 1 THEN 320 else 310 END TIPO_CARTERA, ");
		stringSqlQuery.append("        CASE WHEN clasificacion = 1 THEN 21 ELSE 22 END TIPO_ANEXO, ");
		stringSqlQuery.append("        null NUMERO_CONSULTA, ");
		stringSqlQuery.append("        null CLAVE_LEI, ");
		stringSqlQuery.append("        ope.numero_contrato ID_CREDITO_ASIG_SOC, ");
		stringSqlQuery.append("        trim(ope.identificador_cnbv) || case when length(to_char(ope.consecutivo_cnbv)) < 4 then lpad(to_char(ope.consecutivo_cnbv), 3, '0') ");
		stringSqlQuery.append("        else to_char(ope.consecutivo_cnbv) end ID_CREDITO_ASIG_CNBV, ");
		stringSqlQuery.append("        null ID_CREDITO_LINEA_GRUPAL,  ");
		stringSqlQuery.append("        313 DESTINO_CREDITO,        ");
		stringSqlQuery.append("        ROUND(NVL(vpi.insoluto_inicial, 0), 0) MONTO_LINEA_CAP, ");
		//stringSqlQuery.append("        ROUND(NVL(vmf.monto, 0) - NVL(rmc.monto, 0), 0) MONTO_LINEA_CAP, ");
		stringSqlQuery.append("        ROUND(NVL(vpi.insoluto_inicial, 0), 0) MONTO_LINEA_CAO, ");
		//stringSqlQuery.append("        ROUND(NVL(vmf.monto, 0) - NVL(rmc.monto, 0), 0) MONTO_LINEA_CAO, ");
		stringSqlQuery.append("        TO_CHAR(ope.fecha_activacion, 'YYYY-MM-DD') FECHA_OTORG_CREDITO, ");
		stringSqlQuery.append("        TO_CHAR(FCH_ULT_CRE.fecha_ult_cred, 'YYYYMM') FECHA_VENC_LINEA_CREDITO, ");
		stringSqlQuery.append("        TO_CHAR(ope.fecha_firma, 'YYYYMM') FECHA_DISP_RECURSOS, ");
		stringSqlQuery.append("        101 FORMA_DISP, ");
		stringSqlQuery.append("        1 LINEA_CREDITO, ");
		stringSqlQuery.append("        1 PRELACION_PAGO, ");
		stringSqlQuery.append("        0 PCT_PART_FED, ");
		stringSqlQuery.append("        501 TIPO_ALTA_CREDITO,               ");
		stringSqlQuery.append("        0 MONEDA_LINEA_CREDITO,        ");
		stringSqlQuery.append("        1 TASA_INTERES_LINEA_CREDITO, ");
		stringSqlQuery.append("        0 DIF_TASA_REFERENCIADA, ");
		stringSqlQuery.append("        110 OPER_DIF_TASA_REFERENCIADA, ");
		stringSqlQuery.append("        0 FCIA_REVISION_TASA, ");
		stringSqlQuery.append("        5 PERIOD_PAGOS_CAPITAL, ");
		stringSqlQuery.append("        5 PERIOD_PAGO_INTERESES, ");
		stringSqlQuery.append("        0 NUM_MESES_GRACIA_AMORT, ");
		stringSqlQuery.append("        0 NUM_MESES_GRACIA_INTS, ");
		stringSqlQuery.append("        cta.comision_apertura COMISION_APERTURA_CT, ");
		stringSqlQuery.append("        ROUND(NVL(rmc.monto, 0), 0) COMISION_APERTURA_CM, ");
		stringSqlQuery.append("        null COMISION_DISP_CT, ");
		stringSqlQuery.append("        null COMISION_DISP_CM, ");
		stringSqlQuery.append("        cot.cat CAT_LINEA_CREDITO, ");
		//stringSqlQuery.append("        vpaf.Auto + vpaf MONTO_CREDITO_SIMPLE, ");
		stringSqlQuery.append("        vpaf.Auto + vpaf.Seguro_Vida + vpaf.Seguro_Auto + vpaf.Localizador + vpaf.Garantia_Extendida + vpaf.Accesorios + vpaf.Otros_Gastos + vpaf.asistencia_integral + vpaf.garantia_estetica + vpaf.plus_key + vpaf.cero_deducible + vpaf.llanta_rin + vpaf.asistencia_funeraria + vpaf.car_cover MONTO_CREDITO_SIMPLE, ");
		stringSqlQuery.append("        null MONTO_PRIMAS_ANUALES,  ");
		stringSqlQuery.append("        nvl(CCECP.localidad, 0) LOCAL_DESTINO_CRED, ");
		stringSqlQuery.append("        CCECP.municipio MUNICIPIO_DESTINO_CRED, ");
		stringSqlQuery.append("        CCECP.estado ESTADO_DESTINO_CRED, ");
		stringSqlQuery.append("        act.idactcnbv ACTIVIDAD_ECON_DESTINO_CRED ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("  from operaciones ope ");
		stringSqlQuery.append("  inner join prospecto_operaciones poo ON ope.id_pros_oper = poo.id_pros_oper and poo.cve_status in (7, 8, 19, 20, 23, 25) ");
		stringSqlQuery.append("  inner join vw_clientes_prospecto vcp on poo.id_pros_oper = vcp.ID_PROS_OPER  ");
		stringSqlQuery.append("  inner join prospecto pro ON poo.id_pros_oper = pro.id_pros_oper AND pro.tipo_accesorio = 8 AND pro.status_activo = 'S' ");
		stringSqlQuery.append("  left join cotizaciones cot ON pro.id_accesorio = cot.id_cotizacion ");
		stringSqlQuery.append("  left join condiciones_tarifa cta ON cot.id_condicion = cta.id_condicion ");
		stringSqlQuery.append("  left join VW_MONTO_FINANCIADO vmf on ope.id_pros_oper = vmf.id_pros_oper ");
		stringSqlQuery.append("  left join FMATF_V_PAGOS_IMPAGOS vpi on ope.id_oper = vpi.id_oper ");
		stringSqlQuery.append("  left join residencia_movtos_cotizacion rmc ON cot.id_cotizacion = rmc.id_cotizacion AND rmc.id_opcion_accesorio = 4 ");
		stringSqlQuery.append("  LEFT JOIN( ");
		stringSqlQuery.append("     select pf.curp, pro.id_pros_oper, pro.id_persona from prospecto pro ");
		stringSqlQuery.append("     LEFT JOIN prospectos_fisicos pf ON pf.id_pros_fisico = pro.id_accesorio ");
		stringSqlQuery.append("     where pro.tipo_persona = 1 AND pro.tipo_accesorio = 4 AND pro.id_rol = 1 AND pro.status_activo = 'S' ");
		stringSqlQuery.append("  ) curppf ON ope.id_pros_oper = curppf.id_pros_oper and vcp.id_persona = curppf.id_persona  ");
		stringSqlQuery.append("  LEFT JOIN (SELECT pro.id_pros_oper, ");
		stringSqlQuery.append("                     pro.id_persona, ");
		stringSqlQuery.append("                     iem.num_empleados   Num_Emp_Acreditado, ");
		stringSqlQuery.append("                     pf.cve_nacionalidad nacionalidad_Acreditado ");
		stringSqlQuery.append("             FROM prospecto pro ");
		stringSqlQuery.append("             inner JOIN inf_economica_moral iem ON pro.id_accesorio = iem.id_iem ");
		stringSqlQuery.append("             LEFT JOIN prospectos_fisicos pf ON pf.id_pros_fisico = pro.id_accesorio ");
		stringSqlQuery.append("             where pro.tipo_persona = 2 AND pro.tipo_accesorio = 15 AND pro.id_rol = 1 AND pro.status_activo = 'S') DACEC  ");
		stringSqlQuery.append("  ON ope.id_pros_oper = DACEC.id_pros_oper and vcp.id_persona = DACEC.id_persona ");
		stringSqlQuery.append("  LEFT JOIN (select vcp.ID_PROS_OPER, ");
		stringSqlQuery.append("                    vcp.nombre, ");
		stringSqlQuery.append("                    case when vcp.tp = 2 then act.nombre_banxico else act2.nombre_banxico end actividad, ");
		stringSqlQuery.append("                    case when vcp.tp = 2 then act.clave_banxico else act2.clave_banxico end clave_banxico, ");
		stringSqlQuery.append("                    cnbv.idactcnbv ");
		stringSqlQuery.append("             from vw_clientes_prospecto vcp ");
		stringSqlQuery.append("             inner join prospecto_operaciones po on vcp.id_pros_oper = po.id_pros_oper and po.cve_status in (7, 8, 19, 20, 23, 25) ");
		stringSqlQuery.append("             inner join operaciones op on po.id_pros_oper = op.id_pros_oper and op.id_tipo_cartera = 2 and op.id_propietario = 1 ");
		stringSqlQuery.append("             left outer join (select vcp.ID_PROS_OPER, ");
		stringSqlQuery.append("                                     vcp.id_persona, ");
		stringSqlQuery.append("                                     t.cve_clave_banxico, ");
		stringSqlQuery.append("                                     ctb.tipo_banxico, ");
		stringSqlQuery.append("                                     t.clave_banxico, ");
		stringSqlQuery.append("                                     t.nombre_banxico ");
		stringSqlQuery.append("                              from vw_clientes_prospecto vcp ");
		stringSqlQuery.append("                              left outer join prospecto p on vcp.id_pros_oper = p.id_pros_oper and p.tipo_accesorio = 15 and p.status_activo = 'S' and p.id_rol = 1 and p.tipo_persona = 2 ");
		stringSqlQuery.append("                              left outer join inf_economica_moral iem on p.id_accesorio = iem.id_iem ");
		stringSqlQuery.append("                              left outer join cat_claves_banxico t on iem.cve_clave_banxico = t.cve_clave_banxico ");
		stringSqlQuery.append("                              left outer join cat_tipos_banxico ctb on t.cve_tipo_banxico = ctb.cve_tipo_banxico) act on vcp.ID_PROS_OPER = act.id_pros_oper and vcp.id_persona = act.id_persona ");
		stringSqlQuery.append("             left outer join fisicas f on vcp.id_persona = f.id_persona ");
		stringSqlQuery.append("             left outer join (select t.cve_clave_banxico, ");
		stringSqlQuery.append("                                     ctb.tipo_banxico, ");
		stringSqlQuery.append("                                     t.clave_banxico, ");
		stringSqlQuery.append("                                     t.nombre_banxico ");
		stringSqlQuery.append("                              from cat_claves_banxico t ");
		stringSqlQuery.append("                              inner join cat_tipos_banxico ctb on t.cve_tipo_banxico = ctb.cve_tipo_banxico) act2 on f.cve_clave_banxico = act2.cve_clave_banxico ");
		stringSqlQuery.append("             left join (select abc.cve_clave_banxico, ");
		stringSqlQuery.append("                               max(abc.idactcnbv) idactcnbv ");
		stringSqlQuery.append("                        from FMATF_T_ACTECO_BANXICO_CNBV abc ");
		stringSqlQuery.append("                        group by abc.cve_clave_banxico) cnbv on act2.cve_clave_banxico = cnbv.cve_clave_banxico or act.cve_clave_banxico = cnbv.cve_clave_banxico) act ");
		stringSqlQuery.append("             on ope.id_pros_oper = act.id_pros_oper ");
		stringSqlQuery.append("  LEFT JOIN (SELECT vpdp.id_pros_oper, ");
		stringSqlQuery.append("                    vpdp.id_persona, ");
		stringSqlQuery.append("                    nvl(ciu.localidad_cnbv, 0) localidad, ");
		stringSqlQuery.append("                    nvl(ciu.municipio_cnbv, 0) municipio, ");
		stringSqlQuery.append("                    dom.calle || ' No. ' || dom.numero_ext calle, ");
		stringSqlQuery.append("                    dom.numero_int interior, ");
		stringSqlQuery.append("                    CASE WHEN cp.asenta IS NOT NULL THEN cp.asenta ELSE dom.colonia END colonia, ");
		stringSqlQuery.append("                    dom.cp ciudad, ");
		stringSqlQuery.append("                    ces.cve_estado estado, ");
		stringSqlQuery.append("                    CASE WHEN cp.cp IS NOT NULL THEN cp.cp ELSE dom.cp END cp ");
		stringSqlQuery.append("             FROM vw_pros_domicilio_persona vpdp ");
		stringSqlQuery.append("             LEFT JOIN domicilios dom ON vpdp.id_domicilio = dom.id_domicilio ");
		stringSqlQuery.append("             LEFT JOIN cat_estados ces ON dom.cve_estado = ces.cve_estado ");
		stringSqlQuery.append("             LEFT JOIN cat_ciudades ciu ON dom.cve_ciudad = ciu.cve_ciudad AND dom.cve_estado = ciu.cve_estado ");
		stringSqlQuery.append("             LEFT JOIN cp cp ON cp.id_cp = fmatf_f_es_numerico(dom.colonia)) CCECP ");
		stringSqlQuery.append("  ON ope.id_pros_oper = CCECP.id_pros_oper and vcp.id_persona = CCECP.id_persona ");
		stringSqlQuery.append("  LEFT JOIN (SELECT amo.id_oper, MAX(amo.fecha_fin + 1) fecha_ult_cred ");
		stringSqlQuery.append("             FROM amortizaciones amo ");
		stringSqlQuery.append("             GROUP BY amo.id_oper) FCH_ULT_CRE ON ope.id_oper = FCH_ULT_CRE.id_oper ");
		stringSqlQuery.append("  LEFT JOIN fmatf_t_garantia_rugm rug on rug.id_oper = ope.id_oper ");
		stringSqlQuery.append("  left join vw_pros_accesorios_financiados vpaf on vpaf.id_pros_oper = poo.id_pros_oper ");
		stringSqlQuery.append("  left join vw_fecha_periodo_conta vfpc on vfpc.id_periodo = :periodo ");
		stringSqlQuery.append("  left join (select min(ec.cve_clasificacion) keep(dense_rank last order by ec.id_periodo) clasificacion, ");
		stringSqlQuery.append("                    o.id_oper ");
		stringSqlQuery.append("             from fmatf_t_eprc_comercial ec ");
		stringSqlQuery.append("             left join operaciones o on o.id_oper = ec.id_oper ");
		stringSqlQuery.append("             where ec.id_periodo <= :periodo ");
		stringSqlQuery.append("             group by o.id_oper) edf on edf.id_oper = ope.id_oper ");
		stringSqlQuery.append("  left join (select last_day(mcv.fecha_cotizacion) fecha_ult_cot, ");
		stringSqlQuery.append("                    max(mcv.valor) keep(dense_rank last order by mcv.fecha_cotizacion) valor ");
		stringSqlQuery.append("             from fmatf_t_mercado_cambi_val mcv ");
		stringSqlQuery.append("             where mcv.id_indicador = 3 ");
		stringSqlQuery.append("             group by last_day(mcv.fecha_cotizacion)) udi on vfpc.fecha_fin = udi.fecha_ult_cot ");
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("  where ope.id_propietario = 1 AND TRUNC(ope.fecha_activacion) BETWEEN vfpc.Fecha_inicio and vfpc.Fecha_fin and ope.id_tipo_cartera = 2 ");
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
		query.addEntity(SqlReporte430.class);
	}

}
