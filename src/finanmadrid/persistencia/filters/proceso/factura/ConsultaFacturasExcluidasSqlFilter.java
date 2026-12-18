package finanmadrid.persistencia.filters.proceso.factura;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlContratosExcluidos;

public class ConsultaFacturasExcluidasSqlFilter extends SqlFilter {

	private Long idPeriodo;
	
	public ConsultaFacturasExcluidasSqlFilter(Long idPeriodo){
		super();
		this.idPeriodo = idPeriodo;
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlContratosExcluidos.class);
		
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append(" select f.id_periodo, o.id_oper, max(dfa.id_factura) ID_FACTURA from fmatf_t_facturas f ");
		stringSqlQuery.append(" inner join fmatf_t_det_factura dfa on dfa.id_factura = f.id_factura ");
		stringSqlQuery.append(" inner join operaciones o on o.id_oper = dfa.id_oper ");
		stringSqlQuery.append(" inner join fmatf_t_contingencia_detalle cd on cd.id_oper = o.id_oper ");
		stringSqlQuery.append(" where f.id_periodo = :id_periodo and f.fecha_emision is null ");
		stringSqlQuery.append(" group by f.id_periodo, o.id_oper ");
		stringSqlQuery.append(" order by ID_FACTURA ");
		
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
