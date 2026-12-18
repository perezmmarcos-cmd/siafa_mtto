package finanmadrid.dominio.contabilidad;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.HqlFilter;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.contabilidad.InteresProvisionadoHqlFilter;
import finanmadrid.persistencia.pojo.SqlProvisionIntereses;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * @author amarroqu
 * 
 */
public class ConsultasContabilidadManejador extends SiafaManejador implements ConsultasContabilidadService {

	private static Log log = LogFactory.getLog(ConsultasContabilidadManejador.class);
	
	private FilterService filterService;

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.contabilidad.ConsultasContabilidadService#consultarSaldoInteres(java.lang.Long, java.lang.Long)
	 */
	@Override
	public SqlProvisionIntereses consultarSaldoInteres(Long idOper, Long numeroRecibo) throws FinanMadridException {
		log.debug("Consultando saldo de interes...");
		try {
			
			HqlFilter  hqlfilter =  new InteresProvisionadoHqlFilter(idOper, numeroRecibo);
			hqlfilter.setUniqueOperation(UniqueOperation.singleProjection());
			SqlProvisionIntereses sqlProvisionIntereses = (SqlProvisionIntereses) filterService.getUniqueResultByHqlFilter(hqlfilter);
			return sqlProvisionIntereses;
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al consultar saldo de interes"); 
		}
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
	

	
}
