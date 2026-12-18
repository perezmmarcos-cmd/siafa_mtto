package finanmadrid.crones;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.logger.RegistroTiempos;

import finanmadrid.dominio.catalogos.tarifas.TarifasService;

public class TarifasVencidasCron {
	private static Log log = LogFactory.getLog(TarifasVencidasCron.class);
	
	private TarifasService tarifasManejador;
	
	public void ejecutarProceso() {
		log.info("Iniciando ejecucion de proceso de insolvencias...");
		try {
			RegistroTiempos registro = new RegistroTiempos("PROCESO AUTOMATICO", "TARIFAS VENCIDAS");
			tarifasManejador.ejecutarProcesoTarifasVencidas();
			registro.imprimir();
				
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setTarifasManejador(TarifasService tarifasManejador) {
		this.tarifasManejador = tarifasManejador;
	}

}