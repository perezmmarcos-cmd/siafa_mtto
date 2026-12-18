package finanmadrid.dominio.apertura.cotizador;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.criterion.Order;

import finanmadrid.beans.apertura.cotizador.AccesorioFinanciableBean;
import finanmadrid.beans.apertura.cotizador.CotizadorBean;
import finanmadrid.beans.apertura.cotizador.MovtoBean;
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.operaciones.OperacionesManejador;
import finanmadrid.constantes.AperturaConstantes;
import finanmadrid.dominio.apertura.AccessManejador;
import finanmadrid.dominio.operaciones.AccesoriosFinanManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.DAO.CatAccesoriosFinanciadosDAO;
import finanmadrid.persistencia.DAO.CatIvaDAO;
import finanmadrid.persistencia.DAO.CatOpcionesAccesoriosDAO;
import finanmadrid.persistencia.DAO.CatProveedoresDAO;
import finanmadrid.persistencia.DAO.CatalogosDAO;
import finanmadrid.persistencia.ext.dao.CatPagosLocalizadorExtDAO;
import finanmadrid.persistencia.ext.dao.CondicionesTarifaExtDAO;
import finanmadrid.persistencia.ext.dao.RelAccFinanProvExtDAO;
import finanmadrid.persistencia.ext.dao.RelPagoProveedorExtDAO;
import finanmadrid.persistencia.ext.dao.ResidenciaMovtosCotizacionExtDAO;
import finanmadrid.persistencia.ext.pojo.ResidenciaMovtosCotizacionExt;
import finanmadrid.persistencia.pojo.CatAccesoriosFinanciados;
import finanmadrid.persistencia.pojo.CatFormaLiquidacion;
import finanmadrid.persistencia.pojo.CatFrecuencias;
import finanmadrid.persistencia.pojo.CatIva;
import finanmadrid.persistencia.pojo.CatOpcionesAccesorios;
import finanmadrid.persistencia.pojo.CatPagosLocalizador;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.RelAccFinanProv;
import finanmadrid.persistencia.pojo.RelPagoProveedor;
import finanmadrid.persistencia.pojo.RelPagoProveedorId;
import finanmadrid.persistencia.pojo.ResidenciaMovtosCotizacion;
import finanmadrid.persistencia.pojo.ResidenciaMovtosCotizacionId;
import finanmadrid.persistencia.pojo.tarifas.CondicionesTarifa;
import java.util.HashMap;

public class AccesFinanciaManejador extends AccessManejador {
	private static Log log = LogFactory.getLog(AccesoriosFinanManejador.class);
	
	private transient CatOpcionesAccesoriosDAO coaDAO = new CatOpcionesAccesoriosDAO();
	protected transient CatAccesoriosFinanciadosDAO cafDAO = new CatAccesoriosFinanciadosDAO();
	private transient CatPagosLocalizadorExtDAO cplDAO = new CatPagosLocalizadorExtDAO();
	protected transient CatProveedoresDAO provDAO = new CatProveedoresDAO();
	
	private transient RelAccFinanProvExtDAO rafpDAO = new RelAccFinanProvExtDAO();
	protected transient ResidenciaMovtosCotizacionExtDAO rsMovtoCotDAO = new ResidenciaMovtosCotizacionExtDAO();	
	protected transient CondicionesTarifaExtDAO conTarDAO = new CondicionesTarifaExtDAO();
	protected transient RelPagoProveedorExtDAO rppDAO = new RelPagoProveedorExtDAO();
	private transient CatalogosDAO cat = new CatalogosDAO();
	
	public double montoSegVida(List<AccesorioFinanciableBean> listAccFinan) {
		double sumaAsegurarVida = 0.0;
		for (AccesorioFinanciableBean acc : listAccFinan) {
			if (acc.getCatAccesoriosFinanciados().getIdAccesorioFinanciado().longValue() != 2) {
				if ((acc.getCatAccesoriosFinanciados().getIdAccesorioFinanciado().longValue() == 3 || acc.getCatAccesoriosFinanciados().getIdAccesorioFinanciado().longValue() == 8) && acc.getFinan() != null && acc.getFinan().equals("S")) {
					sumaAsegurarVida += Double.valueOf(acc.getMonto());
				}
				if (acc.getCatAccesoriosFinanciados().getIdAccesorioFinanciado().longValue() != 3 && acc.getCatAccesoriosFinanciados().getIdAccesorioFinanciado().longValue() != 8) {
					sumaAsegurarVida += Double.valueOf(acc.getMonto());
				}
			}
		}
		return sumaAsegurarVida;
	}

