package finanmadrid.persistencia.filters.procesos.estadoCuenta;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.constantes.ConstantesContable;
//import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.constantes.SiafaConstantes.PropietarioEdoCuenta;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlEstadoCuenta;

/**
 * Regresa los recibos exigibles mas recientes de los contratos vigentes
 * 
 * 
 * @author jobernal
 * Mod. rdiaz/OCT-13. Se actualiza la version de la rama de jobernal (Ago-2013)
 * @autohr MCHAVEZ - Actualización de versión. Contratos Beneficiados.
 * 
 */
public class EstadosDeCuentaSqlFilter extends SqlFilter {

	private Long[] contratos;
	private PropietarioEdoCuenta propietario;
	private Long periodo;
	
	private String anexo;
	private String propietariosAnexo;
	
	public EstadosDeCuentaSqlFilter(PropietarioEdoCuenta propietario, Long periodo) {		
		this.propietario = propietario;
		this.periodo = periodo;
	}
	
	public EstadosDeCuentaSqlFilter(Long[] contratos,String anexo, String propietariosAnexo) {		
		this.contratos = contratos;	
		this.anexo = anexo;
		this.propietariosAnexo = propietariosAnexo;
	}
	
	public EstadosDeCuentaSqlFilter(PropietarioEdoCuenta propietario, Long periodo,String anexo, String propietariosAnexo) {		
		this.propietario = propietario;
		this.periodo = periodo;
		this.anexo = anexo;
		this.propietariosAnexo = propietariosAnexo;

	}
	
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append(" SELECT  ope.id_oper,     ");
		stringSqlQuery.append(" ':'||'HH'||'|'                                                                          ||      ");
		stringSqlQuery.append(" '|'||CASE WHEN fis.nombre IS NOT NULL     ");
		stringSqlQuery.append(" THEN NVL(fis.nombre, '') || ' ' || NVL(fis.paterno, '') || ' ' || NVL(fis.materno, '')      ");
		stringSqlQuery.append(" ELSE NVL(mor.razon_social, '')   ");
		stringSqlQuery.append(" END                                                                                     ||        ");
		stringSqlQuery.append(" '|'||DDOM.calle                                                                         ||         ");
		stringSqlQuery.append(" '|'||DDOM.No_Exterior                                                                   ||      ");
		stringSqlQuery.append(" '|'||DDOM.No_Interior                                                                   ||        ");
		stringSqlQuery.append(" '|'||DDOM.colonia                                                                       ||        ");
		stringSqlQuery.append(" '|'||DDOM.CP                                                                            ||         ");
		stringSqlQuery.append(" '|'||DDOM.Del_Mun                                                                       ||         ");
		stringSqlQuery.append(" '|'||DDOM.Estado                                                                        ||        ");
		stringSqlQuery.append(" '|'                                                                                     ||    ");
		stringSqlQuery.append(" '|'||CASE WHEN fis.nombre IS NOT NULL      ");
		stringSqlQuery.append(" THEN fis.rfc      ");
		stringSqlQuery.append(" ELSE mor.rfc         ");
		stringSqlQuery.append(" END                                                                                     ||         ");		
		stringSqlQuery.append(" '|'||'MONEDA NACIONAL'                                                                  ||         ");
		stringSqlQuery.append(" '|'||('06/' || TO_CHAR(ADD_MONTHS(TRUNC(SYSDATE), -1)    , 'MM/YYYY'))                  ||         ");
		stringSqlQuery.append(" '|'||('05/' || TO_CHAR(SYSDATE, 'MM/YYYY'))                                             ||         ");
		stringSqlQuery.append(" '|'||TO_CHAR(TO_DATE('05/' || TO_CHAR(SYSDATE, 'MM/YYYY'), 'DD/MM/YYYY') -    ");
		stringSqlQuery.append(" TO_DATE('06/' || TO_CHAR(ADD_MONTHS(TRUNC(SYSDATE), -1)    , 'MM/YYYY'), 'DD/MM/YYYY') + 1) ||    ");
		stringSqlQuery.append(" '|'||'CREDITO AUTO'                                                                     ||      ");
		stringSqlQuery.append(" '|'||ope.numero_contrato                                                                ||         ");

		stringSqlQuery.append(" '|'||TO_CHAR(NVL(DCOT.Mnto_Ini_cred, 0), '999,999,999,990.99')                          ||         ");
		stringSqlQuery.append(" '|'||TO_CHAR(DCOT.Tasa_Int_Anual, '990.99')                                              ||         ");

		stringSqlQuery.append(" '|'||TO_CHAR(DCOT.Fch_Otrgmto_Ctrto,'DD/MM/YYYY')                                       ||         ");

		stringSqlQuery.append(" '|'||DCOT.Forma_Pago                                                                    ||         ");
		stringSqlQuery.append(" '|'||TO_CHAR(TRUNC(SYSDATE),'DD/MM/YYYY')                                               ||         ");
		stringSqlQuery.append(" '|'||CASE WHEN cde.id_oper is not null THEN (ROUND(TO_NUMBER(DPRE.Prx_Fch_Exg - DCOT.Fch_Vto_1er_Rec) / 30.4, 0) + 1) - cde.meses ELSE (ROUND(TO_NUMBER(DPRE.Prx_Fch_Exg - DCOT.Fch_Vto_1er_Rec) / 30.4, 0) + 1) END         ||         ");
		//stringSqlQuery.append(" '|'||(ROUND(TO_NUMBER(DPRE.Prx_Fch_Exg - DCOT.Fch_Vto_1er_Rec) / 30.4, 0) + 1)          ||         ");
		stringSqlQuery.append(" '|'||DCOT.plazo                                                                         ||         ");
		stringSqlQuery.append(" '|'||CASE WHEN cde.id_oper is not null THEN (ROUND((DPRE.Prx_Fch_Exg - DCOT.Fch_Vto_1er_Rec) / 30.4,0)) - cde.meses  ELSE (ROUND((DPRE.Prx_Fch_Exg - DCOT.Fch_Vto_1er_Rec) / 30.4,0)) END                      ||         ");
		stringSqlQuery.append(" '|'||CASE WHEN cde.id_oper is not null THEN (DCOT.plazo - ROUND((DPRE.Prx_Fch_Exg - DCOT.Fch_Vto_1er_Rec) / 30.4,0)) + cde.meses ELSE (DCOT.plazo - ROUND((DPRE.Prx_Fch_Exg - DCOT.Fch_Vto_1er_Rec) / 30.4,0))  END          ||       ");
		//stringSqlQuery.append(" '|'||(ROUND((DPRE.Prx_Fch_Exg - DCOT.Fch_Vto_1er_Rec) / 30.4,0))                     ||         ");
		//stringSqlQuery.append(" '|'||(DCOT.plazo - ROUND((DPRE.Prx_Fch_Exg - DCOT.Fch_Vto_1er_Rec) / 30.4,0))        ||       ");
		stringSqlQuery.append(" '|'||CASE WHEN ROUND(TO_NUMBER(DPRE.Prx_Fch_Exg - DCOT.Fch_Vto_1er_Rec) / 30.4, 0) + 1 = 1           ");
		stringSqlQuery.append(" THEN TO_CHAR(NVL(DCOT.Com_Apertura, 0), '999,999,999,990.99')      ");
		stringSqlQuery.append(" ELSE '0.00'      ");
		stringSqlQuery.append(" END                                                                                     ||         ");
		stringSqlQuery.append(" '|'||TO_CHAR ((LAST_DAY(TRUNC(SYSDATE)) + 1),'DD/MM/YYYY')                              ||         ");
		stringSqlQuery.append(" '|'||NVL(DACA.Num_Aporta,  0)                                                           ||         ");
		stringSqlQuery.append(" '|'||TO_CHAR(NVL(DACA.Cob_Capital, 0), '999,999,999,990.99')                            ||         ");

		stringSqlQuery.append(" '|'||('06/' || TO_CHAR(ADD_MONTHS(TRUNC(SYSDATE), -1)    , 'MM/YYYY'))                  ||         ");
		stringSqlQuery.append(" '|'||('05/' || TO_CHAR(SYSDATE, 'MM/YYYY'))                                             ||        ");
		
		stringSqlQuery.append(" '|'|| 'CAT'									                                            ||        ");
		//stringSqlQuery.append(" '|'|| concat(trim(to_char(ROUND(NVL(cat.calculo, 0)*100,1), '999G999G999G999G990D0')),'%')    HH,        ");
		stringSqlQuery.append(" '|'|| concat(trim(to_char(NVL(dcot.cat, 0), '999G999G999G999G990D0')),'%')    HH,        ");


