package finanmadrid.persistencia.filters.consultas;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlDatosOperacionCAT;

/**
 * Regresa datos requeridos para calculo del CAT
 * 
 * 
 * 
 * @author AMARROQUIN
 *
 */
public class DatosOperacionCATSqlFilter extends SqlFilter{
	private Long idOper;
	
	public DatosOperacionCATSqlFilter(Long idOper) {
		super();
		this.idOper = idOper;
	}


	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {

		stringSqlQuery.append("select op.id_oper ");
		stringSqlQuery.append(", vmf.monto monto_financiado ");
		stringSqlQuery.append(", ct.tasa_base tasa_base_interes ");
		stringSqlQuery.append(", ct.comision_apertura ");
		stringSqlQuery.append(", a.fecha_fin +1 primer_vencimiento ");
		stringSqlQuery.append(", me.mensualidades ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from operaciones op ");
		stringSqlQuery.append("inner join vw_monto_financiado_sin_iva vmf on  op.id_pros_oper = vmf.id_pros_oper ");
		stringSqlQuery.append("inner join vw_pros_vehiculo_cotizacion vpvc on op.id_pros_oper = vpvc.id_pros_oper ");
		stringSqlQuery.append("inner join cotizaciones cot on vpvc.id_cotizacion = cot.id_cotizacion ");
		stringSqlQuery.append("inner join condiciones_tarifa ct on cot.id_condicion = ct.id_condicion ");
		stringSqlQuery.append("left join amortizaciones a on op.id_oper = a.id_oper and a.numero_recibo = 1 ");
		
		stringSqlQuery.append("left join ( ");
		stringSqlQuery.append("		select am.id_oper ");
		stringSqlQuery.append("		, LISTAGG(am.mensualidad, '|') WITHIN GROUP (ORDER BY am.fecha_fin)  mensualidades ");
		stringSqlQuery.append("		from ( ");
		stringSqlQuery.append("        select a.id_oper,last_day(a.fecha_fin) fecha_fin ");
		stringSqlQuery.append("        , sum(a.amortizacion + a.extra + a.interes + nvl(m.penalizacion,0)+ nvl(vwccc.comision,0)) mensualidad ");
		stringSqlQuery.append("        from amortizaciones a ");
		stringSqlQuery.append("        left join ( ");
		stringSqlQuery.append("            select p.id_oper, p.aux_1 recibo, sum(cp.importe) penalizacion ");
		stringSqlQuery.append("            from penalizaciones p ");
		stringSqlQuery.append("            inner join cobros_penalizacion cp on p.id_penalizacion = cp.id_penalizacion ");
		stringSqlQuery.append("            group by p.id_oper, p.aux_1 ");
		stringSqlQuery.append("        ) m on a.id_oper = m.id_oper and a.numero_recibo = m.recibo ");
		stringSqlQuery.append("        left join vw_consulta_comision_carencia vwccc on vwccc.id_oper = a.id_oper and vwccc.recibo = a.numero_recibo ");
		stringSqlQuery.append("        group by a.id_oper,last_day(a.fecha_fin) ");
		stringSqlQuery.append("        order by a.id_oper,last_day(a.fecha_fin) ");
		stringSqlQuery.append("		) am ");
		stringSqlQuery.append("		group by am.id_oper ");
		stringSqlQuery.append(") me on op.id_oper = me.id_oper ");
		stringSqlQuery.append("where op.id_oper = :idOper ");
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("idOper", idOper);
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlDatosOperacionCAT.class);
	}
	
}
