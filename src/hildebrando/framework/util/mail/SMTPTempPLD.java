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

public class SMTPTempPLD extends SMTPSenderPLD {
	private StringBuffer sb;
	
	
	public void collectSaldosAfavorCobra(Message msg, String name, Object[]params, String contrato, String fechaVencimiento, String cliente,Long dias) throws MessagingException,IOException {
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
		
		sb.append("<tr>");
		sb.append("<td>");
		sb.append("<br><br>");
		sb.append("</td>");
		sb.append("</tr>");

		sb.append("<tr>");
		sb.append("<td style='font-size:10.0pt;font-family:\"Verdana\",\"sans-serif\";"+
					"color:#003399' align=\"left\">"+contrato+" HA PASADO A ESTATUS DE POR_VALIDAR. <br><br>FECHA ENVIO: "+fechar+"<br> HORA ENVIO: "+horar+"</td><td>&nbsp;</td>");
		sb.append("</tr>");

		sb.append("</table>");
		sb.append("</body>");
		sb.append("</html>");
		mbp1.setContent( sb.toString(), "text/html")  ;
	  }
	
	
	public void collectSaldosAdmin(Message msg, String name, Object[]params, String contrato, String fechaVencimiento, String cliente,Long dias) throws MessagingException,IOException {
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
		
		sb.append("<tr>");
		sb.append("<td>");
		sb.append("<br><br>");
		sb.append("</td>");
		sb.append("</tr>");

		sb.append("<tr>");
		sb.append("<td style='font-size:10.0pt;font-family:\"Verdana\",\"sans-serif\";"+
					"color:#003399' align=\"left\"> CREDITO CON SALDO POR PAGAR: "+contrato+" CAMBIO DE ESTATUS A POR_PAGAR. <br><br>FECHA ENVIO: "+fechar+"<br> HORA ENVIO: "+horar+"</td><td>&nbsp;</td>");
		sb.append("</tr>");

		sb.append("</table>");
		sb.append("</body>");
		sb.append("</html>");
		mbp1.setContent( sb.toString(), "text/html")  ;
	  }
	
	
	public void collectSaldosTesoreria(Message msg, String name, Object[]params, String contrato, String fechaVencimiento, String cliente,Long dias) throws MessagingException,IOException {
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
		
		sb.append("<tr>");
		sb.append("<td>");
		sb.append("<br><br>");
		sb.append("</td>");
		sb.append("</tr>");

		sb.append("<tr>");
		sb.append("<td style='font-size:10.0pt;font-family:\"Verdana\",\"sans-serif\";"+
					"color:#003399' align=\"left\"> CREDITO CON SALDO PAGADO: "+contrato+" CAMBIO DE ESTATUS A PAGADO. <br><br>FECHA ENVIO: "+fechar+"<br> HORA ENVIO: "+horar+"</td><td>&nbsp;</td>");
		sb.append("</tr>");

		sb.append("</table>");
		sb.append("</body>");
		sb.append("</html>");
		mbp1.setContent( sb.toString(), "text/html")  ;
	  }
	
	
	
	public void collectSaldosAfavorObservacion(Message msg, String name, Object[]params, String contrato, String fechaVencimiento, String cliente,Long dias) throws MessagingException,IOException {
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
		
		sb.append("<tr>");
		sb.append("<td>");
		sb.append("<br><br>");
		sb.append("</td>");
		sb.append("</tr>");

		sb.append("<tr>");
		sb.append("<td style='font-size:10.0pt;font-family:\"Verdana\",\"sans-serif\";"+
					"color:#003399' align=\"left\"> CREDITO CON OBSERVACIONES: "+contrato+" CAMBIO DE ESTATUS A PAGADO. <br><br>FECHA ENVIO: "+fechar+"<br> HORA ENVIO: "+horar+"</td><td>&nbsp;</td>");
		sb.append("</tr>");

		sb.append("</table>");
		sb.append("</body>");
		sb.append("</html>");
		mbp1.setContent( sb.toString(), "text/html")  ;
	  }
	
