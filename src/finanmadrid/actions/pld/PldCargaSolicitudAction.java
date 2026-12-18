package finanmadrid.actions.pld;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.logger.RegistroTiempos;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.EstatusOperacion;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.apertura.AperturaMenuService;
import finanmadrid.dominio.pld.PldService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.pld.PldCargaSolicitudForm;
import finanmadrid.persistencia.pojo.FmatFtPuestoExtranjeroPepBuc;
import finanmadrid.persistencia.pojo.FmatFtPuestoPepBuc;
import finanmadrid.persistencia.pojo.FmatfTCatParientesConPep;
import finanmadrid.persistencia.pojo.FmatfTPldApertura;
import finanmadrid.persistencia.pojo.FmatfTPldOrigenRecurso;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.servicios.CatalogosService;
import finanmadrid.persistencia.servicios.FilterService;

public class PldCargaSolicitudAction extends SiafaBaseAction {
	private static Log log = LogFactory.getLog(PldCargaSolicitudAction.class);
	private PldService pldManejador;
	private CatalogosService catalogosManejador;
	private AperturaMenuService aperturaMenuManejador; 
	@SuppressWarnings("unused")
	private FilterService filterService;

	@SuppressWarnings("unchecked")
	@Override
	protected void ejecutarOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws ValidationException, FinanMadridException, Exception {
		PldCargaSolicitudForm form = (PldCargaSolicitudForm) baseForm;	
		log.info("Usuario:"+form.getUser().getUsuario()+" - Ingreso a Pantalla de Pld Apertura...");		

	    if ("Guardar".equals(form.getOp())){
				
				if("SI".equals(form.getCombopolitiExpSocio_SI_NO()) && ("".equals(form.getNombreRels())  
						||  "".equals(form.getPaternoRels()) 
						||  "".equals(form.getMaternoRels()) 
						||  SiafaConstantes.CERO_LONG.equals(form.getCboParientesPep()) 
						||  SiafaConstantes.CERO_LONG.equals(form.getCboPuestoPep()) ) ){
					{
										form.setMensajeValidacionCamposPld("Al seleccionar SI en la RELACION con pep debes ingresar nombres, parentesco y puesto ...");
								return;
					}
				}
					
				
				
				if("OTROS_INSTRUMENTOS".equals(form.getComboEfectivoOtros()) && "".equals(form.getTipoManejoEfectivo()) ){
					form.setMensajeValidacionCamposPld("Ingresa Especificación para Otros Instrumentos...");
					return;
				}

				
				if("OTROS_INSTRUMENTOS".equals(form.getComboEfectivoOtros()) && "".equals(form.getTipoManejoEfectivo()) ){
					form.setMensajeValidacionCamposPld("Ingresa Especificación para Otros Instrumentos...");
					return;
				}
				if("PROPIEDAD_DE_TERCEROS".equals(form.getComboPropiedadClientesTerceros())){
					
					if("".equals(form.getRecursoDestinatario()) ||
							"".equals(form.getRelacionClienteTercero()) ||
							"".equals(form.getRazonTercero()) ||
							"".equals(form.getAportacionUnicaTercero())){
						form.setMensajeValidacionCamposPld("Ingresa Especificación del porque de este modo de operar en PROPIEDAD_DE_TERCEROS en sus 4 campos...");
						return;						
					}
				}	
				if("SI".equals(form.getCombopolitiExpTitular_SI_NO()) && ("".equals(form.getClientePoliExpuesto()) || "".equals(form.getEntidad())) ){
					form.setMensajeValidacionCamposPld("indicar puesto y entidad...");
					return;
				}
				
//				if("SI".equals(form.getCombopolitiExpSocio_SI_NO()) && "".equals(form.getNombreAsociaExpuesto()) && "".equals(form.getCargoAsociaExpuesto()) ){
//					form.setMensajeValidacionCamposPld("en caso de ser afirmativo, coloque nombre y cargo de la persona ...");
//					return;
//				}
				
				
				List<Prospecto> prospectoAvalesList = (List<Prospecto>) siafaManejador.findByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 2 and id.catAccesorios.tipoAccesorio in (4,9) and statusActivo = 'S' ", new Long(form.getIdProsOper()));
				if(!prospectoAvalesList.isEmpty()){
					if("SI".equals(form.getCombopolitiExpAval_SI_NO()) && "".equals(form.getAvalPoliExpuesto()) ){
						form.setMensajeValidacionCamposPld("AVAL: en caso de ser afirmativo, indicar puesto o razon por lo cuál tiene tal carácter ...");
						return;
					}
					if("SI".equals(form.getCombopolitiExpSocio_aval_SI_NO()) && "".equals(form.getNombreAsociaExpuestoAval()) && "".equals(form.getCargoAsociaExpuestoAval()) ){
						form.setMensajeValidacionCamposPld("AVAL: en caso de ser afirmativo, coloque nombre y cargo de la persona ...");
						return;
					}					
				}
				
				form.setMensajeValidacionCamposPld("El sistema ha guardado la información en Pld Apertura...");

				
				RegistroTiempos tiempo = new RegistroTiempos("PLD_APERTURA","GUARDAR");
				tiempo.start();

				pldManejador.guardarPldApertura(
						form.getComboOrigenRecursosTitular(),
						form.getTipoManejoEfectivo(),
				        form.getRecursoDestinatario(),
						
				        form.getRelacionClienteTercero(),
						form.getRazonTercero(),
						form.getAportacionUnicaTercero(),
						
						form.getClientePoliExpuesto(),
						form.getNombreAsociaExpuesto(),
						
						form.getComboOrigenRecursosAval(),
						form.getAvalPoliExpuesto(),
						form.getNombreAsociaExpuestoAval(),
						
						Parser.mkLong(form.getIdProsOper()),
						
						
						form.getCombopolitiExpTitular_SI_NO(),
						form.getCombopolitiExpSocio_SI_NO(),
						form.getCombopolitiExpAval_SI_NO(),
						form.getCombopolitiExpSocio_aval_SI_NO(),
						
						form.getComboEfectivoOtros(),
						form.getComboPropiedadClientesTerceros(),
						
						form.getCargoAsociaExpuesto(),
						form.getCargoAsociaExpuestoAval(),
						form.getEntidad(),
						
						form.getNombreRels(),
						form.getPaternoRels(),
						form.getMaternoRels(),
						form.getCboParientesPep(),
						form.getCboPuestoPepExtranjero(),
						form.getRelacionExtranjeroRels(),
						form.getCboPuestoPep()
						);
				
				tiempo.detener();
				tiempo.imprimir();

				
				
				
			}

	}
	
