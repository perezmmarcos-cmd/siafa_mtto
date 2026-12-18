package finanmadrid.persistencia.filters.procesos.renovaciones;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.dominio.seguros.ConstantesSeguros.TipoSeguro;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlConsultaRangosActivosNivelada;

public class ConsultaRangosActivosNiveladosSqlFilter extends SqlFilter {
	
	private TipoSeguro tipoSeguro;
	private Long       idOper;
	private String     tipoActivo;

	public ConsultaRangosActivosNiveladosSqlFilter() {
		
	}
	
	public ConsultaRangosActivosNiveladosSqlFilter(TipoSeguro tipoSeguro) {
		super();
		this.tipoSeguro = tipoSeguro;
	}
	
	public ConsultaRangosActivosNiveladosSqlFilter(TipoSeguro tipoSeguro, Long idOper,String tipoActivo) {
		super();
		this.tipoSeguro = tipoSeguro;
		this.idOper = idOper;
		this.tipoActivo = tipoActivo;
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlConsultaRangosActivosNivelada.class);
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
		
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" ran.ID_NIVELADA_RANGOS  ");
		stringSqlQuery.append(" ,ran.ID_OPER ");
		stringSqlQuery.append(" ,ran.poliza_extra_auto ");
		stringSqlQuery.append(" ,ran.poliza_extra_vida ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append(" from fmatf_t_nivelada_rangos_coberturas ran ");
		stringSqlQuery.append(" where ran.id_oper = "+getIdOper()+" ");
		
		if(TipoSeguro.AUTO.getId().equals(tipoSeguro.getId())) {
			stringSqlQuery.append(" and ran.SEGURO_AUTO_ACTIVO = '"+getTipoActivo()+"' ");
			
		}else if(TipoSeguro.VIDA.getId().equals(tipoSeguro.getId())) {
			stringSqlQuery.append(" and ran.SEGURO_VIDA_ACTIVO = '"+getTipoActivo()+"' ");
		}
		
		stringSqlQuery.append(" order by ran.ID_NIVELADA_RANGOS desc ");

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

	public String getTipoActivo() {
		return tipoActivo;
	}

	public void setTipoActivo(String tipoActivo) {
		this.tipoActivo = tipoActivo;
	}

	

	
}
