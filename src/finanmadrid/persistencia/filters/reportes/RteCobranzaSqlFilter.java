package finanmadrid.persistencia.filters.reportes;
/***
 * @author jeanvega
 **/
import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.ReporteCobranza;

public class RteCobranzaSqlFilter extends SqlFilter {
	private Long propietario;
	private Long periodo;
	private String fechaCorte; 
	private String fechaInicio;
	private Integer tipoCartera;
	
	public RteCobranzaSqlFilter(Long propietario, Long periodo, String fechaCorte, String fechaInicio, Integer tipoCartera){
		this.propietario = propietario;
		this.periodo= periodo;
		this.fechaCorte = fechaCorte;
		this.fechaInicio = fechaInicio;
		this.tipoCartera = tipoCartera;
	}
	
	
	public RteCobranzaSqlFilter(Long periodo, String fechaCorte, String fechaInicio){
		this.periodo= periodo;
		this.fechaCorte = fechaCorte;
		this.fechaInicio = fechaInicio;
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(ReporteCobranza.class);
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
	}

	@Override
	protected void addOptionalParameters(Query query) {
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" SELECT ");
		  // NUMERO CONTRATO
		stringSqlQuery.append(" to_number(opers.numero_contrato) numero_contrato  ");

		  // NOMBRE CLIENTE
		stringSqlQuery.append(" , CASE WHEN vcp.TP = 1 THEN vcp.PATERNO || ' ' || vcp.MATERNO || ' ' || vcp.NOMBRE else vcp.NOMBRE END nombre_cliente "); 

		  // CLAVE CLIENTE
		stringSqlQuery.append(" , vcp.ID_PERSONA || (CASE WHEN vcp.TP = 1 THEN 'F' ELSE 'M' END) clave_cliente "); 

		  // SALDO CAPITAL AL INICIO DEL PERIODO
		stringSqlQuery.append(" , CASE WHEN opers.sdo_capital_ini_periodo is null THEN 0.0  ");
		stringSqlQuery.append(" ELSE NVL(opers.sdo_capital_ini_periodo,0) END sdo_capital_ini_periodo ");

		  // COBRO TOTAL PRINCIPAL
		stringSqlQuery.append(" , NVL(cobr.cobro_total_principal,0) cobro_total_principal ");

		  // COBRO CAPITAL
		stringSqlQuery.append(" , CASE WHEN NVL(cobr.cobro_total_principal,0)=0 THEN 0.0 ");
		stringSqlQuery.append(" ELSE  ");
		stringSqlQuery.append(" CASE WHEN ((CASE WHEN opers.sdo_capital_ini_periodo is null THEN (NVL(sc.saldo_capital,0) + (NVL(coma.pendiente,0) * (1+ci.valor))) "); 
		stringSqlQuery.append(" ELSE NVL(opers.sdo_capital_ini_periodo,0) END)=0 OR NVL(cobr.cobro_total_principal,0)>0) THEN cobr.cobro_total_principal ");
		stringSqlQuery.append(" ELSE ");
		stringSqlQuery.append(" CASE WHEN ABS(cobr.cobro_total_principal) <  ABS(comApe.provision_com_x_orig) ");
		stringSqlQuery.append(" THEN cobr.cobro_total_principal ");
		stringSqlQuery.append(" ELSE ((NVL(sc.saldo_capital,0) + (NVL(coma.pendiente,0) * (1+ci.valor))) - (CASE WHEN opers.sdo_capital_ini_periodo is null THEN (NVL(sc.saldo_capital,0) + (NVL(coma.pendiente,0) * (1+ci.valor))) "); 
		stringSqlQuery.append(" ELSE NVL(opers.sdo_capital_ini_periodo,0) END) ) END  ");
		stringSqlQuery.append(" END ");
		stringSqlQuery.append(" END cobro_capital ");

