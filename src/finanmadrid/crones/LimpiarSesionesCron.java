package finanmadrid.crones;

import java.util.TimerTask;

import finanmadrid.dominio.catalogos.ControlSesionesService;

public class LimpiarSesionesCron extends TimerTask {
	private ControlSesionesService controlSesionesManejador;
	@Override
	public void run() {
		try {
			controlSesionesManejador.limpiarTotalSesiones();	
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setControlSesionesManejador(
			ControlSesionesService controlSesionesManejador) {
		this.controlSesionesManejador = controlSesionesManejador;
	}
	
	
}
