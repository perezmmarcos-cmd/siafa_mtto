package finanmadrid.pdf.documentos;

import hildebrando.framework.logging.Logger;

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
import com.lowagie.text.DocumentException;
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
import finanmadrid.constantes.AperturaConstantes.TipoPersonaSolicitud;
import finanmadrid.dominio.activacion.ActivacionRecaService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.forms.autorizaciones.detalleSolicitud.BuroForm;
import finanmadrid.persistencia.filters.autorizaciones.domicilios.ConsultaDomiciliosSqlFilter;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.Cp;
import finanmadrid.persistencia.pojo.Domicilios;
import finanmadrid.persistencia.pojo.InfJuridica;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.SqlConsultaDomicilios;
import finanmadrid.persistencia.pojo.Telefonos;
import finanmadrid.persistencia.pojo.VwAvalesProspecto;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.pojo.VwProspectosDomicilio;
import finanmadrid.persistencia.servicios.FilterService;

public class BuroMoralPDF extends SiafaAction {
	private ActivacionRecaService activacionRecaManejador; 
	private FilterService filterService;
	private static final long serialVersionUID = 1L;  
	private static Font A9, A9n, A10, A12n;
	private int falla = 0;
	  
	public void creaFuentes(HttpServletRequest _req) {
	    try {
	        A9 = FontFactory.getFont(FontFactory.HELVETICA, 9, Font.NORMAL, new Color(0x00, 0x00, 0x00));
	        A9n = FontFactory.getFont(FontFactory.HELVETICA, 9, Font.BOLD, new Color(0x00, 0x00, 0x00));
	        A12n = FontFactory.getFont(FontFactory.HELVETICA, 10, Font.NORMAL, new Color(0x00, 0x00, 0x00));
	        A10 = FontFactory.getFont(FontFactory.HELVETICA, 10, Font.NORMAL, new Color(0x00, 0x00, 0x00));
	           } catch (Exception e) {
	    	Logger.log(Logger.ERROR, "error al inicializar fuentes" + e.toString());
	    }
	}

	public Cell cell;
	public Paragraph p1, p2;
	public Phrase pr;
	public Chunk ch;
	public String tipoCliente;
	public String tipoAval;

	public BuroMoralPDF() {
	}

