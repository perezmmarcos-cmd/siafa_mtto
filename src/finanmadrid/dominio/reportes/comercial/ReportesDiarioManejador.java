package finanmadrid.dominio.reportes.comercial;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.archivos.ArchivoConstantes.Archivos;
import finanmadrid.dominio.archivos.ArchivoConstantes.ArchivosExcelHoja;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.reportes.ReporteAsistenciaFunerariaSqlFilter;
import finanmadrid.persistencia.filters.reportes.ReporteCarCoverSqlFilter;
import finanmadrid.persistencia.filters.reportes.ReporteCeroDedSqlFilter;
import finanmadrid.persistencia.filters.reportes.ReporteKeySqlFilter;
import finanmadrid.persistencia.filters.reportes.ReporteLlantasRinSqlFilter;
import finanmadrid.persistencia.filters.reportes.ReporteServicioAsistenciaSqlFilter;
import finanmadrid.persistencia.filters.reportes.ReporteServicioGarantiaSqlFilter;
import finanmadrid.persistencia.filters.reportes.SeguimientoComercialDiarioContratosPagadosSqlFilter;
import finanmadrid.persistencia.filters.reportes.SeguimientoComercialDiarioCuadroAnualSqlFilter;
import finanmadrid.persistencia.filters.reportes.SeguimientoComercialDiarioCuadroColoAcumSqlFilter;
import finanmadrid.persistencia.filters.reportes.SeguimientoComercialDiarioCuadroColocacionSqlFilter;
import finanmadrid.persistencia.filters.reportes.SeguimientoComercialDiarioCuadroDiarioMontoPagadoSqlFilter;
import finanmadrid.persistencia.filters.reportes.SeguimientoComercialDiarioCuadroDiarioSqlFilter;
import finanmadrid.persistencia.filters.reportes.SeguimientoComercialDiarioCuadroPlazoSqlFilter;
import finanmadrid.persistencia.filters.reportes.SeguimientoComercialDiarioCuadroProductoSqlFilter;
import finanmadrid.persistencia.filters.reportes.SeguimientoComercialDiarioCuadroTasaSqlFilter;
import finanmadrid.persistencia.filters.reportes.SeguimientoComercialDiarioDetalleMarcaSqlFilter;
import finanmadrid.persistencia.filters.reportes.SeguimientoComercialDiarioDetalleSegurosSqlFilter;
import finanmadrid.persistencia.filters.reportes.SeguimientoComercialDiarioMarcaResumenSqlFilter;
import finanmadrid.persistencia.filters.reportes.SeguimientoComercialDiarioSegurosFormaDePagoSqlFilter;
import finanmadrid.persistencia.filters.reportes.SeguimientoComercialDiarioSegurosMensualSqlFilter;
import finanmadrid.persistencia.filters.reportes.SeguimientoComercialDiarioSegurosOficinaSqlFilter;
import finanmadrid.persistencia.filters.reportes.SeguimientoComercialDiarioSegurosOrigenSqlFilter;
import finanmadrid.persistencia.filters.reportes.SeguimientoComercialDiarioSolicitudesSqlFilter;
import finanmadrid.persistencia.pojo.reportes.ReporteAsistenciaFuneraria;
import finanmadrid.persistencia.pojo.reportes.ReporteCarCover;
import finanmadrid.persistencia.pojo.reportes.ReporteCeroDed;
import finanmadrid.persistencia.pojo.reportes.ReporteKey;
import finanmadrid.persistencia.pojo.reportes.ReporteLlantasRin;
import finanmadrid.persistencia.pojo.reportes.ReporteServicioAsistencia;
import finanmadrid.persistencia.pojo.reportes.ReporteServicioAsistenciaEstetica;
import finanmadrid.persistencia.pojo.reportes.SeguimientoComercialDiarioContratosPagados;
import finanmadrid.persistencia.pojo.reportes.SeguimientoComercialDiarioCuadroAnual;
import finanmadrid.persistencia.pojo.reportes.SeguimientoComercialDiarioCuadroColoAcum;
import finanmadrid.persistencia.pojo.reportes.SeguimientoComercialDiarioCuadroColocacion;
import finanmadrid.persistencia.pojo.reportes.SeguimientoComercialDiarioCuadroDiario;
import finanmadrid.persistencia.pojo.reportes.SeguimientoComercialDiarioCuadroDiarioMontoPagado;
import finanmadrid.persistencia.pojo.reportes.SeguimientoComercialDiarioCuadroPlazo;
import finanmadrid.persistencia.pojo.reportes.SeguimientoComercialDiarioCuadroProducto;
import finanmadrid.persistencia.pojo.reportes.SeguimientoComercialDiarioCuadroTasa;
import finanmadrid.persistencia.pojo.reportes.SeguimientoComercialDiarioDetalleMarca;
import finanmadrid.persistencia.pojo.reportes.SeguimientoComercialDiarioDetalleSeguros;
import finanmadrid.persistencia.pojo.reportes.SeguimientoComercialDiarioMarcaResumen;
import finanmadrid.persistencia.pojo.reportes.SeguimientoComercialDiarioSegurosFormaDePago;
import finanmadrid.persistencia.pojo.reportes.SeguimientoComercialDiarioSegurosMensual;
import finanmadrid.persistencia.pojo.reportes.SeguimientoComercialDiarioSegurosOficina;
import finanmadrid.persistencia.pojo.reportes.SeguimientoComercialDiarioSegurosOrigen;
import finanmadrid.persistencia.pojo.reportes.SeguimientoComercialDiarioSolicitudes;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * @author MCHAVEZ
 *
 */
