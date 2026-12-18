package finanmadrid.crones;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.logger.RegistroTiempos;

import finanmadrid.dominio.procesos.cierre.InsolvenciaService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.VwInsolvencias;

public class InsolvenciasCron {
	private static Log log = LogFactory.getLog(InsolvenciasCron.class);
	
	private InsolvenciaService insolvenciasManejador;
	
	public void ejecutarProceso() {
		log.info("Iniciando ejecucion de proceso de insolvencias...");
		try {
			RegistroTiempos registro = new RegistroTiempos("PROCESO AUTOMATICO", "INSOLVENCIAS");
			List<VwInsolvencias> insolvenciasList = insolvenciasManejador.obtenerReporteInsolvencias();
			registro.imprimir();
			if (insolvenciasList.isEmpty()) {
				throw new FinanMadridException("La ejecucion del reporte de Insolvencias en el proceso automatico no regresó información");
			}
				
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setInsolvenciasManejador(InsolvenciaService insolvenciasManejador) {
		this.insolvenciasManejador = insolvenciasManejador;
	}

}