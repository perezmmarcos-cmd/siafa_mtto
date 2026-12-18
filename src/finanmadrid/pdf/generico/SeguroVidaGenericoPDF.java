package finanmadrid.pdf.generico;

import hildebrando.framework.logging.Logger;

import java.awt.Color;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Calendar;

import javax.servlet.ServletException;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServlet;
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
import com.lowagie.text.HeaderFooter;
import com.lowagie.text.Image;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Phrase;
import com.lowagie.text.Table;
import com.lowagie.text.pdf.PdfWriter;

import finanmadrid.beans.activacion.OperacionBean;
import finanmadrid.beans.apertura.solicitud.fisica.BeneficiarioBean;
import finanmadrid.comun.dominio.DataHard;
import finanmadrid.comun.dominio.Mensajes;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.activacion.ActivacionCenterService;
import finanmadrid.persistencia.ext.pojo.ResidenciaMovtosCotizacionExt;
import finanmadrid.persistencia.pojo.CatParentescos;

public class SeguroVidaGenericoPDF extends HttpServlet 
{
	private ActivacionCenterService activaManejador;// = new ActivaManejador(); 
    
	private static final long serialVersionUID = 1L;
	private int falla;
	private Font T7   = FontFactory.getFont(FontFactory.TIMES, 7, Font.NORMAL, new Color(0x00, 0x00, 0x00));
	private Font T7n  = FontFactory.getFont(FontFactory.TIMES, 7, Font.BOLD, new Color(0x00, 0x00, 0x00));
	private Font T7s  = FontFactory.getFont(FontFactory.TIMES, 7, Font.UNDERLINE, new Color(0x00, 0x00, 0x00));
	private Font T5   = FontFactory.getFont(FontFactory.TIMES, 6, Font.NORMAL, new Color(0x00, 0x00, 0x00));
	private Font T6   = FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, new Color(0x00, 0x00, 0x00));
	private Font T6n  = FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, new Color(0x00, 0x00, 0x00));
	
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
	 * Descripción: Método que crea el PDF del anexo
	 * @param req HttpServletRequest necesario para obtener la URL dinamica del sitio
	 * @param res HttpServletResponse
	 * @return
	 */

	 private void generaRelacion(HttpServletRequest req, HttpServletResponse res) 
	{
		Phrase pr;
		Document document = new Document();
		ByteArrayOutputStream baos = new ByteArrayOutputStream();
		//HttpSession session = req.getSession(false);
		OperacionBean oper = activaManejador.prntOpera(Parser.mkLong(req.getParameter("idOper"))); //(OperacionBean) session.getAttribute("bean");
		falla = 0;
		try {
	        if(oper == null)
	        {
	        	res.sendRedirect("errorPage.jsp");
		        Logger.log(Logger.ERROR,"operacion invalida");
		        return;
	        }
			PdfWriter.getInstance(document, baos);
			header(document, oper);
			document.open();
			Calendar cal = Calendar.getInstance();
			cal.setTime(oper.getOperDB().getFechaFirma());
			if (oper.getSol().getSolFisBean()!=null) {
				document.resetHeader();
					document.newPage();
				document.add(tableLogos(req, oper));
				Paragraph p3;
				p3 = new Paragraph( "\nEsta solicitud debe llenarla el solicitante de su puño y letra y no será válida " +
					"si presenta tachaduras, enmendaduras o se ha omitido algún dato.\n", T7n);
				p3.setAlignment(Element.ALIGN_LEFT);
				document.add(p3);
				pr = new Phrase(0, "\n");
				document.add(pr);
				document.add(tablaContratante(oper));
				document.add(tablaBeneficiario(oper));
				document.add(tablaFirmas(oper, cal));
				pr = new Phrase(0, "");
				p3 = new Paragraph("\n   *Anotar el parentesco con el Solicitante", T6);
				p3.setAlignment(Element.ALIGN_LEFT);
				document.add(p3);
				p3 = new Paragraph("\n\n\"La documentación contractual y la nota técnica que integran este producto, están " +
					"registrados ante la Comisión Nacional de Seguros y Fianzas, de conformidad con lo dispuesto por los " +
					"Artículos 36, 36-A, 36-B y 36-D de la Ley General de Instituciones y Siciedades Mutualistas de Seguros, " +
					"bajo elo registro número CNSF-S0041-0379-2006 de fecha 19 de junio de 2006\"", T5);
				p3.setAlignment(Element.ALIGN_LEFT);
				document.add(p3);
			}
			if (document != null) {
				document.close(); 
			}
			if (falla == 0) {
				res.setContentType("application/pdf");
				res.setContentLength(baos.size());
				//res.setHeader("Cache-Control", "no-cache");
				ServletOutputStream out = res.getOutputStream();
				baos.writeTo(out);
				out.flush();
			} else {
				res.sendRedirect("errorPage.jsp");
			}
		} catch (Exception ie) {
			ie.printStackTrace();
			Logger.log(Logger.ERROR, "En relrep1  : " + ie.getMessage());
			try {
				res.sendRedirect("errorPage.jsp");
			} catch (Exception e) {
				Logger.log(Logger.ERROR, "ERROR  al intentar redireccionar a la pagina de Error : " + e.toString());
			}
		}
	}

	private Table tablaFirmas(OperacionBean bean, Calendar calendario) {
	    try {
	      Table table = new Table(6);
	      int H2widths[] = {17, 17, 17, 17, 16, 16};
	      Cell cell;
	      Phrase p;
	      table.setPadding(1);
	      table.setSpacing(0);
	      table.setWidths(H2widths);
	      table.setWidth(100);

	      p = new Phrase(10, "Huixquilucan, Edo de Mèxico a los  " + Parser.getDate(0,calendario.getTime()) + " días del mes de " + 
	    	Parser.getDate(1,calendario.getTime()) + " del año " + Parser.getDate(3,calendario.getTime()) + ". ", T7);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(6);
	      table.addCell(cell);

	      p = new Phrase(10, "Firma del Contratante " + bean.getTitular() + "\n\n\n ", T7n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(6);
	      table.addCell(cell);

	      p = new Phrase(10, "Nombre Del Agente", T7n);
	      p.add(new Phrase(10, "\n"+Mensajes.messages.getMessage("general.razon.social")+"", T7));
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(3);
	      table.addCell(cell);

	      p = new Phrase(10, "Clave del Agente", T7n);
	      p.add(new Phrase(10, "\n3315", T7));
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(3);
	      table.addCell(cell);

	      return table;
	    } catch (Exception e) {
	    	e.printStackTrace();
	      Logger.log(Logger.ERROR, "Error en la creacion de Tabla Firma PDF" + e.toString());
	      falla++;
	      return null;
	    }

	  }

	/**
	   * Descripción: Método que crea la tabla de los datos del Beneficiario
	   * @param seguro ArrayList contiene los datos del cliente para llenar la poliza
	   * @return Table contiene la tabla llena de informacion
	   *   */

	private Table tablaBeneficiario(OperacionBean bean) {
	    try {
	      Table table = new Table(6);
	      int H2widths[] = {
	          17, 17, 17, 17, 16, 16};
	      Cell cell;
	      Phrase p;
	      table.setPadding(1);
	      table.setSpacing(0);
	      table.setWidths(H2widths);
	      table.setWidth(100);

	      p = new Phrase(10, "\nMonto del crédito  ", T7n);
	      p.add(new Phrase(10, bean.getSol().getOperBean().getToFinan() + "\n", T7s));
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      cell.setColspan(2);
	      table.addCell(cell);

	      p = new Phrase(10, "\nPlazo del crédito  ", T7n);
	      p.add(new Phrase(10, bean.getSol().getOperBean().getCot().getPlazo() + "\n", T7s));
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      cell.setColspan(2);
	      table.addCell(cell);

	      p = new Phrase(10, "\nPrima Seguro de Vida  ", T7n);
	      ResidenciaMovtosCotizacionExt beanAcc = bean.getSol().getOperBean().getAccTp(2);
	      p.add(new Phrase(10, beanAcc.getMonto() + "\n", T7s));
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      cell.setColspan(2);
	      table.addCell(cell);

	      p = new Phrase(10, "Beneficiario Preferente", T7n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      cell.setColspan(6);
	      table.addCell(cell);

	      p = new Phrase(10, "Nombre", T7n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      cell.setColspan(2);
	      table.addCell(cell);

	      p = new Phrase(10, "RFC", T7n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      table.addCell(cell);

	      p = new Phrase(10, "Edad", T7n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      table.addCell(cell);

	      p = new Phrase(10, "Sexo", T7n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      table.addCell(cell);

	      p = new Phrase(10, "Parentesco*", T7n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      table.addCell(cell);

	      p = new Phrase(10, " "+Mensajes.messages.getMessage("general.razon.social")+"", T7);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(2);
	      table.addCell(cell);

	      p = new Phrase(10, "FME050125MS0", T7);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      table.addCell(cell);

	      p = new Phrase(10, "---------", T7);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      table.addCell(cell);

	      p = new Phrase(10, "---------", T7);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      table.addCell(cell);

	      p = new Phrase(10, "---------", T7);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      table.addCell(cell);

	      p = new Phrase(10, "Designación de Benefiario (s) en caso de remanente", T7n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      cell.setColspan(6);
	      table.addCell(cell);
	      BeneficiarioBean benaficiarios = null;

	      for (int n = 0; n < bean.getSol().getSolFisBean().getBenes().size(); n++) 
	      {
	        	benaficiarios = (BeneficiarioBean) bean.getSol().getSolFisBean().getBenes().get(n);
		        p = new Phrase(10,benaficiarios.getBene().getName() + "\t", T7);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        table.addCell(cell);
	
		        p = new Phrase(10, benaficiarios.getBene().getBene().getRfc(), T7);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		        table.addCell(cell);
	
		        p = new Phrase(10, "" + benaficiarios.getBene().getAge(), T7);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		        table.addCell(cell);
	
		        p = new Phrase(10, benaficiarios.getBene().getBene().getSexo(), T7);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		        table.addCell(cell);
	
		        CatParentescos parentesco = benaficiarios.getBene().getBene().getCatParentescos(); 
		        p = new Phrase(10, parentesco.getDescripcion() , T7); // Falta parentezco
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		        table.addCell(cell);
	      }

	      int b = 0;
	      if (bean.getSol().getSolFisBean().getBenes().size() == 0) {
	        b = 2;
	      }
	      else if (bean.getSol().getSolFisBean().getBenes().size() == 1) {
	        b = 1;
	      }
	      for (int l = 0; l < b; l++) {
	        p = new Phrase(10, "------------------", T7);
	        cell = new Cell(p);
	        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	        cell.setColspan(2);
	        table.addCell(cell);

	        p = new Phrase(10, "---------", T7);
	        cell = new Cell(p);
	        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	        table.addCell(cell);

	        p = new Phrase(10, "---------", T7);
	        cell = new Cell(p);
	        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	        table.addCell(cell);

	        p = new Phrase(10, "---------", T7);
	        cell = new Cell(p);
	        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	        table.addCell(cell);

	        p = new Phrase(10, "---------", T7);
	        cell = new Cell(p);
	        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	        table.addCell(cell);
	      }

	      p = new Phrase(10, "El solicitante manifiesta bajo protesta de decir la verdad, que goza de buena salud ya que no " +
	      	"padece o se le ha diagnosticado enfermedad alguna en los últimos dos años o se ha invalidado ya sea parcial, total, " +
	      	"temporal y permanentemente.", T7n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setColspan(6);
	      table.addCell(cell);

	      return table;
	    } catch (Exception e) {
	    	e.printStackTrace();
	      Logger.log(Logger.ERROR, "Error en la creacion de Tabla Beneficiario PDF" + e.toString());
	      falla++;
	      return null;
	    }

	  }

	
	/**
	 * 
	 * @param _req
	 * @param bean
	 * @return
	 */
	private Table tableLogos(HttpServletRequest req, OperacionBean bean) {
	    Table table = null;
	    try {
	      int H2widths[] = { 61, 39};
	      table = new Table(2);
	      table.setBorder(0);
	      table.setWidth(100);
	      table.setWidths(H2widths);
	      Image jpg;
	      Chunk ch;
	      Phrase p;
	      Cell cell = new Cell();
	      jpg = Image.getInstance(DataHard.ADDSERV + "logo_mapfre.gif");
	      jpg.scalePercent(50);
	      ch = new Chunk(jpg, 0, -5);
	      p = new Phrase(10, "");
	      p.add(ch);
	      cell.add(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBorder(0);
	      table.addCell(cell);

	      jpg = Image.getInstance(DataHard.ADDSERV + "logo3.gif");
	      jpg.scalePercent(50);
	      ch = new Chunk(jpg, 0, -5);
	      p = new Phrase(10, "");
	      p.add(ch);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBorder(0);
	      table.addCell(cell);

	      p = new Phrase(10, "MANUEL AVILA CAMACHO 50 P 4 LOMAS DE CHAPULTEPEC I SECCION MIGUEL HIDALGO\nMIGUEL HIDALGO DISTRITO FEDERAL 11000 " +
	      	"Tel. 52-30-70-00", T6);
	      cell = new Cell();
	      cell.add(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBorder(0);
	      table.addCell(cell);

	      p = new Phrase(10, "");
	      p.add(new Phrase(6, "Tel. 1100-24-00 Correo: contacto@finanmadrid.com.mx",
	                       T6));
	      p.add(new Phrase("\nWeb: www.finanmadrid.com.mx 800-388-8080\n\n", T6));
	      cell = new Cell();
	      cell.add(p);
	      cell.setBorder(0);
	      table.addCell(cell);

	      p = new Phrase(10, "");
	      cell = new Cell();
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.add(p);
	      cell.setBorder(0);
	      table.addCell(cell);
	      p = new Phrase(10, "                                                                             No de Contrato:  " + 
	    		 bean.getOper().getNumeroContrato(),T6);
	      p.add(new Phrase(10, "                                                                                   No de Poliza:" +
	    		 "      " + bean.getOper().getPolizaVida(), T6));
	      cell = new Cell();
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.add(p);
	      cell.setBorder(0);
	      table.addCell(cell);

	    } catch (Exception e) {
	    	e.printStackTrace();
	      Logger.log(Logger.ERROR, "Excepcion que eta ocurriendo por la imagen");
	    }

	    return table;
	  }
	
	/**
	 * Descripción: Método que crea la tercera tabla de CONDICIONES PARTICULARES
	 * DEL CONTRATO Y CARACTEISTICAS DEL VEHICULO
	 */
	 private Table tablaContratante(OperacionBean bean) {
		    try {
		      Table table = new Table(6);
		      int H2widths[] = {
		          17, 17, 17, 17, 16, 16};
		      Cell cell;
		      Phrase p;
		      table.setPadding(1);
		      table.setSpacing(0);
		      table.setWidths(H2widths);
		      table.setWidth(100);

		      p = new Phrase(10,"Datos del Contratante (El Contratante es el Solicitante)",T7n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(6);
		      table.addCell(cell);

		      p = new Phrase(10, "Nombre(s)", T6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      cell.setColspan(2);
		      table.addCell(cell);

		      p = new Phrase(10, "Apellido Paterno", T6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      cell.setColspan(2);
		      table.addCell(cell);

		      p = new Phrase(10, "Apellido Materno", T6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      cell.setColspan(2);
		      table.addCell(cell);

		      p = new Phrase(10, bean.getSol().getSolFisBean().getTitularBean().getFis().getNombre(), T6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      cell.setColspan(2);
		      table.addCell(cell);

		      p = new Phrase(10, bean.getSol().getSolFisBean().getTitularBean().getFis().getPaterno(), T6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      cell.setColspan(2);
		      table.addCell(cell);

		      p = new Phrase(10, bean.getSol().getSolFisBean().getTitularBean().getFis().getMaterno(), T6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      cell.setColspan(2);
		      table.addCell(cell);

		      p = new Phrase(10, "Domicilio (calle y número)", T6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      cell.setColspan(2);
		      table.addCell(cell);

		      p = new Phrase(10, "Colonia", T6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      cell.setColspan(2);
		      table.addCell(cell);

		      p = new Phrase(10, "Pobleción/Delg./Mpo.", T6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);

		      p = new Phrase(10, "Estado", T6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);

		      p = new Phrase(10, bean.getSol().getSolFisBean().getTitularBean().getDomStatus("S").getDomicilio(), T6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      cell.setColspan(2);
		      table.addCell(cell);

		      p = new Phrase(10, bean.getSol().getSolFisBean().getTitularBean().getDomStatus("S").getColDesc(), T6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      cell.setColspan(2);
		      table.addCell(cell);

		      p = new Phrase(10, bean.getSol().getSolFisBean().getTitularBean().getDomStatus("S").getCdDesc(), T6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      table.addCell(cell);

		      p = new Phrase(10, bean.getSol().getSolFisBean().getTitularBean().getDomStatus("S").getEdoDesc(), T6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      table.addCell(cell);

		      p = new Phrase(10, "Código Postal", T6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);

		      p = new Phrase(10, "Teléfono", T6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);

		      p = new Phrase(10, "CURP", T6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      cell.setColspan(2);
		      table.addCell(cell);

		      p = new Phrase(10, "RFC", T6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      cell.setColspan(2);
		      table.addCell(cell);

		      p = new Phrase(10, bean.getSol().getSolFisBean().getTitularBean().getDomStatus("S").getCp(), T6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      table.addCell(cell);

		      p = new Phrase(10, bean.getSol().getSolFisBean().getTitularBean().getTipoTel(1), T6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      table.addCell(cell);

		      p = new Phrase(10, bean.getSol().getSolFisBean().getTitularBean().getPFis().getPFis().getCurp(), T6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      cell.setColspan(2);
		      table.addCell(cell);

		      p = new Phrase(10, bean.getSol().getSolFisBean().getTitularBean().getFis().getRfc(), T6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      cell.setColspan(2);
		      table.addCell(cell);

		      p = new Phrase(10, "Lugar de Nacimiento", T6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);

		      p = new Phrase(10, "Fecha de Nacimineto", T6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);

		      p = new Phrase(10, "Edad", T6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);

		      p = new Phrase(10, "Sexo", T6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);

		      p = new Phrase(10, "Estado Civil", T6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);

		      p = new Phrase(10, "Ocupación", T6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);

		      p = new Phrase(10, "" + bean.getSol().getSolFisBean().getTitularBean().getPFis().getDescNac(), T6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      table.addCell(cell);

		      p = new Phrase(10, bean.getSol().getSolFisBean().getTitularBean().getFis().getFNacio(), T6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      table.addCell(cell);
		      
		      p = new Phrase(10,"" + bean.getSol().getSolFisBean().getTitularBean().getFis().getAge(), T6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      table.addCell(cell);

		      p = new Phrase(10,"" + bean.getSol().getSolFisBean().getTitularBean().getPFis().getSexo(), T6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      table.addCell(cell);

		      p = new Phrase(10, bean.getSol().getSolFisBean().getTitularBean().getPFis().getEdoCiv(), T6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      table.addCell(cell);

		      p = new Phrase(10, bean.getSol().getSolFisBean().getTitularBean().getPFis().getProfesion(), T6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      table.addCell(cell);

		      return table;
		    } catch (Exception e) {
		    	e.printStackTrace();
		      Logger.log(Logger.ERROR, "Error en la creacion de Tabla Contratante PDF" + e.toString());
		      falla++;
		      return null;
		    }
		  }

	/**
	 * Se pone el header
	 * 
	 * @param document
	 * @param bean
	 */    
	private void header(Document document, OperacionBean bean) 
	{	
		Phrase pr;
		try 
		{
			HeaderFooter header;
			pr = new Phrase(7, "\n", T7);
			try 
			{
				Image jpg = Image.getInstance(DataHard.ADDSERV + "logo3.gif");
				jpg.scalePercent(50);
				Chunk ch = new Chunk(jpg, 0, -13);
				pr.add(ch);
			} catch (Exception e) {
				e.printStackTrace();
				Logger.log(Logger.ERROR, "Excepcion que eta ocurriendo por la imagen");
				pr = new Phrase(7, "                               ", T7);
			}
			pr.add(new Phrase(7,"                                                                                              " +
				"                          CONTRATO Nº " + bean.getOper().getNumeroContrato() + "", T7));
			header = new HeaderFooter(pr, false);
			header.setAlignment(HeaderFooter.ALIGN_LEFT);
			header.setBorder(0);
			document.setHeader(header);
			
		} catch (Exception e) {
			e.printStackTrace();
			Logger.log(Logger.ERROR, "Error en la creacion de Header  PDF" + e.toString());
			falla++;
		}
	}

	public ActivacionCenterService getActivaManejador() {
		return activaManejador;
	}

	public void setActivaManejador(ActivacionCenterService activaManejador) {
		this.activaManejador = activaManejador;
	}
}
