package finanmadrid.dominio.catalogos.tarifas;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.constantes.AperturaConstantes.EstatusTarifa;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.model.nopersistente.solicitud.SqlPrecondicionesTarifa;
import finanmadrid.persistencia.filters.CriteriaFilter;
import finanmadrid.persistencia.filters.Filter.SortDirection;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.catalogos.tarifas.TarifasActivasSqlFilter;
import finanmadrid.persistencia.filters.catalogos.tarifas.TarifasCondicionesSqlFilter;
import finanmadrid.persistencia.filters.catalogos.tarifas.TarifasCotizacionSqlFilter;
import finanmadrid.persistencia.filters.catalogos.tarifas.TarifasCriteriaFilter;
import finanmadrid.persistencia.filters.catalogos.tarifas.TarifasUsoRamoSqlFilter;
import finanmadrid.persistencia.filters.solicitud.cotizacion.PrecondicionesTarifaSqlFilter;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.tarifas.CatTarifas;
import finanmadrid.persistencia.pojo.tarifas.SqlCondicionesTarifa;
import finanmadrid.persistencia.pojo.tarifas.SqlTarifas;
import finanmadrid.persistencia.pojo.tarifas.SqlTarifasRamoUso;
import finanmadrid.persistencia.pojo.tarifas.VwTarifas;
import finanmadrid.persistencia.servicios.FilterService;
/**
 * 
 * @author AMARROQUIN
 * @since 20170912
 */
@SuppressWarnings("unchecked")
public class ConsultasTarifasManejador extends SiafaManejador implements ConsultasTarifasService {
	private static final Log log = LogFactory.getLog(ConsultasTarifasManejador.class);	
	
