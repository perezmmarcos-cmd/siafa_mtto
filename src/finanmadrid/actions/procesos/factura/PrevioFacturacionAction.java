package finanmadrid.actions.procesos.factura;

import hildebrando.framework.util.pdf.Decode64;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.fmm.sc.ws.WebServiceSClient;

import com.fasterxml.jackson.databind.annotation.JsonAppend.Prop;

import finanmadrid.actions.SiafaAction;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.procesos.factura.BatchEmisionService;
import finanmadrid.dominio.procesos.factura.BatchFacturacionService;
import finanmadrid.dominio.procesos.factura.FacturaService;
import finanmadrid.dominio.serverClients.ws.ServerClientLocator;
import finanmadrid.dominio.serverClients.ws.WSConfiguracion.ProveedorServicio;
import finanmadrid.dominio.serverClients.ws.WSConfiguracion.Servicios;
import finanmadrid.dominio.serverClients.ws.WSConfiguracion.TipoServicio;
import finanmadrid.dominio.serverClients.ws.WSConfiguracion.WSActions;
import finanmadrid.dominio.serverClients.ws.schema.mySuite.RequestTransaction;
import finanmadrid.dominio.serverClients.ws.schema.mySuite.RequestTransactionResponse;
import finanmadrid.dominio.serverClients.ws.schema.mySuite.TransactionTag;
import finanmadrid.dominio.serverClients.ws.schema.mySuite.Transactions;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.SiafaHandlerException;
import finanmadrid.forms.procesos.factura.PrevioFacturacionForm;
import finanmadrid.persistencia.filters.proceso.factura.PrevioFacturacionSqlFilter;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.EstatusPeriodoFactura;
import finanmadrid.persistencia.pojo.Factura;
import finanmadrid.persistencia.pojo.FacturaEmision;
import finanmadrid.persistencia.pojo.FacturaPdf;
import finanmadrid.persistencia.pojo.FmatfTCatPropietario;
import finanmadrid.persistencia.pojo.FmatfTStatusPeriodoFactura;
import finanmadrid.persistencia.pojo.PropietarioPeriodoFactura;
import finanmadrid.persistencia.pojo.SqlPrevioFacturacion;
import finanmadrid.persistencia.storeProcedure.factura.FacturaSPCaller;
import finanmadrid.persistencia.storeProcedure.factura.PrevioFacturaFNMSPCaller;
import finanmadrid.persistencia.storeProcedure.factura.ReportesBuroMensualSPCaller;
import finanmadrid.xls.procesos.facturas.PrevioFacturacionXLS;

/**
 * 
 * @author mchavez
 * @since 21/07/2014
 * @version 2.0
 */
public class PrevioFacturacionAction extends SiafaAction {

	private static final Log log = LogFactory.getLog(PrevioFacturacionAction.class);
	
	private FacturaService facturaManejador;
	private ServerClientLocator serverClientLocator;
	private BatchFacturacionService batchFacturacionManejador;
	private BatchEmisionService batchEmisionManejador;
	
