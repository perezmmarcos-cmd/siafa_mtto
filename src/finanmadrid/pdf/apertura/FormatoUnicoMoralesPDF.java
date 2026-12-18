package finanmadrid.pdf.apertura;

import java.awt.Color;
import java.io.ByteArrayOutputStream;
import java.util.Date;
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
import finanmadrid.dominio.activacion.ActivacionRecaService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.apertura.ConsultaFormatoUnicoMoralSqlFilter;
import finanmadrid.persistencia.pojo.FmatfTProspectosAccionistas;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.SqlFormatoUnicoMorales;

public class FormatoUnicoMoralesPDF  extends SiafaAction{
	ActivacionRecaService activacionRecaManejador; 

	protected Font ABlanco = FontFactory.getFont(FontFactory.HELVETICA, 8, Font.NORMAL, new Color(0xFF, 0xFF, 0xFF));
	protected Font nomC = FontFactory.getFont(FontFactory.HELVETICA, 11, Font.NORMAL, new Color(0x00, 0x00, 0x00));
	protected Font t7 = FontFactory.getFont(FontFactory.HELVETICA, 8, Font.NORMAL, new Color(0x00, 0x00, 0x00));
	protected Font t7n = FontFactory.getFont(FontFactory.HELVETICA, 8, Font.NORMAL, new Color(0x00, 0x00, 0x00));
	protected Font ef1 = FontFactory.getFont(FontFactory.HELVETICA, 8, Font.NORMAL);
	protected Font A6n  = FontFactory.getFont(FontFactory.HELVETICA, 8, Font.NORMAL, new Color(0x00, 0x00, 0x00));
	
	
	@SuppressWarnings({ "unused", "unchecked" })
	public ActionForward init(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException
	{
		try {
			Long idProsOper = Parser.mkLong(request.getParameter("idProsOper"));
			Long idPersona = Parser.mkLong(request.getParameter("idPersona"));
			
					Document document = new Document();
					ByteArrayOutputStream baos = new ByteArrayOutputStream();
					PdfWriter writer = PdfWriter.getInstance(document, baos);
					document.open();
					document.add(headerLogo());
					
					Paragraph p1 = new Paragraph("",t7n);
					p1.add(new Phrase("Todos los espacios deberán ser llenados. En caso de que no sea necesario se pondrá la leyenda  'NO APLICA'.\n", ef1));
					p1.setAlignment(Element.ALIGN_CENTER);
					p1.add(new Phrase(10, "Los datos que se incluyan en el presente formato, deben anotarse sin abreviaturas, completos y exactos, en apego a los documentos presentados y/o a lo reportado por el Cliente." +
					"", t7));
					p1.setAlignment(Element.ALIGN_JUSTIFIED);
					p1.add(new Phrase(10, ""+"", t7n));
					p1.add(new Phrase(10, "" +
				      		  "", t7n));	
					p1.add(new Phrase(10, "" +
				    		  "", t7));	
					document.add(p1);
					
				
					Long id_pros_oper =null;
					String Nombre=null;
					String Paterno=null;
					String Materno=null;
					String Genero=null;
					Date fecha_nacimiento=null;	
					String nacionalidad=null;	
					String lugar_nacimiento=null;	
					String curp=null;
					String rfc=null;
					String efirma=null;	
					String documento=null;	
					String tipo_persona=null;	
					String identificacion_numero=null;	
					Date identificacion_vencimiento=null;	
					String parentesco=null;	
					String actividad=null;	
					String nacionalidad_2=null;	
					String calle=null;	
					String no_ext=null;	
					String no_int=null;	
					String cp=null;	
					String estado=null;	
					String colonia=null;	
					Long antiguedad=null;	
					String tel_domi=null;	
					String tel_cel=null;	
					String tel_tra=null;	
					String tel_tra_ext=null;	
					String email_personal=null;	
					String email_trabajo=null;	
					String ciudad = null;
					
					String num_ident_fiscal = null;
					String pais_que_asigna = null;
					String num_pasaporte = null;
					Date fecha_vencimi_pasap = null;
					String residencia_en_pais = null;
					Long anios_residencia_extran = null;
					String numero_docum_migratorio = null;
					Date fecha_vencimi_forma_mig = null;
					Long id_persona = null;
					
					String tipo_residencia = null;
					String documento_migratorio  = null;
					
					String asesor = null;
					String oficina = null;
					Date   fecha_entrada = null; 
					String tipo_residencia_extranjero = null;


					
						ConsultaFormatoUnicoMoralSqlFilter filter = new ConsultaFormatoUnicoMoralSqlFilter(idProsOper,idPersona);
						List <SqlFormatoUnicoMorales> contenidoList= (List <SqlFormatoUnicoMorales>) getFilterService().findBySqlFilter(filter);

						
						for (SqlFormatoUnicoMorales elemento : contenidoList) {
							
							id_pros_oper =idProsOper;
							Nombre = elemento.getNombre();
							Paterno = elemento.getPaterno();
							Materno = elemento.getMaterno();
							Genero = elemento.getGenero();
							
							fecha_nacimiento = elemento.getFecha_nacimiento();	
							nacionalidad = elemento.getNacionalidad()	;
							ciudad = elemento.getCiudad();
							lugar_nacimiento = elemento.getLugar_nacimiento();	
							curp = elemento.getCurp();
							rfc = elemento.getRfc();
							efirma = elemento.getEfirma();
							documento = elemento.getDocumento();
							tipo_persona = elemento.getTipo_persona();
							identificacion_numero = elemento.getIdentificacion_numero();
							identificacion_vencimiento = elemento.getIdentificacion_vencimiento();
							parentesco = elemento.getParentesco();	
							actividad = elemento.getActividad();	
							nacionalidad_2 = elemento.getNacionalidad_2();
							calle = elemento.getCalle();	
							no_ext = elemento.getNo_ext();
							no_int = elemento.getNo_int();
							cp = elemento.getCp();
							estado = elemento.getEstado();
							colonia = elemento.getColonia();
							antiguedad = (elemento.getAntiguedad_vivienda()==null?0L:new Long(elemento.getAntiguedad_vivienda()));
							tel_domi = elemento.getTelefono_domicilio();
							tel_cel = elemento.getTelefono_celular();	
							tel_tra = elemento.getTelefono_trabajo();
							tel_tra_ext = elemento.getTelefono_trabajo_ext();
							email_personal = elemento.getEmail_personal();
							email_trabajo = elemento.getEmail_trabajo();	
						
			 				num_ident_fiscal=elemento.getNum_ident_fiscal();
			  				pais_que_asigna=elemento.getPais_que_asigna();
			  				num_pasaporte=elemento.getNum_pasaporte();
			  				fecha_vencimi_pasap=elemento.getFecha_vencimi_pasap();
			  				residencia_en_pais=elemento.getResidencia_en_pais();
			  				anios_residencia_extran=elemento.getAnios_residencia_extran();
			  				numero_docum_migratorio=elemento.getNumero_docum_migratorio();
			  				fecha_vencimi_forma_mig=elemento.getFecha_vencimi_forma_mig();
			  				id_persona=elemento.getId_persona();
							
							
							tipo_residencia = elemento.getTipo_residencia();
							documento_migratorio =elemento.getDocumento_migratorio();
							
							asesor = elemento.getAsesor();
							oficina = elemento.getOficina();
							fecha_entrada = elemento.getFecha_entrada();
							
							tipo_residencia_extranjero = elemento.getTipo_residencia_extranjero();
							break;
						}
						
						document.add(tablaDatPrescriptor(asesor,oficina,fecha_entrada,id_pros_oper));
						document.add(tablaRegimen(idProsOper,idPersona));
						
						
					    document.add(tablaDatosPersonalesTitular(
			  				id_pros_oper,
			  				Nombre,
			  				Paterno,
			  				Materno,
			  				Genero,
			  				fecha_nacimiento,	
			  				nacionalidad,	
			  				lugar_nacimiento,	
			  				curp,
			  				rfc,
			  				efirma,	
			  				documento,	
			  				tipo_persona,	
			  				identificacion_numero,	
			  				identificacion_vencimiento,	
			  				parentesco,	
			  				actividad,	
			  				nacionalidad_2,	
			  				calle,	
			  				no_ext,	
			  				no_int,	
			  				cp,
			  				estado,	
			  				colonia,	
			  				antiguedad,	
			  				tel_domi,	
			  				tel_cel,
			  				tel_tra,	
			  				tel_tra_ext,	
			  				email_personal,	
			  				email_trabajo,	
			  				ciudad,
			  				

			  				num_ident_fiscal,
			  				pais_que_asigna,
			  				num_pasaporte,
			  				fecha_vencimi_pasap,
			  				residencia_en_pais,
			  				anios_residencia_extran,
			  				numero_docum_migratorio,
			  				fecha_vencimi_forma_mig,
			  				id_persona,
			  				
			  				tipo_residencia,
			  				documento_migratorio,
			  				tipo_residencia_extranjero
			 	      ));
						
						document.add(tablaFirma(Nombre,Paterno,Materno));
						document.add(tablaProteccionDatos(Nombre,Paterno,Materno));
						document.add(obtenerRecaTabla(obtenerRecaSolicitud(idProsOper)));
				  	    
						
						if (document != null){
							document.close(); 
						}
						response.setContentType("application/pdf");
						response.setContentLength(baos.size());
						ServletOutputStream out = response.getOutputStream();
						baos.writeTo(out);
						out.flush();
						
						
					//}
					
					////////////////////////////////////////////////////////////
					
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error al Generar Anexo Buro PDF.");
		}
		return null;
	}
	
	
	  private String obtenerRecaSolicitud(Long idProsOper)throws FinanMadridException{
		  	try {
		  		return activacionRecaManejador.obtenerRECA(idProsOper);
		  	} catch (Exception e) {
					e.printStackTrace();
					throw new FinanMadridException(e, "error.general", "Error en obtenerRecaSolicitud.");
				}
		  }
	
	private Paragraph headerLogo() throws FinanMadridException{
		try{
			Paragraph para = new Paragraph();
			para.add("");
			para.setAlignment(Element.ALIGN_CENTER);
	    	Image jpg;
	    	Chunk ch;
	    	jpg = Image.getInstance(DataHard.ADDSERV + "peps_20240109.png");
	    	jpg.scalePercent(47);
	    	ch = new Chunk(jpg, 0, -5);
	    	para.add(ch);
	    	return para;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en headerLogo en Anexo Buro PDF.");
		}
	}
	
	


	public Table tablaDatosPersonalesTitular(
			Long id_pros_oper,
				String Nombre,
				String Paterno,
				String Materno,
				String Genero,
				Date fecha_nacimiento,	
				String nacionalidad,	
				String lugar_nacimiento,	
				String curp,
				String rfc,
				String efirma,	
				String documento,	
				String tipo_persona,	
				String identificacion_numero,	
				Date identificacion_vencimiento,	
				String parentesco,	
				String actividad,	
				String nacionalidad_2,	
				String calle,	
				String no_ext,	
				String no_int,	
				String cp,
				String estado,	
				String colonia,	
				Long antiguedad,	
				String tel_domi,	
				String tel_cel,
				String tel_tra,	
				String tel_tra_ext,	
				String email_personal,	
				String email_trabajo,	
				String ciudad,
				
				String num_ident_fiscal,
				String pais_que_asigna,
				String num_pasaporte,
				Date fecha_vencimi_pasap,
				String residencia_en_pais,
				Long anios_residencia_extran,
				String numero_docum_migratorio,
				Date fecha_vencimi_forma_mig,
				Long id_persona,
				
				String tipo_residencia,
				String documento_migratorio,
				String tipo_residencia_extranjero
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
			        
			        p = new Phrase(8, "Pais de Nacimiento",A6n);
			        cell = new Cell(p);
			        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			        cell.setColspan(1);
			        cell.setBackgroundColor(new Color(192, 192, 192));
			        table.addCell(cell);
			        
			        p = new Phrase(8, "Nacionalidad",A6n);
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
			        
			        p = new Phrase(8, Parser.lnDate(fecha_nacimiento)+"", A6n);
			        cell = new Cell(p);
			        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			        cell.setColspan(2);
			        table.addCell(cell);

					p = new Phrase(8, nacionalidad, A6n);
			        cell = new Cell(p);
			        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			        cell.setColspan(1);
			        table.addCell(cell);
			        
					p = new Phrase(8, nacionalidad, A6n);
			        cell = new Cell(p);
			        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			        cell.setColspan(1);
			        table.addCell(cell);
			        
			        ////////////////////////////////////////////////////////
			        
			        p = new Phrase(8, "Entidad Federativa  o Equivalente de Nacimiento*", A6n);
			        cell = new Cell(p);
			        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			        cell.setColspan(2);
			        cell.setBackgroundColor(new Color(192, 192, 192));
			        table.addCell(cell);
			        
			        p = new Phrase(8, "RFC con Homoclave", A6n);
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
			        
					
			        p = new Phrase(8, estado, A6n);
			        cell = new Cell(p);
			        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			        cell.setColspan(2);
			        table.addCell(cell);

			        p = new Phrase(8, rfc , A6n);
			        cell = new Cell(p);
			        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			        cell.setColspan(2);
			        table.addCell(cell);
			        
			        p = new Phrase(8,curp , A6n);
			        cell = new Cell(p);
			        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			        cell.setColspan(2);
			        table.addCell(cell);
			        
			        
			        //////////////////////////////////////////
			        
			       

			        p = new Phrase(8, "e.firma (antes FIEL)", A6n);
			        cell = new Cell(p);
			        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			        cell.setColspan(4);
			        cell.setBackgroundColor(new Color(192, 192, 192));
			        table.addCell(cell);

			        p = new Phrase(8, "Identificación Oficial Presentada", A6n);
			        cell = new Cell(p);
			        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			        cell.setColspan(2);
			        cell.setBackgroundColor(new Color(192, 192, 192));
			        table.addCell(cell);
			        
			        p = new Phrase(8, efirma , A6n);
			        cell = new Cell(p);
			        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			        cell.setColspan(4);
			        table.addCell(cell);
			        
			        p = new Phrase(8, documento, A6n);
			        cell = new Cell(p);
			        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			        cell.setColspan(2);
			        table.addCell(cell);
			        
			        ////////////////////////////////////////
			  	    p = new Phrase(8, "TRATANDOSE DE PERSONA A IDENTIFICAR EXTRANJERA",ABlanco);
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
			        
			        p = new Phrase(8, (num_ident_fiscal==null?"":num_ident_fiscal) , A6n);
			        cell = new Cell(p);
			        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			        cell.setColspan(2);
			        table.addCell(cell);

			        p = new Phrase(8, (pais_que_asigna==null?"":pais_que_asigna) , A6n);
			        cell = new Cell(p);
			        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			        cell.setColspan(2);
			        table.addCell(cell);

			        p = new Phrase(8, (num_pasaporte==null?"":num_pasaporte) , A6n);
			        cell = new Cell(p);
			        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			        cell.setColspan(1);
			        table.addCell(cell);

			        p = new Phrase(8, (fecha_vencimi_pasap==null?"":Parser.lnDate(fecha_vencimi_pasap))+"" , A6n);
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
			        
			        p = new Phrase(8, (residencia_en_pais==null?"":residencia_en_pais) , A6n);
			        cell = new Cell(p);
			        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			        cell.setColspan(2);
			        table.addCell(cell);

			        p = new Phrase(8, (tipo_residencia_extranjero==null?"":tipo_residencia_extranjero) , A6n);
			        cell = new Cell(p);
			        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			        cell.setColspan(2);
			        table.addCell(cell);

			        p = new Phrase(8, (anios_residencia_extran==null?"":anios_residencia_extran)+"" , A6n);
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
			        
			        
			        p = new Phrase(8, (documento_migratorio==null?"":documento_migratorio) , A6n);
			        cell = new Cell(p);
			        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			        cell.setColspan(2);
			        table.addCell(cell);
			        
			        p = new Phrase(8, (numero_docum_migratorio==null?"":numero_docum_migratorio) , A6n);
			        cell = new Cell(p);
			        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			        cell.setColspan(2);
			        table.addCell(cell);
			        
			        p = new Phrase(8, (fecha_vencimi_forma_mig==null?"":Parser.lnDate(fecha_vencimi_forma_mig))+"" , A6n);
			        cell = new Cell(p);
			        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			        cell.setColspan(2);
			        table.addCell(cell);
			        
			        
			       
			        ////////////////////////////////////////
			  	    
			        p = new Phrase(8, "Domicilio (Tratándose de Propietarios Reales deberán, obligatoriamente, reportar el Domicilio Particular) Si la persona a identificar es Residente en el Extranjero, reportar su domicilio particular en el extranjero y si, además, cuenta con domicilio en México, deberá reportarlo, para lo cual deberá llenar el Anexo para Domicilios Adicionales",ABlanco);
			        cell = new Cell(p);
			        cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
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
			                	
			        p = new Phrase(8, calle, A6n);
			        cell = new Cell(p);
			        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			        cell.setColspan(2);
			        table.addCell(cell);
			        
			        p = new Phrase(8, no_ext, A6n);
			        cell = new Cell(p);
			        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			        cell.setColspan(2);
			        table.addCell(cell);
			        
			        p = new Phrase(8, no_int, A6n);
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
			        
			  	    p = new Phrase(8, "Ciudad o Población",A6n);
			        cell = new Cell(p);
			        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			        cell.setColspan(2);
			        cell.setBackgroundColor(new Color(192, 192, 192));
			        table.addCell(cell);        
			                
			        p = new Phrase(8, colonia, A6n);
			        cell = new Cell(p);
			        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			        cell.setColspan(2);
			        table.addCell(cell);
			        
			        p = new Phrase(8, ciudad, A6n);
			        cell = new Cell(p);
			        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			        cell.setColspan(2);
			        table.addCell(cell);
			        
			        p = new Phrase(8, ciudad, A6n);
			        cell = new Cell(p);
			        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			        cell.setColspan(2);
			        table.addCell(cell);
			        
			        ///////////////////////////////////////
			        
			        p = new Phrase(8, "Entidad Federativa o Equivalente", A6n);
			        cell = new Cell(p);
			        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			        cell.setColspan(2);
			        cell.setBackgroundColor(new Color(192, 192, 192));
			        table.addCell(cell);
			        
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

			        
			        p = new Phrase(8, lugar_nacimiento, A6n);
			        cell = new Cell(p);
			        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			        cell.setColspan(2);
			        table.addCell(cell);

			        
			        p = new Phrase(8, cp, A6n);
			        cell = new Cell(p);
			        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			        cell.setColspan(2);
			        table.addCell(cell);
			        
			        
			        p = new Phrase(8, "México", A6n);
			        cell = new Cell(p);
			        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			        cell.setColspan(2);
			        table.addCell(cell);
			        
			        
			        ///////////////////////////////////////////////////////////
			        
			        
			        p = new Phrase(8, "Años de residencia en el domicilio", A6n);
			        cell = new Cell(p);
			        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			        cell.setColspan(3);
			        cell.setBackgroundColor(new Color(192, 192, 192));
			        table.addCell(cell);
			        
			        p = new Phrase(8, "Tipo de Vivienda", A6n);
			        cell = new Cell(p);
			        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			        cell.setColspan(3);
			        cell.setBackgroundColor(new Color(192, 192, 192));
			        table.addCell(cell);
			        
			        p = new Phrase(8, (antiguedad==null? "":antiguedad.toString()), A6n);
			        cell = new Cell(p);
			        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			        cell.setColspan(3);
			        table.addCell(cell);
			        
			        p = new Phrase(8, (tipo_residencia==null? "":tipo_residencia.toString()), A6n);
			        cell = new Cell(p);
			        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			        cell.setColspan(3);
			        table.addCell(cell);
			        
			        
			        /////////////////////////////////////////////////////////
			        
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
			        
			        
			        p = new Phrase(8, tel_domi, A6n);
			        cell = new Cell(p);
			        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			        cell.setColspan(2);
			        table.addCell(cell);
			        
			        p = new Phrase(8, tel_cel, A6n);
			        cell = new Cell(p);
			        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			        cell.setColspan(2);
			        table.addCell(cell);
			        
			        p = new Phrase(8, email_personal, A6n);
			        cell = new Cell(p);
			        cell.setHorizontalAlignment(Element.ALIGN_LEFT);
			        cell.setColspan(2);
			        table.addCell(cell);
			       		        
			        ///////////////////////////////////////
	           
	        return table;
	  	} catch (Exception e) {
	  		e.printStackTrace();
	  		throw new FinanMadridException(e, "error.general", "Error en tablaDatosPersonalesTitular.");
	  	}

	    }
	  
	  
	
	
	@SuppressWarnings("unchecked")
	public Table tablaRegimen(Long idProsOper,Long idPersona)throws FinanMadridException{
		try 
	    {
	      Table table = new Table(1);
	      int H2widths[] = {10};
	      Cell cell;
	      Phrase p;
	      table.setPadding(1);
	      table.setSpacing(0);
	      table.setWidths(H2widths);
	      table.setWidth(100);

	      
	      String regimen = "";
		  List<Prospecto> prospectoLista = (List<Prospecto>) siafaManejador.findByProperties(Prospecto.class, "id.catRoles.idRol = 11 and id.catAccesorios.tipoAccesorio = 23  and id.prospectoOperaciones.idProsOper = ? and id.idPersona = ? ",idProsOper, idPersona);
		  if(!prospectoLista.isEmpty()){
			  for (Prospecto element : prospectoLista) {
				  FmatfTProspectosAccionistas fmatfTProspectosAccionistas = 
						(FmatfTProspectosAccionistas) getSiafaManejador().findUniqueByProperties(FmatfTProspectosAccionistas.class, "idProsAccionista = ? ", element.getId().getIdAccesorio());
				  if(fmatfTProspectosAccionistas.getFmatfTRegimenAccionista()!= null){
					  if(fmatfTProspectosAccionistas.getFmatfTRegimenAccionista().getDescripcion()!= null){
						  regimen = fmatfTProspectosAccionistas.getFmatfTRegimenAccionista().getDescripcion();
					  }
				  }
			  }
		  }
	      
	      p = new Phrase(8, "Persona a Identificar", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, regimen, A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);
	      
	      return table;
	      
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en tablaRegimen.");
		}
	}
	
