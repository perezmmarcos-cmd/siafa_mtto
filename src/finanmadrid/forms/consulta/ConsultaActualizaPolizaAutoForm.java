package finanmadrid.forms.consulta;

import java.util.List;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.forms.BaseForm;

public class ConsultaActualizaPolizaAutoForm  extends BaseForm{
	private static final long serialVersionUID = 1L;
	
	private Long   idProsOper;
	private String fechaPolizaAuto;
	private String poliza;
	private String mensajeActualizaPolizaAuto;
	private String mensajeActualizaAseguradora;
	private String mensajeActualizaBroker;
	private String mensajeActualizaOrigen;
	
	private Long comboAseguradoras;		
	private Long comboOrigenExterno;
	private Long comboBrokerExterno;
	private List<ClaveDescripcion> listaBrokerExterno;
	private List<ClaveDescripcion> listaOrigenExterno;
	private List<ClaveDescripcion> listaAseguradoras;
	
	private Double primaNetaExterno;
	private Double ivaPrimaExterno;
	private Double derechoPolExterno;
	
	private String  origenBrokerAseguradoraParaInternos;
	private Boolean activaMensajeInternos;
	
	public String getMensajeActualizaAseguradora() {
		return mensajeActualizaAseguradora;
	}

	public void setMensajeActualizaAseguradora(String mensajeActualizaAseguradora) {
		this.mensajeActualizaAseguradora = mensajeActualizaAseguradora;
	}

	public String getMensajeActualizaBroker() {
		return mensajeActualizaBroker;
	}

	public void setMensajeActualizaBroker(String mensajeActualizaBroker) {
		this.mensajeActualizaBroker = mensajeActualizaBroker;
	}

	public String getMensajeActualizaOrigen() {
		return mensajeActualizaOrigen;
	}

	public void setMensajeActualizaOrigen(String mensajeActualizaOrigen) {
		this.mensajeActualizaOrigen = mensajeActualizaOrigen;
	}

	public Long getComboAseguradoras() {
		return comboAseguradoras;
	}

	public void setComboAseguradoras(Long comboAseguradoras) {
		this.comboAseguradoras = comboAseguradoras;
	}

	public Long getComboOrigenExterno() {
		return comboOrigenExterno;
	}

	public void setComboOrigenExterno(Long comboOrigenExterno) {
		this.comboOrigenExterno = comboOrigenExterno;
	}

	public Long getComboBrokerExterno() {
		return comboBrokerExterno;
	}

	public void setComboBrokerExterno(Long comboBrokerExterno) {
		this.comboBrokerExterno = comboBrokerExterno;
	}

	public List<ClaveDescripcion> getListaBrokerExterno() {
		return listaBrokerExterno;
	}

	public void setListaBrokerExterno(List<ClaveDescripcion> listaBrokerExterno) {
		this.listaBrokerExterno = listaBrokerExterno;
	}

	public List<ClaveDescripcion> getListaOrigenExterno() {
		return listaOrigenExterno;
	}

	public void setListaOrigenExterno(List<ClaveDescripcion> listaOrigenExterno) {
		this.listaOrigenExterno = listaOrigenExterno;
	}

	public List<ClaveDescripcion> getListaAseguradoras() {
		return listaAseguradoras;
	}

	public void setListaAseguradoras(List<ClaveDescripcion> listaAseguradoras) {
		this.listaAseguradoras = listaAseguradoras;
	}

	public String getPoliza() {
		return poliza;
	}

	public void setPoliza(String poliza) {
		this.poliza = poliza;
	}

	public String getMensajeActualizaPolizaAuto() {
		return mensajeActualizaPolizaAuto;
	}

	public void setMensajeActualizaPolizaAuto(String mensajeActualizaPolizaAuto) {
		this.mensajeActualizaPolizaAuto = mensajeActualizaPolizaAuto;
	}

	public String getFechaPolizaAuto() {
		return fechaPolizaAuto;
	}

	public void setFechaPolizaAuto(String fechaPolizaAuto) {
		this.fechaPolizaAuto = fechaPolizaAuto;
	}

	public Long getIdProsOper() {
		return idProsOper;
	}

	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}

	public Double getPrimaNetaExterno() {
		return primaNetaExterno;
	}

	public void setPrimaNetaExterno(Double primaNetaExterno) {
		this.primaNetaExterno = primaNetaExterno;
	}

	public Double getIvaPrimaExterno() {
		return ivaPrimaExterno;
	}

	public void setIvaPrimaExterno(Double ivaPrimaExterno) {
		this.ivaPrimaExterno = ivaPrimaExterno;
	}

	public Double getDerechoPolExterno() {
		return derechoPolExterno;
	}

	public void setDerechoPolExterno(Double derechoPolExterno) {
		this.derechoPolExterno = derechoPolExterno;
	}

	public String getOrigenBrokerAseguradoraParaInternos() {
		return origenBrokerAseguradoraParaInternos;
	}

	public void setOrigenBrokerAseguradoraParaInternos(String origenBrokerAseguradoraParaInternos) {
		this.origenBrokerAseguradoraParaInternos = origenBrokerAseguradoraParaInternos;
	}

	public Boolean getActivaMensajeInternos() {
		return activaMensajeInternos;
	}

	public void setActivaMensajeInternos(Boolean activaMensajeInternos) {
		this.activaMensajeInternos = activaMensajeInternos;
	}
	
	
}
