package finanmadrid.pdf.apertura;

import java.awt.Color;
import java.io.ByteArrayOutputStream;
import java.util.Date;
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

public class PepsPldPDF  extends SiafaAction{
	private ActivaManejador activaManejador;
	ActivacionRecaService activacionRecaManejador; 

	protected Font pagina = FontFactory.getFont(FontFactory.HELVETICA, 12, Font.NORMAL, new Color(0x00, 0x00, 0x00));
	protected Font nomC = FontFactory.getFont(FontFactory.HELVETICA, 11, Font.NORMAL, new Color(0x00, 0x00, 0x00));
	protected Font t7 = FontFactory.getFont(FontFactory.HELVETICA, 9, Font.NORMAL, new Color(0x00, 0x00, 0x00));
	protected Font t7n = FontFactory.getFont(FontFactory.HELVETICA, 9, Font.NORMAL, new Color(0x00, 0x00, 0x00));
	protected Font ef1 = FontFactory.getFont(FontFactory.HELVETICA, 9, Font.NORMAL);
	protected Font A8  = FontFactory.getFont(FontFactory.HELVETICA, 9, Font.NORMAL, new Color(0x00, 0x00, 0x00));
	
	@SuppressWarnings("unused")
	public ActionForward init(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException
	{
		try {
			Document document = new Document();
			ByteArrayOutputStream baos = new ByteArrayOutputStream();

			PdfWriter writer = PdfWriter.getInstance(document, baos);
			document.open();

			document.add(headerLogo());
			
			document.add(tablaDatosCliente(Parser.mkLong(request.getParameter("idProsOper"))));

			
			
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
			document.add(tablaExcepciones(Parser.mkLong(request.getParameter("idProsOper"))));
			document.add(tablaTipoProveedor(Parser.mkLong(request.getParameter("idProsOper"))));
			document.add(tablaNombres(Parser.mkLong(request.getParameter("idProsOper"))));
			document.add(tablaDomicilio(Parser.mkLong(request.getParameter("idProsOper"))));
			document.add(tablaFirma(Parser.mkLong(request.getParameter("idProsOper"))));
		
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
	    	jpg = Image.getInstance(DataHard.ADDSERV + "proveedor.png");
	    	jpg.scalePercent(47);
	    	ch = new Chunk(jpg, 0, -5);
	    	para.add(ch);
	    	return para;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en headerLogo en Anexo Buro PDF.");
		}
	}
	
	
	@SuppressWarnings("unchecked")
	private Table tablaDatosCliente(Long idProsOper) throws FinanMadridException{ 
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
		    
		    
		    
		    DatosGeneralesAperturaSqlFilter filter = new DatosGeneralesAperturaSqlFilter(idProsOper);
			List <SqlDatosApertura> contenidoList= (List <SqlDatosApertura>) getFilterService().findBySqlFilter(filter);

			for (SqlDatosApertura element : contenidoList) {
				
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

			      p = new Phrase(8, ""+element.getIdProsOper(), t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      table.addCell(cell);
			      	      
			      p = new Phrase(8, element.getAsesor(), t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      table.addCell(cell);
			      
			      p = new Phrase(8, element.getOficina(), t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      table.addCell(cell);
			      
			      p = new Phrase(8, ""+Parser.lnDate(new Date()), t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      table.addCell(cell);
			      return table; 
			}
			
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
	
	
	

	@SuppressWarnings("unchecked")
	private Table tablaTipoProveedor(Long idProsOper) throws FinanMadridException{ 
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
		    
		    
		    
		    DatosGeneralesAperturaSqlFilter filter = new DatosGeneralesAperturaSqlFilter(idProsOper);
			List <SqlDatosApertura> contenidoList= (List <SqlDatosApertura>) getFilterService().findBySqlFilter(filter);

			for (SqlDatosApertura element : contenidoList) {
				
			      p = new Phrase(8, "Tipo de Proveedor de Recursos", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setColspan(4);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      table.addCell(cell);
			      
			      if("BECAS/APOYOS ACADEMICOS".equals(element.getTipoProveedor())){
				      p = new Phrase(8, "Becas  / Apoyos Académicos [X]", t7);
				      cell = new Cell(p);
				      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
				      cell.setColspan(2);
				      cell.setBackgroundColor(new Color(192, 192, 192));
				      table.addCell(cell);			    	  
			      }else{
				      p = new Phrase(8, "Becas  / Apoyos Académicos [  ]", t7);
				      cell = new Cell(p);
				      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
				      cell.setColspan(2);
				      cell.setBackgroundColor(new Color(192, 192, 192));
				      table.addCell(cell);
			      }

			      
			      if("PENSION O JUBILACION".equals(element.getTipoProveedor())){
				      p = new Phrase(8, "Pensión o Jubilación [X]", t7);
				      cell = new Cell(p);
				      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
				      cell.setBackgroundColor(new Color(192, 192, 192));
				      table.addCell(cell);			    	  
			      }else{
				      p = new Phrase(8, "Pensión o Jubilación [  ]", t7);
				      cell = new Cell(p);
				      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
				      cell.setBackgroundColor(new Color(192, 192, 192));
				      table.addCell(cell);
			      }


			      if("OTROS".equals(element.getTipoProveedor())){
				      p = new Phrase(8, "Otros [X]", t7);
				      cell = new Cell(p);
				      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
				      cell.setBackgroundColor(new Color(192, 192, 192));
				      table.addCell(cell);			    	  
			      }else{
				      p = new Phrase(8, "Otros [  ]", t7);
				      cell = new Cell(p);
				      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
				      cell.setBackgroundColor(new Color(192, 192, 192));
				      table.addCell(cell);
			      }
			      
			      p = new Phrase(8, "Especificar, en el caso de Otros:"+((element.getOtrosTipoProveedor()==null)?"":element.getOtrosTipoProveedor()), t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(4);
			      table.addCell(cell);
			      	      
			      return table; 
			}
			
		    return table;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "tablaDatosCliente.");
		}
	}
	
	
	private Table tablaNombres(Long idProsOper) throws FinanMadridException{ 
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
		    
		    
		    
		    DatosGeneralesAperturaSqlFilter filter = new DatosGeneralesAperturaSqlFilter(idProsOper);
			List <SqlDatosApertura> contenidoList= (List <SqlDatosApertura>) getFilterService().findBySqlFilter(filter);

			for (SqlDatosApertura element : contenidoList) {
				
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


			      p = new Phrase(8, ""+element.getNombre(), t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(1);
			      table.addCell(cell);
			      
			      p = new Phrase(8, ""+element.getPaterno(), t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(1);
			      table.addCell(cell);
			      
			      p = new Phrase(8, ""+element.getMaterno(), t7);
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
			      
			      p = new Phrase(8, ""+element.getRfc(), t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(1);
			      table.addCell(cell);
			      
			      p = new Phrase(8, ""+element.getNumeroIdentifFiscal(), t7);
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
			      
			      p = new Phrase(8, ""+element.getNacionalidad(), t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(1);
			      table.addCell(cell);
			      
			      p = new Phrase(8, ""+element.getEfirma(), t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(2);
			      table.addCell(cell);	  
			      
			      
			      return table; 
			}
			
		    return table;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "tablaDatosCliente.");
		}
	}
	
	
	
	private Table tablaDomicilio(Long idProsOper) throws FinanMadridException{ 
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
		    
		    
		    
		    DatosGeneralesAperturaSqlFilter filter = new DatosGeneralesAperturaSqlFilter(idProsOper);
			List <SqlDatosApertura> contenidoList= (List <SqlDatosApertura>) getFilterService().findBySqlFilter(filter);

			for (SqlDatosApertura element : contenidoList) {
				
				 if("RESIDENCIA".equals(element.getTipoProveedor())){
				      p = new Phrase(8, "Tipo de Domicilio  Particular[X] ", t7);
				      cell = new Cell(p);
				      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
				      cell.setColspan(1);
				      cell.setBackgroundColor(new Color(192, 192, 192));
				      table.addCell(cell);			    	  
			      }else{
				      p = new Phrase(8, "Tipo de Domicilio  Particular [ ] ", t7);
				      cell = new Cell(p);
				      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
				      cell.setColspan(1);
				      cell.setBackgroundColor(new Color(192, 192, 192));
				      table.addCell(cell);
			      }

			      
			      if("FISCAL".equals(element.getTipoProveedor())){
				      p = new Phrase(8, "Fiscal [X]", t7);
				      cell = new Cell(p);
				      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
				      cell.setBackgroundColor(new Color(192, 192, 192));
				      table.addCell(cell);			    	  
			      }else{
				      p = new Phrase(8, "Fiscal [  ]", t7);
				      cell = new Cell(p);
				      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
				      cell.setBackgroundColor(new Color(192, 192, 192));
				      table.addCell(cell);
			      }


			      if("EXTRANJERO".equals(element.getTipoProveedor())){
				      p = new Phrase(8, "En el Extranjero [X]", t7);
				      cell = new Cell(p);
				      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
				      cell.setBackgroundColor(new Color(192, 192, 192));
				      table.addCell(cell);			    	  
			      }else{
				      p = new Phrase(8, "En el Extranjero [  ]", t7);
				      cell = new Cell(p);
				      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
				      cell.setBackgroundColor(new Color(192, 192, 192));
				      table.addCell(cell);
			      }
				
				
				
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


			      p = new Phrase(8, element.getTipoCalle()+" "+element.getCalle(), t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(1);
			      table.addCell(cell);
			      
			      p = new Phrase(8, ""+element.getNoExt(), t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(1);
			      table.addCell(cell);
			      
			      p = new Phrase(8, ""+element.getNoInt(), t7);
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
			     
			      p = new Phrase(8, ""+element.getColonia(), t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(1);
			      table.addCell(cell);
			      
			      p = new Phrase(8, ""+element.getCiudad(), t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(1);
			      table.addCell(cell);
			      
			      p = new Phrase(8, ""+element.getCiudad(), t7);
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
			      
			      
			      p = new Phrase(8, ""+element.getEstado(), t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(1);
			      table.addCell(cell);
			      
			      p = new Phrase(8, ""+element.getCp(), t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(1);
			      table.addCell(cell);	  
			      
			      p = new Phrase(8, ""+element.getPais(), t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      cell.setColspan(1);
			      table.addCell(cell);	  
			      
			      
			      
			      
			      return table; 
			}
			
		    return table;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "tablaDatosCliente.");
		}
	}
	
	
	@SuppressWarnings("unchecked")
	private Table tablaFirma(Long idProsOper) throws FinanMadridException{ 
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
		    
		    
		    
		    DatosGeneralesAperturaSqlFilter filter = new DatosGeneralesAperturaSqlFilter(idProsOper);
			List <SqlDatosApertura> contenidoList= (List <SqlDatosApertura>) getFilterService().findBySqlFilter(filter);

			for (SqlDatosApertura element : contenidoList) {
				  
			      p = new Phrase(8, "\nNombre y Firma del Solicitante", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      cell.setColspan(1);
			      table.addCell(cell);		

			      
			      p = new Phrase(8, "\n\n"+element.getNombreCompleto(), t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setColspan(1);
			      table.addCell(cell);	  
			      
			      
			      
			      
			      return table; 
			}
			
		    return table;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "tablaDatosCliente.");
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