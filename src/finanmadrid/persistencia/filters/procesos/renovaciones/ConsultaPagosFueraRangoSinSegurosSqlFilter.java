package finanmadrid.persistencia.filters.procesos.renovaciones;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlFueraRangoMontosSinSeguros;

public class ConsultaPagosFueraRangoSinSegurosSqlFilter extends SqlFilter {
	
	private Long idOper;
	private Long idNiveladaRangos;
	
	
	public ConsultaPagosFueraRangoSinSegurosSqlFilter() {
		super();
	}

	public ConsultaPagosFueraRangoSinSegurosSqlFilter(Long idOper, Long idNiveladaRangos) {
		super();
		this.idOper = idOper;
		this.idNiveladaRangos = idNiveladaRangos;
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlFueraRangoMontosSinSeguros.class);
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
		
		stringSqlQuery.append("	select   ");
		stringSqlQuery.append("	a.id_oper  ");
		stringSqlQuery.append("	,a.fecha_inicio  ");
		stringSqlQuery.append("	,a.fecha_fin  ");
		stringSqlQuery.append("	,rangos.fecha_inicial_rango_arranque  ");
		stringSqlQuery.append("	,rangos.fecha_inicial_rango_termino  ");
		stringSqlQuery.append("	,cobrado.numero_recibo  ");
		stringSqlQuery.append("	,cobrado.pagado_sin_seguros  ");
		stringSqlQuery.append("	,rangos.id_nivelada_rangos  ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("	from amortizaciones a  ");
		
		stringSqlQuery.append("	inner join(  ");
		stringSqlQuery.append("	select   ");
		stringSqlQuery.append("	ra.id_oper  ");
		stringSqlQuery.append("	,ra.fecha_inicial_rango_arranque  ");
		stringSqlQuery.append("	,ra.fecha_inicial_rango_termino  ");
		stringSqlQuery.append("	,ra.id_nivelada_rangos  ");
		stringSqlQuery.append("	from fmatf_t_nivelada_rangos_coberturas ra  ");
		stringSqlQuery.append("	where ra.id_nivelada_rangos = "+getIdNiveladaRangos()+"  ");
		stringSqlQuery.append("	)rangos on a.id_oper = rangos.id_oper  ");
		
		stringSqlQuery.append("	inner join(  ");
		stringSqlQuery.append("	select   ");
		stringSqlQuery.append("	deta.id_oper  ");
		stringSqlQuery.append("	,deta.numero_recibo  ");
		stringSqlQuery.append("	,sum(nvl(deta.capital,0.0)) + sum(nvl(deta.interes,0.0)) + sum(nvl(deta.iva,0.0)) pagado_sin_seguros  ");
		stringSqlQuery.append("	from FMATF_T_COBRO_AMORTIZA_DETALLE deta  ");
		stringSqlQuery.append("	where   deta.id_accesorio not in(2,3)  ");
		stringSqlQuery.append("	group by deta.id_oper ,deta.numero_recibo  ");
		stringSqlQuery.append("	)cobrado on a.id_oper = cobrado.id_oper and a.numero_recibo = cobrado.numero_recibo  ");
		
		stringSqlQuery.append("	where a.id_oper = "+getIdOper()+" ");
		stringSqlQuery.append("	and a.fecha_inicio >= rangos.fecha_inicial_rango_arranque  ");
		stringSqlQuery.append("	and a.interes > 0.0 and a.iva > 0.0   ");
		stringSqlQuery.append("	order by a.numero_recibo asc ");

	}

	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	public Long getIdNiveladaRangos() {
		return idNiveladaRangos;
	}

	public void setIdNiveladaRangos(Long idNiveladaRangos) {
		this.idNiveladaRangos = idNiveladaRangos;
	}
		
}