	public double montoRSegVida(List<ResidenciaMovtosCotizacionExt> movtos) {
		double sumaAsegurarVida = 0.0;
		for (ResidenciaMovtosCotizacionExt movto : movtos) {
			if (movto.getRsMovtoCot().getId().getCatOpcionesAccesorios().getIdOpcionAccesorio().intValue() != 2) {
				ResidenciaMovtosCotizacion resi = movto.getRsMovtoCot();
				if ((movto.getRsMovtoCot().getId().getCatOpcionesAccesorios().getIdOpcionAccesorio().intValue() == 3 || movto.getRsMovtoCot().getId().getCatOpcionesAccesorios().getIdOpcionAccesorio().intValue() == 8) && resi.getCatFormaLiquidacion() != null) {
					if (resi.getCatFormaLiquidacion().getIdFormaLiquidacion().intValue() == 1) {
						sumaAsegurarVida += resi.getMonto();
					}
				}
				if (movto.getRsMovtoCot().getId().getCatOpcionesAccesorios().getIdOpcionAccesorio().intValue() != 3 && movto.getRsMovtoCot().getId().getCatOpcionesAccesorios().getIdOpcionAccesorio().intValue() != 8) {
					sumaAsegurarVida += resi.getMonto();
				}
			}
		}
		return sumaAsegurarVida;
	}

	/**
	 * @see mkAccBean(String acc, String monto, List<AccesorioFinanciableBean>
	 *      accBeans, int tp)
	 * @param sacc
	 * @param tp
	 *            (tipos financiamiento: 0 financiado, 1 cash)
	 * @param accBeans
	 */
//	public void mkSAcces(String sacc, int tp, List<AccesorioFinanciableBean> accBeans)//
//	{
//		String accs[] = sacc.split("\\|");
//		if (accs == null || accs.length == 0)
//			return;
//		for (String acc : accs)// acc-monto
//		{
//			String dets[] = acc.split("-");
//			if (dets.length < 2)
//				continue;
//			mkAccBean(dets[0], dets[1], accBeans, tp);
//		}
//	}

	/**
	 * actualiza el accesorio de la lista segun el identificador
	 * 
	 * @param acc
	 * @param monto
	 * @param accBeans
	 * @param tp
	 *            (tipo financiamiento)
	 */
//	private void mkAccBean(String acc, String monto, List<AccesorioFinanciableBean> accBeans, int tp) {
//		Long idAcc = Parser.mkLong(acc);
//		if (idAcc == null)
//			return;
//		for (AccesorioFinanciableBean accBean : accBeans) {
//			if (!accBean.getCatAccesoriosFinanciados().getIdAccesorioFinanciado().equals(idAcc))
//				continue;
//			if (tp == 0)
//				accBean.setFinan("S");
//			else
//				accBean.setFinan("N");
//			accBean.setMonto(monto);
//			return;
//		}
//	}

	/**
	 * lista los proveedores si el accesorio lo refiere
	 * 
	 * @param bean
	 */
	public void setLstProvs(List<AccesorioFinanciableBean> accs) {
		if (accs == null)
			return;
		for (AccesorioFinanciableBean acc : accs) {
			// AccesorioFinanciableBean accBean = (AccesorioFinanciableBean)
			// bean.getListAccFinan().get(i);
			if (acc.getCatTiposPago().getIdTipoPago() == 5) {
				acc.setProveedores(mkProvAcc(acc.getCatAccesoriosFinanciados()));
			}
		}
	}

	/**
	 * generar los accesorios financiados
	 * 
	 * @return
	 */
	public List<AccesorioFinanciableBean> mkAccFinan() throws FinanMadridException {
		try {
			List<CatAccesoriosFinanciados> catAccFinan =  
					(List<CatAccesoriosFinanciados>)cat.findCatalog(CatAccesoriosFinanciados.class, 
							Order.asc("idAccesorioFinanciado"));
			
			
//			cafDAO.getSession().flush();
//			cafDAO.getSession().clear();
//			List<CatAccesoriosFinanciados> catAccFinan = cafDAO.findAll();
			List<AccesorioFinanciableBean> catAccFinanBean = new ArrayList<AccesorioFinanciableBean>();
			for (CatAccesoriosFinanciados acc : catAccFinan) {
				if(acc.getIdAccesorioFinanciado().intValue()==AperturaConstantes.AccesoriosFinanciados.PLUS_KEY.getIdAcc().intValue()) {
					continue;
				}
				AccesorioFinanciableBean accBean = new AccesorioFinanciableBean();
				mkTAcc(acc, accBean);
				accBean.setFinan("S");
				catAccFinanBean.add(accBean);
			}
			return catAccFinanBean;			
		} catch (Exception e) {
			throw new FinanMadridException(e);
		}
	}

