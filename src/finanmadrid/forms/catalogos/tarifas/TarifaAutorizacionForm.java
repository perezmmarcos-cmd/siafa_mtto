package finanmadrid.forms.catalogos.tarifas;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.constantes.ReportesConstantes.PantallasReportes;

/**
 * 
 * @author AMARROQUIN
 * @since 20170912
 * 
 */
@SuppressWarnings("serial")
public class TarifaAutorizacionForm extends TarifaForm {

	{
		setCveSubPantalla(PantallasReportes.SUBMENU_TARIFAS.getClave());
		setCvePantallaActiva(PantallasReportes.TARIFA_AUTORIZACION.getClave());
	}
	
	private String usuario;
	private String contrasenia;
	
	private Long idEstatusBoton;
	
	private Long idEstatusTarifa;
	private List<ClaveDescripcion> estatusList = new ArrayList<ClaveDescripcion>();

	
	public String getUsuario() {
		return usuario;
	}

	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}

	public String getContrasenia() {
		return contrasenia;
	}

	public void setContrasenia(String contrasenia) {
		this.contrasenia = contrasenia;
	}

	public Long getIdEstatusTarifa() {
		return idEstatusTarifa;
	}

	public void setIdEstatusTarifa(Long idEstatusTarifa) {
		this.idEstatusTarifa = idEstatusTarifa;
	}

	public List<ClaveDescripcion> getEstatusList() {
		return estatusList;
	}

	public void setEstatusList(List<ClaveDescripcion> estatusList) {
		this.estatusList = estatusList;
	}

	public Long getIdEstatusBoton() {
		return idEstatusBoton;
	}

	public void setIdEstatusBoton(Long idEstatusBoton) {
		this.idEstatusBoton = idEstatusBoton;
	}

}
