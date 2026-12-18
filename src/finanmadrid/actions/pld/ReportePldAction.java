package finanmadrid.actions.pld;

import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.fmm.archivos.excel.ArchivoXlsHoja;
import org.fmm.sc.Servicio;

import finanmadrid.actions.SiafaAction;
import finanmadrid.beans.activacion.OperacionBean;
import finanmadrid.beans.apertura.solicitud.SolicitudOperacionBean;
import finanmadrid.beans.operaciones.OperaStsParams;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes;
import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.DiasSemana;
import finanmadrid.constantes.SiafaConstantes.TipoCartera;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.activacion.ActivacionesService;
import finanmadrid.dominio.amortizador.detalle.AmortizacionDetalleService;
import finanmadrid.dominio.archivos.ArchivoConstantes.Archivos;
import finanmadrid.dominio.archivos.ArchivosService;
import finanmadrid.dominio.autorizaciones.detalleSolicitud.scoring.NvoScoringService;
import finanmadrid.dominio.cat.Cat2015Service;
import finanmadrid.dominio.consultas.ConsultaDetalleOperacionService;
import finanmadrid.dominio.contabilidad.ContabilidadService;
import finanmadrid.dominio.operaciones.AccesoriosFinanService;
import finanmadrid.dominio.operaciones.OperacionesManejador;
import finanmadrid.dominio.operacionesFinanmadrid.TarifaService;
import finanmadrid.dominio.pld.PldService;
import finanmadrid.dominio.procesos.cobros.ReversoDetalleCobrosService;
import finanmadrid.dominio.seguros.ConstantesSeguros.Aseguradoras;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.forms.pld.ReportePldForm;
import finanmadrid.persistencia.DAO.CatStatusOperacionDAO;
import finanmadrid.persistencia.enums.TipoPersonaFisica;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.cobranza.ConsultaCalculadoContraAsignadoSqlFilter;
import finanmadrid.persistencia.filters.cobranza.ConsultaMalasAplicacionesCobroCobranzaSqlFilter;
import finanmadrid.persistencia.filters.cobranza.VisitadosSqlFilter;
import finanmadrid.persistencia.filters.cobros.AgrupadorSaldoComisionInteresSqlFilter;
import finanmadrid.persistencia.filters.cobros.ConsultaEfraRepetitivoSqlFilter;
import finanmadrid.persistencia.filters.cobros.ConsultaEfraSqlFilter;
import finanmadrid.persistencia.filters.cobros.ConsultaEfraUdiSqlFilter;
import finanmadrid.persistencia.filters.cobros.ConsultarCandidatosVigentesSqlFilter;
import finanmadrid.persistencia.filters.cobros.ConsultarHistoricoPldSqlFilter;
import finanmadrid.persistencia.filters.cobros.DuplicadosComisionSqlFilter;
import finanmadrid.persistencia.filters.cobros.EliminadorIndividualSqlFilter;
import finanmadrid.persistencia.filters.cobros.EliminadorSqlFilter;
import finanmadrid.persistencia.filters.cobros.NominalPagadoCovidDeudaSqlFilter;
import finanmadrid.persistencia.filters.cobros.ReConstructorIndividualSqlFilter;
import finanmadrid.persistencia.filters.cobros.ReConstructorSqlFilter;
import finanmadrid.persistencia.filters.cobros.ReversosMasivosSqlFilter;
import finanmadrid.persistencia.filters.solicitud.ConsultarImpagosEstatusSqlFilter;
import finanmadrid.persistencia.filters.solicitud.ConsultarTraspasosErroneosSqlFilter;
import finanmadrid.persistencia.filters.solicitud.solicitantes.SolicitantesFisicosSqlFilter;
import finanmadrid.persistencia.pojo.Amortizaciones;
import finanmadrid.persistencia.pojo.AsientosContables;
import finanmadrid.persistencia.pojo.CatAccesoriosFinanciados;
import finanmadrid.persistencia.pojo.CatCuentasContables;
import finanmadrid.persistencia.pojo.CatGuias;
import finanmadrid.persistencia.pojo.CatIva;
import finanmadrid.persistencia.pojo.CatIvaHistorico;
import finanmadrid.persistencia.pojo.CatMinimo;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatStatusOperacion;
import finanmadrid.persistencia.pojo.CatTipoAplicacionCobro;
import finanmadrid.persistencia.pojo.CatTiposPenalizacion;
import finanmadrid.persistencia.pojo.CatTiposReferencia;
import finanmadrid.persistencia.pojo.CatTransacciones;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.Cobros;
import finanmadrid.persistencia.pojo.CobrosAmortizacion;
import finanmadrid.persistencia.pojo.CobrosPenalizacion;
import finanmadrid.persistencia.pojo.CobrosPenalizacionId;
import finanmadrid.persistencia.pojo.Contabilidad;
import finanmadrid.persistencia.pojo.Cotizaciones;
import finanmadrid.persistencia.pojo.DetCobros;
import finanmadrid.persistencia.pojo.Domicilios;
import finanmadrid.persistencia.pojo.Fisicas;
import finanmadrid.persistencia.pojo.FmatFtLdAutoControl;
import finanmadrid.persistencia.pojo.FmatFtPanelControl;
import finanmadrid.persistencia.pojo.FmatFtRelReestructurados;
import finanmadrid.persistencia.pojo.FmatFtScoringTripartito;
import finanmadrid.persistencia.pojo.FmatfTBitAmortizaModifica;
import finanmadrid.persistencia.pojo.FmatfTBitComisionInteres;
import finanmadrid.persistencia.pojo.FmatfTBitacoraExpedienteEliminado;
import finanmadrid.persistencia.pojo.FmatfTBitacoraTxns;
import finanmadrid.persistencia.pojo.FmatfTCalidadBitacora;
import finanmadrid.persistencia.pojo.FmatfTCatControlExpediente;
import finanmadrid.persistencia.pojo.FmatfTCatEstatusCartera;
import finanmadrid.persistencia.pojo.FmatfTCatEstatusFactura;
import finanmadrid.persistencia.pojo.FmatfTCatPropietario;
import finanmadrid.persistencia.pojo.FmatfTCatSeguroVidaPlazo;
import finanmadrid.persistencia.pojo.FmatfTCatStatusCalidad;
import finanmadrid.persistencia.pojo.FmatfTCatSubidentificador;
import finanmadrid.persistencia.pojo.FmatfTCatTipoPago;
import finanmadrid.persistencia.pojo.FmatfTCatTiposCartera;
import finanmadrid.persistencia.pojo.FmatfTCatTiposDomicilios;
import finanmadrid.persistencia.pojo.FmatfTContingenciaDetalle;
import finanmadrid.persistencia.pojo.FmatfTPldApertura;
import finanmadrid.persistencia.pojo.FmatfTPldOrigenRecurso;
import finanmadrid.persistencia.pojo.FmatfTPpa;
import finanmadrid.persistencia.pojo.FmatfTRefPolizas;
import finanmadrid.persistencia.pojo.FmatfTRefPolizasId;
import finanmadrid.persistencia.pojo.FmatfTSaldoComisionInteres;
import finanmadrid.persistencia.pojo.FmatfTSaldosAfavor;
import finanmadrid.persistencia.pojo.FmatfTSaldosDevoluciones;
import finanmadrid.persistencia.pojo.FmatfTStatusPeriodoFactura;
import finanmadrid.persistencia.pojo.FmatfTStatusPeriodoFacturaId;
import finanmadrid.persistencia.pojo.FmatfTTipoTxn;
import finanmadrid.persistencia.pojo.FmatfTimpagoMoraCalculado;
import finanmadrid.persistencia.pojo.FmatfTpldValidacion;
import finanmadrid.persistencia.pojo.Morales;
import finanmadrid.persistencia.pojo.ObservacionOperaciones;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.Penalizaciones;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.RelAsientosSci;
import finanmadrid.persistencia.pojo.ResidenciaMovtosCotizacion;
import finanmadrid.persistencia.pojo.SqlAccounts;
import finanmadrid.persistencia.pojo.SqlAddresses;
import finanmadrid.persistencia.pojo.SqlCalculadoContraAsignado;
import finanmadrid.persistencia.pojo.SqlConsultaDeudaComisionInteres;
import finanmadrid.persistencia.pojo.SqlCustomers;
import finanmadrid.persistencia.pojo.SqlDatosComi;
import finanmadrid.persistencia.pojo.SqlDatosCotizacion;
import finanmadrid.persistencia.pojo.SqlDatosEliminaComi;
import finanmadrid.persistencia.pojo.SqlDatosOperacion;
import finanmadrid.persistencia.pojo.SqlMalasAplicacionesCobro;
import finanmadrid.persistencia.pojo.SqlReversoMasivo;
import finanmadrid.persistencia.pojo.SqlTransactions;
import finanmadrid.persistencia.pojo.SqlVisitados;
import finanmadrid.persistencia.pojo.Telefonos;
import finanmadrid.persistencia.pojo.VariantesExtra;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.pojo.VwProsAccesoriosFinanciados;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;
import finanmadrid.persistencia.pojo.VwSolicitanteFisico;
import finanmadrid.persistencia.pojo.puenteMops;
import finanmadrid.persistencia.pojo.puenteRepetitivos;
import finanmadrid.persistencia.pojo.puenteUdi;
import finanmadrid.persistencia.pojo.cobros.SqlReestructuraCobro;
import finanmadrid.persistencia.pojo.reportes.SqlConsultaValor;
import finanmadrid.persistencia.pojo.seguros.FmatfTCatAseguradoras;
import finanmadrid.persistencia.pojo.seguros.FmatfTCatTipoPoliza;
import finanmadrid.persistencia.servicios.FilterService;
import hildebrando.framework.util.FechaUtil;

public class ReportePldAction  extends SiafaAction{
	private static Log log = LogFactory.getLog(ReportePldAction.class);

	private PldService pldManejador;
	private Cat2015Service catManejador;
	private FilterService filterService;
	private NvoScoringService nvoScoringManejador;
	private ReversoDetalleCobrosService reversoDetalleCobrosManejador;
	private ContabilidadService contabilidadManejador;
	private AmortizacionDetalleService amortizacionDetalleManejador;
	private ConsultaDetalleOperacionService consultaDetalleOperacionManejador;
	private AccesoriosFinanService accesoriosFinanManejador; 
	private ArchivosService archivosManejador;
	private Cat2015Service cat2015Manejador;
	private ActivacionesService activacionesManejador;
	private TarifaService tarifaManejador;


