package finanmadrid.persistencia.filters.procesos.renovaciones;

import java.util.Date;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.seguros.ConstantesSeguros.TipoSeguro;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlConsultaRecibosSegurosEnCeros;

public class ConsultaPrimerReciboSegurosEnCerosSqlFilter extends SqlFilter {
	
	private TipoSeguro tipoSeguro;
	private Long       idOper;
	private Long 	   idNivelada;
	private String     tipoPoliza;

	public ConsultaPrimerReciboSegurosEnCerosSqlFilter() {
		
	}
	
	public ConsultaPrimerReciboSegurosEnCerosSqlFilter(TipoSeguro tipoSeguro) {
		super();
		this.tipoSeguro = tipoSeguro;
	}
	
	public ConsultaPrimerReciboSegurosEnCerosSqlFilter(TipoSeguro tipoSeguro, Long idOper, Long idNivelada, String tipoPoliza) {
		super();
		this.tipoSeguro = tipoSeguro;
		this.idOper = idOper;
		this.idNivelada = idNivelada;
		this.tipoPoliza = tipoPoliza;
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlConsultaRecibosSegurosEnCeros.class);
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
		stringSqlQuery.append("  rownum identificador ");
		stringSqlQuery.append(" ,deta.id_oper  ");
		stringSqlQuery.append(" ,deta.NUMERO_RECIBO  ");

		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		
		
		if("POLIZA_NORMAL".equals(getTipoPoliza())) {
			
			stringSqlQuery.append(" from FMATF_T_AMORTIZACIONES_DETALLE deta  ");
			stringSqlQuery.append(" inner join fmatf_t_nivelada_rangos_coberturas rango on deta.id_oper = rango.id_oper  ");
			
			stringSqlQuery.append(" where deta.id_oper = "+getIdOper()+"  ");
			stringSqlQuery.append(" and   rango.id_nivelada_rangos = "+getIdNivelada()+"  ");
			stringSqlQuery.append(" and   rango.fecha_inicial_rango_arranque = deta.fecha_inicio ");
			
			if(TipoSeguro.AUTO.getId().equals(tipoSeguro.getId())) {
				stringSqlQuery.append(" and deta.id_accesorio = 2  ");
				
			}else if(TipoSeguro.VIDA.getId().equals(tipoSeguro.getId())) {
				stringSqlQuery.append(" and deta.id_accesorio = 3  ");
			}
			
			//stringSqlQuery.append(" and deta.insoluto = 0.0 and deta.capital = 0.0 and deta.interes = 0.0 and deta.iva = 0.0  ");
			stringSqlQuery.append(" order by  deta.NUMERO_RECIBO asc ");	
			
		}else if("POLIZA_EXTRA".equals(getTipoPoliza())) {
			
			stringSqlQuery.append(" from FMATF_T_AMORTIZACIONES_DETALLE deta  ");
			stringSqlQuery.append(" where deta.id_oper = "+getIdOper()+"  ");
			
			
			Date fechaActual = new Date();
			fechaActual = Parser.obtenerFechaEntrada(fechaActual);
			String fechaActualCadena = Parser.shDate(fechaActual);
			fechaActual = Parser.mkDate(fechaActualCadena);
			stringSqlQuery.append(" and deta.fecha_inicio >= to_date('"+fechaActualCadena+"','dd/mm/yyyy') ");
			
			if(TipoSeguro.AUTO.getId().equals(tipoSeguro.getId())) {
				stringSqlQuery.append(" and deta.id_accesorio = 2  ");
				
			}else if(TipoSeguro.VIDA.getId().equals(tipoSeguro.getId())) {
				stringSqlQuery.append(" and deta.id_accesorio = 3  ");
			}
			
			//stringSqlQuery.append(" and deta.insoluto = 0.0 and deta.capital = 0.0 and deta.interes = 0.0 and deta.iva = 0.0  ");
			stringSqlQuery.append(" order by  deta.NUMERO_RECIBO asc ");
			
			
		}
	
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

	public Long getIdNivelada() {
		return idNivelada;
	}

	public void setIdNivelada(Long idNivelada) {
		this.idNivelada = idNivelada;
	}

	public String getTipoPoliza() {
		return tipoPoliza;
	}

	public void setTipoPoliza(String tipoPoliza) {
		this.tipoPoliza = tipoPoliza;
	}
	
	

	
}
