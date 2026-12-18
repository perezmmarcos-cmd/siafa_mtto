package finanmadrid.pdf.apertura;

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
import finanmadrid.comun.dominio.DataHard;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.activacion.ActivaManejador;
import finanmadrid.dominio.activacion.ActivacionRecaService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.apertura.DatosGeneralesAperturaSqlFilter;
import finanmadrid.persistencia.pojo.SqlDatosApertura;

public class ProveedorRecursosPDF  extends SiafaAction{
	@SuppressWarnings("unused")
	private ActivaManejador activaManejador;
	ActivacionRecaService activacionRecaManejador; 

	protected Font pagina = FontFactory.getFont(FontFactory.HELVETICA, 12, Font.NORMAL, new Color(0x00, 0x00, 0x00));
	protected Font nomC = FontFactory.getFont(FontFactory.HELVETICA, 11, Font.NORMAL, new Color(0x00, 0x00, 0x00));
	protected Font t7 = FontFactory.getFont(FontFactory.HELVETICA, 8, Font.NORMAL, new Color(0x00, 0x00, 0x00));
	protected Font t7n = FontFactory.getFont(FontFactory.HELVETICA, 8, Font.NORMAL, new Color(0x00, 0x00, 0x00));
	protected Font ef1 = FontFactory.getFont(FontFactory.HELVETICA, 8, Font.NORMAL);
	protected Font A8  = FontFactory.getFont(FontFactory.HELVETICA, 8, Font.NORMAL, new Color(0x00, 0x00, 0x00));
	
