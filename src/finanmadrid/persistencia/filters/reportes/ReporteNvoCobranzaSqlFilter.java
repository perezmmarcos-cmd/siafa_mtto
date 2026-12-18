package finanmadrid.persistencia.filters.reportes;
/***
 * @author 
 **/
import org.apache.commons.lang.ArrayUtils;
import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.FmatfTReporteCobranza;
import finanmadrid.persistencia.pojo.reportes.FmatfTReporteCobranzaDes;

public class ReporteNvoCobranzaSqlFilter extends SqlFilter {

	private Long[] idPropietariosArray;
	private Long[] carterasCIBanco;
	private Long periodo;
	
	
	public ReporteNvoCobranzaSqlFilter(Long periodo, Long[] idPropietariosArray){
		this.periodo = periodo;
		this.idPropietariosArray = idPropietariosArray;
	}
	

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" select id_periodo, prop.descripcion propietario,");
		stringSqlQuery.append(" rpt.id_propietario, ");
		stringSqlQuery.append(" ID_OPER, ");
		stringSqlQuery.append(" CONTRATO, ");
		stringSqlQuery.append(" NOMBRE_CLIENTE, ");
		stringSqlQuery.append(" TIPO_CARTERA, ");
		stringSqlQuery.append(" FECHA_FIRMA, ");
		stringSqlQuery.append(" FECHA_ACTIVACION, ");
		stringSqlQuery.append(" FECHA_INICIO, ");
		stringSqlQuery.append(" FECHA_FIN, ");
		stringSqlQuery.append(" PLAZO_ACTUAL, ");
		stringSqlQuery.append(" TASA_ANUAL, ");
		stringSqlQuery.append(" ETAPA_ANTERIOR, ");
		stringSqlQuery.append(" ETAPA_ACTUAL, ");
		stringSqlQuery.append(" nvl(SUB_EST_FALLIDO,' ') SUB_EST_FALLIDO, ");
		stringSqlQuery.append(" rpt.ESTATUS, ");
		stringSqlQuery.append(" COMISION_X_DEVENGAR, ");
		stringSqlQuery.append(" COMISION_POR_COBRAR, ");
		stringSqlQuery.append(" COMISION_INICIO_PERIODO, ");
		stringSqlQuery.append(" NVAS_DISPOSICIONES_COMISION, ");
		stringSqlQuery.append(" COBRO_COMISION_MES_SIN_IVA, ");
		stringSqlQuery.append(" SALDO_COMISION_X_COBRAR_CIERRE_FALLIDO, ");
		stringSqlQuery.append(" SALDO_COMISION_X_COBRAR_CIERRE, ");
		stringSqlQuery.append(" IVA_COMISION_X_DEVENGAR, ");
		stringSqlQuery.append(" IVA_COMISION_POR_COBRAR, ");
		stringSqlQuery.append(" IVA_COMISION_INICIO_PERIODO, ");
		stringSqlQuery.append(" IVA_COMISION_INICIO_PERIODO_NVA_DISP, ");
		stringSqlQuery.append(" COBRO_IVA_COMISION_MES, ");
		stringSqlQuery.append(" SALDO_IVA_COMISION_X_COBRAR_CIERRE_FALLIDO, ");
		stringSqlQuery.append(" SALDO_IVA_COMISION_X_COBRAR_CIERRE, ");
		stringSqlQuery.append(" COBRO_TOTAL_COMISION_MES_CON_IVA, ");
		stringSqlQuery.append(" COMISION_RESTRUCTURA, ");
		stringSqlQuery.append(" TOTAL_COMISION_FALLIDOS_CON_IVA, ");
		stringSqlQuery.append(" SALDO_TOTAL_COMISION_CIERRE_CON_IVA, ");
		stringSqlQuery.append(" SALDO_INICIAL_EPRC_MAS_COM, ");
		stringSqlQuery.append(" SALDO_CAPITAL_INICIO_PERIODO_REST, ");
		stringSqlQuery.append(" INCREMENTO_RENOV_SEG_VIDA, ");
		stringSqlQuery.append(" INCREMENTO_RENOV_SEG_AUTO, ");
		stringSqlQuery.append(" NVL(INCREMENTO_RENOV_FUNERARIO,0) INCREMENTO_RENOV_FUNERARIO, ");
		stringSqlQuery.append(" INCREMENTO_RENOV, ");
		stringSqlQuery.append(" NUEVAS_DISPOSICIONES, ");
		stringSqlQuery.append(" COBRO_TOTAL_CAPITAL_CON_COMISION, ");
		stringSqlQuery.append(" COBRO_CAPITAL_DEL_MES, ");
		stringSqlQuery.append(" CAPITAL_REESTRUCTURADO, ");
		stringSqlQuery.append(" CAPITAL_FALLIDOS_ANULADOS_SIN_COM, ");
		stringSqlQuery.append(" SALDO_CAPITAL_CIERRE_CALC_CON_COM, ");
		stringSqlQuery.append(" INTERES_EPRC_INI, ");
		stringSqlQuery.append(" IVA_INTERES_EPRC_INI_P, ");
		stringSqlQuery.append(" PROV_INTERES, ");
		stringSqlQuery.append(" IVA_PROV_INTERES_24030804, ");
		stringSqlQuery.append(" INTERES_COBRADO, ");
		stringSqlQuery.append(" IVA_INTERES_COBRADO, ");
		stringSqlQuery.append(" INTERES_FALLIDO, ");
		stringSqlQuery.append(" IVA_INTERES_FALLIDO_P, ");
		stringSqlQuery.append(" SALDO_INTERES_CALC, ");
		stringSqlQuery.append(" IVA_SALDO_INTERES_CALC_P, ");
		stringSqlQuery.append(" INTERESES_MORATORIOS, ");
		stringSqlQuery.append(" IVA_MORATORIO_INTERES, ");
		stringSqlQuery.append(" INTERESES_PENA_LIQ_ANTIC, ");
		stringSqlQuery.append(" INTERES_SALDO_FAVOR, ");
		stringSqlQuery.append(" RECUPERACION_FALLIDO, ");
		stringSqlQuery.append(" ID_TIPO_CARTERA ");

		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" from  FMATF_T_REPORTE_COBRANZA rpt    "
				+ " inner join fmatf_t_cat_propietario prop on rpt.id_propietario = prop.id_propietario ");
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		String aux = "where ";
		if(idPropietariosArray != null && idPropietariosArray.length > 0) {
			stringSqlQuery.append(aux +"  rpt.id_propietario in (:idPropietario) ");
			aux = "and ";
		}
		if (periodo != null) {
			stringSqlQuery.append(aux +"  rpt.id_periodo = :periodo ");
			aux = "and ";
		}
		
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
		stringSqlQuery.append(" order by rpt.id_oper ");
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(FmatfTReporteCobranzaDes.class);
	}
}



