package finanmadrid.persistencia.filters.regulatorios.eprc;

import java.util.Date;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.eprc.SqlEPRCConsumo2017;

public class RptEPRCm2017ConsumoSqlFilter extends SqlFilter {
	
	private Long periodo;
	private Long idTipoCartera;
	private Date fechaMen;
	private Long idPropietario;


	public RptEPRCm2017ConsumoSqlFilter(Long periodo, Long idTipoCartera, Date fechaMen, Long idPropietario) {
		super();
		this.periodo = periodo;
		this.idTipoCartera = idTipoCartera;
		this.fechaMen = fechaMen;
		this.idPropietario = idPropietario;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" select rc.id_reporte ID_REPORTE ");
		stringSqlQuery.append(" , rc.id_periodo ID_PERIODO ");
		stringSqlQuery.append(" , p.descripcion ID_PROPIETARIO ");		
		stringSqlQuery.append(" , null FECHA_ENTREGA ");
		stringSqlQuery.append(" , rownum CONSECUTIVO ");
		stringSqlQuery.append(" , trunc(op.fecha_firma) FECHA_REG ");
		stringSqlQuery.append(" , op.fecha_activacion FECHA_ACT ");
		stringSqlQuery.append(" , CASE WHEN cod.meses is null THEN add_months(add_months(a.FECHA_FIN+1,-1),cot.plazo) ELSE add_months(add_months(add_months(a.FECHA_FIN+1,-1),cot.plazo), cod.meses) END FECHA_VTO ");
		stringSqlQuery.append(" , trunc(rc.vto_actual) FECHA_VTO_ACTUAL ");
		stringSqlQuery.append(" , op.numero_contrato NUM_CONTRATO ");
		stringSqlQuery.append(" , CASE WHEN vcp.TP = 1 THEN vcp.PATERNO || ' ' || vcp.MATERNO || ' ' || vcp.NOMBRE else vcp.NOMBRE END NOMBRE_CTE ");
		stringSqlQuery.append(" , vcp.ID_PERSONA || (CASE WHEN vcp.TP = 1 THEN 'F' else 'M' end) NUM_CTE  ");
		stringSqlQuery.append(" , men.mensualidad "); //TODO Mensualidad correcta
		stringSqlQuery.append(" , ts.tasa_anual ");
		stringSqlQuery.append(" , ta.nombre plan ");
		stringSqlQuery.append(" , 'A' TIPO_CREDITO ");
		stringSqlQuery.append(" , rc.saldo_capital ");
		stringSqlQuery.append(" , rc.intereses_dev ");
		stringSqlQuery.append(" , rc.CARTERA_TOTAL ");
		stringSqlQuery.append(" , rc.reserva reserva ");
		stringSqlQuery.append(" , a.insoluto IMPORTE_FINANCIADO ");
		stringSqlQuery.append(" , cot.plazo VIGENCIA ");
		stringSqlQuery.append(" , cec.descripcion estatus_cartera ");
		stringSqlQuery.append(" , null FECHA_PAGO ");
		stringSqlQuery.append(" , null FECHA_VTO_PAGO ");
		//stringSqlQuery.append(" , null DIAS_ATRASO ");
		stringSqlQuery.append(" , rc.folio_rug ");
		stringSqlQuery.append(" , rc.atr ");
		stringSqlQuery.append(" , CASE WHEN rc.atr = 0 THEN null ELSE rc.ria END ria ");
		stringSqlQuery.append(" , rc.dias_atraso ");
		stringSqlQuery.append(" , rc.exigible_t3 EXIGIBLE_T3 ");
		stringSqlQuery.append(" , rc.exigible_sp_t3 EXIGIBLE_SP_T3 ");
		stringSqlQuery.append(" , rc.pago_t3 PAGO_T3 ");
		stringSqlQuery.append(" , rc.exigible_t2 EXIGIBLE_T2 ");
		stringSqlQuery.append(" , rc.exigible_sp_t2 EXIGIBLE_SP_T2 ");
		stringSqlQuery.append(" , rc.pago_t2 PAGO_T2 ");
		stringSqlQuery.append(" , rc.exigible_t1 EXIGIBLE_T1 ");
		stringSqlQuery.append(" , rc.exigible_sp_t1 EXIGIBLE_SP_T1 ");
		stringSqlQuery.append(" , rc.pago_t1 PAGO_T1 ");
		stringSqlQuery.append(" , rc.exigible_t0 EXIGIBLE_T0 ");
		stringSqlQuery.append(" , rc.exigible_sp_t0 EXIGIBLE_SP_T0 ");
		stringSqlQuery.append(" , rc.pago_t0 PAGO_T0 ");
		stringSqlQuery.append(" , rc.porc_pago PORC_PAGO ");
		
