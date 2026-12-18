package finanmadrid.pdf.documentos;

import hildebrando.framework.logging.Logger;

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
import finanmadrid.beans.activacion.OperacionBean;
import finanmadrid.comun.dominio.DataHard;
import finanmadrid.comun.dominio.Mensajes;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.activacion.ActivaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.Cotizaciones;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;

public class WelcomePDF extends SiafaAction
{
	private static final long serialVersionUID = 1L;
	private Font tit, A8, A8n, pagina;
	public int fallas;
	   /**
	  * Descripción: Método que inicializa las fuentes necesarias para la Poliza
	  * @return
	  *   */
	private void creaFuentes() 
	{
		try 
	    {
			pagina = FontFactory.getFont(FontFactory.HELVETICA, 12, Font.BOLD, new Color(0x00, 0x00, 0x00));
			tit = FontFactory.getFont(FontFactory.HELVETICA, 20, Font.BOLD, new Color(0x00, 0x00, 0x00));
			A8  = FontFactory.getFont(FontFactory.HELVETICA, 11, Font.NORMAL, new Color(0x00, 0x00, 0x00));	   
			A8n  = FontFactory.getFont(FontFactory.HELVETICA, 11, Font.BOLD, new Color(0x00, 0x00, 0x00));	   
			
		} catch (Exception e) {
	    	Logger.log(Logger.ERROR,"error al inicializar fuentes "+ e.toString());
	    	fallas++;
	    }
	}

	public WelcomePDF() {
	}

	public ActionForward init(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		try {
			generaRelacion(request, response);
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error init en carta de Bienvenida.");
		}
		return null;
	}
	
