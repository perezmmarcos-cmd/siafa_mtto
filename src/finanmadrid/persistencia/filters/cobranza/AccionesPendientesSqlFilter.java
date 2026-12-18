package finanmadrid.persistencia.filters.cobranza;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.comun.dominio.catalogos.StringUtils;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlAcciones;
import finanmadrid.persistencia.pojo.SqlAccionesPendientes;

public class AccionesPendientesSqlFilter extends SqlFilter{
	
	private String contrato;
	private String fechaInicial;
	private String fechaFinal;
	private String  cartera;
	private String  idEmpresa;
	private String  idCobrador;
	private boolean tipoReporte;
	private boolean perfil;

	
	public AccionesPendientesSqlFilter(boolean perfil,String contrato, String fechaInicial,
			String fechaFinal, String cartera, String idEmpresa, String idCobrador,
			boolean tipoReporte) {
		this.contrato = contrato;
		this.fechaInicial = fechaInicial;
		this.fechaFinal = fechaFinal;
		this.cartera = cartera;
		this.idEmpresa = idEmpresa;
		this.idCobrador = idCobrador;
		this.tipoReporte = tipoReporte;
		this.perfil = perfil;
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		
		if(!isTipoReporte())
		{		
		query.addEntity(SqlAccionesPendientes.class);
		}
		if(isTipoReporte())
		{		
		query.addEntity(SqlAcciones.class);
		}
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		if (!isTipoReporte())
		{
			stringSqlQuery.append(" ) order by o.numero_contrato asc ");
		}
		if (isTipoReporte())
		{
			stringSqlQuery.append(" order by o.numero_contrato asc ");
		}
		
	}

