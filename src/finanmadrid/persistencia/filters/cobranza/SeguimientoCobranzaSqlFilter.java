package finanmadrid.persistencia.filters.cobranza;

import java.util.Date;

import org.apache.commons.lang.StringUtils;
import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlSeguimientoCobranza;

public class SeguimientoCobranzaSqlFilter extends SqlFilter{
	
	private  String contrato; 
	private  String nombre; 
	private  String paterno; 
	private  String materno; 
	private  Long idCartera; 
	private  Long idEmpresaCobranza; 
	private  Long idCobrador; 
	private  Date fechaGestion; 
	private  Boolean pendiente; 
	private  Boolean carteraActiva;
	
	
	public SeguimientoCobranzaSqlFilter(String contrato, String nombre,
			String paterno, String materno, Long idCartera,
			Long idEmpresaCobranza, Long idCobrador, Date fechaGestion,
			Boolean pendiente, Boolean carteraActiva) {
		super();
		this.contrato = contrato;
		this.nombre = nombre;
		this.paterno = paterno;
		this.materno = materno;
		this.idCartera = idCartera;
		this.idEmpresaCobranza = idEmpresaCobranza;
		this.idCobrador = idCobrador;
		this.fechaGestion = fechaGestion;
		this.pendiente = pendiente;
		this.carteraActiva = carteraActiva;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
	
		stringSqlQuery.append(" select rdc.ID_cobranza ");
		stringSqlQuery.append(" , rdc.id_oper ");
		stringSqlQuery.append(" , o.id_pros_oper ");
		stringSqlQuery.append(" , o.numero_contrato ");
		stringSqlQuery.append(" , si.saldos_impagados ");
		stringSqlQuery.append(" , si.recibos_impagados ");
		stringSqlQuery.append(" , si.num_recibo_ria ");
		stringSqlQuery.append(" , vcp.id_persona ");
		stringSqlQuery.append(" , vcp.nombre ");
		stringSqlQuery.append(" , vcp.paterno ");
		stringSqlQuery.append(" , vcp.materno ");
		stringSqlQuery.append(" , vcp.rfc ");
		stringSqlQuery.append(" , vcp.tp   ");
		stringSqlQuery.append(" , c.id_cartera ");
		stringSqlQuery.append(" , c.descripcion nombre_cartera  ");
		stringSqlQuery.append(" , emc.id_empresa_cartera ");
		stringSqlQuery.append(" , emc.nombre nombre_empresa_cartera ");
		stringSqlQuery.append(" , cbrdr.id_cobrador ");
		stringSqlQuery.append(" , cbrdr.id_usuario id_usuario_cobrador ");
		stringSqlQuery.append(" , usu.usuario usuario_cobrador ");
		stringSqlQuery.append(" , acc.next_collect next_gestion ");
		stringSqlQuery.append(" , acc.last_collect last_gestion ");
		stringSqlQuery.append(" , rf.fecha_movto ");
		
		
		
	}
	
	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" from  detalle_cartera dc  ");
		stringSqlQuery.append(" inner join FMATF_T_historico_Cartera hc on  dc.id_cobranza = hc.id_cobranza ");
		stringSqlQuery.append(" inner join REL_DETALLE_CARTERA rdc on hc.id_cobranza = rdc.id_cobranza and dc.id_oper  = rdc.id_oper  ");
		stringSqlQuery.append(" left join cartera c on dc.id_cartera = c.id_cartera ");
		stringSqlQuery.append(" left join operaciones o on dc.id_oper = o.id_oper  ");
		stringSqlQuery.append(" left join vw_clientes_prospecto vcp on o.id_pros_oper = vcp.ID_PROS_OPER ");
		stringSqlQuery.append(" left join saldos_impagados si on dc.id_oper = si.id_oper ");
		stringSqlQuery.append(" left join EMPRESAS_CARTERA emc on rdc.id_empresa_cartera = emc.id_empresa_cartera ");
		stringSqlQuery.append(" left join COBRADORES cbrdr on rdc.id_cobrador = cbrdr.id_cobrador ");
		stringSqlQuery.append(" left join cat_usuarios usu on cbrdr.id_usuario = usu.id_usuario ");
		stringSqlQuery.append(" left join (  ");
		stringSqlQuery.append("     select ac.id_rel_detalle_cartera ");
		stringSqlQuery.append("     ,  max(case when ac.id_actividad_cobranza = 1  then ac.fecha else null end) next_collect ");
		stringSqlQuery.append("     ,  max(case when ac.id_actividad_cobranza != 1  then ac.fecha else null end) last_collect ");
		stringSqlQuery.append("     from acciones_cobranza ac  ");
		stringSqlQuery.append("     group by ac.id_rel_detalle_cartera  ");
		stringSqlQuery.append(" ) acc on acc.id_rel_detalle_cartera = rdc.id_rel_detalle_cartera  ");
		stringSqlQuery.append(" left join (  ");
		stringSqlQuery.append("      select referencia ");
		stringSqlQuery.append("      , max(fecha_aplicacion) fecha_movto  ");
		stringSqlQuery.append("      from det_cobros  ");
		stringSqlQuery.append("      group by referencia  ");
		stringSqlQuery.append(" )rf on o.referencia_unica = rf.referencia and rf.fecha_movto > hc.fecha_entrada  ");
		
	}
	

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		String claus = "where ";
		
		if  (StringUtils.isNotBlank(contrato)) {
			stringSqlQuery.append(claus + " o.numero_contrato like :contrato ");
			claus = "and ";
		}
		if  (StringUtils.isNotBlank(nombre)) {
			stringSqlQuery.append(claus + " vcp.nombre like :nombre ");
			claus = "and ";
		}
		if  (StringUtils.isNotBlank(paterno)) {
			stringSqlQuery.append(claus + " vcp.paterno like :paterno ");
			claus = "and ";
		}
		if  (StringUtils.isNotBlank(materno)) {
			stringSqlQuery.append(claus + " vcp.materno like :materno ");
			claus = "and ";
		}
		if  (idCartera != null) {
			stringSqlQuery.append(claus + " dc.id_cartera = :idCartera ");
			claus = "and ";
		}
		if  (idEmpresaCobranza != null) {
			stringSqlQuery.append(claus + " rdc.id_empresa_cartera = :idEmpresaCobranza ");
			claus = "and ";
		}
		if  (idCobrador != null) {
			stringSqlQuery.append(claus + " rdc.id_cobrador = :idCobrador ");
			claus = "and ";
		}
		if  (fechaGestion != null) {
			stringSqlQuery.append(claus + " trunc(acc.last_collect) = :fechaGestion ");
			claus = "and ";
		}
		if  (pendiente != null && pendiente) {
			stringSqlQuery.append(claus + " (trunc(acc.next_collect) <= trunc(SYSDATE) or acc.next_collect is null) ");
			claus = "and ";
		}
		if  (carteraActiva != null) {
			stringSqlQuery.append(claus + " hc.activa = :carteraActiva ");
		}
	}

	@Override
	protected void addOptionalParameters(Query query) {
		if  (StringUtils.isNotBlank(contrato)) {
			query.setParameter("contrato", "%"+contrato+"%");
		}
		if  (StringUtils.isNotBlank(nombre)) {
			query.setParameter("nombre", "%"+nombre+"%");
		}
		if  (StringUtils.isNotBlank(paterno)) {
			query.setParameter("paterno", "%"+paterno+"%");
		}
		if  (StringUtils.isNotBlank(materno)) {
			query.setParameter("materno", "%"+materno+"%");
		}
		if  (idCartera != null) {
			query.setParameter("idCartera", idCartera);
		}
		if  (idEmpresaCobranza != null) {
			query.setParameter("idEmpresaCobranza", idEmpresaCobranza);
		}
		if  (idCobrador != null) {
			query.setParameter("idCobrador", idCobrador);
		}
		if  (fechaGestion != null) {
			query.setParameter("fechaGestion", fechaGestion);
		}
		if  (carteraActiva != null) {
			if (carteraActiva) {
				query.setParameter("carteraActiva", SiafaConstantes.ACTIVO);	
			} else {
				query.setParameter("carteraActiva", SiafaConstantes.NO_ACTIVO);
			}
			
		}
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" order by o.numero_contrato asc ");
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlSeguimientoCobranza.class);
	}

}
