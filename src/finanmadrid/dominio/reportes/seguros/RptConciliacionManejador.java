package finanmadrid.dominio.reportes.seguros;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.reportes.RptConciliacionSegurosSqlFilter;
import finanmadrid.persistencia.pojo.reportes.RptConciliacionSeguros;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * @author MCHAVEZ
 * @since 11/09/2017
 *
 */
@SuppressWarnings("unchecked")
public class RptConciliacionManejador extends SiafaManejador implements RptConciliacionService {
	private static Log log = LogFactory.getLog(RptConciliacionManejador.class);
	
	private FilterService filterService;

	@Override
	public List<RptConciliacionSeguros> consultarConciliacionSeguros(Date fechaInicio, Date fechaFinal) throws FinanMadridException {
		log.debug("Consultando Conciliación de Seguros ");
		List<RptConciliacionSeguros> lista = new ArrayList<RptConciliacionSeguros>();
		try {
//			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.PORC_UDI_REPORTE_CONCILIA);
			
			if(fechaInicio != null && fechaFinal != null) {
				lista = (List<RptConciliacionSeguros>) filterService.findBySqlFilter(new RptConciliacionSegurosSqlFilter(fechaInicio, fechaFinal));				
			}else{
				lista = (List<RptConciliacionSeguros>) filterService.findBySqlFilter(new RptConciliacionSegurosSqlFilter());
			}

			return lista;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al generar reporte de Conciliación de Seguros ");
		}
	}
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

}
