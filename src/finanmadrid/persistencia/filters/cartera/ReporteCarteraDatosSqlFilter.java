package finanmadrid.persistencia.filters.cartera;

import java.util.Date;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.constantes.SiafaConstantes.EstatusOperacionGrupos;
import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlCarteraDatos;

/**
 * 
 * @author RDIAZ  Ene/2014
 * @version 1.0   Clase filter que almacena el query que se va a ejecutar para 
 * 				  generar el reporte de Cartera de Datos.
 */

public class ReporteCarteraDatosSqlFilter extends SqlFilter {

	private Date fechaPeriodo;
	private Date fecAnteriorPeriodo;
	private Long idPropietario;
	private Long clasifEstatus;
	
	
	public ReporteCarteraDatosSqlFilter(Date fechaFinPeriodo, Date fecAntPeriodo ,Long idPropietario, Long clasifEstatus){
		super();
		this.fechaPeriodo = fechaFinPeriodo;
		this.fecAnteriorPeriodo = fecAntPeriodo;
		this.idPropietario = idPropietario;
		this.clasifEstatus = clasifEstatus;
	}		

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select op.id_oper													  		");
		stringSqlQuery.append(", f.descripcion                                          TIPO_CARTERA  		");
		stringSqlQuery.append(", case when vcp.tp = 1 then 'FISICAS' else 'MORALES' end TIPO_PERSONA  		");
		stringSqlQuery.append(", cpr.descripcion 										ENTIDAD 	  		"); // propietario
		stringSqlQuery.append(", to_number(op.numero_contrato) 						    NUMERO_CONTRATO		");
		stringSqlQuery.append(", OP.FECHA_FIRMA 										FCH_FIRMA	    	"); // Periodo contable
		stringSqlQuery.append(", OP.Fecha_Activacion 									FCH_ACTIVACION  	");
		stringSqlQuery.append(", add_months(fecIni.fecha_inicio, cot.PLAZO)				FCH_VENCIMIENTO  	"); // Fecha Vencimiento Contrato
		stringSqlQuery.append(", fecIni.fecha_fin										FCH_VENCIMIENTO_ACT	"); // Fecha Vencimiento Actual
		stringSqlQuery.append(", vcp.rfc 												C_RFC				"); // RFC
		stringSqlQuery.append(", vcp.nombre ||' '|| vcp.paterno||' '||vcp.materno       Titular				"); // Nombre cliente
		stringSqlQuery.append(", cso.descripcion            							estatus_contrato	");
		stringSqlQuery.append(", csc.descripcion 										estatus_cartera		");
		//TODO: Validar factor IVA
		stringSqlQuery.append(", CASE WHEN cot.cve_iva = 5 THEN 0.0 ELSE ci.valor END 			    Tasa_IVA  			");
		stringSqlQuery.append(", cot.plazo 												Plazo				");
		stringSqlQuery.append(", ts.tasa_anual 									    	Tasa_Anual    		"); // Tasa de Interes anual
		stringSqlQuery.append(", nvl(conta.com_aper_x_dev,0) 							com_aper_x_dev		"); // Comision_Apertura_x_Devengar   
        stringSqlQuery.append(", nvl(conta.iva_com_aper_x_dev,0 )  					    iva_com_aper_x_dev "); // IVA_Comision_Apertura_x_Devengar		
		stringSqlQuery.append(", nvl(conta.cap_vig_ex,0)   								cap_vig_ex         "); // Cap_Exigible
		stringSqlQuery.append(", nvl(conta.cap_vig_no_ex,0)  							cap_vig_no_ex 	   "); // Cap_NO_Exigible
		stringSqlQuery.append(", nvl(conta.cap_ven_ex,0)  								cap_ven_ex 		   "); // Cap_Vdo_Exigible	
		stringSqlQuery.append(", nvl(conta.cap_ven_no_ex,0)  							cap_ven_no_ex 	   "); // Cap_Vdo_NO_Exigible
		stringSqlQuery.append(", nvl(conta.int_vig_ex,0)  								int_vig_ex  	   "); // Int_Exigible
		stringSqlQuery.append(", nvl(conta.int_vig_no_ex,0)  							int_vig_no_ex 	   "); // Int_NO_Exigible
		stringSqlQuery.append(", nvl(conta.int_ven_ex,0)  							    int_ven_ex 		   "); // Int_Vdo_Exigible
		stringSqlQuery.append(", nvl(conta.int_ven_no_ex,0)  							int_ven_no_ex 	   "); // Int_Vdo_NO_Exigible
		stringSqlQuery.append(", nvl(conta.iva_vig_ex,0)  								iva_vig_ex 		   "); // IVA_Int_Exigible
		stringSqlQuery.append(", nvl(conta.iva_vig_no_ex,0)  							iva_vig_no_ex 	   "); // IVA_Int_NO_Exigible
		stringSqlQuery.append(", nvl(conta.iva_ven_ex,0)  								iva_ven_ex 		   ");	
		stringSqlQuery.append(", nvl(conta.iva_ven_no_ex,0)  							iva_ven_no_ex 	   ");
		stringSqlQuery.append(", nvl(conta.cuenta_orden,0)  							cuenta_orden 	   "); // Cuenta_Orden   
        stringSqlQuery.append(", nvl(conta.cuenta_orden2,0)  							cuenta_orden2 	   "); // Cuenta_Orden2   
        stringSqlQuery.append(", nvl(conta.prov_esp,0)  								prov_esp		   "); // Provision_Especifica   
        stringSqlQuery.append(", nvl(conta.fondo_prov,0)  							  	fondo_prov    	   "); // Fondo_de_Provision   
        stringSqlQuery.append(", ria.fecha_exigibilidad 								fch_ult_imp		   "); // Fch_Ult_Impagado  
        stringSqlQuery.append(", ria.meses_vencimiento 								    recibos_imp		   "); // Recibos_Impagados   
        stringSqlQuery.append(", ria.saldo_imp 										    saldo_imp		   "); // Saldo_Impagado   
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append("from operaciones op  																						");
		stringSqlQuery.append("left join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper ");
		stringSqlQuery.append("left join fmatf_t_cat_tipos_cartera f on op.id_tipo_cartera = f.id_tipo_cartera                              ");
		stringSqlQuery.append("left join cat_status_operacion cso on po.cve_status = cso.cve_status                                         ");
		stringSqlQuery.append("left join fmatf_t_cat_estatus_cartera csc on op.id_estatus_cartera = csc.id_estatus_cartera 					");
		stringSqlQuery.append("left join vw_pros_vehiculo_cotizacion  pvc ON op.id_pros_oper = pvc.id_pros_oper 							");
	    stringSqlQuery.append("left join cotizaciones cot ON pvc.id_cotizacion = cot.id_cotizacion  										");
	    stringSqlQuery.append("left join vw_tasas_operaciones ts ON  pvc.id_pros_oper = ts.id_pros_oper   									");
	    stringSqlQuery.append("left join cat_iva ci ON cot.cve_iva = ci.cve_iva   															");
		stringSqlQuery.append("left join vw_clientes_prospecto vcp on op.id_pros_oper = vcp.ID_PROS_OPER 									");
		stringSqlQuery.append("left join fmatf_t_cat_propietario cpr ON op.id_propietario = cpr.id_propietario								");
		stringSqlQuery.append("left join ( 																									");
		stringSqlQuery.append("         select c.id_oper 																					");
		stringSqlQuery.append("             , sum(nvl(c.c_14080200,0))  com_aper_x_dev 														");	
	    stringSqlQuery.append("             , sum(nvl(c.c_14080201,0))  iva_com_aper_x_dev 													");
		stringSqlQuery.append("             , sum(nvl(c.c_13120200,0))  cap_vig_no_ex 														");
		stringSqlQuery.append("             , sum(nvl(c.c_13120100,0))  cap_vig_ex 															");
		stringSqlQuery.append("             , sum(nvl(c.c_13533200,0))  cap_ven_no_ex 														");
		stringSqlQuery.append("             , sum(nvl(c.c_13530300,0))  cap_ven_ex 															");
		stringSqlQuery.append("             , sum(nvl(c.c_13190800,0))  int_vig_no_ex 														");
		stringSqlQuery.append("             , sum(nvl(c.c_13190500,0))  int_vig_ex  														");
		stringSqlQuery.append("             , sum(nvl(c.c_13720200,0))  int_ven_no_ex 														");
		stringSqlQuery.append("             , sum(nvl(c.c_13720100,0))  int_ven_ex 															");
		stringSqlQuery.append("             , sum(nvl(c.c_14030002,0))  iva_vig_no_ex 														");
		stringSqlQuery.append("             , sum(nvl(c.c_14030100,0))  iva_vig_ex 															");
		stringSqlQuery.append("             , sum(nvl(c.c_14040200,0))  iva_ven_no_ex 														");
		stringSqlQuery.append("             , sum(nvl(c.c_14030200,0))  iva_ven_ex 															");
		stringSqlQuery.append("				, sum(nvl(c.c_78000305,0))  cuenta_orden														");	
	    stringSqlQuery.append("				, sum(nvl(c.c_78000306,0))  cuenta_orden2 														");
	    stringSqlQuery.append("				, sum(nvl(c.c_62010000,0))  prov_esp															");
	    stringSqlQuery.append("				, sum(nvl(c.c_26010100,0))  fondo_prov															");
		stringSqlQuery.append("         from  ( 																							");		
		stringSqlQuery.append("              select op.id_oper, vf.id_periodo  "); 
		stringSqlQuery.append("              ,sum(nvl(decode(a.id_cuenta, 14080200, case a.naturaleza when 'C' then a.importe * -1 else a.importe end),0)) c_14080200  "); 
		stringSqlQuery.append("              ,sum(nvl(decode(a.id_cuenta, 14080201, case a.naturaleza when 'C' then a.importe * -1 else a.importe end),0)) c_14080201  "); 
		stringSqlQuery.append("              ,sum(nvl(decode(a.id_cuenta, 13120200, case a.naturaleza when 'C' then a.importe * -1 else a.importe end),0)) c_13120200  "); 
		stringSqlQuery.append("              ,sum(nvl(decode(a.id_cuenta, 13120100, case a.naturaleza when 'C' then a.importe * -1 else a.importe end),0)) c_13120100  "); 
		stringSqlQuery.append("              ,sum(nvl(decode(a.id_cuenta, 13533200, case a.naturaleza when 'C' then a.importe * -1 else a.importe end),0)) c_13533200  "); 
		stringSqlQuery.append("              ,sum(nvl(decode(a.id_cuenta, 13530300, case a.naturaleza when 'C' then a.importe * -1 else a.importe end),0)) c_13530300  "); 
		stringSqlQuery.append("              ,sum(nvl(decode(a.id_cuenta, 13190800, case a.naturaleza when 'C' then a.importe * -1 else a.importe end),0)) c_13190800  "); 
		stringSqlQuery.append("              ,sum(nvl(decode(a.id_cuenta, 13190500, case a.naturaleza when 'C' then a.importe * -1 else a.importe end),0)) c_13190500  "); 
		stringSqlQuery.append("              ,sum(nvl(decode(a.id_cuenta, 13720200, case a.naturaleza when 'C' then a.importe * -1 else a.importe end),0)) c_13720200  "); 
		stringSqlQuery.append("              ,sum(nvl(decode(a.id_cuenta, 13720100, case a.naturaleza when 'C' then a.importe * -1 else a.importe end),0)) c_13720100  "); 
		stringSqlQuery.append("              ,sum(nvl(decode(a.id_cuenta, 14030002, case a.naturaleza when 'C' then a.importe * -1 else a.importe end),0)) c_14030002  "); 
		stringSqlQuery.append("              ,sum(nvl(decode(a.id_cuenta, 14030100, case a.naturaleza when 'C' then a.importe * -1 else a.importe end),0)) c_14030100  "); 
		stringSqlQuery.append("              ,sum(nvl(decode(a.id_cuenta, 14040200, case a.naturaleza when 'C' then a.importe * -1 else a.importe end),0)) c_14040200  "); 
		stringSqlQuery.append("              ,sum(nvl(decode(a.id_cuenta, 14030200, case a.naturaleza when 'C' then a.importe * -1 else a.importe end),0)) c_14030200  "); 
		stringSqlQuery.append("              ,sum(nvl(decode(a.id_cuenta, 78000305, case a.naturaleza when 'C' then a.importe * -1 else a.importe end),0)) c_78000305  "); 
		stringSqlQuery.append("              ,sum(nvl(decode(a.id_cuenta, 78000306, case a.naturaleza when 'C' then a.importe * -1 else a.importe end),0)) c_78000306  "); 
		stringSqlQuery.append("              ,sum(nvl(decode(a.id_cuenta, 62010000, case a.naturaleza when 'C' then a.importe * -1 else a.importe end),0)) c_62010000  "); 
		stringSqlQuery.append("              ,sum(nvl(decode(a.id_cuenta, 26010100, case a.naturaleza when 'C' then a.importe * -1 else a.importe end),0)) c_26010100  "); 
		stringSqlQuery.append("            from asientos_contables a 																										   "); 
		stringSqlQuery.append("            left join operaciones op on a.id_oper = op.id_oper "); 
		stringSqlQuery.append("            left join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper "); 
		stringSqlQuery.append("            left join contabilidad c on a.id_contabilidad = c.id_contabilidad "); 
		stringSqlQuery.append("            left join vw_fecha_periodo_conta vf on c.id_periodo = vf.id_periodo ");
		stringSqlQuery.append("            where  op.ID_PROPIETARIO in (:propietario) ");
		stringSqlQuery.append("            and vf.Fecha_fin <= :fechaFinPeriodo ");
		if (clasifEstatus == 1) {
			stringSqlQuery.append("        and po.cve_status in (:carteraViva) ");
		} else {
			stringSqlQuery.append("        and po.cve_status not in (:carteraViva) ");
		}
		stringSqlQuery.append("            group by  op.id_oper, vf.id_periodo  "); 
		stringSqlQuery.append("            union all 																										");
		stringSqlQuery.append("            select sid.id_oper 																								");
		stringSqlQuery.append("            , 0 id_periodo 																									");
		stringSqlQuery.append("			   , sid.c_14080200 com_aper_x_dev 																				    ");
		stringSqlQuery.append("			   , sid.c_14080201 iva_com_aper_x_dev          																	");
		stringSqlQuery.append("            , sid.c_13120200 capital_no_exigible  																			");
		stringSqlQuery.append("            , sid.c_13120100 capital_exigible  																				");
		stringSqlQuery.append("            , sid.c_13533200 capital_vdo_no_exigible  																		");
		stringSqlQuery.append("            , sid.c_13530300 capital_vdo_exigible  																			");
		stringSqlQuery.append("            , sid.c_13190800 interes_no_exigible  																			");
		stringSqlQuery.append("            , sid.c_13190500 interes_exigible   																				");
		stringSqlQuery.append("            , sid.c_13720200 interes_vdo_no_exigible  																		");
		stringSqlQuery.append("            , sid.c_13720100 interes_vdo_exigible  																			");
		stringSqlQuery.append("            , sid.c_14030002 iva_interes_no_exigible  																		");
		stringSqlQuery.append("            , sid.c_14030100 iva_interes_exigible   																			");
		stringSqlQuery.append("            , sid.c_14040200 iva_interes_vdo_no_exigible  																	");
		stringSqlQuery.append("            , sid.c_14030200 iva_interes_vdo_exigible 																		");
		stringSqlQuery.append("			   , sid.c_78000305 cuenta_orden																					");
		stringSqlQuery.append("			   , sid.c_78000306 cuenta_orden2																					");
		stringSqlQuery.append("			   , sid.c_62010000 prov_esp																						");
		stringSqlQuery.append("			   , sid.c_26010100 fondo_prov																						");
		stringSqlQuery.append("            from saldos_iniciales_diciembre sid 																				");
		stringSqlQuery.append("            left join operaciones op on op.id_oper = sid.id_oper ");
		stringSqlQuery.append("            left join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper  	");
		stringSqlQuery.append("            where  op.ID_PROPIETARIO in (:propietario) ");
		
