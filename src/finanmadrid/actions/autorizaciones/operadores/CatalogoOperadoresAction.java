package finanmadrid.actions.autorizaciones.operadores;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionMessage;
import org.fmm.logger.RegistroTiempos;
import org.fmm.parametros.IndiceParametros;
import org.fmm.parametros.ParametrosSistema;
import org.hibernate.criterion.Order;

import finanmadrid.actions.autorizaciones.AutorizacionBaseAction;
import finanmadrid.beans.autorizaciones.OperadorBean;
import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.constantes.AutorizacionesConstantes.AutorizacionOperaciones;
import finanmadrid.dominio.autorizaciones.operadores.OperadorService;
import finanmadrid.dominio.tarifas.FacultadesService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.Paginador;
import finanmadrid.forms.autorizaciones.AutorizacionBaseForm;
import finanmadrid.forms.autorizaciones.operadores.CatalogoOperadoresForm;
import finanmadrid.persistencia.filters.Filter.SortDirection;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.operadores.CatalogoOperadoresHqlFilter;
import finanmadrid.persistencia.pojo.CatNivel1;
import finanmadrid.persistencia.pojo.CatPerfiles;
import finanmadrid.persistencia.pojo.CatUsuarios;

/**
 * Controlador de la interfaz encargada de administrar a los operadores del modulo de autorizaciones
 * 
 * @author apelaez
 * @author amarroqu
 */
@SuppressWarnings("unchecked")
public class CatalogoOperadoresAction extends AutorizacionBaseAction {
	private static Log log = LogFactory.getLog(CatalogoOperadoresAction.class);
	private FacultadesService facultadesManejador;
	
	public static final String FORWARD_CATALOGO_OPERADORES = "catalogoOperadores";
	
	private OperadorService operadorManejador;
	private static final String facultad = "AUTORIZA_ELIMINA_OPERA";	

