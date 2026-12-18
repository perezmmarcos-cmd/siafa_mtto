package finanmadrid.beans.consulta.expediente;

import java.math.BigDecimal;

public class SaldoAbonautoBean 
{
	private BigDecimal idCuenta;
	private BigDecimal monto;
	
	public String getMovto() 
	{
		if(monto == null || monto.doubleValue() == 0)
			return "";
		if(monto.doubleValue() > 0)
			return "D";
		return "C";
	}
	public double getMonto() {
		if(monto.doubleValue() < 0)
			return -monto.doubleValue();
		return monto.doubleValue();
	}
	public BigDecimal getIdCuenta() {
		return idCuenta;
	}
	public void setIdCuenta(BigDecimal idCuenta) {
		this.idCuenta = idCuenta;
	}
	public void setMonto(BigDecimal monto) {
		this.monto = monto;
	}
}