	/**
	 * calcula la comision de apertura
	 * 
	 * @see mkComAper(Long plazo, Long tarifa, Double auto)
	 * @param object
	 *            (CotizadorForm)
	 */
	protected void mkComAper(CotizadorBean bean) {
		if (bean.getListAccFinan() == null || bean.getPlazo() == null || bean.getTarifa() == null || bean.getPlazo().intValue() == 0 || bean.getTarifa().intValue() == 0)
			return;
		double auto = 0;
		for (AccesorioFinanciableBean acc : bean.getListAccFinan()) {
			
			if (acc.getCatAccesoriosFinanciados().getIdAccesorioFinanciado().intValue() == AperturaConstantes.AccesoriosFinanciados.AUTO.getIdAcc().intValue()) {
				auto = Parser.mkDouble(acc.getMonto());
				break;
			}
		}
		if (auto == 0)
			return;
		for (AccesorioFinanciableBean acc : bean.getListAccFinan()) {
			Long idCotizacion = null;
			Double iva = null;
			if(bean.getCotizaDB()!=null){
				idCotizacion = bean.getCotizaDB().getIdCotizacion();
			}else{
				CatIvaDAO cidao = new CatIvaDAO();
				CatIva ci = (CatIva)cidao.findById(bean.getIva());
				iva = ci.getValor();
			}
			if (acc.getCatAccesoriosFinanciados().getIdAccesorioFinanciado().intValue() == AperturaConstantes.AccesoriosFinanciados.COMISION_APERTURA.getIdAcc().intValue()) {
					if(idCotizacion!=null){
						acc.setMonto(mkComAper(bean.getPlazo(), bean.getTarifa(), auto, idCotizacion) + "");
					}else{
						acc.setMonto(mkComAper(bean.getPlazo(), bean.getTarifa(), auto, iva) + "");
					}
				return;
			}
		}
	}

	/**
	 * calcula el monto de la comision por la condicion de la tarifa y la parte
	 * financiada del auto
	 * 
	 * @param plazo
	 * @param tarifa
	 * @param auto
	 * @param idCotizacion
	 * @return
	 */
	private double mkComAper(Long plazo, Long tarifa, Double auto, Long idCotizacion) {
		if (plazo == null || tarifa == null || auto == null)
			return 0;
		CondicionesTarifa conTar = conTarDAO.findMonth(plazo, tarifa);
		//return Parser.round((1 + OperacionesManejador.getIva(null, null, null, null)) * conTar.getComisionApertura() * auto / 100);
		return Parser.round((1 + OperacionesManejador.getIva(null, null, idCotizacion, null)) * conTar.getComisionApertura() * auto / 100);
	}
	
	/**
	 * calcula el monto de la comision por la condicion de la tarifa y la parte
	 * financiada del auto
	 * 
	 * @param plazo
	 * @param tarifa
	 * @param auto
	 * @param iva
	 * @return
	 */
	private double mkComAper(Long plazo, Long tarifa, Double auto, Double iva) {
		if (plazo == null || tarifa == null || auto == null)
			return 0;
		CondicionesTarifa conTar = conTarDAO.findMonth(plazo, tarifa);
		return Parser.round((1 + iva) * conTar.getComisionApertura() * auto / 100);
	}

