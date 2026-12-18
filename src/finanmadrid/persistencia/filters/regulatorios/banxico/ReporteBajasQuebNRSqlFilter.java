package finanmadrid.persistencia.filters.regulatorios.banxico;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportesCIBanco.BajasBIBM;

/***
 * @author jeanvega
 * Actualización: 26/04/2024
 * @author MCHAVEZ
 **/
public class ReporteBajasQuebNRSqlFilter extends SqlFilter {
	
	private String 	idPeriodo;
	private int 	propietario;
	
	
	public ReporteBajasQuebNRSqlFilter(String idPeriodo, int propietario){
		this.idPeriodo = idPeriodo;
		this.propietario = propietario;

	}
	

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append(" select o.numero_contrato folio_contrato, ");
				stringSqlQuery.append("       '20' tipo_credito, ");
				stringSqlQuery.append("       TO_CHAR(fpc.Fecha_fin,'yyyy/mm/dd') fecha_baja, ");
				stringSqlQuery.append("       '15' tipo_baja_credito, ");
				stringSqlQuery.append("       TO_CHAR(masc.Suma_Total_Capital + masc.suma_total_interes,'fm9999999990.00') monto_cqc, ");
				stringSqlQuery.append("       '0.0' monto_bd ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" from operaciones o ");
		stringSqlQuery.append(" inner join fmatf_t_cat_tipos_cartera tipo_ca on o.id_tipo_cartera = tipo_ca.id_tipo_cartera ");
		stringSqlQuery.append(" inner join fmatf_t_fallidos_sub_estatus masc on o.id_oper = masc.id_oper ");
		stringSqlQuery.append(" left join fmatf_cat_sub_estatus catm on masc.id_sub_estatus_actual = catm.id_sub_estatus ");
		stringSqlQuery.append(" left join CAT_PERIODOS_CONTABLES peri on masc.id_periodo = peri.id_periodo ");
		stringSqlQuery.append(" inner join vw_fecha_periodo_conta fpc on fpc.ID_PERIODO = peri.id_periodo ");
		
	}
	
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" where o.id_pros_oper is not null and masc.id_periodo = :idPeriodo and o.id_propietario = :propietario  ");
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("idPeriodo", idPeriodo);
		query.setParameter("propietario", propietario);
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		 
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(BajasBIBM.class);
	}


	
}
