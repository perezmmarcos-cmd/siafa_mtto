package finanmadrid.pdf;

import finanmadrid.beans.apertura.solicitud.fisica.BeneficiarioBean;
import finanmadrid.beans.apertura.solicitud.fisica.PersonaBean;
import finanmadrid.beans.apertura.solicitud.fisica.RefPersonalBean;
import finanmadrid.beans.apertura.solicitud.fisica.SolicitudOperacionFisicaBean;
import finanmadrid.comun.dominio.Decora;
import hildebrando.framework.logging.Logger;
import hildebrando.framework.util.Fechas;

import java.awt.Color;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Calendar;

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

public class SolicitudOperacionPDF extends HttpServlet 
{
	private static final long serialVersionUID = 1L;
	Fechas fechas = new Fechas();
	  public Font A6, A8, A6n, A8n;
	  public int falla = 0;
	  Calendar cal = null; 
	  SolicitudOperacionFisicaBean soBean = null;
	  private String getFNow()
	  {
		  SimpleDateFormat sFormat = new SimpleDateFormat("dd/MM/yyyy");
		  return sFormat.format(Calendar.getInstance().getTime());
	  }
	  public void creaFuentes(HttpServletRequest _req) {
	    try {
	      A6 = FontFactory.getFont(FontFactory.HELVETICA, 9, Font.NORMAL,new Color(0x00, 0x00, 0x00));
	      A8 = FontFactory.getFont(FontFactory.HELVETICA, 9, Font.NORMAL,new Color(0x00, 0x00, 0x00));
	      A6n = FontFactory.getFont(FontFactory.HELVETICA, 9, Font.BOLD,new Color(0x00, 0x00, 0x00));
	      A8n = FontFactory.getFont(FontFactory.HELVETICA, 9, Font.BOLD,new Color(0x00, 0x00, 0x00));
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

	  public void doGet(HttpServletRequest _req, HttpServletResponse _res) throws
	      ServletException, IOException {
	    doPost(_req, _res);
	  }

	  public void doPost(HttpServletRequest _req, HttpServletResponse _res) throws
	      ServletException, IOException {
	    _req.getContextPath();
	    generaRelacion(_req, _res);
	  }

	  public void generaRelacion(HttpServletRequest _req, HttpServletResponse res) {
		  falla=0;
	    creaFuentes(_req);
	    try {
	      Document document = new Document();
	      ByteArrayOutputStream baos = new ByteArrayOutputStream();
	      PdfWriter.getInstance(document, baos);
	      HttpSession session = _req.getSession(true);
	      soBean = (SolicitudOperacionFisicaBean) session.getAttribute("solOpera");
	      cal = Calendar.getInstance();
	      document.open();
	      informacion(_req, document);

	      if (document != null) {
	        document.close();
	      }

	      if (falla == 0) {
	        res.setContentType("application/pdf");
	        res.setContentLength(baos.size());
	        ServletOutputStream out = res.getOutputStream();
	        baos.writeTo(out);
	        out.flush();
	      }
	      else {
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
	        Logger.log(Logger.ERROR,
	                   "ERROR  al intentar redireccionar a la pagina de Error : " +
	                   e.toString());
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
	    document.add(tablaDatPrescriptor());
	    document.add(tablaTitDPT()); //header data titular
	    document.add(tablaDatPersTitular());
	    document.add(tablaTitDPE("TITULAR")); //header data economicos & profesionales
	    document.add(tablaDatProfEcon(soBean.getTitularBean()));
	    document.add(tablaTitRPT()); //header data personal references
	    document.add(tablaDatRefPersTitular());
	    document.add(tablaTitRB("TITULAR")); //header data reference bank
	    document.add(tablaDatRefBanc(soBean.getTitularBean()));
	    
	    if(soBean.getConyuBean() != null || soBean.getAvales().size() > 0)
	    {
	    	document.newPage();
		    document.add(tablaEncabezado(_req));
		    if (soBean.getConyuBean() != null) 
		    {
		      document.add(tablaTitDPC()); //header data conyuge
		      document.add(tablaDatPersConyuge());
		    }
		    makeAvales(document);
	    }
	    
	    document.newPage();
	    document.add(tablaEncabezado(_req));
	    document.add(tablaTitDO());
	    document.add(tablaDatOperacion());

	    makeBenes(document);
	    
	    document.add(tablaLeyenda());
	    document.add(tablaFirmas());
	  }
	  private void makeBenes(Document document)
	  {
		  
		  if(soBean.getBenes().size()>0)
		    {
			  try{
				  document.add(tablaTitBen());
				  for(int i = 0; i<soBean.getBenes().size(); i++)
				  {
					  document.add(tablaBeneficiario((BeneficiarioBean)soBean.getBenes().get(i)));
				  }
			  } catch(Exception e){ 
				Logger.log(Logger.ERROR,"Error en la creacion de Tabla Status PDF" + e.toString());
			    falla++;
			  }
		    	
		    }  
	  }
	  private void makeAvales(Document document)
	  {
		for(int i = 0; i<soBean.getAvales().size();i++)
		{		
			PersonaBean aval = (PersonaBean)soBean.getAvales().get(i);
			try{
				int inx = i+1;
				document.add(tablaTitDPA(inx)); //header general data aval
			    document.add(tablaDatPersAval(aval));
			    
			    document.add(tablaTitDPE("AVAL" + inx)); //header data economicos & profesionales
			    document.add(tablaDatProfEcon(aval));
			    
			    document.add(tablaTitRB("AVAL" + inx)); //header data reference bank
			    document.add(tablaDatRefBanc(aval));
			} catch(Exception e){ 
				Logger.log(Logger.ERROR,"Error en la creacion de Tabla Status PDF" + e.toString());
		      falla++;
			}
		}   
	  }
	// TABLA TITULO DATOS PERSONALES DEL TITULAR
	  public Table tablaStatus() {
	    try {
	      Table table = new Table(1);
	      int H2widths[] = {
	          100};
	      Cell cell;
	      Phrase p;
	      table.setPadding(1);
	      //table.setDefaultCellBorder(0);
	      table.setSpacing(0);
	      //table.setDefaultCellBorderWidth(0);
	      table.setBorder(0);
	      table.setWidths(H2widths);
	      table.setWidth(100);

	      p = new Phrase(10, "S O L I C I T U D       I N C O M P L E T A", A8n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      table.addCell(cell);
	      return table;
	    }
	    catch (Exception e) {
	      Logger.log(Logger.ERROR,
	                 "Error en la creacion de Tabla Status PDF" + e.toString());
	      falla++;
	      return null;
	    }
	  }

	// ENCABEZADO
	public Table tablaEncabezado(HttpServletRequest _req) {
	    try {
	      Table table = new Table(2);
	      int H2widths[] = {
	          60, 40};
	      Image jpg;
	      Chunk ch;
	      Cell cell;
	      Phrase p = null;
	    
	      table.setPadding(1);
	      //table.setDefaultCellBorder(0);
	      table.setSpacing(0);
	      //table.setDefaultCellBorderWidth(0);
	      table.setBorder(0);
	      table.setWidths(H2widths);
	      table.setWidth(100);

	      try {
	        jpg = Image.getInstance(_req.getContextPath() + "/images/logo3.gif");
	        jpg.scalePercent(40);
	        ch = new Chunk(jpg, 0, -5);
	        p = new Phrase(10, "");
	        p.add(ch);
	      }
	      catch (Exception e) {
	        Logger.log(Logger.ERROR,
	                   "Excepcion que esta ocurriendo por la imagen .......");
	      }

	      cell = new Cell();
	      cell.add(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);

	      p = new Phrase(10, "");
	      p.add(new Phrase(6, "SOLICITUD DE FINANCIAMIENTO  -  PERSONAS FÍSICAS\n Solicitud N°:  " + 
	    		  soBean.getIdProsOper() + "      Fecha de entrada:  " + getFNow() + "\n", A6n));
	      cell = new Cell();
	      cell.add(p);
	      cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	      table.addCell(cell);

	      return table;
	    }
	    catch (Exception E) {
	      Logger.log(Logger.ERROR,
	                 "Error en la creacion de Tabla Encabezado PDF" + E.toString());
	      falla++;
	      return null;
	    }
	  }

	// TABLA DE DATOS PRESCRIPTOR
	  public Table tablaDatPrescriptor() 
	  {
	    try {
	      Table table = new Table(3);
	      int H2widths[] = {
	          10, 15, 5};
	      Cell cell;
	      Phrase p;
	      table.setPadding(1);
	      table.setSpacing(0);
	      table.setWidths(H2widths);
	      table.setWidth(100);

	      p = new Phrase(8, "PRESCRIPTOR", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "AGENTE", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "OFICINA", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8,Decora.getStr(soBean.getPrescriptor().getNombre()), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);
	       
	      p = new Phrase(8, "", A6n);//idAgente??
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);

	      p = new Phrase(8, "", A6n);//soBean.getPrescriptor().getPres().getId().getIdCoordinacion().toString()
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      table.addCell(cell);

	      return table;
	    }
	    catch (Exception E) {
	      Logger.log(Logger.ERROR,
	                 "Error en la creacion de Tabla Prescriptor PDF" + E.toString());
	      falla++;
	      return null;
	    }
	  }

	// TABLA TITULO DATOS PERSONALES DEL TITULAR
	  public Table tablaTitDPT() {
	    try {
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

	      p = new Phrase(10, "DATOS PERSONALES DEL TITULAR", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);
	      return table;
	    }
	    catch (Exception E) {
	      Logger.log(Logger.ERROR,
	                 "Error en la creacion de Tabla Persona1 PDF" + E.toString());
	      falla++;
	      return null;
	    }
	  }

	// TABLA DATOS PERSONALES DEL TITULAR
	  public Table tablaDatPersTitular()// 
	  {
	    try {
	      Table table = new Table(6);
	      int H2widths[] = {5, 5, 5, 5, 5, 5};

	      Cell cell;
	      Phrase p;
	      table.setPadding(1);
	      table.setSpacing(0);
	      table.setWidths(H2widths);
	      table.setWidth(100);

	      p = new Phrase(8, "NOMBRE (Apellido Paterno, Apellido Materno, Nombre(s))",A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(4);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "R.F.C.", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, soBean.getTitularBean().getFis().getName(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(4);
	      table.addCell(cell);

	      p = new Phrase(8, soBean.getTitularBean().getFis().getFis().getRfc(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      table.addCell(cell);

	      p = new Phrase(8, "DOMICILIO (Calle, N° Exterior, N° Interior)",A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(5);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "CODIGO POSTAL", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);
	      
	      p = new Phrase(8, soBean.getTitularBean().getDomStatus("S").getDomicilio(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(5);
	      table.addCell(cell);

	      p = new Phrase(8, soBean.getTitularBean().getDomStatus("S").getCp(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);

	      p = new Phrase(8, "COLONIA", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "DELEGACION O MUNICIPIO", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      cell.setColspan(2);
	      table.addCell(cell);

	      p = new Phrase(8, "ESTADO", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, soBean.getTitularBean().getDomStatus("S").getColDesc(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      table.addCell(cell);

	      p = new Phrase(8,soBean.getTitularBean().getDomStatus("S").getCdDesc(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      table.addCell(cell);

	      p = new Phrase(8, soBean.getTitularBean().getDomStatus("S").getEdoDesc(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      table.addCell(cell);

	      p = new Phrase(8, "TELEFONOS (Incluir lada)", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      cell.setColspan(3);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "EMAIL", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "DEPENDIENTES", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);
	      	      
	      p = new Phrase(7, "Casa:  " + soBean.getTitularBean().getTipoTel(1), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);

	      p = new Phrase(7, "Otro:  " + soBean.getTitularBean().getTipoTel(0), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);
	      
	      p = new Phrase(7, "Fax:  " + soBean.getTitularBean().getTipoTel(5), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);

	      p = new Phrase(8, soBean.getTitularBean().getPFis().getCorreo(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      table.addCell(cell);

	      p = new Phrase(7, soBean.getTitularBean().getPFis().getPFis().getDependientes().toString(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);

	      p = new Phrase(8, "NACIONALIDAD", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "SEXO", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "ESTADO CIVIL", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "FECHA DE NACIMIENTO (dia/mes/año)", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);
	      
	      p = new Phrase(8, soBean.getTitularBean().getPFis().getNacionDesc(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);

	      p = new Phrase(8, soBean.getTitularBean().getPFis().getSexo(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);

	      p = new Phrase(8, soBean.getTitularBean().getPFis().getEdoCiv(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      table.addCell(cell);
	      
	      p = new Phrase(7, soBean.getTitularBean().getFis().getFNacio(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      cell.setColspan(2);
	      table.addCell(cell);	      

	      p = new Phrase(8, "GRADO MAX DE ESTUDIOS", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(3);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "VIVE EN CASA", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      cell.setColspan(2);
	      table.addCell(cell);
	      
	      p = new Phrase(8, "AÑOS DE RESIDENCIA", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);
	      
	      p = new Phrase(8, soBean.getTitularBean().getPFis().getPFis().getCatEstudios().getDescripcion(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(3);
	      table.addCell(cell);

	      p = new Phrase(8, soBean.getTitularBean().getPFis().getSitVive(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      table.addCell(cell);

	      p = new Phrase(8, soBean.getTitularBean().getDomStatus("S").getAniosResidencia().toString(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);

	      return table;
	    }

	    catch (Exception e) {
	      Logger.log(Logger.ERROR,
	                 "Error en la creacion de la tabla Datos Generales del Prospecto" +
	                 e.toString());
	      falla++;
	      return null;
	    }

	  }

	// TABLA TITULO DATOS PROFESIONALES Y ECONOMICOS per person
	  public Table tablaTitDPE(String person) 
	  {
	    try {
	      Table table = new Table(1);
	      int H2widths[] = {
	          100};
	      Cell cell;
	      Phrase p;
	      table.setPadding(1);
	      //table.setDefaultCellBorder(0);
	      table.setSpacing(0);
	      //table.setDefaultCellBorderWidth(0);
	      table.setBorder(0);
	      table.setWidths(H2widths);
	      table.setWidth(100);

	      p = new Phrase(10, "DATOS PROFESIONALES Y ECONOMICOS DEL " + person 
	    		  +" (Mencionar datos económicos en Moneda Nacional)", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);

	      return table;
	    }
	    catch (Exception e) {
	      Logger.log(Logger.ERROR,
	                 "Error en la creacion de la tabla Titulo Informacion Personal Prospecto" +
	                 e.toString());
	      falla++;
	      return null;
	    }

	  }

	// TABLA DATOS PROFESIONALES Y ECONOMICOS PER PERSON
	  public Table tablaDatProfEcon(PersonaBean person) 
	  {
	    try {
	      Table table = new Table(6);
	      int H2widths[] = {5, 5, 5, 5, 5, 5};

	      Cell cell;
	      Phrase p;
	      table.setPadding(1);
	      table.setSpacing(0);
	      table.setWidths(H2widths);
	      table.setWidth(100);

	      p = new Phrase(8, "PROFESION O ACTIVIDAD ACTUAL", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "PUESTO DESEMPEÑADO", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "NOMBRE DE LA EMPRESA", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);
	      
	      p = new Phrase(8, person.getPFis().getProfesion(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      table.addCell(cell);

	      p = new Phrase(8, person.getEmpStatus("S").getEmp().getPuesto(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      table.addCell(cell);

	      p = new Phrase(8, person.getEmpStatus("S").getEmp().getNombre(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      table.addCell(cell);


	      p = new Phrase(8, "DOMICILIO LABORAL (Calle, N° Exterior, N° Interior)", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(4);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "COLONIA", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, person.getEmpStatus("S").getDom().getDomicilio(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(4);
	      table.addCell(cell);

	      p = new Phrase(8, person.getEmpStatus("S").getDom().getColDesc(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      table.addCell(cell);

	      p = new Phrase(8, "DELEGACION O MUNICIPIO", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "ESTADO", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "CODIGO POSTAL", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, person.getEmpStatus("S").getDom().getCdDesc(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      table.addCell(cell);

	      p = new Phrase(8, person.getEmpStatus("S").getDom().getEdoDesc(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      table.addCell(cell);

	      p = new Phrase(8, person.getEmpStatus("S").getDom().getCp(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      table.addCell(cell);

	      p = new Phrase(8, "TELEFONO (Incluir lada)", A6n);
	      cell = new Cell(p);
	      cell.setColspan(2);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);
	      
	      p = new Phrase(8, "FAX", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "E-MAIL", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(3);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, person.getEmpStatus("S").getTelInx(0,0), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);

	      p = new Phrase(8, person.getEmpStatus("S").getTelInx(1,0), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);
	      
	      p = new Phrase(8, person.getEmpStatus("S").getTelInx(100,5), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);
	      
	      p = new Phrase(8, person.getEmpStatus("S").getEmp().getEmail(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(3);
	      table.addCell(cell);
	      
	      p = new Phrase(8, "PAGINA WEB", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);
	      
	      p = new Phrase(8, "ANTIGUEDAD (empleo actual)", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "ANTIGUEDAD (empleos anteriores)", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, person.getEmpStatus("S").getEmp().getPaginaWeb(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      table.addCell(cell);

	      p = new Phrase(8, person.getPFis().getFIniContra(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      table.addCell(cell);

	      p = new Phrase(8, person.getPFis().getFIniLabora(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      cell.setColspan(2);
	      table.addCell(cell);

	      p = new Phrase(8, "GIRO DE LA EMPRESA", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(3);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "ACTIVIDAD PRINCIPAL", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(3);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);
	      
	      p = new Phrase(8, person.getEmpStatus("S").getEmp().getGiro(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(3);
	      table.addCell(cell);
	      
	      p = new Phrase(8, person.getEmpStatus("S").getEmp().getActividad(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(3);
	      table.addCell(cell);
	      
	      p = new Phrase(8, "INGRESOS MENSUALES", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(4);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);
	      
	      p = new Phrase(8, "ENGRESOS MENSUALES", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);
	      
	      p = new Phrase(8, "FIJOS", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);
	      
	      p = new Phrase(8, person.getInfEcono().getIngresoFijo(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);
	      
	      p = new Phrase(8, "CONCEPTO", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);
	      
	      p = new Phrase(8, "FIJOS", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);
	      
	      p = new Phrase(8, person.getInfEcono().getEgresoFijo(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);

	      p = new Phrase(8, "VARIABLES", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);
	      
	      p = new Phrase(8, person.getInfEcono().getIngresoBienRaiz(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);
	      
	      p = new Phrase(8, person.getInfEcono().getIngresoBienRaizConcepto(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      table.addCell(cell);
	      
	      p = new Phrase(8, "RENTA/HIPOTECA MENSUAL", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, person.getInfEcono().getEgresoBienRaiz(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);

	      p = new Phrase(8, "OTROS", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);
	      
	      p = new Phrase(8, person.getInfEcono().getOtroIngreso(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);

	      p = new Phrase(8, person.getInfEcono().getIngresoOtroConcepto(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      table.addCell(cell);
	      
	      p = new Phrase(8, "", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      cell.setColspan(2);
	      table.addCell(cell);
	      
	      p = new Phrase(8, "VALOR DEL PATRIMONIO", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(7, person.getInfEcono().getPatrimonio(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      table.addCell(cell);

	      p = new Phrase(8, "CONCEPTO", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, person.getInfEcono().getPatrimonioConcepto(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      table.addCell(cell);

	      p = new Phrase(8, "VEHICULO PROPIO (S/N)", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(7, person.getInfEcono().getVehiculoSn(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      table.addCell(cell);

	      p = new Phrase(8, "CONCEPTO", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, person.getInfEcono().getVehiculoModelo(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      table.addCell(cell);

	      return table;
	    }
	    catch (Exception e) {
	      Logger.log(Logger.ERROR, "Error en la creación de la tabla Datos Profesionales y Económicos del Titular" +
	                 e.toString());
	      falla++;
	      return null;
	    }

	  }

	//TABLA TITULO REFERENCIAS PERSONALES DEL TITULAR
	  public Table tablaTitRPT() 
	  {
	    try {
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

	      p = new Phrase(10,"REFERENCIAS PERSONALES DEL TITULAR (2 familiar y 1 no familiar)",A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);

	      return table;
	    } catch (Exception e) {
	      Logger.log(Logger.ERROR,
	                 "Error en la creación de la tabla Titulo Referencias Personales del Titular" +
	                 e.toString());
	      falla++;
	      return null;
	    }
	  }

	//TABLA DATOS REFERENCIAS PERSONALES DEL TITULAR
	  public Table tablaDatRefPersTitular() 
	  {
	    try 
	    {
	    	Table table = new Table(6);
		      int H2widths[] = {5, 5, 5, 5, 5, 5};
		      Cell cell;
		      Phrase p;
		      table.setPadding(1);
		      table.setSpacing(0);
		      table.setWidths(H2widths);
		      table.setWidth(100);
	    	for(int i=0;i<soBean.getRefers().size();i++)
	    	{
	    		RefPersonalBean refPerson = (RefPersonalBean) soBean.getRefers().get(i);
	  	      p = new Phrase(8, "RELACION", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);
		      
		      //TODO verificar
		      p = new Phrase(8, refPerson.getRefer().getParentescos(), A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      table.addCell(cell);

		      p = new Phrase(8, "AÑOS DE CONOCERLO", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);

		      p = new Phrase(8, refPerson.getRefer().getAniosConocer().toString(), A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      table.addCell(cell);
		      int inx = i + 1;
		      p = new Phrase(8, "REFERENCIA " + inx, A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      cell.setColspan(2);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);

		      p = new Phrase(8, "NOMBRE (Apellido Paterno, Apellido Materno, Nombre(s))",A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(5);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);

		      p = new Phrase(8, "TELEFONO (Incluir lada)", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);

		      p = new Phrase(8, refPerson.getPersona().getFis().getName(), A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(5);
		      table.addCell(cell);

		      p = new Phrase(8, refPerson.getTel().getTele(), A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      table.addCell(cell);

		      p = new Phrase(8, "DOMICILIO (Calle, N° Exterior, N° Interior)", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(5);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);

		      p = new Phrase(8, "CODIGO POSTAL", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);

		      p = new Phrase(8, refPerson.getDom().getDomicilio(), A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(5);
		      table.addCell(cell);

		      p = new Phrase(8, refPerson.getDom().getDom().getCp(), A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      table.addCell(cell);

		      p = new Phrase(8, "COLONIA", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);

		      p = new Phrase(8, "DELEGACION O MUNICIPIO", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);

		      p = new Phrase(8, "ESTADO", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);

		      p = new Phrase(8, refPerson.getDom().getColDesc(), A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      table.addCell(cell);

		      p = new Phrase(8, refPerson.getDom().getCdDesc(), A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      table.addCell(cell);

		      p = new Phrase(8, refPerson.getDom().getEdoDesc(), A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      table.addCell(cell);
	    		
	    	}
	      return table;
	    }
	    catch (Exception e) {
	      Logger.log(Logger.ERROR,
	                 "Error en la creacion de la tabla Evaluación Scoring Prospecto" +
	                 e.toString());
	      falla++;
	      return null;

	    }
	  }

	//TABLA TITULO REFERENCIAS BANCARIAS DEL TITULAR
	  public Table tablaTitRB(String person) {
	    try {
	      Table table = new Table(1);
	      int H2widths[] = {
	          100};
	      Cell cell;
	      Phrase p;
	      table.setPadding(1);
	      //table.setDefaultCellBorder(0);
	      table.setSpacing(0);
	      //table.setDefaultCellBorderWidth(0);
	      table.setBorder(0);
	      table.setWidths(H2widths);
	      table.setWidth(100);

	      p = new Phrase(10, "REFERENCIAS BANCARIAS DEL " + person, A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);

	      return table;
	    }
	    catch (Exception e) {
	      Logger.log(Logger.ERROR,
	                 "Error en la creación de la tabla Titulo Referencias Bancarias del Titular" +
	                 e.toString());
	      falla++;
	      return null;
	    }
	  }

	//TABLA DATOS REFERENCIAS BANCARIAS per person
	  public Table tablaDatRefBanc(PersonaBean person) 
	  {
	    try {
	      Table table = new Table(4);
	      int H2widths[] = {15, 15, 15, 15};
	      Cell cell;
	      Phrase p;
	      table.setPadding(1);
	      table.setSpacing(0);
	      table.setWidths(H2widths);
	      table.setWidth(100);

	      p = new Phrase(8, "BANCO", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, person.getRefBancarias().getBanco(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);

	      p = new Phrase(8, "NUMERO DE CUENTA", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, person.getRefBancarias().getNumCuenta(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);

	      p = new Phrase(8, "", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "MES 1", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);
	      
	      p = new Phrase(8, "MES 2", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);
	      
	      p = new Phrase(8, "MES 3", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);
	      
	      p = new Phrase(8, "INGRESOS", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, person.getRefBancarias().getDepositoUltMes(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      table.addCell(cell);

	      p = new Phrase(8, person.getRefBancarias().getDepositoPenMes(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      table.addCell(cell);

	      p = new Phrase(8, person.getRefBancarias().getDepositoAntMes(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      table.addCell(cell);

	      p = new Phrase(8, "EGRESOS", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, person.getRefBancarias().getRetiroUltMes(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      table.addCell(cell);

	      p = new Phrase(8, person.getRefBancarias().getRetiroPenMes(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      table.addCell(cell);

	      p = new Phrase(8, person.getRefBancarias().getRetiroAntMes(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      table.addCell(cell);

	      p = new Phrase(8, "SALDO PROMEDIO", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, person.getRefBancarias().getPromedioUltMes(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      table.addCell(cell);

	      p = new Phrase(8, person.getRefBancarias().getPromedioPenMes(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      table.addCell(cell);

	      p = new Phrase(8, person.getRefBancarias().getPromedioAntMes(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      table.addCell(cell);

	      return table;
	    }
	    catch (Exception e) {
	      Logger.log(Logger.ERROR,
	                 "Error en la creación de la tabla Referencias Bancarias del Titular" +
	                 e.toString());
	      falla++;
	      return null;
	    }
	  }

	//TABLA TITULO DATOS PERSONALES DEL CONYUGE
	  public Table tablaTitDPC() {
	    try {
	      Table table = new Table(1);
	      int H2widths[] = {
	          100};
	      Cell cell;
	      Phrase p;
	      table.setPadding(1);
	      //table.setDefaultCellBorder(0);
	      table.setSpacing(0);
	      //table.setDefaultCellBorderWidth(0);
	      table.setBorder(0);
	      table.setWidths(H2widths);
	      table.setWidth(100);

	      p = new Phrase(10, "DATOS PERSONALES DEL CONYUGE", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);

	      return table;
	    } catch (Exception e) {
	      Logger.log(Logger.ERROR,
	                 "Error en la creación de la tabla Titulo Datos Personales del Conyuge" +
	                 e.toString());
	      falla++;
	      return null;
	    }
	  }

	//TABLA DATOS PERSONALES DEL CONYUGE
	  public Table tablaDatPersConyuge() 
	  {
	    try {
	      Table table = new Table(4);
	      int H2widths[] = { 20, 10, 10, 20};
	      Cell cell;
	      Phrase p;
	      table.setPadding(1);
	      table.setSpacing(0);
	      table.setWidths(H2widths);
	      table.setWidth(100);

	      p = new Phrase(8, "NOMBRE (Apellido Paterno, Apellido Materno, Nombre(s))", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(3);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "R.F.C.", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, soBean.getConyuBean().getFis().getName(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(3);
	      table.addCell(cell);

	      p = new Phrase(8, soBean.getConyuBean().getFis().getFis().getRfc(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);

	      p = new Phrase(8, "PROFESION O ACTIVIDAD ACTUAL", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "PUESTO DESEMPEÑADO", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "NOMBRE DE LA EMPRESA", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, soBean.getConyuBean().getEmpStatus("S").getEmp().getActividad(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);

	      p = new Phrase(8, soBean.getConyuBean().getEmpStatus("S").getEmp().getPuesto(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      table.addCell(cell);

	      p = new Phrase(8, soBean.getConyuBean().getEmpStatus("S").getEmp().getNombre(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);
	      
	      p = new Phrase(8, "GIRO DE LA EMPRESA", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);
	      
	      p = new Phrase(8, soBean.getConyuBean().getEmpStatus("S").getEmp().getGiro(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      table.addCell(cell);

	      p = new Phrase(8, "", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      table.addCell(cell);

	      p = new Phrase(8, "TIPO DE CONTRATO", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "ANTIGUEDAD (Empleo Actual)", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "ANTIGUEDAD (Empleos Anteriores)", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, soBean.getConyuBean().getEmpStatus("S").getEmp().getTpContra(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);

	      p = new Phrase(7, soBean.getConyuBean().getPFis().getFIniContra(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      cell.setColspan(2);
	      table.addCell(cell);

	      p = new Phrase(8, soBean.getConyuBean().getPFis().getFIniLabora(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);

	      p = new Phrase(8, "INGRESOS FIJOS MENSUALES", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(7, soBean.getConyuBean().getInfEcono().getIngresoFijo().toString(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      cell.setColspan(2);
	      table.addCell(cell);

	      p = new Phrase(8, "", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "INGRESOS VARIABLES", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(7, soBean.getConyuBean().getInfEcono().getIngresoBienRaiz().toString(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      table.addCell(cell);

	      p = new Phrase(8, "CONCEPTO", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, soBean.getConyuBean().getInfEcono().getIngresoBienRaizConcepto(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);

	      p = new Phrase(8, "OTROS INGRESOS", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(7, soBean.getConyuBean().getInfEcono().getOtroIngreso().toString(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      table.addCell(cell);

	      p = new Phrase(8, "CONCEPTO", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, soBean.getConyuBean().getInfEcono().getIngresoOtroConcepto(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);
	      
	      return table;
	    }
	    catch (Exception e) {
	      Logger.log(Logger.ERROR, "Error en la creación de la tabla Datos Personales del Conyuge" + e.toString());
	      falla++;
	      return null;
	    }
	  }

	//TABLA TITULO DATOS PERSONALES DEL AVAL
	  public Table tablaTitDPA(int inx) 
	  {
	    try {
	      Table table = new Table(1);
	      int H2widths[] = {
	          100};
	      Cell cell;
	      Phrase p;
	      table.setPadding(1);
	      //table.setDefaultCellBorder(0);
	      table.setSpacing(0);
	      //table.setDefaultCellBorderWidth(0);
	      table.setBorder(0);
	      table.setWidths(H2widths);
	      table.setWidth(100);

	      p = new Phrase(10, "DATOS PERSONALES DEL AVAL " + inx, A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);

	      return table;
	    }
	    catch (Exception e) {
	      Logger.log(Logger.ERROR,
	                 "Error en la creación de la tabla DATOS PERSONALES DEL AVAL" +
	                 e.toString());
	      falla++;
	      return null;
	    }
	  }

	//TABLA DATOS PERSONALES DEL AVAL
	  public Table tablaDatPersAval(PersonaBean aval) 
	  {
	    try {
	      Table table = new Table(6);
	      int H2widths[] = {5, 5, 5, 5, 5, 5};
	      Cell cell;
	      Phrase p;
	      table.setPadding(1);
	      table.setSpacing(0);
	      table.setWidths(H2widths);
	      table.setWidth(100);

	      p = new Phrase(8, "NOMBRE (Apellido Paterno, Apellido Materno, Nombre(s))",A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(4);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "R.F.C.", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, aval.getFis().getName(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(4);
	      table.addCell(cell);

	      p = new Phrase(8, aval.getFis().getFis().getRfc(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      table.addCell(cell);

	      p = new Phrase(8, "DOMICILIO (Calle, N° Exterior, N° Interior)",A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(5);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "CODIGO POSTAL", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);
	      
	      p = new Phrase(8, aval.getDomStatus("S").getDomicilio(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(5);
	      table.addCell(cell);

	      p = new Phrase(8, aval.getDomStatus("S").getDom().getCp(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);

	      p = new Phrase(8, "COLONIA", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "DELEGACION O MUNICIPIO", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      cell.setColspan(2);
	      table.addCell(cell);

	      p = new Phrase(8, "ESTADO", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, aval.getDomStatus("S").getColDesc(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      table.addCell(cell);

	      p = new Phrase(8,aval.getDomStatus("S").getCdDesc(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      table.addCell(cell);

	      p = new Phrase(8, aval.getDomStatus("S").getEdoDesc(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      table.addCell(cell);

	      p = new Phrase(8, "TELEFONOS (Incluir lada)", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      cell.setColspan(3);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "EMAIL", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "DEPENDIENTES ECONOMICOS\n(incluido titular)", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);
	      	      
	      p = new Phrase(7, "Casa:  " + aval.getTipoTel(1), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);

	      p = new Phrase(7, "Otro:  " + aval.getTipoTel(0), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);
	      
	      p = new Phrase(7, "Fax:  " + aval.getTipoTel(5), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);

	      p = new Phrase(8, aval.getPFis().getCorreo(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      table.addCell(cell);

	      p = new Phrase(7, aval.getPFis().getPFis().getDependientes().toString(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);

	      p = new Phrase(8, "NACIONALIDAD", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "SEXO", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "ESTADO CIVIL", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "FECHA DE NACIMIENTO (dia/mes/año)", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);
	      
	      p = new Phrase(8, aval.getPFis().getNacionDesc(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);

	      p = new Phrase(8, aval.getPFis().getSexo(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);

	      p = new Phrase(8, aval.getPFis().getEdoCiv(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      table.addCell(cell);
	      
	      p = new Phrase(7, aval.getFis().getFNacio(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      cell.setColspan(2);
	      table.addCell(cell);	      

	      p = new Phrase(8, "GRADO MAX DE ESTUDIOS", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(3);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "VIVE EN CASA", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      cell.setColspan(2);
	      table.addCell(cell);
	      
	      p = new Phrase(8, "AÑOS DE RESIDENCIA", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);
	      
	      p = new Phrase(8, aval.getPFis().getPFis().getCatEstudios().getDescripcion(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(3);
	      table.addCell(cell);

	      p = new Phrase(8, aval.getPFis().getSitVive(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      table.addCell(cell);

	      p = new Phrase(8, aval.getDomStatus("S").getDom().getAniosResidencia().toString(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);
	
	      return table;
	    }
	    catch (Exception e) {
	      Logger.log(Logger.ERROR,
	                 "Error en la creación de la tabla DATOS PERSONALES DEL AVAL" +
	                 e.toString());
	      falla++;
	      return null;
	    }

	  }

	//TABLA TITULO DATOS PROFESIONALES Y ECONOMICOS DEL AVAL
	  public Table tablaTitDPEA() {
	    try {
	      Table table = new Table(1);
	      int H2widths[] = {
	          100};
	      Cell cell;
	      Phrase p;
	      table.setPadding(1);
	      //table.setDefaultCellBorder(0);
	      table.setSpacing(0);
	      //table.setDefaultCellBorderWidth(0);
	      table.setBorder(0);
	      table.setWidths(H2widths);
	      table.setWidth(100);

	      p = new Phrase(10, "DATOS PROFESIONALES Y ECONOMICOS DEL AVAL (Mencionar datos económicos en Moneda Nacional)",
	                     A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);

	      return table;
	    }
	    catch (Exception e) {
	      Logger.log(Logger.ERROR,
	                 "Error en la creación de la tabla DATOS PERSONALES DEL AVAL" +
	                 e.toString());
	      falla++;
	      return null;
	    }

	  }

	// TABLA DATOS PROFESIONALES Y ECONOMICOS DEL AVAL
	  public Table tablaDatProfEconAval() 
	  {
	    try {
	      Table table = new Table(6);
	      int H2widths[] = {
	          5, 5, 5, 5, 5, 5};

	      Cell cell;
	      Phrase p;
	      table.setPadding(1);
	      table.setSpacing(0);
	      table.setWidths(H2widths);
	      table.setWidth(100);

	      p = new Phrase(8, "GRADO MAX DE ESTUDIOS", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(1);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      table.addCell(cell);

	      p = new Phrase(8, "VIVE EN CASA", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(1);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      table.addCell(cell);

	      p = new Phrase(8, "AÑOS DE RESIDENCIA", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);

	      p = new Phrase(8, "VALOR VIVIENDA:", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);

	      p = new Phrase(8, "RENTA/HIPOTECA MENSUAL", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);

	      p = new Phrase(8, "PROFESION O ACTIVIDAD ACTUAL", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "NOMBRE DE LA EMPRESA", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "PUESTO DESEMPEÑADO", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      table.addCell(cell);

	      p = new Phrase(8, "", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      table.addCell(cell);

	      p = new Phrase(8, "", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      table.addCell(cell);

	      p = new Phrase(8, "DOMICILIO LABORAL (Calle, N° Exterior, N° Interior)",
	                     A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(4);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "COLONIA", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(4);
	      table.addCell(cell);

	      p = new Phrase(8, "", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      table.addCell(cell);

	      p = new Phrase(8, "DELEGACION O MUNICIPIO", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "ESTADO", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "CODIGO POSTAL", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      table.addCell(cell);

	      p = new Phrase(8, "", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      table.addCell(cell);

	      p = new Phrase(8, "", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      table.addCell(cell);

	      p = new Phrase(8, "TELEFONO (Incluir lada)", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "EXTENSION", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "E-MAIL", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "PAGINA WEB", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);

	      p = new Phrase(8, "", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);

	      p = new Phrase(8, "", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      table.addCell(cell);

	      p = new Phrase(8, "", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      table.addCell(cell);

	      p = new Phrase(8, "TIPO DE CONTRATO", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(4);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "ANTIGUEDAD LABORAL (Empleo Actual)", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(4);
	      table.addCell(cell);

	      p = new Phrase(8, "", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      table.addCell(cell);

	      p = new Phrase(8, "GIRO DE LA EMPRESA", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "ANTIGUEDAD LABORAL (Empleos Anteriores)", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "INGRESOS FIJOS MENSUALES", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      table.addCell(cell);

	      p = new Phrase(7, "Años:", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      table.addCell(cell);

	      p = new Phrase(7, "$______________________", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      cell.setColspan(2);
	      table.addCell(cell);

	      p = new Phrase(8, "INGRESOS VARIABLES", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(7, "$____________________", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      table.addCell(cell);

	      p = new Phrase(8, "JUSTIFICACION", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      table.addCell(cell);

	      p = new Phrase(8, "OTROS INGRESOS", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(7, "$____________________", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      table.addCell(cell);

	      p = new Phrase(8, "CONCEPTO", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      table.addCell(cell);

	      p = new Phrase(8, "DEPENDIENTES ECONOMICOS (Incluir titular)", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(7, "", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      table.addCell(cell);

	      p = new Phrase(8, "GASTOS FIJOS MENSUALES", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(7, "$____________________", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      table.addCell(cell);

	      p = new Phrase(8, "VALOR DEL PATRIMONIO", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(7, "$____________________", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      table.addCell(cell);

	      p = new Phrase(8, "CONCEPTO", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      table.addCell(cell);

	      p = new Phrase(8, "VEHICULO PROPIO (S/N)", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(7, "", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      table.addCell(cell);

	      p = new Phrase(8, "MODELO/AÑO", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      table.addCell(cell);

	      return table;
	    }
	    catch (Exception e) {
	      Logger.log(Logger.ERROR,
	                 "Error en la creación de la tabla Datos Profesionales y Económicos del Aval" +
	                 e.toString());
	      falla++;
	      return null;
	    }

	  }

	//TABLA TITULO REFERENCIAS BANCARIAS DEL AVAL
	  public Table tablaTitRBA() {
	    try {
	      Table table = new Table(1);
	      int H2widths[] = {
	          100};
	      Cell cell;
	      Phrase p;
	      table.setPadding(1);
	      //table.setDefaultCellBorder(0);
	      table.setSpacing(0);
	      //table.setDefaultCellBorderWidth(0);
	      table.setBorder(0);
	      table.setWidths(H2widths);
	      table.setWidth(100);

	      p = new Phrase(10, "REFERENCIAS BANCARIAS DEL AVAL", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);

	      return table;
	    }
	    catch (Exception e) {
	      Logger.log(Logger.ERROR,
	                 "Error en la creación de la tabla Titulo Referencias Bancarias del Aval" +
	                 e.toString());
	      falla++;
	      return null;
	    }
	  }

	//TABLA DATOS REFERENCIAS BANCARIAS DEL AVAL
	  public Table tablaDatRefBancAval() {
	    try {
	      Table table = new Table(6);
	      int H2widths[] = {
	          5, 5, 5, 5, 5, 5};
	      Cell cell;
	      Phrase p;
	      table.setPadding(1);
	      table.setSpacing(0);
	      table.setWidths(H2widths);
	      table.setWidth(100);

	      p = new Phrase(8, "BANCO", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      table.addCell(cell);

	      p = new Phrase(8, "N° DE CUENTA", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      table.addCell(cell);

	      p = new Phrase(8, "INGRESOS MENSUALES", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      cell.setColspan(6);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "ULTIMO MES", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      cell.setColspan(2);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "PENULTIMO MES", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      cell.setColspan(2);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "ANTEPENULTIMO MES", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      cell.setColspan(2);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "$________________", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      cell.setColspan(2);
	      table.addCell(cell);

	      p = new Phrase(8, "$________________", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      cell.setColspan(2);
	      table.addCell(cell);

	      p = new Phrase(8, "$________________", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      cell.setColspan(2);
	      table.addCell(cell);

	      p = new Phrase(8, "EGRESOS MENSUALES", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      cell.setColspan(6);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "ULTIMO MES", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      cell.setColspan(2);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "PENULTIMO MES", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      cell.setColspan(2);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "ANTEPENULTIMO MES", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      cell.setColspan(2);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(7, "$________________", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      cell.setColspan(2);
	      table.addCell(cell);

	      p = new Phrase(7, "$________________", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      cell.setColspan(2);
	      table.addCell(cell);

	      p = new Phrase(7, "$________________", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      cell.setColspan(2);
	      table.addCell(cell);

	      p = new Phrase(8, "SALDO PROMEDIO MENSUAL", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      cell.setColspan(6);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "ULTIMO MES", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      cell.setColspan(2);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "PENULTIMO MES", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      cell.setColspan(2);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "ANTEPENULTIMO MES", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      cell.setColspan(2);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(7, "$________________", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      cell.setColspan(2);
	      table.addCell(cell);

	      p = new Phrase(7, "$________________", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      cell.setColspan(2);
	      table.addCell(cell);

	      p = new Phrase(7, "$________________", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      cell.setColspan(2);
	      table.addCell(cell);

	      return table;
	    }
	    catch (Exception e) {
	      Logger.log(Logger.ERROR,
	                 "Error en la creación de la tabla Referencias Bancarias del Aval" +
	                 e.toString());
	      falla++;
	      return null;
	    }
	  }

	//TABLA TITULO DATOS DE LA OPERACION
	  public Table tablaTitDO() {
	    try {
	      Table table = new Table(1);
	      int H2widths[] = {
	          100};
	      Cell cell;
	      Phrase p;
	      table.setPadding(1);
	      //table.setDefaultCellBorder(0);
	      table.setSpacing(0);
	      //table.setDefaultCellBorderWidth(0);
	      table.setBorder(0);
	      table.setWidths(H2widths);
	      table.setWidth(100);

	      p = new Phrase(10, "DATOS DE LA OPERACION", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);

	      return table;
	    }
	    catch (Exception e) {
	      Logger.log(Logger.ERROR,
	                 "Error en la creación de la tabla Titulo Datos de la Operación" +
	                 e.toString());
	      falla++;
	      return null;
	    }
	  }

	// TABLA DATOS DE LA OPERACION
	  public Table tablaDatOperacion() 
	  {
	    try {
	      Table table = new Table(3);
	      int H2widths[] = {10,10,10};

	      Cell cell;
	      Phrase p;
	      table.setPadding(1);
	      table.setSpacing(0);
	      table.setWidths(H2widths);
	      table.setWidth(100);

	      p = new Phrase(8, "PROVEEDOR",A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "VENDEDOR", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      table.addCell(cell);

	      p = new Phrase(8, "", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);

	      p = new Phrase(8, "TARIFA", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "ANTIGUEDAD", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "FECHA FACTURA (Solo en Seminuevos)", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, soBean.getOperBean().getTarifa(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);

	      p = new Phrase(7, soBean.getOperBean().getAnt(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      table.addCell(cell);

	        p = new Phrase(7, soBean.getOperBean().getFFac(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      table.addCell(cell);

	      p = new Phrase(8, "MARCA", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "MODELO", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "SUBMODELO", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, soBean.getOperBean().getMarca(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);

	      p = new Phrase(8, soBean.getOperBean().getModelo(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);

	      p = new Phrase(7, "", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      table.addCell(cell);

	      p = new Phrase(8, "PRECIO DE VENTA", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "ENGANCHE", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "COMISION DE APERTURA (Financiada)", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(7, soBean.getOperBean().getPrecio(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      table.addCell(cell);

	      p = new Phrase(8,"$" + soBean.getOperBean().getEnga() + " " + soBean.getOperBean().getEngaPer() + " %", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      table.addCell(cell);

	      p = new Phrase(7, soBean.getOperBean().getComAper(), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      table.addCell(cell);

	      return table;
	    } catch (Exception e) {
	      Logger.log(Logger.ERROR,
	                 "Error en la creacion de la tabla Datos de la Operación " +
	                 e.toString());
	      falla++;
	      return null;
	    }

	  }

	//TABLA TITULO BENEFICIARIOS
	  public Table tablaTitBen() {
	    try {
	      Table table = new Table(1);
	      int H2widths[] = {
	          100};
	      Cell cell;
	      Phrase p;
	      table.setPadding(1);
	      //table.setDefaultCellBorder(0);
	      table.setSpacing(0);
	      //table.setDefaultCellBorderWidth(0);
	      table.setBorder(0);
	      table.setWidths(H2widths);
	      table.setWidth(100);

	      p = new Phrase(10, "BENEFICIARIOS (En caso de remanente)", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);

	      return table;
	    }catch (Exception e) {
	      Logger.log(Logger.ERROR,"Error en la creación de la tabla Titulo Beneficiarios" + e.toString());
	      falla++;
	      return null;
	    }
	  }
	  public Table tablaDInsura() {
		    try {
		      Table table = new Table(6);
		      int H2widths[] = { 5, 5, 5, 5, 5, 5};

		      Cell cell;
		      Phrase p;
		      table.setPadding(1);
		      table.setSpacing(0);
		      table.setWidths(H2widths);
		      table.setWidth(100);

		      p = new Phrase(8, "SEGURO DE VIDA", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      cell.setColspan(3);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);

		      p = new Phrase(8, "CURP TITULAR", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);

		      p = new Phrase(7, soBean.getTitularBean().getPFis().getPFis().getCurp(), A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      cell.setColspan(2);
		      table.addCell(cell);

		      p = new Phrase(8, "IMPORTE PRIMA", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);

		      p = new Phrase(7, "", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      table.addCell(cell);
		      
		      p = new Phrase(8, "LUGAR NACIMIENTO TITULAR", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      cell.setColspan(2);
		      table.addCell(cell);

		      p = new Phrase(7, soBean.getTitularBean().getDomStatus("S").getCdDesc(), A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      cell.setColspan(2);
		      table.addCell(cell);
		      
		      return table;
		    }catch (Exception e) {
		      Logger.log(Logger.ERROR,"Error en la creación de la tabla Titulo Beneficiarios" + e.toString());
		      falla++;
		      return null;
		    }
		  }

	// TABLA DATOS LOS BENEFICIARIOS
	  public Table tablaBeneficiario(BeneficiarioBean bene) 
	  {
	    try {
	      Table table = new Table(6);
	      int H2widths[] = { 5, 5, 5, 5, 5, 5};

	      Cell cell;
	      Phrase p;
	      table.setPadding(1);
	      table.setSpacing(0);
	      table.setWidths(H2widths);
	      table.setWidth(100);
	    	  
	        p = new Phrase(8, "BENEFICIARIOS (En caso de remanente)", A6n);
	        cell = new Cell(p);
	        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	        cell.setColspan(6);
	        cell.setBackgroundColor(new Color(192, 192, 192));
	        table.addCell(cell);

	        p = new Phrase(8, "R.F.C.", A6n);
	        cell = new Cell(p);
	        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	        cell.setBackgroundColor(new Color(192, 192, 192));
	        table.addCell(cell);

	        p = new Phrase(7, bene.getBene().getBene().getRfc(), A6n);
	        cell = new Cell(p);
	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	        table.addCell(cell);

	        p = new Phrase(8, "NOMBRE", A6n);
	        cell = new Cell(p);
	        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	        cell.setBackgroundColor(new Color(192, 192, 192));
	        table.addCell(cell);

	        p = new Phrase(7, bene.getBene().getName(), A6n);
	        cell = new Cell(p);
	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	        cell.setColspan(3);
	        table.addCell(cell);

	        p = new Phrase(8, "FECHA NACIMIENTO", A6n);
	        cell = new Cell(p);
	        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	        cell.setBackgroundColor(new Color(192, 192, 192));
	        table.addCell(cell);

	        p = new Phrase(7, bene.getBene().getFNacio(), A6n);
	        cell = new Cell(p);
	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	        table.addCell(cell);

	        p = new Phrase(8, "SEXO", A6n);
	        cell = new Cell(p);
	        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	        cell.setBackgroundColor(new Color(192, 192, 192));
	        table.addCell(cell);

	        p = new Phrase(7, bene.getBene().getBene().getSexo(), A6n);
	        cell = new Cell(p);
	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	        table.addCell(cell);

	        p = new Phrase(8, "PARENTESCO", A6n);
	        cell = new Cell(p);
	        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	        cell.setBackgroundColor(new Color(192, 192, 192));
	        table.addCell(cell);

	        p = new Phrase(7, bene.getBene().getBene().getCatParentescos().getDescripcion(), A6n);
	        cell = new Cell(p);
	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	        table.addCell(cell);

	        p = new Phrase(8, "TELEFONOS", A6n);
	        cell = new Cell(p);
	        cell.setColspan(2);
	        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	        cell.setBackgroundColor(new Color(192, 192, 192));
	        table.addCell(cell);

	        p = new Phrase(7, bene.getTeles(), A6n);
	        cell = new Cell(p);
	        cell.setColspan(2);
	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	        table.addCell(cell);

	        p = new Phrase(8, "E-MAIL", A6n);
	        cell = new Cell(p);
	        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	        cell.setBackgroundColor(new Color(192, 192, 192));
	        table.addCell(cell);

	        p = new Phrase(7, bene.getBene().getCorreo(), A6n);
	        cell = new Cell(p);
	        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	        table.addCell(cell);
	      return table;
	    }

	    catch (Exception e) {
	      Logger.log(Logger.ERROR,
	                 "Error en la creacion de la tabla Datos de la Operación " +
	                 e.toString());
	      falla++;
	      return null;
	    }

	  }

	//TABLA LEYENDA
	  public Table tablaLeyenda() {
	    try {
	      Table table = new Table(1);
	      int H2widths[] = {
	          100};
	      Cell cell;
	      Phrase p;
	      table.setPadding(1);
	      //table.setDefaultCellBorder(0);
	      table.setSpacing(0);
	      //table.setDefaultCellBorderWidth(0);
	      table.setBorder(0);
	      table.setWidths(H2widths);
	      table.setWidth(100);

	      p = new Phrase(10,
	                     "Declaramos bajo nuestra responsabilidad que todos los "
	                     +
	                     "datos comerciales de esta solicitud son absolutamente ciertos y tienen " +
	                     "por finalidad formalizar con FINANMADRID un préstamo con arreglo a " +
	                     "las condiciones que se establezcan en el documento correspondiente. " +
	                     "Toda omisión daría derecho a FINANMADRID a exigir a inmediata liquidación" +
	                     " y cancelación del mismo. \n" +
	                     "Así mismo, autorizamos a FINANMADRID a que realice las investigaciones " +
	                     "oportunas, tanto física como telefónicamente.", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);

	      return table;
	    }
	    catch (Exception e) {
	      Logger.log(Logger.ERROR,
	                 "Error en la creación de la tabla Titulo Leyenda" +
	                 e.toString());
	      falla++;
	      return null;
	    }
	  }

	//TABLA FIRMAS
	  public Table tablaFirmas() {
	    try {
	      Table table = new Table(2);
	      int H2widths[] = {10, 10};
	      Cell cell;
	      Phrase p;
	      table.setPadding(1);
	      //table.setDefaultCellBorder(0);
	      table.setSpacing(0);
	      ////////////table.setDefaultCellBorderWidth(0);
	      table.setBorder(0);
	      table.setWidths(H2widths);
	      table.setWidth(100);

	      p = new Phrase(45, "________________________________", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      table.addCell(cell);

	      p = new Phrase(45, "________________________________", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      table.addCell(cell);

	      p = new Phrase(8, "SOLICITANTE", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      table.addCell(cell);

	      p = new Phrase(8, "AVAL", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      table.addCell(cell);

	      return table;
	    }
	    catch (Exception E) {
	      Logger.log(Logger.ERROR,
	                 "Error en la creacion de Tabla FIRMAS" + E.toString());
	      falla++;
	      return null;
	    }
	  }
}