		stringSqlQuery.append(" , rc.ingresos ");
		stringSqlQuery.append(" , rc.meses_sics ");
		stringSqlQuery.append(" , rc.antiguedad_sics ");
		stringSqlQuery.append(" , rc.monto_pagar_sics ");
		stringSqlQuery.append(" , rc.alto ");
		stringSqlQuery.append(" , rc.medio ");
		stringSqlQuery.append(" , rc.bajo ");
		stringSqlQuery.append(" , rc.z ");
		stringSqlQuery.append(" , rc.meses ");
		
		//stringSqlQuery.append(" , CASE WHEN  rc.atr = 0 and SUBSTR(CURP,11,1) = 'M' THEN rc.pi/0.96 ELSE rc.pi END PI ");
		//stringSqlQuery.append(" , CASE WHEN  rc.atr = 0 and pf.sexo = 'F' THEN rc.pi/0.96 ELSE rc.pi END PI ");
		stringSqlQuery.append(" , CASE WHEN  rc.atr = 0 and pf.sexo = 'F' and op.fecha_firma >= TO_DATE('24/07/2021','dd/mm/yyyy') THEN rc.pi/0.96 ELSE rc.pi END PI ");
		stringSqlQuery.append(" , pf.sexo genero ");
		//stringSqlQuery.append(" , CASE WHEN  rc.atr = 0 and SUBSTR(CURP,11,1) = 'M' THEN 0.96 ELSE null END factor ");
		//stringSqlQuery.append(" , CASE WHEN  rc.atr = 0 and pf.sexo = 'F' THEN 0.96 ELSE null END factor ");
		stringSqlQuery.append(" , CASE WHEN  rc.atr = 0 and pf.sexo = 'F' and op.fecha_firma >= TO_DATE('24/07/2021','dd/mm/yyyy') THEN 0.96 ELSE null END factor ");		
		stringSqlQuery.append(" , rc.pi PI_FINAL ");
		
		//stringSqlQuery.append(" , cot.Valor_Vehiculo + vbf.Localizador  + vbf.Garantia_Extendida  + vbf.Accesorios VBF ");
		stringSqlQuery.append(" , cot.Valor_Vehiculo VBF ");
		
		stringSqlQuery.append(" , rc.ei ");
		stringSqlQuery.append(" , rc.EI_CUBIERTO ");
		stringSqlQuery.append(" , rc.EI_EXPUESTO ");
		
		stringSqlQuery.append(" , rc.sp SP ");
		stringSqlQuery.append(" , rc.SP_CUBIERTO ");
		stringSqlQuery.append(" , rc.SP_EXPUESTO ");

		stringSqlQuery.append(" , rc.monto_reserva reserva_final ");
//		stringSqlQuery.append(", CASE WHEN nvl(rc.atr, 0) between 0 and 1 THEN rc.monto_reserva END reserva_etapa_1 ");
//		stringSqlQuery.append(", CASE WHEN nvl(rc.atr, 0) between 2 and 3 THEN rc.monto_reserva END reserva_etapa_2 ");
//		stringSqlQuery.append(", CASE WHEN nvl(rc.atr, 0) > 3 THEN rc.monto_reserva END reserva_etapa_3 ");
		
		stringSqlQuery.append(" , rc.MONTO_RESERVA_CUBIERTA ");
		stringSqlQuery.append(" , rc.MONTO_RESERVA_EXPUESTA ");
		stringSqlQuery.append(" , c.descripcion ID_TIPO_CARTERA ");
		stringSqlQuery.append(" , cso.descripcion ESTATUS ");
		stringSqlQuery.append(" , rc.cobertura_garantia PORCENTAJE_CUBIERTO ");
		stringSqlQuery.append(" , 1 - rc.cobertura_garantia PORCENTAJE_EXPUESTO ");
		stringSqlQuery.append(" , rc.id_oper ");
		
