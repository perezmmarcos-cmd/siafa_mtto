package finanmadrid.persistencia.filters.solicitud.solicitantes;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.AperturaConstantes.TipoAccesorio;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlSolicitantes;

/**
 * 
 * @author amarroqu
 */
public class SolicitantesSqlFilter extends SqlFilter {
	private Long idProsOper;
	private Rol tipoSolicitante;
	private boolean statusTodos;
	
	public SolicitantesSqlFilter(final Long idProsOper){
		super();
		this.idProsOper = idProsOper;
		this.statusTodos = false;
	}
	
	public SolicitantesSqlFilter(final Long idProsOper, final Rol tipoSolicitante){
		super();
		this.idProsOper = idProsOper;
		this.tipoSolicitante = tipoSolicitante;
		this.statusTodos = false;
	}
	public SolicitantesSqlFilter(final Long idProsOper, boolean statusTodos ){
		super();
		this.idProsOper = idProsOper;
		this.statusTodos = statusTodos;
	}
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select p.id_persona id_persona ");
		stringSqlQuery.append(", p.tipo_persona tipo_persona ");
		stringSqlQuery.append(", decode(p.tipo_persona,1,f.rfc,m.rfc) rfc");
		stringSqlQuery.append(", decode(p.tipo_persona,2,m.razon_social,f.nombre) nombre ");
		stringSqlQuery.append(", decode(p.tipo_persona,2, null, f.paterno) paterno, decode(p.tipo_persona,2, null, f.materno) materno ");
		stringSqlQuery.append(", decode(p.id_rol,1,'TITULAR', decode(p.id_rol,2,'AVAL',decode(p.id_rol,11,'ACCIONISTA','DESCONOCIDO'))) tipo_solicitante ");
		stringSqlQuery.append(", p.id_accesorio id_accesorio ");
		stringSqlQuery.append(", rpa.refPersonal relacion_con_titular ");
		stringSqlQuery.append(", decode(p.id_rol,11,ftpa.cargo_publico,decode(p.tipo_persona,1,pf.cargo_publico,null)) cargo_publico ");
		stringSqlQuery.append(", null participacion_porcentaje ");
		stringSqlQuery.append(", p.status_activo estatus ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from prospecto p ");
		stringSqlQuery.append("left outer join ( ");
			stringSqlQuery.append("select p.id_persona, cp.descripcion refPersonal ");
			stringSqlQuery.append("FROM Prospecto_operaciones po ");
			stringSqlQuery.append("left outer join prospecto p on po.id_pros_oper = p.id_pros_oper ");
			stringSqlQuery.append("left outer join ref_personales rf on p.id_accesorio = rf.id_ref_personales ");
			stringSqlQuery.append("left outer join cat_parentescos cp on rf.cve_parentesco = cp.cve_parentesco ");
			stringSqlQuery.append("where po.id_pros_oper = :prosOper ");
				stringSqlQuery.append("and p.tipo_accesorio in (" + TipoAccesorio.REFERENCIA_PERSONAL.getId() + ") ");
				stringSqlQuery.append("and p.id_rol in (" + Rol.AVAL.getId() + ") ");
		stringSqlQuery.append(") rpa on p.id_persona = rpa.id_persona ");
		stringSqlQuery.append("left outer join fisicas f on p.id_persona = f.id_persona "); 
		stringSqlQuery.append("left outer join morales m on p.id_persona = m.id_persona ");
		stringSqlQuery.append("left outer join prospectos_fisicos pf on p.id_accesorio = pf.id_pros_fisico ");
		stringSqlQuery.append("left outer join fmatf_t_prospectos_accionistas ftpa on p.id_accesorio = ftpa.id_pros_accionista ");
		stringSqlQuery.append("where p.id_pros_oper = :prosOper ");		
			stringSqlQuery.append("and p.id_rol in ("+ Rol.TITULAR.getId()+","+ Rol.AVAL.getId()+ ") ");
			if(this.statusTodos == false)
				stringSqlQuery.append("and p.status_activo = '" + SiafaConstantes.ACTIVO + "' ");
			stringSqlQuery.append("and p.tipo_accesorio in ("+ TipoAccesorio.PROSPECTO_FISICO.getId()+","+ TipoAccesorio.PROSPECTOS_MORALES.getId()+") ");
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		if(tipoSolicitante != null ){
			stringSqlQuery.append("and p.id_rol = :tipoSolicitante ");
		}

	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		if(idProsOper != null ){
			query.setParameter("prosOper", idProsOper);
		}
		if(tipoSolicitante != null ){
			query.setParameter("tipoSolicitante", tipoSolicitante.getIdLong());
		}
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlSolicitantes.class);
	}
	
}
