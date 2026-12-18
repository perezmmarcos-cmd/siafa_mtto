package finanmadrid.persistencia.filters.credito;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.constantes.AutorizacionesConstantes.TipoOperacionSubprime;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlCalculadoraSubprime;

public class ConsultaValorBuroCalculaSubprimeUnoSqlFilter extends SqlFilter {

	private Long idProsOper;
	private String rol;
	private TipoOperacionSubprime tipoOperacionSubprime;
	
	public ConsultaValorBuroCalculaSubprimeUnoSqlFilter(Long idProsOper, String rol,TipoOperacionSubprime tipoOperacionSubprime) {
		super();
		this.idProsOper = idProsOper;
		this.rol = rol;
		this.tipoOperacionSubprime = tipoOperacionSubprime;
	}


	public ConsultaValorBuroCalculaSubprimeUnoSqlFilter() {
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
		stringSqlQuery.append(" DATO_INVA.mop,  ");
		
		if(TipoOperacionSubprime.CALCULADORA.getClave().equals(tipoOperacionSubprime.getClave())) {
			stringSqlQuery.append(" case when DATO_INVA.mop in ('01','02','00','UR') then  nvl(DATO_INVAMAX.monto_maximo, 0.0) else UNIR_MAX.monto_maximo_sumado_total end  monto_maximo,  ");
		}else if(TipoOperacionSubprime.ENGANCHE_MINIMO.getClave().equals(tipoOperacionSubprime.getClave())){
			stringSqlQuery.append(" nvl(DATO_INVAMAX.monto_maximo, 0.0) monto_maximo,  ");
		}
		
		stringSqlQuery.append(" vw.valor otorgante_cuenta  ");
		stringSqlQuery.append(" ,'NO' meses  ");
		stringSqlQuery.append(" ,'' mop_historico  ");
		stringSqlQuery.append(" from VALOR_DATO_BURO vw        ");
		stringSqlQuery.append(" inner join (  ");
		stringSqlQuery.append(" select         ");
		stringSqlQuery.append(" id_pros_oper,        ");
		stringSqlQuery.append(" id_credito,      ");
		stringSqlQuery.append(" valor mop      ");
		stringSqlQuery.append(" from VALOR_DATO_BURO        ");
		stringSqlQuery.append(" where valor is not null and id_rol = "+rol+" and cve_dato_buro = 'B' and valor in ('03','04','05','06','07','96','97','99') ");
		stringSqlQuery.append(" ) DATO_INVA on vw.id_pros_oper = DATO_INVA.id_pros_oper and vw.id_credito = DATO_INVA.id_credito  ");
		stringSqlQuery.append(" left join (  ");
		stringSqlQuery.append(" select         ");
		stringSqlQuery.append(" id_pros_oper,        ");
		stringSqlQuery.append(" id_credito,      ");
		stringSqlQuery.append(" to_number(valor) monto_maximo      ");
		stringSqlQuery.append(" from VALOR_DATO_BURO        ");
		stringSqlQuery.append(" where valor is not null and id_rol = "+rol+" and cve_dato_buro = 'P'  ");
		stringSqlQuery.append(" ) DATO_INVAMAX on vw.id_pros_oper = DATO_INVAMAX.id_pros_oper and vw.id_credito = DATO_INVAMAX.id_credito  ");
		
		stringSqlQuery.append(" inner join(  ");
		stringSqlQuery.append(" SELECT  ");
		stringSqlQuery.append(" b.id_pros_oper,  ");
		stringSqlQuery.append(" b.mop,  ");
		stringSqlQuery.append(" SUM(b.monto_maximo_sumado) AS monto_maximo_sumado_total  ");
		stringSqlQuery.append(" FROM (  ");
		stringSqlQuery.append(" SELECT   ");
		stringSqlQuery.append(" id_pros_oper,  ");
		stringSqlQuery.append(" id_credito,  ");
		stringSqlQuery.append(" MAX(CASE WHEN cve_dato_buro = 'B' THEN valor END) AS mop,  ");
		stringSqlQuery.append(" SUM(CASE WHEN cve_dato_buro = 'P' THEN TO_NUMBER(valor) ELSE 0 END) AS monto_maximo_sumado  ");
		stringSqlQuery.append(" FROM valor_dato_buro  ");
		stringSqlQuery.append(" WHERE id_rol = "+rol+"  ");
		stringSqlQuery.append(" AND valor IS NOT NULL  ");
		stringSqlQuery.append(" AND id_pros_oper = "+idProsOper+"   ");
		stringSqlQuery.append(" GROUP BY id_pros_oper, id_credito  ");
		stringSqlQuery.append(" ) b  ");
		stringSqlQuery.append(" GROUP BY b.id_pros_oper, b.mop  ");
		stringSqlQuery.append(" ORDER BY b.mop  ");
		stringSqlQuery.append(" )UNIR_MAX on vw.id_pros_oper = UNIR_MAX.id_pros_oper and DATO_INVA.mop = UNIR_MAX.mop ");
		
		stringSqlQuery.append(" where vw.valor is not null and vw.id_rol = "+rol+" and cve_dato_buro = 'I'   ");
		stringSqlQuery.append(" and vw.id_pros_oper = "+idProsOper+"  ");
		stringSqlQuery.append(" and vw.valor in ('AUTOMOTRIZ','HIPOTECAGOBIERNO','HIPOTECARIA')  ");
		stringSqlQuery.append(" )  ");
		
		
		stringSqlQuery.append(" union  ");

		stringSqlQuery.append(" (         ");
		stringSqlQuery.append(" select         ");
		stringSqlQuery.append(" vw.id_pros_oper,        ");
		stringSqlQuery.append(" vw.id_credito,      ");
		stringSqlQuery.append(" DATO_INVA.mop,  ");
		
		if(TipoOperacionSubprime.CALCULADORA.getClave().equals(tipoOperacionSubprime.getClave())) {
			stringSqlQuery.append(" case when DATO_INVA.mop in ('01','02','00','UR') then  nvl(DATO_INVAMAX.monto_maximo, 0.0) else UNIR_MAX.monto_maximo_sumado_total end  monto_maximo,  ");
		}else if(TipoOperacionSubprime.ENGANCHE_MINIMO.getClave().equals(tipoOperacionSubprime.getClave())){
			stringSqlQuery.append(" nvl(DATO_INVAMAX.monto_maximo, 0.0) monto_maximo,  ");
		}
		
		stringSqlQuery.append(" vw.valor otorgante_cuenta  ");
		stringSqlQuery.append(" ,'NO' meses  ");
		stringSqlQuery.append(" ,'' mop_historico  ");
		stringSqlQuery.append(" from VALOR_DATO_BURO vw   ");
		stringSqlQuery.append(" inner join (  ");
		stringSqlQuery.append(" select         ");
		stringSqlQuery.append(" id_pros_oper,        ");
		stringSqlQuery.append(" id_credito,      ");
		stringSqlQuery.append(" valor mop      ");
		stringSqlQuery.append(" from VALOR_DATO_BURO        ");
		stringSqlQuery.append(" where valor is not null and id_rol = "+rol+" and cve_dato_buro = 'B' and valor in ('03','04','05','06','07','96','97','99')  ");
		stringSqlQuery.append(" ) DATO_INVA on vw.id_pros_oper = DATO_INVA.id_pros_oper and vw.id_credito = DATO_INVA.id_credito  ");
		stringSqlQuery.append(" inner join (  ");
		stringSqlQuery.append(" select         ");
		stringSqlQuery.append(" id_pros_oper,        ");
		stringSqlQuery.append(" id_credito,      ");
		stringSqlQuery.append(" to_number(valor) monto_maximo      ");
		stringSqlQuery.append(" from VALOR_DATO_BURO        ");
		stringSqlQuery.append(" where valor is not null and id_rol = "+rol+" and cve_dato_buro = 'P'  ");
		stringSqlQuery.append(" ) DATO_INVAMAX on vw.id_pros_oper = DATO_INVAMAX.id_pros_oper and vw.id_credito = DATO_INVAMAX.id_credito  ");
		
		stringSqlQuery.append(" inner join(  ");
		stringSqlQuery.append(" SELECT  ");
		stringSqlQuery.append(" b.id_pros_oper,  ");
		stringSqlQuery.append(" b.mop,  ");
		stringSqlQuery.append(" SUM(b.monto_maximo_sumado) AS monto_maximo_sumado_total  ");
		stringSqlQuery.append(" FROM (  ");
		stringSqlQuery.append(" SELECT   ");
		stringSqlQuery.append(" id_pros_oper,  ");
		stringSqlQuery.append(" id_credito,  ");
		stringSqlQuery.append(" MAX(CASE WHEN cve_dato_buro = 'B' THEN valor END) AS mop,  ");
		stringSqlQuery.append(" SUM(CASE WHEN cve_dato_buro = 'P' THEN TO_NUMBER(valor) ELSE 0 END) AS monto_maximo_sumado  ");
		stringSqlQuery.append(" FROM valor_dato_buro  ");
		stringSqlQuery.append(" WHERE id_rol = "+rol+"  ");
		stringSqlQuery.append(" AND valor IS NOT NULL  ");
		stringSqlQuery.append(" AND id_pros_oper = "+idProsOper+"   ");
		stringSqlQuery.append(" GROUP BY id_pros_oper, id_credito  ");
		stringSqlQuery.append(" ) b  ");
		stringSqlQuery.append(" GROUP BY b.id_pros_oper, b.mop  ");
		stringSqlQuery.append(" ORDER BY b.mop  ");
		stringSqlQuery.append(" )UNIR_MAX on vw.id_pros_oper = UNIR_MAX.id_pros_oper and DATO_INVA.mop = UNIR_MAX.mop ");
		
		stringSqlQuery.append(" where vw.valor is not null and vw.id_rol = "+rol+" and cve_dato_buro = 'V'    ");
		stringSqlQuery.append(" and vw.id_pros_oper = "+idProsOper+"  ");
		stringSqlQuery.append(" and vw.valor in ('REVOLVENTE','PAGOS FIJOS','HIPOTECA')  ");
		stringSqlQuery.append(" )  ");
		
		stringSqlQuery.append(" )t ");
		stringSqlQuery.append(" order by otorgante_cuenta asc, monto_maximo desc, id_credito desc ");
		
//		if(TipoCalculadoraSubprime.PRINCIPALES_OTORGANTE_TIPOCUENTA.getClave().equals(tipoCalculadoraSubprime.getClave())){
//			stringSqlQuery.append(" and vw.valor in ('REVOLVENTE','PAGOS FIJOS','HIPOTECA')  ");
//		}else if(TipoCalculadoraSubprime.SECUNDARIAS_OTORGANTE_TIPOCUENTA.getClave().equals(tipoCalculadoraSubprime.getClave())) {
//			stringSqlQuery.append(" and vw.valor not in ('REVOLVENTE','PAGOS FIJOS','HIPOTECA')  ");
//		}

		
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
