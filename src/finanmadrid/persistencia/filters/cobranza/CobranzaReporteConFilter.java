package finanmadrid.persistencia.filters.cobranza;

import java.util.Date;

import org.hibernate.SQLQuery;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.persistencia.ext.sqlQuery.SourceSqlParameters;
import finanmadrid.persistencia.filters.ParamFilter;
import finanmadrid.persistencia.pojo.SqlCobranzaResumeData;
import finanmadrid.persistencia.pojo.SqlConcentrado;

public class CobranzaReporteConFilter extends ParamFilter{
	private Date fechaCartera;
	private short idCartera;	
	private short idEmpresa;
	private short idCobrador;
	private boolean datos=false;
	private String periodo;
	
	
	public CobranzaReporteConFilter(Date fechaCartera){
		 this.fechaCartera=fechaCartera;
	}
	
	public CobranzaReporteConFilter(Date fechaCartera,short idCartera){
		 this.fechaCartera=fechaCartera;
		 this.idCartera=idCartera;
	}
	public CobranzaReporteConFilter(Date fechaCartera,short idCartera,short  idEmpresa){
		 this.fechaCartera=fechaCartera;
		 this.idCartera=idCartera;
		 this.idEmpresa=idEmpresa;		 
	}
	
	public CobranzaReporteConFilter(Date fechaCartera,short idCartera,short  idEmpresa,short idCobrador){
		 this.fechaCartera=fechaCartera;
		 this.idCartera=idCartera;
		 this.idEmpresa=idEmpresa;
		 this.idCobrador=idCobrador;
	}
	
	
	
	public CobranzaReporteConFilter(Date fechaCartera,String periodo){
		 this.fechaCartera=fechaCartera;
		 this.periodo=periodo;
	}
	
	public CobranzaReporteConFilter(Date fechaCartera,short idCartera,String periodo){
		 this.fechaCartera=fechaCartera;
		 this.periodo=periodo;
		 this.idCartera=idCartera;
	}
	public CobranzaReporteConFilter(Date fechaCartera,short idCartera,short  idEmpresa,String periodo){
		 this.fechaCartera=fechaCartera;
		 this.idCartera=idCartera;
		 this.idEmpresa=idEmpresa;		 
		 this.periodo=periodo;
	}
	
