package finanmadrid.pdf.documentos;

import hildebrando.framework.logging.Logger;

import java.awt.Color;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;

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
import com.lowagie.text.HeaderFooter;
import com.lowagie.text.Image;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Phrase;
import com.lowagie.text.Rectangle;
import com.lowagie.text.Table;
import com.lowagie.text.pdf.PdfWriter;

import finanmadrid.beans.activacion.OperacionBean;
import finanmadrid.comun.dominio.DataHard;
import finanmadrid.comun.dominio.Mensajes;
import finanmadrid.comun.dominio.Str;
import finanmadrid.comun.dominio.decora.AmortizaDeco;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.consultas.AmortizacionManejador;
import finanmadrid.forms.consulta.TablaAmortizacionForm;
import finanmadrid.persistencia.ext.dao.CatTarifasExtDAO;
import finanmadrid.persistencia.ext.pojo.AmortizacionesExt;
import finanmadrid.persistencia.pojo.Amortizaciones;
import finanmadrid.persistencia.pojo.FmatfTBitComisionInteres;
import finanmadrid.persistencia.pojo.SqlAmortizaciones;

//@SuppressWarnings("unchecked")
public class AmortizaVigentePDF extends Action 
{
	private AmortizacionManejador tablaAmortizacionManejador = new AmortizacionManejador();
	private static final long serialVersionUID = 1L;
	private Font ef1,ef2, T7, T7n;
	private int falla;
	 /**
	  * Descripción: Método que inicializa las fuentes necesarias para imprimer el anexo
	  * @param pID int es el id_Oper de la tabla Operacion
	  * @return
	  */

