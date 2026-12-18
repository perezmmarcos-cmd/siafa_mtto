package finanmadrid.pdf;

import hildebrando.framework.logging.Logger;

import java.awt.Color;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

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

import finanmadrid.beans.apertura.pdf.SolicitudBuroFaxBean;
import finanmadrid.comun.dominio.DataHard;
import finanmadrid.comun.dominio.Mensajes;
import finanmadrid.comun.dominio.parser.Parser;


/**
 * <p>Título: SolicitudBuroFisicaPDF</p>
 * <p>Descripción: Clase que genera el PDF de Solicitud del Buro para Personas Físicas</p>
 * <p>Copyright: Copyright (c) 2007</p>
 * <p>Empresa: Hildebrando</p>
 * @author 
 * @version 1.0
 */
public class SolicitudBuroFisicaPDF extends HttpServlet 
{
  private static final long serialVersionUID = 1L;  
  public Font A9, A9n, A10;
  public int falla = 0;
  private SolicitudBuroFaxBean bean = null;
  
  public void creaFuentes(HttpServletRequest _req) {
    try {
      A9 = FontFactory.getFont(FontFactory.HELVETICA, 9, Font.NORMAL, new Color(0x00, 0x00, 0x00));
      A9n = FontFactory.getFont(FontFactory.HELVETICA, 9, Font.BOLD, new Color(0x00, 0x00, 0x00));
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

  public SolicitudBuroFisicaPDF() {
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

  public void generaRelacion(HttpServletRequest req, HttpServletResponse res) {
    creaFuentes(req);
    try {
    	falla=0;
      Document document = new Document();
      ByteArrayOutputStream baos = new ByteArrayOutputStream();
      PdfWriter.getInstance(document, baos);
      HttpSession session = req.getSession(false);
      bean = (SolicitudBuroFaxBean) session.getAttribute("solBuroFax");
      document.open();
      informacion(req, document);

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
    } catch (IllegalStateException ie) {
      Logger.log(Logger.ERROR, "En relrep1  : " + ie.toString());
      ie.printStackTrace();
      try {
        res.sendRedirect("errorPage.jsp");
      } catch (Exception e) {
        Logger.log(Logger.ERROR, "ERROR  al intentar redireccionar a la pagina de Error : " + e.toString());
      }
    } catch (DocumentException de) {
      Logger.log(Logger.ERROR, "Error  : " + de + de.getMessage());
      de.printStackTrace();
      try {
        res.sendRedirect("errorPage.jsp");
      } catch (Exception e) {
        Logger.log(Logger.ERROR, "ERROR  al intentar redireccionar a la pagina de Error : " + e.toString());
      }

    } catch (Exception ex) {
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
  public void informacion(HttpServletRequest _req, Document document) throws Exception 
  {

    /*
    SolicitudFisicaDAO solicitudDAO = new SolicitudFisicaDAO();
    ArrayList datos = new ArrayList();
    datos = solicitudDAO.obtenDatosBuro("f_buro_pf", PID);
	*/
    document.newPage();
    document.add(tablaEncabezado(_req));
    document.add(tablaLeyenda());
    document.add(tablaDatos());
    document.add(tablaLeyenda2());
    document.add(tablaFirmas());
    document.add(tablaRecuadro());
    
	Paragraph pReca	 = new Paragraph("",A9);
	
	pReca.add(new Phrase("", A9));
	pReca.setAlignment(Element.ALIGN_LEFT);
	document.add(pReca);
    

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
public Paragraph tablaLeyenda() {
    try {
      //Table table = new Table(1);
      Paragraph para = new Paragraph();
      para.add(new Phrase("\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\tAUTORIZACIÓN PARA SOLICITAR REPORTES DE CRÉDITO PERSONAS FÍSICAS" ,A9));
	  Paragraph pp = new Paragraph(new Phrase("", A9));

      Cell cell;
      Phrase p = new Phrase(10, "", A9);
//      para.setPadding(1);
//      para.setSpacing(0);
//      para.setBorder(0);
//      para.setWidths(H2widths);
//      para.setWidth(100);

      p = new Phrase(10,"\n\nPor este medio autorizo expresamente a  ", A9);
      p.add(new Phrase(10,"FINANMADRID MÉXICO S.A. de C.V. S.O.F.O.M., E.R., ", A9n));
      p.add(new Phrase(10,"para que por conducto de sus funcionarios facultados lleve a cabo investigaciones sobre mi comportamiento Crediticio en la Sociedades de Información Crediticia que estime conveniente.\n\n", A9));
      //cell = new Cell(p);
      //cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
      para.add(p);

      p = new Phrase(10,"\n\nAsí mismo, declaro que conozco la naturaleza y alcance de la información que se solicitará, del uso " +
      	"que ", A9);
      p.add(new Phrase(10,""+Mensajes.messages.getMessage("general.razon.social")+" ", A9n));
      p.add(new Phrase(10,"hará de tal información y de que esta podrá realizar consultas periódicas de mi historial crediticio, " +
      	"consintiendo que esta autorizacion se encuentre vigente por un periodo de 3 años contados a partir de la fecha de su " +
      	"expedición y en todo caso durante el tiempo que mantengamos la relación jurídica \n", A9));
      //cell = new Cell(p);
      //cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
      para.add(p);

      return para;
    } catch (Exception e) {
      Logger.log(Logger.ERROR,"Error en la creación de la tabla Titulo Leyenda" +e.toString());
      falla++;
      return null;
    }
  }
//TABLA DATOS
  public Table tablaDatos() 
  {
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

      p = new Phrase(10, "Nombre Persona que Autoriza:", A9n);
      cell = new Cell(p);
      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
      table.addCell(cell);

      p = new Phrase(10, bean.getPaterno() + " " + bean.getMaterno() + " " + bean.getNombre(), A10);
      cell = new Cell(p);
      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
      table.addCell(cell);

      p = new Phrase(10, "R.F.C. Persona que autoriza:", A9n);
      cell = new Cell(p);
      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
      table.addCell(cell);

      p = new Phrase(10, bean.getRfc(), A10);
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

      p = new Phrase(10, bean.getCalle() + " " + bean.getNumExt() + " "+ bean.getNumInt(), A10);
      cell = new Cell(p);
      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
      table.addCell(cell);

      p = new Phrase(10, "Colonia/Población:", A9n);
      cell = new Cell(p);
      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
      table.addCell(cell);

      p = new Phrase(10, bean.getColonia(), A10);
      cell = new Cell(p);
      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
      table.addCell(cell);

      p = new Phrase(10, "Delegación/Municipio:", A9n);
      cell = new Cell(p);
      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
      table.addCell(cell);

      p = new Phrase(10, bean.getCd(), A10);
      cell = new Cell(p);
      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
      table.addCell(cell);

      p = new Phrase(10, "Estado:", A9n);
      cell = new Cell(p);
      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
      table.addCell(cell);

      p = new Phrase(10, bean.getEdo(), A10);
      cell = new Cell(p);
      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
      table.addCell(cell);

      p = new Phrase(10, "Codigo Postal:", A9n);
      cell = new Cell(p);
      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
      table.addCell(cell);

      p = new Phrase(10, bean.getCp(), A10);
      cell = new Cell(p);
      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
      table.addCell(cell);

      p = new Phrase(10, "Teléfonos:", A9n);
      cell = new Cell(p);
      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
      table.addCell(cell);
      
      String lada[] = bean.getLada();
      String tele[] = bean.getTelefono();
      String ext[] = bean.getExtension();
      String tels = "";
      for(int i=0; i<tele.length; i++)
      {
    	  tels += lada[i] + " " + tele[i] + " " + ext[i] + "\n";
      }
      p = new Phrase(10, tels, A10);
      cell = new Cell(p);
      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
      table.addCell(cell);

//      p = new Phrase(10, "", A9n);
//      cell = new Cell(p);
//      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
//      table.addCell(cell);
//
//      p = new Phrase(10, "", A10);
//      cell = new Cell(p);
//      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
//      table.addCell(cell);

      return table;
    } catch (Exception e) {
      Logger.log(Logger.ERROR, "Error en la creacion de Tabla Datos" + e.toString());
      falla++;
      return null;
    }
  }

//TABLA LEYENDA2
  public Paragraph tablaLeyenda2() {
    try {
	  Paragraph para = new Paragraph();
      //int H2widths[] = {100};
	  Phrase pr = new Phrase(10, "", A9);
	  //Phrase pr2 = new Phrase(10, "", A9);

      //Cell cell;
      //Phrase p;


      pr = new Phrase(10,"Estoy consciente y acepto que este documento quede  bajo propiedad de ", A9);
      pr.add(new Phrase(10,""+Mensajes.messages.getMessage("general.razon.social")+"", A9n));
      pr.add(new Phrase(10," y/o Sociedad de Información Crediticia consultada para efectos de control y cumplimiento del artículo " +
      	"28 de la Ley para Regular a las Sociedades de Informacion Crediticia", A9));
      para.setAlignment(Element.ALIGN_LEFT);
      pr.add(new Phrase(10,"\n\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\tFecha de Autorización:  " + Parser.lnDate() +"\n\n\n", A9n));
      
      //cell = new Cell(p);
      //cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
      para.add(pr);
	  //para.setAlignment(Element.ALIGN_CENTER);

      //cell = new Cell(p);
      //cell.setHorizontalAlignment(Element.ALIGN_CENTER);
      //pr.add(pr2);

      return para;
    } catch (Exception e) {
      Logger.log(Logger.ERROR,"Error en la creación de la tabla Titulo Leyenda2" + e.toString());
      falla++;
      return null;
    }
  }

//TABLA FIRMAS
  public Paragraph tablaFirmas() { 
    try {
  	  Paragraph pp = new Paragraph(new Phrase("", A9));
	  Phrase pr = new Phrase(10, "", A9);
   
      pr = new Phrase(55, "\n\n________________________________\n\n", A9n);
      pp.add(pr);
      
      pr = new Phrase(8, "Firma de la Persona que autoriza ser consultada\n", A9n);
      pp.add(pr);
	  pp.setAlignment(Element.ALIGN_CENTER);

      return pp;
    } catch (Exception E) {
      Logger.log(Logger.ERROR,"Error en la creacion de Tabla FIRMAS" + E.toString());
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

      pr = new Phrase(8, "\n El formato debe ser impreso en hoja membretada de la empresa que efectúa la consulta.", A9);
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
