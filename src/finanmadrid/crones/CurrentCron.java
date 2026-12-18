package finanmadrid.crones;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.dominio.cobranza.CobranzaConsultasService;

public class CurrentCron {
	private static Log log = LogFactory.getLog(CurrentCron.class);
	private CobranzaConsultasService cobranzaConsultasManejador;
	
	public void metodoCurrent() {
		log.info(": consultar metodoCurrent ");
		try {
			cobranzaConsultasManejador.guardarCronCurrent();
			System.out.println("current_cartera: "+"Fin de ejecución current");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	
	public void setCobranzaConsultasManejador(
			CobranzaConsultasService cobranzaConsultasManejador) {
		this.cobranzaConsultasManejador = cobranzaConsultasManejador;
	}

}