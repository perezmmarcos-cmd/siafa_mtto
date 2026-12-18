package finanmadrid.forms.autorizaciones.detalleSolicitud;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.pojo.FmatFtBurosAutentFormaliza;

public class BuroFormalizadorForm extends BaseForm {
	
	private static final long serialVersionUID = 1L;

	private String mensajeExito;
	private Long   idProsOper;
	private List<FmatFtBurosAutentFormaliza> listaBurosAutenticadosForma;
	
	public BuroFormalizadorForm() {
		super();
	}

	public String getMensajeExito() {
		return mensajeExito;
	}

	public void setMensajeExito(String mensajeExito) {
		this.mensajeExito = mensajeExito;
	}

	public Long getIdProsOper() {
		return idProsOper;
	}

	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}

	public List<FmatFtBurosAutentFormaliza> getListaBurosAutenticadosForma() {
		if(listaBurosAutenticadosForma==null) {
			listaBurosAutenticadosForma = new ArrayList<FmatFtBurosAutentFormaliza>();
		}
		return listaBurosAutenticadosForma;
	}

	public void setListaBurosAutenticadosForma(List<FmatFtBurosAutentFormaliza> listaBurosAutenticadosForma) {
		this.listaBurosAutenticadosForma = listaBurosAutenticadosForma;
	}
	
}
