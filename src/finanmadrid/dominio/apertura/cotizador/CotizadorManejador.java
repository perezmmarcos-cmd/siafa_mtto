package finanmadrid.dominio.apertura.cotizador;


import java.io.Serializable;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.dao.HibernateSessionFactory;
import org.fmm.parametros.IndiceParametros;
import org.fmm.parametros.ParametrosSistema;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.Transaction;

import finanmadrid.beans.activacion.OperacionBean;
import finanmadrid.beans.amortizador.AmortizadorBean;
import finanmadrid.beans.amortizador.PagoBean;
import finanmadrid.beans.apertura.cotizador.AccesorioFinanciableBean;
import finanmadrid.beans.apertura.cotizador.CotizadorBean;
import finanmadrid.beans.apertura.cotizador.MovtoBean;
import finanmadrid.beans.apertura.cotizador.VariantesConfianzaBean;
import finanmadrid.beans.apertura.cotizador.VariantesExtraBean;
import finanmadrid.beans.apertura.solicitud.SolicitudOperacionBean;
import finanmadrid.beans.servicios.CotizacionSeguroVidaVO;
import finanmadrid.beans.solicitud.AccVehiculable;
import finanmadrid.beans.solicitud.AccesorioBean;
import finanmadrid.beans.solicitud.FacturaBean;
import finanmadrid.beans.solicitud.Mailable;
import finanmadrid.bo.VO.ValueObject;
import finanmadrid.comun.dominio.Mensajes;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.AperturaConstantes.AccesoriosFinanciados;
import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.AperturaConstantes.TipoAccesorio;
import finanmadrid.constantes.AperturaConstantes.TipoFinanciamiento;
import finanmadrid.constantes.AperturaConstantes.TipoPolizaCotizador;
import finanmadrid.constantes.SiafaConstantes.FormaLiquidacion;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.amortizador.AmortizadorManejador;
import finanmadrid.dominio.apertura.AccessManejador;
import finanmadrid.dominio.apertura.solicitud.SolicitudManejador;
import finanmadrid.dominio.operaciones.AccesoriosFinanManejador;
import finanmadrid.dominio.operaciones.OperacionesManejador;
import finanmadrid.dominio.procesos.cobros.Parametros;
import finanmadrid.dominio.seguros.ConstantesSeguros.TipoBroker;
import finanmadrid.dominio.servicios.ServiciosManejador;
import finanmadrid.dominio.servicios.ServiciosManejadorSeguroVida;
import finanmadrid.exceptions.CotizadorException;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.forms.apertura.cotizador.CotizadorForm;
import finanmadrid.persistencia.DAO.CatIvaDAO;
import finanmadrid.persistencia.DAO.FisicasDAO;
import finanmadrid.persistencia.DAO.ProspectoDAO;
import finanmadrid.persistencia.DAO.ProspectoOperacionesDAO;
import finanmadrid.persistencia.DAO.ProspectosFisicosDAO;
import finanmadrid.persistencia.DAO.ResidenciaMovtosCotizacionDAO;
import finanmadrid.persistencia.DAO.VwMontoFinanciadoDAO;
import finanmadrid.persistencia.DAO.VwProsVehiculoCotizacionDAO;
import finanmadrid.persistencia.ext.dao.CatBancosExtDAO;
import finanmadrid.persistencia.ext.dao.CatTarifasExtDAO;
import finanmadrid.persistencia.ext.dao.CatTiposCuentaExtDAO;
import finanmadrid.persistencia.ext.dao.CatVariantesExtDAO;
import finanmadrid.persistencia.ext.dao.CotizacionesExtDAO;
import finanmadrid.persistencia.ext.dao.FactorSeguroVidaExtDAO;
import finanmadrid.persistencia.ext.dao.FmatfTCuentaTerceroExtDAO;
import finanmadrid.persistencia.ext.dao.OperacionesExtDAO;
import finanmadrid.persistencia.ext.dao.PlazosMaximosExtDAO;
import finanmadrid.persistencia.ext.dao.ProspectoExtDAO;
import finanmadrid.persistencia.ext.dao.ProspectoOperacionesExtDAO;
import finanmadrid.persistencia.ext.dao.RelTarifaVarianteExtDAO;
import finanmadrid.persistencia.ext.dao.SqlProveedoresPagoExtDAO;
import finanmadrid.persistencia.ext.dao.VariantesConfianzaExtDAO;
import finanmadrid.persistencia.ext.dao.VariantesExtraExtDAO;
import finanmadrid.persistencia.ext.dao.VwClientesProspectoExtDAO;
import finanmadrid.persistencia.ext.dao.VwProsVehiculoCotizacionExtDAO;
import finanmadrid.persistencia.ext.pojo.VehiculosExt;
import finanmadrid.persistencia.pojo.CatAccesoriosFinanciados;
import finanmadrid.persistencia.pojo.CatBancos;
import finanmadrid.persistencia.pojo.CatIva;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatTiposCuenta;
import finanmadrid.persistencia.pojo.CatTiposMoneda;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.Cotizaciones;
import finanmadrid.persistencia.pojo.FactorSeguroVida;
import finanmadrid.persistencia.pojo.Fisicas;
import finanmadrid.persistencia.pojo.FmatfTBitComisionInteres;
import finanmadrid.persistencia.pojo.FmatfTCatEstatusCtatercero;
import finanmadrid.persistencia.pojo.FmatfTCatTiposCartera;
import finanmadrid.persistencia.pojo.FmatfTCuentaTercero;
import finanmadrid.persistencia.pojo.FmatfTTipoFinanciamiento;
import finanmadrid.persistencia.pojo.FmatftMensualidadNivelada;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.PlazosMaximos;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.ProspectosFisicos;
import finanmadrid.persistencia.pojo.ResidenciaMovtosCotizacion;
import finanmadrid.persistencia.pojo.SqlProveedoresPago;
import finanmadrid.persistencia.pojo.VariantesConfianza;
import finanmadrid.persistencia.pojo.VariantesExtra;
import finanmadrid.persistencia.pojo.VariantesExtraId;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.pojo.VwMontoFinanciado;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;
import finanmadrid.persistencia.pojo.seguros.FmatfTCatTipoBroker;
import finanmadrid.persistencia.pojo.seguros.FmatfTCatTipoPoliza;
import finanmadrid.persistencia.pojo.tarifas.CatTarifas;
import finanmadrid.persistencia.pojo.tarifas.CatVariantes;
import finanmadrid.persistencia.pojo.tarifas.CondicionesTarifa;
import finanmadrid.persistencia.pojo.tarifas.RelTarifaVariante;
import finanmadrid.persistencia.pojo.tarifas.RelTarifaVarianteId;

@SuppressWarnings("deprecation")
public class CotizadorManejador extends AccesFinanciaManejador implements Serializable {
	private static final long serialVersionUID = 1L;
	
	private static Log log = LogFactory.getLog(AccesoriosFinanManejador.class);
	
	
	private transient final CatTiposCuentaExtDAO catTiposCuentaDAO = new CatTiposCuentaExtDAO();
	private transient final SqlProveedoresPagoExtDAO sppdao = new SqlProveedoresPagoExtDAO();
	protected transient RelTarifaVarianteExtDAO relTVDAO = new RelTarifaVarianteExtDAO();
	private transient VwProsVehiculoCotizacionExtDAO vpvcDAO = new VwProsVehiculoCotizacionExtDAO();
	private transient VariantesConfianzaExtDAO confiaDAO = new VariantesConfianzaExtDAO();
	private transient VwClientesProspectoExtDAO vcpDAO = new VwClientesProspectoExtDAO();
	private transient FactorSeguroVidaExtDAO facVidaDAO = new FactorSeguroVidaExtDAO();
	private transient VariantesExtraExtDAO extraDAO = new VariantesExtraExtDAO();
	private transient CatVariantesExtDAO catVariaDAO = new CatVariantesExtDAO();
	private transient CotizacionesExtDAO cotDAO = new CotizacionesExtDAO();
	private transient ProspectoExtDAO prosDAO = new ProspectoExtDAO();
	private transient CatBancosExtDAO bankDAO = new CatBancosExtDAO();
	private transient CatIvaDAO ivaDAO = new CatIvaDAO();
	private transient CatTarifasExtDAO catTarifasDAO = new CatTarifasExtDAO();
	private transient ProspectoOperacionesExtDAO prospectoOperacionesExtDAO = new ProspectoOperacionesExtDAO();
	private transient ProspectosFisicosDAO prospectosFisicosDAO  = new ProspectosFisicosDAO();
//	private transient CatParametrosExtDAO catParametrosExtDAO = new CatParametrosExtDAO();
	private transient FmatfTCuentaTerceroExtDAO fmatfTCuentaTerceroExtDAO = new FmatfTCuentaTerceroExtDAO(); 
	private transient OperacionesExtDAO operacionesExtDAO = new OperacionesExtDAO();

	
//	private CatManejador catManejador = new CatManejador();
	
	private AmortizadorManejador amortizadorManejador = new AmortizadorManejador();
	private SolicitudManejador solicitudManejador = new SolicitudManejador();
	private ServiciosManejadorSeguroVida service = new ServiciosManejadorSeguroVida();
	private ServiciosManejador serviciosManejador = new ServiciosManejador();
//	private DatosVehiculoManejador carHand = new DatosVehiculoManejador();
	private AccessManejador accessManejador = new AccessManejador();
	protected transient ResidenciaMovtosCotizacionDAO residenciaMovtosCotizacionDAO = new ResidenciaMovtosCotizacionDAO();	
	protected transient VwProsVehiculoCotizacionDAO vwProsVehiculoCotizacionDAO = new VwProsVehiculoCotizacionDAO();	
	// IVA CERO
	private FisicasDAO fisicasDAO = new FisicasDAO();
	private ProspectoOperacionesDAO prospectoOperaciones = new ProspectoOperacionesDAO();
	
	public ProspectoOperaciones obtenerTipoPoliza(Long idProsOper){
		return prospectoOperaciones.findById(idProsOper);
	}
	
	@SuppressWarnings({ "unchecked" })
	private void obtenerEstatusSegurosFinanciados(ValueObject object) {
		
		CotizadorForm forma = (CotizadorForm) object;

		if(prosDAO.obtenerCotizacionActiva(new Long(forma.getIdProsOper())) != null){
			
			List<ResidenciaMovtosCotizacion> liquidacionList = residenciaMovtosCotizacionDAO.findByProperty("id.cotizaciones.idCotizacion", prosDAO.obtenerCotizacionActiva(new Long(forma.getIdProsOper())).longValue());

			for (ResidenciaMovtosCotizacion elemento : liquidacionList) {

				if (AccesoriosFinanciados.SEGURO_VIDA.getIdAcc().equals(elemento.getId().getCatOpcionesAccesorios().getIdOpcionAccesorio())) {
					if (FormaLiquidacion.FINANCIADO.getId().equals(elemento.getCatFormaLiquidacion().getIdFormaLiquidacion())) {
						forma.getCotiza().getAccFinan(1).setFinan("S");
					} else {
						forma.getCotiza().getAccFinan(1).setFinan("N");
					}
				}
				if (AccesoriosFinanciados.SEGURO_AUTO.getIdAcc().equals(elemento.getId().getCatOpcionesAccesorios().getIdOpcionAccesorio())) {
					if (FormaLiquidacion.FINANCIADO.getId().equals(elemento.getCatFormaLiquidacion().getIdFormaLiquidacion())) {
						forma.getCotiza().getAccFinan(2).setFinan("S");
					} else {
						forma.getCotiza().getAccFinan(2).setFinan("N");
					}
				}
			}
		
	}
	}

	public void guardarTercero(ValueObject object){
		CotizadorForm bean = (CotizadorForm) object;
		bean.initCotiza();
		if (bean.getProspectoOperacion() == null)
			return;
		VwProsVehiculoCotizacion pvc = vpvcDAO.findByPOper(bean.getProspectoOperacion().getIdProsOper());
		FmatfTCuentaTercero ct = new FmatfTCuentaTercero();
		FmatfTCatEstatusCtatercero ect = new FmatfTCatEstatusCtatercero();
		ect.setIdEstatusCtatercero(1L);
		ct.setFmatfTCatEstatusCtatercero(ect);
		ct.setFechaEnvio(new Date());
		ct.setCotizaciones(pvc.getCotizaciones());
		ct.setIdCuentaTercero(fmatfTCuentaTerceroExtDAO.maxIdGen());
		ct.setNombreTercero(bean.getTxtNombreCuenta());
		ct.setRfcTercero(bean.getTxtRfc());
		ct.setIdBanco(Long.valueOf(bean.getBancos()));
		ct.setCveTipoCuenta(Long.valueOf(bean.getTipoCuenta()));
		ct.setDomiciliado("S");
		ct.setNumCuenta(bean.getNumeroCuenta());
		String param = Mensajes.messages.getMessage("operacion.cuentaTercero");
		saveDBTercero(ct, param);
	}
	
