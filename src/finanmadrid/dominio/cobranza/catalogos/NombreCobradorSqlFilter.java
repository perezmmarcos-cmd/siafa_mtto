package finanmadrid.dominio.cobranza.catalogos;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.CobradorNombre;

public class NombreCobradorSqlFilter extends SqlFilter {
	private long cvePerfil;
	
	public NombreCobradorSqlFilter(long cvePerfil){
		super();
		this.cvePerfil=cvePerfil;
	}
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(CobradorNombre.class);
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
		stringSqlQuery.append("select distinct(co.id_cobrador), dpn.nombre||' '||dpn.paterno||' '||dpn.materno nombre ");

	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from cat_usuarios cu ");
		stringSqlQuery.append("inner join rel_usuario_nivel run on run.id_usuario=cu.id_usuario ");
		stringSqlQuery.append("inner join datos_per_niveles dpn on  dpn.id_datos_per_nivel=run.id_datos_per_nivel ");
		stringSqlQuery.append("inner join rel_usuario_perfiles rup on rup.id_usuario=cu.id_usuario ");
		stringSqlQuery.append("inner join cat_perfiles cp on cp.cve_perfil= rup.cve_perfil ");
		stringSqlQuery.append("inner join cobradores co on co.id_usuario=cu.id_usuario ");
		stringSqlQuery.append("where cp.cve_perfil= "+this.cvePerfil);
	}
	
	/**
	 * @return the cvePerfil
	 */
	public long getCvePerfil() {
		return cvePerfil;
	}

	/**
	 * @param cvePerfil the cvePerfil to set
	 */
	public void setCvePerfil(long cvePerfil) {
		this.cvePerfil = cvePerfil;
	}

}
