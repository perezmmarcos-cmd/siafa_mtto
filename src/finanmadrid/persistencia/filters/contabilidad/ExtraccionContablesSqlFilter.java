package finanmadrid.persistencia.filters.contabilidad;

import java.util.Date;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.comun.dominio.Str;
import finanmadrid.comun.dominio.catalogos.StringUtils;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.AperturaConstantes.PersonasConsumoComercial;
import finanmadrid.persistencia.ext.dao.CatParametrosExtDAO;
import finanmadrid.persistencia.ext.pojo.VwLayoutContables;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlLayoutContablesSci;

/**
 *  .
 *  
 * @author amarroqu
 */
public class ExtraccionContablesSqlFilter extends SqlFilter {
	
	private String numContrato;
	private Long[] idPropietario;
	
	private Long idPeriodo;
	private Date fechaInicio;
	private Date fechaFin;
	private Long idProceso;
	
	private Long idBanco;
	
	private Long idTransaccion;
	private Long idTipoCobro;
	
	private Long cveTipoPersona;
	
	private boolean AsientosContablesXguardar;
	private boolean generaSci;
	private Long    tipoCartera;
	
	public ExtraccionContablesSqlFilter(String numContrato, Long[] idPropietario, Long idPeriodo, Date fechaInicio, Date fechaFin, Long idProceso, Long idBanco, Long idTransaccion, Long idTipoCobro, Long cveTipoPersona, boolean AsientosContablesXguardar, boolean generaSci, Long tipoCartera) {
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
		this.cveTipoPersona = cveTipoPersona;
		this.AsientosContablesXguardar = AsientosContablesXguardar;
		this.generaSci = generaSci;
		this.tipoCartera = tipoCartera;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		
		if(AsientosContablesXguardar){
			stringSqlQuery.append("select  distinct(r.id_contable), r.id_pros_oper");

		}else{
		
		stringSqlQuery.append("select ac.id_contable ");
		stringSqlQuery.append(",ac.id_cuenta ");
		stringSqlQuery.append(",substr(pc.periodo, 1, 4) || '0' || substr(pc.periodo, -2) periodo ");
		stringSqlQuery.append(",to_char(co.fecha_contable, 'rrrrMMDD') Fecha ");
		stringSqlQuery.append(",ac.importe ");
		stringSqlQuery.append(",o.id_oper || nvl(to_char(ac.numero_recibo), '') referencia ");
		stringSqlQuery.append(",case ac.reverso when 2 then 'REV. ' || t.descripcion else t.descripcion end          descripcion ");
		stringSqlQuery.append(",to_char(to_number(o.numero_contrato)) numero_contrato ");
		stringSqlQuery.append(",nvl(n1.centro_costos, '99999') centro_costos ");
		stringSqlQuery.append(",trim(nvl(pr.prov_rfc, 'RFC')) Proveedores ");
		stringSqlQuery.append(",co.fecha_contable ");
		stringSqlQuery.append(",pc.id_periodo ");
		stringSqlQuery.append(",nvl(c.id_banco, 0) id_banco ");
		stringSqlQuery.append(",ac.id_transaccion ");
		stringSqlQuery.append(",t.id_proceso ");
		stringSqlQuery.append(",o.numero_contrato num_cto_completo ");
		stringSqlQuery.append(",null conciliado ");
		stringSqlQuery.append(",0 aud_usuario ");
		
		CatParametrosExtDAO catParametrosExtDAO = new CatParametrosExtDAO();
		String cuentasTipoCartera = catParametrosExtDAO.findParam(SiafaConstantes.CIERRE_CONTABLE_CUENTAS_TIPO_CARTERA).getValor();
		String cuentasIdEstatus = catParametrosExtDAO.findParam(SiafaConstantes.CIERRE_CONTABLE_CUENTAS_ID_ESTATUS).getValor();
		
		if(generaSci){
			stringSqlQuery.append(",case when ac.naturaleza = 'C' then 'AB' else 'CA' end as                                  naturaleza");//naturaleza para sci
			stringSqlQuery.append(",case ");
			stringSqlQuery.append("when ac.id_cuenta in("+cuentasTipoCartera.trim()+") and VCP.TP = 1 and o.id_tipo_cartera = 2 then '2' ");//cot.cve_iva = 5 
			stringSqlQuery.append("when ac.id_cuenta in("+cuentasTipoCartera.trim()+") and VCP.TP = 1 and o.id_tipo_cartera = 1 then '1' ");//cot.cve_iva <> 5
			stringSqlQuery.append("when ac.id_cuenta in("+cuentasTipoCartera.trim()+") and VCP.TP = 2 then '2' ");
			stringSqlQuery.append("else null end as tipo_asiento ");  //consumo o comercial
			stringSqlQuery.append(",case when ac.id_cuenta in ("+cuentasIdEstatus.trim()+") then o.id_estatus_cartera else null end       id_tipo_cobro ");// vigente o vencido (estatus)
			stringSqlQuery.append(",SUBSTR(catcu.descripcion,1,26)||' '||SUBSTR(po.rfc,1,13) as                                 Agente "); // concepto + rfc del cliente 
			stringSqlQuery.append(",trunc(co.fecha_contable) as                                                                 fecha_creacion ");//fecha truncada
			

		}else{
			stringSqlQuery.append(",ac.naturaleza as                                                                     naturaleza ");
			stringSqlQuery.append(",'TES'                                                                                tipo_asiento ");
			stringSqlQuery.append(",c.id_tipo_cobro ");
			stringSqlQuery.append(",nvl(un.ID_USUARIO, '00000') 														 Agente ");
			stringSqlQuery.append(",co.fecha_contable                                                                    fecha_creacion ");
			
		}
		stringSqlQuery.append(",nvl(subid.descripcion,'') 																	subidentificador ");

	}
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		
		if(AsientosContablesXguardar){
		
		stringSqlQuery.append(" from ( ");
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" ac.id_contable ");
		stringSqlQuery.append(" ,o.id_pros_oper ");
		stringSqlQuery.append(" from asientos_contables ac   ");
		stringSqlQuery.append(" inner join contabilidad co on ac.id_contabilidad = co.id_contabilidad   ");
		stringSqlQuery.append(" inner join cat_periodos_contables pc on co.id_periodo = pc.id_periodo   ");
		stringSqlQuery.append(" inner join cat_transacciones t on ac.id_transaccion = t.id_transaccion   ");
		stringSqlQuery.append(" inner join operaciones o on ac.id_oper = o.id_oper  ");
		stringSqlQuery.append(" inner join Fmatf_t_Cat_Propietario cpr on o.id_propietario = cpr.id_propietario ");
		stringSqlQuery.append(" inner join prospecto_operaciones po on o.id_pros_oper = po.id_pros_oper ");		
		stringSqlQuery.append(" inner join vw_clientes_prospecto vcp on po.id_pros_oper = vcp.ID_PROS_OPER ");
		stringSqlQuery.append(" inner join datos_per_niveles dpn on po.id_datos_per_nivel = dpn.id_datos_per_nivel ");
		stringSqlQuery.append(" left outer join det_cobros dc on ac.referencia = dc.id_det_cobro ");
		stringSqlQuery.append(" left outer join cobros c on dc.id_cobro = c.id_cobro ");
		stringSqlQuery.append(" left outer join vw_pros_vehiculo_cotizacion pvc on o.id_pros_oper = pvc.id_pros_oper ");
		stringSqlQuery.append(" inner join cat_cuentas_contables catcu on ac.id_cuenta = catcu.id_cuenta ");
		stringSqlQuery.append(" left join cotizaciones cot on pvc.id_cotizacion = cot.id_cotizacion "); 
		stringSqlQuery.append(" left join Fmatf_t_Cat_Subidentificador subid on ac.id_subidentificador =subid.id_subidentificador "); 

		stringSqlQuery.append(" where ac.importe > 0 and co.id_periodo = "+idPeriodo+" and t.id_proceso = "+idProceso+"  ");
		if(Str.tieneValor(numContrato)){
			stringSqlQuery.append(" and o.numero_contrato like '%"+numContrato+"%' ");
		}
		if(idPropietario!= null && idPropietario.length > 0){
			stringSqlQuery.append(" and o.id_propietario in (:idPropietario) ");
		}
		if(fechaInicio!= null){
			stringSqlQuery.append(" and to_date(co.fecha_contable) >= to_date('"+Parser.shDate(fechaInicio)+"' ,'dd/MM/yyyy') ");
		}
		if(fechaFin!= null){
			stringSqlQuery.append(" and to_date(co.fecha_contable) <= to_date('"+Parser.shDate(fechaFin)+"' ,'dd/MM/yyyy') ");
		}
		if(idBanco!= null){
			stringSqlQuery.append(" and c.id_banco = "+idBanco+" ");
		}
		if(idTransaccion!= null){
			stringSqlQuery.append(" and t.id_transaccion = "+idTransaccion+" ");
		}
		if(idTipoCobro!= null){
			stringSqlQuery.append(" and c.id_tipo_cobro = "+idTipoCobro+" ");
		}
		
		//consumo
		if(PersonasConsumoComercial.CONSUMO.getId().equals(tipoCartera)){
			stringSqlQuery.append(" and vcp.tp in(1) and o.id_tipo_cartera = 1  ");//COT.CVE_IVA <> 5
		}
		//comercial
		if(PersonasConsumoComercial.COMERCIAL.getId().equals(tipoCartera)){
			stringSqlQuery.append("  and(vcp.tp = 2 or (vcp.tp = 1 and o.id_tipo_cartera = 2)) ");//COT.CVE_IVA = 5
		}
		
			stringSqlQuery.append(" group by ");
			stringSqlQuery.append("  ac.id_contable ");
			stringSqlQuery.append(" ,o.id_pros_oper ");
			stringSqlQuery.append(" ) r ");
		

		}else{
	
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
			stringSqlQuery.append("left outer join vw_pros_vehiculo_cotizacion pvc on o.id_pros_oper = pvc.id_pros_oper ");
			stringSqlQuery.append("left outer join rel_pago_proveedor rpp on pvc.id_cotizacion = rpp.id_cotizacion and rpp.id_opcion_accesorio = 1 "); 
			stringSqlQuery.append("left outer join cat_proveedores pr on rpp.id_proveedor = pr.id_proveedor "); 
			if(generaSci){
				stringSqlQuery.append("inner join cat_cuentas_contables catcu on ac.id_cuenta = catcu.id_cuenta ");
				stringSqlQuery.append("left join cotizaciones cot on pvc.id_cotizacion = cot.id_cotizacion "); 
			}
			stringSqlQuery.append(" left join Fmatf_t_Cat_Subidentificador subid on ac.id_subidentificador =subid.id_subidentificador "); 
			stringSqlQuery.append("where ac.importe > 0 ");
		
			//consumo
			if(PersonasConsumoComercial.CONSUMO.getId().equals(tipoCartera)) {
				stringSqlQuery.append(" and vcp.tp in(1) and o.id_tipo_cartera = 1 ");//COT.CVE_IVA <> 5
			}
			//comercial
			if(PersonasConsumoComercial.COMERCIAL.getId().equals(tipoCartera)) {
				stringSqlQuery.append(" and(vcp.tp = 2 or (vcp.tp = 1 and o.id_tipo_cartera = 2))  ");//COT.CVE_IVA = 5
			}
		}
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		if(!AsientosContablesXguardar){
			String aux = "and ";
			
			if (idPropietario != null && idPropietario.length > 0){
				stringSqlQuery.append(aux + "o.id_propietario in (:idPropietario) ");
				aux = "and ";
			}
			if (StringUtils.isNotEmpty(numContrato)){
				stringSqlQuery.append(aux + "o.numero_contrato like :numContrato ");
				aux = "and ";
			}
			if (idPeriodo != null){
				stringSqlQuery.append(aux + "co.id_periodo = :idPeriodo ");
				aux = "and ";
			}
			if (fechaInicio != null){
				stringSqlQuery.append(aux + "trunc(co.fecha_contable) >= trunc(:fechaInicio) ");
				aux = "and ";
			}
			if (fechaFin != null){
				stringSqlQuery.append(aux + "trunc(co.fecha_contable) <= trunc(:fechaFin) ");
				aux = "and ";
			}
			if (idProceso != null){
				stringSqlQuery.append(aux + "t.id_proceso = :idProceso ");
				aux = "and ";
			}
			if (idTransaccion != null){
				stringSqlQuery.append(aux + "t.id_transaccion = :idTransaccion ");
				aux = "and ";
			}
			if (idBanco != null){
				stringSqlQuery.append(aux + "c.id_banco = :idBanco ");
				aux = "and ";
			}
			
			if (idTipoCobro != null){
				stringSqlQuery.append(aux + "c.id_tipo_cobro = :idTipoCobro ");
				aux = "and ";
			}
			if(!generaSci){
				if (cveTipoPersona != null){
					stringSqlQuery.append(aux + "vcp.tp = :cveTipoPersona ");
				}
			}

			
			stringSqlQuery.append("order by ac.id_cuenta, o.numero_contrato asc ");
		}

	}

	@Override
	protected void addOptionalParameters(Query query) {
		
		if (idPropietario != null && idPropietario.length > 0){
			query.setParameterList("idPropietario",idPropietario);		
		}
		
		if(!AsientosContablesXguardar){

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
			if(!generaSci){
				if (cveTipoPersona != null){
					query.setParameter("cveTipoPersona",cveTipoPersona);	
				}
			}
		}
		
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		if(AsientosContablesXguardar){
			query.addEntity(SqlLayoutContablesSci.class);
		}else{
			query.addEntity(VwLayoutContables.class);
		}
	}
	
	
	
	

}
