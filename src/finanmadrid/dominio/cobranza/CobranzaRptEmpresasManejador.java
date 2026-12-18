package finanmadrid.dominio.cobranza;


import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.servicios.FilterService;


public class CobranzaRptEmpresasManejador extends SiafaManejador {
	private FilterService filterService;

	public int mkRptExcelEmpresas()
			throws FinanMadridException {
		

		
		return 0;
	}
	
	public FilterService getFilterService() {
		return filterService;
	}
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
	

}