	public boolean buscarTercero(ValueObject object){
		CotizadorForm bean = (CotizadorForm) object;
		bean.initCotiza();
		if (bean.getProspectoOperacion() == null)
			return false;
//		VwProsVehiculoCotizacion pvc = vpvcDAO.findByPOper(bean.getProspectoOperacion().getIdProsOper());
		
		List<FmatfTCuentaTercero> ct = new ArrayList<FmatfTCuentaTercero>();
		ct = (List<FmatfTCuentaTercero>)fmatfTCuentaTerceroExtDAO.findByProperty("cotizaciones.idCotizacion", bean.getCotiza().getCotizaDB().getIdCotizacion());
		if(ct.size() != 0){
			return true;
		}else{
			return false;
		}

	}
	
	public Operaciones buscarOper(Long idProsOper){
		Operaciones op = new Operaciones();
		op = operacionesExtDAO.findByIdProsOper(idProsOper);
		return op;
	}
	
	public void setDomiciliacion(ValueObject object) {
		CotizadorForm bean = (CotizadorForm) object;
		bean.initCotiza();
		if (bean.getProspectoOperacion() == null)
			return;
		VwProsVehiculoCotizacion pvc = vpvcDAO.findByPOper(bean.getProspectoOperacion().getIdProsOper());
		pvc.getCotizaciones().setNumCuenta(bean.getNumeroCuenta());
		Long id = Parser.mkLong(bean.getBancos());
		pvc.getCotizaciones().setCatBancos(null);
		if (id != null)
			pvc.getCotizaciones().setCatBancos(bankDAO.findById(id));
		pvc.getCotizaciones().setDomiciliado(bean.getDomiciliado());
		id = null;
		id = Parser.mkLong(bean.getTipoCuenta());
		pvc.getCotizaciones().setCatTiposCuenta(null);
		if (id != null)
			pvc.getCotizaciones().setCatTiposCuenta(catTiposCuentaDAO.findById(id));
		pvc.getCotizaciones().setDomiciliado("N");
		String param = Mensajes.messages.getMessage("operacion.referenciado");
		if (pvc.getCotizaciones().getCatBancos() != null && pvc.getCotizaciones().getCatTiposCuenta() != null && Parser.isCad(pvc.getCotizaciones().getNumCuenta())) {
			pvc.getCotizaciones().setDomiciliado("S");
			pvc.getCotizaciones().setTitularCuenta(bean.getTxtNombreCuenta());
			pvc.getCotizaciones().setTitularCuenta(bean.getTxtNombreCuenta());
			param = Mensajes.messages.getMessage("operacion.domiciliado");
		}
		saveDB(pvc, param);
	}

	private void findFactura(CotizadorForm bean) {
		bean.getFactura().setPros(mkProspecto(bean, TipoAccesorio.FACTURA, null));
		bean.getFactura().setFacturas(accessManejador.findAccs(bean.getFactura().getPros()));

	}

	private void findProspectoFisico(CotizadorForm bean) {
		if (bean.getIdProsOper() == null || bean.getTipoPersona() == null || bean.getIdPersona() == null)
			return;
		TipoAccesorio tp = null;
		switch (TipoPersona.getTipoPersonaById(Parser.mkLong(bean.getTipoPersona()))) {
		case FISICA:
			tp = TipoAccesorio.PROSPECTO_FISICO;
			break;
		case MORAL:
			tp = TipoAccesorio.PROSPECTOS_MORALES;
			break;
		}
		if (tp == null)
			return;
		String pros[] = mkProspecto(bean, tp, AperturaConstantes.ACTIVO);
		List<AccesorioBean> acces = accessManejador.findAccs(pros);
		for (AccesorioBean acc : acces) {
			if (acc.getVo() instanceof Mailable) {
				bean.setMail(((Mailable) acc.getVo()).getCorreo());
				return;
			}
		}
	}

	private String[] mkProspecto(CotizadorForm bean, TipoAccesorio tp, String st) {
		String pros[] = new String[7];
		pros[0] = bean.getIdProsOper();
		pros[1] = tp.getId();
		pros[2] = Rol.TITULAR.getId();
		pros[3] = bean.getTipoPersona();
		pros[4] = bean.getIdPersona();
		pros[6] = st;
		return pros;
	}

	public void setFacturacion(ValueObject object) {
		CotizadorForm bean = (CotizadorForm) object;
		if (bean.getProspectoOperacion() == null)
			return;
		bean.initFactura();
		findFactura(bean);
		if (!bean.getFactura().getFacturas().isEmpty()) {
			updFactura(bean.getFactura(), bean.getFacturado() != null ? bean.getFacturado() : "N");
		}
		if (bean.getFactura().getFacturas().isEmpty()) {
			initFactura(bean.getFactura(), bean.getFacturado() != null ? bean.getFacturado() : "N");
		}
		saveDB(bean.getFactura(), (bean.getFacturado() != null && bean.getFacturado().equals("S") ? "" : "No ") + Mensajes.messages.getMessage("facturado"));
	}

	private void initFactura(FacturaBean bean, String factura) {
		bean.getPros()[5] = factura.equals("S") ? "1" : "0";
		bean.getPros()[6] = "S";
		bean.setAccFactura(prosDAO.mkProsNull(bean.getPros()));
	}

	private void updFactura(FacturaBean bean, String st) {
		bean.setUpdsFactura(new ArrayList<Query>());
		for (int i = 0; i < bean.getFacturas().size(); i++) {
			bean.getUpdsFactura().add(prosDAO.updFactura(bean.getFacturas().get(i).getMap(), st.equals("S") ? 1L : 0L, i == 0 ? "S" : "N"));
		}
	}

	private void saveDB(FacturaBean bean, String param) {
		Session session = HibernateSessionFactory.getSession();
		Transaction tx = session.beginTransaction();
		try {
			if (bean.getUpdsFactura() != null) {
				for (Query ex : bean.getUpdsFactura()) {
					ex.executeUpdate();
				}
			}
			if (bean.getAccFactura() != null) {
				prosDAO.attachDirty(bean.getAccFactura());
			}
			tx.commit();
			catalogaSiafaMsgParam("msg.svDomFac", param);
		} catch (Exception e) {
			tx.rollback();
			catalogaSiafaErrorParam(e);
		}

	}

	private void saveDB(VwProsVehiculoCotizacion pvc, String param) {
		Session session = HibernateSessionFactory.getSession();
		Transaction tx = session.beginTransaction();
		try {
			cotDAO.attachDirty(pvc.getCotizaciones());
			tx.commit();
			catalogaSiafaMsgParam("msg.svDomFac", param);
		} catch (Exception e) {
			tx.rollback();
			catalogaSiafaErrorParam(e);
		}
		session.close();
		oneCotiza(pvc.getIdProsOper());
	}

	private void saveDBTercero(FmatfTCuentaTercero ct, String param) {
		Session session = HibernateSessionFactory.getSession();
		Transaction tx = session.beginTransaction();
		try {
			fmatfTCuentaTerceroExtDAO.attachDirty(ct);
			tx.commit();
			catalogaSiafaMsgParam("msg.svDomFac", param);
		} catch (Exception e) {
			tx.rollback();
			catalogaSiafaErrorParam(e);
		}
		session.close();
		//oneCotiza(pvc.getIdProsOper());
	}
	
	private VwProsVehiculoCotizacion oneCotiza(Long id) {
		if (id == null)
			return null;
		try {
			return vpvcDAO.findByPOper(id);
		} catch (Exception e) {
			/*
			 * VwExtraCotizaExtDAO ecdao = new VwExtraCotizaExtDAO();
			 * List<VwExtraCotiza> ecs = ecdao.findBy(id); if(ecs != null &&
			 * ecs.size() > 0) { for(VwExtraCotiza ec : ecs) { Session session =
			 * HibernateSessionFactory.getSession(); Transaction tx =
			 * session.beginTransaction(); try { prosDAO.updNExtra(ec.getId());
			 * tx.commit(); } catch ( Exception ei ) { tx.rollback();
			 * catalogaError(ei); } session.close(); } return oneCotiza(id); }
			 */
			return null;
		}
	}

	/**
	 * 
	 * @param object
	 */
	public void prexBank(ValueObject object) throws FinanMadridException{
		try {
			CotizadorForm bean = (CotizadorForm) object;
			
			if (!Parser.isCad(bean.getBancos()))
				return;
			String prex = prexBank(Parser.mkLong(bean.getBancos()));
			if (prex == null)
				return;
			bean.setTxtCuenta1(prex.substring(0, 1));
			bean.setTxtCuenta2(prex.substring(1, 2));
			bean.setTxtCuenta3(prex.substring(2, 3));
			bean.setTxtValCuenta1(prex.substring(0, 1));
			bean.setTxtValCuenta2(prex.substring(1, 2));
			bean.setTxtValCuenta3(prex.substring(2, 3));
		} catch (Exception e) {
			throw new FinanMadridException(e);
		}
		
	}

	/**
	 * regresa el prefijo de la cuenta clave de cada banco
	 * 
	 * @param idBank
	 * @return
	 */
	public String prexBank(Long idBank) {
		if (idBank == null)
			return null;
		CatBancos bank = bankDAO.findById(idBank);
		if (bank == null || bank.getCveBanco() == null)
			return null;
		return bank.getCveBanco();
	}

	/**
	 * 
	 * @param monto
	 * @param enga
	 * @return
	 */
	private double cashFPer(double monto, double enga) {
		return Parser.round(monto * enga / 100);
	}

	/**
	 * calcula el engache que tiene que dar un persona
	 * 
	 * @param object
	 */
	public void calEngPer(ValueObject object) throws FinanMadridException {
		try {
			CotizadorForm bean = (CotizadorForm) object;
			bean.initCotiza();
			minEng(bean);
			if (Parser.doubleStr(bean.getImporte()) <= 0 || Parser.doubleStr(bean.getPerEnganche()) <= 0)
				return;
			bean.setImpEnganche(Double.toString(cashFPer(Parser.doubleStr(bean.getImporte()), Parser.doubleStr(bean.getPerEnganche()))));	
		} catch (Exception e) {
			throw new FinanMadridException(e);
		}
		
	}

	/**
	 * 
	 * @param object
	 */
	public void calEngMon(ValueObject object) throws FinanMadridException {
		try {
			CotizadorForm bean = (CotizadorForm) object;
			if (Parser.doubleStr(bean.getImporte()) <= 0 || Parser.doubleStr(bean.getImpEnganche()) <= 0)
				return;
			if (Parser.doubleStr(bean.getImporte()) < Parser.doubleStr(bean.getImpEnganche())) {
				catalogaSiafaErrorParam(new CotizadorException(), "errorCotizaEng");
				bean.setImpEnganche("0");
				return;
			}
			double per = 0.0;
			per = Parser.doubleStr(bean.getImpEnganche()) / Parser.doubleStr(bean.getImporte()) * 100;
			per = Parser.round(per);
			bean.setPerEnganche(Double.toString(Parser.round(per)));
			bean.initCotiza();
			minEng(bean);
			
		} catch (Exception e) {
			throw new FinanMadridException(e);
		}
		
	}



	public void mkBeanFactura(ValueObject object) {
		CotizadorForm bean = (CotizadorForm) object;
		bean.setFacturado("Nose");
		if (bean.getProspectoOperacion() == null)
			return;
		bean.initFactura();
		findFactura(bean);
		for (AccesorioBean factura : bean.getFactura().getFacturas()) {
			if (factura.getMap().getStatusActivo().equals("S") && factura.getMap().getId().getIdAccesorio().intValue() == 1) {
				bean.setFacturado("S");
				return;
			} else {
				bean.setFacturado("N");
				return;
			}
		}
	}

	/**
	 * 
	 * @param object
	 */
	public void mkBeanBank(ValueObject object) {
		CotizadorForm bean = (CotizadorForm) object;
		if (bean.getCotiza() == null || bean.getCotiza().getCotizaDB() == null)
			return;
		fillForm(bean);
	}

	/**
	 * 
	 * @param idPO
	 * @return
	 */
	
