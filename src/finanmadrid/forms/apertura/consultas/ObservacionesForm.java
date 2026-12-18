package finanmadrid.forms.apertura.consultas;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.beans.autorizaciones.SolicitudBean;
import finanmadrid.beans.cliente.ClienteBean;
import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.pojo.SqlObservacionPerfil;
import finanmadrid.persistencia.pojo.VwObservaciones;

public class ObservacionesForm extends BaseForm {
	private static final long serialVersionUID = 1L;

	private SolicitudBean solicitud = new SolicitudBean();
	private ClienteBean cliente = new ClienteBean();
	
	private String txtObservacion;
	private List<VwObservaciones> observacionesList = new ArrayList<VwObservaciones>();
	private List<VwObservaciones> observacionesPendientesList = new ArrayList<VwObservaciones>();
	private Long idProsOper;
	private List<SqlObservacionPerfil> observacionesPerfilNotas;
	
	public List<VwObservaciones> getObservacionesPendientesList() {
		if(observacionesPendientesList==null){
			observacionesPendientesList = new ArrayList<VwObservaciones>();
		}
	return observacionesPendientesList;
	}

	public void setObservacionesPendientesList(
			List<VwObservaciones> observacionesPendientesList) {
		this.observacionesPendientesList = observacionesPendientesList;
	}

	public List<SqlObservacionPerfil> getObservacionesPerfilNotas() {
		if(observacionesPerfilNotas==null){
			observacionesPerfilNotas = new ArrayList<SqlObservacionPerfil>();
		}
		return observacionesPerfilNotas;
	}

	public void setObservacionesPerfilNotas(
			List<SqlObservacionPerfil> observacionesPerfilNotas) {
		this.observacionesPerfilNotas = observacionesPerfilNotas;
	}
	
	public Long getIdProsOper() {
		return idProsOper;
	}

	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}

	public void reset() {
		super.reset();
		this.solicitud = new SolicitudBean();
		this.cliente = new ClienteBean();
		this.txtObservacion = null;
		this.observacionesList = new ArrayList<VwObservaciones>();
	}
	
	public SolicitudBean getSolicitud() {
		return solicitud;
	}

	public void setSolicitud(SolicitudBean solicitud) {
		this.solicitud = solicitud;
	}

	public ClienteBean getCliente() {
		return cliente;
	}

	public void setCliente(ClienteBean cliente) {
		this.cliente = cliente;
	}

	public String getTxtObservacion() {
		return txtObservacion;
	}

	public void setTxtObservacion(String txtObservacion) {
		this.txtObservacion = txtObservacion;
	}

	public List<VwObservaciones> getObservacionesList() {
		if(observacionesList ==null){
			observacionesList = new ArrayList<VwObservaciones>();
		}
		return observacionesList;
	}

	public void setObservacionesList(List<VwObservaciones> observacionesList) {
		this.observacionesList = observacionesList;
	}

}
