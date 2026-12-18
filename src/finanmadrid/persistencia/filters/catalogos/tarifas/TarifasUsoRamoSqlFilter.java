package finanmadrid.persistencia.filters.catalogos.tarifas;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.tarifas.SqlTarifasRamoUso;

/**
 * 
 * @author MCHAVEZ
 * @since 20190703
 */
public final class TarifasUsoRamoSqlFilter extends SqlFilter {
	
	private Long cveTarifa;
	
	public TarifasUsoRamoSqlFilter (final Long cveTarifa){
		super();
		this.cveTarifa = cveTarifa;
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.HqlFilter#addProjection(java.lang.StringBuilder)
	 */
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		 stringSqlQuery.append("select  ");
		 stringSqlQuery.append(" rtu.cve_Tarifa ");
		 stringSqlQuery.append(", ctr.descripcion ramo  ");
		 stringSqlQuery.append(", cuv.descripcion uso  ");
		 stringSqlQuery.append(", ctr.cve_ramo cve_ramo  ");
		 stringSqlQuery.append(", cuv.cve_uso_vehiculo cve_uso_vehiculo  ");

	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.HqlFilter#addRequiredRestrictions(java.lang.StringBuilder)
	 */
	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		 stringSqlQuery.append("from Fmatf_t_Rel_Tarifa_Uso_Ramo rtu  ");
		 stringSqlQuery.append("left join CAT_TIPOS_RAMO ctr on ctr.cve_ramo = rtu.cve_ramo ");
		 stringSqlQuery.append("left join cat_uso_vehiculo cuv on cuv.cve_uso_vehiculo = rtu.cve_uso_vehiculo ");
		
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.HqlFilter#addOptionalRestrictions(java.lang.StringBuilder)
	 */
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("where rtu.cve_tarifa = :cveTarifa ");
			
		
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.HqlFilter#addOptionalParameters(org.hibernate.Query)
	 */
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("cveTarifa", cveTarifa);
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {

	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlTarifasRamoUso.class);
	}
	
	
}
