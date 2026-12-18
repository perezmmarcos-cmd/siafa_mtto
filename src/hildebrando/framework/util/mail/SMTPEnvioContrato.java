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

public class SMTPEnvioContrato extends SMTPSenderEnvContrato {
	private StringBuffer sb;
	
	@Override
	public void collect(Message msg, String name, Object[]params) throws MessagingException,IOException {
		sb = new StringBuffer();
		String cliente= (String) params[0];
		String fechaFirma=(String) params[1];
		String lugar = "Ciudad de Mexico";
		String contrato= (String) params[3];
		String producto  ="Credito Automotriz";
		String monto= "$ "  +  (String) params[4];;
		String Plazo= (String) params[5] + " meses";
		String fechaInicio= (String) params[6];//"DD/MM/AAAA";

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
		sb.append("<p>Estimado Cliente <strong>"+cliente+"</strong></p>");
		sb.append("<p><br />Le comunicamos la contrataci&oacute;n del Cr&eacute;dito Automotriz n&uacute;mero <strong>"+contrato+"</strong> a su nombre, con las siguientes caracter&iacute;sticas:</p>");
		sb.append("<p>&nbsp;</p>");
		sb.append("<div class='tabla-principal'>");
		
		sb.append(	"<table style='width: 60%;border-collapse: collapse;margin: 0 auto;'  border='1'>");
		sb.append("<tbody>");
		sb.append("<tr style='height: 18px;'>");
		sb.append("<td style='width: 30%; text-align: right; height: 18px;background-color: rgb(211, 208, 211);'>Fecha de Firma:&nbsp;&nbsp;</td>");
		sb.append("<td style='width: 70%; height: 18px;'>"+fechaFirma+"</td>");
		sb.append("</tr>");
		sb.append("<tr style='height: 18px;'>");
		sb.append("<td style='width: 30%; text-align: right; height: 18px;background-color: rgb(211, 208, 211);'>Lugar:&nbsp;&nbsp;</td>");
		sb.append("<td style='width: 70%; height: 18px;'>Ciudad de M&eacute;xico</td>");
		sb.append("</tr>");
		sb.append("<tr style='height: 18px;'>");
		sb.append("<td style='width: 30%; text-align: right; height: 18px;background-color: rgb(211, 208, 211);'>N&uacute;mero de Cr&eacute;dito:&nbsp;&nbsp;</td>");
		sb.append("<td style='width: 70%; height: 18px;'>"+contrato+"</td>");
		sb.append("</tr>");
		sb.append("<tr style='height: 18px;'>");
		sb.append("<td style='width: 30%; text-align: right; height: 18px;background-color: rgb(211, 208, 211);'>Producto:&nbsp;&nbsp;</td>");
		sb.append("<td style='width: 70%; height: 18px;'>"+producto+"</td>");
		sb.append("</tr>");
		sb.append("<tr style='height: 18px;'>");
		sb.append("<td style='width: 30%; text-align: right; height: 18px;background-color: rgb(211, 208, 211);'>Monto de Credito:&nbsp;&nbsp;</td>");
		sb.append("<td style='width: 70%; height: 18px;'>"+monto+"</td>");
		sb.append("</tr>");
		sb.append("<tr style='height: 18px;'>");
		sb.append("<td style='width: 30%; text-align: right; height: 18px;background-color: rgb(211, 208, 211);'>Plazo:&nbsp;&nbsp;</td>");
		sb.append("<td style='width: 70%; height: 18px;'>"+Plazo+"</td>");
		sb.append("</tr>");
		sb.append("<tr style='height: 18px;'>");
		sb.append("<td style='width: 30%; text-align: right; height: 18px;background-color: rgb(211, 208, 211);'>Inicio de Mensualidades:&nbsp;&nbsp;</td>");
		sb.append("<td style='width: 70%; height: 18px;'>"+fechaInicio+"</td>");
		sb.append("</tr>");
		sb.append("</tbody>");
		sb.append("</table>");
		sb.append("</div>");
		sb.append("<p>&nbsp;</p>");
		sb.append("<p>En caso de duda o aclaraci&oacute;n, favor de comunicarse a FINANMADRID MEXICO SA DE CV SOFOM ER a los n&uacute;meros telef&oacute;nicos siguientes:</p>");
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
