package finanmadrid.persistencia.filters.procesos.cierre;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;

public class DeleteAsientosCierreFilter   extends SqlFilter{

	
	private Long idPeriodo;
	private String nombreArchivo; 

	public DeleteAsientosCierreFilter(final Long idPeriodo,final String nombreArchivo) {
		super();
		this.idPeriodo = idPeriodo;
		this.nombreArchivo=nombreArchivo;
	}
	
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" delete   ");
		// No se optienen los siguientes resultados por que resilta en query´s inecesarios para el proposito INICIAL del filter. Este criterio puede ser modificado
		
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {		
		stringSqlQuery.append(" asientos_txt ");		
		stringSqlQuery.append("where periodo= :idPeriodo ");
		stringSqlQuery.append("and nombre_archivo = :nombreArchivo ");
		
		
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		
			query.setParameter("idPeriodo",idPeriodo);
			query.setParameter("nombreArchivo",nombreArchivo);
		
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {}

	@Override
	protected void addEntidad(SQLQuery query) {
	
	}
	
}