		stringSqlQuery.append(" '|'||':'||'IP'||'|'                                                                     ||        ");
		stringSqlQuery.append(" '|'||TO_CHAR(NVL(DVDO.Capital_Vdo  - DVDO.Cob_Capital_Vdo,  0), '999,999,999,990.99')   ||       ");
		//Saldo Vencido Comision
		stringSqlQuery.append(" '|'||TO_CHAR(NVL(DVDO.Comision_Vdo - DVDO.Cob_Comision_Vdo, 0),'999,999,999,990.99') || 	");
		stringSqlQuery.append(" '|'||TO_CHAR(NVL(DVDO.Iva_Comision_Vdo - DVDO.Cob_Iva_Comision_Vdo, 0),'999,999,999,990.99') || 	");		
		stringSqlQuery.append(" '|'||TO_CHAR(NVL(DVDO.Interes_Vdo  - DVDO.Cob_Interes_Vdo,  0), '999,999,999,990.99')   ||         ");
		stringSqlQuery.append(" '|'||TO_CHAR(NVL(DVDO.Iva_Vdo      - DVDO.Cob_Iva_Vdo,      0), '999,999,999,990.99')   ||          ");
		stringSqlQuery.append(" '|'                                                                                     ||    ");
		stringSqlQuery.append(" '|'                                                                                     ||     ");
		stringSqlQuery.append(" '|'                                                                                     ||     ");

		stringSqlQuery.append(" '|'||'60%'                                                                             IP,         ");

		stringSqlQuery.append(" '|'||':'||'DD'||'|'                                                                     ||         ");
		stringSqlQuery.append(" '|'||TO_CHAR(DCOBP.Mora_Fch_Cob, 'DD/MM/YYYY')                                              ||         ");
		stringSqlQuery.append(" '|'||'IVA MORATORIO'                                                                    ||       ");
		stringSqlQuery.append(" '|'                                                                                     ||            ");
		stringSqlQuery.append(" CASE WHEN DCOBP.Cob_Mora_Iva > 0      ");
		stringSqlQuery.append(" THEN '|'||TO_CHAR(DCOBP.Cob_Mora_Iva, '999,999,999,990.99')      ");
		stringSqlQuery.append(" ELSE 'CAMPO_VACIO'      ");
		stringSqlQuery.append(" END                                                                                     DDIVA,       ");

		stringSqlQuery.append(" '|'||':'||'DD'||'|'                                                                     ||         ");
		stringSqlQuery.append(" '|'||TO_CHAR(DCOBP.Mora_Fch_Cob, 'DD/MM/YYYY')                                              ||         ");
		stringSqlQuery.append(" '|'||'INTERES MORATORIO'                                                                ||            ");
		stringSqlQuery.append(" '|'                                                                                     ||            ");
		stringSqlQuery.append(" CASE WHEN DCOBP.Cob_Mora_Import > 0       ");
		stringSqlQuery.append(" THEN '|'||TO_CHAR(DCOBP.Cob_Mora_Import, '999,999,999,990.99')      ");
		stringSqlQuery.append(" ELSE 'CAMPO_VACIO'      ");
		stringSqlQuery.append(" END                                                                                     DDINTMOR,      ");

		stringSqlQuery.append(" '|'||':'||'DD'||'|'                                                                     ||        ");
		stringSqlQuery.append(" '|'||TO_CHAR(DCOB.Cob_Fecha, 'DD/MM/YYYY')                                                  ||         ");
		stringSqlQuery.append(" '|'||'IVA INTERESES'                                                                    ||       ");
		stringSqlQuery.append(" '|'                                                                                     ||            ");
		stringSqlQuery.append(" CASE WHEN DCOB.Cob_Iva > 0      ");
		stringSqlQuery.append(" THEN '|'||TO_CHAR(DCOB.Cob_Iva, '999,999,999,990.99')                                           ");
		stringSqlQuery.append(" ELSE 'CAMPO_VACIO'      ");
		stringSqlQuery.append(" END                                                                                     DDIVAINT,       ");

		stringSqlQuery.append(" '|'||':'||'DD'||'|'                                                                     ||         ");
		stringSqlQuery.append(" '|'||TO_CHAR(DCOB.Cob_Fecha, 'DD/MM/YYYY')                                                  ||         ");
		stringSqlQuery.append(" '|'||'INTERESES'                                                                        ||       ");
		stringSqlQuery.append(" '|'                                                                                     ||            ");
		stringSqlQuery.append(" CASE WHEN DCOB.Cob_Interes > 0      ");
		stringSqlQuery.append(" THEN '|'||TO_CHAR(DCOB.Cob_Interes, '999,999,999,990.99')      ");
		stringSqlQuery.append(" ELSE 'CAMPO_VACIO'      ");
		stringSqlQuery.append(" END                                                                                     DDINTVEN,       ");

		stringSqlQuery.append(" '|'||':'||'DD'||'|'                                                                     ||         ");
		stringSqlQuery.append(" '|'||TO_CHAR(DCOB.Cob_Fecha, 'DD/MM/YYYY')                                                  ||         ");
		stringSqlQuery.append(" '|'||'CAPITAL'                                                                          ||          ");
		stringSqlQuery.append(" '|'                                                                                     ||            ");
		stringSqlQuery.append(" CASE WHEN DCOB.Cob_Capital > 0      ");
		stringSqlQuery.append(" THEN '|'||TO_CHAR(DCOB.Cob_Capital, '999,999,999,990.99')      ");
		stringSqlQuery.append(" ELSE 'CAMPO_VACIO'      ");
		stringSqlQuery.append(" END                                                                                     DDCAPVENC,       ");
		
	       //Beneficio Inicio 
		stringSqlQuery.append(" '|'||':'||'DD'||'|'													 || 	 ");
		stringSqlQuery.append(" '|' ||TO_CHAR(DCOBB.Cob_Fecha_Com, 'DD/MM/YYYY') || '|' || 'IVA INTERES DIFERIMIENTO' || '|' || CASE   ");
		stringSqlQuery.append(" WHEN DCOBB.Cob_iva_comision > 0 THEN   ");
	    stringSqlQuery.append("       '|' || TO_CHAR(DCOBB.Cob_iva_comision, '999,999,999,990.99')   ");
	    stringSqlQuery.append("      ELSE   ");
	    stringSqlQuery.append("       'CAMPO_VACIO'   ");
	    stringSqlQuery.append("    END DDIVACOMVENC,   ");
	    stringSqlQuery.append(" '|'||':'||'DD'||'|'||'|'||  ");
	    stringSqlQuery.append("    TO_CHAR(DCOBB.Cob_Fecha_Com, 'DD/MM/YYYY') || '|' || 'INTERES DIFERIMIENTO' || '|' || CASE   ");
	    stringSqlQuery.append("      WHEN DCOBB.Cob_comision > 0 THEN   ");
	    stringSqlQuery.append("       '|' || TO_CHAR(DCOBB.Cob_comision, '999,999,999,990.99')   ");
	    stringSqlQuery.append("      ELSE   ");
	    stringSqlQuery.append("       'CAMPO_VACIO'   ");
	    stringSqlQuery.append("    END DDCOMVENC,   ");
	       //Beneficio Fin 		

		stringSqlQuery.append(" '|'||':'||'FL'||'|'                                                                     ||                        ");
		stringSqlQuery.append(" '|'||('05/' || TO_CHAR(SYSDATE, 'MM/YYYY'))                                             ||       ");
		//stringSqlQuery.append(" '|'||TO_CHAR(DPRE.Cap_Vgte - DPRE.Cob_Cap - NVL(DACAPER.Cob_Capital, 0),    ");
		//stringSqlQuery.append(" '999,999,999,990.99')                                                                   ||         ");
		stringSqlQuery.append(" '|'||TO_CHAR(DPRE.Cap_Vgte,    ");
		stringSqlQuery.append(" '999,999,999,990.99')                                                                   ||         ");		
		//Beneficio Pendiente Inicio
		stringSqlQuery.append(" '|'||TO_CHAR(DPEND.intereses,    ");
		stringSqlQuery.append(" '999,999,999,990.99')                                                                   ||         ");		
		//Beneficio Pendiente Fin
		stringSqlQuery.append(" '|'||TO_CHAR(DCOT.Tasa_Int_Anual, '990.9')                                              FL,        ");

