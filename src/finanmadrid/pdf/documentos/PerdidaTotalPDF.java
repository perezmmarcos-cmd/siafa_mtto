package finanmadrid.pdf.documentos;

import java.awt.Color;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Date;
import java.util.List;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import com.lowagie.text.Cell;
import com.lowagie.text.Document;
import com.lowagie.text.DocumentException;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.Image;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Phrase;
import com.lowagie.text.Rectangle;
import com.lowagie.text.Table;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;

import finanmadrid.actions.SiafaAction;
import finanmadrid.comun.dominio.DataHard;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.activacion.ActivaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.Amortizaciones;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.Vehiculos;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;
import finanmadrid.persistencia.servicios.FilterService;
import hildebrando.framework.logging.Logger;

public class PerdidaTotalPDF extends SiafaAction{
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
	        document.add(estructuraSubtablas(operaciones.getProspectoOperaciones().getIdProsOper()));
	        document.add(generadorTexto3(operaciones.getProspectoOperaciones().getIdProsOper(), operaciones.getNumeroContrato()));
	        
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
        table.addCell(createImageCell(DataHard.ADDSERV + "perdida_total_a.png"));
        //Primer tabla de la primer columna (celda 1)
        PdfPTable innerTable1 = new PdfPTable(1);
        innerTable1.setWidthPercentage(100);
        
        //Segunda tabla de la primer columna (celda 2)
        cell11 = new PdfPCell();
        cell11.setBorder(Rectangle.NO_BORDER);
        innerTable1.addCell(cell11);
                