	/**
	 * 
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws FinanMadridException
	 */
	public ActionForward init(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException {
		BuroForm buroPdfForm = (BuroForm) form;
		log.info("Usuario:"+((CatUsuarios) request.getSession().getAttribute("ctUsr")).getUsuario()+" - PDF Buro Moral  ...");		
		generaRelacion(request, response,buroPdfForm.getIdProsOper(),buroPdfForm.getTitularOaval(),buroPdfForm.getIsFisico());

		return null;
	}
	
	/**
	 * 
	 * @param _req
	 * @param res
	 * @param idProsOper
	 */
	@SuppressWarnings("unchecked")
	public void generaRelacion(HttpServletRequest _req, HttpServletResponse res, Long idProsOper, Long titularOvalBandera,Long isFisico) 
	{
	    creaFuentes(_req);
	    try {
	    	falla=0;
	      Document document = new Document();
	      ByteArrayOutputStream baos = new ByteArrayOutputStream();
	      PdfWriter.getInstance(document, baos);
	 
	      document.open();
	      
	      if(TipoPersonaSolicitud.TITULAR.getId().equals(titularOvalBandera)){
			  VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) getSiafaManejador().findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ?  ", idProsOper);
			  VwProspectosDomicilio vwProspectosDomicilio = (VwProspectosDomicilio) getSiafaManejador().findUniqueByProperties(VwProspectosDomicilio.class, "id.prospectoOperaciones.idProsOper = ?  ", idProsOper);
	    	  informacion(_req, document,idProsOper,vwClientesProspecto,vwProspectosDomicilio,null,null);  
	      }
	      
	      if(new Long(2).equals(isFisico)){
		      if(TipoPersonaSolicitud.AVAL.getId().equals(titularOvalBandera)){
		    	  List<VwAvalesProspecto> vwAvalesProspectoList = (List<VwAvalesProspecto>) getSiafaManejador().findByProperties(VwAvalesProspecto.class, "idProsOper = ?  ", idProsOper);
		    	  if(vwAvalesProspectoList != null){
			    	  List<Prospecto> ProspectoList = (List<Prospecto>) getSiafaManejador().findByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catAccesorios.tipoAccesorio = 1 and statusActivo = 'S' and id.catRoles.idRol = 2 ", idProsOper);
			    	  for (VwAvalesProspecto vwAvalesProspecto : vwAvalesProspectoList) {
			    		    for (Prospecto prospectoAval : ProspectoList) {
			    		    	if(new Long(2L).equals(vwAvalesProspecto.getTp())){
			    					  if(new Long(2L).equals(prospectoAval.getId().getCatPersonas().getTipoPersona())){
			    						  if(vwAvalesProspecto.getIdPersona().equals(prospectoAval.getId().getIdPersona()) ){
			    							  informacion(_req, document,idProsOper,null,null,vwAvalesProspecto,prospectoAval);
			    						  }
			    					  }
			    		    	}
			    		  }
			    	  }		    		  
		    	  }
		      }
	      }
	      if (document != null) {
	        document.close();
	      }

	      if (falla == 0) {
	        res.setContentType("application/pdf");
	        res.setContentLength(baos.size());
	        ServletOutputStream out = res.getOutputStream();
	        baos.writeTo(out);
	        out.flush();
	      } else {
	        res.sendRedirect("errorPage.jsp");
	      }
	    }
	    catch (IllegalStateException ie) {
	      Logger.log(Logger.ERROR, "En relrep1  : " + ie.toString());
	      //ie.printStackTrace();
	      try {
	        res.sendRedirect("errorPage.jsp");
	      } catch (Exception e) {
	        Logger.log(Logger.ERROR, "ERROR  al intentar redireccionar a la pagina de Error : " + e.toString());
	      }

	    }
	    catch (DocumentException de) {
	      Logger.log(Logger.ERROR, "Error  : " + de + de.getMessage());
	      //de.printStackTrace();
	      try {
	        res.sendRedirect("errorPage.jsp");
	      } catch (Exception e) {
	        Logger.log(Logger.ERROR, "ERROR  al intentar redireccionar a la pagina de Error : " + e.toString());
	      }

	    }
	    catch (Exception ex) {
	      Logger.log(Logger.ERROR, "Error EXC : " + ex + ex.getMessage());
	      //ex.printStackTrace();
	      try {
	        res.sendRedirect("errorPage.jsp");
	      } catch (Exception e) {
	        Logger.log(Logger.ERROR,"ERROR  al intentar redireccionar a la pagina de Error : " + e.toString());
	      }
	    }

	}

	/**
	 * 
	 * @param req
	 * @param document
	 * @param idProsOper
	 * @throws Exception
	 */
	  public void informacion(HttpServletRequest _req, Document document, Long idProsOper,
				VwClientesProspecto vwClientesProspecto, VwProspectosDomicilio vwProspectosDomicilio,
				VwAvalesProspecto vwAvalesProspecto, Prospecto prospecto) throws Exception {
	    document.newPage();
	    document.add(tablaEncabezado(_req)); 
	    document.add(tablaLeyenda());
	    //TITULAR(MORAL)
	    if(vwClientesProspecto != null && vwProspectosDomicilio != null){
		    document.add(tablaDatos(idProsOper,vwClientesProspecto,vwProspectosDomicilio,null,null));
	    //AVAL(MORAL)
	    }else if(vwAvalesProspecto != null && prospecto != null){
		    document.add(tablaDatos(idProsOper,null,null,vwAvalesProspecto,prospecto));
	    }
	    document.add(tablaLeyenda2(idProsOper));
	    if(vwClientesProspecto != null && vwProspectosDomicilio != null){
	    	document.add(tablaFirmas(idProsOper,null));
	    }else if(vwAvalesProspecto != null && prospecto != null){
	    	document.add(tablaFirmas(idProsOper,prospecto));
	    }
	    document.add(tablaRecuadro());
	    document.add(tablaRegistroContratos(idProsOper));
	}

