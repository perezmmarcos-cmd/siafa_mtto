package finanmadrid.persistencia.filters.contabilidad;

import java.util.Date;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.comun.dominio.catalogos.StringUtils;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.transacciones.SqlFah;

/**
 *  .
 *  
 * @author amarroqu
 */
public class FahTransaccionesSqlFilter extends SqlFilter {
	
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
	
	private Date fechaInicio;
	private Date fechaFin;
	private Long idBanco;
	
	private Long idTransaccion;
	private Long idTipoCobro;
	
	private Long cveTipoPersona;
	

	public FahTransaccionesSqlFilter(String usuarioFAH, String ledgerNameGL, String empresa, String source, String centroCostos, String proyecto, String intercompania, Long idPeriodo, Long idProceso) {
		super();
		this.usuarioFAH = usuarioFAH;
		this.ledgerNameGL = ledgerNameGL;
		this.empresa = empresa; 
		this.source = source;
		this.centroCostos = centroCostos; 
		this.proyecto = proyecto; 
		this.intercompania = intercompania;
		
		this.idPeriodo = idPeriodo;
		this.idProceso = idProceso;
	}
	
	public FahTransaccionesSqlFilter(String usuarioFAH, String ledgerNameGL, String empresa, String source, String centroCostos, String proyecto, String intercompania, Long idPeriodo, Long idProceso, Long idTransaccion) {
		super();
		this.usuarioFAH = usuarioFAH;
		this.ledgerNameGL = ledgerNameGL;
		this.empresa = empresa; 
		this.source = source;
		this.centroCostos = centroCostos; 
		this.proyecto = proyecto; 
		this.intercompania = intercompania;
		
		this.idPeriodo = idPeriodo;
		this.idProceso = idProceso;
		this.idTransaccion = idTransaccion;
	}
	
