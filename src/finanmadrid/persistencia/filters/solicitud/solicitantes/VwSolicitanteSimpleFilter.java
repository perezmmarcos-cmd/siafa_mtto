package finanmadrid.persistencia.filters.solicitud.solicitantes;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.VwSolicitanteSimple;

public class VwSolicitanteSimpleFilter extends SqlFilter {
	private Long idPersona;
	private Long[] tipoSolicitante;
	
	
	public VwSolicitanteSimpleFilter(final Long idPersona){
		super();
		this.idPersona = idPersona;
	}
	
	public VwSolicitanteSimpleFilter(final Long idProsOper, final Long... tipoSolicitante){
		super();
		this.idPersona = idProsOper;
		this.tipoSolicitante = tipoSolicitante;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append("  vsf.id_pros_oper ");
		stringSqlQuery.append(", vsf.id_rol ");
		stringSqlQuery.append(", vsf.id_persona ");		
		stringSqlQuery.append(", null fecha_activacion  ");
		stringSqlQuery.append(", fis.id_puc ");
		
		stringSqlQuery.append(", fis.paterno ");
		stringSqlQuery.append(", fis.materno ");
		stringSqlQuery.append(", fis.nombre ");
		stringSqlQuery.append(", fis.rfc ");
		
		
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" from fmatf_v_solicitante_fisico vsf ");
		stringSqlQuery.append(" inner join fisicas fis on vsf.id_persona = fis.id_persona and vsf.id_rol = 1 ");
		stringSqlQuery.append(" inner join prospecto_operaciones po on vsf.id_pros_oper = po.id_pros_oper ");
		stringSqlQuery.append(" inner join(  ");
		stringSqlQuery.append(" select max(vsf.id_pros_oper) id_pros_oper, vsf.id_persona  ");
		stringSqlQuery.append(" from fmatf_v_solicitante_fisico vsf   ");
		stringSqlQuery.append(" group by vsf.id_persona  ");
		stringSqlQuery.append(" )unico_id_pros on  vsf.id_pros_oper = unico_id_pros.id_pros_oper and  vsf.id_persona = unico_id_pros.id_persona  ");
		stringSqlQuery.append("where vsf.id_persona = "+idPersona+" ");
		
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
//		if(tipoSolicitante != null ){
//			stringSqlQuery.append("and vsf.id_rol in (:tipoSolicitante) ");
//		}
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
//		if(idPersona != null ){
//			query.setParameter("persona", idPersona);
//		}
//		if(tipoSolicitante != null ){
//			 query.setParameterList("tipoSolicitante", tipoSolicitante);
//		}
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(VwSolicitanteSimple.class);
	}
	
}
