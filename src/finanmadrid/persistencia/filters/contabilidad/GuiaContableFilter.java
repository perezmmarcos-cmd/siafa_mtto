package finanmadrid.persistencia.filters.contabilidad;

import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.Restrictions;

import finanmadrid.constantes.ConstantesContable.ProcesosContables;
import finanmadrid.dominio.procesos.contables.GuiableOperacion;
import finanmadrid.persistencia.filters.CriteriaFilter;
import finanmadrid.persistencia.pojo.CatGuias;

/**
 * 
 * @author amarroqu
 *
 */
public class GuiaContableFilter extends CriteriaFilter {

	private GuiableOperacion guiable; 
	private Long[] idTransaccionArray;
	
	
	
	public GuiaContableFilter(GuiableOperacion guiable, Long... transaccion) {
		super(CatGuias.class,"cg");
		this.guiable = guiable;
		this.idTransaccionArray = transaccion;
	}

	@Override
	protected void addRequiredRestrictions(DetachedCriteria dc) {
		dc.createAlias("cg.catTransacciones", "ct");
		dc.createAlias("cg.catCuentasContables", "ccc");
		dc.add(Restrictions.eq("cg.tabla", guiable.getClass().getSimpleName()));
		dc.add(Restrictions.in("ct.idTransaccion", idTransaccionArray));
		if (guiable.getIdBanco() != null){
				dc.add(
						Restrictions.or(Restrictions.ne("ct.catProcesos.idProceso", ProcesosContables.COBROS.getId())
								,Restrictions.or(Restrictions.and(Restrictions.eq("ct.catProcesos.idProceso", ProcesosContables.COBROS.getId()),Restrictions.isNull("ccc.catBancos.idBanco"))
											   ,Restrictions.and(Restrictions.and(Restrictions.eq("ct.catProcesos.idProceso", ProcesosContables.COBROS.getId()), Restrictions.isNotNull("ccc.catBancos.idBanco")),Restrictions.eq("ccc.catBancos.idBanco", guiable.getIdBanco()))
												)
								)
				);
		}
	}
	
	@Override
	protected void addOptionalRestrictions(DetachedCriteria dc) {
	}

	@Override
	protected void addProjection(DetachedCriteria dc) {
	}

	

	
	
}
