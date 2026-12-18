package finanmadrid.persistencia.filters.procesos.estadoCuenta;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlEstadoCuenta;

/**
 * Regresa los recibos exigibles mas recientes de los contratos vigentes
 * 
 * 
 * @author jobernal
 * 
 */
public class RespaldoEstadosDeCuentaSqlFilter extends SqlFilter {

	public RespaldoEstadosDeCuentaSqlFilter() {

	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {

		stringSqlQuery.append(" SELECT ");
		// [HH]/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
		// ");
		stringSqlQuery.append(" ope.id_oper, ");
		stringSqlQuery.append(" ':'||'HH'||'|'                                                              || ");
		stringSqlQuery.append(" '|'||CASE WHEN fis.nombre IS NOT NULL ");
		stringSqlQuery.append(" THEN NVL(fis.nombre, '') || ' ' || NVL(fis.paterno, '') || ' ' || NVL(fis.materno, '') ");
		stringSqlQuery.append(" ELSE NVL(mor.razon_social, '') ");
		stringSqlQuery.append(" END                                                                         || ");

		stringSqlQuery.append(" '|'||dom.calle                                                              || ");
		stringSqlQuery.append(" '|'||dom.numero_ext                                                         || ");
		stringSqlQuery.append(" '|'||dom.numero_int                                                         || ");
		stringSqlQuery.append(" '|'||dom.colonia                                                            || ");
		stringSqlQuery.append(" '|'||dom.cp                                                                 || ");
		stringSqlQuery.append(" '|'||ciu.descripcion                                                        || ");
		stringSqlQuery.append(" '|'||edo.descripcion                                                        || ");
		stringSqlQuery.append(" '|'||CASE WHEN fis.nombre IS NOT NULL    ");
		stringSqlQuery.append(" THEN fis.id_persona    ");
		stringSqlQuery.append(" ELSE mor.id_persona    ");
		stringSqlQuery.append(" END                                                                         ||  ");
		stringSqlQuery.append(" '|'||CASE WHEN fis.nombre IS NOT NULL    ");
		stringSqlQuery.append(" THEN fis.rfc    ");
		stringSqlQuery.append(" ELSE mor.rfc       ");
		stringSqlQuery.append(" END                                                                         || ");
		stringSqlQuery.append(" '|'||'MONEDA NACIONAL'                                                      || ");
		stringSqlQuery.append(" '|'||add_months(last_day(trunc(SYSDATE))+1,-1)                              || ");
		stringSqlQuery.append(" '|'||last_day(trunc(SYSDATE))                                               || ");
		stringSqlQuery.append(" '|'||to_char(last_day(trunc(SYSDATE)) - add_months(last_day(trunc(SYSDATE))+1,-1))   || ");
		stringSqlQuery.append(" '|'||'CREDITO AUTO'                                                         || ");
		stringSqlQuery.append(" '|'||ope.numero_contrato                                                    ||  ");
		stringSqlQuery.append(" '|'||fac.cat                                                                ||  ");
		stringSqlQuery.append(" '|'||DCOT.Mnto_Ini_cred                                                     ||  ");
		stringSqlQuery.append(" '|'||DCOT.Fch_Otrgmto_Ctrto                                                 ||  ");
		stringSqlQuery.append(" '|'||DCOT.Forma_Pago                                                        ||  ");
		stringSqlQuery.append(" '|'||TRUNC(SYSDATE)                                                         ||  ");
		stringSqlQuery.append(" '|'||DPRE.Prx_Rec_Exg                                                       ||  ");
		stringSqlQuery.append(" '|'||DCOT.plazo                                                             ||  ");
		stringSqlQuery.append(" '|'||nvl(DPRE.Prx_Rec_Exg - 1,0)                                            ||  ");
		stringSqlQuery.append(" '|'||nvl(DPRE.Pag_Pend, 0)                                                  ||  ");
		stringSqlQuery.append(" '|'||'0'                                                                    HH  ");

		// --[IP]/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
		stringSqlQuery.append(" ,'|'||':'||'IP'||'|'                                                        || ");
		stringSqlQuery.append(" '|'||lpad(DVDO.Capital_Vdo,19)                                              || ");
		stringSqlQuery.append(" '|'||lpad(DVDO.Interes_Vdo,19)                                              || ");
		stringSqlQuery.append(" '|'||DVDO.Iva_Vdo                                                           || ");
		stringSqlQuery.append(" '|'||DVDO.Pena_Vdo                                                          || ");
		stringSqlQuery.append(" '|'||DVDO.Pena_Iva_Vdo                                                      || ");
		stringSqlQuery.append(" '|'||'120'                                                                  IP ");

		// --[DD
		// IVA]/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
		stringSqlQuery.append(" ,'|'||':'||'DD'||'|'                                                         || ");
		stringSqlQuery.append(" '|'||to_char(DCOB.DD2, 'DD/MON')                                            || ");
		stringSqlQuery.append(" '|'||'IVA'                                                                  || ");
		stringSqlQuery.append(" '|'||null                                                                   || ");
		//stringSqlQuery.append(" '|'||lpad(DCOB.Mora_Iva,19)                                                 DDIVA ");
		stringSqlQuery.append(" '|'|| ");
		stringSqlQuery.append(" case when DCOB.Mora_Iva > 0 THEN ");
		stringSqlQuery.append(" lpad(DCOB.Mora_Iva,19) ");
		stringSqlQuery.append(" ELSE 'CAMPO_VACIO' end as DDIVA "); 


		// --[DD INTERES
		// MORATORIO]/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
		stringSqlQuery.append(" ,'|'||':'||'DD'||'|'                                                         || ");
		stringSqlQuery.append(" '|'||to_char(DCOB.DD2, 'DD/MON')                                            || ");
		stringSqlQuery.append(" '|'||'INTERES MORATORIO'                                                    || ");
		stringSqlQuery.append(" '|'||null                                                                   || ");
		//stringSqlQuery.append(" '|'||lpad(DCOB.Mora_Importe,19)                                             DDINTMOR ");
		stringSqlQuery.append(" '|'|| ");
		stringSqlQuery.append(" case when DCOB.Mora_Importe > 0 THEN ");
		stringSqlQuery.append(" lpad(DCOB.Mora_Importe,19) ");
		stringSqlQuery.append(" ELSE 'CAMPO_VACIO' end as DDINTMOR ");

		// --[DD IVA
		// INTERESES]/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
		stringSqlQuery.append(" ,'|'||':'||'DD'||'|'                                                         || ");
		stringSqlQuery.append(" '|'||to_char(DCOB.DD2, 'DD/MON')                                            || ");
		stringSqlQuery.append(" '|'||'IVA INTERESES'                                                        || ");
		stringSqlQuery.append(" '|'||null                                                                   || ");
		//stringSqlQuery.append(" '|'||lpad(DCOB.Iva,19)                                                      DDIVAINT ");
		stringSqlQuery.append(" '|'|| ");
		stringSqlQuery.append(" case when DCOB.Iva > 0 THEN ");
		stringSqlQuery.append(" lpad(DCOB.Iva,19) ");
		stringSqlQuery.append(" ELSE 'CAMPO_VACIO' end as DDIVAINT ");

		// --[DD INTERES
		// VENCIDO]/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
		stringSqlQuery.append(" ,'|'||':'||'DD'||'|'                                                         || ");
		stringSqlQuery.append(" '|'||to_char(DCOB.DD2, 'DD/MON')                                            || ");
		stringSqlQuery.append(" '|'||'INTERES VENCIDO'                                                      || ");
		stringSqlQuery.append(" '|'||null                                                                   || ");
		//stringSqlQuery.append(" '|'||lpad(DCOB.Interes,19)                                                  DDINTVEN ");
		stringSqlQuery.append(" '|'|| ");
		stringSqlQuery.append(" case when DCOB.Interes > 0 THEN ");
		stringSqlQuery.append(" lpad(DCOB.Interes,19) ");
		stringSqlQuery.append(" ELSE 'CAMPO_VACIO' end as DDINTVEN "); 


		// --[DD CAPITAL
		// VENCIDO]/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
		stringSqlQuery.append(" ,'|'||':'||'DD'||'|'                                                         || ");
		stringSqlQuery.append(" '|'||to_char(DCOB.DD2, 'DD/MON')                                            || ");
		stringSqlQuery.append(" '|'||'CAPITAL VENCIDO'                                                      || ");
		stringSqlQuery.append(" '|'||null                                                                   || ");
		//stringSqlQuery.append(" '|'||lpad(DCOB.Capital,19)                                                  DDCAPVENC ");
		stringSqlQuery.append(" '|'|| ");
		stringSqlQuery.append(" case when DCOB.Capital > 0 THEN ");
		stringSqlQuery.append(" lpad(DCOB.Capital,19) ");
		stringSqlQuery.append(" ELSE 'CAMPO_VACIO' end as DDCAPVENC ");

		// --[FL]/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
		stringSqlQuery.append(" ,'|'||':'||'FL'||'|'                                                         || ");
		stringSqlQuery.append(" '|'||TRUNC(SYSDATE)                                                         || ");
		stringSqlQuery.append(" '|'||lpad(DPRE.Cap_Vgte,19)                                                 || ");
		stringSqlQuery.append(" '|'||DCOT.Tasa_Int_Anual                                                    FL ");

		// --[FP]/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
		stringSqlQuery.append(" ,'|'||':'||'FP'||'|'                                                         || ");
		stringSqlQuery.append(" '|'||lpad(DCOB.Capital,19)                                                  || ");
		stringSqlQuery.append(" '|'||lpad(DCOB.Interes,19)                                                  || ");
		stringSqlQuery.append(" '|'||lpad(DCOB.Iva,19)                                                      FP ");

		// --[TT]/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
		stringSqlQuery.append(" ,'|'||':'||'TT'||'|'                                                         || ");
		stringSqlQuery.append(" '|'||add_months(TRUNC(SYSDATE),1)                                           TT ");

		// --[SU]/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
		stringSqlQuery.append(" ,'|'||':'||'SU'||'|'                                                         || ");
		stringSqlQuery.append(" '|'||lpad(NVL((DVDO.Capital_Vdo + DVDO.Interes_Vdo + DVDO.Iva_Vdo  ");
		stringSqlQuery.append(" + DVDO.Pena_Vdo + DVDO.Pena_Iva_Vdo) - (DVDO.Cob_Capital_Vdo  ");
		stringSqlQuery.append(" + DVDO.Cob_Interes_Vdo + DVDO.Cob_Iva_Vdo + DVDO.Cob_Pena_Vdo  ");
		stringSqlQuery.append(" + DVDO.Cob_Pena_Iva_Vdo ),0),19)                                       || ");
		stringSqlQuery.append(" '|'||lpad(NVL((DCOB.Amortizacion + DCOB.Interes_amor + DCOB.Iva_amor  ");
		stringSqlQuery.append(" + DCOB.Extra_Amor + DCOB.Mora_amor + DCOB.Iva_Mora_amor )  ");
		stringSqlQuery.append(" - (DCOB.Capital + DCOB.Interes + DCOB.Iva + DCOB.Mora_Importe  ");
		stringSqlQuery.append(" + DCOB.Mora_Iva ),0),19)                                               ||    ");
		stringSqlQuery.append(" '|'||lpad(NVL((DVDO.Capital_Vdo + DVDO.Interes_Vdo + DVDO.Iva_Vdo  ");
		stringSqlQuery.append(" + DVDO.Pena_Vdo + DVDO.Pena_Iva_Vdo) - (DVDO.Cob_Capital_Vdo  ");
		stringSqlQuery.append(" + DVDO.Cob_Interes_Vdo + DVDO.Cob_Iva_Vdo + DVDO.Cob_Pena_Vdo  ");
		stringSqlQuery.append(" + DVDO.Cob_Pena_Iva_Vdo) + ");
		stringSqlQuery.append(" (DCOB.Amortizacion + DCOB.Interes_amor + DCOB.Iva_amor  ");
		stringSqlQuery.append(" + DCOB.Extra_Amor + DCOB.Mora_amor + DCOB.Iva_Mora_amor )  ");
		stringSqlQuery.append(" - (DCOB.Capital + DCOB.Interes + DCOB.Iva + DCOB.Mora_Importe  ");
		stringSqlQuery.append(" + DCOB.Mora_Iva),0),19)||'|'                                           SU    ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {

		StringBuffer SQL = new StringBuffer();
		// ///////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
		stringSqlQuery
				.append("FROM operaciones ope INNER JOIN prospecto_operaciones poo ON ope.id_pros_oper = poo.id_pros_oper AND ope.id_propietario = 2 AND poo.cve_status IN (7,8,19,20,23,25) LEFT JOIN fisicas fis ON TRIM(poo.rfc) = TRIM(fis.rfc) LEFT JOIN morales mor ON TRIM(poo.rfc) = TRIM(mor.rfc) INNER JOIN vw_prospectos_domicilio pdo ON ope.id_pros_oper = pdo.id_pros_oper INNER JOIN domicilios dom ON pdo.id_domicilio = dom.id_domicilio INNER JOIN cat_ciudades ciu ON dom.cve_ciudad = ciu.cve_ciudad INNER JOIN cat_estados edo ON dom.cve_estado = edo.cve_estado LEFT JOIN prospecto pro ON poo.id_pros_oper = pro.id_pros_oper AND pro.tipo_persona = 1 AND pro.tipo_accesorio = 4 AND pro.id_rol = 1 INNER JOIN prospectos_fisicos pfi ON pro.id_accesorio = pfi.id_pros_fisico ");

		// ************************************* Datos Cotización
		 
		stringSqlQuery.append("LEFT JOIN ");
		stringSqlQuery.append("( ");
		stringSqlQuery.append("    SELECT ");
		stringSqlQuery.append("        ope.id_oper , ");
		stringSqlQuery.append("        ope.numero_contrato , ");
		stringSqlQuery.append("        ope.fecha_activacion Fch_Otrgmto_Ctrto , ");
		stringSqlQuery.append("        amor.fecha_fin + 1 Fch_Vto , ");
		stringSqlQuery.append("        cot.plazo , ");
		stringSqlQuery.append("        CASE ");
		stringSqlQuery.append("            WHEN cot.domiciliado = 'S' ");
		stringSqlQuery.append("            THEN 'DOMICILIADO' ");
		stringSqlQuery.append("            ELSE 'REFERENCIADO' ");
		stringSqlQuery.append("        END Forma_Pago , ");
		stringSqlQuery.append("        cta.tasa_base Tasa_Int_Anual , ");
		stringSqlQuery.append("        last_day(cot.fecha_fin) + 1 Fch_Vto_Ctrto , ");
		stringSqlQuery.append("        amor.insoluto Mnto_Ini_cred ");
		stringSqlQuery.append("    FROM ");
		stringSqlQuery.append("        operaciones ope ");
		stringSqlQuery.append("    INNER JOIN prospecto_operaciones poo ");
		stringSqlQuery.append("    ON ");
		stringSqlQuery.append("        ope.id_pros_oper = poo.id_pros_oper ");
		stringSqlQuery.append("    AND ope.id_propietario = 2 ");
		stringSqlQuery.append("    AND poo.cve_status IN (7,8,19,20,23,25) ");
		stringSqlQuery.append("    INNER JOIN prospecto pro ");
		stringSqlQuery.append("    ON ");
		stringSqlQuery.append("        poo.id_pros_oper = pro.id_pros_oper ");
		stringSqlQuery.append("    AND pro.tipo_accesorio = 8 ");
		stringSqlQuery.append("    AND pro.status_activo = 'S' ");
		stringSqlQuery.append("    INNER JOIN cotizaciones cot ");
		stringSqlQuery.append("    ON ");
		stringSqlQuery.append("        pro.id_accesorio = cot.id_cotizacion ");
		stringSqlQuery.append("    INNER JOIN condiciones_tarifa cta ");
		stringSqlQuery.append("    ON ");
		stringSqlQuery.append("        cot.id_condicion = cta.id_condicion ");
		stringSqlQuery.append("    INNER JOIN amortizaciones amor ");
		stringSqlQuery.append("    ON ");
		stringSqlQuery.append("        ope.id_oper = amor.id_oper ");
		stringSqlQuery.append("    AND amor.numero_recibo = 1 ");
		stringSqlQuery.append(") ");
		stringSqlQuery.append("DCOT ON DCOT.id_oper = ope.id_oper ");

		// ************************************* Recibo proximo y ultimo exigible
		
		stringSqlQuery.append("LEFT JOIN ");
		stringSqlQuery.append("( ");
		stringSqlQuery.append("    SELECT ");
		stringSqlQuery.append("        ope.id_oper , ");
		stringSqlQuery.append("        ope.numero_contrato , ");
		stringSqlQuery.append("        MIN(amo.numero_recibo) Prx_Rec_Exg , ");
		stringSqlQuery.append("        MAX(amo.numero_recibo) Ult_Rec_Exg , ");
		stringSqlQuery.append("        MAX(amo.insoluto) Cap_Vgte , ");
		stringSqlQuery.append("        CASE ");
		stringSqlQuery.append("            WHEN MAX(amo.numero_recibo) - MIN(amo.numero_recibo+1) < 0 ");
		stringSqlQuery.append("            THEN 0 ");
		stringSqlQuery.append("            ELSE MAX(amo.numero_recibo) - MIN(amo.numero_recibo+1) ");
		stringSqlQuery.append("        END Pag_Pend ");
		stringSqlQuery.append("    FROM ");
		stringSqlQuery.append("        operaciones ope ");
		stringSqlQuery.append("    INNER JOIN amortizaciones amo ");
		stringSqlQuery.append("    ON ");
		stringSqlQuery.append("        ope.id_oper = amo.id_oper ");
		stringSqlQuery.append("    AND TRUNC(amo.fecha_fin + 1) >= TRUNC(SYSDATE) ");
		stringSqlQuery.append("    GROUP BY ");
		stringSqlQuery.append("        ope.id_oper , ");
		stringSqlQuery.append("        ope.numero_contrato ");
		stringSqlQuery.append(") ");
		stringSqlQuery.append("DPRE ON DPRE.id_oper = ope.id_oper ");

		// ************************************* Adeudo Vencido
		
		stringSqlQuery.append("LEFT JOIN ");
		stringSqlQuery.append("( ");
		stringSqlQuery.append("    SELECT ");
		stringSqlQuery.append("        si.id_oper , ");
		stringSqlQuery.append("        SUM(si.Capital) Capital_Vdo , ");
		stringSqlQuery.append("        SUM(si.Interes) Interes_Vdo , ");
		stringSqlQuery.append("        SUM(si.Iva) Iva_Vdo , ");
		stringSqlQuery.append("        MIN(si.numero_recibo) RIA , ");
		stringSqlQuery.append("        COUNT(si.numero_recibo) Num_Rec_Vdos , ");
		stringSqlQuery.append("        SUM(si.Cob_Capital) Cob_Capital_Vdo , ");
		stringSqlQuery.append("        SUM(si.Cob_Interes) Cob_Interes_Vdo , ");
		stringSqlQuery.append("        SUM(si.Cob_Iva) Cob_Iva_Vdo , ");
		stringSqlQuery.append("        SUM(si.Pena) Pena_Vdo , ");
		stringSqlQuery.append("        SUM(si.Pena_Iva) Pena_Iva_Vdo , ");
		stringSqlQuery.append("        SUM(si.Cob_Pena) Cob_Pena_Vdo , ");
		stringSqlQuery.append("        SUM(si.Cob_Pena_Iva) Cob_Pena_Iva_Vdo ");
		stringSqlQuery.append("    FROM ");
		stringSqlQuery.append("        ( ");
		stringSqlQuery.append("            SELECT ");
		stringSqlQuery.append("                a.id_oper , ");
		stringSqlQuery.append("                a.numero_recibo , ");
		stringSqlQuery.append("                a.amortizacion + a.extra Capital , ");
		stringSqlQuery.append("                a.interes Interes , ");
		stringSqlQuery.append("                a.iva Iva , ");
		stringSqlQuery.append("                NVL(cobro_amortizacion, 0) Cob_Capital , ");
		stringSqlQuery.append("                NVL(cobro_interes, 0) Cob_Interes , ");
		stringSqlQuery.append("                NVL(cobro_iva, 0) Cob_Iva , ");
		stringSqlQuery.append("                NVL(p.importe, 0) Pena , ");
		stringSqlQuery.append("                NVL(p.iva, 0) Pena_Iva , ");
		stringSqlQuery.append("                NVL(cobro_pena, 0) Cob_Pena , ");
		stringSqlQuery.append("                NVL(cobro_iva_pena, 0) Cob_Pena_Iva ");
		stringSqlQuery.append("            FROM ");
		stringSqlQuery.append("                amortizaciones a ");
		stringSqlQuery.append("            INNER JOIN operaciones o ");
		stringSqlQuery.append("            ON ");
		stringSqlQuery.append("                a.id_oper = o.id_oper ");
		stringSqlQuery.append("            INNER JOIN prospecto_operaciones po ");
		stringSqlQuery.append("            ON ");
		stringSqlQuery.append("                o.id_pros_oper = po.id_pros_oper ");
		stringSqlQuery.append("            LEFT JOIN ");
		stringSqlQuery.append("                ( ");
		stringSqlQuery.append("                    SELECT ");
		stringSqlQuery.append("                        ca.id_oper, ");
		stringSqlQuery.append("                        ca.numero_recibo, ");
		stringSqlQuery.append("                        SUM(ca.amortizacion) cobro_amortizacion, ");
		stringSqlQuery.append("                        SUM(ca.interes) cobro_interes, ");
		stringSqlQuery.append("                        SUM(ca.iva) cobro_iva ");
		stringSqlQuery.append("                    FROM ");
		stringSqlQuery.append("                        cobros_amortizacion ca ");
		stringSqlQuery.append("                    INNER JOIN amortizaciones a ");
		stringSqlQuery.append("                    ON ");
		stringSqlQuery.append("                        ca.id_oper = a.id_oper ");
		stringSqlQuery.append("                    AND ca.numero_recibo = a.numero_recibo ");
		stringSqlQuery.append("                    INNER JOIN det_cobros dc ");
		stringSqlQuery.append("                    ON ");
		stringSqlQuery.append("                        ca.id_det_cobro = dc.id_det_cobro ");
		stringSqlQuery.append("                    AND dc.id_tipo_aplicacion_cobro IN (1, 2, 3, 4, 5, 6, 10, 11, 12) ");
		stringSqlQuery.append("                    GROUP BY ");
		stringSqlQuery.append("                        ca.id_oper, ");
		stringSqlQuery.append("                        ca.numero_recibo ");
		stringSqlQuery.append("                ) ");
		stringSqlQuery.append("                cca ");
		stringSqlQuery.append("            ON ");
		stringSqlQuery.append("                cca.id_oper = a.id_oper ");
		stringSqlQuery.append("            AND cca.numero_recibo = a.numero_recibo ");
		stringSqlQuery.append("            LEFT JOIN penalizaciones p ");
		stringSqlQuery.append("            ON ");
		stringSqlQuery.append("                p.id_oper = a.id_oper ");
		stringSqlQuery.append("            AND p.aux_1 = a.numero_recibo ");
		stringSqlQuery.append("            LEFT JOIN ");
		stringSqlQuery.append("                ( ");
		stringSqlQuery.append("                    SELECT ");
		stringSqlQuery.append("                        p.id_oper, ");
		stringSqlQuery.append("                        MAX(p.id_penalizacion) id_penalizacion, ");
		stringSqlQuery.append("                        aux_1 numero_recibo, ");
		stringSqlQuery.append("                        SUM(cp.importe) cobro_pena, ");
		stringSqlQuery.append("                        SUM(cp.iva) cobro_iva_pena ");
		stringSqlQuery.append("                    FROM ");
		stringSqlQuery.append("                        penalizaciones p ");
		stringSqlQuery.append("                    LEFT JOIN cobros_penalizacion cp ");
		stringSqlQuery.append("                    ON ");
		stringSqlQuery.append("                        cp.id_penalizacion = p.id_penalizacion ");
		stringSqlQuery.append("                    INNER JOIN det_cobros dc ");
		stringSqlQuery.append("                    ON ");
		stringSqlQuery.append("                        dc.id_det_cobro = cp.id_det_cobro ");
		stringSqlQuery.append("                    AND dc.id_tipo_aplicacion_cobro IN (1, 2, 3, 4, 5, 6, 10, 11, 12) ");
		stringSqlQuery.append("                    GROUP BY ");
		stringSqlQuery.append("                        p.id_oper, ");
		stringSqlQuery.append("                        aux_1 ");
		stringSqlQuery.append("                ) ");
		stringSqlQuery.append("                ccp ");
		stringSqlQuery.append("            ON ");
		stringSqlQuery.append("                ccp.id_penalizacion = p.id_penalizacion ");
		stringSqlQuery.append("            WHERE ");
		stringSqlQuery.append("                ( ");
		stringSqlQuery.append("                    a.amortizacion + a.extra + a.interes + a.iva > NVL(cobro_amortizacion, 0) + NVL(cobro_interes, 0) + NVL(cobro_iva, 0) ");
		stringSqlQuery.append("                ) ");
		stringSqlQuery.append("            AND fecha_fin + 1 < SYSDATE ");
		stringSqlQuery.append("        ) ");
		stringSqlQuery.append("        si ");
		stringSqlQuery.append("    GROUP BY ");
		stringSqlQuery.append("        si.id_oper ");
		stringSqlQuery.append(") ");
		stringSqlQuery.append("DVDO ON DVDO.id_oper = ope.id_oper ");

		// ************************************* Cobros amortizacion
		
		stringSqlQuery.append("LEFT JOIN ");
		stringSqlQuery.append("( ");
		stringSqlQuery.append("    SELECT ");
		stringSqlQuery.append("        oper.id_oper ");
		stringSqlQuery.append("        , ");
		stringSqlQuery.append("        dcob.fecha_aplicacion DD2 ");
		stringSqlQuery.append("        , ");
		stringSqlQuery.append("        SUM(NVL(camo.amortizacion,0)) Capital , ");
		stringSqlQuery.append("        SUM(NVL(camo.interes,0)) Interes , ");
		stringSqlQuery.append("        SUM(NVL(camo.iva,0)) Iva , ");
		stringSqlQuery.append("        SUM(NVL(cpen.importe, 0)) Mora_Importe , ");
		stringSqlQuery.append("        SUM(NVL(cpen.iva, 0)) Mora_Iva , ");
		stringSqlQuery.append("        SUM(NVL(amor.amortizacion,0)) Amortizacion , ");
		stringSqlQuery.append("        SUM(NVL(amor.interes,0)) Interes_amor , ");
		stringSqlQuery.append("        SUM(NVL(amor.iva,0)) Iva_amor , ");
		stringSqlQuery.append("        SUM(NVL(amor.extra,0)) Extra_Amor , ");
		stringSqlQuery.append("        SUM(NVL(pena.importe,0)) Mora_amor , ");
		stringSqlQuery.append("        SUM(NVL(pena.iva,0)) Iva_Mora_amor , ");
		stringSqlQuery.append("        oper.numero_contrato DD6 ");
		stringSqlQuery.append("    FROM ");
		stringSqlQuery.append("        operaciones oper ");
		stringSqlQuery.append("    INNER JOIN amortizaciones amor ");
		stringSqlQuery.append("    ON ");
		stringSqlQuery.append("        oper.id_oper = amor.id_oper ");
		
		stringSqlQuery.append("    INNER JOIN cobros_amortizacion camo ");
		stringSqlQuery.append("    ON ");
		stringSqlQuery.append("        amor.id_oper = camo.id_oper ");
		stringSqlQuery.append("    AND amor.numero_recibo = camo.numero_recibo ");
		stringSqlQuery.append("    INNER JOIN det_cobros dcob ");
		stringSqlQuery.append("    ON ");
		stringSqlQuery.append("        camo.id_det_cobro = dcob.id_det_cobro ");
		stringSqlQuery.append("    AND TO_CHAR(dcob.fecha_aplicacion, 'YYYYMM') = TO_CHAR(SYSDATE,'YYYYMM')  ");
		stringSqlQuery.append("    LEFT JOIN penalizaciones pena ");
		stringSqlQuery.append("    ON ");
		stringSqlQuery.append("        amor.id_oper = pena.id_oper ");
		stringSqlQuery.append("    AND amor.numero_recibo = pena.aux_1 ");
		stringSqlQuery.append("    LEFT JOIN cobros_penalizacion cpen ");
		stringSqlQuery.append("    ON ");
		stringSqlQuery.append("        pena.id_penalizacion = cpen.id_penalizacion ");
		stringSqlQuery.append("    AND cpen.id_det_cobro = camo.id_det_cobro ");
		stringSqlQuery.append("    GROUP BY ");
		stringSqlQuery.append("        oper.id_oper , ");
		stringSqlQuery.append("        oper.numero_contrato ");
		stringSqlQuery.append("        , ");
		stringSqlQuery.append("        dcob.fecha_aplicacion ");
		stringSqlQuery.append(") ");
		stringSqlQuery.append("DCOB ON DCOB.id_oper = ope.id_oper ");

		// ************************************* CAT
		
		stringSqlQuery.append("LEFT JOIN ");
		stringSqlQuery.append("( ");
		stringSqlQuery.append("    SELECT ");
		stringSqlQuery.append("        df.id_oper , ");
		stringSqlQuery.append("        CASE ");
		stringSqlQuery.append("            WHEN MAX(k.cat) IS NULL ");
		stringSqlQuery.append("            THEN 0.00 ");
		stringSqlQuery.append("            ELSE MAX(k.cat) ");
		stringSqlQuery.append("        END CAT ");
		stringSqlQuery.append("    FROM ");
		stringSqlQuery.append("        fmatf_t_facturas k ");
		stringSqlQuery.append("    INNER JOIN fmatf_t_det_factura df ");
		stringSqlQuery.append("    ON ");
		stringSqlQuery.append("        df.id_factura = k.id_factura ");
		stringSqlQuery.append("    GROUP BY ");
		stringSqlQuery.append("        df.id_oper ");
		stringSqlQuery.append(") ");
		stringSqlQuery.append("FAC ON FAC.id_oper = ope.id_oper ");
		stringSqlQuery.append("WHERE ope.id_propietario = 2 ");
		
		//-----Para test solo un registro
		stringSqlQuery.append("AND rownum <=1 ");
		//-----
		
		stringSqlQuery.append("ORDER BY ope.id_oper");
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {

	}

	@Override
	protected void addOptionalParameters(Query query) {

	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {

	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlEstadoCuenta.class);

	}

}