		stringSqlQuery.append(" '|'||':'||'FP'||'|'                                                                     ||       ");
		stringSqlQuery.append(" '|'||TO_CHAR(CASE WHEN DPRE.Cob_Cap > DPRE.Cap_Exg THEN DPRE.Cap_Exg - DPRE.Cap_Exg ELSE DPRE.Cap_Exg - DPRE.Cob_Cap END, '999,999,999,990.99')                         ||          ");
		//Beneficio Inicio
		stringSqlQuery.append(" '|'||TO_CHAR(CASE WHEN NVL(DPRE.Cob_Com_Exg,0) > DPRE.Com_Exg THEN DPRE.Com_Exg - DPRE.Com_Exg ELSE DPRE.Com_Exg - NVL(DPRE.Cob_Com_Exg,0) END, '999,999,999,990.99')                         ||          ");
		stringSqlQuery.append(" '|'||TO_CHAR(CASE WHEN NVL(DPRE.Cob_Iva_Com_Exg,0) > DPRE.Iva_Com_Exg THEN DPRE.Iva_Com_Exg - DPRE.Iva_Com_Exg ELSE DPRE.Iva_Com_Exg - NVL(DPRE.Cob_Iva_Com_Exg,0) END, '999,999,999,990.99')                         ||          ");
		//Beneficio Fin
		stringSqlQuery.append(" '|'||TO_CHAR(CASE WHEN DPRE.Cob_Int > DPRE.Int_Exg THEN DPRE.Int_Exg - DPRE.Int_Exg ELSE DPRE.Int_Exg - DPRE.Cob_Int END, '999,999,999,990.99')                         ||          ");
		stringSqlQuery.append(" '|'||TO_CHAR(CASE WHEN DPRE.Cob_Iva > DPRE.Iva_exg THEN DPRE.Iva_exg - DPRE.Iva_exg ELSE DPRE.Iva_exg - DPRE.Cob_Iva END, '999,999,999,990.99')                         FP,            ");

		stringSqlQuery.append(" '|'||':'||'TT'||'|'                                                                     ||       ");
		stringSqlQuery.append(" '|'||('05/' || TO_CHAR(SYSDATE, 'MM/YYYY'))                                             TT,           ");

		stringSqlQuery.append(" '|'||':'||'SU'||'|'                                                                     ||       ");

//		stringSqlQuery.append(" '|'||TO_CHAR(NVL( (DVDO.Capital_Vdo  - DVDO.Cob_Capital_Vdo)    +      ");
//		stringSqlQuery.append(" (DVDO.Interes_Vdo  - DVDO.Cob_Interes_Vdo)    +      ");
//		stringSqlQuery.append(" (DVDO.Iva_Vdo      - DVDO.Cob_Iva_Vdo)        +        ");
//		stringSqlQuery.append(" (DVDO.Comision_Vdo - DVDO.Cob_Comision_Vdo)    +      ");
//		stringSqlQuery.append(" (DVDO.Iva_Comision_Vdo - DVDO.Cob_Iva_Comision_Vdo)        +        ");		
//		stringSqlQuery.append(" (DVDO.Pena_Vdo     - DVDO.Cob_Pena_Vdo)       +      ");
//		stringSqlQuery.append(" (DVDO.Pena_Iva_Vdo - DVDO.Cob_Pena_Iva_Vdo) , 0),    ");
//		stringSqlQuery.append(" '999,999,999,990.99')                                                                    ||       ");
//
//		stringSqlQuery.append(" '|'||TO_CHAR( (DPRE.Cap_Exg - DPRE.Cob_Cap) + (DPRE.Int_Exg - DPRE.Cob_Int) +    ");
//		stringSqlQuery.append(" (DPRE.Iva_Exg - DPRE.Cob_Iva) + (DPRE.Com_Exg) + (DPRE.Iva_Com_Exg) , '999,999,999,990.99')                      ||          ");
//
//		stringSqlQuery.append(" '|'||TO_CHAR(   NVL((DVDO.Capital_Vdo  - DVDO.Cob_Capital_Vdo)    +      ");
//		stringSqlQuery.append(" (DVDO.Interes_Vdo  - DVDO.Cob_Interes_Vdo)    +      ");
//		stringSqlQuery.append(" (DVDO.Iva_Vdo      - DVDO.Cob_Iva_Vdo)        +        ");
//		stringSqlQuery.append(" (DVDO.Comision_Vdo - DVDO.Cob_Comision_Vdo)    +      ");
//		stringSqlQuery.append(" (DVDO.Iva_Comision_Vdo - DVDO.Cob_Iva_Comision_Vdo)        +        ");			
//		stringSqlQuery.append(" (DVDO.Pena_Vdo     - DVDO.Cob_Pena_Vdo)       +      ");
//		stringSqlQuery.append(" (DVDO.Pena_Iva_Vdo - DVDO.Cob_Pena_Iva_Vdo), 0)  +       ");
//		stringSqlQuery.append(" NVL((DPRE.Cap_Exg      - DPRE.Cob_Cap)            +      ");
//		stringSqlQuery.append(" (DPRE.Com_Exg) + (DPRE.Iva_Com_Exg)            +    ");
//		stringSqlQuery.append(" (DPRE.Int_Exg      - DPRE.Cob_Int)            +    ");
//		stringSqlQuery.append(" (DPRE.Iva_Exg      - DPRE.Cob_Iva), 0),      ");
		
		stringSqlQuery.append(" '|'||TO_CHAR((NVL(DVDO.Capital_Vdo,0) - NVL(DVDO.Cob_Capital_Vdo,0))+      ");
		stringSqlQuery.append(" (NVL(DVDO.Interes_Vdo,0) - NVL(DVDO.Cob_Interes_Vdo,0)) +      ");
		stringSqlQuery.append(" (NVL(DVDO.Iva_Vdo,0) - NVL(DVDO.Cob_Iva_Vdo,0)) +        ");
		stringSqlQuery.append(" (NVL(DVDO.Comision_Vdo,0) - NVL(DVDO.Cob_Comision_Vdo,0)) +      ");
		stringSqlQuery.append(" (NVL(DVDO.Iva_Comision_Vdo,0) - NVL(DVDO.Cob_Iva_Comision_Vdo,0)) +        ");		
		stringSqlQuery.append(" (NVL(DVDO.Pena_Vdo,0) - NVL(DVDO.Cob_Pena_Vdo,0)) +     ");
		stringSqlQuery.append(" (NVL(DVDO.Pena_Iva_Vdo,0) - NVL(DVDO.Cob_Pena_Iva_Vdo,0)),    ");
		stringSqlQuery.append(" '999,999,999,990.99')                                                                    ||       ");

		stringSqlQuery.append(" '|'||TO_CHAR((CASE WHEN DPRE.Cob_Cap > DPRE.Cap_Exg THEN NVL(DPRE.Cap_Exg,0) ELSE NVL(DPRE.Cap_Exg,0) - NVL(DPRE.Cob_Cap,0) END) +    ");
		stringSqlQuery.append(" (CASE WHEN DPRE.Cob_Int > DPRE.Int_Exg THEN NVL(DPRE.Int_Exg,0) ELSE NVL(DPRE.Int_Exg,0) - NVL(DPRE.Cob_Int,0) END) + ");
		stringSqlQuery.append(" (CASE WHEN DPRE.Cob_Iva > DPRE.Iva_Exg THEN NVL(DPRE.Iva_Exg,0) ELSE NVL(DPRE.Iva_Exg,0) - NVL(DPRE.Cob_Iva,0) END) +  ");
		stringSqlQuery.append(" (CASE WHEN NVL(DPRE.Cob_Com_Exg,0) > NVL(DPRE.Com_Exg,0) THEN NVL(DPRE.Com_Exg,0) ELSE NVL(DPRE.Com_Exg,0) - NVL(DPRE.Cob_Com_Exg,0) END) +  ");
		stringSqlQuery.append(" (CASE WHEN NVL(DPRE.Cob_Iva_Com_Exg,0) > NVL(DPRE.Iva_Com_Exg,0) THEN NVL(DPRE.Iva_Com_Exg,0) ELSE NVL(DPRE.Iva_Com_Exg,0) - NVL(DPRE.Cob_Iva_Com_Exg,0) END)   ");
		stringSqlQuery.append(" , '999,999,999,990.99')                      ||          ");
		
		stringSqlQuery.append(" '|'||TO_CHAR(    (NVL(DVDO.Capital_Vdo,0) - NVL(DVDO.Cob_Capital_Vdo,0)) +  ");
		stringSqlQuery.append(" (NVL(DVDO.Interes_Vdo,0) - NVL(DVDO.Cob_Interes_Vdo,0)) + ");
		stringSqlQuery.append(" (NVL(DVDO.Iva_Vdo,0) - NVL(DVDO.Cob_Iva_Vdo,0)) + ");
		stringSqlQuery.append(" (NVL(DVDO.Comision_Vdo,0) - NVL(DVDO.Cob_Comision_Vdo,0)) +   ");
		stringSqlQuery.append(" (NVL(DVDO.Iva_Comision_Vdo,0) - NVL(DVDO.Cob_Iva_Comision_Vdo,0)) +      ");			
		stringSqlQuery.append(" (NVL(DVDO.Pena_Vdo,0) - NVL(DVDO.Cob_Pena_Vdo,0)) +  ");
		stringSqlQuery.append(" (NVL(DVDO.Pena_Vdo,0) - NVL(DVDO.Cob_Pena_Vdo,0)) +    ");
		
