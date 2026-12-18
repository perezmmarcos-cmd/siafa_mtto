package finanmadrid.actions.pld;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.hibernate.criterion.Order;

import finanmadrid.actions.SiafaAction;
import finanmadrid.beans.pld.ConsultaAltoRiesgoPldBean;
import finanmadrid.constantes.SiafaConstantes.EstatusOperacion;
import finanmadrid.dominio.pld.PldService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.forms.pld.ConsultaAltoRiesgoPldForm;
import finanmadrid.persistencia.pojo.CatStatusOperacion;

public class ClientesAltoRiesgoPldAction extends SiafaAction {
	private static Log log = LogFactory.getLog(ClientesAltoRiesgoPldAction.class);
	private PldService pldManejador;

	/**
	 * inicia la carga de la pantalla consulta pld
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws FinanMadridException
	 */
	public ActionForward init(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ConsultaAltoRiesgoPldForm forma=(ConsultaAltoRiesgoPldForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": Ingresando a Pantalla de Consulta PLD..");
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("Al Ingresar a la pantalla ConsultaPldAction, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
			cargarCombos(forma);
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
	public ActionForward validacion(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ConsultaAltoRiesgoPldForm forma=(ConsultaAltoRiesgoPldForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": Ingresando a Pantalla de Consulta PLD..");
			forma.setForward("VALIDACION");
		} catch (Exception e) {
			log.error("Al Ingresar a la pantalla ConsultaPldAction, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
			cargarCombos(forma);
		} 
		return mapping.findForward(forma.getForward());
	}
	
//	/**
//	 * genera un reporte en excel para la pantalla consulta pld
//	 * @param mapping
//	 * @param form
//	 * @param request
//	 * @param response
//	 * @return
//	 * @throws FinanMadridException
//	 */
//	public ActionForward exportar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
//		try {
//			log.info(obtenerUsuario(request.getSession()).getUsuario() +": exportando XLS en Pantalla de Consulta PLD..");
//			ConsultaAltoRiesgoPldForm forma=(ConsultaAltoRiesgoPldForm)form;
//			if(forma.getIdProsOper() == null){
//				convierteContratoEnSolicitud(forma);
//			}
//			ConsultaPldXLS xls = new ConsultaPldXLS(pldManejador.consultaAvalesTitulares(cargarBean(forma)));
//			try {
//				xls.generarExcel(request, response, "", "", "Reporte Consulta PLD");
//			}catch (Exception e) {
//				log.error("Al exportar XLS en la pantalla ConsultaPldAction, " + e.getMessage());			
//				SiafaHandlerException.handler(e,forma);
//				saveErrors(request,forma.getErrores());
//			}finally {
//				cargarCombos(forma);
//			} 		
//			return null;
//		} catch (Exception e) {
//			throw new FinanMadridException(e, "error.general", "Error en exportar.");
//		}
//	}
	
	/**
	 * consulta la informacion de avales y titulares de la pantalla 'consulta pld'
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws FinanMadridException
	 */
	public ActionForward consultar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ConsultaAltoRiesgoPldForm forma=(ConsultaAltoRiesgoPldForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": obtener pantalla de Consulta PLD..");
			forma.setForward("exito");
			forma.setListaGrid(pldManejador.consultaAltoRiesgo(cargarBean(forma)));
			}catch (Exception e){
				log.error("Al consultar titulares y avales pantalla ConsultaPldAction, " + e.getMessage());			
				SiafaHandlerException.handler(e,forma);
				saveErrors(request,forma.getErrores());
			}finally {
				cargarCombos(forma);
			} 
		return mapping.findForward(forma.getForward());
	}

