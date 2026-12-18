package org.fmm.archivos.batch;

import java.io.InputStream;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.archivos.carga.ArchivoCargado;
import org.fmm.archivos.carga.BitacoraCargaArchivo;
import org.fmm.archivos.excel.LectorExcel;

import finanmadrid.dominio.archivos.ArchivosService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class ProcesadorBatch {
	private static Log log = LogFactory.getLog(ProcesadorBatch.class);
	
	private final LectorExcel<?> lectorArchivo;
	private final ArchivosService archivosManejador;
	private final BatchService batchService;
	
	
	public void procesarArchivo(List<?> list, String nombreArchivo, InputStream contenido, Long idUsuario) throws FinanMadridException, ValidationException {
		log.debug("Cargando Bitacora de Archivos para Renovaciones...");
		try {
			BitacoraCargaArchivo bitacora = new BitacoraCargaArchivo();
//			List<?> list = lectorArchivo.leerExcel(nombreArchivo, contenido, bitacora, idUsuario);
			
//			ArchivoCargado 	cargaArchivo = (ArchivoCargado) findUniqueByProperties(ArchivoCargado.class, "nombreArchivo = ? ", nombreArchivo);
			
			ArchivoCargado 	cargaArchivo = null;//lectorArchivo.getCargaArchivo();
			
			if(cargaArchivo == null) {
				throw new ValidationException("error.validacion", "No se registró la carga de archivo en la base de datos");
			}
			
			int i = 1;
			int total = list.size();
			
			for (Object bean : list) {

				if (bean instanceof ObjetoLoteable) {
					ObjetoLoteable loteable = (ObjetoLoteable) bean;
					log.info(i +" de "+total+": "+loteable.identificador());		
				} else {
					log.info(i +" de "+total);
				}
				
				try {
					batchService.procesarObjecto(bean);
					
				} catch (Exception e) {
					bitacora.restarExito();
					
					Exception ex = new Exception("GENERAL - "+e.getLocalizedMessage());
					if (bean instanceof ObjetoLoteable) {
						ObjetoLoteable loteable = (ObjetoLoteable) bean;
						ex = new Exception("GENERAL - "+loteable.identificador()+" "+e.getLocalizedMessage());
					}					
					bitacora.agregarMensajeError(ex, "Fila 0");
				}
				i++;
			}
			archivosManejador.guardarErroresCargaArchivo(cargaArchivo.getIdCargaArchivo(), bitacora);
		} catch (ValidationException e) {
			throw e;
//		} catch (ArchivoException e) {
//			throw new ValidationException("error.validacion", e.getLocalizedMessage());
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general", "Al procesar archivo "+nombreArchivo);
		}
	}





	public ProcesadorBatch(LectorExcel<?> lectorArchivo, ArchivosService archivosManejador, BatchService batchService) {
		super();
		this.lectorArchivo = lectorArchivo;
		this.archivosManejador = archivosManejador;
		this.batchService = batchService;
	}
	
	


	
}
