package finanmadrid.actions.comision;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.fmm.logger.RegistroTiempos;

import finanmadrid.actions.SiafaAction;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.comisiones.ConsultaComisionesService;
import finanmadrid.dominio.tarifas.FacultadesService;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.forms.comision.ConsultaComisionesForm;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.usuarios.UsuarioNivelCriteriaFilter;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.DatosPerNiveles;
import finanmadrid.persistencia.pojo.SqlComisionesOperacion;
import finanmadrid.persistencia.servicios.FilterService;
import finanmadrid.xls.procesos.comisiones.cedida.ReporteConsultaComisionCedidaXLS;

/**
 * 
 * @author amarroqu
 * 
 */
public class ConsultaComisionesAction extends SiafaAction {
	private static final Log log = LogFactory.getLog(ConsultaComisionesAction.class);
	private ConsultaComisionesService consultaComisionesManejador;
	
	private FacultadesService facultadesManejador;
	private static String facultad_oficina = "COMIS_SOLO_OFIC";
	private FilterService filterService;

	/**
	 * 
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 */
	
	public ActionForward init(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		ConsultaComisionesForm consultaComisionesForm = (ConsultaComisionesForm) form;
		try {
			getUsuario(consultaComisionesForm, request.getSession());
			
			//valida facultad para restringir resultados ligados a la oficina del usuario(solo coordinadores)
			//en la consulta se agrega esta condicion al query
			if(facultadesManejador.validaFacultades(consultaComisionesForm.getUser(), facultad_oficina)){
				CatUsuarios usuario = new CatUsuarios();
				usuario.setUsuario(consultaComisionesForm.getUsr());
				usuario = (CatUsuarios) getSiafaManejador().findUniqueByProperty("usuario", usuario.getUsuario(), CatUsuarios.class);
				
				UsuarioNivelCriteriaFilter filter = new UsuarioNivelCriteriaFilter(usuario.getIdUsuario());
				filter.setUniqueOperation(UniqueOperation.single());
				DatosPerNiveles nivelesUsuario = (DatosPerNiveles) filterService.getUniqueResultByCriteriaFilter(filter);
 				consultaComisionesForm.setIdNivel1( nivelesUsuario.getCatNivel1().getCveNivel1());
			}
			
			limpiar(consultaComisionesForm, true);
		} catch (Exception e) {
			SiafaHandlerException.handler(e, consultaComisionesForm);
		}

		return mapping.findForward(consultaComisionesForm.getForward());
	}

	/**
	 * 
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 */
	@SuppressWarnings("deprecation")
	public ActionForward consultar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		ConsultaComisionesForm consultaComisionesForm = (ConsultaComisionesForm) form;
		try {
			RegistroTiempos tiempo = new RegistroTiempos("COMISION_PAGO_COMISION","CONSULTAR");
			tiempo.start();
			getUsuario(consultaComisionesForm, request.getSession());
			SqlComisionesOperacion comisionesOperacion = vaciaDatosBusqueda(consultaComisionesForm);
			consultaComisionesForm.getAttPagOperaciones().setMaxRows(consultaComisionesManejador.consultarComisionOperacionesTotal(comisionesOperacion, consultaComisionesForm.getTxtFechaInicio(), consultaComisionesForm.getTxtFechaFin()));
			consultaComisionesForm.getAttPagOperaciones().updateCurrentPage(request);
			List<SqlComisionesOperacion> comisionesOperacionList = consultaComisionesManejador.consultarComisionOperacionesLista(comisionesOperacion, consultaComisionesForm.getTxtFechaInicio(), consultaComisionesForm.getTxtFechaFin(), consultaComisionesForm.getAttPagOperaciones().getCurrentIndex(),
					consultaComisionesForm.getAttPagOperaciones().getPageSize());
			consultaComisionesForm.getAttPagOperaciones().setElementList(comisionesOperacionList);
			tiempo.detener();
			tiempo.imprimir();
		} catch (Exception e) {
			SiafaHandlerException.handler(e, consultaComisionesForm);
		}

