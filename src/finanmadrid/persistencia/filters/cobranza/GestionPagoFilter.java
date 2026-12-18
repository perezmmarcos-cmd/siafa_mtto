package finanmadrid.persistencia.filters.cobranza;

import java.util.Date;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.AccionesCobranza;

/**  
 * Regresa una lista de las operaciones saldadas por id de operacion.
 * 
 * @author jvega
 * @version 1.0.0 02/12/2011
 */

public class GestionPagoFilter extends SqlFilter {
	
	private Date cfecha = null;

	
	public GestionPagoFilter(Date cfecha) {
		this.cfecha = cfecha;
	}

	
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select ac.* ");
	}
	
	
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" from (select c.id_oper ");
		stringSqlQuery.append(" from ( ");
		stringSqlQuery.append(" select distinct ca.id_oper ");
		stringSqlQuery.append(" from det_cobros dc "); 
		stringSqlQuery.append(" inner join cobros_amortizacion ca on ");
		stringSqlQuery.append(" trunc(dc.fecha_aplicacion)= trunc(:cfecha) ");
		stringSqlQuery.append("  and ca.id_Det_cobro = dc.id_Det_cobro  ");
		stringSqlQuery.append(" )c ");
		stringSqlQuery.append(" inner join detalle_cartera dc on dc.id_oper = c.id_oper ");
		stringSqlQuery.append(" inner join fmatf_t_historico_cartera hc on hc.activa = 'S' ");
		stringSqlQuery.append(" and dc.id_cobranza = hc.id_cobranza ");
		stringSqlQuery.append(" left join saldos_impagados si on si.id_oper = dc.id_oper ");
		stringSqlQuery.append(" where nvl(si.saldos_impagados,0) = 0 ");
		stringSqlQuery.append(" ) dc ");
		stringSqlQuery.append(" inner join rel_detalle_cartera rdc on rdc.id_oper = dc.id_oper ");
		stringSqlQuery.append(" inner join fmatf_t_historico_cartera hc on hc.activa = 'S' ");
		stringSqlQuery.append(" and hc.id_cobranza = rdc.id_cobranza ");
		stringSqlQuery.append(" inner join acciones_cobranza ac on ac.id_actividad_cobranza = 1 ");
		stringSqlQuery.append(" and ac.id_rel_detalle_cartera = rdc.id_rel_detalle_cartera ");
	}
	
	
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
	}
	
	
	protected void addOptionalParameters(Query query) {
		query.setParameter("cfecha", cfecha);
	}
	
	
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
	}

	
	protected void addEntidad(SQLQuery query) {
		query.addEntity(AccionesCobranza.class);
	}

}
