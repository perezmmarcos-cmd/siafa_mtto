package finanmadrid.dominio.procesos.autorizaciones;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import finanmadrid.constantes.AutorizacionesConstantes;
import finanmadrid.constantes.AutorizacionesConstantes.TipoLlamadoAsignacion;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.operadores.ConteoDeSolicitudesAsignadasPorOperadorSqlFilter;
import finanmadrid.persistencia.filters.operadores.OperadoresSinSolicitudesAsignadasSqlFilter;
import finanmadrid.persistencia.filters.solicitud.SolicitudesAsignablesHqlFilter;
import finanmadrid.persistencia.pojo.AsignaSolPrescriptor;
import finanmadrid.persistencia.pojo.CatEstatusAsignacion;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.DatosPerNiveles;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * @version 2.0.0   
 * @author amarroqu
 */
@SuppressWarnings("unchecked")
public class AsignacionSolicitudesManejador extends SiafaManejador implements ProcesosService {

	private static final Logger log = LogManager.getLogger(AsignacionSolicitudesManejador.class);
	
	private static final Long ESTATUS_ACTIVO = 1L;
	private static final int ID_DATOS_PER_NIVEL = 0; //IdDatosPerNivel del Analista consultado
	private static final int SOLICITUDES_ASIGNADAS = 1; //Número de Solicitudes Asignadas
	private static final BigDecimal NUM_SOL_MIN_ASIGNADAS = new BigDecimal(1); //Numero de solicitudes minimas asignadas
	