	@SuppressWarnings({ "unused", "unchecked" })
	public ActionForward init(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException
	{
		try {
			Document document = new Document();
			ByteArrayOutputStream baos = new ByteArrayOutputStream();

			PdfWriter writer = PdfWriter.getInstance(document, baos);
			document.open();

			document.add(headerLogo());
			
			Long idProsOper = Parser.mkLong(request.getParameter("idProsOper"));
			
		    DatosGeneralesAperturaSqlFilter filter = new DatosGeneralesAperturaSqlFilter(idProsOper);
			List <SqlDatosApertura> contenidoList= (List <SqlDatosApertura>) getFilterService().findBySqlFilter(filter);

			
			String IdProsOper ="";
			String Asesor  ="";
			String Oficina  ="";
			String FechaEntrada  ="";
			String TipoProveedor  ="";
			String OtrosTipoProveedor  ="";
			String Nombre ="";
			String Paterno ="";
			String Materno ="";
			String Rfc ="";
			String NumeroIdentifFiscal ="";
			String Nacionalidad ="";
			String Efirma ="";
			String TipoProveedorA ="";
			String TipoProveedorB ="";
			String TipoProveedorC ="";
			String TipoCalle ="";
			String Calle ="";
			
			String NoExt ="";
			String NoInt ="";
			String Colonia ="";
			String CiudadA =""; 
			String CiudadB ="";
			String Estado ="";
			String Cp ="";
			String Pais ="";
			
			String NombreCompleto = "";
			String tipoDomicilio = "";
			
			for (SqlDatosApertura element : contenidoList) {
				
				IdProsOper = element.getIdProsOper().toString();
				Asesor = element.getAsesor();
				Oficina = element.getOficina();
				FechaEntrada = Parser.lnDate(element.getFechaEntrada());

				TipoProveedor = element.getTipoProveedor();
				OtrosTipoProveedor = element.getOtrosTipoProveedor();


				Nombre = element.getNombre();
				Paterno = element.getPaterno();
				Materno = element.getMaterno();
				Rfc = element.getRfc();
				NumeroIdentifFiscal = element.getNumeroIdentifFiscal();
				Nacionalidad = element.getNacionalidad();
				Efirma = element.getEfirma();


				TipoProveedorA = element.getTipoProveedor();
				TipoProveedorB = element.getTipoProveedor();
				TipoProveedorC = element.getTipoProveedor();
				TipoCalle = element.getTipoCalle();
				Calle = element.getCalle();
				NoExt = element.getNoExt();
				NoInt = element.getNoInt();
				Colonia = element.getColonia();
				CiudadA = element.getCiudad();
				CiudadB = element.getCiudad();
				Estado = element.getEstado();
				Cp = element.getCp();
				Pais = element.getPais();
				
				NombreCompleto = element.getNombreCompleto();
				tipoDomicilio = element.getTipo_domicilio();
				
			}
			
			document.add(tablaDatosCliente(idProsOper,Asesor,Oficina,FechaEntrada));

			
			
			Paragraph p1 = new Paragraph("",t7n);
			p1.add(new Phrase("Todos los espacios deberán ser llenados. En caso de que no sea necesario se pondrá la leyenda 'NO APLICA'.\n\n", ef1));
			p1.setAlignment(Element.ALIGN_CENTER);
			
			
			p1.add(new Phrase(10, "Los datos que se incluyan en el presente formato, deben anotarse sin abreviaturas, completos y exactos, en su caso, en apego a los documentos presentados.\n" +
			"", t7));
			p1.setAlignment(Element.ALIGN_JUSTIFIED);
			
			
			p1.add(new Phrase(10, ""+"", t7n));
				
			p1.add(new Phrase(10, "" +
		      		  "", t7n));	
			
			p1.add(new Phrase(10, "" +
		    		  "", t7));	
			document.add(p1);
			document.add(tablaExcepciones(idProsOper));
			document.add(tablaTipoProveedor(idProsOper,TipoProveedor,OtrosTipoProveedor));
			document.add(tablaNombres(idProsOper,Nombre,Paterno,Materno,Rfc,NumeroIdentifFiscal,Nacionalidad,Efirma));
			document.add(tablaDomicilio(idProsOper,TipoProveedorA,TipoProveedorB,TipoProveedorC,TipoCalle,Calle,NoExt,NoInt,Colonia,CiudadA,CiudadB,Estado,Cp,Pais,tipoDomicilio));
			document.add(tablaFirma(idProsOper,NombreCompleto));
  	        document.add(obtenerRecaTabla(obtenerRecaSolicitud(idProsOper)));

			if (document != null) 
			{
				document.close(); 
			}
				response.setContentType("application/pdf");
				response.setContentLength(baos.size());
				ServletOutputStream out = response.getOutputStream();
				baos.writeTo(out);
				out.flush();
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error al Generar Anexo Buro PDF.");
		}
		return null;
	}
	
	private Paragraph headerLogo() throws FinanMadridException{
		try{
			Paragraph para = new Paragraph();
			para.add("");
			para.setAlignment(Element.ALIGN_CENTER);
	    	Image jpg;
	    	Chunk ch;
	    	jpg = Image.getInstance(DataHard.ADDSERV + "logo20240109.gif");
	    	jpg.scalePercent(47);
	    	ch = new Chunk(jpg, 0, -5);
	    	para.add(ch);
	    	return para;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en headerLogo en Anexo Buro PDF.");
		}
	}
	
	
	private Table tablaDatosCliente(Long idProsOper,String Asesor,String Oficina,String FechaEntrada) throws FinanMadridException{ 
		try {

			Table table = new Table(4);
		    int H2widths[] = {10, 10, 10, 10};
		    Cell cell;
		    Phrase p;
		    table.setPadding(1);
		    table.setSpacing(0);
		    table.setBorder(10);
		    table.setWidths(H2widths);
		    table.setWidth(100);

			      p = new Phrase(8, "Número de Solicitud", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);

			      p = new Phrase(8, "Asesor", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);

			      p = new Phrase(8, "Oficina", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);
			      
			      p = new Phrase(8, "Fecha", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);

			      p = new Phrase(8, ""+idProsOper, t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      table.addCell(cell);
			      	      
			      p = new Phrase(8, Asesor, t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      table.addCell(cell);
			      
			      p = new Phrase(8, Oficina, t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      table.addCell(cell);
			      
			      p = new Phrase(8, ""+FechaEntrada, t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      table.addCell(cell);
			
		    return table;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "tablaDatosCliente.");
		}
	}
	
	
	
	private Table tablaExcepciones(Long idOper) throws FinanMadridException{ 
		try {

			Table table = new Table(1);
		    int H2widths[] = {100};
		    Cell cell;
		    Phrase p;
		    table.setPadding(1);
		    table.setSpacing(0);
		    table.setBorder(10);
		    table.setWidths(H2widths);
		    table.setWidth(100);
		    
			      p = new Phrase(8, "Excepciones a considerar para Proveedores de Recursos", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);

			      p = new Phrase(8, "Se exceptúa la identificación de Proveedores de Recursos en los siguientes casos:"+
									"\n\n•	Cuando los recursos provengan del pago nómina o sean resultado de una relación laboral o por el pago de bienes y servicios derivados de una relación comercial."+
									"\n\n•	Cuando los recursos sean originados por dependencias de la Administración Pública Federal, del Distrito Federal o de cualquier entidad federativa o municipio al amparo de programas de apoyo en beneficio de determinados sectores de la población."+
									" ", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      table.addCell(cell);
			      return table; 
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "tablaDatosCliente.");
		}
	}
	
	
	

	private Table tablaTipoProveedor(Long idProsOper,String TipoProveedor, String OtrosTipoProveedor) throws FinanMadridException{ 
		try {

			Table table = new Table(4);
		    int H2widths[] = {10, 10, 10, 10};
		    Cell cell;
		    Phrase p;
		    table.setPadding(1);
		    table.setSpacing(0);
		    table.setBorder(10);
		    table.setWidths(H2widths);
		    table.setWidth(100);

				
			      p = new Phrase(8, "Tipo de Proveedor de Recursos", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setColspan(4);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);
			      
		          p = new Phrase(8, TipoProveedor, t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setColspan(2);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);			    	  
		      
		          p = new Phrase(8, "Otros:", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      cell.setColspan(2);
			      table.addCell(cell);			    	  
			      
			      p = new Phrase(8, "Especificar, en el caso de Otros:"+OtrosTipoProveedor, t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(4);
			      table.addCell(cell);
			 
			
		    return table;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "tablaDatosCliente.");
		}
	}
	
	
	private Table tablaNombres(Long idProsOper, String Nombre,String Paterno, String Materno,String Rfc,String NumeroIdentifFiscal, String Nacionalidad,String Efirma) throws FinanMadridException{ 
		try {

			Table table = new Table(3);
		    int H2widths[] = {10, 10, 10};
		    Cell cell;
		    Phrase p;
		    table.setPadding(1);
		    table.setSpacing(0);
		    table.setBorder(10);
		    table.setWidths(H2widths);
		    table.setWidth(100);
		    
				
			      p = new Phrase(8, "Nombre(s)", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setColspan(1);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);
			      
			      p = new Phrase(8, "Apellido Paterno", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setColspan(1);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);			    	  
	
			      p = new Phrase(8, "Apellido Materno", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);			    	  


			      p = new Phrase(8, ""+Nombre, t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(1);
			      table.addCell(cell);
			      
			      p = new Phrase(8, ""+Paterno, t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(1);
			      table.addCell(cell);
			      
			      p = new Phrase(8, ""+Materno, t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(1);
			      table.addCell(cell);
			      
			      
			      p = new Phrase(8, "RFC con Homoclave", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);		
			      
			      p = new Phrase(8, "Número de Identificación Fiscal (sólo para el caso de Proveedor de Recursos Extranjero)", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      cell.setColspan(2);
			      table.addCell(cell);	
			      
			      p = new Phrase(8, ""+Rfc, t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(1);
			      table.addCell(cell);
			      
			      p = new Phrase(8, ""+NumeroIdentifFiscal, t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(2);
			      table.addCell(cell);	    

			      
			      p = new Phrase(8, "Nacionalidad", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);		
			      
			      p = new Phrase(8, "e.firma (antes FIEL)", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      cell.setColspan(2);
			      table.addCell(cell);	
			      
			      p = new Phrase(8, ""+Nacionalidad, t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(1);
			      table.addCell(cell);
			      
			      p = new Phrase(8, ""+Efirma, t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(2);
			      table.addCell(cell);	  
			 
			
		    return table;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "tablaDatosCliente.");
		}
	}
	
	
	
	private Table tablaDomicilio(Long idProsOper,String TipoProveedorA,String TipoProveedorB,String TipoProveedorC,String TipoCalle,
			String Calle,
			String NoExt,
			String NoInt,
			String Colonia,
			String CiudadA,
			String CiudadB,
			String Estado,
			String Cp,
			String Pais,
			String tipoDomicilio
) throws FinanMadridException{ 
		try {

			Table table = new Table(3);
		    int H2widths[] = {10, 10, 10};
		    Cell cell;
		    Phrase p;
		    table.setPadding(1);
		    table.setSpacing(0);
		    table.setBorder(10);
		    table.setWidths(H2widths);
		    table.setWidth(100);
				
			      p = new Phrase(8, "Tipo de Domicilio", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setColspan(3);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);			    	  
		    
			      p = new Phrase(8, tipoDomicilio, t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setColspan(3);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);
		    
				
			      p = new Phrase(8, "Calle, Avenida o Vía", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setColspan(1);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);
			      
			      p = new Phrase(8, "No. Exterior", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setColspan(1);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);			    	  
	
			      p = new Phrase(8, "No. Interior", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);			    	  


			      p = new Phrase(8, TipoCalle+" "+Calle, t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(1);
			      table.addCell(cell);
			      
			      p = new Phrase(8, ""+NoExt, t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(1);
			      table.addCell(cell);
			      
			      p = new Phrase(8, ""+NoInt, t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(1);
			      table.addCell(cell);
			      
			      
			      p = new Phrase(8, "Colonia o Urbanización o Equivalente", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setBackgroundColor(new Color(192, 192, 192));			      
			      cell.setColspan(1);
			      table.addCell(cell);		
			      
			      p = new Phrase(8, "Delegación o Municipio o Equivalente", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      cell.setColspan(1);
			      table.addCell(cell);	
			      
			      p = new Phrase(8, "Ciudad o Población", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      cell.setColspan(1);
			      table.addCell(cell);	
			     
			      p = new Phrase(8, ""+Colonia, t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(1);
			      table.addCell(cell);
			      
			      p = new Phrase(8, ""+CiudadA, t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(1);
			      table.addCell(cell);
			      
			      p = new Phrase(8, ""+CiudadB, t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(1);
			      table.addCell(cell);	    
			      
			      

			      
			      p = new Phrase(8, "Entidad Federativa o Equivalente", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      cell.setColspan(1);
			      table.addCell(cell);		
			      
			      p = new Phrase(8, "Código Postal", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      cell.setColspan(1);
			      table.addCell(cell);	
			      
			      p = new Phrase(8, "País", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      cell.setColspan(1);
			      table.addCell(cell);	
			      
			      
			      p = new Phrase(8, ""+Estado, t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(1);
			      table.addCell(cell);
			      
			      p = new Phrase(8, ""+Cp, t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(1);
			      table.addCell(cell);	  
			      
			      p = new Phrase(8, ""+Pais, t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(1);
			      table.addCell(cell);	  
			 
			
		    return table;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "tablaDatosCliente.");
		}
	}
	
	
	private Table tablaFirma(Long idProsOper,String NombreCompleto) throws FinanMadridException{ 
		try {

			Table table = new Table(1);
		    int H2widths[] = {10};
		    Cell cell;
		    Phrase p;
		    table.setPadding(1);
		    table.setSpacing(0);
		    table.setBorder(10);
		    table.setWidths(H2widths);
		    table.setWidth(100);
		  
			      p = new Phrase(8, "\nNombre y Firma del Solicitante", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      cell.setColspan(1);
			      table.addCell(cell);		

			      
			      p = new Phrase(8, "\n\n"+NombreCompleto, t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setColspan(1);
			      table.addCell(cell);	  
			
		    return table;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "tablaDatosCliente.");
		}
	}
	
	  private String obtenerRecaSolicitud(Long idProsOper)throws FinanMadridException{
	    	try {
	    		return activacionRecaManejador.obtenerRECA(idProsOper);
	    	} catch (Exception e) {
				e.printStackTrace();
				throw new FinanMadridException(e, "error.general", "Error en obtenerRecaSolicitud.");
			}
	    }
		
	    public Table obtenerRecaTabla(String reca)throws FinanMadridException{
	    	  try {
	    	    	Table table = new Table(1);
	    		      int H2widths[] = {100};
	    		      Cell cell;
	    		      Phrase p;
	    		      table.setPadding(1);
	    		      table.setSpacing(0);
	    		      table.setWidths(H2widths);
	    		      table.setWidth(100);
	    		      
	    		      p = new Phrase(8, "RECA: "+reca, t7);
	    		      cell = new Cell(p);
	    		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	    		      cell.setBackgroundColor(new Color(192, 192, 192));
	    		      table.addCell(cell);
	    		      
	    		      return table;
	    		} catch (Exception e) {
	    			e.printStackTrace();
	    			throw new FinanMadridException(e, "error.general", "Error en obtenerRecaTabla.");
	    		}
	      }
	
	public void setActivaManejador(ActivaManejador activaManejador) {
		this.activaManejador = activaManejador;
	}

	public void setActivacionRecaManejador(
			ActivacionRecaService activacionRecaManejador) {
		this.activacionRecaManejador = activacionRecaManejador;
	}

	
}