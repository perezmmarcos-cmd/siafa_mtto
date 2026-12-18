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

import javax.mail.Message;
import javax.mail.MessagingException;

public class SMTPSeguimiento extends SMTPSenderCamp {
	private StringBuffer sb;
	public void collect(Message msg) throws MessagingException,IOException {
		sb = new StringBuffer();
				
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
		
		sb.append("<tr>");
		sb.append("<td>");
		sb.append("<br><br>");
		sb.append("</td>");
		sb.append("</tr>");
		sb.append("<tr>");
		sb.append("<td style='font-size:10.0pt;font-family:\"Verdana\",\"sans-serif\";"+
					"color:#003399' align=\"left\">" +
					"Estimado Cliente:" +"<br><br>"+
					"Por este medio le notificamos que la renovacion de su poliza se ha llevado a cabo exitosamente."+"<br><br>"+
					"Sin mas por el momento, estamos a sus ordenes."+"<br><br>"+
					"Para cualquier duda o comentario al respecto, favor de enviar correo a segurosfm@finanmadrid.com.mx"+"<br><br>"+
					
					"Saludos cordiales"+"</td><td>&nbsp;</td>");
			 
		 
		sb.append("</tr>");
		sb.append("<tr>");
		sb.append("<td>");
		sb.append("<br><br>");
		sb.append("</td>");
		sb.append("</tr>");
		sb.append("</table>");
		sb.append("</body>");
		sb.append("</html>");
		mbp1.setContent( sb.toString(), "text/html")  ;
	  }
	
	public static void main(String arg[]) throws Exception{
	
	}
}
