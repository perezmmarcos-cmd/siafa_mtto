/**
 * 
 */
package finanmadrid.persistencia.filters.reportes;

import hildebrando.framework.util.FechaUtil;

import java.text.Format;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;

import org.apache.commons.lang.ArrayUtils;
import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlBuroDiarioFisicaSumatoriaIntf;
import finanmadrid.persistencia.pojo.SqlBuroDiarioIntf;

/**
 * 
 * 
 * @author amarroqu
 *
 */
public class RptBuroDiarioFisicas2SqlFilter extends SqlFilter {

	private String fecha;
	private String id_propietario;
	private Long periodo;
	private String fechaPeriodo;
	private Date fechaFinPeriodo = null;
	private String finPeriodo = null;
	private SqlBuroDiarioFisicaSumatoriaIntf sumatoria;
	
	public RptBuroDiarioFisicas2SqlFilter(final String fecha, final String id_propietario, final Long periodo, final String fechaPeriodo, final SqlBuroDiarioFisicaSumatoriaIntf sumatoria){
		this.id_propietario = id_propietario;
		this.fecha = fecha;
		this.periodo = periodo;
		this.fechaPeriodo = fechaPeriodo;
		this.sumatoria = sumatoria;
	}

	



	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append("               select id_oper, ");
		stringSqlQuery.append("               :periodo id_periodo, ");
		stringSqlQuery.append("               f_format_buro(paterno, 'PN') || f_format_buro(materno, '00') || ");
		stringSqlQuery.append("               f_format_buro(nombre_1, '02') || f_format_buro(nombre_2, '03') || ");
		stringSqlQuery.append("               f_format_buro(to_char(fecha_nacimiento, 'ddmmrrrr'), '04') || ");
		stringSqlQuery.append("               f_format_buro(rfc, '05') || f_format_buro(nacionalidad, '08') || ");
		stringSqlQuery.append("               f_format_buro(cve_vivienda, '09') || ");
		stringSqlQuery.append("               f_format_buro(cve_edo_civil, '11') || f_format_buro(sexo, '12') || ");
		stringSqlQuery.append("               f_format_buro(to_char(dependientes, '00'), '17') || ");
		stringSqlQuery.append("               f_format_buro(to_char(fecha_defuncion, 'ddmmrrrr'), '20') || ");
		stringSqlQuery.append("               f_format_buro(defuncion, '21') || f_format_buro(direccion_1, 'PA') || ");
		stringSqlQuery.append("               f_format_buro(direccion_2, '00') || f_format_buro(colonia, '01') || ");
		stringSqlQuery.append("               f_format_buro(municipio, '02') || ");
		stringSqlQuery.append("               f_format_buro(ciudad, '03') || f_format_buro(estado, '04') || ");
		stringSqlQuery.append("               f_format_buro(to_char(cp, '00000'), '05') || ");
		stringSqlQuery.append("               f_format_buro('MX', '12') || ");
		stringSqlQuery.append("               f_format_buro(empleo, 'PE') || f_format_buro(puesto, '10') || ");
		stringSqlQuery.append("               f_format_buro(to_char(fecha_contrato_actual, 'ddmmrrrr'), '11') || ");
		stringSqlQuery.append("               f_format_buro(ingreso_fijo, '13') || ");
		stringSqlQuery.append("               f_format_buro('MX', '18') || ");
		stringSqlQuery.append("               f_format_buro('TL', 'TL') || ");
		stringSqlQuery.append("               f_format_buro(numero_buro, '01') || ");
		stringSqlQuery.append("               f_format_buro_sinTrim(nombre_buro, '02') || ");
		stringSqlQuery.append("               f_format_buro(numero_contrato, '04') || ");
		stringSqlQuery.append("               f_format_buro(tipo_respon, '05') || f_format_buro(tipo_cuenta, '06') || ");
		stringSqlQuery.append("               f_format_buro(tipo_contrato, '07') || ");
		stringSqlQuery.append("               f_format_buro(unidad_monetaria, '08') || f_format_buro(plazo, '10') || ");
		stringSqlQuery.append("               f_format_buro(frecuencia_pagos, '11') || ");
		stringSqlQuery.append("               f_format_buro(cast(mensualidad_actual as integer), '12') || ");
		stringSqlQuery.append("               f_format_buro(to_char(fecha_firma, 'ddmmrrrr'), '13') || ");
		stringSqlQuery.append("               f_format_buro(to_char(ultimo_cobro, 'ddmmrrrr'), '14') || ");
		stringSqlQuery.append("               f_format_buro(to_char(ultima_disposicion, 'ddmmrrrr'), '15') || ");
		stringSqlQuery.append("               f_format_buro(to_char(fecha_cierre, 'ddmmrrrr'), '16') || ");
		stringSqlQuery.append("               f_format_buro(cast(adeudo_total as integer), '21') || ");
		stringSqlQuery.append("               f_format_buro(cast(saldo_pendiente as integer), '22') || ");
		stringSqlQuery.append("               f_format_buro(cast(limite_credito as integer), '23') || ");		
		stringSqlQuery.append("               f_format_buro(cast(saldo_vencido as integer), '24') || ");
		stringSqlQuery.append("               f_format_buro(recibos_pendientes, '25') || ");
		stringSqlQuery.append("               f_format_buro(to_char(mop_buro, '00'), '26') || ");
		stringSqlQuery.append("               f_format_buro(clave_observacion, '30') || ");		
		stringSqlQuery.append("               f_format_buro(to_char(fecha_incumplimiento, 'ddmmrrrr'), '43') || "); 
		stringSqlQuery.append("               f_format_buro(cast(saldo_insoluto_prin as integer), '44') || ");
		stringSqlQuery.append("               f_format_buro(cast(monto_ultimo_pago as integer), '45') || ");

