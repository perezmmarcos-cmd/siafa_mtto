package finanmadrid.dominio.operaciones;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.fmm.dao.HibernateSessionFactory;
import org.fmm.logger.RegistroTiempos;
import org.fmm.parametros.IndiceParametros;
import org.fmm.parametros.ParametrosSistema;
import org.hibernate.Session;
import org.hibernate.Transaction;

import finanmadrid.beans.activacion.AmortizacionBean;
import finanmadrid.beans.activacion.OperacionBean;
import finanmadrid.beans.apertura.cotizador.CotizadorBean;
import finanmadrid.beans.apertura.solicitud.SolicitudOperacionBean;
import finanmadrid.beans.servicios.CotizacionSeguroVidaVO;
import finanmadrid.comun.dominio.Manejador;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes;
import finanmadrid.dominio.apertura.cotizador.AccesFinanciaManejador;
import finanmadrid.dominio.apertura.solicitud.SolicitudManejador;
import finanmadrid.dominio.bitacora.BitacoraManejador;
import finanmadrid.dominio.consultas.AmortizacionManejador;
import finanmadrid.dominio.seguros.ConstantesSeguros.TipoBroker;
import finanmadrid.dominio.servicios.ServiciosManejadorSeguroVida;
import finanmadrid.exceptions.CotizadorException;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.UserException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.activacion.ActivacionForm;
import finanmadrid.persistencia.DAO.CatIvaDAO;
import finanmadrid.persistencia.DAO.CatStatusOperacionDAO;
import finanmadrid.persistencia.ext.dao.AmortizacionesExtDAO;
import finanmadrid.persistencia.ext.dao.CotizacionesExtDAO;
import finanmadrid.persistencia.ext.dao.FmatfTRefPolizasExtDAO;
import finanmadrid.persistencia.ext.dao.FmatftBitacoraIvaExtDAO;
import finanmadrid.persistencia.ext.dao.OperacionesExtDAO;
import finanmadrid.persistencia.ext.dao.ProspectoOperacionesExtDAO;
import finanmadrid.persistencia.ext.dao.RepresentantesLegalesExtDAO;
import finanmadrid.persistencia.ext.dao.VariantesConfianzaExtDAO;
import finanmadrid.persistencia.ext.dao.VwAjustePagareExtDAO;
import finanmadrid.persistencia.ext.dao.VwOperDiffMensualExtDAO;
import finanmadrid.persistencia.ext.dao.VwProsVehiculoCotizacionExtDAO;
import finanmadrid.persistencia.ext.pojo.AmortizacionesExt;
import finanmadrid.persistencia.ext.pojo.ResidenciaMovtosCotizacionExt;
import finanmadrid.persistencia.pojo.Amortizaciones;
import finanmadrid.persistencia.pojo.CatAccesoriosFinanciados;
import finanmadrid.persistencia.pojo.Cotizaciones;
import finanmadrid.persistencia.pojo.FmatfTCatPropietario;
import finanmadrid.persistencia.pojo.FmatfTRefPolizas;
import finanmadrid.persistencia.pojo.FmatfTRefPolizasId;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.RepresentantesLegales;
import finanmadrid.persistencia.pojo.VariantesConfianza;
import finanmadrid.persistencia.pojo.VwAjustePagare;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;
/**
 * Descontinuada por reingenieria utilizar OperacionManejador 
 * 
 * @author AMARROQUIN
 *
 */
@Deprecated
public class OperacionesManejador extends Manejador  
{
	/**
	 * DAO para el encontrar la relación del prospecto con la cotizacion y vehiculo
	 */
	protected static transient VwProsVehiculoCotizacionExtDAO pvcDAO = new VwProsVehiculoCotizacionExtDAO();
//	private static transient CatParametrosExtDAO cpdao = new CatParametrosExtDAO();
	/**
	 * DAO para el manejo de Operaciones
	 */
	protected static transient OperacionesExtDAO operDAO = new OperacionesExtDAO();
	/**
	 * DAO para el manejo de cotizaciones
	 */
	protected static transient CotizacionesExtDAO cdao = new CotizacionesExtDAO();
	private static transient FmatfTRefPolizasExtDAO rpdao = new FmatfTRefPolizasExtDAO();
	private final transient ProspectoOperacionesExtDAO pOperDAO = new ProspectoOperacionesExtDAO();
	private final transient VariantesConfianzaExtDAO confiaDAO = new VariantesConfianzaExtDAO();
	private final transient AmortizacionesExtDAO amorDAO = new AmortizacionesExtDAO();
	private final transient VwAjustePagareExtDAO vapDAO = new VwAjustePagareExtDAO();
	private final transient RepresentantesLegalesExtDAO repLegalDAO = new RepresentantesLegalesExtDAO();
	private final transient VwOperDiffMensualExtDAO vodmDAO = new VwOperDiffMensualExtDAO();
//	private transient final OperacionesExtDAO operacionesExtDAO = new OperacionesExtDAO();
	
