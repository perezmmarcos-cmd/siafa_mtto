package finanmadrid.pdf.generico;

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
import com.lowagie.text.Document;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Phrase;
import com.lowagie.text.Table;
import com.lowagie.text.pdf.PdfWriter;

import finanmadrid.beans.apertura.solicitud.AvalBean;
import finanmadrid.beans.apertura.solicitud.SolicitudOperacionBean;
import finanmadrid.beans.apertura.solicitud.moral.RefComercialBean;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes;
import finanmadrid.constantes.AperturaConstantes.TipoPersonaSolicitud;
import finanmadrid.dominio.activacion.ActivacionRecaService;
import finanmadrid.dominio.apertura.solicitud.SolicitudManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.forms.apertura.AperturaBaseForm;
import finanmadrid.persistencia.ext.pojo.RefBancariasExt;
import finanmadrid.persistencia.filters.apertura.ConsultaTotalAperturaSqlFilter;
import finanmadrid.persistencia.pojo.ConsultaTotalApertura;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;

public class SolicitudMoralGenericoPDF extends SolicitudOperacionGenericoPDF 
{
	ActivacionRecaService activacionRecaManejador; 
	private SolicitudOperacionBean soBean = null;
	protected Font A8  = FontFactory.getFont(FontFactory.HELVETICA, 12, Font.NORMAL, new Color(0x00, 0x00, 0x00));

