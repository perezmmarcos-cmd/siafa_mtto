package finanmadrid.dominio.activacion;

import java.util.List;

import finanmadrid.beans.activacion.OperacionBean;
import finanmadrid.comun.dominio.Mensajes;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.operaciones.OperacionesManejador;
import finanmadrid.forms.activacion.ActivacionForm;
import finanmadrid.persistencia.ext.dao.OperacionesExtDAO;
import finanmadrid.persistencia.ext.dao.ProspectoOperacionesExtDAO;
import finanmadrid.persistencia.ext.dao.ProspectosFisicosExtDAO;
import finanmadrid.persistencia.ext.dao.VwMenuActivaExtDAO;
import finanmadrid.persistencia.ext.pojo.ResidenciaMovtosCotizacionExt;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.VwMenuActiva;

public abstract class BaseActivacionManejador extends OperacionesManejador implements ActivacionBaseService
{
	protected final transient ProspectoOperacionesExtDAO pOperDAO = new ProspectoOperacionesExtDAO();
	protected final transient VwMenuActivaExtDAO vwMenActDAO = new VwMenuActivaExtDAO();
	protected final transient OperacionesExtDAO odao = new OperacionesExtDAO();
	protected final transient ProspectosFisicosExtDAO proFisExDAO = new ProspectosFisicosExtDAO();

	/* (non-Javadoc)
	 * @see finanmadrid.dominio.activacion.ActivacionBaseService#mkBean(finanmadrid.forms.activacion.ActivacionForm, java.lang.String)
	 */
	public void mkBean(ActivacionForm bean, String sts)
	{
		if(!Parser.isCad(bean.getIdProsOper()))
			return;
		VwMenuActiva act = new VwMenuActiva();
		if(Parser.isCad(bean.getIdProsOper()))
			act.setIdProsOper(Parser.mkLong(bean.getIdProsOper()));
		if(Parser.isCad(bean.getTxtNombre()))
			act.setNombre(bean.getTxtNombre());
		if(Parser.isCad(bean.getTxtPaterno()))
			act.setPaterno(bean.getTxtPaterno());
		if(Parser.isCad(bean.getTxtMaterno()))
			act.setMaterno(bean.getTxtMaterno());
			
		for(VwMenuActiva menAct : (List<VwMenuActiva>)vwMenActDAO.findByEdo(act,sts, bean.getOper().getDatos())) {
			bean.setIdProsOper(menAct.getIdProsOper().toString());
			
			bean.setTxtNombre(menAct.getNombre());
			bean.setTxtPaterno(menAct.getPaterno());
			bean.setTxtMaterno(menAct.getMaterno());
			if (menAct.getOperaciones()!=null && Parser.isCad(menAct.getOperaciones().getNumeroContrato()))
				bean.setTxtContrato(menAct.getOperaciones().getNumeroContrato());
		}
	 // Rev. ------------------------->
	 //*** Código para validación del seguro ***
	 // ---- Obtiene el tipo de Seguro
		
		List<ResidenciaMovtosCotizacionExt> lstAccesorios = bean.getOper().getSol().getOperBean().getAccs();
		
		for (ResidenciaMovtosCotizacionExt elemento : lstAccesorios) {
			if (elemento.getRsMovtoCot().getId().getCatOpcionesAccesorios().getIdOpcionAccesorio().equals(3L)) {
				bean.setTipoSeguro("1"); // Seguro Mapfre
			}
			if (elemento.getRsMovtoCot().getId().getCatOpcionesAccesorios().getIdOpcionAccesorio().equals(8L)) {
				bean.setTipoSeguro("2"); // Seguro otra compañia
			}

		}

		OperacionesExtDAO operDAO = new OperacionesExtDAO();
		Operaciones oper = operDAO.findByIdProsOper(Parser.mkLong(bean.getIdProsOper()));
		if(oper!=null)
		  if(oper.getPoliza()!=null && oper.getPoliza()!="0")
		     bean.setPolizaSeguro(oper.getPoliza());
		  else 
		    bean.setPolizaSeguro("");
    // Rev.	<-------------------------
	}
	
	/* (non-Javadoc)
	 * @see finanmadrid.dominio.activacion.ActivacionBaseService#center(finanmadrid.forms.activacion.ActivacionForm)
	 */
	@Override
	public void center(ActivacionForm bean) throws Exception {
		if (bean.getOp() != null) {
			// operations from selection module
			if (Mensajes.messages.getMessage("Accion.find").equals(bean.getOp())) {
				bean.setLisOperaActBean(mkListOperAct(bean));
			}
		}
		
		mkBean(bean, null);
		bean.setOp("");
	}

