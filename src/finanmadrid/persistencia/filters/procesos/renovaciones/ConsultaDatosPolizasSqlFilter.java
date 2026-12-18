package finanmadrid.persistencia.filters.procesos.renovaciones;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlConsultaDatosPoliza;

public class ConsultaDatosPolizasSqlFilter extends SqlFilter {
	
	private Long   idOper;
	private Long   idTipoSeguro;

	public ConsultaDatosPolizasSqlFilter() {
		super();
	}

	public ConsultaDatosPolizasSqlFilter(Long idOper, Long idTipoSeguro) {
		super();
		this.idOper = idOper;
		this.idTipoSeguro = idTipoSeguro;
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlConsultaDatosPoliza.class);
			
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
		
		stringSqlQuery.append("	select   ");
		stringSqlQuery.append("	rownum indicador_poliza  ");
		stringSqlQuery.append("	,o.id_oper  ");
		stringSqlQuery.append("	,o.id_pros_oper  ");
		stringSqlQuery.append("	,ps.poliza  ");
		stringSqlQuery.append("	,ase.descripcion_broker aseguradora  ");
		stringSqlQuery.append("	,nvl(cs.prima_total,0.0) prima_total  ");
		stringSqlQuery.append("	,nvl(cs.prima_neta,0.0) prima_neta  ");
		stringSqlQuery.append("	,nvl(cs.iva,0.0) iva  ");
		stringSqlQuery.append("	,nvl(cs.derecho_poliza,0.0) derecho_poliza  ");
		stringSqlQuery.append("	,ps.id_tipo_seguro  ");
	
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("	from prospecto pp  ");
		stringSqlQuery.append("	inner join operaciones o on pp.id_pros_oper = o.id_pros_oper  ");
		stringSqlQuery.append("	inner join fmatf_t_poliza_seguros ps on ps.id_cotizacion_seguro = pp.id_accesorio  ");
		stringSqlQuery.append("	inner join FMATF_T_COTIZACION_SEGURO cs on ps.id_cotizacion_seguro = cs.id_cotizacion_seguro   ");
		stringSqlQuery.append("	inner join Fmatf_T_Cat_Aseguradora_Broker ase on cs.id_aseguradora = ase.ID_ASEGURADORA and ase.ID_TIPO_BROKER = 4  ");
		stringSqlQuery.append("	where pp.id_rol = 8 and pp.status_activo = 'S' and pp.tipo_accesorio in (25,26)  ");
		stringSqlQuery.append("	and o.id_oper = "+getIdOper()+" ");
		stringSqlQuery.append("	and ps.id_tipo_seguro = "+getIdTipoSeguro()+" ");	

	}

	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	public Long getIdTipoSeguro() {
		return idTipoSeguro;
	}

	public void setIdTipoSeguro(Long idTipoSeguro) {
		this.idTipoSeguro = idTipoSeguro;
	}
	
	
}
