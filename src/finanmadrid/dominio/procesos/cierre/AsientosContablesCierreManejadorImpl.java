package finanmadrid.dominio.procesos.cierre;

import finanmadrid.dominio.SiafaManejador;
import finanmadrid.persistencia.DAO.AsientosContablesDAO;
import finanmadrid.persistencia.servicios.FilterService;

public class AsientosContablesCierreManejadorImpl  extends SiafaManejador  implements AsientosContablesCierre
{
	private AsientosContablesDAO asientosContablesDAO= new AsientosContablesDAO();
	private FilterService filterService;

	public String getPeriodoActual(){
		return asientosContablesDAO.getPeriodoActual();
	}

	public FilterService getFilterService() {
		return filterService;
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

    public AsientosContablesDAO getAsientosContablesDAO() {
		return asientosContablesDAO;
	}

	public void setAsientosContablesDAO(AsientosContablesDAO asientosContablesDAO) {
		this.asientosContablesDAO = asientosContablesDAO;
	}
}
