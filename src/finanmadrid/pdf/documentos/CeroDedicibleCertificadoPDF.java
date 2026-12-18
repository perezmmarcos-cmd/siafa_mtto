package finanmadrid.pdf.documentos;

import hildebrando.framework.logging.Logger;

import java.awt.Color;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.MalformedURLException;
import java.util.List;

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
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.activacion.ActivaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.Cotizaciones;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectosFisicos;
import finanmadrid.persistencia.pojo.ProspectosMorales;
import finanmadrid.persistencia.pojo.Vehiculos;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.pojo.VwProsAccesoriosFinanciados;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;
import finanmadrid.persistencia.pojo.VwProspectosTelefono;
import finanmadrid.persistencia.servicios.FilterService;

public class CeroDedicibleCertificadoPDF extends SiafaAction{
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
			A8  = FontFactory.getFont(FontFactory.HELVETICA, 8, Font.NORMAL, new Color(0xff, 0xff, 0xff));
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
//	    ConversionNumeroALetra conv = new ConversionNumeroALetra();
//	 
	    Paragraph para = new Paragraph(10);
//		
//	    PdfPTable table = new PdfPTable(1);
//	    table.setWidthPercentage(100);
//	    table.setWidths(new int[]{100});
//	    table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
//	    table.addCell(createTextCell("Pensando en ti, en tu seguridad y comodidad, te ofrecemos \"CI Seguros Asistencia Integral\", para que sigas en tu camino."));
//	    para.add(table);
	    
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
    @SuppressWarnings("unchecked")
	public PdfPTable createTable1(Long idProsOper, String numeroContrato) throws DocumentException, FinanMadridException, IOException {

        PdfPTable table = new PdfPTable(1);
        table.setWidthPercentage(100);
        table.setWidths(new int[]{100});
        table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);

//        PdfPCell cell10;
        PdfPCell cell11;
        PdfPCell cell12;
        
        table.addCell(createImageCell(DataHard.ADDSERV + "cero_deducible_nuevo_a.jpg"));
        //Primer tabla de la primer columna (celda 1)
        PdfPTable innerTable1 = new PdfPTable(1);
        innerTable1.setWidthPercentage(100);
        
//        cell10 = new PdfPCell();
//        Paragraph p = new Paragraph(new Phrase("Ahora, si te quedas sin auto por una pérdida total por daños materiales, pérdida total o una pérdida parcial, tendrás " + 
//           		"el beneficio de contar con un auto sustituto, así como un abogado y gestor especializados que te ayudarán a integrar el expediente de cara a la aseguradora " +
//           		"por pérdida total hasta concluir la indemnización por parte de la misma.", A8));
//        p.setAlignment(Element.ALIGN_JUSTIFIED);
//        GrayColor gray = new GrayColor(0.9f);
//        cell10.setBackgroundColor(gray);
//        cell10.setBorder(Rectangle.NO_BORDER);
//        cell10.addElement(p);
//        innerTable1.addCell(cell10);

        //Segunda tabla de la primer columna (celda 2)
        cell11 = new PdfPCell();
        cell11.setBorder(Rectangle.NO_BORDER);
        innerTable1.addCell(cell11);
        
        //Tercera tabla de la primer columna (celda 3)
        //PdfPTable innerTable12 = new PdfPTable(1);
        //innerTable12.setWidthPercentage(100);
        
        
        
        VwProsAccesoriosFinanciados vwProsAccesoriosFinanciados = (VwProsAccesoriosFinanciados) getSiafaManejador().findUniqueByProperties(VwProsAccesoriosFinanciados.class, "idProsOper = ? ", idProsOper);
        
