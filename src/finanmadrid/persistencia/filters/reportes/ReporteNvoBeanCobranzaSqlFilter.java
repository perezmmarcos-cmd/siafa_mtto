package finanmadrid.persistencia.filters.reportes;
/***
 * @author 
 **/
import org.apache.commons.lang.ArrayUtils;
import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.dominio.credito.RptCobranzaBeanNvo; 

public class ReporteNvoBeanCobranzaSqlFilter extends SqlFilter {

	private Long[] idPropietariosArray;
	private Long periodo;
	
	
	public ReporteNvoBeanCobranzaSqlFilter(Long periodo,Long[] idPropietariosArray){
		this.periodo = periodo;
//		this.tipoCartera = tipoCartera;
		this.idPropietariosArray = idPropietariosArray;
	}
	

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("  select REP.CONTRATO CONTRATO, ");
		stringSqlQuery.append("  REP.SALDO_INICIAL_EPRC_MAS_COM SDO_PRINCIPAL_INICIAL, ");
		stringSqlQuery.append("  REP.NUEVAS_DISPOSICIONES NUEVAS_DISPOSICIONES, ");
		stringSqlQuery.append("  REP.COBRO_TOTAL_CAPITAL_CON_COMISION COBRO_CAPITAL_TOT, ");
		stringSqlQuery.append("  REP.COBRO_TOTAL_CAPITAL_CON_COMISION COBRO_PRINCIPAL, ");
		stringSqlQuery.append("  REP.CAPITAL_FALLIDOS_ANULADOS_SIN_COM CAPITAL_QUEBRANTO, ");
		stringSqlQuery.append("  REP.SALDO_CAPITAL_CIERRE_CALC_CON_COM SDO_PRINCIPAL_CIERRE, ");
		stringSqlQuery.append("  REP.INTERES_EPRC_INI SDO_INTERES_INICIAL, ");
		stringSqlQuery.append("  REP.PROV_INTERES INTERES_DEVENGADO, ");
		stringSqlQuery.append("  REP.INTERES_COBRADO INTERES_COBRADO, ");
		stringSqlQuery.append("  rep.interes_fallido INTERES_QUEBRANTO, ");
		stringSqlQuery.append("  REP.SALDO_INTERES_CALC SALDO_INTERES_CIERRE, ");
		stringSqlQuery.append("  REP.SALDO_CAPITAL_CIERRE_CALC_CON_COM + REP.SALDO_INTERES_CALC SDO_CARTERA_TOT_CIERRE ");


		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("  from FMATF_T_REPORTE_COBRANZA rep ");
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		String aux = "where ";
		if(idPropietariosArray != null && idPropietariosArray.length > 0) {
			stringSqlQuery.append(aux +"  rep.id_propietario in (:idPropietario) ");
			aux = "and ";
		}
		if (periodo != null) {
			stringSqlQuery.append(aux +"  rep.id_periodo = :periodo ");
			aux = "and ";
		}
//		stringSqlQuery.append(aux +" rownum < 10");

	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		if (idPropietariosArray != null && idPropietariosArray.length > 0) {
			
			Long[] propietarios = new Long[0];	
			for (Long id: idPropietariosArray) {
				if(Propietario.CIBANCO.getId().equals(id)) {
					propietarios = (Long[]) ArrayUtils.addAll(propietarios, Propietario.CIBANCO.getClavesCatalogo());
				} else {
					propietarios = (Long[]) ArrayUtils.add(propietarios,id);
				}
			}
			query.setParameterList("idPropietario", propietarios);
		}	
		
		if (periodo != null) {
			query.setParameter("periodo", periodo);
		}
		
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" order by rep.id_oper ");
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(RptCobranzaBeanNvo.class);
	}
}



