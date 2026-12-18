package finanmadrid.dominio.activacion;

import finanmadrid.beans.activacion.OperacionBean;
import finanmadrid.forms.activacion.ActivacionForm;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;

public interface ActivacionBaseService {
	
	public abstract void mkBean(ActivacionForm bean, String sts);

	public abstract void center(ActivacionForm bean)throws Exception;

	public abstract boolean isValidSt(ProspectoOperaciones pros, Long st[]);

	public abstract String getStrSts(Long sts[]);

	/**
	 * //LLENA INFORMACION PARA CONSULTA DE PANTALLA
	 * 	
	 * @param bean
	 */
	public abstract void mkOpera(ActivacionForm bean);

	public abstract OperacionBean mkOpera(Long idOper);

}