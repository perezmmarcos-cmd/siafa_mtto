package finanmadrid.persistencia.filters.credito;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.constantes.AutorizacionesConstantes.TipoScoring;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlConsultaValorMontoPagar;

public class ConsultaValorBuroMontoPagarSqlFilter extends SqlFilter {
	private TipoScoring process;

	private Long idProsOper;
	private String rol;

	public ConsultaValorBuroMontoPagarSqlFilter(TipoScoring process, Long idProsOper, String rol) {
		super();
		this.process = process;
		this.idProsOper = idProsOper;
		this.rol = rol;
	}


	public ConsultaValorBuroMontoPagarSqlFilter() {
		super();
	}
	

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("	select  ");
		stringSqlQuery.append("	BASE.id_pros_oper    ");
		stringSqlQuery.append("	,BASE.mop_actual   ");
		stringSqlQuery.append("	,SUM(BASE.monto_pagar) monto_pagar ");

	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append("	from (  ");
		stringSqlQuery.append("	select      ");
		stringSqlQuery.append("	vw.id_pros_oper     ");
		stringSqlQuery.append("	,vw.valor mop_actual    ");
		stringSqlQuery.append("	,DATO_INVA.monto_pagar   ");
		stringSqlQuery.append("	,rownum identificador   ");
		stringSqlQuery.append("	from VALOR_DATO_BURO vw     ");
		stringSqlQuery.append("	inner join(   ");
		stringSqlQuery.append("	select      ");
		stringSqlQuery.append("	vw.id_pros_oper     ");
		stringSqlQuery.append("	,vw.id_credito   ");
		stringSqlQuery.append("	,to_number(vw.valor) monto_pagar ");
		stringSqlQuery.append("	from VALOR_DATO_BURO vw     ");
		stringSqlQuery.append("	where vw.valor is not null and vw.id_rol = "+rol+" and cve_dato_buro = 'P'   ");
		stringSqlQuery.append("	)DATO_INVA on vw.id_pros_oper = DATO_INVA.id_pros_oper and vw.id_credito = DATO_INVA.id_credito   ");
		stringSqlQuery.append("	inner join(  ");
		stringSqlQuery.append("	select       ");
		stringSqlQuery.append("	vw.id_pros_oper      ");
		stringSqlQuery.append("	,vw.id_credito    ");
		stringSqlQuery.append("	,vw.valor otorgante    ");
		stringSqlQuery.append("	from VALOR_DATO_BURO vw      ");
		stringSqlQuery.append("	where vw.valor is not null and vw.id_rol = "+rol+" and cve_dato_buro = 'I'    ");
		
		switch(process)
		{
		case SCORING_SUBPRIME_2022_11_01:
			stringSqlQuery.append("	and (vw.valor != 'COMUNICACIONES' and VW.VALOR != 'SERVICIOS' and VW.VALOR != 'GUBERNAMENTALES'  )    ");
			break;
			
		case SCORING_SUBPRIME_2024_06_18:
			stringSqlQuery.append(" ");
			break;	
		}
		
		stringSqlQuery.append("	)DATO_INVA on vw.id_pros_oper = DATO_INVA.id_pros_oper and vw.id_credito = DATO_INVA.id_credito    ");
		stringSqlQuery.append("	where vw.cve_dato_buro = 'B' and vw.valor is not null    ");
		stringSqlQuery.append("	and vw.id_rol = 1  ");
		stringSqlQuery.append("	and vw.id_pros_oper = "+idProsOper+"  ");
		stringSqlQuery.append("	and vw.valor <> '01' and vw.valor <> '02' and vw.valor <> 'UR' and vw.valor <> '00'   ");
		stringSqlQuery.append("	order by vw.valor desc    ");
		stringSqlQuery.append("	)BASE  ");
		stringSqlQuery.append("	group by     ");
		stringSqlQuery.append("	BASE.id_pros_oper     ");
		stringSqlQuery.append("	,BASE.mop_actual    ");
		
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
		query.addEntity(SqlConsultaValorMontoPagar.class);

	}
	
}
