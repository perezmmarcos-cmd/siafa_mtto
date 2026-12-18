package finanmadrid.persistencia.filters.cobranza;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlRptEmpreCarte3;

public class ReporteEmpresasCartera3SqlFilter extends SqlFilter {
	private String periodo;
	private Long   propietario;
	
	public ReporteEmpresasCartera3SqlFilter(String periodo, Long propietario) {
		this.periodo = periodo;
		this.propietario = propietario;
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlRptEmpreCarte3.class);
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

		stringSqlQuery.append("	SELECT  IMPORTE.id_cartera                                       		ID_CARTERA    ");
		stringSqlQuery.append("	,IMPORTE.cartera                                                 		Cartera       ");
		stringSqlQuery.append("	,nvl(IMPORTE.mensualidad,0) - nvl(IMPORTE.cobro_vgte,0)                 Importe       ");
		stringSqlQuery.append("	,nvl(IMPORTE.cobrado,0)                                                 Cobrado       ");
		stringSqlQuery.append("	,nvl(IMPORTE.demoras,0)                                                 DeMoras       ");
		stringSqlQuery.append("	,nvl(IMPORTE.mensualidad,0) - (nvl(IMPORTE.cobro_vgte,0) + nvl(IMPORTE.cobrado,0))    Diferencia       ");
		stringSqlQuery.append("	,nvl(IMPORTE.cobrado,0) / decode( (nvl(IMPORTE.mensualidad,0) - nvl(IMPORTE.cobro_vgte,0)),0,1,(nvl(IMPORTE.mensualidad,0) - nvl(IMPORTE.cobro_vgte,0)) )   PORCENTA_RECUPERADO       ");
		stringSqlQuery.append("	,IMPORTE.detalle                                                 Detalle    ");
		
		stringSqlQuery.append("	FROM  ");
		stringSqlQuery.append("	( ");
		
		stringSqlQuery.append("	SELECT  CARTERA.id_cartera       ");
		stringSqlQuery.append("	,CARTERA.descripcion                      cartera     ");
		stringSqlQuery.append("	,CARTERA.id_propietario ");
		stringSqlQuery.append("	,SUM(CASE CARTERA.impagados                   ");
		stringSqlQuery.append("	WHEN 1 THEN CARTERA.mensualidad       ");
		stringSqlQuery.append("	WHEN 2 THEN CARTERA.mensualidad       ");
		stringSqlQuery.append("	WHEN 3 THEN CARTERA.mensualidad       ");
		stringSqlQuery.append("	ELSE        CARTERA.mensualidad       ");
		stringSqlQuery.append("	END)                                 mensualidad       ");
		stringSqlQuery.append("	,SUM(CASE CARTERA.impagados       ");
		stringSqlQuery.append("	WHEN 1 THEN COBRADO.cob_vgte        ");
		stringSqlQuery.append("	WHEN 2 THEN COBRADO.cob_vgte        ");
		stringSqlQuery.append("	WHEN 3 THEN COBRADO.cob_vgte        ");
		stringSqlQuery.append("	ELSE        COBRADO.cob_vgte        ");
		stringSqlQuery.append("	END)                                     cobro_vgte       ");
		stringSqlQuery.append("	,SUM(CASE CARTERA.impagados       ");
		stringSqlQuery.append("	WHEN 1 THEN COBRADO.cob_vcdo       ");
		stringSqlQuery.append("	WHEN 2 THEN COBRADO.cob_vcdo       ");
		stringSqlQuery.append("	WHEN 3 THEN COBRADO.cob_vcdo       ");
		stringSqlQuery.append("	ELSE        COBRADO.cob_vcdo       ");
		stringSqlQuery.append("	END)                                 cobrado       ");
		stringSqlQuery.append("	,SUM(CASE CARTERA.impagados       ");
		stringSqlQuery.append("	WHEN 1 THEN PENALIZA.pena_importe       ");
		stringSqlQuery.append("	WHEN 2 THEN PENALIZA.pena_importe       ");
		stringSqlQuery.append("	WHEN 3 THEN PENALIZA.pena_importe       ");
		stringSqlQuery.append("	ELSE        PENALIZA.pena_importe       ");
		stringSqlQuery.append("	END)                                 demoras       ");
		stringSqlQuery.append("	,CASE CARTERA.impagados     ");
		stringSqlQuery.append("	WHEN  1 THEN '1   30 Días'       ");
		stringSqlQuery.append("	WHEN  2 THEN '2   60 Días'       ");
		stringSqlQuery.append("	WHEN  3 THEN '3   90 Días'       ");
		stringSqlQuery.append("	ELSE         '4   Mas de 90'                  ");
		stringSqlQuery.append("	END                                      detalle       ");
		