		if (clasifEstatus == 1) {
			stringSqlQuery.append("        and po.cve_status in (:carteraViva) ");
		} else {
			stringSqlQuery.append("        and po.cve_status not in (:carteraViva) ");
		}
		
		stringSqlQuery.append("        ) c  																												");
		stringSqlQuery.append("        group by c.id_oper  																									");
		stringSqlQuery.append(") conta on op.id_oper = conta.id_oper 																						");
		stringSqlQuery.append("left join ( 		 																											");
		stringSqlQuery.append("        select a.id_oper  																									");
		stringSqlQuery.append("        , min(a.fecha_fin + 1) fecha_exigibilidad, MONTHS_BETWEEN(:fecAntPeriodo,min(a.fecha_fin)) meses_vencimiento 		");
		stringSqlQuery.append("        , max( CASE WHEN a.NUMERO_RECIBO = 1 THEN add_months(a.FECHA_FIN+1,-1) END) fecha_inicio 							");
		stringSqlQuery.append("		   , sum(round(nvl(a.amortizacion,0) + nvl(a.interes,0) + nvl(a.iva,0) + nvl(a.extra,0),2) - round(nvl(cobros_a.capital,0) + nvl(cobros_a.interes,0) + nvl(cobros_a.iva,0) ,2)) saldo_imp");
		stringSqlQuery.append("        from  amortizaciones a  																								");
		stringSqlQuery.append("        left join operaciones op on a.id_oper = op.id_oper ");
		stringSqlQuery.append("        left join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper ");
		stringSqlQuery.append("        left outer join ( 																									");
		stringSqlQuery.append("             select ca.id_oper, ca.numero_recibo 																			");
		stringSqlQuery.append("             , sum(ca.amortizacion) capital 																					");
		stringSqlQuery.append("             , sum(ca.interes) interes 																						");
		stringSqlQuery.append("             , sum(ca.iva) iva 																								");
		stringSqlQuery.append("             from cobros_amortizacion ca  																					");
		stringSqlQuery.append("             left join det_cobros dc on ca.id_det_cobro = dc.id_det_cobro 													");
		stringSqlQuery.append("             left join cobros c on dc.id_cobro = c.id_cobro  																");
		stringSqlQuery.append("             where trunc(c.fecha_cobro) <= :fechaFinPeriodo 																	");
		stringSqlQuery.append("             group by ca.id_oper, ca.numero_recibo 																			");
		stringSqlQuery.append("        ) cobros_a on cobros_a.id_oper = a.id_oper and cobros_a.numero_recibo = a.numero_recibo 								");
		stringSqlQuery.append("        where round(nvl(cobros_a.capital,0) + nvl(cobros_a.interes,0) + nvl(cobros_a.iva,0) ,2) < round(nvl(a.amortizacion,0) + nvl(a.interes,0) + nvl(a.iva,0) + nvl(a.extra,0),2) ");
		stringSqlQuery.append("        and trunc(a.fecha_fin) <= :fechaFinPeriodo																			");
		stringSqlQuery.append("        and op.ID_PROPIETARIO in (:propietario) ");
		
