package finanmadrid.dominio.regulatorios.cargaInfoCarteraComercial;

import java.io.InputStream;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.archivos.ArchivoException;
import org.fmm.archivos.carga.ArchivoCargado;
import org.fmm.archivos.carga.BitacoraCargaArchivo;
import org.fmm.archivos.excel.LectorExcel;

import finanmadrid.beans.regulatorios.InformacionCualitativaBean;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.archivos.ArchivoConstantes.ArchivosExcelHoja;
import finanmadrid.dominio.archivos.ArchivosService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTInfCualitativa;

public class BatchInformacionCualitativaManejador extends SiafaManejador implements BatchInformacionCualitativaService{

	private static Log log = LogFactory.getLog(BatchInformacionCualitativaManejador.class);
	
	private LectorExcel<InformacionCualitativaBean> lectorExcel;
	private ArchivosService archivosManejador;
	private InfoCarteraComercialService infoCarteraComercialManejador;
	
	@Override
	public void cargarInformacionCualitativa(Long idPeriodo, String nombreArchivo, InputStream contenido, Long idUsuario) throws FinanMadridException, ValidationException {
		log.debug("Cargando lote de registros de información cualitativa...");
		
		try{
			BitacoraCargaArchivo bitacora = new BitacoraCargaArchivo();
			
			List<InformacionCualitativaBean> list = lectorExcel.leerExcel(ArchivosExcelHoja.INFORMACION_CUALITATIVA, nombreArchivo, contenido, InformacionCualitativaBean.class, idUsuario, bitacora);
			
			ArchivoCargado 	cargaArchivo = (ArchivoCargado) findUniqueByProperties(ArchivoCargado.class, "nombreArchivo = ? ", nombreArchivo);
			
			if(cargaArchivo == null) {
				throw new ValidationException("error.validacion", "No se registró la carga de archivo en la base de datos");
			}
			
			int i = 1;
			int total = list.size();
			
			if (!list.isEmpty()) {
				eliminar(FmatfTInfCualitativa.class, " id.idPeriodo = ? ", idPeriodo);			
			
				for (InformacionCualitativaBean element : list) {
					log.info(i +" de "+total);
					try {
						infoCarteraComercialManejador.guardarInfoCualitativa(idPeriodo, idUsuario, element);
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
			throw new FinanMadridException(e,"error.general", "Al cargar lote de información cualitativa");
		}
		
	}
	
	public void setLectorExcel(LectorExcel<InformacionCualitativaBean> lectorExcel) {
		this.lectorExcel = lectorExcel;
	}

	public void setArchivosManejador(ArchivosService archivosManejador) {
		this.archivosManejador = archivosManejador;
	}

	public void setInfoCarteraComercialManejador(InfoCarteraComercialService infoCarteraComercialManejador) {
		this.infoCarteraComercialManejador = infoCarteraComercialManejador;
	}

	
}
