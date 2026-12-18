///================================================================================
///	Hildebrando Software Factory
///	http://www.hildebrando.com.mx
///
///	SolicitudBuroMoralPDF
///
///================================================================================
///	2009 Hildebrando Software Factory
///================================================================================
/// Historia:
/// 17/06/2009 Se modifica método tablaFirmas(). EL.
///  
///================================================================================

package finanmadrid.pdf.buro;

import finanmadrid.beans.apertura.solicitud.moral.MoralBean;
import finanmadrid.beans.solicitud.AccTelefonable;
import finanmadrid.comun.dominio.DataHard;
import finanmadrid.comun.dominio.Mensajes;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.persistencia.DAO.ProspectoOperacionesDAO;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import hildebrando.framework.logging.Logger;

import java.awt.Color;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Date;

import javax.servlet.ServletException;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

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

public class SolicitudBuroMoralPDF extends HttpServlet 
{
	private static final long serialVersionUID = 1L;  
	private static Font A9, A9n, A10, A12n;
	private int falla = 0;
	  
	public void creaFuentes(HttpServletRequest _req) 
	{
	    try 
	    {
	        A9 = FontFactory.getFont(FontFactory.HELVETICA, 9, Font.NORMAL, new Color(0x00, 0x00, 0x00));
	        A9n = FontFactory.getFont(FontFactory.HELVETICA, 9, Font.BOLD, new Color(0x00, 0x00, 0x00));
	        A12n = FontFactory.getFont(FontFactory.HELVETICA, 10, Font.NORMAL, new Color(0x00, 0x00, 0x00));
	        A10 = FontFactory.getFont(FontFactory.HELVETICA, 10, Font.NORMAL, new Color(0x00, 0x00, 0x00));
	    } catch (Exception e) {
	    	Logger.log(Logger.ERROR, "error al inicializar fuentes" + e.toString());
	    }
	}

	public Cell cell;
	public Paragraph p1, p2;
	public Phrase pr;
	public Chunk ch;
	public String tipoCliente;
	public String tipoAval;

	public SolicitudBuroMoralPDF() 
	{
	}

	public void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException 
	{
	    doPost(req, res);
	}

	public void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException 
	{
	    req.getContextPath();
	    falla = 0;
	    generaRelacion(req, res);
	}

	public void generaRelacion(HttpServletRequest _req, HttpServletResponse res) 
	{
	    creaFuentes(_req);
	    try {
	    	falla=0;
	      Document document = new Document();
	      ByteArrayOutputStream baos = new ByteArrayOutputStream();
	      PdfWriter.getInstance(document, baos);
	      HttpSession session = _req.getSession(false);
	      MoralBean bean = (MoralBean) session.getAttribute("solOpera"); 
	      
	      document.open();
	      informacion(_req, document, bean);

	      if (document != null) {
	        document.close();
	      }

	      if (falla == 0) {
	        res.setContentType("application/pdf");
	        res.setContentLength(baos.size());
	        ServletOutputStream out = res.getOutputStream();
	        baos.writeTo(out);
	        out.flush();
	      } else {
	        res.sendRedirect("errorPage.jsp");
	      }
	    }
	    catch (IllegalStateException ie) {
	      Logger.log(Logger.ERROR, "En relrep1  : " + ie.toString());
	      ie.printStackTrace();
	      try {
	        res.sendRedirect("errorPage.jsp");
	      } catch (Exception e) {
	        Logger.log(Logger.ERROR, "ERROR  al intentar redireccionar a la pagina de Error : " + e.toString());
	      }

	    }
	    catch (DocumentException de) {
	      Logger.log(Logger.ERROR, "Error  : " + de + de.getMessage());
	      de.printStackTrace();
	      try {
	        res.sendRedirect("errorPage.jsp");
	      } catch (Exception e) {
	        Logger.log(Logger.ERROR, "ERROR  al intentar redireccionar a la pagina de Error : " + e.toString());
	      }

	    }
	    catch (Exception ex) {
	      Logger.log(Logger.ERROR, "Error EXC : " + ex + ex.getMessage());
	      ex.printStackTrace();
	      try {
	        res.sendRedirect("errorPage.jsp");
	      } catch (Exception e) {
	        Logger.log(Logger.ERROR,"ERROR  al intentar redireccionar a la pagina de Error : " + e.toString());
	      }
	    }

	}

