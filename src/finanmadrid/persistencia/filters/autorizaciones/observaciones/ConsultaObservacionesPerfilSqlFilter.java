package finanmadrid.persistencia.filters.autorizaciones.observaciones;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlObservacionPerfil;

public class ConsultaObservacionesPerfilSqlFilter extends SqlFilter{

	private Long idProsOper;
	private Long cvePerfil;
	public ConsultaObservacionesPerfilSqlFilter(Long idProsOper){
		super();
		this.idProsOper = idProsOper;
	}
	
	public ConsultaObservacionesPerfilSqlFilter(Long idProsOper, Long cvePerfil) {
		super();
		this.idProsOper = idProsOper;
		this.cvePerfil = cvePerfil;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select oo.id_observacion_operacion as ID_OBSERVACION_OPERACION ");
		stringSqlQuery.append(",oo.fecha_observacion as FECHA_OBSERVACION ");
		stringSqlQuery.append(",oo.observacion as OBSERVACION ");
		stringSqlQuery.append(",oo.usuario as USUARIO ");
		stringSqlQuery.append(",cp.descripcion as PERFIL ");
	
	}
	
	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {

		stringSqlQuery.append("from observacion_operaciones oo ");
		stringSqlQuery.append("inner join prospecto p on oo.id_observacion_operacion = p.id_accesorio ");
		stringSqlQuery.append("inner join cat_usuarios cu on cu.usuario = oo.usuario ");
		stringSqlQuery.append("inner join rel_usuario_perfiles rup on rup.id_usuario = cu.id_usuario ");
		stringSqlQuery.append("inner join cat_perfiles cp on cp.cve_perfil = rup.cve_perfil ");
		stringSqlQuery.append("where p.tipo_accesorio = 16 ");
		if(cvePerfil.equals(112L) || cvePerfil.equals(113L)  || cvePerfil.equals(114L)  ){
			//stringSqlQuery.append("and SUBSTR(oo.observacion||'000000000000000',0,14) <> 'NOTAS_INTERNAS'  ");
		}
		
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
		query.addEntity(SqlObservacionPerfil.class);
	}
}
