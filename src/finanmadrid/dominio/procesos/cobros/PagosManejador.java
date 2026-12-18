package finanmadrid.dominio.procesos.cobros;

import finanmadrid.comun.dominio.Manejador;

/**
 * Objeto para la aplicacion de cobros recibidos
 * 
 * @author jbaldera
 * 
 */
public class PagosManejador extends Manejador  {
//	
//	private PagoStore pagoStore;
//	private SobreIvaManejador sobreIvaManejador;
//	private ContableManejador contableManejador = new ContableManejador(); 
//	
//	private transient final CobrosAmortizacionExtDAO cobrosAmortizacionDAO = new CobrosAmortizacionExtDAO();
//	private transient final VariantesConfianzaExtDAO confiaDAO = new VariantesConfianzaExtDAO();
//	private transient final OperacionesExtDAO operacionesExtDAO = new OperacionesExtDAO();
//	private transient final PenalizacionesExtDAO penasDAO = new PenalizacionesExtDAO();
//	private transient final AmortizacionesExtDAO amorDAO = new AmortizacionesExtDAO();
//	private transient final DetCobrosExtDAO detCobrosExtDAO = new DetCobrosExtDAO();
//	
//	private transient final VwProsVehiculoCotizacionExtDAO vwProsVehDAO = new VwProsVehiculoCotizacionExtDAO();
//	private transient final VwRecibosPendientesExtDAO vwRecPendExtDAO = new VwRecibosPendientesExtDAO();
//	private transient final VwSaldosContablesDAO scontaDAO = new VwSaldosContablesDAO();
//	
//	
//	/**
//	 * Busca y aplica los cobros registrados
//	 * 
//	 * @param usr usuario que dispara el proceso
//	 */
//	public void aplicaPagos(CatUsuarios usr) throws FinanMadridException {
//		try {
//			if (usr != null) {
//
//				PagoContableBean conta = new PagoContableBean();
//				contableManejador.creaContabilidad(conta, null);
//
//				conta.setUsr(usr);
//				List<DetCobros> lstPagosPend = detCobrosExtDAO.pagosPendienres("catTipoAplicacionCobro.idTipoAplicacionCobro", DataHard.getParamLIds("PAY_TP_APLICA"));
//				catalogaSiafaMsgParam("INICIA APLICA PAGOS usr: " + usr.getUsuario());
//
//				for (DetCobros detCobros : lstPagosPend) {
//					try {
//						conta.setDetCobros(detCobros);
//						aplicaPago(conta);
//					} catch (Exception e) {
//						catalogaSiafaErrorParam(e, getClass().getName(), "error:aplicaPagos id:" + detCobros.getIdDetCobro());
//						e.printStackTrace();
//					}
//				}
//
//				if (conta.getConta().getIdContabilidad() != null) {
//					(new BitContabilidadExtDAO()).insertBit(conta.getAudUser(), conta.getConta().getIdContabilidad());
//				}
//
//				catalogaSiafaMsgParam("TERMINA APLICA PAGOS usr: " + usr.getUsuario());
//			}
//		} catch (Exception e) {
//			e.printStackTrace();
//			throw new FinanMadridException("Error al aplicar el cobro");
//		}
//	}
//
//	private boolean operaForPay(Long st, String op) {
//		OperaStsParams handler = new OperaStsParams();
//		for (Long id : handler.stsPagos(op)) {
//			if (st.intValue() == id.intValue()){
//				return true;
//			}
//		}
//		return false;
//	}
//
//	private void mixIvas(PagoContableBean bean) throws CotizadorException, FinanMadridException {
//		SobreIvaManejador handler = new SobreIvaManejador();
//		if (bean.getPago().getBuildTax() == null) {
//			try {
//				handler.aplicable(bean);
//			} catch (CotizadorException e) {
//				throw new CotizadorException("activar iva <2010");
//			}
//		} else {
//			try {
//				handler.disaplicable(bean);
//			} catch (CotizadorException e) {
//				throw new CotizadorException("desactivar iva <2010");
//			}
//		}
//	}
//
//	/**
//	 * Dispersar el importe de cobro en los diferentes pagos, procesos
//	 * especiales cambio de iva registro del estado de cuenta ajutar redondeo de
//	 * la operacion saldo de la operacion
//	 * 
//	 * @param conta
//	 */
//	private void aplicaPago(PagoContableBean conta) throws CotizadorException, ContabilidadException, FinanMadridException {
//		if (conta.getDetCobros() != null) {
//			
//			PagosBean pagosBean = new PagosBean();
//			pagosBean.setOpera(obtenOperaciones(conta.getDetCobros().getReferencia()));
//			pagosBean.setImpPago(conta.getDetCobros().getImpCobro());
//
//			if (pagosBean.getOpera() == null || !operaForPay(pagosBean.getOpera().getProspectoOperaciones().getCatStatusOperacion().getCveStatus(), "")) {
//				cataloga(Parametros.MSJ_ERROR_STATUS + " " + (pagosBean.getOpera() != null ? pagosBean.getOpera().getProspectoOperaciones().getCatStatusOperacion().getDescripcion() : ""));
//				return;
//			}
//
//			conta.setPago(pagosBean);
//			mixIvas(conta);
//			obtenPagos(conta.getDetCobros(), pagosBean, conta.getUsr());
//
//			// candado para bloquear la liquidacion en caso de alcanzar a
//			// cubrirse el monto correspondiente
//			if (TiposAplicacion.NO_APLICA.getTipo() != pagosBean.getAplica().getTipo()) {
//
//				facturar(pagosBean);
//				conta.setCatReferencia(new CatTiposReferencia(Parametros.RDET_COBRO) );
//				contableManejador.contaPays(conta);
//				definirEstatusOperacion(pagosBean);
//				
//				if (conta.getAsientos() != null && !conta.getAsientos().isEmpty()) {
//					conta.getDetCobros().setFechaAplicacion(new Date());					
//					try {
//						pagoStore.saveDB(conta);
//					} catch (Exception e) {
//						e.printStackTrace();
//						catalogaError(e, "opera: " + pagosBean.getOpera().getIdOper());
//					} finally {
//						mixIvas(conta);
//					}
//				}
//			}
//		}
//	}
//
//	private void mkPenaCobro(DetCobros detCobros, PagosBean bean, VwRecibosPendientes recibo) {
//		
//		if ((recibo.getIvaMoratorios() + recibo.getMoratorios()) > 0) {
//			
//			CobroBean cobro = new CobroBean();
//			cobro.setPena(new CobrosPenalizacion());
//			cobro.getPena().setIva(verificaSolvencia(recibo.getIvaMoratorios(), bean));
//			cobro.getPena().setImporte(verificaSolvencia(recibo.getMoratorios(), bean));
//			cobro.getPena().setId(new CobrosPenalizacionId());
//			cobro.getPena().getId().setDetCobros(detCobros);
//			
//			Penalizaciones find = new Penalizaciones();
//			find.setOperaciones(bean.getOpera());
//			find.setAux1(recibo.getId().getNumeroRecibo());
//			find.setCatTiposPenalizacion(new CatTiposPenalizacion());
//			find.getCatTiposPenalizacion().setIdTipoPenalizacion(Parametros.MORATORIOS);
//			
//			List<Penalizaciones> lstPenas = penasDAO.consultarPenalizacion(find, detCobros.getCobros().getFechaCobro(), penasDAO.getSession());
//			for (Penalizaciones pena : lstPenas){
//				cobro.getPena().getId().setPenalizaciones(pena);
//			}
//			cobro.setStatus(CobroBean.StatusCobro.PENALIZA_REC);
//			bean.getCobros().add(cobro);
//		}
//	}
//
//	/**
//	 * Aplica cobro 
//	 * 
//	 * @param detCobros
//	 * @param bean
//	 * @throws ContabilidadException
//	 */
//	private void mkPendCobro(DetCobros detCobros, PagosBean bean) throws ContabilidadException, FinanMadridException {
//		
//		List<VwRecibosPendientes> recs = obtenImpagados(bean.getOpera().getIdOper(), detCobros.getCobros().getFechaCobro());
//		for (VwRecibosPendientes recibo : recs) {
//			
//			mkPenaCobro(detCobros, bean, recibo);
//			if (bean.getImpPago() > 0) {
//			
//				CobroBean cobro = new CobroBean();
//				cobro.setCobro(llenaCobroPend(bean, detCobros, recibo));
//				
//				if (cobro.getCobro() != null) {
//					
//					if (bean.getRebuild().getReciboPay() == null || cobro.getCobro().getId().getAmortizaciones().getId().getNumeroRecibo() > bean.getRebuild().getReciboPay()) {
//						bean.getRebuild().setReciboPay(cobro.getCobro().getId().getAmortizaciones().getId().getNumeroRecibo());
//					}
//					obtenerTransaccion(bean.getOpera(), cobro, detCobros);
//					bean.getCobros().add(cobro);
//				}
//			}
//		}
//	}
//
//	private void obtenerTransaccion(Operaciones operacion, CobroBean cobro, DetCobros detCobros ) throws FinanMadridException {
//		try {
//			if (OperaStsParams.FALLIDO.equals(operacion.getProspectoOperaciones().getCatStatusOperacion().getCveStatus())) {
//		    	cobro.setIdTran(DataHard.getParamLong("TRANS_FALLIDO"));
//		    } else  {	
//				
//				if (EstatusCartera.VIGENTE.getId().equals(operacion.getFmatfTCatEstatusCartera().getIdEstatusCartera())) {		
//					
//					if (!ExtractUtil.recExige(cobro.getCobro().getId().getAmortizaciones(), detCobros.getCobros().getFechaCobro())) {
//						cobro.setStatus(CobroBean.StatusCobro.VIG_NO_EXIGIBLE);
//					} else {
//						cobro.setStatus(CobroBean.StatusCobro.VIG_EXIGIBLE);
//					}
//					
//				} else if (EstatusCartera.VENCIDO.getId().equals(operacion.getFmatfTCatEstatusCartera().getIdEstatusCartera())) {
//					
//					if (!ExtractUtil.recExige(cobro.getCobro().getId().getAmortizaciones(), detCobros.getCobros().getFechaCobro())) {
//						cobro.setStatus(CobroBean.StatusCobro.VEN_NO_EXIGIBLE);
//					} else {
//						cobro.setStatus(CobroBean.StatusCobro.VEN_EXIGIBLE);
//					}
//				}
//			}
//		} catch (Exception e) {
//			e.printStackTrace();
//			throw new FinanMadridException("Error al obtener la transaccion");
//		}
//		
//	}
//	
//	
//	
//	private void endDebt(PagosBean bean, DetCobros detCobro) {
//		CobroBean cobro = new CobroBean();
//		bean.getRebuild().setAmor(initRedex(bean));
//
//		if (bean.getRebuild().getAmor() != null) {
//
//			LiquidacionManejador handler = new LiquidacionManejador();
//			handler.amorEnd(bean.getRebuild().getAmor(), bean.getFechaEnd()); 
//			bean.getRebuild().getAmor().setFechaInicio(detCobro.getCobros().getFechaCobro());
//			bean.getRebuild().getAmor().setFechaFin(detCobro.getCobros().getFechaCobro());
//			bean.getRebuild().getAmor().setCatTiposAmortizacion(new CatTiposAmortizacion(2L));
//			bean.getRebuild().setPagosDel(bean.getRebuild().getAmor().getId().getNumeroRecibo());
//			cobro.setCobro(cobroRedex(bean, detCobro));
//
//			if (bean.getFullPayed() != null && bean.getFullPayed().equals(bean.getRebuild().getAmor().getId().getNumeroRecibo())) {
//				bean.getRebuild().setEnd(true);
//			}
//			cobro.getCobro().getId().setAmortizaciones(bean.getRebuild().getAmor());
//			cobro.setAmortiza(bean.getRebuild().getAmor());
//
//			if (OperaStsParams.FALLIDO.equals(bean.getOpera().getProspectoOperaciones().getCatStatusOperacion().getCveStatus())) {
//				cobro.setIdTran(DataHard.getParamLong("TRANS_FALLIDO"));
//			} else {
//				cobro.setStatus(CobroBean.StatusCobro.LIQUIDA);
//			}
//
//			bean.getCobros().add(cobro);
//		}
//	}
//
//	
//
//	private void facturar(PagosBean pago) {
//		if (pago.getCobros() != null) {
//			for (CobroBean cobro : pago.getCobros()) {
//				if (cobro.getCobro() == null) {
//					continue;
//				}
//				switch (cobro.getStatus()) {
//				case VIG_NO_EXIGIBLE:
//					if (cobro.getCobro().getId().getAmortizaciones().getCatStatusRecibo().getIdStatusRecibo() == 0) {
//						cobro.setProvision(true);
//						cobro.getCobro().getId().getAmortizaciones().setCatStatusRecibo(new CatStatusRecibo(7L));
//					}
//					break;
//				}
//			}
//		}
//	}
//
//	private void aplicable(Long aplica) throws ContabilidadException {
//		if (aplica == null) {
//			throw new ContabilidadException(ContaTipo.PAGO);
//		}
//		for (Long ap : DataHard.getParamLIds("PAY_TP_APLICA")) {
//			if (ap.intValue() == aplica.intValue()) {
//				return;
//			}
//		}
//		throw new ContabilidadException(ContaTipo.PAGO);
//	}
//
//	/**
//	 * generar los pagos segun el importe recibido
//	 * 
//	 * @param detCobro
//	 * @param bean
//	 * @param usr
//	 */
//	private void obtenPagos(DetCobros detCobro, PagosBean bean, CatUsuarios usr) throws CotizadorException, ContabilidadException, FinanMadridException {
//
//		bean.setAplica(TiposAplicacion.getTipo(detCobro.getCatTipoAplicacionCobro().getIdTipoAplicacionCobro()));
//		aplicable(bean.getAplica().getTipo());
//		
//		if (payConfia(detCobro, bean)) {
//			return;
//		}
//		
//		if (operaForPay(bean.getOpera().getProspectoOperaciones().getCatStatusOperacion().getCveStatus(), DataHard.ST_PAY_CONFIA)) {
//			bean.setCobros(new ArrayList<CobroBean>());
//			throw new ContabilidadException(ContaTipo.PAGO);
//		}
//		
//		if (bean.getOpera().getFechaFirma().after(detCobro.getCobros().getFechaCobro()) || bean.getImpPago() <= 0) {
//			throw new ContabilidadException(ContaTipo.PAGO);
//		}
//
//		// 4;LIQ. TOTAL; 5;LIQ. SINIESTRO; 6;LIQ. REFINAN.;
//		switch (bean.getAplica()) {
//		case LIQ_TOTAL:
//		case LIQ_SINIESTRO:
//		case LIQ_REFINAN:
//			calculaLiquidacion(bean, detCobro);
//
//			// Candado para no permitir la liquidación total si no se cubrio el
//			// monto necesario
//			if (TiposAplicacion.NO_APLICA.getTipo() == bean.getAplica().getTipo()) {
//				return;
//			}
//
//			break;
//		}
//
//		mkPendCobro(detCobro, bean); // pagos pendientes y moratorios
//
//		switch (bean.getAplica()) {
//		case LIQ_TOTAL:
//		case LIQ_SINIESTRO:
//		case LIQ_REFINAN:
//			
//			endDebt(bean, detCobro);			
//			if (bean.getRebuild().getAmor() != null) {				
//				bean.setFullPayed(bean.getRebuild().getAmor().getId().getNumeroRecibo());
//			}
//			if (Parser.round(bean.getImpPago()) > 0) {
//				if (bean.getFullPayed() != null) {
//					bean.setImpagado(0);
//					bean.getCobros().add(cobroByExced(bean, bean.getImpPago(), detCobro, usr));
//				}
//			}
//			return;
//			
//		}
//
//		// sig mensualidad
//		if (bean.getImpPago() > 0) {
//
//			switch (bean.getAplica()) {
//			case ORDINARIO:
//			case RED_PLAZO_ORD:
//			case RED_CUOTA_ORD:
//				payNext(bean, detCobro);
//				break;
//			}
//		}
//
//		// reducciones excedente
//		if (bean.getImpPago() > 0) {
//
//			redex(detCobro, bean, usr);
//			rebuildAmortiza(bean, detCobro);
//
//			if (bean.getRebuild().getAmor() != null) {
//				bean.getRebuild().getAmor().setFechaInicio(detCobro.getCobros().getFechaCobro());
//				bean.getRebuild().getAmor().setFechaFin(detCobro.getCobros().getFechaCobro());
//			}
//			if (Parser.round(bean.getImpPago()) > 0 && bean.getFullPayed() != null) {
//				bean.setImpagado(0);
//				bean.getCobros().add(cobroByExced(bean, bean.getImpPago(), detCobro, usr));
//			}
//		}
//
//	}
//
//	/**
//	 * generar el cobro excedido
//	 * 
//	 * @param pago
//	 * @param monto
//	 * @param detCobro
//	 * @param usr
//	 * @return
//	 */
//	private CobroBean cobroByExced(PagosBean pago, double monto, DetCobros detCobro, CatUsuarios usr) {
//		CobroBean pena = new CobroBean();
//		pago.setImpagado(0);
//		pena.setPena(extraEnd(pago, detCobro, usr));
//		pena.getPena().getId().getPenalizaciones().setAux1(pago.getFullPayed());
//		pena.setStatus(CobroBean.StatusCobro.RECIBO_EXCEDIDO);
//		return pena;
//	}
//
//	/**
//	 * obtener el ultimo pago de la operacion
//	 * 
//	 * @param bean
//	 * @return
//	 */
//	private Long maxPay(PagosBean bean) {
//		Long rec = amorDAO.findEnd(bean.getOpera());
//		if (rec == null) {
//			rec = 0L;
//		}
//		if (bean.getRebuild() == null) {
//			return rec;
//		}
//		for (Amortizaciones amortiza : bean.getRebuild().getPagosDB()) {
//
//			if (amortiza.getId().getNumeroRecibo() > rec) {
//				rec = amortiza.getId().getNumeroRecibo();
//			}
//		}
//		return rec;
//	}
//
//	/**
//	 * Definir el estatus de la operacion
//	 * 
//	 * @param bean
//	 */
//	private void definirEstatusOperacion(PagosBean bean) {
//		if (bean.getFullPayed() != null) {
//			if (bean.getRebuild().isEnd() || bean.getFullPayed().equals(maxPay(bean))) {
//				bean.getOpera().getProspectoOperaciones().setCatStatusOperacion(new CatStatusOperacion(OperaStsParams.LIQUIDADO));
//			}
//		}
//	}
//
//	/**
//	 * estructurar reamortizacion por abono a capital
//	 * 
//	 * @param bean
//	 * @param detCobro
//	 */
//	private void rebuildAmortiza(PagosBean bean, DetCobros detCobro) throws CotizadorException, FinanMadridException {
//		sobreIvaManejador.setCatalogaError(getCatalogaError());
//		sobreIvaManejador.setCatMensaje(getCatMensaje());
//		if (bean.getRebuild().getAmor() == null) {
//			return;
//		}
//		AmortizadorBean amor = sobreIvaManejador.mkAmBean(bean.getOpera().getIdOper(), bean.getRebuild().getReciboPay(), bean.getRebuild().getInsoluto());
//		if (amor == null) {
//			return;
//		}
//		sobreIvaManejador.mkDate(amor, bean.getRebuild().getAmor(), true, 0);
//		sobreIvaManejador.mkExtra(bean.getOpera().getIdOper(), amor, bean.getRebuild().getAmor());
//
//		switch (bean.getAplica()) {
//		case RED_CUOTA_DIR:
//		case RED_CUOTA_ORD:
//			sobreIvaManejador.genMensualExtra(amor, false);
//			bean.getOpera().setMensualidad(amor.getMensExt());
//			break;
//		case RED_PLAZO_DIR:
//		case RED_PLAZO_ORD:
//			amor.setMensExt(bean.getRebuild().getMensual());
//			break;
//		}
//		if (bean.getBuildTax() != null) {
//			bean.getBuildTax().setMensualNow(amor.getMensExt());
//		}
//		sobreIvaManejador.mkAmortiza(amor);
//		sobreIvaManejador.mkDate(amor, bean.getRebuild().getAmor(), false, 0);
//
//		switch (bean.getAplica()) {
//		case RED_CUOTA_DIR:
//		case RED_PLAZO_DIR:
//			sobreIvaManejador.fitRate(amor, bean.getRebuild().getAmor(), detCobro);
//			break;
//		}
//		bean.getRebuild().setPagosDB(sobreIvaManejador.mkPaysDB(amor.getPagos(), bean.getRebuild().getAmor().getId().getNumeroRecibo() + 1, bean.getOpera()));
//		bean.getRebuild().setPagosDel(bean.getRebuild().getReciboPay());
//	}
//
//	/**
//	 * crear el objeto de amortizacion con el abono a capital
//	 * 
//	 * @param pago
//	 * @return
//	 */
//	private Amortizaciones initRedex(PagosBean pago) {
//		pago.getRebuild().setMensual(0.0);
//		Amortizaciones pass = sobreIvaManejador.initRedex(pago.getFullPayed(), pago.getOpera());
//		if (pass != null) {
//			pago.getRebuild().setReciboPay(pass.getId().getNumeroRecibo());	
//		}
//		return pass;
//	}
//
//	private void redex(DetCobros detCobro, PagosBean bean, CatUsuarios usr)  throws FinanMadridException {
//		bean.getRebuild().setAmor(initRedex(bean));
//		
//		if (bean.getRebuild().getAmor() != null) {
//			bean.getRebuild().setMensual(bean.getOpera().getMensualidad());
//			if (bean.getRebuild().getAmor().getInsoluto() < bean.getImpPago()) {
//				bean.setImpagado(bean.getRebuild().getAmor().getInsoluto());
//				CobroBean pena = new CobroBean();
//				pena.setPena(extraEnd(bean, detCobro, usr));
//				if (pena.getPena() != null) {
//					pena.getPena().getId().getPenalizaciones().setAux1(bean.getRebuild().getAmor().getId().getNumeroRecibo());
//					pena.setStatus(CobroBean.StatusCobro.PENALIZA_REC);
//					bean.getCobros().add(pena);
//				}
//			}
//			bean.getRebuild().getAmor().setAmortizacion(bean.getImpPago());
//			bean.getRebuild().getAmor().setInteres(0.0D);
//			bean.getRebuild().getAmor().setIva(0.0D);
//			bean.getRebuild().getAmor().setExtra(0.0D);
//			bean.getRebuild().getAmor().setComisionApertura(0.0D);
//			bean.getRebuild().getAmor().setComisionCedida(0.0D);
//			bean.getRebuild().getAmor().setCatTiposAmortizacion(new CatTiposAmortizacion(2L));
//			commonRedex(bean, detCobro);
//		}
//	}
//
//	private CobrosAmortizacion cobroRedex(PagosBean bean, DetCobros detCobros) {
//		CobrosAmortizacion cobro = new CobrosAmortizacion();
//		cobro.setAmortizacion(verificaSolvencia(bean.getRebuild().getAmor().getAmortizacion(), bean));
//		cobro.setInteres(verificaSolvencia(bean.getRebuild().getAmor().getInteres(), bean));
//		cobro.setIva(verificaSolvencia(bean.getRebuild().getAmor().getIva(), bean));
//		cobroCommon(cobro, detCobros, bean.getRebuild().getAmor().getId().getNumeroRecibo(), bean);
//		cobro.getId().getAmortizaciones().setCatStatusRecibo(new CatStatusRecibo(0L));
//		return cobro;
//	}
//
//	private void commonRedex(PagosBean bean, DetCobros detCobros) throws FinanMadridException {
//		CobroBean cobro = new CobroBean();
//		cobro.setCobro(cobroRedex(bean, detCobros));
//		obtenerTransaccion(bean.getOpera(), cobro, detCobros);
//		bean.getRebuild().setInsoluto(bean.getRebuild().getAmor().getInsoluto() - bean.getRebuild().getAmor().getAmortizacion());
//		bean.getCobros().add(cobro);
//	}
//
//	/**
//	 * cobros ordinarios genera pago de la amortizacion corriente
//	 * 
//	 * @param pago
//	 * @param detCobros
//	 */
//	private void payNext(PagosBean pago, DetCobros detCobros) throws ContabilidadException, FinanMadridException {
//		sobreIvaManejador.setCatalogaError(getCatalogaError());
//		sobreIvaManejador.setCatMensaje(getCatMensaje());
//		Amortizaciones vige = sobreIvaManejador.amortizaVigenteAt(pago.getOpera(), pago.getFullPayed(), detCobros.getCobros().getFechaCobro());
//		
//		if (vige != null) {
//			
//			CobroBean cobro = new CobroBean();
//			cobro.setCobro(llenaCobroNext(pago, detCobros, vige));
//			obtenerTransaccion(pago.getOpera(), cobro, detCobros);
//			pago.getCobros().add(cobro);
//			pago.getRebuild().setVence(vige.getFechaInicio());
//			pago.getRebuild().setReciboPay(vige.getId().getNumeroRecibo());
//		}
//	}
//	
//	private CobrosAmortizacion llenaCobroNext(PagosBean pago, DetCobros detCobros, Amortizaciones amor) throws ContabilidadException {
//		CobrosAmortizacion cobro = new CobrosAmortizacion();
//		try {
//			cobro.setIva(verificaSolvencia(amor.getIva(), pago));
//			cobro.setInteres(verificaSolvencia(amor.getInteres(), pago));
//			cobro.setAmortizacion(verificaSolvencia(amor.getAmortizacion() + amor.getExtra(), pago));
//			cobroCommon(cobro, detCobros, amor.getId().getNumeroRecibo(), pago);
//			return cobro;
//		} catch (Exception e) {
//			catalogaError(e);
//			e.printStackTrace();
//			throw new ContabilidadException(ContaTipo.PAGO);
//		}
//	}
//
//	private void cobroCommon(CobrosAmortizacion cobro, DetCobros detCobros, Long recibo, PagosBean pago) {
//		cobro.setId(new CobrosAmortizacionId());
//		cobro.getId().setAmortizaciones(new Amortizaciones());
//		cobro.getId().getAmortizaciones().setId(new AmortizacionesId());
//		cobro.getId().getAmortizaciones().getId().setNumeroRecibo(recibo);
//		cobro.getId().getAmortizaciones().getId().setOperaciones(pago.getOpera());
//		cobro.getId().setAmortizaciones(amorDAO.findById(cobro.getId().getAmortizaciones().getId()));
//		cobro.getId().setDetCobros(detCobros);
//		
//		if (cobroAmortizacion(cobro) == Parser.round(cobro.getId().getAmortizaciones().getAmortizacion() + cobro.getId().getAmortizaciones().getExtra())) {
//			pago.setFullPayed(cobro.getId().getAmortizaciones().getId().getNumeroRecibo());
//		}
//	}
//
//	private double cobroAmortizacion(CobrosAmortizacion cobro) {
//		return Parser.round(cobrosAmortizacionDAO.getAmorByIdAmor(cobro.getId().getAmortizaciones().getId()) + cobro.getAmortizacion());
//	}
//
//	private CobrosAmortizacion llenaCobroPend(PagosBean pago, DetCobros detCobros, VwRecibosPendientes vwRecibosPendientes) throws ContabilidadException {
//		CobrosAmortizacion cobro = new CobrosAmortizacion();
//		try {
//			cobro.setIva(verificaSolvencia(vwRecibosPendientes.getSaldoIva(), pago));
//			cobro.setInteres(verificaSolvencia(vwRecibosPendientes.getSaldoInteres(), pago));
//			cobro.setAmortizacion(verificaSolvencia(vwRecibosPendientes.getSaldoAmortiza(), pago));
//			cobroCommon(cobro, detCobros, vwRecibosPendientes.getId().getNumeroRecibo(), pago);
//			return cobro;
//		} catch (Exception e) {
//			catalogaSiafaErrorParam(e, "msg.error", getClass().getName(), "llenaCobroPend");
//			throw new ContabilidadException(ContaTipo.PAGO);
//		}
//	}
//
//	private double verificaSolvencia(double impDebe, PagosBean bean) {
//		double impPagar = 0;
//		if (bean.getImpPago() > 0 && impDebe > 0) {
//			if (bean.getImpPago() >= impDebe) {
//				impPagar = impDebe;
//			} else {
//				impPagar = bean.getImpPago();
//			}
//			bean.setImpPago(bean.getImpPago() - impDebe);
//		}
//		return impPagar;
//	}
//
//	private Operaciones obtenOperaciones(String referencia) throws ContabilidadException {
//		try {
//			List<Operaciones> lstOpe = operacionesExtDAO.findByReferenciaUnica(referencia);
//			for (Operaciones oper : lstOpe) {
//				return oper;
//			}
//			catalogaSiafaErrorParam(new FinanMadridException(), "msg.error", getClass().getName(), "obtenOperaciones");
//		} catch (Exception e) {
//			catalogaSiafaErrorParam(e, "msg.error", getClass().getName(), "obtenOperaciones");
//			throw new ContabilidadException(ContaTipo.PAGO);
//		}
//		return null;
//	}
//
//	private List<VwRecibosPendientes> obtenImpagados(Long idOper, Date at) {
//		VwRecibosPendientesId reciboPendiente = new VwRecibosPendientesId();
//		reciboPendiente.setIdOper(idOper);
//		return vwRecPendExtDAO.findBy(reciboPendiente, at);
//	}
//
//	private void calculaLiquidacion(PagosBean bean, DetCobros detCobro) {
//		if (bean.getRebuild() == null)
//			bean.setRebuild(new RestructuraBean());
//		LiquidacionManejador handler = new LiquidacionManejador();
//		/*
//		 * Se comento esta linea pues tomaba para la liquidacion total la fecha
//		 * de penalizacion o la fecha de cobro
//		 * bean.setFechaEnd(obtenFechaLiquidar
//		 * (handler.buscaPenalizacion(bean.getOpera(), Parametros.LIQUIDACION,
//		 * detCobro.getCobros().getFechaCobro()),detCobro));
//		 */
//
//		// Para el calculo de la liquidacion total solo se tomara en cuenta la
//		// fecha del cobro
//		bean.setFechaEnd(detCobro.getCobros().getFechaCobro());
//
//		// Calula el monto necesario para hacer la liquidacón total
//		bean.setImpagado(handler.calculaLiquidacion(bean.getOpera(), bean.getFechaEnd()));
//
//		// Si el importe pagado no alcanza para cubrir el monto de la
//		// liquidación no se permite hacer la liquidacion
//		if (Parser.round(bean.getImpagado() - bean.getImpPago()) > 0.01) {
//			bean.setAplica(TiposAplicacion.NO_APLICA); // no enough default mode
//														// payment
//
//			return;
//		}
//	}
//
//	// true if were payed
//	private boolean payConfia(DetCobros detCobros, PagosBean bean) {
//		if (operaForPay(bean.getOpera().getProspectoOperaciones().getCatStatusOperacion().getCveStatus(), DataHard.ST_PAY_CONFIA)) {
//			VwProsVehiculoCotizacion pvc = vwProsVehDAO.findByPOper(bean.getOpera().getProspectoOperaciones().getIdProsOper());
//			List<VariantesConfianza> confias = confiaDAO.findByCot(pvc.getCotizaciones());
//			if (confias != null && confias.size() > 0 && pvc.getCotizaciones() != null) {
//				ConfiaPayBean saldo = saldoConfia(OperacionesManejador.getIva(null, null, pvc.getCotizaciones().getIdCotizacion(), detCobros.getCobros().getFechaCobro()), bean.getOpera());
//				CobroBean confia = new CobroBean();
//				confia.setConfia(new ConfiaPayBean());
//				confia.getConfia().setImporte(verificaSolvencia(saldo.getImporte(), bean));
//				confia.getConfia().setIva(verificaSolvencia(saldo.getIva(), bean));
//				confia.setStatus(CobroBean.StatusCobro.CONFIA);
//				bean.getCobros().add(confia);
//				CobroBean excede = new CobroBean();
//				excede.setMonto(bean.getImpPago());
//				excede.setStatus(CobroBean.StatusCobro.MONTO_EXCEDIDO);
//				bean.getCobros().add(excede);
//				return true;
//			}
//		}
//		return false;
//	}
//
//	private ConfiaPayBean saldoConfia(Double iva, Operaciones oper) {
//
//		// 24030806 iva //51200000 importe
//		VwSaldosContables sconta = scontaDAO.findById(oper.getIdOper());
//		if (sconta == null) {
//			sconta = new VwSaldosContables();
//		}
//		if (sconta.getC51200000() == null) {
//			sconta.setC51200000(0D);
//		}
//		if (sconta.getC24030806() == null) {
//			sconta.setC24030806(0D);
//		}
//		double inves = Parser.mkDouble(Parametros.INVESTIGACION);
//		ConfiaPayBean confia = new ConfiaPayBean();
//		confia.setImporte((inves / (1 + iva)) - sconta.getC51200000());
//		confia.setIva((confia.getImporte() * iva) - sconta.getC24030806());
//		return confia;
//	}
//
//	private CobrosPenalizacion extraEnd(PagosBean bean, DetCobros detCobro, CatUsuarios usr) {
//		double extra = bean.getImpPago() - bean.getImpagado();
//		bean.setImpPago(bean.getImpagado());
//		if (Parser.round(extra) > 0) {
//			CobrosPenalizacion pena = new CobrosPenalizacion();
//			pena.setId(new CobrosPenalizacionId());
//			pena.getId().setDetCobros(detCobro);
//			pena.setImporte(extra / (1 + OperacionesManejador.getIva(bean.getOpera().getIdOper(), null, null, detCobro.getCobros().getFechaCobro())));
//			pena.setIva(pena.getImporte() * OperacionesManejador.getIva(bean.getOpera().getIdOper(), null, null, detCobro.getCobros().getFechaCobro()));
//			pena.getId().setPenalizaciones(new Penalizaciones());
//			PenalizacionesManejador.llenaPenalizacion(pena.getId().getPenalizaciones(), usr.getIdUsuario(), pena.getImporte(), pena.getIva(), 0L);
//			pena.getId().getPenalizaciones().setCatTiposPenalizacion(new CatTiposPenalizacion(3L));
//			pena.getId().getPenalizaciones().setOperaciones(bean.getOpera());
//			return pena;
//		}
//		return null;
//	}
//	
//	public void setPagoStore(PagoStore pagoStore) {
//		this.pagoStore = pagoStore;
//	}
//
//	public void setSobreIvaManejador(SobreIvaManejador sobreIvaManejador) {
//		this.sobreIvaManejador = sobreIvaManejador;
//	}
	
}