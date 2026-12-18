package finanmadrid.crones;

import java.util.TimerTask;

import finanmadrid.dominio.procesos.autorizaciones.ProcesosService;

public class AsignacionSolicitudesCron extends TimerTask {

	private ProcesosService asignacionSolicitudesManejador;
	
	@Override
	public void run() {
		try {
			asignacionSolicitudesManejador.asignacionDeSolicitudesProcess();	
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setAsignacionSolicitudesManejador( ProcesosService asignacionSolicitudesManejador) {
		this.asignacionSolicitudesManejador = asignacionSolicitudesManejador;
	}


}