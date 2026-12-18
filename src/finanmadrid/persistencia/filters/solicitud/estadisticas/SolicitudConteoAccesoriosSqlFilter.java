package finanmadrid.persistencia.filters.solicitud.estadisticas;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.VwMenuAperOpera;

/**
 *  Regresa la cantidad de accesorios (Dcumentos, Cotizaciones, Vehiculos) resitrados para una solicitud.
 *  
 * @author amarroqu
 */
public class SolicitudConteoAccesoriosSqlFilter extends SqlFilter {

	private Long idProsOper;
	
	
	public SolicitudConteoAccesoriosSqlFilter(final Long idProsOper) {
		this.idProsOper = idProsOper;
	}
	
	
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select distinct po.id_pros_oper, ");
		stringSqlQuery.append("nvl(tdocu.docu, 0) docu, ");
		stringSqlQuery.append("nvl(tcoti.coti, 0) coti, ");
		stringSqlQuery.append("nvl(tvehi.vehi, 0) vehi ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from prospecto po ");
		stringSqlQuery.append("left join ( ");
			stringSqlQuery.append("select count(*) docu, p.id_pros_oper ");
			stringSqlQuery.append("from prospecto p ");
			stringSqlQuery.append("where p.tipo_accesorio = 10 ");
			stringSqlQuery.append("and p.id_rol = 1 ");
			stringSqlQuery.append("group by p.id_pros_oper ");
		stringSqlQuery.append(") tdocu on po.id_pros_oper = tdocu.id_pros_oper ");
		stringSqlQuery.append("left join ( ");
			stringSqlQuery.append("select count(*) coti, p1.id_pros_oper ");
			stringSqlQuery.append("from prospecto p1 ");
			stringSqlQuery.append("where p1.tipo_accesorio = 8 ");
			stringSqlQuery.append("and p1.id_rol = 8 ");
			stringSqlQuery.append("and p1.status_activo = 'S' ");
			stringSqlQuery.append("group by p1.id_pros_oper ");
		stringSqlQuery.append(") tcoti on po.id_pros_oper = tcoti.id_pros_oper ");
		stringSqlQuery.append("left join ( ");
			stringSqlQuery.append("select count(*) vehi, p2.id_pros_oper ");
			stringSqlQuery.append("from prospecto p2 ");
			stringSqlQuery.append("where p2.tipo_accesorio = 14 ");
			stringSqlQuery.append("and p2.id_rol = 1 ");
			stringSqlQuery.append("and p2.status_activo = 'S' ");
			stringSqlQuery.append("group by p2.id_pros_oper ");
		stringSqlQuery.append(") tvehi on po.id_pros_oper = tvehi.id_pros_oper ");
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("where po.id_pros_oper = :idProsOper ");
	}

	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("idProsOper", idProsOper);
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(VwMenuAperOpera.class);
	}

}