	/**
	 * obtien los montos de los accesorios segun el tipo
	 * 
	 * @param bean
	 */
	protected void getCalAcc(CotizadorBean bean) {
		for (AccesorioFinanciableBean acc : bean.getListAccFinan()) {
			if (acc.getCatAccesoriosFinanciados().getIdAccesorioFinanciado().intValue() == AperturaConstantes.AccesoriosFinanciados.AUTO.getIdAcc().intValue()) {
				double vehi = bean.getVehValor();
				if (bean.getEnganche() > 0) {
					vehi -= bean.getEnganche();
				}

				vehi = Parser.round(vehi);
				acc.setMonto(Double.toString(Parser.round(vehi)));

				continue;
			}
			if (acc.getCatAccesoriosFinanciados().getIdAccesorioFinanciado().intValue() == AperturaConstantes.AccesoriosFinanciados.LOCALIZADOR.getIdAcc().intValue()) {
				acc.setMonto("0");
				if (bean.getPlazo() == 0)
					continue;
				getMontoDB(acc, (long) bean.getPlazo());

				continue;
			}
			if (acc.getCatAccesoriosFinanciados().getIdAccesorioFinanciado().intValue() == AperturaConstantes.AccesoriosFinanciados.SEGURO_ESPECIAL.getIdAcc().intValue()) {
				if (!Parser.isCad(acc.getProveedor())) {
					acc.setMonto("0.00");
				}
				continue;
			}
		}
	}

	/**
	 * interfar y retener el monto en el accesorio financiado
	 * 
	 * @param bean
	 *            accesorio financiado con parametros de venta
	 * @param plazo
	 * @see getMontoDB(Long prov, Long plazo)
	 */
	private void getMontoDB(AccesorioFinanciableBean bean, Long plazo) {
		bean.setMonto(getMontoDB(Parser.mkLong(bean.getProveedor()), plazo) + "");
	}

	/**
	 * obtiene el monto a pagar en la operacion segun el proveedor
	 * 
	 * @param prov
	 *            proveedor de accesorio
	 * @param plazo
	 * @return
	 */
	public double getMontoDB(Long prov, Long plazo) {
		if (prov == null)
			return 0;
		CatPagosLocalizador find = new CatPagosLocalizador();
		find.setCatProveedores(provDAO.findById(prov));
		if (find.getCatProveedores() == null)
			return 0;
		find.setPlazoMax(plazo);
		try {
			find = cplDAO.mkBetter(find);
			if (find == null)
				return 0;
			return find.getMonto();
		} catch (Exception e) {
			catalogaError(e);
		}
		return 0;
	}

	protected AccesorioFinanciableBean getAccesorioFinanBean(List<AccesorioFinanciableBean> accs, int tp) {
		for (AccesorioFinanciableBean acc : accs) {
			if (tp == acc.getCatAccesoriosFinanciados().getIdAccesorioFinanciado().intValue())
				return acc;
		}
		return null;
	}

	protected void mkRsMovto(CotizadorBean bean) {
		log.debug("CARGA LOS DATOS DE LA AGENCIA");
		List<ResidenciaMovtosCotizacion> catRsMovto = rsMovtoCotDAO.findByCotAll(bean.getCotizaDB());
		for (ResidenciaMovtosCotizacion rsMovto : catRsMovto)// int i=0;
		// i<catRsMovto.size();
		// i++)
		{
			for (AccesorioFinanciableBean acc : bean.getListAccFinan()) {
				if (acc.getCatAccesoriosFinanciados().getIdAccesorioFinanciado().intValue() != rsMovto.getId().getCatOpcionesAccesorios().getCatAccesoriosFinanciados().getIdAccesorioFinanciado().intValue())
					continue;
				acc.setMonto(rsMovto.getMonto() + "");
				if (rsMovto.getCatFormaLiquidacion().getIdFormaLiquidacion().intValue() == 1)
					acc.setFinan("S");
				if (rsMovto.getCatFormaLiquidacion().getIdFormaLiquidacion().intValue() == 2)
					acc.setFinan(null);
				if (acc.getCatTiposPago().getIdTipoPago() == 5 || acc.getCatAccesoriosFinanciados().getIdAccesorioFinanciado().intValue() == AperturaConstantes.AccesoriosFinanciados.AUTO.getIdAcc().intValue()) {
					RelPagoProveedor find = new RelPagoProveedor();
					find.setId(new RelPagoProveedorId());
					find.getId().setResidenciaMovtosCotizacion(rsMovto);
					List<RelPagoProveedor> rpps = rppDAO.findBy(find);
					for (RelPagoProveedor rpp : rpps) {
						if (acc.getCatAccesoriosFinanciados().getIdAccesorioFinanciado().intValue() == AperturaConstantes.AccesoriosFinanciados.AUTO.getIdAcc().intValue() || 
								acc.getCatTiposPago().getIdTipoPago().intValue() == 5) {
							acc.setSuplier(rpp.getId().getCatProveedores());
							log.debug("agencia/localiza consultada de la cotizacion actual:"+ rpp.getId().getCatProveedores().getIdProveedor());
						}
					}
				}
			}
		}
	}

