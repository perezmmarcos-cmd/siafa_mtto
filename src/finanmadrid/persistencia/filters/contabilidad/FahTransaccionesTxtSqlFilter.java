package finanmadrid.persistencia.filters.contabilidad;

import java.util.Date;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.comun.dominio.catalogos.StringUtils;
import finanmadrid.persistencia.filters.SqlFilter;

/**
 *  .
 *  
 * @author amarroqu
 */
public class FahTransaccionesTxtSqlFilter extends SqlFilter {
	
	private String usuarioFAH;
	private String ledgerNameGL;
	
	private String empresa;
	private String source;
	
	private String centroCostos;
	private String proyecto;
	private String intercompania;
	
	private Long idPeriodo;
	private Long idProceso;
	
	private String numContrato;
//	private Long[] idPropietario;
	
	private Date fechaInicio;
	private Date fechaFin;
	
	private Long idBanco;
	
	private Long idTransaccion;
	private Long idTipoCobro;
	
	private Long cveTipoPersona;
	

	public FahTransaccionesTxtSqlFilter(String usuarioFAH, String ledgerNameGL, String empresa, String source, String centroCostos, String proyecto, String intercompania, Long idPeriodo, Long idProceso) {
		super();
		this.idPeriodo = idPeriodo;
		this.idProceso = idProceso;
		
		this.usuarioFAH = usuarioFAH;
		this.ledgerNameGL = ledgerNameGL;
		this.empresa = empresa; 
		this.source = source;
		
		this.centroCostos = centroCostos;
		this.proyecto = proyecto;
		this.intercompania = intercompania;
	}
	
	public FahTransaccionesTxtSqlFilter(String usuarioFAH, String ledgerNameGL, String empresa, String source, String centroCostos, String proyecto, String intercompania, Long idPeriodo, Long idProceso, Long idTransaccion) {
		super();
		this.idPeriodo = idPeriodo;
		this.idProceso = idProceso;
		this.idTransaccion = idTransaccion;
		
		this.usuarioFAH = usuarioFAH;
		this.ledgerNameGL = ledgerNameGL;
		this.empresa = empresa; 
		this.source = source;	
		
		this.centroCostos = centroCostos;
		this.proyecto = proyecto;
		this.intercompania = intercompania;
	}
	
