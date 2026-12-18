package finanmadrid.actions.pld;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.parametros.IndiceParametros;
import org.fmm.parametros.ParametrosSistema;
import org.hibernate.criterion.Order;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.beans.pld.ConsultaPldBean;
import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.constantes.SiafaConstantes.EstatusOperacion;
import finanmadrid.dominio.pld.PldService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.pld.ConsultaPldForm;
import finanmadrid.persistencia.ext.dao.CatRolesExtDAO;
import finanmadrid.persistencia.filters.operadores.OperadoresConAtribucionesActivosHqlFilter;
import finanmadrid.persistencia.pojo.CatNivel1;
import finanmadrid.persistencia.pojo.CatPerfiles;
import finanmadrid.persistencia.pojo.CatRoles;
import finanmadrid.persistencia.pojo.CatStatusOperacion;
import finanmadrid.persistencia.pojo.DatosPerNiveles;
import finanmadrid.persistencia.pojo.FmatfTcatClasificacionRies;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.servicios.FilterService;
import finanmadrid.xls.pld.ConsultaPldXLS;

public class ConsultaPldAction extends SiafaBaseAction {
	private static Log log = LogFactory.getLog(ConsultaPldAction.class);
	private PldService pldManejador;
	protected FilterService filterService;

	/**
	 * 
	 * @param forma
	 * @throws FinanMadridException
	 */
	// FIXME: con nueva arquitectura
	@SuppressWarnings("unchecked")
	public void cargarCombos(ConsultaPldForm forma)throws FinanMadridException{
		try {
			
			forma.setListaOrganizaComboClasi((catalogosService.getCatalogoComoClaveDescripcion(FmatfTcatClasificacionRies.class, "idClasificacion", "descripcion",Order.asc("idClasificacion"))));

			
			forma.getOperadoresList().add(new NombreValor("  --- Seleccionar ---  ", " "));
			forma.getOperadoresList().addAll((List<NombreValor>) filterService.findByHqlFilter(new OperadoresConAtribucionesActivosHqlFilter()));
			forma.getEstatusList().add(new CatStatusOperacion(null, "  --- Seleccionar ---  "));
			forma.getEstatusList().addAll(
					(List<CatStatusOperacion>) catalogosService.findCatalog(CatStatusOperacion.class, Order.asc("descripcion"), false, "cveStatus", EstatusOperacion.PARCIAL.getClave()));
			forma.getOficinasList().add(new NombreValor("  --- Seleccionar ---  ", ""));
			forma.getOficinasList().addAll(catalogosService.getCatalogoComoNombreValor(CatNivel1.class, "cveNivel1", "descripcion", Order.asc("descripcion")));
			forma.getPerfilesList().add(new CatPerfiles(null, "", "  --- Seleccionar ---  "));
			
			//MPM: Se definieron los perfiles COORDINADOR COMERCIAL, ASESOR FMM, ANALISTA, MESA CONTROL
//			forma.getPerfilesList().addAll(
//				(List<CatPerfiles>) getCatalogosService().findCatalog(CatPerfiles.class, Order.asc("descripcion"), true, "cvePerfil",
//									SingleCatParametros.getInstance().getPerfilCoordComercial(),
//									SingleCatParametros.getInstance().getPerfilAsesorFMM(),
//									SingleCatParametros.getInstance().getPerfilAsesorExt(),
//									SingleCatParametros.getInstance().getPerfilAnalista(),
//									SingleCatParametros.getInstance().getPerfilMesaControl(),
//									SingleCatParametros.getInstance().getPerfilDirectorCredito(),
//									SingleCatParametros.getInstance().getPerfilDirectorGeneral(),
//									SingleCatParametros.getInstance().getPerfilGerenteCredito()
//									));
			
			forma.getPerfilesList().addAll(
					(List<CatPerfiles>) catalogosService.findCatalog(CatPerfiles.class, Order.asc("descripcion"), true, "cvePerfil",
							ParametrosSistema.obtenerValorLong(IndiceParametros.PERFIL_COORD_COMERCIAL),
							ParametrosSistema.obtenerValorLong(IndiceParametros.PERFIL_ASESOR_FMM),
							ParametrosSistema.obtenerValorLong(IndiceParametros.PERFIL_ASESOR_EXT),
							ParametrosSistema.obtenerValorLong(IndiceParametros.PERFIL_ANALISTA_CREDITO),
							ParametrosSistema.obtenerValorLong(IndiceParametros.PERFIL_MESA_CONTROL),
							ParametrosSistema.obtenerValorLong(IndiceParametros.PERFIL_DIRECTOR_COMERCIAL),
							ParametrosSistema.obtenerValorLong(IndiceParametros.PERFIL_DIRECTOR_CREDITO),
							ParametrosSistema.obtenerValorLong(IndiceParametros.PERFIL_DIRECTOR_GENERAL)
										));
			
			
			
			
			
			forma.setLsTpCliente(doTpCostumer());

		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en cargar combos.");
		}
		
	}
	