        table.addCell(innerTable1);
        return table;
    }
     
    
	/**
	 * genera el texto para la declaracion del localizador
	 * @param oper
	 * @return
	 */
	private Paragraph generadorTexto3(Long idProsOPer,String numeroContrato)throws FinanMadridException{
		try {
	    Paragraph para = new Paragraph(10);
	    
        PdfPTable tablep = createTable3(idProsOPer,numeroContrato);
        para.add(tablep);
       
		return para;
		
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("msg.error.arg","en generadorTexto beneficia PDF");
		}
		
	}
    
    
    public PdfPTable createTable3(Long idProsOper, String numeroContrato) throws DocumentException, FinanMadridException, IOException {

        PdfPTable table = new PdfPTable(1);
        table.setWidthPercentage(100);
        table.setWidths(new int[]{100});
        table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);

        PdfPCell cell11;
        //PdfPCell cell12;
        
        //table.addCell(createImageCell(DataHard.ADDSERV + "perdida_total_a.png"));
        //Primer tabla de la primer columna (celda 1)
        PdfPTable innerTable1 = new PdfPTable(1);
        innerTable1.setWidthPercentage(100);
        
        //Segunda tabla de la primer columna (celda 2)
        cell11 = new PdfPCell();
        cell11.setBorder(Rectangle.NO_BORDER);
        innerTable1.addCell(cell11);
        
        table.addCell(innerTable1);
        table.addCell(createImageCell(DataHard.ADDSERV + "perdida_total_b.png"));
        table.addCell(createImageCell(DataHard.ADDSERV + "perdida_total_c.png"));
        
        return table;
    }
    
    
	private Table estructuraSubtablas(Long idProsOper) {
		try {
			Table table = new Table(3);
			int H6widths[] = { 49,1,49 };
			table.setPadding(1);
			table.setSpacing(0);
			table.setBorder(0);
			table.setWidths(H6widths);
			table.setBorderWidth(0);
			table.setBorderWidthTop(0.5f);
			table.setWidth(100);
			
			table.insertTable(tablaIzquierda());
			table.insertTable(new Table(1));
			table.insertTable(tablaDerecha(idProsOper));
			
			return table;
		} catch (Exception e) {
			Logger.log(Logger.ERROR, "Error al crear estructuraSubtablas " + e.toString());
			return null;
		}
	}
    
	
	/**
	 * derecha
	 * @return
	 */
	private Table tablaDerecha(Long idProsOper) {
		try {
			Table table = new Table(1);
			int H6widths[] = {100};
			Cell cell;
			table.setPadding(1);
			table.setSpacing(0);
			table.setBorder(0);
			table.setWidths(H6widths);
			table.setWidth(30);
			table.setAlignment(Element.ALIGN_RIGHT);
					
			cell = new Cell(new Phrase("\n", A8));
			cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			cell.setColspan(1);
			table.addCell(cell);
			
	        VwProsVehiculoCotizacion vwProsVehiculoCotizacion = (VwProsVehiculoCotizacion) getSiafaManejador().findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", idProsOper);
			Vehiculos vehiculos = (Vehiculos) getSiafaManejador().findUniqueByProperties(Vehiculos.class, "idVehiculo = ? ", vwProsVehiculoCotizacion.getVehiculos().getIdVehiculo());
			VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) getSiafaManejador().findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ? ", idProsOper);
		
	        Operaciones operaciones = (Operaciones) getSiafaManejador().findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ? ", idProsOper);
	        
	        Paragraph p1 = new Paragraph(new Phrase("Nombre del titular: "+vwClientesProspecto.getNombreCompletoN(), A8));
	        p1.setAlignment(Element.ALIGN_RIGHT);
	        cell.addElement(p1);
	       	        
	        Paragraph p2 = new Paragraph(new Phrase("No. Certificado:  "+operaciones.getNumeroContrato(), A8));
	        p2.setAlignment(Element.ALIGN_RIGHT);
	        cell.addElement(p2);
	        
	        @SuppressWarnings("unchecked")
			List<Amortizaciones> listaTabla  = (List<Amortizaciones>) siafaManejador.findByProperties(Amortizaciones.class, "id.operaciones.idOper = ? ", operaciones.getIdOper());
	        String fechaExigibilidadUltimoReciboCadena="";
	        	
	        Date fechaExigibilidadUltimoRecibo = Parser.obtenerFechaRestandoOsumandoMeses(operaciones.getFechaFirma(), 48);
	        fechaExigibilidadUltimoReciboCadena = Parser.shDate(fechaExigibilidadUltimoRecibo);
	        
	        
	        Paragraph p3 = new Paragraph(new Phrase("Inicio Vigencia: "+ Parser.shDate(operaciones.getFechaFirma()) +" Fin Vigencia: "+fechaExigibilidadUltimoReciboCadena, A8));
	        p3.setAlignment(Element.ALIGN_RIGHT);
	        cell.addElement(p3);

	        Paragraph p4 = new Paragraph(new Phrase("Modelo:"+vehiculos.getCatModelos().getId().getAnio()+" No.Serie:"+(vehiculos.getSerie()==null?"":vehiculos.getSerie())+" ", A8));
	        p4.setAlignment(Element.ALIGN_RIGHT);
	        cell.addElement(p4);
	        
	        Paragraph p5 = new Paragraph(new Phrase("Marca:  "+vehiculos.getCatModelos().getId().getCatMarcas().getDescripcion()+" Submarca:   "+vehiculos.getCatModelos().getDescripcion()+" ", A8));
	        p5.setAlignment(Element.ALIGN_RIGHT);
	        cell.addElement(p5);
			
			return table;
		} catch (Exception e) {
			Logger.log(Logger.ERROR, "Error al crear tablaAvisoPrivacidad " + e.toString());
			return null;
		}
	}
	
	
	/**
	 * izquierda
	 * @return
	 */
	private Table tablaIzquierda() {
		try {
			Table table = new Table(1);
			int H6widths[] = {100};
			Cell cell;
			table.setPadding(1);
			table.setSpacing(0);
			table.setBorder(0);
			table.setWidths(H6widths);
			table.setWidth(30);
			table.setAlignment(Element.ALIGN_JUSTIFIED);
			
			cell = new Cell(new Phrase("\nAhora tu vehículo cuenta con "
					+ "el respaldo del certificado "
					+ "CarCover de Bradial, un "
					+ "servicio de asistencia en "
					+ "movilidad ante pérdida total o "
					+ "robo total..\r\n"
					+ "", A8));
			cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			cell.setColspan(1);
			table.addCell(cell);
			
			return table;
		} catch (Exception e) {
			Logger.log(Logger.ERROR, "Error al crear tablaAvisoPrivacidad " + e.toString());
			return null;
		}
	}
	
    
    
    
	public void setActivaManejador(ActivaManejador activaManejador) {
		this.activaManejador = activaManejador;
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
	
}
