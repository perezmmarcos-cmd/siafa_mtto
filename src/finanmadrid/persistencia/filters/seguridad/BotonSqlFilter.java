package finanmadrid.persistencia.filters.seguridad;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;

/**
 *  Regresa una lista de todas las solicitudes asignadas a uno analista o N analistas, filtradas por  SolicitudAsignadaBean.
 *  
 * @author amarroqu
 */
public class BotonSqlFilter extends SqlFilter {

	private Long idUsuario;
	private Long cveObjeto;
	
	

	
	
	public BotonSqlFilter(Long idUsuario, Long cveObjeto) {
		super();
		this.idUsuario = idUsuario;
		this.cveObjeto = cveObjeto;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select co.cve_objeto ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from cat_objetos co ");
		stringSqlQuery.append("inner join rel_perfil_objetos rpo on co.cve_objeto = rpo.cve_objeto ");
		stringSqlQuery.append("inner join rel_usuario_perfiles rup on rpo.cve_perfil = rup.cve_perfil ");
		stringSqlQuery.append("inner join cat_usuarios cu on rup.id_usuario = cu.id_usuario ");
		stringSqlQuery.append("where cu.id_usuario = :idUsuario and co.cve_objeto = :cveObjeto ");

	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		
	}

	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("idUsuario",idUsuario);
		query.setParameter("cveObjeto",cveObjeto);
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {}

	@Override
	protected void addEntidad(SQLQuery query) {
//		query.addEntity(CatObjetos.class);
	}

}