	public FahTransaccionesTxtSqlFilter(String usuarioFAH, String ledgerNameGL, String empresa, String source, String centroCostos, String proyecto, String intercompania, Long idPeriodo, Long idProceso, Long idTransaccion, String numContrato) {
		super();
		this.idPeriodo = idPeriodo;
		this.idProceso = idProceso;
		this.idTransaccion = idTransaccion;
		this.numContrato = numContrato;
		
		this.usuarioFAH = usuarioFAH;
		this.ledgerNameGL = ledgerNameGL;
		this.empresa = empresa; 
		this.source = source;	
		
		this.centroCostos = centroCostos;
		this.proyecto = proyecto;
		this.intercompania = intercompania;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" select e.prefix   ");
		stringSqlQuery.append("  || '|' || e.transac_number  ");
		stringSqlQuery.append("  || '|' || case when e.prefix = 'C' then :source else '' end ");
		stringSqlQuery.append("  || '|' || case when e.prefix = 'C' then trim(to_char(e.importe,'9999999999990D999999')) else '' end ");
		stringSqlQuery.append("  || '|' || case when e.prefix = 'C' then to_char(e.id_transaccion) else '' end ");
		stringSqlQuery.append("  || '|' || case when e.prefix = 'C' then SUBSTR(nvl(e.referencia,'00'),-2) || e.numero_recibo || e.id_oper || e.id_transaccion || e.id_contabilidad else '' end ");
		stringSqlQuery.append("  || '|' || case when e.prefix = 'C' then to_char(case when trunc(e.fecha_contable) <= trunc(vfpc.fecha_fin) then trunc(e.fecha_contable) else trunc(vfpc.fecha_fin) end,'DD/MM/YYYY') else '' end ");
		stringSqlQuery.append("  || '|' || :ledgerNameGL ");
		stringSqlQuery.append("  || '|' || case when e.prefix = 'C' then :empresa else '' end   ");
		stringSqlQuery.append("  || '|' || case when e.prefix = 'L' then to_char(e.line_number) else '' end   ");
		stringSqlQuery.append("  || '|' || case when e.prefix = 'L' then to_char(e.id_subidentificador) || op.id_tipo_cartera || '90' || to_char(e.reverso) || to_char(e.cve_fah) || to_char(op.id_estatus_cartera)  else ''  end   ");
		stringSqlQuery.append("  || '|' || case when e.prefix = 'L' then to_char(e.id_subidentificador) else '' end   ");
		stringSqlQuery.append("  || '|' || case when e.prefix = 'L' then to_char(op.id_tipo_cartera) else '' end   ");
		stringSqlQuery.append("  || '|' || case when e.prefix = 'L' then '90' || to_char(e.reverso) else '' end   ");
		stringSqlQuery.append("  || '|' || case when e.prefix = 'L' then to_char(e.cve_fah) else '' end   ");
		stringSqlQuery.append("  || '|' || case when e.prefix = 'L' then to_char(op.id_estatus_cartera) else '' end   ");
		stringSqlQuery.append("  || '|' || case when e.prefix = 'L' then '' else '' end   ");
		stringSqlQuery.append("  || '|' || case when e.prefix = 'L' then '' else '' end   ");
		stringSqlQuery.append("  || '|' || case when e.prefix = 'L' then trim(to_char(e.importe,'9999999999990D999999')) else '' end   ");
		stringSqlQuery.append("  || '|' || case when e.prefix = 'L' then 'MXN' else '' end   ");
		stringSqlQuery.append("  || '|' || case when e.prefix = 'L' then trim(to_char(e.importe,'9999999999990D999999')) else '' end  ");
		stringSqlQuery.append("  || '|' || case when e.prefix = 'L' then 'MXN' else '' end   ");
		stringSqlQuery.append("  || '|' || case when e.prefix = 'L' then 'User' else '' end   ");
		stringSqlQuery.append("  || '|' || case when e.prefix = 'L' then '' else '' end   ");
		stringSqlQuery.append("  || '|' || case when e.prefix = 'L' then '' else '' end  		 ");
		stringSqlQuery.append("  || '|' || case when e.prefix = 'L' then :empresa else '' end   ");
		stringSqlQuery.append("  || '|' || case when e.prefix = 'L' then to_char(cn1.id_nivel_1) else '' end   ");
		stringSqlQuery.append("  || '|' || case when e.prefix = 'L' then :centroCostos else '' end   ");
		stringSqlQuery.append("  || '|' || case when e.prefix = 'L' then  case when op.id_tipo_cartera = 1   ");
		stringSqlQuery.append("                                                then case when emp.id_cliente_empleado = 2     ");
		stringSqlQuery.append("                                                          then '19CRAUTO24'    ");
		stringSqlQuery.append("                                                          else case when v.usado = 'N'   ");
		stringSqlQuery.append("                                                                    then '19CRAUTO20'     ");
		stringSqlQuery.append("                                                                    else '19CRAUTO22'     ");
		stringSqlQuery.append("                                                                    end  ");
		stringSqlQuery.append("                                                          end        ");
		stringSqlQuery.append("                                                else   ");
		stringSqlQuery.append("                                             case when emp.id_cliente_empleado = 2   ");
		stringSqlQuery.append("                                                  then '19CRAUTO25'    ");
		stringSqlQuery.append("                                                  else case when v.usado = 'N'   ");
		stringSqlQuery.append("                                                            then '19CRAUTO21'     ");
		stringSqlQuery.append("                                                            else '19CRAUTO23'     ");
		stringSqlQuery.append("                                                       end  ");
		stringSqlQuery.append("                                             end                    ");
		stringSqlQuery.append("                                   end  else '' end   ");
		stringSqlQuery.append("  || '|' || case when e.prefix = 'L' then 'CARTERCRPROPIA' else '' end   ");
		stringSqlQuery.append("  || '|' || case when e.prefix = 'L' then :proyecto else '' end   ");
		stringSqlQuery.append("  || '|' || case when e.prefix = 'L' then :intercompania else '' end   ");
		stringSqlQuery.append("  || '|' || case when e.prefix = 'L' then op.numero_contrato else '' end   ");
		stringSqlQuery.append("  || '|' || case when e.prefix = 'L' and e.id_transaccion in (500) then SUBSTR(trim(cc.com_rfc) || ' ' || trim(cc.nombre) || ' ' || trim(cc.paterno) || ' ' || trim(cc.materno),0,150) else '' end   ");
		stringSqlQuery.append("  || '|' || case when e.prefix = 'L' then '' else '' end   ");
		stringSqlQuery.append("  || '|' || :usuarioFAH   ");
		
						
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append("from (        ");
		stringSqlQuery.append("		select case when ac.id_subidentificador is null then 'C' else 'L' end prefix     ");
		stringSqlQuery.append("		, ac.id_transaccion, ac.id_contabilidad   ");
		stringSqlQuery.append("		, c.fecha_contable  fecha_contable  ");
		stringSqlQuery.append("		, AC.REVERSO, ac.id_oper, ac.numero_recibo, ac.id_subidentificador, nvl(cb.cve_fah,'000') cve_fah, ac.referencia  ");
		stringSqlQuery.append("		, sum(nvl(ac.importe,0)) importe     ");
		stringSqlQuery.append("		, DENSE_RANK() OVER (partition by ac.id_transaccion, ac.id_contabilidad, c.fecha_contable, AC.REVERSO, ac.id_oper, ac.numero_recibo, ac.referencia  ORDER BY ac.id_transaccion, ac.id_contabilidad, c.fecha_contable, AC.REVERSO, ac.id_oper, ac.numero_recibo, ac.referencia, ac.id_subidentificador) AS line_number         ");
		stringSqlQuery.append("		, DENSE_RANK() OVER (ORDER BY ac.id_transaccion, ac.id_contabilidad, c.fecha_contable, AC.REVERSO, ac.id_oper, ac.numero_recibo, ac.referencia) AS transac_number         ");
		stringSqlQuery.append("		from asientos_contables ac     ");
		stringSqlQuery.append("		left join operaciones op on ac.id_oper = op.id_oper  ");
		stringSqlQuery.append("		left join fmatf_T_cat_propietario cpr on op.id_propietario = cpr.id_propietario ");
		stringSqlQuery.append("		left join contabilidad c on ac.id_contabilidad = c.id_contabilidad     ");
		stringSqlQuery.append("		left join cat_transacciones ct on ac.id_transaccion = ct.id_transaccion     ");
		stringSqlQuery.append("		left join cat_cuentas_contables ccc on ac.id_cuenta = ccc.id_cuenta     ");
		stringSqlQuery.append("		left join cat_bancos cb on ccc.id_banco = cb.id_banco     ");
		//stringSqlQuery.append("		left join cat_guias cg on ac.id_transaccion = cg.id_transaccion and ac.id_cuenta = cg.id_cuenta and ac.id_subidentificador = cg.id_subidentificador and ( (ac.reverso = 1 and ac.naturaleza = cg.naturaleza) or (ac.reverso = 2 and ac.naturaleza = decode(cg.naturaleza,'D','C','D'))) ");
		stringSqlQuery.append("		left join vw_fecha_periodo_conta vfpc on vfpc.id_periodo = :idPeriodo ");
		stringSqlQuery.append("		where c.id_periodo = :idPeriodo and ac.id_subidentificador is not null  ");
		stringSqlQuery.append("		and op.fecha_activacion is not null ");
		if (idProceso != null) {
			stringSqlQuery.append(" and ct.id_proceso = :idProceso  ");
		}
		//stringSqlQuery.append("		and (op.id_propietario in (1) or (op.id_propietario not in (1) and vfpc.fecha_fin < cpr.fecha_venta)) ");
		stringSqlQuery.append("		and (op.id_propietario not in (80) ) ");
		if (StringUtils.isNotEmpty(numContrato)) {
			stringSqlQuery.append(" and op.numero_contrato like :numContrato  ");	
		}
		if (idTransaccion != null) {
			stringSqlQuery.append(" and ac.id_transaccion = :idTransaccion ");
		}
		stringSqlQuery.append("		GROUP BY c.fecha_contable , ac.id_contabilidad ,ac.id_transaccion, AC.REVERSO, ac.id_oper, ac.numero_recibo, ac.referencia , GROUPING SETS ((ac.id_subidentificador, cb.cve_fah),(ac.id_transaccion, ac.id_contabilidad, c.fecha_contable, AC.REVERSO, ac.id_oper, ac.numero_recibo, ac.referencia))    ");
		stringSqlQuery.append("		order by c.fecha_contable , ac.id_contabilidad    ");
		stringSqlQuery.append(") e  ");
		stringSqlQuery.append("left join vw_fecha_periodo_conta vfpc on vfpc.id_periodo = :idPeriodo ");
		stringSqlQuery.append("left join operaciones op on e.id_oper = op.id_oper ");
		stringSqlQuery.append("left join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper  ");
		stringSqlQuery.append("left join datos_per_niveles dpn on po.id_datos_per_nivel = dpn.id_datos_per_nivel  ");
		stringSqlQuery.append("left join cat_nivel_1 cn1 on dpn.id_nivel_1 = cn1.id_nivel_1  ");
		stringSqlQuery.append("left join vw_pros_vehiculo_cotizacion vpvc on po.id_pros_oper =  vpvc.id_pros_oper  ");
		stringSqlQuery.append("left join vehiculos v on vpvc.id_vehiculo = v.id_vehiculo  ");
		stringSqlQuery.append("left join prospecto pr_em on  po.id_pros_oper = pr_em.id_pros_oper and pr_em.status_activo = 'S' and pr_em.id_rol = 1 and pr_em.tipo_accesorio = 3  ");
		stringSqlQuery.append("left join empleos emp on pr_em.id_accesorio = emp.id_empleo  ");
		stringSqlQuery.append("left join pago_comisiones pc on e.referencia = pc.id_pago_comision and e.id_transaccion in (500) ");
		stringSqlQuery.append("left join cat_comisionistas cc on pc.id_comisionista = cc.id_comisionista ");
		

	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
	}

	@Override
	protected void addOptionalParameters(Query query) {
		
//		if (idPropietario != null && idPropietario.length > 0){
//			query.setParameterList("idPropietario",Propietario.FINANMADRID.getClavesCatalogo());		
//		}
				
		query.setParameter("usuarioFAH",usuarioFAH);
		query.setParameter("ledgerNameGL",ledgerNameGL);
		query.setParameter("empresa",empresa);
		query.setParameter("source",source);
		
		query.setParameter("centroCostos",centroCostos);
		query.setParameter("proyecto",proyecto);
		query.setParameter("intercompania",intercompania);
		
		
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
		
		if (cveTipoPersona != null){
			query.setParameter("cveTipoPersona",cveTipoPersona);	
		}
	}
		

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("order by e.transac_number, e.prefix, e.line_number ");
	}

	@Override
	protected void addEntidad(SQLQuery query) {
	}
	
	

}
