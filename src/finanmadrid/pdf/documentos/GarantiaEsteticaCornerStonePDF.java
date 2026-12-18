package finanmadrid.pdf.documentos;

import java.awt.Color;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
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
import finanmadrid.persistencia.pojo.Vehiculos;
import finanmadrid.persistencia.pojo.VwProsAccesoriosFinanciados;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;
import finanmadrid.persistencia.pojo.VwProspectosDomicilio;
import finanmadrid.persistencia.pojo.VwProspectosTelefono;
import finanmadrid.persistencia.servicios.FilterService;
import hildebrando.framework.logging.Logger;

public class GarantiaEsteticaCornerStonePDF extends SiafaAction{
	private ActivaManejador activaManejador;
	private FilterService filterService;

	private static Font A4, A4n, A5, A5nn, A5n, A6, A8, A8n, A8u, A9, A10, A6n, A7n, A9n, A14, A10n, A12n, A14n;
	private int fallas;
	
	/**
	 * genera el formato de las letras que se presentan en el documento
	 * @param _req
	 */
	private void creaFuentes(HttpServletRequest _req) {
		try {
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
	public ActionForward init(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		try {
			request.getContextPath();
			generaRelacion(request, response);
			return null;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en init");		}
		
	}
	
	/**
	 * funciona como el caller de las diferentes partes que conforman el documento
	 * @param req
	 * @param res
	 */
	private void generaRelacion(HttpServletRequest req, HttpServletResponse res)throws FinanMadridException {
		creaFuentes(req);
	    fallas=0;
	    try  {
		    OperacionBean oper = activaManejador.prntOpera(Parser.mkLong(req.getParameter("idOper"))); 
	    	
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

	    	document.add(generadorTexto1(operaciones.getProspectoOperaciones().getIdProsOper(), operaciones.getNumeroContrato()));
	    	document.add(espacio());
	    	
		      VwProsAccesoriosFinanciados vwProsAccesoriosFinanciados = (VwProsAccesoriosFinanciados) getSiafaManejador().findUniqueByProperties(VwProsAccesoriosFinanciados.class, "idProsOper = ? ", Parser.mkLong(oper.getOper().getIdProsOper()));
	    	
	    	  Paragraph ct= new Paragraph("",A10n);
	    	  Phrase pr;
	          pr = new Phrase(10, "POLIZA DE GARANTIA: "+operaciones.getNumeroContrato()+"\n", A10n);
			  ct.setAlignment(Element.ALIGN_RIGHT);
		      pr.add(new Phrase(10, ""+Parser.toMoneda(vwProsAccesoriosFinanciados.getGarantiaEstetica())+" Incluye IVA", A10n));	
	      	  ct.add(pr);
	      	  document.add(ct);
	      	  
	    	document.add(espacio());
	    	document.add(tablaDatosCliente(oper));
	    	document.add(espacio());
	    	document.add(tablaDatosAgencia(oper));
	    	document.add(espacio());
	    	document.add(tablaDatosPromotor(oper));
	    	document.add(espacio());
	    	document.add(tablaProgramaVehiculo(oper));
	    	document.add(espacio());
	    	document.add(generadorTexto2(operaciones.getProspectoOperaciones().getIdProsOper(), operaciones.getNumeroContrato()));
	    	document.add(espacio());
	    	document.add(generadorTexto3a(operaciones.getProspectoOperaciones().getIdProsOper(), operaciones.getNumeroContrato()));
	    	document.add(generadorTexto3b(operaciones.getProspectoOperaciones().getIdProsOper(), operaciones.getNumeroContrato()));
	    	document.add(espacio());
	    	document.add(generadorTexto4(operaciones.getProspectoOperaciones().getIdProsOper(), operaciones.getNumeroContrato()));
	    	document.add(espacio());
	    	document.add(generadorTexto5(operaciones.getProspectoOperaciones().getIdProsOper(), operaciones.getNumeroContrato()));
	    
	        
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
	 * 
	 * @param idProsOPer
	 * @param numeroContrato
	 * @return
	 * @throws FinanMadridException
	 */
	private Paragraph generadorTexto1(Long idProsOPer,String numeroContrato)throws FinanMadridException{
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
	 * 
	 * @param idProsOPer
	 * @param numeroContrato
	 * @return
	 * @throws FinanMadridException
	 */
	private Paragraph generadorTexto2(Long idProsOPer,String numeroContrato)throws FinanMadridException{
		try {
	    
		Paragraph para = new Paragraph(10);
        PdfPTable tablep = createTable2(idProsOPer,numeroContrato);
        para.add(tablep);
       
		return para;
		
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("msg.error.arg","en generadorTexto beneficia PDF");
		}
	}
	
	/**
	 * 
	 * @param idProsOPer
	 * @param numeroContrato
	 * @return
	 * @throws FinanMadridException
	 */
	private Paragraph generadorTexto3a(Long idProsOPer,String numeroContrato)throws FinanMadridException{
		try {
	    
		Paragraph para = new Paragraph(10);
        PdfPTable tablep = createTable3a(idProsOPer,numeroContrato);
        para.add(tablep);
       
		return para;
		
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("msg.error.arg","en generadorTexto beneficia PDF");
		}
	}
	
	/**
	 * 
	 * @param idProsOPer
	 * @param numeroContrato
	 * @return
	 * @throws FinanMadridException
	 */
	private Paragraph generadorTexto3b(Long idProsOPer,String numeroContrato)throws FinanMadridException{
		try {
	    
		Paragraph para = new Paragraph(10);
        PdfPTable tablep = createTable3b(idProsOPer,numeroContrato);
        para.add(tablep);
       
		return para;
		
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("msg.error.arg","en generadorTexto beneficia PDF");
		}
	}
	
	/**
	 * 
	 * @param idProsOPer
	 * @param numeroContrato
	 * @return
	 * @throws FinanMadridException
	 */
	private Paragraph generadorTexto4(Long idProsOPer,String numeroContrato)throws FinanMadridException{
		try {
	    
		Paragraph para = new Paragraph(10);
        PdfPTable tablep = createTable4(idProsOPer,numeroContrato);
        para.add(tablep);
       
		return para;
		
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("msg.error.arg","en generadorTexto beneficia PDF");
		}
	}
	
	/**
	 * 
	 * @param idProsOPer
	 * @param numeroContrato
	 * @return
	 * @throws FinanMadridException
	 */
	private Paragraph generadorTexto5(Long idProsOPer,String numeroContrato)throws FinanMadridException{
		try {
	    
		Paragraph para = new Paragraph(10);
        PdfPTable tablep = createTable5(idProsOPer,numeroContrato);
        para.add(tablep);
       
		return para;
		
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("msg.error.arg","en generadorTexto beneficia PDF");
		}
	}
	
	/**
	 * 
	 * @param oper
	 * @return
	 * @throws FinanMadridException
	 */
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
	
	/**
	 * 
	 * @param oper
	 * @return
	 * @throws FinanMadridException
	 */
	public Table tablaProgramaVehiculo(OperacionBean oper)throws FinanMadridException{
		try{
	      Table table = new Table(3);
	      int H2widths[] = {10, 10, 10};
	      Cell cell;
	      Phrase p;
	      table.setPadding(1);
	      table.setSpacing(0);
	      table.setWidths(H2widths);
	      table.setWidth(100);
	      
	      p = new Phrase(8, "PROGRAMA VEHICULO\n", A10n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(1);
	      table.addCell(cell);

	      p = new Phrase(8, "INTERIORES", A7n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(1);
	      table.addCell(cell);

	      p = new Phrase(8, "", A7n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(1);
	      table.addCell(cell);

	      VwProsVehiculoCotizacion vwProsVehiculoCotizacion = (VwProsVehiculoCotizacion) getSiafaManejador().findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", oper.getProsOper().getIdProsOper());
		  Vehiculos vehiculos = (Vehiculos) getSiafaManejador().findUniqueByProperties(Vehiculos.class, "idVehiculo = ? ", vwProsVehiculoCotizacion.getVehiculos().getIdVehiculo());
		
		  if("N".equals(vehiculos.getUsado())) {
		      p = new Phrase(8, "NUEVO [X] SEMINUEVO [ ]", A7n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(1);
		      table.addCell(cell);
		      
		  }else if("S".equals(vehiculos.getUsado())) {
		      p = new Phrase(8, "NUEVO [ ] SEMINUEVO [X] ", A7n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(1);
		      table.addCell(cell);	
		      
		  }
	      
	      p = new Phrase(8, "TELA [ ]  PIEL [ ]  ", A7n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(1);
	      table.addCell(cell);
	      
	      p = new Phrase(8, "VIGENCIA: 3 AÑOS ", A7n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(1);
	      table.addCell(cell);
	      
	      return table;
	      
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en tablaProgramaVehiculo.");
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
		  
		  
		  String telefonosNormal = "";
		  String telefonosCelular = "";
		  
		  List<VwProspectosTelefono> vwProspectosTelefonoList = (List<VwProspectosTelefono>) getSiafaManejador().findByProperties(VwProspectosTelefono.class, "id.prospectoOperaciones.idProsOper = ? ", oper.getProsOper().getIdProsOper());
		  if(!vwProspectosTelefonoList.isEmpty()){
			  for (VwProspectosTelefono element : vwProspectosTelefonoList) {
				  Telefonos telefonos = (Telefonos) getSiafaManejador().findUniqueByProperties(Telefonos.class, "idTelefono = ? and catTipoTelefonos.cveTipoTelefono = 1 ", element.getId().getTelefonos().getIdTelefono());
				  if(telefonos != null) {
					  if(telefonos.getTelefono() != null) {
						  telefonosNormal = telefonos.getLada()+" "+telefonos.getTelefono();
					  }					  
				  }
			  }
		  }
		  
		  if(!vwProspectosTelefonoList.isEmpty()){
			  for (VwProspectosTelefono element : vwProspectosTelefonoList) {
				  Telefonos telefonos = (Telefonos) getSiafaManejador().findUniqueByProperties(Telefonos.class, "idTelefono = ? and catTipoTelefonos.cveTipoTelefono = 3 ", element.getId().getTelefonos().getIdTelefono());
				  if(telefonos != null) {
					  if(telefonos.getTelefono() != null) {
						  telefonosCelular = telefonos.getLada()+" "+telefonos.getTelefono();
					  }					  
				  }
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
	      
	      p = new Phrase(8, "CELULAR / TELÉFONO\n\t\t\t"+telefonosCelular+" , "+telefonosNormal ,  A7n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      
	      cell.setColspan(1);
	      table.addCell(cell);	   
	      
	      
	      
	      p = new Phrase(8, "ESTADO\n\t\t\t"+domicilios.getCatEstados().getDescripcion(), A7n);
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
			throw new FinanMadridException(e, "error.general", "Error en tablaDatosCliente.");
		}
	}
	
	/**
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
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
	
	/**
	 * 
	 * @param oper
	 * @return
	 * @throws FinanMadridException
	 */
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
	      
	      String ciudad = "";
	      String estado = "";
	      
	      if(!oper.getSol().getOperBean().getPgsProveedor().isEmpty()){
	    	for (RelPagoProveedor element : oper.getSol().getOperBean().getPgsProveedor()) {
	    		if(AccesoriosFinanciados.AUTO.getTpCal().equals(element.getId().getResidenciaMovtosCotizacion().getId().getCatOpcionesAccesorios().getIdOpcionAccesorio())){
	    			nombreProveedorVehiculo = element.getId().getCatProveedores().getNombre();
	    		
	    			RelProveedorDomicilios relProveedorDomicilios = (RelProveedorDomicilios) getSiafaManejador().findUniqueByProperties(RelProveedorDomicilios.class, "id.catProveedores.idProveedor = ? ", element.getId().getCatProveedores().getIdProveedor());
	    		if(relProveedorDomicilios != null){
	    			Domicilios domicilios = (Domicilios) getSiafaManejador().findUniqueByProperties(Domicilios.class, "idDomicilio = ? ", relProveedorDomicilios.getId().getDomicilios().getIdDomicilio());
	    			//domicilio =  domicilios.getCalle()+" "+(domicilios.getNumeroExt()==null?"":domicilios.getNumeroExt())+" "+(domicilios.getNumeroInt()==null?"":domicilios.getNumeroInt())+" "+domicilios.getColDesc()+" "+domicilios.getCatEstados().getDescripcion()+" "+domicilios.getCatCiudades().getDescripcion()+""; 
	    			//cp =  domicilios.getCp();
	    			
	    			 ciudad = domicilios.getCatCiudades().getDescripcion();
	    		     estado = domicilios.getCatEstados().getDescripcion();

	    			
	    		}
	    		}
	    	}
	      }
	      
	      
	      p = new Phrase(8, "AGENCIA\n", A10n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(3);
	      table.addCell(cell);

	      p = new Phrase(8, "NOMBRE , MARCA DE LA AGENCIA\n\t\t\t"+nombreProveedorVehiculo, A7n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(1);
	      table.addCell(cell);

	      p = new Phrase(8, "CIUDAD\n\t\t\t"+ciudad, A7n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(1);
	      table.addCell(cell);

	      p = new Phrase(8, "ESTADO\n\t\t\t"+estado, A7n);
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
	
	
	/**
	 * 
	 * @param path
	 * @return
	 * @throws DocumentException
	 * @throws IOException
	 */
    public static PdfPCell createImageCell(String path) throws DocumentException, IOException {
        Image img = Image.getInstance(path);
        img.setBorder(Rectangle.NO_BORDER);
        img.scalePercent(60);
        PdfPCell cell = new PdfPCell(img, true);
        cell.setBorder(Rectangle.NO_BORDER);
        return cell;
    } 	
    
    /**
     * 
     * @param idProsOper
     * @param numeroContrato
     * @return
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
        
        table.addCell(createImageCell(DataHard.ADDSERV + "cornerStone_1.jpg"));
        //Primer tabla de la primer columna (celda 1)
        PdfPTable innerTable1 = new PdfPTable(1);
        innerTable1.setWidthPercentage(100);
        
        //Segunda tabla de la primer columna (celda 2)
        cell11 = new PdfPCell();
        cell11.setBorder(Rectangle.NO_BORDER);
        innerTable1.addCell(cell11);
        
        return table;
    }
    
    /**
     * 
     * @param idProsOper
     * @param numeroContrato
     * @return
     * @throws DocumentException
     * @throws FinanMadridException
     * @throws IOException
     */
    public PdfPTable createTable2(Long idProsOper, String numeroContrato) throws DocumentException, FinanMadridException, IOException {

        PdfPTable table = new PdfPTable(1);
        table.setWidthPercentage(100);
        table.setWidths(new int[]{100});
        table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);

        PdfPCell cell11;
        
        table.addCell(createImageCell(DataHard.ADDSERV + "cornerStone_2.jpg"));
        //Primer tabla de la primer columna (celda 1)
        PdfPTable innerTable1 = new PdfPTable(1);
        innerTable1.setWidthPercentage(100);
        
        //Segunda tabla de la primer columna (celda 2)
        cell11 = new PdfPCell();
        cell11.setBorder(Rectangle.NO_BORDER);
        innerTable1.addCell(cell11);
        
        return table;
    }
    
    /**
     * 
     * @param idProsOper
     * @param numeroContrato
     * @return
     * @throws DocumentException
     * @throws FinanMadridException
     * @throws IOException
     */
    public PdfPTable createTable3a(Long idProsOper, String numeroContrato) throws DocumentException, FinanMadridException, IOException {

        PdfPTable table = new PdfPTable(1);
        table.setWidthPercentage(100);
        table.setWidths(new int[]{100});
        table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);

        PdfPCell cell11;
        
        table.addCell(createImageCell(DataHard.ADDSERV + "cornerStone_3_A.jpg"));
        //Primer tabla de la primer columna (celda 1)
        PdfPTable innerTable1 = new PdfPTable(1);
        innerTable1.setWidthPercentage(100);
        
        //Segunda tabla de la primer columna (celda 2)
        cell11 = new PdfPCell();
        cell11.setBorder(Rectangle.NO_BORDER);
        innerTable1.addCell(cell11);
        
        return table;
    }
    
    /**
     * 
     * @param idProsOper
     * @param numeroContrato
     * @return
     * @throws DocumentException
     * @throws FinanMadridException
     * @throws IOException
     */
    public PdfPTable createTable3b(Long idProsOper, String numeroContrato) throws DocumentException, FinanMadridException, IOException {

        PdfPTable table = new PdfPTable(1);
        table.setWidthPercentage(100);
        table.setWidths(new int[]{100});
        table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);

        PdfPCell cell11;
        
        table.addCell(createImageCell(DataHard.ADDSERV + "cornerStone_3_B.jpg"));
        //Primer tabla de la primer columna (celda 1)
        PdfPTable innerTable1 = new PdfPTable(1);
        innerTable1.setWidthPercentage(100);
        
        //Segunda tabla de la primer columna (celda 2)
        cell11 = new PdfPCell();
        cell11.setBorder(Rectangle.NO_BORDER);
        innerTable1.addCell(cell11);
        
        return table;
    }
    
    /**
     * 
     * @param idProsOper
     * @param numeroContrato
     * @return
     * @throws DocumentException
     * @throws FinanMadridException
     * @throws IOException
     */
    public PdfPTable createTable4(Long idProsOper, String numeroContrato) throws DocumentException, FinanMadridException, IOException {

        PdfPTable table = new PdfPTable(1);
        table.setWidthPercentage(100);
        table.setWidths(new int[]{100});
        table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);

        PdfPCell cell11;
        
        table.addCell(createImageCell(DataHard.ADDSERV + "cornerStone_4.jpg"));
        //Primer tabla de la primer columna (celda 1)
        PdfPTable innerTable1 = new PdfPTable(1);
        innerTable1.setWidthPercentage(100);
        
        //Segunda tabla de la primer columna (celda 2)
        cell11 = new PdfPCell();
        cell11.setBorder(Rectangle.NO_BORDER);
        innerTable1.addCell(cell11);
        
        return table;
    }
    
    /**
     * 
     * @param idProsOper
     * @param numeroContrato
     * @return
     * @throws DocumentException
     * @throws FinanMadridException
     * @throws IOException
     */
    public PdfPTable createTable5(Long idProsOper, String numeroContrato) throws DocumentException, FinanMadridException, IOException {

        PdfPTable table = new PdfPTable(1);
        table.setWidthPercentage(95);
        table.setWidths(new int[]{95});
        table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);

        PdfPCell cell11;
        
        table.addCell(createImageCell(DataHard.ADDSERV + "cornerStone_5.jpg"));
        //Primer tabla de la primer columna (celda 1)
        PdfPTable innerTable1 = new PdfPTable(1);
        innerTable1.setWidthPercentage(100);
        
        //Segunda tabla de la primer columna (celda 2)
        cell11 = new PdfPCell();
        cell11.setBorder(Rectangle.NO_BORDER);
        innerTable1.addCell(cell11);
        
        return table;
    }
    
 
	public void setActivaManejador(ActivaManejador activaManejador) {
		this.activaManejador = activaManejador;
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
	
}
