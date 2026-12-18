package finanmadrid.comun.dominio;

import java.io.IOException;

import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class RespuestaBuro extends HttpServlet 
{
	private static final long serialVersionUID = 1L;
	private static String actionObjetivo = "/AutenticaBuro.do";
	private static String contextoObjetivo = "/siafa";
	
	/**
	 * Constructor of the object.
	 */
	public RespuestaBuro() {
		super();
	}

	/**
	 * Destruction of the servlet. <br>
	 */
	public void destroy() {
		super.destroy(); // Just puts "destroy" string in log
		// Put your code here
	}

	/**
	 * The doGet method of the servlet. <br>
	 *
	 * This method is called when a form has its tag value method equals to get.
	 * 
	 * @param request the request send by the client to the server
	 * @param response the response send by the server to the client
	 * @throws ServletException if an error occurred
	 * @throws IOException if an error occurred
	 */
	public void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		this.doExecute(request,response);
	}

	/**
	 * The doPost method of the servlet. <br>
	 *
	 * This method is called when a form has its tag value method equals to post.
	 * 
	 * @param request the request send by the client to the server
	 * @param response the response send by the server to the client
	 * @throws ServletException if an error occurred
	 * @throws IOException if an error occurred
	 */
	public void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		this.doExecute(request,response);
	}

	/*
	 * 
	 */
	public void doExecute(HttpServletRequest request, HttpServletResponse response)
		throws ServletException, IOException {

		ServletContext sc = getServletContext();
		ServletContext autorizaContext =  sc.getContext(contextoObjetivo);
		String solicitud = (String) request.getParameter("solicitud");
		//String solicitud = (String) request.getAttribute("solicitud");
				
		autorizaContext.getRequestDispatcher(actionObjetivo + "?solicitud=" + solicitud).forward(request, response);
		
	}
	
	/**
	 * Initialization of the servlet. <br>
	 *
	 * @throws ServletException if an error occurs
	 */
	public void init() throws ServletException {
		// Put your code here
	}

}