	/**
	 * 
	 * @param _req
	 * @return
	 */
	  public Paragraph tablaEncabezado(HttpServletRequest req) {
		    try {

		      Paragraph para = new Paragraph();
		      para.add(new Phrase("" ,A9));
		      Phrase p = new Phrase(10, "", A9);
		     	
		      Table table = new Table(1);
		      int H2widths[] = {
		          100};
		      Image jpg;
		      Chunk ch;
		      //Cell cell;
		      table.setPadding(1);
		      table.setSpacing(0);
		      table.setBorder(0);
		      table.setWidths(H2widths);
		      table.setWidth(85);

		      p = new Phrase(10, "");
		      p.add(new Phrase(6, "\n\n",A9n));
		      para.add(p);

		      try {
		        jpg = Image.getInstance(DataHard.ADDSERV + "logo3.gif");
		        jpg.scalePercent(70);
		        ch = new Chunk(jpg, 0, -5);
		        p = new Phrase(10, "");
		        p.add(ch);
		      } catch (Exception e) {
		        Logger.log(Logger.ERROR,"Excepcion que esta ocurriendo por la imagen.");
		        p = new Phrase(10, "");
		      }
			 para.setAlignment(Element.ALIGN_LEFT);

		      para.add(p);

		      return para;
		    } catch (Exception e) {
		      Logger.log(Logger.ERROR,"Error en la creacion de Tabla Encabezado PDF" + e.toString());
		      falla++;
		      return null;
		    }
		  }

	/**
	 * 
	 * @return
	 */
	public Paragraph tablaLeyenda() {
	    try 
	    {
		      Paragraph para = new Paragraph();
		      para.add(new Phrase("\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\tAUTORIZACIÓN PARA SOLICITAR REPORTES DE CRÉDITO PERSONAS MORALES\n\n" ,A9));
//			  Paragraph pp = new Paragraph(new Phrase("", A9));

//		      Cell cell;
		      Phrase p = new Phrase(10, "", A9);

	    	
	    	para.add(new Phrase(10,"\nPor este medio autorizo expresamente a "+Mensajes.messages.getMessage("general.razon.social")+" " +
	    		", para que por conducto de sus funcionarios autorizados lleve a cabo investigaciones sobre " +
	    		"el comportamiento crediticio de la Empresa que represento en las Sociedades de Información Crediticia que estime " +
	    		"conveniente.", A9));

	    	para.add(new Phrase(10,"\n\nAsí mismo, declaro que conozco la naturaleza y alcance de la información que se " +
	    		"solicitará, del uso que "+Mensajes.messages.getMessage("general.razon.social")+" hará de tal información y de que ésta podrá realizar " +
	    		"consultar periódicas de su historial crediticio, consintiendo que esta autorización se encuentre vigente por un " +
	    		"periodo de 3 años contados a partir de la fecha de su expedición y en todo caso, durante el tiempo que mantenga " +
	    		"relación jurídica con mi representada. \n" +
	    		"\nBajo protesta de decir verdad manifiesto ser Representante Legal de la " +
	    		"Empresa mencionada en esta autorización.\n\n", A9));
	      para.setLeading(11f);
	      para.setAlignment(Paragraph.ALIGN_JUSTIFIED);
	      return para;
	    } catch (Exception e) {
	      Logger.log(Logger.ERROR,"Error en la creación de la tabla Titulo Leyenda" +e.toString());
	      falla++;
	      return null;
	    }
	}

