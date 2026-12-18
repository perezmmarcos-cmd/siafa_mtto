package finanmadrid.dominio.operaciones;

import hildebrando.framework.util.hql.PagerBean;
import hildebrando.framework.util.hql.SqlBean;
import hildebrando.framework.util.hql.SqlBean.SqlConds;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.fmm.parametros.IndiceParametros;
import org.fmm.parametros.ParametrosSistema;

import finanmadrid.comun.dominio.Decora;
import finanmadrid.comun.dominio.Manejador;
import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.persistencia.ext.dao.DatosPerNivelesExtDAO;
import finanmadrid.persistencia.ext.dao.SqlRptVentaExtDAO;
import finanmadrid.persistencia.pojo.SqlRsmVenta;

public class RptsOperacionManejador extends Manejador 
{
	private static transient SqlRptVentaExtDAO srvdao = new SqlRptVentaExtDAO();
	private static transient DatosPerNivelesExtDAO dpndao = new DatosPerNivelesExtDAO();
	
	public List<String> mkTitlesSolds()
	{
		List<String> titles = new ArrayList<String>();
		titles.add("Fecha Activación");
		titles.add("Contrato");
		titles.add("Cliente");
		titles.add("Prescriptor");
		titles.add("Tipo Poliza");
		titles.add("Monto Financiado");
		titles.add("Asesor");
		titles.add("Tasa");
		titles.add("Plazo");
		titles.add("Porcentaje Enganche");
		titles.add("Proveedor");
		
		titles.add("Nombre Aseguradora");
		titles.add("Paquete Aseguradora");
		titles.add("Tipo Broker");
		titles.add("Vendedor");
		titles.add("Sucursal Banco");
		titles.add("Regional Banco");
		return titles;
	}
	
	public List<String> mkTitlesResume()
	{
		List<String> titles = new ArrayList<String>();
		titles.add("Coordinacion");
		titles.add("Monto Financiado");
		titles.add("Operaciones");
		titles.add("Tasa");
		titles.add("Plazo");
		titles.add("Promedio Enganche");
		return titles;
	}
	
	public List<SqlRsmVenta> resumeVenta(Date range[])
	{
		List<SqlBean> params = new ArrayList<SqlBean>();
		addRange(params, range);
		return srvdao.rsmRptVenta(params);
	}
	
	private void addRange(List<SqlBean> params, Date range[])
	{
		if(range[0] != null)
		{
			SqlBean param = new SqlBean();
			param.setName("trunc(o.fecha_activacion)");
			param.setCond(SqlConds.GEQ);
			param.setVo("to_date('" + Parser.shDate(range[0]) + "','dd/mm/rrrr')");
			params.add(param);
		}
		if(range[1] != null)
		{
			SqlBean param = new SqlBean();
			param.setName("trunc(o.fecha_activacion)");
			param.setCond(SqlConds.LEQ);
			param.setVo("to_date('" + Parser.shDate(range[1]) + "','dd/mm/rrrr')");
			params.add(param);
		}		
	}
	
	public PagerBean mkPgSolds(String central, Date range[])
	{
		List<SqlBean> params = new ArrayList<SqlBean>();
		if(Parser.isCad(central))
		{
			SqlBean param = new SqlBean();
			param.setName("dpn.id_nivel_1");
			param.setCond(SqlConds.IN);
			param.setVo("(" + central +")");
			params.add(param);
		}
		addRange(params, range);
		return srvdao.rptVenta(params);
	}
	
	public List<NombreValor> mkCentrales()
	{
		List<NombreValor> centrales = new ArrayList<NombreValor>();
		NombreValor central = null;
		String indParam = ParametrosSistema.obtenerValor(IndiceParametros.CENTRALES_IND);
		if(StringUtils.isNotBlank(indParam))
		{
			
			String ids[] = indParam.split(",");
			for(String id : ids)
			{
				central = new NombreValor(getNameCentra(Parser.mkLong(id)),id);
				centrales.add(central);
			}
		}
		String restoParam = ParametrosSistema.obtenerValor(IndiceParametros.CENTRALES_RESTO);
		if(StringUtils.isNotBlank(indParam))
		{
			central = new NombreValor("RESTO",restoParam);
			centrales.add(central);
		}
		return centrales;
	}
	
	private String getNameCentra(Long id)
	{
		if(id == null)
			return "NO NAME";
		return	Decora.getFullName(dpndao.getNameCentral(id));
	}
}
