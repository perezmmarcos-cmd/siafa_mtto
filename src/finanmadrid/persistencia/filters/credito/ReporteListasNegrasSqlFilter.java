package finanmadrid.persistencia.filters.credito;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlConsultaListasNegras;

public class ReporteListasNegrasSqlFilter extends SqlFilter {
	private String fechaInicio;
	private String fechaFinal;

	public ReporteListasNegrasSqlFilter(String fechaInicio, String fechaFinal) {
		super();
		this.fechaInicio = fechaInicio;
		this.fechaFinal = fechaFinal;
	}


	public ReporteListasNegrasSqlFilter() {
		super();
	}
	

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		

		stringSqlQuery.append("	SELECT  	 ");
		stringSqlQuery.append("	li.id_listas_negras 	 ");
		stringSqlQuery.append("	,li.id_pros_oper 	 ");
		stringSqlQuery.append("	,li.nombre 	 ");
		stringSqlQuery.append("	,li.paterno 	 ");
		stringSqlQuery.append("	,li.materno 	 ");
		stringSqlQuery.append("	,li.rfc 	 ");
		stringSqlQuery.append("	,case when li.id_rol = 1 then 'TITULAR' else 'AVAL' end rol 	 ");
		stringSqlQuery.append("	,carga.descripcion tipo_carga 	 ");
		stringSqlQuery.append("	,li.institucion_bancaria      	 ");
		stringSqlQuery.append("	,li.identificacion            	 ");
		stringSqlQuery.append("	,li.comprobante_de_ingresos   	 ");
		stringSqlQuery.append("	,li.comprobante_de_domicilio  	 ");
		stringSqlQuery.append("	,li.estudio_o_visita          	 ");
		stringSqlQuery.append("	,li.comentarios_relevantes    	 ");
		stringSqlQuery.append("	,pre.descripcion presuntamente 	 ");
		stringSqlQuery.append("	,cat.descripcion estatus 	 ");
		stringSqlQuery.append("	,li.fecha  	 ");
		stringSqlQuery.append("	,'' tipo_busqueda ");

		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append("	FROM fmatf_t_listas_negras li 	 ");
		stringSqlQuery.append("	inner join prospecto_operaciones pro on li.id_pros_oper = pro.id_pros_oper 	 ");
		stringSqlQuery.append("	inner join cat_status_operacion cat on pro.cve_status = cat.cve_status 	 ");
		stringSqlQuery.append("	inner join fmatf_cat_carga_listas_negras carga on li.id_carga = carga.ID_CARGA 	 ");
		stringSqlQuery.append("	left join fmatf_cat_presuntamente_alterado pre on li.id_presuntamente = pre.id_presuntamente 	 ");
		stringSqlQuery.append("	where li.fecha between to_date('"+getFechaInicio()+"','dd/mm/yyyy') and to_date('"+getFechaFinal()+"','dd/mm/yyyy') ");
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
		query.addEntity(SqlConsultaListasNegras.class);

	}


	public String getFechaInicio() {
		return fechaInicio;
	}


	public void setFechaInicio(String fechaInicio) {
		this.fechaInicio = fechaInicio;
	}


	public String getFechaFinal() {
		return fechaFinal;
	}


	public void setFechaFinal(String fechaFinal) {
		this.fechaFinal = fechaFinal;
	}
	
	
}
