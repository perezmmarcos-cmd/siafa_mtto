package finanmadrid.actions.procesos.factura;

import hildebrando.framework.cron.EmisionFactura;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.fmm.logger.RegistroTiempos;

import finanmadrid.actions.SiafaAction;
import finanmadrid.comun.dominio.catalogos.CatalogosJSON;
import finanmadrid.dominio.procesos.cobros.Parametros;
import finanmadrid.dominio.procesos.factura.FacturaService;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.procesos.factura.DetFactura;
import finanmadrid.forms.procesos.factura.FacturaForm;
import finanmadrid.forms.procesos.factura.ReporteEnvioFacturas;
import finanmadrid.persistencia.pojo.CatClaseFactura;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.CatTipoFactura;
import finanmadrid.persistencia.pojo.Factura;
import finanmadrid.persistencia.pojo.FmatfTRptDetFactura;
import finanmadrid.xls.procesos.facturas.InformeDetalleXLS;
import finanmadrid.xls.procesos.facturas.InformeEnviosXLS;

@SuppressWarnings("unchecked")
public class FacturaAction extends SiafaAction {
	private FacturaService facturaManejador;
	private EmisionFactura emisionFactura;

	public EmisionFactura getEmisionFactura() {
		return emisionFactura;
	}

	public void setEmisionFactura(EmisionFactura emisionFactura) {
		this.emisionFactura = emisionFactura;
	}

	public FacturaService getFacturaManejador() {
		return facturaManejador;
	}

	public void setFacturaManejador(FacturaService facturaManejador) {
		this.facturaManejador = facturaManejador;
	}

