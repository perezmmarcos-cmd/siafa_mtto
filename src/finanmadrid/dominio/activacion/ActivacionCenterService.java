package finanmadrid.dominio.activacion;

import java.util.List;

import finanmadrid.beans.activacion.OperacionBean;
import finanmadrid.persistencia.ext.pojo.VwMenuActivaPago;
import finanmadrid.persistencia.pojo.VwMenuActiva;

public interface ActivacionCenterService extends ActivacionBaseService
{

	public abstract List<VwMenuActivaPago> creaVista(List<VwMenuActiva> lst);

	/***
	 * @param idOper
	 * informacion de la operacion de fisicas o morales, avales fisicos o morales 
	 * @return OperacionBean
	 */
	public abstract OperacionBean prntOpera(Long idOper);

}