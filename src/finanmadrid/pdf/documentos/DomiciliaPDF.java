package finanmadrid.pdf.documentos;

import hildebrando.framework.logging.Logger;

import java.awt.Color;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Calendar;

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
import com.lowagie.text.Paragraph;
import com.lowagie.text.Phrase;
import com.lowagie.text.Table;
import com.lowagie.text.pdf.PdfWriter;

import finanmadrid.beans.activacion.OperacionBean;
import finanmadrid.comun.dominio.DataHard;
import finanmadrid.comun.dominio.Mensajes;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.activacion.ActivacionCenterService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.pdf.comun.ComunItems;

public class DomiciliaPDF extends Action{
	private ActivacionCenterService activaManejador;

	private static final long serialVersionUID = 1L;
	private Font A8, A8ns, A8n, space,pagina; 
	private int fallas;
	   /**
	  * Descripción: Método que inicializa las fuentes necesarias para la Poliza
	  * @return
	  *   */
	private void creaFuentes(HttpServletRequest _req) 
	{
		try 
	    {
			pagina = FontFactory.getFont(FontFactory.HELVETICA, 12, Font.BOLD, new Color(0x00, 0x00, 0x00));
			space = FontFactory.getFont(FontFactory.HELVETICA, 5, Font.NORMAL, new Color(0x00, 0x00, 0x00));
			A8  = FontFactory.getFont(FontFactory.HELVETICA, 10, Font.NORMAL, new Color(0x00, 0x00, 0x00));
			A8n = FontFactory.getFont(FontFactory.HELVETICA, 10, Font.BOLD, new Color(0x00, 0x00, 0x00));
			A8ns = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12, Font.UNDERLINE, new Color(0x00, 0x00, 0x00));
	    } catch (Exception e) {
	    	Logger.log(Logger.ERROR, getClass().getName() + " Error:creaFuentes "+ e.toString());
	    	fallas++;
	    }
	}

	public DomiciliaPDF() {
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
	        OperacionBean bean = activaManejador.prntOpera(Parser.mkLong(req.getParameter("idOper"))); //(OperacionBean) session.getAttribute("bean");
	    	Document document = new Document();
	    	ByteArrayOutputStream baos = new ByteArrayOutputStream();
	    	PdfWriter.getInstance(document, baos);
	    	document.open();
	    	document.newPage();
	    	document.add(tablaNumeracionHojas());
	    	document.add(tableLogo(req)); //Logos
	    	document.add(tableTitle()); 
	    	document.add(tableTxTitle(bean));
	    	document.add(tableData(bean));
	    	document.add(tableClauses());
	    	document.add(tableClose(bean));
	    	if (document!=null)
	    		document.close(); //CERRANDO EL DOCUMENTO
	    	if(fallas==0)
	    	{
	    		res.setContentType("application/pdf");
	    		res.setContentLength(baos.size());
	    		ServletOutputStream out = res.getOutputStream();
	    		baos.writeTo(out);
	    		out.flush();
	    	} else {
	    		res.sendRedirect("errorPagePoliza.jsp");
	    	}
	    } catch (IllegalStateException ie) {
	    	Logger.log(Logger.ERROR, getClass().getName() + " Error:generaRelacionEdo " + ie.toString());
	    } catch (DocumentException de) {
	    	Logger.log(Logger.ERROR, getClass().getName() + " Error:generaRelacionDOC " + de + de.getMessage());
	    } catch (Exception ex) {
	    	Logger.log(Logger.ERROR,getClass().getName() + " Error:generaRelacion " + ex.getMessage());
	    }
	}

	private Paragraph tableTitle() 
	{
		try 
		{
			Paragraph para = new Paragraph();
			para.add(ComunItems.setSpace(15, A8));
			para.add(new Paragraph(new Phrase(15,"AUTORIZACIÓN PARA DOMICILIAR EL PAGO EN CUENTA CLABE",A8ns)));
		    para.add(ComunItems.setNSpaces(2, A8));
		    para.setAlignment(Element.ALIGN_CENTER);
		    return para;
		} catch (Exception e) {
		      Logger.log(Logger.ERROR, getClass().getName() + " Error:tableTitle "+ e.toString());
		      fallas++;
		      return null;
		}
	}

	private Paragraph tableTxTitle(OperacionBean dom) 
	{
		try {
			Paragraph para = new Paragraph();

		    Calendar cal = Calendar.getInstance();
		    cal.setTime(dom.getOperDB().getFechaFirma());
		    para.add(new Paragraph(new Phrase(17,
		    	"\n"+Mensajes.messages.getMessage("general.direccion.fiscal")+" a los " + cal.get(Calendar.DAY_OF_MONTH) + " días del mes de " + 
		    	Parser.strMonth(cal.get(Calendar.MONTH)) + " de "  + cal.get(Calendar.YEAR) ,A8)));
		    para.add(ComunItems.setSpace(15,space));
		    para.add(new Paragraph(new Phrase(17, "Solicito que se domicilie el pago del servicio materia de esta autorización con base en la " +
		    	"información que a continuación se indica:", A8)));
		    para.add(ComunItems.setSpace(15,space));
		    para.setAlignment(Element.ALIGN_JUSTIFIED);
		    return para;
		} catch (Exception e) {
		      Logger.log(Logger.ERROR, getClass().getName() + " Error:tableTxTitle "+ e.toString());
		      fallas++;
		      return null;
		}
	}
	
	private Paragraph tableClauses()
	{
		try 
		{
			Paragraph para = new Paragraph();
			para.add(new Paragraph(new Phrase(30, "Estoy enterado de que en cualquier momento podré pedir al banco que me lleva la " +
				"cuenta, que cancele sin costo a mi cargo la Domiciliación solicitada.",A8)));
			para.add(ComunItems.setSpace(15,space));
			para.setAlignment(Element.ALIGN_JUSTIFIED);
			return para;
		} catch (Exception e) {
		      Logger.log(Logger.ERROR, getClass().getName() + " Error:tableClose "+ e.toString());
		      fallas++;
		      return null;
		}
	}

	private Paragraph tableClose(OperacionBean dom)
	{
		try 
		{
			Paragraph para = new Paragraph();
			para.add(new Paragraph(new Phrase(60,"\n\n\n\n\nAtentamente.",A8)));
			para.add(ComunItems.setNSpaces(5, A8));
			para.add(new Paragraph(new Phrase(17,"Fdo: " + dom.getTitular(),A8)));
			para.setAlignment(Element.ALIGN_CENTER);
			return para;
			
		} catch (Exception e) {
		      Logger.log(Logger.ERROR, getClass().getName() + " Error:tableClose "+ e.toString());
		      fallas++;
		      return null;
		}
	}
	
	private Paragraph tableData(OperacionBean dom)
	{
		Paragraph para = new Paragraph();
		Paragraph p = new Paragraph(new Phrase(30,"Proveedor: ", A8n));
		p.add(new Phrase(30, ""+Mensajes.messages.getMessage("general.razon.social")+"",A8));
		para.add(p);
		para.add(ComunItems.setSpace(5,space));
		p = new Paragraph(new Phrase(30,"Servicio a domiciliar: ", A8n));
		p.add(new Phrase(30, "Mensualidad de préstamo automotriz",A8));
		para.add(p);
		para.add(ComunItems.setSpace(5,space));
		p = new Paragraph(new Phrase(30,"Duración del periodo de facturación: ", A8n));
		p.add(new Phrase(30, 
			dom.getSol().getOperBean().getCot().getPlazo() + " pagos mensuales comprendidos desde " + dom.getAmor().getVence("hasta"),A8));
		para.add(p);
		para.add(ComunItems.setSpace(5,space));
		p = new Paragraph(new Phrase(30,"Banco de la cuenta: ", A8n));
		p.add(new Phrase(30, dom.getSol().getOperBean().getCot().getBanco(),A8));
		para.add(p);
		para.add(ComunItems.setSpace(5,space));
		p = new Paragraph(new Phrase(30,"Clabe Bancaria Estandarizada de la Cuenta: ", A8n));
		p.add(new Phrase(30, dom.getSol().getOperBean().getCot().getNumCuenta(),A8));
		para.add(p);
		para.add(ComunItems.setSpace(5,space));
		p = new Paragraph(new Phrase(30,"Número de Identificación de contrato: ", A8n));
		p.add(new Phrase(30, dom.getOper().getNumeroContrato(),A8));
		para.add(p);
		para.add(ComunItems.setSpace(15,space));
		return para;
	}
	
	private Table tableLogo(HttpServletRequest req) //Logos 
	{
		Table table = null;
	    try 
	    {
	    	table = new Table(1);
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
	    	Logger.log(Logger.ERROR, getClass().getName() + " Error:tableLogo "+ e.toString());
	    }
	    return table;
	}
	
	public Paragraph tablaNumeracionHojas()throws FinanMadridException{
		try {
			Paragraph para = new Paragraph();
			para.add(new Phrase("" ,pagina));
			Paragraph pp = new Paragraph(new Phrase(" ", pagina));
			para.setAlignment(Element.ALIGN_RIGHT);
			para.add(pp);
			return para;
		
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en tablaNumeracionHojas.");
		}
	}

	public ActivacionCenterService getActivaManejador() {
		return activaManejador;
	}

	public void setActivaManejador(ActivacionCenterService activaManejador) {
		this.activaManejador = activaManejador;
	}
}