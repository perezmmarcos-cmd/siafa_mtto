package finanmadrid.beans.procesos.cobros;

import java.util.Date;

public class BitacoraFechaBean {
	
	private Date fecha;
	private Long recibo;

	public BitacoraFechaBean() {
	
	}
	
	public BitacoraFechaBean(Date fecha, Long recibo) {
		super();
		this.fecha = fecha;
		this.recibo = recibo;
	}
	public Date getFecha() {
		return fecha;
	}
	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}
	public Long getRecibo() {
		return recibo;
	}
	public void setRecibo(Long recibo) {
		this.recibo = recibo;
	}

}
