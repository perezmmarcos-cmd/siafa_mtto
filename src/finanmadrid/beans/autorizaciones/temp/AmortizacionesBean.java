package finanmadrid.beans.autorizaciones.temp;


public class AmortizacionesBean {
	private long num;
	private String fechaVencimiento;
	private String importeMensual;
	private String importePagado;
	private String fechaPago;
	private String tipoCobro;
	public long getNum() {
		return num;
	}
	public void setNum(long num) {
		this.num = num;
	}
	public String getFechaVencimiento() {
		return fechaVencimiento;
	}
	public void setFechaVencimiento(String fechaVencimiento) {
		this.fechaVencimiento = fechaVencimiento;
	}
	public String getImporteMensual() {
		return importeMensual;
	}
	public void setImporteMensual(String importeMensual) {
		this.importeMensual = importeMensual;
	}
	public String getImportePagado() {
		return importePagado;
	}
	public void setImportePagado(String importePagado) {
		this.importePagado = importePagado;
	}
	public String getFechaPago() {
		return fechaPago;
	}
	public void setFechaPago(String fechaPago) {
		this.fechaPago = fechaPago;
	}
	public String getTipoCobro() {
		return tipoCobro;
	}
	public void setTipoCobro(String tipoCobro) {
		this.tipoCobro = tipoCobro;
	}
	

}
