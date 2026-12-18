package finanmadrid.pdf.documentos;

import java.awt.Color;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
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
import com.lowagie.text.ListItem;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Phrase;
import com.lowagie.text.Table;
import com.lowagie.text.ZapfDingbatsList;
import com.lowagie.text.pdf.PdfWriter;

import edu.emory.mathcs.backport.java.util.Collections;
import finanmadrid.actions.SiafaAction;
import finanmadrid.comun.dominio.DataHard;
import finanmadrid.comun.dominio.Mensajes;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes.TipoPolizaCotizador;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.amortizador.AmortizacionService;
import finanmadrid.dominio.consultas.ConsultaDetalleOperacionService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.Amortizaciones;
import finanmadrid.persistencia.pojo.AmortizacionesId;
import finanmadrid.persistencia.pojo.Cotizaciones;
import finanmadrid.persistencia.pojo.FmatFtBitMensualidadNivelada;
import finanmadrid.persistencia.pojo.FmatfTBitComisionInteres;
import finanmadrid.persistencia.pojo.FmatftMensualidadNivelada;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.SqlDatosCotizacion;
import finanmadrid.persistencia.pojo.VariantesExtra;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;
import finanmadrid.persistencia.pojo.cobros.referencia.FmatfTReferenciasPagosStp;
import hildebrando.framework.logging.Logger;

public class EmisionCartaPDF extends SiafaAction {
	private static Log log = LogFactory.getLog(EmisionCartaPDF.class);
	private ConsultaDetalleOperacionService consultaDetalleOperacionManejador;
	private AmortizacionService amortizacionManejador;

	public EmisionCartaPDF() {
	
	}

	//private static final long serialVersionUID = 1L;
	private Font  A9n, A10n, C6n, A8n, pagina;
	
	/**
	 * Ejecución Inicial
	 */
	public ActionForward execute(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		log.info("EmisionCartaPDF" +": Generando Carta de Referencias Bancarias..");
		try {
			generaRelacion(request, response);
		} catch (Exception e) {
			log.error("Al Ingresar a la pantalla execute, " + e.getMessage());			
		}
		  return null;
	}

	/**
	 * Crear Fuentes
	 */
	public void creaFuentes()throws FinanMadridException{
		  try {
			  pagina = FontFactory.getFont(FontFactory.HELVETICA, 12, Font.BOLD, new Color(0x00, 0x00, 0x00));
			  A9n = FontFactory.getFont(FontFactory.HELVETICA, 8, Font.BOLD, new Color(0x00, 0x00, 0x00));
			  A10n = FontFactory.getFont(FontFactory.HELVETICA, 8, Font.BOLD, new Color(0x00, 0x00, 0x00));
			  C6n = FontFactory.getFont(FontFactory.COURIER, 6, Font.BOLD, new Color(0x00, 0x00, 0x00));
			  A8n = FontFactory.getFont(FontFactory.HELVETICA, 7, Font.BOLD, new Color(0x00, 0x00, 0x00));
			} catch (Exception e) {
				log.error("Al Ingresar a la pantalla creaFuentes, " + e.getMessage());			
			}
	  }

  public void generaRelacion(HttpServletRequest req, HttpServletResponse res) throws FinanMadridException{
    try {
      creaFuentes();
      Long idOper= Parser.mkLong(req.getParameter("idOper"));

      Document document = new Document();
      ByteArrayOutputStream baos = new ByteArrayOutputStream();
      PdfWriter.getInstance(document, baos);

      document.open();
      recibo(req, document,idOper);

      if (document != null) {
        document.close();
      }

        res.setContentType("application/pdf");
        res.setContentLength(baos.size());
        ServletOutputStream out = res.getOutputStream();
        baos.writeTo(out);
        out.flush();
      
	} catch (Exception e) {
		throw new FinanMadridException(e, "error.general", "Error en generaRelacion.");
	}
  }

