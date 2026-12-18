package finanmadrid.pdf.documentos;

import hildebrando.framework.logging.Logger;

import java.awt.Color;
import java.io.ByteArrayOutputStream;
import java.util.Calendar;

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
import finanmadrid.beans.apertura.solicitud.fisica.BeneficiarioBean;
import finanmadrid.comun.dominio.DataHard;
import finanmadrid.comun.dominio.Mensajes;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.activacion.ActivaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.ext.pojo.ResidenciaMovtosCotizacionExt;
import finanmadrid.persistencia.pojo.CatParentescos;

public class DatosContratantePDF extends SiafaAction {

	
	private Font pagina, t6, t6n, t7n, t7, t7s, t5;
	private int fallas;
	protected int falla;

	private void creaFuentes(HttpServletRequest _req) 
	{
		try 
	    {
			t5 = FontFactory.getFont(FontFactory.TIMES, 6, Font.NORMAL, new Color(0x00, 0x00, 0x00));
			t7s = FontFactory.getFont(FontFactory.TIMES, 7, Font.UNDERLINE, new Color(0x00, 0x00, 0x00));
			t7 = FontFactory.getFont(FontFactory.TIMES, 7, Font.NORMAL, new Color(0x00, 0x00, 0x00));
			t7n = FontFactory.getFont(FontFactory.TIMES, 7, Font.BOLD, new Color(0x00, 0x00, 0x00));
			t6n = FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.BOLD, new Color(0x00, 0x00, 0x00));
			t6 = FontFactory.getFont(FontFactory.TIMES_ROMAN, 6, Font.NORMAL, new Color(0x00, 0x00, 0x00));
			pagina = FontFactory.getFont(FontFactory.HELVETICA, 12, Font.BOLD, new Color(0x00, 0x00, 0x00));
	    } catch (Exception e) {
	    	Logger.log(Logger.ERROR, getClass().getName() + " Error:creaFuentes "+ e.toString());
	    	fallas++;
	    }
	}
	
	public ActionForward init(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException
	{
		try {
			request.getContextPath();
			generaRelacion(request, response);
			return null;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error al Generar Amortizacion.");		}
		
	}
	
	
	
	private void generaRelacion(HttpServletRequest req, HttpServletResponse res) 
	{
		creaFuentes(req);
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
	    	document.add(tablaNumeracionHojas());
			Phrase pr = new Phrase(0, "\n");
			document.add(pr);
			document.add(tableLogos(oper));
			Paragraph p3 = new Paragraph( "\nEsta solicitud debe llenarla el solicitante de su puño y letra y no 	será válida si presenta tachaduras, enmendaduras o se ha omitido " +
				"algún dato.\n", t7n);
			p3.setAlignment(Element.ALIGN_LEFT);
			document.add(p3);
			pr = new Phrase(0, "\n");
			document.add(pr);
	    	
			
			Calendar calendar = Calendar.getInstance();
			calendar.setTime(oper.getOperDB().getFechaFirma());
			
	    	document.add(tablaContratante(oper));
			document.add(tablaBeneficiario(oper));
			document.add(tablaFirmas(oper, calendar));
			pr = new Phrase(0, "");
			p3 = new Paragraph("\n   *Anotar el parentesco con el Solicitante", t6);
			p3.setAlignment(Element.ALIGN_LEFT);
			document.add(p3);
			p3 = new Paragraph("\n\n\"La documentación contractual y la nota técnica que integran este producto, están registrados ante la Comisión Nacional de Seguros y " +
				"Fianzas, de conformidad con lo dispuesto por los Artículos 36, 36-A, 36-B y 36-D de la Ley General de Instituciones y Siciedades Mutualistas de Seguros, " +
				"bajo elo registro número CNSF-S0041-0379-2006 de fecha 19 de junio de 2006\"", t5);
			p3.setAlignment(Element.ALIGN_LEFT);
			document.add(p3);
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
	    } catch (Exception ie) {
	    	Logger.log(Logger.ERROR, "En: " + ie.toString());
	    } 
	}
	
	
	protected Table tablaContratante(OperacionBean bean) 
	{
		try 
		{
			Table table = new Table(6);
		    int H2widths[] = {17, 17, 17, 17, 16, 16};
		    Cell cell;
		    Phrase p;
		    table.setPadding(1);
		    table.setSpacing(0);
		    table.setWidths(H2widths);
		    table.setWidth(100);

		    p = new Phrase(10,"Datos del Contratante (El Contratante es el Solicitante)",t7n);
		    cell = new Cell(p);
		    cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    cell.setColspan(6);
		    table.addCell(cell);

		    p = new Phrase(10, "Nombre(s)", t6n);
		    cell = new Cell(p);
		    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    cell.setBackgroundColor(new Color(192, 192, 192));
		    cell.setColspan(2);
		    table.addCell(cell);

		    p = new Phrase(10, "Apellido Paterno", t6n);
		    cell = new Cell(p);
		    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    cell.setBackgroundColor(new Color(192, 192, 192));
		    cell.setColspan(2);
		    table.addCell(cell);

		    p = new Phrase(10, "Apellido Materno", t6n);
		    cell = new Cell(p);
		    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    cell.setBackgroundColor(new Color(192, 192, 192));
		    cell.setColspan(2);
		    table.addCell(cell);

		    
		    p = new Phrase(10, (bean.getSol().getSolFisBean()==null)?"":bean.getSol().getSolFisBean().getTitularBean().getFis().getNombre(), t6n);
		    cell = new Cell(p);
		    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    cell.setColspan(2);
		    table.addCell(cell);

		    p = new Phrase(10, (bean.getSol().getSolFisBean()==null)?"":bean.getSol().getSolFisBean().getTitularBean().getFis().getPaterno(), t6n);
		    cell = new Cell(p);
		    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    cell.setColspan(2);
		    table.addCell(cell);

		    p = new Phrase(10, (bean.getSol().getSolFisBean()==null)?"":bean.getSol().getSolFisBean().getTitularBean().getFis().getMaterno(), t6n);
		    cell = new Cell(p);
		    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    cell.setColspan(2);
		    table.addCell(cell);

		    p = new Phrase(10, "Domicilio (calle y número)", t6n);
		    cell = new Cell(p);
		    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    cell.setBackgroundColor(new Color(192, 192, 192));
		    cell.setColspan(2);
		    table.addCell(cell);

		    p = new Phrase(10, "Colonia", t6n);
		    cell = new Cell(p);
		    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    cell.setBackgroundColor(new Color(192, 192, 192));
		    cell.setColspan(2);
		    table.addCell(cell);

		    p = new Phrase(10, "Pobleción/Delg./Mpo.", t6n);
		    cell = new Cell(p);
		    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    cell.setBackgroundColor(new Color(192, 192, 192));
		    table.addCell(cell);

		    p = new Phrase(10, "Estado", t6n);
		    cell = new Cell(p);
		    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    cell.setBackgroundColor(new Color(192, 192, 192));
		    table.addCell(cell);

		    p = new Phrase(10, (bean.getSol().getSolFisBean()==null)?"":bean.getSol().getSolFisBean().getTitularBean().getDomStatus("S").getDomicilio(), t6n);
		    cell = new Cell(p);
		    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    cell.setColspan(2);
		    table.addCell(cell);

		    p = new Phrase(10, (bean.getSol().getSolFisBean()==null)?"":bean.getSol().getSolFisBean().getTitularBean().getDomStatus("S").getColDesc(), t6n);
		    cell = new Cell(p);
		    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    cell.setColspan(2);
		    table.addCell(cell);

		    p = new Phrase(10, (bean.getSol().getSolFisBean()==null)?"":bean.getSol().getSolFisBean().getTitularBean().getDomStatus("S").getCdDesc(), t6n);
		    cell = new Cell(p);
		    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell);

		    p = new Phrase(10, (bean.getSol().getSolFisBean()==null)?"":bean.getSol().getSolFisBean().getTitularBean().getDomStatus("S").getEdoDesc(), t6n);
		    cell = new Cell(p);
		    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell);

		    p = new Phrase(10, "Código Postal", t6n);
		    cell = new Cell(p);
		    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    cell.setBackgroundColor(new Color(192, 192, 192));
		    table.addCell(cell);

		    p = new Phrase(10, "Teléfono", t6n);
		    cell = new Cell(p);
		    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    cell.setBackgroundColor(new Color(192, 192, 192));
		    table.addCell(cell);

		    p = new Phrase(10, "CURP", t6n);
		    cell = new Cell(p);
		    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    cell.setBackgroundColor(new Color(192, 192, 192));
		    cell.setColspan(2);
		    table.addCell(cell);

		    p = new Phrase(10, "RFC", t6n);
		    cell = new Cell(p);
		    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    cell.setBackgroundColor(new Color(192, 192, 192));
		    cell.setColspan(2);
		    table.addCell(cell);

		    p = new Phrase(10, (bean.getSol().getSolFisBean()==null)?"":bean.getSol().getSolFisBean().getTitularBean().getDomStatus("S").getCp(), t6n);
		    cell = new Cell(p);
		    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell);

		    p = new Phrase(10, (bean.getSol().getSolFisBean()==null)?"":bean.getSol().getSolFisBean().getTitularBean().getTipoTel(1), t6n);
		    cell = new Cell(p);
		    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell);

		    p = new Phrase(10, (bean.getSol().getSolFisBean()==null)?"":bean.getSol().getSolFisBean().getTitularBean().getPFis().getPFis().getCurp(), t6n);
		    cell = new Cell(p);
		    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    cell.setColspan(2);
		    table.addCell(cell);

		    p = new Phrase(10, (bean.getSol().getSolFisBean()==null)?"":bean.getSol().getSolFisBean().getTitularBean().getFis().getRfc(), t6n);
		    cell = new Cell(p);
		    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    cell.setColspan(2);
		    table.addCell(cell);

		    p = new Phrase(10, "Lugar de Nacimiento", t6n);
		    cell = new Cell(p);
		    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    cell.setBackgroundColor(new Color(192, 192, 192));
		    table.addCell(cell);

	      	p = new Phrase(10, "Fecha de Nacimineto", t6n);
		    cell = new Cell(p);
		    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    cell.setBackgroundColor(new Color(192, 192, 192));
		    table.addCell(cell);

		    p = new Phrase(10, "Edad", t6n);
		    cell = new Cell(p);
		    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    cell.setBackgroundColor(new Color(192, 192, 192));
		    table.addCell(cell);

		    p = new Phrase(10, "Sexo", t6n);
		    cell = new Cell(p);
		    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    cell.setBackgroundColor(new Color(192, 192, 192));
		    table.addCell(cell);

		    p = new Phrase(10, "Estado Civil", t6n);
		    cell = new Cell(p);
		    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    cell.setBackgroundColor(new Color(192, 192, 192));
		    table.addCell(cell);

		    p = new Phrase(10, "Ocupación", t6n);
		    cell = new Cell(p);
		    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    cell.setBackgroundColor(new Color(192, 192, 192));
		    table.addCell(cell);

		    p = new Phrase(10, (bean.getSol().getSolFisBean()==null)?"":""+bean.getSol().getSolFisBean().getTitularBean().getPFis().getDescNac(), t6n);
		    cell = new Cell(p);
		    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell);

		    p = new Phrase(10, (bean.getSol().getSolFisBean()==null)?"":bean.getSol().getSolFisBean().getTitularBean().getFis().getFNacio(), t6n);
		    cell = new Cell(p);
		    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell);

		    p = new Phrase(10,(bean.getSol().getSolFisBean()==null)?"":"" + bean.getSol().getSolFisBean().getTitularBean().getFis().getAge(), t6n);
		    cell = new Cell(p);
		    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell);

		    p = new Phrase(10,(bean.getSol().getSolFisBean()==null)?"":"" + bean.getSol().getSolFisBean().getTitularBean().getPFis().getSexo(), t6n);
		    cell = new Cell(p);
		    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell);

		    p = new Phrase(10, (bean.getSol().getSolFisBean()==null)?"":bean.getSol().getSolFisBean().getTitularBean().getPFis().getEdoCiv(), t6n);
		    cell = new Cell(p);
		    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell);

		    p = new Phrase(10, (bean.getSol().getSolFisBean()==null)?"":bean.getSol().getSolFisBean().getTitularBean().getPFis().getProfesion(), t6n);
		    cell = new Cell(p);
		    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell);

		    return table;
		} catch (Exception e) {
			Logger.log(Logger.ERROR, getClass().getName() + " Error en la creacion de Tabla Contratante PDF" + e.toString());
			falla++;
			return null;
		}
	}
	
	protected Table tableLogos(OperacionBean bean) 
	{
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

	      p = new Phrase(10, ""+Mensajes.messages.getMessage("general.direccion.fiscal")+" " +
	      	"", t6);
	      cell = new Cell();
	      cell.add(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.setBorder(0);
	      table.addCell(cell);

	      p = new Phrase(10, "");
	      p.add(new Phrase(6, "\n\n\nTel. 1100-24-00 Correo: contacto@finanmadrid.com.mx",
	                       t6));
	      p.add(new Phrase("\nWeb: www.finanmadrid.com.mx 800-388-8080\n\n", t6));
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
	    		 bean.getOper().getNumeroContrato(),t6);
	      p.add(new Phrase(10, "                                                                                   No de Poliza:" +
	    		 "      " + bean.getOper().getPolizaVida(), t6));
	      cell = new Cell();
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      cell.add(p);
	      cell.setBorder(0);
	      table.addCell(cell);

	    } catch (Exception e) {
	    	Logger.log(Logger.ERROR, getClass().getName() + " Excepcion que eta ocurriendo por la imagen");
	    }

	    return table;
	  }
	
	
	protected Table tablaBeneficiario(OperacionBean bean) 
	{
	    try 
	    {
	    	Table table = new Table(6);
	    	int H2widths[] = {17, 17, 17, 17, 16, 16};
	    	Cell cell;
	    	Phrase p;
	    	table.setPadding(1);
	    	table.setSpacing(0);
	    	table.setWidths(H2widths);
	    	table.setWidth(100);

	    	p = new Phrase(10, "\nMonto del crédito  ", t7n);
	    	p.add(new Phrase(10, bean.getSol().getOperBean().getToFinan() + "\n", t7s));
	    	cell = new Cell(p);
	    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	    	cell.setBackgroundColor(new Color(192, 192, 192));
	    	cell.setColspan(2);
	    	table.addCell(cell);

	    	p = new Phrase(10, "\nPlazo del crédito  ", t7n);
	    	p.add(new Phrase(10, bean.getSol().getOperBean().getCot().getPlazo() + "\n", t7s));
	    	cell = new Cell(p);
	    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	    	cell.setBackgroundColor(new Color(192, 192, 192));
	    	cell.setColspan(2);
	    	table.addCell(cell);

	    	p = new Phrase(10, "\nPrima Seguro de Vida  ", t7n);
	    	ResidenciaMovtosCotizacionExt beanAcc = bean.getSol().getOperBean().getAccTp(2);
	    	p.add(new Phrase(10, beanAcc.getMonto() + "\n", t7s));
	    	cell = new Cell(p);
	    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	    	cell.setBackgroundColor(new Color(192, 192, 192));
	    	cell.setColspan(2);
	    	table.addCell(cell);

	    	p = new Phrase(10, "Beneficiario Preferente", t7n);
	    	cell = new Cell(p);
	    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	    	cell.setBackgroundColor(new Color(192, 192, 192));
	    	cell.setColspan(6);
	    	table.addCell(cell);

	    	p = new Phrase(10, "Nombre", t7n);
	    	cell = new Cell(p);
	    	cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	    	cell.setColspan(2);
	    	table.addCell(cell);

	    	p = new Phrase(10, "RFC", t7n);
	    	cell = new Cell(p);
	    	cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	    	table.addCell(cell);

	    	p = new Phrase(10, "Edad", t7n);
	    	cell = new Cell(p);
	    	cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	    	table.addCell(cell);

	    	p = new Phrase(10, "Sexo", t7n);
	    	cell = new Cell(p);
	    	cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	    	table.addCell(cell);

	    	p = new Phrase(10, "Parentesco*", t7n);
	    	cell = new Cell(p);
	    	cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	    	table.addCell(cell);

	    	p = new Phrase(10, " "+Mensajes.messages.getMessage("general.razon.social")+"", t7);
	    	cell = new Cell(p);
	    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	    	cell.setColspan(2);
	    	table.addCell(cell);

	    	p = new Phrase(10, "FME050125MS0", t7);
	    	cell = new Cell(p);
	    	cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	    	table.addCell(cell);

	    	p = new Phrase(10, "---------", t7);
	    	cell = new Cell(p);
	    	cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	    	table.addCell(cell);

	    	p = new Phrase(10, "---------", t7);
	    	cell = new Cell(p);
	    	cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	    	table.addCell(cell);

	    	p = new Phrase(10, "---------", t7);
	    	cell = new Cell(p);
	    	cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	    	table.addCell(cell);

	    	p = new Phrase(10, "Designación de Benefiario (s) en caso de remanente", t7n);
	    	cell = new Cell(p);
	    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	    	cell.setBackgroundColor(new Color(192, 192, 192));
	    	cell.setColspan(6);
	    	table.addCell(cell);
	    	if(bean.getSol().getSolFisBean() != null){
	    		
	    	for(BeneficiarioBean benaficiarios : (java.util.List<BeneficiarioBean>)bean.getSol().getSolFisBean().getBenes()) {
		        p = new Phrase(10,benaficiarios.getBene().getName() + "\t", t7);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        table.addCell(cell);
	
		        p = new Phrase(10, benaficiarios.getBene().getBene().getRfc(), t7);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		        table.addCell(cell);
	
		        p = new Phrase(10, "" + benaficiarios.getBene().getAge(), t7);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		        table.addCell(cell);
	
		        p = new Phrase(10, benaficiarios.getBene().getBene().getSexo(), t7);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		        table.addCell(cell);
	
		        CatParentescos parentesco = benaficiarios.getBene().getBene().getCatParentescos(); 
		        p = new Phrase(10, parentesco.getDescripcion() , t7); 
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		        table.addCell(cell);
	    	}

	    	int b = 0;
	    	if (bean.getSol().getSolFisBean().getBenes().size() == 0) 
	    	{
	    		b = 2;
	    	}else if (bean.getSol().getSolFisBean().getBenes().size() == 1) {
	    		b = 1;
	    	}
	    	for (int l = 0; l < b; l++) 
	    	{
	    		p = new Phrase(10, "------------------", t7);
	    		cell = new Cell(p);
	    		cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	    		cell.setColspan(2);
	    		table.addCell(cell);

	    		p = new Phrase(10, "---------", t7);
	    		cell = new Cell(p);
	    		cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	    		table.addCell(cell);

	    		p = new Phrase(10, "---------", t7);
	    		cell = new Cell(p);
	    		cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	    		table.addCell(cell);

	    		p = new Phrase(10, "---------", t7);
	    		cell = new Cell(p);
	    		cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	    		table.addCell(cell);

	    		p = new Phrase(10, "---------", t7);
	    		cell = new Cell(p);
	    		cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	    		table.addCell(cell);
	    	}
	    }
	    	p = new Phrase(10, "El solicitante manifiesta bajo protesta de decir la verdad, que goza de buena salud ya que no padece o se le ha diagnosticado enfermedad alguna en " +
	    		"los últimos dos años o se ha invalidado ya sea parcial, total, temporal y permanentemente.", t7n);
	    	cell = new Cell(p);
	    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	    	cell.setColspan(6);
	    	table.addCell(cell);

	    	return table;
	    } catch (Exception e) {
	    	Logger.log(Logger.ERROR, getClass().getName() + " Error en la creacion de Tabla Beneficiario PDF" + e.toString());
	    	falla++;
	    	return null;
	    }
	}
	
	
	protected Table tablaFirmas(OperacionBean bean, Calendar calendario) 
	{
	    try 
	    {
	    	Table table = new Table(6);
	    	int H2widths[] = {17, 17, 17, 17, 16, 16};
	    	Cell cell;
	    	Phrase p;
	    	table.setPadding(1);
	    	table.setSpacing(0);
	    	table.setWidths(H2widths);
	    	table.setWidth(100);

	    	p = new Phrase(10, ""+Mensajes.messages.getMessage("general.direccion.fiscal")+" a los  " + Parser.getDate(0,calendario.getTime()) + " días del mes de " + 
	    		Parser.getDate(1,calendario.getTime()) + " del año " + Parser.getDate(3,calendario.getTime()) + ". ", t7);
	    	cell = new Cell(p);
	    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	    	cell.setColspan(6);
	    	table.addCell(cell);

	    	p = new Phrase(10, "Firma del Contratante " + bean.getTitular() + "\n\n\n ", t7n);
	    	cell = new Cell(p);
	    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	    	cell.setColspan(6);
	    	table.addCell(cell);

	    	p = new Phrase(10, "Nombre Del Agente", t7n);
	    	p.add(new Phrase(10, "\n"+Mensajes.messages.getMessage("general.razon.social")+"", t7));
	    	cell = new Cell(p);
	    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	    	cell.setColspan(3);
	    	table.addCell(cell);

	    	p = new Phrase(10, "Clave del Agente", t7n);
	    	p.add(new Phrase(10, "\n3315", t7));
	    	cell = new Cell(p);
	    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	    	cell.setColspan(3);
	    	table.addCell(cell);

	    	return table;
	    } catch (Exception e) {
	    	Logger.log(Logger.ERROR, getClass().getName() + " Error en la creacion de Tabla Firma PDF" + e.toString());
	    	falla++;
	    	return null;
	    }
	}
	
	
	
	public Paragraph tablaNumeracionHojas()throws FinanMadridException{
		try {
			Paragraph para = new Paragraph();
			para.add(new Phrase("" ,pagina));
			Paragraph pp = new Paragraph(new Phrase("", pagina));
			para.setAlignment(Element.ALIGN_RIGHT);
			para.add(pp);
			return para;
		
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en tablaNumeracionHojas.");
		}
	}
	
	
	
}
