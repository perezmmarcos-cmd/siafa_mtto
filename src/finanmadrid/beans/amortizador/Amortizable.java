package finanmadrid.beans.amortizador;

import java.util.Date;

public interface Amortizable 
{
	public Double getInsoluto();
	public Double getAmortizacion();
	public Double getIva();
	public Date getFechaInicio();
	public Date getFechaFin();
	public Double getInteres();
	public Double getExtra();
	public Double getComisionApertura();
	public Double getComisionCedida();
}
