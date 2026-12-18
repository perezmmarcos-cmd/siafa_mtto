package finanmadrid.dominio.regulatorios.eprc.carga;

import java.io.InputStream;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.archivos.ArchivoException;
import org.fmm.archivos.carga.ArchivoCargado;
import org.fmm.archivos.carga.BitacoraCargaArchivo;
import org.fmm.archivos.carga.Validador;
import org.fmm.archivos.excel.LectorExcel;

import finanmadrid.beans.procesos.reportes.CargaEPRCComercialBean;
import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.constantes.SiafaConstantes.TipoCartera;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.archivos.ArchivoConstantes.ArchivosExcelHoja;
import finanmadrid.dominio.archivos.ArchivosService;
import finanmadrid.dominio.regulatorios.eprc.comercial.EPRCComercialService;
import finanmadrid.dominio.regulatorios.eprc.consumo.EPRCConsumoService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEstReservPrev;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class BatchCargaEPRCManejador extends SiafaManejador implements BatchCargaEPRCService  {
	private static Log log = LogFactory.getLog(BatchCargaEPRCManejador.class);
	
	private LectorExcel<FmatfTEstReservPrev> leEPRCConsumo;
	private LectorExcel<CargaEPRCComercialBean> leEPRCComercial;
	private ArchivosService archivosManejador;
	private EPRCComercialService eprcComercialManejador;
	private EPRCConsumoService eprcConsumoManejador;
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.cargaEPRC.EPRCService#cargaBatchConsumo(java.lang.String, java.io.InputStream, java.lang.Long)
	 */
	@Override
	public void cargaBatchConsumo(Long periodo, String nombreArchivo, InputStream contenido, Long idUsuario) throws  FinanMadridException, ValidationException {
		log.debug("Cargando archivo ERPC Consumo...");
		try {
			BitacoraCargaArchivo bitacora = new BitacoraCargaArchivo();
			Validador<FmatfTEstReservPrev> validador = new EPRCValidadorConsumo<FmatfTEstReservPrev>(getSiafaDAO(), Propietario.FINANMADRID);
			List<FmatfTEstReservPrev> list = leEPRCConsumo.leerExcel(ArchivosExcelHoja.EPRC_CONSUMO, nombreArchivo, contenido, FmatfTEstReservPrev.class, idUsuario, bitacora,validador);
			
			ArchivoCargado 	cargaArchivo = (ArchivoCargado) findUniqueByProperties(ArchivoCargado.class, "nombreArchivo = ? ", nombreArchivo);
			if(cargaArchivo == null) {
				throw new ValidationException("error.validacion", "No se registró la carga de archivo en la base de datos");
			}
			
			if (!list.isEmpty()) {
				
				eprcConsumoManejador.eliminarEPRCm2012(periodo);
				
				int i = 1;
				int total = list.size();
				
				for (FmatfTEstReservPrev element : list) {
					log.info(i +" de "+total+": "+element.getNumContrato());
					try {
						element.setIdPeriodo(periodo);
						element.setIdTipoCartera(TipoCartera.CONSUMO.getId());
						element.setIdPropietario(Propietario.FINANMADRID.getId());
						guardar(element);
					} catch (Exception e) {
						bitacora.restarExito();
						String mensaje = SiafaHandlerException.obtenerMensaje(e);
						Exception ex = new Exception("GENERAL - " + element.getNumContrato()+" | " + mensaje);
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
			throw new FinanMadridException("error.general", "Al guardar ejecutar carga de EPRC Consumo.");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.eprc.BatchEPRCService#cargaBatchComercial(java.lang.Long, java.lang.String, java.io.InputStream, java.lang.Long)
	 */
	@Override
	public void cargaBatchComercial(Long idPeriodo, String nombreArchivo, InputStream contenido, Long idUsuario) throws  FinanMadridException, ValidationException {
		log.debug("Cargando archivo ERPC Comercial...");
		try {
			BitacoraCargaArchivo bitacora = new BitacoraCargaArchivo();
			Validador<CargaEPRCComercialBean> validador = new EPRCValidadorComercial<CargaEPRCComercialBean>(getSiafaDAO(), Propietario.FINANMADRID);
			List<CargaEPRCComercialBean> list = leEPRCComercial.leerExcel(ArchivosExcelHoja.EPRC_COMERCIAL_CARGA, nombreArchivo, contenido, CargaEPRCComercialBean.class, idUsuario, bitacora, validador);
			
			ArchivoCargado 	cargaArchivo = (ArchivoCargado) findUniqueByProperties(ArchivoCargado.class, "nombreArchivo = ? ", nombreArchivo);
			
			if(cargaArchivo == null) {
				throw new ValidationException("error.validacion", "No se registró la carga de archivo en la base de datos");
			}
			
			if (!list.isEmpty()) {
				
				eprcComercialManejador.eliminarEPRCm2014(idPeriodo);
				int i = 1;
				int total = list.size();
				
				for (CargaEPRCComercialBean element : list) {
					log.info(i +" de "+total+": "+element.getIdOper());
					try {
						eprcComercialManejador.guardarEPRCm2014(idPeriodo, element);
					} catch (Exception e) {
						bitacora.restarExito();
						String mensaje = SiafaHandlerException.obtenerMensaje(e);
						Exception ex = new Exception("GENERAL - "+element.getIdOper()+" | "+mensaje);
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
			throw new FinanMadridException("error.general", "Al ejecutar carga de EPRC Comercial.");
		}
	}
	
	
	public void setLeEPRCConsumo(LectorExcel<FmatfTEstReservPrev> leEPRCConsumo) {
		this.leEPRCConsumo = leEPRCConsumo;
	}

	public void setLeEPRCComercial(LectorExcel<CargaEPRCComercialBean> leEPRCComercial) {
		this.leEPRCComercial = leEPRCComercial;
	}

	public void setArchivosManejador(ArchivosService archivosManejador) {
		this.archivosManejador = archivosManejador;
	}

	public void setEprcComercialManejador(EPRCComercialService eprcComercialManejador) {
		this.eprcComercialManejador = eprcComercialManejador;
	}

	public void setEprcConsumoManejador(EPRCConsumoService eprcConsumoManejador) {
		this.eprcConsumoManejador = eprcConsumoManejador;
	}

}
