package finanmadrid.persistencia.filters.reportes;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlReporteAccionistas;

public class ReporteAccionistasSqlFilter extends SqlFilter{

	private String fechaIni = "";
	private String fechaFin = "";
	
	public ReporteAccionistasSqlFilter(){
		super();
	}
	
	public ReporteAccionistasSqlFilter(String fechaIni, String fechaFin){
		super();
		this.fechaIni = fechaIni;
		this.fechaFin = fechaFin;
		
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlReporteAccionistas.class);
		
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select pr_op.id_pros_oper ");
		stringSqlQuery.append(" , ca_pro.descripcion propietario ");
		stringSqlQuery.append(" , oper.numero_contrato ");
		stringSqlQuery.append(" , cso.descripcion estatus_credito ");
		stringSqlQuery.append(" , oper.fecha_firma ");
		stringSqlQuery.append(" , mo.razon_social ");
		stringSqlQuery.append(" , mo.rfc rfc_cliente ");
		stringSqlQuery.append(" , trim(fi.nombre) || ' ' ||trim(fi.paterno) || ' ' || trim (fi.materno) nombre ");
		stringSqlQuery.append(" , fi.rfc rfc_accionista ");
		stringSqlQuery.append(" , f_pr_ac.participacion_porcentaje ");
		stringSqlQuery.append(" , case when fi.actividad_empresarial = 1 then 'Fisica-Empresarial' else 'Fisica' end actividad ");
		stringSqlQuery.append(" , cn.descripcion pais ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("	from morales mo, ");
		stringSqlQuery.append("	operaciones oper, ");
		stringSqlQuery.append("	prospecto_operaciones pr_op, ");
		stringSqlQuery.append("	cat_status_operacion cso, ");
		stringSqlQuery.append("	prospecto pr, ");
		stringSqlQuery.append("	prospecto pr_acio, ");
		stringSqlQuery.append("	fmatf_t_prospectos_accionistas f_pr_ac, ");
		stringSqlQuery.append("	fisicas fi, ");
		stringSqlQuery.append("	prospectos_fisicos pr_fi, ");
		stringSqlQuery.append("	fmatf_t_cat_propietario ca_pro, ");
		stringSqlQuery.append("	cat_nacionalidades cn ");
		stringSqlQuery.append("	where mo.id_persona = pr.id_persona  ");
		stringSqlQuery.append("	and pr_op.id_pros_oper = oper.id_pros_oper ");
		stringSqlQuery.append("	and pr_op.cve_status = cso.cve_status ");
		stringSqlQuery.append("	and pr_op.id_pros_oper =  pr.id_pros_oper ");
		stringSqlQuery.append("	and pr.tipo_accesorio = 9 ");
		stringSqlQuery.append("	and pr.id_rol = 1 ");
		stringSqlQuery.append("	and pr.status_activo = 'S' ");
		stringSqlQuery.append("	and pr_op.cve_status in (7,8,19,20,25,58) ");
		stringSqlQuery.append("	and oper.id_propietario = ca_pro.id_propietario ");
		stringSqlQuery.append("	and oper.id_pros_oper =  pr_acio.id_pros_oper (+) ");
		stringSqlQuery.append("	and pr_acio.tipo_accesorio (+) in (23) ");
		stringSqlQuery.append("	and pr_acio.id_rol (+) = 11 ");
		stringSqlQuery.append("	and pr_acio.status_activo (+) = 'S' ");
		stringSqlQuery.append("	and pr_acio.id_accesorio = f_pr_ac.id_pros_accionista (+) ");
		stringSqlQuery.append("	and pr_acio.id_persona = fi.id_persona(+) ");
		stringSqlQuery.append("	and pr_acio.id_accesorio = pr_fi.id_pros_fisico ");
		stringSqlQuery.append("	and pr_fi.cve_nacionalidad = cn.cve_nacionalidad ");

		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		if(!fechaIni.equals("") && !fechaFin.equals("")){
			stringSqlQuery.append(" and oper.fecha_firma between TO_DATE(:fechaIni , 'dd/mm/yyyy hh24:mi:ss') and TO_DATE(:fechaFin , 'dd/mm/yyyy hh24:mi:ss') ");
			stringSqlQuery.append("	order by mo.razon_social, oper.numero_contrato ");
		}else{
			stringSqlQuery.append("	order by mo.razon_social, oper.numero_contrato ");
		}
	}

	@Override
	protected void addOptionalParameters(Query query) {
		if(!fechaIni.equals("")){
			query.setParameter("fechaIni", fechaIni);
		}
		if(!fechaFin.equals("")){
			query.setParameter("fechaFin", fechaFin);
		}

	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
	}

}
