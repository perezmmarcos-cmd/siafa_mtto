package finanmadrid.persistencia.filters.solicitud.solicitantes;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SQLSolicitanteFisicoBuro;
//import finanmadrid.persistencia.pojo.VwSolicitanteFisico;

public class SolicitantesBuroHistSqlFilter extends SqlFilter {
	private Long idProsOper;
	private Long idPersona;
	
	
	public SolicitantesBuroHistSqlFilter(final Long idPersona){
		super();
		this.idPersona = idPersona;
	}
	
	public SolicitantesBuroHistSqlFilter(final Long idProsOper, final Long idPersona){
		super();
		this.idProsOper = idProsOper;
		this.idPersona = idPersona;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append(" select pr.id_pros_oper, ");
		stringSqlQuery.append(" pr.id_rol, ");
		stringSqlQuery.append(" pr.id_persona, ");
		stringSqlQuery.append(" pr.id_accesorio id_autenticacion, ");
		stringSqlQuery.append(" pr.status_activo ");

	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" from prospecto pr ");
		stringSqlQuery.append(" where pr.id_persona in ( ");
		stringSqlQuery.append("       select pr2.id_persona ");
		stringSqlQuery.append("       from prospecto pr2 ");
		stringSqlQuery.append("       where pr2.tipo_accesorio in (4) ");
		//stringSqlQuery.append("       and pr2.status_activo = 'S' ");//--parametro
		stringSqlQuery.append("       and pr2.tipo_persona = 1 ");//--parametro
		stringSqlQuery.append("       and pr2.id_rol  in (1,2)");//parametro 
		stringSqlQuery.append("       and pr2.id_pros_oper = pr.id_pros_oper ");
		stringSqlQuery.append("       ) ");
		stringSqlQuery.append(" and pr.id_rol in (1,2) ");
		stringSqlQuery.append(" and pr.tipo_accesorio = 11 ");
		stringSqlQuery.append(" and pr.id_persona = :idPersona ");

	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		if(idProsOper != null ){
			stringSqlQuery.append(" and pr.id_pros_oper in (:idProsOper) ");
		}
		stringSqlQuery.append(" order by pr.id_accesorio desc ");
//		System.out.println("Query buros anteriores" + stringSqlQuery);
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		if(idPersona != null ){
			query.setParameter("idPersona", idPersona);
		}
		if(idProsOper != null ){
			query.setParameter("idProsOper", idProsOper);
		}
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SQLSolicitanteFisicoBuro.class);
	}
	
}
