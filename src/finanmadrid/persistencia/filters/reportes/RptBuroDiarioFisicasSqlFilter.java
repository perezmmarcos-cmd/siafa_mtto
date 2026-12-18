/**
 * 
 */
package finanmadrid.persistencia.filters.reportes;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlBuroDiarioFisicaSumatoriaIntf;
import finanmadrid.persistencia.pojo.SqlBuroDiarioIntf;

/**
 * 
 * 
 * @author amarroqu
 *
 */
public class RptBuroDiarioFisicasSqlFilter extends SqlFilter {

	private String fecha;
	private String id_propietario;
	private Long periodo;
	private SqlBuroDiarioFisicaSumatoriaIntf sumatoria;
	
	public RptBuroDiarioFisicasSqlFilter(final String fecha, final String id_propietario, final Long periodo, final SqlBuroDiarioFisicaSumatoriaIntf sumatoria){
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
		// TODO Auto-generated method stub
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		// TODO Auto-generated method stub
		
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append("   select id_oper ");
		stringSqlQuery.append("        , "+periodo+" id_periodo ");
		stringSqlQuery.append("        , f_format_buro(paterno, 'PN')|| ");
		stringSqlQuery.append("          f_format_buro(materno, '00')|| ");
		stringSqlQuery.append("          f_format_buro(nombre_1, '02')|| ");
		stringSqlQuery.append("          f_format_buro(nombre_2, '03')|| ");
		stringSqlQuery.append("          f_format_buro(to_char(fecha_nacimiento, 'ddmmrrrr'), '04')|| ");
		stringSqlQuery.append("          f_format_buro(rfc, '05')|| ");
		stringSqlQuery.append("          f_format_buro(nacionalidad, '08')|| ");
		stringSqlQuery.append("          f_format_buro(cve_vivienda, '09')|| ");
		stringSqlQuery.append("          f_format_buro(cve_edo_civil, '11')|| ");
		stringSqlQuery.append("          f_format_buro(sexo, '12')|| ");
		stringSqlQuery.append("          f_format_buro(to_char(dependientes, '00'), '17')|| ");
		stringSqlQuery.append("          f_format_buro(to_char(fecha_defuncion, 'ddmmrrrr'), '20')|| ");
		stringSqlQuery.append("          f_format_buro(defuncion, '21')|| ");
		stringSqlQuery.append("          f_format_buro(direccion_1, 'PA')|| ");
		stringSqlQuery.append("          f_format_buro(direccion_2, '00')|| ");
		stringSqlQuery.append("          f_format_buro(colonia, '01')|| ");
		stringSqlQuery.append("          f_format_buro(ciudad, '03')|| ");
		stringSqlQuery.append("          f_format_buro(estado, '04')|| ");
		stringSqlQuery.append("          f_format_buro(to_char(cp,'00000'), '05')|| ");
		stringSqlQuery.append("          f_format_buro(empleo, 'PE')|| ");
		stringSqlQuery.append("          f_format_buro(puesto, '10')|| ");
		stringSqlQuery.append("          f_format_buro(to_char(fecha_contrato_actual, 'ddmmrrrr'), '11')|| ");
		stringSqlQuery.append("          f_format_buro(ingreso_fijo, '13')|| ");
		stringSqlQuery.append("          f_format_buro('TL', 'TL')|| ");
		stringSqlQuery.append("          f_format_buro(numero_buro, '01')|| ");
		stringSqlQuery.append("          f_format_buro_sinTrim(nombre_buro, '02')|| ");
		stringSqlQuery.append("          f_format_buro(numero_contrato, '04')|| ");
		stringSqlQuery.append("          f_format_buro(tipo_respon, '05')|| ");
		stringSqlQuery.append("          f_format_buro(tipo_cuenta, '06')|| ");
		stringSqlQuery.append("          f_format_buro(tipo_contrato, '07')|| ");
		stringSqlQuery.append("          f_format_buro(unidad_monetaria, '08')|| ");
		stringSqlQuery.append("          f_format_buro(plazo, '10')|| ");
		stringSqlQuery.append("          f_format_buro(frecuencia_pagos, '11')|| ");
		stringSqlQuery.append("          f_format_buro(cast(mensualidad_actual as integer), '12')|| ");
		stringSqlQuery.append("          f_format_buro(to_char(fecha_firma, 'ddmmrrrr'), '13')|| ");
		stringSqlQuery.append("          f_format_buro(to_char(ultimo_cobro, 'ddmmrrrr'), '14')|| ");
		stringSqlQuery.append("          f_format_buro(to_char(ultima_disposicion, 'ddmmrrrr'), '15')|| ");
		stringSqlQuery.append("          f_format_buro(to_char(fecha_cierre, 'ddmmrrrr'), '16')|| ");
		stringSqlQuery.append("          f_format_buro(cast(adeudo_total as integer), '21')|| ");
		stringSqlQuery.append("          f_format_buro(cast(saldo_pendiente as integer), '22')|| ");
		stringSqlQuery.append("          f_format_buro(cast(saldo_vencido as integer), '24')|| ");
		stringSqlQuery.append("          f_format_buro(recibos_pendientes, '25')|| ");
		stringSqlQuery.append("          f_format_buro(to_char(mop_buro,'00'), '26')|| ");
		stringSqlQuery.append("          f_format_buro(clave_observacion, '30')|| ");
		stringSqlQuery.append("          f_format_buro('FIN', '99') Linea ");
		stringSqlQuery.append("    from( select op_cob.id_oper  ");
		stringSqlQuery.append("               , case when trim(f.Paterno) is null ");
		stringSqlQuery.append("                    then 'NO PROPORCIONADO' ");
		stringSqlQuery.append("                    else f.Paterno ");
		stringSqlQuery.append("                  end paterno ");
		stringSqlQuery.append("               , case when trim(f.materno) is null ");
		stringSqlQuery.append("                    then 'NO PROPORCIONADO' ");
		stringSqlQuery.append("                    else f.materno ");
		stringSqlQuery.append("                  end materno ");
		stringSqlQuery.append("               , case when instr(trim(f.nombre), ' ') = 0 ");
		stringSqlQuery.append("                    then substr(f.nombre, 1, 26) ");
		stringSqlQuery.append("                    else substr(trim(f.nombre), 1, instr(f.nombre, ' ')) ");
		stringSqlQuery.append("                  end nombre_1 ");
		stringSqlQuery.append("               , case when instr(trim(f.nombre), ' ') = 0 ");
		stringSqlQuery.append("                    then '' ");
		stringSqlQuery.append("                    else substr(trim(f.nombre), instr(f.nombre, ' ') + 1, 26) ");
		stringSqlQuery.append("                  end nombre_2 ");
		stringSqlQuery.append("               , f.fecha_nacimiento ");
		stringSqlQuery.append("               , f.rfc ");
		stringSqlQuery.append("               , case when pf.cve_nacionalidad = 1 ");
		stringSqlQuery.append("                    then 'MX' ");
		stringSqlQuery.append("                    else '' ");
		stringSqlQuery.append("                  end nacionalidad ");
		stringSqlQuery.append("               , case pf.cve_vivienda ");
		stringSqlQuery.append("                    when 1 then '1' ");
		stringSqlQuery.append("                    when 2 then '1' ");
		stringSqlQuery.append("                    when 3 then '2' ");
		stringSqlQuery.append("                    else '3' ");
		stringSqlQuery.append("                  end cve_vivienda ");
		stringSqlQuery.append("               , case pf.cve_edo_civil ");
		stringSqlQuery.append("                    when 1 then 'S' ");
		stringSqlQuery.append("                    when 2 then 'M' ");
		stringSqlQuery.append("                    when 3 then 'M' ");
		stringSqlQuery.append("                    when 4 then 'W' ");
		stringSqlQuery.append("                    when 5 then 'D' ");
		stringSqlQuery.append("                    when 6 then 'M' ");
		stringSqlQuery.append("                    when 7 then 'F' ");
		stringSqlQuery.append("                    else 'S' ");
		stringSqlQuery.append("                  end cve_edo_civil ");
		stringSqlQuery.append("               , pf.sexo ");
		stringSqlQuery.append("               , pf.dependientes ");
		stringSqlQuery.append("               , cast(null as date) Fecha_Defuncion ");
		stringSqlQuery.append("               , cast(null as date) Defuncion ");
		stringSqlQuery.append("               , substr(nvl(tc.descripcion, 'CALLE') ");
		stringSqlQuery.append("                       || ' ' || d.calle ");
		stringSqlQuery.append("                       || ' ' || d.numero_ext ");
		stringSqlQuery.append("                       || ' ' || d.numero_int, 1, 40) Direccion_1  ");
		stringSqlQuery.append("               , case when length(nvl(tc.descripcion, 'CALLE') ");
		stringSqlQuery.append("                       || ' ' || d.calle ");
		stringSqlQuery.append("                       || ' ' || d.numero_ext ");
		stringSqlQuery.append("                       || ' ' || d.numero_int) > 40 ");
		stringSqlQuery.append("                   then substr(nvl(tc.descripcion, 'CALLE') ");
		stringSqlQuery.append("                       || ' ' || d.calle ");
		stringSqlQuery.append("                       || ' ' || d.numero_ext ");
		stringSqlQuery.append("                       || ' ' || d.numero_int, 41, 40) ");
		stringSqlQuery.append("                  else '' ");
		stringSqlQuery.append("                end Direccion_2 ");
		stringSqlQuery.append("               , d.colonia ");
		stringSqlQuery.append("               , c.descripcion Ciudad ");
		stringSqlQuery.append("               , e.abreviatura Estado ");
		stringSqlQuery.append("               , d.cp ");
		stringSqlQuery.append("               , substr(em.nombre, 1, 40) Empleo   ");
		stringSqlQuery.append("               , case when not em.puesto is null ");
		stringSqlQuery.append("                    then substr(em.puesto, 1, 30) ");
		stringSqlQuery.append("                    else '' ");
		stringSqlQuery.append("                  end Puesto ");
		stringSqlQuery.append("               , case when not pf.contrato_actual is null ");
		stringSqlQuery.append("                    then pf.contrato_actual ");
		stringSqlQuery.append("                    else Null ");
		stringSqlQuery.append("                  end fecha_contrato_actual ");
		stringSqlQuery.append("               , case when ie.ingreso_fijo > 0 ");
		stringSqlQuery.append("                    then cast(ie.ingreso_fijo as integer) ");
		stringSqlQuery.append("                    else Null ");
		stringSqlQuery.append("                  end ingreso_fijo ");
		stringSqlQuery.append("      ,case when "+id_propietario+" = 1 ");
		stringSqlQuery.append("            then 'AF24250001' ");
		stringSqlQuery.append("             when "+id_propietario+" = 2 ");
		stringSqlQuery.append("            then 'BA15450001' ");
		stringSqlQuery.append("             else '0000000000' ");
		stringSqlQuery.append("             end Numero_Buro ");
		stringSqlQuery.append("      ,case when "+id_propietario+" = 1 ");
		stringSqlQuery.append("            then 'FINANMADRID' ");
		stringSqlQuery.append("             when "+id_propietario+" = 2 ");
		stringSqlQuery.append("            then 'CIBANCO' ");
		stringSqlQuery.append("             else 'FINANMADRID_Y_CIBANCO' ");
		stringSqlQuery.append("             end Nombre_Buro ");
		stringSqlQuery.append("               , o.numero_contrato numero_contrato ");
		stringSqlQuery.append("               , 'I' Tipo_Respon         ");
		stringSqlQuery.append("               , 'I' Tipo_Cuenta         ");
		stringSqlQuery.append("               , 'AU' Tipo_Contrato      ");
		stringSqlQuery.append("               , 'MX' Unidad_Monetaria   ");
		stringSqlQuery.append("               , c.plazo ");
		stringSqlQuery.append("               , 'M' Frecuencia_Pagos    ");
		stringSqlQuery.append("               , case when rim.cve_status = 9  ");
		stringSqlQuery.append("                    then 0 ");
		stringSqlQuery.append("                    else cast(o.mensualidad as integer) ");
		stringSqlQuery.append("                  end Mensualidad_Actual ");
		stringSqlQuery.append("               , o.fecha_firma ");
		stringSqlQuery.append("               , case when not ccd.fecha_cobro is null ");
		stringSqlQuery.append("                    then ccd.fecha_cobro ");
		stringSqlQuery.append("                    else null ");
		stringSqlQuery.append("                  end ultimo_cobro ");
		stringSqlQuery.append("               , case when ccd.fecha_cobro is null ");
		stringSqlQuery.append("                    then o.fecha_activacion ");
		stringSqlQuery.append("                    else null ");
		stringSqlQuery.append("                  end ultima_disposicion ");
		stringSqlQuery.append("               , case when rim.cve_status = 9  ");
		stringSqlQuery.append("                    then ccd.fecha_cobro ");
		stringSqlQuery.append("                    else null ");
		stringSqlQuery.append("                  end fecha_cierre ");
		stringSqlQuery.append("               , case when not rim.cve_status  = 9  ");
		stringSqlQuery.append("                    then rim.deuda_contraida ");
		stringSqlQuery.append("                    else null ");
		stringSqlQuery.append("                  end adeudo_total ");
		stringSqlQuery.append("               , case when not rim.cve_status = 9  ");
		stringSqlQuery.append("                           and rim.saldo_pendiente > 0 ");
		stringSqlQuery.append("                    then nvl(rim.saldo_pendiente, 0) ");
		stringSqlQuery.append("                    else null ");
		stringSqlQuery.append("                  end saldo_pendiente ");
		stringSqlQuery.append("                , case when not rim.cve_status = 9  ");
		stringSqlQuery.append("                            and nvl(rim.saldo_vencido, 0) > 0 ");
		stringSqlQuery.append("                    then nvl(rim.saldo_vencido, 0) ");
		stringSqlQuery.append("                    else null ");
		stringSqlQuery.append("                  end saldo_vencido ");
		stringSqlQuery.append("               , case when not rim.cve_status = 9  ");
		stringSqlQuery.append("                           and rim.saldo_pendiente > 0 ");
		stringSqlQuery.append("                       then rim.recibos_impagados ");
		stringSqlQuery.append("                          else Null ");
		stringSqlQuery.append("                      end recibos_pendientes ");
		stringSqlQuery.append("               , case when not rim.cve_status = 9  ");
		stringSqlQuery.append("                         and cast(rim.saldo_pendiente as integer) > 0 ");
		stringSqlQuery.append("                  then nvl(cast(rim.saldo_pendiente as integer), 0) ");
		stringSqlQuery.append("                  else null ");
		stringSqlQuery.append("                 end saldo_pendiente_buro ");
		stringSqlQuery.append("               , case when not rim.cve_status = 9  ");
		stringSqlQuery.append("                         and nvl(cast(rim.saldo_vencido as integer), 0) > 0 ");
		stringSqlQuery.append("                    then nvl(cast(rim.saldo_vencido as integer), 0) ");
		stringSqlQuery.append("                    else null ");
		stringSqlQuery.append("                 end saldo_vencido_buro ");
		stringSqlQuery.append("               , case when not rim.cve_status = 9  ");
		stringSqlQuery.append("                         and cast(rim.saldo_pendiente as integer) > 0 ");
		stringSqlQuery.append("                         and nvl(cast(rim.saldo_vencido as integer), 0) > 0 ");
		stringSqlQuery.append("                    then rim.recibos_impagados ");
		stringSqlQuery.append("                    else Null ");
		stringSqlQuery.append("                 end recibos_pendientes_buro ");
		stringSqlQuery.append("               , case when cast(rim.saldo_pendiente as integer) > 0 ");
		stringSqlQuery.append("                  and nvl(cast(rim.saldo_vencido as integer), 0) > 0 ");
		stringSqlQuery.append("                    then ");
		stringSqlQuery.append("                        case when not po.cve_status = 9  ");
		stringSqlQuery.append("                          then ");
		stringSqlQuery.append("                          case when rim.dias_ria > 360 ");
		stringSqlQuery.append("                            then '96' ");
		stringSqlQuery.append("                            else case when rim.dias_ria >= 150 ");
		stringSqlQuery.append("                              then '07' ");
		stringSqlQuery.append("                              else case when rim.dias_ria >= 120 ");
		stringSqlQuery.append("                                then '06' ");
		stringSqlQuery.append("                                else case when rim.dias_ria >= 90 ");
		stringSqlQuery.append("                                  then '05' ");
		stringSqlQuery.append("                                  else case when rim.dias_ria >= 60 ");
		stringSqlQuery.append("                                    then '04' ");
		stringSqlQuery.append("                                    else case when rim.dias_ria >= 30 ");
		stringSqlQuery.append("                                      then '03' ");
		stringSqlQuery.append("                                      else case when rim.dias_ria >= 6 ");
		stringSqlQuery.append("                                        then '02' ");
		stringSqlQuery.append("                                        else case when rim.dias_ria < 6 ");
		stringSqlQuery.append("                                                   and rim.dias_ria > 0 ");
		stringSqlQuery.append("                                                    then case when nvl(rim.recibos_impagados, 0) > 0 ");
		stringSqlQuery.append("                                                        then '02' ");
		stringSqlQuery.append("                                                        else case when o.fecha_firma >= add_months(TO_DATE('"+fecha+"','DDMMRRRR'), -1) - 7 ");
		stringSqlQuery.append("                                                          then '00' ");
		stringSqlQuery.append("                                                          else '01' ");
		stringSqlQuery.append("                                                        end ");
		stringSqlQuery.append("                                                      end ");
		stringSqlQuery.append("                                                    else '01' ");
		stringSqlQuery.append("                                                  end ");
		stringSqlQuery.append("                                      end ");
		stringSqlQuery.append("                                    end ");
		stringSqlQuery.append("                                  end ");
		stringSqlQuery.append("                                end ");
		stringSqlQuery.append("                              end ");
		stringSqlQuery.append("                            end ");
		stringSqlQuery.append("                          end ");
		stringSqlQuery.append("                        else '00' ");
		stringSqlQuery.append("                        end ");
		stringSqlQuery.append("                    else '01' ");
		stringSqlQuery.append("               end MOP_buro ");
		stringSqlQuery.append("             , cco.descripcion clave_observacion ");
		stringSqlQuery.append("          from ( ");
		stringSqlQuery.append("                SELECT DISTINCT(ca.id_oper) id_oper ");
		stringSqlQuery.append("                FROM cobros_amortizacion ca ");
		stringSqlQuery.append("                INNER JOIN det_cobros dc ");
		stringSqlQuery.append("                    ON dc.id_det_cobro = ca.id_det_cobro ");
		stringSqlQuery.append("                inner join cat_tipo_aplicacion_cobro cat ");
		stringSqlQuery.append("                    on cat.id_tipo_aplicacion_cobro = dc.id_tipo_aplicacion_cobro ");
		stringSqlQuery.append("                WHERE TRUNC(dc.FECHA_APLICACION) = TO_DATE('"+fecha+"','DDMMRRRR') ");
		stringSqlQuery.append("                  AND dc.id_tipo_aplicacion_cobro in(1,2,3,4,5,6,11,12)  ");
		stringSqlQuery.append("                UNION ");
		stringSqlQuery.append("                SELECT DISTINCT(ac.id_oper) id_oper ");
		stringSqlQuery.append("                FROM det_cobros dc ");
		stringSqlQuery.append("                INNER JOIN asientos_contables ac ");
		stringSqlQuery.append("                    ON dc.id_det_cobro = ac.referencia ");
		stringSqlQuery.append("                INNER JOIN contabilidad c ");
		stringSqlQuery.append("                    ON ac.id_contabilidad = c.id_contabilidad ");
		stringSqlQuery.append("                where dc.id_tipo_aplicacion_cobro = 13  ");
		stringSqlQuery.append("                  AND TRUNC(c.fecha_contable) = TO_DATE('"+fecha+"','DDMMRRRR') ");
		stringSqlQuery.append("                ) op_cob ");
		stringSqlQuery.append("        inner join operaciones o on o.id_oper = op_cob.id_oper ");
		stringSqlQuery.append("        inner join prospecto_operaciones po on o.id_pros_oper = po.id_pros_oper ");
		stringSqlQuery.append("        inner join fisicas f on po.rfc = f.rfc ");
		stringSqlQuery.append("        inner join vw_pros_vehiculo_cotizacion vc on o.id_pros_oper = vc.id_pros_oper ");
		stringSqlQuery.append("        inner join cotizaciones c on vc.id_cotizacion = c.id_cotizacion ");
		stringSqlQuery.append("        inner join prospecto p on po.id_pros_oper = p.id_pros_oper ");
		stringSqlQuery.append("        inner join prospectos_fisicos pf on p.id_accesorio = pf.id_pros_fisico/*Para datos del prospecto fisico*/ ");
		stringSqlQuery.append("      and p.tipo_accesorio = 4  ");
		stringSqlQuery.append("      and p.status_activo = 'S' ");
		stringSqlQuery.append("      and p.id_rol = 1 ");
		stringSqlQuery.append("      inner join prospecto p1 on po.id_pros_oper = p1.id_pros_oper ");
		stringSqlQuery.append("      inner join domicilios d on p1.id_accesorio = d.id_domicilio and p1.tipo_accesorio = 1 and p1.status_activo = 'S' and p1.id_rol = 1  ");
		stringSqlQuery.append("      left outer join cat_tipos_calle tc on d.cve_tipo_calle = tc.cve_tipo_calle inner join cat_ciudades c on d.cve_ciudad = c.cve_ciudad ");
		stringSqlQuery.append("      inner join cat_estados e on c.cve_estado = e.cve_estado inner join prospecto p2 on po.id_pros_oper = p2.id_pros_oper ");
		stringSqlQuery.append("      inner join empleos em on p2.id_accesorio = em.id_empleo and p2.tipo_accesorio = 3 and p2.status_activo = 'S' and p2.id_rol = 1  ");
		stringSqlQuery.append("      inner join prospecto p3 on po.id_pros_oper = p3.id_pros_oper ");
		stringSqlQuery.append("      inner join inf_economica_fisica ie on p3.id_accesorio = ie.id_ief and p3.tipo_accesorio = 6 and p3.status_activo = 'S' and p3.id_rol = 1  ");
		stringSqlQuery.append("            left outer join ( ");
		stringSqlQuery.append("                            select o.id_oper ");
		stringSqlQuery.append("                                 , max(c.fecha_cobro) fecha_cobro ");
		stringSqlQuery.append("                                 from operaciones o ");
		stringSqlQuery.append("                                 inner join cobros_amortizacion ca on o.id_oper = ca.id_oper ");
		stringSqlQuery.append("                                 inner join amortizaciones a on ca.id_oper = a.id_oper and ca.numero_recibo = a.numero_recibo ");
		stringSqlQuery.append("                                 inner join det_cobros dc on dc.id_det_cobro = ca.id_det_cobro ");
		stringSqlQuery.append("                                 inner join cobros c on dc.id_cobro = c.id_cobro ");
		stringSqlQuery.append("                                 where c.fecha_cobro <= TO_DATE('"+fecha+"','DDMMRRRR') ");
		if(id_propietario.equals("1")){
			stringSqlQuery.append("                                 and o.id_propietario = 1 ");
		}else if(id_propietario.equals("2")){
			stringSqlQuery.append("                                 and o.id_propietario between 2 and 79 ");
		}else if(id_propietario.equals("80")){
			stringSqlQuery.append("                                 and o.id_propietario = 80 ");
		}else{
			stringSqlQuery.append("                                 and o.id_propietario = 100 ");
		}		
		stringSqlQuery.append("                group by o.id_oper ");
		stringSqlQuery.append("                            ) ccd ");
		stringSqlQuery.append("                  on o.id_oper = ccd.id_oper ");
		stringSqlQuery.append("          left outer join ( ");
		stringSqlQuery.append("                 select cim.id_oper ");
		stringSqlQuery.append("                      , cim.dias_ria ");
		stringSqlQuery.append("                      , CASE WHEN nvl(cim.dias_ria,0) <= 0 ");
		stringSqlQuery.append("                                AND cim.saldo_pendiente <= 0 ");
		stringSqlQuery.append("                                AND cim.saldo_vencido <= 0 ");
		stringSqlQuery.append("                             THEN 9  ");
		stringSqlQuery.append("                             WHEN cim.dias_ria < 90 ");
		stringSqlQuery.append("                                THEN 7  ");
		stringSqlQuery.append("                             WHEN cim.dias_ria >= 90 ");
		stringSqlQuery.append("                                THEN 8  ");
		stringSqlQuery.append("                        END cve_status ");
		stringSqlQuery.append("                      , cim.deuda_contraida ");
		stringSqlQuery.append("                      , cim.saldo_pendiente ");
		stringSqlQuery.append("                      , cim.saldo_vencido ");
		stringSqlQuery.append("                      , cim.recibos_impagados ");
		stringSqlQuery.append("                  from (select t.id_oper ");
		stringSqlQuery.append("                             , sum(t.amortizacion ");
		stringSqlQuery.append("                                 + t.extra ");
		stringSqlQuery.append("                                 + t.interes ");
		stringSqlQuery.append("                                 + t.iva) deuda_contraida ");
		stringSqlQuery.append("                             , nvl(sum(t.amortizacion ");
		stringSqlQuery.append("                                     + t.extra ");
		stringSqlQuery.append("                                     + t.interes ");
		stringSqlQuery.append("                                     + t.iva), 0)  ");
		stringSqlQuery.append("                                 - sum(t.pago_capital ");
		stringSqlQuery.append("                                     + t.pago_interes  ");
		stringSqlQuery.append("                                     + t.pago_iva) saldo_pendiente ");
		stringSqlQuery.append("                             , sum(case when (t.desc_status_recibo = 'Impagado' ");
		stringSqlQuery.append("                                          or t.desc_status_recibo = 'Parcial') ");
		stringSqlQuery.append("                                         and t.fecha_fin < TO_DATE('"+fecha+"','DDMMRRRR') ");
		stringSqlQuery.append("                                        then (t.amortizacion ");
		stringSqlQuery.append("                                            + t.extra ");
		stringSqlQuery.append("                                            + t.interes ");
		stringSqlQuery.append("                                            + t.iva)  ");
		stringSqlQuery.append("                                           - (t.pago_capital ");
		stringSqlQuery.append("                                            + t.pago_interes ");
		stringSqlQuery.append("                                            + t.pago_iva)  ");
		stringSqlQuery.append("                                        else 0 ");
		stringSqlQuery.append("                                      end) saldo_vencido ");
		stringSqlQuery.append("                             , sum(case when (t.desc_status_recibo = 'Impagado' ");
		stringSqlQuery.append("                                          or t.desc_status_recibo = 'Parcial') ");
		stringSqlQuery.append("                                         and t.fecha_fin < TO_DATE('"+fecha+"','DDMMRRRR') ");
		stringSqlQuery.append("                                          then 1 ");
		stringSqlQuery.append("                                          else 0 ");
		stringSqlQuery.append("                                        end) recibos_impagados ");
		stringSqlQuery.append("                             ,   TO_DATE('"+fecha+"','DDMMRRRR') ");
		stringSqlQuery.append("                               - min(case when (t.desc_status_recibo = 'Impagado' ");
		stringSqlQuery.append("                                            or t.desc_status_recibo = 'Parcial') ");
		stringSqlQuery.append("                                           and t.fecha_fin < TO_DATE('"+fecha+"','DDMMRRRR') ");
		stringSqlQuery.append("                                            then t.fecha_fin ");
		stringSqlQuery.append("                                            else case when t.desc_status_recibo = '-' ");
		stringSqlQuery.append("                                                           then t.fecha_fin ");
		stringSqlQuery.append("                                                           else TO_DATE('"+fecha+"','DDMMRRRR') ");
		stringSqlQuery.append("                                                      end ");
		stringSqlQuery.append("                                          end ");
		stringSqlQuery.append("                                    ) dias_ria ");
		stringSqlQuery.append("                        from (select a.id_oper, ");
		stringSqlQuery.append("                                    a.fecha_fin, ");
		stringSqlQuery.append("                                    a.amortizacion, ");
		stringSqlQuery.append("                                    a.extra, ");
		stringSqlQuery.append("                                    a.interes, ");
		stringSqlQuery.append("                                    a.iva, ");
		stringSqlQuery.append("                                    nvl(cca.Pago_Capital, 0) Pago_Capital, ");
		stringSqlQuery.append("                                    nvl(Pago_Interes, 0) Pago_Interes, ");
		stringSqlQuery.append("                                    nvl(Pago_IVA, 0) Pago_IVA, ");
		stringSqlQuery.append("                                    case when (a.amortizacion + a.iva + a.interes + a.extra) <= nvl(Pago_Nominal, 0) ");
		stringSqlQuery.append("                                      then 'Pagado' ");
		stringSqlQuery.append("                                      else ");
		stringSqlQuery.append("                                        case when nvl(Pago_Nominal, 0) > 0 ");
		stringSqlQuery.append("                                        then 'Parcial' ");
		stringSqlQuery.append("                                        else ");
		stringSqlQuery.append("                                          case when a.fecha_fin + 1 <= TO_DATE('"+fecha+"','DDMMRRRR') ");
		stringSqlQuery.append("                                          then 'Impagado' ");
		stringSqlQuery.append("                                          else '-' ");
		stringSqlQuery.append("                                          end ");
		stringSqlQuery.append("                                        end ");
		stringSqlQuery.append("                                      end desc_status_recibo ");
		stringSqlQuery.append("                              from amortizaciones a ");
		stringSqlQuery.append("                              left outer join ( ");
		stringSqlQuery.append("                                                select ca.id_oper ");
		stringSqlQuery.append("                                                     , ca.numero_recibo ");
		stringSqlQuery.append("                                                     , sum(ca.amortizacion) Pago_Capital ");
		stringSqlQuery.append("                                                     , sum(ca.interes) Pago_Interes ");
		stringSqlQuery.append("                                                     , sum(ca.iva) Pago_IVA ");
		stringSqlQuery.append("                                                     , sum(ca.amortizacion + ca.interes + ca.iva) Pago_Nominal ");
		stringSqlQuery.append("                                                from det_cobros dc ");
		stringSqlQuery.append("                                                  inner join cobros_amortizacion ca ");
		stringSqlQuery.append("                                                    on dc.id_det_cobro = ca.id_det_cobro ");
		stringSqlQuery.append("                                                where TRUNC(dc.FECHA_APLICACION) <= TO_DATE('"+fecha+"','DDMMRRRR') ");
		stringSqlQuery.append("                                                group by ca.id_oper ");
		stringSqlQuery.append("                                                       , ca.numero_recibo ");
		stringSqlQuery.append("                                               ) cca ");
		stringSqlQuery.append("                                 on a.id_oper = cca.id_oper ");
		stringSqlQuery.append("                                 and a.numero_recibo = cca.numero_recibo ");
		stringSqlQuery.append("                              order by a.id_oper, a.numero_recibo) t ");
		stringSqlQuery.append("                        group by t.id_oper) cim ");
		stringSqlQuery.append("                              ) rim ");
		stringSqlQuery.append("                on o.id_oper = rim.id_oper ");
		stringSqlQuery.append("          left outer join cat_claves_observacion cco on cco.cve_status = rim.cve_status ");
		if(id_propietario.equals("1")){
			stringSqlQuery.append("        where o.id_propietario = 1) r ");
		}else if(id_propietario.equals("2")){
			stringSqlQuery.append("        where o.id_propietario between 2 and 79) r ");
		}else if(id_propietario.equals("80")){
			stringSqlQuery.append("        where o.id_propietario = 80) r ");
		}else{
			stringSqlQuery.append("        where o.id_propietario = 100) r ");
		}
		stringSqlQuery.append("        order by id_oper ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		// TODO Auto-generated method stub
		
	}
	

}
