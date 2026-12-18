/**
 * 
 */
package finanmadrid.persistencia.filters.solicitud.cotizacion;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.model.nopersistente.solicitud.SqlPrecondicionesTarifa;
import finanmadrid.persistencia.filters.SqlFilter;

/**
 * @author AMARROQUIN
 * @Since 20170926
 *
 */
public class PrecondicionesTarifaSqlFilter extends SqlFilter {

	
	private Long idProsOper;
	
	
	public PrecondicionesTarifaSqlFilter(Long idProsOper) {
		super();
		this.idProsOper = idProsOper;
	}

	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.SqlFilter#addProjection(java.lang.StringBuilder)
	 */
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select po.id_pros_oper ");
		stringSqlQuery.append(", case when v.usado = 'N' then 1 when v.usado = 'S' THEN 2 end id_tipo_auto ");
		stringSqlQuery.append(", v.anio antiguedad ");
		stringSqlQuery.append(", vcp.tp id_tipo_persona ");
		stringSqlQuery.append(", e.id_cliente_empleado ");
		stringSqlQuery.append(", run.id_usuario id_usuario_prescriptor ");
		stringSqlQuery.append(", v.cve_uso_vehiculo cve_uso_vehiculo ");
		stringSqlQuery.append(", v.cve_ramo cve_ramo ");
	}

	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.SqlFilter#addRequiredRestrictions(java.lang.StringBuilder)
	 */
	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append("from prospecto_operaciones po ");
		stringSqlQuery.append("left join vw_clientes_prospecto vcp on po.id_pros_oper = vcp.id_pros_oper ");
		stringSqlQuery.append("left join prospecto p on po.id_pros_oper = p.id_pros_oper and p.tipo_accesorio = 14 and p.id_rol = 1 and p.status_activo = 'S' ");
		stringSqlQuery.append("left join vehiculos v on p.id_accesorio = v.id_vehiculo ");
		stringSqlQuery.append("left join prospecto pe on po.id_pros_oper = pe.id_pros_oper and pe.tipo_accesorio = 3 and pe.id_rol = 1 and pe.status_activo = 'S' ");
		stringSqlQuery.append("left join empleos e on pe.id_accesorio = e.id_empleo ");
		stringSqlQuery.append("left join rel_usuario_nivel run on po.id_datos_per_nivel = run.id_datos_per_nivel ");
		
	}

	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.SqlFilter#addOptionalRestrictions(java.lang.StringBuilder)
	 */
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("where po.id_pros_oper = :idProsOper ");
		
		

	}

	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.SqlFilter#addOptionalParameters(org.hibernate.Query)
	 */
	@Override
	protected void addOptionalParameters(Query query) {
		
		query.setParameter("idProsOper", idProsOper);
		
	}

	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.SqlFilter#addGrouping(java.lang.StringBuilder)
	 */
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}

	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.SqlFilter#addEntidad(org.hibernate.SQLQuery)
	 */
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlPrecondicionesTarifa.class);

	}

}
