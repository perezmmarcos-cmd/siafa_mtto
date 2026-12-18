package finanmadrid.persistencia.filters.reportes.contabilidad;
/***
 * @author jeanvega
 **/
import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.contabilidad.SqlCifrasConceptos;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class CifrasCobrosXConceptosSqlFilter extends SqlFilter {
	
	private Long periodo;
	private Propietario propietario;
	
	public CifrasCobrosXConceptosSqlFilter(Long periodo, Propietario propietario){
		this.periodo = periodo;
		this.propietario = propietario;
	}
	

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" select to_number(op.numero_contrato) contrato ");
		stringSqlQuery.append(" , op.fecha_activacion ");
		stringSqlQuery.append(" , cso.descripcion estatus ");
		stringSqlQuery.append(" , sum(nvl(case when  ac.id_cuenta in (51400000)  then case ac.naturaleza when 'C' then ac.importe else -ac.importe  end else 0 end,0)) prov_interes ");
		stringSqlQuery.append(" , sum(nvl(case when  ac.id_cuenta in (13120200,13120100,13533200,13530300) and ct.id_proceso = 2 then case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe  end else 0 end,0)) capital ");
		stringSqlQuery.append(" , sum(nvl(case when  ac.id_cuenta in (13190500,13720200,13190800,13720100,51400000)  and ct.id_proceso = 2 then case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe  end else 0 end,0)) interes ");    
		stringSqlQuery.append(" , sum(nvl(case when (ac.id_cuenta in (14030002,14030100,14030200,14040200) or (ac.id_cuenta in (24030804,24030806) and ac.id_transaccion = 225))  and ct.id_proceso = 2 then case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe  end else 0 end,0)) IVA ");
		stringSqlQuery.append(" , sum(nvl(case when  ac.id_cuenta in (24030806)  and ct.id_proceso = 2 then case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe  end else 0 end,0)) c_24030806 ");
		stringSqlQuery.append(" , sum(nvl(case when  ac.id_cuenta in (51420000,51460000)  and ct.id_proceso = 2 then case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe  end else 0 end,0)) c_51420000 ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" from asientos_contables ac ");
		stringSqlQuery.append(" inner join operaciones op on ac.id_oper = op.id_oper and op.id_propietario in (:propietario) " );
		stringSqlQuery.append(" inner join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper ");
		stringSqlQuery.append(" inner join cat_status_operacion cso on po.cve_status = cso.cve_status ");
		stringSqlQuery.append(" inner join contabilidad c on ac.id_contabilidad = c.id_contabilidad and c.id_periodo = :periodo "); 
		stringSqlQuery.append(" inner join cat_transacciones ct on ac.id_transaccion = ct.id_transaccion and ct.id_proceso in (6,2) ");
		stringSqlQuery.append(" where ac.id_cuenta in (51400000,13120200,13120100,13533200,13530300,13190800,13190500,13720100,14030002,14030100,14030200,24030806,51420000,51460000,24030804) ");
		
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		
	}

	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("periodo", periodo);
		query.setParameterList("propietario", propietario.getClavesCatalogo());
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" group by to_number(op.numero_contrato), op.fecha_activacion, cso.descripcion ");
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlCifrasConceptos.class);
	}

}
