package finanmadrid.persistencia.filters.cobros;

import org.apache.commons.lang.StringUtils;
import org.fmm.parametros.IndiceParametros;
import org.fmm.parametros.ParametrosSistema;
import org.hibernate.Query;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.persistencia.ext.dao.CatParametrosExtDAO;
import finanmadrid.persistencia.filters.HqlFilter;
import finanmadrid.persistencia.pojo.VwCobros;

/**
 * 
 * @author amarroqu
 *
 */
public class CobrosNoAplicadosHqlFilter extends HqlFilter {

	private VwCobros cobros;
	
	
	public CobrosNoAplicadosHqlFilter(VwCobros cobros) {
		super();
		this.cobros = cobros;
	}

	@Override
	protected void addProjection(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("select new finanmadrid.beans.procesos.cobros.CobrosBean( ");
		stringHqlQuery.append("   to_char(vc.idDetCobro) ");
		stringHqlQuery.append(" , dc.referencia ");
		stringHqlQuery.append(" , to_char(cta.idTipoAplicacionCobro)  ");
		stringHqlQuery.append(" , dc.aplicar ");
		stringHqlQuery.append(" , to_char(dc.impCobro,'$999,999,999.99')  ");
		stringHqlQuery.append(" , dc.impCobro ");
		stringHqlQuery.append(" , ctc.idTipoCobro  ");
		stringHqlQuery.append(" , to_char(c.fechaCobro,'dd/mm/rrrr')  ");
		stringHqlQuery.append(" , cso.descripcion ");
		stringHqlQuery.append(" , op.numeroContrato ");
		stringHqlQuery.append(" , to_char(op.idOper) ");
		stringHqlQuery.append(" , to_char(po.idProsOper) ");
		stringHqlQuery.append(" , to_char(op.mensualidad,'$999,999,999.99') ");	
		stringHqlQuery.append(" , si.recibosImpagados ");
		stringHqlQuery.append(" , si.saldosImpagados ");
		stringHqlQuery.append(" ) ");
		
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("from VwCobros vc ");
		stringHqlQuery.append("left join vc.detCobros dc ");
		stringHqlQuery.append("left join dc.catTipoAplicacionCobro cta ");
		stringHqlQuery.append("left join vc.cobros c ");
		stringHqlQuery.append("left join c.catTiposCobro ctc ");
		stringHqlQuery.append("left join vc.operaciones op ");
		stringHqlQuery.append("left join op.prospectoOperaciones po ");
		stringHqlQuery.append("left join po.catStatusOperacion cso ");
		stringHqlQuery.append("left join vc.catBancos cb ");
		stringHqlQuery.append("left join vc.saldosImpagados si ");
		
		
		
		stringHqlQuery.append("where dc.fechaAplicacion is null ");
	}
	

