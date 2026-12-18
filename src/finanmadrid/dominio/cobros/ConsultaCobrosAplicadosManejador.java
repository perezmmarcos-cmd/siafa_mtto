package finanmadrid.dominio.cobros;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.HqlFilter;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.cobros.DatosOperacionCobroHqlFilter;
import finanmadrid.persistencia.pojo.cobros.SqlDatosOperacionCobro;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * 
 * @version 2.0 20140423 - Reingenieria parcial
 * @author AMARROQUIN
 *
 */
@SuppressWarnings("unchecked")
public class ConsultaCobrosAplicadosManejador extends SiafaManejador implements ConsultaCobrosAplicadosService {
	
	private static Log log = LogFactory.getLog(ConsultaCobrosAplicadosManejador.class);
	
	private CargaCobrosService cargaCobrosManejador;
	private FilterService filterService;
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobros.ConsultaCobrosService#consultarDatosOperacion(java.lang.Long)
	 */
	@Override
	public SqlDatosOperacionCobro consultarDispersionCobranza(final Long idOper) throws FinanMadridException {
		log.debug("Consultando datos operacion para aplicar cobro...");
		try {
			HqlFilter hqlfilter  = new DatosOperacionCobroHqlFilter(idOper);
			hqlfilter.setUniqueOperation(UniqueOperation.single());
			SqlDatosOperacionCobro datosOperacion = (SqlDatosOperacionCobro) filterService.getUniqueResultByHqlFilter(hqlfilter);
			return datosOperacion;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general","Al consultar datos operacion para aplicar cobro");
		}
		
	}
	
	
	
	

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
	
}
