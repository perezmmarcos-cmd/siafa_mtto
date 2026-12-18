package finanmadrid.persistencia.ext.dao;

import hildebrando.framework.util.hql.HqlBean;
import hildebrando.framework.util.hql.HqlFactory;
import hildebrando.framework.util.hql.HqlFactory.Conds;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Query;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.comun.dominio.Str;
import finanmadrid.persistencia.pojo.VwDatosDomicilia;
import finanmadrid.persistencia.pojo.VwNextDomicilia;

@SuppressWarnings("unchecked")
public class VwNextDomiciliaExtDAO extends BaseHibernateDAO {
	
	/**
	 * reingenieria
	 * @param vwDatos
	 * @param lstBancosCliente
	 * @return
	 */
	public List<VwNextDomicilia> find(VwDatosDomicilia vwDatos, String lstBancosCliente) {
		List<HqlBean> params = new ArrayList<HqlBean>();
		if (vwDatos != null) {
			if (Str.tieneValor(vwDatos.getContrato())) {
				HqlBean param = new HqlBean();
				param.setCond(Conds.LIKE);
				param.setName("contra");
				param.setPath("id.amortizaciones.id.operaciones.numeroContrato");
				param.setVo(vwDatos.getContrato());
				params.add(param);
			}
			
			if (  lstBancosCliente != null && !lstBancosCliente.equals("")) {
				HqlBean param = new HqlBean();
				param.setCond(Conds.IN);
				param.setName("cveBanco");
				param.setPath("id.vwProsVehiculoCotizacion.cotizaciones.catBancos.cveBanco");
				param.setVo(lstBancosCliente);				
				params.add(param);
			}
			
			if (vwDatos.getCotizaciones().getCatTiposCuenta().getCveTipoCuenta() != null ) {
				HqlBean param = new HqlBean();
				param.setCond(Conds.EQ);
				param.setName("cveTipoCuenta");
				param.setPath("id.vwProsVehiculoCotizacion.cotizaciones.catTiposCuenta.cveTipoCuenta");				 
				param.setVo(vwDatos.getCotizaciones().getCatTiposCuenta().getCveTipoCuenta());
				params.add(param);
			}
			
/*
			if (vwDatos.getCotizaciones() != null) {
				if (vwDatos.getCotizaciones().getCatBancos() != null) {
					if (vwDatos.getCotizaciones().getCatBancos().getCveBanco() != null) {
						HqlBean param = new HqlBean();
						if (vwDatos.getCotizaciones().getCatBancos().getCveBanco().equals("0")) {
							param.setCond(Conds.IN);
							param.setVo(DataHard.getParamStr(Parametros.CVE_BANCOS_RST_DOM));
						} else {
							param.setCond(Conds.EQ);
							param.setVo(vwDatos.getCotizaciones().getCatBancos().getCveBanco());
						}
						param.setName("cveBanco");
						param.setPath("id.vwProsVehiculoCotizacion.cotizaciones.catBancos.cveBanco");
						params.add(param);
					}
				}
			}
*/
			if (Str.tieneValor(vwDatos.getVwClientesProspecto().getNombre())) {
				HqlBean param = new HqlBean();
				param.setCond(Conds.LIKE);
				param.setName("name");
				param.setPath("id.vwClientesProspecto.nombre");
				param.setVo(vwDatos.getVwClientesProspecto().getNombre());
				params.add(param);
			}

			if (Str.tieneValor(vwDatos.getVwClientesProspecto().getPaterno())) {
				HqlBean param = new HqlBean();
				param.setCond(Conds.LIKE);
				param.setName("pate");
				param.setPath("id.vwClientesProspecto.paterno");
				param.setVo(vwDatos.getVwClientesProspecto().getPaterno());
				params.add(param);
			}

			if (Str.tieneValor(vwDatos.getVwClientesProspecto().getMaterno())) {
				HqlBean param = new HqlBean();
				param.setCond(Conds.LIKE);
				param.setName("mate");
				param.setPath("id.vwClientesProspecto.materno");
				param.setVo(vwDatos.getVwClientesProspecto().getMaterno());
				params.add(param);
			}
		}
		HqlFactory factory = new HqlFactory();
		Query hql = factory.factoriza("VwNextDomicilia", params, getSession());
		// hql to ordered
		return hql.list();
	}
}