	public Double mkCotizaPO(Long idPO) {
		VwProsVehiculoCotizacion pvc = oneCotiza(idPO);
		if (pvc == null || pvc.getCotizaciones() == null)
			return 0d;
		VwMontoFinanciadoDAO mfdao = new VwMontoFinanciadoDAO();
		VwMontoFinanciado mf = mfdao.findById(idPO);
		AmortizadorBean bean = new AmortizadorBean();
		bean.setMonFinan(mf.getMonto());
		bean.setPlazo(pvc.getCotizaciones().getPlazo().intValue());
		bean.setMensExt(0);
		bean.setTasa(pvc.getCotizaciones().getCondicionesTarifa().getTasaBase() / 100);
		bean.setIva(OperacionesManejador.getIva(null, null, pvc.getCotizaciones().getIdCotizacion(), null));
		amortizadorManejador.iniInter(bean);
		bean.setPagos(amortizadorManejador.mkExtra(pvc.getCotizaciones()));
		amortizadorManejador.mkVaria(bean);
		try {
			amortizadorManejador.genMensualExtra(bean, true,pvc.getCotizaciones().getPlazoCarencia().intValue(),pvc.getCotizaciones().getComisionInteresTotal()+pvc.getCotizaciones().getComisionIvaTotal());
		} catch (CotizadorException e) {
			catalogaSiafaErrorParam(e, "exceptionCotiza", e.getMessage());
			return 0D;
		}
		return bean.getMensExt();
	}

	public void setContext(CotizadorForm bean) {
//		HibernateSessionFactory.getSession().flush();
//		HibernateSessionFactory.getSession().clear();
		
	    Session session = HibernateSessionFactory.getSession();
	    Transaction tx = session.getTransaction();
	    if (tx != null && tx.isActive()) {
	        session.flush();     // sólo si HAY transacción
	    }
	    session.clear();         // esto sí es seguro
		
		bean.initCotiza();
		if (bean.getProspectoOperacion() == null)
			return;
		findProspectoFisico(bean);
		initCotizaVehDB(oneCotiza(bean.getProspectoOperacion().getIdProsOper()), bean.getCotiza());
	}

	public CotizadorBean setContext(Long idProsOper) {
//		HibernateSessionFactory.getSession().flush();
//		HibernateSessionFactory.getSession().clear();
//		if (idProsOper == null)
//			return null;
		
	    if (idProsOper == null) return null;

	    Session session = HibernateSessionFactory.getSession();
	    Transaction tx = session.getTransaction();
	    if (tx != null && tx.isActive()) {
	        session.flush();      // evita TransactionRequiredException
	    }
	    session.clear();          // seguro sin transacción
		
		CotizadorBean bean = new CotizadorBean();
		initCotizaVehDB(oneCotiza(idProsOper), bean);
		return bean;
	}

	/**
	 * inicializa los valores del vehiculo y cotizacion
	 * 
	 * @param vpvc
	 * @param bean
	 */
	private void initCotizaVehDB(VwProsVehiculoCotizacion vpvc, CotizadorBean bean) {
		if (vpvc == null || vpvc.getVehiculos() == null)
			return;
		bean.setVehi(new VehiculosExt(vpvc.getVehiculos()));
		if (vpvc.getCotizaciones() == null)
			return;
		bean.setCotizaDB(vpvc.getCotizaciones());
		bean.setEnganche(vpvc.getCotizaciones().getEnganche());
		bean.setVehValor(vpvc.getCotizaciones().getValorVehiculo());
		bean.setPlazo(vpvc.getCotizaciones().getPlazo());
	}

	/**
	 * 
	 * @param object
	 */
	public void mkBean(ValueObject object) throws FinanMadridException {
		try {
			CotizadorForm bean = (CotizadorForm) object;
			if(bean.getCotiza().getVehi() != null){
				bean.setTxtUsado(bean.getCotiza().getVehi().getVehi().getUsado());
				bean.setModelo(bean.getCotiza().getVehi().getAnio());
			}
			if (bean.getCotiza().getCotizaDB() == null)
				return;
			fillForm(bean);
			bean.getCotiza().setListAccFinan(mkAccFinan());
			mkRsMovto(bean.getCotiza());
			setCarSupp(bean);
			calEngMon(bean);
			bean.setPagos(mkExtra(bean.getProspectoOperacion().getIdProsOper()));	
		} catch (Exception e) {
			throw new FinanMadridException(e);
		}
		
	}

	public void setCarSupp(CotizadorForm bean) {
		AccesorioFinanciableBean acc = getAccesorioFinanBean(bean.getListAccFinan(), AperturaConstantes.AccesoriosFinanciados.AUTO.getIdAcc().intValue());
		if (acc == null)
			return;
		bean.setProvRfc(acc.getProveedor());
		log.debug("Asigna rfc de la agencia:" + acc.getProveedor() );
		bean.setNomProv(acc.getProveedor());
	}

	/**
	 * inicializa el bean de cotizaciones con los valores de la forma
	 * 
	 * @param bean
	 */
	protected void cpFrmToBean(CotizadorForm bean) {
		bean.initCotiza();
		bean.getCotiza().setTarifa(Parser.mkLong(bean.getTarifas()));
		bean.getCotiza().setPlazo(Parser.mkLong(bean.getMeses()));
		bean.getCotiza().setIva(Parser.mkLong(bean.getIva()));
		bean.getCotiza().setVehValor(Parser.doubleStr(bean.getImporte()));
		bean.getCotiza().setEnganche(Parser.doubleStr(bean.getImpEnganche()));
		bean.getCotiza().setEnganchePer(Parser.doubleStr(bean.getPerEnganche()));
		log.debug("AQUI ASIGNA EL LA AGENCIA DE LA FORMA A EL ACCESORIO 1:"  +bean.getProvRfc() );
		setSuppliers(Parser.mkLong(bean.getProvRfc()), bean.getListAccFinan());
	}

	/**
	 * agregar las llaves de los proveedores para los accesorios financiados de
	 * la operacion
	 * 
	 * @param idAgencia
	 * @param accs
	 */
	private void setSuppliers(Long idAgencia, List<AccesorioFinanciableBean> accs) {
		HashMap<Long, List<AccesorioFinanciableBean>> pgsSuppliers = new HashMap<Long, List<AccesorioFinanciableBean>>();
		List<AccesorioFinanciableBean> pgsSupplier = null;
		if (idAgencia != null) {
			pgsSupplier = new ArrayList<AccesorioFinanciableBean>();
			pgsSupplier.add(getAccesorioFinanBean(accs, AperturaConstantes.AccesoriosFinanciados.AUTO.getIdAcc().intValue()));
			pgsSupplier.add(getAccesorioFinanBean(accs, AperturaConstantes.AccesoriosFinanciados.GARANTIA_EXTENDIDA.getIdAcc().intValue()));
			pgsSupplier.add(getAccesorioFinanBean(accs, AperturaConstantes.AccesoriosFinanciados.ACCESORIOS.getIdAcc().intValue()));
			pgsSuppliers.put(idAgencia, pgsSupplier);
		}

		pgsSupplier = new ArrayList<AccesorioFinanciableBean>();
		pgsSupplier.add(getAccesorioFinanBean(accs, AperturaConstantes.AccesoriosFinanciados.SEGURO_AUTO.getIdAcc().intValue()));
		pgsSupplier.add(getAccesorioFinanBean(accs, AperturaConstantes.AccesoriosFinanciados.SEGURO_VIDA.getIdAcc().intValue()));
		pgsSuppliers.put(590L, pgsSupplier);
		
		pgsSupplier = new ArrayList<AccesorioFinanciableBean>();
		pgsSupplier.add(getAccesorioFinanBean(accs, AperturaConstantes.AccesoriosFinanciados.BENEFICIA.getIdAcc().intValue()));
		pgsSuppliers.put(2007L, pgsSupplier);
		
		pgsSupplier = new ArrayList<AccesorioFinanciableBean>();
		pgsSupplier.add(getAccesorioFinanBean(accs, AperturaConstantes.AccesoriosFinanciados.GARANTIA_ESTETICA.getIdAcc().intValue()));
		pgsSuppliers.put(2012L, pgsSupplier);	
		
		List<CatParametros>  listaProveedores  = provDAO.findByidParam(AperturaConstantes.ID_PROVEEDOR_PLUS_KEY);
		
		if(listaProveedores.size()>0){
			pgsSupplier = new ArrayList<AccesorioFinanciableBean>();
			pgsSupplier.add(getAccesorioFinanBean(accs, AperturaConstantes.AccesoriosFinanciados.PLUS_KEY.getIdAcc().intValue()));
			pgsSuppliers.put(new Long(listaProveedores.get(0).getValor()), pgsSupplier);		
		}
		
		List<CatParametros>  listaProveedoresCero  = provDAO.findByidParam(AperturaConstantes.ID_PROVEEDOR_CERO_DEDUCIBLE);
		
		if(listaProveedoresCero.size()>0){
			pgsSupplier = new ArrayList<AccesorioFinanciableBean>();
			pgsSupplier.add(getAccesorioFinanBean(accs, AperturaConstantes.AccesoriosFinanciados.CERO_DEDUCIBLE.getIdAcc().intValue()));
			pgsSuppliers.put(new Long(listaProveedoresCero.get(0).getValor()), pgsSupplier);		
		}
		
		List<CatParametros>  listaProveedoresLlantaRin = provDAO.findByidParam(AperturaConstantes.ID_PROVEEDOR_LLANTA_RIN);
		
		if(listaProveedoresLlantaRin.size()>0){
			pgsSupplier = new ArrayList<AccesorioFinanciableBean>();
			pgsSupplier.add(getAccesorioFinanBean(accs, AperturaConstantes.AccesoriosFinanciados.LLANTA_RIN.getIdAcc().intValue()));
			pgsSuppliers.put(new Long(listaProveedoresLlantaRin.get(0).getValor()), pgsSupplier);	;	
		}
		
		List<CatParametros>  listaProveedoresFunerario = provDAO.findByidParam(AperturaConstantes.ID_PROVEEDOR_SERV_FUNERARIOS);
		
		if(listaProveedoresFunerario.size()>0){
			pgsSupplier = new ArrayList<AccesorioFinanciableBean>();
			pgsSupplier.add(getAccesorioFinanBean(accs, AperturaConstantes.AccesoriosFinanciados.FUNERARIOS.getIdAcc().intValue()));
			pgsSuppliers.put(new Long(listaProveedoresFunerario.get(0).getValor()), pgsSupplier);	;	
		}	
		List<CatParametros>  listaProveedoresCarCover = provDAO.findByidParam(AperturaConstantes.ID_PROVEEDOR_CAR_COVER);
		
		if(listaProveedoresCarCover.size()>0){
			pgsSupplier = new ArrayList<AccesorioFinanciableBean>();
			pgsSupplier.add(getAccesorioFinanBean(accs, AperturaConstantes.AccesoriosFinanciados.CAR_COVER.getIdAcc().intValue()));
			pgsSuppliers.put(new Long(listaProveedoresCarCover.get(0).getValor()), pgsSupplier);	;	
		}

		for (Long key : pgsSuppliers.keySet()) {
			for (AccesorioFinanciableBean acc : pgsSuppliers.get(key)) {
				if (acc != null)
					acc.setProveedor(key + "");
			}
		}
	}

	/***
	 * metodo pricipal para la relizar la cotizacion de un auto financiamiento
	 * 
	 * @param object
	 * @throws FinanMadridException 
	 */

	public void setCotiza(ValueObject object,Long plazo) throws FinanMadridException {
		CotizadorForm bean = (CotizadorForm) object;
		cpFrmToBean(bean);
		if (bean.getCotiza().getTarifa() == null)
			return;
		try {
			mkObtienePlazos(bean);
			if (!verPlazo(bean.getCotiza())) {
				catalogaSiafaErrorParam(new CotizadorException(), "errorCotizaPlazo",bean.getCotiza().getCotizaDB().getCondicionesTarifa().getCatTarifas().getNombre());
				iniCotiza(object);
				return;
			}
			if (!enableCal(bean.getCotiza()))
				return;
			getCalAcc(bean.getCotiza());
			mkFinan(bean.getCotiza());
			mkComAper(bean.getCotiza());
			cotInsura(bean, 0,plazo); // auto
			
//			CatParametrosExtDAO parametro =  new CatParametrosExtDAO();
			String seguroVidaManualParam = ParametrosSistema.obtenerValor(IndiceParametros.SEGURO_VIDA_MANUAL);
			if(AperturaConstantes.ACTIVO.equals(seguroVidaManualParam)){
				AccesorioFinanciableBean acc = getAccesorioFinanBean(bean.getCotiza().getListAccFinan(), 2);
				acc.setMonto(bean.getCotiza().getAccFinan(1).getMonto());
			}else if(AperturaConstantes.NO_ACTIVO.equals(seguroVidaManualParam)){
				cotInsuraVida(bean,plazo);
			}
			
			mkPagIni(bean.getCotiza());
			mkFinan(bean.getCotiza());
			mkMens(bean);
			chgVaria(bean); // Variante : Persona Fisica , o Moral
			amortizadorManejador.genMensualExtra(bean.getCotiza().getAmortiza(), true,bean.getPlazoCarencia(),
					(bean.getComision()== null ?0 : bean.getComision()) + (bean.getIvaComision()==null ? 0 : bean.getIvaComision())
							);
			mkAmortiza(bean.getCotiza(),0,0.0,0.0);
//			mkAmortiza(bean.getCotiza(),bean.getPlazoCarencia(), bean.getComision(),bean.getIvaComision());
		} catch (CotizadorException e) {
			catalogaSiafaErrorParam(e, "exceptionCotiza", e.getMessage());
			return;
		}
	}

	
	
