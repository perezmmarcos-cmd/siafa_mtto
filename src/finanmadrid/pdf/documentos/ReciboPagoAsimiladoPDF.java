package finanmadrid.pdf.documentos;

import hildebrando.framework.logging.Logger;
import hildebrando.framework.util.ConversionNumeroALetra;

import java.awt.Color;
import java.io.ByteArrayOutputStream;
import java.util.Date;
import java.util.List;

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
import com.lowagie.text.Paragraph;
import com.lowagie.text.Phrase;
import com.lowagie.text.Table;
import com.lowagie.text.pdf.PdfWriter;

import finanmadrid.actions.SiafaAction;
import finanmadrid.comun.dominio.DataHard;
import finanmadrid.comun.dominio.contabilidad.ImpuestosService;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.forms.comision.ReciboPagoAsimiladoForm;
import finanmadrid.persistencia.filters.procesos.comisiones.RptAsimiladosSqlFilter;
import finanmadrid.persistencia.pojo.CatComisionistas;
import finanmadrid.persistencia.pojo.SqlRptPagoAsimilados;
import finanmadrid.persistencia.servicios.FilterService;

public class ReciboPagoAsimiladoPDF extends SiafaAction {
	private ImpuestosService impuestosManejador;
	private FilterService filterService;

	private static Log log = LogFactory.getLog(ReciboPagoAsimiladoPDF.class);

	public ReciboPagoAsimiladoPDF() {
	
	}

	private static final long serialVersionUID = 1L;
	private Font  A9n, A10n, C6n, A8n, pagina, A10Underline;
	
	/**
	 * Ejecución Inicial
	 */
	public ActionForward execute(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReciboPagoAsimiladoForm reciboPagoAsimiladoForm = (ReciboPagoAsimiladoForm)form;

		log.info("ReciboPagoAsimiladoPDF" +": ");
		try {
			generaRelacion(request, response,reciboPagoAsimiladoForm);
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
			  A9n = FontFactory.getFont(FontFactory.HELVETICA, 9, Font.BOLD, new Color(0x00, 0x00, 0x00));
			  A10n = FontFactory.getFont(FontFactory.HELVETICA, 9, Font.BOLD, new Color(0x00, 0x00, 0x00));
			  A10Underline = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 9, Font.UNDERLINE, new Color(0x00, 0x00, 0x00));
			  
			  C6n = FontFactory.getFont(FontFactory.COURIER, 9, Font.BOLD, new Color(0x00, 0x00, 0x00));
			  A8n = FontFactory.getFont(FontFactory.HELVETICA, 9, Font.BOLD, new Color(0x00, 0x00, 0x00));
			} catch (Exception e) {
				log.error("Al Ingresar a la pantalla creaFuentes, " + e.getMessage());			
			}
	  }

  @SuppressWarnings("unchecked")