	/**
	 * DAO para el manejo de la Bitacora de IVA
	 */
	protected FmatftBitacoraIvaExtDAO bitIvaDAO = new FmatftBitacoraIvaExtDAO();
	/**
	 * DAO para el manejo del Cat IVA
	 */
	protected CatIvaDAO catIvaDAO = new CatIvaDAO(); 
	

	private volatile static BitacoraManejador bitacoraManejador = null;
	
	public static BitacoraManejador getBitacoraManejador()
	{
		
		if(bitacoraManejador == null)
		{
			synchronized(BitacoraManejador.class)
			{
				if(bitacoraManejador == null)
					bitacoraManejador = new BitacoraManejador();
			}
		}
		return bitacoraManejador;
	}
	public Operaciones getByIdOper(Long idOper){
		return operDAO.findByIdOper(idOper);
	}
	
	/**
	 * Valida referencia, en caso de que se a correcta regresa un objeto OPERACIONES 
	 * 
	 * @param referencia
	 * @return
	 * @throws ValidationException
	 * @throws FinanMadridException
	 */
//	public Operaciones obtenerOperacion(String referencia) throws ValidationException,FinanMadridException {
//		try {
//			if (StringUtils.isNotEmpty(referencia)){
//				throw new ValidationException("error.validacion","Referancia no valida");
//			}
//			List<Operaciones> lstOpe = operacionesExtDAO.findByReferenciaUnica(referencia);
//			if (lstOpe.isEmpty()){
//				throw new ValidationException("error.validacion","La referencia no tiene coincidencias en la BD");
//			}
//			if (lstOpe.size() > 1){
//				throw new ValidationException("error.validacion","La referencia tiene mas de una coincidencia");
//			}
//			return lstOpe.get(0);
//		} catch (ValidationException e) {
//			throw e;
//		} catch (Exception e) {
//			throw new FinanMadridException(e,"error.general","Al obtener operacion por referencia bancaria");
//		}
//	}
	
	public static double getIva(Long idOper, Long idProsOper, Long idCotiza, Date at)
	{
		//TODO: Validar factor IVA
		double iva = .16;
		if(idOper != null)
		{
			Operaciones oper = operDAO.findById(idOper);
			if(oper != null)
				idProsOper = oper.getProspectoOperaciones().getIdProsOper();
		}
		if(idProsOper != null)
		{
			
			/*FmatftBitacoraIvaExtDAO fmatftBitacoraIvaExtDAO = new FmatftBitacoraIvaExtDAO();
			fmatftBitacoraIvaExtDAO.consultaBitacoraIvaXOper();*/
			
			VwProsVehiculoCotizacion pvc = pvcDAO.findByPOper(idProsOper);
			if(pvc != null && pvc.getCotizaciones() != null && pvc.getCotizaciones().getCatIva() != null && 
				pvc.getCotizaciones().getCatIva().getValor() != null)
				iva = pvc.getCotizaciones().getCatIva().getValor();
		}
		if(idCotiza != null)
		{
			Cotizaciones cotiza = cdao.findById(idCotiza);
			if(cotiza != null && cotiza.getCatIva() != null && cotiza.getCatIva().getValor() != null)
				iva = cotiza.getCatIva().getValor();
		}
		return getIva(iva, at);
	}
	
	public static double getIva(double iva, Date at)
	{
		Calendar cat = Calendar.getInstance();
		Calendar civa = Calendar.getInstance();
		
		if(at != null) {
			cat.setTime(at);
		}

		String fechaNewIVA = ParametrosSistema.obtenerValor(IndiceParametros.FECHA_NEW_IVA);
		if(StringUtils.isNotBlank(fechaNewIVA)) {
			civa.setTime(Parser.mkDate(fechaNewIVA));
		}
		
		//TODO: Validar factor IVA
		if(cat.before(civa) && (iva == .11 || iva == .16)) {	
			return iva -.01;
		}
		if(!cat.before(civa) && (iva == .10 || iva == .15))
		{
			return iva +.01;
		}
		return iva;
	}

