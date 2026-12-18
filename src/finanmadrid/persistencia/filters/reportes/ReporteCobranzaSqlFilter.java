package finanmadrid.persistencia.filters.reportes;
/***
 * @author jeanvega
 **/
import org.apache.commons.lang.ArrayUtils;
import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.ReporteCobranza;

public class ReporteCobranzaSqlFilter extends SqlFilter {

	private Long[] idPropietariosArray;
	private Long[] carterasCIBanco;
	private Long tipoCartera;
	private Long periodo;
	
	
	public ReporteCobranzaSqlFilter(Long periodo, Long tipoCartera, Long[] idPropietariosArray, Long[] carterasCIBanco){
		this.periodo = periodo;
		this.tipoCartera = tipoCartera;
		this.idPropietariosArray = idPropietariosArray;
		this.carterasCIBanco = carterasCIBanco;
	}
	

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" SELECT to_number(ope.numero_contrato) numero_contrato  ");
		stringSqlQuery.append(" , CASE WHEN vcp.TP = 1 THEN vcp.PATERNO || ' ' || vcp.MATERNO || ' ' || vcp.NOMBRE else vcp.NOMBRE END nombre_cliente "); 
		stringSqlQuery.append(" , vcp.ID_PERSONA || (CASE WHEN vcp.TP = 1 THEN 'F' ELSE 'M' END) clave_cliente "); 
		stringSqlQuery.append(" , rpt.sdo_principal_inicial sdo_capital_ini_periodo ");
		stringSqlQuery.append(" , rpt.cobro_capital_tot cobro_total_principal ");
		stringSqlQuery.append(" , rpt.cobro_principal cobro_capital ");
		stringSqlQuery.append(" , rpt.cobro_comision cobro_comision ");
		stringSqlQuery.append(" , rpt.sdo_principal_cierre saldo_capital_cierre_per ");
		stringSqlQuery.append(" , rpt.sdo_interes_inicial sdo_interes_ini_periodo ");
		stringSqlQuery.append(" , rpt.interes_devengado intereses_devengados ");
		stringSqlQuery.append(" , rpt.interes_cobrado interes_cobrados ");
		stringSqlQuery.append(" , rpt.sdo_interes_cierre total_intereses_dev_noc_cob ");
		stringSqlQuery.append(" , rpt.ajuste_interes ajuste_intereses ");
		stringSqlQuery.append(" , rpt.sdo_cartera_tot_cierre cierre_cartera ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" FROM fmatf_t_rpt_cobranza rpt    ");
		stringSqlQuery.append(" left JOIN operaciones ope ON rpt.id_oper = ope.id_oper ");
		stringSqlQuery.append(" left JOIN VW_CLIENTES_PROSPECTO vcp ON ope.ID_PROS_OPER = vcp.ID_PROS_OPER  ");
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
		
		if (tipoCartera != null) {
			stringSqlQuery.append(aux +"  ope.id_tipo_cartera  = :tipoCartera ");
			aux = "and ";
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
		
		if (periodo != null) {
			query.setParameter("periodo", periodo);
		}
		
		if (tipoCartera != null) {
			query.setParameter("tipoCartera", tipoCartera);
		}
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" order by ope.id_oper ");
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(ReporteCobranza.class);
	}
}