		stringSqlQuery.append(", cl.calificacion_cartera ");
		stringSqlQuery.append(", cl.INSOLUTO_A_1 ");
		stringSqlQuery.append(", cl.INSOLUTO_A_2 ");
		stringSqlQuery.append(", cl.INSOLUTO_B_1 ");
		stringSqlQuery.append(", cl.INSOLUTO_B_2 ");
		stringSqlQuery.append(", cl.INSOLUTO_B_3 ");
		stringSqlQuery.append(", cl.INSOLUTO_C_1 ");
		stringSqlQuery.append(", cl.INSOLUTO_C_2 ");
		stringSqlQuery.append(", cl.INSOLUTO_D ");
		stringSqlQuery.append(", cl.INSOLUTO_E ");
		stringSqlQuery.append(", cl.RESERVA_A_1 ");
		stringSqlQuery.append(", cl.RESERVA_A_2 ");
		stringSqlQuery.append(", cl.RESERVA_B_1 ");
		stringSqlQuery.append(", cl.RESERVA_B_2 ");
		stringSqlQuery.append(", cl.RESERVA_B_3 ");
		stringSqlQuery.append(", cl.RESERVA_C_1 ");
		stringSqlQuery.append(", cl.RESERVA_C_2 ");
		stringSqlQuery.append(", cl.RESERVA_D ");
		stringSqlQuery.append(", cl.RESERVA_E ");
		
		stringSqlQuery.append(" , ie.actividad  ");
		stringSqlQuery.append(" , ie.clave_banxico  ");
		stringSqlQuery.append(" , cd.cve_ciudad  ");
		stringSqlQuery.append(" , cd.localidad  ");
		stringSqlQuery.append(" , d.cp codigo_postal  ");
		stringSqlQuery.append(" , cd.descripcion ciudad  ");
		stringSqlQuery.append(" , ce.descripcion estado  ");
		
		stringSqlQuery.append(" , rc.etapa_actual etapa_actual  ");
		stringSqlQuery.append(" , rc.etapa_anterior etapa_anterior  ");
		
		if(idPropietario.equals(42L)) {
			stringSqlQuery.append(" , null fecha_creacion  ");
			stringSqlQuery.append(" , null informacion_sic  ");
		}else {
			stringSqlQuery.append(" , rc.fecha_creacion fecha_creacion  ");
			stringSqlQuery.append(" , rc.informacion_sic informacion_sic  ");			
		}
		
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		
		if(idPropietario.equals(41L)) {
			stringSqlQuery.append("from FMATF_T_EPRC_CONSUMO rc ");
		}else if(idPropietario.equals(42L)) {
			stringSqlQuery.append("from FMATF_T_EPRC_CIBCO_CONSUMO rc ");
		}else if(idPropietario.equals(43L)) {
			stringSqlQuery.append("from FMATF_T_EPRC_IPANFN_CONSUMO rc ");
		}else if(idPropietario.equals(44L)){
			stringSqlQuery.append("from FMATF_T_EPRC_IPANCI_CONSUMO rc ");
		}
		//stringSqlQuery.append("from FMATF_T_EPRC_CONSUMO rc ");
		
		stringSqlQuery.append("left join operaciones op on rc.id_oper =  op.id_oper ");
		stringSqlQuery.append("left join fmatf_t_cat_propietario p on p.id_propietario = rc.id_propietario ");
		stringSqlQuery.append("left join fmatf_t_cat_estatus_cartera cec on op.id_estatus_cartera = cec.id_estatus_cartera ");
		stringSqlQuery.append("left join FMATF_T_CAT_TIPOS_CARTERA c on c.id_tipo_cartera = rc.id_tipo_cartera ");
		stringSqlQuery.append("left join amortizaciones a ON op.id_oper = a.id_oper and a.numero_recibo = 1  ");
		stringSqlQuery.append("left join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper  ");
		
		stringSqlQuery.append(" inner join prospecto pros on pros.id_pros_oper = po.id_pros_oper and pros.id_rol = 1 ");
		stringSqlQuery.append(" and pros.status_activo = 'S' and pros.tipo_accesorio = 4 ");
		
