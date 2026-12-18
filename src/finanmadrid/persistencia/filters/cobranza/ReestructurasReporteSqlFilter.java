package finanmadrid.persistencia.filters.cobranza;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlReestructuras;

public class ReestructurasReporteSqlFilter extends SqlFilter {
	
	private Long idOper;
	
	public ReestructurasReporteSqlFilter(Long idOper) {
		this.idOper = idOper;
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlReestructuras.class);
		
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


		stringSqlQuery.append("  select  ");
		stringSqlQuery.append("  rownum identificador ");
		
		
		stringSqlQuery.append(" ,o.numero_contrato contrato_viejo ");
		stringSqlQuery.append(" ,co.plazo plazo_viejo ");
		stringSqlQuery.append(" ,mon.monto financiado_viejo ");
		stringSqlQuery.append(" ,o.fecha_firma fecha_firma_viejo ");
		stringSqlQuery.append(" ,o.fecha_activacion fecha_activacion_viejo ");
		stringSqlQuery.append(" ,case when TO_NUMBER(SUBSTR(o.fecha_firma,0,2)) >= 24 then ADD_MONTHS(trunc(o.fecha_firma,'MM'),(co.plazo+1)) else ADD_MONTHS(trunc(o.fecha_firma,'MM'),co.plazo) end fecha_vigencia_viejo ");
		stringSqlQuery.append(" ,'1' reestructura_viejo ");
		
		stringSqlQuery.append(" ,co.mensualidad mensualidad_vieja  ");
		
		stringSqlQuery.append(" ,o2.numero_contrato contrato_nuevo ");
		stringSqlQuery.append(" ,co2.plazo plazo_nuevo ");
		stringSqlQuery.append(" ,ree.importe_financiado financiado_nuevo ");
		stringSqlQuery.append(" ,nvl(co2.original_comision_interes,0) deuda_covid_interes ");
		stringSqlQuery.append(" ,nvl(co2.original_comision_iva,0) deuda_covid_iva ");
		
		stringSqlQuery.append(" ,o2.fecha_firma fecha_firma_nuevo ");
		stringSqlQuery.append(" ,o2.fecha_activacion fecha_activacion_nuevo ");
		stringSqlQuery.append(" ,case when TO_NUMBER(SUBSTR(o2.fecha_firma,0,2)) >= 24 then ADD_MONTHS(trunc(o2.fecha_firma,'MM'),(co2.plazo+1)) else ADD_MONTHS(trunc(o2.fecha_firma,'MM'),co2.plazo) end fecha_vigencia_nuevo ");
		stringSqlQuery.append(" ,'2' reestructura_nuevo ");
		
		stringSqlQuery.append(" ,co2.mensualidad mensualidad_nueva  ");
		stringSqlQuery.append(" ,o2.id_pros_oper solicitud_nueva  ");
		stringSqlQuery.append(" ,clien.nombre||' '||nvl(clien.paterno,'')||' '||nvl(clien.materno,'')   nombre_cliente  ");
		stringSqlQuery.append(" ,propi.descripcion propietario  ");
		stringSqlQuery.append(" ,case when pro_viejo.id_tipo_poliza = 3 then 'NIVELADA' else '' end nivelada  ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" from fmatf_t_rel_reestructurados ree ");
		stringSqlQuery.append(" inner join operaciones o on ree.id_oper = o.id_oper ");
		stringSqlQuery.append(" inner join prospecto_operaciones pro_viejo on o.id_pros_oper = pro_viejo.id_pros_oper ");
		stringSqlQuery.append(" inner join VW_CLIENTES_PROSPECTO clien on o.id_pros_oper =clien.id_pros_oper ");
		stringSqlQuery.append(" inner join FMATF_T_CAT_PROPIETARIO propi on o.ID_PROPIETARIO =propi.ID_PROPIETARIO ");
		stringSqlQuery.append(" inner join vw_pros_vehiculo_cotizacion vw on o.id_pros_oper = vw.id_pros_oper ");
		stringSqlQuery.append(" inner join cotizaciones co on vw.id_cotizacion = co.id_cotizacion ");
		stringSqlQuery.append(" inner join VW_MONTO_FINANCIADO mon on vw.id_pros_oper = mon.id_pros_oper ");
		stringSqlQuery.append(" inner join prospecto_operaciones pro on ree.id_pros_oper = pro.id_pros_oper ");
		stringSqlQuery.append(" inner join operaciones o2 on pro.id_pros_oper = o2.id_pros_oper ");
		stringSqlQuery.append(" inner join vw_pros_vehiculo_cotizacion vw2 on o2.id_pros_oper = vw2.id_pros_oper ");
		stringSqlQuery.append(" inner join cotizaciones co2 on vw2.id_cotizacion = co2.id_cotizacion ");

		
	}

	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}
	
	
}
