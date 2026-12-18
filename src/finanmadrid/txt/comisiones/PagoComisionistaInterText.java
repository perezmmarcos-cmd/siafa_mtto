package finanmadrid.txt.comisiones;


public class PagoComisionistaInterText extends PagoComisionistaText {
	private static final long serialVersionUID = 1L;

//	public ActionForward generarReporte(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
//		BaseForm baseForm = (BaseForm) form;
//		ComisionManejador handler = new ComisionManejador();
//		response.setContentType("text/plain");
//		response.setHeader("Content-Disposition", "attachment;filename= PagoComisionistaInter.txt");
//		try {
//			Logger.log(Logger.INFO, PagoComisionistaInterText.class.getName() + " user: " + request.getSession().getAttribute("user"));
//
//			Date dini = (Date) request.getSession().getAttribute("val1");
//			Date dfin = (Date) request.getSession().getAttribute("val2");
//
//			List<VwPagoComisiones> pagos = handler.rptPayComision(DataHard.INTERBANCARIO, dini, dfin);
//			PrintWriter out = response.getWriter();
//			for (VwPagoComisiones pago : pagos) {
//				if (pago != null) {
//					out.println(register(pago));
//				}
//			}
//			out.close();
//			baseForm.setForward(null);
//		} catch (Exception e) {
//			ActionErrors errores = new ActionErrors();
//			errores.add(ActionErrors.GLOBAL_MESSAGE, new ActionMessage("error.general"));
//			baseForm.setForward("PRNTERROR");
//		}
//		return mapping.findForward(baseForm.getForward());
//	}
//
//	private String register(VwPagoComisiones pago) {
//		StringBuilder registro = new StringBuilder();
//		registro.append(DataHard.getParamStr("PAGO_PROV_FINAN"));
//		registro.append(Parser.lpad(getNumCuenta(pago), ' ', 18));
//		registro.append(getCveBanco(pago));
//		registro.append(Parser.lpad(Parser.toInt(getImportePago(pago)) + "", '0', 13));
//		registro.append(".");
//		registro.append(Parser.rpad(Parser.getDecimal(getImportePago(pago)) + "", '0', 2));
//		registro.append(Parser.strQuitaCarac(Parser.fitSubstring("OP" + getContrato(pago) + Decora.getFullName(pago.getVwClientesProspecto()), 30)));
//		registro.append("40");
//		return registro.toString();
//	}
//
//	private String getCveBanco(VwPagoComisiones pago) {
//		if (pago.getPagoComisiones() == null || pago.getPagoComisiones().getRelComisionistaOperaciones() == null || pago.getPagoComisiones().getRelComisionistaOperaciones().getId() == null || pago.getPagoComisiones().getRelComisionistaOperaciones().getId().getCatComisionistas() == null
//				|| pago.getPagoComisiones().getRelComisionistaOperaciones().getId().getCatComisionistas().getCatBancos() == null || pago.getPagoComisiones().getRelComisionistaOperaciones().getId().getCatComisionistas().getCatBancos().getCveBanco() == null)
//			return "";
//		return pago.getPagoComisiones().getRelComisionistaOperaciones().getId().getCatComisionistas().getCatBancos().getCveBanco();
//	}

}