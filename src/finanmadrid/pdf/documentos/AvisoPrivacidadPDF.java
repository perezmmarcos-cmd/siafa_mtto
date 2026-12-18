package finanmadrid.pdf.documentos;

import hildebrando.framework.logging.Logger;

import java.awt.Color;
import java.io.ByteArrayOutputStream;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import com.lowagie.text.Chunk;
import com.lowagie.text.Document;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.Image;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Phrase;
import com.lowagie.text.Rectangle;
import com.lowagie.text.pdf.ColumnText;
import com.lowagie.text.pdf.PdfContentByte;
import com.lowagie.text.pdf.PdfPageEventHelper;
import com.lowagie.text.pdf.PdfWriter;

import finanmadrid.actions.SiafaAction;
import finanmadrid.beans.activacion.OperacionBean;
import finanmadrid.comun.dominio.DataHard;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.activacion.ActivaManejador;
import finanmadrid.exceptions.FinanMadridException;

public class AvisoPrivacidadPDF extends SiafaAction{
	private static Log log = LogFactory.getLog(AvisoPrivacidadPDF.class);

	private Font t7n = FontFactory.getFont(FontFactory.COURIER, 8, Font.BOLD, new Color(0x00, 0x00, 0x00));
	private Font t7 = FontFactory.getFont(FontFactory.COURIER, 8, Font.NORMAL, new Color(0x00, 0x00, 0x00));
	private Font pagina = FontFactory.getFont(FontFactory.HELVETICA, 12, Font.BOLD, new Color(0x00, 0x00, 0x00));

	public ActionForward init(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": Generando Aviso de Privacidad..");
			request.getContextPath();
			generaRelacion(request, response);
			return null;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error al Generar Aviso de Privacidad.");		}
		
	}
	
	/**
	 * 
	 * @param req
	 * @param res
	 */
	private void generaRelacion(HttpServletRequest req, HttpServletResponse res) {
	    try {
	    	ActivaManejador handler = new ActivaManejador(); 
	        OperacionBean oper = handler.prntOpera(Parser.mkLong(req.getParameter("idOper")));
	        if(oper == null){
	        	res.sendRedirect("errorPage.jsp");
		        Logger.log(Logger.ERROR,"error al no hay datos en db");
		        return;
	        }
	    	Document document = new Document();
	    	ByteArrayOutputStream baos = new ByteArrayOutputStream();
	    	PdfWriter writer =PdfWriter.getInstance(document, baos);
	    	
	    	HeaderFooter event = new HeaderFooter();
	        writer.setBoxSize("art", new Rectangle(36, 36, 559, 806));
	        writer.setPageEvent(event);	    	
	    	
	    	document.open();
	    	document.add(generaLogo(req)); 
	    	//document.add(avisoPrivacidadTitulo());
	    	tablaAvisoPrivacidad(document, writer, oper);
	    	if (document!=null)
	    		document.close(); 
	    	if(true){
	    		res.setContentType("application/pdf");
	    		res.setContentLength(baos.size());
	    		ServletOutputStream out = res.getOutputStream();
	    		baos.writeTo(out);
	    		out.flush();
	    	} 
	    } catch (Exception ie) {
	    	Logger.log(Logger.ERROR, "En: " + ie.toString());
	    } 
	}

	/**
	 * genera logo de finanmadrid
	 * @param req
	 * @return
	 */
	private Paragraph generaLogo(HttpServletRequest req){
	 	Paragraph para = new Paragraph();
		para.add("\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t");
		try{
		para.setAlignment(Element.ALIGN_LEFT);
    	Image jpg;
    	Chunk ch;
    	jpg = Image.getInstance(DataHard.ADDSERV + "logo.gif");
    	jpg.scalePercent(55);
    	ch = new Chunk(jpg, 0, -5);
    	para.add(ch);
	    } catch (Exception e) {
	    	Logger.log(Logger.ERROR, "Excepcion que esta ocurriendo por la imagen");
	    }
		return para;
	}
	
	/**
	 * muestra titulo de aviso de privacidad
	 * @return
	 * @throws FinanMadridException
	 */
