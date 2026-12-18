package finanmadrid.persistencia.filters.regulatorios.eprc;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.eprc.SqlEPRCConsumoClientesContratos;
import finanmadrid.persistencia.pojo.reportes.eprc.SqlEPRCm2017BaseConsumo;

/**
 * Extrae informaci�n base para el calculo de reservas preventicas EPRC
 *  
 * @author amarroqu
 *
 */
public class ConsultaClientesEPRCConsumoSqlFilter extends SqlFilter {
	
	private Long idPeriodo;
	
	public ConsultaClientesEPRCConsumoSqlFilter(Long idPeriodo) {
		super();
		this.idPeriodo = idPeriodo;
	}
	
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select vcp.id_persona, count(*) contador ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from Fmatf_t_Eprc_Consumo con  ");
		stringSqlQuery.append("inner join operaciones oo on oo.id_oper = con.id_oper  ");
		stringSqlQuery.append("left join vw_clientes_prospecto vcp on vcp.ID_PROS_OPER = oo.id_pros_oper ");

	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("where con.id_periodo = :periodo  ");
		stringSqlQuery.append("group by vcp.id_persona ");
		stringSqlQuery.append("having count (*) > 1 ");
				
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("periodo", idPeriodo);
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlEPRCConsumoClientesContratos.class);
	}


	



}
