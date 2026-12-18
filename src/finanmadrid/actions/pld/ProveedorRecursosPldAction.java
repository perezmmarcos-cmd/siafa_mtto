package finanmadrid.actions.pld;

import java.util.Date;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.hibernate.criterion.Order;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.comun.dominio.Str;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.apertura.AperturaMenuService;
import finanmadrid.dominio.domicilios.DomiciliosService;
import finanmadrid.dominio.pld.PldService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.pld.ProveedorRecursosPldForm;
import finanmadrid.persistencia.pojo.CatCiudades;
import finanmadrid.persistencia.pojo.CatEstados;
import finanmadrid.persistencia.pojo.CatNacionalidades;
import finanmadrid.persistencia.pojo.CatPersonas;
import finanmadrid.persistencia.pojo.CatTiposCalle;
import finanmadrid.persistencia.pojo.FmatFtEmpleoInegi;
import finanmadrid.persistencia.pojo.FmatfTCatActividadEcoCnbv;
import finanmadrid.persistencia.pojo.FmatfTCatParientesConPep;
import finanmadrid.persistencia.pojo.FmatfTCatTiposDomicilios;
import finanmadrid.persistencia.pojo.FmatfTDocumentoMigratorio;
import finanmadrid.persistencia.pojo.FmatfTProveedorRecursos;
import finanmadrid.persistencia.pojo.FmatfTSoliciExtranjero;
import finanmadrid.persistencia.pojo.FmatfTTipoProveeRecursos;
import finanmadrid.persistencia.pojo.FmatfTTipoResidenciaExtran;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.servicios.CatalogosService;
import finanmadrid.persistencia.servicios.FilterService;

