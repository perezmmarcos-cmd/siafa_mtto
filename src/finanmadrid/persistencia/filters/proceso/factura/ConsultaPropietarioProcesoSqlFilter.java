package finanmadrid.persistencia.filters.proceso.factura;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.PropietarioPeriodoFactura;

public class ConsultaPropietarioProcesoSqlFilter extends SqlFilter {

	//private Long idPropietario;
	private Long idPeriodo;
	
	public ConsultaPropietarioProcesoSqlFilter(Long idPeriodo){
		super();
		this.idPeriodo = idPeriodo;
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(PropietarioPeriodoFactura.class);
		
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" select f.id_propietario, cap.descripcion, f.id_periodo, spf.id_estatus_factura, count(*) conta from fmatf_t_facturas f ");
		stringSqlQuery.append(" inner join Fmatf_t_Cat_Propietario cap on cap.id_propietario = f.id_propietario ");
		stringSqlQuery.append(" inner join fmatf_t_status_periodo_factura spf on spf.id_propietario = f.id_propietario and spf.id_periodo = :id_periodo ");
		stringSqlQuery.append(" where f.id_periodo = :id_periodo  ");
		stringSqlQuery.append(" group by f.id_propietario, cap.descripcion, f.id_periodo, spf.id_estatus_factura ");
		stringSqlQuery.append(" having count (*) > 0 ");
		stringSqlQuery.append(" order by f.id_propietario ");
		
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