		stringSqlQuery.append("               f_format_buro(cast(null as integer), '46') || ");
		stringSqlQuery.append("               f_format_buro(cast(null as integer), '47') || ");
		stringSqlQuery.append("               f_format_buro(to_char(mop_buro, '00'), '48') || ");
		stringSqlQuery.append("               f_format_buro(dias_atraso, '49') || ");
		
		stringSqlQuery.append("               f_format_buro(plazo_meses, '50') || ");
		stringSqlQuery.append("               f_format_buro(cast(monto_credito_origen as integer), '51') || ");
		
		stringSqlQuery.append("               f_format_buro(cast(null as integer), '52') || ");
		
		stringSqlQuery.append("               f_format_buro('FIN', '99') Linea ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("          from ( ");
		stringSqlQuery.append("              select op_cob.id_oper, ");
		stringSqlQuery.append("                       case when trim(f.Paterno) is null then 'NO PROPORCIONADO' else f.Paterno end paterno, ");
		stringSqlQuery.append("                       case when trim(f.materno) is null then 'NO PROPORCIONADO' else f.materno end materno, ");
		stringSqlQuery.append("                       case when instr(trim(f.nombre), ' ') = 0 then substr(f.nombre, 1, 26) else substr(trim(f.nombre), 1, instr(f.nombre, ' ')) end nombre_1, ");
		stringSqlQuery.append("                       case when instr(trim(f.nombre), ' ') = 0 then '' else substr(trim(f.nombre), instr(f.nombre, ' ') + 1, 26) end nombre_2, ");
		stringSqlQuery.append("                       f.fecha_nacimiento, ");
		stringSqlQuery.append("                       f.rfc, ");
		stringSqlQuery.append("                       case when pf.cve_nacionalidad = 1 then 'MX' else '' end nacionalidad, ");
		stringSqlQuery.append("                       case pf.cve_vivienda when 1 then '1'  ");
		stringSqlQuery.append("                                            when 2 then '1'  ");
		stringSqlQuery.append("                                            when 3 then '2'  ");
		stringSqlQuery.append("                                            else '3' end cve_vivienda, ");
		stringSqlQuery.append("                       case pf.cve_edo_civil when 1 then 'S'  ");
		stringSqlQuery.append("                                             when 2 then 'M'  ");
		stringSqlQuery.append("                                             when 3 then 'M' ");
		stringSqlQuery.append("                                             when 4 then 'W' ");
		stringSqlQuery.append("                                             when 5 then 'D' ");
		stringSqlQuery.append("                                             when 6 then 'M' ");
		stringSqlQuery.append("                                             when 7 then 'F' ");
		stringSqlQuery.append("                                             else 'S' end cve_edo_civil, ");
		stringSqlQuery.append("                       pf.sexo, ");
		stringSqlQuery.append("                       pf.dependientes, ");
		stringSqlQuery.append("                       cast(null as date) Fecha_Defuncion, ");
		stringSqlQuery.append("                       cast(null as date) Defuncion, ");
		stringSqlQuery.append("                       substr(nvl(tc.descripcion, 'CALLE') || ' ' || d.calle || ' ' || d.numero_ext || ' ' || d.numero_int, 1, 40) Direccion_1, ");
		stringSqlQuery.append("                       case when length(nvl(tc.descripcion, 'CALLE') || ' ' || d.calle || ' ' || d.numero_ext || ' ' || d.numero_int) > 40  ");
		stringSqlQuery.append("                            then substr(nvl(tc.descripcion, 'CALLE') || ' ' || d.calle || ' ' || d.numero_ext || ' ' || d.numero_int,41,40) ");
		stringSqlQuery.append("                            else '' ");
		stringSqlQuery.append("                            end Direccion_2, ");
		//stringSqlQuery.append("                       d.colonia, ");
		stringSqlQuery.append("                  	  case when nvl(FMATF_F_ES_NUMERICO(d.colonia), 0) = 0 then d.colonia else z.asenta end Colonia, ");		
		stringSqlQuery.append("                 	  z.municipio Municipio, ");		
		stringSqlQuery.append("                       c.descripcion Ciudad, ");
		stringSqlQuery.append("                       e.abreviatura Estado, ");
		stringSqlQuery.append("                       d.cp, ");
		stringSqlQuery.append("                       substr(em.nombre, 1, 40) Empleo, ");
		stringSqlQuery.append("                       case when not em.puesto is null then substr(em.puesto, 1, 30) else '' end Puesto, ");
		stringSqlQuery.append("                       case when not pf.contrato_actual is null then pf.contrato_actual else Null end fecha_contrato_actual, ");
		
		stringSqlQuery.append("                       CASE WHEN ie.ingreso_bruto >= ie.ingreso_fijo THEN replace(ie.ingreso_bruto + ie.otro_ingreso + ie.ingreso_bien_raiz,',','.') ");
		stringSqlQuery.append("                       ELSE replace(ie.ingreso_fijo + ie.otro_ingreso + ie.ingreso_bien_raiz,',','.') END ingreso_fijo, ");
		
		//stringSqlQuery.append("                       case when ie.ingreso_fijo > 0 then cast(ie.ingreso_fijo as integer) else Null end ingreso_fijo, ");
		stringSqlQuery.append("                       case when :propietario = 1 then 'AF24250001' when :propietario = 2 then 'BA15450001' when :propietario = 39 then 'BA30560001' when :propietario = 40 then 'BA30560001' else '0000000000' end Numero_Buro, ");
		stringSqlQuery.append("                       case when :propietario = 1 then 'FINANMADRID' when :propietario = 2 then 'CIBANCO' when :propietario = 39 then 'BANCOPPEL' when :propietario = 40 then 'BANCOPPEL' else 'FINANMADRID_Y_CIBANCO' end Nombre_Buro, ");
		stringSqlQuery.append("                       o.numero_contrato numero_contrato, ");
		stringSqlQuery.append("                       'I' Tipo_Respon, ");
		stringSqlQuery.append("                       'I' Tipo_Cuenta, ");
		stringSqlQuery.append("                       'AU' Tipo_Contrato, ");
		stringSqlQuery.append("                       'MX' Unidad_Monetaria, ");
		stringSqlQuery.append("                       c.plazo, ");
		stringSqlQuery.append("                       'M' Frecuencia_Pagos, ");
		stringSqlQuery.append("                       case when rim.cve_status = 9 then 0 else cast(o.mensualidad as integer) end Mensualidad_Actual, ");
		stringSqlQuery.append("                       o.fecha_firma, ");
		stringSqlQuery.append("                       case when not ccd.fecha_cobro is null then ccd.fecha_cobro else null end ultimo_cobro, ");
		stringSqlQuery.append("                       case when ccd.fecha_cobro is null then o.fecha_activacion else null end ultima_disposicion, ");
		stringSqlQuery.append("                       case when rim.cve_status = 9 then ccd.fecha_cobro else null end fecha_cierre, ");
		//stringSqlQuery.append("                       case when not rim.cve_status = 9 then rim.deuda_contraida else null ");
		stringSqlQuery.append("                       case when not rim.cve_status = 9 then mf.monto else null ");
		stringSqlQuery.append("                       end adeudo_total, ");
		//stringSqlQuery.append("                       case when not rim.cve_status = 9 and rim.saldo_pendiente > 0 then nvl(rim.saldo_pendiente, 0) else null ");
		//stringSqlQuery.append("                       end saldo_pendiente, ");
		stringSqlQuery.append("                       case when not rim.cve_status = 9 and cont.capital + cont.interes > 0 then nvl(cont.capital + cont.interes, 0) else 0 ");
		stringSqlQuery.append("                       end saldo_pendiente, ");
		stringSqlQuery.append("						  nvl(cast(va.auto + va.seguro_vida + va.seguro_auto + va.comision_apertura + va.localizador + va.garantia_extendida + va.accesorios + va.otros_gastos + va.asistencia_integral + va.garantia_estetica + va.plus_key + va.CERO_DEDUCIBLE as integer),0) limite_credito, ");
		stringSqlQuery.append("                       case when not rim.cve_status = 9 and nvl(rim.saldo_vencido, 0) > 100 then nvl(rim.saldo_vencido, 0) else 0 end saldo_vencido, ");
		//stringSqlQuery.append("                       case when not rim.cve_status = 9 and rim.saldo_pendiente > 0 then rim.recibos_impagados else Null end recibos_pendientes, ");
		stringSqlQuery.append("                       case when not rim.cve_status = 9 and cast(rim.saldo_pendiente as integer) > 0 and nvl(cast(rim.saldo_vencido as integer), 0) > 100 then ");
		stringSqlQuery.append("                       rim.recibos_impagados else 0 end recibos_pendientes, ");
		stringSqlQuery.append("                       case when not rim.cve_status = 9 and cast(rim.saldo_pendiente as integer) > 0 then nvl(cast(rim.saldo_pendiente as integer), 0) else null end saldo_pendiente_buro, ");
		stringSqlQuery.append("                       case when not rim.cve_status = 9 and nvl(cast(rim.saldo_vencido as integer), 0) > 100 then nvl(cast(rim.saldo_vencido as integer), 0) else 0 end saldo_vencido_buro, ");
		stringSqlQuery.append("                       case when not rim.cve_status = 9 and cast(rim.saldo_pendiente as integer) > 0 and nvl(cast(rim.saldo_vencido as integer), 0) > 0 then rim.recibos_impagados else Null end recibos_pendientes_buro, ");
		stringSqlQuery.append("                       case when cast(rim.saldo_pendiente as integer) > 0 and nvl(cast(rim.saldo_vencido as integer), 0) > 0 then ");
		stringSqlQuery.append("                          case ");
		stringSqlQuery.append("                            when not po.cve_status = 9 then ");
		stringSqlQuery.append("                             case ");
		stringSqlQuery.append("                               when datr.dias_atraso > 360 then ");
		stringSqlQuery.append("                                '96' ");
		stringSqlQuery.append("                               else ");
		stringSqlQuery.append("                                case ");
		stringSqlQuery.append("                                  when datr.dias_atraso >= 150 then ");
		stringSqlQuery.append("                                   '07' ");
		stringSqlQuery.append("                                  else ");
		stringSqlQuery.append("                                   case ");
		stringSqlQuery.append("                                     when datr.dias_atraso >= 120 then ");
		stringSqlQuery.append("                                      '06' ");
		stringSqlQuery.append("                                     else ");
		stringSqlQuery.append("                                      case ");
		stringSqlQuery.append("                                        when datr.dias_atraso >= 90 then ");
		stringSqlQuery.append("                                         '05' ");
		stringSqlQuery.append("                                        else ");
		stringSqlQuery.append("                                         case ");
		stringSqlQuery.append("                                           when datr.dias_atraso >= 60 then ");
		stringSqlQuery.append("                                            '04' ");
		stringSqlQuery.append("                                           else ");
		stringSqlQuery.append("                                            case ");
		stringSqlQuery.append("                                              when datr.dias_atraso >= 30 then ");
		stringSqlQuery.append("                                               '03' ");
		stringSqlQuery.append("                                              else ");
		stringSqlQuery.append("                                               case ");
		stringSqlQuery.append("                                                 when datr.dias_atraso >= 6 then ");
		stringSqlQuery.append("                                                  '02' ");
		stringSqlQuery.append("                                                 else ");
		stringSqlQuery.append("                                                  case ");
		stringSqlQuery.append("                                                    when datr.dias_atraso < 6 and datr.dias_atraso > 0 then ");
		stringSqlQuery.append("                                                     case ");
		stringSqlQuery.append("                                                       when nvl(rim.recibos_impagados, 0) > 0 then ");
		stringSqlQuery.append("                                                        '02' ");
		stringSqlQuery.append("                                                       else ");
		stringSqlQuery.append("                                                        case ");
		stringSqlQuery.append("                                                          when o.fecha_firma >= ");
		stringSqlQuery.append("                                                               add_months(trunc(:fechaConsulta), -1) - 7 then ");
		stringSqlQuery.append("                                                           '00' ");
		stringSqlQuery.append("                                                          else ");
		stringSqlQuery.append("                                                           '01' ");
		stringSqlQuery.append("                                                        end ");
		stringSqlQuery.append("                                                     end ");
		stringSqlQuery.append("                                                    else ");
		stringSqlQuery.append("                                                     '01' ");
		stringSqlQuery.append("                                                  end ");
		stringSqlQuery.append("                                               end ");
		stringSqlQuery.append("                                            end ");
		stringSqlQuery.append("                                         end ");
		stringSqlQuery.append("                                      end ");
		stringSqlQuery.append("                                   end ");
		stringSqlQuery.append("                                end ");
		stringSqlQuery.append("                             end ");
		stringSqlQuery.append("                            else ");
		stringSqlQuery.append("                             '00' ");
		stringSqlQuery.append("                          end ");
		stringSqlQuery.append("                         else ");
		stringSqlQuery.append("                          '01' ");
		stringSqlQuery.append("                  end MOP_buro, ");
		stringSqlQuery.append("                  cco.descripcion clave_observacion,           ");
		
		stringSqlQuery.append("                  fmatf_f_rpt_buro_valida_fisica (fmatf_f_primera_incidencia (o.id_oper, 5, :fechaFinPeriodo)) fecha_incumplimiento, ");
		stringSqlQuery.append("                  CASE WHEN po.cve_status IN (9,18,21) THEN 0 ELSE ");
		//stringSqlQuery.append("                     CASE WHEN NOT po.cve_status IN (9, 18, 21) AND nvl(eprc.saldo_capital,0) > 0 ");
		//stringSqlQuery.append("                     THEN nvl(eprc.saldo_capital,0) ");
		stringSqlQuery.append("                     CASE WHEN NOT po.cve_status IN (9, 18, 21) AND nvl(cont.capital,0) > 0 ");
		stringSqlQuery.append("                     THEN nvl(cont.capital,0) else 0 END END saldo_insoluto_prin, ");				
		//stringSqlQuery.append("                     else 0 END ");
		//stringSqlQuery.append("                  END saldo_insoluto_prin, ");
		stringSqlQuery.append("                  cob.cobro_recibido monto_ultimo_pago, ");
		stringSqlQuery.append("                  c.plazo plazo_meses, ");
		//stringSqlQuery.append("                  rim.deuda_contraida monto_credito_origen, ");
		stringSqlQuery.append("                  mf.monto monto_credito_origen, ");
		stringSqlQuery.append("                  datr.dias_atraso dias_atraso ");
		//stringSqlQuery.append("                  rim.dias_ria dias_atraso ");
		stringSqlQuery.append("                  from ( ");
		stringSqlQuery.append("                      SELECT DISTINCT (ca.id_oper) id_oper ");
		stringSqlQuery.append("                      FROM cobros_amortizacion ca ");
		stringSqlQuery.append("                      INNER JOIN det_cobros dc ON dc.id_det_cobro = ca.id_det_cobro AND dc.id_tipo_aplicacion_cobro in (1, 2, 3, 4, 5, 6, 11, 12)               ");
		stringSqlQuery.append("                      WHERE TRUNC(dc.FECHA_APLICACION) = trunc(:fechaConsulta)  ");
		stringSqlQuery.append("                      UNION ");
		stringSqlQuery.append("                      SELECT DISTINCT (ac.id_oper) id_oper ");
		stringSqlQuery.append("                      FROM det_cobros dc ");
		stringSqlQuery.append("                      INNER JOIN asientos_contables ac ON dc.id_det_cobro = ac.referencia ");
		stringSqlQuery.append("                      INNER JOIN contabilidad c ON ac.id_contabilidad = c.id_contabilidad AND TRUNC(c.fecha_contable) = trunc(:fechaConsulta) ");
		stringSqlQuery.append("                      where dc.id_tipo_aplicacion_cobro = 13  ");
		stringSqlQuery.append("                ) op_cob ");
		stringSqlQuery.append("                 inner join operaciones o on o.id_oper = op_cob.id_oper and o.id_propietario in (:propietarios) ");
		stringSqlQuery.append("                 inner join prospecto_operaciones po on o.id_pros_oper = po.id_pros_oper ");
		stringSqlQuery.append("                 inner join fisicas f on po.rfc = f.rfc ");
		stringSqlQuery.append("                 left join vw_pros_accesorios_financiados va on va.id_pros_oper = po.id_pros_oper ");
		stringSqlQuery.append("                 left join vw_pros_vehiculo_cotizacion vc on o.id_pros_oper = vc.id_pros_oper ");
		stringSqlQuery.append("                 left join cotizaciones c on vc.id_cotizacion = c.id_cotizacion ");
		stringSqlQuery.append("                 left join prospecto p on po.id_pros_oper = p.id_pros_oper and p.tipo_accesorio = 4 and p.status_activo = 'S' and p.id_rol = 1 ");
		stringSqlQuery.append("                 left join prospectos_fisicos pf on p.id_accesorio = pf.id_pros_fisico   ");
		stringSqlQuery.append("                 left join prospecto p1 on po.id_pros_oper = p1.id_pros_oper and p1.tipo_accesorio = 1 and p1.status_activo = 'S' and p1.id_rol = 1 ");
		stringSqlQuery.append("                 left join domicilios d on p1.id_accesorio = d.id_domicilio  ");
		stringSqlQuery.append("            		left join cp z on z.cp = d.cp and z.id_cp = FMATF_F_ES_NUMERICO(d.colonia) ");		
		stringSqlQuery.append("                 left join cat_tipos_calle tc on d.cve_tipo_calle = tc.cve_tipo_calle ");
		stringSqlQuery.append("                 left join cat_ciudades c on d.cve_ciudad = c.cve_ciudad ");
		stringSqlQuery.append("                 left join cat_estados e on c.cve_estado = e.cve_estado ");
		stringSqlQuery.append("                 left join prospecto p2 on po.id_pros_oper = p2.id_pros_oper and p2.tipo_accesorio = 3 and p2.status_activo = 'S' and p2.id_rol = 1 ");
		stringSqlQuery.append("                 left join empleos em on p2.id_accesorio = em.id_empleo  ");
		stringSqlQuery.append("                 left join prospecto p3 on po.id_pros_oper = p3.id_pros_oper and p3.tipo_accesorio = 6 and p3.status_activo = 'S' and p3.id_rol = 1 ");
		stringSqlQuery.append("                 left join inf_economica_fisica ie on p3.id_accesorio = ie.id_ief  ");
		
		//stringSqlQuery.append("                 left join VW_SALDOS_EPRC eprc on eprc.id_oper = o.id_oper ");
		stringSqlQuery.append("                 left join VW_MONTO_FINANCIADO mf on mf.id_pros_oper = po.id_pros_oper ");
		stringSqlQuery.append("                 left join (  ");
		stringSqlQuery.append("                 	select ca.id_oper, c.fecha_cobro, sum(ca.interes) + sum(ca.amortizacion) + sum(ca.iva) cobro_recibido  ");
		stringSqlQuery.append("                     from cobros_amortizacion ca ");
		stringSqlQuery.append("                     inner join det_cobros dc on ca.id_det_cobro = dc.id_det_cobro ");
		stringSqlQuery.append("                     inner join cobros c on dc.id_cobro = c.id_cobro ");
		
		stringSqlQuery.append("	                    inner join ( ");
		stringSqlQuery.append("	               				select ca.id_oper, ");
		stringSqlQuery.append("	                      			   max(c.fecha_cobro) fecha_cobro ");
		stringSqlQuery.append("	               				from cobros_amortizacion ca ");
		stringSqlQuery.append("	               				inner join det_cobros dc on ca.id_det_cobro = dc.id_det_cobro ");
		stringSqlQuery.append("	               				inner join cobros c on dc.id_cobro = c.id_cobro ");
		stringSqlQuery.append("                     		where c.fecha_cobro between LAST_DAY(ADD_MONTHS(:fechaConsulta,-1)) + 1 and :fechaConsulta - 1 ");
		stringSqlQuery.append("	               				group by ca.id_oper ");
		stringSqlQuery.append("	               				) cru on cru.id_oper = ca.id_oper and cru.fecha_cobro = c.fecha_cobro "); 		
		
		//stringSqlQuery.append("                     where c.fecha_cobro between add_months(:fechaConsulta +1, -1) and :fechaConsulta ");
		stringSqlQuery.append("                     where c.fecha_cobro between LAST_DAY(ADD_MONTHS(:fechaConsulta,-1)) + 1 and :fechaConsulta - 1 ");
		stringSqlQuery.append("                     group by ca.id_oper, c.fecha_cobro ");
		stringSqlQuery.append("                	) cob on cob.id_oper = o.id_oper ");
		
		stringSqlQuery.append("        left join( ");
		stringSqlQuery.append("        		select ac.id_oper ");  
		stringSqlQuery.append("        		, sum(nvl(case when ac.id_cuenta in (13120200,13533200,13120100,13530300) then case ac.naturaleza when 'C' then -ac.importe else ac.importe  end else 0 end,0)) capital ");  
		stringSqlQuery.append("        		, sum(nvl(case when ac.id_cuenta in (13190500,13720200,13190800,13720100) then case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe  end else 0 end,0)) interes "); 
		stringSqlQuery.append("        		, sum(nvl(case when ac.id_cuenta in (14080200,14080201) then case when ac.naturaleza = 'D' then ac.importe else -1 * ac.importe end else 0 end,0))  comision  ");
		stringSqlQuery.append("        		from contabilidad co ");  
		stringSqlQuery.append("        		left join asientos_contables ac on co.id_contabilidad = ac.id_contabilidad ");          
		stringSqlQuery.append("        		where ac.id_cuenta in (14080200,14080201,13120200,13533200,13120100,13530300,13190500,13720200,13190800,13720100,14010309) ");
		stringSqlQuery.append("        		group by ac.id_oper ");	
		stringSqlQuery.append("        ) cont on cont.id_oper = o.id_oper ");
		
		stringSqlQuery.append("                 left outer join ( ");
		stringSqlQuery.append("                       select o.id_oper, max(c.fecha_cobro) fecha_cobro ");
		stringSqlQuery.append("                       from operaciones o ");
		stringSqlQuery.append("                       inner join cobros_amortizacion ca on o.id_oper = ca.id_oper                ");
		stringSqlQuery.append("                       inner join det_cobros dc on dc.id_det_cobro = ca.id_det_cobro ");
		stringSqlQuery.append("                       inner join cobros c on dc.id_cobro = c.id_cobro AND c.fecha_cobro <= trunc(:fechaConsulta) ");
		
		stringSqlQuery.append("                       where o.id_propietario in (:propietarios) ");
		
//		if(id_propietario.equals("1")){
//			stringSqlQuery.append("                                 and o.id_propietario = 1 ");
//		}else if(id_propietario.equals("2")){
//			stringSqlQuery.append("                                 and o.id_propietario between 2 and 79 ");
//		}else if(id_propietario.equals("80")){
//			stringSqlQuery.append("                                 and o.id_propietario = 80 ");
//		}else{
//			stringSqlQuery.append("                                 and o.id_propietario = 100 ");
//		}	
		
		stringSqlQuery.append("                       group by o.id_oper ");
		stringSqlQuery.append("                ) ccd on o.id_oper = ccd.id_oper ");
		stringSqlQuery.append("                left outer join ( ");
		stringSqlQuery.append("                        select cim.id_oper,  ");
		stringSqlQuery.append("                        cim.dias_ria, ");
		stringSqlQuery.append("                         CASE WHEN nvl(cim.dias_ria, 0) <= 0 AND cim.saldo_pendiente <= 0 AND cim.saldo_vencido <= 0 THEN 9 ");
		stringSqlQuery.append("                              WHEN cim.dias_ria < 90 THEN 7 ");
		stringSqlQuery.append("                              WHEN cim.dias_ria >= 90 THEN 8 ");
		stringSqlQuery.append("                         END cve_status, ");
		stringSqlQuery.append("                         cim.deuda_contraida, ");
		stringSqlQuery.append("                         cim.saldo_pendiente, ");
		stringSqlQuery.append("                         cim.saldo_vencido, ");
		stringSqlQuery.append("                         cim.recibos_impagados ");
		stringSqlQuery.append("                          from (         ");
		stringSqlQuery.append("                                   select t.id_oper, ");
		//stringSqlQuery.append("                                   sum(t.amortizacion + t.extra + t.interes + t.iva) deuda_contraida, ");
		stringSqlQuery.append("                                   sum(t.amortizacion + t.extra + t.iva) deuda_contraida, ");
		//stringSqlQuery.append("                                   nvl(sum(t.amortizacion + t.extra + t.interes + t.iva),0) - ");
		//stringSqlQuery.append("                                   sum(t.pago_capital + t.pago_interes + t.pago_iva) saldo_pendiente, ");
		stringSqlQuery.append("                                   nvl(sum(t.amortizacion + t.extra + t.iva),0) - ");
		stringSqlQuery.append("                                   sum(t.pago_capital + t.pago_iva) saldo_pendiente, ");		
		stringSqlQuery.append("                                   sum(case ");
		stringSqlQuery.append("                                         when (t.desc_status_recibo = 'Impagado' or t.desc_status_recibo ='Parcial') and t.fecha_fin < trunc(:fechaConsulta)  ");
		stringSqlQuery.append("                                         then (t.amortizacion + t.extra + t.interes + t.iva) - (t.pago_capital + t.pago_interes + t.pago_iva) ");
		stringSqlQuery.append("                                         else 0 ");
		stringSqlQuery.append("                                         end) saldo_vencido, ");
		stringSqlQuery.append("                                   sum(case ");
		stringSqlQuery.append("                                         when (t.desc_status_recibo = 'Impagado' or t.desc_status_recibo = 'Parcial') and t.fecha_fin < trunc(:fechaConsulta) then 1 ");
		stringSqlQuery.append("                                         else 0 ");
		stringSqlQuery.append("                                         end) recibos_impagados, ");
		stringSqlQuery.append("                                   trunc(:fechaConsulta) - ");
		stringSqlQuery.append("                                   min(case when (t.desc_status_recibo = 'Impagado' or t.desc_status_recibo = 'Parcial') and t.fecha_fin < trunc(:fechaConsulta) then t.fecha_fin ");
		stringSqlQuery.append("                                            else ");
		stringSqlQuery.append("                                                  case when t.desc_status_recibo = '-' then t.fecha_fin else trunc(:fechaConsulta) end ");
		stringSqlQuery.append("                                            end) dias_ria ");
		stringSqlQuery.append("                              from ( ");
		stringSqlQuery.append("                                     select a.id_oper, a.fecha_fin, a.amortizacion, a.extra, a.interes, a.iva, ");
		stringSqlQuery.append("                                     nvl(cca.Pago_Capital, 0) Pago_Capital, ");
		stringSqlQuery.append("                                     nvl(Pago_Interes, 0) Pago_Interes, ");
		stringSqlQuery.append("                                     nvl(Pago_IVA, 0) Pago_IVA, ");
		stringSqlQuery.append("                                     case when (a.amortizacion + a.iva + a.interes + a.extra) <= nvl(Pago_Nominal, 0)  ");
		stringSqlQuery.append("                                          then 'Pagado' ");
		stringSqlQuery.append("                                          else ");
		stringSqlQuery.append("                                              case when nvl(Pago_Nominal, 0) > 0 then 'Parcial'  ");
		stringSqlQuery.append("                                                   else ");
		stringSqlQuery.append("                                                      case when a.fecha_fin + 1 <= trunc(:fechaConsulta) then 'Impagado' else '-' end ");
		stringSqlQuery.append("                                          end ");
		stringSqlQuery.append("                                     end desc_status_recibo ");
		stringSqlQuery.append("                                     from amortizaciones a ");
		stringSqlQuery.append("                                     left outer join ( ");
		stringSqlQuery.append("                                              select ca.id_oper, ca.numero_recibo, ");
		stringSqlQuery.append("                                              sum(ca.amortizacion) Pago_Capital, ");
		stringSqlQuery.append("                                              sum(ca.interes) Pago_Interes, ");
		stringSqlQuery.append("                                              sum(ca.iva) Pago_IVA, ");
		stringSqlQuery.append("                                              sum(ca.amortizacion + ca.interes + ca.iva) Pago_Nominal ");
		stringSqlQuery.append("                                              from det_cobros dc ");
		stringSqlQuery.append("                                              inner join cobros_amortizacion ca on dc.id_det_cobro = ca.id_det_cobro ");
		stringSqlQuery.append("                                              where TRUNC(dc.FECHA_APLICACION) <= trunc(:fechaConsulta) ");
		stringSqlQuery.append("                                              group by ca.id_oper, ca.numero_recibo ");
		stringSqlQuery.append("                                      ) cca on a.id_oper = cca.id_oper and a.numero_recibo = cca.numero_recibo ");
		stringSqlQuery.append("                                 ) t ");
		stringSqlQuery.append("                                 group by t.id_oper ");
		stringSqlQuery.append("                          ) cim ");
		stringSqlQuery.append("                    ) rim on o.id_oper = rim.id_oper ");
		stringSqlQuery.append("              left outer join cat_claves_observacion cco on cco.cve_status = rim.cve_status ");
		
		stringSqlQuery.append("              left join( ");
		stringSqlQuery.append("              SELECT opers.id_oper, "); 
		stringSqlQuery.append("              CASE WHEN ria.meses_atraso = 0 THEN 0 ELSE trunc(:fechaConsulta) - ria.fecha_vencimiento_pago + 1 END dias_atraso ");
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
		stringSqlQuery.append(" 	where (f.actividad_empresarial <> 1 or f.actividad_empresarial is null)");
		
		stringSqlQuery.append("        ) r ");		
		stringSqlQuery.append("        order by id_oper ");
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		try {
			fechaFinPeriodo = FechaUtil.obtenerFechaPeriodo(fechaPeriodo.toString());
		} catch (FinanMadridException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		Format formatter = new SimpleDateFormat("ddMMyyyy");
		finPeriodo = formatter.format(fechaFinPeriodo);
		query.setParameter("fechaFinPeriodo", Parser.mkDate(finPeriodo,"ddMMyyyy"));
		query.setParameter("periodo", periodo);
		query.setParameter("propietario", id_propietario);
		
		if(id_propietario.equals("39")) {
			query.setParameterList("propietarios", new Long[] {39L});
		}else if(id_propietario.equals("40")) {
			query.setParameterList("propietarios", new Long[] {40L});
		}else if(id_propietario.equals("2")) {
			Propietario propietario = Propietario.getById(Long.valueOf(id_propietario));
			Long[] props = propietario.getClavesCatalogo();
			Long[] propsn = Arrays.copyOf(props, props.length - 1);
			Long[] propsm = Arrays.copyOf(propsn, propsn.length - 1);
			query.setParameterList("propietarios", propsm);
		}else {
			Propietario propietario = Propietario.getById(Long.valueOf(id_propietario));
			query.setParameterList("propietarios", propietario.getClavesCatalogo());
		}		
		
/*		Propietario propietario = Propietario.getById(Long.valueOf(id_propietario));
		
		Long[] props = propietario.getClavesCatalogo();
		Long[] propsn = Arrays.copyOf(props, props.length - 1);
		Long[] propsm = Arrays.copyOf(propsn, propsn.length - 1);
		if(id_propietario.equals("2")) {
			query.setParameterList("propietarios", propsm);
		}else {
			query.setParameterList("propietarios", propietario.getClavesCatalogo());
		}
		
		query.setParameterList("propietarios", propietario.getClavesCatalogo()); */
		query.setParameter("fechaConsulta", Parser.mkDate(fecha,"ddMMyyyy"));
	}

	
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlBuroDiarioIntf.class);
	}
}
