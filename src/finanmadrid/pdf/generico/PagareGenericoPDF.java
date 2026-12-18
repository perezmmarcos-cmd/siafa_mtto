package finanmadrid.pdf.generico;

import java.awt.Color;
import java.io.ByteArrayOutputStream;
import java.util.List;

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

import edu.emory.mathcs.backport.java.util.Collections;
import finanmadrid.actions.SiafaAction;
import finanmadrid.beans.activacion.OperacionBean;
import finanmadrid.beans.apertura.solicitud.AvalBean;
import finanmadrid.comun.dominio.DataHard;
import finanmadrid.comun.dominio.Mensajes;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.activacion.ActivacionCenterService;
import finanmadrid.dominio.activacion.ActivacionRecaService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.Amortizaciones;
import finanmadrid.persistencia.pojo.Cotizaciones;
import finanmadrid.persistencia.pojo.FmatfTBitComisionInteres;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.VariantesExtra;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;
import hildebrando.framework.logging.Logger;
import hildebrando.framework.util.ConversionNumeroALetra;

public class PagareGenericoPDF extends SiafaAction {
	ActivacionRecaService activacionRecaManejador; 
	private ActivacionCenterService activaManejador;
	private Font a10, a10n, a10ns, c6n, fbr, a8n, pagina,A9n;
	private boolean saltos = true;
	
	/**
	 * crea fuentes
	 * @param oper
	 * @throws FinanMadridException
	 */
	public void creaFuentes(OperacionBean oper) throws FinanMadridException{
		try 
		{
			int szs[] = {8, 8, 8, 8, 8, 8};
			if(oper.getSol().getOperBean().getExtPays().size() > 9)
			{
				saltos = false;
				for(int i =0; i < (szs.length - 2); i++)
				{	
					szs[i]-= 1; 
				}
				szs[5] = 7; 
			}
			pagina = FontFactory.getFont(FontFactory.HELVETICA, 11, Font.NORMAL, new Color(0x00, 0x00, 0x00));
			a10 = FontFactory.getFont(FontFactory.HELVETICA, szs[0], Font.NORMAL, new Color(0x00, 0x00, 0x00));
			fbr = FontFactory.getFont(FontFactory.HELVETICA, 9, Font.NORMAL, new Color(0x00, 0x00, 0x00));
			a10n = FontFactory.getFont(FontFactory.HELVETICA, szs[1], Font.BOLD, new Color(0x00, 0x00, 0x00));
			a8n = FontFactory.getFont(FontFactory.HELVETICA, szs[2], Font.NORMAL, new Color(0x00, 0x00, 0x00));
			a10ns = FontFactory.getFont(FontFactory.HELVETICA, szs[3], Font.UNDERLINE, new Color(0x00, 0x00, 0x00));
			c6n = FontFactory.getFont(FontFactory.HELVETICA, szs[4], Font.NORMAL, new Color(0x00, 0x00, 0x00));
			A9n = FontFactory.getFont(FontFactory.HELVETICA, 9, Font.NORMAL, new Color(0x00, 0x00, 0x00));

		} catch (Exception e) {
			log.error("PagarePDF en metodo creaFuentes " + e.getMessage());			
		}
	}
	
	/**
	 * inicia ejecución de PDF
	 */
	public ActionForward execute(ActionMapping mapping, ActionForm form,
			HttpServletRequest request, HttpServletResponse response) throws FinanMadridException {
		try {
			generaRelacion(request, response);
		} catch (Exception e) {
			log.error("PagarePDF " + e.getMessage());			
		}	
		
		return null;
	}
	
