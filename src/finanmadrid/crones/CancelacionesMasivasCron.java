package finanmadrid.crones;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.logger.RegistroTiempos;

import finanmadrid.beans.solicitud.DatosCancelacionBean;
import finanmadrid.dominio.solicitud.CancelacionSolicitudesManejador;

public class CancelacionesMasivasCron {
	private static Log log = LogFactory.getLog(CancelacionesMasivasCron.class);
	
	private CancelacionSolicitudesManejador cancelacionSolicitudesManejador;
	
	public void ejecutarCancelaciones() {
		log.info("proceso automatico de cancelaciones masivas...");
		try {
			if("ACTIVO".equals(cancelacionSolicitudesManejador.consultarAutomaticoCancelacionesActivo())) {
				RegistroTiempos registro = new RegistroTiempos("CANCELAR_MASIVAS_AUTOMATICO", "ACTUALIZAR");
			
				List<DatosCancelacionBean> subLista = new ArrayList<DatosCancelacionBean>();
				List <DatosCancelacionBean> lista = new ArrayList<DatosCancelacionBean>();
				 
				lista = cancelacionSolicitudesManejador.consultaSolicitudes();
				StringBuffer listaSolicitudes = new StringBuffer();
				 
				subLista = lista.subList(0, Math.min(lista.size(), 999));
				 
				 for(DatosCancelacionBean elemento : subLista){
					 if(elemento.getCancela()!= null && elemento.getCancela() != ""){
						 if(listaSolicitudes.length()==0) {
							 listaSolicitudes.append(elemento.getCancela());
						 }
						 else {
							 listaSolicitudes.append("," + elemento.getCancela());
						 }
					 }
				 }
				
				cancelacionSolicitudesManejador.cancelaSolicitudes(listaSolicitudes.toString());
				cancelacionSolicitudesManejador.guardarBitacoraExpedientes(2686L,subLista);
				registro.imprimir();
			}
				
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setCancelacionSolicitudesManejador(CancelacionSolicitudesManejador cancelacionSolicitudesManejador) {
		this.cancelacionSolicitudesManejador = cancelacionSolicitudesManejador;
	}
	
}