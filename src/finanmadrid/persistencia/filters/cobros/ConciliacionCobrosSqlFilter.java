package finanmadrid.persistencia.filters.cobros;

import java.util.Date;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.model.nopersistente.SqlConciliacionCobros;
import finanmadrid.persistencia.filters.SqlFilter;


/**
 * 
 * @author AMARROQUIN
 *
 */
public class ConciliacionCobrosSqlFilter extends SqlFilter {
	
	private Date fecha;
	
	public ConciliacionCobrosSqlFilter(Date fecha) {
		super();
		this.fecha = fecha;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select c.id_cobro, c.aud_fecha fecha_auditoria, c.id_banco, c.id_tipo_cobro ");
		stringSqlQuery.append(", cb.descripcion banco ");
		stringSqlQuery.append(", c.archivo ");
		stringSqlQuery.append(", count (dc.id_det_cobro) cobros_cargados ");
		stringSqlQuery.append(", sum (case when dc.fecha_aplicacion is not null then 1 else 0 end) cobros_aplicados ");
		stringSqlQuery.append(", sum (nvl(dc.imp_cobro,0)) saldo_cargado ");
		stringSqlQuery.append(", sum (nvl(cbr.aplicado,0) + nvl(cbr.aplicado_moras,0)) saldo_aplicado ");
		stringSqlQuery.append(", sum (nvl(conta.saldo_contabilidad,0)) saldo_aplicado_conta ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from Cobros c  ");
		stringSqlQuery.append("inner join cat_bancos cb on c.id_banco = cb.id_banco ");
		stringSqlQuery.append("inner join det_Cobros dc on c.id_cobro = dc.id_cobro ");
		stringSqlQuery.append("left join ( ");
		stringSqlQuery.append("	  select ac.referencia, sum(case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe end) saldo_contabilidad ");
		stringSqlQuery.append("	  from asientos_contables ac ");
		stringSqlQuery.append("	  inner join contabilidad c on c.id_contabilidad = ac.id_contabilidad ");
		stringSqlQuery.append("	  inner join cat_transacciones ct on ac.id_transaccion = ct.id_transaccion and ct.id_proceso = 2 ");
		stringSqlQuery.append("	  inner join cat_cuentas_contables ccc on ac.id_cuenta = ccc.id_cuenta and ccc.id_banco is not null ");
		stringSqlQuery.append("	  group by ac.referencia     ");
		stringSqlQuery.append(") conta on dc.id_det_cobro = conta.referencia ");
		stringSqlQuery.append("left join ( ");
		stringSqlQuery.append("         select dc.id_det_cobro ");
		stringSqlQuery.append("        , sum(nvl(ca.amortizacion,0) + nvl(ca.interes,0)  + nvl(ca.iva,0)) aplicado ");
		stringSqlQuery.append("        , sum(nvl(pe.aplicado_moras,0)) aplicado_moras ");		
		stringSqlQuery.append("        from det_cobros dc  ");
		stringSqlQuery.append("        inner join cobros c on dc.id_cobro = c.id_cobro ");
		stringSqlQuery.append("        left join cobros_amortizacion ca on dc.id_det_cobro = ca.id_det_cobro ");
		stringSqlQuery.append("        left join ( ");
		stringSqlQuery.append("            select cp.id_det_cobro, p.id_oper, p.aux_1 numero_recibo ");
		stringSqlQuery.append("            , sum(nvl(cp.importe,0) + nvl(cp.iva,0)) aplicado_moras ");
		stringSqlQuery.append("            from penalizaciones p  ");
		stringSqlQuery.append("            left join cobros_penalizacion cp on p.id_penalizacion = cp.id_penalizacion ");
		stringSqlQuery.append("            group by cp.id_det_cobro,p.id_oper, p.aux_1 ");
		stringSqlQuery.append("        ) pe on ca.id_det_cobro = pe.id_det_cobro and  ca.id_oper = pe.id_oper and ca.numero_recibo = pe.numero_recibo ");
		stringSqlQuery.append("        group by dc.id_det_cobro         ");
		stringSqlQuery.append("    ) cbr on dc.id_det_cobro = cbr.id_det_cobro ");
		
		
		stringSqlQuery.append("where (dc.id_tipo_aplicacion_cobro in (1,2,3,4,6,11,12) or dc.fecha_aplicacion is null) ");
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("and  trunc(c.fecha_Carga) = trunc(:fecha) ");
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("fecha", fecha);
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("group by c.id_cobro, c.aud_fecha , c.id_banco, c.id_tipo_cobro, cb.descripcion, c.archivo ");
		stringSqlQuery.append("order by c.aud_fecha ");
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlConciliacionCobros.class);		
	}

}