        VwProsVehiculoCotizacion vwProsVehiculoCotizacion = (VwProsVehiculoCotizacion) getSiafaManejador().findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", idProsOper);
		Vehiculos vehiculos = (Vehiculos) getSiafaManejador().findUniqueByProperties(Vehiculos.class, "idVehiculo = ? ", vwProsVehiculoCotizacion.getVehiculos().getIdVehiculo());
		VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) getSiafaManejador().findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ? ", idProsOper);
	
        Operaciones operaciones = (Operaciones) getSiafaManejador().findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ? ", idProsOper);
        
        String correo = "";

        if(SiafaConstantes.UNO_LONG.equals(vwClientesProspecto.getTp())){
    		Prospecto prospectoF = (Prospecto) getSiafaManejador().findUniqueByProperties(Prospecto.class, "statusActivo = 'S' and id.catAccesorios.tipoAccesorio = 4 and id.catRoles.idRol = 1 " +
    				"and id.prospectoOperaciones.idProsOper =  ?   ", idProsOper);
            ProspectosFisicos prospectosFisicos = (ProspectosFisicos) getSiafaManejador().findUniqueByProperties(ProspectosFisicos.class, "idProsFisico = ? ", prospectoF.getId().getIdAccesorio());
            correo = (prospectosFisicos.getCorreo()==null?"":prospectosFisicos.getCorreo());
        }else if(SiafaConstantes.DOS_LONG.equals(vwClientesProspecto.getTp())){
    		Prospecto prospectoM = (Prospecto) getSiafaManejador().findUniqueByProperties(Prospecto.class, "statusActivo = 'S' and id.catAccesorios.tipoAccesorio = 9 and id.catRoles.idRol = 1 " +
    				"and id.prospectoOperaciones.idProsOper =  ?   ", idProsOper);
            ProspectosMorales prospectosMorales = (ProspectosMorales) getSiafaManejador().findUniqueByProperties(ProspectosMorales.class, "idProsMoral = ? ", prospectoM.getId().getIdAccesorio());
            correo = (prospectosMorales.getCorreo()==null?"":prospectosMorales.getCorreo());
        }

        
        
		List<VwProspectosTelefono> vwProspectosTelefonoList = (List<VwProspectosTelefono>) getSiafaManejador().findByProperties(VwProspectosTelefono.class, "id.prospectoOperaciones.idProsOper = ? " +
				" ", idProsOper);
		String telefono = "";
		if(!vwProspectosTelefonoList.isEmpty()){
			for (VwProspectosTelefono elemnt : vwProspectosTelefonoList) {
				if(new Long(3L).equals(elemnt.getId().getTelefonos().getCatTipoTelefonos().getCveTipoTelefono())){
					telefono = (elemnt.getId().getTelefonos().getLada() ==null?"":elemnt.getId().getTelefonos().getLada())+" "+elemnt.getId().getTelefonos().getTelefono();
				}
			}
		}
        
//		List<Amortizaciones> amortizacionesList = (List<Amortizaciones>) getSiafaManejador().findByProperties(Amortizaciones.class, "id.operaciones.idOper = ? " +
//				" and  id.numeroRecibo = 1 ", operaciones.getIdOper());

//		Date fechaInicio = null;
//		if(!amortizacionesList.isEmpty()){
//			for (Amortizaciones element : amortizacionesList) {
//				fechaInicio = Parser.obtenerFechaRestandoOsumandoDias(element.getFechaFin(),1);
//			}
//		}
//		
//		List<Amortizaciones> amortizacionesListB = (List<Amortizaciones>) getSiafaManejador().findByProperties(Amortizaciones.class, "id.operaciones.idOper = ? " +
//				"  ", operaciones.getIdOper());
//		Collections.reverse(amortizacionesListB);
		
