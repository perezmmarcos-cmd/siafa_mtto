package finanmadrid.actions.activacion;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@SuppressWarnings("serial")
public class enviaPDF extends HttpServlet {

	public void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		/* Direcciona a el metodo doPos */
		req.getContextPath();
		enviaArchivo(req, res);
	}

	/**
	 * Proceso requesr usando la clase Action y ReqUtility
	 * 
	 * @param _req
	 *            HttpServletRequest
	 * @param _res
	 *            HttpServletResponse
	 * @throws ServletException
	 * @throws IOException
	 */
	public void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		System.out.println("doPost");
		enviaArchivo(req, res);
	}

	private void enviaArchivo(HttpServletRequest req, HttpServletResponse res) throws IOException {
		String filePath = "C:\\ArchivoSiafa\\Pagos\\";

		String fileName = (String) req.getParameter("archivo");
		File f = new File(filePath, fileName);
		int indice = (int) f.length();
		byte[] buf = new byte[indice];

		OutputStream outStream = res.getOutputStream();
		res.setContentType("application/pdf");
		res.setContentLength(buf.length);

		FileInputStream is = new FileInputStream(f);
		int sizeRead = 0;
		while ((sizeRead = is.read(buf, 0, buf.length)) > 0) {
			outStream.write(buf, 0, sizeRead);
		}
		outStream.flush();
	}
}
