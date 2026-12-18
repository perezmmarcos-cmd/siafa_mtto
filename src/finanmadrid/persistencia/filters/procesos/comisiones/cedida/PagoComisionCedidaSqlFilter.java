package finanmadrid.persistencia.filters.procesos.comisiones.cedida;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;

public class PagoComisionCedidaSqlFilter extends SqlFilter {
	private Long idOper;
	private Long idComisionista;
	
	public PagoComisionCedidaSqlFilter(Long idOper) {
		super();
		this.idOper = idOper;
	}
	
	public PagoComisionCedidaSqlFilter(Long idOper, Long idComisionista) {
		super();
		this.idOper = idOper;
		this.idComisionista = idComisionista;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select pc.* ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from pago_comisiones pc ");			
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		if (idComisionista != null){
			stringSqlQuery.append("pc.id_oper = :idOper");	
		}
		if (idOper != null){
			stringSqlQuery.append("pc.idComisionista = :idComisionista");
		}
		
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		if (idOper != null){
			query.setParameter("idOper", idOper);
		}
		if (idComisionista != null){
			query.setParameter("idComisionista", idComisionista);
		}
		
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {

	}
	
}
