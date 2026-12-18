package finanmadrid.dominio.regulatorios.calificacion.carga;

import java.io.InputStream;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.archivos.ArchivoException;
import org.fmm.archivos.carga.ArchivoCargado;
import org.fmm.archivos.carga.BitacoraCargaArchivo;
import org.fmm.archivos.carga.Validador;
import org.fmm.archivos.excel.LectorExcel;

import finanmadrid.beans.regulatorios.CalificacionCarteraBean;
import finanmadrid.constantes.SiafaConstantes.TipoCartera;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.archivos.ArchivoConstantes.ArchivosExcelHoja;
import finanmadrid.dominio.archivos.ArchivosService;
import finanmadrid.dominio.regulatorios.calificacion.CalificacionCarteraService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.exceptions.ValidationException;


public class BatchCargaCalificacionCarteraManejador extends SiafaManejador implements BatchCargaCalificacionCarteraService {

	private static Log log = LogFactory.getLog(BatchCargaCalificacionCarteraManejador.class);
	
	private LectorExcel<CalificacionCarteraBean> lectorExcel;
	private ArchivosService archivosManejador;
	private CalificacionCarteraService calificacionCarteraManejador;
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.cargaCalificacionCartera.BatchCalificacionCarteraService#cargarCalificacionCartera(java.lang.Long, java.lang.Long, java.lang.String, java.io.InputStream, java.lang.Long)
	 */
	@Override
	public void cargarCalificacionCartera(Long idPeriodo, Long tipoCartera, String nombreArchivo, InputStream contenido, Long idUsuario) throws FinanMadridException, ValidationException {
		log.debug("Cargando lote de registros de calificación de cartera...");
		
		try {
			
			BitacoraCargaArchivo bitacora = new BitacoraCargaArchivo();
			Validador<CalificacionCarteraBean> validador = new CalificacionCarteraValidador<CalificacionCarteraBean>(getSiafaDAO(), TipoCartera.getById(tipoCartera));
			List<CalificacionCarteraBean> list = lectorExcel.leerExcel(ArchivosExcelHoja.CALIFICACION_CARTERA, nombreArchivo, contenido, CalificacionCarteraBean.class, idUsuario, bitacora, validador);
			
			ArchivoCargado 	cargaArchivo = (ArchivoCargado) findUniqueByProperties(ArchivoCargado.class, "nombreArchivo = ? ", nombreArchivo);
			
			if(cargaArchivo == null) {
				throw new ValidationException("error.validacion", "No se registró la carga de archivo en la base de datos");
			}
			
			if (!list.isEmpty()) {
				
				calificacionCarteraManejador.eliminarCalificacionCartera(idPeriodo, tipoCartera, 1L);
				
				int i = 1;
				int total = list.size();
				
				for (CalificacionCarteraBean element : list) {
					log.info(i +" de "+total);
					try {
						calificacionCarteraManejador.guardarCalificacionCartera(tipoCartera,element.getIdOper(), element.getIdPeriodo(), element.getCapitalValor(), element.getInteresesDevengados(), element.getImporteReserva(), element.getCalificacionCartera(), idUsuario, 1L);
					} catch (Exception e) {
						bitacora.restarExito();
						String mensaje = SiafaHandlerException.obtenerMensaje(e);
						Exception ex = new Exception("GENERAL - "+ element.getIdOper()+ " | " + mensaje);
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
			throw new FinanMadridException("error.general", "Al cargar lote de calificación cartera");
		}
		
	}
	

	public void setLectorExcel(LectorExcel<CalificacionCarteraBean> lectorExcel) {
		this.lectorExcel = lectorExcel;
	}

	public void setArchivosManejador(ArchivosService archivosManejador) {
		this.archivosManejador = archivosManejador;
	}

	public void setCalificacionCarteraManejador(CalificacionCarteraService calificacionCarteraManejador) {
		this.calificacionCarteraManejador = calificacionCarteraManejador;
	}


}
