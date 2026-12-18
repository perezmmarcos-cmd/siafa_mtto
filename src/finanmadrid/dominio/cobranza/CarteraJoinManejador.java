package finanmadrid.dominio.cobranza;

import hildebrando.framework.util.hql.SqlBean;
import hildebrando.framework.util.hql.SqlBean.SqlConds;

import java.util.List;

import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.comun.dominio.Str;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.ext.sqlQuery.SourceSqlParameters;
import finanmadrid.persistencia.filters.SqlFilterProperties;
import finanmadrid.persistencia.pojo.Cartera;
import finanmadrid.persistencia.pojo.Cobradores;
import finanmadrid.persistencia.pojo.DetalleCartera;
import finanmadrid.persistencia.pojo.EmpresasCartera;
import finanmadrid.persistencia.pojo.Fisicas;
import finanmadrid.persistencia.pojo.Morales;
import finanmadrid.persistencia.pojo.RelDetalleCartera;
import finanmadrid.persistencia.pojo.SqlOperacionesCliente;
import finanmadrid.persistencia.servicios.FilterService;

@SuppressWarnings("unchecked")
public class CarteraJoinManejador extends SiafaManejador implements CarteraJoinService
{
	private CatalogosCobranzaService catalogosCobranza;
	private FilterService filterService;
	
	private void updRelDetalleCarte(SqlOperacionesCliente soc, Short idCartera, Integer idEmpresa, Integer idCobrador)
	{
		RelDetalleCartera rdc = (RelDetalleCartera) 
			findUniqueByProperty("detalleCartera.id.fmatfTHistoricoCartera.activa = 'S' and model.detalleCartera.id.operaciones.idOper", soc.getIdOper(), RelDetalleCartera.class);
		if(rdc == null)
			return;
		if(idCartera != null)
		{
			Cartera carte = (Cartera) findById(idCartera, Cartera.class);
			if(carte != null)
			{
				rdc.getDetalleCartera().setCartera(carte);
			}
		}
		if(idEmpresa != null)
		{
			EmpresasCartera empresa = (EmpresasCartera) findById(idEmpresa, EmpresasCartera.class);
			if(empresa != null)
			{
				rdc.setEmpresasCartera(empresa);
			}
		}		
		if(idCobrador != null)
		{
			Cobradores cobra = (Cobradores) findById(idCobrador, Cobradores.class);
			if(cobra != null)
			{
				rdc.setCobradores(cobra);
			}
		}
		guardar(rdc.getDetalleCartera());
		guardar(rdc);
	}
	
	public void guardarIntegracion(List<SqlOperacionesCliente> lstIntegra) 
	{
		if (lstIntegra.isEmpty())
			return;
		for(SqlOperacionesCliente soc : lstIntegra)
		{
			updRelDetalleCarte(soc, Parser.mkShort(soc.getCboCartera()), Parser.mkInteger(soc.getCboEmpresa()),Parser.mkInteger(soc.getCboCobrador()));
		}
	}

	public Object findPerson(String rfc) {
		List<Fisicas> fis = (List<Fisicas>) findByProperty("rfc", rfc, Fisicas.class);
		if (!fis.isEmpty()) 
		{
			for (Fisicas fi : fis) 
			{
				return fi;
			}
		}
		List<Morales> mos = (List<Morales>) findByProperty("rfc", rfc, Morales.class);
		if (!mos.isEmpty()) 
		{
			for (Morales mo : mos) 
			{
				return mo;
			}
		}
		return null;
	}
	
	public List<SqlOperacionesCliente> findSpread(String rfc) throws FinanMadridException 
	{
		SqlFilterProperties filter = new SqlFilterProperties(
				SqlOperacionesCliente.class,
				SourceSqlParameters.cobranzaJoinRDAO, 
				"cobranzaJoin");
		if (!Str.esVacio(rfc)) 
		{
			SqlBean param = new SqlBean();
			param.setName("gt.rfc");
			param.setCond(SqlConds.EQ);
			param.setVo("'" + rfc + "'");
			filter.getOptional().add(param);
		}
		List<SqlOperacionesCliente> operas = (List<SqlOperacionesCliente>) filterService.findBySqlFilter(filter);
		if (Str.esVacio(rfc))
			return operas;
		List<NombreValor> cartes = catalogosCobranza.getCatasDB()[1];
		List<NombreValor> empresas = null;
		List<NombreValor> cobras = null;
		Cobradores cobraCommon= null;
		Cartera carteCommon = null;
		for (SqlOperacionesCliente opera : operas) 
		{
			if(cobraCommon == null)
			{
				cobraCommon = opera.getCobradores();
				cobras = catalogosCobranza.mkCatCobraEmp(cobraCommon.getEmpresasCartera().getIdEmpresaCartera().toString());
			}
			DetalleCartera dc = (DetalleCartera) 
				findUniqueByProperty("id.fmatfTHistoricoCartera.activa = 'S' and model.id.operaciones.idOper", opera.getIdOper(), DetalleCartera.class);
			if(carteCommon == null)
			{
				carteCommon = dc.getCartera();
				empresas = catalogosCobranza.mkCatEmpsCarte(String.valueOf(carteCommon.getIdCartera()));
			}
			opera.setLstCarte(cartes);
			opera.setLstEmp(empresas);
			opera.setLstCobra(cobras);
			opera.setCboCartera(carteCommon.getIdCartera() + "");
			opera.setCboEmpresa(cobraCommon.getEmpresasCartera().getIdEmpresaCartera() + "");
			opera.setCboCobrador(cobraCommon.getIdCobrador() + "");
		}
		return operas;
	}

	public CatalogosCobranzaService getCatalogosCobranza() 
	{
		return catalogosCobranza;
	}

	public void setCatalogosCobranza(CatalogosCobranzaService catalogosCobranza) 
	{
		this.catalogosCobranza = catalogosCobranza;
	}

	public FilterService getFilterService() {
		return filterService;
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}	
}