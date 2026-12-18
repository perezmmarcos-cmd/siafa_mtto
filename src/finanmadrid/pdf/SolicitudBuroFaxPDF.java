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


/**
 * <p>Título: SolicitudBuroFaxPDF</p>
 * <p>Descripción: Clase que genera el PDF de Solicitud del Buro para Personas Físicas</p>
 * <p>Copyright: Copyright (c) 2007</p>
 * <p>Empresa: Hildebrando</p>
 * @author 
 * @version 1.0
 */
public class SolicitudBuroFaxPDF extends HttpServlet 
{
  private static final long serialVersionUID = 1L;  
  public Font A8, A8n, A10, C8;
  public int falla = 0;
  private SolicitudBuroFaxBean bean = null;

  public void creaFuentes(HttpServletRequest _req) {
    try {
      C8 = FontFactory.getFont(FontFactory.COURIER, 8, Font.NORMAL, new Color(0x00, 0x00, 0x00));
      A8 = FontFactory.getFont(FontFactory.HELVETICA, 8, Font.NORMAL, new Color(0x00, 0x00, 0x00));
      A8n = FontFactory.getFont(FontFactory.HELVETICA, 8, Font.BOLD, new Color(0x00, 0x00, 0x00));
      A10 = FontFactory.getFont(FontFactory.HELVETICA, 10, Font.NORMAL, new Color(0x00, 0x00, 0x00));
    }
    catch (Exception e) {
      Logger.log(Logger.ERROR, "error al inicializar fuentes" + e.toString());
    }
  }

  public Cell cell;
  public Paragraph p1, p2;
  public Phrase pr;
  public Chunk ch;
  public String tipoCliente;
  public String tipoAval;