	@Override
	protected void addOptionalParameters(Query query) {
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		int ban=0;
		if (StringUtils.isNotEmpty(getContrato())) {
			if (ban == 0) {
				stringSqlQuery.append(" o.numero_contrato like  '%"
						+ getContrato() + "%' ");
			} else {
				stringSqlQuery.append(" and o.numero_contrato like  '%"
						+ getContrato() + "%' ");
			}
			ban++;
		}

		if (getFechaInicial() != null && getFechaFinal() != null
				&& !getFechaInicial().equals("") && !getFechaFinal().equals("")) {
			
			if(isTipoReporte())
			{
			//para acciones
			if (ban == 0) {
				stringSqlQuery.append(" ac.fecha between to_Date('"
						+ getFechaInicial() + "','dd/MM/rrrr') and  to_date('"
						+ getFechaFinal() + "','dd/MM/rrrr') ");
			} else {
				stringSqlQuery.append(" and ac.fecha between to_Date('"
						+ getFechaInicial() + "','dd/MM/rrrr') and  to_date('"
						+ getFechaFinal() + "','dd/MM/rrrr') ");
			}
			ban++;
			
			}
			
			if(!isTipoReporte())
			{
			//para pendientes
			if (ban == 0) {
				stringSqlQuery.append(" next_collect between to_Date('"
						+ getFechaInicial() + "','dd/MM/rrrr') and  to_date('"
						+ getFechaFinal() + "','dd/MM/rrrr') ");
			} else {
				stringSqlQuery.append(" and next_collect between to_Date('"
						+ getFechaInicial() + "','dd/MM/rrrr') and  to_date('"
						+ getFechaFinal() + "','dd/MM/rrrr') ");
			}
			ban++;
		   }
		}

		if(!"".equals(getCartera())){
			if (ban == 0) {
				stringSqlQuery.append(" dc.id_cartera  in (" + getCartera() + ") ");
			} else {
				stringSqlQuery.append(" and dc.id_cartera in (" + getCartera()
						+ ") ");
			}
			ban++;
		}
		// if (getEmpresa() != null && getEmpresa().equals("") ){
		if(!"".equals(getIdEmpresa())){
			if (ban == 0) {
				stringSqlQuery.append(" rdc.id_empresa_cartera in (" + getIdEmpresa()
						+ ") ");
			} else {
				stringSqlQuery.append(" and rdc.id_empresa_cartera  in ("
						+ getIdEmpresa() + ") ");
			}
			ban++;
		}
		// }
		// if (getCobrador() != null && !getCobrador().equals("")&&
		// !getCobrador().equals("0")){
		
		if(!"".equals(getIdCobrador())){
			if (ban == 0) {
				stringSqlQuery.append(" rdc.id_cobrador in (" + getIdCobrador()
						+ ") ");
			} else {
				stringSqlQuery.append(" and rdc.id_cobrador in (" + getIdCobrador()
						+ ") ");
			}
			ban++;
		}
		
		// }
		if (isTipoReporte()) {
			if (ban == 0) {
				stringSqlQuery
						.append(" ac.id_actividad_cobranza != 1  ");
			} else {
				stringSqlQuery
						.append(" and ac.id_actividad_cobranza != 1  ");
			}
		}
		if (!isTipoReporte()) {
			if (ban == 0) {
				stringSqlQuery
						.append(" (next_collect<=sysdate  or next_collect is null )");
			} else {
				stringSqlQuery
						.append(" and (next_collect<=sysdate  or next_collect is null )");
			}
		}
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
	
		if(!isTipoReporte())
		{	
			stringSqlQuery.append("	select rdc.ID_cobranza,  ");
			stringSqlQuery.append("	rdc.id_oper,  ");
			stringSqlQuery.append("	o.id_pros_oper,  ");
			stringSqlQuery.append("	rf.fecha_movto,  ");
			stringSqlQuery.append("	rdc.id_empresa_cartera,  ");
			stringSqlQuery.append("	si.id_oper sid_oper,  ");
			stringSqlQuery.append("	rdc.id_cobrador,          ");
			stringSqlQuery.append("	next_collect,  ");
			stringSqlQuery.append("	last_collect,  ");
			stringSqlQuery.append("	id_cartera,  ");
			stringSqlQuery.append("	rdc.id_rel_detalle_cartera,  ");
			stringSqlQuery.append("	rdc.id_rel_detalle_cartera,   ");
			stringSqlQuery.append("	propca.descripcion  nombre_propietario ");
		}
		if(isTipoReporte())
		{
			stringSqlQuery.append("	select ac.ID_ACCCION_COBRANZA, ");
			stringSqlQuery.append("	rdc.ID_cobranza, ");
			stringSqlQuery.append("	rdc.id_oper, ");
			stringSqlQuery.append("	o.id_pros_oper, ");
			stringSqlQuery.append("	rdc.id_empresa_cartera, ");
			stringSqlQuery.append("	rdc.id_cobrador, ");
			stringSqlQuery.append("	id_cartera, ");
			stringSqlQuery.append("	rdc.id_rel_detalle_cartera, ");
			stringSqlQuery.append("	id_actividad_cobranza, ");
			stringSqlQuery.append("	rf.pago, ");
			stringSqlQuery.append("	rf.reverso, ");
			stringSqlQuery.append("	propca.descripcion nombre_propietario ");
		}
	}
	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		//falso para pendientes
		if(!isTipoReporte() )
		{	
			stringSqlQuery.append("	from FMATF_T_historico_Cartera hc         ");
			stringSqlQuery.append("	inner join detalle_cartera dc on hc.id_cobranza = dc.id_cobranza and hc.activa = 'S'    ");
			stringSqlQuery.append("	inner join REL_DETALLE_CARTERA rdc on hc.id_cobranza = rdc.id_cobranza and rdc.id_oper = dc.id_oper     ");
			stringSqlQuery.append("	left join  ");
			stringSqlQuery.append("	(  ");
			stringSqlQuery.append("	select max(ac.fecha) next_collect, ac.id_rel_detalle_cartera, ac.id_actividad_cobranza  ");
			stringSqlQuery.append("	from acciones_cobranza ac       ");
			stringSqlQuery.append("	where ac.id_actividad_cobranza = 1     ");
			stringSqlQuery.append("	group by ac.id_rel_detalle_cartera,ac.id_actividad_cobranza   ");
			stringSqlQuery.append("	)nc on nc.id_rel_detalle_cartera = rdc.id_rel_detalle_cartera    ");
			stringSqlQuery.append("	left join  ");
			stringSqlQuery.append("	(  ");
			stringSqlQuery.append("	select max(ac.fecha) last_collect, ac.id_rel_detalle_cartera  ");
			stringSqlQuery.append("	from acciones_cobranza ac    ");
			stringSqlQuery.append("	where ac.id_actividad_cobranza != 1 group by ac.id_rel_detalle_cartera  ");
			stringSqlQuery.append("	)lc on lc.id_rel_detalle_cartera = rdc.id_rel_detalle_cartera    ");
			stringSqlQuery.append("	inner join operaciones o on o.id_oper = rdc.id_oper  ");
			stringSqlQuery.append("	inner join fmatf_t_cat_propietario propca on o.id_propietario = propca.id_propietario   ");
			stringSqlQuery.append("	left join  ");
			stringSqlQuery.append("	(  ");
			stringSqlQuery.append("	select referencia, max(fecha_aplicacion) fecha_movto from det_cobros    ");
			stringSqlQuery.append("	group by referencia  ");
			stringSqlQuery.append("	)rf on o.referencia_unica = rf.referencia and rf.fecha_movto > hc.fecha_entrada    ");
			stringSqlQuery.append("	left join saldos_impagados si on si.id_oper = o.id_oper         where o.id_pros_oper  in  (select id_pros_oper   ");
			stringSqlQuery.append("	from  ");
			stringSqlQuery.append("	(  ");
			stringSqlQuery.append("	select g.fid_persona + g.mid_persona id_persona, po.id_pros_oper, gt.nombre, gt.paterno, gt.materno, gt.rfc,    ");
			stringSqlQuery.append("	case when g.fid_persona = 0 then 2 else 1 end tp  ");
			stringSqlQuery.append("	from prospecto_operaciones po         ");
			stringSqlQuery.append("	inner join  ");
			stringSqlQuery.append("	( ");
			stringSqlQuery.append("	select id_rol, id_pros_oper, case when tipo_persona = 1     ");
			stringSqlQuery.append("	then id_persona else 0 end fid_persona,         ");
			stringSqlQuery.append("	case when tipo_persona = 2 then id_persona else 0 end mid_persona     ");
			stringSqlQuery.append("	from prospecto where tipo_accesorio in (4,9) and status_activo ='S' and id_rol in (1) )g on g.id_pros_oper = po.id_pros_oper     ");
			stringSqlQuery.append("	inner join  ");
			stringSqlQuery.append("	(  ");
			stringSqlQuery.append("	select id_persona fid_persona, 0 mid_persona, rfc, nombre, paterno, materno  ");
			stringSqlQuery.append("	from fisicas f  ");
			stringSqlQuery.append("	union    ");
			stringSqlQuery.append("	select 0, id_persona mid_persona, rfc, razon_social, null, null from morales m ) gt on g.fid_persona = gt.fid_persona     ");
			stringSqlQuery.append("	and g.mid_persona = gt.mid_persona   ");
			stringSqlQuery.append(" ) where " );
		}
		if(isTipoReporte())
		{
			stringSqlQuery.append("		 from FMATF_T_historico_Cartera hc inner join detalle_cartera dc on hc.id_cobranza = dc.id_cobranza    " );
			if(!perfil){
				stringSqlQuery.append("  and hc.activa = 'S' ");
			}
			stringSqlQuery.append("	inner join REL_DETALLE_CARTERA rdc  on hc.id_cobranza = rdc.id_cobranza and rdc.id_oper = dc.id_oper ");
			stringSqlQuery.append("	inner join ACCIONES_COBRANZA ac on rdc.ID_REL_DETALLE_CARTERA = ac.ID_REL_DETALLE_CARTERA ");
			stringSqlQuery.append("	inner join operaciones o on o.id_oper = rdc.id_oper ");
			stringSqlQuery.append("	inner join fmatf_t_cat_propietario propca on o.id_propietario = propca.id_propietario   ");
			stringSqlQuery.append("	left join  ");
			stringSqlQuery.append("	( ");
			stringSqlQuery.append("	select dc.referencia, ");
			stringSqlQuery.append("	sum(case ");
			stringSqlQuery.append("	when dc.id_tipo_aplicacion_cobro != 13 then ");
			stringSqlQuery.append("	dc.imp_cobro ");
			stringSqlQuery.append("	else ");
			stringSqlQuery.append("	0 ");
			stringSqlQuery.append("	end) pago, ");
			stringSqlQuery.append("	sum(case ");
			stringSqlQuery.append("	when dc.id_tipo_aplicacion_cobro = 13 then ");
			stringSqlQuery.append("	dc.imp_cobro ");
			stringSqlQuery.append("	else ");
			stringSqlQuery.append("	0 ");
			stringSqlQuery.append("	end) reverso ");
			stringSqlQuery.append("	from det_cobros dc ");
			stringSqlQuery.append("	inner join fmatf_t_historico_cartera hc on hc.activa = 'S' and dc.fecha_aplicacion > hc.fecha_entrada ");
			stringSqlQuery.append("	group by dc.referencia ");
			stringSqlQuery.append("	) rf on o.REFERENCIA_UNICA = rf.REFERENCIA ");
			stringSqlQuery.append("	where " );

			
		}
		
	}

	public String getContrato() {
		return contrato;
	}

	public void setContrato(String contrato) {
		this.contrato = contrato;
	}

	public String getFechaInicial() {
		return fechaInicial;
	}

	public void setFechaInicial(String fechaInicial) {
		this.fechaInicial = fechaInicial;
	}

	public String getFechaFinal() {
		return fechaFinal;
	}

	public void setFechaFinal(String fechaFinal) {
		this.fechaFinal = fechaFinal;
	}

	public String getCartera() {
		return cartera;
	}

	public void setCartera(String  cartera) {
		this.cartera = cartera;
	}

	public String getIdEmpresa() {
		return idEmpresa;
	}

	public void setIdEmpresa(String idEmpresa) {
		this.idEmpresa = idEmpresa;
	}

	public String getIdCobrador() {
		return idCobrador;
	}

	public void setIdCobrador(String idCobrador) {
		this.idCobrador = idCobrador;
	}

	public boolean isTipoReporte() {
		return tipoReporte;
	}

	public void setTipoReporte(boolean tipoReporte) {
		this.tipoReporte = tipoReporte;
	}

}
