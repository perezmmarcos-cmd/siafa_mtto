package finanmadrid.pdf.documentos;

import hildebrando.framework.logging.Logger;

import java.awt.Color;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.Action;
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
import com.lowagie.text.Phrase;
import com.lowagie.text.Table;
import com.lowagie.text.pdf.PdfWriter;

import finanmadrid.beans.activacion.OperacionBean;
import finanmadrid.comun.dominio.DataHard;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.activacion.ActivacionCenterService;

public class JustificantePagoPDF extends Action
{
	private ActivacionCenterService activaManejador;// = new ActivaManejador();
	private static final long serialVersionUID = 1L;
	public Font A6,A6n,A8, A8n, A8s, A8ns;
	public int fallas;
	   /**
	  * Descripción: Método que inicializa las fuentes necesarias para la Poliza
	  * @return
	  *   */
	private void creaFuentes(HttpServletRequest _req) 
	{
		try 
	    {
			A6  = FontFactory.getFont(FontFactory.HELVETICA, 8, Font.NORMAL, new Color(0x00, 0x00, 0x00));
			A6n = FontFactory.getFont(FontFactory.HELVETICA, 8, Font.BOLD, new Color(0x00, 0x00, 0x00));
			A8  = FontFactory.getFont(FontFactory.HELVETICA, 10, Font.NORMAL, new Color(0x00, 0x00, 0x00));
			A8n = FontFactory.getFont(FontFactory.HELVETICA, 10, Font.BOLD, new Color(0x00, 0x00, 0x00));
			A8s = FontFactory.getFont(FontFactory.HELVETICA, 10, Font.UNDERLINE, new Color(0x00, 0x00, 0x00));
			A8ns = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12, Font.UNDERLINE, new Color(0x00, 0x00, 0x00));
	    } catch (Exception e) {
	    	Logger.log(Logger.ERROR,"error al inicializar fuentes "+ e.toString());
	    	fallas++;
	    }
	}

	public JustificantePagoPDF() {
	}
	/**
	 * Proceso requesr usando la clase Action y ReqUtility
	 * 
	 * @param _req
	 *            HttpServletRequest
	 * @param _res
	 *            HttpServletResponse
	 * @throws ServletException
	 * @throws IOException
	 */
	public ActionForward execute(ActionMapping mapping, ActionForm form,
			HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		request.getContextPath();
		generaRelacion(request, response);
		return null;
	}
	
	  /**
	 * Descripción: Método que crea el PDF del Recibo
	 * @param _req HttpServletRequest necesario para obtener la URL dinamica del sitio
	 * @param _res HttpServletResponse
	 * @return
	 */
	private void generaRelacion(HttpServletRequest req, HttpServletResponse res) 
	{
		creaFuentes(req);
	    fallas=0;
	    try 
	    {
	    	//HttpSession session = req.getSession(false);
	    	 
	        OperacionBean bean = activaManejador.mkOpera(Parser.mkLong(req.getParameter("idOper"))); //(OperacionBean) session.getAttribute("bean");
	    	Document document = new Document();
	    	ByteArrayOutputStream baos = new ByteArrayOutputStream();
	    	PdfWriter.getInstance(document, baos);
	    	document.open();
	    	document.newPage();
	    	
	    	document.add(tableLogo(req)); //Logos
	    	document.add(tableTitle()); 
	    	document.add(tableData(bean));
	    	if (document!=null)
	    		document.close(); //CERRANDO EL DOCUMENTO
	    	if(fallas==0)
	    	{
	    		res.setContentType("application/pdf");
	    		res.setContentLength(baos.size());
	    		ServletOutputStream out = res.getOutputStream();
	    		baos.writeTo(out);
	    		out.flush();
	    	} else
	    		res.sendRedirect("errorPagePoliza.jsp");
	    } catch (IllegalStateException ie) {
	    	Logger.log(Logger.ERROR, "En: " + ie.toString());
	    } catch (DocumentException de) {
	    	Logger.log(Logger.ERROR,"Error: " + de + de.getMessage());
	    } catch (Exception ex) {
	    	Logger.log(Logger.ERROR,"Error EXC : " + ex + ex.getMessage());
	    }
	}

	private Table tableTitle() 
	{
		try 
		{
		    Table table = new Table(1);
		    int H2widths[] = {100};
		    Cell cell;
		    Phrase p;
		    table.setPadding(1);
		    //table.setDefaultCellBorder(0);
		    table.setSpacing(0);
		    //table.setDefaultCellBorderWidth(0);
		    table.setBorder(0);
		    table.setWidths(H2widths);
		    table.setWidth(100);
		    p = new Phrase(15,"\n\n",A8n);
		    cell = new Cell(p);
		    cell.setBorder(0);
		    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell);
		    p = new Phrase(15,"JUSTIFICANTE DE PAGO",A8ns);
		    cell = new Cell(p);
		    cell.setBorder(0);
		    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell);
		    p = new Phrase(15,"\n\n",A8n);
		    cell = new Cell(p);
		    cell.setBorder(0);
		    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell);
		    return table;
		} catch (Exception e) {
		      Logger.log(Logger.ERROR,"Error en la creacion de Tabla1 PDF "+ e.toString());
		      fallas++;
		      return null;
		}
	}
	
	public Table tableData(OperacionBean oper)
	{
		 try 
		 {
			  Table table = new Table(2);
			  int h2widths[] = {15,35};
			  Cell cell;			  
			  
		      table.setPadding(1);
		      table.setSpacing(0);
		      table.setWidths(h2widths);
		      table.setWidth(50);
		      table.setAlignment(Element.ALIGN_CENTER);
		      
		      cell = new Cell(new Phrase(10, "Fecha activacion ", A8));
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      table.addCell(cell);

		      cell = new Cell(new Phrase(10, Parser.shDate(oper.getOperDB().getFechaActivacion()), A8));
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      table.addCell(cell);

		      cell = new Cell(new Phrase(10, "Hora ", A8));
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      table.addCell(cell);

		      cell = new Cell(new Phrase(10, Parser.shHour(oper.getOperDB().getFechaActivacion()), A8));
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      table.addCell(cell);
		      
		      cell = new Cell(new Phrase(10, "Estatus", A8));
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      table.addCell(cell);

		      cell = new Cell(new Phrase(10, "Vigente.", A8));
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      table.addCell(cell);
		      
		      cell = new Cell(new Phrase(10, "Tipo de operación", A8));
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      table.addCell(cell);
		      
		      cell = new Cell(new Phrase(10, "Apertura de crédito.", A8));
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      table.addCell(cell);

		      cell = new Cell(new Phrase(10, "Banco", A8));
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      table.addCell(cell);
		      
		      cell = new Cell(new Phrase(10, "BBVA Bancomer.", A8));
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      table.addCell(cell);

		      cell = new Cell(new Phrase(10, "Cuenta cargo", A8));
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      table.addCell(cell);
		      
		      cell = new Cell(new Phrase(10, "012180001547544172.", A8));
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      table.addCell(cell);

		      cell = new Cell(new Phrase(10, "Importe ", A8));
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      table.addCell(cell);
		      
		      cell = new Cell(new Phrase(10, oper.getSol().getOperBean().getAgencyCash(), A8));
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      table.addCell(cell);

		      cell = new Cell(new Phrase(10, "Cuenta abono: ", A8));
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      table.addCell(cell);
		      cell = new Cell(new Phrase(10, oper.getSol().getOperBean().getCtaProvAcc(1), A8));
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      table.addCell(cell);

		      cell = new Cell(new Phrase(10, "Referencia ", A8));
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      table.addCell(cell);
		      
		      cell = new Cell(new Phrase(10, oper.getOper().getNumeroContrato(), A8));
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      table.addCell(cell);

		      cell = new Cell(new Phrase(10, "\nBeneficiario\n", A8));
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      cell.setColspan(2);
		      table.addCell(cell);

		      
		      cell = new Cell(new Phrase(10, "Nombre", A8));
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      table.addCell(cell);
		      //oper.getTitular()
		      cell = new Cell(new Phrase(10, oper.getSol().getOperBean().getNomProvAcc(1), A8));
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      table.addCell(cell);		      

		      return table;
		 } catch (Exception e) {
		      Logger.log(Logger.ERROR,"Error en la creacion de tableData  PDF " + e);
		      return null;
		 }
	}
	private Table tableLogo(HttpServletRequest req) //Logos 
	{
		Table table = null;
	    try 
	    {
	    	table = new Table(1);
	    	//table.setDefaultCellBorder(0);
	    	table.setBorder(0);
	    	table.setWidth(100);
	    	Image jpg;
	    	Chunk ch;
	    	Phrase p;
	    	Cell cell = new Cell();
	    	cell.setBorder(0);
	    	jpg = Image.getInstance(DataHard.ADDSERV + "logo.gif");
	    	jpg.scalePercent(50);
	    	ch = new Chunk(jpg, 0, -5);
	    	p = new Phrase(10, "");
	    	p.add(ch);
	    	cell.add(p);
	    	table.addCell(cell);
	    } catch (Exception e) {
	    	Logger.log(Logger.ERROR, "Excepcion que eta ocurriendo por la imagen");
	    }
	    return table;
	}

	public ActivacionCenterService getActivaManejador() {
		return activaManejador;
	}

	public void setActivaManejador(ActivacionCenterService activaManejador) {
		this.activaManejador = activaManejador;
	}
}
