package finanmadrid.persistencia.filters.solicitud;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlSolicitudACancelar;

public class SolicitudesPorCancelarSqlFilter extends SqlFilter {
	
	public enum Operaciones {CONSULTA, ACTUALIZA,RESTAURA};
	private Operaciones accion;
	private String solicitudesActualizar;
	private String diasImpreso;
	private String mesesAprobado;
	private String mesesParcial;
	private String cancelaImpresos;
	
	public SolicitudesPorCancelarSqlFilter(String solicitudesActualizar
			,String diasImpreso,String mesesAprobado,String mesesParcial,String cancelaImpresos) {
		this.solicitudesActualizar = solicitudesActualizar;
		this.diasImpreso = diasImpreso;
		this.mesesAprobado = mesesAprobado;
		this.mesesParcial = mesesParcial;
		this.cancelaImpresos = cancelaImpresos;
	}

	
	public Operaciones getAccion() {
		return accion;
	}

	public void setAccion(Operaciones accion) {
		this.accion = accion;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		switch (accion) {
		case CONSULTA:
			stringSqlQuery.append("select distinct (po.id_pros_oper) as ID_PROS_OPER ");
			stringSqlQuery.append(", case when po.cve_status = 11 then o.fecha_firma else po.fecha_entrada end fecha_entrada ");
			stringSqlQuery.append(", vmf.monto as monto ");
			stringSqlQuery.append(", vcp.nombre");
			stringSqlQuery.append(", vcp.paterno");
			stringSqlQuery.append(", vcp.materno");
			stringSqlQuery.append(", ofi.nombre nombre_oficina");
			stringSqlQuery.append(", csp.descripcion ");
			stringSqlQuery.append(", po.cve_status ");
				
		break;
		case ACTUALIZA:
			stringSqlQuery.append(" update Prospecto_Operaciones po ");
			stringSqlQuery.append(" set po.cve_status = 16 ");
			
			break;
			
		default:
			break;
		}
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		switch (accion) {
		case CONSULTA:
			stringSqlQuery.append("from Prospecto_Operaciones po ");
			stringSqlQuery.append(" left outer join operaciones o on po.id_pros_oper = o.id_pros_oper and po.CVE_STATUS = 11  ");
			stringSqlQuery.append("left outer join Datos_Per_Niveles dpnPre on po.id_datos_per_nivel =  dpnPre.id_datos_per_nivel  ");
			stringSqlQuery.append("left outer join cat_status_operacion csp on po.cve_status = csp.cve_status  ");
			stringSqlQuery.append("left outer join Vw_Clientes_Prospecto vcp on po.id_pros_oper = vcp.ID_PROS_OPER "); 
			stringSqlQuery.append("left outer join Vw_Monto_Financiado vmf on po.id_pros_oper = vmf.ID_PROS_OPER 		 ");
			stringSqlQuery.append("left outer join  ");
			stringSqlQuery.append("(select dp.id_datos_per_nivel, dp.id_nivel_1, dp.nombre from Datos_Per_Niveles dp where dp.id_nivel_2 is null and dp.id_nivel_3 is null and dp.id_nivel_4 is null and dp.id_nivel_5 is null ) ofi on ofi.id_nivel_1 = dpnPre.id_nivel_1 	 ");
			stringSqlQuery.append("where csp.cve_status = po.cve_status ");
			stringSqlQuery.append(" and ((  po.fecha_entrada < "); 
			stringSqlQuery.append("	      to_date (to_char( add_months( sysdate, -"+mesesAprobado+"),'yyyy')||'/' ||to_char( add_months( sysdate, -"+mesesAprobado+"),'mm') ||'/' ||'01','yyyy/mm/dd') "); 
			stringSqlQuery.append("	      and po.cve_status in (4,26,27,28,30) ) ");
			stringSqlQuery.append("	  or (  po.fecha_entrada <  ");
			stringSqlQuery.append("	       to_date (to_char( add_months( sysdate, -"+mesesParcial+"),'yyyy')||'/' ||to_char( add_months( sysdate, -"+mesesParcial+"),'mm') ||'/' ||'15','yyyy/mm/dd') ");
			stringSqlQuery.append("	       and po.cve_status in (17))  ");
					
			if("ACTIVO".equals(cancelaImpresos)) {
				stringSqlQuery.append("	or (((trunc(sysdate) - trunc(o.fecha_firma)) > "+diasImpreso+") and po.cve_status in (11))  ");
			}
					
			stringSqlQuery.append(") ");
			
		break;
		case ACTUALIZA:
			stringSqlQuery.append(" where po.id_pros_oper in ("+solicitudesActualizar+" )");
			break;
		default:
			break;
		}
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {

		
	}
	@Override
	protected void addSort(StringBuilder stringSqlQuery) {
		switch (accion) {
		case CONSULTA:
			setSort("csp.descripcion ", SortDirection.ASCENDENTE);
			super.addSort(stringSqlQuery);
			break;
			default:
			break;
		}
		
	}
	@Override
	protected void addOptionalParameters(Query query) {

	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlSolicitudACancelar.class);
	}

	
}