		//stringSqlQuery.append(" (NVL(DPRE.Cap_Exg,0) - NVL(DPRE.Cob_Cap,0)) +  ");
		//stringSqlQuery.append(" (NVL(DPRE.Int_Exg,0) - NVL(DPRE.Cob_Int,0)) +   ");
		//stringSqlQuery.append(" (NVL(DPRE.Iva_Exg,0) - NVL(DPRE.Cob_Iva,0)) +  ");
		stringSqlQuery.append(" (CASE WHEN DPRE.Cob_Cap > DPRE.Cap_Exg THEN NVL(DPRE.Cap_Exg,0) ELSE NVL(DPRE.Cap_Exg,0) - NVL(DPRE.Cob_Cap,0) END) +  ");
		stringSqlQuery.append(" (CASE WHEN DPRE.Cob_Int > DPRE.Int_Exg THEN NVL(DPRE.Int_Exg,0) ELSE NVL(DPRE.Int_Exg,0) - NVL(DPRE.Cob_Int,0) END) +   ");
		stringSqlQuery.append(" (CASE WHEN DPRE.Cob_Iva > DPRE.Iva_Exg THEN NVL(DPRE.Iva_Exg,0) ELSE NVL(DPRE.Iva_Exg,0) - NVL(DPRE.Cob_Iva,0) END) +  ");
		stringSqlQuery.append(" (CASE WHEN NVL(DPRE.Cob_Com_Exg,0) > NVL(DPRE.Com_Exg,0) THEN NVL(DPRE.Com_Exg,0) ELSE NVL(DPRE.Com_Exg,0) - NVL(DPRE.Cob_Com_Exg,0) END) +  ");
		stringSqlQuery.append(" (CASE WHEN NVL(DPRE.Cob_Iva_Com_Exg,0) > NVL(DPRE.Iva_Com_Exg,0) THEN NVL(DPRE.Iva_Com_Exg,0) ELSE NVL(DPRE.Iva_Com_Exg,0) - NVL(DPRE.Cob_Iva_Com_Exg,0) END)   ");		
		//stringSqlQuery.append(" (NVL(DPRE.Com_Exg,0)) + (NVL(DPRE.Iva_Com_Exg,0)),   ");
	
		stringSqlQuery.append(" , '999,999,999,990.99' ) || '|' || ");
		
		stringSqlQuery.append("	      TO_CHAR (CASE WHEN epcoman.saldo_cartera is not null THEN epcoman.saldo_cartera ELSE ");
		stringSqlQuery.append("	               CASE WHEN epccoman.saldo_cartera is not null THEN epccoman.saldo_cartera ELSE ");
		stringSqlQuery.append("	               CASE WHEN epconan.cartera_total is not null THEN epconan.cartera_total ELSE ");
		
		stringSqlQuery.append("	               CASE WHEN epbconan.cartera_total is not null THEN epbconan.cartera_total ELSE ");
		stringSqlQuery.append("	               CASE WHEN epbccconan.cartera_total is not null THEN epbccconan.cartera_total ELSE ");
		
		stringSqlQuery.append("	               CASE WHEN epcconan.cartera_total is not null THEN epcconan.cartera_total ELSE 0.00  ");
		stringSqlQuery.append("	               END END END END END END, ");
		stringSqlQuery.append("	      '999,999,999,990.99') || '|' || ");
      
		stringSqlQuery.append("	      TO_CHAR (CASE WHEN epcomac.saldo_cartera is not null THEN epcomac.saldo_cartera ELSE ");
		stringSqlQuery.append("	               CASE WHEN epccomac.saldo_cartera is not null THEN epccomac.saldo_cartera ELSE ");
		stringSqlQuery.append("	               CASE WHEN epconac.cartera_total is not null THEN epconac.cartera_total ELSE ");
		
		stringSqlQuery.append("	               CASE WHEN epbconac.cartera_total is not null THEN epbconac.cartera_total ELSE ");
		stringSqlQuery.append("	               CASE WHEN epbccconac.cartera_total is not null THEN epbccconac.cartera_total ELSE ");
		
		stringSqlQuery.append("	               CASE WHEN epcconac.cartera_total is not null THEN epcconac.cartera_total ELSE 0.00  ");
		stringSqlQuery.append("	               END END END END END END, ");
		
		if("ACTIVO".equals(anexo)) {
			//stringSqlQuery.append("	      '999,999,999,990.99') || '|' || CASE WHEN NVL(ope.id_propietario, -1) IN ("+propietariosAnexo+") THEN 'ACTIVO' ELSE 'INACTIVO' END || '|'  SU ");
			stringSqlQuery.append("	      '999,999,999,990.99') || '|' || CASE WHEN ope.id_propietario IN (39,40) THEN '1' ELSE CASE WHEN ope.id_propietario IN (41,42) THEN '2' ELSE CASE WHEN ope.id_propietario IN (43) THEN '3' ELSE CASE WHEN ope.id_propietario IN (44) THEN '4' ELSE '0' END END END END || '|' ");
			stringSqlQuery.append("	      || CASE WHEN ope.id_propietario IN (43) THEN 'PANEL' ELSE 'AUTO' END || '|' || CASE WHEN stp.cta_clabe is null THEN '0' ELSE stp.cta_clabe END || '|' SU ");
		}else {
			stringSqlQuery.append("	      '999,999,999,990.99') || '|' SU ");		

		}
		

	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		
		//stringSqlQuery.append(" FROM operaciones ope ");
		stringSqlQuery.append(" from ( "); 
			stringSqlQuery.append("select op.id_oper, op.id_pros_oper, op.numero_contrato, op.id_propietario ");
			stringSqlQuery.append("from operaciones op ");
			stringSqlQuery.append("inner join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper ");
			stringSqlQuery.append("left join ( ");
			stringSqlQuery.append("    select dc.referencia, max(c.fecha_cobro) fecha_liq ");
			stringSqlQuery.append("    from cobros c");
			stringSqlQuery.append("    inner join det_cobros dc on c.id_cobro = dc.id_cobro ");
			stringSqlQuery.append("    inner join cobros_amortizacion ca on dc.id_det_cobro = ca.id_det_cobro ");
			stringSqlQuery.append("    group by dc.referencia ");
			stringSqlQuery.append(") co on op.referencia_unica = co.referencia ");
			
			if(contratos != null && contratos.length > 0) {
				stringSqlQuery.append("where op.id_oper in (:contratosFaltantes) ");
			} else {
				stringSqlQuery.append("where (");
				stringSqlQuery.append(" po.cve_status in (:carteraViva) ");
				stringSqlQuery.append("or (po.cve_status in (:liquidados) and trunc(co.fecha_liq) BETWEEN TO_DATE(TO_CHAR(ADD_MONTHS(SYSDATE, -1), 'YYYYMM') || '06','YYYYMMDD') AND TO_DATE(TO_CHAR(SYSDATE, 'YYYYMM') || '05','YYYYMMDD') ) ");
				stringSqlQuery.append(" )");
			}
			
//			if (propietario != null) {
//				switch(propietario) {
//					case BANCOPPEL:
//						stringSqlQuery.append("and op.id_propietario in (:propietario) "  );
//					case IPANEMA:
//						stringSqlQuery.append("and op.id_propietario in (:propietario) "  );	
//						break;
//					case STANDAROIL:
//						//stringSqlQuery.append("and (op.id_propietario > 1 and op.id_propietario < 80) " );
//						stringSqlQuery.append("and op.id_propietario in (:propietario) "  );
//				}
//			}
			
			stringSqlQuery.append("and op.id_propietario in (:propietario) "  );

		stringSqlQuery.append(") ope ");		
		stringSqlQuery.append(" INNER JOIN prospecto_operaciones poo ON ope.id_pros_oper = poo.id_pros_oper ");
		
		stringSqlQuery.append(" LEFT JOIN Fmatf_t_Eprc_Comercial epcoman on epcoman.id_oper = ope.id_oper and epcoman.id_periodo = :periodo - 1 ");
		stringSqlQuery.append("	LEFT JOIN Fmatf_t_Eprc_Comercial epcomac on epcomac.id_oper = ope.id_oper and epcomac.id_periodo = :periodo ");
		stringSqlQuery.append("	LEFT JOIN Fmatf_t_Eprc_CIBCO_Comercial epccoman on epccoman.id_oper = ope.id_oper and epccoman.id_periodo = :periodo - 1 ");
		stringSqlQuery.append("	LEFT JOIN Fmatf_t_Eprc_CIBCO_Comercial epccomac on epccomac.id_oper = ope.id_oper and epccomac.id_periodo = :periodo ");
		stringSqlQuery.append("	LEFT JOIN Fmatf_t_Eprc_Consumo epconan on epconan.id_oper = ope.id_oper and epconan.id_periodo = :periodo - 1 ");
		stringSqlQuery.append("	LEFT JOIN Fmatf_t_Eprc_Consumo epconac on epconac.id_oper = ope.id_oper and epconac.id_periodo = :periodo ");
		stringSqlQuery.append("	LEFT JOIN Fmatf_t_Eprc_CIBCO_Consumo epcconan on epcconan.id_oper = ope.id_oper and epcconan.id_periodo = :periodo - 1 ");
		stringSqlQuery.append("	LEFT JOIN Fmatf_t_Eprc_CIBCO_Consumo epcconac on epcconac.id_oper = ope.id_oper and epcconac.id_periodo = :periodo ");		
		
