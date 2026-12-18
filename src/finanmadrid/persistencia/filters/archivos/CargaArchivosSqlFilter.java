package finanmadrid.persistencia.filters.archivos;

import org.apache.commons.lang.StringUtils;
import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.dominio.archivos.ArchivoConstantes.Archivos;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlCargaArchivos;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class CargaArchivosSqlFilter extends SqlFilter {
	
	private String fechaInicial;
	private String fechaFinal;
	private String nombreArchivo;
	private Archivos archivo;
	
	
	public CargaArchivosSqlFilter(Archivos archivo) {
		super();
		this.archivo = archivo;
	}


	public CargaArchivosSqlFilter(Archivos archivo, String fechaInicial,String fechaFinal, String nombreArchivo) {
		super();
		this.archivo = archivo;
		this.fechaInicial = fechaInicial;
		this.fechaFinal = fechaFinal;
		this.nombreArchivo = nombreArchivo;
	}


	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {

		stringSqlQuery.append("	select  ");
		stringSqlQuery.append("	 ca.id_carga_archivo ");
		stringSqlQuery.append("	,ca.nombre_archivo ");
		stringSqlQuery.append("	,ca.registros_correctos ");
		stringSqlQuery.append("	,ca.registros_incorrectos ");
		stringSqlQuery.append("	,ca.fecha_creacion ");
		stringSqlQuery.append("	,b.descripcion as archivo_estatus ");
		stringSqlQuery.append("	,NULL as tipo_carga ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("	from fmatf_t_carga_archivo ca ");
		stringSqlQuery.append("	inner join fmatf_t_archivos a on ca.id_archivo = a.id_archivo ");
		stringSqlQuery.append("	inner join fmatf_t_cat_archivo_estatus b on ca.id_estatus_archivo = b.id_estatus_archivo ");
//		stringSqlQuery.append("	inner join fmatf_t_cat_tipo_carga c on ca.id_tipo_carga = c.id_tipo_carga ");
		
		
	}
	
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("	where a.nombre_archivo =  :nombreArchivo  ");
		
		if (StringUtils.isNotBlank(nombreArchivo)) {
			stringSqlQuery.append("	and ca.nombre_archivo like '%"+nombreArchivo+"%'  ");
		}
		
		if (StringUtils.isNotBlank(fechaInicial)) {
			stringSqlQuery.append("	and trunc(ca.fecha_creacion) >= to_date('"+fechaInicial+"','dd/mm/yyyy') ");
		}
		
		if (StringUtils.isNotBlank(fechaFinal)) {
			stringSqlQuery.append("	and trunc(ca.fecha_creacion) <= to_date('"+fechaFinal+"','dd/mm/yyyy') ");
		}
		
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("nombreArchivo", archivo.getNombreArchivo());
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
	}

	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlCargaArchivos.class);
	}
	
}