	public void setCotizaLorant(ValueObject object,Long plazo) throws FinanMadridException {
		CotizadorForm bean = (CotizadorForm) object;
		//si es seguro ext de contado, setea a null,esto se ocupa en mkPagIni(bean.getCotiza());
		if(bean.getSeguroExternoContado()==false)  {
			AccesorioFinanciableBean acc = getAccesorioFinanBean(bean.getListAccFinan(),AperturaConstantes.AccesoriosFinanciados.SEGURO_ESPECIAL.getIdAcc().intValue()) ;
			acc.setFinan(null);
		}
		if(bean.getCotiza().getAmortiza() == null) {
			bean.getCotiza().setAmortiza(new AmortizadorBean());
		}
		
		bean.getCotiza().getAmortiza().setIdProsOper(Parser.mkLong(bean.getIdProsOper()));
		
		if(bean.getImporteSeguroExterno() != null){
			String importeSeguroExternoCadena = "";
			importeSeguroExternoCadena =  bean.getImporteSeguroExterno();
			importeSeguroExternoCadena =  importeSeguroExternoCadena.replace("$", "");
			importeSeguroExternoCadena =  importeSeguroExternoCadena.replace(",", "");
			
			Double importeSeguroExternoDouble = Parser.mkDouble(importeSeguroExternoCadena);
			
			if(importeSeguroExternoDouble > 0.0){
					if(importeSeguroExternoDouble > 0.0 && bean.getSeguroExternoContado() == true){
						bean.getCotiza().getAmortiza().setSeguroExternoActivo(false);
						bean.getCotiza().getAmortiza().setImporteSeguroExternoDoceMeses((importeSeguroExternoDouble==null?0.0:importeSeguroExternoDouble));
						
					}else if(importeSeguroExternoDouble > 0.0 && bean.getSeguroExternoContado() == false){
						bean.getCotiza().getAmortiza().setSeguroExternoActivo(true);
					}
			}
			
		}
		
		//if(bean.isSeguroGratis()){
			if(bean.isSeguroGratis()== true){
				bean.getCotiza().getAmortiza().setSeguroGratisActivo(true);
			}else if(bean.isSeguroGratis() == false){
				bean.getCotiza().getAmortiza().setSeguroGratisActivo(false);
			}
		//}
		
		if(bean.getSeguroContado()  != null){
			if(bean.getSeguroContado() ==true){
				bean.getCotiza().getAmortiza().setSeguroContadoActivo(true);
			}else if(bean.getSeguroContado() == false){
				bean.getCotiza().getAmortiza().setSeguroContadoActivo(false);
			}
		}
		
		bean.getCotiza().getAmortiza().setImporteSeguroVidaDoceMeses(bean.getImporteSeguroVida());
		bean.getCotiza().getAmortiza().setImporteSeguroAutoDoceMeses(bean.getImporteSeguroAuto());
		bean.getCotiza().getAmortiza().setTipoPoliza(bean.getIsTipoSeguro());
		
		if("ACTIVO".equals(bean.getApagarAnualNivelado())) {
			
			if(new Double(0.0).equals(bean.getMontoSubsecuentes()) || bean.getMontoSubsecuentes() == null ) {
				
				if(bean.getIdProsOper() != null || "".equals(bean.getIdProsOper())) {
					FmatftMensualidadNivelada fmatftMensualidadNivelada = vpvcDAO.consultarMensualidadNivelada(Parser.mkLong(bean.getIdProsOper()));
					if(fmatftMensualidadNivelada != null) {
						if(fmatftMensualidadNivelada.getMontoSubsecuentes() != null) {
							bean.getCotiza().getAmortiza().setImporteSeguroAutoDoceMesesSubsecuente(fmatftMensualidadNivelada.getMontoSubsecuentes());
						}
					}
				}
			}			
		}
		//bean.getCotiza().getAmortiza().setImporteSeguroAutoResiduoMesesSubsecuente(0.0);//en generacion de tabla no existe residuo
		
		
		
		cpFrmToBean(bean);
		if (bean.getCotiza().getTarifa() == null)
			return;
		try {
			mkPagIni(bean.getCotiza());
			mkFinan(bean.getCotiza());
			mkMens(bean);
			chgVaria(bean); // Variante : Persona Fisica , o Moral
//			FmatfTRelCarenciaTarifa fmatfTRelCarenciaTarifa = 
//					(FmatfTRelCarenciaTarifa) findUniqueByProperties(FmatfTRelCarenciaTarifa.class, "id.catTarifas.cveTarifa = ? ",bean.getCotiza().getTarifa() );
//				if(fmatfTRelCarenciaTarifa!=null){
//					bean.setPlazo(plazo-fmatfTRelCarenciaTarifa.getId().getFmatfTCatCarenciaPlazo().getIdCarenciaPlazo().intValue());
//					
//				}else{
//					bean.setPlazo(plazo);
//				}
			amortizadorManejador.genMensualExtra(bean.getCotiza().getAmortiza(), true,bean.getPlazoCarencia(),0.0);
			mkAmortiza(bean.getCotiza(),bean.getPlazoCarencia(),0.0,0.0);
		} catch (CotizadorException e) {
			catalogaSiafaErrorParam(e, "exceptionCotiza", e.getMessage());
			return;
		}
	}
	
	
	
	
	
	
	public void guardarCat(Long idProsOper, Double cat) throws FinanMadridException{
		Session session = HibernateSessionFactory.getSession();
		Transaction tx = session.beginTransaction();
		try {
				VwProsVehiculoCotizacion vehiculoCotizacion = vpvcDAO.findByPOper(idProsOper);
				Cotizaciones cotizacion = vehiculoCotizacion.getCotizaciones();
				cotizacion.setCat(cat);;
				cotDAO.attachDirty(cotizacion);
				tx.commit();
		} catch (Exception e) {
			tx.rollback();
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al guardar CAT");
		}
		 finally {
				session.close();	
			}
	}
	public void guardarCat(Long idProsOper, Double cat, Long idCotizacion) throws FinanMadridException{
		Session session = HibernateSessionFactory.getSession();
		Transaction tx = session.beginTransaction();
		try {
				
//			    VwProsVehiculoCotizacion vehiculoCotizacion = vpvcDAO.findByPOper(idProsOper);
				Cotizaciones cotizacion =cotDAO.findById(idCotizacion); 
//					vehiculoCotizacion.getCotizaciones();
				cotizacion.setCat(cat);
				log.debug("CAT CALCULADO EN COTIZACIONES:" + cat.toString());
				cotDAO.attachDirty(cotizacion);
				tx.commit();
		} catch (Exception e) {
			tx.rollback();
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al guardar CAT");
		}
		 finally {
				session.close();	
			}
	}	
	/**
	 * 
	 * @param object
	 */
	public void insertCotiza(ValueObject object) {
		CotizadorForm bean = (CotizadorForm) object;
		bean.initCotiza();
		//busca en prospecto el accesorio vehiculo para el idprosoper
		String acPros[] = new String[7];
		acPros[0] = bean.getIdProsOper();//
		acPros[1] = TipoAccesorio.VEHICULO.getId();//14
		acPros[6] = AperturaConstantes.ACTIVO;//
		List<AccesorioBean> avehs = findAccs(prosDAO.mkProsNull(acPros));/*
																		 * prosDAO.
																		 * findByActAcc
																		 */
		for (int i = 0; avehs != null && i < avehs.size(); i++) {
			AccVehiculable avehi = avehs.get(i);
			acPros[0] = bean.getIdProsOper();//0 idProsOper 
			acPros[1] = TipoAccesorio.COTIZACION.getId();// 1 tipoAccesorio 
			acPros[2] = Rol.VEHICULO.getId();// 8 idRol 
			acPros[3] = avehi.getMap().getId().getCatPersonas().getTipoPersona().toString();// tipo, 3 	 tipoPersona, 1 
																							// persona
			acPros[4] = avehi.getMap().getId().getIdAccesorio().toString();//4 idPersona 
			acPros[5] = null;//5 idAccesorio 
			acPros[6] = AperturaConstantes.ACTIVO;//6 estatus
			List<Prospecto> catProVehs = prosDAO.findByRolEdo(prosDAO.mkProsNull(acPros)); // buscar
																							// cotizaciones
																							// de
																							// ese
																							// vehiculo
			Prospecto proCot = null;
			for (int k = 0; k < catProVehs.size(); k++) {
				proCot = (Prospecto) catProVehs.get(k);
				bean.getCotiza().setCotizaDB(cotDAO.findById(proCot.getId().getIdAccesorio()));
			}
			Prospecto prArCot[] = new Prospecto[2];
			prArCot[0] = proCot;//PROSPECTO COTIZACION
			prArCot[1] = avehi.getMap();//PROSPECTO VEHICULO
			updCot(prArCot, bean);
		}
	}

	/**
	 * 
	 * @param tarifa
	 * @param plazo
	 * @param per
	 * @param veng
	 * @param vcar
	 * @param solve
	 */
	public void minEng(Long tarifa, Long plazo, Double per, Double veng, Double vcar, String solve[]) {
		CondicionesTarifa conTar = mkCondicion(plazo, tarifa);
		if (conTar == null) {
			return;
		}
		if (vcar != null) {
			if (per == null && veng != null) {
				per = veng / vcar * 100;
			} else if (per != null && veng == null) {
				veng = vcar * per / 100;
			}
		}
		if (per == null || conTar.getEnganche() > per) {
			solve[2] = "Enganche minimo: " + conTar.getEnganche();
		}
		if (veng != null) {
			solve[1] = veng.toString();
		}
		if (per != null) {
			solve[0] = per.toString();
		}
	}

	/**
	 * obtiene el minimo engache
	 * 
	 * @param cotBean
	 */
	private void minEng(CotizadorForm bean) {
		CondicionesTarifa conTar = mkCondicion(bean);
		if (conTar == null) {
			return;
		}
		if (conTar.getEnganche() > Parser.doubleStr(bean.getPerEnganche())) {
			bean.setPerEnganche("");
			bean.setImpEnganche("");
			catalogaSiafaErrorParam(new CotizadorException(), "errorCotizaEngMin", conTar.getEnganche() + "");
		}
	}

	private CondicionesTarifa mkCondicion(Long plazo, Long tarifa) {
		if (plazo == null || tarifa == null)
			return null;
		return conTarDAO.findMonth(plazo, tarifa);
	}

	private void iniTarifa(CotizadorBean bean) {
		if (bean.getAmortiza() == null)
			bean.setAmortiza(new AmortizadorBean());
		double solve[] = iniTarifa(bean.getPlazo().intValue(), bean.getTarifa().intValue(), bean.getIva().intValue());
		bean.getAmortiza().setTasa(solve[0]);
		bean.getAmortiza().setIva(solve[1]);
	}

	
	public double[] iniTarifa(int plazo, int tarifa, int iva) {
		double solve[] = new double[3];

		if (plazo <= 0 || tarifa <= 0)
			return solve;
		CondicionesTarifa conTar = conTarDAO.findMonth(new Long(plazo), new Long(tarifa));
		solve[0] = conTar.getTasaBase().doubleValue();
		if (iva > 0)
			solve[1] = OperacionesManejador.getIva((ivaDAO.findById(new Long(iva))).getValor(), null);
		return solve;
	}

	private CondicionesTarifa mkCondicion(CotizadorForm bean) {
		return mkCondicion(Parser.mkLong(bean.getMeses()), Parser.mkLong(bean.getTarifas()));
	}

	protected boolean enableCal(CotizadorBean bean) {
		if (bean.getVehValor() == null || bean.getVehValor() == 0)
			return false;
		return true;
	}

	private void iniPagos(CotizadorBean bean) {
		amortizadorManejador.iniPagos(bean.getPlazo(), bean.getPagos());
	}