		stringSqlQuery.append("	LEFT JOIN fmatf_t_eprc_bancoppel_consumo epbconan on epbconan.id_oper = ope.id_oper and epbconan.id_periodo = :periodo - 1 ");
		stringSqlQuery.append("	LEFT JOIN fmatf_t_eprc_bancoppel_consumo epbconac on epbconac.id_oper = ope.id_oper and epbconac.id_periodo = :periodo ");
		stringSqlQuery.append("	LEFT JOIN fmatf_t_eprc_bancoppel_ci_consumo epbccconan on epbccconan.id_oper = ope.id_oper and epbccconan.id_periodo = :periodo - 1 ");
		stringSqlQuery.append("	LEFT JOIN fmatf_t_eprc_bancoppel_ci_consumo epbccconac on epbccconac.id_oper = ope.id_oper and epbccconac.id_periodo = :periodo ");			
		
//		stringSqlQuery.append("	LEFT JOIN FMATF_T_REFERENCIAS_PAGOS_STP stp on stp.id_oper = ope.id_oper ");
		stringSqlQuery.append("	LEFT JOIN FMATF_T_REFS_PAGOS_PANEL stp on stp.id_oper = ope.id_oper ");
		
/*		stringSqlQuery.append(" left join ( ");
			stringSqlQuery.append("select  ccd.id_oper, max(ccd.cat) keep (dense_rank first order by cc.fecha desc) calculo ");
			stringSqlQuery.append("from fmatf_t_calculo_cat_detalle ccd ");
			stringSqlQuery.append("inner join fmatf_t_calculo_cat cc on ccd.id_cat = cc.id_cat ");
			stringSqlQuery.append("group by ccd.id_oper ");
		stringSqlQuery.append(" ) cat on ope.id_oper = cat.id_oper "); */
		stringSqlQuery.append(" LEFT JOIN fisicas                  fis  ON  TRIM(poo.rfc)      =  TRIM(fis.rfc) ");
		stringSqlQuery.append(" LEFT JOIN morales                  mor  ON  TRIM(poo.rfc)      =  TRIM(mor.rfc) ");
		//stringSqlQuery.append(" ---------------------------------------------------------------------------------------    ");
		//stringSqlQuery.append(" --------------------------   Datos Domicilio   ----------------------------------------    ");
		stringSqlQuery.append(" LEFT JOIN (SELECT   ope.id_oper    ");
		stringSqlQuery.append(" ,dom.calle                                        Calle     ");
		stringSqlQuery.append(" ,dom.numero_ext                                   No_Exterior    ");
		stringSqlQuery.append(" ,dom.numero_int                                   No_Interior    ");
		stringSqlQuery.append(" ,CASE WHEN cp.asenta IS NOT NULL    ");
		stringSqlQuery.append(" THEN cp.asenta    ");
		stringSqlQuery.append(" ELSE dom.colonia    ");
		stringSqlQuery.append(" END                                              colonia    ");
		stringSqlQuery.append(" ,ciu.descripcion                                  del_mun     ");
		stringSqlQuery.append(" ,CASE WHEN cp.cp IS NOT NULL    ");
		stringSqlQuery.append(" THEN cp.cp    ");
		stringSqlQuery.append(" ELSE dom.cp    ");
		stringSqlQuery.append(" END                                               cp    ");
		stringSqlQuery.append(" ,ces.descripcion                                  estado ");
		stringSqlQuery.append(" FROM      operaciones                 ope   ");
		stringSqlQuery.append(" inner join prospecto p on ope.id_pros_oper = p.id_pros_oper and p.id_rol = 1 and p.status_activo = 'S' and p.tipo_accesorio = 1    ");
		stringSqlQuery.append(" LEFT JOIN vw_clientes_prospecto       vcp  ON  ope.id_pros_oper   =  vcp.id_pros_oper    ");
		stringSqlQuery.append("     ");
		stringSqlQuery.append("     ");
		stringSqlQuery.append(" LEFT JOIN domicilios                  dom  ON  p.id_accesorio  =  dom.id_domicilio ");
		stringSqlQuery.append(" LEFT JOIN cat_estados                 ces  ON  dom.cve_estado     =  ces.cve_estado ");
		stringSqlQuery.append(" LEFT JOIN cat_ciudades                ciu  ON  dom.cve_ciudad     =  ciu.cve_ciudad    ");
		stringSqlQuery.append(" AND  dom.cve_estado     =  ciu.cve_estado ");
		stringSqlQuery.append(" LEFT JOIN cp                           cp  ON  cp.id_cp           =  fmatf_f_es_numerico(dom.colonia)    ");
		
		stringSqlQuery.append(" )                                         DDOM  ON   ope.id_oper =  DDOM.id_oper    ");
		
		//stringSqlQuery.append(" --------------------------  Datos Cotización   ----------------------------------------    ");
		stringSqlQuery.append(" LEFT JOIN (SELECT  ope.id_oper    ");
		stringSqlQuery.append(" ,ope.numero_contrato    ");
		
		stringSqlQuery.append(" ,TRUNC(amor.fecha_fin + 1)                                    Fch_Vto_1er_Rec    ");
		stringSqlQuery.append(" ,cot.plazo     ");
		stringSqlQuery.append(" ,cot.cat     ");
		stringSqlQuery.append(" ,ope.fecha_firma 											Fch_Otrgmto_Ctrto    ");
		stringSqlQuery.append(" ,CASE WHEN cot.domiciliado = 'S'    ");
		stringSqlQuery.append(" THEN 'DOMICILIADO'    ");
		stringSqlQuery.append(" ELSE 'REFERENCIADO'     ");
		stringSqlQuery.append(" END                                                          Forma_Pago    ");
		stringSqlQuery.append(" ,cta.tasa_base                                                Tasa_Int_Anual   ");
		stringSqlQuery.append(" ,ADD_MONTHS(amor.fecha_fin + 1, NVL(cot.plazo - 1, 0))        Fch_Vto_Cnto    ");
		stringSqlQuery.append(" ,amor.insoluto                                                Mnto_Ini_cred    ");
		//stringSqlQuery.append(" ,NVL(rmc.monto, 0)                                            Com_Apertura    ");
		stringSqlQuery.append(" ,0                                            				 Com_Apertura    ");
		stringSqlQuery.append(" FROM      operaciones                   ope   ");
		stringSqlQuery.append(" INNER JOIN prospecto_operaciones         poo  ON  ope.id_pros_oper         =  poo.id_pros_oper    ");
		stringSqlQuery.append(" INNER JOIN prospecto                     pro  ON  poo.id_pros_oper         =  pro.id_pros_oper    ");
		stringSqlQuery.append(" AND  pro.tipo_accesorio       =  8    ");
		stringSqlQuery.append(" AND  pro.status_activo        =  'S'    ");
		stringSqlQuery.append(" INNER JOIN cotizaciones                  cot  ON  pro.id_accesorio         =  cot.id_cotizacion    ");
		stringSqlQuery.append(" INNER JOIN condiciones_tarifa            cta  ON  cot.id_condicion         =  cta.id_condicion   ");
		stringSqlQuery.append(" LEFT JOIN residencia_movtos_cotizacion  rmc  ON  cot.id_cotizacion        =  rmc.id_cotizacion     ");
		stringSqlQuery.append(" AND  rmc.id_opcion_accesorio  =  4     ");
		stringSqlQuery.append(" INNER JOIN amortizaciones                amor ON  ope.id_oper              =  amor.id_oper   ");
		stringSqlQuery.append(" AND  amor.numero_recibo       =  1    ");
		stringSqlQuery.append(" )                                         DCOT  ON  DCOT.id_oper = ope.id_oper   ");
		
		//stringSqlQuery.append(" ---------------------------------  Recibo Proximo Exigible    --------------------------    ");
		//stringSqlQuery.append(" ----------------------------  y Posible Cobro por Adelantado  --------------------------     ");
		stringSqlQuery.append(" LEFT JOIN (SELECT  ope.id_oper     ");
		stringSqlQuery.append(" ,ope.numero_contrato    ");
		
