package finanmadrid.persistencia.filters.proceso.factura;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlFactura;

public class ConsultaIdFacturaSqlFilter extends SqlFilter {

	private Long idPeriodo;
	
	public ConsultaIdFacturaSqlFilter(Long idPeriodo){
		super();
		this.idPeriodo = idPeriodo;
	}
	

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" select f.id_factura ");
		stringSqlQuery.append(" , f.id_periodo ");
		stringSqlQuery.append(" , d.id_oper ");
		stringSqlQuery.append(" , ct.cat ");
		stringSqlQuery.append(" , f.id_propietario ");
		stringSqlQuery.append(" , null fecha_emision ");
		stringSqlQuery.append(" , null xml ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" from fmatf_t_Facturas f ");
		stringSqlQuery.append(" left join ( ");
		stringSqlQuery.append("      select df.id_factura, max(id_oper) id_oper ");
		stringSqlQuery.append("      from fmatf_t_det_factura df       ");
		stringSqlQuery.append("      group by df.id_factura ");
		stringSqlQuery.append(" ) d on f.id_factura = d.id_factura ");

//		stringSqlQuery.append(" left join ( ");
//		stringSqlQuery.append("   select ccd.id_oper ");
//		stringSqlQuery.append("   , max(ccd.cat) keep (dense_rank last order by cc.fecha asc) cat ");
//		stringSqlQuery.append("   from fmatf_t_calculo_cat_detalle ccd ");
//		stringSqlQuery.append("   left join fmatf_t_calculo_cat cc on ccd.id_cat = cc.id_cat  ");
//		stringSqlQuery.append("   group by ccd.id_oper ");
//		stringSqlQuery.append(" ) ct on d.id_oper = ct.id_oper ");
		
		stringSqlQuery.append(" left join ( ");
		stringSqlQuery.append("         select cot.cat, o.id_oper ");
		stringSqlQuery.append("         from operaciones o ");
		stringSqlQuery.append("         inner join prospecto_operaciones po on po.id_pros_oper = o.id_pros_oper ");
		stringSqlQuery.append("         left join vw_pros_vehiculo_cotizacion pvc on pvc.id_pros_oper = po.id_pros_oper ");
		stringSqlQuery.append("         left join cotizaciones cot on cot.id_cotizacion = pvc.id_cotizacion ");
		stringSqlQuery.append("    ) ct on d.id_oper = ct.id_oper 		 ");
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {		
		stringSqlQuery.append("where f.id_Periodo = :periodo and f.xml is null and f.fecha_Emision is null");
	}

	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("periodo",idPeriodo);
		
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlFactura.class);
		
	}
}