	private List<VwMenuActiva> mkListOperAct(ActivacionForm bean) {
		VwMenuActiva act = new VwMenuActiva();
		if(Parser.isCad(bean.getTxtNombre())){
			act.setNombre(bean.getTxtNombre());
		}
		if(Parser.isCad(bean.getTxtPaterno())) {
			act.setPaterno(bean.getTxtPaterno());
		}
		if(Parser.isCad(bean.getTxtMaterno())) {
			act.setMaterno(bean.getTxtMaterno());
		}
		if(Parser.isCad(bean.getIdProsOper())) {
			act.setIdProsOper(Parser.mkLong(bean.getIdProsOper()));
		}
			
		return vwMenActDAO.findBy(act, bean.getOper().getDatos());
	}
	//validaciones mapfre fechas 
//	protected void validPrint(ActivacionForm bean) throws FinanMadridException {
//		if (!valFecSign(Parser.mkDate(bean.getFecFirma()))) {
//			throw new FinanMadridException("msg.fechaErr");
//		}
//		if (!valDataCar(bean.getOper())) {
//			throw new FinanMadridException("error.noVData");
//		}
//	}
	
	/* (non-Javadoc)
	 * @see finanmadrid.dominio.activacion.ActivacionBaseService#isValidSt(finanmadrid.persistencia.pojo.ProspectoOperaciones, java.lang.Long[])
	 */
	public boolean isValidSt(ProspectoOperaciones pros, Long st[]) {
		if (pros == null)
			return false;
		for (int i = 0; pros != null && i < st.length; i++) {
			if (pros.getCatStatusOperacion().getCveStatus().equals(st[i]))
				return true;
		}
		return false;
	}

//	protected String mkAmortiza(OperacionBean oper) throws CotizadorException {
//		AmortizadorBean bean = new AmortizadorBean();
//		AmortizadorManejador manage = new AmortizadorManejador();
//		try {
//			oper.getAmor().setAmortiza(manage.mkAmortiza(bean, oper.getOperDB(), oper.getSol().getOperBean().getCot().getCot(), oper.getFinan(0)));
//			oper.getOperDB().setComisionCedida(mkComisionTp(oper, Comisiones.COM_CEDIDA));
//			manage.mkAmorComisionTp(oper.getAmor().getAmortiza(), oper.getOperDB().getComisionCedida(), Comisiones.COM_CEDIDA, oper.getOperDB());
//			manage.mkAmorComisionTp(oper.getAmor().getAmortiza(), mkComisionTp(oper, Comisiones.COM_APER), Comisiones.COM_APER, oper.getOperDB());
//			return "";
//		} catch (CotizadorException e) {
//			throw e;
//		}
//
//	}

	protected boolean valDataCar(OperacionBean oper)
	{
		if(!Parser.isCad(oper.getSol().getOperBean().getVehi().getSerie()) || !Parser.isCad(oper.getSol().getOperBean().getVehi().getNumMotor()))
			return false;
		return true;
	}

	/* (non-Javadoc)
	 * @see finanmadrid.dominio.activacion.ActivacionBaseService#getStrSts(java.lang.Long[])
	 */
	public String getStrSts(Long sts[])
	{
		String str = "";
		for(int i=0;i<sts.length;i++)
			str += sts[i] + ",";
		return str.substring(0, str.length()-1);
	}
	

	/* (non-Javadoc)
	 * @see finanmadrid.dominio.activacion.ActivacionBaseService#mkOpera(finanmadrid.forms.activacion.ActivacionForm)
	 */
	@SuppressWarnings("deprecation")
	public void mkOpera(ActivacionForm bean)
	{
		mkOpera(bean.getOper(),Parser.mkLong(bean.getIdProsOper()));
	}
	
	/* (non-Javadoc)
	 * @see finanmadrid.dominio.activacion.ActivacionBaseService#mkOpera(java.lang.Long)
	 */
	public OperacionBean mkOpera(Long idOper)
	{
		if(idOper == null)
			return null;
		OperacionBean bean = new OperacionBean();
		bean.setOperDB(odao.findById(idOper));
		if(bean == null || bean.getOperDB() == null || bean.getOperDB().getProspectoOperaciones() == null || 
			bean.getOperDB().getProspectoOperaciones().getIdProsOper() == null)
			return null;
		mkOpera(bean, bean.getOperDB().getProspectoOperaciones().getIdProsOper());
		return bean;
	}
}
