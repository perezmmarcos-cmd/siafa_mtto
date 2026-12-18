package finanmadrid.persistencia.filters.solicitud.solicitantes;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.VwSolicitanteFisico;

public class SolicitantesBuroSqlFilter extends SqlFilter {
	private Long idProsOper;
	private Long idPersona;
	
	
	public SolicitantesBuroSqlFilter(final Long idPersona){
		super();
		this.idPersona = idPersona;
	}
	
	public SolicitantesBuroSqlFilter(final Long idProsOper, final Long idPersona){
		super();
		this.idProsOper = idProsOper;
		this.idPersona = idPersona;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select vsf.id_pros_oper id_pros_oper ");
		stringSqlQuery.append(", vsf.id_rol id_rol ");
		stringSqlQuery.append(", vsf.id_persona id_persona ");		
		stringSqlQuery.append(", vsf.id_pros_fisico id_pros_fisico ");
		stringSqlQuery.append(", vsf.id_ief id_ief ");
		stringSqlQuery.append(", vsf.id_domicilio id_domicilio ");		
		stringSqlQuery.append(", vsf.id_empleo id_empleo ");
		stringSqlQuery.append(", vsf.id_empleo_ant id_empleo_ant ");
		stringSqlQuery.append(", vsf.id_relacion_con_titular id_relacion_con_titular ");
		stringSqlQuery.append(", vsf.id_autenticacion id_autenticacion ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from fmatf_v_solicitante_fisico vsf ");
		stringSqlQuery.append("where vsf.id_persona = :idPersona ");			
		stringSqlQuery.append("and vsf.id_autenticacion is not null ");
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		if(idProsOper != null ){
			stringSqlQuery.append("and vsf.id_pros_oper in (:idProsOper) ");
		}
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
		query.addEntity(VwSolicitanteFisico.class);
	}
	
}
