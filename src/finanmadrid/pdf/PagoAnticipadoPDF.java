package finanmadrid.pdf;

import hildebrando.framework.logging.Logger;
import hildebrando.framework.util.Fechas;

import java.awt.Color;
import java.io.ByteArrayOutputStream;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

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

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.beans.amortizador.PagoBean;
import finanmadrid.beans.consulta.SimuladorPagosBean;
import finanmadrid.comun.dominio.DataHard;
import finanmadrid.comun.dominio.Str;
import finanmadrid.comun.dominio.decora.SimuDeco;
import finanmadrid.comun.dominio.decora.VehiDeco;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.consultas.SimuladorPagosManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;

//@SuppressWarnings("unchecked")
public class PagoAnticipadoPDF extends SiafaBaseAction {

	public Font A6, A8, A10, A6n, A8n, A9n, A10n, A10ns, C6, C6n, C7n, C8, C9n, A7, A8s;
	private SimuladorPagosManejador simuladorPagosManejador;
	
	private void creaFuentes() 
	{
		try 
		{
			A6 = FontFactory.getFont(FontFactory.HELVETICA, 6, Font.NORMAL, new Color(0x00, 0x00, 0x00));
			A7 = FontFactory.getFont(FontFactory.HELVETICA, 7, Font.NORMAL, new Color(0x00, 0x00, 0x00));
			A8 = FontFactory.getFont(FontFactory.HELVETICA, 8, Font.NORMAL, new Color(0x00, 0x00, 0x00));
			A10 = FontFactory.getFont(FontFactory.HELVETICA, 10, Font.NORMAL, new Color(0x00, 0x00, 0x00));
			A6n = FontFactory.getFont(FontFactory.HELVETICA, 6, Font.BOLD, new Color(0x00, 0x00, 0x00));
			A8n = FontFactory.getFont(FontFactory.HELVETICA, 8, Font.BOLD, new Color(0x00, 0x00, 0x00));
			A8s = FontFactory.getFont(FontFactory.HELVETICA, 8, Font.UNDERLINE, new Color(0x00, 0x00, 0x00));
			A9n = FontFactory.getFont(FontFactory.HELVETICA, 9, Font.BOLD, new Color(0x00, 0x00, 0x00));
			A10n = FontFactory.getFont(FontFactory.HELVETICA, 10, Font.BOLD, new Color(0x00, 0x00, 0x00));
			A10ns = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 10, Font.UNDERLINE, new Color(0x00, 0x00, 0x00));
			C6 = FontFactory.getFont(FontFactory.COURIER, 6, Font.NORMAL, new Color(0x00, 0x00, 0x00));
			C6n = FontFactory.getFont(FontFactory.COURIER, 6, Font.BOLD, new Color(0x00, 0x00, 0x00));
			C7n = FontFactory.getFont(FontFactory.COURIER, 7, Font.BOLD, new Color(0x00, 0x00, 0x00));
			C8 = FontFactory.getFont(FontFactory.COURIER, 8, Font.NORMAL, new Color(0x00, 0x00, 0x00));
			C9n = FontFactory.getFont(FontFactory.COURIER, 9, Font.BOLD, new Color(0x00, 0x00, 0x00));
		}catch (Exception e) {
			Logger.log(Logger.ERROR, "error al inicializar fuentes" + e.toString());
		}
	}
  
	@Override
	protected void ejecutarOperacion(BaseForm form, HttpSession session, HttpServletRequest request, HttpServletResponse response) 
		throws ValidationException, FinanMadridException, Exception 
	{
//		SimuladorPagosManejador handler = new SimuladorPagosManejador();
		//ActionErrors errors = new ActionErrors();
		//ActionMessages messages = new ActionMessages();
    	creaFuentes();
    	try {
    		SimuladorPagosBean bean = simuladorPagosManejador.mkPrint(   			Parser.mkLong(request.getParameter("esquema")), 
    			Parser.mkLong(request.getParameter("idProsOper")), 
    			Parser.mkDate(request.getParameter("fechaCalculo")), 
    			Parser.mkDouble(request.getParameter("pago")));

    		Document document = new Document();
    		ByteArrayOutputStream baos = new ByteArrayOutputStream();
    		PdfWriter.getInstance(document, baos);

    		document.open();
    		recibo(document, bean);
    		if (document != null) {
    			document.close();
    		}
    		response.setContentType("application/pdf");
    		response.setContentLength(baos.size());
    		baos.writeTo(response.getOutputStream());
    		form.setForward(null);
    	}catch (Exception e) {
    		e.printStackTrace();
//    		handler.catalogaError(e);
    	}
    }

    /**
     * Descripción: Método que imprime en el documento
     * @param _req HttpServletRequest necesario para obtener la URL dinamica del sitio
     * @param document Document es el documento sobre el cual se imprimiran los datos
     * @throws Exception x
     */

    private void recibo(Document document, SimuladorPagosBean bean) throws Exception 
    {
    	int plazo = bean.obtenPlazo(); 
    	if ( plazo <=36) 
    	{
    		document.newPage();
    	}
    	document.add(tablaEncabezado(Parser.shDate(bean.getFecha())));
		document.add(tablaMaestro(bean));    		
		document.add(tablaDetalle(bean));
		document.add(tablaTitulos());
		document.add(tablaAmortizacion(bean.getAmortiza().getPagos(), 0, plazo <=36 ? plazo : 36));
		document.add(tablaRFC("ORIGINAL"));
	    document.add(tablaVentajas( "ORIGINAL"));
	
    	if (plazo > 36)
    	{
			//document.add(tablaAmortizacion(bean.getAmortiza().getPagos(), 0, 37));
    		document.newPage();
    		document.add(tablaEncabezado(Parser.shDate(bean.getFecha())));
    		document.add(tablaMaestro(bean));    		
    		document.add(tablaDetalle(bean));
    		document.add(tablaTitulos());
    		document.add(tablaAmortizacion(bean.getAmortiza().getPagos(), 36, plazo));
    		document.add(tablaRFC("ORIGINAL"));
    	    document.add(tablaVentajas( "ORIGINAL"));
		}
    }
  /*
    public AmortizadorBean obtenDatos(AmortizadorBean abean) {
		saldoInsolutoC=abean.getMonFinan();
		mensualidadC= Parser.round(abean.getMensExt());
		plazoC=obtenPlazo(abean.getPagos());
		tasa=abean.getTasa()*100;
		return abean;
    }
    public List<PagoBean> creaTablaRecalcular(int plazo, List<VariantesExtra> lstExtra) {
		List<PagoBean> lstDatos = new ArrayList<PagoBean>(); 
		for (int i = 0; i < plazo; i++) 
			lstDatos.add(new PagoBean());
		
		for (VariantesExtra element : lstExtra)
		{
			PagoBean pagoBean = new PagoBean();
			pagoBean.setExtra(element.getImportePago());
			if (element.getId().getNumeroPago()!=0)
			lstDatos.set(Integer.parseInt(element.getId().getNumeroPago().toString())-1, pagoBean);
		}
		return lstDatos;
	}
  /*
    public List<VariantesExtra> obtenerExtra() 
    {
		VariantesExtraExtDAO variantesDAO = new VariantesExtraExtDAO();
		return variantesDAO.findByFecha(idCotizacion, Parser.mkDate(fechaCalculo));
	}
  */
    private Table tablaEncabezado(String fecha) 
    {
    	try {
    		Table table = new Table(2);
    		int H2widths[] = {56, 44};
    		Image jpg;
    		Chunk ch;
    		Cell cell;
    		Phrase p = null;
    		Paragraph pr;
		    table.setPadding(1);
		    //table.setDefaultCellBorder(0);
		    table.setSpacing(0);
		    //table.setDefaultCellBorderWidth(0);
		    table.setBorder(0);
		    table.setWidths(H2widths);
		    table.setWidth(100);
		    try 
		    {
		    	jpg = Image.getInstance(DataHard.ADDSERV + "logo3.gif");
		        jpg.scalePercent(50);
		        ch = new Chunk(jpg, 0, -5);
		        p = new Phrase(10, "\n\n");
		        p.add(ch);
		    }catch (Exception e) {
		        Logger.log(Logger.ERROR, "Excepcion que esta ocurriendo por la imagen .......");
		    }
		    cell = new Cell();
		    cell.setBorder(0);
		    cell.add(p);
		    cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    table.addCell(cell);

		    pr = new Paragraph(new Phrase("COTIZACION", A10n));
		    pr.add(new Phrase("\nMexico D.F. a: ", A8));
		    pr.add(new Phrase(Fechas.strFechaDMA_2(fecha) + " ", A8));
		    pr.setAlignment(Element.ALIGN_RIGHT);
		    cell = new Cell(pr);
		    cell.setBorder(0);
		    cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
		    cell.setRowspan(2);
		    table.addCell(cell);

		    p = new Phrase(10, "");
		    p.add(new Phrase(6, "MANUEL AVILA CAMACHO 50 P 4 LOMAS DE CHAPULTEPEC I SECCION MIGUEL HIDALGO", C6n));
		    p.add(new Phrase("\nMIGUEL HIDALGO DISTRITO FEDERAL 11000 Tel. 1100-24-00 R.F.C. FME050125MSO", C6n));
		    p.add(new Phrase("\nCorreo: contacto@finanmadrid.com.mx Web: www.finanmadrid.com.mx 800-388-8080\n\n", C6n));
		    cell = new Cell();
		    cell.setBorder(0);
		    cell.add(p);
		    table.addCell(cell);

		    return table;
    	}catch (Exception e) {
    		Logger.log(Logger.ERROR, "Error en la creacion de Tabla Encabezado PDF" + e.toString());
    		return null;
    	}
    }

 
    private Table tablaMaestro(SimuladorPagosBean bean) {
    	try {
    		Table table = new Table(4);
    		int H2widths[] = {30, 30, 28, 12};
    		Cell TopLeft;
    		Cell TopLeftMedium;
    		Cell cell1;
    		Cell cell2;
    		Cell cell3;
    		Phrase pTopLeft;
    		Phrase pTopLeftMedium;
    		Phrase p = null;

    		p = new Phrase(10, "");
    		p.add(new Phrase(10, "\t\t\tMarca : "+VehiDeco.getMarca(bean.getFinancia().getVehiculos()), A8n));
    		cell1 = new Cell();
    		cell1.add(p);

    		p = new Phrase(10, "");
    		p.add(new Phrase(10, "Modelo : "+VehiDeco.getModelo(bean.getFinancia().getVehiculos()), A8n));
    		cell2 = new Cell();
    		cell2.setColspan(2);
    		cell2.add(p);

    		p = new Phrase(10, "");
    		p.add(new Phrase(10, "Año : "+VehiDeco.getAnio(bean.getFinancia().getVehiculos())+"", A8n));
    		cell3 = new Cell();
    		cell3.add(p);


    		pTopLeft = new Phrase(10, "\t\t\tTotal a financiar :             ", A8);
    		pTopLeft.add(new Phrase(10, "\n\t\t\tPrimer Mensualidad : ", A8));
    		pTopLeft.add(new Phrase(10, "\n\t\t\tPagos Mensuales de :                 ", A8));
    		pTopLeft.add(new Phrase(10, "\n\t\t\tTasa:                ", A8));
    		pTopLeft.add(new Phrase(10, "\n\t\t\tPlazo:   ", A8));
    		pTopLeft.add(new Phrase(10, "\n\n", A8));


    		pTopLeftMedium = new Phrase(10, "", A8);
    		pTopLeftMedium.add(new Phrase(10,Str.toMoneda(bean.getInsoluto()), A8s));
    		pTopLeftMedium.add(new Phrase(10, "\n" + Str.toMoneda(bean.getOperaciones().getMensualidad()), A8s));
    		pTopLeftMedium.add(new Phrase(10, "\n" + Str.toMoneda(bean.getAmortiza().getMensExt()), A8s));
    		pTopLeftMedium.add(new Phrase(10, "\n" + (bean.getAmortiza().getTasa() * Math.pow(10,2)) + " %",A8s));
    		pTopLeftMedium.add(new Phrase(10, "\n" + bean.getAmortiza().getPlazo(), A8s));
    		pTopLeftMedium.add(new Phrase(10, "   Meses\n", A8n));
    		TopLeft = new Cell(pTopLeft);
    		TopLeftMedium = new Cell(pTopLeftMedium);
    		cell1.setBorder(0);
    		cell2.setBorder(0);
    		cell3.setBorder(0);
    		TopLeft.setBorder(0);
    		TopLeftMedium.setBorder(0);
    		table.setPadding(1);
    		table.setSpacing(1);
    		table.setBorder(1);
    		table.setWidths(H2widths);
    		table.setWidth(100);
    		table.addCell(cell1);
    		table.addCell(cell2);
    		table.addCell(cell3);
    		table.addCell(TopLeft);
    		table.addCell(TopLeftMedium);
    		return table;
    	}catch (Exception E) {
    		Logger.log(Logger.ERROR, "Error en la creacion de TablaMaestro PDF" + E.toString());
    		return null;
    	}
    }
    

    private Table tablaDetalle(SimuladorPagosBean bean) {
    	try {
    		Table table = new Table(6);
    		int H2widths[] = {15, 20, 15, 15, 15, 20};
    		Cell cell;
    		Phrase p;
    		table.setPadding(1);
    		table.setSpacing(0);
    		table.setWidths(H2widths);
    		table.setWidth(100);
    		table.setBackgroundColor(new Color(192,192,192));
      
    		p = new Phrase(10, "TABLA DE AMORTIZACION : " + SimuDeco.getTipo(bean), A8n);
    		cell = new Cell(p);
    		cell.setHorizontalAlignment(Element.ALIGN_CENTER);
    		cell.setColspan(6);
    		table.addCell(cell);
    		return table;
    	}catch (Exception e) {
    		Logger.log(Logger.ERROR,
                 "Error en la creacion de TablaDireccion PDF" + e.toString());
    		return null;
    	}
    }

    private Table tablaTitulos() {
    	try {
    		Table table = new Table(6);
    		int H2widths[] = {10, 15, 15, 15, 15, 15};
    		Cell cell;
    		Phrase p;
    		table.setPadding(1);
    		table.setSpacing(0);
    		table.setWidths(H2widths);
    		table.setWidth(100);
    		table.setBackgroundColor(new Color(192,192,192));

    		p = new Phrase(10, "Recibo #", A7);
    		cell = new Cell(p);
    		cell.setHorizontalAlignment(Element.ALIGN_CENTER);
    		table.addCell(cell);

    		p = new Phrase(10, "Saldo Insoluto", A7);
    		cell = new Cell(p);
    		cell.setHorizontalAlignment(Element.ALIGN_CENTER);
    		table.addCell(cell);

    		p = new Phrase(10, "Amortización", A7);
    		cell = new Cell(p);
    		cell.setHorizontalAlignment(Element.ALIGN_CENTER);
    		table.addCell(cell);

    		p = new Phrase(10, "Interes", A7);
    		cell = new Cell(p);
    		cell.setHorizontalAlignment(Element.ALIGN_CENTER);
    		table.addCell(cell);

    		p = new Phrase(10, "IVA", A7);
    		cell = new Cell(p);
    		cell.setHorizontalAlignment(Element.ALIGN_CENTER);
    		table.addCell(cell);

    		p = new Phrase(10, "Importe", A7);
    		cell = new Cell(p);
    		cell.setHorizontalAlignment(Element.ALIGN_CENTER);
    		table.addCell(cell);
/*
    		p = new Phrase(10, "Fecha de Inicio", A7);
    		cell = new Cell(p);
    		cell.setHorizontalAlignment(Element.ALIGN_CENTER);
    		table.addCell(cell);
*/
    		return table;
    	}catch (Exception E) {
    		Logger.log(Logger.ERROR,"Error en la creacion de TablaDireccion PDF" + E.toString());
    		return null;
    	}
    }

  
    private Table tablaAmortizacion(List<PagoBean> lstPagosBean,int ini, int fin) {
  		try {
  			Table table = new Table(6);
  			int H2widths[] = {10, 15, 15, 15, 15, 15};
  			Cell cell;
  			Phrase p;
  			table.setPadding(1);
  			table.setSpacing(0);
  			table.setWidths(H2widths);
  			table.setWidth(100);
  			table.setBorder(0);
  			//table.setDefaultCellBorder(0);
  			
  			for (int i = ini; i < fin; i++) {
  				PagoBean pagoBean = lstPagosBean.get(i);
       
  				p = new Phrase(10, "" + pagoBean.getInx(), A7);
  				cell = new Cell(p);
  				cell.setBorder(0);
  				cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
  				table.addCell(cell);

  				p = new Phrase(10,Str.toMoneda(pagoBean.getInsol()), A7);
  				cell = new Cell(p);
  				cell.setBorder(0);
  				cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
  				table.addCell(cell);

  				p = new Phrase(10,Str.toMoneda(pagoBean.getAmor()), A7);
  				cell = new Cell(p);
  				cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
  				cell.setBorder(0);
  				table.addCell(cell);

  				p = new Phrase(10, Str.toMoneda(pagoBean.getInter()), A7);
  				cell = new Cell(p);
  				cell.setBorder(0);
  				cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
  				table.addCell(cell);

  				p = new Phrase(10, Str.toMoneda(pagoBean.getIva()), A7);
  				cell = new Cell(p);
  				cell.setBorder(0);
  				cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
  				table.addCell(cell);

  				p = new Phrase(10, Str.toMoneda(pagoBean.getAmor()+pagoBean.getInter()+pagoBean.getIva()), A7);
  				cell = new Cell(p);
  				cell.setBorder(0);
  				cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
  				table.addCell(cell);
/*
  				p = new Phrase(10, "\t\t" + Parser.shDate(pagoBean.getInit()) , A7);
  				cell = new Cell(p);
  				cell.setBorder(0);
  				cell.setHorizontalAlignment(Element.ALIGN_LEFT);
  				table.addCell(cell);          
*/
  			}
  			return table;
  		} catch (Exception e) {
  			Logger.log(Logger.ERROR, "Error en la creacion de tablaAmortizacion PDF" + e.toString());
  			return null;
  		}
  	}
  

    private Table tablaRFC(String Tipo) {
  		try {
  			if (Tipo.equals("COPIA")) {
  				Tipo = Tipo + "     ";
  			}
  			Table table = new Table(2);
  			int H2widths[] = {15, 85};
  			Cell cell;
  			Paragraph pr;
  			table.setPadding(2);
  			//table.setDefaultCellBorder(0);
  			table.setSpacing(0);
  			//table.setDefaultCellBorderWidth(0);
  			table.setBorder(0);
  			table.setWidths(H2widths);
  			table.setWidth(100);

  			pr = new Paragraph(new Phrase("\t\t* La información obtenida es únicamente para efectos ", A7));
  			pr.add(new Phrase("ilustrativos, por lo que no implica ninguna asunción de obligación ", A7));
  			pr.add(new Phrase("ni compromiso por parte de FinanMadrid.", A7));
  			pr.add(new Phrase("\n\t\t* La información de producto y políticas de crédito ", A7));
  			pr.add(new Phrase("contenidas en el simulador están sujetas a cambio sin previo aviso.", A7));
  			pr.add(new Phrase("\n\t\t* La autorización del crédito es una facultad ", A7));
  			pr.add(new Phrase("discrecional de Finanmadrid, por lo que se reserva el ", A7));
  			pr.add(new Phrase("derecho de otorgarla o negarla.", A7));
  			pr.setAlignment(Element.ALIGN_JUSTIFIED_ALL);

  			cell = new Cell(pr);
  			cell.setBorder(0);
  			cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
  			cell.setColspan(2);
  			table.addCell(cell);
  			return table;
  		}catch (Exception e) {
  			Logger.log(Logger.ERROR,
                 "Error en la creacion de Tabla Encabezado PDF" + e.toString());
  			return null;
  		}
  	}


    private Table tablaVentajas(String tipo) {
  		try {
  			if (tipo.equals("COPIA")) {
  				tipo = tipo + "     ";
  			}
  			Table table = new Table(2);
  			int H2widths[] = {15, 85};
  			Cell cell;
  			Paragraph pr;
  			table.setPadding(2);
  			//table.setDefaultCellBorder(0);
  			table.setSpacing(0);
  			//table.setDefaultCellBorderWidth(0);
  			table.setBorder(0);
  			table.setWidths(H2widths);
  			table.setWidth(100);

  			pr = new Paragraph(new Phrase("\n VENTAJAS COMERCIALES", A8n));
  			pr.add(new Phrase("\n* El cliente elige el auto y una agencia donde lo quiere adquirir.", A8n));
  			pr.add(new Phrase("\n* Posibilidad de financiar accesorios automotrices relacionados con el auto adquirido.", A8n));
  			pr.add(new Phrase("\n* No hay penalización por pagos anticipados.", A8n));
  			pr.add(new Phrase("\n* Tasa de interes fija.", A8n));
  			pr.setAlignment(Element.ALIGN_JUSTIFIED_ALL);

  			cell = new Cell(pr);
  			cell.setBorder(0);
  			cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
  			cell.setColspan(2);
  			table.addCell(cell);
  			return table;
  		}catch (Exception e) {
  			Logger.log(Logger.ERROR,"Error en la creacion de Tabla Ventajas PDF" + e.toString());
  			return null;
  		}
  	}

	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {}

	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {}

	public void setSimuladorPagosManejador(
			SimuladorPagosManejador simuladorPagosManejador) {
		this.simuladorPagosManejador = simuladorPagosManejador;
	}

	
}
