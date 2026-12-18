package finanmadrid.persistencia.filters.proceso.factura;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlPrevioFacturacion;

public class PrevioFacturacionSqlFilter extends SqlFilter {

	private Long idPropietario;
	private Long idPeriodo;
	
	public PrevioFacturacionSqlFilter(Long idPropietario, Long idPeriodo){
		super();
		this.idPropietario = idPropietario;
		this.idPeriodo = idPeriodo;
	}
	
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" select f.id_factura, tf.tipo_factura, f.folio_xml folio_factura, a.fecha_fin + 1 fecha_exigibilidad, ");
		stringSqlQuery.append("    o.numero_contrato, CASE WHEN df.numero_recibo is null THEN 0 ELSE df.numero_recibo END numero_recibo, cf.descripcion concepto, df.intereses importe, df.iva, ");
		stringSqlQuery.append("    pr.Nombre, so.descripcion status ");
		stringSqlQuery.append("  from operaciones o ");
		stringSqlQuery.append("  inner join prospecto_operaciones po on o.id_pros_oper = po.id_pros_oper ");
		stringSqlQuery.append("  inner join cat_status_operacion so on po.cve_status = so.cve_status ");
		stringSqlQuery.append("  inner join fmatf_t_det_factura df on df.id_oper = o.id_oper ");
		stringSqlQuery.append("  inner join fmatf_t_facturas f on df.id_factura = f.id_factura ");
		stringSqlQuery.append("  inner join fmatf_t_cat_conceptos_fact cf on df.id_concepto_fact = cf.id_concepto_fact ");
		stringSqlQuery.append("  inner join fmatf_t_cat_tipos_factura tf on f.id_tipo_factura = tf.id_tipo_factura ");
		stringSqlQuery.append("  inner join vw_apertura_consulta_full pr on o.id_pros_oper = pr.Num_Solicitud ");
		stringSqlQuery.append("  left outer join amortizaciones a on df.id_oper = a.id_oper and df.numero_recibo = a.numero_recibo ");
		stringSqlQuery.append("  where f.id_periodo = :id_periodo and f.id_propietario = :id_propietario  ");
		stringSqlQuery.append("  order by f.id_factura, f.folio_xml, o.id_oper, df.numero_recibo ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		// TODO Auto-generated method stub
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		// TODO Auto-generated method stub
		
	}

	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("id_periodo",idPeriodo);
		query.setParameter("id_propietario", idPropietario);
		
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		// TODO Auto-generated method stub
		
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlPrevioFacturacion.class);
		
	}

}
