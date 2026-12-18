package finanmadrid.persistencia.filters.regulatorios.eprc;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.comun.dominio.catalogos.StringUtils;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlConsultaEprcCiBanco;

public class ConsultaEprcCiBancoSqlFilter extends SqlFilter {
	
	private String contrato;
	private String nombre;
	private String paterno;
	private String materno;
	private Long   idSubEstatus;
	private Long   idPeriodo;
	
	public ConsultaEprcCiBancoSqlFilter(String contrato, String nombre,
			String paterno, String materno, Long idSubEstatus, Long idPeriodo) {
		super();
		this.contrato = contrato;
		this.nombre = nombre;
		this.paterno = paterno;
		this.materno = materno;
		this.idSubEstatus = idSubEstatus;
		this.idPeriodo = idPeriodo;
	}

	public ConsultaEprcCiBancoSqlFilter() {
		super();
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlConsultaEprcCiBanco.class);
		
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}

	@Override
	protected void addOptionalParameters(Query query) {
		
			 if (StringUtils.isNotEmpty(getNombre())){
				 query.setParameter("nombre","%" + getNombre() + "%");
			 }
			 if (StringUtils.isNotEmpty(getPaterno())){
				 query.setParameter("paterno","%" + getPaterno() + "%");
			 }
			 if (StringUtils.isNotEmpty(getMaterno())){
				 query.setParameter("materno","%" + getMaterno() + "%");
			 }
			 if (StringUtils.isNotEmpty(getContrato())){
				 query.setParameter("contrato","%" + getContrato() + "%");
			 }
			 if (getIdSubEstatus() != null && !getIdSubEstatus().equals(0L)) {
				query.setParameter("subEstatus", getIdSubEstatus());
			 }
			 if (getIdPeriodo() != null && !getIdPeriodo().equals(0L)) {
					query.setParameter("idPeriodo", getIdPeriodo());
			 }		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		String prefix = " and ";
		if (StringUtils.isNotEmpty(getNombre()) ){
			stringSqlQuery.append(prefix + "DATO.NOMBRE like  :nombre ");
		}
		if (StringUtils.isNotEmpty(getPaterno()) ){
			stringSqlQuery.append(prefix + "DATO.PATERNO like  :paterno ");
		}
		if (StringUtils.isNotEmpty(getMaterno()) ){
			stringSqlQuery.append(prefix + "DATO.MATERNO like  :materno ");
		}	
		if (StringUtils.isNotEmpty(getContrato()) ){
			stringSqlQuery.append(prefix + "DATO.NUMERO_CONTRATO like  :contrato ");
		}
		if (getIdSubEstatus() != null && !getIdSubEstatus().equals(0L)) {
			stringSqlQuery.append("and DATO.etapa_actual =  :subEstatus ");
		}
		if (getIdPeriodo() != null && !getIdPeriodo().equals(0L)) {
			stringSqlQuery.append("and DATO.id_periodo =  :idPeriodo ");
		}
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append("	select  ");
		stringSqlQuery.append("	rownum indicador ");
		stringSqlQuery.append("	,DATO.nombre ");
		stringSqlQuery.append("	,DATO.sub_estatus ");
		stringSqlQuery.append("	,DATO.sub_estatus_anterior ");
		stringSqlQuery.append("	,DATO.tipo_cartera ");
		stringSqlQuery.append("	,DATO.periodo ");
		stringSqlQuery.append("	,DATO.monto_reserva ");
		stringSqlQuery.append("	,DATO.id_periodo ");
		
		
		
		stringSqlQuery.append("	,DATO.nombre_completo ");
		stringSqlQuery.append("	,DATO.NOMBRE ");
		stringSqlQuery.append("	,DATO.PATERNO ");
		stringSqlQuery.append("	,DATO.MATERNO ");
		stringSqlQuery.append("	,DATO.NUMERO_CONTRATO ");
		stringSqlQuery.append("	,DATO.etapa_actual ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		
		
		stringSqlQuery.append("	from ( ");
		
		stringSqlQuery.append("	select  ");
		stringSqlQuery.append("	eprc.id_oper ");
		stringSqlQuery.append("	,eprc.etapa_actual ");
		stringSqlQuery.append("	,nvl(vw.nombre,'')||' '||nvl(vw.paterno,'')||' '||nvl(vw.materno,'') nombre_completo ");
		stringSqlQuery.append("	,eprc.monto_reserva ");
		stringSqlQuery.append("	,conta.periodo ");
		stringSqlQuery.append("	,tipo_ca.descripcion tipo_cartera ");
		stringSqlQuery.append("	,catm.descripcion sub_estatus ");
		stringSqlQuery.append("	,catm_ant.descripcion sub_estatus_anterior ");
		stringSqlQuery.append("	,eprc.id_periodo ");
		stringSqlQuery.append("	,vw.NOMBRE ");
		stringSqlQuery.append("	,vw.PATERNO ");
		stringSqlQuery.append("	,vw.MATERNO ");
		stringSqlQuery.append("	,o.NUMERO_CONTRATO ");
		stringSqlQuery.append("	from FMATF_T_EPRC_CIBCO_COMERCIAL eprc ");
		stringSqlQuery.append("	left join fmatf_cat_sub_estatus catm on eprc.etapa_actual = catm.id_sub_estatus ");
		stringSqlQuery.append("	left join fmatf_cat_sub_estatus catm_ant on eprc.etapa_anterior = catm_ant.id_sub_estatus ");
		stringSqlQuery.append("	inner join cat_periodos_contables conta on eprc.id_periodo = conta.id_periodo ");
		stringSqlQuery.append("	inner join operaciones o on eprc.id_oper = o.id_oper ");
		stringSqlQuery.append("	inner join fmatf_t_cat_tipos_cartera tipo_ca on o.id_tipo_cartera = tipo_ca.id_tipo_cartera ");
		stringSqlQuery.append("	inner join vw_clientes_prospecto vw on o.id_pros_oper = vw.id_pros_oper ");
	
		stringSqlQuery.append("	union all ");
		
		stringSqlQuery.append("	select  ");
		stringSqlQuery.append("	eprc.id_oper ");
		stringSqlQuery.append("	,eprc.etapa_actual ");
		stringSqlQuery.append("	,nvl(vw.nombre,'')||' '||nvl(vw.paterno,'')||' '||nvl(vw.materno,'') nombre_completo ");
		stringSqlQuery.append("	,eprc.monto_reserva ");
		stringSqlQuery.append("	,conta.periodo ");
		stringSqlQuery.append("	,tipo_ca.descripcion tipo_cartera ");
		stringSqlQuery.append("	,catm.descripcion sub_estatus ");
		stringSqlQuery.append("	,catm_ant.descripcion sub_estatus_anterior ");
		stringSqlQuery.append("	,eprc.id_periodo ");
		stringSqlQuery.append("	,vw.NOMBRE ");
		stringSqlQuery.append("	,vw.PATERNO ");
		stringSqlQuery.append("	,vw.MATERNO ");
		stringSqlQuery.append("	,o.NUMERO_CONTRATO ");
		
		stringSqlQuery.append("	from FMATF_T_EPRC_CIBCO_CONSUMO eprc ");
		stringSqlQuery.append("	left join fmatf_cat_sub_estatus catm on eprc.etapa_actual = catm.id_sub_estatus ");
		stringSqlQuery.append("	left join fmatf_cat_sub_estatus catm_ant on eprc.etapa_anterior = catm_ant.id_sub_estatus ");
		stringSqlQuery.append("	inner join cat_periodos_contables conta on eprc.id_periodo = conta.id_periodo ");
		stringSqlQuery.append("	inner join operaciones o on eprc.id_oper = o.id_oper ");
		stringSqlQuery.append("	inner join fmatf_t_cat_tipos_cartera tipo_ca on o.id_tipo_cartera = tipo_ca.id_tipo_cartera ");
		stringSqlQuery.append("	inner join vw_clientes_prospecto vw on o.id_pros_oper = vw.id_pros_oper ");
		stringSqlQuery.append("	)DATO ");
		
		stringSqlQuery.append("	where DATO.periodo is not null  ");

	}

	public String getContrato() {
		return contrato;
	}

	public void setContrato(String contrato) {
		this.contrato = contrato;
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

	public Long getIdSubEstatus() {
		return idSubEstatus;
	}

	public void setIdSubEstatus(Long idSubEstatus) {
		this.idSubEstatus = idSubEstatus;
	}

	public Long getIdPeriodo() {
		return idPeriodo;
	}

	public void setIdPeriodo(Long idPeriodo) {
		this.idPeriodo = idPeriodo;
	}

	
	
	
}
