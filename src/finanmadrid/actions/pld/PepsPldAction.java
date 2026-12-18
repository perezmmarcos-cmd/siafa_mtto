	package finanmadrid.actions.pld;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.hibernate.criterion.Order;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.apertura.AperturaMenuService;
import finanmadrid.dominio.domicilios.DomiciliosService;
import finanmadrid.dominio.pld.PldService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.pld.PepsPldForm;
import finanmadrid.forms.pld.ProveedorRecursosPldForm;
import finanmadrid.persistencia.filters.apertura.ConsultaTotalAperturaSqlFilter;
import finanmadrid.persistencia.filters.apertura.ProspectoAperturaSqlFilter;
import finanmadrid.persistencia.pojo.CatCiudades;
import finanmadrid.persistencia.pojo.CatDocumentos;
import finanmadrid.persistencia.pojo.CatDocumentosId;
import finanmadrid.persistencia.pojo.CatEstados;
import finanmadrid.persistencia.pojo.CatNacionalidades;
import finanmadrid.persistencia.pojo.CatParentescos;
import finanmadrid.persistencia.pojo.CatPersonas;
import finanmadrid.persistencia.pojo.CatTipoDocumentos;
import finanmadrid.persistencia.pojo.CatTiposCalle;
import finanmadrid.persistencia.pojo.ConsultaTotalApertura;
import finanmadrid.persistencia.pojo.Fisicas;
import finanmadrid.persistencia.pojo.FmatFtPuestoPepBuc;
import finanmadrid.persistencia.pojo.FmatfTCatTiposDomicilios;
import finanmadrid.persistencia.pojo.FmatfTDocumentoMigratorio;
import finanmadrid.persistencia.pojo.FmatfTPeps;
import finanmadrid.persistencia.pojo.FmatfTPldApertura;
import finanmadrid.persistencia.pojo.FmatfTSoliciExtranjero;
import finanmadrid.persistencia.pojo.FmatfTTipoResidenciaExtran;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.SqlAperturaProspecto;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.servicios.CatalogosService;
import finanmadrid.persistencia.servicios.FilterService;

public class PepsPldAction extends SiafaBaseAction {
	private PldService pldManejador;
	private CatalogosService catalogosManejador;
	private AperturaMenuService aperturaMenuManejador; 
	private FilterService filterService;
	private DomiciliosService domiciliosManejador;
	
