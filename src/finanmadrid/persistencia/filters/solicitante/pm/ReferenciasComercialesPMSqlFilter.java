package finanmadrid.persistencia.filters.solicitante.pm;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlRefComerciales;


public class ReferenciasComercialesPMSqlFilter extends SqlFilter {
	private Long idProsOper;
	
	public ReferenciasComercialesPMSqlFilter(){
		super();
	}
	
	public ReferenciasComercialesPMSqlFilter(Long idProsOper){
		super();
		this.idProsOper = idProsOper;
	}
	
	@Override
	protected void addProjection(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("select cd.id_pros_oper as ID_PROS_OPER, ");
		stringHqlQuery.append("cd.id_persona as ID_PERSONA, ");
        stringHqlQuery.append("d.id_domicilio as ID_DOMICILIO, ");
        stringHqlQuery.append("t.id_telefono as ID_TELEFONO, ");
        stringHqlQuery.append("rc.id_ref_comercial as ID_REF_COMERCIAL, ");
        stringHqlQuery.append("xcp.id_cp as ID_CP ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("from ( ");
			stringHqlQuery.append("select p.id_pros_oper, p.id_persona, ");
			stringHqlQuery.append("max(decode(p.tipo_accesorio, 1, p.id_accesorio, null)) domicilio, ");
			stringHqlQuery.append("max(decode(p.tipo_accesorio, 2, p.id_accesorio, null)) telefono ");
			stringHqlQuery.append("from prospecto p ");
			stringHqlQuery.append("inner join ( ");
				stringHqlQuery.append("select p.id_accesorio ");
				stringHqlQuery.append("from prospecto p ");
				stringHqlQuery.append("where p.TIPO_ACCESORIO = 20 ");
				stringHqlQuery.append("and p.ID_ROL = 1 ");
				stringHqlQuery.append("and status_activo = 'S' ");
				stringHqlQuery.append("and p.id_pros_oper = :prosOper ");
			stringHqlQuery.append(") c on c.id_accesorio = p.id_persona ");
			stringHqlQuery.append("where p.id_pros_oper = :prosOper ");
			stringHqlQuery.append("and p.tipo_accesorio in (1, 2) ");
			stringHqlQuery.append("group by p.id_pros_oper, p.id_persona ");
		stringHqlQuery.append(") cd ");
		stringHqlQuery.append("left join domicilios d on d.id_domicilio = cd.domicilio ");
		stringHqlQuery.append("left join telefonos t on t.id_telefono = cd.telefono ");
		stringHqlQuery.append("left join ref_comerciales rc on rc.id_ref_comercial = cd.id_persona ");
		stringHqlQuery.append("left join cp xcp on xcp.cp = d.cp and xcp.id_cp = d.colonia ");
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringHqlQuery) {
		
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		if (idProsOper != null) {
			query.setParameter("prosOper", idProsOper);
		}
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
			
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlRefComerciales.class);
	}
	
}
