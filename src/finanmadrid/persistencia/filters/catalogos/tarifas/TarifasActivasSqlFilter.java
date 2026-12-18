package finanmadrid.persistencia.filters.catalogos.tarifas;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.constantes.AperturaConstantes.EstatusTarifa;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.tarifas.SqlTarifas;

/**
 * 
 * 
 * @author amarroqu
 * 
 * @since 20170914
 */
public final class TarifasActivasSqlFilter extends SqlFilter {
	


	/*
	 * (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.HqlFilter#addProjection(java.lang.StringBuilder)
	 */
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		 stringSqlQuery.append("select  ");
		 stringSqlQuery.append(" t.cve_Tarifa ");
		 stringSqlQuery.append(", t.nombre  ");
		 stringSqlQuery.append(", t.fecha_Inicio_Vigencia  ");
		 stringSqlQuery.append(", t.fecha_Fin_Vigencia  ");
		 stringSqlQuery.append(", t.antiguedad  ");
		 stringSqlQuery.append(", tat.descripcion tipo_Auto_Tarifa  ");
		 stringSqlQuery.append(", tpt.descripcion tipo_Persona_Tarifa  ");
		 stringSqlQuery.append(", '' variante  ");
		 stringSqlQuery.append(", ce.descripcion cliente_Empleado  ");
		 stringSqlQuery.append(", '' tasa  ");
		 stringSqlQuery.append(", c.plazo_Inicial  ");
		 stringSqlQuery.append(", c.plazo_Final  ");
		 stringSqlQuery.append(", c.tasa_Base  ");
		 stringSqlQuery.append(", c.sobre_Tasa  ");
		 stringSqlQuery.append(", c.enganche  ");
		 stringSqlQuery.append(", c.comision_Prescriptor  ");
		 stringSqlQuery.append(", c.comision_Apertura  ");
		 stringSqlQuery.append(", c.comision_UDI  ");
		 stringSqlQuery.append(", ta.descripcion estatus ");
		 stringSqlQuery.append(", ctr.descripcion ramo  ");
		 stringSqlQuery.append(", cuv.descripcion uso  ");		 
		 stringSqlQuery.append(", LISTAGG(ct.descripcion, ' ; ') WITHIN GROUP (ORDER BY ct.descripcion) canales  ");		
		 stringSqlQuery.append(", care.id_carencia_plazo plazo  ");		 
		 
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.HqlFilter#addRequiredRestrictions(java.lang.StringBuilder)
	 */
	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		 stringSqlQuery.append("from Condiciones_Tarifa c  ");
		 stringSqlQuery.append("left join cat_Tasas ta on c.cve_tasa = ta.cve_tasa  ");
		 
		 stringSqlQuery.append("left join fmatf_t_rel_carencia_tarifa care on c.cve_tarifa = care.cve_tarifa  ");

		 
		 stringSqlQuery.append("left join cat_Tarifas t on c.cve_tarifa = t.cve_tarifa ");
		 stringSqlQuery.append("left join cat_Tipo_Auto_Tarifa tat on t.id_tipo_auto_tarifa = tat.id_tipo_auto_tarifa ");
		 stringSqlQuery.append("left join cat_Tipo_Persona_Tarifa tpt on t.id_tipo_persona_tarifa = tpt.id_tipo_persona_tarifa ");
		 stringSqlQuery.append("left join fmatf_T_Cat_Cliente_Empleado ce on t.id_cliente_empleado = ce.id_cliente_empleado ");
		 stringSqlQuery.append("left join fmatf_T_Cat_Estatus_Tarifa et on t.id_estatus_tarifa = et.id_estatus ");
		 stringSqlQuery.append("left join rel_Tarifa_Canal rtc on c.cve_tarifa = rtc.cve_tarifa ");
		 stringSqlQuery.append("left join cat_Canales ct on rtc.cve_canal = ct.cve_canal ");
		 stringSqlQuery.append("left join Fmatf_t_Rel_Tarifa_Uso_Ramo rtu on rtu.cve_tarifa = c.cve_tarifa ");
		 stringSqlQuery.append("left join CAT_TIPOS_RAMO ctr on ctr.cve_ramo = rtu.cve_ramo ");
		 stringSqlQuery.append("left join cat_uso_vehiculo cuv on cuv.cve_uso_vehiculo = rtu.cve_uso_vehiculo ");
		
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.HqlFilter#addOptionalRestrictions(java.lang.StringBuilder)
	 */
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("where et.id_Estatus = :idEstatus ");
			
		
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.HqlFilter#addOptionalParameters(org.hibernate.Query)
	 */
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("idEstatus", EstatusTarifa.AUTORIZADA.getId());
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("group by   ");
		 stringSqlQuery.append(" t.cve_Tarifa ");
		 stringSqlQuery.append(", t.nombre  ");
		 stringSqlQuery.append(", t.fecha_Inicio_Vigencia  ");
		 stringSqlQuery.append(", t.fecha_Fin_Vigencia  ");
		 stringSqlQuery.append(", t.antiguedad  ");
		 stringSqlQuery.append(", tat.descripcion  ");
		 stringSqlQuery.append(", tpt.descripcion  ");
		 stringSqlQuery.append(", ce.descripcion  ");
		 stringSqlQuery.append(", c.plazo_Inicial  ");
		 stringSqlQuery.append(", c.plazo_Final  ");
		 stringSqlQuery.append(", c.tasa_Base  ");
		 stringSqlQuery.append(", c.sobre_Tasa  ");
		 stringSqlQuery.append(", c.enganche  ");
		 stringSqlQuery.append(", c.comision_Prescriptor  ");
		 stringSqlQuery.append(", c.comision_Apertura  ");
		 stringSqlQuery.append(", c.comision_UDI  ");
		 stringSqlQuery.append(", ta.descripcion  ");
		 stringSqlQuery.append(", ctr.descripcion  ");
		 stringSqlQuery.append(", cuv.descripcion, care.id_carencia_plazo  ");
		 stringSqlQuery.append("order by t.fecha_Fin_Vigencia desc, t.nombre ");
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlTarifas.class);
	}
	
	
}
