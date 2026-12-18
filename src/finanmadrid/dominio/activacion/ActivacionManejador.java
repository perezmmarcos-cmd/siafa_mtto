package finanmadrid.dominio.activacion;

import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.beans.operaciones.OperaStsParams;
import finanmadrid.bo.VO.ValueObject;
import finanmadrid.comun.dominio.Mensajes;
import finanmadrid.comun.dominio.Str;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.seguros.ConstantesSeguros.TipoBroker;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.activacion.ActivacionForm;
import finanmadrid.persistencia.ext.dao.OperacionesExtDAO;
import finanmadrid.persistencia.ext.dao.RelPagoProveedorExtDAO;
import finanmadrid.persistencia.ext.dao.ResidenciaMovtosCotizacionExtDAO;
import finanmadrid.persistencia.ext.dao.VwProsVehiculoCotizacionExtDAO;
import finanmadrid.persistencia.pojo.CatAccesoriosFinanciados;
import finanmadrid.persistencia.pojo.CatOpcionesAccesorios;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.Cotizaciones;
import finanmadrid.persistencia.pojo.FmatFtRelReestructurados;
import finanmadrid.persistencia.pojo.FmatfTBitComisionInteres;
import finanmadrid.persistencia.pojo.FmatfTRelCarenciaTarifa;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.RelPagoProveedor;
import finanmadrid.persistencia.pojo.RelPagoProveedorId;
import finanmadrid.persistencia.pojo.ResidenciaMovtosCotizacion;
import finanmadrid.persistencia.pojo.ResidenciaMovtosCotizacionId;
import finanmadrid.persistencia.pojo.VwMenuActiva;
import finanmadrid.persistencia.pojo.VwProsAccesoriosFinanciados;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;
import finanmadrid.persistencia.pojo.tarifas.CatTarifas;

/**
 * objeto para el manejo de la operaciones que han sido pagadas, activacion contable (estatus de vigencia) 
 * @author jbaldera
 *
 */
public class ActivacionManejador extends BaseActivacionManejador implements ActivacionService {
	private static final Log log = LogFactory.getLog(ActivacionManejador.class);
	
	private ActivacionesService activacionesManejador;
	
	
	private final transient VwProsVehiculoCotizacionExtDAO vpvcDAO = new VwProsVehiculoCotizacionExtDAO();

	private final transient ResidenciaMovtosCotizacionExtDAO rmcDAO = new ResidenciaMovtosCotizacionExtDAO();
	private final transient RelPagoProveedorExtDAO rppDAO = new RelPagoProveedorExtDAO();
	
//	private final transient OperacionesExtDAO operacionesDAO = new OperacionesExtDAO();
	
	private Long sts[] = { OperaStsParams.IMPRESO };
	private String poliza = ""; 
	/* (non-Javadoc)
	 * @see finanmadrid.dominio.activacion.ActivacionService#center(finanmadrid.forms.activacion.ActivacionForm)
	 */
	
