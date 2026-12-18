package finanmadrid.test.reportes;

import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;

import finanmadrid.Reportes.GenerarReporte;

public class pininoJasper {

	/**
	 * @param args
	 * @throws FileNotFoundException 
	 */
	public static void main(String[] args) throws FileNotFoundException {
		final HashMap<String, String> params=new HashMap<String, String>();    			    			    				
    	/*params.put("imgScaevola", "");
    	params.put("imgImpi", "");	
    	params.put("recibidoMes", "" );
    	params.put("atendidoMes",  "");
    	params.put("atendidoResago","");*/
		
		byte [] datos=GenerarReporte.generatePdf(new ArrayList(), "C:\\Proyectos_Siafa\\cotizador_2\\siafa\\WebRoot\\reportes\\jasper\\report2.jasper", params);
		System.out.println(datos.toString());
	}
}