	@Override
	protected void addOptionalRestrictions(StringBuilder stringHqlQuery) {
		if (cobros != null) {
			if (cobros.getOperaciones() != null) {
				if (StringUtils.isNotBlank(cobros.getOperaciones().getNumeroContrato())) {
					stringHqlQuery.append(" and op.numeroContrato like :contrato ");
				}
				if (cobros.getOperaciones().getIdOper() != null) {
					stringHqlQuery.append(" and op.idOper = :idOper ");
				}
			}

			if (cobros.getCatBancos() != null) {
				if (cobros.getCatBancos().getIdBanco() != null) {
					stringHqlQuery.append(" and cb.idBanco = :idBanco ");
				}
			}

			if (cobros.getDetCobros() != null) {
				if (StringUtils.isNotBlank(cobros.getDetCobros().getReferencia())) {
					stringHqlQuery.append(" and dc.referencia like :referencia ");
				}
				if (cobros.getDetCobros().getCatTipoAplicacionCobro() != null) {
					if (cobros.getDetCobros().getCatTipoAplicacionCobro().getIdTipoAplicacionCobro() != null) {
						stringHqlQuery.append(" and cta.idTipoAplicacionCobro = :idTipoAplicacionCobro ");
					}
				}
				if (StringUtils.isNotBlank(cobros.getDetCobros().getAplicar())) {
					stringHqlQuery.append(" and dc.aplicar like :aplicar ");
				}
			}

			if (cobros.getCobros() != null) {
				if (cobros.getCobros().getCatTiposCobro() != null) {
					if (cobros.getCobros().getCatTiposCobro().getIdTipoCobro() != null) {
						if (cobros.getCobros().getCatTiposCobro().getIdTipoCobro() != null) {
							stringHqlQuery.append(" and ctc.idTipoCobro= :idTipoCobro");
						}
					}
				}
				if (StringUtils.isNotBlank(cobros.getCobros().getArchivo())){
					stringHqlQuery.append(" and c.archivo like :archivo ");
				}
				
				if (cobros.getCobros().getFechaCobro() != null && cobros.getCobros().getFechaCarga() != null){
						//stringHqlQuery.append(" and to_char(c.fechaCobro,'dd/mm/yyyy') = :fechaCobro ");
					stringHqlQuery.append(" and TO_DATE(to_char(c.fechaCobro, 'dd/mm/yyyy'),'dd/mm/yyyy') between TO_DATE(:fechaCobro,'dd/mm/yyyy') and TO_DATE(:fechaCarga,'dd/mm/yyyy')  ");
				}
								
			}
			
			if (cobros.getIdDetCobro() != null) {
				stringHqlQuery.append(" and vc.idDetCobro = :idDetCobro ");
				
			}
			
//			stringHqlQuery.append(" and rownum < "+dato.obtenerValor("REGISTROS_VISUALES_COBROS")+" ");
			stringHqlQuery.append(" and rownum < " + ParametrosSistema.obtenerValor(IndiceParametros.REGISTROS_VISUALES_COBROS) + " ");
			
		}
	}

	@Override
	protected void addOptionalParameters(Query query) {
		if (cobros != null) {
			if (cobros.getOperaciones() != null) {
				if (StringUtils.isNotBlank(cobros.getOperaciones().getNumeroContrato())) {
					query.setParameter("contrato", "%" + cobros.getOperaciones().getNumeroContrato() + "%");
				}
				if (cobros.getOperaciones().getIdOper() != null) {
					query.setParameter("idOper", cobros.getOperaciones().getIdOper());
				}
			}

			if (cobros.getCatBancos() != null) {
				if (cobros.getCatBancos().getIdBanco() != null) {
					query.setParameter("idBanco", cobros.getCatBancos().getIdBanco());					
				}
			}

			if (cobros.getDetCobros() != null) {
				if (StringUtils.isNotBlank(cobros.getDetCobros().getReferencia())) {
					query.setParameter("referencia", "%" + cobros.getDetCobros().getReferencia() + "%");		
				}
				if (cobros.getDetCobros().getCatTipoAplicacionCobro() != null) {
					if (cobros.getDetCobros().getCatTipoAplicacionCobro().getIdTipoAplicacionCobro() != null) {
						query.setParameter("idTipoAplicacionCobro", cobros.getDetCobros().getCatTipoAplicacionCobro().getIdTipoAplicacionCobro());
					}
				}
				if (StringUtils.isNotBlank(cobros.getDetCobros().getAplicar())) {
					query.setParameter("aplicar", "%" + cobros.getDetCobros().getAplicar() + "%");
				}
			}

			if (cobros.getCobros() != null) {
				if (cobros.getCobros().getCatTiposCobro() != null) {
					if (cobros.getCobros().getCatTiposCobro().getIdTipoCobro() != null) {
						if (cobros.getCobros().getCatTiposCobro().getIdTipoCobro() != null) {
							query.setParameter("idTipoCobro", cobros.getCobros().getCatTiposCobro().getIdTipoCobro());
						}
					}
				}
				if (StringUtils.isNotBlank(cobros.getCobros().getArchivo())) {
					query.setParameter("archivo", cobros.getCobros().getArchivo()+ "%");
				}
				if (cobros.getCobros().getFechaCobro() != null) {
					query.setParameter("fechaCobro", Parser.shDate(cobros.getCobros().getFechaCobro()));
				}
				
				if (cobros.getCobros().getFechaCarga() != null) {
					query.setParameter("fechaCarga", Parser.shDate(cobros.getCobros().getFechaCarga()));
				}				
				
			}
			
			if (cobros.getIdDetCobro() != null) {
				query.setParameter("idDetCobro", cobros.getIdDetCobro());
				
			}
		}
		
	}

}
