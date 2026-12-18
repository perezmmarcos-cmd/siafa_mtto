package finanmadrid.beans.procesos.cobros;



public class CargaMasivaPagoCobrosBean {
	
	private String numeroContrato;
	private String banco;
	private String fecha;
	private String tipoAplicacion;
	private Double monto;
	private String tipoPago; 
	
	public CargaMasivaPagoCobrosBean() {

	}
	
	
	public String getTipoPago() {
		return tipoPago;
	}



	public void setTipoPago(String tipoPago) {
		this.tipoPago = tipoPago;
	}



	public String getFecha() {
		return fecha;
	}




	public void setFecha(String fecha) {
		this.fecha = fecha;
	}




	public String getTipoAplicacion() {
		return tipoAplicacion;
	}




	public void setTipoAplicacion(String tipoAplicacion) {
		this.tipoAplicacion = tipoAplicacion;
	}




	public String getNumeroContrato() {
		return numeroContrato;
	}


	public void setNumeroContrato(String numeroContrato) {
		this.numeroContrato = numeroContrato;
	}


	public String getBanco() {
		return banco;
	}


	public void setBanco(String banco) {
		this.banco = banco;
	}


	public Double getMonto() {
		return monto;
	}


	public void setMonto(Double monto) {
		this.monto = monto;
	}
	
	
}


