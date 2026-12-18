package finanmadrid.persistencia.filters.apertura;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlAperturaProspecto;

public class ProspectoAperturaSqlFilter extends SqlFilter {

	private Long   idProsOper;
	private String   idRol; 
	
	public ProspectoAperturaSqlFilter() {
		
	}
	
	public ProspectoAperturaSqlFilter(Long idProsOper,String idRol) {
		this.idProsOper = idProsOper;
		this.idRol = idRol;	
	}
	
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		if(idRol.equals("2")){
			stringSqlQuery.append(" select yy.tipo_persona, null rfc, yy.id_pros_oper, yy.id_persona from prospecto yy where yy.id_rol = 2 and yy.status_activo = 'S' and yy.tipo_accesorio in(4,9) and yy.id_pros_oper = "+idProsOper+" ");
		}else if(idRol.equals("1")){
			stringSqlQuery.append(" select tp tipo_persona, rfc, id_pros_oper, id_persona from vw_clientes_prospecto where id_pros_oper = "+idProsOper+" ");
		}
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {


	}
	
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		
	}	
	

	@Override
	protected void addOptionalParameters(Query query) {
	}


	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		if(idRol.equals("2")){
			query.addEntity(SqlAperturaProspecto.class);
		}else if(idRol.equals("1")){
			query.addEntity(SqlAperturaProspecto.class);
		}
	}

	public Long getIdProsOper() {
		return idProsOper;
	}

	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}

}



