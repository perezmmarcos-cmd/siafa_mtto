package finanmadrid.persistencia.filters.reportes;
/***
 * @author jeanvega
 **/
 
 
import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportesCIBanco.ReestructuraBIBM;

public class ReporteReestructurasNRSqlFilter extends SqlFilter {
	private Long 	periodo;
	private int 	propietario;
	private String 	fechaAnt;
	private String 	fechaAct;
	
	public ReporteReestructurasNRSqlFilter(Long periodo, int propietario, String fechaAnt, String fechaAct){
		this.periodo = periodo;
		this.propietario = propietario;
		this.fechaAnt = fechaAnt;
		this.fechaAct = fechaAct;
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(ReestructuraBIBM.class);
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
	}

	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("fechaAnt", fechaAnt);
		query.setParameter("fechaAct", fechaAct);
		query.setParameter("propietario", propietario);
	}


	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" select op.numero_contrato folio_credito, ");
		stringSqlQuery.append("        TO_CHAR(TRUNC(nf.fecha_activacion),'yyyy/MM/dd') fecha_reestructura,  ");
		stringSqlQuery.append("        '200' tipo_reestructura, ");
		stringSqlQuery.append("        '0.0' monto_cqc, ");
		stringSqlQuery.append("        '0.0' monto_bd, ");
		stringSqlQuery.append("        TO_CHAR(rr.importe_financiado,'fm9999999990.00') monto_reestructura, ");
		stringSqlQuery.append("        nf.numero_contrato nuevo_folio ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" from operaciones op ");
		stringSqlQuery.append(" inner join fmatf_t_rel_reestructurados rr on rr.id_oper = op.id_oper ");
		stringSqlQuery.append(" inner join prospecto_operaciones po on po.id_pros_oper = op.id_pros_oper "); 
		stringSqlQuery.append(" left join ( ");
		stringSqlQuery.append("           select oo.numero_contrato, oo.id_pros_oper, oo.fecha_activacion ");
		stringSqlQuery.append("           from operaciones oo ");
		stringSqlQuery.append(" ) nf on nf.id_pros_oper = rr.id_pros_oper  ");
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" where TRUNC(nf.fecha_activacion) between TO_DATE(:fechaAnt,'dd/mm/yyyy') and TO_DATE(:fechaAct,'dd/mm/yyyy') and op.id_propietario = :propietario ");
	}
	

}