  /**
   * 
   * @param req
   * @param oper
   * @param document
   * @throws Exception
   */
  public void recibo(HttpServletRequest req, Document document,Long idOper) throws FinanMadridException {
	  try {
		  Operaciones operaciones = (Operaciones) getSiafaManejador().findUniqueByProperties(Operaciones.class, "idOper = ? ", idOper);
		  
		    document.newPage();
		    document.add(tablaNumeracionHojas());
		    document.add(tablaEncabezado(req));
		    document.add(tablaNombreCliente(req,idOper));
		    document.add(tablaRFC(req));
		    document.add(tablaReferenciasBancarias(idOper));
		    document.add(tablaTitResumenFechaMonto());
		    document.add(tablaResumenFechaMonto(operaciones.getProspectoOperaciones().getIdProsOper()));
		    document.add(tablaPagosExtraOrdinarios(operaciones.getProspectoOperaciones().getIdProsOper()));
		    document.add(tablaPagosAnticipados());
		    document.add(tablaVentajas(req,operaciones.getProspectoOperaciones().getIdProsOper()));
		
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en recibo.");
		}
  }
  
  
	public Table tablaReferenciasBancarias(Long idOper)throws FinanMadridException {
	    try 
	    {
			  Operaciones operaciones = (Operaciones) getSiafaManejador().findUniqueByProperties(Operaciones.class, "idOper = ? ", idOper);
			  
			  FmatfTReferenciasPagosStp referenciaStp = (FmatfTReferenciasPagosStp) getSiafaManejador().findUniqueByProperties(FmatfTReferenciasPagosStp.class, "idOper = ? ", idOper); 
	    	
			  Table table = new Table(2);
	    	int H2widths[] = {70, 25};
	    	Image jpg;
	    	Chunk chs[] = new Chunk[6];
	    	Cell cell;
	    	Phrase p;
	    	table.setPadding(2);
	    	table.setSpacing(0);
	    	table.setBorder(0);
	    	table.setWidths(H2widths);
	    	table.setWidth(100);
	    	try 
	    	{
	    		
	    		
	    		jpg = Image.getInstance(DataHard.ADDSERV + "banamex.jpg");
	    		jpg.scalePercent(50);
	    		chs[0] = new Chunk(jpg, 0, -5);
	    		jpg = Image.getInstance(DataHard.ADDSERV + "bancomer.jpg");
	    		jpg.scalePercent(50);
	    		chs[2] = new Chunk(jpg, 0, -5);
//	    		jpg = Image.getInstance(DataHard.ADDSERV + "scotiabank.jpg");
//	    		jpg.scalePercent(50);
//	    		chs[3] = new Chunk(jpg, 0, -5);
//	    		jpg = Image.getInstance(DataHard.ADDSERV + "serfin.jpg");
//	    		jpg.scalePercent(50);
//	    		chs[4] = new Chunk(jpg, 0, -5);
	    	} catch (Exception e) {
	    		Logger.log(Logger.ERROR, "Excepcion que eta ocurriendo por la imagen.");
	    		for(int i=0; i <chs.length; i++)
	    		{
	    			if(chs[i]== null)
	    				chs[i] = new Chunk();
	    		}
	    	}
	    	p = new Phrase();
	    	p.add(new Phrase("\n\n"));
	    	
	    	p.add(new Phrase("        CLABE"));

	    	if(referenciaStp!=null) {
	    		p.add(new Phrase(" STP: " + referenciaStp.getReferencia() + "\n\n"));
	    	}else {
	    		p.add(new Phrase(" "));
	    	}
	    	
//	    	p.add(new Phrase("     CIE: 664332 REF: " + operaciones.getReferenciaUnica() + "\n\n"));
//	    	p.add(chs[3]);
//	    	p.add(new Phrase("     CONV. 2489 REF: " + operaciones.getReferenciaUnica() + " \n\n"));
//	    	p.add(chs[4]);
//	    	p.add(new Phrase("     CTA:65501701987 REF: " + operaciones.getReferenciaUnica() + " \n\n"));
	    	cell = new Cell(p);
	    	cell.setColspan(2);
	    	cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	    	table.addCell(cell);
	    	return table;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en tablaReferenciasBancarias.");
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

			    	p = new Phrase(10, Parser.shDate(Parser.getVence(Parser.obtenerUltimoDiaXmes(elemento.getFechaPago()))), a9n);
				    cell = new Cell(p);
				    cell.setHorizontalAlignment(Element.ALIGN_LEFT);
				    table.addCell(cell);

				    p = new Phrase(10, Parser.toFmtMoneda(elemento.getImportePago()), a9n);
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
  
	
	
   /**
    * Genera tabla de encabezado	
    * @param req
    * @return
    */
  public Table tablaEncabezado(HttpServletRequest req)throws FinanMadridException{
    try 
    {
      Table table = new Table(1);
      int H2widths[] = {100};
      Image jpg;
      Chunk ch;
      Cell cell;
      Phrase p = null;
      table.setPadding(1);
      table.setSpacing(0);
      table.setBorder(0);
      table.setWidths(H2widths);
      table.setWidth(100);

      try 
      { 
        jpg = Image.getInstance(DataHard.ADDSERV + "logo20240109.gif");
        jpg.scalePercent(60);
        ch = new Chunk(jpg, 0, -5);
        p = new Phrase(10, "\n");
        p.add(ch);
      } catch (Exception e) {
        Logger.log(Logger.ERROR, "Excepcion que esta ocurriendo por la imagen." + e.toString());
        p = new Phrase(10, "");
      }

      cell = new Cell();
      cell.add(p);
      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
      cell.setBorder(0);
      table.addCell(cell);
      p = new Phrase(10, "");
      p.add(new Phrase(6, "\n", C6n));
      cell = new Cell();
      cell.add(p);
      cell.setBorder(0);
      table.addCell(cell);

      return table;
	} catch (Exception e) {
		throw new FinanMadridException(e, "error ", "Error en tablaEncabezado.");
	}
  }

  /**
   * Se obtiene fecha firma y nombre del titular
   * @param req
   * @param oper
   * @return
   */
  public Paragraph tablaNombreCliente(HttpServletRequest req, Long idOper)throws FinanMadridException{
	  try {
		  String nombreCompleto = "";
		  Operaciones operaciones = (Operaciones) getSiafaManejador().findUniqueByProperties(Operaciones.class, "idOper = ? ", idOper);
		  VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) getSiafaManejador().findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());
		  nombreCompleto = vwClientesProspecto.getNombre()+" "+(vwClientesProspecto.getPaterno()==null?"":vwClientesProspecto.getPaterno())+" "+(vwClientesProspecto.getMaterno()==null?"":vwClientesProspecto.getMaterno()); 

		  Paragraph pr = new Paragraph(new Phrase(""+""+"A " +
			Parser.lnDate(operaciones.getFechaFirma()), A10n));
		  pr.add(new Phrase("\nApreciado Sr(a): " + nombreCompleto + "\t\t\t\t\t\t\t\t\t\tContrato: " + 
				  operaciones.getNumeroContrato(), A10n));
		  pr.setAlignment(Element.ALIGN_JUSTIFIED);

		  return pr;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error ", "Error en tablaNombreCliente.");
		}
  }