	private void creaFuentes() 
	{
		try 
		{
			T7 = FontFactory.getFont(FontFactory.TIMES, 7, Font.NORMAL, new Color(0x00, 0x00, 0x00));
			T7n = FontFactory.getFont(FontFactory.TIMES_ROMAN, 7, Font.BOLD, new Color(0x00, 0x00, 0x00));
			ef1 = FontFactory.getFont(FontFactory.HELVETICA, 3, Font.NORMAL, new Color(0x00, 0x00, 0x00));
			ef2 = FontFactory.getFont(FontFactory.HELVETICA, 3, Font.NORMAL, new Color(0x00, 0x00, 0x00));
		} catch (Exception e) {
			Logger.log(Logger.ERROR,"error al inicializar fuentes" + e.toString());
			falla++;
	    }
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
	  
	public void ponLogo(Document document, HttpServletRequest req, TablaAmortizacionForm oper)throws Exception 
	{
		Image jpg;
		Chunk ch=null;
		Phrase p;
		HeaderFooter header;
		try
		{
			jpg = Image.getInstance( DataHard.ADDSERV + "logo3.gif" );
		    	
		    jpg.scalePercent(50);
		    ch = new Chunk(jpg, 0, -5);
		    p=new Phrase(10,"\n");
			p.add(ch);
		}catch(Exception e){
			Logger.log(Logger.ERROR,"Excepcion que eta ocurriendo por la imagen.");
			p=new Phrase(10,"\n");
		}
		
		p.add(new Phrase("  "+Mensajes.messages.getMessage("general.razon.social")+"                                                                                                    " +
			"\n\n                               Contrato N° "+ oper.getTxtContrato(), T7n));
		header = new HeaderFooter(p, false);
		header.setAlignment(Element.ALIGN_RIGHT);
		header.setBorder(0);
		document.setHeader(header);
	}


	  /**
	 * Descripción: Método que crea el encabezado del Anexo
	 * @param datos ArrayList contiene todos los datos que se obtubieron del p_anexo
	 * @param document Document es el Documento PDF en el cual se agregaran todos los componentes
	 * @param _req HttpServletRequest necesario para obtener la URL dinamica del sitio
	 * @return
	 */


	public void creaEncabezado(Document document, TablaAmortizacionForm amor) 
		throws DocumentException, ServletException, IOException, Exception 
	{
		Paragraph pr;
		pr= new Paragraph(10, "Nombre del Cliente: ",T7n);
		pr.add(new Phrase(10,amor.getTxtNombreCliente(),T7n));
		pr.setAlignment(Element.ALIGN_RIGHT);
		document.add(pr);
	
		Paragraph pf;
		pf= new Paragraph(10, "Fecha Firma: ",T7n);
		pf.add(new Phrase(10,amor.getFechaFirma(),T7n));
		pf.setAlignment(Element.ALIGN_RIGHT);
		document.add(pf);
	}
	

	   /**
	  * Descripción: Método que crea el PDF del anexo
	  * @param _req HttpServletRequest necesario para obtener la URL dinamica del sitio
	  * @param _res HttpServletResponse
	  * @return
	  */

	  public void generaRelacion(HttpServletRequest req, HttpServletResponse res) 
	  {
	    creaFuentes();
	    try
	    {
	        falla=0;
	        Document document = new Document();
	        ByteArrayOutputStream baos = new ByteArrayOutputStream();
	        PdfWriter.getInstance(document, baos);
	        TablaAmortizacionForm amor = new TablaAmortizacionForm();
	        if(req.getParameter("idOper") != null)
			{
	        	amor.setIdOper((String)req.getParameter("idOper"));
	        	amor.setIdProsOper((String)req.getParameter("idProsOper"));
			} 
	        //ARREGLAR_PARAMETRO
	        CatTarifasExtDAO catTarifasExtDAO = new CatTarifasExtDAO();
	        tablaAmortizacionManejador.cargarDatos(amor,catTarifasExtDAO.findByIdBitacoraComision(new Long(amor.getIdOper())),catTarifasExtDAO.findByIdSaldoComision(new Long(amor.getIdOper())));
	        ponLogo(document, req, amor);
	        document.open();
	        creaEncabezado(document,amor);	        
	        document.add(tablaAmortizacion(amor));	        
	        if(document!=null)
	           document.close(); //CERRANDO EL DOCUMENTO
	        if(falla==0){
	          res.setContentType("application/pdf");
	          res.setContentLength(baos.size());
	          ServletOutputStream out = res.getOutputStream();
	          baos.writeTo(out);
	          out.flush();
	        } else
	          res.sendRedirect("errorPage.jsp");
	    } catch (IllegalStateException ie) {
	    	Logger.log(Logger.ERROR,"En relrep1  : " + ie.toString());
	    	ie.printStackTrace();
	    	try{
	            res.sendRedirect("errorPage.jsp");
	    	} catch(Exception e){
	             Logger.log(Logger.ERROR,"ERROR  al intentar redireccionar a la pagina de Error : " + e.toString());
	    	}
	    } catch (DocumentException de) {
	       Logger.log(Logger.ERROR,"Error  : " + de + de.getMessage());
	       de.printStackTrace();
	       try{
	            res.sendRedirect("errorPage.jsp");
	       } catch(Exception e){
	            Logger.log(Logger.ERROR,"ERROR  al intentar redireccionar a la pagina de Error : " + e.toString());
	       }
	    } catch (Exception ex) {
	    	Logger.log(Logger.ERROR,"Error EXC : " + ex + ex.getMessage());
	    	ex.printStackTrace();
	    	try{
	    		res.sendRedirect("errorPage.jsp");
	    	} catch(Exception e){
	            Logger.log(Logger.ERROR,"ERROR  al intentar redireccioner a la pagina de Error : " + e.toString());
	        }
	    }
	  }

	  /**
	 * Descripción: Método que crea el PDF del anexo
	 * @param _req HttpServletRequest necesario para obtener la URL dinamica del sitio
	 * @param _res HttpServletResponse
	 * @return Table regresa el objeto tabla el cual contiene la tabla de amortizacion
	 */

	private Table tablaAmortizacion(TablaAmortizacionForm amor) 
	{
	    try 
	    {
	    	Table table = new Table(9);
	    	int H6widths[] = {10,15,10,10,10,10,10,15,15};
	    	Cell cell;
	    	table.setPadding(0);
	    	table.setSpacing(0);
	    	table.setBorderWidth(0);
	    	table.setWidths(H6widths);
	    	table.setWidth(100);
	    	cell=new Cell(new Phrase("Recibo", T7n));
	    	cell.setBorderWidth(0);
	    	cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	    	table.addCell(cell);
	    	cell=new Cell(new Phrase("Fecha Vencimiento", T7n));
	    	cell.setBorderWidth(0);
	    	cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	    	table.addCell(cell);
	    	cell=new Cell(new Phrase("Amortizacion", T7n));
	    	cell.setBorderWidth(0);
	    	cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	    	table.addCell(cell);
	    	cell=new Cell(new Phrase("Interes", T7n));
	    	cell.setBorderWidth(0);
	    	cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	    	table.addCell(cell);
	    	cell=new Cell(new Phrase("IVA", T7n));
	    	cell.setBorderWidth(0);
	    	cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	    	table.addCell(cell);
	    	cell=new Cell(new Phrase("Mensualidad", T7n));
	    	cell.setBorderWidth(0);
	    	cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	    	table.addCell(cell);
			cell=new Cell(new Phrase("Pago Nominal", T7n));
			cell.setBorderWidth(0);
	    	cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	    	table.addCell(cell);
	    	cell=new Cell(new Phrase("Pago Penalización", T7n)); 
	    	cell.setBorderWidth(0);
	    	cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	    	table.addCell(cell);
			cell=new Cell(new Phrase("Estatus Recibo", T7n));
			cell.setBorderWidth(0);
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	    	table.addCell(cell);
	    	
	    	CatTarifasExtDAO extDAO = new CatTarifasExtDAO();
	    	List<FmatfTBitComisionInteres> listaComision = extDAO.findByIdBitacoraComision(new Long(amor.getIdOper()));
	    	
	    	
	    	for (SqlAmortizaciones pago : amor.getLstTablaAmortiza()){
	    			cell=new Cell(new Phrase(10, pago.getId().getNumeroRecibo().toString(), T7));
		    		cell.setBorderWidth(0);
		    		cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			    	table.addCell(cell);	    		  
		    		
			    	cell=new Cell(new Phrase(10, Parser.shDate(AmortizaDeco.getExige(pago.getAmortizaciones())), T7));
		    		cell.setBorderWidth(0);
		    		cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			    	table.addCell(cell);
		    		
			    	cell=new Cell(new Phrase(10, Str.toMoneda(pago.getAmortizaciones().getAmortizacion()), T7));
		    		cell.setBorderWidth(0);
		    		cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			    	table.addCell(cell);
			    	
			    	Long contadorSinCoincidencias = SiafaConstantes.CERO_LONG;
			    	if(!listaComision.isEmpty()){
				    	 for (FmatfTBitComisionInteres element : listaComision) {
					    	if(element.getRecibo().equals(pago.getAmortizaciones().getNumeroRecibo())){
					    		cell=new Cell(new Phrase(10, Str.toMoneda(pago.getAmortizaciones().getInteres()+(element.getComision()==null?0.0:element.getComision())), T7));
					    		cell.setBorderWidth(0);
					    		cell.setHorizontalAlignment(Element.ALIGN_CENTER);
						    	table.addCell(cell);

				    			cell=new Cell(new Phrase(10, Str.toMoneda(pago.getAmortizaciones().getIva()+(element.getIva_comision()==null?0.0:element.getIva_comision())), T7));
					    		cell.setBorderWidth(0);
					    		cell.setHorizontalAlignment(Element.ALIGN_CENTER);
						    	table.addCell(cell);
						    	contadorSinCoincidencias++;
					    	}
				    	}
				    	if(contadorSinCoincidencias == SiafaConstantes.CERO_LONG){
				    		cell=new Cell(new Phrase(10, Str.toMoneda(pago.getAmortizaciones().getInteres()), T7));
				    		cell.setBorderWidth(0);
				    		cell.setHorizontalAlignment(Element.ALIGN_CENTER);
					    	table.addCell(cell);

			    			cell=new Cell(new Phrase(10, Str.toMoneda(pago.getAmortizaciones().getIva()), T7));
				    		cell.setBorderWidth(0);
				    		cell.setHorizontalAlignment(Element.ALIGN_CENTER);
					    	table.addCell(cell);
				    	}
				    	 
				    	 
			    	}else{
			    		cell=new Cell(new Phrase(10, Str.toMoneda(pago.getAmortizaciones().getInteres()), T7));
			    		cell.setBorderWidth(0);
			    		cell.setHorizontalAlignment(Element.ALIGN_CENTER);
				    	table.addCell(cell);

		    			cell=new Cell(new Phrase(10, Str.toMoneda(pago.getAmortizaciones().getIva()), T7));
			    		cell.setBorderWidth(0);
			    		cell.setHorizontalAlignment(Element.ALIGN_CENTER);
				    	table.addCell(cell);
			    	}

			    	
			    	cell=new Cell(new Phrase(10,pago.getLnkMensual(), T7));
		    		cell.setBorderWidth(0);
		    		cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			    	table.addCell(cell);
			    	
			    	cell=new Cell(new Phrase(10, pago.getLnkPago(), T7));
			    	cell.setBorderWidth(0);
			    	cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			    	table.addCell(cell);
			    	cell=new Cell(new Phrase(10, pago.getLnkMora(), T7));
			    	cell.setBorderWidth(0);
			    	cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			    	table.addCell(cell);
		    		cell=new Cell(new Phrase(10, pago.getLnkStatus(), T7));
		    		cell.setBorderWidth(0);
		    		cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    		table.addCell(cell);
		    		
	    		
	    	}	        
	    	cell=new Cell(new Phrase(3,"\n", ef1));
	    	cell.setColspan(8);
	    	table.addCell(cell);
	    	cell = new Cell();
	    	cell.setBorderWidth(0);
	    	table.addCell(cell);
	    	cell=new Cell(new Phrase("", T7n));
	    	cell.setBorderWidth(0);
	    	cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	    	table.addCell(cell);
	    	cell=new Cell(new Phrase("TOTALES", T7n));
	    	cell.setBorderWidth(0);
	    	cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	    	table.addCell(cell);
	    	cell.setBorderWidth(0);
	    	cell=new Cell(new Phrase(Parser.toFmtMoneda(amor.getDblAmortizacion()), T7));
	    	cell.setBorderWidth(0);
	    	cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	    	cell.setBorder(Rectangle.TOP);
	    	cell.setBorderWidth(1);
	    	cell.setBorderColor(new Color(0x00,0x00,0x00));
	    	table.addCell(cell);
	    	cell=new Cell(new Phrase(Parser.toFmtMoneda(amor.getDblInteres()), T7));
	    	cell.setBorderWidth(0);
	    	cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	    	cell.setBorder(Rectangle.TOP);
	    	cell.setBorderWidth(1);
	    	cell.setBorderColor(new Color(0x00,0x00,0x00));
	    	table.addCell(cell);
	    	cell=new Cell(new Phrase(Parser.toFmtMoneda(amor.getDblIva()), T7));
	    	cell.setBorderWidth(0);
	    	cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	    	cell.setBorder(Rectangle.TOP);
	    	cell.setBorderWidth(1);
	    	cell.setBorderColor(new Color(0x00,0x00,0x00));
	    	table.addCell(cell);
	    	cell=new Cell(new Phrase(Parser.toFmtMoneda(amor.getDblMensualidad()), T7));
	    	cell.setBorderWidth(0);
	    	cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	    	cell.setBorder(Rectangle.TOP);
	    	cell.setBorderWidth(1);
	    	cell.setBorderColor(new Color(0x00,0x00,0x00));
	    	table.addCell(cell);
	    	return table;
	    } catch (Exception e) {
	    	Logger.log(Logger.ERROR,"Error al crea lla tabla de Amortizacion PDF " + e.toString());
	    	falla++;
	    	return null;
	    }
	}
	
	public Table tablaAmortizacionExtra(OperacionBean amor) 
	{
	    try 
	    {
	      Table table = new Table(7);
	      int H6widths[] = { 10,10,10,10,10,10,10 };
	      Cell cell;
	      table.setPadding(0);
	      table.setSpacing(0);
	      table.setBorderWidth(0);
	      table.setWidths(H6widths);
	      table.setWidth(100);
	      cell=new Cell(new Phrase("Fecha de Pago", T7n));
	      cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	      cell.setBorderWidth(0);
	      table.addCell(cell);
	      cell=new Cell(new Phrase("Saldo Insoluto", T7n));
	      cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	      cell.setBorderWidth(0);
	      table.addCell(cell);
	      cell=new Cell(new Phrase("Amortización", T7n));
	      cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	      cell.setBorderWidth(0);
	      table.addCell(cell);
	      cell=new Cell(new Phrase("Interés", T7n));
	      cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	      cell.setBorderWidth(0);
	      table.addCell(cell);
	      cell=new Cell(new Phrase("IVA", T7n));
	      cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	      cell.setBorderWidth(0);
	      table.addCell(cell);
	      cell=new Cell(new Phrase("Extraordinario", T7n));
	      cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	      cell.setBorderWidth(0);
	      table.addCell(cell);
	      cell=new Cell(new Phrase("Mensualidad", T7n));
	      cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	      cell.setBorderWidth(0);
	      table.addCell(cell);
	      for (int i = 0; i < amor.getAmor().getAmortiza().size(); i++)
	      {
	    	  AmortizacionesExt pago = new AmortizacionesExt((Amortizaciones) amor.getAmor().getAmortiza().get(i));
	    		cell=new Cell(new Phrase(10, pago.getStrFechaInicio(), T7));
		    	cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			      cell.setBorderWidth(0);
		    	table.addCell(cell);	    		  
	    		cell=new Cell(new Phrase(10, pago.getMonInsoluto(), T7));
		    	cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			      cell.setBorderWidth(0);
		    	table.addCell(cell);
	    		cell=new Cell(new Phrase(10, pago.getMonAmortizacion(), T7));
		    	cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			      cell.setBorderWidth(0);
		    	table.addCell(cell);
	    		cell=new Cell(new Phrase(10, pago.getMonInteres(), T7));
		    	cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			      cell.setBorderWidth(0);
		    	table.addCell(cell);
	    		cell=new Cell(new Phrase(10, pago.getMonIva(), T7));
		    	cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			      cell.setBorderWidth(0);
		    	table.addCell(cell);
	    		cell=new Cell(new Phrase(10, pago.getMonExtra(), T7));
		    	cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			      cell.setBorderWidth(0);
		    	table.addCell(cell);
	    		cell=new Cell(new Phrase(10, pago.getMonMensual(), T7));
		    	cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			      cell.setBorderWidth(0);
		    	table.addCell(cell);
	      }
	        
	      cell=new Cell(new Phrase(3,"\n", ef2));
	      cell.setColspan(7);
	      cell.setBorderWidth(0);
	      table.addCell(cell);
	      cell = new Cell();
	      cell.setBorderWidth(0);
	      table.addCell(cell);
	      cell=new Cell(new Phrase("TOTALES", T7n));
	      cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	      cell.setBorderWidth(0);
	      table.addCell(cell);
	      cell=new Cell(new Phrase("", T7));
	      cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	      cell.setBorder(Rectangle.TOP);
	      cell.setBorderWidth(1);

	      cell=new Cell(new Phrase(Parser.toFmtMoneda(amor.getAmor().getTotalBy(1)), T7));
	      cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	      cell.setBorder(Rectangle.TOP);
	      cell.setBorderWidth(1);
	      cell.setBorderColor(new Color(0x00,0x00,0x00));
	      cell.setBorderWidth(0);
	      table.addCell(cell);
	      cell=new Cell(new Phrase(Parser.toFmtMoneda(amor.getAmor().getTotalBy(2)), T7));
	      cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	      cell.setBorder(Rectangle.TOP);
	      cell.setBorderWidth(1);
	      cell.setBorderColor(new Color(0x00,0x00,0x00));
	      cell.setBorderWidth(0);
	      table.addCell(cell);
	      cell=new Cell(new Phrase(Parser.toFmtMoneda(amor.getAmor().getTotalBy(3)), T7));
	      cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	      cell.setBorder(Rectangle.TOP);
	      cell.setBorderWidth(1);
	      cell.setBorderColor(new Color(0x00,0x00,0x00));
	      cell.setBorderWidth(0);
	      table.addCell(cell);
	      cell=new Cell(new Phrase(Parser.toFmtMoneda(amor.getAmor().getTotalBy(4)), T7));
	      cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	      cell.setBorder(Rectangle.TOP);
	      cell.setBorderWidth(1);
	      cell.setBorderColor(new Color(0x00,0x00,0x00));
	      cell.setBorderWidth(0);
	      table.addCell(cell);

	      cell=new Cell(new Phrase(Parser.toFmtMoneda(amor.getAmor().getTotalBy(5)), T7));
	      cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	      cell.setBorder(Rectangle.TOP);
	      cell.setBorderWidth(1);
	      cell.setBorderColor(new Color(0x00,0x00,0x00));
	      cell.setBorderWidth(0);
	      table.addCell(cell);
	      return table;
	    } catch (Exception e) {
	      Logger.log(Logger.ERROR,"Error al crea lla tabla de Amortizacion PDF " + e.toString());
	      falla++;
	      return null;
	    }
	}

}