	public void collectAprobadoCalidad(Message msg, String name, Object[]params, String contrato, String fechaVencimiento, String cliente,Long dias) throws MessagingException,IOException {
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
		
		sb.append("<tr>");
		sb.append("<td>");
		sb.append("<br><br>");
		sb.append("</td>");
		sb.append("</tr>");

		sb.append("<tr>");
		sb.append("<td style='font-size:10.0pt;font-family:\"Verdana\",\"sans-serif\";"+
					"color:#003399' align=\"left\"> "+contrato+" "+". <br><br>FECHA ENVIO: "+fechar+"<br> HORA ENVIO: "+horar+"</td><td> </td>");
		sb.append("</tr>");

		sb.append("</table>");
		sb.append("</body>");
		sb.append("</html>");
		mbp1.setContent( sb.toString(), "text/html")  ;
	  }
	
	
	public void collectInbound(Message msg, String name, Object[]params, String contrato, String fechaVencimiento, String cliente,Long dias) throws MessagingException,IOException {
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
		
		sb.append("<tr>");
		sb.append("<td>");
		sb.append("<br><br>");
		sb.append("</td>");
		sb.append("</tr>");

		sb.append("<tr>");
		sb.append("<td style='font-size:10.0pt;font-family:\"Verdana\",\"sans-serif\";"+
					"color:#003399' align=\"left\"> "+contrato+" "+". <br><br>FECHA ENVIO: "+fechar+"<br> HORA ENVIO: "+horar+"</td><td>&nbsp;</td>");
		sb.append("</tr>");

		sb.append("</table>");
		sb.append("</body>");
		sb.append("</html>");
		mbp1.setContent( sb.toString(), "text/html")  ;
	  }
	
	public void collectSaldosAfavorCron(Message msg, String name, Object[]params, String contrato, String fechaVencimiento, String cliente,Long dias) throws MessagingException,IOException {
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
		
		sb.append("<tr>");
		sb.append("<td>");
		sb.append("<br><br>");
		sb.append("</td>");
		sb.append("</tr>");

		sb.append("<tr>");
		sb.append("<td style='font-size:10.0pt;font-family:\"Verdana\",\"sans-serif\";"+
					"color:#003399' align=\"left\">LOS SIGUIENTES CONTRATOS TIENEN SALDO A FAVOR "+contrato+" NOTIFICAR AL CLIENTE PARA QUE MANDE LA DOCUMENTACIÓN REQUERIDA PARA DEVOLUCION "+". <br><br>FECHA ENVIO: "+fechar+"<br> HORA ENVIO: "+horar+"</td><td>&nbsp;</td>");
		sb.append("</tr>");

		sb.append("</table>");
		sb.append("</body>");
		sb.append("</html>");
		mbp1.setContent( sb.toString(), "text/html")  ;
	  }
	

	public void collectNotificacionAnalisis(Message msg, String name, Object[]params, String contrato, String fechaVencimiento, String cliente,Long dias) throws MessagingException,IOException {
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
		
		sb.append("<tr>");
		sb.append("<td>");
		sb.append("<br><br>");
		sb.append("</td>");
		sb.append("</tr>");

		sb.append("<tr>");
		sb.append("<td style='font-size:10.0pt;font-family:\"Verdana\",\"sans-serif\";"+
					"color:#003399' align=\"left\"> "+contrato+" "+". <br><br>FECHA ENVIO: "+fechar+"<br> HORA ENVIO: "+horar+"</td><td>&nbsp;</td>");
		sb.append("</tr>");

		sb.append("</table>");
		sb.append("</body>");
		sb.append("</html>");
		mbp1.setContent( sb.toString(), "text/html")  ;
	  }
	
	public void collect(Message msg, String name, Object[]params, String contrato, String fechaVencimiento, String cliente, Long dias) throws MessagingException,IOException {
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
		
		sb.append("<tr>");
		sb.append("<td>");
		sb.append("<br><br>");
		sb.append("</td>");
		sb.append("</tr>");

		sb.append("<tr>");
		sb.append("<td style='font-size:10.0pt;font-family:\"Verdana\",\"sans-serif\";"+
					"color:#003399' align=\"left\">EL CONTRATO NÚMERO "+contrato+" ESTA PRÓXIMO A VENCER (EN "+dias+" DIAS) CON FECHA "+fechaVencimiento+", FAVOR DE ACTUALIZAR DOCUMENTOS Y DATOS DEL EXPEDIENTE DEL CLIENTE MENCIONADO. <br><br>FECHA ENVIO: "+fechar+"<br> HORA ENVIO: "+horar+"</td><td>&nbsp;</td>");
		sb.append("</tr>");

		sb.append("</table>");
		sb.append("</body>");
		sb.append("</html>");
		mbp1.setContent( sb.toString(), "text/html")  ;
	  }
	
