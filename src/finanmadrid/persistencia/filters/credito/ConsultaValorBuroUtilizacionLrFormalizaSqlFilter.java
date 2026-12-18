package finanmadrid.persistencia.filters.credito;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlConsultaValorUtilizacionLr;

public class ConsultaValorBuroUtilizacionLrFormalizaSqlFilter extends SqlFilter {
	private Long idProsOper;
	private String rol;

	public ConsultaValorBuroUtilizacionLrFormalizaSqlFilter(Long idProsOper, String rol) {
		super();
		this.idProsOper = idProsOper;
		this.rol = rol;
	}


	public ConsultaValorBuroUtilizacionLrFormalizaSqlFilter() {
		super();
	}
	

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append(" select     ");
		stringSqlQuery.append(" pro.id_pros_oper    ");
		stringSqlQuery.append(" ,WW.contrato    ");
		stringSqlQuery.append(" ,VV.cuenta    ");
		stringSqlQuery.append(" ,vw.valor responsabilidad    ");
		stringSqlQuery.append(" ,QQ.limite_credito    ");
		stringSqlQuery.append(" ,replace(DD.saldo_credito,'+','')saldo_credito    ");
		stringSqlQuery.append(" ,rownum identificador   ");
		stringSqlQuery.append(" ,DATO_INVA.otorgante  ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
			
			stringSqlQuery.append(" from prospecto_operaciones pro    ");
			stringSqlQuery.append(" inner join FMATF_T_VALOR_DATO_BURO_FORMALIZA vw on pro.id_pros_oper = vw.id_pros_oper    ");
			stringSqlQuery.append(" inner join(    ");
			stringSqlQuery.append(" select       ");
			stringSqlQuery.append(" vw.id_pros_oper    ");
			stringSqlQuery.append(" ,vw.valor cuenta    ");
			stringSqlQuery.append(" ,vw.id_credito    ");
			stringSqlQuery.append(" from FMATF_T_VALOR_DATO_BURO_FORMALIZA vw      ");
			stringSqlQuery.append(" where vw.valor is not null and vw.id_rol = "+rol+" and vw.cve_dato_buro = 'V' and vw.id_rol = "+rol+"    ");
			stringSqlQuery.append(" )VV on pro.id_pros_oper =VV.id_pros_oper and VV.id_credito = vw.id_credito    ");
			stringSqlQuery.append(" inner join(    ");
			stringSqlQuery.append(" select       ");
			stringSqlQuery.append(" vw.id_pros_oper    ");
			stringSqlQuery.append(" ,vw.valor contrato    ");
			stringSqlQuery.append(" ,vw.id_credito    ");
			stringSqlQuery.append(" from FMATF_T_VALOR_DATO_BURO_FORMALIZA vw      ");
			stringSqlQuery.append(" where vw.valor is not null and vw.id_rol = "+rol+" and vw.cve_dato_buro = 'W' and vw.id_rol = "+rol+"    ");
			stringSqlQuery.append(" )WW on pro.id_pros_oper =WW.id_pros_oper and WW.id_credito = vw.id_credito    ");
			stringSqlQuery.append(" inner join(    ");
			stringSqlQuery.append(" select       ");
			stringSqlQuery.append(" vw.id_pros_oper    ");
			stringSqlQuery.append(" ,vw.valor limite_credito    ");
			stringSqlQuery.append(" ,vw.id_credito    ");
			stringSqlQuery.append(" from FMATF_T_VALOR_DATO_BURO_FORMALIZA vw      ");
			stringSqlQuery.append(" where vw.valor is not null and vw.id_rol = "+rol+" and vw.cve_dato_buro = 'Q' and vw.id_rol = "+rol+"    ");
			stringSqlQuery.append(" )QQ on pro.id_pros_oper =QQ.id_pros_oper and QQ.id_credito = vw.id_credito    ");
			stringSqlQuery.append(" inner join(    ");
			stringSqlQuery.append(" select       ");
			stringSqlQuery.append(" vw.id_pros_oper    ");
			stringSqlQuery.append(" ,vw.valor saldo_credito    ");
			stringSqlQuery.append(" ,vw.id_credito    ");
			stringSqlQuery.append(" from FMATF_T_VALOR_DATO_BURO_FORMALIZA vw      ");
			stringSqlQuery.append(" where vw.valor is not null and vw.id_rol = "+rol+" and vw.cve_dato_buro = 'D' and vw.id_rol = "+rol+"    ");
			stringSqlQuery.append(" )DD on pro.id_pros_oper =DD.id_pros_oper and DD.id_credito = vw.id_credito    ");
			stringSqlQuery.append(" inner join(   ");
			stringSqlQuery.append(" select      ");
			stringSqlQuery.append(" vw.id_pros_oper     ");
			stringSqlQuery.append(" ,vw.id_credito   ");
			stringSqlQuery.append(" ,vw.valor otorgante   ");
			stringSqlQuery.append(" from FMATF_T_VALOR_DATO_BURO_FORMALIZA vw     ");
			stringSqlQuery.append(" where vw.valor is not null and vw.id_rol = "+rol+" and cve_dato_buro = 'I'   ");
			stringSqlQuery.append(" and vw.valor != 'COMUNICACIONES' and vw.valor != 'SERVICIOS' ");
			stringSqlQuery.append(" )DATO_INVA on pro.id_pros_oper = DATO_INVA.id_pros_oper and vw.id_credito = DATO_INVA.id_credito   ");
			
			stringSqlQuery.append(" left join(     ");
			stringSqlQuery.append(" select        ");
			stringSqlQuery.append(" vw.id_pros_oper       ");
			stringSqlQuery.append(" ,vw.id_credito     ");
			stringSqlQuery.append(" ,vw.valor fecha_cierre     ");
			stringSqlQuery.append(" from FMATF_T_VALOR_DATO_BURO_FORMALIZA vw       ");
			stringSqlQuery.append(" where vw.valor is not null and vw.id_rol = 1 and cve_dato_buro = 'H'     ");
			stringSqlQuery.append(" )CIERRE on pro.id_pros_oper = CIERRE.id_pros_oper and vw.id_credito = CIERRE.id_credito  ");
			
			stringSqlQuery.append(" where vw.valor is not null and vw.id_rol = "+rol+" and vw.cve_dato_buro = 'U' and vw.id_rol = "+rol+"   ");
			stringSqlQuery.append(" and CIERRE.fecha_cierre is null ");
			stringSqlQuery.append(" and vw.id_pros_oper = "+idProsOper+" ");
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
		query.addEntity(SqlConsultaValorUtilizacionLr.class);

	}
	
}