	/**
	 * genera la relación de tablas
	 * @param req
	 * @param res
	 * @throws FinanMadridException
	 */
	public void generaRelacion(HttpServletRequest req, HttpServletResponse res) throws FinanMadridException{
		try 
		{
	    	OperacionBean oper = activaManejador.mkOpera(Parser.mkLong(req.getParameter("idOper"))); 
	    	Operaciones operaciones = (Operaciones) 
	    	getSiafaManejador().findUniqueByProperties(Operaciones.class, "idOper = ? ", Parser.mkLong(req.getParameter("idOper")));

			creaFuentes(oper);	
			Document document = new Document();
    		ByteArrayOutputStream baos = new ByteArrayOutputStream();
    		PdfWriter writer = PdfWriter.getInstance(document, baos);
    		
    		document.open();
    		document.newPage();
    		document.add(tableEncabezado());
    		document.add(tablaFecha(oper));
    		document.add(tableIDebt(oper));
		    document.add(tablaResumenFechaMonto(operaciones.getProspectoOperaciones().getIdProsOper()));
		    document.add(tablaPagosExtraOrdinarios(operaciones.getProspectoOperaciones().getIdProsOper()));
    		document.add(tableFDebt(oper));
    		document.add(tablaFirmaTitular(oper));
    		List<AvalBean> avales = oper.getSol().getAvales();
    		int inxa = 1;
    		for(AvalBean aval : avales)
    		{
				document.add(tableFirmaPerson(aval, "OBLIGADO SOLIDARIO " + inxa));
				inxa ++;
    		}
    		
    		
			Paragraph pReca	 = new Paragraph("RECA.- "+activacionRecaManejador.obtenerRECA(new Long(oper.getOper().getIdProsOper()))+"",a10);
			
			pReca.add(new Phrase("", a10));
			pReca.setAlignment(Element.ALIGN_LEFT);
			document.add(pReca);
    		

    		if (document != null) 
    		{
    			document.close();
    		}
			
    		res.setContentType("application/pdf");
    		res.setContentLength(baos.size());
    		ServletOutputStream out = res.getOutputStream();
    		baos.writeTo(out);
    		out.flush();
    		
		} catch (Exception e) {
			log.error("PagarePDF en generaRelacion" + e.getMessage());			
		}	
	}
	
	/**
	 * tabla encabezado
	 * @param oper
	 * @param writer
	 * @throws FinanMadridException
	 */
	private Paragraph tableEncabezado()throws FinanMadridException {		
    	try 
    	{
    		Paragraph para = new Paragraph();
    		para.add("");
    		try{
    		para.setAlignment(Element.ALIGN_LEFT);
        	Image jpg;
        	Chunk ch;
        	jpg = Image.getInstance(DataHard.ADDSERV + "logo20240109.gif");
        	jpg.scalePercent(60);
        	ch = new Chunk(jpg, 0, -5);
        	para.add(ch);

    		} catch (Exception e) {
    	    	Logger.log(Logger.ERROR, "Excepcion que esta ocurriendo por la imagen ()");
    	    }
    		return para;
		} catch (Exception e) {
			log.error("PagarePDF en tableEncabezado" + e.getMessage());			
		}
		return null;	
    }
	
