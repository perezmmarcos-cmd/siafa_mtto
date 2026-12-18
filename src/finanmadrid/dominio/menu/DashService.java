package finanmadrid.dominio.menu;

import java.util.List;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.SqlMenus;

/**
 * @version 20140120 - 
 * @author AMARROQUIN
 *
 */
public interface DashService {

	/**
	 * 
	 * @param lstDash
	 * @param param
	 * @param ctxPath
	 * @return
	 * @throws FinanMadridException
	 */
	public String construirDashMenuXml(List<SqlMenus> lstDash, Long param, String ctxPath) throws FinanMadridException;
}