	protected void mkAmortiza(CotizadorBean bean, int plazoCarencia, Double comision, Double ivaComision) throws CotizadorException {
		amortizadorManejador.getCatalogaError().setErrores(getCatalogaError().getErrores());
		iniTarifa(bean);
		amortizadorManejador.iniCotiza(bean);
		
		amortizadorManejador.genMensual(bean.getAmortiza(), false,plazoCarencia,(comision+ivaComision));
		if (bean.getAmortiza().getMens() == 0) {
			catalogaSiafaErrorParam(new CotizadorException(), "exceptionCotiza", "No se ha calculado la mensualidad");
			return;
		}
		bean.setMensualidad(Parser.round(bean.getAmortiza().getMens()));
		if (bean.getAmortiza().getMens() > 0) {
			bean.getAmortiza().setPagos(bean.getPagos());
			amortizadorManejador.genMensualExtra(bean.getAmortiza(),plazoCarencia,(comision+ivaComision));
			bean.setMensualidadExtra(Parser.round(bean.getAmortiza().getMensExt()));
			Calendar cal = Calendar.getInstance();
			cal.set(Calendar.DAY_OF_MONTH, 1);
			amortizadorManejador.setDates(bean.getAmortiza(), cal);
			amortizadorManejador.mkAmortiza(bean.getAmortiza());
			bean.setPagos(bean.getAmortiza().getPagos());
		}
		return;
	}

	protected void iniExtra(ValueObject object) {
		CotizadorForm bean = (CotizadorForm) object;
		bean.setExtra("extra");
	}

	protected void iniConfia(ValueObject object) {
		CotizadorForm bean = (CotizadorForm) object;
		bean.setConfia(Parametros.INVESTIGACION);
		if (bean.getConfia() == null || bean.getCotiza().getConfia() == null)
			return;
		if (bean.getCotiza().getConfia().getVar() == null) {
			bean.getCotiza().getConfia().setVar(new VariantesConfianza());
			if (bean.getCotiza().getCotizaDB() != null) {
				bean.getCotiza().getConfia().getVar().setIdCotizacion(bean.getCotiza().getCotizaDB().getIdCotizacion());
			}
		}
		bean.getCotiza().getConfia().getVar().setFechaEmision(new Date());
		bean.getCotiza().getConfia().getVar().setImporteEmision(Parser.mkDouble(Parametros.INVESTIGACION));

		bean.getCotiza().getConfia().setSave(true);
	}

	protected void mkMens(ValueObject object) throws CotizadorException {
		CotizadorForm bean = (CotizadorForm) object;
		amortizadorManejador.getCatalogaError().setErrores(getCatalogaError().getErrores());
		iniTarifa(bean.getCotiza());
		if (bean.getCotiza().getAmortiza() == null)
			bean.getCotiza().setAmortiza(new AmortizadorBean());
		amortizadorManejador.iniCotiza(bean.getCotiza());
		
		if(bean.getCotiza()!=null){
			if(bean.getCotiza().getAmortiza()!=null){
				bean.getCotiza().getAmortiza().setTipoPoliza(bean.getIsTipoSeguro());
			}
			if(!bean.getListAccFinan().isEmpty()){
				for (AccesorioFinanciableBean element : bean.getListAccFinan()) {
					if(AccesoriosFinanciados.SEGURO_VIDA.getIdAcc().equals(element.getCatAccesoriosFinanciados().getIdAccesorioFinanciado())){
						bean.getCotiza().getAmortiza().setImporteSeguroVidaDoceMeses(Parser.mkDouble(element.getMonto()));
					}
					if(AccesoriosFinanciados.SEGURO_AUTO.getIdAcc().equals(element.getCatAccesoriosFinanciados().getIdAccesorioFinanciado())){
						bean.getCotiza().getAmortiza().setImporteSeguroAutoDoceMeses(Parser.mkDouble(element.getMonto()));
					}	
					if(AccesoriosFinanciados.SEGURO_ESPECIAL.getIdAcc().equals(element.getCatAccesoriosFinanciados().getIdAccesorioFinanciado())){
							Double importeSeguroExternoDouble = Parser.mkDouble(element.getMonto());
							if(importeSeguroExternoDouble > 0.0){
								bean.getCotiza().getAmortiza().setSeguroExternoActivo(true);
							}else{
								bean.getCotiza().getAmortiza().setSeguroExternoActivo(false);
							}
					}else{
						bean.getCotiza().getAmortiza().setSeguroExternoActivo(false);
					}	
					
				}
				
//				if("ACTIVO".equals(bean.getApagarAnualNivelado())) {
//					FmatftMensualidadNivelada mensualidadNivelada = vpvcDAO.consultarMensualidadNivelada(Parser.mkLong(bean.getIdProsOper()));
//					if(mensualidadNivelada != null) {
//							bean.getCotiza().getAmortiza().setImporteSeguroAutoDoceMesesSubsecuente((mensualidadNivelada.getMontoSubsecuentes()==null?0.0:mensualidadNivelada.getMontoSubsecuentes()));
//					}
//				}
				
			}
		}
		
//		if(bean.isSeguroGratis() == true){
//			bean.getCotiza().getAmortiza().setSeguroGratisActivo(true);
//		}else if(bean.isSeguroGratis() == false){
//			bean.getCotiza().getAmortiza().setSeguroGratisActivo(false);
//		}	
		
		amortizadorManejador.genMensual(bean.getCotiza().getAmortiza(), false,bean.getPlazoCarencia(),0.0);
//		amortizadorManejador.genMensual(bean.getCotiza().getAmortiza(), false,0,0.0);
		bean.setMensualidad(Double.toString(Parser.round(bean.getCotiza().getAmortiza().getMens())));
		if (bean.getCotiza().getAmortiza().getMens() == 0)
			throw new CotizadorException("errorCotiza");
	}



	public Long[] mkPlazo(Long tarifa, Long plAge) {
		Long range[] = null;
		List<Object[]> plzs = conTarDAO.findRange(tarifa);//Aqui solo se debe tomar el dato de condiciones_tarifa
		for (Object[] plazo : plzs)// int i=0; i< plazo.size(); i++)
		{
			if (plazo[1] == null || plazo[0] == null)
				break;
			range = new Long[2];
			range[0] = (Long) plazo[1];
			//Se asigna el limite superior con el resultado de la consulta a Condiciones_tarifa
			range[1] =  (Long) plazo[0];
			/*
			if (plAge > (Long) plazo[0]) {
				plAge = (Long) plazo[0];
			}
			range[1] = plAge;
			*/
			return range;
		}
		return range;
	}

	protected void iniCotiza(ValueObject object) {
		CotizadorForm bean = (CotizadorForm) object;
		bean.setMeses("");
		bean.setTotalFinanciar("");
	}


	protected boolean verPlazo(CotizadorBean bean) //
	{
		if (bean.getPlazo() == null || bean.getPlazo().intValue() == 0)
			return false;
		// int plazo = Integer.parseInt(bean.getMeses());
		if(bean.getRnPlazo()[0]==null ||bean.getRnPlazo()[1] ==null)
			return false;
		if (bean.getPlazo().intValue() < bean.getRnPlazo()[0] || bean.getPlazo().intValue() > bean.getRnPlazo()[1]) {
			return false;
		}
		iniPagos(bean);
		return true;
	}

	public String mkCotizador(Long plazo, Double importe, Long idProsOper, CatUsuarios user, String seguroAnual) {
		if (plazo == null || importe == null)
			return "0";
		CotizadorBean vo = setContext(idProsOper);
		vo.setVehValor(importe);
		vo.setPlazo(plazo);
		if (vo == null)
			return "0";
		return montoInsCar(vo, user, idProsOper, seguroAnual,plazo);
	}
	//guardar la cotizacion del carro
	protected String montoInsCar(CotizadorForm bean, String seguroAnual, Long plazo) {
		return montoInsCar(bean.getCotiza(), bean.getUser(), bean.getProspectoOperacion() != null ? bean.getProspectoOperacion().getIdProsOper() : null,seguroAnual,plazo);
	}

	private String montoInsCar(CotizadorBean vo, CatUsuarios user, Long idProsOper, String seguroAnual,Long plazo) {
		serviciosManejador.setCatError(getCatError());
		String resp = "0";
		try {
			resp = serviciosManejador.mkCotizador(vo, user, idProsOper,seguroAnual,plazo);
		} catch (NullPointerException e) {
			catalogaError(e);
			catalogaSiafaErrorParam(new CotizadorException(), "errorCotizaDatoSeg");
		} catch (Exception e) {
			catalogaError(e);
			catalogaSiafaErrorParam(new CotizadorException(), "errorCotizaService");
		}

		return resp;
	}

	private CotizacionSeguroVidaVO getInsLife(CotizadorForm bean,Long plazo) {
		return getInsLife(bean.getCotiza(), bean.getProspectoOperacion().getIdProsOper(),plazo);
	}

	private CotizacionSeguroVidaVO getInsLife(CotizadorBean bean, Long idProsOper, Long plazo) {
		if (idProsOper == null)
			return null;
		OperacionBean operacion = new OperacionBean();
		operacion.setSol(new SolicitudOperacionBean());
		operacion.getSol().setIdProsOper(idProsOper);
		solicitudManejador.mkSolOpera(operacion.getSol());
		if (operacion.isMoral())// clientes morales no emiten poliza
		{
			return null;	
		}
		CotizacionSeguroVidaVO cotizaVO = service.getCotizaSeguroVida(operacion, bean, plazo);
		return cotizaVO;
	}

	public String montoInsLife(Double monto, Long idProsOper, Long plazo) {
		CotizadorBean vo = setContext(idProsOper);
		vo.setSumaAsegurarVida(monto);
		vo.setPlazo(plazo);
		CotizacionSeguroVidaVO cotizaWS = getInsLife(vo, idProsOper,plazo);
		if (cotizaWS != null)
			return cotizaWS.getPrimaTotal() + ""; // seguro vida
		return "0";
	}

	/**
	 * metodo que obtiene el seguro de vida
	 * 
	 * @param age
	 * @param monto
	 * @param plazo
	 * @return
	 */
	public String montoInsLife(Long age, Double monto, Long plazo) {
		List<FactorSeguroVida> catVida = facVidaDAO.findByPA(age, plazo);
		for (FactorSeguroVida facVida : catVida) {
			return Double.toString(Parser.round(((monto * facVida.getId().getPtt().doubleValue()) / 1000) + 50));
		}
		return "0";
	}
	
	public Long getIdCotizacion(Long idProsOper) {
		Long idCotizacion;
		VwProsVehiculoCotizacion pvc = vpvcDAO.findByPOper(idProsOper);
		idCotizacion = pvc.getCotizaciones().getIdCotizacion();
		
		return idCotizacion;
	}

	private void mkConfia(CotizadorBean bean) {
		bean.setConfia(new VariantesConfianzaBean());
		bean.getConfia().setSave(false);
		List<VariantesConfianza> catVConfia = confiaDAO.findByCot(bean.getCotizaDB());
		for (VariantesConfianza vc : catVConfia) {
			bean.getConfia().setVar(vc);
			break;
		}
	}

	private void chgVaria(ValueObject object) // initial set
	{
		CotizadorForm bean = (CotizadorForm) object;
		VwClientesProspecto vcp = vcpDAO.findById(bean.getProspectoOperacion().getIdProsOper());
		if (vcp == null || vcp.getTp() == null || vcp.getTp() == 2)
			return;
		if (bean.getCotiza() == null || bean.getCotiza().getVehi() == null || bean.getCotiza().getVehi().getVehi() == null || bean.getCotiza().getVehi().getVehi().getUsado() == null || bean.getCotiza().getVehi().getVehi().getUsado().equals("S"))
			return;
		mkConfia(bean.getCotiza());
		RelTarifaVariante rel = new RelTarifaVariante();
		rel.setId(new RelTarifaVarianteId());
		rel.getId().setCveTarifa(Parser.mkLong(bean.getTarifas()));
		List<RelTarifaVariante> catVar = relTVDAO.findByIdTar(rel);
		for (RelTarifaVariante var : catVar) {
			// RelTarifaVariante var = (RelTarifaVariante) catVar.get(i);
			if (var != null && var.getId() != null && var.getId().getCatVariantes() != null && var.getId().getCatVariantes().getIdVariante() != null) {
				if (var.getId().getCatVariantes().getIdVariante() == 2)
					iniExtra(object);

				if (var.getId().getCatVariantes().getIdVariante() == 1)
					iniConfia(object);
			}
		}
	}

	/**
	 * tipos de planes en finanmadrid (ordinario, plan con fianza y de tipo pagos extraordinarios)
	 * @param object
	 */
	public void chgSetVaria(ValueObject object) throws FinanMadridException {
		try {
			CotizadorForm bean = (CotizadorForm) object;
			if (bean.getCotiza() == null || bean.getCotiza().getTarifa() == null)
				return;
			List<CatVariantes> catVaria = catVariaDAO.findAll();
			RelTarifaVariante rel = new RelTarifaVariante();
			rel.setId(new RelTarifaVarianteId());
			rel.getId().setCveTarifa(bean.getCotiza().getTarifa());
			rel.getId().setCatVariantes(new CatVariantes());
			for (CatVariantes catVar : catVaria) {
				rel.getId().getCatVariantes().setIdVariante(catVar.getIdVariante());
				boolean resp = relTVDAO.findByIdTarVar(rel);
				if (!resp) {
					if (catVar.getIdVariante() == 2) {
						bean.setExtra(null);
						rsExtPay(bean);
					}
					if (catVar.getIdVariante() == 1) {
						bean.setConfia(null);
					}
				}
			}	
		} catch (Exception e) {
			throw new FinanMadridException(e);
		}
		
	}

