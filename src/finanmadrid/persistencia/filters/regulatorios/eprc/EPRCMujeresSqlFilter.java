package finanmadrid.persistencia.filters.regulatorios.eprc;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;

/**
 * 
 * @author MCHAVEZ
 *
 */
public class EPRCMujeresSqlFilter extends SqlFilter {
	
	

	private Long idOper;

	
	

	public EPRCMujeresSqlFilter(Long idOper) {
		super();
		this.idOper = idOper;

	}

	
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" select oper.id_oper    ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" from operaciones oper  ");
		stringSqlQuery.append(" inner join prospecto_operaciones pro on pro.id_pros_oper = oper.id_pros_oper ");
		stringSqlQuery.append(" inner join prospecto pros on pros.id_pros_oper = pro.id_pros_oper and pros.id_rol = 1 ");
		stringSqlQuery.append(" and pros.status_activo = 'S' and pros.tipo_accesorio = 4 ");
		stringSqlQuery.append(" inner join fisicas fis on fis.id_persona = pros.id_persona ");
		stringSqlQuery.append(" inner join prospectos_fisicos pf on pf.id_pros_fisico = pros.id_accesorio ");		
		
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {		
		//stringSqlQuery.append(" where pf.sexo = 'F' ");
		//stringSqlQuery.append(" where SUBSTR(pf.curp,11,1) = 'M' ");
		stringSqlQuery.append(" where oper.fecha_firma >= TO_DATE('24/07/2021','dd/mm/yyyy') and pf.sexo = 'F' ");
		stringSqlQuery.append(" and (oper.id_propietario = 40 or oper.id_propietario = 1) and oper.id_oper = :idOper ");
		
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		
		query.setParameter("idOper", idOper);
		
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
	}

}

