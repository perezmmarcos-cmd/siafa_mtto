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

public class SMTPEnvioAprobado extends SMTPSenderEnvioAprobado {
	private StringBuffer sb;
	
	@Override
	public void collect(Message msg, String name, Object[]params) throws MessagingException,IOException {
		sb = new StringBuffer();
		String cliente= (String) params[0];
		String fechaFirma=(String) params[1];
		String Plazo= (String) params[2] + " meses";
		String producto  ="Credito Automotriz";
		String monto= "$ "  +  (String) params[3];
		

	  	sb.append("<html xmlns=\"http://www.w3.org/1999/xhtml\'>");
		sb.append("<head>");
		sb.append("<meta http-equiv=\"Content-Type\" content=\"text/html; charset=iso-8859-1\" />");
		sb.append("<style type='text/css' id='gwd-text-style'>");
		sb.append(".tabla-principal {");
		sb.append("	margin: 0 auto;");
		sb.append("}");
		sb.append("</style>");
		sb.append("</head>");
		sb.append("<body>");
//		sb.append("<p ><strong  style='width: 30%; text-align: right; height: 18px;background-color: rgb(255,255,0);'>CORREO DE PRUEBA</strong></p>");
		sb.append("<p>Apreciable <strong>"+cliente+"</strong></p>");
		sb.append("<p><br />"+ "Por este medio se le informa que su Solicitud de Cr&eacute;dito con Finanmadrid, se encuentra aprobado. ");
		sb.append("<p>&nbsp;</p>");
		sb.append("<div class='tabla-principal'>");
		
		sb.append(	"<table style='width: 50%;border-collapse: collapse;margin: 0 auto;'  border='0'>");
		sb.append("<tbody>");
		sb.append("<tr style='height: 18px;'>");
		sb.append("<td style='width: 30%; text-align: left; height: 18px;'>Fecha de Operacion:&nbsp;&nbsp;</td>");
		sb.append("<td style='width: 70%; height: 18px;'>"+fechaFirma+"</td>");
		sb.append("</tr>");
//		sb.append("<tr style='height: 18px;'>");
//		sb.append("<td style='width: 30%; text-align: right; height: 18px;background-color: rgb(211, 208, 211);'>Lugar:&nbsp;&nbsp;</td>");
//		sb.append("<td style='width: 70%; height: 18px;'>Ciudad de M&eacute;xico</td>");
//		sb.append("</tr>");
//		sb.append("<tr style='height: 18px;'>");
//		sb.append("<td style='width: 30%; text-align: right; height: 18px;background-color: rgb(211, 208, 211);'>N&uacute;mero de Cr&eacute;dito:&nbsp;&nbsp;</td>");
//		sb.append("<td style='width: 70%; height: 18px;'>"+"dsfsdfsd"+"</td>");
//		sb.append("</tr>");
//		sb.append("<tr style='height: 18px;'>");
//		sb.append("<td style='width: 30%; text-align: right; height: 18px;background-color: rgb(211, 208, 211);'>Producto:&nbsp;&nbsp;</td>");
//		sb.append("<td style='width: 70%; height: 18px;'>"+producto+"</td>");
//		sb.append("</tr>");
		sb.append("<tr style='height: 18px;'>");
		sb.append("<td style='width: 30%; text-align: left; height: 18px;'>Monto a financiar:</td>");
		sb.append("<td style='width: 70%; height: 18px;'>"+monto+"</td>");
		sb.append("</tr>");
		sb.append("<tr style='height: 18px;'>");
		sb.append("<td style='width: 30%; text-align: left; height: 18px;'>Plazo:&nbsp;&nbsp;</td>");
		sb.append("<td style='width: 70%; height: 18px;'>"+Plazo+"</td>");
		sb.append("</tr>");
//		sb.append("<tr style='height: 18px;'>");
//		sb.append("<td style='width: 30%; text-align: right; height: 18px;background-color: rgb(211, 208, 211);'>Inicio de Mensualidades:&nbsp;&nbsp;</td>");
//		sb.append("<td style='width: 70%; height: 18px;'>"+fechaFirma+"</td>");
//		sb.append("</tr>");
		sb.append("</tbody>");
		sb.append("</table>");
		sb.append("</div>");
		sb.append("<p>&nbsp;</p>");
		sb.append("<p>En caso de no reconocer esta operaci&oacute;n, comun&iacute;quese a Finanmadrid a los n&uacute;meros telef&oacute;nicos siguientes:</p>");
		sb.append("<p>Desde la Ciudad de M&eacute;xico : 55 1100 2400</p>");
		sb.append("<p>Desde el Interior de la Rep&uacute;blica : 800 388 8080</p>");
		sb.append("<p>Reciba un cordial saludo.</p>");
		sb.append("<p>&nbsp;</p>");
		sb.append("<p><img src=\'cid:logo\' alt='logo' width='299 height='117' /></p>");
		sb.append("<p>&nbsp;</p>");
		sb.append("</body>");
		sb.append("</html>");
		mbp1.setContent( sb.toString(), "text/html")  ;
	  }
	
	public static void main(String arg[]) throws Exception{
	
	}

	
}
