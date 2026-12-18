package finanmadrid.persistencia.filters.contabilidad;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlSaldosAfavor;

public class SaldosAfavorSqlFilter extends SqlFilter {
	
	private String TxtContrato;
	private String TxtNombre;
	private String TxtPaterno;
	private String TxtMaterno;
	
	private Long Propietario;
	private Long ComboEstatus;
	private Long PeriodoLiquidacion;
	
	private String FechaInicio;
	private String FechaFinal;
	
	private String rfc;
	private Long   tipoCuenta;
	private Long   idBanco;
	private String cuenta;
	
	private String titularOtercero;
	private String pagoSaldos;
	
	public SaldosAfavorSqlFilter(){
	}

	
	
	
	
	public SaldosAfavorSqlFilter(String txtContrato, String txtNombre,
			String txtPaterno, String txtMaterno, Long propietario,
			Long comboEstatus, Long periodoLiquidacion, String fechaInicio,
			String fechaFinal, String rfc, Long tipoCuenta, Long idBanco,
			String cuenta,
			String titularOtercero,
			String pagoSaldos
			) {
		super();
		TxtContrato = txtContrato;
		TxtNombre = txtNombre;
		TxtPaterno = txtPaterno;
		TxtMaterno = txtMaterno;
		Propietario = propietario;
		ComboEstatus = comboEstatus;
		PeriodoLiquidacion = periodoLiquidacion;
		FechaInicio = fechaInicio;
		FechaFinal = fechaFinal;
		this.rfc = rfc;
		this.tipoCuenta = tipoCuenta;
		this.idBanco = idBanco;
		this.cuenta = cuenta;
		this.titularOtercero =titularOtercero;
		this.pagoSaldos = pagoSaldos;
	}





//	public SaldosAfavorSqlFilter(String txtContrato, String txtNombre,
//			String txtPaterno, String txtMaterno, Long propietario,
//			Long comboEstatus, Long periodoLiquidacion, String fechaInicio,
//			String fechaFinal,
//			String titularOtercero,
//			String pagoSaldos
//	) {
//		super();
//		TxtContrato = txtContrato;
//		TxtNombre = txtNombre;
//		TxtPaterno = txtPaterno;
//		TxtMaterno = txtMaterno;
//		Propietario = propietario;
//		ComboEstatus = comboEstatus;
//		PeriodoLiquidacion = periodoLiquidacion;
//		FechaInicio = fechaInicio;
//		FechaFinal = fechaFinal;
//		this.titularOtercero =titularOtercero;
//		this.pagoSaldos = pagoSaldos;
//
//	}

