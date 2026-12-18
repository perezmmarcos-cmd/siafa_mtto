/**
 * 
 */
package finanmadrid;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.procesos.ProcesosException;
import org.springframework.context.ApplicationEvent;
import org.springframework.context.ApplicationListener;
import org.springframework.context.event.ContextRefreshedEvent;

import finanmadrid.dominio.procesos.ProcesosActivosService;

/**
 * @author AMARROQUIN
 *
 */
public class InicializacionAplicacionBean implements ApplicationListener {
	private static Log log = LogFactory.getLog(InicializacionAplicacionBean.class);
	
	private ProcesosActivosService procesosActivosManejador;
	
	@Override
    public void onApplicationEvent(ApplicationEvent event) {
		try {
	        if (event instanceof ContextRefreshedEvent) {
//	            ApplicationContext applicationContext = ((ContextRefreshedEvent) event).getApplicationContext();
	        
	        	procesosActivosManejador.ejecutarInicualizacion();
	        }
		} catch (ProcesosException e) {
			log.error("La inicialización de procesos activos falló");
			e.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
		}
    }

	public void setProcesosActivosManejador(ProcesosActivosService procesosActivosManejador) {
		this.procesosActivosManejador = procesosActivosManejador;
	}
	
}