		stringSqlQuery.append("left join VW_CLIENTES_PROSPECTO vcp ON po.id_pros_oper = vcp.id_pros_oper ");
		stringSqlQuery.append("left join vw_tasas_operaciones ts ON op.id_pros_oper = ts.id_pros_oper ");
		stringSqlQuery.append("left join cat_status_operacion cso on po.cve_status = cso.cve_status ");
		stringSqlQuery.append("left join vw_pros_vehiculo_cotizacion vpvc on po.id_pros_oper = vpvc.id_pros_oper ");
		stringSqlQuery.append("left join COTIZACIONES cot ON vpvc.id_cotizacion  = cot.ID_COTIZACION  ");
		
		stringSqlQuery.append(" inner join condiciones_tarifa con on cot.id_condicion = con.id_condicion    ");
		stringSqlQuery.append(" inner join cat_tarifas ta on con.cve_tarifa = ta.cve_tarifa    ");
		
		stringSqlQuery.append("LEFT JOIN Fmatf_t_Contingencia_Detalle cod on cod.id_oper = op.id_oper and cod.id_contingencia = 1 ");
		
		stringSqlQuery.append("left join ( ");
		stringSqlQuery.append("      select vc.id_pros_oper, vc.id_cotizacion, c.valor_vehiculo, ");
		stringSqlQuery.append("        sum(decode(rmc.id_opcion_accesorio, 1, nvl(rmc.monto, 0), 0)) financiado_auto, ");
		stringSqlQuery.append("        sum(decode(rmc.id_opcion_accesorio, 2, nvl(rmc.monto, 0), 0)) Seguro_Vida, ");
		stringSqlQuery.append("        sum(decode(rmc.id_opcion_accesorio, 3, nvl(rmc.monto, 0), 0)) Seguro_Auto, ");
		stringSqlQuery.append("        sum(decode(rmc.id_opcion_accesorio, 4, nvl(rmc.monto, 0), 0)) Comision_Apertura, ");
		stringSqlQuery.append("        sum(decode(rmc.id_opcion_accesorio, 5, nvl(rmc.monto, 0), 0)) Localizador, ");
		stringSqlQuery.append("        sum(decode(rmc.id_opcion_accesorio, 6, nvl(rmc.monto, 0), 0)) Garantia_Extendida, ");
		stringSqlQuery.append("        sum(decode(rmc.id_opcion_accesorio, 7, nvl(rmc.monto, 0), 0)) Accesorios, ");
		stringSqlQuery.append("        sum(decode(rmc.id_opcion_accesorio, 8, nvl(rmc.monto, 0), 0)) seguro_especial ");
		stringSqlQuery.append("      from vw_pros_vehiculo_cotizacion vc ");
		stringSqlQuery.append("      left join cotizaciones c on vc.id_cotizacion = c.id_cotizacion ");
		stringSqlQuery.append("      left join residencia_movtos_cotizacion rmc on rmc.id_cotizacion = vc.id_cotizacion ");
		stringSqlQuery.append("      group by vc.id_pros_oper, vc.id_cotizacion,c.valor_vehiculo ");
		stringSqlQuery.append(") vbf on op.id_pros_oper = vbf.id_pros_oper ");
		stringSqlQuery.append("left join ( ");
				stringSqlQuery.append("select cc.id_oper ");
				stringSqlQuery.append(", cc.calificacion_cartera ");
				stringSqlQuery.append(", case when cc.calificacion_cartera = 'A-1' then nvl(cc.capital_valor,0) + nvl(cc.intereses_devengados,0) else 0 end INSOLUTO_A_1 ");
				stringSqlQuery.append(", case when cc.calificacion_cartera = 'A-2' then nvl(cc.capital_valor,0) + nvl(cc.intereses_devengados,0) else 0 end INSOLUTO_A_2 ");
				stringSqlQuery.append(", case when cc.calificacion_cartera = 'B-1' then nvl(cc.capital_valor,0) + nvl(cc.intereses_devengados,0) else 0 end INSOLUTO_B_1 ");
				stringSqlQuery.append(", case when cc.calificacion_cartera = 'B-2' then nvl(cc.capital_valor,0) + nvl(cc.intereses_devengados,0) else 0 end INSOLUTO_B_2 ");
				stringSqlQuery.append(", case when cc.calificacion_cartera = 'B-3' then nvl(cc.capital_valor,0) + nvl(cc.intereses_devengados,0) else 0 end INSOLUTO_B_3 ");
				stringSqlQuery.append(", case when cc.calificacion_cartera = 'C-1' then nvl(cc.capital_valor,0) + nvl(cc.intereses_devengados,0) else 0 end INSOLUTO_C_1 ");
				stringSqlQuery.append(", case when cc.calificacion_cartera = 'C-2' then nvl(cc.capital_valor,0) + nvl(cc.intereses_devengados,0) else 0 end INSOLUTO_C_2 ");
				stringSqlQuery.append(", case when cc.calificacion_cartera = 'D' then nvl(cc.capital_valor,0) + nvl(cc.intereses_devengados,0) else 0 end INSOLUTO_D ");
				stringSqlQuery.append(", case when cc.calificacion_cartera = 'E' then nvl(cc.capital_valor,0) + nvl(cc.intereses_devengados,0) else 0 end INSOLUTO_E ");
				stringSqlQuery.append(", case when cc.calificacion_cartera = 'A-1' then nvl(cc.importe_reserva,0) else 0 end RESERVA_A_1 ");
				stringSqlQuery.append(", case when cc.calificacion_cartera = 'A-2' then nvl(cc.importe_reserva,0) else 0 end RESERVA_A_2 ");
				stringSqlQuery.append(", case when cc.calificacion_cartera = 'B-1' then nvl(cc.importe_reserva,0) else 0 end RESERVA_B_1 ");
				stringSqlQuery.append(", case when cc.calificacion_cartera = 'B-2' then nvl(cc.importe_reserva,0) else 0 end RESERVA_B_2 ");
				stringSqlQuery.append(", case when cc.calificacion_cartera = 'B-3' then nvl(cc.importe_reserva,0) else 0 end RESERVA_B_3 ");
				stringSqlQuery.append(", case when cc.calificacion_cartera = 'C-1' then nvl(cc.importe_reserva,0) else 0 end RESERVA_C_1 ");
				stringSqlQuery.append(", case when cc.calificacion_cartera = 'C-2' then nvl(cc.importe_reserva,0) else 0 end RESERVA_C_2 ");
				stringSqlQuery.append(", case when cc.calificacion_cartera = 'D' then nvl(cc.importe_reserva,0) else 0 end RESERVA_D ");
				stringSqlQuery.append(", case when cc.calificacion_cartera = 'E' then nvl(cc.importe_reserva,0) else 0 end RESERVA_E ");
				stringSqlQuery.append("from FMATF_T_CALIFICACION_CARTERA cc ");
				stringSqlQuery.append("where cc.id_periodo = :periodo ");
		stringSqlQuery.append(") cl on op.id_oper = cl.id_oper ");
		stringSqlQuery.append(" left join fisicas f on vcp.id_persona = f.id_persona and vcp.tp = "+ TipoPersona.FISICA.getId());
		