public class ProveedorRecursosPldAction extends SiafaBaseAction {
	private PldService pldManejador;
	private CatalogosService catalogosManejador;
	private AperturaMenuService aperturaMenuManejador; 
	private FilterService filterService;
	private DomiciliosService domiciliosManejador;
	
	
	@Override
	protected void ejecutarOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws ValidationException, FinanMadridException, Exception {
		ProveedorRecursosPldForm form = (ProveedorRecursosPldForm) baseForm;	
		
			if ("Guardar".equals(form.getOp())){
			
				FmatfTProveedorRecursos fmatfTProveedorRecursos = (FmatfTProveedorRecursos) siafaManejador.findUniqueByProperty("prospectoOperaciones.idProsOper", Parser.mkLong(form.getIdProsOper()), FmatfTProveedorRecursos.class);
				if(fmatfTProveedorRecursos == null){
					FmatfTProveedorRecursos proveedorRecursos = new FmatfTProveedorRecursos();
					proveedorRecursos.setCalle(form.getTxtCalle());
					proveedorRecursos.setCatCiudades(new CatCiudades(new Long(form.getCboCiudad())));
					proveedorRecursos.setCatEstados(new CatEstados(new Long(form.getCboEstado())));
					proveedorRecursos.setCatNacionalidades(new CatNacionalidades(new Long(form.getCboNacionalidad())));
					proveedorRecursos.setCatNacionalidades2(new CatNacionalidades(new Long(form.getComboPais()))); 
					proveedorRecursos.setCatTiposCalle(new CatTiposCalle(new Long(form.getCboCalle())));
					proveedorRecursos.setColonia(form.getCboColonia());
					proveedorRecursos.setCP(form.getTxtCP());
					proveedorRecursos.setEfirma(form.geteFirma().toString());
				    proveedorRecursos.setFmatfTCatTiposDomicilios(new FmatfTCatTiposDomicilios(new Long(form.getComboTipoDomicilio())));
					proveedorRecursos.setFmatfTTipoProveeRecursos(new FmatfTTipoProveeRecursos(form.getComboTipoProveedorRecursos()));
					proveedorRecursos.setMaterno(form.getMaterno());
					proveedorRecursos.setNo_ext(form.getTxtNoExt());
					proveedorRecursos.setNo_int(form.getTxtNoInt());
					proveedorRecursos.setNombre(form.getNombre());
					proveedorRecursos.setNumeroIdentifFiscal(form.getNumeroIdentificacionFiscal());
					proveedorRecursos.setOtrosTipoProveesor(form.getOtrosEspecificar());
					proveedorRecursos.setPaterno(form.getPaterno());
					proveedorRecursos.setProspectoOperaciones(new ProspectoOperaciones(new Long(form.getIdProsOper())));
					proveedorRecursos.setRfc(form.getRfc());
					proveedorRecursos.setFmatFtEmpleoInegi(new FmatFtEmpleoInegi(form.getCboEmpleoInegi()));
					proveedorRecursos.setFmatfTCatActividadEcoCnbv(new FmatfTCatActividadEcoCnbv(form.getCboActividadCnbv()));
					proveedorRecursos.setFmatfTCatParientesConPep(new FmatfTCatParientesConPep(form.getCboParientesPep()));
					proveedorRecursos.setFechaNacimiento(Parser.mkDate(form.getFechaNacimientoStr()));
					proveedorRecursos.setCurp(form.getCurpTerceros());
					proveedorRecursos.setIdGenero(form.getCboSexo());
					proveedorRecursos.setIdDocumentos(form.getCboDocumentos());
					proveedorRecursos.setArraigoAnios(form.getArraigoAnios());
					proveedorRecursos.setArraigoMeses(form.getArraigoMeses());
					proveedorRecursos.setTelefono(form.getTelefono());
					proveedorRecursos.setExtension(form.getExtension());
					proveedorRecursos.setLada(form.getLada());
					proveedorRecursos.setEmail(form.getEmail());
					
					
					siafaManejador.guardar(proveedorRecursos);
					form.setMensajeDatos("Se guardo Correctamente");
				}else{
					
					fmatfTProveedorRecursos.setCalle(form.getTxtCalle());
					fmatfTProveedorRecursos.setCatCiudades(new CatCiudades(new Long(form.getCboCiudad())));
					fmatfTProveedorRecursos.setCatEstados(new CatEstados(new Long(form.getCboEstado())));
					fmatfTProveedorRecursos.setCatNacionalidades(new CatNacionalidades(new Long(form.getCboNacionalidad())));
					fmatfTProveedorRecursos.setCatNacionalidades2(new CatNacionalidades(new Long(form.getComboPais()))); 
					fmatfTProveedorRecursos.setCatTiposCalle(new CatTiposCalle(new Long(form.getCboCalle())));
					fmatfTProveedorRecursos.setColonia(form.getCboColonia());
					fmatfTProveedorRecursos.setCP(form.getTxtCP());
					fmatfTProveedorRecursos.setEfirma(form.geteFirma().toString());
					fmatfTProveedorRecursos.setFmatfTCatTiposDomicilios(new FmatfTCatTiposDomicilios(new Long(form.getComboTipoDomicilio())));
					fmatfTProveedorRecursos.setFmatfTTipoProveeRecursos(new FmatfTTipoProveeRecursos(form.getComboTipoProveedorRecursos()));
					fmatfTProveedorRecursos.setMaterno(form.getMaterno());
					fmatfTProveedorRecursos.setNo_ext(form.getTxtNoExt());
					fmatfTProveedorRecursos.setNo_int(form.getTxtNoInt());
					fmatfTProveedorRecursos.setNombre(form.getNombre());
					fmatfTProveedorRecursos.setNumeroIdentifFiscal(form.getNumeroIdentificacionFiscal());
					fmatfTProveedorRecursos.setOtrosTipoProveesor(form.getOtrosEspecificar());
					fmatfTProveedorRecursos.setPaterno(form.getPaterno());
					//fmatfTProveedorRecursos.setProspectoOperaciones(new ProspectoOperaciones(new Long(form.getIdProsOper())));
					fmatfTProveedorRecursos.setRfc(form.getRfc());
					fmatfTProveedorRecursos.setFmatFtEmpleoInegi(new FmatFtEmpleoInegi(form.getCboEmpleoInegi()));
					fmatfTProveedorRecursos.setFmatfTCatActividadEcoCnbv(new FmatfTCatActividadEcoCnbv(form.getCboActividadCnbv()));
					fmatfTProveedorRecursos.setFmatfTCatParientesConPep(new FmatfTCatParientesConPep(form.getCboParientesPep()));
					fmatfTProveedorRecursos.setFechaNacimiento(Parser.mkDate(form.getFechaNacimientoStr()));
					fmatfTProveedorRecursos.setCurp(form.getCurpTerceros());
					fmatfTProveedorRecursos.setIdGenero(form.getCboSexo());
					fmatfTProveedorRecursos.setIdDocumentos(form.getCboDocumentos());
					fmatfTProveedorRecursos.setArraigoAnios(form.getArraigoAnios());
					fmatfTProveedorRecursos.setArraigoMeses(form.getArraigoMeses());
					fmatfTProveedorRecursos.setTelefono(form.getTelefono());
					fmatfTProveedorRecursos.setExtension(form.getExtension());
					fmatfTProveedorRecursos.setLada(form.getLada());
					fmatfTProveedorRecursos.setEmail(form.getEmail());
				
					siafaManejador.guardar(fmatfTProveedorRecursos);
					form.setMensajeDatos("Se Actualizo Correctamente");

				}
				
				
				if(SiafaConstantes.UNO_LONG.equals(new Long(form.getCboNacionalidad()))){
					FmatfTSoliciExtranjero fmatf=(FmatfTSoliciExtranjero) siafaManejador.findUniqueByProperties(FmatfTSoliciExtranjero.class, "prospectoOperaciones.idProsOper = ? and fisicas.idPersona is null and tipo_pep = ? ", new Long(form.getIdProsOper()),"TERCERO");
					if(fmatf != null){
						siafaManejador.eliminar(fmatf);
					}
				}else{
				
				Long Anios_residencia = ("".equals(form.getAnios_residencia())?null:new Long(form.getAnios_residencia()));
				Date Fecha_vencimi_forma_mig = ("".equals(form.getFecha_vencimi_forma_mig())?null:Parser.obtenerFormatoDiagonales(form.getFecha_vencimi_forma_mig()));
				Date Fecha_vencimi_pasap = ("".equals(form.getFecha_vencimi_pasap())?null:Parser.obtenerFormatoDiagonales(form.getFecha_vencimi_pasap()));
				Long Id_documento_migratorio = (form.getId_documento_migratorio() ==null?null:new Long(form.getId_documento_migratorio()));
				Long Id_tipo_residencia = (form.getId_tipo_residencia()==null?null:new Long(form.getId_tipo_residencia()));
				String Numero_docum_migratorio = ("".equals(form.getNumero_docum_migratorio())?null:form.getNumero_docum_migratorio());
				String Num_ident_fiscal = ("".equals(form.getNum_ident_fiscal())?null:form.getNum_ident_fiscal());
				String Num_pasaporte = ("".equals(form.getNum_pasaporte())?null:form.getNum_pasaporte());
				Long IdProsOper = new Long(form.getIdProsOper());
				Long Pais_que_asigna = form.getPais_que_asigna();
				String Residencia_en_pais = form.getResidencia_en_pais();
				
				FmatfTSoliciExtranjero fmatf=(FmatfTSoliciExtranjero) siafaManejador.findUniqueByProperties(FmatfTSoliciExtranjero.class, 
						"prospectoOperaciones.idProsOper = ? and fisicas.idPersona is null and tipo_pep = ? ", Parser.mkLong(form.getIdProsOper()),"TERCERO");
				if(fmatf != null){
					
					fmatf.setAniosResidencia(Anios_residencia);
					fmatf.setFechaVencimiFormaMig(Fecha_vencimi_forma_mig);
					fmatf.setFechaVencimiPasap(Fecha_vencimi_pasap);
					fmatf.setFmatfTDocumentoMigratorio(new FmatfTDocumentoMigratorio(Id_documento_migratorio));
					fmatf.setFmatfTTipoResidenciaExtran(new FmatfTTipoResidenciaExtran());
					fmatf.getFmatfTTipoResidenciaExtran().setIdTipoResidencia(Id_tipo_residencia);
					fmatf.setNumeroDocumMigratorio(Numero_docum_migratorio);
					fmatf.setNumIdentFiscal(Num_ident_fiscal);
					fmatf.setNumPasaporte(Num_pasaporte);
					fmatf.setProspectoOperaciones(new ProspectoOperaciones(IdProsOper));
					fmatf.setPaisQueAsigna(new CatNacionalidades(Pais_que_asigna));
					fmatf.setResidenciaEnPais(Residencia_en_pais);	
					fmatf.setFisicas(null);
					fmatf.setTipo_pep("TERCERO");
					siafaManejador.guardar(fmatf);
				}else{
					FmatfTSoliciExtranjero fmatfTSoliciExtranjero = new FmatfTSoliciExtranjero();
				
					if(Anios_residencia != null && Fecha_vencimi_pasap !=null && Id_documento_migratorio != null &&
							Id_tipo_residencia != null && Numero_docum_migratorio != null){

						fmatfTSoliciExtranjero.setAniosResidencia(Anios_residencia);
						fmatfTSoliciExtranjero.setFechaVencimiFormaMig(Fecha_vencimi_forma_mig);
						fmatfTSoliciExtranjero.setFechaVencimiPasap(Fecha_vencimi_pasap);
						fmatfTSoliciExtranjero.setFmatfTDocumentoMigratorio(new FmatfTDocumentoMigratorio(Id_documento_migratorio));
						fmatfTSoliciExtranjero.setFmatfTTipoResidenciaExtran(new FmatfTTipoResidenciaExtran());
						fmatfTSoliciExtranjero.getFmatfTTipoResidenciaExtran().setIdTipoResidencia(Id_tipo_residencia);
						fmatfTSoliciExtranjero.setNumeroDocumMigratorio(Numero_docum_migratorio);
						fmatfTSoliciExtranjero.setNumIdentFiscal(Num_ident_fiscal);
						fmatfTSoliciExtranjero.setNumPasaporte(Num_pasaporte);
						fmatfTSoliciExtranjero.setProspectoOperaciones(new ProspectoOperaciones(IdProsOper));
						fmatfTSoliciExtranjero.setPaisQueAsigna(new CatNacionalidades(Pais_que_asigna));
						fmatfTSoliciExtranjero.setResidenciaEnPais(Residencia_en_pais);	
						fmatfTSoliciExtranjero.setFisicas(null);
						fmatfTSoliciExtranjero.setTipo_pep("TERCERO");
						siafaManejador.guardar(fmatfTSoliciExtranjero);

					}
				}
				
				
				}
				
				
				
				
				
			}
		
	}

	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException, Exception {
		ProveedorRecursosPldForm forma = (ProveedorRecursosPldForm) baseForm;	

		construirMenus(forma, session, request);

		FmatfTProveedorRecursos fmatfTProveedorRecursos = (FmatfTProveedorRecursos) siafaManejador.findUniqueByProperty("prospectoOperaciones.idProsOper", Parser.mkLong(forma.getIdProsOper()), FmatfTProveedorRecursos.class);

		
		if(fmatfTProveedorRecursos!=null){
			forma.setTxtCalle(fmatfTProveedorRecursos.getCalle());
			forma.setCboCiudad(fmatfTProveedorRecursos.getCatCiudades().getCveCiudad());
			forma.setCboEstado(fmatfTProveedorRecursos.getCatEstados().getCveEstado().toString());
			forma.setCboNacionalidad(fmatfTProveedorRecursos.getCatNacionalidades().getCveNacionalidad().toString());
			forma.setComboPais(fmatfTProveedorRecursos.getCatNacionalidades2().getCveNacionalidad().toString());
			forma.setCboCalle(fmatfTProveedorRecursos.getCatTiposCalle().getCveTipoCalle().toString());
			forma.setCboColonia(fmatfTProveedorRecursos.getColonia());
			forma.setTxtCP(fmatfTProveedorRecursos.getCP());
			forma.seteFirma(fmatfTProveedorRecursos.getEfirma());
			forma.setComboTipoProveedorRecursos(fmatfTProveedorRecursos.getFmatfTTipoProveeRecursos().getIdTipoProveeRecu());
			forma.setMaterno(fmatfTProveedorRecursos.getMaterno());
			forma.setTxtNoExt(fmatfTProveedorRecursos.getNo_ext());
			forma.setTxtNoInt(fmatfTProveedorRecursos.getNo_int());
			forma.setNombre(fmatfTProveedorRecursos.getNombre());
			forma.setNumeroIdentificacionFiscal(fmatfTProveedorRecursos.getNumeroIdentifFiscal());
			forma.setOtrosEspecificar(fmatfTProveedorRecursos.getOtrosTipoProveesor());
			forma.setPaterno(fmatfTProveedorRecursos.getPaterno());
			forma.setRfc(fmatfTProveedorRecursos.getRfc());
			forma.setComboTipoDomicilio(fmatfTProveedorRecursos.getFmatfTCatTiposDomicilios().getIdTiposDomicilios().toString());
			if(fmatfTProveedorRecursos.getFmatFtEmpleoInegi()!= null) { 
				forma.setCboEmpleoInegi(fmatfTProveedorRecursos.getFmatFtEmpleoInegi().getIdEmpleoInegi());
			}
			if(fmatfTProveedorRecursos.getFmatfTCatActividadEcoCnbv()!= null) { 
				forma.setCboActividadCnbv(fmatfTProveedorRecursos.getFmatfTCatActividadEcoCnbv().getIdActividadEcoCnbv());
			}
			if(fmatfTProveedorRecursos.getFmatfTCatParientesConPep()!= null) { 
				forma.setCboParientesPep(fmatfTProveedorRecursos.getFmatfTCatParientesConPep().getIdParientesConPep());
			}
			if(fmatfTProveedorRecursos.getFechaNacimiento()!= null) { 
				forma.setFechaNacimientoStr(Parser.shDate(fmatfTProveedorRecursos.getFechaNacimiento()));
			}
			if(fmatfTProveedorRecursos.getCurp()!= null) { 
				forma.setCurpTerceros(fmatfTProveedorRecursos.getCurp());
			}
			if(fmatfTProveedorRecursos.getIdGenero()!= null) { 
				forma.setCboSexo(fmatfTProveedorRecursos.getIdGenero());
			}
			if(fmatfTProveedorRecursos.getIdDocumentos()!= null) { 
				forma.setCboDocumentos(fmatfTProveedorRecursos.getIdDocumentos());
			}
			if(fmatfTProveedorRecursos.getArraigoAnios()!= null) { 
				forma.setArraigoAnios(fmatfTProveedorRecursos.getArraigoAnios());
			}
			if(fmatfTProveedorRecursos.getArraigoMeses()!= null) { 
				forma.setArraigoMeses(fmatfTProveedorRecursos.getArraigoMeses());
			}
			if(fmatfTProveedorRecursos.getTelefono()!= null) { 
				forma.setTelefono(fmatfTProveedorRecursos.getTelefono());
			}
			if(fmatfTProveedorRecursos.getExtension()!= null) { 
				forma.setExtension(fmatfTProveedorRecursos.getExtension());
			}
			if(fmatfTProveedorRecursos.getLada()!= null) { 
				forma.setLada(fmatfTProveedorRecursos.getLada());
			}
			if(fmatfTProveedorRecursos.getEmail()!= null) { 
				forma.setEmail(fmatfTProveedorRecursos.getEmail());
			}
			
			
		}
		
		
		
		forma.setListaTipoProveedorRecursos( catalogosManejador.getCatalogoComoClaveDescripcion(FmatfTTipoProveeRecursos.class, "idTipoProveeRecu", "descripcion"));
		forma.setListaNacionalidad( catalogosManejador.getCatalogoComoClaveDescripcion(CatNacionalidades.class, "cveNacionalidad", "descripcion",Order.asc("cveNacionalidad"),false,"cveNacionalidad",247l,4l,13l,48l,184l));
		forma.setListaPais( catalogosManejador.getCatalogoComoClaveDescripcion(CatNacionalidades.class, "cveNacionalidad", "descripcion",Order.asc("cveNacionalidad"),false,"cveNacionalidad",247l,4l,13l,48l,184l));
		forma.setListaCalles(catalogosService.getCatalogoComoClaveDescripcion(CatTiposCalle.class,"cveTipoCalle","descripcion",Order.asc("descripcion")));
		forma.setListaTipoDomicilio(catalogosService.getCatalogoComoClaveDescripcion(FmatfTCatTiposDomicilios.class,"idTiposDomicilios","descripcion",Order.asc("descripcion")));
		
		if (Str.tieneValor(forma.getTxtCP())) {
			forma.setListEdo(domiciliosManejador.consultarCatalogoEstados(forma.getTxtCP()));
			forma.setListCd(domiciliosManejador.consultarCatalogoCiudades(forma.getTxtCP()));
			forma.setListCol(domiciliosManejador.consultarCatalogoColonias(forma.getTxtCP()));
		}	

		forma.setListaEmpleoInegi(catalogosService.getCatalogoComoClaveDescripcion(FmatFtEmpleoInegi.class, "idEmpleoInegi", "descripcion", Order.asc("descripcion")));
		forma.setListaActividadCnbv(catalogosService.getCatalogoComoClaveDescripcion(FmatfTCatActividadEcoCnbv.class, "idActividadEcoCnbv","descripcionActividad", Order.asc("descripcionActividad")));
		forma.setListaParientesPep(catalogosService.getCatalogoComoClaveDescripcion(FmatfTCatParientesConPep.class, "idParientesConPep", "descripcion", Order.asc("descripcion")));

		forma.setListNacioExtranjero(catalogosService.getCatalogoComoClaveDescripcion(CatNacionalidades.class,"cveNacionalidad","descripcion",Order.asc("cveNacionalidad"),false,"cveNacionalidad",247l,4l,13l,48l,184l));

		
		FmatfTSoliciExtranjero fmatfTSoliciExtranjero = (FmatfTSoliciExtranjero) siafaManejador.findUniqueByProperties(FmatfTSoliciExtranjero.class, "prospectoOperaciones.idProsOper = ? and fisicas.idPersona is null and tipo_pep = ? ", new Long(forma.getIdProsOper()),"TERCERO");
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

	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException, Exception {

		
		
	}

	
	private void construirMenus(ProveedorRecursosPldForm forma, HttpSession session, HttpServletRequest request) throws FinanMadridException {
//		if (session.getAttribute("idProsOper") != null) {
//			forma.setIdProsOper((String) session.getAttribute("idProsOper"));
//		} 

		VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) siafaManejador.findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ? ", Parser.mkLong(forma.getIdProsOper()));
		session.setAttribute("menuPrincipal", aperturaMenuManejador.menuPrincipal(Parser.mkLong(forma.getIdProsOper()), vwClientesProspecto.getIdPersona(), "datoGenerales", request.getContextPath(), TipoPersona.FISICA.getId().toString()));
		session.setAttribute("subMenu", aperturaMenuManejador.subMenuFisica(Parser.mkLong(forma.getIdProsOper()), vwClientesProspecto.getIdPersona(), request.getContextPath(), "datoGenerales"));
	}
	
	@SuppressWarnings("unused")
	private void obtenerParametrosDelContexto(ProveedorRecursosPldForm pldCargaSolicitudForm, HttpSession session){
//		if (session.getAttribute("idProsOper") != null) {
//			pldCargaSolicitudForm.setIdProsOper((String) session.getAttribute("idProsOper"));
//		} 
	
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
