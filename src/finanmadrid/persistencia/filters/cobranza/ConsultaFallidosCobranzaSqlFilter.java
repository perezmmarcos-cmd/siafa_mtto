package finanmadrid.persistencia.filters.cobranza;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.comun.dominio.catalogos.StringUtils;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlConsultaFallidosCobranza;

public class ConsultaFallidosCobranzaSqlFilter extends SqlFilter {
	
	private String contrato;
	private String nombre;
	private String paterno;
	private String materno;
	private Long   idSubEstatus;
	private Long   idPeriodo;
	
	public ConsultaFallidosCobranzaSqlFilter(String contrato, String nombre,
			String paterno, String materno, Long idSubEstatus, Long idPeriodo) {
		super();
		this.contrato = contrato;
		this.nombre = nombre;
		this.paterno = paterno;
		this.materno = materno;
		this.idSubEstatus = idSubEstatus;
		this.idPeriodo = idPeriodo;
	}

	public ConsultaFallidosCobranzaSqlFilter() {
		super();
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlConsultaFallidosCobranza.class);
		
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
			stringSqlQuery.append(prefix + "vw.NOMBRE like  :nombre ");
		}
		if (StringUtils.isNotEmpty(getPaterno()) ){
			stringSqlQuery.append(prefix + "vw.PATERNO like  :paterno ");
		}
		if (StringUtils.isNotEmpty(getMaterno()) ){
			stringSqlQuery.append(prefix + "vw.MATERNO like  :materno ");
		}	
		if (StringUtils.isNotEmpty(getContrato()) ){
			stringSqlQuery.append(prefix + "o.NUMERO_CONTRATO like  :contrato ");
		}
		if (getIdSubEstatus() != null && !getIdSubEstatus().equals(0L)) {
			stringSqlQuery.append("and masc.id_sub_estatus_actual =  :subEstatus ");
		}
		if (getIdPeriodo() != null && !getIdPeriodo().equals(0L)) {
			stringSqlQuery.append("and masc.id_periodo =  :idPeriodo ");
		}
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {

		stringSqlQuery.append("	select  ");
		stringSqlQuery.append("	rownum indicador ");
		//stringSqlQuery.append("	,o.id_oper ");
		stringSqlQuery.append("	,o.numero_contrato ");
		stringSqlQuery.append("	,vw.nombre||' '||nvl(vw.paterno,'')||' '||nvl(vw.materno,'') nombre ");
		//stringSqlQuery.append("	,masc.id_sub_estatus  ");
		stringSqlQuery.append("	,catm.descripcion sub_estatus ");
		stringSqlQuery.append("	,ASESOR.oficina ");
		stringSqlQuery.append("	,prop.descripcion propietario ");
		stringSqlQuery.append("	,catm_ant.descripcion sub_estatus_anterior ");
		stringSqlQuery.append("	,tipo_ca.descripcion tipo_cartera ");
		stringSqlQuery.append("	,peri.periodo ");
		stringSqlQuery.append("	,masc.SUMA_TOTAL_INTERES ");
		stringSqlQuery.append("	,masc.SUMA_TOTAL_CAPITAL ");
		stringSqlQuery.append("	,masc.MONTO_RESERVA ");
		stringSqlQuery.append("	,o.id_pros_oper ");
		
		stringSqlQuery.append("	,masc.total_comision_apertura ");
		stringSqlQuery.append("	,masc.total_iva_comision_apertura ");
		stringSqlQuery.append("	,masc.iva_intereses ");
		stringSqlQuery.append("	,id_fallidos_sub_estatus ");
		stringSqlQuery.append("	,masc.fecha ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		
		
		stringSqlQuery.append("	from operaciones o ");
		stringSqlQuery.append("	inner join FMATF_T_CAT_PROPIETARIO prop on o.ID_PROPIETARIO = prop.ID_PROPIETARIO ");
		stringSqlQuery.append("	inner join fmatf_t_cat_tipos_cartera tipo_ca on o.id_tipo_cartera = tipo_ca.id_tipo_cartera   ");
		stringSqlQuery.append("	inner join vw_clientes_prospecto vw on o.id_pros_oper = vw.id_pros_oper ");
		stringSqlQuery.append("	inner join fmatf_t_fallidos_sub_estatus masc on o.id_oper = masc.id_oper ");
		stringSqlQuery.append("	left join fmatf_cat_sub_estatus catm on masc.id_sub_estatus_actual = catm.id_sub_estatus ");
		stringSqlQuery.append("	left join fmatf_cat_sub_estatus catm_ant on masc.id_sub_estatus_anterior = catm_ant.id_sub_estatus ");
		stringSqlQuery.append("	left join CAT_PERIODOS_CONTABLES peri on masc.id_periodo = peri.id_periodo ");
		stringSqlQuery.append("	left join(   ");
		stringSqlQuery.append("	select   ");
		stringSqlQuery.append("	pro.id_pros_oper  ");
		stringSqlQuery.append("	, dpn1.nombre||' '||dpn1.paterno||' '||dpn1.materno oficina     ");
		stringSqlQuery.append("	, dpn2.nombre||' '||dpn2.paterno||' '||dpn2.materno asesor    ");
		stringSqlQuery.append("	from prospecto_operaciones pro   ");
		stringSqlQuery.append("	inner join datos_per_niveles dpn ON pro.id_datos_per_nivel = dpn.id_datos_per_nivel       ");
		stringSqlQuery.append("	left join datos_per_niveles dpn1 ON dpn1.ID_NIVEL_1 = dpn.ID_NIVEL_1       ");
		stringSqlQuery.append("	and dpn1.ID_NIVEL_2 is null and dpn1.ID_NIVEL_3 is null and dpn1.ID_NIVEL_4 is null and dpn1.ID_NIVEL_5 is null       ");
		stringSqlQuery.append("	left join datos_per_niveles dpn2 ON dpn2.ID_NIVEL_1 =dpn.ID_NIVEL_1 and dpn2.ID_NIVEL_2 =dpn.ID_NIVEL_2 and dpn2.ID_NIVEL_3 is null       ");
		stringSqlQuery.append("	and dpn2.ID_NIVEL_4 is null and dpn2.ID_NIVEL_5 is null       ");
		stringSqlQuery.append("	left join datos_per_niveles dpn3 ON dpn3.ID_NIVEL_1 = dpn.ID_NIVEL_1 and dpn3.ID_NIVEL_2 = dpn.ID_NIVEL_2       ");
		stringSqlQuery.append("	and dpn3.ID_NIVEL_3 = dpn.ID_NIVEL_3 and dpn3.ID_NIVEL_4 is null and dpn3.ID_NIVEL_5 is null       ");
		stringSqlQuery.append("	left join datos_per_niveles dpn4 ON dpn4.ID_NIVEL_1 =dpn.ID_NIVEL_1 and dpn4.ID_NIVEL_2 =dpn.ID_NIVEL_2       ");
		stringSqlQuery.append("	and dpn4.ID_NIVEL_3 =dpn.ID_NIVEL_3 and dpn4.ID_NIVEL_4=dpn.ID_NIVEL_4 and dpn4.ID_NIVEL_5 is null       ");
		stringSqlQuery.append("	left join datos_per_niveles dpn5 ON dpn5.ID_NIVEL_1 =dpn.ID_NIVEL_1 and dpn5.ID_NIVEL_2 = dpn.ID_NIVEL_2       ");
		stringSqlQuery.append("	and dpn5.ID_NIVEL_3 =dpn.ID_NIVEL_3 and dpn5.ID_NIVEL_4=dpn.ID_NIVEL_4 and dpn5.ID_NIVEL_5 = dpn.ID_NIVEL_5       ");
		stringSqlQuery.append(" left join  cat_nivel_1 cn_1 ON  dpn.id_nivel_1 = cn_1.id_nivel_1      ");
		stringSqlQuery.append(" where cn_1.visible = 'S'     ");
		//stringSqlQuery.append("	where dpn.id_nivel_1 in (1,2,3,4,112,115,117,128,129,136,166,  5,6,9,10,99,102,103,105,107,108,109,7,8,111,140,11)      ");
		stringSqlQuery.append("	)ASESOR on o.id_pros_oper = ASESOR.id_pros_oper    ");
		
		stringSqlQuery.append("	where o.id_pros_oper is not null  ");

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
