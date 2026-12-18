package finanmadrid.persistencia.filters.solicitud.documentos;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.CatDocumentos;

/**
 * 
 * @author flagunas
 *
 */

public class ConsultaDocumentosSqlFilter extends SqlFilter {
	private Long idProsOper;
	private Long idPersona;
	private Long idRol;
	
	public ConsultaDocumentosSqlFilter(){
		super();
	}
	
	public ConsultaDocumentosSqlFilter(Long idProsOper, Long idPersona, Long idRol){
		super();
		this.idProsOper = idProsOper;
		this.idPersona = idPersona;
		this.idRol = idRol;
	}
	
	@Override
	protected void addProjection(StringBuilder stringHqlQuery) {
	}
	
	@Override
	protected void addRequiredRestrictions(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("SELECT cd.tipo_persona, cd.id_documento, cd.descripcion, cd.tipo_documento ");
		stringHqlQuery.append("FROM prospecto p ");
		stringHqlQuery.append("LEFT JOIN cat_documentos cd ");
		stringHqlQuery.append("on p.id_accesorio = cd.id_documento ");
		stringHqlQuery.append("WHERE p.id_persona = :idPersona ");
		stringHqlQuery.append("AND p.id_pros_oper = :idProsOper ");
		stringHqlQuery.append("AND p.tipo_accesorio = 10 ");
		stringHqlQuery.append("AND p.id_rol = :idRol ");
		stringHqlQuery.append("ORDER BY cd.tipo_documento ");
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringHqlQuery) {
	}

	@Override
	protected void addOptionalParameters(Query query) {
		if(idProsOper != null){
			query.setParameter("idProsOper", idProsOper);
		}
		if(idPersona != null){
			query.setParameter("idPersona", idPersona);
		}
		if(idRol != null){
			query.setParameter("idRol", idRol);
		}
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(CatDocumentos.class);
	}
}
