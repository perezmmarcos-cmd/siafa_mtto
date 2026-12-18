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
public class FahCifrasControlSqlFilter extends SqlFilter {
	
	private String ledgerNameGL;
	private String usuarioFAH;
	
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
	
	private String nombreArchivo;
	
	
	
	public FahCifrasControlSqlFilter(String usuarioFAH, String ledgerNameGL, Long idPeriodo, Long idProceso, String nombreArchivo) {
		super();
		this.usuarioFAH = usuarioFAH;
		this.ledgerNameGL = ledgerNameGL;
		this.idPeriodo = idPeriodo;
		this.idProceso = idProceso;
		this.nombreArchivo = nombreArchivo;
	}
	
	public FahCifrasControlSqlFilter(String usuarioFAH, String ledgerNameGL, Long idPeriodo, Long idProceso, Long idTransaccion, String nombreArchivo) {
		super();
		this.usuarioFAH = usuarioFAH;
		this.ledgerNameGL = ledgerNameGL;
		this.idPeriodo = idPeriodo;
		this.idProceso = idProceso;
		this.nombreArchivo = nombreArchivo;
		this.idTransaccion = idTransaccion;
	}
	
	public FahCifrasControlSqlFilter(String usuarioFAH, String ledgerNameGL, Long idPeriodo, Long idProceso, Long idTransaccion, String numContrato, String nombreArchivo) {
		super();
		this.usuarioFAH = usuarioFAH;
		this.ledgerNameGL = ledgerNameGL;
		this.idPeriodo = idPeriodo;
		this.idProceso = idProceso;
		this.nombreArchivo = nombreArchivo;
		this.idTransaccion = idTransaccion;
		this.numContrato = numContrato;
	}
	

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select 'CC'  ");
		stringSqlQuery.append("|| '|' || :nombreArchivo  ");
		stringSqlQuery.append("|| '|' || to_char(sysdate,'DD/MM/YYYY')  ");
		stringSqlQuery.append("|| '|' || sum(case when e.prefix = 'C' then 1 else 0 end)  ");
		stringSqlQuery.append("|| '|' || trim(to_char(sum(case when e.prefix = 'C' then e.importe else 0 end),'9999999999990D999999'))  ");
		stringSqlQuery.append("|| '|' || sum(case when e.prefix = 'L' then 1 else 0 end)  ");
		stringSqlQuery.append("|| '|' || trim(to_char(sum(case when e.prefix = 'L' then e.importe else 0 end),'9999999999990D999999'))  ");
		//stringSqlQuery.append("|| '|' || :ledgerNameGL ");
		stringSqlQuery.append("|| '|' || :usuarioFAH ");
		
						
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append("from ( ");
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
		if (StringUtils.isNotEmpty(numContrato)) {
			stringSqlQuery.append(" and op.numero_contrato like :numContrato  ");	
		}
		if (idTransaccion != null) {
			stringSqlQuery.append(" and ac.id_transaccion = :idTransaccion ");
		}
//		stringSqlQuery.append("		and (op.id_propietario in (1) or (op.id_propietario not in (1) and vfpc.fecha_fin < cpr.fecha_venta)) ");
		stringSqlQuery.append("		and (op.id_propietario not in (80) ) ");
		stringSqlQuery.append("		GROUP BY c.fecha_contable , ac.id_contabilidad ,ac.id_transaccion, AC.REVERSO, ac.id_oper, ac.numero_recibo, ac.referencia , GROUPING SETS ((ac.id_subidentificador, cb.cve_fah),(ac.id_transaccion, ac.id_contabilidad, c.fecha_contable, AC.REVERSO, ac.id_oper, ac.numero_recibo, ac.referencia))    ");
		stringSqlQuery.append(") e ");
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
	}

	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("nombreArchivo",nombreArchivo);	
		
//		query.setParameter("ledgerNameGL",ledgerNameGL);
		query.setParameter("usuarioFAH",usuarioFAH);
		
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
		
		if (cveTipoPersona != null){
			query.setParameter("cveTipoPersona",cveTipoPersona);	
		}
	}
		

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("order by e.id_transaccion, e.id_oper, e.fecha_contable, e.prefix, e.line_number ");
	}

	@Override
	protected void addEntidad(SQLQuery query) {
	}
	
	

}
