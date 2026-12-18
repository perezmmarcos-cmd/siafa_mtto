package finanmadrid.persistencia.ext.dao;

import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.persistencia.ext.sqlQuery.SourceSqlParameters;
import finanmadrid.persistencia.pojo.CatTipoVehiculo;
import finanmadrid.persistencia.pojo.SqlModelos;
import finanmadrid.persistencia.pojo.SqlSegurosModelo;
import hildebrando.framework.util.hql.HqlBean;
import hildebrando.framework.util.hql.HqlFactory;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

/**
 * objeto administrador de datos persistentes referentes a ventas
 * @author JBALDERA
 *
 */
@SuppressWarnings("unchecked")
public class SqlVentasExtDAO extends DatosPerNivelesExtDAO
{
	private final HqlFactory factory = new HqlFactory();
	/**
	 * generar el parametro de consulta sql para consultas por usuario de venta
	 * @param params
	 * @return
	 */
	private List<HqlBean> commonVenta(List<HqlBean> params)
	{
		List<HqlBean> lparams = new ArrayList<HqlBean>();
		HqlBean param = patterIdSql(params);
		lparams.add(param);
		params.add(param);
		return lparams;
	}
	
	/**
	 * generar el parametro de consulta hql para consultas por usuario de venta
	 * @param params
	 * @return
	 */
	private List<HqlBean> commonVentaHql(List<HqlBean> params)
	{
		List<HqlBean> lparams = new ArrayList<HqlBean>();
		HqlBean param = patterIdHql(params);
		lparams.add(param);
		params.add(param);
		return lparams;
	}
	
	/**
	 * 
	 * @param ramo
	 * @param tv
	 * @param marca
	 * @param model
	 * @param anio
	 * @return
	 */
	public List<SqlSegurosModelo> findSegAutosVenta(Long ramo, Long tv, Long marca, Long model, Long anio)
	{
		return getSession().createSQLQuery(SourceSqlParameters.sqlVentaRDAO.getMessage("segurosAuto")).
			addEntity(SqlSegurosModelo.class).
			setParameter("ramo", ramo).
			setParameter("tv", tv).
			setParameter("marca", marca). 
			setParameter("model", model).
			setParameter("anio", anio).
			list();
	}
	/**
	 * obtiene las listas de modelos y su tipo de vehiculo segun la lista de reestricciones
	 * @param params
	 * @return
	 */
	public List<SqlModelos> findVentas(List<HqlBean> params)
	{
		List<HqlBean> lparams = commonVenta(params);
		SQLQuery sql = getSession().createSQLQuery(factory.strFactory(lparams, SourceSqlParameters.sqlVentaRDAO.getMessage("ventas") , null));
		HqlFactory.attParams(sql, params);
		return sql.addEntity(SqlModelos.class).list();
	}

	/**
	 * obtiene las listas de tipos de vehiculos segun la lista de reestricciones
	 * @param params
	 * @return
	 */
	public List<CatTipoVehiculo> findTpVehsVenta(List<HqlBean> params)
	{
		List<HqlBean> lparams = commonVentaHql(params);
		Query hql = getSession().createQuery(factory.strFactory(lparams," select distinct pvc.vehiculos.catTipoVehiculo from VwProsVehiculoCotizacion pvc ",null));
		HqlFactory.attParams(hql, params);
		return hql.list();
	}
	 
	/**
	 * obtiene la lista de objetos combo años segun la lista de reestricciones
	 * @param params
	 * @return
	 */
	public List<NombreValor> findAniosVenta(List<HqlBean> params)
	{
		List<HqlBean> lparams = commonVentaHql(params);
		Query hql = getSession().createQuery(
			factory.strFactory(lparams, 
			" select distinct new finanmadrid.comun.dominio.NombreValor(pvc.vehiculos.catModelos.id.anio, pvc.vehiculos.catModelos.id.anio) from VwProsVehiculoCotizacion pvc ", 
			null));
		HqlFactory.attParams(hql, params);
		return (List<NombreValor>)hql.list();
	}
}
