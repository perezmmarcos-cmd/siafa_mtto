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
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.internet.MimeBodyPart;

public class SMTPTemp extends SMTPSender {
	private StringBuffer sb;
	
	public void collect(Message msg, String name, Object[]params) throws MessagingException,IOException {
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
		sb.append("<table border=\"0\" align=\"center\" width=\"900px\" cellspacing=\"0\"  font-size:14px\">");
		
		sb.append("<tr>");
		sb.append("<td style='font-size:10.0pt;font-family:\"Verdana\",\"sans-serif\";"+
					"color:#003399'  align=\"left\"><b>Estimado Cliente: </b></td><td>&nbsp;</td>");
		sb.append("</tr>");
		
		sb.append("<tr>");
		sb.append("<td style='font-size:10.0pt;font-family:\"Verdana\",\"sans-serif\";"+
					"color:#003399' align=\"left\">FINANMADRID MEXICO, S.A. de C.V. SOFOM ER agradece su confianza y preferencia de obtener su crédito automotriz con nosotros, asimismo le informamos que su recibo fiscal  ha sido realizado. </td><td>&nbsp;</td>");
		sb.append("</tr>");
		
		sb.append("<tr>");
		sb.append("<td style='font-size:10.0pt;font-family:\"Verdana\",\"sans-serif\";"+
					"color:#003399' align=\"left\">Adjunto sírvase encontrar la Factura Electrónica que acredita para los  efectos fiscales y de control que usted considere. </td><td>&nbsp;</td>");
		sb.append("</tr>");

		//Modificación 08/04/2022
		sb.append("<tr>");
		sb.append("<td style='font-size:10.0pt;font-family:\"Verdana\",\"sans-serif\";"+
					"color:#003399' align=\"left\">Como es de su conocimiento se dio a conocer la versión CFDi 4.0; para la preparación y cumplimiento en la emisión de este, solicitamos nos confirmen los siguientes datos con base en la información con la que se encuentra registrado ante el SAT, y que serán utilizados para generando sus comprobantes fiscales en caso de  no contar con dicha información no es posible realizar la emisión, así como no será posible que las siga recibiendo: </td><td>&nbsp;</td>");
		sb.append("</tr>");		

		sb.append("<tr>");
		sb.append("<td style='font-size:10.0pt;font-family:\"Verdana\",\"sans-serif\";"+
					"color:#003399' align=\"left\"><ul><li>Nombre o Razón Social tal y como viene en su Constancia Situación Fiscal</li><li>Régimen fiscal más reciente</li><li>Código postal de su domicilio fiscal</li><li>Adjuntar Constancia Situación Fiscal no mayor a dos meses.</li></td><td>&nbsp;</td>");
		sb.append("</tr>");
		
		sb.append("<tr>");
		sb.append("<td style='font-size:10.0pt;font-family:\"Verdana\",\"sans-serif\";"+
					"color:#003399' align=\"left\">Es importante considerar que tanto el régimen como la clave de uso fiscal deben ser conforme los publicados en el SAT catalogo CFDi Versión 4.0<br>Para el envío de esta información se debe realizar a <a href=\"mailto:contacto@finanmadrid.com.mx\">contacto@finanmadrid.com.mx</a> ; <a href=\"mailto:cicontacto@finanmadrid.com.mx\">cicontacto@finanmadrid.com.mx</a> </td><td>&nbsp;</td>");
		sb.append("</tr>");		

		sb.append("<tr>");
		sb.append("<td style='font-size:10.0pt;font-family:\"Verdana\",\"sans-serif\";"+
					"color:#003399' align=\"left\">En caso de no realizar la solicitud en forma y tiempo no será posible realizar facturación retroactiva, si no se generaran nuevamente a partir del siguiente mes en que realizase la solicitud. </td><td>&nbsp;</td>");
		sb.append("</tr>");		
		
		sb.append("<tr>");
		sb.append("<td style='font-size:10.0pt;font-family:\"Verdana\",\"sans-serif\";"+
					"color:#003399' align=\"left\">Este cambio estará aplicándose durante el mes de mayo del 2022. En caso de que la autoridad de Servicio de Administración Tributaria SAT, de un nuevo plazo para entrar a vigor la versión 4.0, se seguirá facturar en la versión 3.3 </td><td>&nbsp;</td>");
		sb.append("</tr>");		

		sb.append("<tr>");
		sb.append("<td style='font-size:10.0pt;font-family:\"Verdana\",\"sans-serif\";"+
					"color:#003399' align=\"left\">Actualización factura electrónica Reforma Fiscal 2022<br><a href=\"https://www.sat.gob.mx/consultas/43074/actualizacion-factura-electronica---reforma-fiscal-2022-\">https://www.sat.gob.mx/consultas/43074/actualizacion-factura-electronica---reforma-fiscal-2022-</a> </td><td>&nbsp;</td>");
		sb.append("</tr>");		
		
	
		
		
		
		
		sb.append("<tr>");
		sb.append("<td style='font-size:10.0pt;font-family:\"Verdana\",\"sans-serif\";"+
					"color:#003399' align=\"left\">Para la atención de aclaraciones sobre el cobro de su mensualidad, recibos pendientes, correcciones o actualizaciones de datos ponemos a su disposición. </td><td>&nbsp;</td>");
		sb.append("</tr>");
		
		sb.append("<tr>");
		sb.append("<td style='font-size:10.0pt;font-family:\"Verdana\",\"sans-serif\";"+
					"color:#003399'>Atentamente: </td><td>&nbsp;</td>");
		sb.append("</tr>");
		
		sb.append("<tr>");                                                                                                                          
		sb.append("						<td align='center' style='font-size:10.0pt;font-family:\"Verdana\",\"sans-serif\";"+
					"color:#003399'>	");
		sb.append("	<img src=\"cid:logo\" /><br></td>                               ");
		sb.append("</tr>"); 

		sb.append("<tr>");
		sb.append("<td style='font-size:10.0pt;font-family:\"Verdana\",\"sans-serif\";"+
					"color:#333399' align='center'><a "+
					"href=\"http://www.cibanco.com/es/cibanco/finanmadrid/\" title=\"http://www.cibanco.com/es/cibanco/finanmadrid/\">www.cibanco.com/es/cibanco/finanmadrid</a></td>");
		sb.append("</tr>");
		
		sb.append("<tr>");
		sb.append("<td style='font-size:10.0pt;font-family:\"Verdana\",\"sans-serif\";"+
					"color:#333399' align='center'>Tel: 55-51-40-69-00 </td>");
		sb.append("</tr>");
		
		sb.append("<tr>");
		sb.append("<td style='font-size:10.0pt;font-family:\"Verdana\",\"sans-serif\";"+
					"color:#333399' align='center'>Ext. 4903,4904,4905,4906,4909,4910,6921 </td>");
		sb.append("</tr>");
	
		sb.append("<tr>");
		sb.append("<td style='font-size:10.0pt;font-family:\"Verdana\",\"sans-serif\";"+
					"color:#333399' align='center'>Contacto Finanmadrid<br><a href=\"mailto:contacto@finanmadrid.com.mx\">contacto@finanmadrid.com.mx</a><br><a href=\"mailto:cicontacto@finanmadrid.com.mx\">cicontacto@finanmadrid.com.mx</a> </td>");
		sb.append("</tr>");
		sb.append("<tr>");
		

		sb.append("<tr>");
		sb.append("<td style='font-size:10.0pt;font-family:\"Verdana\",\"sans-serif\";"+
					"color:#333399' align='center'>" +
					"<img src=\"cid:sat1\" /><br>" +
					"<img src=\"cid:sat2\" /><br>" +
					"<img src=\"cid:sat3\" /><br>" +
					"<img src=\"cid:sat4\" /><br></td>");
		sb.append("</tr>");
		sb.append("<tr>");		
		

		sb.append("<tr>");
		sb.append("<td style='font-size:8.0pt;font-family:\"Verdana\",\"sans-serif\";"+
		"color:#333399' align='center'>");
		 sb.append("<p class=MsoNormal><span style='font-size:7.0pt;font-family:\"Arial\",\"sans-serif\";"+
				 
			"color:navy'><o:p>&nbsp;</o:p></span></p>"+

			"<p class=MsoNormal><span style='font-size:7.0pt;font-family:Webdings;"+
			"color:green'>P</span><span style='font-size:7.0pt'> </span><span"+
			"style='font-size:7.0pt;font-family:\"Verdana\",\"sans-serif\";color:green'>" +
			"</span><span style='font-size:7.0pt'> </span><span"+
			"style='font-size:7.0pt;font-family:Webdings;color:green'>Antes de "+
			"imprimir este correo electrónico piense bien si es necesario hacerlo: El medio"+
			"ambiente es cosa de todos.</span><span lang=ES"+
			"style='font-size:7.0pt;font-family:\"Times New Roman\",\"serif\"'><o:p></o:p></span></p>"+

			"<p class=MsoNormal><span lang=ES style='font-size:7.0pt;font-family:\"Arial\",\"sans-serif\";"+
			"color:navy'><o:p>&nbsp;</o:p></span></p>");
		
		
			sb.append("</td>");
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
