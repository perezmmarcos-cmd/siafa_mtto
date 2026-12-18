package finanmadrid.dominio.regulatorios.calificacion;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.filters.consultas.ContratosComercialFisicasSqlFilter;
import finanmadrid.persistencia.filters.consultas.ContratosComercialSqlFilter;
import finanmadrid.persistencia.filters.consultas.ContratosConsumoSqlFilter;
import finanmadrid.persistencia.filters.consultas.ResumenCalificaBuroSqlFilter;
import finanmadrid.persistencia.filters.consultas.ResumenCalificaSqlFilter;
import finanmadrid.persistencia.filters.consultas.ResumenEstadosFinancierosSqlFilter;
import finanmadrid.persistencia.filters.consultas.ResumenInfoCualitativaSqlFilter;
import finanmadrid.persistencia.filters.credito.ResumenCalificacionSqlFilter;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.reportes.SqlConsultaCobranza;
import finanmadrid.persistencia.pojo.reportes.SqlConsultaContratosComercial;
import finanmadrid.persistencia.pojo.reportes.SqlConsultaContratosConsumo;
import finanmadrid.persistencia.pojo.reportes.SqlConsultaInfoCarteraConsumo;
import finanmadrid.persistencia.pojo.reportes.eprc.SqlInfoCarteraComercial;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * 
 * 
 * @author AMARROQUIN
 *
 */
@SuppressWarnings("unchecked")
public class ConsultasCalificacionCarteraManejador extends SiafaManejador implements ConsultasCalificacionCarteraService  {
	private static Log log = LogFactory.getLog(ConsultasCalificacionCarteraManejador.class);
	