	/**
	 * tabla para obtener fecha
	 * @param oper
	 * @return
	 * @throws FinanMadridException
	 */
	public Table tablaFecha(OperacionBean oper)throws FinanMadridException{		
		try {
			Table table = new Table(2);
    		int H2widths[] = {70,30};
    		table.setPadding(1);
		    table.setSpacing(0);
		    table.setBorder(0);
		    table.setWidths(H2widths);
		    table.setWidth(100);
    		
    		Cell cell;
    		Phrase p = null;
    		
    		p = new Phrase(10, "" +
    				"");
			p.add(new Phrase(10, "" +
					"Tel. 55 1100 2400 y 800-388-8080\n" +
					"R.F.C. FME050125MS0\n" +
					"Correo: atencionaclientes@finanmadrid.com.mx\n" +
					"Web: www.finanmadrid.com.mx\n" +
    				"" +
    				"N° CONTRATO: " +""+""+
    				"" +
					"" +
					"" +
					"" +
					"" +
					"" +
					"\n\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\tAnexo 4" +
					"\n\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\tPAGARÉ", a10));
			cell = new Cell();
			cell.add(p);
			cell.setBorderWidth(0);
			cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			table.addCell(cell);

			Operaciones operaciones = 
				(Operaciones) siafaManejador.findUniqueByProperties(Operaciones.class, "idOper = ? ", oper.getOperDB().getIdOper());
			VwProsVehiculoCotizacion vwProsVehiculoCotizacion = 
				(VwProsVehiculoCotizacion) siafaManejador.findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());
			Cotizaciones cotizaciones = 
				(Cotizaciones) siafaManejador.findUniqueByProperties(Cotizaciones.class, "idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());


    		p = new Phrase(10, "\n\n\n\n\n\n\n\n\n");
		    p.add(new Phrase(10, "BUENO POR: ", a10));
			p.add(new Phrase(10, "", a10n));
		    cell = new Cell();
		    cell.add(p);
		    cell.setBorderWidth(0);
		    table.addCell(cell);
		    
		    p = new Phrase(10, "");
		    p.add(new Phrase(10, "" +  
		    		"", a8n));
		    cell = new Cell();
		    cell.add(p);
		    cell.setBorderWidth(0);
		    table.addCell(cell);
		    
    		return table;
		} catch (Exception e) {
			log.error("PagarePDF en tablaFecha" + e.getMessage());	
			return null;
		}	
	}
	
