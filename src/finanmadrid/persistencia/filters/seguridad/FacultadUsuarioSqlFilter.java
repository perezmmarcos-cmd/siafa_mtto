package finanmadrid.persistencia.filters.seguridad;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class FacultadUsuarioSqlFilter extends SqlFilter {

	private Long idUsuario;
	private Long idFacultad;
	
	public FacultadUsuarioSqlFilter(Long idUsuario, Long idFacultad) {
		super();
		this.idUsuario = idUsuario;
		this.idFacultad = idFacultad;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select cf.id_Facultad ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from FMATF_T_REL_PERFIL_FACULTAD cf ");
		stringSqlQuery.append("left join rel_usuario_perfiles rup on cf.cve_perfil = rup.cve_perfil ");
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("where cf.id_facultad = :idFacultad ");
		stringSqlQuery.append("and rup.id_usuario = :idUsuario ");
	}

	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("idFacultad",idFacultad);
		query.setParameter("idUsuario",idUsuario);
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {}

	@Override
	protected void addEntidad(SQLQuery query) {
	}

}
