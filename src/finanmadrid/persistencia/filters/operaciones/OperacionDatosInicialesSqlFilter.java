package finanmadrid.persistencia.filters.operaciones;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlDatosOperacion;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class OperacionDatosInicialesSqlFilter extends SqlFilter {
	
	private Long idOper; 
	private Long[] idPropietarioArray;
	private Long[] idEstatusArray;
	
	public OperacionDatosInicialesSqlFilter(Long idOper) {
		this.idOper = idOper;
	}

	public OperacionDatosInicialesSqlFilter(Long[] idPropietarioArray, Long[] idEstatusArray) {
		this.idPropietarioArray = idPropietarioArray;
		this.idEstatusArray = idEstatusArray;
	}
	
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
	
		stringSqlQuery.append("select op.id_oper ");
		stringSqlQuery.append(", max(ci.valor) tasa_iva   ");
		stringSqlQuery.append(", max(ct.tasa_base/100) tasa_interes ");
		stringSqlQuery.append(", max(c.plazo) plazo ");
		stringSqlQuery.append(", max(op.mensualidad) mensualidad ");
		stringSqlQuery.append(", SUM(case when  coa.id_accesorio_financiado not in (2,3,4,8) then t.monto else 0.0 end ) principal  ");
		stringSqlQuery.append(", SUM(case when  coa.id_accesorio_financiado in (3,8) then t.monto else 0.0 end ) SEGURO_AUTO  ");
		stringSqlQuery.append(", SUM(case when  coa.id_accesorio_financiado = 2 then t.monto else 0.0 end ) SEGURO_VIDA  ");
		stringSqlQuery.append(", SUM(case when  coa.id_accesorio_financiado = 4 then t.monto else 0.0 end / (ci.valor + 1)) COMISION_APERTURA  ");
		stringSqlQuery.append(", SUM((case when  coa.id_accesorio_financiado = 4 then t.monto else 0.0 end / (ci.valor + 1))* ci.valor)  IVA_COMISION_APERTURA  ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from operaciones op ");
		stringSqlQuery.append("inner join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper ");
		stringSqlQuery.append("inner join vw_pros_vehiculo_cotizacion v on op.id_pros_oper = v.id_pros_oper ");
		stringSqlQuery.append("inner join residencia_movtos_cotizacion t on v.id_cotizacion = t.id_cotizacion and t.id_forma_liquidacion = 1 ");
		stringSqlQuery.append("inner join CAT_OPCIONES_ACCESORIOS coa on t.id_opcion_accesorio = coa.id_opcion_accesorio ");
		stringSqlQuery.append("inner join cotizaciones c on v.id_cotizacion = c.id_cotizacion ");
		stringSqlQuery.append("inner join condiciones_tarifa ct on c.id_condicion = ct.id_condicion ");
		stringSqlQuery.append("inner join cat_iva ci on c.cve_iva = ci.cve_iva ");
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		String aux = "where ";
		if (idOper != null) {
			stringSqlQuery.append(aux+" op.id_oper = :idOper ");
			aux = "and ";
		}
		
		if (idPropietarioArray != null && idPropietarioArray.length > 0) {
			stringSqlQuery.append(aux+" op.id_propietario in (:idPropietarioArray) ");
			aux = "and ";
		}
		
		if (idEstatusArray != null && idEstatusArray.length > 0) {
			stringSqlQuery.append(aux+" po.cve_status in (:idEstatusArray) ");			
		}
		
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		
		if (idOper != null) {
			query.setParameter("idOper", idOper);
		}
		
		if (idPropietarioArray != null && idPropietarioArray.length > 0) {
			query.setParameterList("idPropietarioArray", idPropietarioArray);
		}
		
		if (idEstatusArray != null && idEstatusArray.length > 0) {
			query.setParameterList("idEstatusArray", idEstatusArray);			
		}
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("group by op.id_oper ");
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlDatosOperacion.class);

	}

	

	
	
}