	protected boolean changeCot(CotizadorBean bean) {
		if (bean.getCotizaDB() == null)
			return true;
		List<ResidenciaMovtosCotizacion> rmcs = rsMovtoCotDAO.findByCotAll(bean.getCotizaDB());
		bean.setCatMovtoBD(new ArrayList<MovtoBean>());//inicializa accesorios a guardar
		for (ResidenciaMovtosCotizacion rmc : rmcs) {//los accesorios de la cotizacion
			MovtoBean movto = new MovtoBean();
			movto.setMovto(rmc);
			RelPagoProveedor rpp = new RelPagoProveedor();
			rpp.setId(new RelPagoProveedorId());
			rpp.getId().setResidenciaMovtosCotizacion(movto.getMovto());//setea el accesorio que trae de la cotizacion
			List<RelPagoProveedor> rpps = rppDAO.findBy(rpp);			//busca el relPagoProveedor en BD
			for (RelPagoProveedor irpp : rpps) {
				movto.setPgProve(irpp);									//asigna el pagoproveedor que encontro en la consulta
			}
			movto.setSave(false); // got from db
			bean.getCatMovtoBD().add(movto);							//asina el accesorio a CatMovtoDB
		}

		if (bean.getCatMovtoBD() == null)
			return true;
		int cta = 0;
		for (int i = 0; bean.getListAccFinan() != null && i < bean.getListAccFinan().size(); i++) {
			AccesorioFinanciableBean rsMovto = bean.getListAccFinan().get(i);
			Double monto = Parser.mkDouble(rsMovto.getMonto());
			if (monto != null && monto > 0) {
				cta++;
			}
		}
		//SI CAMBIO EL NO DE ACCESORIOS
		if (bean.getCatMovtoBD().size() != cta) {
			return true;
		}
		//SI CAMBIO ALGUNO DE LOS MONTOS DE LOS ACCESORIOS GUARDADOS
		for (int k = 0; k < bean.getCatMovtoBD().size(); k++) // verify
		// bean(screen)
		// vs cot(bd)
		{
			MovtoBean movtoBD = bean.getCatMovtoBD().get(k);
			for (int i = 0; bean.getListAccFinan() != null && i < bean.getListAccFinan().size(); i++) {
				AccesorioFinanciableBean rsMovto = bean.getListAccFinan().get(i);
				if (movtoBD.getMovto().getId().getCatOpcionesAccesorios().getIdOpcionAccesorio().equals(rsMovto.getCatAccesoriosFinanciados().getIdAccesorioFinanciado()) && !movtoBD.getMovto().getMonto().equals(Parser.mkDouble(rsMovto.getMonto()))) {
					return true;
				}
			}
		}
		return false;
	}

