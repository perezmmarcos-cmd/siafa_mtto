package finanmadrid.persistencia.filters.reportes;
/***
 * @author jeanvega
 **/
import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.ReporteCobranza;

public class RteValorFacturaSqlFilter extends SqlFilter {
	private Long propietario;
	private Integer tipoCartera;
	
	public RteValorFacturaSqlFilter(Long propietario, Long periodo, String fechaCorte, String fechaInicio, Integer tipoCartera){
		this.propietario = propietario;
		this.tipoCartera = tipoCartera;
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(ReporteCobranza.class);
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
	}

	@Override
	protected void addOptionalParameters(Query query) {
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" SELECT ");
		
		stringSqlQuery.append(" SELECT  ope.numero_contrato ");   
		stringSqlQuery.append(" ,CASE WHEN TRIM(fis.rfc) IS NOT NULL ");   
		stringSqlQuery.append(" THEN NVL(fis.nombre, '')||' '||NVL(fis.paterno, '')||' '||NVL(fis.materno, '') ");   
		stringSqlQuery.append(" ELSE NVL(mor.razon_social, 0) ");    
		stringSqlQuery.append(" END Nombre_cliente ");   
		stringSqlQuery.append(" ,TO_CHAR(cot.valor_vehiculo,'999,999,999.99')  Valor_Fact_Vehiculo ");   
		stringSqlQuery.append(" ,cso.descripcion Estatus ");    
		stringSqlQuery.append(" ,cpr.descripcion Propietario ");      
		stringSqlQuery.append(" ,tca.descripcion Cartera ");   
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" FROM  operaciones ope ");   
		stringSqlQuery.append(" INNER JOIN prospecto_operaciones poo ON  ope.id_pros_oper =  poo.id_pros_oper ");   
		stringSqlQuery.append(" AND  poo.cve_status IN (7, 8, 19, 20, 23, 25)  ");
		stringSqlQuery.append(" LEFT JOIN fisicas  fis  ON  TRIM(poo.rfc) = TRIM(fis.rfc) ");                  
		stringSqlQuery.append(" LEFT JOIN morales mor   ON  TRIM(poo.rfc) = TRIM(mor.rfc) ");                  
		stringSqlQuery.append(" INNER JOIN prospecto pro ON  poo.id_pros_oper =  pro.id_pros_oper ");   
		stringSqlQuery.append(" AND  pro.tipo_accesorio = 8  ");   
		stringSqlQuery.append(" AND  pro.status_activo = 'S'  ");                                                       
		stringSqlQuery.append(" INNER JOIN cotizaciones cot ON  pro.id_accesorio = cot.id_cotizacion  ");      
		stringSqlQuery.append(" INNER JOIN fmatf_t_cat_propietario cpr ON ope.id_propietario = cpr.id_propietario ");   
		stringSqlQuery.append(" INNER JOIN cat_status_operacion cso   ON  poo.cve_status =  cso.cve_status  ");   
		stringSqlQuery.append(" INNER JOIN fmatf_t_cat_tipos_cartera tca ON ope.id_tipo_cartera = tca.id_tipo_cartera  ");   
		stringSqlQuery.append(" WHERE ope.id_propietario = " + propietario);      
		stringSqlQuery.append(" AND  ope.id_tipo_cartera  = "+ tipoCartera);
		stringSqlQuery.append(" ORDER BY ope.numero_contrato ");
	}
}