	@Override
	public void ejecutarOperacion(AutorizacionBaseForm autorizacionBaseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, ValidationException {
		CatalogoOperadoresForm catalogoAnalistasForm = (CatalogoOperadoresForm) autorizacionBaseForm;
		catalogoAnalistasForm.setAction(FORWARD_CATALOGO_OPERADORES);
		catalogoAnalistasForm.setForward(FORWARD_CATALOGO_OPERADORES);
		switch (AutorizacionOperaciones.getIdByDescription(catalogoAnalistasForm.getOp())) {
		case CONSULTAR:
			log.info(catalogoAnalistasForm.getUser().getUsuario()+": Consultar operador ...");
			RegistroTiempos tiempo = new RegistroTiempos("AUTORIZACIONES_CATALOGO_OPERADORES","CONSULTAR");
			consultarOperadores(catalogoAnalistasForm.getOperadorBean(), catalogoAnalistasForm.getAttPagCatAnalistas(), request, catalogoAnalistasForm.getUser());
			cargarCatalogos(catalogoAnalistasForm);
			tiempo.imprimir();
			break;
		case EDITAR:
			log.info(catalogoAnalistasForm.getUser().getUsuario()+": Editar operador "+catalogoAnalistasForm.getOperadorBean().getIdDatosPerNivel()+"...");
			catalogoAnalistasForm.setIdAnalista(catalogoAnalistasForm.getOperadorBean().getIdDatosPerNivel());
			catalogoAnalistasForm.setForward(EdicionOperadorAction.FORWARD_EDICION_OPERADOR);
			break;
		case ELIMINAR:
			log.info(catalogoAnalistasForm.getUser().getUsuario()+": Eliminando operador "+catalogoAnalistasForm.getOperadorBean().getIdDatosPerNivel()+"...");
			RegistroTiempos tiempoe = new RegistroTiempos("AUTORIZACIONES_CATALOGO_OPERADORES","ELIMINAR");
			operadorManejador.eliminarOperador(catalogoAnalistasForm.getOperadorBean().getIdDatosPerNivel());
			catalogoAnalistasForm.getMensajes().add(ActionErrors.GLOBAL_MESSAGE, new ActionMessage("exito.eliminar","El analista"));
			consultarOperadores(catalogoAnalistasForm.getOperadorBean(), catalogoAnalistasForm.getAttPagCatAnalistas(), request, catalogoAnalistasForm.getUser());
			cargarCatalogos(catalogoAnalistasForm);			
			tiempoe.imprimir();
			break;
		default:
			log.info(catalogoAnalistasForm.getUser().getUsuario()+": Operadores ...");
			RegistroTiempos tiempoc = new RegistroTiempos("AUTORIZACIONES_CATALOGO_OPERADORES","CONSULTAR");
			if(facultadesManejador.validaFacultades(catalogoAnalistasForm.getUser(), facultad)){
				catalogoAnalistasForm.setFacultadHabilitada(true);
			}else{
				catalogoAnalistasForm.setFacultadHabilitada(false);
			}
			consultarOperadores(catalogoAnalistasForm.getOperadorBean(), catalogoAnalistasForm.getAttPagCatAnalistas(), request, catalogoAnalistasForm.getUser());
			cargarCatalogos(catalogoAnalistasForm);
			tiempoc.imprimir();
			break;
		}
	}

	@Override
	public void postOperacion(AutorizacionBaseForm autorizacionBaseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException {}

	private void consultarOperadores(OperadorBean operadorBean, Paginador pagedOperadoresForm, HttpServletRequest request,CatUsuarios usuario) throws FinanMadridException {
		log.debug(usuario.getUsuario()+": Cargando combos...");
		try {
			CatalogoOperadoresHqlFilter operadoresHqlFilter = new CatalogoOperadoresHqlFilter(operadorBean);
			operadoresHqlFilter.setSort("dpn.nombre", SortDirection.ASCENDENTE);
			pagedOperadoresForm.updateCurrentPage(request);
			operadoresHqlFilter.setUniqueOperation(UniqueOperation.count());
			pagedOperadoresForm.setMaxRows(((Long)filterService.getUniqueResultByHqlFilter(operadoresHqlFilter)).intValue());
			pagedOperadoresForm.setElementList((List<OperadorBean>) filterService.findByHqlFilter(operadoresHqlFilter, pagedOperadoresForm.getCurrentIndex(),pagedOperadoresForm.getPageSize()));
		} catch (Exception e) {
			log.error(e);
			e.printStackTrace();
			throw new FinanMadridException("error.general","Error al cargar los combos la página \"Catalogo de Operadores\".");
		}
	}
	
	/**
	 * Se obtiene información de la BD respectiva de cada catologo mostrado en pantalla. 
	 * 
	 * @param catalogoAnalistasForm
	 * @throws FinanMadridException
	 */
	private void cargarCatalogos(CatalogoOperadoresForm catalogoAnalistasForm) throws FinanMadridException {
		try {
			catalogoAnalistasForm.getOficinasList().add(new NombreValor("  --- Seleccionar ---  ", ""));
			catalogoAnalistasForm.getOficinasList().addAll(catalogosService.getCatalogoComoNombreValor(CatNivel1.class, "cveNivel1", "descripcion", Order.asc("descripcion")));
			catalogoAnalistasForm.getPerfilesList().add(new CatPerfiles(null, "", "  --- Seleccionar ---  "));
//			catalogoAnalistasForm.getPerfilesList().addAll(
//					(List<CatPerfiles>) catalogosService.findCatalog(CatPerfiles.class, Order.asc("descripcion"), true, "cvePerfil", 
//																		SingleCatParametros.getInstance().getPerfilDirectorCredito(),
//																		SingleCatParametros.getInstance().getPerfilGerenteCredito(),
//																		SingleCatParametros.getInstance().getPerfilCoordComercial(),
//																		SingleCatParametros.getInstance().getPerfilAsesorFMM(),
//																		SingleCatParametros.getInstance().getPerfilAsesorExt(),
//																		SingleCatParametros.getInstance().getPerfilAnalista(),
//																		SingleCatParametros.getInstance().getPerfilMesaControl()));
			catalogoAnalistasForm.getPerfilesList().addAll(
					(List<CatPerfiles>) catalogosService.findCatalog(CatPerfiles.class, Order.asc("descripcion"), true, "cvePerfil", 
																		ParametrosSistema.obtenerValorLong(IndiceParametros.PERFIL_DIRECTOR_CREDITO),
																		ParametrosSistema.obtenerValorLong(IndiceParametros.PERFIL_GERENTE_CREDITO),
																		ParametrosSistema.obtenerValorLong(IndiceParametros.PERFIL_SUPERVISOR_CREDITO),
																		ParametrosSistema.obtenerValorLong(IndiceParametros.PERFIL_COORD_COMERCIAL),
																		ParametrosSistema.obtenerValorLong(IndiceParametros.PERFIL_ASESOR_FMM),
																		ParametrosSistema.obtenerValorLong(IndiceParametros.PERFIL_ASESOR_EXT),
																		ParametrosSistema.obtenerValorLong(IndiceParametros.PERFIL_ANALISTA_CREDITO),
																		ParametrosSistema.obtenerValorLong(IndiceParametros.PERFIL_MESA_CONTROL)
																		));
		} catch (Exception e) {
			log.error(e);
			e.printStackTrace();
			throw new FinanMadridException("error.general","Error en consultas por criterio");
		}
	}

	public void setOperadorManejador(OperadorService operadorManejador) {
		this.operadorManejador = operadorManejador;
	}

	public void setFacultadesManejador(FacultadesService facultadesManejador) {
		this.facultadesManejador = facultadesManejador;
	}

}