	protected void addCondAcc(CotizadorBean bean) {
		HashMap<Long, MovtoBean> accesorios = new HashMap<Long, MovtoBean>();
		
		if (bean.getCatMovtoBD() == null)
			bean.setCatMovtoBD(new ArrayList<MovtoBean>());
		else
			for (int i = 0; i < bean.getCatMovtoBD().size(); i++) {
				MovtoBean rsMovtoBD = bean.getCatMovtoBD().get(i);
				if (!rsMovtoBD.getMovto().getId().getCotizaciones().equals(bean.getCotizaDB())) {
					bean.setCatMovtoBD(new ArrayList<MovtoBean>());
					break;
				}
			}
		
		for(MovtoBean elemento: bean.getCatMovtoBD()) {
			log.debug("AGRega al hash accesorio:" + elemento.getMovto().getId().getCatOpcionesAccesorios().getCatAccesoriosFinanciados().getIdAccesorioFinanciado().intValue());
			accesorios.put(new Long (elemento.getMovto().getId().getCatOpcionesAccesorios().getCatAccesoriosFinanciados().getIdAccesorioFinanciado().intValue()), elemento);
		}
		//por cada accesorio capturado
		for (AccesorioFinanciableBean accesorioCapturado:bean.getListAccFinan()) {//ACCESORIOS FINANCIADOS
			MovtoBean rsMovtoDB = null;
			
			log.debug("Asigna accesorio nuevo:"+accesorioCapturado.getDescAcc());
			if(!accesorios.containsKey(accesorioCapturado.getCatAccesoriosFinanciados().getIdAccesorioFinanciado())) {
				rsMovtoDB = new MovtoBean();
				rsMovtoDB.setMovto(new ResidenciaMovtosCotizacion());
				rsMovtoDB.getMovto().setId(new ResidenciaMovtosCotizacionId());
				rsMovtoDB.getMovto().getId().setCotizaciones(bean.getCotizaDB());//asigna el objeto Cotizaciones
				List<CatOpcionesAccesorios> coas = coaDAO.findByProperty("catAccesoriosFinanciados", cafDAO.findById(accesorioCapturado.getCatAccesoriosFinanciados().getIdAccesorioFinanciado()));
				for (CatOpcionesAccesorios coa : coas) {
					rsMovtoDB.getMovto().getId().setCatOpcionesAccesorios(coa);//Asigna el objeto CatOpcionesAccesortios
				}
				rsMovtoDB.getMovto().setMonto(Double.parseDouble(accesorioCapturado.getMonto()));//asigna el monto
				mngLiquida(accesorioCapturado, rsMovtoDB.getMovto());								//asigna forma liquidacion
				pgSuply(accesorioCapturado, rsMovtoDB);
				
				accesorios.put(accesorioCapturado.getCatAccesoriosFinanciados().getIdAccesorioFinanciado(), rsMovtoDB);
			}else {
				rsMovtoDB= accesorios.remove(accesorioCapturado.getCatAccesoriosFinanciados().getIdAccesorioFinanciado());
				
				rsMovtoDB.getMovto().setMonto(Double.parseDouble(accesorioCapturado.getMonto()));//asigna el monto
				mngLiquida(accesorioCapturado, rsMovtoDB.getMovto());								//asigna forma liquidacion
				pgSuply(accesorioCapturado, rsMovtoDB);
				
				accesorios.put(accesorioCapturado.getCatAccesoriosFinanciados().getIdAccesorioFinanciado(), rsMovtoDB);
			}
				
		}
		bean.setCatMovtoBD(new ArrayList<MovtoBean>());
		for (MovtoBean dato : accesorios.values()) {
			log.debug("datos en la lista:" + dato.getMovto().getId().getCatOpcionesAccesorios().getIdOpcionAccesorio());
//			MovtoBean rsMovtoDB = null;
//			rsMovtoDB= accesorios.remove(key);
			bean.getCatMovtoBD().add(dato);;
		}
	}

	private void pgSuply(AccesorioFinanciableBean acc, MovtoBean movto) {
		if (acc.getCatAccesoriosFinanciados().getIdAccesorioFinanciado().intValue() == AperturaConstantes.AccesoriosFinanciados.COMISION_APERTURA.getIdAcc().intValue() && acc.getCatTiposPago().getIdTipoPago() == 8)
			return;
		if (movto.getPgProve() == null)
			movto.setPgProve(new RelPagoProveedor());
		if (movto.getPgProve().getId() == null)
			movto.getPgProve().setId(new RelPagoProveedorId());
		Long id = Parser.mkLong(acc.getProveedor());
		if (id != null && id > 0) {
			movto.getPgProve().getId().setCatProveedores(provDAO.findById(id));
			log.debug("ASigna en objeto del accesorio:"+acc.getCatAccesoriosFinanciados().getIdAccesorioFinanciado().intValue()  +"para guardar el proveedor:" + id);
		}
		movto.getPgProve().getId().setResidenciaMovtosCotizacion(movto.getMovto());
	}

	private void mngLiquida(AccesorioFinanciableBean rsMovto, ResidenciaMovtosCotizacion rsMovtoBD) {
		rsMovtoBD.setCatFormaLiquidacion(new CatFormaLiquidacion());//aqui se mete el nuevo accesorio
		if (rsMovto.getFinan() != "N" && (rsMovto.getCatTiposPago().getIdTipoPago() == 3 || rsMovto.getCatTiposPago().getIdTipoPago() == 5 && rsMovto.getFinan() != null || (rsMovto.getCatTiposPago().getIdTipoPago() == 1 && rsMovto.getFinan() != null))) {
			rsMovtoBD.setCatFormaLiquidacion(new CatFormaLiquidacion(1L));
		}
		if (rsMovto.getCatTiposPago().getIdTipoPago() == 2 || (rsMovto.getCatTiposPago().getIdTipoPago() == 1 && rsMovto.getFinan() == null || rsMovto.getFinan() == "N") || rsMovto.getCatTiposPago().getIdTipoPago() == 5 && (rsMovto.getFinan() == null || rsMovto.getFinan() == "N")) {
			rsMovtoBD.setCatFormaLiquidacion(new CatFormaLiquidacion(2L));
		}
	}

