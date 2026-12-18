/*
 * AperturaConsulta.java
 *
 * Created on 18 de junio de 2007, 11:25 AM
 */

package finanmadrid.forms.apertura.consultas;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.beans.autorizaciones.PrescriptorBean;
import finanmadrid.beans.autorizaciones.SolicitudBean;
import finanmadrid.beans.cliente.ClienteBean;
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.Paginador;
import finanmadrid.persistencia.pojo.SqlAperturaConsulta;

/**
 * 
 * @author rlezama
 * @version rgh 240608
 */

public class AperturaConsultaForm extends BaseForm {
	private static final long serialVersionUID = 1L;

	private SolicitudBean solicitud = new SolicitudBean();
	private PrescriptorBean prescriptor = new PrescriptorBean();
	private ClienteBean cliente = new ClienteBean();
	private Boolean modificable = false;
	private boolean restructurarImpreso = false;

	private Paginador paginadorConsulta = new Paginador("d-16544-p");
	private List<SqlAperturaConsulta> solicitudesList = new ArrayList<SqlAperturaConsulta>();

	private List<ClaveDescripcion> listTipoPersona = new ArrayList<ClaveDescripcion>();
	private List<ClaveDescripcion> listEstatus = new ArrayList<ClaveDescripcion>();

	private String mensajeReestrctura;
	private String mensajeBlockP;
	private String mensajeBlockEspejo;
	
	
	public void resetValues() {
		this.modificable = false;
		this.solicitud = new SolicitudBean();
		this.prescriptor = new PrescriptorBean();
		this.cliente = new ClienteBean();
		this.listTipoPersona = new ArrayList<ClaveDescripcion>();
		this.listEstatus = new ArrayList<ClaveDescripcion>();
		this.solicitudesList = new ArrayList<SqlAperturaConsulta>();
	}
	
	public String getMensajeBlockEspejo() {
		return mensajeBlockEspejo;
	}

	public void setMensajeBlockEspejo(String mensajeBlockEspejo) {
		this.mensajeBlockEspejo = mensajeBlockEspejo;
	}

	public String getMensajeBlockP() {
		return mensajeBlockP;
	}

	public void setMensajeBlockP(String mensajeBlockP) {
		this.mensajeBlockP = mensajeBlockP;
	}

	public String getMensajeReestrctura() {
		return mensajeReestrctura;
	}

	public void setMensajeReestrctura(String mensajeReestrctura) {
		this.mensajeReestrctura = mensajeReestrctura;
	}





	public Boolean getModificable() {
		return modificable;
	}

	public void setModificable(Boolean modificable) {
		this.modificable = modificable;
	}

	public SolicitudBean getSolicitud() {
		return solicitud;
	}

	public void setSolicitud(SolicitudBean solicitud) {
		this.solicitud = solicitud;
	}

	public PrescriptorBean getPrescriptor() {
		return prescriptor;
	}

	public void setPrescriptor(PrescriptorBean prescriptor) {
		this.prescriptor = prescriptor;
	}

	public ClienteBean getCliente() {
		return cliente;
	}

	public void setCliente(ClienteBean cliente) {
		this.cliente = cliente;
	}

	public List<ClaveDescripcion> getListTipoPersona() {
		return listTipoPersona;
	}

	public void setListTipoPersona(List<ClaveDescripcion> listTipoPersona) {
		this.listTipoPersona = listTipoPersona;
	}

	public List<ClaveDescripcion> getListEstatus() {
		return listEstatus;
	}

	public void setListEstatus(List<ClaveDescripcion> listEstatus) {
		this.listEstatus = listEstatus;
	}

	public List<SqlAperturaConsulta> getSolicitudesList() {
		return solicitudesList;
	}

	public void setSolicitudesList(List<SqlAperturaConsulta> solicitudesList) {
		this.solicitudesList = solicitudesList;
	}

	public boolean isRestructurarImpreso() {
		return restructurarImpreso;
	}

	public void setRestructurarImpreso(boolean restructurarImpreso) {
		this.restructurarImpreso = restructurarImpreso;
	}

	public Paginador getPaginadorConsulta() {
		return paginadorConsulta;
	}

	public void setPaginadorConsulta(Paginador paginadorConsulta) {
		this.paginadorConsulta = paginadorConsulta;
	}

}
