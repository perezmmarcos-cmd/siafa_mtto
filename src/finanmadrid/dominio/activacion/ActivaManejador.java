package finanmadrid.dominio.activacion;

import java.util.List;

import org.fmm.dao.HibernateSessionFactory;
import org.hibernate.Session;
import org.hibernate.Transaction;

import finanmadrid.beans.activacion.OperacionBean;
import finanmadrid.constantes.SiafaConstantes.EstatusOperacion;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.forms.activacion.ActivacionForm;
import finanmadrid.persistencia.DAO.CatStatusOperacionDAO;
import finanmadrid.persistencia.ext.dao.VwMenuActivaPagosExtDAO;
import finanmadrid.persistencia.ext.pojo.VwMenuActivaPago;
import finanmadrid.persistencia.pojo.VwMenuActiva;

public class ActivaManejador extends BaseActivacionManejador implements ActivacionCenterService
{	
	private final transient CatStatusOperacionDAO stOperDAO = new CatStatusOperacionDAO();
	private final transient VwMenuActivaPagosExtDAO pagosDAO = new VwMenuActivaPagosExtDAO();

	/* (non-Javadoc)
	 * @see finanmadrid.dominio.activacion.ActivacionCenterService#creaVista(java.util.List)
	 */
	public List<VwMenuActivaPago> creaVista(List<VwMenuActiva> lst)
	{
		return pagosDAO.creaVista(lst);
	}

	
	
	protected void chStPOper(ActivacionForm bean, Long st) throws FinanMadridException
	{
		if(bean == null)
			return;
		Session session = HibernateSessionFactory.getSession();
		Transaction tx = session.beginTransaction();
		try{
			bean.getOper().getOperDB().getProspectoOperaciones().setCatStatusOperacion(stOperDAO.findById(st));
			pOperDAO.attachDirty(bean.getOper().getOperDB().getProspectoOperaciones());
			tx.commit();	
		}catch(Exception e){
			tx.rollback();
			throw new FinanMadridException("msg.noStatus");			
		}finally{
			session.close();
		}
	}
	
	/* (non-Javadoc)
	 * @see finanmadrid.dominio.activacion.ActivacionCenterService#prntOpera(java.lang.Long)
	 */
	public OperacionBean prntOpera(Long idOper)
	{
		OperacionBean bean = mkOpera(idOper);
		if(bean != null && bean.getProsOper() != null && bean.getProsOper().getCatStatusOperacion() != null && 
			bean.getProsOper().getCatStatusOperacion().getCveStatus() != null && bean.getProsOper().getCatStatusOperacion().getCveStatus().intValue() == 11){
			return bean;
		}else if(EstatusOperacion.INGRESADA.getClave().equals(bean.getProsOper().getCatStatusOperacion().getCveStatus())){
			return bean;
		}else if(EstatusOperacion.JURIDICO.getClave().equals(bean.getProsOper().getCatStatusOperacion().getCveStatus())){
			return bean;
		}	
		return null;
	}
	
	
	public OperacionBean obtenerDatosProspecto(Long idOper,Long cveStatus)throws FinanMadridException
	{
		try {
			if(EstatusOperacion.ANULADO.getClave().equals(cveStatus) || EstatusOperacion.CANCELADO.getClave().equals(cveStatus)||
					EstatusOperacion.FALLIDO.getClave().equals(cveStatus) || EstatusOperacion.FRAUDE_NO_ATRIBUIBLE.getClave().equals(cveStatus)	||
					EstatusOperacion.IMPRESO.getClave().equals(cveStatus) || EstatusOperacion.JURIDICO.getClave().equals(cveStatus)||
					EstatusOperacion.LIQUIDADO_POR_SINIESTRO.getClave().equals(cveStatus) || EstatusOperacion.LIQUIDADO_POR_REFINANCIAMIENTO.getClave().equals(cveStatus)||
					EstatusOperacion.LIQUIDADO.getClave().equals(cveStatus) || EstatusOperacion.SINIESTRO.getClave().equals(cveStatus)||
					EstatusOperacion.TERMINADO.getClave().equals(cveStatus) || EstatusOperacion.VEHICULO_RETIRADO.getClave().equals(cveStatus)||
					EstatusOperacion.VENCIDO.getClave().equals(cveStatus) || EstatusOperacion.VIGENTE.getClave().equals(cveStatus)
			){
				return (OperacionBean)mkOpera(idOper);
			}else{
				return null; 
			}
 		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Error en obtenerDatosProspecto.");
		}
	}
	
	
}
