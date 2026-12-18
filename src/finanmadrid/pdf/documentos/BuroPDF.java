package finanmadrid.pdf.documentos;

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
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.activacion.ActivacionRecaService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.forms.autorizaciones.detalleSolicitud.BuroForm;
import finanmadrid.persistencia.filters.autorizaciones.domicilios.ConsultaDomiciliosSqlFilter;
import finanmadrid.persistencia.pojo.BurosAutenticados;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.Cp;
import finanmadrid.persistencia.pojo.Domicilios;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.SqlConsultaDomicilios;
import finanmadrid.persistencia.pojo.Telefonos;
import finanmadrid.persistencia.pojo.VwAvalesProspecto;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.pojo.VwConsultaAvales;
import finanmadrid.persistencia.pojo.VwProspectosDomicilio;
import finanmadrid.persistencia.pojo.VwProspectosTelefono;
import finanmadrid.persistencia.servicios.FilterService;
import hildebrando.framework.logging.Logger;

public class BuroPDF extends SiafaAction {
	  private ActivacionRecaService activacionRecaManejador; 
	  private FilterService filterService;
	  
	  public Font A9, A9n, A10;
	  public int falla = 0;
	
	  public void creaFuentes(HttpServletRequest _req) {
		    try {
		      A9 = FontFactory.getFont(FontFactory.HELVETICA, 9, Font.NORMAL, new Color(0x00, 0x00, 0x00));
		      A9n = FontFactory.getFont(FontFactory.HELVETICA, 9, Font.BOLD, new Color(0x00, 0x00, 0x00));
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
	  
	/**
	 * 	  
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws FinanMadridException
	 */
	@SuppressWarnings("unchecked")
	public ActionForward init(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException {
		BuroForm buroPdfForm = (BuroForm) form;
		log.info("Usuario:"+((CatUsuarios) request.getSession().getAttribute("ctUsr")).getUsuario()+" - PDF Buro Fisico  ...");		
		
		if(buroPdfForm.getIdPersona() == null) {
			
			if(SiafaConstantes.UNO_LONG.equals(buroPdfForm.getTitularOaval())) {
				VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) siafaManejador.findUniqueByProperties(VwClientesProspecto.class, "prospectoOperaciones.idProsOper = ? ", buroPdfForm.getIdProsOper());
				buroPdfForm.setIdPersona(vwClientesProspecto.getIdPersona());
				
			}else if(SiafaConstantes.DOS_LONG.equals(buroPdfForm.getTitularOaval())) {
				List<VwConsultaAvales> vwAvalesProspectoList = (List<VwConsultaAvales>) siafaManejador.findByProperties(VwConsultaAvales.class 
						, "id.idProsOper = ? and id.statusActivo = 'S' order by id.idPersona asc  ",buroPdfForm.getIdProsOper());
				if(!vwAvalesProspectoList.isEmpty()){
					for (VwConsultaAvales element : vwAvalesProspectoList) {
						buroPdfForm.setIdPersona(element.getId().getIdPersona());
					}
				}
			}
		}
		
		if(buroPdfForm.getIdAutenticacion() == null) {
			  List<Prospecto> prospecto = (List<Prospecto>) getSiafaManejador().findByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = "+buroPdfForm.getTitularOaval()+" and id.catAccesorios.tipoAccesorio in (11) and statusActivo = 'S' ", buroPdfForm.getIdProsOper());
			  if(!prospecto.isEmpty()) {
				  for (Prospecto element : prospecto) {
					if(element != null) {
						BurosAutenticados burosAutenticados = (BurosAutenticados) siafaManejador.findUniqueByProperties(BurosAutenticados.class, "idAutenticacion = ? ", element.getId().getIdAccesorio());
						buroPdfForm.setIdAutenticacion(burosAutenticados.getIdAutenticacion());
					}
					  
				}
			  }
			
		}
		
//		CatParametros catParametros = (CatParametros) getSiafaManejador().findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.PERFILES_AUTORIZACIONES_HOJA_BURO);
//		final String[] perfilesHojaBuro = catParametros.getValor().split(",");
//		
//		List<RelUsuarioPerfiles> relUsuarioPerfiles = (List<RelUsuarioPerfiles>) getSiafaManejador().findByProperties(RelUsuarioPerfiles.class,"id.catUsuarios.idUsuario = ? ",((CatUsuarios) request.getSession().getAttribute("ctUsr")).getIdUsuario());
//		for (RelUsuarioPerfiles element : relUsuarioPerfiles) {
//			for (int i = 0; i < perfilesHojaBuro.length; i++) {
//				// si es verdadero puede ver el,boton de hoja B.C
//				if(perfilesHojaBuro[i].equals(element.getId().getCatPerfiles().getCvePerfil().toString())){
//					generaRelacion(request, response,buroPdfForm.getIdProsOper(),buroPdfForm.getTitularOaval(),buroPdfForm.getIsFisico());
//				}
//			}
//		}
		generaRelacion(request, response,buroPdfForm.getIdProsOper(),buroPdfForm.getTitularOaval(),buroPdfForm.getIsFisico(),buroPdfForm.getIdPersona(), buroPdfForm.getIdAutenticacion());

		return null;
	}
	 /**
	  * 
	  * @param req
	  * @param res
	  * @param idProsOper
	  */
	 @SuppressWarnings("unchecked")
	public void generaRelacion(HttpServletRequest req, HttpServletResponse res, Long idProsOper, Long titularOvalBandera,Long isFisico,Long idPersona, Long idAutenticacion) {
		    creaFuentes(req);
		    try {
		    	falla=0;
		      Document document = new Document();
		      ByteArrayOutputStream baos = new ByteArrayOutputStream();
		      PdfWriter.getInstance(document, baos);
		      document.open();
		      String fechaAutenticada = "";
		      String numeroControlBC =  "";
		      if(TipoPersonaSolicitud.TITULAR.getId().equals(titularOvalBandera)){
				  VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) getSiafaManejador().findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ?  ", idProsOper);
				  VwProspectosDomicilio vwProspectosDomicilio = (VwProspectosDomicilio) getSiafaManejador().findUniqueByProperties(VwProspectosDomicilio.class, "id.prospectoOperaciones.idProsOper = ?  ", idProsOper);
		    	  
		    	  List<Prospecto> prospectoList = (List<Prospecto>) getSiafaManejador().findByProperties(Prospecto.class, "id.idPersona = ? and id.catAccesorios.tipoAccesorio = 11 and id.catRoles.idRol = 1 and id.idAccesorio=? order by id.idAccesorio desc ", idPersona,idAutenticacion);
		    	  Prospecto prospecto = prospectoList.get(0); 
		    	  if(prospecto!=null) {
			    	  BurosAutenticados burosAutenticados = (BurosAutenticados) getSiafaManejador().findUniqueByProperties(BurosAutenticados.class, "idAutenticacion = ? ", prospecto.getId().getIdAccesorio());
			  			if(burosAutenticados!= null){
			    			if(burosAutenticados.getFechaAutenticacion() != null) {
			    				fechaAutenticada = Parser.shDate(burosAutenticados.getFechaAutenticacion());
			    				numeroControlBC =  burosAutenticados.getNumControlBc().toString();
			    			}	
						}
		    	  }
				  
				  informacion(req, document,idProsOper,vwClientesProspecto,vwProspectosDomicilio,null,null,fechaAutenticada,numeroControlBC);  
		      }
		      if(new Long(1).equals(isFisico)){
			      if(TipoPersonaSolicitud.AVAL.getId().equals(titularOvalBandera)){
/*BUSCA AVALES */  	  List<VwAvalesProspecto> vwAvalesProspectoList = (List<VwAvalesProspecto>) getSiafaManejador().findByProperties(VwAvalesProspecto.class, "idProsOper = ? and idPersona=? ", idProsOper,idPersona);
			    	  if(vwAvalesProspectoList != null){
/*BUSCA DOMICILIO*/    	  List<Prospecto> ProspectoList = (List<Prospecto>) getSiafaManejador().findByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catAccesorios.tipoAccesorio = 1 and statusActivo = 'S' and id.catRoles.idRol = 2 and id.idPersona=?", idProsOper,idPersona);
				    	  for (VwAvalesProspecto vwAvalesProspecto : vwAvalesProspectoList) {
				    			  for (Prospecto prospectoAval : ProspectoList) {
				    				  if(new Long(1L).equals(vwAvalesProspecto.getTp())){
				    					  if(new Long(1L).equals(prospectoAval.getId().getCatPersonas().getTipoPersona())){
				    						  if(vwAvalesProspecto.getIdPersona().equals(prospectoAval.getId().getIdPersona()) ){
/*BUSCA BURO*/	    					    	  List<Prospecto> prospectoList = (List<Prospecto>) getSiafaManejador().findByProperties(Prospecto.class, " id.catAccesorios.tipoAccesorio = 11 and statusActivo = 'S' and id.catRoles.idRol = 2 and id.idPersona = ? and id.idAccesorio=? order by id.idAccesorio desc ",  prospectoAval.getId().getIdPersona(),idAutenticacion);
				    					    	  Prospecto prospecto = prospectoList.get(0);
				    					    	  if(prospecto!=null){
					    					    	  BurosAutenticados buroAval = (BurosAutenticados) getSiafaManejador().findUniqueByProperties(BurosAutenticados.class, "idAutenticacion = ? ", prospecto.getId().getIdAccesorio());
					    					    	  if(buroAval!= null){
					    					    			if(buroAval.getFechaAutenticacion() != null){
					    					    				fechaAutenticada = Parser.shDate(buroAval.getFechaAutenticacion()) ;
					    					    				numeroControlBC =  buroAval.getNumControlBc().toString();
					    					    	  		}	
					    							  }				    					    		  
				    					    	  }
				    							  informacion(req, document,idProsOper,null,null,vwAvalesProspecto,prospectoAval,fechaAutenticada,numeroControlBC);  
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
		    } catch (IllegalStateException ie) {
		      Logger.log(Logger.ERROR, "En relrep1  : " + ie.toString());
		      //ie.printStackTrace();
		      try {
		        res.sendRedirect("errorPage.jsp");
		      } catch (Exception e) {
		        Logger.log(Logger.ERROR, "ERROR  al intentar redireccionar a la pagina de Error : " + e.toString());
		      }
		    } catch (DocumentException de) {
		      Logger.log(Logger.ERROR, "Error  : " + de + de.getMessage());
		      //de.printStackTrace();
		      try {
		        res.sendRedirect("errorPage.jsp");
		      } catch (Exception e) {
		        Logger.log(Logger.ERROR, "ERROR  al intentar redireccionar a la pagina de Error : " + e.toString());
		      }

		    } catch (Exception ex) {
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
	  * @param _req
	  * @param document
	  * @param idProsOper
	  * @throws Exception
	  */
	  public void informacion(HttpServletRequest _req, Document document, Long idProsOper,
			  						VwClientesProspecto vwClientesProspecto, VwProspectosDomicilio vwProspectosDomicilio,
			  						VwAvalesProspecto vwAvalesProspecto, Prospecto prospecto,String fechaAutenticada, String numeroControlBC) throws Exception {
	    document.newPage();
	    document.add(tablaEncabezado(_req));
	    document.add(tablaLeyenda());
	    if(vwClientesProspecto != null && vwProspectosDomicilio != null){
		    document.add(tablaDatos(idProsOper,vwClientesProspecto,vwProspectosDomicilio,null,null));
	    }else if(vwAvalesProspecto != null && prospecto != null){
		    document.add(tablaDatos(idProsOper,null,null,vwAvalesProspecto,prospecto));
	    }
		document.add(tablaLeyenda2(fechaAutenticada));
	    document.add(tablaFirmas());
	    document.add(tablaRecuadro(fechaAutenticada,numeroControlBC));
	    //document.add(tablaRegistroContratos(idProsOper));
	  }
	  
	  /**
	   * 
	   * @param req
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
		      Cell cell;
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
	  

	//TABLA LEYENDA
	  public Paragraph tablaLeyenda() {
	    try {
	      //Table table = new Table(1);
	      Paragraph para = new Paragraph();
	      para.add(new Phrase("\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\tAUTORIZACIÓN PARA SOLICITAR REPORTES DE CRÉDITO PERSONAS FÍSICAS" ,A9));
//		  Paragraph pp = new Paragraph(new Phrase("", A9));

//	      Cell cell;
	      Phrase p = new Phrase(10, "", A9);
//	      para.setPadding(1);
//	      para.setSpacing(0);
//	      para.setBorder(0);
//	      para.setWidths(H2widths);
//	      para.setWidth(100);

	      p = new Phrase(10,"\n\nPor este medio autorizo expresamente a  ", A9);
	      p.add(new Phrase(10,"FINANMADRID MÉXICO S.A. de C.V. S.O.F.O.M., E.R., ", A9n));
	      p.add(new Phrase(10,"para que por conducto de sus funcionarios facultados lleve a cabo investigaciones sobre mi comportamiento Crediticio en la Sociedades de Información Crediticia que estime conveniente.\n\n", A9));
	      //cell = new Cell(p);
	      //cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
	      para.add(p);

	      p = new Phrase(10,"\n\nAsí mismo, declaro que conozco la naturaleza y alcance de la información que se solicitará, del uso " +
	      	"que ", A9);
	      p.add(new Phrase(10,""+Mensajes.messages.getMessage("general.razon.social")+" ", A9n));
	      p.add(new Phrase(10,"hará de tal información y de que esta podrá realizar consultas periódicas de mi historial crediticio, " +
	      	"consintiendo que esta autorizacion se encuentre vigente por un periodo de 3 años contados a partir de la fecha de su " +
	      	"expedición y en todo caso durante el tiempo que mantengamos la relación jurídica \n", A9));
	      //cell = new Cell(p);
	      //cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
	      para.add(p);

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
	      int H2widths[] = {
	          10, 10};
	      Cell cell;
	      Phrase p;
	      table.setPadding(1);
	      table.setSpacing(0);
	      table.setBorder(0);
	      table.setWidths(H2widths);
	      table.setWidth(70);

	      p = new Phrase(10, "Nombre Persona que Autoriza:", A9n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);

	      if(vwClientesProspecto != null && vwProspectosDomicilio != null){
		      p = new Phrase(10, vwClientesProspecto.getNombre() + " " + vwClientesProspecto.getPaterno() + " " + vwClientesProspecto.getMaterno(), A10);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      table.addCell(cell);
	      } else if(vwAvalesProspecto != null && prospecto != null){
		      p = new Phrase(10, vwAvalesProspecto.getNombre() + " " + vwAvalesProspecto.getPaterno() + " " + vwAvalesProspecto.getMaterno(), A10);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      table.addCell(cell);
	      }

	      p = new Phrase(10, "R.F.C. Persona que autoriza:", A9n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);

	      if(vwClientesProspecto != null && vwProspectosDomicilio != null){
		      p = new Phrase(10, vwClientesProspecto.getRfc(), A10);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      table.addCell(cell);
	      }else if(vwAvalesProspecto != null && prospecto != null){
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

	      if(vwClientesProspecto != null && vwProspectosDomicilio != null){
		      p = new Phrase(10, vwProspectosDomicilio.getId().getDomicilios().getCalle() + " " + ((vwProspectosDomicilio.getId().getDomicilios().getNumeroExt()==null)?"":vwProspectosDomicilio.getId().getDomicilios().getNumeroExt()) + " "+ ((vwProspectosDomicilio.getId().getDomicilios().getNumeroInt()==null)?"":vwProspectosDomicilio.getId().getDomicilios().getNumeroInt()), A10);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      table.addCell(cell);
	      }else if(vwAvalesProspecto != null && prospecto != null){
			  Domicilios domicilios = (Domicilios) getSiafaManejador().findUniqueByProperties(Domicilios.class, "idDomicilio = ?  ", prospecto.getId().getIdAccesorio());
		      p = new Phrase(10, domicilios.getCalle() + " " + ((domicilios.getNumeroExt()==null)?"":domicilios.getNumeroExt()) + " "+ ((domicilios.getNumeroInt()==null)?"":domicilios.getNumeroInt()), A10);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      table.addCell(cell);
	      }
	      
	      p = new Phrase(10, "Colonia/Población:", A9n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);
	      
	      if(vwClientesProspecto != null && vwProspectosDomicilio != null){
		      ConsultaDomiciliosSqlFilter filter = new ConsultaDomiciliosSqlFilter(idProsOper,1L,"S",vwClientesProspecto.getIdPersona(),1L);
			  List<SqlConsultaDomicilios> listaDomicilios = (List<SqlConsultaDomicilios>) filterService.findBySqlFilter(filter);
			  Long idCp = 0L;
		      for (SqlConsultaDomicilios element : listaDomicilios) {
		    	  idCp = element.getCp().getIdCp();
			  }
		      Cp cp = (Cp) getSiafaManejador().findUniqueByProperties(Cp.class, "idCp = ? ", idCp);
		      
		      
		      p = new Phrase(10, cp.getAsenta(), A10);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      table.addCell(cell);
	      }else if(vwAvalesProspecto != null && prospecto != null){
		      ConsultaDomiciliosSqlFilter filter = new ConsultaDomiciliosSqlFilter(idProsOper,2L,"S",vwAvalesProspecto.getIdPersona(),1L);
			  List<SqlConsultaDomicilios> listaDomicilios = (List<SqlConsultaDomicilios>) filterService.findBySqlFilter(filter);
			  Long idCp = 0L;
		      for (SqlConsultaDomicilios element : listaDomicilios) {
		    	  idCp = element.getCp().getIdCp();
			  }
		      Cp cp = (Cp) getSiafaManejador().findUniqueByProperties(Cp.class, "idCp = ? ", idCp);
		      p = new Phrase(10, cp.getAsenta(), A10);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      table.addCell(cell);
	      }
	      
	      p = new Phrase(10, "Delegación/Municipio:", A9n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);
	      
	      if(vwClientesProspecto != null && vwProspectosDomicilio != null){
		      p = new Phrase(10, vwProspectosDomicilio.getId().getDomicilios().getCatCiudades().getDescripcion(), A10);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      table.addCell(cell);
	      }else if(vwAvalesProspecto != null && prospecto != null){
			  Domicilios domicilios = (Domicilios) getSiafaManejador().findUniqueByProperties(Domicilios.class, "idDomicilio = ?  ", prospecto.getId().getIdAccesorio());
		      p = new Phrase(10, domicilios.getCatCiudades().getDescripcion(), A10);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      table.addCell(cell);
	      }
	  
	      p = new Phrase(10, "Estado:", A9n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);
	      
	      if(vwClientesProspecto != null && vwProspectosDomicilio != null){
		      p = new Phrase(10, vwProspectosDomicilio.getId().getDomicilios().getCatEstados().getDescripcion(), A10);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      table.addCell(cell);
	      }else if(vwAvalesProspecto != null && prospecto != null){
			  Domicilios domicilios = (Domicilios) getSiafaManejador().findUniqueByProperties(Domicilios.class, "idDomicilio = ?  ", prospecto.getId().getIdAccesorio());
		      p = new Phrase(10, domicilios.getCatEstados().getDescripcion(), A10);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      table.addCell(cell);
	      }
	      
	      p = new Phrase(10, "Codigo Postal:", A9n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);
	      
	      if(vwClientesProspecto != null && vwProspectosDomicilio != null){
		      p = new Phrase(10, vwProspectosDomicilio.getId().getDomicilios().getCp(), A10);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      table.addCell(cell);
	      }else if(vwAvalesProspecto != null && prospecto != null){
			  Domicilios domicilios = (Domicilios) getSiafaManejador().findUniqueByProperties(Domicilios.class, "idDomicilio = ?  ", prospecto.getId().getIdAccesorio());
		      p = new Phrase(10, domicilios.getCp(), A10);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      table.addCell(cell);
	      }
	      
	      p = new Phrase(10, "Teléfonos:", A9n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);
	     
	      String tels = "";
	      if(vwClientesProspecto != null && vwProspectosDomicilio != null){
		      List<VwProspectosTelefono> vwProspectosTelefonoList = (List<VwProspectosTelefono>) getSiafaManejador().findByProperties(VwProspectosTelefono.class, "id.prospectoOperaciones.idProsOper = ?  ", idProsOper);
		      for (VwProspectosTelefono element : vwProspectosTelefonoList) {
		    	  tels += element.getId().getTelefonos().getLada() + " " + element.getId().getTelefonos().getTelefono() + " " + ((element.getId().getTelefonos().getExtension()==null)?"":element.getId().getTelefonos().getExtension()) + "\n";
		      }
		      p = new Phrase(10, tels, A10);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      table.addCell(cell);
	      }else if(vwAvalesProspecto != null && prospecto != null){
	    	  List<Prospecto>  prospectoTelefonoAval = (List<Prospecto>) getSiafaManejador().findByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 2 and id.catAccesorios.tipoAccesorio = 2 and statusActivo = 'S' ", idProsOper);
			  for (Prospecto element : prospectoTelefonoAval) {
		    	  Telefonos telefonos = (Telefonos) getSiafaManejador().findUniqueByProperties(Telefonos.class, "idTelefono = ?  ", element.getId().getIdAccesorio());
		    	  tels += telefonos.getLada() + " " + telefonos.getTelefono() + " " + ((telefonos.getExtension()==null)?"":telefonos.getExtension()) + "\n";
			  }
		      p = new Phrase(10, tels, A10);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      table.addCell(cell);
	      }
	      
//	      p = new Phrase(10, "", A9n);
//	      cell = new Cell(p);
//	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
//	      table.addCell(cell);
//
//	      p = new Phrase(10, "", A10);
//	      cell = new Cell(p);
//	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
//	      table.addCell(cell);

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
	  public Paragraph tablaLeyenda2(String fecha) {
		    try {
			  Paragraph para = new Paragraph();
		      //int H2widths[] = {100};
			  Phrase pr = new Phrase(10, "", A9);
			  Phrase pr2 = new Phrase(10, "", A9);

		      //Cell cell;
		      //Phrase p;


		      pr = new Phrase(10,"Estoy consciente y acepto que este documento quede  bajo propiedad de ", A9);
		      pr.add(new Phrase(10,""+Mensajes.messages.getMessage("general.razon.social")+"", A9n));
		      pr.add(new Phrase(10," y/o Sociedad de Información Crediticia consultada para efectos de control y cumplimiento del artículo " +
		      	"28 de la Ley para Regular a las Sociedades de Informacion Crediticia", A9));
		      para.setAlignment(Element.ALIGN_LEFT);
		      
		      pr.add(new Phrase(10,"\n\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\tFecha de Autorización:  " + fecha +"\n\n\n", A9n));
		      
		      //cell = new Cell(p);
		      //cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
		      para.add(pr);
			  //para.setAlignment(Element.ALIGN_CENTER);

		      //cell = new Cell(p);
		      //cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      //pr.add(pr2);

		      return para;
		    } catch (Exception e) {
		      Logger.log(Logger.ERROR,"Error en la creación de la tabla Titulo Leyenda2" + e.toString());
		      falla++;
		      return null;
		    }
		  }
	  
	  /**
	   * 
	   * @return
	   */

	  public Paragraph tablaFirmas() { 
	    try {
	  	  Paragraph pp = new Paragraph(new Phrase("", A9));
		  Phrase pr = new Phrase(10, "", A9);
	   
	      pr = new Phrase(55, "\n\n________________________________\n\n", A9n);
	      pp.add(pr);
	      
	      pr = new Phrase(8, "Firma de la Persona que autoriza ser consultada\n", A9n);
	      pp.add(pr);
		  pp.setAlignment(Element.ALIGN_CENTER);

	      return pp;
	    } catch (Exception E) {
	      Logger.log(Logger.ERROR,"Error en la creacion de Tabla FIRMAS" + E.toString());
	      falla++;
	      return null;
	    }
	  }
	  
	  /**
	   * 
	   * @return
	   */
	  public Paragraph tablaRecuadro(String fecha, String numero) {
		    try {
		   	  Paragraph pp = new Paragraph(new Phrase("", A9));
			  Phrase pr = new Phrase(10, "", A9);


			  pr = new Phrase(8, "\n USO EXCLUSIVO PARA EL USUARIO QUE SOLICITA LA CONSULTA \n LLENADO OBLIGADO \n ", A9);
			  pp.add(pr);

		      pr = new Phrase(8, "\n Fecha de Consulta: "+fecha+" ", A9);
		      pp.add(pr);

		      pr = new Phrase(8, "Folio de Consulta: "+numero+" \n", A9);
		      pp.add(pr);

		      pr = new Phrase(8, "\n El formato debe ser impreso en hoja membretada de la empresa que efectúa la \n consulta.", A9);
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
		  Paragraph para = new Paragraph();
	      Phrase pr = new Phrase(10, "", A9);
			
		 pr = new Phrase(10, "");
		 pr.add(new Phrase(6, "", A9));
		 pr.add(new Phrase(6, "RECA: "+activacionRecaManejador.obtenerRECA(idProsOper)+" ", A9));
		 para.add(pr);

			return para;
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