		stringSqlQuery.append("	FROM  ");
		stringSqlQuery.append("	( ");
		stringSqlQuery.append("	SELECT  car.id_cartera     ");
		stringSqlQuery.append("	,car.descripcion       ");
		stringSqlQuery.append("	,dca.id_oper       ");
		stringSqlQuery.append("	,amo.numero_recibo       ");
		stringSqlQuery.append("	,dca.impagados      ");
		stringSqlQuery.append("	,NVL(amo.amortizacion, 0) + NVL(amo.extra, 0) + NVL(amo.interes, 0) + NVL(amo.iva, 0)   mensualidad       ");
		stringSqlQuery.append("	,propca.id_propietario ");
		stringSqlQuery.append("	FROM      detalle_cartera              dca       ");
		stringSqlQuery.append("	INNER JOIN fmatf_t_historico_cartera    hca    ON  dca.id_cobranza          = hca.id_cobranza          ");
		stringSqlQuery.append("	AND  hca.id_cobranza          =  "+periodo+"    ");
		stringSqlQuery.append("	INNER JOIN cartera                      car    ON  dca.id_cartera           = car.id_cartera       ");
		stringSqlQuery.append("	AND  car.id_cartera          IN (2, 3, 4, 10)       ");
		stringSqlQuery.append("	INNER JOIN amortizaciones               amo    ON  dca.id_oper              =  amo.id_oper             ");
		stringSqlQuery.append("	AND  TO_CHAR((amo.fecha_fin + 1), 'YYYYMM') >= TO_CHAR(dca.fecha_vencimiento, 'YYYYMM')       ");
		stringSqlQuery.append("	AND  TO_CHAR((amo.fecha_fin + 1), 'YYYYMM')  <  TO_CHAR(hca.fecha_salida,     'YYYYMM')    ");
		stringSqlQuery.append("	AND  TO_CHAR((amo.fecha_fin + 1),  'DD'   )  = '01'       ");
		stringSqlQuery.append("	INNER JOIN operaciones                  ope    ON  dca.id_oper              =  ope.id_oper    ");
		stringSqlQuery.append("	inner join fmatf_t_cat_propietario propca on ope.id_propietario = propca.id_propietario   ");
		stringSqlQuery.append("	INNER JOIN vw_pros_vehiculo_cotizacion  vwv    ON  ope.id_pros_oper         =  vwv.id_pros_oper       ");
		stringSqlQuery.append("	inner join fmatf_t_cat_propietario prop on ope.id_propietario = prop.id_propietario   ");
		stringSqlQuery.append("	INNER JOIN vehiculos                    vei    ON  vwv.id_vehiculo          =  vei.id_vehiculo       ");
		stringSqlQuery.append("	INNER JOIN cat_modelos                  mod    ON  vei.cve_modelo           =  mod.cve_modelo      ");
		stringSqlQuery.append("	AND  vei.cve_marca            =  mod.cve_marca       ");
		stringSqlQuery.append("	AND  vei.anio                 =  mod.anio       ");
		stringSqlQuery.append("	AND  vei.cve_ramo             =  mod.cve_ramo       ");
		stringSqlQuery.append("	INNER JOIN cat_marcas                   mar    ON  mod.cve_marca            =  mar.cve_marca ");
		stringSqlQuery.append("	where prop.id_propietario = "+propietario+" ");
		stringSqlQuery.append("	) CARTERA       ");
		
		stringSqlQuery.append("	LEFT JOIN ( ");
		stringSqlQuery.append("	SELECT dca.id_oper       ");
		stringSqlQuery.append("	,cam.numero_recibo       ");
		stringSqlQuery.append("	,SUM(CASE WHEN TO_CHAR(cob.fecha_cobro, 'YYYYMMDD') < TO_CHAR(hca.fecha_entrada, 'YYYYMMDD')        ");
		stringSqlQuery.append("	THEN NVL(cam.amortizacion, 0) + NVL(cam.interes, 0) + NVL(cam.iva, 0)     ");
		stringSqlQuery.append("	ELSE 0                           ");
		stringSqlQuery.append("	END)                                        cob_vgte       ");
		stringSqlQuery.append("	,SUM(CASE WHEN TO_CHAR(cob.fecha_cobro,'YYYYMMDD') >= TO_CHAR(hca.fecha_entrada,'YYYYMMDD')       ");
		stringSqlQuery.append("	THEN NVL(cam.amortizacion, 0) + NVL(cam.interes, 0) + NVL(cam.iva, 0)       ");
		stringSqlQuery.append("	ELSE 0       ");
		stringSqlQuery.append("	END) cob_vcdo       ");
		stringSqlQuery.append("	FROM      detalle_cartera            dca     ");
		stringSqlQuery.append("	INNER JOIN fmatf_t_historico_cartera  hca  ON  dca.id_cobranza   = hca.id_cobranza       ");
		stringSqlQuery.append("	AND  hca.id_cobranza   = "+periodo+"    ");
		stringSqlQuery.append("	INNER JOIN amortizaciones             amo  ON  dca.id_oper       = amo.id_oper         ");
		stringSqlQuery.append("	AND  TO_CHAR((amo.fecha_fin + 1), 'YYYYMM') >= TO_CHAR(dca.fecha_vencimiento, 'YYYYMM')       ");
		stringSqlQuery.append("	AND  TO_CHAR((amo.fecha_fin + 1), 'YYYYMM')  < TO_CHAR(hca.fecha_salida,      'YYYYMM')       ");
		stringSqlQuery.append("	INNER JOIN cobros_amortizacion        cam  ON  amo.id_oper       = cam.id_oper         ");
		stringSqlQuery.append("	AND  amo.numero_recibo = cam.numero_recibo       ");
		stringSqlQuery.append("	INNER JOIN det_cobros                 dco  ON  cam.id_det_cobro  = dco.id_det_cobro    ");
		stringSqlQuery.append("	INNER JOIN cobros                     cob  ON  dco.id_cobro      = cob.id_cobro       ");
		stringSqlQuery.append("	AND  TO_CHAR(cob.fecha_cobro, 'YYYYMMDD')    < TO_CHAR(hca.fecha_salida, 'YYYYMMDD')       ");
		stringSqlQuery.append("	GROUP BY  dca.id_oper ,cam.numero_recibo ");
		stringSqlQuery.append("	)   COBRADO  ON  CARTERA.id_oper       = COBRADO.id_oper AND  CARTERA.numero_recibo = COBRADO.numero_recibo       ");
		
