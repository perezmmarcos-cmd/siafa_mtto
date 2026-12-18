/**
 * 
 */
package finanmadrid.persistencia.dml.bitacoras;

import org.hibernate.Query;

import finanmadrid.persistencia.dml.Inserter;

/**
 * @author AMARROQUIN
 *
 */
public class BitEstatusCarteraInserter extends Inserter {

	
	public BitEstatusCarteraInserter() {
		super();
	}
	
	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.dml.Inserter#addInsert(java.lang.StringBuilder)
	 */
	@Override
	protected void addInsert(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("insert into FMATF_T_BIT_ESTATUS_CARTERA  "); 
	}

	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.dml.Inserter#addProjetion(java.lang.StringBuilder)
	 */
	@Override
	protected void addProjetion(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select rownum, b.id_periodo, b.id_oper "); 
		stringSqlQuery.append(", case when b.p_traspaso_vencido is not null then  1  "); 
		stringSqlQuery.append("       when b.p_traspaso_vigente is not null then  2 "); 
		stringSqlQuery.append("       else null end id_estatus_anterior "); 
		stringSqlQuery.append(", case when b.p_traspaso_vencido is not null then  2 "); 
		stringSqlQuery.append("       when b.p_traspaso_vigente is not null then  1 "); 
		stringSqlQuery.append("       else null end id_estatus_posterior "); 
		stringSqlQuery.append(",   b.fecha_contable      "); 
		
		
	}

	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.dml.Inserter#addUniverse(java.lang.StringBuilder)
	 */
	@Override
	protected void addUniverse(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from ( "); 
		stringSqlQuery.append("      select ac.id_oper, co.id_periodo, co.fecha_contable "); 
		stringSqlQuery.append("      , max(case when ac.id_transaccion in (245,248,254) and ac.reverso = 1 then co.id_periodo else null end) p_traspaso_vencido  "); 
		stringSqlQuery.append("      , max(case when ct.id_proceso = 13 and ac.reverso = 1 then co.id_periodo else null end) p_traspaso_vigente        "); 
		stringSqlQuery.append("      from contabilidad co  "); 
		stringSqlQuery.append("      inner join asientos_contables ac on co.id_contabilidad = ac.id_contabilidad   "); 
		stringSqlQuery.append("      inner join cat_transacciones ct on ac.id_transaccion = ct.id_transaccion   "); 
		stringSqlQuery.append("      inner join operaciones op on ac.id_oper = op.id_oper  "); 
		stringSqlQuery.append("      inner join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper and po.cve_status in (7,8,19,20,23,25,9,18,21) "); 
		stringSqlQuery.append("      inner join Fmatf_t_Cat_Propietario cp on op.id_propietario = cp.id_propietario   "); 
		stringSqlQuery.append("      left join vw_fecha_periodo_conta vfpc on co.id_periodo = vfpc.ID_PERIODO                  "); 
		stringSqlQuery.append("      where ac.id_cuenta in (13120200,13533200,13120100,13530300,13190500,13720200,13190800,13720100,14080200,14080201,51400000)  "); 
		stringSqlQuery.append("      and (ac.id_transaccion in (245,248,254) or ct.id_proceso = 13)  "); 
		stringSqlQuery.append("      group by ac.id_oper, co.id_periodo, co.fecha_contable "); 
		stringSqlQuery.append("      having  max(case when ac.id_transaccion in (245,248,254) and ac.reverso = 1 then co.id_periodo else null end) is not null "); 
		stringSqlQuery.append("      or max(case when ct.id_proceso = 13 and ac.reverso = 1 then co.id_periodo else null end) is not null "); 
		stringSqlQuery.append("      order by ac.id_oper, co.id_periodo, co.fecha_contable "); 
		stringSqlQuery.append(") b ");
		
	}

	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.dml.Inserter#addOptionalRestriccions(java.lang.StringBuilder)
	 */
	@Override
	protected void addOptionalRestriccions(StringBuilder stringSqlQuery) {
		
	}

	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.dml.Inserter#addOptionalParameters(org.hibernate.Query)
	 */
	@Override
	protected void addOptionalParameters(Query query) {
	}

}
