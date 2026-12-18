package finanmadrid.pdf.documentos;

import hildebrando.framework.logging.Logger;

import java.awt.Color;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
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
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.forms.autorizaciones.detalleSolicitud.SeguroVidaMurguiaPdfForm;
import finanmadrid.persistencia.pojo.Amortizaciones;
import finanmadrid.persistencia.pojo.Beneficiarios;
import finanmadrid.persistencia.pojo.CatEstadosCivil;
import finanmadrid.persistencia.pojo.Cotizaciones;
import finanmadrid.persistencia.pojo.Empleos;
import finanmadrid.persistencia.pojo.Fisicas;
import finanmadrid.persistencia.pojo.InfJuridica;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectosFisicos;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;

public class SeguroVidaMurguiaPDF extends SiafaAction {
	private static Log log = LogFactory.getLog(SeguroVidaMurguiaPDF.class);

	public SeguroVidaMurguiaPDF() {
	
	}

	private static final long serialVersionUID = 1L;
	private Font  A9n, A10n, A8n, pagina;
	
	/**
	 * Ejecución Inicial
	 */
	public ActionForward execute(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		log.info("SeguroVidaMurguiaPDF");
		try {
			SeguroVidaMurguiaPdfForm forma=(SeguroVidaMurguiaPdfForm)form;

			generaRelacion(request, response,forma);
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
			  A8n = FontFactory.getFont(FontFactory.HELVETICA, 7, Font.BOLD, new Color(0x00, 0x00, 0x00));
			} catch (Exception e) {
				log.error("Al Ingresar a la pantalla creaFuentes, " + e.getMessage());			
			}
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
		    document.add(tablaEncabezado(req));
		    document.add(tablaContratante(forma.getIdProsOper()));
		    document.add(tablaNombreAsegurado(forma.getIdProsOper()));
		    document.add(tablaSexoEsdoCivilOcupacion(forma.getIdProsOper()));
		    document.add(tablaMontoPlazo(forma.getIdProsOper()));
		    document.add(tablaCoberturasLimites(forma.getIdProsOper()));
		    document.add(tablaSami(req));
		    document.add((tablaFallecimientoYdesempleo()));
		    document.add((tablaBeneficiarios(forma.getIdProsOper())));
		    document.add((tablaBebeficiarioIrrevocable()));
		    
		    document.add(tablaVentajas(req,forma.getIdProsOper()));
		    
		    document.add((tablaChubbMexico()));
		    document.add((tablaChubbDomicilio()));
		    document.add((tablaChubbWWW()));
		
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
	@SuppressWarnings("unchecked")
	public Table tablaContratante(Long idProsOper)throws FinanMadridException{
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
		    


			  String nombreCompleto = Mensajes.messages.getMessage("general.razon.social");
			  Operaciones operaciones = (Operaciones) getSiafaManejador().findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ? ", idProsOper);
			  
			  VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) getSiafaManejador().findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());



			  List<Amortizaciones> amortizaciones = (List<Amortizaciones>) getSiafaManejador().findByProperties(Amortizaciones.class, "id.operaciones.idOper = ? ", operaciones.getIdOper());
			  

			  String numeroContrato = operaciones.getNumeroContrato();



			  @SuppressWarnings("unused")
			  Double montoInicial = 0.0; 
			  @SuppressWarnings("unused")
			  String sexo = "";
		      @SuppressWarnings("unused")
			  String estadoCivil = ""; 
			  for (Amortizaciones elemento : amortizaciones) {
		    	  if(new Long(1).equals(elemento.getId().getNumeroRecibo())){
		    		  montoInicial = elemento.getAmortizacion()+elemento.getInteres()+elemento.getIva()+elemento.getExtra();
		    		  break;
		    	  }
			  }
		      
			  Prospecto prospecto = (Prospecto) getSiafaManejador().findUniqueByProperties(Prospecto.class , "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio in (4,9) and statusActivo = 'S'  ", idProsOper);

