package finanmadrid.persistencia.filters.procesos.renovaciones;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.dominio.seguros.ConstantesSeguros.TipoSeguro;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlContratosNiveladosResiduales;

public class ContratosNiveladosResidualesSqlFilter extends SqlFilter {
	
	private TipoSeguro tipoSeguro;
	private Long       idOper;

	public ContratosNiveladosResidualesSqlFilter() {
		
	}
	
	public ContratosNiveladosResidualesSqlFilter(TipoSeguro tipoSeguro) {
		super();
		this.tipoSeguro = tipoSeguro;
	}
	
	public ContratosNiveladosResidualesSqlFilter(TipoSeguro tipoSeguro, Long idOper) {
		super();
		this.tipoSeguro = tipoSeguro;
		this.idOper = idOper;
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlContratosNiveladosResiduales.class);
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
		
		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" o.numero_contrato  ");
		//stringSqlQuery.append(" ,cobe.FECHA_INICIAL_RANGO_ARRANQUE  ");
		//stringSqlQuery.append(" ,cobe.FECHA_INICIAL_RANGO_TERMINO  ");
		//stringSqlQuery.append(" ,fechas.FECHA_INICIO  ");
		stringSqlQuery.append(" ,(cobe.FECHA_FIN_RANGO_ARRANQUE+1) fecha_vencimiento_inicio  ");
		stringSqlQuery.append(" ,(cobe.FECHA_FIN_RANGO_TERMINO+1)  fecha_vencimiento_final  ");
		stringSqlQuery.append(" ,cobe.ID_NIVELADA_RANGOS  ");
		stringSqlQuery.append(" ,cobe.RECIBO_INICIAL  ");
		stringSqlQuery.append(" ,cobe.RECIBO_FINAL  ");
		stringSqlQuery.append(" ,MONTHS_BETWEEN(fechas.FECHA_INICIO,cobe.FECHA_INICIAL_RANGO_ARRANQUE)+1 plazo_remanente  ");
		stringSqlQuery.append(" ,fechas.FECHA_FIN +1 fecha_vencimiento_tabla  ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append(" from fmatf_t_nivelada_rangos_coberturas cobe  ");
		stringSqlQuery.append(" inner join operaciones o on cobe.id_oper = o.id_oper  ");
		stringSqlQuery.append(" inner join(  ");
		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" am.id_oper  ");
		stringSqlQuery.append(" ,am.FECHA_INICIO  ");
		stringSqlQuery.append(" ,am.FECHA_FIN  ");
		stringSqlQuery.append(" from amortizaciones am  ");
		stringSqlQuery.append(" inner join(  ");
		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" max(am.numero_recibo) numero_recibo  ");
		stringSqlQuery.append(" ,am.id_oper  ");
		stringSqlQuery.append(" from amortizaciones am  ");
		stringSqlQuery.append(" group by am.id_oper  ");
		stringSqlQuery.append(" )MAXIMO on am.id_oper = MAXIMO.id_oper and am.numero_recibo = MAXIMO.numero_recibo  ");
		stringSqlQuery.append(" where am.interes > 0.0 and am.iva > 0.0  ");
		stringSqlQuery.append(" )fechas on cobe.id_oper = fechas.id_oper  ");
		
		if(TipoSeguro.AUTO.getId().equals(tipoSeguro.getId())) {
			stringSqlQuery.append(" where cobe.SEGURO_AUTO_ACTIVO = 'N'  ");
			
		}else if(TipoSeguro.VIDA.getId().equals(tipoSeguro.getId())) {
			stringSqlQuery.append(" where cobe.SEGURO_VIDA_ACTIVO = 'N'  ");
		}
		
		stringSqlQuery.append(" and fechas.FECHA_INICIO between cobe.FECHA_INICIAL_RANGO_ARRANQUE and cobe.FECHA_INICIAL_RANGO_TERMINO  ");
		stringSqlQuery.append(" and (MONTHS_BETWEEN(fechas.FECHA_INICIO,cobe.FECHA_INICIAL_RANGO_ARRANQUE)+1) < 12  ");

	}

	public TipoSeguro getTipoSeguro() {
		return tipoSeguro;
	}

	public void setTipoSeguro(TipoSeguro tipoSeguro) {
		this.tipoSeguro = tipoSeguro;
	}

	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}



	
}
