package finanmadrid.persistencia.filters.soporte;

import org.apache.commons.lang.StringUtils;
import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.soporte.SqlProcesosActivos;

/**
 * 
 * @author AMARROQUIN
 * @since 20170828
 *
 */
public final class ProcesosActivosSqlFilter extends SqlFilter {
	
	private Long idProceso;
	private String descripcion;
	private String activo;
	
	
	public ProcesosActivosSqlFilter(Long idProceso, String descripcion, String activo) {
		super();
		this.idProceso = idProceso;
		this.descripcion = descripcion;
		this.activo = activo;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		 stringSqlQuery.append("select pa.id ");
		 stringSqlQuery.append(", pa.id_proceso ");
		 stringSqlQuery.append(", pn.descripcion proceso ");
		 stringSqlQuery.append(", pa.id_usuario ");
		 stringSqlQuery.append(", cu.usuario ");
		 stringSqlQuery.append(", pa.activo ");
		 stringSqlQuery.append(", pa.inicio ");
		 stringSqlQuery.append(", pa.fin ");
		 stringSqlQuery.append(", pa.descripcion ");
		 
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from FMATF_T_PROCESOS_ACTIVOS pa ");
		 stringSqlQuery.append("left join FMATF_T_CAT_PROCESOS_NEGOCIO pn on pa.id_proceso = pn.id_proceso ");
		 stringSqlQuery.append("left join CAT_USUARIOS cu on pa.id_usuario = cu.id_usuario ");
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		String claus = "where ";
		
		if (idProceso != null) {
			stringSqlQuery.append(claus+ "pa.id_proceso = :idProceso ");
			claus = "and ";
		}
		
		if (StringUtils.isNotBlank(descripcion)) {
			stringSqlQuery.append(claus+ "pa.descripcion like :descripcion ");
			claus = "and ";
		}
		
		if (StringUtils.isNotBlank(activo)) {
			stringSqlQuery.append(claus+ "pa.activo like :activo ");
		}
		
		
	}

	@Override
	protected void addOptionalParameters(Query query) {
		if (idProceso != null) {
			query.setParameter("idProceso", idProceso);
		}
		
		if (StringUtils.isNotBlank(descripcion)) {
			query.setParameter("descripcion", "%"+descripcion+"%");
		}
		
		if (StringUtils.isNotBlank(activo)) {
			query.setParameter("activo", "%"+activo+"%");
		}
		
		
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlProcesosActivos.class);
		
	}
	
}
