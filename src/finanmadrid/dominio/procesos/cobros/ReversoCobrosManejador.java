package finanmadrid.dominio.procesos.cobros;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.beans.procesos.cobros.ReversoCobrosBean;
import finanmadrid.comun.dominio.Manejador;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.forms.procesos.cobros.ReversoCobrosForm;
import finanmadrid.persistencia.ext.dao.OperacionesExtDAO;
import finanmadrid.persistencia.ext.dao.VwCobrosAplicadosExtExtDAO;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.VwCobrosAplicadosExt;
import finanmadrid.persistencia.pojo.VwCobrosAplicadosExtId;

public class ReversoCobrosManejador extends Manejador {

//	private ReversoStore reversoStore;
//	private ReversosManejador reversosManejador;
//	private GenerarContables contableManejador = new GenerarContables();

	private transient OperacionesExtDAO operacionesExtDAO = new OperacionesExtDAO();
//	private transient VwMontoFinanciadoDAO vwMontoFinanciadoExtDAO = new VwMontoFinanciadoDAO();
	private transient VwCobrosAplicadosExtExtDAO vwCobrosApExtExtDAO = new VwCobrosAplicadosExtExtDAO();
//	private transient VwFacturadosImpagadosExtDAO vwFacturadosImpagadosExtDAO = new VwFacturadosImpagadosExtDAO();
//	private transient AsientosContablesExtDAO asientosContablesExtDAO = new AsientosContablesExtDAO();
//	private transient AmortizacionesExtDAO amortExtDAO = new AmortizacionesExtDAO();
//
//	
//
//	public void reversar(ReversoCobrosForm forma) {
//		reversosManejador.setCatalogaError(getCatalogaError());
//		reversosManejador.setCatMensaje(getCatMensaje());
//
//		if (Parser.isCad(forma.getOpReverso())) {
//			Operaciones opera = operacionesExtDAO.findById(Parser.mkLong(forma.getIdOper()));
//			if ("Facturacion".equals(forma.getOpReverso())) {
//				reverFacturacion(opera, Parser.mkLong(forma.getIdReverso()), forma.getUser());
//			} else if ("Cobros".equals(forma.getOpReverso())) {
//				reverCobros(Parser.mkLong(forma.getIdReverso()), forma.getRadTemporal(), forma.getUser());
//			} else if ("Alta".equals(forma.getOpReverso())) {
//				reverAlta(opera, forma.getUser());
//			}
//		}
//	}
//	
//	
//	private void reverFacturacion(Operaciones opera, Long recRever, CatUsuarios usr) {
//		Amortizaciones amort = amortExtDAO.getRecibo(opera.getIdOper(), recRever);
//		amort.setCatStatusRecibo(new CatStatusRecibo());
//		amort.getCatStatusRecibo().setIdStatusRecibo(Parametros.SIN_FACTURAR);
//		Amortizaciones amortiza = null;
//		if (recRever != null) {
//			amortiza = amortExtDAO.getRecibo(opera.getIdOper(), recRever);
//		}
//		ReversoBean reverBean = context(opera, Parametros.REVER_FACT, amortiza);
//		reverBean.setUsr(usr);
//		try {
//			reversoStore.saveDB(reverBean, amortiza);
//		} catch (Exception e) {
//			catalogaSiafaErrorParam(e, "msgErr.rever");
//		}
//	}
//
//	private void reverCobros(Long recRever, String rtemp, CatUsuarios user) {
//		if (reversosManejador.mkRever(recRever, rtemp.equals("S") ? true : false, user)) {
//			catalogaSiafaMsgParam("msg.rever");
//		}
//	}
//
//	private void reverAlta(Operaciones opera, CatUsuarios usr) {
//		opera.getProspectoOperaciones().setCatStatusOperacion(new CatStatusOperacion());
//		opera.getProspectoOperaciones().getCatStatusOperacion().setCveStatus(OperaStsParams.ANULADO);
//		ReversoBean reverBean = context(opera, Parametros.REVER_ALTA, null);
//		reverBean.setUsr(usr);
//		try {
//			reversoStore.saveDB(reverBean, null);
//		} catch (Exception e) {
//			catalogaSiafaErrorParam(e, "msgErr.rever");
//		}
//	}
//
//
//	private ReversoBean context(Operaciones oper, String trans, Amortizaciones amortiza) {
//
//		Long rec = null;
//		if (amortiza != null && amortiza.getId() != null && amortiza.getId().getNumeroRecibo() != null) {
//			rec = amortiza.getId().getNumeroRecibo();
//		}
//		ReversoBean reverBean = llenaReversoBean(oper, rec, trans);
//		contableManejador.creaContabilidad(reverBean, null);
//		if (reverBean.getConta() == null) {
//			return null;
//		}
//		reversosManejador.revNatura(reverBean, reverBean.getConta());
//		return reverBean;
//	}
//
	public void cargarLstCobros(ReversoCobrosForm form) {
		Operaciones opera = operacionesExtDAO.findById(form.getIdOper());
		if (opera != null) {
			List<VwCobrosAplicadosExt> lstAOpera = lstAplicadosOpera(opera.getIdOper());
//			List<VwFacturadosImpagados> lstFOpera = lstFacturadosOpera(opera.getIdOper()); // Lista de facturados
			form.setLstDatosRever(new ArrayList<ReversoCobrosBean>());
//			llenaFacturados(form, lstFOpera);
			llenaCobros(form, lstAOpera);
//			llenaAlta(form, opera, vwMontoFinanciadoExtDAO.findById(opera.getProspectoOperaciones().getIdProsOper()));
			if (form.getLstDatosRever() != null && form.getLstDatosRever().size() > 0) {
				form.setOpReverso(((ReversoCobrosBean) form.getLstDatosRever().get(0)).getDescTipo());
				if (form.getOpReverso().equals("Cobros")) {
					form.setIdReverso(((ReversoCobrosBean) form.getLstDatosRever().get(0)).getIdDetCobros());
					form.setImporte(((ReversoCobrosBean) form.getLstDatosRever().get(0)).getImpPagado());
				} else if (form.getOpReverso().equals("Facturacion")) {
					form.setIdReverso(((ReversoCobrosBean) form.getLstDatosRever().get(0)).getNumeroRecibo());
				} else if (form.getOpReverso().equals("Alta")) {
					form.setImporte(((ReversoCobrosBean) form.getLstDatosRever().get(0)).getSaldoInsoluto());
				}
			}
		}
	}
//
	private List<VwCobrosAplicadosExt> lstAplicadosOpera(Long idOper) {
		VwCobrosAplicadosExt vwCobrosAplicadosExt = new VwCobrosAplicadosExt();
		vwCobrosAplicadosExt.setId(new VwCobrosAplicadosExtId());
		vwCobrosAplicadosExt.getId().setIdOper(idOper);
		try {
			return vwCobrosApExtExtDAO.findDesc(vwCobrosAplicadosExt, null, null);
		} catch (Exception e) {
			return new ArrayList<VwCobrosAplicadosExt>();
		}
	}
//
//	private List<VwFacturadosImpagados> lstFacturadosOpera(Long idOper) {
//		VwFacturadosImpagados vwFacturadosImpagados = new VwFacturadosImpagados();
//		vwFacturadosImpagados.setId(new VwFacturadosImpagadosId());
//		vwFacturadosImpagados.getId().setIdOper(idOper);
//		return vwFacturadosImpagadosExtDAO.find(vwFacturadosImpagados);
//	}
//
//	private void llenaFacturados(ReversoCobrosForm forma, List<VwFacturadosImpagados> lstFOpera) {
//		if (lstFOpera != null) {
//			for (VwFacturadosImpagados fact : lstFOpera) {
//				
//				forma.getLstDatosRever().add(new ReversoCobrosBean(forma.getIdOper().toString(), "--", "Facturacion", fact.getId().getNumeroRecibo().toString(), Parser.shDate(fact.getFechaVencimiento()), "-----", "-----", "-----", "-----", "-----", "-----", "-----", "-----", "-----", "-----"));
//			}
//		}
//	}
//
//	private void llenaAlta(ReversoCobrosForm form, Operaciones oper, VwMontoFinanciado monto) {
//		form.getLstDatosRever().add(new ReversoCobrosBean(form.getIdOper().toString(), "--", "Alta", "-----", "-----", "-----", "-----", "-----", "-----", "-----", "-----", "-----", "-----", Parser.shDate(oper.getFechaFirma()), Parser.toFmtMoneda(monto.getMonto())));
//	}