		  // COBRO COMISION
		stringSqlQuery.append(" , CASE WHEN NVL(cobr.cobro_total_principal,0)=0 THEN 0.0 "); 
		stringSqlQuery.append(" ELSE CASE WHEN ABS(cobr.cobro_total_principal) <  ABS(comApe.provision_com_x_orig) ");
		stringSqlQuery.append(" THEN 0 ELSE cobr.cobro_total_principal - ( CASE WHEN NVL(cobr.cobro_total_principal,0)=0 THEN 0.0 ");
		stringSqlQuery.append(" ELSE  ");
		stringSqlQuery.append(" CASE WHEN ((CASE WHEN opers.sdo_capital_ini_periodo is null THEN (NVL(sc.saldo_capital,0) + (NVL(coma.pendiente,0) * (1+ci.valor))) "); 
		stringSqlQuery.append(" ELSE NVL(opers.sdo_capital_ini_periodo,0) END)=0 OR NVL(cobr.cobro_total_principal,0)>0) THEN cobr.cobro_total_principal ");
		stringSqlQuery.append(" ELSE CASE WHEN ABS(cobr.cobro_total_principal) <  ABS(comApe.provision_com_x_orig) ");
		stringSqlQuery.append(" THEN cobr.cobro_total_principal ELSE ((NVL(sc.saldo_capital,0) + (NVL(coma.pendiente,0) * (1+ci.valor))) - (CASE WHEN opers.sdo_capital_ini_periodo is null THEN (NVL(sc.saldo_capital,0) + (NVL(coma.pendiente,0) * (1+ci.valor))) "); 
		stringSqlQuery.append(" ELSE NVL(opers.sdo_capital_ini_periodo,0) END) ) END END ");
		stringSqlQuery.append(" END ) END END cobro_comision ");

		  // SALDO EPRC
		stringSqlQuery.append(" , (NVL(sc.saldo_capital,0) + (NVL(coma.pendiente,0) * (1+ci.valor))) eprc ");

		  // SALDO CAPITAL AL CIERRE DEL PERIODO
		stringSqlQuery.append(" , (CASE WHEN opers.sdo_capital_ini_periodo is null THEN (NVL(sc.saldo_capital,0) + (NVL(coma.pendiente,0) * (1+ci.valor)))  ");
		stringSqlQuery.append(" ELSE NVL(opers.sdo_capital_ini_periodo,0) END) + (CASE WHEN NVL(cobr.cobro_total_principal,0)=0 THEN 0.0 ");
		stringSqlQuery.append(" ELSE  ");
		stringSqlQuery.append(" CASE WHEN ((CASE WHEN opers.sdo_capital_ini_periodo is null THEN (NVL(sc.saldo_capital,0) + (NVL(coma.pendiente,0) * (1+ci.valor))) "); 
		stringSqlQuery.append(" ELSE NVL(opers.sdo_capital_ini_periodo,0) END)=0 OR NVL(cobr.cobro_total_principal,0)>0) THEN cobr.cobro_total_principal ");
		stringSqlQuery.append(" ELSE ");
		stringSqlQuery.append(" CASE WHEN ABS(cobr.cobro_total_principal) <  ABS(comApe.provision_com_x_orig) ");
		stringSqlQuery.append(" THEN cobr.cobro_total_principal ");
		stringSqlQuery.append(" ELSE ((NVL(sc.saldo_capital,0) + (NVL(coma.pendiente,0) * (1+ci.valor))) - (CASE WHEN opers.sdo_capital_ini_periodo is null THEN (NVL(sc.saldo_capital,0) + (NVL(coma.pendiente,0) * (1+ci.valor))) "); 
		stringSqlQuery.append(" ELSE NVL(opers.sdo_capital_ini_periodo,0) END) ) END  ");
		stringSqlQuery.append(" END ");
		stringSqlQuery.append(" END) saldo_capital_cierre_per ");

		  // SALDO DE INTERES AL INICIO DEL PERIODO
		stringSqlQuery.append(" , NVL(opers.sdo_interes_ini_periodo,0) sdo_interes_ini_periodo ");

		  // INTERESES DEVENGADOS
		stringSqlQuery.append(" , NVL(cobr.intereses_devengados,0) intereses_devengados ");

		  // INTERESES COBRADOS
		stringSqlQuery.append(" , NVL(cobr.interes_cobrados,0) interes_cobrados ");

