package finanmadrid.actions.autorizaciones.consultas;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.logger.RegistroTiempos;
import org.fmm.parametros.IndiceParametros;
import org.fmm.parametros.ParametrosSistema;
import org.hibernate.criterion.Order;

import finanmadrid.actions.autorizaciones.AutorizacionBaseAction;
import finanmadrid.actions.autorizaciones.detalleSolicitud.SolicitantesAction;
import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.constantes.AutorizacionesConstantes;
import finanmadrid.constantes.AutorizacionesConstantes.AutorizacionOperaciones;
import finanmadrid.constantes.SiafaConstantes.EstatusOperacion;
import finanmadrid.dominio.autorizaciones.ConsultasAutorizacionesService;
import finanmadrid.dominio.autorizaciones.CreditoService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.autorizaciones.AutorizacionBaseForm;
import finanmadrid.forms.autorizaciones.consultas.ConsultaSolicitudesPorCriterioForm;
import finanmadrid.persistencia.filters.operadores.OperadoresConAtribucionesActivosHqlFilter;
import finanmadrid.persistencia.pojo.CatNivel1;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatPerfiles;
import finanmadrid.persistencia.pojo.CatStatusOperacion;
import finanmadrid.persistencia.pojo.RelUsuarioPerfiles;

/**
 * Controlador del Submodulo Consulta de solicitudes por criterio.
 * 
 * 
 * @author amarroquin
 * @author apelaez
 */
@SuppressWarnings("unchecked")
public class ConsultaSolicitudesPorCriterioAction extends AutorizacionBaseAction {
	private static Log log = LogFactory.getLog(ConsultaSolicitudesPorCriterioAction.class);
	
	public static final String FORWARD_CONSULTA_POR_CRITERIO = "consultaSolicitudesPorCriterio";
	public static final String FORWARD_REPORTE_EXCEL = "reporteXls";
	
