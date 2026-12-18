package finanmadrid.persistencia.filters.reportes;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.ReporteMultivaPagosCuota;

public class ReporteMultivaReduccionCapitalSqlFilter extends SqlFilter {

	private String fecha;
	private Long periodo;
	
	public ReporteMultivaReduccionCapitalSqlFilter(String fecha, Long periodo){
		this.fecha = fecha;
		this.periodo = periodo;
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(ReporteMultivaPagosCuota.class);
		
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("SELECT to_number(op.numero_contrato) idCredito ");
		stringSqlQuery.append(",to_char(c.fecha_cobro, 'yyyymmdd') fechaPago ");
		stringSqlQuery.append(",sum(ca.amortizacion + ca.interes + ca.iva) montoPago ");
		stringSqlQuery.append(",' ' cuenta ");
		stringSqlQuery.append(", CASE WHEN DC.ID_TIPO_APLICACION_COBRO IN (3,12) THEN ria.mensualidad ELSE 0 END cuota ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from cobros_amortizacion ca ");
		stringSqlQuery.append("inner join amortizaciones a on ca.id_oper = a.id_oper and ca.numero_recibo = a.numero_recibo "); 
		stringSqlQuery.append("inner join operaciones op on a.id_oper = op.id_oper and op.id_propietario = 80 ");
		stringSqlQuery.append("inner join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper  ");
		stringSqlQuery.append("inner join det_cobros dc on ca.id_det_cobro = dc.id_det_cobro ");
		stringSqlQuery.append("inner join cobros c on dc.id_cobro = c.id_cobro ");
		stringSqlQuery.append("inner join ( ");
			stringSqlQuery.append("select ac.referencia,  ac.id_oper, ac.numero_recibo ");
			stringSqlQuery.append("from asientos_contables ac ");
			stringSqlQuery.append("inner join contabilidad c on ac.id_contabilidad = c.id_contabilidad and c.id_periodo in ("+periodo+") ");
			stringSqlQuery.append("inner join cat_transacciones ct on ac.id_transaccion = ct.id_transaccion and ct.id_proceso = 2 ");
			stringSqlQuery.append("group by ac.referencia, ac.id_oper, ac.numero_recibo ");
		stringSqlQuery.append(") conta on dc.id_det_cobro = conta.referencia and ca.id_oper = conta.id_oper and a.numero_recibo = conta.numero_recibo ");
		stringSqlQuery.append("left outer join ( ");
			stringSqlQuery.append("select a.id_oper,  a.amortizacion + a.interes mensualidad ");
			stringSqlQuery.append("from amortizaciones a ");
			stringSqlQuery.append("inner join ( ");
				stringSqlQuery.append("SELECT a.id_oper ");
				stringSqlQuery.append(", min(a.fecha_fin) fecha_fin ");         
				stringSqlQuery.append("FROM amortizaciones a ");
				stringSqlQuery.append("LEFT OUTER JOIN ( "); 
					stringSqlQuery.append("SELECT ca.id_oper ");
					stringSqlQuery.append(",ca.numero_recibo ");
					stringSqlQuery.append(",SUM(NVL(ca.amortizacion,0) + NVL(ca.interes,0) + NVL(ca.iva,0)) importe ");         
					stringSqlQuery.append("FROM cobros_amortizacion ca ");
					stringSqlQuery.append("GROUP BY ca.id_oper, ca.numero_recibo "); 
				stringSqlQuery.append(") cobros_a ON a.id_oper = cobros_a.id_oper AND a.numero_recibo = cobros_a.numero_recibo "); 
				stringSqlQuery.append("where NVL(cobros_a.importe,0) <= 0 ");
				stringSqlQuery.append("group by a.id_oper ");
			stringSqlQuery.append(") cu on a.id_oper = cu.id_oper and a.fecha_fin = cu.fecha_fin ");  
		stringSqlQuery.append(") ria on op.id_oper = ria.id_oper ");
		stringSqlQuery.append("where a.fecha_inicio >= a.fecha_fin and nvl(a.interes,0) <= 0 and po.cve_status not in (9,18,21) ");
		stringSqlQuery.append("and c.fecha_cobro between TO_DATE('"+fecha+" 00:00:00','DD/MM/YYYY HH24:MI:SS') and TO_DATE('"+fecha+" 23:59:59','DD/MM/YYYY HH24:MI:SS') ");
		stringSqlQuery.append("group by to_number(op.numero_contrato) ,to_char(c.fecha_cobro, 'yyyymmdd') , CASE WHEN DC.ID_TIPO_APLICACION_COBRO IN (3,12) THEN ria.mensualidad ELSE 0 END ");
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		// TODO Auto-generated method stub
		
	}

	@Override
	protected void addOptionalParameters(Query query) {
		// TODO Auto-generated method stub
		
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		// TODO Auto-generated method stub
		
	}

}
