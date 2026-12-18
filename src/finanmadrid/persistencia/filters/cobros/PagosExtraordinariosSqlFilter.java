	package finanmadrid.persistencia.filters.cobros;

import java.util.Date;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlPagoExtraordinario;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class PagosExtraordinariosSqlFilter extends SqlFilter {
	
	private Long id;
	private Date fecha;
	

	public PagosExtraordinariosSqlFilter(Long id) {
		super();
		this.id = id;
	}
	
	public PagosExtraordinariosSqlFilter(Long id, Date fecha) {
		super();
		this.id = id;
		this.fecha = fecha;
	}


	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {

		stringSqlQuery.append("SELECT op.id_oper id, trunc(ve.fecha_pago) fecha_pago, ve.importe_pago monto ");
		
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append("FROM VARIANTES_EXTRA ve ");
		stringSqlQuery.append("inner join vw_pros_vehiculo_cotizacion vpvc on ve.id_cotizacion = vpvc.id_cotizacion ");
		stringSqlQuery.append("inner join operaciones op on vpvc.id_pros_oper = op.id_pros_oper ");
		
	}


	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append("where op.id_oper = :idOper ");
		
		if (fecha != null) {
			stringSqlQuery.append("and ve.fecha_pago >= :fecha ");
		}
		
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		
		query.setParameter("idOper", id);
		
		if (fecha != null) {
			query.setParameter("fecha", fecha);
		}
		
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlPagoExtraordinario.class);

	}
	
}