@SuppressWarnings("unchecked")
public class ReportesDiarioManejador extends SiafaManejador implements ReportesDiarioService {
	private static Log log = LogFactory.getLog(ReportesDiarioManejador.class);
	
	private FilterService filterService;

	@Override
	public List<SeguimientoComercialDiarioSolicitudes>  consultarSolicitudes(ArchivosExcelHoja hoja, final Date fechaInicio) throws FinanMadridException {
		log.debug("Consultando Seguimiento Comercial Diario "+hoja.name()+"...");
		try {
			List<SeguimientoComercialDiarioSolicitudes> lista = (List<SeguimientoComercialDiarioSolicitudes>) filterService.findBySqlFilter(new SeguimientoComercialDiarioSolicitudesSqlFilter(hoja, fechaInicio));
			return lista;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Al generar reporte "+hoja.name());
		}
	}

	@Override
	public List<SeguimientoComercialDiarioContratosPagados>  consultarContratosPagados(ArchivosExcelHoja hoja, final Date fechaInicio) throws FinanMadridException {
		log.debug("Consultando Seguimiento Comercial Diario "+hoja.name()+"...");
		try {
			List<SeguimientoComercialDiarioContratosPagados> lista = (List<SeguimientoComercialDiarioContratosPagados>) filterService.findBySqlFilter(new SeguimientoComercialDiarioContratosPagadosSqlFilter(hoja, fechaInicio));
			return lista;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Al generar reporte "+hoja.name());
		}
	}
	
	@Override
	public List<SeguimientoComercialDiarioCuadroDiario>  consultarCuadroDiario(ArchivosExcelHoja hoja, final Date fechaInicio) throws FinanMadridException {
		log.debug("Consultando Seguimiento Comercial Diario "+hoja.name()+"...");
		try {
			List<SeguimientoComercialDiarioCuadroDiario> lista = (List<SeguimientoComercialDiarioCuadroDiario>) filterService.findBySqlFilter(new SeguimientoComercialDiarioCuadroDiarioSqlFilter(hoja, fechaInicio));
			List<SeguimientoComercialDiarioCuadroDiarioMontoPagado> listaMonto = (List<SeguimientoComercialDiarioCuadroDiarioMontoPagado>) filterService.findBySqlFilter(new SeguimientoComercialDiarioCuadroDiarioMontoPagadoSqlFilter(hoja, fechaInicio));
			for (SeguimientoComercialDiarioCuadroDiario cuadroDiario : lista) {
				for (SeguimientoComercialDiarioCuadroDiarioMontoPagado cuadroDiarioMontoPagado : listaMonto) {
					if(cuadroDiario.getOficina().equals(cuadroDiarioMontoPagado.getOficina())){
						cuadroDiario.setMontoPagadoMensual(cuadroDiarioMontoPagado.getMontoPagadoMensual());
						//System.out.println("Monto Pagado: "+cuadroDiario.getMontoPagadoMensual());
					}
				}
			}
			return lista;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Al generar reporte "+hoja.name());
		}
	}
	