		stringSqlQuery.append(" inner join prospectos_fisicos pf on pf.id_pros_fisico = pros.id_accesorio ");
		
		stringSqlQuery.append(" left join vw_pros_domicilio_persona vpdp on op.id_pros_oper = vpdp.id_pros_oper and vcp.id_persona = vpdp.id_persona ");
		stringSqlQuery.append(" left join domicilios d on vpdp.id_domicilio = d.id_domicilio ");
		stringSqlQuery.append(" left join cat_estados ce on d.cve_estado = ce.cve_estado ");
		stringSqlQuery.append(" left join cat_ciudades cd on d.cve_ciudad = cd.cve_ciudad and d.cve_estado = cd.cve_estado ");
		stringSqlQuery.append(" left join cp cp on cp.id_cp = fmatf_f_es_numerico(d.colonia)   ");
		stringSqlQuery.append(" left join ( ");
				stringSqlQuery.append(" select vcp.ID_PROS_OPER ");
				stringSqlQuery.append(" , case when vcp.tp = "+ TipoPersona.MORAL.getId()+" then act.idactcnbv else act2.idactcnbv end actividad ");
				stringSqlQuery.append(" , case when vcp.tp = "+ TipoPersona.MORAL.getId()+" then act.clave_banxico else act2.clave_banxico end clave_banxico ");
				stringSqlQuery.append(" from vw_clientes_prospecto vcp ");
				stringSqlQuery.append(" left join ( ");
						stringSqlQuery.append(" select vcp.ID_PROS_OPER, vcp.id_persona, t.cve_clave_banxico, ctb.tipo_banxico,t.clave_banxico, t.nombre_banxico, cnbv.idactcnbv  ");
						stringSqlQuery.append(" from vw_clientes_prospecto vcp ");
						stringSqlQuery.append(" left join prospecto p on vcp.id_pros_oper = p.id_pros_oper and p.tipo_accesorio = 15 and p.status_activo = 'S' and p.id_rol = 1 and p.tipo_persona = "+ TipoPersona.MORAL.getId());
						stringSqlQuery.append(" left join inf_economica_moral iem on p.id_accesorio = iem.id_iem ");
						stringSqlQuery.append(" left join cat_claves_banxico t on iem.cve_clave_banxico = t.cve_clave_banxico ");
						stringSqlQuery.append(" left join cat_tipos_banxico ctb on t.cve_tipo_banxico = ctb.cve_tipo_banxico ");
						stringSqlQuery.append(" left join (  ");
								stringSqlQuery.append(" select abc.cve_clave_banxico, max(abc.idactcnbv) idactcnbv "); 
								stringSqlQuery.append(" from FMATF_T_ACTECO_BANXICO_CNBV abc   ");
								stringSqlQuery.append(" group by abc.cve_clave_banxico  ");
						stringSqlQuery.append(" ) cnbv on t.cve_clave_banxico = cnbv.cve_clave_banxico "); 
		
