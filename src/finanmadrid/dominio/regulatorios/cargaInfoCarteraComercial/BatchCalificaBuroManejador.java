package finanmadrid.dominio.regulatorios.cargaInfoCarteraComercial;

import java.io.InputStream;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.archivos.ArchivoException;
import org.fmm.archivos.carga.ArchivoCargado;
import org.fmm.archivos.carga.BitacoraCargaArchivo;
import org.fmm.archivos.excel.LectorExcel;

import finanmadrid.beans.regulatorios.CalificaBuroBean;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.archivos.ArchivoConstantes.ArchivosExcelHoja;
import finanmadrid.dominio.archivos.ArchivosService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTCalificaBuro;

public class BatchCalificaBuroManejador extends SiafaManejador implements BatchCalificaBuroService{

	private static Log log = LogFactory.getLog(BatchCalificaBuroManejador.class);
	
	private LectorExcel<CalificaBuroBean> lectorExcel;
	private ArchivosService archivosManejador;
	private InfoCarteraComercialManejador infoCarteraComercialManejador;
	
	@Override
	public void cargarCalificaBuro(Long idPeriodo, String nombreArchivo, InputStream contenido,	Long idUsuario) throws FinanMadridException, ValidationException {
		log.debug("Cargando lote de registros de califica buró...");
		
		try{
			BitacoraCargaArchivo bitacora = new BitacoraCargaArchivo();
			List<CalificaBuroBean> list = lectorExcel.leerExcel(ArchivosExcelHoja.BURO_CALIFICA, nombreArchivo, contenido, CalificaBuroBean.class, idUsuario, bitacora);
			
			ArchivoCargado 	cargaArchivo = (ArchivoCargado) findUniqueByProperties(ArchivoCargado.class, "nombreArchivo = ? ", nombreArchivo);
			
			if(cargaArchivo == null) {
				throw new ValidationException("error.validacion", "No se registró la carga de archivo en la base de datos");
			}
			
			int i = 1;
			int total = list.size();
			
			if (!list.isEmpty()) {
				eliminar(FmatfTCalificaBuro.class, " catPeriodosContables.idPeriodo = ? ", idPeriodo);
				
				for (CalificaBuroBean element : list) {
					log.info(i +" de "+total);
					try {
						infoCarteraComercialManejador.guardarCalificaBuro(idPeriodo, idUsuario, element);
					} catch (Exception e) {
						bitacora.restarExito();
						Exception ex = new Exception("GENERAL - "+e.getLocalizedMessage());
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
			throw new FinanMadridException("error.general", "Al cargar lote de califica buró");
		}
	}

	public void setLectorExcel(LectorExcel<CalificaBuroBean> lectorExcel) {
		this.lectorExcel = lectorExcel;
	}

	public void setArchivosManejador(ArchivosService archivosManejador) {
		this.archivosManejador = archivosManejador;
	}

	public void setInfoCarteraComercialManejador(InfoCarteraComercialManejador infoCarteraComercialManejador) {
		this.infoCarteraComercialManejador = infoCarteraComercialManejador;
	}

}
