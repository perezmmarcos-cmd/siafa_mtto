package finanmadrid.dominio.catalogos;

import hildebrando.framework.util.FechaUtil;

import java.util.Date;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.constantes.AutorizacionesConstantes.TiposMonedaBuro;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.filters.Filter.SortDirection;
import finanmadrid.persistencia.filters.HqlFilter;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.catalogos.IndicadoresFinancierosHqlFilter;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.FmatfTIndicadoresFinanci;
import finanmadrid.persistencia.pojo.FmatfTMercadoCambiVal;
import finanmadrid.persistencia.pojo.SqlIndicadorFinancieroCotizacion;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * 
 * @author AMARROQUIN
 *
 */
@SuppressWarnings("unchecked")
public class IndicadoresFinancierosManejador extends SiafaManejador implements IndicadoresFinancierosService {
	private static Log log = LogFactory.getLog(IndicadoresFinancierosManejador.class);

	private FilterService filterService;
	
	
	public enum IndicadorFinanciero {
		DOLAR_EUA(2L,TiposMonedaBuro.US),UDI(3L,TiposMonedaBuro.UD);
		
		private final Long id;
		private final TiposMonedaBuro tiposMonedaBuro; 
		
		private IndicadorFinanciero(Long id, TiposMonedaBuro tiposMonedaBuro) {
			this.id = id;
			this.tiposMonedaBuro = tiposMonedaBuro;
		}

		public Long getId() {
			return id;
		}

		public TiposMonedaBuro getTiposMonedaBuro() {
			return tiposMonedaBuro;
		}
		
	}
	
	
	
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.catalogos.IndicadoresFinancierosService#guardarCotizacionInicador(java.lang.Long, java.lang.Double, java.util.Date, java.lang.Long)
	 */
	@Override
	public void guardarCotizacionInicador(Long idIndicador, Double valor, Date fechaCotizacion, Long idUsuario) throws FinanMadridException,ValidationException  {
		log.debug("Guardando el registro de cotzacion del dia del indicador financiero...");
		try {
			
			FmatfTIndicadoresFinanci indicador = (FmatfTIndicadoresFinanci) findById(idIndicador, FmatfTIndicadoresFinanci.class);
			if(indicador == null) {
				 throw new ValidationException("error.validacion","El Indicador Financiero "+idIndicador+" no ha sido registrado en el sistema");
			}
			
			if(valor == 0) {
				 throw new ValidationException("error.validacion","El VALOR del indicador Financiero debe ser diferente de cero");
			}
			
			if (FechaUtil.diferenciaDias2(new Date(), fechaCotizacion) < 0)  {
				throw new ValidationException("error.validacion","La fecha de cotizacion NO debe ser posterior al día de hoy");
			}
				
			FmatfTMercadoCambiVal cotizaIndicador = (FmatfTMercadoCambiVal) findUniqueByProperties(FmatfTMercadoCambiVal.class, "fmatfTIndicadoresFinanci.idIndicador = ? and fechaCotizacion = ?", idIndicador,fechaCotizacion);
			if (cotizaIndicador == null) {
				cotizaIndicador =  new FmatfTMercadoCambiVal(new CatUsuarios(idUsuario), indicador, valor, fechaCotizacion);
			} else {
				if (FechaUtil.diferenciaDias(new Date(), cotizaIndicador.getFechaCotizacion()) != 0) {
					throw new ValidationException("error.validacion","No se puede actualizar cotizaciones anteriores");
				}
				
				cotizaIndicador.setCatUsuarios(new CatUsuarios(idUsuario));
				cotizaIndicador.setValor(valor);
			}
				
			guardar(cotizaIndicador);
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general","Al actualizar valor de dolar EUA.");
		}
	}

	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.catalogos.IndicadoresFinancierosService#consultarMercadoFinanciero(java.lang.Long)
	 */
	@Override
	public List<SqlIndicadorFinancieroCotizacion> consultarMercadoFinanciero(Long idIndicador) throws FinanMadridException {
		try {
			HqlFilter hqlFilter = new IndicadoresFinancierosHqlFilter(idIndicador);
			hqlFilter.setSort("mvc.fechaCotizacion", SortDirection.DESCENDENTE);
			List<SqlIndicadorFinancieroCotizacion> cotzacionesList = (List<SqlIndicadorFinancieroCotizacion>) filterService.findByHqlFilter(hqlFilter);
			return cotzacionesList;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.catalogos.IndicadoresFinancierosService#consultarMercadoFinancieroHoy(java.lang.Long)
	 */
	@Override
	public SqlIndicadorFinancieroCotizacion consultarMercadoFinancieroHoy(Long idIndicador) throws FinanMadridException {
		try {
			HqlFilter hqlFilter = new IndicadoresFinancierosHqlFilter(idIndicador,new Date());
			hqlFilter.setSort("mvc.fechaCotizacion", SortDirection.DESCENDENTE);
			hqlFilter.setUniqueOperation(UniqueOperation.single());
			SqlIndicadorFinancieroCotizacion indicador = (SqlIndicadorFinancieroCotizacion) filterService.getUniqueResultByHqlFilter(hqlFilter);
			return indicador;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","");
		}
	}

	

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.catalogos.IndicadoresFinancierosService#consultarMercadoFinanciero(java.util.Date)
	 */
	@Override
	public List<SqlIndicadorFinancieroCotizacion> consultarMercadoFinanciero(Date fechaCotizacion) throws FinanMadridException {
		try {
			HqlFilter hqlFilter = new IndicadoresFinancierosHqlFilter(fechaCotizacion);
			hqlFilter.setSort("mvc.fechaCotizacion", SortDirection.DESCENDENTE);
			List<SqlIndicadorFinancieroCotizacion> cotzacionesList = (List<SqlIndicadorFinancieroCotizacion>) filterService.findByHqlFilter(hqlFilter);			
			return cotzacionesList;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.catalogos.IndicadoresFinancierosService#consultarMercadoFinanciero(java.lang.Long, java.util.Date)
	 */
	@Override
	public SqlIndicadorFinancieroCotizacion consultarMercadoFinanciero(Long idIndicador, Date fechaCotizacion) throws FinanMadridException {
		try {
			HqlFilter hqlFilter = new IndicadoresFinancierosHqlFilter(idIndicador, fechaCotizacion);
			hqlFilter.setSort("mvc.fechaCotizacion", SortDirection.DESCENDENTE);
			hqlFilter.setUniqueOperation(UniqueOperation.single());
			SqlIndicadorFinancieroCotizacion indicador = (SqlIndicadorFinancieroCotizacion) filterService.getUniqueResultByHqlFilter(hqlFilter);
			return indicador;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","");
		}
	}


	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

}
