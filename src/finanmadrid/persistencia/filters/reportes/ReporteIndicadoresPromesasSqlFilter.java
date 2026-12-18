package finanmadrid.persistencia.filters.reportes;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlReporteIndicadoresPromesas;

public class ReporteIndicadoresPromesasSqlFilter extends SqlFilter{

	private String fechaIni = "";
	private String fechaFin = "";
	//private boolean flag;
	
	public ReporteIndicadoresPromesasSqlFilter(){
		super();
	}
	
	public ReporteIndicadoresPromesasSqlFilter(String fechaIni, String fechaFin){
		super();
		this.fechaIni = fechaIni;
		this.fechaFin = fechaFin;
		//this.flag = bandera;
		
		
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlReporteIndicadoresPromesas.class);
		
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" select rownum idprom, promesas.numero_contrato, promesas.cobrador, promesas.promesas_tomadas, promesas.promesas_tomadas_monto, ");
		stringSqlQuery.append(" null promesas_cumplidas, null promesas_cumplidas_monto, null porc_promesas_cumplidas_ctas, null porc_promesas_cumplidas_monto, null promesas_perdidas ");
		stringSqlQuery.append(" from ");
		stringSqlQuery.append(" (select ");
		stringSqlQuery.append(" null numero_contrato, ");
		stringSqlQuery.append(" cat.usuario COBRADOR, ");
		stringSqlQuery.append(" count(*) PROMESAS_TOMADAS, ");
		stringSqlQuery.append(" sum(prom.MONTO_PROMESA) promesas_tomadas_monto ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" from operaciones o ");
		stringSqlQuery.append(" inner join FMATF_T_PROMESAS_COBRANZA prom on o.id_oper = prom.id_oper ");
		stringSqlQuery.append(" inner join cat_usuarios cat on prom.id_usuario = cat.id_usuario ");
		//stringSqlQuery.append(" inner join detalle_cartera deta on o.id_oper = deta.id_oper ");
		//stringSqlQuery.append(" inner join rel_detalle_cartera rel on deta.id_oper = rel.id_oper and deta.id_cobranza = rel.id_cobranza ");
		//stringSqlQuery.append(" inner join fmatf_t_historico_cartera h on deta.id_cobranza = h.id_cobranza and h.activa = 'S' ");
		//stringSqlQuery.append(" inner join cartera ca on deta.id_cartera = ca.id_cartera ");
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		if(!fechaIni.equals("") && !fechaFin.equals("")){
			stringSqlQuery.append(" where o.id_oper is not null and prom.FECHA_CAPTURA between TO_DATE(:fechaIni, 'dd/mm/yyyy hh24:mi:ss') and ");
			stringSqlQuery.append(" TO_DATE(:fechaFin, 'dd/mm/yyyy hh24:mi:ss') ");
			stringSqlQuery.append(" group by cat.usuario ");
			stringSqlQuery.append(" ) promesas ");
		}
	}

	@Override
	protected void addOptionalParameters(Query query) {
		if(!fechaIni.equals("")){
			query.setParameter("fechaIni", fechaIni);
		}
		if(!fechaFin.equals("")){
			query.setParameter("fechaFin", fechaFin);
		}
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
	}

}