	public void collectPld(Message msg, String name, Object[]params, String tipo, String contrato, String inusualidad, String descripcion) throws MessagingException,IOException {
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
		
		sb.append("<tr>");
		sb.append("<td>");
		sb.append("<br><br>");
		sb.append("</td>");
		sb.append("</tr>");

		if(contrato.equals("")){
			sb.append("<tr>");
			sb.append("<td style='font-size:10.0pt;font-family:\"Verdana\",\"sans-serif\";"+
						"color:#003399' align=\"left\">Se ha registrado en el módulo el siguiente reporte: <br><br>Tipo de reporte: "+tipo+"<br>Inusualidad principal detectada: "+inusualidad+"<br><br>FECHA ENVIO: "+fechar+"<br> HORA ENVIO: "+horar+"</td><td>&nbsp;</td>");
			sb.append("</tr>");
		}else{
			sb.append("<tr>");
			sb.append("<td style='font-size:10.0pt;font-family:\"Verdana\",\"sans-serif\";"+
						"color:#003399' align=\"left\">Se ha registrado en el módulo el siguiente reporte: <br><br>Tipo de reporte: "+tipo+"<br>No. de contrato o solicitud: "+contrato+"<br>Inusualidad principal detectada: "+inusualidad+"<br><br>FECHA ENVIO: "+fechar+"<br> HORA ENVIO: "+horar+"</td><td>&nbsp;</td>");
			sb.append("</tr>");
		}

		sb.append("</table>");
		sb.append("</body>");
		sb.append("</html>");
		mbp1.setContent( sb.toString(), "text/html")  ;
	  }

	public void collectReestructuraCobranza(Message msg, String name, Object[]params, String contrato, String fechaVencimiento, String cliente,Long dias) throws MessagingException,IOException {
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
		
		sb.append("<tr>");
		sb.append("<td>");
		sb.append("<br><br>");
		sb.append("</td>");
		sb.append("</tr>");

		sb.append("<tr>");
		sb.append("<td style='font-size:10.0pt;font-family:\"Verdana\",\"sans-serif\";"+
					"color:#003399' align=\"left\"> "+contrato+" "+". <br><br>FECHA ENVIO: "+fechar+"<br> HORA ENVIO: "+horar+"</td><td> </td>");
		sb.append("</tr>");

		sb.append("</table>");
		sb.append("</body>");
		sb.append("</html>");
		mbp1.setContent( sb.toString(), "text/html")  ;
	  }
	
	
	public void collectReestructuraFormalizacion(Message msg, String name, Object[]params, String contrato, String fechaVencimiento, String cliente,Long dias) throws MessagingException,IOException {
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
		
		sb.append("<tr>");
		sb.append("<td>");
		sb.append("<br><br>");
		sb.append("</td>");
		sb.append("</tr>");

		sb.append("<tr>");
		sb.append("<td style='font-size:10.0pt;font-family:\"Verdana\",\"sans-serif\";"+
					"color:#003399' align=\"left\"> "+contrato+" "+"<br><br>FECHA ENVIO: "+fechar+"<br> HORA ENVIO: "+horar+"</td><td> </td>");
		sb.append("</tr>");

		sb.append("</table>");
		sb.append("</body>");
		sb.append("</html>");
		mbp1.setContent( sb.toString(), "text/html")  ;
	  }
	