	/**
	 * metodo que lista los accesorios por tipo, tp 0 suma los accesorias
	 * finaciados tp 1 suma los accesorios pagados en efectivos tp 2 es pagos de
	 * seguros
	 * 
	 * @param accs
	 * @param tp
	 * @return
	 */
	public List<AccesorioFinanciableBean> mkLstAccTp(List<AccesorioFinanciableBean> accs, int tp) {
		List<AccesorioFinanciableBean> raccs = new ArrayList<AccesorioFinanciableBean>();
		for (AccesorioFinanciableBean accBean : accs) {
			Double monto = Parser.mkDouble(accBean.getMonto());
			if (monto == null || monto.doubleValue() == 0) {
				continue;
			}
			if (accBean.getFinan() == null
					&& ((accBean.getCatTiposPago().getIdTipoPago() == 5 && accBean.getCatAccesoriosFinanciados().getIdAccesorioFinanciado().intValue() == AperturaConstantes.AccesoriosFinanciados.SEGURO_ESPECIAL.getIdAcc().intValue()) || (accBean.getCatTiposPago().getIdTipoPago() == 1 && accBean
							.getCatAccesoriosFinanciados().getIdAccesorioFinanciado().intValue() == AperturaConstantes.AccesoriosFinanciados.SEGURO_AUTO.getIdAcc().intValue()))) {
				accBean.setFinan("N");
			}
			if (tp == 2
					&& ((accBean.getCatTiposPago().getIdTipoPago() == 5 && accBean.getCatAccesoriosFinanciados().getIdAccesorioFinanciado().intValue() == AperturaConstantes.AccesoriosFinanciados.SEGURO_ESPECIAL.getIdAcc().intValue()) || (accBean.getCatTiposPago().getIdTipoPago() == 1 && accBean
							.getCatAccesoriosFinanciados().getIdAccesorioFinanciado().intValue() == AperturaConstantes.AccesoriosFinanciados.SEGURO_AUTO.getIdAcc().intValue()))) {
				if (accBean.getFinan() != null) {
					if (!accBean.getFinan().equals("S")) {
						raccs.add(accBean);
					}
				} else {
					raccs.add(accBean);
				}
			} else if ((tp == 0 && (accBean.getCatTiposPago().getIdTipoPago() == 3 || (accBean.getCatTiposPago().getIdTipoPago() == 5 && accBean.getFinan().equals("S")) || (accBean.getCatTiposPago().getIdTipoPago() == 1 && accBean.getFinan() != null && accBean.getFinan().equals("S"))))
					|| (tp == 1 && ((accBean.getCatTiposPago().getIdTipoPago() == 5 && !accBean.getFinan().equals("S")) && accBean.getCatAccesoriosFinanciados().getIdAccesorioFinanciado().intValue() != AperturaConstantes.AccesoriosFinanciados.SEGURO_ESPECIAL.getIdAcc().intValue()
							|| (accBean.getCatTiposPago().getIdTipoPago() == 2) || (accBean.getCatTiposPago().getIdTipoPago() == 1 && accBean.getCatAccesoriosFinanciados().getIdAccesorioFinanciado().intValue() != AperturaConstantes.AccesoriosFinanciados.SEGURO_AUTO.getIdAcc().intValue() && (accBean
							.getFinan() == null || accBean.getFinan().equals("N")))))
							||(tp == 0 && ( accBean.getCatAccesoriosFinanciados().getIdAccesorioFinanciado().intValue()==11))
					) {
				raccs.add(accBean);
			}
			/*
			 * if(accBean.getFinan() == "N" &&
			 * ((accBean.getCatTiposPago().getIdTipoPago()== 5 &&
			 * accBean.getCatAccesoriosFinanciados
			 * ().getIdAccesorioFinanciado().intValue() ==
			 * AperturaConstantes.AccesoriosFinanciados
			 * .SEGURO_ESPECIAL.getIdAcc().intValue()) ||
			 * (accBean.getCatTiposPago().getIdTipoPago()== 1 &&
			 * accBean.getCatAccesoriosFinanciados
			 * ().getIdAccesorioFinanciado().intValue() ==
			 * AperturaConstantes.AccesoriosFinanciados
			 * .SEGURO_AUTO.getIdAcc().intValue()))) { accBean.setFinan(null); }
			 */
		}
		return raccs;
	}