	@Override
	public List<SeguimientoComercialDiarioCuadroColocacion>  consultarCuadroColocacion(ArchivosExcelHoja hoja, final Date fechaInicio) throws FinanMadridException {
		log.debug("Consultando Seguimiento Comercial Diario "+hoja.name()+"...");
		try {
			List<SeguimientoComercialDiarioCuadroColocacion> lista = (List<SeguimientoComercialDiarioCuadroColocacion>) filterService.findBySqlFilter(new SeguimientoComercialDiarioCuadroColocacionSqlFilter(hoja, fechaInicio));
			return lista;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Al generar reporte "+hoja.name());
		}
	}
	
	@Override
	public List<SeguimientoComercialDiarioCuadroColoAcum>  consultarCuadroColoAcum(ArchivosExcelHoja hoja, final Date fechaInicio) throws FinanMadridException {
		log.debug("Consultando Seguimiento Comercial Diario "+hoja.name()+"...");
		try {
			List<SeguimientoComercialDiarioCuadroColoAcum> lista = (List<SeguimientoComercialDiarioCuadroColoAcum>) filterService.findBySqlFilter(new SeguimientoComercialDiarioCuadroColoAcumSqlFilter(hoja, fechaInicio));
			return lista;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Al generar reporte "+hoja.name());
		}
	}
	
	@Override
	public List<SeguimientoComercialDiarioCuadroPlazo>  consultarCuadroPlazo(ArchivosExcelHoja hoja, final Date fechaInicio) throws FinanMadridException {
		log.debug("Consultando Seguimiento Comercial Diario "+hoja.name()+"...");
		try {
			List<SeguimientoComercialDiarioCuadroPlazo> lista = (List<SeguimientoComercialDiarioCuadroPlazo>) filterService.findBySqlFilter(new SeguimientoComercialDiarioCuadroPlazoSqlFilter(hoja, fechaInicio));
			return lista;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Al generar reporte "+hoja.name());
		}
	}
	
	@Override
	public List<SeguimientoComercialDiarioCuadroTasa>  consultarCuadroTasa(ArchivosExcelHoja hoja, final Date fechaInicio) throws FinanMadridException {
		log.debug("Consultando Seguimiento Comercial Diario "+hoja.name()+"...");
		try {
			List<SeguimientoComercialDiarioCuadroTasa> lista = (List<SeguimientoComercialDiarioCuadroTasa>) filterService.findBySqlFilter(new SeguimientoComercialDiarioCuadroTasaSqlFilter(hoja, fechaInicio));
			return lista;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Al generar reporte "+hoja.name());
		}
	}
	
	@Override
	public List<SeguimientoComercialDiarioCuadroProducto>  consultarCuadroProducto(ArchivosExcelHoja hoja, final Date fechaInicio) throws FinanMadridException {
		log.debug("Consultando Seguimiento Comercial Diario "+hoja.name()+"...");
		try {
			List<SeguimientoComercialDiarioCuadroProducto> lista = (List<SeguimientoComercialDiarioCuadroProducto>) filterService.findBySqlFilter(new SeguimientoComercialDiarioCuadroProductoSqlFilter(hoja, fechaInicio));
			return lista;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Al generar reporte "+hoja.name());
		}
	}
	
