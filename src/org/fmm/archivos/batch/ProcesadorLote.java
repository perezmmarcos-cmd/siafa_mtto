package org.fmm.archivos.batch;

import java.io.Serializable;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;

/**
 * 
 * @author AMARROQUIN
 *
 */
public abstract class ProcesadorLote {
	private static Log log = LogFactory.getLog(ProcesadorLote.class);
	
	public static void procesar(LoteableService loteService, List<?> list, Object... paramArray) throws FinanMadridException, ValidationException {
		log.debug("Cargando Bitacora de Archivos para Renovaciones...");
		try {
			BitacoraProcesoLote bitacora = new BitacoraProcesoLote();
			
			Long i = 1L;
			int total = list.size();
			
			for (Object bean : list) {

				if (bean instanceof ObjetoLoteable) {
					ObjetoLoteable loteable = (ObjetoLoteable) bean;
					log.info(i +" de "+total+": "+loteable.identificador());		
				} else if (bean instanceof Serializable) {
					Serializable serie = (Serializable) bean; 
					log.info(i +" de "+total+": "+serie.toString());
				} else {
					log.info(i +" de "+total);
				}
				
				try {
					
					Object[] array = new Object[paramArray.length+1];
					array[0] = bean;
					for (int j = 1; j < array.length; j++) {
						array[j] = paramArray[j-1];
					}
					
					loteService.procesarObjecto(i,array);
					
					bitacora.sumarExito();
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
			
			bitacora.imprimirBitacora();
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Al procesar lote ");
		}
	}

	
}