	// ARMA LA ESTRUCTURA DE LA INFORMACION DEL DOCUMENTO
	public void informacion(HttpServletRequest req, Document document, MoralBean bean) throws Exception 
	{
	    document.newPage();
	    document.add(tablaEncabezado(req)); 
	    document.add(tablaLeyenda());
	    document.add(tablaDatos(bean));
	    
	      Long idProsOper = 0L;
	      if(!bean.getAccTeles().isEmpty()){
	    	  for (AccTelefonable element : bean.getAccTeles()) {
	    		  idProsOper = element.getMap().getId().getProspectoOperaciones().getIdProsOper();
			}
	      }

	      ProspectoOperacionesDAO prospectoOperacionesDao  = new ProspectoOperacionesDAO(); 
	      ProspectoOperaciones prospectoOperaciones = prospectoOperacionesDao.findById(idProsOper);
	    
	    document.add(tablaLeyenda2(prospectoOperaciones.getFechaEntrada()));
	    document.add(tablaFirmas(bean));
	    document.add(tablaRecuadro());
	    
		Paragraph p2 = new Paragraph("",A10);
		p2.add(new Phrase("", A10));
		p2.setAlignment(Element.ALIGN_LEFT);
		document.add(p2);
	    
	}

	// ENCABEZADO
	public Paragraph tablaEncabezado(HttpServletRequest req) {
	    try {

	      Paragraph para = new Paragraph();
	      para.add(new Phrase("" ,A9));
	      Phrase p = new Phrase(10, "", A9);
	     	
	      Table table = new Table(1);
	      int H2widths[] = {
	          100};
	      Image jpg;
	      Chunk ch;
	      //Cell cell;
	      table.setPadding(1);
	      table.setSpacing(0);
	      table.setBorder(0);
	      table.setWidths(H2widths);
	      table.setWidth(85);

	      p = new Phrase(10, "");
	      p.add(new Phrase(6, "\n\n",A9n));
	      para.add(p);

	      try {
	        jpg = Image.getInstance(DataHard.ADDSERV + "logo3.gif");
	        jpg.scalePercent(70);
	        ch = new Chunk(jpg, 0, -5);
	        p = new Phrase(10, "");
	        p.add(ch);
	      } catch (Exception e) {
	        Logger.log(Logger.ERROR,"Excepcion que esta ocurriendo por la imagen.");
	        p = new Phrase(10, "");
	      }
		 para.setAlignment(Element.ALIGN_LEFT);

	      para.add(p);

	      return para;
	    } catch (Exception e) {
	      Logger.log(Logger.ERROR,"Error en la creacion de Tabla Encabezado PDF" + e.toString());
	      falla++;
	      return null;
	    }
	  }

