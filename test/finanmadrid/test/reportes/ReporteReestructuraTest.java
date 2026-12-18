package finanmadrid.test.reportes;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.junit.Test;
import org.springframework.test.AbstractDependencyInjectionSpringContextTests;

import finanmadrid.dominio.reportes.credito.ReporteCreditosNRService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.reportesCIBanco.BajasBIBM;
import finanmadrid.persistencia.servicios.FilterService;


@SuppressWarnings("unchecked")
public class ReporteReestructuraTest extends AbstractDependencyInjectionSpringContextTests{

	private FilterService filterService = (FilterService) getApplicationContext().getBean("filterService");
	private ReporteCreditosNRService reporteCreditosNRManejador = (ReporteCreditosNRService) getApplicationContext().getBean("reporteCreditosNRManejador");
	
	HttpServletRequest request;
	HttpServletResponse response;
	
	@Test
	public void testConsulta() throws FinanMadridException {
		
		System.out.println("Reporte de reestructuras");
		String bimestre = "2012" + "05";
		Integer propietario = 1;
		Integer mesCal = 11;
		Integer anio = 2012;
		String fechaAnt = 2012 + "-" + mesCal.toString() + "-01";
		
		//OBTENER ULTIMO DIA DE LA FECHA FIN DEL BIMESTRE
		Calendar cal = Calendar.getInstance();
		cal.set(anio, mesCal , 1);
		int maxDay= cal.getActualMaximum(Calendar.DAY_OF_MONTH);
		cal.set(anio, mesCal, maxDay);
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		String fechaActual= sdf.format(cal.getTime()); 
		
//		List<BajasBIBM> lista = reporteCreditosNRManejador.generaReporteBajas(bimestre, propietario, fechaAnt, fechaActual);
		List<BajasBIBM> lista=null;
		if(lista.size()>0){
			String nameArchivo = "Reporte Bajas " + bimestre;
			File folder = new File("c:/reporte Desagregados TXT/Bajas/");
			folder.mkdirs();
			
			//Se genera el paquete zip con el reporte en formato txt.
			//AddToZipBaja.compress(nameArchivo,"c:/reporte Desagregados TXT/Bajas/" , lista); 
				System.out.println("Se generó el archivo exitosamente.");
			}else{
				System.out.println("No existe información que procesar para el periodo seleccionado.");
			}
		
		
		
//		System.out.println("tamaño de lista"+lista.size());
//		String nameArchivo = "Reestructuras " + bimestre;
						
		//Se genera reporte en formato xls
//		ReporteReestructurasCNRXLS xls = new ReporteReestructurasCNRXLS(lista);		
//		xls.setSubirRespons(true);
//		xls.setContCol(5);
//		xls.generarExcel(request, response, "", "", nameArchivo);
	}

	@Override
	protected String[] getConfigLocations(){
		return new String[] { "/reportes/applicationContext-business-reportes.xml","/applicationContext-business.xml","/applicationContext-db.xml" };
	}
}
