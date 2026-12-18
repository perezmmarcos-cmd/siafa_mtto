package finanmadrid.persistencia.filters.solicitud.estadisticas;

import java.util.List;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.DatosPerNiveles;
import finanmadrid.persistencia.pojo.Operaciones;

/**
 * Regresa el capital pendiente despues del ultimo recibo pagado.
 * 
 * @author amarroqu
 */
public final class SaldosPendientesSqlFilter extends SqlFilter {

	
	private List<Long> personasList;
	private Long idProsOper;
	private Operaciones operacion;
	private Operaciones[] operacionesArray;
	private boolean incluye;
	private Long[] estatusOperacionArray;
	private DatosPerNiveles preescriptor;
	
	public SaldosPendientesSqlFilter(final Long idProsOper) {
		super();
		this.idProsOper = idProsOper;
	}
	
	public SaldosPendientesSqlFilter(final List<Long> personasList) {
		super();
		this.personasList = personasList;
	}
	
	public SaldosPendientesSqlFilter(final Long idProsOper, final Long... estatusOperacion) {
		super();
		this.idProsOper = idProsOper;
		this.estatusOperacionArray = estatusOperacion;
	}
	
	public SaldosPendientesSqlFilter(final Operaciones operaciones, final Long... estatusOperacion) {
		super();
		this.operacion = operaciones;
		this.estatusOperacionArray = estatusOperacion;
	}
	
	public SaldosPendientesSqlFilter(final Operaciones[] operacionesArray, final Long... estatusOperacion) {
		super();
		this.operacionesArray = operacionesArray;	
		this.estatusOperacionArray = estatusOperacion;
	}
	
	public SaldosPendientesSqlFilter(final List<Long> personasList, final Long... estatusOperacionList) {
		super();
		this.personasList = personasList;
		this.estatusOperacionArray = estatusOperacionList;
	}

	public SaldosPendientesSqlFilter(final DatosPerNiveles preescriptor, final boolean incluye, final Long... estatusOperacion) {
		super();
		this.preescriptor = preescriptor;
		this.incluye = incluye; 
		this.estatusOperacionArray = estatusOperacion;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select nvl(sum(v.capital_exigible),0) ");
	}

	
	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from vw_insolvencias v ");
		stringSqlQuery.append("left outer join operaciones op on v.id_oper = op.id_oper ");
		stringSqlQuery.append("left outer join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper ");
		
		
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		
		String sql = "where "; 
		if (idProsOper != null) {
			stringSqlQuery.append(sql+ "po.id_pros_oper = :idProsOper ");
			sql = "and ";
		}
		if (operacion != null){
			stringSqlQuery.append(sql+ "op.id_oper = :idOper ");
			sql = "and ";			
		}
		if (operacionesArray != null && operacionesArray.length > 0) {
			stringSqlQuery.append(sql+ "op.id_oper in (:operacionesArray) ");
			sql = "and ";
		}
		if (personasList != null) {
			stringSqlQuery.append(sql+ "op.rfc in (:personasList) ");
			sql = "and ";
		}
		if (preescriptor != null) {
			stringSqlQuery.append(sql+ "po.id_datos_per_nivel = :preescriptor ");
			sql = "and ";
		}
		if (estatusOperacionArray != null && estatusOperacionArray.length > 0) {
			if (incluye){
				stringSqlQuery.append(sql+ "po.cve_status in (:estatusOperacionArray) ");
			} else {
				stringSqlQuery.append(sql+ "po.cve_status not in (:estatusOperacionArray) ");
			}
		}
		
	}

	@Override
	protected void addOptionalParameters(Query query) {
		if (idProsOper != null) {
			query.setParameter("idProsOper", idProsOper);
		}
		if (operacion != null){
			query.setParameter("operaciones", operacion.getIdOper());
		}
		if (operacionesArray != null && operacionesArray.length > 0) {
			query.setParameterList("operacionesArray", operacionesArray);
		}
		if (personasList != null) {
			query.setParameterList("personasList", personasList);
		}
		if (preescriptor != null) {
			query.setParameter("preescriptor", preescriptor.getIdDatosPerNivel());
		}
		if (estatusOperacionArray != null && estatusOperacionArray.length > 0) {
			query.setParameterList("estatusOperacionArray", estatusOperacionArray);
		}
		
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		
	}
	
//	@Override
//	protected void addProjection(DetachedCriteria dc) {}
//	
//	@Override
//	protected void addRequiredRestrictions(DetachedCriteria dc) {
//		dc.createAlias("operaciones", "op");
//		dc.createAlias("op.prospectoOperaciones", "po");
//	}
//	
//	@Override
//	protected void addOptionalRestrictions(DetachedCriteria dc) {
//		if (idProsOper != null) {
//			dc.add(Restrictions.eq("po.idProsOper", idProsOper));
//		}
//		if (operaciones != null){
//			dc.add(Restrictions.eq("operaciones", operaciones));
//		}
//		if (operacionesArray != null && operacionesArray.length > 0) {
//			dc.add(Restrictions.in("operaciones", operacionesArray));
//		}
//		if (personasList != null) {
//			dc.add(Restrictions.in("po.rfc", personasList));
//		}
//		if (preescriptor != null) {
//			dc.add(Restrictions.eq("po.datosPerNiveles", preescriptor));
//		}
//		if (estatusOperacionArray != null && estatusOperacionArray.length > 0) {
//			if (incluye){
//				dc.add(Restrictions.in("po.catStatusOperacion.cveStatus", estatusOperacionArray));
//			} else {
//				dc.add(Restrictions.not(Restrictions.in("po.catStatusOperacion.cveStatus", estatusOperacionArray)));
//			}
//		}
//	}

}