	/**
	 * Consulta el dictamen del contrato seleccionado
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws FinanMadridException
	 */
	public ActionForward mostrar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ConsultaAltoRiesgoPldForm forma=(ConsultaAltoRiesgoPldForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": obtener pantalla de Mostrar Dictamen...");
			forma.setForward("mostrar");
			log.info("Dictamen: "+forma.getDictamen());
			}catch (Exception e){
				log.error("Al consultar dictamen, " + e.getMessage());			
				SiafaHandlerException.handler(e,forma);
				saveErrors(request,forma.getErrores());
			}finally {
				cargarCombos(forma);
			} 
		return mapping.findForward(forma.getForward());
	}
	
	/**
	 * 
	 * @param forma
	 * @throws FinanMadridException
	 */
	// FIXME: con nueva arquitectura
	@SuppressWarnings("unchecked")
	public void cargarCombos(ConsultaAltoRiesgoPldForm forma)throws FinanMadridException{
		try {
			
			//forma.setListaOrganizaComboClasi((getCatalogosService().getCatalogoComoClaveDescripcion(FmatfTcatClasificacionRies.class, "idClasificacion", "descripcion",Order.asc("idClasificacion"))));

			
//			forma.getOperadoresList().add(new NombreValor("  --- Seleccionar ---  ", " "));
//			forma.getOperadoresList().addAll((List<NombreValor>) getFilterService().findByHqlFilter(new OperadoresConAtribucionesActivosHqlFilter()));
			forma.getEstatusList().add(new CatStatusOperacion(null, "  --- Seleccionar ---  "));
			forma.getEstatusList().addAll(
					(List<CatStatusOperacion>) getCatalogosService().findCatalog(CatStatusOperacion.class, Order.asc("descripcion"), false, "cveStatus", EstatusOperacion.PARCIAL.getClave()));
			//forma.getOficinasList().add(new NombreValor("  --- Seleccionar ---  ", ""));
			//forma.getOficinasList().addAll(getCatalogosService().getCatalogoComoNombreValor(CatNivel1.class, "cveNivel1", "descripcion", Order.asc("descripcion")));
			//forma.getPerfilesList().add(new CatPerfiles(null, "", "  --- Seleccionar ---  "));
			
			//MPM: Se definieron los perfiles COORDINADOR COMERCIAL, ASESOR FMM, ANALISTA, MESA CONTROL
//			forma.getPerfilesList().addAll(
//				(List<CatPerfiles>) getCatalogosService().findCatalog(CatPerfiles.class, Order.asc("descripcion"), true, "cvePerfil",
//									SingleCatParametros.getInstance().getPerfilCoordComercial(),
//									SingleCatParametros.getInstance().getPerfilAsesorFMM(),
//									SingleCatParametros.getInstance().getPerfilAnalista(),
//									SingleCatParametros.getInstance().getPerfilMesaControl(),
//									SingleCatParametros.getInstance().getPerfilDirectorCredito(),
//									SingleCatParametros.getInstance().getPerfilDirectorGeneral(),
//									SingleCatParametros.getInstance().getPerfilGerenteCredito()
//									));
			//forma.setLsTpCliente(doTpCostumer());

		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en cargar combos.");
		}
		
	}
	
	/**
	 * 
	 * @return
	 */
	// FIXME: con nueva arquitectura
//	private List<NombreValor> doTpCostumer()
//	{
//		List<NombreValor> lstNomVal = new ArrayList<NombreValor>();
//		lstNomVal.add(new NombreValor("Ambos",""));
//		CatRolesExtDAO crdao = new CatRolesExtDAO();
//		List<CatRoles> crs = crdao.findInProperty("id_rol", "2,1");
//		for(CatRoles cr : crs)
//		{
//			lstNomVal.add(new NombreValor(cr.getDescripcion(),cr.getIdRol() + ""));
//		}
//		return lstNomVal;
//	}
	
	/**
	 * setea informacion de la forma del pld a un bean que consume el filter de la pantalla 'consulta pld'
	 * @param forma
	 * @return
	 * @throws FinanMadridException
	 */
	private ConsultaAltoRiesgoPldBean cargarBean(ConsultaAltoRiesgoPldForm forma)throws FinanMadridException{
		try {
			ConsultaAltoRiesgoPldBean bean = new ConsultaAltoRiesgoPldBean();
			
			if(forma.getIdProsOper()!=null){
				bean.setIdProsOper(forma.getIdProsOper());
			}
			if(forma.getEstatusId()!=null){
				bean.setEstatus(forma.getEstatusId());
			}
			if(forma.getContrato()!=null){
			bean.setContrato(forma.getContrato());
			}
			if(forma.getFechaInicial()!=null){
				bean.setFechaActivacion(forma.getFechaInicial());
			}
			if(forma.getIdProsOper()!=null){
				forma.getSolicitud().getCliente().setIdProsOper(forma.getIdProsOper());
			}
			if(forma.getMaternoCliente()!=null){
				bean.setMaternoCliente(forma.getMaternoCliente());
			}
			if(forma.getNombreCliente()!=null){
				bean.setNombreCliente(forma.getNombreCliente());
			}
			if(forma.getPaternoCliente()!=null){
				bean.setPaternoCliente(forma.getPaternoCliente());
			}
			
			return bean;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en cargarBean.");
		}
	}

	/**
	 * realiza la conversion del parametro tipo cadena 'numeroContrato' a su idProsOper correspondiente
	 * @param consultaPldForm
	 * @throws FinanMadridException
	 */
//	private void convierteContratoEnSolicitud(ConsultaAltoRiesgoPldForm consultaPldForm)throws FinanMadridException{
//		try {
//			  Operaciones operaciones = (Operaciones) getSiafaManejador().findUniqueByProperties(Operaciones.class, "numeroContrato = ? ", consultaPldForm.getContrato());
//			  if(operaciones != null){
//				  consultaPldForm.setIdProsOper(operaciones.getProspectoOperaciones().getIdProsOper());
//			  }
//		} catch (Exception e) {
//			throw new FinanMadridException(e, "error.general", "Error en convierteContratoEnSolicitud.");
//		}
//	}
	
	public void setPldManejador(PldService pldManejador) {
		this.pldManejador = pldManejador;
	}
	
}