	public FahTransaccionesSqlFilter(String usuarioFAH, String ledgerNameGL, String empresa, String source, String centroCostos, String proyecto, String intercompania, Long idPeriodo, Long idProceso, Long idTransaccion, String numContrato) {
		super();
		this.usuarioFAH = usuarioFAH;
		this.ledgerNameGL = ledgerNameGL;
		this.empresa = empresa; 
		this.source = source;
		this.centroCostos = centroCostos; 
		this.proyecto = proyecto; 
		this.intercompania = intercompania;
		
		this.idPeriodo = idPeriodo;
		this.idProceso = idProceso;
		this.idTransaccion = idTransaccion;
		this.numContrato = numContrato;
	}

	
	
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" select rownum id ");
		stringSqlQuery.append("  , e.prefix CABECERO_LINEA ");
		stringSqlQuery.append("  , e.transac_number NUMERACION_TRANSACCION ");
		stringSqlQuery.append("  , case when e.prefix = 'C' then :source else '' end  SOURCE ");
		stringSqlQuery.append("  , case when e.prefix = 'C' then e.importe else null end TOTAL_AMOUNT ");
		stringSqlQuery.append("  , case when e.prefix = 'C' then to_char(e.id_transaccion) else '' end TXN_TYPE ");
		stringSqlQuery.append("  , case when e.prefix = 'C' then  SUBSTR(nvl(e.referencia,'00'),-2) || e.numero_recibo || e.id_oper || e.id_transaccion || e.id_contabilidad else '' end TXN_NUM ");
		stringSqlQuery.append("  , case when e.prefix = 'C' then case when trunc(e.fecha_contable) <= trunc(vfpc.fecha_fin) then trunc(e.fecha_contable) else trunc(vfpc.fecha_fin) end else null end GL_DATE ");
		stringSqlQuery.append("  , :ledgerNameGL LEDGER_ID  ");
		stringSqlQuery.append("  , case when e.prefix = 'C' then :empresa else '' end  H_ID_1");
		stringSqlQuery.append("  , case when e.prefix = 'L' then e.line_number else null end LINE_NUMBER  ");
		stringSqlQuery.append("  , case when e.prefix = 'L' then to_char(e.id_subidentificador) || op.id_tipo_cartera || '90' || to_char(e.reverso) || to_char(e.cve_fah) || to_char(op.id_estatus_cartera)  else ''  end DIST_TYPE  ");
		stringSqlQuery.append("  , case when e.prefix = 'L' then to_char(e.id_subidentificador) else '' end DIST_TYPE1  ");
		stringSqlQuery.append("  , case when e.prefix = 'L' then to_char(op.id_tipo_cartera) else '' end DIST_TYPE2  ");
		stringSqlQuery.append("  , case when e.prefix = 'L' then '90' || to_char(e.reverso) else '' end DIST_TYPE3  ");
		stringSqlQuery.append("  , case when e.prefix = 'L' then to_char(e.cve_fah) else '' end DIST_TYPE4  ");
		stringSqlQuery.append("  , case when e.prefix = 'L' then to_char(op.id_estatus_cartera) else '' end DIST_TYPE5  ");
		stringSqlQuery.append("  , case when e.prefix = 'L' then '' else '' end DIST_TYPE6  ");
		stringSqlQuery.append("  , case when e.prefix = 'L' then '' else '' end DIST_TYPE7  ");
		stringSqlQuery.append("  , case when e.prefix = 'L' then e.importe else null end ENTERED_AMOUNT  ");
		stringSqlQuery.append("  , case when e.prefix = 'L' then 'MXN' else '' end ENTERED_CURRENCY  ");
		stringSqlQuery.append("  , case when e.prefix = 'L' then e.importe else null end ACCOUNTED_AMOUNT ");
		stringSqlQuery.append("  , case when e.prefix = 'L' then 'MXN' else '' end ACCOUNTED_CURRENCY  ");
		stringSqlQuery.append("  , case when e.prefix = 'L' then 'User' else '' end EXCHANGE_RATE_TYPE  ");
		stringSqlQuery.append("  , case when e.prefix = 'L' then '' else '' end EXCHANGE_RATE  ");
		stringSqlQuery.append("  , case when e.prefix = 'L' then '' else '' end EXCHANGE_RATE_DATE  ");
		stringSqlQuery.append("  , case when e.prefix = 'L' then :empresa else '' end LN_ID_1 ");
		stringSqlQuery.append("  , case when e.prefix = 'L' then to_char(cn1.id_nivel_1) else '' end LN_ID_3  ");
		stringSqlQuery.append("  , case when e.prefix = 'L' then :centroCostos else '' end LN_ID_4  ");
		stringSqlQuery.append("  , case when e.prefix = 'L' then  case when op.id_tipo_cartera = 1   ");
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
		stringSqlQuery.append("                                   end  else '' end LN_ID_5  ");
		stringSqlQuery.append("  , case when e.prefix = 'L' then 'CARTERCRPROPIA' else '' end LN_ID_6  ");
		stringSqlQuery.append("  , case when e.prefix = 'L' then :proyecto else '' end  LN_ID_7 ");
		stringSqlQuery.append("  , case when e.prefix = 'L' then :intercompania else '' end LN_ID_8  ");
		stringSqlQuery.append("  , case when e.prefix = 'L' then op.numero_contrato else '' end ATTRIBUTE_LN1 ");
		stringSqlQuery.append("  , case when e.prefix = 'L' and e.id_transaccion in (500) then SUBSTR(trim(cc.com_rfc) || ' ' || trim(cc.nombre) || ' ' || trim(cc.paterno) || ' ' || trim(cc.materno),0,150) else '' end ATTRIBUTE_LN2  ");
		stringSqlQuery.append("  , case when e.prefix = 'L' then null else null end FECHA_LIQUIDACION ");
		stringSqlQuery.append("  , :usuarioFAH CREATED_BY ");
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
		stringSqlQuery.append("		left join cat_bancos cb on ccc.id_banco = cb.id_banco ");
		stringSqlQuery.append("		left join vw_fecha_periodo_conta vfpc on vfpc.id_periodo = :idPeriodo ");
		stringSqlQuery.append("		where c.id_periodo = :idPeriodo and ac.id_subidentificador is not null  ");
		stringSqlQuery.append("		and op.fecha_activacion is not null ");
		
		if (idProceso != null) {
			stringSqlQuery.append(" and ct.id_proceso = :idProceso  ");
		}
		
		if (StringUtils.isNotEmpty(numContrato)) {
			stringSqlQuery.append(" and op.numero_contrato like :numContrato  ");	
		}
//		stringSqlQuery.append("		and (op.id_propietario in (1) or (op.id_propietario not in (1) and vfpc.fecha_fin < cpr.fecha_venta)) ");
		stringSqlQuery.append("		and (op.id_propietario not in (80) ) ");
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
		stringSqlQuery.append("left join ( ");
		stringSqlQuery.append("	      select distinct(op.id_oper) ");      
		stringSqlQuery.append("	      , max(bec.id_estatus_posterior) over (partition by op.id_oper order by bec.id_periodo desc) id_estatus_cartera ");
		stringSqlQuery.append("	      from operaciones op ");
		stringSqlQuery.append("	      left join FMATF_T_BIT_ESTATUS_CARTERA bec on op.id_oper = bec.id_oper and  bec.id_periodo <= :idPeriodo ");           
		stringSqlQuery.append("	) est on op.id_oper = est.id_oper ");
		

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
		query.addEntity(SqlFah.class);
	}
	
	

}
