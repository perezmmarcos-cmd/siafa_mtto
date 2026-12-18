package finanmadrid.persistencia.filters.procesos.cierre;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.VwBitacora;

/**
 * 
 * @author amarroqu
 *
 */
public class ProcesosDeCierreSqlFilter extends SqlFilter {

	

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select cp.id_proceso, cp.descripcion ");
		stringSqlQuery.append(", c.fecha_contable ultima_ejecucion ");
		stringSqlQuery.append(", 'S' ejecutable "); 
	    
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from cat_procesos cp ");  
	    stringSqlQuery.append("left join ( ");
			stringSqlQuery.append("select tr.id_proceso, max(co.fecha_contable) fecha_contable ");
			stringSqlQuery.append("from asientos_contables ac "); 
			stringSqlQuery.append("inner join contabilidad co on ac.id_contabilidad = co.id_contabilidad ");
			stringSqlQuery.append("inner join cat_periodos_contables pc on pc.id_periodo = co.id_periodo and pc.abierto = :estatusPeriodo "); 
			stringSqlQuery.append("inner join cat_transacciones tr on ac.id_transaccion = tr.id_transaccion ");
			stringSqlQuery.append("group by tr.id_proceso ");
			stringSqlQuery.append(") c on cp.id_proceso = c.id_proceso ");
		stringSqlQuery.append("where cp.id_proceso in (3, 4, 6, 7, 8, 11, 13, 16) ");
		stringSqlQuery.append("order by cp.id_proceso ");
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("estatusPeriodo", SiafaConstantes.ACTIVO);
		
	}


	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
	}


	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(VwBitacora.class);
	}

}
