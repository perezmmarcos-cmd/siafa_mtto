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
import finanmadrid.beans.apertura.solicitud.fisica.BeneficiarioBean;
import finanmadrid.comun.dominio.DataHard;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.activacion.ActivacionCenterService;

public class PayPDF extends Action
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
			A6  = FontFactory.getFont(FontFactory.HELVETICA, 6, Font.NORMAL, new Color(0x00, 0x00, 0x00));
			A6n = FontFactory.getFont(FontFactory.HELVETICA, 6, Font.BOLD, new Color(0x00, 0x00, 0x00));
			A8  = FontFactory.getFont(FontFactory.HELVETICA, 8, Font.NORMAL, new Color(0x00, 0x00, 0x00));
			A8n = FontFactory.getFont(FontFactory.HELVETICA, 8, Font.BOLD, new Color(0x00, 0x00, 0x00));
			A8s = FontFactory.getFont(FontFactory.HELVETICA, 8, Font.UNDERLINE, new Color(0x00, 0x00, 0x00));
			A8ns = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 8, Font.UNDERLINE, new Color(0x00, 0x00, 0x00));
	    } catch (Exception e) {
	    	Logger.log(Logger.ERROR,"error al inicializar fuentes "+ e.toString());
	    	fallas++;
	    }
	}

	public PayPDF() {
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
	    	 
	        OperacionBean oper = activaManejador.mkOpera(Parser.mkLong(req.getParameter("idOper"))); //(OperacionBean) session.getAttribute("bean");
	        if(oper == null)
	        {
	        	res.sendRedirect("errorPage.jsp");
		        Logger.log(Logger.ERROR,"error al intentar obtener los datos del SP Anexo");
		        return;
	        }
	        
	    	Document document = new Document();
	    	ByteArrayOutputStream baos = new ByteArrayOutputStream();
	    	PdfWriter.getInstance(document, baos);
	    	document.open();
	    	document.newPage();
	    	
	    	document.add(tableLogo(req)); //Logos
	    	document.add(tableTitle());
	    	document.add(tableText(oper));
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
	
	private Table tableText(OperacionBean oper) 
	{
		try {
	
		    Table table = new Table(2);
		    int H2widths[] = {50,50};
		    Cell cell;
		    Phrase p;
		    table.setPadding(1);
		    //table.setDefaultCellBorder(0);
		    table.setSpacing(0);
		    //table.setDefaultCellBorderWidth(0);
		    table.setBorder(0);
		    table.setWidths(H2widths);
		    table.setWidth(100);
		    
		    p = new Phrase(15,"Fecha:",A8);
		    cell = new Cell(p);
		    cell.setBorder(0);
		    cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    table.addCell(cell);
		    p = new Phrase(15, Parser.shDate(oper.getOperDB().getFechaFirma()),A8);
		    cell = new Cell(p);
		    cell.setBorder(0);
		    cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    table.addCell(cell);
		    p = new Phrase(15,"Hora:",A8);
		    cell = new Cell(p);
		    cell.setBorder(0);
		    cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    table.addCell(cell);
		    p = new Phrase(15,Parser.shHour(oper.getOperDB().getFechaFirma()),A8);
		    cell = new Cell(p);
		    cell.setBorder(0);
		    cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    table.addCell(cell);
		    p = new Phrase(15,"Estado:",A8);
		    cell = new Cell(p);
		    cell.setBorder(0);
		    cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    table.addCell(cell);		    
		    p = new Phrase(15,"Huixquilucan, Estado de México",A8);
		    cell = new Cell(p);
		    cell.setBorder(0);
		    cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    table.addCell(cell);
		    p = new Phrase(15,"Tipo de Operación:",A8);
		    cell = new Cell(p);
		    cell.setBorder(0);
		    cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    table.addCell(cell);		    
		    p = new Phrase(15,"Apertura de Crédito",A8);
		    cell = new Cell(p);
		    cell.setBorder(0);
		    cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    table.addCell(cell);
		    p = new Phrase(15,"Banco:",A8);
		    cell = new Cell(p);
		    cell.setBorder(0);
		    cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    table.addCell(cell);		    
		    p = new Phrase(15,"BBVA Bancomer",A8);
		    cell = new Cell(p);
		    cell.setBorder(0);
		    cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    table.addCell(cell);
		    p = new Phrase(15,"Cuenta Cargo:",A8);
		    cell = new Cell(p);
		    cell.setBorder(0);
		    cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    table.addCell(cell);		    
		    p = new Phrase(15,"012180001547544172",A8);
		    cell = new Cell(p);
		    cell.setBorder(0);
		    cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    table.addCell(cell);
		    p = new Phrase(15,"Importe:",A8);
		    cell = new Cell(p);
		    cell.setBorder(0);
		    cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    table.addCell(cell);		    
		    p = new Phrase(15,Parser.toFmtMoneda(oper.getFinan(0)),A8);
		    cell = new Cell(p);
		    cell.setBorder(0);
		    cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    table.addCell(cell);
		    p = new Phrase(15,"Cuanta Cargo:",A8);
		    cell = new Cell(p);
		    cell.setBorder(0);
		    cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    table.addCell(cell);		    		    
		    p = new Phrase(15,oper.getSol().getOperBean().getCot().getNumCuenta(),A8);
		    cell = new Cell(p);
		    cell.setBorder(0);
		    cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    table.addCell(cell);
		    p = new Phrase(15,"Referencia:",A8);
		    cell = new Cell(p);
		    cell.setBorder(0);
		    cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    table.addCell(cell);		    
		    p = new Phrase(15,oper.getOper().getReferenciaUnica(),A8);
		    cell = new Cell(p);
		    cell.setBorder(0);
		    cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    table.addCell(cell);
		    if(oper.getSol().getSolFisBean().getBenes() != null && oper.getSol().getSolFisBean().getBenes().size() > 0)
		    {
		    	BeneficiarioBean bene = (BeneficiarioBean) oper.getSol().getSolFisBean().getBenes().get(0);
		    	p = new Phrase(15,"BENEFICIARIO",A8);
			    cell = new Cell(p);
			    cell.setBorder(0);
			    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			    cell.setColspan(2);
			    table.addCell(cell);		    
			    p = new Phrase(15,"Nombre:",A8);
			    cell = new Cell(p);
			    cell.setBorder(0);
			    cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			    table.addCell(cell);		    
			    p = new Phrase(15,bene.getBene().getName(),A8);
			    cell = new Cell(p);
			    cell.setBorder(0);
			    cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			    table.addCell(cell);	
		    }
		    return table;
		} catch (Exception e) {
		      Logger.log(Logger.ERROR,"Error en la creacion de Tabla1 PDF "+ e.toString());
		      fallas++;
		      return null;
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
		    p = new Phrase(15,"Justificante de Pago",A8ns);
		    cell = new Cell(p);
		    cell.setBorder(0);
		    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell);
		    p = new Phrase(15,"\n\n",A8);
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