	@SuppressWarnings("unchecked")
	public ActionForward init(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		log.info("Ingresando a Previo de Facturación");
		PrevioFacturacionForm forma = (PrevioFacturacionForm) form;
		try {
			forma.reset();
			int contadorFact = 0;
			int contadorEmis = 0;

			//Periodo Actual
			Long periodo = null;
			periodo = facturaManejador.getMaxID(CatPeriodosContables.class, "idPeriodo") - 1;
			
			//Propietarios dentro de tabla facturas por el periodo activo
			List<PropietarioPeriodoFactura> propietarioEstatusFactura = new ArrayList<PropietarioPeriodoFactura>();
			propietarioEstatusFactura = (List<PropietarioPeriodoFactura>) facturaManejador.propietariosProceso(periodo);
				
			List<FmatfTCatPropietario> propietarios = new ArrayList<FmatfTCatPropietario>();
			propietarios = (List<FmatfTCatPropietario>) facturaManejador.findAll(FmatfTCatPropietario.class, "idPropietario");
			
			List<EstatusPeriodoFactura> estatusPeriodoFactura = new ArrayList<EstatusPeriodoFactura>();
			estatusPeriodoFactura = (List<EstatusPeriodoFactura>) facturaManejador.estatusProceso(periodo);
			forma.setEstatusPeriodo(estatusPeriodoFactura);
			
			
			if(propietarioEstatusFactura.size() != 0){
				forma.setPropietarioPeriodoFactura(propietarioEstatusFactura);
			}/*else if(estatusPeriodoFactura.size() != 0 && estatusPeriodoFactura.get(0).getIdPropietario().equals(1L) && estatusPeriodoFactura.get(0).getIdEstatusFactura().equals(4L)) {
				propietarioEstatusFactura.add(new PropietarioPeriodoFactura(0L, 0L, 12L));
				forma.setPropietarioPeriodoFactura(propietarioEstatusFactura);
			}*/else if(estatusPeriodoFactura.size() != 0){
				propietarioEstatusFactura.add(new PropietarioPeriodoFactura(0L, 0L, 0L));
				forma.setPropietarioPeriodoFactura(propietarioEstatusFactura);
			}else {
				propietarioEstatusFactura.add(new PropietarioPeriodoFactura(0L, 0L, 11L));
				forma.setPropietarioPeriodoFactura(propietarioEstatusFactura);
			}

			//Buscar si el previo de facturación ya se encuentra ejecutado en el periodo correspondiente
			List<EstatusPeriodoFactura> estatusPropProceso = new ArrayList<EstatusPeriodoFactura>();
			estatusPropProceso = facturaManejador.estatusProceso(periodo);
			log.debug("Tamaño de la lista: "+estatusPropProceso.size());
			
			//Buscar cuantos propietarios tienen estatus Beneficiados COVID-19
			List<FmatfTStatusPeriodoFactura> estatusPeriodoFacturaCovid = new ArrayList<FmatfTStatusPeriodoFactura>();
			estatusPeriodoFacturaCovid = (List<FmatfTStatusPeriodoFactura>) facturaManejador.findByProperties(FmatfTStatusPeriodoFactura.class, "id.idPeriodo.idPeriodo = ? and idEstatusFactura.idEstatusFactura = ?", periodo, 10L);
					
			if(estatusPropProceso.size() != 0){
				forma.setEstatusPeriodo(estatusPropProceso);
			}
			
			for (FmatfTCatPropietario propietario : propietarios) {
				for (EstatusPeriodoFactura estatusPeriodoFacturaObj : estatusPropProceso) {
					if(estatusPeriodoFacturaObj.getIdEstatusFactura().equals(SiafaConstantes.PrevioFacturacionOk) && 
					   propietario.getIdPropietario().equals(estatusPeriodoFacturaObj.getIdPropietario())){
						contadorFact++;
					}else if((estatusPeriodoFacturaObj.getIdEstatusFactura().equals(SiafaConstantes.ProcesoFacturacionXml) || estatusPeriodoFacturaObj.getIdEstatusFactura().equals(SiafaConstantes.ProcesoFacturacionOk)) && 
							   propietario.getIdPropietario().equals(estatusPeriodoFacturaObj.getIdPropietario())){
						contadorEmis++;
					}
				}
			}
			
			//Validación Beneficiados COVID-19
			if(propietarios.size() == estatusPeriodoFacturaCovid.size()){
				System.out.println("ADELANTE");
				forma.setEstatusPeriodoFinal(estatusPeriodoFacturaCovid);
			}else{
				System.out.println("NO APAREZCO");
			}
			
			if(propietarioEstatusFactura.size() == contadorFact){
				forma.setBanderaFacturacion(true);
			}else if(propietarioEstatusFactura.size() == contadorEmis){
				forma.setBanderaEmision(true);
			}
			
			forma.setForward("EXITO");
			
		} catch (Exception e) {
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}
		return mapping.findForward(forma.getForward()); 
	}
	
