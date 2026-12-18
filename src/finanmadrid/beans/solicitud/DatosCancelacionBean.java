package finanmadrid.beans.solicitud;

import finanmadrid.bo.VO.ValueObject;

public class DatosCancelacionBean implements ValueObject {

	/**
	 * 
	 */
	private static final long serialVersionUID = 5158426169974097852L;
	
	private String fechaEntrada;
	private String nombreCliente;
	private String nombreOficina;
	private Double monto;
	private Long idProsOper;
	private String status;
	private boolean seleccionada;
	private String cancela;
	private String registroPar;
	private Long cveStatus;
	
	
	
	public Long getCveStatus() {
		return cveStatus;
	}
	public void setCveStatus(Long cveStatus) {
		this.cveStatus = cveStatus;
	}
	public String getRegistroPar() {
		return registroPar;
	}
	public void setRegistroPar(String registroPar) {
		this.registroPar = registroPar;
	}
	public DatosCancelacionBean() {
		super();
		this.cancela = "";
	}
	public String getCancela() {
		return cancela;
	}
	public void setCancela(String cancela) {
		this.cancela = cancela;
	}
	public String getFechaEntrada() {
		return fechaEntrada;
	}
	public void setFechaEntrada(String fechaEntrada) {
		this.fechaEntrada = fechaEntrada;
	}
	public Double getMonto() {
		return monto;
	}
	public void setMonto(Double monto) {
		this.monto = monto;
	}
	public Long getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}
	public boolean isSeleccionada() {
		return seleccionada;
	}
	public void setSeleccionada(boolean seleccionada) {
		this.seleccionada = seleccionada;
	}
	public String getNombreCliente() {
		return nombreCliente;
	}
	public void setNombreCliente(String nombreCliente) {
		this.nombreCliente = nombreCliente;
	}
	public String getNombreOficina() {
		return nombreOficina;
	}
	public void setNombreOficina(String nombreOficina) {
		this.nombreOficina = nombreOficina;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	
}