	/**
	 * genera el monto de la comision especificada
	 * @param oper
	 * @param tp
	 * @return
	 */
//	public Double mkComisionTp(OperacionBean oper, Comisiones comision) //tp: AccesorsParams
//	{
//		try
//		{
//			if(oper.getSol().getOperBean() == null || oper.getSol().getOperBean().getCot().getCot().getIdCotizacion() == null ||
//				oper.getSol().getOperBean().getCot().getCot().getCondicionesTarifa().getComisionPrescriptor() == null)
//				return 0D;	
//		}catch(Exception e){
//			return 0D;
//		}
//		Double com = 0D;
//		switch(comision)
//		{
//			case COM_CEDIDA:
//				com = oper.getSol().getOperBean().getCot().getCot().getCondicionesTarifa().getComisionPrescriptor();
//				break;
//			case COM_APER:
//				com = (1 + getIva(null,null,oper.getSol().getOperBean().getCot().getCot().getIdCotizacion(),null)) * 
//				oper.getSol().getOperBean().getCot().getCot().getCondicionesTarifa().getComisionApertura();
//				break;
//		}
//
//		for(ResidenciaMovtosCotizacionExt movto : oper.getSol().getOperBean().getAccs())
//		{
//			try{
//				if(movto.getRsMovtoCot().getId().getCatOpcionesAccesorios().getCatAccesoriosFinanciados().getIdAccesorioFinanciado().intValue() != 
//					AperturaConstantes.AccesoriosFinanciados.AUTO.getIdAcc().intValue())
//				{
//					continue;
//				}
//			} catch(Exception e){ continue; }
//			return Parser.round(movto.getRsMovtoCot().getMonto() * com / 100);
//		}
//		return 0D;
//	}
	public void startMensual(Operaciones oper)
	{
		if(oper == null || oper.getProspectoOperaciones() == null)
			return;
		oper.setMensualidad(0D);
		VwProsVehiculoCotizacion pvc = pvcDAO.findByPOper(oper.getProspectoOperaciones().getIdProsOper());
		if(pvc == null)
			return;
		oper.setMensualidad(pvc.getCotizaciones().getMensualidad());
	}
	
	public Operaciones mkOper(Long idProsOper)
	{
		return operDAO.findByIdProsOper(idProsOper);
	}
	
//	public Operaciones mkOper(Object vo)
//	{
//		Operaciones oper = null;
//		if(vo instanceof String)
//		{
//			oper = operDAO.findLContra((String)vo);
//		}
//		if(vo instanceof Long)
//		{
//			oper = operDAO.findById((Long)vo);
//		}
//		return oper;
//	}
	
	public void mkOperConfia(ProspectoOperaciones prosOper, Object usr)
	{
		VwProsVehiculoCotizacion pvc = pvcDAO.findByPOper(prosOper.getIdProsOper());
		List<VariantesConfianza> confias = confiaDAO.findByCot(pvc.getCotizaciones());
		for(VariantesConfianza confia : confias)
		{
			OperacionBean oper = new OperacionBean();
			oper.setOperDB(mkDBOper(prosOper.getIdProsOper()));
			oper.getOperDB().setMensualidad(pvc.getCotizaciones().getMensualidad());
			if(oper.getOperDB() != null)
			{
				storeDB(oper, usr);
				cataloga(prosOper.getIdProsOper() + " confia " + confia.getIdCotizacion());
			}
		}
	}
	
	public Operaciones mkDBOper(Long idProsOper)
	{
		HibernateSessionFactory.getSession().flush();
		Operaciones oper = operDAO.findByIdProsOper(idProsOper);
		if(oper == null)
		{
			oper = new Operaciones();
			oper.setFmatfTCatPropietario(new FmatfTCatPropietario(1L));
			oper.setProspectoOperaciones(pOperDAO.findById(idProsOper));
			if(oper.getProspectoOperaciones() == null)
				return null;
		}
		
		mkContra(oper);
		if(!Parser.isCad(oper.getNumeroContrato()))
			return null;
		mkRefer(oper);
		return oper;
	}
	