	/**
	 * Determina que Stored Procedure se va a ejecutar para generar el previo de facturación
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 * @return
	 */
	public ActionForward previoFact(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		log.info("Ingresando a Previo Facturacion: Ejecución de Stored Procedure");
		PrevioFacturacionForm forma = (PrevioFacturacionForm) form;
		Long periodo = null;
		try {
			periodo = facturaManejador.getMaxID(CatPeriodosContables.class, "idPeriodo") - 1;
			if(forma.getPropietario() != null){
				System.out.println("Ejecuta SP");
				PrevioFacturaFNMSPCaller previo = new PrevioFacturaFNMSPCaller(forma.getPropietario());
				facturaManejador.ejecutarSP(previo);
				//Regresar a PrevioFacturacionPr pasando la contingencia 08/05/2020
				facturaManejador.actualizarProcesoFacturacion(periodo, Long.valueOf(forma.getPropietario()), SiafaConstantes.PrevioFacturacionPr);
				//facturaManejador.actualizarProcesoFacturacion(periodo, Long.valueOf(forma.getPropietario()), SiafaConstantes.PrevioFacturacionBen);
				
				forma.setForward("SP");
			}

		} catch (Exception e) {
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}
		return mapping.findForward(forma.getForward()); 
	}

	@SuppressWarnings("unchecked")
	public ActionForward generaExcel(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		log.info("Ingresando a Previo Facturacion: Generar Excel");
		PrevioFacturacionForm forma = (PrevioFacturacionForm) form;

		try {
		
			Long periodo = null;
			Long propietario = null;

			if(forma.getPropietario() != null){
				propietario = Long.valueOf(forma.getPropietario());
			}
			
			periodo = facturaManejador.getMaxID(CatPeriodosContables.class, "idPeriodo") - 1;
			//propietario = Long.valueOf(forma.getPropietario());
			
			PrevioFacturacionSqlFilter filter = new PrevioFacturacionSqlFilter(propietario, periodo);
			List<SqlPrevioFacturacion> list = (List<SqlPrevioFacturacion>) getFilterService().findBySqlFilter(filter);
			
			log.info("Registros encontrados: "+  new Integer(list.size()).toString());
		
			PrevioFacturacionXLS xls = new PrevioFacturacionXLS(list);
			xls.generarExcel(request, response, "", "", "PREVIO_FACTURACION_"+ forma.getPropietario() +"_PERIODO_"+periodo);
			
			forma.setForward(null);
		} catch (Exception e) {
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}
		return mapping.findForward(forma.getForward()); 
	}
	
	public ActionForward borraPrevio(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		log.info("Ingresando a Previo Facturacion: Borrar Previo");
		PrevioFacturacionForm forma = (PrevioFacturacionForm) form;

		try {
		
			Long periodo = null;
			Long propietario = null;

			if(forma.getPropietario() != null){
				propietario = Long.valueOf(forma.getPropietario());
			}
			
			periodo = facturaManejador.getMaxID(CatPeriodosContables.class, "idPeriodo") - 1;
			
			facturaManejador.borrarPrevioDetalle(periodo, propietario);
			facturaManejador.borrarPrevioFactura(periodo, propietario);
			
			facturaManejador.regresarProcesoFacturacion(periodo, propietario, SiafaConstantes.PrevioFacturacionEx);
			
			forma.setForward("BORRAR");
		} catch (Exception e) {
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}
		return mapping.findForward(forma.getForward()); 
	}
	
	public ActionForward okPrevio(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		log.info("Ingresando a Previo Facturacion: OK Previo");
		PrevioFacturacionForm forma = (PrevioFacturacionForm) form;

		try {
		
			Long periodo = null;
			Long propietario = null;

			if(forma.getPropietario() != null){
				propietario = Long.valueOf(forma.getPropietario());
			}
			
			periodo = facturaManejador.getMaxID(CatPeriodosContables.class, "idPeriodo") - 1;
			
			System.out.println("Periodo: "+periodo);
			System.out.println("Propietario: "+propietario);
			
			//Método para actualizar estatus de maquina de estados
			facturaManejador.actualizarProcesoFacturacion(periodo, propietario, SiafaConstantes.PrevioFacturacionEx);
			
			forma.setForward("OK");
		} catch (Exception e) {
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}
		return mapping.findForward(forma.getForward()); 
	}	
	
