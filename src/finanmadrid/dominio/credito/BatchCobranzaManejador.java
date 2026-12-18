package finanmadrid.dominio.credito;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang.ArrayUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.archivos.ArchivoException;
import org.fmm.archivos.carga.ArchivoCargado;
import org.fmm.archivos.carga.BitacoraCargaArchivo;
import org.fmm.archivos.carga.Validador;
import org.fmm.archivos.excel.LectorExcel;

import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.archivos.ArchivoConstantes.ArchivosExcelHoja;
import finanmadrid.dominio.archivos.ArchivosService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.filters.credito.ResumenCobranzaSqlFilter;
import finanmadrid.persistencia.pojo.FmatfTRptCobranza;
import finanmadrid.persistencia.pojo.reportes.SqlConsultaCobranza;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * 
 * @author AMARROQUIN
 *
 */
@SuppressWarnings("unchecked")
public class BatchCobranzaManejador extends SiafaManejador implements BatchCobranzaService  {
	private static Log log = LogFactory.getLog(BatchCobranzaManejador.class);
	
	private LectorExcel<RptCobranzaBean> leCobranza;
	private ArchivosService archivosManejador;
	private FilterService filterService; 
	private SeparacionCobranzaService separacionCobranzaManejador;
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.credito.BatchCobranzaService#consultarResumenCobranza()
	 */
	@Override
	public List<SqlConsultaCobranza> consultarResumenCobranza() throws FinanMadridException {
		log.debug("Consultar resumen Cobranza...");
		try {
			SqlFilter filter = new ResumenCobranzaSqlFilter();
			return (List<SqlConsultaCobranza>) filterService.findBySqlFilter(filter);
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al consultar resumen Cobranza");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.credito.BatchCobranzaService#consultarResumenCobranza(java.lang.Long, java.lang.Long)
	 */
	@Override
	public List<SqlConsultaCobranza> consultarResumenCobranza(Long idPeriodo, Long idPropietario) throws FinanMadridException {
		log.debug("Consultar resumen Cobranza...");
		try {
			SqlFilter filter = new ResumenCobranzaSqlFilter(idPeriodo, idPropietario);
			return (List<SqlConsultaCobranza>) filterService.findBySqlFilter(filter);
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al consultar resumen Cobranza");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.credito.BatchCobranzaService#cargarArchivo(java.lang.Long, java.lang.Long, java.lang.Long, java.lang.String, java.io.InputStream, java.lang.Long)
	 */
	@Override
	public void cargarArchivo(Long idPropietario, Long idPeriodo, String nombreArchivo, InputStream contenido, Long idUsuario) throws  FinanMadridException, ValidationException {
		log.debug("Cargando archivo ERPC Consumo...");
		try {
			BitacoraCargaArchivo bitacora = new BitacoraCargaArchivo();
			List<RptCobranzaBean> list = new ArrayList<RptCobranzaBean>();
			
			Propietario propietario = Propietario.getById(idPropietario);
			
			Validador<RptCobranzaBean> validador = new CobranzaValidador<RptCobranzaBean>(getSiafaDAO(), propietario);
			if (ArrayUtils.contains(Propietario.CIBANCO.getClavesCatalogo(), idPropietario)) {
				list.addAll(leCobranza.leerExcel(nombreArchivo, contenido, RptCobranzaBean.class, idUsuario, bitacora, validador, ArchivosExcelHoja.COBRANZA_CIBANCO_CONSUMO,ArchivosExcelHoja.COBRANZA_CIBANCO_COMERCIAL));	
				
			} else if (Propietario.FINANMADRID.equals(propietario) ) {
				list.addAll(leCobranza.leerExcel(nombreArchivo, contenido, RptCobranzaBean.class, idUsuario, bitacora, validador, ArchivosExcelHoja.COBRANZA_FMM_CONSUMO, ArchivosExcelHoja.COBRANZA_FMM_COMERCIAL));	

			}
			
			ArchivoCargado 	cargaArchivo = (ArchivoCargado) findUniqueByProperties(ArchivoCargado.class, "nombreArchivo = ? ", nombreArchivo);
			if(cargaArchivo == null) {
				throw new ValidationException("error.validacion", "No se registró la carga de archivo en la base de datos");
			}
			
			if (!list.isEmpty()) {
				
				eliminar(FmatfTRptCobranza.class, "fmatfTCatPropietario.idPropietario = ? and catPeriodosContables.idPeriodo = ? ",idPropietario, idPeriodo);
				int i = 1;
				int total = list.size();
				
				for (RptCobranzaBean element : list) {
					log.info(i +" de "+total+": "+element.getContrato());
					try {
						separacionCobranzaManejador.guardarSeparacion(idPeriodo, idPropietario, idUsuario, element);
					} catch (Exception e) {
						bitacora.restarExito();
						String mensaje = SiafaHandlerException.obtenerMensaje(e);
						Exception ex = new Exception("GENERAL - " + element.getContrato()+ " | " + mensaje);
						bitacora.agregarMensajeError(ex, "Fila 0");
					}
					i++;
				}
			}
			archivosManejador.guardarErroresCargaArchivo(cargaArchivo.getIdCargaArchivo(), bitacora);
		} catch (ValidationException e) {
			throw e;
		} catch (ArchivoException e) {
			throw new ValidationException("error.validacion", e.getLocalizedMessage());
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general", "Al guardar ejecutar carga de Cobranza Consumo.");
		}
	}


	public void setLeCobranza(LectorExcel<RptCobranzaBean> leCobranza) {
		this.leCobranza = leCobranza;
	}

	public void setArchivosManejador(ArchivosService archivosManejador) {
		this.archivosManejador = archivosManejador;
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	public void setSeparacionCobranzaManejador(SeparacionCobranzaService separacionCobranzaManejador) {
		this.separacionCobranzaManejador = separacionCobranzaManejador;
	}
	
}
