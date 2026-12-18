package finanmadrid.forms.originacion;

import finanmadrid.forms.BaseForm;


@SuppressWarnings("serial")
public class RegresoOperacionForm extends BaseForm {
	
	private Long idOper;
	private Long idProsOper;
	private Long idRechazo;
	
	
	private String contrato;
	private String cliente;
	private String oficina;
	
	private String comentarios;
	
	
	private boolean guardarExito;

	
	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	public Long getIdRechazo() {
		return idRechazo;
	}

	public void setIdRechazo(Long idRechazo) {
		this.idRechazo = idRechazo;
	}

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

	public String getComentarios() {
		return comentarios;
	}

	public void setComentarios(String comentarios) {
		this.comentarios = comentarios;
	}

	public boolean isGuardarExito() {
		return guardarExito;
	}

	public void setGuardarExito(boolean guardarExito) {
		this.guardarExito = guardarExito;
	}

	
}