	public ActionForward cambioEstatus(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		
		ReportePldForm forma=(ReportePldForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": Ingresando a Pantalla de Estatus..");
			
			  ProspectoOperaciones prospectoOperaciones =(ProspectoOperaciones)getSiafaManejador().findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ?", forma.getSolicitud());
			  prospectoOperaciones.setCatStatusOperacion(new CatStatusOperacion());
			  prospectoOperaciones.getCatStatusOperacion().setCveStatus(forma.getEstatus());
			  getSiafaManejador().guardar(prospectoOperaciones);
			
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("Al Ingresar a la pantalla DictamenPldAction, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}
		return mapping.findForward(forma.getForward());
	}
	
	
	/**
	 * 
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws FinanMadridException
	 */
	public ActionForward init(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": Ingresando a Pantalla de PLD Reportes..");
			List<DetCobros> detCobros =  pldManejador.consultarRegistrosSinConsecutivo();
			request.setAttribute("listaCobros", detCobros);
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("Al Ingresar a la pantalla ReportePldAction, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	/**
	 * consultarAccounts
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws FinanMadridException
	 */
	public ActionForward consultarAccounts(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": Ejecutando consultarAccounts..");
			
			String fechaInicialCompuesta = "";
			String fechaFinalCompuesta = "";
			fechaInicialCompuesta = obtenerFechaInicialCompuesta(Parser.mkDate(forma.getFechaInicialAccounts()));
			fechaFinalCompuesta = obtenerFechaFinalCompuesta(Parser.mkDate(forma.getFechaFinAccounts()));
			
			List<SqlAccounts> listaAccounts=(List<SqlAccounts>)pldManejador.consultaAccounts(fechaInicialCompuesta, fechaFinalCompuesta);
			request.setAttribute("listaAccounts", listaAccounts);
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("Al Ingresar a la pantalla consultarAccounts, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	/**
	 * consultarAddresses
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws FinanMadridException
	 */
	public ActionForward consultarAddresses(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": Ejecutando consultarAddresses..");
			
			String fechaInicialCompuesta = "";
			String fechaFinalCompuesta = "";
			fechaInicialCompuesta = obtenerFechaInicialCompuesta(Parser.mkDate(forma.getFechaInicialAddresses()));
			fechaFinalCompuesta = obtenerFechaFinalCompuesta(Parser.mkDate(forma.getFechaFinAddresses()));
			
			List<SqlAddresses> listaAddresses =(List<SqlAddresses>)pldManejador.consultaAddresses(fechaInicialCompuesta, fechaFinalCompuesta);
			request.setAttribute("listaAddresses", listaAddresses);
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("Al Ingresar a la pantalla consultarAddresses, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}

	/**
	 * consultarCustomers
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws FinanMadridException
	 */
	public ActionForward consultarCustomers(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": Ejecutando consultarCustomers..");
			
			String fechaInicialCompuesta = "";
			String fechaFinalCompuesta = "";
			fechaInicialCompuesta = obtenerFechaInicialCompuesta(Parser.mkDate(forma.getFechaInicialCustomers()));
			fechaFinalCompuesta = obtenerFechaFinalCompuesta(Parser.mkDate(forma.getFechaFinCustomers()));

			List<SqlCustomers> listaCustomers = (List<SqlCustomers>)pldManejador.consultaCustomers(fechaInicialCompuesta, fechaFinalCompuesta);
			request.setAttribute("listaCustomers", listaCustomers);
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("Al Ingresar a la pantalla consultarCustomers, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	/**
	 * consultarTransactions
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws FinanMadridException
	 */
	public ActionForward consultarTransactions(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": Ejecutando consultarTransactions..");
			
			String fechaInicialCompuesta = "";
			String fechaFinalCompuesta = "";
			
			fechaInicialCompuesta = obtenerFechaInicialCompuesta(Parser.mkDate(forma.getFechaInicialTransactions()));
			fechaFinalCompuesta =   obtenerFechaFinalCompuesta(Parser.mkDate(forma.getFechaFinTransactions()));
			
			List<SqlTransactions> listaTransactions = (List<SqlTransactions>)pldManejador.consultaTransactions(fechaInicialCompuesta,fechaFinalCompuesta);
			request.setAttribute("listaTransactions", listaTransactions);
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("Al Ingresar a la pantalla consultarTransactions, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
	/**
	 * 
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws FinanMadridException
	 */
	public ActionForward generarAccounts(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": Ejecutando generarAccounts..");
			
			String fechaInicialCompuesta = "";
			String fechaFinalCompuesta = "";
			fechaInicialCompuesta = obtenerFechaInicialCompuesta(Parser.mkDate(forma.getFechaInicialAccounts()));
			fechaFinalCompuesta = obtenerFechaFinalCompuesta(Parser.mkDate(forma.getFechaFinAccounts()));
			
			List<SqlAccounts> listaAccounts=(List<SqlAccounts>)pldManejador.consultaAccounts(fechaInicialCompuesta, fechaFinalCompuesta);
			pldManejador.cargarArchivoAccounts(pldManejador.consultarPathArchivos(),listaAccounts, Parser.mkDate(forma.getFechaFinAccounts()));

			forma.setMensajeCargaExito("Archivo Accounts se Guardo Con exito... ");
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("Al Ingresar a la pantalla generarAccounts, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}

	public ActionForward generarAccountsTotal(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": Ejecutando generarAccountsTotal..");
			
			String fechaInicialCompuesta = "";
			String fechaFinalCompuesta = "";
			fechaInicialCompuesta = Parser.mkLCDate(Parser.mkDate(forma.getFechaInicialAccountT()));
			fechaFinalCompuesta =   Parser.mkLCDate(Parser.mkDate((forma.getFechaFinAccountT())));
			
			List<SqlAccounts> listaAccounts=(List<SqlAccounts>)pldManejador.consultaAccounts(fechaInicialCompuesta, fechaFinalCompuesta);
			pldManejador.cargarArchivoAccounts(pldManejador.consultarPathArchivos(),listaAccounts, Parser.mkDate(forma.getFechaFinAccounts()));

			forma.setMensajeCargaExito("Archivo generarAccountsTotal se Guardo Con exito... ");
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("Al Ingresar a la pantalla generarAccountsTotal, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	/**
	 * 
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws FinanMadridException
	 */
	public ActionForward generarAddresses(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": Ejecutando generarAddresses..");
			
			String fechaInicialCompuesta = "";
			String fechaFinalCompuesta = "";
			fechaInicialCompuesta = obtenerFechaInicialCompuesta(Parser.mkDate(forma.getFechaInicialAddresses()));
			fechaFinalCompuesta = obtenerFechaFinalCompuesta(Parser.mkDate(forma.getFechaFinAddresses()));
			
			List<SqlAddresses> listaAddresses=(List<SqlAddresses>)pldManejador.consultaAddresses(fechaInicialCompuesta, fechaFinalCompuesta);
			pldManejador.cargarArchivoAddresses(pldManejador.consultarPathArchivos(),listaAddresses, Parser.mkDate(forma.getFechaFinAddresses()));
			
			forma.setMensajeCargaExito("Archivo Addresses se Guardo Con exito... ");
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("Al Ingresar a la pantalla generarAddresses, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
	public ActionForward generarAddressesTotal(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": Ejecutando generarAddresses..");
			
			String fechaInicialCompuesta = "";
			String fechaFinalCompuesta = "";
			fechaInicialCompuesta = Parser.mkLCDate(Parser.mkDate(forma.getFechaInicialAddressT()));
			fechaFinalCompuesta =   Parser.mkLCDate(Parser.mkDate((forma.getFechaFinAddressT())));
			
			List<SqlAddresses> listaAddresses=(List<SqlAddresses>)pldManejador.consultaAddresses(fechaInicialCompuesta, fechaFinalCompuesta);
			pldManejador.cargarArchivoAddresses(pldManejador.consultarPathArchivos(),listaAddresses, Parser.mkDate(forma.getFechaFinAddresses()));
			
			forma.setMensajeCargaExito("Archivo generarAddressesTotal se Guardo Con exito... ");
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("Al Ingresar a la pantalla generarAddressesTotal, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	

	/**
	 * 
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws FinanMadridException
	 */
	public ActionForward generarCustomers(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": Ejecutando generarCustomers..");
			
			String fechaInicialCompuesta = "";
			String fechaFinalCompuesta = "";
			fechaInicialCompuesta = obtenerFechaInicialCompuesta(Parser.mkDate(forma.getFechaInicialCustomers()));
			fechaFinalCompuesta = obtenerFechaFinalCompuesta(Parser.mkDate(forma.getFechaFinCustomers()));
			
			List<SqlCustomers> listaCustomers=(List<SqlCustomers>)pldManejador.consultaCustomers(fechaInicialCompuesta, fechaFinalCompuesta);
			pldManejador.cargarArchivoCustomers(pldManejador.consultarPathArchivos(),listaCustomers, Parser.mkDate(forma.getFechaFinCustomers()));

			forma.setMensajeCargaExito("Archivo Customers se Guardo Con exito... ");
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("Al Ingresar a la pantalla generarCustomers, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
	public ActionForward generarCustomersTotal(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": Ejecutando generarCustomers..");
			
			String fechaInicialCompuesta = "";
			String fechaFinalCompuesta = "";
			fechaInicialCompuesta = Parser.mkLCDate(Parser.mkDate(forma.getFechaInicialCustomersT()));
			fechaFinalCompuesta =   Parser.mkLCDate(Parser.mkDate((forma.getFechaFinCustomersT())));
			
			List<SqlCustomers> listaCustomers=(List<SqlCustomers>)pldManejador.consultaCustomers(fechaInicialCompuesta, fechaFinalCompuesta);
			pldManejador.cargarArchivoCustomers(pldManejador.consultarPathArchivos(),listaCustomers, Parser.mkDate(forma.getFechaFinCustomers()));

			forma.setMensajeCargaExito("Archivo generarCustomersTotal se Guardo Con exito... ");
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("Al Ingresar a la pantalla generarCustomersTotal, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}

	/**
	 * 
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws FinanMadridException
	 */
	public ActionForward generarTransactions(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": Ejecutando generarTransactions..");
			
			String fechaInicialCompuesta = "";
			String fechaFinalCompuesta = "";
			
			fechaInicialCompuesta = obtenerFechaInicialCompuesta(Parser.mkDate(forma.getFechaInicialTransactions()));
			fechaFinalCompuesta =   obtenerFechaFinalCompuesta(Parser.mkDate(forma.getFechaFinTransactions()));
			
			List<SqlTransactions> listaTransactions=(List<SqlTransactions>)pldManejador.consultaTransactions(fechaInicialCompuesta,fechaFinalCompuesta);
			pldManejador.cargarArchivoTransactions(pldManejador.consultarPathArchivos(),listaTransactions, Parser.mkDate(forma.getFechaFinTransactions()));
	
			forma.setMensajeCargaExito("Archivo Transactions se Guardo Con exito... ");
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("Al Ingresar a la pantalla generarTransactions, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
	
	
	/**
	 * Se ejecuta solo una ocasion
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws FinanMadridException
	 */
	public ActionForward generarTransactionsTotal(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": Ejecutando generarTransactionsTotal..");
			
			String fechaInicialCompuesta = "";
			String fechaFinalCompuesta = "";
			
			fechaInicialCompuesta = Parser.mkLCDate(Parser.mkDate(forma.getFechaInicialTransactionsT()));
			fechaFinalCompuesta =   Parser.mkLCDate(Parser.mkDate((forma.getFechaFinTransactionsT())));

			List<SqlTransactions> listaTransactions=(List<SqlTransactions>)pldManejador.consultaTransactions(fechaInicialCompuesta,fechaFinalCompuesta);
			pldManejador.cargarArchivoTransactions(pldManejador.consultarPathArchivos(),listaTransactions, Parser.mkDate(forma.getFechaFinTransactionsT()));
	
			forma.setMensajeCargaExito("Archivo Transactions Total se Guardo Con exito... ");
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("Al Ingresar a la pantalla generarTransactionsTotal, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	/**
	 * 
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws FinanMadridException
	 */
	public ActionForward consultarTransactionsTotal(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": Ejecutando consultarTransactionsTotal..");
			
			String fechaInicialCompuesta = "";
			String fechaFinalCompuesta = "";
			
			fechaInicialCompuesta = Parser.mkLCDate(Parser.mkDate(forma.getFechaInicialTransactionsT()));
			fechaFinalCompuesta =   Parser.mkLCDate(Parser.mkDate((forma.getFechaFinTransactionsT())));
			
			List<SqlTransactions> listaTransactions = (List<SqlTransactions>)pldManejador.consultaTransactions(fechaInicialCompuesta,fechaFinalCompuesta);
			request.setAttribute("listaTransactions", listaTransactions);
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("Al Ingresar a la pantalla consultarTransactionsTotal, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
	/**
	 * se obtiene la fecha inicial para el dia de la semana correspondiente a la matriz 
	 * @param fechaParametrizada
	 * @return
	 */
	private String obtenerFechaInicialCompuesta(Date fechaParametrizada){
		String fechaInicialCompuesta = "";
		try {
			if(DiasSemana.Lunes.getId().equals(Long.valueOf(Parser.obtenerDiaSemanaXentero(fechaParametrizada)))){
				fechaInicialCompuesta = Parser.mkLCDate(Parser.obtenerFechaRestandoOsumandoDias(Parser.mkDate(Parser.shDate(fechaParametrizada)),-4));
			}else if(DiasSemana.Martes.getId().equals(Long.valueOf(Parser.obtenerDiaSemanaXentero(fechaParametrizada)))){
				fechaInicialCompuesta = Parser.mkLCDate(Parser.obtenerFechaRestandoOsumandoDias(Parser.mkDate(Parser.shDate(fechaParametrizada)),-4));
			}else if(DiasSemana.Miercoles.getId().equals(Long.valueOf(Parser.obtenerDiaSemanaXentero(fechaParametrizada)))){
				fechaInicialCompuesta = Parser.mkLCDate(Parser.obtenerFechaRestandoOsumandoDias(Parser.mkDate(Parser.shDate(fechaParametrizada)),-4));
			}else if(DiasSemana.Jueves.getId().equals(Long.valueOf(Parser.obtenerDiaSemanaXentero(fechaParametrizada)))){
				fechaInicialCompuesta = Parser.mkLCDate(Parser.obtenerFechaRestandoOsumandoDias(Parser.mkDate(Parser.shDate(fechaParametrizada)),-2));
			}else if(DiasSemana.Viernes.getId().equals(Long.valueOf(Parser.obtenerDiaSemanaXentero(fechaParametrizada)))){
				fechaInicialCompuesta = Parser.mkLCDate(Parser.obtenerFechaRestandoOsumandoDias(Parser.mkDate(Parser.shDate(fechaParametrizada)),-2));
			}
		} catch (Exception e) {
			log.error("obtenerFechaInicialCompuesta " + e.getMessage());			
		}
		
		return fechaInicialCompuesta;
	}
	
	/**
	 * se obtiene la fecha fin para el dia de la semana correspondiente a la matriz  
	 * @param fechaParametrizada
	 * @return
	 * @throws FinanMadridException
	 */
	private String obtenerFechaFinalCompuesta(Date fechaParametrizada)throws FinanMadridException{
		String fechaFinalCompuesta = "";
		try {
			if(DiasSemana.Lunes.getId().equals(Long.valueOf(Parser.obtenerDiaSemanaXentero(fechaParametrizada)))){
				fechaFinalCompuesta = Parser.mkLCDate(Parser.obtenerFechaRestandoOsumandoDias(Parser.mkDate(Parser.shDate(fechaParametrizada)),-4));
			}else if(DiasSemana.Martes.getId().equals(Long.valueOf(Parser.obtenerDiaSemanaXentero(fechaParametrizada)))){
				fechaFinalCompuesta = Parser.mkLCDate(Parser.obtenerFechaRestandoOsumandoDias(Parser.mkDate(Parser.shDate(fechaParametrizada)),-4));
			}else if(DiasSemana.Miercoles.getId().equals(Long.valueOf(Parser.obtenerDiaSemanaXentero(fechaParametrizada)))){
				fechaFinalCompuesta = Parser.mkLCDate(Parser.obtenerFechaRestandoOsumandoDias(Parser.mkDate(Parser.shDate(fechaParametrizada)),-2));
			}else if(DiasSemana.Jueves.getId().equals(Long.valueOf(Parser.obtenerDiaSemanaXentero(fechaParametrizada)))){
				fechaFinalCompuesta = Parser.mkLCDate(Parser.obtenerFechaRestandoOsumandoDias(Parser.mkDate(Parser.shDate(fechaParametrizada)),-2));
			}else if(DiasSemana.Viernes.getId().equals(Long.valueOf(Parser.obtenerDiaSemanaXentero(fechaParametrizada)))){
				fechaFinalCompuesta = Parser.mkLCDate(Parser.obtenerFechaRestandoOsumandoDias(Parser.mkDate(Parser.shDate(fechaParametrizada)),-2));
			}
		} catch (Exception e) {
			log.error("obtenerFechaFinalCompuesta " + e.getMessage());			
		}
		return fechaFinalCompuesta; 
	}
	
	/**
	 * Se ejecuta la actualizacion de indices para la cnbv
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws FinanMadridException
	 */
	public ActionForward ejecucionPrimaria(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": Ejecución Masiva de Transacciones..");
			
			pldManejador.guardarIdentificadorCobroCnbv(forma.getEjecutar());
			
			forma.setMensajeCargaExito("Ejecucion masiva concluida... ");
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("Al Ingresar a la pantalla generarTransactions, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
	public ActionForward consultarFisicas(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": rfc fisicas consulta..");
			List<Fisicas> listaFisicas  = (List<Fisicas>)pldManejador.consultarFisicas(forma.getNombreRfc(), forma.getPaternoRfc(), forma.getMaternoRfc(), forma.getRfc());
			if(!listaFisicas.isEmpty()){
				forma.setListaFisicas(listaFisicas);
				request.setAttribute("listaFisicas", listaFisicas);
			}
			
			forma.setMensajeCargaExito("rfc fisicas consulta... ");
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("rfc fisicas consulta, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	public ActionForward guardarFisicas(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": rfc fisicas guardar..");
			pldManejador.guardarFisicas(forma.getNombreRfc(), forma.getPaternoRfc(), 
					forma.getMaternoRfc(), forma.getRfc(),forma.getIdPersona(),forma.getFechaNacimiento());
		
			forma.setMensajeCargaExito("rfc fisicas guardar... ");
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("rfc fisicas guardar, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
	
	public ActionForward consultarAplicados(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": consulta aplicados..");
			
			
			VisitadosSqlFilter  visitadoresSqlFilter =new VisitadosSqlFilter("uno",forma.getConjuntoIdOperAplicados());
			List <SqlVisitados> listaPaso1 = (List <SqlVisitados>) filterService.findBySqlFilter(visitadoresSqlFilter);
			String conjuntoIdDetCobro="";
//			int tamanio  = listaPaso1.size();
//			int cont = 0;
//			if(!listaPaso1.isEmpty()){
//				for (SqlVisitados element : listaPaso1) {
//					cont++;
//					if(tamanio == cont){
//						conjuntoIdDetCobro += element.getIdRelDetalleCartera()+"";
//					}else{
//						conjuntoIdDetCobro += element.getIdRelDetalleCartera()+",";
//					}
//					
//				}
//			}
			if(!listaPaso1.isEmpty()){
				forma.setListaAplicados(listaPaso1);
				request.setAttribute("listaAplicados", listaPaso1);
			}
		
			
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("rfc fisicas consulta, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
	
	public ActionForward consultarFinales(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": consulta aplicados..");
			
			
			VisitadosSqlFilter  visitadoresSqlFilter2 =new VisitadosSqlFilter("dos",forma.getConjuntoIdOperAplicados());
			List <SqlVisitados> listaPaso2 = (List <SqlVisitados>) filterService.findBySqlFilter(visitadoresSqlFilter2);
//			if(!listaPaso2.isEmpty()){
//				for (SqlVisitados element : listaPaso2) {
//					conjuntoIdDetCobro = element.getIdRelDetalleCartera()+",";
//				}
//			}
			if(!listaPaso2.isEmpty()){
				forma.setListaFinales(listaPaso2);
				request.setAttribute("listaFinales", listaPaso2);
			}
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("rfc fisicas consulta, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
	
	
	
	public ActionForward actualizaProspectoOpera(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": actualizar rfc de prospecto_operaciones ..");
			pldManejador.guardarProspectoOpera(forma.getIdProsOperDictamen(), forma.getRfcProspecto());	
			
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("rfc fisicas consulta, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
	
	public ActionForward eliminaDictamen(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": remover autorizacon pld..");
			pldManejador.eliminarAutorizacionPld(forma.getIdProsOperDictamen());	
			
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("rfc fisicas consulta, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	@SuppressWarnings("unchecked")
	public ActionForward eliminarSaldo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": eliminarSaldo..");
			
			List<FmatfTSaldosAfavor> FmatfTSaldosAfavorLista = (List<FmatfTSaldosAfavor>) siafaManejador.findByProperties(FmatfTSaldosAfavor.class, "operaciones.idOper = ? ",forma.getIdConsultas());
			for (FmatfTSaldosAfavor element : FmatfTSaldosAfavorLista) {
				siafaManejador.eliminar(element);
			}
			
			List<FmatfTSaldosDevoluciones> FmatfTSaldosDevolucionesLista = (List<FmatfTSaldosDevoluciones>) siafaManejador.findByProperties(FmatfTSaldosDevoluciones.class, "operaciones.idOper = ? ",forma.getIdConsultas());
			for (FmatfTSaldosDevoluciones element : FmatfTSaldosDevolucionesLista) {
				siafaManejador.eliminar(element);
			}
			
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("rfc fisicas consulta, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
		
	
	public ActionForward insertarAsiento(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": insertarAsiento..");
			AsientosContables asientosContables = new AsientosContables();
			
			asientosContables.setCatCuentasContables(new CatCuentasContables(new Long(forma.getIdCuenta())));
			
			if(!"".equals(forma.getTipoReferencia())){
				asientosContables.setCatTiposReferencia(new CatTiposReferencia(new Long(forma.getTipoReferencia())));
			}
			
			if(!"".equals(forma.getIdTransaccion())){
				asientosContables.setCatTransacciones(new CatTransacciones(new Long(forma.getIdTransaccion())));
			}
			
			if(!"".equals(forma.getIdContabilidad())){
				asientosContables.setContabilidad(new Contabilidad(new Long(forma.getIdContabilidad())));
			}
			
			asientosContables.setImporte(new Double(forma.getImporteDinero()));
			
			asientosContables.setNaturaleza(forma.getNaturaleza());
			
			if(!"".equals(forma.getReciboConta())){
				asientosContables.setNumeroRecibo(new Long(forma.getReciboConta()));
			}
			
			asientosContables.setOperaciones(new Operaciones(forma.getIdConsultas()));
			
			if(!"".equals(forma.getReferencia())){
				asientosContables.setReferencia(new Long(forma.getReferencia()));
			}
			
			asientosContables.setReverso(new Long(forma.getReverso()));
			
			siafaManejador.guardar(asientosContables);
			
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("insertarAsiento, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}

	
	
	//-------------------------------------------------COBROS
	
	@SuppressWarnings("unchecked")
	public ActionForward consultarPenalizaciones(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": consultarPenalizaciones..");
			List<Penalizaciones> penalizacionesLista = (List<Penalizaciones>) siafaManejador.findByProperties(Penalizaciones.class, "operaciones.idOper = ? ",forma.getIdConsultas());
			forma.setListaPenalizacion(penalizacionesLista);
			request.setAttribute("listaPenalizacion", penalizacionesLista);
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("consultarPenalizaciones, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
	@SuppressWarnings("unchecked")
	public ActionForward consultarCobrosPenalizaciones(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": consultarCobrosPenalizaciones ..");
			List<CobrosPenalizacion> cobrosPenalizacionLista = (List<CobrosPenalizacion>) siafaManejador.findByProperties(CobrosPenalizacion.class, "id.penalizaciones.idPenalizacion = ? ",forma.getIdConsultas());
			forma.setListaCobrosPenalizacion(cobrosPenalizacionLista);
			request.setAttribute("listaCobrosPenalizacion", cobrosPenalizacionLista);
			forma.setForward("exito");
		
		} catch (Exception e) {
			log.error("consultarCobrosPenalizaciones, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
	
	@SuppressWarnings("unchecked")
	public ActionForward consultarAmortizaciones(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": consultarAmortizaciones ..");
			List<Amortizaciones> AmortizacionesLista = (List<Amortizaciones>) siafaManejador.findByProperties(Amortizaciones.class, "id.operaciones.idOper = ? ",forma.getIdConsultas());
			forma.setListaAmortizaciones(AmortizacionesLista);
			request.setAttribute("listaAmortizaciones", AmortizacionesLista);
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("consultarAmortizaciones, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
	
	@SuppressWarnings("unchecked")
	public ActionForward consultarCobrosAmortizaciones(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": consultarCobrosAmortizaciones ..");
			List<CobrosAmortizacion> CobrosAmortizacionLista = (List<CobrosAmortizacion>) siafaManejador.findByProperties(CobrosAmortizacion.class, "id.amortizaciones.id.operaciones.idOper = ? ",forma.getIdConsultas());
			forma.setListaCobrosAmortizacion(CobrosAmortizacionLista);
			request.setAttribute("listaCobrosAmortizacion", CobrosAmortizacionLista);
			forma.setForward("exito");
		
		} catch (Exception e) {
			log.error("consultarCobrosAmortizaciones, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
	@SuppressWarnings("unchecked")
	public ActionForward consultarDetCobros(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": consultarDetCobros ..");
			List<DetCobros> DetCobrosLista = (List<DetCobros>) siafaManejador.findByProperties(DetCobros.class, "referencia = ? order by idDetCobro desc ",forma.getRefernciaDet());
			forma.setListaDetCobros(DetCobrosLista);
			request.setAttribute("listaDetCobros", DetCobrosLista);
			forma.setForward("exito");
		
		} catch (Exception e) {
			log.error("consultarDetCobros, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	@SuppressWarnings("unchecked")
	public ActionForward consultarCobros(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": consultarCobros ..");
			List<Cobros> cobrosLista = (List<Cobros>) siafaManejador.findByProperties(Cobros.class, "idCobro = ? ",forma.getIdConsultas());
			forma.setListaCobr(cobrosLista);
			request.setAttribute("listaCobr", cobrosLista);
			forma.setForward("exito");
		
		} catch (Exception e) {
			log.error("consultarCobros, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	@SuppressWarnings("unchecked")
	public ActionForward consultarAsientosContables(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": consultarAsientosContables ..");
			List<AsientosContables> asientosLista = (List<AsientosContables>) siafaManejador.findByProperties(AsientosContables.class, "operaciones.idOper = ? ",forma.getIdConsultas());
			forma.setListaAsientosContables(asientosLista);
			request.setAttribute("listaAsientosContables", asientosLista);
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("consultarAsientosContables, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	@SuppressWarnings("unchecked")
	public ActionForward generarAsientosContables(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": generarAsientosContables ..");
			List<AsientosContables> asientosLista = (List<AsientosContables>) siafaManejador.findByProperties(AsientosContables.class, "operaciones.idOper = ? ",forma.getIdConsultas());
			forma.setListaAsientosContables(asientosLista);
			request.setAttribute("listaAsientosContables", asientosLista);
			
			response.setHeader("Content-Disposition", "attachment; filename=" + "asientos.csv");
			response.setContentType("text/plain");//application/CSV
			PrintWriter out = response.getWriter();
			out.println("ID_CONTABLE,TRANSACCION,CONTABILIDAD,ID_CUENTA,IMPORTE,NATURALEZA,REFERENCIA,RECIBO,REVERSO");				
			for (AsientosContables conta : asientosLista) {
					out.println(mkRegister(conta));
			}
			out.close();

			
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("generarAsientosContables, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	public String mkRegister(AsientosContables conta) throws FinanMadridException {
		System.out.println("exportar...");
		try {
					
			StringBuilder contableTxt = new StringBuilder();
			
			if(conta.getIdContable()!=null){
				contableTxt.append(conta.getIdContable());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getCatTransacciones().getIdTransaccion()!=null){
				contableTxt.append(conta.getCatTransacciones().getIdTransaccion());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getContabilidad().getIdContabilidad()!=null){
				contableTxt.append(conta.getContabilidad().getIdContabilidad());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getCatCuentasContables().getIdCuenta()!=null){
				contableTxt.append(conta.getCatCuentasContables().getIdCuenta());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getImporte()!=null){
				contableTxt.append(conta.getImporte());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getNaturaleza()!=null){
				contableTxt.append(conta.getNaturaleza());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getReferencia()!=null){
				contableTxt.append(conta.getReferencia());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getNumeroRecibo()!=null){
				contableTxt.append(conta.getNumeroRecibo());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getReverso()!=null){
				contableTxt.append(conta.getReverso());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			return contableTxt.toString();
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar generarAsientosContables");
		}
	}
	
	//-------------------------------------------------ELIMINAR
	
	
	@SuppressWarnings("unchecked")
	public ActionForward eliminarPenalizaciones(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": consultarPenalizaciones..");
			List<Penalizaciones> penalizacionesLista = (List<Penalizaciones>) siafaManejador.findByProperties(Penalizaciones.class, "idPenalizacion = ? ",forma.getIdConsultas());
			for (Penalizaciones penalizaciones : penalizacionesLista) {
				siafaManejador.eliminar(penalizaciones);
			}
			
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("consultarPenalizaciones, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
	@SuppressWarnings("unchecked")
	public ActionForward eliminarCobrosPenalizaciones(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": consultarCobrosPenalizaciones ..");
			List<CobrosPenalizacion> cobrosPenalizacionLista = (List<CobrosPenalizacion>) siafaManejador.findByProperties(CobrosPenalizacion.class, "id.penalizaciones.idPenalizacion = ? ",forma.getIdConsultas());
			for (CobrosPenalizacion cobrosPenalizacion : cobrosPenalizacionLista) {
				siafaManejador.eliminar(cobrosPenalizacion);
			}
			
			forma.setForward("exito");
		
		} catch (Exception e) {
			log.error("consultarCobrosPenalizaciones, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
	
	@SuppressWarnings("unchecked")
	public ActionForward actualizarAmortizaciones(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": consultarAmortizaciones ..");
			List<Amortizaciones> AmortizacionesLista = (List<Amortizaciones>) 
			siafaManejador.findByProperties(Amortizaciones.class, "id.operaciones.idOper = ? and id.numeroRecibo = ? ",forma.getIdConsultas(),forma.getRecibo());
			for (Amortizaciones amortizaciones : AmortizacionesLista) {
				amortizaciones.setAmortizacion(forma.getAmortizacion());
				amortizaciones.setInteres(forma.getInteres());
				amortizaciones.setIva(forma.getIva());
				siafaManejador.guardar(amortizaciones);
			}
			
//			forma.setListaAmortizaciones(AmortizacionesLista);
//			request.setAttribute("listaAmortizaciones", AmortizacionesLista);
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("consultarAmortizaciones, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
	
	@SuppressWarnings("unchecked")
	public ActionForward actualizarCobrosAmortizaciones(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": consultarCobrosAmortizaciones ..");
			List<CobrosAmortizacion> CobrosAmortizacionLista = (List<CobrosAmortizacion>) siafaManejador.findByProperties(CobrosAmortizacion.class, "id.amortizaciones.id.operaciones.idOper = ? and id.amortizaciones.id.numeroRecibo = ? ",forma.getIdConsultas(),forma.getRecibo());

			for (CobrosAmortizacion cobrosAmortizacion : CobrosAmortizacionLista) {
				cobrosAmortizacion.setAmortizacion(forma.getAmortizacion());
				cobrosAmortizacion.setInteres(forma.getInteres());
				cobrosAmortizacion.setIva(forma.getIva());
				siafaManejador.guardar(cobrosAmortizacion);
			}
			
//			forma.setListaCobrosAmortizacion(CobrosAmortizacionLista);
//			request.setAttribute("listaCobrosAmortizacion", CobrosAmortizacionLista);
			forma.setForward("exito");
		
		} catch (Exception e) {
			log.error("consultarCobrosAmortizaciones, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
	@SuppressWarnings("unchecked")
	public ActionForward actualizarDetCobros(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			List<DetCobros> DetCobrosLista = (List<DetCobros>) siafaManejador.findByProperties(DetCobros.class, "idDetCobro = ? ",forma.getIdConsultas());

			for (DetCobros detCobros : DetCobrosLista) {
				if(forma.getFechaCobro() == null || "".equals(forma.getFechaCobro())){
					detCobros.setFechaAplicacion(null);
					//detCobros.getCatTipoAplicacionCobro().setIdTipoAplicacionCobro(forma.getIdTipoAplicacion());
					siafaManejador.guardar(detCobros);
				}else{
					detCobros.setFechaAplicacion(Parser.mkDate(forma.getFechaCobro()));
					siafaManejador.guardar(detCobros);
					//detCobros.getCatTipoAplicacionCobro().setIdTipoAplicacionCobro(forma.getIdTipoAplicacion());
				}
			}
			
			forma.setForward("exito");
		
		} catch (Exception e) {
			log.error("actualizarDetCobros, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	@SuppressWarnings("unchecked")
	public ActionForward guardarTipoPago(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			List<DetCobros> DetCobrosLista = (List<DetCobros>) siafaManejador.findByProperties(DetCobros.class, "idDetCobro = ? ",forma.getIdConsultas());

			for (DetCobros detCobros : DetCobrosLista) {
				if(detCobros.getCatTipoPago() != null){
					detCobros.setCatTipoPago(new FmatfTCatTipoPago(forma.getRecibo()));
					siafaManejador.guardar(detCobros);
				}
			}
			
			forma.setForward("exito");
		
		} catch (Exception e) {
			log.error("actualizarDetCobros, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
//	@SuppressWarnings("unchecked")
//	public ActionForward actualizarCobros(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
//		ReportePldForm forma=(ReportePldForm)form;
//		try {
//			log.info(obtenerUsuario(request.getSession()).getUsuario() +": consultarCobros ..");
//			List<Cobros> cobrosLista = (List<Cobros>) siafaManejador.findByProperties(Cobros.class, "idCobro = ? ",forma.getIdConsultas());
////			for (Cobros cobros : cobrosLista) {
////				cobros.setFechaCobro(fechaCobro);
////			}
//			
////			forma.setListaCobr(cobrosLista);
////			request.setAttribute("listaCobr", cobrosLista);
////			forma.setForward("exito");
//		
//		} catch (Exception e) {
//			log.error("consultarCobros, " + e.getMessage());			
//			SiafaHandlerException.handler(e,forma);
//			saveErrors(request,forma.getErrores());
//		}finally {
//		} 
//		return mapping.findForward(forma.getForward());
//	}
	
	@SuppressWarnings("unchecked")
	public ActionForward actualizarAsientosContables(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			List<AsientosContables> asientosLista = (List<AsientosContables>) siafaManejador.findByProperties(AsientosContables.class, "idContable = ? ",forma.getIdConsultas());
			for (AsientosContables asientosContables : asientosLista) {
				asientosContables.setImporte(forma.getImporteContable());
				siafaManejador.guardar(asientosContables);
			}
			forma.setForward("exito");
		
		} catch (Exception e) {
			log.error("actualizarAsientosContables, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	@SuppressWarnings("unchecked")
	public ActionForward actualizarBandera(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			List<CatParametros> parametroLista = (List<CatParametros>) siafaManejador.findByProperties(CatParametros.class, "descripcion = ? ","VALIDACION_REVERSO_REDUCCION_DEVENGADA");
			for (CatParametros parametro : parametroLista) {
				parametro.setValor(forma.getBandera());
				siafaManejador.guardar(parametro);
			}
			forma.setForward("exito");
		
		} catch (Exception e) {
			log.error("actualizarBandera, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	@SuppressWarnings("unchecked")
	public ActionForward actualizarFormato(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			List<ProspectoOperaciones> parametroLista = (List<ProspectoOperaciones>) siafaManejador.findByProperties(ProspectoOperaciones.class, "idProsOper = ? ",forma.getIdConsultas());
			for (ProspectoOperaciones parametro : parametroLista) {
				parametro.getFmatfTCatStatusFormatopago().setIdStatusFormatopago(forma.getFormatoPago());
				siafaManejador.guardar(parametro);
			}
			forma.setForward("exito");
		
		} catch (Exception e) {
			log.error("actualizarFormato, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
	@SuppressWarnings("unchecked")
	public ActionForward consultarVida(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			List<VwProsVehiculoCotizacion> parametroLista = (List<VwProsVehiculoCotizacion>) siafaManejador.findByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ",forma.getIdProsOperPolizaVida());
			List<FmatfTRefPolizas> refList = null;
			for (VwProsVehiculoCotizacion parametro : parametroLista) {
				refList = (List<FmatfTRefPolizas>) siafaManejador.findByProperties(FmatfTRefPolizas.class, "id.cotizaciones.idCotizacion = ? ",parametro.getCotizaciones().getIdCotizacion());
				//ref.setRefPoliza(forma.getIdConsultas().toString());
				
				//siafaManejador.guardar(parametro);
			}
			request.setAttribute("listaVida", refList);
			forma.setForward("exito");
		
		} catch (Exception e) {
			log.error("consultarVida, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
	@SuppressWarnings("unchecked")
	public ActionForward guardarVida(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			List<VwProsVehiculoCotizacion> parametroLista = (List<VwProsVehiculoCotizacion>) siafaManejador.findByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ",forma.getIdProsOperPolizaVida());
			FmatfTRefPolizas refList = null;
			for (VwProsVehiculoCotizacion parametro : parametroLista) {
				refList = (FmatfTRefPolizas) siafaManejador.findUniqueByProperties(FmatfTRefPolizas.class, "id.cotizaciones.idCotizacion = ? ",parametro.getCotizaciones().getIdCotizacion());
				if(refList==null){
					FmatfTRefPolizas fmatfTRefPolizas = new FmatfTRefPolizas();
					fmatfTRefPolizas.setRefPoliza(parametro.getCotizaciones().getIdCotizacion().toString());
					fmatfTRefPolizas.setId(new FmatfTRefPolizasId());
					fmatfTRefPolizas.getId().setCotizaciones(new Cotizaciones());
					fmatfTRefPolizas.getId().getCotizaciones().setIdCotizacion(parametro.getCotizaciones().getIdCotizacion());
					fmatfTRefPolizas.getId().setCatAccesoriosFinanciados(new CatAccesoriosFinanciados());
					fmatfTRefPolizas.getId().getCatAccesoriosFinanciados().setIdAccesorioFinanciado(2L);
					siafaManejador.guardar(fmatfTRefPolizas);	
				}
				
				
			}
			request.setAttribute("listaVida", refList);
			forma.setForward("exito");
		
		} catch (Exception e) {
			log.error("guardarVida, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
	
	@SuppressWarnings("unchecked")
	public ActionForward consultarExpediente(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			List<FmatfTBitacoraExpedienteEliminado> parametroLista = (List<FmatfTBitacoraExpedienteEliminado>) siafaManejador.findByProperties(FmatfTBitacoraExpedienteEliminado.class, "prospectoOperaciones.idProsOper = ? ",forma.getIdConsultas());

			request.setAttribute("listaExpediente", parametroLista);
			forma.setForward("exito");
		
		} catch (Exception e) {
			log.error("consultarExpediente, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
	public ActionForward consultarMorales(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			List<Morales> listaMorales  = (List<Morales>)pldManejador.consultarMorales(forma.getRazonSocial(), forma.getRfcM());
			if(!listaMorales.isEmpty()){
				//forma.setListaMorales(listaMorales);
				request.setAttribute("listaMorales", listaMorales);
			}
			
			forma.setMensajeCargaExito("rfc morales consulta... ");
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("rfc morales consulta, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	public ActionForward guardarMorales(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			pldManejador.guardarMorales(forma.getRazonSocial(), forma.getRfcM(),forma.getIdPersonaM());
		
			forma.setMensajeCargaExito("rfc morales guardar... ");
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("rfc morales guardar, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
	
	public ActionForward guardarNuevaPenalizacion(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
		
			Penalizaciones penalizacion = new Penalizaciones();
			penalizacion.setCatTiposPenalizacion(new CatTiposPenalizacion(2L));
			penalizacion.setAudUsuario(2686L);
			penalizacion.setAudFecha(new Date());
			penalizacion.setImporte(forma.getCargoMora());
			penalizacion.setIva(forma.getMoraIva());
			penalizacion.setImporteAnterior(new Double("0"));
			penalizacion.setFechaVigencia(new Date());
			penalizacion.setAux1(forma.getReciboMora());
			penalizacion.setOperaciones(new Operaciones(forma.getIdConsultas()));
			siafaManejador.guardar(penalizacion);
		
			
			forma.setMensajeCargaExito("guardarNuevaPenalizacion... ");
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("guardarNuevaPenalizacion, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
	
	public ActionForward guardarNuevaCobrosPenalizacion(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
		
			CobrosPenalizacion pena = new CobrosPenalizacion();
			pena.setId(new CobrosPenalizacionId());
			
			pena.setImporte(forma.getCargoMora());
			pena.setIva(forma.getMoraIva());
			
			pena.getId().setDetCobros(new DetCobros(forma.getIdDetCobro()));
			pena.getId().setPenalizaciones(new Penalizaciones(forma.getIdPenalizacion()));
			
			pena.getId().getPenalizaciones().setCatTiposPenalizacion(new CatTiposPenalizacion(3L));
			pena.getId().getPenalizaciones().setOperaciones(new Operaciones(forma.getIdConsultas()));
			siafaManejador.guardar(pena);
		
			
			forma.setMensajeCargaExito("guardarNuevaPenalizacion... ");
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("guardarNuevaPenalizacion, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
	
	public ActionForward actualizaMensualidad(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
		
			VwProsVehiculoCotizacion vwProsVehiculoCotizacion = 
				(VwProsVehiculoCotizacion) getSiafaManejador().findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", new Long(forma.getIdConsultas()));
			
			Cotizaciones cotizaciones = 
				(Cotizaciones) getSiafaManejador().findUniqueByProperties(Cotizaciones.class, "idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
			
			cotizaciones.setMensualidad(forma.getMensualidad());
			
			siafaManejador.guardar(cotizaciones);
			
			forma.setMensajeCargaExito("actualizaMensualidad... ");
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("actualizaMensualidad, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
	@SuppressWarnings("unchecked")
	public ActionForward consultarObservaciones(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			List<Prospecto> prospectoLista = (List<Prospecto>) siafaManejador.findByProperties(Prospecto.class, "id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio = 16  and id.prospectoOperaciones.idProsOper = ? ",forma.getIdConsultas());
			if(!prospectoLista.isEmpty()){
				for (Prospecto element : prospectoLista) {
					ObservacionOperaciones observacionOperaciones = 
						(ObservacionOperaciones) getSiafaManejador().findUniqueByProperties(ObservacionOperaciones.class, "idObservacionOperacion = ? and observacion = ? ", element.getId().getIdAccesorio(), forma.getObservacion());
					if(observacionOperaciones!=null){
						siafaManejador.eliminar(observacionOperaciones);
					}	
					
				}
				
			}
			
			
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("consultarObservaciones, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
	
	@SuppressWarnings("unchecked")
	public ActionForward observacionesConsulta(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			
			String idObservacion ="";
			List<Prospecto> prospectoLista = (List<Prospecto>) siafaManejador.findByProperties(Prospecto.class, "id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio = 16  and id.prospectoOperaciones.idProsOper in( ? )",new Long(forma.getObservacionIdOper()));
			if(!prospectoLista.isEmpty()){
					for (Prospecto element : prospectoLista) {
						ObservacionOperaciones observacionOperaciones = (ObservacionOperaciones) siafaManejador.findUniqueByProperties(ObservacionOperaciones.class, " observacion = ? and idObservacionOperacion = ? ","CLIENTE SIN HISTORIAL CREDITICIO, SE DEBE PRESENTAR REPORTE DE VISITA OCULAR",element.getId().getIdAccesorio());
						if(observacionOperaciones != null){
							if(observacionOperaciones.getIdObservacionOperacion()!=null){
								idObservacion += observacionOperaciones.getIdObservacionOperacion()+", ";
							}
						}
						
					}
			}
			forma.setObservacionIdOperTxt(idObservacion);
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("consultarObservaciones, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
	public ActionForward observacionesActualiza(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			//String idObservacion ="";
			    ObservacionOperaciones observacionOperaciones = (ObservacionOperaciones) siafaManejador.findUniqueByProperties(ObservacionOperaciones.class, " idObservacionOperacion = ? ",new Long(forma.getObservacionIdOper()));
			    observacionOperaciones.setUsuario(forma.getObservacionOcular());
			    siafaManejador.guardar(observacionOperaciones);
//				idObservacion += observacionOperaciones.getIdObservacionOperacion()+", ";
			forma.setForward("exito");
			
		} catch (Exception e) {
			log.error("consultarObservaciones, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
	
	public ActionForward actualizaComentario(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			//String idObservacion ="";
				
			    ObservacionOperaciones observacionOperaciones = (ObservacionOperaciones) siafaManejador.findUniqueByProperties(ObservacionOperaciones.class, " idObservacionOperacion = ? ",new Long(forma.getIdObservacion()));
			    observacionOperaciones.setObservacion(forma.getObservacion());
			    siafaManejador.guardar(observacionOperaciones);
//				idObservacion += observacionOperaciones.getIdObservacionOperacion()+", ";
			forma.setForward("exito");
			
		} catch (Exception e) {
			log.error("consultarObservaciones, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	@SuppressWarnings("unchecked")
	public ActionForward mostrarObservaTotal(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
				List<ObservacionOperaciones> lista = new ArrayList<ObservacionOperaciones>();
				List<Prospecto> pros = (List<Prospecto>) getSiafaManejador().findByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catAccesorios.tipoAccesorio = 16 and statusActivo = 'S'", forma.getIdConsultas());
				for (Prospecto prospecto : pros) {
					ObservacionOperaciones observacionOperaciones = (ObservacionOperaciones) siafaManejador.findUniqueByProperties(ObservacionOperaciones.class, " idObservacionOperacion = ? ",prospecto.getId().getIdAccesorio());
				    lista.add(observacionOperaciones);
				}
				request.setAttribute("listaObserva", lista);
				forma.setForward("exito");

		} catch (Exception e) {
			log.error("consultarObservaciones, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	@SuppressWarnings("unchecked")
	public ActionForward consultarIdOperXdiaOpera(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			List<Operaciones> operaciones = null;
			
			List<Cobros> cobros = 
				(List<Cobros>) getSiafaManejador().findByProperties(Cobros.class, "to_char(fechaCarga,'dd/mm/yyyy') = ? ", forma.getConjuntoFecha());

			request.setAttribute("listaIdCobro", cobros);

			
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("consultarObservaciones, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
	
	@SuppressWarnings("unchecked")
	public ActionForward consultarIdOperXdiaRefere(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {

			List<DetCobros> detCobros=null;
				 detCobros  = 
					(List<DetCobros>) getSiafaManejador().findByProperties(DetCobros.class, "cobros.idCobro in ("+forma.getConjuntoIdOper()+") and idDetCobro > ? ",1L );
			request.setAttribute("listaDetCobros", detCobros);

			forma.setForward("exito");
		} catch (Exception e) {
			log.error("consultarObservaciones, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
	
	@SuppressWarnings("unchecked")
	public ActionForward consultarIdOperXdiaCobro(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			List<Operaciones> operaciones = null;
		
				operaciones = 
					(List<Operaciones>) getSiafaManejador().findByProperties(Operaciones.class, "referenciaUnica in ("+forma.getConjuntoIdOper()+") and idOper > ? ", 1L);
			
			request.setAttribute("listaOperaciones", operaciones);

			
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("consultarObservaciones, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	

	public ActionForward actualizarEstatus(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			
			List<FmatfTStatusPeriodoFactura> statusPeriodoFactura = null;
			statusPeriodoFactura = (List<FmatfTStatusPeriodoFactura>) getSiafaManejador().findByProperties(FmatfTStatusPeriodoFactura.class, "id.idPropietario.idPropietario = ? and id.idPeriodo.idPeriodo = ?", forma.getIdPropietario(), forma.getIdPeriodo());

			if(statusPeriodoFactura != null && statusPeriodoFactura.size() == 1){
				FmatfTStatusPeriodoFactura newStatusPeriodoFactura = new FmatfTStatusPeriodoFactura();
				newStatusPeriodoFactura.setId(new FmatfTStatusPeriodoFacturaId(statusPeriodoFactura.get(0).getId().getIdPropietario(), statusPeriodoFactura.get(0).getId().getIdPeriodo()));
				newStatusPeriodoFactura.setIdEstatusFactura(new FmatfTCatEstatusFactura(forma.getIdEstatus()));
				getSiafaManejador().guardar(newStatusPeriodoFactura);
			}
			
			forma.setForward("exito");
			
		} catch (Exception e) {
			log.error("Al Ingresar a la pantalla ReportePldAction, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}
		return mapping.findForward(forma.getForward());
	}
	
//	public ActionForward actualizarFacturas(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
//		ReportePldForm forma=(ReportePldForm)form;
//		try {
//			log.info(obtenerUsuario(request.getSession()).getUsuario() +": Ingresando a Pantalla de Actualización de Facturas..");
//			
//			List<FmatfTStatusPeriodoFactura> statusPeriodoFactura = null;
//			statusPeriodoFactura = (List<FmatfTStatusPeriodoFactura>) getSiafaManejador().findByProperties(FmatfTStatusPeriodoFactura.class, "id.idPropietario.idPropietario = ? and id.idPeriodo.idPeriodo = ?", forma.getIdPropietario(), forma.getIdPeriodo());
//
//			if(statusPeriodoFactura != null && statusPeriodoFactura.size() == 1){
//				FmatfTStatusPeriodoFactura newStatusPeriodoFactura = new FmatfTStatusPeriodoFactura();
//				newStatusPeriodoFactura.setId(new FmatfTStatusPeriodoFacturaId(statusPeriodoFactura.get(0).getId().getIdPropietario(), statusPeriodoFactura.get(0).getId().getIdPeriodo()));
//				newStatusPeriodoFactura.setIdEstatusFactura(new FmatfTCatEstatusFactura(forma.getIdEstatus()));
//				getSiafaManejador().guardar(newStatusPeriodoFactura);
//			}
//			
//			forma.setForward("exito");
//			
//		} catch (Exception e) {
//			log.error("Al Ingresar a la pantalla ReportePldAction, " + e.getMessage());			
//			SiafaHandlerException.handler(e,forma);
//			saveErrors(request,forma.getErrores());
//		}
//		return mapping.findForward(forma.getForward());
//	}	
	
	@SuppressWarnings("unchecked")
	public ActionForward calcularCat(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			
			
			String tipoPoliza = "";
			Double importeSeguroVida = 0.0;
			Double importeSeguroAuto = 0.0;
			boolean seguroExterno = false;
			boolean seguroGratis = false;

			List<VwProsAccesoriosFinanciados> vwProsAccesoriosFinanciadosLista = (List<VwProsAccesoriosFinanciados>) siafaManejador.findByProperties(VwProsAccesoriosFinanciados.class, "prospectoOperaciones.idProsOper = ? ",forma.getIdProsOperCat());
			if(!vwProsAccesoriosFinanciadosLista.isEmpty()){
				for (VwProsAccesoriosFinanciados element : vwProsAccesoriosFinanciadosLista) {
						importeSeguroVida = (element.getSeguroVida()==null?0.0:element.getSeguroVida());
						importeSeguroAuto = (element.getSeguroAuto()==null?0.0:element.getSeguroAuto());
						Double seguroExternoMonto = element.getOtrosGastos();
						if(seguroExternoMonto > 0.0){
							seguroExterno = true;
						}else{
							seguroExterno = false;
						}
							
				}
			}
			ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) siafaManejador.findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ", forma.getIdProsOperCat());
			FmatfTCatTipoPoliza fmatfTCatTipoPoliza = (FmatfTCatTipoPoliza) siafaManejador.findUniqueByProperties(FmatfTCatTipoPoliza.class, "idTipoPoliza = ? ", prospectoOperaciones.getFmatfTCatTipoPoliza().getIdTipoPoliza());
			tipoPoliza = fmatfTCatTipoPoliza.getDescripcion();

			if(AperturaConstantes.SEGURO_GRATIS.equals(prospectoOperaciones.getSeguroGratis())){
				seguroGratis = true;
			}else{
				seguroGratis = false;
			}
			
			boolean seguroContado = false;
			VwProsAccesoriosFinanciados vwProsAccesoriosFinanciados = (VwProsAccesoriosFinanciados) siafaManejador.findUniqueByProperties(VwProsAccesoriosFinanciados.class, "idProsOper = ? ",forma.getIdProsOperCat());
			List<ResidenciaMovtosCotizacion> residenciaMovtosCotizacionList = (List<ResidenciaMovtosCotizacion>) siafaManejador.findByProperties(ResidenciaMovtosCotizacion.class, " id.catOpcionesAccesorios.idOpcionAccesorio = 3 and catFormaLiquidacion.idFormaLiquidacion = 2 and id.cotizaciones.idCotizacion = ? ",vwProsAccesoriosFinanciados.getCotizaciones().getIdCotizacion());

			if(!residenciaMovtosCotizacionList.isEmpty()){
				seguroContado = true;
			}else{
				seguroContado = false;
			}
			
			List<Prospecto> pros = (List<Prospecto>) getSiafaManejador().findByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catAccesorios.tipoAccesorio = 8 and statusActivo = 'S'", forma.getIdProsOperCat());
			if(pros != null && pros.size() == 1){
				SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
				Date fechaPrueba = sdf.parse("10/07/2019"); //17/06/2019
				double cat = 0.0;
				FmatFtRelReestructurados reestructuradosActualizar = (FmatFtRelReestructurados)siafaManejador.findUniqueByProperties(FmatFtRelReestructurados.class, "prospectoOperaciones.idProsOper = ? ",forma.getIdProsOperCat());
				if(reestructuradosActualizar != null){
					cat = catManejador.mkCatOpGenerico(pros.get(0).getId().getIdAccesorio(), fechaPrueba,reestructuradosActualizar,tipoPoliza,importeSeguroVida,importeSeguroAuto,seguroExterno,seguroGratis,seguroContado);
				}else{
					cat = catManejador.mkCatOpGenerico(pros.get(0).getId().getIdAccesorio(), fechaPrueba,null,tipoPoliza,importeSeguroVida,importeSeguroAuto,seguroExterno,seguroGratis,seguroContado);
				}
				
				System.out.println("CAT Origen: "+cat);
			}
			
			
			forma.setForward("exito");
			
		} catch (Exception e) {
			log.error("Al Ingresar a la pantalla ReportePldAction, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}
		return mapping.findForward(forma.getForward());
	}
	
	
	
	
	@SuppressWarnings("unchecked")
	public ActionForward eliminarProspecto(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			
			List<Prospecto> ProspectoLista = (List<Prospecto>) siafaManejador.findByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ?  and statusActivo = ? and id.catRoles.idRol = ? and id.catAccesorios.tipoAccesorio = ? and id.idAccesorio = ? ",new Long(forma.getIdConsultas()),forma.getEstatusPros(),new Long(forma.getRolPros()),new Long(forma.getAccesorioPros()),new Long(forma.getIdAccesorio()));
			for (Prospecto element : ProspectoLista) {
					element.setStatusActivo(forma.getIdCalidad());
					siafaManejador.guardar(element);
			}
			
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("eliminarProspecto, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	@SuppressWarnings("unchecked")
	public ActionForward eliminarProspectoReal(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			
			List<Prospecto> ProspectoLista = (List<Prospecto>) siafaManejador.findByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ?  and statusActivo = ? and id.catRoles.idRol = ? and id.catAccesorios.tipoAccesorio = ? and id.idAccesorio = ? ",new Long(forma.getIdConsultas()),forma.getEstatusPros(),new Long(forma.getRolPros()),new Long(forma.getAccesorioPros()),new Long(forma.getIdAccesorio()));
			for (Prospecto element : ProspectoLista) {
					siafaManejador.eliminar(element);
			}
			
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("eliminarProspecto, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
	@SuppressWarnings("unchecked")
	public ActionForward guardarCalidad(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			List<FmatfTCalidadBitacora> fmatfTCalidadBitacoraLista = (List<FmatfTCalidadBitacora>) siafaManejador.findByProperties(FmatfTCalidadBitacora.class, "prospectoOperaciones.idProsOper = ? ",new Long(forma.getIdConsultas()));
			for (FmatfTCalidadBitacora element : fmatfTCalidadBitacoraLista) {
				element.setFmatfTCatStatusCalidad(new FmatfTCatStatusCalidad(new Long(forma.getIdCalidad())));	
				siafaManejador.guardar(element);
			}
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("guardarCalidad, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
	@SuppressWarnings("unchecked")
	public ActionForward consultarPros(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			List<Prospecto> prospectoLista = (List<Prospecto>) siafaManejador.findByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? ",forma.getIdConsultas());
			forma.setListaProspectoUnico(prospectoLista);
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("consultarPros, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
	
	@SuppressWarnings("unchecked")
	public ActionForward guardarValorBuro(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": guardarValorBuro..");
			
//			List<ProspectoOperaciones> prospectoOperacionesLista = (List<ProspectoOperaciones>) 
//			siafaManejador.findByProperties(ProspectoOperaciones.class, "idProsOper = ? ",135375L);
//			for (ProspectoOperaciones prospectoOperaciones2 : prospectoOperacionesLista) {
//				nvoScoringManejador.extraeDatosBurosAut(prospectoOperaciones2.getIdProsOper(), "PRUEBA");
//			}
			
//			List<ProspectoOperaciones> prospectoOperacionesLista = (List<ProspectoOperaciones>) 
//			siafaManejador.findByProperties(ProspectoOperaciones.class, "fechaEntrada >= ? and fechaEntrada <= ? and catStatusOperacion.cveStatus not in(5,16,17,19,20,23,24,58) ",
//					Parser.mkDate(forma.getFechaUno()),Parser.mkDate(forma.getFechaDos()));
			
			
			
			// Se re utilizo el filter para poblar la data de valor buro en la base de datos de prueb
			ConsultaEfraRepetitivoSqlFilter  filter =new ConsultaEfraRepetitivoSqlFilter();
			List <SqlConsultaValor> lista = (List <SqlConsultaValor>) filterService.findBySqlFilter(filter);
			
			
			int cont = 0;
			if(!lista.isEmpty()){
				for (SqlConsultaValor prospectoOperaciones : lista) {
					
					SolicitantesFisicosSqlFilter solicitantesSqlFilter = new SolicitantesFisicosSqlFilter(prospectoOperaciones.getIdProsOper(), Rol.TITULAR.getIdLong()/*, Rol.AVAL.getIdLong()*/);
					List<VwSolicitanteFisico> solicitantesList = (List<VwSolicitanteFisico>) filterService.findBySqlFilter(solicitantesSqlFilter);
					if(!solicitantesList.isEmpty()){
						for (VwSolicitanteFisico vwSolicitanteFisico : solicitantesList) {
							if(vwSolicitanteFisico.getBurosAutenticados() != null && vwSolicitanteFisico.getProspectoFisico() != null){
								nvoScoringManejador.extraeDatosBurosAut(prospectoOperaciones.getIdProsOper(), "PRUEBA");
								cont++;
								System.out.println("PRUEBA: "+cont+": "+prospectoOperaciones.getIdProsOper());
							}
						}					
					}
					
				}
			}
			
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("Al Ingresar a la pantalla DictamenPldAction, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}
		return mapping.findForward(forma.getForward());
	}
	
	
	
	
	
	
	
	
	
	
	@SuppressWarnings("unchecked")
	public ActionForward guardarComisionTotalCovidMarzo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			String fechaInicioMarzo= "01/03/2020";
			Date   fechaInicioMarzoDate = Parser.mkDate(fechaInicioMarzo);
			String fechaInteresMarzo = "01/09/2020";
			Date   fechaInteresMarzoDate = Parser.mkDate(fechaInteresMarzo);
			 
			Long cont = 0L;
			List<FmatfTContingenciaDetalle> listaContingencia = (List<FmatfTContingenciaDetalle>)
			siafaManejador.findByProperties(FmatfTContingenciaDetalle.class, "fechaInicio = ? and meses = 6 ",fechaInicioMarzoDate);
			if(!listaContingencia.isEmpty()){
				for (FmatfTContingenciaDetalle element : listaContingencia) {
				Operaciones operaciones = 
					(Operaciones) getSiafaManejador().findUniqueByProperties(Operaciones.class, "idOper = ? ", 
							new Long(element.getId().getIdOper()));
				VwProsVehiculoCotizacion vwProsVehiculoCotizacion = 
					(VwProsVehiculoCotizacion) getSiafaManejador().findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());
				Cotizaciones cotizaciones = 
					(Cotizaciones) getSiafaManejador().findUniqueByProperties(Cotizaciones.class, "idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
				cotizaciones.setFechaInicioCarencia(fechaInteresMarzoDate);
				siafaManejador.guardar(cotizaciones);
				cont++;
				System.out.println("contador "+cont);
				}
			}
			System.out.println("guardarComisionTotalCovidMarzo finalizado");
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("guardarComisionTotalCovidMarzo, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
	
	@SuppressWarnings("unchecked")
	public ActionForward guardarComisionTotalCovidMarzoFaseDos(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			String fechaInicioMarzo= "01/03/2020";
			Date   fechaInicioMarzoDate = Parser.mkDate(fechaInicioMarzo);
			String fechaInteresMarzo = "01/08/2020";
			Date   fechaInteresMarzoDate = Parser.mkDate(fechaInteresMarzo);
			 
			Long cont = 0L;
			List<FmatfTContingenciaDetalle> listaContingencia = (List<FmatfTContingenciaDetalle>)
			siafaManejador.findByProperties(FmatfTContingenciaDetalle.class, "fechaInicio = ?  and operaciones.idOper in(35390,35400) ",fechaInicioMarzoDate);
			if(!listaContingencia .isEmpty()){
				for (FmatfTContingenciaDetalle element : listaContingencia) {
				Operaciones operaciones = 
					(Operaciones) getSiafaManejador().findUniqueByProperties(Operaciones.class, "idOper = ? ", 
							new Long(element.getId().getIdOper()));
				VwProsVehiculoCotizacion vwProsVehiculoCotizacion = 
					(VwProsVehiculoCotizacion) getSiafaManejador().findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());
				Cotizaciones cotizaciones = 
					(Cotizaciones) getSiafaManejador().findUniqueByProperties(Cotizaciones.class, "idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
				cotizaciones.setFechaInicioCarencia(fechaInteresMarzoDate);
				siafaManejador.guardar(cotizaciones);
				cont++;
				System.out.println("contador "+cont);
				}
			}
			System.out.println("guardarComisionTotalCovidMarzo finalizado");
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("guardarComisionTotalCovidMarzo, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
	
	@SuppressWarnings("unchecked")
	public ActionForward guardarComisionTotalCovidAbril(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			String fechaInicioMarzo= "01/04/2020";
			Date   fechaInicioMarzoDate = Parser.mkDate(fechaInicioMarzo);
			String fechaInteresMarzo = "01/10/2020";
			Date   fechaInteresMarzoDate = Parser.mkDate(fechaInteresMarzo);
			Long cont = 0L;
			
			List<FmatfTContingenciaDetalle> listaContingencia = (List<FmatfTContingenciaDetalle>)
			siafaManejador.findByProperties(FmatfTContingenciaDetalle.class, "fechaInicio = ? and meses = 6 ",fechaInicioMarzoDate);
			if(!listaContingencia.isEmpty()){
				for (FmatfTContingenciaDetalle element : listaContingencia) {
				Operaciones operaciones = 
					(Operaciones) getSiafaManejador().findUniqueByProperties(Operaciones.class, "idOper = ? ", 
							new Long(element.getId().getIdOper()));
				VwProsVehiculoCotizacion vwProsVehiculoCotizacion = 
					(VwProsVehiculoCotizacion) getSiafaManejador().findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());
				Cotizaciones cotizaciones = 
					(Cotizaciones) getSiafaManejador().findUniqueByProperties(Cotizaciones.class, "idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
				cotizaciones.setFechaInicioCarencia(fechaInteresMarzoDate);
				siafaManejador.guardar(cotizaciones);
				cont++;
				System.out.println("contador "+cont);
			
				}
			}
			
				forma.setForward("exito");
		} catch (Exception e) {
			log.error("guardarComisionTotalCovidAbril, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
	@SuppressWarnings("unchecked")
	public ActionForward guardarComisionTotalCovidMayo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			String fechaInicioMarzo= "01/05/2020";
			Date   fechaInicioMarzoDate = Parser.mkDate(fechaInicioMarzo);
			String fechaInteresMarzo = "01/09/2020";
			Date   fechaInteresMarzoDate = Parser.mkDate(fechaInteresMarzo);
			 
			Long cont = 0L;
			List<FmatfTContingenciaDetalle> listaContingencia = (List<FmatfTContingenciaDetalle>)
			siafaManejador.findByProperties(FmatfTContingenciaDetalle.class, "fechaInicio = ? and meses = 4 ",fechaInicioMarzoDate);
			if(!listaContingencia.isEmpty()){
				for (FmatfTContingenciaDetalle element : listaContingencia) {
				Operaciones operaciones = 
					(Operaciones) getSiafaManejador().findUniqueByProperties(Operaciones.class, "idOper = ? ", 
							new Long(element.getId().getIdOper()));
				VwProsVehiculoCotizacion vwProsVehiculoCotizacion = 
					(VwProsVehiculoCotizacion) getSiafaManejador().findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());
				Cotizaciones cotizaciones = 
					(Cotizaciones) getSiafaManejador().findUniqueByProperties(Cotizaciones.class, "idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
				cotizaciones.setFechaInicioCarencia(fechaInteresMarzoDate);
				siafaManejador.guardar(cotizaciones);
				cont++;
				System.out.println("contador "+cont);
				
				}
			}
				forma.setForward("exito");
		} catch (Exception e) {
			log.error("guardarComisionTotalCovidMayo, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	@SuppressWarnings("unchecked")
	public ActionForward guardarComisionTotalCovidMayoSeis(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			String fechaInicioMarzo= "01/05/2020";
			Date   fechaInicioMarzoDate = Parser.mkDate(fechaInicioMarzo);
			String fechaInteresMarzo = "01/11/2020";
			Date   fechaInteresMarzoDate = Parser.mkDate(fechaInteresMarzo);
			 
			Long cont = 0L;
			List<FmatfTContingenciaDetalle> listaContingencia = (List<FmatfTContingenciaDetalle>)
			siafaManejador.findByProperties(FmatfTContingenciaDetalle.class, "fechaInicio = ? and meses = 6 ",fechaInicioMarzoDate);
			if(!listaContingencia.isEmpty()){
				for (FmatfTContingenciaDetalle element : listaContingencia) {
				Operaciones operaciones = 
					(Operaciones) getSiafaManejador().findUniqueByProperties(Operaciones.class, "idOper = ? ", 
							new Long(element.getId().getIdOper()));
				VwProsVehiculoCotizacion vwProsVehiculoCotizacion = 
					(VwProsVehiculoCotizacion) getSiafaManejador().findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());
				Cotizaciones cotizaciones = 
					(Cotizaciones) getSiafaManejador().findUniqueByProperties(Cotizaciones.class, "idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
				cotizaciones.setFechaInicioCarencia(fechaInteresMarzoDate);
				siafaManejador.guardar(cotizaciones);
				cont++;
				System.out.println("contador "+cont);
				
				}
			}
				forma.setForward("exito");
		} catch (Exception e) {
			log.error("guardarComisionTotalCovidMayoSeis, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	@SuppressWarnings("unchecked")
	public ActionForward guardarComisionParcialCovidMarzo(ActionMapping mapping, ActionForm form, 
			HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			
			String fechaInicioMarzo= "01/03/2020";
			Date fechaInicioMarzoDate = Parser.mkDate(fechaInicioMarzo);
			
			String fechaInteresMarzo= "01/09/2020";
			Date fechaInteresDateMarzo = Parser.mkDate(fechaInteresMarzo);
			
			List<FmatfTContingenciaDetalle> listaContingencia = (List<FmatfTContingenciaDetalle>)
			siafaManejador.findByProperties(FmatfTContingenciaDetalle.class, "fechaInicio = ? and meses = 6 ",fechaInicioMarzoDate);
			Long cont = 0L;

			if(!listaContingencia.isEmpty()){
				for (FmatfTContingenciaDetalle element : listaContingencia) {
					
					Operaciones operaciones = 
						(Operaciones) getSiafaManejador().findUniqueByProperties(Operaciones.class, 
								"idOper = ? ", new Long(element.getId().getIdOper()));
					ProspectoOperaciones prospectoOperaciones = 
						(ProspectoOperaciones) getSiafaManejador().findUniqueByProperties(ProspectoOperaciones.class, 
								"idProsOper = ? and catStatusOperacion.cveStatus in(7L,8L,25L) ", new Long(operaciones.getProspectoOperaciones().getIdProsOper()));
					VwProsVehiculoCotizacion vwProsVehiculoCotizacion = 
						(VwProsVehiculoCotizacion) getSiafaManejador().findUniqueByProperties(VwProsVehiculoCotizacion.class,
								"idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());
					Cotizaciones cotizaciones = 
						(Cotizaciones) getSiafaManejador().findUniqueByProperties
						(Cotizaciones.class, "idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());

					List<Amortizaciones> consultalist = (List<Amortizaciones>) 
					getSiafaManejador().findByProperties(Amortizaciones.class, "id.operaciones.idOper = ? " +
							"and fechaInicio >= ? order by id.numeroRecibo asc ",new Long(element.getId().getIdOper()),fechaInteresDateMarzo );
					
					
					
					if(prospectoOperaciones!=null){
						
						
						Long tamanioTablaNueva = 0L;
						if(!consultalist.isEmpty()){
							for (Amortizaciones elemento : consultalist) {
									if(elemento.getInteres() >  0.0 ){
										tamanioTablaNueva++;
									}
							}
						}
						Long reciboFinalResiduo = 0L;
						Date fechaInicio =null;

						Double comisionFinalUltimoRecibo = 0.0;
						Double ivaFinalUltimoRecibo =0.0;

						Double comisionParcial = 0.0;
						Double ivaComisionParcial = 0.0;

						Double comisionBaseNuevaCalculo = 0.0;
						Double comisionIvaBaseNuevaCalculo = 0.0;

						Double comisionBase = cotizaciones.getComisionInteresTotal();
						Double ivaBase = cotizaciones.getComisionIvaTotal();
						
						comisionBaseNuevaCalculo = comisionBase - 0.0;
						comisionIvaBaseNuevaCalculo = ivaBase - 0.0;
						
						comisionParcial = (comisionBaseNuevaCalculo/tamanioTablaNueva-SiafaConstantes.UNO_LONG);
						comisionParcial = Parser.round6(comisionParcial);
						ivaComisionParcial = (comisionIvaBaseNuevaCalculo/tamanioTablaNueva-SiafaConstantes.UNO_LONG);
						ivaComisionParcial = Parser.round6(ivaComisionParcial);
						
						int comisionInt =(int)comisionParcial.doubleValue(); 
						comisionParcial = new Double(comisionInt);
						
						int ivaInt =(int)ivaComisionParcial.doubleValue(); 
						ivaComisionParcial = new Double(ivaInt);
						
						Double comisionUltimoRecibo =comisionParcial * (tamanioTablaNueva-SiafaConstantes.UNO_LONG);
						comisionFinalUltimoRecibo =0.0 + comisionUltimoRecibo;
						comisionFinalUltimoRecibo = comisionBase-comisionFinalUltimoRecibo;
						comisionFinalUltimoRecibo = Parser.round6(comisionFinalUltimoRecibo);
						
						Double ivaUltimoRecibo =ivaComisionParcial * (tamanioTablaNueva-SiafaConstantes.UNO_LONG);
						ivaFinalUltimoRecibo = 0.0 + ivaUltimoRecibo;
						ivaFinalUltimoRecibo = ivaBase-ivaFinalUltimoRecibo;
						ivaFinalUltimoRecibo = Parser.round6(ivaFinalUltimoRecibo);
						
						Collections.reverse(consultalist);
						if(!consultalist.isEmpty()){
							reciboFinalResiduo = consultalist.get(0).getId().getNumeroRecibo();
						}
				
						Collections.reverse(consultalist);
						
						if(new Double(0.0).equals(ivaBase)){
							ivaComisionParcial = 0.0;
							ivaFinalUltimoRecibo = 0.0;
						}

						
						for (Amortizaciones elementa : consultalist) {
							//if(element.getNumeroRecibo() >=  numeroRecibo){
								FmatfTBitComisionInteres fmatfTBitComisionInteres = new FmatfTBitComisionInteres();
								if(elementa.getInteres() <= 0.0 ){
									if(SiafaConstantes.CERO_LONG.equals(tamanioTablaNueva)){
										if(reciboFinalResiduo.equals(elementa.getNumeroRecibo())){
											fmatfTBitComisionInteres.setComision(comisionFinalUltimoRecibo);
											fmatfTBitComisionInteres.setIva_comision(ivaFinalUltimoRecibo);
										}else{
											fmatfTBitComisionInteres.setComision(comisionParcial);
											fmatfTBitComisionInteres.setIva_comision(ivaComisionParcial);

										}
										fmatfTBitComisionInteres.setPagoCapitalActivo("LIQUIDACION");
									}else{
										if(reciboFinalResiduo.equals(elementa.getNumeroRecibo())){
											fmatfTBitComisionInteres.setComision(comisionFinalUltimoRecibo);
											fmatfTBitComisionInteres.setIva_comision(ivaFinalUltimoRecibo);
										}else{
											fmatfTBitComisionInteres.setComision(0.0);
											fmatfTBitComisionInteres.setIva_comision(0.0);
										}
										fmatfTBitComisionInteres.setPagoCapitalActivo(SiafaConstantes.ACTIVO);
									}
									
								}else{
									if(reciboFinalResiduo.equals(elementa.getNumeroRecibo())){
										fmatfTBitComisionInteres.setComision(comisionFinalUltimoRecibo);
										fmatfTBitComisionInteres.setIva_comision(ivaFinalUltimoRecibo);
									}else{
										fmatfTBitComisionInteres.setComision(comisionParcial);
										fmatfTBitComisionInteres.setIva_comision(ivaComisionParcial);

									}					
								}
								fmatfTBitComisionInteres.setFechaAuditoria(new Date());
								fmatfTBitComisionInteres.setFechaEntrada(element.getFechaInicio());
								Date fechaFin =Parser.obtenerFechaFin(fmatfTBitComisionInteres.getFechaEntrada());
								fechaInicio = FechaUtil.sumarDias(fechaFin, 1);
								fechaFin = FechaUtil.ultimoDiaMes(fechaInicio);
			
								fmatfTBitComisionInteres.setRecibo(elementa.getNumeroRecibo());
								fmatfTBitComisionInteres.setProspectoOperaciones(new ProspectoOperaciones(operaciones.getProspectoOperaciones().getIdProsOper()));
								fmatfTBitComisionInteres.setOperaciones(new Operaciones(operaciones.getIdOper()));
								siafaManejador.guardar(fmatfTBitComisionInteres);
								//siafaManejador.flush();
						//	}
						}
						
						
						
						
						
					}
					
					
					
					

					cont++;
					System.out.println(element.getId().getIdOper()+"contador "+cont);
					//break;
				}
			}
			System.out.println("termino guardarComisionParcialCovidMarzo");
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("guardarComisionParcialCovidMarzo, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
	
	@SuppressWarnings("unchecked")
	public ActionForward guardarComisionParcialCovidMarzoFaseDos(ActionMapping mapping, ActionForm form, 
			HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			
			String fechaInicioMarzo= "01/03/2020";
			Date fechaInicioMarzoDate = Parser.mkDate(fechaInicioMarzo);
			
			String fechaInteresMarzo= "01/08/2020";
			Date fechaInteresDateMarzo = Parser.mkDate(fechaInteresMarzo);
			
			List<FmatfTContingenciaDetalle> listaContingencia = (List<FmatfTContingenciaDetalle>)
			siafaManejador.findByProperties(FmatfTContingenciaDetalle.class, "fechaInicio = ? and operaciones.idOper in(35390,35400) ",fechaInicioMarzoDate);
			Long cont = 0L;

			if(!listaContingencia.isEmpty()){
				for (FmatfTContingenciaDetalle element : listaContingencia) {
					
					Operaciones operaciones = 
						(Operaciones) getSiafaManejador().findUniqueByProperties(Operaciones.class, 
								"idOper = ? ", new Long(element.getId().getIdOper()));
					ProspectoOperaciones prospectoOperaciones = 
						(ProspectoOperaciones) getSiafaManejador().findUniqueByProperties(ProspectoOperaciones.class, 
								"idProsOper = ? and catStatusOperacion.cveStatus in(7L,8L,25L) ", new Long(operaciones.getProspectoOperaciones().getIdProsOper()));
					VwProsVehiculoCotizacion vwProsVehiculoCotizacion = 
						(VwProsVehiculoCotizacion) getSiafaManejador().findUniqueByProperties(VwProsVehiculoCotizacion.class,
								"idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());
					Cotizaciones cotizaciones = 
						(Cotizaciones) getSiafaManejador().findUniqueByProperties
						(Cotizaciones.class, "idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());

					List<Amortizaciones> consultalist = (List<Amortizaciones>) 
					getSiafaManejador().findByProperties(Amortizaciones.class, "id.operaciones.idOper = ? " +
							"and fechaInicio >= ? order by id.numeroRecibo asc ",new Long(element.getId().getIdOper()),fechaInteresDateMarzo );
					
					
					
					if(prospectoOperaciones!=null){
						
						
						Long tamanioTablaNueva = 0L;
						if(!consultalist.isEmpty()){
							for (Amortizaciones elemento : consultalist) {
									if(elemento.getInteres() >  0.0 ){
										tamanioTablaNueva++;
									}
							}
						}
						Long reciboFinalResiduo = 0L;
						Date fechaInicio =null;

						Double comisionFinalUltimoRecibo = 0.0;
						Double ivaFinalUltimoRecibo =0.0;

						Double comisionParcial = 0.0;
						Double ivaComisionParcial = 0.0;

						Double comisionBaseNuevaCalculo = 0.0;
						Double comisionIvaBaseNuevaCalculo = 0.0;

						Double comisionBase = cotizaciones.getComisionInteresTotal();
						Double ivaBase = cotizaciones.getComisionIvaTotal();
						
						comisionBaseNuevaCalculo = comisionBase - 0.0;
						comisionIvaBaseNuevaCalculo = ivaBase - 0.0;
						
						comisionParcial = (comisionBaseNuevaCalculo/tamanioTablaNueva-SiafaConstantes.UNO_LONG);
						comisionParcial = Parser.round6(comisionParcial);
						ivaComisionParcial = (comisionIvaBaseNuevaCalculo/tamanioTablaNueva-SiafaConstantes.UNO_LONG);
						ivaComisionParcial = Parser.round6(ivaComisionParcial);
						
						int comisionInt =(int)comisionParcial.doubleValue(); 
						comisionParcial = new Double(comisionInt);
						
						int ivaInt =(int)ivaComisionParcial.doubleValue(); 
						ivaComisionParcial = new Double(ivaInt);
						
						Double comisionUltimoRecibo =comisionParcial * (tamanioTablaNueva-SiafaConstantes.UNO_LONG);
						comisionFinalUltimoRecibo =0.0 + comisionUltimoRecibo;
						comisionFinalUltimoRecibo = comisionBase-comisionFinalUltimoRecibo;
						comisionFinalUltimoRecibo = Parser.round6(comisionFinalUltimoRecibo);
						
						Double ivaUltimoRecibo =ivaComisionParcial * (tamanioTablaNueva-SiafaConstantes.UNO_LONG);
						ivaFinalUltimoRecibo = 0.0 + ivaUltimoRecibo;
						ivaFinalUltimoRecibo = ivaBase-ivaFinalUltimoRecibo;
						ivaFinalUltimoRecibo = Parser.round6(ivaFinalUltimoRecibo);
						
						Collections.reverse(consultalist);
						if(!consultalist.isEmpty()){
							reciboFinalResiduo = consultalist.get(0).getId().getNumeroRecibo();
						}
				
						Collections.reverse(consultalist);
						
						if(new Double(0.0).equals(ivaBase)){
							ivaComisionParcial = 0.0;
							ivaFinalUltimoRecibo = 0.0;
						}

						
						for (Amortizaciones elementa : consultalist) {
							//if(element.getNumeroRecibo() >=  numeroRecibo){
								FmatfTBitComisionInteres fmatfTBitComisionInteres = new FmatfTBitComisionInteres();
								if(elementa.getInteres() <= 0.0 ){
									if(SiafaConstantes.CERO_LONG.equals(tamanioTablaNueva)){
										if(reciboFinalResiduo.equals(elementa.getNumeroRecibo())){
											fmatfTBitComisionInteres.setComision(comisionFinalUltimoRecibo);
											fmatfTBitComisionInteres.setIva_comision(ivaFinalUltimoRecibo);
										}else{
											fmatfTBitComisionInteres.setComision(comisionParcial);
											fmatfTBitComisionInteres.setIva_comision(ivaComisionParcial);

										}
										fmatfTBitComisionInteres.setPagoCapitalActivo("LIQUIDACION");
									}else{
										if(reciboFinalResiduo.equals(elementa.getNumeroRecibo())){
											fmatfTBitComisionInteres.setComision(comisionFinalUltimoRecibo);
											fmatfTBitComisionInteres.setIva_comision(ivaFinalUltimoRecibo);
										}else{
											fmatfTBitComisionInteres.setComision(0.0);
											fmatfTBitComisionInteres.setIva_comision(0.0);
										}
										fmatfTBitComisionInteres.setPagoCapitalActivo(SiafaConstantes.ACTIVO);
									}
									
								}else{
									if(reciboFinalResiduo.equals(elementa.getNumeroRecibo())){
										fmatfTBitComisionInteres.setComision(comisionFinalUltimoRecibo);
										fmatfTBitComisionInteres.setIva_comision(ivaFinalUltimoRecibo);
									}else{
										fmatfTBitComisionInteres.setComision(comisionParcial);
										fmatfTBitComisionInteres.setIva_comision(ivaComisionParcial);

									}					
								}
								fmatfTBitComisionInteres.setFechaAuditoria(new Date());
								fmatfTBitComisionInteres.setFechaEntrada(element.getFechaInicio());
								Date fechaFin =Parser.obtenerFechaFin(fmatfTBitComisionInteres.getFechaEntrada());
								fechaInicio = FechaUtil.sumarDias(fechaFin, 1);
								fechaFin = FechaUtil.ultimoDiaMes(fechaInicio);
			
								fmatfTBitComisionInteres.setRecibo(elementa.getNumeroRecibo());
								fmatfTBitComisionInteres.setProspectoOperaciones(new ProspectoOperaciones(operaciones.getProspectoOperaciones().getIdProsOper()));
								fmatfTBitComisionInteres.setOperaciones(new Operaciones(operaciones.getIdOper()));
								siafaManejador.guardar(fmatfTBitComisionInteres);
								//siafaManejador.flush();
						//	}
						}
						
						
						
						
						
					}
					
					
					
					

					cont++;
					System.out.println(element.getId().getIdOper()+"contador "+cont);
					//break;
				}
			}
			System.out.println("termino guardarComisionParcialCovidMarzo");
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("guardarComisionParcialCovidMarzo, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
	
	@SuppressWarnings("unchecked")
	public ActionForward guardarComisionParcialCovidAbril(ActionMapping mapping, ActionForm form, 
			HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			
			String fechaInicioMarzo= "01/04/2020";
			Date fechaInicioMarzoDate = Parser.mkDate(fechaInicioMarzo);
			
			String fechaInteresMarzo= "01/10/2020";
			Date fechaInteresDateMarzo = Parser.mkDate(fechaInteresMarzo);
			
			List<FmatfTContingenciaDetalle> listaContingencia = (List<FmatfTContingenciaDetalle>)
			siafaManejador.findByProperties(FmatfTContingenciaDetalle.class, "fechaInicio = ? and meses = 6  ",fechaInicioMarzoDate);
			Long cont = 0L;

			if(!listaContingencia.isEmpty()){
				for (FmatfTContingenciaDetalle element : listaContingencia) {
					
					Operaciones operaciones = 
						(Operaciones) getSiafaManejador().findUniqueByProperties(Operaciones.class, 
								"idOper = ? ", new Long(element.getId().getIdOper()));
					ProspectoOperaciones prospectoOperaciones = 
						(ProspectoOperaciones) getSiafaManejador().findUniqueByProperties(ProspectoOperaciones.class, 
								"idProsOper = ? and catStatusOperacion.cveStatus in(7L,8L,25L) ", new Long(operaciones.getProspectoOperaciones().getIdProsOper()));
					VwProsVehiculoCotizacion vwProsVehiculoCotizacion = 
						(VwProsVehiculoCotizacion) getSiafaManejador().findUniqueByProperties(VwProsVehiculoCotizacion.class,
								"idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());
					Cotizaciones cotizaciones = 
						(Cotizaciones) getSiafaManejador().findUniqueByProperties
						(Cotizaciones.class, "idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());

					
					if(prospectoOperaciones!=null){
						
						List<Amortizaciones> consultalist = (List<Amortizaciones>) 
						getSiafaManejador().findByProperties(Amortizaciones.class, "id.operaciones.idOper = ? " +
								"and fechaInicio >= ? order by id.numeroRecibo asc ",new Long(element.getId().getIdOper()),fechaInteresDateMarzo );
						
						Long tamanioTablaNueva = 0L;
						if(!consultalist.isEmpty()){
							for (Amortizaciones elemento : consultalist) {
									if(elemento.getInteres() >  0.0 ){
										tamanioTablaNueva++;
									}
							}
						}
						Long reciboFinalResiduo = 0L;
						Date fechaInicio =null;

						Double comisionFinalUltimoRecibo = 0.0;
						Double ivaFinalUltimoRecibo =0.0;

						Double comisionParcial = 0.0;
						Double ivaComisionParcial = 0.0;

						Double comisionBaseNuevaCalculo = 0.0;
						Double comisionIvaBaseNuevaCalculo = 0.0;

						Double comisionBase = cotizaciones.getComisionInteresTotal();
						Double ivaBase = cotizaciones.getComisionIvaTotal();
						
						comisionBaseNuevaCalculo = comisionBase - 0.0;
						comisionIvaBaseNuevaCalculo = ivaBase - 0.0;
						
						comisionParcial = (comisionBaseNuevaCalculo/tamanioTablaNueva-SiafaConstantes.UNO_LONG);
						comisionParcial = Parser.round6(comisionParcial);
						ivaComisionParcial = (comisionIvaBaseNuevaCalculo/tamanioTablaNueva-SiafaConstantes.UNO_LONG);
						ivaComisionParcial = Parser.round6(ivaComisionParcial);
						
						int comisionInt =(int)comisionParcial.doubleValue(); 
						comisionParcial = new Double(comisionInt);
						
						int ivaInt =(int)ivaComisionParcial.doubleValue(); 
						ivaComisionParcial = new Double(ivaInt);
						
						Double comisionUltimoRecibo =comisionParcial * (tamanioTablaNueva-SiafaConstantes.UNO_LONG);
						comisionFinalUltimoRecibo =0.0 + comisionUltimoRecibo;
						comisionFinalUltimoRecibo = comisionBase-comisionFinalUltimoRecibo;
						comisionFinalUltimoRecibo = Parser.round6(comisionFinalUltimoRecibo);
						
						Double ivaUltimoRecibo =ivaComisionParcial * (tamanioTablaNueva-SiafaConstantes.UNO_LONG);
						ivaFinalUltimoRecibo = 0.0 + ivaUltimoRecibo;
						ivaFinalUltimoRecibo = ivaBase-ivaFinalUltimoRecibo;
						ivaFinalUltimoRecibo = Parser.round6(ivaFinalUltimoRecibo);
						
						Collections.reverse(consultalist);
						if(!consultalist.isEmpty()){
							reciboFinalResiduo = consultalist.get(0).getId().getNumeroRecibo();
						}
				
						if(new Double(0.0).equals(ivaBase)){
							ivaComisionParcial = 0.0;
							ivaFinalUltimoRecibo = 0.0;
						}

						
						for (Amortizaciones elementa : consultalist) {
							//if(element.getNumeroRecibo() >=  numeroRecibo){
								FmatfTBitComisionInteres fmatfTBitComisionInteres = new FmatfTBitComisionInteres();
								if(elementa.getInteres() <= 0.0 ){
									if(SiafaConstantes.CERO_LONG.equals(tamanioTablaNueva)){
										if(reciboFinalResiduo.equals(elementa.getNumeroRecibo())){
											fmatfTBitComisionInteres.setComision(comisionFinalUltimoRecibo);
											fmatfTBitComisionInteres.setIva_comision(ivaFinalUltimoRecibo);
										}else{
											fmatfTBitComisionInteres.setComision(comisionParcial);
											fmatfTBitComisionInteres.setIva_comision(ivaComisionParcial);

										}
										fmatfTBitComisionInteres.setPagoCapitalActivo("LIQUIDACION");
									}else{
										if(reciboFinalResiduo.equals(elementa.getNumeroRecibo())){
											fmatfTBitComisionInteres.setComision(comisionFinalUltimoRecibo);
											fmatfTBitComisionInteres.setIva_comision(ivaFinalUltimoRecibo);
										}else{
											fmatfTBitComisionInteres.setComision(0.0);
											fmatfTBitComisionInteres.setIva_comision(0.0);
										}
										fmatfTBitComisionInteres.setPagoCapitalActivo(SiafaConstantes.ACTIVO);
									}
									
								}else{
									if(reciboFinalResiduo.equals(elementa.getNumeroRecibo())){
										fmatfTBitComisionInteres.setComision(comisionFinalUltimoRecibo);
										fmatfTBitComisionInteres.setIva_comision(ivaFinalUltimoRecibo);
									}else{
										fmatfTBitComisionInteres.setComision(comisionParcial);
										fmatfTBitComisionInteres.setIva_comision(ivaComisionParcial);

									}					
								}
								fmatfTBitComisionInteres.setFechaAuditoria(new Date());
								fmatfTBitComisionInteres.setFechaEntrada(element.getFechaInicio());
								Date fechaFin =Parser.obtenerFechaFin(fmatfTBitComisionInteres.getFechaEntrada());
								fechaInicio = FechaUtil.sumarDias(fechaFin, 1);
								fechaFin = FechaUtil.ultimoDiaMes(fechaInicio);
			
								fmatfTBitComisionInteres.setRecibo(elementa.getNumeroRecibo());
								fmatfTBitComisionInteres.setProspectoOperaciones(new ProspectoOperaciones(operaciones.getProspectoOperaciones().getIdProsOper()));
								fmatfTBitComisionInteres.setOperaciones(new Operaciones(operaciones.getIdOper()));
								siafaManejador.guardar(fmatfTBitComisionInteres);
						//	}
						}
						cont++;
						System.out.println(element.getId().getIdOper()+"contador "+cont);
						
						
					}
					
					
					
					

				}
			}
			System.out.println("termino guardarComisionParcialCovidAbril");
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("guardarComisionParcialCovidAbril, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	

	@SuppressWarnings("unchecked")
	public ActionForward guardarComisionParcialCovidMayo(ActionMapping mapping, ActionForm form, 
			HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			
			String fechaInicioMarzo= "01/05/2020";
			Date fechaInicioMarzoDate = Parser.mkDate(fechaInicioMarzo);
			
			String fechaInteresMarzo= "01/09/2020";
			Date fechaInteresDateMarzo = Parser.mkDate(fechaInteresMarzo);
			
			List<FmatfTContingenciaDetalle> listaContingencia = (List<FmatfTContingenciaDetalle>)
			siafaManejador.findByProperties(FmatfTContingenciaDetalle.class, "fechaInicio = ? and meses = 4 ",fechaInicioMarzoDate);
			Long cont = 0L;

			if(!listaContingencia.isEmpty()){
				for (FmatfTContingenciaDetalle element : listaContingencia) {
					
					Operaciones operaciones = 
						(Operaciones) getSiafaManejador().findUniqueByProperties(Operaciones.class, 
								"idOper = ? ", new Long(element.getId().getIdOper()));
					ProspectoOperaciones prospectoOperaciones = 
						(ProspectoOperaciones) getSiafaManejador().findUniqueByProperties(ProspectoOperaciones.class, 
								"idProsOper = ? and catStatusOperacion.cveStatus in(7L,8L,25L) ", new Long(operaciones.getProspectoOperaciones().getIdProsOper()));

					VwProsVehiculoCotizacion vwProsVehiculoCotizacion = 
						(VwProsVehiculoCotizacion) getSiafaManejador().findUniqueByProperties(VwProsVehiculoCotizacion.class,
								"idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());
					Cotizaciones cotizaciones = 
						(Cotizaciones) getSiafaManejador().findUniqueByProperties
						(Cotizaciones.class, "idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());

					
					if(prospectoOperaciones!=null){
						
									List<Amortizaciones> consultalist = (List<Amortizaciones>) 
						getSiafaManejador().findByProperties(Amortizaciones.class, "id.operaciones.idOper = ? " +
								"and fechaInicio >= ? order by id.numeroRecibo asc ",new Long(element.getId().getIdOper()),fechaInteresDateMarzo );
						
						Long tamanioTablaNueva = 0L;
						if(!consultalist.isEmpty()){
							for (Amortizaciones elemento : consultalist) {
									if(elemento.getInteres() >  0.0){
										tamanioTablaNueva++;
									}
							}
						}
						Long reciboFinalResiduo = 0L;
						Date fechaInicio =null;

						Double comisionFinalUltimoRecibo = 0.0;
						Double ivaFinalUltimoRecibo =0.0;

						Double comisionParcial = 0.0;
						Double ivaComisionParcial = 0.0;

						Double comisionBaseNuevaCalculo = 0.0;
						Double comisionIvaBaseNuevaCalculo = 0.0;

						Double comisionBase = cotizaciones.getComisionInteresTotal();
						Double ivaBase = cotizaciones.getComisionIvaTotal();
						
						comisionBaseNuevaCalculo = comisionBase - 0.0;
						comisionIvaBaseNuevaCalculo = ivaBase - 0.0;
						
						comisionParcial = (comisionBaseNuevaCalculo/tamanioTablaNueva-SiafaConstantes.UNO_LONG);
						comisionParcial = Parser.round6(comisionParcial);
						ivaComisionParcial = (comisionIvaBaseNuevaCalculo/tamanioTablaNueva-SiafaConstantes.UNO_LONG);
						ivaComisionParcial = Parser.round6(ivaComisionParcial);
						
						int comisionInt =(int)comisionParcial.doubleValue(); 
						comisionParcial = new Double(comisionInt);
						
						int ivaInt =(int)ivaComisionParcial.doubleValue(); 
						ivaComisionParcial = new Double(ivaInt);
						
						Double comisionUltimoRecibo =comisionParcial * (tamanioTablaNueva-SiafaConstantes.UNO_LONG);
						comisionFinalUltimoRecibo =0.0 + comisionUltimoRecibo;
						comisionFinalUltimoRecibo = comisionBase-comisionFinalUltimoRecibo;
						comisionFinalUltimoRecibo = Parser.round6(comisionFinalUltimoRecibo);
						
						Double ivaUltimoRecibo =ivaComisionParcial * (tamanioTablaNueva-SiafaConstantes.UNO_LONG);
						ivaFinalUltimoRecibo = 0.0 + ivaUltimoRecibo;
						ivaFinalUltimoRecibo = ivaBase-ivaFinalUltimoRecibo;
						ivaFinalUltimoRecibo = Parser.round6(ivaFinalUltimoRecibo);
						
						Collections.reverse(consultalist);
						if(!consultalist.isEmpty()){
							reciboFinalResiduo = consultalist.get(0).getId().getNumeroRecibo();
						}
				
						if(new Double(0.0).equals(ivaBase)){
							ivaComisionParcial = 0.0;
							ivaFinalUltimoRecibo = 0.0;
						}

						
						for (Amortizaciones elementa : consultalist) {
							//if(element.getNumeroRecibo() >=  numeroRecibo){
								FmatfTBitComisionInteres fmatfTBitComisionInteres = new FmatfTBitComisionInteres();
								if(elementa.getInteres() <= 0.0 ){
									if(SiafaConstantes.CERO_LONG.equals(tamanioTablaNueva)){
										if(reciboFinalResiduo.equals(elementa.getNumeroRecibo())){
											fmatfTBitComisionInteres.setComision(comisionFinalUltimoRecibo);
											fmatfTBitComisionInteres.setIva_comision(ivaFinalUltimoRecibo);
										}else{
											fmatfTBitComisionInteres.setComision(comisionParcial);
											fmatfTBitComisionInteres.setIva_comision(ivaComisionParcial);

										}
										fmatfTBitComisionInteres.setPagoCapitalActivo("LIQUIDACION");
									}else{
										if(reciboFinalResiduo.equals(elementa.getNumeroRecibo())){
											fmatfTBitComisionInteres.setComision(comisionFinalUltimoRecibo);
											fmatfTBitComisionInteres.setIva_comision(ivaFinalUltimoRecibo);
										}else{
											fmatfTBitComisionInteres.setComision(0.0);
											fmatfTBitComisionInteres.setIva_comision(0.0);
										}
										fmatfTBitComisionInteres.setPagoCapitalActivo(SiafaConstantes.ACTIVO);
									}
									
								}else{
									if(reciboFinalResiduo.equals(elementa.getNumeroRecibo())){
										fmatfTBitComisionInteres.setComision(comisionFinalUltimoRecibo);
										fmatfTBitComisionInteres.setIva_comision(ivaFinalUltimoRecibo);
									}else{
										fmatfTBitComisionInteres.setComision(comisionParcial);
										fmatfTBitComisionInteres.setIva_comision(ivaComisionParcial);

									}					
								}
								fmatfTBitComisionInteres.setFechaAuditoria(new Date());
								fmatfTBitComisionInteres.setFechaEntrada(element.getFechaInicio());
								Date fechaFin =Parser.obtenerFechaFin(fmatfTBitComisionInteres.getFechaEntrada());
								fechaInicio = FechaUtil.sumarDias(fechaFin, 1);
								fechaFin = FechaUtil.ultimoDiaMes(fechaInicio);
			
								fmatfTBitComisionInteres.setRecibo(elementa.getNumeroRecibo());
								fmatfTBitComisionInteres.setProspectoOperaciones(new ProspectoOperaciones(operaciones.getProspectoOperaciones().getIdProsOper()));
								fmatfTBitComisionInteres.setOperaciones(new Operaciones(operaciones.getIdOper()));
								siafaManejador.guardar(fmatfTBitComisionInteres);
						//	}
						}
						cont++;
						System.out.println(element.getId().getIdOper()+"contador "+cont);
						
					}

					
				}
			}
			System.out.println("termino guardarComisionParcialCovidMayo");
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("guardarComisionParcialCovidMayo, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
	@SuppressWarnings("unchecked")
	public ActionForward guardarComisionParcialCovidMayoSeis(ActionMapping mapping, ActionForm form, 
			HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			
			String fechaInicioMarzo= "01/05/2020";
			Date fechaInicioMarzoDate = Parser.mkDate(fechaInicioMarzo);
			
			String fechaInteresMarzo= "01/11/2020";
			Date fechaInteresDateMarzo = Parser.mkDate(fechaInteresMarzo);
			
			List<FmatfTContingenciaDetalle> listaContingencia = (List<FmatfTContingenciaDetalle>)
			siafaManejador.findByProperties(FmatfTContingenciaDetalle.class, "fechaInicio = ? and meses = 6 ",fechaInicioMarzoDate);
			Long cont = 0L;

			if(!listaContingencia.isEmpty()){
				for (FmatfTContingenciaDetalle element : listaContingencia) {
					
					Operaciones operaciones = 
						(Operaciones) getSiafaManejador().findUniqueByProperties(Operaciones.class, 
								"idOper = ? ", new Long(element.getId().getIdOper()));
					ProspectoOperaciones prospectoOperaciones = 
						(ProspectoOperaciones) getSiafaManejador().findUniqueByProperties(ProspectoOperaciones.class, 
								"idProsOper = ? and catStatusOperacion.cveStatus in(7L,8L,25L) ", new Long(operaciones.getProspectoOperaciones().getIdProsOper()));

					VwProsVehiculoCotizacion vwProsVehiculoCotizacion = 
						(VwProsVehiculoCotizacion) getSiafaManejador().findUniqueByProperties(VwProsVehiculoCotizacion.class,
								"idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());
					Cotizaciones cotizaciones = 
						(Cotizaciones) getSiafaManejador().findUniqueByProperties
						(Cotizaciones.class, "idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());

					
					if(prospectoOperaciones!=null){
						
									List<Amortizaciones> consultalist = (List<Amortizaciones>) 
						getSiafaManejador().findByProperties(Amortizaciones.class, "id.operaciones.idOper = ? " +
								"and fechaInicio >= ? order by id.numeroRecibo asc ",new Long(element.getId().getIdOper()),fechaInteresDateMarzo );
						
						Long tamanioTablaNueva = 0L;
						if(!consultalist.isEmpty()){
							for (Amortizaciones elemento : consultalist) {
									if(elemento.getInteres() >  0.0){
										tamanioTablaNueva++;
									}
							}
						}
						Long reciboFinalResiduo = 0L;
						Date fechaInicio =null;

						Double comisionFinalUltimoRecibo = 0.0;
						Double ivaFinalUltimoRecibo =0.0;

						Double comisionParcial = 0.0;
						Double ivaComisionParcial = 0.0;

						Double comisionBaseNuevaCalculo = 0.0;
						Double comisionIvaBaseNuevaCalculo = 0.0;

						Double comisionBase = cotizaciones.getComisionInteresTotal();
						Double ivaBase = cotizaciones.getComisionIvaTotal();
						
						comisionBaseNuevaCalculo = comisionBase - 0.0;
						comisionIvaBaseNuevaCalculo = ivaBase - 0.0;
						
						comisionParcial = (comisionBaseNuevaCalculo/tamanioTablaNueva-SiafaConstantes.UNO_LONG);
						comisionParcial = Parser.round6(comisionParcial);
						ivaComisionParcial = (comisionIvaBaseNuevaCalculo/tamanioTablaNueva-SiafaConstantes.UNO_LONG);
						ivaComisionParcial = Parser.round6(ivaComisionParcial);
						
						int comisionInt =(int)comisionParcial.doubleValue(); 
						comisionParcial = new Double(comisionInt);
						
						int ivaInt =(int)ivaComisionParcial.doubleValue(); 
						ivaComisionParcial = new Double(ivaInt);
						
						Double comisionUltimoRecibo =comisionParcial * (tamanioTablaNueva-SiafaConstantes.UNO_LONG);
						comisionFinalUltimoRecibo =0.0 + comisionUltimoRecibo;
						comisionFinalUltimoRecibo = comisionBase-comisionFinalUltimoRecibo;
						comisionFinalUltimoRecibo = Parser.round6(comisionFinalUltimoRecibo);
						
						Double ivaUltimoRecibo =ivaComisionParcial * (tamanioTablaNueva-SiafaConstantes.UNO_LONG);
						ivaFinalUltimoRecibo = 0.0 + ivaUltimoRecibo;
						ivaFinalUltimoRecibo = ivaBase-ivaFinalUltimoRecibo;
						ivaFinalUltimoRecibo = Parser.round6(ivaFinalUltimoRecibo);
						
						Collections.reverse(consultalist);
						if(!consultalist.isEmpty()){
							reciboFinalResiduo = consultalist.get(0).getId().getNumeroRecibo();
						}
				
						if(new Double(0.0).equals(ivaBase)){
							ivaComisionParcial = 0.0;
							ivaFinalUltimoRecibo = 0.0;
						}

						
						for (Amortizaciones elementa : consultalist) {
							//if(element.getNumeroRecibo() >=  numeroRecibo){
								FmatfTBitComisionInteres fmatfTBitComisionInteres = new FmatfTBitComisionInteres();
								if(elementa.getInteres() <= 0.0 ){
									if(SiafaConstantes.CERO_LONG.equals(tamanioTablaNueva)){
										if(reciboFinalResiduo.equals(elementa.getNumeroRecibo())){
											fmatfTBitComisionInteres.setComision(comisionFinalUltimoRecibo);
											fmatfTBitComisionInteres.setIva_comision(ivaFinalUltimoRecibo);
										}else{
											fmatfTBitComisionInteres.setComision(comisionParcial);
											fmatfTBitComisionInteres.setIva_comision(ivaComisionParcial);

										}
										fmatfTBitComisionInteres.setPagoCapitalActivo("LIQUIDACION");
									}else{
										if(reciboFinalResiduo.equals(elementa.getNumeroRecibo())){
											fmatfTBitComisionInteres.setComision(comisionFinalUltimoRecibo);
											fmatfTBitComisionInteres.setIva_comision(ivaFinalUltimoRecibo);
										}else{
											fmatfTBitComisionInteres.setComision(0.0);
											fmatfTBitComisionInteres.setIva_comision(0.0);
										}
										fmatfTBitComisionInteres.setPagoCapitalActivo(SiafaConstantes.ACTIVO);
									}
									
								}else{
									if(reciboFinalResiduo.equals(elementa.getNumeroRecibo())){
										fmatfTBitComisionInteres.setComision(comisionFinalUltimoRecibo);
										fmatfTBitComisionInteres.setIva_comision(ivaFinalUltimoRecibo);
									}else{
										fmatfTBitComisionInteres.setComision(comisionParcial);
										fmatfTBitComisionInteres.setIva_comision(ivaComisionParcial);

									}					
								}
								fmatfTBitComisionInteres.setFechaAuditoria(new Date());
								fmatfTBitComisionInteres.setFechaEntrada(element.getFechaInicio());
								Date fechaFin =Parser.obtenerFechaFin(fmatfTBitComisionInteres.getFechaEntrada());
								fechaInicio = FechaUtil.sumarDias(fechaFin, 1);
								fechaFin = FechaUtil.ultimoDiaMes(fechaInicio);
			
								fmatfTBitComisionInteres.setRecibo(elementa.getNumeroRecibo());
								fmatfTBitComisionInteres.setProspectoOperaciones(new ProspectoOperaciones(operaciones.getProspectoOperaciones().getIdProsOper()));
								fmatfTBitComisionInteres.setOperaciones(new Operaciones(operaciones.getIdOper()));
								siafaManejador.guardar(fmatfTBitComisionInteres);
						//	}
						}
						cont++;
						System.out.println(element.getId().getIdOper()+"contador "+cont);
						
					}

					
				}
			}
			System.out.println("termino guardarComisionParcialCovidMayo");
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("guardarComisionParcialCovidMayo, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	@SuppressWarnings("unchecked")
	public ActionForward guardarComisionParcialOtisSeis(ActionMapping mapping, ActionForm form, 
			HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			
			//String fechaInicioMarzo= "01/05/2020";
			//String fechaInicioMarzo= "01/12/2023";
			String fechaInicioMarzo= "01/11/2023";
			Date fechaInicioMarzoDate = Parser.mkDate(fechaInicioMarzo);
			
			//String fechaInteresMarzo= "01/11/2020";
			//String fechaInteresMarzo= "01/06/2023";
			String fechaInteresMarzo= "01/05/2023";
			Date fechaInteresDateMarzo = Parser.mkDate(fechaInteresMarzo);
			
//			List<FmatfTContingenciaDetalle> listaContingencia = (List<FmatfTContingenciaDetalle>)
//			siafaManejador.findByProperties(FmatfTContingenciaDetalle.class, "fechaInicio = ? and meses = 6 and id.idContingencia = 2 and operaciones.idOper not in (39046) ",fechaInicioMarzoDate);
			List<FmatfTContingenciaDetalle> listaContingencia = (List<FmatfTContingenciaDetalle>)
			siafaManejador.findByProperties(FmatfTContingenciaDetalle.class, "fechaInicio = ? and meses = 6 and id.idContingencia = 2 and operaciones.idOper in (40155) ",fechaInicioMarzoDate);

			Long cont = 0L;

			if(!listaContingencia.isEmpty()){
				for (FmatfTContingenciaDetalle element : listaContingencia) {
					
					Operaciones operaciones = 
						(Operaciones) getSiafaManejador().findUniqueByProperties(Operaciones.class, 
								"idOper = ? ", new Long(element.getId().getIdOper()));
					ProspectoOperaciones prospectoOperaciones = 
						(ProspectoOperaciones) getSiafaManejador().findUniqueByProperties(ProspectoOperaciones.class, 
								"idProsOper = ? and catStatusOperacion.cveStatus in(7L,8L,25L) ", new Long(operaciones.getProspectoOperaciones().getIdProsOper()));

					VwProsVehiculoCotizacion vwProsVehiculoCotizacion = 
						(VwProsVehiculoCotizacion) getSiafaManejador().findUniqueByProperties(VwProsVehiculoCotizacion.class,
								"idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());
					Cotizaciones cotizaciones = 
						(Cotizaciones) getSiafaManejador().findUniqueByProperties
						(Cotizaciones.class, "idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());

					
					if(prospectoOperaciones!=null){
						
									List<Amortizaciones> consultalist = (List<Amortizaciones>) 
						getSiafaManejador().findByProperties(Amortizaciones.class, "id.operaciones.idOper = ? " +
								"and fechaInicio >= ? order by id.numeroRecibo asc ",new Long(element.getId().getIdOper()),fechaInteresDateMarzo );
						
						Long tamanioTablaNueva = 0L;
						if(!consultalist.isEmpty()){
							for (Amortizaciones elemento : consultalist) {
									if(elemento.getInteres() >  0.0){
										tamanioTablaNueva++;
									}
							}
						}
						Long reciboFinalResiduo = 0L;
						Date fechaInicio =null;

						Double comisionFinalUltimoRecibo = 0.0;
						Double ivaFinalUltimoRecibo =0.0;

						Double comisionParcial = 0.0;
						Double ivaComisionParcial = 0.0;

						Double comisionBaseNuevaCalculo = 0.0;
						Double comisionIvaBaseNuevaCalculo = 0.0;

						Double comisionBase = cotizaciones.getComisionInteresTotal();
						Double ivaBase = cotizaciones.getComisionIvaTotal();
						
						comisionBaseNuevaCalculo = comisionBase - 0.0;
						comisionIvaBaseNuevaCalculo = ivaBase - 0.0;
						
						comisionParcial = (comisionBaseNuevaCalculo/tamanioTablaNueva-SiafaConstantes.UNO_LONG);
						comisionParcial = Parser.round6(comisionParcial);
						ivaComisionParcial = (comisionIvaBaseNuevaCalculo/tamanioTablaNueva-SiafaConstantes.UNO_LONG);
						ivaComisionParcial = Parser.round6(ivaComisionParcial);
						
						int comisionInt =(int)comisionParcial.doubleValue(); 
						comisionParcial = new Double(comisionInt);
						
						int ivaInt =(int)ivaComisionParcial.doubleValue(); 
						ivaComisionParcial = new Double(ivaInt);
						
						Double comisionUltimoRecibo =comisionParcial * (tamanioTablaNueva-SiafaConstantes.UNO_LONG);
						comisionFinalUltimoRecibo =0.0 + comisionUltimoRecibo;
						comisionFinalUltimoRecibo = comisionBase-comisionFinalUltimoRecibo;
						comisionFinalUltimoRecibo = Parser.round6(comisionFinalUltimoRecibo);
						
						Double ivaUltimoRecibo =ivaComisionParcial * (tamanioTablaNueva-SiafaConstantes.UNO_LONG);
						ivaFinalUltimoRecibo = 0.0 + ivaUltimoRecibo;
						ivaFinalUltimoRecibo = ivaBase-ivaFinalUltimoRecibo;
						ivaFinalUltimoRecibo = Parser.round6(ivaFinalUltimoRecibo);
						
						Collections.reverse(consultalist);
						if(!consultalist.isEmpty()){
							reciboFinalResiduo = consultalist.get(0).getId().getNumeroRecibo();
						}
				
						if(new Double(0.0).equals(ivaBase)){
							ivaComisionParcial = 0.0;
							ivaFinalUltimoRecibo = 0.0;
						}

						
						for (Amortizaciones elementa : consultalist) {
							//if(element.getNumeroRecibo() >=  numeroRecibo){
								FmatfTBitComisionInteres fmatfTBitComisionInteres = new FmatfTBitComisionInteres();
								if(elementa.getInteres() <= 0.0 ){
									if(SiafaConstantes.CERO_LONG.equals(tamanioTablaNueva)){
										if(reciboFinalResiduo.equals(elementa.getNumeroRecibo())){
											fmatfTBitComisionInteres.setComision(comisionFinalUltimoRecibo);
											fmatfTBitComisionInteres.setIva_comision(ivaFinalUltimoRecibo);
										}else{
											fmatfTBitComisionInteres.setComision(comisionParcial);
											fmatfTBitComisionInteres.setIva_comision(ivaComisionParcial);

										}
										fmatfTBitComisionInteres.setPagoCapitalActivo("LIQUIDACION");
									}else{
										if(reciboFinalResiduo.equals(elementa.getNumeroRecibo())){
											fmatfTBitComisionInteres.setComision(comisionFinalUltimoRecibo);
											fmatfTBitComisionInteres.setIva_comision(ivaFinalUltimoRecibo);
										}else{
											fmatfTBitComisionInteres.setComision(0.0);
											fmatfTBitComisionInteres.setIva_comision(0.0);
										}
										fmatfTBitComisionInteres.setPagoCapitalActivo(SiafaConstantes.ACTIVO);
									}
									
								}else{
									if(reciboFinalResiduo.equals(elementa.getNumeroRecibo())){
										fmatfTBitComisionInteres.setComision(comisionFinalUltimoRecibo);
										fmatfTBitComisionInteres.setIva_comision(ivaFinalUltimoRecibo);
									}else{
										fmatfTBitComisionInteres.setComision(comisionParcial);
										fmatfTBitComisionInteres.setIva_comision(ivaComisionParcial);

									}					
								}
								fmatfTBitComisionInteres.setFechaAuditoria(new Date());
								fmatfTBitComisionInteres.setFechaEntrada(element.getFechaInicio());
								Date fechaFin =Parser.obtenerFechaFin(fmatfTBitComisionInteres.getFechaEntrada());
								fechaInicio = FechaUtil.sumarDias(fechaFin, 1);
								fechaFin = FechaUtil.ultimoDiaMes(fechaInicio);
			
								fmatfTBitComisionInteres.setRecibo(elementa.getNumeroRecibo());
								fmatfTBitComisionInteres.setProspectoOperaciones(new ProspectoOperaciones(operaciones.getProspectoOperaciones().getIdProsOper()));
								fmatfTBitComisionInteres.setOperaciones(new Operaciones(operaciones.getIdOper()));
								siafaManejador.guardar(fmatfTBitComisionInteres);
						//	}
						}
						cont++;
						System.out.println(element.getId().getIdOper()+"contador "+cont);
						
					}

					
				}
			}
			System.out.println("termino guardarComisionParcialCovidMayo");
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("guardarComisionParcialOtisSeis, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
	
	@SuppressWarnings("unchecked")
	public ActionForward consultarSaldosComision(ActionMapping mapping, ActionForm form, 
			HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
					
			List<FmatfTSaldoComisionInteres> consultalist = (List<FmatfTSaldoComisionInteres>) 
			getSiafaManejador().findByProperties(FmatfTSaldoComisionInteres.class, " operaciones.idOper =  ? ",forma.getIdConsultas() );
			request.setAttribute("listaSaldosComision", consultalist);

			System.out.println("termino consultarSaldosComision");
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("consultarSaldosComision, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
	@SuppressWarnings("unchecked")
	public ActionForward eliminarSaldosComision(ActionMapping mapping, ActionForm form, 
			HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			List<FmatfTSaldoComisionInteres> consultalist = (List<FmatfTSaldoComisionInteres>) 
			getSiafaManejador().findByProperties(FmatfTSaldoComisionInteres.class, " idSaldoComisionInteres = ?  ",forma.getIdConsultas());
			for (FmatfTSaldoComisionInteres element : consultalist) {
				siafaManejador.eliminar(element);
			}
			System.out.println("termino eliminarSaldosComision");
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("eliminarSaldosComision, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
	public ActionForward insertarSaldosComision(ActionMapping mapping, ActionForm form, 
			HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			FmatfTSaldoComisionInteres fmatfTSaldoComisionInteres = new FmatfTSaldoComisionInteres();
			fmatfTSaldoComisionInteres.setComision(forma.getComisionForma());
			fmatfTSaldoComisionInteres.setDetCobros(null);
			fmatfTSaldoComisionInteres.setFechaAuditoria(new Date());
			fmatfTSaldoComisionInteres.setIva_comision(forma.getIvaForma());
			fmatfTSaldoComisionInteres.setOperaciones(new Operaciones(forma.getIdConsultas()));
			Operaciones operaciones = 
				(Operaciones) siafaManejador.findUniqueByProperties(Operaciones.class, "idOper = ? ", forma.getIdConsultas());
			fmatfTSaldoComisionInteres.setProspectoOperaciones(new ProspectoOperaciones(operaciones.getProspectoOperaciones().getIdProsOper()));
			fmatfTSaldoComisionInteres.setRecibo(forma.getReciboForma());
			siafaManejador.guardar(fmatfTSaldoComisionInteres);
			System.out.println("termino insertarSaldosComision");
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("insertarSaldosComision, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	@SuppressWarnings("unchecked")
	public ActionForward eliminarComisionIndividual(ActionMapping mapping, ActionForm form, 
			HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			List<FmatfTBitComisionInteres> listaFmatfTBitComisionInteres = (List<FmatfTBitComisionInteres>)
			siafaManejador.findByProperties(FmatfTBitComisionInteres.class, "prospectoOperaciones.idProsOper = ? and recibo >= ? ",new Long(forma.getIdConsultas()), new Long(forma.getReciboForma()));
			if(!listaFmatfTBitComisionInteres.isEmpty()){
				for (FmatfTBitComisionInteres element : listaFmatfTBitComisionInteres) {
					siafaManejador.eliminar(element);
				}
			}
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("eliminarComisionIndividual, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
	@SuppressWarnings("unchecked")
	public ActionForward insertarComisionIndividual(ActionMapping mapping, ActionForm form, 
			HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
					Date fecha = Parser.mkDate(forma.getFechaArranqueComision());
			
					Operaciones operaciones = 
						(Operaciones) getSiafaManejador().findUniqueByProperties(Operaciones.class, 
								"prospectoOperaciones.idProsOper = ? ", new Long(forma.getIdConsultas()));
					ProspectoOperaciones prospectoOperaciones = 
						(ProspectoOperaciones) getSiafaManejador().findUniqueByProperties(ProspectoOperaciones.class, 
								"idProsOper = ? ", new Long(operaciones.getProspectoOperaciones().getIdProsOper()));
					VwProsVehiculoCotizacion vwProsVehiculoCotizacion = 
						(VwProsVehiculoCotizacion) getSiafaManejador().findUniqueByProperties(VwProsVehiculoCotizacion.class,
								"idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());
					Cotizaciones cotizaciones = 
						(Cotizaciones) getSiafaManejador().findUniqueByProperties
						(Cotizaciones.class, "idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());

					if(prospectoOperaciones!=null){
						List<Amortizaciones> consultalist = (List<Amortizaciones>) 
						getSiafaManejador().findByProperties(Amortizaciones.class, "id.operaciones.idOper = ? " +
								"and fechaInicio >= ? order by id.numeroRecibo asc ",operaciones.getIdOper(),fecha );
						
						Long tamanioTablaNueva = 0L;
						if(!consultalist.isEmpty()){
							for (Amortizaciones elemento : consultalist) {
									if(elemento.getInteres() >  0.0 ){
										tamanioTablaNueva++;
									}
							}
						}
						Long reciboFinalResiduo = 0L;
						Date fechaInicio =null;

						Double comisionFinalUltimoRecibo = 0.0;
						Double ivaFinalUltimoRecibo =0.0;

						Double comisionParcial = 0.0;
						Double ivaComisionParcial = 0.0;

						Double comisionBaseNuevaCalculo = 0.0;
						Double comisionIvaBaseNuevaCalculo = 0.0;

						Double comisionBase = cotizaciones.getComisionInteresTotal();
						Double ivaBase = cotizaciones.getComisionIvaTotal();
						
						
						Double comisionPagadaAnterior = (Double) siafaManejador.findUniqueByProperties(FmatfTSaldoComisionInteres.class, UniqueOperation.sum("comision"), "operaciones.idOper = ? ", operaciones.getIdOper());
						Double comisionIvaPagadaAnterior = (Double) siafaManejador.findUniqueByProperties(FmatfTSaldoComisionInteres.class, UniqueOperation.sum("iva_comision"), "operaciones.idOper = ? ", operaciones.getIdOper());
						
						comisionBaseNuevaCalculo = comisionBase - (comisionPagadaAnterior==null?0.0:comisionPagadaAnterior);
						comisionIvaBaseNuevaCalculo = ivaBase - (comisionIvaPagadaAnterior==null?0.0:comisionIvaPagadaAnterior);
						
						comisionParcial = (comisionBaseNuevaCalculo/tamanioTablaNueva-SiafaConstantes.UNO_LONG);
						comisionParcial = Parser.round6(comisionParcial);
						ivaComisionParcial = (comisionIvaBaseNuevaCalculo/tamanioTablaNueva-SiafaConstantes.UNO_LONG);
						ivaComisionParcial = Parser.round6(ivaComisionParcial);
						
						int comisionInt =(int)comisionParcial.doubleValue(); 
						comisionParcial = new Double(comisionInt);
						
						int ivaInt =(int)ivaComisionParcial.doubleValue(); 
						ivaComisionParcial = new Double(ivaInt);
						
						Double comisionUltimoRecibo =comisionParcial * (tamanioTablaNueva-SiafaConstantes.UNO_LONG);
						comisionFinalUltimoRecibo =0.0 + comisionUltimoRecibo;
						comisionFinalUltimoRecibo = comisionBase-comisionFinalUltimoRecibo;
						comisionFinalUltimoRecibo = Parser.round6(comisionFinalUltimoRecibo);
						
						Double ivaUltimoRecibo =ivaComisionParcial * (tamanioTablaNueva-SiafaConstantes.UNO_LONG);
						ivaFinalUltimoRecibo = 0.0 + ivaUltimoRecibo;
						ivaFinalUltimoRecibo = ivaBase-ivaFinalUltimoRecibo;
						ivaFinalUltimoRecibo = Parser.round6(ivaFinalUltimoRecibo);
						
						Collections.reverse(consultalist);
						if(!consultalist.isEmpty()){
							reciboFinalResiduo = consultalist.get(0).getId().getNumeroRecibo();
						}
				
						if(new Double(0.0).equals(ivaBase)){
							ivaComisionParcial = 0.0;
							ivaFinalUltimoRecibo = 0.0;
						}
						
						for (Amortizaciones elementa : consultalist) {
							//if(element.getNumeroRecibo() >=  numeroRecibo){
								FmatfTBitComisionInteres fmatfTBitComisionInteres = new FmatfTBitComisionInteres();
								if(elementa.getInteres() <= 0.0 ){
									if(SiafaConstantes.CERO_LONG.equals(tamanioTablaNueva)){
										if(reciboFinalResiduo.equals(elementa.getNumeroRecibo())){
											fmatfTBitComisionInteres.setComision(comisionFinalUltimoRecibo);
											fmatfTBitComisionInteres.setIva_comision(ivaFinalUltimoRecibo);
										}else{
											fmatfTBitComisionInteres.setComision(comisionParcial);
											fmatfTBitComisionInteres.setIva_comision(ivaComisionParcial);

										}
										fmatfTBitComisionInteres.setPagoCapitalActivo("LIQUIDACION");
									}else{
										if(reciboFinalResiduo.equals(elementa.getNumeroRecibo())){
											fmatfTBitComisionInteres.setComision(comisionFinalUltimoRecibo);
											fmatfTBitComisionInteres.setIva_comision(ivaFinalUltimoRecibo);
										}else{
											fmatfTBitComisionInteres.setComision(0.0);
											fmatfTBitComisionInteres.setIva_comision(0.0);
										}
										fmatfTBitComisionInteres.setPagoCapitalActivo(SiafaConstantes.ACTIVO);
									}
									
								}else{
									if(reciboFinalResiduo.equals(elementa.getNumeroRecibo())){
										fmatfTBitComisionInteres.setComision(comisionFinalUltimoRecibo);
										fmatfTBitComisionInteres.setIva_comision(ivaFinalUltimoRecibo);
									}else{
										fmatfTBitComisionInteres.setComision(comisionParcial);
										fmatfTBitComisionInteres.setIva_comision(ivaComisionParcial);

									}					
								}
								fmatfTBitComisionInteres.setFechaAuditoria(new Date());
								fmatfTBitComisionInteres.setFechaEntrada(fecha);
								Date fechaFin =Parser.obtenerFechaFin(fmatfTBitComisionInteres.getFechaEntrada());
								fechaInicio = FechaUtil.sumarDias(fechaFin, 1);
								fechaFin = FechaUtil.ultimoDiaMes(fechaInicio);
			
								fmatfTBitComisionInteres.setRecibo(elementa.getNumeroRecibo());
								fmatfTBitComisionInteres.setProspectoOperaciones(new ProspectoOperaciones(operaciones.getProspectoOperaciones().getIdProsOper()));
								fmatfTBitComisionInteres.setOperaciones(new Operaciones(operaciones.getIdOper()));
								siafaManejador.guardar(fmatfTBitComisionInteres);
						//	}
						}
					}
			
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("insertarComisionIndividual, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
	
	public ActionForward eliminarAsiento(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			AsientosContables asientosContables = 
				(AsientosContables) getSiafaManejador().findUniqueByProperties(AsientosContables.class, 
						"idContable = ? ", new Long(forma.getIdConsultas()));
			siafaManejador.eliminar(asientosContables);
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("eliminarAsiento, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	public ActionForward actualizarPropietario(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			Operaciones operaciones = 
				(Operaciones) getSiafaManejador().findUniqueByProperties(Operaciones.class, 
						"idOper = ? ", new Long(forma.getIdConsultas()));
			operaciones.setFmatfTCatPropietario(new FmatfTCatPropietario(forma.getReciboForma()));
			siafaManejador.guardar(operaciones);
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("actualizarPropietario, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
	@SuppressWarnings("unchecked")
	public ActionForward aplicarReversosMasivos(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			
			ReversosMasivosSqlFilter  filter =new ReversosMasivosSqlFilter(forma.getConjuntoIdOperAplicados());
			List <SqlReversoMasivo> listaCandidatosReverso = (List <SqlReversoMasivo>) filterService.findBySqlFilter(filter);
			for (SqlReversoMasivo element : listaCandidatosReverso) {
				System.out.println("|||||||||| id_oper: "+element.getIdOper()+" id_det_cobro: "+ element.getIdDetCobro());
				reversoDetalleCobrosManejador.ejecutarReverso(element.getIdOper(), element.getIdDetCobro(), new CatUsuarios(2686L), "S");
			}
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("aplicarReversosMasivos, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	@SuppressWarnings("unchecked")
	public ActionForward consultarComisionDetCobro(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			AgrupadorSaldoComisionInteresSqlFilter sqlFilter = new AgrupadorSaldoComisionInteresSqlFilter(forma.getConjuntoIdOperAplicados());
			List <SqlConsultaDeudaComisionInteres> listaAgrupador = (List <SqlConsultaDeudaComisionInteres>) filterService.findBySqlFilter(sqlFilter);
			forma.setListaAgrupador(listaAgrupador);
			request.setAttribute("listaAgrupador", listaAgrupador);
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("consultarComisionDetCobro, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
	@SuppressWarnings("unchecked")
	public ActionForward actualizarDetCobro(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			List<DetCobros> detCobrosLista = (List<DetCobros>) siafaManejador.findByProperties(DetCobros.class, " impCobro > ? and idDetCobro in ( "+forma.getConjuntoIdOperAplicados()+")",0.1);
			if(!detCobrosLista.isEmpty()){
				for (DetCobros element : detCobrosLista) {
					element.getCatTipoAplicacionCobro().setIdTipoAplicacionCobro(forma.getReciboForma());
					getSiafaManejador().guardar(element);
				}
			}	
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("consultarComisionDetCobro, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	@SuppressWarnings("unchecked")
	public ActionForward consultarReversoComision(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			
			List<AsientosContables>	asientoslst = (List<AsientosContables>) siafaManejador.findByProperties
			(AsientosContables.class, "referencia = ? and numeroRecibo = ? and operaciones.idOper = ? ", 
					forma.getIdDetCobroReverso(), 
					forma.getNumeroReciboReverso(), 
					forma.getIdOperReverso());
			request.setAttribute("listaReversoComisionado", asientoslst);
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("consultarReversoComision, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
	@SuppressWarnings("unchecked")
	public ActionForward insertarReversoLogico(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			Contabilidad contabilidad = contabilidadManejador.guardarContabilidad(2686L);
			List<AsientosContables>	asientoslst = (List<AsientosContables>) siafaManejador.findByProperties(AsientosContables.class, "referencia = ? and numeroRecibo = ? and operaciones.idOper = ? ", 
					forma.getIdDetCobroReverso(), 
					forma.getNumeroReciboReverso(), 
					forma.getIdOperReverso());
			contabilidadManejador.ejecutarReverso(contabilidad, asientoslst);
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("consultarReversoComision, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	@SuppressWarnings("unchecked")
	public ActionForward eliminarRelAsientos(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			List<RelAsientosSci> asientoslst = (List<RelAsientosSci>) siafaManejador.findByProperties(RelAsientosSci.class, "fmatfTSCI.idBitacotaSci > ? and idContable in ( "+forma.getConjuntoIdOperAplicados()+")", 
					SiafaConstantes.CERO_LONG);
			for (RelAsientosSci element : asientoslst) {
				siafaManejador.eliminar(element);
			}
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("consultarReversoComision, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	public ActionForward generarTablaDetallePersonal(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma =(ReportePldForm)form;
		try {
			
		CatParametros catParametros = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.SOLICITUDES_CRED_PERSONAL);
		final String[] solicitudes = catParametros.getValor().split(",");
		//final String[] solicitudes = "290628,290627,290626,290625,290624,290623,290622,290621,290620,290619,290618,290617,290616,290615,290614,290613,290612,290611,290610,290609,290608,290607,290606,290605,290604,290603,290602,290601,290600,290599,290598,290597,290596,290595,290594,290593,290592,290591,290590,290589,290588,290587,290586,290585,290584,290583,290582,290581,290580,290579,290578,290577,290576,290575,290574,290573,290572,290571,290570,290569,290568,290567,290566,290565,290564,290563,290562,290561,290560,290559,290558,290557,290556,290555,290554,290553,290552,290551,290550,290549,290548,290547,290546,290545,290544,290543,290542,290541,290540,290539,290538,290537,290536,290535,290534,290533,290532,290531,290530,290529,290528,290527,290526,290525,290524,290523,290522,290521,290520,290519,290518,290517,290516,290515,290514,290513,290512,290511,290510,290509,290508,290507,290506,290505,290504,290503,290502,290501,290500,290499,290498,290497,290496,290495,290494,290493,290492,290491,290490,290489,290488,290487,290486,290485,290484,290483,290482,290481,290480,290479,290478,290477,290476,290475,290474,290473,290472,290471,290470,290469,290468,290467,290466,290465,290464,290463,290462,290461,290460,290459,290458,290457,290456,290455,290454,290453,290452,290451,290450,290449,290448,290447,290446,290445,290444,290443,290442,290441,290440,290439,290438,290437,290436,290435,290434,290433,290432,290431,290430,290429,290428,290427,290426,290425,290424,290423,290422,290421,290420,290419,290418,290417,290416,290415,290414,290413,290412,290411,290410,290409,290408,290407,290406,290405,290404,290403,290402,290401,290400,290399,290398,290397,290396,290395,290394,290393,290392,290391,290390,290389,290388,290387,290386,290385,290384,290383,290382,290381,290380,290379,290378,290377,290376,290375,290374,290373,290372,290371,290370,290369,290368,290367,290366,290365,290364,290363,290362,290361,290360,290359,290358,290357,290356,290355,290354,290353,290352,290351,290350,290349,290348,290347,290346,290345,290344,290343,290342,290341,290340,290339,290338,290337,290336,290335,290334,290333,290332,290331,290330,290329,290328,290327,290326,290325,290324,290323,290322,290321,290320,290319,290318,290317,290316,290315,290314,290313,290312,290311,290310,290309,290308,290307,290306,290305,290304,290303,290302,290301,290300,290299,290298,290297,290296,290295,290294,290293,290292,290291,290290,290289,290288,290287,290286,290285,290284,290283,290282,290281,290280,290279,290278,290277,290276,290275,290274,290273,290272,290271,290270,290269,290268,290267,290266,290265,290264,290263,290262,290261,290260,290259,290258,290257,290256,290255,290254,290253,290252,290251,290250,290249,290248,290247,290246,290245,290244,290243,290242,290241,290240,290239,290238,290237,290236,290235,290234,290233,290232,290231,290230,290229,290228,290227,290226,290225,290224,290223,290222,290221,290220,290219,290218,290217,290216,290215,290214,290213,290212,290211,290210,290209,290208,290207,290206,290205,290204,290203,290202,290201,290200,290199,290198,290197,290196,290195,290194,290193,290192,290191,290190,290189,290188,290187,290186,290185,290184,290183,290182,290181,290180,290179,290178,290177,290176,290175,290174,290173,290172,290171,290170,290169,290168,290167,290166,290165,290164,290163,290162,290161,290160,290159,290158,290157,290156,290155,290154,290153,290152,290151,290150,290149,290148,290147,290146,290145,290144,290143,290142,290141,290140,290139,290138,290137,290136,290135,290134,290133,290132,290131,290130,290129,290128,290127,290126,290125,290124,290123,290122,290121,290120,290119,290118,290117,290116,290115,290114,290113,290112,290111,290110,290109,290108,290107,290106,290105,290104,290103,290102,290101,290100,290099,290098,290097,290096,290095,290094,290093,290092,290091,290090,290089,290088,290087,290086,290085,290084,290083,290082,290081,290080,290079,290078,290077,290076,290075,290074,290073,290072,290071,290070,290069,290068,290067,290066,290065,290064,290063,290062,290061,290060,290059,290058,290057,290056,290055,290054,290053,290052,290051,290050,290049,290048,290047,290046,290045,290044,290043,290042,290041,290040,290039,290038,290037,290036,290035,290034,290033,290032,290031,290030,290029,290028,290027,290026,290025,290024,290023,290022,290021,290020,290019,290018,290017,290016,290015,290014,290013,290012,290011,290010,290009,290008,290007,290006,290005,290004,290003,290002,290001,290000,289999,289998,289997,289996,289995,289994,289993,289992,289991,289990,289989,289988,289987,289986,289985,289984,289983,289982,289981,289980,289979,289978,289977,289976,289975,289974,289973,289972,289971,289970,289969,289968,289967,289966,289965,289964,289963,289962,289961,289960,289959,289958,289957,289956,289955,289954,289953,289952,289951,289950,289949,289948,289947,289946,289945,289944,289943,289942,289941,289940,289939,289938,289937,289936,289935,289934,289933,289932,289931,289930,289929,289928,289927,289926,289925,289924,289923,289922,289921,289920,289919,289918,289917,289916,289915,289914,289913,289912,289911,289910,289909,289908,289907,289906,289905,289904,289903,289902,289901,289900,289899,289898,289897,289896,289895,289894,289893,289892,289891,289890,289889,289888,289887,289886,289885,289884,289883,289882,289881,289880,289879,289878,289877,289876,289875,289874,289873,289872,289871,289870,289869,289868,289867,289866,289865,289864,289863,289862,289861,289860,289859,289858,289857,289856,289855,289854,289853,289852,289851,289850,289849,289848,289847,289846,289845,289844,289843,289842,289841,289840,289839,289838,289837,289836,289835,289834,289833,289832,289831,289830,289829,289828,289827,289826,289825,289824,289823,289822,289821,289820,289819,289818,289817,289816,289815,289814,289813,289812,289811,289810,289809,289808,289807,289806,289805,289804,289803,289802,289801,289800,289799,289798,289797,289796,289795,289794,289793,289792,289791,289790,289789,289788,289787,289786,289785,289784,289783,289782,289781,289780,289779,289778,289777,289776,289775,289774,289773,289772,289771,289770,289769,289768,289767,289766,289765,289764,289763,289762,289761,289760,289759,289758,289757,289756,289755,289754,289753,289752,289751,289750,289749,289748,289747,289746,289745,289744,289743,289742,289741,289740,289739,289738,289737,289736,289735,289734,289733,289732,289731,289730,289729,289728,289727,289726,289725,289724,289723,289722,289721,289720,289719,289718,289717,289716,289715,289714,289713,289712,289711,289710,289709,289708,289707,289706,289705,289704,289703,289702,289701,289700,289699,289698,289697,289696,289695,289694,289693,289692,289691,289690,289689,289688,289687,289686,289685,289684,289683,289682,289681,289680,289679,289678,289677,289676,289675,289674,289673,289672,289671,289670,289669,289668,289667,289666,289665,289664,289663,289662,289661,289660,289659,289658,289657,289656,289655,289654,289653,289652,289651,289650,289649,289648,289647,289646,289645,289644,289643,289642,289641,289640,289639,289638,289637,289636,289635,289634,289633,289632,289631,289630,289629,289628,289627,289626,289625,289624,289623,289622,289621,289620,289619,289618,289617,289616,289615,289614,289613,289612,289611,289610,289609,289608,289607,289606,289605,289604,289603,289602,289601,289600,289599,289598,289597,289596,289595,289594,289593,289592,289591,289590,289589,289588,289587,289586,289585,289584,289583,289582,289581,289580,289579,289578,289577,289576,289575,289574,289573,289572,289571,289570,289569,289568,289567,289566,289565,289564,289563,289562,289561,289560,289559,289558,289557,289556,289555,289554,289553,289552,289551,289550,289549,289548,289547,289546,289545,289544,289543,289542,289541,289540,289539,289538,289537,289536,289535,289534,289533,289532,289531,289530,289529,289528,289527,289526,289525,289524,289523,289522,289521,289520,289519,289518,289517,289516,289515,289514,289513,289512,289511,289510,289509,289508,289507,289506,289505,289504,289503,289502,289501,289500,289499,289498,289497,289496,289495,289494,289493,289492,289491,289490,289489,289488,289487,289486,289485,289484,289483,289482,289481,289480,289479,289478,289477,289476,289475,289474,289473,289472,289471,289470,289469,289468,289467,289466,289465,289464,289463,289462,289461,289460,289459,289458,289457,289456,289455,289454,289453,289452,289451,289450,289449,289448,289447,289446,289445,289444,289443,289442,289441,289440,289439,289438,289437,289436,289435,289434,289433,289432,289431,289430,289429,289428,289427,289426,289425,289424,289423,289422,289421,289420,289419,289418,289417,289416,289415,289414,289413,289412,289411,289410,289409,289408,289407,289406,289405,289404,289403,289402,289401,289400,289399,289398,289397,289396,289395,289394,289393,289392,289391,289390,289389,289388,289387,289386,289385,289384,289383,289382,289381,289380,289379,289378,289377,289376,289375,289374,289373,289372,289371,289370,289369,289368,289367,289366,289365,289364,289363,289362,289361,289360,289359,289358,289357,289356,289355,289354,289353,289352,289351,289350,289349,289348,289347,289346,289345,289344,289343,289342,289341,289340,289339,289338,289337,289336,289335,289334,289333,289332,289331,289330,289329,289328,289327,289326,289325,289324,289323,289322,289321,289320,289319,289318,289317,289316,289315,289314,289313,289312,289311,289310,289309,289308,289307,289306,289305,289304,289303,289302,289301,289300,289299,289298,289297,289296,289295,289294,289293,289292,289291,289290,289289,289288,289287,289286,289285,289284,289283,289282,289281,289280,289279,289278,289277,289276,289275,289274,289273,289272,289271,289270,289269,289268,289267,289266,289265,289264,289263,289262,289261,289260,289259,289258,289257,289256,289255,289254,289253,289252,289251,289250,289249,289248,289247,289246,289245,289244,289243,289242,289241,289240,289239,289238,289237,289236,289235,289234,289233,289232,289231,289230,289229,289228,289227,289226,289225,289224,289223,289222,289221,289220,289219,289218,289217,289216,289215,289214,289213,289212,289211,289210,289209,289208,289207,289206,289205,289204,289203,289202,289201,289200,289199,289198,289197,289196,289195,289194,289193,289192,289191,289190,289189,289188,289187,289186,289185,289184,289183,289182,289181,289180,289179,289178,289177,289176,289175,289174,289173,289172,289171,289170,289169,289168,289167,289166,289165,289164,289163,289162,289161,289160,289159,289158,289157,289156,289155,289154,289153,289152,289151,289150,289149,289148,289147,289146,289145,289144,289143,289142,289141,289140,289139,289138,289137,289136,289135,289134,289133,289132,289131,289130,289129,289128,289127,289126,289125,289124,289123,289122,289121,289120,289119,289118,289117,289116,289115,289114,289113,289112,289111,289110,289109,289108,289107,289106,289105,289104,289103,289102,289101,289100,289099,289098,289097,289096,289095,289094,289093,289092,289091,289090,289089,289088,289087,289086,289085,289084,289083,289082,289081,289080,289079,289078,289077,289076,289075,289074,289073,289072,289071,289070,289069,289068,289067,289066,289065,289064,289063,289062,289061,289060,289059,289058,289057,289056,289055,289054,289053,289052,289051,289050,289049,289048,289047,289046,289045,289044,289043,289042,289041,289040,289039,289038,289037,289036,289035,289034,289033,289032,289031,289030,289029,289028,289027,289026,289025,289024,289023,289022,289021,289020,289019,289018,289017,289016,289015,289014,289013,289012,289011,289010,289009,289008,289007,289006,289005,289004,289003,289002,289001,289000,288999,288998,288997,288996,288995,288994,288993,288992,288991,288990,288989,288988,288987,288986,288985,288984,288983,288982,288981,288980,288979,288978,288977,288976,288975,288974,288973,288972,288971,288970,288969,288968,288967,288966,288965,288964,288963,288962,288961,288960,288959,288958,288957,288956,288955,288954,288953,288952,288951,288950,288949,288948,288947,288946,288945,288944,288943,288942,288941,288940,288939,288938,288937,288936,288935,288934,288933,288932,288931,288930,288929,288928,288927,288926,288925,288924,288923,288922,288921,288920,288919,288918,288917,288916,288915,288914,288913,288912,288911,288910,288909,288908,288907,288906,288905,288904,288903,288902,288901,288900,288899,288898,288897,288896,288895,288894,288893,288892,288891,288890,288889,288888,288887,288886,288885,288884".split(",");
		
		for (int i = 0; i < solicitudes.length; i++) { 
		
			//CatParametros catParametrosFecha = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.FECHA_INICIO_TABLAS_MIGRACION_PANEL);
			FmatFtLdAutoControl fmatFtLdAutoControl = (FmatFtLdAutoControl) siafaManejador.findUniqueByProperties(FmatFtLdAutoControl.class, "producto = 3 and prospectoOperaciones.idProsOper = ? ", Parser.mkLong(solicitudes[i]));

			generarContrato(Parser.mkLong(solicitudes[i]), obtenerUsuario(request.getSession()).getIdUsuario(),Parser.shDate(fmatFtLdAutoControl.getFechaFirma())) ;
			/*
			insert into OPERACIONES (ID_PROS_OPER, ID_PROPIETARIO, ID_ESTATUS_CARTERA, ID_TIPO_RENEG, ID_CONTROL_EXPEDIENTES, NUMERO_CONTRATO, POLIZA, REFERENCIA_UNICA, FECHA_FIRMA, FECHA_PAGO, FECHA_ACTIVACION, MENSUALIDAD, COMISION_CEDIDA, id_tipo_cartera, fecha_vencimiento_poliza, folio_cancelacion_poliza, ID_ASEGURADORA, identificador_cnbv, consecutivo_cnbv, id_valida_expediente, ID_OPER) values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
			insert into FMATF_T_REF_POLIZAS (REF_POLIZA, ID_COTIZACION, ID_ACCESORIO_FINANCIADO) values (?, ?, ?)
			insert into FMATF_T_BITACORA_TXNS (ID_USUARIO, ID_TIPO_TXN, CVE_OBJETO, CVE_PANTALLA, CVE_MODULO, CVE_SISTEMA, FECHA_TXN, DESCRIPCION, COMPORTAMIENTO_INICIAL, COMPORTAMIENTO_FINAL, ID_BITACORA_TXN) values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
			update PROSPECTO_OPERACIONES set CVE_STATUS=?, ID_DATOS_PER_NIVEL=?, RFC=?, FECHA_ENTRADA=?, id_tipo_poliza=?, cve_status_formatopago=?, FECHA_FORMATOPAGO=?, nombre_aseguradora=?, NOMBRE_PAQUETE=?, id_Tipo_Broker=?, url_Emision_Poliza_Auto=?, url_Emision_Poliza_Vida=?, FECHA_TESORERIA=?, id_tipo_financiamiento=?, seguro_gratis=?, derecho_poliza=? where ID_PROS_OPER=?
			*/ 
			
			
			SqlDatosCotizacion datosCotizacion = consultaDetalleOperacionManejador.obtenerDatosGeneralesCotizacion(Parser.mkLong(solicitudes[i]));

			SqlDatosOperacion datosOperacion = new SqlDatosOperacion();
			datosOperacion.setIdOper(forma.getIdOperTablaDetalle());
			datosOperacion.setPlazo(datosCotizacion.getPlazoInicial());
			datosOperacion.setPrincipal(datosCotizacion.getAuto()+datosCotizacion.getGarantiaExtendida()+datosCotizacion.getLocalizador()+
					datosCotizacion.getAccesorios()+datosCotizacion.getAsistenciaIntegral()+
					datosCotizacion.getGarantiaEstetica()+ datosCotizacion.getPlusKey()+ datosCotizacion.getLlantaRin()+
					datosCotizacion.getAsistenciaFuneraria()+ datosCotizacion.getCeroDeducible()+datosCotizacion.getCarCover()
					);
			datosOperacion.setSeguroAuto(datosCotizacion.getSeguroAuto());
			datosOperacion.setSeguroVida(datosCotizacion.getSeguroVida());
			datosOperacion.setComisionApertura(datosCotizacion.getComisionAperturaConIVA());
			datosOperacion.setIvaComisionApertura(0.0);
			datosOperacion.setTasaInteres(datosCotizacion.getTasa()/100);
			datosOperacion.setTasaIva(datosCotizacion.getIva());
			
			//amortizacionDetalleManejador.eliminarTablaDesde(datosOperacion.getIdOper(), 1L);
			
			Date fechaFirma = null;
			
			//FmatFtPanelControl fmatFtPanelControl = (FmatFtPanelControl) siafaManejador.findUniqueByProperties(FmatFtPanelControl.class, "prospectoOperaciones.idProsOper = ? ", datosCotizacion.getIdProsOper());
			if(fmatFtLdAutoControl != null) {
				fechaFirma = fmatFtLdAutoControl.getFechaFirma();
			}
			Operaciones operacionesNuevo =  (Operaciones) siafaManejador.findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ? ", datosCotizacion.getIdProsOper());
			datosOperacion.setIdOper(operacionesNuevo.getIdOper());
			amortizacionDetalleManejador.guardarTablasAmortizacion(datosOperacion, 1l, fechaFirma, datosOperacion.getPlazo(),false);
		
			guardarPPA(operacionesNuevo.getIdOper(), operacionesNuevo.getNumeroContrato());
			
			Double importeSeguroVida = 0.0;
			Double importeSeguroAuto = 0.0;
			boolean seguroExterno = false;
			boolean seguroGratis = false;
			boolean seguroContado =false;
			ProspectoOperaciones prospectoOperacionesNuevo =(ProspectoOperaciones) siafaManejador.findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ?", operacionesNuevo.getProspectoOperaciones().getIdProsOper());
			
			List<VwProsAccesoriosFinanciados> vwProsAccesoriosFinanciadosLista = (List<VwProsAccesoriosFinanciados>) siafaManejador.findByProperties(VwProsAccesoriosFinanciados.class, "prospectoOperaciones.idProsOper = ? ",operacionesNuevo.getProspectoOperaciones().getIdProsOper());
			if(!vwProsAccesoriosFinanciadosLista.isEmpty()){
				for (VwProsAccesoriosFinanciados element : vwProsAccesoriosFinanciadosLista) {
						importeSeguroVida = (element.getSeguroVida()==null?0.0:element.getSeguroVida());
						importeSeguroAuto = (element.getSeguroAuto()==null?0.0:element.getSeguroAuto());
						Double seguroExternoMonto = element.getOtrosGastos();
						if(seguroExternoMonto > 0.0){
							seguroExterno = true;
						}else{
							seguroExterno = false;
						}
						
						
				}
			}

			if(AperturaConstantes.SEGURO_GRATIS.equals(prospectoOperacionesNuevo.getSeguroGratis())){
				seguroGratis = true;
			}else{
				seguroGratis = false;
			}
			
			VwProsAccesoriosFinanciados vwProsAccesoriosFinanciados = (VwProsAccesoriosFinanciados) siafaManejador.findUniqueByProperties(VwProsAccesoriosFinanciados.class, "idProsOper = ? ",operacionesNuevo.getProspectoOperaciones().getIdProsOper());
			List<ResidenciaMovtosCotizacion> residenciaMovtosCotizacionList = (List<ResidenciaMovtosCotizacion>) siafaManejador.findByProperties(ResidenciaMovtosCotizacion.class, " id.catOpcionesAccesorios.idOpcionAccesorio = 3 and catFormaLiquidacion.idFormaLiquidacion = 2 and id.cotizaciones.idCotizacion = ? ",vwProsAccesoriosFinanciados.getCotizaciones().getIdCotizacion());
			
			if(!residenciaMovtosCotizacionList.isEmpty()){
				seguroContado = true;
			}else{
				seguroContado = false;
			}
			
			
//			Double cat = cat2015Manejador.mkCatOpGenerico(datosCotizacion.getIdCotizacion(), new Date(),null,prospectoOperacionesNuevo.getFmatfTCatTipoPoliza().getDescripcion(),importeSeguroVida,importeSeguroAuto,seguroExterno,seguroGratis,seguroContado);
//			cat = FormatNumber.porcentaje(cat, 1);
//			CotizadorManejador cotizadorManejador  = new CotizadorManejador();
//			cotizadorManejador.guardarCat(operacionesNuevo.getProspectoOperaciones().getIdProsOper(), cat);
			activacionesManejador.ejecutarActivacionOperacion(operacionesNuevo.getIdOper(), fechaFirma,  operacionesNuevo.getPoliza(), operacionesNuevo.getFechaVencimientoPoliza(), obtenerUsuario(request.getSession()).getIdUsuario());

		
		}
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("generarTablaDetalleAuto, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	public ActionForward generarTablaDetalleAuto(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma =(ReportePldForm)form;
		try {
			
		CatParametros catParametros = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.SOLICITUDES_PANEL_MIGRACION);
		final String[] solicitudes = catParametros.getValor().split(",");
		//final String[] solicitudes = "290628,290627,290626,290625,290624,290623,290622,290621,290620,290619,290618,290617,290616,290615,290614,290613,290612,290611,290610,290609,290608,290607,290606,290605,290604,290603,290602,290601,290600,290599,290598,290597,290596,290595,290594,290593,290592,290591,290590,290589,290588,290587,290586,290585,290584,290583,290582,290581,290580,290579,290578,290577,290576,290575,290574,290573,290572,290571,290570,290569,290568,290567,290566,290565,290564,290563,290562,290561,290560,290559,290558,290557,290556,290555,290554,290553,290552,290551,290550,290549,290548,290547,290546,290545,290544,290543,290542,290541,290540,290539,290538,290537,290536,290535,290534,290533,290532,290531,290530,290529,290528,290527,290526,290525,290524,290523,290522,290521,290520,290519,290518,290517,290516,290515,290514,290513,290512,290511,290510,290509,290508,290507,290506,290505,290504,290503,290502,290501,290500,290499,290498,290497,290496,290495,290494,290493,290492,290491,290490,290489,290488,290487,290486,290485,290484,290483,290482,290481,290480,290479,290478,290477,290476,290475,290474,290473,290472,290471,290470,290469,290468,290467,290466,290465,290464,290463,290462,290461,290460,290459,290458,290457,290456,290455,290454,290453,290452,290451,290450,290449,290448,290447,290446,290445,290444,290443,290442,290441,290440,290439,290438,290437,290436,290435,290434,290433,290432,290431,290430,290429,290428,290427,290426,290425,290424,290423,290422,290421,290420,290419,290418,290417,290416,290415,290414,290413,290412,290411,290410,290409,290408,290407,290406,290405,290404,290403,290402,290401,290400,290399,290398,290397,290396,290395,290394,290393,290392,290391,290390,290389,290388,290387,290386,290385,290384,290383,290382,290381,290380,290379,290378,290377,290376,290375,290374,290373,290372,290371,290370,290369,290368,290367,290366,290365,290364,290363,290362,290361,290360,290359,290358,290357,290356,290355,290354,290353,290352,290351,290350,290349,290348,290347,290346,290345,290344,290343,290342,290341,290340,290339,290338,290337,290336,290335,290334,290333,290332,290331,290330,290329,290328,290327,290326,290325,290324,290323,290322,290321,290320,290319,290318,290317,290316,290315,290314,290313,290312,290311,290310,290309,290308,290307,290306,290305,290304,290303,290302,290301,290300,290299,290298,290297,290296,290295,290294,290293,290292,290291,290290,290289,290288,290287,290286,290285,290284,290283,290282,290281,290280,290279,290278,290277,290276,290275,290274,290273,290272,290271,290270,290269,290268,290267,290266,290265,290264,290263,290262,290261,290260,290259,290258,290257,290256,290255,290254,290253,290252,290251,290250,290249,290248,290247,290246,290245,290244,290243,290242,290241,290240,290239,290238,290237,290236,290235,290234,290233,290232,290231,290230,290229,290228,290227,290226,290225,290224,290223,290222,290221,290220,290219,290218,290217,290216,290215,290214,290213,290212,290211,290210,290209,290208,290207,290206,290205,290204,290203,290202,290201,290200,290199,290198,290197,290196,290195,290194,290193,290192,290191,290190,290189,290188,290187,290186,290185,290184,290183,290182,290181,290180,290179,290178,290177,290176,290175,290174,290173,290172,290171,290170,290169,290168,290167,290166,290165,290164,290163,290162,290161,290160,290159,290158,290157,290156,290155,290154,290153,290152,290151,290150,290149,290148,290147,290146,290145,290144,290143,290142,290141,290140,290139,290138,290137,290136,290135,290134,290133,290132,290131,290130,290129,290128,290127,290126,290125,290124,290123,290122,290121,290120,290119,290118,290117,290116,290115,290114,290113,290112,290111,290110,290109,290108,290107,290106,290105,290104,290103,290102,290101,290100,290099,290098,290097,290096,290095,290094,290093,290092,290091,290090,290089,290088,290087,290086,290085,290084,290083,290082,290081,290080,290079,290078,290077,290076,290075,290074,290073,290072,290071,290070,290069,290068,290067,290066,290065,290064,290063,290062,290061,290060,290059,290058,290057,290056,290055,290054,290053,290052,290051,290050,290049,290048,290047,290046,290045,290044,290043,290042,290041,290040,290039,290038,290037,290036,290035,290034,290033,290032,290031,290030,290029,290028,290027,290026,290025,290024,290023,290022,290021,290020,290019,290018,290017,290016,290015,290014,290013,290012,290011,290010,290009,290008,290007,290006,290005,290004,290003,290002,290001,290000,289999,289998,289997,289996,289995,289994,289993,289992,289991,289990,289989,289988,289987,289986,289985,289984,289983,289982,289981,289980,289979,289978,289977,289976,289975,289974,289973,289972,289971,289970,289969,289968,289967,289966,289965,289964,289963,289962,289961,289960,289959,289958,289957,289956,289955,289954,289953,289952,289951,289950,289949,289948,289947,289946,289945,289944,289943,289942,289941,289940,289939,289938,289937,289936,289935,289934,289933,289932,289931,289930,289929,289928,289927,289926,289925,289924,289923,289922,289921,289920,289919,289918,289917,289916,289915,289914,289913,289912,289911,289910,289909,289908,289907,289906,289905,289904,289903,289902,289901,289900,289899,289898,289897,289896,289895,289894,289893,289892,289891,289890,289889,289888,289887,289886,289885,289884,289883,289882,289881,289880,289879,289878,289877,289876,289875,289874,289873,289872,289871,289870,289869,289868,289867,289866,289865,289864,289863,289862,289861,289860,289859,289858,289857,289856,289855,289854,289853,289852,289851,289850,289849,289848,289847,289846,289845,289844,289843,289842,289841,289840,289839,289838,289837,289836,289835,289834,289833,289832,289831,289830,289829,289828,289827,289826,289825,289824,289823,289822,289821,289820,289819,289818,289817,289816,289815,289814,289813,289812,289811,289810,289809,289808,289807,289806,289805,289804,289803,289802,289801,289800,289799,289798,289797,289796,289795,289794,289793,289792,289791,289790,289789,289788,289787,289786,289785,289784,289783,289782,289781,289780,289779,289778,289777,289776,289775,289774,289773,289772,289771,289770,289769,289768,289767,289766,289765,289764,289763,289762,289761,289760,289759,289758,289757,289756,289755,289754,289753,289752,289751,289750,289749,289748,289747,289746,289745,289744,289743,289742,289741,289740,289739,289738,289737,289736,289735,289734,289733,289732,289731,289730,289729,289728,289727,289726,289725,289724,289723,289722,289721,289720,289719,289718,289717,289716,289715,289714,289713,289712,289711,289710,289709,289708,289707,289706,289705,289704,289703,289702,289701,289700,289699,289698,289697,289696,289695,289694,289693,289692,289691,289690,289689,289688,289687,289686,289685,289684,289683,289682,289681,289680,289679,289678,289677,289676,289675,289674,289673,289672,289671,289670,289669,289668,289667,289666,289665,289664,289663,289662,289661,289660,289659,289658,289657,289656,289655,289654,289653,289652,289651,289650,289649,289648,289647,289646,289645,289644,289643,289642,289641,289640,289639,289638,289637,289636,289635,289634,289633,289632,289631,289630,289629,289628,289627,289626,289625,289624,289623,289622,289621,289620,289619,289618,289617,289616,289615,289614,289613,289612,289611,289610,289609,289608,289607,289606,289605,289604,289603,289602,289601,289600,289599,289598,289597,289596,289595,289594,289593,289592,289591,289590,289589,289588,289587,289586,289585,289584,289583,289582,289581,289580,289579,289578,289577,289576,289575,289574,289573,289572,289571,289570,289569,289568,289567,289566,289565,289564,289563,289562,289561,289560,289559,289558,289557,289556,289555,289554,289553,289552,289551,289550,289549,289548,289547,289546,289545,289544,289543,289542,289541,289540,289539,289538,289537,289536,289535,289534,289533,289532,289531,289530,289529,289528,289527,289526,289525,289524,289523,289522,289521,289520,289519,289518,289517,289516,289515,289514,289513,289512,289511,289510,289509,289508,289507,289506,289505,289504,289503,289502,289501,289500,289499,289498,289497,289496,289495,289494,289493,289492,289491,289490,289489,289488,289487,289486,289485,289484,289483,289482,289481,289480,289479,289478,289477,289476,289475,289474,289473,289472,289471,289470,289469,289468,289467,289466,289465,289464,289463,289462,289461,289460,289459,289458,289457,289456,289455,289454,289453,289452,289451,289450,289449,289448,289447,289446,289445,289444,289443,289442,289441,289440,289439,289438,289437,289436,289435,289434,289433,289432,289431,289430,289429,289428,289427,289426,289425,289424,289423,289422,289421,289420,289419,289418,289417,289416,289415,289414,289413,289412,289411,289410,289409,289408,289407,289406,289405,289404,289403,289402,289401,289400,289399,289398,289397,289396,289395,289394,289393,289392,289391,289390,289389,289388,289387,289386,289385,289384,289383,289382,289381,289380,289379,289378,289377,289376,289375,289374,289373,289372,289371,289370,289369,289368,289367,289366,289365,289364,289363,289362,289361,289360,289359,289358,289357,289356,289355,289354,289353,289352,289351,289350,289349,289348,289347,289346,289345,289344,289343,289342,289341,289340,289339,289338,289337,289336,289335,289334,289333,289332,289331,289330,289329,289328,289327,289326,289325,289324,289323,289322,289321,289320,289319,289318,289317,289316,289315,289314,289313,289312,289311,289310,289309,289308,289307,289306,289305,289304,289303,289302,289301,289300,289299,289298,289297,289296,289295,289294,289293,289292,289291,289290,289289,289288,289287,289286,289285,289284,289283,289282,289281,289280,289279,289278,289277,289276,289275,289274,289273,289272,289271,289270,289269,289268,289267,289266,289265,289264,289263,289262,289261,289260,289259,289258,289257,289256,289255,289254,289253,289252,289251,289250,289249,289248,289247,289246,289245,289244,289243,289242,289241,289240,289239,289238,289237,289236,289235,289234,289233,289232,289231,289230,289229,289228,289227,289226,289225,289224,289223,289222,289221,289220,289219,289218,289217,289216,289215,289214,289213,289212,289211,289210,289209,289208,289207,289206,289205,289204,289203,289202,289201,289200,289199,289198,289197,289196,289195,289194,289193,289192,289191,289190,289189,289188,289187,289186,289185,289184,289183,289182,289181,289180,289179,289178,289177,289176,289175,289174,289173,289172,289171,289170,289169,289168,289167,289166,289165,289164,289163,289162,289161,289160,289159,289158,289157,289156,289155,289154,289153,289152,289151,289150,289149,289148,289147,289146,289145,289144,289143,289142,289141,289140,289139,289138,289137,289136,289135,289134,289133,289132,289131,289130,289129,289128,289127,289126,289125,289124,289123,289122,289121,289120,289119,289118,289117,289116,289115,289114,289113,289112,289111,289110,289109,289108,289107,289106,289105,289104,289103,289102,289101,289100,289099,289098,289097,289096,289095,289094,289093,289092,289091,289090,289089,289088,289087,289086,289085,289084,289083,289082,289081,289080,289079,289078,289077,289076,289075,289074,289073,289072,289071,289070,289069,289068,289067,289066,289065,289064,289063,289062,289061,289060,289059,289058,289057,289056,289055,289054,289053,289052,289051,289050,289049,289048,289047,289046,289045,289044,289043,289042,289041,289040,289039,289038,289037,289036,289035,289034,289033,289032,289031,289030,289029,289028,289027,289026,289025,289024,289023,289022,289021,289020,289019,289018,289017,289016,289015,289014,289013,289012,289011,289010,289009,289008,289007,289006,289005,289004,289003,289002,289001,289000,288999,288998,288997,288996,288995,288994,288993,288992,288991,288990,288989,288988,288987,288986,288985,288984,288983,288982,288981,288980,288979,288978,288977,288976,288975,288974,288973,288972,288971,288970,288969,288968,288967,288966,288965,288964,288963,288962,288961,288960,288959,288958,288957,288956,288955,288954,288953,288952,288951,288950,288949,288948,288947,288946,288945,288944,288943,288942,288941,288940,288939,288938,288937,288936,288935,288934,288933,288932,288931,288930,288929,288928,288927,288926,288925,288924,288923,288922,288921,288920,288919,288918,288917,288916,288915,288914,288913,288912,288911,288910,288909,288908,288907,288906,288905,288904,288903,288902,288901,288900,288899,288898,288897,288896,288895,288894,288893,288892,288891,288890,288889,288888,288887,288886,288885,288884".split(",");
		
		for (int i = 0; i < solicitudes.length; i++) { 
		
			//CatParametros catParametrosFecha = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.FECHA_INICIO_TABLAS_MIGRACION_PANEL);
			FmatFtLdAutoControl fmatFtLdAutoControl = (FmatFtLdAutoControl) siafaManejador.findUniqueByProperties(FmatFtLdAutoControl.class, "prospectoOperaciones.idProsOper = ? ", Parser.mkLong(solicitudes[i]));

			generarContrato(Parser.mkLong(solicitudes[i]), obtenerUsuario(request.getSession()).getIdUsuario(),Parser.shDate(fmatFtLdAutoControl.getFechaFirma())) ;
			/*
			insert into OPERACIONES (ID_PROS_OPER, ID_PROPIETARIO, ID_ESTATUS_CARTERA, ID_TIPO_RENEG, ID_CONTROL_EXPEDIENTES, NUMERO_CONTRATO, POLIZA, REFERENCIA_UNICA, FECHA_FIRMA, FECHA_PAGO, FECHA_ACTIVACION, MENSUALIDAD, COMISION_CEDIDA, id_tipo_cartera, fecha_vencimiento_poliza, folio_cancelacion_poliza, ID_ASEGURADORA, identificador_cnbv, consecutivo_cnbv, id_valida_expediente, ID_OPER) values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
			insert into FMATF_T_REF_POLIZAS (REF_POLIZA, ID_COTIZACION, ID_ACCESORIO_FINANCIADO) values (?, ?, ?)
			insert into FMATF_T_BITACORA_TXNS (ID_USUARIO, ID_TIPO_TXN, CVE_OBJETO, CVE_PANTALLA, CVE_MODULO, CVE_SISTEMA, FECHA_TXN, DESCRIPCION, COMPORTAMIENTO_INICIAL, COMPORTAMIENTO_FINAL, ID_BITACORA_TXN) values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
			update PROSPECTO_OPERACIONES set CVE_STATUS=?, ID_DATOS_PER_NIVEL=?, RFC=?, FECHA_ENTRADA=?, id_tipo_poliza=?, cve_status_formatopago=?, FECHA_FORMATOPAGO=?, nombre_aseguradora=?, NOMBRE_PAQUETE=?, id_Tipo_Broker=?, url_Emision_Poliza_Auto=?, url_Emision_Poliza_Vida=?, FECHA_TESORERIA=?, id_tipo_financiamiento=?, seguro_gratis=?, derecho_poliza=? where ID_PROS_OPER=?
			*/ 
			
			
			SqlDatosCotizacion datosCotizacion = consultaDetalleOperacionManejador.obtenerDatosGeneralesCotizacion(Parser.mkLong(solicitudes[i]));

			SqlDatosOperacion datosOperacion = new SqlDatosOperacion();
			datosOperacion.setIdOper(forma.getIdOperTablaDetalle());
			datosOperacion.setPlazo(datosCotizacion.getPlazoInicial());
			datosOperacion.setPrincipal(datosCotizacion.getAuto()+datosCotizacion.getGarantiaExtendida()+datosCotizacion.getLocalizador()+
					datosCotizacion.getAccesorios()+datosCotizacion.getAsistenciaIntegral()+
					datosCotizacion.getGarantiaEstetica()+ datosCotizacion.getPlusKey()+ datosCotizacion.getLlantaRin()+
					datosCotizacion.getAsistenciaFuneraria()+ datosCotizacion.getCeroDeducible()+datosCotizacion.getCarCover()
					);
			datosOperacion.setSeguroAuto(datosCotizacion.getSeguroAuto());
			datosOperacion.setSeguroVida(datosCotizacion.getSeguroVida());
			datosOperacion.setComisionApertura(datosCotizacion.getComisionAperturaConIVA());
			datosOperacion.setIvaComisionApertura(0.0);
			datosOperacion.setTasaInteres(datosCotizacion.getTasa()/100);
			datosOperacion.setTasaIva(datosCotizacion.getIva());
			
			//amortizacionDetalleManejador.eliminarTablaDesde(datosOperacion.getIdOper(), 1L);
			
			Date fechaFirma = null;
			
			//FmatFtPanelControl fmatFtPanelControl = (FmatFtPanelControl) siafaManejador.findUniqueByProperties(FmatFtPanelControl.class, "prospectoOperaciones.idProsOper = ? ", datosCotizacion.getIdProsOper());
			if(fmatFtLdAutoControl != null) {
				fechaFirma = fmatFtLdAutoControl.getFechaFirma();
			}
			Operaciones operacionesNuevo =  (Operaciones) siafaManejador.findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ? ", datosCotizacion.getIdProsOper());
			datosOperacion.setIdOper(operacionesNuevo.getIdOper());
			amortizacionDetalleManejador.guardarTablasAmortizacion(datosOperacion, 1l, fechaFirma, datosOperacion.getPlazo(),false);
		
			guardarPPA(operacionesNuevo.getIdOper(), operacionesNuevo.getNumeroContrato());
			
			Double importeSeguroVida = 0.0;
			Double importeSeguroAuto = 0.0;
			boolean seguroExterno = false;
			boolean seguroGratis = false;
			boolean seguroContado =false;
			ProspectoOperaciones prospectoOperacionesNuevo =(ProspectoOperaciones) siafaManejador.findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ?", operacionesNuevo.getProspectoOperaciones().getIdProsOper());
			
			List<VwProsAccesoriosFinanciados> vwProsAccesoriosFinanciadosLista = (List<VwProsAccesoriosFinanciados>) siafaManejador.findByProperties(VwProsAccesoriosFinanciados.class, "prospectoOperaciones.idProsOper = ? ",operacionesNuevo.getProspectoOperaciones().getIdProsOper());
			if(!vwProsAccesoriosFinanciadosLista.isEmpty()){
				for (VwProsAccesoriosFinanciados element : vwProsAccesoriosFinanciadosLista) {
						importeSeguroVida = (element.getSeguroVida()==null?0.0:element.getSeguroVida());
						importeSeguroAuto = (element.getSeguroAuto()==null?0.0:element.getSeguroAuto());
						Double seguroExternoMonto = element.getOtrosGastos();
						if(seguroExternoMonto > 0.0){
							seguroExterno = true;
						}else{
							seguroExterno = false;
						}
						
						
				}
			}

			if(AperturaConstantes.SEGURO_GRATIS.equals(prospectoOperacionesNuevo.getSeguroGratis())){
				seguroGratis = true;
			}else{
				seguroGratis = false;
			}
			
			VwProsAccesoriosFinanciados vwProsAccesoriosFinanciados = (VwProsAccesoriosFinanciados) siafaManejador.findUniqueByProperties(VwProsAccesoriosFinanciados.class, "idProsOper = ? ",operacionesNuevo.getProspectoOperaciones().getIdProsOper());
			List<ResidenciaMovtosCotizacion> residenciaMovtosCotizacionList = (List<ResidenciaMovtosCotizacion>) siafaManejador.findByProperties(ResidenciaMovtosCotizacion.class, " id.catOpcionesAccesorios.idOpcionAccesorio = 3 and catFormaLiquidacion.idFormaLiquidacion = 2 and id.cotizaciones.idCotizacion = ? ",vwProsAccesoriosFinanciados.getCotizaciones().getIdCotizacion());
			
			if(!residenciaMovtosCotizacionList.isEmpty()){
				seguroContado = true;
			}else{
				seguroContado = false;
			}
			
			
//			Double cat = cat2015Manejador.mkCatOpGenerico(datosCotizacion.getIdCotizacion(), new Date(),null,prospectoOperacionesNuevo.getFmatfTCatTipoPoliza().getDescripcion(),importeSeguroVida,importeSeguroAuto,seguroExterno,seguroGratis,seguroContado);
//			cat = FormatNumber.porcentaje(cat, 1);
//			CotizadorManejador cotizadorManejador  = new CotizadorManejador();
//			cotizadorManejador.guardarCat(operacionesNuevo.getProspectoOperaciones().getIdProsOper(), cat);
			activacionesManejador.ejecutarActivacionOperacion(operacionesNuevo.getIdOper(), fechaFirma,  operacionesNuevo.getPoliza(), operacionesNuevo.getFechaVencimientoPoliza(), obtenerUsuario(request.getSession()).getIdUsuario());

		
		}
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("generarTablaDetalleAuto, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	public ActionForward generarTablaDetalle(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma =(ReportePldForm)form;
		try {
			
		CatParametros catParametros = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.SOLICITUDES_PANEL_MIGRACION);
		final String[] solicitudes = catParametros.getValor().split(",");
		//final String[] solicitudes = "290628,290627,290626,290625,290624,290623,290622,290621,290620,290619,290618,290617,290616,290615,290614,290613,290612,290611,290610,290609,290608,290607,290606,290605,290604,290603,290602,290601,290600,290599,290598,290597,290596,290595,290594,290593,290592,290591,290590,290589,290588,290587,290586,290585,290584,290583,290582,290581,290580,290579,290578,290577,290576,290575,290574,290573,290572,290571,290570,290569,290568,290567,290566,290565,290564,290563,290562,290561,290560,290559,290558,290557,290556,290555,290554,290553,290552,290551,290550,290549,290548,290547,290546,290545,290544,290543,290542,290541,290540,290539,290538,290537,290536,290535,290534,290533,290532,290531,290530,290529,290528,290527,290526,290525,290524,290523,290522,290521,290520,290519,290518,290517,290516,290515,290514,290513,290512,290511,290510,290509,290508,290507,290506,290505,290504,290503,290502,290501,290500,290499,290498,290497,290496,290495,290494,290493,290492,290491,290490,290489,290488,290487,290486,290485,290484,290483,290482,290481,290480,290479,290478,290477,290476,290475,290474,290473,290472,290471,290470,290469,290468,290467,290466,290465,290464,290463,290462,290461,290460,290459,290458,290457,290456,290455,290454,290453,290452,290451,290450,290449,290448,290447,290446,290445,290444,290443,290442,290441,290440,290439,290438,290437,290436,290435,290434,290433,290432,290431,290430,290429,290428,290427,290426,290425,290424,290423,290422,290421,290420,290419,290418,290417,290416,290415,290414,290413,290412,290411,290410,290409,290408,290407,290406,290405,290404,290403,290402,290401,290400,290399,290398,290397,290396,290395,290394,290393,290392,290391,290390,290389,290388,290387,290386,290385,290384,290383,290382,290381,290380,290379,290378,290377,290376,290375,290374,290373,290372,290371,290370,290369,290368,290367,290366,290365,290364,290363,290362,290361,290360,290359,290358,290357,290356,290355,290354,290353,290352,290351,290350,290349,290348,290347,290346,290345,290344,290343,290342,290341,290340,290339,290338,290337,290336,290335,290334,290333,290332,290331,290330,290329,290328,290327,290326,290325,290324,290323,290322,290321,290320,290319,290318,290317,290316,290315,290314,290313,290312,290311,290310,290309,290308,290307,290306,290305,290304,290303,290302,290301,290300,290299,290298,290297,290296,290295,290294,290293,290292,290291,290290,290289,290288,290287,290286,290285,290284,290283,290282,290281,290280,290279,290278,290277,290276,290275,290274,290273,290272,290271,290270,290269,290268,290267,290266,290265,290264,290263,290262,290261,290260,290259,290258,290257,290256,290255,290254,290253,290252,290251,290250,290249,290248,290247,290246,290245,290244,290243,290242,290241,290240,290239,290238,290237,290236,290235,290234,290233,290232,290231,290230,290229,290228,290227,290226,290225,290224,290223,290222,290221,290220,290219,290218,290217,290216,290215,290214,290213,290212,290211,290210,290209,290208,290207,290206,290205,290204,290203,290202,290201,290200,290199,290198,290197,290196,290195,290194,290193,290192,290191,290190,290189,290188,290187,290186,290185,290184,290183,290182,290181,290180,290179,290178,290177,290176,290175,290174,290173,290172,290171,290170,290169,290168,290167,290166,290165,290164,290163,290162,290161,290160,290159,290158,290157,290156,290155,290154,290153,290152,290151,290150,290149,290148,290147,290146,290145,290144,290143,290142,290141,290140,290139,290138,290137,290136,290135,290134,290133,290132,290131,290130,290129,290128,290127,290126,290125,290124,290123,290122,290121,290120,290119,290118,290117,290116,290115,290114,290113,290112,290111,290110,290109,290108,290107,290106,290105,290104,290103,290102,290101,290100,290099,290098,290097,290096,290095,290094,290093,290092,290091,290090,290089,290088,290087,290086,290085,290084,290083,290082,290081,290080,290079,290078,290077,290076,290075,290074,290073,290072,290071,290070,290069,290068,290067,290066,290065,290064,290063,290062,290061,290060,290059,290058,290057,290056,290055,290054,290053,290052,290051,290050,290049,290048,290047,290046,290045,290044,290043,290042,290041,290040,290039,290038,290037,290036,290035,290034,290033,290032,290031,290030,290029,290028,290027,290026,290025,290024,290023,290022,290021,290020,290019,290018,290017,290016,290015,290014,290013,290012,290011,290010,290009,290008,290007,290006,290005,290004,290003,290002,290001,290000,289999,289998,289997,289996,289995,289994,289993,289992,289991,289990,289989,289988,289987,289986,289985,289984,289983,289982,289981,289980,289979,289978,289977,289976,289975,289974,289973,289972,289971,289970,289969,289968,289967,289966,289965,289964,289963,289962,289961,289960,289959,289958,289957,289956,289955,289954,289953,289952,289951,289950,289949,289948,289947,289946,289945,289944,289943,289942,289941,289940,289939,289938,289937,289936,289935,289934,289933,289932,289931,289930,289929,289928,289927,289926,289925,289924,289923,289922,289921,289920,289919,289918,289917,289916,289915,289914,289913,289912,289911,289910,289909,289908,289907,289906,289905,289904,289903,289902,289901,289900,289899,289898,289897,289896,289895,289894,289893,289892,289891,289890,289889,289888,289887,289886,289885,289884,289883,289882,289881,289880,289879,289878,289877,289876,289875,289874,289873,289872,289871,289870,289869,289868,289867,289866,289865,289864,289863,289862,289861,289860,289859,289858,289857,289856,289855,289854,289853,289852,289851,289850,289849,289848,289847,289846,289845,289844,289843,289842,289841,289840,289839,289838,289837,289836,289835,289834,289833,289832,289831,289830,289829,289828,289827,289826,289825,289824,289823,289822,289821,289820,289819,289818,289817,289816,289815,289814,289813,289812,289811,289810,289809,289808,289807,289806,289805,289804,289803,289802,289801,289800,289799,289798,289797,289796,289795,289794,289793,289792,289791,289790,289789,289788,289787,289786,289785,289784,289783,289782,289781,289780,289779,289778,289777,289776,289775,289774,289773,289772,289771,289770,289769,289768,289767,289766,289765,289764,289763,289762,289761,289760,289759,289758,289757,289756,289755,289754,289753,289752,289751,289750,289749,289748,289747,289746,289745,289744,289743,289742,289741,289740,289739,289738,289737,289736,289735,289734,289733,289732,289731,289730,289729,289728,289727,289726,289725,289724,289723,289722,289721,289720,289719,289718,289717,289716,289715,289714,289713,289712,289711,289710,289709,289708,289707,289706,289705,289704,289703,289702,289701,289700,289699,289698,289697,289696,289695,289694,289693,289692,289691,289690,289689,289688,289687,289686,289685,289684,289683,289682,289681,289680,289679,289678,289677,289676,289675,289674,289673,289672,289671,289670,289669,289668,289667,289666,289665,289664,289663,289662,289661,289660,289659,289658,289657,289656,289655,289654,289653,289652,289651,289650,289649,289648,289647,289646,289645,289644,289643,289642,289641,289640,289639,289638,289637,289636,289635,289634,289633,289632,289631,289630,289629,289628,289627,289626,289625,289624,289623,289622,289621,289620,289619,289618,289617,289616,289615,289614,289613,289612,289611,289610,289609,289608,289607,289606,289605,289604,289603,289602,289601,289600,289599,289598,289597,289596,289595,289594,289593,289592,289591,289590,289589,289588,289587,289586,289585,289584,289583,289582,289581,289580,289579,289578,289577,289576,289575,289574,289573,289572,289571,289570,289569,289568,289567,289566,289565,289564,289563,289562,289561,289560,289559,289558,289557,289556,289555,289554,289553,289552,289551,289550,289549,289548,289547,289546,289545,289544,289543,289542,289541,289540,289539,289538,289537,289536,289535,289534,289533,289532,289531,289530,289529,289528,289527,289526,289525,289524,289523,289522,289521,289520,289519,289518,289517,289516,289515,289514,289513,289512,289511,289510,289509,289508,289507,289506,289505,289504,289503,289502,289501,289500,289499,289498,289497,289496,289495,289494,289493,289492,289491,289490,289489,289488,289487,289486,289485,289484,289483,289482,289481,289480,289479,289478,289477,289476,289475,289474,289473,289472,289471,289470,289469,289468,289467,289466,289465,289464,289463,289462,289461,289460,289459,289458,289457,289456,289455,289454,289453,289452,289451,289450,289449,289448,289447,289446,289445,289444,289443,289442,289441,289440,289439,289438,289437,289436,289435,289434,289433,289432,289431,289430,289429,289428,289427,289426,289425,289424,289423,289422,289421,289420,289419,289418,289417,289416,289415,289414,289413,289412,289411,289410,289409,289408,289407,289406,289405,289404,289403,289402,289401,289400,289399,289398,289397,289396,289395,289394,289393,289392,289391,289390,289389,289388,289387,289386,289385,289384,289383,289382,289381,289380,289379,289378,289377,289376,289375,289374,289373,289372,289371,289370,289369,289368,289367,289366,289365,289364,289363,289362,289361,289360,289359,289358,289357,289356,289355,289354,289353,289352,289351,289350,289349,289348,289347,289346,289345,289344,289343,289342,289341,289340,289339,289338,289337,289336,289335,289334,289333,289332,289331,289330,289329,289328,289327,289326,289325,289324,289323,289322,289321,289320,289319,289318,289317,289316,289315,289314,289313,289312,289311,289310,289309,289308,289307,289306,289305,289304,289303,289302,289301,289300,289299,289298,289297,289296,289295,289294,289293,289292,289291,289290,289289,289288,289287,289286,289285,289284,289283,289282,289281,289280,289279,289278,289277,289276,289275,289274,289273,289272,289271,289270,289269,289268,289267,289266,289265,289264,289263,289262,289261,289260,289259,289258,289257,289256,289255,289254,289253,289252,289251,289250,289249,289248,289247,289246,289245,289244,289243,289242,289241,289240,289239,289238,289237,289236,289235,289234,289233,289232,289231,289230,289229,289228,289227,289226,289225,289224,289223,289222,289221,289220,289219,289218,289217,289216,289215,289214,289213,289212,289211,289210,289209,289208,289207,289206,289205,289204,289203,289202,289201,289200,289199,289198,289197,289196,289195,289194,289193,289192,289191,289190,289189,289188,289187,289186,289185,289184,289183,289182,289181,289180,289179,289178,289177,289176,289175,289174,289173,289172,289171,289170,289169,289168,289167,289166,289165,289164,289163,289162,289161,289160,289159,289158,289157,289156,289155,289154,289153,289152,289151,289150,289149,289148,289147,289146,289145,289144,289143,289142,289141,289140,289139,289138,289137,289136,289135,289134,289133,289132,289131,289130,289129,289128,289127,289126,289125,289124,289123,289122,289121,289120,289119,289118,289117,289116,289115,289114,289113,289112,289111,289110,289109,289108,289107,289106,289105,289104,289103,289102,289101,289100,289099,289098,289097,289096,289095,289094,289093,289092,289091,289090,289089,289088,289087,289086,289085,289084,289083,289082,289081,289080,289079,289078,289077,289076,289075,289074,289073,289072,289071,289070,289069,289068,289067,289066,289065,289064,289063,289062,289061,289060,289059,289058,289057,289056,289055,289054,289053,289052,289051,289050,289049,289048,289047,289046,289045,289044,289043,289042,289041,289040,289039,289038,289037,289036,289035,289034,289033,289032,289031,289030,289029,289028,289027,289026,289025,289024,289023,289022,289021,289020,289019,289018,289017,289016,289015,289014,289013,289012,289011,289010,289009,289008,289007,289006,289005,289004,289003,289002,289001,289000,288999,288998,288997,288996,288995,288994,288993,288992,288991,288990,288989,288988,288987,288986,288985,288984,288983,288982,288981,288980,288979,288978,288977,288976,288975,288974,288973,288972,288971,288970,288969,288968,288967,288966,288965,288964,288963,288962,288961,288960,288959,288958,288957,288956,288955,288954,288953,288952,288951,288950,288949,288948,288947,288946,288945,288944,288943,288942,288941,288940,288939,288938,288937,288936,288935,288934,288933,288932,288931,288930,288929,288928,288927,288926,288925,288924,288923,288922,288921,288920,288919,288918,288917,288916,288915,288914,288913,288912,288911,288910,288909,288908,288907,288906,288905,288904,288903,288902,288901,288900,288899,288898,288897,288896,288895,288894,288893,288892,288891,288890,288889,288888,288887,288886,288885,288884".split(",");
		
		for (int i = 0; i < solicitudes.length; i++) { 
		
			//CatParametros catParametrosFecha = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.FECHA_INICIO_TABLAS_MIGRACION_PANEL);
			FmatFtPanelControl fmatFtPanelControl = (FmatFtPanelControl) siafaManejador.findUniqueByProperties(FmatFtPanelControl.class, "prospectoOperaciones.idProsOper = ? ", Parser.mkLong(solicitudes[i]));

			generarContrato(Parser.mkLong(solicitudes[i]), obtenerUsuario(request.getSession()).getIdUsuario(),Parser.shDate(fmatFtPanelControl.getFechaFirma())) ;
			/*
			insert into OPERACIONES (ID_PROS_OPER, ID_PROPIETARIO, ID_ESTATUS_CARTERA, ID_TIPO_RENEG, ID_CONTROL_EXPEDIENTES, NUMERO_CONTRATO, POLIZA, REFERENCIA_UNICA, FECHA_FIRMA, FECHA_PAGO, FECHA_ACTIVACION, MENSUALIDAD, COMISION_CEDIDA, id_tipo_cartera, fecha_vencimiento_poliza, folio_cancelacion_poliza, ID_ASEGURADORA, identificador_cnbv, consecutivo_cnbv, id_valida_expediente, ID_OPER) values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
			insert into FMATF_T_REF_POLIZAS (REF_POLIZA, ID_COTIZACION, ID_ACCESORIO_FINANCIADO) values (?, ?, ?)
			insert into FMATF_T_BITACORA_TXNS (ID_USUARIO, ID_TIPO_TXN, CVE_OBJETO, CVE_PANTALLA, CVE_MODULO, CVE_SISTEMA, FECHA_TXN, DESCRIPCION, COMPORTAMIENTO_INICIAL, COMPORTAMIENTO_FINAL, ID_BITACORA_TXN) values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
			update PROSPECTO_OPERACIONES set CVE_STATUS=?, ID_DATOS_PER_NIVEL=?, RFC=?, FECHA_ENTRADA=?, id_tipo_poliza=?, cve_status_formatopago=?, FECHA_FORMATOPAGO=?, nombre_aseguradora=?, NOMBRE_PAQUETE=?, id_Tipo_Broker=?, url_Emision_Poliza_Auto=?, url_Emision_Poliza_Vida=?, FECHA_TESORERIA=?, id_tipo_financiamiento=?, seguro_gratis=?, derecho_poliza=? where ID_PROS_OPER=?
			*/ 
			
			
			SqlDatosCotizacion datosCotizacion = consultaDetalleOperacionManejador.obtenerDatosGeneralesCotizacion(Parser.mkLong(solicitudes[i]));

			SqlDatosOperacion datosOperacion = new SqlDatosOperacion();
			datosOperacion.setIdOper(forma.getIdOperTablaDetalle());
			datosOperacion.setPlazo(datosCotizacion.getPlazoInicial());
			datosOperacion.setPrincipal(datosCotizacion.getAuto()+datosCotizacion.getGarantiaExtendida()+datosCotizacion.getLocalizador()+
					datosCotizacion.getAccesorios()+datosCotizacion.getAsistenciaIntegral()+
					datosCotizacion.getGarantiaEstetica()+ datosCotizacion.getPlusKey()+ datosCotizacion.getLlantaRin()+
					datosCotizacion.getAsistenciaFuneraria()+ datosCotizacion.getCeroDeducible()+datosCotizacion.getCarCover()
					);
			datosOperacion.setSeguroAuto(datosCotizacion.getSeguroAuto());
			datosOperacion.setSeguroVida(datosCotizacion.getSeguroVida());
			datosOperacion.setComisionApertura(datosCotizacion.getComisionAperturaConIVA());
			datosOperacion.setIvaComisionApertura(0.0);
			datosOperacion.setTasaInteres(datosCotizacion.getTasa()/100);
			datosOperacion.setTasaIva(datosCotizacion.getIva());
			
			//amortizacionDetalleManejador.eliminarTablaDesde(datosOperacion.getIdOper(), 1L);
			
			Date fechaFirma = null;
			
			//FmatFtPanelControl fmatFtPanelControl = (FmatFtPanelControl) siafaManejador.findUniqueByProperties(FmatFtPanelControl.class, "prospectoOperaciones.idProsOper = ? ", datosCotizacion.getIdProsOper());
			if(fmatFtPanelControl != null) {
				fechaFirma = fmatFtPanelControl.getFechaFirma();
			}
			Operaciones operacionesNuevo =  (Operaciones) siafaManejador.findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ? ", datosCotizacion.getIdProsOper());
			datosOperacion.setIdOper(operacionesNuevo.getIdOper());
			amortizacionDetalleManejador.guardarTablasAmortizacion(datosOperacion, 1l, fechaFirma, datosOperacion.getPlazo(),false);
		
			guardarPPA(operacionesNuevo.getIdOper(), operacionesNuevo.getNumeroContrato());
			
			Double importeSeguroVida = 0.0;
			Double importeSeguroAuto = 0.0;
			boolean seguroExterno = false;
			boolean seguroGratis = false;
			boolean seguroContado =false;
			ProspectoOperaciones prospectoOperacionesNuevo =(ProspectoOperaciones) siafaManejador.findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ?", operacionesNuevo.getProspectoOperaciones().getIdProsOper());
			
			List<VwProsAccesoriosFinanciados> vwProsAccesoriosFinanciadosLista = (List<VwProsAccesoriosFinanciados>) siafaManejador.findByProperties(VwProsAccesoriosFinanciados.class, "prospectoOperaciones.idProsOper = ? ",operacionesNuevo.getProspectoOperaciones().getIdProsOper());
			if(!vwProsAccesoriosFinanciadosLista.isEmpty()){
				for (VwProsAccesoriosFinanciados element : vwProsAccesoriosFinanciadosLista) {
						importeSeguroVida = (element.getSeguroVida()==null?0.0:element.getSeguroVida());
						importeSeguroAuto = (element.getSeguroAuto()==null?0.0:element.getSeguroAuto());
						Double seguroExternoMonto = element.getOtrosGastos();
						if(seguroExternoMonto > 0.0){
							seguroExterno = true;
						}else{
							seguroExterno = false;
						}
						
						
				}
			}

			if(AperturaConstantes.SEGURO_GRATIS.equals(prospectoOperacionesNuevo.getSeguroGratis())){
				seguroGratis = true;
			}else{
				seguroGratis = false;
			}
			
			VwProsAccesoriosFinanciados vwProsAccesoriosFinanciados = (VwProsAccesoriosFinanciados) siafaManejador.findUniqueByProperties(VwProsAccesoriosFinanciados.class, "idProsOper = ? ",operacionesNuevo.getProspectoOperaciones().getIdProsOper());
			List<ResidenciaMovtosCotizacion> residenciaMovtosCotizacionList = (List<ResidenciaMovtosCotizacion>) siafaManejador.findByProperties(ResidenciaMovtosCotizacion.class, " id.catOpcionesAccesorios.idOpcionAccesorio = 3 and catFormaLiquidacion.idFormaLiquidacion = 2 and id.cotizaciones.idCotizacion = ? ",vwProsAccesoriosFinanciados.getCotizaciones().getIdCotizacion());
			
			if(!residenciaMovtosCotizacionList.isEmpty()){
				seguroContado = true;
			}else{
				seguroContado = false;
			}
			
			
//			Double cat = cat2015Manejador.mkCatOpGenerico(datosCotizacion.getIdCotizacion(), new Date(),null,prospectoOperacionesNuevo.getFmatfTCatTipoPoliza().getDescripcion(),importeSeguroVida,importeSeguroAuto,seguroExterno,seguroGratis,seguroContado);
//			cat = FormatNumber.porcentaje(cat, 1);
//			CotizadorManejador cotizadorManejador  = new CotizadorManejador();
//			cotizadorManejador.guardarCat(operacionesNuevo.getProspectoOperaciones().getIdProsOper(), cat);
			activacionesManejador.ejecutarActivacionOperacion(operacionesNuevo.getIdOper(), fechaFirma,  operacionesNuevo.getPoliza(), operacionesNuevo.getFechaVencimientoPoliza(), obtenerUsuario(request.getSession()).getIdUsuario());

		
		}
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("generarTablaDetalle, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
	@SuppressWarnings("unchecked")
	public ActionForward actalizarComisionRecibo(ActionMapping mapping, ActionForm form, 
			HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			List<FmatfTBitComisionInteres> listaFmatfTBitComisionInteres = (List<FmatfTBitComisionInteres>)
			siafaManejador.findByProperties(FmatfTBitComisionInteres.class, "prospectoOperaciones.idProsOper = ? and recibo = ? ",new Long(forma.getIdConsultas()), new Long(forma.getReciboForma()));
			if(!listaFmatfTBitComisionInteres.isEmpty()){
				for (FmatfTBitComisionInteres element : listaFmatfTBitComisionInteres) {
					element.setComision(forma.getComisionForma());
					element.setIva_comision(forma.getIvaForma());
					siafaManejador.guardar(element);
				}
			}
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("actalizarComisionRecibo, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
	public ActionForward insertarComisionRecibo(ActionMapping mapping, ActionForm form, 
			HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			Operaciones operaciones = 
				(Operaciones) getSiafaManejador().findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ? ", new Long(forma.getIdConsultas()));

			
			FmatfTBitComisionInteres fmatfTBitComisionInteres = new FmatfTBitComisionInteres();
			fmatfTBitComisionInteres.setComision(forma.getComisionForma());
			//fmatfTBitComisionInteres.setDetCobros(new DetCobros());
			fmatfTBitComisionInteres.setFechaAuditoria(new Date());
			fmatfTBitComisionInteres.setFechaEntrada(new Date());
			//fmatfTBitComisionInteres.setFmatfTBitAmortizaModifica(fmatfTBitAmortizaModifica);
			fmatfTBitComisionInteres.setIva_comision(forma.getIvaForma());
			fmatfTBitComisionInteres.setOperaciones(new Operaciones(operaciones.getIdOper()));
			fmatfTBitComisionInteres.setPagoCapitalActivo(forma.getCampoPagoCapital());
			fmatfTBitComisionInteres.setProspectoOperaciones(new ProspectoOperaciones(operaciones.getProspectoOperaciones().getIdProsOper()));
			fmatfTBitComisionInteres.setRecibo(new Long(forma.getReciboForma()));
			siafaManejador.guardar(fmatfTBitComisionInteres);
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("insertarComisionRecibo, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
	@SuppressWarnings("unchecked")
	public ActionForward eliminarComisionRecibo(ActionMapping mapping, ActionForm form, 
			HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			List<FmatfTBitComisionInteres> listaFmatfTBitComisionInteres = (List<FmatfTBitComisionInteres>)
			siafaManejador.findByProperties(FmatfTBitComisionInteres.class, "idComisionInteres = ? ",
					new Long(forma.getIdConsultas()));
			if(!listaFmatfTBitComisionInteres.isEmpty()){
				for (FmatfTBitComisionInteres element : listaFmatfTBitComisionInteres) {
					siafaManejador.eliminar(element);
				}
			}
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("insertarComisionRecibo, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	@SuppressWarnings("unchecked")
	public ActionForward consultarComision(ActionMapping mapping, ActionForm form, 
			HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			List<FmatfTBitComisionInteres> listaFmatfTBitComisionInteres = (List<FmatfTBitComisionInteres>)
			siafaManejador.findByProperties(FmatfTBitComisionInteres.class, "prospectoOperaciones.idProsOper = ? ",
					new Long(forma.getIdConsultas()));
			if(!listaFmatfTBitComisionInteres.isEmpty()){
				request.setAttribute("listaCovid", listaFmatfTBitComisionInteres);
			}
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("consultarComision, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
	@SuppressWarnings("unchecked")
	public ActionForward editarEncabezados(ActionMapping mapping, ActionForm form, 
			HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			List<ArchivoXlsHoja> listaArchivoXlsHoja = (List<ArchivoXlsHoja>)
			siafaManejador.findByProperties(ArchivoXlsHoja.class, "titulo = ? ", forma.getCampoPagoCapital().trim());
			for (ArchivoXlsHoja element : listaArchivoXlsHoja) {
				element.setColumnas(forma.getReciboForma().shortValue());
				element.setEncabezado(forma.getConjuntoIdOperAplicados());
				element.setContenido(forma.getConjuntoIdDetCobroAplicados());
				siafaManejador.guardar(element);
			}
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("editarEncabezados, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
	
	@SuppressWarnings("unchecked")
	public ActionForward ejecutarComisionRe(ActionMapping mapping, ActionForm form, 
			HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			ReConstructorSqlFilter  filter =new ReConstructorSqlFilter(forma.getConjuntoIdOperAplicados());
			List <SqlDatosComi> listaReconstructor = (List <SqlDatosComi>) filterService.findBySqlFilter(filter);
		
			Long cont = 0L;

			if(!listaReconstructor.isEmpty()){
				for (SqlDatosComi element : listaReconstructor) {
					
					if(element.getRecibo() == null){
						continue;
					}
					
					Operaciones operaciones = 
						(Operaciones) getSiafaManejador().findUniqueByProperties(Operaciones.class, 
								"idOper = ? ", new Long(element.getIdOper()));
					ProspectoOperaciones prospectoOperaciones = 
						(ProspectoOperaciones) getSiafaManejador().findUniqueByProperties(ProspectoOperaciones.class, 
								"idProsOper = ? and catStatusOperacion.cveStatus in(7L,8L,25L) ", new Long(operaciones.getProspectoOperaciones().getIdProsOper()));
//					VwProsVehiculoCotizacion vwProsVehiculoCotizacion = 
//						(VwProsVehiculoCotizacion) getSiafaManejador().findUniqueByProperties(VwProsVehiculoCotizacion.class,
//								"idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());
//					Cotizaciones cotizaciones = 
//						(Cotizaciones) getSiafaManejador().findUniqueByProperties
//						(Cotizaciones.class, "idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
					System.out.println("id_oper: "+ operaciones.getIdOper());

					List<Amortizaciones> consultalist = new ArrayList<Amortizaciones>();
					try {
						consultalist = (List<Amortizaciones>) 
						getSiafaManejador().findByProperties(Amortizaciones.class, "id.operaciones.idOper = ? " +
								"and id.numeroRecibo >= ? order by id.numeroRecibo asc ",operaciones.getIdOper(),element.getRecibo());
		
					} catch (Exception e) {
						e.printStackTrace();
					}
					
					
//					List<FmatfTBitComisionInteres> fmatfTBitComisionIntereslist = (List<FmatfTBitComisionInteres>) 
//					getSiafaManejador().findByProperties(FmatfTBitComisionInteres.class, "prospectoOperaciones.idProsOper = ? " +
//							"and recibo >= ?  ",operaciones.getProspectoOperaciones().getIdProsOper(),element.getRecibo());
//					
					//if(fmatfTBitComisionIntereslist.isEmpty()){
					
						//if(element.getComision() > 0.0 && element.getIva() > 0.0){
						if(prospectoOperaciones!=null){
							
							
							Long tamanioTablaNueva = 0L;
							if(!consultalist.isEmpty()){
								for (Amortizaciones elemento : consultalist) {
										if(elemento.getInteres() >  0.0 ){
											tamanioTablaNueva++;
										}
								}
							}
							
//							if(tamanioTablaNueva >= 2 ){
//								tamanioTablaNueva--;
//							}
							Long reciboFinalResiduo = 0L;
							
							Double comisionFinalUltimoRecibo = 0.0;
							Double ivaFinalUltimoRecibo =0.0;

							Double comisionParcial = 0.0;
							Double ivaComisionParcial = 0.0;

							Double comisionBaseNuevaCalculo = 0.0;
							Double comisionIvaBaseNuevaCalculo = 0.0;
							
							Double comisionBase = 0.0;
							Double ivaBase =0.0;
							
							if(tamanioTablaNueva >= SiafaConstantes.DOS_LONG){
								
								//comisionBase = cotizaciones.getComisionInteresTotal();
								//ivaBase = cotizaciones.getComisionIvaTotal();
								
								
								
								//debe estar haciendo algo mal en la resta del total menos lo cobrado
								comisionBaseNuevaCalculo = /*comisionBase -*/ (element.getComision()==null?0.0:element.getComision());
								comisionIvaBaseNuevaCalculo =/* ivaBase -*/ (element.getIva()==null?0.0:element.getIva());
								
								comisionParcial = (comisionBaseNuevaCalculo/(tamanioTablaNueva-SiafaConstantes.UNO_LONG));
								comisionParcial = Parser.round6(comisionParcial);
								ivaComisionParcial = (comisionIvaBaseNuevaCalculo/(tamanioTablaNueva-SiafaConstantes.UNO_LONG));
								ivaComisionParcial = Parser.round6(ivaComisionParcial);
								//hay que validar q la suma de los parciales de el total, ahi se berificara 
								int comisionInt =(int)comisionParcial.doubleValue(); 
								comisionParcial = new Double(comisionInt);
								
								int ivaInt =(int)ivaComisionParcial.doubleValue(); 
								ivaComisionParcial = new Double(ivaInt);
								
								Double comisionUltimoRecibo =comisionParcial * (tamanioTablaNueva-SiafaConstantes.UNO_LONG);
								comisionFinalUltimoRecibo =comisionUltimoRecibo;
								comisionFinalUltimoRecibo = comisionBaseNuevaCalculo-comisionFinalUltimoRecibo;
								comisionFinalUltimoRecibo = Parser.round6(comisionFinalUltimoRecibo);
								
								Double ivaUltimoRecibo =ivaComisionParcial * (tamanioTablaNueva-SiafaConstantes.UNO_LONG);
								ivaFinalUltimoRecibo = ivaUltimoRecibo;
								ivaFinalUltimoRecibo = comisionIvaBaseNuevaCalculo-ivaFinalUltimoRecibo;
								ivaFinalUltimoRecibo = Parser.round6(ivaFinalUltimoRecibo);
								
								Collections.reverse(consultalist);
								if(!consultalist.isEmpty()){
									reciboFinalResiduo = consultalist.get(0).getId().getNumeroRecibo();
								}
								
								
							}else if(SiafaConstantes.UNO_LONG.equals(tamanioTablaNueva)){
								Collections.reverse(consultalist);
									if(!consultalist.isEmpty()){
										reciboFinalResiduo = consultalist.get(0).getId().getNumeroRecibo();
										//comisionBase = cotizaciones.getComisionInteresTotal();
										//comisionIvaBaseNuevaCalculo = cotizaciones.getComisionIvaTotal();
										comisionFinalUltimoRecibo = Parser.round6(/*comisionBase-*/(element.getComision()==null?0.0:element.getComision()));
										ivaFinalUltimoRecibo = Parser.round6(comisionIvaBaseNuevaCalculo-(element.getIva()==null?0.0:element.getIva()));
					
									}						
							 }else if(SiafaConstantes.CERO_LONG.equals(tamanioTablaNueva)){
								Collections.reverse(consultalist);
								if(!consultalist.isEmpty()){
									reciboFinalResiduo = consultalist.get(0).getId().getNumeroRecibo();
									//comisionBase = cotizaciones.getComisionInteresTotal();
									//comisionIvaBaseNuevaCalculo = cotizaciones.getComisionIvaTotal();
									comisionFinalUltimoRecibo = Parser.round6(/*comisionBase-*/(element.getComision()==null?0.0:element.getComision()));
									ivaFinalUltimoRecibo = Parser.round6(comisionIvaBaseNuevaCalculo-(element.getIva()==null?0.0:element.getIva()));
				
								}
							}
								
							
							if(new Double(0.0).equals(comisionIvaBaseNuevaCalculo)){
								ivaComisionParcial = 0.0;
								ivaFinalUltimoRecibo = 0.0;
							}
							
							
					
							Collections.reverse(consultalist);
							
							if(new Double(0.0).equals(comisionIvaBaseNuevaCalculo)){
								ivaComisionParcial = 0.0;
								ivaFinalUltimoRecibo = 0.0;
							}

//							
//							FmatfTBitComisionInteres fmatfTBitComisionInteres = new FmatfTBitComisionInteres();
//							fmatfTBitComisionInteres.setComision(0.0);
//							fmatfTBitComisionInteres.setIva_comision(0.0);
//							fmatfTBitComisionInteres.setFechaAuditoria(new Date());
//							fmatfTBitComisionInteres.setFechaEntrada(new Date());
//							fmatfTBitComisionInteres.setRecibo(999L);
//							fmatfTBitComisionInteres.setProspectoOperaciones(new ProspectoOperaciones(84536L));
//							fmatfTBitComisionInteres.setOperaciones(new Operaciones(26255L));
//							getSiafaManejador().guardar(fmatfTBitComisionInteres);

								
								for (Amortizaciones elementee : consultalist) {
									if(elementee.getNumeroRecibo() >=  element.getRecibo()){
										FmatfTBitComisionInteres fmatfTBitComisionInteres = new FmatfTBitComisionInteres();
										if(elementee.getInteres() <= 0.0 ){
											if(SiafaConstantes.CERO_LONG.equals(tamanioTablaNueva)){
												if(reciboFinalResiduo.equals(elementee.getNumeroRecibo())){
													fmatfTBitComisionInteres.setComision(comisionFinalUltimoRecibo);
													fmatfTBitComisionInteres.setIva_comision(ivaFinalUltimoRecibo);
												}else{
													fmatfTBitComisionInteres.setComision(comisionParcial);
													fmatfTBitComisionInteres.setIva_comision(ivaComisionParcial);

												}
												fmatfTBitComisionInteres.setPagoCapitalActivo("LIQUIDACION");
											}else{
												if(reciboFinalResiduo.equals(elementee.getNumeroRecibo())){
													fmatfTBitComisionInteres.setComision(comisionFinalUltimoRecibo);
													fmatfTBitComisionInteres.setIva_comision(ivaFinalUltimoRecibo);
												}else{
													fmatfTBitComisionInteres.setComision(0.0);
													fmatfTBitComisionInteres.setIva_comision(0.0);
												}
												fmatfTBitComisionInteres.setPagoCapitalActivo(SiafaConstantes.ACTIVO);
											}
											
										}else{
											if(reciboFinalResiduo.equals(elementee.getNumeroRecibo())){
												fmatfTBitComisionInteres.setComision(comisionFinalUltimoRecibo);
												fmatfTBitComisionInteres.setIva_comision(ivaFinalUltimoRecibo);
												fmatfTBitComisionInteres.setPagoCapitalActivo("LIQUIDACION");
											}else{
												fmatfTBitComisionInteres.setComision(comisionParcial);
												fmatfTBitComisionInteres.setIva_comision(ivaComisionParcial);

											}					
										}
										fmatfTBitComisionInteres.setFechaAuditoria(new Date());
										fmatfTBitComisionInteres.setFechaEntrada(elementee.getFechaInicio());
										fmatfTBitComisionInteres.setRecibo(elementee.getNumeroRecibo());
										fmatfTBitComisionInteres.setProspectoOperaciones(new ProspectoOperaciones(operaciones.getProspectoOperaciones().getIdProsOper()));
										fmatfTBitComisionInteres.setOperaciones(new Operaciones(operaciones.getIdOper()));
										getSiafaManejador().guardar(fmatfTBitComisionInteres);
									}
								}
								
								
				
						
							
							
							
							
							
						}
					//}
					//}
					
					
					
								cont++;
								//System.out.println("id_oper: "+element.getIdOper()+" contador: "+cont);
				}
			}
			System.out.println("termino guardarComisionReConstruida");
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("guardarComisionParcialCovidMarzo, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	@SuppressWarnings("unchecked")
	public ActionForward eliminarComisionReConstruida(ActionMapping mapping, ActionForm form, 
			HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			EliminadorSqlFilter  filter =new EliminadorSqlFilter(forma.getConjuntoIdOperAplicados());
			List <SqlDatosEliminaComi> listaReconstructor = (List <SqlDatosEliminaComi>) filterService.findBySqlFilter(filter);
		
			Long cont = 0L;

			if(!listaReconstructor.isEmpty()){
				for (SqlDatosEliminaComi element : listaReconstructor) {
					System.out.println("id_oper: "+element.getIdOper()+" solicitud: "+element.getIdProsOper()+"recibo: "+element.getRecibo());
					Operaciones operaciones = 
						(Operaciones) getSiafaManejador().findUniqueByProperties(Operaciones.class, 
								"prospectoOperaciones.idProsOper = ? ", new Long(element.getIdProsOper()));
					if(operaciones!= null){
						ProspectoOperaciones prospectoOperaciones = 
							(ProspectoOperaciones) getSiafaManejador().findUniqueByProperties(ProspectoOperaciones.class, 
									"idProsOper = ? and catStatusOperacion.cveStatus in(7L,8L,25L) ", new Long(operaciones.getProspectoOperaciones().getIdProsOper()));
						
						if(prospectoOperaciones!=null){
								List<FmatfTBitComisionInteres> consultaBitacora = (List<FmatfTBitComisionInteres>) 
								getSiafaManejador().findByProperties(FmatfTBitComisionInteres.class, "prospectoOperaciones.idProsOper = ? " +
										"and recibo >= ? order by recibo asc ",operaciones.getProspectoOperaciones().getIdProsOper(),element.getRecibo());
								if(!consultaBitacora.isEmpty()){
									for (FmatfTBitComisionInteres elemento : consultaBitacora) {
										System.out.println("id: "+elemento.getIdComisionInteres()+"comi: "+elemento.getComision()+"iva: "+elemento.getIva_comision()+" recibo: "+elemento.getRecibo());
										getSiafaManejador().eliminar(elemento);
									}	
								}
						}
						cont++;
						System.out.println("id_oper: "+element.getIdOper()+" contador: "+cont);
					}
					
	
				}
			}
			System.out.println("termino eliminarComisionReConstruida");
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("guardarComisionParcialCovidMarzo, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
	@SuppressWarnings("unchecked")
	public ActionForward consultarDuplicados(ActionMapping mapping, ActionForm form, 
			HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			DuplicadosComisionSqlFilter  filter =new DuplicadosComisionSqlFilter();
			List <SqlDatosEliminaComi> listaDuplicados = (List <SqlDatosEliminaComi>) filterService.findBySqlFilter(filter);
			if(!listaDuplicados.isEmpty()){
					request.setAttribute("listaDuplicados", listaDuplicados);
			}
		
			System.out.println("termino consultarDuplicados");
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("guardarComisionParcialCovidMarzo, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
	@SuppressWarnings("unchecked")
	public ActionForward eliminarReestructura(ActionMapping mapping, ActionForm form, 
			HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			
			FmatFtRelReestructurados fmatFtRelReestructurados = null;
			if(forma.getIdConsultas() != null){
				fmatFtRelReestructurados = (FmatFtRelReestructurados) siafaManejador.findUniqueByProperties(FmatFtRelReestructurados.class, "operaciones.idOper = ? ",forma.getIdConsultas());
				siafaManejador.eliminar(fmatFtRelReestructurados);
			}else{
				List<FmatFtRelReestructurados> FmatFtRelReestructuradosLista = (List<FmatFtRelReestructurados>)
				siafaManejador.findByProperties(FmatFtRelReestructurados.class, "idReestructura > ? ",SiafaConstantes.CERO_LONG);
				
				if(!FmatFtRelReestructuradosLista.isEmpty()){
					request.setAttribute("FmatFtRelReestructuradosListaT", FmatFtRelReestructuradosLista);
				}
			}
			
			System.out.println("termino eliminarReestructura");
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("eliminarReestructura, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
	@SuppressWarnings("unchecked")
	public ActionForward consultarPendientesCovid(ActionMapping mapping, ActionForm form, 
			HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			ConsultarTraspasosErroneosSqlFilter  filter =new ConsultarTraspasosErroneosSqlFilter();
			List <SqlReestructuraCobro> listaPendientes = (List <SqlReestructuraCobro>) filterService.findBySqlFilter(filter);
			if(!listaPendientes.isEmpty()){
					request.setAttribute("listaPendientesCovid", listaPendientes);
			}
		
			System.out.println("termino consultarPendientesCovid");
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("consultarPendientesCovid, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
	public ActionForward guardarCarteraVigenteVencido(ActionMapping mapping, ActionForm form, 
			HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			Operaciones operaciones = 
				(Operaciones) getSiafaManejador().findUniqueByProperties(Operaciones.class, "idOper = ? ", 
						new Long(forma.getIdConsultas()));
			operaciones.setFmatfTCatEstatusCartera(new FmatfTCatEstatusCartera(forma.getReciboForma()));
			siafaManejador.guardar(operaciones);
		
			System.out.println("termino guardarCarteraVigenteVencido");
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("guardarCarteraVigenteVencido, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
	@SuppressWarnings("unchecked")
	public ActionForward consultarImpagosEstatus(ActionMapping mapping, ActionForm form, 
			HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			ConsultarImpagosEstatusSqlFilter  filter =new ConsultarImpagosEstatusSqlFilter(forma.getReciboForma());
			List <SqlReestructuraCobro> listaPendientes = (List <SqlReestructuraCobro>) filterService.findBySqlFilter(filter);
			if(!listaPendientes.isEmpty()){
					request.setAttribute("listaImpagosEstatus", listaPendientes);
			}
		
			System.out.println("termino consultarImpagosEstatus");
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("consultarImpagosEstatus, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	@SuppressWarnings("unchecked")
	public ActionForward consultarPagoNominalDeudaCovid(ActionMapping mapping, ActionForm form, 
			HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			NominalPagadoCovidDeudaSqlFilter  filter =new NominalPagadoCovidDeudaSqlFilter();
			List <SqlDatosComi> listaReconstructor = (List <SqlDatosComi>) filterService.findBySqlFilter(filter);
			if(!listaReconstructor.isEmpty()){
					request.setAttribute("listaNominalPagado", listaReconstructor);
			}
		
			System.out.println("termino consultarPagoNominalDeudaCovid");
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("consultarImpagosEstatus, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	

	@SuppressWarnings("unchecked")
	public ActionForward consultarVigentesContables(ActionMapping mapping, ActionForm form, 
			HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			ConsultarCandidatosVigentesSqlFilter  filter =new ConsultarCandidatosVigentesSqlFilter();
			List <SqlDatosEliminaComi> lista = (List <SqlDatosEliminaComi>) filterService.findBySqlFilter(filter);
			if(!lista.isEmpty()){
					request.setAttribute("listaVigentesConta", lista);
			}
		
			System.out.println("termino consultarVigentesContables");
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("consultarImpagosEstatus, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
	@SuppressWarnings("unchecked")
	public ActionForward guardarDomicilioLaboral(ActionMapping mapping, ActionForm form, 
			HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {


			Domicilios domiEmpleo = null;
			Prospecto  prospectoDomiEmpleo = null;
			List<Prospecto> prospectoNuevoLista = (List<Prospecto>) siafaManejador.findByProperties(Prospecto.class, "id.catPersonas.tipoPersona = 2  and id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 6 and id.catAccesorios.tipoAccesorio in (1) and statusActivo = 'S' ", new Long(forma.getIdConsultas()));
			if(!prospectoNuevoLista.isEmpty()){ 
				for (Prospecto element : prospectoNuevoLista) {
					prospectoDomiEmpleo = element;
					List<Domicilios> domiLista = (List<Domicilios>) siafaManejador.findByProperties(Domicilios.class, "idDomicilio = ? ",element.getId().getIdAccesorio());
					if(!domiLista.isEmpty()){ 
						for (Domicilios elemento : domiLista) {
							domiEmpleo = elemento;
						}
					}
				}
			}

			if( domiEmpleo != null) {
				
				domiEmpleo.setCalle(forma.getCalle());
				if(domiEmpleo.getFmatfTCatTiposDomicilios()==null){
					domiEmpleo.setFmatfTCatTiposDomicilios(new FmatfTCatTiposDomicilios());
					domiEmpleo.getFmatfTCatTiposDomicilios().setIdTiposDomicilios(new Long(forma.getTipocalle()));
				}else{
					domiEmpleo.getFmatfTCatTiposDomicilios().setIdTiposDomicilios(new Long(forma.getTipocalle()));

				}
				domiEmpleo.setColonia(forma.getColonia());
				domiEmpleo.setCp(forma.getCp());
				domiEmpleo.getCatCiudades().setCveCiudad(new Long(forma.getCiudad()));
				domiEmpleo.getCatEstados().setCveEstado(new Long(forma.getEstado()));
				domiEmpleo.setNumeroExt(forma.getNumeroExt());
				domiEmpleo.setNumeroInt(forma.getNumeroInt());
				domiEmpleo.setMesesResidencia(0L);
				domiEmpleo.setAniosResidencia(0L);
				domiEmpleo.setIdPucDomi(new Integer(0));
				siafaManejador.guardar(domiEmpleo);
			}	
			
		
			System.out.println("termino guardarDomicilioLaboral");
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("guardarDomicilioLaboral, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
	@SuppressWarnings("unchecked")
	public ActionForward guardarTelefonoLaboral(ActionMapping mapping, ActionForm form, 
			HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {


			Telefonos telefonoEmpleo = null;
			Prospecto  prospectoTeleEmpleo = null;
			List<Prospecto> prospectoNuevoLista = (List<Prospecto>) siafaManejador.findByProperties(Prospecto.class, "id.catPersonas.tipoPersona = 2  and id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 6 and id.catAccesorios.tipoAccesorio in (2) and statusActivo = 'S' ", new Long(forma.getIdConsultas()));
			if(!prospectoNuevoLista.isEmpty()){ 
				for (Prospecto element : prospectoNuevoLista) {
					prospectoTeleEmpleo = element;
					List<Telefonos> teleLista = (List<Telefonos>) siafaManejador.findByProperties(Telefonos.class, "idTelefono = ? and catTipoTelefonos.cveTipoTelefono = 2 ",element.getId().getIdAccesorio());
					if(!teleLista.isEmpty()){ 
						for (Telefonos elemento : teleLista) {
							telefonoEmpleo = elemento;
						}
					}
				}
			}

			if( telefonoEmpleo != null) {
				
				telefonoEmpleo.setTelefono(forma.getTelefono());
				telefonoEmpleo.setExtension(forma.getExtension());
				telefonoEmpleo.setLada(forma.getLada());
				
				siafaManejador.guardar(telefonoEmpleo);
			}	
			
		
			System.out.println("termino guardarTelefonoLaboral");
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("guardarTelefonoLaboral, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
	
	public ActionForward guardarSeguroVidaCotizacion(ActionMapping mapping, ActionForm form, 
			HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {

			FmatfTCatSeguroVidaPlazo seguroVida = (FmatfTCatSeguroVidaPlazo)siafaManejador.findById(forma.getReciboForma(), FmatfTCatSeguroVidaPlazo.class);
			seguroVida.setPrimaTotal(new Float(forma.getComisionForma()));
			siafaManejador.guardar(seguroVida);
		
			System.out.println("termino guardarSeguroVidaCotizacion");
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("guardarTelefonoLaboral, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	@SuppressWarnings("unchecked")
	public ActionForward consultarDictamen(ActionMapping mapping, ActionForm form, 
			HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {

			List<FmatfTpldValidacion> fmatfTpldValidacionLista = (List<FmatfTpldValidacion>) siafaManejador.findByProperties
			(FmatfTpldValidacion.class, "fmatfTcatClasificacionRies.idClasificacion = ? ", new Long(forma.getIdConsultas()));
			if(!fmatfTpldValidacionLista.isEmpty()){ 
				request.setAttribute("pldValidacionLista", fmatfTpldValidacionLista);
			}
				
			System.out.println("termino consultarDictamen");
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("guardarTelefonoLaboral, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
	@SuppressWarnings("unchecked")
	public ActionForward guardarHistoricoPld(ActionMapping mapping, ActionForm form, 
			HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {

			ConsultarHistoricoPldSqlFilter  filter =new ConsultarHistoricoPldSqlFilter(forma.getCampoPagoCapital());
			List <SqlDatosEliminaComi> lista = (List <SqlDatosEliminaComi>) filterService.findBySqlFilter(filter);
			if(!lista.isEmpty()){
				for (SqlDatosEliminaComi element : lista) {
					
					FmatfTPldApertura fmatfTPldApertura = new FmatfTPldApertura();
					fmatfTPldApertura.setFmatfTPldOrigenRecurso(new FmatfTPldOrigenRecurso(1L));
					fmatfTPldApertura.setProspectoOperaciones(new ProspectoOperaciones(element.getIdProsOper())); 
					fmatfTPldApertura.setPolitiExpTitularSINO("NO");
					fmatfTPldApertura.setPolitiExpSocioSINO("NO");
					fmatfTPldApertura.setPolitiExpAvalSINO("NO");
					fmatfTPldApertura.setPolitiExpSocioAvalSINO("NO");
					fmatfTPldApertura.setEfectivoOtros("EFECTIVO");
					fmatfTPldApertura.setPropiedadClientesTerceros("PROPIEDAD_DEL_CLIENTE");
					fmatfTPldApertura.setIdParientesPepRel(0L);
					fmatfTPldApertura.setIdPuestoPep(0L);
					fmatfTPldApertura.setIdPuestopepExtranjeroRel(0L);
					siafaManejador.guardar(fmatfTPldApertura);
				}
			}
			
			System.out.println("termino guardarHistoricoPld");
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("guardarTelefonoLaboral, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	@SuppressWarnings("unchecked")
	public ActionForward generarEfra(ActionMapping mapping, ActionForm form, 
			HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			ConsultaEfraSqlFilter  filter =new ConsultaEfraSqlFilter(forma.getCampoPagoCapital());
			List <SqlConsultaValor> lista = (List <SqlConsultaValor>) filterService.findBySqlFilter(filter);
			if(!lista.isEmpty()){
				for (SqlConsultaValor element : lista) {
					if(element.getMopActual() != null){
						
						puenteMops dato =  new puenteMops();
						dato.setIdProsOper(element.getIdProsOper());
						
						
						if("UR".equals(element.getMopActual())){
							dato.setMops("00");
						}else{
							dato.setMops(element.getMopActual());
						}

						if("UR".equals(element.getMopActual())){
							dato.setCalificadorMop(1L);
						}else if("00".equals(element.getMopActual())){
							dato.setCalificadorMop(1L);
						}else if("01".equals(element.getMopActual())){
							dato.setCalificadorMop(2L);
						}else if("02".equals(element.getMopActual())){
							dato.setCalificadorMop(3L);
						}else if("03".equals(element.getMopActual())){
							dato.setCalificadorMop(4L);
						}else if("04".equals(element.getMopActual())){
							dato.setCalificadorMop(5L);
						}else if("05".equals(element.getMopActual())){
							dato.setCalificadorMop(6L);
						}else if("06".equals(element.getMopActual())){
							dato.setCalificadorMop(7L);
						}else if("07".equals(element.getMopActual())){
							dato.setCalificadorMop(8L);
						}else if("96".equals(element.getMopActual())){
							dato.setCalificadorMop(9L);
						}else if("97".equals(element.getMopActual())){
							dato.setCalificadorMop(10L);
						}else if("99".equals(element.getMopActual())){
							dato.setCalificadorMop(11L);
						}
						dato.setTipoCredito(element.getTipoCredito());
						dato.setIdPersona(element.getIdPersona());
					    siafaManejador.guardar(dato);
					}
				}	
			}

			System.out.println("termino generarEfra");
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("generarEfra, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
	@SuppressWarnings("unchecked")
	public ActionForward generarEfraRepetitivo(ActionMapping mapping, ActionForm form, 
			HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			ConsultaEfraRepetitivoSqlFilter  filter =new ConsultaEfraRepetitivoSqlFilter(forma.getCampoPagoCapital());
			List <SqlConsultaValor> lista = (List <SqlConsultaValor>) filterService.findBySqlFilter(filter);
			if(!lista.isEmpty()){
				for (SqlConsultaValor element : lista) {
					if(element.getMopActual() != null){
						puenteRepetitivos dato =  new puenteRepetitivos();
						//dato.setIdPersona(new Long(element.getOtorgante()));
						dato.setPagos(new Long(element.getMopActual()));
						//dato.setIndicador(element.getIdentificador());
						dato.setIdProsOper(element.getIdProsOper());
						siafaManejador.guardar(dato);
					}

				}	
			}
			
			System.out.println("termino generarEfraRepetitivo");
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("generarEfraRepetitivo, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
	
	@SuppressWarnings("unchecked")
	public ActionForward generarEfraUdi(ActionMapping mapping, ActionForm form, 
			HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			Long contador = 0L;
			ConsultaEfraUdiSqlFilter  filter =new ConsultaEfraUdiSqlFilter(forma.getCampoPagoCapital());
			List <SqlConsultaValor> lista = (List <SqlConsultaValor>) filterService.findBySqlFilter(filter);
			if(!lista.isEmpty()){
				for (SqlConsultaValor element : lista) {
					if(element.getMopActual() != null){
						if(!"UR".equals(element.getMopActual())){
							if(!"00".equals(element.getMopActual())){
								if(!"01".equals(element.getMopActual())){
									if(!"02".equals(element.getMopActual())){
										
										puenteUdi dato =  new puenteUdi();
										dato.setIdProsOper(element.getIdProsOper());
										//dato.setMonto(new Double(element.getOtorgante()));
										dato.setMop(element.getMopActual());
										
										if("03".equals(element.getMopActual())){
											contador = 3L;
										}else if("04".equals(element.getMopActual())){
											contador = 4L;
										}else if("05".equals(element.getMopActual())){
											contador = 5L;
										}else if("06".equals(element.getMopActual())){
											contador = 6L;
										}else if("07".equals(element.getMopActual())){
											contador = 7L;
										}else if("96".equals(element.getMopActual())){
											contador = 8L;
										}else if("97".equals(element.getMopActual())){
											contador = 9L;
										}else if("99".equals(element.getMopActual())){
											contador = 10L;
										}
										
										dato.setMopNumero(contador); 
										//dato.setTipoCredito(element.getTipoCredito());
										//dato.setUdi(element.getUdi());
										siafaManejador.guardar(dato);
									}
									
									
								}
								
								
							}
							
							
						}
						
						
						
						
						
					}

				}	
			}
			
			System.out.println("termino generarEfraUdi");
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("generarEfraRepetitivo, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
	
	
	@SuppressWarnings("unchecked")
	public ActionForward guardarCuentaSci(ActionMapping mapping, ActionForm form, 
			HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {

			List<CatMinimo> minimo = (List<CatMinimo>) siafaManejador.findByProperties
			(CatMinimo.class, "idMinimo = ? ", new Long(forma.getIdOperTablaDetalle()));
			if(!minimo.isEmpty()){ 
				for (CatMinimo element : minimo) {
					element.setClaveCiBanco(forma.getCampoPagoCapital());
					siafaManejador.guardar(element);
				}
			}
				
			System.out.println("termino guardarCuentaSci");
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("guardarCuentaSci, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
	@SuppressWarnings("unchecked")
	public ActionForward consultarMalasAplicaciones(ActionMapping mapping, ActionForm form, 
			HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			ConsultaMalasAplicacionesCobroCobranzaSqlFilter  filter =new ConsultaMalasAplicacionesCobroCobranzaSqlFilter();
			List <SqlMalasAplicacionesCobro> lista = (List <SqlMalasAplicacionesCobro>) filterService.findBySqlFilter(filter);
			if(!lista.isEmpty()){
				forma.setMalasAplicacionesList(lista);
			}
			System.out.println("termino consultarMalasAplicaciones");
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("consultarMalasAplicaciones, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	@SuppressWarnings("unchecked")
	public ActionForward guardarTipoAplicacionCobro(ActionMapping mapping, ActionForm form, 
			HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			List<DetCobros> DetCobrosLista = (List<DetCobros>) siafaManejador.findByProperties(DetCobros.class, "idDetCobro = ? ",forma.getIdConsultas());
			for (DetCobros detCobros : DetCobrosLista) {
				if(detCobros.getCatTipoPago() != null){
					detCobros.setCatTipoAplicacionCobro(new CatTipoAplicacionCobro(forma.getRecibo()));
					siafaManejador.guardar(detCobros);
				}
			}
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("guardarTipoAplicacionCobro, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
	public ActionForward guardarCalculadoMoratorio(ActionMapping mapping, ActionForm form, 
			HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {

			Operaciones operaciones =(Operaciones)getSiafaManejador().findUniqueByProperties
			(Operaciones.class, "idOper = ?", new Long(forma.getIdOperMoratorioCalculado()));

			VwProsVehiculoCotizacion vwProsVehiculoCotizacion =(VwProsVehiculoCotizacion)getSiafaManejador().findUniqueByProperties
			(VwProsVehiculoCotizacion.class, "idProsOper = ?", operaciones.getProspectoOperaciones().getIdProsOper());

			Cotizaciones cotizaciones =(Cotizaciones)getSiafaManejador().findUniqueByProperties
			(Cotizaciones.class, "idCotizacion = ?", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
			
			FmatfTimpagoMoraCalculado fmatfTimpagoMoraCalculado = new FmatfTimpagoMoraCalculado();
			fmatfTimpagoMoraCalculado.setCatUsuarios(new CatUsuarios(2686L));
			fmatfTimpagoMoraCalculado.setFecha(new Date());
			
			Double calculo = forma.getCalculoMoratorio();
			Double calculoInteres = 0.0;
			Double calculoIva = 0.0;
			
			if(new Long(5L).equals(cotizaciones.getCatIva().getCveIva())){
				calculoInteres = forma.getCalculoMoratorio();
				calculoIva = 0.0;
			
			}else{
				calculoInteres = ((calculo) / (1.16));
				calculoIva = calculoInteres * 0.16;
			
			}
			
			calculoInteres = Parser.round2(calculoInteres);
			calculoIva = Parser.round2(calculoIva);
			
			fmatfTimpagoMoraCalculado.setImporte(calculoInteres);
			fmatfTimpagoMoraCalculado.setIva(calculoIva);
			fmatfTimpagoMoraCalculado.setMontoCalculado(calculo);
			fmatfTimpagoMoraCalculado.setNumeroRecibo(new Long(forma.getReciboMoratorioCalculado()));
			fmatfTimpagoMoraCalculado.setOperaciones(new Operaciones(new Long(forma.getIdOperMoratorioCalculado())));
			fmatfTimpagoMoraCalculado.setPendiente(0.0);
			fmatfTimpagoMoraCalculado.setDiasCalculo(null);
			fmatfTimpagoMoraCalculado.setFechaInicioCalculo(null);
			fmatfTimpagoMoraCalculado.setFechaFinCalculo(null);
			siafaManejador.guardar(fmatfTimpagoMoraCalculado);	
			
			
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("guardarTipoAplicacionCobro, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	public ActionForward actualizarCalculadoMoratorio(ActionMapping mapping, ActionForm form, 
			HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {

			FmatfTimpagoMoraCalculado fmatfTimpagoMoraCalculado =(FmatfTimpagoMoraCalculado)getSiafaManejador().findUniqueByProperties
			(FmatfTimpagoMoraCalculado.class, "idImpagoMoraCalculado = ?", forma.getIdCalculado());

			Operaciones operaciones =(Operaciones)getSiafaManejador().findUniqueByProperties
			(Operaciones.class, "idOper = ?", fmatfTimpagoMoraCalculado.getOperaciones().getIdOper());

			VwProsVehiculoCotizacion vwProsVehiculoCotizacion =(VwProsVehiculoCotizacion)getSiafaManejador().findUniqueByProperties
			(VwProsVehiculoCotizacion.class, "idProsOper = ?", operaciones.getProspectoOperaciones().getIdProsOper());

			Cotizaciones cotizaciones =(Cotizaciones)getSiafaManejador().findUniqueByProperties
			(Cotizaciones.class, "idCotizacion = ?", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
			
			
			Double calculo = forma.getCalculoMoratorio();
			Double calculoInteres = 0.0;
			Double calculoIva = 0.0;
			
			if(new Long(5L).equals(cotizaciones.getCatIva().getCveIva())){
				calculoInteres = forma.getCalculoMoratorio();
				calculoIva = 0.0;
			
			}else{
				calculoInteres = ((calculo) / (1.16));
				calculoIva = calculoInteres * 0.16;
			
			}
			
			calculoInteres = Parser.round2(calculoInteres);
			calculoIva = Parser.round2(calculoIva);
			
			fmatfTimpagoMoraCalculado.setImporte(calculoInteres);
			fmatfTimpagoMoraCalculado.setIva(calculoIva);
			fmatfTimpagoMoraCalculado.setMontoCalculado(calculo);
			//fmatfTimpagoMoraCalculado.setCatUsuarios(new CatUsuarios(2686L));
			//fmatfTimpagoMoraCalculado.setFecha(new Date());
			//fmatfTimpagoMoraCalculado.setNumeroRecibo(new Long(forma.getReciboMoratorioCalculado()));
			//fmatfTimpagoMoraCalculado.setOperaciones(new Operaciones(new Long(forma.getIdOperMoratorioCalculado())));
			//fmatfTimpagoMoraCalculado.setPendiente(0.0);
			//fmatfTimpagoMoraCalculado.setDiasCalculo(null);
			//fmatfTimpagoMoraCalculado.setFechaInicioCalculo(null);
			//fmatfTimpagoMoraCalculado.setFechaFinCalculo(null);
			siafaManejador.guardar(fmatfTimpagoMoraCalculado);	
			
			
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("actualizarCalculadoMoratorio, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
	@SuppressWarnings("unchecked")
	public ActionForward consultarCalculadoMoratorio(ActionMapping mapping, ActionForm form, 
			HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			List<FmatfTimpagoMoraCalculado> fmatfTimpagoMoraCalculadoLista = (List<FmatfTimpagoMoraCalculado>) siafaManejador.findByProperties
			(FmatfTimpagoMoraCalculado.class, "operaciones.idOper = ? ",forma.getIdOperMoratorioCalculado());
			if(!fmatfTimpagoMoraCalculadoLista.isEmpty()){
				for (FmatfTimpagoMoraCalculado element : fmatfTimpagoMoraCalculadoLista) {
					forma.getCalculoMoratorioList().add(element);
				}
			}
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("consultarCalculadoMoratorio, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
	
	
	
	@SuppressWarnings("unchecked")
	public ActionForward consultarCalculadoContraAsignado(ActionMapping mapping, ActionForm form, 
			HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			ConsultaCalculadoContraAsignadoSqlFilter  filter =new ConsultaCalculadoContraAsignadoSqlFilter();
			List <SqlCalculadoContraAsignado> lista = (List <SqlCalculadoContraAsignado>) filterService.findBySqlFilter(filter);
			if(!lista.isEmpty()){
				for (SqlCalculadoContraAsignado element : lista) {
					forma.getCalculadoContraAsignadoList().add(element);
				}
			}
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("consultarCalculadoContraAsignado, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
	
	
	public ActionForward ejecutarComisionReIndividual(ActionMapping mapping, ActionForm form, 
			HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			ReConstructorIndividualSqlFilter  filter =new ReConstructorIndividualSqlFilter(forma.getConjuntoIdOperAplicados(),forma.getFechaEntradaIndividual());
			List <SqlDatosComi> listaReconstructor = (List <SqlDatosComi>) filterService.findBySqlFilter(filter);
		
			Long cont = 0L;

			if(!listaReconstructor.isEmpty()){
				for (SqlDatosComi element : listaReconstructor) {
					
					if(element.getRecibo() == null){
						continue;
					}
					
					Operaciones operaciones = 
						(Operaciones) getSiafaManejador().findUniqueByProperties(Operaciones.class, 
								"idOper = ? ", new Long(element.getIdOper()));
					ProspectoOperaciones prospectoOperaciones = 
						(ProspectoOperaciones) getSiafaManejador().findUniqueByProperties(ProspectoOperaciones.class, 
								"idProsOper = ? and catStatusOperacion.cveStatus in(7L,8L,25L) ", new Long(operaciones.getProspectoOperaciones().getIdProsOper()));
//					VwProsVehiculoCotizacion vwProsVehiculoCotizacion = 
//						(VwProsVehiculoCotizacion) getSiafaManejador().findUniqueByProperties(VwProsVehiculoCotizacion.class,
//								"idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());
//					Cotizaciones cotizaciones = 
//						(Cotizaciones) getSiafaManejador().findUniqueByProperties
//						(Cotizaciones.class, "idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
					System.out.println("id_oper: "+ operaciones.getIdOper());

					List<Amortizaciones> consultalist = new ArrayList<Amortizaciones>();
					try {
						consultalist = (List<Amortizaciones>) 
						getSiafaManejador().findByProperties(Amortizaciones.class, "id.operaciones.idOper = ? " +
								"and id.numeroRecibo >= ? order by id.numeroRecibo asc ",operaciones.getIdOper(),element.getRecibo());
		
					} catch (Exception e) {
						e.printStackTrace();
					}
					
					
//					List<FmatfTBitComisionInteres> fmatfTBitComisionIntereslist = (List<FmatfTBitComisionInteres>) 
//					getSiafaManejador().findByProperties(FmatfTBitComisionInteres.class, "prospectoOperaciones.idProsOper = ? " +
//							"and recibo >= ?  ",operaciones.getProspectoOperaciones().getIdProsOper(),element.getRecibo());
//					
					//if(fmatfTBitComisionIntereslist.isEmpty()){
					
						//if(element.getComision() > 0.0 && element.getIva() > 0.0){
						if(prospectoOperaciones!=null){
							
							
							Long tamanioTablaNueva = 0L;
							if(!consultalist.isEmpty()){
								for (Amortizaciones elemento : consultalist) {
										if(elemento.getInteres() >  0.0 ){
											tamanioTablaNueva++;
										}
								}
							}
							
//							if(tamanioTablaNueva >= 2 ){
//								tamanioTablaNueva--;
//							}
							Long reciboFinalResiduo = 0L;
							
							Double comisionFinalUltimoRecibo = 0.0;
							Double ivaFinalUltimoRecibo =0.0;

							Double comisionParcial = 0.0;
							Double ivaComisionParcial = 0.0;

							Double comisionBaseNuevaCalculo = 0.0;
							Double comisionIvaBaseNuevaCalculo = 0.0;
							
							Double comisionBase = 0.0;
							Double ivaBase =0.0;
							
							if(tamanioTablaNueva >= SiafaConstantes.DOS_LONG){
								
								//comisionBase = cotizaciones.getComisionInteresTotal();
								//ivaBase = cotizaciones.getComisionIvaTotal();
								
								
								
								//debe estar haciendo algo mal en la resta del total menos lo cobrado
								comisionBaseNuevaCalculo = /*comisionBase -*/ (element.getComision()==null?0.0:element.getComision());
								comisionIvaBaseNuevaCalculo =/* ivaBase -*/ (element.getIva()==null?0.0:element.getIva());
								
								comisionParcial = (comisionBaseNuevaCalculo/(tamanioTablaNueva-SiafaConstantes.UNO_LONG));
								comisionParcial = Parser.round6(comisionParcial);
								ivaComisionParcial = (comisionIvaBaseNuevaCalculo/(tamanioTablaNueva-SiafaConstantes.UNO_LONG));
								ivaComisionParcial = Parser.round6(ivaComisionParcial);
								//hay que validar q la suma de los parciales de el total, ahi se berificara 
								int comisionInt =(int)comisionParcial.doubleValue(); 
								comisionParcial = new Double(comisionInt);
								
								int ivaInt =(int)ivaComisionParcial.doubleValue(); 
								ivaComisionParcial = new Double(ivaInt);
								
								Double comisionUltimoRecibo =comisionParcial * (tamanioTablaNueva-SiafaConstantes.UNO_LONG);
								comisionFinalUltimoRecibo =comisionUltimoRecibo;
								comisionFinalUltimoRecibo = comisionBaseNuevaCalculo-comisionFinalUltimoRecibo;
								comisionFinalUltimoRecibo = Parser.round6(comisionFinalUltimoRecibo);
								
								Double ivaUltimoRecibo =ivaComisionParcial * (tamanioTablaNueva-SiafaConstantes.UNO_LONG);
								ivaFinalUltimoRecibo = ivaUltimoRecibo;
								ivaFinalUltimoRecibo = comisionIvaBaseNuevaCalculo-ivaFinalUltimoRecibo;
								ivaFinalUltimoRecibo = Parser.round6(ivaFinalUltimoRecibo);
								
								Collections.reverse(consultalist);
								if(!consultalist.isEmpty()){
									reciboFinalResiduo = consultalist.get(0).getId().getNumeroRecibo();
								}
								
								
							}else if(SiafaConstantes.UNO_LONG.equals(tamanioTablaNueva)){
								Collections.reverse(consultalist);
									if(!consultalist.isEmpty()){
										reciboFinalResiduo = consultalist.get(0).getId().getNumeroRecibo();
										//comisionBase = cotizaciones.getComisionInteresTotal();
										//comisionIvaBaseNuevaCalculo = cotizaciones.getComisionIvaTotal();
										comisionFinalUltimoRecibo = Parser.round6(/*comisionBase-*/(element.getComision()==null?0.0:element.getComision()));
										ivaFinalUltimoRecibo = Parser.round6(comisionIvaBaseNuevaCalculo-(element.getIva()==null?0.0:element.getIva()));
					
									}						
							 }else if(SiafaConstantes.CERO_LONG.equals(tamanioTablaNueva)){
								Collections.reverse(consultalist);
								if(!consultalist.isEmpty()){
									reciboFinalResiduo = consultalist.get(0).getId().getNumeroRecibo();
									//comisionBase = cotizaciones.getComisionInteresTotal();
									//comisionIvaBaseNuevaCalculo = cotizaciones.getComisionIvaTotal();
									comisionFinalUltimoRecibo = Parser.round6(/*comisionBase-*/(element.getComision()==null?0.0:element.getComision()));
									ivaFinalUltimoRecibo = Parser.round6(comisionIvaBaseNuevaCalculo-(element.getIva()==null?0.0:element.getIva()));
				
								}
							}
								
							
							if(new Double(0.0).equals(comisionIvaBaseNuevaCalculo)){
								ivaComisionParcial = 0.0;
								ivaFinalUltimoRecibo = 0.0;
							}
							
							
					
							Collections.reverse(consultalist);
							
							if(new Double(0.0).equals(comisionIvaBaseNuevaCalculo)){
								ivaComisionParcial = 0.0;
								ivaFinalUltimoRecibo = 0.0;
							}

//							
//							FmatfTBitComisionInteres fmatfTBitComisionInteres = new FmatfTBitComisionInteres();
//							fmatfTBitComisionInteres.setComision(0.0);
//							fmatfTBitComisionInteres.setIva_comision(0.0);
//							fmatfTBitComisionInteres.setFechaAuditoria(new Date());
//							fmatfTBitComisionInteres.setFechaEntrada(new Date());
//							fmatfTBitComisionInteres.setRecibo(999L);
//							fmatfTBitComisionInteres.setProspectoOperaciones(new ProspectoOperaciones(84536L));
//							fmatfTBitComisionInteres.setOperaciones(new Operaciones(26255L));
//							getSiafaManejador().guardar(fmatfTBitComisionInteres);

								
								for (Amortizaciones elementee : consultalist) {
									if(elementee.getNumeroRecibo() >=  element.getRecibo()){
										FmatfTBitComisionInteres fmatfTBitComisionInteres = new FmatfTBitComisionInteres();
										if(elementee.getInteres() <= 0.0 ){
											if(SiafaConstantes.CERO_LONG.equals(tamanioTablaNueva)){
												if(reciboFinalResiduo.equals(elementee.getNumeroRecibo())){
													fmatfTBitComisionInteres.setComision(comisionFinalUltimoRecibo);
													fmatfTBitComisionInteres.setIva_comision(ivaFinalUltimoRecibo);
												}else{
													fmatfTBitComisionInteres.setComision(comisionParcial);
													fmatfTBitComisionInteres.setIva_comision(ivaComisionParcial);

												}
												fmatfTBitComisionInteres.setPagoCapitalActivo("LIQUIDACION");
											}else{
												if(reciboFinalResiduo.equals(elementee.getNumeroRecibo())){
													fmatfTBitComisionInteres.setComision(comisionFinalUltimoRecibo);
													fmatfTBitComisionInteres.setIva_comision(ivaFinalUltimoRecibo);
												}else{
													fmatfTBitComisionInteres.setComision(0.0);
													fmatfTBitComisionInteres.setIva_comision(0.0);
												}
												fmatfTBitComisionInteres.setPagoCapitalActivo(SiafaConstantes.ACTIVO);
											}
											
										}else{
											if(reciboFinalResiduo.equals(elementee.getNumeroRecibo())){
												fmatfTBitComisionInteres.setComision(comisionFinalUltimoRecibo);
												fmatfTBitComisionInteres.setIva_comision(ivaFinalUltimoRecibo);
												fmatfTBitComisionInteres.setPagoCapitalActivo("LIQUIDACION");
											}else{
												fmatfTBitComisionInteres.setComision(comisionParcial);
												fmatfTBitComisionInteres.setIva_comision(ivaComisionParcial);

											}					
										}
										fmatfTBitComisionInteres.setFechaAuditoria(new Date());
										fmatfTBitComisionInteres.setFechaEntrada(elementee.getFechaInicio());
										fmatfTBitComisionInteres.setRecibo(elementee.getNumeroRecibo());
										fmatfTBitComisionInteres.setProspectoOperaciones(new ProspectoOperaciones(operaciones.getProspectoOperaciones().getIdProsOper()));
										fmatfTBitComisionInteres.setOperaciones(new Operaciones(operaciones.getIdOper()));
										getSiafaManejador().guardar(fmatfTBitComisionInteres);
									}
								}
								
								
				
						
							
							
							
							
							
						}
					//}
					//}
					
					
					
								cont++;
								//System.out.println("id_oper: "+element.getIdOper()+" contador: "+cont);
				}
			}
			System.out.println("termino guardarComisionReConstruida");
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("guardarComisionParcialCovidMarzo, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	@SuppressWarnings("unchecked")
	public ActionForward eliminarComisionReConstruidaIndividual(ActionMapping mapping, ActionForm form, 
			HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			EliminadorIndividualSqlFilter  filter =new EliminadorIndividualSqlFilter(forma.getConjuntoIdOperAplicados(),forma.getFechaEntradaIndividual());
			List <SqlDatosEliminaComi> listaReconstructor = (List <SqlDatosEliminaComi>) filterService.findBySqlFilter(filter);
		
			Long cont = 0L;

			if(!listaReconstructor.isEmpty()){
				for (SqlDatosEliminaComi element : listaReconstructor) {
					System.out.println("id_oper: "+element.getIdOper()+" solicitud: "+element.getIdProsOper()+"recibo: "+element.getRecibo());
					Operaciones operaciones = 
						(Operaciones) getSiafaManejador().findUniqueByProperties(Operaciones.class, 
								"prospectoOperaciones.idProsOper = ? ", new Long(element.getIdProsOper()));
					if(operaciones!= null){
						ProspectoOperaciones prospectoOperaciones = 
							(ProspectoOperaciones) getSiafaManejador().findUniqueByProperties(ProspectoOperaciones.class, 
									"idProsOper = ? and catStatusOperacion.cveStatus in(7L,8L,25L) ", new Long(operaciones.getProspectoOperaciones().getIdProsOper()));
						
						if(prospectoOperaciones!=null){
								List<FmatfTBitComisionInteres> consultaBitacora = (List<FmatfTBitComisionInteres>) 
								getSiafaManejador().findByProperties(FmatfTBitComisionInteres.class, "prospectoOperaciones.idProsOper = ? " +
										"and recibo >= ? order by recibo asc ",operaciones.getProspectoOperaciones().getIdProsOper(),element.getRecibo());
								if(!consultaBitacora.isEmpty()){
									for (FmatfTBitComisionInteres elemento : consultaBitacora) {
										System.out.println("id: "+elemento.getIdComisionInteres()+"comi: "+elemento.getComision()+"iva: "+elemento.getIva_comision()+" recibo: "+elemento.getRecibo());
										getSiafaManejador().eliminar(elemento);
									}	
								}
						}
						cont++;
						System.out.println("id_oper: "+element.getIdOper()+" contador: "+cont);
					}
					
	
				}
			}
			System.out.println("termino eliminarComisionReConstruida");
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("guardarComisionParcialCovidMarzo, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
//	public ActionForward actualizarUsuarioPenalizacionesTotal(ActionMapping mapping, ActionForm form, 
//			HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
//		ReportePldForm forma=(ReportePldForm)form;
//		try {
//			
//			ActualizarUsurioPenalizacionesSqlFilter filter = new ActualizarUsurioPenalizacionesSqlFilter();
//			filterService.executeBySqlFilter(filter);
//			
//			forma.setForward("exito");
//		} catch (Exception e) {
//			log.error("consultarCalculadoContraAsignado, " + e.getMessage());			
//			SiafaHandlerException.handler(e,forma);
//			saveErrors(request,forma.getErrores());
//		}finally {
//		} 
//		return mapping.findForward(forma.getForward());
//	}
	
	
	
	
	@SuppressWarnings("unchecked")
	public ActionForward actualizarIvaHistorico(ActionMapping mapping, ActionForm form, 
			HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			List<CatIvaHistorico> catIvaHistoricoLista = (List<CatIvaHistorico>) 
			siafaManejador.findByProperties(CatIvaHistorico.class, "id= ? ",forma.getIdBusquedaIva());
			if(!catIvaHistoricoLista.isEmpty()){
				for (CatIvaHistorico element : catIvaHistoricoLista) {
					element.setCatIva(new CatIva(forma.getClaveIva()));
					element.setFmatfTCatTiposCartera(new FmatfTCatTiposCartera(forma.getTipoCarteraIva()));
					element.setFechaInicio(Parser.mkDate(forma.getFechaInicioIva()));
					element.setFechaFin(Parser.mkDate(forma.getFechaFinIva()));
					siafaManejador.guardar(element);
				}
			}
			System.out.println("termino actualizarIvaHistorico");
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("guardarComisionParcialCovidMarzo, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
	@SuppressWarnings("unchecked")
	public ActionForward eliminarAsientosContables(ActionMapping mapping, ActionForm form, 
			HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": eliminarAsientosContables ..");
			
			List<AsientosContables> asientosLista = (List<AsientosContables>) siafaManejador.findByProperties
			(AsientosContables.class, "operaciones.idOper in ("+forma.getIdOperElimina()+") and catTransacciones.idTransaccion = ? and contabilidad.idContabilidad = ? ",forma.getIdTransaccionElimina(),forma.getIdContabilidadElimina());
			if(!asientosLista.isEmpty()){
				for (AsientosContables element : asientosLista) {
					siafaManejador.eliminar(element);
				}
			}
			forma.setForward("exito");
			
		} catch (Exception e) {
			log.error("eliminarAsientosContables, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
	@SuppressWarnings("unchecked")
	public ActionForward consultarIdContabilidad(ActionMapping mapping, ActionForm form, 
			HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": consultarIdContabilidad ..");
			
			List<AsientosContables> asientosLista = (List<AsientosContables>) siafaManejador.findByProperties(AsientosContables.class, "contabilidad.idContabilidad = ? ",forma.getIdContabilidadConsulta());
			forma.setListaAsientosContables(asientosLista);
			
			response.setHeader("Content-Disposition", "attachment; filename=" + "asientos_id_contabilidad.csv");
			response.setContentType("text/plain");//application/CSV
			PrintWriter out = response.getWriter();
			out.println("ID_OPER,ID_CONTABLE,TRANSACCION,CONTABILIDAD,ID_CUENTA,IMPORTE,NATURALEZA,REFERENCIA,RECIBO,REVERSO");				
			for (AsientosContables conta : asientosLista) {
					out.println(mkRegisterConsultaId(conta));
			}
			out.close();
			
			forma.setForward("exito");
			
		} catch (Exception e) {
			log.error("consultarIdContabilidad, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
	public String mkRegisterConsultaId(AsientosContables conta) throws FinanMadridException {
		System.out.println("exportar...");
		try {
					
			StringBuilder contableTxt = new StringBuilder();

			if(conta.getOperaciones().getIdOper()!=null){
				contableTxt.append(conta.getOperaciones().getIdOper());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getIdContable()!=null){
				contableTxt.append(conta.getIdContable());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getCatTransacciones().getIdTransaccion()!=null){
				contableTxt.append(conta.getCatTransacciones().getIdTransaccion());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getContabilidad().getIdContabilidad()!=null){
				contableTxt.append(conta.getContabilidad().getIdContabilidad());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getCatCuentasContables().getIdCuenta()!=null){
				contableTxt.append(conta.getCatCuentasContables().getIdCuenta());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getImporte()!=null){
				contableTxt.append(conta.getImporte());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getNaturaleza()!=null){
				contableTxt.append(conta.getNaturaleza());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getReferencia()!=null){
				contableTxt.append(conta.getReferencia());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getNumeroRecibo()!=null){
				contableTxt.append(conta.getNumeroRecibo());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getReverso()!=null){
				contableTxt.append(conta.getReverso());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			return contableTxt.toString();
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar mkRegisterConsultaId");
		}
	}
	
	
	
	public ActionForward acualizarTripartitoNulos(ActionMapping mapping, ActionForm form, 
			HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": acualizarTripartitoNulos ..");
			
			FmatFtScoringTripartito fmatFtScoringTripartitoInicial = (FmatFtScoringTripartito) siafaManejador.findUniqueByProperties(FmatFtScoringTripartito.class
					, "prospectoOperaciones.idProsOper = ?  ", forma.getIdConsultas());
			fmatFtScoringTripartitoInicial.setImporteFinanciado(null);
			fmatFtScoringTripartitoInicial.setImporteFinanciadoPuntos(null);
			fmatFtScoringTripartitoInicial.setEdad(null);
			fmatFtScoringTripartitoInicial.setEdadPuntos(null);
			fmatFtScoringTripartitoInicial.setClienteRepetitivo(null);
			fmatFtScoringTripartitoInicial.setClienteRepetitivoPuntos(null);
			siafaManejador.guardar(fmatFtScoringTripartitoInicial);
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("consultarIdContabilidad, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	public ActionForward acualizarTripartitoFecha(ActionMapping mapping, ActionForm form, 
			HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": acualizarTripartitoFecha ..");
			
			FmatFtScoringTripartito fmatFtScoringTripartitoInicial = (FmatFtScoringTripartito) siafaManejador.findUniqueByProperties(FmatFtScoringTripartito.class
					, "prospectoOperaciones.idProsOper = ?  ", forma.getIdConsultas());
			fmatFtScoringTripartitoInicial.setFecha(Parser.mkDate(forma.getFechaEntradaIndividual()));
			siafaManejador.guardar(fmatFtScoringTripartitoInicial);
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("consultarIdContabilidad, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	public ActionForward acualizarServiciosRemotosPass(ActionMapping mapping, ActionForm form, 
			HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": acualizarServiciosRemotosPass ..");
			Servicio servicio = (Servicio) siafaManejador.findUniqueByProperties(Servicio.class, "idServicio = ? and tipoServicio.idTipoServicio = ? and proveedorServicio.idProveedor = ? and ambiente.idAmbiente = ? ", forma.getIdServicio(),forma.getTipoServicio(),forma.getIdProveedor(),forma.getIdAmbiente());
			servicio.setPassword(forma.getPasswordRemoto());
			siafaManejador.guardar(servicio);
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("acualizarServiciosRemotosPass, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	public ActionForward acualizarServiciosRemotosTimeOut(ActionMapping mapping, ActionForm form, 
			HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": acualizarServiciosRemotosTimeOut ..");
			Servicio servicio = (Servicio) siafaManejador.findUniqueByProperties(Servicio.class, "idServicio = ? and tipoServicio.idTipoServicio = ? and proveedorServicio.idProveedor = ? and ambiente.idAmbiente = ? ", forma.getIdServicio(),forma.getTipoServicio(),forma.getIdProveedor(),forma.getIdAmbiente());
			servicio.setTimeoutConexion(forma.getTimeout());
			siafaManejador.guardar(servicio);
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("acualizarServiciosRemotosTimeOut, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	public ActionForward guardarGuia(ActionMapping mapping, ActionForm form, 
			HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": guardarGuia ..");
			
			CatGuias catGuias = new CatGuias();
			catGuias.setCampo(forma.getCampoGuia());
			catGuias.setCatCuentasContables(new CatCuentasContables());
			catGuias.getCatCuentasContables().setIdCuenta(forma.getIdCuentaGuia());
			catGuias.setCatTransacciones(new CatTransacciones());
			catGuias.getCatTransacciones().setIdTransaccion(forma.getIdTransaccionGuia());
			catGuias.setCondicion(forma.getCondicionGuia());
			
			if(forma.getIdSubIdntificadorGuia() != null) {
				catGuias.setFmatfTCatSubidentificador(new FmatfTCatSubidentificador());
				catGuias.getFmatfTCatSubidentificador().setIdSub(forma.getIdSubIdntificadorGuia());				
			}
			
			catGuias.setIdGuia(forma.getIdGuia());
			catGuias.setNaturaleza(forma.getNaturalezaGuia());
			catGuias.setTabla(forma.getTablaGuia());
			siafaManejador.guardar(catGuias);
			
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("guardarGuia, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	public ActionForward eliminarGuia(ActionMapping mapping, ActionForm form, 
			HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": eliminarGuia ..");
			
			CatGuias catGuias = (CatGuias) siafaManejador.findUniqueByProperties(CatGuias.class, "idGuia = ?  ", forma.getIdGuia());
			if(catGuias != null) {
				siafaManejador.eliminar(catGuias);
			}
			
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("eliminarGuia, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
	public ActionForward eliminarVariantesExtra(ActionMapping mapping, ActionForm form, 
			HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": eliminarVariantesExtra ..");
			
			VwProsVehiculoCotizacion vwProsVehiculoCotizacion = 
					(VwProsVehiculoCotizacion) getSiafaManejador().findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", new Long(forma.getIdConsultas()));
			
			VariantesExtra variantesExtra = 
					(VariantesExtra) getSiafaManejador().findUniqueByProperties(VariantesExtra.class, "id.cotizaciones.idCotizacion = ? and id.numeroPago = ?", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion(),Parser.mkLong(forma.getConjuntoIdOperAplicados()));
			if(variantesExtra!= null) {
				siafaManejador.eliminar(variantesExtra);
			}
			
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("eliminarGuia, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
	public ActionForward guardarPanelSolar(ActionMapping mapping, ActionForm form, 
			HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": guardarPanelSolar ..");
			if(forma.getArchivoPanelSolar()!=null){
				consultaDetalleOperacionManejador.guardarPanelSolarConfiguracionGeneral(forma.getArchivoPanelSolar().getFileName(), 
						forma.getArchivoPanelSolar().getInputStream(), obtenerUsuario(request.getSession()).getIdUsuario(),true);
				request.setAttribute("panelSolarList", archivosManejador.consultarCargaArchivos(Archivos.MASIVO_PANEL_SOLAR_INICIAL));
			}
			
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("eliminarGuia, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	public ActionForward guardarPanelSolarMorales(ActionMapping mapping, ActionForm form, 
			HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": guardarPanelSolar ..");
			if(forma.getArchivoPanelSolar()!=null){
				consultaDetalleOperacionManejador.guardarPanelSolarMoralesConfiguracionGeneral(forma.getArchivoPanelSolar().getFileName(), 
						forma.getArchivoPanelSolar().getInputStream(), obtenerUsuario(request.getSession()).getIdUsuario(),true);
				request.setAttribute("panelSolarList", archivosManejador.consultarCargaArchivos(Archivos.MASIVO_PANEL_SOLAR_MORAL_INICIAL));
			}
			
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("eliminarGuia, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	private void guardarPPA(Long idOper, String numeroContrato) throws FinanMadridException {
		try {
			
			Double ppa = (Double) siafaManejador.findUniqueByProperty(UniqueOperation.sum("amortizacion + extra + interes + iva"), "id.operaciones.idOper", idOper, Amortizaciones.class);
			
			FmatfTPpa fmatfTPpa = new FmatfTPpa(idOper, new Operaciones(idOper), numeroContrato, ppa);			
			siafaManejador.guardar(fmatfTPpa);
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "al guardar PPA");
		}
		
	}
	
	
	@SuppressWarnings("unchecked")
	public ActionForward consultarPaneles(ActionMapping mapping, ActionForm form, 
			HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": consultarPaneles ..");
			
			List<FmatFtPanelControl> fmatFtPanelControlList = (List<FmatFtPanelControl>) siafaManejador.findByProperties(FmatFtPanelControl.class, "idPanelControl > ? ",SiafaConstantes.CERO_LONG);
			
			response.setHeader("Content-Disposition", "attachment; filename=" + "paneles.csv");
			response.setContentType("text/plain");//application/CSV
			PrintWriter out = response.getWriter();
			out.println("AseguradoraAutoOrigen,AseguradoraVidaOrigen,IdPanelControl,ImporteFinanciarOrigen,LdVinculado,PlazoOriginal,IdProsOper,SeguroAutoOrigen,SeguroVidaOrigen,Contrato,Fecha,FechaFirma");				
			for (FmatFtPanelControl conta : fmatFtPanelControlList) {
					out.println(mkRegisterPanel(conta));
			}
			out.close();
			
			
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("consultarPaneles, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	public ActionForward consultarLdAuto(ActionMapping mapping, ActionForm form, 
			HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": consultarLdAuto ..");
			
			@SuppressWarnings("unchecked")
			List<FmatFtLdAutoControl> fmatFtLdAutoControlList = (List<FmatFtLdAutoControl>) siafaManejador.findByProperties(FmatFtLdAutoControl.class, "idLdControl > ? ",SiafaConstantes.CERO_LONG);
			
			response.setHeader("Content-Disposition", "attachment; filename=" + "ld_autos.csv");
			response.setContentType("text/plain");//application/CSV
			PrintWriter out = response.getWriter();
			out.println("AseguradoraAutoOrigen,AseguradoraVidaOrigen,producto,idLdControl,ImporteFinanciarOrigen,LdVinculado,PlazoOriginal,IdProsOper,SeguroAutoOrigen,SeguroVidaOrigen,Contrato,Fecha,FechaFirma");				
			for (FmatFtLdAutoControl conta : fmatFtLdAutoControlList) {
					out.println(mkRegisterAuto(conta));
			}
			out.close();
			
			
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("consultarLdAuto, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	public String mkRegisterAuto(FmatFtLdAutoControl conta) throws FinanMadridException {
		System.out.println("exportar...");
		try {
					
			StringBuilder contableTxt = new StringBuilder();
			
			if(conta.getAseguradoraAutoOrigen()!=null){
				String aseg = conta.getAseguradoraAutoOrigen();
				contableTxt.append(aseg != null ? aseg.replace(",", "") : "");
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getAseguradoraVidaOrigen()!=null){
				contableTxt.append(conta.getAseguradoraVidaOrigen());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getProducto()!=null){
				contableTxt.append(conta.getProducto());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getIdLdControl()!=null){
				contableTxt.append(conta.getIdLdControl());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getImporteFinanciarOrigen()!=null){
				contableTxt.append(conta.getImporteFinanciarOrigen());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getLdVinculado()!=null){
				contableTxt.append(conta.getLdVinculado());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getPlazoOriginal()!=null){
				contableTxt.append(conta.getPlazoOriginal());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getProspectoOperaciones()!=null){
				contableTxt.append(conta.getProspectoOperaciones().getIdProsOper());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getSeguroAutoOrigen()!=null){
				contableTxt.append(conta.getSeguroAutoOrigen());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getSeguroVidaOrigen()!=null){
				contableTxt.append(conta.getSeguroVidaOrigen());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			Operaciones operaciones = (Operaciones)
					siafaManejador.findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ? ", conta.getProspectoOperaciones().getIdProsOper());
			
			if(operaciones !=null){
				contableTxt.append(operaciones.getNumeroContrato());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getFecha()!=null){
				contableTxt.append(Parser.shDate(conta.getFecha()));
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getFechaFirma()!=null){
				contableTxt.append(Parser.shDate(conta.getFechaFirma()));
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			return contableTxt.toString();
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar mkRegisterAuto");
		}
	}
	
	public String mkRegisterPanel(FmatFtPanelControl conta) throws FinanMadridException {
		System.out.println("exportar...");
		try {
					
			StringBuilder contableTxt = new StringBuilder();
			
			if(conta.getAseguradoraAutoOrigen()!=null){
				String aseg = conta.getAseguradoraAutoOrigen();
				contableTxt.append(aseg != null ? aseg.replace(",", "") : "");
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getAseguradoraVidaOrigen()!=null){
				contableTxt.append(conta.getAseguradoraVidaOrigen());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getIdPanelControl()!=null){
				contableTxt.append(conta.getIdPanelControl());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getImporteFinanciarOrigen()!=null){
				contableTxt.append(conta.getImporteFinanciarOrigen());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getLdVinculado()!=null){
				contableTxt.append(conta.getLdVinculado());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getPlazoOriginal()!=null){
				contableTxt.append(conta.getPlazoOriginal());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getProspectoOperaciones()!=null){
				contableTxt.append(conta.getProspectoOperaciones().getIdProsOper());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getSeguroAutoOrigen()!=null){
				contableTxt.append(conta.getSeguroAutoOrigen());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getSeguroVidaOrigen()!=null){
				contableTxt.append(conta.getSeguroVidaOrigen());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			Operaciones operaciones = (Operaciones)
					siafaManejador.findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ? ", conta.getProspectoOperaciones().getIdProsOper());
			
			if(operaciones !=null){
				contableTxt.append(operaciones.getNumeroContrato());
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getFecha()!=null){
				contableTxt.append(Parser.shDate(conta.getFecha()));
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			if(conta.getFechaFirma()!=null){
				contableTxt.append(Parser.shDate(conta.getFechaFirma()));
			}else{
				contableTxt.append("");
			}
			contableTxt.append(",");
			
			return contableTxt.toString();
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al generar mkRegisterPanel");
		}
	}
	
	private void generarContrato(Long idProsOper, Long idUsuario,String fechaFirma ) {
		
//		OperaBean operaBean = new OperaBean OperaBean();
		finanmadrid.beans.activacion.OperacionBean operacionBean= new finanmadrid.beans.activacion.OperacionBean();
		operacionBean.setOperDB(new Operaciones());
		
//		operacionBean.getOperDB().setFmatfTCatAseguradoras(new FmatfTCatAseguradoras(Aseguradoras.OTROS.getId()));
		
		try {
				
			ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) siafaManejador.findById(idProsOper,ProspectoOperaciones.class);
			VwProsVehiculoCotizacion vwProsVehiculoCotizacion = (VwProsVehiculoCotizacion)
					siafaManejador.findUniqueByProperties(VwProsVehiculoCotizacion.class, "prospectoOperaciones.idProsOper = ? ", idProsOper);
			
			operacionBean.setProsOper(prospectoOperaciones);
			operacionBean.getOperDB().setProspectoOperaciones(prospectoOperaciones);
			operacionBean.setSol(new SolicitudOperacionBean());
			operacionBean.getSol().setIdProsOper(idProsOper);
			
			operacionBean.getProsOper().setFmatfTCatTipoPoliza(new FmatfTCatTipoPoliza(1L));
			operacionBean.getProsOper().setCatStatusOperacion(new CatStatusOperacion(11L));
			
			operacionBean.getProsOper().setUrlEmisionPolizaAuto("NO_POLIZA");
			operacionBean.getProsOper().setUrlEmisionPolizaVida("NO_POLIZA");
			
			FmatfTRefPolizas fmatfTRefPolizas = new FmatfTRefPolizas();
			fmatfTRefPolizas.setId(new FmatfTRefPolizasId());
			fmatfTRefPolizas.getId().setCatAccesoriosFinanciados(new CatAccesoriosFinanciados(2L));
			fmatfTRefPolizas.getId().setCotizaciones(new Cotizaciones(vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion()));
			fmatfTRefPolizas.setRefPoliza("NO_POLIZA");
			
			List<FmatfTRefPolizas> listaPoliza = new ArrayList<FmatfTRefPolizas>();
			listaPoliza.add(fmatfTRefPolizas);
			operacionBean.getSol().getOperBean().setRefsProveedor(listaPoliza);
			
			
			
			operacionBean.getOperDB().setFmatfTCatPropietario(new FmatfTCatPropietario(1L));
			OperacionesManejador.mkContra(operacionBean.getOperDB());
			if(!Parser.isCad(operacionBean.getOperDB().getNumeroContrato()))
				return;
			OperacionesManejador.mkRefer(operacionBean.getOperDB());
			
	//		 obtenerDatosGeneralesCotizacion(Parser.mkLong(solicitudes[i]));
	
			Long tipoCartera = obtenerTipoCartera(idProsOper);
			operacionBean.getOperDB().setFmatfTCatTiposCartera(new FmatfTCatTiposCartera(tipoCartera));
			operacionBean.getOperDB().setFmatfTCatControlExpediente(new FmatfTCatControlExpediente(SiafaConstantes.UNO_LONG+1));
			
			//setearPolizaYaseguradora(new Long(bean.getIdProsOper()), bean);
			operacionBean.getSol().getOperBean().getProsOper().getProsOper().setFmatfTCatTipoPoliza(new FmatfTCatTipoPoliza(prospectoOperaciones.getFmatfTCatTipoPoliza().getIdTipoPoliza()));
			
			operacionBean.getOperDB().setFechaVencimientoPoliza(Parser.obtenerFechaSumandoMes(Parser.mkDate(fechaFirma),12L));
			
			operacionBean.getOperDB().setFmatfTCatAseguradoras(new FmatfTCatAseguradoras(Aseguradoras.OTROS.getId()));
		
		
			operacionBean.getSol().getOperBean().getProsOper().getProsOper().getFmatfTCatTipoPoliza().setIdTipoPoliza(prospectoOperaciones.getFmatfTCatTipoPoliza().getIdTipoPoliza());
			operacionBean.getOperDB().setPoliza("NO_POLIZA");
			
			SqlDatosCotizacion datosCotizacion = consultaDetalleOperacionManejador.obtenerDatosGeneralesCotizacion(idProsOper);
			operacionBean.getOperDB().setFechaFirma(Parser.mkDate(fechaFirma));
			//VERIFICAR SI SE DEBE SETEAR
			//			operacionBean.getOperDB().setFechaVencimientoPoliza(Parser.mkDate(bean.getFechaVigenciaPoliza()));
			operacionBean.getOperDB().setMensualidad(datosCotizacion.getMensualidadInicial());//restarle los montos de comision
			operacionBean.getOperDB().setComisionCedida(datosCotizacion.getComisionCedida());//tendria que ser cero
			
			guardarDatos(operacionBean ,operacionBean.getOperDB().getProspectoOperaciones(),
					OperaStsParams.IMPRESO, idUsuario);
			siafaManejador.guardar(operacionBean.getOperDB().getProspectoOperaciones());
			
		} catch (FinanMadridException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		operacionBean.getOperDB().setFmatfTCatTiposCartera(null);
	}
	
	private void guardarDatos(OperacionBean oper ,ProspectoOperaciones prosOper,
			Long st, Long idUsuario) {
		
		if(prosOper != null && st != null)
		{
			CatStatusOperacionDAO stOperDAO = new CatStatusOperacionDAO();
			prosOper.setCatStatusOperacion(stOperDAO.findById(st));
		}
		if(oper == null)
			return;
		
		//guarda Operaciones
		siafaManejador.guardar(oper.getOperDB());
		
		//guarda ref polizas
		for(FmatfTRefPolizas ref : oper.getSol().getOperBean().getRefsProveedor())
		{
			siafaManejador.guardar(ref);
		}
		if(prosOper != null && st!=null && oper.isMoral()) { //morales cambian status sin seguro de vida
			CatUsuarios usuario = (CatUsuarios) siafaManejador.findById(idUsuario, CatUsuarios.class);
			if(usuario!=null ) {
				FmatfTBitacoraTxns fmatfTBitacoraTxns= new FmatfTBitacoraTxns();
				fmatfTBitacoraTxns.setFechaTxn(new Date());
				fmatfTBitacoraTxns.setDescripcion("prosOper-"+prosOper.getIdProsOper());
				fmatfTBitacoraTxns.setComportamientoInicial(prosOper.getCatStatusOperacion().getDescripcion());
				fmatfTBitacoraTxns.setComportamientoFinal(prosOper.getCatStatusOperacion().getDescripcion());
				/*CatUsuarios catUsuario= new CatUsuarios();
				catUsuario.setIdUsuario();*/
				if(usuario == null)
					return;
				fmatfTBitacoraTxns.setCatUsuarios(usuario);
				FmatfTTipoTxn fmatfTTipoTxn= new FmatfTTipoTxn();
				fmatfTTipoTxn.setIdTipoTxn(1l);
				fmatfTBitacoraTxns.setFmatfTTipoTxn(fmatfTTipoTxn);
				siafaManejador.guardar(fmatfTBitacoraTxns);
//				fmatfTBitacoraTxnsExtDAO.save(fmatfTBitacoraTxns);				
			}

		}
		
//		List<FmatfTRefPolizas> listaPoliza = new ArrayList<FmatfTRefPolizas>();
//		listaPoliza.add(fmatfTRefPolizas);
//		bean.getOper().getSol().getOperBean().setRefsProveedor(listaPoliza);
	
	
	}
	
	public Long obtenerTipoCartera(Long idProsOper) {
		VwClientesProspecto cliente = (VwClientesProspecto) siafaManejador.findById(idProsOper, VwClientesProspecto.class);
		Long tipoCartera = TipoCartera.COMERCIAL.getId();
		if(TipoPersona.FISICA.getId().equals(cliente.getTp())) {
			Fisicas fisica = (Fisicas) siafaManejador.findById(cliente.getIdPersona(),Fisicas.class);
			
			if(fisica != null){
				if(fisica.getActividad()==null){
					tipoCartera = TipoCartera.CONSUMO.getId();
				}else{
					if (TipoPersonaFisica.PF.getId().equals(fisica.getActividad())){
						tipoCartera = TipoCartera.CONSUMO.getId();
					}
				}
			}
		}
		return tipoCartera;
	} 
	
	public ActionForward guardarCredPersonales(ActionMapping mapping, ActionForm form, 
			HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": guardarCredPersonales ..");
			if(forma.getArchivoPanelSolar()!=null){
				consultaDetalleOperacionManejador.guardarCredPersonalesConfiguracionGeneral(forma.getArchivoPanelSolar().getFileName(), 
						forma.getArchivoPanelSolar().getInputStream(), obtenerUsuario(request.getSession()).getIdUsuario(),true);
				request.setAttribute("panelSolarList", archivosManejador.consultarCargaArchivos(Archivos.MASIVO_CPERS_LD_FISICAS));
			}
			
			
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("guardarPanelAutoFisicas, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	public ActionForward guardarAutoFisicas(ActionMapping mapping, ActionForm form, 
			HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": guardarAutoFisicas ..");
			if(forma.getArchivoPanelSolar()!=null){
				consultaDetalleOperacionManejador.guardarAutoFisicasConfiguracionGeneral(forma.getArchivoPanelSolar().getFileName(), 
						forma.getArchivoPanelSolar().getInputStream(), obtenerUsuario(request.getSession()).getIdUsuario(),true);
				request.setAttribute("panelSolarList", archivosManejador.consultarCargaArchivos(Archivos.MASIVO_AUTO_LD_FISICAS));
			}
			
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("guardarPanelAutoFisicas, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	public ActionForward guardarAutoMorales(ActionMapping mapping, ActionForm form, 
			HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": guardarAutoMorales ..");
			if(forma.getArchivoPanelSolar()!=null){
				consultaDetalleOperacionManejador.guardarAutoMoralesConfiguracionGeneral(forma.getArchivoPanelSolar().getFileName(), 
						forma.getArchivoPanelSolar().getInputStream(), obtenerUsuario(request.getSession()).getIdUsuario(),true);
				request.setAttribute("panelSolarList", archivosManejador.consultarCargaArchivos(Archivos.MASIVO_AUTO_LD_MORALES));
			}
			
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("guardarPanelAutoMorales, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	public ActionForward guardarCovidMigracion(ActionMapping mapping, ActionForm form, 
			HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": guardarCovidMigracion ..");
			
			tarifaManejador.guardarComisionInteresMigracion
			(forma.getIdProsOperCovid()
					, forma.getComisionInteresTotalCovid()
					, forma.getComisionIvaTotalCovid()
					, forma.getPlazoTablaCovid()
					, Parser.mkDate(forma.getFechaInicioCovidDos())
					, forma.getNumeroReciboArranqueCovid() ); 

			forma.setForward("exito");
		} catch (Exception e) {
			log.error("guardarCovidMigracion, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
	public ActionForward guardarEliminacionBitacora(ActionMapping mapping, ActionForm form, 
			HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": guardarEliminarBitacora ..");
			FmatfTBitAmortizaModifica fmatfTBitAmortizaModifica = 
					(FmatfTBitAmortizaModifica) getSiafaManejador().findUniqueByProperties
					(FmatfTBitAmortizaModifica.class, "idBitacora = ? ", forma.getIdBitac().intValue());
			siafaManejador.eliminar(fmatfTBitAmortizaModifica);
			forma.setForward("exito");
		} catch (Exception e) {
			log.error("guardarEliminarBitacora, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
	@SuppressWarnings("unchecked")
	public ActionForward consultarBitacora(ActionMapping mapping, ActionForm form, 
			HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		ReportePldForm forma=(ReportePldForm)form;
		try {
			log.info(obtenerUsuario(request.getSession()).getUsuario() +": consultarBitacora ..");
			
			List<FmatfTBitAmortizaModifica> fmatfTBitAmortizaModificaList = (List<FmatfTBitAmortizaModifica>) siafaManejador.findByProperties
					(FmatfTBitAmortizaModifica.class, "amortizaciones.id.operaciones.idOper = ? ",forma.getIdOperBitac());

			if(!fmatfTBitAmortizaModificaList.isEmpty()) {
				forma.setListaBitac(fmatfTBitAmortizaModificaList);
			}

			forma.setForward("exito");
		} catch (Exception e) {
			log.error("consultarBitacora, " + e.getMessage());			
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}finally {
		} 
		return mapping.findForward(forma.getForward());
	}
	
	
	public void setNvoScoringManejador(NvoScoringService nvoScoringManejador) {
		this.nvoScoringManejador = nvoScoringManejador;
	}

	public void setPldManejador(PldService pldManejador) {
		this.pldManejador = pldManejador;
	}

	public void setCatManejador(Cat2015Service catManejador) {
		this.catManejador = catManejador;
	}


	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}


	public void setReversoDetalleCobrosManejador(
			ReversoDetalleCobrosService reversoDetalleCobrosManejador) {
		this.reversoDetalleCobrosManejador = reversoDetalleCobrosManejador;
	}

	public void setContabilidadManejador(ContabilidadService contabilidadManejador) {
		this.contabilidadManejador = contabilidadManejador;
	}
	
	public void setAmortizacionDetalleManejador(
			AmortizacionDetalleService amortizacionDetalleManejador) {
		this.amortizacionDetalleManejador = amortizacionDetalleManejador;
	}

	public void setConsultaDetalleOperacionManejador(
			ConsultaDetalleOperacionService consultaDetalleOperacionManejador) {
		this.consultaDetalleOperacionManejador = consultaDetalleOperacionManejador;
	}


	public void setAccesoriosFinanManejador(
			AccesoriosFinanService accesoriosFinanManejador) {
		this.accesoriosFinanManejador = accesoriosFinanManejador;
	}
	
	public void setArchivosManejador(ArchivosService archivosManejador) {
		this.archivosManejador = archivosManejador;
	}


	public void setCat2015Manejador(Cat2015Service cat2015Manejador) {
		this.cat2015Manejador = cat2015Manejador;
	}
	
	public void setActivacionesManejador(ActivacionesService activacionesManejador) {
		this.activacionesManejador = activacionesManejador;
	}


	public void setTarifaManejador(TarifaService tarifaManejador) {
		this.tarifaManejador = tarifaManejador;
	}
	
	
}
