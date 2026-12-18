package finanmadrid.persistencia.filters.credito;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.constantes.AutorizacionesConstantes.TipoCalculadoraSubprime;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlCalculadoraSubprime;

public class ConsultaValorBuroCalculaSubprimeDosSqlFilter extends SqlFilter {

	private Long idProsOper;
	private String rol;
	private TipoCalculadoraSubprime tipoCalculadoraSubprime;
	private Long mesesMopHistoricoPagosFijos;
	private Long mesesMopHistorico;
	private Double montoMaximo;

	public ConsultaValorBuroCalculaSubprimeDosSqlFilter(Long idProsOper, String rol, TipoCalculadoraSubprime tipoCalculadoraSubprime
			, Double montoMaximo, Long mesesMopHistorico,Long mesesMopHistoricoPagosFijos) {
		super();
		this.idProsOper = idProsOper;
		this.rol = rol;
		this.tipoCalculadoraSubprime = tipoCalculadoraSubprime;
		this.montoMaximo = montoMaximo;
		this.mesesMopHistorico =  mesesMopHistorico;
		this.mesesMopHistoricoPagosFijos = mesesMopHistoricoPagosFijos;
	}


	public ConsultaValorBuroCalculaSubprimeDosSqlFilter() {
		super();
	}
	

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {


	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		
		
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" row_number() over (order by otorgante_cuenta asc, monto_maximo desc, id_credito desc) as identificador,  ");
		stringSqlQuery.append(" t.*  ");
		stringSqlQuery.append(" from (  ");
		
		stringSqlQuery.append(" (  ");
		stringSqlQuery.append(" select         ");
		stringSqlQuery.append(" vw.id_pros_oper,        ");
		stringSqlQuery.append(" vw.id_credito,      ");
		stringSqlQuery.append(" DATO_INVA.mop mop_historico,  ");
		stringSqlQuery.append(" nvl(DATO_INVAMAX.credito_maximo, 0.0) as monto_maximo,  ");
		stringSqlQuery.append(" vw.valor as otorgante_cuenta,  ");
		stringSqlQuery.append(" CASE WHEN DATO_INVA.mop IS NOT NULL AND REGEXP_LIKE(TRANSLATE(REGEXP_REPLACE(TRIM(DATO_INVA.mop),  '[XU]', ''),'2','1'),'^1+$')AND ((vw.valor = 'PAGOS FIJOS' AND LENGTH(TRANSLATE(REGEXP_REPLACE(TRIM(DATO_INVA.mop), '[XU0]', ''), '2','1' ) ) >= "+mesesMopHistoricoPagosFijos+")OR(vw.valor <> 'PAGOS FIJOS'AND LENGTH(TRANSLATE(REGEXP_REPLACE(TRIM(DATO_INVA.mop), '[XU0]', ''), '2','1' )) >= "+mesesMopHistorico+") ) THEN 'SI' ELSE 'NO' END AS meses  ");
		stringSqlQuery.append(" ,DATO_INVA_MOP_IN.mop ");
		stringSqlQuery.append(" from VALOR_DATO_BURO vw        ");
		stringSqlQuery.append(" inner join (  ");
		stringSqlQuery.append(" select         ");
		stringSqlQuery.append(" id_pros_oper,        ");
		stringSqlQuery.append(" id_credito,      ");
		stringSqlQuery.append(" valor as mop      ");
		stringSqlQuery.append(" from VALOR_DATO_BURO        ");
		stringSqlQuery.append(" where valor is not null   ");
		stringSqlQuery.append(" and id_rol = "+rol+"   ");
		stringSqlQuery.append(" and cve_dato_buro = 'F'   ");
		stringSqlQuery.append(" ) DATO_INVA   ");
		stringSqlQuery.append(" on vw.id_pros_oper = DATO_INVA.id_pros_oper   ");
		stringSqlQuery.append(" and vw.id_credito = DATO_INVA.id_credito  ");
		stringSqlQuery.append(" left join (  ");
		stringSqlQuery.append(" select         ");
		stringSqlQuery.append(" id_pros_oper,        ");
		stringSqlQuery.append(" id_credito,      ");
		stringSqlQuery.append(" to_number(valor) as credito_maximo      ");
		stringSqlQuery.append(" from VALOR_DATO_BURO        ");
		stringSqlQuery.append(" where valor is not null   ");
		stringSqlQuery.append(" and id_rol = "+rol+"   ");
		stringSqlQuery.append(" and cve_dato_buro = 'C'  ");
		stringSqlQuery.append(" ) DATO_INVAMAX   ");
		stringSqlQuery.append(" on vw.id_pros_oper = DATO_INVAMAX.id_pros_oper   ");
		stringSqlQuery.append(" and vw.id_credito = DATO_INVAMAX.id_credito  ");
		
