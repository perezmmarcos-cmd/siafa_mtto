package finanmadrid.persistencia.filters.operaciones.criteriosConsulta;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlUsuarioNavegaCriteriosConsulta;

public class UsuarioNavegaCriteriosConsultaSqlFilter extends SqlFilter {
	private String usuario;
	private String perfiles;
	
	public UsuarioNavegaCriteriosConsultaSqlFilter(String usuario,String perfiles) {
		this.usuario = usuario;
		this.perfiles = perfiles;
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlUsuarioNavegaCriteriosConsulta.class);
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
	}

	@Override
	protected void addOptionalParameters(Query query) {
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("	select  ");
		stringSqlQuery.append("	  NOMBRE ");
		stringSqlQuery.append("	, PATERNO ");
		stringSqlQuery.append("	, MATERNO ");
		stringSqlQuery.append("	, CANAL ");
		stringSqlQuery.append("	, E_MAIL ");
		stringSqlQuery.append("	, TARIFAS ");
		stringSqlQuery.append("	, RFC ");
		stringSqlQuery.append("	, ID_GRUPO ");
		stringSqlQuery.append("	, CVE_MARCA  ");
		stringSqlQuery.append("	, ID_DATOS_PER_NIVEL ");
		stringSqlQuery.append("	, CABECERA ");
		stringSqlQuery.append("	, ID_PAIS ");
		stringSqlQuery.append("	, ID_COMPANIA ");
		stringSqlQuery.append("	, case when min(ID_NIVEL_1) = 0 then null else min(ID_NIVEL_1) end ID_NIVEL_1 ");
		stringSqlQuery.append("	, case when min(ID_NIVEL_2) = 0 then null else min(ID_NIVEL_2) end ID_NIVEL_2, case when min(ID_NIVEL_3) = 0 then null else min(ID_NIVEL_3) end ID_NIVEL_3 ");
		stringSqlQuery.append("	, case when min(ID_NIVEL_4) = 0 then null else min(ID_NIVEL_4) end ID_NIVEL_4 ");
		stringSqlQuery.append("	, case when min(ID_NIVEL_5) = 0 then null else min(ID_NIVEL_5) end ID_NIVEL_5  ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("	from  ");
		stringSqlQuery.append("	(  ");
		stringSqlQuery.append("	select  ");
		stringSqlQuery.append("	  dpn.NOMBRE ");
		stringSqlQuery.append("	, dpn.PATERNO ");
		stringSqlQuery.append("	, dpn.MATERNO ");
		stringSqlQuery.append("	, dpn.CANAL ");
		stringSqlQuery.append("	, dpn.E_MAIL ");
		stringSqlQuery.append("	, dpn.TARIFAS ");
		stringSqlQuery.append("	, dpn.RFC ");
		stringSqlQuery.append("	, dpn.ID_GRUPO ");
		stringSqlQuery.append("	, dpn.CVE_MARCA ");
		stringSqlQuery.append("	, dpn.ID_DATOS_PER_NIVEL ");
		stringSqlQuery.append("	, dpn.CABECERA ");
		stringSqlQuery.append("	, dpn.ID_PAIS ");
		stringSqlQuery.append("	, dpn.ID_COMPANIA ");
		stringSqlQuery.append("	, case when rup.cve_perfil in ("+getPerfiles()+") then 0 else nvl(dpn.ID_NIVEL_1,0) end ID_NIVEL_1 ");
		stringSqlQuery.append("	, case when rup.cve_perfil in ("+getPerfiles()+") then 0 else nvl(dpn.ID_NIVEL_2,0) end ID_NIVEL_2 ");
		stringSqlQuery.append("	, case when rup.cve_perfil in ("+getPerfiles()+") then 0 else nvl(dpn.ID_NIVEL_3,0) end ID_NIVEL_3 ");
		stringSqlQuery.append("	, case when rup.cve_perfil in ("+getPerfiles()+") then 0 else nvl(dpn.ID_NIVEL_4,0) end ID_NIVEL_4 ");
		stringSqlQuery.append("	, case when rup.cve_perfil in ("+getPerfiles()+") then 0 else nvl(dpn.ID_NIVEL_5,0) end ID_NIVEL_5  ");
		stringSqlQuery.append("	from cat_usuarios cu inner join rel_usuario_perfiles rup on cu.id_usuario = rup.id_usuario  ");
		stringSqlQuery.append("	inner join rel_usuario_nivel run on cu.id_usuario = run.id_usuario  ");
		stringSqlQuery.append("	inner join datos_per_niveles dpn on dpn.id_datos_per_nivel = run.id_datos_per_nivel  ");
		stringSqlQuery.append("	where cu.usuario = '"+getUsuario()+"' ");
		stringSqlQuery.append("	)  ");
		stringSqlQuery.append("	group by NOMBRE, PATERNO, MATERNO, CANAL, E_MAIL, TARIFAS, RFC, ID_GRUPO, CVE_MARCA, ID_DATOS_PER_NIVEL, CABECERA, ID_PAIS, ID_COMPANIA ");
	}

	public String getUsuario() {
		return usuario;
	}

	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}

	public String getPerfiles() {
		return perfiles;
	}

	public void setPerfiles(String perfiles) {
		this.perfiles = perfiles;
	}
	
	
}