		      if(new Long(1L).equals(vwClientesProspecto.getTp())){
					ProspectosFisicos prospectosFisicos = (ProspectosFisicos) getSiafaManejador().findUniqueByProperties(ProspectosFisicos.class, "idProsFisico = ? ", prospecto.getId().getIdAccesorio());
					CatEstadosCivil catEstadosCivil = (CatEstadosCivil) getSiafaManejador().findUniqueByProperties(CatEstadosCivil.class, "cveEdoCivil = ? ", prospectosFisicos.getCatEstadosCivil().getCveEdoCivil());
					estadoCivil = catEstadosCivil.getDescripcion();
					
					
					if("M".equals(prospectosFisicos.getSexo())){
						  sexo = "Femenino";
					}else if("F".equals(prospectosFisicos.getSexo())){
						  sexo = "Masculino";
					}
		      }
		      
		      
			    p = new Phrase(10, "Contratante.", a9n);
			    cell = new Cell(p);
			    //cell.setBorder(1);
			    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			    cell.setBackgroundColor(new Color(192, 192, 192));
			    cell.setColspan(1);
			    table.addCell(cell);

			    p = new Phrase(10, "Certificado No.", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			    cell.setBackgroundColor(new Color(192, 192, 192));
			    cell.setColspan(1);
			    table.addCell(cell);

			    p = new Phrase(10, "NO. CONTRATO.", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			    cell.setBackgroundColor(new Color(192, 192, 192));
			    cell.setColspan(1);
			    table.addCell(cell);
				
		    	p = new Phrase(10,nombreCompleto, a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			    cell.setColspan(1);
			    table.addCell(cell);

			    p = new Phrase(10, idProsOper.toString(), a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			    cell.setColspan(1);
			    table.addCell(cell);
			    
			    p = new Phrase(10,numeroContrato , a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			    cell.setColspan(1);
			    table.addCell(cell);
		      
		       return table;
		      


		} catch (Exception e) {

			e.printStackTrace();
		}
		return null;
	}
	

	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	@SuppressWarnings("unchecked")
	public Table tablaNombreAsegurado(Long idProsOper)throws FinanMadridException{
		try {
			int sfont = 8;
			Font a9n = FontFactory.getFont(FontFactory.HELVETICA, sfont, Font.BOLD, new Color(0x00, 0x00, 0x00));
			
			Table table = new Table(3);
		    int H2widths[] = {34, 33,33};
		    Cell cell;
		    Phrase p;
		    table.setPadding(1);
		    table.setSpacing(0);
		    table.setBorder(0);
		    table.setWidths(H2widths);
		    table.setWidth(100);
		    


			  String nombreCompleto = "";
			  Operaciones operaciones = (Operaciones) getSiafaManejador().findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ? ", idProsOper);
			  
			  VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) getSiafaManejador().findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());



			  List<Amortizaciones> amortizaciones = (List<Amortizaciones>) getSiafaManejador().findByProperties(Amortizaciones.class, "id.operaciones.idOper = ? ", operaciones.getIdOper());
			  
			  nombreCompleto = vwClientesProspecto.getNombre()+" "+vwClientesProspecto.getPaterno()+" "+vwClientesProspecto.getMaterno(); 




			  @SuppressWarnings("unused")
			  Double montoInicial = 0.0; 
			  @SuppressWarnings("unused")
			  String sexo = "";
		      @SuppressWarnings("unused")
			  String estadoCivil = ""; 
			  for (Amortizaciones elemento : amortizaciones) {
		    	  if(new Long(1).equals(elemento.getId().getNumeroRecibo())){
		    		  montoInicial = elemento.getAmortizacion()+elemento.getInteres()+elemento.getIva()+elemento.getExtra();
		    		  break;
		    	  }
			  }
		      
			  Prospecto prospecto = (Prospecto) getSiafaManejador().findUniqueByProperties(Prospecto.class , "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio in (4,9) and statusActivo = 'S'  ", idProsOper);

		      if(new Long(1L).equals(vwClientesProspecto.getTp())){
					ProspectosFisicos prospectosFisicos = (ProspectosFisicos) getSiafaManejador().findUniqueByProperties(ProspectosFisicos.class, "idProsFisico = ? ", prospecto.getId().getIdAccesorio());
					CatEstadosCivil catEstadosCivil = (CatEstadosCivil) getSiafaManejador().findUniqueByProperties(CatEstadosCivil.class, "cveEdoCivil = ? ", prospectosFisicos.getCatEstadosCivil().getCveEdoCivil());
					estadoCivil = catEstadosCivil.getDescripcion();
					
					
					if("M".equals(prospectosFisicos.getSexo())){
						  sexo = "Femenino";
					}else if("F".equals(prospectosFisicos.getSexo())){
						  sexo = "Masculino";
					}
		      }
		      
		      
			    p = new Phrase(10, "Nombre del Asegurado.", a9n);
			    cell = new Cell(p);
			    //cell.setBorder(1);
			    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			    cell.setBackgroundColor(new Color(192, 192, 192));
			    cell.setColspan(2);
			    table.addCell(cell);

			    p = new Phrase(10, "Póliza No.", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			    cell.setBackgroundColor(new Color(192, 192, 192));
			    cell.setColspan(1);
			    table.addCell(cell);

		    	p = new Phrase(10,nombreCompleto, a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			    cell.setColspan(2);
			    table.addCell(cell);

			    p = new Phrase(10, idProsOper+"", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			    cell.setColspan(1);
			    table.addCell(cell);
		      
		      
		      return table;
		} catch (Exception e) {

			e.printStackTrace();
		}
		return null;
	}
	


	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	@SuppressWarnings("unchecked")
	public Table tablaSexoEsdoCivilOcupacion(Long idProsOper)throws FinanMadridException{
		try {
			int sfont = 8;
			Font a9n = FontFactory.getFont(FontFactory.HELVETICA, sfont, Font.BOLD, new Color(0x00, 0x00, 0x00));
			
			Table table = new Table(3);
		    int H2widths[] = {34, 33,33};
		    Cell cell;
		    Phrase p;
		    table.setPadding(1);
		    table.setSpacing(0);
		    table.setBorder(0);
		    table.setWidths(H2widths);
		    table.setWidth(100);
		    


			  @SuppressWarnings("unused")
			  String nombreCompleto = "";
			  Operaciones operaciones = (Operaciones) getSiafaManejador().findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ? ", idProsOper);
			  
			  VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) getSiafaManejador().findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());



			  List<Amortizaciones> amortizaciones = (List<Amortizaciones>) getSiafaManejador().findByProperties(Amortizaciones.class, "id.operaciones.idOper = ? ", operaciones.getIdOper());
			  
			  nombreCompleto = vwClientesProspecto.getNombre()+" "+vwClientesProspecto.getPaterno()+" "+vwClientesProspecto.getMaterno(); 


			  String rfc = vwClientesProspecto.getRfc();

			  @SuppressWarnings("unused")
			  Double montoInicial = 0.0; 
			  String sexo = "";
		      String estadoCivil = ""; 
			  for (Amortizaciones elemento : amortizaciones) {
		    	  if(new Long(1).equals(elemento.getId().getNumeroRecibo())){
		    		  montoInicial = elemento.getAmortizacion()+elemento.getInteres()+elemento.getIva()+elemento.getExtra();
		    		  break;
		    	  }
			  }
		      
			  Prospecto prospecto = (Prospecto) getSiafaManejador().findUniqueByProperties(Prospecto.class , "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio in (4,9) and statusActivo = 'S'  ", idProsOper);

		      if(new Long(1L).equals(vwClientesProspecto.getTp())){
					ProspectosFisicos prospectosFisicos = (ProspectosFisicos) getSiafaManejador().findUniqueByProperties(ProspectosFisicos.class, "idProsFisico = ? ", prospecto.getId().getIdAccesorio());
					CatEstadosCivil catEstadosCivil = (CatEstadosCivil) getSiafaManejador().findUniqueByProperties(CatEstadosCivil.class, "cveEdoCivil = ? ", prospectosFisicos.getCatEstadosCivil().getCveEdoCivil());
					estadoCivil = catEstadosCivil.getDescripcion();
					
					
					if("M".equals(prospectosFisicos.getSexo())){
						  sexo = "Masculino";
					}else if("F".equals(prospectosFisicos.getSexo())){
						  sexo = "Femenino";
					}
		      }
		      
		      
			  Prospecto prospectoEmpleo = (Prospecto) getSiafaManejador().findUniqueByProperties(Prospecto.class , "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio in (4,9) and statusActivo = 'S'  ", idProsOper);
			  Empleos empleos = (Empleos) getSiafaManejador().findUniqueByProperties(Empleos.class , "idEmpleo = ?  ", prospectoEmpleo.getId().getIdAccesorio());

		      
			    p = new Phrase(10, "Sexo:", a9n);
			    cell = new Cell(p);
			    //cell.setBorder(1);
			    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			    cell.setBackgroundColor(new Color(192, 192, 192));
			    cell.setColspan(2);
			    table.addCell(cell);

			    p = new Phrase(10, "Fecha de Nacimiento:", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			    cell.setBackgroundColor(new Color(192, 192, 192));
			    cell.setColspan(1);
			    table.addCell(cell);

		    	p = new Phrase(10,sexo, a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			    //cell.setBackgroundColor(new Color(192, 192, 192));
			    cell.setColspan(2);
			    table.addCell(cell);

			    p = new Phrase(10, Parser.shDate(obtenerFechaNacimiento(idProsOper)), a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			    cell.setColspan(1);
			    table.addCell(cell);
			    
			    p = new Phrase(10, "Edo. Civil:", a9n);
			    cell = new Cell(p);
			    //cell.setBorder(1);
			    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			    cell.setBackgroundColor(new Color(192, 192, 192));
			    cell.setColspan(2);
			    table.addCell(cell);

			    p = new Phrase(10, "R.F.C.:", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			    cell.setBackgroundColor(new Color(192, 192, 192));
			    cell.setColspan(1);
			    table.addCell(cell);

		    	p = new Phrase(10,estadoCivil, a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			    cell.setColspan(2);
			    table.addCell(cell);

			    p = new Phrase(10, rfc, a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			    cell.setColspan(1);
			    table.addCell(cell);
			    


			    p = new Phrase(10, "Ocupación:", a9n);
			    cell = new Cell(p);
			    //cell.setBorder(1);
			    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			    cell.setBackgroundColor(new Color(192, 192, 192));
			    cell.setColspan(2);
			    table.addCell(cell);

			    p = new Phrase(10, "Categoría:", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			    cell.setBackgroundColor(new Color(192, 192, 192));
			    cell.setColspan(1);
			    table.addCell(cell);

		    	p = new Phrase(10,empleos.getPuesto(), a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			    cell.setColspan(2);
			    table.addCell(cell);

			    p = new Phrase(10, "", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			    cell.setColspan(1);
			    table.addCell(cell);

			    return table;
		      


		} catch (Exception e) {

			e.printStackTrace();
		}
		return null;
	}
	



	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	@SuppressWarnings("unchecked")
	public Table tablaMontoPlazo(Long idProsOper)throws FinanMadridException{
		try {
			int sfont = 8;
			Font a9n = FontFactory.getFont(FontFactory.HELVETICA, sfont, Font.BOLD, new Color(0x00, 0x00, 0x00));
			
			Table table = new Table(3);
		    int H2widths[] = {34, 33,33};
		    Cell cell;
		    Phrase p;
		    table.setPadding(1);
		    table.setSpacing(0);
		    table.setBorder(0);
		    table.setWidths(H2widths);
		    table.setWidth(100);
		    


			  @SuppressWarnings("unused")
			  String nombreCompleto = "";
			  Operaciones operaciones = (Operaciones) getSiafaManejador().findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ? ", idProsOper);
			  
			  VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) getSiafaManejador().findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());
			  VwProsVehiculoCotizacion vwProsVehiculoCotizacion = (VwProsVehiculoCotizacion) getSiafaManejador().findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());
			  Cotizaciones cotizaciones = (Cotizaciones) getSiafaManejador().findUniqueByProperties(Cotizaciones.class, "idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());

			  List<Amortizaciones> amortizaciones = (List<Amortizaciones>) getSiafaManejador().findByProperties(Amortizaciones.class, "id.operaciones.idOper = ? ", operaciones.getIdOper());
			  
			  nombreCompleto = vwClientesProspecto.getNombre()+" "+vwClientesProspecto.getPaterno()+" "+vwClientesProspecto.getMaterno(); 




			  @SuppressWarnings("unused")
			  Double montoInicial = 0.0; 
			  @SuppressWarnings("unused")
			  String sexo = "";
		      @SuppressWarnings("unused")
		      String estadoCivil = ""; 
			  for (Amortizaciones elemento : amortizaciones) {
		    	  if(new Long(1).equals(elemento.getId().getNumeroRecibo())){
		    		  montoInicial = elemento.getAmortizacion()+elemento.getInteres()+elemento.getIva()+elemento.getExtra();
		    		  break;
		    	  }
			  }
		      
			  Prospecto prospecto = (Prospecto) getSiafaManejador().findUniqueByProperties(Prospecto.class , "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio in (4,9) and statusActivo = 'S'  ", idProsOper);

		      if(new Long(1L).equals(vwClientesProspecto.getTp())){
					ProspectosFisicos prospectosFisicos = (ProspectosFisicos) getSiafaManejador().findUniqueByProperties(ProspectosFisicos.class, "idProsFisico = ? ", prospecto.getId().getIdAccesorio());
					CatEstadosCivil catEstadosCivil = (CatEstadosCivil) getSiafaManejador().findUniqueByProperties(CatEstadosCivil.class, "cveEdoCivil = ? ", prospectosFisicos.getCatEstadosCivil().getCveEdoCivil());
					estadoCivil = catEstadosCivil.getDescripcion();
					
					
					if("M".equals(prospectosFisicos.getSexo())){
						  sexo = "Femenino";
					}else if("F".equals(prospectosFisicos.getSexo())){
						  sexo = "Masculino";
					}
		      }
		      
			    p = new Phrase(10, "Monto inicial del crédito:", a9n);
			    cell = new Cell(p);
			    //cell.setBorder(1);
			    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			    cell.setBackgroundColor(new Color(192, 192, 192));
			    cell.setColspan(2);
			    table.addCell(cell);

			    p = new Phrase(10, "SAMI:", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			    cell.setBackgroundColor(new Color(192, 192, 192));
			    cell.setColspan(1);
			    table.addCell(cell);

		    	p = new Phrase(10,cotizaciones.getMensualidad()+"", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			    cell.setColspan(2);
			    table.addCell(cell);

			    p = new Phrase(10, "SALDO INSOLUTO", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			    cell.setColspan(1);
			    table.addCell(cell);
			    
			    p = new Phrase(10, "Plazo del adeudo:", a9n);
			    cell = new Cell(p);
			    //cell.setBorder(1);
			    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			    cell.setBackgroundColor(new Color(192, 192, 192));
			    cell.setColspan(2);
			    table.addCell(cell);

			    p = new Phrase(10, "Tipo de Crédito:", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			    cell.setBackgroundColor(new Color(192, 192, 192));
			    cell.setColspan(1);
			    table.addCell(cell);

		    	p = new Phrase(10,cotizaciones.getPlazo()+"", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			    cell.setColspan(2);
			    table.addCell(cell);

			    p = new Phrase(10, "AUTOMOTRIZ", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			    cell.setColspan(1);
			    table.addCell(cell);


			    return table; 
		      
		} catch (Exception e) {

			e.printStackTrace();
		}
		return null;
	}
	



	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public Table tablaCoberturasLimites(Long idProsOper)throws FinanMadridException{
		try {
			int sfont = 8;
			Font a9n = FontFactory.getFont(FontFactory.HELVETICA, sfont, Font.BOLD, new Color(0x00, 0x00, 0x00));
			
			Table table = new Table(3);
		    int H2widths[] = {34, 33,33};
		    Cell cell;
		    Phrase p;
		    table.setPadding(1);
		    table.setSpacing(0);
		    table.setBorder(0);
		    table.setWidths(H2widths);
		    table.setWidth(100);
		       
			    p = new Phrase(10, "Coberturas y Límites.", a9n);
			    cell = new Cell(p);
			    //cell.setBorder(1);
			    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			    cell.setBackgroundColor(new Color(192, 192, 192));
			    cell.setColspan(3);
			    table.addCell(cell);

			    p = new Phrase(10, "Coberturas", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			    //cell.setBackgroundColor(new Color(192, 192, 192));
			    cell.setColspan(3);
			    table.addCell(cell);

			    p = new Phrase(10, "Fallecimiento", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			    //cell.setBackgroundColor(new Color(192, 192, 192));
			    cell.setColspan(3);
			    table.addCell(cell);
				
			    p = new Phrase(10, "Desempleo ", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			    //cell.setBackgroundColor(new Color(192, 192, 192));
			    cell.setColspan(3);
			    table.addCell(cell);
			    
			    
//		    	p = new Phrase(10,"", a9n);
//			    cell = new Cell(p);
//			    cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
//			    cell.setColspan(1);
//			    table.addCell(cell);
//
//			    p = new Phrase(10, "", a9n);
//			    cell = new Cell(p);
//			    cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
//			    cell.setColspan(1);
//			    table.addCell(cell);
//			    
//			    p = new Phrase(10,"" , a9n);
//			    cell = new Cell(p);
//			    cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
//			    cell.setColspan(1);
//			    table.addCell(cell);


			    return table; 
		      
		} catch (Exception e) {

			e.printStackTrace();
		}
		return null;
	}
	

	/**
	 * obtiene fecha de cumpleanios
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
        jpg = Image.getInstance(DataHard.ADDSERV + "murguia1.gif");
        jpg.scalePercent(50);
        ch = new Chunk(jpg, 0, -5);
        p = new Phrase(10, "\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\tCONSENTIMIENTO / CERTIFICADO INDIVIDUAL\n");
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
		throw new FinanMadridException(e, "error ", "Error en tablaEncabezado.");
	}
  }


  /**
   * 
   * @param req
   * @return
   * @throws FinanMadridException
   */
  public Paragraph tablaSami(HttpServletRequest req)throws FinanMadridException{
    try {
    	Paragraph pr = new Paragraph(new Phrase("" +
    		"*SAMI: El monto total de la Suma Asegurada por cada cobertura esta limitado a la Suma Asegurada Máxima Individual sin requisitos de asegurabilidad. " +
    		" ", A10n));
    	pr.setAlignment(Element.ALIGN_JUSTIFIED);
      return pr;
	} catch (Exception e) {
		throw new FinanMadridException(e, "error ", "Error en tablaSami.");
	}
  }
  

  /**
   * 
   * @return
   * @throws FinanMadridException
   */
  public Paragraph tablaFallecimientoYdesempleo()throws FinanMadridException{
	    try {
	    	Paragraph pr = new Paragraph(new Phrase("" +
	    		"\n I)  Fallecimiento(solo titular):saldo insoluto al momento del siniestro." +
	    		"\n II) Desempleo(solo titular):desempleo injustificado con pago de hasta 3 mensualidades del crédito con tope de $10,000 pesos por mensualidad", A10n));
	    	pr.setAlignment(Element.ALIGN_JUSTIFIED);
	      return pr;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error ", "Error en tablaFallecimientoYdesempleo.");
		}
	}
  
  
  	

  /**
   * 
   * @param idProsOper
   * @return
   * @throws FinanMadridException
   */
  @SuppressWarnings("unchecked")
  public Table tablaBeneficiarios(Long idProsOper)throws FinanMadridException{
		try {
			int sfont = 8;
			Font a9n = FontFactory.getFont(FontFactory.HELVETICA, sfont, Font.BOLD, new Color(0x00, 0x00, 0x00));
			
			Font a9nB = FontFactory.getFont(FontFactory.HELVETICA, sfont, Font.BOLD, new Color(0xFF, 0xFF, 0xFF));
			Table table = new Table(3);
		    int H2widths[] = {50, 25 ,25};
		    Cell cell;
		    Phrase p;
		    table.setPadding(1);
		    table.setSpacing(0);
		    table.setBorder(0);
		    table.setWidths(H2widths);
		    table.setWidth(100);

		    List<Beneficiarios> listaBeneficiarios = new ArrayList<Beneficiarios>();
		    Beneficiarios beneficiarios = null;
			  List<Prospecto> prospecto = (List<Prospecto>) getSiafaManejador().findByProperties(Prospecto.class , "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio in (19) and statusActivo = 'S'  ", idProsOper);
			  for (Prospecto element : prospecto) {
				  beneficiarios = (Beneficiarios) getSiafaManejador().findUniqueByProperties(Beneficiarios.class, "idBeneficiario = ? ", element.getId().getIdAccesorio());
				  listaBeneficiarios.add(beneficiarios);
			  }
			  p = new Phrase(10, "Beneficiarios Designados", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			    cell.setColspan(1);
			    cell.setBorder(0);
			    table.addCell(cell);
			  p = new Phrase(10, "", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			    cell.setBorder(0);
			    cell.setColspan(1);
			    table.addCell(cell);

			  p = new Phrase(10, "", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			    cell.setBorder(0);
			    cell.setColspan(1);
			    table.addCell(cell);	
			    
			    
			    p = new Phrase(10, "Nombre (Apellido Paterno, Materno y Nombre (s))", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			    cell.setBackgroundColor(new Color(192, 192, 192));
			    cell.setColspan(1);
			    table.addCell(cell);

			    p = new Phrase(10, "Parentesco.", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			    cell.setBackgroundColor(new Color(192, 192, 192));
			    cell.setColspan(1);
			    table.addCell(cell);

			    p = new Phrase(10, "Porcentaje.", a9n);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
			    cell.setBackgroundColor(new Color(192, 192, 192));
			    cell.setColspan(1);
			    table.addCell(cell);			  
			  if(!listaBeneficiarios.isEmpty()){
				  for (Beneficiarios elemen : listaBeneficiarios) {
	
				    	p = new Phrase(10,elemen.getPaterno()+" "+elemen.getMaterno()+" "+elemen.getNombre(), a9n);
					    cell = new Cell(p);
					    cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
					    cell.setColspan(1);
					    table.addCell(cell);

					    p = new Phrase(10, elemen.getCatParentescos().getDescripcion(), a9n);
					    cell = new Cell(p);
					    cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
					    cell.setColspan(1);
					    table.addCell(cell);
					    
					    p = new Phrase(10,"" , a9n);
					    cell = new Cell(p);
					    cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
					    cell.setColspan(1);
					    table.addCell(cell);
				 }
			  }else{
				  for (int i =0; i<3; i++ ) {
				    	p = new Phrase(10,"", a9nB);
					    cell = new Cell(p);
					    cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
					    cell.setColspan(1);
					    table.addCell(cell);
 
					    p = new Phrase(10, "", a9nB);
					    cell = new Cell(p);
					    cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
					    cell.setColspan(1);
					    table.addCell(cell);
					    
					    p = new Phrase(10,"." , a9nB);
					    cell = new Cell(p);
					    cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
					    cell.setColspan(1);
					    table.addCell(cell);
				 }
			  }
				  
			    return table; 
		      
		} catch (Exception e) {
			throw new FinanMadridException(e, "error ", "Error en tablaBeneficiarios.");
		}
	}

  /**
   * 
   * @return
   * @throws FinanMadridException
   */
  public Paragraph tablaBebeficiarioIrrevocable()throws FinanMadridException{
	    try {
	    	Paragraph pr = new Paragraph(new Phrase("" +
	    		"El beneficiario irrevocable de esta póliza será el contratante hasta por el saldo insoluto del crédito que tenga el asegurado al momento del fallecimiento o invalidez total y permanente." +
	    		"\nautorizo que el contratante descuente los adeudos que se tengan en caso de ocurrir el siniestro, entregando el remanente (si existiera)a los beneficiarios designados" +
	    		"\nAdvertencia: En el caso de que se desee nombrar beneficiarios a menores de edad, no se debe señalar a un mayor de edad como representado de los menores para efecto de que, en su representación, cobre la indemnización." +
	    		"\nLo anterior porque las legislaciones civiles previenen la forma en que deben designarse tutores, albaceas, representantes de herederos u otros cargos similares y no consideran al contrato de seguro como el instrumento adecuado para tales designaciones." +
	    		"\nLa designación que se hiciera de un mayor de edad como representante de menores beneficiarios, durante la minoría de edad de ellos, legalmente puede implicar que se nombra beneficiario al mayor de edad, quien en todo caso solo tendría una obligación moral, pues la designación que se hace de beneficiarios en un contrato de seguro le concede el derecho incondicionado de disponer de la suma asegurada." +
	    		" ", A10n));
	    	pr.setAlignment(Element.ALIGN_JUSTIFIED);
	      return pr;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error ", "Error en tablaBebeficiarioIrrevocable.");
		}
	}
  







  /**
   * 
   * @return
   * @throws FinanMadridException
   */
  public Paragraph tablaChubbMexico()throws FinanMadridException{
	    try {
	    	Paragraph pr = new Paragraph(new Phrase("" +
	    		"Chubb de México, Compañía de Seguros, S.A. de C.V. (en lo sucesivo la Compañía) certifica que la persona consignada ha quedado asegurada de acuerdo con lo que se estipula en las condiciones generales y particulares de la póliza y este certificado." +
	    		"\nLa Compañía pagará a los beneficiarios designados o en su caso al propio Asegurado, la suma asegurada o la cantidad que resulte de aplicar la regla para determinarla, después de recibir las pruebas de la realización del evento." +
	    		"\nLa documentación contractual y la nota técnica que integran este producto, están registrados ante la Comisión Nacional de Seguros y Fianzas, de conformidad con lo dispuesto por los artículos 36,36-A, 36-B, y 36-D de la Ley General de Instituciones y Sociedades Mutualistas de Seguros, bajo el (los) registro (s) número CNSF-S0030-0342-2008 de fecha 07 de julio de 2008." +
	    		" ", A10n));
	    	pr.setAlignment(Element.ALIGN_JUSTIFIED);
	      return pr;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error ", "Error en tablaChubbMexico.");
		}
	}
  

  /**
   * 
   * @return
   * @throws FinanMadridException
   */
  public Paragraph tablaChubbDomicilio()throws FinanMadridException{
	    try {
	    	Paragraph pr = new Paragraph(new Phrase("\n" +
	    		"Chubb de México, Compañía de Seguros, S. A. de C. V." +
	    		"\nAv. Santa Fe N° 505 Piso 17, Col. Cruz Manca Santa Fe Del. Cuajimalpa, C. P. 05349 México, D. F." +
	    		" ", A10n));
	    	pr.setAlignment(Element.ALIGN_CENTER);
	      return pr;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error ", "Error en tablaChubbDomicilio.");
		}
	}
  
  /**
   * 
   * @return
   * @throws FinanMadridException
   */
  public Paragraph tablaChubbWWW()throws FinanMadridException{
	    try {
	    	Paragraph pr = new Paragraph(new Phrase("" +
	    		"www.chubb.com" +
	    		" ", A10n));
	    	pr.setAlignment(Element.ALIGN_RIGHT);
	      return pr;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error ", "Error en tablaChubbWWW.");
		}
	}
  
  


  /**
   * tabla de ventajas
   * @param req
   * @param oper
   * @return
   */
  public Table tablaVentajas(HttpServletRequest req, Long idProsOper)throws FinanMadridException {
    try {
          String nombreCompleto = "";    	
		  VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) getSiafaManejador().findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ? ", idProsOper);
		  nombreCompleto = vwClientesProspecto.getNombre()+" "+vwClientesProspecto.getPaterno()+" "+vwClientesProspecto.getMaterno(); 

      Table table = new Table(2);
      int H2widths[] = { 50, 50};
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
        jpg = Image.getInstance(DataHard.ADDSERV + "murguia2_firma.GIF");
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

      pr = new Paragraph(new Phrase("", A10n));
      
      pr.add("");
      pr.add(chs[0]);
      pr.add(new Phrase("\nRepresentante Autorizado\n" +
      					"Chubb de México, Compañía de Seguros, SA de CV.", A8n));
      pr.setAlignment(Element.ALIGN_CENTER);

      cell = new Cell(pr);
      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
      cell.setBorder(0);
      table.addCell(cell);
      
      
      
      pr = new Paragraph(new Phrase("", A9n));
      
      pr.add(new Phrase("", A9n));
     
      pr.add(""+nombreCompleto+"\n_________________________\n" + "Fecha y Firma del Asegurado\n");
      cell = new Cell(pr);
      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
      cell.setBorder(0);
      table.addCell(cell);


      return table;
	} catch (Exception e) {
		throw new FinanMadridException(e, "error ", "Error en tablaVentajas.");
	}

  }
  

  

}