	/**
	 * 
	 * @return
	 */
	// FIXME: con nueva arquitectura
	private List<NombreValor> doTpCostumer()
	{
		List<NombreValor> lstNomVal = new ArrayList<NombreValor>();
		lstNomVal.add(new NombreValor("Ambos",""));
		CatRolesExtDAO crdao = new CatRolesExtDAO();
		List<CatRoles> crs = crdao.findInProperty("id_rol", "2,1");
		for(CatRoles cr : crs)
		{
			lstNomVal.add(new NombreValor(cr.getDescripcion(),cr.getIdRol() + ""));
		}
		return lstNomVal;
	}
	
	/**
	 * setea informacion de la forma del pld a un bean que consume el filter de la pantalla 'consulta pld'
	 * @param forma
	 * @return
	 * @throws FinanMadridException
	 */
	private ConsultaPldBean cargarBean(ConsultaPldForm forma)throws FinanMadridException{
		try {
			ConsultaPldBean bean = new ConsultaPldBean();
			
			if(forma.getComboClasificacion()!= null){
				bean.setIdClasificacionB(forma.getComboClasificacion());
			}
			if(forma.getContrato()!=null){
			bean.setContrato(forma.getContrato());
			}
			if(forma.getCvePerfil()!=null){
			bean.setCvePerfil(forma.getCvePerfil());
			}
			if(forma.getEstatusId()!=null){
				bean.setEstatusId(forma.getEstatusId());
			}	
			if(forma.getFechaFinal()!=null){
				bean.setFechaFinal(forma.getFechaFinal());
			}		
			if(forma.getFechaInicial()!=null){
				bean.setFechaInicial(forma.getFechaInicial());
			}
			if(forma.getIdAsignacionSolPres()!=null){
				bean.setIdAsignacionSolPres(forma.getIdAsignacionSolPres());
			}
			if(forma.getIdDatosPerNivel()!=null){
				bean.setIdDatosPerNivel(forma.getIdDatosPerNivel());
			}
			if(forma.getIdProsOper()!=null){
				bean.setIdProsOper(forma.getIdProsOper());
			}
			if(forma.getIdProsOper()!=null){
				forma.getSolicitud().getCliente().setIdProsOper(forma.getIdProsOper());
			}
			if(forma.getMaternoCliente()!=null){
				bean.setMaternoCliente(forma.getMaternoCliente());
			}
			if(forma.getMaternoPrescriptor()!=null){
				bean.setMaternoPrescriptor(forma.getMaternoPrescriptor());
			}
			if(forma.getNombreCliente()!=null){
				bean.setNombreCliente(forma.getNombreCliente());
			}
			if(forma.getNombrePrescriptor()!=null){
				bean.setNombrePrescriptor(forma.getNombrePrescriptor());
			}
			if(forma.getOficinaId()!=null){
				bean.setOficinaId(forma.getOficinaId());
			}
			if(forma.getOficinaId()!=null){
				DatosPerNiveles oficina = (DatosPerNiveles) siafaManejador.findUniqueByProperties(DatosPerNiveles.class, " idDatosPerNivel = ? ",forma.getOficinaId());
				forma.getSolicitud().setOficina(oficina);
			}
			if(forma.getPaternoCliente()!=null){
				bean.setPaternoCliente(forma.getPaternoCliente());
			}
			if(forma.getPaternoPrescriptor()!=null){
				bean.setPaternoPrescriptor(forma.getPaternoPrescriptor());
			}
			if(forma.getRfcPrescriptor()!=null){
				bean.setRfcPrescriptor(forma.getRfcPrescriptor());
			}
			if(forma.getTipoPersona()!=null){
				bean.setTipoPersona(forma.getTipoPersona());
			}
			if(forma.getNombreClienteB()!=null){
				bean.setNombreClienteB(forma.getNombreClienteB());
			}
			if(forma.getPaternoClienteB()!=null){
				bean.setPaternoClienteB(forma.getPaternoClienteB());
			}
			if(forma.getMaternoClienteB()!=null){
				bean.setMaternoClienteB(forma.getMaternoClienteB());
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
	private void convierteContratoEnSolicitud(ConsultaPldForm consultaPldForm)throws FinanMadridException{
		try {
			  Operaciones operaciones = (Operaciones) siafaManejador.findUniqueByProperties(Operaciones.class, "numeroContrato = ? ", consultaPldForm.getContrato());
			  if(operaciones != null){
				  consultaPldForm.setIdProsOper(operaciones.getProspectoOperaciones().getIdProsOper());
			  }
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en convierteContratoEnSolicitud.");
		}
	}
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}


	public void setPldManejador(PldService pldManejador) {
		this.pldManejador = pldManejador;
	}


	@Override
	protected void ejecutarOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws ValidationException, FinanMadridException, Exception {
		ConsultaPldForm forma=(ConsultaPldForm)baseForm;
		
		if("validacion".equals(forma.getOp())){
			try {
				log.info("Usuario:"+forma.getUser().getUsuario()+": Ingresando a Pantalla de Consulta PLD..");
				forma.setForward("VALIDACION");
			} catch (Exception e) {
				log.error("Al Ingresar a la pantalla ConsultaPldAction, " + e.getMessage());			
				SiafaHandlerException.handler(e,forma);
				saveErrors(request,forma.getErrores());
			}finally {
				cargarCombos(forma);
			} 
		}
		
		if("generarArchivo".equals(forma.getOp())){
			if("exportarConsultaPld".equals(forma.getSubOp())){
				log.info("Usuario:"+forma.getUser().getUsuario()+": exportando XLS en Pantalla de Consulta PLD..");
				if(forma.getIdProsOper() == null){
					convierteContratoEnSolicitud(forma);
				}
				ConsultaPldXLS xls = new ConsultaPldXLS(pldManejador.consultaAvalesTitulares(cargarBean(forma)));
				try {
					xls.generarExcel(request, response, "", "", "Reporte Consulta PLD");
				}catch (Exception e) {
					log.error("Al exportar XLS en la pantalla ConsultaPldAction, " + e.getMessage());			
					SiafaHandlerException.handler(e,forma);
					saveErrors(request,forma.getErrores());
				}finally {
					cargarCombos(forma);
				} 					
			}
		
		}
		
		
		if("solicitudesPorCriterio".equals(forma.getOp())){
			try {
				log.info("Usuario:"+forma.getUser().getUsuario()+": consultando modulo de autorizaciones desde Pantalla de Consulta PLD..");
				forma.setForward("autorizaciones");
				cargarBean(forma);
			} catch (Exception e) {
				log.error("Al consultar autorizaciones en pantalla ConsultaPldAction, " + e.getMessage());			
				SiafaHandlerException.handler(e,forma);
				saveErrors(request,forma.getErrores());
			}finally {
				cargarCombos(forma);
			} 
		}
		
		
		if("consultar".equals(forma.getOp())){
			try {
				log.info("Usuario:"+forma.getUser().getUsuario()+": obtener pantalla de Consulta PLD..");
				forma.setForward("exito");
				if(forma.getIdProsOper() == null){
					convierteContratoEnSolicitud(forma);
				}
				convierteContratoEnSolicitud(forma);
				forma.setListaGrid(pldManejador.consultaAvalesTitulares(cargarBean(forma)));
				}catch (Exception e){
					log.error("Al consultar titulares y avales pantalla ConsultaPldAction, " + e.getMessage());			
					SiafaHandlerException.handler(e,forma);
					saveErrors(request,forma.getErrores());
				}finally {
					cargarCombos(forma);
				} 
			
		}
		
	}


	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException, Exception {
		// TODO Auto-generated method stub
		
	}


	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session,
			HttpServletRequest request, HttpServletResponse response)
			throws FinanMadridException, Exception {
		
		ConsultaPldForm forma=(ConsultaPldForm)baseForm;
		
		//if("init".equals(forma.getSubOp())){
			try {
				log.info("Usuario:"+forma.getUser().getUsuario()+": Ingresando a Pantalla de Consulta PLD..");
				forma.setForward("exito");
			} catch (Exception e) {
				log.error("Al Ingresar a la pantalla ConsultaPldAction, " + e.getMessage());			
				SiafaHandlerException.handler(e,forma);
				saveErrors(request,forma.getErrores());
			}finally {
				cargarCombos(forma);
			} 
				
		//}
		
	}
	
}
