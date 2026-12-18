package finanmadrid.dominio.apertura;

import finanmadrid.beans.activacion.OperacionBean;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.operaciones.OperacionesManejador;
import finanmadrid.persistencia.ext.dao.OperacionesExtDAO;

public class ConfiaManejador extends OperacionesManejador 
{
	private static transient OperacionesExtDAO operDAO = new OperacionesExtDAO();

	public OperacionBean mkBean(String idProsOper, Object usr)
	{
		OperacionBean bean = new OperacionBean();
		Long id = Parser.mkLong(idProsOper);
		if(id == null)
			return null;
		bean.setOperDB(operDAO.findByIdProsOper(id));
		if(bean.getOperDB() == null)
		{
			bean.setOperDB(mkDBOper(id));
			if(bean.getOperDB() == null)
			{
				return null;
			}
		}
		startMensual(bean.getOperDB());
		storeDB(bean,usr);
		return bean;
	}
}
