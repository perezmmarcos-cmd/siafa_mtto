package finanmadrid.persistencia.filters.reportes;

import org.apache.commons.lang.ArrayUtils;
import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.constantes.SiafaConstantes.EstatusOperacionGrupos;
import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.RptCobDemografico;

public class RptCobDemograficosSqlFilter  extends SqlFilter {

	
	private Long[] idPropietariosArray;
	private Long[] carterasCIBanco;
	private Long estatusCartera;
	
	public RptCobDemograficosSqlFilter(final Long[] idPropietario, final Long[] carterasCIBanco, Long estatusCartera) {
		
		this.idPropietariosArray = idPropietario;
		this.carterasCIBanco = carterasCIBanco;
		this.estatusCartera = estatusCartera;
		
//			case DEMO_LIQUIDADOS:
//				this.status = "9,21,18";
//				condLiquidados = ";
//				break;
//			case DEMO_FALLIDOS:
//				this.status = "58";
//				condLiquidados = " ";
//				break;
//			default:
//				break;
//		}
		 
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
	   stringSqlQuery.append(" select o.numero_contrato AS CONTRATO ");
	   stringSqlQuery.append(", RECIBOS.numero_recibo RECIBOS_PAGADOS  ");
       stringSqlQuery.append(", MONTO.MONTO_PAGADOS  ");
       stringSqlQuery.append(", (select pf.sexo                           ");
	   stringSqlQuery.append("  from prospecto p  ");
	   stringSqlQuery.append("  left join prospectos_fisicos pf  on p.id_accesorio = pf.id_pros_fisico  ");
	   stringSqlQuery.append("  where p.status_activo = 'S'  ");
	   stringSqlQuery.append("  and p.tipo_accesorio =	4  ");
	   stringSqlQuery.append("  AND P.ID_ROL = 1  ");
	   stringSqlQuery.append("  and p.id_pros_oper = po.id_pros_oper  ");
	   stringSqlQuery.append("  GROUP BY P.ID_PROS_OPER,pf.sexo)  genero  ");
	    
       stringSqlQuery.append(" , to_char(o.fecha_firma,'DD/MM/YYYY')                         as FEC_INI_CREDITO  ");
       stringSqlQuery.append(" , to_char(o.fecha_firma +  (cot.plazo/12) * 365,'DD/MM/YYYY') as FEC_FIN_CREDITO  ");
       stringSqlQuery.append(" , to_char(ult_cobro.fecha_cobro,'DD/MM/YYYY')                 AS FEC_ULTIMO_PAGADO  ");
       stringSqlQuery.append(" , cso.descripcion                                             as ESTATUS_CRED ");
       stringSqlQuery.append(" , ult_cobro.monto_cobro                                       as monto_ultimo  ");
       stringSqlQuery.append(" , emp.edo_Civil_tit                                           as estado_civil_titular  ");
       stringSqlQuery.append(" , emp.edo_Civil_aval                                          as estado_civil_aval  ");
       stringSqlQuery.append(" , vw_mf.monto                                                 AS MONTO_FINANCIADO  ");
       stringSqlQuery.append(" , ct.tasa_base                                                 AS TASA_INTERES  ");
	   stringSqlQuery.append(" , tr.titular                                               AS TITULAR     ");
       stringSqlQuery.append(" , domi.CALLE_TITULAR                                          AS CALLE_TITULAR  ");
       stringSqlQuery.append(" , domi.exterior                                          AS exterior  ");
       stringSqlQuery.append(" , domi.interior                                          AS interior  ");
       stringSqlQuery.append(" , domi.colonia_TITULAR                                        AS COLONIA_TITULAR   ");
       stringSqlQuery.append(" , domi.cp_TITULAR                                             AS CP_TITULAR  ");
       stringSqlQuery.append(" , domi.ciudad_TITULAR                                         AS CIUDAD_TITULAR  ");
       stringSqlQuery.append(" , domi.estado_TITULAR                                         AS ESTADO_TITULAR  ");
 
	    stringSqlQuery.append(" , NVL(tr.TITULAR_CASA,' ')                                          AS TEL_TITULAR_CASA     ");
	    stringSqlQuery.append(" , NVL(tr.TITULAR_OFICINA,' ')                                       AS TEL_TITULAR_OFIC     ");
	    stringSqlQuery.append(" , NVL(tr.TITULAR_CELULAR,' ')                                       AS TEL_TITULAR_CEL     ");
	    stringSqlQuery.append(" , NVL(tr.aval,' ')                                                  AS NOMBRE_AVAL     ");
	    
	    stringSqlQuery.append("    , domi.CALLE_AVAL                                             AS CALLE_AVAL   ");
	    stringSqlQuery.append("    , domi.colonia_AVAL                                           AS COLONIA_AVAL   ");
	    stringSqlQuery.append("    , domi.cp_AVAL                                                AS CP_AVAL   ");
	    stringSqlQuery.append("    , domi.ciudad_AVAL                                            AS CIUDAD_AVAL   ");
	    stringSqlQuery.append("    , domi.estado_AVAL                                            AS ESTADO_AVAL   ");
	    stringSqlQuery.append("           , NVL(tr.aval_CASA,' ')                                             AS TEL_AVAL_CASA     ");
	    stringSqlQuery.append("           , NVL(tr.aval_OFICINA,' ')                                          AS TEL_AVAL_OFICINA     ");
	    stringSqlQuery.append("           , NVL(tr.aval_CELULAR,' ')                                          AS TEL_AVAL_CEL     ");
	    stringSqlQuery.append("           , NVL(tr.ref_1,' ')                                                 AS NOMBRE_REF1     ");
	    stringSqlQuery.append("           , NVL(tr.REF_1_PARENTESCO,' ')                                      AS PARENTESCO_REF1     ");
	    stringSqlQuery.append("           , NVL(tr.REF_1_CASA,' ')                                            AS TEL_REF1_CASA     ");
	    stringSqlQuery.append("           , NVL(tr.REF_1_OFICINA,' ')                                         AS TEL_REF1_OFICINA     ");
	    stringSqlQuery.append("           , NVL(tr.REF_1_CELULAR,' ')                                         AS TEL_REF1_CEL     ");
	    stringSqlQuery.append("           , NVL(tr.ref_2,' ')                                                 AS NOMBRE_REF2     ");
	    stringSqlQuery.append("           , NVL(tr.REF_2_PARENTESCO,' ')                                      AS PARENTESCO_REF2     ");
	    stringSqlQuery.append("           , NVL(tr.REF_2_CASA,' ')                                            AS TEL_REF2_CASA     ");
	    stringSqlQuery.append("           , NVL(tr.REF_2_OFICINA,' ')                                         AS TEL_REF2_OFICINA     ");
	    stringSqlQuery.append("           , NVL(tr.REF_2_CELULAR,' ')                                         AS TEL_REF2_CELULAR     ");
	    stringSqlQuery.append("           , NVL(tr.ref_3,' ')                                                 AS NOMBRE_REF3     ");
	    stringSqlQuery.append("           , NVL(tr.REF_3_PARENTESCO,' ')                                      AS PARENTESCO_REF3     ");
	    stringSqlQuery.append("           , NVL(tr.REF_3_CASA,' ')                                            AS TEL_REF3_CASA     ");
	    stringSqlQuery.append("           , NVL(tr.REF_3_OFICINA,' ')                                         AS TEL_REF3_OFICINA     ");
	    stringSqlQuery.append("           , NVL(tr.REF_3_CELULAR,' ')                                         AS TEL_REF3_CELULAR     ");
	    stringSqlQuery.append("           , NVL(ase.nombre,' ')                                               AS Asesor     ");
	    stringSqlQuery.append("           , NVL(pro.nombre,' ')                                               AS Agencia     ");
	    stringSqlQuery.append("           , NVL(cot.vendedor,' ')                                             AS Vendedor     ");
	    stringSqlQuery.append("           , NVL(cm.descripcion,' ')                                           AS Marca     ");
	    stringSqlQuery.append("           , NVL(cmo.descripcion,' ')                                          AS Modelo     ");
	    stringSqlQuery.append("           , v.anio                                                   AS Anio     ");
	    stringSqlQuery.append("           , ofi.nombre                                               AS Oficina     ");
	    stringSqlQuery.append("           , cot.plazo                                                AS plazo     ");
	    stringSqlQuery.append("           , tar.nombre                                               AS tarifa      ");
	    stringSqlQuery.append("           , cp.descripcion                                           AS propietario     ");
	    stringSqlQuery.append("           , case when ie.actividad = 'Dato migrado AbonaAuto'      ");
	    stringSqlQuery.append("                       then emp.actividad     ");
	    stringSqlQuery.append("                  when ie.actividad = '' then emp.actividad     ");
	    stringSqlQuery.append("                  when ie.actividad is null then emp.actividad     ");
	    stringSqlQuery.append("             else ie.actividad end                                    AS actividad_titular     ");
	    stringSqlQuery.append("           , domi.RESIDENCIA_TITULAR                                  AS anios_residencia_dom     ");
	    stringSqlQuery.append("           , emp.antiguedad_tit                                       as antiguedad_empleo     ");
	    stringSqlQuery.append("           , null                                                     AS visita_investigacion     ");
	    stringSqlQuery.append("           , case when nvl(imp.dias_atraso,0) < 0      ");
	    stringSqlQuery.append("                  then 0      ");
	    stringSqlQuery.append("                  else nvl(imp.dias_atraso,0) end                     AS dias_impago     ");
	    stringSqlQuery.append("           , nvl(imp.importe,0)                                       AS saldo_liquidacion     ");
	    
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" from operaciones o     ");
	    stringSqlQuery.append(" left join prospecto_operaciones po on o.id_pros_oper = po.id_pros_oper     ");
	    stringSqlQuery.append(" left join cat_status_operacion cso on po.cve_status = cso.cve_status    ");
	    stringSqlQuery.append(" left join datos_per_niveles pre on po.id_datos_per_nivel = pre.id_datos_per_nivel    ");
	    stringSqlQuery.append(" left join vw_monto_financiado vw_mf ON VW_MF.id_pros_oper = O.ID_PROS_OPER    ");
	    stringSqlQuery.append(" left join fmatf_t_cat_propietario cp on o.id_propietario = cp.id_propietario    ");
	    stringSqlQuery.append(" left join vw_pros_vehiculo_cotizacion vpvc on o.id_pros_oper = vpvc.id_pros_oper    ");
	    stringSqlQuery.append(" left join cotizaciones cot on vpvc.id_cotizacion = cot.id_cotizacion    ");
	    stringSqlQuery.append(" left join condiciones_tarifa ct on cot.id_condicion = ct.id_condicion    ");
	    stringSqlQuery.append(" left join cat_tarifas tar on ct.cve_tarifa = tar.cve_tarifa     ");
	    stringSqlQuery.append(" left join vehiculos v on v.id_vehiculo = vpvc.id_vehiculo    ");
	    stringSqlQuery.append(" left join cat_marcas cm on v.cve_marca = cm.cve_marca     ");
	    stringSqlQuery.append(" left join cat_modelos cmo on v.cve_modelo = cmo.cve_modelo and v.cve_marca = cmo.cve_marca and v.cve_ramo = cmo.cve_ramo and v.anio = cmo.anio         ");
	    stringSqlQuery.append(" left join( ");
	    stringSqlQuery.append(" 	select  id_oper ");
	    stringSqlQuery.append(" 	, sum(cobro_valido) MONTO_PAGADOS ");
	    stringSqlQuery.append(" 	from ( ");
	    stringSqlQuery.append(" 		select a.id_oper, a.numero_recibo, o.numero_contrato ");
	    stringSqlQuery.append(" 		, sum(a.amortizacion+a.interes+a.iva+a.extra) total_amortizaciones ");
	    stringSqlQuery.append(" 		, RIO.total_cobros ");
	    stringSqlQuery.append(" 		, case when ROUND(RIO.total_cobros,2) >= ROUND(sum(a.amortizacion+a.interes+a.iva+a.extra),2) then RIO.total_cobros else 0 end cobro_valido ");
	    stringSqlQuery.append(" 		from amortizaciones a ");
	    stringSqlQuery.append(" 		inner join operaciones o on a.id_oper = o.id_oper ");
	    stringSqlQuery.append(" 		inner join( ");
	    stringSqlQuery.append(" 			select co.id_oper, co.numero_recibo ");
	    stringSqlQuery.append(" 			, sum(co.amortizacion+co.interes+co.iva) total_cobros ");
	    stringSqlQuery.append(" 			from cobros_amortizacion co ");
	    stringSqlQuery.append(" 			group by co.id_oper, co.numero_recibo ");
	    stringSqlQuery.append(" 		) RIO on a.id_oper = RIO.id_oper and a.numero_recibo = RIO.numero_recibo ");
	    stringSqlQuery.append(" 		group by a.id_oper, a.numero_recibo, RIO.total_cobros, numero_contrato ");
	    stringSqlQuery.append(" 	) ");
	    stringSqlQuery.append(" 	group by id_oper ");
	    stringSqlQuery.append(" ) MONTO on o.id_oper = MONTO.id_oper ");
	    stringSqlQuery.append(" left join (  ");
	    stringSqlQuery.append(" 	select id_oper ");
	    stringSqlQuery.append(" 	, count(cobro_valido) numero_recibo  ");
	    stringSqlQuery.append(" 	from (  ");
	    stringSqlQuery.append(" 		select a.id_oper ");
	    stringSqlQuery.append(" 		, a.numero_recibo numero_recibo  ");
	    stringSqlQuery.append(" 		, sum(a.amortizacion+a.interes+a.iva+a.extra) total_amortizaciones  ");
	    stringSqlQuery.append(" 		, RIO.total_cobros  ");
	    stringSqlQuery.append(" 		, case when ROUND(RIO.total_cobros,2) >= ROUND(sum(a.amortizacion+a.interes+a.iva+a.extra),2) then RIO.total_cobros else 0 end cobro_valido  ");
	    stringSqlQuery.append(" 		, o.numero_contrato  ");
	    stringSqlQuery.append(" 		from amortizaciones a  ");
	    stringSqlQuery.append(" 		inner join operaciones o on a.id_oper = o.id_oper  ");
	    stringSqlQuery.append(" 		inner join (  ");
	    stringSqlQuery.append(" 			select co.id_oper, co.numero_recibo  ");
	    stringSqlQuery.append(" 			, sum(co.amortizacion+co.interes+co.iva) total_cobros  ");
	    stringSqlQuery.append(" 			from cobros_amortizacion co  ");
	    stringSqlQuery.append(" 			group by co.id_oper, co.numero_recibo  ");
	    stringSqlQuery.append(" 		) RIO on a.id_oper = RIO.id_oper and a.numero_recibo = RIO.numero_recibo  ");
	    stringSqlQuery.append(" 		having ROUND(RIO.total_cobros,2) >= ROUND(sum(a.amortizacion+a.interes+a.iva+a.extra),2) ");
	    stringSqlQuery.append(" 		group by a.id_oper, a.numero_recibo, RIO.total_cobros, numero_contrato  ");
	    stringSqlQuery.append(" 	)  ");
	    stringSqlQuery.append(" 	group by id_oper ");
	    stringSqlQuery.append(" ) RECIBOS on o.id_oper = RECIBOS.id_oper ");
	     stringSqlQuery.append("     left join (    ");
	     stringSqlQuery.append("     		select dp.id_pros_oper    ");
	     stringSqlQuery.append("            , max(case when dp.id_rol =1   then dp.calle else '' end) CALLE_TITULAR    ");
	     stringSqlQuery.append("            , max(case when dp.id_rol =1   then dp.colonia else '' end) COLONIA_TITULAR    ");
	     stringSqlQuery.append("            , max(case when dp.id_rol =1   then dp.cp else '' end) CP_TITULAR    ");
	     stringSqlQuery.append("            , max(case when dp.id_rol =1   then dp.ciudad else '' end) CIUDAD_TITULAR    ");
	     stringSqlQuery.append("            , max(case when dp.id_rol =1   then dp.estado else '' end) ESTADO_TITULAR    ");
	     stringSqlQuery.append("            , max(case when dp.id_rol =1   then dp.anios_residencia else 0 end) RESIDENCIA_TITULAR    ");
	     stringSqlQuery.append("            , max(case when dp.id_rol =1   then dp.numero_ext else '' end) exterior    ");
	     stringSqlQuery.append("            , max(case when dp.id_rol =1   then dp.numero_int else '' end) interior    ");
	     stringSqlQuery.append("            , max(case when dp.id_rol =2   then dp.calle else '' end) CALLE_AVAL    ");
	     stringSqlQuery.append("            , max(case when dp.id_rol =2   then dp.colonia else '' end) COLONIA_AVAL    ");
	     stringSqlQuery.append("            , max(case when dp.id_rol =2   then dp.cp else '' end) CP_AVAL    ");
	     stringSqlQuery.append("            , max(case when dp.id_rol =2   then dp.ciudad else '' end) CIUDAD_AVAL    ");
	     stringSqlQuery.append("            , max(case when dp.id_rol =2   then dp.estado else '' end) ESTADO_AVAL    ");
	     stringSqlQuery.append("     		FROM fmatf_v_domicilios_pros dp     ");
	     stringSqlQuery.append("     		GROUP BY DP.id_pros_oper    ");
	     stringSqlQuery.append("     		ORDER BY DP.id_pros_oper DESC     ");
	     stringSqlQuery.append("     ) DOMI on o.id_pros_oper = domi.id_pros_oper    ");
	     stringSqlQuery.append("     left join vw_prospecto_proveedor vpp on o.id_pros_oper = vpp.id_pros_oper and vpp.id_opcion_accesorio = 1    ");
	     stringSqlQuery.append("     left join cat_proveedores pro on vpp.id_proveedor = pro.id_proveedor    ");
	     stringSqlQuery.append("     left join (    ");
	     stringSqlQuery.append("         select dpn.id_nivel_1    ");
	     stringSqlQuery.append("         , dpn.nombre || ' ' || dpn.paterno || ' ' || dpn.materno nombre    ");
	     stringSqlQuery.append("         , cn1.visible    ");
	     stringSqlQuery.append("         from datos_per_niveles dpn    ");
	     stringSqlQuery.append("         left join cat_nivel_1 cn1 on dpn.id_nivel_1 = cn1.id_nivel_1        ");
	     stringSqlQuery.append("         where (dpn.id_nivel_1 is not null and dpn.id_nivel_2 is null)     ");
	     stringSqlQuery.append("     ) ofi on pre.id_nivel_1 = ofi.id_nivel_1     ");
	     stringSqlQuery.append("     left join (    ");
	     stringSqlQuery.append("         select dpn.id_nivel_1, dpn.id_nivel_2    ");
	     stringSqlQuery.append("         , dpn.nombre || ' ' || dpn.paterno || ' ' || dpn.materno nombre    ");
	     stringSqlQuery.append("         , cn2.visible        ");
	     stringSqlQuery.append("         from datos_per_niveles dpn    ");
	     stringSqlQuery.append("         left join cat_nivel_2 cn2 on dpn.id_nivel_2 = cn2.id_nivel_2 and dpn.id_nivel_1 = cn2.id_nivel_1 ");
	     stringSqlQuery.append("         where (dpn.id_nivel_2 is not null and dpn.id_nivel_3 is null)     ");
	     stringSqlQuery.append("     ) ase on pre.id_nivel_1 = ase.id_nivel_1 and pre.id_nivel_2 = ase.id_nivel_2     ");
	     stringSqlQuery.append("     left join (    ");
	     stringSqlQuery.append("         select tel.id_oper    ");
	     stringSqlQuery.append("         , max(case when tel.numero_referencia = 1 then tel.nombre else '' end) TITULAR    ");
	     stringSqlQuery.append("         , max(case when tel.numero_referencia = 1 then tel.casa else '' end) TITULAR_CASA    ");
	     stringSqlQuery.append("         , max(case when tel.numero_referencia = 1 then tel.oficina else '' end) TITULAR_OFICINA    ");
	     stringSqlQuery.append("         , max(case when tel.numero_referencia = 1 then tel.celular else '' end) TITULAR_CELULAR    ");
	     stringSqlQuery.append("         , max(case when tel.numero_referencia = 2 then tel.nombre else '' end) AVAL    ");
	     stringSqlQuery.append("         , max(case when tel.numero_referencia = 2 then tel.casa else '' end) AVAL_CASA    ");
	     stringSqlQuery.append("         , max(case when tel.numero_referencia = 2 then tel.oficina else '' end) AVAL_OFICINA    ");
	     stringSqlQuery.append("         , max(case when tel.numero_referencia = 2 then tel.celular else '' end) AVAL_CELULAR        ");
	     stringSqlQuery.append("         , max(case when tel.numero_referencia = 3 then tel.nombre else '' end) REF_1    ");
	     stringSqlQuery.append("         , max(case when tel.numero_referencia = 3 then tel.parentesco else '' end) REF_1_PARENTESCO    ");
	     stringSqlQuery.append("         , max(case when tel.numero_referencia = 3 then tel.casa else '' end) REF_1_CASA    ");
	     stringSqlQuery.append("         , max(case when tel.numero_referencia = 3 then tel.oficina else '' end) REF_1_OFICINA    ");
	     stringSqlQuery.append("         , max(case when tel.numero_referencia = 3 then tel.celular else '' end) REF_1_CELULAR    ");
	     stringSqlQuery.append("         , max(case when tel.numero_referencia = 4 then tel.nombre else '' end) REF_2    ");
	     stringSqlQuery.append("         , max(case when tel.numero_referencia = 4 then tel.parentesco else '' end) REF_2_PARENTESCO    ");
	     stringSqlQuery.append("         , max(case when tel.numero_referencia = 4 then tel.casa else '' end) REF_2_CASA    ");
	     stringSqlQuery.append("         , max(case when tel.numero_referencia = 4 then tel.oficina else '' end) REF_2_OFICINA    ");
	     stringSqlQuery.append("         , max(case when tel.numero_referencia = 4 then tel.celular else '' end) REF_2_CELULAR    ");
	     stringSqlQuery.append("         , max(case when tel.numero_referencia = 5 then tel.nombre else '' end) REF_3    ");
	     stringSqlQuery.append("         , max(case when tel.numero_referencia = 5 then tel.parentesco else '' end) REF_3_PARENTESCO    ");
	     stringSqlQuery.append("         , max(case when tel.numero_referencia = 5 then tel.casa else '' end) REF_3_CASA    ");
	     stringSqlQuery.append("         , max(case when tel.numero_referencia = 5 then tel.oficina else '' end) REF_3_OFICINA    ");
	     stringSqlQuery.append("         , max(case when tel.numero_referencia = 5 then tel.celular else '' end) REF_3_CELULAR    ");
	     stringSqlQuery.append("         from (    ");
	     stringSqlQuery.append("                     select op.id_oper ,p.id_rol, p.id_persona    ");
	     stringSqlQuery.append("                     , case  when p.id_rol = 1 then 1                  ");
	     stringSqlQuery.append("                             when p.id_rol = 2 then 2    ");
	     stringSqlQuery.append("                             when p.id_rol = 9 then ROW_NUMBER() OVER (partition by  op.id_oper,p.id_rol order by p.id_persona) + 2     ");
	     stringSqlQuery.append("                                               else 0 end numero_referencia     ");
	     stringSqlQuery.append("                     , max(case when p.id_rol = 1 then 'TITULAR'     ");
	     stringSqlQuery.append("                                when p.id_rol = 2 then 'AVAL'     ");
	     stringSqlQuery.append("                                                  else cp.descripcion end) PARENTESCO    ");
	     stringSqlQuery.append("                     , max(case when p.id_rol in (1,2) then per.nombre else rp.nombre || ' ' || rp.paterno || ' ' || rp.materno end) nombre    ");
	     stringSqlQuery.append("                     , max(case when t.cve_tipo_telefono = 1 then t.lada || ' ' || t.telefono  || ' ' || t.extension else '' end) casa    ");
	     stringSqlQuery.append("                     , max(case when t.cve_tipo_telefono = 2 then t.lada || ' ' || t.telefono  || ' ' || t.extension else '' end) oficina    ");
	     stringSqlQuery.append("                     , max(case when t.cve_tipo_telefono = 3 then t.lada || ' ' || t.telefono  || ' ' || t.extension else '' end) celular    ");
	     stringSqlQuery.append("                     from prospecto p    ");
	     stringSqlQuery.append("                     inner join operaciones op on p.id_pros_oper = op.id_pros_oper    ");
	     stringSqlQuery.append("                     left join (          ");
	     stringSqlQuery.append("                         select f.id_persona, 1 tipo_persona    ");
	     stringSqlQuery.append("                         , f.nombre || ' ' || f.paterno || ' ' || f.materno nombre    ");
	     stringSqlQuery.append("                         from fisicas f     ");
	     stringSqlQuery.append("                         union all    ");
	     stringSqlQuery.append("                         select m.id_persona, 2 tipo_persona    ");
	     stringSqlQuery.append("                         , m.razon_social nombre    ");
	     stringSqlQuery.append("                         from morales m                    ");
	     stringSqlQuery.append("                     ) per on p.id_persona = per.id_persona and p.tipo_persona = per.tipo_persona    ");
	     stringSqlQuery.append("                     left join ref_personales rp on p.id_persona = rp.id_ref_personales and p.id_rol = 9    ");
	     stringSqlQuery.append("                     left join cat_parentescos cp on rp.cve_parentesco = cp.cve_parentesco    ");
	     stringSqlQuery.append("                     left join telefonos t on p.id_accesorio = t.id_telefono                      ");
	     stringSqlQuery.append("                     where p.tipo_accesorio = 2 and p.id_rol in (1,2,9)                   ");
	     stringSqlQuery.append("                     group by op.id_oper,p.id_rol, p.id_persona    ");
	     stringSqlQuery.append("         ) tel    ");
	     stringSqlQuery.append("         group by tel.id_oper          ");
	     stringSqlQuery.append("     ) tr on o.id_oper = tr.id_oper    ");
	     stringSqlQuery.append("     left outer join (    ");
	     stringSqlQuery.append("           select op.id_oper,     ");
	     stringSqlQuery.append("           max(c.fecha_cobro) fecha_cobro,     ");
	     stringSqlQuery.append("           sum(nvl(dc.imp_cobro,0)) monto_cobro    ");
	     stringSqlQuery.append("           from cobros c    ");
	     stringSqlQuery.append("           inner join det_cobros dc on c.id_cobro = dc.id_cobro    ");
	     stringSqlQuery.append("           inner join operaciones op on dc.referencia = op.referencia_unica    ");
	     stringSqlQuery.append("           inner join (    ");
	     stringSqlQuery.append("               select op.id_oper, max(c.fecha_cobro) fecha_cobro    ");
	     stringSqlQuery.append("               from cobros c    ");
	     stringSqlQuery.append("               inner join det_cobros dc on c.id_cobro = dc.id_cobro    ");
	     stringSqlQuery.append("               inner join operaciones op on dc.referencia = op.referencia_unica    ");
	     stringSqlQuery.append("               where dc.id_det_cobro in (select ca.id_det_cobro from cobros_amortizacion ca)    ");
	     stringSqlQuery.append("               or dc.id_det_cobro in (select cp.id_det_cobro from cobros_penalizacion cp)        ");
	     stringSqlQuery.append("               group by op.id_oper    ");
	     stringSqlQuery.append("           ) u on op.id_oper = u.id_oper and c.fecha_cobro = u.fecha_cobro    ");
	     stringSqlQuery.append("               group by op.id_oper    ");
	     stringSqlQuery.append("     ) ult_cobro on ult_cobro.id_oper = o.id_oper    ");
	     stringSqlQuery.append("     left outer join  (    ");
	     stringSqlQuery.append("         select a.id_oper    ");
	     stringSqlQuery.append("         , max(case when  NVL(cobros_a.importe,0) < ROUND(NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0),2)      ");
	     stringSqlQuery.append("             then trunc(sysdate) - a.fecha_fin  else 0 end) dias_atraso    ");
	     stringSqlQuery.append("         , nvl(sum(round(nvl(a.amortizacion,0) + nvl(a.interes,0) + nvl(a.iva,0) + nvl(a.extra,0) + nvl(p.importe,0) + nvl(p.iva,0),2) -     ");
	     stringSqlQuery.append("         round(nvl(cobros_a.capital,0) + nvl(cobros_a.interes,0) + nvl(cobros_a.iva,0) + nvl(cobros_p.importe,0) + nvl(cobros_p.iva,0),2)),0) importe    ");
	     stringSqlQuery.append("         from amortizaciones a    ");
	     stringSqlQuery.append("         left outer join penalizaciones p on a.id_oper = p.id_oper and a.numero_recibo = p.aux_1    ");
	     stringSqlQuery.append("         left outer join (    ");
	     stringSqlQuery.append("              select ca.id_oper, ca.numero_recibo    ");
	     stringSqlQuery.append("              , sum(ca.amortizacion) capital    ");
	     stringSqlQuery.append("              , sum(ca.interes) interes    ");
	     stringSqlQuery.append("              , sum(ca.iva) iva    ");
	     stringSqlQuery.append("              , sum(ca.amortizacion + ca.interes + ca.iva) importe    ");
	     stringSqlQuery.append("              from cobros_amortizacion ca     ");
	     stringSqlQuery.append("              group by ca.id_oper, ca.numero_recibo    ");
	     stringSqlQuery.append("         ) cobros_a on cobros_a.id_oper = a.id_oper and cobros_a.numero_recibo = a.numero_recibo    ");
	     stringSqlQuery.append("         left outer join (    ");
	     stringSqlQuery.append("              select cp.id_penalizacion    ");
	     stringSqlQuery.append("              , sum(cp.importe) importe    ");
	     stringSqlQuery.append("              , sum(cp.iva) iva    ");
	     stringSqlQuery.append("              from cobros_penalizacion cp     ");
	     stringSqlQuery.append("              group by cp.id_penalizacion    ");
	     stringSqlQuery.append("         ) cobros_p on p.id_penalizacion = cobros_p.id_penalizacion    ");
	     stringSqlQuery.append("         group by a.id_oper    ");
	     stringSqlQuery.append("     ) imp on o.id_oper = imp.id_oper    ");
	     stringSqlQuery.append("     left join (    ");
	     stringSqlQuery.append("       select vcp.ID_PROS_OPER    ");
	     stringSqlQuery.append("       , case when vcp.tp = 2 then act.nombre_banxico else act2.nombre_banxico end actividad    ");
	     stringSqlQuery.append("       , case when vcp.tp = 2 then act.clave_banxico else act2.clave_banxico end clave_banxico    ");
	     stringSqlQuery.append("       from vw_clientes_prospecto vcp    ");
	     stringSqlQuery.append("       left outer join (    ");
	     stringSqlQuery.append("           select vcp.ID_PROS_OPER, vcp.id_persona, t.cve_clave_banxico, ctb.tipo_banxico,t.clave_banxico, t.nombre_banxico     ");
	     stringSqlQuery.append("           from vw_clientes_prospecto vcp    ");
	     stringSqlQuery.append("           left outer join prospecto p on vcp.id_pros_oper = p.id_pros_oper and p.tipo_accesorio = 15 and p.status_activo = 'S' and p.id_rol = 1 and p.tipo_persona = 2    ");
	     stringSqlQuery.append("           left outer join inf_economica_moral iem on p.id_accesorio = iem.id_iem    ");
	     stringSqlQuery.append("           left outer join cat_claves_banxico t on iem.cve_clave_banxico = t.cve_clave_banxico            ");
	     stringSqlQuery.append("           left outer join cat_tipos_banxico ctb on t.cve_tipo_banxico = ctb.cve_tipo_banxico    ");
	     stringSqlQuery.append("       ) act on vcp.ID_PROS_OPER = act.id_pros_oper and  vcp.id_persona = act.id_persona     ");
	     stringSqlQuery.append("       left outer join fisicas f on vcp.id_persona = f.id_persona     ");
	     stringSqlQuery.append("       left outer join (    ");
	     stringSqlQuery.append("           select t.cve_clave_banxico, ctb.tipo_banxico,t.clave_banxico, t.nombre_banxico     ");
	     stringSqlQuery.append("           from cat_claves_banxico t    ");
	     stringSqlQuery.append("           inner join cat_tipos_banxico ctb on t.cve_tipo_banxico = ctb.cve_tipo_banxico    ");
	     stringSqlQuery.append("       ) act2 on f.cve_clave_banxico = act2.cve_clave_banxico     ");
	     stringSqlQuery.append("     ) ie on o.ID_PROS_OPER = ie.ID_PROS_OPER    ");
	     stringSqlQuery.append("     left join ( ");
	     stringSqlQuery.append("       select p.id_pros_oper AS id_pros_oper ");
	     stringSqlQuery.append("         , MAX( case when P.ID_ROL =1 then round(months_between(trunc(sysdate),trunc(nvl(pf.inicio_laboral,sysdate)))/12,1) else 0 end ) AS antiguedad_tit ");
	     stringSqlQuery.append("         , MAX( case when P.ID_ROL =1 then nvl(e.puesto,e.nombre) else '' end) AS actividad ");
	     stringSqlQuery.append("         , max( case when P.ID_ROL =1 then cec.descripcion else '' end ) edo_Civil_tit ");
	     stringSqlQuery.append("         , max( case when P.ID_ROL =2 then cec.descripcion else '' end ) edo_Civil_aval ");
	     stringSqlQuery.append("         from prospecto p    ");
	     stringSqlQuery.append("         left join prospectos_fisicos pf on p.id_accesorio = pf.id_pros_fisico and p.tipo_accesorio = 4    ");
	     stringSqlQuery.append("         left join empleos e on p.id_accesorio = e.id_empleo and p.tipo_accesorio = 3    ");
	     stringSqlQuery.append("         left join cat_estados_civil cec on cec.cve_edo_civil = pf.cve_edo_civil    ");
	     stringSqlQuery.append("         where  p.status_activo = 'S' and p.tipo_accesorio in (4,3)      ");
	     stringSqlQuery.append("         GROUP BY P.ID_PROS_OPER    ");
	     stringSqlQuery.append("     ) emp on o.id_pros_oper = emp.id_pros_oper    ");
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		String aux = "where";
		
