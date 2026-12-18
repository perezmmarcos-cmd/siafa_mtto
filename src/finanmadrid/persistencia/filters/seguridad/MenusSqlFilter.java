package finanmadrid.persistencia.filters.seguridad;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlMenus;

/**
 *  Regresa lista de objetos tipo pantalla vinculados a la supra pantalla y usuario.
 *  
 * @author amarroqu
 */
public class MenusSqlFilter extends SqlFilter {

	private Long idUsuario;
	private Long idPantalla;
	private Long idTipoObjeto;
	
	

	public MenusSqlFilter(Long idUsuario, Long idPantalla) {
		this.idPantalla = idPantalla;
		this.idUsuario = idUsuario;
	}
	
	public MenusSqlFilter(Long idUsuario, Long idPantalla, Long idTipoObjeto) {
		super();
		this.idUsuario = idUsuario;
		this.idPantalla = idPantalla;
		this.idTipoObjeto = idTipoObjeto;
	}



	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select co.cve_objeto, pnt.cve_pantalla, co.descripcion, dash.link ,  co.cve_pantalla pantalla_ant, dash.image, dash.target ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from ( ");
			stringSqlQuery.append("select distinct(co.cve_objeto) cve_objeto ");
			stringSqlQuery.append("from cat_objetos co  ");
			stringSqlQuery.append("inner join rel_perfil_objetos rpo on co.cve_objeto = rpo.cve_objeto  ");
			stringSqlQuery.append("inner join rel_usuario_perfiles rup on rpo.cve_perfil = rup.cve_perfil  ");
			stringSqlQuery.append("where co.cve_pantalla = :idPantalla  ");
			stringSqlQuery.append("and rup.id_usuario = :idUsuario ");
			if (idTipoObjeto != null) {
				stringSqlQuery.append("and co.id_tipo_objeto = :idTipoObjeto ");
			} else {
				stringSqlQuery.append("and co.id_tipo_objeto <> 4 ");
			}
		stringSqlQuery.append(") c ");
		stringSqlQuery.append("inner join cat_objetos co on c.cve_objeto = co.cve_objeto ");
		stringSqlQuery.append("left join (  ");
			stringSqlQuery.append("select cp.cve_pantalla, cp.descripcion  ");
			stringSqlQuery.append("from cat_pantallas cp  ");
			stringSqlQuery.append("where cp.cve_pantalla_ant = :idPantalla ");
		stringSqlQuery.append(" ) pnt on co.descripcion = pnt.descripcion  ");
		stringSqlQuery.append("left join (  ");
			stringSqlQuery.append("select cod.id_dash, cod.link, cod.image, cod.target  ");
			stringSqlQuery.append("from cat_opciones_dash cod  ");
		stringSqlQuery.append(") dash on dash.id_dash = co.cve_objeto ");
		

	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		
	}

	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("idUsuario",idUsuario);
		query.setParameter("idPantalla",idPantalla);
		if (idTipoObjeto != null) {
			query.setParameter("idTipoObjeto",idTipoObjeto);
		}
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlMenus.class);
	}

}
