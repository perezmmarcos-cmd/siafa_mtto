package finanmadrid.persistencia.filters.cobranza.catalogos;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.constantes.SiafaConstantes.EstatusOperacion;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.CatStatusOperacion;

/**
 * Regresa estatus con los estatus disponibles para crear una nueva cartera.
 * 
 * @author amarroqu
 */
public class EstatusNuevasCarterasSqlFilter extends SqlFilter {

	private Short idCartera;
	
	public EstatusNuevasCarterasSqlFilter(final Short idCartera) {
		super();
		this.idCartera = idCartera;
	}

	@Override
	protected void addProjection(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("select cso.* ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from cat_status_operacion cso ");
		stringSqlQuery.append("left outer join cartera c on cso.cve_status = c.parametro and c.id_tipo_cartera = 1 ");
		if (idCartera != null){ 
			stringSqlQuery.append("and c.id_Cartera != :idCartera ");
		}
		stringSqlQuery.append("where c.id_cartera is null ");
		stringSqlQuery.append("and cso.cve_status in (:statusList) ");
	}
	

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
	}

	@Override
	protected void addOptionalParameters(Query query) {
		
		List<Long> estatusOperacionList = new ArrayList<Long>();
		estatusOperacionList.add(EstatusOperacion.FALLIDO.getClave());
		estatusOperacionList.add(EstatusOperacion.FRAUDE_DEL_CLIENTE.getClave());
		estatusOperacionList.add(EstatusOperacion.FRAUDE_NO_ATRIBUIBLE.getClave());
		estatusOperacionList.add(EstatusOperacion.JURIDICO.getClave());
		estatusOperacionList.add(EstatusOperacion.SINIESTRO.getClave());
		estatusOperacionList.add(EstatusOperacion.VEHICULO_RETIRADO.getClave());
		estatusOperacionList.add(EstatusOperacion.VENCIDO.getClave());
		estatusOperacionList.add(EstatusOperacion.VIGENTE.getClave());
		query.setParameterList("statusList", estatusOperacionList);
		if (idCartera != null){
			query.setParameter("idCartera", idCartera);
		}
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(CatStatusOperacion.class);
		
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {}
	
}
