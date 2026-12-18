package finanmadrid.persistencia.filters.consultas;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlCobranza;

public class DatosCobranzaSqlFilter extends SqlFilter{
		private Long idOper;
		
	public DatosCobranzaSqlFilter(Long idOper) {
			super();
			this.idOper = idOper;
	}


	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select  pi.ID_OPER "); 
		stringSqlQuery.append(", pi.FECHA_INICIO "); 
		stringSqlQuery.append(", pi.PRIMER_EXIGIBLE ");
		stringSqlQuery.append(", pi.ULTIMO_EXIGIBLE ");
		stringSqlQuery.append(", pi.MENSUALIDAD_ACTUAL ");
		stringSqlQuery.append(", pi.PLAZO_ACTUAL "); 
		stringSqlQuery.append(", pi.INSOLUTO_INICIAL "); 
		stringSqlQuery.append(", pi.NUMERO_COBROS "); 
		stringSqlQuery.append(", pi.ULTIMA_FECHA_COBRO "); 
		stringSqlQuery.append(", pi.AMORTIZACIONES "); 
		stringSqlQuery.append(", pi.FECHA_VENCIMIENTO_PAGO "); 
		stringSqlQuery.append(", pi.MESES_ATRASO "); 
		stringSqlQuery.append(", pi.FACTURACIONES_IMPAGADAS "); 
		stringSqlQuery.append(", pi.INSOLUTO "); 
		stringSqlQuery.append(", pi.SALDO_IMPAGADO "); 
		stringSqlQuery.append(", pi.CAPITAL_VENCIDO "); 
		stringSqlQuery.append(", pi.INTERES_MES "); 
		stringSqlQuery.append(", pi.IVA_MES ");		
		stringSqlQuery.append(", pi.TOTAL_LIQUIDAR ");
		stringSqlQuery.append(", pi.MORATORIOS ");
		stringSqlQuery.append(", nvl(inc.total,0) incidencias "); 
		
		stringSqlQuery.append(", cartera.peor_cartera ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from FMATF_V_PAGOS_IMPAGOS pi "); 
		stringSqlQuery.append("left join ( "); 
		stringSqlQuery.append("    select i.id_oper, count(*) total "); 
		stringSqlQuery.append("    from FMATF_V_INCIDENCIAS i "); 
		stringSqlQuery.append("    group by i.id_oper "); 
		stringSqlQuery.append(") inc on pi.id_oper = inc.id_oper ");
		stringSqlQuery.append("left join ( "); 
		stringSqlQuery.append("		select dc.id_oper "); 
		stringSqlQuery.append("		, max(dc.impagados) peor_cartera  "); 
		stringSqlQuery.append("		from detalle_cartera dc "); 
		stringSqlQuery.append("		group by dc.id_oper "); 
		stringSqlQuery.append(") cartera on pi.id_oper = cartera.id_oper "); 

	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("where pi.id_oper = :idOper "); 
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
		query.addEntity(SqlCobranza.class);
	
	}
}