	public ActionForward catFactura(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		log.info("Ingresando a Proceso Facturacion: CAT Factura");
		PrevioFacturacionForm forma = (PrevioFacturacionForm) form;

		try {
		
			Long periodo = null;
			Long propietario = null;

			if(forma.getPropietario() != null){
				propietario = Long.valueOf(forma.getPropietario());
			}
			
			//propietario = obtenerPropietario(forma.getPropietario());
			
			periodo = facturaManejador.getMaxID(CatPeriodosContables.class, "idPeriodo") - 1;
			
			System.out.println("Estado del método: TODO OK");
			
			//Método para ejecutar proceso de calculo de CAT para el periodo y el propietario
			facturaManejador.getCat(periodo, propietario);
			facturaManejador.actualizarProcesoFacturacion(periodo, propietario, SiafaConstantes.PrevioFacturacionOk);
			
			//Método para ejecutar generación de XML
			FacturaSPCaller scoringSPCaller = new FacturaSPCaller(periodo, propietario);
			facturaManejador.ejecutarSP(scoringSPCaller);
			
			facturaManejador.actualizarProcesoFacturacion(periodo, propietario, SiafaConstantes.ProcesoFacturacionCat);
			
			forma.setForward("CAT");
		} catch (Exception e) {
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}
		return mapping.findForward(forma.getForward()); 
	}	
	
	public ActionForward rbm(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		log.info("Ingresando a Proceso Facturacion: RBM");
		PrevioFacturacionForm forma = (PrevioFacturacionForm) form;

		try {
		
			//Método para ejecutar RBM
			ReportesBuroMensualSPCaller rbmSPCaller = new ReportesBuroMensualSPCaller();
			facturaManejador.ejecutarSP(rbmSPCaller);
			

			System.out.println("Termino");
			forma.setForward("CAT");
		} catch (Exception e) {
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}
		return mapping.findForward(forma.getForward()); 
	}	
	
	@SuppressWarnings("unchecked")
	public ActionForward emFactura(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		log.info("Ingresando a Proceso Facturacion: Emisión Factura");
		PrevioFacturacionForm forma = (PrevioFacturacionForm) form;

		try {
		
			Long periodo = null;
			Long propietario = null;

			if(forma.getPropietario() != null){
				propietario = Long.valueOf(forma.getPropietario());
			}
			
			periodo = facturaManejador.getMaxID(CatPeriodosContables.class, "idPeriodo") - 1;
			
			//Método para ejecutar proceso de Emisión de Facturas para el periodo y el propietario dado. Consumo WEB SERVICE
			List<FacturaEmision> facturas = (List<FacturaEmision>) facturaManejador.findByWhere("fechaEmision is null and xml is not null and idPeriodo = "+ periodo +" and idPropietario = "+ propietario +") ", FacturaEmision.class);
			
			for (FacturaEmision factura : facturas) {
				log.debug("Id Factura: "+factura.getIdFactura());
				TransactionTag tag = new TransactionTag();
				
				tag = requestTransaction(factura.getXml());
				if(tag.getResponse().isResult()){
					try{	
						Decode64 xmlDecod=new Decode64();
						String xmlFactura=xmlDecod.getFileString(tag.getResponseData().getResponseData1());					
						String pdf=tag.getResponseData().getResponseData3();
						//Factura facturaEm = (Factura) facturaManejador.findById(factura.getIdFactura(), Factura.class);
						factura.setFechaEmision(new Date());
						//factura.setObservaciones(null);
						//facturaManejador.guardar(factura);
						//FacturaPdf facturaPdf=(FacturaPdf) facturaManejador.findById(factura.getIdFactura(), FacturaPdf.class);
						factura.setFacturaFisica(pdf);	
						factura.setXmlFacturaFisica(xmlFactura);
						facturaManejador.guardar(factura);
					}catch (Exception e) {
						e.printStackTrace();
					}
				}else{
					//tag.getResponseData().get
					log.debug("Agregar Error");
					//Factura facturaEm = (Factura) facturaManejador.findById(factura.getIdFactura(), Factura.class);
					factura.setObservaciones(tag.getResponse().getDescription());
					facturaManejador.guardar(factura);
				}

				System.out.println(tag.getResponse().getDescription());
				
			}
			
			facturaManejador.actualizarProcesoFacturacion(periodo, propietario, SiafaConstantes.ProcesoFacturacionXml);
			
			forma.setForward("OK");
		} catch (Exception e) {
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}
		return mapping.findForward(forma.getForward()); 
	}	
	
