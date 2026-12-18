package finanmadrid.persistencia.filters.regulatorios.banxico;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportesCIBanco.BajasBIBM;

/***
 * @author jeanvega
 * Actualizaci�n: 26/04/2024
 * @author MCHAVEZ
 **/
public class ReporteBajasNRSqlFilter extends SqlFilter {
	
	private String 	periodoFinal;
	private String 	periodoAnterior;
	private int 	propietario;
	
	
	public ReporteBajasNRSqlFilter(String periodoFinal, String periodoAnterior, int propietario){
		this.periodoFinal = periodoFinal;
		this.periodoAnterior = periodoAnterior;		
		this.propietario = propietario;

	}
	

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append(" select o.numero_contrato folio_contrato, ");
				stringSqlQuery.append("       '20' tipo_credito, ");
				//stringSqlQuery.append("       TO_CHAR(dc.fecha_aplicacion, 'yyyy/mm/dd') fecha_baja, ");
				stringSqlQuery.append("       TO_CHAR(c.fecha_cobro, 'yyyy/mm/dd') fecha_baja, ");
				stringSqlQuery.append("       '60' tipo_baja_credito, ");
				stringSqlQuery.append("       '0.0' monto_cqc, ");
				stringSqlQuery.append("       '0.0' monto_bd ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" from operaciones o ");
		stringSqlQuery.append(" inner join (select a.id_oper, ");
		stringSqlQuery.append("                    a.amortizacion + a.extra - ca.cobro_amortizacion saldo_amortizacion, ");
		stringSqlQuery.append("                    ca.id_det_cobro ");
		stringSqlQuery.append("             from amortizaciones a ");
		stringSqlQuery.append("             inner join (select id_oper, max(numero_Recibo) numero_Recibo ");
		stringSqlQuery.append("                         from amortizaciones a ");
		stringSqlQuery.append("                         group by id_oper) la on la.id_oper = a.id_oper and la.numero_recibo = a.numero_recibo ");
		stringSqlQuery.append("             left join (select id_oper, ");
		stringSqlQuery.append("                                numero_recibo, ");
		stringSqlQuery.append("                                sum(amortizacion) cobro_amortizacion, ");
		stringSqlQuery.append("                                max(id_det_cobro) id_det_cobro ");
		stringSqlQuery.append("                        from cobros_amortizacion ca ");
		stringSqlQuery.append("                        group by id_oper, numero_recibo) ca on a.id_oper = ca.id_oper and a.numero_recibo = ca.numero_recibo)  ");
		stringSqlQuery.append(" al on al.id_oper = o.id_oper ");
		stringSqlQuery.append(" left join prospecto_operaciones po on o.id_pros_oper = po.id_pros_oper ");
		stringSqlQuery.append(" left join cat_status_operacion so on po.cve_Status = so.cve_Status ");
		stringSqlQuery.append(" left join det_cobros dc on al.id_det_cobro = dc.id_det_cobro ");
		stringSqlQuery.append(" left join cobros c on c.id_cobro = dc.id_cobro ");

		
	}
	
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" where po.cve_Status IN (9, 18, 24) and al.saldo_amortizacion <= 1.0 and o.id_propietario in (:propietario) and o.id_tipo_cartera = 1  ");
		stringSqlQuery.append(" and to_char(c.fecha_cobro, 'rrrrmm') between :periodoAnterior and :periodoFinal and o.id_oper != 39272 ");
		//stringSqlQuery.append(" and to_char(dc.fecha_aplicacion, 'rrrrmm') between :periodoAnterior and :periodoFinal and o.id_oper != 39272 ");
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("periodoFinal", periodoFinal);
		query.setParameter("periodoAnterior", periodoAnterior);		
		query.setParameter("propietario", propietario);
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		 
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(BajasBIBM.class);
	}


	
}
