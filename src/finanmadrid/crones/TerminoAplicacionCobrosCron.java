package finanmadrid.crones;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.logger.RegistroTiempos;

import finanmadrid.dominio.cobros.ConsultaCobrosService;

public class TerminoAplicacionCobrosCron {
	private static Log log = LogFactory.getLog(TerminoAplicacionCobrosCron.class);
	
	private ConsultaCobrosService consultaCobrosManejador;
	
	public void ejecutarProceso() {
		log.info("Iniciando ejecucion de cerrado de candado para aplicar cobros...");
		try {
			RegistroTiempos registro = new RegistroTiempos("PROCESO AUTOMATICO", "CERRADO_CANDADO_APLICACION_COBROS");
			consultaCobrosManejador.guardarCandadoTerminoAplicacionCobros();
			registro.imprimir();
				
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setConsultaCobrosManejador(
			ConsultaCobrosService consultaCobrosManejador) {
		this.consultaCobrosManejador = consultaCobrosManejador;
	}

	
}