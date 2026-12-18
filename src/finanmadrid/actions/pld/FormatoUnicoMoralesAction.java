package finanmadrid.actions.pld;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.hibernate.criterion.Order;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.apertura.AperturaMenuService;
import finanmadrid.dominio.domicilios.DomiciliosService;
import finanmadrid.dominio.pld.PldService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.pld.FormatoUnicoMoralesForm;
import finanmadrid.forms.pld.ProveedorRecursosPldForm;
import finanmadrid.persistencia.DAO.CpDAO;
import finanmadrid.persistencia.pojo.CatCiudades;
import finanmadrid.persistencia.pojo.CatDocumentos;
import finanmadrid.persistencia.pojo.CatDocumentosId;
import finanmadrid.persistencia.pojo.CatEstados;
import finanmadrid.persistencia.pojo.CatNacionalidades;
import finanmadrid.persistencia.pojo.CatParentescos;
import finanmadrid.persistencia.pojo.CatPersonas;
import finanmadrid.persistencia.pojo.CatTipoDocumentos;
import finanmadrid.persistencia.pojo.CatTiposCalle;
import finanmadrid.persistencia.pojo.Fisicas;
import finanmadrid.persistencia.pojo.FmatfTCatTiposDomicilios;
import finanmadrid.persistencia.pojo.FmatfTDocumentoMigratorio;
import finanmadrid.persistencia.pojo.FmatfTFormatoUnicoMoral;
import finanmadrid.persistencia.pojo.FmatfTSoliciExtranjero;
import finanmadrid.persistencia.pojo.FmatfTTipoResidenciaExtran;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.servicios.CatalogosService;
import finanmadrid.persistencia.servicios.FilterService;

public class FormatoUnicoMoralesAction extends SiafaBaseAction {
	private PldService pldManejador;
	private CatalogosService catalogosManejador;
	private AperturaMenuService aperturaMenuManejador; 
	private FilterService filterService;
	private DomiciliosService domiciliosManejador;
	
