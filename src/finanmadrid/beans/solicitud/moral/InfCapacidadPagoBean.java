package finanmadrid.beans.solicitud.moral;

public class InfCapacidadPagoBean 
{
	private Double promDepositos;
	private Double promRetiros;
	private Double promSaldoProm;
	
	private Double promDepositos2;
	private Double promRetiros2;
	private Double promSaldoProm2;
	
	private Double ventasAnuales;
	private Double totalSaldoPromedio;
	private Double mensualidad;
	private Double valorCapacidadPago;

	public Double getPromDepositos() {
		if(promDepositos==null) {
			promDepositos=0.0;
		}
		return promDepositos;
	}
	public void setPromDepositos(Double promDepositos) {
		this.promDepositos = promDepositos;
	}
	public Double getPromRetiros() {
		if(promRetiros==null) {
			promRetiros=0.0;
		}
		return promRetiros;
	}
	public void setPromRetiros(Double promRetiros) {
		this.promRetiros = promRetiros;
	}
	public Double getPromSaldoProm() {
		if(promSaldoProm==null) {
			promSaldoProm=0.0;
		}
		return promSaldoProm;
	}
	public void setPromSaldoProm(Double promSaldoProm) {
		this.promSaldoProm = promSaldoProm;
	}
	public Double getPromDepositos2() {
		if(promDepositos2==null) {
			promDepositos2=0.0;
		}
		return promDepositos2;
	}
	public void setPromDepositos2(Double promDepositos2) {
		this.promDepositos2 = promDepositos2;
	}
	public Double getPromRetiros2() {
		if(promRetiros2==null) {
			promRetiros2=0.0;
		}
		return promRetiros2;
	}
	public void setPromRetiros2(Double promRetiros2) {
		this.promRetiros2 = promRetiros2;
	}
	public Double getPromSaldoProm2() {
		if(promSaldoProm2==null) {
			promSaldoProm2=0.0;
		}
		return promSaldoProm2;
	}
	public void setPromSaldoProm2(Double promSaldoProm2) {
		this.promSaldoProm2 = promSaldoProm2;
	}
	public Double getVentasAnuales() {
		if(ventasAnuales==null) {
			ventasAnuales=0.0;
		}
		return ventasAnuales;
	}
	public void setVentasAnuales(Double ventasAnuales) {
		this.ventasAnuales = ventasAnuales;
	}
	public Double getTotalSaldoPromedio() {
		return totalSaldoPromedio;
	}
	public void setTotalSaldoPromedio(Double totalSaldoPromedio) {
		if(totalSaldoPromedio ==null) {
			totalSaldoPromedio =0.0;
		}
		this.totalSaldoPromedio = totalSaldoPromedio;
	}
	public Double getMensualidad() {
		if(mensualidad==null) {
			mensualidad=0.0;
		}
		return mensualidad;
	}
	public void setMensualidad(Double mensualidad) {
		this.mensualidad = mensualidad;
	}
	public Double getValorCapacidadPago() {
		if(valorCapacidadPago==null) {
			valorCapacidadPago=0.0;
		}
		return valorCapacidadPago;
	}
	public void setValorCapacidadPago(Double valorCapacidadPago) {
		this.valorCapacidadPago = valorCapacidadPago;
	}
	
	
		
	
}
