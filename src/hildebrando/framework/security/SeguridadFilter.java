package hildebrando.framework.security;

import java.io.IOException;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.comun.dominio.DataHard;
import finanmadrid.persistencia.pojo.CatUsuarios;

/**
 * Class <b>SeguridadFilter</b>
 * 
 * @version 1.0
 * @author jesusechn
 */
public class SeguridadFilter implements Filter {
	protected static Log log = LogFactory.getLog(SeguridadFilter.class);
	
	private FilterConfig filterConfig;

	/**
	 * Method <b>init</b>
	 * 
	 * @param filterConfig
	 */
	public void init(FilterConfig filterConfig) throws ServletException {
		this.filterConfig = filterConfig;
	}

	/**
	 * Method <b>doFilter</b>
	 * 
	 * @param servletRequest
	 *            , servletResponse, filterChain
	 */
	public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
		HttpServletRequest request = (HttpServletRequest) servletRequest;
		HttpServletResponse response = (HttpServletResponse) servletResponse;
		HttpSession session = request.getSession();
		String actionName = DataHard.getActionName(request.getServletPath());
		if (aplicaFiltro(actionName)) {
			boolean authorized = false;
			CatUsuarios usuario = (CatUsuarios) session.getAttribute("ctUsr");
			authorized = validaUsuario(usuario);
			if (authorized) {
				try {
				filterChain.doFilter(request, response);
				} catch(IOException e){
					log.info("Exception : " + e.getMessage() );
					e.printStackTrace();
				}
				return;
			} else if (filterConfig != null) {
				log.info("Redireccionando a pagina de Login");
				if (!authorized) {
					session.removeAttribute("ctUsr");
					response.sendRedirect(filterConfig.getServletContext().getContextPath()+"/logOut2.jsp");
				}
				return;
			}
		} else {
			filterChain.doFilter(request, response);
			return;
		}
	}

	/**
	 * 
	 * @param nameAction
	 * @return
	 */
	private boolean aplicaFiltro(String nameAction) {
		if (!"Simulador".equals(nameAction) && !"CotizacionPDF".equals(nameAction) && !"Index".equals(nameAction)) {
			return true;
		}
		return false;
	}

	/**
	 * Method <b>validaUsuario</b> Realiza validaciones pertinentes para
	 * verificar si es un usuario valido dentro de la aplicacion Valida que el
	 * usuario no sea nulo, que se encuentre firmado en la aplicacion y session
	 * 
	 * @param usuario
	 * @return boolean
	 * @throws AccederException
	 */
	protected boolean validaUsuario(CatUsuarios usuario) {
		boolean valido = false;

		if (usuario != null) {
			valido = true;
		} else {
			log.info("Usuario no se encuentra en la session");
			valido = false;
		}

		return valido;
	}

	/**
	 * Method <b>destroy</b>
	 */
	public void destroy() {
		filterConfig = null;
	}

}