	private FilterService filterService;
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.catalogos.tarifas.TarifasService#consultarRangoAntiguedad()
	 */
	@Override
	public List<ClaveDescripcion> consultarRangoAntiguedad(final Long modelo) throws FinanMadridException {
		log.debug("Construyendo lista de anios antiguedad...");
		try {
			Calendar cal = Calendar.getInstance();
			cal.add(Calendar.YEAR, -10);
			
			long anio = cal.get(Calendar.YEAR);
			int fin = 10;
			
			List<ClaveDescripcion> listaRet = new ArrayList<ClaveDescripcion>();		
			for (int i = fin; i >= 0; i--) {
				anio++;
				if (modelo <= anio) {
					listaRet.add(new ClaveDescripcion(anio, String.valueOf(anio)));
				}
			}
			return listaRet;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al construir lista de anios antiguedad");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.catalogos.TarifasService#consultarTarifas(java.lang.String, java.util.Date, java.util.Date, java.lang.Long, java.lang.Long, java.lang.Long, java.lang.Long)
	 */
	@Override
	public List<VwTarifas> consultarTarifas(String nombre, Date fechaFinVigencia, Date fechaInicioVigencia, Long idTipoAutoTarifa, Long idTipoPersonaTarifa, Long idVariante, Long antiguedad, Long idClienteEmpleado) throws FinanMadridException {
		log.debug("Consultando tarifas...");
		try {
			
			CriteriaFilter filter = new TarifasCriteriaFilter(null, idTipoAutoTarifa, idTipoPersonaTarifa, idVariante,antiguedad, nombre, fechaInicioVigencia, fechaFinVigencia, idClienteEmpleado);
			filter.setSort("fechaFinVigencia", SortDirection.DESCENDENTE);
			List<VwTarifas> tarifasList = (List<VwTarifas>) filterService.findByCriteriaFilter(filter);
			return tarifasList;
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al consultar tarifas");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.catalogos.tarifas.TarifasService#consultarActivas()
	 */
	@Override
	public List<SqlTarifas> consultarActivas() throws FinanMadridException {
		log.debug("Consultando tarifas activas...");
		try {
			
//			HqlFilter filter = new TarifasActivasHqlFilter();
//			List<SqlTarifas> tarifasList = (List<SqlTarifas>) filterService.findByHqlFilter(filter);
			SqlFilter filter = new TarifasActivasSqlFilter();
			List<SqlTarifas> tarifasList = (List<SqlTarifas>) filterService.findBySqlFilter(filter);
			
			return tarifasList;
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al consultar tarifas activas");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.catalogos.tarifas.TarifasService#consultarActivas()
	 */
	@Override
	public List<SqlTarifasRamoUso> consultarTarifaUsoRamo(Long cveTarifa) throws FinanMadridException {
		log.debug("Consultando tarifas uso ramo...");
		try {
			
			SqlFilter filter = new TarifasUsoRamoSqlFilter(cveTarifa);
			List<SqlTarifasRamoUso> tarifasList = (List<SqlTarifasRamoUso>) filterService.findBySqlFilter(filter);
			
			return tarifasList;
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al consultar tarifas activas");
		}
	}	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.catalogos.tarifas.TarifasService#consultarVencidas()
	 */
	@Override
	public List<CatTarifas> consultarVencidas() throws FinanMadridException {
		log.debug("Consultando tarifas activas...");
		try {
			List<CatTarifas> tarifasList = (List<CatTarifas>) findByProperties(CatTarifas.class, "fmatfTCatEstatusTarifa.idEstatus = ? and fechaFinVigencia < ?", EstatusTarifa.AUTORIZADA.getId(), new Date());
			return tarifasList;	
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al consultar tarifas activas");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.catalogos.tarifas.ConsultasTarifasService#consultarCondiciones(java.lang.Long, java.lang.Long)
	 */
	@Override
	public SqlCondicionesTarifa consultarCondiciones(final Long cveTarifa, final Long plazo) throws FinanMadridException {
		log.debug("Consultando condiciones...");
		try {
			
			SqlFilter filter = new TarifasCondicionesSqlFilter(cveTarifa, plazo);
			filter.setUniqueOperation(UniqueOperation.single());
			SqlCondicionesTarifa condicionesTarifa = (SqlCondicionesTarifa) filterService.getUniqueResultBySqlFilter(filter);

			return condicionesTarifa;	
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Consultar condiciones");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.catalogos.tarifas.ConsultasTarifasService#consultarCondiciones(java.lang.Long, java.lang.Long, java.lang.Long)
	 */
	@Override
	public SqlCondicionesTarifa consultarCondiciones(final Long cveTarifa, final Long plazoInicial, final Long plazoFinal) throws FinanMadridException {
		log.debug("Consultando condiciones...");
		try {
			
			SqlFilter filter = new TarifasCondicionesSqlFilter(cveTarifa, plazoInicial,plazoFinal);
			filter.setUniqueOperation(UniqueOperation.single());
			SqlCondicionesTarifa condicionesTarifa = (SqlCondicionesTarifa) filterService.getUniqueResultBySqlFilter(filter);

			return condicionesTarifa;	
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Consultar condiciones");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.catalogos.tarifas.ConsultasTarifasService#consultarCondiciones(java.lang.Long)
	 */
	@Override
	public List<SqlCondicionesTarifa> consultarCondiciones(final Long cveTarifa) throws FinanMadridException {
		log.debug("Consultando condiciones...");
		try {
			SqlFilter filter = new TarifasCondicionesSqlFilter(cveTarifa);
			List<SqlCondicionesTarifa> condicionesTarifaList = (List<SqlCondicionesTarifa>) filterService.findBySqlFilter(filter);
			return condicionesTarifaList;	
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Consultar condiciones");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.catalogos.tarifas.TarifasService#consultarTarifasCotizador(java.lang.Long, java.lang.Long)
	 */
	@Override
	public List<ClaveDescripcion> consultarTarifasCotizador(final Long idProsOper,final CatUsuarios... usuarios) throws FinanMadridException {
		log.debug("Consultando tarifas para cotizador...");
		try {
			
			SqlPrecondicionesTarifa tarifa = consultarPrecondicionesTarifa(idProsOper);
			
			return consultarTarifasCotizador(tarifa.getIdTipoAuto(), tarifa.getAntiguedad(), tarifa.getIdTipoPersona(),tarifa.getIdClienteEmpleado(), tarifa.getCveRamo(), tarifa.getCveUsoVehiculo(), usuarios);
		} catch (Exception e) {	
			throw new FinanMadridException(e, "error.general", "Al consultar tarifas para cotizar");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.catalogos.tarifas.ConsultasTarifasService#consultarTarifasCotizador(java.lang.Long, java.lang.Long, java.lang.Long, java.lang.Long[])
	 */
	@Override
	public List<ClaveDescripcion> consultarTarifasCotizador(final Long tipoAuto, final Long antiguedad, final Long tipoPersona, final CatUsuarios... usuarios) throws FinanMadridException {
		log.debug("Consultando tarifas para cotizador...");
		try {
			return consultarTarifasCotizador(tipoAuto, antiguedad, tipoPersona, null, usuarios);
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al consultar tarifas para cotizar");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.catalogos.tarifas.ConsultasTarifasService#consultarTarifasCotizador(java.lang.Long, java.lang.Long, java.lang.Long, java.lang.Long, java.lang.Long[])
	 */
	@Override
	public List<ClaveDescripcion> consultarTarifasCotizador(final Long tipoAuto, final Long antiguedad, final Long tipoPersona, final Long idEmpleado, final CatUsuarios... usuarios) throws FinanMadridException {
		log.debug("Consultando tarifas para cotizador...");
		try {
			Long[] idUsuarios = null;
			//Long idCveUsoVehiculo = cveUsoVehiculo;
			
			if (usuarios != null && usuarios.length > 0) {
				idUsuarios = new Long[usuarios.length]; 
				int i = 0;
				for (CatUsuarios catUsuarios : usuarios) {
					idUsuarios[i] = catUsuarios.getIdUsuario();
					i++;
				}
			}
			
			/*if(idCveUsoVehiculo.equals(1L)){
				idCveUsoVehiculo = 401L;
			}else if(idCveUsoVehiculo.equals(13L) || idCveUsoVehiculo.equals(81L)){
				idCveUsoVehiculo = 402L;
			}else if(idCveUsoVehiculo.equals(4L)){
				idCveUsoVehiculo = 403L;
			}*/
			
			SqlFilter sqlFilter = new TarifasCotizacionSqlFilter(tipoAuto, antiguedad, tipoPersona, idEmpleado, null, null, idUsuarios);
			//SqlFilter sqlFilter = new TarifasCotizacionSqlFilter(tipoAuto, antiguedad, tipoPersona, idEmpleado, cveRamo, idCveUsoVehiculo, idUsuarios);
			
			List<ClaveDescripcion> tarifasList = new ArrayList<ClaveDescripcion>();
			List<VwTarifas> catTarifasList = (List<VwTarifas>) filterService.findBySqlFilter(sqlFilter);
			for (VwTarifas taria : catTarifasList) {
				tarifasList.add(new ClaveDescripcion(taria.getCveTarifa(), taria.getNombre()));
			}
			
			return tarifasList;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al consultar tarifas para cotizar");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.catalogos.tarifas.ConsultasTarifasService#consultarTarifasCotizador(java.lang.Long, java.lang.Long, java.lang.Long, java.lang.Long, java.lang.Long[])
	 */
	@Override
	public List<ClaveDescripcion> consultarTarifasCotizador(final Long tipoAuto, final Long antiguedad, final Long tipoPersona, final Long idEmpleado, final Long cveRamo, final Long cveUsoVehiculo, final CatUsuarios... usuarios) throws FinanMadridException {
		log.debug("Consultando tarifas para cotizador...");
		try {
			Long[] idUsuarios = null;
			Long idCveUsoVehiculo = cveUsoVehiculo;
			
			if (usuarios != null && usuarios.length > 0) {
				idUsuarios = new Long[usuarios.length]; 
				int i = 0;
				for (CatUsuarios catUsuarios : usuarios) {
					idUsuarios[i] = catUsuarios.getIdUsuario();
					i++;
				}
			}
			
			if(idCveUsoVehiculo.equals(1L)){
				idCveUsoVehiculo = 401L;
			}else if(idCveUsoVehiculo.equals(13L) || idCveUsoVehiculo.equals(81L)){
				idCveUsoVehiculo = 402L;
			}else if(idCveUsoVehiculo.equals(4L)){
				idCveUsoVehiculo = 403L;
			}
			
			SqlFilter sqlFilter = new TarifasCotizacionSqlFilter(tipoAuto, antiguedad, tipoPersona, idEmpleado, cveRamo, idCveUsoVehiculo, idUsuarios);

			List<ClaveDescripcion> tarifasList = new ArrayList<ClaveDescripcion>();
			List<VwTarifas> catTarifasList = (List<VwTarifas>) filterService.findBySqlFilter(sqlFilter);
			for (VwTarifas taria : catTarifasList) {
				tarifasList.add(new ClaveDescripcion(taria.getCveTarifa(), taria.getNombre()));
			}
			
			return tarifasList;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al consultar tarifas para cotizar");
		}
	}
	
	@Override
	public List<ClaveDescripcion> consultarTarifasCotizador2(final Long tipoAuto, final Long antiguedad, final Long tipoPersona, final Long idEmpleado, final Long cveRamo, final Long cveUsoVehiculo, final CatUsuarios... usuarios) throws FinanMadridException {
		log.debug("Consultando tarifas para cotizador...");
		try {
			Long[] idUsuarios = null;
			Long idCveUsoVehiculo = cveUsoVehiculo;
			
			if (usuarios != null && usuarios.length > 0) {
				idUsuarios = new Long[usuarios.length]; 
				int i = 0;
				for (CatUsuarios catUsuarios : usuarios) {
					idUsuarios[i] = catUsuarios.getIdUsuario();
					i++;
				}
			}
			
			if(idCveUsoVehiculo.equals(1L)){
				idCveUsoVehiculo = 401L;
			}else if(idCveUsoVehiculo.equals(13L) || idCveUsoVehiculo.equals(81L)){
				idCveUsoVehiculo = 402L;
			}else if(idCveUsoVehiculo.equals(4L)){
				idCveUsoVehiculo = 403L;
			}
			
			SqlFilter sqlFilter = new TarifasCotizacionSqlFilter(tipoAuto, antiguedad, tipoPersona, idEmpleado, cveRamo, idCveUsoVehiculo, idUsuarios);

			List<ClaveDescripcion> tarifasList = new ArrayList<ClaveDescripcion>();
			List<VwTarifas> catTarifasList = (List<VwTarifas>) filterService.findBySqlFilter(sqlFilter);
			for (VwTarifas taria : catTarifasList) {
				tarifasList.add(new ClaveDescripcion(taria.getCveTarifa(), taria.getNombre()));
			}
			
			return tarifasList;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al consultar tarifas para cotizar");
		}
	}	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.catalogos.tarifas.ConsultasTarifasService#consultarPrecondicionesTarifa(java.lang.Long)
	 */
	@Override
	public SqlPrecondicionesTarifa consultarPrecondicionesTarifa(final Long idProsOper) throws FinanMadridException {
		log.debug("Consultando precondiciones de tarifas para cotizador...");
		try {
			SqlFilter sqlFilter = new PrecondicionesTarifaSqlFilter(idProsOper);
			sqlFilter.setUniqueOperation(UniqueOperation.single());
			return (SqlPrecondicionesTarifa) filterService.getUniqueResultBySqlFilter(sqlFilter);
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al consultar precondiciones de tarifas para cotizar");
		}
	}
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

}