		stringSqlQuery.append(" inner join (    ");
		stringSqlQuery.append(" select           ");
		stringSqlQuery.append(" id_pros_oper,          ");
		stringSqlQuery.append(" id_credito,        ");
		stringSqlQuery.append(" valor mop        ");
		stringSqlQuery.append(" from VALOR_DATO_BURO          ");
		stringSqlQuery.append(" where valor is not null and id_rol = 1 and cve_dato_buro = 'B' and valor in ('01','02')    ");
		stringSqlQuery.append(" ) DATO_INVA_MOP_IN on vw.id_pros_oper = DATO_INVA_MOP_IN.id_pros_oper and vw.id_credito = DATO_INVA_MOP_IN.id_credito  ");
		
		stringSqlQuery.append(" where vw.valor is not null   ");
		stringSqlQuery.append(" and vw.id_rol = "+rol+"   ");
		stringSqlQuery.append(" and cve_dato_buro = 'I'   ");
		stringSqlQuery.append(" and vw.id_pros_oper = "+idProsOper+"  ");
		
		if(TipoCalculadoraSubprime.PRINCIPALES_OTORGANTE_TIPOCUENTA.getClave().equals(tipoCalculadoraSubprime.getClave())){
			stringSqlQuery.append(" and vw.valor in ('AUTOMOTRIZ','HIPOTECAGOBIERNO','HIPOTECARIA')  ");
		}else if(TipoCalculadoraSubprime.SECUNDARIAS_OTORGANTE_TIPOCUENTA.getClave().equals(tipoCalculadoraSubprime.getClave())) {
			stringSqlQuery.append(" and vw.valor not in ('AUTOMOTRIZ','HIPOTECAGOBIERNO','HIPOTECARIA')  ");
		}
		
		stringSqlQuery.append(" )  ");

		stringSqlQuery.append(" union  ");

