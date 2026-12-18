package finanmadrid.persistencia.filters.cobranza;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlDatos;

public class ReportesCobranzaSqlFilter  extends SqlFilter {
	private short idCartera;	
	private short idEmpresa;
	private short idCobrador;
	private boolean datos=false;
	private String fechaAnioMes;
	private String idCobranza;

	public ReportesCobranzaSqlFilter(){
	}
	
	public ReportesCobranzaSqlFilter(String idCobranza){
		 this.idCobranza=idCobranza;
	}
	
	public ReportesCobranzaSqlFilter(short idCartera,String idCobranza){
		 this.idCartera=idCartera;
		 this.idCobranza=idCobranza;
	}
	public ReportesCobranzaSqlFilter(short idCartera,short  idEmpresa, String idCobranza){
		 this.idCartera=idCartera;
		 this.idEmpresa=idEmpresa;	
		 this.idCobranza=idCobranza;
	}
	
	public ReportesCobranzaSqlFilter(short idCartera,short  idEmpresa,short idCobrador,String idCobranza){
		 this.idCartera=idCartera;
		 this.idEmpresa=idEmpresa;
		 this.idCobrador=idCobrador;
		 this.idCobranza=idCobranza;
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
			query.addEntity(SqlDatos.class);
	}
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}
	@Override
	protected void addOptionalParameters(Query query) {
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {


		 
		stringSqlQuery.append("	SELECT  CARTERA.numero_contrato                             Contrato    ");
		stringSqlQuery.append("	,CARTERA.id_oper       ");
		stringSqlQuery.append("	,CARTERA.Titular        ");
		stringSqlQuery.append("	,CARTERA.numero_recibo                                       Recibo       ");
		stringSqlQuery.append("	,CARTERA.fch_exigible                                        Fecha_Vencimiento       ");
		
		stringSqlQuery.append("	,CARTERA.mensualidad - NVL(COBRADO.cob_vgte, 0)              Importe       ");
		stringSqlQuery.append("	,NVL(COBRADO.cob_vcdo, 0)                                    Cobrado       ");
		stringSqlQuery.append("	,NVL(PENALIZA.pena_importe,0)                                DeMoras       ");
		stringSqlQuery.append("	,PENALIZA.pena_fecha                                         Fch_Cob_Mora       ");
		stringSqlQuery.append("	,CARTERA.mensualidad -     ");
		stringSqlQuery.append("	NVL(COBRADO.cob_vgte,0 ) - NVL(COBRADO.cob_vcdo, 0)         Diferencia      ");
		stringSqlQuery.append("	,COBRADO.fch_cobro                                           Fecha_Ult_Cob       ");
		stringSqlQuery.append("	,EMPRESAS.nombre                                             Empresa_Cobran    ");
		stringSqlQuery.append("	,COBRADOR.usuario                                            Cobrador       ");
		stringSqlQuery.append("	,CARTERA.calle                                               Calle       ");
		stringSqlQuery.append("	,CARTERA.colonia                                             Colonia      ");
		stringSqlQuery.append("	,CARTERA.cp                                                  CP       ");
		stringSqlQuery.append("	,CARTERA.poblacion                                           Poblacion       ");
		stringSqlQuery.append("	,CARTERA.estado                                              Estado      ");
		stringSqlQuery.append("	,TELEFONO.tel_1                                              Telefon       ");
		stringSqlQuery.append("	,TELEFONO.tel_2                                              Telefono       ");
		stringSqlQuery.append("	,CARTERA.anio                                                ANIO       ");
		stringSqlQuery.append("	,CARTERA.marca                                               Marca       ");
		stringSqlQuery.append("	,CARTERA.modelo                                              Modelo       ");
		stringSqlQuery.append("	,CARTERA.id_cartera    ");
		stringSqlQuery.append("	,EMPRESAS.id_empresa_cartera    ");
		stringSqlQuery.append("	,EMPRESAS.id_cobrador    ");
		stringSqlQuery.append("	,CARTERA.nombre_propietario ");
		stringSqlQuery.append("	,ofi.nombre                                                  oficina ");
		stringSqlQuery.append("	,null id_banco                                                    ");
		stringSqlQuery.append("	,null id_tipo_cobro                                               ");
		
		
		stringSqlQuery.append("	FROM (SELECT  op.numero_contrato    ");
		stringSqlQuery.append("	,dc.id_oper       ");
		stringSqlQuery.append("	,amo.numero_recibo    ");
		stringSqlQuery.append("	,dc.id_cobranza       ");
		stringSqlQuery.append("	,(amo.fecha_fin + 1)                                                 fch_Exigible       ");
		stringSqlQuery.append("	,NVL(amo.amortizacion + amo.extra + amo.interes + amo.iva, 0)        mensualidad       ");
		stringSqlQuery.append("	,NVL(amo.extra, 0)                                                   extra       ");
		stringSqlQuery.append("	,dc.fecha_vencimiento       ");
		stringSqlQuery.append("	,ctp.nombre  || ' ' || ctp.paterno    || ' ' || ctp.materno          titular       ");
		stringSqlQuery.append("	,dom.calle   || ' ' || dom.numero_ext || ' INT ' || dom.numero_int   Calle    ");

		stringSqlQuery.append("	,CASE WHEN cp.asenta IS NOT NULL       ");
		stringSqlQuery.append("	THEN cp.asenta        ");
		stringSqlQuery.append("	ELSE dom.colonia       ");
		stringSqlQuery.append("	END colonia       ");
		
		stringSqlQuery.append("	,dom.cp       ");
		stringSqlQuery.append("	,ciu.descripcion                                                     Poblacion      ");
		stringSqlQuery.append("	,edo.descripcion                                                     Estado       ");
		stringSqlQuery.append("	,vei.anio       ");
		stringSqlQuery.append("	,mar.descripcion                                                     Marca       ");
		stringSqlQuery.append("	,mod.descripcion                                                     Modelo    ");
		stringSqlQuery.append("	,dc.id_cartera ");
		stringSqlQuery.append("	,propca.id_propietario ");
		stringSqlQuery.append("	,propca.descripcion                                                   nombre_propietario   ");
		stringSqlQuery.append("	,op.id_pros_oper    ");
		
		stringSqlQuery.append("	FROM      detalle_cartera              dc       ");
		stringSqlQuery.append("	INNER JOIN fmatf_t_historico_cartera    hc    ON  dc.id_cobranza             =  hc.id_cobranza          ");
		stringSqlQuery.append("	AND  hc.id_cobranza             =  "+idCobranza+"        ");
		
		stringSqlQuery.append("	INNER JOIN amortizaciones               amo   ON  dc.id_oper                 =  amo.id_oper             ");
		stringSqlQuery.append("	AND  TO_CHAR((amo.fecha_fin + 1), 'YYYYMM') >= TO_CHAR(dc.fecha_vencimiento, 'YYYYMM')       ");
		stringSqlQuery.append("	AND  TO_CHAR((amo.fecha_fin + 1), 'YYYYMM')  <  TO_CHAR(hc.fecha_salida,     'YYYYMM')    ");
		stringSqlQuery.append("	AND  TO_CHAR((amo.fecha_fin + 1),  'DD'   )  = '01'       ");
		stringSqlQuery.append("	INNER JOIN operaciones                  op    ON  dc.id_oper                 =  op.id_oper    ");
		stringSqlQuery.append("	inner join fmatf_t_cat_propietario propca     ON  op.id_propietario = propca.id_propietario   ");
		stringSqlQuery.append("	INNER JOIN vw_clientes_prospecto        ctp   ON  op.id_pros_oper            =  ctp.id_pros_oper       ");
		stringSqlQuery.append("	INNER JOIN vw_prospectos_domicilio      pdom  ON  op.id_pros_oper            =  pdom.id_pros_oper       ");
		stringSqlQuery.append("	INNER JOIN domicilios                   dom   ON  pdom.id_domicilio          =  dom.id_domicilio       ");
		stringSqlQuery.append("	LEFT JOIN cp                           cp  ON    cp.id_cp         =  fmatf_f_es_numerico(dom.colonia)  ");
		stringSqlQuery.append("	INNER JOIN cat_ciudades                 ciu   ON  dom.cve_ciudad             =  ciu.cve_ciudad       ");
		stringSqlQuery.append("	INNER JOIN cat_estados                  edo   ON  dom.cve_estado             =  edo.cve_estado    ");
		stringSqlQuery.append("	INNER JOIN vw_pros_vehiculo_cotizacion  vwv   ON  op.id_pros_oper            =  vwv.id_pros_oper       ");
		stringSqlQuery.append("	INNER JOIN vehiculos                    vei   ON  vwv.id_vehiculo            =  vei.id_vehiculo       ");
		stringSqlQuery.append("	INNER JOIN cat_modelos                  mod   ON  vei.cve_modelo             =  mod.cve_modelo      ");
		stringSqlQuery.append("	AND  vei.cve_marca              =  mod.cve_marca       ");
		stringSqlQuery.append("	AND  vei.anio                   =  mod.anio       ");
		stringSqlQuery.append("	AND  vei.cve_ramo               =  mod.cve_ramo   and   dc.id_cartera <> 34  ");
		stringSqlQuery.append("	INNER JOIN cat_marcas                   mar   ON  mod.cve_marca              =  mar.cve_marca)    CARTERA       ");
		
		stringSqlQuery.append("	LEFT JOIN (SELECT  rdc.id_oper       ");
		stringSqlQuery.append("	,id_cobranza       ");
		stringSqlQuery.append("	,eca.nombre    ");
		stringSqlQuery.append("	,rdc.id_empresa_cartera    ");
		stringSqlQuery.append("	,rdc.id_cobrador    ");
		stringSqlQuery.append("	FROM      rel_detalle_cartera  rdc        ");
		stringSqlQuery.append("	INNER JOIN empresas_cartera     eca  ON  rdc.id_empresa_cartera = eca.id_empresa_cartera)  EMPRESAS  ON  CARTERA.id_oper     =  EMPRESAS.id_oper       ");
		stringSqlQuery.append("	AND  CARTERA.id_cobranza = EMPRESAS.id_cobranza       ");
		
		stringSqlQuery.append("	LEFT JOIN (SELECT  rdc.id_oper       ");
		stringSqlQuery.append("	,rdc.id_cobranza    ");
		stringSqlQuery.append("	,cus.usuario       ");
		stringSqlQuery.append("	FROM      rel_detalle_cartera      rdc       ");
		stringSqlQuery.append("	INNER JOIN cobradores               cbr  ON  rdc.id_cobrador  = cbr.id_cobrador       ");
		stringSqlQuery.append("	INNER JOIN cat_usuarios             cus  ON  cbr.id_usuario   = cus.id_usuario)            COBRADOR ON CARTERA.id_oper     = COBRADOR.id_oper       ");
		stringSqlQuery.append("	AND CARTERA.id_cobranza = COBRADOR.id_cobranza       ");
		
		
		stringSqlQuery.append("	LEFT JOIN (SELECT ope.id_oper       ");
		stringSqlQuery.append("	,MIN(telefono)  Tel_1    ");
		stringSqlQuery.append("	,MAX(telefono)  Tel_2    ");
		stringSqlQuery.append("	FROM      operaciones               ope       ");
		stringSqlQuery.append("	INNER JOIN prospecto_operaciones     pro   ON  ope.id_pros_oper   =  pro.id_pros_oper       ");
		stringSqlQuery.append("	INNER JOIN vw_prospectos_telefono    prt   ON   pro.id_pros_oper  =  prt.id_pros_oper    ");
		stringSqlQuery.append("	INNER JOIN telefonos                 tlf   ON   prt.id_telefono   =  tlf.id_telefono       ");
		stringSqlQuery.append("	GROUP BY  ope.id_oper)                                                                      TELEFONO  ON CARTERA.id_oper     = TELEFONO.id_oper      ");
		
		stringSqlQuery.append("	LEFT JOIN (SELECT dca.id_oper       ");
		stringSqlQuery.append("	,cam.numero_recibo ,max(dco.id_det_cobro)as id_det_cobro       ");
		stringSqlQuery.append("	,MAX(CASE WHEN TO_CHAR(cob.fecha_cobro, 'YYYYMMDD') >= TO_CHAR(hca.fecha_entrada, 'YYYYMMDD') AND TO_CHAR(cob.fecha_cobro, 'YYYYMMDD') < TO_CHAR(hca.fecha_salida, 'YYYYMMDD')       ");
		stringSqlQuery.append("	THEN cob.fecha_cobro       ");
		stringSqlQuery.append("	ELSE NULL       ");
		stringSqlQuery.append("	END)                                        fch_cobro       ");
		stringSqlQuery.append("	,SUM(CASE WHEN TO_CHAR(cob.fecha_cobro, 'YYYYMMDD') < TO_CHAR(hca.fecha_entrada, 'YYYYMMDD')        ");
		stringSqlQuery.append("	THEN NVL(cam.amortizacion + cam.interes + cam.iva, 0)     ");
		stringSqlQuery.append("	ELSE 0                           ");
		stringSqlQuery.append("	END)                                        cob_vgte       ");
		stringSqlQuery.append("	,SUM(CASE WHEN TO_CHAR(cob.fecha_cobro,'YYYYMMDD') >= TO_CHAR(hca.fecha_entrada,'YYYYMMDD')       ");
		stringSqlQuery.append("	THEN NVL(cam.amortizacion + cam.interes + cam.iva, 0)       ");
		stringSqlQuery.append("	ELSE 0       ");
		stringSqlQuery.append("	END)                                            cob_vcdo       ");
		stringSqlQuery.append("	FROM      detalle_cartera            dca     ");
		stringSqlQuery.append("	INNER JOIN fmatf_t_historico_cartera  hca  ON  dca.id_cobranza   = hca.id_cobranza       ");
		stringSqlQuery.append("	AND  hca.id_cobranza   = "+idCobranza+"    ");
		
		stringSqlQuery.append("	INNER JOIN amortizaciones             amo  ON  dca.id_oper       = amo.id_oper         ");
		stringSqlQuery.append("	AND  TO_CHAR((amo.fecha_fin + 1), 'YYYYMM') >= TO_CHAR(dca.fecha_vencimiento, 'YYYYMM')       ");
		stringSqlQuery.append("	AND  TO_CHAR((amo.fecha_fin + 1), 'YYYYMM')  < TO_CHAR(hca.fecha_salida,      'YYYYMM')       ");
		stringSqlQuery.append("	INNER JOIN cobros_amortizacion        cam  ON  amo.id_oper       = cam.id_oper         ");
		stringSqlQuery.append("	AND  amo.numero_recibo = cam.numero_recibo       ");
		stringSqlQuery.append("	INNER JOIN det_cobros                 dco  ON  cam.id_det_cobro  = dco.id_det_cobro    ");
		stringSqlQuery.append("	INNER JOIN cobros                     cob  ON  dco.id_cobro      = cob.id_cobro       ");
		stringSqlQuery.append("	AND  TO_CHAR(cob.fecha_cobro, 'YYYYMMDD')    < TO_CHAR(hca.fecha_salida, 'YYYYMMDD')       ");
		stringSqlQuery.append("	GROUP BY  dca.id_oper       ");
		stringSqlQuery.append("	,cam.numero_recibo)  COBRADO  ON  CARTERA.id_oper       = COBRADO.id_oper       ");
		stringSqlQuery.append("	AND  CARTERA.numero_recibo = COBRADO.numero_recibo                                                                  ");
		/*
		stringSqlQuery.append("INNER JOIN ( ");
		stringSqlQuery.append("select ");
		stringSqlQuery.append("det.id_det_cobro ");
		stringSqlQuery.append(",MAX(cobr2.id_banco) id_banco ");
		stringSqlQuery.append(",MAX(cobr2.id_tipo_cobro) id_tipo_cobro ");
		stringSqlQuery.append("from operaciones o ");
		stringSqlQuery.append("inner join cobros_amortizacion cobr1 on o.id_oper =cobr1.id_oper ");
		stringSqlQuery.append("inner join det_cobros det on cobr1.id_det_cobro = det.id_det_cobro ");
		stringSqlQuery.append("inner join cobros cobr2 on det.id_cobro = cobr2.id_cobro group by det.id_det_cobro ");
		stringSqlQuery.append(")PUENTE_COBRO on COBRADO.id_det_cobro = PUENTE_COBRO.id_det_cobro ");
		*/
		stringSqlQuery.append("	LEFT JOIN (    ");
		
		stringSqlQuery.append("	select PENA.id_oper, PENA.aux_1 numero_recibo, SUM(cpen.importe+cpen.iva) pena_importe, MAX(cbr.fecha_cobro) pena_fecha   ");
		stringSqlQuery.append("	FROM      detalle_cartera             dca        ");
		stringSqlQuery.append("	INNER JOIN fmatf_t_historico_cartera  hca  ON  dca.id_cobranza     = hca.id_cobranza   AND  hca.id_cobranza     = "+idCobranza+"  and dca.id_cartera <> 34  ");
		stringSqlQuery.append("	INNER JOIN amortizaciones             amo  ON  dca.id_oper         = amo.id_oper  AND  TO_CHAR((amo.fecha_fin + 1), 'YYYYMM') >= TO_CHAR(dca.fecha_vencimiento, 'YYYYMM') AND  TO_CHAR((amo.fecha_fin + 1), 'YYYYMM')  < TO_CHAR(hca.fecha_salida,'YYYYMM')   ");
		stringSqlQuery.append("	inner join   ");
		stringSqlQuery.append("	(    ");
		stringSqlQuery.append("	select pe.id_penalizacion    ");
		stringSqlQuery.append("	,pe.id_oper    ");
		stringSqlQuery.append("	,pe.aux_1    ");
		stringSqlQuery.append("	,SUM(pe.importe + pe.iva) pena_importe     ");
		stringSqlQuery.append("	from penalizaciones pe    ");
		stringSqlQuery.append("	group by pe.id_penalizacion,pe.id_oper,pe.aux_1    ");
		stringSqlQuery.append("	)PENA  on amo.id_oper = PENA.id_oper and amo.numero_recibo = PENA.aux_1    ");
		stringSqlQuery.append("	INNER JOIN cobros_penalizacion        cpen ON  PENA.id_penalizacion = cpen.id_penalizacion          ");
		stringSqlQuery.append("	INNER JOIN det_cobros                 dco  ON  cpen.id_det_cobro    = dco.id_det_cobro          ");
		stringSqlQuery.append("	INNER JOIN cobros                     cbr  ON  dco.id_cobro        = cbr.id_cobro AND  TO_CHAR(cbr.fecha_cobro, 'YYYYMMDD') >= TO_CHAR( hca.fecha_entrada, 'YYYYMMDD') AND  TO_CHAR(cbr.fecha_cobro, 'YYYYMMDD')  < TO_CHAR(hca.fecha_salida,    'YYYYMMDD')     ");
		stringSqlQuery.append("	GROUP BY PENA.id_oper, PENA.aux_1       ");
		 
		stringSqlQuery.append("	) PENALIZA  ON CARTERA.id_oper       = PENALIZA.id_oper       ");
		stringSqlQuery.append("	AND CARTERA.numero_recibo = PENALIZA.numero_recibo       ");
		
		stringSqlQuery.append(" inner join prospecto_operaciones po on CARTERA.id_pros_oper = po.id_pros_oper ");
		stringSqlQuery.append(" left outer join Datos_Per_Niveles dpnPre on po.id_datos_per_nivel =  dpnPre.id_datos_per_nivel  ");
		stringSqlQuery.append(" left outer join cat_status_operacion csp on po.cve_status = csp.cve_status  ");
		stringSqlQuery.append(" left outer join  ");
		stringSqlQuery.append(" ( ");
		stringSqlQuery.append(" select dp.id_datos_per_nivel, dp.id_nivel_1, dp.nombre  ");
		stringSqlQuery.append(" from Datos_Per_Niveles dp  ");
		stringSqlQuery.append(" where dp.id_nivel_2 is null and dp.id_nivel_3 is null and dp.id_nivel_4 is null and dp.id_nivel_5 is null  ");
		stringSqlQuery.append(" ) ofi on ofi.id_nivel_1 = dpnPre.id_nivel_1  ");
		stringSqlQuery.append(" left outer join asigna_sol_prescriptor asp on po.id_pros_oper = asp.id_pros_oper ");
		
		
		stringSqlQuery.append("	WHERE CARTERA.mensualidad - NVL(COBRADO.cob_vgte, 0) > 0  ");   
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		if(idCartera!=0){
			stringSqlQuery.append(" and CARTERA.id_cartera = " +idCartera);
			if(idEmpresa!=0){
				stringSqlQuery.append(" and  EMPRESAS.id_empresa_cartera = "+idEmpresa);
				if(idCobrador!=0){
					stringSqlQuery.append(" and EMPRESAS.id_cobrador= "+idCobrador);
				}
			}
		}
		
		stringSqlQuery.append("		ORDER BY  CARTERA.numero_contrato ");
		stringSqlQuery.append("		        ,CARTERA.id_oper ");  
		stringSqlQuery.append("		        ,CARTERA.numero_recibo "); 

	}
	

	public short getIdCartera() {
		return idCartera;
	}

	public void setIdCartera(short idCartera) {
		this.idCartera = idCartera;
	}

	public short getIdEmpresa() {
		return idEmpresa;
	}

	public void setIdEmpresa(short idEmpresa) {
		this.idEmpresa = idEmpresa;
	}

	public short getIdCobrador() {
		return idCobrador;
	}

	public void setIdCobrador(short idCobrador) {
		this.idCobrador = idCobrador;
	}

	public boolean isDatos() {
		return datos;
	}

	public void setDatos(boolean datos) {
		this.datos = datos;
	}
	public String getIdCobranza() {
		return idCobranza;
	}

	public void setIdCobranza(String idCobranza) {
		this.idCobranza = idCobranza;
	}

	public String getFechaAnioMes() {
		return fechaAnioMes;
	}

	public void setFechaAnioMes(String fechaAnioMes) {
		this.fechaAnioMes = fechaAnioMes;
	}
	
	

}