package finanmadrid.forms.contabilidad;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.pojo.FmatfTSCI;

@SuppressWarnings("serial")
public class ConsultaLayoutSciForm extends BaseForm{
	private Long   idBitacoraSciParametro;
	private List<FmatfTSCI> lstBitacoraSci;
	private String mensajeExito;

	public List<FmatfTSCI> getLstBitacoraSci() {
		if(lstBitacoraSci == null){
			lstBitacoraSci = new ArrayList<FmatfTSCI>();
		}
		return lstBitacoraSci;
	}

	public void setLstBitacoraSci(List<FmatfTSCI> lstBitacoraSci) {
		this.lstBitacoraSci = lstBitacoraSci;
	}

	public Long getIdBitacoraSciParametro() {
		return idBitacoraSciParametro;
	}

	public void setIdBitacoraSciParametro(Long idBitacoraSciParametro) {
		this.idBitacoraSciParametro = idBitacoraSciParametro;
	}

	public String getMensajeExito() {
		return mensajeExito;
	}

	public void setMensajeExito(String mensajeExito) {
		this.mensajeExito = mensajeExito;
	}

	
}