	private ConsultasAutorizacionesService consultasAutorizacionesManejador;
	private CreditoService creditoManejador;
	@Override
	public void ejecutarOperacion(AutorizacionBaseForm autorizacionBaseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException,ValidationException {
		ConsultaSolicitudesPorCriterioForm forma = (ConsultaSolicitudesPorCriterioForm) autorizacionBaseForm;
		forma.setAction(FORWARD_CONSULTA_POR_CRITERIO);
		forma.setForward(FORWARD_CONSULTA_POR_CRITERIO);
		switch (AutorizacionOperaciones.getIdByDescription(forma.getOp())) {
		case CONSULTAR:
			log.info(autorizacionBaseForm.getUser().getUsuario() + ": Consultando solicitudes por criterio...");
			RegistroTiempos tiempo = new RegistroTiempos("AUTORIZACIONES_CONSULTAS","CONSULTAR");
			consultarPorCriterio(forma, request);
			tiempo.imprimir();
			break;
		case EDITAR:
			log.info(autorizacionBaseForm.getUser().getUsuario() + ": Consultando detalle de la solicitud "+forma.getSolicitud().getCliente().getIdProsOper()+"...");		
			//creditoManejador.guardarCreditoBitacora(forma.getSolicitud().getCliente().getIdProsOper(), ModuloCredito.AUTORIZACIONES.getClave(),AccionesCredito.DETALLE_INGRESO.getClave());
			forma.setForward(SolicitantesAction.FORWARD_SOLICITANTE_FISICO);
			break;
		case EXPORTAR_XLS:
			log.info(autorizacionBaseForm.getUser().getUsuario() + ": Generando reporte XLS...");				
			forma.setForward(FORWARD_REPORTE_EXCEL);
			break;	
		default:
		}
	}

	@Override
	public void postOperacion(AutorizacionBaseForm autorizacionBaseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException {
		log.debug("Consultando catalogos...");
		try {
			ConsultaSolicitudesPorCriterioForm forma = (ConsultaSolicitudesPorCriterioForm) autorizacionBaseForm;
			forma.getOperadoresList().add(new NombreValor("  --- Seleccionar ---  ", " "));
			forma.getOperadoresList().addAll((List<NombreValor>) filterService.findByHqlFilter(new OperadoresConAtribucionesActivosHqlFilter()));
			forma.getEstatusList().add(new CatStatusOperacion(null, "  --- Seleccionar ---  "));
			forma.getEstatusList().addAll(
					(List<CatStatusOperacion>) catalogosService.findCatalog(CatStatusOperacion.class, Order.asc("descripcion"), false, "cveStatus", EstatusOperacion.PARCIAL.getClave()));
			forma.getOficinasList().add(new NombreValor("  --- Seleccionar ---  ", ""));
			forma.getOficinasList().addAll(catalogosService.getCatalogoComoNombreValor(CatNivel1.class, "cveNivel1", "descripcion", Order.asc("descripcion")));
			forma.getPerfilesList().add(new CatPerfiles(null, "", "  --- Seleccionar ---  "));
			
			
//			forma.getPerfilesList().addAll(
//					/*PerfilesOperador.ADMINISTRADOR.getClave(),*/ 
//					(List<CatPerfiles>) catalogosService.findCatalog(CatPerfiles.class, Order.asc("descripcion"), true, "cvePerfil", 
//																		SingleCatParametros.getInstance().getPerfilGerenteCredito(),
//																		SingleCatParametros.getInstance().getPerfilAsesorFMM(),
//																		SingleCatParametros.getInstance().getPerfilAsesorExt(),
//																		SingleCatParametros.getInstance().getPerfilCoordComercial(),
//																		SingleCatParametros.getInstance().getPerfilAnalista(),
//																		SingleCatParametros.getInstance().getPerfilMesaControl()
//																		));
			
			forma.getPerfilesList().addAll(
					(List<CatPerfiles>) catalogosService.findCatalog(CatPerfiles.class, Order.asc("descripcion"), true, "cvePerfil", 
																		ParametrosSistema.obtenerValorLong(IndiceParametros.PERFIL_GERENTE_CREDITO),
																		ParametrosSistema.obtenerValorLong(IndiceParametros.PERFIL_SUPERVISOR_CREDITO),
																		ParametrosSistema.obtenerValorLong(IndiceParametros.PERFIL_ASESOR_FMM),
																		ParametrosSistema.obtenerValorLong(IndiceParametros.PERFIL_ASESOR_EXT),
																		ParametrosSistema.obtenerValorLong(IndiceParametros.PERFIL_COORD_COMERCIAL),
																		ParametrosSistema.obtenerValorLong(IndiceParametros.PERFIL_ANALISTA_CREDITO),
																		ParametrosSistema.obtenerValorLong(IndiceParametros.PERFIL_MESA_CONTROL)
																		));
			
			forma.setMostrarRepetitivos("");
			CatParametros catParametros = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.SWITCH_CLIENTES_REPETITIVOS);
			if("ACTIVO".equals(catParametros.getValor())) {
				forma.setMostrarRepetitivos(catParametros.getValor());
			}
			
			forma.setMostrarRepetitivosPerfil("");
			CatParametros catParametrosPerfil = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.REPETITIVOS_PERFIL);
			
			final String[] perfilesVisualizar = catParametrosPerfil.getValor().split(",");
			forma.setMostrarRepetitivosPerfil("");
			
			List<RelUsuarioPerfiles> relUsuarioPerfiles = (List<RelUsuarioPerfiles>) siafaManejador.findByProperties(RelUsuarioPerfiles.class,"id.catUsuarios.idUsuario = ? ",autorizacionBaseForm.getUser().getIdUsuario());
			for (RelUsuarioPerfiles element : relUsuarioPerfiles) {
				for (int i = 0; i < perfilesVisualizar.length; i++) {
					if(perfilesVisualizar[i].equals(element.getId().getCatPerfiles().getCvePerfil().toString())){
						forma.setMostrarRepetitivosPerfil("ACTIVO");
					}
				}
			}
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al consultar catalogos de la pantalla.");
		}
	}
	
	/**
	 * Actualiza la tabla de solicitudes.
	 * 
	 * @param forma
	 * @param request
	 * @throws FinanMadridException
	 */
	private void  consultarPorCriterio(ConsultaSolicitudesPorCriterioForm forma, HttpServletRequest request)  throws FinanMadridException {
		try {
			forma.getAttPagCatSolicitudes().updateCurrentPage(request);
			forma.getAttPagCatSolicitudes().setMaxRows(consultasAutorizacionesManejador.contarSolicitudes(forma.getSolicitudAsignadaBean()));
			forma.setSolicitudesList(consultasAutorizacionesManejador.consultarSolicitudes(forma.getSolicitudAsignadaBean(),forma.getAttPagCatSolicitudes().getCurrentIndex(), forma.getAttPagCatSolicitudes().getPageSize()));
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al consultar solicitudes por criterio.");
		}
	}

	public void setConsultasAutorizacionesManejador(ConsultasAutorizacionesService consultasAutorizacionesManejador) {
		this.consultasAutorizacionesManejador = consultasAutorizacionesManejador;
	}

	public void setCreditoManejador(CreditoService creditoManejador) {
		this.creditoManejador = creditoManejador;
	}

}
