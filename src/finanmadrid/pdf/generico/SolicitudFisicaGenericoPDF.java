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
import finanmadrid.beans.apertura.solicitud.fisica.RefPersonalBean;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes;
import finanmadrid.constantes.SiafaConstantes.Parentesco;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.activacion.ActivacionRecaService;
import finanmadrid.dominio.apertura.solicitud.SolicitudManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.forms.apertura.AperturaBaseForm;
import finanmadrid.persistencia.filters.apertura.ConsultaTotalAperturaSqlFilter;
import finanmadrid.persistencia.filters.apertura.ProspectoAperturaSqlFilter;
import finanmadrid.persistencia.filters.solicitante.pf.ReferenciasPFSqlFilter;
import finanmadrid.persistencia.pojo.ConsultaTotalApertura;
import finanmadrid.persistencia.pojo.FmatFtRelReestructurados;
import finanmadrid.persistencia.pojo.SqlAperturaProspecto;
import finanmadrid.persistencia.pojo.SqlRefPersonales;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.servicios.FilterService;

@SuppressWarnings("deprecation")
public class SolicitudFisicaGenericoPDF extends SolicitudOperacionGenericoPDF{
	private ActivacionRecaService activacionRecaManejador; 
	private FilterService filterService;

	protected Font t7 = FontFactory.getFont(FontFactory.HELVETICA, 8, Font.NORMAL, new Color(0x00, 0x00, 0x00));
	public static final int TAMANIO_8 = 9;
	public static final int TAMANIO_7 = 9;
	
