package finanmadrid.crones;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.dominio.procesos.renovacionSeguros.RenovacionesSegurosService;
import finanmadrid.dominio.seguros.ConstantesSeguros.TipoRenovacion;
import finanmadrid.persistencia.pojo.SqlConsultaRangosNivelada;
import finanmadrid.persistencia.servicios.FilterService;

public class RenovadorSegurosCron {
	private static Log log = LogFactory.getLog(RenovadorSegurosCron.class);

	private FilterService filterService;
	private RenovacionesSegurosService renovacionesSegurosManejador;


	public void renovador() {
		try {
//			List<SqlConsultaRangosNivelada> listaCandidatosVida = renovacionesSegurosManejador.consultaRangosRenovacionNiveladaCandidatosVida();
//			if(!listaCandidatosVida.isEmpty()) {
//				renovacionesSegurosManejador.ejecutarRenovacionNiveladaVida(null,null,listaCandidatosVida,TipoRenovacion.NORMAL);	
//			}
//			
//			List<SqlConsultaRangosNivelada> listaCandidatosAuto = renovacionesSegurosManejador.consultaRangosRenovacionNiveladaCandidatosAuto();
//			if(!listaCandidatosAuto.isEmpty()) {
//				 renovacionesSegurosManejador.ejecutarRenovacionNiveladaAuto(null,null,listaCandidatosAuto,TipoRenovacion.NORMAL);
//			}
		
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}	
	public void setRenovacionesSegurosManejador(RenovacionesSegurosService renovacionesSegurosManejador) {
		this.renovacionesSegurosManejador = renovacionesSegurosManejador;
	}
		

}