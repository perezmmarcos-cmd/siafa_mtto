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

import com.lowagie.text.Cell;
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
import com.lowagie.text.Table;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;

import finanmadrid.actions.SiafaAction;
import finanmadrid.beans.activacion.OperacionBean;
import finanmadrid.comun.dominio.DataHard;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes.AccesoriosFinanciados;
import finanmadrid.dominio.activacion.ActivaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.reportes.ReporteSegurosSqlFilter;
import finanmadrid.persistencia.pojo.Domicilios;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.RelDatosPerNivTelefonos;
import finanmadrid.persistencia.pojo.RelPagoProveedor;
import finanmadrid.persistencia.pojo.RelProveedorDomicilios;
import finanmadrid.persistencia.pojo.SqlReporteSeguros;
import finanmadrid.persistencia.pojo.Telefonos;
import finanmadrid.persistencia.pojo.VwProspectosDomicilio;
import finanmadrid.persistencia.pojo.VwProspectosTelefono;
import finanmadrid.persistencia.servicios.FilterService;

public class GarantiaEsteticaPDF extends SiafaAction{
	private ActivaManejador activaManejador;
	private FilterService filterService;

	private static Font A6n, A7n, A9n, A14, A10n, A12n, A14n;
	private int fallas;
	
	/**
	 * genera el formato de las letras que se presentan en el documento
	 * @param _req
	 */
	private void creaFuentes(HttpServletRequest _req) 
	{
		try {
			A6n  = FontFactory.getFont(FontFactory.HELVETICA, 6, Font.BOLD, new Color(0x00, 0x00, 0x00));
			A7n  = FontFactory.getFont(FontFactory.HELVETICA, 7, Font.BOLD, new Color(0x00, 0x00, 0x00));
			A9n  = FontFactory.getFont(FontFactory.HELVETICA, 9, Font.BOLD, new Color(0x00, 0x00, 0x00));
			A10n = FontFactory.getFont(FontFactory.HELVETICA, 10, Font.BOLD, new Color(0x00, 0x00, 0x00));
			A12n = FontFactory.getFont(FontFactory.HELVETICA, 12, Font.BOLD, new Color(0x00, 0x00, 0x00));
			A14n = FontFactory.getFont(FontFactory.HELVETICA, 14, Font.BOLD, new Color(0x00, 0x00, 0x00));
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
	private void generaRelacion(HttpServletRequest req, HttpServletResponse res)throws FinanMadridException {
		creaFuentes(req);
	    fallas=0;
	    try 
	    {
	        OperacionBean oper = activaManejador.prntOpera(Parser.mkLong(req.getParameter("idOper"))); 
	     
	        if(oper == null)
	        {
	        	res.sendRedirect("errorPage.jsp");
		        Logger.log(Logger.ERROR,"error al no hay datos en db");
		        return;
	        }
	    	Document document = new Document();
	    	ByteArrayOutputStream baos = new ByteArrayOutputStream();
	    	
	    	@SuppressWarnings("unused")
			PdfWriter writer = PdfWriter.getInstance(document, baos);
	    	
	    	document.open();
	    	document.newPage();
	    	document.add(imagenPolizaA());
	     	document.add(tablaPolizaGarantia(oper));
	     	document.add(tablaTituloSecundario());
	 	    document.add(tablaDatosAgencia(oper));
	    	document.add(espacio());
	    	document.add(tablaDatosCliente(oper));
	    	document.add(espacio());
	    	document.add(tablaDatosPromotor(oper));
	    	document.add(tablaTitulo());
			document.add(tablaPrimeraSeccion());
			
			
			document.newPage();
		    document.add(tablaSegundaSeccion());
		    document.add(tablaTituloExclusiones());
		    document.add(tablaSeccionExclusiones());
		    document.add(tablaAvisoPrivacidad());
		    document.add(tablaAvisoPrivacidadTexto());
		    document.add(tablaTerminosFirma());
		    document.add(imagenPolizaB());    	
		    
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
    
    

	public Table tablaDatosAgencia(OperacionBean oper)throws FinanMadridException{
		try{
	      Table table = new Table(3);
	      int H2widths[] = {10, 10, 10};
	      Cell cell;
	      Phrase p;
	      table.setPadding(1);
	      table.setSpacing(0);
	      table.setWidths(H2widths);
	      table.setWidth(100);
	      
	      String nombreProveedorVehiculo = "";
	      String domicilio = "";
	      String cp = "";
	      
	      if(!oper.getSol().getOperBean().getPgsProveedor().isEmpty()){
	    	for (RelPagoProveedor element : oper.getSol().getOperBean().getPgsProveedor()) {
	    		if(AccesoriosFinanciados.AUTO.getTpCal().equals(element.getId().getResidenciaMovtosCotizacion().getId().getCatOpcionesAccesorios().getIdOpcionAccesorio())){
	    			nombreProveedorVehiculo = element.getId().getCatProveedores().getNombre();
	    		
	    			RelProveedorDomicilios relProveedorDomicilios = (RelProveedorDomicilios) getSiafaManejador().findUniqueByProperties(RelProveedorDomicilios.class, "id.catProveedores.idProveedor = ? ", element.getId().getCatProveedores().getIdProveedor());
	    		if(relProveedorDomicilios != null){
	    			Domicilios domicilios = (Domicilios) getSiafaManejador().findUniqueByProperties(Domicilios.class, "idDomicilio = ? ", relProveedorDomicilios.getId().getDomicilios().getIdDomicilio());
	    			domicilio =  domicilios.getCalle()+" "+(domicilios.getNumeroExt()==null?"":domicilios.getNumeroExt())+" "+(domicilios.getNumeroInt()==null?"":domicilios.getNumeroInt())+" "+domicilios.getColDesc()+" "+domicilios.getCatEstados().getDescripcion()+" "+domicilios.getCatCiudades().getDescripcion()+""; 
	    			cp =  domicilios.getCp();
	    		}
	    		}
	    	}
	      }
	      
	      

	      p = new Phrase(8, "AGENCIA\n", A10n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(3);
	      table.addCell(cell);

	      p = new Phrase(8, "NOMBRE\n\t\t\t"+nombreProveedorVehiculo, A7n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(1);
	      table.addCell(cell);

	      p = new Phrase(8, "DIRECCIÓN\n\t\t\t"+domicilio, A7n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(1);
	      table.addCell(cell);

	      p = new Phrase(8, "C.P.\n\t\t\t"+cp, A7n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(1);
	      table.addCell(cell);
	      return table;
	      
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en tablaDatosAgencia.");
		}
	}

	
    

	@SuppressWarnings("unchecked")
	public Table tablaDatosCliente(OperacionBean oper)throws FinanMadridException{
		try{
	      Table table = new Table(5);
	      int H2widths[] = {10, 10, 10, 10, 10};
	      Cell cell;
	      Phrase p;
	      table.setPadding(1);
	      table.setSpacing(0);
	      table.setWidths(H2widths);
	      table.setWidth(100);

	      p = new Phrase(8, "CLIENTE", A10n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      
	      cell.setColspan(5);
	      table.addCell(cell);

	      if(oper.getSol().getSolFisBean()!=null){
	      
		      p = new Phrase(8, "NOMBRE\n\t\t\t"+oper.getSol().getSolFisBean().getTitularBean().getFis().getNombre(), A7n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      
		      cell.setColspan(1);
		      table.addCell(cell);
	
		      p = new Phrase(8, "APELLIDOS\n\t\t\t"+(oper.getSol().getSolFisBean().getTitularBean().getFis().getPaterno()==null?"":oper.getSol().getSolFisBean().getTitularBean().getFis().getPaterno())+" "+(oper.getSol().getSolFisBean().getTitularBean().getFis().getMaterno()==null?"":oper.getSol().getSolFisBean().getTitularBean().getFis().getMaterno()), A7n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      
		      cell.setColspan(1);
		      table.addCell(cell);
	
		      String dia = oper.getSol().getSolFisBean().getTitularBean().getFis().getFNacio().substring(0, 2);
		      String mes = oper.getSol().getSolFisBean().getTitularBean().getFis().getFNacio().substring(3, 5);
		      String anio = oper.getSol().getSolFisBean().getTitularBean().getFis().getFNacio().substring(6, 10);
		      
		      p = new Phrase(8, "DÍA\n\t\t\t"+dia, A7n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      
		      cell.setColspan(1);
		      table.addCell(cell);
	
		      p = new Phrase(8, "MES\n\t\t\t"+mes, A7n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      
		      cell.setColspan(1);
		      table.addCell(cell);
		      
		      p = new Phrase(8, "AÑO\n"+anio, A7n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      
		      cell.setColspan(1);
		      table.addCell(cell);
		}else{
			
		      p = new Phrase(8, "NOMBRE\n\t\t\t"+oper.getSol().getSolMorBean().getTitular().getMoral().getRazonSocial(), A7n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      
		      cell.setColspan(1);
		      table.addCell(cell);
	
		      p = new Phrase(8, "APELLIDOS\n\t\t\t", A7n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      
		      cell.setColspan(1);
		      table.addCell(cell);
	
		      p = new Phrase(8, "DÍA\n\t\t\t", A7n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      
		      cell.setColspan(1);
		      table.addCell(cell);
	
		      p = new Phrase(8, "MES\n\t\t\t", A7n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      
		      cell.setColspan(1);
		      table.addCell(cell);
		      
		      p = new Phrase(8, "AÑO\n\t\t\t", A7n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      
		      cell.setColspan(1);
		      table.addCell(cell);
			
		}
	      
		  VwProspectosDomicilio vwProspectosDomicilio = (VwProspectosDomicilio) getSiafaManejador().findUniqueByProperties(VwProspectosDomicilio.class, "id.prospectoOperaciones.idProsOper = ? ", oper.getProsOper().getIdProsOper());
		  Domicilios domicilios = (Domicilios) getSiafaManejador().findUniqueByProperties(Domicilios.class, "idDomicilio = ? ", vwProspectosDomicilio.getId().getDomicilios().getIdDomicilio());
		  String telefonosDato = "";
		  
		  List<VwProspectosTelefono> vwProspectosTelefonoList = (List<VwProspectosTelefono>) getSiafaManejador().findByProperties(VwProspectosTelefono.class, "id.prospectoOperaciones.idProsOper = ? ", oper.getProsOper().getIdProsOper());
		  if(!vwProspectosTelefonoList.isEmpty()){
			  for (VwProspectosTelefono element : vwProspectosTelefonoList) {
				  Telefonos telefonos = (Telefonos) getSiafaManejador().findUniqueByProperties(Telefonos.class, "idTelefono = ? ", element.getId().getTelefonos().getIdTelefono());
				  telefonosDato = telefonos.getTelefono();
			  }
		  }
		  
	
	      
	      p = new Phrase(8, "CALLE Y NÚMERO\n\t\t\t"+domicilios.getCalle()+" "+(domicilios.getNumeroExt()==null?"":domicilios.getNumeroExt())+" "+(domicilios.getNumeroInt()==null?"":domicilios.getNumeroInt()), A7n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      
	      cell.setColspan(2);
	      table.addCell(cell);
	      
	      p = new Phrase(8, "COLONIA\n\t\t\t"+domicilios.getColDesc(), A7n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      
	      cell.setColspan(1);
	      table.addCell(cell);
	      
	      p = new Phrase(8, "C.P.\n\t\t\t"+domicilios.getCp(), A7n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      
	      cell.setColspan(1);
	      table.addCell(cell);	      
	      
	      p = new Phrase(8, "TELÉFONO\n\t\t\t"+telefonosDato, A7n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      
	      cell.setColspan(1);
	      table.addCell(cell);	   
	      
	      
	      
	      p = new Phrase(8, "DELEGACIÓN\n\t\t\t"+domicilios.getCatCiudades().getDescripcion(), A7n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      
	      cell.setColspan(2);
	      table.addCell(cell);	   
	      
	      p = new Phrase(8, "CIUDAD\n\t\t\t"+domicilios.getCatCiudades().getDescripcion(), A7n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      
	      cell.setColspan(1);
	      table.addCell(cell);	   

	      if(oper.getSol().getSolFisBean()!=null){
	    	  p = new Phrase(8, "E-MAIL\n"+oper.getSol().getSolFisBean().getTitularBean().getPFis().getCorreo(), A7n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      
		      cell.setColspan(2);
		      table.addCell(cell);	   
	      }else{
	    	  p = new Phrase(8, "E-MAIL\n\t\t\t", A7n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      
		      cell.setColspan(2);
		      table.addCell(cell);	   
	      }
	      
	      
	      
	      
	      
	      p = new Phrase(8, "AÑO\n\t\t\t"+oper.getSol().getOperBean().getVehi().getAnio(), A7n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      
	      cell.setColspan(1);
	      table.addCell(cell);	  
	      
	      p = new Phrase(8, "MARCA\n\t\t\t"+oper.getSol().getOperBean().getVehi().getMarca(), A7n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      
	      cell.setColspan(1);
	      table.addCell(cell);	  
	      
	      p = new Phrase(8, "MODELO\n\t\t\t"+oper.getSol().getOperBean().getVehi().getModelo(), A7n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(1);
	      table.addCell(cell);	  
	      
	      p = new Phrase(8, "NÚMERO DE IDENTIFICADOR VEHICULAR\n\t\t\t"+(oper.getSol().getOperBean().getVehi().getVehi().getSerie()==null?"":oper.getSol().getOperBean().getVehi().getVehi().getSerie()), A7n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      table.addCell(cell);	  
	      
	      return table;
	      
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en tablaDatosAgencia.");
		}
	}

	
	
    
    
	@SuppressWarnings("unchecked")
	public Table tablaDatosPromotor(OperacionBean oper)throws FinanMadridException{
		try{
	      Table table = new Table(3);
	      int H2widths[] = {10, 10, 10};
	      Cell cell;
	      Phrase p;
	      table.setPadding(1);
	      table.setSpacing(0);
	      table.setWidths(H2widths);
	      table.setWidth(100);
	      
	      p = new Phrase(8, "PROMOTOR\n", A10n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(3);
	      table.addCell(cell);
	      
		  String nombreAsesor = "";	
		  String apellidosASesor ="";
		  Long   idDatosPerNivel = 0L;
		  String telefonos = "";
		  
	      Operaciones peraciones = (Operaciones) getSiafaManejador().findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ? ", new Long(oper.getOper().getIdProsOper()));
		  ReporteSegurosSqlFilter filter = new ReporteSegurosSqlFilter(peraciones.getIdOper());
		  List <SqlReporteSeguros> lista= (List <SqlReporteSeguros>) filterService.findBySqlFilter(filter);
		  
		  
		  for (SqlReporteSeguros element : lista) {
			  nombreAsesor = element.getNombreCliente();
			  apellidosASesor = element.getAsesor()+" "+element.getAseguradora();
			  idDatosPerNivel = new Long(element.getSolicitud());	  
		  }
		  
		List<RelDatosPerNivTelefonos> relDatosPerNivTelefonos = (List<RelDatosPerNivTelefonos>) getSiafaManejador().findByProperties(RelDatosPerNivTelefonos.class, "id.datosPerNiveles.idDatosPerNivel = ? ", idDatosPerNivel);
		if(!relDatosPerNivTelefonos.isEmpty()){
			for (RelDatosPerNivTelefonos element : relDatosPerNivTelefonos) {
				telefonos += element.getId().getTelefonos().getLada()+" "+element.getId().getTelefonos().getTelefono()+"   ";
			}
		}
		
		
		
	      
	      p = new Phrase(8, "NOMBRE\n\t\t\t"+(nombreAsesor==null?"":nombreAsesor), A7n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(1);
	      table.addCell(cell);

	      p = new Phrase(8, "APELLIDOS\n\t\t\t"+(apellidosASesor==null?"":apellidosASesor), A7n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(1);
	      table.addCell(cell);

	      p = new Phrase(8, "TELÉFONO\n\t\t\t"+(telefonos==null?"":telefonos), A7n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(1);
	      table.addCell(cell);

	      
	      return table;
	      
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en tablaDatosPromotor.");
		}
	}
	
	
	private Paragraph imagenPolizaA(){
		
		Paragraph para = new Paragraph();
		para.add("");
		try{
		para.setAlignment(Element.ALIGN_CENTER);
    	Image jpg;
    	Chunk ch;
    	jpg = Image.getInstance(DataHard.ADDSERV + "garantiaEstetica.gif");
    	jpg.scalePercent(49);
    	ch = new Chunk(jpg, 0, -80);
    	para.add(ch);

		} catch (Exception e) {
	    	Logger.log(Logger.ERROR, "Excepcion que esta ocurriendo por la imagen ()");
	    }
		return para;
	}
    
	
	private Paragraph imagenPolizaB(){
		
		Paragraph para = new Paragraph();
		para.add("");
		try{
		para.setAlignment(Element.ALIGN_CENTER);
    	Image jpg;
    	Chunk ch;
    	jpg = Image.getInstance(DataHard.ADDSERV + "garantiaEstetica2.gif");
    	jpg.scalePercent(49);
    	ch = new Chunk(jpg, 0, -100);
    	para.add(ch);

		} catch (Exception e) {
	    	Logger.log(Logger.ERROR, "Excepcion que esta ocurriendo por la imagen ()");
	    }
		return para;
	}
	
	
	
	public Paragraph espacio()throws FinanMadridException{	
		try 
		{
			Paragraph para = new Paragraph();
			para.add(new Phrase(""));
			Paragraph pp = new Paragraph(new Phrase(""));
			para.setAlignment(Element.ALIGN_RIGHT);
			para.add(pp);
			return para;
		} catch (Exception e) {
			log.error("espacio" + e.getMessage());	
			return null;
		}	
	}
	
	
	
	public Table tablaTitulo()throws FinanMadridException{
		try{
	      Table table = new Table(2);
	      int H2widths[] = {10, 10};
	      Cell cell;
	      Phrase p;
	      table.setPadding(1);
	      table.setSpacing(0);
	      table.setWidths(H2widths);
	      table.setWidth(100);
	      table.setBorder(0);

	      p = new Phrase(8, "\t\t\t\tPROGRAMA VEHÍCULO NUEVO." +
	      		"\n", A12n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(1);
	      cell.setBorder(0);
	      table.addCell(cell);

	      
	      p = new Phrase(8, "2 AÑOS DE GARANTÍA." +
	      		"\n", A12n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	      cell.setColspan(1);
	      cell.setBorder(0);
	      table.addCell(cell);

	      return table;
	      
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en tablaTitulo.");
		}
	}
	
	
	
	public Table tablaPrimeraSeccion()throws FinanMadridException{
		try{
	      Table table = new Table(2);
	      int H2widths[] = {10, 10};
	      Cell cell;
	      Phrase p;
	      table.setPadding(1);
	      table.setSpacing(10);
	      table.setWidths(H2widths);
	      table.setBorder(0);
	      table.setWidth(100);

	      p = new Phrase(8, "Protección de Pintura.\n\n" +
	      		"Uberwürx te garantiza el acabado de la pintura tratada con nuestro sellador de pintura, en caso de que la pintura tratada sufra daños por el medio ambiente, manchas de agua, pérdida de brillo, contaminación por polvo industrial, oxidación en la superficie, lluvia ácida, goma de árbol, insectos, excremento de pájaros, el área afectada será reparada sin costo como parte de la garantía contratada.\n\n" +
	      		"Nos reservamos el derecho de reparar, limpiar o reacondicionar el área afectada antes de repintarla. \n\n" +
	      		"La responsabilidad del administrador de la garantía cubrirá en su totalidad cualquier obligación derivada de la misma." +
	      		"\n\n", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
	      cell.setColspan(1);
	      table.addCell(cell);

	      
	      p = new Phrase(8, "Protección de Vestiduras e Interiores.\n\n" +
	      		"Protección contra manchas permanentes en todo el interior del vehículo, tela/piel, incluyendo las alfombras y tapetes así como los paneles laterales, en caso de que se llegue a manchar cualquier parte tratada debido al uso normal por comida, bebida o manchas base aceite, la parte tratada se reparará sin costo.\n\n" +
	      		"Nos reservamos el derecho de reparar, limpiar o reacondicionar el área afectada antes de cambiarla. \n\n" +
	      		"La responsabilidad del administrador de la garantía cubrirá en su totalidad cualquier obligación derivada de la misma." +
	      		"\n", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
	      cell.setColspan(1);
	      table.addCell(cell);

	      p = new Phrase(8, "Golpes Menores (RSP).\n\n" +
	      		"En los casos, sin importar el número de eventos, que se requiera reparar bajo el método (RSP) reparación sin pintura, debido a golpes leves, como portazos, recargones o grava/piedras sueltas en el camino, Uberwürx reparará sin costo dichos daños, el tiempo de reparación será determinado según la cantidad golpes/abolladuras, previo un análisis de nuestros ajustadores especialistas.\n\n" +
	      		"Nos reservamos el derecho de reparar, limpiar o reacondicionar el área afectada antes de cambiarla. " +
	      		"\n\nLa responsabilidad del administrador de la garantía cubrirá en su totalidad cualquier obligación derivada de la misma." +
	      		"\n\n", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
	      cell.setColspan(1);
	      table.addCell(cell);

	      p = new Phrase(8, "Protección de Faros.\n\n" +
	      		"En todos los casos en lo que los faros tengan rayones leves, superficiales, se amarillen por los rayos UV o que por tiempo, dentro de los dos años de la garantía, se opaquen o no permitan el paso de la luz adecuadamente para un manejo seguro, debido a las inclemencias del tiempo, Uberwürx procederá a limpiar y reparar el faro/s afectado/s sin costo para el cliente. " +
	      		"\n\nNos reservamos el derecho de reparar, limpiar o reacondicionar el área afectada antes de cambiarla. La responsabilidad del administrador de la garantía cubrirá en su totalidad cualquier obligación derivada de la misma." +
	      		"\n\n", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
	      cell.setColspan(1);
	      table.addCell(cell);
	      return table;
	      
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en tablaPrimeraSeccion.");
		}
	}
	
	
	public Table tablaSegundaSeccion()throws FinanMadridException{
		try{
	      Table table = new Table(2);
	      int H2widths[] = {10, 10};
	      Cell cell;
	      Phrase p;
	      table.setPadding(1);
	      table.setSpacing(10);
	      table.setWidths(H2widths);
	      table.setBorder(0);
	      table.setWidth(100);

	      p = new Phrase(8, "Cobertura por Uso de Cerrajero.\n\n" +
	      		"En el caso de que se te queden las llaves en el interior del vehículo y tengas que llamar a un cerrajero, Uberwürx te reembolsa hasta por cuatro veces en el término de la garantía la devolución del importe pagado al mismo. " +
	      		"\n\nUberwürx no se hace responsable por ningún daño ocasionado por el cerrajero. La responsabilidad del administrador de la garantía cubrirá en su totalidad cualquier obligación derivada de la misma." +
	      		"\n", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
	      cell.setColspan(1);
	      table.addCell(cell);

	      
	      p = new Phrase(8, "Claridad Visual.\n\n" +
	      		"La protección del parabrisas consiste en crear una capa invisible que se adhiere químicamente a la superficie del vidrio, fusionándose a nivel molecular. Crea una capa protectora hidrofóbica que sella todos los microporos y rayones superficiales generando repelencia al agua, mugre, insectos, goma de árbol y muchos otros elementos contaminantes a los que estamos expuestos en la vida cotidiana. El proceso de adherencia se logra gracias a lo último en nanotecnología para fortalecer y mejorar las cualidades de los cristales fusionándose al cristal a nivel molecular creando una unión covalente que actúa como un escudo protector. " +
	      		"\n\nLe reembolsamos el costo prepagado a la aseguradora por el deducible generado en el caso de que se rompa el mismo." +
	      		"\n\n", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
	      cell.setColspan(1);
	      table.addCell(cell);
	      
	      return table;
	      
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en tablaPrimeraSeccion.");
		}
	}
	
	
	
	
	public Table tablaSeccionExclusiones()throws FinanMadridException{
		try{
	      Table table = new Table(3);
	      int H2widths[] = {30, 30, 30};
	      Cell cell;
	      Phrase p;
	      table.setPadding(1);
	      table.setSpacing(10);
	      table.setWidths(H2widths);
	      table.setWidth(100);
	      table.setBorder(0);

	      p = new Phrase(8, 
	    		      "DEFINICIÓN:" +
	      		  	  "Vehículo nuevo, es todo aquel vehículo que no ha sido facturado previo a la compra del programa de garantía Uberwürx, califican todos los vehículos demo que  no presenten la necesidad de una reparación previa a su venta. " +
	      		  "\n\nLIMITACIONES: " +
	      		  "Esta garantía no aplica para daños preexistentes a la compra del programa de garantías Uberwürx o a todas aquellas superficies que no se puedan sellar con lo productos Uberwürx tales como los acabados mate o sin brillo, cinturones de seguridad, volantes y tapetes. Daños ocasionados por actos de vandalismo, desastres naturales (p.e. granizadas, inundaciones etc.), abuso en la reclamación, fuego, chicle, blanqueadores, ácidos o agentes corrosivos, pintura defectuosa, descarapelado de pintura, cuarteaduras en la capa clara, cualquier daño ocasionado por negligencia o abuso, el daño por desgaste por el uso en los asientos, modificaciones a la pintura, vestidura o piel, mal uso o desuso, cualquier defecto imputable al fabricante, (esta garantía siempre será precedida por la garantía de fabricante). Los daños ocasionados por la aplicación de distintos pulimentos para pintura u otros productos parafínicos, los vidrios, metales, fascias o partes plásticas así como los rines no están garantizados. Daños ocasionados por accidentes, alteraciones, cualquier daño preexistente no será garantizado. El total de responsabilidad de esta garantía es y no será superior a $20,000.00 M.N. (veinte mil pesos 00/100 mn)." +
	      		"", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
	      cell.setColspan(1);
	      cell.setBorder(0);
	      table.addCell(cell);

	      
	      p = new Phrase(8, "RENOVACIÓN DE GARANTÍA:" +
	      		"La garantía Uberwürx es renovable en múltiplos de dos años por la vida del vehículo, a partir del vencimiento de esta garantía y bajo la aprobación de CSI, Cornerstone Servicios Integrales, S.A. de C. V.,  el contratante debe solicitar la renovación en la agencia donde compró su garantía, marcada al frente, para que se le reapliquen los sistemas de protección mencionados en el anverso. Dicha renovación se tiene que solicitar dentro de los últimos treinta días de vigencia de la misma y seguir el protocolo de renovación, así como, pagar el precio vigente al día de la recontratación. " +
	      		"\n\nOBLIGACIONES DE LA GARANTÍA: Servicios Integrales se reserva a discreción el determinar e implementar las reparaciones necesarias. CSI será obligado a reparar únicamente las partes dañadas al menor costo posible siempre y cuando éstas cumplan los estándares de calidad de la industria. CSI solo cubrirá la garantía de la parte dañada. " +
	      		"\n\nMANTENIMIENTO AL VEHÍCULO: El vehículo deberá ser lavado, así como, aspirados los asientos y alfombras regularmente, el mantenimiento es una parte importante para mantener en buen estado su vehículo y para que la garantía entre en vigor. CSI no es responsable por el mantenimiento general, limpieza y manutención de las unidades garantizadas." +
	      		"\n\n", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
	      cell.setColspan(1);
	      cell.setBorder(0);
	      table.addCell(cell);
	      
	      
	      p = new Phrase(8, "RECLAMACIONES: " +
		      		"Se tiene que contactar a CSI en los siguientes teléfonos para proceder a valorizar la reclamación y autorizarla antes de empezar cualquier reparación incluida en esta garantía, se debe presentar la certificado/póliza en original."+
					"\n\nTRANSFERENCIA DE GARANTIA: Esta garantía sólo se podrá transferir al segundo comprador del vehículo y bajo las siguientes condiciones:"+
					"\nMandar a CSI una copia fotostática del certificado/póliza original, así como toda la información del segundo dueño, nombre, domicilio, etc."+
					"Pagar la cantidad de $500.00 a CSI con "+
					
					"\n\nEsta garantía pierde validez en el caso de que el segundo comprador no lo solicite dentro de los 30 días siguientes a la compra del vehículo."+
					"\nPara calificar para la transferencia de la garantía se debe inspeccionar la unidad y esta estar libre de daños y que las obligaciones del dueño original hayan sido llevadas a cabo."+
		      		"\n", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
		      cell.setColspan(1);
		      cell.setBorder(0);
		      table.addCell(cell);
		      
	      return table;
	      
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en tablaSeccionExclusiones.");
		}
	}
	
	
	public Table tablaAvisoPrivacidadTexto()throws FinanMadridException{
		try{
	      Table table = new Table(3);
	      int H2widths[] = {30, 30, 30};
	      Cell cell;
	      Phrase p;
	      table.setPadding(1);
	      table.setSpacing(10);
	      table.setWidths(H2widths);
	      table.setWidth(100);
	      table.setBorder(0);

	      p = new Phrase(8, "" +
	      		"\n“Uberwürx, con domicilio en Prolongación Paseo de la Reforma 115-806, Col. Paseo de las Lomas, Delegación Álvaro Obregón, C.P. 01330, CDMX, es el responsable del uso y protección de sus datos personales, y al respecto le informamos lo siguiente:"+ 
	      		"\nLos datos personales que recabamos de usted, los utilizaremos para las siguientes finalidades que son necesarias para el servicio que solicita:"+
	      		"\n•	Ponernos en contacto con usted a fin de coordinar el servicio deseado."+
	      		"" +
	      		"\n"
	      		, A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
	      cell.setColspan(1);
	      cell.setBorder(0);
	      table.addCell(cell);

	      
	      p = new Phrase(8, "" +
	      		"\n•	Comunicarle cualquier tema relacionado a su póliza."+
				"\nDe manera adicional, utilizaremos su información personal para las siguientes finalidades que no son necesarias para el servicio solicitado, pero que nos permiten y facilitan brindarle una mejor atención: "+
				"\n•	Mandarle información actualizada, noticias y avisos diversos."+
				"\n•	Ofrecerle promociones."+
				"\n•	Enviar solicitud de renovación."+

	      		"\n", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
	      cell.setColspan(1);
	      cell.setBorder(0);
	      table.addCell(cell);
	      
	      
	      p = new Phrase(8, "" +
		      		"\nEn caso de que no desee que sus datos personales sean tratados para estos fines adicionales, desde este momento usted puede comunicar lo anterior al correo contacto@uberwurx.com.mx"+
					"\nPara mayor información acerca del tratamiento y de los derechos que puede hacer valer, usted puede acceder al aviso de privacidad integral a través de"+ 
					"www.uberwurx.com.mx”"+
		      		"\n", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
		      cell.setColspan(1);
		      cell.setBorder(0);
		      table.addCell(cell);
		      
	      return table;
	      
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en tablaAvisoPrivacidadTexto.");
		}
	}
	
	
	
	public Table tablaTituloExclusiones()throws FinanMadridException{
		try{
	      Table table = new Table(1);
	      int H2widths[] = {10};
	      Cell cell;
	      Phrase p;
	      table.setPadding(1);
	      table.setSpacing(0);
	      table.setWidths(H2widths);
	      table.setWidth(100);
	      table.setBorder(0);

	      p = new Phrase(8, "\t\t\t\tExclusiones" +
	      		"", A12n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(1);
	      cell.setBorder(0);
	      table.addCell(cell);

	      return table;
	      
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en tablaTitulo.");
		}
	}
	
	
	public Table tablaAvisoPrivacidad()throws FinanMadridException{
		try{
	      Table table = new Table(1);
	      int H2widths[] = {10};
	      Cell cell;
	      Phrase p;
	      table.setPadding(1);
	      table.setSpacing(0);
	      table.setWidths(H2widths);
	      table.setWidth(100);
	      table.setBorder(0);

	      p = new Phrase(8, "\t\t\t\tAviso de privacidad" +
	      		"\n", A12n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(1);
	      cell.setBorder(0);
	      table.addCell(cell);

	      return table;
	      
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en tablaTitulo.");
		}
	}
	
	public Table tablaTerminosFirma()throws FinanMadridException{
		try{
	      Table table = new Table(1);
	      int H2widths[] = {10};
	      Cell cell;
	      Phrase p;
	      table.setPadding(1);
	      table.setSpacing(0);
	      table.setWidths(H2widths);
	      table.setWidth(100);
	      table.setBorder(0);

	      p = new Phrase(8, "He leído los términos de éste certificado/póliza y cada garantía limitada que he seleccionado; estoy conforme\n" +
	      		"\n", A7n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      cell.setColspan(1);
	      cell.setBorder(0);
	      table.addCell(cell);

	      
	      p = new Phrase(8, "" +
	      		"" +
	      		"___________________\n\n" +
	      		   "FIRMA Y FECHA" +
		      		"\n", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      cell.setColspan(1);
		      cell.setBorder(0);
		      table.addCell(cell);
	      
	      return table;
	      
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en tablaTitulo.");
		}
	}
	
	
	
	public Table tablaPolizaGarantia(OperacionBean bean)throws FinanMadridException{
		try{
	      Table table = new Table(2);
	      int H2widths[] = {10,10};
	      Cell cell;
	      Phrase p;
	      table.setPadding(1);
	      table.setSpacing(0);
	      table.setWidths(H2widths);
	      table.setWidth(100);
	      table.setBorder(0);

	      p = new Phrase(8, "PÓLIZA DE GARANTÍA" +
	      		"\n", A12n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	      cell.setColspan(2);
	      cell.setBorder(0);
	      table.addCell(cell);

	      p = new Phrase(8, "CSI:   " +bean.getOperDB().getNumeroContrato()
	    		  +
		      		"\n", A10n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
		      cell.setColspan(2);
		      cell.setBorder(0);
		      table.addCell(cell);
		      
	      return table;
	      
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en tablaPolizaGarantia.");
		}
	}
	
	
	
	
	public Table tablaTituloSecundario()throws FinanMadridException{
		try{
	      Table table = new Table(1);
	      int H2widths[] = {10};
	      Cell cell;
	      Phrase p;
	      table.setPadding(1);
	      table.setSpacing(10);
	      table.setWidths(H2widths);
	      table.setWidth(100);
	      table.setBorder(0);

	      p = new Phrase(8, "CSI Cornerstone Servicios Integrales, S.A. de C.V."
	      		, A10n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	      cell.setColspan(1);
	      cell.setBorder(0);
	      table.addCell(cell);
		      
	      return table;
	      
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en tablaPrimeraSeccion.");
		}
	}
	
	
	public void setActivaManejador(ActivaManejador activaManejador) {
		this.activaManejador = activaManejador;
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
	
}