  /**
   * Descripción: Método que pone la imagen de las tijeras que simulan el corte de hoja
   * @param _req x
   * @param  Tipo x
   * @return Table table
   */
  public Paragraph tablaRFC(HttpServletRequest req)throws FinanMadridException{
    try {
    	Paragraph pr = new Paragraph(new Phrase("\n\t\t\t\t Para simplificar el proceso de pago de sus respectivas mensualidades " +
    		"en el banco se ha generado una referencia única por la vida del contrato, contando con la siguiente " +
    		"opcion:\n\t\t ", A10n));
    	pr.setAlignment(Element.ALIGN_JUSTIFIED);
      return pr;
	} catch (Exception e) {
		throw new FinanMadridException(e, "error ", "Error en tablaRFC.");
	}
  }


  /**
   * tabla de pagos anticipados
   * @return
   */
  private Paragraph tablaPagosAnticipados()throws FinanMadridException{
	  try 
	  {
		  Paragraph pr = new Paragraph(new Phrase("Especificación de pagos anticipados: ", A8n));
		  ZapfDingbatsList items = new ZapfDingbatsList(42,15);

	      items.add(new ListItem("No hay penalización por pagos anticipados. ",A8n));
	      items.add(new ListItem("Estar al corriente en sus pagos. ",A8n));
	      items.add(new ListItem("El importe mínimo para un pago anticipado debe ser equivalente al importe de la mensualidad " +
	      		"efectuado en una sola exhibición, mismo que se aplicará con reducción de plazo salvo indicación del cliente, A " +
	      		"excepción de operaciones con pagos extraordinarios que solo se aplicarán a reducción de plazo.",A8n));
	      items.add(new ListItem("Si el importe es menor a una mensualidad se aplicarán al pago de su siguiente cuota, al cubrir 1 " +
	      		"mensualidad adelantada el siguiente pago se tomará al capital con reducción de plazo.",A8n));
	      pr.add(items);
	      pr.add(new Phrase("\n", A8n));
	      pr.add(new Phrase("También si lo prefiere puede realizar su pago mediante alguna de las siguientes opciones:", A8n));
	      items = new ZapfDingbatsList(42,15);
	      items.add(new ListItem("Por Internet usando el número de convenio.",A8n));
	      items.add(new ListItem("Domiciliación con cargo automático a su cuenta.",A8n));
	      pr.add(items);	 
	      pr.setAlignment(Element.ALIGN_JUSTIFIED);

	      return pr;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error ", "Error en tablaRFC.");
		}

	  }