	public ActionForward init(ActionMapping mapping, ActionForm form, HttpServletRequest req, HttpServletResponse res)throws FinanMadridException{
    	falla=0;
    	creaFuentes(req);
    	try {
    		AperturaBaseForm forma = (AperturaBaseForm) form;
    		Document document = new Document();
    		ByteArrayOutputStream baos = new ByteArrayOutputStream();
    		PdfWriter.getInstance(document, baos);
    		document.open();
    		SolicitudOperacionBean vo = new SolicitudOperacionBean();
    		vo.setIdProsOper(new Long(forma.getIdProsOper()));
    		SolicitudManejador solicitud = new SolicitudManejador();
    		soBean = (SolicitudOperacionBean) solicitud.generaInformacionAperturaPDF(vo);
    		
    	    VwProsVehiculoCotizacion vwProsVehiculoCotizacion =(VwProsVehiculoCotizacion)getSiafaManejador().findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", vo.getIdProsOper());
	  	      	if(vwProsVehiculoCotizacion.getCotizaciones()!=null){
	  	      		informacionMoral(req, document,new Long(forma.getIdProsOper()));
	  	      	}else{
	  	      		obtenerSolicitudInvalda(req, document);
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
			return null;

		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en init.");
		}

    }

     public void informacionMoral(HttpServletRequest req, Document document, Long idProsOper) throws FinanMadridException{
    	 try {
    		 
    	      	  document.newPage();
    	      	  document.add(tablaEncabezadoMorales());
	    	      if(soBean.getOperBean().getProsOper().getProsOper().getDatosPerNiveles() != null)
	    	    	  document.add(tablaDatPrescriptor(soBean.getOperBean()));
	    	      	  document.add(tablaDatosPersonalesMorales(null,soBean.getSolMorBean().getTitular(),idProsOper));
	    	      if(soBean.getSolMorBean().getTitular().getInfJuridica() != null){
	    	    	  document.add(tablaDatosConstitucion(soBean.getSolMorBean().getTitular().getInfJuridica()));
	    	      }
	    	      if(soBean.getSolMorBean().getTitular().getInfJuridica() != null){
	    	    	  document.add(tablaDatosRepresentanteLegal(soBean.getSolMorBean().getTitular().getInfJuridica()));
	    	      }
	    	      if(soBean.getSolMorBean().getTitular().getInfEcon() != null){
	    	          document.add(tablaInformacionEconomicaMoral(soBean.getSolMorBean().getTitular()));    	  
	    	      }

	    	        String capitalSocial = "";  
		   	        if(soBean.getSolMorBean().getTitular().getInfEcon().getCapitalSocial() != null){
		 	        	capitalSocial = soBean.getSolMorBean().getTitular().getInfEcon().getCapitalSocial();
		 	        }
		    	      document.add(tablaDatosAccionistas(idProsOper,capitalSocial));
	    	      for(int i=0; i< soBean.getSolMorBean().getTitular().getRefBank().size(); i++){	
	    	    	  if(i==0)
	    	    	  document.add(titulotablaReferenciasBancarias());
	    	          document.add(tablaReferenciasBancariasMorales((RefBancariasExt)soBean.getSolMorBean().getTitular().getRefBank().get(i)));  
	    	      }
	    	      for(int i=0; i< soBean.getSolMorBean().getRefComer().size(); i++){
	    	    	  if(i==0)
	    	    	  //document.add(tituloReferenciasComercialesMoral()); 
	    	          document.add(tablaReferenciasComercialesMoral((RefComercialBean)soBean.getSolMorBean().getRefComer().get(i),i+1));  
	    	      }
	    	      
	    	      document.add(obtenerRecaTabla(obtenerRecaSolicitud(soBean.getIdProsOper())));
	    	      
	    	      if(soBean.getOperBean().getVehi() != null && soBean.getOperBean().getCot() != null && soBean.getOperBean().getProsOper() != null){
	    	    	  document.newPage();
	    	    	  document.add(tablaDatOperacionMorales(soBean.getOperBean(),soBean.getSolMorBean().getTitular().getInfJuridica().getRepresentanteLegal(),
	    	    			  2L,null,soBean.getSolMorBean().getTitular()));
	    	    	  
	    	    	  
	    	      }
	    	      
	    	      document.add(obtenerRecaTabla(obtenerRecaSolicitud(soBean.getIdProsOper())));
	    	      if(!soBean.getAvales().isEmpty()){
	    			generadorAvalesMorales(soBean, document, req,idProsOper);
	    	      }
	    	      //document.newPage();
    	      	  //document.add(tablaEncabezado(req, soBean,TipoPersonaSolicitud.TITULAR.getDescripcion()));
	    	      //document.add(declaracionObligadoSolidario(soBean.getSolMorBean().getTitular().getMoral().getMoral().getRazonSocial(),soBean.getOperBean(),soBean));
	    	      //document.add(obtenerRecaTabla(obtenerRecaSolicitud(soBean.getIdProsOper())));

    	      
 		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en informacionMoral.");
		}
    }
     
     
	@SuppressWarnings("unchecked")
	private Document generadorAvalesMorales(SolicitudOperacionBean soBean,Document document,HttpServletRequest req,Long idProsOper)throws FinanMadridException{
    	try {
		
    	      if(!soBean.getAvales().isEmpty()){
    	    	  for (AvalBean element : soBean.getAvales()) {
    	    		  
    	    		  
    	    		  
    	    		  
    	    	  if(element.getFis()!=null){
    	    		  
    	  				String tipoSolicitante = "";
    	  				String IdProsOper = "";
    	  				String Asesor = "";
    	  				String Oficina = "";
    	  				String Fecha_entrada = "";

    	  				
    	  				
    	    			String Nombre = "";
    	    			String Paterno = "";
    	    			String Materno = "";
    	    			String Genero = "";
    	    			String FechaNacimiento = "";
    	    			String Edad = "";
    	    			String Nacionalidad = "";
    	    			String Nacionalidad2 = "";
    	    			String Estado = "";
    	    			String Curp = "";
    	    			String Rfc = "";
    	    			String Efirma = "";
    	    			String Tipo = "";
    	    			String Estado_civil = "";
    	    			String Num_ident_fiscal = "";
    	    			String Pais_asignado = "";
    	    			String Num_pasaporte = "";
    	    			String Fecha_vencimi_pasap = "";
    	    			String Residencia_en_pais = "";
    	    			String Tipo_residencia = "";
    	    			String Anios_residencia_extran = "";
    	    			String Documento_migratorio = "";
    	    			String Numero_docum_migratorio = "";
    	    			String Fecha_vencimi_forma_mig = "";
    	    			String Tipo_calle = "";
    	    			String Numero_ext = "";
    	    			String Numero_int = "";
    	    			String Colonia = "";
    	    			String Ciudad = "";
    	    			String Estado2 = "";
    	    			String Cp = "";
    	    			String Anios_residencia = "";
    	    			String Tipo_domicilio = "";
    	    			String Telefono_titular_casa = "";
    	    			String Telefono_titular_celular = "";
    	    			String Correo = "";
    	    			String Tipo_calle_ante = "";
    	    			String Numero_ext_ante = "";
    	    			String Numero_int_ante = "";
    	    			String Colonia_ante = "";
    	    			String Ciudad_ante = "";
    	    			String Estado_ante = "";
    	    			String Cp_ante = "";
    	    			String Pais = "";
    	    			
    	    			
    	    			String Empleado_finan = "";
    	    			String Empresa = "";
    	    			String Giro = "";
    	    			String Puesto = "";
    	    			String Puesto2 = "";
    	    			String Anios_laborados = "";
    	    			String Tipo_empleo = "";
    	    			String Tipo_calle_empl = "";
    	    			String Numero_ext_empl = "";
    	    			String Numero_int_empl = "";
    	    			String Colonia_empl = "";
    	    			String Ciudad_empl = "";
    	    			String Colonia_empl2 = "";
    	    			String Estado_empl = "";
    	    			String Cp_empl = "";
    	    			String Telefono_empleo_tit = "";
    	    			
    	    			
    	    			String Ingreso_fijo = "";
    	    			String Ingreso_bien_raiz = "";
    	    			String Otro_ingreso = "";
    	    			String Ingreso_fijo2 = "";
    	    			String Patrimonio_concepto = "";
    	    			String Patrimonio = "";
    	    			
    	    			String P_exp_aval_si_no = "";
    	    			String Cargo_asocia_expuesto_aval = "";
    	    			String P_exp_socio_aval_si_no = "";
    	    			String actividad = "";  
		 				String correo="";
		 				String pagina = "";
    	    			String correo_empleo = "";
		 				
	 					    ConsultaTotalAperturaSqlFilter filter = new ConsultaTotalAperturaSqlFilter(idProsOper,AperturaConstantes.Rol.AVAL.getId(),element.getFis().getFis().getFis().getIdPersona());
	 						List <ConsultaTotalApertura> contenidoList= (List <ConsultaTotalApertura>) getFilterService().findBySqlFilter(filter);

	 						for (ConsultaTotalApertura elemento : contenidoList) {
	 					
	 							
	 							IdProsOper = elemento.getIdProsOper().toString();
	 	    	  				Asesor = elemento.getAsesor();
	 	    	  				Oficina = elemento.getOficina();
	 	    	  				Fecha_entrada = Parser.shDate(elemento.getFecha_entrada());
 							
	 	    	  				 document.newPage();
	 	    	  				 document.add(tablaEncabezadoAval(req));
	 							 document.add(tablaDatosCliente(idProsOper,soBean.getDeposBean().getFis().getFis().getIdPersona(),
	     	    					    idProsOper.toString(),
	 	 	    		        		Asesor,
	 	 	    		        		Oficina,
	 	 	    		        		Fecha_entrada
	 	 	    		        
	 	 	    		        ));
	 	     				  
	 		 	 	  			Paragraph p1 = new Paragraph("",A6);
	 		 					p1.add(new Phrase("Los datos que se incluyan en el presente formato, deben anotarse sin abreviaturas, completos y exactos, en su caso, en apego a los documentos presentados.\n", A6));
	 		 					p1.setAlignment(Element.ALIGN_CENTER);
	 		 					p1.add(new Phrase(8, "Tipo de Solicitante: " +
	 		 					"", A6));
	 		 					p1.setAlignment(Element.ALIGN_JUSTIFIED);
	 		 					
		    					tipoSolicitante = elemento.getTipo_solicitante();
	 	 						p1.add(new Phrase(8, tipoSolicitante, A8));
	 	 						p1.add(new Phrase(8, "" +
	 	 					      		  "", A8));	
	 	 						p1.add(new Phrase(8, "" +
	 	 					    		  "", A8));	
	 	 						document.add(p1);
	 	 						document.add(tituloDatosPersonalesAval()); 
			    			      

//			    			        Nombre = elemento.getNombre();
//			    					Paterno = elemento.getPaterno();
//			    					Materno = elemento.getMaterno();
//			    					Genero = elemento.getGenero();
//			    					FechaNacimiento = Parser.shDate(elemento.getFechaNacimiento());
//			    					Edad = elemento.getEdad().toString();
//			    					Nacionalidad = elemento.getNacionalidad();
//			    					Nacionalidad2 = elemento.getNacionalidad();
//			    					Estado = elemento.getEstado();
//			    					Curp = elemento.getCurp();
//			    					Rfc = elemento.getRfc();
//			    					Efirma = elemento.getEfirma();
//			    					Tipo = "Tipo: "+(elemento.getDocumento()==null?"":elemento.getDocumento())+" No: "+(elemento.getNumero_identificacion()==null?"":elemento.getNumero_identificacion())+"\nFecha Vencimiento: "+(elemento.getFecha_identificacion_expirada() ==null? "":Parser.shDate(elemento.getFecha_identificacion_expirada()));
//			    					Estado_civil = elemento.getEstado_civil();
//			    					Num_ident_fiscal = elemento.getNum_ident_fiscal();
//			    					Pais_asignado = elemento.getPais_asignado();
//			    					Num_pasaporte = elemento.getNum_pasaporte();
//			    					Fecha_vencimi_pasap = Parser.shDate(elemento.getFecha_vencimi_pasap());
//			    					Residencia_en_pais = elemento.getResidencia_en_pais();
//			    					Tipo_residencia = elemento.getTipo_residencia();
//			    					Anios_residencia_extran = (elemento.getAnios_residencia_extran()==null?"":elemento.getAnios_residencia_extran().toString());
//			    					Documento_migratorio = elemento.getDocumento_migratorio();
//			    					Numero_docum_migratorio = elemento.getNumero_docum_migratorio();
//			    					Fecha_vencimi_forma_mig = Parser.shDate(elemento.getFecha_vencimi_forma_mig());
//			    					Tipo_calle = elemento.getTipo_calle()+" "+ elemento.getCalle();
//			    					Numero_ext = elemento.getNumero_ext();
//			    					Numero_int = (elemento.getNumero_int()==null?"":elemento.getNumero_int());
//			    					Colonia = elemento.getColonia();
//			    					Ciudad = elemento.getCiudad();
//			    					Estado2 = elemento.getEstado_nacimiento();
//			    					Cp = elemento.getCp();
//			    					Anios_residencia = elemento.getAnios_residencia()+" Años "+elemento.getMeses_residencia()+" Meses";
//			    					Tipo_domicilio = elemento.getTipo_domicilio();
//			    					Telefono_titular_casa = elemento.getTelefono_aval_casa();
//			    					Telefono_titular_celular = elemento.getTelefono_aval_celular();
//			    					Correo = elemento.getCorreo();
//			    					Tipo_calle_ante = ((elemento.getTipo_calle_ante()==null)?"":elemento.getTipo_calle_ante())+" "+((elemento.getCalle_ante()==null)?"":elemento.getCalle_ante());
//			    					Numero_ext_ante = (elemento.getNumero_ext_ante()==null)?"":elemento.getNumero_ext_ante();
//			    					Numero_int_ante = (elemento.getNumero_int_ante()==null)?"":elemento.getNumero_int_ante();
//			    					Colonia_ante = (elemento.getColonia_ante()==null)?"":elemento.getColonia_ante();
//			    					Ciudad_ante = (elemento.getCiudad_ante()==null)?"":elemento.getCiudad_ante();
//			    					Estado_ante = (elemento.getEstado_ante()==null)?"":elemento.getEstado_ante();
//			    					Cp_ante = (elemento.getCp_ante()==null)?"":elemento.getCp_ante();
//			    					Pais = (elemento.getCp_ante()==null)?"":"MÉXICO";
//			    					correo = elemento.getEmail_empleo();
//			    					pagina  =elemento.getPagina_web();
			    					
			    			      document.add(tablaDatosPersonalesAval(idProsOper,element.getFis().getFis().getFis().getIdPersona(),
			    			    		  Nombre,
			    			    		  Paterno,
			    			    		  Materno,
			    			    		  Genero,
			    			    		  FechaNacimiento,
			    			    		  Edad,
			    			    		  Nacionalidad,
			    			    		  Nacionalidad2,
			    			    		  Estado,
			    			    		  Curp,
			    			    		  Rfc,
			    			    		  Efirma,
			    			    		  Tipo,
			    			    		  Estado_civil,
			    			    		  Num_ident_fiscal,
			    			    		  Pais_asignado,
			    			    		  Num_pasaporte,
			    			    		  Fecha_vencimi_pasap,
			    			    		  Residencia_en_pais,
			    			    		  Tipo_residencia,
			    			    		  Anios_residencia_extran,
			    			    		  Documento_migratorio,
			    			    		  Numero_docum_migratorio,
			    			    		  Fecha_vencimi_forma_mig,
			    			    		  Tipo_calle,
			    			    		  Numero_ext,
			    			    		  Numero_int,
			    			    		  Colonia,
			    			    		  Ciudad,
			    			    		  Estado2,
			    			    		  Cp,
			    			    		  Anios_residencia,
			    			    		  Tipo_domicilio,
			    			    		  Telefono_titular_casa,
			    			    		  Telefono_titular_celular,
			    			    		  Correo,
			    			    		  Tipo_calle_ante,
			    			    		  Numero_ext_ante,
			    			    		  Numero_int_ante,
			    			    		  Colonia_ante,
			    			    		  Ciudad_ante,
			    			    		  Estado_ante,
			    			    		  Cp_ante,
			    			    		  Pais	
			    			      
			    			      
			    			      
			    			      ));
//			    					Empleado_finan = elemento.getEmpleado_finan();
//			    					Empresa = elemento.getEmpresa();
//			    					Giro = elemento.getGiro();
//			    					Puesto =elemento.getPuesto();
//			    					Puesto2 = elemento.getPuesto();
//			    					Anios_laborados = elemento.getAnios_laborados()+" Años "+elemento.getMeses_laborados()+" Meses";
//			    					Tipo_empleo = elemento.getTipo_empleo();
//			    					Tipo_calle_empl =elemento.getTipo_calle_empl()+" "+elemento.getCalle_empl();
//			    					Numero_ext_empl = elemento.getNumero_ext_empl();
//			    					Numero_int_empl = (elemento.getNumero_int_empl()==null?"":elemento.getNumero_int_empl());
//			    					Colonia_empl = elemento.getColonia_empl();
//			    					Ciudad_empl =elemento.getCiudad_empl();
//			    					Colonia_empl2 = elemento.getColonia_empl();
//			    					Estado_empl = elemento.getEstado_empl();
//			    					Cp_empl = elemento.getCp_empl();
//			    					Telefono_empleo_tit = elemento.getTelefono_empleo_tit();
//			    					actividad = elemento.getActividad();
//			    					correo_empleo = elemento.getEmail_empleo();
			    					
			    			      document.add(tablaDatosProfesionalesEconomicosAval(idProsOper,element.getFis().getFis().getFis().getIdPersona(),
			    			    		  Empleado_finan
			    			    		  ,Empresa
			    			    		  ,Giro
			    			    		  ,Puesto
			    			    		  ,Puesto2
			    			    		  ,Anios_laborados
			    			    		  ,Tipo_empleo
			    			    		  ,Tipo_calle_empl
			    			    		  ,Numero_ext_empl
			    			    		  ,Numero_int_empl
			    			    		  ,Colonia_empl
			    			    		  ,Ciudad_empl
			    			    		  ,Colonia_empl
			    			    		  ,Estado_empl
			    			    		  ,Cp_empl
			    			    		  ,Telefono_empleo_tit	  
			    			    		  ,actividad
			    			    		  ,correo_empleo
			    			    		  ,pagina
			    			      ));
			
			    			      document.newPage();
			    			      document.add(tablaEncabezadoAval(req));
			    			      
//			    			      Ingreso_fijo = Parser.toMoneda(elemento.getIngreso_fijo());
//			    			      Ingreso_bien_raiz = Parser.toMoneda(elemento.getIngreso_bien_raiz());
//			    			      Otro_ingreso = Parser.toMoneda(elemento.getOtro_ingreso());
//			    			      Ingreso_fijo2 = Parser.toMoneda(elemento.getIngreso_fijo()+elemento.getIngreso_bien_raiz());
//			    			      Patrimonio_concepto = elemento.getPatrimonio_concepto();
//			    			      Patrimonio = Parser.toMoneda(elemento.getPatrimonio());
			    			      
			    			      document.add(tablaSituacionEconomicaAval(idProsOper,element.getFis().getFis().getFis().getIdPersona(),
			    			    		  Ingreso_fijo
			    			    		  ,Ingreso_bien_raiz
			    			    		  ,Otro_ingreso
			    			    		  ,Ingreso_fijo2
			    			    		  ,Patrimonio_concepto
			    			    		  ,Patrimonio	  
			    			      
			    			      ));
			
			    			      
//			    					P_exp_aval_si_no = elemento.getP_exp_aval_si_no();
//			    					Cargo_asocia_expuesto_aval = elemento.getAsociPolitiExpuestoAval();
//			    					P_exp_socio_aval_si_no = elemento.getP_exp_socio_aval_si_no();							    			      
			    					
			    			      document.add(tablaDatOperacionFisicasAval(idProsOper,element.getFis().getFis().getFis().getIdPersona(),
			    			    		  P_exp_aval_si_no,
			    			    		  Cargo_asocia_expuesto_aval,
			    			    		  Nombre+" "+(Paterno==null?"":Paterno)+" "+(Materno==null?"":Materno),
			    			    		  P_exp_socio_aval_si_no
			    			      
			    			      ));
			    			  
			    			      document.newPage();
			    			      document.add(tablaEncabezadoAval(req));
			    			      document.add(tablaEstimadoSolicitanteAval(idProsOper,element.getFis().getFis().getFis().getIdPersona(),Nombre+" "+(Paterno==null?"":Paterno)+" "+(Materno==null?"":Materno)));
			    			      document.add(tablaAceptacionUsoInfoAval(idProsOper,element.getFis().getFis().getFis().getIdPersona(),Nombre+" "+(Paterno==null?"":Paterno)+" "+(Materno==null?"":Materno)));    			      
			    	    	      document.add(obtenerRecaTabla(obtenerRecaSolicitud(idProsOper)));
	 							
	 						}
    	    			
    	    		  
    	    		  
//    	    		    document.newPage();
//    	    		    document.add(tablaEncabezadoMorales(req,soBean,TipoPersonaSolicitud.AVAL.getDescripcion()));
//    	  	      	    document.add(tituloObligadoSolidario());
//    	  	      	    
//    	      	      String rfcTitular = "";
//    	    	      if(soBean.getOperBean() != null){
//    	    	    	  rfcTitular = soBean.getOperBean().getProsOper().getProsOper().getRfc();
//    	    	      }else{
//    	    	    	  rfcTitular = "";
//    	    	      }
//    	    	        
//    	    	        document.add(tablaDatPrescriptor(soBean.getOperBean()));
//    	    	        
//      			      ////////////////////////////////////
//       				  Long idPersonaAval =0L; 
//       				  List<Prospecto> prospectoFisico = (List<Prospecto>) getSiafaManejador().findByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 2 and id.catAccesorios.tipoAccesorio = 4 and statusActivo = 'S'  order by id.idPersona asc ", idProsOper);
//      			      if(!prospectoFisico.isEmpty()){
//      	  			      for (Prospecto prospecto : prospectoFisico) {
//          					  
//          					  if(prospecto.getId().getIdPersona().equals(element.getFis().getPFis().getPFis().getIdProsFisico())){
//          						  idPersonaAval = prospecto.getId().getIdPersona();
//          					  }
//          				  }  
//      			      }
//      			      ////////////////////////////////
//    	    	        
//    	  	          document.add(avalesSolicitudMorales(
//    	  	        		    element
//    	  	        		  ,soBean.getSolMorBean().getTitular().getMoral().getMoral().getRazonSocial()
//    	  	        		  ,rfcTitular
//    	  	        		  ));
//    	  	          document.add(obtenerRecaTabla(obtenerRecaSolicitud(soBean.getIdProsOper())));
//    	  	          
//    	    	        document.newPage();
//    	    		    document.add(tablaEncabezadoMorales(req,soBean,TipoPersonaSolicitud.AVAL.getDescripcion()));
//    	    		    document.add(declaracionObligadoSolidarioEnMorales(element.getNombreCompleto(),soBean.getOperBean(),element));
//    	    		    document.add(obtenerRecaTabla(obtenerRecaSolicitud(soBean.getIdProsOper())));
//    	    		  
    	    		    
    	    		    
    	    		    
    	    		    
    	    		    
    	    	  }else if(element.getMora()!=null){
    	    		    document.newPage();
    	    		    document.add(tablaEncabezadoMorales());
    	    	        document.add(tituloObligadoSolidario());
    	    	        document.add(tablaDatPrescriptor(soBean.getOperBean()));
    	    	        //document.add(datosTitularRelacionAval(soBean.getSolMorBean().getTitular().getMoral().getMoral().getRazonSocial(),soBean.getSolMorBean().getTitular().getMoral().getMoral().getRfc(),soBean.getIdProsOper()));
    	    		  String avalMoral="DATOS DEL  OBLIGADO SOLIDARIO";	
    	    		  document.add(tablaDatosPersonalesMorales(avalMoral,element.getMora(),soBean.getIdProsOper()));
    	    	        if(element.getMora().getInfJuridica() != null){
    	    		    	 document.add(tablaDatosConstitucion(element.getMora().getInfJuridica()));
    	    		     }
    	    	        if(element.getMora().getInfJuridica() != null){
    	    	        	document.add(tablaDatosRepresentanteLegal(element.getMora().getInfJuridica()));
    	    	        }
    	    	        if(element.getMora().getInfEcon() != null){
    	    	        	document.add(tablaInformacionEconomicaMoral(element.getMora()));    	  
    	    	        }
    	    	        
//    	    	        if(element.getMora().getInfJuridica() != null){
//    	    	        	document.add(tablaDatosRepresentanteLegal(element.getMora().getInfJuridica()));
//    	    	        }
     	    	        String capitalSocial = "";
     	    	        if(element.getMora().getInfEcon() != null){
     	    	        	capitalSocial = element.getMora().getInfEcon().getCapitalSocial();
     	    	        }

    	    	        document.add(tablaDatosAccionistas(idProsOper,capitalSocial));
    					
    	    	        for(int i=0; i< element.getMora().getRefBank().size(); i++){	
    		    	    	  if(i==0)
    		    	    	  document.add(titulotablaReferenciasBancarias());
    		    	          document.add(tablaReferenciasBancariasMorales((RefBancariasExt)element.getMora().getRefBank().get(i)));  
    		    	    }
    	    	        
    	    	        document.add(obtenerRecaTabla(obtenerRecaSolicitud(soBean.getIdProsOper())));

    	    	        document.newPage();
    	    	        document.add(tablaEncabezadoMorales());
    	    	        
    	    	        if(element.getMora().getRefComer().isEmpty()){
    	    	        	for(int i=0; i<3; i++){
    	        	        	document.add(tablaReferenciasComercialesMoralObligadoSolidario(i+1));
    	    	        	}
    	    	        }else{
    	        	        for(int i=0; i< element.getMora().getRefComer().size(); i++){
    	            	      	  if(i==0){
    	            	            document.add(tablaReferenciasComercialesMoral((RefComercialBean)element.getMora().getRefComer().get(i),i+1));  
    	            	      	  }
    	            	        }
    	    	        }
    	    	        //document.add(datosEconomicosObligadoSolidario(element.getMora()));
    	    	        
    	    	        document.newPage();
    	    	        document.add(tablaEncabezadoMorales());

    	    	        document.add(declaracionObligadoSolidarioEnMorales(element.getName(),soBean.getOperBean(),element));
    	    	        document.add(obtenerRecaTabla(obtenerRecaSolicitud(soBean.getIdProsOper())));
    	    	  }
    	      }
    	}
    	      return document;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en generadorAvalesMorales.");
		}
    }
    

    

    public Table tituloReferenciasComercialesMoral()throws FinanMadridException{
	    try {
		      Table table = new Table(1);
		      int H2widths[] = {100};
		      Cell cell;
		      Phrase p;
		      table.setPadding(1);
		      table.setBorder(0);
		      table.setSpacing(0);
		      table.setBorderWidth(0);
		      table.setBorder(0);
		      table.setWidths(H2widths);
		      table.setWidth(100);

		      p = new Phrase(10, "REFERENCIAS COMERCIALES DE LA PERSONA MORAL", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      table.addCell(cell);
		      return table;
			} catch (Exception e) {
				e.printStackTrace();
				throw new FinanMadridException(e, "error.general", "Error en tituloReferenciasComercialesMoral.");
			}
    }

    public Table titulotablaReferenciasBancarias()throws FinanMadridException{
	    try {
		      Table table = new Table(4);
		      int H2widths[] = {15, 15, 15, 15};
		      Cell cell;
		      Phrase p;
		      table.setPadding(1);
		      table.setSpacing(0);
		      table.setWidths(H2widths);
		      table.setWidth(100);

		      p = new Phrase(10, "REFERENCIAS BANCARIAS", ABlanco);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      cell.setBackgroundColor(new Color(99, 00, 00));
		      cell.setColspan(4);
		      table.addCell(cell);
		      
		      return table;
			} catch (Exception e) {
				e.printStackTrace();
				throw new FinanMadridException(e, "error.general", "Error en tituloReferenciasBancariasMoral.");
			}
    }   
    
    private Table tituloObligadoSolidario()throws FinanMadridException{
   	 try {
   		 
  	      Table table = new Table(1);
	      int H2widths[] = {100};
	      Cell cell;
	      Phrase p;
	      table.setPadding(1);
	      table.setSpacing(0);
	      table.setWidths(H2widths);
	      table.setWidth(100);
   		 
	      p = new Phrase(8, "Obligado Solidario\n", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);
    		 
	      return table;
 		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en tituloObligadoSolidario.");
		}
   	 
    }
    
    private String obtenerRecaSolicitud(Long idProsOper)throws FinanMadridException{
    	try {
    		return activacionRecaManejador.obtenerRECA(idProsOper);
    	} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en obtenerRecaSolicitud.");
		}
    }
    
	public void setActivacionRecaManejador(
			ActivacionRecaService activacionRecaManejador) {
		this.activacionRecaManejador = activacionRecaManejador;
	}
    
}
