package finanmadrid.persistencia.filters.reportes;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlReporteProductividad;

public class ReporteProductividadSqlFilter extends SqlFilter{

	private String fechaIni = "";
	private String fechaFin = "";
	private Long idUsuario = null;
	
	public ReporteProductividadSqlFilter(){
		super();
	}
	
	public ReporteProductividadSqlFilter(String fechaIni, String fechaFin){
		super();
		this.fechaIni = fechaIni;
		this.fechaFin = fechaFin;
		
	}
	
	public ReporteProductividadSqlFilter(String fechaIni, String fechaFin, Long idUsuario){
		super();
		this.fechaIni = fechaIni;
		this.fechaFin = fechaFin;
		this.idUsuario = idUsuario;
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlReporteProductividad.class);
		
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select rownum id_prod, cu.usuario ");
		stringSqlQuery.append(" , dpn.nombre ");
		stringSqlQuery.append(" , dpn.paterno ");
		stringSqlQuery.append(" , dpn.materno ");
		stringSqlQuery.append(" , oper.numero_contrato ");
		stringSqlQuery.append(" , ac_rcli.fecha ");
		stringSqlQuery.append(" , cat_rcli.descripcion ");
		stringSqlQuery.append(" , ac_rcli.comentario ");
		
		stringSqlQuery.append(" , cat_segui.descripcion seguimiento ");
		stringSqlQuery.append(" , cat_acti.descripcion  accion  ");
		
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("	from acciones_cobranza ac_rcli, "); 
		stringSqlQuery.append("	rel_detalle_cartera rdc_rcli, "); 
		stringSqlQuery.append("	cat_respuesta_cliente cat_rcli, ");
		stringSqlQuery.append("	CAT_SEGUIMIENTO_COBRANZA cat_segui, ");
		stringSqlQuery.append("	CAT_ACTIVIDAD_COBRANZA cat_acti, ");
		
		
		
		
		stringSqlQuery.append("	cat_usuarios cu, ");
		stringSqlQuery.append("	rel_usuario_nivel run, ");
		stringSqlQuery.append("	datos_per_niveles dpn, ");
		stringSqlQuery.append("	operaciones oper ");
		stringSqlQuery.append("	where rdc_rcli.id_rel_detalle_cartera = ac_rcli.id_rel_detalle_cartera ");
		stringSqlQuery.append("	and ac_rcli.id_usuario = cu.id_usuario ");
		stringSqlQuery.append("	and run.id_usuario = cu.id_usuario ");
		stringSqlQuery.append("	and run.id_datos_per_nivel = dpn.id_datos_per_nivel ");
		stringSqlQuery.append("	and ac_rcli.id_resp_cliente = cat_rcli.id_resp_cliente (+) ");
		stringSqlQuery.append("	and ac_rcli.id_seguimiento = cat_segui.id_seguimiento (+) ");
		stringSqlQuery.append("	and ac_rcli.id_actividad_cobranza = cat_acti.id_actividad (+) ");
		
		stringSqlQuery.append("	and rdc_rcli.id_oper = oper.id_oper ");
		
		stringSqlQuery.append("	and cat_rcli.descripcion is not null and ac_rcli.comentario is not null and cat_segui.descripcion is not null  ");
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		if(!fechaIni.equals("") && !fechaFin.equals("") && idUsuario != null){
			stringSqlQuery.append("	and cu.id_usuario = :idUsuario ");
			stringSqlQuery.append(" and ac_rcli.fecha between TO_DATE(:fechaIni , 'dd/mm/yyyy hh24:mi:ss') and TO_DATE(:fechaFin , 'dd/mm/yyyy hh24:mi:ss') ");
			stringSqlQuery.append("	order by ac_rcli.id_usuario, oper.numero_contrato, ac_rcli.fecha ");
		}
		else if(!fechaIni.equals("") && !fechaFin.equals("")){
			stringSqlQuery.append(" and ac_rcli.fecha between TO_DATE(:fechaIni , 'dd/mm/yyyy hh24:mi:ss') and TO_DATE(:fechaFin , 'dd/mm/yyyy hh24:mi:ss') ");
			stringSqlQuery.append("	order by ac_rcli.id_usuario, oper.numero_contrato, ac_rcli.fecha ");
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
		if(idUsuario != null){
			query.setParameter("idUsuario", idUsuario);
		}
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
	}

}
