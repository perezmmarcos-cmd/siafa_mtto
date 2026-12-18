package finanmadrid.forms.seguros;

import java.util.List;

import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.pojo.seguros.FmatfTtrazaServiciosSeguros;

public class ConsultarTrazasSegurosForm extends BaseForm {
	private static final long serialVersionUID = 1L;
	
	private Long idProsOper;
	private String fechaInicio;
	private String fechaFinal;
	
	private String trazaEntrada;
	private String trazaSalida;
	private String trazaSalidaComplemento;
	
	private List<FmatfTtrazaServiciosSeguros> listaFmatfTtrazaServiciosSeguros;
	private String mensajeExito;
	private Long comboTipoTraza;
	
	public Long getComboTipoTraza() {
		return comboTipoTraza;
	}

	public void setComboTipoTraza(Long comboTipoTraza) {
		this.comboTipoTraza = comboTipoTraza;
	}

	public Long getIdProsOper() {
		return idProsOper;
	}

	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}

	public String getFechaInicio() {
		return fechaInicio;
	}

	public void setFechaInicio(String fechaInicio) {
		this.fechaInicio = fechaInicio;
	}

	public String getFechaFinal() {
		return fechaFinal;
	}

	public void setFechaFinal(String fechaFinal) {
		this.fechaFinal = fechaFinal;
	}

	public String getTrazaEntrada() {
		return trazaEntrada;
	}

	public void setTrazaEntrada(String trazaEntrada) {
		this.trazaEntrada = trazaEntrada;
	}

	public String getTrazaSalida() {
		return trazaSalida;
	}

	public void setTrazaSalida(String trazaSalida) {
		this.trazaSalida = trazaSalida;
	}

	public String getTrazaSalidaComplemento() {
		return trazaSalidaComplemento;
	}

	public void setTrazaSalidaComplemento(String trazaSalidaComplemento) {
		this.trazaSalidaComplemento = trazaSalidaComplemento;
	}

	public List<FmatfTtrazaServiciosSeguros> getListaFmatfTtrazaServiciosSeguros() {
		return listaFmatfTtrazaServiciosSeguros;
	}

	public void setListaFmatfTtrazaServiciosSeguros(List<FmatfTtrazaServiciosSeguros> listaFmatfTtrazaServiciosSeguros) {
		this.listaFmatfTtrazaServiciosSeguros = listaFmatfTtrazaServiciosSeguros;
	}

	public String getMensajeExito() {
		return mensajeExito;
	}

	public void setMensajeExito(String mensajeExito) {
		this.mensajeExito = mensajeExito;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	
	
	
	
	
}