	private TransactionTag requestTransaction(String xml) {
//		System.out.println("Testing request transaction ..");	
		log.debug("Testing request transaction ..");
		TransactionTag tag = new TransactionTag();
		try {
			
			CatParametros cpe = (CatParametros) facturaManejador.findById(SiafaConstantes.EmisionEntity, CatParametros.class);
			CatParametros cpc = (CatParametros) facturaManejador.findById(SiafaConstantes.EmisionCountry, CatParametros.class);
			CatParametros cpr = (CatParametros) facturaManejador.findById(SiafaConstantes.EmisionRequestor, CatParametros.class);
			CatParametros cpd = (CatParametros) facturaManejador.findById(SiafaConstantes.EmisionData2, CatParametros.class);
			CatParametros cpu = (CatParametros) facturaManejador.findById(SiafaConstantes.EmisionUserName, CatParametros.class);
			
			//CatParametros catPath = (CatParametros) getSiafaManejador().findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.PATH_KEY_STORE);
			//System.setProperty("javax.net.ssl.trustStore",catPath.getValor());
			//System.setProperty("javax.net.ssl.trustStorePassword","finankeystore");
		
			RequestTransaction requestTransaction = new RequestTransaction();
			
			requestTransaction.setCountry(cpc.getValor());
			requestTransaction.setData1(xml);
			requestTransaction.setData2(cpd.getValor());
			requestTransaction.setData3(" ");
			requestTransaction.setEntity(cpe.getValor());
			//requestTransaction.setEntity("AAA010101AAA");
			
			requestTransaction.setRequestor(cpr.getValor());
			//requestTransaction.setRequestor("cb6b2b32-2d5c-4c82-adc0-e1375c95a1a2");
			
			requestTransaction.setTransaction(Transactions.CONVERT_NATIVE_XML.toString());
			
			requestTransaction.setUser(cpr.getValor());
			//requestTransaction.setUser("cb6b2b32-2d5c-4c82-adc0-e1375c95a1a2");
			
			requestTransaction.setUserName(cpu.getValor());
			//requestTransaction.setUserName("MX.AAA010101AAA.FME050125MS0");
		 
//			System.out.println("REQUESTOR : " + requestTransaction.getRequestor());
//			System.out.println("COUNTRY : " + requestTransaction.getCountry());
//			System.out.println("DATA1 : " + requestTransaction.getData1());
//			System.out.println("DATA2 : " + requestTransaction.getData2());
//			System.out.println("DATA3 : " + requestTransaction.getData3());
//			System.out.println("ENTITY : " + requestTransaction.getEntity());
//			System.out.println("TRANSACCION : " + requestTransaction.getTransaction());
//			System.out.println("USER : " + requestTransaction.getUser());
//			System.out.println("USER NAME : " + requestTransaction.getUserName());
			 
//			RequestTransactionResponse response = new RequestTransactionResponse();
			//response = stub.requestTransaction(requestTransaction);
//			response = mySuiteWSClient.requestTransaction(requestTransaction);
			WebServiceSClient webServiceClient = (WebServiceSClient) serverClientLocator.getService(Servicios.FACTURACION, TipoServicio.WEB_SERVICE, ProveedorServicio.MYSUITE);
			RequestTransactionResponse response = (RequestTransactionResponse) webServiceClient.invocarServicio(WSActions.MST_REQ_TRANSACTION.getSoapAction(), requestTransaction, RequestTransactionResponse.class);
			
			tag = response.getRequestTransactionResult();
			
			//System.out.println("Description : " + tag.getResponse().getDescription());
			//System.out.println("Data1 : " + response.getRequestTransactionResult().getResponseData().getResponseData1());
			//System.out.println("Data2: " + response.getRequestTransactionResult().getResponseData().getResponseData2());
			//System.out.println("Data3 : " + response.getRequestTransactionResult().getResponseData().getResponseData3());

			//System.out.println("Result : " + tag.getResponse().getResult());

		} catch (Exception e) {
			System.out.println("ttestRequestTransaction RemoteException..."
					+ e.toString());
		}
		return tag;
	}
	