		stringSqlQuery.append(" ,MAX(TRUNC(amo.fecha_fin + 1))            Prx_Fch_Exg    ");
		stringSqlQuery.append(" ,MAX(amo.insoluto)                        Cap_Vgte    ");
		stringSqlQuery.append(" ,MAX(amo.amortizacion + amo.extra)        Cap_Exg    ");
		stringSqlQuery.append(" ,MAX(amo.interes)                         Int_Exg   ");
		stringSqlQuery.append(" ,MAX(amo.iva)                             Iva_Exg    ");
		stringSqlQuery.append(" ,SUM(NVL(camo.amortizacion, 0))           Cob_Cap    ");
		stringSqlQuery.append(" ,SUM(NVL(camo.interes,      0))           Cob_Int    ");
		stringSqlQuery.append(" ,SUM(NVL(camo.iva,          0))           Cob_Iva    ");
		//Beneficio Inicio
		stringSqlQuery.append(" ,MAX(ci.comision) 						  Com_Exg    ");
		stringSqlQuery.append(" ,MAX(ci.iva_comision) 					  Iva_Com_Exg    ");
		//stringSqlQuery.append(" ,SUM(ii.comision) 						  Cob_Com_Exg    ");
		//stringSqlQuery.append(" ,SUM(ii.iva_comision) 					  Cob_Iva_Com_Exg    ");
		stringSqlQuery.append(" ,MAX(sci.comision) 						  Cob_Com_Exg    ");
		stringSqlQuery.append(" ,MAX(sci.iva_comision) 					  Cob_Iva_Com_Exg    ");		
		//Beneficio Fin
		stringSqlQuery.append(" FROM      operaciones           ope    ");
		stringSqlQuery.append(" INNER JOIN amortizaciones        amo  ON  ope.id_oper               =  amo.id_oper    ");
		stringSqlQuery.append(" AND  TRUNC(amo.fecha_fin + 1)  =  LAST_DAY(TRUNC(SYSDATE)) + 1    ");
		stringSqlQuery.append(" LEFT JOIN cobros_amortizacion  camo  ON  amo.id_oper               =  camo.id_oper    ");
		stringSqlQuery.append(" AND  amo.numero_recibo         =  camo.numero_recibo    ");
		//PARTE Beneficio Dispersión y Pagado
		stringSqlQuery.append(" LEFT JOIN fmatf_t_bit_comision_interes ci on ci.id_oper = amo.id_oper and ci.recibo = amo.numero_recibo  ");
		//stringSqlQuery.append(" left join Fmatf_t_Saldo_Comision_Interes ii ON ii.id_oper = amo.id_oper and ii.recibo = amo.numero_recibo  ");
		stringSqlQuery.append(" LEFT JOIN(   ");
		stringSqlQuery.append("         select SUM(ii.comision) comision,SUM(ii.iva_comision) iva_comision, ii.id_oper, ii.recibo   ");
		stringSqlQuery.append("         from Fmatf_t_Saldo_Comision_Interes ii   ");
		stringSqlQuery.append("         group by ii.id_oper, ii.recibo   ");
		stringSqlQuery.append(" ) sci on sci.id_oper = amo.id_oper and sci.recibo = amo.numero_recibo   "); 		
		
		stringSqlQuery.append(" GROUP BY ope.id_oper     ");
		stringSqlQuery.append(" ,ope.numero_contrato    ");
		
		stringSqlQuery.append(" )                                         DPRE  ON  DPRE.id_oper = ope.id_oper    ");
		
		//stringSqlQuery.append(" -------------------------  Adeudo Vencido  -----------------------------------------------       ");
		stringSqlQuery.append(" LEFT JOIN (SELECT  si.id_oper    ");
		stringSqlQuery.append(" ,SUM(si.Capital)                                  Capital_Vdo    ");
        //Beneficio a pagar
		stringSqlQuery.append(" ,SUM(si.comision) 								  Comision_Vdo		");	
		stringSqlQuery.append(" ,SUM(si.iva_comision) 							  Iva_Comision_Vdo	 ");
		
		stringSqlQuery.append(" ,SUM(si.Interes)                                  Interes_Vdo   ");
		stringSqlQuery.append(" ,SUM(si.Iva)                                      Iva_Vdo    ");
		stringSqlQuery.append(" ,MIN(si.numero_recibo)                            RIA            ");
		stringSqlQuery.append(" ,COUNT(si.numero_recibo)                          Num_Rec_Vdos    ");
		stringSqlQuery.append(" ,SUM(si.Cob_Capital)                              Cob_Capital_Vdo   ");
		stringSqlQuery.append(" ,SUM(si.Cob_Interes)                              Cob_Interes_Vdo   ");
		stringSqlQuery.append(" ,SUM(si.Cob_Iva)                                  Cob_Iva_Vdo ");
        //Beneficio Cobrado
		stringSqlQuery.append(" ,SUM(si.Cob_Comision) 						      Cob_Comision_Vdo 	");
		stringSqlQuery.append(" ,SUM(si.Cob_Iva_Comision) 						  Cob_Iva_Comision_Vdo	 ");                  		
		
		stringSqlQuery.append(" ,SUM(si.Pena)                                     Pena_Vdo    ");
		stringSqlQuery.append(" ,SUM(si.Pena_Iva)                                 Pena_Iva_Vdo   ");
		stringSqlQuery.append(" ,SUM(si.Cob_Pena)                                 Cob_Pena_Vdo   ");
		stringSqlQuery.append(" ,SUM(si.Cob_Pena_Iva)                             Cob_Pena_Iva_Vdo   ");
		stringSqlQuery.append(" FROM (SELECT  a.id_oper    ");
		stringSqlQuery.append(" ,a.numero_recibo    ");
		stringSqlQuery.append(" ,a.amortizacion + a.extra                    Capital    ");
		stringSqlQuery.append(" ,a.interes                                   Interes    ");
		stringSqlQuery.append(" ,a.iva                                       Iva     ");
        //Beneficio a pagar
		stringSqlQuery.append(" ,bc.comision 							 comision		");
		stringSqlQuery.append(" ,bc.iva_comision 						 iva_comision		");
		
		stringSqlQuery.append(" ,NVL(cobro_amortizacion, 0)                  Cob_Capital    ");
		stringSqlQuery.append(" ,NVL(cobro_interes,      0)                  Cob_Interes    ");
		stringSqlQuery.append(" ,NVL(cobro_iva,          0)                  Cob_Iva    ");
        //Beneficio a cobrar
		stringSqlQuery.append(" ,NVL(comision_c, 0) 					Cob_Comision	");
		stringSqlQuery.append(" ,NVL(iva_comision_c, 0) 					Cob_Iva_Comision	");							
		
		stringSqlQuery.append(" ,NVL(p.importe,          0)                  Pena     ");
		stringSqlQuery.append(" ,NVL(p.iva,              0)                  Pena_Iva    ");
		stringSqlQuery.append(" ,NVL(cobro_pena,         0)                  Cob_Pena    ");
		stringSqlQuery.append(" ,NVL(cobro_iva_pena,     0)                  Cob_Pena_Iva    ");
		stringSqlQuery.append(" FROM      amortizaciones           a ");
		stringSqlQuery.append(" INNER JOIN operaciones              o  ON  a.id_oper            =  o.id_oper ");
		stringSqlQuery.append(" INNER JOIN prospecto_operaciones   po  ON  o.id_pros_oper       =  po.id_pros_oper ");
		
        //Validación contratos con Beneficio Inicio
        stringSqlQuery.append("          LEFT JOIN fmatf_t_bit_comision_interes bc on bc.id_oper = a.id_oper and bc.recibo = a.numero_recibo ");
        stringSqlQuery.append("          LEFT JOIN ( ");
        stringSqlQuery.append("               SELECT ca.id_oper,ca.recibo,  ");
        stringSqlQuery.append("                      SUM(ca.comision) comision_c, ");
        stringSqlQuery.append("                      SUM(ca.iva_comision) iva_comision_c ");
        stringSqlQuery.append("               FROM Fmatf_t_Saldo_Comision_Interes ca ");
        stringSqlQuery.append("               INNER JOIN amortizaciones a ON ca.id_oper = a.id_oper AND ca.recibo = a.numero_recibo ");
        stringSqlQuery.append("               WHERE ca.fecha_auditoria <= TO_DATE(TO_CHAR(SYSDATE, 'YYYYMM') || '05','YYYYMMDD') ");
        stringSqlQuery.append("               GROUP BY ca.id_oper, ca.recibo) ben on ben.id_oper = a.id_oper and ben.recibo = a.numero_recibo  ");              
                  //Validación contratos con Beneficio Fin 		
		
		//stringSqlQuery.append(" -------------------------------------------------  Cobros  ----------------------------------------------------------    ");
		stringSqlQuery.append(" LEFT JOIN (SELECT ca.id_oper, ");
		stringSqlQuery.append(" ca.numero_recibo, ");
		stringSqlQuery.append(" SUM(ca.amortizacion)   cobro_amortizacion, ");
		stringSqlQuery.append(" SUM(ca.interes)        cobro_interes, ");
		stringSqlQuery.append(" SUM(ca.iva)            cobro_iva ");
		stringSqlQuery.append(" FROM      cobros_amortizacion   ca ");
		stringSqlQuery.append(" INNER JOIN amortizaciones         a  ON  ca.id_oper                   =  a.id_oper    ");
		stringSqlQuery.append(" AND  ca.numero_recibo             =  a.numero_recibo   ");
		stringSqlQuery.append(" INNER JOIN  det_cobros           dc  ON  ca.id_det_cobro              =  dc.id_det_cobro    ");
		stringSqlQuery.append(" AND  dc.id_tipo_aplicacion_cobro IN (1, 2, 3, 4, 5, 6, 10, 11, 12)    ");
		stringSqlQuery.append(" INNER JOIN  cobros               co  ON  dc.id_cobro                  =  co.id_cobro    ");
		stringSqlQuery.append(" AND  co.fecha_cobro              <=  TO_DATE(TO_CHAR(SYSDATE, 'YYYYMM') || '05','YYYYMMDD')    ");
		
