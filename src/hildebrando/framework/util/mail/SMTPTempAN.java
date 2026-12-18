/**
 * 
 * @project Interfases
 * @file
 * @author 
 * archivo de creación y modificación :
 * creado 	 
 * Revision History:
 * ==========================================================================================================							
 *	Fecha       	Por					Versión		Descripción
 *	---------- 		---------------	 	--------   	------------------------------------------------------
 *  System.out.println( new Date() );
 **/ 	

package hildebrando.framework.util.mail;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.mail.Message;
import javax.mail.MessagingException;

public class SMTPTempAN extends SMTPSenderAN {
	private StringBuffer sb;
	
	public void collect(Message msg, String name, Object[]params, String contrato, String oficina, String cliente, String usuario, String rechazo, String observaciones) throws MessagingException,IOException {
		sb = new StringBuffer();
		Date fecha = new Date();
		SimpleDateFormat sfdf = new SimpleDateFormat("dd/MMM/yyyy");
		SimpleDateFormat sfdh = new SimpleDateFormat("hh:mm a");
		String fechar = sfdf.format(fecha);
		String horar = sfdh.format(fecha);
		
		
	  	sb.append("<html xmlns=\"http://www.w3.org/1999/xhtml\">");
		sb.append("<head>");
		sb.append("<meta http-equiv=\"Content-Type\" content=\"text/html; charset=iso-8859-1\" />");
		sb.append("<style type=\"text/css\">");
		sb.append("body{color:#000000; background-color:#FFFFFF}");
		sb.append("table{background-color:#FFFFFF}");
		sb.append("th{background-color:#B9DAB6; font-size:14px}");
		sb.append("td{background-color:}");
		sb.append("</style>");
		sb.append("</head>");
		sb.append("<body>");
		sb.append("<table border=\"0\" align=\"left\" width=\"900px\" cellspacing=\"0\"  font-size:14px\">");
		
//		sb.append("<tr>");
//		sb.append("<td style='font-size:10.0pt;font-family:\"Verdana\",\"sans-serif\";"+
//					"color:#003399'  align=\"left\"><b>Estimado colega de Mesa de Control: </b></td><td>&nbsp;</td>");
//		sb.append("</tr>");
		sb.append("<tr>");
		sb.append("<td>");
		sb.append("<br><br>");
		sb.append("</td>");
		sb.append("</tr>");
		sb.append("<tr>");
		sb.append("<td style='font-size:10.0pt;font-family:\"Verdana\",\"sans-serif\";"+
					"color:#003399' align=\"left\">USUARIO QUE DEVUELVE: "+usuario+"<br>RECHAZO: "+rechazo+"<br>OBSERVACION: "+observaciones+"<br>OFICINA DE DONDE PROCEDE LA SOLICITUD: "+oficina+"<br>CONTRATO: "+contrato+"<br>CLIENTE: "+cliente+"<br>FECHA ENVIO: "+fechar+"<br> HORA ENVIO: "+horar+"</td><td>&nbsp;</td>");
		sb.append("</tr>");

		sb.append("</table>");
		sb.append("</body>");
		sb.append("</html>");
		mbp1.setContent( sb.toString(), "text/html")  ;
	  }
	
	public static void main(String arg[]) throws Exception{
//		File f = new File( "C:"+ File.separator+"libros"+File.separator+"dojo"+File.separator+"Copy.pdf");
//		 		
//		InputStream is =  new FileInputStream(f);                       // A
//		SMTPTemp smtp=new SMTPTemp();			
		/*String [] direcciones={"jjromero@mapfre.com.mx","helgueza@mapfre.com.mx"};									
		smtp.send("Factura Electrónica Finanmadrid", "jesugonz@mapfre.com.mx", direcciones, null, null, true,"Factura.pdf",is );
		String [] direcciones1={"jjromero@mapfre.com.mx","helgueza@mapfre.com.mx"};									
		smtp.send("Factura Electrónica Finanmadrid", "jesugonz@mapfre.com.mx", direcciones1, null, null, true,"Factura.pdf",is );				
		String [] direcciones2={"jjromero@mapfre.com.mx","helgueza@mapfre.com.mx"};									
		smtp.send("Factura Electrónica Finanmadrid", "jesugonz@mapfre.com.mx", direcciones2, null, null, true,"Factura.pdf",is );
		String [] direcciones3={"jjromero@mapfre.com.mx","helgueza@mapfre.com.mx"};									
		smtp.send("Factura Electrónica Finanmadrid", "jesugonz@mapfre.com.mx", direcciones3, null, null, true,"Factura.pdf",is );
		String [] direcciones4={"jjromero@mapfre.com.mx","helgueza@mapfre.com.mx"};									
		smtp.send("Factura Electrónica Finanmadrid", "jesugonz@mapfre.com.mx", direcciones4, null, null, true,"Factura.pdf",is );*/
	
	}

}
