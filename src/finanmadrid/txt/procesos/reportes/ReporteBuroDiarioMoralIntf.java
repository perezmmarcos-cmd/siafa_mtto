package finanmadrid.txt.procesos.reportes;

import hildebrando.framework.logging.Logger;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import finanmadrid.persistencia.pojo.SpBuroDiarioMoralIntf;

@SuppressWarnings("unchecked")
public class ReporteBuroDiarioMoralIntf extends HttpServlet {

	private static final long serialVersionUID = 1L;

	public void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		doPost(req, res);
	}

	public void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		generaReporte(req, res);
	}

	public void generaReporte(HttpServletRequest req, HttpServletResponse res) {

		List datos = (List) req.getSession().getAttribute("Lista");
		Iterator ite = datos.iterator();
		SpBuroDiarioMoralIntf peran = new SpBuroDiarioMoralIntf();
		String cadena = "";

		res.setContentType("text/plain");
		res.setHeader("Content-Disposition", "attachment;filename= ReporteBuroDiarioIntf.txt");

		try {
			PrintWriter out = res.getWriter();
			while (ite.hasNext()) {
				peran = (SpBuroDiarioMoralIntf) ite.next();
				String linea = peran.getCampo();
				cadena = cadena + "\n" + linea;
			}
			out.println(cadena);
			out.close();
		} catch (Exception e) {
			Logger.log(Logger.ERROR, "txt: " + e.toString());
		}
	}
}