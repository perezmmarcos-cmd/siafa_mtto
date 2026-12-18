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
public class SaldosOperacionesCierreInserter extends Inserter {

	private Long idPeriodo;
	
	public SaldosOperacionesCierreInserter(Long idPeriodo) {
		super();
		this.idPeriodo = idPeriodo;
	}
	
	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.dml.Inserter#addInsert(java.lang.StringBuilder)
	 */
	@Override
	protected void addInsert(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("insert into FMATF_T_CARTERA_SLDS_OP_CIERRE  ");
	}

	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.dml.Inserter#addProjetion(java.lang.StringBuilder)
	 */
	@Override
	protected void addProjetion(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select vfpc.id_periodo ID_PERIODO "); 
		stringSqlQuery.append(", op.id_propietario ID_PROPIETARIO "); 
		stringSqlQuery.append(", op.id_oper ID_OPER "); 
		stringSqlQuery.append(", op.id_estatus_cartera  "); 
		stringSqlQuery.append(", sum(case when trunc(op.fecha_activacion) between vfpc.fecha_inicio and vfpc.fecha_fin then nvl(cnt.capital_alta,0) else 0 end) ALTA_CAPITAL  "); 
		stringSqlQuery.append(", sum(case when trunc(op.fecha_activacion) between vfpc.fecha_inicio and vfpc.fecha_fin then nvl(sdo.comision_total,0) else 0 end) ALTA_COMISION  "); 
		stringSqlQuery.append(", sum(nvl(cnt.interes_dev,0)) DEVENGO_INTERES  "); 
		stringSqlQuery.append(", sum(nvl(cnt.incremento,0)) INCREMENTOS  "); 
		stringSqlQuery.append(", sum(nvl(cnt.cobro_capital,0)) COBRANZA_CAPITAL "); 
		stringSqlQuery.append(", sum(nvl(cnt.cobro_interes,0)) COBRANZA_INTERES "); 
		stringSqlQuery.append(", sum(nvl(cnt.cobro_comision,0)) COBRANZA_COMISION "); 
		stringSqlQuery.append(", sum(case when trunc(cp.fecha_venta) between vfpc.fecha_inicio and vfpc.fecha_fin then nvl(cnt.capital_sdo,0) + nvl(cnt.interes_sdo,0) else 0 end) VENTAS "); 
		stringSqlQuery.append(", sum(case when op.id_propietario = 1 and cnt.p_anulado = 1 then nvl(cnt.capital_sdo,0) + nvl(cnt.interes_sdo,0) else 0 end) ANULADOS "); 
		stringSqlQuery.append(", sum(case when op.id_propietario = 1 and cnt.p_fallido = 1 then nvl(cnt.capital_sdo,0) + nvl(cnt.interes_sdo,0) else 0 end) QUEBRANTOS "); 
		stringSqlQuery.append(", sum(case when op.id_propietario = 1 then nvl(sdo.Capital,0) else 0 end) SALDO_CAPITAL "); 
		stringSqlQuery.append(", sum(case when op.id_propietario = 1 then nvl(cnt.interes_sdo,0) else 0 end) SALDO_INTERES "); 
		stringSqlQuery.append(", sum(case when op.id_propietario = 1 then nvl(sdo.comision,0) else 0 end) SALDO_COMISION "); 
		stringSqlQuery.append(", sysdate FECHA_CREACION "); 
		
	}

	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.dml.Inserter#addUniverse(java.lang.StringBuilder)
	 */
	@Override
	protected void addUniverse(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from operaciones op "); 
		stringSqlQuery.append("left join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper "); 
		stringSqlQuery.append("left join fmatf_t_cat_propietario cp on op.id_propietario = cp.id_propietario "); 
		stringSqlQuery.append("left join ( "); 
		stringSqlQuery.append("       "); 
		stringSqlQuery.append("      Select Ad.Id_Oper       "); 
		stringSqlQuery.append("      , Sum(case when Ad.Id_Accesorio not in (4,5) then nvl(Ad.Capital,0) + nvl(Ad.Extraordinario,0) - nvl(Cad.Capital,0) else 0 end) Capital "); 
		stringSqlQuery.append("      , Sum(case when Ad.Id_Accesorio in (4,5) then nvl(Ad.Capital,0) + nvl(Ad.Extraordinario,0) - nvl(Cad.Capital,0) else 0 end) comision "); 
		stringSqlQuery.append("      , Sum(case when Ad.Id_Accesorio in (4,5) then nvl(Ad.interes,0)  - nvl(Cad.interes,0) else 0 end) interes "); 
		stringSqlQuery.append("      , Sum(case when Ad.Id_Accesorio not in (4,5) then nvl(Ad.Capital,0) + nvl(Ad.Extraordinario,0) else 0 end) Capital_total  "); 
		stringSqlQuery.append("      , Sum(case when Ad.Id_Accesorio in (4,5) then nvl(Ad.Capital,0) + nvl(Ad.Extraordinario,0) else 0 end) comision_total "); 
		stringSqlQuery.append("      from Fmatf_T_Amortizaciones_Detalle Ad "); 
		stringSqlQuery.append("      left join operaciones op on ad.id_oper = op.id_oper  "); 
		stringSqlQuery.append("      left join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper "); 
		stringSqlQuery.append("      Left Join (       "); 
		stringSqlQuery.append("          Select C.Id_Oper, C.Numero_Recibo, C.Id_Accesorio "); 
		stringSqlQuery.append("          , Sum(C.Capital) Capital "); 
		stringSqlQuery.append("          , Sum(C.Interes) Interes "); 
		stringSqlQuery.append("          , Sum(C.Iva) Iva "); 
		stringSqlQuery.append("          From Fmatf_T_Cobro_Amortiza_Detalle C "); 
		stringSqlQuery.append("          left join det_cobros dc on c.id_det_cobro = dc.id_det_cobro "); 
		stringSqlQuery.append("          left join cobros co on dc.id_cobro = co.id_cobro "); 
		stringSqlQuery.append("          left join operaciones op on c.id_oper = op.id_oper  "); 
		stringSqlQuery.append("          left join fmatf_t_cat_propietario cp on op.id_propietario = cp.id_propietario            "); 
		stringSqlQuery.append("          where trunc(co.fecha_cobro) < nvl(cp.fecha_inicio_cartera,sysdate-1)           "); 
		stringSqlQuery.append("          group by C.Id_Oper, C.Numero_Recibo, C.Id_Accesorio           "); 
		stringSqlQuery.append("      ) cad On Ad.Id_Oper = Cad.Id_Oper And Ad.Numero_Recibo = Cad.Numero_Recibo And Ad.Id_Accesorio = Cad.Id_Accesorio         "); 
		stringSqlQuery.append("      where po.cve_status in (7,8,19,20,23,25,58) "); 
		stringSqlQuery.append("      group by  Ad.Id_Oper "); 
		stringSqlQuery.append(") sdo on op.id_oper = sdo.id_oper "); 
		stringSqlQuery.append("left join ( "); 
		stringSqlQuery.append("       select ac.id_oper  "); 
		stringSqlQuery.append("       , sum(case when c.id_periodo = :idPeriodo and ct.id_proceso = 1 and ac.id_cuenta in (13120200,13533200,13120100,13530300) then case when ac.naturaleza = 'D' then ac.importe else -ac.importe end else 0 end) capital_alta "); 
		stringSqlQuery.append("       , sum(case when c.id_periodo = :idPeriodo and ct.id_proceso in (2,6) and ac.id_cuenta in (51400000) then case when ac.naturaleza = 'D' then -ac.importe else ac.importe end else 0 end) interes_dev "); 
		stringSqlQuery.append("       , sum(case when c.id_periodo = :idPeriodo and ct.id_proceso = 14 and ac.id_cuenta in (13120200,13533200,13120100,13530300) then case when ac.naturaleza = 'D' then ac.importe else -ac.importe end else 0 end) incremento         "); 
		stringSqlQuery.append("       , max(case when c.id_periodo = :idPeriodo and ct.id_proceso = 1 and ac.reverso = 2 and po.cve_status = 24 then 1 else null end) p_anulado   "); 
		stringSqlQuery.append("       , max(case when c.id_periodo = :idPeriodo and ac.id_transaccion in (258) and po.cve_status = 58 then 1 else null end) p_fallido "); 
		stringSqlQuery.append("       , sum(case when ac.id_cuenta in (13120200,13533200,13120100,13530300) then case when ac.naturaleza = 'D' then ac.importe else -ac.importe end else 0 end) capital_sdo "); 
		stringSqlQuery.append("       , sum(case when ac.id_cuenta in (13190500,13720200,13190800,13720100) then case when ac.naturaleza = 'D' then ac.importe else -ac.importe end else 0 end) interes_sdo "); 
		stringSqlQuery.append("       , sum(case when c.id_periodo = :idPeriodo and ct.id_proceso = 2 and ac.id_cuenta in (13120200,13533200,13120100,13530300) then case when ac.naturaleza = 'D' then -ac.importe else ac.importe end else 0 end) cobro_capital "); 
		stringSqlQuery.append("       , sum(case when c.id_periodo = :idPeriodo and ct.id_proceso = 2 and ac.id_cuenta in (13190500,13720200,13190800,13720100,51400000) then case when ac.naturaleza = 'D' then -ac.importe else ac.importe end else 0 end) cobro_interes "); 
		stringSqlQuery.append("       , sum(case when c.id_periodo = :idPeriodo and ct.id_proceso = 2 and ac.id_cuenta in (14010309) then case when ac.naturaleza = 'D' then -ac.importe else ac.importe end else 0 end) cobro_comision "); 
		stringSqlQuery.append("       from asientos_contables ac "); 
		stringSqlQuery.append("       left join contabilidad c on ac.id_contabilidad = c.id_contabilidad "); 
		stringSqlQuery.append("       left join cat_transacciones ct on ac.id_transaccion = ct.id_transaccion "); 
		stringSqlQuery.append("       left join operaciones op on ac.id_oper = op.id_oper "); 
		stringSqlQuery.append("       left join fmatf_t_cat_propietario cp on op.id_propietario = cp.id_propietario  "); 
		stringSqlQuery.append("       left join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper "); 
		stringSqlQuery.append("       left join vw_fecha_periodo_conta vfpc on vfpc.id_periodo = c.id_periodo "); 
		stringSqlQuery.append("       where ac.id_cuenta in (13120200,13533200,13120100,13530300,13190500,13720200,13190800,13720100,14080200,14080201,51400000,14010309)  "); 
		stringSqlQuery.append("       and ct.id_proceso in (2,6,14,11,1)        "); 
		stringSqlQuery.append("       and trunc(vfpc.fecha_fin) < nvl(cp.fecha_inicio_cartera, sysdate)        "); 
		stringSqlQuery.append("       group by ac.id_oper        "); 
		stringSqlQuery.append(") cnt on op.id_oper = cnt.id_oper "); 
		stringSqlQuery.append("left join vw_fecha_periodo_conta vfpc on vfpc.abierto = 'S' "); 
		
	}

	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.dml.Inserter#addOptionalRestriccions(java.lang.StringBuilder)
	 */
	@Override
	protected void addOptionalRestriccions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("where (  "); 
		stringSqlQuery.append("        ( op.id_propietario = 1  "); 
		stringSqlQuery.append("          and  ( "); 
		stringSqlQuery.append("                  po.cve_status in (7,8,19,20,23,25) "); 
		stringSqlQuery.append("                  or (po.cve_status in (9,18,21) and nvl(cnt.cobro_capital,0) <> 0) "); 
		stringSqlQuery.append("                  or (po.cve_status in (58) and cnt.p_fallido = 1) "); 
		stringSqlQuery.append("                  or (po.cve_status in (24) and cnt.p_anulado = 1) "); 
		stringSqlQuery.append("                ) "); 
		stringSqlQuery.append("        ) "); 
		stringSqlQuery.append("        or (op.id_propietario > 1 and trunc(cp.fecha_venta) between vfpc.fecha_inicio and vfpc.fecha_fin) "); 
		stringSqlQuery.append("     ) "); 
		stringSqlQuery.append("Group By vfpc.id_periodo , op.id_propietario , op.id_oper, op.id_tipo_cartera, op.id_estatus_cartera  "); 
		stringSqlQuery.append("order by op.id_oper desc "); 
	}

	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.dml.Inserter#addOptionalParameters(org.hibernate.Query)
	 */
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("idPeriodo", idPeriodo);
	}

}
