package finanmadrid.dominio.catalogos;

import java.io.InputStream;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.archivos.ArchivoException;
import org.fmm.archivos.carga.ArchivoCargado;
import org.fmm.archivos.carga.BitacoraCargaArchivo;
import org.fmm.archivos.excel.LectorExcel;

import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.archivos.ArchivoConstantes.ArchivosExcelHoja;
import finanmadrid.dominio.archivos.ArchivosService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.pojo.catalogos.RechazadosHacienda;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class BatchRechazadosSHCPManejador extends SiafaManejador implements BatchRechazadosSHCPService {
	
	private static Log log = LogFactory.getLog(BatchRechazadosSHCPManejador.class);
	
	private LectorExcel<RechazadosHacienda> lectorExcel;
	private ArchivosService archivosManejador;
	private RechazadosSHCPService rechazadosSHCPManejador;
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.catalogos.BatchRechazadosSHCPService#cargarRechazadosSHCP(java.lang.String, java.io.InputStream, java.lang.Long)
	 */
	@Override
	public void cargarRechazadosSHCP(String nombreArchivo, InputStream contenido, Long idUsuario) throws FinanMadridException, ValidationException {
		log.debug("Cargando lote de personas NO autorizadas por SHCP...");
		try {
			BitacoraCargaArchivo bitacora = new BitacoraCargaArchivo();
			List<RechazadosHacienda> list = lectorExcel.leerExcel(ArchivosExcelHoja.RECHAZADOS_SHCP, nombreArchivo, contenido, RechazadosHacienda.class, idUsuario, bitacora);//(nombreArchivo, contenido, bitacora, idUsuario);
			
			ArchivoCargado 	cargaArchivo = (ArchivoCargado) findUniqueByProperties(ArchivoCargado.class, "nombreArchivo = ? ", nombreArchivo);
			
			if(cargaArchivo == null) {
				throw new ValidationException("error.validacion", "No se registró la carga de archivo en la base de datos");
			}
			
			int i = 1;
			int total = list.size();
			
			for (RechazadosHacienda element : list) {
				log.info(i +" de "+total);
//				log.info(i +" de "+total+": "+element.getContrato() +"- "+element.getPoliza());
				try {
					rechazadosSHCPManejador.guardarRechazado(element.getRfc(), element.getNombre(), idUsuario);
//					renovacionesSegurosManejador.ejecutarRenovacionSeguro(cargaArchivo, element);	
				} catch (Exception e) {
					bitacora.restarExito();
					Exception ex = new Exception("GENERAL - "+e.getLocalizedMessage());
//					Exception ex = new Exception("GENERAL - "+element.getContrato()+" "+e.getLocalizedMessage());
					bitacora.agregarMensajeError(ex, "Fila 0");
				}
				i++;
			}
			archivosManejador.guardarErroresCargaArchivo(cargaArchivo.getIdCargaArchivo(), bitacora);
		} catch (ValidationException e) {
			throw e;
		} catch (ArchivoException e) {
			throw new ValidationException("error.validacion", e.getLocalizedMessage());
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general", "Al Cargar lote de personas NO autorizadas por SHCP");
		}
	}

	public void setLectorExcel(LectorExcel<RechazadosHacienda> lectorExcel) {
		this.lectorExcel = lectorExcel;
	}

	public void setRechazadosSHCPManejador(RechazadosSHCPService rechazadosSHCPManejador) {
		this.rechazadosSHCPManejador = rechazadosSHCPManejador;
	}

	public void setArchivosManejador(ArchivosService archivosManejador) {
		this.archivosManejador = archivosManejador;
	}

}