	@Override
	protected void ejecutarOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws ValidationException, FinanMadridException, Exception {
		PepsPldForm form = (PepsPldForm) baseForm;	
		
			if ("Guardar".equals(form.getOp())){
			
				FmatfTPeps fmatfTPeps = (FmatfTPeps) siafaManejador.findUniqueByProperty("prospectoOperaciones.idProsOper", Parser.mkLong(form.getIdProsOper()), FmatfTPeps.class);
				VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) siafaManejador.findUniqueByProperties(VwClientesProspecto.class, "prospectoOperaciones.idProsOper = ? ", new Long(form.getIdProsOper()));

				if(fmatfTPeps == null){
					FmatfTPeps FmatfTPeps = new FmatfTPeps();
					FmatfTPeps.setCalle(form.getTxtCalle());
					FmatfTPeps.setCatCiudades(new CatCiudades(new Long(form.getCboCiudad())));
					FmatfTPeps.setCatEstados(new CatEstados(new Long(form.getCboEstado())));
					FmatfTPeps.setCatEstados2(new CatEstados(new Long(form.getCboEstadoNacimiento())));
					FmatfTPeps.setCatNacionalidades(new CatNacionalidades(new Long(form.getCboNacionalidad())));
					FmatfTPeps.setCatNacionalidades2(new CatNacionalidades(new Long(form.getComboPais()))); 
					FmatfTPeps.setCatTiposCalle(new CatTiposCalle(new Long(form.getComboTipoCalle())));
					FmatfTPeps.setColonia(form.getCboColonia());
					FmatfTPeps.setCP(form.getTxtCP());
					FmatfTPeps.setEfirma(form.getEfirma());
					FmatfTPeps.setFmatfTCatTiposDomicilios(new FmatfTCatTiposDomicilios(new Long(form.getComboTipoDomicilio())));
					FmatfTPeps.setCurp(form.getCurp());
					FmatfTPeps.setMaterno(form.getMaterno());
					FmatfTPeps.setNo_ext(form.getTxtNoExt());
					FmatfTPeps.setNo_int(form.getTxtNoInt());
					FmatfTPeps.setNombre(form.getNombre());
					FmatfTPeps.setGenero(form.getGenero());
					FmatfTPeps.setFechaNacimiento(Parser.mkDate(form.getFechaNacimiento()));
					FmatfTPeps.setPaterno(form.getPaterno());
					FmatfTPeps.setProspectoOperaciones(new ProspectoOperaciones(new Long(form.getIdProsOper())));
					FmatfTPeps.setRfc(form.getRfc());
					
					FmatfTPeps.setCatDocumentos(new CatDocumentos());
					FmatfTPeps.getCatDocumentos().setId(new CatDocumentosId(new CatPersonas(1L),new Long(form.getIdentificacionTipo()),new CatTipoDocumentos(3L)));
					
					FmatfTPeps.setIdentifiNumero(form.getIdentificacionNumero());
					FmatfTPeps.setIdentifiVencimiento(Parser.mkDate(form.getIdentificacionVencimiento()));
					//FmatfTPeps.setCatParentescos(new CatParentescos(new Long(form.getComboParentesco())));
					FmatfTPeps.setActividad(form.getActividad());
					FmatfTPeps.setAntiguedadVivienda(new Long(form.getAntiguedad()));
					FmatfTPeps.setFmatfTCatTiposDomicilios(new FmatfTCatTiposDomicilios(new Long(form.getComboTipoDomicilio())));
					
					FmatfTPeps.setTelefonoCelular(form.getTelefono_celular());
					FmatfTPeps.setTelefonoDomicilio(form.getTelefono_domicilio());
					FmatfTPeps.setTelefonoTrabajo(form.getTelefono_trabajo());
					FmatfTPeps.setTelefonoTrabajoExt(form.getTelefono_trabajo_ext());
					
					FmatfTPeps.setEmailPersonal(form.getEmail_personal());
					FmatfTPeps.setEmailTrabajo(form.getEmail_trabajo());
					FmatfTPeps.setFmatFtPuestoPepBuc(new FmatFtPuestoPepBuc(new Long(form.getCboPuestoPep())));
					//FmatfTPeps.setFmatFtPuestoExtranjeroPepBuc(new FmatFtPuestoExtranjeroPepBuc(new Long(form.getCboPuestoPepExtranjero())));
					siafaManejador.guardar(FmatfTPeps);
					form.setMensajeDatos("Se Guardo Correctamente");
				}else{
		
					fmatfTPeps.setCalle(form.getTxtCalle());
					fmatfTPeps.setCatCiudades(new CatCiudades(new Long(form.getCboCiudad())));
					fmatfTPeps.setCatEstados(new CatEstados(new Long(form.getCboEstado())));
					fmatfTPeps.setCatEstados2(new CatEstados(new Long(form.getCboEstadoNacimiento())));
					fmatfTPeps.setCatNacionalidades(new CatNacionalidades(new Long(form.getCboNacionalidad())));
					fmatfTPeps.setCatNacionalidades2(new CatNacionalidades(new Long(form.getComboPais()))); 
					fmatfTPeps.setCatTiposCalle(new CatTiposCalle(new Long(form.getComboTipoCalle())));
					fmatfTPeps.setColonia(form.getCboColonia());
					fmatfTPeps.setCP(form.getTxtCP());
					fmatfTPeps.setEfirma(form.getEfirma());
					fmatfTPeps.setFmatfTCatTiposDomicilios(new FmatfTCatTiposDomicilios(new Long(form.getComboTipoDomicilio())));
					fmatfTPeps.setCurp(form.getCurp());
					fmatfTPeps.setMaterno(form.getMaterno());
					fmatfTPeps.setNo_ext(form.getTxtNoExt());
					fmatfTPeps.setNo_int(form.getTxtNoInt());
					fmatfTPeps.setNombre(form.getNombre());
					fmatfTPeps.setGenero(form.getGenero());
					fmatfTPeps.setFechaNacimiento(Parser.mkDate(form.getFechaNacimiento()));
					fmatfTPeps.setPaterno(form.getPaterno());
					fmatfTPeps.setProspectoOperaciones(new ProspectoOperaciones(new Long(form.getIdProsOper())));
					fmatfTPeps.setRfc(form.getRfc());
					fmatfTPeps.setCatDocumentos(new CatDocumentos());
					fmatfTPeps.getCatDocumentos().setId(new CatDocumentosId(new CatPersonas(1L),new Long(form.getIdentificacionTipo()),new CatTipoDocumentos(3L)));
					fmatfTPeps.setIdentifiNumero(form.getIdentificacionNumero());
					fmatfTPeps.setIdentifiVencimiento(Parser.mkDate(form.getIdentificacionVencimiento()));
					//fmatfTPeps.setCatParentescos(new CatParentescos(new Long(form.getComboParentesco())));
					fmatfTPeps.setActividad(form.getActividad());
					fmatfTPeps.setAntiguedadVivienda(new Long(form.getAntiguedad()));
					fmatfTPeps.setFmatfTCatTiposDomicilios(new FmatfTCatTiposDomicilios(new Long(form.getComboTipoDomicilio())));
					fmatfTPeps.setTelefonoCelular(form.getTelefono_celular());
					fmatfTPeps.setTelefonoDomicilio(form.getTelefono_domicilio());
					fmatfTPeps.setTelefonoTrabajo(form.getTelefono_trabajo());
					fmatfTPeps.setTelefonoTrabajoExt(form.getTelefono_trabajo_ext());
					fmatfTPeps.setEmailPersonal(form.getEmail_personal());
					fmatfTPeps.setEmailTrabajo(form.getEmail_trabajo());
					fmatfTPeps.setFmatFtPuestoPepBuc(new FmatFtPuestoPepBuc(new Long(form.getCboPuestoPep())));
					//fmatfTPeps.setFmatFtPuestoExtranjeroPepBuc(new FmatFtPuestoExtranjeroPepBuc(new Long(form.getCboPuestoPepExtranjero())));
			
					siafaManejador.guardar(fmatfTPeps);
					form.setMensajeDatos("Se Actualizo Correctamente");
				}

				if("33".equals(form.getCboEstadoNacimiento())){
					FmatfTSoliciExtranjero fmatf=(FmatfTSoliciExtranjero) siafaManejador.findUniqueByProperties
					(FmatfTSoliciExtranjero.class, "prospectoOperaciones.idProsOper = ? and fisicas.idPersona = ? and tipo_pep = ?", 
							Parser.mkLong(form.getIdProsOper()), vwClientesProspecto.getIdPersona(),"PEP");
					
						if(fmatf != null){
							
							if(form.getAnios_residencia() != null && form.getFecha_vencimi_forma_mig() !=null && form.getId_documento_migratorio() != null &&
									form.getId_tipo_residencia() != null && form.getNumero_docum_migratorio() != null){
									fmatf.setAniosResidencia((Parser.mkLong(form.getAnios_residencia())));
									fmatf.setFechaVencimiFormaMig(Parser.mkDate(form.getFecha_vencimi_forma_mig()));
									fmatf.setFechaVencimiPasap(Parser.mkDate(form.getFecha_vencimi_pasap()));
									fmatf.setFmatfTDocumentoMigratorio(new FmatfTDocumentoMigratorio(form.getId_documento_migratorio()));
									fmatf.setFmatfTTipoResidenciaExtran(new FmatfTTipoResidenciaExtran());
									fmatf.getFmatfTTipoResidenciaExtran().setIdTipoResidencia(form.getId_tipo_residencia());
									fmatf.setNumeroDocumMigratorio(form.getNumero_docum_migratorio());
									fmatf.setNumIdentFiscal(form.getNum_ident_fiscal());
									fmatf.setNumPasaporte(form.getNum_pasaporte());
									fmatf.setProspectoOperaciones(new ProspectoOperaciones(Parser.mkLong(form.getIdProsOper())));
									fmatf.setPaisQueAsigna(new CatNacionalidades(form.getPais_que_asigna()));
									fmatf.setResidenciaEnPais(form.getResidencia_en_pais());	
									fmatf.setFisicas(new Fisicas((vwClientesProspecto.getIdPersona()==null?vwClientesProspecto.getIdPersona():vwClientesProspecto.getIdPersona())));
									fmatf.setTipo_pep("PEP");
									siafaManejador.guardar(fmatf);
							}
							
						}else{
							FmatfTSoliciExtranjero fmatfTSoliciExtranjero = new FmatfTSoliciExtranjero();
						
							if(form.getAnios_residencia() != null && form.getFecha_vencimi_forma_mig() !=null && form.getId_documento_migratorio() != null &&
									form.getId_tipo_residencia() != null && form.getNumero_docum_migratorio() != null){

								fmatfTSoliciExtranjero.setAniosResidencia((Parser.mkLong(form.getAnios_residencia())));
								fmatfTSoliciExtranjero.setFechaVencimiFormaMig(Parser.mkDate(form.getFecha_vencimi_forma_mig()));
								fmatfTSoliciExtranjero.setFechaVencimiPasap(Parser.mkDate(form.getFecha_vencimi_pasap()));
								fmatfTSoliciExtranjero.setFmatfTDocumentoMigratorio(new FmatfTDocumentoMigratorio(form.getId_documento_migratorio()));
								fmatfTSoliciExtranjero.setFmatfTTipoResidenciaExtran(new FmatfTTipoResidenciaExtran());
								fmatfTSoliciExtranjero.getFmatfTTipoResidenciaExtran().setIdTipoResidencia(form.getId_tipo_residencia());
								fmatfTSoliciExtranjero.setNumeroDocumMigratorio(form.getNumero_docum_migratorio());
								fmatfTSoliciExtranjero.setNumIdentFiscal(form.getNum_ident_fiscal());
								fmatfTSoliciExtranjero.setNumPasaporte(form.getNum_pasaporte());
								fmatfTSoliciExtranjero.setProspectoOperaciones(new ProspectoOperaciones(Parser.mkLong(form.getIdProsOper())));
								fmatfTSoliciExtranjero.setPaisQueAsigna(new CatNacionalidades(form.getPais_que_asigna()));
								fmatfTSoliciExtranjero.setResidenciaEnPais(form.getResidencia_en_pais());	
								fmatfTSoliciExtranjero.setFisicas(new Fisicas(vwClientesProspecto.getIdPersona()));
								fmatfTSoliciExtranjero.setTipo_pep("PEP");
								siafaManejador.guardar(fmatfTSoliciExtranjero);
							}
						}					
				}
//				else if(!"33".equals(form.getCboEstadoNacimiento())){
//					FmatfTSoliciExtranjero fmatf=(FmatfTSoliciExtranjero) siafaManejador.findUniqueByProperties
//					(FmatfTSoliciExtranjero.class, "prospectoOperaciones.idProsOper = ? and fisicas.idPersona = ? and tipo_pep = ?", 
//							Parser.mkLong(form.getIdProsOper()), vwClientesProspecto.getIdPersona(),"PEP");
//					if(fmatf != null){
//						siafaManejador.eliminar(fmatf);
//					}
//				
//				}

			}
	}

	@SuppressWarnings("unchecked")
	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException, Exception {
		PepsPldForm forma = (PepsPldForm) baseForm;	
		construirMenus(forma, session, request);

		VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) siafaManejador.findUniqueByProperties(VwClientesProspecto.class, "prospectoOperaciones.idProsOper = ? ", new Long(forma.getIdProsOper()));
		FmatfTPldApertura fmatfTPldApertura = (FmatfTPldApertura) siafaManejador.findUniqueByProperty("prospectoOperaciones.idProsOper", Parser.mkLong(forma.getIdProsOper()), FmatfTPldApertura.class);
		FmatfTPeps fmatfTPeps = (FmatfTPeps) siafaManejador.findUniqueByProperty("prospectoOperaciones.idProsOper", Parser.mkLong(forma.getIdProsOper()), FmatfTPeps.class);

		if(fmatfTPldApertura==null){
			forma.setMensajeDatos("La pantalla anterior NO ha sido GUARDADA...");
		}else{
	
			
			
			if("SI".equals(fmatfTPldApertura.getPolitiExpTitularSINO())){
				FmatfTSoliciExtranjero fmatfTSoliciExtranjero = (FmatfTSoliciExtranjero) siafaManejador.findUniqueByProperties(FmatfTSoliciExtranjero.class, "prospectoOperaciones.idProsOper = ? and fisicas.idPersona = ? and tipo_pep = ? ", new Long(forma.getIdProsOper()),new Long(vwClientesProspecto.getIdPersona()),"TITULAR");

				if(fmatfTSoliciExtranjero!=null){
					forma.setNum_ident_fiscal(fmatfTSoliciExtranjero.getNumIdentFiscal());
					forma.setPais_que_asigna(fmatfTSoliciExtranjero.getPaisQueAsigna().getCveNacionalidad());
					forma.setNum_pasaporte(fmatfTSoliciExtranjero.getNumPasaporte());
					forma.setFecha_vencimi_pasap(Parser.shDate(fmatfTSoliciExtranjero.getFechaVencimiPasap()));
					forma.setResidencia_en_pais(fmatfTSoliciExtranjero.getResidenciaEnPais());
					forma.setId_tipo_residencia(fmatfTSoliciExtranjero.getFmatfTTipoResidenciaExtran().getIdTipoResidencia());
					forma.setAnios_residencia(fmatfTSoliciExtranjero.getAniosResidencia().toString());
					forma.setId_documento_migratorio(fmatfTSoliciExtranjero.getFmatfTDocumentoMigratorio().getIdDocumentoMigratorio());
					forma.setNumero_docum_migratorio(fmatfTSoliciExtranjero.getNumeroDocumMigratorio());
					forma.setFecha_vencimi_forma_mig(Parser.shDate(fmatfTSoliciExtranjero.getFechaVencimiFormaMig()));
				}
			}		
			
			if(fmatfTPeps != null){
				if(fmatfTPeps.getCatEstados2() != null){
					if(new Long(33L).equals(fmatfTPeps.getCatEstados2().getCveEstado())){
						if("SI".equals(fmatfTPldApertura.getPolitiExpTitularSINO()) && "NO".equals(fmatfTPldApertura.getPolitiExpSocioSINO())){
							FmatfTSoliciExtranjero fmatfTSoliciExtranjero = (FmatfTSoliciExtranjero) siafaManejador.findUniqueByProperties(FmatfTSoliciExtranjero.class, "prospectoOperaciones.idProsOper = ? and fisicas.idPersona = ? and tipo_pep = ? ", new Long(forma.getIdProsOper()),new Long(vwClientesProspecto.getIdPersona()),"PEP");
		
							if(fmatfTSoliciExtranjero!=null){
								forma.setNum_ident_fiscal(fmatfTSoliciExtranjero.getNumIdentFiscal());
								forma.setPais_que_asigna(fmatfTSoliciExtranjero.getPaisQueAsigna().getCveNacionalidad());
								forma.setNum_pasaporte(fmatfTSoliciExtranjero.getNumPasaporte());
								forma.setFecha_vencimi_pasap(Parser.shDate(fmatfTSoliciExtranjero.getFechaVencimiPasap()));
								forma.setResidencia_en_pais(fmatfTSoliciExtranjero.getResidenciaEnPais());
								forma.setId_tipo_residencia(fmatfTSoliciExtranjero.getFmatfTTipoResidenciaExtran().getIdTipoResidencia());
								forma.setAnios_residencia(fmatfTSoliciExtranjero.getAniosResidencia().toString());
								forma.setId_documento_migratorio(fmatfTSoliciExtranjero.getFmatfTDocumentoMigratorio().getIdDocumentoMigratorio());
								forma.setNumero_docum_migratorio(fmatfTSoliciExtranjero.getNumeroDocumMigratorio());
								forma.setFecha_vencimi_forma_mig(Parser.shDate(fmatfTSoliciExtranjero.getFechaVencimiFormaMig()));
							}
						}			
					}
		
				}
			}
			
			if(fmatfTPldApertura != null){
					if("SI".equals(fmatfTPldApertura.getPolitiExpTitularSINO())){

					String Nombre = "";	
					String Paterno = "";
					String Materno = "";
					String Genero = "";
					String FechaNacimiento = "";
					String Curp = "";
					String Rfc = "";
					String Efirma = "";
					String Pais_asignado =  "";
					String Numero_ext = "";
					String Numero_int = "";
					String Colonia = "";
					String Cp = "";
					
					Long cve_nacionalidad; 
					Long cve_estado_nacimi; 
					Long cve_tipo_calle; 
					Long cve_ciudad; 
					Long cve_estado; 
					Long id_tipos_domicilios;  
					Long tipo_documento;
					Long puesto_pep;
			   		ProspectoAperturaSqlFilter filterA = new ProspectoAperturaSqlFilter(new Long(forma.getIdProsOper()),AperturaConstantes.Rol.TITULAR.getId());
					List <SqlAperturaProspecto> contenidoListA= (List <SqlAperturaProspecto>) filterService.findBySqlFilter(filterA);

					Long   idPersonaTitular = null;
					for (SqlAperturaProspecto element : contenidoListA) {
						idPersonaTitular = element.getIdPersona();
					}
					
				    ConsultaTotalAperturaSqlFilter filter = new ConsultaTotalAperturaSqlFilter(new Long(forma.getIdProsOper()),AperturaConstantes.Rol.TITULAR.getId(),idPersonaTitular);
					List <ConsultaTotalApertura> contenidoList= (List <ConsultaTotalApertura>) filterService.findBySqlFilter(filter);
					for (ConsultaTotalApertura elemento : contenidoList) {
						
						Nombre = elemento.getNombre();
						Paterno = elemento.getPaterno();
						Materno = elemento.getMaterno();
						Genero = elemento.getGenero();
						FechaNacimiento = Parser.shDate(elemento.getFechaNacimiento());
						Curp = elemento.getCurp();
						Rfc = elemento.getRfc();
						Efirma = elemento.getEfirma();
						Pais_asignado = elemento.getPais_asignado();
						Numero_ext = elemento.getNumero_ext();
						Numero_int = (elemento.getNumero_int()==null?"":elemento.getNumero_int());
						Colonia = elemento.getColonia();
						Cp = elemento.getCp();
					
						cve_nacionalidad = elemento.getCve_nacionalidad(); 
						cve_estado_nacimi = elemento.getCve_estado_nacimi(); 
						cve_tipo_calle = elemento.getCve_tipo_calle(); 
						cve_ciudad = elemento.getCve_ciudad(); 
						cve_estado = elemento.getCve_estado(); 
						id_tipos_domicilios = elemento.getId_tipos_domicilios();  
						tipo_documento = elemento.getTipo_documento();
						puesto_pep = (elemento.getPuesto_pep() ==null?null:elemento.getPuesto_pep());
						
						forma.setPaterno(Paterno);
						forma.setMaterno(Materno);
						forma.setNombre(Nombre);
						forma.setGenero(Genero);
						forma.setFechaNacimiento(FechaNacimiento);
						forma.setCboNacionalidad(cve_nacionalidad.toString());
						forma.setCboEstadoNacimiento(cve_estado_nacimi.toString());
						forma.setCurp(Curp);
						forma.setRfc(Rfc);
						forma.setEfirma(Efirma);
						if(tipo_documento!= null){
							forma.setIdentificacionTipo(tipo_documento.toString());
						}	
						if(elemento.getNumero_identificacion() != null){
							forma.setIdentificacionNumero(elemento.getNumero_identificacion());
						}
						if(elemento.getFecha_identificacion_expirada() != null){
							forma.setIdentificacionVencimiento(Parser.shDate(elemento.getFecha_identificacion_expirada()));
						}
						
						forma.setComboPais(Pais_asignado);
						forma.setComboTipoCalle(cve_tipo_calle.toString());
						forma.setTxtCalle(elemento.getCalle());
						forma.setTxtNoExt(Numero_ext);
						forma.setTxtNoInt(Numero_int);
						forma.setTxtCP(Cp);
						forma.setCboEstado(cve_estado.toString());
						forma.setCboCiudad(cve_ciudad.toString());
						forma.setCboColonia(Colonia);
						forma.setAntiguedad(elemento.getAnios_residencia().toString());
						forma.setComboTipoDomicilio(id_tipos_domicilios.toString());
						if(puesto_pep != null) {
							forma.setCboPuestoPep(puesto_pep.toString());
						} 
						forma.setComboPais(cve_nacionalidad.toString());
						forma.setActividad(elemento.getActividad());
						
						forma.setTelefono_domicilio(elemento.getTelefono_titular_casa());
						forma.setTelefono_celular(elemento.getTelefono_titular_celular());
						forma.setTelefono_trabajo(elemento.getTelefono_titular_oficina());
						
						forma.setEmail_personal(elemento.getCorreo());
					}
				 }
				}
				
				
				
				
			if("SI".equals(fmatfTPldApertura.getPolitiExpTitularSINO()) && "NO".equals(fmatfTPldApertura.getPolitiExpSocioSINO())){
				if(fmatfTPeps!=null){
					forma.setTxtCalle(fmatfTPeps.getCalle());
					forma.setCboCiudad(fmatfTPeps.getCatCiudades().getCveCiudad().toString());
					forma.setCboEstado(fmatfTPeps.getCatEstados().getCveEstado().toString());
					forma.setCboEstadoNacimiento(fmatfTPeps.getCatEstados2().getCveEstado().toString());
					forma.setCboNacionalidad(fmatfTPeps.getCatNacionalidades().getCveNacionalidad().toString());
					forma.setComboPais(fmatfTPeps.getCatNacionalidades2().getCveNacionalidad().toString());
					forma.setComboTipoCalle(fmatfTPeps.getCatTiposCalle().getCveTipoCalle().toString());
					forma.setCboColonia(fmatfTPeps.getColonia());
					forma.setTxtCP(fmatfTPeps.getCP());
					forma.setEfirma(fmatfTPeps.getEfirma());
					forma.setComboTipoDomicilio(fmatfTPeps.getFmatfTCatTiposDomicilios().getIdTiposDomicilios().toString());
					if(fmatfTPeps.getFmatFtPuestoPepBuc() != null) {
						forma.setCboPuestoPep(fmatfTPeps.getFmatFtPuestoPepBuc().getIdPuestoPepBuc().toString());
					}
					forma.setCurp(fmatfTPeps.getCurp());
					forma.setMaterno(fmatfTPeps.getMaterno());
					forma.setTxtNoExt(fmatfTPeps.getNo_ext());
					forma.setTxtNoInt(fmatfTPeps.getNo_int());
					forma.setNombre(fmatfTPeps.getNombre());
					forma.setGenero(fmatfTPeps.getGenero());
					forma.setFechaNacimiento(Parser.shDate(fmatfTPeps.getFechaNacimiento()));
					forma.setPaterno(fmatfTPeps.getPaterno());
					forma.setIdProsOper(fmatfTPeps.getProspectoOperaciones().getIdProsOper().toString());
					forma.setRfc(fmatfTPeps.getRfc());
					forma.setIdentificacionNumero(fmatfTPeps.getIdentifiNumero());
					forma.setIdentificacionTipo((fmatfTPeps.getCatDocumentos()==null?"":fmatfTPeps.getCatDocumentos().getId().getIdDocumento().toString()));
					forma.setIdentificacionVencimiento(Parser.shDate(fmatfTPeps.getIdentifiVencimiento()));
					//forma.setComboParentesco(fmatfTPeps.getCatParentescos().getCveParentesco().toString());
					forma.setActividad(fmatfTPeps.getActividad());
					forma.setAntiguedad(fmatfTPeps.getAntiguedadVivienda().toString());
					forma.setComboTipoDomicilio(fmatfTPeps.getFmatfTCatTiposDomicilios().getIdTiposDomicilios().toString());
					forma.setTelefono_celular(fmatfTPeps.getTelefonoCelular());
					forma.setTelefono_domicilio(fmatfTPeps.getTelefonoDomicilio());
					forma.setTelefono_trabajo(fmatfTPeps.getTelefonoTrabajo());
					forma.setTelefono_trabajo_ext(fmatfTPeps.getTelefonoTrabajoExt());
					forma.setEmail_personal(fmatfTPeps.getEmailPersonal());
					forma.setEmail_trabajo(fmatfTPeps.getEmailTrabajo());
				}
			}
				
			
			
		}
		

			forma.setListaNacionalidad( catalogosManejador.getCatalogoComoClaveDescripcion(CatNacionalidades.class, "cveNacionalidad", "descripcion",Order.asc("cveNacionalidad"),false,"cveNacionalidad",247l,4l,13l,48l,184l));
			forma.setListaPais( catalogosManejador.getCatalogoComoClaveDescripcion(CatNacionalidades.class, "cveNacionalidad", "descripcion",Order.asc("cveNacionalidad"),false,"cveNacionalidad",247l,4l,13l,48l,184l));
			forma.setListaTipoCalle(catalogosService.getCatalogoComoClaveDescripcion(CatTiposCalle.class,"cveTipoCalle","descripcion",Order.asc("descripcion")));
			forma.setListaTipoDomicilio(catalogosService.getCatalogoComoClaveDescripcion(FmatfTCatTiposDomicilios.class,"idTiposDomicilios","descripcion",Order.asc("descripcion")));
			forma.setListaParentesco(catalogosService.getCatalogoComoClaveDescripcion(CatParentescos.class,"cveParentesco","descripcion",Order.asc("descripcion")));
			forma.setListEdoNacimiento(catalogosService.getCatalogoComoClaveDescripcion(CatEstados.class,"cveEstado","descripcion",Order.asc("descripcion")));
			forma.setListDocumentos(catalogosService.getCatalogoComoClaveDescripcion(CatDocumentos.class,"id.idDocumento","descripcion",Order.desc("descripcion"), true, "id.catTipoDocumentos.tipoDocumento",3L));
		
			forma.setListEdo(domiciliosManejador.consultarCatalogoEstados(forma.getTxtCP()));
			forma.setListCd(domiciliosManejador.consultarCatalogoCiudades(forma.getTxtCP()));
			forma.setListCol(domiciliosManejador.consultarCatalogoColonias(forma.getTxtCP()));

			forma.setListNacioExtranjero(catalogosService.getCatalogoComoClaveDescripcion(CatNacionalidades.class,"cveNacionalidad","descripcion",Order.asc("descripcion"),false,"cveNacionalidad",247l,4l,13l,48l,184l));

			forma.setListPuestoPep(catalogosService.getCatalogoComoClaveDescripcion(FmatFtPuestoPepBuc.class,"idPuestoPepBuc","descripcion",Order.asc("descripcion")));

			
	}

	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException, Exception {
		@SuppressWarnings("unused")
		PepsPldForm forma = (PepsPldForm) baseForm;	

	}

	
	private void construirMenus(PepsPldForm forma, HttpSession session, HttpServletRequest request) throws FinanMadridException {

		VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) siafaManejador.findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ? ", Parser.mkLong(forma.getIdProsOper()));
		session.setAttribute("menuPrincipal", aperturaMenuManejador.menuPrincipal(Parser.mkLong(forma.getIdProsOper()), vwClientesProspecto.getIdPersona(), "datoGenerales", request.getContextPath(), TipoPersona.FISICA.getId().toString()));
		session.setAttribute("subMenu", aperturaMenuManejador.subMenuFisica(Parser.mkLong(forma.getIdProsOper()), vwClientesProspecto.getIdPersona(), request.getContextPath(), "datoGenerales"));
	}
	
	@SuppressWarnings("unused")
	private void obtenerParametrosDelContexto(ProveedorRecursosPldForm pldCargaSolicitudForm, HttpSession session){
	
	}
	
	
	public PldService getPldManejador() {
		return pldManejador;
	}

	public void setPldManejador(PldService pldManejador) {
		this.pldManejador = pldManejador;
	}

	public CatalogosService getCatalogosManejador() {
		return catalogosManejador;
	}

	public void setCatalogosManejador(CatalogosService catalogosManejador) {
		this.catalogosManejador = catalogosManejador;
	}

	public void setAperturaMenuManejador(AperturaMenuService aperturaMenuManejador) {
		this.aperturaMenuManejador = aperturaMenuManejador;
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	public DomiciliosService getDomiciliosManejador() {
		return domiciliosManejador;
	}

	public void setDomiciliosManejador(DomiciliosService domiciliosManejador) {
		this.domiciliosManejador = domiciliosManejador;
	}

	public CatalogosService getCatalogosService() {
		return catalogosService;
	}

	public void setCatalogosService(CatalogosService catalogosService) {
		this.catalogosService = catalogosService;
	}

	public AperturaMenuService getAperturaMenuManejador() {
		return aperturaMenuManejador;
	}

	public FilterService getFilterService() {
		return filterService;
	}
	
	
	
}