		stringSqlQuery.append(" (         ");
		stringSqlQuery.append(" select         ");
		stringSqlQuery.append(" vw.id_pros_oper,        ");
		stringSqlQuery.append(" vw.id_credito,      ");
		stringSqlQuery.append(" DATO_INVA.mop mop_historico,  ");
		stringSqlQuery.append(" nvl(DATO_INVAMAX.credito_maximo, 0.0) as monto_maximo,  ");
		stringSqlQuery.append(" vw.valor as otorgante_cuenta,  ");
		stringSqlQuery.append(" CASE WHEN DATO_INVA.mop IS NOT NULL AND REGEXP_LIKE(TRANSLATE(REGEXP_REPLACE(TRIM(DATO_INVA.mop),  '[XU]', ''),'2','1'),'^1+$')AND ((vw.valor = 'PAGOS FIJOS' AND LENGTH(TRANSLATE(REGEXP_REPLACE(TRIM(DATO_INVA.mop), '[XU0]', ''), '2','1' ) ) >= "+mesesMopHistoricoPagosFijos+")OR(vw.valor <> 'PAGOS FIJOS'AND LENGTH(TRANSLATE(REGEXP_REPLACE(TRIM(DATO_INVA.mop), '[XU0]', ''), '2','1' )) >= "+mesesMopHistorico+") ) THEN 'SI' ELSE 'NO' END AS meses  ");
		stringSqlQuery.append(" ,DATO_INVA_MOP_IN.mop ");
		stringSqlQuery.append(" from VALOR_DATO_BURO vw   ");
		stringSqlQuery.append(" inner join (  ");
		stringSqlQuery.append(" select         ");
		stringSqlQuery.append(" id_pros_oper,        ");
		stringSqlQuery.append(" id_credito,      ");
		stringSqlQuery.append(" valor as mop      ");
		stringSqlQuery.append(" from VALOR_DATO_BURO        ");
		stringSqlQuery.append(" where valor is not null   ");
		stringSqlQuery.append(" and id_rol = "+rol+"   ");
		stringSqlQuery.append(" and cve_dato_buro = 'F'   ");
		stringSqlQuery.append(" ) DATO_INVA   ");
		stringSqlQuery.append(" on vw.id_pros_oper = DATO_INVA.id_pros_oper   ");
		stringSqlQuery.append(" and vw.id_credito = DATO_INVA.id_credito  ");
		stringSqlQuery.append(" inner join (  ");
		stringSqlQuery.append(" select         ");
		stringSqlQuery.append(" id_pros_oper,        ");
		stringSqlQuery.append(" id_credito,      ");
		stringSqlQuery.append(" to_number(valor) as credito_maximo      ");
		stringSqlQuery.append(" from VALOR_DATO_BURO        ");
		stringSqlQuery.append(" where valor is not null   ");
		stringSqlQuery.append(" and id_rol = "+rol+"   ");
		stringSqlQuery.append(" and cve_dato_buro = 'C'  ");
		stringSqlQuery.append(" ) DATO_INVAMAX   ");
		stringSqlQuery.append(" on vw.id_pros_oper = DATO_INVAMAX.id_pros_oper   ");
		stringSqlQuery.append(" and vw.id_credito = DATO_INVAMAX.id_credito  ");
		
		stringSqlQuery.append(" inner join (    ");
		stringSqlQuery.append(" select           ");
		stringSqlQuery.append(" id_pros_oper,          ");
		stringSqlQuery.append(" id_credito,        ");
		stringSqlQuery.append(" valor mop        ");
		stringSqlQuery.append(" from VALOR_DATO_BURO          ");
		stringSqlQuery.append(" where valor is not null and id_rol = 1 and cve_dato_buro = 'B' and valor in ('01','02') ");
		stringSqlQuery.append(" ) DATO_INVA_MOP_IN on vw.id_pros_oper = DATO_INVA_MOP_IN.id_pros_oper and vw.id_credito = DATO_INVA_MOP_IN.id_credito  ");
		
		stringSqlQuery.append(" where vw.valor is not null   ");
		stringSqlQuery.append(" and vw.id_rol = "+rol+"   ");
		stringSqlQuery.append(" and cve_dato_buro = 'V'    ");
		stringSqlQuery.append(" and vw.id_pros_oper = "+idProsOper+"  ");
		
		if(TipoCalculadoraSubprime.PRINCIPALES_OTORGANTE_TIPOCUENTA.getClave().equals(tipoCalculadoraSubprime.getClave())){
			stringSqlQuery.append(" and vw.valor in ('REVOLVENTE','PAGOS FIJOS','HIPOTECA')  ");
		}else if(TipoCalculadoraSubprime.SECUNDARIAS_OTORGANTE_TIPOCUENTA.getClave().equals(tipoCalculadoraSubprime.getClave())) {
			stringSqlQuery.append(" and vw.valor not in ('REVOLVENTE','PAGOS FIJOS','HIPOTECA')   ");
		}
		
		stringSqlQuery.append(" )  ");
		
		stringSqlQuery.append(" )t ");
		stringSqlQuery.append(" order by otorgante_cuenta asc, monto_maximo desc, id_credito desc ");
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
		query.addEntity(SqlCalculadoraSubprime.class);

	}
	
}
