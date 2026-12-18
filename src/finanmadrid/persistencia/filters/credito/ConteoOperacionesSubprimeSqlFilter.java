package finanmadrid.persistencia.filters.credito;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlConteoSubprime;

public class ConteoOperacionesSubprimeSqlFilter extends SqlFilter {

	private Long idPersona;

	public ConteoOperacionesSubprimeSqlFilter(Long idPersona) {
		this.idPersona = idPersona;
	}

	public ConteoOperacionesSubprimeSqlFilter() {
		super();
	}
	

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {


	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		
		
		stringSqlQuery.append(" SELECT ID_PERSONA, COUNT(*) AS TOTAL  ");
		stringSqlQuery.append(" FROM (  ");
		stringSqlQuery.append(" SELECT vv.ID_PERSONA  ");
		stringSqlQuery.append(" FROM operaciones o  ");
		stringSqlQuery.append(" INNER JOIN prospecto_operaciones pro ON o.id_pros_oper = pro.id_pros_oper  ");
		stringSqlQuery.append(" INNER JOIN VW_CLIENTES_PROSPECTO vv ON o.id_pros_oper = vv.id_pros_oper  ");
		stringSqlQuery.append(" INNER JOIN VW_PROS_VEHICULO_COTIZACION vw2 ON o.id_pros_oper = vw2.id_pros_oper  ");
		stringSqlQuery.append(" INNER JOIN cotizaciones co ON vw2.id_cotizacion = co.id_cotizacion  ");
		stringSqlQuery.append(" INNER JOIN CONDICIONES_TARIFA con ON co.id_condicion = con.id_condicion  ");
		stringSqlQuery.append(" INNER JOIN REL_TARIFA_VARIANTE rela ON con.cve_tarifa = rela.cve_tarifa  ");
		stringSqlQuery.append(" WHERE pro.cve_status IN (7)  ");
		stringSqlQuery.append(" AND rela.ID_VARIANTE = 4  ");
		stringSqlQuery.append(" and vv.tp = 1  ");
		stringSqlQuery.append(" and vv.ID_PERSONA = "+idPersona+"  ");
		stringSqlQuery.append(" )  ");
		stringSqlQuery.append(" GROUP BY ID_PERSONA  ");
		stringSqlQuery.append(" HAVING COUNT(*) >= 1  ");
		
		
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
		query.addEntity(SqlConteoSubprime.class);

	}
	
}
