package finanmadrid.persistencia.filters.usuarios;

import org.fmm.parametros.IndiceParametros;
import org.fmm.parametros.ParametrosSistema;
import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlDatosUsuarios;

/**
 * Regresa los datos del usuario o usuarios consultados 
 * 
 * 
 * @author mpm 
 * @version 1.0 12/02/2014
 * 
 * 
 */
public class DatosUsuarioComercialSqlFilter extends SqlFilter {

	private 
	Long  	cvePerfil,
			cveStatusUsuario;
	String 	usuario,
			nombre,
			paterno,
			materno;
			
	public DatosUsuarioComercialSqlFilter(Long cvePerfil, Long cveStatusUsuario, String usuario, String nombre, String paterno, String materno ) {
		this.cvePerfil = cvePerfil;
		this.cveStatusUsuario = cveStatusUsuario;
		this.usuario = usuario;
		this.nombre =nombre; 
		this.paterno = paterno; 
		this.materno = materno;
	}

	
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {

		stringSqlQuery.append("select cu.id_usuario, cu.usuario, dpn.id_datos_per_nivel,csu.cve_status_usuario, ");
		stringSqlQuery.append(" dpn.nombre, dpn.paterno, dpn.materno, cp.nombre perf_nombre, csu.descripcion status_descripcion "); 
		stringSqlQuery.append(", null Fecha_Ultima_Modificacion "); 
		stringSqlQuery.append(", null Usuario_Ultima_Modificacion ");
		stringSqlQuery.append(", null cve_perfil ");
		stringSqlQuery.append(", null cve_status_bloqueo ");
		stringSqlQuery.append(", null status_bloqueo ");	
	}
	
	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from datos_per_niveles dpn ");
		stringSqlQuery.append("inner join REL_USUARIO_NIVEL run on dpn.id_datos_per_nivel=run.id_datos_per_nivel "); 
		stringSqlQuery.append("inner join cat_usuarios cu on run.id_usuario = cu.id_usuario "); 
		stringSqlQuery.append("inner join REL_USUARIO_PERFILES rup on run.id_usuario = rup.id_usuario ");
		stringSqlQuery.append("inner join cat_perfiles cp on rup.cve_perfil = cp.cve_perfil "); 
		stringSqlQuery.append("inner join cat_status_usuario csu on cu.cve_status_usuario = csu.cve_status_usuario ");
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		boolean existeCondicion = false;
		
		if (cvePerfil != null || cveStatusUsuario != null || usuario != null ||	nombre != null || paterno != null || materno != null) {
			
			String condicion = " where " ;
			
			if(cvePerfil  != null && cvePerfil >= 0L) {
				existeCondicion = true;
				stringSqlQuery.append(condicion + " cp.cve_perfil = :cvePerfil ");
			} else {
				existeCondicion = true;
				stringSqlQuery.append(condicion + " cp.cve_perfil in( " + 
				ParametrosSistema.obtenerValor(IndiceParametros.PERFIL_AGENTE) + ", "+
				ParametrosSistema.obtenerValor(IndiceParametros.PERFIL_ASESOR_FMM) + ", "+
				ParametrosSistema.obtenerValor(IndiceParametros.PERFIL_ASESOR_EXT) + ", "+
				ParametrosSistema.obtenerValor(IndiceParametros.PERFIL_COORD_COMERCIAL) + ", "+
				ParametrosSistema.obtenerValor(IndiceParametros.PERFIL_DIRECTOR_COMERCIAL) + ", "+
				ParametrosSistema.obtenerValor(IndiceParametros.PERFIL_PRESCRIPTOR) + ", "+
				ParametrosSistema.obtenerValor(IndiceParametros.PERFIL_SUBAGENTE) +","+
				ParametrosSistema.obtenerValor(IndiceParametros.PERFIL_COTIZADOR) +","+
				ParametrosSistema.obtenerValor(IndiceParametros.PERFIL_TECNICOC) +  ") "
						);
			}
			if(cveStatusUsuario != null && cveStatusUsuario != 0L ){
				if(existeCondicion) {
					condicion = " and ";
				}
				existeCondicion = true;
				stringSqlQuery.append(condicion + " csu.cve_status_usuario = :cveStatusUsuario 				");
			}
			if(usuario != null ) {
				if(existeCondicion) {
					condicion = " and ";
				}
				existeCondicion = true;
				stringSqlQuery.append(condicion + " upper(cu.usuario) like upper(:usuario)				");
			}
			
			if(nombre != null ) {
				if(existeCondicion) {
					condicion = " and ";
				}
				existeCondicion = true;
				stringSqlQuery.append(condicion + " upper(dpn.nombre) like upper(:nombre)	");
			}
			
			if(paterno != null ) {
				if(existeCondicion) {
					condicion = " and ";
				}
				existeCondicion = true;
				stringSqlQuery.append(condicion +" upper(dpn.paterno) like upper(:paterno)		");
			}
			
			if(materno != null) {
				if(existeCondicion) {
					condicion = " and ";
				}
				existeCondicion = true;
				stringSqlQuery.append(condicion +" upper(dpn.materno) like upper(:materno)		");
			}
		} else {//al menos consulta por perfil
			
			stringSqlQuery.append(" where  cp.cve_perfil in( "+					  
					ParametrosSistema.obtenerValor(IndiceParametros.PERFIL_ASESOR_FMM) + ", "+
					ParametrosSistema.obtenerValor(IndiceParametros.PERFIL_COORD_COMERCIAL) + ", "+
					ParametrosSistema.obtenerValor(IndiceParametros.PERFIL_DIRECTOR_COMERCIAL) + ", "+
					ParametrosSistema.obtenerValor(IndiceParametros.PERFIL_PRESCRIPTOR) + ", "+
					ParametrosSistema.obtenerValor(IndiceParametros.PERFIL_SUBAGENTE) +","+
					ParametrosSistema.obtenerValor(IndiceParametros.PERFIL_COTIZADOR) +","+
					ParametrosSistema.obtenerValor(IndiceParametros.PERFIL_TECNICOC) +  ") "		  
			);
		}

	}

	@Override
	protected void addOptionalParameters(Query query) {
		if (cvePerfil!= null)
			query.setParameter("cvePerfil", cvePerfil);
		if(cveStatusUsuario!= null)
			query.setParameter("cveStatusUsuario", cveStatusUsuario);
		if(usuario != null)
			query.setParameter("usuario", "%"+usuario+"%");
		if(nombre!=null)
			query.setParameter("nombre", "%"+nombre+"%");
		if(paterno!=null)
			query.setParameter("paterno", "%"+paterno+"%");
		if(materno!=null)
			query.setParameter("materno", "%"+materno+"%");
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlDatosUsuarios.class);
	}



}