package finanmadrid.dominio.activacion;

import java.util.List;

import finanmadrid.bo.VO.ValueObject;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.activacion.ActivacionForm;
import finanmadrid.persistencia.pojo.VwMenuActiva;

public interface ActivacionService extends ActivacionBaseService {

	public void center(ActivacionForm bean) throws FinanMadridException, ValidationException;

	public abstract void mkBean(ActivacionForm bean);

	public abstract List<VwMenuActiva> mkListOperAct(ActivacionForm bean);

//	public abstract void actConta(ActivacionForm bean);

	public abstract void consultaActivacion(ValueObject objeto);


//	public abstract void setActivaStore(ActivaStore activaStore);
	public boolean determinarActivacionValidaXPeriodo()throws FinanMadridException;
}