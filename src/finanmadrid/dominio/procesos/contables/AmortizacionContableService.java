package finanmadrid.dominio.procesos.contables;

import java.util.List;

import finanmadrid.dominio.SiafaService;
import finanmadrid.persistencia.pojo.SqlAmortizacionContable;


public interface AmortizacionContableService extends SiafaService
{
	/**
	 * @param 
	 * @return
	 */
	public abstract List<SqlAmortizacionContable> getAmortizacionContable(Long idOper);
	
}