	@SuppressWarnings("unchecked")
	public ActionForward init(ActionMapping mapping, ActionForm form, HttpServletRequest req, HttpServletResponse res)throws FinanMadridException{
    	falla=0;
    	creaFuentes(req);
    	try {
    		AperturaBaseForm forma = (AperturaBaseForm) form;
    		Document document = new Document();
    		ByteArrayOutputStream baos = new ByteArrayOutputStream();
    		PdfWriter.getInstance(document, baos);
    		document.open();
    		
    		ProspectoAperturaSqlFilter filterA = new ProspectoAperturaSqlFilter(new Long(forma.getIdProsOper()),AperturaConstantes.Rol.TITULAR.getId());
			List <SqlAperturaProspecto> contenidoListA= (List <SqlAperturaProspecto>) getFilterService().findBySqlFilter(filterA);

			Long   idPersonaTitular = null;
			String rfcTitular = null; 	
			for (SqlAperturaProspecto element : contenidoListA) {
				idPersonaTitular = element.getIdPersona();
				rfcTitular = element.getRfc();
			}
    		
		    ConsultaTotalAperturaSqlFilter filter = new ConsultaTotalAperturaSqlFilter(new Long(forma.getIdProsOper()),AperturaConstantes.Rol.TITULAR.getId(),idPersonaTitular);
			List <ConsultaTotalApertura> contenidoList= (List <ConsultaTotalApertura>) getFilterService().findBySqlFilter(filter);

			String tipoSolicitante = "";
			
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
			
			String Empresa_anterior = "";
			String Tipo_calle_ante_emple = "";
			String Numero_ext_ante_emple = "";
			String Numero_int_ante_emple = "";
			String Colonia_ante_emple = "";
			String Ciudad_ante_emple = "";
			String Colonia_ante_emple2 = "";
			String Estado_ante_emple = "";
			String Cp_ante_emple = "";
			String Pais_ante_emple = "";

			String Ingreso_fijo = "";
			String Ingreso_bien_raiz = "";
			String Otro_ingreso = "";
			String Ingreso_fijo2 = "";
			String Patrimonio_concepto = "";
			String Patrimonio = "";
			
			String Banco = "";
			String Tipo_banco = "";
			String Cuenta_banco = "";
			
			String Nombre_proveedor = "";
			String Usado = "";
			String Anio = "";
			String Marca = "";
			String Modelo = "";
			String Tarifa = "";
			String Plazo = "";
			String Valor_vehiculo = "";
			String Enganche = "";
			String P_exp_titular_si_no = "";
			String Cliente_politi_expuesto = "";
			String P_exp_socio_si_no = "";
			String Razon_tercero = "";
			String Prop_clientes_terceros = "";
			String Origen_recursos = "";
			String NombreFirma = "";
			
			
			String IdProsOper = "";
			String Asesor = "";
			String Oficina = "";
			String Fecha_entrada = "";
			
			String vendedor = "";
			String actividad = "";
			String pagina_web = "";
			String proveedor = "";
			String correo_empleo = "";
			
			String entidadPldApertura = "";
			
			Long idCotizacion = null;
			
			for (ConsultaTotalApertura elemento : contenidoList) {
				tipoSolicitante = elemento.getTipo_solicitante();
				
				if(elemento.getIdCotizacion() != null){
//					Nombre = elemento.getNombre();
//					Paterno = elemento.getPaterno();
//					Materno = elemento.getMaterno();
//					Genero = elemento.getGenero();
//					FechaNacimiento = Parser.shDate(elemento.getFechaNacimiento());
//					Edad = elemento.getEdad().toString();
//					Nacionalidad = elemento.getNacionalidad();
//					Nacionalidad2 = elemento.getNacionalidad();
//					Estado = elemento.getEstado_nacimiento();
//					Curp = elemento.getCurp();
//					Rfc = elemento.getRfc();
//					Efirma = elemento.getEfirma();
//					Tipo = "Tipo: "+(elemento.getDocumento()==null?"":elemento.getDocumento())+" No: "+(elemento.getNumero_identificacion()==null?"":elemento.getNumero_identificacion())+"\nFecha Vencimiento: "+(elemento.getFecha_identificacion_expirada() ==null? "":Parser.shDate(elemento.getFecha_identificacion_expirada()));
//					Estado_civil = elemento.getEstado_civil();
//					Num_ident_fiscal = elemento.getNum_ident_fiscal();
//					Pais_asignado = elemento.getPais_asignado();
//					Num_pasaporte = elemento.getNum_pasaporte();
//					Fecha_vencimi_pasap = Parser.shDate(elemento.getFecha_vencimi_pasap());
//					Residencia_en_pais = elemento.getResidencia_en_pais();
//					Tipo_residencia = elemento.getTipo_residencia();
//					Anios_residencia_extran = (elemento.getAnios_residencia_extran()==null?"":elemento.getAnios_residencia_extran().toString());
//					Documento_migratorio = elemento.getDocumento_migratorio();
//					Numero_docum_migratorio = elemento.getNumero_docum_migratorio();
//					Fecha_vencimi_forma_mig = Parser.shDate(elemento.getFecha_vencimi_forma_mig());
//					Tipo_calle = elemento.getTipo_calle()+" "+ elemento.getCalle();
//					Numero_ext = elemento.getNumero_ext();
//					Numero_int = (elemento.getNumero_int()==null?"":elemento.getNumero_int());
//					Colonia = elemento.getColonia();
//					Ciudad = elemento.getCiudad();
//					Estado2 = elemento.getEstado();
//					Cp = elemento.getCp();
//					Anios_residencia = elemento.getAnios_residencia()+" Años "+elemento.getMeses_residencia()+" Meses";
//					Tipo_domicilio = elemento.getTipo_domicilio();
//					Telefono_titular_casa = elemento.getTelefono_titular_casa();
//					Telefono_titular_celular = elemento.getTelefono_titular_celular();
//					Correo = elemento.getCorreo();
//					Tipo_calle_ante = ((elemento.getTipo_calle_ante()==null)?"":elemento.getTipo_calle_ante())+" "+((elemento.getCalle_ante()==null)?"":elemento.getCalle_ante());
//					Numero_ext_ante = (elemento.getNumero_ext_ante()==null)?"":elemento.getNumero_ext_ante();
//					Numero_int_ante = (elemento.getNumero_int_ante()==null)?"":elemento.getNumero_int_ante();
//					Colonia_ante = (elemento.getColonia_ante()==null)?"":elemento.getColonia_ante();
//					Ciudad_ante = (elemento.getCiudad_ante()==null)?"":elemento.getCiudad_ante();
//					Estado_ante = (elemento.getEstado_ante()==null)?"":elemento.getEstado_ante();
//					Cp_ante = (elemento.getCp_ante()==null)?"":elemento.getCp_ante();
//					Pais = (elemento.getCp_ante()==null)?"":"MÉXICO";
//					
//					
//					Empleado_finan = elemento.getEmpleado_finan();
//					Empresa = elemento.getEmpresa();
//					Giro = elemento.getGiro();
//					Puesto =elemento.getPuesto();
//					Puesto2 = elemento.getPuesto();
//					Anios_laborados = elemento.getAnios_laborados()+" Años "+elemento.getMeses_laborados()+" Meses";
//					Tipo_empleo = elemento.getTipo_empleo();
//					Tipo_calle_empl =elemento.getTipo_calle_empl()+" "+elemento.getCalle_empl();
//					Numero_ext_empl = elemento.getNumero_ext_empl();
//					Numero_int_empl = (elemento.getNumero_int_empl()==null?"":elemento.getNumero_int_empl());
//					Colonia_empl = elemento.getColonia_empl();
//					Ciudad_empl =elemento.getCiudad_empl();
//					Colonia_empl2 = elemento.getColonia_empl();
//					Estado_empl = elemento.getEstado_empl();
//					Cp_empl = elemento.getCp_empl();
//					Telefono_empleo_tit = elemento.getTelefono_empleo_tit();
//					
//					
//					Empresa_anterior = elemento.getEmpresa_anterior();
//					Tipo_calle_ante_emple  = " "+((elemento.getTipo_calle_ante_emple()==null)?"":elemento.getTipo_calle_ante_emple())+ " "+((elemento.getCalle_ante_emple()==null)?"":elemento.getCalle_ante_emple());
//					Numero_ext_ante_emple = elemento.getNumero_ext_ante_emple();
//					Numero_int_ante_emple = (elemento.getNumero_int_ante_emple()==null?"":elemento.getNumero_int_ante_emple());
//					Colonia_ante_emple = elemento.getColonia_ante_emple();
//					Ciudad_ante_emple = elemento.getCiudad_ante_emple();
//					Colonia_ante_emple2 = elemento.getColonia_ante_emple();
//					Estado_ante_emple = elemento.getEstado_ante_emple();
//					Cp_ante_emple = elemento.getCp_ante_emple();
//					Pais_ante_emple = ((elemento.getCp_ante_emple()==null)?"":"MÉXICO");
//					
//					
//					Ingreso_fijo = Parser.toMoneda(elemento.getIngreso_fijo());
//					Ingreso_bien_raiz = Parser.toMoneda(elemento.getIngreso_bien_raiz());
//					Otro_ingreso = Parser.toMoneda(elemento.getOtro_ingreso());
//					Ingreso_fijo2 = Parser.toMoneda(elemento.getIngreso_fijo()+elemento.getIngreso_bien_raiz());
//					Patrimonio_concepto = elemento.getPatrimonio_concepto();
//					Patrimonio = Parser.toMoneda(elemento.getPatrimonio());
//					
//					Banco = elemento.getBanco();
//					Tipo_banco = elemento.getTipo_banco();
//					Cuenta_banco = elemento.getCuenta_banco();
//
//					Nombre_proveedor =elemento.getNombre_proveedor();
//					if(elemento.getUsado()!= null){
//						Usado = "Tipo de Auto: "+((elemento.getUsado().equals("N"))?"NUEVO":"USADO");
//					}
//					
//					Anio =elemento.getAnio().toString();
//					Marca = elemento.getMarca(); 
//					Modelo = elemento.getModelo();
//					Tarifa = elemento.getTarifa();
//					Plazo = elemento.getPlazo().toString();
//					Valor_vehiculo = Parser.toMoneda(elemento.getValor_vehiculo());
//					Enganche = "Enganche: "+Parser.toMoneda(elemento.getEnganche())+"\nMonto a Financiar:"+Parser.toMoneda(elemento.getMonto());
//		            P_exp_titular_si_no = (elemento.getP_exp_titular_si_no()==null?"":elemento.getP_exp_titular_si_no());
//					Cliente_politi_expuesto = (elemento.getCliente_politi_expuesto()==null?"":elemento.getCliente_politi_expuesto());
//					P_exp_socio_si_no = (elemento.getP_exp_socio_si_no()==null?"":elemento.getP_exp_socio_si_no());
//					Razon_tercero = (elemento.getRazon_tercero()==null?"":elemento.getRazon_tercero());
//					Prop_clientes_terceros = (elemento.getProp_clientes_terceros()==null?"":elemento.getProp_clientes_terceros());
//					Origen_recursos = (elemento.getOrigen_recursos()==null?"":elemento.getOrigen_recursos());
//					NombreFirma = elemento.getNombre()+" "+elemento.getPaterno()+" "+elemento.getMaterno();
//					
					IdProsOper = elemento.getIdProsOper().toString();
//					Asesor =elemento.getAsesor();
//					Oficina = elemento.getOficina();
//					Fecha_entrada = Parser.lnDate(elemento.getFecha_entrada());
//
					idCotizacion = elemento.getIdCotizacion();
//					
//					vendedor = elemento.getVendedor();
//					actividad  = elemento.getActividad();
//					pagina_web = elemento.getPagina_web();
//				
//					proveedor = elemento.getProveedor();
//					correo_empleo = elemento.getEmail_empleo();
//					
//					entidadPldApertura = elemento.getEntidad();
					
				}
				
				
			}
			
	      	if(idCotizacion!=null){
	      		informacionFisica(req, document, new Long(forma.getIdProsOper()),rfcTitular,idPersonaTitular,
	      				tipoSolicitante,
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
	      				Pais,
	      				
	      				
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
	      				,Colonia_empl2
	      				,Estado_empl
	      				,Cp_empl
	      				,Telefono_empleo_tit

	      				
	      				,Empresa_anterior
	      				,Tipo_calle_ante_emple
	      				,Numero_ext_ante_emple
	      				,Numero_int_ante_emple
	      				,Colonia_ante_emple
	      				,Ciudad_ante_emple
	      				,Colonia_ante_emple2
	      				,Estado_ante_emple
	      				,Cp_ante_emple
	      				,Pais_ante_emple
	      				
	      				,Ingreso_fijo
	      				,Ingreso_bien_raiz
	      				,Otro_ingreso
	      				,Ingreso_fijo2
	      				,Patrimonio_concepto
	      				,Patrimonio
	      				
	      				,Banco
	      				,Tipo_banco
	      				,Cuenta_banco
	      		
	      				,Nombre_proveedor
	      				,Usado
	      				,Anio
	      				,Marca
	      				,Modelo
	      				,Tarifa
	      				,Plazo
	      				,Valor_vehiculo
	      				,Enganche
	      				,P_exp_titular_si_no
	      				,Cliente_politi_expuesto
	      				,P_exp_socio_si_no
	      				,Razon_tercero
	      				,Prop_clientes_terceros
	      				,Origen_recursos
	      				,NombreFirma
	      				
	      				,IdProsOper
    	    			,Asesor
    	    			,Oficina
    	    			,Fecha_entrada
	      				,vendedor
	      				,actividad
	      				,pagina_web
	      				,proveedor
	      				,correo_empleo
	      				
	      				,entidadPldApertura
    	    	);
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

	public void informacionFisica(HttpServletRequest req, Document document,Long idProsOper,String rfc,Long idPersona,
			String tipoSolicitante,
			String Nombre,
			String Paterno,
			String Materno,
			String Genero,
			String FechaNacimiento,
			String Edad,
			String Nacionalidad,
			String Nacionalidad2,
			String Estado,
			String Curp,
			String Rfc,
			String Efirma,
			String Tipo,
			String Estado_civil,
			String Num_ident_fiscal,
			String Pais_asignado,
			String Num_pasaporte,
			String Fecha_vencimi_pasap,
			String Residencia_en_pais,
			String Tipo_residencia,
			String Anios_residencia_extran,
			String Documento_migratorio,
			String Numero_docum_migratorio,
			String Fecha_vencimi_forma_mig,
			String Tipo_calle,
			String Numero_ext,
			String Numero_int,
			String Colonia,
			String Ciudad,
			String Estado2,
			String Cp,
			String Anios_residencia,
			String Tipo_domicilio,
			String Telefono_titular_casa,
			String Telefono_titular_celular,
			String Correo,
			String Tipo_calle_ante,
			String Numero_ext_ante,
			String Numero_int_ante,
			String Colonia_ante,
			String Ciudad_ante,
			String Estado_ante,
			String Cp_ante,
			String Pais,
			
			String Empleado_finan,
			String Empresa,
			String Giro,
			String Puesto,
			String Puesto2,
			String Anios_laborados,
			String Tipo_empleo,
			String Tipo_calle_empl,
			String Numero_ext_empl,
			String Numero_int_empl,
			String Colonia_empl,
			String Ciudad_empl,
			String Colonia_empl2,
			String Estado_empl,
			String Cp_empl,
			String Telefono_empleo_tit,
			
			
			String Empresa_anterior,
			String Tipo_calle_ante_emple,
			String Numero_ext_ante_emple,
			String Numero_int_ante_emple,
			String Colonia_ante_emple,
			String Ciudad_ante_emple,
			String Colonia_ante_emple2,
			String Estado_ante_emple,
			String Cp_ante_emple,
			String Pais_ante_emple,

			
			String Ingreso_fijo,
			String Ingreso_bien_raiz,
			String Otro_ingreso,
			String Ingreso_fijo2,
			String Patrimonio_concepto,
			String Patrimonio,
			
			
			String Banco,
			String Tipo_banco,
			String Cuenta_banco,

			
			String Nombre_proveedor,
			String Usado,
			String Anio,
			String Marca,
			String Modelo,
			String Tarifa,
			String Plazo,
			String Valor_vehiculo,
			String Enganche,
			String P_exp_titular_si_no,
			String Cliente_politi_expuesto,
			String P_exp_socio_si_no,
			String Razon_tercero,
			String Prop_clientes_terceros,
			String Origen_recursos,
			String NombreFirma,
			
			String IdProsOper,
			String Asesor,
			String Oficina,
			String Fecha_entrada,
			String vendedor,	
			String actividad,
			String pagina_web,
			String proveedor,
			String correo_empleo,
			
			String entidadPldApertura
			
	) throws Exception {
			
		
		
		try {
    	  
    	        document.newPage();
    	        
				FmatFtRelReestructurados reestructuradosActualizar = (FmatFtRelReestructurados)
				siafaManejador.findUniqueByProperties(FmatFtRelReestructurados.class, "prospectoOperaciones.idProsOper = ? ",idProsOper);

    	        if(reestructuradosActualizar != null){
    	          	document.add(tablaEncabezadoReestructurado(req));
    	          	
   	    	        document.add(tablaDatosClienteReestructurado(idProsOper,idPersona,
	    	        		IdProsOper,
	    	    			Asesor,
	    	    			Oficina,
	    	    			Fecha_entrada

   	    	        ));
    	        	  
    	    	}else{  	
   	        	 	document.add(tablaEncabezado(req));

   	    	        document.add(tablaDatosCliente(idProsOper,idPersona,
	    	        		IdProsOper,
	    	    			Asesor,
	    	    			Oficina,
	    	    			Fecha_entrada

   	    	        ));
    	    	}
    	        

	    	      
	  			Paragraph p1 = new Paragraph("",t7);
				p1.add(new Phrase("Los datos que se incluyan en el presente formato, deben anotarse sin abreviaturas, completos y exactos, en su caso, en apego a los documentos presentados.\n", t7));
				p1.setAlignment(Element.ALIGN_CENTER);
				p1.add(new Phrase(10, "Tipo de Solicitante: " +
				"", t7));
				p1.setAlignment(Element.ALIGN_JUSTIFIED);
				p1.add(new Phrase(10, tipoSolicitante, t7));
				p1.add(new Phrase(10, "" +
			      		  "", t7));	
				p1.add(new Phrase(10, "" +
			    		  "", t7));	
				document.add(p1);
			      
	    	      
	    	      document.add(tituloDatosPersonalesTitular()); 
	    	      document.add(tablaDatosPersonalesTitular(idProsOper,idPersona,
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
 	    		   			Pais,
 	    		   			pagina_web
	    	      
	    	      ));
	    	      document.add(tablaDatosProfesionalesEconomicosTitular(idProsOper,idPersona,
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
	    	    		  ,pagina_web
	    	      ));
	    	     
	    	      document.newPage();
	    	      
	    	        if(reestructuradosActualizar != null){
	    	          	document.add(tablaEncabezadoReestructurado(req));
	    	        	  
	    	    	}else{  	
	   	        	 	document.add(tablaEncabezado(req));
		            }

	    	      
	    	      
	    	      document.add(tablaActividadAnteriorTitular(idProsOper,idPersona,
	    	    		  Empresa_anterior,
	    	    		  Tipo_calle_ante_emple,
	    	    		  Numero_ext_ante_emple,
	    	    		  Numero_int_ante_emple,
	    	    		  Colonia_ante_emple,
	    	    		  Ciudad_ante_emple,
	    	    		  Colonia_ante_emple2,
	    	    		  Estado_ante_emple,
	    	    		  Cp_ante_emple,
	    	    		  Pais_ante_emple
	    	      ));
	    	      document.add(tablaSituacionEconomicaTitular(idProsOper,idPersona,
	    	    		  Ingreso_fijo,
	    	    		  Ingreso_bien_raiz,
	    	    		  Otro_ingreso,
	    	    		  Ingreso_fijo2,
	    	    		  Patrimonio_concepto,
	    	    		  Patrimonio	  
	    	      ));

	    	      document.add(tablaReferenciasPersonalesTitular(idProsOper));
	    	      document.add(tablaReferenciasBancarias(idProsOper,idPersona,Banco,Tipo_banco,Cuenta_banco

	    	      ));

	    	      document.add(tablaDatOperacionFisicas(idProsOper,idPersona,
	    	    		  Nombre_proveedor,
	    	    		  Usado,
	    	    		  Anio,
	    	    		  Marca,
	    	    		  Modelo,
	    	    		  Tarifa,
	    	    		  Plazo,
	    	    		  Valor_vehiculo,
	    	    		  Enganche,
	    	    		  P_exp_titular_si_no,
	    	    		  Cliente_politi_expuesto,
	    	    		  P_exp_socio_si_no,
	    	    		  Razon_tercero,
	    	    		  Prop_clientes_terceros,
	    	    		  Origen_recursos,
	    	    		  NombreFirma,	  
	    	    		  vendedor,
	    	    		  proveedor,
	    	    		  entidadPldApertura
	    	      ));
	    	     
	    	      document.newPage();
	    	      
	    	        if(reestructuradosActualizar != null){
	    	          	document.add(tablaEncabezadoReestructurado(req));
	    	        	  
	    	    	}else{  	
	   	        	 	document.add(tablaEncabezado(req));
		            }

	    	      
	    	      document.add(tablaEstimadoSolicitante(idProsOper,idPersona,NombreFirma));
	    	      
	    	      document.add(tablaAceptacionUsoInfo(idProsOper,idPersona,NombreFirma));
	    	      
					if(reestructuradosActualizar != null){
	    	          	System.out.println("No se imprime RECA");
	    	        	  
	    	    	}else{  	
	  	    	      document.add(obtenerRecaTabla(obtenerRecaSolicitud(idProsOper)));
		            }
	    	      

	    	      
	    	      generadorAvalesSolicitudFisica(document, req, idProsOper,rfc,idPersona,
	    	  			IdProsOper,
	    				Asesor,
	    				Oficina,
	    				Fecha_entrada,
	    	    		
	    				tipoSolicitante
	    				
	    	      );
	    	      
	    	      
	    	      
	    } catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en informacionFisica.");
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

	@SuppressWarnings({ "unchecked"})
	private Document generadorAvalesSolicitudFisica(Document document,HttpServletRequest req,Long idProsOper, String rfcTitular, Long idPersonaTitular,
			String IdProsOper,
			String Asesor,
			String Oficina,
			String Fecha_entrada,
			String tipoSolicitante
	)
	throws FinanMadridException{
		
		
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
		@SuppressWarnings("unused")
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
		@SuppressWarnings("unused")
		String correo = "";
		String pagina = "";
		String correo_empleo = "";
    	try {
    		
    		ProspectoAperturaSqlFilter filterA = new ProspectoAperturaSqlFilter(idProsOper,AperturaConstantes.Rol.AVAL.getId());
			List <SqlAperturaProspecto> prospecto= (List <SqlAperturaProspecto>) getFilterService().findBySqlFilter(filterA);
    
    		 if(!prospecto.isEmpty()){
    			 for (SqlAperturaProspecto element : prospecto) {
				     	      	document.newPage();
				     			document.add(tablaEncabezadoAval(req));

				     			  if(TipoPersona.FISICA.getId().equals(new Long(element.getTipoPersona()))){
				
					 	    		        document.add(tablaDatosCliente(idProsOper,idPersonaTitular,
					 	    		        		IdProsOper,
					 	    		        		Asesor,
					 	    		        		Oficina,
					 	    		        		Fecha_entrada
					 	    		        
					 	    		        ));
					     				  
						 	 	  			Paragraph p1 = new Paragraph("",t7);
						 					p1.add(new Phrase("Los datos que se incluyan en el presente formato, deben anotarse sin abreviaturas, completos y exactos, en su caso, en apego a los documentos presentados.\n", t7));
						 					p1.setAlignment(Element.ALIGN_CENTER);
						 					p1.add(new Phrase(10, "Tipo de Solicitante: " +
						 					"", t7));
						 					p1.setAlignment(Element.ALIGN_JUSTIFIED);
						 					
						 					
					 						p1.add(new Phrase(10, tipoSolicitante, t7));
					 						p1.add(new Phrase(10, "" +
					 					      		  "", t7));	
					 						p1.add(new Phrase(10, "" +
					 					    		  "", t7));	
					 						document.add(p1);
						 				      
					 					    ConsultaTotalAperturaSqlFilter filter = new ConsultaTotalAperturaSqlFilter(idProsOper,AperturaConstantes.Rol.AVAL.getId(),element.getIdPersona());
					 						List <ConsultaTotalApertura> contenidoList= (List <ConsultaTotalApertura>) getFilterService().findBySqlFilter(filter);

					 						for (ConsultaTotalApertura elemento : contenidoList) {

							    			        document.add(tituloDatosPersonalesAval()); 
							    			      
							    			        Nombre = elemento.getNombre();
							    					Paterno = elemento.getPaterno();
							    					Materno = elemento.getMaterno();
							    					Genero = elemento.getGenero();
							    					FechaNacimiento = Parser.shDate(elemento.getFechaNacimiento());
							    					Edad = elemento.getEdad().toString();
							    					Nacionalidad = elemento.getNacionalidad();
							    					Nacionalidad2 = elemento.getNacionalidad();
							    					Estado = elemento.getEstado();
							    					Curp = elemento.getCurp();
							    					Rfc = elemento.getRfc();
							    					Efirma = elemento.getEfirma();
							    					Tipo = "Tipo: "+(elemento.getDocumento()==null?"":elemento.getDocumento())+" No: "+(elemento.getNumero_identificacion()==null?"":elemento.getNumero_identificacion())+"\nFecha Vencimiento: "+(elemento.getFecha_identificacion_expirada() ==null? "":Parser.shDate(elemento.getFecha_identificacion_expirada()));
							    					Estado_civil = elemento.getEstado_civil();
							    					Num_ident_fiscal = elemento.getNum_ident_fiscal();
							    					Pais_asignado = elemento.getPais_asignado();
							    					Num_pasaporte = elemento.getNum_pasaporte();
							    					Fecha_vencimi_pasap = Parser.shDate(elemento.getFecha_vencimi_pasap());
							    					Residencia_en_pais = elemento.getResidencia_en_pais();
							    					Tipo_residencia = elemento.getTipo_residencia();
							    					Anios_residencia_extran = (elemento.getAnios_residencia_extran()==null?"":elemento.getAnios_residencia_extran().toString());
							    					Documento_migratorio = elemento.getDocumento_migratorio();
							    					Numero_docum_migratorio = elemento.getNumero_docum_migratorio();
							    					Fecha_vencimi_forma_mig = Parser.shDate(elemento.getFecha_vencimi_forma_mig());
							    					Tipo_calle = elemento.getTipo_calle()+" "+ elemento.getCalle();
							    					Numero_ext = elemento.getNumero_ext();
							    					Numero_int = (elemento.getNumero_int()==null?"":elemento.getNumero_int());
							    					Colonia = elemento.getColonia();
							    					Ciudad = elemento.getCiudad();
							    					Estado2 = elemento.getEstado();
							    					Cp = elemento.getCp();
							    					Anios_residencia = elemento.getAnios_residencia()+" Años "+elemento.getMeses_residencia()+" Meses";
							    					Tipo_domicilio = elemento.getTipo_domicilio();
							    					Telefono_titular_casa = elemento.getTelefono_aval_casa();
							    					Telefono_titular_celular = elemento.getTelefono_aval_celular();
							    					Correo = elemento.getCorreo();
							    					Tipo_calle_ante = ((elemento.getTipo_calle_ante()==null)?"":elemento.getTipo_calle_ante())+" "+((elemento.getCalle_ante()==null)?"":elemento.getCalle_ante());
							    					Numero_ext_ante = (elemento.getNumero_ext_ante()==null)?"":elemento.getNumero_ext_ante();
							    					Numero_int_ante = (elemento.getNumero_int_ante()==null)?"":elemento.getNumero_int_ante();
							    					Colonia_ante = (elemento.getColonia_ante()==null)?"":elemento.getColonia_ante();
							    					Ciudad_ante = (elemento.getCiudad_ante()==null)?"":elemento.getCiudad_ante();
							    					Estado_ante = (elemento.getEstado_ante()==null)?"":elemento.getEstado_ante();
							    					Cp_ante = (elemento.getCp_ante()==null)?"":elemento.getCp_ante();
							    					Pais = (elemento.getCp_ante()==null)?"":"";
							    					actividad  = elemento.getActividad();
							    					correo = elemento.getEmail_empleo();
							    					pagina = elemento.getPagina_web();
							    			      document.add(tablaDatosPersonalesAval(idProsOper,element.getIdPersona(),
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
							    					Empleado_finan = elemento.getEmpleado_finan();
							    					Empresa = elemento.getEmpresa();
							    					Giro = elemento.getGiro();
							    					Puesto =elemento.getPuesto();
							    					Puesto2 = elemento.getPuesto();
							    					Anios_laborados = elemento.getAnios_laborados()+" Años "+elemento.getMeses_laborados()+" Meses";
							    					Tipo_empleo = elemento.getTipo_empleo();
							    					Tipo_calle_empl =elemento.getTipo_calle_empl()+" "+elemento.getCalle_empl();
							    					Numero_ext_empl = elemento.getNumero_ext_empl();
							    					Numero_int_empl = (elemento.getNumero_int_empl()==null?"":elemento.getNumero_int_empl());
							    					Colonia_empl = elemento.getColonia_empl();
							    					Ciudad_empl =elemento.getCiudad_empl();
							    					Colonia_empl2 = elemento.getColonia_empl();
							    					Estado_empl = elemento.getEstado_empl();
							    					Cp_empl = elemento.getCp_empl();
							    					Telefono_empleo_tit = elemento.getTelefono_empleo_tit();
							    					correo_empleo = elemento.getEmail_empleo();
							    			      
							    			      document.add(tablaDatosProfesionalesEconomicosAval(idProsOper,element.getIdPersona(),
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
							    			      
							    			      Ingreso_fijo = Parser.toMoneda(elemento.getIngreso_fijo());
							    			      Ingreso_bien_raiz = Parser.toMoneda(elemento.getIngreso_bien_raiz());
							    			      Otro_ingreso = Parser.toMoneda(elemento.getOtro_ingreso());
							    			      Ingreso_fijo2 = Parser.toMoneda(elemento.getIngreso_fijo()+elemento.getIngreso_bien_raiz());
							    			      Patrimonio_concepto = elemento.getPatrimonio_concepto();
							    			      Patrimonio = Parser.toMoneda(elemento.getPatrimonio());
							    			      
							    			      document.add(tablaSituacionEconomicaAval(idProsOper,element.getIdPersona(),
							    			    		  Ingreso_fijo
							    			    		  ,Ingreso_bien_raiz
							    			    		  ,Otro_ingreso
							    			    		  ,Ingreso_fijo2
							    			    		  ,Patrimonio_concepto
							    			    		  ,Patrimonio	  
							    			      
							    			      ));
							
							    			      
							    					P_exp_aval_si_no = elemento.getP_exp_aval_si_no();
							    					Cargo_asocia_expuesto_aval = elemento.getAsociPolitiExpuestoAval();
							    					P_exp_socio_aval_si_no = elemento.getP_exp_socio_aval_si_no();							    			      
							    					
							    			      document.add(tablaDatOperacionFisicasAval(idProsOper,element.getIdPersona(),
							    			    		  P_exp_aval_si_no,
							    			    		  Cargo_asocia_expuesto_aval,
							    			    		  Nombre+" "+(Paterno==null?"":Paterno)+" "+(Materno==null?"":Materno),
							    			    		  P_exp_socio_aval_si_no
							    			      
							    			      ));
							    			  
							    			      document.newPage();
							    			      document.add(tablaEncabezadoAval(req));
							    			      document.add(tablaEstimadoSolicitanteAval(idProsOper,element.getIdPersona(),Nombre+" "+(Paterno==null?"":Paterno)+" "+(Materno==null?"":Materno)));
							    			      document.add(tablaAceptacionUsoInfoAval(idProsOper,element.getIdPersona(),Nombre+" "+(Paterno==null?"":Paterno)+" "+(Materno==null?"":Materno)));    			      
							    	    	      document.add(obtenerRecaTabla(obtenerRecaSolicitud(idProsOper)));
					 							
					 						}
					 						
				 	
				     			  }else{
				     				  
				     					SolicitudOperacionBean soBean = null;
				     					SolicitudOperacionBean vo = new SolicitudOperacionBean();
				     					SolicitudManejador solicitud = new SolicitudManejador();
				     					VwClientesProspecto vwClientesProspecto =(VwClientesProspecto)getSiafaManejador().findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ? ", idProsOper);
				     			      	if(!new Long(1L).equals(vwClientesProspecto.getTp())){
				     			      		soBean = (SolicitudOperacionBean) solicitud.generaInformacionAperturaPDF(vo);
				     			      	}				     				  

				     			      	if(soBean != null) {
					     			      	for (AvalBean elemento : soBean.getAvales()) {
							     				  
					     				    	  document.add(datosTitularRelacionAval(soBean.getSolFisBean().getTitularBean().getFis().getNamePaternoPrimero(),soBean.getSolFisBean().getTitularBean().getFis().getRfc(),soBean.getIdProsOper()));
							     	    		  
							     	    		  String avalMoral="DATOS DEL OBLIGADO SOLIDARIO";	
							     	    		  document.add(tablaDatosPersonalesMorales(avalMoral,elemento.getMora(),soBean.getIdProsOper()));
							     	    	        if(elemento.getMora().getInfJuridica() != null){
							     	    		    	 document.add(tablaDatosConstitucion(elemento.getMora().getInfJuridica()));
							     	    		     }
							     	    	        if(elemento.getMora().getInfEcon() != null){
							     	    	        	document.add(tablaInformacionEconomicaMoral(elemento.getMora()));    	  
							     	    	        }
							     	    	        String capitalSocial = "";
							     	    	        if(elemento.getMora().getInfEcon() != null){
							     	    	        	capitalSocial = elemento.getMora().getInfEcon().getCapitalSocial();
							     	    	        }
							     	    	        
							     	    	        document.add(tablaDatosAccionistas(idProsOper,capitalSocial));
							     	    	        document.add(obtenerRecaTabla(obtenerRecaSolicitud(soBean.getIdProsOper())));
							
							     	    	        document.newPage();
							     	    	        
							     	    	        document.add(tablaEncabezado(req));
							     	    	        
							     	    	       
						 				 }				     			      		
				     			      	}

				     				  
				     					
				     	    	        
				     	    	        
				     			  }
    			 }
     	  }
   	      	return document;

		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en generadorAvalesMorales.");
		}
    	
    }
    



 
  
  @SuppressWarnings("unchecked")
public Table tablaReferenciasPersonalesTitular(Long idProsOper)throws FinanMadridException{
	  
		ReferenciasPFSqlFilter sqlFilter = new ReferenciasPFSqlFilter(idProsOper);
		List<SqlRefPersonales> refPersonalesList = (List<SqlRefPersonales>) filterService.findBySqlFilter(sqlFilter);	

    try 
    {
    	Table table = new Table(6);
	      int H2widths[] = {5, 5, 5, 5, 5, 5};
	      Cell cell;
	      Phrase p;
	      table.setPadding(1);
	      table.setSpacing(0);
	      table.setWidths(H2widths);
	      table.setWidth(100);
	      if(!refPersonalesList.isEmpty()){
	      p = new Phrase(10,"III.	Referencias Personales del Solicitante",ABlanco);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      cell.setBackgroundColor(new Color(99, 00, 00));
	      cell.setColspan(6);
	      table.addCell(cell);
	      }
	      String cadenaComplemento = "";
    	
	      for (SqlRefPersonales refPerson : refPersonalesList){
    	  
    	  
  	      p = new Phrase(8, "Nombre completo "+cadenaComplemento, A6n);
  	      cell = new Cell(p);
  	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
  	      cell.setBackgroundColor(new Color(192, 192, 192));
  	      cell.setColspan(2);
   	      table.addCell(cell);
   	      
  	      p = new Phrase(8, "Relación*", A6n);
  	      cell = new Cell(p);
  	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
  	      cell.setBackgroundColor(new Color(192, 192, 192));
  	      cell.setColspan(2);
   	      table.addCell(cell);
   	      
  	      p = new Phrase(8, "Teléfono fijo (con lada)", A6n);
  	      cell = new Cell(p);
  	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
  	      cell.setBackgroundColor(new Color(192, 192, 192));
  	      cell.setColspan(1);
   	      table.addCell(cell);
   	      
  	      p = new Phrase(8, "Teléfono Móvil / Celular", A6n);
  	      cell = new Cell(p);
  	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
  	      cell.setBackgroundColor(new Color(192, 192, 192));
  	      cell.setColspan(1);
   	      table.addCell(cell);
   	      
  	      p = new Phrase(8, refPerson.getRefPersonal().getNombre()+" "+refPerson.getRefPersonal().getPaterno()+" "+refPerson.getRefPersonal().getMaterno(), A6n);
  	      cell = new Cell(p);
  	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
  	      cell.setColspan(2);
   	      table.addCell(cell);
  	      
  	      p = new Phrase(8, refPerson.getRefPersonal().getCatParentescos().getDescripcion(), A6n);
  	      cell = new Cell(p);
  	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
  	      cell.setColspan(2);
  	      table.addCell(cell);
  	      
  	      p = new Phrase(8, refPerson.getTelefono().getLada()+" "+refPerson.getTelefono().getTelefono()+" "+(refPerson.getTelefono().getExtension()==null?"":refPerson.getTelefono().getExtension()), A6n);
  	      cell = new Cell(p);
  	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
  	      cell.setColspan(1);
  	      table.addCell(cell);
    		
  	      p = new Phrase(8, "", A6n);
  	      cell = new Cell(p);
  	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
  	      cell.setColspan(1);
  	      table.addCell(cell);  	      
  	      
  	      
    		
    	}
      return table;
	} catch (Exception e) {
		e.printStackTrace();
		throw new FinanMadridException(e, "error.general", "Error en tablaReferenciasPersonalesTitular.");
	}
  }
  
  
  

  
public Table tablaReferenciasPersonalesAval()throws FinanMadridException{
		SolicitudOperacionBean soBean = null;
		SolicitudOperacionBean vo = new SolicitudOperacionBean();
		SolicitudManejador solicitud = new SolicitudManejador();
		VwClientesProspecto vwClientesProspecto =(VwClientesProspecto)getSiafaManejador().findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ? ", vo.getIdProsOper());
      	if(!new Long(1L).equals(vwClientesProspecto.getTp())){
      		soBean = (SolicitudOperacionBean) solicitud.generaInformacionAperturaPDF(vo);
      	}
	try 
    {
    	Table table = new Table(6);
	      int H2widths[] = {5, 5, 5, 5, 5, 5};
	      Cell cell;
	      Phrase p;
	      table.setPadding(1);
	      table.setSpacing(0);
	      table.setWidths(H2widths);
	      table.setWidth(100);
	      if(!soBean.getSolFisBean().getRefPers().isEmpty()){
	      p = new Phrase(10,"III.	Referencias Personales del Solicitante",ABlanco);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      cell.setBackgroundColor(new Color(99, 00, 00));
	      cell.setColspan(6);
	      table.addCell(cell);
	      }
	      String cadenaComplemento = "";
    	for(int i=0;i<soBean.getSolFisBean().getRefPers().size();i++)
    	{
    	  RefPersonalBean refPerson = (RefPersonalBean) soBean.getSolFisBean().getRefPers().get(i);
    	  	if(Parentesco.PADRE.getDescripcion().equals(refPerson.getRefer().getParentescos())){
    	  		cadenaComplemento = "  (FAMILIAR QUE NO VIVA con usted)*";
    	  	}else if(Parentesco.HERMANO.getDescripcion().equals(refPerson.getRefer().getParentescos())){
    	  		cadenaComplemento = "  (FAMILIAR QUE NO VIVA con usted)*";
    	  	}else if(Parentesco.HIJO.getDescripcion().equals(refPerson.getRefer().getParentescos())){
    	  		cadenaComplemento = "  (FAMILIAR QUE NO VIVA con usted)*";
    	  	}else if(Parentesco.CONYUGUE.getDescripcion().equals(refPerson.getRefer().getParentescos())){
    	  		cadenaComplemento = "  (FAMILIAR QUE NO VIVA con usted)*";
    	  	}else if(Parentesco.FAMILIAR.getDescripcion().equals(refPerson.getRefer().getParentescos())){
    	  		cadenaComplemento = "  (FAMILIAR QUE NO VIVA con usted)*";
    	  	}else if(Parentesco.OTROS.getDescripcion().equals(refPerson.getRefer().getParentescos())){
    	  		cadenaComplemento = "  ( NO FAMILIAR )*";
    	  	}else if(Parentesco.AMISTAD.getDescripcion().equals(refPerson.getRefer().getParentescos())){
    	  		cadenaComplemento = "  ( NO FAMILIAR )*";
    	  	}else if(Parentesco.TRABAJO.getDescripcion().equals(refPerson.getRefer().getParentescos())){
    	  		cadenaComplemento = "  ( NO FAMILIAR )*";
    	  	}
    	  
    	  
    	  
  	      p = new Phrase(8, "Nombre completo "+cadenaComplemento, A6n);
  	      cell = new Cell(p);
  	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
  	      cell.setBackgroundColor(new Color(192, 192, 192));
  	      cell.setColspan(2);
   	      table.addCell(cell);
   	      
  	      p = new Phrase(8, "Relación*", A6n);
  	      cell = new Cell(p);
  	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
  	      cell.setBackgroundColor(new Color(192, 192, 192));
  	      cell.setColspan(2);
   	      table.addCell(cell);
   	      
  	      p = new Phrase(8, "Teléfono fijo (con lada)", A6n);
  	      cell = new Cell(p);
  	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
  	      cell.setBackgroundColor(new Color(192, 192, 192));
  	      cell.setColspan(1);
   	      table.addCell(cell);
   	      
  	      p = new Phrase(8, "Teléfono Móvil / Celular", A6n);
  	      cell = new Cell(p);
  	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
  	      cell.setBackgroundColor(new Color(192, 192, 192));
  	      cell.setColspan(1);
   	      table.addCell(cell);
   	      
  	      p = new Phrase(8, refPerson.getRefer().getName(), A6n);
  	      cell = new Cell(p);
  	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
  	      cell.setColspan(2);
   	      table.addCell(cell);
  	      
  	      p = new Phrase(8, refPerson.getRefer().getParentescos(), A6n);
  	      cell = new Cell(p);
  	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
  	      cell.setColspan(2);
  	      table.addCell(cell);
  	      
  	      p = new Phrase(8, refPerson.getTel().getTele(), A6n);
  	      cell = new Cell(p);
  	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
  	      cell.setColspan(1);
  	      table.addCell(cell);
    		
  	      p = new Phrase(8, "", A6n);
  	      cell = new Cell(p);
  	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
  	      cell.setColspan(1);
  	      table.addCell(cell);  	      
  	      
  	      
    		
    	}
      return table;
	} catch (Exception e) {
		e.printStackTrace();
		throw new FinanMadridException(e, "error.general", "Error en tablaReferenciasPersonalesTitular.");
	}
  }
  
  
  
public Table tablaReferenciasBancariasTitular()throws FinanMadridException{
		SolicitudOperacionBean soBean = null;
		SolicitudOperacionBean vo = new SolicitudOperacionBean();
		SolicitudManejador solicitud = new SolicitudManejador();
		VwClientesProspecto vwClientesProspecto =(VwClientesProspecto)getSiafaManejador().findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ? ", vo.getIdProsOper());
      	if(!new Long(1L).equals(vwClientesProspecto.getTp())){
      		soBean = (SolicitudOperacionBean) solicitud.generaInformacionAperturaPDF(vo);
      	}

	  try 
	    {
	    	Table table = new Table(6);
		      int H2widths[] = {5, 5, 5, 5, 5, 5};
		      Cell cell;
		      Phrase p;
		      table.setPadding(1);
		      table.setSpacing(0);
		      table.setWidths(H2widths);
		      table.setWidth(100);
		      if(!soBean.getSolFisBean().getRefPers().isEmpty()){
		      p = new Phrase(10,"Referencias Bancarias y Comerciales del Solicitante",ABlanco);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		      cell.setBackgroundColor(new Color(99, 00, 00));
		      cell.setColspan(6);
		      table.addCell(cell);
		      }
		      String cadenaComplemento = "";
	    	for(int i=0;i<soBean.getSolFisBean().getRefPers().size();i++)
	    	{
	    	  RefPersonalBean refPerson = (RefPersonalBean) soBean.getSolFisBean().getRefPers().get(i);
	    	  	if(Parentesco.PADRE.getDescripcion().equals(refPerson.getRefer().getParentescos())){
	    	  		cadenaComplemento = "  (FAMILIAR QUE NO VIVA con usted)*";
	    	  	}else if(Parentesco.HERMANO.getDescripcion().equals(refPerson.getRefer().getParentescos())){
	    	  		cadenaComplemento = "  (FAMILIAR QUE NO VIVA con usted)*";
	    	  	}else if(Parentesco.HIJO.getDescripcion().equals(refPerson.getRefer().getParentescos())){
	    	  		cadenaComplemento = "  (FAMILIAR QUE NO VIVA con usted)*";
	    	  	}else if(Parentesco.CONYUGUE.getDescripcion().equals(refPerson.getRefer().getParentescos())){
	    	  		cadenaComplemento = "  (FAMILIAR QUE NO VIVA con usted)*";
	    	  	}else if(Parentesco.FAMILIAR.getDescripcion().equals(refPerson.getRefer().getParentescos())){
	    	  		cadenaComplemento = "  (FAMILIAR QUE NO VIVA con usted)*";
	    	  	}else if(Parentesco.OTROS.getDescripcion().equals(refPerson.getRefer().getParentescos())){
	    	  		cadenaComplemento = "  ( NO FAMILIAR )*";
	    	  	}else if(Parentesco.AMISTAD.getDescripcion().equals(refPerson.getRefer().getParentescos())){
	    	  		cadenaComplemento = "  ( NO FAMILIAR )*";
	    	  	}else if(Parentesco.TRABAJO.getDescripcion().equals(refPerson.getRefer().getParentescos())){
	    	  		cadenaComplemento = "  ( NO FAMILIAR )*";
	    	  	}
	    	  
	    	  
	    	  
	  	      p = new Phrase(8, "Nombre completo "+cadenaComplemento, A6n);
	  	      cell = new Cell(p);
	  	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	  	      cell.setBackgroundColor(new Color(192, 192, 192));
	  	      cell.setColspan(2);
	   	      table.addCell(cell);
	   	      
	  	      p = new Phrase(8, "Relación*", A6n);
	  	      cell = new Cell(p);
	  	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	  	      cell.setBackgroundColor(new Color(192, 192, 192));
	  	      cell.setColspan(1);
	   	      table.addCell(cell);
	   	      
	  	      p = new Phrase(8, "Tiempo de conocerlo", A6n);
	  	      cell = new Cell(p);
	  	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	  	      cell.setBackgroundColor(new Color(192, 192, 192));
	  	      cell.setColspan(1);
	   	      table.addCell(cell);
	   	      
	  	      p = new Phrase(8, "Teléfono fijo (con lada)", A6n);
	  	      cell = new Cell(p);
	  	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	  	      cell.setBackgroundColor(new Color(192, 192, 192));
	  	      cell.setColspan(1);
	   	      table.addCell(cell);
	   	      
	  	      p = new Phrase(8, "Teléfono Celular", A6n);
	  	      cell = new Cell(p);
	  	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	  	      cell.setBackgroundColor(new Color(192, 192, 192));
	  	      cell.setColspan(1);
	   	      table.addCell(cell);
	   	      
	  	      p = new Phrase(8, refPerson.getRefer().getName(), A6n);
	  	      cell = new Cell(p);
	  	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	  	      cell.setColspan(2);
	   	      table.addCell(cell);
	  	      
	  	      p = new Phrase(8, refPerson.getRefer().getParentescos(), A6n);
	  	      cell = new Cell(p);
	  	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	  	      cell.setColspan(1);
	  	      table.addCell(cell);

	  	      p = new Phrase(8, refPerson.getRefer().getAniosConocer(), A6n);
	  	      cell = new Cell(p);
	  	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	  	      cell.setColspan(1);
	  	      table.addCell(cell);
	  	      
	  	      p = new Phrase(8, refPerson.getTel().getTele(), A6n);
	  	      cell = new Cell(p);
	  	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	  	      cell.setColspan(1);
	  	      table.addCell(cell);
	    		
	  	      p = new Phrase(8, "", A6n);
	  	      cell = new Cell(p);
	  	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	  	      cell.setColspan(1);
	  	      table.addCell(cell);  	      
	  	      
	  	      
	    		
	    	}
	      return table;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en tablaReferenciasPersonalesTitular.");
		}
	  }
	  
  
  
  
public Table tablaDatosPersonalesTitular(Long idProsOper,Long idPersona,
														String Nombre,
														String Paterno,
														String Materno,
														String Genero,
														String FechaNacimiento,
														String Edad,
														String Nacionalidad,
														String Nacionalidad2,
														String Estado,
														String Curp,
														String Rfc,
														String Efirma,
														String Tipo,
														String Estado_civil,
														String Num_ident_fiscal,
														String Pais_asignado,
														String Num_pasaporte,
														String Fecha_vencimi_pasap,
														String Residencia_en_pais,
														String Tipo_residencia,
														String Anios_residencia_extran,
														String Documento_migratorio,
														String Numero_docum_migratorio,
														String Fecha_vencimi_forma_mig,
														String Tipo_calle,
														String Numero_ext,
														String Numero_int,
														String Colonia,
														String Ciudad,
														String Estado2,
														String Cp,
														String Anios_residencia,
														String Tipo_domicilio,
														String Telefono_titular_casa,
														String Telefono_titular_celular,
														String Correo,
														String Tipo_calle_ante,
														String Numero_ext_ante,
														String Numero_int_ante,
														String Colonia_ante,
														String Ciudad_ante,
														String Estado_ante,
														String Cp_ante,
														String Pais,
														String pagina_web

																			)throws FinanMadridException{
      try {
        Table table = new Table(6);
        int H2widths[] = {5, 5, 5, 5, 5, 5};

        Cell cell;
        Phrase p;
        table.setPadding(1);
        table.setSpacing(0);
        table.setWidths(H2widths);
        table.setWidth(100);
        ///////////////////////////////////////////////
       
			 p = new Phrase(8, "Nombre (s)*",A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        table.addCell(cell);

		        p = new Phrase(8, "Apellido Paterno*",A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        table.addCell(cell);

		        p = new Phrase(8, "Apellido Materno",A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        table.addCell(cell);

		        //////////////////////////////////////////////////
		        
		        p = new Phrase(8, Nombre, A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        table.addCell(cell);

		        p = new Phrase(8, Paterno, A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        table.addCell(cell);
		        
		        p = new Phrase(8, Materno, A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        table.addCell(cell);
		        

		        /////////////////////////////////////////////////
		        p = new Phrase(8, "Genero*",A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        table.addCell(cell);
		        
		        p = new Phrase(8, "Fecha de Nacimiento*", A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        table.addCell(cell);
		        
		        p = new Phrase(8, "EDAD*", A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(1);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        table.addCell(cell);
		        
		        p = new Phrase(8, "Pais de Nacimiento",A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(1);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        table.addCell(cell);
		        
		        
				p = new Phrase(8,Genero , A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        table.addCell(cell);
		        
		        p = new Phrase(8, FechaNacimiento+"", A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        table.addCell(cell);
		        
		        p = new Phrase(8,Edad+"" , A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(1);
		        table.addCell(cell);
		        
		        
				p = new Phrase(8, Nacionalidad, A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(1);
		        table.addCell(cell);
		        
		        ////////////////////////////////////////////////////////
		        
		        p = new Phrase(8, "Nacionalidad", A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        table.addCell(cell);
		        
		        p = new Phrase(8, "Entidad Federativa  o Equivalente de Nacimiento*", A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        table.addCell(cell);
		        
		        p = new Phrase(8, "CURP", A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        cell.setColspan(2);
		        table.addCell(cell);
		        
				p = new Phrase(8, Nacionalidad2, A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        table.addCell(cell);
		        
		        p = new Phrase(8, Estado, A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        table.addCell(cell);
		        
		        p = new Phrase(8, Curp, A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        table.addCell(cell);
		        
		        
		        //////////////////////////////////////////
		        
		        p = new Phrase(8, "RFC con Homoclave", A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        table.addCell(cell);

		        p = new Phrase(8, "e.firma (antes FIEL)", A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        table.addCell(cell);

		        p = new Phrase(8, "Identificación Oficial Presentada", A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        table.addCell(cell);
		        
		        
		        p = new Phrase(8, Rfc , A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        table.addCell(cell);
		        
		        p = new Phrase(8, Efirma , A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        table.addCell(cell);
		        
		        p = new Phrase(8, Tipo, A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        table.addCell(cell);
		        
		        /////////////////////////////////////////////////////////////////////////////
		        
		        p = new Phrase(8, "Estado Civil/Régimen Matrimonial ", A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(6);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        table.addCell(cell);
		   
		        p = new Phrase(8,Estado_civil , A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(6);
		        table.addCell(cell);
		        
		        ////////////////////////////////////////
		  	    p = new Phrase(8, "TRATANDOSE DE SOLICITANTE EXTRANJERO",ABlanco);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		        cell.setColspan(6);
		        cell.setBackgroundColor(new Color(99, 00, 00));
		        table.addCell(cell);
		        
		        
		        p = new Phrase(8, "No. de Identificación Fiscal", A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        table.addCell(cell);
		        
		        p = new Phrase(8, "País o Países que lo Asignaron", A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        table.addCell(cell);

		        p = new Phrase(8, "No. de Pasaporte", A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(1);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        table.addCell(cell);

		        p = new Phrase(8, "Fecha de Vencimiento de Pasaporte", A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(1);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        table.addCell(cell);
		        
		        p = new Phrase(8, Num_ident_fiscal , A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        table.addCell(cell);

		        p = new Phrase(8, Pais_asignado , A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        table.addCell(cell);

		        p = new Phrase(8, Num_pasaporte, A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(1);
		        table.addCell(cell);

		        p = new Phrase(8, Fecha_vencimi_pasap+"" , A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(1);
		        table.addCell(cell);

		        ////////////////////////////////////////
		        p = new Phrase(8, "¿Cuenta con Residencia en el País?", A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        table.addCell(cell);
		        
		        p = new Phrase(8, "Si Cuenta con Residencia ¿Qué Tipo?", A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        table.addCell(cell);

		        p = new Phrase(8, "Años de Residencia en el País", A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        table.addCell(cell);
		        
		        p = new Phrase(8, Residencia_en_pais , A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        table.addCell(cell);

		        p = new Phrase(8, Tipo_residencia, A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        table.addCell(cell);

		        p = new Phrase(8, Anios_residencia_extran+"" , A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        table.addCell(cell);
		        
		        
		        ////////////////////////////////////////

		        p = new Phrase(8, "Documento de Calidad Migratoria Presentado", A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        table.addCell(cell);

		        p = new Phrase(8, "No.  de Documento de Calidad Migratoria", A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        table.addCell(cell);

		        p = new Phrase(8, "Fecha de Vencimiento o Expedición (sólo aplicable a Forma Migratoria No Inmigrante)", A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        table.addCell(cell);
		        
		        
		        p = new Phrase(8, Documento_migratorio , A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        table.addCell(cell);
		        
		        p = new Phrase(8, Numero_docum_migratorio, A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        table.addCell(cell);
		        
		        p = new Phrase(8, Fecha_vencimi_forma_mig+"" , A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        table.addCell(cell);
		        
		        
		        ////////////////////////////////////////
		  	    
		        p = new Phrase(8, "DOMICILIO ACTUAL DEL SOLICITANTE",ABlanco);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		        cell.setColspan(6);
		        cell.setBackgroundColor(new Color(99, 00, 00));
		        table.addCell(cell);
		        ////////////////////////////////////////

		        
		  	    p = new Phrase(8, "Calle, Avenida o Vía",A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        table.addCell(cell);
		                	
		  	    p = new Phrase(8, "No. Exterior",A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        table.addCell(cell);
		        
		  	    p = new Phrase(8, "No. Interior",A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        table.addCell(cell);
		                	
		        p = new Phrase(8, Tipo_calle, A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        table.addCell(cell);
		        
		        p = new Phrase(8, Numero_ext, A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        table.addCell(cell);
		        
		        p = new Phrase(8, Numero_int, A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        table.addCell(cell);
		        
		        ////////////////////////////////////////

		        p = new Phrase(8, "Colonia o Urbanización o Equivalente", A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        table.addCell(cell);
		        
		  	    p = new Phrase(8, "Delegación o Municipio o Equivalente",A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        table.addCell(cell);
		        
		  	    p = new Phrase(8, "Entidad Federativa o Equivalente",A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        table.addCell(cell);        
		                
		        p = new Phrase(8, Colonia, A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        table.addCell(cell);
		        
		        p = new Phrase(8, Ciudad, A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        table.addCell(cell);
		        
		        p = new Phrase(8, Estado2, A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        table.addCell(cell);
		        
		        ///////////////////////////////////////
		        p = new Phrase(8, "C.P.*", A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        table.addCell(cell);
		        
		        p = new Phrase(8, "País", A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        table.addCell(cell);

		        p = new Phrase(8, "Tiempo de Residencia ", A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(1);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        table.addCell(cell);

		        p = new Phrase(8, "Tipo de Vivienda ", A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(1);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        table.addCell(cell);

		        
		        p = new Phrase(8, Cp, A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        table.addCell(cell);

		        
		        p = new Phrase(8, "", A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        table.addCell(cell);
		        
		        p = new Phrase(8, Anios_residencia, A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(1);
		        table.addCell(cell);
		        
		        p = new Phrase(8, Tipo_domicilio, A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(1);
		        table.addCell(cell);
		        
		        ///////////////////////////////////////////////////////////
		        
		        p = new Phrase(8, "Teléfono Domicilio Particular ", A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        table.addCell(cell);

		        p = new Phrase(8, "Teléfono Móvil / Celular * ", A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        table.addCell(cell);

		        p = new Phrase(8, "Correo Electrónico Personal* ", A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        cell.setBackgroundColor(new Color(192, 192, 192));
		        table.addCell(cell);
		        
		        
		        
		        
		        p = new Phrase(8, Telefono_titular_casa, A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        table.addCell(cell);
		        
		        p = new Phrase(8, Telefono_titular_celular, A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        table.addCell(cell);
		        
		        p = new Phrase(8, Correo, A6n);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		        cell.setColspan(2);
		        table.addCell(cell);
		       		        
		        ///////////////////////////////////////
		        ////////////////////////////////////////
		        
			    p = new Phrase(8, "Domicilio Anterior del Solicitante (Solo en caso de que el Solicitante tenga menos de un año viviendo en el domicilio reportado)",ABlanco);
		        cell = new Cell(p);
		        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		        cell.setColspan(6);
		        cell.setBackgroundColor(new Color(99, 00, 00));
		        table.addCell(cell);
		        

		      ////////////////////////////////////////

		      
			  p = new Phrase(8, "Calle, Avenida o Vía",A6n);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			  cell.setColspan(2);
			  cell.setBackgroundColor(new Color(192, 192, 192));
			  table.addCell(cell);
			          	
			  p = new Phrase(8, "No. Exterior",A6n);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			  cell.setColspan(2);
			  cell.setBackgroundColor(new Color(192, 192, 192));
			  table.addCell(cell);
			          	
			  p = new Phrase(8, "No. Interior",A6n);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			  cell.setColspan(2);
			  cell.setBackgroundColor(new Color(192, 192, 192));
			  table.addCell(cell);
			          	
			  p = new Phrase(8, Tipo_calle_ante, A6n);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			  cell.setColspan(2);
			  table.addCell(cell);
			  
			  p = new Phrase(8, Numero_ext_ante+"", A6n);
			  cell = new Cell(p);
			  cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			  cell.setColspan(2);
			  table.addCell(cell);
		      
		      
		      p = new Phrase(8, Numero_int_ante+"", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      table.addCell(cell);
		      
		      ////////////////////////////////////////

		      p = new Phrase(8, "Colonia o Urbanización o Equivalente", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);
		      
			    p = new Phrase(8, "Delegación o Municipio o Equivalente",A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);
		      
			    p = new Phrase(8, "Entidad Federativa o Equivalente",A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);        
		              
		      p = new Phrase(8, Colonia_ante, A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      table.addCell(cell);
		      
		      p = new Phrase(8, Ciudad_ante, A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      table.addCell(cell);
		      
		      p = new Phrase(8, Estado_ante, A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      table.addCell(cell);
		      
		      ///////////////////////////////////////
		      p = new Phrase(8, "C.P.*", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);
		      
		      p = new Phrase(8, "País", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);

		      p = new Phrase(8, "Tiempo de Residencia ", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(1);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);

		      p = new Phrase(8, "Tipo de Vivienda ", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(1);
		      cell.setBackgroundColor(new Color(192, 192, 192));
		      table.addCell(cell);

		      
		      p = new Phrase(8, Cp_ante, A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      table.addCell(cell);
		      
		      p = new Phrase(8, Pais, A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(2);
		      table.addCell(cell);
		      
		      p = new Phrase(8, "", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(1);
		      table.addCell(cell);
		      
		      p = new Phrase(8, "", A6n);
		      cell = new Cell(p);
		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		      cell.setColspan(1);
		      table.addCell(cell);
		      
//		}
           
        return table;
  	} catch (Exception e) {
  		e.printStackTrace();
  		throw new FinanMadridException(e, "error.general", "Error en tablaDatosPersonalesTitular.");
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

	public FilterService getFilterService() {
		return filterService;
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
  

	
	
	
}
