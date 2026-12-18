package finanmadrid.persistencia.filters.procesos.renovaciones;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.dominio.seguros.ConstantesSeguros.TipoSeguro;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlConsultaConteoTabla;

public class ConsultaConteoRecibosTablaSqlFilter extends SqlFilter {
	
	private TipoSeguro tipoSeguro;
	private Long       idOper;
	private String     fechaInicio;
	private String     fechaFinal;

	public ConsultaConteoRecibosTablaSqlFilter() {
		
	}
	
	public ConsultaConteoRecibosTablaSqlFilter(TipoSeguro tipoSeguro, Long idOper, String fechaInicio,
			String fechaFinal) {
		super();
		this.tipoSeguro = tipoSeguro;
		this.idOper = idOper;
		this.fechaInicio = fechaInicio;
		this.fechaFinal = fechaFinal;
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlConsultaConteoTabla.class);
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
		stringSqlQuery.append(" de.id_oper  ");
		stringSqlQuery.append(" ,count(*) conteo  ");

	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append(" from FMATF_T_AMORTIZACIONES_DETALLE de  ");
		stringSqlQuery.append(" where de.id_oper = "+getIdOper()+" ");
		stringSqlQuery.append(" and de.ID_ACCESORIO = "+tipoSeguro.getId()+" ");
		stringSqlQuery.append(" and de.fecha_inicio between to_date('"+getFechaInicio()+"','dd/mm/yyyy') and to_date('"+getFechaFinal()+"','dd/mm/yyyy')  ");
		stringSqlQuery.append(" group by de.id_oper  ");
		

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