//	private Paragraph avisoPrivacidadTitulo()throws FinanMadridException{
//		try {
//			Paragraph para = new Paragraph();
//			para.add(new Phrase("" ,pagina));
//			Paragraph pp = new Paragraph(new Phrase("Aviso de Privacidad\n\n", pagina));
//			para.setAlignment(Element.ALIGN_CENTER);
//			para.add(pp);
//			return para;
//			
//		} catch (Exception e) {
//			e.printStackTrace();
//			throw new FinanMadridException(e, "error.general", "Error en avisoPrivacidadTitulo.");
//		}
//	}

	/**
	 * Muestra la información de la carta de aviso de privacidad
	 * @param document
	 * @param writer
	 * @param oper
	 */
	private void tablaAvisoPrivacidad(Document document, PdfWriter writer, OperacionBean oper) {
		Paragraph p2;
		Phrase pr0,pr1,pr2,pr3,pr4,pr5,pr6,pr7,pr8,pr9,pr10,pr11,pr12,pr13,pr14,pr15,pr16,pr17,pr18,pr19,pr20,pr21,pr22,pr23,pr24,pr25,pr26,pr27,pr28,pr29,pr30, pr31,pr21a,pr21b,pr21c,pr21d,pr21e,pr21f,pr21g,pr21h,pr21i,pr21j,pr21k,pr21l,pr21m,prr21k,prr21l,prr21m,prr21n;
		try {

		      PdfContentByte cb = writer.getDirectContent();
		      ColumnText ct = new ColumnText(cb);
		      ct.setAlignment(Element.ALIGN_JUSTIFIED);
      
      		pr0 = new Phrase(10, "", t7);
			pr0.add(new Phrase(10, "" +
			"FINANMADRID México S.A. de C.V. SOFOM E.R. (FINANMADRID)," +
			"", t7n));	
			ct.addText(pr0);
			
			pr1 = new Phrase(10, "", t7n);
			pr1.add(new Phrase(10, "" +
			"con domicilio en Calzada Mariano Escobedo N° 595, Col Polanco V Sección, Miguel Hidalgo, Ciudad de Mexico, Código postal 11560 " +
			"" +
			", es el responsable del uso y protección de sus datos personales, y al respecto le informa lo siguiente:\n\n" +
			"", t7));
			ct.addText(pr1);  

	      	pr2 = new Phrase(10, "¿Para qué fines utilizaremos sus datos personales?\n", t7n);
	      	ct.addText(pr2);

      		pr3 = new Phrase(10, "", t7);
			pr3.add(new Phrase(10, "" +
  				"Las finalidades primarias para las cuales recabamos sus datos personales" +
  				", son las siguientes: " +
  				"\n" +
  				"" +
  				"" +
  				"- Identificarlo (acreditar su identidad).\n" +
  				"- Proporcionarle asesoría sobre los productos y/o servicios financieros que ofrecemos.\n" +
  				"- Dar trámite a sus solicitudes y realizar las gestiones necesarias para analizar si cumple con los requisitos necesarios para poder proporcionarle nuestros productos y/o servicios financieros.\n" +
  				"- Integrar y administrar su expediente físico y digital.\n" +
  				"- Informarle sobre actualizaciones o cambios en los productos y/o servicios financieros que tenga contratados con nosotros.\n" +
  				"- Cumplir con las obligaciones derivadas de cualquier relación jurídica que se genere entre la Institución y usted por la prestación de los Servicios.\n" +
  				"- Cumplir con obligaciones de carácter comercial y fiscal, así como a leyes, reglamentos y disposiciones legales aplicables.\n", t7));
			ct.addText(pr3);
			
	      	pr4 = new Phrase(10, "Asimismo, utilizaremos su información personal para las siguientes finalidades secundarias que no son necesarias para proporcionarle nuestros productos o servicios financieros:\n", t7);
	      	ct.addText(pr4);

      		pr5 = new Phrase(10, "", t7);
			pr5.add(new Phrase(10, "" +
  				"- Ofrecerle y comercializar otros o nuevos productos y/o servicios financieros propios o de cualquiera de las empresas subsidiarias, asociadas, comisionistas o sociedades integrantes del Grupo al que pertenece FINANMADRID.\n" +
  				"- Informarle sobre promociones, ofertas y publicidad relacionadas con nuestros productos financieros.\n" +
  				
  				"Desde el momento que usted llene cualquier solicitud para contratar alguno de los servicios o productos con FINANMADRID, usted cuenta con la facultad de manifestar su oposición al tratamiento de sus datos personales. Oponerse a las finalidades secundarias, no podrá ser un motivo para que le neguemos los servicios y productos que solicita o contrata con nosotros.\n" +
  				"\n", t7));
  				ct.addText(pr5);
  				
  		      	pr6 = new Phrase(10, "¿Qué datos personales recabamos y utilizamos sobre usted?\n", t7n);
  		      	ct.addText(pr6);
  				
  	      		pr7 = new Phrase(10, "", t7);
  				pr7.add(new Phrase(10, "" +
  				"" +
  				"Para llevar a cabo las finalidades descritas en el presente aviso de privacidad, utilizaremos datos personales de identificación, contacto, laborales, académicos, financieros y patrimoniales. Asimismo, cuando usted acude a alguna de nuestras oficinas es videograbado por nuestras cámaras de seguridad recabando de esta manera sus características físicas. Las imágenes captadas por las cámaras de videovigilancia serán utilizadas para su identificación, su seguridad y la del personal que labora en FINANMADRID.\n" +
  				"Para aquellas personas a las que FINANMADRID solicite referencias personales de los Titulares, que pretendan contratar un servicio o producto de los ofrecidos por este, se informa al conyugue u obligado solidario que se recabarán de forma indirecta sus datos personales correspondientes a identificación, contacto, académicos y laborarles. En ningún caso, se le solicitaran datos personales sensibles.\n" +
  				"FINANMADRID al realizar actividades de cobranza recabará indirectamente datos personales para contactarlo, por medio de fuentes públicas y/o por medio de los datos de contacto que usted haya proporcionado. En ningún caso, se le solicitaran datos personales sensibles.\n" +
  				"", t7));
  				ct.addText(pr7);
  				
  		      	pr8 = new Phrase(10, "\n¿Con quién compartimos sus datos personales?\n", t7n);
  		      	ct.addText(pr8);

  	      		pr9 = new Phrase(10, "", t7);
  				pr9.add(new Phrase(10, "" +
  				"De ser necesario realizar un estudio socioeconómico para analizar si es candidato sujeto a crédito, usted deberá autorizar la transferencia de sus datos personales con una agencia investigadora que realizará el análisis de esta evaluación:\n\n" +
  				"[ ]Acepto la transferencia de mis datos personales para este fin.\n\n" +
  				"[ ]No acepto la transferencia de mis datos personales para este fin.\n\n", t7));
  				ct.addText(pr9);
  				
  		      	pr10 = new Phrase(10, "Las transferencias de datos personales en las que no es necesario que FINANMADRID le solicite su consentimiento son cuando se comparten sus datos personales con las empresas filiales y subsidiarias del Grupo al que pertenece FINANMADRID, para ofrecimiento de sus productos y/o servicios, mismas que podrán contactarlo directamente a través de su número telefónico o correo electrónico. ", t7);
  		      	ct.addText(pr10);
  				
  	      		pr11 = new Phrase(10, "", t7);
  				pr11.add(new Phrase(10, "" +
  				"Asimismo, con nuestros proveedores que coadyuven en la prestación de los productos y servicios contratados como servicio de localización satelital y/o seguro de auto, de ser el caso con despachos de cobranza en caso de atraso en sus pagos o al realizar venta de cartera. También se podrán transferir con las instituciones que legalmente lo soliciten, de acuerdo a lo mencionado en el artículo 37 de la Ley Federal de Protección de Datos Personales en Posesión de los Particulares.\n" +
  				"\n", t7));
  				ct.addText(pr11);
  				
  				pr12 = new Phrase(10,"¿Cómo puede revocar su consentimiento para el uso y tratamiento de sus datos personales?" +
  				"\n", t7n);
  				ct.addText(pr12);
  				
  				pr13 = new Phrase(10, "", t7);
  				pr13.add(new Phrase(10, "" +
  				"Usted puede revocar el consentimiento que, en su caso, nos haya otorgado para el tratamiento de sus datos personales. Sin embargo, es importante que tenga en cuenta que no en todos los casos podremos atender su solicitud o concluir el uso de forma inmediata, ya que es posible que por alguna obligación " +
  				"", t7));
  				ct.addText(pr13);
  				
  				
  				pr14 = new Phrase(10,"comercial, jurídica, normativa y/o legal ", t7n);
  				ct.addText(pr14);
  				
  				pr15 = new Phrase(10, "", t7);
  				pr15.add(new Phrase(10, "" +
  				"requiramos seguir tratando sus datos personales. Para revocar su consentimiento deberá seguir el procedimiento del Ejercicio de los Derechos ARCO mencionado dentro del presente Aviso de Privacidad." +
  				"\n", t7));
  				ct.addText(pr15);
  				
  				pr16 = new Phrase(10,"\n¿Cómo puede acceder, rectificar o cancelar sus datos personales, u oponerse a su uso (Ejercicio de los derechos Arco)?\n", t7n);
  				ct.addText(pr16);
  				
  				pr17 = new Phrase(10, "", t7);
  				pr17.add(new Phrase(10, "" +
  				"Usted tiene derecho a conocer que datos personales tenemos de usted, para que los utilizamos y las condiciones del uso que les damos (Acceso). Asimismo, es su derecho solicitar la corrección de su información personal en caso de que este desactualizada, sea inexacta o incompleta (Rectificación); que la eliminemos de nuestros registros o bases de datos cuando considere que la misma no está siendo utilizada conforme a los principios, deberes y obligaciones previstas en la normativa (Cancelación); así como oponerse al uso de sus datos personales para fines específicos (Oposición), los cuales se conocen como derechos ARCO. Para ejercer estos derechos debe llenar el formato de Derechos ARCO, el cual podrá obtener de nuestra página web www.finanmadrid.com.mx, dicha solicitud la debe enviar a la cuenta de correo electrónico oficialdeprivacidad@finanmadrid.com.mx, la cual, deberá contener copia de su identificación oficial y/o de su representante legal y la documentación que avale su solicitud.\n", t7));
  				ct.addText(pr17);
  				
  				pr18 = new Phrase(10,"En caso de requerir información adicional para atender su solicitud, le será notificado por correo electrónico a través de la cuenta oficialdeprivacidad@finanmadrid.com.mx, tendrá 10 días hábiles para responder. Una vez que se cuente con la documentación completa, se atenderá su solicitud de Derechos ARCO y se le dará respuesta en un tiempo no mayor a 20 días hábiles por correo electrónico.\n", t7);
  				ct.addText(pr18);
  				
  				pr19 = new Phrase(10, "", t7);
  				pr19.add(new Phrase(10, "" +
  				"\n¿A quién puedo contactar para conocer el estatus de mi solicitud de Derechos ARCO?\n", t7n));
  				ct.addText(pr19);
  				
  				pr20 = new Phrase(10,"Los datos del departamento que dará trámite a las solicitudes para el ejercicio de los derechos ARCO, así como atender cualquier duda que pudiera tener respecto al tratamiento de su información son los siguientes:\n", t7);
  				ct.addText(pr20);
  				
//  				pr21 = new Phrase(10, "", t7);
//  				pr21.add(new Phrase(10, "\n" +
//  				"Departamento: Coordinación de Protección de Datos Personales.\n" +
//  				"Correo electrónico: oficialdeprivacidad@finanmadrid.com.mx\n" +
//  				"Número telefonico: 52291313 Ext. 0405 y 0407.\n" +
//  				"Horario de atención: 9:00 a 17:00 horas.\n" +
//  				"Ubicación: Paseo de las Palmas 210 P2, Col. Lomas de Chapultepec, Delegación Miguel Hidalgo, C.P. 11000, Ciudad de México.\n\n", t7));
//  				ct.addText(pr21);

  				
  				/////////////////
  				
  				pr21a = new Phrase(10, "", t7);
  				pr21a.add(new Phrase(10, "\n" +
  				"Departamento:" +
  				"", t7));
  				ct.addText(pr21a);
  				
  				pr21b = new Phrase(10, "", t7);
  				pr21b.add(new Phrase(10, "" +
  				"Coordinación de Protección de Datos Personales.\n" +
  				"", t7n));
  				ct.addText(pr21b);
  				
  				pr21c = new Phrase(10, "", t7);
  				pr21c.add(new Phrase(10, "" +
  				"Correo electrónico:            " +
  				"\n", t7));
  				ct.addText(pr21c);
  				
  				pr21d = new Phrase(10, "", t7);
  				pr21d.add(new Phrase(10, "" +
  				"oficialdeprivacidad@finanmadrid.com.mx\n" +
  				"", t7n));
  				ct.addText(pr21d);
  				
  				pr21e = new Phrase(10, "", t7);
  				pr21e.add(new Phrase(10, "" +
  				"Número telefonico:" +
  				"", t7));
  				ct.addText(pr21e);
  				
  				pr21f = new Phrase(10, "", t7);
  				pr21f.add(new Phrase(10, "" +
  				"52291313 Ext. 0405 y 0407\n" +
  				"", t7n));
  				ct.addText(pr21f);
  				
  				pr21g = new Phrase(10, "", t7);
  				pr21g.add(new Phrase(10, "" +
  				"Horario de atención:" +
  				"", t7));
  				ct.addText(pr21g);
  				
  				pr21h = new Phrase(10, "", t7);
  				pr21h.add(new Phrase(10, "" +
  				"9:00 a 17:00 horas." +
  				"", t7n));
  				ct.addText(pr21h);
  				
  				pr21i = new Phrase(10, "", t7);
  				pr21i.add(new Phrase(10, "\n" +
  				"" +
  				"Ubicación: ", t7));
  				ct.addText(pr21i);
  				
  				pr21j = new Phrase(10, "", t7);
  				pr21j.add(new Phrase(10, "" +
  				"Paseo de las Palmas 210 P2, Col. Lomas de Chapultepec, Delegación Miguel Hidalgo, C.P. 11000, Ciudad de México.\n\n", t7n));
  				ct.addText(pr21j);
  				/////////////////
  				
  				
  				pr22 = new Phrase(10,"Si usted considera que su derecho de protección de datos personales ha sido lesionado por alguna conducta de nuestros empleados o de nuestras respuestas, presume que en el tratamiento de sus datos personales existe alguna violación a las disposiciones previstas en la Ley Federal de Protección de Datos Personales en Posesión de los Particulares, podrá interponer la queja o denuncia correspondiente ante el INAI, para mayor información visite www.inai.org.mx\n", t7);
  				ct.addText(pr22);
  				
  				pr23 = new Phrase(10, "", t7);
  				pr23.add(new Phrase(10, "" +
  				"\n¿Cómo puede limitar el uso o divulgación de su información personal?" +
  				"\n", t7n));
  				ct.addText(pr23);
  				
  				pr24 = new Phrase(10,"", t7n);
  				ct.addText(pr24);
  				
  				pr25 = new Phrase(10, "", t7);
  				pr25.add(new Phrase(10, "" +
  				"Con objeto de que usted pueda limitar el uso y divulgación de su información personal, le ofrecemos registrarse en el listado de exclusión de FINANMADRID a fin de que sus datos personales no sean tratados para fines mercadotécnicos, publicitarios o de prospección comercial por nuestra parte. Para mayor información llamar al número telefónico 52291313 Ext. 0405 y 0407, o enviar un correo electrónico a la siguiente dirección:\n oficialdeprivacidad@finanmadrid.com.mx " +
  				"\n", t7));
  				ct.addText(pr25);
  				
  				prr21k = new Phrase(10,"\nUso de cookies, web beacons u otras tecnologías similares\n", t7n);
  				ct.addText(prr21k);

  				prr21l = new Phrase(10, "", t7);
  				prr21l.add(new Phrase(10, "" +
  				"FINANMADRID hace de su conocimiento que por medio de su página de internet www.finanmadrid.com.mx no recaba datos personales por medio de cookies, web beacons u otras tecnologías similares, en caso de realizarse se le informará dentro del presente Aviso de Privacidad o a través de cualquier otro medio permitido por la Ley. " +
  				"\n", t7));	
  				ct.addText(prr21l);
  				
  				
  				prr21m = new Phrase(10,"\n¿Cómo puede conocer los cambios a este aviso de privacidad?\n", t7n);
  				ct.addText(prr21m);

  				prr21n = new Phrase(10, "", t7);
  				prr21n.add(new Phrase(10, "" +
  				"FINANMADRID, se reserva el derecho de modificar el contenido y alcance de los términos y condiciones establecidos en este aviso en cualquier momento y según lo considere necesario. Dichas modificaciones serán comunicadas en la página de Internet www.finanmadrid.com.mx o a través de cualquier otro medio permitido por la Ley. " +
  				"\n", t7));	
  				ct.addText(prr21n);
  				
  				
  				pr28 = new Phrase(10,"\n\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\tFecha de actualización: 15/06/2016\n", t7n);
  				ct.addText(pr28);
  				
  				
  				pr29 = new Phrase(10, "", t7);
  				pr29.add(new Phrase(10, "" +
  				"\n\t\t\t\t\t\t\t\t\t\t"+oper.getTitular()+"   "+
  				//"\n"+oper.getTitular()+
  				"\n\n\t\t\t\t\t\t\t\t______________________________________" +
  				//"\n\n\n   " + "   ________________________" +
  				"\n\n\t\t\t\t\t\t\t\t\t\t\t\tNombre y firma del cliente" +
  				//"\nNombre y firma del cliente   "+
  				"\n", t7));	
  				ct.addText(pr29);
  				
		    	//MACA 02/06/2015
				//Validar que tenga avales
				if(oper.getSol() != null){
					if(!oper.getSol().getAvales().isEmpty()){
						if(oper.getSol().getAvales().get(0) != null){
							//Sección Primer Aval
	              			pr30 = new Phrase(10, "", t7);
	              			pr30.add(new Phrase(10, "" +
	              			"\n\t\t\t\t\t\t\t\t\t\t"+oper.getSol().getAvales().get(0).getName()+"   "+
	              			"\n\n\t\t\t\t\t\t\t\t______________________________________" +
	              			"\n\n\t\t\t\t\t\t\t\t\t\t\t\tNombre y firma del Aval" +
	              			"\n", t7));	
	              			ct.addText(pr30);
						}
					}
	            }
				else {
					pr30 = new Phrase(10, "", t7);
					ct.addText(pr30);
				}
				if(oper.getSol() != null){
					if(!oper.getSol().getAvales().isEmpty()){
						if(oper.getSol().getAvales().size() > 1){
							if(oper.getSol().getAvales().get(1) != null){
								//Sección Segundo Aval
	                            pr31 = new Phrase(10, "", t7);
	                            pr31.add(new Phrase(10, "" +
	                            "\n\t\t\t\t\t\t\t\t\t\t"+oper.getSol().getAvales().get(1).getName()+"   "+
	                            "\n\n\t\t\t\t\t\t\t\t______________________________________" +
	                            "\n\n\t\t\t\t\t\t\t\t\t\t\t\tNombre y firma segundo Aval", t7));	
	                            ct.addText(pr31);
							}
						}
					}
				}
				else {
					pr31 = new Phrase(10, "", t7);
					ct.addText(pr31);
				}
	     
      int status = 0;
      int column = 0;
      int ind = 4;
      float[] right = { 35, 305 };
      float[] left = { 295, 560 };
      		  
	  while ( (status & ColumnText.NO_MORE_TEXT) == 0) 
      {
    	ct.setSimpleColumn(right[column], 85, left[column], 800, 10, Element.ALIGN_JUSTIFIED);
    	ct.setLeading(6);
        status = ct.go();

        if ( (status & ColumnText.NO_MORE_COLUMN) != 0) 
        {
          column++;
          if (column > 1) 
          {
            document.newPage();
            column = 0;
            ind++;
            p2 = new Paragraph(new Phrase("" +
    	      		"                                                                                  " +
    	      		" ",pagina));
  	      	p2.setAlignment(Element.ALIGN_RIGHT);
  	      	document.add(p2);
          }
        }
      }
    } catch (Exception e) {
    	Logger.log(Logger.ERROR, getClass().getName() + " Error en la creacion de Aviso de privacidad PDF" + e.toString());
    }

  }
	
	/** Inner class to add a header and a footer. */
    class HeaderFooter extends PdfPageEventHelper {
        /** Phrase for the header. */
        Phrase header = new Phrase();
 
        /**
         * Initialize the header.
         * @see com.itextpdf.text.pdf.PdfPageEventHelper#onOpenDocument(
         *      com.itextpdf.text.pdf.PdfWriter, com.itextpdf.text.Document)
         */
        public void onOpenDocument(PdfWriter writer, Document document) {
            header = new Phrase("Aviso de Privacidad", pagina);
        }
 
        /**
         * Adds the header and the footer.
         * @see com.itextpdf.text.pdf.PdfPageEventHelper#onEndPage(
         *      com.itextpdf.text.pdf.PdfWriter, com.itextpdf.text.Document)
         */
        public void onEndPage(PdfWriter writer, Document document) {
            Rectangle rect = writer.getBoxSize("art");
            //ColumnText.showTextAligned(writer.getDirectContent(), Element.ALIGN_CENTER, header, rect.getRight(), rect.getTop(), 0);
            ColumnText.showTextAligned(writer.getDirectContent(), Element.ALIGN_CENTER, header, (rect.getLeft() + rect.getRight()) / 2, rect.getTop(), 0);
        }
        
    }
	
}
