package finanmadrid.persistencia.filters.credito;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlDetalleConsultaBuro;

public class DetalleConsultaBuroFormalizaSqlFilter extends SqlFilter {
	private Long idProsOper;
	private String tipoPersona;





	public DetalleConsultaBuroFormalizaSqlFilter(Long idProsOper, String tipoPersona) {
		super();
		this.idProsOper = idProsOper;
		this.tipoPersona = tipoPersona;
	}


	public DetalleConsultaBuroFormalizaSqlFilter() {
		super();
	}
	

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		if("1".equals(tipoPersona)){
			stringSqlQuery.append(" SELECT   ");
			stringSqlQuery.append(" uu.id_detalle_buro_formal ID_DETALLE_BURO  ");
			stringSqlQuery.append(" ,uu.OTORGANTE  ");
			stringSqlQuery.append(" ,to_date(uu.fecha_consulta,'dd/mm/yyyy') fecha_consulta  ");
			stringSqlQuery.append(" ,uu.RESPONSABILIDAD  ");
			stringSqlQuery.append(" ,uu.TIPO_CONTRATO  ");
			stringSqlQuery.append(" ,uu.IMPORTE  ");
			stringSqlQuery.append(" ,uu.id_pros_oper   ");
		}
		
//		else if("2".equals(tipoPersona)){
//			stringSqlQuery.append(" SELECT   ");
//			stringSqlQuery.append(" uu.ID_DETALLE_BURO_aval ID_DETALLE_BURO  ");
//			stringSqlQuery.append(" ,uu.OTORGANTE  ");
//			stringSqlQuery.append(" ,to_date(uu.fecha_consulta,'dd/mm/yyyy') fecha_consulta  ");
//			stringSqlQuery.append(" ,uu.RESPONSABILIDAD  ");
//			stringSqlQuery.append(" ,uu.TIPO_CONTRATO  ");
//			stringSqlQuery.append(" ,uu.IMPORTE  ");
//			stringSqlQuery.append(" ,uu.id_pros_oper   ");
//		}
		
	
	
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		
		if("1".equals(tipoPersona)){
			stringSqlQuery.append(" FROM fmatft_t_detalle_consultas_formal uu  ");
			stringSqlQuery.append(" where uu.id_pros_oper= "+idProsOper+"  ");
			//stringSqlQuery.append(" and uu.OTORGANTE = 'FINANMADRID'  ");
			stringSqlQuery.append(" order by to_date(uu.fecha_consulta,'dd/mm/yyyy') desc   ");
		
		}
		
//		else if("2".equals(tipoPersona)){
//			stringSqlQuery.append(" FROM fmatft_t_detalle_consultas_aval uu  ");
//			stringSqlQuery.append(" where uu.id_pros_oper= "+idProsOper+"  ");
//			//stringSqlQuery.append(" and uu.OTORGANTE = 'FINANMADRID'  ");
//			stringSqlQuery.append(" order by to_date(uu.fecha_consulta,'dd/mm/yyyy') desc   ");
//			
//		}
//		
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
		query.addEntity(SqlDetalleConsultaBuro.class);

	}
	
}