		  // TOTAL DE INTERESES DEVENGADOS NO COBRADOS
		stringSqlQuery.append(" , (NVL(opers.sdo_interes_ini_periodo,0) + NVL(cobr.interes_cobrados,0) + NVL(cobr.intereses_devengados,0) ");
		stringSqlQuery.append(" + (CASE WHEN (NVL(opers.sdo_interes_ini_periodo,0) + NVL(cobr.interes_cobrados,0) + NVL(cobr.intereses_devengados,0))  < 0 "); 
		stringSqlQuery.append(" THEN  ABS(NVL(opers.sdo_interes_ini_periodo,0) + NVL(cobr.interes_cobrados,0) + NVL(cobr.intereses_devengados,0)) ELSE 0 END)) total_intereses_dev_noc_cob ");

		  // AJUSTE DE INTERESES
		stringSqlQuery.append(" , CASE WHEN (NVL(opers.sdo_interes_ini_periodo,0) + NVL(cobr.interes_cobrados,0) + NVL(cobr.intereses_devengados,0))  < 0 "); 
		stringSqlQuery.append(" THEN  ABS(NVL(opers.sdo_interes_ini_periodo,0) + NVL(cobr.interes_cobrados,0) + NVL(cobr.intereses_devengados,0)) ELSE 0 END ajuste_intereses ");

