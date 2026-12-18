package finanmadrid.forms.autorizaciones.detalleSolicitud;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.persistencia.pojo.CatDocumentos;
import finanmadrid.persistencia.pojo.ObservacionOperaciones;
import finanmadrid.persistencia.pojo.SqlObservacionPerfil;
import finanmadrid.persistencia.pojo.VwConsultaAvales;
import finanmadrid.persistencia.pojo.VwProsDeposDom;
/**
 * 
 * @author flagunas
 *
 */
public class ObservacionesForm extends DetalleSolicitudForm {

	private static final long serialVersionUID = 1L;
	
	private List<CatDocumentos> documentosTitular;
	private List<CatDocumentos> documentosAval;
	private VwConsultaAvales aval;
	private VwProsDeposDom depositario;
	private List<ObservacionOperaciones> observaciones;
	private List<SqlObservacionPerfil> observacionesPerfil;
	private String observacionRegistrada;
	private boolean mensajeAutorizacionDenegada = false;
	private String nota;
	private List<SqlObservacionPerfil> observacionesPerfilNotas;
	private List<ClaveDescripcion> fmatfCatNotasPendientesList;
	private Long[] comboPendientes;
	private Long idProsOper;
	
	public Long[] getComboPendientes() {
		return comboPendientes;
	}

	public void setComboPendientes(Long[] comboPendientes) {
		this.comboPendientes = comboPendientes;
	}

	public List<ClaveDescripcion> getFmatfCatNotasPendientesList() {
		if(fmatfCatNotasPendientesList == null){
			fmatfCatNotasPendientesList = new ArrayList<ClaveDescripcion>();
		}
		return fmatfCatNotasPendientesList;
	}

	public void setFmatfCatNotasPendientesList(
			List<ClaveDescripcion> fmatfCatNotasPendientesList) {
		this.fmatfCatNotasPendientesList = fmatfCatNotasPendientesList;
	}

	public Long getIdProsOper() {
		return idProsOper;
	}

	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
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

	public String getNota() {
		return nota;
	}

	public void setNota(String nota) {
		this.nota = nota;
	}

	public void reset(){
		documentosTitular = new ArrayList<CatDocumentos>();
		documentosAval = new ArrayList<CatDocumentos>();
		depositario = new VwProsDeposDom();
		observaciones = new ArrayList<ObservacionOperaciones>();
		observacionesPerfil = new ArrayList<SqlObservacionPerfil>();
		aval = new VwConsultaAvales();
	}
	
	public List<CatDocumentos> getDocumentosTitular() {
		if (documentosTitular == null){
			documentosTitular = new ArrayList<CatDocumentos>();
		}
		return documentosTitular;
	}

	public void setDocumentosTitular(List<CatDocumentos> documentosTitular) {
		this.documentosTitular = documentosTitular;
	}

	public List<CatDocumentos> getDocumentosAval() {
		if (documentosAval == null){
			documentosAval = new ArrayList<CatDocumentos>();
		}
		return documentosAval;
	}

	public void setDocumentosAval(List<CatDocumentos> documentosAval) {
		this.documentosAval = documentosAval;
	}

	public VwProsDeposDom getDepositario() {
		if (depositario == null){
			depositario = new VwProsDeposDom();
		}
		return depositario;
	}

	public void setDepositario(VwProsDeposDom depositario) {
		this.depositario = depositario;
	}

	public List<ObservacionOperaciones> getObservaciones() {
		if (observaciones == null){
			observaciones = new ArrayList<ObservacionOperaciones>();
		}
		return observaciones;
	}

	public void setObservaciones(List<ObservacionOperaciones> observaciones) {
		this.observaciones = observaciones;
	}

	public List<SqlObservacionPerfil> getObservacionesPerfil() {
		if(observacionesPerfil == null){
			observacionesPerfil = new ArrayList<SqlObservacionPerfil>();
		}
		return observacionesPerfil;
	}

	public void setObservacionesPerfil(List<SqlObservacionPerfil> observacionesPerfil) {
		this.observacionesPerfil = observacionesPerfil;
	}

	public VwConsultaAvales getAval() {
		if (aval == null){
			aval = new VwConsultaAvales();
		}
		return aval;
	}

	public void setAval(VwConsultaAvales aval) {
		this.aval = aval;
	}

	public String getObservacionRegistrada() {
		return observacionRegistrada;
	}

	public void setObservacionRegistrada(String observacionRegistrada) {
		this.observacionRegistrada = observacionRegistrada;
	}

	public boolean isMensajeAutorizacionDenegada() {
		return mensajeAutorizacionDenegada;
	}

	public void setMensajeAutorizacionDenegada(boolean mensajeAutorizacionDenegada) {
		this.mensajeAutorizacionDenegada = mensajeAutorizacionDenegada;
	}
	
}
