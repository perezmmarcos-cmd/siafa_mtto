package finanmadrid.persistencia.filters.operaciones;

import java.util.Date;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.constantes.ConstantesContable;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlDatosOperacion;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class OperacionesLiquidadasFilter  extends SqlFilter {

	
	private final Date fechaInicio;
	private final Date fechaFin;
	
	
	public OperacionesLiquidadasFilter(Date fechaInicio, Date fechaFin) {
		super();
		this.fechaInicio = fechaInicio;
		this.fechaFin = fechaFin;
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.SqlFilter#addProjection(java.lang.StringBuilder)
	 */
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
		stringSqlQuery.append("left join ( ");
		stringSqlQuery.append("		select dc.referencia ");
		stringSqlQuery.append("		, max(c.fecha_cobro) fecha_liq ");
		stringSqlQuery.append("		, max(dc.imp_cobro) keep (dense_rank last order by c.fecha_cobro) monto ");
		stringSqlQuery.append("		from cobros c ");
		stringSqlQuery.append("		inner join det_cobros dc on c.id_cobro = dc.id_cobro ");
		stringSqlQuery.append("		inner join cobros_amortizacion ca on dc.id_det_cobro = ca.id_det_cobro ");
		stringSqlQuery.append("		group by dc.referencia ");
		stringSqlQuery.append(") Co On Op.Referencia_Unica = Co.Referencia ");

	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.SqlFilter#addOptionalRestrictions(java.lang.StringBuilder)
	 */
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("where Po.Cve_Status In (:liquidados) ");
		stringSqlQuery.append("and trunc(co.fecha_liq) between trunc(:fechaInicio) and trunc(:fechaFin) ");		
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.SqlFilter#addOptionalParameters(org.hibernate.Query)
	 */
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameterList("liquidados", ConstantesContable.LIQUIDADOS);
		query.setParameter("fechaInicio", fechaInicio);
		query.setParameter("fechaFin", fechaFin);
		
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.SqlFilter#addGrouping(java.lang.StringBuilder)
	 */
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("group by op.id_oper ");
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.SqlFilter#addEntidad(org.hibernate.SQLQuery)
	 */
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlDatosOperacion.class);
	}
	
	
}
