package finanmadrid.pdf.documentos;

import java.awt.Color;
import java.io.ByteArrayOutputStream;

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
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.forms.OperacionSolicitudForm;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.VwClientesProspecto;

public class SolicitudEntregaDocumentoPDF extends SiafaAction {
	private ActivaManejador activaManejador;
	private Font A8  = FontFactory.getFont(FontFactory.HELVETICA, 8, Font.NORMAL, new Color(0x00, 0x00, 0x00));
	private Font A8n = FontFactory.getFont(FontFactory.TIMES, 8, Font.BOLD, new Color(0x00, 0x00, 0x00));
	private Font ABlanco = FontFactory.getFont(FontFactory.HELVETICA, 8, Font.NORMAL, new Color(0xFF, 0xFF, 0xFF));

	@SuppressWarnings("unused")
	public ActionForward init(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException
	{
		try {
			OperacionSolicitudForm forma = (OperacionSolicitudForm)form;
			Document document = new Document();
			ByteArrayOutputStream baos = new ByteArrayOutputStream();
			PdfWriter writer = PdfWriter.getInstance(document, baos);
			document.open();
    		Operaciones operaciones = (Operaciones) getSiafaManejador().findUniqueByProperties(Operaciones.class, "idOper = ? ",forma.getIdOper());
    		VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) getSiafaManejador().findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ? ",operaciones.getProspectoOperaciones().getIdProsOper());
    		
			
    		
    		document.add(headerLogo());
			document.add(tablaNombreSolicitante(Parser.shDate(operaciones.getFechaActivacion()),vwClientesProspecto.getNombreCompletop()));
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
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error al generar Amortizacion por Liquidacion.");
		}
		return null;
		}
	
	
	private Paragraph headerLogo()throws FinanMadridException{
	   try{
			Paragraph para = new Paragraph();
			para.add("");
			para.setAlignment(Element.ALIGN_LEFT);
			Image jpg;
			Chunk ch;
			jpg = Image.getInstance(DataHard.ADDSERV + "logo.gif");
			jpg.scalePercent(40);
			ch = new Chunk(jpg, 0, -5);
			para.add(ch);
			return para;
	    } catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error al generar headerLogo.");
	    }
	}
	
	private Table tablaNombreSolicitante(String fechaFirma, String nombreCompleto)throws FinanMadridException {
		
		try {
			Table table = new Table(2);
			int H2widths[] = {50,50};
			Cell cell;
			Phrase p;
			table.setPadding(1);
			table.setSpacing(0);
			table.setWidths(H2widths);
			table.setWidth(100);
			
			
			  p = new Phrase(8, "Solicitud de Entrega de Documentos Valor\n\n", A8n);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			  cell.setColspan(2);
			  table.addCell(cell);
			  
			  p = new Phrase(8, "", A8);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			  cell.setColspan(2);
			  table.addCell(cell);

			  p = new Phrase(8, "Fecha:   "+fechaFirma+"\n", A8);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			  cell.setColspan(2);
			  table.addCell(cell);
			  
			  p = new Phrase(8, "", A8);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			  cell.setColspan(2);
			  table.addCell(cell);
			
			p = new Phrase(8, "Nombre  y Área del Solicitante\n", ABlanco);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			  cell.setColspan(2);
			  cell.setBackgroundColor(new Color(99, 00, 00));
			  table.addCell(cell);
			  
			  p = new Phrase(8, "NULL", A8);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			  cell.setColspan(2);
			  table.addCell(cell);
			
			  p = new Phrase(8, "NULL", A8);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			  cell.setColspan(2);
			  table.addCell(cell);
			  
			  p = new Phrase(8, "Nombre  completo del Cliente\n", ABlanco);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			  cell.setColspan(2);
			  cell.setBackgroundColor(new Color(99, 00, 00));
			  table.addCell(cell);
			  
			  p = new Phrase(8, nombreCompleto, A8);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			  cell.setColspan(2);
			  table.addCell(cell);
			  
			  p = new Phrase(8, "DOCUMENTOS.", ABlanco);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			  cell.setColspan(2);
			  cell.setBackgroundColor(new Color(99, 00, 00));
			  table.addCell(cell);
			  
			  
			  p = new Phrase(8, "Carta autorización  de consulta buro de crédito\n\n", A8);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			  cell.setColspan(1);
			  table.addCell(cell);
			  
			  p = new Phrase(8, "[  ]", A8);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			  cell.setColspan(1);
			  table.addCell(cell);
			  
			  p = new Phrase(8, "Reporte de autorización de crédito\n\n", A8);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			  cell.setColspan(1);
			  table.addCell(cell);
			  
			  p = new Phrase(8, "[  ]", A8);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			  cell.setColspan(1);
			  table.addCell(cell);
			  
			  p = new Phrase(8, "Factura original\n\n", A8);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			  cell.setColspan(1);
			  table.addCell(cell);
			  
			  p = new Phrase(8, "[  ]", A8);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			  cell.setColspan(1);
			  table.addCell(cell);
			  
			  p = new Phrase(8, "Tabla de amortizaciones\n\n", A8);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			  cell.setColspan(1);
			  table.addCell(cell);
			  
			  p = new Phrase(8, "[  ]", A8);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			  cell.setColspan(1);
			  table.addCell(cell);
			  
			  p = new Phrase(8, "Pagaré\n\n", A8);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			  cell.setColspan(1);
			  table.addCell(cell);
			  
			  p = new Phrase(8, "[  ]", A8);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			  cell.setColspan(1);
			  table.addCell(cell);
			  
			  p = new Phrase(8, "Identificación oficial\n\n", A8);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			  cell.setColspan(1);
			  table.addCell(cell);
			  
			  p = new Phrase(8, "[  ]", A8);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			  cell.setColspan(1);
			  table.addCell(cell);
			  
			  p = new Phrase(8, "Polizas de seguros\n\n", A8);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			  cell.setColspan(1);
			  table.addCell(cell);
			  
			  p = new Phrase(8, "[  ]", A8);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			  cell.setColspan(1);
			  table.addCell(cell);
			  
			  p = new Phrase(8, "Tenencias (semi-nuevos)\n\n", A8);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			  cell.setColspan(1);
			  table.addCell(cell);
			  
			  p = new Phrase(8, "[  ]", A8);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			  cell.setColspan(1);
			  table.addCell(cell);
			  
			  p = new Phrase(8, "Carta autorización  de consulta buro de crédito\n\n", A8);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			  cell.setColspan(1);
			  table.addCell(cell);
			  
			  p = new Phrase(8, "[  ]", A8);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			  cell.setColspan(1);
			  table.addCell(cell);
			  
			  return table;
			  
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error al generar tablaNombreSolicitante de Solicitud Entrega Documento PDF.");
		}
	}
	public void setActivaManejador(ActivaManejador activaManejador) {
		this.activaManejador = activaManejador;
	}
}