  /**
   * tabla para fecha de vencimiento
   * @return
   */
  public Paragraph tablaTitResumenFechaMonto() throws FinanMadridException{
    try {
      Paragraph pr = new Paragraph(new Phrase(10, "FECHAS DE VENCIMIENTO\n", A9n));
      return pr;

	} catch (Exception e) {
		throw new FinanMadridException(e, "error ", "Error en tablaRFC.");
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
	  ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) getSiafaManejador().findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ",operaciones.getProspectoOperaciones().getIdProsOper());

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

      p = new Phrase(10, "NÚMERO DE MENSUALIDADES\t\t\t" + cotizaciones.getPlazo(), A9n);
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
      
      p = new Phrase(10, fechaImporte, A9n);
      cell = new Cell(p);
      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
      table.addCell(cell);

      p = new Phrase(10, Parser.toFmtMoneda(importe+comisionInicial), A9n);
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
      
      p = new Phrase(10, "VENCIMIENTO MENSUALIDAD 2\tA\t" + (amortizaciones.size()-1), A9n);
      cell = new Cell(p);
      cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
      table.addCell(cell);

      p = new Phrase(10, "Del\t " + fechaImporte2 + "\t Al\t " +fechaImporte4 , A9n);
      cell = new Cell(p);
      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
      table.addCell(cell);

      if(TipoPolizaCotizador.ANUAL_NIVELADO.getId().equals(prospectoOperaciones.getFmatfTCatTipoPoliza().getIdTipoPoliza())){
          p = new Phrase(10,Parser.toFmtMoneda(cotizaciones.getMensualidad()), A9n);
          cell = new Cell(p);
          cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
          table.addCell(cell);
      }else {
          p = new Phrase(10,Parser.toFmtMoneda(importe2+comisionInicial), A9n);
          cell = new Cell(p);
          cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
          table.addCell(cell);
      }
      


      
      p = new Phrase(10, "VENCIMIENTO MENSUALIDAD \t\t" + (amortizaciones.size()), A9n);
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
      
      p = new Phrase(10, fechaImporte3, A9n);
      cell = new Cell(p);
      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
      table.addCell(cell);
      
      
      
	    Double sumaCapital = 0.0;
	    Double sumaMensualidad = 0.0;
	    
        Double mensualidadVida = 0.0;
        Double mensualidadAuto = 0.0;
      
		List<Amortizaciones> recibosListVidaDoceMeses = new ArrayList<Amortizaciones>();
		List<Amortizaciones> recibosListAutoDoceMeses = new ArrayList<Amortizaciones>();
		List<Amortizaciones> amortizacionesListaContrato  = new ArrayList<Amortizaciones>();
		Map<Date,Double> extraordinariosDoceMesesVacio = new HashMap<Date, Double>();

		if(TipoPolizaCotizador.ANUAL_NIVELADO.getId().equals(prospectoOperaciones.getFmatfTCatTipoPoliza().getIdTipoPoliza())){
		
			
					FmatftMensualidadNivelada fmatftMensualidadNivelada = (FmatftMensualidadNivelada) siafaManejador.findUniqueByProperties(FmatftMensualidadNivelada.class, "prospectoOperaciones.idProsOper = ? ",prospectoOperaciones.getIdProsOper());
					
					SqlDatosCotizacion datosCotizacion = consultaDetalleOperacionManejador.obtenerDatosGeneralesCotizacion(prospectoOperaciones.getIdProsOper());
					
					List<FmatFtBitMensualidadNivelada> obtenerMensualidadesList = (List<FmatFtBitMensualidadNivelada>) siafaManejador.findByProperties(FmatFtBitMensualidadNivelada.class, "prospectoOperaciones.idProsOper = ? order by idBitMensualidadNivelada desc ",prospectoOperaciones.getIdProsOper());
					if(!obtenerMensualidadesList.isEmpty()) {
						for (FmatFtBitMensualidadNivelada element : obtenerMensualidadesList) {
							mensualidadVida = element.getMensualidadVidaActual();
							mensualidadAuto = element.getMensualidadAutoActual();
							break;
						}
					}
			        
					if(mensualidadVida > 0.0) {
						recibosListVidaDoceMeses = amortizacionManejador.generarTablaAmortizacionDoceMeses(operaciones.getIdOper(), SiafaConstantes.UNO_LONG, operaciones.getFechaFirma(), mensualidadVida, datosCotizacion.getTasa()/100, datosCotizacion.getIva(), (fmatftMensualidadNivelada.getMontoUnitarioVida()==null?0.0:fmatftMensualidadNivelada.getMontoUnitarioVida()), extraordinariosDoceMesesVacio);
					}
	
					if(mensualidadAuto > 0.0) {
						recibosListAutoDoceMeses = amortizacionManejador.generarTablaAmortizacionDoceMeses(operaciones.getIdOper(), SiafaConstantes.UNO_LONG, operaciones.getFechaFirma(), mensualidadAuto, datosCotizacion.getTasa()/100, datosCotizacion.getIva(), (fmatftMensualidadNivelada.getMontoSubsecuentes()==null?0.0:fmatftMensualidadNivelada.getMontoSubsecuentes()), extraordinariosDoceMesesVacio);
					}
					
					amortizacionesListaContrato = (List<Amortizaciones>) siafaManejador.findByProperties(Amortizaciones.class, "id.operaciones.idOper = ? ",operaciones.getIdOper());
					
					long   totalTablasParaConstruir = amortizacionesListaContrato.size()-12;
					totalTablasParaConstruir = totalTablasParaConstruir / 12L;
	
					List<Amortizaciones> tablaFinalVida = new ArrayList<Amortizaciones>();
					List<Amortizaciones> tablaIntermediaVidaDoce = new ArrayList<Amortizaciones>();
					tablaIntermediaVidaDoce.addAll(recibosListVidaDoceMeses);
					
					int controlRecibosVida = 12;
					int controlRecibosVidaMemoria = 0;
	
					if(!tablaIntermediaVidaDoce.isEmpty()) {
					
						for (int i = 0; i < totalTablasParaConstruir; i++) {
							for (Amortizaciones element : tablaIntermediaVidaDoce) {
								
								Amortizaciones pagoBean = new Amortizaciones();
								controlRecibosVida++;
								
								pagoBean.setId(new AmortizacionesId());
								pagoBean.getId().setNumeroRecibo(new Long(controlRecibosVida));
								pagoBean.getId().setOperaciones((element.getId().getOperaciones()));
								pagoBean.getId().setIdOPer(element.getIdOper());
								pagoBean.setInsoluto(element.getInsoluto());
								pagoBean.setAmortizacion(element.getAmortizacion());
								pagoBean.setInteres(element.getInteres());
								pagoBean.setIva(element.getIva());
								pagoBean.setExtra(element.getExtra());
								pagoBean.setFechaFin(null);
								pagoBean.setFechaInicio(null);
								pagoBean.setCatStatusRecibo(element.getCatStatusRecibo());
								pagoBean.setCatTiposAmortizacion(element.getCatTiposAmortizacion());
								pagoBean.setProvision(element.getProvision());
								pagoBean.setComisionApertura(element.getComisionApertura());
								pagoBean.setComisionCedida(element.getComisionCedida());
								tablaFinalVida.add(controlRecibosVidaMemoria,pagoBean);
								controlRecibosVidaMemoria++;
							}
							
						}	
					}
					
					List<Amortizaciones> tablaFinalAuto = new ArrayList<Amortizaciones>();
					List<Amortizaciones> tablaIntermediaAutoDoce = new ArrayList<Amortizaciones>();
					tablaIntermediaAutoDoce.addAll(recibosListAutoDoceMeses);
					
					int controlRecibosAuto = 12;
					int controlRecibosAutoMemoria = 0;
					
					if(!tablaIntermediaAutoDoce.isEmpty()) {
						
						for (int i = 0; i < totalTablasParaConstruir; i++) {
							for (Amortizaciones element : tablaIntermediaAutoDoce) {
								
								Amortizaciones pagoBean = new Amortizaciones();
								controlRecibosAuto++;
								
								pagoBean.setId(new AmortizacionesId());
								pagoBean.getId().setNumeroRecibo(new Long(controlRecibosAuto));
								pagoBean.getId().setOperaciones((element.getId().getOperaciones()));
								pagoBean.getId().setIdOPer(element.getIdOper());
								pagoBean.setInsoluto(element.getInsoluto());
								pagoBean.setAmortizacion(element.getAmortizacion());
								pagoBean.setInteres(element.getInteres());
								pagoBean.setIva(element.getIva());
								pagoBean.setExtra(element.getExtra());
								pagoBean.setFechaFin(null);
								pagoBean.setFechaInicio(null);
								pagoBean.setCatStatusRecibo(element.getCatStatusRecibo());
								pagoBean.setCatTiposAmortizacion(element.getCatTiposAmortizacion());
								pagoBean.setProvision(element.getProvision());
								pagoBean.setComisionApertura(element.getComisionApertura());
								pagoBean.setComisionCedida(element.getComisionCedida());
								tablaFinalAuto.add(controlRecibosAutoMemoria,pagoBean);
								controlRecibosAutoMemoria++;
							}
						}	
					}
					
					System.out.println("principal......................................");
					
					//Operaciones operaciones =  (Operaciones) siafaManejador.findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ? ", prospectoOperaciones.getIdProsOper());
					
					//List<Amortizaciones> amortizacionesListaContrato = (List<Amortizaciones>) siafaManejador.findByProperties(Amortizaciones.class, "id.operaciones.idOper = ? ",operaciones.getIdOper());
					
					for (Amortizaciones element : amortizacionesListaContrato) {
						System.out.println(""+element.getId().getNumeroRecibo()+" : "+Parser.round2(element.getInsoluto())+" : "+Parser.round2(element.getAmortizacion())+" : "+Parser.round2(element.getInteres())+" : "+Parser.round2(element.getIva())+" : "+Parser.round2(element.getExtra())+" : "+Parser.round2(element.getAmortizacion()+Parser.round2(element.getInteres()+Parser.round2(element.getIva()+Parser.round2(element.getExtra())))));
						
					}
					
					System.out.println("vida......................................");
					
					for (Amortizaciones element : tablaFinalVida) {
						System.out.println(""+element.getId().getNumeroRecibo()+" : "+Parser.round2(element.getInsoluto())+" : "+Parser.round2(element.getAmortizacion())+" : "+Parser.round2(element.getInteres())+" : "+Parser.round2(element.getIva())+" : "+Parser.round2(element.getExtra())+" : "+Parser.round2(element.getAmortizacion()+Parser.round2(element.getInteres()+Parser.round2(element.getIva()+Parser.round2(element.getExtra())))));
						
					}
					
					System.out.println("auto......................................");
					
					for (Amortizaciones element : tablaFinalAuto) {
						System.out.println(""+element.getId().getNumeroRecibo()+" : "+Parser.round2(element.getInsoluto())+" : "+Parser.round2(element.getAmortizacion())+" : "+Parser.round2(element.getInteres())+" : "+Parser.round2(element.getIva())+" : "+Parser.round2(element.getExtra())+" : "+Parser.round2(element.getAmortizacion()+Parser.round2(element.getInteres()+Parser.round2(element.getIva()+Parser.round2(element.getExtra())))));
						
					}
					
					VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) siafaManejador.findUniqueByProperties(VwClientesProspecto.class, "prospectoOperaciones.idProsOper = ? ",prospectoOperaciones.getIdProsOper());
					if(TipoPersona.FISICA.getId().equals(vwClientesProspecto.getTp())) {
						
					    //suma por recibo de tabla base contra tabla de vida
						for (Amortizaciones element : amortizacionesListaContrato) {
							for (Amortizaciones elementVida : tablaFinalVida) {
								if(element.getId().getNumeroRecibo().equals(elementVida.getId().getNumeroRecibo())){
									
									element.setAmortizacion((element.getAmortizacion())+elementVida.getAmortizacion());
									element.setExtra((element.getExtra()+elementVida.getExtra()));
									element.setInsoluto((element.getInsoluto()+elementVida.getInsoluto()));
									element.setInteres((element.getInteres()+elementVida.getInteres()));
									element.setIva((element.getIva()+elementVida.getIva()));
								}
							}
						}
						
					}else if(TipoPersona.MORAL.getId().equals(vwClientesProspecto.getTp())) {
						System.out.println("no se suma lista de vida xq es moral...");
					}
					
					System.out.println("final a......................................");
					
					for (Amortizaciones element : amortizacionesListaContrato) {
						System.out.println(""+element.getId().getNumeroRecibo()+" : "+Parser.round2(element.getInsoluto())+" : "+Parser.round2(element.getAmortizacion())+" : "+Parser.round2(element.getInteres())+" : "+Parser.round2(element.getIva())+" : "+Parser.round2(element.getExtra())+" : "+Parser.round2(element.getAmortizacion()+Parser.round2(element.getInteres()+Parser.round2(element.getIva()+Parser.round2(element.getExtra())))));
						
					}
					
					//suma por recibo de tabla base contra tabla de auto
					for (Amortizaciones element : amortizacionesListaContrato) {
						for (Amortizaciones elementAuto : tablaFinalAuto) {
							if(element.getId().getNumeroRecibo().equals(elementAuto.getId().getNumeroRecibo())){
								
								element.setAmortizacion((element.getAmortizacion())+elementAuto.getAmortizacion());
								element.setExtra((element.getExtra()+elementAuto.getExtra()));
								element.setInsoluto((element.getInsoluto()+elementAuto.getInsoluto()));
								element.setInteres((element.getInteres()+elementAuto.getInteres()));
								element.setIva((element.getIva()+elementAuto.getIva()));
							}
						}
					}
					
					System.out.println("final b......................................");
					
					for (Amortizaciones element : amortizacionesListaContrato) {
						System.out.println(""+element.getId().getNumeroRecibo()+" : "+Parser.round2(element.getInsoluto())+" : "+Parser.round2(element.getAmortizacion())+" : "+Parser.round2(element.getInteres())+" : "+Parser.round2(element.getIva())+" : "+Parser.round2(element.getExtra())+" : "+Parser.round2(element.getAmortizacion()+Parser.round2(element.getInteres()+Parser.round2(element.getIva()+Parser.round2(element.getExtra())))));
						sumaCapital = sumaCapital + element.getAmortizacion();
					    sumaMensualidad = sumaMensualidad + (element.getAmortizacion()+element.getInteres()+element.getIva());
					}
					
		
		}
      
