package finanmadrid.beans.comision;

public class ComisionBean {
	
	private String nombreCmta;
	private String porcentaje;
	private String asignada;
	private String pagada;
	private String pendiente;
	private String pagar;
	private String formaPago;
	private String idComisionista;
	private String fechaAsignacion;
	private String registroPar;
	private String tipoCmta;
	
	public String getRegistroPar() {
		return registroPar;
	}

	public void setRegistroPar(String registroPar) {
		this.registroPar = registroPar;
	}

	public String getAsignada() {
		return asignada;
	}
	
	public String getNombreCmta() {
		return nombreCmta;
	}

	public void setNombreCmta(String nombreCmta) {
		this.nombreCmta = nombreCmta;
	}

	public String getPorcentaje() {
		return porcentaje;
	}

	public void setPorcentaje(String porcentaje) {
		this.porcentaje = porcentaje;
	}

	public String getPagada() {
		return pagada;
	}

	public void setPagada(String pagada) {
		this.pagada = pagada;
	}

	public String getPendiente() {
		return pendiente;
	}

	public void setPendiente(String pendiente) {
		this.pendiente = pendiente;
	}

	public String getPagar() {
		return pagar;
	}

	public void setPagar(String pagar) {
		this.pagar = pagar;
	}

	public String getFormaPago() {
		return formaPago;
	}

	public void setFormaPago(String formaPago) {
		this.formaPago = formaPago;
	}

	public String getIdComisionista() {
		return idComisionista;
	}

	public void setIdComisionista(String idComisionista) {
		this.idComisionista = idComisionista;
	}

	public void setAsignada(String asignada) {
		this.asignada = asignada;
	}

	public String getFechaAsignacion() {
		return fechaAsignacion;
	}

	public void setFechaAsignacion(String fechaAsignacion) {
		this.fechaAsignacion = fechaAsignacion;
	}

	public String getTipoCmta() {
		return tipoCmta;
	}

	public void setTipoCmta(String tipoCmta) {
		this.tipoCmta = tipoCmta;
	}

}
