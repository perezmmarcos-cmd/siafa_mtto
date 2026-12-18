package finanmadrid.persistencia.filters.cobranza;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.FmatfTimpagoMoraCalculado;

public class ConsultaImpagoMoraCalculadoMaximoReciboSqlFilter extends SqlFilter {
	private Long idOper;
	private Long numeroRecibo;
		
	
	
	public Long getNumeroRecibo() {
		return numeroRecibo;
	}

	public void setNumeroRecibo(Long numeroRecibo) {
		this.numeroRecibo = numeroRecibo;
	}

	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	
	
	public ConsultaImpagoMoraCalculadoMaximoReciboSqlFilter(Long idOper,
			Long numeroRecibo) {
		super();
		this.idOper = idOper;
		this.numeroRecibo = numeroRecibo;
	}

	public ConsultaImpagoMoraCalculadoMaximoReciboSqlFilter() {
	
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(FmatfTimpagoMoraCalculado.class);
		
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
		
		stringSqlQuery.append("	select  ");
		stringSqlQuery.append("	zzz.ID_IMPAGO_MORA_CALCULADO ");
		stringSqlQuery.append("	,zzz.id_oper ");
		stringSqlQuery.append("	,zzz.monto_calculado ");
		stringSqlQuery.append("	,zzz.importe ");
		stringSqlQuery.append("	,zzz.iva ");
		stringSqlQuery.append("	,zzz.numero_recibo ");
		stringSqlQuery.append("	,zzz.id_usuario ");
		stringSqlQuery.append("	,zzz.fecha ");
		stringSqlQuery.append("	,zzz.pendiente ");
		stringSqlQuery.append("	,zzz.dias_calculo ");
		stringSqlQuery.append("	,zzz.fecha_inicio_calculo ");
		stringSqlQuery.append("	,zzz.FECHA_FIN_CALCULO ");
		
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {


		stringSqlQuery.append("	from fmatf_t_impago_mora_calculado zzz ");
		stringSqlQuery.append("	inner join ( ");
		stringSqlQuery.append("	select   ");
		stringSqlQuery.append("	max(ooo.ID_IMPAGO_MORA_CALCULADO) ID_IMPAGO_MORA_CALCULADO ");
		stringSqlQuery.append("	,ooo.id_oper ");
		stringSqlQuery.append("	,ooo.NUMERO_RECIBO ");
		stringSqlQuery.append("	from fmatf_t_impago_mora_calculado ooo ");
		stringSqlQuery.append("	group by ooo.id_oper ");
		stringSqlQuery.append("	,ooo.NUMERO_RECIBO ");
		stringSqlQuery.append("	)CRUZA on zzz.id_oper = CRUZA.id_oper and zzz.numero_recibo = CRUZA.numero_recibo and zzz.ID_IMPAGO_MORA_CALCULADO = CRUZA.ID_IMPAGO_MORA_CALCULADO ");
		stringSqlQuery.append("	where zzz.id_oper = "+getIdOper()+"  and zzz.numero_recibo = "+getNumeroRecibo()+" ");
		stringSqlQuery.append("	order by zzz.numero_recibo asc ");
		
		
	}

	
}
