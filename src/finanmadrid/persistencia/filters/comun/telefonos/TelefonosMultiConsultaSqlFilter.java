package finanmadrid.persistencia.filters.comun.telefonos;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlTelefonos;

public class TelefonosMultiConsultaSqlFilter extends SqlFilter {
	private Long idProsOper;
	private String roles;
	

	public TelefonosMultiConsultaSqlFilter(Long idProsOper, String roles) {
		super();
		this.idProsOper = idProsOper;
		this.roles = roles;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select t.ID_TELEFONO ");
		stringSqlQuery.append(", t.CVE_TIPO_TELEFONO ");
		stringSqlQuery.append(", t.LADA ");
		stringSqlQuery.append(", t.TELEFONO ");
		stringSqlQuery.append(", t.EXTENSION ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from telefonos t ");		
		stringSqlQuery.append("inner join prospecto p on t.id_telefono = p.id_accesorio and p.tipo_accesorio = 2 and p.id_rol in("+roles+") ");
		stringSqlQuery.append("where p.id_pros_oper = "+idProsOper+" ");		
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {

	}
	
	@Override
	protected void addOptionalParameters(Query query) {

	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {}
	
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlTelefonos.class);		
	}

}
