package finanmadrid.persistencia.ext.dao;

import hildebrando.framework.util.hql.HqlBean;
import hildebrando.framework.util.hql.HqlFactory;
import hildebrando.framework.util.hql.HqlFactory.Conds;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.hibernate.Query;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.comun.dominio.Str;
import finanmadrid.persistencia.pojo.VwDatosDomicilia;

public class VwDatosDomiciliaExtDAO extends BaseHibernateDAO {
	
	@SuppressWarnings("unchecked")
	public List<VwDatosDomicilia> find(VwDatosDomicilia vwDatos, Date ini, Date fin, String lstBancosCliente) {
		
		List<HqlBean> params = new ArrayList<HqlBean>();
		System.out.println();
		if (vwDatos != null) {
			if (Str.tieneValor(vwDatos.getContrato())) {
				HqlBean param = new HqlBean();
				param.setCond(Conds.LIKE);
				param.setName("contra");
				param.setPath("contrato");
				param.setVo(vwDatos.getContrato());
				params.add(param);
				System.out.println("contrato:" + vwDatos.getContrato());
			}
			
			if (  lstBancosCliente != null && !lstBancosCliente.equals("")) {
				HqlBean param = new HqlBean();
				param.setCond(Conds.IN);
				param.setName("cveBanco");
				param.setPath("cotizaciones.catBancos.cveBanco");
				param.setVo(lstBancosCliente);				
				params.add(param);
				System.out.println("clave banco:" + lstBancosCliente);
			}
			
			if (vwDatos.getCotizaciones().getCatTiposCuenta().getCveTipoCuenta() != null ) {
				HqlBean param = new HqlBean();
				param.setCond(Conds.EQ);
				param.setName("cveTipoCuenta");
				param.setPath("cotizaciones.catTiposCuenta.cveTipoCuenta");
				//Long numero = new Long(2);
				//param.setVo(numero);
				param.setVo(vwDatos.getCotizaciones().getCatTiposCuenta().getCveTipoCuenta());
				params.add(param);
				System.out.println("Tipo de cuenta:" + vwDatos.getCotizaciones().getCatTiposCuenta().getCveTipoCuenta());
			}

			if (Str.tieneValor(vwDatos.getVwClientesProspecto().getNombre())) {
				HqlBean param = new HqlBean();
				param.setCond(Conds.LIKE);
				param.setName("name");
				param.setPath("vwClientesProspecto.nombre");
				param.setVo(vwDatos.getVwClientesProspecto().getNombre());
				params.add(param);
				//System.out.println();
			}

			if (Str.tieneValor(vwDatos.getVwClientesProspecto().getPaterno())) {
				HqlBean param = new HqlBean();
				param.setCond(Conds.LIKE);
				param.setName("pate");
				param.setPath("vwClientesProspecto.paterno");
				param.setVo(vwDatos.getVwClientesProspecto().getPaterno());
				params.add(param);
			//	System.out.println();
			}

			if (Str.tieneValor(vwDatos.getVwClientesProspecto().getMaterno())) {
				HqlBean param = new HqlBean();
				param.setCond(Conds.LIKE);
				param.setName("mate");
				param.setPath("vwClientesProspecto.materno");
				param.setVo(vwDatos.getVwClientesProspecto().getMaterno());
				params.add(param);
			//	System.out.println();
			}
			if (ini != null) {
				HqlBean param = new HqlBean();
				param.setCond(Conds.GEQ);
				param.setName("fei");
				param.setPath("trunc(fechaExigibilidad)");
				param.setVo(ini);
				params.add(param);
				System.out.println("fecha inicio:" + ini);
			}
			if (fin != null) {
				HqlBean param = new HqlBean();
				param.setCond(Conds.LEQ);
				param.setName("fef");
				param.setPath("trunc(fechaExigibilidad)");
				param.setVo(fin);
				params.add(param);
				System.out.println("fecha fin:" + fin);
			}
		}
		if (Str.tieneValor(vwDatos.getEsRia())) {
			HqlBean param = new HqlBean();
			param.setCond(Conds.EQ);
			param.setName("ria");
			param.setPath("esRia");
			param.setVo(vwDatos.getEsRia());
			params.add(param);
			System.out.println("esria:"+ vwDatos.getEsRia());
		}else{//Si no selecciono nada en el combo se filtra por S y por N para excluir a los moratorios(M)
			String listaRia = "'S','N'";
			HqlBean param = new HqlBean();
			param.setCond(Conds.IN);
			param.setName("ria");
			param.setPath("esRia");
			param.setVo(listaRia);
			params.add(param);
			System.out.println("esria:"+ vwDatos.getEsRia());
		}
		
		if (vwDatos.getIdPropietario() != null) {
			HqlBean param = new HqlBean();
			param.setCond(Conds.EQ);
			param.setName("cartera");
			param.setPath("idPropietario");
			param.setVo(vwDatos.getIdPropietario());
			params.add(param);
			System.out.println("propietario:" +vwDatos.getIdPropietario());
		}
		
		HqlFactory factory = new HqlFactory();
		Query hql = factory.factoriza("VwDatosDomicilia", params, getSession());
		// hql to ordered
		return hql.list();
	}
}

