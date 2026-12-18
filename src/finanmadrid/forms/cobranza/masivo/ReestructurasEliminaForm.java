package finanmadrid.forms.cobranza.masivo;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.forms.apertura.pfisicas.InfLaboralForm;
import finanmadrid.persistencia.pojo.SqlReestructurasElimina;

@SuppressWarnings("serial")
public class ReestructurasEliminaForm extends InfLaboralForm   {
	
	private String mensajeCobranza;
	private List<SqlReestructurasElimina> listaCandidatosCobranza;
	private Long idOperViejoEliminar;
	
	public String getMensajeCobranza() {
		return mensajeCobranza;
	}
	public void setMensajeCobranza(String mensajeCobranza) {
		this.mensajeCobranza = mensajeCobranza;
	}
	public List<SqlReestructurasElimina> getListaCandidatosCobranza() {
		if(listaCandidatosCobranza == null){
			listaCandidatosCobranza =  new ArrayList<SqlReestructurasElimina>();
		}
		return listaCandidatosCobranza;
	}
	public void setListaCandidatosCobranza(
			List<SqlReestructurasElimina> listaCandidatosCobranza) {
		this.listaCandidatosCobranza = listaCandidatosCobranza;
	}
	public Long getIdOperViejoEliminar() {
		return idOperViejoEliminar;
	}
	public void setIdOperViejoEliminar(Long idOperViejoEliminar) {
		this.idOperViejoEliminar = idOperViejoEliminar;
	}
	
	
}