	public CobranzaReporteConFilter(Date fechaCartera,short idCartera,short  idEmpresa,short idCobrador,String periodo){
		 this.fechaCartera=fechaCartera;
		 this.idCartera=idCartera;
		 this.idEmpresa=idEmpresa;
		 this.idCobrador=idCobrador;
		 this.periodo=periodo;
	}
	
	
	@Override
	protected void addEntidad(SQLQuery query) {
		if(datos){
			query.addEntity(SqlCobranzaResumeData.class);
		}else{
			query.addEntity(SqlConcentrado.class);
		}
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		String temp=new String();
		if(datos){
				temp=SourceSqlParameters.cobrosRDAO.getMessage("cobranzaResumeFromData");
				 temp+=SourceSqlParameters.cobrosRDAO.getMessage("cobranzaResume");
					temp=temp.replaceAll(":tamortiza", "to_date('" +Parser.shDate(fechaCartera)+"','dd/mm/rrrr') ");
					temp=temp.replaceAll(":tpena", "to_date('" +Parser.shDate(fechaCartera)+"','dd/mm/rrrr')");		
					stringSqlQuery.append(temp);

		}
		else{
 			
			stringSqlQuery.append("	SELECT  CARTERA.numero_contrato                              NUMERO_CONTRATO   ");
			stringSqlQuery.append("	,CARTERA.Titular       ");
			stringSqlQuery.append("	,MAX(CARTERA.fch_exigible)                                   Fecha_Vencimiento      ");
			stringSqlQuery.append("	,SUM(CARTERA.mensualidad - NVL(COBRADO.cob_vgte, 0))         Importe      ");
			stringSqlQuery.append("	,SUM(NVL(COBRADO.cob_vcdo, 0))                               Cobrado      ");
			stringSqlQuery.append("	,SUM(NVL(PENALIZA.pena_importe,0))                           DeMoras      ");
			stringSqlQuery.append("	,MAX(PENALIZA.pena_fecha)                                    Fch_Cob_Mora      ");
			stringSqlQuery.append("	,SUM(CARTERA.mensualidad -    ");
			stringSqlQuery.append("	NVL(COBRADO.cob_vgte,0) - NVL(COBRADO.cob_vcdo, 0))          Diferencia     ");
			stringSqlQuery.append("	,MAX(COBRADO.fch_cobro)                                      Fecha_Gestion      ");
			stringSqlQuery.append("	,EMPRESAS.nombre                                             Empresa_Cobranza   ");
			stringSqlQuery.append("	,COBRADOR.usuario                                            Cobrador   ");
			stringSqlQuery.append("	,CARTERA.ID_CARTERA    ");
			stringSqlQuery.append("	,EMPRESAS.ID_EMPRESA_CARTERA   ");
			stringSqlQuery.append("	,EMPRESAS.ID_COBRADOR   ");
			stringSqlQuery.append("	,CARTERA.nombre_propietario  ");
			
			stringSqlQuery.append("	FROM  ");
			stringSqlQuery.append("	( ");
			stringSqlQuery.append("	SELECT  op.numero_contrato   ");
			stringSqlQuery.append("	,dc.id_oper      ");
			stringSqlQuery.append("	,amo.numero_recibo   ");
			stringSqlQuery.append("	,dc.id_cobranza      ");
			stringSqlQuery.append("	,(amo.fecha_fin + 1)                                                 fch_Exigible      ");
			stringSqlQuery.append("	,NVL(amo.amortizacion + amo.extra + amo.interes + amo.iva, 0)        mensualidad      ");
			stringSqlQuery.append("	,dc.fecha_vencimiento      ");
			stringSqlQuery.append("	,ctp.nombre  || ' ' || ctp.paterno    || ' ' || ctp.materno          titular   ");
			stringSqlQuery.append("	,dc.ID_CARTERA   ");
			stringSqlQuery.append("	,propca.id_propietario ");
			stringSqlQuery.append("	,propca.descripcion    nombre_propietario    ");
			stringSqlQuery.append("	FROM      detalle_cartera              dc      ");
			stringSqlQuery.append("	INNER JOIN fmatf_t_historico_cartera    hc    ON  dc.id_cobranza             =  hc.id_cobranza         ");
			stringSqlQuery.append("	AND  hc.id_cobranza             =  "+periodo+"   ");
			stringSqlQuery.append("	INNER JOIN amortizaciones               amo   ON  dc.id_oper                 =  amo.id_oper            ");
			stringSqlQuery.append("	AND  TO_CHAR((amo.fecha_fin + 1), 'YYYYMM') >= TO_CHAR(dc.fecha_vencimiento, 'YYYYMM')      ");
			stringSqlQuery.append("	AND  TO_CHAR((amo.fecha_fin + 1), 'YYYYMM')  <  TO_CHAR(hc.fecha_salida,     'YYYYMM')   ");
			stringSqlQuery.append("	AND  TO_CHAR((amo.fecha_fin + 1),  'DD'   )  = '01'      ");
			stringSqlQuery.append("	INNER JOIN operaciones                  op    ON  dc.id_oper                 =  op.id_oper   ");
			stringSqlQuery.append("	inner join fmatf_t_cat_propietario propca     ON  op.id_propietario = propca.id_propietario   ");
			stringSqlQuery.append("	INNER JOIN vw_clientes_prospecto        ctp   ON  op.id_pros_oper            =  ctp.id_pros_oper      ");
			stringSqlQuery.append("	INNER JOIN vw_pros_vehiculo_cotizacion  vwv   ON  op.id_pros_oper            =  vwv.id_pros_oper      ");
			stringSqlQuery.append("	INNER JOIN vehiculos                    vei   ON  vwv.id_vehiculo            =  vei.id_vehiculo      ");
			stringSqlQuery.append("	INNER JOIN cat_modelos                  mod   ON  vei.cve_modelo             =  mod.cve_modelo     ");
			stringSqlQuery.append("	AND  vei.cve_marca              =  mod.cve_marca      ");
			stringSqlQuery.append("	AND  vei.anio                   =  mod.anio      ");
			stringSqlQuery.append("	AND  vei.cve_ramo               =  mod.cve_ramo      ");
			stringSqlQuery.append("	INNER JOIN cat_marcas                   mar   ON  mod.cve_marca              =  mar.cve_marca ");
			stringSqlQuery.append("	)  CARTERA      ");
			stringSqlQuery.append("	LEFT JOIN (SELECT  rdc.id_oper      ");
			stringSqlQuery.append("	,id_cobranza      ");
			stringSqlQuery.append("	,eca.nombre   ");
			stringSqlQuery.append("	,rdc.ID_EMPRESA_CARTERA   ");
			stringSqlQuery.append("	,rdc.ID_COBRADOR   ");
			stringSqlQuery.append("	FROM      rel_detalle_cartera  rdc       ");
			stringSqlQuery.append("	INNER JOIN empresas_cartera     eca  ON  rdc.id_empresa_cartera = eca.id_empresa_cartera)  EMPRESAS  ON  CARTERA.id_oper     =  EMPRESAS.id_oper      ");
			stringSqlQuery.append("	AND  CARTERA.id_cobranza = EMPRESAS.id_cobranza      ");
			stringSqlQuery.append("	LEFT JOIN (SELECT  rdc.id_oper      ");
			stringSqlQuery.append("	,rdc.id_cobranza   ");
			stringSqlQuery.append("	,cus.usuario      ");
			stringSqlQuery.append("	FROM      rel_detalle_cartera      rdc      ");
			stringSqlQuery.append("	INNER JOIN cobradores               cbr  ON  rdc.id_cobrador  = cbr.id_cobrador      ");
			stringSqlQuery.append("	INNER JOIN cat_usuarios             cus  ON  cbr.id_usuario   = cus.id_usuario)            COBRADOR ON CARTERA.id_oper     = COBRADOR.id_oper      ");
			stringSqlQuery.append("	AND CARTERA.id_cobranza = COBRADOR.id_cobranza      ");
			stringSqlQuery.append("	LEFT JOIN (SELECT dca.id_oper      ");
			stringSqlQuery.append("	,cam.numero_recibo      ");
			stringSqlQuery.append("	,MAX(CASE WHEN TO_CHAR(cob.fecha_cobro, 'YYYYMMDD') >= TO_CHAR(hca.fecha_entrada, 'YYYYMMDD') AND TO_CHAR(cob.fecha_cobro, 'YYYYMMDD') < TO_CHAR(hca.fecha_salida, 'YYYYMMDD')      ");
			stringSqlQuery.append("	THEN cob.fecha_cobro      ");
			stringSqlQuery.append("	ELSE NULL      ");
			stringSqlQuery.append("	END)                                        fch_cobro      ");
			stringSqlQuery.append("	,SUM(CASE WHEN TO_CHAR(cob.fecha_cobro, 'YYYYMMDD') < TO_CHAR(hca.fecha_entrada, 'YYYYMMDD')       ");
			stringSqlQuery.append("	THEN NVL(cam.amortizacion + cam.interes + cam.iva, 0)    ");
			stringSqlQuery.append("	ELSE 0                          ");
			stringSqlQuery.append("	END)                                        cob_vgte      ");
			stringSqlQuery.append("	,SUM(CASE WHEN TO_CHAR(cob.fecha_cobro,'YYYYMMDD') >= TO_CHAR(hca.fecha_entrada,'YYYYMMDD')      ");
			stringSqlQuery.append("	THEN NVL(cam.amortizacion + cam.interes + cam.iva, 0)      ");
			stringSqlQuery.append("	ELSE 0      ");
			stringSqlQuery.append("	END)                                            cob_vcdo      ");
			stringSqlQuery.append("	FROM      detalle_cartera            dca    ");
			stringSqlQuery.append("	INNER JOIN fmatf_t_historico_cartera  hca  ON  dca.id_cobranza   = hca.id_cobranza      ");
			stringSqlQuery.append("	AND  hca.id_cobranza   = "+periodo+"   ");
			stringSqlQuery.append("	INNER JOIN amortizaciones             amo  ON  dca.id_oper       = amo.id_oper        ");
			stringSqlQuery.append("	AND  TO_CHAR((amo.fecha_fin + 1), 'YYYYMM') >= TO_CHAR(dca.fecha_vencimiento, 'YYYYMM')      ");
			stringSqlQuery.append("	AND  TO_CHAR((amo.fecha_fin + 1), 'YYYYMM')  < TO_CHAR(hca.fecha_salida,      'YYYYMM')      ");
			stringSqlQuery.append("	INNER JOIN cobros_amortizacion        cam  ON  amo.id_oper       = cam.id_oper        ");
			stringSqlQuery.append("	AND  amo.numero_recibo = cam.numero_recibo      ");
			stringSqlQuery.append("	INNER JOIN det_cobros                 dco  ON  cam.id_det_cobro  = dco.id_det_cobro   ");
			stringSqlQuery.append("	INNER JOIN cobros                     cob  ON  dco.id_cobro      = cob.id_cobro      ");
			stringSqlQuery.append("	AND  TO_CHAR(cob.fecha_cobro, 'YYYYMMDD')    < TO_CHAR(hca.fecha_salida, 'YYYYMMDD')      ");
			stringSqlQuery.append("	GROUP BY  dca.id_oper      ");
			stringSqlQuery.append("	,cam.numero_recibo)                                                                  COBRADO  ON  CARTERA.id_oper       = COBRADO.id_oper      ");
			stringSqlQuery.append("	AND  CARTERA.numero_recibo = COBRADO.numero_recibo   ");
			stringSqlQuery.append("	LEFT JOIN (    ");
			stringSqlQuery.append("	select PENA.id_oper, PENA.aux_1 numero_recibo, SUM(cpen.importe+cpen.iva) pena_importe, MAX(cbr.fecha_cobro) pena_fecha  ");
			stringSqlQuery.append("	FROM      detalle_cartera             dca       ");
			stringSqlQuery.append("	INNER JOIN fmatf_t_historico_cartera  hca  ON  dca.id_cobranza     = hca.id_cobranza   AND  hca.id_cobranza     = "+periodo+"   ");
			stringSqlQuery.append("	INNER JOIN amortizaciones             amo  ON  dca.id_oper         = amo.id_oper  AND  TO_CHAR((amo.fecha_fin + 1), 'YYYYMM') >= TO_CHAR(dca.fecha_vencimiento, 'YYYYMM') AND  TO_CHAR((amo.fecha_fin + 1), 'YYYYMM')  < TO_CHAR(hca.fecha_salida,'YYYYMM')  ");
			stringSqlQuery.append("	inner join  ");
			stringSqlQuery.append("	(   ");
			stringSqlQuery.append("	select pe.id_penalizacion   ");
			stringSqlQuery.append("	,pe.id_oper   ");
			stringSqlQuery.append("	,pe.aux_1   ");
			stringSqlQuery.append("	,SUM(pe.importe + pe.iva) pena_importe    ");
			stringSqlQuery.append("	from penalizaciones pe   ");
			stringSqlQuery.append("	group by pe.id_penalizacion,pe.id_oper,pe.aux_1   ");
			stringSqlQuery.append("	)PENA  on amo.id_oper = PENA.id_oper and amo.numero_recibo = PENA.aux_1   ");
			stringSqlQuery.append("	INNER JOIN cobros_penalizacion        cpen ON  PENA.id_penalizacion = cpen.id_penalizacion         ");
			stringSqlQuery.append("	INNER JOIN det_cobros                 dco  ON  cpen.id_det_cobro    = dco.id_det_cobro         ");
			stringSqlQuery.append("	INNER JOIN cobros                     cbr  ON  dco.id_cobro        = cbr.id_cobro AND  TO_CHAR(cbr.fecha_cobro, 'YYYYMMDD') >= TO_CHAR( hca.fecha_entrada, 'YYYYMMDD') AND  TO_CHAR(cbr.fecha_cobro, 'YYYYMMDD')  < TO_CHAR(hca.fecha_salida,    'YYYYMMDD')    ");
			stringSqlQuery.append("	GROUP BY PENA.id_oper, PENA.aux_1      ");
			stringSqlQuery.append("	)    PENALIZA  ON CARTERA.id_oper       = PENALIZA.id_oper      ");
			stringSqlQuery.append("	AND CARTERA.numero_recibo = PENALIZA.numero_recibo      ");
			stringSqlQuery.append("	WHERE CARTERA.mensualidad - NVL(COBRADO.cob_vgte, 0) > 0   ");
			
    	}
		if(datos){
			temp+=" inner join (" + SourceSqlParameters.sqlCobranzaPagosRDAO.getMessage("datoOper") + " )ox on o.id_oper = ox.id_oper ";
		}
			
		
	}
	

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		if(datos){	
		if(idCartera!=0){
			stringSqlQuery.append(" where  dc.id_cartera = " +idCartera);
			if(idEmpresa!=0){
				stringSqlQuery.append(" and  rco.id_empresa_cartera = "+idEmpresa);
				if(idCobrador!=0){
					stringSqlQuery.append(" and rco.id_cobrador= "+idCobrador);
				}
			}
		}
	}else{
		if(idCartera!=0){
			stringSqlQuery.append(" and  CARTERA.id_cartera = " +idCartera);
			if(idEmpresa!=0){
				stringSqlQuery.append(" and  EMPRESAS.id_empresa_cartera = "+idEmpresa);
				if(idCobrador!=0){
					stringSqlQuery.append(" and EMPRESAS.id_cobrador= "+idCobrador);
				}
			}
		}
		stringSqlQuery.append("	GROUP BY  CARTERA.numero_contrato     ");
		stringSqlQuery.append("	,CARTERA.Titular     ");
		stringSqlQuery.append("	,EMPRESAS.nombre     ");
		stringSqlQuery.append("	,COBRADOR.usuario  ");
		stringSqlQuery.append("	,CARTERA.ID_CARTERA   ");
		stringSqlQuery.append("	,EMPRESAS.ID_EMPRESA_CARTERA  ");
		stringSqlQuery.append("	,EMPRESAS.ID_COBRADOR      ");
		stringSqlQuery.append("	,CARTERA.nombre_propietario  ");
		stringSqlQuery.append("	,CARTERA.id_propietario     ");
		stringSqlQuery.append("	ORDER BY  CARTERA.numero_contrato     ");
		
	}
	}
		
	public String getPeriodo() {
		return periodo;
	}

	public void setPeriodo(String periodo) {
		this.periodo = periodo;
	}

	public boolean isDatos() {
		return datos;
	}

	public void setDatos(boolean datos) {
		this.datos = datos;
	}


}
