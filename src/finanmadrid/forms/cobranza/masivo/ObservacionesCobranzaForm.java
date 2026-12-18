package finanmadrid.forms.cobranza.masivo;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.pojo.VwObservaciones;

public class ObservacionesCobranzaForm extends BaseForm {
	private static final long serialVersionUID = 1L;
	private Long idProsOper;
	private String txtObservacion;
	private List<VwObservaciones> observacionesList = new ArrayList<VwObservaciones>();
	private String guardarNota;
	private List<VwObservaciones> notasList = new ArrayList<VwObservaciones>();
	
	
	public List<VwObservaciones> getNotasList() {
		if(notasList==null){
			notasList = new ArrayList<VwObservaciones>();
		}
		return notasList;
	}
	public void setNotasList(List<VwObservaciones> notasList) {
		this.notasList = notasList;
	}
	public String getGuardarNota() {
		return guardarNota;
	}
	public void setGuardarNota(String guardarNota) {
		this.guardarNota = guardarNota;
	}
	public List<VwObservaciones> getObservacionesList() {
		return observacionesList;
	}
	public void setObservacionesList(List<VwObservaciones> observacionesList) {
		this.observacionesList = observacionesList;
	}
	public Long getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}
	public String getTxtObservacion() {
		return txtObservacion;
	}
	public void setTxtObservacion(String txtObservacion) {
		this.txtObservacion = txtObservacion;
	}

}