	private FilterService filterService;

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.procesos.autorizaciones.ProcesosService#asignacionDeSolicitudesProcess()
	 */
	@Override
	public void asignacionDeSolicitudesProcess() throws FinanMadridException{
		log.debug("Ejecutando la asignación automatica de solicitudes ingresadas...");
		try {
			
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.SWITCH_ASIGNACION_CRON);
			if("ACTIVO".equals(catParametros.getValor())) {
				
				CatParametros catParametrosCron = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.ASIGNACION_ESTATUS_BUSQUEDA_CRON);
				String cadenaEstatusBusqueda = catParametrosCron.getValor();
				
				SolicitudesAsignablesHqlFilter hqlfilter = new SolicitudesAsignablesHqlFilter(cadenaEstatusBusqueda);	
				List<Object[]> solicitudesAsignablesList = (List<Object[]>) filterService.findByHqlFilter(hqlfilter,0,0);
				
				for (Object[] object : solicitudesAsignablesList) {
					Long idDatosPerNivel = null;
					Long idProsOper = (Long) object[0];
					Long idNivel1 = (Long) object[1];
					
					if (!AutorizacionesConstantes.OFICINA_CENTRAL.equals(idNivel1)){
						idDatosPerNivel = getAnalista(idNivel1,TipoLlamadoAsignacion.CRON_AUTORIZACIONES.getClave());				
					}
					if (idDatosPerNivel == null){
						idDatosPerNivel = getAnalista(AutorizacionesConstantes.OFICINA_CENTRAL,TipoLlamadoAsignacion.CRON_AUTORIZACIONES.getClave());
					}
					if (idDatosPerNivel != null){
						crearCatEstatusAsignacion(idDatosPerNivel, idProsOper, ESTATUS_ACTIVO);
					}
				}				
			}
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Error en asignación automatica de solicitudes");
		}

	}

	
	@Override
	public void guardarAsignacionDeSolicitudesProcessDetalle(Long idProsOper) throws FinanMadridException{
		log.debug("Ejecutando la asignación individual por numero de solicitud ...");
		try {
			
			CatParametros catParametrosDetalle = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.ASIGNACION_ESTATUS_BUSQUEDA_DETALLE);
			String cadenaEstatusBusqueda = catParametrosDetalle.getValor();
			
			SolicitudesAsignablesHqlFilter hqlfilter = new SolicitudesAsignablesHqlFilter(cadenaEstatusBusqueda);	
			List<Object[]> solicitudesAsignablesList = (List<Object[]>) filterService.findByHqlFilter(hqlfilter,0,0);
			
			if(!solicitudesAsignablesList.isEmpty()) {
				for (Object[] object : solicitudesAsignablesList) {
					
					Long idDatosPerNivel = null;
					Long idProsOperBase = (Long) object[0];
					Long idNivel1 = (Long) object[1];
					
					if(idProsOper.equals(idProsOperBase)) {
						if (!AutorizacionesConstantes.OFICINA_CENTRAL.equals(idNivel1)){
							idDatosPerNivel = getAnalista(idNivel1,TipoLlamadoAsignacion.DETALLE_AUTORIZACIONES.getClave());				
						}
						if (idDatosPerNivel == null){
							idDatosPerNivel = getAnalista(AutorizacionesConstantes.OFICINA_CENTRAL,TipoLlamadoAsignacion.DETALLE_AUTORIZACIONES.getClave());
						}
						if (idDatosPerNivel != null){
							guardarCatEstatusAsignacion(idDatosPerNivel, idProsOper, ESTATUS_ACTIVO);
						}						
					}
				}				
			}
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Error en asignación automatica de solicitudes");
		}

	}
	/**
	 * 
	 * @param idNivel1
	 * @return
	 * @throws FinanMadridException
	 */
	private Long getAnalista(Long idNivel1,Long tipoLlamada) throws FinanMadridException {
		
		CatParametros catParametrosCron = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.ASIGNACION_ESTATUS_ANALISTA_CRON);
		CatParametros catParametrosDetalle = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.ASIGNACION_ESTATUS_ANALISTA_DETALLE);

		String cadenaEstatusBusqueda = "";
		
		if(TipoLlamadoAsignacion.CRON_AUTORIZACIONES.getClave().equals(tipoLlamada)) {
			cadenaEstatusBusqueda = catParametrosCron.getValor();
		}else if(TipoLlamadoAsignacion.DETALLE_AUTORIZACIONES.getClave().equals(tipoLlamada)){
			cadenaEstatusBusqueda = catParametrosDetalle.getValor();
		}
		
		Long idDatosPerNivel = null;
		List<BigDecimal> analistasSinSolicitudesList = (List<BigDecimal>) filterService.findBySqlFilter(new OperadoresSinSolicitudesAsignadasSqlFilter(idNivel1,cadenaEstatusBusqueda));
		if (!analistasSinSolicitudesList.isEmpty()){
			idDatosPerNivel = analistasSinSolicitudesList.get(0).longValue();
		} else{
			List<Object[]> prescriptoresConSolicitud = (List<Object[]>) filterService.findBySqlFilter(new ConteoDeSolicitudesAsignadasPorOperadorSqlFilter(idNivel1,cadenaEstatusBusqueda));
			if (!prescriptoresConSolicitud.isEmpty()){
				idDatosPerNivel = getAnalistaMin(prescriptoresConSolicitud);
			}
		}
		return idDatosPerNivel;
	}
	
	/**
	 * Regresa una nueva instancia de AsignaSolPrescriptor
	 * 
	 * @param idDatosPerNivel
	 * @param idProsOper
	 * @param estatusUsuario
	 * @return
	 */
	private AsignaSolPrescriptor guardarCatEstatusAsignacion(final Long idDatosPerNivel, final Long idProsOper, final Long  estatusUsuario) throws FinanMadridException{
		
		AsignaSolPrescriptor asignaSolPrescriptorBusqueda =(AsignaSolPrescriptor)findUniqueByProperties(AsignaSolPrescriptor.class, "prospectoOperaciones.idProsOper = ?", idProsOper);
		if(asignaSolPrescriptorBusqueda == null) {
			AsignaSolPrescriptor asignaSolPrescriptor = new AsignaSolPrescriptor();	
			CatEstatusAsignacion catEstatusAsignacion = new CatEstatusAsignacion();
			catEstatusAsignacion.setIdEstatusAsignacion(estatusUsuario);
			asignaSolPrescriptor.setCatEstatusAsignacion(catEstatusAsignacion);
			asignaSolPrescriptor.setFechaAsignacion(new Date());
			DatosPerNiveles datosPerNiveles= new DatosPerNiveles();
			datosPerNiveles.setIdDatosPerNivel(idDatosPerNivel);
			asignaSolPrescriptor.setDatosPerNiveles(datosPerNiveles);
			ProspectoOperaciones prospectoOperaciones = new ProspectoOperaciones();
			prospectoOperaciones.setIdProsOper(idProsOper);
			asignaSolPrescriptor.setProspectoOperaciones(prospectoOperaciones);
			asignaSolPrescriptor.setIdAsignaSolPres(getMaxID(AsignaSolPrescriptor.class, "idAsignaSolPres"));
			guardar(asignaSolPrescriptor);
			log.info("El sistema asigno la solicitud "+asignaSolPrescriptor.getProspectoOperaciones().getIdProsOper()+" al analista con id en la estructura de ventas "+asignaSolPrescriptor.getDatosPerNiveles().getIdDatosPerNivel());
			return asignaSolPrescriptor;			
		}else {
			return null;
		}
	}
	
	/**
	 * 
	 * @param idDatosPerNivel
	 * @param idProsOper
	 * @param estatusUsuario
	 * @return
	 * @throws FinanMadridException
	 */
	private AsignaSolPrescriptor crearCatEstatusAsignacion(final Long idDatosPerNivel, final Long idProsOper, final Long  estatusUsuario) throws FinanMadridException{
		AsignaSolPrescriptor asignaSolPrescriptor = new AsignaSolPrescriptor();	
		CatEstatusAsignacion catEstatusAsignacion = new CatEstatusAsignacion();
		catEstatusAsignacion.setIdEstatusAsignacion(estatusUsuario);
		asignaSolPrescriptor.setCatEstatusAsignacion(catEstatusAsignacion);
		asignaSolPrescriptor.setFechaAsignacion(new Date());
		DatosPerNiveles datosPerNiveles= new DatosPerNiveles();
		datosPerNiveles.setIdDatosPerNivel(idDatosPerNivel);
		asignaSolPrescriptor.setDatosPerNiveles(datosPerNiveles);
		ProspectoOperaciones prospectoOperaciones = new ProspectoOperaciones();
		prospectoOperaciones.setIdProsOper(idProsOper);
		asignaSolPrescriptor.setProspectoOperaciones(prospectoOperaciones);
		asignaSolPrescriptor.setIdAsignaSolPres(getMaxID(AsignaSolPrescriptor.class, "idAsignaSolPres"));
		guardar(asignaSolPrescriptor);
		log.info("El sistema asigno la solicitud "+asignaSolPrescriptor.getProspectoOperaciones().getIdProsOper()+" al analista con id en la estructura de ventas "+asignaSolPrescriptor.getDatosPerNiveles().getIdDatosPerNivel());
		return asignaSolPrescriptor;
	}

	
	/**
	 * Regresa el idDatosPerNivel del Analista con menor número de solicitudes asignadas 
	 * 
	 * @param prescriptoresConSolicitud
	 * @return
	 */
	private Long getAnalistaMin(List<Object[]> prescriptoresConSolicitud) {
		
		BigDecimal analistaMenor = (BigDecimal)prescriptoresConSolicitud.get(0)[ID_DATOS_PER_NIVEL];
		BigDecimal analistaMenorCount =(BigDecimal) prescriptoresConSolicitud.get(0)[SOLICITUDES_ASIGNADAS];
		if (!NUM_SOL_MIN_ASIGNADAS.equals(analistaMenorCount)){
			prescriptoresConSolicitud.remove(0);
			for (Object[] analistasArray : prescriptoresConSolicitud) {			
				if (analistaMenorCount.compareTo((BigDecimal)analistasArray[SOLICITUDES_ASIGNADAS]) > 0 ) {
					analistaMenor =  (BigDecimal) analistasArray[ID_DATOS_PER_NIVEL];
					analistaMenorCount = (BigDecimal)analistasArray[SOLICITUDES_ASIGNADAS];
				}
			}
		}
		return analistaMenor.longValue();
	}
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
	
}