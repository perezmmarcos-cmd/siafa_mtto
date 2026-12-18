package finanmadrid.persistencia.filters.cobranza;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.comun.dominio.catalogos.StringUtils;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlReportePromesasPagoCobranza;

public class ReportePromesasPagoCobranzaSqlFilter extends SqlFilter {

	private String contrato;
	private String fechaPromesaInicial = "";
	private String fechaPromesaFinal = "";
	private Long   idCartera;
	private Long   idEmpresa;
	private Long   idCobrador;
	private String nombre;
	private String paterno;
	private String materno;
	private String fechaPromesaRealInicial;
	private String fechaPromesaRealFinal;
	
	public ReportePromesasPagoCobranzaSqlFilter(String contrato,
			String fechaPromesaInicial, String fechaPromesaFinal,
			Long idCartera, Long idEmpresa, Long idCobrador, String nombre,
			String paterno, String materno, String fechaPromesaRealInicial,
			String fechaPromesaRealFinal) {
		super();
		this.contrato = contrato;
		this.fechaPromesaInicial = fechaPromesaInicial;
		this.fechaPromesaFinal = fechaPromesaFinal;
		this.idCartera = idCartera;
		this.idEmpresa = idEmpresa;
		this.idCobrador = idCobrador;
		this.nombre = nombre;
		this.paterno = paterno;
		this.materno = materno;
		this.fechaPromesaRealInicial = fechaPromesaRealInicial;
		this.fechaPromesaRealFinal = fechaPromesaRealFinal;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("	select ");
		stringSqlQuery.append("	 prom.id_promesas_cobranza ");
		stringSqlQuery.append("	,o.id_oper ");
		stringSqlQuery.append("	,o.numero_contrato ");
		stringSqlQuery.append("	,vw.nombre||' '||vw.paterno||' '||vw.materno  NOMBRE_CLIENTE ");
		stringSqlQuery.append("	,prom.fecha_captura  ");
		stringSqlQuery.append("	,prom.fecha_promesa FECHA_INGRESO_PROMESA ");
		stringSqlQuery.append("	,prom.comentario ");
		stringSqlQuery.append("	,EMPRESA.empresa EMPRESA_COBRANZA ");
		stringSqlQuery.append("	,cat.usuario COBRADOR ");
		stringSqlQuery.append("	,prom.MONTO_PROMESA ");
		stringSqlQuery.append("	,prom.seguimiento ");
		
		stringSqlQuery.append("	,prom.MONTO_PROMESA MONTO_PROMESA_REAL ");
		stringSqlQuery.append("	,prom.FECHA_PROMESA FECHA_PROMESA_REAL ");
		
		
		if( fechaPromesaInicial  != null  && fechaPromesaFinal  != null ){
			if(!"".equals(fechaPromesaInicial) && !"".equals(fechaPromesaFinal) ){
				stringSqlQuery.append("	,PAGO.fecha_cobro FECHA_COBRO ");
				stringSqlQuery.append("	,PAGO.imp_disperso MONTO_COBRO ");
			}else{
				stringSqlQuery.append("	,null FECHA_COBRO ");
				stringSqlQuery.append("	,null MONTO_COBRO ");
			}
		}else{
			stringSqlQuery.append("	,null FECHA_COBRO ");
			stringSqlQuery.append("	,null MONTO_COBRO ");
		}
		
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("	from operaciones o ");
		stringSqlQuery.append("	inner join FMATF_T_PROMESAS_COBRANZA prom on o.id_oper = prom.id_oper ");
		stringSqlQuery.append("	inner join cat_usuarios cat on prom.id_usuario = cat.id_usuario ");
		stringSqlQuery.append("	inner join vw_clientes_prospecto vw on o.id_pros_oper = vw.ID_PROS_OPER  ");
		
		stringSqlQuery.append("	inner join detalle_cartera deta on o.id_oper = deta.id_oper ");
		stringSqlQuery.append("	inner join rel_detalle_cartera rel on deta.id_oper = rel.id_oper and deta.id_cobranza = rel.id_cobranza ");
		stringSqlQuery.append("	inner join fmatf_t_historico_cartera h on deta.id_cobranza = h.id_cobranza and h.activa = 'S' ");
		stringSqlQuery.append("	inner join cartera ca on deta.id_cartera = ca.id_cartera ");
		
		stringSqlQuery.append("	inner join ( ");
		stringSqlQuery.append("	select ");
		stringSqlQuery.append("	deta.id_oper ");
		stringSqlQuery.append("	,emp.nombre empresa ");
		stringSqlQuery.append("	from detalle_cartera deta ");
		stringSqlQuery.append("	inner join fmatf_t_historico_cartera h on deta.id_cobranza = h.id_cobranza and h.activa = 'S' ");
		stringSqlQuery.append("	inner join cartera ca on deta.id_cartera = ca.id_cartera ");
		stringSqlQuery.append("	inner join REL_CARTERA_EMPRESA rel on ca.id_cartera = rel.id_cartera ");
		stringSqlQuery.append("	inner join empresas_cartera emp on rel.id_empresa_cartera = emp.id_empresa_cartera ");
		stringSqlQuery.append("	)EMPRESA on o.id_oper = EMPRESA.id_oper ");
		
		
		if( fechaPromesaInicial  != null  && fechaPromesaFinal  != null ){
			if(!"".equals(fechaPromesaInicial) && !"".equals(fechaPromesaFinal) ){
				
			stringSqlQuery.append("	left join( ");
			stringSqlQuery.append("	select  ");
			stringSqlQuery.append("	o.id_oper        id_oper ");
			stringSqlQuery.append("	, SUM((ca.amortizacion + ca.interes + ca.iva + nvl(vp.moratorios, 0) + nvl(vp.iva_moratorios, 0) + nvl(vp.por_liquidacion, 0) +  ");
			stringSqlQuery.append("	nvl(vp.iva_por_liquidacion, 0) + nvl(vp.gastos_cobranza, 0) + nvl(vp.gastos_cobranza, 0))) imp_disperso ");
			stringSqlQuery.append("	, MAX(cob.fecha_cobro) fecha_cobro   ");
			stringSqlQuery.append("	from operaciones o ");
			stringSqlQuery.append("	inner join amortizaciones a on a.id_oper = o.id_oper ");
			stringSqlQuery.append("	inner join cobros_amortizacion ca on ca.id_oper = a.id_oper and ca.numero_recibo = a.numero_recibo ");
			stringSqlQuery.append("	inner join det_cobros dc on ca.id_det_cobro = dc.id_det_cobro ");
			stringSqlQuery.append("	inner join cobros cob on dc.id_cobro = cob.id_cobro ");
			stringSqlQuery.append("	left outer join vw_penalizaciones vp on dc.id_det_cobro = vp.id_det_cobro and ca.id_oper = vp.id_oper and ca.numero_recibo = vp.numero_recibo ");
			stringSqlQuery.append("	where cob.fecha_cobro between to_date('"+fechaPromesaInicial+"','dd/mm/yyyy') and to_date('"+fechaPromesaFinal+"','dd/mm/yyyy')  ");
			stringSqlQuery.append("	group by o.id_oper     ");
			stringSqlQuery.append("	)PAGO on o.id_oper = PAGO.id_oper ");
			}
		}
		
		stringSqlQuery.append("	where o.id_oper is not null ");
		
		
		 
		 if(fechaPromesaRealInicial  != null  && fechaPromesaRealFinal  != null){
			 if(!"".equals(fechaPromesaRealInicial) &&  !"".equals(fechaPromesaRealFinal) ){
				 stringSqlQuery.append(" and prom.FECHA_PROMESA between	 to_date('"+fechaPromesaRealInicial+"','dd/mm/yyyy') and to_date('"+fechaPromesaRealFinal+"','dd/mm/yyyy')  ");
			 }
		 }
		
		
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {		
		String prefix = " and ";
		if (StringUtils.isNotEmpty(contrato)){
			stringSqlQuery.append(prefix + "o.NUMERO_CONTRATO like  :contrato ");
		}
		if (StringUtils.isNotEmpty(nombre)){
			stringSqlQuery.append(prefix + "vw.NOMBRE like :nombre ");
		}
		if (StringUtils.isNotEmpty(paterno)){
			stringSqlQuery.append(prefix + "vw.PATERNO like :paterno ");
		}	
		if (StringUtils.isNotEmpty(materno)){
			stringSqlQuery.append(prefix + "vw.MATERNO like :materno ");
		}
		if (idCartera != null){
			stringSqlQuery.append(prefix + "ca.ID_CARTERA = :idCartera ");
		}		
		if (idEmpresa != null){
			stringSqlQuery.append(prefix + "rel.ID_EMPRESA_CARTERA = :idEmpresa ");
		}		
		if (idCobrador != null){
			stringSqlQuery.append(prefix + "rel.ID_COBRADOR = :idCobrador ");
		}

	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		
		 if (StringUtils.isNotEmpty(contrato)){
			 query.setParameter("contrato","%" + contrato + "%");
		 }
		 if (StringUtils.isNotEmpty(nombre)){
			 query.setParameter("nombre","%" + nombre + "%");
		 }
		 if (StringUtils.isNotEmpty(paterno)){
			 query.setParameter("paterno","%" + paterno + "%");
		 }
		 if (StringUtils.isNotEmpty(materno)){
			 query.setParameter("materno","%" + materno + "%");
		 }
		 if(idCartera != null){
			 query.setParameter("idCartera","" + idCartera + "");
		 }
		 if(idEmpresa != null){
			 query.setParameter("idEmpresa","" + idEmpresa + "");
		 }
		 if(idCobrador != null){
			 query.setParameter("idCobrador","" + idCobrador + "");
		 }
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlReportePromesasPagoCobranza.class);
	}

}