		return mapping.findForward(consultaComisionesForm.getForward());
	}

	/**
	 * 
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 */
	public ActionForward limpiar(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		ConsultaComisionesForm consultaComisionesForm = (ConsultaComisionesForm) form;
		try {
			getUsuario(consultaComisionesForm, request.getSession());
			limpiar(consultaComisionesForm, true);
		} catch (Exception e) {
			SiafaHandlerException.handler(e, consultaComisionesForm);
		}

		return mapping.findForward(consultaComisionesForm.getForward());
	}

	/**
	 * 
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 */
	public ActionForward xlsFComCed(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		ConsultaComisionesForm consultaComisionesForm = (ConsultaComisionesForm) form;
		try {
			
			getUsuario(consultaComisionesForm, request.getSession());
			log.info(consultaComisionesForm.getUsr() + ": Exporta datos en formato excel...");
			RegistroTiempos tiempo = new RegistroTiempos("COMISION_PAGO_COMISION_XLS","CONSULTAR");
			tiempo.start();

			
			SqlComisionesOperacion comisionesOperacion = vaciaDatosBusqueda(consultaComisionesForm);
			List<SqlComisionesOperacion> comisionesOperacionList = consultaComisionesManejador.consultarComisionOperacionesLista(comisionesOperacion, consultaComisionesForm.getTxtFechaInicio(), consultaComisionesForm.getTxtFechaFin());
			
			ReporteConsultaComisionCedidaXLS reporte = new ReporteConsultaComisionCedidaXLS(comisionesOperacionList);
			reporte.generarExcel(request, response, "", "", "ConsultaComCedida");
			tiempo.detener();
			tiempo.imprimir();
		} catch (Exception e) {
			SiafaHandlerException.handler(e, consultaComisionesForm);
		}
		return null;
	}

	private void limpiar(Object obj, boolean full) {
		ConsultaComisionesForm forma = (ConsultaComisionesForm) obj;
		forma.setTxtContrato("");
		forma.setTxtFechaInicio("");
		forma.setTxtFechaFin("");
		forma.setTxtRfcC("");
		forma.setTxtNombreC("");
		forma.setTxtPaternoC("");
		forma.setTxtMaternoC("");
		forma.setTxtRfcA("");
		forma.setTxtNombreA("");
		forma.setTxtPaternoA("");
		forma.setTxtMaternoA("");
		forma.setTxtRfcP("");
		forma.setTxtNombreP("");
		forma.setTxtPaternoP("");
		forma.setTxtMaternoP("");
		forma.setOp("");
		if (full) {
			forma.setLsConsulta(null);
			forma.setActualiza("");
		}
	}

	private SqlComisionesOperacion vaciaDatosBusqueda(ConsultaComisionesForm forma) {
		SqlComisionesOperacion sqlComisionesOperacion = new SqlComisionesOperacion();
		if (Parser.isCad(forma.getTxtContrato())) // Numero de Contrato
			sqlComisionesOperacion.setNumeroContrato(forma.getTxtContrato());

		if (Parser.isCad(forma.getTxtRfcC())) // RFC Cliente
			sqlComisionesOperacion.getCliente().setRfc(forma.getTxtRfcC());
		if (Parser.isCad(forma.getTxtNombreC())) // Nombre Cliente
			sqlComisionesOperacion.getCliente().setNombre(forma.getTxtNombreC());
		if (Parser.isCad(forma.getTxtPaternoC())) // Paterno Cliente
			sqlComisionesOperacion.getCliente().setPaterno(forma.getTxtPaternoC());
		if (Parser.isCad(forma.getTxtMaternoC())) // Materno Cliente
			sqlComisionesOperacion.getCliente().setMaterno(forma.getTxtMaternoC());

		if (Parser.isCad(forma.getTxtRfcA())) // RFC Asesor
			sqlComisionesOperacion.getAsesor().setRfc(forma.getTxtRfcA());
		if (Parser.isCad(forma.getTxtNombreA())) // Nombre Asesor
			sqlComisionesOperacion.getAsesor().setNombre(forma.getTxtNombreA());
		if (Parser.isCad(forma.getTxtPaternoA())) // Paterno Asesor
			sqlComisionesOperacion.getAsesor().setPaterno(forma.getTxtPaternoA());
		if (Parser.isCad(forma.getTxtMaternoA())) // Materno Asesor
			sqlComisionesOperacion.getAsesor().setMaterno(forma.getTxtMaternoA());

		if (Parser.isCad(forma.getTxtRfcP()))
			sqlComisionesOperacion.getPrescriptor().setRfc(forma.getTxtRfcP());
		if (Parser.isCad(forma.getTxtNombreP()))
			sqlComisionesOperacion.getPrescriptor().setNombre(forma.getTxtNombreP());
		if (Parser.isCad(forma.getTxtPaternoP()))
			sqlComisionesOperacion.getPrescriptor().setPaterno(forma.getTxtPaternoP());
		if (Parser.isCad(forma.getTxtMaternoP()))
			sqlComisionesOperacion.getPrescriptor().setMaterno(forma.getTxtMaternoP());
		if (Parser.isCad(forma.getIdNivel1()))
			sqlComisionesOperacion.setIdNivel1(forma.getIdNivel1());
		return sqlComisionesOperacion;
	}

	public void setConsultaComisionesManejador(ConsultaComisionesService consultaComisionesManejador) {
		this.consultaComisionesManejador = consultaComisionesManejador;
	}

	public void setFacultadesManejador(FacultadesService facultadesManejador) {
		this.facultadesManejador = facultadesManejador;
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
	
}