	public Table tablaDatPrescriptor(String asesor, String oficina,Date fecha_entrada, Long idProsOper)throws FinanMadridException{
		try 
	    {
	      Table table = new Table(4);
	      int H2widths[] = {10, 15, 5,5};
	      Cell cell;
	      Phrase p;
	      table.setPadding(1);
	      table.setSpacing(0);
	      table.setWidths(H2widths);
	      table.setWidth(100);

	      p = new Phrase(8, "Número de Solicitud", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);
	      
	      p = new Phrase(8, "Oficina", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "Asesor", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, "Fecha (dd/mm/aa)", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      cell.setBackgroundColor(new Color(192, 192, 192));
	      table.addCell(cell);

	      p = new Phrase(8, idProsOper+"", A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);
	      
	      p = new Phrase(8, oficina, A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);
	      	      
	      p = new Phrase(8, asesor, A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
	      table.addCell(cell);
	      
	      p = new Phrase(8, Parser.lnDate(fecha_entrada), A6n);
	      cell = new Cell(p);
	      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
	      table.addCell(cell);
	      return table;
	      
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en tablaDatPrescriptor.");
		}
	}
	
	
	private Table tablaFirma(String nombre, String paterno, String materno) throws FinanMadridException{ 
		try {

			Table table = new Table(2);
		    int H2widths[] = {10,10};
		    Cell cell;
		    Phrase p;
		    table.setPadding(1);
		    table.setSpacing(0);
		    table.setBorder(10);
		    table.setWidths(H2widths);
		    table.setWidth(100);
		    
			      p = new Phrase(8, "Nombre y Firma de Representante(s) Legal(es) o Apoderado(s)", t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setBackgroundColor(new Color(192, 192, 192));
			      cell.setColspan(2);
			      table.addCell(cell);		
			      
			      p = new Phrase(8, "\n"+nombre+" "+" "+(paterno==null?"":paterno)+" "+(materno==null?"":materno) , t7);
			      cell = new Cell(p);
			      cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			      cell.setColspan(2);
			      table.addCell(cell);	  
			      
		    return table;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "tablaDatosCliente.");
		}
	}
	
	
	private Table tablaProteccionDatos(String nombre, String paterno, String materno) throws FinanMadridException{ 
		try {

			Table table = new Table(2);
		    int H2widths[] = {10,10};
		    Cell cell;
		    Phrase p;
		    table.setPadding(1);
		    table.setSpacing(0);
		    table.setBorder(10);
		    table.setWidths(H2widths);
		    table.setWidth(100);
		    
			      p = new Phrase(8, "Estimado Solicitante o Cliente (en adelante el “Titular”): "+
			    		  " Le informamos que en su carácter de 'Titular' de los datos personales que son o serán compartidos con nosotros y en cumplimiento del artículo 15 de la Ley Federal de Protección de Datos Personales en Posesión de los Particulares; pusimos a su disposición el Aviso de Privacidad e hicimos de su conocimiento que FINANMADRID MEXICO SA DE CV SOFOM ER, con domicilio en Calzada Mariano Escobedo N° 595, Col Polanco V Sección, Miguel Hidalgo, Ciudad de Mexico, código postal 11560, tratará sus datos personales, no siendo estos sensibles por definición de la propia Ley de acuerdo a las Finalidades Primarias y Secundarias descritas."+
							" El Aviso de Privacidad se encuentra ubicado, para su consulta en la página de internet www.finanmadrid.com.mx. De igual forma, las modificaciones que en cualquier momento se hagan al Aviso de Privacidad, serán publicadas en la mencionada página de internet."+
							" El Consentimiento del Aviso de Privacidad será expreso cuando la voluntad del Titular se manifieste verbalmente, por escrito, por medios electrónicos, ópticos o por cualquier otra tecnología, o por signos inequívocos."+
							" Se entenderá que el titular consiente tácitamente el tratamiento de sus datos, cuando habiéndose puesto a su disposición el aviso de privacidad, no manifieste su oposición."+
							" \n\n" +
							""+""+nombre+" "+" "+(paterno==null?"":paterno)+" "+(materno==null?"":materno)  +""+"\n\n" +
							" Nombre y Firma de Representante(s) Legal(es) o Apoderado(s)" +
							"" +
							"", t7);
			    cell = new Cell(p);
			    cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			    cell.setBackgroundColor(new Color(192, 192, 192));
			    cell.setColspan(2);
			    table.addCell(cell);		
			    return table;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "tablaDatosCliente.");
		}
	}
	
	
    public Table obtenerRecaTabla(String reca)throws FinanMadridException{
    	  try {
    	    	Table table = new Table(1);
    		      int H2widths[] = {100};
    		      Cell cell;
    		      Phrase p;
    		      table.setPadding(1);
    		      table.setSpacing(0);
    		      table.setWidths(H2widths);
    		      table.setWidth(100);
    		      
    		      p = new Phrase(8, "RECA: "+reca, A6n);
    		      cell = new Cell(p);
    		      cell.setHorizontalAlignment(Element.ALIGN_LEFT);
    		      cell.setBackgroundColor(new Color(192, 192, 192));
    		      table.addCell(cell);
    		      
    		      return table;
    		} catch (Exception e) {
    			e.printStackTrace();
    			throw new FinanMadridException(e, "error.general", "Error en obtenerRecaTabla.");
    		}
      }
	
	

	public void setActivacionRecaManejador(
			ActivacionRecaService activacionRecaManejador) {
		this.activacionRecaManejador = activacionRecaManejador;
	}

	
}