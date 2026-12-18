package finanmadrid.forms.catalogos.tarifas;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.constantes.ReportesConstantes.PantallasReportes;
import finanmadrid.persistencia.pojo.PlazosMaximos;

/**
 * 
 * @author AMARROQUIN
 * @since 20170914
 * 
 */
@SuppressWarnings("serial")
public class TarifaPlazosForm extends TarifaForm {

	{
		setCveSubPantalla(PantallasReportes.SUBMENU_TARIFAS.getClave());
		setCvePantallaActiva(PantallasReportes.PLAZOS_MAXIMOS.getClave());
	}
	
	private Long idTipoAutoTarifa;
	
	private List<PlazosMaximos> plazosList = new ArrayList<PlazosMaximos>();
	private List<ClaveDescripcion> lstPlazos = new ArrayList<ClaveDescripcion>();
	private List<String> lstPlazoInicial = new ArrayList<String>();
	private List<String> lstPlazoFinal = new ArrayList<String>();
	
	
	public Long getIdTipoAutoTarifa() {
		return idTipoAutoTarifa;
	}

	public void setIdTipoAutoTarifa(Long idTipoAutoTarifa) {
		this.idTipoAutoTarifa = idTipoAutoTarifa;
	}

	public List<PlazosMaximos> getPlazosList() {
		return plazosList;
	}

	public void setPlazosList(List<PlazosMaximos> plazosList) {
		this.plazosList = plazosList;
	}

	public List<ClaveDescripcion> getLstPlazos() {
		return lstPlazos;
	}

	public void setLstPlazos(List<ClaveDescripcion> lstPlazos) {
		this.lstPlazos = lstPlazos;
	}

	public List<String> getLstPlazoInicial() {
		return lstPlazoInicial;
	}

	public void setLstPlazoInicial(List<String> lstPlazoInicial) {
		this.lstPlazoInicial = lstPlazoInicial;
	}

	public List<String> getLstPlazoFinal() {
		return lstPlazoFinal;
	}

	public void setLstPlazoFinal(List<String> lstPlazoFinal) {
		this.lstPlazoFinal = lstPlazoFinal;
	}

}