	public void rsExtPay(ValueObject object) throws FinanMadridException {
		try {
			CotizadorForm bean = (CotizadorForm) object;
			if (bean.getPagos() == null)
				return;
			for (int i = 0; i < bean.getPagos().size(); i++) {
				PagoBean pago = (PagoBean) bean.getPagos().get(i);
				pago.setExtra(0.0);
				bean.getPagos().set(i, pago);
			}
		} catch (Exception e) {
			throw new FinanMadridException(e);
		}
		
	}

	public boolean postValidaCotiza(CotizadorForm bean) {
		List<SqlProveedoresPago> spps = sppdao.findBySol(Parser.mkLong(bean.getIdProsOper()));
		if (spps != null && spps.size() == 0)
			return true;
		catalogaSiafaErrorParam(new CotizadorException(), "errorCotizaSup");
		for (SqlProveedoresPago spp : spps) {
			return rppDAO.noRepeat(spp.getId());
		}
		return false;
	}

	/**
	 * save & load procedures
	 * 
	 * @param object
	 * @return
	 */
	public boolean validaCotiza(ValueObject object) {
		CotizadorForm bean = (CotizadorForm) object;
		bean.initCotiza();
		minEng(bean);
		if (Parser.doubleStr(bean.getMeses()) <= 0 || Parser.doubleStr(bean.getImporte()) <= 0 || Parser.doubleStr(bean.getTotalFinanciar()) <= 0 || Parser.doubleStr(bean.getMensualidad()) <= 0) {
			catalogaSiafaErrorParam(new CotizadorException(), "errorCotiza");
			return false;
		}
		return true;
	}

	public List<PagoBean> mkExtra(Long idProsOper) {
		if (idProsOper == null)
			return new ArrayList<PagoBean>();
		CotizadorBean vo = setContext(idProsOper);
		return amortizadorManejador.mkExtra(vo.getCotizaDB());
	}

	/**
	 * inicializa la forma con los valores de la base
	 * 
	 * @param bean
	 */
	private void fillForm(CotizadorForm bean) {
		if (bean.getCotiza().getCotizaDB().getCatBancos() != null && bean.getCotiza().getCotizaDB().getCatBancos().getIdBanco() != null) {
			bean.setBancos(bean.getCotiza().getCotizaDB().getCatBancos().getIdBanco().toString());
		}
		if (bean.getCotiza().getCotizaDB().getCatTiposCuenta() != null && bean.getCotiza().getCotizaDB().getCatTiposCuenta().getCveTipoCuenta() != null) {
			bean.setTipoCuenta(bean.getCotiza().getCotizaDB().getCatTiposCuenta().getCveTipoCuenta().toString());
		}

		bean.setImpEnganche(bean.getCotiza().getCotizaDB().getEnganche().toString());
		bean.setIva(bean.getCotiza().getCotizaDB().getCatIva().getCveIva().toString());
		bean.setMensualidad(bean.getCotiza().getCotizaDB().getMensualidad().toString());
		bean.setImporte(bean.getCotiza().getCotizaDB().getValorVehiculo().toString());
		bean.setDomiciliado("N");
		if (Parser.isCad(bean.getCotiza().getCotizaDB().getNumCuenta())) {
			bean.setDomiciliado("S");
			String numCta = bean.getCotiza().getCotizaDB().getNumCuenta().trim();
			bean.setTxtCuenta1(numCta.substring(0, 1));
			bean.setTxtCuenta2(numCta.substring(1, 2));
			bean.setTxtCuenta3(numCta.substring(2, 3));
			bean.setTxtCuenta4(numCta.substring(3, 4));
			bean.setTxtCuenta5(numCta.substring(4, 5));
			bean.setTxtCuenta6(numCta.substring(5, 6));
			bean.setTxtCuenta7(numCta.substring(6, 7));
			bean.setTxtCuenta8(numCta.substring(7, 8));
			bean.setTxtCuenta9(numCta.substring(8, 9));
			bean.setTxtCuenta10(numCta.substring(9, 10));
			bean.setTxtCuenta11(numCta.substring(10, 11));
			bean.setTxtCuenta12(numCta.substring(11, 12));
			bean.setTxtCuenta13(numCta.substring(12, 13));
			bean.setTxtCuenta14(numCta.substring(13, 14));
			bean.setTxtCuenta15(numCta.substring(14, 15));
			bean.setTxtCuenta16(numCta.substring(15, 16));
			if (bean.getCotiza().getCotizaDB().getCatTiposCuenta() != null && bean.getCotiza().getCotizaDB().getCatTiposCuenta().getCveTipoCuenta() != null && bean.getCotiza().getCotizaDB().getCatTiposCuenta().getCveTipoCuenta() == 3) {
				bean.setTxtCuenta17(numCta.substring(16, 17));
				bean.setTxtCuenta18(numCta.substring(17, 18));
			}
			if(bean.getTxtNombreCuenta() != null){
				log.debug("Primera vez");
			}else{
				bean.setTxtNombreCuenta(bean.getCotiza().getCotizaDB().getTitularCuenta());
			}

		}
		bean.setMeses(bean.getCotiza().getCotizaDB().getPlazo().toString());
		if (bean.getCotiza().getCotizaDB().getCondicionesTarifa() != null)
			bean.setTarifas(bean.getCotiza().getCotizaDB().getCondicionesTarifa().getCatTarifas().getCveTarifa().toString());
		bean.setVendedor(bean.getCotiza().getCotizaDB().getVendedor());
	}
	
	private void updCot(Prospecto proCot[], CotizadorForm bean) {
//		Session session = HibernateSessionFactory.getSession();
//		Transaction tx = session.beginTransaction();
		try {
			boolean chCot = true;

			if (bean.getCotiza().getCotizaDB() != null) {//VERIFICA SI HAY COTIZACION EXISTENTE
				chCot = changeCot(bean.getCotiza());//si cambio num de accesorios o monto de alguno de los accesorios genera nueva cotizacion
			}
			if (proCot[0] != null && (chCot == true || bean.getIdCotizacionMultiple()!= null ) ) // cotizacion existe y se invalida
			{
				proCot[0].setStatusActivo("N");
//				prosDAO.attachDirty(proCot[0]);
				bean.setProspectoInactive(proCot[0]);
			}
			if (proCot == null || (chCot == true || bean.getIdCotizacionMultiple()!= null )) // se necesita prospecto y cotizacion
			{
				// crear NUEVO prospecto y cotizacion
				bean.getCotiza().setCotizaDB(new Cotizaciones());
				Long idTipoBroker = null;	//OBTIENE EL BROKER A COTIZAR
				idTipoBroker = prospectoOperacionesExtDAO.obtenerTipoIdBroker(new Long(bean.getIdProsOper())).longValue();

				//ya no se valida si es mapfre o broker, se genera siempre el idCotizacion con el consecutivo
				bean.getCotiza().getCotizaDB().setIdCotizacion(cotDAO.maxIdGen());
				bean.getCotiza().getCotizaDB().setFmatfTCatTipoBroker(new FmatfTCatTipoBroker(idTipoBroker));
				//llave mapfre
//				if(bean.getIdCotizacionMultiple() == null ){
//					if(new Long(1L).equals(idTipoBroker)){
////					        bean.getCotiza().getCotizaDB().setIdCotizacion(cotDAO.maxId());
//							bean.getCotiza().getCotizaDB().setFmatfTCatTipoBroker(new FmatfTCatTipoBroker(1L));
//					}
//				}
//				//llave de conteo lorant
//				if(bean.getIdCotizacionMultiple() != null ){
//					if(new Long(2L).equals(idTipoBroker)){
//							//bean.getCotiza().getCotizaDB().setIdCotizacion(bean.getIdCotizacionMultiple());
//							bean.getCotiza().getCotizaDB().setFmatfTCatTipoBroker(new FmatfTCatTipoBroker(2L));
//						}
//				}
				
				ProspectoOperaciones prospectoOperaciones= (ProspectoOperaciones)prospectoOperacionesExtDAO.findById(new Long(bean.getIdProsOper()));
				
				if(TipoBroker.MAPFRE.getId().equals(prospectoOperaciones.getFmatfTCatTipoBroker().getIdTipoBroker())){
					prospectoOperaciones.setNombreAseguradora("");
					prospectoOperaciones.setNombrePaquete("");
				}else{
				//if(AperturaConstantes.ID_TIPO_BROKER_LORANT.equals(prospectoOperaciones.getFmatfTCatTipoBroker().getIdTipoBroker())){
					if(bean.getNombreAseguradora() != null) {
						if(!"".equals(bean.getNombreAseguradora())) {
							prospectoOperaciones.setNombreAseguradora(bean.getNombreAseguradora());
						}
					}
					prospectoOperaciones.setNombrePaquete(bean.getNombrePaquete());	
					//SETEA EL DATO DERECHO DE POLIZA EN PROSPECTO_OPERACIONES SOLO LORANT MPM
					if(bean.getIdTipoBroker().equals(AperturaConstantes.TipoBroker.BROKER_LORANT.getId())){ 
						//si no es seguro externo asigna el derecho de poliza
						if(bean.getCotiza().getListAccFinan().get(7).getMonto().equals(null)||
								bean.getCotiza().getListAccFinan().get(7).getMonto().equals("")||
								bean.getCotiza().getListAccFinan().get(7).getMonto().equals("0.00"))
							prospectoOperaciones.setDerechoPoliza(bean.getDerechoPoliza());
						else
							prospectoOperaciones.setDerechoPoliza(null);
					}else
						prospectoOperaciones.setDerechoPoliza(null);
				}
					
				
				//SEGURO GRATIS [guardar en prospecto_operaciones]
				if(bean.isSeguroGratis()){
					prospectoOperaciones.setSeguroGratis(AperturaConstantes.SEGURO_GRATIS);
					prospectoOperaciones.setDerechoPoliza(null);
				}else{
					prospectoOperaciones.setSeguroGratis("");
				}
				bean.setProspectoOperacion(prospectoOperaciones);
				//prospectoOperacionesExtDAO.attachDirty(prospectoOperaciones);//GUARDA prospecto operaciones
				//ARMA EL PROSPECTO DE LA NUEVA COTIZACION
				//bean.getProspectoOperacion()
				String acPros[] = new String[7];
				acPros[0] = bean.getIdProsOper();
				acPros[1] = TipoAccesorio.COTIZACION.getId();// cotizacion
				acPros[2] = Rol.VEHICULO.getId();// vehiculo
				acPros[3] = proCot[1].getId().getCatPersonas().getTipoPersona().toString();// tipo
																							// persona
				acPros[4] = proCot[1].getId().getIdAccesorio().toString();// idVehiculo
				acPros[5] = bean.getCotiza().getCotizaDB().getIdCotizacion().toString();
				acPros[6] = AperturaConstantes.ACTIVO;
				Prospecto prospecto = prosDAO.mkProsNull(acPros);
				bean.setProspectoSave(prospecto);
				//prosDAO.attachDirty(prospecto);//GUARDA prospecto
			}else
				bean.setProspectoSave(null);
	
			
			chargeCot(bean);
			//cotDAO.attachDirty(cotDAO.merge(bean.getCotiza().getCotizaDB()));//GUARDA cotizacion 
			//SETEA CONDICIONES DE COTIZACION
			addCondAcc(bean.getCotiza());//actualiza los accesosios financidos
			
			String validadorCotizacionFinanciado = ParametrosSistema.obtenerValor(IndiceParametros.VALIDADOR_COTIZACION_FINANCIADO);
			
			//NO SE FINANCIA
			if("N".equals(validadorCotizacionFinanciado)){
				for (MovtoBean element : bean.getCotiza().getCatMovtoBD()){
					if(element!= null){
						if(element.getMovto()!= null){
						 if(element.getMovto().getId()!= null){
							if(element.getMovto().getId().getCatOpcionesAccesorios()!= null){
								if(element.getMovto().getId().getCatOpcionesAccesorios().getCatAccesoriosFinanciados()!= null){
									if(element.getMovto().getId().getCatOpcionesAccesorios().getCatAccesoriosFinanciados().getIdAccesorioFinanciado()!= null){
										if(new Long(8L).equals(element.getMovto().getId().getCatOpcionesAccesorios().getCatAccesoriosFinanciados().getIdAccesorioFinanciado())){
											bean.getCotiza().getCatMovtoBD().get(7).getMovto().getCatFormaLiquidacion().setIdFormaLiquidacion(2L);
										}
									}
								}
							}
						}
					}
				  }
				}				
			}
			
			
			//SEGURO GRATIS[VALIDAR QUE ACCESORIOS 3 Y 8 ESTEN EN 0.00]
			
			if(bean.isSeguroGratis()){
				for (MovtoBean element : bean.getCotiza().getCatMovtoBD()){
					if(element!= null){
						if(element.getMovto()!= null){
						 if(element.getMovto().getId()!= null){
							if(element.getMovto().getId().getCatOpcionesAccesorios()!= null){
								if(element.getMovto().getId().getCatOpcionesAccesorios().getCatAccesoriosFinanciados()!= null){
									if(element.getMovto().getId().getCatOpcionesAccesorios().getCatAccesoriosFinanciados().getIdAccesorioFinanciado()!= null){
										
										if(AccesoriosFinanciados.SEGURO_ESPECIAL.getIdAcc().equals(element.getMovto().getId().getCatOpcionesAccesorios().getCatAccesoriosFinanciados().getIdAccesorioFinanciado())){
											//bean.getCotiza().getCatMovtoBD().get(7).getMovto().getCatFormaLiquidacion().setIdFormaLiquidacion(2L);
											bean.getCotiza().getCatMovtoBD().get(7).getMovto().setMonto(0.0);
										}
										
										if(AccesoriosFinanciados.SEGURO_AUTO.getIdAcc().equals(element.getMovto().getId().getCatOpcionesAccesorios().getCatAccesoriosFinanciados().getIdAccesorioFinanciado())){
											//bean.getCotiza().getCatMovtoBD().get(3).getMovto().getCatFormaLiquidacion().setIdFormaLiquidacion(2L);
											bean.getCotiza().getCatMovtoBD().get(2).getMovto().setMonto(0.0);
										}
									}
								}
							}
						}
					}
				  }
				}
			}
			
			//se va
//			for (MovtoBean rsMovtoCot : bean.getCotiza().getCatMovtoBD()){
//				
//				if(new Long(1L).equals(rsMovtoCot.getMovto().getId().getCatOpcionesAccesorios().getCatAccesoriosFinanciados().getIdAccesorioFinanciado())){
//					rsMovtoCot.getPgProve().getId().setCatProveedores(new CatProveedores(idProveedor));
//				}
//				if (rsMovtoCot.getMovto().getMonto() <= 0)
//					continue;
//				rsMovtoCotDAO.attachDirty(rsMovtoCotDAO.merge(rsMovtoCot.getMovto()));//GUARDA
//				if (rsMovtoCot.getPgProve() == null || rsMovtoCot.getPgProve().getId() == null || rsMovtoCot.getPgProve().getId().getCatProveedores() == null || rsMovtoCot.getPgProve().getId().getResidenciaMovtosCotizacion() == null)
//					continue;
//				rppDAO.attachDirty(rppDAO.merge(rsMovtoCot.getPgProve()));//GUARDA
//			}

			
			cpFrmToBean(bean);
			if (bean.getCotiza().getTarifa() == null)
				return;
			
				mkObtienePlazos(bean);
				if (!verPlazo(bean.getCotiza())) {
					catalogaSiafaErrorParam(new CotizadorException(), "errorCotizaPlazo",bean.getCotiza().getCotizaDB().getCondicionesTarifa().getCatTarifas().getNombre());
					iniCotiza(bean);
					return;
				}
				if (!enableCal(bean.getCotiza()))
					return;
				getCalAcc(bean.getCotiza());
				mkFinan(bean.getCotiza());
				mkComAper(bean.getCotiza());
			AccesorioFinanciableBean acc = getAccesorioFinanBean(bean.getCotiza().getListAccFinan(), 2);
			acc.setMonto(bean.getCotiza().getAccFinan(1).getMonto());
			
			mkPagIni(bean.getCotiza());
			mkFinan(bean.getCotiza());
			mkMens(bean);
			chgVaria(bean); // Variante : Persona Fisica , o Moral
//			amortizadorManejador.genMensualExtra(bean.getCotiza().getAmortiza(), true,bean.getCotiza().getCotizaDB().getPlazoCarencia().intValue(),(bean.getCotiza().getCotizaDB().getComisionInteresTotal()+bean.getCotiza().getCotizaDB().getComisionIvaTotal()));
			amortizadorManejador.genMensualExtra(bean.getCotiza().getAmortiza(), true,bean.getPlazoCarencia(),0.0);			
			
			
			mkAmortiza(bean.getCotiza(),bean.getPlazoCarencia(),0.0,0.0);
//			mkAmortiza(bean.getCotiza(),bean.getPlazoCarencia(),bean.getComision(),bean.getIvaComision());

			mkPagosExtra(bean.getCotiza(), extraDAO.findByCot(bean.getCotiza().getCotizaDB()));
//			//se va
//			for (VariantesExtraBean veBean : bean.getCotiza().getListExtrPay()) {
//				if (veBean.isSave()) {
//					extraDAO.attachDirty(extraDAO.merge(veBean.getVar()));//GUARDA
//					continue;
//				}
//				extraDAO.delete(veBean.getVar());//GUARDA
//			}
//			//SE VA
//			if (bean.getCotiza().getConfia() != null && bean.getCotiza().getConfia().getVar() != null) {
//				if (bean.getCotiza().getConfia().isSave()) {
//					if (bean.getCotiza().getConfia().getVar().getIdCotizacion() == null) {
//						bean.getCotiza().getConfia().getVar().setIdCotizacion(bean.getCotiza().getCotizaDB().getIdCotizacion());
//					}
//					confiaDAO.attachDirty(confiaDAO.merge(bean.getCotiza().getConfia().getVar()));//GUARDA
//				} else {
//					confiaDAO.delete(confiaDAO.merge(bean.getCotiza().getConfia().getVar()));//GUARDA
//				}
//			}
//			tx.commit();
			//por el momento se omit
//			setFacturacion(bean);
		} catch (Exception e) {
//			tx.rollback();
			catalogaSiafaErrorParam(e, "msg.errSaveData");
		}
//		session.close();
		oneCotiza(Parser.mkLong(bean.getIdProsOper()));
//		postValidaCotiza(bean);
	}