	protected void addProjection(StringBuilder stringSqlQuery) {


		stringSqlQuery.append(" select      ");
		stringSqlQuery.append(" o.id_oper   ");
		stringSqlQuery.append(" ,o.id_pros_oper ");  
		stringSqlQuery.append(" ,o.numero_contrato  ");  
		stringSqlQuery.append(" ,vw.nombre||' '||vw.paterno||' '||vw.materno nombre_completo_cliente    ");
		stringSqlQuery.append(" ,prop.descripcion propietario    ");
		stringSqlQuery.append(" ,car.descripcion tipo_cartera   ");
		stringSqlQuery.append(" ,to_char(o.fecha_activacion,'dd/mm/yyyy') fecha_activacion   ");
		stringSqlQuery.append(" ,fav2.fecha_liquidacion fecha_liquidacion   ");
		stringSqlQuery.append(" ,cats.descripcion estatus_contrato   ");
		stringSqlQuery.append(" ,catfav.descripcion estatus_notificacion   ");
		stringSqlQuery.append(" ,fav2.fecha_notificacion fecha_notificacion   ");
		stringSqlQuery.append(" ,fav.importe saldos_a_favor  ");
		stringSqlQuery.append(" ,nvl(fav2.saldo_pagado,0) saldo_pagado   ");
		stringSqlQuery.append(" ,fav.importe - nvl(fav2.saldo_pagado,0) saldo_por_pagar   ");
		stringSqlQuery.append(" ,fav2.fecha_saldo_a_pagar fecha_pago   ");
		stringSqlQuery.append(" ,fav2.nombre||' '||fav2.paterno||' '||fav2.materno titular_cuenta   ");
		stringSqlQuery.append(" ,fav2.saldo_a_favor   ");
		stringSqlQuery.append(" ,pe.periodo   ");
		stringSqlQuery.append(" ,ya.descripcion concepto_cuenta  ");
		stringSqlQuery.append(" ,f_get_telefonos(o.id_pros_oper) telefono  ");
		stringSqlQuery.append(" ,CORREO.correo correo ");
		stringSqlQuery.append(" ,fav2.id_saldos_devolucion  ");
		stringSqlQuery.append(" ,fav2.nombre||' '||fav2.paterno||' '||fav2.materno nombre_completo_titular   "); 
		stringSqlQuery.append(" ,fav2.rfc rfc  ");
		stringSqlQuery.append(" ,fav2.cuenta cuenta ");
		stringSqlQuery.append(" ,tipo.descripcion  tipo_cuenta ");
		stringSqlQuery.append(" ,catb.descripcion banco ");
		stringSqlQuery.append(" ,fav2.id_estatus_saldos ");
		stringSqlQuery.append(" ,to_char(fav2.FECHA_COBRO,'dd/mm/yyyy') FECHA_COBRO ");
		
		stringSqlQuery.append(" ,to_char(fav2.fecha_validar_por_pagar ,'dd/mm/yyyy') fecha_validar_por_pagar ");
		stringSqlQuery.append(" ,to_char(fav2.fecha_liquidacion,'dd/mm/yyyy') fecha_liquidacion ");
		
		
		
		
		stringSqlQuery.append(" from operaciones o   ");
		stringSqlQuery.append(" inner join fmatf_t_saldos_a_favor fav on o.id_oper = fav.id_oper  ");
		stringSqlQuery.append(" inner join fmatf_t_saldos_devoluciones fav2 on o.id_oper = fav2.id_oper  ");
		stringSqlQuery.append(" inner join cat_periodos_contables pe on fav2.id_periodo = pe.id_periodo ");
		stringSqlQuery.append(" inner join fmatf_t_cat_tipo_pago ya on fav2.id_tipo_pago = ya.id_tipo_pago ");
		
		if("PAGO_SALDOS".equals(pagoSaldos)){
			//stringSqlQuery.append(" and id_estatus_saldos in ( "+SiafaConstantes.POR_PAGAR+","+" "+SiafaConstantes.PAGADO+" ) ");
		}
		
		
		stringSqlQuery.append(" left  join cat_tipos_cuenta tipo on fav2.cve_tipo_cuenta = tipo.cve_tipo_cuenta  ");
		stringSqlQuery.append(" left join cat_bancos catb on fav2.id_banco = catb.id_banco  ");
		stringSqlQuery.append(" left join fmatf_t_estatus_saldos catfav on fav2.id_estatus_saldos = catfav.id_estatus_saldos  ");
		 
		stringSqlQuery.append(" inner join prospecto_operaciones pro on o.id_pros_oper = pro.id_pros_oper  ");
		stringSqlQuery.append(" inner join cat_status_operacion cats on pro.cve_status = cats.cve_status  ");
		stringSqlQuery.append(" inner join FMATF_T_CAT_TIPOS_CARTERA car on o.id_tipo_cartera = car.id_tipo_cartera  ");
		stringSqlQuery.append(" inner join vw_clientes_prospecto vw on o.id_pros_oper = vw.ID_PROS_OPER   ");
		stringSqlQuery.append(" inner join fmatf_t_cat_propietario prop on o.id_propietario = prop.id_propietario   ");

		stringSqlQuery.append(" inner join(  ");
		stringSqlQuery.append(" select mo.correo, pp.id_pros_oper from prospecto pp ");
		stringSqlQuery.append(" inner join prospectos_morales mo on pp.id_accesorio = mo.id_pros_moral ");
		stringSqlQuery.append(" where pp.id_rol = 1 and pp.tipo_accesorio = 9 and pp.status_activo = 'S'  ");
		stringSqlQuery.append(" union all ");
		stringSqlQuery.append(" select fi.correo, pp.id_pros_oper from prospecto pp ");
		stringSqlQuery.append(" inner join prospectos_fisicos fi on pp.id_accesorio = fi.id_pros_fisico ");
		stringSqlQuery.append(" where pp.id_rol = 1 and pp.tipo_accesorio = 4 and pp.status_activo = 'S' ");
		stringSqlQuery.append(" )CORREO on o.id_pros_oper = CORREO.id_pros_oper ");
		
		
	}
	
	
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		
		String sql = "where "; 