	@SuppressWarnings("unchecked")
	private void seteoIdOperComisionInteresCarencia(Long idProsOper){
		try {
			Operaciones operaciones = 
				(Operaciones) findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ? ", idProsOper);
			
			if(operaciones != null){
				VwProsVehiculoCotizacion vwProsVehiculoCotizacion = 
					(VwProsVehiculoCotizacion) findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());
				Cotizaciones cotizaciones = 
					(Cotizaciones) findUniqueByProperties(Cotizaciones.class, "idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
				CatTarifas catTarifas = 
					(CatTarifas) findUniqueByProperties(CatTarifas.class, "cveTarifa = ? ", cotizaciones.getCondicionesTarifa().getCatTarifas().getCveTarifa());
				FmatfTRelCarenciaTarifa fmatfTRelCarenciaTarifa = 
					(FmatfTRelCarenciaTarifa) findUniqueByProperties(FmatfTRelCarenciaTarifa.class, "id.catTarifas.cveTarifa = ? ", catTarifas.getCveTarifa());
				if(fmatfTRelCarenciaTarifa != null){
					List<FmatfTBitComisionInteres> fmatfTBitComisionInteresCovidLista = (List<FmatfTBitComisionInteres>) findByProperties(FmatfTBitComisionInteres.class, "prospectoOperaciones.idProsOper = ? order by recibo asc  "
							,idProsOper);
					for (FmatfTBitComisionInteres element : fmatfTBitComisionInteresCovidLista) {
						element.setOperaciones(new Operaciones(operaciones.getIdOper()));
						guardar(element);
					}	
				}				
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	@SuppressWarnings("unchecked")
	private void seteoIdOperComisionInteresReestructura(Long idProsOper){
		try {
			Operaciones operaciones = 
				(Operaciones) findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ? ", idProsOper);
			
			if(operaciones != null){
				FmatFtRelReestructurados fmatFtRelReestructurados = (FmatFtRelReestructurados)findUniqueByProperties(FmatFtRelReestructurados.class, "prospectoOperaciones.idProsOper = ? ",operaciones.getProspectoOperaciones().getIdProsOper());

				if(fmatFtRelReestructurados != null){
					List<FmatfTBitComisionInteres> fmatfTBitComisionInteresCovidLista = (List<FmatfTBitComisionInteres>) findByProperties(FmatfTBitComisionInteres.class, "prospectoOperaciones.idProsOper = ? order by recibo asc  "
							,fmatFtRelReestructurados.getProspectoOperaciones().getIdProsOper());
					for (FmatfTBitComisionInteres element : fmatfTBitComisionInteresCovidLista) {
						element.setOperaciones(new Operaciones(operaciones.getIdOper()));
						guardar(element);
					}	
				}				
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void center(ActivacionForm bean) throws FinanMadridException, ValidationException {
		log.debug("Operando en activaciones...");
		
		if (bean.getOp() != null) {
			seteoIdOperComisionInteresCarencia(new Long(bean.getIdProsOper()));
			seteoIdOperComisionInteresReestructura(new Long(bean.getIdProsOper()));
			poliza = bean.getPolizaSeguro();
			if (Parser.isCad(bean.getIdProsOper())) {
				synchronized (this) {
					mkOpera(bean);
					// operations from selection module
					if (bean.getOp().equals(Mensajes.messages.getMessage("Accion.activaOpera"))) {
//						if(!determinarActivacionValidaXPeriodo()){
//							bean.setMensajeNoActivarXPeriodoConta("NO ACTIVADO POR CIERRE CONTABLE");
//							catalogaSiafaErrorParam(new FinanMadridException(), "msg.activa.invalido");
//							return;
//						}
						
						if (!isValidSt(bean.getOper().getOperDB().getProspectoOperaciones(), sts)) {
							catalogaSiafaErrorParam(new FinanMadridException(), "msg.noStatus");
							return;
						}
						consultaActivacion(bean);
						Date fechaFirma = Parser.mkDate(bean.getFecFirma());
						
						
						Date fechaVigenciaPoliza = Parser.mkDate(bean.getFechaVigenciaPoliza()); 
						
						activacionesManejador.ejecutarActivacionOperacion(bean.getOper().getOperDB().getIdOper(), fechaFirma,  bean.getPolizaSeguro(), fechaVigenciaPoliza, bean.getIdUsr());
						
					}
				}
			}
			// operations from selection module
			if (bean.getOp().equals(Mensajes.messages.getMessage("Accion.find"))) {
				bean.setLisOperaActBean(mkListOperAct(bean));
			}
		}
		
		mkBean(bean);
		bean.setOp("");
	}
	
	/* (non-Javadoc)
	 * @see finanmadrid.dominio.activacion.ActivacionService#mkBean(finanmadrid.forms.activacion.ActivacionForm)
	 */
	public void mkBean(ActivacionForm bean) 
	{
		Long id = Parser.mkLong(bean.getIdProsOper());
		if (id == null)
			return;
		super.mkBean(bean, getStrSts(sts));
		
		VwProsAccesoriosFinanciados vpaf = new VwProsAccesoriosFinanciados();//vpafDAO.findIdSql(id);
		
		List<VwProsAccesoriosFinanciados> vwProsAccesoriosFinanciadosLista = (List<VwProsAccesoriosFinanciados>) findByProperties(VwProsAccesoriosFinanciados.class,
				"prospectoOperaciones.idProsOper = ? ",id);
		
		for (VwProsAccesoriosFinanciados element: vwProsAccesoriosFinanciadosLista) {
			vpaf = element;
		}
//		VwProsAccesoriosFinanciados vpaf = vpafDAO.findIdSql(id);
		Operaciones oper = odao.findByIdProsOper(id); 
		String nombreAseguradora = "";
		
		if(oper != null){
		if(oper.getProspectoOperaciones() != null){
			if(oper.getProspectoOperaciones().getFmatfTCatTipoBroker() != null){
				if(!TipoBroker.MAPFRE.getId().equals(oper.getProspectoOperaciones().getFmatfTCatTipoBroker().getIdTipoBroker())){
					nombreAseguradora = oper.getProspectoOperaciones().getNombreAseguradora();
				}else{
					nombreAseguradora = oper.getFmatfTCatAseguradoras().getDescripcion();
				} 
			}
		}
	    }
		if (oper != null)
			bean.setFecFirma(Parser.shDate(oper.getFechaFirma()));
		double pago = 0.0; 
		if (vpaf.getAuto() != null)
			pago += vpaf.getAuto();
		if (vpaf.getAccesorios() != null)
			pago += vpaf.getAccesorios();
		if (vpaf.getGarantiaExtendida() != null)
			pago += vpaf.getGarantiaExtendida();
		bean.setPagoProveedor(Parser.toFmtMoneda(pago));
		if (vpaf.getSeguroAuto() != null)
		{
			if (vpaf.getSeguroAuto() == 0)
				if (vpaf.getOtrosGastos() != 0)
					bean.setSeguroAuto(Parser.toFmtMoneda(vpaf.getOtrosGastos()));
				else	
			        bean.setSeguroAuto(Parser.toFmtMoneda(vpaf.getSeguroAuto()));
			else{
				bean.setSeguroAuto(Parser.toFmtMoneda(vpaf.getSeguroAuto()));
				bean.setProveedorSeguro(nombreAseguradora);
			}
		}
		if (vpaf.getSeguroVida() != null)
			bean.setSeguroVida(Parser.toFmtMoneda(vpaf.getSeguroVida()));
		if (vpaf.getLocalizador() != null)
			bean.setPagoLocalizador(Parser.toFmtMoneda(vpaf.getLocalizador()));
		VwProsVehiculoCotizacion vpvc = vpvcDAO.findByPOper(id);
		if (vpvc.getCotizaciones() == null)
			return;
		RelPagoProveedor rpp = new RelPagoProveedor();
		rpp.setId(new RelPagoProveedorId());
		rpp.getId().setResidenciaMovtosCotizacion(new ResidenciaMovtosCotizacion());
		rpp.getId().getResidenciaMovtosCotizacion().setId(new ResidenciaMovtosCotizacionId());
		rpp.getId().getResidenciaMovtosCotizacion().getId().setCotizaciones(vpvc.getCotizaciones());
		rpp.getId().getResidenciaMovtosCotizacion().getId().setCatOpcionesAccesorios(new CatOpcionesAccesorios());
		rpp.getId().getResidenciaMovtosCotizacion().getId().getCatOpcionesAccesorios().setCatAccesoriosFinanciados(new CatAccesoriosFinanciados(1L));
		List<RelPagoProveedor> rpps = rppDAO.findBy(rpp);
		for(RelPagoProveedor irpp : rpps) 
		{
			bean.setProveedor(irpp.getId().getCatProveedores().getNombre());
		}
		rpp.getId().getResidenciaMovtosCotizacion().getId().getCatOpcionesAccesorios().setCatAccesoriosFinanciados(new CatAccesoriosFinanciados(8L));
		List<RelPagoProveedor> rppSeguro = rppDAO.findBy(rpp);
		for(RelPagoProveedor irpp : rppSeguro)
		{
			bean.setProveedorSeguro(irpp.getId().getCatProveedores().getNombre());
		}
// Trae valor de Poliza de seguro
		
		Operaciones beanOperacion = new Operaciones(); 
		OperacionesExtDAO operacionExtDAO = new OperacionesExtDAO();
		//System.out.println("Valor de ID:" + id);
	    beanOperacion =operacionExtDAO.findByIdProsOper(id);
	    if(!"".equals(poliza)){
		    beanOperacion.setPoliza(poliza);
	    }
	    
	    
	    if(beanOperacion!=null)
	    if(beanOperacion.getPoliza()!=null && beanOperacion.getPoliza()!="0")
	       bean.setPolizaSeguro(beanOperacion.getPoliza());
	    else
	    	bean.setPolizaSeguro("");
	}

	/* (non-Javadoc)
	 * @see finanmadrid.dominio.activacion.ActivacionService#mkListOperAct(finanmadrid.forms.activacion.ActivacionForm)
	 */
	public List<VwMenuActiva> mkListOperAct(ActivacionForm bean) {
		VwMenuActiva act = new VwMenuActiva();
		if (Parser.isCad(bean.getIdProsOper()))
			act.setIdProsOper(new Long(bean.getIdProsOper()));
		if (Parser.isCad(bean.getTxtNombre()))
			act.setNombre(bean.getTxtNombre());
		if (Parser.isCad(bean.getTxtPaterno()))
			act.setPaterno(bean.getTxtPaterno());
		if (Parser.isCad(bean.getTxtMaterno()))
			act.setMaterno(bean.getTxtMaterno());
		
		return vwMenActDAO.findByEdoDate(act, getStrSts(sts), mkVDate(), bean.getOper().getDatos());
	}
	
	private Date mkVDate() {
		Calendar cal = Calendar.getInstance();
		cal.setTime(new Date());
		cal.add(Calendar.DAY_OF_MONTH, -8);
		return cal.getTime();
	}
	
	/* (non-Javadoc)
	 * @see finanmadrid.dominio.activacion.ActivacionService#actConta(finanmadrid.forms.activacion.ActivacionForm)
	 */
//	public void actConta(ActivacionForm bean) 
//	{
//		if (bean.getOper().getOperDB() == null) 
//		{
//			catalogaSiafaErrorParam(new FinanMadridException(), "msg.act.noOper");
//			return;
//		}
//
//		if (!bean.getOper().getOperDB().getProspectoOperaciones().getCatStatusOperacion().getCveStatus().equals(OperaStsParams.IMPRESO)) 
//		{
//			catalogaSiafaErrorParam(new FinanMadridException(), "msg.act.activa");
//			return;
//		}
//
//		if (!Parser.isCad(bean.getFecFirma())) {
//			catalogaSiafaErrorParam(new FinanMadridException(), "msg.act.noFecha");
//			return;
//		}
//		
//		Date dAct = Parser.mkDate(bean.getFecFirma());
//		if(dAct.after(new Date()))
//		{
//			catalogaSiafaErrorParam(new FinanMadridException(), "msg.act.noFechaFirma");
//			return;
//		}
//		bean.getOper().getOperDB().setFechaFirma(dAct);
//		
//		
//		if(operacionesDAO.obtenerSeguroAutoExterno(Parser.mkLong(bean.getIdProsOper()))!= null){
//		if(bean.getFechaVigenciaPoliza()!= null){
//			if(!"".equals(bean.getFechaVigenciaPoliza())){
//				bean.getOper().getOperDB().setFechaVencimientoPoliza(Parser.mkDate(bean.getFechaVigenciaPoliza()));
//			}
//		}
//		}
//		
//		
//		//if(bean.getTipoSeguro().equals("2")) // Mod Mzo 2010 - Asigna poliza  de Seguro
//		   bean.getOper().getOperDB().setPoliza(bean.getPolizaSeguro()); // Mod Mzo 2010 - Asigna P�liza de Seguro
//		try{
//			mkAmortiza(bean.getOper());	
//		}catch(Exception e){
//			catalogaSiafaErrorParam(e, "msg.errSaveData");
//		}
//		
//		OperacionesManejador operMan = new OperacionesManejador();
//		operMan.setCatalogaError(getCatalogaError());
//		operMan.setCatMensaje(getCatMensaje());
//		operMan.storeDB(bean.getOper(), bean.getIdUsr());
//
//		if (!mkContable(bean)) //bean.getOper(), bean.getIdUsr() 
//		{
//			catalogaSiafaErrorParam(new FinanMadridException(), "msg.act.errOper");
//			return;
//		}
//		bean.getPdf().add(new DocumentPdfBean("JustificantePagoPDF.do?", bean.getOper().getOperDB().getIdOper()));
//		catalogaSiafaMsgParam("msg.act.activada");
//	}

	
	/* (non-Javadoc)
	 * @see finanmadrid.dominio.activacion.ActivacionService#consultaActivacion(finanmadrid.bo.VO.ValueObject)
	 */
	public void consultaActivacion(ValueObject objeto) 
	{
		ActivacionForm form = (ActivacionForm) objeto;
		Long id = Parser.mkLong(form.getIdProsOper());
		if (id == null)
			return;
		Operaciones oper = odao.findByIdProsOper(id);
		if (oper == null)
			return;
		VwProsVehiculoCotizacion vpvc = vpvcDAO.findByPOper(id);
		List<ResidenciaMovtosCotizacion> rmcs = rmcDAO.findByCot(vpvc.getCotizaciones());
		
		
		
		double pagoProveedor = 0.0;
		for(ResidenciaMovtosCotizacion movto : rmcs) 
		{	
			if (movto.getId().getCatOpcionesAccesorios().getCatAccesoriosFinanciados().getIdAccesorioFinanciado() == 3) 
			{
				form.setSeguroAuto(Str.toMoneda(movto.getMonto()));
				continue;
			}
			if (movto.getId().getCatOpcionesAccesorios().getCatAccesoriosFinanciados().getIdAccesorioFinanciado() == 2) 
			{
				form.setSeguroVida(Str.toMoneda(movto.getMonto()));
				continue;
			}
			if (movto.getId().getCatOpcionesAccesorios().getCatAccesoriosFinanciados().getIdAccesorioFinanciado() == 5) 
			{
				RelPagoProveedor rpp = new RelPagoProveedor();
				rpp.setId(new RelPagoProveedorId());
				rpp.getId().setResidenciaMovtosCotizacion(movto);
				List<RelPagoProveedor> pps = rppDAO.findBy(rpp);
				for(RelPagoProveedor pp : pps)
				{
					form.setProveedor(pp.getId().getCatProveedores().getNombre());
				}
				form.setPagoLocalizador(Str.toMoneda(movto.getMonto()));
				continue;
			}
			pagoProveedor += movto.getMonto();
		}
		form.setPagoProveedor(Str.toMoneda(pagoProveedor));
	}

//	private boolean mkContable(ActivacionForm bean)//, Object usr) 
//	{
//		if(bean.getOper().getOperDB().getIdOper() == null)
//			return false;
//		
//		Provision prov = new Provision();
//		prov.getCatalogaError().setErrores(this.getCatalogaError().getErrores());
//		bean.setConta(new ActivaContaBean());
//		bean.getConta().setIdProceso(Parametros.PROC_ACTIVATE);
//		bean.getConta().setTipoMovimiento("D");
//		bean.getConta().setReferencia(bean.getOper().getOperDB().getProspectoOperaciones().getIdProsOper());
//		bean.getConta().setOpera(bean.getOper().getOperDB());
//		bean.getConta().setUsr(bean.getOper().getUser());
//		bean.getConta().setRef(new CatTiposReferencia(Parametros.RACTIVATE));
//		prov.creaContabilidad(bean.getConta(), null);
//		bean.getConta().setAsientos(prov.getProceso(bean.getConta(), bean.getConta().getConta()));
//		if(bean.getConta().getAsientos() == null || bean.getConta().getAsientos().size() == 0)
//			return false;
//		
//		bean.getOper().getOperDB().getProspectoOperaciones().setCatStatusOperacion(stOperDAO.findById(OperaStsParams.VIGENTE));
//		bean.getOper().getOperDB().getProspectoOperaciones().setFmatfTCatStatusFormatopago(new FmatfTCatStatusFormatopago(SiafaConstantes.ESTATUS_SOLICITUD_PA));
//		bean.getOper().getOperDB().setFmatfTCatEstatusCartera(new FmatfTCatEstatusCartera(EstatusCartera.VIGENTE.getId()));
//		bean.getOper().getOperDB().setFechaActivacion(new Date());
////		bitaMovtos(bean.getOper(), bean.getUser());
//		try{
//			actualizarBitacora(bean);
//			activaStore.saveDB(bean.getConta());
//			(new BitContabilidadExtDAO()).insertBit(bean.getConta().getUsr().getIdUsuario(), bean.getConta().getConta().getIdContabilidad());
//			return true;
//				
//		} catch(Exception e) {
//			catalogaSiafaErrorParam(e, "msg.errSaveData");
//			return false;
//		}
//
//	}

//	private void actualizarBitacora(ActivacionForm bean) throws FinanMadridException{
//		long diffInMillies = 0;
//		try {
//			
//			FmatfTBitacoraFormatopago fbpAct = new FmatfTBitacoraFormatopago();
//			
//			@SuppressWarnings("unchecked")
//			List<FmatfTBitacoraFormatopago> fmatfTBitacoraFormatoPago = (List<FmatfTBitacoraFormatopago>) findByProperties(FmatfTBitacoraFormatopago.class, "prospectoOperaciones.idProsOper = ? and fmatfTCatStatusFormatopago.idStatusFormatopago = ?", bean.getOper().getOperDB().getProspectoOperaciones().getIdProsOper(), SiafaConstantes.ESTATUS_SOLICITUD_TE);
//			
//			if(fmatfTBitacoraFormatoPago.size() != 0){
//				for(FmatfTBitacoraFormatopago fbp : fmatfTBitacoraFormatoPago){
//					fbpAct = fbp;
//				}
//				
//				fbpAct.setFechaFinal(new Date());
//				diffInMillies = fbpAct.getFechaFinal().getTime() - fbpAct.getFechaInicial().getTime();
//				diffInMillies = TimeUnit.MINUTES.convert(diffInMillies, TimeUnit.MILLISECONDS);
//				fbpAct.setDuracion(Long.toString(diffInMillies));
//				
//				guardar(fbpAct);
//			}
//
//			
//			//fbpAct.setDuracion(duracion);
//		} catch(Exception e){
//			e.printStackTrace();
//			throw new FinanMadridException("error.general","Al guardar registro en bitacora formato pago");
//		}
//	}
	
	
	
	/**
	 * Genera registros en la bitacora de cambios de las solicitud
	 * 
	 * @param opera
	 * @param catUsuarios
	 */
	/*
	private void bitaMovtos(OperacionBean opera, CatUsuarios catUsuarios)
	{
		opera.setBita(new ArrayList<FmatfTBitacoraTxns>());
		String descTxn = "ACT-OP" + opera.getOperDB().getIdOper() + "-COT" + opera.getSol().getOperBean().getCot().getCot().getIdCotizacion();
		opera.getBita().add(new FmatfTBitacoraTxns(catUsuarios, 2L, new Date(), descTxn,  "Monto Financiado", opera.getSol().getOperBean().getMontoFinan()+""));
		for(ResidenciaMovtosCotizacionExt smovto : opera.getSol().getOperBean().getAccs())
		{
			opera.getBita().add(new FmatfTBitacoraTxns(catUsuarios, 2L, new Date(), descTxn,  smovto.getAccName(), smovto.getRsMovtoCot().getMonto() + ""));
		}
	}
	*/

	public boolean determinarActivacionValidaXPeriodo()throws FinanMadridException{
		try {
			String fechaServidorFormateada = Parser.mkAnioMes(new Date()).substring(4,6);
			CatPeriodosContables catPeriodosContables= (CatPeriodosContables) findUniqueByProperties(CatPeriodosContables.class, "abierto = ? ", SiafaConstantes.ACTIVO);
			String fechaContableFormateada = catPeriodosContables.getPeriodo().substring(4,6);
			
			if(fechaContableFormateada.equals(fechaServidorFormateada)){
				return true;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}
	public void setActivacionesManejador(ActivacionesService activacionesManejador) {
		this.activacionesManejador = activacionesManejador;
	}
	
	
}
