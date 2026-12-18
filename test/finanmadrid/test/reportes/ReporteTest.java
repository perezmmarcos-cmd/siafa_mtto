package finanmadrid.test.reportes;

import javax.servlet.ServletContext;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.junit.Test;
import org.springframework.test.AbstractDependencyInjectionSpringContextTests;

import finanmadrid.dominio.reportes.credito.ReporteCreditosNRManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.servicios.FilterService;


@SuppressWarnings("unchecked")
public class ReporteTest extends AbstractDependencyInjectionSpringContextTests{

	private FilterService filterService = (FilterService) getApplicationContext().getBean("filterService");
	HttpServletRequest request;
	HttpServletResponse response;
	
	@Test
	public void testConsulta() throws FinanMadridException {
		ReporteCreditosNRManejador reporteCreditosNRManejador = new ReporteCreditosNRManejador();
	//	List<ReporteBIBM> lista = reporteCreditosNRManejador.generaReporte("1",1);
		
		ServletOutputStream stream = null;
		ServletContext appsServletContext = (ServletContext) request.getSession().getServletContext();
		String nameArchivo = "ReporteDeDesagregados31102012.xls";
		
		//Se genera reporte en formato xls
//		ReporteDesagregadosXLS xls = new ReporteDesagregadosXLS(lista);		
//		xls.setSubirRespons(true);
//		xls.setContCol(42);
//		xls.generarExcel(request, response, "", "", "ReporteDesagregados");
	}

	@Override
	protected String[] getConfigLocations(){
		return new String[] { "/reportes/applicationContext-business-reportes.xml","/applicationContext-business.xml","/applicationContext-db.xml" };
	}
}
