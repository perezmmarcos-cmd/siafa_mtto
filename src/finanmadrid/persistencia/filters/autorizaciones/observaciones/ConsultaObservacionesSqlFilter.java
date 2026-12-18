package finanmadrid.persistencia.filters.autorizaciones.observaciones;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.ObservacionOperaciones;

public class ConsultaObservacionesSqlFilter extends SqlFilter{

	private Long idProsOper;
	
	public ConsultaObservacionesSqlFilter(Long idProsOper){
		super();
		this.idProsOper = idProsOper;
	}
		
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select oo.id_observacion_operacion as ID_OBSERVACION_OPERACION ");
		stringSqlQuery.append(",oo.fecha_observacion as FECHA_OBSERVACION ");
		stringSqlQuery.append(",oo.observacion as OBSERVACION ");
		stringSqlQuery.append(",oo.usuario as USUARIO ");
		stringSqlQuery.append(",oo.referencias_personales as referencias_personales ");
		stringSqlQuery.append(",oo.referencias_laborales as referencias_laborales ");
		stringSqlQuery.append(",oo.referencias_aval as referencias_aval ");
		stringSqlQuery.append(",oo.RESULTADO_ESTUDIO_SOCIO as RESULTADO_ESTUDIO_SOCIO ");
		stringSqlQuery.append(",oo.RESULTADO_BURO_MORAL as RESULTADO_BURO_MORAL ");
		stringSqlQuery.append(",oo.RESULTADO_TELEFONICO_MORAL as RESULTADO_TELEFONICO_MORAL ");
		
	}
	
	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {

		stringSqlQuery.append("from observacion_operaciones oo ");
		stringSqlQuery.append("inner join prospecto p on oo.id_observacion_operacion = p.id_accesorio ");
		stringSqlQuery.append("where p.tipo_accesorio = 16 ");
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append("and p.id_pros_oper = :idProsOper ");
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("idProsOper", idProsOper);
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(ObservacionOperaciones.class);
	}
}
