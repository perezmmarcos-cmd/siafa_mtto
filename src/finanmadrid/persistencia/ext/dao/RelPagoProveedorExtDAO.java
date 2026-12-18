package finanmadrid.persistencia.ext.dao;

import hildebrando.framework.logging.Logger;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Session;
import org.hibernate.Transaction;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.RelPagoProveedor;
import finanmadrid.persistencia.pojo.SqlProveedoresPagoId;

@SuppressWarnings("unchecked")
public class RelPagoProveedorExtDAO extends BaseHibernateDAO {
	
	private static final Log log = LogFactory.getLog(RelPagoProveedorExtDAO.class);
	
	public void save(RelPagoProveedor transientInstance) {
		log.debug("saving RelPagoProveedor instance");
		try {
			getSession().save(transientInstance);
			log.debug("save successful");
		} catch (RuntimeException re) {
			log.error("save failed", re);
			throw re;
		}
	}

	public void delete(RelPagoProveedor persistentInstance) {
		log.debug("deleting RelPagoProveedor instance");
		try {
			getSession().delete(persistentInstance);
			log.debug("delete successful");
		} catch (RuntimeException re) {
			log.error("delete failed", re);
			throw re;
		}
	}


	public void attachDirty(RelPagoProveedor instance) {
		log.debug("attaching dirty RelPagoProveedor instance");
		try {
			getSession().saveOrUpdate(instance);
			log.debug("attach successful");
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
	}	
	public boolean noRepeat(SqlProveedoresPagoId spp) {
		if (spp.getCatOpcionesAccesorios() == null || spp.getCatOpcionesAccesorios().getIdOpcionAccesorio() == null || spp.getCotizaciones() == null || spp.getCotizaciones().getIdCotizacion() == null)
			return false;
		Session session = getSession();
		Transaction tx = session.beginTransaction();
		try {
			Logger.log(Logger.INFO, RelPagoProveedorExtDAO.class.getName() + " noRepeat: "
					+ session.createSQLQuery(" delete rel_pago_proveedor where id_cotizacion =:ic and id_opcion_accesorio =:ioa ").setParameter("ic", spp.getCotizaciones().getIdCotizacion()).setParameter("ioa", spp.getCatOpcionesAccesorios().getIdOpcionAccesorio()).executeUpdate());
			tx.commit();
			return true;
		} catch (Exception e) {
			tx.rollback();
			return false;
		} finally {
			session.close();
		}
		
	}

	public List<RelPagoProveedor> findBy(RelPagoProveedor find) {
		String hql = " from RelPagoProveedor ";
		List<String> expe = new ArrayList<String>();

		if (find.getId() != null) {
			if (find.getId().getResidenciaMovtosCotizacion() != null) {
				if (find.getId().getResidenciaMovtosCotizacion().getId() != null) {
					if (find.getId().getResidenciaMovtosCotizacion().getId().getCatOpcionesAccesorios() != null) {
						if (find.getId().getResidenciaMovtosCotizacion().getId().getCatOpcionesAccesorios().getIdOpcionAccesorio() != null) {
							expe.add(" id.residenciaMovtosCotizacion.id.catOpcionesAccesorios.idOpcionAccesorio =" + find.getId().getResidenciaMovtosCotizacion().getId().getCatOpcionesAccesorios().getIdOpcionAccesorio() + " ");
						}
						if (find.getId().getResidenciaMovtosCotizacion().getId().getCatOpcionesAccesorios().getCatAccesoriosFinanciados() != null) {
							if (find.getId().getResidenciaMovtosCotizacion().getId().getCatOpcionesAccesorios().getCatAccesoriosFinanciados().getIdAccesorioFinanciado() != null) {
								expe.add(" id.residenciaMovtosCotizacion.id.catOpcionesAccesorios.catAccesoriosFinanciados." + "idAccesorioFinanciado=" + find.getId().getResidenciaMovtosCotizacion().getId().getCatOpcionesAccesorios().getCatAccesoriosFinanciados().getIdAccesorioFinanciado() + " ");
							}
						}
					}
					if (find.getId().getResidenciaMovtosCotizacion().getId().getCotizaciones() != null) {
						if (find.getId().getResidenciaMovtosCotizacion().getId().getCotizaciones().getIdCotizacion() != null) {
							expe.add(" id.residenciaMovtosCotizacion.id.cotizaciones.idCotizacion=" + find.getId().getResidenciaMovtosCotizacion().getId().getCotizaciones().getIdCotizacion() + " ");
						}
					}
					if (find.getId().getResidenciaMovtosCotizacion().getCatFormaLiquidacion() != null) {
						if (find.getId().getResidenciaMovtosCotizacion().getCatFormaLiquidacion().getIdFormaLiquidacion() != null) {
							expe.add(" id.residenciaMovtosCotizacion.catFormaLiquidacion.idFormaLiquidacion=" + find.getId().getResidenciaMovtosCotizacion().getCatFormaLiquidacion().getIdFormaLiquidacion() + " ");
						}
					}
				}
			}
		}
		boolean first = true;
		for (String cade : expe) {
			if (first) {
				first = false;
				hql += " where ";
			} else {
				hql += " and ";
			}
			hql += cade;
		}
		return getSession().createQuery(hql).list();
	}
}
