package finanmadrid.actions.menu;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.comun.dominio.Str;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.comun.seguridad.MenusService;
import finanmadrid.dominio.menu.DashService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.menu.MenuForm;
import finanmadrid.persistencia.pojo.SqlMenus;

/**
 * 
 * 
 * @version 20140120 - Reingenieria
 * @author AMARROQUIN
 *
 */
public class DashAction extends SiafaBaseAction {
	private DashService dashManejador;
	private MenusService menusManejador;
	
	
	@Override
	protected void ejecutarOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws ValidationException, FinanMadridException, Exception {
		MenuForm bean = (MenuForm) baseForm;

		bean.setIdScr((String) session.getAttribute("idScr"));
		
		if (Str.tieneValor(bean.getIdScr())) {
			List<SqlMenus> menuList = menusManejador.obtenerElementosMenu(Parser.mkLong(bean.getIdScr()), bean.getIdUsr());
			session.setAttribute("xml", dashManejador.construirDashMenuXml(menuList, Parser.mkLong(bean.getOp()), request.getContextPath()));
		} else {
			session.setAttribute("xml", null);
		}
	}

	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
	}

	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
	}

	public void setDashManejador(DashService dashManejador) {
		this.dashManejador = dashManejador;
	}

	public void setMenusManejador(MenusService menusManejador) {
		this.menusManejador = menusManejador;
	}
	
}
