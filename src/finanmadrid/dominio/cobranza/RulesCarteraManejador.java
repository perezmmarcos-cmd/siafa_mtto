package finanmadrid.dominio.cobranza;

import hildebrando.framework.util.hql.SqlBean;
import hildebrando.framework.util.hql.SqlBean.SqlConds;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.fmm.parametros.IndiceParametros;
import org.fmm.parametros.ParametrosSistema;

import finanmadrid.beans.cobranza.CarteraBean;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.ext.sqlQuery.SourceSqlParameters;
import finanmadrid.persistencia.filters.SqlFilterProperties;
import finanmadrid.persistencia.pojo.Cartera;
import finanmadrid.persistencia.pojo.Cobradores;
import finanmadrid.persistencia.pojo.Domicilios;
import finanmadrid.persistencia.pojo.EmpresasCartera;
import finanmadrid.persistencia.pojo.SaldosImpagados;
import finanmadrid.persistencia.servicios.CatalogosService;
import finanmadrid.persistencia.servicios.FilterService;
import finanmadrid.util.singleton.SingleCatParametros;

@SuppressWarnings("unchecked")
public class RulesCarteraManejador extends CobranzaManejador implements RulesCobranzaService 
{	
	private CatalogosService catalogosService;
	private FilterService filterService;
	
	protected enum TipoCartera{
		STATUS(1L),
		ZONA(2L),
		MONTO(3L),
		IMPAGADOS(4L),
		GENERAL(5L),
		ESPECIAL(6L);
		private Long id;
		private TipoCartera(Long id)
		{
			this.id = id;
		}
		public Long getId() {
			return id;
		}
		public static TipoCartera getTipo(Long id)
		{
			for(TipoCartera tp : TipoCartera.values())
			{
				if(tp.getId().equals(id))
					return tp; 
			}
			return null;
		}
	}
	
	/**
	 * mapa empresas y sus operaciones relacionadas
	 * @return
	 */
	protected List<EmpresasCartera> mkEmpresasCarte(Cartera carte) throws FinanMadridException
	{
		if(carte == null || carte.getIdCartera() == null)
			return new ArrayList<EmpresasCartera>();
		SqlFilterProperties vpdFilter = new SqlFilterProperties(EmpresasCartera.class, SourceSqlParameters.sqlCobranzaPagosRDAO, "empCobra");
		vpdFilter.addRequiredParameter("idCarte", carte.getIdCartera());
		return (List<EmpresasCartera>) filterService.findBySqlFilter(vpdFilter);
	}
	
	/**
	 * listar los cobradores activos por empresa
	 * @param idEmpresa
	 * @return
	 */
	protected List<Cobradores> findCobraActEmp(String idEmpresa) throws FinanMadridException
	{
		if(idEmpresa == null)
		{
			return new ArrayList<Cobradores>();
		}
		SqlFilterProperties vpdFilter = new SqlFilterProperties(Cobradores.class, SourceSqlParameters.cobranzaRDAO, "cobrasAct");
		//vpdFilter.addRequiredParameter("ec", idEmpresa);
		SqlBean param = new SqlBean();
		param.setName("c.id_empresa_cartera");
		param.setCond(SqlConds.IN);
		param.setVo("("+idEmpresa+")");
		vpdFilter.addOptional(param);
		
		return (List<Cobradores>) filterService.findBySqlFilter(vpdFilter);
	}
	
	/**
	 * listar los cobradores activos por empresa menos visitador
	 * @param idEmpresa
	 * @return
	 */
	protected List<Cobradores> findCobraActEmpSinV(String idEmpresa) throws FinanMadridException
	{
		if(idEmpresa == null)
		{
			return new ArrayList<Cobradores>();
		}
		SqlFilterProperties vpdFilter = new SqlFilterProperties(Cobradores.class, SourceSqlParameters.cobranzaRDAO, "cobradoresSinVisitador");
		//vpdFilter.addRequiredParameter("ec", idEmpresa);
		SqlBean param = new SqlBean();
		param.setName("c.id_empresa_cartera");
		param.setCond(SqlConds.IN);
		param.setVo("("+idEmpresa+")");
		vpdFilter.addOptional(param);
		
		SqlBean paramVisitador = new SqlBean();
		paramVisitador.setName("cp.cve_perfil");
		paramVisitador.setCond(SqlConds.NE);
//		paramVisitador.setVo(SingleCatParametros.getInstance().getPerfilVisitador());
		paramVisitador.setVo(ParametrosSistema.obtenerValorLong(IndiceParametros.PERFIL_VISITADOR));
		vpdFilter.addOptional(paramVisitador);
		
		return (List<Cobradores>) filterService.findBySqlFilter(vpdFilter);
	}	
	/**
	 * listar los cobradores activos por empresa
	 * @param idEmpresa
	 * @return
	 */
	protected List<Cobradores> findCobraActEmpPerfil(String idEmpresa,Long idUsuario) throws FinanMadridException
	{
		if(idEmpresa == null)
		{
			return new ArrayList<Cobradores>();
		}
		SqlFilterProperties vpdFilter = new SqlFilterProperties(Cobradores.class, SourceSqlParameters.cobranzaRDAO, "cobrasAct");
		//vpdFilter.addRequiredParameter("ec", idEmpresa);
		SqlBean param = new SqlBean();
		param.setName("c.id_empresa_cartera");
		param.setCond(SqlConds.IN);
		param.setVo("("+idEmpresa+")");
		vpdFilter.addOptional(param);
		param = new SqlBean();		
		param.setName("cu.id_usuario");
		param.setCond(SqlConds.EQ);
		param.setVo(idUsuario);
		vpdFilter.addOptional(param);
		return (List<Cobradores>) filterService.findBySqlFilter(vpdFilter);
	}
	
	
	/**
	 * mapa carteras
	 * @return
	 */
	protected HashMap<TipoCartera,List<Cartera>> mkTpCartes()
	{
		HashMap<TipoCartera,List<Cartera>> tcartes = new HashMap<TipoCartera, List<Cartera>>();
		try{
			List<Cartera> cartes = (List<Cartera>)catalogosService.findCatalog(Cartera.class);
			for(Cartera carte : cartes)
			{
				TipoCartera tc = TipoCartera.getTipo(carte.getCatCartera().getIdTipoCartera());
				if(tc == null)
					continue;
				if(!tcartes.containsKey(tc))
				{
					tcartes.put(tc, new ArrayList<Cartera>());
				}
				List<Cartera> hcartes = tcartes.get(tc);
				hcartes.add(carte);
			}
		}catch(Exception e){
			
		}
		return tcartes;
	}
	