	/**
	 * 
	 * @param idProsOper
	 * @return
	 */
	 @SuppressWarnings("unchecked")
	public Table tablaDatos(Long idProsOper,VwClientesProspecto vwClientesProspecto, VwProspectosDomicilio vwProspectosDomicilio,
				VwAvalesProspecto vwAvalesProspecto, Prospecto prospecto) 
	  {
	    try 
	    {
	      Table table = new Table(2);
	      int H2widths[] = {10, 10};
	      Cell cell;
	      Phrase p;
	      table.setPadding(1);
	      table.setSpacing(0);
	      table.setBorder(0);
	      table.setWidths(H2widths);
	      table.setWidth(70);

	      p = new Phrase(10, "Nombre de la Empresa:", A9n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);
	      
	      if(vwClientesProspecto!= null){
	    	  p = new Phrase(10, (vwClientesProspecto.getPaterno()==null?"":vwClientesProspecto.getPaterno()) + " " + (vwClientesProspecto.getMaterno()==null?"":vwClientesProspecto.getMaterno()) + " " + vwClientesProspecto.getNombre(), A10);
	 	  }else{
	 	 	  p = new Phrase(10, (vwAvalesProspecto.getPaterno()==null?"":vwAvalesProspecto.getPaterno()) + " " + (vwAvalesProspecto.getMaterno()==null?"":vwAvalesProspecto.getMaterno()) + " " + vwAvalesProspecto.getNombre(), A10);
	 	  }
	      
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);

	      
	      
	      p = new Phrase(10, "Nombre Representante Legal", A9n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);
	      
	      if(vwClientesProspecto!= null){
	    	  
		      Prospecto prospectoB = (Prospecto) getSiafaManejador().findUniqueByProperties(Prospecto.class, " id.catAccesorios.tipoAccesorio = 12 and statusActivo = 'S' and  id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 ", idProsOper);
			  InfJuridica infJuridica = (InfJuridica) getSiafaManejador().findUniqueByProperties(InfJuridica.class, "idInfJuridica = ?  ", prospectoB.getId().getIdAccesorio());

	    	  p = new Phrase(10, (infJuridica.getRepresentanteLegal()==null?"":infJuridica.getRepresentanteLegal()), A10);
	      }else{
		      Prospecto prospectoB = (Prospecto) getSiafaManejador().findUniqueByProperties(Prospecto.class, " id.catAccesorios.tipoAccesorio = 12 and statusActivo = 'S' and  id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 2 ", idProsOper);
			  InfJuridica infJuridica = (InfJuridica) getSiafaManejador().findUniqueByProperties(InfJuridica.class, "idInfJuridica = ?  ", prospectoB.getId().getIdAccesorio());
	    	  
	    	  p = new Phrase(10, (infJuridica.getRepresentanteLegal()==null?"":infJuridica.getRepresentanteLegal()), A10);
	 	  }
	      
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);
	      
	      
	      
	      
	    
	    
	      
	      
	      
	      
	      p = new Phrase(10, "R.F.C. de la Empresa:", A9n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);

	      if(vwClientesProspecto!= null){
		      p = new Phrase(10, vwClientesProspecto.getRfc(), A10);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      table.addCell(cell);
		  }else{
			    p = new Phrase(10, vwAvalesProspecto.getRfc(), A10);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			      table.addCell(cell);
		  }
	      
	      p = new Phrase(10, "Domicilio", A9n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);