	public void storeDB(OperacionBean oper, Object usr)
	{	
		RegistroTiempos tiempo = new RegistroTiempos("ACTIVACIONES_ACTIVA","GUARDAR");
		tiempo.start();
		storeDB(oper, null, null,usr,null);
		tiempo.detener();
		tiempo.imprimir();
	}
	
	/**
	 * carga el objeto con los datos de la operacion y la solicitud
	 * @param bean objeto de operacion
	 * @param idProsOper solicitud
	 */
	protected void mkOpera(OperacionBean bean, Long idProsOper)
	{
		if(idProsOper == null)
			return;
		HibernateSessionFactory.getSession().flush();
		HibernateSessionFactory.getSession().clear();
		bean.setProsOper(pOperDAO.findById(idProsOper));
		if(bean.getProsOper() == null)
			return;
		bean.setSol(new SolicitudOperacionBean());
		bean.getSol().setIdProsOper(idProsOper);
		SolicitudManejador solMan = new SolicitudManejador();
		solMan.setCatalogaError(getCatalogaError());
		solMan.setCatMensaje(getCatMensaje());
		solMan.mkSolOpera(bean.getSol());
		mkRepLegal(bean);
		bean.setAmor(new AmortizacionBean());
		bean.setOperDB(mkOper(idProsOper));
		if(bean.getOperDB() == null)
			return;
		bean.getAmor().setAmortiza(amorDAO.findByOper(bean.getOperDB()));
		mkOperData(bean);
		AmortizacionManejador handler = new AmortizacionManejador();
		handler.setCatalogaError(catError);
		handler.setCatMensaje(catMensaje);
//		bean.setCat(mkCatOp(bean.getSol().getOperBean().getMontoFinan(), handler.findAmortizaOper(bean.getOperDB().getIdOper()), bean.getOperDB().getIdOper()));

	}
	private void mkRepLegal(OperacionBean bean)
	{
		RepresentantesLegales repLegal = new RepresentantesLegales();
		repLegal.setActivo("S");
		bean.setRepLegal(repLegalDAO.findBy(repLegal));
	}

	private void mkOperData(OperacionBean oper)
	{
		mkPagare(oper);
		oper.setMensuales(vodmDAO.findByProperty("id.operaciones.idOper", oper.getOperDB().getIdOper()));
	}

	private void mkPagare(OperacionBean oper) 
	{
		List<Amortizaciones> lstAmortiza = amorDAO.findByProperty("id.operaciones.idOper", oper.getOperDB().getIdOper());
		oper.setPagare(0);
		for (Amortizaciones amortiza : lstAmortiza)
		{
			oper.setPagare(oper.getPagare() + (new AmortizacionesExt(amortiza)).getPagoMensual());
		}
		oper.setPagare(Parser.round(oper.getPagare())); //contiene la suma del la tabla anterior
	}	

	/**
	 * almacena la operacion  
	 * @param oper bean de operacion
	 * @param prosOper solicitud
	 * @param st status final para la operacion exitosa
	 * @param usr usuario responsable
	 */
	public void storeDB(OperacionBean oper, ProspectoOperaciones prosOper, Long st, Object usr, ActivacionForm bean)
	{	
		boolean fix = false;
		if(prosOper != null && st != null)
		{
			CatStatusOperacionDAO stOperDAO = new CatStatusOperacionDAO();
			prosOper.setCatStatusOperacion(stOperDAO.findById(st));
		}
		if(oper == null)
			return;
		Session session = HibernateSessionFactory.getSession();
		session.flush();
		session.clear();
		Transaction tx = session.beginTransaction();
		try
		{	
			amorDAO.deleteSince(oper.getOperDB(), 0L);
			operDAO.attachDirty(oper.getOperDB());
			session.flush();
			List<Amortizaciones> amors = oper.getAmor().getAmortiza();
//			double ppa = 0;
			for(Amortizaciones amor : amors) { 
				amorDAO.attachDirty(amor);
//				ppa += amor.getAmortizacion() + amor.getExtra() + amor.getInteres() + amor.getIva();
			}
			
//			FmatfTPpa fmatfTPpa = new FmatfTPpa(oper.getOperDB().getIdOper(), oper.getOperDB(), oper.getOperDB().getNumeroContrato(), ppa);			
//			operDAO.attachDirtyPpa(fmatfTPpa);
			
			for(FmatfTRefPolizas ref : oper.getSol().getOperBean().getRefsProveedor())
			{
				rpdao.attachDirty(ref);
			}
			session.flush();
			if(prosOper != null && st!=null && oper.isMoral()) //morales cambian status sin seguro de vida
				getBitacoraManejador().logEstatusSolicitud(usr, prosOper);
			//pOperDAO.attachDirty(prosOper,usr);

			tx.commit();
			if(prosOper != null && st!=null && oper.isMoral())
				catalogaSiafaMsgParam("msg.save");
			fix = true;
		}catch(Exception e){
			tx.rollback();
			catalogaSiafaErrorParam(e);
			session.clear();
		} finally{
			session.close();
			if(fix)
			{
				fixAmortizaDB(oper.getOperDB());
				if(st!=null && !oper.isMoral())// clientes morales no emiten poliza
				{
					if(emisionSeguroVida(oper))
					{
						saveVida(oper, prosOper, usr,bean);
					}else{
						catalogaSiafaErrorParam(new UserException("1","ERROR DE SERVICIO WEB EMISION VIDA"));
					}
				}
			}
		}
	}