	public void cataloger(SaldosImpagados impa, Domicilios dom, HashMap<TipoCartera,List<Cartera>> tcartes, HashMap<Short, List<CarteraBean>> cartes) 
		throws FinanMadridException
	{
		if((impa.getSaldosImpagados() == null || impa.getSaldosImpagados().intValue() == 0) && (impa.getRecibosImpagados() == null || impa.getRecibosImpagados().intValue() == 0))
			return;
		CarteraBean carte = mkCartera(impa, dom);
		if(carte == null)
			return;
		inCarte(carte, tcartes);
		if(carte.getCartera() == null || carte.getCartera().getIdCartera() == null)
		{
			return;
		}
		if(!cartes.containsKey(carte.getCartera().getIdCartera()))
		{
			cartes.put(carte.getCartera().getIdCartera(), new ArrayList<CarteraBean>());
		}
		List<CarteraBean> opersCarte = cartes.get(carte.getCartera().getIdCartera());
		opersCarte.add(carte);
	}
	
	private boolean inCarte(CarteraBean cartera, TipoCartera tpc, HashMap<TipoCartera,List<Cartera>> tcartes)
	{
		List<Cartera> cartes = tcartes.get(tpc);
		for(Cartera carte : cartes)
		{
			double param = carte.getParametro() != null ? carte.getParametro() : 0;
			switch(tpc)
			{
				case STATUS:
					if(param  == cartera.getStatus().getCveStatus().doubleValue())
					{
						cartera.setCartera(carte);
						return true;
					}
					break;
				case ZONA:
					if(param  == cartera.getZona().getCveEstado().doubleValue())
					{
						cartera.setCartera(carte);
						return true;
					}
					break;
				case MONTO:
					if(param  > cartera.getMonto())
					{
						cartera.setCartera(carte);
						return true;
					}
					break;
				case IMPAGADOS:
					if(param  == cartera.getImpagados().doubleValue())
					{
						cartera.setCartera(carte);
						return true;
					}
					break;
				case GENERAL:
				case ESPECIAL:
					cartera.setCartera(carte);
					return true;
			}
		}
		return false;
	}
		
	private void inCarte(CarteraBean carte, HashMap<TipoCartera,List<Cartera>> tcartes)
	{
		if(inCarte(carte, TipoCartera.STATUS, tcartes))
			return;
		if(inCarte(carte, TipoCartera.MONTO, tcartes))
			return;
		if(inCarte(carte, TipoCartera.ZONA, tcartes))
			return;
		if(inCarte(carte, TipoCartera.IMPAGADOS, tcartes))
			return;
		inCarte(carte, TipoCartera.GENERAL, tcartes);
	}

	/**
	 * crea el bean de la operacion a ser asignada en las carteras
	 * @param impa
	 * @return
	 */
	private CarteraBean mkCartera(SaldosImpagados impa, Domicilios dom) throws FinanMadridException
	{
		if(impa == null)
			return null;
		CarteraBean carte = new CarteraBean();
		carte.setImpa(impa);
		if(dom != null)
		{
			if(dom.getCatEstados() != null)
				carte.setZona(dom.getCatEstados());
			if(dom.getCatCiudades() != null)
				carte.setSubzona(dom.getCatCiudades());
		}
		return carte;
	}
	public CatalogosService getCatalogosService() {
		return catalogosService;
	}
	public void setCatalogosService(CatalogosService catalogosService) {
		this.catalogosService = catalogosService;
	}
	public FilterService getFilterService() {
		return filterService;
	}
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
}
