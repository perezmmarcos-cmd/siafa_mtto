package finanmadrid.dominio.autorizaciones.detalleSolicitud.morales;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.solicitante.pm.ReferenciasComercialesPMSqlFilter;
import finanmadrid.persistencia.pojo.SqlRefComerciales;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * 
 * @author AMARROQUIN
 *
 */
@SuppressWarnings("unchecked")
public class RefComercialesManejador extends SiafaManejador implements RefComercialesService{
	private static Log log = LogFactory.getLog(RefComercialesManejador.class);
	
	private FilterService filterService;
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.autorizaciones.detalleSolicitud.morales.RefComercialesService#consultaRefComerciales(java.lang.Long)
	 */
	@Override
	public List<SqlRefComerciales> consultaRefComerciales(final Long idProsOper) throws FinanMadridException {
		log.debug("Consultando referencias comerciales...");
		try {
			ReferenciasComercialesPMSqlFilter sqlFilter = new ReferenciasComercialesPMSqlFilter(idProsOper);
			return (List<SqlRefComerciales>) filterService.findBySqlFilter(sqlFilter);	
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error al consultar referencias comerciales");
		}
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

}
