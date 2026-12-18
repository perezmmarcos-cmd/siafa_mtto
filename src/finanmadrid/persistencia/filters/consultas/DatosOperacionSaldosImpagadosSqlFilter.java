package finanmadrid.persistencia.filters.consultas;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlDatosOperacionSaldosImpagados;

public class DatosOperacionSaldosImpagadosSqlFilter extends SqlFilter{
		private Long idOper;
		
	public DatosOperacionSaldosImpagadosSqlFilter(Long idOper) {
			super();
			this.idOper = idOper;
	}

	public DatosOperacionSaldosImpagadosSqlFilter() {
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlDatosOperacionSaldosImpagados.class);
	
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
	}

	@Override
	protected void addOptionalParameters(Query query) {
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" id_Oper ");
		stringSqlQuery.append(" , saldo saldos_Impagados ");
		stringSqlQuery.append(" , recibos recibos_Impagados ");
		stringSqlQuery.append(" , ria num_Recibo_Ria ");
		stringSqlQuery.append(" ,fecha_fin+1 Fecha_Impagado  ");
		stringSqlQuery.append(" from  ");
		stringSqlQuery.append(" ( ");
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" si.id_oper ");
		stringSqlQuery.append(" , (sum(si.amortiza) + sum(si.pena)) - (sum(si.cobro_amortiza) + sum(si.cobro_pena)) saldo ");
		stringSqlQuery.append(" , count(si.numero_recibo) recibos ");
		stringSqlQuery.append(" , min(si.numero_recibo) ria  ");
		stringSqlQuery.append(" , min(si.fecha_fin) fecha_fin ");
		stringSqlQuery.append(" from  ");
		stringSqlQuery.append(" (  ");
		stringSqlQuery.append(" select a.id_oper ");
		stringSqlQuery.append(" , a.numero_recibo ");
		stringSqlQuery.append(" , a.amortizacion + a.extra + a.interes + a.iva amortiza ");
		stringSqlQuery.append(" , nvl(cobro_amortizacion,0) + nvl(cobro_interes,0) + nvl(cobro_iva,0) cobro_amortiza ");
		stringSqlQuery.append(" , nvl(p.importe,0) + nvl(p.iva,0) pena, nvl(cobro_pena,0) + nvl(cobro_iva_pena,0) cobro_pena ");
		stringSqlQuery.append(" , a.fecha_fin   ");
		stringSqlQuery.append(" from amortizaciones a  ");
		stringSqlQuery.append(" inner join operaciones o on a.id_oper = o.id_oper  ");
		stringSqlQuery.append(" inner join prospecto_operaciones po on o.id_pros_oper = po.id_pros_oper   ");
		stringSqlQuery.append(" left join  ");
		stringSqlQuery.append(" (  ");
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" ca.id_oper ");
		stringSqlQuery.append(" , ca.numero_recibo ");
		stringSqlQuery.append(" , sum(ca.amortizacion) cobro_amortizacion ");
		stringSqlQuery.append(" , sum(ca.interes) cobro_interes ");
		stringSqlQuery.append(" , sum(ca.iva) cobro_iva  ");
		stringSqlQuery.append(" from cobros_amortizacion ca  ");
		stringSqlQuery.append(" inner join amortizaciones a on ca.id_oper = a.id_oper and ca.numero_recibo = a.numero_recibo  ");
		stringSqlQuery.append(" inner join det_cobros dc ON ca.id_det_cobro = dc.id_det_cobro and dc.id_tipo_aplicacion_cobro  ");
		stringSqlQuery.append(" in ( 1, 2, 3, 4, 5, 6, 10, 11, 12)  ");
		stringSqlQuery.append(" group by ca.id_oper, ca.numero_recibo  ");
		stringSqlQuery.append(" )cca on cca.id_oper = a.id_oper and cca.numero_recibo = a.numero_recibo  ");
		stringSqlQuery.append(" left join penalizaciones p on p.id_oper = a.id_oper and p.aux_1 = a.numero_recibo  ");
		stringSqlQuery.append(" left join  ");
		stringSqlQuery.append(" (  ");
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" p.id_oper ");
		stringSqlQuery.append(" , max(p.id_penalizacion) id_penalizacion ");
		stringSqlQuery.append(" , aux_1 numero_recibo ");
		stringSqlQuery.append(" , sum(cp.importe) cobro_pena ");
		stringSqlQuery.append(" , sum(cp.iva) cobro_iva_pena  ");
		stringSqlQuery.append(" from penalizaciones p  ");
		stringSqlQuery.append(" left join cobros_penalizacion cp on cp.id_penalizacion = p.id_penalizacion  ");
		stringSqlQuery.append(" inner join det_cobros dc on dc.id_det_cobro = cp.id_det_cobro and dc.id_tipo_aplicacion_cobro in ( 1, 2, 3, 4, 5, 6, 10, 11, 12)  ");
		stringSqlQuery.append(" group by p.id_oper, aux_1  ");
		stringSqlQuery.append(" )ccp on ccp.id_penalizacion = p.id_penalizacion  ");
		stringSqlQuery.append(" where ( round(a.amortizacion + a.extra + a.interes + a.iva ,1)> round(nvl(cobro_amortizacion, 0) + round(nvl(cobro_interes, 0) + nvl(cobro_iva, 0),1)) )  ");
		stringSqlQuery.append(" and fecha_fin + 1 < sysdate  ");
		stringSqlQuery.append(" ) si   ");
		stringSqlQuery.append(" where si.id_oper = "+getIdOper()+"  group by si.id_oper  ");
		stringSqlQuery.append(" ) ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		
	}

	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}
	
}
