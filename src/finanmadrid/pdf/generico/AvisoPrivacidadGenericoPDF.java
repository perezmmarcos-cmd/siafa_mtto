package finanmadrid.pdf.generico;

import java.awt.Color;
import java.io.ByteArrayOutputStream;
import java.util.List;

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
import com.lowagie.text.pdf.PdfPageEventHelper;
import com.lowagie.text.pdf.PdfWriter;

import finanmadrid.actions.SiafaAction;
import finanmadrid.comun.dominio.DataHard;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.pojo.VwConsultaAvales;
import hildebrando.framework.logging.Logger;

public class AvisoPrivacidadGenericoPDF extends SiafaAction{
	private static Log log = LogFactory.getLog(AvisoPrivacidadGenericoPDF.class);

	private Font pagina = FontFactory.getFont(FontFactory.HELVETICA, 12, Font.BOLD, new Color(0x00, 0x00, 0x00));
	public Font a11 = FontFactory.getFont(FontFactory.HELVETICA, 9, Font.NORMAL, new Color(0x00, 0x00, 0x00));	
	public Font a11n = FontFactory.getFont(FontFactory.HELVETICA, 9, Font.BOLD, new Color(0x00, 0x00, 0x00));	

	/**
	 * arranque de contexto
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws FinanMadridException
	 */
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
	 * configuracion de bloques
	 * @param req
	 * @param res
	 */
	private void generaRelacion(HttpServletRequest req, HttpServletResponse res) {
	    try {
	    	Long idOper = Parser.mkLong(req.getParameter("idOper"));
	    	
	        if(idOper == null){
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
	    	document.add(tablaNumeracionHojasCaratula("1"));
	    	cuerpoAvisoPrivacidadA(document, writer);
	    	
	    	
	    	document.add(generaLogo(req)); 
	    	document.add(tablaNumeracionHojasCaratula("2"));
	    	cuerpoAvisoPrivacidadB(document, writer);
	    	
	    	document.newPage();
	    	document.add(generaLogo(req)); 
	    	document.add(tablaNumeracionHojasCaratula("3"));
	    	cuerpoAvisoPrivacidadC(document, writer);
	    	tablaFirmas(document, writer,idOper);
		    
	    	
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
	 * genera parrafo A
	 * @param document
	 * @param writer
	 * @param oper
	 * @return
	 */
	private Paragraph cuerpoAvisoPrivacidadA(Document document, PdfWriter writer) {
		Paragraph ct= new Paragraph("",a11);
		Phrase pr;
		ct.add(new Phrase("",a11));
		try {
			      
			      pr = new Phrase(10, "\n\n" +
			      		" FINANMADRID México S.A. de C.V. SOFOM E.R. (en adelante FINANMADRID)," +
			      		"", a11n);
			      pr.add(new Phrase(10, "" +
			    		  " con domicilio en Calzada Mariano Escobedo 595, Col. Polanco V Sección, Alcaldía Miguel Hidalgo, C.P. 11560, Ciudad de México, es el responsable del uso y protección de sus Datos Personales y Datos Personales Sensibles, y al respecto le informa lo siguiente:" +
			    		  "\n\n", a11));
			      ct.setAlignment(Element.ALIGN_JUSTIFIED);
			      ct.add(pr);
			   
			      
			      pr = new Phrase(10, "¿Para qué fines utilizaremos sus datos personales?\n\n", a11n);
			      pr.add(new Phrase(10, "" +
			    		  "Las finalidades primarias para las cuales recabamos sus datos personales, son las siguientes:\n\n" +
			    		  " * Identificarlo (acreditar su identidad).\n" +
			    		  " * Proporcionarle asesoría sobre los productos y/o servicios financieros que ofrecemos.\n" +
			    		  " * Dar trámite a sus solicitudes y realizar las gestiones necesarias para analizar si cumple con los requisitos necesarios para poder proporcionarle nuestros productos y/o servicios financieros.\n" +
			    		  " * Integrar y administrar su expediente físico y digital.\n" +
			    		  " * Informarle sobre actualizaciones o cambios en los productos y/o servicios financieros que tenga contratados con nosotros.\n" +
						  " * Cumplir con las obligaciones derivadas de cualquier relación jurídica que se genere entre la Institución y usted por la prestación de los Servicios.\n" +
						  " * Cumplir con obligaciones de carácter comercial y fiscal, así como a leyes, reglamentos y disposiciones legales aplicables.\n\n" +
						  " Asimismo, utilizaremos su información personal para las siguientes finalidades secundarias que no son necesarias para proporcionarle nuestros productos o servicios financieros:\n\n" +
						  " * Ofrecerle y comercializar otros o nuevos productos y/o servicios financieros propios o de cualquiera de las empresas subsidiarias, asociadas, comisionistas o sociedades integrantes del Grupo al que pertenece FINANMADRID.\n" +
						  " * Informarle sobre promociones, ofertas y publicidad relacionadas con nuestros productos financieros.\n\n" +
						  " Desde el momento que llene cualquier solicitud para contratar alguno de los servicios o productos con FINANMADRID, usted cuenta con la facultad de manifestar su oposición al tratamiento de sus datos personales. Oponerse a las finalidades secundarias, no podrá ser un motivo para que se le nieguen los servicios y productos que solicita o contrata con nosotros.\n" +
			    		  "\n", a11));
			      ct.setAlignment(Element.ALIGN_JUSTIFIED);
			      ct.add(pr);
			      
			      
			      
			      pr = new Phrase(10, "¿Qué datos personales recabamos y utilizamos sobre usted?\n\n", a11n);
			      pr.add(new Phrase(10, "" +
			    		  "Para cumplir con las finalidades descritas en el presente Aviso de Privacidad, los datos personales que se recaben por parte de FINANMADRID México S.A. de C.V. SOFOM E.R., podrán incluir los siguientes: Datos Personales de identificación, contacto, laborales, académicos, financieros y patrimoniales. Asimismo, cuando acude a alguna de nuestras oficinas, usted será videograbado por nuestras cámaras de seguridad recabando de esta manera sus características físicas. Las imágenes captadas por las cámaras de videovigilancia serán utilizadas para su identificación, su seguridad y la del personal que labora en FINANMADRID.\n\n" +
			    		  " Para los casos en los que FINANMADRID solicite referencias personales de los Titulares, que pretendan contratar un servicio o producto de los ofrecidos por este, se informa al cónyugue u obligado solidario que se recabarán de forma indirecta sus datos personales correspondientes a identificación, contacto, académicos y laborarles. En ningún caso, se le solicitarán datos personales sensibles.\n\n" +
			    		  "", a11));
			      ct.setAlignment(Element.ALIGN_JUSTIFIED);
			      ct.add(pr);
			      
			      
			      pr = new Phrase(10, "¿Con quién compartimos sus Datos Personales?\n\n", a11n);
			      pr.add(new Phrase(10, "" +
			    		  "De ser necesario realizar un estudio socioeconómico para analizar si es candidato sujeto a crédito, usted deberá autorizar la transferencia de sus Datos Personales a una agencia investigadora que realizará el análisis de esta evaluación:\n\n" +
			    		 
			    		  " [  ] Acepto la transferencia de mis datos personales para este fin [  ] No Acepto la transferencia de mis datos personales para este fin.\n\n" +
			    		  
			    		  "\n", a11));
			      ct.setAlignment(Element.ALIGN_JUSTIFIED);
			      ct.add(pr);

			      document.add(ct);
			      return ct;
	    } catch (Exception e) {
	    	Logger.log(Logger.ERROR, getClass().getName() + " Error en la creacion de HojaFirma PDF" + e.toString());
	    }
		return ct;
	
	}
	
	/**
	 * genera parrafo B
	 * @param document
	 * @param writer
	 * @param oper
	 * @return
	 */
	private Paragraph cuerpoAvisoPrivacidadB(Document document, PdfWriter writer) {
		Paragraph ct= new Paragraph("",a11);
		Phrase pr;
		ct.add(new Phrase("",a11));
		
		try {
	
						  pr = new Phrase(10, "", a11n);
					      pr.add(new Phrase(10, "" +
					    		  "Las transferencias de datos personales en las que no es necesario que FINANMADRID le solicite su consentimiento son cuando se comparten sus datos personales con las empresas filiales y subsidiarias del Grupo al que pertenece FINANMADRID, para ofrecimiento de sus productos y/o servicios, mismas que podrán contactarlo directamente a través de su número telefónico o correo electrónico proporcionado por usted. Asimismo, con nuestros proveedores que coadyuven en la prestación de los productos y servicios contratados como servicio de localización satelital y/o seguro de auto, de ser el caso con despachos de cobranza en caso de atraso en sus pagos o al realizar venta de cartera. También se podrán transferir con las instituciones que legalmente lo soliciten, de acuerdo a lo mencionado en el artículo 37 de la Ley Federal de Protección de Datos Personales en Posesión de los Particulares.\n" +
					    		  "\n", a11));
					      ct.setAlignment(Element.ALIGN_JUSTIFIED);
					      ct.add(pr);
			      		  
			      		  
			      		  pr = new Phrase(10, "¿Cómo puede revocar su consentimiento para el uso y tratamiento de sus Datos Personales?\n\n", a11n);
					      pr.add(new Phrase(10, "" +
					    		  "Usted puede revocar el consentimiento que, en su caso, nos haya otorgado para el tratamiento de sus Datos Personales. Sin embargo, es importante que tenga en cuenta que no en todos los casos podremos atender su solicitud o concluir el uso de forma inmediata, ya que es posible que por alguna obligación comercial, jurídica, normativa y/o legal requiramos seguir tratando sus Datos Personales. Para revocar su consentimiento deberá seguir el procedimiento del Ejercicio de los Derechos ARCO (Acceso, Rectificación, Cancelación, Oposición) mencionado dentro del presente Aviso de Privacidad.\n" +
					    		  "\n", a11));
					      ct.setAlignment(Element.ALIGN_JUSTIFIED);
					      ct.add(pr);
					      

					      
					      pr = new Phrase(10, "¿Cómo puede ejercer los derechos ARCO?\n\n", a11n);
					      pr.add(new Phrase(10, "" +
					    		  "Usted podrá conocer (Acceso), Rectificar, Cancelar u Oponerse al uso de los datos personales que nos ha proporcionado, a través del formato que la Ley prevé denominado Formato de Derechos ARCO, el cual podrá obtener desde nuestra página web: https://www.cibanco.com/work/models/cibanco/Resource/1657/1/images/Solicitud_ARCO.pdf\n\n" +
					    		  " Dicho formato lo debe enviar a la cuenta de correo electrónico: oficialdeprivacidad@finanmadrid.com así como anexando la siguiente documentación:\n\n" +

								 " * Identificación Oficial del Titular.\n" +
								 " * En su caso la Identificación del representante legal y la documentación que acredite la existencia de la representación, mediante instrumento público o carta poder firmada ante dos testigos, o declaración en comparecencia personal del titular.\n" +
								 " * En su caso la documentación que avale la rectificación de sus datos personales.\n\n" +

								 " En caso de requerir información adicional para atender su solicitud, le será notificado por correo electrónico a través de la cuenta oficialdeprivacidad@finanmadrid.com.mx, en un plazo no mayor a 10 días hábiles. Una vez que se cuente con la documentación completa, se procederá con la atención a la misma y se le dará respuesta en un plazo no mayor a 20 días hábiles por correo electrónico  \n" +
					    		  
					    		  "\n", a11));
					      ct.setAlignment(Element.ALIGN_JUSTIFIED);
					      ct.add(pr);
					      
					      
					      pr = new Phrase(10, "¿A quién puedo contactar para conocer el estatus de mi solicitud de Derechos ARCO?\n\n", a11n);
					      pr.add(new Phrase(10, "" +
					    		  "Si usted tiene alguna duda respecto al ejercicio de los Derechos ARCO o sobre el tratamiento de su información, puede ponerse en contacto con nosotros a través de los siguientes medios de comunicación:\n\n" +
					    		 " Departamento: Coordinación de Protección de Datos Personales.\n" +
								 " Correo electrónico: oficialdeprivacidad@finanmadrid.com.mx\n" +
								 " Número telefónico: 5511031103 Ext. 3843 y 3845\n" +
								 " Horario de atención: 9:00 a.m. a 17:00 horas\n" +
								 " Ubicación: Calzada Mariano Escobedo 595, Col. Polanco V Sección, Alcaldía Miguel Hidalgo, C.P. 11560, Ciudad de México.\n\n" +
								 " Si usted considera que su derecho de Protección de Datos Personales ha sido lesionado por alguna conducta de nuestros empleados o de nuestras respuestas, presume que en el Tratamiento de sus Datos Personales existe alguna violación a las disposiciones previstas en la Ley Federal de Protección de Datos Personales en Posesión de los Particulares, podrá interponer la queja o denuncia correspondiente ante el INAI, para mayor información visite www.inai.org.mx.  \n" +
					    		  "\n", a11));
					      ct.setAlignment(Element.ALIGN_JUSTIFIED);
					      ct.add(pr);
					     
					      document.add(ct);
					      return ct;
	    } catch (Exception e) {
	    	Logger.log(Logger.ERROR, getClass().getName() + " Error en la creacion de HojaFirma PDF" + e.toString());
	    }
		return ct;
	
	}
	
	/**
	 * genera parrafo C
	 * @param document
	 * @param writer
	 * @param oper
	 * @return
	 */
	private Paragraph cuerpoAvisoPrivacidadC(Document document, PdfWriter writer) {
		Paragraph ct= new Paragraph("",a11);
		Phrase pr;
		ct.add(new Phrase("",a11));
		
		try {

					      pr = new Phrase(10, "¿Cómo puede limitar el uso o divulgación de su información personal?\n\n", a11n);
					      pr.add(new Phrase(10, "" +
					    		  "Con objeto de que usted pueda limitar el uso y divulgación de su información personal, le ofrecemos registrarse en el listado de exclusión de FINANMADRID a fin de que sus datos personales no sean tratados para fines mercadotécnicos, publicitarios o de prospección comercial por nuestra parte. Para mayor información llamar al número telefónico 5511031103 Ext. 3843 y 3845, o enviar un correo electrónico a la siguiente dirección: oficialdeprivacidad@finanmadrid.com.mx\n" +
					    		  "\n", a11));
					      ct.setAlignment(Element.ALIGN_JUSTIFIED);
					      ct.add(pr);
					      
					      
					      pr = new Phrase(10, "Uso de cookies, web beacons u otras tecnologías similares\n\n", a11n);
					      pr.add(new Phrase(10, "" +
					    		  "FINANMADRID hace de su conocimiento que por medio de su página de internet www.finanmadrid.com.mx no recaba Datos Personales por medio de cookies, web beacons u otras tecnologías similares, en caso de realizarse se le informará dentro del presente Aviso de Privacidad o a través de cualquier otro medio permitido por la Ley.\n" +
					    		  "\n", a11));
					      ct.setAlignment(Element.ALIGN_JUSTIFIED);
					      ct.add(pr);
					    
					      
					      pr = new Phrase(10, "¿Cómo puede conocer los cambios a este Aviso de Privacidad?\n\n", a11n);
					      pr.add(new Phrase(10, "" +
					    		  "FINANMADRID se reserva el derecho de modificar el contenido, el alcance de los términos y condiciones establecidos en este Aviso de Privacidad, en cualquier momento, según lo considere necesario y derivado de nuevos requerimientos legales. Dichas modificaciones serán comunicadas a través de nuestra página web: www.finanmadrid.com.mx\n" +
					    		  "\n", a11));
					      ct.setAlignment(Element.ALIGN_JUSTIFIED);
					      ct.add(pr);
					      
			      
					      document.add(ct);
					      return ct;
	    } catch (Exception e) {
	    	Logger.log(Logger.ERROR, getClass().getName() + " Error en la creacion de HojaFirma PDF" + e.toString());
	    }
		return ct;
	
	}
	
	/**
	 * genera firmas de cliente y aval
	 * @param document
	 * @param writer
	 * @param idOper
	 * @return
	 */
	private Paragraph tablaFirmas(Document document, PdfWriter writer, Long idOper) {
		Paragraph ct= new Paragraph("",a11);
		Phrase pr;
		ct.add(new Phrase("",a11));
		
		try {

						  Operaciones operaciones = (Operaciones) siafaManejador.findUniqueByProperties(Operaciones.class, "idOper = ? ",idOper);
						  VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) siafaManejador.findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ? ",operaciones.getProspectoOperaciones().getIdProsOper());
						  String nombreCompletoAval = "";
						  
						  @SuppressWarnings("unchecked")
						  List<VwConsultaAvales> vwAvalesProspectoList = (List<VwConsultaAvales>) siafaManejador.findByProperties(VwConsultaAvales.class, "id.idProsOper = ? and id.statusActivo = 'S' order by id.idPersona asc  ",operaciones.getProspectoOperaciones().getIdProsOper());
						 if(!vwAvalesProspectoList.isEmpty()){
							for (VwConsultaAvales element : vwAvalesProspectoList) {
								nombreCompletoAval = element.getId().getNombre();
							}
						 }
					      
					      pr = new Phrase(10, "\n\n", a11n);
					      pr.add(new Phrase(10, "" +
					    		  " "+""+"\n" +
					    		  "_________________________________\n" +
					    		  "		Nombre y Firma del Cliente \n" +
					    		  
					    		  
								  " "+""+"\n" +
								  "_________________________________\n" +
							      "	Nombre y Firma del Aval\n" +
					    		  
					    		  "\n", a11));
					      ct.setAlignment(Element.ALIGN_CENTER);
					      ct.add(pr);
					      
					      
					      
					      
			      
					      document.add(ct);
					      return ct;
	    } catch (Exception e) {
	    	Logger.log(Logger.ERROR, getClass().getName() + " Error en la creacion de HojaFirma PDF" + e.toString());
	    }
		return ct;
	
	}
	
	/**
	 * coloca numero de pagina
	 * @param numero
	 * @return
	 * @throws FinanMadridException
	 */
	public Paragraph tablaNumeracionHojasCaratula(String numero)throws FinanMadridException{
		try {
			Paragraph para = new Paragraph();
			para.add(new Phrase("" ,pagina));
			Paragraph pp = new Paragraph(new Phrase("Pag "+numero+"-3 ", pagina));
			para.setAlignment(Element.ALIGN_RIGHT);
			para.add(pp);
			return para;
		
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en tablaNumeracionHojas.");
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
            header = new Phrase("Aviso de Privacidad Integral", pagina);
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