public void generaRelacion(HttpServletRequest req, HttpServletResponse res,ReciboPagoAsimiladoForm reciboPagoAsimiladoForm) throws FinanMadridException{
    try {
      creaFuentes();
      
      List<SqlRptPagoAsimilados> lista = (List<SqlRptPagoAsimilados>) filterService.findBySqlFilter(new RptAsimiladosSqlFilter(reciboPagoAsimiladoForm.getIdComisionista()));
      Double CantidadApagar = 0.0;
      Double CantidadDeDecuento = 0.0;
      Double ImporteGravado = 0.0;
      String Rfc = "";
      for (SqlRptPagoAsimilados element : lista) {
    	  CantidadApagar =  CantidadApagar + element.getCantidadApagar();
    	  CantidadDeDecuento = CantidadDeDecuento + element.getCantidadDeDecuento();
    	  ImporteGravado = ImporteGravado + element.getImporteGravado();
    	  Rfc = element.getRfc();
      }
      int numeroOperaciones =0;
      if(!lista.isEmpty()){
    	  numeroOperaciones = lista.size();
      }
      
//      String fechaInicioCompleto = reciboPagoAsimiladoForm.getFechaInicio()+" "+reciboPagoAsimiladoForm.getCboHoraIni()+":"+reciboPagoAsimiladoForm.getCboMinIni();
//      String fechaFinCompleto = reciboPagoAsimiladoForm.getFechaFin()+" "+reciboPagoAsimiladoForm.getCboHoraFin()+":"+reciboPagoAsimiladoForm.getCboMinFin();
//           
//      Date fechaInicioCompletoDate = Parser.mkDateHoraMinutos(fechaInicioCompleto);
//      Date fechaFinCompletoDate = Parser.mkDateHoraMinutos(fechaFinCompleto);
//      
//      List<PagoComisiones> pagoComisionesList = (List<PagoComisiones>) 
//      getSiafaManejador().findByProperties(PagoComisiones.class
//    		  , "relComisionistaOperaciones.id.catComisionistas.idComisionista = ? and aux = 1 and relComisionistaOperaciones.id.catComisionistas.fmatfTCatTipoComisionista.idTipoComisionista = 3  " +
//      		" and fechaPago > ? " +
//      		" and fechaPago < ? "
//    		  , reciboPagoAsimiladoForm.getIdComisionista()	
//    		  , fechaInicioCompletoDate
//    		  , fechaFinCompletoDate
//      		 );
//
//      int numeroOperaciones = 0;
      
	  List<CatComisionistas> CatComisionistasListaRfc = (List<CatComisionistas>) getSiafaManejador().findByProperties(CatComisionistas.class, "comRfc = ? order by idComisionista asc ",Rfc);

      CatComisionistas catComisionistas = null;
	  for (CatComisionistas element : CatComisionistasListaRfc) {
		  catComisionistas = element;
	  }
	  
//      Double importePago = 0.0;
//      CatComisionistas catComisionistas = null;
//      if(!pagoComisionesList.isEmpty()){
//    	  numeroOperaciones = pagoComisionesList.size();
//    	  
//    	  for (PagoComisiones element : pagoComisionesList) {
//    		  importePago = importePago + element.getImportePago();
//    		  catComisionistas = element.getRelComisionistaOperaciones().getId().getCatComisionistas();
//    	  }
//      
//      }
      
      //Long idOper= pagoComisiones.getRelComisionistaOperaciones().getId().getOperaciones().getIdOper();
	  
//      PagoComisionImportesBean bean = impuestosManejador.calcularImpuestosAsimiladosSinIdOper(
//    		   CantidadApagar
//    		  ,CantidadDeDecuento
//    		  ,ImporteGravado
//    		  ,new Date()
//    		  ,catComisionistas 
//      );

      
      
      
      Document document = new Document();
      ByteArrayOutputStream baos = new ByteArrayOutputStream();
      PdfWriter.getInstance(document, baos);

      document.open();
      recibo(
    		  req
    		  , document
    		  , numeroOperaciones
    		  , CantidadApagar
    		  , CantidadDeDecuento
    		  , ImporteGravado
    		  , catComisionistas
      		  );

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
  public void recibo(HttpServletRequest req, Document document
		  ,	int numeroOperaciones 
		  , Double CantidadApagar
		  , Double CantidadDeDecuento
		  , Double ImporteGravado
		  , CatComisionistas catComisionistas
  ) throws FinanMadridException {
	  try {
		    document.add(headerLogo());
		    document.add(obtenerPresente(req,numeroOperaciones,CantidadApagar,CantidadDeDecuento,ImporteGravado,catComisionistas));
		    
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en recibo.");
		}
  }
  
	private Paragraph obtenerPresente(HttpServletRequest req
			,int numeroOperaciones
			, Double CantidadApagar
			, Double CantidadDeDecuento
			, Double ImporteGravado
			, CatComisionistas comi
	)throws FinanMadridException{
		try {
			Paragraph para = new Paragraph();
			
			String fecha =Parser.shDate(new Date());
			String dia =  fecha.substring(0, 2);
			String mes =  fecha.substring(3, 5);
			String anio = fecha.substring(6, 10);
			int mesInt =  Integer.parseInt(mes);
			mesInt = mesInt -1 ;
			para.add(new Phrase(15,"\n\nCiudad de México, a " +dia+" de "+Parser.strMonth(mesInt)+" de "+anio+" "+
					
					"\n\n\n",A8n));
			para.setAlignment(Element.ALIGN_LEFT);

			
			float importe = (float)Parser.redondear(CantidadApagar);
		    int pesos = (int)importe;
		    int cents = (int)(Parser.round(importe - pesos) * 100);
		    ConversionNumeroALetra conv = new ConversionNumeroALetra();
			
			para.add(new Phrase(15,"Recibo de FINANMADRID MEXICO S.A DE C.V  SOFOM E.R  con  R.F.C.:  FME-050125-MS0  " +
					"bajo la figura de asimilables" +
					" "+""+" a salarios  por   el concepto  de  comisiones por la generación  de  "+numeroOperaciones+"  operaciones  de crédito puro a:\n "+comi.getNombre()+" "+(comi.getPaterno()==null?"":comi.getPaterno())+" "+(comi.getMaterno()==null?"":comi.getMaterno())+", la cantidad de: " + "" +
							""+Parser.toMoneda(Parser.redondear(CantidadApagar))+ " (" +new String(conv.convertirLetras(pesos)+ " PESOS " + cents + "/100 MN").toUpperCase()+") " +
							"" +
							"" ,A10n));
					
			para.setAlignment(Element.ALIGN_LEFT);
			
//			para.add(new Phrase(15,"la cantidade de: "+new String(conv.convertirLetras(pesos)+ " PESOS " + cents + "/100 MN").toUpperCase()+" " + "" ,A10n));
//			para.setAlignment(Element.ALIGN_LEFT);
//			
			para.add(new Phrase(15,"a mi cuenta en "+comi.getCatBancos().getDescripcion()+" "+""+" y clave interbancaria numero "+comi.getNumCuenta()+" misma que se depositó y que se integra de la siguiente forma: " ,A10n));
			para.setAlignment(Element.ALIGN_LEFT);
			
			para.add(new Phrase(15,"\n\n" +
					"\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t" +
					"Honorarios asimilables  " +
					"\t\t\t\t" +
					""+Parser.toMoneda(Parser.redondear(ImporteGravado))+"\n\n",A8n));
			para.setAlignment(Element.ALIGN_LEFT);
			
			para.add(new Phrase(15,"" +
					"\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t" +
					"I. S. R.  " +
					"\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t" +
					""+Parser.toMoneda(Parser.redondear(CantidadDeDecuento))+""  ,A8n));
			para.setAlignment(Element.ALIGN_LEFT);
			
			para.add(new Phrase(15,"\n\n" +
					"\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t" +
					"Importe Neto  " +
					"\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t" +
					""+Parser.toMoneda(Parser.redondear(CantidadApagar))+" " ,A10n));
			para.setAlignment(Element.ALIGN_LEFT);
		
			para.add(new Phrase(15,"\n\n" +
					"" +
					"De conformidad con el art. 94 Fracción III de la LISR y  sexto párrafo de la fracción I del Artículo Octavo del Decreto por el que se reforman, adicionan y derogan diversas disposiciones de la Ley del Impuesto sobre la Renta, del Código Fiscal de la Federación, de la Ley del Impuesto Especial sobre Producción y Servicios y de la Ley del Impuesto al Valor Agregado, y se establece el Subsidio para el Empleo, publicado en el Diario Oficial de la Federación del 1° de octubre de 2007, NO elijo a FINANMADRID MEXICO S.A DE C.V SOFOM E.R como patrón que deba entregarme el subsidio para el empleo" +
					"" +
					"" +
					"" +
					"" +
									"" +
									"" +
									".\n\n\n\n\n\n" ,A10n));
			para.setAlignment(Element.ALIGN_JUSTIFIED);
			
			para.add(new Phrase(15,"\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t_______________________________________________\n" +
					"\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\tNOMBRE DEL COMISIONISTA\n" +
					"\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t"+comi.getNombre()+" "+(comi.getPaterno()==null?"":comi.getPaterno())+" "+(comi.getMaterno()==null?"":comi.getMaterno())+"\n" ,A10n));
			
			para.add(new Phrase(15," " +
					"" +
					"\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\tR.F.C: "+comi.getComRfc()+"\n" +
					"\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\tCURP: "+comi.getCurp()+"\n" ,A10n));
			
			return para;			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en obtenerPresente.");
		}

	}
  
  
	
	
	private Paragraph headerLogo(){
		
		Paragraph para = new Paragraph();
		para.add("" +
				"");
		try{
    	Image jpg;
    	Chunk ch;
    	jpg = Image.getInstance(DataHard.ADDSERV + "logo3.gif");
    	jpg.scalePercent(70);
    	ch = new Chunk(jpg, 5, -50);
    	para.add(ch);
    	
		para.add(new Phrase("" +
				"\n" +
				"",A10n));
		para.setAlignment(Element.ALIGN_CENTER);

	    } catch (Exception e) {
	    	Logger.log(Logger.ERROR, "Excepcion que esta ocurriendo por la imagen ()");
	    }
		return para;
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
        jpg = Image.getInstance(DataHard.ADDSERV + "logo3.gif");
        jpg.scalePercent(50);
        ch = new Chunk(jpg, 0, -1);
        p = new Phrase(10, "");
        p.add(ch);
      } catch (Exception e) {
        Logger.log(Logger.ERROR, "Excepcion que esta ocurriendo por la imagen." + e.toString());
        p = new Phrase(10, "");
      }

      cell = new Cell();
      cell.add(p);
      cell.setHorizontalAlignment(Element.ALIGN_CENTER
    		  );
      cell.setBorder(0);
      table.addCell(cell);
      p = new Phrase(10, "");
      p.add(new Phrase(6, "" + "" +
      		"" +
			"FINANMADRID MÉXICO S.A. de C.V. S.O.F.O.M. E.R.\n" +
			"Calzada Mariano Escobedo N° 595,\n" +
			"Col Polanco V Sección,\n" +
			"Del. Miguel Hidalgo\n" +
			"Ciudad de Mexico, código postal 11560 " +
      		"" +
      		"" +
      		"", A10n));
      cell = new Cell();
      cell.add(p);
      cell.setBorder(0);
      cell.setHorizontalAlignment(Element.ALIGN_CENTER
	  );
      table.addCell(cell);

      return table;
	} catch (Exception e) {
		throw new FinanMadridException(e, "error ", "Error en tablaEncabezado.");
	}
  }
//
//  	public void setActivacionRecaManejador(
//			ActivacionRecaService activacionRecaManejador) {
//		this.activacionRecaManejador = activacionRecaManejador;
//	}

	public void setImpuestosManejador(ImpuestosService impuestosManejador) {
		this.impuestosManejador = impuestosManejador;
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
	
	
}


			
			