	private void saveVida(OperacionBean oper, ProspectoOperaciones prosOper, Object usr, ActivacionForm bean)
	{
		Session session = HibernateSessionFactory.getSession();
		session.flush();
		session.clear();
		Transaction tx = session.beginTransaction();
		try
		{	
			if(prosOper != null)
				getBitacoraManejador().logEstatusSolicitud(usr, prosOper);
			//pOperDAO.attachDirty(prosOper, usr);
			

			
			
			for(FmatfTRefPolizas ref : oper.getSol().getOperBean().getRefsProveedor())
			{
				if(!TipoBroker.MAPFRE.getId().equals(prosOper.getFmatfTCatTipoBroker().getIdTipoBroker())){
					ref.setRefPoliza(bean.getPolizaVida());
					ref.getId().setCotizaciones(new Cotizaciones(bean.getIdCotizacion()));
					ref.getId().setCatAccesoriosFinanciados(new CatAccesoriosFinanciados(2L));
				}
				
				rpdao.attachDirty(ref);
			}
			tx.commit();
			catalogaSiafaMsgParam("msg.save");
		}catch(Exception e){
			tx.rollback();
			catalogaSiafaErrorParam(e);
			session.clear();
		} finally{
			session.close();
		}
		
	}
	/**
	 * obtiene la poliza para el seguro de vida 
	 */
	private boolean emisionSeguroVida(OperacionBean bean)
	{
		for(FmatfTRefPolizas ref : bean.getSol().getOperBean().getRefsProveedor())
		{
			if(ref.getId().getCatAccesoriosFinanciados().getIdAccesorioFinanciado().intValue() == AperturaConstantes.AccesoriosFinanciados.SEGURO_VIDA.getIdAcc().intValue())
			{
				cataloga("msg.save");
				return true;
			}
		}
		
		ServiciosManejadorSeguroVida servicios=new ServiciosManejadorSeguroVida();
		AccesFinanciaManejador handler = new AccesFinanciaManejador();
		handler.montoRSegVida(bean.getSol().getOperBean().getAccs());
		ResidenciaMovtosCotizacionExt movto = bean.getSol().getOperBean().getAccTp(AperturaConstantes.AccesoriosFinanciados.SEGURO_VIDA.getIdAcc().intValue());
		if(movto == null || movto.getRsMovtoCot() == null || movto.getRsMovtoCot().getMonto() == null)
		{
			catalogaSiafaErrorParam(new CotizadorException(), "exceptionCotiza", "No Tiene seguro de vida cotizado");
			return false;			
			
		}
		CotizadorBean cotiza= new CotizadorBean();
		cotiza.setSumaAsegurarVida(handler.montoRSegVida(bean.getSol().getOperBean().getAccs()));
		try{
			CotizacionSeguroVidaVO seguroVidaEmi = new CotizacionSeguroVidaVO();
			if(TipoBroker.MAPFRE.getId().equals(new Long(pOperDAO.obtenerTipoIdBroker(bean.getProsOper().getIdProsOper()).intValue()))){
				//seguroVidaEmi = servicios.getEmisionSeguroVida(bean,cotiza,bean.getSol().getOperBean().getCot().getCot().getPlazo());
			}
			
			
			FmatfTRefPolizas poliza=new FmatfTRefPolizas();
			poliza.setId(new FmatfTRefPolizasId(
				bean.getSol().getOperBean().getCot().getCot(), 
				movto.getRsMovtoCot().getId().getCatOpcionesAccesorios().getCatAccesoriosFinanciados()));
			
			if(!TipoBroker.MAPFRE.getId().equals(new Long(pOperDAO.obtenerTipoIdBroker(bean.getProsOper().getIdProsOper()).intValue()))){
				poliza.setRefPoliza(bean.getPolizaVidaBean());
			}else{
				poliza.setRefPoliza(seguroVidaEmi.getPoliza());
			}
			
			
			bean.getSol().getOperBean().getRefsProveedor().add(poliza);
			return true;
		}catch(Exception ce){
			catalogaSiafaErrorParam(ce, "exceptionCotiza", ce.getMessage());
			return false;			
		}
	}