		if(TipoPolizaCotizador.ANUAL_NIVELADO.getId().equals(prospectoOperaciones.getFmatfTCatTipoPoliza().getIdTipoPoliza())){
			
			  Double capital = amortizacionesListaContrato.get(amortizacionesListaContrato.size()-1).getAmortizacion();
			  Double interes = amortizacionesListaContrato.get(amortizacionesListaContrato.size()-1).getInteres();
			  Double iva = amortizacionesListaContrato.get(amortizacionesListaContrato.size()-1).getIva();
			
		      p = new Phrase(10, Parser.toFmtMoneda((capital==null?0.0:capital)+(interes==null?0.0:interes)+(iva==null?0.0:iva)), A9n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
		      table.addCell(cell);
		}else {
		      p = new Phrase(10, Parser.toFmtMoneda(importe3+comisionFinal), A9n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
		      table.addCell(cell);
		}


      
      
      return table;
	} catch (Exception e) {
		throw new FinanMadridException(e, "error ", "Error en tablaResumenFechaMonto.");
	}
  }

  /**
   * tabla de ventaajas
   * @param req
   * @param oper
   * @return
   */
  public Table tablaVentajas(HttpServletRequest req, Long idProsOper)throws FinanMadridException {
    try {
          String nombreCompleto = "";    	
		  VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) getSiafaManejador().findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ? ", idProsOper);
		  nombreCompleto = vwClientesProspecto.getNombre()+" "+(vwClientesProspecto.getPaterno()==null?"":vwClientesProspecto.getPaterno())+" "+(vwClientesProspecto.getMaterno()==null?"":vwClientesProspecto.getMaterno()); 

      Table table = new Table(2);
      int H2widths[] = { 25, 75};
      Image jpg;
      Chunk chs[] = new Chunk[6];
      Cell cell;
      Paragraph pr;
      table.setPadding(2);
      table.setSpacing(0);
      table.setBorder(0);
      table.setWidths(H2widths);
      table.setWidth(100);
            
      try {
        jpg = Image.getInstance(DataHard.ADDSERV + "Firma_edfel.GIF");
        jpg.scalePercent(20);
        chs[0] = new Chunk(jpg, 0, -5);
      } catch (Exception e) {
        Logger.log(Logger.ERROR, "Excepcion que eta ocurriendo por la imagen.");
        for(int i=0; i <chs.length; i++)
        {
        	if(chs[i]== null)
        		chs[i] = new Chunk();
        }

      }

      pr = new Paragraph(new Phrase("\n", A9n));
      pr.add(new Phrase("ACREDITADO\n" + nombreCompleto+ "\n\n\n\n    ______________________ ", A9n));
      cell = new Cell(pr);
      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
      cell.setBorder(0);
      table.addCell(cell);
      pr = new Paragraph(new Phrase("\nATENTAMENTE", A10n));
      pr.add("\n");
      pr.add(chs[0]);
      pr.add(new Phrase("\n"+Mensajes.messages.getMessage("general.razon.social")+"", A8n));
      pr.add(new Phrase("\nPara cualquier consulta comuniquese a:", A8n));
      pr.add(new Phrase("\nTels. 55 1100 2400", A9n));
      pr.add(new Phrase("\n800-388-8080", A9n));
      pr.add(new Phrase("\nE-mail: contacto@finanmadrid.com.mx", A8n));
      pr.setAlignment(Element.ALIGN_RIGHT);

      cell = new Cell(pr);
      cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
      cell.setBorder(0);
      table.addCell(cell);
      return table;
	} catch (Exception e) {
		throw new FinanMadridException(e, "error ", "Error en tablaVentajas.");
	}

  }
  
  /**
   * numeración de Hojas
   * @return
   * @throws FinanMadridException
   */
  public Paragraph tablaNumeracionHojas()throws FinanMadridException{
		try {
			Paragraph para = new Paragraph();
			para.add(new Phrase("" ,pagina));
			Paragraph pp = new Paragraph(new Phrase(" ", pagina));
			para.setAlignment(Element.ALIGN_RIGHT);
			para.add(pp);
			return para;
		
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en tablaNumeracionHojas.");
		}
	}
  
	public void setAmortizacionManejador(AmortizacionService amortizacionManejador) {
		this.amortizacionManejador = amortizacionManejador;
	}
	
	public void setConsultaDetalleOperacionManejador(ConsultaDetalleOperacionService consultaDetalleOperacionManejador) {
		this.consultaDetalleOperacionManejador = consultaDetalleOperacionManejador;
	}

}