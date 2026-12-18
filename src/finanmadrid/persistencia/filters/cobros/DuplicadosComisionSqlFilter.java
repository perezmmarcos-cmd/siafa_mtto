package finanmadrid.persistencia.filters.cobros;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlDatosEliminaComi;

public class DuplicadosComisionSqlFilter extends SqlFilter {
	
	private String contratos;

	public DuplicadosComisionSqlFilter(String contratos) {
		super();
		this.contratos = contratos;
	}

	public DuplicadosComisionSqlFilter() {
		super();
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" select ");
		stringSqlQuery.append(" rownum indice, ");
		stringSqlQuery.append(" id_oper, ");
		stringSqlQuery.append(" numero_recibo recibo, ");
		stringSqlQuery.append(" conteo id_pros_oper ");
		stringSqlQuery.append(" from ( ");
		stringSqlQuery.append(" SELECT ");
		stringSqlQuery.append(" o.id_oper, ");
		stringSqlQuery.append(" rp.numero_recibo, ");
		stringSqlQuery.append(" count(*) conteo ");
		stringSqlQuery.append(" FROM      operaciones                     o ");
		stringSqlQuery.append(" INNER JOIN prospecto_operaciones          po  ON  o.id_pros_oper    =  po.id_pros_oper ");
		stringSqlQuery.append(" AND  po.cve_status    IN  (7,8,19) ");
		stringSqlQuery.append(" INNER JOIN vw_pros_vehiculo_cotizacion   pvc  ON  o.id_pros_oper    =  pvc.id_pros_oper ");
		stringSqlQuery.append(" INNER JOIN cotizaciones                   co  ON  pvc.id_cotizacion =  co.id_cotizacion ");
		stringSqlQuery.append(" AND  co.domiciliado    =  'S' ");
		stringSqlQuery.append(" AND  id_banco IS NOT NULL ");
		stringSqlQuery.append(" AND  cve_tipo_cuenta IS NOT NULL ");
		stringSqlQuery.append(" INNER JOIN vw_recibos_pendientes          rp  ON  o.id_oper         =  rp.id_oper ");
		stringSqlQuery.append(" group by  o.id_oper, ");
		stringSqlQuery.append(" rp.numero_recibo ");
		stringSqlQuery.append(" having count(*) > 1 ");
		stringSqlQuery.append(" ) ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		
		
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {

	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlDatosEliminaComi.class);		
	}

}
