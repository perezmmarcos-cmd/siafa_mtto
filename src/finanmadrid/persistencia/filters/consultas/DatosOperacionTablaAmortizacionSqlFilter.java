package finanmadrid.persistencia.filters.consultas;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlAmortizaciones;

public class DatosOperacionTablaAmortizacionSqlFilter extends SqlFilter{
	private Long idOper;
	
	public DatosOperacionTablaAmortizacionSqlFilter(Long idOper) {
		super();
		this.idOper = idOper;
	}


	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {

		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" a.id_oper                 		ID_OPER ");
		stringSqlQuery.append(" , a.numero_recibo         		NUMERO_RECIBO ");
		stringSqlQuery.append(" , ccp.id_penalizacion     		ID_PENALIZACION ");
		stringSqlQuery.append(" , cobro_amortizacion_in   		cobro_amortizacion_in");
		stringSqlQuery.append(" , cobro_interes_in        		cobro_interes_in ");
		stringSqlQuery.append(" , cobro_iva_in            		cobro_iva_in ");
		stringSqlQuery.append(" , cobro_amortizacion_out  		cobro_amortizacion_out");
		stringSqlQuery.append(" , cobro_interes_out       		cobro_interes_out  ");
		stringSqlQuery.append(" , cobro_iva_out           		cobro_iva_out ");
		stringSqlQuery.append(" , cobrado_pena_in         		cobrado_pena_in ");
		stringSqlQuery.append(" , cobrado_iva_pena_in     		cobrado_iva_pena_in ");
		stringSqlQuery.append(" , cobro_pena_out          		cobro_pena_out ");
		stringSqlQuery.append(" , cobro_iva_pena_out      		cobro_iva_pena_out ");
		stringSqlQuery.append(" , case when (cca.id_det_cobro is not null) and (ccp.id_det_cobro is not null)  ");
		stringSqlQuery.append(" then  ");
		stringSqlQuery.append(" case when cca.id_det_cobro > ccp.id_det_cobro  ");
		stringSqlQuery.append(" then cca.id_det_cobro else ccp.id_det_cobro end else  ");
		stringSqlQuery.append(" case when (cca.id_det_cobro is not null) then cca.id_det_cobro  ");
		stringSqlQuery.append(" else ccp.id_det_cobro end end   ID_DET_COBRO  ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {

		stringSqlQuery.append(" from amortizaciones a  ");
		stringSqlQuery.append(" left join  ");
		stringSqlQuery.append(" (  ");
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" ca.id_oper ");
		stringSqlQuery.append(" , ca.numero_recibo ");
		stringSqlQuery.append(" , max(dc.id_det_cobro) id_det_cobro ");
		stringSqlQuery.append(" , sum(case when c.fecha_cobro < a.fecha_fin+6 then ca.amortizacion else 0 end) cobro_amortizacion_in ");
		stringSqlQuery.append(" , sum(case when c.fecha_cobro < a.fecha_fin+6 then ca.interes else 0 end) cobro_interes_in ");
		stringSqlQuery.append(" , sum(case when c.fecha_cobro < a.fecha_fin+6 then ca.iva else 0 end) cobro_iva_in ");
		stringSqlQuery.append(" , sum(case when c.fecha_cobro >= a.fecha_fin+6 then ca.amortizacion else 0 end) cobro_amortizacion_out ");
		stringSqlQuery.append(" , sum(case when c.fecha_cobro >= a.fecha_fin+6 then ca.interes else 0 end) cobro_interes_out ");
		stringSqlQuery.append(" , sum(case when c.fecha_cobro >= a.fecha_fin+6 then ca.iva else 0 end) cobro_iva_out  ");
		stringSqlQuery.append(" from cobros_amortizacion ca  ");
		stringSqlQuery.append(" inner join amortizaciones a on ca.id_oper = a.id_oper and ca.numero_recibo = a.numero_recibo  ");
		stringSqlQuery.append(" inner join det_cobros dc ON ca.id_det_cobro = dc.id_det_cobro  ");
		stringSqlQuery.append(" inner join cobros c on c.id_cobro = dc.id_cobro  ");
		stringSqlQuery.append(" group by ca.id_oper, ca.numero_recibo  ");
		stringSqlQuery.append(" )cca on cca.id_oper = a.id_oper and cca.numero_recibo = a.numero_recibo  ");
		stringSqlQuery.append(" left join  ");
		stringSqlQuery.append(" (  ");
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" p.id_oper, max(p.id_penalizacion) id_penalizacion, p.aux_1 numero_recibo, max(dc.id_det_cobro) id_det_cobro ");
		stringSqlQuery.append(" , sum(case when c.fecha_cobro < a.fecha_fin+6 then cp.importe else 0 end) cobrado_pena_in ");
		stringSqlQuery.append(" , sum(case when c.fecha_cobro < a.fecha_fin+6 then cp.iva else 0 end) cobrado_iva_pena_in ");
		stringSqlQuery.append(" , sum(case when c.fecha_cobro >= a.fecha_fin+6 then cp.importe else 0 end) cobro_pena_out ");
		stringSqlQuery.append(" , sum(case when c.fecha_cobro >= a.fecha_fin+6 then cp.iva else 0 end) cobro_iva_pena_out  ");
		stringSqlQuery.append(" from penalizaciones p inner join amortizaciones a on p.id_oper = a.id_oper and p.aux_1 = a.numero_recibo  ");
		stringSqlQuery.append(" left join cobros_penalizacion cp on cp.id_penalizacion = p.id_penalizacion  ");
		stringSqlQuery.append(" left join det_cobros dc on dc.id_det_cobro = cp.id_det_cobro  ");
		stringSqlQuery.append(" left join cobros c on c.id_cobro = dc.id_cobro  ");
		stringSqlQuery.append(" group by p.id_oper, p.aux_1  ");
		stringSqlQuery.append(" )ccp on ccp.id_oper = a.id_oper and ccp.numero_recibo = a.numero_Recibo  ");
		stringSqlQuery.append(" where a.id_oper = :idOper ");
		stringSqlQuery.append(" order by a.numero_recibo ");
		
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
		query.addEntity(SqlAmortizaciones.class);
	}
	
}
