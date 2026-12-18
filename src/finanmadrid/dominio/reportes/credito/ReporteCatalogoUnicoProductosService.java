package finanmadrid.dominio.reportes.credito;

import java.util.List;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.SqlProductosBaseOperativa;
import finanmadrid.persistencia.pojo.SqlProductosCreditosNoRevolventes;
import finanmadrid.persistencia.pojo.SqlProductosGeneral;

/**
 * 
 * @author MCHAVEZ 
 * @since 19/Ene/2018
 * @version 1.0
 * 
 */

public interface ReporteCatalogoUnicoProductosService {

	public List<SqlProductosGeneral> lstProductosGeneral (Long idPeriodo) throws FinanMadridException;
	
	public List<SqlProductosCreditosNoRevolventes> lstProductosCreditosNoRevolventes (Long idPeriodo) throws FinanMadridException;
	
	public List<SqlProductosBaseOperativa> lstProductosBaseOperativa (Long idPeriodo) throws FinanMadridException;
	
}