		  // CIERRE CARTERA
		stringSqlQuery.append(" , ( (CASE WHEN opers.sdo_capital_ini_periodo is null THEN (NVL(sc.saldo_capital,0) + (NVL(coma.pendiente,0) * (1+ci.valor))) "); 
		stringSqlQuery.append(" ELSE NVL(opers.sdo_capital_ini_periodo,0) END) + (CASE WHEN NVL(cobr.cobro_total_principal,0)=0 THEN 0.0 ");
		stringSqlQuery.append(" ELSE  ");
		stringSqlQuery.append(" CASE WHEN ((CASE WHEN opers.sdo_capital_ini_periodo is null THEN (NVL(sc.saldo_capital,0) + (NVL(coma.pendiente,0) * (1+ci.valor))) "); 
		stringSqlQuery.append(" ELSE NVL(opers.sdo_capital_ini_periodo,0) END)=0 OR NVL(cobr.cobro_total_principal,0)>0) THEN cobr.cobro_total_principal ");
		stringSqlQuery.append(" ELSE CASE WHEN ABS(cobr.cobro_total_principal) <  ABS(comApe.provision_com_x_orig) ");
		//TODO: Validar factor IVA
		stringSqlQuery.append(" THEN cobr.cobro_total_principal ELSE ((NVL(sc.saldo_capital,0) + (NVL(coma.pendiente,0) * (1+ci.valor))) - (CASE WHEN opers.sdo_capital_ini_periodo is null THEN (NVL(sc.saldo_capital,0) + (NVL(coma.pendiente,0) * (1+ci.valor))) "); 
		stringSqlQuery.append(" ELSE NVL(opers.sdo_capital_ini_periodo,0) END) ) END END END)) "); 
		stringSqlQuery.append(" + ( (NVL(opers.sdo_interes_ini_periodo,0) + NVL(cobr.interes_cobrados,0) + NVL(cobr.intereses_devengados,0) ");
		stringSqlQuery.append(" + (CASE WHEN (NVL(opers.sdo_interes_ini_periodo,0) + NVL(cobr.interes_cobrados,0) + NVL(cobr.intereses_devengados,0))  < 0 "); 
		stringSqlQuery.append(" THEN ABS(NVL(opers.sdo_interes_ini_periodo,0) + NVL(cobr.interes_cobrados,0) + NVL(cobr.intereses_devengados,0)) ELSE 0 END))  ");
		stringSqlQuery.append(" ) cierre_cartera ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" FROM operaciones ope   ");
		stringSqlQuery.append(" INNER JOIN(  ");
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" o.id_oper  ");
		stringSqlQuery.append(" , o.id_pros_oper  ");
		stringSqlQuery.append(" , TRUNC(o.fecha_activacion) fecha_activacion ");
		stringSqlQuery.append(" , o.id_tipo_cartera  ");
		stringSqlQuery.append(" , o.id_propietario  ");
		stringSqlQuery.append(" , o.numero_contrato  ");
		stringSqlQuery.append(" , rpte.sdo_capital_ini_periodo  ");
		stringSqlQuery.append(" , rpte.sdo_interes_ini_periodo  ");
		stringSqlQuery.append(" from operaciones o  ");
		stringSqlQuery.append(" left join(  ");
		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" rpt.id_oper  ");
		stringSqlQuery.append(" ,rpt.sdo_principal_cierre sdo_capital_ini_periodo  ");
		stringSqlQuery.append(" ,rpt.sdo_interes_cierre   sdo_interes_ini_periodo  ");
		stringSqlQuery.append(" from fmatf_t_rpt_cobranza rpt   ");
		stringSqlQuery.append(" where rpt.id_periodo = "+(periodo-1) );
		if(propietario != null){
			stringSqlQuery.append(" and rpt.id_propietario= "+ propietario);
		}
		stringSqlQuery.append(" )rpte on rpte.id_oper = o.id_oper  ");
		stringSqlQuery.append(" where (TRUNC(o.fecha_activacion) between to_date('"+ fechaInicio +"','dd/MM/yyyy') and to_date('"+ fechaCorte +"','dd/MM/yyyy') or rpte.id_oper is not null)  ");
		if(propietario != null){
			stringSqlQuery.append(" and o.id_propietario= "+ propietario);
		}
		stringSqlQuery.append(" )opers on ope.id_oper = opers.id_oper  "); 
		
		stringSqlQuery.append(" INNER JOIN prospecto_operaciones po ON po.id_pros_oper = ope.id_pros_oper ");
		stringSqlQuery.append(" INNER JOIN VW_CLIENTES_PROSPECTO vcp ON opers.ID_PROS_OPER = vcp.ID_PROS_OPER  ");
		stringSqlQuery.append(" INNER JOIN vw_pros_vehiculo_cotizacion pvc on pvc.id_pros_oper= opers.id_pros_oper  ");
		stringSqlQuery.append(" INNER JOIN cotizaciones cot on cot.id_cotizacion = pvc.id_cotizacion  ");
		stringSqlQuery.append(" INNER JOIN cat_iva ci on ci.cve_iva = cot.cve_iva  ");

		stringSqlQuery.append(" left join(  ");
		stringSqlQuery.append(" select oo.id_oper,  ");
		stringSqlQuery.append(" co.intereses_devengados,  ");
		stringSqlQuery.append(" co.cobro_total_principal,  ");
		stringSqlQuery.append(" co.interes_cobrados  ");
		stringSqlQuery.append(" from operaciones oo  ");
		stringSqlQuery.append(" left join(  ");
		stringSqlQuery.append(" select    ");
		stringSqlQuery.append(" op.id_oper  ");
		stringSqlQuery.append(" , sum(nvl(case when ac.id_cuenta in (51400000)  then case ac.naturaleza when 'C' then ac.importe else -ac.importe  end else 0 end,0)) intereses_devengados  ");
		stringSqlQuery.append(" , sum(nvl(case when ac.id_cuenta in (13120200,13120100,13533200,13530300) and ct.id_proceso = 2 then case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe  end else 0 end,0)) cobro_total_principal  ");
		stringSqlQuery.append(" , sum(nvl(case when ac.id_cuenta in (13190800,13190500,13720100,13720200,51400000)  and ct.id_proceso = 2 then case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe  end else 0 end,0)) interes_cobrados  ");    

		stringSqlQuery.append(" from asientos_contables ac  ");
		stringSqlQuery.append(" inner join operaciones op on ac.id_oper = op.id_oper ");
		if(propietario != null){
			stringSqlQuery.append(" and op.id_propietario = " + propietario);
		}
		stringSqlQuery.append(" inner join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper  ");
		stringSqlQuery.append(" inner join cat_status_operacion cso on po.cve_status = cso.cve_status  ");
		stringSqlQuery.append(" inner join contabilidad c on ac.id_contabilidad = c.id_contabilidad and c.id_periodo in ("+periodo+")  "); 
		stringSqlQuery.append(" inner join cat_transacciones ct on ac.id_transaccion = ct.id_transaccion and ct.id_proceso in (2,6)  ");

		stringSqlQuery.append(" where ac.id_cuenta in (51400000,13120200,13120100,13533200,13530300,13190800,13190500,13720100,13720200,14030002,14030100,14030200,24030806,51420000,51460000)  ");
		stringSqlQuery.append(" group by op.id_propietario,op.id_oper, op.fecha_activacion, cso.descripcion  ");
		stringSqlQuery.append(" order by op.id_propietario,op.fecha_activacion  ");
		stringSqlQuery.append(" )co on co.id_oper = oo.id_oper  ");
		stringSqlQuery.append(" )cobr on opers.id_oper = cobr.id_oper  ");
		stringSqlQuery.append(" left join(  ");
		stringSqlQuery.append(" select conta.id_propietario, conta.contrato  ");
		stringSqlQuery.append(" , conta.id_oper  ");
		stringSqlQuery.append(" , sum(conta.provision) + sum(conta.iva_provision) provision_com_x_orig  ");
		stringSqlQuery.append(" from (  ");
		stringSqlQuery.append(" select op.id_oper, op.id_propietario,to_number(op.numero_contrato) contrato  ");
		stringSqlQuery.append(" ,c.id_periodo         ");
		stringSqlQuery.append(" , nvl(sum(case when ac.id_cuenta = 14080200 then case when ac.naturaleza = 'D' then ac.importe else -1 * ac.importe end else 0 end),0)  pendiente  ");           
		stringSqlQuery.append(" , nvl(sum(case when ac.id_cuenta = 14080201 then case when ac.naturaleza = 'D' then ac.importe else -1 * ac.importe end else 0 end),0)  pendiente_iva  ");
		stringSqlQuery.append(" , nvl(sum(case when ac.id_cuenta = 53050002 and ac.id_transaccion in (114,214) and c.id_periodo = "+periodo+" then case when ac.naturaleza = 'D' then ac.importe else -1 * ac.importe end else 0 end),0)  provision  ");
		stringSqlQuery.append(" , nvl(sum(case when ac.id_cuenta = 24030702 and ac.id_transaccion in (114,214) and c.id_periodo = "+periodo+" then case when ac.naturaleza = 'D' then ac.importe else -1 * ac.importe end else 0 end),0)  iva_provision   ");   
		stringSqlQuery.append(" from contabilidad c   ");
		stringSqlQuery.append(" inner join asientos_contables ac on c.id_contabilidad = ac.id_contabilidad  ");
		stringSqlQuery.append(" inner join operaciones op on ac.id_oper = op.id_oper");
		if(propietario != null){
			stringSqlQuery.append(" and op.id_propietario = " + propietario);
		}
		stringSqlQuery.append(" inner join vw_clientes_prospecto vcp on op.id_pros_oper = vcp.ID_PROS_OPER   ");
		stringSqlQuery.append(" inner join cat_transacciones ct on ac.id_transaccion = ct.id_transaccion and ct.id_proceso = 7  ");
		stringSqlQuery.append(" where ac.id_cuenta in (14080200,14080201,53050002,24030702)  ");  
		stringSqlQuery.append(" group by op.id_propietario,to_number(op.numero_contrato), c.id_periodo, op.id_oper  ");
		stringSqlQuery.append(" ) conta  ");
		stringSqlQuery.append(" group by conta.id_propietario,conta.contrato, conta.id_oper  ");
		stringSqlQuery.append(" )comApe on comApe.id_oper = opers.id_oper  ");
		stringSqlQuery.append(" LEFT JOIN (   ");
		stringSqlQuery.append(" SELECT a.id_oper  "); 
		stringSqlQuery.append(" , SUM(nvl(a.amortizacion,0)  + nvl(a.extra,0))  - sum(nvl(cobros_a.capital,0)) saldo_capital  "); 
		stringSqlQuery.append(" from amortizaciones a  "); 
		stringSqlQuery.append(" left join (  "); 
		stringSqlQuery.append(" select ca.id_oper, ca.numero_recibo  "); 
		stringSqlQuery.append(" , sum(ca.amortizacion) capital  "); 
		stringSqlQuery.append(" , sum(ca.interes) interes  "); 
		stringSqlQuery.append(" , sum(ca.iva) iva  "); 
		stringSqlQuery.append(" from cobros_amortizacion ca  "); 
		stringSqlQuery.append(" inner join det_cobros dc on ca.id_det_cobro = dc.id_det_cobro  "); 
		stringSqlQuery.append(" inner join cobros c on dc.id_cobro = c.id_cobro and trunc(c.fecha_cobro) <= to_date('"+ fechaCorte +"','dd/mm/rrrr')  ");
		stringSqlQuery.append(" group by ca.id_oper, ca.numero_recibo  "); 
		stringSqlQuery.append(" ) cobros_a on cobros_a.id_oper = a.id_oper and cobros_a.numero_recibo = a.numero_recibo  "); 
		stringSqlQuery.append(" where round(nvl(cobros_a.capital,0) + nvl(cobros_a.interes,0) + nvl(cobros_a.iva,0),2) < round(nvl(a.amortizacion,0) + nvl(a.interes,0) + nvl(a.iva,0) + nvl(a.extra,0),2)  "); 
		stringSqlQuery.append(" group by a.id_oper  ");       
		stringSqlQuery.append(" ) sc on opers.id_oper = sc.id_oper  "); 
		stringSqlQuery.append(" left join (  "); 
		stringSqlQuery.append(" select iniac.id_oper  "); 
		stringSqlQuery.append(" , sum(pendiente) pendiente  "); 
		stringSqlQuery.append(" from (  "); 
		stringSqlQuery.append(" select ac.id_oper  "); 
		stringSqlQuery.append(" ,c.id_periodo  ");        
		stringSqlQuery.append(" , nvl(sum(case when ac.id_cuenta = 14080200 then case when ac.naturaleza = 'D' then ac.importe else -1 * ac.importe end else 0 end),0)  pendiente  "); 
		stringSqlQuery.append(" from contabilidad c   ");
		stringSqlQuery.append(" inner join asientos_contables ac on c.id_contabilidad = ac.id_contabilidad  "); 
		stringSqlQuery.append(" inner join VW_FECHA_PERIODO_CONTA vfpc ON  c.id_periodo =  vfpc.ID_PERIODO and vfpc.fecha_fin <= add_months(to_date('"+ fechaCorte +"','dd/mm/rrrr'),1)  "); 
		stringSqlQuery.append(" where ac.id_cuenta in (14080200)    ");
		stringSqlQuery.append(" group by ac.id_oper, c.id_periodo   ");
		stringSqlQuery.append(" union all   ");
		stringSqlQuery.append(" select sid.id_oper  "); 
		stringSqlQuery.append(" , 0 id_periodo   ");
		stringSqlQuery.append(" , nvl(sid.c_14080200,0) pendiente  "); 
		stringSqlQuery.append(" from saldos_iniciales_diciembre sid   ");
		stringSqlQuery.append(" ) iniac   ");
		stringSqlQuery.append(" group by iniac.id_oper  ");     
		stringSqlQuery.append(" ) coma on opers.id_oper = coma.id_oper  "); 
		stringSqlQuery.append(" left join (   ");
		stringSqlQuery.append(" select a.id_oper  ");
		stringSqlQuery.append(" , sum(nvl(a.interes,0)) - sum(nvl(cobros_a.interes,0)) interes_devengado  "); 
		stringSqlQuery.append(" from amortizaciones a   ");
		stringSqlQuery.append(" left join (   ");
		stringSqlQuery.append(" select ca.id_oper, ca.numero_recibo  "); 
		stringSqlQuery.append(" , sum(ca.amortizacion) capital  "); 
		stringSqlQuery.append(" , sum(ca.interes) interes  "); 
		stringSqlQuery.append(" , sum(ca.iva) iva  "); 
		stringSqlQuery.append(" from cobros_amortizacion ca  "); 
		stringSqlQuery.append(" inner join det_cobros dc on ca.id_det_cobro = dc.id_det_cobro  "); 
		stringSqlQuery.append(" inner join cobros c on dc.id_cobro = c.id_cobro and trunc(c.fecha_cobro) <= to_date('"+ fechaCorte +"','dd/mm/rrrr')  ");
		stringSqlQuery.append(" group by ca.id_oper, ca.numero_recibo  "); 
		stringSqlQuery.append(" ) cobros_a on cobros_a.id_oper = a.id_oper and cobros_a.numero_recibo = a.numero_recibo  "); 
		stringSqlQuery.append(" left join (  "); 
		stringSqlQuery.append(" select a.id_oper  "); 
		stringSqlQuery.append(" , min(a.numero_recibo) numero  ");            
		stringSqlQuery.append(" , min(a.fecha_fin + 1) fecha_exigibilidad  "); 
		stringSqlQuery.append(" from  amortizaciones a  "); 
		stringSqlQuery.append(" left join (  "); 
		stringSqlQuery.append(" select ca.id_oper, ca.numero_recibo  "); 
		stringSqlQuery.append(" , sum(ca.amortizacion) capital  "); 
		stringSqlQuery.append(" , sum(ca.interes) interes  ");        
		stringSqlQuery.append(" , sum(ca.iva) iva  "); 
		stringSqlQuery.append(" from cobros_amortizacion ca  "); 
		stringSqlQuery.append(" inner join det_cobros dc on ca.id_det_cobro = dc.id_det_cobro  "); 
		stringSqlQuery.append(" inner join cobros c on dc.id_cobro = c.id_cobro and trunc(c.fecha_cobro) <= to_date('"+ fechaCorte +"','dd/mm/rrrr')  ");
		stringSqlQuery.append(" group by ca.id_oper, ca.numero_recibo  "); 
		stringSqlQuery.append(" ) cobros_a on cobros_a.id_oper = a.id_oper and cobros_a.numero_recibo = a.numero_recibo  "); 
		stringSqlQuery.append(" where round(nvl(cobros_a.capital,0) + nvl(cobros_a.interes,0) + nvl(cobros_a.iva,0) ,2) < round(nvl(a.amortizacion,0) + nvl(a.interes,0) + nvl(a.iva,0) + nvl(a.extra,0),2)  ");
		stringSqlQuery.append(" group by a.id_oper  "); 
		stringSqlQuery.append(" ) ria on a.id_oper = ria.id_oper  "); 
		stringSqlQuery.append(" where round(nvl(cobros_a.capital,0) + nvl(cobros_a.interes,0) + nvl(cobros_a.iva,0),2) < round(nvl(a.amortizacion,0) + nvl(a.interes,0) + nvl(a.iva,0) + nvl(a.extra,0),2) and a.fecha_fin+1 <= add_months(ria.fecha_exigibilidad,+3)  "); 
		stringSqlQuery.append(" and trunc(a.fecha_fin) <= to_date('"+ fechaCorte +"','dd/mm/rrrr')  ");
		stringSqlQuery.append(" group by a.id_oper  ");      
		stringSqlQuery.append(" ) si  on opers.id_oper = si.id_oper  ");

		stringSqlQuery.append(" where TRUNC(ope.fecha_activacion) <= to_date('"+ fechaCorte +"','dd/mm/rrrr')+1 ");
		if(propietario != null){
			stringSqlQuery.append(" and ope.id_propietario = "+ propietario );
		}
		
		if(tipoCartera != null){
			stringSqlQuery.append(" and ope.id_tipo_cartera = " + tipoCartera);
		}
		
		stringSqlQuery.append(" and po.cve_status IN (7,8,19,20,23,25,18,21,9) ");
		stringSqlQuery.append(" and (opers.sdo_capital_ini_periodo > 0 or opers.sdo_capital_ini_periodo is null)   ");
		stringSqlQuery.append(" order by opers.fecha_activacion, opers.id_oper  ");
	}
}



