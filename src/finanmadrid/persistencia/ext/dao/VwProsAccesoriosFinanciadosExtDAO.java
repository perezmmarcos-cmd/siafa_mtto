package finanmadrid.persistencia.ext.dao;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.VwProsAccesoriosFinanciados;

public class VwProsAccesoriosFinanciadosExtDAO extends BaseHibernateDAO 
{
	/**
	 * reingenieria
	 * @param idProsOper
	 * @return
	 */
	public VwProsAccesoriosFinanciados findIdSql(Object idProsOper)
	{
		return (VwProsAccesoriosFinanciados) getSession().createSQLQuery(" select po.id_pros_oper, vc.id_cotizacion, " +
				"sum(decode(rmc.id_opcion_accesorio, 1, rmc.monto, 0)) Auto, " +
				"sum(decode(rmc.id_opcion_accesorio, 2, rmc.monto, 0)) Seguro_Vida, " +
				"sum(decode(rmc.id_opcion_accesorio, 3, rmc.monto, 0)) Seguro_Auto, " +
				"sum(decode(rmc.id_opcion_accesorio, 4, rmc.monto, 0)) Comision_Apertura, " +
				"sum(decode(rmc.id_opcion_accesorio, 5, rmc.monto, 0)) Localizador, " +
				"sum(decode(rmc.id_opcion_accesorio, 6, rmc.monto, 0)) Garantia_Extendida, " +
				"sum(decode(rmc.id_opcion_accesorio, 7, rmc.monto, 0)) Accesorios, " +
				"sum(decode(rmc.id_opcion_accesorio, 8, rmc.monto, 0)) Otros_Gastos, " +
				"sum(decode(rmc.id_opcion_accesorio, 9, rmc.monto, 0)) asistencia_integral, "+ 
				"sum(decode(rmc.id_opcion_accesorio, 10, rmc.monto, 0)) garantia_estetica, "+
				"sum(decode(rmc.id_opcion_accesorio, 11, rmc.monto, 0)) plus_key, "+
				"sum(decode(rmc.id_opcion_accesorio, 12, rmc.monto, 0)) cero_deducible, "+
				"sum(decode(rmc.id_opcion_accesorio, 13, rmc.monto, 0)) llanta_rin, "+
				" iva.valor iva "+
			"from prospecto_operaciones po " +
				"inner join ( " +
					"select po.id_pros_oper, pV.id_accesorio id_vehiculo, pc.id_accesorio id_cotizacion " +
					"from prospecto_operaciones po " +
						"inner join( " +
							"select * " +
							"from prospecto " +
							"where tipo_Accesorio = 14 and status_Activo = 'S' " +
						") pV on po.id_pros_oper = pV.id_Pros_oper " +
						"left join ( " +
							"select * " +
							"from prospecto " +
							"where tipo_Accesorio = 8 and status_Activo = 'S' " +
						") pC on pV.id_accesorio = pC.id_persona  and pc.id_pros_oper = po.id_pros_oper " +
				") vc on po.id_pros_oper = vc.id_pros_oper " +
				" inner join cotizaciones cot on cot.id_cotizacion = vc.id_cotizacion "+
				"  inner join cat_iva iva on iva.cve_iva = cot.cve_iva "+
				"inner join residencia_movtos_cotizacion rmc on rmc.id_cotizacion = vc.id_cotizacion " +
			"where id_forma_liquidacion = 1 and po.id_pros_oper =:idProsOper " +
			"group by po.id_pros_oper, vc.id_cotizacion ,iva.valor " +
			"order by po.id_pros_oper").
			addEntity(VwProsAccesoriosFinanciados.class).
			setParameter("idProsOper", idProsOper).
			uniqueResult();
	}
}
