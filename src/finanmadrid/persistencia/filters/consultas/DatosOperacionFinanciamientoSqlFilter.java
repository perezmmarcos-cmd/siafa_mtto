package finanmadrid.persistencia.filters.consultas;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlDetalle;

public class DatosOperacionFinanciamientoSqlFilter  extends SqlFilter{
		private Long idOper;
		
	public DatosOperacionFinanciamientoSqlFilter(Long idOper) {
			super();
			this.idOper = idOper;
	}

	public DatosOperacionFinanciamientoSqlFilter() {

	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlDetalle.class);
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
		stringSqlQuery.append(" Id_Oper ");
		stringSqlQuery.append(" , sum(Cobro_Amortizacion) Amortizado ");
		stringSqlQuery.append(" , sum(case when fecha_exigibilidad < sysdate then Saldo_Amortiza else 0 end) vencido  ");
		stringSqlQuery.append(" , sum(Saldo_Amortiza) Insoluto ");

	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" from  ");
		stringSqlQuery.append(" (  ");
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" A.Id_Oper ");
		stringSqlQuery.append(" , A.Numero_Recibo ");
		stringSqlQuery.append(" , Cobro_Amortizacion ");
		stringSqlQuery.append(" , Cobro_Interes ");
		stringSqlQuery.append(" , Cobro_Iva ");
		stringSqlQuery.append(" , Ultimo_Pago ");
		stringSqlQuery.append(" , Extra + Amortizacion - Nvl(Cobro_Amortizacion,0) Saldo_Amortiza, Interes - Nvl(Cobro_Interes,0) Saldo_Interes, Iva - Nvl(Cobro_Iva,0) Saldo_Iva, a.fecha_fin + 1 fecha_exigibilidad  ");
		stringSqlQuery.append(" from amortizaciones a  ");
		stringSqlQuery.append(" Left Join  ");
		stringSqlQuery.append(" (  ");
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" ca.id_oper ");
		stringSqlQuery.append(" , numero_recibo ");
		stringSqlQuery.append(" , max(fecha_aplicacion) ultimo_pago ");
		stringSqlQuery.append(" , sum(amortizacion) cobro_amortizacion ");
		stringSqlQuery.append(" , sum(interes) cobro_interes ");
		stringSqlQuery.append(" , sum(iva) cobro_iva  ");
		stringSqlQuery.append(" from cobros_amortizacion ca  ");
		stringSqlQuery.append(" inner join  ");
		stringSqlQuery.append(" (  ");
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" dc.id_det_cobro ");
		stringSqlQuery.append(" , fdc.fecha_aplicacion  ");
		stringSqlQuery.append(" from det_cobros dc  ");
		stringSqlQuery.append(" inner join  ");
		stringSqlQuery.append(" (  ");
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" id_cobro ");
		stringSqlQuery.append(" , min(fecha_aplicacion) fecha_aplicacion  ");
		stringSqlQuery.append(" from det_cobros  ");
		stringSqlQuery.append(" group by id_cobro  ");
		stringSqlQuery.append(" )fdc on dc.id_cobro =fdc.id_cobro  ");
		stringSqlQuery.append(" ) dc on dc.id_det_cobro = ca.id_det_cobro  ");
		stringSqlQuery.append(" group by ca.id_oper, numero_recibo  ");
		stringSqlQuery.append(" )cca on cca.id_oper = a.id_oper and cca.numero_recibo = a.numero_recibo  ");
		stringSqlQuery.append(" Where A.Id_Oper = "+getIdOper()+"  ");
		stringSqlQuery.append(" ) Group By Id_Oper ");
	}

	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

}