	@SuppressWarnings("unchecked")
	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException, Exception {
		PldCargaSolicitudForm form = (PldCargaSolicitudForm) baseForm;	
			
			List<FmatfTPldApertura> fmatfTPldAperturaLista =(List<FmatfTPldApertura>)siafaManejador.findByProperties(FmatfTPldApertura.class , "prospectoOperaciones.idProsOper = ?  ", new Long(form.getIdProsOper()));
			if(!fmatfTPldAperturaLista.isEmpty()){
				for (FmatfTPldApertura element : fmatfTPldAperturaLista) {
					form.setComboOrigenRecursosTitular(element.getFmatfTPldOrigenRecurso().getIdOrigenRecursos());
					form.setTipoManejoEfectivo(element.getTipoManejoEfectivo());
					form.setRecursoDestinatario(element.getRecursoDestinatario());
					
					form.setRelacionClienteTercero(element.getRelacionClenteTercero());
					form.setRazonTercero(element.getRazonTercero());
					form.setAportacionUnicaTercero(element.getAportacionUnicaTercero());
					
					form.setClientePoliExpuesto((element.getClientePoliticamenteExpuesto())); 
					//form.setNombreAsociaExpuesto((element.getNombreAsociadoPoliticExp()));
					
					form.setComboOrigenRecursosAval((element.getFmatfTPldOrigenRecursoAval()==null?0L:element.getFmatfTPldOrigenRecursoAval().getIdOrigenRecursos()));
					form.setAvalPoliExpuesto(element.getAsociadoPoliticamenteExpuestoAval());
					form.setNombreAsociaExpuestoAval(element.getNombreAsociadoPoliticExpAval());
					
					
					form.setCombopolitiExpTitular_SI_NO(element.getPolitiExpTitularSINO());
					form.setCombopolitiExpSocio_SI_NO(element.getPolitiExpSocioSINO());
					form.setCombopolitiExpAval_SI_NO(element.getPolitiExpAvalSINO());
					form.setCombopolitiExpSocio_aval_SI_NO(element.getPolitiExpSocioAvalSINO());
					
					form.setComboEfectivoOtros(element.getEfectivoOtros());
					form.setComboPropiedadClientesTerceros(element.getPropiedadClientesTerceros());
					
					//form.setCargoAsociaExpuesto(element.getCargoAsociaExpuesto());
					form.setCargoAsociaExpuestoAval(element.getCargoAsociaExpuestoAval());
					
					form.setEntidad(element.getEntidad());
					
					form.setNombreRels(element.getNombreRels());
					form.setPaternoRels(element.getPaternoRels());
					form.setMaternoRels(element.getMaternoRels());
					form.setCboParientesPep(element.getIdParientesPepRel());
					form.setCboPuestoPepExtranjero(element.getIdPuestopepExtranjeroRel());
					form.setRelacionExtranjeroRels(element.getRelacionExtranjero());
					form.setCboPuestoPep(element.getIdPuestoPep());
					
				}
			}
		
		if(!fmatfTPldAperturaLista.isEmpty()){
			for (FmatfTPldApertura element : fmatfTPldAperturaLista) {
				form.setNombreRels(element.getNombreRels());
				form.setPaternoRels(element.getPaternoRels());
				form.setMaternoRels(element.getMaternoRels());
				form.setCboParientesPep(element.getIdParientesPepRel());
				form.setCboPuestoPep(element.getIdPuestoPep());
				
				form.setCboPuestoPepExtranjero(element.getIdPuestopepExtranjeroRel());
				form.setRelacionExtranjeroRels(element.getRelacionExtranjero());
			}
		}
		
		form.setOcultaGuardar("ACTIVO");
		ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) siafaManejador.findUniqueByProperty("idProsOper", Parser.mkLong(form.getIdProsOper()), ProspectoOperaciones.class);
		if(prospectoOperaciones!=null){
			if(prospectoOperaciones.getCatStatusOperacion()!=null){
				if(prospectoOperaciones.getCatStatusOperacion().getCveStatus() != null){
						if( EstatusOperacion.VIGENTE.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus())
						    || EstatusOperacion.VENCIDO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus()) 		
						    || EstatusOperacion.REESTRUCTURADO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus()) 
						    || EstatusOperacion.VEHICULO_RETIRADO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus()) 
						    || EstatusOperacion.TERMINADO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus()) 
						    || EstatusOperacion.SINIESTRO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus()) 
						    || EstatusOperacion.LIQUIDADO_POR_SINIESTRO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus()) 
						    || EstatusOperacion.LIQUIDADO_POR_REFINANCIAMIENTO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus()) 
						    || EstatusOperacion.LIQUIDADO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus()) 
						    || EstatusOperacion.JURIDICO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus()) 
						    || EstatusOperacion.FALLIDO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus()) 
						    || EstatusOperacion.ANULADO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus()) 
						){
							form.setOcultaGuardar("INACTIVO");
						}
				}
			}
		}
		
		construirMenus(form, session, request);

	}

	@SuppressWarnings("unchecked")
	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException, Exception {
		PldCargaSolicitudForm form = (PldCargaSolicitudForm) baseForm;	
		form.setListaOrigenRecursos( catalogosManejador.getCatalogoComoClaveDescripcion(FmatfTPldOrigenRecurso.class, "idOrigenRecursos", "descripcion"));
		
		List<FmatfTPldApertura> fmatfTPldAperturaLista =(List<FmatfTPldApertura>)
		siafaManejador.findByProperties(FmatfTPldApertura.class , "prospectoOperaciones.idProsOper = ?  ", new Long(form.getIdProsOper()));

		form.setListaParientesPep(catalogosManejador.getCatalogoComoClaveDescripcion(FmatfTCatParientesConPep.class, "idParientesConPep", "descripcion"));
		form.setListaPuestoPepExtranjero(catalogosManejador.getCatalogoComoClaveDescripcion(FmatFtPuestoExtranjeroPepBuc.class, "idPuestoExtranjeroPepBuc", "descripcion"));
		form.setListaPuestoPep(catalogosManejador.getCatalogoComoClaveDescripcion(FmatFtPuestoPepBuc.class, "idPuestoPepBuc", "descripcion"));
				
		
		if(fmatfTPldAperturaLista.isEmpty()){
			form.setMensajeValidacionCamposPld("1.- INGRESA LOS DATOS Y GUARDA CON EL BOTON <<GUARDAR>>; CUANDO GUARDES ESTA LEYENDA DESAPARECERA");	
		}
	}

	
	private void construirMenus(PldCargaSolicitudForm forma, HttpSession session, HttpServletRequest request) throws FinanMadridException {
//		if (session.getAttribute("idProsOper") != null) {
//			forma.setIdProsOper((String) session.getAttribute("idProsOper"));
//		} 
		if(forma.getIdProsOper() != null){
			if(!"".equals(forma.getIdProsOper())){
				VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) siafaManejador.findUniqueByProperty("id.idProsOper", Parser.mkLong(forma.getIdProsOper()), VwClientesProspecto.class);
				session.setAttribute("menuPrincipal", aperturaMenuManejador.menuPrincipal(Parser.mkLong(forma.getIdProsOper()), vwClientesProspecto.getIdPersona(), "datoGenerales", request.getContextPath(), TipoPersona.FISICA.getId().toString()));
				session.setAttribute("subMenu", aperturaMenuManejador.subMenuFisica(Parser.mkLong(forma.getIdProsOper()), vwClientesProspecto.getIdPersona(), request.getContextPath(), "datoGenerales"));
			}
		}
	}
	
	@SuppressWarnings("unused")
	private void obtenerParametrosDelContexto(PldCargaSolicitudForm pldCargaSolicitudForm, HttpSession session){
		if (session.getAttribute("idProsOper") != null) {
			pldCargaSolicitudForm.setIdProsOper((String) session.getAttribute("idProsOper"));
		} 
	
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
	
	
}
