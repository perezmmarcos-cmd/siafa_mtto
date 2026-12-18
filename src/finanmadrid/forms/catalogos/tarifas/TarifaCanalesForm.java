package finanmadrid.forms.catalogos.tarifas;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.constantes.ReportesConstantes.PantallasReportes;

/**
 * 
 * @author AMARROQUIN
 * @since 20170913
 *
 */
@SuppressWarnings("serial")
public class TarifaCanalesForm extends TarifaForm {
	{
		setCveSubPantalla(PantallasReportes.SUBMENU_TARIFAS.getClave());
		setCvePantallaActiva(PantallasReportes.TARIFA_CANALES.getClave());
	}
	
	private Long[] canalesDisponibles;
	private Long[] canalesAsignadas;
	private List<ClaveDescripcion> canalesDisponiblesList = new ArrayList<ClaveDescripcion>();			 
	private List<ClaveDescripcion> canalesAsignadasList = new ArrayList<ClaveDescripcion>();		 
		

	public Long[] getCanalesDisponibles() {
		return canalesDisponibles;
	}

	public void setCanalesDisponibles(Long[] canalesDisponibles) {
		this.canalesDisponibles = canalesDisponibles;
	}

	public Long[] getCanalesAsignadas() {
		return canalesAsignadas;
	}

	public void setCanalesAsignadas(Long[] canalesAsignadas) {
		this.canalesAsignadas = canalesAsignadas;
	}

	public List<ClaveDescripcion> getCanalesDisponiblesList() {
		return canalesDisponiblesList;
	}

	public void setCanalesDisponiblesList(List<ClaveDescripcion> canalesDisponiblesList) {
		this.canalesDisponiblesList = canalesDisponiblesList;
	}

	public List<ClaveDescripcion> getCanalesAsignadasList() {
		return canalesAsignadasList;
	}

	public void setCanalesAsignadasList(List<ClaveDescripcion> canalesAsignadasList) {
		this.canalesAsignadasList = canalesAsignadasList;
	}


}