				stringSqlQuery.append(" ) act on vcp.ID_PROS_OPER = act.id_pros_oper and  vcp.id_persona = act.id_persona  ");
				stringSqlQuery.append(" left join fisicas f on vcp.id_persona = f.id_persona  ");
				stringSqlQuery.append(" left join ( ");
						stringSqlQuery.append(" select t.cve_clave_banxico, ctb.tipo_banxico,t.clave_banxico, t.nombre_banxico, cnbv.idactcnbv  ");
						stringSqlQuery.append(" from cat_claves_banxico t ");
						stringSqlQuery.append(" inner join cat_tipos_banxico ctb on t.cve_tipo_banxico = ctb.cve_tipo_banxico ");
						stringSqlQuery.append(" left join (  ");
								stringSqlQuery.append(" select abc.cve_clave_banxico, max(abc.idactcnbv) idactcnbv "); 
								stringSqlQuery.append(" from FMATF_T_ACTECO_BANXICO_CNBV abc   ");
								stringSqlQuery.append(" group by abc.cve_clave_banxico  ");
						stringSqlQuery.append(" ) cnbv on t.cve_clave_banxico = cnbv.cve_clave_banxico "); 
				stringSqlQuery.append(" ) act2 on f.cve_clave_banxico = act2.cve_clave_banxico  ");
		stringSqlQuery.append(" ) ie on op.ID_PROS_OPER = ie.ID_PROS_OPER ");
		
	      //Mensualidad correcta
	      stringSqlQuery.append(" LEFT JOIN( ");
	      stringSqlQuery.append("     select a.id_oper, a.numero_recibo, a.amortizacion + a.interes + a.iva + a.extra + nvl(bci.comision,0) + nvl(bci.iva_comision,0) mensualidad ");
	      stringSqlQuery.append("     from amortizaciones a "); 
	      stringSqlQuery.append("     left join Fmatf_t_Bit_Comision_Interes bci on bci.id_oper = a.id_oper and bci.recibo = a.numero_recibo ");
	      stringSqlQuery.append("      where a.fecha_inicio = :fechaMen + 1   ");
	      stringSqlQuery.append(" ) men on rc.id_oper = men.id_oper ");
		
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {		
		stringSqlQuery.append(" where rc.id_periodo = :periodo and rc.id_tipo_cartera = :tipoCartera ");
		
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("tipoCartera", idTipoCartera);
		query.setParameter("periodo", periodo);
		query.setParameter("fechaMen", fechaMen);
		//query.setParameter("propietario", idPropietario);
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" order by vcp.ID_PERSONA || (CASE WHEN vcp.TP = 1 THEN 'F' else 'M' end) --rc.ID_REPORTE ");
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlEPRCConsumo2017.class);
	}

}