	@Override
	public List<SeguimientoComercialDiarioCuadroAnual>  consultarCuadroAnual(ArchivosExcelHoja hoja, final Date fechaInicio) throws FinanMadridException {
		log.debug("Consultando Seguimiento Comercial Diario "+hoja.name()+"...");
		try {
			List<SeguimientoComercialDiarioCuadroAnual> lista = (List<SeguimientoComercialDiarioCuadroAnual>) filterService.findBySqlFilter(new SeguimientoComercialDiarioCuadroAnualSqlFilter(hoja, fechaInicio));
			return lista;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Al generar reporte "+hoja.name());
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.reportes.ReporteMultivaService#constularMultivaPagos(finanmadrid.dominio.archivos.ArchivoConstantes.ArchivosExcelHoja, java.lang.Long, java.util.Date, java.util.Date)
	 */
	
	@Override
	public List<SeguimientoComercialDiarioDetalleMarca>  consultarDetalleMarca(ArchivosExcelHoja hoja, final Date fechaInicio) throws FinanMadridException {
		log.debug("Consultando Seguimiento Comercial Diario "+hoja.name()+"...");
		try {
			List<SeguimientoComercialDiarioDetalleMarca> lista = (List<SeguimientoComercialDiarioDetalleMarca>) filterService.findBySqlFilter(new SeguimientoComercialDiarioDetalleMarcaSqlFilter(hoja, fechaInicio));
			return lista;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Al generar reporte "+hoja.name());
		}
	}	
	
	@Override
	public List<SeguimientoComercialDiarioMarcaResumen>  consultarMarcaResumen(ArchivosExcelHoja hoja, final Date fechaInicio) throws FinanMadridException {
		log.debug("Consultando Seguimiento Comercial Diario "+hoja.name()+"...");
		try {
			List<SeguimientoComercialDiarioMarcaResumen> lista = (List<SeguimientoComercialDiarioMarcaResumen>) filterService.findBySqlFilter(new SeguimientoComercialDiarioMarcaResumenSqlFilter(hoja, fechaInicio));
			return lista;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Al generar reporte "+hoja.name());
		}
	}
	
	@Override
	public List<SeguimientoComercialDiarioDetalleSeguros> consultarDetalleSeguros(ArchivosExcelHoja hoja, Date fechaInicio) throws FinanMadridException {
		log.debug("Consultando Seguimiento Comercial Diario "+hoja.name()+"...");
		try {
			List<SeguimientoComercialDiarioDetalleSeguros> lista = (List<SeguimientoComercialDiarioDetalleSeguros>) filterService.findBySqlFilter(new SeguimientoComercialDiarioDetalleSegurosSqlFilter(hoja, fechaInicio));
			return lista;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Al generar reporte "+hoja.name());
		}
	}

	@Override
	public List<SeguimientoComercialDiarioSegurosFormaDePago> consultarSegurosFormaDePago(ArchivosExcelHoja hoja, Date fechaInicio) throws FinanMadridException {
		log.debug("Consultando Seguimiento Comercial Diario "+hoja.name()+"...");
		try {
			List<SeguimientoComercialDiarioSegurosFormaDePago> lista = (List<SeguimientoComercialDiarioSegurosFormaDePago>) filterService.findBySqlFilter(new SeguimientoComercialDiarioSegurosFormaDePagoSqlFilter(hoja, fechaInicio));
			return lista;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Al generar reporte "+hoja.name());
		}
	}

	@Override
	public List<SeguimientoComercialDiarioSegurosMensual> consultarSegurosMensual(ArchivosExcelHoja hoja, Date fechaInicio) throws FinanMadridException {
		log.debug("Consultando Seguimiento Comercial Diario "+hoja.name()+"...");
		try {
			List<SeguimientoComercialDiarioSegurosMensual> lista = (List<SeguimientoComercialDiarioSegurosMensual>) filterService.findBySqlFilter(new SeguimientoComercialDiarioSegurosMensualSqlFilter(hoja, fechaInicio));
			return lista;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Al generar reporte "+hoja.name());
		}
	}

	@Override
	public List<SeguimientoComercialDiarioSegurosOficina> consultarSegurosOficina(ArchivosExcelHoja hoja, Date fechaInicio) throws FinanMadridException {
		log.debug("Consultando Seguimiento Comercial Diario "+hoja.name()+"...");
		try {
			List<SeguimientoComercialDiarioSegurosOficina> lista = (List<SeguimientoComercialDiarioSegurosOficina>) filterService.findBySqlFilter(new SeguimientoComercialDiarioSegurosOficinaSqlFilter(hoja, fechaInicio));
			return lista;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Al generar reporte "+hoja.name());
		}
	}

	@Override
	public List<SeguimientoComercialDiarioSegurosOrigen> consultarSegurosOrigen(ArchivosExcelHoja hoja, Date fechaInicio) throws FinanMadridException {
		log.debug("Consultando Seguimiento Comercial Diario "+hoja.name()+"...");
		try {
			List<SeguimientoComercialDiarioSegurosOrigen> lista = (List<SeguimientoComercialDiarioSegurosOrigen>) filterService.findBySqlFilter(new SeguimientoComercialDiarioSegurosOrigenSqlFilter(hoja, fechaInicio));
			return lista;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Al generar reporte "+hoja.name());
		}
	}


	private List<ReporteServicioAsistencia> consultarServicioAsistencia(ArchivosExcelHoja hoja, Date fechaInicio) throws FinanMadridException {
		log.debug("Consultando Seguimiento Comercial Diario "+hoja.name()+"...");
		try {
			List<ReporteServicioAsistencia> lista = (List<ReporteServicioAsistencia>) filterService.findBySqlFilter(new ReporteServicioAsistenciaSqlFilter(fechaInicio));
			return lista;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Al generar reporte "+hoja.name());
		}
	}	
	
	private List<ReporteServicioAsistenciaEstetica> consultarServicioEstetica(ArchivosExcelHoja hoja, Date fechaInicio) throws FinanMadridException {
		log.debug("Consultando Seguimiento Comercial Diario "+hoja.name()+"...");
		try {
			List<ReporteServicioAsistenciaEstetica> lista = (List<ReporteServicioAsistenciaEstetica>) filterService.findBySqlFilter(new ReporteServicioGarantiaSqlFilter(hoja,fechaInicio));
			return lista;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Al generar reporte "+hoja.name());
		}
	}
	
	private List<ReporteKey> consultarKey(ArchivosExcelHoja hoja, Date fechaInicio) throws FinanMadridException {
		log.debug("Consultando Seguimiento Comercial Diario "+hoja.name()+"...");
		try {
			List<ReporteKey> lista = (List<ReporteKey>) filterService.findBySqlFilter(new ReporteKeySqlFilter(hoja,fechaInicio));
			return lista;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Al generar reporte "+hoja.name());
		}
	}
	private List<ReporteCeroDed> consultarCeroDed(ArchivosExcelHoja hoja, Date fechaInicio) throws FinanMadridException {
		log.debug("Consultando Seguimiento Comercial Diario "+hoja.name()+"...");
		try {
			List<ReporteCeroDed> lista = (List<ReporteCeroDed>) filterService.findBySqlFilter(new ReporteCeroDedSqlFilter(hoja,fechaInicio));
			return lista;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Al generar reporte "+hoja.name());
		}
	}
	private List<ReporteLlantasRin> consultarLlantasRin(ArchivosExcelHoja hoja, Date fechaInicio) throws FinanMadridException {
		log.debug("Consultando Seguimiento Comercial Diario "+hoja.name()+"...");
		try {
			List<ReporteLlantasRin> lista = (List<ReporteLlantasRin>) filterService.findBySqlFilter(new ReporteLlantasRinSqlFilter(hoja,fechaInicio));
			return lista;
			//return null;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Al generar reporte "+hoja.name());
		}
	}	
	
	private List<ReporteAsistenciaFuneraria> consultarAsistenciaFuneraria(ArchivosExcelHoja hoja, Date fechaInicio) throws FinanMadridException {
		log.debug("Consultando Seguimiento Comercial Diario "+hoja.name()+"...");
		try {
			List<ReporteAsistenciaFuneraria> lista = (List<ReporteAsistenciaFuneraria>) filterService.findBySqlFilter(new ReporteAsistenciaFunerariaSqlFilter(hoja,fechaInicio));
			return lista;
			//return null;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Al generar reporte "+hoja.name());
		}
	}	
	
	private List<ReporteCarCover> consultarCarCover(ArchivosExcelHoja hoja, Date fechaInicio) throws FinanMadridException {
		log.debug("Consultando Seguimiento Comercial Diario "+hoja.name()+"...");
		try {
			List<ReporteCarCover> lista = (List<ReporteCarCover>) filterService.findBySqlFilter(new ReporteCarCoverSqlFilter(hoja,fechaInicio));
			return lista;
			//return null;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Al generar reporte "+hoja.name());
		}
	}		
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.reportes.ReporteMultivaService#constularMultivaPagos(finanmadrid.dominio.archivos.ArchivoConstantes.ArchivosExcelHoja[], java.lang.Long, java.util.Date, java.util.Date)
	 */
	@Override
	public Map<String,List<?>> consultarReportesDiario(final Date fechaInicio) throws FinanMadridException {
		try {
			Map<String,List<?>> contenidoMap = new HashMap<String, List<?>>();
			
			ArchivosExcelHoja[] reportesArray = ArchivosExcelHoja.getByArchivo(Archivos.SEGUIMIENTO_COMERCIAL_DIARIO);
			
			for (ArchivosExcelHoja hoja: reportesArray) {
				
				if(hoja.getTitulo().equals(SiafaConstantes.SCD_8)){
					List<SeguimientoComercialDiarioSolicitudes> contenidoList = consultarSolicitudes(hoja, fechaInicio);
					if (contenidoList != null){
						contenidoMap.put(hoja.getTitulo(), contenidoList);
					}
				}else if (hoja.getTitulo().equals(SiafaConstantes.SCD_9)){
					List<SeguimientoComercialDiarioContratosPagados> contenidoList = consultarContratosPagados(hoja, fechaInicio);
					if (contenidoList != null){
						contenidoMap.put(hoja.getTitulo(), contenidoList);
					}
				}else if(hoja.getTitulo().equals(SiafaConstantes.SCD_10)){
					List<SeguimientoComercialDiarioCuadroDiario> contenidoList = consultarCuadroDiario(hoja, fechaInicio);
					if (contenidoList != null){
						contenidoMap.put(hoja.getTitulo(), contenidoList);
					}
				}else if (hoja.getTitulo().equals(SiafaConstantes.SCD_11)){
					List<SeguimientoComercialDiarioCuadroColocacion> contenidoList = consultarCuadroColocacion(hoja, fechaInicio);
					if (contenidoList != null){
						contenidoMap.put(hoja.getTitulo(), contenidoList);
					}
				}else if (hoja.getTitulo().equals(SiafaConstantes.SCD_12)){
					List<SeguimientoComercialDiarioCuadroColoAcum> contenidoList = consultarCuadroColoAcum(hoja, fechaInicio);
					if (contenidoList != null){
						contenidoMap.put(hoja.getTitulo(), contenidoList);
					}
				}else if (hoja.getTitulo().equals(SiafaConstantes.SCD_13)){
					List<SeguimientoComercialDiarioCuadroPlazo> contenidoList = consultarCuadroPlazo(hoja, fechaInicio);
					if (contenidoList != null){
						contenidoMap.put(hoja.getTitulo(), contenidoList);
					}
				}else if (hoja.getTitulo().equals(SiafaConstantes.SCD_14)){
					List<SeguimientoComercialDiarioCuadroTasa> contenidoList = consultarCuadroTasa(hoja, fechaInicio);
					if (contenidoList != null){
						contenidoMap.put(hoja.getTitulo(), contenidoList);
					}
				}else if (hoja.getTitulo().equals(SiafaConstantes.SCD_15)){
					List<SeguimientoComercialDiarioCuadroProducto> contenidoList = consultarCuadroProducto(hoja, fechaInicio);
					if (contenidoList != null){
						contenidoMap.put(hoja.getTitulo(), contenidoList);
					}
				}else if (hoja.getTitulo().equals(SiafaConstantes.SCD_16)){
					List<SeguimientoComercialDiarioCuadroAnual> contenidoList = consultarCuadroAnual(hoja, fechaInicio);
					if (contenidoList != null){
						contenidoMap.put(hoja.getTitulo(), contenidoList);
					}
				}else if(hoja.getTitulo().equals(SiafaConstantes.SCD_1)){
					List<SeguimientoComercialDiarioDetalleMarca> contenidoList = consultarDetalleMarca(hoja, fechaInicio);
					//if (contenidoList != null  && !contenidoList.isEmpty()){
					if (contenidoList != null){
						contenidoMap.put(hoja.getTitulo(), contenidoList);
					}
				}else if (hoja.getTitulo().equals(SiafaConstantes.SCD_2)){
					List<SeguimientoComercialDiarioMarcaResumen> contenidoList = consultarMarcaResumen(hoja, fechaInicio);
//					if (contenidoList != null  && !contenidoList.isEmpty()){
					if (contenidoList != null){
						contenidoMap.put(hoja.getTitulo(), contenidoList);
					}
				}else if (hoja.getTitulo().equals(SiafaConstantes.SCD_3)){
					List<SeguimientoComercialDiarioDetalleSeguros> contenidoList = consultarDetalleSeguros(hoja, fechaInicio);
					if (contenidoList != null){
						contenidoMap.put(hoja.getTitulo(), contenidoList);
					}
				}else if (hoja.getTitulo().equals(SiafaConstantes.SCD_4)){
					List<SeguimientoComercialDiarioSegurosFormaDePago> contenidoList = consultarSegurosFormaDePago(hoja, fechaInicio);
					if (contenidoList != null){
						contenidoMap.put(hoja.getTitulo(), contenidoList);
					}
				}else if (hoja.getTitulo().equals(SiafaConstantes.SCD_5)){
					List<SeguimientoComercialDiarioSegurosOrigen> contenidoList = consultarSegurosOrigen(hoja, fechaInicio);
					if (contenidoList != null){
						contenidoMap.put(hoja.getTitulo(), contenidoList);
					}
				}else if (hoja.getTitulo().equals(SiafaConstantes.SCD_6)){
					List<SeguimientoComercialDiarioSegurosOficina> contenidoList = consultarSegurosOficina(hoja, fechaInicio);
					if (contenidoList != null){
						contenidoMap.put(hoja.getTitulo(), contenidoList);
					}
				}else if (hoja.getTitulo().equals(SiafaConstantes.SCD_7)){
					List<SeguimientoComercialDiarioSegurosMensual> contenidoList = consultarSegurosMensual(hoja, fechaInicio);
					if (contenidoList != null){
						contenidoMap.put(hoja.getTitulo(), contenidoList);
					}
				}else if (hoja.getTitulo().equals(SiafaConstantes.SCD_17)){
					List<ReporteServicioAsistencia> contenidoList = consultarServicioAsistencia(hoja, fechaInicio);
					if (contenidoList != null){
						contenidoMap.put(hoja.getTitulo(), contenidoList);
					}
				}else if (hoja.getTitulo().equals(SiafaConstantes.SCD_18)){
					List<ReporteServicioAsistenciaEstetica> contenidoList = consultarServicioEstetica(hoja, fechaInicio);
					if (contenidoList != null){
						contenidoMap.put(hoja.getTitulo(), contenidoList);
					}
				}else if (hoja.getTitulo().equals(SiafaConstantes.SCD_19)){
					List<ReporteKey> contenidoList = consultarKey(hoja, fechaInicio);
					if (contenidoList != null){
						contenidoMap.put(hoja.getTitulo(), contenidoList);
					}
				}else if (hoja.getTitulo().equals(SiafaConstantes.SCD_20)){
					List<ReporteCeroDed> contenidoList = consultarCeroDed(hoja, fechaInicio);
					if (contenidoList != null){
						contenidoMap.put(hoja.getTitulo(), contenidoList);
					}
				}else if (hoja.getTitulo().equals(SiafaConstantes.SCD_21)){
					List<ReporteLlantasRin> contenidoList = consultarLlantasRin(hoja, fechaInicio);
					if (contenidoList != null){
						contenidoMap.put(hoja.getTitulo(), contenidoList);
					}
				}else if (hoja.getTitulo().equals(SiafaConstantes.SCD_22)) {
					List<ReporteAsistenciaFuneraria> contenidoList = consultarAsistenciaFuneraria(hoja, fechaInicio);
					if (contenidoList != null){
						contenidoMap.put(hoja.getTitulo(), contenidoList);
					}
				}else if (hoja.getTitulo().equals(SiafaConstantes.SCD_23)) {
					List<ReporteCarCover> contenidoList = consultarCarCover(hoja, fechaInicio);
					if (contenidoList != null){
						contenidoMap.put(hoja.getTitulo(), contenidoList);
					}
				}
				
				
			}
			
			return contenidoMap;
		} catch (FinanMadridException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Al generar Seguimiento Comercial Diario");
		}
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

}
