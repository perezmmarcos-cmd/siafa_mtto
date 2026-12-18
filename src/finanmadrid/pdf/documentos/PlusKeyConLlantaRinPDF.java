package finanmadrid.pdf.documentos;

import hildebrando.framework.logging.Logger;

import java.awt.Color;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.MalformedURLException;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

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
import finanmadrid.comun.dominio.DataHard;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.activacion.ActivaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.Vehiculos;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;
import finanmadrid.persistencia.servicios.FilterService;

public class PlusKeyConLlantaRinPDF extends SiafaAction{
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
	    	
	        Long idOper = Parser.mkLong(req.getParameter("idOper"));
			if(idOper == null)
	        {
	        	res.sendRedirect("errorPage.jsp");
		        Logger.log(Logger.ERROR,"error al no hay datos en db");
		        return;
	        }
	    	Document document = new Document();
	    	ByteArrayOutputStream baos = new ByteArrayOutputStream();
	    	
	    	PdfWriter.getInstance(document, baos);
	    	
	    	document.open();
	    	document.newPage();
	        Operaciones operaciones = (Operaciones) getSiafaManejador().findUniqueByProperties(Operaciones.class, "idOper = ? ", idOper);

	    	document.add(generadorTexto(operaciones.getProspectoOperaciones().getIdProsOper(), operaciones.getNumeroContrato()));
	    	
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
	private Paragraph generadorTexto(Long idProsOPer,String numeroContrato)throws FinanMadridException{
		try {
	    Paragraph para = new Paragraph(10);
	    
        PdfPTable tablep = createTable1(idProsOPer,numeroContrato);
        para.add(tablep);
       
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
     * @throws IOException 
     */
    public PdfPTable createTable1(Long idProsOper, String numeroContrato) throws DocumentException, FinanMadridException, IOException {

        PdfPTable table = new PdfPTable(1);
        table.setWidthPercentage(100);
        table.setWidths(new int[]{100});
        table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);

        PdfPCell cell11;
        PdfPCell cell12;
        
        table.addCell(createImageCell(DataHard.ADDSERV + "llantasConPlusKeyBaseA.jpg"));
        //Primer tabla de la primer columna (celda 1)
        PdfPTable innerTable1 = new PdfPTable(1);
        innerTable1.setWidthPercentage(100);
        
        //Segunda tabla de la primer columna (celda 2)
        cell11 = new PdfPCell();
        cell11.setBorder(Rectangle.NO_BORDER);
        innerTable1.addCell(cell11);
        
        
        VwProsVehiculoCotizacion vwProsVehiculoCotizacion = (VwProsVehiculoCotizacion) getSiafaManejador().findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", idProsOper);
		Vehiculos vehiculos = (Vehiculos) getSiafaManejador().findUniqueByProperties(Vehiculos.class, "idVehiculo = ? ", vwProsVehiculoCotizacion.getVehiculos().getIdVehiculo());
		VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) getSiafaManejador().findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ? ", idProsOper);
	
        Operaciones operaciones = (Operaciones) getSiafaManejador().findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ? ", idProsOper);
        
        cell12 = new PdfPCell();
        Paragraph p1 = new Paragraph(new Phrase("No. Certificado: "+operaciones.getNumeroContrato()+"\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\tModelo:  "+vehiculos.getCatModelos().getId().getAnio() +" ", A8));
        p1.setAlignment(Element.ALIGN_JUSTIFIED);
        cell12.addElement(p1);
        
        Paragraph p2 = new Paragraph(new Phrase("Inicio Vigencia:  "+Parser.shDate(operaciones.getFechaFirma())+"\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\tNo. Serie:  "+(vehiculos.getSerie()==null?"":vehiculos.getSerie())+" ", A8));
        p2.setAlignment(Element.ALIGN_JUSTIFIED);
        cell12.addElement(p2);
        //la vigencia es por un año
        Paragraph p3 = new Paragraph(new Phrase("Fin Vigencia: "+Parser.shDate(Parser.obtenerFechaSumandoMes(operaciones.getFechaFirma(),36L))+"\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\tMarca: "+vehiculos.getCatModelos().getId().getCatMarcas().getDescripcion()+" ", A8));
        p3.setAlignment(Element.ALIGN_JUSTIFIED);
        cell12.addElement(p3);

        Paragraph p4 = new Paragraph(new Phrase("Asegurado:  "+vwClientesProspecto.getNombreCompletoN()+"\t\t\t\t\t\t\t\t\t\t\t\t\tSubmarca:   "+vehiculos.getCatModelos().getDescripcion()+" ", A8));
        p4.setAlignment(Element.ALIGN_JUSTIFIED);
        cell12.addElement(p4);
        
        GrayColor gray1 = new GrayColor(0.9f);
        cell12.setBackgroundColor(gray1);
        cell12.setBorder(Rectangle.NO_BORDER);
        innerTable1.addCell(cell12);
        
        table.addCell(innerTable1);
        table.addCell(createImageCell(DataHard.ADDSERV + "llantasConPlusKeyBaseB.jpg"));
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
 
	public void setActivaManejador(ActivaManejador activaManejador) {
		this.activaManejador = activaManejador;
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
	
}