	private TransactionTag requestTransactionTest(String xml) {
//		System.out.println("Testing request transaction ..");	
		log.debug("Testing request transaction ..");
		TransactionTag tag = new TransactionTag();
		try {
			
			CatParametros cpe = (CatParametros) facturaManejador.findById(SiafaConstantes.EmisionEntity, CatParametros.class);
			CatParametros cpc = (CatParametros) facturaManejador.findById(SiafaConstantes.EmisionCountry, CatParametros.class);
			CatParametros cpr = (CatParametros) facturaManejador.findById(SiafaConstantes.EmisionRequestor, CatParametros.class);
			CatParametros cpd = (CatParametros) facturaManejador.findById(SiafaConstantes.EmisionData2, CatParametros.class);
			CatParametros cpu = (CatParametros) facturaManejador.findById(SiafaConstantes.EmisionUserName, CatParametros.class);
			
			RequestTransaction requestTransaction = new RequestTransaction();
			
			requestTransaction.setCountry(cpc.getValor());
			requestTransaction.setData1(xml);
			requestTransaction.setData2(cpd.getValor());
			requestTransaction.setData3(" ");
			requestTransaction.setEntity("AAA010101AAA");
			requestTransaction.setRequestor("cb6b2b32-2d5c-4c82-adc0-e1375c95a1a2");
			requestTransaction.setTransaction(Transactions.CONVERT_NATIVE_XML.toString());
			requestTransaction.setUser("cb6b2b32-2d5c-4c82-adc0-e1375c95a1a2");
			requestTransaction.setUserName("MX.AAA010101AAA.FME050125MS0");
		 
			WebServiceSClient webServiceClient = (WebServiceSClient) serverClientLocator.getService(Servicios.FACTURACION, TipoServicio.WEB_SERVICE, ProveedorServicio.MYSUITE);
			RequestTransactionResponse response = (RequestTransactionResponse) webServiceClient.invocarServicio(WSActions.MST_REQ_TRANSACTION.getSoapAction(), requestTransaction, RequestTransactionResponse.class);
			
			tag = response.getRequestTransactionResult();
			
			System.out.println("Description : " + tag.getResponse().getDescription());
			System.out.println("Data1 : " + response.getRequestTransactionResult().getResponseData().getResponseData1());
			System.out.println("Data2: " + response.getRequestTransactionResult().getResponseData().getResponseData2());
			System.out.println("Data3 : " + response.getRequestTransactionResult().getResponseData().getResponseData3());

			//System.out.println("Result : " + tag.getResponse().getResult());

		} catch (Exception e) {
			System.out.println("ttestRequestTransaction RemoteException..."
					+ e.toString());
		}
		return tag;
	}
	
	public ActionForward pendFact(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response){
		log.info("Ingresando a Proceso Facturacion: Asignar Periodo actual a Previo Facturación");
		PrevioFacturacionForm forma = (PrevioFacturacionForm) form;

		try {
		
			//Periodo Actual
			Long periodo = null;
			periodo = facturaManejador.getMaxID(CatPeriodosContables.class, "idPeriodo") - 1;
			
			List<FmatfTCatPropietario> propietarios = new ArrayList<FmatfTCatPropietario>();
			propietarios = (List<FmatfTCatPropietario>) facturaManejador.findAll(FmatfTCatPropietario.class);
			
			facturaManejador.agregarEstatusProceso(periodo, propietarios);
			
			forma.setForward("ASIGNAR");
		} catch (Exception e) {
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}
		return mapping.findForward(forma.getForward()); 
		
	}
	
