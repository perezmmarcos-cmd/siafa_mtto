package finanmadrid.persistencia.filters.procesos.comisiones.apertura;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlComisionAperturaAjusteTxt;

/**
 * 
 * @author amarroqu
 *
 */
@Deprecated
public class ComisionAperturaAjusteTxtSqlFilter extends SqlFilter {

	private Long[] contratosArray;
	private Long cuenta = 14080200L;
	private Long periodo;
	private Long[] idTxtArray;

	
	public ComisionAperturaAjusteTxtSqlFilter(final Long... contratosArray) {
		super();
		this.contratosArray = contratosArray;
	}

	
	public ComisionAperturaAjusteTxtSqlFilter(Long[] contratosArray, Long periodo) {
		super();
		this.periodo = periodo;
		this.contratosArray = contratosArray;
	}
	/**
	 * 
	 * 
	 * @param periodo
	 * @param contrato
	 * @param idTxtArray - Asientos en txt que serán ajustados en asientos_contables
	 */
	public ComisionAperturaAjusteTxtSqlFilter(Long contrato, Long[] idTxtArray) {
		super();
		this.contratosArray = new Long[1];
		contratosArray[0] = contrato;
		this.idTxtArray = idTxtArray;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select op.id_oper ");
		stringSqlQuery.append(",cpc.id_periodo ");
		stringSqlQuery.append(",txt.id_txt ");
		stringSqlQuery.append(",txt.naturaleza ");
		stringSqlQuery.append(",txt.importe provision_periodo ");
		//TODO: Validar factor IVA
		stringSqlQuery.append(",case when cpc.id_periodo < 19  and ci.tipo like 'IVA' then  0.15 ");
	    stringSqlQuery.append(" else case when cpc.id_periodo < 19  and ci.tipo like 'IVA FRONTERA' then  0.10 ");
		stringSqlQuery.append(" else case when cpc.id_periodo >= 19  and ci.tipo like 'IVA' then 0.16 ");
		stringSqlQuery.append(" else case when cpc.id_periodo >= 19  and ci.tipo like 'IVA FRONTERA' then  0.11 ");
		stringSqlQuery.append(" end end end end iva ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from asientos_txt txt ");
		stringSqlQuery.append("left outer join cat_periodos_contables cpc on concat(substr(to_char(txt.periodo),1,4),substr(to_char(txt.periodo),6,7)) = cpc.periodo ");
		stringSqlQuery.append("left outer join operaciones op on txt.contrato = to_number(op.numero_contrato) ");
		stringSqlQuery.append("left outer join vw_pros_vehiculo_cotizacion vp on op.id_pros_oper = vp.id_pros_oper ");
		stringSqlQuery.append("left outer join cotizaciones cot on vp.id_cotizacion = cot.id_cotizacion ");
		stringSqlQuery.append("left outer join cat_iva ci on cot.cve_iva = ci.cve_iva ");

	}


	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("where txt.id_cuenta = :cuenta ");
		
		if (periodo != null){
			stringSqlQuery.append("and  cpc.id_periodo in (:periodo) ");
		}
		
		
		if (contratosArray != null && contratosArray.length > 0){
			stringSqlQuery.append("and  to_number(txt.contrato) in (:contratos) ");
		}
		
		if (idTxtArray != null && idTxtArray.length > 0){
			stringSqlQuery.append("and txt.id_txt in (:txtArray) ");
		}
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("cuenta", cuenta);
		
		if (periodo != null){
			query.setParameter("periodo", periodo);
		}
		
		if (contratosArray != null && contratosArray.length > 0){
			query.setParameterList("contratos", contratosArray);
		}
		
		if (idTxtArray != null && idTxtArray.length > 0){
			query.setParameterList("txtArray", idTxtArray);
		}
		
	}


	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}


	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlComisionAperturaAjusteTxt.class);
	}

}
