package finanmadrid.dominio.activacion;

import java.util.List;

import finanmadrid.beans.activacion.PagoActivaBean;
import finanmadrid.forms.activacion.ActivacionForm;
import finanmadrid.persistencia.pojo.PagosActivacion;
import finanmadrid.persistencia.pojo.VwActivacionPago;

public interface PagoOperacionesService extends ActivacionBaseService{

	public abstract void center(ActivacionForm bean) throws Exception;

	public abstract void svPagosDB(List<PagoActivaBean> pagos);

	public abstract PagosActivacion mkPagoAct(VwActivacionPago vpa);

	public abstract void mkNombreProv(PagosActivacion pago);

	public abstract void savePago(ActivacionForm bean);

}