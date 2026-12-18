package finanmadrid.forms.cobranza.masivo;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.forms.BaseForm;

@SuppressWarnings("serial")
public class CobranzaAutorizacionForm extends BaseForm   {
	
	private String idProsOper = "";
	private String solicitudNuevo;
	private String estatus;
	private Long   comboEstatus;
	private List<ClaveDescripcion> listaEstatus = new ArrayList<ClaveDescripcion>();
	private String mensajeAutorizacion;
	private String password;
	private String usuario;
	
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getUsuario() {
		return usuario;
	}
	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}
	public String getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(String idProsOper) {
		this.idProsOper = idProsOper;
	}
	public String getSolicitudNuevo() {
		return solicitudNuevo;
	}
	public void setSolicitudNuevo(String solicitudNuevo) {
		this.solicitudNuevo = solicitudNuevo;
	}
	public String getEstatus() {
		return estatus;
	}
	public void setEstatus(String estatus) {
		this.estatus = estatus;
	}
	public Long getComboEstatus() {
		return comboEstatus;
	}
	public void setComboEstatus(Long comboEstatus) {
		this.comboEstatus = comboEstatus;
	}
	public List<ClaveDescripcion> getListaEstatus() {
		return listaEstatus;
	}
	public void setListaEstatus(List<ClaveDescripcion> listaEstatus) {
		this.listaEstatus = listaEstatus;
	}
	public String getMensajeAutorizacion() {
		return mensajeAutorizacion;
	}
	public void setMensajeAutorizacion(String mensajeAutorizacion) {
		this.mensajeAutorizacion = mensajeAutorizacion;
	}
	
	
}
