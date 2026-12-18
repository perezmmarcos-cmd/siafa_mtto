package finanmadrid.persistencia.filters.usuarios;

import org.apache.commons.lang.StringUtils;
import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlDatosUsuarios;

/**
 * 
 * @author AMARROQUIN
 * @since 20190507
 *
 */
public class UsuarioSqlFilter extends SqlFilter {

	private Long idUsuario;
	private Long cvePerfil;
	private Long cveStatusUsuario;
	private String usuario;
	private String nombre;
	private String paterno;
	private String materno;
	
	public UsuarioSqlFilter(Long idUsuario) {
		this.idUsuario = idUsuario;
	}
	
	public UsuarioSqlFilter(Long cvePerfil, Long cveStatusUsuario, String usuario, String nombre, String paterno, String materno ) {
		this.cvePerfil = cvePerfil;
		this.cveStatusUsuario = cveStatusUsuario;
		this.usuario = usuario;
		this.nombre =nombre; 
		this.paterno = paterno; 
		this.materno = materno;
	}

	
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {

		stringSqlQuery.append("select cu.id_usuario ");
		stringSqlQuery.append(", cu.usuario ");
		stringSqlQuery.append(", dpn.id_datos_per_nivel ");
		stringSqlQuery.append(", csu.cve_status_usuario ");
		stringSqlQuery.append(", csu.descripcion status_descripcion ");
		
		stringSqlQuery.append(", dpn.nombre ");
		stringSqlQuery.append(", dpn.paterno ");
		stringSqlQuery.append(", dpn.materno ");
		stringSqlQuery.append(", cp.nombre perf_nombre ");
		stringSqlQuery.append(", cu.fecha_alta Fecha_Ultima_Modificacion "); 
		stringSqlQuery.append(", cu.usuario_alta Usuario_Ultima_Modificacion ");
		stringSqlQuery.append(", cp.cve_perfil cve_perfil ");
		stringSqlQuery.append(", bl.id_acceso_logeo cve_status_bloqueo ");
		stringSqlQuery.append(", cal.descripcion status_bloqueo ");
			
	}
	
	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append("from cat_usuarios cu ");
		stringSqlQuery.append("left join REL_USUARIO_NIVEL run on cu.id_usuario = run.id_usuario "); 
		stringSqlQuery.append("left join datos_per_niveles dpn on run.id_datos_per_nivel = dpn.id_datos_per_nivel "); 
		stringSqlQuery.append("left join REL_USUARIO_PERFILES rup on run.id_usuario = rup.id_usuario ");
		stringSqlQuery.append("left join cat_perfiles cp on rup.cve_perfil = cp.cve_perfil "); 
		stringSqlQuery.append("left join cat_status_usuario csu on cu.cve_status_usuario = csu.cve_status_usuario ");
		stringSqlQuery.append("left join Fmatf_T_Bitacora_Logeo bl on cu.id_usuario = bl.id_usuario ");
		stringSqlQuery.append("left join Fmatf_T_Cat_Acceso_Logeo cal on bl.id_acceso_logeo = cal.id_acceso_logeo ");
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
			String condicion = " where " ;
			
			if(idUsuario  != null) {
				stringSqlQuery.append(condicion + " cu.id_usuario = :idUsuario ");
				condicion = "and  " ;
			}
			
			if(cvePerfil  != null && cvePerfil >= 0L) {
				stringSqlQuery.append(condicion + " cp.cve_perfil = :cvePerfil ");
				condicion = "and  " ;
			} 
			
			if(cveStatusUsuario != null && cveStatusUsuario != 0L ){
				stringSqlQuery.append(condicion + " csu.cve_status_usuario = :cveStatusUsuario 				");
				condicion = "and  " ;
			}
			
			if(StringUtils.isNotBlank(usuario)) {
				stringSqlQuery.append(condicion + " upper(cu.usuario) like upper(:usuario)				");
				condicion = "and  " ;
			}
			
			if(StringUtils.isNotBlank(nombre)) {
				stringSqlQuery.append(condicion + " upper(dpn.nombre) like upper(:nombre)	");
				condicion = "and  " ;
			}
			
			if(StringUtils.isNotBlank(paterno)) {
				stringSqlQuery.append(condicion +" upper(dpn.paterno) like upper(:paterno)		");
				condicion = "and  " ;
			}
			
			if(StringUtils.isNotBlank(materno)) {
				stringSqlQuery.append(condicion +" upper(dpn.materno) like upper(:materno)		");
				condicion = "and  " ;
			}
		

	}

	@Override
	protected void addOptionalParameters(Query query) {
		if(idUsuario  != null) {
			query.setParameter("idUsuario", idUsuario);
		}
		if (cvePerfil != null) {
			query.setParameter("cvePerfil", cvePerfil);
		}
		
		if(cveStatusUsuario != null) {
			query.setParameter("cveStatusUsuario", cveStatusUsuario);
		}
		
		if(StringUtils.isNotBlank(usuario)) {
			query.setParameter("usuario", "%"+usuario+"%");
		}
		if(StringUtils.isNotBlank(nombre)) {	
			query.setParameter("nombre", "%"+nombre+"%");
		}
		if(StringUtils.isNotBlank(paterno)) {
			query.setParameter("paterno", "%"+paterno+"%");
		}
		
		if(StringUtils.isNotBlank(materno)) {
			query.setParameter("materno", "%"+materno+"%");
		}
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlDatosUsuarios.class);
	}



}