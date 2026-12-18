package finanmadrid.persistencia.filters.seguridad;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;

/**
 *  
 *  
 * @author mpm
 */
public class FacultadesSqlFilter extends SqlFilter {

	private String usuario;
	private String descripcion;
	private Long cvePerfil;
	
	public FacultadesSqlFilter(String usuario, String descripcion, Long cvePerfil) {
		super();
		this.usuario = usuario;
		this.descripcion = descripcion;
		this.cvePerfil = cvePerfil;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		if(usuario == null & cvePerfil == null)
			stringSqlQuery.append("select cu.usuario ");
		else
			stringSqlQuery.append("select rpf.cve_perfil ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from FMATF_T_CAT_FACULTAD cf ");
		stringSqlQuery.append("inner join FMATF_T_REL_PERFIL_FACULTAD rpf on cf.id_facultad = rpf.id_facultad ");
		stringSqlQuery.append("inner join rel_usuario_perfiles rup on rup.cve_perfil = rpf.cve_perfil ");
		stringSqlQuery.append("inner join cat_usuarios cu on cu.id_usuario= rup.id_usuario ");
		if(usuario==null){
			if(cvePerfil== null)
				stringSqlQuery.append("where cf.descripcion = :descripcion ");
			else
				stringSqlQuery.append("where rpf.cve_perfil = :cvePerfil and cf.descripcion = :descripcion ");
				
		}else{
			stringSqlQuery.append("where cu.usuario = :usuario and cf.descripcion = :descripcion ");	
		}
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		
	}

	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("descripcion",descripcion);
		if (usuario == null){
			if(cvePerfil != null)
				query.setParameter("cvePerfil",cvePerfil);
		}else{
			query.setParameter("usuario",usuario);	
		}
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {}

	@Override
	protected void addEntidad(SQLQuery query) {
//		query.addEntity(CatObjetos.class);
	}

}