	@Override
	protected void ejecutarOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws ValidationException, FinanMadridException, Exception {
		FormatoUnicoMoralesForm form = (FormatoUnicoMoralesForm) baseForm;	
		
		Long idPersona = form.getIdPersona();
		
		if ("Guardar".equals(form.getOp())){
			
			FmatfTFormatoUnicoMoral fmatfTPeps = 
				(FmatfTFormatoUnicoMoral) siafaManejador.findUniqueByProperties(FmatfTFormatoUnicoMoral.class, "fisicas.idPersona = ? and prospectoOperaciones.idProsOper = ? ",form.getIdPersona() ,new Long(form.getIdProsOper()));

				if(fmatfTPeps == null){
					FmatfTFormatoUnicoMoral FmatfTPeps = new FmatfTFormatoUnicoMoral();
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
					FmatfTPeps.setFisicas(new Fisicas(idPersona));
					siafaManejador.guardar(FmatfTPeps);
					form.setMensajeDatos("Se Guardo Correctamente todos los datos del formulario");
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
					fmatfTPeps.setFisicas(new Fisicas(idPersona));

					siafaManejador.guardar(fmatfTPeps);
					form.setMensajeDatos("Se Actualizo Correctamente todos los datos del formulario...");
				}

				if("33".equals(form.getCboEstadoNacimiento())){
					FmatfTSoliciExtranjero fmatf=(FmatfTSoliciExtranjero) siafaManejador.findUniqueByProperties
					(FmatfTSoliciExtranjero.class, "prospectoOperaciones.idProsOper = ? and fisicas.idPersona = ? and tipo_pep = ?", 
							Parser.mkLong(form.getIdProsOper()), form.getIdPersona(),"ACCIONISTA");
					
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
									fmatf.setFisicas(new Fisicas((form.getIdPersona()==null?form.getIdPersona():form.getIdPersona())));
									fmatf.setTipo_pep("ACCIONISTA");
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
								fmatfTSoliciExtranjero.setFisicas(new Fisicas(form.getIdPersona()));
								fmatfTSoliciExtranjero.setTipo_pep("ACCIONISTA");
								siafaManejador.guardar(fmatfTSoliciExtranjero);
							}
						}					
				}


			}
	}

	
	public String getColDescPuente(String colonia)
	{
		if(colonia==null)
			return "";
		try{
			return (new CpDAO()).findByIdPuente(new Long(colonia)).getAsenta();
		}catch(Exception e){
			return colonia;	
		}
	}
	
	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException, Exception {

		

		FormatoUnicoMoralesForm forma = (FormatoUnicoMoralesForm) baseForm;	
			
			
			FmatfTFormatoUnicoMoral fmatfTFormatoUnicoMoral = 
				(FmatfTFormatoUnicoMoral) siafaManejador.findUniqueByProperties(FmatfTFormatoUnicoMoral.class, "fisicas.idPersona = ? and prospectoOperaciones.idProsOper = ? ",forma.getIdPersona() ,new Long(forma.getIdProsOper()));
			if(fmatfTFormatoUnicoMoral != null){
				if(fmatfTFormatoUnicoMoral!= null){
					if(new Long(33L).equals(fmatfTFormatoUnicoMoral.getCatEstados2().getCveEstado())){
						FmatfTSoliciExtranjero fmatfTSoliciExtranjero = (FmatfTSoliciExtranjero) siafaManejador.findUniqueByProperties(FmatfTSoliciExtranjero.class, "prospectoOperaciones.idProsOper = ? and fisicas.idPersona = ? and tipo_pep = ? ", new Long(forma.getIdProsOper()),forma.getIdPersona(),"ACCIONISTA");

						if(fmatfTSoliciExtranjero!=null){
							forma.setNum_ident_fiscal(fmatfTSoliciExtranjero.getNumIdentFiscal());
							forma.setPais_que_asigna(fmatfTSoliciExtranjero.getPaisQueAsigna().getCveNacionalidad());
							forma.setNum_pasaporte(fmatfTSoliciExtranjero.getNumPasaporte());
							forma.setFecha_vencimi_pasap(Parser.shDate(fmatfTSoliciExtranjero.getFechaVencimiPasap()));
							forma.setResidencia_en_pais(fmatfTSoliciExtranjero.getResidenciaEnPais());
							forma.setId_tipo_residencia(fmatfTSoliciExtranjero.getFmatfTTipoResidenciaExtran().getIdTipoResidencia());
							forma.setAnios_residencia((fmatfTSoliciExtranjero.getAniosResidencia()==null?"":fmatfTSoliciExtranjero.getAniosResidencia().toString()));
							forma.setId_documento_migratorio(fmatfTSoliciExtranjero.getFmatfTDocumentoMigratorio().getIdDocumentoMigratorio());
							forma.setNumero_docum_migratorio(fmatfTSoliciExtranjero.getNumeroDocumMigratorio());
							forma.setFecha_vencimi_forma_mig(Parser.shDate(fmatfTSoliciExtranjero.getFechaVencimiFormaMig()));
						}				
					}
				}
				if(fmatfTFormatoUnicoMoral!=null){
					forma.setTxtCalle(fmatfTFormatoUnicoMoral.getCalle());
					forma.setCboCiudad(fmatfTFormatoUnicoMoral.getCatCiudades().getCveCiudad().toString());
					forma.setCboEstado(fmatfTFormatoUnicoMoral.getCatEstados().getCveEstado().toString());
					forma.setCboEstadoNacimiento(fmatfTFormatoUnicoMoral.getCatEstados2().getCveEstado().toString());
					forma.setCboNacionalidad(fmatfTFormatoUnicoMoral.getCatNacionalidades().getCveNacionalidad().toString());
					forma.setComboPais(fmatfTFormatoUnicoMoral.getCatNacionalidades2().getCveNacionalidad().toString());
					forma.setComboTipoCalle(fmatfTFormatoUnicoMoral.getCatTiposCalle().getCveTipoCalle().toString());
					forma.setCboColonia(fmatfTFormatoUnicoMoral.getColonia());
					if(fmatfTFormatoUnicoMoral.getColonia()!= null){
						forma.setMensajeColonia(getColDescPuente(fmatfTFormatoUnicoMoral.getColonia()));
					}
					forma.setTxtCP(fmatfTFormatoUnicoMoral.getCP());
					forma.setEfirma(fmatfTFormatoUnicoMoral.getEfirma());
					forma.setComboTipoDomicilio(fmatfTFormatoUnicoMoral.getFmatfTCatTiposDomicilios().getIdTiposDomicilios().toString());
					forma.setCurp(fmatfTFormatoUnicoMoral.getCurp());
					forma.setMaterno(fmatfTFormatoUnicoMoral.getMaterno());
					forma.setTxtNoExt(fmatfTFormatoUnicoMoral.getNo_ext());
					forma.setTxtNoInt(fmatfTFormatoUnicoMoral.getNo_int());
					forma.setNombre(fmatfTFormatoUnicoMoral.getNombre());
					forma.setGenero(fmatfTFormatoUnicoMoral.getGenero());
					forma.setFechaNacimiento(Parser.shDate(fmatfTFormatoUnicoMoral.getFechaNacimiento()));
					forma.setPaterno(fmatfTFormatoUnicoMoral.getPaterno());
					forma.setIdProsOper(fmatfTFormatoUnicoMoral.getProspectoOperaciones().getIdProsOper().toString());
					forma.setRfc(fmatfTFormatoUnicoMoral.getRfc());
					forma.setIdentificacionNumero(fmatfTFormatoUnicoMoral.getIdentifiNumero());
					forma.setIdentificacionTipo((fmatfTFormatoUnicoMoral.getCatDocumentos()==null?"":fmatfTFormatoUnicoMoral.getCatDocumentos().getId().getIdDocumento().toString()));
					forma.setIdentificacionVencimiento(Parser.shDate(fmatfTFormatoUnicoMoral.getIdentifiVencimiento()));
					//forma.setComboParentesco(fmatfTPeps.getCatParentescos().getCveParentesco().toString());
					forma.setActividad(fmatfTFormatoUnicoMoral.getActividad());
					forma.setAntiguedad(fmatfTFormatoUnicoMoral.getAntiguedadVivienda().toString());
					forma.setComboTipoDomicilio(fmatfTFormatoUnicoMoral.getFmatfTCatTiposDomicilios().getIdTiposDomicilios().toString());
					forma.setTelefono_celular(fmatfTFormatoUnicoMoral.getTelefonoCelular());
					forma.setTelefono_domicilio(fmatfTFormatoUnicoMoral.getTelefonoDomicilio());
					forma.setTelefono_trabajo(fmatfTFormatoUnicoMoral.getTelefonoTrabajo());
					forma.setTelefono_trabajo_ext(fmatfTFormatoUnicoMoral.getTelefonoTrabajoExt());
					forma.setEmail_personal(fmatfTFormatoUnicoMoral.getEmailPersonal());
					forma.setEmail_trabajo(fmatfTFormatoUnicoMoral.getEmailTrabajo());
				}
			
			
		}
		
		forma.setListaNacionalidad( catalogosManejador.getCatalogoComoClaveDescripcion(CatNacionalidades.class, "cveNacionalidad", "descripcion"));
		forma.setListaPais( catalogosManejador.getCatalogoComoClaveDescripcion(CatNacionalidades.class, "cveNacionalidad", "descripcion"));
		forma.setListaTipoCalle(catalogosService.getCatalogoComoClaveDescripcion(CatTiposCalle.class,"cveTipoCalle","descripcion",Order.asc("descripcion")));
		forma.setListaTipoDomicilio(catalogosService.getCatalogoComoClaveDescripcion(FmatfTCatTiposDomicilios.class,"idTiposDomicilios","descripcion",Order.asc("descripcion")));
		forma.setListaParentesco(catalogosService.getCatalogoComoClaveDescripcion(CatParentescos.class,"cveParentesco","descripcion",Order.asc("descripcion")));
		forma.setListEdoNacimiento(catalogosService.getCatalogoComoClaveDescripcion(CatEstados.class,"cveEstado","descripcion",Order.asc("descripcion")));
		forma.setListDocumentos(catalogosService.getCatalogoComoClaveDescripcion(CatDocumentos.class,"id.idDocumento","descripcion",Order.desc("descripcion"), true, "id.catTipoDocumentos.tipoDocumento",3L));
	
		forma.setListEdo(domiciliosManejador.consultarCatalogoEstados(forma.getTxtCP()));
		forma.setListCd(domiciliosManejador.consultarCatalogoCiudades(forma.getTxtCP()));
		forma.setListCol(domiciliosManejador.consultarCatalogoColonias(forma.getTxtCP()));

		forma.setListNacioExtranjero(catalogosService.getCatalogoComoClaveDescripcion(CatNacionalidades.class,"cveNacionalidad","descripcion",Order.asc("cveNacionalidad"),false,"cveNacionalidad",247l,4l,13l,48l,184l));
	
	System.out.println("");	
	}

	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException, Exception {
		
		FormatoUnicoMoralesForm forma = (FormatoUnicoMoralesForm) baseForm;	
		construirMenus(forma, session, request);
	}

	
	private void construirMenus(FormatoUnicoMoralesForm forma, HttpSession session, HttpServletRequest request) throws FinanMadridException {

//		VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) siafaManejador.findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ? ", Parser.mkLong(forma.getIdProsOper()));
//		session.setAttribute("menuPrincipal", aperturaMenuManejador.menuPrincipal(Parser.mkLong(forma.getIdProsOper()), vwClientesProspecto.getIdPersona(), "datoGenerales", request.getContextPath(), TipoPersona.FISICA.getId().toString()));
//		session.setAttribute("subMenu", aperturaMenuManejador.subMenuFisica(Parser.mkLong(forma.getIdProsOper()), vwClientesProspecto.getIdPersona(), request.getContextPath(), "datoGenerales"));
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
