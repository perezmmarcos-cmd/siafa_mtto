package finanmadrid.dominio.originacion;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.archivos.ArchivoException;
import org.fmm.archivos.ArchivoUtil;
import org.fmm.archivos.batch.LoteableService;
import org.fmm.archivos.batch.ProcesadorLote;

import edu.emory.mathcs.backport.java.util.Arrays;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.pojo.CatUsuarios;

/**
 * 
 * 
 * @author AMARROQUIN
 *
 */
public class BatchPagoOperacionesManejador extends SiafaManejador implements BatchPagoOperacionesService, LoteableService  {
	private static Log log = LogFactory.getLog(BatchPagoOperacionesManejador.class);
	
	PagoOperacionesService pagoOperacionesManejador;
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.originacion.BatchPagoOperacionesService#cargarComprobantesPago(java.lang.String, finanmadrid.persistencia.pojo.CatUsuarios)
	 */
	@Override
	public void cargarComprobantesPago(final String directorio, final CatUsuarios usuario) throws FinanMadridException, ValidationException {
		log.debug("Procesando caclculo batch ERPC Comercial...");
		try {

			String[] nameFilesArray = ArchivoUtil.obtenerListaArchivos(directorio);
			ProcesadorLote.procesar(this, Arrays.asList(nameFilesArray), directorio, usuario);
		
		} catch (ArchivoException e) {
			throw new ValidationException("error.validacion", e.getLocalizedMessage());
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Al procesar geracion de detalle en tablas de amortizacion.");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see org.fmm.archivos.batch.LoteableService#procesarObjecto(java.lang.Long, java.lang.Object[])
	 */
	@Override
	public void procesarObjecto(Long consecutivo, Object... param) throws FinanMadridException {
		try {
			String nombreArchivo = (String) param[0];
   		    String directorio = (String) param[1];
			CatUsuarios usuario = (CatUsuarios) param[12];
			
			pagoOperacionesManejador.guardarPago(directorio, nombreArchivo, usuario);
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Al procesar generacion de detalle en tablas de amortizacion.");
		}
	}
	

	public void setPagoOperacionesManejador(PagoOperacionesService pagoOperacionesManejador) {
		this.pagoOperacionesManejador = pagoOperacionesManejador;
	}

}
