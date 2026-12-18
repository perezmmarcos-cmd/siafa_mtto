package finanmadrid.pdf.documentos;

import hildebrando.framework.logging.Logger;

import java.awt.Color;
import java.io.ByteArrayOutputStream;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import com.lowagie.text.Chunk;
import com.lowagie.text.Document;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.Image;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Phrase;
import com.lowagie.text.pdf.PdfWriter;

import finanmadrid.actions.SiafaAction;
import finanmadrid.comun.dominio.DataHard;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.activacion.ActivacionRecaService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.VwClientesProspecto;

public class ConvenioSubprimePDF extends SiafaAction {
	private ActivacionRecaService activacionRecaManejador; 
	private static Log log = LogFactory.getLog(ConvenioSubprimePDF.class);

	public ConvenioSubprimePDF() {
	
	}

	private static final long serialVersionUID = 1L;
	private Font  A9n, A10n, C6n, A8n, pagina, A10Underline;
	
	/**
	 * Ejecución Inicial
	 */
	public ActionForward execute(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		log.info("ConsentimientoPDF" +": ");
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
			  A9n = FontFactory.getFont(FontFactory.HELVETICA, 9, Font.BOLD, new Color(0x00, 0x00, 0x00));
			  A10n = FontFactory.getFont(FontFactory.HELVETICA, 9, Font.BOLD, new Color(0x00, 0x00, 0x00));
			  A10Underline = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 9, Font.UNDERLINE, new Color(0x00, 0x00, 0x00));
			  
