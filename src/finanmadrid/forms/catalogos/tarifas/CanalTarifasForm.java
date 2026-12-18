package finanmadrid.forms.catalogos.tarifas;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.forms.catalogos.CatalogosSiafaForm;

/**
 * 
 * @author AMARROQUIN
 * @since 20170913
 *
 */
@SuppressWarnings("serial")
public class CanalTarifasForm extends CatalogosSiafaForm {

	private Long cboCanal;
	private Long[] tarifasDisponibles;
	private Long[] tarifasAsignadas;
	
	
	private List<ClaveDescripcion> tarifasDisponiblesList = new ArrayList<ClaveDescripcion>();			 
	private List<ClaveDescripcion> taifasAsignadasList = new ArrayList<ClaveDescripcion>();		 
	private List<ClaveDescripcion> canalesList = new ArrayList<ClaveDescripcion>();
	
	private Boolean guardarExito;

	public Long getCboCanal() {
		return cboCanal;
	}

	public void setCboCanal(Long cboCanal) {
		this.cboCanal = cboCanal;
	}

	public List<ClaveDescripcion> getTarifasDisponiblesList() {
		return tarifasDisponiblesList;
	}

	public void setTarifasDisponiblesList(List<ClaveDescripcion> tarifasDisponiblesList) {
		this.tarifasDisponiblesList = tarifasDisponiblesList;
	}

	public List<ClaveDescripcion> getTaifasAsignadasList() {
		return taifasAsignadasList;
	}

	public void setTaifasAsignadasList(List<ClaveDescripcion> taifasAsignadasList) {
		this.taifasAsignadasList = taifasAsignadasList;
	}

	public List<ClaveDescripcion> getCanalesList() {
		return canalesList;
	}

	public void setCanalesList(List<ClaveDescripcion> canalesList) {
		this.canalesList = canalesList;
	}

	public Boolean getGuardarExito() {
		return guardarExito;
	}

	public void setGuardarExito(Boolean guardarExito) {
		this.guardarExito = guardarExito;
	}

	public Long[] getTarifasDisponibles() {
		if (tarifasDisponibles == null){
			tarifasDisponibles = new Long[0];
		}
		return tarifasDisponibles;
	}

	public void setTarifasDisponibles(Long[] tarifasDisponibles) {
		this.tarifasDisponibles = tarifasDisponibles;
	}

	public Long[] getTarifasAsignadas() {
		if (tarifasAsignadas == null){
			tarifasAsignadas = new Long[0];
		}
		return tarifasAsignadas;
	}

	public void setTarifasAsignadas(Long[] tarifasAsignadas) {
		this.tarifasAsignadas = tarifasAsignadas;
	}

}
