package finanmadrid.txt.procesos.reportes;

import hildebrando.framework.logging.Logger;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.fmm.parametros.IndiceParametros;
import org.fmm.parametros.ParametrosSistema;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.persistencia.ext.dao.ProspectoOperacionesExtDAO;
import finanmadrid.persistencia.ext.dao.SaldosImpagadosExtDAO;
import finanmadrid.persistencia.pojo.SaldosImpagados;
import finanmadrid.persistencia.pojo.SpBuroMensualFisicaFNMIntf;
import finanmadrid.persistencia.pojo.SpBuroMensualMoralFNMIntf;

@SuppressWarnings("unchecked")
public class ReporteBuroMensualIntf extends HttpServlet {
	private static transient final SaldosImpagadosExtDAO sidao = new SaldosImpagadosExtDAO();
	private static final long serialVersionUID = 1L;

	public void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		doPost(req, res);
	}

	public void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		generaReporte(req, res);
	}

	public void generaReporte(HttpServletRequest req, HttpServletResponse res) {
		String tpersona = (String) req.getSession().getAttribute("Tpersona");
		String cadena = "";

		if (tpersona.equals("1")) {
			res.setContentType("text/plain");
			res.setHeader("Content-Disposition", "attachment;filename= ReporteBuroMensualPersonasFisicasIntf.txt");
			try {
				PrintWriter out = res.getWriter();
				List<SpBuroMensualFisicaFNMIntf> datos = (List<SpBuroMensualFisicaFNMIntf>) req.getSession().getAttribute("Lista");
				for (SpBuroMensualFisicaFNMIntf peran : datos) {
					String linea = peran.getLinea();
					cadena = cadena.concat(linea);
				}
				out.println(cadena);
				out.close();
			} catch (Exception e) {
				Logger.log(Logger.ERROR, "txt: " + e.toString());
			}
		} else if (tpersona.equals("2")) {
			ProspectoOperacionesExtDAO datosAval = new ProspectoOperacionesExtDAO();
			res.setContentType("text/plain");
			res.setHeader("Content-Disposition", "attachment;filename= ReporteBuroMensualPersonasMoralesIntf.txt");

			try {
				PrintWriter out = res.getWriter();
				List<SpBuroMensualMoralFNMIntf> datos = (List<SpBuroMensualMoralFNMIntf>) req.getSession().getAttribute("Lista");
				for (SpBuroMensualMoralFNMIntf peran : datos) {
					String linea = null;
					long oper = peran.getId_oper();
					String id_oper = peran.getId_oper().toString();
//					SaldosImpagados si = sidao.findById(oper, DataHard.getParamStr("SALDOS_COBROS"));
					SaldosImpagados si = sidao.findById(oper, ParametrosSistema.obtenerValor(IndiceParametros.SALDOS_COBROS));
					String id_operAval = null;
					if (si != null)
						id_operAval = datosAval.cargarDatos(oper);

					if (id_operAval != null && id_oper.compareTo(id_operAval) == 0) {
						String rfc = Parser.rpad(datosAval.traeAvalMor(1, oper).toString(), ' ', 13);
						String curp = Parser.rpad(datosAval.traeAvalMor(2, oper).toString(), ' ', 18);
						String numeroDun = Parser.rpad(datosAval.traeAvalMor(3, oper).toString(), ' ', 10);
						String compania = Parser.rpad(datosAval.traeAvalMor(4, oper).toString(), ' ', 75);
						String nombre1 = Parser.rpad(datosAval.traeAvalMor(5, oper).toString(), ' ', 75);
						String nombre2 = Parser.rpad(datosAval.traeAvalMor(6, oper).toString(), ' ', 75);
						String paterno = Parser.rpad(datosAval.traeAvalMor(7, oper).toString(), ' ', 25);
						String materno = Parser.rpad(datosAval.traeAvalMor(8, oper).toString(), ' ', 25);
						String direccion1 = Parser.rpad(datosAval.traeAvalMor(9, oper).toString(), ' ', 40);
						String direccion2 = Parser.rpad(datosAval.traeAvalMor(10, oper).toString(), ' ', 40);
						String colonia = Parser.rpad(datosAval.traeAvalMor(11, oper).toString(), ' ', 60);
						String municipio = Parser.rpad(datosAval.traeAvalMor(12, oper).toString(), ' ', 40);
						String ciudad = Parser.rpad(datosAval.traeAvalMor(13, oper).toString(), ' ', 40);
						String estado = Parser.rpad(datosAval.traeAvalMor(14, oper).toString(), ' ', 4);
						String cp = Parser.rpad(datosAval.traeAvalMor(15, oper).toString(), ' ', 10);
						String telefono = Parser.rpad(datosAval.traeAvalMor(16, oper).toString(), ' ', 11);
						String ext = Parser.rpad(datosAval.traeAvalMor(17, oper).toString(), ' ', 8);
						String fax = Parser.rpad(datosAval.traeAvalMor(18, oper).toString(), ' ', 11);
						String tipoCliente = Parser.rpad(datosAval.traeAvalMor(19, oper).toString(), ' ', 1);
						String estExtran = Parser.rpad("", ' ', 40);
						String paisDom = Parser.rpad("MX", ' ', 2);
						String filler = Parser.rpad("", ' ', 79);
						linea = peran.getCampo() + "AVAV00" + rfc + "01" + curp + "02" + numeroDun + "03" + compania + "04" + nombre1 + "05" + nombre2 + "06" + paterno + "07" + materno + "08" + direccion1 + "09" + direccion2 + "10" + colonia + "11" + municipio + "12" + ciudad + "13" + estado + "14"
								+ cp + "15" + telefono + "16" + ext + "17" + fax + "18" + tipoCliente + "19" + estExtran + "20" + paisDom + "21" + filler;

					} else {
						linea = peran.getCampo();
					}

					cadena = cadena.concat(linea).concat("\n");
				}
				out.println(cadena);
				out.close();
			} catch (Exception e) {
				Logger.log(Logger.ERROR, "txt: " + e.toString());
			}

		}
	}
}