	/**
	 * 1er tabla de parrafo
	 * @param oper
	 * @return
	 * @throws FinanMadridException
	 */
	public Paragraph tableIDebt(OperacionBean oper)throws FinanMadridException{	
		try 
		{
			
			VwProsVehiculoCotizacion vwProsVehiculoCotizacion = 
				(VwProsVehiculoCotizacion) siafaManejador.findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", oper.getProsOper().getIdProsOper());
			Cotizaciones cotizaciones = 
				(Cotizaciones) siafaManejador.findUniqueByProperties(Cotizaciones.class, "idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
			
			Double totalComision  = 0.0;
			totalComision = (cotizaciones.getComisionInteresTotal()==null?0.0:cotizaciones.getComisionInteresTotal())+
			(cotizaciones.getComisionIvaTotal()==null?0.0:cotizaciones.getComisionIvaTotal());
		
			
		    double importe = (double)Parser.redondear(oper.getPagare());
		    importe = importe + totalComision;
		    int pesos = (int)importe;
		    int cents = (int)(Parser.round(importe - pesos) * 100);
		    ConversionNumeroALetra conv = new ConversionNumeroALetra();
		    
			
			Paragraph doc = new Paragraph();
			Paragraph para= new Paragraph();
			if(saltos)
				para.add(new Phrase(10, "Calzada Mariano Escobedo N° 595, Col. Polanco V Sección, Alcaldía Miguel Hidalgo, Ciudad de México C.P. 11560,  a "+""+"", a10));
		    para.add(new Phrase(10, "\nDebo y pagaré incondicionalmente a la orden de ", a10));
		    para.add(new Phrase(10, ""+Mensajes.messages.getMessage("general.razon.social")+"", a10n));
		    para.add(new Phrase(10, ", en su domicilio o en cualquier parte de la República Mexicana la suma de: "+""+"", a10));
		    para.setAlignment(Paragraph.ALIGN_JUSTIFIED);
		    doc.add(para);
		    
		    para= new Paragraph();
		    para.add(new Phrase(10, ""));
		    
		    //int pesos = (int)oper.getPagare();
		    //int cents = (int)(Parser.round(oper.getPagare() - pesos) * 100);
		    //ConversionNumeroALetra conv = new ConversionNumeroALetra();
		    para.add(new Phrase(10, "",a10ns));
		    para.setAlignment(Paragraph.ALIGN_CENTER);
		    doc.add(para);
		    
		    para= new Paragraph();
		    para.add(new Phrase(10, ""));
		    para.add(new Phrase(10, "Que cubriré mediante abonos mensuales consecutivos a partir del día 1 del mes " + 
		    	"" + " del año " + 
		    	"" + ", en la siguiente forma:", a10)); 
		    doc.add(para);
		    doc.setAlignment(Paragraph.ALIGN_JUSTIFIED);
    		return doc;
		} catch (Exception e) {
			log.error("PagarePDF en tableIDebt" + e.getMessage());	
			return null;
		}	
	}

	/**
	 * 2da tabla de parrafo
	 * @param oper
	 * @return
	 * @throws FinanMadridException
	 */
	public Paragraph tableFDebt(OperacionBean oper) throws FinanMadridException{	
		try 
		{
			Paragraph doc = new Paragraph();
			Paragraph para= new Paragraph();
		    //para.add(new Phrase(10, ""));
		    para.add(new Phrase(10, "Los días 1, de cada mes hasta cubrir el importe total de este documento, estipulándose que " +
		    	"a falta de 2 de dichos abonos mensuales, se dará por vencido el saldo total de este Pagaré, con fundamento en lo " +
		    	"dispuesto por el artículo 79 de la Ley General de Títulos y Operaciones de Crédito.", a10));
		    doc.add(para);
		    if(saltos)
		    	doc.add(new Phrase(1, "", fbr));
		    para= new Paragraph();
		    para.add(new Phrase(10,"Este Pagaré es de naturaleza mercantil y representa el saldo de la operación de " +
		    	"financiamiento celebrado por el contratante cuyo número se indica en la parte superior de este documento.",
		    	a10));
		    doc.add(para);
		    if(saltos)
		    	doc.add(new Phrase(10, "", fbr));
		    para= new Paragraph();
		    para.add(new Phrase(10,"La falta de pago oportuno de las obligaciones consignadas de este documento, causaran un " +
		    	"interés moratorio fijo del ", a10));
		    para.add(new Phrase(10,"5.00%", a10n)); 
		    para.add(new Phrase(10," mensual, a partir de la fecha del incurrimiento en mora y hasta la total liquidación del adeudo.",
		    	a10));
		    doc.add(para);
		    if(saltos)
		    	doc.add(new Phrase(10, "", fbr));
		    para= new Paragraph();
		    para.add(new Phrase(10,"Para la solución de cualquier controversia o conflicto que surgiere con motivo de la interpretación o cumplimiento del presente contrato las partes se someten expresamente a las Leyes y Jurisdicción y Competencia de los Tribunales de la Ciudad de México, o los que correspondan al domicilio de “EL CLIENTE SUSCRIPTOR” y/o del “OBLIGADO SOLIDARIO”, en su caso, a elección de la parte actora en el juicio, renunciando al fuero de cualquier otro domicilio que tengan en el presente o que pudieran adquirir en lo futuro.", a10));
		    para.setAlignment(Paragraph.ALIGN_JUSTIFIED);
		    doc.add(para);
		    doc.setAlignment(Paragraph.ALIGN_JUSTIFIED);
    		return doc;
		} catch (Exception e) {
			log.error("PagarePDF en tableFDebt" + e.getMessage());	
			return null;
		}	
	}

	/**
	 * tabla de firma
	 * @param oper
	 * @return
	 * @throws FinanMadridException
	 */
	private Table tablaFirmaTitular(OperacionBean oper)throws FinanMadridException {
		try 
		{
			Table table = new Table(2);
			int H2widths[] = {70,30};
			table.setPadding(2);
		    table.setSpacing(0);
		    table.setBorder(10);
		    table.setWidths(H2widths);
		    table.setWidth(100);
			
			Cell cell;
			Phrase p = null;
			
			p = new Phrase(10, "");
		    p.add(new Phrase(10, "ACEPTANTE SUSCRIPTOR", a10n));
		    cell = new Cell();
		    cell.add(p);
		    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.addCell(cell);
		    
		    p = new Phrase(10, "");
		    p.add(new Phrase(10, "ACEPTO", a10));
		    cell = new Cell();
		    cell.add(p);
		    cell.setBorder(3);
		    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell);
		    
		    p = new Phrase(10, "");
		    p.add(new Phrase(6, "Nombre: "+ "" + "     RFC: " + "", a10));
		    p.add(new Phrase(6, "\nDomicilio: "+ "", a10));
		    p.add(new Phrase(6, "\nColonia: "+ "", a10));
		    p.add(new Phrase(6, "\nPoblación: " + "" + "\nEstado: " + 
		    	"" + " C.P. " + "", a10));
		    cell = new Cell();
		    cell.add(p);
		    table.addCell(cell);
		   
		    
		    p = new Phrase(10, "");
		    cell = new Cell();
		    cell.add(p);
		    table.addCell(cell);
			
			return table;
		} catch (Exception e) {
			log.error("PagarePDF en tablaFirmaTitular" + e.getMessage());	
			return null;
		}	
	}

