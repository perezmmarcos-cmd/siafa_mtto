package finanmadrid.persistencia.filters.procesos.renovaciones;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlConsultaMontoPorFechas;

public class ConsultaMontoDeudaPorFechaSqlFilter extends SqlFilter {
	
	private Long     idOper;
	private Long     idAccesorio;
	private String   fechaInicioArranque;
	private String   fechaInicioFinal;
	

	public ConsultaMontoDeudaPorFechaSqlFilter() {
		super();
	}

	public ConsultaMontoDeudaPorFechaSqlFilter(Long idOper, Long idAccesorio, String fechaInicioArranque,
			String fechaInicioFinal) {
		super();
		this.idOper = idOper;
		this.idAccesorio = idAccesorio;
		this.fechaInicioArranque = fechaInicioArranque;
		this.fechaInicioFinal = fechaInicioFinal;
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlConsultaMontoPorFechas.class);
			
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
		stringSqlQuery.append("	deta.id_oper  ");
		stringSqlQuery.append("	,SUM(cobr.capital+cobr.interes+cobr.iva) monto_deuda  ");
	
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append("	from FMATF_T_AMORTIZACIONES_DETALLE deta  ");
		stringSqlQuery.append("	inner join FMATF_T_COBRO_AMORTIZA_DETALLE cobr on deta.id_oper = cobr.id_oper and deta.id_accesorio = cobr.id_accesorio and deta.numero_recibo = cobr.numero_recibo  ");
		stringSqlQuery.append("	where deta.id_accesorio = "+getIdAccesorio()+"  ");
		stringSqlQuery.append("	and deta.fecha_inicio between to_date('"+getFechaInicioArranque()+"','dd/mm/yyyy') and to_date('"+getFechaInicioFinal()+"','dd/mm/yyyy')  ");
		stringSqlQuery.append("	and deta.id_oper = "+getIdOper()+"  ");
		stringSqlQuery.append("	group by deta.id_oper  ");

	}

	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}


	public String getFechaInicioArranque() {
		return fechaInicioArranque;
	}


	public void setFechaInicioArranque(String fechaInicioArranque) {
		this.fechaInicioArranque = fechaInicioArranque;
	}

	public String getFechaInicioFinal() {
		return fechaInicioFinal;
	}


	public void setFechaInicioFinal(String fechaInicioFinal) {
		this.fechaInicioFinal = fechaInicioFinal;
	}

	public Long getIdAccesorio() {
		return idAccesorio;
	}

	public void setIdAccesorio(Long idAccesorio) {
		this.idAccesorio = idAccesorio;
	}
	
	
}
