package finanmadrid.persistencia.filters.autorizaciones;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.persistencia.ext.dao.CatParametrosExtDAO;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlRptBuroMopet;

public class ReporteRiesgosOperacionMopetSqlFilter extends SqlFilter {

	private String fechaInicioreporteRiesgo;
	private String fechaFinreporteRiesgo;
	
	public ReporteRiesgosOperacionMopetSqlFilter(String fechaInicioreporteRiesgo,
			String fechaFinreporteRiesgo) {
		super();
		this.fechaInicioreporteRiesgo = fechaInicioreporteRiesgo;
		this.fechaFinreporteRiesgo = fechaFinreporteRiesgo;
	}


	public ReporteRiesgosOperacionMopetSqlFilter() {
		
	}
	
	
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {

		
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		CatParametrosExtDAO rio = new CatParametrosExtDAO();

		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" vw.id_pros_oper  ");
		stringSqlQuery.append(" ,vw.id_credito  ");
		stringSqlQuery.append(" ,vw.VALOR MOPET  ");
		stringSqlQuery.append(" ,"+rio.findParam(SiafaConstantes.PARAMETRO1_RPTMOP).getValor()+" ");
		stringSqlQuery.append(" ,rownum identificador  ");
		stringSqlQuery.append(" ,CONTADOR.contador ");
		stringSqlQuery.append(" ,LENGTH(vw.VALOR) MOPET_TAMANIO ");
		
		
	}
	
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		CatParametrosExtDAO rio = new CatParametrosExtDAO();
		
		stringSqlQuery.append(" from operaciones oo  ");
		stringSqlQuery.append(" inner join PROSPECTO_OPERACIONES proo  on proo.id_pros_oper = oo.id_pros_oper  ");
		stringSqlQuery.append(" inner join VALOR_DATO_BURO vw  on oo.id_pros_oper = vw.id_pros_oper  ");
		stringSqlQuery.append(" inner join(  ");
		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" vw.id_pros_oper  ");
		stringSqlQuery.append(" ,vw.id_credito  ");
		stringSqlQuery.append(" ,vw.VALOR FECHA  ");
		stringSqlQuery.append(" from VALOR_DATO_BURO vw  ");
		stringSqlQuery.append(" where vw.cve_dato_buro = 'L' and vw.valor is not null ");
		stringSqlQuery.append(" "+rio.findParam(SiafaConstantes.PARAMETRO2_RPTMOP).getValor()+"   ");

		stringSqlQuery.append(" )RIO on RIO.id_pros_oper = vw.id_pros_oper and RIO.id_credito = vw.id_credito  ");
		stringSqlQuery.append(" left join( ");
		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" vw.id_pros_oper  ");
		stringSqlQuery.append(" , count(vw.id_pros_oper) contador ");
		stringSqlQuery.append(" from operaciones oo  ");
		stringSqlQuery.append(" inner join PROSPECTO_OPERACIONES proo  on proo.id_pros_oper = oo.id_pros_oper  ");
		stringSqlQuery.append(" inner join VALOR_DATO_BURO vw  on oo.id_pros_oper = vw.id_pros_oper  ");
		stringSqlQuery.append(" inner join(  ");
		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" vw.id_pros_oper  ");
		stringSqlQuery.append(" ,vw.id_credito  ");
		stringSqlQuery.append(" ,vw.VALOR FECHA  ");
		stringSqlQuery.append(" from VALOR_DATO_BURO vw  ");
		stringSqlQuery.append(" where vw.cve_dato_buro = 'L' and vw.valor is not null  ");
		stringSqlQuery.append(" "+rio.findParam(SiafaConstantes.PARAMETRO3_RPTMOP).getValor()+"   ");
		stringSqlQuery.append(" )RIO on RIO.id_pros_oper = vw.id_pros_oper and RIO.id_credito = vw.id_credito  ");
		stringSqlQuery.append(" where vw.cve_dato_buro = 'F'  ");

		stringSqlQuery.append("    and oo.fecha_activacion is not null ");
		stringSqlQuery.append("    and proo.cve_status in (7,8,9,18,19,21,25,58) ");
		stringSqlQuery.append("    and trunc(proo.fecha_entrada) >= to_date('"+fechaInicioreporteRiesgo+"','dd/mm/yyyy') and trunc(proo.fecha_entrada) <= to_date('"+fechaFinreporteRiesgo+"','dd/mm/yyyy')  ");	
		stringSqlQuery.append(" group by vw.id_pros_oper ");
		stringSqlQuery.append(" )CONTADOR on oo.id_pros_oper = CONTADOR.id_pros_oper ");
		stringSqlQuery.append(" where vw.cve_dato_buro = 'F'  ");
		
		stringSqlQuery.append("    and oo.fecha_activacion is not null ");
		stringSqlQuery.append("    and proo.cve_status in (7,8,9,18,19,21,25,58) ");
		stringSqlQuery.append("    and trunc(proo.fecha_entrada) >= to_date('"+fechaInicioreporteRiesgo+"','dd/mm/yyyy') and trunc(proo.fecha_entrada) <= to_date('"+fechaFinreporteRiesgo+"','dd/mm/yyyy')  ");	
		stringSqlQuery.append("    order by vw.id_pros_oper asc ");
 
		
	}	
	

	@Override
	protected void addOptionalParameters(Query query) {
	}


	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlRptBuroMopet.class);
	}

}



