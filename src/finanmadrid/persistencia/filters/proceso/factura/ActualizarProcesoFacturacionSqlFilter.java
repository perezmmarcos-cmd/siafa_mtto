package finanmadrid.persistencia.filters.proceso.factura;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.FmatfTStatusPeriodoFactura;

public class ActualizarProcesoFacturacionSqlFilter extends SqlFilter {

	private Long idPropietario;
	private Long idPeriodo;
	private Long estatus;
	
	public ActualizarProcesoFacturacionSqlFilter(Long idPropietario, Long idPeriodo, Long estatus){
		super();
		this.idPropietario = idPropietario;
		this.idPeriodo = idPeriodo;
		this.estatus = estatus;
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(FmatfTStatusPeriodoFactura.class);
		
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		
		if(idPropietario != null){
			if(estatus == 3){
				stringSqlQuery.append(" update fmatf_t_status_periodo_factura fac set fac.id_estatus_factura = 1 ");
				//stringSqlQuery.append(" update fmatf_t_status_periodo_factura fac set fac.id_estatus_factura = 10 ");
			}
			else if (estatus == 1){
				stringSqlQuery.append(" update fmatf_t_status_periodo_factura fac set fac.id_estatus_factura = 4 ");
			}
			else if (estatus == 4){
				stringSqlQuery.append(" update fmatf_t_status_periodo_factura fac set fac.id_estatus_factura = 5 ");
			}
			else if (estatus == 5){
				stringSqlQuery.append(" update fmatf_t_status_periodo_factura fac set fac.id_estatus_factura = 6 ");
			}
			else if (estatus == 6){
				stringSqlQuery.append(" update fmatf_t_status_periodo_factura fac set fac.id_estatus_factura = 9 ");
			}
			//else if (estatus == 10){
			//	stringSqlQuery.append(" update fmatf_t_status_periodo_factura fac set fac.id_estatus_factura = 1 ");
			//}
			else{
				stringSqlQuery.append(" update fmatf_t_status_periodo_factura fac set fac.id_estatus_factura = 9 ");
			}
			
			stringSqlQuery.append(" where fac.id_periodo = :id_periodo and fac.id_estatus_factura = :id_estatus_factura ");
			//stringSqlQuery.append(" where fac.id_periodo = :id_periodo and fac.id_propietario = :id_propietario and fac.id_estatus_factura = :id_estatus_factura ");
			
			if(idPropietario.equals(1L)) {
				stringSqlQuery.append(" and fac.id_propietario = :id_propietario  ");
			}else if (idPropietario.equals(2L)) {
				stringSqlQuery.append(" and fac.id_propietario >= :id_propietario ");
			}else {
				stringSqlQuery.append(" and fac.id_propietario = :id_propietario  ");
			}
			
		}else{
			/*if(estatus == 10){
				stringSqlQuery.append(" update fmatf_t_status_periodo_factura fac set fac.id_estatus_factura = 1 ");
				stringSqlQuery.append(" where fac.id_periodo = :id_periodo and fac.id_estatus_factura = :id_estatus_factura ");
			}
			else{
				stringSqlQuery.append(" update fmatf_t_status_periodo_factura fac set fac.id_estatus_factura = 6 ");
				stringSqlQuery.append(" where fac.id_periodo = :id_periodo and fac.id_estatus_factura = :id_estatus_factura ");
			}*/
			
			stringSqlQuery.append(" update fmatf_t_status_periodo_factura fac set fac.id_estatus_factura = 6 ");
			stringSqlQuery.append(" where fac.id_periodo = :id_periodo and fac.id_estatus_factura = :id_estatus_factura ");
			
		}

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
		
		if(idPropietario != null){
			query.setParameter("id_propietario", idPropietario);
		}
		
		query.setParameter("id_periodo",idPeriodo);
		query.setParameter("id_estatus_factura", estatus);
		
		
		
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		// TODO Auto-generated method stub
		
	}

}
