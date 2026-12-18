package finanmadrid.pdf.documentos;

import hildebrando.framework.logging.Logger;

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
import finanmadrid.comun.dominio.Mensajes;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.forms.autorizaciones.detalleSolicitud.SeguroVidaZurichPdfForm;
import finanmadrid.persistencia.pojo.Amortizaciones;
import finanmadrid.persistencia.pojo.Beneficiarios;
import finanmadrid.persistencia.pojo.CatEstadosCivil;
import finanmadrid.persistencia.pojo.Empleos;
import finanmadrid.persistencia.pojo.Fisicas;
import finanmadrid.persistencia.pojo.InfJuridica;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectosFisicos;
import finanmadrid.persistencia.pojo.VwClientesProspecto;

public class SeguroVidaMurguiaZurichPDF extends SiafaAction {
	private static Log log = LogFactory.getLog(SeguroVidaMurguiaZurichPDF.class);

	public SeguroVidaMurguiaZurichPDF() {
	
	}

	private static final long serialVersionUID = 1L;
	private Font  pagina;
	
	/**
	 * 
	 * @throws FinanMadridException
	 */
	public void creaFuentes()throws FinanMadridException{
		  try {
			  pagina = FontFactory.getFont(FontFactory.HELVETICA, 12, Font.BOLD, new Color(0x00, 0x00, 0x00));
			} catch (Exception e) {
				log.error("Al Ingresar a la pantalla creaFuentes, " + e.getMessage());			
			}
	  }

	/**
	 * 
	 */
	public ActionForward execute(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		log.info("SeguroVidaMurguiaPDF");
		try {
			SeguroVidaZurichPdfForm forma=(SeguroVidaZurichPdfForm)form;
			String idProsOper2 = (String)request.getParameter("idProsOper");
			forma.setIdProsOper(new Long(idProsOper2));
			generaRelacion(request, response,forma);
		} catch (Exception e) {
			log.error("Al Ingresar a la pantalla execute, " + e.getMessage());			
		}
		  return null;
	}

