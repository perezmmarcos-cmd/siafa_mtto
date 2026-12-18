package finanmadrid.persistencia.filters.cartera;

import java.util.Date;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.constantes.SiafaConstantes.EstatusOperacionGrupos;
import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlCarteraContable2;

/**
 * Extrae información base para el calculo de reservas preventicas EPRC
 *  
 * @author amarroqu
 *
 */
public class ReporteCarteraContaDiarioSqlFilter extends SqlFilter {
	
	private Date fechaFinPeriodo;
	private Long idPropietario;
	private Long estatusCartera;
	private Long idOper;

	
	
	
	public ReporteCarteraContaDiarioSqlFilter(Date fechaFinPeriodo, Long idPropietario, Long estatusCartera) {
		super();
		this.fechaFinPeriodo = fechaFinPeriodo;
		this.idPropietario = idPropietario;
		this.estatusCartera = estatusCartera;
	}

	public ReporteCarteraContaDiarioSqlFilter(Date fechaFinPeriodo,
			Long idPropietario, Long estatusCartera, Long idOper) {
		super();
		this.fechaFinPeriodo = fechaFinPeriodo;
		this.idPropietario = idPropietario;
		this.estatusCartera = estatusCartera;
		this.idOper = idOper;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {

			
		stringSqlQuery.append("select op.id_oper, to_number(op.numero_contrato) numero_contrato  ");
		stringSqlQuery.append(", cp.descripcion cartera ");
		stringSqlQuery.append(", OP.FECHA_FIRMA ");
		stringSqlQuery.append(", OP.Fecha_Activacion ");
		
		stringSqlQuery.append(" , f.descripcion TIPO_CARTERA ");
		stringSqlQuery.append(" , csc.descripcion estatus_cartera ");
		stringSqlQuery.append(" , add_months(ria.fecha_inicio, cot.PLAZO) FCH_VENCIMIENTO ");
		stringSqlQuery.append(" , ria.fecha_fin FCH_VENCIMIENTO_ACT ");
		//TODO: Validar factor IVA
		stringSqlQuery.append(" , CASE WHEN cot.cve_iva = 5 THEN 0.0 ELSE ci.valor END Tasa_IVA ");
		stringSqlQuery.append(" , vcp.nombre ||' '|| vcp.paterno || ' ' || vcp.materno Titular ");
		stringSqlQuery.append(" , vcp.rfc RFC_CLIENTE ");
		
//		stringSqlQuery.append(", case when vcp.tp = 1 then 'FISICAS' else 'MORALES' end TIPO_PERSONA ");
		stringSqlQuery.append(", null TIPO_PERSONA ");
		stringSqlQuery.append(", cso.descripcion estatus ");
		stringSqlQuery.append(", cot.plazo ");
		stringSqlQuery.append(", ts.tasa_anual ");
//		stringSqlQuery.append(", case when nvl(ria.meses_vencimiento,0) < 3 then 'VIGENTE' else 'VENCIDO' end estatus_RIA ");
		stringSqlQuery.append(", null estatus_RIA ");
		
		stringSqlQuery.append(" , nvl(conta.com_aper_x_dev,0) com_aper_x_dev ");
		stringSqlQuery.append(" , nvl(conta.iva_com_aper_x_dev,0 ) iva_com_aper_x_dev ");
		
		stringSqlQuery.append(", nvl(conta.cap_vig_no_ex,0)  cap_vig_no_ex     ");
		stringSqlQuery.append(", nvl(conta.cap_vig_ex,0)  cap_vig_ex ");
		stringSqlQuery.append(", nvl(conta.cap_ven_no_ex,0)  cap_ven_no_ex ");
		stringSqlQuery.append(", nvl(conta.cap_ven_ex,0)  cap_ven_ex ");
		
		stringSqlQuery.append(", nvl(conta.int_vig_no_ex,0)  int_vig_no_ex ");
		stringSqlQuery.append(", nvl(conta.int_vig_ex,0)  int_vig_ex  ");
		stringSqlQuery.append(", nvl(conta.int_ven_no_ex,0)  int_ven_no_ex ");
		stringSqlQuery.append(", nvl(conta.int_ven_ex,0)  int_ven_ex ");
		stringSqlQuery.append(", nvl(conta.iva_vig_no_ex,0)  iva_vig_no_ex          ");
		stringSqlQuery.append(", nvl(conta.iva_vig_ex,0)  iva_vig_ex ");
		stringSqlQuery.append(", nvl(conta.iva_ven_no_ex,0)  iva_ven_no_ex ");
		stringSqlQuery.append(", nvl(conta.iva_ven_ex,0)  iva_ven_ex ");
		
		stringSqlQuery.append(" , ria.fecha_exigibilidad fch_ult_imp ");
//		stringSqlQuery.append(" , ria.meses_vencimiento recibos_imp ");
		stringSqlQuery.append(" , nvl(ria_imp.recibos_impagados,0) recibos_imp ");
		
		
		
		stringSqlQuery.append(", nvl(COMISION.comi_int_vig_no_ex,0)  comi_int_vig_no_ex ");
		stringSqlQuery.append(", nvl(COMISION.comi_int_vig_ex,0)  comi_int_vig_ex  ");
		stringSqlQuery.append(", nvl(COMISION.comi_int_ven_no_ex,0)  comi_int_ven_no_ex ");
		stringSqlQuery.append(", nvl(COMISION.comi_int_ven_ex,0)  comi_int_ven_ex ");
		stringSqlQuery.append(", nvl(COMISION.comi_iva_vig_no_ex,0)  comi_iva_vig_no_ex ");
		stringSqlQuery.append(", nvl(COMISION.comi_iva_vig_ex,0)  comi_iva_vig_ex ");
		stringSqlQuery.append(", nvl(COMISION.comi_iva_ven_no_ex,0)  comi_iva_ven_no_ex ");
		stringSqlQuery.append(", nvl(COMISION.comi_iva_ven_ex,0)  comi_iva_ven_ex ");

		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from operaciones op ");
		stringSqlQuery.append("left join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper  ");
		stringSqlQuery.append(" left join fmatf_t_cat_tipos_cartera f on op.id_tipo_cartera = f.id_tipo_cartera ");
		stringSqlQuery.append(" left join cat_status_operacion cso on po.cve_status = cso.cve_status ");
		stringSqlQuery.append(" left join fmatf_t_cat_estatus_cartera csc on op.id_estatus_cartera = csc.id_estatus_cartera ");
		stringSqlQuery.append(" left JOIN vw_tasas_operaciones ts ON  op.id_pros_oper = ts.id_pros_oper ");		
		stringSqlQuery.append("left join fmatf_t_cat_propietario cp on op.id_propietario = cp.id_propietario ");
		stringSqlQuery.append("left join vw_clientes_prospecto vcp on op.id_pros_oper = vcp.ID_PROS_OPER ");
		stringSqlQuery.append("left JOIN vw_pros_vehiculo_cotizacion  pvc ON op.id_pros_oper = pvc.id_pros_oper ");
		stringSqlQuery.append("left JOIN cotizaciones cot ON pvc.id_cotizacion = cot.id_cotizacion ");
		stringSqlQuery.append("left JOIN cat_iva ci ON cot.cve_iva = ci.cve_iva ");
		
		stringSqlQuery.append("left JOIN ( ");
		stringSqlQuery.append("      SELECT pvc.id_pros_oper ");
		stringSqlQuery.append("      , ct.plazo plazo ");
		stringSqlQuery.append("      , ts.tasa_anual ");
		stringSqlQuery.append("      FROM vw_pros_vehiculo_cotizacion pvc ");
		stringSqlQuery.append("      inner JOIN vw_tasas_operaciones ts ON  pvc.id_pros_oper = ts.id_pros_oper ");
		stringSqlQuery.append("      INNER JOIN cotizaciones ct ON pvc.id_cotizacion = ct.id_cotizacion ");
		stringSqlQuery.append(") af  ON  op.id_pros_oper = af.id_pros_oper ");
		stringSqlQuery.append("left outer join ( ");
		stringSqlQuery.append("         select c.id_oper ");
		stringSqlQuery.append("             , sum(nvl(c.c_14080200,0))  com_aper_x_dev ");
		stringSqlQuery.append("             , sum(nvl(c.c_14080201,0))  iva_com_aper_x_dev ");		
		stringSqlQuery.append("             , sum(nvl(c.c_13120200,0))  cap_vig_no_ex ");
		stringSqlQuery.append("             , sum(nvl(c.c_13120100,0))  cap_vig_ex ");
		stringSqlQuery.append("             , sum(nvl(c.c_13533200,0))  cap_ven_no_ex ");
		stringSqlQuery.append("             , sum(nvl(c.c_13530300,0))  cap_ven_ex ");
		stringSqlQuery.append("             , sum(nvl(c.c_13190800,0))  int_vig_no_ex ");
		stringSqlQuery.append("             , sum(nvl(c.c_13190500,0))  int_vig_ex  ");
		stringSqlQuery.append("             , sum(nvl(c.c_13720200,0))  int_ven_no_ex ");
		stringSqlQuery.append("             , sum(nvl(c.c_13720100,0))  int_ven_ex ");
		stringSqlQuery.append("             , sum(nvl(c.c_14030002,0))  iva_vig_no_ex ");
		stringSqlQuery.append("             , sum(nvl(c.c_14030100,0))  iva_vig_ex ");
		stringSqlQuery.append("             , sum(nvl(c.c_14040200,0))  iva_ven_no_ex ");
		stringSqlQuery.append("             , sum(nvl(c.c_14030200,0))  iva_ven_ex ");
		stringSqlQuery.append("         from  ( ");
		stringSqlQuery.append("             select a.id_oper, co.id_periodo ");
		stringSqlQuery.append("              ,sum(nvl(decode(a.id_cuenta, 14080200,case a.naturaleza when 'C' then a.importe * -1 else a.importe end),0)) c_14080200 ");
		stringSqlQuery.append("              ,sum(nvl(decode(a.id_cuenta, 14080201,case a.naturaleza when 'C' then a.importe * -1 else a.importe end),0)) c_14080201 ");
		stringSqlQuery.append("              ,sum(nvl(decode(a.id_cuenta, 13120200,case a.naturaleza when 'C' then a.importe * -1 else a.importe end),0)) c_13120200 ");
		stringSqlQuery.append("              ,sum(nvl(decode(a.id_cuenta, 13120100,case a.naturaleza when 'C' then a.importe * -1 else a.importe end),0)) c_13120100 ");
		stringSqlQuery.append("              ,sum(nvl(decode(a.id_cuenta, 13533200,case a.naturaleza when 'C' then a.importe * -1 else a.importe end),0)) c_13533200 ");
		stringSqlQuery.append("              ,sum(nvl(decode(a.id_cuenta, 13530300,case a.naturaleza when 'C' then a.importe * -1 else a.importe end),0)) c_13530300 ");
		stringSqlQuery.append("              ,sum(nvl(decode(a.id_cuenta, 13190800,case a.naturaleza when 'C' then a.importe * -1 else a.importe end),0)) c_13190800 ");
		stringSqlQuery.append("              ,sum(nvl(decode(a.id_cuenta, 13190500,case a.naturaleza when 'C' then a.importe * -1 else a.importe end),0)) c_13190500 ");
		stringSqlQuery.append("              ,sum(nvl(decode(a.id_cuenta, 13720200, case a.naturaleza when 'C' then a.importe * -1 else a.importe end),0)) c_13720200 ");
		stringSqlQuery.append("              ,sum(nvl(decode(a.id_cuenta, 13720100,case a.naturaleza when 'C' then a.importe * -1 else a.importe end),0)) c_13720100 ");
		stringSqlQuery.append("              ,sum(nvl(decode(a.id_cuenta, 14030002,case a.naturaleza when 'C' then a.importe * -1 else a.importe end),0)) c_14030002 ");
		stringSqlQuery.append("              ,sum(nvl(decode(a.id_cuenta, 14030100, case a.naturaleza when 'C' then a.importe * -1 else a.importe end),0)) c_14030100 ");
		stringSqlQuery.append("              ,sum(nvl(decode(a.id_cuenta, 14040200, case a.naturaleza when 'C' then a.importe * -1 else a.importe end),0)) c_14040200 ");
		stringSqlQuery.append("              ,sum(nvl(decode(a.id_cuenta, 14030200, case a.naturaleza when 'C' then a.importe * -1 else a.importe end),0)) c_14030200 ");
		stringSqlQuery.append("            from asientos_contables a       ");
		stringSqlQuery.append("            left join operaciones op on a.id_oper = op.id_oper ");				
		stringSqlQuery.append("            left join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper  ");
		stringSqlQuery.append("            left join contabilidad co on a.id_contabilidad = co.id_contabilidad    ");
		stringSqlQuery.append("            left join vw_fecha_periodo_conta vf on co.id_periodo = vf.ID_PERIODO  ");
		stringSqlQuery.append("            left join cat_transacciones ct on a.id_transaccion = ct.id_transaccion ");
		stringSqlQuery.append("            where  a.id_cuenta in (14080200,14080201,13120200,13120100,13533200,13530300,13190800,13190500,13720200,13720100,14030002,14030100,14040200,14030200)");
		stringSqlQuery.append("            and vf.Fecha_fin <= :fechaFinPeriodo ");
		stringSqlQuery.append("            and po.cve_status in (:carteraViva, 31) ");
		if (idPropietario != null) {
			stringSqlQuery.append("		   and OP.ID_PROPIETARIO in (:propietario) ");
		}
		stringSqlQuery.append("            group by  a.id_oper, co.id_periodo, a.numero_recibo , co.fecha_contable, ct.descripcion  ");
		
		stringSqlQuery.append("            union all ");
		stringSqlQuery.append("            select sid.id_oper ");
		stringSqlQuery.append("            , 0 id_periodo ");
		stringSqlQuery.append("             , sid.c_14080200 com_aper_x_dev ");
		stringSqlQuery.append("             , sid.c_14080201 iva_com_aper_x_dev ");
		stringSqlQuery.append("            , sid.c_13120200 capital_no_exigible ");
		stringSqlQuery.append("            , sid.c_13120100 capital_exigible ");
		stringSqlQuery.append("            , sid.c_13533200 capital_vdo_no_exigible ");
		stringSqlQuery.append("            , sid.c_13530300 capital_vdo_exigible ");
		stringSqlQuery.append("            , sid.c_13190800 interes_no_exigible ");
		stringSqlQuery.append("            , sid.c_13190500 interes_exigible  ");
		stringSqlQuery.append("            , sid.c_13720200 interes_vdo_no_exigible ");
		stringSqlQuery.append("            , sid.c_13720100 interes_vdo_exigible ");
		stringSqlQuery.append("            , sid.c_14030002 iva_interes_no_exigible ");
		stringSqlQuery.append("            , sid.c_14030100 iva_interes_exigible ");
		stringSqlQuery.append("            , sid.c_14040200 iva_interes_vdo_no_exigible ");
		stringSqlQuery.append("            , sid.c_14030200 iva_interes_vdo_exigible ");
		stringSqlQuery.append("            from saldos_iniciales_diciembre sid ");
		stringSqlQuery.append("            left join operaciones op on op.id_oper = sid.id_oper ");
		stringSqlQuery.append("            left join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper ");
		stringSqlQuery.append("            where po.cve_status in (:carteraViva,31) ");
		if (idPropietario != null) {
			stringSqlQuery.append("        and OP.ID_PROPIETARIO in (:propietario) ");
		}
		
		stringSqlQuery.append("        ) c ");
		stringSqlQuery.append("        group by c.id_oper ");
		stringSqlQuery.append(") conta on op.id_oper = conta.id_oper ");
		
		
		
		stringSqlQuery.append(" left outer join (   ");
		stringSqlQuery.append(" select d.id_oper   ");
		stringSqlQuery.append(" , sum(nvl(d.c_13720600,0))  comi_int_vig_no_ex   ");
		stringSqlQuery.append(" , sum(nvl(d.c_13720500,0))  comi_int_vig_ex    ");
		stringSqlQuery.append(" , sum(nvl(d.c_13720800,0))  comi_int_ven_no_ex   ");
		stringSqlQuery.append(" , sum(nvl(d.c_13720700,0))  comi_int_ven_ex   ");
		stringSqlQuery.append(" , sum(nvl(d.c_14080205,0))  comi_iva_vig_no_ex   ");
		stringSqlQuery.append(" , sum(nvl(d.c_14080206,0))  comi_iva_vig_ex   ");
		stringSqlQuery.append(" , sum(nvl(d.c_14080207,0))  comi_iva_ven_no_ex   ");
		stringSqlQuery.append(" , sum(nvl(d.c_14080208,0))  comi_iva_ven_ex   ");
		stringSqlQuery.append(" from  (   ");
		stringSqlQuery.append(" select a.id_oper, co.id_periodo   ");
		stringSqlQuery.append(" ,sum(nvl(decode(a.id_cuenta, 13720600,case a.naturaleza when 'C' then a.importe * -1 else a.importe end),0)) c_13720600   ");
		stringSqlQuery.append(" ,sum(nvl(decode(a.id_cuenta, 13720500,case a.naturaleza when 'C' then a.importe * -1 else a.importe end),0)) c_13720500   ");
		stringSqlQuery.append(" ,sum(nvl(decode(a.id_cuenta, 13720800, case a.naturaleza when 'C' then a.importe * -1 else a.importe end),0)) c_13720800   ");
		stringSqlQuery.append(" ,sum(nvl(decode(a.id_cuenta, 13720700,case a.naturaleza when 'C' then a.importe * -1 else a.importe end),0)) c_13720700  ");
		stringSqlQuery.append(" ,sum(nvl(decode(a.id_cuenta, 14080205,case a.naturaleza when 'C' then a.importe * -1 else a.importe end),0)) c_14080205   ");
		stringSqlQuery.append(" ,sum(nvl(decode(a.id_cuenta, 14080206, case a.naturaleza when 'C' then a.importe * -1 else a.importe end),0)) c_14080206   ");
		stringSqlQuery.append(" ,sum(nvl(decode(a.id_cuenta, 14080207, case a.naturaleza when 'C' then a.importe * -1 else a.importe end),0)) c_14080207   ");
		stringSqlQuery.append(" ,sum(nvl(decode(a.id_cuenta, 14080208, case a.naturaleza when 'C' then a.importe * -1 else a.importe end),0)) c_14080208   ");
		stringSqlQuery.append(" from asientos_contables a         ");
		stringSqlQuery.append(" left join operaciones op on a.id_oper = op.id_oper  ");
		stringSqlQuery.append(" left join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper    ");
		stringSqlQuery.append(" left join contabilidad co on a.id_contabilidad = co.id_contabilidad      ");
		stringSqlQuery.append(" left join vw_fecha_periodo_conta vf on co.id_periodo = vf.ID_PERIODO    ");
		stringSqlQuery.append(" left join cat_transacciones ct on a.id_transaccion = ct.id_transaccion   ");
		stringSqlQuery.append(" where  a.id_cuenta in (13720600,13720500,13720800,13720700,14080205,14080206,14080207,14080208)  ");
		stringSqlQuery.append(" and vf.Fecha_fin <= :fechaFinPeriodo  ");
		stringSqlQuery.append(" and po.cve_status in (:carteraViva,31)   ");
		if (idPropietario != null) {
			stringSqlQuery.append("        and OP.ID_PROPIETARIO in (:propietario) ");
		}
		stringSqlQuery.append(" group by  a.id_oper, co.id_periodo, a.numero_recibo , co.fecha_contable, ct.descripcion    ");
		stringSqlQuery.append(" ) d   ");
		stringSqlQuery.append(" group by d.id_oper   ");
		stringSqlQuery.append(" )COMISION on op.id_oper = COMISION.id_oper ");
		
		
		
		stringSqlQuery.append(" left outer join ( ");
		stringSqlQuery.append("         select a.id_oper ");
		stringSqlQuery.append("         , max(CASE WHEN a.NUMERO_RECIBO = 1 THEN add_months(a.FECHA_FIN+1,-1) END) fecha_inicio ");
		stringSqlQuery.append("         , max(a.FECHA_FIN+1) fecha_fin ");
		stringSqlQuery.append("         , min(case when round(nvl(cobros_a.capital,0) + nvl(cobros_a.interes,0) + nvl(cobros_a.iva,0) ,2) < round(nvl(a.amortizacion,0) + nvl(a.interes,0) + nvl(a.iva,0) + nvl(a.extra,0),2) and trunc(a.fecha_fin) <= add_months(:fechaFinPeriodo,-1) then a.fecha_fin + 1 else null end) fecha_exigibilidad ");
		stringSqlQuery.append("         , max(case when round(nvl(cobros_a.capital,0) + nvl(cobros_a.interes,0) + nvl(cobros_a.iva,0) ,2) < round(nvl(a.amortizacion,0) + nvl(a.interes,0) + nvl(a.iva,0) + nvl(a.extra,0),2) and trunc(a.fecha_fin) <= add_months(:fechaFinPeriodo,-1) then MONTHS_BETWEEN(:fechaFinPeriodo,a.fecha_fin) else 0 end) meses_vencimiento  ");
		stringSqlQuery.append("         , sum(case when round(nvl(cobros_a.capital,0) + nvl(cobros_a.interes,0) + nvl(cobros_a.iva,0) ,2) < round(nvl(a.amortizacion,0) + nvl(a.interes,0) + nvl(a.iva,0) + nvl(a.extra,0),2) and trunc(a.fecha_fin) <= add_months(:fechaFinPeriodo,-1) then round(nvl(a.amortizacion,0) + nvl(a.interes,0) + nvl(a.iva,0) + nvl(a.extra,0),2) - round(nvl(cobros_a.capital,0) + nvl(cobros_a.interes,0) + nvl(cobros_a.iva,0) ,2) else 0 end) saldo_imp ");
		stringSqlQuery.append("         from  amortizaciones a ");
		stringSqlQuery.append("         left join operaciones op on a.id_oper = op.id_oper ");
		stringSqlQuery.append("         left join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper ");
		stringSqlQuery.append("         left join ( ");
		stringSqlQuery.append("              select ca.id_oper, ca.numero_recibo ");
		stringSqlQuery.append("              , sum(ca.amortizacion) capital ");
		stringSqlQuery.append("              , sum(ca.interes) interes ");
		stringSqlQuery.append("              , sum(ca.iva) iva ");
		stringSqlQuery.append("              from cobros_amortizacion ca ");
		stringSqlQuery.append("              left join det_cobros dc on ca.id_det_cobro = dc.id_det_cobro ");
		stringSqlQuery.append("              left join cobros c on dc.id_cobro = c.id_cobro ");
		stringSqlQuery.append("              where c.fecha_cobro <= :fechaFinPeriodo ");
		stringSqlQuery.append("              group by ca.id_oper, ca.numero_recibo ");
		stringSqlQuery.append("         ) cobros_a on cobros_a.id_oper = a.id_oper and cobros_a.numero_recibo = a.numero_recibo ");
		stringSqlQuery.append("         where op.ID_PROPIETARIO in (:propietario) and po.cve_status in (:carteraViva,31) ");
		stringSqlQuery.append("         group by a.id_oper ");
		stringSqlQuery.append(" ) ria on op.id_oper = ria.id_oper ");
		
		stringSqlQuery.append("        left outer join (   ");
		stringSqlQuery.append("            SELECT a.id_oper  ");
		stringSqlQuery.append("            , sum(case when a.fecha_fin not between nvl(cd.fecha_inicio,to_date('01011900','ddmmrrrr')) and nvl(cd.fecha_fin,to_date('01011900','ddmmrrrr')) then 1 else 0 end) recibos_impagados  ");
		stringSqlQuery.append("            FROM amortizaciones a  ");
		stringSqlQuery.append("            left join operaciones op on a.id_oper = op.id_oper  ");
		stringSqlQuery.append("            left join FMATF_T_CONTINGENCIA_DETALLE cd on op.id_oper = cd.id_oper  ");
		stringSqlQuery.append("            left join (   ");
		stringSqlQuery.append("                  SELECT ca.id_oper, ca.numero_recibo   ");
		stringSqlQuery.append("                  ,SUM(NVL(ca.amortizacion,0) + NVL(ca.interes,0) + NVL(ca.iva,0)) importe    ");
		stringSqlQuery.append("                  FROM cobros_amortizacion ca   ");
		stringSqlQuery.append("                  left join det_cobros dc on ca.id_det_cobro = dc.id_det_cobro   ");
		stringSqlQuery.append("                  left join cobros c on dc.id_cobro = c.id_cobro   ");
		stringSqlQuery.append("                  left join VW_FECHA_PERIODO_CONTA cpc on cpc.Fecha_fin = :fechaFinPeriodo  ");
		stringSqlQuery.append("                  where trunc(c.fecha_cobro) <= cpc.fecha_fin  ");
		stringSqlQuery.append("                  GROUP BY ca.id_oper, ca.numero_recibo   ");
		stringSqlQuery.append("            ) cobros_a ON a.id_oper = cobros_a.id_oper AND a.numero_recibo = cobros_a.numero_recibo    ");
		stringSqlQuery.append("            left join VW_FECHA_PERIODO_CONTA cpc on cpc.Fecha_fin = :fechaFinPeriodo  ");
		stringSqlQuery.append("            where ROUND(NVL(cobros_a.importe,0),2) < ROUND(NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0),2)   ");
		stringSqlQuery.append("            and a.fecha_fin <= add_months(cpc.fecha_fin,-1)    ");
		
		stringSqlQuery.append("            group by a.id_oper  ");
		stringSqlQuery.append("      ) ria_imp on op.id_oper = ria_imp.id_oper  ");		
		
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {		
		stringSqlQuery.append("WHERE op.fecha_activacion < :fechaFinPeriodo +1 ");
		stringSqlQuery.append("and po.cve_status in (:carteraViva,31) ");
		
		if (idPropietario != null) {
			stringSqlQuery.append("and OP.ID_PROPIETARIO in (:propietario) ");
		}

		if (idOper != null) {
			stringSqlQuery.append("and op.id_oper in (:idOper) ");
		}
		
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		
		query.setParameter("fechaFinPeriodo", fechaFinPeriodo);				
		
		if (estatusCartera != null) {
			EstatusOperacionGrupos estatusOperacionGrupo = EstatusOperacionGrupos.getEstatusOperacionById(estatusCartera);
			query.setParameterList("carteraViva", estatusOperacionGrupo.getGroup());
		} 
		
		if (idPropietario != null) {
			Propietario propietario = Propietario.getById(idPropietario);
			query.setParameterList("propietario", propietario.getClavesCatalogo());
		}
		
		if (idOper != null) {
			query.setParameter("idOper", idOper);
		}
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlCarteraContable2.class);
	}



}