	private FilterService filterService; 
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.cargaCalificacionCartera.BatchCalificacionCarteraService#consultarResumenCalificacion(java.lang.Long, java.lang.Long)
	 */
	@Override
	public List<SqlConsultaCobranza> consultarResumenCalificacion(Long idPeriodo, Long idTipoCartera, Long idPropietario) throws FinanMadridException {
		log.debug("Consultar resumen Cobranza...");
		try {
			SqlFilter filter = new ResumenCalificacionSqlFilter(idPeriodo, idTipoCartera, idPropietario);
			return (List<SqlConsultaCobranza>) filterService.findBySqlFilter(filter);
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al consultar resumen Cobranza");
		}
	}
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.calificacion.ConsultasCalificacionCarteraService#consultarInfoCarteraComercial(java.lang.Long, java.lang.Long)
	 */
	@Override
	public List<SqlInfoCarteraComercial> consultarInfoCarteraComercial(Long idPeriodo, Long tipo) throws FinanMadridException, ValidationException {
		log.debug("Consultar Info Cartera Comercial...");
		try {
			List<SqlInfoCarteraComercial> listaFinal = new ArrayList<SqlInfoCarteraComercial>();
			
			if(idPeriodo != null && tipo != null){
				List<SqlInfoCarteraComercial> listaCalificaBuro = new ArrayList<SqlInfoCarteraComercial>();
				List<SqlInfoCarteraComercial> listaInfoCualitativa = new ArrayList<SqlInfoCarteraComercial>();
				List<SqlInfoCarteraComercial> listaEstadoFinancieros = new ArrayList<SqlInfoCarteraComercial>();
				
				if(tipo.equals(1L)){
					SqlFilter filtercb = new ResumenCalificaBuroSqlFilter(idPeriodo,tipo.toString());
					listaCalificaBuro = (List<SqlInfoCarteraComercial>) filterService.findBySqlFilter(filtercb);
					listaFinal.addAll(listaCalificaBuro);
				}
				
				if(tipo.equals(2L)){
					SqlFilter filteric = new ResumenInfoCualitativaSqlFilter(idPeriodo,tipo.toString());
					listaInfoCualitativa = (List<SqlInfoCarteraComercial>) filterService.findBySqlFilter(filteric);
					listaFinal.addAll(listaInfoCualitativa);
				}
				
				if(tipo.equals(3L)){
					SqlFilter filteref = new ResumenEstadosFinancierosSqlFilter(idPeriodo,tipo.toString());
					listaEstadoFinancieros = (List<SqlInfoCarteraComercial>) filterService.findBySqlFilter(filteref);
					listaFinal.addAll(listaEstadoFinancieros);
				}
				
				return listaFinal;
			}else if(idPeriodo != null){
				
				List<SqlInfoCarteraComercial> listaCalificaBuro = new ArrayList<SqlInfoCarteraComercial>();
				List<SqlInfoCarteraComercial> listaInfoCualitativa = new ArrayList<SqlInfoCarteraComercial>();
				List<SqlInfoCarteraComercial> listaEstadoFinancieros = new ArrayList<SqlInfoCarteraComercial>();

				SqlFilter filtercb = new ResumenCalificaBuroSqlFilter(idPeriodo);
				listaCalificaBuro = (List<SqlInfoCarteraComercial>) filterService.findBySqlFilter(filtercb);
				listaFinal.addAll(listaCalificaBuro);
				
				SqlFilter filteric = new ResumenInfoCualitativaSqlFilter(idPeriodo);
				listaInfoCualitativa = (List<SqlInfoCarteraComercial>) filterService.findBySqlFilter(filteric);
				listaFinal.addAll(listaInfoCualitativa);
				
				SqlFilter filteref = new ResumenEstadosFinancierosSqlFilter(idPeriodo);
				listaEstadoFinancieros = (List<SqlInfoCarteraComercial>) filterService.findBySqlFilter(filteref);
				listaFinal.addAll(listaEstadoFinancieros);
				
				return listaFinal;
			}else if(tipo != null){

				List<SqlInfoCarteraComercial> listaCalificaBuro = new ArrayList<SqlInfoCarteraComercial>();
				List<SqlInfoCarteraComercial> listaInfoCualitativa = new ArrayList<SqlInfoCarteraComercial>();
				List<SqlInfoCarteraComercial> listaEstadoFinancieros = new ArrayList<SqlInfoCarteraComercial>();
				
				if(tipo.equals(1L)){
					SqlFilter filtercb = new ResumenCalificaBuroSqlFilter(tipo.toString());
					listaCalificaBuro = (List<SqlInfoCarteraComercial>) filterService.findBySqlFilter(filtercb);
					listaFinal.addAll(listaCalificaBuro);					
				}

				if(tipo.equals(2L)){
					SqlFilter filteric = new ResumenInfoCualitativaSqlFilter(tipo.toString());
					listaInfoCualitativa = (List<SqlInfoCarteraComercial>) filterService.findBySqlFilter(filteric);
					listaFinal.addAll(listaInfoCualitativa);
				}

				if(tipo.equals(3L)){
					SqlFilter filteref = new ResumenEstadosFinancierosSqlFilter(tipo.toString());
					listaEstadoFinancieros = (List<SqlInfoCarteraComercial>) filterService.findBySqlFilter(filteref);
					listaFinal.addAll(listaEstadoFinancieros);
				}

				return listaFinal;
			}
			else{
				
				List<SqlInfoCarteraComercial> listaCalificaBuro = new ArrayList<SqlInfoCarteraComercial>();
				List<SqlInfoCarteraComercial> listaInfoCualitativa = new ArrayList<SqlInfoCarteraComercial>();
				List<SqlInfoCarteraComercial> listaEstadoFinancieros = new ArrayList<SqlInfoCarteraComercial>();

				SqlFilter filtercb = new ResumenCalificaBuroSqlFilter();
				listaCalificaBuro = (List<SqlInfoCarteraComercial>) filterService.findBySqlFilter(filtercb);
				listaFinal.addAll(listaCalificaBuro);
				
				SqlFilter filteric = new ResumenInfoCualitativaSqlFilter();
				listaInfoCualitativa = (List<SqlInfoCarteraComercial>) filterService.findBySqlFilter(filteric);
				listaFinal.addAll(listaInfoCualitativa);
				
				SqlFilter filteref = new ResumenEstadosFinancierosSqlFilter();
				listaEstadoFinancieros = (List<SqlInfoCarteraComercial>) filterService.findBySqlFilter(filteref);
				listaFinal.addAll(listaEstadoFinancieros);
				
				return listaFinal;
			}
			


		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al consultar resumen Información Cartera Comercial");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.calificacion.ConsultasCalificacionCarteraService#consultarInfoCarteraConsumo(java.lang.Long, java.lang.Long)
	 */
	@Override
	public List<SqlConsultaInfoCarteraConsumo> consultarInfoCarteraConsumo(Long idPeriodo, Long tipo) throws FinanMadridException, ValidationException {

		log.debug("Consultar Info Cartera Comercial...");
		try {
			List<SqlConsultaInfoCarteraConsumo> listaFinal = new ArrayList<SqlConsultaInfoCarteraConsumo>();
			
			if(idPeriodo != null && tipo != null) {
				List<SqlConsultaInfoCarteraConsumo> listaCalifica = new ArrayList<SqlConsultaInfoCarteraConsumo>();
				
				if(tipo.equals(1L)){
					SqlFilter filtercb = new ResumenCalificaSqlFilter(idPeriodo,tipo.toString());
					listaCalifica = (List<SqlConsultaInfoCarteraConsumo>) filterService.findBySqlFilter(filtercb);
					listaFinal.addAll(listaCalifica);
				}
				
				return listaFinal;
			}else if(idPeriodo != null) {
				
				List<SqlConsultaInfoCarteraConsumo> listaCalifica = new ArrayList<SqlConsultaInfoCarteraConsumo>();

				SqlFilter filtercb = new ResumenCalificaSqlFilter(idPeriodo);
				listaCalifica = (List<SqlConsultaInfoCarteraConsumo>) filterService.findBySqlFilter(filtercb);
				listaFinal.addAll(listaCalifica);
				
				return listaFinal;
			}else if(tipo != null) {

				List<SqlConsultaInfoCarteraConsumo> listaCalifica = new ArrayList<SqlConsultaInfoCarteraConsumo>();
				
				if(tipo.equals(1L)){
					SqlFilter filtercb = new ResumenCalificaSqlFilter(tipo.toString());
					listaCalifica = (List<SqlConsultaInfoCarteraConsumo>) filterService.findBySqlFilter(filtercb);
					listaFinal.addAll(listaCalifica);					
				}

				return listaFinal;
			}
			else {
				
				List<SqlConsultaInfoCarteraConsumo> listaCalifica = new ArrayList<SqlConsultaInfoCarteraConsumo>();

				SqlFilter filtercb = new ResumenCalificaSqlFilter();
				listaCalifica = (List<SqlConsultaInfoCarteraConsumo>) filterService.findBySqlFilter(filtercb);
				listaFinal.addAll(listaCalifica);
				
				return listaFinal;
			}

		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al consultar resumen Información Cartera Comercial");
		}
		
	}	

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.calificacion.ConsultasCalificacionCarteraService#consultarContratosConsumo()
	 */
	@Override
	public List<SqlConsultaContratosConsumo> consultarContratosConsumo(Long periodo)	throws FinanMadridException, ValidationException {
		log.debug("Consultar Contratos Consumo...");
		String fechaInicio = "";
		
		CatPeriodosContables periodos = (CatPeriodosContables) findById(periodo, CatPeriodosContables.class);
		if(periodos != null){
			fechaInicio = "01/"+periodos.getPeriodo().substring(4,6)+"/"+periodos.getPeriodo().substring(0,4);
		}
		
		try {
			List<SqlConsultaContratosConsumo> listaContratos = new ArrayList<SqlConsultaContratosConsumo>();
			SqlFilter sqlFilter = new ContratosConsumoSqlFilter(fechaInicio);
			listaContratos = (List<SqlConsultaContratosConsumo>) filterService.findBySqlFilter(sqlFilter);
			return listaContratos;
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al consultar contratos Consumo");
		}		
	}

	
	@Override
	public List<SqlConsultaContratosComercial> consultarContratosComercial() throws FinanMadridException, ValidationException {
		log.debug("Consultar Contratos Comercial...");
		
		try {
			List<SqlConsultaContratosComercial> listaContratos = new ArrayList<SqlConsultaContratosComercial>();
			List<SqlConsultaContratosComercial> listaContratosFisicas = new ArrayList<SqlConsultaContratosComercial>();
			List<SqlConsultaContratosComercial> listaContratosTotal = new ArrayList<SqlConsultaContratosComercial>();
			
			SqlFilter sqlFilter = new ContratosComercialSqlFilter();
			listaContratos = (List<SqlConsultaContratosComercial>) filterService.findBySqlFilter(sqlFilter);
			
			SqlFilter sqlFilterFis = new ContratosComercialFisicasSqlFilter();
			listaContratosFisicas = (List<SqlConsultaContratosComercial>) filterService.findBySqlFilter(sqlFilterFis);
			
			listaContratosTotal.addAll(listaContratos);
			listaContratosTotal.addAll(listaContratosFisicas);
			
			return listaContratosTotal;
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al consultar contratos Consumo");
		}	
	}
		
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
	
}
