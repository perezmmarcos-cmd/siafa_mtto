package finanmadrid.dominio.regulatorios.cargaInfoCarteraComercial;

import java.io.InputStream;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.archivos.ArchivoException;
import org.fmm.archivos.carga.ArchivoCargado;
import org.fmm.archivos.carga.BitacoraCargaArchivo;
import org.fmm.archivos.excel.LectorExcel;

import finanmadrid.beans.regulatorios.EstadosFinancierosBean;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.archivos.ArchivoConstantes.ArchivosExcelHoja;
import finanmadrid.dominio.archivos.ArchivosService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEdosFinancieros;

public class BatchEstadosFinancierosManejador extends SiafaManejador implements BatchEstadosFinancierosService{

	private static Log log = LogFactory.getLog(BatchEstadosFinancierosManejador.class);
	
	private LectorExcel<EstadosFinancierosBean> lectorExcel;
	private ArchivosService archivosManejador;
	private InfoCarteraComercialService infoCarteraComercialManejador;
	
	@Override
	public void cargarEstadosFinancieros(Long idPeriodo, String nombreArchivo, InputStream contenido, Long idUsuario) throws FinanMadridException, ValidationException {
		log.debug("Cargando lote de registros de estados financieros...");
		
		try{
			BitacoraCargaArchivo bitacora = new BitacoraCargaArchivo();
			List<EstadosFinancierosBean> list = lectorExcel.leerExcel(ArchivosExcelHoja.ESTADOS_FINANCIEROS, nombreArchivo, contenido, EstadosFinancierosBean.class, idUsuario, bitacora);
			
			ArchivoCargado 	cargaArchivo = (ArchivoCargado) findUniqueByProperties(ArchivoCargado.class, "nombreArchivo = ? ", nombreArchivo);
			
			if(cargaArchivo == null) {
				throw new ValidationException("error.validacion", "No se registró la carga de archivo en la base de datos");
			}
			
			int i = 1;
			int total = list.size();
			
			if (!list.isEmpty()) {
				eliminar(FmatfTEdosFinancieros.class, " catPeriodosContables.idPeriodo = ? ", idPeriodo);			
			
				for (EstadosFinancierosBean element : list) {
					log.info(i +" de "+total);
					try {
						infoCarteraComercialManejador.guardarEstadosFinancieros(idPeriodo, idUsuario, element);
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
			throw new FinanMadridException(e,"error.general", "Al cargar lote de estados financieros");
		}
		
	}
	
	public void setLectorExcel(LectorExcel<EstadosFinancierosBean> lectorExcel) {
		this.lectorExcel = lectorExcel;
	}

	public void setArchivosManejador(ArchivosService archivosManejador) {
		this.archivosManejador = archivosManejador;
	}

	public void setInfoCarteraComercialManejador(InfoCarteraComercialService infoCarteraComercialManejador) {
		this.infoCarteraComercialManejador = infoCarteraComercialManejador;
	}

	
}
