package finanmadrid.persistencia.filters.procesos.cobros;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.comun.dominio.catalogos.StringUtils;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlCobrosAplicados;

public class ConsultaCobrosAplicadosSqlFilter extends SqlFilter {
	
	private String contrato;
	private String fechaInicio;
	private String fechaFinal;
	private String nombre;
	private String paterno;
	private String materno;
	private Long   banco;
	
	public ConsultaCobrosAplicadosSqlFilter(String contrato,
			String fechaInicio, String fechaFinal, String nombre,
			String paterno, String materno, Long banco) {
		super();
		this.contrato = contrato;
		this.fechaInicio = fechaInicio;
		this.fechaFinal = fechaFinal;
		this.nombre = nombre;
		this.paterno = paterno;
		this.materno = materno;
		this.banco = banco;
	}
	
	public ConsultaCobrosAplicadosSqlFilter() {
		super();
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlCobrosAplicados.class);
		
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}

	@Override
	protected void addOptionalParameters(Query query) {
		
			 if (StringUtils.isNotEmpty(getNombre())){
				 query.setParameter("nombre","%" + getNombre() + "%");
			 }
			 if (StringUtils.isNotEmpty(getPaterno())){
				 query.setParameter("paterno","%" + getPaterno() + "%");
			 }
			 if (StringUtils.isNotEmpty(getMaterno())){
				 query.setParameter("materno","%" + getMaterno() + "%");
			 }
			 if (StringUtils.isNotEmpty(getContrato())){
				 query.setParameter("contrato","%" + getContrato() + "%");
			 }
			 if (StringUtils.isNotEmpty(getFechaInicio())) {
				query.setParameter("fechaInicio", Parser.mkDate(getFechaInicio(), "dd/MM/yyyy"));
			 }
			 if (StringUtils.isNotEmpty(getFechaFinal())) {
				query.setParameter("fechaFinal", Parser.mkDate(getFechaFinal(), "dd/MM/yyyy"));
			 }
			 if (getBanco() != null && !getBanco().equals(0L)) {
				query.setParameter("banco", getBanco());
			 }
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		String prefix = " and ";
		if (StringUtils.isNotEmpty(getNombre()) ){
			stringSqlQuery.append(prefix + "vw.NOMBRE like  :nombre ");
		}
		if (StringUtils.isNotEmpty(getPaterno()) ){
			stringSqlQuery.append(prefix + "vw.PATERNO like :paterno ");
		}
		if (StringUtils.isNotEmpty(getMaterno()) ){
			stringSqlQuery.append(prefix + "vw.MATERNO like :materno ");
		}	
		if (StringUtils.isNotEmpty(getContrato()) ){
			stringSqlQuery.append(prefix + "vw.NUMERO_CONTRATO like :contrato ");
		}
		
		if (StringUtils.isNotEmpty(getFechaInicio()) && StringUtils.isNotEmpty(getFechaFinal())) {
			stringSqlQuery.append("and trunc(vw.fecha_cobro) between trunc(:fechaInicio) and trunc(:fechaFinal) ");
		}
		if (getBanco() != null && !getBanco().equals(0L)) {
			stringSqlQuery.append("and vw.id_banco = :banco ");
		}
		
		stringSqlQuery.append("	order by  vw.numero_recibo asc  ");
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("	select  vw.*, cat.descripcion estatus, pago.descripcion forma_pago,cobro.descripcion tipo_aplicacion, SALDO_TOTAL.importe saldo_favor ,RECIBO_ESTATUS.estatus_recibo ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append("	from VW_COBROS_APLICADOS_EXT vw   ");
		stringSqlQuery.append("	left join(  ");
		stringSqlQuery.append("	select   ");
		stringSqlQuery.append("	bit.recibo  ");
		stringSqlQuery.append("	,bit.comision  ");
		stringSqlQuery.append("	,bit.iva_comision  ");
		stringSqlQuery.append("	,bit.ID_OPER  ");
		stringSqlQuery.append("	from fmatf_t_bit_comision_interes bit  ");
		stringSqlQuery.append("	)COVID_DEBER on vw.id_oper = COVID_DEBER.id_oper and vw.numero_recibo = COVID_DEBER.recibo  ");
		stringSqlQuery.append("	inner join amortizaciones am on vw.id_oper = am.id_oper and vw.numero_recibo = am.numero_recibo  ");
		stringSqlQuery.append("	inner join det_cobros det on vw.id_det_cobro = det.id_det_cobro  ");
		stringSqlQuery.append("	inner join FMATF_T_CAT_TIPO_PAGO pago on det.id_tipo_pago = pago.id_tipo_pago  ");
		stringSqlQuery.append("	inner join CAT_TIPO_APLICACION_COBRO cobro on det.ID_TIPO_APLICACION_COBRO = cobro.ID_TIPO_APLICACION_COBRO  ");
		stringSqlQuery.append("	inner join operaciones o on vw.id_oper = o.id_oper  ");
		stringSqlQuery.append("	inner join prospecto_operaciones pro on o.id_pros_oper = pro.id_pros_oper  ");
		stringSqlQuery.append("	inner join cat_status_operacion cat on pro.cve_status = cat.cve_status  ");
		
		
		stringSqlQuery.append("	left join( ");
		stringSqlQuery.append("	select   ");
		stringSqlQuery.append("	SALDO_MAXIMO.id_oper ");
		stringSqlQuery.append("	,SALDO_MAXIMO.id_det_cobro ");
		stringSqlQuery.append("	,aa.importe ");
		stringSqlQuery.append("	from fmatf_t_saldos_a_favor aa ");
		stringSqlQuery.append("	inner join( ");
		stringSqlQuery.append("	select  ");
		stringSqlQuery.append("	o.id_oper ");
		stringSqlQuery.append("	,max(det.id_det_cobro) id_det_cobro ");
		stringSqlQuery.append("	from operaciones o ");
		stringSqlQuery.append("	inner join det_cobros det on o.REFERENCIA_UNICA = det.REFERENCIA ");
		stringSqlQuery.append("	group by o.id_oper ");
		stringSqlQuery.append("	)SALDO_MAXIMO on aa.id_oper = SALDO_MAXIMO.id_oper ");
		stringSqlQuery.append("	)SALDO_TOTAL on vw.id_oper = SALDO_TOTAL.id_oper and vw.id_det_cobro = SALDO_TOTAL.id_det_cobro ");
		
		stringSqlQuery.append("	inner join( ");
		stringSqlQuery.append("	select  ");
		stringSqlQuery.append("	am.id_oper ");
		stringSqlQuery.append("	,am.numero_recibo ");
		stringSqlQuery.append("	,sum(round(nvl(am.amortizacion,0)+nvl(am.interes,0)+nvl(am.iva,0)+nvl(COVID_DEBER.comision,0)+nvl(COVID_DEBER.iva_comision,0),2)) DEBER ");
		stringSqlQuery.append("	,PAGADO.PAGADO_MONTO ");
		stringSqlQuery.append("	,case when  ");
		stringSqlQuery.append("	sum(round(nvl(am.amortizacion,0)+nvl(am.interes,0)+nvl(am.iva,0)+nvl(COVID_DEBER.comision,0)+nvl(COVID_DEBER.iva_comision,0),2)) <=  ");
		stringSqlQuery.append("	PAGADO.PAGADO_MONTO ");
		stringSqlQuery.append("	then 'PAGADO'  ");
		stringSqlQuery.append("	else 'PARCIAL' end estatus_recibo ");
		stringSqlQuery.append("	from amortizaciones am ");
		stringSqlQuery.append("	left join( ");
		stringSqlQuery.append("	select  ");
		stringSqlQuery.append("	bit.recibo ");
		stringSqlQuery.append("	,bit.comision ");
		stringSqlQuery.append("	,bit.iva_comision ");
		stringSqlQuery.append("	,bit.ID_OPER ");
		stringSqlQuery.append("	from fmatf_t_bit_comision_interes bit ");
		stringSqlQuery.append("	)COVID_DEBER on am.id_oper = COVID_DEBER.id_oper and am.numero_recibo = COVID_DEBER.recibo ");
		
		
		stringSqlQuery.append("	inner join ( ");
		stringSqlQuery.append("	select ");
		stringSqlQuery.append("	vw.id_oper ");
		stringSqlQuery.append("	,vw.numero_recibo ");
		stringSqlQuery.append("	,sum(round(nvl(vw.amortizacion,0)+nvl(vw.interes,0)+nvl(vw.iva,0)+nvl(vw.INTERES_COMISION,0)+nvl(vw.IVA_COMISION,0),2)) PAGADO_MONTO ");
		stringSqlQuery.append("	from VW_COBROS_APLICADOS_EXT vw  ");
		
		//stringSqlQuery.append("	where vw.fecha_aplicacion is not null  and vw.NUMERO_CONTRATO like '%0000701004133%'  ");
		
		stringSqlQuery.append("	where vw.fecha_aplicacion is not null  ");
		System.out.println("");
		String prefix = " and ";
		if (StringUtils.isNotEmpty(getNombre()) ){
			stringSqlQuery.append(prefix + "vw.NOMBRE like  '%"+getNombre()+"%' ");
		}
		if (StringUtils.isNotEmpty(getPaterno()) ){
			stringSqlQuery.append(prefix + "vw.PATERNO like  '%"+getPaterno()+"%' ");
		}
		if (StringUtils.isNotEmpty(getMaterno()) ){
			stringSqlQuery.append(prefix + "vw.MATERNO like  '%"+getMaterno()+"%' ");
		}	
		if (StringUtils.isNotEmpty(getContrato()) ){
			stringSqlQuery.append(prefix + "vw.NUMERO_CONTRATO like  '%"+getContrato()+"%' ");
		}
		
		if (StringUtils.isNotEmpty(getFechaInicio()) && StringUtils.isNotEmpty(getFechaFinal())) {
			stringSqlQuery.append("and trunc(vw.fecha_cobro) between trunc(to_date('"+getFechaInicio()+"','dd/mm/yyyy')) and trunc(to_date('"+getFechaFinal()+"','dd/mm/yyyy')) ");
		}
		if (getBanco() != null && !getBanco().equals(0L)) {
			stringSqlQuery.append("and vw.id_banco =  "+getBanco()+" ");
		}
		
		stringSqlQuery.append("	group by vw.numero_recibo,vw.id_oper ");
		stringSqlQuery.append("	)PAGADO on am.id_oper = PAGADO.id_oper and am.numero_recibo = PAGADO.numero_recibo ");
		
		
		stringSqlQuery.append("	group by am.id_oper ,am.numero_recibo ,PAGADO.PAGADO_MONTO  ");
		stringSqlQuery.append("	)RECIBO_ESTATUS on vw.numero_recibo = RECIBO_ESTATUS.numero_recibo and vw.id_oper = RECIBO_ESTATUS.id_oper ");
		stringSqlQuery.append("	where vw.fecha_aplicacion is not null   ");

		
	}

	public String getContrato() {
		return contrato;
	}

	public void setContrato(String contrato) {
		this.contrato = contrato;
	}

	public String getFechaInicio() {
		return fechaInicio;
	}

	public void setFechaInicio(String fechaInicio) {
		this.fechaInicio = fechaInicio;
	}

	public String getFechaFinal() {
		return fechaFinal;
	}

	public void setFechaFinal(String fechaFinal) {
		this.fechaFinal = fechaFinal;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getPaterno() {
		return paterno;
	}

	public void setPaterno(String paterno) {
		this.paterno = paterno;
	}

	public String getMaterno() {
		return materno;
	}

	public void setMaterno(String materno) {
		this.materno = materno;
	}

	public Long getBanco() {
		return banco;
	}

	public void setBanco(Long banco) {
		this.banco = banco;
	}
	
}
