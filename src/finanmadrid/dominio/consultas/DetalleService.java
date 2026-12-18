package finanmadrid.dominio.consultas;

import finanmadrid.beans.activacion.OperacionBean;
import finanmadrid.beans.consulta.ConsultaDetalleBean;
import finanmadrid.beans.consulta.Detallable;

public interface DetalleService {

	public abstract void mkBean(Long idProsOper, OperacionBean oper,
			ConsultaDetalleBean bean);

	public abstract void cargar(Object obj);

	public abstract void mkBean(Long idProsOper, Detallable bean);

}