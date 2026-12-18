package finanmadrid.persistencia.filters.proceso.factura;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlRequiereFactura;

public class ConsultaRequiereFacturacionSqlFilter extends SqlFilter {

	private Long idFactura;
	
	public ConsultaRequiereFacturacionSqlFilter(Long idFactura){
		super();
		this.idFactura = idFactura;
	}
	 
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlRequiereFactura.class);
		
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" select  op.id_oper, pr.id_accesorio, fa.id_factura, dfa.id_detalle_fact from fmatf_t_facturas fa  ");
		stringSqlQuery.append(" inner join fmatf_t_det_factura dfa on dfa.id_factura = fa.id_factura  ");
		stringSqlQuery.append(" inner join operaciones op on op.id_oper = dfa.id_oper  ");
		stringSqlQuery.append(" inner join prospecto_operaciones pro on pro.id_pros_oper = op.id_pros_oper  ");
		stringSqlQuery.append(" inner join prospecto pr on pr.id_pros_oper = pro.id_pros_oper and pr.id_rol = 1 and pr.status_activo = 'S' and pr.tipo_accesorio = 24 and pr.id_accesorio = 1  ");		
		stringSqlQuery.append(" where fa.id_factura = :idFactura ");
		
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
		query.setParameter("idFactura",idFactura);
		
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		// TODO Auto-generated method stub
		
	}

}
