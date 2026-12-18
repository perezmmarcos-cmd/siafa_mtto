package finanmadrid.persistencia.filters.credito;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlConsultasRecientesApertura;

public class ConsultasRecientesAperturaFormalizaSqlFilter extends SqlFilter {
	private Long idProsOper;
	private String rol;

	public ConsultasRecientesAperturaFormalizaSqlFilter(Long idProsOper, String rol) {
		super();
		this.idProsOper = idProsOper;
		this.rol = rol;
	}


	public ConsultasRecientesAperturaFormalizaSqlFilter() {
		super();
	}
	

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" pro.id_pros_oper  ");
		stringSqlQuery.append(" ,QQ.limite_credito  ");
		stringSqlQuery.append(" ,to_char(vw.VALOR) fecha_apertura  ");
		stringSqlQuery.append(" ,vw.ID_DATO_BURO_FORMALIZA identificador ");
		stringSqlQuery.append(" ,to_date(vw.VALOR,'dd/mm/yyyy') fecha_apertura_date  ");
		
		

	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" from prospecto_operaciones pro  ");
		stringSqlQuery.append(" inner join FMATF_T_VALOR_DATO_BURO_FORMALIZA vw on pro.id_pros_oper = vw.id_pros_oper  ");
		stringSqlQuery.append(" inner join(  ");
		stringSqlQuery.append(" select     ");
		stringSqlQuery.append(" vw.id_pros_oper  ");
		stringSqlQuery.append(" ,vw.valor limite_credito  ");
		stringSqlQuery.append(" ,vw.id_credito  ");
		stringSqlQuery.append(" from FMATF_T_VALOR_DATO_BURO_FORMALIZA vw    ");
		stringSqlQuery.append(" where vw.valor is not null and vw.id_rol = "+rol+" and vw.cve_dato_buro = 'Q' and vw.id_rol = "+rol+"  ");
		stringSqlQuery.append(" )QQ on pro.id_pros_oper =QQ.id_pros_oper and QQ.id_credito = vw.id_credito  ");
		stringSqlQuery.append(" where vw.valor is not null and vw.id_rol = "+rol+" and vw.cve_dato_buro = 'E' and vw.id_rol = "+rol+"  ");
		stringSqlQuery.append(" and vw.id_pros_oper = "+idProsOper+" order by to_date(vw.VALOR,'dd/mm/yyyy') desc  ");		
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
		query.addEntity(SqlConsultasRecientesApertura.class);

	}
	
}
