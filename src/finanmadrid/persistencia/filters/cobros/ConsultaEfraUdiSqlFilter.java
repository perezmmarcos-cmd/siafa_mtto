package finanmadrid.persistencia.filters.cobros;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlConsultaValor;

public class ConsultaEfraUdiSqlFilter extends SqlFilter {
	
	private String estatus;

	public ConsultaEfraUdiSqlFilter(String estatus) {
		super();
		this.estatus = estatus;
	}

	public ConsultaEfraUdiSqlFilter() {
		super();
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {

		
		stringSqlQuery.append(" select      ");
		stringSqlQuery.append(" vw.id_pros_oper     ");
		stringSqlQuery.append(" ,vw.valor mop_actual  ");
		stringSqlQuery.append(" ,DATO_INVA_3.monto  otorgante ");
		stringSqlQuery.append(" ,DATO_INVA_4.tipo_credito ");
		stringSqlQuery.append(" ,round(nvl(DATO_INVA_3.monto,0)/nvl(DATO_INVA_5.monto_indicador,0),2) udi ");
		stringSqlQuery.append(" ,rownum identificador   ");
		stringSqlQuery.append(" ,null id_persona   ");
		
		stringSqlQuery.append(" from VALOR_DATO_BURO vw     ");
		stringSqlQuery.append(" inner join operaciones o on vw.id_pros_oper = o.id_pros_oper     ");
		stringSqlQuery.append(" inner join vw_clientes_prospecto vww on o.id_pros_oper = vww.id_pros_oper   ");
		stringSqlQuery.append(" inner join(   ");
		stringSqlQuery.append(" select      ");
		stringSqlQuery.append(" vw.id_pros_oper     ");
		stringSqlQuery.append(" ,vw.id_credito   ");
		stringSqlQuery.append(" ,vw.valor otorgante   ");
		stringSqlQuery.append(" from VALOR_DATO_BURO vw     ");
		stringSqlQuery.append(" where vw.valor is not null and vw.id_rol = 1 and cve_dato_buro = 'I'   ");
		stringSqlQuery.append(" and (vw.valor != 'COMUNICACIONES' and VW.VALOR != 'SERVICIOS' and VW.VALOR != 'GUBERNAMENTALES'  )   ");
		stringSqlQuery.append(" )DATO_INVA on vw.id_pros_oper = DATO_INVA.id_pros_oper and vw.id_credito = DATO_INVA.id_credito   ");
		stringSqlQuery.append(" inner join(  ");
		stringSqlQuery.append(" select      ");
		stringSqlQuery.append(" vw.id_pros_oper     ");
		stringSqlQuery.append(" ,vw.id_credito   ");
		stringSqlQuery.append(" ,vw.valor fecha  ");
		stringSqlQuery.append(" from VALOR_DATO_BURO vw     ");
		stringSqlQuery.append(" where vw.valor is null and vw.id_rol = 1 and cve_dato_buro = 'H'   ");
		stringSqlQuery.append(" )DATO_INVA_2 on vw.id_pros_oper = DATO_INVA_2.id_pros_oper and vw.id_credito = DATO_INVA_2.id_credito   ");
		stringSqlQuery.append(" inner join(  ");
		stringSqlQuery.append(" select      ");
		stringSqlQuery.append(" vw.id_pros_oper     ");
		stringSqlQuery.append(" ,vw.id_credito   ");
		stringSqlQuery.append(" ,vw.valor monto  ");
		stringSqlQuery.append(" from VALOR_DATO_BURO vw     ");
		stringSqlQuery.append(" where vw.valor is not null and vw.id_rol = 1 and cve_dato_buro = 'P'   ");
		stringSqlQuery.append(" )DATO_INVA_3 on vw.id_pros_oper = DATO_INVA_3.id_pros_oper and vw.id_credito = DATO_INVA_3.id_credito ");
		stringSqlQuery.append(" inner join(   ");
		stringSqlQuery.append(" select      ");
		stringSqlQuery.append(" vw.id_pros_oper     ");
		stringSqlQuery.append(" ,vw.id_credito   ");
		stringSqlQuery.append(" ,vw.valor tipo_credito   ");
		stringSqlQuery.append(" from VALOR_DATO_BURO vw     ");
		stringSqlQuery.append(" where vw.valor is not null and vw.id_rol = 1 and cve_dato_buro = 'W'   ");
		stringSqlQuery.append(" )DATO_INVA_4 on vw.id_pros_oper = DATO_INVA_4.id_pros_oper and vw.id_credito = DATO_INVA_4.id_credito   ");
		stringSqlQuery.append(" inner join(   ");

		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" to_date(bu.FECHA_AUTENTICACION,'dd/mm/yyyy') FECHA_AUTENTICACION ");
		stringSqlQuery.append(" ,pp.id_pros_oper ");
		stringSqlQuery.append(" ,INDI.monto_indicador ");
		stringSqlQuery.append(" from prospecto pp ");
		stringSqlQuery.append(" inner join buros_autenticados bu on pp.id_accesorio = bu.ID_AUTENTICACION ");
		stringSqlQuery.append(" inner join( ");
		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" to_date(jj.fecha_cotizacion,'dd/mm/yyyy') fecha_cotizacion ");
		stringSqlQuery.append(" ,jj.valor monto_indicador ");
		stringSqlQuery.append(" from FMATF_T_MERCADO_CAMBI_VAL jj ");
		stringSqlQuery.append(" where jj.id_indicador = 3 ");
		stringSqlQuery.append(" )INDI on to_date(bu.FECHA_AUTENTICACION,'dd/mm/yyyy') = INDI.fecha_cotizacion ");
		stringSqlQuery.append(" where pp.id_rol =  1 and pp.status_activo = 'S' and pp.TIPO_ACCESORIO = 11 ");
		stringSqlQuery.append(" )DATO_INVA_5 on vw.id_pros_oper = DATO_INVA_5.id_pros_oper ");

		stringSqlQuery.append(" where vw.cve_dato_buro = 'B' and vw.valor is not null    ");
		stringSqlQuery.append(" and vw.id_rol = 1  ");
		//stringSqlQuery.append(" and vw.id_pros_oper in(187732)      ");
		stringSqlQuery.append(" and o.fecha_activacion >= to_date ('01/01/2019','dd/mm/yyyy')   ");
		stringSqlQuery.append(" and o.fecha_activacion <  to_date ('01/10/2021','dd/mm/yyyy')  ");
		stringSqlQuery.append(" and substr (o.numero_contrato,0,3) <> '004'    ");
		stringSqlQuery.append(" and vww.tp = 1   ");
		stringSqlQuery.append(" order by vw.valor desc ");

		
		
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {

	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlConsultaValor.class);		
	}

}