	//TABLA LEYENDA
	public Paragraph tablaLeyenda() 
	{
	    try 
	    {
		      Paragraph para = new Paragraph();
		      para.add(new Phrase("\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\tAUTORIZACIÓN PARA SOLICITAR REPORTES DE CRÉDITO PERSONAS MORALES\n\n" ,A9));
//			  Paragraph pp = new Paragraph(new Phrase("", A9));

//		      Cell cell;
		      Phrase p = new Phrase(10, "", A9);

	    	para.add(new Phrase(10,"\nPor este medio autorizo expresamente a "+Mensajes.messages.getMessage("general.razon.social")+" " +
	    		", para que por conducto de sus funcionarios autorizados lleve a cabo investigaciones sobre " +
	    		"el comportamiento crediticio de la Empresa que represento en las Sociedades de Información Crediticia que estime " +
	    		"conveniente.", A9));

	    	para.add(new Phrase(10,"\n\nAsí mismo, declaro que conozco la naturaleza y alcance de la información que se " +
	    		"solicitará, del uso que "+Mensajes.messages.getMessage("general.razon.social")+" hará de tal información y de que ésta podrá realizar " +
	    		"consultar periódicas de su historial crediticio, consintiendo que esta autorización se encuentre vigente por un " +
	    		"periodo de 3 años contados a partir de la fecha de su expedición y en todo caso, durante el tiempo que mantenga " +
	    		"relación jurídica con mi representada. Bajo protesta de decir verdad manifiesto ser Representante Legal de la " +
	    		"Empresa mencionada en esta autorización.\n\n", A9));
	      para.setLeading(11f);
	      para.setAlignment(Paragraph.ALIGN_JUSTIFIED);
	      return para;
	    } catch (Exception e) {
	      Logger.log(Logger.ERROR,"Error en la creación de la tabla Titulo Leyenda" +e.toString());
	      falla++;
	      return null;
	    }
	}
	
	
	public Table tablaDatos(MoralBean bean){
    try 
    {
      Table table = new Table(2);
      int H2widths[] = {10, 10};
      Cell cell;
      Phrase p;
      table.setPadding(1);
      table.setSpacing(0);
      table.setBorder(0);
      table.setWidths(H2widths);
      table.setWidth(70);

      p = new Phrase(10, "Nombre de la Empresa:", A9n);
      cell = new Cell(p);
      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
      table.addCell(cell);
      
      p = new Phrase(10, (bean.getMoral().getRazonsocial()), A10);
 	  cell = new Cell(p);
      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
      table.addCell(cell);

      
      
      p = new Phrase(10, "Nombre Representante Legal", A9n);
      cell = new Cell(p);
      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
      table.addCell(cell);
      
      p = new Phrase(10, (bean.getInfJuridica().getRepresentanteLegal()), A10);
 	  cell = new Cell(p);
      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
      table.addCell(cell);
      
      p = new Phrase(10, "R.F.C. de la Empresa:", A9n);
      cell = new Cell(p);
      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
      table.addCell(cell);

	  p = new Phrase(10, bean.getMoral().getRfc(), A10);
      cell = new Cell(p);
      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
      table.addCell(cell);
     
      
      p = new Phrase(10, "Domicilio", A9n);
      cell = new Cell(p);
      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
      table.addCell(cell);

      p = new Phrase(10, "", A10);
      cell = new Cell(p);
      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
      table.addCell(cell);

      
      
      p = new Phrase(10, "Calle y número:", A9n);
      cell = new Cell(p);
      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
      table.addCell(cell);
      
      p = new Phrase(10, bean.getDomStatus("S").getDomicilio(), A10);
      cell = new Cell(p);
      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
      table.addCell(cell);

      
      
      p = new Phrase(10, "Colonia/Población:", A9n);
      cell = new Cell(p);
      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
      table.addCell(cell);

	  p = new Phrase(10, bean.getDomStatus("S").getColDesc(), A10);
      cell = new Cell(p);
      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
      table.addCell(cell);

      
      
      p = new Phrase(10, "Delegación/Municipio:", A9n);
      cell = new Cell(p);
      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
      table.addCell(cell);

      p = new Phrase(10, bean.getDomStatus("S").getCdDesc(), A10);
      cell = new Cell(p);
      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
      table.addCell(cell);

      
      
      p = new Phrase(10, "Estado:", A9n);
      cell = new Cell(p);
      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
      table.addCell(cell);

      p = new Phrase(10, bean.getDomStatus("S").getEdoDesc(), A10);
      cell = new Cell(p);
      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
      table.addCell(cell);

      
      
      p = new Phrase(10, "Codigo Postal:", A9n);
      cell = new Cell(p);
      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
      table.addCell(cell);

      p = new Phrase(10, bean.getDomStatus("S").getCp(), A10);
      cell = new Cell(p);
      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
      table.addCell(cell);

      
      
      
      p = new Phrase(10, "Teléfonos:", A9n);
      cell = new Cell(p);
      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
      table.addCell(cell);
  
      p = new Phrase(10, bean.getAllTel(), A10);
      cell = new Cell(p);
      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
      table.addCell(cell);

      return table;
    } catch (Exception e) {
      Logger.log(Logger.ERROR, "Error en la creacion de Tabla Datos" + e.toString());
      falla++;
      return null;
    }
  }
	
	
	//TABLA LEYENDA2
	public Paragraph tablaLeyenda2(Date fechaEntrada) 
	{
	    try 
	    {
	    	
	    	Paragraph para = new Paragraph();
	    	para.add(new Phrase(10,"\nEstoy consciente y acepto que este documento quede bajo propiedad de "+Mensajes.messages.getMessage("general.razon.social")+" " +
	    		" y/o Sociedad de Información Crediticia consultada para efectos de control y cumplimiento del " +
	    		"artículo 28 de la Ley para Regular a Las Sociedades de Información Crediticia.", A9));
	    	para.add(new Phrase(9,"\n\n\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\tFecha de Autorización: "+Parser.lnDate(fechaEntrada)+" ", A9n));
	    	para.setAlignment(Paragraph.ALIGN_JUSTIFIED);
		    para.setLeading(11f);

	    	return para;
	    }
	    catch (Exception e) {
	      Logger.log(Logger.ERROR,"Error en la creación de la tabla Titulo Leyenda2" + e.toString());
	      falla++;
	      return null;
	    }
	}

