package finanmadrid.pdf.documentos;

import hildebrando.framework.logging.Logger;

import java.awt.Color;
import java.io.ByteArrayOutputStream;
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
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.Image;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Phrase;
import com.lowagie.text.Table;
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

public class GarantiaEsteticaDakotaPDF extends SiafaAction{
	private ActivaManejador activaManejador;
	private FilterService filterService;

	private static Font A6n, A8n, A9n, A14, A10n, A12n, A14n;
	private int fallas;
	
	/**
	 * genera el formato de las letras que se presentan en el documento
	 * @param _req
	 */
	private void creaFuentes(HttpServletRequest _req) 
	{
		try {
			A6n  = FontFactory.getFont(FontFactory.HELVETICA, 6, Font.BOLD, new Color(0x00, 0x00, 0x00));
			A8n  = FontFactory.getFont(FontFactory.HELVETICA, 8, Font.BOLD, new Color(0x00, 0x00, 0x00));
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
	    	document.add(espacio());
	    	document.add(espacio());
	    	document.add(espacio());
	    	document.add(espacio());
	    	document.add(espacio());
	    	document.add(espacio());
	 	    document.add(tablaDatosAgencia(oper));
	    	document.add(espacio());
	    	document.add(tablaDatosCliente(oper));
	    	document.add(espacio());
	    	document.add(tablaDatosPromotor(oper));
	    	document.add(espacio());
	    	document.add(espacio());
	    	document.add(espacio());
	    	document.add(espacio());
	    	document.add(espacio());
	    	document.add(espacio());
	    	document.add(espacio());
	    	document.add(espacio());
	    	document.add(espacio());
	    	document.add(espacio());;
	    	document.add(espacio());
	    	document.add(imagenPolizaB());
	    	
			
			document.newPage();
			document.add(espacio());
			document.add(imagenPolizaC());
			document.add(espacio());
			document.add(imagenPolizaD1());
			document.add(espacio());
			document.add(imagenPolizaD2());
			document.add(espacio());
			document.add(espacio());
			document.add(espacio());
			document.add(espacio());
			document.add(espacio());
			document.add(espacio());
			document.add(espacio());
			document.add(espacio());
			document.add(espacio());
			document.add(espacio());
			document.add(espacio());
			document.add(espacio());
			document.add(espacio());
			document.add(espacio());
			document.add(espacio());
			document.add(espacio());
			document.add(espacio());
			document.add(espacio());
			document.add(espacio());
			document.add(espacio());
			document.add(tablaFirmas(oper));
			document.add(espacio());
			document.add(espacio());
			document.add(espacio());
			document.add(espacio());
			document.add(espacio());
			document.add(espacio());
			document.add(espacio());
			document.add(espacio());
			document.add(espacio());
			document.add(imagenPolizaE());
			 	
		    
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
	 * cuadro de datos personales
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
	      cell.setColspan(2);
	      table.addCell(cell);
	      
	      p = new Phrase(8, "NO. CERTIFICADO: "+oper.getOperDB().getNumeroContrato()+"\n", A10n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(1);
	      table.addCell(cell);

	      p = new Phrase(8, "NOMBRE\n\t\t\t"+nombreProveedorVehiculo, A8n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(1);
	      table.addCell(cell);

	      p = new Phrase(8, "DIRECCIÓN\n\t\t\t"+domicilio, A8n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(1);
	      table.addCell(cell);

	      p = new Phrase(8, "C.P.\n\t\t\t"+cp, A8n);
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
	 * cuadro para firmas
	 * @param oper
	 * @return
	 * @throws FinanMadridException
	 */
	public Table tablaFirmas(OperacionBean oper)throws FinanMadridException{
		try{
	      Table table = new Table(1);
	      int H2widths[] = {10};
	      Cell cell;
	      Phrase p;
	      table.setPadding(1);
	      table.setSpacing(0);
	      table.setWidths(H2widths);
	      table.setWidth(100);
	      

	      p = new Phrase(8, "He leído los términos de este certificado y cada garantía limitada que he seleccionado; he leído estoy conforme.\n\n\n\n\n" +
	      		"" +
	      		"" +
	      		"_________________________________________________________\n\n" +
	      		"\t\t\t\t\t\t\tFIRMA Y FECHA" +
	      		"" +
	      		"" +
	      		"", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      cell.setColspan(1);
	      table.addCell(cell);

	      return table;
	      
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en tablaDatosAgencia.");
		}
	}
    
	/**
	 * cuadro de clientes
	 * @param oper
	 * @return
	 * @throws FinanMadridException
	 */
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
	      
		      p = new Phrase(8, "NOMBRE\n\t\t\t"+oper.getSol().getSolFisBean().getTitularBean().getFis().getNombre(), A8n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      
		      cell.setColspan(1);
		      table.addCell(cell);
	
		      p = new Phrase(8, "APELLIDOS\n\t\t\t"+(oper.getSol().getSolFisBean().getTitularBean().getFis().getPaterno()==null?"":oper.getSol().getSolFisBean().getTitularBean().getFis().getPaterno())+" "+(oper.getSol().getSolFisBean().getTitularBean().getFis().getMaterno()==null?"":oper.getSol().getSolFisBean().getTitularBean().getFis().getMaterno()), A8n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      
		      cell.setColspan(1);
		      table.addCell(cell);
	
		      String dia = oper.getSol().getSolFisBean().getTitularBean().getFis().getFNacio().substring(0, 2);
		      String mes = oper.getSol().getSolFisBean().getTitularBean().getFis().getFNacio().substring(3, 5);
		      String anio = oper.getSol().getSolFisBean().getTitularBean().getFis().getFNacio().substring(6, 10);
		      
		      p = new Phrase(8, "DÍA\n\t\t\t"+dia, A8n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      
		      cell.setColspan(1);
		      table.addCell(cell);
	
		      p = new Phrase(8, "MES\n\t\t\t"+mes, A8n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      
		      cell.setColspan(1);
		      table.addCell(cell);
		      
		      p = new Phrase(8, "AÑO\n"+anio, A8n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      
		      cell.setColspan(1);
		      table.addCell(cell);
		}else{
			
		      p = new Phrase(8, "NOMBRE\n\t\t\t"+oper.getSol().getSolMorBean().getTitular().getMoral().getRazonSocial(), A8n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      
		      cell.setColspan(1);
		      table.addCell(cell);
	
		      p = new Phrase(8, "APELLIDOS\n\t\t\t", A8n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      
		      cell.setColspan(1);
		      table.addCell(cell);
	
		      p = new Phrase(8, "DÍA\n\t\t\t", A8n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      
		      cell.setColspan(1);
		      table.addCell(cell);
	
		      p = new Phrase(8, "MES\n\t\t\t", A8n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      
		      cell.setColspan(1);
		      table.addCell(cell);
		      
		      p = new Phrase(8, "AÑO\n\t\t\t", A8n);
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
		  
	
	      
	      p = new Phrase(8, "CALLE Y NÚMERO\n\t\t\t"+domicilios.getCalle()+" "+(domicilios.getNumeroExt()==null?"":domicilios.getNumeroExt())+" "+(domicilios.getNumeroInt()==null?"":domicilios.getNumeroInt()), A8n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      
	      cell.setColspan(2);
	      table.addCell(cell);
	      
	      p = new Phrase(8, "COLONIA\n\t\t\t"+domicilios.getColDesc(), A8n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      
	      cell.setColspan(1);
	      table.addCell(cell);
	      
	      p = new Phrase(8, "C.P.\n\t\t\t"+domicilios.getCp(), A8n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      
	      cell.setColspan(1);
	      table.addCell(cell);	      
	      
	      p = new Phrase(8, "TELÉFONO\n\t\t\t"+telefonosDato, A8n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      
	      cell.setColspan(1);
	      table.addCell(cell);	   
	      
	      
	      
	      p = new Phrase(8, "DELEGACIÓN\n\t\t\t"+domicilios.getCatCiudades().getDescripcion(), A8n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      
	      cell.setColspan(2);
	      table.addCell(cell);	   
	      
	      p = new Phrase(8, "CIUDAD\n\t\t\t"+domicilios.getCatCiudades().getDescripcion(), A8n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      
	      cell.setColspan(1);
	      table.addCell(cell);	   

	      if(oper.getSol().getSolFisBean()!=null){
	    	  p = new Phrase(8, "E-MAIL\n"+oper.getSol().getSolFisBean().getTitularBean().getPFis().getCorreo(), A8n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      
		      cell.setColspan(2);
		      table.addCell(cell);	   
	      }else{
	    	  p = new Phrase(8, "E-MAIL\n\t\t\t", A8n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      
		      cell.setColspan(2);
		      table.addCell(cell);	   
	      }
	      
	      
	      
	      
	      
	      p = new Phrase(8, "AÑO\n\t\t\t"+oper.getSol().getOperBean().getVehi().getAnio(), A8n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      
	      cell.setColspan(1);
	      table.addCell(cell);	  
	      
	      p = new Phrase(8, "MARCA\n\t\t\t"+oper.getSol().getOperBean().getVehi().getMarca(), A8n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      
	      cell.setColspan(1);
	      table.addCell(cell);	  
	      
	      p = new Phrase(8, "MODELO\n\t\t\t"+oper.getSol().getOperBean().getVehi().getModelo(), A8n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(1);
	      table.addCell(cell);	  
	      
	      p = new Phrase(8, "NÚMERO DE IDENTIFICADOR VEHICULAR\n\t\t\t"+(oper.getSol().getOperBean().getVehi().getVehi().getSerie()==null?"":oper.getSol().getOperBean().getVehi().getVehi().getSerie()), A8n);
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
     * cuadro de clientes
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
		
		
		
	      
	      p = new Phrase(8, "NOMBRE\n\t\t\t"+(nombreAsesor==null?"":nombreAsesor), A8n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(1);
	      table.addCell(cell);

	      p = new Phrase(8, "APELLIDOS\n\t\t\t"+(apellidosASesor==null?"":apellidosASesor), A8n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(1);
	      table.addCell(cell);

	      p = new Phrase(8, "TELÉFONO\n\t\t\t"+(telefonos==null?"":telefonos), A8n);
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
	 * imagen a
	 * @return
	 */
	private Paragraph imagenPolizaA(){
		
		Paragraph para = new Paragraph();
		para.add("");
		try{
		para.setAlignment(Element.ALIGN_CENTER);
    	Image jpg;
    	Chunk ch;
    	jpg = Image.getInstance(DataHard.ADDSERV + "dakotaA.jpg");
    	jpg.scalePercent(60);
    	ch = new Chunk(jpg, 0, -85);
    	para.add(ch);

		} catch (Exception e) {
	    	Logger.log(Logger.ERROR, "Excepcion que esta ocurriendo por la imagen ()");
	    }
		return para;
	}
    
	/**
	 * imagen b
	 * @return
	 */
	private Paragraph imagenPolizaB(){
		
		Paragraph para = new Paragraph();
		para.add("");
		try{
		para.setAlignment(Element.ALIGN_LEFT);
    	Image jpg;
    	Chunk ch;
    	jpg = Image.getInstance(DataHard.ADDSERV + "dakotaB.jpg");
    	jpg.scalePercent(60);
    	ch = new Chunk(jpg, 0, -90);
    	para.add(ch);

		} catch (Exception e) {
	    	Logger.log(Logger.ERROR, "Excepcion que esta ocurriendo por la imagen ()");
	    }
		return para;
	}
	
	/**
	 * imagen c
	 * @return
	 */
	private Paragraph imagenPolizaC(){
		
		Paragraph para = new Paragraph();
		para.add("");
		try{
		para.setAlignment(Element.ALIGN_CENTER);
    	Image jpg;
    	Chunk ch;
    	jpg = Image.getInstance(DataHard.ADDSERV + "dakotaC.jpg");
    	jpg.scalePercent(60);
    	ch = new Chunk(jpg, 0, -80);
    	para.add(ch);

		} catch (Exception e) {
	    	Logger.log(Logger.ERROR, "Excepcion que esta ocurriendo por la imagen ()");
	    }
		return para;
	}
	
	/**
	 * imagen d1
	 * @return
	 */
	private Paragraph imagenPolizaD1(){
		
		Paragraph para = new Paragraph();
		para.add("");
		try{
		para.setAlignment(Element.ALIGN_CENTER);
    	Image jpg;
    	Chunk ch;
    	jpg = Image.getInstance(DataHard.ADDSERV + "dakotaD1.jpg");
    	jpg.scalePercent(35);
    	ch = new Chunk(jpg, 0, -220);
    	para.add(ch);

		} catch (Exception e) {
	    	Logger.log(Logger.ERROR, "Excepcion que esta ocurriendo por la imagen ()");
	    }
		return para;
	}
	
	/**
	 * imagen d2
	 * @return
	 */
	private Paragraph imagenPolizaD2(){
		
		Paragraph para = new Paragraph();
		para.add("");
		try{
		para.setAlignment(Element.ALIGN_CENTER);
    	Image jpg;
    	Chunk ch;
    	jpg = Image.getInstance(DataHard.ADDSERV + "dakotaD2.jpg");
    	jpg.scalePercent(35);
    	ch = new Chunk(jpg, 0, -270);
    	para.add(ch);

		} catch (Exception e) {
	    	Logger.log(Logger.ERROR, "Excepcion que esta ocurriendo por la imagen ()");
	    }
		return para;
	}
	
	/**
	 * imagen e 
	 * @return
	 */
	private Paragraph imagenPolizaE(){
		
		Paragraph para = new Paragraph();
		para.add("");
		try{
		para.setAlignment(Element.ALIGN_CENTER);
    	Image jpg;
    	Chunk ch;
    	jpg = Image.getInstance(DataHard.ADDSERV + "dakotaE.jpg");
    	jpg.scalePercent(60);
    	ch = new Chunk(jpg, 0, -80);
    	para.add(ch);

		} catch (Exception e) {
	    	Logger.log(Logger.ERROR, "Excepcion que esta ocurriendo por la imagen ()");
	    }
		return para;
	}
	
	/**
	 * espacios entre cuadros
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
	

	public void setActivaManejador(ActivaManejador activaManejador) {
		this.activaManejador = activaManejador;
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
	
}