	/**
	 * 
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws IOException
	 */
	public ActionForward init(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException {

		ActionErrors errors = new ActionErrors();
		try {
			getCatalogos(request);
		} catch (Exception e) {
			e.printStackTrace();
			errors = SiafaHandlerException.handler(e);
			saveErrors(request, errors);

		}
		return mapping.findForward("exito");
	}

	/**
	 * 
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 */
	public void fillGrid(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		try {
			// FacturaForm facForm = (FacturaForm) form;
			RegistroTiempos tiempo = new RegistroTiempos("PROCESOS_FACTURA","CONSULTAR");
			tiempo.start();
			final int start = (request.getParameter("start") == null) ? 0 : Integer.parseInt(request.getParameter("start"));
			Factura factura = initFactura(form, new Long(start));
			List<DetFactura> detalleFactura = new ArrayList<DetFactura>();
			detalleFactura = (List<DetFactura>) facturaManejador.findCorreo(factura);
			Long cont = new Long(0);
			if (start == 0) {
				cont = facturaManejador.getCountCorreo(factura);
				request.getSession().setAttribute("count", cont);

			} else {
				cont = (Long) request.getSession().getAttribute("count");
			}
			CatalogosJSON ct = new CatalogosJSON();
			Integer size = cont.intValue() == -1 ? detalleFactura.size() : cont.intValue();
			ct.convert(response, detalleFactura, size);
			tiempo.detener();
			tiempo.imprimir();
		} catch (Exception e) {
			e.printStackTrace();

		}
	}

	/**
	 * 
	 * @param form
	 * @param start
	 * @return
	 */
	private Factura initFactura(ActionForm form, Long start) {
		FacturaForm facForm = (FacturaForm) form;
		facForm.setStart(start);
		Factura factura = new Factura();
		try {

			factura.setSearch(facForm.getSearch());
			factura.setFechaIni(facForm.getFechaIni());
			factura.setFechaFin(facForm.getFechaFin());
			factura.setFechaIniCobros(facForm.getFechaIniCobros());
			factura.setFechaFinCobros(facForm.getFechaFinCobros());
			factura.setEnvioFactura(facForm.getEnvioFactura());
			factura.setCatTipoFactura(new CatTipoFactura(facForm.getTipo() == null ? 0 : facForm.getTipo()));
			factura.setStart(start);
		} catch (Exception e) {

			e.printStackTrace();
		}
		return factura;
	}

	// ------------------------------------
	/**
	 * 
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 */
	public void fillGridNota(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		FacturaForm facForm = (FacturaForm) form;
		Factura factura = new Factura();
		CatClaseFactura clase = new CatClaseFactura();
		CatTipoFactura tipo = new CatTipoFactura();
		clase.setIdClaseFactura(new Long(1));
		tipo.setIdTipoFactura(new Long(facForm.getTipo()));
		factura.setCatTipoFactura(tipo);
		factura.setCatClaseFactura(clase);
		factura.setSearch(facForm.getSearch());
		List lisContra = facturaManejador.findByContract(factura);
		CatalogosJSON ct = new CatalogosJSON();
		ct.convert(response, lisContra, lisContra.size());
	}

	/**
	 * 
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws IOException
	 */
	public ActionForward evioCorreo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException {
		ActionErrors errors = new ActionErrors();
		FacturaForm facForm = (FacturaForm) form;
		try {
			// CatalogosJSON ct = new CatalogosJSON();
			RegistroTiempos tiempo = new RegistroTiempos("PROCESOS_FACTURA_ENVIO_EMAIL","CONSULTAR");
			tiempo.start();
			List<DetFactura> detalleFactura = (List<DetFactura>) CatalogosJSON.convertToList(facForm.getSelected(), DetFactura.class);
			envioCorreo(detalleFactura, request, response);
			tiempo.detener();
			tiempo.imprimir();
		} catch (Exception e) {
			errors = SiafaHandlerException.handler(e);
			saveErrors(request, errors);
		}
		return init(mapping, form, request, response);
	}

	/**
	 * 
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws IOException
	 */
	public ActionForward enviarCorreosFaltantes(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException {
		
		List<DetFactura> detalleFactura = new ArrayList<DetFactura>();
		Factura factura = initFactura(form, new Long(0));
		factura.setPaginado(false);
		// String error="";
		ActionErrors errors = new ActionErrors();
		factura.setEnvioFactura(new Long(2));
		try {
			RegistroTiempos tiempo = new RegistroTiempos("PROCESOS_FACTURA_ENVIO_EMAIL_FALTANTES","CONSULTAR");
			tiempo.start();
			detalleFactura = (List<DetFactura>) facturaManejador.findCorreo(factura);
			envioCorreo(detalleFactura, request, response);
			tiempo.detener();
			tiempo.imprimir();
		} catch (Exception e) {
			errors = SiafaHandlerException.handler(e);
			saveErrors(request, errors);
		}

		return init(mapping, form, request, response);
	}

	/**
	 * 
	 * @param detalleFactura
	 * @param request
	 * @throws Exception
	 */
	private void envioCorreo(List<DetFactura> detalleFactura, HttpServletRequest request, HttpServletResponse response) throws Exception {
		// int j=0;
		String error = "";
		for (DetFactura dte : detalleFactura) {
			if ("Sí".equals(dte.getPagada()) && (dte.getCorreo() != null && !dte.getCorreo().equals(""))) {
				error += facturaManejador.guardarFactura(dte);
			}
		}
		if (!error.equals("")) {
			// String []
			// errors={"Error al invocar webservice emisión factura la respuesta  es nula"};
			//FileUtil file = new FileUtil();
			//file.SaveFile("C:/Users/Errores.txt", error, true, response);
			/*response.setHeader("Content-Disposition", "attachment; filename=" + "Errores.txt");
			response.setContentType("text/plain");
			PrintWriter out = response.getWriter();
			out.println("No se pudieron enviar las siguientes facturas:" + error);
			out.close();*/
			File fichero = new File(Parametros.PATH_LOG_FACTURACION);
			fichero.mkdir();
			FileWriter writer = new FileWriter(Parametros.PATH_LOG_FACTURACION + "Errores.txt");
			writer.write("No se pudieron enviar las siguientes facturas:" + error);
			writer.close();
			throw new ValidationException("msg.error.arg", "No se pudieron enviar las siguientes facturas:" + error);
		}
		getCatalogos(request);
		// return error;
	}

	/**
	 * 
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 */
	public ActionForward mostrarFactura(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		ActionErrors errors = new ActionErrors();
		FacturaForm facForm = (FacturaForm) form;
		try {
			// CatalogosJSON ct=new CatalogosJSON();
			RegistroTiempos tiempo = new RegistroTiempos("PROCESOS_FACTURA_MOSTRAR","CONSULTAR");
			tiempo.start();
			List<DetFactura> detalleFactura = (List<DetFactura>) CatalogosJSON.convertToList(facForm.getSelected(), DetFactura.class);
			for (DetFactura dte : detalleFactura) {
				byte[] pdf = facturaManejador.mostrarFactura(dte);
				subirResponsePDF("Factura-" + dte.getContrato() + "-", pdf, response);
			}
			getCatalogos(request);
			tiempo.detener();
			tiempo.imprimir();
		} catch (Exception e) {
			registraError(request, errors, e.getMessage());
		}
		return null;
	}

	/**
	 * 
	 * @param request
	 * @param fac
	 */
	private void getCatalogos(HttpServletRequest request) {
		try {
			request.setAttribute("tiposClase", (Object) facturaManejador.findAll(CatClaseFactura.class));// fgetCatClaseFac());
			request.setAttribute("tiposFactura", (Object) facturaManejador.findAll(CatTipoFactura.class));// fac.getCatTipoFac());
			request.setAttribute("periodosContables", (Object) facturaManejador.findByWhere("idPeriodo >= 29 order by periodo", CatPeriodosContables.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * 
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 */
	public ActionForward generarInformeDetalle(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		ActionErrors errors = new ActionErrors();
		Long usuario = null;
		FacturaForm facForm = (FacturaForm) form;
		RegistroTiempos tiempo = new RegistroTiempos("PROCESOS_FACTURA_INFORME_DETALLE","CONSULTAR");
		tiempo.start();
		try {
			usuario = obtenerUsuario(request.getSession()).getIdUsuario();
			facturaManejador.ejecutarSpInformeFacturacion(facForm.getIdPeriodoFacturacion(), facForm.getTipoFacturacion(), usuario);
		} catch (Exception e) {
			registraError(request, errors, e.getMessage());
		}
		if (usuario != null) {
			List<FmatfTRptDetFactura> detalles = (List<FmatfTRptDetFactura>) facturaManejador.findByWhere("id.idUsuario = " + usuario + " order by idFactura, folioFactura,numeroRecibo", FmatfTRptDetFactura.class);
			InformeDetalleXLS informe = new InformeDetalleXLS();
			informe.setSubirRespons(true);
			informe.setContCol(20);
			informe.setTipoFactura(facForm.getSearch());
			informe.setDetalles(detalles);
			try {
				informe.generarExcel(request, response, "", "", "DetalleFacturacion");
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		getCatalogos(request);
		tiempo.detener();
		tiempo.imprimir();
		return null;
	}

	/**
	 * 
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 */
	public ActionForward generarInformeEnvio(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		RegistroTiempos tiempo = new RegistroTiempos("PROCESOS_FACTURA_INFORME_ENVIO","CONSULTAR");
		tiempo.start();

		FacturaForm facForm = (FacturaForm) form;
		List<ReporteEnvioFacturas> enviadas = facturaManejador.getDetFacturaDao().getEnviados(facForm.getContratoEnviadas(), facForm.getClienteEnviadas());
		enviadas.size();
		InformeEnviosXLS informe = new InformeEnviosXLS();
		informe.setSubirRespons(true);
		informe.setContCol(20);
		informe.setEnvios(enviadas);
		tiempo.detener();
		tiempo.imprimir();
		try {
			informe.generarExcel(request, response, "", "", "FacturasEnviadas");
		} catch (Exception e) {
			e.printStackTrace();
		}
		getCatalogos(request);
		return null;
	}

	/**
	 * 
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 * @throws IOException
	 */
	public ActionForward executeFactura(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws IOException {
		ActionErrors errors = new ActionErrors();
		try {
			emisionFactura.executeInternal();
			getCatalogos(request);
		} catch (Exception e) {
			errors = SiafaHandlerException.handler(e);
			saveErrors(request, errors);
			e.printStackTrace();
		}
		return init(mapping, form, request, response);
	}

}
