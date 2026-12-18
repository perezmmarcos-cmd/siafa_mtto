package finanmadrid.forms.catalogos.tarifas;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.constantes.ReportesConstantes.PantallasReportes;
import finanmadrid.persistencia.pojo.tarifas.SqlCondicionesTarifa;

/**
 * 
 * @author AMARROQUIN
 * @since 20170927
 * 
 */
@SuppressWarnings("serial")
public class TarifaCondicionesForm extends TarifaForm {

	{
		setCveSubPantalla(PantallasReportes.SUBMENU_TARIFAS.getClave());
		setCvePantallaActiva(PantallasReportes.TARIFA_CONDICIONES.getClave());
	}
	
	
	private List<SqlCondicionesTarifa> condicionesList = new ArrayList<SqlCondicionesTarifa>();


	public List<SqlCondicionesTarifa> getCondicionesList() {
		return condicionesList;
	}

	public void setCondicionesList(List<SqlCondicionesTarifa> condicionesList) {
		this.condicionesList = condicionesList;
	}

}