	/**
	 * 
	 * @param cotBean
	 * @param catPayExtDB
	 */
	private void mkPagosExtra(CotizadorBean bean, List<VariantesExtra> catPayExtDB) {
		VariantesExtraBean veBean = null;
		bean.setListExtrPay(new ArrayList<VariantesExtraBean>());

		if (bean.getPagos() != null) {
			for (int i = 0; i < bean.getPagos().size(); i++) {
				PagoBean pago = (PagoBean) bean.getPagos().get(i);
				if (pago.getExtra() > 0) {
					for (int k = 0; k < catPayExtDB.size(); k++) // find extra
																	// pay from
																	// db to
																	// last
					{
						if (catPayExtDB.get(k).getId().getNumeroPago() == i) {
							veBean = new VariantesExtraBean();
							veBean.setVar(catPayExtDB.remove(k));
							veBean.setSave(true);
							break;
						}
					}
					if (veBean == null) // set new extra pays
					{
						veBean = new VariantesExtraBean();
						veBean.setVar(new VariantesExtra());
						veBean.getVar().setId(new VariantesExtraId());
						veBean.getVar().getId().setCotizaciones(bean.getCotizaDB());
						veBean.getVar().getId().setNumeroPago(new Long(i));
						veBean.setSave(true);
					}
					veBean.getVar().setFechaPago(pago.getInit());
					veBean.getVar().setImportePago(pago.getExtra());
					bean.getListExtrPay().add(veBean);
					veBean = null;
				}
			}
		}
		for (int k = 0; k < catPayExtDB.size(); k++) // pays deleted
		{
			veBean = new VariantesExtraBean();
			veBean.setVar((VariantesExtra) catPayExtDB.remove(k));
			bean.getListExtrPay().add(veBean);
		}
	}

	/**
	 * cargar la cotizacion de la forma
	 * 
	 * @param cotBean
	 */
	private void chargeCot(CotizadorForm bean) {
		if (Parser.isCad(bean.getBancos())) {
			bean.getCotiza().getCotizaDB().setCatBancos(new CatBancos());
			bean.getCotiza().getCotizaDB().getCatBancos().setIdBanco(Parser.mkLong(bean.getBancos()));
			bean.getCotiza().getCotizaDB().setCatTiposCuenta(new CatTiposCuenta());
			bean.getCotiza().getCotizaDB().getCatTiposCuenta().setCveTipoCuenta(Parser.mkLong(bean.getTipoCuenta()));
		}

		bean.getCotiza().getCotizaDB().setEnganche(Parser.mkDouble(bean.getImpEnganche()));
		bean.getCotiza().getCotizaDB().setFechaInicio(new Date());
		bean.getCotiza().getCotizaDB().setCondicionesTarifa(mkCondicion(bean));

		bean.getCotiza().getCotizaDB().setCatIva(new CatIva());
		bean.getCotiza().getCotizaDB().getCatIva().setCveIva(Parser.mkLong(bean.getIva()));
		
		CatTarifasExtDAO catTarifasExtDAO = new CatTarifasExtDAO();
		List<FmatfTBitComisionInteres> listaComision = catTarifasExtDAO.findByIdBitacoraComisionProspecto(bean.getProspectoOperacion().getIdProsOper());
		Double comisionMensual = 0.0;
		if(!listaComision.isEmpty()){
			for (FmatfTBitComisionInteres element : listaComision) {
				if(SiafaConstantes.UNO_LONG.equals(element.getRecibo())){
					comisionMensual  = (element.getIva_comision()==null?0.0:element.getIva_comision())+(element.getComision()==null?0.0:element.getComision());
					break;		
				}
				
			}
		}
		bean.getCotiza().getCotizaDB().setMensualidad(bean.getCotiza().getMensualidadExtra()+comisionMensual);
		bean.getCotiza().getCotizaDB().setCatTiposMoneda(new CatTiposMoneda());
		bean.getCotiza().getCotizaDB().getCatTiposMoneda().setCveMoneda(Parser.mkLong(bean.getMoneda()));
		bean.getCotiza().getCotizaDB().setDomiciliado("N");
		if (bean.getDomiciliado().equals("S")) {
			bean.getCotiza().getCotizaDB().setDomiciliado("S");
			bean.getCotiza().getCotizaDB().setNumCuenta(
					bean.getTxtCuenta1() + bean.getTxtCuenta2() + bean.getTxtCuenta3() + bean.getTxtCuenta4() + bean.getTxtCuenta5() + bean.getTxtCuenta6() + bean.getTxtCuenta7() + bean.getTxtCuenta8() + bean.getTxtCuenta9() + bean.getTxtCuenta10() + bean.getTxtCuenta11() + bean.getTxtCuenta12()
							+ bean.getTxtCuenta13() + bean.getTxtCuenta14() + bean.getTxtCuenta15() + bean.getTxtCuenta16() + bean.getTxtCuenta17() + bean.getTxtCuenta18());
			bean.getCotiza().getCotizaDB().setTitularCuenta(bean.getTxtNombreCuenta());
		}
		bean.getCotiza().getCotizaDB().setPlazo(Parser.mkLong(bean.getMeses()));
		bean.getCotiza().getCotizaDB().setVendedor(bean.getVendedor()); // vendedor
		bean.getCotiza().getCotizaDB().setFechaFin(new Date());
		bean.getCotiza().getCotizaDB().setValorVehiculo(Parser.mkDouble(bean.getImporte()));
	}

	/**
	 * Metodo para obtner el seguro de vida
	 * 
	 * @param age
	 * @param object
	 * @return
	 */
	protected String montoInsLife(Long age, ValueObject object) {
		CotizadorForm bean = (CotizadorForm) object;
		double impSVida = Parser.doubleStr(bean.getTotalFinanciar());
		if (impSVida <= 0 || age.intValue() < 18)
			return "0";
		List<AccesorioFinanciableBean> accs = bean.getListAccFinan();
		for (AccesorioFinanciableBean acc : accs) {
			if (acc.getCatAccesoriosFinanciados().getIdAccesorioFinanciado() == 2) {
				impSVida -= Parser.mkDouble(acc.getMonto());
				break;
			}
		}
		return montoInsLife(age, impSVida, Parser.mkLong(bean.getMeses()));
	}

