package finanmadrid.persistencia.filters.credito;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlConsultaListasNegras;

public class ConsultaListasNegrasSqlFilter extends SqlFilter {
	public enum ModeProcessOpcionListasNegras{NOMBRE,RFC};
	private ModeProcessOpcionListasNegras process;

	
	private String nombre;
	private String paterno;
	private String materno;
	private String rfc;


	public ConsultaListasNegrasSqlFilter(ModeProcessOpcionListasNegras process, String nombre, String paterno,
			String materno) {
		super();
		this.process = process;
		this.nombre = nombre;
		this.paterno = paterno;
		this.materno = materno;
	}

	public ConsultaListasNegrasSqlFilter(ModeProcessOpcionListasNegras process, String rfc) {
		super();
		this.process = process;
		this.rfc = rfc;
	}

	public ConsultaListasNegrasSqlFilter() {
		super();
	}
	

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append("	SELECT  ");
		stringSqlQuery.append("	li.id_listas_negras ");
		stringSqlQuery.append("	,li.id_pros_oper ");
		stringSqlQuery.append("	,li.nombre ");
		stringSqlQuery.append("	,li.paterno ");
		stringSqlQuery.append("	,li.materno ");
		stringSqlQuery.append("	,li.rfc ");
		stringSqlQuery.append("	,case when li.id_rol = 1 then 'TITULAR' else 'AVAL' end rol ");
		stringSqlQuery.append("	,carga.descripcion tipo_carga ");
		stringSqlQuery.append("	,li.institucion_bancaria      ");
		stringSqlQuery.append("	,li.identificacion            ");
		stringSqlQuery.append("	,li.comprobante_de_ingresos   ");
		stringSqlQuery.append("	,li.comprobante_de_domicilio  ");
		stringSqlQuery.append("	,li.estudio_o_visita          ");
		stringSqlQuery.append("	,li.comentarios_relevantes    ");
		stringSqlQuery.append("	,pre.descripcion presuntamente ");
		stringSqlQuery.append("	,cat.descripcion estatus ");
		stringSqlQuery.append("	,li.fecha    ");
		
		switch(process)
		{
		case NOMBRE:
			stringSqlQuery.append("	,'NOMBRE' tipo_busqueda ");
		break;
		case RFC:
			stringSqlQuery.append("	,'RFC' tipo_busqueda ");
		break;
			
		}
	

		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		
		switch(process)
		{
		case NOMBRE:
			stringSqlQuery.append("	FROM fmatf_t_listas_negras li ");
			stringSqlQuery.append("	inner join prospecto_operaciones pro on li.id_pros_oper = pro.id_pros_oper ");
			stringSqlQuery.append("	inner join cat_status_operacion cat on pro.cve_status = cat.cve_status ");
			stringSqlQuery.append("	inner join fmatf_cat_carga_listas_negras carga on li.id_carga = carga.ID_CARGA ");
			
			stringSqlQuery.append("	inner join fmatf_cat_carga_listas_negras carga on li.id_carga = carga.ID_CARGA ");
			stringSqlQuery.append("	left join fmatf_cat_presuntamente_alterado pre on li.id_presuntamente = pre.id_presuntamente ");
			stringSqlQuery.append("	where li.nombre like '%"+getNombre()+"%' and li.paterno like '%"+getPaterno()+"%' and li.materno like '%"+getMaterno()+"%' ");

		break;
		case RFC:
			stringSqlQuery.append("	FROM fmatf_t_listas_negras li ");
			stringSqlQuery.append("	inner join prospecto_operaciones pro on li.id_pros_oper = pro.id_pros_oper ");
			stringSqlQuery.append("	inner join cat_status_operacion cat on pro.cve_status = cat.cve_status ");

			stringSqlQuery.append("	inner join fmatf_cat_carga_listas_negras carga on li.id_carga = carga.ID_CARGA ");
			stringSqlQuery.append("	left join fmatf_cat_presuntamente_alterado pre on li.id_presuntamente = pre.id_presuntamente ");
			stringSqlQuery.append("	where li.rfc like '%"+getRfc()+"%' ");

		break;
			
		}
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

	public ModeProcessOpcionListasNegras getProcess() {
		return process;
	}

	public void setProcess(ModeProcessOpcionListasNegras process) {
		this.process = process;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getPaterno() {
		return paterno;
	}

	public void setPaterno(String paterno) {
		this.paterno = paterno;
	}

	public String getMaterno() {
		return materno;
	}

	public void setMaterno(String materno) {
		this.materno = materno;
	}

	public String getRfc() {
		return rfc;
	}

	public void setRfc(String rfc) {
		this.rfc = rfc;
	}
	
	
	
	
}
