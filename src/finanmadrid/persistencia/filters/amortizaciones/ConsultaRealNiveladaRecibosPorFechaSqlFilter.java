package finanmadrid.persistencia.filters.amortizaciones;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.amortizacion.SqlRecibosRealNivelada;

public class ConsultaRealNiveladaRecibosPorFechaSqlFilter extends SqlFilter {
	
	private Long idOper; 
	private Long tipoSeguro;
	private String fechaInicio;
	private String fechaFinal;

	public ConsultaRealNiveladaRecibosPorFechaSqlFilter(Long idOper, Long tipoSeguro, String fechaInicio,
			String fechaFinal) {
		super();
		this.idOper = idOper;
		this.tipoSeguro = tipoSeguro;
		this.fechaInicio = fechaInicio;
		this.fechaFinal = fechaFinal;
	}


	public ConsultaRealNiveladaRecibosPorFechaSqlFilter() {

	}


	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" rownum identificador ");
		stringSqlQuery.append(" ,de.id_oper ");
		stringSqlQuery.append(" ,de.numero_recibo ");
		stringSqlQuery.append(" ,de.id_accesorio ");
		stringSqlQuery.append(" ,de.fecha_inicio ");
	}


	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" from FMATF_T_AMORTIZACIONES_DETALLE de ");
		stringSqlQuery.append(" where de.id_oper = "+getIdOper()+" ");
		stringSqlQuery.append(" and  de.id_accesorio = "+getTipoSeguro()+" ");
		stringSqlQuery.append(" and de.fecha_inicio between to_date('"+getFechaInicio()+"','dd/mm/yyyy') and to_date('"+getFechaFinal()+"','dd/mm/yyyy') ");
		
	}
	

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {

				
	}

	@Override
	protected void addOptionalParameters(Query query) {
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlRecibosRealNivelada.class);
		
	}

	public Long getIdOper() {
		return idOper;
	}


	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}


	public Long getTipoSeguro() {
		return tipoSeguro;
	}


	public void setTipoSeguro(Long tipoSeguro) {
		this.tipoSeguro = tipoSeguro;
	}

	public String getFechaInicio() {
		return fechaInicio;
	}

	public void setFechaInicio(String fechaInicio) {
		this.fechaInicio = fechaInicio;
	}

	public String getFechaFinal() {
		return fechaFinal;
	}

	public void setFechaFinal(String fechaFinal) {
		this.fechaFinal = fechaFinal;
	}

	
	
}
