package finanmadrid.dominio.procesos.store;

//FIXME: ELiminar en la proxima depuracion
public class ActivaStore 
{
//	private final transient AsientosContablesDAO asientoDAO = new AsientosContablesDAO();
//	private final transient ContabilidadExtDAO cdao = new ContabilidadExtDAO();
//	private final transient ProspectoOperacionesExtDAO pOperDAO = new ProspectoOperacionesExtDAO();
//	private final transient OperacionesExtDAO odao = new OperacionesExtDAO();
//
//	public void saveDB(ActivaContaBean bean) throws ContabilidadException
//	{
//		Session session = HibernateSessionFactory.getSession();
//		Transaction tx = session.beginTransaction();
//		try
//		{
//			cdao.attachDirty(bean.getConta());
//			for(AsientosContables asiento : bean.getAsientos())
//			{	
//				asientoDAO.attachDirty(asiento);
//			}
//			pOperDAO.attachDirty(bean.getOpera().getProspectoOperaciones());
//			odao.attachDirty(bean.getOpera());
//			tx.commit();
//		} catch (Exception e) {
//			tx.rollback();
//			throw new ContabilidadException(ContaTipo.ALTA);
//		} finally{
//			session.close();	
//		}
//	}

}