		stringSqlQuery.append(" GROUP BY  ca.id_oper    ");
		stringSqlQuery.append(" ,ca.numero_recibo ");
		stringSqlQuery.append(" )                      cca  ON  cca.id_oper          =  a.id_oper   ");
		stringSqlQuery.append(" AND  cca.numero_recibo    =  a.numero_recibo    ");
		
		stringSqlQuery.append(" LEFT JOIN penalizaciones           p  ON  p.id_oper            =  a.id_oper ");
		stringSqlQuery.append(" AND  p.aux_1              =  a.numero_recibo ");
		//stringSqlQuery.append(" --------------------------------------------------  Cobros Penalizacion  ------------------------------------------     ");
		stringSqlQuery.append(" LEFT JOIN (SELECT  p.id_oper, ");
		stringSqlQuery.append(" MAX(p.id_penalizacion)   id_penalizacion, ");
		stringSqlQuery.append(" aux_1                    numero_recibo, ");
		stringSqlQuery.append(" SUM(cp.importe)          cobro_pena, ");
		stringSqlQuery.append(" SUM(cp.iva)              cobro_iva_pena ");
		stringSqlQuery.append(" FROM  penalizaciones p ");
		stringSqlQuery.append(" LEFT JOIN cobros_penalizacion   cp  ON  cp.id_penalizacion  =  p.id_penalizacion ");
		stringSqlQuery.append(" INNER JOIN det_cobros            dc  ON  dc.id_det_cobro     =  cp.id_det_cobro ");
		stringSqlQuery.append(" AND  dc.id_tipo_aplicacion_cobro IN (1, 2, 3, 4, 5, 6, 10, 11, 12)   ");
		stringSqlQuery.append(" INNER JOIN  cobros               co  ON  dc.id_cobro                  =  co.id_cobro    ");
		stringSqlQuery.append(" AND  co.fecha_cobro              <=  TO_DATE(TO_CHAR(SYSDATE, 'YYYYMM') || '01','YYYYMMDD')    ");
		
		stringSqlQuery.append(" GROUP BY  p.id_oper    ");
		stringSqlQuery.append(" ,aux_1          ");
		stringSqlQuery.append(" )                      ccp  ON  ccp.id_penalizacion  =  p.id_penalizacion    ");
		
		stringSqlQuery.append(" WHERE (NVL(a.amortizacion,     0) + NVL(a.extra, 0) + NVL(a.interes,     0) + NVL(a.iva, 0    ) > ");
		stringSqlQuery.append(" NVL(cobro_amortizacion, 0)                   + NVL(cobro_interes, 0) + NVL(cobro_iva, 0)) ");
		
		stringSqlQuery.append(" AND TRUNC(fecha_fin + 1)  <=  TO_DATE(TO_CHAR(SYSDATE, 'YYYYMM') || '05','YYYYMMDD')      ");
		stringSqlQuery.append(" )   si    ");
		stringSqlQuery.append(" GROUP BY si.id_oper ");
		stringSqlQuery.append(" )                                         DVDO  ON  DVDO.id_oper  =  ope.id_oper    ");
		//stringSqlQuery.append(" ------------------------------  Cobros  amortizacion   ------------------------------------    ");
		//stringSqlQuery.append(" ------------------------------  Para el edo de cta son ------------------------------------    ");
		//stringSqlQuery.append(" ------------------------------  los movimentos del periodo a reportar   -------------------    ");
		stringSqlQuery.append(" LEFT JOIN (SELECT  oper.id_oper    ");
			stringSqlQuery.append(" ,oper.numero_contrato    ");
			stringSqlQuery.append(" ,MAX(cobr.fecha_cobro)              Cob_Fecha    ");
			stringSqlQuery.append(" ,SUM(NVL(camo.amortizacion,0))      Cob_Capital    ");
			stringSqlQuery.append(" ,SUM(NVL(camo.interes,0))           Cob_Interes    ");
			stringSqlQuery.append(" ,SUM(NVL(camo.iva,0))               Cob_Iva    ");
			stringSqlQuery.append(" FROM       operaciones          oper   ");
			stringSqlQuery.append(" INNER JOIN  amortizaciones       amor  ON  oper.id_oper                              =  amor.id_oper    ");
			stringSqlQuery.append(" INNER JOIN  cobros_amortizacion  camo  ON  amor.id_oper                              =  camo.id_oper   ");
			stringSqlQuery.append(" AND  amor.numero_recibo                        =  camo.numero_recibo    ");
			stringSqlQuery.append(" INNER JOIN  det_cobros           dcob  ON  camo.id_det_cobro                         =  dcob.id_det_cobro    ");
			stringSqlQuery.append(" INNER JOIN  cobros               cobr  ON  dcob.id_cobro                             =  cobr.id_cobro    ");
			stringSqlQuery.append(" AND  TRUNC(cobr.fecha_cobro) BETWEEN           TO_DATE(TO_CHAR(ADD_MONTHS(TRUNC(SYSDATE), -1)    , 'YYYYMM') || '06','YYYYMMDD')      ");
			stringSqlQuery.append(" AND           TO_DATE(TO_CHAR(SYSDATE, 'YYYYMM') || '05','YYYYMMDD')                                   ");
			stringSqlQuery.append(" GROUP BY  oper.id_oper    ");
		stringSqlQuery.append(" ,oper.numero_contrato    ");
		
		stringSqlQuery.append(" )                                         DCOB  ON  DCOB.id_oper  =  ope.id_oper ");
		
        //DD Para Beneficiados Inicio
		stringSqlQuery.append("		 LEFT JOIN (SELECT a.id_oper,  ");
        stringSqlQuery.append("           MAX(cobr.fecha_cobro) Cob_Fecha_Com, ");
        stringSqlQuery.append("           MAX(ca.comision) Cob_comision, ");
        stringSqlQuery.append("           MAX(ca.iva_comision) Cob_iva_comision ");
        stringSqlQuery.append("    FROM Fmatf_t_Saldo_Comision_Interes ca ");
        stringSqlQuery.append("    INNER JOIN amortizaciones a ON ca.id_oper = a.id_oper AND ca.recibo = a.numero_recibo ");
        stringSqlQuery.append("    INNER JOIN cobros_amortizacion camo  ON  a.id_oper = camo.id_oper AND a.numero_recibo = camo.numero_recibo ");
        stringSqlQuery.append("    INNER JOIN det_cobros dcob  ON  camo.id_det_cobro = dcob.id_det_cobro ");        
        stringSqlQuery.append("    INNER JOIN cobros cobr  ON  dcob.id_cobro = cobr.id_cobro ");
        stringSqlQuery.append("    WHERE TRUNC(cobr.fecha_cobro)  ");
        stringSqlQuery.append("    BETWEEN TO_DATE(TO_CHAR(ADD_MONTHS(TRUNC(SYSDATE), -1), 'YYYYMM') || '06', 'YYYYMMDD') AND TO_DATE(TO_CHAR(SYSDATE, 'YYYYMM') || '05', 'YYYYMMDD') ");
        stringSqlQuery.append("    GROUP BY a.id_oper) DCOBB ON DCOBB.id_oper = ope.id_oper   ");
            //DD Para Beneficiados Fin 		
		
