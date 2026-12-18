package finanmadrid.dominio.regulatorios.cargaInfoCarteraConsumo;

import java.io.InputStream;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.archivos.ArchivoException;
import org.fmm.archivos.carga.ArchivoCargado;
import org.fmm.archivos.carga.BitacoraCargaArchivo;
import org.fmm.archivos.texto.LectorTexto;

import finanmadrid.beans.regulatorios.CalificaBean;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.archivos.ArchivoConstantes.ArchivosTexto;
import finanmadrid.dominio.archivos.ArchivosManejor;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.pojo.FmatfTCalificaBuroConsumo;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTCalificaBuro;

public class BatchCalificaManejador extends SiafaManejador implements BatchCalificaService{

	private static Log log = LogFactory.getLog(BatchCalificaManejador.class);
	
	private LectorTexto<CalificaBean> lectorTexto;
	private InfoCarteraConsumoService infoCarteraConsumoManejador; 
	private ArchivosManejor archivosManejador;
	
	@Override
	public void cargarCalifica(Long idPeriodo, String nombreArchivo, InputStream contenido, Long idUsuario) throws FinanMadridException, ValidationException {
		log.debug("Cargando lote de registros de califica...");

		try{
			BitacoraCargaArchivo bitacora = new BitacoraCargaArchivo();
			List<CalificaBean> list = lectorTexto.leerTexto(ArchivosTexto.CALIFICA_CONSUMO, nombreArchivo, contenido, CalificaBean.class, idUsuario, bitacora);
			
			ArchivoCargado 	cargaArchivo = (ArchivoCargado) findUniqueByProperties(ArchivoCargado.class, "nombreArchivo = ? ", nombreArchivo);
			
			if(cargaArchivo == null) {
				throw new ValidationException("error.validacion", "No se registr� la carga de archivo en la base de datos");
			}
			
			int i = 1;
			int total = list.size();
			
			if (!list.isEmpty()) {
				eliminar(FmatfTCalificaBuroConsumo.class, " catPeriodosContables.idPeriodo = ? ", idPeriodo);
				
				for (CalificaBean element : list) {
					log.info(i +" de "+total);
					try {
						infoCarteraConsumoManejador.guardarCalificaBuro(idPeriodo, idUsuario, element);
					} catch (Exception e) {
						bitacora.restarExito();
						Exception ex = new Exception("GENERAL - "+e.getLocalizedMessage() + " - " + element.getIdOper());
						bitacora.agregarMensajeError(ex, "Fila 0");
					}
					i++;
				}
			}
			
			archivosManejador.guardarErroresCargaArchivo(cargaArchivo.getIdCargaArchivo(), bitacora);			
			
		}catch (ValidationException e) {
			throw e;
		} catch (ArchivoException e) {
			throw new ValidationException("error.validacion", e.getLocalizedMessage());
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general", "Al cargar lote de califica");
		}
		
	}

	public void setLectorTexto(LectorTexto<CalificaBean> lectorTexto) {
		this.lectorTexto = lectorTexto;
	}

	public void setInfoCarteraConsumoManejador(InfoCarteraConsumoService infoCarteraConsumoManejador) {
		this.infoCarteraConsumoManejador = infoCarteraConsumoManejador;
	}

	public void setArchivosManejador(ArchivosManejor archivosManejador) {
		this.archivosManejador = archivosManejador;
	}

	
}