	/**
	 * metodo para consuta de los seguros de autos
	 * 
	 * @param object
	 * @param tp
	 */
	protected void cotInsura(ValueObject object, int tp,Long plazo)// 0 auto 1 vida
	{
		CotizadorForm bean = (CotizadorForm) object;
		AccesorioFinanciableBean acc = getAccesorioFinanBean(bean.getCotiza().getListAccFinan(), 8);
		Double insuExt = Parser.doubleStr(acc.getMonto());
		acc = getAccesorioFinanBean(bean.getCotiza().getListAccFinan(), 3);
		if (insuExt.doubleValue() > 0) {
			acc.setMonto("0.00");
			return;
		}
		if (tp == 0) {
			
			if(bean.getIsTipoSeguro()==null){
				ProspectoOperacionesExtDAO prospectoOperacionesExtDAO = new ProspectoOperacionesExtDAO();
				if(bean.getProspectoOperacion()!=null){
					if(bean.getProspectoOperacion().getIdProsOper()!= null){
						bean.setIsTipoSeguro(prospectoOperacionesExtDAO.obtenerTipoPolizaProspecto(bean.getProspectoOperacion().getIdProsOper()));
					}
				}
				
			}
			acc.setMonto(montoInsCar(bean, bean.getIsTipoSeguro(),plazo)); // seguro auto
		}
	}

	/**
	 * 
	 * @param object
	 */
	protected void cotInsuraVida(CotizadorForm bean,Long plazo) {
		bean.getCotiza().setSumaAsegurarVida(montoSegVida(bean.getCotiza().getListAccFinan()));
		CotizacionSeguroVidaVO cotizaWS = getInsLife(bean,plazo);
		AccesorioFinanciableBean acc = getAccesorioFinanBean(bean.getCotiza().getListAccFinan(), 2);
		if (cotizaWS != null)
			acc.setMonto(String.valueOf(cotizaWS.getPrimaTotal())); 
																	
	}

	public void setLstProvsAuto(CotizadorForm bean) {
		if (bean == null)
			return;
		CatAccesoriosFinanciados caf = cafDAO.findById(1L);
		if (caf == null)
			return;
		bean.setListaProveedor(mkProvRfcAcc2(caf));		
		bean.setListaDesProveedor(mkProvAcc2(caf));
		obtenerEstatusSegurosFinanciados(bean);
	}

	public String[] mkRange(Long year, Long tarifa, String usado) throws FinanMadridException {
		String cade[] = new String[2];
		Long lr[]  = {0L,0L};
		
		if(year== null || (usado== null || usado.equals("")) ){
			cade[0]="Defina primero datos del vehiculo";
			cade[1]="";
		}else{
			CatTarifas tarifaC = catTarifasDAO.findById(tarifa);
//			log.debug("tarifa:" + tarifaC.getCatTipoAutoTarifa().getDescripcion());
//			log.debug("tipo auto:" + usado);
			if(tarifaC != null){//Valida si la tarifa seleccionada es para autos usados y el vehiculo es nuevo o viceversa
				if(tarifaC.getCatTipoAutoTarifa().getDescripcion().equals("AMBOS")||
				   tarifaC.getCatTipoAutoTarifa().getDescripcion().equals("NUEVO") && usado.contains("N")||
				   tarifaC.getCatTipoAutoTarifa().getDescripcion().equals("USADO") && usado.contains("S")
				   ){
					lr  = mkObtienePlazos(year, tarifa, usado);
					
					if (lr[0] != null)
						cade[0] = lr[0].toString();
					if (lr[1] != null)
						cade[1] = lr[1].toString();	
				}else{
					cade[0]="La tarifa seleccionada no corresponde con el tipo de auto a cotizar.";
					cade[1]= "";
				}
//				if(((tarifaC.getCatTipoAutoTarifa().getDescripcion().equals("USADO")||
//				     )&& usado.contains("N")) ||
//						(tarifaC.getCatTipoAutoTarifa().getDescripcion().equals("NUEVO") && usado.contains("S"))	){
//					cade[0]="La tarifa seleccionada no corresponde con el tipo de auto a cotizar.";
//					cade[1]= "";
//				}else{//La tarifa seleccionada corresponde con el tipo de auto elegido
//					lr  = mkObtienePlazos(year, tarifa, usado);
//					
//					if (lr[0] != null)
//						cade[0] = lr[0].toString();
//					if (lr[1] != null)
//						cade[1] = lr[1].toString();					
//				}
					
			}			
		}
		return cade;
	}

//	public String[] mkRange(Long year, Long tar, String use) throws FinanMadridException {
//		String cade[] = { "0", "0" };
//		if (year == null || tar == null)
//			return cade;
//		Long lr[] = mkPlazo(tar, plazoAge(year, use));
//		if (lr[0] != null)
//			cade[0] = lr[0].toString();
//		if (lr[1] != null)
//			cade[1] = lr[1].toString();
//		return cade;
//	}

	/**
	 * @param dcar
	 *            ; descripcion del vehiculo marca modelo anio fecha
	 * @param tar
	 *            ; tarifa
	 * @param vcar
	 *            ; valor del vehiculo
	 * @param eng
	 *            ; enganche
	 * @param paysTp
	 *            ; plazo credito y pagos extraordinarios
	 * @param access0
	 *            ; accesorios financiados
	 * @param access1
	 *            ; accesorios no financiados
	 * @param iva
	 *            ;
	 */

	protected void mkPagIni(CotizadorBean bean) {
		bean.setPagoInicio(Parser.round(bean.getEnganche()) + mkMontoTp(bean.getListAccFinan(), 1));
			bean.setPagoInsuraVeh(Parser.round(mkMontoTp(bean.getListAccFinan(), 2)));
	}

	protected void mkFinan(CotizadorBean bean) {
		bean.setMontoFinanciado(Parser.round(mkMontoTp(bean.getListAccFinan(), 0)));
	}
	
	/**
	 * Metodo para indicar si la persona fisica, tiene como actividad exenta de iva.
	 * @param forma del mod apertura, apartado cotizador
	 * @author gerflore
	 * @since 06/12/2012
	 */
	public void guardarExento(CotizadorForm forma) {
		Fisicas persona = fisicasDAO.findById(new Long(forma.getIdPersona()));
		persona.setActividad(new Integer(forma.getExento()));
		fisicasDAO.save(persona);
	}
	

	public void guardarTipoPoliza(CotizadorForm forma){
		ProspectoOperaciones prospectoO = prospectoOperaciones.findById(new Long(forma.getIdProsOper()));
		
		if (TipoPolizaCotizador.ANUAL.getDescripcion().equals(forma.getIsTipoSeguro())) {
			prospectoO.setFmatfTCatTipoPoliza(new FmatfTCatTipoPoliza(TipoPolizaCotizador.ANUAL.getId()));
		} else if (TipoPolizaCotizador.MULTIANUAL.getDescripcion().equals(forma.getIsTipoSeguro())) {
			prospectoO.setFmatfTCatTipoPoliza(new FmatfTCatTipoPoliza(TipoPolizaCotizador.MULTIANUAL.getId()));
		} else if (TipoPolizaCotizador.ANUAL_NIVELADO.getDescripcion().equals(forma.getIsTipoSeguro())) {
			prospectoO.setFmatfTCatTipoPoliza(new FmatfTCatTipoPoliza(TipoPolizaCotizador.ANUAL_NIVELADO.getId()));
		}
		prospectoOperaciones.save(prospectoO);
	}
	
	public void guardarConsumoComercial(Long tipoConsumoComercial, Long idProsFisico){
		ProspectosFisicos prospectosFisicos = prospectosFisicosDAO.findById(idProsFisico);
		prospectosFisicos.setFmatfTCatTiposCartera(new FmatfTCatTiposCartera(tipoConsumoComercial));
		prospectosFisicosDAO.attachDirty(prospectosFisicos);
	}
	
	/**
	 * 
	 * @param idProsOper
	 * @param idTipoFinanciamiento
	 * @throws FinanMadridException
	 */
	public void guardarTipoFinanciamientoVida(Long idProsOper, Long idTipoFinanciamiento) throws FinanMadridException{
		Session session = HibernateSessionFactory.getSession();
		Transaction tx = session.beginTransaction();
		try {
			ProspectoOperaciones prospectoO = prospectoOperaciones.findById(idProsOper);
			
			if (TipoBroker.MAPFRE.getId().equals(prospectoO.getFmatfTCatTipoBroker().getIdTipoBroker())){
				idTipoFinanciamiento = TipoFinanciamiento.MULTIANUAL.getId();
			}
			
			prospectoO.setFmatfTTipoFinanciamiento(new FmatfTTipoFinanciamiento(idTipoFinanciamiento));
			prospectoOperaciones.save(prospectoO);
			tx.commit();
		}catch(Exception e){
			tx.rollback();
			throw new FinanMadridException("msg.noStatus");			
		}finally{
			session.close();
		}


	}
	
	public Long[] mkObtienePlazos (ValueObject object) throws FinanMadridException{
		CotizadorForm bean = (CotizadorForm) object;
		Long year 		= new Long (bean.getCotiza().getVehi().getAnio());
		Long tarifa		= bean.getCotiza().getTarifa();
		String usado 	= bean.getCotiza().getVehi().getVehi().getUsado();
		
		Long[] s = new Long[2];
		
		s = mkObtienePlazos(year, tarifa, usado) ;
		bean.getCotiza().setRnPlazo(s);
		return s;
	}
	
	public Long[] mkObtienePlazos(Long year, Long tarifa, String usado) throws FinanMadridException{
		try {		
			if(year == null || usado == null || usado.equals("")){
				Long[] s = new Long[2];
				return s;
			}
			// identifica tipo de tarifa
			if (usado.equals("NO")|| usado.equals("N")){//Busca en condiciones por ser modelo nuevo
				return buscaPlazosCondiciones(tarifa);
			}else{//BUSCA EN PLAZOS MAXIMOS PARA AUTOS SEMINUEVOS
				PlazosMaximosExtDAO plazosMaximosExtDAO = new PlazosMaximosExtDAO();
				PlazosMaximos plazosMaximosQry = new PlazosMaximos();
				PlazosMaximos plazosMaximosRes = new PlazosMaximos();
				plazosMaximosQry.setCveTarifa(tarifa);
				plazosMaximosQry.setModelo(new Long(year));
				plazosMaximosRes = plazosMaximosExtDAO.findByCveTarifa(plazosMaximosQry);
				Long[] s = new Long[2];
				
				if (plazosMaximosRes != null) {					
					s[0] = plazosMaximosRes.getPlazoMin();
					s[1] = plazosMaximosRes.getPlazoMax();
				}
				return s;
			}
	
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al obtener plazos");
		}
	}
	public Long[] buscaPlazosCondiciones(Long tarifa)  throws FinanMadridException{
		Long range[] = null;
		List<Object[]> plzs = conTarDAO.findRange(tarifa);//Obtiene los rangos de la tabla condiciones tarifa
		for (Object[] plazo : plzs)
		{
			if (plazo[1] == null || plazo[0] == null)
				break;
			range = new Long[2];
			
			//Se asigna el limite superior con el resultado de la consulta a Condiciones_tarifa
			range[0] = (Long) plazo[1];
			range[1] =  (Long) plazo[0];
			
			return range;
		}
		return range;
	}
	
//	public String consultaURLImpresion ()throws FinanMadridException{
//		CatParametrosExtDAO parametro =  new CatParametrosExtDAO();
//		String url = parametro.obtenerValor("URL_COTIZACION");;
//		
//		return url;
//	}
	
	
	
	public void guardarInvalidarPaqueteAseguradora(Long idProsOper){
		Session session = HibernateSessionFactory.getSession();
		Transaction tx = session.beginTransaction();
		try {
			ProspectoOperaciones prospectoO = prospectoOperaciones.findById(idProsOper);
			prospectoO.setNombreAseguradora("");
			prospectoO.setNombrePaquete("");
			prospectoOperaciones.save(prospectoO);
			tx.commit();			
		} catch (Exception e) {
			tx.rollback();
		}finally{
			session.close();
		}

	}
	
	
	public void guardarInvalidarCotizacion(Long idProsOper){
		ProspectoExtDAO dao = new ProspectoExtDAO();
		ProspectoDAO dao0 = new ProspectoDAO();
		Session session = HibernateSessionFactory.getSession();
		Transaction tx = session.beginTransaction();
		try {
			if(!dao.findByPorCotizacion(idProsOper).isEmpty()){
				for (Prospecto element : dao.findByPorCotizacion(idProsOper)) {
					if(new Long(8L).equals(element.getId().getCatAccesorios().getTipoAccesorio())  &&
							"S".equals(element.getStatusActivo())){
									element.setStatusActivo("S");
									dao0.attachDirty(element);
					}
				} 			
				tx.commit();
			}			
		}catch (Exception e) {
			tx.rollback();
		}finally{
			session.close();
		}
	}

	public VwClientesProspecto obtenerNombreCliente(String idProsOper){
				
		VwClientesProspecto vcp = vcpDAO.findById(Long.valueOf(idProsOper));
		
		
		return vcp;
		
	}
	
}