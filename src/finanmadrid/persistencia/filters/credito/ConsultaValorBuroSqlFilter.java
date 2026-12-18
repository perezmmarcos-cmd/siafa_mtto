package finanmadrid.persistencia.filters.credito;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlConsultaValor;

public class ConsultaValorBuroSqlFilter extends SqlFilter {
	private Long idProsOper;
	private String conSinAtorganteValido;
	private String rol;
	
	


	public ConsultaValorBuroSqlFilter(Long idProsOper,
			String conSinAtorganteValido, String rol) {
		super();
		this.idProsOper = idProsOper;
		this.conSinAtorganteValido = conSinAtorganteValido;
		this.rol = rol;
	}


	public ConsultaValorBuroSqlFilter() {
		super();
	}
	

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" select    ");
		stringSqlQuery.append(" vw.id_pros_oper   ");
		stringSqlQuery.append(" ,vw.valor mop_actual  ");
		stringSqlQuery.append(" ,DATO_INVA.otorgante ");
		stringSqlQuery.append(" ,rownum identificador ");
		stringSqlQuery.append(" ,null tipo_credito ");
		stringSqlQuery.append(" ,null udi ");
		stringSqlQuery.append(" ,null id_persona ");
		
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		if("FULL".equals(conSinAtorganteValido)){
			stringSqlQuery.append(" from VALOR_DATO_BURO vw   ");
			stringSqlQuery.append(" inner join( ");
			stringSqlQuery.append(" select    ");
			stringSqlQuery.append(" vw.id_pros_oper   ");
			stringSqlQuery.append(" ,vw.id_credito ");
			stringSqlQuery.append(" ,vw.valor otorgante ");
			stringSqlQuery.append(" from VALOR_DATO_BURO vw   ");
			stringSqlQuery.append(" where vw.valor is not null and vw.id_rol = "+rol+" and cve_dato_buro = 'I' ");
			stringSqlQuery.append(" and (vw.valor != 'SERVICIOS' and vw.valor != 'COMUNICACIONES' and vw.valor != 'GUBERNAMENTALES') ");
			stringSqlQuery.append(" )DATO_INVA on vw.id_pros_oper = DATO_INVA.id_pros_oper and vw.id_credito = DATO_INVA.id_credito ");
			stringSqlQuery.append(" where vw.cve_dato_buro = 'B' and vw.valor is not null  ");
			stringSqlQuery.append(" and vw.id_rol = "+rol+" ");
			stringSqlQuery.append(" and vw.id_pros_oper = "+idProsOper+"  order by vw.valor desc  ");
		}else if("EMPTY".equals(conSinAtorganteValido)){
			stringSqlQuery.append(" from VALOR_DATO_BURO vw   ");
			stringSqlQuery.append(" inner join( ");
			stringSqlQuery.append(" select    ");
			stringSqlQuery.append(" vw.id_pros_oper   ");
			stringSqlQuery.append(" ,vw.id_credito ");
			stringSqlQuery.append(" ,vw.valor otorgante ");
			stringSqlQuery.append(" from VALOR_DATO_BURO vw   ");
			stringSqlQuery.append(" where vw.valor is not null and vw.id_rol = "+rol+" and cve_dato_buro = 'I' ");
			//stringSqlQuery.append(" and (vw.valor != 'SERVICIOS' and vw.valor != 'COMUNICACIONES' and vw.valor != 'GUBERNAMENTALES') ");
			stringSqlQuery.append(" )DATO_INVA on vw.id_pros_oper = DATO_INVA.id_pros_oper and vw.id_credito = DATO_INVA.id_credito ");
			stringSqlQuery.append(" where vw.cve_dato_buro = 'B' and vw.valor is not null  ");
			stringSqlQuery.append(" and vw.id_rol = "+rol+" ");
			stringSqlQuery.append(" and vw.id_pros_oper = "+idProsOper+" order by vw.valor desc  ");
		}
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		
	}

	
	@Override
	protected void addOptionalParameters(Query query) {
		
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {

	}

	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlConsultaValor.class);

	}
	
}
