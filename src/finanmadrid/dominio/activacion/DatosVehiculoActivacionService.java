package finanmadrid.dominio.activacion;

import java.util.List;

import finanmadrid.beans.activacion.SeriesBean;
import finanmadrid.forms.activacion.ActivacionForm;
import finanmadrid.persistencia.pojo.VwMenuActiva;

public interface DatosVehiculoActivacionService extends ActivacionBaseService {

	public abstract void center(ActivacionForm bean);

	public abstract List<VwMenuActiva> mkListOperAct(ActivacionForm bean);

	public abstract void mkCarSeries(SeriesBean oper, ActivacionForm bean);

}