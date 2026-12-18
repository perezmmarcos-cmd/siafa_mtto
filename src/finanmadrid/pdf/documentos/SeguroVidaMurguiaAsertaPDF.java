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
import finanmadrid.forms.autorizaciones.detalleSolicitud.SeguroVidaMurguiaPdfForm;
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
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;

public class SeguroVidaMurguiaAsertaPDF extends SiafaAction {
	private static Log log = LogFactory.getLog(SeguroVidaMurguiaAsertaPDF.class);

	public SeguroVidaMurguiaAsertaPDF() {
	
	}

	private static final long serialVersionUID = 1L;
	private Font  A9n, A10n, A8n, pagina;
	
	/**
	 * 
	 * @throws FinanMadridException
	 */
	public void creaFuentes()throws FinanMadridException{
		  try {
			  pagina = FontFactory.getFont(FontFactory.HELVETICA, 12, Font.BOLD, new Color(0x00, 0x00, 0x00));
			  A9n = FontFactory.getFont(FontFactory.HELVETICA, 8, Font.BOLD, new Color(0x00, 0x00, 0x00));
			  A10n = FontFactory.getFont(FontFactory.HELVETICA, 8, Font.BOLD, new Color(0x00, 0x00, 0x00));
			  A8n = FontFactory.getFont(FontFactory.HELVETICA, 8, Font.BOLD, new Color(0x00, 0x00, 0x00));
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
			SeguroVidaMurguiaPdfForm forma=(SeguroVidaMurguiaPdfForm)form;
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
  public void generaRelacion(HttpServletRequest req, HttpServletResponse res,SeguroVidaMurguiaPdfForm forma) throws FinanMadridException{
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
  public void generador(HttpServletRequest req, Document document,SeguroVidaMurguiaPdfForm forma) throws FinanMadridException {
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
		    document.add(tablaPersonasFisicas(forma.getIdProsOper()));
		    document.add((tablaReglaSuma(forma.getIdProsOper())));
		    document.add((tablaDesignoBeneficiario(forma.getIdProsOper())));
		    document.add((tablaNombre(forma.getIdProsOper())));
		    document.add((tablaIdentificacion(forma.getIdProsOper())));
		    document.add((tablaVersion(forma.getIdProsOper())));
			document.add((tablaVigencia(forma.getIdProsOper())));
			
		    document.newPage();
		    document.add(tablaNumeracionHojas("2"));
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
		    document.add((tablaLineaAdvertencia(forma.getIdProsOper())));
			document.add((tablaTextoA(forma.getIdProsOper())));
//			document.add((tablaTextoB(forma.getIdProsOper())));
			document.add((tablaFirmaAsegurado(forma.getIdProsOper())));
			document.add((tablaFirmaContratante(forma.getIdProsOper())));
			document.add((tablaReglamento(forma.getIdProsOper())));
			document.add((tablaAseguradora(forma.getIdProsOper())));
			document.add((tablaLosCertificados(forma.getIdProsOper())));
			document.add((tablaLineaValidacion2(forma.getIdProsOper())));
			document.add((tablaAsertaSeguros(forma.getIdProsOper())));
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
		    
			    p = new Phrase(10, "Contribución del asegurado al pago de la prima :", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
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
			    
			    p = new Phrase(10, "FALL \nDES", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			    cell.setColspan(1);
			    table.addCell(cell);
			    
			    p = new Phrase(10, "FALLECIMIENTO \nDESEMPLEO** O INVALIDEZ TOTAL TEMPORAL POR ACCIDENTE O ENFERMEDAD**", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			    cell.setColspan(1);
			    table.addCell(cell);
			    
			    p = new Phrase(10, "BÁSICA \nADICIONAL ", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			    cell.setColspan(1);
			    table.addCell(cell);
			    
			    p = new Phrase(10, "SALDO INSOLUTO \nHasta 3 mensualidades del crédito, con máximo de $10,000.00 por mensualidad  ", a9n);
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
		    
			    p = new Phrase(10, "* La regla de suma asegurada indicada tiene como máximo la SAMI indicado en la póliza.", a9n);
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
		    
		    
			    p = new Phrase(10, "Designo como beneficiario a", a9n);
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
		    
			    p = new Phrase(10, "Nombre     Parentesco*     Fec nac.           ", a9n);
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

			    p = new Phrase(10, "\n", a9n);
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
			    
			    p = new Phrase(10, "\n", a9n);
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
			    
			    p = new Phrase(10, "ASERTA SEGUROS VIDA, S.A. DE C.V., GRUPO FINANCIERO ASERTA; con domicilio en Periférico Sur 4829, Edificio Torre Jade Oficinas 701 y 702 Col. Parque del Pedregal, Delegación Tlalpan, C.P. 14010, México, D.F.; protege, recaba, trata y utiliza sus Datos Personales para proveer los servicios y productos que ha solicitado; informarle sobre cambios en los mismos; cumplir con las obligaciones contractuales contraídas con usted; cumplir con obligaciones de ley; ejecutar contratos y convenios con terceros que actúan a nuestro nombre, conservación e integración de expedientes de identificación, evaluar calidad en servicios e informarle de nuevos servicios y productos. El contenido íntegro de este AVISO está a su disposición en www.asertavida.com.mx", a9n);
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
		    
			    p = new Phrase(10, "En el caso de que se desee nombrar beneficiarios a menores de edad no se debe señalar a un mayor de edad como representante de los menores para que, en su representación, cobre la indemnización. Lo anterior porque las legislaciones civiles previenen la forma en que debe designarse a tutores, albaceas, representantes de herederos u otros cargos similares y no consideran al contrato de seguro como e instrumento adecuado para tales designaciones. La designación que se hiciera de un mayor de edad como representante de menores beneficiarios, durante la minoría de edad de ellos legalmente puede implicar que se nombra beneficiario al mayor de edad, quien en todo caso sólo tendría una obligación moral, pues la designación que se hace de beneficiarios en un contrato de seguro, le concede el derecho incondicionado de disponer de la suma asegurada. La aseguradora expide la Carta Cobertura la cual será entregada al Asegurado al momento de firmar el mismo. Doy mi consentimiento para formar parte del Seguro de Vida Grupo solicitado a la aseguradora y autorizo a los médicos y hospitales que me hayan asistido para que proporcionen a la aseguradora todos los informes que se refieran a mi salud y expresamente declaro que todo lo anteriormente expuesto es verídico, asimismo manifiesto que conozco las Condiciones Generales y Particulares del Contrato de Seguro, las cuales me han sido proporcionadas en la fecha de firma del presente.", a9n);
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
		    
			    p = new Phrase(10, "Los certificados de todos y cada uno de los asegurados, así como las Condiciones Generales de su póliza serán entregados por La Aseguradora al contratante quien a su vez se obliga a hacer llegar los citados documentos a cada asegurado.", a9n);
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
		    
			    p = new Phrase(10, "ASERTA SEGUROS VIDA, S.A. DE C.V., GRUPO FINANCIERO ASERTA\nPeriférico Sur No. 4829, Edificio Torre Jade 701 y 702, Col. Parque del Pedregal\nDelegación Tlalpan, C.P. 14010, México, D.F.\nPara mayor información contáctanos sin costo al 01800 911 09 00 ó visite www.asertavida.com.mx\n", a9n);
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
        jpg = Image.getInstance(DataHard.ADDSERV + "asertaIcono.gif");
        jpg.scalePercent(50);
        ch = new Chunk(jpg, 0, -5);
        p = new Phrase(10, "\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t      CARTA - COBERTURA      \n\n \t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\tSEGURO DE VIDA DEUDOR\n");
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