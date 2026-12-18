package finanmadrid.dominio.comisiones;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.beans.comision.PagoComisionBean;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.contabilidad.ExtraccionContableManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.DAO.PagoComisionesDAO;
import finanmadrid.persistencia.DAO.RelComisionistaDomiciliosDAO;
import finanmadrid.persistencia.DAO.RelComisionistaTelefonosDAO;
import finanmadrid.persistencia.ext.dao.RepresentantesLegalesExtDAO;
import finanmadrid.persistencia.pojo.RelComisionistaDomicilios;
import finanmadrid.persistencia.pojo.RelComisionistaTelefonos;
import finanmadrid.persistencia.pojo.RepresentantesLegales;

@SuppressWarnings("unchecked")
public class ComisionManejador {
	private static Log log = LogFactory.getLog(ExtraccionContableManejador.class);
	
	private transient final PagoComisionesDAO pagoComDAO = new PagoComisionesDAO();
	
	/**
	 * Regresa informacion del pago a comisionista
	 * 
	 * @param id
	 * @return
	 * @throws FinanMadridException
	 */
	public PagoComisionBean mkBean(Long id) throws FinanMadridException {
		log.debug("Obteniendo información del pago...");
		try {
		
			PagoComisionBean pago = null;
			if (id == null)
				return pago;
			pago = new PagoComisionBean();
			pago.setPagoComisiones(pagoComDAO.findById(id));
			if (pago.getPagoComisiones() != null){
				RelComisionistaDomiciliosDAO relComDomDAO = new RelComisionistaDomiciliosDAO();
				List<RelComisionistaDomicilios> lstRelComDom = relComDomDAO.findByProperty("id.catComisionistas", pago.getPagoComisiones().getRelComisionistaOperaciones().getId().getCatComisionistas());
				for (RelComisionistaDomicilios relComDom : lstRelComDom) {
					pago.setRelComDom(relComDom);
				}
				RelComisionistaTelefonosDAO relComTelDAO = new RelComisionistaTelefonosDAO();
				List<RelComisionistaTelefonos> lstRelTelDom = relComTelDAO.findByProperty("id.catComisionistas", pago.getPagoComisiones().getRelComisionistaOperaciones().getId().getCatComisionistas());
				for (RelComisionistaTelefonos relComTel : lstRelTelDom) {
					pago.setRelComTel(relComTel);
				}
				RepresentantesLegalesExtDAO repLegDAO = new RepresentantesLegalesExtDAO();
				RepresentantesLegales repLegal = new RepresentantesLegales();
				repLegal.setActivo(SiafaConstantes.ACTIVO);
				pago.setRepLegal(repLegDAO.findBy(repLegal));
			}
			return pago;

		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al obtener imparmacion del pago."); 
		}
	}
	
	
}