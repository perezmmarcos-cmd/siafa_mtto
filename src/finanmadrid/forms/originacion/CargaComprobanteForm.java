package finanmadrid.forms.originacion;

import org.apache.struts.upload.FormFile;

import finanmadrid.forms.BaseForm;


@SuppressWarnings("serial")
public class CargaComprobanteForm extends BaseForm {
	
	private Long idOper;
	private Long idProsOper;
	
	private String contrato;
	private String cliente;
	private String oficina;
	
	
	private FormFile file;
	private String ext;	
	
	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	private boolean guardarExito;

	public String getContrato() {
		return contrato;
	}

	public void setContrato(String contrato) {
		this.contrato = contrato;
	}

	public String getCliente() {
		return cliente;
	}

	public void setCliente(String cliente) {
		this.cliente = cliente;
	}

	public String getOficina() {
		return oficina;
	}

	public void setOficina(String oficina) {
		this.oficina = oficina;
	}

	public Long getIdProsOper() {
		return idProsOper;
	}

	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}

	public FormFile getFile() {
		return file;
	}

	public void setFile(FormFile file) {
		this.file = file;
	}

	public String getExt() {
		return ext;
	}

	public void setExt(String ext) {
		this.ext = ext;
	}

	public boolean isGuardarExito() {
		return guardarExito;
	}

	public void setGuardarExito(boolean guardarExito) {
		this.guardarExito = guardarExito;
	}

	
}