		//stringSqlQuery.append(" ------------------------------  Cobros  penalizacion   ------------------------------------    ");
		//stringSqlQuery.append(" ------------------------------  Para el edo de cta son ------------------------------------    ");
		//stringSqlQuery.append(" ------------------------------  los movimentos del periodo a reportar   -------------------    ");
		stringSqlQuery.append(" LEFT JOIN (SELECT  oper.id_oper    ");
			stringSqlQuery.append(" ,oper.numero_contrato   ");
			stringSqlQuery.append(" ,MAX(TRUNC(cobr.fecha_cobro))       Mora_Fch_Cob    ");
			stringSqlQuery.append(" ,SUM(NVL(cpen.importe, 0))          Cob_Mora_Import     ");
			stringSqlQuery.append(" ,SUM(NVL(cpen.iva,     0))          Cob_Mora_Iva  ");
			stringSqlQuery.append(" FROM       operaciones          oper   ");
			stringSqlQuery.append(" INNER JOIN  cobros_amortizacion  camo  ON  oper.id_oper                              =  camo.id_oper   ");
			stringSqlQuery.append(" INNER JOIN  det_cobros           dcob  ON  camo.id_det_cobro                         =  dcob.id_det_cobro    ");
			stringSqlQuery.append(" INNER JOIN  cobros               cobr  ON  dcob.id_cobro                             =  cobr.id_cobro    ");
			stringSqlQuery.append(" AND  TRUNC(cobr.fecha_cobro) BETWEEN           TO_DATE(TO_CHAR(ADD_MONTHS(TRUNC(SYSDATE), -1)    , 'YYYYMM') || '06','YYYYMMDD')       ");
			stringSqlQuery.append(" AND           TO_DATE(TO_CHAR(SYSDATE, 'YYYYMM') || '05','YYYYMMDD')                                  ");
			stringSqlQuery.append(" INNER JOIN  penalizaciones       pena  ON  camo.id_oper                              =  pena.id_oper    ");
			stringSqlQuery.append(" AND  camo.numero_recibo                        =  pena.aux_1   ");
			stringSqlQuery.append(" INNER JOIN  cobros_penalizacion  cpen  ON  pena.id_penalizacion                      =  cpen.id_penalizacion    ");
			stringSqlQuery.append(" AND  cpen.id_det_cobro                         =  camo.id_det_cobro    ");
			stringSqlQuery.append(" GROUP BY  oper.id_oper    ");
		stringSqlQuery.append(" ,oper.numero_contrato   ");
		stringSqlQuery.append(" )                                        DCOBP  ON  DCOBP.id_oper  =  ope.id_oper    ");
		
		//stringSqlQuery.append(" ------------------------------  Entregas a cuenta      -------------------------------------    ");
		//stringSqlQuery.append(" ------------------------------  Reducciones a capital  -------------------------------------    ");
		//stringSqlQuery.append(" --------------------------------------------------------------------------------------------    ");
		stringSqlQuery.append(" LEFT JOIN (SELECT  oper.id_oper    ");
			stringSqlQuery.append(" ,oper.numero_contrato    ");
			stringSqlQuery.append(" ,COUNT(oper.id_oper)                Num_Aporta    ");
			stringSqlQuery.append(" ,SUM(NVL(amor.amortizacion,0))      Capital ");
			stringSqlQuery.append(" ,SUM(NVL(amor.interes,0))           Interes ");
			stringSqlQuery.append(" ,SUM(NVL(amor.iva,0))               Iva ");
			stringSqlQuery.append(" ,SUM(NVL(amor.extra,0))             Extra ");
			stringSqlQuery.append(" ,MAX(cobr.fecha_cobro)              Cob_Fecha    ");
			stringSqlQuery.append(" ,SUM(NVL(camo.amortizacion,0))      Cob_Capital    ");
			stringSqlQuery.append(" ,SUM(NVL(camo.interes,0))           Cob_Interes    ");
			stringSqlQuery.append(" ,SUM(NVL(camo.iva,0))               Cob_Iva    ");
			stringSqlQuery.append(" FROM       operaciones          oper   ");
			stringSqlQuery.append(" INNER JOIN  amortizaciones       amor  ON  oper.id_oper                              =  amor.id_oper    ");
			stringSqlQuery.append(" INNER JOIN  cobros_amortizacion  camo  ON  amor.id_oper                              =  camo.id_oper   ");
			stringSqlQuery.append(" AND  amor.numero_recibo                        =  camo.numero_recibo    ");
			stringSqlQuery.append(" AND  amor.interes                              =  0    ");
			stringSqlQuery.append(" AND  amor.iva                                  =  0    ");
			stringSqlQuery.append(" INNER JOIN  det_cobros           dcob  ON  camo.id_det_cobro                         =  dcob.id_det_cobro    ");
			stringSqlQuery.append(" INNER JOIN  cobros               cobr  ON  dcob.id_cobro                             =  cobr.id_cobro    ");
			stringSqlQuery.append(" AND  TRUNC(cobr.fecha_cobro)                  <=  TO_DATE(TO_CHAR(SYSDATE, 'YYYYMM') || '05','YYYYMMDD')    ");
			stringSqlQuery.append(" GROUP BY  oper.id_oper    ");
			stringSqlQuery.append(" ,oper.numero_contrato    ");
		stringSqlQuery.append(" )                                        DACA  ON  DACA.id_oper  =  ope.id_oper ");
		//stringSqlQuery.append(" ------------------------------  Entregas a cuenta Solo del periodo -------------------------    ");
		//stringSqlQuery.append(" ------------------------------  Reducciones a capital  -------------------------------------    ");
		stringSqlQuery.append(" LEFT JOIN ( ");
			stringSqlQuery.append("SELECT  oper.id_oper    ");
			stringSqlQuery.append(" ,oper.numero_contrato    ");
			stringSqlQuery.append(" ,COUNT(oper.id_oper)                Num_Aporta    ");
			stringSqlQuery.append(" ,SUM(NVL(amor.amortizacion,0))      Capital ");
			stringSqlQuery.append(" ,SUM(NVL(amor.interes,0))           Interes ");
			stringSqlQuery.append(" ,SUM(NVL(amor.iva,0))               Iva ");
			stringSqlQuery.append(" ,SUM(NVL(amor.extra,0))             Extra ");
			stringSqlQuery.append(" ,MAX(cobr.fecha_cobro)              Cob_Fecha    ");
			stringSqlQuery.append(" ,SUM(NVL(camo.amortizacion,0))      Cob_Capital    ");
			stringSqlQuery.append(" ,SUM(NVL(camo.interes,0))           Cob_Interes    ");
			stringSqlQuery.append(" ,SUM(NVL(camo.iva,0))               Cob_Iva    ");
			stringSqlQuery.append(" FROM operaciones oper ");
			stringSqlQuery.append(" INNER JOIN amortizaciones amor ON oper.id_oper = amor.id_oper ");
			stringSqlQuery.append(" INNER JOIN cobros_amortizacion camo ON amor.id_oper = camo.id_oper AND amor.numero_recibo = camo.numero_recibo AND  amor.interes = 0 AND amor.iva = 0 ");
			stringSqlQuery.append(" INNER JOIN det_cobros dcob ON camo.id_det_cobro =  dcob.id_det_cobro ");
			stringSqlQuery.append(" INNER JOIN cobros cobr ON dcob.id_cobro = cobr.id_cobro ");
			stringSqlQuery.append(" AND TRUNC(cobr.fecha_cobro) BETWEEN TO_DATE(TO_CHAR(ADD_MONTHS(TRUNC(SYSDATE), -1), 'YYYYMM') || '06','YYYYMMDD') AND TO_DATE(TO_CHAR(SYSDATE, 'YYYYMM') || '05','YYYYMMDD') ");
			stringSqlQuery.append(" GROUP BY  oper.id_oper,oper.numero_contrato ");
			stringSqlQuery.append(" ) DACAPER  ON  DACAPER.id_oper  =  ope.id_oper ");
			
			//Intereses Diferimiento Pendiente
			stringSqlQuery.append(" LEFT JOIN(select aa.id_oper oper, ci.id_oper, ");
			stringSqlQuery.append("                  SUM(aa.comision) intereses, ");
			stringSqlQuery.append("                  SUM(aa.iva_comision) iva_intereses, ");
			stringSqlQuery.append("                  SUM(ci.comision) comision_pagada, ");
			stringSqlQuery.append("                  SUM(ci.iva_comision) iva_comision_pagada ");
			stringSqlQuery.append("                  from fmatf_t_bit_comision_interes aa ");
			stringSqlQuery.append("                  left join Fmatf_t_Saldo_Comision_Interes ci on ci.id_oper = aa.id_oper and ci.recibo = aa.recibo ");
			stringSqlQuery.append("                  where ci.id_oper is null ");
			stringSqlQuery.append("                  GROUP BY aa.id_oper, ci.id_oper ");
			stringSqlQuery.append(" ) DPEND ON DPEND.oper = ope.id_oper ");	
			
			stringSqlQuery.append(" LEFT JOIN fmatf_t_contingencia_detalle cde on cde.id_oper = ope.id_oper ");
		
	}

	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
	}

	@Override
	protected void addOptionalParameters(Query query) {
		if(contratos != null && contratos.length > 0){
			query.setParameterList("contratosFaltantes", contratos);
		} else {
			query.setParameterList("carteraViva", ConstantesContable.CARTERA_VIVA);
			query.setParameterList("liquidados", ConstantesContable.LIQUIDADOS);
			query.setParameter("periodo", periodo);
		}
		
		if (propietario != null) {
			//&& !PropietarioEdoCuenta.BANCOPPEL.equals(propietario)) {
			query.setParameterList("propietario", propietario.getClavesCatalogo());
		}

	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" ORDER BY ope.numero_contrato  ");
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlEstadoCuenta.class);

	}

}