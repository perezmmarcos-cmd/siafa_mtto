package finanmadrid.forms.calidad;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.pojo.SqlConsultaIne;

public class CalidadIneForm extends BaseForm {
	private static final long serialVersionUID = 1L;

	private Long comboDocumentos;
	private List<ClaveDescripcion>listaDocumentos;
	private boolean banderaColorCoincidenciasIdenti;
	private String numeroIdentificacionF;
	private Long idProsOper;
	private List<SqlConsultaIne> listaIne;
	
	public List<SqlConsultaIne> getListaIne() {
		if(listaIne  == null){
			listaIne = new ArrayList<SqlConsultaIne>();
		}
		return listaIne;
	}

	public void setListaIne(List<SqlConsultaIne> listaIne) {
		this.listaIne = listaIne;
	}
	
	
	public Long getComboDocumentos() {
		return comboDocumentos;
	}
	public void setComboDocumentos(Long comboDocumentos) {
		this.comboDocumentos = comboDocumentos;
	}
	public List<ClaveDescripcion> getListaDocumentos() {
		if(listaDocumentos == null){
			listaDocumentos = new ArrayList<ClaveDescripcion>();
		}
		return listaDocumentos;
	}
	public void setListaDocumentos(List<ClaveDescripcion> listaDocumentos) {
		this.listaDocumentos = listaDocumentos;
	}
	public boolean isBanderaColorCoincidenciasIdenti() {
		return banderaColorCoincidenciasIdenti;
	}
	public void setBanderaColorCoincidenciasIdenti(
			boolean banderaColorCoincidenciasIdenti) {
		this.banderaColorCoincidenciasIdenti = banderaColorCoincidenciasIdenti;
	}
	public String getNumeroIdentificacionF() {
		return numeroIdentificacionF;
	}
	public void setNumeroIdentificacionF(String numeroIdentificacionF) {
		this.numeroIdentificacionF = numeroIdentificacionF;
	}
	public Long getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}

}