/* ----------------------------------------------------------------------

 * ---------------------------------------------------------------------*/
//Paquete ------------------------------------------
package finanmadrid.Reportes;

//Imports ------------------------------------------
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.Connection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.JasperRunManager;
import net.sf.jasperreports.engine.util.JRLoader;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Class <b>GenerarReporte</b>
 * @version 1.0
 * @author jesugonz
 */
public class GenerarReporte {
	
	private static  Logger log = LogManager.getLogger(GenerarReporte.class);    
	//Metodos  ------------------------------------------
	/**
	 * Method <b>generatePdf</b>
	 * Este método  es el encargado  de hacer la generación  del jasper  pasandole
	 * el HashMap, ruta y nombre del  archivo,  lista  que se va iterar para la generación de grid
	 * @param objects  		lista  que se va iterar para la generación de grid
	 * @param fileJasper	ruta y nombre del  archivo *.jasper
	 * @param params		parametros
	 * @return  byte[]
	 * @throws FileNotFoundException 
	 */
	public static byte[] generatePdf(final List<?> objects,final String fileJasper,final Map<?,?> params) throws FileNotFoundException{
		byte[] pdfasbytes = null ;
		try{	

			final JasperReport jasperReport = (JasperReport)JRLoader.loadObject (fileJasper);			 		
		    /*pdfasbytes = JasperRunManager.runReportToPdf (jasperReport, params,
					  new JRBeanCollectionDataSource(objects));*/
		    pdfasbytes = JasperRunManager.runReportToPdf (jasperReport, params);
		}
		 catch(JRException jre){
			 log.error(jre.getMessage());
			 jre.printStackTrace();
		 }    			    
		return pdfasbytes;
	}
	/**
	 * Method <b>generatePdf</b>
	 * Este método  es el encargado  de hacer la generación  del jasper  pasandole
	 * el HashMap, ruta y nombre del  archivo,  lista  que se va iterar para la generación de grid
	 * @param objects  		lista  que se va iterar para la generación de grid
	 * @param fileJasper	ruta y nombre del  archivo *.jasper
	 * @param params		parametros
	 * @return byte[]
	 * @throws FileNotFoundException 
	 */
	public static byte[] generatePdf(final Connection conn,final String fileJasper,final HashMap<?,?> params) throws FileNotFoundException{
		byte[] pdfasbytes = null ;
		try{	
			final JasperReport jasperReport = (JasperReport)JRLoader.loadObject (fileJasper);
			JasperPrint jp = JasperFillManager.fillReport(jasperReport, params,conn);		
			if(!jp.getPages().isEmpty()){
				pdfasbytes=JasperExportManager.exportReportToPdf(jp);
			}				
		}
		 catch(JRException jre){
			 log.error(jre.getMessage());
			 jre.printStackTrace();
		 }    			    
		return pdfasbytes;
	}	
	/**
	 * Method <b>developPdf</b>
	 * Cambia la repuesta a un regreso pdf    e invoca  generate pdf 
	 * el cual invoca jasper para su generación
	 * @param request		request
	 * @param response		response
	 * @param objects		lista  que se va iterar para la generación de grid
	 * @param params		parametros
	 * @param fileJasper	ruta y nombre del  archivo *.jasper
	 * @param fileName		Nombre del archivo con el cual se va desplegar
	 * @return int
	 */
	public static int developPdf(final HttpServletRequest request,final HttpServletResponse response,final List<?> objects,final Map <?,?> params,final String fileJasper,final String fileName ){
		try{
			byte[] pdfasbytes=generatePdf(objects, fileJasper, params);	
			
			if(pdfasbytes.length==0){
					return 0;
			}
			else{
				final ServletOutputStream stream        = response.getOutputStream();						
				response.setContentType("application/pdf");
				response.setContentLength(pdfasbytes.length);	    	
				response.setHeader("Content-disposition","inline;filename=\""+fileName+".pdf\"");
				response.addHeader("Content-description", "Event Attendees");		
				stream.write(pdfasbytes);
				stream.flush();		
				stream.close();
				return pdfasbytes.length;
			}
		}
		catch(IOException ioe){
			ioe.printStackTrace();
			log.debug(ioe.getMessage());	    	
		}
		return 0;
	}
	/**
	 * Method <b>developPdf</b>
	 * Cambia la repuesta a un regreso pdf   Cambia la repuesta a un regreso pdf  e invoca  generate pdf 
	 * el cual invoca jasper para su generación
	 * @param request		request
	 * @param response		response
	 * @param objects		lista  que se va iterar para la generación de grid
	 * @param params		parametros
	 * @param fileJasper	ruta y nombre del  archivo *.jasper
	 * @param fileName		Nombre del archivo con el cual se va desplegar
	 * @return int
	 */
	public static int developPdf(final HttpServletRequest request,final HttpServletResponse response,final Connection conn,final HashMap <?,?> params,final String fileJasper,final String fileName ){
		try{
			
			byte[] pdfasbytes=generatePdf(conn, fileJasper, params);
			
			if(pdfasbytes==null){
				return 0;
			}
			else{
				 final ServletOutputStream stream        = response.getOutputStream();						
				 response.setContentType( "application/pdf" );
			     response.setContentLength(pdfasbytes.length);	    	
				 response.setHeader("Content-disposition","inline;filename=\"prueba.pdf\"");
				 response.addHeader("Content-description", "Event Attendees");		
				 stream.write(pdfasbytes);
				 stream.flush();		
				 stream.close();
				 return 1;
			}
		}
		catch(IOException ioe){
			ioe.printStackTrace();
			log.debug(ioe.getMessage());	    	
		}
		return 0;
	}
}

