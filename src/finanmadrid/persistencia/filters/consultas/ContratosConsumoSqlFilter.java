package finanmadrid.persistencia.filters.consultas;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlConsultaContratosConsumo;

/**
 * @since 18/05/2017
 * @version 1.0.0
 * @author MCHAVEZ
 */
public class ContratosConsumoSqlFilter extends SqlFilter {

	private String periodo;
	
	public ContratosConsumoSqlFilter() {
		super();
	}

	public ContratosConsumoSqlFilter(String periodo) {
		this.periodo = periodo;
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlConsultaContratosConsumo.class);
		
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
	}

	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("periodo", periodo);
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("where po.cve_status in (7,8,19,20,23,25) and op.id_tipo_cartera = 1 and op.id_propietario = 1 ");
		stringSqlQuery.append("and op.fecha_activacion < TO_DATE(:periodo,'dd/mm/yyyy') and vpf.ID_ROL = 1 ");
		stringSqlQuery.append("group by vpf.id_persona ");
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select 2425 IDENTIFICADOR, ");
		stringSqlQuery.append("min (op.numero_contrato) CONTRATO, ");
		stringSqlQuery.append("vpf.ID_PERSONA ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from operaciones op ");
		stringSqlQuery.append("inner join prospecto_operaciones po on po.id_pros_oper = op.id_pros_oper  ");
		stringSqlQuery.append("inner join vw_prospectos_fisicos vpf on vpf.ID_PROS_OPER = po.id_pros_oper ");
		
	}

	
	
}
