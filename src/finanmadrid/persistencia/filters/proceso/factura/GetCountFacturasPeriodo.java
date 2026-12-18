package finanmadrid.persistencia.filters.proceso.factura;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;

public class GetCountFacturasPeriodo extends SqlFilter {

	private Long periodo;
	private Long idPropietario;
	private Object clase;
	private boolean count;
	
	public boolean isCount() {
		return count;
	}

	public void setCount(boolean count) {
		this.count = count;
	}

	public Object getClase() {
		return clase;
	}

	public void setClase(Object clase) {
		this.clase = clase;
	}

	public GetCountFacturasPeriodo(Long periodo, Long idPropietario){
		super();
		this.periodo = periodo;
		this.idPropietario = idPropietario;
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		if (clase != null) {
			query.addEntity(clase.getClass());
		}		
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		if (count) {
			stringSqlQuery.append(" select count(*) ");
		}		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" from fmatf_t_facturas fac \n");
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" where fac.id_periodo = "+periodo+" and fac.id_propietario = "+idPropietario);		
	}

	@Override
	protected void addOptionalParameters(Query query) {
		// TODO Auto-generated method stub
		
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		// TODO Auto-generated method stub
		
	}

}