			  C6n = FontFactory.getFont(FontFactory.COURIER, 9, Font.BOLD, new Color(0x00, 0x00, 0x00));
			  A8n = FontFactory.getFont(FontFactory.HELVETICA, 9, Font.BOLD, new Color(0x00, 0x00, 0x00));
			} catch (Exception e) {
				log.error("Al Ingresar a la pantalla creaFuentes, " + e.getMessage());			
			}
	  }

  /**
   * relacionador de metodos 	
   * @param req
   * @param res
   * @throws FinanMadridException
   */
  public void generaRelacion(HttpServletRequest req, HttpServletResponse res) throws FinanMadridException{
    try {
      creaFuentes();
      Long idOper= Parser.mkLong(req.getParameter("idOper"));

      Document document = new Document();
      ByteArrayOutputStream baos = new ByteArrayOutputStream();
      PdfWriter.getInstance(document, baos);

      document.open();
      matrix(req, document,idOper);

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
  public void matrix(HttpServletRequest req, Document document,Long idOper) throws FinanMadridException {
	  try {
		    document.add(headerLogo());
		    document.add(tablaNumeracionHojasCaratula("1"));
		    document.add(informacionA(req,idOper));
			document.newPage();
			document.add(headerLogo());
			document.add(tablaNumeracionHojasCaratula("2"));
		    document.add(informacionB(req,idOper));
		    
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en recibo.");
		}
  }
   /**
    * hoja A del convenio
    * @param req
    * @param idOper
    * @return
    * @throws FinanMadridException
    */
	private Paragraph informacionA(HttpServletRequest req, Long idOper)throws FinanMadridException{
		try {
			Paragraph para = new Paragraph();
			para.add(new Phrase(15,"" +
					
					"",A8n));
			para.setAlignment(Element.ALIGN_JUSTIFIED);
			
			Operaciones operaciones = (Operaciones) getSiafaManejador().findUniqueByProperties(Operaciones.class, "idOper = ? ", idOper);
			VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) getSiafaManejador().findUniqueByProperties(VwClientesProspecto.class, "prospectoOperaciones.idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());
			
			para.add(new Phrase(15,"\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t	CONVENIO MODIFICATORIO" ,A10n));
			
			
			para.add(new Phrase(15,"\n\n" +
					"" +
					"CONVENIO MODIFICATORIO AL CONTRATO DE APERTURA DE CRÉDITO AUTOMOTRIZ CON GARANTÍA PRENDARIA NUMERO "+operaciones.getNumeroContrato()+" QUE CELEBRAN POR UNA PARTE “FINANMADRID MÉXICO” SOCIEDAD ANONIMA DE CAPITAL VARIABLE, SOCIEDAD FINANCIERA DE OBJETO MÚLTIPLE, ENTIDAD REGULADA, REPRESENTADA EN ESTE ACTO POR  SU REPRESENTANTE LEGAL (A QUIEN EN LO SUCESIVO SE DENOMINARA COMO 'FINANMADRID'),  Y DE OTRA PARTE EL (LA) SEÑOR(A) "+vwClientesProspecto.getNombreCompletoN()+", (A QUIEN EN LO SUCESIVO SE DENOMINARÁ COMO 'EL CLIENTE'), Y A QUIENES DE MANERA CONJUNTA SE LES DENOMINARA COMO LAS 'PARTES', AL TENOR DE LAS SIGUIENTES DECLARACIONES Y CLAUSULAS" +
					"" +
					":\n\n",A8n));
			para.setAlignment(Element.ALIGN_JUSTIFIED);
			
			if(TipoPersona.FISICA.getId().equals(vwClientesProspecto.getTp())){
					para.add(new Phrase(15,"\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t Declaraciones:" ,A10n));
					para.setAlignment(Element.ALIGN_LEFT);
			}
			
			para.add(new Phrase(15,"" ,A10Underline));
			para.setAlignment(Element.ALIGN_LEFT);
			
			para.add(new Phrase(15,"\n\nI. Declaran “LAS PARTES” y bajo protesta de decir verdad que:\n" ,A10n));
			para.add(new Phrase(15,"\nA.- Que con fecha "+Parser.shDate(operaciones.getFechaFirma())+", celebraron un Contrato de Apertura de Crédito Automotriz con Garantía Prendaria, con sus respectivos anexos y reconocen la personalidad con la que actúan. \n" ,A10n));
			para.add(new Phrase(15,"\nB.- Que están de acuerdo en modificar la cláusula décima sexta correspondiente a la Garantía Prendaria del citado contrato de apertura de crédito automotriz." ,A10n));
			para.add(new Phrase(15,"\nExpuesto lo anterior “LAS PARTES” otorgan las siguientes cláusulas:\n\n" ,A10n));
			
			
			para.setAlignment(Element.ALIGN_JUSTIFIED);
					
			para.add(new Phrase(15,"\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t CLAUSULAS:"  ,A10n));
			
			para.add(new Phrase(15,"\n\nPRIMERA.- “LAS PARTES” están de acuerdo en modificar la cláusula décima sexta de la garantía prendaria del contrato de apertura de credito automotriz relacionado en la declaración primera anterior, para quedar redactada de la siguiente manera y surta efectos entre las partes:\n\n" ,A10n));
			para.add(new Phrase(15,"...CLÁUSULA DÉCIMA SEXTA. - Garantía Prendaria. En garantía del pago exacto y oportuno de todas y cada una de las cantidades que por concepto de suma principal, intereses y demás accesorios adeude “EL CLIENTE” a “FINANMADRID” conforme a “EL CRÉDITO”, así como en garantía del cumplimiento exacto y oportuno de todas y cada una de las obligaciones que le deriven a “EL CLIENTE” conforme a este instrumento, en este acto constituye PRENDA EN PRIMER LUGAR en favor de “FINANMADRID” sobre el (los) bien (es) que adquiere con los recursos de “EL CRÉDITO” materia de este Contrato y que se describen en la (s) factura (s) que “EL CLIENTE” entrega a “FINANMADRID”." ,A10n));
			
			para.add(new Phrase(15,"\n\nPara el caso donde “EL CLIENTE” deje de pagar dos o más mensualidades consecutivas o no consecutivos, o incurra en alguna de las causas de vencimiento anticipado consignadas en el contrato de crédito prendario, previa notificación por escrito realizada al domicilio declarado por “EL CLIENTE”, “FINANMADRID” podrá hacer valer la prenda constituida por “EL CLIENTE” en el párrafo anterior; obligándose este último a hacer entrega en Consignación a “FINANMADRID” del bien objeto de la garantía prendaría del contrato, para que con el producto de la venta se pague hasta donde alcance el importe total a liquidar del crédito, sin necesidad de declaración judicial alguna, nombrándose para los citados efectos como nuevo depositario a “FINANMADRID” y/o a la persona que para tales efectos designe “FINANMADRID.”...\n\n" ,A10n));
			
			return para;			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en obtenerPresente.");
		}

	}
  /**
   * hoja B del convenio
   * @param req
   * @param idOper
   * @return
   * @throws FinanMadridException
   */
	private Paragraph informacionB(HttpServletRequest req, Long idOper)throws FinanMadridException{
		try {
			Paragraph para = new Paragraph();
			para.add(new Phrase(15,"" +
					
					"",A8n));
			para.setAlignment(Element.ALIGN_JUSTIFIED);
			
			Operaciones operaciones = (Operaciones) getSiafaManejador().findUniqueByProperties(Operaciones.class, "idOper = ? ", idOper);
			VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) getSiafaManejador().findUniqueByProperties(VwClientesProspecto.class, "prospectoOperaciones.idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());

			para.add(new Phrase(15,"\nSEGUNDA.- Las partes acuerdan que, salvo lo expresamente pactado en el presente convenio , las cláusulas contenidas en el Contrato de Apertura de Crédito Automotriz con Garantía Prendaria relacionado en la declaración I, inciso A de este convenio subsistirán con todo su valor, alcance y fuerza legal; en consecuencia, se tienen por reproducidas aquí íntegramente, como si a la letra se insertaren, en el entendido de que “EL CLIENTE” y “FINANMADRID” manifiestan que la formalización del presente convenio no implica novación de las obligaciones pactadas en el citado Contrato de Apertura de Crédito Automotriz con Garantía Prendaria, toda vez que no existe intención de novar, sino únicamente modificar la cláusula décima sexta del citado contrato relativa a la garantía prendaria, por lo que subsiste en todos y cada uno de sus términos\n" ,A10n));
			para.add(new Phrase(15,"\nTERCERA.- “LAS PARTES” que intervienen en el presente convenio, manifiestan expresamente que el mismo no ésta afectado por ningún tipo de vicio en su consentimiento, que afecte la voluntad de “LAS PARTES” para su firma.\n" ,A10n));
			para.add(new Phrase(15,"\nCUARTA.- “LAS PARTES” se reconocen mutuamente como su domicilio el señalado en el Contrato de Apertura de Crédito Automotriz con Garantía Prendaria relacionado en la declaración I, inciso A de este convenio.\n" ,A10n));
			para.add(new Phrase(15,"\nQUINTA.- Para todo lo relativo a la interpretación, cumplimiento y ejecución de este convenio, en este acto las partes se obligan someterse, de manera expresa e irrevocable, a las leyes aplicables y a la jurisdicción de los Tribunales competentes de la Ciudad de México, por lo que renuncian, de manera expresa e irrevocable, a cualquier  otra jurisdicción que pudiere corresponderles en virtud de sus domicilios presentes o futuros.\n" ,A10n));
			para.add(new Phrase(15,"\nLEIDO, ENTENDIDO Y ACEPTADO EL CONTENIDO Y ALCANCE LEGAL DEL PRESENTE CONTRATO, LAS PARTES LO FIRMAN POR DUPLICADO Y PARA CONSTANCIA AL CALCE Y AL MARGEN DEL MISMO, QUEDANDO UN EJEMPLAR EN PODER DE CADA UNA DE ELLAS, EN LA CIUDAD DE MEXICO, EL DIA "+Parser.shDate(operaciones.getFechaFirma())+".\n" ,A10n));
			
			para.add(new Phrase(15,"\n\n\t\t\t\t\t\t\t\t\t“FINANMADRID” FINANMADRID MEXICO, S.A. DE C.V.,SOFOM, E.R.\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t“EL CLIENTE” \n" ,A10n));
			para.add(new Phrase(15,"\t\t\t\t\t\t\t\t\t__________________________________________________________   _______________________________________" ,A10n));
			para.add(new Phrase(15,"\n\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t "+vwClientesProspecto.getNombreCompletoN()+" \n" ,A10n));

			
			return para;			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en obtenerPresente.");
		}

	}
	/**
	 * Colocacion de logo base de finanmadrid
	 * @return
	 */
	private Paragraph headerLogo(){
		
		Paragraph para = new Paragraph();
		para.add("" +
				"");
		try{
    	Image jpg;
    	Chunk ch;
    	jpg = Image.getInstance(DataHard.ADDSERV + "logo20181001.gif");
    	jpg.scalePercent(60);
    	ch = new Chunk(jpg, 0, -5);
    	para.add(ch);
    	
		para.add(new Phrase("" +
				"\n" +
				" " +
	      		"" +
	      		"" +
				"" +
				"",A10n));
		para.setAlignment(Element.ALIGN_CENTER);

	    } catch (Exception e) {
	    	Logger.log(Logger.ERROR, "Excepcion que esta ocurriendo por la imagen ()");
	    }
		return para;
	}
	/**
	 * numeracion de hojas en convenio
	 * @param numero
	 * @return
	 * @throws FinanMadridException
	 */
	public Paragraph tablaNumeracionHojasCaratula(String numero)throws FinanMadridException{
		try {
			Paragraph para = new Paragraph();
			para.add(new Phrase("" ,pagina));
			Paragraph pp = new Paragraph(new Phrase("Pag "+numero+"-2 ", pagina));
			para.setAlignment(Element.ALIGN_RIGHT);
			para.add(pp);
			return para;
		
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en tablaNumeracionHojas.");
		}
	}

  	public void setActivacionRecaManejador(
			ActivacionRecaService activacionRecaManejador) {
		this.activacionRecaManejador = activacionRecaManejador;
	}
  
  

}