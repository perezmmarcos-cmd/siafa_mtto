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
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.activacion.ActivacionRecaService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.InfJuridica;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.pojo.VwProsAccesoriosFinanciados;

public class ConsentimientoPDF extends SiafaAction {
	private ActivacionRecaService activacionRecaManejador; 
	private static Log log = LogFactory.getLog(ConsentimientoPDF.class);

	public ConsentimientoPDF() {
	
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
		    document.add(headerLogo());
		    document.add(obtenerPresente(req,idOper));
		    
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en recibo.");
		}
  }
  
  
  
  
  
	private Paragraph obtenerPresente(HttpServletRequest req, Long idOper)throws FinanMadridException{
		try {
			Paragraph para = new Paragraph();
			para.add(new Phrase(15,"" +
					
					"",A8n));
			para.setAlignment(Element.ALIGN_RIGHT);
			
			Operaciones operaciones = (Operaciones) getSiafaManejador().findUniqueByProperties(Operaciones.class, "idOper = ? ", idOper);
			VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) getSiafaManejador().findUniqueByProperties(VwClientesProspecto.class, "prospectoOperaciones.idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());
			VwProsAccesoriosFinanciados vwProsAccesoriosFinanciados = (VwProsAccesoriosFinanciados) getSiafaManejador().findUniqueByProperties(VwProsAccesoriosFinanciados.class, "idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());

			
			para.add(new Phrase(15,"\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\tFecha: "+Parser.shDate(operaciones.getFechaFirma())+" " + " \n" ,A10n));
			para.setAlignment(Element.ALIGN_CENTER);
			
			para.add(new Phrase(15,"\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\tContrato: "+operaciones.getNumeroContrato()+"  " + "\n" ,A10n));
			para.setAlignment(Element.ALIGN_CENTER);
			
			para.add(new Phrase(15,"\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\tCONSENTIMIENTO DE SEGUROS CRÉDITO AUTOMOTRIZ" ,A10n));
			para.setAlignment(Element.ALIGN_CENTER);
			
			
			para.add(new Phrase(15,"\n\nPor medio de la presente hago constar que es de mi conocimiento lo establecido en cláusula DÉCIMA NOVENA del  CONTRATO DE APERTURA DE CRÉDITO AUTOMOTRIZ en la que se establecen los términos y condiciones de los seguros relacionados con el referido Contrato, por lo cual confirmo mi decisión sobre la contratación de los seguros, a que se hace referencia, en las mismas condiciones:\n\n",A8n));
			para.setAlignment(Element.ALIGN_JUSTIFIED);
			
			if(TipoPersona.FISICA.getId().equals(vwClientesProspecto.getTp())){
					para.add(new Phrase(15,"SEGURO DE VIDA" ,A10Underline));
					para.setAlignment(Element.ALIGN_LEFT);
					
					if(vwProsAccesoriosFinanciados.getSeguroVida() > 0 ){
						para.add(new Phrase(15,"\n\n[X]\n" ,A10n));
						para.setAlignment(Element.ALIGN_LEFT);
					}else{
						para.add(new Phrase(15,"\n\n[ ]\n" ,A10n));
						para.setAlignment(Element.ALIGN_LEFT);
						
					}
					
					para.add(new Phrase(15,"	Entiendo, he comprendido y estoy de acuerdo en contratar el seguro de vida financiado por FINANMADRID MÉXICO S.A. de C.V. S.O.F.O.M., E.R. (Finanmadrid) para cubrir el saldo deudor del crédito en caso de fallecimiento, en el entendido de que el beneficiario preferente de dicho seguro será: Finanmadrid, así mismo comprendo que como un beneficio adicional y sin costo, ligado a este seguro se me otorga el beneficio de una cobertura de desempleo involuntario o incapacidad total temporal.\n\n" ,A10n));
					para.setAlignment(Element.ALIGN_JUSTIFIED);
			}
			
			
			para.add(new Phrase(15,"SEGURO DE DAÑOS" ,A10Underline));
			para.setAlignment(Element.ALIGN_LEFT);
			
			if(TipoPersona.FISICA.getId().equals(vwClientesProspecto.getTp())){
				para.add(new Phrase(15,"\n\nDe igual forma confirmo, en lo que respecta al seguro de daños del auto que es mi deseo contratar dicho seguro:\n" ,A10n));
			}else if(TipoPersona.MORAL.getId().equals(vwClientesProspecto.getTp())){
				para.add(new Phrase(15,"\n\nEn lo que respecta al seguro de daños del auto que es mi deseo contratar dicho seguro:\n\n" ,A10n));
			}
				para.setAlignment(Element.ALIGN_JUSTIFIED);
					
			
			if(vwProsAccesoriosFinanciados.getSeguroAuto() > 0 ){
				para.add(new Phrase(15,"[X]\n" ,A10n));
				para.setAlignment(Element.ALIGN_LEFT);
			}else{
				para.add(new Phrase(15,"[ ]\n" ,A10n));
				para.setAlignment(Element.ALIGN_LEFT);
				
			}
			if(TipoPersona.FISICA.getId().equals(vwClientesProspecto.getTp())){
				para.add(new Phrase(15,"	Por conducto de Finanmadrid dejando bajo responsabilidad de Finanmadrid la contratación y renovación de la póliza del seguro y que en caso de no existir notificación previa de mi parte el importe de la prima del seguro será financiado, con lo que reconozco que el importe de la mensualidad tendrá el ajuste correspondiente al momento de que se realice el pago de la prima del seguro.\n" ,A10n));
						
			}else if(TipoPersona.MORAL.getId().equals(vwClientesProspecto.getTp())){
				para.add(new Phrase(15,"	Por conducto de Finanmadrid dejando bajo responsabilidad de Finanmadrid la contratación y renovación de la póliza del seguro y que en caso de no existir notificación previa de mi parte el importe de la prima del seguro será financiado, con lo que reconozco y me obligo a pagar el importe de la mensualidad con el ajuste correspondiente al momento en que se realice el cargo por la prima del seguro.\n\n" ,A10n));
			}
			
			para.setAlignment(Element.ALIGN_JUSTIFIED);
			
			if(vwProsAccesoriosFinanciados.getSeguroAuto() <= 0 ){
				para.add(new Phrase(15,"[X]\n" ,A10n));
				para.setAlignment(Element.ALIGN_LEFT);
			}else{
				para.add(new Phrase(15,"[ ]\n" ,A10n));
				para.setAlignment(Element.ALIGN_LEFT);
				
			}
			
			para.add(new Phrase(15,"	Por mi propio conducto, con la responsabilidad de mantener vigente y pagada la póliza del seguro hasta su vencimiento y en caso de incumplir a cualesquiera de las obligaciones sobre la administración de este seguro faculto a Finanmadrid, para que sea llevada a cabo la contratación de la póliza del seguro y el pago de la misma con cargo a mi crédito automotriz."  ,A10n));
			if(TipoPersona.MORAL.getId().equals(vwClientesProspecto.getTp())){
				para.add(new Phrase(15," Así como cumplir con las especificaciones que Finanmadrid determine para el aseguramiento de la unidad y a enviar en tiempo y forma, de acuerdo al contrato celebrado con Finanmadrid, la póliza de seguro para su revisión y aprobación por parte de Finanmadrid."  ,A10n));
			}
			
			para.setAlignment(Element.ALIGN_JUSTIFIED);
			
			para.add(new Phrase(15,"\n\n\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\n\n" ,A10n));
			para.add(new Phrase(15,"\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t"+vwClientesProspecto.getNombreCompletoN()+"\n\n" ,A10n));
			
			if(TipoPersona.FISICA.getId().equals(vwClientesProspecto.getTp())){
				para.add(new Phrase(15,"\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t___________________________________________\n\n" ,A10n));
			}else if(TipoPersona.MORAL.getId().equals(vwClientesProspecto.getTp())){
				para.add(new Phrase(15,"\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\n\n" ,A10n));
			}
			
			if(TipoPersona.MORAL.getId().equals(vwClientesProspecto.getTp())){
				
				Operaciones operacionesA = (Operaciones) getSiafaManejador().findUniqueByProperties(Operaciones.class, "idOper = ? ", idOper);
				Prospecto prospectoM = (Prospecto) getSiafaManejador().findUniqueByProperties(Prospecto.class, "statusActivo = 'S' and id.catAccesorios.tipoAccesorio = 12 and id.catRoles.idRol = 1 and id.prospectoOperaciones.idProsOper =  ?   ", operacionesA.getProspectoOperaciones().getIdProsOper());
				InfJuridica infJuridica = (InfJuridica) getSiafaManejador().findUniqueByProperties(InfJuridica.class, "idInfJuridica =  ?   ", prospectoM.getId().getIdAccesorio());
				
				para.add(new Phrase(15,"\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\n\n" ,A10n));
				para.add(new Phrase(15,"\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t"+infJuridica.getRepresentanteLegal()+"\n\n" ,A10n));
				para.add(new Phrase(15,"\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t___________________________________________\n\n" ,A10n));
			}
			
			para.add(new Phrase(15,"RECA.- "+activacionRecaManejador.obtenerRECA(operaciones.getProspectoOperaciones().getIdProsOper()) ,A10n));

			//para.setAlignment(Element.ALIGN_CENTER);
			
			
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
    	jpg = Image.getInstance(DataHard.ADDSERV + "logo20240109.gif");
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
			"Del Miguel Hidalgo,\n" +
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

  	public void setActivacionRecaManejador(
			ActivacionRecaService activacionRecaManejador) {
		this.activacionRecaManejador = activacionRecaManejador;
	}
  
  

}