//		Date fechaFin = null;
//		if(!amortizacionesListB.isEmpty()){
//			for (Amortizaciones element : amortizacionesListB) {
//				fechaFin = Parser.obtenerFechaRestandoOsumandoDias(element.getFechaFin(),1);
//				break;
//			}
//		}
	     Cotizaciones cotizaciones = (Cotizaciones) getSiafaManejador().findUniqueByProperties(Cotizaciones.class, "idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
	     
	    int plazo =  (int)(cotizaciones.getPlazo()*1);
	     
        cell12 = new PdfPCell();
        Paragraph p1 = new Paragraph(new Phrase("No. Certificado: "+operaciones.getNumeroContrato()+"\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\tNombre del cliente:  "+vwClientesProspecto.getNombreCompletoN() +" ", A8));
        p1.setAlignment(Element.ALIGN_JUSTIFIED);
        cell12.addElement(p1);
        
        Paragraph p2 = new Paragraph(new Phrase("Email: "+correo+";\t\t Celular:  "+(telefono==null?"":telefono)+" ", A8));
        p2.setAlignment(Element.ALIGN_JUSTIFIED);
        cell12.addElement(p2);

        Paragraph p3 = new Paragraph(new Phrase("Marca: "+vehiculos.getCatModelos().getId().getCatMarcas().getDescripcion()+";\t\t Año: "+vehiculos.getCatModelos().getId().getAnio(), A8));
        p3.setAlignment(Element.ALIGN_JUSTIFIED);
        cell12.addElement(p3);

        Paragraph p4 = new Paragraph(new Phrase("Descripcion del vehiculo: "+vehiculos.getCatModelos().getDescripcion()+"\t\tNo de Serie:   "+(vehiculos.getSerie()==null?"":vehiculos.getSerie())+" ", A8));
        p4.setAlignment(Element.ALIGN_JUSTIFIED);
        cell12.addElement(p4);

        Paragraph p5 = new Paragraph(new Phrase("Fecha de emision:  "+Parser.shDate(operaciones.getFechaFirma())+"\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\tVigencia del:   "+Parser.shDate(operaciones.getFechaFirma())+" al: "+ Parser.shDate(Parser.obtenerFechaRestandoOsumandoMeses(operaciones.getFechaFirma(),plazo))  +"\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\tCosto: "+Parser.toMoneda(vwProsAccesoriosFinanciados.getCeroDeducible()), A8));
        p5.setAlignment(Element.ALIGN_JUSTIFIED);
        cell12.addElement(p5);

        
        GrayColor gray1 = new GrayColor(0.4f);
        cell12.setBackgroundColor(gray1);
        cell12.setBorder(Rectangle.NO_BORDER);
        innerTable1.addCell(cell12);
        
        table.addCell(innerTable1);
        table.addCell(createImageCell(DataHard.ADDSERV + "cero_deducible_nuevo_b.jpg"));

//        PdfPCell cell20;
//        //Primer (y única) tabla de segunda columna
//        PdfPTable innerTable2 = new PdfPTable(1);
//        innerTable2.setWidthPercentage(100);
//        cell20 = new PdfPCell();
//        cell20.setBorder(Rectangle.NO_BORDER);
//        innerTable2.addCell(cell20);
//        table.addCell(innerTable2);
//        
//        PdfPCell cell30;
//        PdfPCell cell31;
//        PdfPCell cell32;
//        PdfPCell cell33;
//        //Primer tabla de trecera columna
//        PdfPTable innerTable3 = new PdfPTable(1);
//        innerTable3.setWidthPercentage(100);
//        Paragraph par = new Paragraph();
//        Phrase ph1 = new Phrase("No. de Certificado: ", A9n);
//        ph1.add(new Chunk(sdpv.getContrato()+"\n", A9));
//        Phrase ph2 = new Phrase("Beneficiario:  ", A9n);
//        ph2.add(new Chunk(sdpv.getNombre()+"\n", A9));
//        Phrase ph3 = new Phrase("Marca: ", A9n);
//        ph3.add(new Chunk(sdpv.getMarca()+"     ", A9)); 
//        ph3.add(new Chunk("Año: ", A9n));
//        ph3.add(new Chunk(sdpv.getAnio()+"\n", A9));
//        Phrase ph4 = new Phrase("Modelo:  ", A9n);
//        ph4.add(new Chunk(sdpv.getModelo()+"\n", A9));
//        Phrase ph8 = new Phrase("No. de Serie:  ", A9n);
//        ph8.add(new Chunk(sdpv.getSerie()+"\n", A9));
//        Phrase ph5 = new Phrase("Fecha de Emisión:  ", A9n);
//        ph5.add(new Chunk(sdpv.getFechaInicio()+"\n", A9));
//        Phrase ph6 = new Phrase("Vigencia al:  ", A9n);
//        ph6.add(new Chunk(sdpv.getFechaFin()+"\n", A9));
//        Phrase ph7 = new Phrase("Monto:  ", A9n);
//        ph7.add(new Chunk("$"+sdpv.getMonto().toString()+" M.N. IVA incluido.", A9));
//        
//        par.setAlignment(Element.ALIGN_LEFT);
//        par.add(ph1);
//        par.add(ph2);
//        par.add(ph3);
//        par.add(ph4);
//        par.add(ph8);
//        par.add(ph5);
//        par.add(ph6);
//        par.add(ph7);
//        cell30 = new PdfPCell();
//        cell30.setBorder(Rectangle.NO_BORDER);
//        cell30.setBackgroundColor(new Color(0x36, 0xA3, 0x18));
//        cell30.addElement(par);
//
//        innerTable3.addCell(cell30);
//        
//        //Segunda tabla de la tercer columna (celda 2)
//        cell31 = new PdfPCell();
//        cell31.setBorder(Rectangle.NO_BORDER);
//        innerTable3.addCell(cell31);
//        
//        cell32 = new PdfPCell();
//        cell32.setBorder(Rectangle.NO_BORDER);
//        Image img2;
//		try {
//			img2 = Image.getInstance(DataHard.ADDSERV + "certificado cibanco-15.jpg");
//	        img2.setBorder(Rectangle.NO_BORDER);
//	        img2.scalePercent(40);
//	        cell32 = new PdfPCell(img2, true);
//	        cell32.setBorder(Rectangle.NO_BORDER);
//		} catch (MalformedURLException e) {
//			e.printStackTrace();
//		} catch (IOException e) {
//			e.printStackTrace();
//		}
//        innerTable3.addCell(cell32);
//        
//        cell33 = new PdfPCell(new Phrase("*Categoría del Auto Sustituto: Subcompacto, cuatro puertas, eléctrico o similar.", A10));
//        cell33.setBorder(Rectangle.NO_BORDER);
//        innerTable3.addCell(cell33);
//        
//        table.addCell(innerTable3);
        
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
 
	public void setActivaManejador(ActivaManejador activaManejador) {
		this.activaManejador = activaManejador;
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
	
}