	public void fixAmortizaDB(Operaciones oper)
	{	
		if(oper == null)
			return;
		List<VwAjustePagare> diffs = vapDAO.findByOper(oper);
		List<Amortizaciones> amors = new ArrayList<Amortizaciones>();
		for(VwAjustePagare diff : diffs)
		{
			Amortizaciones amortiza = amorDAO.findById(diff.getId());
			amortiza.setInteres(amortiza.getInteres() - diff.getAjuste());
			amors.add(amortiza);
		}
		Session session = HibernateSessionFactory.getSession();
		session.flush();
		session.clear();
		Transaction tx = session.beginTransaction();
		try
		{
			for(Amortizaciones amor : amors)
				amorDAO.attachDirty(amor);
			session.flush();
			tx.commit();			
		}catch(Exception e){
			tx.rollback();
			catalogaError(e);
			session.clear();
		} finally{
			session.close();	
		}
	}
	
	private static String mkPrex(Long idProsOper)
	{
		AccesoriosManejador manage = new AccesoriosManejador();
		
		VwProsVehiculoCotizacion pvc = pvcDAO.findByPOper(idProsOper);
		if(pvc == null || pvc.getCotizaciones() == null)
			return null;
	    if(manage.mkReestructurado(idProsOper)> 0)
	    	return "004";	    
	    if(manage.mkSubPrime(idProsOper)> 0)
	    	return "005";
		if(manage.mkExtras(pvc.getCotizaciones().getIdCotizacion()).size() > 0)
			return "001";
	    if(manage.mkConfia(pvc.getCotizaciones().getIdCotizacion()))
	    	return "002";
	    if(manage.mkComisionInteres(idProsOper) > 0)
	    	return "003";
		return "000";
	}
	private static String mkSeq(Operaciones oper)
	{
		oper.setIdOper(operDAO.maxId());
		String seq = "000000" + oper.getIdOper().toString();
		return seq.substring(seq.length() - 6);
	}
	public static void mkContra(Operaciones oper)
	{	 
		if(Parser.isCad(oper.getNumeroContrato()))
			return;
		String strYear = Integer.toString(Calendar.getInstance().get(Calendar.YEAR));
		String strMonth = Integer.toString(Calendar.getInstance().get(Calendar.MONTH)+1);
		if(strMonth.length() == 1)
			strMonth = "0" + strMonth;
		String prex = mkPrex(oper.getProspectoOperaciones().getIdProsOper());
		if(prex == null)
			return;
		oper.setNumeroContrato(prex + strYear.substring(strYear.length()-2) + 
			strMonth + mkSeq(oper));
	}
	
	public static void mkRefer(Operaciones oper)
	{
		if(Parser.isCad(oper.getReferenciaUnica()))
			return;
		int dVerif[] = {2,1,2,1,2,1,2,1,2,1,2,1,2};
		int pos = 0;
		int dCor = 0;
		int sum = 0;
		String contra = "000" + oper.getNumeroContrato().substring(3);
		while(pos < contra.length()) //v_posicion <= v_longitud loop
		{
			dCor = Integer.parseInt(contra.substring(pos, pos + 1)) * dVerif[pos]; 
			
			if (dCor > 9) 
				dCor = (dCor / 10) + (dCor % 10); 
			
			sum = sum + dCor; 
			pos++;
		}
		sum = sum % 10;
		if(sum != 0)
		{
			sum = 10 - sum;
		}
		oper.setReferenciaUnica(contra + sum);
	}
	
	public void mkPoliza(Operaciones oper)
	{
		String poliza = "";
		oper.setPoliza(poliza);
	}
	
	
}
