package finanmadrid.persistencia.ext.dao;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.comun.dominio.Str;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.persistencia.pojo.VwCobros;

@SuppressWarnings("unchecked")
public class VwCobrosExtDAO extends BaseHibernateDAO {
	

	private List<String> citeBase(VwCobros cobros) {
		
		List<String> att = new ArrayList<String>();
		if (cobros != null) {
			if (cobros.getOperaciones() != null) {
				if (Str.tieneValor(cobros.getOperaciones().getNumeroContrato()))
					att.add("operaciones.numeroContrato like '%" + cobros.getOperaciones().getNumeroContrato() + "%'");
				if (cobros.getOperaciones().getIdOper() != null)
					att.add("operaciones.idOper =" + cobros.getOperaciones().getIdOper());
			}

			if (cobros.getCatBancos() != null) {
				if (cobros.getCatBancos().getIdBanco() != null)
					att.add("catBancos.idBanco =" + cobros.getCatBancos().getIdBanco());
			}

			if (cobros.getDetCobros() != null) {
				if (Parser.isCad(cobros.getDetCobros().getReferencia())) {
					att.add("detCobros.referencia like '%" + cobros.getDetCobros().getReferencia() + "%'");
				}
				if (cobros.getDetCobros().getCatTipoAplicacionCobro() != null) {
					if (cobros.getDetCobros().getCatTipoAplicacionCobro().getIdTipoAplicacionCobro() != null)
						att.add("detCobros.catTipoAplicacionCobro.idTipoAplicacionCobro=" + cobros.getDetCobros().getCatTipoAplicacionCobro().getIdTipoAplicacionCobro());
				}
				if (Str.tieneValor(cobros.getDetCobros().getAplicar()))
					att.add("detCobros.aplicar like '%" + cobros.getDetCobros().getAplicar() + "%'");
			}

			if (cobros.getCobros() != null) {
				if (cobros.getCobros().getCatTiposCobro() != null) {
					if (cobros.getCobros().getCatTiposCobro().getIdTipoCobro() != null) {
						if (cobros.getCobros().getCatTiposCobro().getIdTipoCobro() != null)
							att.add("cobros.catTiposCobro.idTipoCobro=" + cobros.getCobros().getCatTiposCobro().getIdTipoCobro());
					}
				}
				if (Str.tieneValor(cobros.getCobros().getArchivo()))
					att.add("cobros.archivo like '" + cobros.getCobros().getArchivo() + "%'");
				if (cobros.getCobros().getFechaCobro() != null){
						att.add("to_char(cobros.fechaCobro,'dd/mm/yyyy') = '" + Parser.shDate(cobros.getCobros().getFechaCobro()) + "'");
				}
			}
			
			if (cobros.getIdDetCobro() != null)
				att.add("idDetCobro=" + cobros.getIdDetCobro());
		}
		return att;
	}

	private List<VwCobros> exeQFList(List<String> att) {
		getSession().flush();
		getSession().clear();
		String hql = "from VwCobros";
		boolean first = true;
		for (String dato : att) {
			if (first) {
				hql += " where ";
				first = false;
			} else {
				hql += " and ";
			}
			hql += dato;
		}
		hql += " order by detCobros.referencia, cobros.fechaCobro ";
		return getSession().createQuery(hql).list();
	}

	/**
	 *  Usar CobrosNoAplicadosHqlFilter, ejemplo en ConsultaCobrosManejador.consultarCobros
	 *  
	 * @param cobros
	 * @return
	 */
	@Deprecated
	public List<VwCobros> consulta(VwCobros cobros) {
		List<String> att = citeBase(cobros);
		att.add("detCobros.fechaAplicacion is null");		
		return exeQFList(att);
	}
	

}