		if (clasifEstatus == 1) {
			stringSqlQuery.append("        and po.cve_status in (:carteraViva) ");
		} else {
			stringSqlQuery.append("        and po.cve_status not in (:carteraViva) ");
		}
		stringSqlQuery.append("        group by a.id_oper 																									");
		stringSqlQuery.append(") ria on op.id_oper = ria.id_oper 																							");
		stringSqlQuery.append("left join ( 																													");
		stringSqlQuery.append(" 	SELECT a.id_oper 																										");
		stringSqlQuery.append("        	   , max( CASE WHEN a.NUMERO_RECIBO = 1 THEN add_months(a.FECHA_FIN+1,-1) END) fecha_inicio  						");
		stringSqlQuery.append("        	   , max( a.FECHA_FIN+1) fecha_fin																					");
		stringSqlQuery.append("  	FROM amortizaciones a  																									");
		stringSqlQuery.append("  	group by a.id_oper  																									");
		stringSqlQuery.append(") fecIni on op.id_oper = fecIni.id_oper 																						");
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("WHERE OP.fecha_activacion < :fechaFinPeriodo + 1 ");
		stringSqlQuery.append("and OP.ID_PROPIETARIO in (:propietario) ");
		
		if (Long.valueOf(1l).equals(clasifEstatus)) {
			stringSqlQuery.append("        and po.cve_status in (:carteraViva) ");
		} else {
			stringSqlQuery.append("        and po.cve_status not in (:carteraViva) ");
		}
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		
		
		query.setParameter("fechaFinPeriodo", fechaPeriodo);
		query.setParameter("fecAntPeriodo", fecAnteriorPeriodo);
		
		EstatusOperacionGrupos estatusOperacionGrupo = EstatusOperacionGrupos.getEstatusOperacionById(clasifEstatus);
		query.setParameterList("carteraViva", estatusOperacionGrupo.getGroup());
		
		Propietario propietario = Propietario.getById(idPropietario);
		query.setParameterList("propietario", propietario.getClavesCatalogo());
		
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlCarteraDatos.class);
	}

}