	/**
	 * tabla firma de aval
	 * @param person
	 * @param rol
	 * @return
	 * @throws FinanMadridException
	 */
	private Table tableFirmaPerson(AvalBean person, String rol)throws FinanMadridException {
		try 
		{
			Table table = new Table(2);
			int H2widths[] = {70,30};
			table.setPadding(2);
		    table.setSpacing(0);
		    table.setBorder(10);
		    table.setWidths(H2widths);
		    table.setWidth(100);
			
			Cell cell;
			Phrase p = null;
			
			p = new Phrase(10, "");
		    p.add(new Phrase(6, rol, a10n));
		    cell = new Cell();
		    cell.add(p);
		    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			table.addCell(cell);
		    
		    p = new Phrase(10, "");
		    p.add(new Phrase(6, "ACEPTO", a10));
		    cell = new Cell();
		    cell.add(p);
		    cell.setBorder(3);
		    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(cell);
		    
		   p = new Phrase(10, "");
		    p.add(new Phrase(6, "Nombre: "+ "" + "     RFC: " + "", a10));
		    p.add(new Phrase(6, "\nCalle: "+ "", a10));
		    p.add(new Phrase(6, "\nColonia: "+ "", a10));
		    p.add(new Phrase(6, "\nPoblación: " + "" + " Estado: " + 
		    	"" + " C.P. " + "", a10));
		    cell = new Cell();
		    cell.add(p);
		    table.addCell(cell);
		   
			return table;
		} catch (Exception e) {
			log.error("PagarePDF en tableFirmaPerson" + e.getMessage());	
			return null;
		}	
	}

	/**
	 * numeracion de hojas
	 * @return
	 * @throws FinanMadridException
	 */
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