  public SolicitudBuroFaxPDF() {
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
	  falla=0;
    creaFuentes(req);
    try 
    {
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
    }
    catch (IllegalStateException ie) {
      Logger.log(Logger.ERROR, "En relrep1  : " + ie.toString());
      ie.printStackTrace();
      try {
        res.sendRedirect("errorPage.jsp");
      }
      catch (Exception e) {
        Logger.log(Logger.ERROR,"ERROR  al intentar redireccionar a la pagina de Error : " + e.toString());
      }

    }
    catch (DocumentException de) {
      Logger.log(Logger.ERROR, "Error  : " + de + de.getMessage());
      de.printStackTrace();
      try {
        res.sendRedirect("errorPage.jsp");
      }
      catch (Exception e) {
        Logger.log(Logger.ERROR,
                   "ERROR  al intentar redireccionar a la pagina de Error : " +
                   e.toString());
      }

    }
    catch (Exception ex) {
      Logger.log(Logger.ERROR, "Error EXC : " + ex + ex.getMessage());
      ex.printStackTrace();
      try {
        res.sendRedirect("errorPage.jsp");
      }
      catch (Exception e) {
        Logger.log(Logger.ERROR,
                   "ERROR  al intentar redireccionar a la pagina de Error : " +
                   e.toString());
      }
    }

  }

// ARMA LA ESTRUCTURA DE LA INFORMACION DEL DOCUMENTO
  public void informacion(HttpServletRequest _req, Document document) throws Exception 
  {
    document.newPage();
    document.add(tablaEncabezado(_req));
    document.add(tablaDatos(_req));
    document.add(tablaClausula());
    document.add(tablaRecuadro());
    document.add(tablaClausula2());
    document.add(tablaRecuadro2(_req));

  }

// ENCABEZADO
public Table tablaEncabezado(HttpServletRequest req) {
    try {
      Table table = new Table(1);
      int H2widths[] = {100};
      Image jpg;
      Chunk ch;
      Cell cell;
      Phrase p = null;
      table.setPadding(1);
    //  table.setDefaultCellBorder(0);
      table.setSpacing(0);
      //table.setDefaultCellBorderWidth(0);
      table.setBorder(0);
      table.setWidths(H2widths);
      table.setWidth(100);

      try {
    	  jpg = Image.getInstance(DataHard.ADDSERV+ "logo3.gif");
		  jpg.scalePercent(40);
		  ch = new Chunk(jpg, 0, -5);
		  p = new Phrase(10, "");
		  p.add(ch);
	  } catch (Exception e) {
		  Logger.log(Logger.ERROR, "Excepcion que esta ocurriendo por la imagen.");
		  p = new Phrase(10, "");
	  }

      cell = new Cell();
      cell.add(p);
      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
      table.addCell(cell);

      p = new Phrase(10, "\n", A8n);
      cell = new Cell(p);
      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
      table.addCell(cell);

      return table;
    }
    catch (Exception e) {
      Logger.log(Logger.ERROR, "Error en la creacion de Tabla Encabezado PDF" + e.toString());
      falla++;
      return null;
    }
  }

//TABLA DATOS
  public Table tablaDatos(HttpServletRequest req) 
  {
    try 
    {
      Table table = new Table(5);
      int H2widths[] = { 5, 5, 10, 3, 3 };
      Cell cell;
      Phrase p;
      table.setPadding(1);
      table.setSpacing(0);
      table.setWidths(H2widths);
      table.setWidth(100);
      Image jpg;

      p = new Phrase(12,"REFERENCIAS DE CRÉDITO (Cuestionario Buró de Crédito)\n",A8n);
      cell = new Cell(p);
      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
      cell.setBackgroundColor(new Color(192, 192, 192));
      cell.setColspan(5);
      table.addCell(cell);

      p = new Phrase(10,"NOMBRE (Apellido Paterno, Apellido Materno, Nombre(s))",A8);
      cell = new Cell(p);
      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
      cell.setBackgroundColor(new Color(192, 192, 192));
      cell.setColspan(3);
      table.addCell(cell);

      p = new Phrase(10, "R.F.C", A8);
      cell = new Cell(p);
      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
      cell.setBackgroundColor(new Color(192, 192, 192));
      cell.setColspan(2);
      table.addCell(cell);

      p = new Phrase(10, bean.getPaterno() + " " + bean.getMaterno() + " " + bean.getNombre(), C8);
      cell = new Cell(p);
      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
      cell.setColspan(3);
      table.addCell(cell);

      p = new Phrase(10, bean.getRfc(), C8);
      cell = new Cell(p);
      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
      cell.setColspan(2);
      table.addCell(cell);

      p = new Phrase(10, "DOMICILIO:", A8);
      cell = new Cell(p);
      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
      cell.setBackgroundColor(new Color(192, 192, 192));
      table.addCell(cell);

      p = new Phrase(10, bean.getCalle() + " " + bean.getNumExt() + " "+ bean.getNumInt(), C8);
      cell = new Cell(p);
      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
      cell.setColspan(2);
      table.addCell(cell);

      p = new Phrase(10, "COD POSTAL", A8);
      cell = new Cell(p);
      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
      cell.setColspan(2);
      cell.setBackgroundColor(new Color(192, 192, 192));
      table.addCell(cell);

      p = new Phrase(10, "COLONIA:", A8);
      cell = new Cell(p);
      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
      cell.setBackgroundColor(new Color(192, 192, 192));
      table.addCell(cell);

      p = new Phrase(10, bean.getColonia(), C8);
      cell = new Cell(p);
      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
      cell.setColspan(2);
      table.addCell(cell);

      p = new Phrase(10, bean.getCp(), C8);
      cell = new Cell(p);
      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
      cell.setColspan(2);
      table.addCell(cell);

      p = new Phrase(10, "DELEGACIÓN:", A8);
      cell = new Cell(p);
      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
      cell.setBackgroundColor(new Color(192, 192, 192));
      table.addCell(cell);

      p = new Phrase(10, bean.getCd(), C8);
      cell = new Cell(p);
      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
      cell.setColspan(2);
      table.addCell(cell);

      p = new Phrase(10, "", A8n);
      cell = new Cell(p);
      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
      cell.setColspan(2);
      cell.setBackgroundColor(new Color(192, 192, 192));
      table.addCell(cell);

      p = new Phrase(10, "ESTADO:", A8);
      cell = new Cell(p);
      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
      cell.setBackgroundColor(new Color(192, 192, 192));
      table.addCell(cell);

      p = new Phrase(10, bean.getEdo(), C8);
      cell = new Cell(p);
      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
      cell.setColspan(2);
      table.addCell(cell);

      p = new Phrase(10, "", A8n);
      cell = new Cell(p);
      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
      cell.setColspan(2);
      cell.setBackgroundColor(new Color(192, 192, 192));
      table.addCell(cell);

      p = new Phrase(10,"\n¿Es usted titular de alguna tarjeta de crédito bancaria vigente?",A8);
      p.add(new Phrase(5, "\n\n", A8));
      cell = new Cell(p);
      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
      cell.setColspan(3);
      cell.setBackgroundColor(new Color(192, 192, 192));
      table.addCell(cell);

      try 
      {
        jpg = Image.getInstance( DataHard.ADDSERV + "cuadro.gif");
        jpg.scalePercent(40);
        ch = new Chunk(jpg, 0, -2);
        p = new Phrase(10, "\n");
        p.add(ch);
        p.add(new Phrase(8, " SI (*)", A8));
      } catch (Exception e) {
        Logger.log(Logger.ERROR,"Excepcion que esta ocurriendo por la imagen.");
        p = new Phrase(10, "");
      }
      cell = new Cell(p);
      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
      table.addCell(cell);

      try {
        jpg = Image.getInstance( DataHard.ADDSERV + "cuadro.gif");
        jpg.scalePercent(40);
        ch = new Chunk(jpg, 0, -2);
        p = new Phrase(10, "\n");
        p.add(ch);
        p.add(new Phrase(8, " NO", A8));
      } catch (Exception e) {
        Logger.log(Logger.ERROR,"Excepcion que esta ocurriendo por la imagen.");
        p = new Phrase(10, "");
      }
      cell = new Cell(p);
      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
      table.addCell(cell);

      p = new Phrase(10,"(*) En caso afirmativo indique los últimos 4 digitos de alguna de sus tarjetas de " +
      		"crédito bancarias: ", A8);
      cell = new Cell(p);
      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
      cell.setColspan(3);
      table.addCell(cell);

      p = new Phrase(10, "", A8n);
      cell = new Cell(p);
      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
      cell.setColspan(2);
      table.addCell(cell);

      p = new Phrase(10, "\n¿Tiene alguna tarjeta con American Express?", A8);
      p.add(new Phrase(5, "\n\n", A8));
      cell = new Cell(p);
      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
      cell.setColspan(3);
      cell.setBackgroundColor(new Color(192, 192, 192));
      table.addCell(cell);

      try {
        jpg = Image.getInstance( DataHard.ADDSERV + "cuadro.gif");
        jpg.scalePercent(40);
        ch = new Chunk(jpg, 0, -2);
        p = new Phrase(10, "\n");
        p.add(ch);
        p.add(new Phrase(8, " SI (*)", A8));
      } catch (Exception e) {
        Logger.log(Logger.ERROR,"Excepcion que esta ocurriendo por la imagen.");
        p = new Phrase(10, "");
      }
      cell = new Cell(p);
      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
      table.addCell(cell);

      try 
      {
        jpg = Image.getInstance( DataHard.ADDSERV + "cuadro.gif");
        jpg.scalePercent(40);
        ch = new Chunk(jpg, 0, -2);
        p = new Phrase(10, "\n");
        p.add(ch);
        p.add(new Phrase(8, " NO", A8));
      }catch (Exception e) {
        Logger.log(Logger.ERROR,"Excepcion que esta ocurriendo por la imagen.");
        p = new Phrase(10, "");
      }
      cell = new Cell(p);
      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
      table.addCell(cell);

      p = new Phrase(10, "Tipo de tarjeta \n\n", A8);
      try {
        jpg = Image.getInstance( DataHard.ADDSERV + "cuadro.gif");
        jpg.scalePercent(40);
        ch = new Chunk(jpg, 0, -2);
        p.add(ch);
        p.add(new Phrase(8, " Servicio                        ", A8));

        jpg = Image.getInstance(DataHard.ADDSERV+ "cuadro.gif");
        jpg.scalePercent(40);
        ch = new Chunk(jpg, 0, -2);
        p.add(ch);
        p.add(new Phrase(8, " Crédito (*)\n\n", A8));

      } catch (Exception e) {
        Logger.log(Logger.ERROR,"Excepcion que esta ocurriendo por la imagen.");
        p = new Phrase(10, "");
      }
      cell = new Cell(p);
      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
      cell.setColspan(2);
      table.addCell(cell);

      p = new Phrase(10, "\n(*) Si es tarjeta de crédito y usted titular indique los últimos 4 digitos:  " +
      		"[________]", A8);
      cell = new Cell(p);
      cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
      table.addCell(cell);

      p = new Phrase(10, "", A8);
      cell = new Cell(p);
      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
      cell.setBackgroundColor(new Color(192, 192, 192));
      cell.setColspan(2);
      table.addCell(cell);

      p = new Phrase(10, "¿Tiene alguna Tarjeta de Crédito con alguna de estas empresas: Amway, Auchan, " +
      		"Comercial Mexicana, Continental, Credicomer, Credimático, Chedraui, Delta, Frecuenta, Gigante, " +
      		"Hermanos Vázquez, High Life, Home Mart, Julio, Julio Oro, MVS, Office Depot, Office Max, Platinum, " +
      		"Roberts, Soriana, Suburbia, Vistahermosa, Wall Mart?", A8);
      cell = new Cell(p);
      cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
      cell.setColspan(3);
      cell.setBackgroundColor(new Color(192, 192, 192));
      table.addCell(cell);

      try {
        jpg = Image.getInstance(DataHard.ADDSERV+ "cuadro.gif");
        jpg.scalePercent(40);
        ch = new Chunk(jpg, 0, -2);
        p = new Phrase(10, "\n");
        p.add(ch);
        p.add(new Phrase(8, " SI (*)", A8));
      } catch (Exception e) {
        Logger.log(Logger.ERROR,"Excepcion que esta ocurriendo por la imagen.");
        p = new Phrase(10, "");
      }
      cell = new Cell(p);
      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
      table.addCell(cell);

      try {
        jpg = Image.getInstance(DataHard.ADDSERV+ "cuadro.gif");
        jpg.scalePercent(40);
        ch = new Chunk(jpg, 0, -2);
        p = new Phrase(10, "\n");
        p.add(ch);
        p.add(new Phrase(8, " NO", A8));
      }
      catch (Exception e) {
        Logger.log(Logger.ERROR,"Excepcion que esta ocurriendo por la imagen.");
        p = new Phrase(10, "");
      }
      cell = new Cell(p);
      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
      table.addCell(cell);

      p = new Phrase(10, "(*) En caso afirmativo indique los últimos 4 digitos de alguna de sus tarjetas: ", A8);
      cell = new Cell(p);
      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
      cell.setColspan(3);
      table.addCell(cell);

      p = new Phrase(10, "", A8);
      cell = new Cell(p);
      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
      cell.setColspan(2);
      table.addCell(cell);

      p = new Phrase(2, "", A8);
      cell = new Cell(p);
      cell.setBackgroundColor(new Color(192, 192, 192));
      cell.setColspan(5);
      table.addCell(cell);

      p = new Phrase(10, "\n¿Ha sido o es Usted titular de un crédito hipotecario con algún Banco?. Considere " +
      		"los que este pagando actualmente o los que haya pagado en su totalidad. ", A8);
      p.add(new Phrase(5, "\n\n", A8));
      cell = new Cell(p);
      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
      cell.setColspan(3);
      cell.setBackgroundColor(new Color(192, 192, 192));
      table.addCell(cell);

      try {
        jpg = Image.getInstance(DataHard.ADDSERV+ "cuadro.gif");
        jpg.scalePercent(40);
        ch = new Chunk(jpg, 0, -2);
        p = new Phrase(10, "\n");
        p.add(ch);
        p.add(new Phrase(8, " SI", A8));
      } catch (Exception e) {
        Logger.log(Logger.ERROR,"Excepcion que esta ocurriendo por la imagen.");
        p = new Phrase(10, "");
      }
      cell = new Cell(p);
      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
      table.addCell(cell);

      try {
        jpg = Image.getInstance(DataHard.ADDSERV+ "cuadro.gif");
        jpg.scalePercent(40);
        ch = new Chunk(jpg, 0, -2);
        p = new Phrase(10, "\n");
        p.add(ch);
        p.add(new Phrase(8, " NO", A8));
      } catch (Exception e) {
        Logger.log(Logger.ERROR,"Excepcion que esta ocurriendo por la imagen.");
        p = new Phrase(10, "");
      }
      cell = new Cell(p);
      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
      table.addCell(cell);

      p = new Phrase(2, "", A8);
      cell = new Cell(p);
      cell.setBackgroundColor(new Color(192, 192, 192));
      cell.setColspan(5);
      table.addCell(cell);

      p = new Phrase(10, "\n¿Ha adquirido algún automóvil en los 2 últimos años con crédito automotriz " +
      		"otorgado por algún banco?:", A8);
      p.add(new Phrase(5, "\n\n", A8));
      cell = new Cell(p);
      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
      cell.setColspan(3);
      cell.setBackgroundColor(new Color(192, 192, 192));
      table.addCell(cell);

      try 
      {
        jpg = Image.getInstance(DataHard.ADDSERV+ "cuadro.gif");
        jpg.scalePercent(40);
        ch = new Chunk(jpg, 0, -2);
        p = new Phrase(10, "\n");
        p.add(ch);
        p.add(new Phrase(8, " SI\n", A8));
      } catch (Exception e) {
        Logger.log(Logger.ERROR,"Excepcion que esta ocurriendo por la imagen.");
        p = new Phrase(10, "");
      }
      cell = new Cell(p);
      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
      table.addCell(cell);

      try 
      {
        jpg = Image.getInstance(DataHard.ADDSERV+ "cuadro.gif");
        jpg.scalePercent(40);
        ch = new Chunk(jpg, 0, -2);
        p = new Phrase(10, "\n");
        p.add(ch);
        p.add(new Phrase(8, " NO\n\n", A8));
      } catch (Exception e) {
        Logger.log(Logger.ERROR,"Excepcion que esta ocurriendo por la imagen.");
        p = new Phrase(10, "");
      }
      cell = new Cell(p);
      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
      table.addCell(cell);

      return table;
    }
    catch (Exception E) {
      Logger.log(Logger.ERROR,"Error en la creacion de Tabla Datos" + E.toString());
      falla++;
      return null;
    }
  }

// CLAUSULA
  public Table tablaClausula() {
    try {
      Table table = new Table(1);
      int H2widths[] = {
          100};
      Cell cell;
      Phrase p = null;
      table.setPadding(1);
     // table.setDefaultCellBorder(0);
      table.setSpacing(0);
      //table.setDefaultCellBorderWidth(0);
      table.setBorder(0);
      table.setWidths(H2widths);
      table.setWidth(95);

      p = new Phrase(10,"\n\nRellenar los datos solicitados con letra legible \nMarcar con 'X' en los cuadros " +
      		"\n\n", A8);
      cell = new Cell(p);
      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
      table.addCell(cell);

      return table;
    }
    catch (Exception E) {
      Logger.log(Logger.ERROR,"Error en la creacion de Tabla tablaClausula PDF" + E.toString());
      falla++;
      return null;
    }
  }

// RECUADRO
  public Table tablaRecuadro() {
    try {
      Table table = new Table(2);
      int H2widths[] = {
          10, 10};
      Cell cell;
      Phrase p = null;
      table.setPadding(1);
      table.setSpacing(0);
      table.setBorder(1);
    //  table.setDefaultCellBorderWidth(0);
      table.setWidths(H2widths);
      table.setWidth(75);

      p = new Phrase(10, "\nFAX PARA ENVIO DE DOCUMENTOS:  ", A8);
      cell = new Cell(p);
      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
      table.addCell(cell);

      p = new Phrase(10, "01 55 1100 2403" +
                     "\n\n", A8n);
      cell = new Cell(p);
      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
      table.addCell(cell);

      return table;
    }
    catch (Exception E) {
      Logger.log(Logger.ERROR,"Error en la creacion de Tabla tablaClausula PDF" + E.toString());
      falla++;
      return null;
    }
  }

// CLAUSULA2
  public Table tablaClausula2() {
    try {
      Table table = new Table(1);
      int H2widths[] = {
          100};
      Cell cell;
      Phrase p = null;
      table.setPadding(1);
      //table.setDefaultCellBorder(0);
      table.setSpacing(0);
      //table.setDefaultCellBorderWidth(0);
      table.setBorder(0);
      table.setWidths(H2widths);
      table.setWidth(95);

      p = new Phrase(10, "\n\nAutorizo a ", A8);
      p.add(new Phrase(10, ""+Mensajes.messages.getMessage("general.razon.social")+" ", A8n));
      p.add(new Phrase(10, "a consultar mis antecedentes crediticios por ", A8));

      p.add(new Phrase(10, "única ocasion ", A8n));
      p.add(new Phrase(10,"ante las Sociedades de Información Crediticia que estime conveniente, declarando " +
      		"que conozco la naturaleza, alcance y uso que "+Mensajes.messages.getMessage("general.razon.social")+" hará de tal " +
      		"información. \n\n", A8));
      cell = new Cell(p);
      cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
      table.addCell(cell);

      return table;
    }
    catch (Exception E) {
      Logger.log(Logger.ERROR,"Error en la creacion de Tabla tablaClausula PDF" + E.toString());
      falla++;
      return null;
    }
  }

// RECUADRO2
  public Table tablaRecuadro2(HttpServletRequest req) {
    try {
      Table table = new Table(2);
      int H2widths[] = {10, 10};
      Image jpg;
      Chunk ch;
      Cell cell;
      Phrase p = null;
      table.setPadding(1);
      table.setSpacing(0);
      table.setWidths(H2widths);
      table.setWidth(50);

      try {
        jpg = Image.getInstance(DataHard.ADDSERV+ "cuadro.gif");
        jpg.scalePercent(40);
        ch = new Chunk(jpg, 0, -2);
        p = new Phrase(10, "\n");
        p.add(ch);
        p.add(new Phrase(8, " SI\n\n", A8));
      } catch (Exception e) {
        Logger.log(Logger.ERROR, "Excepcion que esta ocurriendo por la imagen.");
        p = new Phrase(10, "");
      }
      cell = new Cell(p);
      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
      table.addCell(cell);

      try {
        jpg = Image.getInstance(DataHard.ADDSERV+ "cuadro.gif");
        jpg.scalePercent(40);
        ch = new Chunk(jpg, 0, -2);
        p = new Phrase(10, "\n");
        p.add(ch);
        p.add(new Phrase(8, " NO\n\n", A8));
      } catch (Exception e) {
        Logger.log(Logger.ERROR,"Excepcion que esta ocurriendo por la imagen.");
        p = new Phrase(10, "");
      }
      cell = new Cell(p);
      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
      table.addCell(cell);

      return table;
    } catch (Exception e) {
      Logger.log(Logger.ERROR,"Error en la creacion de Tabla tablaClausula PDF" + e.toString());
      falla++;
      return null;
    }
  }
}
