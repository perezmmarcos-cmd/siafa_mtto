package finanmadrid.beans.amortizador;

import java.util.List;

public interface Aplazable 
{
	public void setPlazo(int plazo);
	public int getPlazo();
	public List<PagoBean> getPagos();
	public void setPagos(List<PagoBean> pagos);
}
