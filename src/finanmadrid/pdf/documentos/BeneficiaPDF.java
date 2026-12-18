package finanmadrid.pdf.documentos;

import hildebrando.framework.logging.Logger;
import hildebrando.framework.util.ConversionNumeroALetra;

import java.awt.Color;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.MalformedURLException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import com.lowagie.text.Chunk;
import com.lowagie.text.Document;
import com.lowagie.text.DocumentException;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.Image;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Phrase;
import com.lowagie.text.Rectangle;
import com.lowagie.text.pdf.GrayColor;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;

import finanmadrid.actions.SiafaAction;
import finanmadrid.beans.activacion.OperacionBean;
import finanmadrid.comun.dominio.DataHard;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.activacion.ActivaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.seguros.DatosClienteVehiculoBeneficiaSqlFilter;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.SqlDatosClienteVehiculoBeneficia;
import finanmadrid.persistencia.servicios.FilterService;

public class BeneficiaPDF extends SiafaAction
{
	private ActivaManejador activaManejador;
	private FilterService filterService;

	private static Font A4, A4n, A5, A5nn, A5n, A6, A6n, A8, A8n, A8u, A9, A9n, A14, A10, A10n;
	private int fallas;
	
	/**
	 * genera el formato de las letras que se presentan en el documento
	 * @param _req
	 */
	private void creaFuentes(HttpServletRequest _req) 
	{
		try 
	    {
			A4  = FontFactory.getFont(FontFactory.HELVETICA, 4, Font.NORMAL, new Color(0x00, 0x00, 0x00));
			A4n  = FontFactory.getFont(FontFactory.HELVETICA, 4, Font.BOLD, new Color(0x00, 0x00, 0x00));
			A5  = FontFactory.getFont(FontFactory.HELVETICA, 5, Font.NORMAL, new Color(0x00, 0x00, 0x00));
			A5nn  = FontFactory.getFont(FontFactory.HELVETICA, 5, Font.BOLD, new Color(0x00, 0x00, 0x00));
			A5n  = FontFactory.getFont(FontFactory.HELVETICA, 5, Font.BOLD, new Color(0x36, 0xA3, 0x18));			
			A6  = FontFactory.getFont(FontFactory.HELVETICA, 6, Font.NORMAL, new Color(0x00, 0x00, 0x00));
			A6n  = FontFactory.getFont(FontFactory.HELVETICA, 5, Font.BOLD, new Color(0x36, 0xA3, 0x18));
			A8  = FontFactory.getFont(FontFactory.HELVETICA, 8, Font.NORMAL, new Color(0x00, 0x00, 0x00));
			A8n = FontFactory.getFont(FontFactory.HELVETICA, 8, Font.BOLD, new Color(0x00, 0x00, 0x00));
			A9  = FontFactory.getFont(FontFactory.HELVETICA, 9, Font.NORMAL, new Color(0x00, 0x00, 0x00));
			A9n = FontFactory.getFont(FontFactory.HELVETICA, 9, Font.BOLD, new Color(0xFF, 0xFF, 0xFF));
			A10n = FontFactory.getFont(FontFactory.HELVETICA, 9, Font.BOLD, new Color(0x36, 0xA3, 0x18));
			A10 = FontFactory.getFont(FontFactory.HELVETICA, 9, Font.NORMAL, new Color(0x36, 0xA3, 0x18));
			A8u = FontFactory.getFont(FontFactory.HELVETICA, 8, Font.BOLD | Font.UNDERLINE, new Color(0x00, 0x00, 0x00));
			A14 = FontFactory.getFont(FontFactory.HELVETICA, 14, Font.NORMAL, new Color(0x00, 0x00, 0x00));
	    } catch (Exception e) {
	    	Logger.log(Logger.ERROR, getClass().getName() + " Error:creaFuentes "+ e.toString());
	    	fallas++;
	    }
	}

