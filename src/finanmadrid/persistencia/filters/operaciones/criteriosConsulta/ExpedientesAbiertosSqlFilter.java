package finanmadrid.persistencia.filters.operaciones.criteriosConsulta;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlExpedientesAbiertos;

public class ExpedientesAbiertosSqlFilter extends SqlFilter  {
	private String cadenaOperaciones;
	
	
	public ExpedientesAbiertosSqlFilter(String cadenaOperaciones) {
		this.cadenaOperaciones = cadenaOperaciones;
	}

	
	public ExpedientesAbiertosSqlFilter() {
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		
		if(cadenaOperaciones == null){
			stringSqlQuery.append(" select  ");
			stringSqlQuery.append("  oo.id_oper ");
			stringSqlQuery.append(" ,oo.numero_contrato "); 
			stringSqlQuery.append(" ,nvl(vw.nombre,'')||' '||nvl(vw.paterno,'')||' '||nvl(vw.materno,'') nombre_cliente ");
			stringSqlQuery.append(" ,cats.descripcion estatus ");						
		}
	
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		
		
		if(cadenaOperaciones == null){

			stringSqlQuery.append(" from operaciones oo ");
			stringSqlQuery.append(" inner join prospecto_operaciones pro on oo.id_pros_oper = pro.id_pros_oper ");
			stringSqlQuery.append(" inner join cat_status_operacion cats on pro.cve_status = cats.cve_status ");
			stringSqlQuery.append(" inner join vw_clientes_prospecto vw on oo.id_pros_oper = vw.ID_PROS_OPER ");
			stringSqlQuery.append(" where pro.cve_status = 7 and oo.id_control_expedientes = 2 ");

		}
		
		
		if(cadenaOperaciones != null){
			stringSqlQuery.append(" update operaciones set id_control_expedientes = 1 where id_oper in("+cadenaOperaciones+") ");
		}
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		
		
	}

	@Override
	protected void addOptionalParameters(Query query) {
		
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlExpedientesAbiertos.class);
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}


	public String getCadenaOperaciones() {
		return cadenaOperaciones;
	}


	public void setCadenaOperaciones(String cadenaOperaciones) {
		this.cadenaOperaciones = cadenaOperaciones;
	}
	

	
}
