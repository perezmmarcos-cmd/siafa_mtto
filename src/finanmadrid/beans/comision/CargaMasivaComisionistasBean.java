package finanmadrid.beans.comision;



public class CargaMasivaComisionistasBean {
	
	private String numeroContrato;
	private String rfc;
	private Double comisionAsignada;
	private Double comisionPagada;
	private String cuenta;
	private String cliente;
	private String tipoComisionista;
	private Double comisionMontoFinanciar;
	private Double montoFinanciar;
	private String porcentaje;
	private String numeroConsecutivo;
	private Double importeTotalRecibo;
	//private String fechaPago;
	
	private String determinanteGuardarDato;
	
	public CargaMasivaComisionistasBean() {

	}
	
	public String getCliente() {
		return cliente;
	}

	public void setCliente(String cliente) {
		this.cliente = cliente;
	}

	public String getCuenta() {
		return cuenta;
	}

	public void setCuenta(String cuenta) {
		this.cuenta = cuenta;
	}

	public Double getComisionAsignada() {
		return comisionAsignada;
	}

	public void setComisionAsignada(Double comisionAsignada) {
		this.comisionAsignada = comisionAsignada;
	}

	public Double getComisionPagada() {
		return comisionPagada;
	}

	public void setComisionPagada(Double comisionPagada) {
		this.comisionPagada = comisionPagada;
	}

	public String getNumeroContrato() {
		return numeroContrato;
	}

	public void setNumeroContrato(String numeroContrato) {
		this.numeroContrato = numeroContrato;
	}

	public String getRfc() {
		return rfc;
	}

	public void setRfc(String rfc) {
		this.rfc = rfc;
	}

	public String getTipoComisionista() {
		return tipoComisionista;
	}

	public void setTipoComisionista(String tipoComisionista) {
		this.tipoComisionista = tipoComisionista;
	}

	public Double getComisionMontoFinanciar() {
		return comisionMontoFinanciar;
	}

	public void setComisionMontoFinanciar(Double comisionMontoFinanciar) {
		this.comisionMontoFinanciar = comisionMontoFinanciar;
	}

	public Double getMontoFinanciar() {
		return montoFinanciar;
	}

	public void setMontoFinanciar(Double montoFinanciar) {
		this.montoFinanciar = montoFinanciar;
	}

	public String getNumeroConsecutivo() {
		return numeroConsecutivo;
	}

	public void setNumeroConsecutivo(String numeroConsecutivo) {
		this.numeroConsecutivo = numeroConsecutivo;
	}

	public String getDeterminanteGuardarDato() {
		return determinanteGuardarDato;
	}

	public void setDeterminanteGuardarDato(String determinanteGuardarDato) {
		this.determinanteGuardarDato = determinanteGuardarDato;
	}

	public Double getImporteTotalRecibo() {
		return importeTotalRecibo;
	}

	public void setImporteTotalRecibo(Double importeTotalRecibo) {
		this.importeTotalRecibo = importeTotalRecibo;
	}

//	public String getFechaPago() {
//		return fechaPago;
//	}
//
//	public void setFechaPago(String fechaPago) {
//		this.fechaPago = fechaPago;
//	}

	public String getPorcentaje() {
		return porcentaje;
	}

	public void setPorcentaje(String porcentaje) {
		this.porcentaje = porcentaje;
	}
	
}