		if (idPropietariosArray != null && idPropietariosArray.length > 0){
			stringSqlQuery.append(aux + " o.id_propietario in (:idPropietario) ");
			aux = "and";
		}
		
		if (estatusCartera != null) {
			stringSqlQuery.append( aux +" po.cve_status in (:estatusCartera) ");
			if (EstatusOperacionGrupos.LIQUIDADOS.getClave().equals(estatusCartera)){
				 stringSqlQuery.append("and (o.fecha_firma + ((cot.plazo+12) / 12) * 365) > sysdate ");
			}
			aux = "and";
		}
		 
		
	}

	@Override
	protected void addOptionalParameters(Query query) {
		
		if (idPropietariosArray != null && idPropietariosArray.length > 0) {
			
			Long[] propietarios = new Long[0];	
			for (Long id: idPropietariosArray) {
				if(Propietario.CIBANCO.getId().equals(id)) {
					if (carterasCIBanco != null && carterasCIBanco.length > 0){
						propietarios = (Long[]) ArrayUtils.addAll(propietarios, carterasCIBanco);
					} else {
						propietarios = (Long[]) ArrayUtils.addAll(propietarios, Propietario.CIBANCO.getClavesCatalogo());
					}
				} else {
					propietarios = (Long[]) ArrayUtils.add(propietarios,id);
				}
			}
			query.setParameterList("idPropietario", propietarios);
		}

		if (estatusCartera != null) {
			EstatusOperacionGrupos estatusOperacionGrupo = EstatusOperacionGrupos.getEstatusOperacionById(estatusCartera);
			query.setParameterList("estatusCartera", estatusOperacionGrupo.getGroup());
		}
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("    ORDER BY o.fecha_activacion desc    ");
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(RptCobDemografico.class);		
	}
}
