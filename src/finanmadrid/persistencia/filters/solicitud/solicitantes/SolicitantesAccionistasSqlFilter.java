package finanmadrid.persistencia.filters.solicitud.solicitantes;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.AperturaConstantes.TipoAccesorio;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlSolicitantes;

/**
 * 
 * @author amarroqu
 */
public class SolicitantesAccionistasSqlFilter extends SqlFilter {
	private Long idProsOper;
	
	public SolicitantesAccionistasSqlFilter(final Long idProsOper){
		super();
		this.idProsOper = idProsOper;
	}
	
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select p.id_persona id_persona ");
		stringSqlQuery.append(", p.tipo_persona tipo_persona ");
		stringSqlQuery.append(", f.rfc ");
		stringSqlQuery.append(", f.nombre ");
		stringSqlQuery.append(", f.paterno ");
		stringSqlQuery.append(", f.materno ");
		stringSqlQuery.append(", 'ACCIONISTA' tipo_solicitante ");
		stringSqlQuery.append(", p.id_accesorio id_accesorio ");
		stringSqlQuery.append(", null relacion_con_titular ");
		stringSqlQuery.append(", decode(pa.cargo_publico,null,'N',pa.cargo_publico) cargo_publico");
		stringSqlQuery.append(", pa.participacion_porcentaje ");
		stringSqlQuery.append(", p.status_activo estatus ");

	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {		
		stringSqlQuery.append("from prospecto p ");
		stringSqlQuery.append("inner join fmatf_t_prospectos_accionistas pa on p.id_accesorio = pa.id_pros_accionista ");
		stringSqlQuery.append("inner join fisicas f on p.id_persona = f.id_persona ");
		stringSqlQuery.append("where ");
		stringSqlQuery.append("p.tipo_persona = " + TipoPersona.FISICA.getId() + " ");
		stringSqlQuery.append("and p.tipo_accesorio = " + TipoAccesorio.ACCIONISTA.getId()+ " ");
		stringSqlQuery.append("and p.id_rol = " + Rol.ACCIONISTA.getId() + " ");
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		if(idProsOper != null ){
			stringSqlQuery.append("and p.id_pros_oper = :idProsOper ");
		}
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		if(idProsOper != null ){
			query.setParameter("idProsOper", idProsOper);
		}
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlSolicitantes.class);
	}
	
}