	public void collectAvisoClienteFormalizacion(Message msg, String name, Object[]params, String contrato, String fechaVencimiento, String cliente,Long dias) throws MessagingException,IOException {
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
		
		sb.append("<tr>");
		sb.append("<td>");
		sb.append("<br><br>");
		sb.append("</td>");
		sb.append("</tr>");

		sb.append("<tr>");
		sb.append("<td style='font-size:10.0pt;font-family:\"Verdana\",\"sans-serif\";"+
					"color:#003399' align=\"left\"> "+contrato+" "+"<br><br>FECHA ENVIO: "+fechar+"<br> HORA ENVIO: "+horar+"</td><td> </td>");
		sb.append("</tr>");

		sb.append("</table>");
		sb.append("</body>");
		sb.append("</html>");
		mbp1.setContent( sb.toString(), "text/html")  ;
	  }
	
	
	public void collectReestructuraAnalisis(Message msg, String name, Object[]params, String contrato, String fechaVencimiento, String cliente,Long dias) throws MessagingException,IOException {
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
		
		sb.append("<tr>");
		sb.append("<td>");
		sb.append("<br><br>");
		sb.append("</td>");
		sb.append("</tr>");

		sb.append("<tr>");
		sb.append("<td style='font-size:10.0pt;font-family:\"Verdana\",\"sans-serif\";"+
					"color:#003399' align=\"left\"> "+contrato+" "+". <br><br>FECHA ENVIO: "+fechar+"<br> HORA ENVIO: "+horar+"</td><td> </td>");
		sb.append("</tr>");

		sb.append("</table>");
		sb.append("</body>");
		sb.append("</html>");
		mbp1.setContent( sb.toString(), "text/html")  ;
	  }
	
	public void collectPldOper(Message msg, String name, Object[]params, String contrato, Long solicitud) throws MessagingException,IOException {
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
		
		sb.append("<tr>");
		sb.append("<td>");
		sb.append("<br><br>");
		sb.append("</td>");
		sb.append("</tr>");

		if(contrato != null && solicitud != null){
			sb.append("<tr>");
			sb.append("<td style='font-size:10.0pt;font-family:\"Verdana\",\"sans-serif\";"+
						"color:#003399' align=\"left\">Se encuentra por atender el siguiente reporte confidencial por vencimiento a 30 días naturales: <br><br>No. de contrato o solicitud: "+contrato+"/"+solicitud+"<br><br>FECHA ENVIO: "+fechar+"<br> HORA ENVIO: "+horar+"</td><td>&nbsp;</td>");
			sb.append("</tr>");
		}else if(contrato != null){
			sb.append("<tr>");
			sb.append("<td style='font-size:10.0pt;font-family:\"Verdana\",\"sans-serif\";"+
						"color:#003399' align=\"left\">Se encuentra por atender el siguiente reporte confidencial por vencimiento a 30 días naturales: <br><br>No. de contrato o solicitud: "+contrato+"<br><br>FECHA ENVIO: "+fechar+"<br> HORA ENVIO: "+horar+"</td><td>&nbsp;</td>");
			sb.append("</tr>");
		}else if(solicitud != null){
			sb.append("<tr>");
			sb.append("<td style='font-size:10.0pt;font-family:\"Verdana\",\"sans-serif\";"+
						"color:#003399' align=\"left\">Se encuentra por atender el siguiente reporte confidencial por vencimiento a 30 días naturales: <br><br>No. de contrato o solicitud: "+solicitud+"<br><br>FECHA ENVIO: "+fechar+"<br> HORA ENVIO: "+horar+"</td><td>&nbsp;</td>");
			sb.append("</tr>");
		}else {
			sb.append("<tr>");
			sb.append("<td style='font-size:10.0pt;font-family:\"Verdana\",\"sans-serif\";"+
						"color:#003399' align=\"left\">Se encuentra por atender el siguiente reporte confidencial por vencimiento a 30 días naturales: <br><br>No. de contrato o solicitud: <br><br>FECHA ENVIO: "+fechar+"<br> HORA ENVIO: "+horar+"</td><td>&nbsp;</td>");
			sb.append("</tr>");
		}

		sb.append("</table>");
		sb.append("</body>");
		sb.append("</html>");
		mbp1.setContent( sb.toString(), "text/html")  ;
	  }
	
	public static void main(String arg[]) throws Exception{
	
	}
	
	
}
