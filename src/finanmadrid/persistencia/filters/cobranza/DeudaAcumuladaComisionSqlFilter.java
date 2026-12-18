package finanmadrid.persistencia.filters.cobranza;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlDeudaComision;

public class DeudaAcumuladaComisionSqlFilter extends SqlFilter {
	
	private Long idOper;
	
	public DeudaAcumuladaComisionSqlFilter(Long idOper) {
		this.idOper = idOper;
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlDeudaComision.class);
		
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

		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" sum(aa.comision - nvl(RIO.comision,0)) comision_deuda  ");
		stringSqlQuery.append(" ,sum(aa.iva_comision -  nvl(RIO.iva_comision,0)) comision_iva_deuda  ");
		stringSqlQuery.append(" ,oo.id_oper  ");
		stringSqlQuery.append(" from fmatf_t_bit_comision_interes aa   ");
		stringSqlQuery.append(" inner join operaciones oo on aa.id_oper = oo.id_oper  ");
		stringSqlQuery.append(" left join(  ");
		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" bb.id_pros_oper  ");
		stringSqlQuery.append(" , bb.recibo  ");
		stringSqlQuery.append(" , bb.id_oper  ");
		stringSqlQuery.append(" , bb.id_det_cobro  ");
		stringSqlQuery.append(" , nvl(sum(bb.comision),0) comision  ");
		stringSqlQuery.append(" , nvl(sum(bb.iva_comision),0)  iva_comision   ");
		stringSqlQuery.append(" from fmatf_t_saldo_comision_interes bb   ");
		stringSqlQuery.append(" group by bb.id_pros_oper, bb.recibo, bb.id_oper, bb.id_det_cobro  ");
		stringSqlQuery.append(" )RIO on aa.id_pros_oper = RIO.id_pros_oper and aa.recibo = RIO.recibo  ");
		stringSqlQuery.append(" where aa.id_oper = "+idOper+" and aa.recibo in( ");
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" a.numero_recibo ");
		stringSqlQuery.append(" from amortizaciones a ");
		stringSqlQuery.append(" where trunc(sysdate) >= trunc(a.fecha_fin)+1 ");
		stringSqlQuery.append(" and a.id_oper = "+idOper+" ");
		stringSqlQuery.append(" ) ");
		stringSqlQuery.append(" and (nvl(aa.comision,0) +nvl(aa.iva_comision,0)) - (nvl(RIO.comision,0) +nvl(RIO.iva_comision,0) )  > 1  ");
		stringSqlQuery.append(" group by oo.id_oper ");
		
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		
		
	}

	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}
	
	
}
