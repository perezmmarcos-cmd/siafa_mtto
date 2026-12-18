/**
 * 
 */
package finanmadrid.persistencia.filters.reportes;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlBuroDiarioIntf;
import finanmadrid.persistencia.pojo.SqlBuroDiarioMoralesSumatoriaIntf;

/**
 * 
 * 
 * @author amarroqu
 *
 */
public class RptBuroDiarioMoralesSqlFilter extends SqlFilter {

	private String fecha;
	private String id_propietario;
	private Long periodo;
	private SqlBuroDiarioMoralesSumatoriaIntf sumatoria;
	
	public RptBuroDiarioMoralesSqlFilter(final String fecha, final String id_propietario, final Long periodo, final SqlBuroDiarioMoralesSumatoriaIntf sumatoria){
		this.id_propietario = id_propietario;
		this.fecha = fecha;
		this.periodo = periodo;
		this.sumatoria = sumatoria;
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlBuroDiarioIntf.class);
		
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		// TODO Auto-generated method stub
		
	}

	@Override
	protected void addOptionalParameters(Query query) {
		Propietario propietario = Propietario.getById(Long.valueOf(id_propietario));
		query.setParameterList("propietarios", propietario.getClavesCatalogo());
		query.setParameter("fechaConsulta", Parser.mkDate(fecha,"ddMMyyyy"));
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		// TODO Auto-generated method stub
		
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append("     select id_oper, ");
		stringSqlQuery.append("       "+periodo+" id_periodo, ");
		stringSqlQuery.append("       f_format_morales('EM', 'EM', 2, 'T')|| ");
		stringSqlQuery.append("       f_format_morales(rfc, '00', 13, 'T')|| ");
		stringSqlQuery.append("       f_format_morales(curp, '01', 18, 'T')|| ");
		stringSqlQuery.append("       f_format_morales(numero_dun, '02', 10, 'N')|| ");
		stringSqlQuery.append("       f_format_morales(compania, '03', 150, 'T')|| ");
		stringSqlQuery.append("       f_format_morales(nombre_1, '04', 30, 'T')|| ");
		stringSqlQuery.append("       f_format_morales(nombre_2, '05', 30, 'T')|| ");
		stringSqlQuery.append("       f_format_morales(paterno, '06', 25, 'T')|| ");
		stringSqlQuery.append("       f_format_morales(materno, '07', 25, 'T')|| ");
		stringSqlQuery.append("       f_format_morales(nacionalidad, '08', 2, 'T')|| ");
		stringSqlQuery.append("       f_format_morales(califica_cartera, '09', 2, 'T')|| ");
		stringSqlQuery.append("       f_format_morales(banxico_1, '10', 11, 'N')|| ");
		stringSqlQuery.append("       f_format_morales(banxico_2, '11', 11, 'N')|| ");
		stringSqlQuery.append("       f_format_morales(banxico_3, '12', 11, 'N')|| ");
		stringSqlQuery.append("       f_format_morales(direccion_1, '13', 40, 'T')|| ");
		stringSqlQuery.append("       f_format_morales(direccion_2, '14', 40, 'T')|| ");
		stringSqlQuery.append("       f_format_morales(colonia, '15', 60, 'T')|| ");
		stringSqlQuery.append("       f_format_morales(municipio, '16', 40, 'T')|| ");
		stringSqlQuery.append("       f_format_morales(ciudad, '17', 40, 'T')|| ");
		stringSqlQuery.append("       f_format_morales(estado, '18', 4, 'T')|| ");
		stringSqlQuery.append("       f_format_morales(cp, '19', 10, 'T')|| ");
		stringSqlQuery.append("       f_format_morales(telefono, '20', 11, 'T')|| ");
		stringSqlQuery.append("       f_format_morales(extension, '21', 8, 'T')|| ");
		stringSqlQuery.append("       f_format_morales(fax, '22', 11, 'T')|| ");
		stringSqlQuery.append("       f_format_morales(tipo_cliente, '23', 1, 'N')|| ");
		stringSqlQuery.append("       f_format_morales(estado_pais, '24', 40, 'T')|| ");
		stringSqlQuery.append("       f_format_morales(pais_origen_domicilio, '25', 2, 'T')|| ");
		stringSqlQuery.append("       f_format_morales(clave_consolidacion, '26', 8, 'N')|| ");
		stringSqlQuery.append("       f_format_morales(filler_em, '27', 87, 'T')|| ");
		stringSqlQuery.append("       f_format_morales('CR', 'CR', 2, 'T')||  ");
		stringSqlQuery.append("       f_format_morales(rfc, '00', 13, 'T')|| ");
		stringSqlQuery.append("       f_format_morales(Num_Experien, '01', 6, 'N')|| ");
		stringSqlQuery.append("       '02'||lpad(numero_contrato, 25, ' ')|| ");
		stringSqlQuery.append("       f_format_morales(contrato_ant, '03', 25, 'T')|| ");
		stringSqlQuery.append("       f_format_morales(to_char(fecha_apertura, 'ddmmrrrr'), '04', 8, 'N')|| ");
		stringSqlQuery.append("       f_format_morales(plazo, '05', 6, 'N')|| ");
		stringSqlQuery.append("       f_format_morales(tipo_credito, '06', 4, 'N')|| ");
		stringSqlQuery.append("       f_format_morales(cast(saldo_inicial as integer), '07', 20, 'N')|| ");
		stringSqlQuery.append("       f_format_morales(moneda, '08', 3, 'N')|| ");
		stringSqlQuery.append("       f_format_morales(numero_pagos, '09', 4, 'N')|| ");
		stringSqlQuery.append("       f_format_morales(frecuencia, '10', 5, 'N')|| ");
		
		stringSqlQuery.append("       f_format_morales(cast(importe_pagos as integer), '11', 20, 'N')|| ");
		stringSqlQuery.append("       f_format_morales(nvl(to_char(fec_ultimo_cobro, 'ddmmrrrr'), '0'), '12', 8, 'N')|| ");
		stringSqlQuery.append("       f_format_morales(nvl(to_char(fecha_reestructura, 'ddmmrrrr'), '0'), '13', 8, 'N')|| ");
		stringSqlQuery.append("       f_format_morales(cast(nvl(pago_efectivo, 0) as integer), '14', 20, 'N')|| ");
		stringSqlQuery.append("       f_format_morales(nvl(to_char(fecha_liquidacion, 'ddmmrrrr'), '0'), '15', 8, 'N')||  ");
		stringSqlQuery.append("       f_format_morales(cast(nvl(monto_quita, 0) as integer), '16', 20, 'N')|| ");
		stringSqlQuery.append("       f_format_morales(cast(nvl(monto_dacion, 0) as integer), '17', 20, 'N')|| ");
		stringSqlQuery.append("       f_format_morales(cast(nvl(monto_quebranto, 0) as integer), '18', 20, 'N')|| ");
		stringSqlQuery.append("       f_format_morales(Clave_observacion, '19', 4, 'T')|| ");
		stringSqlQuery.append("       f_format_morales(Especiales, '20', 1, 'T')|| ");
		
		//TODO Agregar campos 21 a 24 Fecha primer incumplimiento/Saldo Insoluto del Principal/Credito Maximo Utilizado/Fecha Ingreso a Cartera Vencida
		stringSqlQuery.append("       f_format_morales(nvl(to_char(fec_primer_inc, 'ddmmrrrr'), '0'), '21', 8, 'N')|| ");
		stringSqlQuery.append("       f_format_morales(cast(nvl(saldo_insoluto_prin,0) as integer), '22', 20, 'N')|| ");
		stringSqlQuery.append("       f_format_morales(cast(monto_credito_origen as integer), '23', 20, 'N')|| ");
		stringSqlQuery.append("       f_format_morales(cast(nvl(fec_ing_cv, 0) as integer), '24', 8, 'N')|| ");
		stringSqlQuery.append("       f_format_morales(tipo_respon, '25', 3, 'T')|| ");
		stringSqlQuery.append("       f_format_morales(filler_CR, '26', 40, 'T')|| ");
		stringSqlQuery.append("       f_format_morales('DE', 'DE', 2, 'T')||  ");
		stringSqlQuery.append("       f_format_morales(rfc, '00', 13, 'T')|| ");
		stringSqlQuery.append("       '01'||lpad(numero_contrato, 25, ' ')|| ");
		stringSqlQuery.append("       f_format_morales(dias_vencimiento, '02', 3, 'N')|| ");
		stringSqlQuery.append("       f_format_morales(cast(cantidad as integer), '03', 20, 'N')||  ");
		stringSqlQuery.append("       f_format_morales(cast(interes as integer), '04', 20, 'N')||  ");
		stringSqlQuery.append("       f_format_morales(filler_DE, '05', 53, 'T') Linea ");
		stringSqlQuery.append("     from ( select o.id_pros_oper id_oper ");
		stringSqlQuery.append("                 ,  po.rfc ");
		stringSqlQuery.append("                 , ' ' CURP ");
		stringSqlQuery.append("                 , '0000000000' Numero_Dun ");
		stringSqlQuery.append("                 , m.razon_social Compania ");
		stringSqlQuery.append("                 , ' ' Nombre_1 ");
		stringSqlQuery.append("                 , ' ' Nombre_2 ");
		stringSqlQuery.append("                 , ' ' Paterno ");
		stringSqlQuery.append("                 , ' ' Materno ");
		stringSqlQuery.append("                 , 'MX' Nacionalidad ");

		stringSqlQuery.append("					, CASE WHEN o.id_propietario = 1 THEN REPLACE(cac.calificacion_cartera,'-') ELSE 'EX' END Califica_Cartera ");
		//stringSqlQuery.append("                 , 'EX' Califica_Cartera ");
		stringSqlQuery.append("                 , case when nvl(ccb.clave_banxico,0) = 0 ");
		stringSqlQuery.append("                           then '00999999999' ");
		stringSqlQuery.append("                           else ccb.clave_banxico ");
		stringSqlQuery.append("                   end Banxico_1 ");
		stringSqlQuery.append("                 , '00000000000' Banxico_2 ");
		stringSqlQuery.append("                 , '00000000000' Banxico_3 ");
		stringSqlQuery.append("                 , substr(nvl(tc.descripcion, 'CALLE') ");
		stringSqlQuery.append("                   ||' '|| d.calle ");
		stringSqlQuery.append("                   ||' '|| d.numero_ext ");
		stringSqlQuery.append("                   ||' '|| d.numero_int, 1, 40) Direccion_1 ");
		stringSqlQuery.append("                 ,  case when length(nvl(tc.descripcion, 'CALLE') ");
		stringSqlQuery.append("                                       ||' '|| d.calle ");
		stringSqlQuery.append("                                       ||' '|| d.numero_ext ");
		stringSqlQuery.append("                                       ||' '|| d.numero_int) > 40 ");
		stringSqlQuery.append("                       then substr(nvl(tc.descripcion, 'CALLE') ");
		stringSqlQuery.append("                                       ||' '|| d.calle ");
		stringSqlQuery.append("                                       ||' '|| d.numero_ext ");
		stringSqlQuery.append("                                       ||' '|| d.numero_int, 41, 40) ");
		stringSqlQuery.append("                       else ' ' ");
		stringSqlQuery.append("                     end Direccion_2 ");
		//stringSqlQuery.append("                 , d.colonia ");
		stringSqlQuery.append("                 , case when nvl(FMATF_F_ES_NUMERICO(d.colonia), 0) = 0 then d.colonia else z.asenta end Colonia ");
		stringSqlQuery.append("                 , cc.descripcion Municipio ");
		stringSqlQuery.append("                 ,  ' ' Ciudad ");
		stringSqlQuery.append("                 ,  e.abreviatura Estado ");
		stringSqlQuery.append("                 , d.cp ");
		stringSqlQuery.append("                 , ' ' Telefono ");
		stringSqlQuery.append("                 , ' ' Extension ");
		stringSqlQuery.append("                 , ' ' Fax ");
		stringSqlQuery.append("                 , '1' Tipo_Cliente ");
		
		stringSqlQuery.append("                 , ' ' Estado_Pais ");
		stringSqlQuery.append("                 , 'MX' Pais_Origen_Domicilio ");
		stringSqlQuery.append("                 , '00000000' Clave_Consolidacion ");
		
		stringSqlQuery.append("                 , ' ' Filler_EM ");
		stringSqlQuery.append("                 ,  '000000' num_experien ");
		stringSqlQuery.append("                 ,  o.numero_contrato ");
		stringSqlQuery.append("                 ,  so.descripcion ");
		stringSqlQuery.append("                 ,  ' ' contrato_ant ");
		stringSqlQuery.append("                 ,  o.fecha_firma fecha_apertura ");
		stringSqlQuery.append("                 , c.plazo plazo  ");
		stringSqlQuery.append("                 , '6270' tipo_credito ");
		stringSqlQuery.append("                 , mf.monto saldo_inicial ");
		stringSqlQuery.append("                 , '001' moneda ");
		stringSqlQuery.append("                 , c.plazo numero_pagos ");
		stringSqlQuery.append("                 , '00030' frecuencia ");
		stringSqlQuery.append("                 , o.mensualidad importe_pagos  ");
		stringSqlQuery.append("                 , ccd.fecha_cobro fec_ultimo_cobro ");
		stringSqlQuery.append("                 , cast(Null as date) fecha_reestructura ");
		stringSqlQuery.append("                 , 0 pago_efectivo ");
		stringSqlQuery.append("                 , case when rim.cve_status = 9  ");
		stringSqlQuery.append("                            or rim.saldo_pendiente <= 0 ");
		stringSqlQuery.append("                       then ccd.fecha_cobro ");
		stringSqlQuery.append("                       else null ");
		stringSqlQuery.append("                     end fecha_liquidacion ");
		stringSqlQuery.append("                 , 0 monto_quita ");
		stringSqlQuery.append("                 , 0 monto_dacion ");
		stringSqlQuery.append("                 , 0 monto_quebranto ");
		stringSqlQuery.append("                 , '  ' Clave_observacion ");
		stringSqlQuery.append("                 , ' ' Especiales ");
		stringSqlQuery.append(" 				, fmatf_f_primera_incidencia (o.id_oper, 5, TO_DATE('"+fecha+"','DDMMRRRR')) fec_primer_inc ");
		
		stringSqlQuery.append(" 				, CASE WHEN po.cve_status IN (9,18,21) THEN 0 ELSE "); 
		stringSqlQuery.append(" 				  CASE WHEN NOT po.cve_status IN (9, 18, 21) AND nvl(sdo.capital,0) > 0 AND nvl(sdo.capital,0) > nvl(rim.saldo_pendiente,0) "); 
		stringSqlQuery.append(" 				  THEN nvl(cast(rim.saldo_pendiente as integer),0)  ");
//		stringSqlQuery.append(" 				, CASE WHEN po.cve_status IN (9,18,21) THEN 0 ELSE "); 
//		stringSqlQuery.append(" 				  CASE WHEN NOT po.cve_status IN (9, 18, 21) AND nvl(eprc.saldo_capital,0) > 0 "); 
//		stringSqlQuery.append(" 				  THEN nvl(eprc.saldo_capital,0)  ");		
		
		stringSqlQuery.append(" 				  else nvl(cast(sdo.capital as integer),0) END  ");
		stringSqlQuery.append(" 				  END saldo_insoluto_prin ");
        stringSqlQuery.append("					, rim.deuda_contraida monto_credito_origen ");
        stringSqlQuery.append("					, 0 fec_ing_cv ");
		
        stringSqlQuery.append("					,DECODE (g.id_rol, 1, '001', '002') tipo_respon ");
		stringSqlQuery.append("                 , ' ' Filler_CR ");
		//stringSqlQuery.append("                 , case when rim.saldo_vencido > 0 ");
		//stringSqlQuery.append("                       then rim.dias_ria ");
		//stringSqlQuery.append("                       else 0 ");
		//stringSqlQuery.append("                     end dias_vencimiento ");
		stringSqlQuery.append("					, datr.dias_vencimiento ");
		
		stringSqlQuery.append("                 , case when not rim.cve_status = 9  ");
		stringSqlQuery.append("                           and cast(rim.saldo_pendiente as integer) > 0 ");
		stringSqlQuery.append("                           then nvl(cast(rim.saldo_pendiente as integer), 0) ");
		stringSqlQuery.append("                          else 0 ");
		stringSqlQuery.append("                     end cantidad ");

		stringSqlQuery.append("                 , case when not rim.cve_status = 9  ");
		stringSqlQuery.append("                           and cast(rim.interes as integer) > 0 ");
		stringSqlQuery.append("                           then nvl(cast(rim.interes as integer), 0) ");
		stringSqlQuery.append("                          else 0 ");
		stringSqlQuery.append("                     end interes ");
		
		stringSqlQuery.append("                 , ' '  Filler_DE ");
		stringSqlQuery.append("           from ( SELECT DISTINCT(ca.id_oper) id_oper ");
		stringSqlQuery.append("                   FROM cobros_amortizacion ca ");
		stringSqlQuery.append("                   INNER JOIN det_cobros dc ");
		stringSqlQuery.append("                       ON dc.id_det_cobro = ca.id_det_cobro ");
		stringSqlQuery.append("                   inner join cat_tipo_aplicacion_cobro cat ");
		stringSqlQuery.append("                       on cat.id_tipo_aplicacion_cobro = dc.id_tipo_aplicacion_cobro ");
		stringSqlQuery.append("                   WHERE TRUNC(dc.FECHA_APLICACION) = TO_DATE('"+fecha+"','DDMMRRRR') ");
		stringSqlQuery.append("                     AND dc.id_tipo_aplicacion_cobro in (1,2, 3,4,5,6,11,12)  ");
		stringSqlQuery.append("                   UNION ");
		stringSqlQuery.append("                  SELECT DISTINCT(ac.id_oper) id_oper ");
		stringSqlQuery.append("                   FROM det_cobros dc ");
		stringSqlQuery.append("                   INNER JOIN asientos_contables ac ");
		stringSqlQuery.append("                       ON dc.id_det_cobro = ac.referencia ");
		stringSqlQuery.append("                   INNER JOIN contabilidad c ");
		stringSqlQuery.append("                       ON ac.id_contabilidad = c.id_contabilidad ");
		stringSqlQuery.append("                   where dc.id_tipo_aplicacion_cobro = 13  ");
		stringSqlQuery.append("                     AND TRUNC(c.fecha_contable) = TO_DATE('"+fecha+"','DDMMRRRR')           ");
		stringSqlQuery.append("                 ) op_cob ");
		stringSqlQuery.append("            inner join operaciones o ");
		stringSqlQuery.append("             on o.id_oper = op_cob.id_oper ");
		stringSqlQuery.append("            inner join prospecto_operaciones po ");
		stringSqlQuery.append("             on o.id_pros_oper = po.id_pros_oper ");
		
		stringSqlQuery.append("  inner join ( ");
		stringSqlQuery.append("		    select id_rol, id_pros_oper, id_persona ");
		stringSqlQuery.append("				   from prospecto ");
		stringSqlQuery.append("                where tipo_accesorio in (9) and status_activo ='S' and id_rol in (1,2,6) ");
		stringSqlQuery.append("				  ) g on g.id_pros_oper = o.id_pros_oper ");
		
		stringSqlQuery.append("            inner join morales m ");
		stringSqlQuery.append("             on po.rfc = m.rfc ");
		stringSqlQuery.append("            left join vw_pros_vehiculo_cotizacion vc ");
		stringSqlQuery.append("             on o.id_pros_oper = vc.id_pros_oper ");
		stringSqlQuery.append("            left join cotizaciones c ");
		stringSqlQuery.append("             on vc.id_cotizacion = c.id_cotizacion ");
		stringSqlQuery.append("            inner join vw_monto_financiado mf ");
		stringSqlQuery.append("             on o.id_pros_oper = mf.id_pros_oper ");
//		stringSqlQuery.append("            inner join prospecto p ");
//		stringSqlQuery.append("             on po.id_pros_oper = p.id_pros_oper ");
//		stringSqlQuery.append("            inner join prospectos_morales prm  ");
//		stringSqlQuery.append("             on p.id_accesorio = prm.id_pros_moral ");
//		stringSqlQuery.append("              and p.tipo_accesorio = 9  ");
//		stringSqlQuery.append("              and p.status_activo = 'S' ");
//		stringSqlQuery.append("              and p.id_rol = 1  ");
		stringSqlQuery.append("            inner join prospecto p1  ");
		stringSqlQuery.append("             on po.id_pros_oper = p1.id_pros_oper ");
		stringSqlQuery.append("            inner join domicilios d ");
		stringSqlQuery.append("             on p1.id_accesorio = d.id_domicilio ");
		stringSqlQuery.append("              and p1.tipo_accesorio = 1  ");
		stringSqlQuery.append("              and p1.status_activo = 'S' ");
		stringSqlQuery.append("              and p1.id_rol = 1  ");
		stringSqlQuery.append("            left join cp z on z.cp = d.cp and z.id_cp = FMATF_F_ES_NUMERICO(d.colonia) ");
		stringSqlQuery.append("            left outer join cat_tipos_calle tc ");
		stringSqlQuery.append("             on d.cve_tipo_calle = tc.cve_tipo_calle ");
		stringSqlQuery.append("            inner join cat_ciudades cc ");
		stringSqlQuery.append("             on d.cve_ciudad = cc.cve_ciudad ");
		stringSqlQuery.append("            inner join cat_estados e ");
		stringSqlQuery.append("             on cc.cve_estado = e.cve_estado ");
		stringSqlQuery.append("            inner join prospecto p2 ");
		stringSqlQuery.append("             on po.id_pros_oper = p2.id_pros_oper ");
		stringSqlQuery.append("            inner join inf_economica_moral iem  ");
		stringSqlQuery.append("             on p2.id_accesorio = iem.id_iem ");
		stringSqlQuery.append("              and p2.tipo_accesorio = 15  ");
		stringSqlQuery.append("              and p2.status_activo = 'S' ");
		stringSqlQuery.append("              and p2.id_rol = 1  ");
		stringSqlQuery.append("            left outer join cat_claves_banxico ccb ");
		stringSqlQuery.append("             on ccb.cve_clave_banxico = iem.cve_clave_banxico ");
//		stringSqlQuery.append("            left join VW_SALDOS_EPRC eprc on eprc.id_oper = o.id_oper ");
		
		stringSqlQuery.append(" left join ( ");
		stringSqlQuery.append(" 	select ac.id_oper ");
		stringSqlQuery.append(" 	, sum(nvl(case when ac.id_cuenta in (13120200,13533200,13120100,13530300) then case ac.naturaleza when 'C' then -ac.importe else ac.importe  end else 0 end,0)) capital ");
		stringSqlQuery.append(" 	, sum(nvl(case when ac.id_cuenta in (13190500,13720200,13190800,13720100) then case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe  end else 0 end,0)) interes ");
		stringSqlQuery.append(" 	, sum(nvl(case when ac.id_cuenta = 14080200 then case when ac.naturaleza = 'D' then ac.importe else -1 * ac.importe end else 0 end,0))  comision                                ");
		stringSqlQuery.append(" 	from contabilidad co ");
		stringSqlQuery.append(" 	inner join asientos_contables ac on co.id_contabilidad = ac.id_contabilidad           ");
		stringSqlQuery.append(" 	where ac.id_cuenta in (14080200,13120200,13533200,13120100,13530300,13190500,13720200,13190800,13720100)  ");
		stringSqlQuery.append(" 	and co.id_periodo <= "+periodo+" ");
		stringSqlQuery.append(" 	group by ac.id_oper       ");
		stringSqlQuery.append(" ) sdo on o.id_oper = sdo.id_oper ");	
		
		stringSqlQuery.append("			   left join fmatf_t_calificacion_cartera cac on cac.id_oper = o.id_oper and cac.id_periodo = "+periodo+" ");	
		
		stringSqlQuery.append("            left outer join ( ");
		stringSqlQuery.append("                             select o.id_oper,max(c.fecha_cobro) fecha_cobro ");
		stringSqlQuery.append("                                from operaciones o ");
		stringSqlQuery.append("                                inner join cobros_amortizacion ca ");
		stringSqlQuery.append("                                  on o.id_oper = ca.id_oper ");
		stringSqlQuery.append("                                inner join amortizaciones a ");
		stringSqlQuery.append("                                  on ca.id_oper = a.id_oper ");
		stringSqlQuery.append("                                  and ca.numero_recibo = a.numero_recibo ");
		stringSqlQuery.append("                                inner join det_cobros dc ");
		stringSqlQuery.append("                                  on dc.id_det_cobro = ca.id_det_cobro ");
		stringSqlQuery.append("                                inner join cobros c ");
		stringSqlQuery.append("                                    on dc.id_cobro = c.id_cobro								    ");
		stringSqlQuery.append("                                where c.fecha_cobro <= TO_DATE('"+fecha+"','DDMMRRRR') ");
		if(id_propietario.equals("1")){
			stringSqlQuery.append("                                 and o.id_propietario = 1 ");
		}else if(id_propietario.equals("2")){
			stringSqlQuery.append("                                 and o.id_propietario between 2 and 79 ");
		}else if(id_propietario.equals("80")){
			stringSqlQuery.append("                                 and o.id_propietario = 80 ");
		}else{
			stringSqlQuery.append("                                 and o.id_propietario = 100 ");
		}
		stringSqlQuery.append("                            group by o.id_oper ");
		stringSqlQuery.append("                            ) ccd ");
		stringSqlQuery.append("               on o.id_oper = ccd.id_oper ");
		stringSqlQuery.append("            left outer join(select cim.id_oper ");
		stringSqlQuery.append("                                 , cim.dias_ria ");
		stringSqlQuery.append(" 								, cim.interes ");
		stringSqlQuery.append("									, cim.deuda_contraida ");
		
		stringSqlQuery.append("                                 , CASE WHEN nvl(cim.dias_ria,0) <= 0 ");
		stringSqlQuery.append("                                           AND cim.saldo_pendiente <= 0 ");
		stringSqlQuery.append("                                           AND cim.saldo_vencido <= 0 ");
		stringSqlQuery.append("                                        THEN 9  ");
		stringSqlQuery.append("                                        WHEN cim.dias_ria < 90 ");
		stringSqlQuery.append("                                           THEN 7  ");
		stringSqlQuery.append("                                        WHEN cim.dias_ria >= 90 ");
		stringSqlQuery.append("                                           THEN 8  ");
		stringSqlQuery.append("                                   END cve_status ");
		stringSqlQuery.append("                                 , cim.saldo_pendiente ");
		stringSqlQuery.append("                                 , cim.saldo_vencido ");
		stringSqlQuery.append("                             from (select t.id_oper ");
		stringSqlQuery.append("                                        , to_char(max(t.fecha_fin), 'rrrrmm') ultimo_pago ");
		stringSqlQuery.append("										   , sum(t.interes) interes ");
//		stringSqlQuery.append("									       , sum(t.amortizacion + t.extra + t.interes + t.iva) deuda_contraida ");
		stringSqlQuery.append("									       , sum(t.amortizacion + t.extra + t.iva) deuda_contraida ");
//		stringSqlQuery.append("                                        , nvl(sum(t.amortizacion + t.extra + t.interes + t.iva), 0) ");
//		stringSqlQuery.append("                                            - sum(t.pago_capital + t.pago_interes + t.pago_iva) saldo_pendiente ");
		stringSqlQuery.append("                                        , nvl(sum(t.amortizacion + t.extra + t.iva), 0) ");
		stringSqlQuery.append("                                            - sum(t.pago_capital + t.pago_iva) saldo_pendiente ");		
		stringSqlQuery.append("                                        , sum(case when (t.desc_status_recibo = 'Impagado' ");
		stringSqlQuery.append("                                                     or t.desc_status_recibo = 'Parcial') ");
		stringSqlQuery.append("                                                    and t.fecha_fin < TO_DATE('"+fecha+"','DDMMRRRR')												    ");
		stringSqlQuery.append("                                                   then (t.amortizacion ");
		stringSqlQuery.append("                                                       + t.extra ");
		stringSqlQuery.append("                                                       + t.interes ");
		stringSqlQuery.append("                                                       + t.iva)  ");
		stringSqlQuery.append("                                                      - (t.pago_capital ");
		stringSqlQuery.append("                                                       + t.pago_interes ");
		stringSqlQuery.append("                                                       + t.pago_iva)  ");
		stringSqlQuery.append("                                                   else 0 ");
		stringSqlQuery.append("                                                 end) saldo_vencido ");
		stringSqlQuery.append("                                        ,   TO_DATE('"+fecha+"','DDMMRRRR')									    ");
		stringSqlQuery.append("                                          - min(case when (t.desc_status_recibo = 'Impagado' ");
		stringSqlQuery.append("                                                       or t.desc_status_recibo = 'Parcial')													   ");
		stringSqlQuery.append("                                                      and t.fecha_fin < TO_DATE('"+fecha+"','DDMMRRRR') ");
		stringSqlQuery.append("                                                       then t.fecha_fin ");
		stringSqlQuery.append("                                                       else case when t.desc_status_recibo = '-' ");
		stringSqlQuery.append("                                                                      then t.fecha_fin																	  ");
		stringSqlQuery.append("                                                                      else TO_DATE('"+fecha+"','DDMMRRRR') ");
		stringSqlQuery.append("                                                                 end ");
		stringSqlQuery.append("                                                     end ");
		stringSqlQuery.append("                                               ) dias_ria ");
		stringSqlQuery.append("                                     from (select a.id_oper, ");
		stringSqlQuery.append("                                                 a.fecha_fin, ");
		stringSqlQuery.append("                                                 a.amortizacion, ");
		stringSqlQuery.append("                                                 a.extra, ");
		stringSqlQuery.append("                                                 a.interes, ");
		stringSqlQuery.append("                                                 a.iva, ");
		stringSqlQuery.append("                                                 nvl(cca.Pago_Capital, 0) Pago_Capital, ");
		stringSqlQuery.append("                                                 nvl(Pago_Interes, 0) Pago_Interes, ");
		stringSqlQuery.append("                                                 nvl(Pago_IVA, 0) Pago_IVA, ");
		stringSqlQuery.append("                                                 case when (a.amortizacion + a.iva + a.interes + a.extra) <= nvl(Pago_Nominal, 0) ");
		stringSqlQuery.append("                                                   then 'Pagado' ");
		stringSqlQuery.append("                                                   else ");
		stringSqlQuery.append("                                                     case when nvl(Pago_Nominal, 0) > 0 ");
		stringSqlQuery.append("                                                     then 'Parcial' ");
		stringSqlQuery.append("                                                     else ");
		stringSqlQuery.append("                                                       case when a.fecha_fin + 1 <= TO_DATE('"+fecha+"','DDMMRRRR')													   ");
		stringSqlQuery.append("                                                       then 'Impagado' ");
		stringSqlQuery.append("                                                       else '-' ");
		stringSqlQuery.append("                                                       end ");
		stringSqlQuery.append("                                                     end ");
		stringSqlQuery.append("                                                   end desc_status_recibo ");
		stringSqlQuery.append("                                               from amortizaciones a ");
		stringSqlQuery.append("                                               left outer join ( ");
		stringSqlQuery.append("                                                                 select ca.id_oper ");
		stringSqlQuery.append("                                                                      , ca.numero_recibo ");
		stringSqlQuery.append("                                                                      , sum(ca.amortizacion) Pago_Capital ");
		stringSqlQuery.append("                                                                      , sum(ca.interes) Pago_Interes ");
		stringSqlQuery.append("                                                                      , sum(ca.iva) Pago_IVA ");
		stringSqlQuery.append("                                                                      , sum(ca.amortizacion + ca.interes + ca.iva) Pago_Nominal ");
		stringSqlQuery.append("                                                                 from det_cobros dc ");
		stringSqlQuery.append("                                                                   inner join cobros_amortizacion ca ");
		stringSqlQuery.append("                                                                     on dc.id_det_cobro = ca.id_det_cobro																	 ");
		stringSqlQuery.append("                                                                 where TRUNC(dc.FECHA_APLICACION) <= TO_DATE('"+fecha+"','DDMMRRRR') ");
		stringSqlQuery.append("                                                                 group by ca.id_oper ");
		stringSqlQuery.append("                                                                        , ca.numero_recibo ");
		stringSqlQuery.append("                                                                ) cca ");
		stringSqlQuery.append("                                                  on a.id_oper = cca.id_oper ");
		stringSqlQuery.append("                                                  and a.numero_recibo = cca.numero_recibo ");
		stringSqlQuery.append("                                               order by a.id_oper, a.numero_recibo) t ");
		stringSqlQuery.append("                              group by t.id_oper) cim) rim ");
		stringSqlQuery.append("                on o.id_oper = rim.id_oper ");
		stringSqlQuery.append("            inner join cat_status_operacion so ");
		stringSqlQuery.append("               on rim.cve_status = so.cve_status ");
		
		stringSqlQuery.append("              left join( ");
		stringSqlQuery.append("              SELECT opers.id_oper, "); 
		stringSqlQuery.append("              CASE WHEN ria.meses_atraso = 0 THEN 0 ELSE trunc(:fechaConsulta) - ria.fecha_vencimiento_pago + 1 END dias_vencimiento ");
		stringSqlQuery.append("              from operaciones opers  ");
		stringSqlQuery.append("              		inner join prospecto_operaciones po on po.id_pros_oper = opers.id_pros_oper "); 
		stringSqlQuery.append("              		inner join FMATF_T_CAT_TIPOS_CARTERA tc on tc.id_tipo_cartera = opers.id_tipo_cartera "); 
		stringSqlQuery.append("              left outer join (SELECT a.id_oper ");
		stringSqlQuery.append("              		                 ,max(cobros_a.ultima_fecha_cobro) ultima_fecha_cobro ");  
		stringSqlQuery.append("                                      ,min(case when  ROUND(NVL(cobros_a.importe,0),2) < ROUND(NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0),2) and MONTHS_BETWEEN(add_months(trunc(:fechaConsulta),1),a.fecha_fin) > 0 ");   
		stringSqlQuery.append("              		                 then a.fecha_fin else add_months(trunc(:fechaConsulta),-1) end)+1 fecha_vencimiento_pago  ");
		stringSqlQuery.append("              		                 ,max(case when  ROUND(NVL(cobros_a.importe,0),2) < ROUND(NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0),2) and MONTHS_BETWEEN(add_months(trunc(:fechaConsulta),1),a.fecha_fin) > 0 ");   
		stringSqlQuery.append("              		                 then MONTHS_BETWEEN(trunc(:fechaConsulta),a.fecha_fin) else 0 end) meses_atraso  ");
		stringSqlQuery.append("              		                 ,max( CASE WHEN a.NUMERO_RECIBO = 1 THEN add_months(a.FECHA_FIN+1,-1) END) fecha_inicio ");   
		stringSqlQuery.append("		                                 ,max( CASE WHEN a.NUMERO_RECIBO = 1 THEN a.FECHA_FIN + 1 END) primer_exigible  ");
		stringSqlQuery.append("		                                 ,max( CASE WHEN a.NUMERO_RECIBO = 1 THEN a.INSOLUTO END) insoluto_inicial  ");
		stringSqlQuery.append("             		                 ,sum (a.amortizacion + a.interes + a.iva + a.extra) ppa ");
		stringSqlQuery.append("		                 FROM amortizaciones a  ");
		stringSqlQuery.append("		                 LEFT OUTER JOIN (SELECT ca.id_oper ");  
		stringSqlQuery.append("		                                  ,ca.numero_recibo  ");
		stringSqlQuery.append("		                                  ,max(c.fecha_cobro) ultima_fecha_cobro ");  
		stringSqlQuery.append("		                                  ,SUM(NVL(ca.amortizacion,0)) cobro_amort_capital ");  
		stringSqlQuery.append("		                                  ,SUM(NVL(ca.interes,0)) cobro_amort_interes  ");
		stringSqlQuery.append("		                                  ,SUM(NVL(ca.iva,0)) cobro_amort_iva  ");
		stringSqlQuery.append("		                                  ,SUM(NVL(ca.amortizacion,0) + NVL(ca.interes,0) + NVL(ca.iva,0)) importe ");   
		stringSqlQuery.append("		                                  FROM cobros_amortizacion ca  ");
		stringSqlQuery.append("		                                  inner join det_cobros dc on ca.id_det_cobro = dc.id_det_cobro ");  
		stringSqlQuery.append("                                                inner join cobros c on dc.id_cobro = c.id_cobro and trunc(c.fecha_cobro) <= trunc(:fechaConsulta) ");  
		stringSqlQuery.append("                                                GROUP BY ca.id_oper, ca.numero_recibo  ");
		stringSqlQuery.append("              ) cobros_a ON a.id_oper = cobros_a.id_oper AND a.numero_recibo = cobros_a.numero_recibo ");   
		stringSqlQuery.append("                               group by a.id_oper "); 
		stringSqlQuery.append("              		                 ) ria  ");
		stringSqlQuery.append("              on opers.id_oper = ria.id_oper ");
		stringSqlQuery.append("              where opers.id_propietario in (:propietarios) and po.CVE_STATUS IN (7, 8, 19, 20, 23, 25) ");
		stringSqlQuery.append("              ) datr on datr.id_oper = o.id_oper ");	
		
		if(id_propietario.equals("1")){
			stringSqlQuery.append("        where o.id_propietario = 1) ");
		}else if(id_propietario.equals("2")){
			stringSqlQuery.append("        where o.id_propietario between 2 and 79) ");
		}else if(id_propietario.equals("80")){
			stringSqlQuery.append("        where o.id_propietario = 80) ");
		}else{
			stringSqlQuery.append("        where o.id_propietario = 100) ");
		}

		stringSqlQuery.append("     UNION ");
		stringSqlQuery.append("     select id_oper, ");
		stringSqlQuery.append("       "+periodo+" id_periodo, ");
		stringSqlQuery.append("       f_format_morales('EM', 'EM', 2, 'T')|| ");
		stringSqlQuery.append("       f_format_morales(rfc, '00', 13, 'T')|| ");
		stringSqlQuery.append("       f_format_morales(curp, '01', 18, 'T')|| ");
		stringSqlQuery.append("       f_format_morales(numero_dun, '02', 10, 'N')|| ");
		stringSqlQuery.append("       f_format_morales(compania, '03', 150, 'T')|| ");
		stringSqlQuery.append("       f_format_morales(nombre_1, '04', 30, 'T')|| ");
		stringSqlQuery.append("       f_format_morales(nombre_2, '05', 30, 'T')|| ");
		stringSqlQuery.append("       f_format_morales(paterno, '06', 25, 'T')|| ");
		stringSqlQuery.append("       f_format_morales(materno, '07', 25, 'T')|| ");
		stringSqlQuery.append("       f_format_morales(nacionalidad, '08', 2, 'T')|| ");
		stringSqlQuery.append("       f_format_morales(califica_cartera, '09', 2, 'T')|| ");
		stringSqlQuery.append("       f_format_morales(banxico_1, '10', 11, 'N')|| ");
		stringSqlQuery.append("       f_format_morales(banxico_2, '11', 11, 'N')|| ");
		stringSqlQuery.append("       f_format_morales(banxico_3, '12', 11, 'N')|| ");
		stringSqlQuery.append("       f_format_morales(direccion_1, '13', 40, 'T')|| ");
		stringSqlQuery.append("       f_format_morales(direccion_2, '14', 40, 'T')|| ");
		stringSqlQuery.append("       f_format_morales(colonia, '15', 60, 'T')|| ");
		stringSqlQuery.append("       f_format_morales(municipio, '16', 40, 'T')|| ");
		stringSqlQuery.append("       f_format_morales(ciudad, '17', 40, 'T')|| ");
		stringSqlQuery.append("       f_format_morales(estado, '18', 4, 'T')|| ");
		stringSqlQuery.append("       f_format_morales(cp, '19', 10, 'T')|| ");
		stringSqlQuery.append("       f_format_morales(telefono, '20', 11, 'T')|| ");
		stringSqlQuery.append("       f_format_morales(extension, '21', 8, 'T')|| ");
		stringSqlQuery.append("       f_format_morales(fax, '22', 11, 'T')|| ");
		stringSqlQuery.append("       f_format_morales(tipo_cliente, '23', 1, 'N')|| ");
		stringSqlQuery.append("       f_format_morales(estado_pais, '24', 40, 'T')|| ");
		stringSqlQuery.append("       f_format_morales(pais_origen_domicilio, '25', 2, 'T')|| ");
		stringSqlQuery.append("       f_format_morales(clave_consolidacion, '26', 8, 'N')|| ");
		stringSqlQuery.append("       f_format_morales(filler_em, '27', 87, 'T')|| ");
		stringSqlQuery.append("       f_format_morales('CR', 'CR', 2, 'T')||  ");
		stringSqlQuery.append("       f_format_morales(rfc, '00', 13, 'T')|| ");
		stringSqlQuery.append("       f_format_morales(Num_Experien, '01', 6, 'N')|| ");
		stringSqlQuery.append("       '02'||lpad(numero_contrato, 25, ' ')|| ");
		stringSqlQuery.append("       f_format_morales(contrato_ant, '03', 25, 'T')|| ");
		stringSqlQuery.append("       f_format_morales(to_char(fecha_apertura, 'ddmmrrrr'), '04', 8, 'N')|| ");
		stringSqlQuery.append("       f_format_morales(plazo, '05', 6, 'N')|| ");
		stringSqlQuery.append("       f_format_morales(tipo_credito, '06', 4, 'N')|| ");
		stringSqlQuery.append("       f_format_morales(cast(saldo_inicial as integer), '07', 20, 'N')|| ");
		stringSqlQuery.append("       f_format_morales(moneda, '08', 3, 'N')|| ");
		stringSqlQuery.append("       f_format_morales(numero_pagos, '09', 4, 'N')|| ");
		stringSqlQuery.append("       f_format_morales(frecuencia, '10', 5, 'N')|| ");
		
		stringSqlQuery.append("       f_format_morales(cast(importe_pagos as integer), '11', 20, 'N')|| ");
		stringSqlQuery.append("       f_format_morales(nvl(to_char(fec_ultimo_cobro, 'ddmmrrrr'), '0'), '12', 8, 'N')|| ");
		stringSqlQuery.append("       f_format_morales(nvl(to_char(fecha_reestructura, 'ddmmrrrr'), '0'), '13', 8, 'N')|| ");
		stringSqlQuery.append("       f_format_morales(cast(nvl(pago_efectivo, 0) as integer), '14', 20, 'N')|| ");
		stringSqlQuery.append("       f_format_morales(nvl(to_char(fecha_liquidacion, 'ddmmrrrr'), '0'), '15', 8, 'N')||  ");
		stringSqlQuery.append("       f_format_morales(cast(nvl(monto_quita, 0) as integer), '16', 20, 'N')|| ");
		stringSqlQuery.append("       f_format_morales(cast(nvl(monto_dacion, 0) as integer), '17', 20, 'N')|| ");
		stringSqlQuery.append("       f_format_morales(cast(nvl(monto_quebranto, 0) as integer), '18', 20, 'N')|| ");
		stringSqlQuery.append("       f_format_morales(Clave_observacion, '19', 4, 'T')|| ");
		stringSqlQuery.append("       f_format_morales(Especiales, '20', 1, 'T')|| ");
		
		//TODO Agregar campos 21 a 24 Fecha primer incumplimiento/Saldo Insoluto del Principal/Credito Maximo Utilizado/Fecha Ingreso a Cartera Vencida
		stringSqlQuery.append("       f_format_morales(nvl(to_char(fec_primer_inc, 'ddmmrrrr'), '0'), '21', 8, 'N')|| ");
		stringSqlQuery.append("       f_format_morales(cast(nvl(saldo_insoluto_prin,0) as integer), '22', 20, 'N')|| ");
		stringSqlQuery.append("       f_format_morales(cast(monto_credito_origen as integer), '23', 20, 'N')|| ");
		stringSqlQuery.append("       f_format_morales(cast(nvl(fec_ing_cv, 0) as integer), '24', 8, 'N')|| ");
		stringSqlQuery.append("       f_format_morales(tipo_respon, '25', 3, 'T')|| ");
		stringSqlQuery.append("       f_format_morales(filler_CR, '26', 40, 'T')|| ");
		stringSqlQuery.append("       f_format_morales('DE', 'DE', 2, 'T')||  ");
		stringSqlQuery.append("       f_format_morales(rfc, '00', 13, 'T')|| ");
		stringSqlQuery.append("       '01'||lpad(numero_contrato, 25, ' ')|| ");
		stringSqlQuery.append("       f_format_morales(dias_vencimiento, '02', 3, 'N')|| ");
		stringSqlQuery.append("       f_format_morales(cast(cantidad as integer), '03', 20, 'N')||  ");
		stringSqlQuery.append("       f_format_morales(cast(interes as integer), '04', 20, 'N')||  ");
		stringSqlQuery.append("       f_format_morales(filler_DE, '05', 53, 'T') Linea ");
		stringSqlQuery.append("     from ( select o.id_pros_oper id_oper ");
		stringSqlQuery.append("                 ,  po.rfc ");
		stringSqlQuery.append("                 , ' ' CURP ");
		stringSqlQuery.append("                 , '0000000000' Numero_Dun ");
		stringSqlQuery.append("                 , ' ' Compania ");

		stringSqlQuery.append("                 , CASE WHEN INSTR (fae.nombre,' ') > 0 THEN Rtrim(Substr(fae.nombre,1,Instr(fae.nombre,' '))) "); 
		stringSqlQuery.append("                 ELSE fae.nombre END Nombre_1  ");
		stringSqlQuery.append("                 , CASE WHEN INSTR (fae.nombre,' ') > 0 THEN LTrim(Substr(fae.nombre,Instr(fae.nombre,' '), LENGTH(fae.nombre))) "); 
		stringSqlQuery.append("                 ELSE ' ' END Nombre_2  ");
		stringSqlQuery.append("                 , fae.paterno Paterno, fae.materno Materno ");

		stringSqlQuery.append("                 , 'MX' Nacionalidad ");

		stringSqlQuery.append("					, CASE WHEN o.id_propietario = 1 THEN REPLACE(cac.calificacion_cartera,'-') ELSE 'EX' END Califica_Cartera ");
		//stringSqlQuery.append("                 , 'EX' Califica_Cartera ");
		stringSqlQuery.append("                 , case when nvl(ccb.clave_banxico,0) = 0 ");
		stringSqlQuery.append("                           then '00999999999' ");
		stringSqlQuery.append("                           else ccb.clave_banxico ");
		stringSqlQuery.append("                   end Banxico_1 ");
		stringSqlQuery.append("                 , '00000000000' Banxico_2 ");
		stringSqlQuery.append("                 , '00000000000' Banxico_3 ");
		stringSqlQuery.append("                 , substr(nvl(tc.descripcion, 'CALLE') ");
		stringSqlQuery.append("                   ||' '|| d.calle ");
		stringSqlQuery.append("                   ||' '|| d.numero_ext ");
		stringSqlQuery.append("                   ||' '|| d.numero_int, 1, 40) Direccion_1 ");
		stringSqlQuery.append("                 ,  case when length(nvl(tc.descripcion, 'CALLE') ");
		stringSqlQuery.append("                                       ||' '|| d.calle ");
		stringSqlQuery.append("                                       ||' '|| d.numero_ext ");
		stringSqlQuery.append("                                       ||' '|| d.numero_int) > 40 ");
		stringSqlQuery.append("                       then substr(nvl(tc.descripcion, 'CALLE') ");
		stringSqlQuery.append("                                       ||' '|| d.calle ");
		stringSqlQuery.append("                                       ||' '|| d.numero_ext ");
		stringSqlQuery.append("                                       ||' '|| d.numero_int, 41, 40) ");
		stringSqlQuery.append("                       else ' ' ");
		stringSqlQuery.append("                     end Direccion_2 ");
		//stringSqlQuery.append("                 , d.colonia ");
		stringSqlQuery.append("                 , case when nvl(FMATF_F_ES_NUMERICO(d.colonia), 0) = 0 then d.colonia else z.asenta end Colonia ");
		stringSqlQuery.append("                 , cc.descripcion Municipio ");
		stringSqlQuery.append("                 ,  ' ' Ciudad ");
		stringSqlQuery.append("                 ,  e.abreviatura Estado ");
		stringSqlQuery.append("                 , d.cp ");
		stringSqlQuery.append("                 , ' ' Telefono ");
		stringSqlQuery.append("                 , ' ' Extension ");
		stringSqlQuery.append("                 , ' ' Fax ");
		stringSqlQuery.append("                 , '1' Tipo_Cliente ");
		
		stringSqlQuery.append("                 , ' ' Estado_Pais ");
		stringSqlQuery.append("                 , 'MX' Pais_Origen_Domicilio ");
		stringSqlQuery.append("                 , '00000000' Clave_Consolidacion ");
		
		stringSqlQuery.append("                 , ' ' Filler_EM ");
		stringSqlQuery.append("                 ,  '000000' num_experien ");
		stringSqlQuery.append("                 ,  o.numero_contrato ");
		stringSqlQuery.append("                 ,  so.descripcion ");
		stringSqlQuery.append("                 ,  ' ' contrato_ant ");
		stringSqlQuery.append("                 ,  o.fecha_firma fecha_apertura ");
		stringSqlQuery.append("                 , c.plazo plazo  ");
		stringSqlQuery.append("                 , '6270' tipo_credito ");
		stringSqlQuery.append("                 , mf.monto saldo_inicial ");
		stringSqlQuery.append("                 , '001' moneda ");
		stringSqlQuery.append("                 , c.plazo numero_pagos ");
		stringSqlQuery.append("                 , '00030' frecuencia ");
		stringSqlQuery.append("                 , o.mensualidad importe_pagos  ");
		stringSqlQuery.append("                 , ccd.fecha_cobro fec_ultimo_cobro ");
		stringSqlQuery.append("                 , cast(Null as date) fecha_reestructura ");
		stringSqlQuery.append("                 , 0 pago_efectivo ");
		stringSqlQuery.append("                 , case when rim.cve_status = 9  ");
		stringSqlQuery.append("                            or rim.saldo_pendiente <= 0 ");
		stringSqlQuery.append("                       then ccd.fecha_cobro ");
		stringSqlQuery.append("                       else null ");
		stringSqlQuery.append("                     end fecha_liquidacion ");
		stringSqlQuery.append("                 , 0 monto_quita ");
		stringSqlQuery.append("                 , 0 monto_dacion ");
		stringSqlQuery.append("                 , 0 monto_quebranto ");
		stringSqlQuery.append("                 , '  ' Clave_observacion ");
		stringSqlQuery.append("                 , ' ' Especiales ");
		stringSqlQuery.append(" 				, fmatf_f_primera_incidencia (o.id_oper, 5, TO_DATE('"+fecha+"','DDMMRRRR')) fec_primer_inc ");
		
		stringSqlQuery.append(" 				, CASE WHEN po.cve_status IN (9,18,21) THEN 0 ELSE "); 
		stringSqlQuery.append(" 				  CASE WHEN NOT po.cve_status IN (9, 18, 21) AND nvl(sdo.capital,0) > 0 AND nvl(sdo.capital,0) > nvl(rim.saldo_pendiente,0) "); 
		stringSqlQuery.append(" 				  THEN nvl(cast(rim.saldo_pendiente as integer),0)  ");
//		stringSqlQuery.append(" 				, CASE WHEN po.cve_status IN (9,18,21) THEN 0 ELSE "); 
//		stringSqlQuery.append(" 				  CASE WHEN NOT po.cve_status IN (9, 18, 21) AND nvl(eprc.saldo_capital,0) > 0 "); 
//		stringSqlQuery.append(" 				  THEN nvl(eprc.saldo_capital,0)  ");		
		
		stringSqlQuery.append(" 				  else nvl(cast(sdo.capital as integer),0) END  ");
		stringSqlQuery.append(" 				  END saldo_insoluto_prin ");
        stringSqlQuery.append("					, rim.deuda_contraida monto_credito_origen ");
        stringSqlQuery.append("					, 0 fec_ing_cv ");
        stringSqlQuery.append("					,DECODE (g.id_rol, 1, '001', '002') tipo_respon ");
		stringSqlQuery.append("                 , ' ' Filler_CR ");
		//stringSqlQuery.append("                 , case when rim.saldo_vencido > 0 ");
		//stringSqlQuery.append("                       then rim.dias_ria ");
		//stringSqlQuery.append("                       else 0 ");
		//stringSqlQuery.append("                     end dias_vencimiento ");
		stringSqlQuery.append("					, datr.dias_vencimiento ");
		
		stringSqlQuery.append("                 , case when not rim.cve_status = 9  ");
		stringSqlQuery.append("                           and cast(rim.saldo_pendiente as integer) > 0 ");
		stringSqlQuery.append("                           then nvl(cast(rim.saldo_pendiente as integer), 0) ");
		stringSqlQuery.append("                          else 0 ");
		stringSqlQuery.append("                     end cantidad ");

		stringSqlQuery.append("                 , case when not rim.cve_status = 9  ");
		stringSqlQuery.append("                           and cast(rim.interes as integer) > 0 ");
		stringSqlQuery.append("                           then nvl(cast(rim.interes as integer), 0) ");
		stringSqlQuery.append("                          else 0 ");
		stringSqlQuery.append("                     end interes ");
		
		stringSqlQuery.append("                 , ' '  Filler_DE ");
		stringSqlQuery.append("           from ( SELECT DISTINCT(ca.id_oper) id_oper ");
		stringSqlQuery.append("                   FROM cobros_amortizacion ca ");
		stringSqlQuery.append("                   INNER JOIN det_cobros dc ");
		stringSqlQuery.append("                       ON dc.id_det_cobro = ca.id_det_cobro ");
		stringSqlQuery.append("                   inner join cat_tipo_aplicacion_cobro cat ");
		stringSqlQuery.append("                       on cat.id_tipo_aplicacion_cobro = dc.id_tipo_aplicacion_cobro ");
		stringSqlQuery.append("                   WHERE TRUNC(dc.FECHA_APLICACION) = TO_DATE('"+fecha+"','DDMMRRRR') ");
		stringSqlQuery.append("                     AND dc.id_tipo_aplicacion_cobro in (1,2, 3,4,5,6,11,12)  ");
		stringSqlQuery.append("                   UNION ");
		stringSqlQuery.append("                  SELECT DISTINCT(ac.id_oper) id_oper ");
		stringSqlQuery.append("                   FROM det_cobros dc ");
		stringSqlQuery.append("                   INNER JOIN asientos_contables ac ");
		stringSqlQuery.append("                       ON dc.id_det_cobro = ac.referencia ");
		stringSqlQuery.append("                   INNER JOIN contabilidad c ");
		stringSqlQuery.append("                       ON ac.id_contabilidad = c.id_contabilidad ");
		stringSqlQuery.append("                   where dc.id_tipo_aplicacion_cobro = 13  ");
		stringSqlQuery.append("                     AND TRUNC(c.fecha_contable) = TO_DATE('"+fecha+"','DDMMRRRR')           ");
		stringSqlQuery.append("                 ) op_cob ");
		stringSqlQuery.append("            inner join operaciones o ");
		stringSqlQuery.append("             on o.id_oper = op_cob.id_oper ");
		stringSqlQuery.append("            inner join prospecto_operaciones po ");
		stringSqlQuery.append("             on o.id_pros_oper = po.id_pros_oper ");

		stringSqlQuery.append("  inner join ( ");
		stringSqlQuery.append("		    select id_rol, id_pros_oper, id_persona ");
		stringSqlQuery.append("		    from prospecto ");
		stringSqlQuery.append("		    where tipo_accesorio in (4) and status_activo ='S' and id_rol in (1,2,6) ");
		stringSqlQuery.append("		  ) g on g.id_pros_oper = o.id_pros_oper		");
		
		stringSqlQuery.append("      inner join( ");
		stringSqlQuery.append("          select pp.id_pros_oper, f.paterno, f.materno, f.nombre, oo.id_tipo_cartera, f.actividad_empresarial, f.cve_clave_banxico ");
		stringSqlQuery.append("          from operaciones oo ");
		stringSqlQuery.append("          inner join prospecto_operaciones po on po.id_pros_oper = oo.id_pros_oper ");
		stringSqlQuery.append("          inner join prospecto pp on pp.id_pros_oper = po.id_pros_oper ");
		stringSqlQuery.append("          inner join fisicas f on f.id_persona = pp.id_persona ");
		stringSqlQuery.append("          where pp.tipo_accesorio = 4 and pp.id_rol = 1 and pp.status_activo = 'S' and f.actividad_empresarial = 1 and oo.id_tipo_cartera = 2 ");
		stringSqlQuery.append("          and oo.id_propietario = 1 and po.cve_status IN ( 7, 8, 9, 10, 18, 19, 20, 21, 22, 23, 58) ");
		stringSqlQuery.append("      ) fae on fae.id_pros_oper = o.id_pros_oper ");		
		
		stringSqlQuery.append("            left join vw_pros_vehiculo_cotizacion vc ");
		stringSqlQuery.append("             on o.id_pros_oper = vc.id_pros_oper ");
		stringSqlQuery.append("            left join cotizaciones c ");
		stringSqlQuery.append("             on vc.id_cotizacion = c.id_cotizacion ");
		stringSqlQuery.append("            inner join vw_monto_financiado mf ");
		stringSqlQuery.append("             on o.id_pros_oper = mf.id_pros_oper ");
//		stringSqlQuery.append("            inner join prospecto p ");
//		stringSqlQuery.append("             on po.id_pros_oper = p.id_pros_oper ");
//		stringSqlQuery.append("            inner join prospectos_morales prm  ");
//		stringSqlQuery.append("             on p.id_accesorio = prm.id_pros_moral ");
//		stringSqlQuery.append("              and p.tipo_accesorio = 9  ");
//		stringSqlQuery.append("              and p.status_activo = 'S' ");
//		stringSqlQuery.append("              and p.id_rol = 1  ");
		stringSqlQuery.append("            inner join prospecto p1  ");
		stringSqlQuery.append("             on po.id_pros_oper = p1.id_pros_oper ");
		stringSqlQuery.append("            inner join domicilios d ");
		stringSqlQuery.append("             on p1.id_accesorio = d.id_domicilio ");
		stringSqlQuery.append("              and p1.tipo_accesorio = 1  ");
		stringSqlQuery.append("              and p1.status_activo = 'S' ");
		stringSqlQuery.append("              and p1.id_rol = 1  ");
		stringSqlQuery.append("            left join cp z on z.cp = d.cp and z.id_cp = FMATF_F_ES_NUMERICO(d.colonia) ");
		stringSqlQuery.append("            left outer join cat_tipos_calle tc ");
		stringSqlQuery.append("             on d.cve_tipo_calle = tc.cve_tipo_calle ");
		stringSqlQuery.append("            inner join cat_ciudades cc ");
		stringSqlQuery.append("             on d.cve_ciudad = cc.cve_ciudad ");
		stringSqlQuery.append("            inner join cat_estados e ");
		stringSqlQuery.append("             on cc.cve_estado = e.cve_estado ");
		stringSqlQuery.append("            inner join prospecto p2 ");
		stringSqlQuery.append("             on po.id_pros_oper = p2.id_pros_oper ");
		stringSqlQuery.append("            inner join inf_economica_fisica iem  ");
		stringSqlQuery.append("             on p2.id_accesorio = iem.id_ief ");
		stringSqlQuery.append("              and p2.tipo_accesorio = 6  ");
		stringSqlQuery.append("              and p2.status_activo = 'S' ");
		stringSqlQuery.append("              and p2.id_rol = 1  ");
		stringSqlQuery.append("            left outer join cat_claves_banxico ccb ");
		stringSqlQuery.append("             on ccb.cve_clave_banxico = fae.cve_clave_banxico ");
//		stringSqlQuery.append("            left join VW_SALDOS_EPRC eprc on eprc.id_oper = o.id_oper ");
		
		stringSqlQuery.append(" left join ( ");
		stringSqlQuery.append(" 	select ac.id_oper ");
		stringSqlQuery.append(" 	, sum(nvl(case when ac.id_cuenta in (13120200,13533200,13120100,13530300) then case ac.naturaleza when 'C' then -ac.importe else ac.importe  end else 0 end,0)) capital ");
		stringSqlQuery.append(" 	, sum(nvl(case when ac.id_cuenta in (13190500,13720200,13190800,13720100) then case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe  end else 0 end,0)) interes ");
		stringSqlQuery.append(" 	, sum(nvl(case when ac.id_cuenta = 14080200 then case when ac.naturaleza = 'D' then ac.importe else -1 * ac.importe end else 0 end,0))  comision                                ");
		stringSqlQuery.append(" 	from contabilidad co ");
		stringSqlQuery.append(" 	inner join asientos_contables ac on co.id_contabilidad = ac.id_contabilidad           ");
		stringSqlQuery.append(" 	where ac.id_cuenta in (14080200,13120200,13533200,13120100,13530300,13190500,13720200,13190800,13720100)  ");
		stringSqlQuery.append(" 	and co.id_periodo <= "+periodo+" ");
		stringSqlQuery.append(" 	group by ac.id_oper       ");
		stringSqlQuery.append(" ) sdo on o.id_oper = sdo.id_oper ");	
		
		stringSqlQuery.append("			   left join fmatf_t_calificacion_cartera cac on cac.id_oper = o.id_oper and cac.id_periodo = "+periodo+" ");	
		
		stringSqlQuery.append("            left outer join ( ");
		stringSqlQuery.append("                             select o.id_oper,max(c.fecha_cobro) fecha_cobro ");
		stringSqlQuery.append("                                from operaciones o ");
		stringSqlQuery.append("                                inner join cobros_amortizacion ca ");
		stringSqlQuery.append("                                  on o.id_oper = ca.id_oper ");
		stringSqlQuery.append("                                inner join amortizaciones a ");
		stringSqlQuery.append("                                  on ca.id_oper = a.id_oper ");
		stringSqlQuery.append("                                  and ca.numero_recibo = a.numero_recibo ");
		stringSqlQuery.append("                                inner join det_cobros dc ");
		stringSqlQuery.append("                                  on dc.id_det_cobro = ca.id_det_cobro ");
		stringSqlQuery.append("                                inner join cobros c ");
		stringSqlQuery.append("                                    on dc.id_cobro = c.id_cobro								    ");
		stringSqlQuery.append("                                where c.fecha_cobro <= TO_DATE('"+fecha+"','DDMMRRRR') ");
		if(id_propietario.equals("1")){
			stringSqlQuery.append("                                 and o.id_propietario = 1 ");
		}else if(id_propietario.equals("2")){
			stringSqlQuery.append("                                 and o.id_propietario between 2 and 79 ");
		}else if(id_propietario.equals("80")){
			stringSqlQuery.append("                                 and o.id_propietario = 80 ");
		}else{
			stringSqlQuery.append("                                 and o.id_propietario = 100 ");
		}
		stringSqlQuery.append("                            group by o.id_oper ");
		stringSqlQuery.append("                            ) ccd ");
		stringSqlQuery.append("               on o.id_oper = ccd.id_oper ");
		stringSqlQuery.append("            left outer join(select cim.id_oper ");
		stringSqlQuery.append("                                 , cim.dias_ria ");
		stringSqlQuery.append(" 								, cim.interes ");
		stringSqlQuery.append("									, cim.deuda_contraida ");
		
		stringSqlQuery.append("                                 , CASE WHEN nvl(cim.dias_ria,0) <= 0 ");
		stringSqlQuery.append("                                           AND cim.saldo_pendiente <= 0 ");
		stringSqlQuery.append("                                           AND cim.saldo_vencido <= 0 ");
		stringSqlQuery.append("                                        THEN 9  ");
		stringSqlQuery.append("                                        WHEN cim.dias_ria < 90 ");
		stringSqlQuery.append("                                           THEN 7  ");
		stringSqlQuery.append("                                        WHEN cim.dias_ria >= 90 ");
		stringSqlQuery.append("                                           THEN 8  ");
		stringSqlQuery.append("                                   END cve_status ");
		stringSqlQuery.append("                                 , cim.saldo_pendiente ");
		stringSqlQuery.append("                                 , cim.saldo_vencido ");
		stringSqlQuery.append("                             from (select t.id_oper ");
		stringSqlQuery.append("                                        , to_char(max(t.fecha_fin), 'rrrrmm') ultimo_pago ");
		stringSqlQuery.append("										   , sum(t.interes) interes ");
//		stringSqlQuery.append("									       , sum(t.amortizacion + t.extra + t.interes + t.iva) deuda_contraida ");
		stringSqlQuery.append("									       , sum(t.amortizacion + t.extra + t.iva) deuda_contraida ");
//		stringSqlQuery.append("                                        , nvl(sum(t.amortizacion + t.extra + t.interes + t.iva), 0) ");
//		stringSqlQuery.append("                                            - sum(t.pago_capital + t.pago_interes + t.pago_iva) saldo_pendiente ");
		stringSqlQuery.append("                                        , nvl(sum(t.amortizacion + t.extra + t.iva), 0) ");
		stringSqlQuery.append("                                            - sum(t.pago_capital + t.pago_iva) saldo_pendiente ");		
		stringSqlQuery.append("                                        , sum(case when (t.desc_status_recibo = 'Impagado' ");
		stringSqlQuery.append("                                                     or t.desc_status_recibo = 'Parcial') ");
		stringSqlQuery.append("                                                    and t.fecha_fin < TO_DATE('"+fecha+"','DDMMRRRR')												    ");
		stringSqlQuery.append("                                                   then (t.amortizacion ");
		stringSqlQuery.append("                                                       + t.extra ");
		stringSqlQuery.append("                                                       + t.interes ");
		stringSqlQuery.append("                                                       + t.iva)  ");
		stringSqlQuery.append("                                                      - (t.pago_capital ");
		stringSqlQuery.append("                                                       + t.pago_interes ");
		stringSqlQuery.append("                                                       + t.pago_iva)  ");
		stringSqlQuery.append("                                                   else 0 ");
		stringSqlQuery.append("                                                 end) saldo_vencido ");
		stringSqlQuery.append("                                        ,   TO_DATE('"+fecha+"','DDMMRRRR')									    ");
		stringSqlQuery.append("                                          - min(case when (t.desc_status_recibo = 'Impagado' ");
		stringSqlQuery.append("                                                       or t.desc_status_recibo = 'Parcial')													   ");
		stringSqlQuery.append("                                                      and t.fecha_fin < TO_DATE('"+fecha+"','DDMMRRRR') ");
		stringSqlQuery.append("                                                       then t.fecha_fin ");
		stringSqlQuery.append("                                                       else case when t.desc_status_recibo = '-' ");
		stringSqlQuery.append("                                                                      then t.fecha_fin																	  ");
		stringSqlQuery.append("                                                                      else TO_DATE('"+fecha+"','DDMMRRRR') ");
		stringSqlQuery.append("                                                                 end ");
		stringSqlQuery.append("                                                     end ");
		stringSqlQuery.append("                                               ) dias_ria ");
		stringSqlQuery.append("                                     from (select a.id_oper, ");
		stringSqlQuery.append("                                                 a.fecha_fin, ");
		stringSqlQuery.append("                                                 a.amortizacion, ");
		stringSqlQuery.append("                                                 a.extra, ");
		stringSqlQuery.append("                                                 a.interes, ");
		stringSqlQuery.append("                                                 a.iva, ");
		stringSqlQuery.append("                                                 nvl(cca.Pago_Capital, 0) Pago_Capital, ");
		stringSqlQuery.append("                                                 nvl(Pago_Interes, 0) Pago_Interes, ");
		stringSqlQuery.append("                                                 nvl(Pago_IVA, 0) Pago_IVA, ");
		stringSqlQuery.append("                                                 case when (a.amortizacion + a.iva + a.interes + a.extra) <= nvl(Pago_Nominal, 0) ");
		stringSqlQuery.append("                                                   then 'Pagado' ");
		stringSqlQuery.append("                                                   else ");
		stringSqlQuery.append("                                                     case when nvl(Pago_Nominal, 0) > 0 ");
		stringSqlQuery.append("                                                     then 'Parcial' ");
		stringSqlQuery.append("                                                     else ");
		stringSqlQuery.append("                                                       case when a.fecha_fin + 1 <= TO_DATE('"+fecha+"','DDMMRRRR')													   ");
		stringSqlQuery.append("                                                       then 'Impagado' ");
		stringSqlQuery.append("                                                       else '-' ");
		stringSqlQuery.append("                                                       end ");
		stringSqlQuery.append("                                                     end ");
		stringSqlQuery.append("                                                   end desc_status_recibo ");
		stringSqlQuery.append("                                               from amortizaciones a ");
		stringSqlQuery.append("                                               left outer join ( ");
		stringSqlQuery.append("                                                                 select ca.id_oper ");
		stringSqlQuery.append("                                                                      , ca.numero_recibo ");
		stringSqlQuery.append("                                                                      , sum(ca.amortizacion) Pago_Capital ");
		stringSqlQuery.append("                                                                      , sum(ca.interes) Pago_Interes ");
		stringSqlQuery.append("                                                                      , sum(ca.iva) Pago_IVA ");
		stringSqlQuery.append("                                                                      , sum(ca.amortizacion + ca.interes + ca.iva) Pago_Nominal ");
		stringSqlQuery.append("                                                                 from det_cobros dc ");
		stringSqlQuery.append("                                                                   inner join cobros_amortizacion ca ");
		stringSqlQuery.append("                                                                     on dc.id_det_cobro = ca.id_det_cobro																	 ");
		stringSqlQuery.append("                                                                 where TRUNC(dc.FECHA_APLICACION) <= TO_DATE('"+fecha+"','DDMMRRRR') ");
		stringSqlQuery.append("                                                                 group by ca.id_oper ");
		stringSqlQuery.append("                                                                        , ca.numero_recibo ");
		stringSqlQuery.append("                                                                ) cca ");
		stringSqlQuery.append("                                                  on a.id_oper = cca.id_oper ");
		stringSqlQuery.append("                                                  and a.numero_recibo = cca.numero_recibo ");
		stringSqlQuery.append("                                               order by a.id_oper, a.numero_recibo) t ");
		stringSqlQuery.append("                              group by t.id_oper) cim) rim ");
		stringSqlQuery.append("                on o.id_oper = rim.id_oper ");
		stringSqlQuery.append("            inner join cat_status_operacion so ");
		stringSqlQuery.append("               on rim.cve_status = so.cve_status ");
		
		stringSqlQuery.append("              left join( ");
		stringSqlQuery.append("              SELECT opers.id_oper, "); 
		stringSqlQuery.append("              CASE WHEN ria.meses_atraso = 0 THEN 0 ELSE trunc(:fechaConsulta) - ria.fecha_vencimiento_pago + 1 END dias_vencimiento ");
		stringSqlQuery.append("              from operaciones opers  ");
		stringSqlQuery.append("              		inner join prospecto_operaciones po on po.id_pros_oper = opers.id_pros_oper "); 
		stringSqlQuery.append("              		inner join FMATF_T_CAT_TIPOS_CARTERA tc on tc.id_tipo_cartera = opers.id_tipo_cartera "); 
		stringSqlQuery.append("              left outer join (SELECT a.id_oper ");
		stringSqlQuery.append("              		                 ,max(cobros_a.ultima_fecha_cobro) ultima_fecha_cobro ");  
		stringSqlQuery.append("                                      ,min(case when  ROUND(NVL(cobros_a.importe,0),2) < ROUND(NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0),2) and MONTHS_BETWEEN(add_months(trunc(:fechaConsulta),1),a.fecha_fin) > 0 ");   
		stringSqlQuery.append("              		                 then a.fecha_fin else add_months(trunc(:fechaConsulta),-1) end)+1 fecha_vencimiento_pago  ");
		stringSqlQuery.append("              		                 ,max(case when  ROUND(NVL(cobros_a.importe,0),2) < ROUND(NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0),2) and MONTHS_BETWEEN(add_months(trunc(:fechaConsulta),1),a.fecha_fin) > 0 ");   
		stringSqlQuery.append("              		                 then MONTHS_BETWEEN(trunc(:fechaConsulta),a.fecha_fin) else 0 end) meses_atraso  ");
		stringSqlQuery.append("              		                 ,max( CASE WHEN a.NUMERO_RECIBO = 1 THEN add_months(a.FECHA_FIN+1,-1) END) fecha_inicio ");   
		stringSqlQuery.append("		                                 ,max( CASE WHEN a.NUMERO_RECIBO = 1 THEN a.FECHA_FIN + 1 END) primer_exigible  ");
		stringSqlQuery.append("		                                 ,max( CASE WHEN a.NUMERO_RECIBO = 1 THEN a.INSOLUTO END) insoluto_inicial  ");
		stringSqlQuery.append("             		                 ,sum (a.amortizacion + a.interes + a.iva + a.extra) ppa ");
		stringSqlQuery.append("		                 FROM amortizaciones a  ");
		stringSqlQuery.append("		                 LEFT OUTER JOIN (SELECT ca.id_oper ");  
		stringSqlQuery.append("		                                  ,ca.numero_recibo  ");
		stringSqlQuery.append("		                                  ,max(c.fecha_cobro) ultima_fecha_cobro ");  
		stringSqlQuery.append("		                                  ,SUM(NVL(ca.amortizacion,0)) cobro_amort_capital ");  
		stringSqlQuery.append("		                                  ,SUM(NVL(ca.interes,0)) cobro_amort_interes  ");
		stringSqlQuery.append("		                                  ,SUM(NVL(ca.iva,0)) cobro_amort_iva  ");
		stringSqlQuery.append("		                                  ,SUM(NVL(ca.amortizacion,0) + NVL(ca.interes,0) + NVL(ca.iva,0)) importe ");   
		stringSqlQuery.append("		                                  FROM cobros_amortizacion ca  ");
		stringSqlQuery.append("		                                  inner join det_cobros dc on ca.id_det_cobro = dc.id_det_cobro ");  
		stringSqlQuery.append("                                                inner join cobros c on dc.id_cobro = c.id_cobro and trunc(c.fecha_cobro) <= trunc(:fechaConsulta) ");  
		stringSqlQuery.append("                                                GROUP BY ca.id_oper, ca.numero_recibo  ");
		stringSqlQuery.append("              ) cobros_a ON a.id_oper = cobros_a.id_oper AND a.numero_recibo = cobros_a.numero_recibo ");   
		stringSqlQuery.append("                               group by a.id_oper "); 
		stringSqlQuery.append("              		                 ) ria  ");
		stringSqlQuery.append("              on opers.id_oper = ria.id_oper ");
		stringSqlQuery.append("              where opers.id_propietario in (:propietarios) and po.CVE_STATUS IN (7, 8, 19, 20, 23, 25) ");
		stringSqlQuery.append("              ) datr on datr.id_oper = o.id_oper ");	
		
		if(id_propietario.equals("1")){
			stringSqlQuery.append("        where o.id_propietario = 1) ");
		}else if(id_propietario.equals("2")){
			stringSqlQuery.append("        where o.id_propietario between 2 and 79) ");
		}else if(id_propietario.equals("80")){
			stringSqlQuery.append("        where o.id_propietario = 80) ");
		}else{
			stringSqlQuery.append("        where o.id_propietario = 100) ");
		}
		
		
		
		stringSqlQuery.append("        order by id_oper ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		// TODO Auto-generated method stub
		
	}
	

}