	  /**
	 * Descripción: Método que crea el PDF del Recibo
	 * @param _req HttpServletRequest necesario para obtener la URL dinamica del sitio
	 * @param _res HttpServletResponse
	 * @return
	 */
	private void generaRelacion(HttpServletRequest req, HttpServletResponse res){
		creaFuentes();
	    fallas=0;
	    try 
	    {
	    	ActivaManejador handler = new ActivaManejador(); 
	        OperacionBean oper = handler.prntOpera(Parser.mkLong(req.getParameter("idOper"))); 
	        if(oper == null)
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
	    	document.add(tablaNumeracionHojas(oper));
	    	document.add(obtenerLogoBienvenida(req));
	    	document.add(obtenerFechaFirma(oper));
		    document.add(obtenerPresente(oper));
	    	document.add(obtenerPresenteCarta(oper));
	    	
	    	document.add(tablaInformacionCliente(oper));
	    	document.add(obtenerSaludo(oper));
	    	document.add(obtenerAtentamente(oper));
	    	
	    	if (document!=null)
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

	private Paragraph obtenerLogoBienvenida(HttpServletRequest req)throws FinanMadridException{
		Paragraph para = new Paragraph(new Phrase(25,"",tit));
		para.add("");
		try{
		para.setAlignment(Element.ALIGN_LEFT);
    	Image jpg;
    	Chunk ch;
    	jpg = Image.getInstance(DataHard.ADDSERV + "logo.gif");
    	jpg.scalePercent(60);
    	ch = new Chunk(jpg, 0, -10);
    	para.add("\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t" +
    			"\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\tBIENVENIDO!!!");
    	para.add(ch);
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en obtenerLogoBienvenida.");
		}
		return para;
	}
	
	
	private Paragraph obtenerFechaFirma(OperacionBean oper)throws FinanMadridException{
		try {
			Paragraph para = new Paragraph();
			para.add(new Phrase(25, "Fecha " + Parser.shDate(oper.getOperDB().getFechaFirma()),A8));
			para.setAlignment(Element.ALIGN_RIGHT);
			return para;			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en obtenerFechaFirma.");
		}
	}
	
	private Paragraph obtenerPresente(OperacionBean oper)throws FinanMadridException{
		try {
			Paragraph para = new Paragraph();
			para.add(new Phrase(25,"PRESENTE.",A8n));
			
			if(oper.getSol().getSolFisBean() != null){
				
				if("MASCULINO".equals(oper.getSol().getSolFisBean().getTitularBean().getPFis().getSexo())){
					para.add(new Phrase(25,"\nEstimado Sr. " + oper.getTitular() ,A8));
					
				}else if("FEMENINO".equals(oper.getSol().getSolFisBean().getTitularBean().getPFis().getSexo())){
					para.add(new Phrase(25,"\nEstimada Srita. " + oper.getTitular() ,A8));
				}
			
			}else if(oper.getSol().getSolMorBean() != null){
				para.add(new Phrase(25,"\n" + oper.getTitular() ,A8));
			}
			
			para.add(new Phrase(25,"\nGracias por su preferencia. ",A8n));
			para.setAlignment(Element.ALIGN_LEFT);
			return para;			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en obtenerPresente.");
		}

	}
	
	private Paragraph obtenerPresenteCarta(OperacionBean oper)throws FinanMadridException{
		try {
			Paragraph para = new Paragraph();
			para.add(new Phrase(25,"\nEn la presente carta detallamos los puntos más relevantes a considerar de su contrato de Crédito Automotriz.",A8n));
			para.setAlignment(Element.ALIGN_CENTER);
			return para;			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en obtenerPresenteCarta.");
		}

	}
	
	
	private Table tablaInformacionCliente(OperacionBean oper)throws FinanMadridException{
		try 
		{
		      Table table = new Table(2);
		      int H2widths[] = {50,50};

		      Cell cell;
		      Phrase p;
		      table.setPadding(1);
		      table.setSpacing(0);
		      table.setWidths(H2widths);
		      table.setWidth(100);
		     
		      p = new Phrase(8, "\n\nNúmero de Contrato\n\n",A8);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      table.addCell(cell);
		      
		      p = new Phrase(8, "\n\n"+oper.getOper().getNumeroContrato()+"\n\n" , A8);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      table.addCell(cell);
		      
		      p = new Phrase(8, "\n\nAgencia\n\n",A8);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      table.addCell(cell);
		      
		      p = new Phrase(8, "\n\n"+((oper.getAgencia()==null)?"":oper.getAgencia())+"\n\n" , A8);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      table.addCell(cell);
		      
		      p = new Phrase(8, "\n\nAuto\n\n",A8);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      table.addCell(cell);
		      
		      String modelo = oper.getSol().getOperBean().getVehi().getModelo();
		      if(modelo.length() > 27L){
		    	  modelo = modelo.substring(0, 27);
		      }
		      
		      p = new Phrase(8, "\nMarca: "+oper.getSol().getOperBean().getVehi().getMarca()+"\n\nModelo: "+modelo+"\n\nAño: "+oper.getSol().getOperBean().getVehi().getAnio()+"\n" , A8);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      table.addCell(cell);
		      
		      p = new Phrase(8, "\nValor Factura\n\n",A8);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      table.addCell(cell);
		      
		      p = new Phrase(8, "\n"+oper.getSol().getOperBean().getCot().getValorVehiculo()+"\n\n" , A8);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      table.addCell(cell);
		      
		      p = new Phrase(8, "\nEnganche\n\n",A8);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      table.addCell(cell);
		      
		      p = new Phrase(8, "\n"+oper.getSol().getOperBean().getCot().getEnganche()+" ("+oper.getSol().getOperBean().getCot().getEnganchePer()+"%)\n\n" , A8);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      table.addCell(cell);
		      
	    	  p = new Phrase(8, "\n\nMensualidad\n\n",A8);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      table.addCell(cell);
		      
		       VwProsVehiculoCotizacion vw = (VwProsVehiculoCotizacion) getSiafaManejador().findUniqueByProperties(VwProsVehiculoCotizacion.class, "prospectoOperaciones.idProsOper = ? ", oper.getProsOper().getIdProsOper());
		       Cotizaciones coti = (Cotizaciones) getSiafaManejador().findUniqueByProperties(Cotizaciones.class, "idCotizacion = ? ", vw.getCotizaciones().getIdCotizacion());

		      
		      p = new Phrase(8, "\n"+coti.getMensualidad()==null?"":"\n\n"+Parser.toMoneda(coti.getMensualidad())+"\n\n" , A8);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      table.addCell(cell);
		      
		      p = new Phrase(8, "\nPlazo del Crédito\n\n",A8);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      table.addCell(cell);
		      
		      p = new Phrase(8, "\n"+oper.getSol().getOperBean().getCot().getPlazo()+" meses\n\n" , A8);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      table.addCell(cell);
		      
		      p = new Phrase(8, "\n\nCuenta Domiciliada\n\n",A8);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      table.addCell(cell);
		      
		      p = new Phrase(8, "\n\n"+((oper.getSol().getOperBean().getCot()==null)?"":oper.getSol().getOperBean().getCot().getNumCuenta())+"\n\n" , A8);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      table.addCell(cell);
		      
		      p = new Phrase(8, "\nFecha Limite de Pago \n\n",A8);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      table.addCell(cell);
		      
		      p = new Phrase(8, "\n"+"Los días 1º de cada mes"+"\n\n" , A8);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      table.addCell(cell);
		      
		      
		      p = new Phrase(8, "\n\nPago Anticipado \n\n",A8);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      table.addCell(cell);
		      
		      p = new Phrase(8, "\n\n"+"No hay penalización"+"\n\n" , A8);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      table.addCell(cell);
		      
		      p = new Phrase(8, "\nServicio a Cliente\n\n",A8);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      table.addCell(cell);
		      
		      p = new Phrase(8, "\nCiudad de México y área Metropolitana:\n\n   11-00-24-00\n"+
		    		  "\nDel Interior de la República 01-800-388-80-80\n"+
						"\nE-mail: atencionaclientes@finanmadrid.com.mx\n "+
						"\nArea de Cobranza: cobranza@finanmadrid.com.mx\n "+
							
						"\n\n", A8);
		     cell = new Cell(p);
		     cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		     table.addCell(cell);
		     
//		    p = new Phrase(8, "\nDesignación del bien en garantía objeto de este\n\ncontrato en caso de Fallecimiento.\n\n",A8);
//		    cell = new Cell(p);
//		    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
//		    table.addCell(cell);
//		      
//		    p = new Phrase(8, "\nEl solicitante manifiesta en caso de fallecimiento\n"+
//						"\n dejar como beneficiario a:\n\n\n\n"+
//						"\n", A8);
//		    cell = new Cell(p);
//		    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
//		    table.addCell(cell);
		    		    
		    return table;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en tablaInformacionCliente.");
		}
	}
	
	private Paragraph obtenerSaludo(OperacionBean oper)throws FinanMadridException{
		try {
			Paragraph para = new Paragraph();
			para.setAlignment(Element.ALIGN_LEFT);
			para.add(new Phrase(25,"\nSin más por el momento, reciba un cordial saludo\n\n\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t ______________________________" +
								   "\n\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\tEL CLIENTE" ,A8));
			
			return para;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en obtenerSaludo.");
		}

	}
	
	private Paragraph obtenerAtentamente(OperacionBean oper)throws FinanMadridException{
		try {
			Paragraph para = new Paragraph();
			para.setAlignment(Element.ALIGN_CENTER);
			para.add(new Phrase(25,"\nAtentamente,\n"+Mensajes.messages.getMessage("general.razon.social")+"" ,A8n));
			return para;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en obtenerAtentamente.");
		}


	}
	

	public Paragraph tablaNumeracionHojas(OperacionBean oper)throws FinanMadridException{
		try {
			
			Paragraph para = new Paragraph();
			para.add(new Phrase("" ,pagina));
			Paragraph pp =null;
			if("S".equals(oper.getTPerson())){
				pp = new Paragraph(new Phrase("Pag 1-17 ", pagina));
			}else {
				pp = new Paragraph(new Phrase("Pag 1-16 ", pagina));
							
			}
			
			para.setAlignment(Element.ALIGN_RIGHT);
			para.add(pp);
			return para;
		
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en tablaNumeracionHojas.");
		}
	}
	
	
}