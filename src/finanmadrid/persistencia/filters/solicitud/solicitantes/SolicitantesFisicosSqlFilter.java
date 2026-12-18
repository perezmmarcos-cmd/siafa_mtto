package finanmadrid.persistencia.filters.solicitud.solicitantes;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.VwSolicitanteFisico;

/**
 * 
 * @author amarroqu
 */
public class SolicitantesFisicosSqlFilter extends SqlFilter {
	private Long idProsOper;
	private Long[] tipoSolicitante;
	
	
	public SolicitantesFisicosSqlFilter(final Long idProsOper){
		super();
		this.idProsOper = idProsOper;
	}
	
	public SolicitantesFisicosSqlFilter(final Long idProsOper, final Long... tipoSolicitante){
		super();
		this.idProsOper = idProsOper;
		this.tipoSolicitante = tipoSolicitante;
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
		stringSqlQuery.append("where vsf.id_pros_oper = :prosOper ");			
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		if(tipoSolicitante != null ){
			stringSqlQuery.append("and vsf.id_rol in (:tipoSolicitante) ");
		}
		
		stringSqlQuery.append(" order by vsf.id_Persona asc ");
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		if(idProsOper != null ){
			query.setParameter("prosOper", idProsOper);
		}
		if(tipoSolicitante != null ){
			 query.setParameterList("tipoSolicitante", tipoSolicitante);
		}
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(VwSolicitanteFisico.class);
	}
	
}
