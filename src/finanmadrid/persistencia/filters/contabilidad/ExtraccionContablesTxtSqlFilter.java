package finanmadrid.persistencia.filters.contabilidad;

import java.util.Date;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.comun.dominio.catalogos.StringUtils;
import finanmadrid.persistencia.ext.pojo.VwLayoutContables;
import finanmadrid.persistencia.filters.SqlFilter;

/**
 *  .
 *  
 * @author amarroqu
 */
public class ExtraccionContablesTxtSqlFilter extends SqlFilter {
	
	private String numContrato;
	private Long[] idPropietario;
	private Long idPeriodo;
	private Date fechaInicio;
	private Date fechaFin;
	private Long idProceso;
	private Long idBanco;
	private Long idTransaccion;
	private Long idTipoCobro;
	private Long tipoCartera;
	private Long tipoPersona;
	
	

	public ExtraccionContablesTxtSqlFilter(String numContrato, Long[] idPropietario, Long idPeriodo, Date fechaInicio, Date fechaFin, Long idProceso, Long idBanco, Long idTransaccion, Long idTipoCobro, Long cveTipoPersona, Long tipoCartera) {
		super();
		this.numContrato = numContrato;
		this.idPropietario = idPropietario;
		this.idPeriodo = idPeriodo;
		this.fechaInicio = fechaInicio;
		this.fechaFin = fechaFin;
		this.idProceso = idProceso;
		this.idBanco = idBanco;
		this.idTransaccion = idTransaccion;
		this.idTipoCobro = idTipoCobro;
		this.tipoPersona = cveTipoPersona;
		this.tipoCartera = tipoCartera;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append("select ");
		stringSqlQuery.append("ac.id_cuenta ");
		stringSqlQuery.append(",substr(pc.periodo, 1, 4) || '0' || substr(pc.periodo, -2) periodo ");
		stringSqlQuery.append(",to_char(co.fecha_contable, 'rrrrMMDD') Fecha ");
		stringSqlQuery.append(",ac.importe ");
		stringSqlQuery.append(",ac.naturaleza ");
		stringSqlQuery.append(",o.id_oper || nvl(to_char(ac.numero_recibo), '') referencia ");
		stringSqlQuery.append(", case when t.id_proceso = 10  then  cc.nombre || decode(cc.paterno,null,'',' ' || cc.paterno)  || decode(cc.materno,null,'',' ' || cc.materno) ");
		stringSqlQuery.append("       when t.id_proceso = 25 then cc2.nombre || decode(cc2.paterno, null, '', ' ' || cc2.paterno) || decode(cc2.materno, null, '', ' ' || cc2.materno) else  case ac.reverso when 2 then 'REV. ' || t.descripcion else t.descripcion end end descripcion ");
		stringSqlQuery.append(",to_char(to_number(o.numero_contrato)) numero_contrato ");
		stringSqlQuery.append(", nvl(n1.centro_costos, '99999') centro_costos ");
		stringSqlQuery.append(", case when t.id_proceso = 10 then  cc.com_rfc when t.id_proceso = 25 then cc2.com_rfc else trim(nvl(pr.prov_rfc, 'RFC')) end Proveedores ");
		stringSqlQuery.append(",co.fecha_contable ");
		stringSqlQuery.append(",pc.id_periodo ");
		stringSqlQuery.append(",nvl(c.id_banco, 0) id_banco ");
		stringSqlQuery.append(",ac.id_transaccion ");
		stringSqlQuery.append(",t.id_proceso ");
		stringSqlQuery.append(",o.numero_contrato num_cto_completo ");
		stringSqlQuery.append(",null conciliado ");
		stringSqlQuery.append(",0 aud_usuario ");
		stringSqlQuery.append(",'TES' tipo_asiento ");
		stringSqlQuery.append(",c.id_tipo_cobro ");
		stringSqlQuery.append(", nvl(cu.usuario, '00000') Agente ");
		stringSqlQuery.append(",co.fecha_contable fecha_creacion ");
		stringSqlQuery.append(",ac.id_contable ");
		stringSqlQuery.append(",nvl(subid.descripcion,'') subidentificador ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from asientos_contables ac ");
		stringSqlQuery.append("inner join contabilidad co on ac.id_contabilidad = co.id_contabilidad ");
		stringSqlQuery.append("inner join cat_periodos_contables pc on co.id_periodo = pc.id_periodo ");
		stringSqlQuery.append("inner join cat_transacciones t on ac.id_transaccion = t.id_transaccion ");
		stringSqlQuery.append("inner join cat_procesos p on t.id_proceso = p.id_proceso ");
		stringSqlQuery.append("inner join operaciones o on ac.id_oper = o.id_oper ");
		stringSqlQuery.append("inner join Fmatf_t_Cat_Propietario cpr on o.id_propietario = cpr.id_propietario ");
		stringSqlQuery.append("inner join prospecto_operaciones po on o.id_pros_oper = po.id_pros_oper ");
		stringSqlQuery.append("inner join vw_clientes_prospecto vcp on po.id_pros_oper = vcp.ID_PROS_OPER ");
		stringSqlQuery.append("inner join datos_per_niveles dpn on po.id_datos_per_nivel = dpn.id_datos_per_nivel ");
		stringSqlQuery.append("left outer join det_cobros dc on ac.referencia = dc.id_det_cobro ");
		stringSqlQuery.append("left outer join cobros c on dc.id_cobro = c.id_cobro ");
		stringSqlQuery.append("left outer join cat_nivel_1 n1 on dpn.id_nivel_1 = n1.id_nivel_1 ");
		stringSqlQuery.append("left outer join REL_USUARIO_NIVEL un on un.ID_DATOS_PER_NIVEL = dpn.ID_DATOS_PER_NIVEL ");
		stringSqlQuery.append("left outer join cat_usuarios cu on un.id_usuario = cu.id_usuario ");
		stringSqlQuery.append("left outer join vw_pros_vehiculo_cotizacion pvc on o.id_pros_oper = pvc.id_pros_oper ");
		stringSqlQuery.append("left outer join rel_pago_proveedor rpp on pvc.id_cotizacion = rpp.id_cotizacion and rpp.id_opcion_accesorio = 1 ");
		stringSqlQuery.append("left outer join cat_proveedores pr on rpp.id_proveedor = pr.id_proveedor ");
		stringSqlQuery.append("left outer join pago_comisiones pco on ac.referencia = pco.id_pago_comision ");
		stringSqlQuery.append("left outer join cat_comisionistas cc on pco.id_comisionista = cc.id_comisionista ");
		
		stringSqlQuery.append(" left join cat_comisionistas cc2 on pco.id_comisionista  =cc2.id_comisionista   and cc2.id_tipo_comisionista = 7  ");
		
		stringSqlQuery.append("left join Fmatf_t_Cat_Subidentificador subid on ac.id_subidentificador =subid.id_subidentificador ");
		stringSqlQuery.append("where ac.importe > 0 ");
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
			
			if (idPropietario != null && idPropietario.length > 0){
				stringSqlQuery.append("and o.id_propietario in (:idPropietario) ");
			}
			if (StringUtils.isNotEmpty(numContrato)){
				stringSqlQuery.append("and o.numero_contrato like :numContrato ");
			}
			if (idPeriodo != null){
				stringSqlQuery.append("and co.id_periodo = :idPeriodo ");
			}
			if (fechaInicio != null){
				stringSqlQuery.append("and trunc(co.fecha_contable) >= trunc(:fechaInicio) ");
			}
			if (fechaFin != null){
				stringSqlQuery.append("and trunc(co.fecha_contable) <= trunc(:fechaFin) ");
			}
			if (idProceso != null){
				stringSqlQuery.append("and t.id_proceso = :idProceso ");
			}
			if (idTransaccion != null){
				stringSqlQuery.append("and t.id_transaccion = :idTransaccion ");
			}
			if (idBanco != null) {
				stringSqlQuery.append("and c.id_banco = :idBanco ");
			}
			
			if (idTipoCobro != null){
				stringSqlQuery.append("and c.id_tipo_cobro = :idTipoCobro ");
			}
			
			if (tipoCartera != null){
				stringSqlQuery.append("and o.id_tipo_cartera = :tipoCartera ");
			}
			if (tipoPersona != null) {
				stringSqlQuery.append("and vcp.tp = :tipoPersona  ");
			}

			
			stringSqlQuery.append("order by ac.id_cuenta, o.numero_contrato asc ");

	}

	@Override
	protected void addOptionalParameters(Query query) {
		
		if (idPropietario != null && idPropietario.length > 0){
			query.setParameterList("idPropietario",idPropietario);		
		}
		
			if (StringUtils.isNotEmpty(numContrato)){
				query.setParameter("numContrato","%"+numContrato+"%");	
			}
			if (idPeriodo != null){
				query.setParameter("idPeriodo",idPeriodo);	
			}
			if (fechaInicio != null){
				query.setParameter("fechaInicio",fechaInicio);	
			}
			if (fechaFin != null){
				query.setParameter("fechaFin",fechaFin);	
			}
			if (idProceso != null){
				query.setParameter("idProceso",idProceso);	
			}
			if (idBanco != null){
				query.setParameter("idBanco",idBanco);	
			}
			if (idTransaccion != null){
				query.setParameter("idTransaccion",idTransaccion);	
			}
			if (idTipoCobro != null){
				query.setParameter("idTipoCobro",idTipoCobro);	
			}
			if (tipoCartera != null){
				query.setParameter("tipoCartera",tipoCartera);
			}
			if (tipoPersona != null){
				query.setParameter("tipoPersona",tipoPersona);	
			}
			
			
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(VwLayoutContables.class);
	}
	
	
	
	

}
