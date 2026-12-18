package finanmadrid.dominio.operaciones;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.beans.apertura.cotizador.AccesorioFinanciableBean;
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.HqlFilter;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.amortizaciones.SaldosAccesoriosFinanNiveladosHqlFilter;
import finanmadrid.persistencia.filters.amortizaciones.SaldosAccesoriosFinanNiveladosSqlFilter;
import finanmadrid.persistencia.filters.amortizaciones.SaldosAccesoriosFinanciadosHqlFilter;
import finanmadrid.persistencia.filters.operaciones.AccesoriosFinanHqlFilter;
import finanmadrid.persistencia.filters.operaciones.RelAccFinanProvHqlFilter;
import finanmadrid.persistencia.filters.solicitud.AccesoriosFinanciadosSqlFilter;
import finanmadrid.persistencia.pojo.CatAccesoriosFinanciados;
import finanmadrid.persistencia.pojo.CatFrecuencias;
import finanmadrid.persistencia.pojo.CatOpcionesAccesorios;
import finanmadrid.persistencia.pojo.RelAccFinanProv;
import finanmadrid.persistencia.pojo.SqlAccesorios;
import finanmadrid.persistencia.pojo.SqlDatosOperacion;
import finanmadrid.persistencia.pojo.SqlSaldosVidaAutoNivelados;
import finanmadrid.persistencia.pojo.amortizacion.SqlSaldosVidaAutoCapital;
import finanmadrid.persistencia.servicios.CatalogosService;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * 
 * @author MCHAVEZ
 * Manejador de Accesorios usando la nueva arquitectura
 * Generar los accesorios financiados
 */
@SuppressWarnings("unchecked")
public class AccesoriosFinanManejador extends SiafaManejador implements AccesoriosFinanService {
	private static Log log = LogFactory.getLog(AccesoriosFinanManejador.class);
	