	@SuppressWarnings("unchecked")
	public ActionForward pendFactEm(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response){
		log.info("Ingresando a Proceso Facturacion: Emitir Facturas Faltantes");
		PrevioFacturacionForm forma = (PrevioFacturacionForm) form;

		try {
		
			//Periodo Actual
			Long periodo = null;
			periodo = facturaManejador.getMaxID(CatPeriodosContables.class, "idPeriodo") - 1;
			List<Factura> facturas = new ArrayList<Factura>();
			
			if(forma.getSubOp().equals("1")){
				facturas = (List<Factura>) facturaManejador.findByWhere("fechaEmision is null and nota is null and contratos > 2 and idPeriodo = "+periodo, Factura.class);
			}else{
				//facturas = (List<Factura>) facturaManejador.findByWhere("fechaEmision is null and nota is not null and catTipoFactura.idTipoFactura = 6 and idPeriodo = "+periodo, Factura.class);
				//facturas = (List<Factura>) facturaManejador.findByWhere("idFactura in (501197,488376,523147,459525,475603,514005)", Factura.class);
				facturas = (List<Factura>) facturaManejador.findByWhere("idFactura in (550259)", Factura.class);
			}
			
			
			for (Factura factura : facturas) {
					 
				log.debug("Id Factura: "+factura.getIdFactura());
				TransactionTag tag = new TransactionTag();
					
				tag = requestTransaction(factura.getXml());
				//System.out.println("CODE : " + tag.getResponse().getCode() );
				if(tag.getResponse().isResult()){
					try{	
						Decode64 xmlDecod=new Decode64();
						String xmlFactura=xmlDecod.getFileString(tag.getResponseData().getResponseData1());					
						String pdf=tag.getResponseData().getResponseData3();
						Factura facturaEm = (Factura) facturaManejador.findById(factura.getIdFactura(), Factura.class);
						facturaEm.setFechaEmision(new Date());
						facturaManejador.guardar(facturaEm);
						FacturaPdf facturaPdf=(FacturaPdf) facturaManejador.findById(factura.getIdFactura(), FacturaPdf.class);
						facturaPdf.setXml(pdf);	
						facturaPdf.setXmlFactura(xmlFactura);
						facturaManejador.guardar(facturaPdf);
					}catch (Exception e) {
						e.printStackTrace();
					}
				}else{
					System.err.println("Error");
				}

				log.debug(tag.getResponse().getDescription());
				
			}
			
			forma.setForward("PENDIENTES");
			
		} catch (Exception e) {
			SiafaHandlerException.handler(e,forma);
			saveErrors(request,forma.getErrores());
		}
		return mapping.findForward(forma.getForward()); 
		
	}
	
	public ActionForward batchFacturacion (ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		log.debug("Actualizando Facturacion Finanmadrid...");
		PrevioFacturacionForm forma = (PrevioFacturacionForm) form;

		try {
			batchFacturacionManejador.generarFacturacion(forma.getIdUsr());
			forma.setForward("CAT");
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","al ejecutar proceso Facturacion Finanmadrid"); 
		}
		
		return mapping.findForward(forma.getForward()); 
	}
	
	public ActionForward batchEmision (ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		log.debug("Actualizando Emision Finanmadrid...");
		PrevioFacturacionForm forma = (PrevioFacturacionForm) form;
		
		Long periodo = null;
		periodo = facturaManejador.getMaxID(CatPeriodosContables.class, "idPeriodo") - 1;

		try {
			batchEmisionManejador.generarEmision(forma.getIdUsr(), new Long(Long.parseLong(forma.getPropietario())));
			facturaManejador.actualizarProcesoFacturacion(periodo, Long.valueOf(forma.getPropietario()), SiafaConstantes.ProcesoFacturacionXml);
			forma.setForward("OK");
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","al ejecutar proceso Emisión Finanmadrid"); 
		}
		
		return mapping.findForward(forma.getForward()); 
	}
	
