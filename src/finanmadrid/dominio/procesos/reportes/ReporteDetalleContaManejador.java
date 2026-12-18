package finanmadrid.dominio.procesos.reportes;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.reportes.ReporteDetalleContaSqlFilter;
import finanmadrid.persistencia.pojo.reportes.ReporteDetalleConta;
import finanmadrid.persistencia.servicios.FilterService;

@SuppressWarnings("unchecked")
public class ReporteDetalleContaManejador extends SiafaManejador implements ReporteDetalleContaService  {
	private static Log log = LogFactory.getLog(ReporteDetalleContaManejador.class);
	private FilterService filterService;
//	CatManejador catManejador = new CatManejador();

	@Override
	public List<ReporteDetalleConta> generaReporte(String periodo, String idOperaciones) throws FinanMadridException {
		try {
			Long idPeriodo = Long.parseLong(periodo);
			ReporteDetalleContaSqlFilter filterNR = new ReporteDetalleContaSqlFilter(idPeriodo, idOperaciones); 
			List <ReporteDetalleConta> lista = (List<ReporteDetalleConta>) filterService.findBySqlFilter(filterNR);
			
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