	private FilterService filterService;
	private CatalogosService catalogosService;;
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.operaciones.AccesoriosFinanService#consultaAccFinan()
	 */
	@Override
	public List<AccesorioFinanciableBean> consultaAccFinan() throws FinanMadridException {
		AccesoriosFinanHqlFilter accFinanHqlFilter = new AccesoriosFinanHqlFilter();
		List<CatAccesoriosFinanciados> catAccFinan = (List<CatAccesoriosFinanciados>) filterService.findByHqlFilter(accFinanHqlFilter);
		List<AccesorioFinanciableBean> catAccFinanBean = new ArrayList<AccesorioFinanciableBean>();
//		CatParametros valorEstetica = (CatParametros) findUniqueByProperty("descripcion", "MONTO_GARANTIA_ESTETICA", CatParametros.class);
		for (CatAccesoriosFinanciados acc : catAccFinan) {
			if(acc.getIdAccesorioFinanciado().intValue()==AperturaConstantes.AccesoriosFinanciados.PLUS_KEY.getIdAcc().intValue()) {
				continue;
			}
			AccesorioFinanciableBean accBean = new AccesorioFinanciableBean();
			mkTAcc(acc, accBean);
//			if(acc.getIdAccesorioFinanciado().intValue()==10)
//				accBean.setMonto("$"+ valorEstetica.getValor() + ".00");
			accBean.setFinan("S");
			catAccFinanBean.add(accBean);
		}
		return catAccFinanBean;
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
	{
		double solve = 0;
		for (AccesorioFinanciableBean accBean : mkLstAccTp(accs, tp)) {
			solve += Parser.doubleStr(accBean.getMonto());
		}
		return solve;
	}
	
	/*
	 * 
	 */
	@Override
	public List<AccesorioFinanciableBean> mkAccFinan() throws FinanMadridException {
		try {
			//List<CatAccesoriosFinanciados> catAccFinan = cafDAO.findAll();
			List<CatAccesoriosFinanciados> catAccFinan = (List<CatAccesoriosFinanciados>) catalogosService.findCatalog(CatAccesoriosFinanciados.class);
			List<AccesorioFinanciableBean> catAccFinanBean = new ArrayList<AccesorioFinanciableBean>();
			for (CatAccesoriosFinanciados acc : catAccFinan) {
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
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.operaciones.AccesoriosFinanService#mkSAcces(java.lang.String, int, java.util.List)
	 */
	@Override
	public void mkSAcces(String sacc, int tp, List<AccesorioFinanciableBean> accBeans)
	{
		String accs[] = sacc.split("\\|");
		if (accs == null || accs.length == 0)
			return;
		for (String acc : accs)// acc-monto
		{
			String dets[] = acc.split("-");
			if (dets.length < 2)
				continue;
			mkAccBean(dets[0], dets[1], accBeans, tp);
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.operaciones.AccesoriosFinanService#consultarAccesoriosFinanciados(java.lang.Long)
	 */
	@Override
	public SqlAccesorios consultarAccesoriosFinanciados(final Long idProsOper) throws FinanMadridException {
		
		try {
	    	AccesoriosFinanciadosSqlFilter filter = new AccesoriosFinanciadosSqlFilter(idProsOper);
	    	filter.setUniqueOperation(UniqueOperation.single());
	    	SqlAccesorios accesorios = (SqlAccesorios) filterService.getUniqueResultBySqlFilter(filter);
	    	return accesorios;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException();
		}
	}
	
	
	public SqlDatosOperacion consultarSaldosAccesoriosFinanciados(final Long idOper) throws FinanMadridException {
		log.debug("Consultando saldo de accesorios financiados...");
		try {
	    	HqlFilter filter = new SaldosAccesoriosFinanciadosHqlFilter(idOper);
	    	filter.setUniqueOperation(UniqueOperation.single());
	    	SqlDatosOperacion datosOperacion = (SqlDatosOperacion) filterService.getUniqueResultByHqlFilter(filter);
	    	return datosOperacion;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al consultar saldo de accesorios financiados.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.operaciones.AccesoriosFinanService#consultarSaldosAccesoriosFinanciados(java.lang.Long, java.lang.Long)
	 */
	@Override
	public SqlDatosOperacion consultarSaldosAccesoriosFinanciados(final Long idOper, final Long numeroRecibo) throws FinanMadridException {
		log.debug("Consultando saldo de accesorios financiados...");
		try {
	    	HqlFilter filter = new SaldosAccesoriosFinanciadosHqlFilter(idOper, numeroRecibo);
	    	filter.setUniqueOperation(UniqueOperation.single());
	    	SqlDatosOperacion datosOperacion = (SqlDatosOperacion) filterService.getUniqueResultByHqlFilter(filter);
	    	return datosOperacion;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al consultar saldo de accesorios financiados.");
		}
	}
	
	public SqlSaldosVidaAutoNivelados consultarSaldosVidaAutoNivelado(final Long idOper, final Long numeroRecibo) throws FinanMadridException {
		log.debug("Consultando saldo de accesorios financiados...");
		try {
	    	HqlFilter filter = new SaldosAccesoriosFinanNiveladosHqlFilter(idOper, numeroRecibo);
	    	filter.setUniqueOperation(UniqueOperation.single());
	    	SqlSaldosVidaAutoNivelados datos = (SqlSaldosVidaAutoNivelados) filterService.getUniqueResultByHqlFilter(filter);
	    	return datos;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al consultar saldo de accesorios financiados.");
		}
	}
	
	public List<SqlSaldosVidaAutoCapital> consultarSaldosVidaAutoNiveladoSql(final Long idOper, final Long numeroRecibo) throws FinanMadridException {
		log.debug("Consultando saldo de accesorios financiados...");
		try {
			
			SaldosAccesoriosFinanNiveladosSqlFilter  filter =new SaldosAccesoriosFinanNiveladosSqlFilter(idOper, numeroRecibo);
			List <SqlSaldosVidaAutoCapital> datosList = (List <SqlSaldosVidaAutoCapital>) filterService.findBySqlFilter(filter);
			return datosList;
			
	  } catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al consultar saldo de accesorios financiados.");
		}
	}

	/**
	 * genera los parametros en los que puede ser vendido el accesorio
	 * 
	 * @param acc
	 * @param accBean
	 */
	private void mkTAcc(CatAccesoriosFinanciados acc, AccesorioFinanciableBean accBean) {
		//List<CatOpcionesAccesorios> catOptAcc = coaDAO.findByProperty("catAccesoriosFinanciados", acc);
		List<CatOpcionesAccesorios> catOptAcc = (List<CatOpcionesAccesorios>) findByProperty("catAccesoriosFinanciados", acc, CatOpcionesAccesorios.class);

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
	
	/**
	 * Genera la lista de provedores por accesorio
	 * 
	 * @param acc
	 * @return provs
	 */
	private List<ClaveDescripcion> mkProvAcc(CatAccesoriosFinanciados acc) {
		List<ClaveDescripcion> provs = new ArrayList<ClaveDescripcion>();
		try {
			RelAccFinanProvHqlFilter relFinanProvHqlFilter = new RelAccFinanProvHqlFilter(acc);
			//List<RelAccFinanProv> rafps = rafpDAO.findByATAcc(acc);
			List<RelAccFinanProv> rafps = (List<RelAccFinanProv>) filterService.findByHqlFilter(relFinanProvHqlFilter);
			for (RelAccFinanProv rafp : rafps) {
				provs.add(new ClaveDescripcion(rafp.getId().getCatProveedores().getIdProveedor(), rafp.getId().getCatProveedores().getNombre()));
			}
//			Parser.orderLNV(provs);
			Collections.sort(provs);
			return provs;
		} catch (FinanMadridException e) {
			e.printStackTrace();
		}
		return provs;
	}
	
	/**
	 * actualiza el accesorio de la lista segun el identificador
	 * 
	 * @param acc
	 * @param monto
	 * @param accBeans
	 * @param tp
	 *            (tipo financiamiento)
	 */
	private void mkAccBean(String acc, String monto, List<AccesorioFinanciableBean> accBeans, int tp) {
		Long idAcc = Parser.mkLong(acc);
		if (idAcc == null)
			return;
		for (AccesorioFinanciableBean accBean : accBeans) {
			if (!accBean.getCatAccesoriosFinanciados().getIdAccesorioFinanciado().equals(idAcc))
				continue;
			if (tp == 0)
				accBean.setFinan("S");
			else
				accBean.setFinan("N");
			accBean.setMonto(monto);
			return;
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
	private List<AccesorioFinanciableBean> mkLstAccTp(List<AccesorioFinanciableBean> accs, int tp) {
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
							.getFinan() == null || accBean.getFinan().equals("N")))))) {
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
	public List<ClaveDescripcion> consultarValoresLocalizador(CatAccesoriosFinanciados acc) {
		return mkProvAcc(acc);
	}
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	public void setCatalogosService(CatalogosService catalogosService) {
		this.catalogosService = catalogosService;
	}


	
}