	  /**
	   * tablaResumenFechaMonto
	   *
	   * @return Element
	   */
	  @SuppressWarnings("unchecked")
	private Table tablaResumenFechaMonto(Long idProsOper)throws FinanMadridException {
	    try {
	    	
		  VwProsVehiculoCotizacion vwProsVehiculoCotizacion = (VwProsVehiculoCotizacion) getSiafaManejador().findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", idProsOper);
		  Cotizaciones cotizaciones = (Cotizaciones) getSiafaManejador().findUniqueByProperties(Cotizaciones.class, "idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
		  Operaciones operaciones = (Operaciones) getSiafaManejador().findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ? ", idProsOper);
		  List<Amortizaciones> amortizaciones = (List<Amortizaciones>) getSiafaManejador().findByProperties(Amortizaciones.class, "id.operaciones.idOper = ? ", operaciones.getIdOper());

		  Double importe = 0.0;
		  String fechaImporte = "";
		  Double importe2 = 0.0;
		  String fechaImporte2 = "";
		  Double importe3 = 0.0;
		  String fechaImporte3 = "";
		  String fechaImporte4 = "";
		  
	      Table table = new Table(3);
	      int H2widths[] = {
	          50, 25, 15};
	      Cell cell;
	      Phrase p;
	      table.setPadding(1);
	      table.setSpacing(0);
	      table.setBorder(0);
	      table.setWidths(H2widths);
	      table.setWidth(100);

	      p = new Phrase(10, "NÚMERO DE MENSUALIDADES\t\t\t" + "", A9n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
	      cell.setColspan(3);
	      table.addCell(cell);

	      p = new Phrase(10, "", A9n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(10, "FECHA", A9n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(10, "IMPORTE", A9n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(10, "VENCIMIENTO DE MENSUALIDAD\t\t 1", A9n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
	      table.addCell(cell);
	      
	      //Para recibo inicial
	      for (Amortizaciones elemento : amortizaciones) {
	    	  if(new Long(1).equals(elemento.getId().getNumeroRecibo())){
	    		  fechaImporte = Parser.shDate(Parser.getVence(elemento.getFechaFin()));
	    		  break;
	    	  }
		  }
	 
	      for (Amortizaciones elemento : amortizaciones) {
	    	  if(new Long(1).equals(elemento.getId().getNumeroRecibo())){
	    		 importe = elemento.getAmortizacion()+elemento.getInteres()+elemento.getIva();
	    		 break;
	    	  }
		  }
	      
	  	List<FmatfTBitComisionInteres> fmatfTBitComisionInteresCovidLista = (List<FmatfTBitComisionInteres>) 
		getSiafaManejador().findByProperties(FmatfTBitComisionInteres.class, "prospectoOperaciones.idProsOper = ? order by recibo asc  "
				,operaciones.getProspectoOperaciones().getIdProsOper());

		Double comisionInicial =0.0;
		Double comisionFinal =0.0;
		if(!fmatfTBitComisionInteresCovidLista.isEmpty()){
			for (FmatfTBitComisionInteres element : fmatfTBitComisionInteresCovidLista) {
				comisionInicial = (element.getComision()==null?0.0:element.getComision())+(element.getIva_comision()==null?0.0:element.getIva_comision());
				break;
			}
		}
      
		
		List<FmatfTBitComisionInteres> fmatfTBitComisionInteresCovidListaFinal = (List<FmatfTBitComisionInteres>) 
		getSiafaManejador().findByProperties(FmatfTBitComisionInteres.class, "prospectoOperaciones.idProsOper = ? order by recibo desc  "
				,operaciones.getProspectoOperaciones().getIdProsOper());
		if(!fmatfTBitComisionInteresCovidListaFinal.isEmpty()){
			for (FmatfTBitComisionInteres element : fmatfTBitComisionInteresCovidListaFinal) {
				comisionFinal = (element.getComision()==null?0.0:element.getComision())+(element.getIva_comision()==null?0.0:element.getIva_comision());
				break;
			}
		}
	      
	      p = new Phrase(10, "", A9n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);

	      p = new Phrase(10, "", A9n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	      table.addCell(cell);

	      //Para 2do recibo
	      for (Amortizaciones elemento : amortizaciones) {
	    	  if(new Long(2).equals(elemento.getId().getNumeroRecibo())){
	    		  fechaImporte2 = Parser.shDate(Parser.getVence(elemento.getFechaFin()));
	    		  break;
	    	  }
		  }
	 
	      for (Amortizaciones elemento : amortizaciones) {
	    	  if(new Long(2).equals(elemento.getId().getNumeroRecibo())){
	    		 importe2 = elemento.getAmortizacion()+elemento.getInteres()+elemento.getIva();
	    		 break;
	    	  }
		  }
	      
	      //Para Fecha penultimo recibo
	      for (Amortizaciones elemento : amortizaciones) {
	    	  if(new Long(amortizaciones.size()-1).equals(elemento.getId().getNumeroRecibo())){
	    		  fechaImporte4 = Parser.shDate(Parser.getVence(elemento.getFechaFin()));
	    		  break;
	    	  }
		  }
	      
	      p = new Phrase(10, "VENCIMIENTO MENSUALIDAD 2\tA\t" + "", A9n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
	      table.addCell(cell);

	      p = new Phrase(10, "Del\t " + "" + "\t Al\t " +"" , A9n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);

	      p = new Phrase(10,"", A9n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	      table.addCell(cell);

	      
	      p = new Phrase(10, "VENCIMIENTO MENSUALIDAD \t\t" + "", A9n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
	      table.addCell(cell);
	      
	      
	      //Para ultimo recibo
	      Collections.reverse(amortizaciones);
	      
	      for (Amortizaciones elemento : amortizaciones) {
	    	  if(new Long(amortizaciones.size()).equals(elemento.getId().getNumeroRecibo())){
	    		  fechaImporte3 = Parser.shDate(Parser.getVence(elemento.getFechaFin()));
	    		  break;
	    	  }
		  }
	 
	      for (Amortizaciones elemento : amortizaciones) {
	    	  if(new Long(amortizaciones.size()).equals(elemento.getId().getNumeroRecibo())){
	    		 importe3 = elemento.getAmortizacion()+elemento.getInteres()+elemento.getIva();
	    		 break;
	    	  }
		  }
	      
	      p = new Phrase(10, "", A9n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);

	      p = new Phrase(10, "", A9n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	      table.addCell(cell);
	      
	      
	      return table;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error ", "Error en tablaResumenFechaMonto.");
		}
	  }
	
	
		@SuppressWarnings("unchecked")
		public Table tablaPagosExtraOrdinarios(Long idProsOper)throws FinanMadridException{
			try 
			{
				int sfont = 8;
				Font a9n = FontFactory.getFont(FontFactory.HELVETICA, sfont, Font.BOLD, new Color(0x00, 0x00, 0x00));
				
				Table table = new Table(2);
			    int H2widths[] = {50, 50};
			    Cell cell;
			    Phrase p;
			    table.setPadding(1);
			    table.setSpacing(0);
			    table.setBorder(0);
			    table.setWidths(H2widths);
			    table.setWidth(100);

				VwProsVehiculoCotizacion vwProsVehiculoCotizacion = (VwProsVehiculoCotizacion) getSiafaManejador().findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", idProsOper);
				List<VariantesExtra> variantesExtra = (List<VariantesExtra>) getSiafaManejador().findByProperties(VariantesExtra.class, "id.cotizaciones.idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
				
				if(!variantesExtra.isEmpty()){
					
				    p = new Phrase(10, "Pagos Extraordinarios", a9n);
				    cell = new Cell(p);
				    cell.setBorder(0);
				    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
				    cell.setColspan(2);
				    table.addCell(cell);

				    p = new Phrase(10, "FECHA", a9n);
				    cell = new Cell(p);
				    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
				    cell.setBackgroundColor(new Color(192, 192, 192));
				    table.addCell(cell);

				    p = new Phrase(10, "IMPORTE", a9n);
				    cell = new Cell(p);
				    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
				    cell.setBackgroundColor(new Color(192, 192, 192));
				    table.addCell(cell);
					
				    for (VariantesExtra elemento : variantesExtra) {

				    	p = new Phrase(10, "", a9n);
					    cell = new Cell(p);
					    cell.setHorizontalAlignment(Element.ALIGN_LEFT);
					    table.addCell(cell);

					    p = new Phrase(10, "", a9n);
					    cell = new Cell(p);
					    cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
					    table.addCell(cell);
					}
				    
				}
				
			    return table;
			} catch (Exception e) {
				throw new FinanMadridException(e, "error.general", "Error en recibo.");
			}
		}
	
	public void setActivaManejador(ActivacionCenterService activaManejador) {
		this.activaManejador = activaManejador;
	}
	
	public void setActivacionRecaManejador(
			ActivacionRecaService activacionRecaManejador) {
		this.activacionRecaManejador = activacionRecaManejador;
	}
}
