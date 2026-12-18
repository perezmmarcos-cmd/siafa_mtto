/**
 * 
 */
package finanmadrid.persistencia.dml.saldos;

import org.hibernate.Query;

import finanmadrid.persistencia.dml.Inserter;

/**
 * @author AMARROQUIN
 *
 */
public class SaldosOperacionesTodoInserter extends Inserter {

	private Long idPeriodo;
	private Long idPropietario;
	
	public SaldosOperacionesTodoInserter(Long idPeriodo, Long idPropietario) {
		super();
		this.idPeriodo = idPeriodo;
		this.idPropietario=   idPropietario;
	}
	
	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.dml.Inserter#addInsert(java.lang.StringBuilder)
	 */
	@Override
	protected void addInsert(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("insert into FMATF_T_REPORTE_COBRANZA   ");
	}

	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.dml.Inserter#addProjetion(java.lang.StringBuilder)
	 */
	@Override
	protected void addProjetion(StringBuilder stringSqlQuery) {
		  stringSqlQuery.append(" select  ");
		  stringSqlQuery.append("     vfpco.id_periodo, ");
		  stringSqlQuery.append("     op.id_propietario, ");
		  stringSqlQuery.append("     op.id_oper,");
		  stringSqlQuery.append("     op.numero_contrato CONTRATO, ");
		  stringSqlQuery.append("     CASE ");
		  stringSqlQuery.append("        WHEN vcp.TP = 1 THEN ");
		  stringSqlQuery.append("         vcp.PATERNO || ' ' || vcp.MATERNO || ' ' || vcp.NOMBRE ");
		  stringSqlQuery.append("        else ");
		  stringSqlQuery.append("         vcp.NOMBRE ");
		  stringSqlQuery.append("     END nombre_cliente, ");
		  stringSqlQuery.append("     ctc.descripcion tipo_cartera, ");
		  stringSqlQuery.append("     to_char(op.fecha_firma,'dd/mm/RRRR' ) FECHA_FIRMA, ");
		  stringSqlQuery.append("     to_char(trunc(op.fecha_activacion) ,'dd/mm/RRRR' ) fecha_activacion,       ");
		  stringSqlQuery.append("     to_char(am.fecha_inicio,'dd/mm/RRRR' ) fecha_inicio, ");
		  stringSqlQuery.append("     to_char(am.fecha_fin,'dd/mm/RRRR' ) fecha_fin, ");
		  stringSqlQuery.append("     trunc(NVL(months_between(am.fecha_fin, am.fecha_inicio),0),0) plazo_actual, ");
		  stringSqlQuery.append("     ts.tasa_anual,      /*eprc_ant.etapa_actual etapa_actual_P_ant,*/ ");
		  stringSqlQuery.append("     case when eprc.etapa_anterior is null  ");
		  stringSqlQuery.append("         then case when eprc_ant.etapa_actual is null  ");
		  stringSqlQuery.append("             then  ");
		  stringSqlQuery.append("                 case when trunc(op.fecha_activacion) between trunc(vfpco.Fecha_inicio) and trunc(vfpco.Fecha_fin) then ");
		  stringSqlQuery.append("                     'ETAPA 0' else ");
		  stringSqlQuery.append("                     'N/D' END/*etapa_fallido.etapa_actual */ ");
		  stringSqlQuery.append("                 else eprc_ant.etapa_actual  ");
		  stringSqlQuery.append("             end ");
		  stringSqlQuery.append("         else eprc.etapa_anterior  ");
		  stringSqlQuery.append("     end etapa_anterior,               ");
		  stringSqlQuery.append("     case when eprc.etapa_actual  is null and cso.cve_status in(9,18,21,58,31,24) then eprc_ant.etapa_actual else nvl(eprc.etapa_actual,eprc_ant.etapa_actual)  ");
		  stringSqlQuery.append("     end etapa_actual,/*eprc.etapa_actual etapa_actual_real ,etapa_fallido.etapa_actual,*/ ");
		  stringSqlQuery.append("     cat_sub_est.descripcion sub_est_fallido, ");
		  stringSqlQuery.append("     cso.descripcion estatus, ");
		  stringSqlQuery.append("     /*SECCION COMISION POR APERTURA*/ ");
		  stringSqlQuery.append("     case when trunc(op.fecha_activacion) between trunc(vfpco.Fecha_inicio) and trunc(vfpco.Fecha_fin) then      0  ");
		  stringSqlQuery.append("     when cso.cve_status = 58 and fallidos.fecha  is null then 0 ");
		  stringSqlQuery.append("     else ");
		  stringSqlQuery.append("       nvl(comision.comision_pendiente,0) ");
		  stringSqlQuery.append("     END comision_x_devengar, ");
		  stringSqlQuery.append("     case when trunc(op.fecha_activacion) between trunc(vfpco.Fecha_inicio) and trunc(vfpco.Fecha_fin) then      0  ");
		  stringSqlQuery.append("     when cso.cve_status = 58 and fallidos.fecha  is null then 0 ");
		  stringSqlQuery.append("     else ");
		  stringSqlQuery.append("       nvl(comision.comision_por_cobrar,0) ");
		  stringSqlQuery.append("     END comision_por_cobrar, ");
		  stringSqlQuery.append("     case when trunc(op.fecha_activacion) between trunc(vfpco.Fecha_inicio) and trunc(vfpco.Fecha_fin) then      0   ");
		  stringSqlQuery.append("     when cso.cve_status = 58 and fallidos.fecha  is null then 0    ");
		  stringSqlQuery.append("     else ");
		  stringSqlQuery.append("       nvl(comision.saldo_comision_inicio,0) ");
		  stringSqlQuery.append("     END comision_inicio_periodo, ");
		  stringSqlQuery.append("     case when trunc(op.fecha_activacion) between trunc(vfpco.Fecha_inicio) and trunc(vfpco.Fecha_fin) then ");
		  stringSqlQuery.append("       nvl(comision.saldo_comision_inicio,0)  ");
		  stringSqlQuery.append("     else      0 ");
		  stringSqlQuery.append("     END nvas_disposiciones_comision, ");
		  stringSqlQuery.append("     nvl(comision.cobro_comision_mes,0) COBRO_COMISION_MES_SIN_IVA, /*mpm*/ ");
		  stringSqlQuery.append("     case when  nvl(trunc(fallidos.fecha),to_date('01092012', 'ddmmrrrr')) >= vfpco.Fecha_inicio ");
		  stringSqlQuery.append("         then  nvl(comision.saldo_comision_x_cobrar_cierre,0)  ");
		  stringSqlQuery.append("         when cso.cve_status = 58 and fallidos.fecha  is null then 0 ");
		  stringSqlQuery.append("         else  0 ");
		  stringSqlQuery.append("     end saldo_comision_x_cobrar_cierre_fallido, ");
		  stringSqlQuery.append("     case when  nvl(trunc(fallidos.fecha),to_date('01092012', 'ddmmrrrr')) >= vfpco.Fecha_inicio ");
		  stringSqlQuery.append("         then  0 ");
		  stringSqlQuery.append("         when cso.cve_status = 58 and fallidos.fecha  is null then 0 ");
		  stringSqlQuery.append("         else  nvl(comision.saldo_comision_x_cobrar_cierre,0)  ");
		  stringSqlQuery.append("     end saldo_comision_x_cobrar_cierre,   ");
		  stringSqlQuery.append("     /*SECCION COMISION POR APERTURA IVA*/ ");
		  stringSqlQuery.append("     case when trunc(op.fecha_activacion) between trunc(vfpco.Fecha_inicio) and trunc(vfpco.Fecha_fin) then ");
		  stringSqlQuery.append(" 0 ");
		  stringSqlQuery.append("       when cso.cve_status = 58 and fallidos.fecha  is null then 0 ");
		  stringSqlQuery.append("       else ");
		  stringSqlQuery.append("       nvl(comision.iva_comision_pendiente,0) ");
		  stringSqlQuery.append("     END IVA_comision_x_devengar, ");
		  stringSqlQuery.append("     case when trunc(op.fecha_activacion) between trunc(vfpco.Fecha_inicio) and trunc(vfpco.Fecha_fin) then      0  ");
		  stringSqlQuery.append("       when cso.cve_status = 58 and fallidos.fecha  is null then 0 ");
		  stringSqlQuery.append("       else ");
		  stringSqlQuery.append("       nvl(comision.iva_comision_por_cobrar,0) ");
		  stringSqlQuery.append("     END iva_comision_por_cobrar, ");
		  stringSqlQuery.append("     case when trunc(op.fecha_activacion) between trunc(vfpco.Fecha_inicio) and trunc(vfpco.Fecha_fin) then      0  ");
		  stringSqlQuery.append("       when cso.cve_status = 58 and fallidos.fecha  is null then 0 ");
		  stringSqlQuery.append("       else ");
		  stringSqlQuery.append("       nvl(comision.saldo_IVA_comision_inicio,0) ");
		  stringSqlQuery.append("     END IVA_comision_inicio_periodo, ");
		  stringSqlQuery.append("     case when trunc(op.fecha_activacion) between trunc(vfpco.Fecha_inicio) and trunc(vfpco.Fecha_fin) then ");
		  stringSqlQuery.append("       nvl(comision.saldo_IVA_comision_inicio,0)  ");
		  stringSqlQuery.append("       when cso.cve_status = 58 and fallidos.fecha  is null then 0 ");
		  stringSqlQuery.append("       else      0 ");
		  stringSqlQuery.append("     END IVA_comision_inicio_periodo_nva_disp,     ");
		  stringSqlQuery.append("     nvl(comision.cobro_IVAcomision_mes,0) COBRO_IVA_COMISION_MES,/*mpm*/ ");
		  stringSqlQuery.append("     case when  nvl(trunc(fallidos.fecha),to_date('01092012', 'ddmmrrrr')) >= vfpco.Fecha_inicio/*  and vfpco.Fecha_fin */ ");
		  stringSqlQuery.append("         then   nvl(comision.saldo_IVA_comisio_x_cobrar_cierre,0) ");
		  stringSqlQuery.append("         when cso.cve_status = 58 and fallidos.fecha  is null then 0 ");
		  stringSqlQuery.append("         else  0 ");
		  stringSqlQuery.append("     end SALDO_IVA_COMISION_X_COBRAR_CIERRE_FALLIDO,  ");
		  stringSqlQuery.append("     case when  nvl(trunc(fallidos.fecha),to_date('01092012', 'ddmmrrrr'))  >= vfpco.Fecha_inicio/*  and vfpco.Fecha_fin */ ");
		  stringSqlQuery.append("         then  0 ");
		  stringSqlQuery.append("         when cso.cve_status = 58 and fallidos.fecha  is null then 0 ");
		  stringSqlQuery.append("         else  nvl(comision.saldo_IVA_comisio_x_cobrar_cierre,0) ");
		  stringSqlQuery.append("     end SALDO_IVA_COMISION_X_COBRAR_CIERRE,  ");
		  stringSqlQuery.append("     /*COBRO TOTAL COMISION CON IVA*/ ");
		  stringSqlQuery.append("     nvl(comision.cobro_comision_mes,0) + nvl(comision.cobro_IVAcomision_mes,0) COBRO_TOTAL_COMISION_MES_CON_IVA, ");
		  stringSqlQuery.append("     /*SALDOS COMISION CON IVA*/ ");
		  stringSqlQuery.append("     case when nvl(restructurados.importe_cap_restructurado,0) > 0  ");
		  stringSqlQuery.append("         then   nvl(comision.saldo_comision_x_cobrar_cierre,0) +  nvl(comision.saldo_IVA_comisio_x_cobrar_cierre,0) ");
		  stringSqlQuery.append("     when nvl(trunc(fallidos.fecha),to_date('01092012', 'ddmmrrrr')) >= vfpco.Fecha_inicio ");
		  stringSqlQuery.append("         then 0 ");
		  stringSqlQuery.append("     when cso.cve_status = 58 and fallidos.fecha  is null then 0 ");
		  stringSqlQuery.append("     else 0  ");
		  stringSqlQuery.append("     end COMISION_RESTRUCTURA,   /*restructurados.importe_comi_apertura + restructurados.importe_iva_apertura  comision_total_desde_reest,*/ ");
		  stringSqlQuery.append("     case when nvl(restructurados.importe_cap_restructurado,0) > 0  ");
		  stringSqlQuery.append("         then  0 ");
		  stringSqlQuery.append("     when  nvl(trunc(fallidos.fecha),to_date('01092012', 'ddmmrrrr'))  >= vfpco.Fecha_inicio ");
		  stringSqlQuery.append("         then  nvl(comision.saldo_comision_x_cobrar_cierre,0) +  nvl(comision.saldo_IVA_comisio_x_cobrar_cierre,0) ");
		  stringSqlQuery.append("     when cso.cve_status = 58 and fallidos.fecha  is null then 0 ");
		  stringSqlQuery.append("     else  0 ");
		  stringSqlQuery.append("     end TOTAL_COMISION_FALLIDOS_CON_IVA,     ");
		  stringSqlQuery.append("     case when nvl(restructurados.importe_cap_restructurado,0) > 0  ");
		  stringSqlQuery.append("         then  0 ");
		  stringSqlQuery.append("     when nvl(trunc(fallidos.fecha),to_date('01092012', 'ddmmrrrr')) >= vfpco.Fecha_inicio ");
		  stringSqlQuery.append("         then 0 ");
		  stringSqlQuery.append("     when cso.cve_status = 58 and fallidos.fecha  is null then 0 ");
		  stringSqlQuery.append("     else ");
		  stringSqlQuery.append("         nvl(comision.saldo_comision_x_cobrar_cierre,0) +  nvl(comision.saldo_IVA_comisio_x_cobrar_cierre,0) ");
		  stringSqlQuery.append("     end SALDO_TOTAL_COMISION_CIERRE_CON_IVA, ");
		  stringSqlQuery.append("     /*SECCION CAPITAL*/ ");
		  stringSqlQuery.append("     case when op.ID_TIPO_CARTERA= 1 then nvl(eprc_ant.saldo,0) else nvl(sldos_ant.capital,0) end SALDO_INICIAL_EPRC_MAS_COM,/*mpm*/ ");
		  stringSqlQuery.append("     case when nvl(from_restructurado.importe_capital_inicial,0) > 0  ");
		  stringSqlQuery.append("         then  nvl(from_restructurado.importe_capital_inicial,0)  ");
		  stringSqlQuery.append("     when cso.cve_status = 58 and fallidos.fecha  is null then 0 ");
		  stringSqlQuery.append("     else 0   ");
		  stringSqlQuery.append("     end    SALDO_CAPITAL_INICIO_PERIODO_REST, ");
		  stringSqlQuery.append("     /*seccion seguros*/ ");
		  stringSqlQuery.append("     nvl(cnt.incremento_vida,0) INCREMENTO_RENOV_SEG_VIDA, ");
		  stringSqlQuery.append("     nvl(cnt.incremento_auto,0) INCREMENTO_RENOV_SEG_AUTO, ");
		  
		  stringSqlQuery.append("     nvl(cnt.incremento_vida + NVL(cnt.incremento_Funerario,0)+ cnt.incremento_auto,0) INCREMENTO_RENOV, ");
		  stringSqlQuery.append("     case when trunc(op.fecha_activacion) between trunc(vfpco.Fecha_inicio) and trunc(vfpco.Fecha_fin) and ");
		  stringSqlQuery.append("          nvl(from_restructurado.importe_capital_inicial,0)=0 then ");
		  stringSqlQuery.append("       sca.saldo_capital + abs(nvl(cnt.capital,0)) + abs(nvl(cnt.comision,0)) ");
		  stringSqlQuery.append("     else      0 ");
		  stringSqlQuery.append("     END NUEVAS_DISPOSICIONES, ");
		  stringSqlQuery.append(" /*    sca.saldo_capital,*/ ");
		  stringSqlQuery.append("     nvl(cnt.capital,0) + nvl(cnt.comision,0) COBRO_TOTAL_CAPITAL_CON_COMISION, ");
		  stringSqlQuery.append("     nvl(cnt.capital,0) COBRO_CAPITAL_DEL_MES, ");
		  stringSqlQuery.append("      ");
		  stringSqlQuery.append("     case when nvl(restructurados.importe_cap_restructurado,0) > 0  ");
		  stringSqlQuery.append("         then  restructurados.importe_cap_restructurado ");
		  stringSqlQuery.append("     when nvl(trunc(fallidos.fecha),to_date('01092012', 'ddmmrrrr')) >= vfpco.Fecha_inicio ");
		  stringSqlQuery.append("         then 0 ");
		  stringSqlQuery.append("     when cso.cve_status = 58 and fallidos.fecha  is null then 0 ");
		  stringSqlQuery.append("     else 0 ");
		  stringSqlQuery.append("     end CAPITAL_REESTRUCTURADO,    ");
		  stringSqlQuery.append("     case when nvl(restructurados.importe_cap_restructurado,0) > 0  ");
		  stringSqlQuery.append("         then  0 ");
		  stringSqlQuery.append("     when nvl(trunc(fallidos.fecha),to_date('01092012', 'ddmmrrrr')) >= vfpco.Fecha_inicio ");
		  stringSqlQuery.append("         then  ");
		  stringSqlQuery.append("           case when op.ID_TIPO_CARTERA= 1 then nvl(eprc_ant.saldo,0) else nvl(sldos_ant.capital,0) end ");
		  stringSqlQuery.append("           + NVL(cnt.incremento_vida,0) + NVL(cnt.incremento_Funerario,0)+ NVL(cnt.incremento_auto,0) +nvl(cnt.capital,0) - ");
		  stringSqlQuery.append("           (nvl(comision.saldo_comision_x_cobrar_cierre,0) +nvl(comision.saldo_IVA_comisio_x_cobrar_cierre,0) -  ");
		  stringSqlQuery.append("           (nvl(comision.cobro_comision_mes,0) + nvl(comision.cobro_IVAcomision_mes,0))) ");
		  stringSqlQuery.append("     when cso.cve_status = 58 and fallidos.fecha  is null then 0 ");
		  stringSqlQuery.append("     else 0 ");
		  stringSqlQuery.append("     end CAPITAL_FALLIDOS_ANULADOS_SIN_COM, ");
		  stringSqlQuery.append("     case when nvl(restructurados.importe_cap_restructurado,0) > 0  ");
		  stringSqlQuery.append("         then  0 ");
		  stringSqlQuery.append("     when nvl(trunc(fallidos.fecha),to_date('01092012', 'ddmmrrrr')) >= vfpco.Fecha_inicio ");
		  stringSqlQuery.append("         then 0            ");
		  stringSqlQuery.append("     when cso.cve_status = 58 and fallidos.fecha  is null then 0 ");
		  stringSqlQuery.append("     else  ");
		  stringSqlQuery.append("       case when trunc(op.fecha_activacion) between trunc(vfpco.Fecha_inicio) and trunc(vfpco.Fecha_fin) then ");
		  stringSqlQuery.append("           sca.saldo_capital ");
		  stringSqlQuery.append("       else ");
		  stringSqlQuery.append("           case when op.ID_TIPO_CARTERA= 1 then nvl(eprc_ant.saldo,0) else nvl(sldos_ant.capital,0) end ");
		  stringSqlQuery.append("           + NVL(cnt.incremento_vida,0) + NVL(cnt.incremento_Funerario,0)+ NVL(cnt.incremento_auto,0) +nvl(cnt.capital,0) + nvl(comision.cobro_comision_mes,0) + nvl(comision.cobro_IVAcomision_mes,0) ");
		  stringSqlQuery.append("       END ");
		  stringSqlQuery.append("     end SALDO_CAPITAL_CIERRE_CALC_CON_COM, ");
		  stringSqlQuery.append("     /*eprc.saldo saldo_final_eprc_mas_com,*/ ");
		  stringSqlQuery.append("     case when cso.cve_status = 58 and fallidos.fecha  is null then            0 ");
		  stringSqlQuery.append("          when op.ID_TIPO_CARTERA= 1 then  ");
		  stringSqlQuery.append("            nvl(eprc_ant.interes,0)  ");
		  stringSqlQuery.append("          else ");
		  stringSqlQuery.append("            nvl(sldos_ant.interes, 0) ");
		  stringSqlQuery.append("     END    INTERES_EPRC_INI, ");
		  stringSqlQuery.append("     case when cso.cve_status = 58 and fallidos.fecha  is null then 0 ");
		  stringSqlQuery.append("     else ");
		  stringSqlQuery.append("       nvl(sldos_ant.iva_interes,0) END  ");
		  stringSqlQuery.append("       IVA_INTERES_EPRC_INI_P, ");
		  stringSqlQuery.append("     nvl(CNT.prov_interes,0) PROV_INTERES, ");
		  stringSqlQuery.append("     nvl(CNT.IVA_PROV,0) IVA_PROV_INTERES_24030804, ");
		  stringSqlQuery.append("     /*  CNT.com_provision,*/ ");
		  stringSqlQuery.append("     nvl(cnt.INTERES,0) INTERES_COBRADO,/*trunc(fallidos.fecha) fecha_fallido,*/ ");
		  stringSqlQuery.append("     nvl(cnt.IVA,0) IVA_INTERES_COBRADO,     ");
		  stringSqlQuery.append("     case when nvl(trunc(fallidos.fecha),to_date('01092012', 'ddmmrrrr')) >= vfpco.Fecha_inicio ");
		  stringSqlQuery.append("       then ");
		  stringSqlQuery.append("         case when op.ID_TIPO_CARTERA= 1 then nvl(eprc_ant.interes,0) else nvl(sldos_ant.interes, 0) END         ");
		  stringSqlQuery.append("         + nvl(CNT.prov_interes,0)+nvl(cnt.INTERES,0) ");
		  stringSqlQuery.append("       when cso.cve_status = 58 and fallidos.fecha  is null then 0 ");
		  stringSqlQuery.append("       else ");
		  stringSqlQuery.append(" 0 ");
		  stringSqlQuery.append("     END INTERES_FALLIDO, ");
		  stringSqlQuery.append("     case when nvl(trunc(fallidos.fecha),to_date('01092012', 'ddmmrrrr')) >= vfpco.Fecha_inicio ");
		  stringSqlQuery.append("       then ");
		  stringSqlQuery.append("        nvl(sldos_ant.iva_interes,0) + nvl(CNT.IVA_PROV,0)+nvl(cnt.IVA,0) ");
		  stringSqlQuery.append("       when cso.cve_status = 58 and fallidos.fecha  is null then 0 ");
		  stringSqlQuery.append("       else ");
		  stringSqlQuery.append(" 0 ");
		  stringSqlQuery.append("     END IVA_INTERES_FALLIDO_P, ");
		  stringSqlQuery.append("     case when nvl(trunc(fallidos.fecha),to_date('01092012', 'ddmmrrrr')) >= vfpco.Fecha_inicio ");
		  stringSqlQuery.append("       then ");
		  stringSqlQuery.append(" 0 ");
		  stringSqlQuery.append("       when cso.cve_status = 58 and fallidos.fecha  is null then 0 ");
		  stringSqlQuery.append("       else ");
		  stringSqlQuery.append("         case when op.ID_TIPO_CARTERA= 1 then nvl(eprc_ant.interes,0) else nvl(sldos_ant.interes, 0) END ");
		  stringSqlQuery.append("         + nvl(CNT.prov_interes,0)+nvl(cnt.INTERES,0) ");
		  stringSqlQuery.append("     END  SALDO_INTERES_CALC, ");
		  stringSqlQuery.append("     case when nvl(trunc(fallidos.fecha),to_date('01092012', 'ddmmrrrr')) >= vfpco.Fecha_inicio ");
		  stringSqlQuery.append("       then        0 ");
		  stringSqlQuery.append("       when cso.cve_status = 58 and fallidos.fecha  is null then 0 ");
		  stringSqlQuery.append("         else ");
		  stringSqlQuery.append("         nvl(sldos_ant.iva_interes,0) + nvl(CNT.IVA_PROV,0)+nvl(cnt.IVA,0) ");
		  stringSqlQuery.append("     END  IVA_SALDO_INTERES_CALC_P, ");
		  stringSqlQuery.append("    /* sldos_ant.iva_interes IVA_SALDO_INTERES_CALC_P,*/ ");
		  stringSqlQuery.append("     nvl(CNT.moratorio_interes,0) intereses_moratorios, ");
		  stringSqlQuery.append("     nvl(CNT.iva_moratorio_interes,0) iva_moratorio_interes, ");
		  stringSqlQuery.append("     nvl(CNT.pena_liq_anticipada,0) intereses_pena_liq_antic, ");
		  stringSqlQuery.append("     nvl(CNT.saldo_favor,0) interes_saldo_favor, ");
		  stringSqlQuery.append("     nvl(CNT.interes_fallido,0) RECUPERACION_FALLIDO,     ");
		  stringSqlQuery.append("     op.ID_TIPO_CARTERA, ");
		  stringSqlQuery.append("     NVL(cnt.incremento_Funerario,0) INCREMENTO_RENOV_FUNERARIO ");
		  stringSqlQuery.append("      ");
		  stringSqlQuery.append("      ");
		  stringSqlQuery.append("     from operaciones op ");
		  stringSqlQuery.append("     left join vw_fecha_periodo_conta vfpco on vfpco.id_periodo = :idPeriodo        ");
		  stringSqlQuery.append("     left  join fmatf_t_fallidos_sub_estatus fallidos on op.id_oper= fallidos.id_oper and fallidos.id_periodo = :idPeriodo ");
		  stringSqlQuery.append("     left join FMATF_CAT_SUB_ESTATUS cat_sub_est on fallidos.id_sub_estatus_actual=  cat_sub_est.id_sub_estatus ");
		  stringSqlQuery.append("     /*  left join fmatf_t_fallidos_sub_estatus fallidos on fallidos.id_oper = op.id_oper*/ ");
		  stringSqlQuery.append("     inner join prospecto_operaciones po ");
		  stringSqlQuery.append("         on  op.id_pros_oper = po.id_pros_oper    ");
		  stringSqlQuery.append("          ");
		  stringSqlQuery.append("     inner join cat_status_operacion cso ");
		  stringSqlQuery.append("         on po.cve_status = cso.cve_status ");
		  stringSqlQuery.append("     left join fmatf_t_cat_tipos_cartera ctc ");
		  stringSqlQuery.append("         on op.id_tipo_cartera = ctc.id_tipo_cartera ");
		  stringSqlQuery.append("     left join vw_clientes_prospecto vcp ");
		  stringSqlQuery.append("         on op.id_pros_oper = vcp.ID_PROS_OPER ");
		  stringSqlQuery.append("     inner join ( ");
		  stringSqlQuery.append("         select id_oper,trunc(max(CASE WHEN NUMERO_RECIBO = 1 THEN add_months(FECHA_FIN+1,-1) END) ) fecha_inicio , ");
		  stringSqlQuery.append("             trunc(max(FECHA_FIN+1)) fecha_fin ");
		  stringSqlQuery.append("         from amortizaciones group by id_oper ");
		  stringSqlQuery.append("     ) am on op.id_oper = am.id_oper ");
		  stringSqlQuery.append("     left JOIN vw_tasas_operaciones ts ON  op.id_pros_oper = ts.id_pros_oper ");
		  stringSqlQuery.append("     left join( ");
		  stringSqlQuery.append("         select o.id_oper, ");
		  stringSqlQuery.append("               ree.importe_comi_apertura ,  ");
		  stringSqlQuery.append("               ree.importe_iva_apertura, ");
		  stringSqlQuery.append("               (ree.importe_financiado -ree.importe_comi_apertura-ree.importe_iva_apertura) importe_cap_restructurado ");
		  stringSqlQuery.append("         from fmatf_t_rel_reestructurados ree ");
		  stringSqlQuery.append("         inner join operaciones o on ree.id_oper = o.id_oper ");
		  stringSqlQuery.append("         inner join prospecto_operaciones pro on ree.id_pros_oper = pro.id_pros_oper ");
		  stringSqlQuery.append("         inner join operaciones o2 on pro.id_pros_oper = o2.id_pros_oper ");
		  stringSqlQuery.append("         left join vw_fecha_periodo_conta vfpc on vfpc.id_periodo = :idPeriodo ");
		  stringSqlQuery.append("         where trunc(o2.fecha_activacion) between vfpc.Fecha_inicio and vfpc.Fecha_fin ");
		  stringSqlQuery.append("     ) restructurados on op.id_oper =restructurados.id_oper ");
		  stringSqlQuery.append("     left join ( ");
		  stringSqlQuery.append("         select o.id_oper,  ");
		  stringSqlQuery.append("                  o.fecha_activacion, ");
		  stringSqlQuery.append("                  (ree.importe_financiado -ree.importe_comi_apertura-ree.importe_iva_apertura) importe_capital_inicial ");
		  stringSqlQuery.append("         from operaciones o ");
		  stringSqlQuery.append("         inner join fmatf_t_rel_reestructurados ree on o.id_pros_oper =  ree.id_pros_oper ");
		  stringSqlQuery.append("         left join vw_fecha_periodo_conta vfpc on vfpc.id_periodo = :idPeriodo   ");
		  stringSqlQuery.append("         where trunc(o.fecha_activacion) between vfpc.Fecha_inicio and vfpc.Fecha_fin ");
		  stringSqlQuery.append("     ) from_restructurado on op.id_oper = from_restructurado.id_oper ");
		  stringSqlQuery.append("     left outer join vw_fecha_periodo_conta vfpc   on vfpc.id_periodo = :idPeriodo ");
		  stringSqlQuery.append("     left join ( ");
		  stringSqlQuery.append("         select  id_oper, saldo,id_periodo,estatus_act.descripcion etapa_actual, estatus_ant.descripcion etapa_anterior,intereses_dev interes ");
		  stringSqlQuery.append("         from ( ");
		  stringSqlQuery.append("             select eprc_con.id_oper, eprc_con.saldo_capital saldo,eprc_con.id_periodo,eprc_con.etapa_actual,eprc_con.etapa_anterior, ");
		  stringSqlQuery.append("             eprc_con.intereses_dev ");
		  stringSqlQuery.append("             from FMATF_T_EPRC_CONSUMO eprc_con/* where eprc_con.etapa_Actual is not null*/ ");
		  stringSqlQuery.append("             union  ");
		  stringSqlQuery.append("             select  eprc_con_cib.id_oper, eprc_con_cib.saldo_capital saldo,eprc_con_cib.id_periodo,eprc_con_cib.etapa_actual,eprc_con_cib.etapa_anterior, ");
		  stringSqlQuery.append("             eprc_con_cib.intereses_dev ");
		  stringSqlQuery.append("             from FMATF_T_EPRC_CIBCO_CONSUMO eprc_con_cib ");
		  stringSqlQuery.append("             union  ");
		  stringSqlQuery.append("             select  eprc_com.id_oper, eprc_com.saldo_cartera saldo, eprc_com.id_periodo,eprc_com.etapa_actual,eprc_com.etapa_anterior, ");
		  stringSqlQuery.append("             0 intereses_dev ");
		  stringSqlQuery.append("             from FMATF_T_EPRC_COMERCIAL eprc_com ");
		  stringSqlQuery.append("             union ");
		  stringSqlQuery.append("             select eprc_com_cib.id_oper, eprc_com_cib.saldo_cartera saldo, eprc_com_cib.id_periodo,eprc_com_cib.etapa_actual,eprc_com_cib.etapa_anterior, ");
		  stringSqlQuery.append("             0 intereses_dev ");
		  stringSqlQuery.append("             from FMATF_T_EPRC_CIBCO_COMERCIAL eprc_com_cib ");

		  stringSqlQuery.append("             union   ");
	      stringSqlQuery.append("             select bcon.id_oper, bcon.saldo_capital saldo,bcon.id_periodo,bcon.etapa_actual,bcon.etapa_anterior, bcon.intereses_dev   ");
	      stringSqlQuery.append("             	         from FMATF_T_EPRC_BANCOPPEL_CONSUMO bcon ");
//	      		+ ") eprc_ ");
	      
	      stringSqlQuery.append("             union  ");
	      stringSqlQuery.append("             select ipfcn.id_oper,ipfcn.saldo_capital saldo,ipfcn.id_periodo,ipfcn.etapa_actual,ipfcn.etapa_anterior,ipfcn.intereses_dev  ");
	      stringSqlQuery.append("             from fmatf_t_eprc_ipanfn_consumo ipfcn  ");
	      stringSqlQuery.append("             union  ");
	      stringSqlQuery.append("             select ipfcm.id_oper,ipfcm.saldo_cartera saldo,  ");
	      stringSqlQuery.append("                  ipfcm.id_periodo,ipfcm.etapa_actual,ipfcm.etapa_anterior,0 intereses_dev  ");
	      stringSqlQuery.append("             from fmatf_t_eprc_ipanfn_com ipfcm  ");
	      stringSqlQuery.append("             union  ");
	      stringSqlQuery.append("             select ipccn.id_oper,ipccn.saldo_capital saldo,ipccn.id_periodo,ipccn.etapa_actual,ipccn.etapa_anterior,ipccn.intereses_dev  ");
	      stringSqlQuery.append("                   from fmatf_t_eprc_ipanci_consumo ipccn  ");
	      stringSqlQuery.append("             union   ");
	      stringSqlQuery.append("             select ipccm.id_oper,ipccm.saldo_cartera saldo,ipccm.id_periodo,ipccm.etapa_actual,ipccm.etapa_anterior,0 intereses_dev ");
	      stringSqlQuery.append("                    from fmatf_t_eprc_ipanci_com ipccm  ");


		  stringSqlQuery.append("             ) eprc_ LEFT join fmatf_cat_sub_estatus estatus_act on eprc_.etapa_actual = estatus_act.id_sub_estatus ");
		  stringSqlQuery.append("             left join fmatf_cat_sub_estatus estatus_ant on eprc_.etapa_anterior = estatus_ant.id_sub_estatus ");
		  stringSqlQuery.append("             WHERE eprc_.Id_Periodo  =:idPeriodo ");
		  stringSqlQuery.append("     /*          AND id_oper=&idOper*/ ");
		  
		  stringSqlQuery.append("     ) eprc on op.id_oper = eprc.id_oper  ");
		  stringSqlQuery.append("     left join ( ");
		  stringSqlQuery.append("         select id_oper,  saldo,id_periodo ,intereses_dev interes,estatus_act.descripcion etapa_actual ");
		  stringSqlQuery.append("          from( ");
		  stringSqlQuery.append("           select eprc_con.id_oper, eprc_con.saldo_capital saldo,eprc_con.id_periodo, eprc_con.intereses_dev, eprc_con.etapa_actual ");
		  stringSqlQuery.append("           from FMATF_T_EPRC_CONSUMO eprc_con ");
		  stringSqlQuery.append("           union  ");
		  stringSqlQuery.append("           select  eprc_con_cib.id_oper,eprc_con_cib.saldo_capital saldo,eprc_con_cib.id_periodo, eprc_con_cib.intereses_dev, eprc_con_cib.etapa_actual ");
		  stringSqlQuery.append("           from FMATF_T_EPRC_CIBCO_CONSUMO eprc_con_cib ");
		  stringSqlQuery.append("           union  ");
		  stringSqlQuery.append("           select  eprc_com.id_oper,eprc_com.saldo_cartera saldo, eprc_com.id_periodo, 0 intereses_dev, eprc_com.etapa_actual ");
		  stringSqlQuery.append("           from FMATF_T_EPRC_COMERCIAL eprc_com ");
		  stringSqlQuery.append("           union ");
		  stringSqlQuery.append("           select eprc_com_cib.id_oper,eprc_com_cib.saldo_cartera saldo, eprc_com_cib.id_periodo, 0 intereses_dev , eprc_com_cib.etapa_actual ");
		  stringSqlQuery.append("           from FMATF_T_EPRC_CIBCO_COMERCIAL eprc_com_cib ");
		  
		  stringSqlQuery.append("            union ");
		  stringSqlQuery.append("           select bcon.id_oper,bcon.saldo_capital saldo, bcon.id_periodo,bcon.intereses_dev, bcon.etapa_actual ");
		  stringSqlQuery.append("              from FMATF_T_EPRC_BANCOPPEL_CONSUMO bcon   ");
		  
		  stringSqlQuery.append("  union  ");
		  stringSqlQuery.append("                         select ipfcn.id_oper,ipfcn.saldo_capital saldo,ipfcn.id_periodo,ipfcn.intereses_dev,ipfcn.etapa_actual  ");
		  stringSqlQuery.append("                                from fmatf_t_eprc_ipanfn_consumo ipfcn  ");
		  stringSqlQuery.append("                         union  ");
		  stringSqlQuery.append("                         select ipfcm.id_oper,ipfcm.saldo_cartera saldo, ");
		  stringSqlQuery.append("                                ipfcm.id_periodo,0 intereses_dev,ipfcm.etapa_actual  ");
		  stringSqlQuery.append("                         from fmatf_t_eprc_ipanfn_com ipfcm  ");
		  stringSqlQuery.append("                         union  ");
		  stringSqlQuery.append("                         select ipccn.id_oper,ipccn.saldo_capital saldo,ipccn.id_periodo,ipccn.intereses_dev,ipccn.etapa_actual                                ");
		  stringSqlQuery.append("                                from fmatf_t_eprc_ipanci_consumo ipccn  ");
		  stringSqlQuery.append("                         union   ");
		  stringSqlQuery.append("                         select ipccm.id_oper,ipccm.saldo_cartera saldo,ipccm.id_periodo,0 intereses_dev,ipccm.etapa_actual   ");
		  stringSqlQuery.append("                                from fmatf_t_eprc_ipanci_com ipccm  ");
		  
		  
		  stringSqlQuery.append("           )eprc_ ");
		  stringSqlQuery.append("           inner join fmatf_cat_sub_estatus estatus_act on eprc_.etapa_actual = estatus_act.id_sub_estatus ");
		  stringSqlQuery.append("           WHERE eprc_.Id_Periodo =(:idPeriodo -1)     /*AND       id_oper =&idOper*/ ");
		  stringSqlQuery.append("     ) eprc_ant on op.id_oper = eprc_ant.id_oper ");
		  stringSqlQuery.append("     left join (   ");
		  stringSqlQuery.append("         select ac.id_oper    ");
		  stringSqlQuery.append("         , sum(nvl(case when ac.id_cuenta in (13120200,13533200) and ct.id_proceso in (14) and ac.id_transaccion in(600, 601) then case ac.naturaleza when 'D' then ac.importe else -ac.importe  end else 0 end,0)) incremento_auto   ");
		  stringSqlQuery.append("         , sum(nvl(case when ac.id_cuenta in (13120200,13533200) and ct.id_proceso in (14) and ac.id_transaccion in(602, 603) then case ac.naturaleza when 'D' then ac.importe else -ac.importe  end else 0 end,0)) incremento_vida ");
		  stringSqlQuery.append("         , sum(nvl(case when ac.id_cuenta in (13120200,13533200) and ct.id_proceso in (14) and ac.id_transaccion in(604,605) then case ac.naturaleza when 'D' then ac.importe else -ac.importe  end else 0 end,0)) incremento_Funerario ");
		  stringSqlQuery.append("         , sum(nvl(case when ac.id_cuenta in (51400000) and ct.id_proceso in (2,6) then case ac.naturaleza when 'C' then ac.importe else -ac.importe  end else 0 end,0)) prov_interes   ");
		  stringSqlQuery.append("         , sum(nvl(case when ac.id_cuenta in (24030804)  and ct.id_proceso in (2,6) then case ac.naturaleza when 'C' then ac.importe else -ac.importe  end else 0 end,0)) IVA_PROV   ");
		  stringSqlQuery.append("         , sum(nvl(case when ac.id_cuenta in (51420000) and ct.id_proceso in (2,6) then case ac.naturaleza when 'C' then ac.importe else -ac.importe  end else 0 end,0)) moratorio_interes  ");
		  stringSqlQuery.append("         , sum(nvl(case when ac.id_cuenta in (24030806) and ct.id_proceso in (2,6) then case ac.naturaleza when 'C' then ac.importe else -ac.importe  end else 0 end,0)) iva_moratorio_interes   ");
		  stringSqlQuery.append("         , sum(nvl(case when ac.id_cuenta in (51460000) and ct.id_proceso in (2,6) then case ac.naturaleza when 'C' then ac.importe else -ac.importe  end else 0 end,0)) pena_liq_anticipada ");
		  stringSqlQuery.append("         , sum(nvl(case when ac.id_cuenta in (24020208) and ct.id_proceso in (2,6) then case ac.naturaleza when 'C' then ac.importe else -ac.importe  end else 0 end,0)) saldo_favor ");
		  stringSqlQuery.append("         , sum(nvl(case when ac.id_cuenta in (13120200,13120100,13533200,13530300) and ct.id_proceso = 2 then case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe end else 0 end,0)) capital   ");
		  stringSqlQuery.append("         , sum(nvl(case when ac.id_cuenta in (14010309) and ct.id_proceso = 2 then case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe end else 0 end,0)) comision  ");
		  stringSqlQuery.append("           ");
		  stringSqlQuery.append("         , sum(nvl(case when ac.id_cuenta in (13190500,13720200,13190800,13720100,51400000,13720500,51470000,13720600,13720700,13720800)  and ct.id_proceso = 2  ");
		  stringSqlQuery.append("         then case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe end else 0 end,0)) interes   ");
		  stringSqlQuery.append("          ");
		  stringSqlQuery.append("         , sum(nvl(case when(ac.id_cuenta in (14030002,14030200,24030804,14040200,14080205,14080208,14080207,14080206,14030100) or (ac.id_cuenta in (24030806) and ac.id_transaccion = 225) )   ");
		  stringSqlQuery.append("         and ct.id_proceso = 2 then case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe  end else 0 end,0)) IVA   ");
		  stringSqlQuery.append("          ");
		  stringSqlQuery.append("         , sum(nvl(case when ac.id_cuenta in (51030001)  and ct.id_proceso = 2  then case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe end else 0 end,0)) interes_fallido ");
		  stringSqlQuery.append("         , sum(nvl(case when ac.id_cuenta in (24030806) and ac.id_transaccion <> 225 and ct.id_proceso = 2 then case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe  end else 0 end,0)) c_24030806   ");
		  stringSqlQuery.append("         , sum(nvl(case when ac.id_cuenta = 14080200 then case when ac.naturaleza = 'D' then ac.importe else -1 * ac.importe end else 0 end,0))  com_pendiente   ");
		  stringSqlQuery.append("         , sum(nvl(case when ac.id_cuenta = 14080201 then case when ac.naturaleza = 'D' then ac.importe else -1 * ac.importe end else 0 end,0))  com_pendiente_iva   ");
		  stringSqlQuery.append("         , sum(nvl(case when ac.id_cuenta = 53050002 and ac.id_transaccion in (114,214) and c.id_periodo = :idPeriodo  then case when ac.naturaleza = 'D' then ac.importe else -1 * ac.importe end else 0 end,0))  com_provision   ");
		  stringSqlQuery.append("         , sum(nvl(case when ac.id_cuenta = 24030702 and ac.id_transaccion in (114,214) and c.id_periodo = :idPeriodo  then case when ac.naturaleza = 'D' then ac.importe else -1 * ac.importe end else 0 end,0))  com_provision_iva         ");
		  stringSqlQuery.append("         , sum(nvl(case when (ac.id_cuenta in (13720600,13720500,13720700,13720800)) and ct.id_proceso = 2 then case ac.naturaleza when 'C' then ac.importe * -1 else  ac.importe end else  0 end, 0)) comision_interes_cconta   ");
		  stringSqlQuery.append("         , sum(nvl(case when (ac.id_cuenta in (14080205,14080206,14080207,14080208)) and ct.id_proceso = 2 then case ac.naturaleza when 'C' then  ac.importe * -1 else ac.importe end else 0 end, 0)) iva_comi_int_cantic         ");
		  stringSqlQuery.append("         from asientos_contables ac   ");
		  stringSqlQuery.append("         inner join operaciones op on ac.id_oper = op.id_oper  ");
		  stringSqlQuery.append("         inner join contabilidad c on ac.id_contabilidad = c.id_contabilidad and c.id_periodo =:idPeriodo  ");
		  stringSqlQuery.append("         inner join cat_transacciones ct on ac.id_transaccion = ct.id_transaccion and ct.id_proceso in (6,2,7,14)   ");
		  stringSqlQuery.append("         where ac.id_cuenta in (13120200  ,13533200  ,51400000  ,24030804  ,51420000  ,24030806  , ");
		  stringSqlQuery.append("               51460000  ,24020208  ,13120100  ,13530300  ,14010309  ,13190500  ,13720200  ,13190800  ,13720100  , ");
		  stringSqlQuery.append("               13720500  ,51470000  ,13720600  ,13720700  ,13720800  ,14030002  ,14030200  ,14040200  ,14080205  , ");
		  stringSqlQuery.append("               14080208  ,14080207  ,14080206  ,14030100  ,51030001  ,14080200  ,14080201  ,53050002  ,24030702   ");
		  stringSqlQuery.append("               )    ");
		  stringSqlQuery.append(" /*        and ac.id_oper  =&Idoper*/ ");
		  stringSqlQuery.append("         group by ac.id_oper    ");
		  stringSqlQuery.append("     ) cnt on op.id_oper = cnt.id_oper   ");
		  stringSqlQuery.append("     left join (   ");
		  stringSqlQuery.append("         select ac.id_oper    ");
		  stringSqlQuery.append("          , sum(nvl(case when (ac.id_cuenta in (14030002,14030100,14040200,14030200, ");
		  stringSqlQuery.append("                                                14080205,14080206,14080207,14080208)) then case ac.naturaleza when 'C' then  ac.importe * -1 else ac.importe end else 0 end, 0)) iva_interes  ");
		  stringSqlQuery.append("          , sum(nvl(case when ac.id_cuenta in (14080200,14080201,14010309,13120200, ");
		  stringSqlQuery.append("                                                13533200,13120100,13530300) then case ac.naturaleza when 'C' then -ac.importe else ac.importe  end else 0 end,0)) capital ");
		  stringSqlQuery.append("          , sum(nvl(case when ac.id_cuenta in (13190500,13720200,13190800,13720100, ");
		  stringSqlQuery.append("                                              13720600,13720500) then case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe  end else 0 end,0)) interes  ");
		  stringSqlQuery.append("          , sum(nvl(case when ac.id_cuenta = 14080200 then case when ac.naturaleza = 'D' then ac.importe else -1 * ac.importe end else 0 end,0))  comision  ");
		  
	}

	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.dml.Inserter#addUniverse(java.lang.StringBuilder)
	 */
	@Override
	protected void addUniverse(StringBuilder stringSqlQuery) {
		  stringSqlQuery.append("          from  operaciones op ");
		  stringSqlQuery.append("             inner join  asientos_contables ac  on  op.id_oper =ac.id_oper  ");
		  stringSqlQuery.append("             inner join contabilidad c on ac.id_contabilidad = c.id_contabilidad  ");
		  stringSqlQuery.append("             where ac.id_cuenta in (14030002,14030100,14040200,14030200, ");
		  stringSqlQuery.append("                                                    14080205,14080206,14080207,14080208, ");
		  stringSqlQuery.append("                                                    14080200,14080201,14010309,13120200, ");
		  stringSqlQuery.append("                                                    13533200,13120100,13530300, ");
		  stringSqlQuery.append("                                                    13190500,13720200,13190800,13720100, ");
		  stringSqlQuery.append(" 1,372,060,013,720,500 ");
		  stringSqlQuery.append("                                                    )  ");
		  stringSqlQuery.append("             and c.id_periodo <= (:idPeriodo -1)    ");
		  stringSqlQuery.append("     /*    and op.id_oper =&Idoper */ ");
		  stringSqlQuery.append("         group by ac.id_oper    ");
		  stringSqlQuery.append("     ) sldos_ant on op.id_oper = sldos_ant.id_oper   ");
		  stringSqlQuery.append("     left join ( ");
		  stringSqlQuery.append("         select scd.Id_Oper,/*156.914 comision pagada del periodo*/ ");
		  stringSqlQuery.append("          scd.Comision_total, ");
		  stringSqlQuery.append("          cob_conta.com_provision, ");
		  stringSqlQuery.append("          scd.Comision_total-abs(cob_conta.com_provision)                                comision_pendiente,/*total menos provision*/ ");
		  stringSqlQuery.append("          nvl(cob_amort2.comision_pagada_cob,0) comision_pagada_conta, ");
		  stringSqlQuery.append("          abs(cob_conta.com_provision)-nvl(cob_amort2.comision_pagada_cob,0)             comision_por_cobrar, /*provision menos comision pagada*/ ");
		  stringSqlQuery.append("          scd.Comision_total     -nvl(cob_amort2.comision_pagada_cob,0) saldo_comision_inicio, ");
		  stringSqlQuery.append("          nvl(cobro_comision_mes,0)/(nvl(iva.valor,0)+1)                     cobro_comision_mes,/*mpm*/ ");
		  stringSqlQuery.append("          scd.Comision_total     -nvl(cob_amort2.comision_pagada_cob,0) + ");
		  stringSqlQuery.append("          nvl(cobro_comision_mes,0)/(nvl(iva.valor,0)+1)                     saldo_comision_x_cobrar_cierre, ");
		  stringSqlQuery.append("          round(scd.iva_Comision_total -abs(cob_conta.com_provision_iva),2)              iva_comision_pendiente, ");
		  stringSqlQuery.append("          abs(cob_conta.com_provision_iva)- nvl(cob_amort2.iva_comision_pagada_cob,0)   iva_comision_por_cobrar, ");
		  stringSqlQuery.append("          scd.iva_Comision_total- nvl(cob_amort2.iva_comision_pagada_cob,0)       saldo_IVA_comision_inicio, ");
		  stringSqlQuery.append("          nvl(cobro_comision_mes,0)/(nvl(iva.valor,0)+1)*nvl(iva.valor,0)    cobro_IVAcomision_mes,/*,mpm*/ ");
		  stringSqlQuery.append("          scd.iva_Comision_total- nvl(cob_amort2.iva_comision_pagada_cob,0) + ");
		  stringSqlQuery.append("          (nvl(cobro_comision_mes,0)/(nvl(iva.valor,0)+1)*nvl(iva.valor,0))    saldo_IVA_comisio_x_cobrar_cierre, ");
		  stringSqlQuery.append("          nvl(cob_conta.cobro_comision_total,0)                                          cobro_total_comision_mes ");
		  stringSqlQuery.append("         from  operaciones op ");
		  stringSqlQuery.append("         left outer join prospecto_operaciones po ");
		  stringSqlQuery.append("             on op.id_pros_oper = po.id_pros_oper ");
		  stringSqlQuery.append("         inner join ( ");
		  stringSqlQuery.append("                Select op.Id_Oper,po.id_pros_oper,op.numero_contrato,vfpc.Fecha_fin,/*ad.numero_recibo, ad.fecha_fin,                   */ ");
		  stringSqlQuery.append("                             Sum(case ");
		  stringSqlQuery.append("                                   when Ad.Id_Accesorio = 4 then ");
		  stringSqlQuery.append("                                    nvl(Ad.Capital, 0) + nvl(Ad.Extraordinario, 0) ");
		  stringSqlQuery.append("                                   else 0 ");
		  stringSqlQuery.append("                                 end) Comision_total, ");
		  stringSqlQuery.append("                             Sum(case ");
		  stringSqlQuery.append("                                   when Ad.Id_Accesorio = 5 then ");
		  stringSqlQuery.append("                                    nvl(Ad.Capital, 0) + nvl(Ad.Extraordinario, 0) ");
		  stringSqlQuery.append("                                   else 0 ");
		  stringSqlQuery.append("                                 end) iva_Comision_total, ");
		  stringSqlQuery.append("                             Sum(case ");
		  stringSqlQuery.append("                                   when Ad.Id_Accesorio = 4 and ");
		  stringSqlQuery.append("                                        ad.fecha_fin <= ADD_MONTHS(vfpc.fecha_fin,-1) then ");
		  stringSqlQuery.append("                                    nvl(Ad.Capital, 0) + nvl(Ad.Extraordinario, 0)  ");
		  stringSqlQuery.append("                                   else 0 ");
		  stringSqlQuery.append("                                 end) provision_comision, ");
		  stringSqlQuery.append("                             Sum(case ");
		  stringSqlQuery.append("                                   when Ad.Id_Accesorio = 5 and ");
		  stringSqlQuery.append("                                        ad.fecha_fin <= ADD_MONTHS(vfpc.fecha_fin,-1) then ");
		  stringSqlQuery.append("                                    nvl(Ad.Capital, 0) + nvl(Ad.Extraordinario, 0)  ");
		  stringSqlQuery.append("                                   else 0 ");
		  stringSqlQuery.append("                                 end) iva_provision_comision /*select ad.* */ ");
		  stringSqlQuery.append("                        From operaciones op ");
		  stringSqlQuery.append("                       left join Fmatf_T_Amortizaciones_Detalle Ad ");
		  stringSqlQuery.append("                          on op.id_oper = ad.id_oper  ");
		  stringSqlQuery.append("                       inner join prospecto_operaciones po ");
		  stringSqlQuery.append("                          on op.id_pros_oper = po.id_pros_oper ");
		  stringSqlQuery.append("                         and po.cve_status in (7,8,19,20,23,24,25,18,21,9,58,31)   ");
		  stringSqlQuery.append("                       left join vw_fecha_periodo_conta vfpc ");
		  stringSqlQuery.append("                          on vfpc.id_periodo = :idPeriodo ");
		  stringSqlQuery.append("                     /*  where  op.id_oper=&Idoper*/ ");
		  stringSqlQuery.append("                       Group By op.Id_Oper,po.id_pros_oper,op.numero_contrato,vfpc.Fecha_fin/*,ad.numero_recibo, ad.fecha_fin          ,vfpc.id_periodo,nvl(nvl(cob_conta.comision_pagada_cob,0), 0),nvl(cob_amort_ant.comision_pagada_cob_ant, 0) */ ");
		  stringSqlQuery.append("              ) scd on op.id_oper = scd.id_oper ");
		  stringSqlQuery.append("         left outer join ( ");
		  stringSqlQuery.append("               select ac.id_oper       /*,ac.numero_recibo, max(c.fecha_contable)   */ ");
		  stringSqlQuery.append("               , sum(nvl(case when ac.id_cuenta in (14010309) and ct.id_proceso = 2 ");
		  stringSqlQuery.append("                              then case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe end else 0 end,0)) cobro_comision_total ");
		  stringSqlQuery.append("               , sum(nvl(case when ac.id_cuenta in (14010309) and ct.id_proceso = 2 and c.id_periodo = :idPeriodo ");
		  stringSqlQuery.append("                              then case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe end else 0 end,0)) cobro_comision_mes                              ");
		  stringSqlQuery.append("               , sum(nvl(case when ac.id_cuenta = 53050002 and ac.id_transaccion in (114,214) and c.id_periodo <= (:idPeriodo-1) then  ");
		  stringSqlQuery.append("                                               case when ac.naturaleza = 'D' then ac.importe else -1 * ac.importe end else 0 end,0))  com_provision   ");
		  stringSqlQuery.append("               , sum(nvl(case when ac.id_cuenta = 24030702 and ac.id_transaccion in (114,214) and c.id_periodo <= (:idPeriodo-1) then  ");
		  stringSqlQuery.append("                                               case when ac.naturaleza = 'D' then ac.importe else -1 * ac.importe end else 0 end,0))  com_provision_iva        ");
		  stringSqlQuery.append("               from asientos_contables ac   ");
		  stringSqlQuery.append("               inner join operaciones op on ac.id_oper = op.id_oper ");
		  stringSqlQuery.append("               inner join contabilidad c on ac.id_contabilidad = c.id_contabilidad and c.id_periodo <= :idPeriodo ");
		  stringSqlQuery.append("               inner join cat_transacciones ct on ac.id_transaccion = ct.id_transaccion and ct.id_proceso in (6,2,7,14)   ");
		  stringSqlQuery.append("               where ac.id_cuenta in (51400000,14010309,13120200,13120100,13533200,13530300,13190500,13720200,13190800,13720100,14030002,14030100,14030200,14040200,24030806,51420000,51460000,14080200,14080201,53050002,  ");
		  stringSqlQuery.append("               24030702,13720600,13720500,14080205,14080206,13720700,13720800,51470000,14080207,14080208,24030810)    ");
		  stringSqlQuery.append("              /*and ac.id_oper=&Idoper*/ ");
		  stringSqlQuery.append("               group by ac.id_oper/*,ac.numero_recibo */ ");
		  stringSqlQuery.append("         ) cob_conta on scd.id_oper = cob_conta.id_oper  ");
		  stringSqlQuery.append("          left outer join (select op.id_oper,/*cobro_amort.numero_recibo,cobros_conta.fecha_conta,*/ ");
		  stringSqlQuery.append("                             sum(cobro_amort.comision_pagada_cob) comision_pagada_cob, ");
		  stringSqlQuery.append("                             sum(cobro_amort.iva_comision_pagada_cob) iva_comision_pagada_cob ");
		  stringSqlQuery.append("                        from operaciones op ");
		  stringSqlQuery.append("                       inner join (select id_oper, numero_recibo, fecha_conta ");
		  stringSqlQuery.append("                                    from (select ac.id_oper id_oper, ");
		  stringSqlQuery.append("                                                 max(c.fecha_contable) fecha_conta, ");
		  stringSqlQuery.append("                                                 ac.numero_recibo, ");
		  stringSqlQuery.append("                                                 sum(nvl(case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe end, 0)) cobro_comision_total ");
		  stringSqlQuery.append("                                            from asientos_contables ac ");
		  stringSqlQuery.append("                                           inner join operaciones op ");
		  stringSqlQuery.append("                                              on ac.id_oper = op.id_oper ");
		  stringSqlQuery.append("                                           inner join contabilidad c ");
		  stringSqlQuery.append("                                              on ac.id_contabilidad = ");
		  stringSqlQuery.append("                                                 c.id_contabilidad ");
		  stringSqlQuery.append("                                             and c.id_periodo <= (:idPeriodo -1) ");
		  stringSqlQuery.append("                                           inner join cat_transacciones ct ");
		  stringSqlQuery.append("                                              on ac.id_transaccion = ");
		  stringSqlQuery.append("                                                 ct.id_transaccion ");
		  stringSqlQuery.append("                                             and ct.id_proceso = 2 ");
		  stringSqlQuery.append("                                           where ac.id_cuenta = 14010309 ");
		  stringSqlQuery.append("                                           /*and ac.id_oper =&idOper*/ ");
		  stringSqlQuery.append("                                           group by ac.id_oper, ac.numero_recibo) ");
		  stringSqlQuery.append("                                   where cobro_comision_total <> 0) cobros_conta ");
		  stringSqlQuery.append("                          on op.id_oper = cobros_conta.id_oper ");
		  stringSqlQuery.append("                       inner join (select cad.id_oper, ");
		  stringSqlQuery.append("                                         max(trunc(dc.fecha_aplicacion)) fecha_aplicacion, ");
		  stringSqlQuery.append("                                         cad.numero_recibo, ");
		  stringSqlQuery.append("                                         nvl(sum(case ");
		  stringSqlQuery.append("                                                   when cad.id_accesorio = 4 then ");
		  stringSqlQuery.append("                                                    cad.capital ");
		  stringSqlQuery.append("                                                   else 0 ");
		  stringSqlQuery.append("                                                 end), ");
		  stringSqlQuery.append("                                             0) comision_pagada_cob, ");
		  stringSqlQuery.append("                                         nvl(sum(case ");
		  stringSqlQuery.append("                                                   when cad.id_accesorio = 5 then ");
		  stringSqlQuery.append("                                                    cad.capital ");
		  stringSqlQuery.append("                                                   else 0 ");
		  stringSqlQuery.append("                                                 end), ");
		  stringSqlQuery.append("                                             0) iva_comision_pagada_cob ");
		  stringSqlQuery.append("                                    from FMATF_T_COBRO_AMORTIZA_DETALLE cad ");
		  stringSqlQuery.append("                                   inner join det_cobros dc ");
		  stringSqlQuery.append("                                      ON cad.id_det_cobro = dc.id_det_cobro ");
		  stringSqlQuery.append("                                   where cad.id_accesorio in (4, 5) ");
		  stringSqlQuery.append("                                   group by cad.id_oper, cad.numero_recibo) cobro_amort ");
		  stringSqlQuery.append("                          on op.id_oper = cobro_amort.id_oper and cobros_conta.numero_recibo = cobro_amort.numero_recibo /*and cobros_conta.fecha_conta >= cobro_amort.fecha_aplicacion*/ ");
		  stringSqlQuery.append("                       /*where op.id_oper =&idOper*/ ");
		  stringSqlQuery.append("                       group by op.id_oper/*, cobro_amort.numero_recibo,cobros_conta.fecha_conta*/ ");
		  stringSqlQuery.append("                       ) cob_amort2 ");
		  stringSqlQuery.append("       on cob_amort2.id_oper = op.id_oper ");
		  stringSqlQuery.append("         left outer join vw_pros_vehiculo_cotizacion vpvc ");
		  stringSqlQuery.append("           on scd.id_pros_oper = vpvc.id_pros_oper ");
		  stringSqlQuery.append("         left outer join cotizaciones cot ");
		  stringSqlQuery.append("           on vpvc.id_cotizacion = cot.id_cotizacion ");
		  stringSqlQuery.append("         left outer join cat_iva iva ");
		  stringSqlQuery.append("           on cot.cve_iva = iva.cve_iva ");
		  stringSqlQuery.append("         left outer join cat_periodos_contables cpc ");
		  stringSqlQuery.append("             on cpc.id_periodo = :idPeriodo ");
		  stringSqlQuery.append("         where  /* scd.id_oper =&Idoper and*/ ");
		  stringSqlQuery.append("                (op.fecha_activacion <= trunc(ADD_MONTHS(TO_DATE(cpc.periodo, 'YYYYMM'), 1), 'MM')  ");
		  stringSqlQuery.append("                or  (op.fecha_activacion is null and (cob_conta.com_provision <> 0)))/*9,18,21,31,58*/ ");
		  stringSqlQuery.append("                /*and po.cve_status not in (4, 5, 17, 16, 28, 11, 27, 30, 26, 10,   9,18,21,58) ");
		  stringSqlQuery.append("                and not (po.cve_status not in (7, 8) and round(cob_conta.com_provision, 2) = 0)*/ ");
		  stringSqlQuery.append("     )comision on op.id_oper= comision.Id_Oper     ");
		  stringSqlQuery.append("     left join (select a.id_oper, sum(nvl(a.amortizacion, 0) + nvl(a.extra, 0)) - sum(nvl(cobros_a.capital, 0)) saldo_capital ");
		  stringSqlQuery.append("                from amortizaciones a ");
		  if(this.idPropietario.intValue() ==1) {
			  stringSqlQuery.append("               inner join operaciones op on a.id_oper = op.id_oper and op.id_propietario = 1 ");
		  }else {
			  stringSqlQuery.append("               inner join operaciones op on a.id_oper = op.id_oper and op.id_propietario <> 1 ");
		}
		  stringSqlQuery.append("               inner join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper and po.cve_status in(7, 8, 19, 20, 23, 25, 18, 21, 9, 58, 31) ");
		  stringSqlQuery.append("               left join (select ca.id_oper, ca.numero_recibo, sum(ca.amortizacion) capital,sum(ca.interes) interes, sum(ca.iva) iva ");
		  if(this.idPropietario.intValue() ==1) {
			  stringSqlQuery.append("                            from cobros_amortizacion ca inner join operaciones op on ca.id_oper = op.id_oper and op.id_propietario =1 ");
		  }else {
			  stringSqlQuery.append("                            from cobros_amortizacion ca inner join operaciones op on ca.id_oper = op.id_oper and op.id_propietario <>1 ");
		  }
		  stringSqlQuery.append("                           inner join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper and po.cve_status in (7, 8, 19, 20, 23, 25, 18, 21, 9, 58, 31) ");
		  stringSqlQuery.append("                           inner join det_cobros dc on ca.id_det_cobro = dc.id_det_cobro ");
		  stringSqlQuery.append("                           inner join cobros c on dc.id_cobro = c.id_cobro ");
		  stringSqlQuery.append("                           group by ca.id_oper, ca.numero_recibo) cobros_a on cobros_a.id_oper = a.id_oper and cobros_a.numero_recibo = a.numero_recibo ");
		  stringSqlQuery.append("               where round(nvl(cobros_a.capital, 0) + nvl(cobros_a.interes, 0) + nvl(cobros_a.iva, 0), 2) <  ");
		  stringSqlQuery.append("               round(nvl(a.amortizacion, 0) + nvl(a.interes, 0) + nvl(a.iva, 0) + nvl(a.extra, 0), 2)group by a.id_oper) sca on op.id_oper = sca.id_oper "
		  		+ "left join (select ac.id_oper, sum(nvl(case when ac.id_cuenta in (13120200) and ct.id_proceso in (1) and ac.id_transaccion in (100) and ac.reverso = 2 then "
		  		+ "                                         case ac.naturaleza when 'D' then ac.importe else -ac.importe end else 0 end, 0)) rev_alta "
		  		+ "                        from asientos_contables ac "
		  		+ "                        inner join operaciones op on ac.id_oper = op.id_oper "
		  		+ "                        inner join prospecto_operaciones po on op.id_pros_oper =po.id_pros_oper  and po.cve_status =24 "
		  		+ "                        inner join contabilidad c on ac.id_contabilidad = c.id_contabilidad and c.id_periodo = :idPeriodo "
		  		+ "                        inner join cat_transacciones ct on ac.id_transaccion = ct.id_transaccion and ct.id_proceso in (1) "
		  		+ "                        where ac.id_cuenta in (13120200)  group by ac.id_oper "
		  		+ "   )saldos_anulados   on op.id_oper = saldos_anulados.id_oper  ");
	}

	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.dml.Inserter#addOptionalRestriccions(java.lang.StringBuilder)
	 */
	@Override
	protected void addOptionalRestriccions(StringBuilder stringSqlQuery) {
		if(this.idPropietario.intValue() ==1) {
			stringSqlQuery.append("     where op.id_propietario   in  (1) ");
		}
		else {
			stringSqlQuery.append("     where op.id_propietario   not in  (1) ");
		}
		  stringSqlQuery.append("     and ( po.cve_status in (7, 8, 19, 20, 23, 25, 18, 21, 9, 31)  "
		  		+ "  or (abs(nvl(saldos_anulados.rev_alta, 0)) > 0.5)  ");
		  stringSqlQuery.append("          or abs(nvl(CNT.moratorio_interes,0))  > 0.5  ");
		  stringSqlQuery.append("          or abs(nvl(CNT.pena_liq_anticipada,0))  > 0.5  ");
		  stringSqlQuery.append("          or abs(nvl(CNT.saldo_favor,0))  > 0.5  ");
		  stringSqlQuery.append("           or (po.cve_status =58 and fallidos.id_periodo = vfpco.ID_PERIODO) "
		  		+ "							or         abs(nvl(CNT.interes_fallido, 0))> 0.5 ) ");
		  stringSqlQuery.append("   and op.fecha_activacion > to_date('01092012', 'ddmmrrrr') and trunc(op.fecha_activacion) <=vfpco.Fecha_fin ");
		  stringSqlQuery.append("     and ( ");
		  stringSqlQuery.append("         nvl(cnt.prov_interes, 0) <> 0 or nvl(cnt.capital, 0) <> 0 or nvl(cnt.interes, 0) <> 0 or nvl(cnt.IVA, 0) <> 0 or ");
		  stringSqlQuery.append("         nvl(cnt.c_24030806, 0) > 0.5 or nvl(cnt.c_24030806, 0) < -0.5 or nvl(cnt.IVA_PROV, 0) > 0.5 or nvl(cnt.IVA_PROV, 0) < -0.5 or ");
		  stringSqlQuery.append("         nvl(cnt.com_provision, 0) > 0.5 or nvl(cnt.com_provision, 0) < -0.5 or nvl(cnt.com_provision_iva, 0) > 0.5 or nvl(cnt.com_provision_iva, 0) < -0.5 or  ");
		  stringSqlQuery.append("         (po.cve_status = 7 and nvl(cnt.prov_interes, 0) = 0  ) or  ");
		  stringSqlQuery.append("         (po.cve_status = 8 and nvl(cnt.prov_interes, 0) = 0  ) or  ");
		  stringSqlQuery.append("         (fallidos.fecha is not null)"
		  		+ "							or         abs(nvl(CNT.interes_fallido, 0))> 0.5) ");
		  stringSqlQuery.append(" /* and op.id_oper in (37084,44716)  ");
		  stringSqlQuery.append("  = &idOper*/ ");
		  stringSqlQuery.append("    order by op.fecha_activacion desc ");

 
	}

	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.dml.Inserter#addOptionalParameters(org.hibernate.Query)
	 */
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("idPeriodo", idPeriodo);
//		query.setParameter("idPeriodo", idProp);
	}

}