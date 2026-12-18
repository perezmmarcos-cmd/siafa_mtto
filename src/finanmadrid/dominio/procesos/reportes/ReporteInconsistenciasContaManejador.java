package finanmadrid.dominio.procesos.reportes;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.reportes.ReporteInconsistenciasContaSqlFilter;
import finanmadrid.persistencia.pojo.reportes.ReporteInconsistenciasConta;
import finanmadrid.persistencia.servicios.FilterService;

@SuppressWarnings("unchecked")
public class ReporteInconsistenciasContaManejador extends SiafaManejador implements ReporteInconsistenciasContaService  {
	private static Log log = LogFactory.getLog(ReporteInconsistenciasContaManejador.class);
	private FilterService filterService;
//	CatManejador catManejador = new CatManejador();

	@Override
	public List<ReporteInconsistenciasConta> generaReporte(String periodo, Long[] propietario) throws FinanMadridException {
		try {
			Long idPeriodo = Long.parseLong(periodo);
			ReporteInconsistenciasContaSqlFilter filterNR = new ReporteInconsistenciasContaSqlFilter(idPeriodo, propietario); 
			List <ReporteInconsistenciasConta> lista = (List<ReporteInconsistenciasConta>) filterService.findBySqlFilter(filterNR);
			
			return lista;
			
		} catch (Exception e) {
			log.error(e);
			throw new FinanMadridException("");
		}
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
}