	private void llenaCobros(ReversoCobrosForm forma, List<VwCobrosAplicadosExt> lstAOpera) {
		if (lstAOpera != null) {
			for (VwCobrosAplicadosExt cobro : lstAOpera) {
				System.out.println(cobro.getId().getNumeroRecibo());
				forma.getLstDatosRever().add(
						new ReversoCobrosBean(forma.getIdOper().toString(), cobro.getId().getIdDetCobro().toString(), "Cobros", cobro.getId().getNumeroRecibo().toString(), Parser.shDate(cobro.getFechaExigibilidad()), "-----", "-----", "-----", Parser.shDate(cobro.getFechaCobro()), Parser
								.strPonComas(cobro.getImpCobro().toString()), Parser.toFmtMoneda(cobro.getImporteNominal() + cobro.getTotalMoratorio()), cobro.getDescTipoAplicacion(), cobro.getBanco(), "-----", "-----"));
			}
		}
	}
//
//	private ReversoBean llenaReversoBean(Operaciones oper, Long recibo, String strTrans) {
//		ReversoBean reversoBean = new ReversoBean();
//		reversoBean.setOpera(oper);
//		reversoBean.setAsiensSrc(asientosContablesExtDAO.find(llenaAsiento(oper, recibo), obtenIdsTransacciones(strTrans)));
//		return reversoBean;
//	}
//
//	private AsientosContables llenaAsiento(Operaciones oper, Long recibo) {
//		AsientosContables asiento = new AsientosContables();
//		if (oper != null) {
//			asiento.setOperaciones(oper);
//		}
//		asiento.setNumeroRecibo(recibo);
//		return asiento;
//	}
//
//	private List<Long> obtenIdsTransacciones(String strTrans) {
//		String[] idsTrans = strTrans.split(",");
//		List<Long> lstTrans = new ArrayList<Long>();
//		for (String idTran : idsTrans) {
//			lstTrans.add(Parser.mkLong(idTran));
//		}
//		return lstTrans;
//	}
//
//	public void setReversoStore(ReversoStore reversoStore) {
//		this.reversoStore = reversoStore;
//	}
//
//	public void setReversosManejador(ReversosManejador reversosManejador) {
//		this.reversosManejador = reversosManejador;
//	}

}