	      p = new Phrase(10, "", A10);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);

	      p = new Phrase(10, "Calle y número:", A9n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);
	      Domicilios domicilios = null;
	      Cp cp = null; 
	      Long idDomicilio = 1L;
	      
	      if(vwClientesProspecto!= null){
	    	  domicilios = (Domicilios) getSiafaManejador().findUniqueByProperties(Domicilios.class, "idDomicilio = ? ", vwProspectosDomicilio.getId().getDomicilios().getIdDomicilio());
	    	  ConsultaDomiciliosSqlFilter filter = new ConsultaDomiciliosSqlFilter(idProsOper,1L,"S",vwClientesProspecto.getIdPersona(),2L);
			  List<SqlConsultaDomicilios> listaDomicilios = (List<SqlConsultaDomicilios>) filterService.findBySqlFilter(filter);
			  Long idCp = 0L;
		      for (SqlConsultaDomicilios element : listaDomicilios) {
		    	  idCp = element.getCp().getIdCp();
		    	  idDomicilio = element.getDomicilio().getIdDomicilio();
		      }
		      cp = (Cp) getSiafaManejador().findUniqueByProperties(Cp.class, "idCp = ? ", idCp);
		    
		      domicilios = (Domicilios) getSiafaManejador().findUniqueByProperties(Domicilios.class, "idDomicilio = ? ", idDomicilio);
		    		      
	      
	      }else{
	    	  ConsultaDomiciliosSqlFilter filter = new ConsultaDomiciliosSqlFilter(idProsOper,2L,"S",vwAvalesProspecto.getIdPersona(),2L);
			  List<SqlConsultaDomicilios> listaDomicilios = (List<SqlConsultaDomicilios>) filterService.findBySqlFilter(filter);
			  Long idCp = 0L;
		      for (SqlConsultaDomicilios element : listaDomicilios) {
		    	  idCp = element.getCp().getIdCp();
		    	  idDomicilio = element.getDomicilio().getIdDomicilio();
		      }
		       cp = (Cp) getSiafaManejador().findUniqueByProperties(Cp.class, "idCp = ? ", idCp);
		 	  
	    	  domicilios = (Domicilios) getSiafaManejador().findUniqueByProperties(Domicilios.class, "idDomicilio = ? ", idDomicilio);
	      }
	      
	      p = new Phrase(10, domicilios.getCalle() + " " + domicilios.getNumeroExt() + " "+ (domicilios.getNumeroInt()==null?"":domicilios.getNumeroInt()), A10);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);

	      p = new Phrase(10, "Colonia/Población:", A9n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);

 	      p = new Phrase(10, cp.getAsenta(), A10);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);

	      p = new Phrase(10, "Delegación/Municipio:", A9n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);

	      p = new Phrase(10, domicilios.getCatCiudades().getDescripcion(), A10);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);

	      p = new Phrase(10, "Estado:", A9n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);

	      p = new Phrase(10, domicilios.getCatEstados().getDescripcion(), A10);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);

	      p = new Phrase(10, "Codigo Postal:", A9n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);

	      p = new Phrase(10, domicilios.getCp(), A10);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);

	      p = new Phrase(10, "Teléfonos:", A9n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);
	      Telefonos telefonos  = null;  
	  	
	      
	      List<Prospecto> prospectoTel = null;
	      if(vwClientesProspecto!= null){
	  	    prospectoTel = (List<Prospecto>) getSiafaManejador().findByProperties(Prospecto.class, "statusActivo = 'S' and id.catAccesorios.tipoAccesorio = 2 and id.catRoles.idRol = 1 and id.prospectoOperaciones.idProsOper = ? ", idProsOper);
	      }else{
	  	    prospectoTel = (List<Prospecto>) getSiafaManejador().findByProperties(Prospecto.class, "statusActivo = 'S' and id.catAccesorios.tipoAccesorio = 2 and id.catRoles.idRol = 2 and id.prospectoOperaciones.idProsOper = ? ", idProsOper);
	      }
	      
	    //List<Prospecto> prospectoTel = (List<Prospecto>) getSiafaManejador().findUniqueByProperties(Prospecto.class, "statusActivo = 'S' and id.catAccesorios.tipoAccesorio = 2 and id.catRoles.idRol = 1 and id.prospectoOperaciones.idProsOper = ? ", idProsOper);
		if(!prospectoTel.isEmpty()){
		  	for (Prospecto element : prospectoTel) {
			  	telefonos = (Telefonos) getSiafaManejador().findUniqueByProperties(Telefonos.class, "idTelefono = ? ", element.getId().getIdAccesorio());
			  	break;
		  	}
		}
	      
	      String lada[] = {telefonos.getLada()};
	      String tele[] = {telefonos.getTelefono()};
	      String ext[] = {telefonos.getExtension()};
	      String tels = "";
	      for(int i=0; i<tele.length; i++)
	      {
	    	  if(ext[i] == null){
	    		  ext[i] = ""; 
	    	  }
	    	  tels += lada[i] + " " + tele[i] + " " + ext[i] + "\n";
	      }
	      p = new Phrase(10, tels, A10);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);


	      return table;
	    } catch (Exception e) {
	      Logger.log(Logger.ERROR, "Error en la creacion de Tabla Datos" + e.toString());
	      falla++;
	      return null;
	    }
	  }

	/**
	 * 
	 * @return
	 */
	public Paragraph tablaLeyenda2(Long idProsOper) {
	    try 
	    {
	    	
			  ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) 
			  getSiafaManejador().findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ?  ", idProsOper);

	    	Paragraph para = new Paragraph();
	    	para.add(new Phrase(10,"\nEstoy consciente y acepto que este documento quede bajo propiedad de "+Mensajes.messages.getMessage("general.razon.social")+" " +
	    		" y/o Sociedad de Información Crediticia consultada para efectos de control y cumplimiento del " +
	    		"artículo 28 de la Ley para Regular a Las Sociedades de Información Crediticia.", A9));
	    	para.add(new Phrase(9,"\n\n\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\tFecha de Autorización: "+Parser.lnDate(prospectoOperaciones.getFechaEntrada())+" ", A9n));
	    	para.setAlignment(Paragraph.ALIGN_JUSTIFIED);
		    para.setLeading(11f);

	    	return para;
	    }
	    catch (Exception e) {
	      Logger.log(Logger.ERROR,"Error en la creación de la tabla Titulo Leyenda2" + e.toString());
	      falla++;
	      return null;
	    }
	}
	
	/**
	 * 
	 * @param idProsOper
	 * @return
	 */
	public Table tablaFirmas(Long idProsOper,Prospecto prospecto) {
	    try {
	      Table table = new Table(1);
	      int H2widths[] = { 10 };
	      Cell cell;
	      Phrase p;
	      table.setPadding(1);
	      table.setSpacing(0);
	      table.setBorder(0);
	      table.setWidths(H2widths);
	      table.setWidth(100);

	      p = new Phrase(55, "________________________________", A9n);
	      cell = new Cell(p);
	      cell.setBorderWidth(0);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      table.addCell(cell);

	      if(prospecto!=null){
		      //Prospecto prospectoA = (Prospecto) getSiafaManejador().findUniqueByProperties(Prospecto.class, " id.catAccesorios.tipoAccesorio = 12 and statusActivo = 'S' and  id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 2 ", idProsOper);
			  //InfJuridica infJuridica = (InfJuridica) getSiafaManejador().findUniqueByProperties(InfJuridica.class, "idInfJuridica = ?  ", prospectoA.getId().getIdAccesorio());

	    	  p = new Phrase(8, "\n" + /*infJuridica.getRepresentanteLegal()*/ ""+ "\n Firma de la Persona que autoriza ser consultada " +
		      	"\n", A9n);
		      cell = new Cell(p);
		      cell.setBorderWidth(0);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      table.addCell(cell);
	      }else{
		      //Prospecto prospectoB = (Prospecto) getSiafaManejador().findUniqueByProperties(Prospecto.class, " id.catAccesorios.tipoAccesorio = 12 and statusActivo = 'S' and  id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 ", idProsOper);
			  //InfJuridica infJuridica = (InfJuridica) getSiafaManejador().findUniqueByProperties(InfJuridica.class, "idInfJuridica = ?  ", prospectoB.getId().getIdAccesorio());

			  p = new Phrase(8, "\n" + /*infJuridica.getRepresentanteLegal()*/"" + "\n Firma de la Persona que autoriza ser consultada " +
		      	"\n", A9n);
		      cell = new Cell(p);
		      cell.setBorderWidth(0);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      table.addCell(cell);	    	  
	      }
	      


	      return table;
	    } catch (Exception e) {
	      Logger.log(Logger.ERROR,"Error en la creacion de Tabla FIRMAS" + e.toString());
	      falla++;
	      return null;
	    }
	}
	
	/**
	 * 
	 * @return
	 */
	public Paragraph tablaRecuadro() {
	    try 
	    {
	  	  Paragraph pp = new Paragraph(new Phrase("", A9));
		  Phrase pr = new Phrase(10, "", A9);

		  pr = new Phrase(8, "\n USO EXCLUSIVO PARA EL USUARIO QUE SOLICITA LA CONSULTA \n LLENADO OBLIGADO \n ", A9);
		  pp.add(pr);

	      pr = new Phrase(8, "\n Fecha de Consulta: ________________ ", A9);
	      pp.add(pr);

	      pr = new Phrase(8, "Folio de Consulta: ________________ \n", A9);
	      pp.add(pr);

	      pr = new Phrase(8, "\n El formato debe ser impreso en hoja membretada de la empresa que efectúa la consulta.", A9);
	      pp.add(pr);
		  pp.setAlignment(Element.ALIGN_CENTER);

	      return pp;
	      
	      
	    } catch (Exception e) {
	      Logger.log(Logger.ERROR,"Error en la creacion de Tabla Recuadro" + e.toString());
	      falla++;
	      return null;
	    }
	}
	
	/**
	 * 
	 * @param idProsOper
	 * @return
	 */
	private Paragraph tablaRegistroContratos(Long idProsOper) {
		try 
		{
	   	  Paragraph pp = new Paragraph(new Phrase("", A9));
		  Phrase pr = new Phrase(10, "", A9);
			
			pr = new Phrase(10, "");
			pr.add(new Phrase(6, "", A9));
			pr.add(new Phrase(6, "RECA: "+activacionRecaManejador.obtenerRECA(idProsOper)+" ", A9));
		    cell = new Cell();
		    cell.add(pp);
		    cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		    pp.add(pr);

			return pp;
		} catch (Exception e) {
			e.printStackTrace();
			//Logger.log(Logger.ERROR, ContratoPDF.class.getName() + " Error:tablaRegistroContratos " + e.toString());
	   		return null;
			
		}
	}

	public void setActivacionRecaManejador(
			ActivacionRecaService activacionRecaManejador) {
		this.activacionRecaManejador = activacionRecaManejador;
	}
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
	
}