	/**
	 * metodo calcula la suma depediendo de tp tp 0 suma los accesorias
	 * finaciados tp 1 suma los accesorios pagados en efectivos tp 2 es pagos de
	 * seguros
	 * 
	 * @param accs
	 * @param tp
	 * @return
	 */
	public double mkMontoTp(List<AccesorioFinanciableBean> accs, int tp) // 0
	// finan,
	// 1
	// cash,
	// 2
	// cash
	// pay
	// for
	// insurance
	{
		double solve = 0;
		for (AccesorioFinanciableBean accBean : mkLstAccTp(accs, tp)) {
			solve += Parser.doubleStr(accBean.getMonto());
		}
		return solve;
	}

	/**
	 * genera los parametros en los que puede ser vendido el accesorio
	 * 
	 * @param acc
	 * @param accBean
	 */
	private void mkTAcc(CatAccesoriosFinanciados acc, AccesorioFinanciableBean accBean) {
		List<CatOpcionesAccesorios> catOptAcc = coaDAO.findByProperty("catAccesoriosFinanciados", acc);

		if (accBean.getFrecuencias() == null)
			accBean.setFrecuencias(new ArrayList<CatFrecuencias>());
		if (catOptAcc == null || catOptAcc.size() == 0)
			return;

		CatOpcionesAccesorios optAcc = catOptAcc.get(0);
		accBean.setCatTiposPago(optAcc.getCatTiposPago()); // payment set type
		accBean.setCatAccesoriosFinanciados(optAcc.getCatAccesoriosFinanciados()); // payment
		// id
		// option
		for (CatOpcionesAccesorios fsAcc : catOptAcc) // for(int i=0;
		// i<catOptAcc.size();
		// i++)
		{
			accBean.getFrecuencias().add(fsAcc.getCatFrecuencias()); // payment
			// frequency
		}
		if (accBean.getCatTiposPago().getIdTipoPago() == 5) {
			accBean.setProveedores(mkProvAcc(accBean.getCatAccesoriosFinanciados()));
		}
	}

	protected List<ClaveDescripcion> mkProvRfcAcc(CatAccesoriosFinanciados acc) {
		List<ClaveDescripcion> provs = new ArrayList<ClaveDescripcion>();
		List<RelAccFinanProv> rafps = rafpDAO.findByProperty("id.catAccesoriosFinanciados", acc);
		for (RelAccFinanProv rafp : rafps) {
			provs.add(new ClaveDescripcion(rafp.getId().getCatProveedores().getIdProveedor(), rafp.getId().getCatProveedores().getProvRfc()));
		}
		return provs;
	}
	
	protected List<ClaveDescripcion> mkProvRfcAcc2(CatAccesoriosFinanciados acc) {
		List<ClaveDescripcion> provs = rafpDAO.findByProperty2("id.catAccesoriosFinanciados", acc);
		Collections.sort(provs);
		return provs;
	}

	/**
	 * genera la lista de provedores por accesorio make supliers by accesory
	 * 
	 * @param acc
	 * @return
	 */
	protected List<ClaveDescripcion> mkProvAcc(CatAccesoriosFinanciados acc) {
		List<ClaveDescripcion> provs = new ArrayList<ClaveDescripcion>();
		List<RelAccFinanProv> rafps = rafpDAO.findByATAcc(acc);
		for (RelAccFinanProv rafp : rafps) {
			provs.add(new ClaveDescripcion(rafp.getId().getCatProveedores().getIdProveedor(), rafp.getId().getCatProveedores().getNombre()));
		}
		Collections.sort(provs);
		return provs;
	}
	
	protected List<ClaveDescripcion> mkProvAcc2(CatAccesoriosFinanciados acc) {
		List<ClaveDescripcion> provs = rafpDAO.findByProperty3("id.catAccesoriosFinanciados", acc);
		Collections.sort(provs);
		return provs;
	}
	
}
