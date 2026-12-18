package finanmadrid.persistencia.filters.operaciones;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.Operaciones;

/**
 * 
 * @author amarroqu
 */
public class OperacionesSqlFilter extends SqlFilter {
	private Long idPersona;

	public OperacionesSqlFilter(final Long idPersona) {
		super();
		this.idPersona = idPersona;
	}
	
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" select op.* ");
		// No se optienen los siguientes resultados por que resilta en query´s inecesarios para el proposito INICIAL del filter. Este criterio puede ser modificado
//		stringSqlQuery.append(", p.id_pros_oper ID_PROS_OPER "); 
//		stringSqlQuery.append(",null NUMERO_CONTRATO ");
//		stringSqlQuery.append(",null POLIZA ");
//		stringSqlQuery.append(",null REFERENCIA_UNICA ");
//		stringSqlQuery.append(",null FECHA_FIRMA ");
//		stringSqlQuery.append(",null FECHA_PAGO ");
//		stringSqlQuery.append(",null FECHA_ACTIVACION ");
//		stringSqlQuery.append(",null MENSUALIDAD ");
//		stringSqlQuery.append(",null COMISION_CEDIDA ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {		
		stringSqlQuery.append("from prospecto p ");
		stringSqlQuery.append("left outer join operaciones op on p.id_pros_oper = op.id_pros_oper ");
		stringSqlQuery.append("where p.tipo_persona = 1 ");
		stringSqlQuery.append("and p.tipo_accesorio = 4 ");
		stringSqlQuery.append("and p.id_rol in (1,2) ");
		stringSqlQuery.append("and op.id_oper is not null ");
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		if(idPersona != null) {
			stringSqlQuery.append("and p.id_persona = :idPersona ");
		}
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		if(idPersona != null) {
			query.setParameter("idPersona",idPersona);
		}
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(Operaciones.class);
	}
	
}