		if(TxtContrato != null && !"".equals(TxtContrato)){
			stringSqlQuery.append(sql+ " o.numero_contrato like '%"+TxtContrato.trim()+"%' ");
			sql = "and ";
		}
		if(Propietario != null && !"".equals(Propietario) ){
			stringSqlQuery.append(sql+ " prop.id_propietario = "+Propietario+" ");
			sql = "and ";
		}
		if(PeriodoLiquidacion != null && !"".equals(PeriodoLiquidacion)){
			stringSqlQuery.append(sql+ " fav2.id_periodo = "+PeriodoLiquidacion+" ");
			sql = "and ";
		}

		if("PAGO_SALDOS".equals(pagoSaldos)){
			if(FechaInicio != null && FechaFinal!=null && !"".equals(FechaInicio) && !"".equals(FechaFinal)){
				stringSqlQuery.append(sql+ " fav2.fecha_validar_por_pagar between to_date('"+FechaInicio+"','DD/MM/YYYY') and to_date('"+FechaFinal+"','DD/MM/YYYY') ");
				sql = "and ";
			}
		}else{
			if(FechaInicio != null && FechaFinal!=null && !"".equals(FechaInicio) && !"".equals(FechaFinal)){
				stringSqlQuery.append(sql+ " trunc(fav2.fecha_liquidacion) between to_date('"+FechaInicio+"','dd/mm/yyyy') and to_date('"+FechaFinal+"','dd/mm/yyyy') ");
				sql = "and ";
			}
		}

		if(ComboEstatus != null && !"".equals(ComboEstatus)){
			stringSqlQuery.append(sql+ " fav2.id_estatus_saldos = "+ComboEstatus+" ");
			sql = "and ";
		}
		
		
		
		if("TERCERO".equals(titularOtercero)){
			
			if(TxtNombre != null && !"".equals(TxtNombre)){
				stringSqlQuery.append(sql+ " fav2.nombre like '%"+TxtNombre.trim()+"%' ");
				sql = "and ";
			}
			if(TxtPaterno != null && !"".equals(TxtPaterno) ){
				stringSqlQuery.append(sql+ " fav2.paterno like '%"+TxtPaterno.trim()+"%' ");
				sql = "and ";
			}
			if(TxtMaterno != null && !"".equals(TxtMaterno) ){
				stringSqlQuery.append(sql+ " fav2.materno like '%"+TxtMaterno.trim()+"%' ");
				sql = "and ";
			}
			if(rfc != null && !"".equals(rfc) ){
				stringSqlQuery.append(sql+ " fav2.rfc = '%"+rfc+"%' ");
				sql = "and ";
			}
			if(tipoCuenta != null && !"".equals(tipoCuenta) ){
				stringSqlQuery.append(sql+ " fav2.cve_tipo_cuenta = "+tipoCuenta+" ");
				sql = "and ";
			}
			if(idBanco != null && !"".equals(idBanco) ){
				stringSqlQuery.append(sql+ " fav2.id_banco = "+idBanco+" ");
				sql = "and ";
			}
			if(cuenta != null && !"".equals(cuenta) ){
				stringSqlQuery.append(sql+ " fav2.cuenta = '%"+cuenta+"%' ");
				sql = "and ";
			}
		}
	
	}
	
	
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
	}
	
	
	protected void addOptionalParameters(Query query) {
	}
	
	
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
	}

	
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlSaldosAfavor.class);
	}


	
	
}