	public ActionForward excluirBeneficiados (ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException{
		log.debug("Excluir contratos beneficiados COVID-19");
		PrevioFacturacionForm forma = (PrevioFacturacionForm) form;
		
		Long periodo = null;
		periodo = facturaManejador.getMaxID(CatPeriodosContables.class, "idPeriodo") - 1;

		List<FmatfTCatPropietario> propietarios = new ArrayList<FmatfTCatPropietario>();
		propietarios = (List<FmatfTCatPropietario>) facturaManejador.findAll(FmatfTCatPropietario.class);
		
		try {
			facturaManejador.excluirFacturasCovid(periodo);
			//facturaManejador.agregarEstatusProcesoCovid(periodo, propietarios);
			facturaManejador.actualizarProcesoFacturacion(periodo, null, 10L);
			forma.setForward("OK");
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","al ejecutar proceso Emisión Finanmadrid"); 
		}
		
		return mapping.findForward(forma.getForward()); 
	}
	
	public void setFacturaManejador(FacturaService facturaManejador) {
		this.facturaManejador = facturaManejador;
	}
	
//	private TransactionTag recRequestTransaction(String folio) {
//		System.out.println("Testing request transaction ..");	
//		TransactionTag tag = new TransactionTag();
//		try {
//			
//			CatParametros cpe = (CatParametros) facturaManejador.findById(SiafaConstantes.EmisionEntity, CatParametros.class);
//			CatParametros cpc = (CatParametros) facturaManejador.findById(SiafaConstantes.EmisionCountry, CatParametros.class);
//			CatParametros cpr = (CatParametros) facturaManejador.findById(SiafaConstantes.EmisionRequestor, CatParametros.class);
//			CatParametros cpu = (CatParametros) facturaManejador.findById(SiafaConstantes.EmisionUserName, CatParametros.class);
//			
////			CatParametros catPath = (CatParametros) getSiafaManejador().findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.PATH_KEY_STORE);
////			System.setProperty("javax.net.ssl.trustStore",catPath.getValor());
////			System.setProperty("javax.net.ssl.trustStorePassword","finankeystore");
////			System.setProperty("javax.net.ssl.trustStore","C:\\certificados\\keystore.jks");
////			System.setProperty("javax.net.ssl.trustStorePassword","crikey");
//
//			RequestTransaction requestTransaction = new RequestTransaction();
//
//			requestTransaction.setRequestor(cpr.getValor());
//			requestTransaction.setTransaction(Transactions.GET_DOCUMENT.toString());
//			requestTransaction.setCountry(cpc.getValor());
//			requestTransaction.setEntity(cpe.getValor());
//			requestTransaction.setUser(cpr.getValor());
//			requestTransaction.setData1("B");
//			//requestTransaction.setData2(DATA1);
//			requestTransaction.setData2(folio);
//			requestTransaction.setData3("XML,PDF");
//
//			//requestTransaction.setTransaction(Transactions._GET_DOCUMENT);
//			requestTransaction.setUserName(cpu.getValor());
//		 
//			System.out.println("REQUESTOR : " + requestTransaction.getRequestor());
//			System.out.println("COUNTRY : " + requestTransaction.getCountry());
//			System.out.println("DATA1 : " + requestTransaction.getData1());
//			System.out.println("DATA2 : " + requestTransaction.getData2());
//			System.out.println("DATA3 : " + requestTransaction.getData3());
//			System.out.println("ENTITY : " + requestTransaction.getEntity());
//			System.out.println("TRANSACCION : " + requestTransaction.getTransaction());
//			System.out.println("USER : " + requestTransaction.getUser());
//			System.out.println("USER NAME : " + requestTransaction.getUserName());
//	 
//			//tag  = new TransactionTag();
//		 
////			RequestTransactionResponse response = new RequestTransactionResponse();
////			response = stub.requestTransaction(requestTransaction);
////			response = mySuiteWSClient.requestTransaction(requestTransaction); 
//			
//			WebServiceSClient webServiceClient = (WebServiceSClient) serverClientLocator.getService(Servicios.FACTURACION, TipoServicio.WEB_SERVICE, ProveedorServicio.MYSUITE);
//			RequestTransactionResponse response = (RequestTransactionResponse) webServiceClient.invocarServicio(SoapActions.MST_REQ_TRANSACTION.getSoapAction(), requestTransaction, RequestTransactionResponse.class);
//			 
//			
//			tag = response.getRequestTransactionResult();							
//			
//			System.out.println("Description : " + tag.getResponse().getDescription());
//			System.out.println("Data1 : " + response.getRequestTransactionResult().getResponseData().getResponseData1());
//			System.out.println("Data2: " + response.getRequestTransactionResult().getResponseData().getResponseData2());
//			System.out.println("Data3 : " + response.getRequestTransactionResult().getResponseData().getResponseData3());
//			
//			//System.out.println("Result : " + tag.getResponse().getLastResult());
//
//		} catch (Exception e) {
//			System.out.println("testRequestTransaction RemoteException..."
//					+ e.toString());
//		}
//		return tag;
//	}

	public void setServerClientLocator(ServerClientLocator serverClientLocator) {
		this.serverClientLocator = serverClientLocator;
	}

	public void setBatchFacturacionManejador(BatchFacturacionService batchFacturacionManejador) {
		this.batchFacturacionManejador = batchFacturacionManejador;
	}

	public void setBatchEmisionManejador(BatchEmisionService batchEmisionManejador) {
		this.batchEmisionManejador = batchEmisionManejador;
	}

}