	/***
	 * Es el inicio de el controlador
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws FinanMadridException
	 */
	public ActionForward init(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException
	{
		try {
			request.getContextPath();
			generaRelacion(request, response);
			return null;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en init de beneficia pdf.");		}
		
	}
	
	/**
	 * funciona como el caller de las diferentes partes que conforman el documento
	 * @param req
	 * @param res
	 */
	private void generaRelacion(HttpServletRequest req, HttpServletResponse res)throws FinanMadridException 
	{
		creaFuentes(req);
	    fallas=0;
	    try 
	    {
	        OperacionBean oper = activaManejador.prntOpera(Parser.mkLong(req.getParameter("idOper"))); 
	        Long idOper = Parser.mkLong(req.getParameter("idOper"));
			Operaciones Operaciones = (Operaciones) getSiafaManejador().findUniqueByProperties(Operaciones.class, " idOper = ? ",idOper);
 
	        if(oper == null)
	        {
	        	res.sendRedirect("errorPage.jsp");
		        Logger.log(Logger.ERROR,"error al no hay datos en db");
		        return;
	        }
	    	Document document = new Document();
	    	ByteArrayOutputStream baos = new ByteArrayOutputStream();
	    	
	    	PdfWriter.getInstance(document, baos);
	    	
	    	/*Image footer = Image.getInstance(DataHard.ADDSERV + "certificado-cibanco-12.jpg");
	    	footer.setAlignment(Image.MIDDLE);
	    	//footer.scaleAbsoluteHeight(20);
	    	//footer.scaleAbsoluteWidth(20);
	    	//footer.scalePercent(100);
	    	Chunk chunk = new Chunk(footer, 0, -45);
	    	HeaderFooter header = new HeaderFooter(new Phrase(chunk), false);
	    	header.setAlignment(Element.ALIGN_CENTER);
	    	header.setBorder(Rectangle.NO_BORDER);
	    	document.setFooter(header);*/	    	
	    	
	    	document.open();
	    	document.newPage();
	    	document.add(generadorTexto(oper,Operaciones.getProspectoOperaciones().getIdProsOper()));
	    	
	    	if (document != null)
	    		document.close(); 
	    	if(fallas==0)
	    	{
	    		res.setContentType("application/pdf");
	    		res.setContentLength(baos.size());
	    		ServletOutputStream out = res.getOutputStream();
	    		baos.writeTo(out);
	    		out.flush();
	    	} else
	    		res.sendRedirect("errorPagePoliza.jsp");
	    } catch (Exception ie) {
	    	Logger.log(Logger.ERROR, "En: " + ie.toString());
	    } 
	}
	

	/**
	 * genera el texto para la declaracion del localizador
	 * @param oper
	 * @return
	 */
	private Paragraph generadorTexto(OperacionBean oper, Long idProsOPer)throws FinanMadridException{
		try {
	    ConversionNumeroALetra conv = new ConversionNumeroALetra();
	    //int pesos = (int)Parser.round(oper.getSol().getOperBean().getAccTp(5).getRsMovtoCot().getMonto());
	    //int cents = (int)(Parser.round(Parser.round(oper.getSol().getOperBean().getAccTp(5).getRsMovtoCot().getMonto()) - pesos) * 100);

	    
		Paragraph para = new Paragraph(10);
		
	    PdfPTable table = new PdfPTable(2);
	    table.setWidthPercentage(100);
	    table.setWidths(new int[]{25,75});
	    table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
	    table.addCell(createImageCell(DataHard.ADDSERV + "logo-finanmadrid-baseverde.jpg"));
	    table.addCell(createTextCell("Pensando en ti, en tu seguridad y comodidad, te ofrecemos \"CI Seguros Asistencia Integral\", para que sigas en tu camino."));
	    para.add(table);
	    
        PdfPTable tablep = createTable1(idProsOPer);
        para.add(tablep);
        /*PdfPTable tabletel = new PdfPTable(4);
	    tabletel.setWidthPercentage(100);
	    tabletel.setWidths(new int[]{5,45,25,25});
	    tabletel.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
	    tabletel.addCell(createImageCell(DataHard.ADDSERV + "certificado-20.png"));
	    tabletel.addCell(createTextCell("Para cualquier duda o sugerencia llama a los teléfonos"));
	    tabletel.addCell(createTextCell("Para cualquier duda o sugerencia llama a los teléfonos"));
	    tabletel.addCell(new PdfPCell(new Phrase("LOL")));
	    tabletel.addCell(new PdfPCell(new Phrase("ESTE DOCUMENTO NO TIENE VALIDEZ FISCAL")));*/
        PdfPTable tabletel = createTable2();
        para.add(tabletel);
        
        PdfPTable tableterminos = createTable3();
        para.add(tableterminos);
        
        PdfPTable tablefooter = createTable4();
        para.add(tablefooter);
        /*tablep = createTable2();
        tablep.setSpacingBefore(5);
        tablep.setSpacingAfter(5);
        para.add(tablep);
        tablep = createTable3();
        para.add(tablep);
        tablep = createTable4();
        tablep.setSpacingBefore(5);
        tablep.setSpacingAfter(5);
        para.add(tablep);
        tablep = createTable5();
        para.add(tablep);*/	    
	    
//		if(oper.getTPerson().equals("S")){
//			Paragraph p1 = new Paragraph(new Phrase("" +
//				"CONTRATO DE PRESTACIÓN DE SERVICIOS DE LOCALIZACIÓN SATELITAL QUE CELEBRAN POR UNA PARTE LA SOCIEDAD DENOMINADA “AVLLOGIC S.A. DE C.V.”, REPRESENTADA EN EL PRESENTE ACTO POR EL SEÑOR JOAQUIN BUENO CHOMON, EN LO SUCESIVO DENOMINADO COMO LA EMPRESA Y POR LA OTRA PARTE " +
//				"EL SEÑOR "+oper.getTitular()+", A QUIEN EN LO SUCESIVO SE LE DENOMINARA EL CLIENTE. "+ 
//				"SERÁN DENOMINADOS EN FORMA CONJUNTA PARA EFECTOS DE ESTE CONTRATO COMO “LAS PARTES”,  DE CONFORMIDAD CON LAS SIGUIENTES DECLARACIONES Y CLAUSULAS. " +
//				"", A8n));
//			para.add(p1);
//		}else{
//			Paragraph p1 = new Paragraph(new Phrase("" +
//				"CONTRATO DE PRESTACIÓN DE SERVICIOS DE LOCALIZACIÓN SATELITAL QUE CELEBRAN POR UNA PARTE LA SOCIEDAD DENOMINADA “AVLLOGIC S.A. DE C.V.”, REPRESENTADA EN EL PRESENTE ACTO POR EL SEÑOR JOAQUIN BUENO CHOMON, EN LO SUCESIVO DENOMINADO COMO LA EMPRESA Y POR LA OTRA PARTE " +
//				"LA SOCIEDAD DENOMINADA "+oper.getTitular()+" REPRESENTADA EN EL PRESENTE ACTO POR EL SEÑOR "+oper.getSol().getSolMorBean().getTitular().getInfJuridica().getRepresentanteLegal()+", A QUIEN EN LO SUCESIVO SE LE DENOMINARA EL CLIENTE. " +
//				"SERÁN DENOMINADOS EN FORMA CONJUNTA PARA EFECTOS DE ESTE CONTRATO COMO “LAS PARTES”,  DE CONFORMIDAD CON LAS SIGUIENTES DECLARACIONES Y CLAUSULAS. " +
//				"", A8n));
//			para.add(p1);			
//		}
////		if(oper.getTPerson().equals("S")){
////			Paragraph p2 = new Paragraph(new Phrase("EL SEÑOR "+oper.getTitular()+", A QUIEN EN LO SUCESIVO SE LE DENOMINARA EL CLIENTE. " +
////					"", A8n));
////			para.add(p2);
////		}else{
////			Paragraph p2 = new Paragraph(new Phrase("" +
////					"LA SOCIEDAD DENOMINADA "+oper.getTitular()+" REPRESENTADA EN EL PRESENTE ACTO POR EL SEÑOR "+oper.getSol().getSolMorBean().getTitular().getInfJuridica().getRepresentanteLegal()+", A QUIEN EN LO SUCESIVO SE LE DENOMINARA EL CLIENTE. " +
////					"", A8n));
////			para.add(p2);
////		}
//		
////		Paragraph p3 = new Paragraph(new Phrase("" +
////				"SERÁN DENOMINADOS EN FORMA CONJUNTA PARA EFECTOS DE ESTE CONTRATO COMO “LAS PARTES”,  DE CONFORMIDAD CON LAS SIGUIENTES DECLARACIONES Y CLAUSULAS. " +
////				"", A8n));
////				para.add(p3);
//				para.setAlignment(Element.ALIGN_JUSTIFIED);
//				
//				Paragraph p33 = new Paragraph(new Phrase("" +
//				"\n                                                                                                  DECLARACIONES" +
//				"", A8n));
//				para.add(p33);
//				para.setAlignment(Element.ALIGN_JUSTIFIED);
//				
//				Paragraph p330 = new Paragraph(new Phrase("" + "\nI.   Declara LA EMPRESA por conducto de su representante legal: ",A8n));
//				para.add(p330);
//				
//				Paragraph p333 = new Paragraph(new Phrase("" +
//
//				"\nI.1.   Que es una sociedad legalmente constituida conforme a las Leyes de la República Mexicana, de conformidad con la Escritura Pública número 29,260, de fecha 11 de noviembre de 2014, otorgada ante la fe del licenciado Jorge A.D. Hernández Arias, Notario Público número 152 de la Ciudad de Mexico. " +
//				"\nI.2.   Que su representante el Señor Rodrigo Vélez Rico, declara bajo protesta de decir verdad que, cuenta con todas las facultades legales necesarias para obligar a su representada en los términos del presente Contrato. " +
//				"\nI.3.   Que cuenta con la aptitud legal necesaria para la celebración del presente Contrato y que cuenta con los medios económicos suficientes para el cumplimiento de sus obligaciones en virtud del mismo. 41867877 " +
//				"\nI.4.   Que se encuentra debidamente registrada ante la Secretaría de Hacienda y Crédito Público con Registro Federal de Contribuyentes AVL141119Y8. " +
//				"\nI.5.   Que tiene su domicilio establecido en Avenida Ejercito Nacional número 539, despacho 1403-04, Colonia Granada, Código Postal 11520, Delegación Miguel Hidalgo Distrito Federal. " +
//				"\nI.6.   Que tiene interés en celebrar el presente Contrato de Prestación de Servicios de Localización Satelital, a efecto de que el CLIENTE use y aproveche el EQUIPO para el servicio de localización satelital. " +
//				"", A8));
//				para.add(p333);		
//				
//				if(oper.getTPerson().equals("S")){
//					
//					Paragraph p40 = new Paragraph(new Phrase("" + "\nII.   Declara EL CLIENTE por su propio derecho que:  ",A8n));
//					para.add(p40);
//					
//					Paragraph p4 = new Paragraph(new Phrase("" +
//							"\nII.1.   Ser es una persona física, de nacionalidad "+oper.getSol().getSolFisBean().getTitularBean().getPFis().getNacionDesc()+" y mayor de edad. " +
//							"\nII.2.   Que cuenta con todas las facultades legales y necesarias para obligarse en los términos del presente Contrato. " +
//							"\nII.3.   Que cuenta con los medios económicos suficientes para el cumplimiento de sus obligaciones en virtud del mismo. " +
//							"\nII.4.   Que tiene su domicilio establecido en "+oper.getDomAll()+". " +
//							"\nII.5.   Que tiene el interés en celebrar el presente Contrato para la renta del EQUIPO y contratación de los servicios de localización satelital. " +
//							"", A8));
//					para.add(p4);
//				}else{
//					
//					Paragraph p40 = new Paragraph(new Phrase("" + "\nII.   Declara EL CLIENTE por su propio derecho conducto de su representante legal: ",A8n));
//					para.add(p40);
//					
//					Paragraph p4 = new Paragraph(new Phrase("" +
//							"\nII.   Declara EL CLIENTE por su propio derecho conducto de su representante legal: " +
//							"\nII.1.   Que es una sociedad legalmente constituida conforme a las Leyes de la República Mexicana, de conformidad con la Escritura Pública número "+oper.getSol().getSolMorBean().getTitular().getInfJuridica().getEscrituraPublica()+" de fecha "+oper.getSol().getSolMorBean().getTitular().getInfJuridica().getFechaEscrituraPublica()+" otorgada ante la fe del licenciado "+oper.getSol().getSolMorBean().getTitular().getInfJuridica().getNombreNotario()+", titular de la notaria número "+oper.getSol().getSolMorBean().getTitular().getInfJuridica().getNumNotario()+", debidamente inscrita ante el Registro Público de la Propiedad y del Comercio, bajo el folio mercantil número "+oper.getSol().getSolMorBean().getTitular().getInfJuridica().getFolioMercantil()+". " +
//							"\nII.2.   Que su representante el Señor Miguel Trejo Martinez,  declara bajo protesta de decir verdad que, cuenta con todas las facultades legales necesarias para obligar a su representada en los términos del presente Contrato. " +
//							"\nII.3.   Que cuenta con la aptitud legal necesaria para la celebración del presente Contrato y que cuenta con los medios económicos suficientes para el cumplimiento de sus obligaciones en virtud del mismo. " +
//							"\nII.4.   Que se encuentra debidamente registrada ante la Secretaría de Hacienda y Crédito Público con Registro Federal de Contribuyentes "+oper.getRFC()+". " +
//							"\nII.5.   Que tiene su domicilio establecido en "+oper.getDomAll()+". " +
//							"\nII.6.   Que tiene el interés en celebrar el presente Contrato para la renta del EQUIPO y contratación de los servicios de localización satelital. " +
//							"", A8));
//					para.add(p4);
//				}
//				
//				if(oper.getTPerson().equals("S")){
//					Paragraph p5 = new Paragraph(new Phrase("" +
//							"\nIII.   Declaran las Partes, " +
//							"", A8n));
//					para.add(p5);
//				}else{
//					Paragraph p5 = new Paragraph(new Phrase("" +
//							"\nIII.   Declaran las Partes, por medio de sus respectivos representantes legales:  " +
//							"", A8n));
//					para.add(p5);
//				}
//				
//				Paragraph p6 = new Paragraph(new Phrase("" +
//				
//				"\nIII.1.   Se reconoce recíprocamente plena capacidad legal para contratar y obligarse en los términos y condiciones del presente Contrato y que el otorgamiento del mismo no genera conflicto alguno, y que en la manifestación de sus voluntades no existe dolo, violencia, lesión, mala fe o cualquier otro vicio de la voluntad que pudiese afectar la validez de este instrumento. " +
//				"\n\nHechas las declaraciones anteriores LAS PARTES celebran el presente contrato al tenor de las siguientes: ", A8));
//				para.add(p6);
//				Paragraph p60 = new Paragraph(new Phrase("" +
//				"\n                                                                                                         CLÁUSULAS  " +
//				"", A8n));
//				para.add(p60);
//				
//				Paragraph p66 = new Paragraph(new Phrase("" +
//				"PRIMERA.- OBJETO" +
//				"", A8u));
//				para.add(p66);
//				
//				Paragraph p666 = new Paragraph(new Phrase("" +
//				"\nEl CLIENTE en este acto renta a la EMPRESA de conformidad con los términos y condiciones del presente Contrato, un EQUIPO de localización satelital, el cual será instalado en el vehículo "+"Marca: "+oper.getSol().getOperBean().getVehi().getMarca()+" Modelo: "+oper.getSol().getOperBean().getVehi().getModelo()+" Año: "+oper.getSol().getOperBean().getVehi().getAnio()+" Serie: "+oper.getSol().getOperBean().getVehi().getSerie()+" (en lo sucesivo referido como la “UNIDAD”). " +
//				"\n", A8));
//				para.add(p666);
//				
//				Paragraph p6666 = new Paragraph(new Phrase("" +
//				"SEGUNDA.- LICENCIA DE USO DEL EQUIPO" +
//				"", A8u));
//				para.add(p6666);
//
//				Paragraph p66666 = new Paragraph(new Phrase("" +
//				"\nUna vez que el EQUIPO haya sido debidamente instalado en la UNIDAD propiedad del CLIENTE, la EMPRESA se obliga a otorgar a el CLIENTE una Licencia de Uso de manera onerosa y temporal, para la UNIDAD, dicha Licencia de Uso dará acceso al CLIENTE a la plataforma.  " +
//				"\n\nLas PARTES acuerdan en este acto que la Licencia de Uso tendrá una vigencia de "+obtenerMesesXlocalizador(idProsOPer)+" meses en caso de que el presente instrumento se de por terminado anticipadamente por cualquier causa, dicha Licencia de Uso dejará de tener efectos.  \n" +
//				"", A8));
//				para.add(p66666);
//				
//				Paragraph p8 = new Paragraph(new Phrase("" +
//				"TERCERA.- DETALLE DE LOS EQUIPOS" +
//				"", A8u));
//				para.add(p8);
//				
//				Paragraph p9 = new Paragraph(new Phrase("" +
//				"\nLas PARTES acuerdan que, con el propósito de identificar la UNIDAD a las que se le instalará el EQUIPO, el CLIENTE entregará a la EMPRESA una relación detallada de la UNIDAD, lo anterior, a efecto de que las UNIDADES se puedan identificar de manera individual y se pueda prestar el servicio de monitoreo para cada UNIDAD.  " +
//				"\n", A8));
//				para.add(p9);
//
//				Paragraph p10 = new Paragraph(new Phrase("" +
//				"CUARTA.- CONDICIONES ECONOMICAS" +
//				"", A8u));
//				para.add(p10);
//				
//				Paragraph p11 = new Paragraph(new Phrase("" +
//				"\nLas PARTES acuerdan que el precio por la renta del EQUIPO, así como su Licencia de Uso será por  la cantidad total de "+oper.getSol().getOperBean().getAccTp(5).getMonto()+" ("+new String(conv.convertirLetras(pesos)+ " PESOS " + cents + "/100 MN").toUpperCase()+" ), ya incluido el correspondiente Impuesto al Valor Agregado (I.V.A.), cantidad que será pagada en una sola exhibición al inicio del servicio.  " +
//				"\n", A8));
//				para.add(p11);
//				
//				Paragraph p12 = new Paragraph(new Phrase("" +
//				"QUINTA.- OBLIGACIONES DE PAGO" +
//				"", A8u));
//				para.add(p12);
//				
//				Paragraph p13 = new Paragraph(new Phrase("" +
//				"\nLa EMPRESA entregará al CLIENTE la factura que avale el servicio, cabe destacar que, dicha factura deberá cumplir con todos los requisitos fiscales impuestos por las Autoridades Fiscales.  " +
//				"\nEl CLIENTE pagará la Factura mediante depósitos, cheques o transferencias bancarias en alguna de las cuentas bancarias que señala la EMPRESA.  " +
//				"\n\nEn todos los casos en que se realicen depósitos y/o transferencias bancarias en las cuentas señaladas por la EMPRESA, se tendrá como comprobante de pago la documentación que para este efecto expida la Institución Bancaria. El  CLIENTE estará obligado a notificar a la EMPRESA dentro de los 3 (tres) días siguientes a la realización del pago, los depósitos y/o transferencias bancarias realizadas en los términos del presente Contrato, estando obligado a incluir en dicha notificación lo siguiente: (i) su nombre completo; y (ii) el comprobante de pago. Las PARTES reconocen que la falta de pago de dos mensualidades será causa para que la EMPRESA pueda rescindir el presente Contrato, así como activar el paro motor en los EQUIPOS.  " +
//				"\nEn caso de que el CLIENTE decida entregar el pago físicamente, este se deberá  ser realizado en el domicilio de LA EMPRESA, mismo que se ubica en Avenida Ejercito Nacional número 539, despacho 1403-04, Colonia Granada, Código Postal 11520, Delegación Miguel Hidalgo Distrito Federal. " +
//				"\nEn caso de que el CLIENTE se retrase en el pago por dos (2) meses desde la fecha de emisión de la factura, el CLIENTE autoriza a la EMPRESA a suspender el servicio de rastreo satelital. " +
//				"\n", A8));
//				para.add(p13);
//			
//				Paragraph p14 = new Paragraph(new Phrase("" +
//				"SEXTA.- SERVICIOS ADICIONALES" +
//				"", A8u));
//				para.add(p14);
//				
//				Paragraph p15 = new Paragraph(new Phrase("" +
//				"\nLa EMPRESA proporcionará al CLIENTE el servicio de transmisión de datos vía “GPRS”, en la inteligencia  de que los EQUIPOS están debidamente equipados para desarrollar dicha tecnología. " +
//				"\nEl Servicio de transmisión de datos vía “GPRS” será proporcionado por medio de un operador externo, cuya tarjeta de datos proporciona un reporte cada diez (10) minutos, respecto de cada una de las UNIDADES. " +
//				"\nLas Partes en este acto, acuerdan que, el servicio de transmisión de datos vía “GPRS” está incluido en el pago del servicio. " +
//				"\n", A8));
//				para.add(p15);
//				
//				Paragraph p16 = new Paragraph(new Phrase("" +
//				"SEPTIMA.- VIGENCIA" +
//				"", A8u));
//				para.add(p16);
//				
//				Paragraph p17 = new Paragraph(new Phrase("" +
//				"\nEl contrato de mantenimiento y de acceso serán vinculantes desde la aceptación de la oferta o firma del contrato por el cliente y entrará en vigor en el momento de la instalación y puesta a punto de los equipos por la empresa, que se formalizará con la asignación de nombre de usuario y contraseña y la puesta a disposición del cliente de estos datos. " +
//				"\nLas PARTES en este acto, acuerdan que la vigencia del presente Contrato será de "+obtenerMesesXlocalizadorXcontrato(idProsOPer)+" meses, término que empezará a correr en el momento de la instalación y puesta a punto de los equipos por la empresa, que se formalizará con la asignación de nombre de usuario y contraseña y la puesta a disposición del cliente de estos datos.  " +
//				"\nTranscurrido este periodo y si el cliente lo desea, el contrato se podrá renovar, entre LA EMPRESA y el cliente final. " +
//				"\nEn caso de que el CLIENTE no desee renovar el contrato, este se obliga a informar a la EMPRESA con treinta (30) días de antelación y vencido el contrato se procederá a la retirada del EQUIPO de localización satelital. Para ello el CLIENTE se compromete en un plazo no mayor de treinta (30) días, a poner a disposición de la EMPRESA la UNIDAD, para poder realizar la operación en el mismo municipio donde se instaló o en su defecto en el Distrito Federal. En caso de que no sea posible realizarlo en algunas de esas localizaciones, se cobrará los viáticos de viaje a la localización que indique el CLIENTE." +
//				"\n", A8));
//				para.add(p17);
//				
//				
//				Paragraph p18 = new Paragraph(new Phrase("" +
//				"OCTAVA.- RESPONSABILIDADES FISCALES" +
//				"", A8u));
//				para.add(p18);
//				
//				Paragraph p19 = new Paragraph(new Phrase("" +
//				"\nToda obligación de naturaleza fiscal que se cause o se derive de este Contrato, será por cuenta de cada una de las PARTES, según proceda, obligándose las PARTES a enterarlas al fisco correspondiente, de acuerdo con su propia responsabilidad. " +
//				"\n", A8));
//				para.add(p19);
//				
//				Paragraph p20 = new Paragraph(new Phrase("" +
//				"NOVENA. - CONFIDENCIALIDAD" +
//				"", A8u));
//				para.add(p20);
//				
//				Paragraph p200 = new Paragraph(new Phrase("" +
//				"\nLa presente Cláusula tiene por objeto establecer las bases y lineamientos sobre los cuales se manejara la información escrita y verbal (en adelante “La Información”), que mutuamente se proporcionen las PARTES con motivo de la celebración del presente Contrato. " +
//				"\nSalvo lo expresamente establecido en este documento y en las Leyes aplicables vigentes, ninguna de las PARTES, podrá divulgar o revelar a persona alguna, en parte o en su totalidad La Información, proporcionada directa o indirectamente por alguna de las PARTES, sus factores, sus dependientes, sus subsidiarias o sus filiales, sin el consentimiento previo y por escrito de la otra Parte. " +
//				"\nEn caso de existir alguna duda o controversia en cuanto a si La Información, es confidencial o no, las PARTES acuerdan que esta deberá ser tratada como confidencial y por ende estará sujeta a los términos del presente Contrato.  " +
//				"\nLas PARTES acuerdan que toda aquella información que sea de dominio público o bien que sea requerida por autoridad alguna, en los términos de la leyes mexicanas, no estará sujeta a lo dispuesto en esta cláusula. " +
//				"\nLas Partes acuerdan que toda la Información que sea revelada por una Parte a la otra Parte, por ningún motivo podrá divulgarla sin la autorización expresa y por escrito de la otra Parte. " +
//				"\nNinguna de las Partes podrá utilizar directa o indirectamente La Información para fines distintos a los expresamente autorizados por la Parte a la que  pertenezca, y tampoco podrá entregar o dar a conocer La Información a quien cada una de las Partes considere como su competencia, ni a terceras personas. " +
//				"\nEl hecho de que las PARTES terminen por cualquier causa su relación de negocios, no las exime de todas las obligaciones contenidas en este Contrato, hasta por 5 (cinco) años. " +
//				"\n", A8));
//				para.add(p200);
//
//				Paragraph p21 = new Paragraph(new Phrase("" +
//				"DECIMA.- USO SOBRE EL EQUIPO" +
//				"", A8u));
//				para.add(p21);
//
//				Paragraph p211 = new Paragraph(new Phrase("" +
//				"\nEl CLIENTE no podrá hacer uso del EQUIPO y/o de la Licencia de Uso, en forma distinta a lo convenido en el presente instrumento jurídico, es decir, el EQUIPO únicamente será utilizado para los fines establecidos en el presente Contrato. " +
//				"\n\nAsimismo, el CLIENTE no podrá contravenir las disposiciones legales en materia de Propiedad Industrial y de Derechos de Autor, relativos a la Licencia de Uso, EQUIPO y Sistemas Operativos de Funcionamiento, cuya titularidad corresponde exclusivamente a la EMPRESA. " +
//				"\n", A8));
//				para.add(p211);
//				
//				Paragraph p22 = new Paragraph(new Phrase("" +
//				"DÉCIMA PRIMERA.- FUNCIONAMIENTO DE LOS EQUIPOS" +
//				"", A8u));
//				para.add(p22);
//				
//				Paragraph p23 = new Paragraph(new Phrase("" +
//				"\nEl CLIENTE acepta y reconoce que recibe el EQUIPO en perfecto estado de funcionamiento, el cual ha sido instalado correctamente y verificado por el personal capacitado por parte de la EMPRESA. " +
//				"", A8));
//				para.add(p23);
//				
//				if(oper.getTPerson().equals("S")){
//					Paragraph p7 = new Paragraph(new Phrase("\nEn caso de que las UNIDADES requieran accesorios adicionales a los necesarios para su instalación, o bien, " +
//							"en caso de que existan unidades nuevas o de la denominadas de doble piso, que por sus particularidades utilizan o requieren una instalación distinta, o que sea necesario utilizar materiales adicionales para su debida instalación, se notificará en forma inmediata al CLIENTE, lo anterior para que autorice el pago de los gastos adicionales para la debida instalación de los EQUIPOS. " +
//							"", A8));
//					para.add(p7);
//				}else{
//					Paragraph p7 = new Paragraph(new Phrase("\nEn caso de que las UNIDADES requieran accesorios adicionales a los necesarios para su instalación, o bien, " +
//							"que por sus particularidades utilizan o requieren una instalación distinta, o que sea necesario utilizar materiales adicionales para su debida instalación, se notificará en forma inmediata al CLIENTE, lo anterior para que autorice el pago de los gastos adicionales para la debida instalación de los EQUIPOS.  " +
//							"", A8));
//					para.add(p7);
//				}
//
//				Paragraph p25 = new Paragraph(new Phrase("" +
//				"\nLa EMPRESA no se hará responsable de aquellos EQUIPOS ni tarjetas de transmisión de datos que presenten cualquier signo de manipulación por parte de cualquier persona ajena al personal de la empresa, lo cual se hará del conocimiento inmediato del CLIENTE, a efecto de deslindar cualquier tipo de responsabilidad. " +
//				"\n", A8));
//				para.add(p25);
//				
//				Paragraph p26 = new Paragraph(new Phrase("" +
//				"DÉCIMA SEGUNDA.- RESPONSABILIDADES" +
//				"", A8u));
//				para.add(p26);
//
//				Paragraph p27 = new Paragraph(new Phrase("" +
//				"\nDerivado de los servicios que presta la EMPRESA, el CLIENTE en este acto libera a la EMPRESA de cualquier responsabilidad de cualquier naturaleza jurídica que pudiera surgir, por daños o pérdidas totales o parciales de las UNIDADES, robos, asaltos, secuestro, accidentes de cualquier índole y cualquier otro hecho o evento jurídico o de la naturaleza, que tenga como consecuencia directa o indirecta la pérdida total o parcial, o el menoscabo económico o jurídico de las UNIDADES, en la inteligencia que la EMPRESA únicamente presta el servicios de monitoreo de las UNIDADES. " +
//				"\n", A8));
//				para.add(p27);
//
//				Paragraph p28 = new Paragraph(new Phrase("" +
//				"DÉCIMA TERCERA.- GARANTIAS" +
//				"", A8u));
//				para.add(p28);
//
//				Paragraph p29 = new Paragraph(new Phrase("" +
//				"\nLa EMPRESA garantiza el cabal cumplimiento del EQUIPO por todo el tiempo de vigencia del presente Contrato, incluso, si el EQUIPO presentara alguna falla en su funcionamiento, por causas no imputables a el CLIENTE, la EMPRESA se compromete a reponerlo, sin que se genere costo alguno para el CLIENTE, dentro de los 8 (OCHO) días hábiles siguientes de haber retirado el EQUIPO dañado para su revisión y reparación. La EMPRESA se hará responsable en caso de fallas mecánicas en las UNIDADES imputables al EQUIPO. " +
//				"\n", A8));
//				para.add(p29);
//
//				Paragraph p30 = new Paragraph(new Phrase("" +
//				"DÉCIMA CUARTA.- RESTRICCIONES DE USO" +
//				"", A8u));
//				para.add(p30);
//
//				Paragraph p31 = new Paragraph(new Phrase("" +
//				"\nLas PARTES en este acto, convienen en restringir el uso del EQUIPO bajo los siguientes términos: " +
//				"\n\na) El CLIENTE no podrá variar en forma alguna la estructura del EQUIPO, ni en su exterior ni en su interior. Cualquier modificación a la estructura del EQUIPO ya sea en su interior o en su exterior, dará lugar a la pérdida de la garantía establecida en la cláusula inmediata anterior. " +
//				"\n\nb) Una vez concluida la instalación de cada uno de los EQUIPOS, la EMPRESA pondrá sellos de seguridad en cada una de ellas, lo anterior a efecto de garantizar la inviolabilidad de los mismos. En caso de que el CLIENTE violará los sellos de seguridad, verificados por el personal de la EMPRESA, la garantía señala en la cláusula anterior se cancelará en forma inmediata y definitiva, quedando obligado el CLIENTE a pagar el costo por la reparación total del equipo. " +
//				"\n", A8));
//				para.add(p31);
//
//				Paragraph p32 = new Paragraph(new Phrase("" +
//				"DÉCIMA QUINTA.- FALLAS EN EL EQUIPO" +
//				"", A8u));
//				para.add(p32);
//
//				Paragraph p300 = new Paragraph(new Phrase("" +
//				"\nEn relación con el servicio de transmisión de datos vía “GPRS”, la EMPRESA no se hace responsable de la calidad del servicio de Internet que proporcione la sociedad externa, asimismo, la EMPRESA no se hace responsable de fallas mecánicas y/o eléctricas de las UNIDADES con las que funcionara EL EQUIPO, liberando a LA EMPRESA de cualquier responsabilidad ocasionada por dichos siniestros o desperfectos. " +
//				"\n", A8));
//				para.add(p300);
//
//				Paragraph p34 = new Paragraph(new Phrase("" +
//				"DÉCIMA SEXTA.- MANTENIMIENTO" +
//				"", A8u));
//				para.add(p34);
//				
//				Paragraph p35 = new Paragraph(new Phrase("" +
//				"\nLa EMPRESA se obliga a dar manteniendo preventivo y correctivo al EQUIPO a partir de la firma del presente Contrato, para lo cual, la EMPRESA acudirá al domicilio del CLIENTE, a efecto de que el personal calificado revise el EQUIPO instalado en cada una de las UNIDADES, quien deberán informar al CLIENTE sobre cualquier acción a realizarse sobre el EQUIPO. " +
//				"\nPara la revisión del EQUIPO, la EMPRESA deberá concertar una cita con el CLIENTE, quien le indicará el horario y el nombre del personal autorizado por la EMPRESA que lo atenderá para la revisión del EQUIPO, otorgando el CLIENTE todas las facilidades que estén a su alcance para el debido desempeño en el mantenimiento de los mismos. " +
//				"\n", A8));
//				para.add(p35);
//				
//				Paragraph p36 = new Paragraph(new Phrase("" +
//				"DÉCIMA SEPTIMA.- RELACIÓN LABORAL" +
//				"", A8u));
//				para.add(p36);
//				
//				Paragraph p37 = new Paragraph(new Phrase("" +
//				"\nLas PARTES en este acto expresan que, cada una de ellas utilizará a su propio personal para la ejecución del objeto de este Contrato, por lo que cada una asume expresamente todas las obligaciones y derechos que derivan de la relación contractual de trabajo con sus trabajadores, con los que las PARTES no tendrán ninguna relación de trabajo o de otra índole, ni obligación o responsabilidad fundada o derivada de la Ley Federal del Trabajo, de la Ley del Seguro Social, de la Ley del Instituto del Fondo Nacional de la Vivienda para los trabajadores o de los contratos de trabajo que celebren las PARTES con sus trabajadores. " +
//				"\nCada PARTE se obliga a sacar en paz y a salvo a la otra PARTE de cualquier juicio ó reclamación laboral ó de seguridad social de que se trate, derivadas del presente Contrato, aún cuando no sea demandada en lo principal. Si por alguna circunstancia las autoridades competentes ordenaran a una de las PARTES el pago de prestaciones en favor del personal de la otra PARTE, ésta última se obliga a reembolsar a la PARTE que pago el monto de las mismas, así como a pagar los honorarios de los profesionistas encargados de su defensa aún y cuando no haya sido condenada. " +
//				"\n", A8));
//				para.add(p37);
//				
//				Paragraph p38 = new Paragraph(new Phrase("" +
//				"DÉCIMA OCTAVA.- TERMINACIÓN ANTICIPADA" +
//				"", A8u));
//				para.add(p38);
//				
//				Paragraph p388 = new Paragraph(new Phrase("" +
//				"\nEn el supuesto de que se actualice algún evento que no sea imputable a ninguna de las PARTES y haga imposible el cumplimiento del objeto del presente Contrato, cualquiera de ellas  mediante aviso por escrito a la otra o ambas de común acuerdo, podrán darlo por terminado anticipadamente. " +
//				"\n", A8));
//				para.add(p388);
//				
//				Paragraph p39 = new Paragraph(new Phrase("" +
//				"DÉCIMA NOVENA.- CAUSALES DE RESCISIÓN" +
//				"", A8u));
//				para.add(p39);
//				
//				Paragraph p40 = new Paragraph(new Phrase("" +
//				"\nEn caso de incumplimiento ya sea por parte del CLIENTE o la EMPRESA, a cualquiera de las obligaciones pactadas en el presente instrumento, la parte afectada, podrá rescindir este contrato sin responsabilidad alguna para sí misma.  " +
//				"\nPara tal efecto, la PARTE que determine rescindir el Contrato, deberá notificarlo por escrito a la parte en incumplimiento en su domicilio legal señalado en el presente instrumento, precisando la causa o causas por las que determine la rescisión.  " +
//				"\nAmbas PARTES tendrán la posibilidad de subsanar la violación o incumplimiento a las cláusulas del presente Contrato en un plazo de 60 días naturales, con el propósito de evitar la rescisión de este acuerdo de voluntades. " +
//				"\nDe igual manera, la EMPRESA podrá rescindir el presente contrato sin responsabilidad alguna para sí misma, si el CLIENTE no cumple con sus obligaciones de pago.  " +
//				"\nEn  caso de que el “CLIENTE” desee romper de manera unilateral el contrato antes del vencimiento del periodo forzoso sin causa justificada la EMPRESA no estará obligada a realizar ningún pago al CLIENTE en función al tiempo pendiente hasta el final de la vida del contrato, sin que ello sea óbice para que la empresa reclame cuantos daños y perjuicios entienda que le corresponden. El “CLIENTE” se verá obligado a dar acceso a la EMPRESA para que pueda desmontar loe EQUIPOS en renta. " +
//				"\nLa extinción del Contrato no perjudicará o afectará a los derechos adquiridos o a las demandas y responsabilidad de las Partes. " +
//				"\n", A8));
//				para.add(p40);
//				
//				Paragraph p41 = new Paragraph(new Phrase("" +
//				"VIGESIMA.- CASO FORTUITO O FUERZA MAYOR" +
//				"", A8u));
//				para.add(p41);
//				
//				Paragraph p42 = new Paragraph(new Phrase("" +
//				"\nNinguna de las Partes será responsable de cualquier incumplimiento de este Contrato, que resulte de caso fortuito o fuerza mayor. " +
//				"\n", A8));
//				para.add(p42);
//				
//				Paragraph p43 = new Paragraph(new Phrase("" +
//				"VIGESIMA PRIMERA.- AVISOS Y NOTIFICACIONES" +
//				"", A8u));
//				para.add(p43);
//				
//				Paragraph p44 = new Paragraph(new Phrase("" +
//				"\nPara todos los efectos relacionados con este contrato, las partes señalan como domicilios los siguientes: " +
//				"\n\nLA EMPRESA: Avenida Ejercito Nacional número 539, despacho 1403-04, Colonia Granada, Código Postal 11520, Delegación Miguel Hidalgo Distrito Federal. " +
//				"\n\nEL  CLIENTE: "+oper.getDomAll()+" " +
//				"\n\nAmbas partes convienen expresamente en darse aviso por escrito de cualquier cambio de domicilio y en tanto no se informe el mismo, en forma fehaciente, las comunicaciones que se giren o las notificaciones que se practiquen se entenderán legalmente efectuadas en los domicilios señalados en este contrato. " +
//				"\n", A8));
//				para.add(p44);
//				
//				Paragraph p45 = new Paragraph(new Phrase("" +
//				"VIGESIMA SEGUNDA.- MODIFICACIONES" +
//				"", A8u));
//				para.add(p45);
//				
//				Paragraph p46 = new Paragraph(new Phrase("" +
//				"\nCuando las necesidades para la ejecución de los servicios contratados lo requieran, las PARTES podrán pactar modificaciones al presente Contrato, mediante convenio modificatorio suscrito por ambas PARTES, en el que se precisarán los términos contractuales que acuerden variar, en la inteligencia que el resto de las estipulaciones contenidas en el presente instrumento subsistirán en su vigencia y obligatoriedad.      " +
//				"\n", A8));
//				para.add(p46);
//				
//				Paragraph p47 = new Paragraph(new Phrase("" +
//				"VIGESIMA TERCERA. - ACUERDO ÚNICO" +
//				"", A8u));
//				para.add(p47);
//				
//				
//				Paragraph p48 = new Paragraph(new Phrase("" +
//				"\nEste Contrato con sus cláusulas, debidamente firmado; así como, los escritos acordados entre ambas Partes, constituyen el único acuerdo entre LAS PARTES, y deja sin efecto cualquier otra negociación, obligación o comunicación entre las mismas, ya sea en forma oral o por escrito, pactada con anterioridad a la fecha de firma de este instrumento. " +
//				"\n", A8));
//				para.add(p48);
//				
//				Paragraph p49 = new Paragraph(new Phrase("" +
//				"VIGESIMA CUARTA.- AUSENCIA DE VICIOS DEL CONSENTIMIENTO" +
//				"", A8u));
//				para.add(p49);
//				
//				Paragraph p499 = new Paragraph(new Phrase("" +
//				"\nLas partes manifiestan que en la celebración de este acuerdo de voluntades no ha habido error, dolo, lesión o mala fe, ni vicio alguno del consentimiento, por lo que renuncian expresamente a cualquier acción derivada de lo anterior. " +
//				"\n", A8));
//				para.add(p499);
//				
//				Paragraph p50 = new Paragraph(new Phrase("" +
//				"VIGESIMA QUINTA.- ENCABEZADOS" +
//				"", A8u));
//				para.add(p50);
//				
//				Paragraph p51 = new Paragraph(new Phrase("" +
//				"\nLos encabezados del clausulado de este contrato han sido incluidos por conveniencia únicamente, y no constituyen parte del mismo. " +
//				"\n", A8));
//				para.add(p51);
//				
//				Paragraph p52 = new Paragraph(new Phrase("" +
//				"VIGESIMA SEXTA.- LEGISLACIÓN APLICABLE" +
//				"", A8u));
//				para.add(p52);
//				
//				Paragraph p53 = new Paragraph(new Phrase("" +
//				"\nLas PARTES se obligan a sujetarse estrictamente para el cumplimiento del presente Contrato, a los términos y requisitos que establece el Código de Comercio, el Código Civil Federal y en general a los ordenamientos legales que sean aplicables. " +
//				"\n", A8));
//				para.add(p53);
//				
//				Paragraph p54 = new Paragraph(new Phrase("" +
//				"VIGESIMA SEPTIMA.- JURISDICCION" +
//				"", A8u));
//				para.add(p54);
				
/*				Paragraph p55 = new Paragraph(new Phrase("" +
				"\nPara la interpretación, ejecución y cumplimiento del presente contrato, las Partes señalan expresamente que se aplicarán las disposiciones vigentes de los Códigos Civil y Mercantil para el Distrito Federal, así como para que, en caso de que surja controversia alguna, se someten a la jurisdicción y a los tribunales competentes del Distrito Federal, México renunciando expresamente a cualquier otro fuero que pudiere corresponderles en razón de sus domicilios, ya sea presentes o futuros. " +
				"El presente instrumento lo firman las Partes teniendo pleno conocimiento de lo convenido, así como de sus consecuencias y alcance legal, lo firman por duplicado en el Distrito Federal, México al día "+Parser.shDate(oper.getOperDB().getFechaFirma())+", surtiendo todos sus efectos legales a partir de dicha fecha, conservando cada una de las partes un ejemplar.\n\n" +

				"\n               “LA EMPRESA”                                                            “EL CLIENTE”\n\n\n\n", A8));
				para.add(p55);
				
			 	Paragraph p56 = new Paragraph();
			 	p56.add("\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t");
				try{
					p56.setAlignment(Element.ALIGN_LEFT);
					Image jpg;
					Chunk ch;
					jpg = Image.getInstance(DataHard.ADDSERV + "FirmaLocalizador.jpg");
					jpg.scalePercent(55);
					ch = new Chunk(jpg, 0, -5);
					p56.add(ch);
					para.add(p56);
			    } catch (Exception e) {
			    	Logger.log(Logger.ERROR, "Excepcion que esta ocurriendo por la imagen");
			    }
				
				Paragraph p57 = new Paragraph(new Phrase("" +
				"\n" +
				"________________________________                         ________________________________ \n" +
				"		  JOAQUIN BUENO CHOMÓN                                    "+oper.getTitular()+"\n" +
				"         AVLLOGIC S.A. de C.V. " +
				"\n", A8));
				//+ "\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n" +
				//"" +
				//"" +
				//"" +
				//"" +
				//"AVLLOGIC S.A. DE C.V.   AV. EJERCITO NACIONAL NO. 539 DESPACHO 1403-04 COLONIA GRANADA  C.P 11520 DELEGACION MIGUEL HIDALGO D.F   TEL. (55)5550-0851 Y 01800-765-7655 www.sherpasystem.com ", A8));				
				
		
		para.add(p57);
		para.setAlignment(Element.ALIGN_JUSTIFIED);*/
		
		return para;
		
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("msg.error.arg","en generadorTexto beneficia PDF");
		}
		
	}
	
	
    public static PdfPCell createImageCell(String path) throws DocumentException, IOException {
        Image img = Image.getInstance(path);
        img.setBorder(Rectangle.NO_BORDER);
        img.scalePercent(80);
        PdfPCell cell = new PdfPCell(img, true);
        cell.setBorder(Rectangle.NO_BORDER);
        return cell;
    } 	
	
    public static PdfPCell createTextCell(String text) throws DocumentException, IOException {
        PdfPCell cell = new PdfPCell();
        Paragraph p = new Paragraph(new Phrase(text, A14));
        p.setAlignment(Element.ALIGN_CENTER);
        cell.addElement(p);
        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
        cell.setBorder(Rectangle.NO_BORDER);
        return cell;
    }    
    
    /**
     * Creates a table; widths are set with setWidths().
     * @return a PdfPTable
     * @throws DocumentException
     * @throws FinanMadridException 
     */
    public PdfPTable createTable1(Long idProsOper) throws DocumentException, FinanMadridException {
//        PdfPTable table = new PdfPTable(3);
//        table.setWidthPercentage(100);
//        table.setWidths(new int[]{2, 1, 1});
//        PdfPCell cell;
//        cell = new PdfPCell(new Phrase("Table 1"));
//        cell.setColspan(3);
//        table.addCell(cell);
//        cell = new PdfPCell(new Phrase("Cell with rowspan 2"));
//        //cell.setRowspan(2);
//        table.addCell(cell);
//        table.addCell("row 1; cell 1");
//        table.addCell("row 1; cell 2");
//        table.addCell("row 2; cell 1");
//        table.addCell("row 2; cell 2");
//        return table;

    	//Tabla principal con tres columnas
    	DatosClienteVehiculoBeneficiaSqlFilter sqlfilter = new DatosClienteVehiculoBeneficiaSqlFilter(idProsOper);
    	List<SqlDatosClienteVehiculoBeneficia> sqlDatosProspectoVehiculos = new ArrayList<SqlDatosClienteVehiculoBeneficia>();
    	SqlDatosClienteVehiculoBeneficia sdpv = new SqlDatosClienteVehiculoBeneficia();
    	try {
    		sqlDatosProspectoVehiculos = (List<SqlDatosClienteVehiculoBeneficia>) filterService.findBySqlFilter(sqlfilter);
    		if(sqlDatosProspectoVehiculos != null){
    			sdpv = sqlDatosProspectoVehiculos.get(0);
    		}
		} catch (FinanMadridException e1) {
			e1.printStackTrace();
		}
        PdfPTable table = new PdfPTable(3);
        table.setWidthPercentage(100);
        table.setWidths(new int[]{49,2,49});
        table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);

        PdfPCell cell10;
        PdfPCell cell11;
        PdfPCell cell12;
        //Primer tabla de la primer columna (celda 1)
        PdfPTable innerTable1 = new PdfPTable(1);
        innerTable1.setWidthPercentage(100);
        cell10 = new PdfPCell();
        Paragraph p = new Paragraph(new Phrase("Ahora, si te quedas sin auto por una pérdida total por daños materiales, pérdida total o una pérdida parcial, tendrás " + 
           		"el beneficio de contar con un auto sustituto, así como un abogado y gestor especializados que te ayudarán a integrar el expediente de cara a la aseguradora " +
           		"por pérdida total hasta concluir la indemnización por parte de la misma.", A8));
        p.setAlignment(Element.ALIGN_JUSTIFIED);
        GrayColor gray = new GrayColor(0.9f);
        cell10.setBackgroundColor(gray);
        cell10.setBorder(Rectangle.NO_BORDER);
        cell10.addElement(p);
        innerTable1.addCell(cell10);

        //Segunda tabla de la primer columna (celda 2)
        cell11 = new PdfPCell();
        cell11.setBorder(Rectangle.NO_BORDER);
        innerTable1.addCell(cell11);
        
        //Tercera tabla de la primer columna (celda 3)
        //PdfPTable innerTable12 = new PdfPTable(1);
        //innerTable12.setWidthPercentage(100);
        cell12 = new PdfPCell();
        Paragraph p1 = new Paragraph(new Phrase("COBERTURAS", A10n));
        p1.setAlignment(Element.ALIGN_JUSTIFIED);
        cell12.addElement(p1);
		CatParametros catParametros = (CatParametros) getSiafaManejador().findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.BENEFICIA_DIAS);
		
        
        Paragraph p2 = new Paragraph(new Phrase("• Asesoría Legal y Gestoría para la indemnización por Pérdida Total, Robo y Daños Materiales. \n" +
        "• Auto Sustituto Pérdida Total por "+catParametros.getValor()+" días. \n• Auto Sustituto Pérdida Parcial por 7 días. ", A8));
        p2.setAlignment(Element.ALIGN_JUSTIFIED);
        cell12.addElement(p2);
        Paragraph p3 = new Paragraph(new Phrase("¿CUANDO PUEDO USARLO?", A10n));
        p3.setAlignment(Element.ALIGN_JUSTIFIED);
        cell12.addElement(p3);
        Paragraph p4 = new Paragraph(new Phrase("• Si te quedaste sin auto porque te lo robaron. \n" +
        "• Si te quedaste sin auto como resultado de un choque en el que se declaró como pérdida total o pérdida parcial mayor al deducible. ", A8));
        p4.setAlignment(Element.ALIGN_JUSTIFIED);
        cell12.addElement(p4);
        Paragraph p5 = new Paragraph(new Phrase("¿COMO LO USO?", A10n));
        p5.setAlignment(Element.ALIGN_JUSTIFIED);
        cell12.addElement(p5);
        Paragraph p6 = new Paragraph(new Phrase("• Asegúrate de contar con la documentación necesaria. \n" +
        "• Para una pérdida total por robo o colisión reporta el robo a tu aseguradora. \n" +
        "• Para una pérdida parcial mayor al deducible llama al 5636-0140. \n" +
        "• Proporciona los datos que se te solicitan y agenda una cita con el abogado o gestor especializado. \n" +
        "• El auto sustituto te será entregado una vez concretada la cita mencionada en el punto anterior donde deberás de llevar la documentación solicitada. \n" +
        "• Al término de uso del auto sustituto, deberás regresarlo en el mismo lugar donde se entregó.", A8));
        p6.setAlignment(Element.ALIGN_JUSTIFIED);
        cell12.addElement(p6);
        Paragraph p7 = new Paragraph(new Phrase("¿QUE DOCUMENTOS NECESITO PARA USAR EL AUTO SUSTITUTO?", A10n));
        p7.setAlignment(Element.ALIGN_JUSTIFIED);
        cell12.addElement(p7);
        Paragraph p8 = new Paragraph(new Phrase("• En caso de pérdida total por robo, denuncia el robo ante el Ministerio Público. \n" +
        "• En caso de pérdida total de daños materiales, dictamen de la Pérdida Total por parte de la aseguradora. \n" +
        "• En caso de pérdida parcial daños materiales, copia del volante de admisión al taller otorgada por parte de la aseguradora con sello de ingreso al centro de reparación autorizado. \n" +
        "En todos los casos además deberás presentar licencia de manejo, IFE o INE y garantía. \n", A8));
        p8.setAlignment(Element.ALIGN_JUSTIFIED);
        cell12.addElement(p8);
        Paragraph p9 = new Paragraph(new Phrase("¿QUE ES LA GARANTÍA Y POR QUÉ DEBO DARLA?", A10n));
        p9.setAlignment(Element.ALIGN_JUSTIFIED);
        cell12.addElement(p9);
        Paragraph p10 = new Paragraph(new Phrase("Es un depósito que se puede hacer en efectivo, a través de tarjeta de crédito o débito, ventanilla o vía " +
        "SPEI y podrá ser utilizado sólo en caso de algún daño o faltante al Auto Sustituto que tuviste en préstamo. ", A8));
        p10.setAlignment(Element.ALIGN_JUSTIFIED);
        cell12.addElement(p10);
        GrayColor gray1 = new GrayColor(0.9f);
        cell12.setBackgroundColor(gray1);
        cell12.setBorder(Rectangle.NO_BORDER);
        innerTable1.addCell(cell12);
        
        table.addCell(innerTable1);

        PdfPCell cell20;
        //Primer (y única) tabla de segunda columna
        PdfPTable innerTable2 = new PdfPTable(1);
        innerTable2.setWidthPercentage(100);
        cell20 = new PdfPCell();
        cell20.setBorder(Rectangle.NO_BORDER);
        innerTable2.addCell(cell20);
        table.addCell(innerTable2);
        
        PdfPCell cell30;
        PdfPCell cell31;
        PdfPCell cell32;
        PdfPCell cell33;
        //Primer tabla de trecera columna
        PdfPTable innerTable3 = new PdfPTable(1);
        innerTable3.setWidthPercentage(100);
        Paragraph par = new Paragraph();
        Phrase ph1 = new Phrase("No. de Certificado: ", A9n);
        ph1.add(new Chunk(sdpv.getContrato()+"\n", A9));
        Phrase ph2 = new Phrase("Beneficiario:  ", A9n);
        ph2.add(new Chunk(sdpv.getNombre()+"\n", A9));
        Phrase ph3 = new Phrase("Marca: ", A9n);
        ph3.add(new Chunk(sdpv.getMarca()+"     ", A9)); 
        ph3.add(new Chunk("Año: ", A9n));
        ph3.add(new Chunk(sdpv.getAnio()+"\n", A9));
        Phrase ph4 = new Phrase("Modelo:  ", A9n);
        ph4.add(new Chunk(sdpv.getModelo()+"\n", A9));
        Phrase ph8 = new Phrase("No. de Serie:  ", A9n);
        ph8.add(new Chunk(sdpv.getSerie()+"\n", A9));
        Phrase ph5 = new Phrase("Fecha de Emisión:  ", A9n);
        ph5.add(new Chunk(sdpv.getFechaInicio()+"\n", A9));
        Phrase ph6 = new Phrase("Vigencia al:  ", A9n);
        ph6.add(new Chunk(sdpv.getFechaFin()+"\n", A9));
        Phrase ph7 = new Phrase("Monto:  ", A9n);
        ph7.add(new Chunk("$"+sdpv.getMonto().toString()+" M.N. IVA incluido.", A9));
        //Phrase ph4 = new Phrase("No. de Certificado: "+ sdpv.getContrato() +"\nBeneficiario: "+sdpv.getNombre()+"\nMarca: "+sdpv.getMarca()+" Año: "+sdpv.getAnio()+
        //    	"\nModelo: "+sdpv.getModelo()+"\nNo. de Serie: "+sdpv.getSerie()+"\nFecha de emisión: "+ sdpv.getFechaInicio() +"\nVigencia al: "+sdpv.getFechaFin()+"\nMonto: "+sdpv.getMonto(), A8);
        
        par.setAlignment(Element.ALIGN_LEFT);
        par.add(ph1);
        par.add(ph2);
        par.add(ph3);
        par.add(ph4);
        par.add(ph8);
        par.add(ph5);
        par.add(ph6);
        par.add(ph7);
        cell30 = new PdfPCell();
        cell30.setBorder(Rectangle.NO_BORDER);
        cell30.setBackgroundColor(new Color(0x36, 0xA3, 0x18));
        cell30.addElement(par);
//        Image img;
//		try {
//			img = Image.getInstance(DataHard.ADDSERV + "certificado cibanco-16.jpg");
//	        img.setBorder(Rectangle.NO_BORDER);
//	        img.scalePercent(40);
//	        cell30 = new PdfPCell(img, true);
//	        cell30.setBorder(Rectangle.NO_BORDER);
//		} catch (MalformedURLException e) {
//			e.printStackTrace();
//		} catch (IOException e) {
//			e.printStackTrace();
//		}
        innerTable3.addCell(cell30);
        
        //Segunda tabla de la tercer columna (celda 2)
        cell31 = new PdfPCell();
        cell31.setBorder(Rectangle.NO_BORDER);
        innerTable3.addCell(cell31);
        
        cell32 = new PdfPCell();
        cell32.setBorder(Rectangle.NO_BORDER);
        Image img2;
		try {
			img2 = Image.getInstance(DataHard.ADDSERV + "certificado cibanco-15.jpg");
	        img2.setBorder(Rectangle.NO_BORDER);
	        img2.scalePercent(40);
	        cell32 = new PdfPCell(img2, true);
	        cell32.setBorder(Rectangle.NO_BORDER);
		} catch (MalformedURLException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
        innerTable3.addCell(cell32);
        
        cell33 = new PdfPCell(new Phrase("*Categoría del Auto Sustituto: Subcompacto, cuatro puertas, eléctrico o similar.", A10));
        cell33.setBorder(Rectangle.NO_BORDER);
        innerTable3.addCell(cell33);
        
        table.addCell(innerTable3);
        
        return table;
    }
 
    /**
     * Creates a table; widths are set with setWidths().
     * @return a PdfPTable
     * @throws DocumentException
     */
    public static PdfPTable createTable2() throws DocumentException {
        PdfPTable table = new PdfPTable(4);
        
        GrayColor gray = new GrayColor(0.7f);
        
        table.setWidthPercentage(100);
        table.setWidths(new int[]{5,45,25,25});
        table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
        
        PdfPCell celltel1;
        PdfPCell celltel2;
        PdfPCell celltel3;
        PdfPCell celltel4;
        
        celltel1 = new PdfPCell();
        Image imgtel;
        try {
			imgtel = Image.getInstance(DataHard.ADDSERV + "certificado-20.png");
	        imgtel.setBorder(Rectangle.NO_BORDER);
	        imgtel.scalePercent(40);
	        celltel1 = new PdfPCell(imgtel, true);
	        celltel1.setBackgroundColor(gray);
			celltel1.setHorizontalAlignment(Element.ALIGN_MIDDLE);
			celltel1.setVerticalAlignment(Element.ALIGN_MIDDLE);
	        celltel1.setBorder(Rectangle.NO_BORDER);
		} catch (MalformedURLException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
		table.addCell(celltel1);
		
		celltel2 = new PdfPCell(new Phrase("Para cualquier duda o sugerencia llama a los teléfonos", A10));
		celltel2.setBackgroundColor(gray);
		celltel2.setHorizontalAlignment(Element.ALIGN_MIDDLE);
		celltel2.setVerticalAlignment(Element.ALIGN_MIDDLE);
		celltel2.setBorder(Rectangle.NO_BORDER);
        table.addCell(celltel2);
        
        //PdfPCell cell30;
        //PdfPCell cell31;
		celltel3 = new PdfPCell(new Phrase("Para pérdida parcial: 5636-0140 \nPara pérdida total:     5636-0130 ", A8));
        //PdfPTable innerTable = new PdfPTable(1);
        //innerTable.setWidthPercentage(100);        
        //cell30 = new PdfPCell(new Phrase("Para pérdida parcial: 5636-0140", A8));
        //cell30.setBackgroundColor(gray); 
        //cell30.setBorder(Rectangle.NO_BORDER);        
        //innerTable.addCell(cell30);

        //cell31 = new PdfPCell(new Phrase("Para pérdida total:   5636-0130", A8));
        //cell31.setBackgroundColor(gray); 
        //cell31.setBorder(Rectangle.NO_BORDER);        
        //innerTable.addCell(cell31);
        
		celltel3.setBackgroundColor(gray);
		celltel3.setHorizontalAlignment(Element.ALIGN_MIDDLE);
		celltel3.setVerticalAlignment(Element.ALIGN_MIDDLE);
		celltel3.setBorder(Rectangle.NO_BORDER);
        //innerTable.addCell(celltel3);
        
        table.addCell(celltel3);

		celltel4 = new PdfPCell();
		Paragraph p = new Paragraph(new Phrase("ESTE DOCUMENTO NO TIENE VALIDEZ FISCAL", A5));
        p.setAlignment(Element.ALIGN_RIGHT);
        celltel4.addElement(p);
		celltel4.setHorizontalAlignment(Element.ALIGN_BOTTOM);
		celltel4.setVerticalAlignment(Element.ALIGN_BOTTOM);
		celltel4.setBackgroundColor(gray);
		celltel4.setBorder(Rectangle.NO_BORDER);
        table.addCell(celltel4);        
        
        return table;
    }
 
    /**
     * Creates a table; widths are set in the constructor.
     * @return a PdfPTable
     * @throws DocumentException
     */
    public static PdfPTable createTable3() throws DocumentException {
        PdfPTable table = new PdfPTable(new float[]{100});
        table.setWidthPercentage(100);
        PdfPCell cell;
        cell = new PdfPCell();
        Paragraph p = new Paragraph(new Phrase("Términos y Condiciones: ", A5n));
        cell.addElement(p);
        Paragraph p1 = new Paragraph(new Phrase("La vigencia de este certificado está relacionada con el plazo total del financiamiento otorgado por CI Banco. Pagadera de acuerdo a la " +
                "contratación no reembolsable en ningún caso. \nSe realizarán los cargos conforme al calendario de cobro y medio de pago ingresado al financiamiento otorgado por CI Banco. " +
                "El depósito de garantía se devolverá íntegro si el auto se regresa en las mismas condiciones en las que fue entregado, incluyendo gasolina, Los riesgos amparados por este certificado " +
                "son: pérdida total por daños materiales, pérdida total por robo total y pérdida parcial por daños materiales mayor al deducible. En los casos de Pérdida Total por Daños Materiales " +
                "y Pérdida Total por Robo se asignará al Beneficiario, una vez reportado el siniestro o el robo por parte del Beneficiario/Aseguradora, un Abogado Especialista ó Gestor Especializado según sea el caso. " +
                "El beneficio del Auto Sustituto se asignará cuando se realice la primera cita donde se le notificará al Beneficiario cómo solicitar el mismo. \n" +
                "Para más detalles sobre términos y condiciones de este servicio, consulta: www.beneficia.mx/cisegurosasistenciaintegral", A5));
        //Phrase b1 = ;
        //p1.add(b1);
        p1.setAlignment(Element.ALIGN_JUSTIFIED);
        //p1.add(phrase);
        cell.addElement(p1);
        Paragraph p2 = new Paragraph(new Phrase("\n"));
        cell.addElement(p2);
        Paragraph p3 = new Paragraph(new Phrase("En cumplimiento con lo establecido por la Ley de Protección de Datos Personales en Posesión de Particulares (LFPDPPP), le invitamos a consultar el aviso de " +
                "privacidad integral en nuestra página web http://www.beneficia.mx/vialassist/aviso.php en donde podrá conocer los términos y condiciones en que serán tratados sus datos personales, " +
                "como los terceros con quienes compartimos su inforamción personal y la forma en que podrá ejercer sus derechos ARCO (Acceso, Rectificación, Cancelación y Oposición). ", A5));
        //Phrase b2 = ;
        //p3.add(b2);
        p3.setAlignment(Element.ALIGN_JUSTIFIED);
        //p3.add(phrase1);
        cell.addElement(p3);
        cell.setBorder(Rectangle.NO_BORDER);
        table.addCell(cell);
        
        return table;
    }
 
    /**
     * Creates a table; widths are set with special setWidthPercentage() method.
     * @return a PdfPTable
     * @throws DocumentException
     */
    public static PdfPTable createTable4() throws DocumentException {
        PdfPTable table = new PdfPTable(new float[]{100});
        table.setWidthPercentage(100);
        PdfPCell cell;
        Image img;
        cell = new PdfPCell();
        try {
			img = Image.getInstance(DataHard.ADDSERV + "certificado-FinanMadrid-23.jpg");
	    	img.setAlignment(Image.MIDDLE);
	    	img.scaleAbsoluteHeight(20);
	    	img.scaleAbsoluteWidth(20);
	    	img.scalePercent(100);
	    	cell = new PdfPCell(img, true);
	    	cell.setBorder(Rectangle.NO_BORDER);
		} catch (MalformedURLException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
		table.addCell(cell);
        return table;
    }
 
//    public class TextFooter {
//     
//        class MyFooter extends PdfPageEventHelper {
//            Font ffont = new Font(Font.UNDEFINED, 5, Font.ITALIC);
//     
//            public void onEndPage(PdfWriter writer, Document document) {
//                PdfContentByte cb = writer.getDirectContent();
//                //Phrase header = new Phrase("this is a header", ffont);
//                Phrase footer = new Phrase("this is a footer", ffont);
//                /*ColumnText.showTextAligned(cb, Element.ALIGN_CENTER,
//                        header,
//                        (document.right() - document.left()) / 2 + document.leftMargin(),
//                        document.top() + 10, 0);*/
//                ColumnText.showTextAligned(cb, Element.ALIGN_CENTER, footer, 
//                		(document.right() - document.left()) / 2 + document.leftMargin(),
//                        document.bottom() - 10, 0);
//            }
//        }
//    }
    
	public void setActivaManejador(ActivaManejador activaManejador) {
		this.activaManejador = activaManejador;
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
	
}
