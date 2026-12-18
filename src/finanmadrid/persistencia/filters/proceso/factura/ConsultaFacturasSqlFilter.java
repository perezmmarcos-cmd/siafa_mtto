package finanmadrid.persistencia.filters.proceso.factura;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlReporteFacturas;

public class ConsultaFacturasSqlFilter extends SqlFilter {

	private Long idPeriodo;
	
	public ConsultaFacturasSqlFilter(Long idPeriodo){
		super();
		this.idPeriodo = idPeriodo;
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlReporteFacturas.class);
		
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" select max(f.id_factura) id_factura, op.numero_contrato, pr.descripcion, f.total, f.iva,  ");
		stringSqlQuery.append(" CASE WHEN f.fecha_emision is null and f.observaciones is not null THEN 'NO' ELSE CASE WHEN f.fecha_emision is not null THEN 'SI' ELSE 'AUN NO' END END emitida,  ");
		stringSqlQuery.append(" f.observaciones  ");
		stringSqlQuery.append(" from fmatf_t_facturas f  ");
		stringSqlQuery.append(" inner join fmatf_t_det_factura dfa on dfa.id_factura = f.id_factura  ");
		stringSqlQuery.append(" inner join operaciones op on op.id_oper = dfa.id_oper  ");
		stringSqlQuery.append(" inner join fmatf_t_cat_propietario pr on pr.id_propietario = f.id_propietario  ");
		stringSqlQuery.append(" where f.id_periodo = :id_periodo  ");
		stringSqlQuery.append(" group by op.numero_contrato, pr.descripcion, f.total, f.iva, CASE WHEN f.fecha_emision is null and f.observaciones is not null THEN 'NO' ELSE CASE WHEN f.fecha_emision is not null THEN 'SI' ELSE 'AUN NO' END END, f.observaciones ");
		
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
		
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		// TODO Auto-generated method stub
		
	}

}
