package finanmadrid.crones;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.dominio.procesos.renovacionSeguros.RenovacionesSegurosService;

public class VencimientoCampaniaCron {

	private static Log log = LogFactory.getLog(VencimientoCampaniaCron.class);
	
	private RenovacionesSegurosService renovacionesSegurosManejador;
	
	public void vencimientoCampania() {
		try {
			renovacionesSegurosManejador.consultaVencimientoCampania();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setRenovacionesSegurosManejador(RenovacionesSegurosService renovacionesSegurosManejador) {
		this.renovacionesSegurosManejador = renovacionesSegurosManejador;
	}




}