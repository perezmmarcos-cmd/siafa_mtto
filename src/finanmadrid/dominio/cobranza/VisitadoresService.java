package finanmadrid.dominio.cobranza;

import finanmadrid.dominio.SiafaService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.forms.cobranza.VisitadoresForm;

public interface VisitadoresService extends SiafaService {

	public void reloadCombos(VisitadoresForm visitadoresForm)throws FinanMadridException;
	public void guardarAsignacionVisitadores(VisitadoresForm visitadoresForm)throws FinanMadridException;
}
