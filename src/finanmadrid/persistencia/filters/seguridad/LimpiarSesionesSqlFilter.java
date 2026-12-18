package finanmadrid.persistencia.filters.seguridad;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;

public class LimpiarSesionesSqlFilter extends SqlFilter{
	public enum ActualizarSesiones{UPDATE};
	private ActualizarSesiones procesamiento;
	
	@Override
	protected void addEntidad(SQLQuery query) {
		
	}
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
	}
	@Override
	protected void addOptionalParameters(Query query) {
		
	}
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		
	}
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		switch(procesamiento)
		{
		case UPDATE:
			stringSqlQuery.append("	update fmatf_t_bitacora_logeo set control_sesiones = 0, control_pantallas_password = null, id_tipo_sesion = 1, fecha_ultima_sesion = sysdate   ");						
			break;
		}
	}
	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		
	}
	public ActualizarSesiones getProcesamiento() {
		return procesamiento;
	}
	public void setProcesamiento(ActualizarSesiones procesamiento) {
		this.procesamiento = procesamiento;
	}

}
