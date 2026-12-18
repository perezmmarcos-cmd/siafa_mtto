package finanmadrid.persistencia.filters.reportes;
/***
 * @author jeanvega
 **/
import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.ReporteDetalleConta;

public class ReporteDetalleContaSqlFilter extends SqlFilter {
	private Long periodo;
	private String idOperaciones;
	
	public ReporteDetalleContaSqlFilter(Long periodo, String idOperaciones){
		this.periodo = periodo;
		this.idOperaciones = idOperaciones;
	}
	
	

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" select to_number(op.numero_contrato) contrato ");
		stringSqlQuery.append(" , nvl(ac.numero_recibo,0) numero_recibo, nvl((a.fecha_fin+1),to_date('01/01/1900','dd/mm/rrrr')) vencimiento ");
		stringSqlQuery.append(" , nvl(a.interes,0) interes ");
		stringSqlQuery.append(" ,sum(nvl(decode(ac.id_cuenta, 51400000, case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe end),0)) c_51400000 ");
		stringSqlQuery.append(" ,sum(nvl(decode(ac.id_cuenta, 14010309, case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe end),0)) c_14010309 ");
		
		stringSqlQuery.append(" , c.id_periodo, c.fecha_contable ,ct.id_proceso, nvl(ac.reverso,0) reverso ");

		stringSqlQuery.append(" ,sum(nvl(decode(ac.id_cuenta, 13120200, case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe end),0)) c_13120200 ");    
		stringSqlQuery.append(" ,sum(nvl(decode(ac.id_cuenta, 13120100, case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe end),0)) c_13120100 ");
		stringSqlQuery.append(" ,sum(nvl(decode(ac.id_cuenta, 13533200, case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe end),0)) c_13533200 ");  
		stringSqlQuery.append(" ,sum(nvl(decode(ac.id_cuenta, 13530300, case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe end),0)) c_13530300 ");

		stringSqlQuery.append(" ,sum(nvl(decode(ac.id_cuenta, 13190800, case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe end),0)) c_13190800 ");    
		stringSqlQuery.append(" ,sum(nvl(decode(ac.id_cuenta, 13190500, case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe end),0)) c_13190500 ");
		stringSqlQuery.append(" ,sum(nvl(decode(ac.id_cuenta, 13720100, case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe end),0)) c_13720100 ");      
		stringSqlQuery.append(" ,sum(nvl(decode(ac.id_cuenta, 13720200, case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe end),0)) c_13720200 ");
		        
		stringSqlQuery.append(" ,sum(nvl(decode(ac.id_cuenta, 14030002, case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe end),0)) c_14030002 ");
		stringSqlQuery.append(" ,sum(nvl(decode(ac.id_cuenta, 14030100, case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe end),0)) c_14030100 ");
		stringSqlQuery.append(" ,sum(nvl(decode(ac.id_cuenta, 14030200, case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe end),0)) c_14030200 ");
		stringSqlQuery.append(" ,sum(nvl(decode(ac.id_cuenta, 14040200, case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe end),0)) c_14040200 ");
		
		stringSqlQuery.append(" ,sum(nvl(decode(ac.id_cuenta, 13720600, case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe end),0)) c_13720600 ");
		stringSqlQuery.append(" ,sum(nvl(decode(ac.id_cuenta, 13720500, case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe end),0)) c_13720500 ");
		stringSqlQuery.append(" ,sum(nvl(decode(ac.id_cuenta, 14080205, case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe end),0)) c_14080205 ");
		stringSqlQuery.append(" ,sum(nvl(decode(ac.id_cuenta, 14080206, case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe end),0)) c_14080206 ");
		
		stringSqlQuery.append(" ,sum(nvl(decode(ac.id_cuenta, 13720800, case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe end),0)) c_13720800 ");
		stringSqlQuery.append(" ,sum(nvl(decode(ac.id_cuenta, 13720700, case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe end),0)) c_13720700 ");
		stringSqlQuery.append(" ,sum(nvl(decode(ac.id_cuenta, 14080207, case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe end),0)) c_14080207 ");
		stringSqlQuery.append(" ,sum(nvl(decode(ac.id_cuenta, 14080208, case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe end),0)) c_14080208 ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append(" from asientos_contables ac ");
		stringSqlQuery.append(" inner join operaciones op on ac.id_oper = op.id_oper "); 
		stringSqlQuery.append(" inner join contabilidad c on ac.id_contabilidad = c.id_contabilidad and c.id_periodo <= :periodo" );
		stringSqlQuery.append(" inner join cat_transacciones ct on ac.id_transaccion = ct.id_transaccion and ct.id_proceso in (6,2,4,3,11,13,1,14) ");
		stringSqlQuery.append(" left join amortizaciones a on ac.id_oper = a.id_oper and ac.numero_recibo = a.numero_recibo  ");
		stringSqlQuery.append(" where ac.id_cuenta in ( 13120200,13120100,13533200,13530300,13190800,13190500,13720100,13720200,14030002,14030100,14030200,14040200,51400000, 14010309,"
				+ "13720600,13720500,14080205,14080206,13720800,13720700,14080207,14080208) ");
		stringSqlQuery.append(" and op.id_oper in ("+idOperaciones+") ");

		
		
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("periodo", periodo);
//		query.setParameter("idOperaciones", idOperaciones);
		
		
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" group by to_number(op.numero_contrato), ac.numero_recibo, a.fecha_fin+1, a.interes,c.id_periodo, ac.reverso, c.fecha_contable, ct.id_proceso ");
		stringSqlQuery.append(" order by to_number(op.numero_contrato), ac.numero_recibo desc, c.fecha_contable desc ");
	}

	

	
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(ReporteDetalleConta.class);
	}
}