  /**
   * 	
   * @param req
   * @param res
   * @param forma
   * @throws FinanMadridException
   */
  public void generaRelacion(HttpServletRequest req, HttpServletResponse res,SeguroVidaZurichPdfForm forma) throws FinanMadridException{
    try {
      creaFuentes();
      Document document = new Document();
      ByteArrayOutputStream baos = new ByteArrayOutputStream();
      PdfWriter.getInstance(document, baos);

      document.open();
      generador(req, document,forma);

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
  public void generador(HttpServletRequest req, Document document,SeguroVidaZurichPdfForm forma) throws FinanMadridException {
	  try {
		  
		    document.newPage();
		    document.add(tablaNumeracionHojas("1"));
		    document.add(tablaEncabezado(req));
		    document.add(tablaNumeroContrato(forma.getIdProsOper()));
		    document.add(tablaContratante(forma.getIdProsOper()));
			document.add(tablaAsegurado(forma.getIdProsOper()));
		    document.add(tablaOcupacionFechaNacimiento(forma.getIdProsOper()));
		    document.add(tablaEstadoCivilSexo(forma.getIdProsOper()));
		    document.add(tablaContribucion(forma.getIdProsOper()));
		    document.add((tablaDetalleCobertura(forma.getIdProsOper())));
		    document.add((tablaCoberturasAmparadas(forma.getIdProsOper())));
		    document.add((tablaEmpleadosFormales(forma.getIdProsOper())));
		    //document.add(tablaPersonasFisicas(forma.getIdProsOper()));
		    document.add((tablaReglaSuma(forma.getIdProsOper())));
		    document.add((tablaDesignoBeneficiario(forma.getIdProsOper())));
		    document.add((tablaNombre(forma.getIdProsOper())));
		    document.add((tablaIdentificacion(forma.getIdProsOper())));
		    document.add((tablaVersion(forma.getIdProsOper())));
			document.add((tablaVigencia(forma.getIdProsOper())));
			
		    document.newPage();
		    document.add(tablaNumeracionHojas("2"));
		    document.add((tablaEncabezado(req)));
			document.add((tablaAgente(forma.getIdProsOper())));
			document.add((tablaClave(forma.getIdProsOper())));
			document.add((tablaAvisoPrivacidad(forma.getIdProsOper())));
			document.add((tablaFirmaAsegurado(forma.getIdProsOper())));
			document.add((tablaFirmaContratante(forma.getIdProsOper())));
			document.add((tablaLineaValidacion(forma.getIdProsOper())));
			document.add((tablaSelloDigital(forma.getIdProsOper())));
			
		    document.newPage();
		    document.add(tablaNumeracionHojas("3"));
		    document.add((tablaEncabezado(req)));
		    //document.add((tablaLineaAdvertencia(forma.getIdProsOper())));
			document.add((tablaTextoA(forma.getIdProsOper())));
//			document.add((tablaTextoB(forma.getIdProsOper())));
			document.add((tablaFirmaAsegurado(forma.getIdProsOper())));
			document.add((tablaFirmaContratante(forma.getIdProsOper())));
			document.add((tablaReglamento(forma.getIdProsOper())));
			document.add((tablaAseguradora(forma.getIdProsOper())));
			document.add((tablaLosCertificados(forma.getIdProsOper())));
			document.add((tablaLineaValidacion2(forma.getIdProsOper())));
			//document.add((tablaAsertaSeguros(forma.getIdProsOper())));
			document.add((tablaSelloDigital(forma.getIdProsOper())));
		
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en generador.");
		}
  }
  
  	/**
  	 * 
  	 * @param idProsOper
  	 * @return
  	 * @throws FinanMadridException
  	 */
	public Table tablaNumeroContrato(Long idProsOper)throws FinanMadridException{
		try {
			int sfont = 8;
			Font a9n = FontFactory.getFont(FontFactory.HELVETICA, sfont, Font.BOLD, new Color(0x00, 0x00, 0x00));
			
			Table table = new Table(3);
		    int H2widths[] = {40, 27,33};
		    Cell cell;
		    Phrase p;
		    table.setPadding(1);
		    table.setSpacing(0);
		    table.setBorder(0);
		    table.setWidths(H2widths);
		    table.setWidth(100);
		    
			  Operaciones operaciones = (Operaciones) getSiafaManejador().findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ? ", idProsOper);
			  String numeroContrato = operaciones.getNumeroContrato();

			    p = new Phrase(10, "No. Certificado:", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			    cell.setBackgroundColor(new Color(192, 192, 192));
			    cell.setColspan(1);
			    table.addCell(cell);

			    p = new Phrase(10, "No. de póliza:", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			    cell.setBackgroundColor(new Color(192, 192, 192));
			    cell.setColspan(1);
			    table.addCell(cell);

			    p = new Phrase(10, "No. de contrato:", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			    cell.setBackgroundColor(new Color(192, 192, 192));
			    cell.setColspan(1);
			    table.addCell(cell);
				
		    	p = new Phrase(10, numeroContrato+"\n", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			    cell.setColspan(1);
			    table.addCell(cell);

			    p = new Phrase(10, numeroContrato+"\n", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			    cell.setColspan(1);
			    table.addCell(cell);
			    
			    p = new Phrase(10, numeroContrato+"\n", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			    cell.setColspan(1);
			    table.addCell(cell);
		      
		       return table;

		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en tablaNumeroContrato.");
		}

	}
	

	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public Table tablaContratante(Long idProsOper)throws FinanMadridException{
		try {
			int sfont = 8;
			Font a9n = FontFactory.getFont(FontFactory.HELVETICA, sfont, Font.BOLD, new Color(0x00, 0x00, 0x00));
			
			Table table = new Table(1);
		    int H2widths[] = {100};
		    Cell cell;
		    Phrase p;
		    table.setPadding(1);
		    table.setSpacing(0);
		    table.setBorder(0);
		    table.setWidths(H2widths);
		    table.setWidth(100);
		    
			    p = new Phrase(10, "Contratante.", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			    cell.setBackgroundColor(new Color(192, 192, 192));
			    cell.setColspan(1);
			    table.addCell(cell);
			    
			    String nombreCompleto = Mensajes.messages.getMessage("general.razon.social");
			    p = new Phrase(10, nombreCompleto+"\n", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			    cell.setColspan(1);
			    table.addCell(cell);
		      
		      return table;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en tablaContratante.");
		}
	}
	
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public Table tablaAsegurado(Long idProsOper)throws FinanMadridException{
		try {
			int sfont = 8;
			Font a9n = FontFactory.getFont(FontFactory.HELVETICA, sfont, Font.BOLD, new Color(0x00, 0x00, 0x00));
			
			Table table = new Table(1);
		    int H2widths[] = {100};
		    Cell cell;
		    Phrase p;
		    table.setPadding(1);
		    table.setSpacing(0);
		    table.setBorder(0);
		    table.setWidths(H2widths);
		    table.setWidth(100);
		    
			    p = new Phrase(10, "Asegurado.", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			    cell.setBackgroundColor(new Color(192, 192, 192));
			    cell.setColspan(1);
			    table.addCell(cell);
		        
			    String nombreCompleto = ""; 	
			    Operaciones operaciones = (Operaciones) getSiafaManejador().findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ? ", idProsOper);
			    VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) getSiafaManejador().findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());
			    nombreCompleto = vwClientesProspecto.getNombre()+" "+vwClientesProspecto.getPaterno()+" "+vwClientesProspecto.getMaterno(); 
				  
			    p = new Phrase(10, nombreCompleto+"\n", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			    cell.setColspan(1);
			    table.addCell(cell);
		      
		      return table;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en tablaAsegurado.");
		}
	}
	
	
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public Table tablaOcupacionFechaNacimiento(Long idProsOper)throws FinanMadridException{
		try {
			int sfont = 8;
			Font a9n = FontFactory.getFont(FontFactory.HELVETICA, sfont, Font.BOLD, new Color(0x00, 0x00, 0x00));
			
			Table table = new Table(2);
		    int H2widths[] = {50,50};
		    Cell cell;
		    Phrase p;
		    table.setPadding(1);
		    table.setSpacing(0);
		    table.setBorder(0);
		    table.setWidths(H2widths);
		    table.setWidth(100);
		    
			    p = new Phrase(10, "Ocupación:", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			    cell.setBackgroundColor(new Color(192, 192, 192));
			    cell.setColspan(1);
			    table.addCell(cell);

			    p = new Phrase(10, "Fecha de nacimiento:", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			    cell.setBackgroundColor(new Color(192, 192, 192));
			    cell.setColspan(1);
			    table.addCell(cell);
			    
				Prospecto prospectoEmpleo = (Prospecto) getSiafaManejador().findUniqueByProperties(Prospecto.class , "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio in (3) and statusActivo = 'S'  ", idProsOper);
				Empleos empleos = (Empleos) getSiafaManejador().findUniqueByProperties(Empleos.class , "idEmpleo = ?  ", prospectoEmpleo.getId().getIdAccesorio());
			    
			    p = new Phrase(10, empleos.getPuesto()+"\n", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			    cell.setColspan(1);
			    table.addCell(cell);
			    
			    p = new Phrase(10, Parser.shDate(obtenerFechaNacimiento(idProsOper))+"\n", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			    cell.setColspan(1);
			    table.addCell(cell);
		      
		      return table;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en tablaOcupacionFechaNacimiento.");
		}
	}
	
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public Date obtenerFechaNacimiento(Long idProsOper)throws FinanMadridException{
		try {
			Prospecto prospecto = (Prospecto) getSiafaManejador().findUniqueByProperties(Prospecto.class , "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio = 4 and statusActivo = 'S'  ", idProsOper);
			if(prospecto != null){
				  Fisicas fisicas = (Fisicas) getSiafaManejador().findUniqueByProperties(Fisicas.class, "idPersona = ? ", prospecto.getId().getIdPersona());
				  return fisicas.getFechaNacimiento();
			}
			Prospecto prospectoMoral = (Prospecto) getSiafaManejador().findUniqueByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio = 12 and statusActivo = 'S' ", idProsOper);
			if(prospectoMoral != null){
				InfJuridica  infJuridica = (InfJuridica) getSiafaManejador().findUniqueByProperties(InfJuridica.class, "idInfJuridica = ? ", prospectoMoral.getId().getIdAccesorio());
				return infJuridica.getFechaEscrituraPublica();
			}
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en obtenerFechaNacimiento.");
		}
		return null;
	}
	
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public Table tablaEstadoCivilSexo(Long idProsOper)throws FinanMadridException{
		try {
			int sfont = 8;
			Font a9n = FontFactory.getFont(FontFactory.HELVETICA, sfont, Font.BOLD, new Color(0x00, 0x00, 0x00));
			
			Table table = new Table(2);
		    int H2widths[] = {50,50};
		    Cell cell;
		    Phrase p;
		    table.setPadding(1);
		    table.setSpacing(0);
		    table.setBorder(0);
		    table.setWidths(H2widths);
		    table.setWidth(100);
		    
			    p = new Phrase(10, "Estado civil:", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			    cell.setBackgroundColor(new Color(192, 192, 192));
			    cell.setColspan(1);
			    table.addCell(cell);

			    p = new Phrase(10, "Genero:", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			    cell.setBackgroundColor(new Color(192, 192, 192));
			    cell.setColspan(1);
			    table.addCell(cell);
			    
			    String estadoCivil = "";
				Prospecto prospecto = (Prospecto) getSiafaManejador().findUniqueByProperties(Prospecto.class , "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio in (4,9) and statusActivo = 'S'  ", idProsOper);
				ProspectosFisicos prospectosFisicos = (ProspectosFisicos) getSiafaManejador().findUniqueByProperties(ProspectosFisicos.class, "idProsFisico = ? ", prospecto.getId().getIdAccesorio());
				CatEstadosCivil catEstadosCivil = (CatEstadosCivil) getSiafaManejador().findUniqueByProperties(CatEstadosCivil.class, "cveEdoCivil = ? ", prospectosFisicos.getCatEstadosCivil().getCveEdoCivil());
				estadoCivil = catEstadosCivil.getDescripcion();
			    
			    p = new Phrase(10, estadoCivil+"\n", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			    cell.setColspan(1);
			    table.addCell(cell);

			    String sexo = "";
				if("F".equals(prospectosFisicos.getSexo())){
					  sexo = "Femenino";
				}else if("M".equals(prospectosFisicos.getSexo())){
					  sexo = "Masculino";
				}
			    
			    p = new Phrase(10, sexo+"\n", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			    cell.setColspan(1);
			    table.addCell(cell);
		      
		      return table;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en tablaEstadoCivilSexo.");
		}
	}
	
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public Table tablaContribucion(Long idProsOper)throws FinanMadridException{
		try {
			int sfont = 8;
			Font a9n = FontFactory.getFont(FontFactory.HELVETICA, sfont, Font.BOLD, new Color(0x00, 0x00, 0x00));
			
			Table table = new Table(1);
		    int H2widths[] = {100};
		    Cell cell;
		    Phrase p;
		    table.setPadding(1);
		    table.setSpacing(0);
		    table.setBorder(0);
		    table.setWidths(H2widths);
		    table.setWidth(100);
		    
			    p = new Phrase(10, "Contribución del asegurado al pago de la prima", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			    cell.setBackgroundColor(new Color(192, 192, 192));
			    cell.setColspan(1);
			    table.addCell(cell);
			  
		      return table;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en tablaContribucion.");
		}	
		
	}
	
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public Table tablaDetalleCobertura(Long idProsOper)throws FinanMadridException{
		try {
			int sfont = 8;
			Font a9n = FontFactory.getFont(FontFactory.HELVETICA, sfont, Font.BOLD, new Color(0x00, 0x00, 0x00));
			
			Table table = new Table(1);
		    int H2widths[] = {100};
		    Cell cell;
		    Phrase p;
		    table.setPadding(1);
		    table.setSpacing(0);
		    table.setBorder(0);
		    table.setWidths(H2widths);
		    table.setWidth(100);
		    
			    p = new Phrase(10, "Detalle de coberturas", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			    cell.setBackgroundColor(new Color(192, 192, 192));
			    cell.setColspan(1);
			    table.addCell(cell);
			  
		      return table;
		      
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en tablaDetalleCobertura.");
		}
	}
	
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public Table tablaCoberturasAmparadas(Long idProsOper)throws FinanMadridException{
		try {
			int sfont = 8;
			Font a9n = FontFactory.getFont(FontFactory.HELVETICA, sfont, Font.BOLD, new Color(0x00, 0x00, 0x00));
			
			Table table = new Table(4);
		    int H2widths[] = {25,25,25,25};
		    Cell cell;
		    Phrase p;
		    table.setPadding(1);
		    table.setSpacing(0);
		    table.setBorder(0);
		    table.setWidths(H2widths);
		    table.setWidth(100);
		    
			    p = new Phrase(10, "Coberturas amparadas", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			    cell.setBackgroundColor(new Color(192, 192, 192));
			    cell.setColspan(1);
			    table.addCell(cell);
			    
			    p = new Phrase(10, "Descripción", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			    cell.setBackgroundColor(new Color(192, 192, 192));
			    cell.setColspan(1);
			    table.addCell(cell);
			    
			    p = new Phrase(10, "Tipo", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			    cell.setBackgroundColor(new Color(192, 192, 192));
			    cell.setColspan(1);
			    table.addCell(cell);
			    
			    p = new Phrase(10, "Regla suma asegurada*", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			    cell.setBackgroundColor(new Color(192, 192, 192));
			    cell.setColspan(1);
			    table.addCell(cell);
			    
			    p = new Phrase(10, "FALL\nITP\n\nDES\n\n\nITT", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			    cell.setColspan(1);
			    table.addCell(cell);
			    
			    
			    p = new Phrase(10, "FALLECIMIENTO\nINVALIDEZ TOTAL PERMA-NENTE\n\nDESEMPLEO**\n\nINCAPACIDAD TOTAL TEMPORAL**", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			    cell.setColspan(1);
			    table.addCell(cell);
			    
			    p = new Phrase(10, "BÁSICA\nADICIONAL ", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			    cell.setColspan(1);
			    table.addCell(cell);
			    
			    p = new Phrase(10, "SALDO INSOLUTO \nHasta 3 mensualidades del crédito, con máximo de $15,000.00 por mensualidad  ", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			    cell.setColspan(1);
			    table.addCell(cell);
			  
		      return table;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en tablaCoberturasAmparadas.");
		}
	}
	
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public Table tablaEmpleadosFormales(Long idProsOper)throws FinanMadridException{
		try {
			int sfont = 8;
			Font a9n = FontFactory.getFont(FontFactory.HELVETICA, sfont, Font.BOLD, new Color(0x00, 0x00, 0x00));
			
			Table table = new Table(1);
		    int H2widths[] = {100};
		    Cell cell;
		    Phrase p;
		    table.setPadding(1);
		    table.setSpacing(0);
		    table.setBorder(0);
		    table.setWidths(H2widths);
		    table.setWidth(100);
		    
			    p = new Phrase(10, "**Para empleados formales con contrato por tiempo indefinido.", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			    cell.setColspan(1);
			    table.addCell(cell);

		      return table;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en tablaEmpleadosFormales.");
		}
	}
	
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public Table tablaPersonasFisicas(Long idProsOper)throws FinanMadridException{
		try {
			int sfont = 8;
			Font a9n = FontFactory.getFont(FontFactory.HELVETICA, sfont, Font.BOLD, new Color(0x00, 0x00, 0x00));
			
			Table table = new Table(1);
		    int H2widths[] = {100};
		    Cell cell;
		    Phrase p;
		    table.setPadding(1);
		    table.setSpacing(0);
		    table.setBorder(0);
		    table.setWidths(H2widths);
		    table.setWidth(100);
		    
			    p = new Phrase(10, "***Para Personas físicas auto-empleados,", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			    cell.setColspan(1);
			    table.addCell(cell);

		      return table;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en tablaPersonasFisicas.");
		}
	}
	
	
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public Table tablaReglaSuma(Long idProsOper)throws FinanMadridException{
		try {
			int sfont = 8;
			Font a9n = FontFactory.getFont(FontFactory.HELVETICA, sfont, Font.BOLD, new Color(0x00, 0x00, 0x00));
			
			Table table = new Table(1);
		    int H2widths[] = {100};
		    Cell cell;
		    Phrase p;
		    table.setPadding(1);
		    table.setSpacing(0);
		    table.setBorder(0);
		    table.setWidths(H2widths);
		    table.setWidth(100);
		    
			    p = new Phrase(10, "* La regla de suma asegurada indicada tiene como máximo la SAMI $4,000,000.00 (Cuatro millones de pesos M.N.)", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			    cell.setColspan(1);
			    table.addCell(cell);

		      return table;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en tablaReglaSuma.");
		}
	}
	
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	@SuppressWarnings("unchecked")
	public Table tablaDesignoBeneficiario(Long idProsOper)throws FinanMadridException{
		try {
			int sfont = 8;
			Font a9n = FontFactory.getFont(FontFactory.HELVETICA, sfont, Font.BOLD, new Color(0x00, 0x00, 0x00));
			
			Table table = new Table(1);
		    int H2widths[] = {100};
		    Cell cell;
		    Phrase p;
		    table.setPadding(1);
		    table.setSpacing(0);
		    table.setBorder(0);
		    table.setWidths(H2widths);
		    table.setWidth(100);
		    
		    String beneficiarioUno = "";
		    String beneficiarioDos = "";
		    Long contador=SiafaConstantes.CERO_LONG;
		    
			List<Prospecto> prospectoNuevoLista = (List<Prospecto>) getSiafaManejador().findByProperties(Prospecto.class, 
					"id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 " +
					"and id.catAccesorios.tipoAccesorio in (19) and statusActivo = 'S' ", idProsOper);

			if(!prospectoNuevoLista.isEmpty()){
				for (Prospecto element : prospectoNuevoLista) {
					Beneficiarios beneficiarios = 
						(Beneficiarios) getSiafaManejador().findUniqueByProperties(Beneficiarios.class, 
								"idBeneficiario = ? ", element.getId().getIdAccesorio());
					if(SiafaConstantes.CERO_LONG.equals(contador)){
						beneficiarioUno = (beneficiarios.getNombre()==null?"":beneficiarios.getNombre())+"  "+
						(beneficiarios.getPaterno()==null?"":beneficiarios.getPaterno())+"  "+
						 (beneficiarios.getMaterno()==null?"":beneficiarios.getMaterno())+"  "+
						 (beneficiarios.getCatParentescos()==null?"":beneficiarios.getCatParentescos().getDescripcion())+"  "+
						 (beneficiarios.getFechaNacimiento()==null?"":Parser.shDate(beneficiarios.getFechaNacimiento()))+"";
							contador++;
					} else if(SiafaConstantes.UNO_LONG.equals(contador)){
						beneficiarioDos = (beneficiarios.getNombre()==null?"":beneficiarios.getNombre())+"  "+
						(beneficiarios.getPaterno()==null?"":beneficiarios.getPaterno())+"  "+
						 (beneficiarios.getMaterno()==null?"":beneficiarios.getMaterno())+"  "+
						 (beneficiarios.getCatParentescos()==null?"":beneficiarios.getCatParentescos().getDescripcion())+"  "+
						 (beneficiarios.getFechaNacimiento()==null?"":Parser.shDate(beneficiarios.getFechaNacimiento()))+"";
					}
				}
			}
		    
		    
			    p = new Phrase(10, "Designo como beneficiario a" +
			    		"" +
			    		"\nEs importante recalcar que para todas las coberturas el Beneficiario Preferente de la Póliza, será FINANMADRID MÉXICO S.A. de C.V. S.O.F.O.M., E.R.\n" +
				    		"" +
			    		"", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			    cell.setBackgroundColor(new Color(192, 192, 192));
			    cell.setColspan(1);
			    table.addCell(cell);
			    
			    p = new Phrase(10, beneficiarioUno, a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			    cell.setBackgroundColor(new Color(192, 192, 192));
			    cell.setColspan(1);
			    table.addCell(cell);
			    
			    p = new Phrase(10, beneficiarioDos, a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			    cell.setBackgroundColor(new Color(192, 192, 192));
			    cell.setColspan(1);
			    table.addCell(cell);

		      return table;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en tablaDesignoBeneficiario.");
		}
	}
	
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public Table tablaNombre(Long idProsOper)throws FinanMadridException{
		try {
			int sfont = 8;
			Font a9n = FontFactory.getFont(FontFactory.HELVETICA, sfont, Font.BOLD, new Color(0x00, 0x00, 0x00));
			
			Table table = new Table(1);
		    int H2widths[] = {100};
		    Cell cell;
		    Phrase p;
		    table.setPadding(1);
		    table.setSpacing(0);
		    table.setBorder(0);
		    table.setWidths(H2widths);
		    table.setWidth(100);
		    
			    p = new Phrase(10, "Nombre     Parentesco*     Fec nac.    Porcentaje       ", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			    cell.setBackgroundColor(new Color(192, 192, 192));
			    cell.setColspan(1);
			    table.addCell(cell);

		      return table;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en tablaNombre.");
		}
	}
	
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public Table tablaIdentificacion(Long idProsOper)throws FinanMadridException{
		try {
			int sfont = 8;
			Font a9n = FontFactory.getFont(FontFactory.HELVETICA, sfont, Font.BOLD, new Color(0x00, 0x00, 0x00));
			
			Table table = new Table(1);
		    int H2widths[] = {100};
		    Cell cell;
		    Phrase p;
		    table.setPadding(1);
		    table.setSpacing(0);
		    table.setBorder(0);
		    table.setWidths(H2widths);
		    table.setWidth(100);
		    
			    p = new Phrase(10, "\n\n* Para efectos de identificación", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			    cell.setColspan(1);
			    table.addCell(cell);

		      return table;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en tablaIdentificacion.");
		}
	}
	
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public Table tablaVersion(Long idProsOper)throws FinanMadridException{
		try {
			int sfont = 8;
			Font a9n = FontFactory.getFont(FontFactory.HELVETICA, sfont, Font.BOLD, new Color(0x00, 0x00, 0x00));
			
			Table table = new Table(5);
		    int H2widths[] = {20,20,20,20,20};
		    Cell cell;
		    Phrase p;
		    table.setPadding(1);
		    table.setSpacing(0);
		    table.setBorder(0);
		    table.setWidths(H2widths);
		    table.setWidth(100);
		    

		       Operaciones operaciones = (Operaciones) getSiafaManejador().findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ? ", idProsOper);
		    
			    p = new Phrase(10, "Versión:", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			    cell.setBackgroundColor(new Color(192, 192, 192));
			    cell.setColspan(1);
			    table.addCell(cell);
				 
			    p = new Phrase(10, "", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			    cell.setBackgroundColor(new Color(192, 192, 192));
			    cell.setColspan(1);
			    table.addCell(cell);
			    
			    p = new Phrase(10, "Fecha Expedición", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			    cell.setBackgroundColor(new Color(192, 192, 192));
			    cell.setColspan(1);
			    table.addCell(cell);

			    p = new Phrase(10, "Vigencia inicial certificado", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			    cell.setBackgroundColor(new Color(192, 192, 192));
			    cell.setColspan(1);
			    table.addCell(cell);

			    p = new Phrase(10, "Desde las 12 h del", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			    cell.setBackgroundColor(new Color(192, 192, 192));
			    cell.setColspan(1);
			    table.addCell(cell);
			    
			    p = new Phrase(10, "", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			    cell.setColspan(1);
			    table.addCell(cell);

			    p = new Phrase(10, "Día Mes Año", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			    cell.setColspan(1);
			    table.addCell(cell);
			    //Parser.sumarRestarDiasFecha(operaciones.getFechaFirma(),2);
			    
			    p = new Phrase(10, Parser.shDate(operaciones.getFechaFirma())+"", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			    cell.setColspan(1);
			    table.addCell(cell);

			    p = new Phrase(10, "Día Mes Año", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			    cell.setColspan(1);
			    table.addCell(cell);
			    
			    p = new Phrase(10, Parser.shDate(operaciones.getFechaFirma())+" ", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			    cell.setColspan(1);
			    table.addCell(cell);
		      
		      return table;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en tablaVersion.");
		}
	}
	
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	@SuppressWarnings("unchecked")
	public Table tablaVigencia(Long idProsOper)throws FinanMadridException{
		try {
			int sfont = 8;
			Font a9n = FontFactory.getFont(FontFactory.HELVETICA, sfont, Font.BOLD, new Color(0x00, 0x00, 0x00));
			
			Table table = new Table(4);
		    int H2widths[] = {25,25,25,25};
		    Cell cell;
		    Phrase p;
		    table.setPadding(1);
		    table.setSpacing(0);
		    table.setBorder(0);
		    table.setWidths(H2widths);
		    table.setWidth(100);
		    
			    p = new Phrase(10, "Vigencia de póliza:", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			    cell.setBackgroundColor(new Color(192, 192, 192));
			    cell.setColspan(1);
			    table.addCell(cell);

			    p = new Phrase(10, "Desde las 12 h del", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			    cell.setBackgroundColor(new Color(192, 192, 192));
			    cell.setColspan(1);
			    table.addCell(cell);

			    p = new Phrase(10, "Hasta las 12 h del", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			    cell.setBackgroundColor(new Color(192, 192, 192));
			    cell.setColspan(1);
			    table.addCell(cell);

			    p = new Phrase(10, "Duración", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			    cell.setBackgroundColor(new Color(192, 192, 192));
			    cell.setColspan(1);
			    table.addCell(cell);
			    
			    p = new Phrase(10, "Día Mes Año", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			    cell.setColspan(1);
			    table.addCell(cell);

			     Date fecha1 = null;
			     Date fecha2 =null;
				 Operaciones operaciones = (Operaciones) getSiafaManejador().findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ? ", idProsOper);

				  List<Amortizaciones> amortizacionesFecha1 = (List<Amortizaciones>) getSiafaManejador().findByProperties(Amortizaciones.class, "id.operaciones.idOper = ? ", operaciones.getIdOper());
				  List<Amortizaciones> amortizacionesFecha2 = (List<Amortizaciones>) getSiafaManejador().findByProperties(Amortizaciones.class, "id.operaciones.idOper = ? order by id.numeroRecibo desc", operaciones.getIdOper());

				  for (Amortizaciones elemento : amortizacionesFecha1) {
			    	  if(new Long(1).equals(elemento.getId().getNumeroRecibo())){
			    		  fecha1 = elemento.getFechaFin();
			    		  break;
			    	  }
				  }
				  
				  for (Amortizaciones elemento : amortizacionesFecha2) {
			    		  fecha2 = elemento.getFechaFin();
			    		  break;
				  }
			    
			    p = new Phrase(10, Parser.shDate(Parser.sumarRestarDiasFecha(fecha1,1))+" ", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			    cell.setColspan(1);
			    table.addCell(cell);
			    
			    p = new Phrase(10, Parser.shDate(Parser.sumarRestarDiasFecha(fecha2,1))+" ", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			    cell.setColspan(1);
			    table.addCell(cell);

			    p = new Phrase(10, " ", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			    cell.setColspan(1);
			    table.addCell(cell);
		      
		      return table;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en tablaVigencia.");
		}
	}
	
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public Table tablaAgente(Long idProsOper)throws FinanMadridException{
		try {
			int sfont = 8;
			Font a9n = FontFactory.getFont(FontFactory.HELVETICA, sfont, Font.BOLD, new Color(0x00, 0x00, 0x00));
			
			Table table = new Table(1);
		    int H2widths[] = {100};
		    Cell cell;
		    Phrase p;
		    table.setPadding(1);
		    table.setSpacing(0);
		    table.setBorder(0);
		    table.setWidths(H2widths);
		    table.setWidth(100);
		    
			    p = new Phrase(10, "Agente", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			    cell.setBackgroundColor(new Color(192, 192, 192));
			    cell.setColspan(1);
			    table.addCell(cell);

			    p = new Phrase(10, "PROMOTORA DE MICROSERVICIOS AGENTE DE SEGUROS Y DE FIANZAS\n", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			    cell.setColspan(1);
			    table.addCell(cell);
			    
		      return table;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en tablaAgente.");
		}
	}
	
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public Table tablaClave(Long idProsOper)throws FinanMadridException{
		try {
			int sfont = 8;
			Font a9n = FontFactory.getFont(FontFactory.HELVETICA, sfont, Font.BOLD, new Color(0x00, 0x00, 0x00));
			
			Table table = new Table(1);
		    int H2widths[] = {100};
		    Cell cell;
		    Phrase p;
		    table.setPadding(1);
		    table.setSpacing(0);
		    table.setBorder(0);
		    table.setWidths(H2widths);
		    table.setWidth(100);

			    p = new Phrase(10, "Clave", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			    cell.setBackgroundColor(new Color(192, 192, 192));
			    cell.setColspan(1);
			    table.addCell(cell);
			    
			    p = new Phrase(10, "3532\n", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			    cell.setColspan(1);
			    table.addCell(cell);
			    
		      return table;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en tablaClave.");
		}
	}
	
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public Table tablaAvisoPrivacidad(Long idProsOper)throws FinanMadridException{
		try {
			int sfont = 8;
			Font a9n = FontFactory.getFont(FontFactory.HELVETICA, sfont, Font.BOLD, new Color(0x00, 0x00, 0x00));
			
			Table table = new Table(1);
		    int H2widths[] = {100};
		    Cell cell;
		    Phrase p;
		    table.setPadding(1);
		    table.setSpacing(0);
		    table.setBorder(0);
		    table.setWidths(H2widths);
		    table.setWidth(100);
		    
			    p = new Phrase(10, "Aviso de privacidad", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			    cell.setBackgroundColor(new Color(192, 192, 192));
			    cell.setColspan(1);
			    table.addCell(cell);
			    
			    p = new Phrase(10, "\nZurich Aseguradora Mexicana S.A de C.V con domicilio en Toreo Parque Central, Blvd. Manuel Ávila Camacho No.5, Torre b, Piso 20 Col. Lomas de Sotelo, Naucalpan de Juárez, Estado de México, CP. 53390 hace de su conocimiento que sus datos personales incluso los sensibles y los patrimoniales o financieros recabados con motivo de la relación jurídica que tengamos celebrada o que en su caso se celebre se trataran para todos los fines vinculados con dicha relación tales como identificación, operación, administración, análisis, ofrecimiento y promoción de bienes, productos y servicios y/o prospección comercial, así como para cumplir las obligaciones derivadas de tal relación y otros fines compatibles o análogos. El texto completo del presente aviso, así como sus modificaciones estarán a su disposición en la página www.zurich.com.mx "+
			    					"\n\nEn cumplimiento a lo dispuesto en el artículo 202 de la Ley de Instituciones de Seguros y de Fianzas, la documentación contractual y la nota técnica que integran este producto de seguro, quedaron registradas ante la Comisión Nacional de Seguros y Fianzas, a partir del día 6 de junio de 2016 con el número CNSF-S0037-0324-2016. Número de Registro en el RECAS otorgado por la CONDUSEF-002897-01", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			    cell.setColspan(1);
			    table.addCell(cell);
			    
		      return table;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en tablaAvisoPrivacidad.");
		}
	}
	
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public Table tablaFirmaAsegurado(Long idProsOper)throws FinanMadridException{
		try {
			int sfont = 8;
			Font a9n = FontFactory.getFont(FontFactory.HELVETICA, sfont, Font.BOLD, new Color(0x00, 0x00, 0x00));
			
			Table table = new Table(1);
		    int H2widths[] = {100};
		    Cell cell;
		    Phrase p;
		    table.setPadding(1);
		    table.setSpacing(0);
		    table.setBorder(0);
		    table.setWidths(H2widths);
		    table.setWidth(100);
		    
			    p = new Phrase(10, "Firma del asegurado", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			    cell.setBackgroundColor(new Color(192, 192, 192));
			    cell.setColspan(1);
			    table.addCell(cell);

			    p = new Phrase(10, "\n\n", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			    cell.setColspan(1);
			    table.addCell(cell);
			    
		      return table;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en tablaFirmaAsegurado.");
		}
	}
	
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public Table tablaFirmaContratante(Long idProsOper)throws FinanMadridException{
		try {
			int sfont = 8;
			Font a9n = FontFactory.getFont(FontFactory.HELVETICA, sfont, Font.BOLD, new Color(0x00, 0x00, 0x00));
			
			Table table = new Table(1);
		    int H2widths[] = {100};
		    Cell cell;
		    Phrase p;
		    table.setPadding(1);
		    table.setSpacing(0);
		    table.setBorder(0);
		    table.setWidths(H2widths);
		    table.setWidth(100);
		    
			    p = new Phrase(10, "Firma del Contratante", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			    cell.setBackgroundColor(new Color(192, 192, 192));
			    cell.setColspan(1);
			    table.addCell(cell);

			    String nombreCompleto = Mensajes.messages.getMessage("general.razon.social");
			    p = new Phrase(10, "\n\n"+nombreCompleto, a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			    cell.setColspan(1);
			    table.addCell(cell);
			    
		      return table;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en tablaFirmaContratante.");
		}
	}
	
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public Table tablaSelloDigital(Long idProsOper)throws FinanMadridException{
		try {
			int sfont = 8;
			Font a9n = FontFactory.getFont(FontFactory.HELVETICA, sfont, Font.BOLD, new Color(0x00, 0x00, 0x00));
			
			Table table = new Table(1);
		    int H2widths[] = {100};
		    Cell cell;
		    Phrase p;
		    table.setPadding(1);
		    table.setSpacing(0);
		    table.setBorder(0);
		    table.setWidths(H2widths);
		    table.setWidth(100);
		    
			    p = new Phrase(10, "Sello Digital", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			    cell.setBackgroundColor(new Color(192, 192, 192));
			    cell.setColspan(1);
			    table.addCell(cell);

			    p = new Phrase(10, "\n", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			    cell.setColspan(1);
			    table.addCell(cell);
			    
		      return table;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en tablaSelloDigital.");
		}
	}
	
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public Table tablaLineaValidacion(Long idProsOper)throws FinanMadridException{
		try {
			int sfont = 8;
			Font a9n = FontFactory.getFont(FontFactory.HELVETICA, sfont, Font.BOLD, new Color(0x00, 0x00, 0x00));
			
			Table table = new Table(1);
		    int H2widths[] = {100};
		    Cell cell;
		    Phrase p;
		    table.setPadding(1);
		    table.setSpacing(0);
		    table.setBorder(0);
		    table.setWidths(H2widths);
		    table.setWidth(100);
		    
			    p = new Phrase(10, "Línea de validación:", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			    cell.setBackgroundColor(new Color(192, 192, 192));
			    cell.setColspan(1);
			    table.addCell(cell);

			    p = new Phrase(10, "\n", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			    cell.setColspan(1);
			    table.addCell(cell);
			    
		      return table;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en tablaLineaValidacion.");
		}
	}
	
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public Table tablaLineaAdvertencia(Long idProsOper)throws FinanMadridException{
		try {
			int sfont = 8;
			Font a9n = FontFactory.getFont(FontFactory.HELVETICA, sfont, Font.BOLD, new Color(0x00, 0x00, 0x00));
			
			Table table = new Table(1);
		    int H2widths[] = {100};
		    Cell cell;
		    Phrase p;
		    table.setPadding(1);
		    table.setSpacing(0);
		    table.setBorder(0);
		    table.setWidths(H2widths);
		    table.setWidth(100);
		    
			    p = new Phrase(10, "Advertencia", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			    cell.setBackgroundColor(new Color(192, 192, 192));
			    cell.setColspan(1);
			    table.addCell(cell);
			    
		      return table;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en tablaLineaAdvertencia.");
		}
	}


	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public Table tablaTextoA(Long idProsOper)throws FinanMadridException{
		try {
			int sfont = 8;
			Font a9n = FontFactory.getFont(FontFactory.HELVETICA, sfont, Font.BOLD, new Color(0x00, 0x00, 0x00));
			
			Table table = new Table(1);
		    int H2widths[] = {100};
		    Cell cell;
		    Phrase p;
		    table.setPadding(1);
		    table.setSpacing(0);
		    table.setBorder(0);
		    table.setWidths(H2widths);
		    table.setWidth(100);
		    
			    p = new Phrase(10, "ADVERTENCIA: en caso de que desee nombrar Beneficiarios a menores de edad, no se debe señalar a un mayor de edad como representante de los menores para efecto de que, en su representación cobre la indemnización. Lo anterior porque las legislaciones civiles previenen la forma en que debe designarse tutores, albaceas, representantes de herederos u otros cargos similares y no consideran al contrato de seguro como el instrumento adecuado para tales designaciones. La designación que se hiciera de un mayor de edad como representante de menores Beneficiarios, durante la minoría de edad de ellos, legalmente puede implicar que se nombra Beneficiario al mayor de edad, quien en todo caso sólo tendría una obligación moral, pues la designación que se hace de Beneficiarios en un contrato de seguro le concede el derecho incondicionado de disponer de la suma asegurada. ", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			    cell.setColspan(1);
			    table.addCell(cell);

		      return table;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en tablaTextoA.");
		}
	}
	
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public Table tablaTextoB(Long idProsOper)throws FinanMadridException{
		try {
			int sfont = 8;
			Font a9n = FontFactory.getFont(FontFactory.HELVETICA, sfont, Font.BOLD, new Color(0x00, 0x00, 0x00));
			
			Table table = new Table(1);
		    int H2widths[] = {100};
		    Cell cell;
		    Phrase p;
		    table.setPadding(1);
		    table.setSpacing(0);
		    table.setBorder(0);
		    table.setWidths(H2widths);
		    table.setWidth(100);
		    
			    p = new Phrase(10, "'En cumplimiento a lo dispuesto en el articulo 202 de la Ley de Instituciones de Seguros y Fianzas, la documentación contractual y la nota técnica que integran este producto de seguro, quedaron registradas ante la Comisión Nacional de Seguros y Fianzas, a partir del día 18 de Diciembre de 2014, con el número CNSFS0118- 0567-2012 y el día 05 de Septiembre de 2013 con el número BADI-S0118-0025- 2013'.", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			    cell.setColspan(1);
			    table.addCell(cell);

		      return table;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en tablaTextoB.");
		}
	}
	
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public Table tablaReglamento(Long idProsOper)throws FinanMadridException{
		try {
			int sfont = 8;
			Font a9n = FontFactory.getFont(FontFactory.HELVETICA, sfont, Font.BOLD, new Color(0x00, 0x00, 0x00));
			
			Table table = new Table(1);
		    int H2widths[] = {100};
		    Cell cell;
		    Phrase p;
		    table.setPadding(1);
		    table.setSpacing(0);
		    table.setBorder(0);
		    table.setWidths(H2widths);
		    table.setWidth(100);
		    
			    p = new Phrase(10, "Reglamento del seguro de grupo", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			    cell.setBackgroundColor(new Color(192, 192, 192));
			    cell.setColspan(1);
			    table.addCell(cell);

		      return table;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en tablaReglamento.");
		}
	}
	
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public Table tablaAseguradora(Long idProsOper)throws FinanMadridException{
		try {
			int sfont = 8;
			Font a9n = FontFactory.getFont(FontFactory.HELVETICA, sfont, Font.BOLD, new Color(0x00, 0x00, 0x00));
			
			Table table = new Table(1);
		    int H2widths[] = {100};
		    Cell cell;
		    Phrase p;
		    table.setPadding(1);
		    table.setSpacing(0);
		    table.setBorder(0);
		    table.setWidths(H2widths);
		    table.setWidth(100);
		    
			    p = new Phrase(10, "La Aseguradora cubre al Asegurado en los términos y condiciones contratado en la póliza, siempre que la Carta Cobertura se encuentre vigente al momento de ocurrir el siniestro.", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			    cell.setColspan(1);
			    table.addCell(cell);

		      return table;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en tablaAseguradora.");
		}
	}
	
	
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public Table tablaLosCertificados(Long idProsOper)throws FinanMadridException{
		try {
			int sfont = 8;
			Font a9n = FontFactory.getFont(FontFactory.HELVETICA, sfont, Font.BOLD, new Color(0x00, 0x00, 0x00));
			
			Table table = new Table(1);
		    int H2widths[] = {100};
		    Cell cell;
		    Phrase p;
		    table.setPadding(1);
		    table.setSpacing(0);
		    table.setBorder(0);
		    table.setWidths(H2widths);
		    table.setWidth(100);
		    
			    p = new Phrase(10, "" +
			    		"" +
			    		"  \nEN CUMPLIMIENTO AL ARTÍCULO 16 DEL REGLAMENTO DEL SEGURO DE GRUPO SE TRANSCRIBEN LOS SIGUIENTES ARTÍCULOS." +
			    		"  \nArtículo 17.- Las personas que ingresen al Grupo o Colectividad asegurado con posterioridad a la celebración del contrato y que hayan dado su consentimiento para ser asegurados dentro de los treinta días naturales siguientes a su ingreso, quedarán aseguradas con las mismas condiciones en que fue contratada la póliza, desde el momento en que adquirieron las características para formar parte del Grupo o Colectividad de que se trate." +
			    		"  Con independencia de lo previsto en el párrafo anterior, tratándose de personas que soliciten su ingreso al Grupo o Colectividad asegurado con posterioridad a la celebración del contrato y que hayan dado su consentimiento después de los treinta días naturales siguientes a la fecha en que hubieran adquirido el derecho de formar parte del mismo, la Aseguradora, dentro de los treinta días naturales siguientes a la fecha en que se le haya comunicado esa situación, podrá exigir requisitos médicos u otros para asegurarlas, si no lo hace quedarán aseguradas con las mismas condiciones en que fue contratada la póliza." +
			    		"  \nArtículo 18.- Las personas que se separen definitivamente del Grupo o Colectividad asegurado, dejarán de estar aseguradas desde el momento de su separación, quedando sin validez alguna el Certificado individual expedido. En este caso, la Aseguradora restituirá la parte de la prima neta no devengada de dichos Integrantes calculada en días exactos, a quienes la hayan aportado, en la proporción correspondiente." +
			    		"  \nArtículo 21.- La Aseguradora podrá renovar los contratos de Seguros de Grupo y del Seguro Colectivo cuando la temporalidad sea de un año o de plazos menores, mediante endoso a la póliza en las mismas condiciones en que fueron contratadas, siempre que se reúnan los requisitos del presente Reglamento en la fecha de vencimiento del contrato. En cada renovación se aplicarán las primas de tarifa obtenidas conforme a los procedimientos registrados ante la Comisión en las notas técnicas respectivas." +
			    		"  \nENTREGA DE CERTIFICADOS" +
			    		"  \nLa COMPAÑÍA expedirá y enviará al CONTRATANTE, para que éste los entregue a los Asegurados, los Certificados Individuales; en caso de tratarse de una póliza Autoadministrada será obligación del CONTRATANTE entregar el Certificado Individual. En todos los casos, el ASEGURADO podrá solicitar a la COMPAÑÍA la Póliza o el Certificado correspondiente" +	"" +
			    		"" +
			    		"", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			    cell.setColspan(1);
			    table.addCell(cell);

		      return table;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en tablaLosCertificados.");
		}
	}
	
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public Table tablaLineaValidacion2(Long idProsOper)throws FinanMadridException{
		try {
			int sfont = 8;
			Font a9n = FontFactory.getFont(FontFactory.HELVETICA, sfont, Font.BOLD, new Color(0x00, 0x00, 0x00));
			
			Table table = new Table(1);
		    int H2widths[] = {100};
		    Cell cell;
		    Phrase p;
		    table.setPadding(1);
		    table.setSpacing(0);
		    table.setBorder(0);
		    table.setWidths(H2widths);
		    table.setWidth(100);
		    
			    p = new Phrase(10, "\t\t\t\t\t\t\t\tLínea de validación:", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			    cell.setColspan(1);
			    table.addCell(cell);

		      return table;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en tablaLineaValidacion2.");
		}
	}
	
	/**
	 * 	
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public Table tablaAsertaSeguros(Long idProsOper)throws FinanMadridException{
		try {
			int sfont = 8;
			Font a9n = FontFactory.getFont(FontFactory.HELVETICA, sfont, Font.BOLD, new Color(0x00, 0x00, 0x00));
			
			Table table = new Table(1);
		    int H2widths[] = {100};
		    Cell cell;
		    Phrase p;
		    table.setPadding(1);
		    table.setSpacing(0);
		    table.setBorder(0);
		    table.setWidths(H2widths);
		    table.setWidth(100);
		    
			    p = new Phrase(10, "SEGUROS SURA S.A. DE C.V.;	con domicilio en BOULEVARD ADOLFO LOPEZ MATEOS 2448 ALTAVISTA Código Postal:01060 Ciudad de México\n", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			    cell.setColspan(1);
			    table.addCell(cell);

		      return table;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en tablaAsertaSeguros.");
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
      int H2widths[] = {50};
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
        jpg = Image.getInstance(DataHard.ADDSERV + "zurich_logo.gif");
        jpg.scalePercent(25);
        ch = new Chunk(jpg, 0, -5);
        p = new Phrase(10, "\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t      CONSENTIMIENTO - CERTIFICADO      \n\n \t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\tDE SEGURO DEUDOR CON DESEMPLEO\n");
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
      p.add(new Phrase(6, ""+ "\n", pagina));
      cell = new Cell();
      cell.add(p);
      cell.setBorder(0);
      table.addCell(cell);

      return table;
	} catch (Exception e) {
		throw new FinanMadridException(e, "error.general", "Error en tablaEncabezado.");
	}
  }

   /**
    * 
    * @param numeroHoja
    * @return
    * @throws FinanMadridException
    */
	public Paragraph tablaNumeracionHojas(String numeroHoja)throws FinanMadridException{
		try {
			Paragraph para = new Paragraph();
			para.add(new Phrase("" ,pagina));
			Paragraph pp = new Paragraph(new Phrase("Pag "+numeroHoja+"-3 ", pagina));
			para.setAlignment(Element.ALIGN_RIGHT);
			para.add(pp);
			return para;
		
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en tablaNumeracionHojas.");
		}
	}

  

}