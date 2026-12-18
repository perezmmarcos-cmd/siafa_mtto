package finanmadrid.persistencia.filters.consultas;

import org.hibernate.Query;
import org.hibernate.SQLQuery;
import finanmadrid.beans.apertura.cotizador.SqlAccesorioFinanciadoGenerico;

import finanmadrid.persistencia.filters.SqlFilter;


/**
 * 
 * @author MPEREZ
 *
 */
public class MontosAccesoriosFinanciadosSqlFilter  extends SqlFilter{
	
	private Long idProsOper;
		
	public MontosAccesoriosFinanciadosSqlFilter(Long idProsOper) {
			super();
			this.idProsOper = idProsOper;
		}



	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		  
		  
		stringSqlQuery.append(" select po.id_pros_oper , rmc.id_opcion_accesorio, rmc.id_cotizacion, rmc.monto, caf.descripcion descripcion_Accesorio");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" from prospecto_operaciones po ");	
		stringSqlQuery.append(" inner join vw_pros_vehiculo_cotizacion vpvc ");
		stringSqlQuery.append(" on po.id_pros_oper = vpvc.id_pros_oper ");
		stringSqlQuery.append(" left outer join residencia_movtos_cotizacion rmc ");
		stringSqlQuery.append(" on vpvc.id_cotizacion = rmc.id_cotizacion and rmc.id_forma_liquidacion= 1 ");		
		stringSqlQuery.append(" left join CAT_ACCESORIOS_FINANCIADOS caf on rmc.id_opcion_accesorio= caf.id_accesorio_financiado ");		

	}


	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" where po.id_pros_oper = :idProsOper ");
	}	

	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("idProsOper", idProsOper);
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlAccesorioFinanciadoGenerico.class);
	}

}

