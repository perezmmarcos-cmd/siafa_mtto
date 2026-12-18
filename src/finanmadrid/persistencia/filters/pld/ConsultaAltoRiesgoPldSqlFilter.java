package finanmadrid.persistencia.filters.pld;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.beans.pld.ConsultaAltoRiesgoPldBean;
import finanmadrid.comun.dominio.catalogos.StringUtils;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlConsultaAltoRiesgoPld;

public class ConsultaAltoRiesgoPldSqlFilter  extends SqlFilter{

	private ConsultaAltoRiesgoPldBean consultaPldBean = null;

	public ConsultaAltoRiesgoPldSqlFilter() {
	}

	public ConsultaAltoRiesgoPldSqlFilter(ConsultaAltoRiesgoPldBean consultaPldBean) {
		super();
		this.consultaPldBean = consultaPldBean;
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlConsultaAltoRiesgoPld.class);
		
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
	}

	@Override
	protected void addOptionalParameters(Query query) {

		if (consultaPldBean != null ){
			if (StringUtils.isNotEmpty(consultaPldBean.getContrato())){
				query.setParameter("contrato",consultaPldBean.getContrato());
			}
			if (consultaPldBean.getIdProsOper() != null){
				query.setParameter("idProsOper",consultaPldBean.getIdProsOper());
			}
			if (consultaPldBean.getEstatus() != null){
				query.setParameter("estatus",consultaPldBean.getEstatus());
			}
			//TODO: Probar que las condiciones de fecha se hagan correctamente
			
			if (StringUtils.isNotEmpty(consultaPldBean.getFechaActivacion())){
				query.setParameter("fechaInicial",consultaPldBean.getFechaActivacion());
			}
			if (consultaPldBean != null){
				if (StringUtils.isNotEmpty(consultaPldBean.getPaternoCliente())){
					query.setParameter("paternoCliente","%" + consultaPldBean.getPaternoCliente() + "%");
				}
				if (StringUtils.isNotEmpty(consultaPldBean.getMaternoCliente())){
					query.setParameter("maternoCliente","%" + consultaPldBean.getMaternoCliente() + "%");
				}
				if (StringUtils.isNotEmpty(consultaPldBean.getNombreCliente())){
					query.setParameter("nombreCliente","%" + consultaPldBean.getNombreCliente() + "%");
				}
			}
		}
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		String sqlInstruction = "and ";
		if (consultaPldBean != null){
			
			if (consultaPldBean != null ){
				if (consultaPldBean.getIdProsOper() != null){
					stringSqlQuery.append(sqlInstruction + "po.id_pros_oper = :idProsOper ");
				}
				if (StringUtils.isNotEmpty(consultaPldBean.getContrato())){
					stringSqlQuery.append(sqlInstruction + "op.numero_contrato = :contrato ");
				}
				if (StringUtils.isNotEmpty(consultaPldBean.getFechaActivacion())){
					stringSqlQuery.append(sqlInstruction + "trunc(op.fecha_activacion) >= trunc(to_date(:fechaInicial,'DD/MM/YYYY')) ");
				}
				if (consultaPldBean.getEstatus() != null && !consultaPldBean.getEstatus().equals(0L)){
					stringSqlQuery.append(sqlInstruction + "po.cve_status = :estatus ");
				}
				// titular y aval
				if (consultaPldBean != null ){
//					if(consultaPldBean.getTipoPersona() == null){
						if (StringUtils.isNotEmpty(consultaPldBean.getPaternoCliente())){
							stringSqlQuery.append(sqlInstruction + "lower(gt.paterno) like lower(:paternoCliente) ");
						}
						if (StringUtils.isNotEmpty(consultaPldBean.getMaternoCliente())){
							stringSqlQuery.append(sqlInstruction + "lower(gt.materno) like lower(:maternoCliente) ");
							
						}
						if (StringUtils.isNotEmpty(consultaPldBean.getNombreCliente())){
							stringSqlQuery.append(sqlInstruction + "lower(gt.nombre) like lower(:nombreCliente) ");
						}
//					}
				}	
							
			}
		}
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append(" select distinct (op.numero_contrato) ");
		stringSqlQuery.append(" , op.id_pros_oper ");
		stringSqlQuery.append(" , cso.descripcion ");
		stringSqlQuery.append(" , gt.nombre ||' '|| gt.paterno ||' '|| gt.materno nombre_completo ");
		stringSqlQuery.append(" , op.fecha_activacion fecha_activacion ");
		stringSqlQuery.append(" , op.fecha_activacion + 365 fecha_vencimiento ");
		stringSqlQuery.append(" , pld.dictamen ");
		stringSqlQuery.append(" , vcp.id_persona ");

	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from operaciones op ");
		stringSqlQuery.append("inner join prospecto_operaciones po on po.id_pros_oper = op.id_pros_oper ");
		stringSqlQuery.append("inner join fmatf_t_pld pld on pld.id_pros_oper = po.id_pros_oper ");
		stringSqlQuery.append("inner join cat_status_operacion cso on cso.cve_status = po.cve_status ");
		stringSqlQuery.append("inner join Vw_Clientes_Prospecto vcp on po.id_pros_oper = vcp.ID_PROS_OPER ");
		stringSqlQuery.append("inner join   (   select p.id_rol  , p.id_pros_oper  , ");
		stringSqlQuery.append("case when p.tipo_persona = 1 then p.id_persona else 0 end fid_persona, ");		
		stringSqlQuery.append("case when p.tipo_persona = 2 then p.id_persona else 0 end mid_persona, ");		
		stringSqlQuery.append("ro.descripcion tipo_persona, p.ID_PERSONA from prospecto p inner join cat_roles ro on p.id_rol = ro.id_rol ");
		stringSqlQuery.append("where p.tipo_accesorio in (4,9) and p.status_activo ='S' ");
		stringSqlQuery.append("and p.id_rol in (1)  ) g on g.id_pros_oper = po.id_pros_oper ");
		stringSqlQuery.append("inner join   (   select id_persona fid_persona, 0 mid_persona, rfc, nombre, paterno, materno ");
		stringSqlQuery.append("from fisicas f ");
		stringSqlQuery.append("union select 0, id_persona mid_persona, rfc, razon_social, null, null ");
		stringSqlQuery.append(" from morales m   ) gt on g.fid_persona = gt.fid_persona and g.mid_persona = gt.mid_persona ");
		
		if (consultaPldBean != null){
			stringSqlQuery.append("where op.fecha_activacion is not null and pld.id_clasificacion = 2 ");
		}else{
			stringSqlQuery.append("where po.cve_status = 7 and pld.id_clasificacion = 2 ");
		}

		
	}

}
