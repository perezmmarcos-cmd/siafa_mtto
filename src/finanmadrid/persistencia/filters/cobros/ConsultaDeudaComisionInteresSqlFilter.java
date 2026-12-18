package finanmadrid.persistencia.filters.cobros;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlConsultaDeudaComisionInteres;

public class ConsultaDeudaComisionInteresSqlFilter extends SqlFilter {
	
	private Long idOper;
	private Long recibo;

	public ConsultaDeudaComisionInteresSqlFilter(Long idOper, Long recibo) {
		super();
		this.idOper = idOper;
		this.recibo = recibo;
	}

	public ConsultaDeudaComisionInteresSqlFilter() {
		super();
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {

		stringSqlQuery.append(" select    ");
		stringSqlQuery.append(" (nvl(COMI.comision,0)) - sum(nvl(RIO.comision,0)) comision_deuda   ");
		stringSqlQuery.append(" ,(nvl(COMI.iva_comision,0)) -  sum(nvl(RIO.iva_comision,0)) comision_iva_deuda   ");
		stringSqlQuery.append(" ,aa.id_oper  ");
		stringSqlQuery.append(" ,null id_pros_oper ");
		stringSqlQuery.append(" ,null id_estatus_cartera ");
		stringSqlQuery.append(" ,aa.numero_recibo recibo ");
		stringSqlQuery.append(" ,null id_det_cobro ");
		stringSqlQuery.append(" ,null id_tipo_cartera ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append(" from amortizaciones aa     ");
		stringSqlQuery.append(" left join(    ");
		stringSqlQuery.append(" select bb.recibo , bb.id_oper , bb.id_det_cobro , nvl(sum(bb.comision),0) comision   ");
		stringSqlQuery.append(" , nvl(sum(bb.iva_comision),0)  iva_comision     ");
		stringSqlQuery.append(" from fmatf_t_saldo_comision_interes bb     ");
		stringSqlQuery.append(" where bb.id_oper = :idOper and bb.recibo = :recibo   ");
		stringSqlQuery.append(" group by bb.recibo, bb.id_oper, bb.id_det_cobro    ");
		stringSqlQuery.append(" )RIO on aa.id_oper = RIO.id_oper and aa.numero_recibo = RIO.recibo   ");
		stringSqlQuery.append(" left join(    ");
		stringSqlQuery.append(" select aa.comision  ");
		stringSqlQuery.append(" ,aa.iva_comision  ");
		stringSqlQuery.append(" ,aa.id_oper  ");
		stringSqlQuery.append(" ,aa.recibo  ");
		stringSqlQuery.append(" from fmatf_t_bit_comision_interes aa     ");
		stringSqlQuery.append(" where aa.id_oper = :idOper and aa.recibo = :recibo  ");
		stringSqlQuery.append(" )COMI on aa.id_oper = COMI.id_oper and aa.numero_recibo = COMI.recibo   ");
		stringSqlQuery.append(" where aa.id_oper = :idOper and aa.numero_recibo = :recibo   ");
		stringSqlQuery.append(" group by COMI.comision  ");
		stringSqlQuery.append(" ,COMI.iva_comision  ");
		stringSqlQuery.append(" ,aa.id_oper ,aa.numero_recibo ");
		
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {

	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		if(idOper != null){
			query.setParameter("idOper",idOper);
		}
		if(recibo != null){
			query.setParameter("recibo",recibo);
		}

		
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlConsultaDeudaComisionInteres.class);		
	}

}