	//TABLA FIRMAS
	public Table tablaFirmas(MoralBean bean) 
	{
	    try {
	      // Se ajustan columnas
	      Table table = new Table(1);
	      int H2widths[] = { 10 };
	      Cell cell;
	      Phrase p;
	      table.setPadding(1);
	      table.setSpacing(0);
	      table.setBorder(0);
	      table.setWidths(H2widths);
	      table.setWidth(100);

	      p = new Phrase(55, "________________________________", A9n);
	      cell = new Cell(p);
	      cell.setBorderWidth(0);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      table.addCell(cell);

	      // Se elimina
//	      p = new Phrase(55, "________________________________", A9n);
//	      cell = new Cell(p);
//	      cell.setBorderWidth(0);
//	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
//	      table.addCell(cell);

	      p = new Phrase(8, "\n" + "" + "\n" +
	      	"Firma de la Persona que autoriza ser consultada \n", A9n);
	      cell = new Cell(p);
	      cell.setBorderWidth(0);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      table.addCell(cell);

	   // Se elimina
//	      p = new Phrase(8, "Nombre y Firma del Aval \n (Cuando aplique) \n\n\n\n", A9n);
//	      cell = new Cell(p);
//	      cell.setBorderWidth(0);
//	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
//	      table.addCell(cell);

	      return table;
	    } catch (Exception e) {
	      Logger.log(Logger.ERROR,"Error en la creacion de Tabla FIRMAS" + e.toString());
	      falla++;
	      return null;
	    }
	}

	// TABLA DE DATOS RECUADRO
	 public Paragraph tablaRecuadro() {
		    try {
		   	  Paragraph pp = new Paragraph(new Phrase("", A9));
			  Phrase pr = new Phrase(10, "", A9);


			  pr = new Phrase(8, "\n USO EXCLUSIVO PARA EL USUARIO QUE SOLICITA LA CONSULTA \n LLENADO OBLIGADO \n ", A9);
			  pp.add(pr);

		      pr = new Phrase(8, "", A9);
		      pp.add(pr);

		      pr = new Phrase(8, "", A9);
		      pp.add(pr);

		      pr = new Phrase(8, "", A9);
		      pp.add(pr);
			  pp.setAlignment(Element.ALIGN_CENTER);

		      return pp;
		    } catch (Exception e) {
		      Logger.log(Logger.ERROR,"Error en la creacion de Tabla Recuadro" + e.toString());
		      falla++;
		      return null;
		    }
		  }
}