		stringSqlQuery.append("	LEFT JOIN (    ");
		stringSqlQuery.append("	select PENA.id_oper, PENA.aux_1 numero_recibo, SUM(cpen.importe+cpen.iva) pena_importe    ");
		stringSqlQuery.append("	FROM      detalle_cartera             dca         ");
		stringSqlQuery.append("	INNER JOIN fmatf_t_historico_cartera  hca  ON  dca.id_cobranza     = hca.id_cobranza   AND  hca.id_cobranza     = "+periodo+"      ");
		stringSqlQuery.append("	INNER JOIN amortizaciones             amo  ON  dca.id_oper         = amo.id_oper  AND  TO_CHAR((amo.fecha_fin + 1), 'YYYYMM') >= TO_CHAR(dca.fecha_vencimiento, 'YYYYMM') AND  TO_CHAR((amo.fecha_fin + 1), 'YYYYMM')  < TO_CHAR(hca.fecha_salida,'YYYYMM')    ");
		stringSqlQuery.append("	inner join    ");
		stringSqlQuery.append("	(    ");
		stringSqlQuery.append("	select pe.id_penalizacion    ");
		stringSqlQuery.append("	,pe.id_oper    ");
		stringSqlQuery.append("	,pe.aux_1    ");
		stringSqlQuery.append("	,SUM(pe.importe + pe.iva) pena_importe     ");
		stringSqlQuery.append("	from penalizaciones pe     ");
		stringSqlQuery.append("	group by pe.id_penalizacion,pe.id_oper,pe.aux_1    ");
		stringSqlQuery.append("	)PENA  on amo.id_oper = PENA.id_oper and amo.numero_recibo = PENA.aux_1    ");
		stringSqlQuery.append("	INNER JOIN cobros_penalizacion        cpen ON  PENA.id_penalizacion = cpen.id_penalizacion           ");
		stringSqlQuery.append("	INNER JOIN det_cobros                 dco  ON  cpen.id_det_cobro    = dco.id_det_cobro           ");
		stringSqlQuery.append("	INNER JOIN cobros                     cbr  ON  dco.id_cobro        = cbr.id_cobro AND  TO_CHAR(cbr.fecha_cobro, 'YYYYMMDD') >= TO_CHAR( hca.fecha_entrada, 'YYYYMMDD') AND  TO_CHAR(cbr.fecha_cobro, 'YYYYMMDD')  < TO_CHAR(hca.fecha_salida,    'YYYYMMDD')      ");
		stringSqlQuery.append("	GROUP BY PENA.id_oper, PENA.aux_1    ");
		
		stringSqlQuery.append("	) PENALIZA  ON CARTERA.id_oper       = PENALIZA.id_oper AND CARTERA.numero_recibo = PENALIZA.numero_recibo   ");
		stringSqlQuery.append("	GROUP BY  CARTERA.id_cartera,CARTERA.descripcion,CARTERA.id_propietario      ");
		stringSqlQuery.append("	,CASE CARTERA.impagados     ");
		stringSqlQuery.append("	WHEN  1 THEN '1   30 Días'       ");
		stringSqlQuery.append("	WHEN  2 THEN '2   60 Días'       ");
		stringSqlQuery.append("	WHEN  3 THEN '3   90 Días'       ");
		stringSqlQuery.append("	ELSE         '4   Mas de 90'       ");
		stringSqlQuery.append("	END ");

		stringSqlQuery.append("	)    IMPORTE       ");
		stringSqlQuery.append("	ORDER BY  IMPORTE.id_cartera    ,IMPORTE.cartera    ,IMPORTE.detalle , IMPORTE.id_propietario     ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
	}

	public String getPeriodo() {
		return periodo;
	}

	public void setPeriodo(String periodo) {
		this.periodo = periodo;
	}

	public Long getPropietario() {
		return propietario;
	}

	public void setPropietario(Long propietario) {
		this.propietario = propietario;
	}

}
