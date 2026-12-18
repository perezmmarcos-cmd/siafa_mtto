package finanmadrid.dominio.activacion;

import java.util.List;

import org.fmm.dao.HibernateSessionFactory;
import org.fmm.logger.RegistroTiempos;
import org.hibernate.Session;
import org.hibernate.Transaction;

import finanmadrid.beans.activacion.SeriesBean;
import finanmadrid.comun.dominio.Mensajes;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.forms.activacion.ActivacionForm;
import finanmadrid.persistencia.ext.dao.VehiculosExtDAO;
import finanmadrid.persistencia.ext.dao.VwProsVehiculoCotizacionExtDAO;
import finanmadrid.persistencia.pojo.VwMenuActiva;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;

public class DatosVehiculoManejador extends BaseActivacionManejador implements DatosVehiculoActivacionService {
	private final transient VehiculosExtDAO vehiDAO = new VehiculosExtDAO();
	private final transient VwProsVehiculoCotizacionExtDAO vpvcDAO = new VwProsVehiculoCotizacionExtDAO();

	private Long sts[] = { 4L, 30L, 11L };

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * finanmadrid.dominio.activacion.DatosVehiculoActivacionService#center(
	 * finanmadrid.forms.activacion.ActivacionForm)
	 */
	public void center(ActivacionForm bean) {
		if (bean.getOp() != null) {
			if (Parser.isCad(bean.getIdProsOper())) {
				SeriesBean oper = new SeriesBean();
				mkSeries(oper, bean);//busca el vehiculo mediante la vista VwProsVehiculoCotizacion

				if (!isValidSt(oper.getProsOper(), sts)) {
					catalogaSiafaErrorParam(new FinanMadridException(), "msg.noStatus");
					return;
				}
				if (bean.getOp().equals(Mensajes.messages.getMessage("Accion.svSer"))) {
					
					RegistroTiempos tiempo = new RegistroTiempos("ACTIVACIONES_DATOS_VEHICULO","GUARDAR");
					tiempo.start();
					saveSeries(oper, bean);
					tiempo.detener();
					tiempo.imprimir();

				}
				mkCarSeries(oper, bean);
			}

			if (bean.getOp().equals(Mensajes.messages.getMessage("Accion.find"))) {
				bean.setLisOperaActBean(mkListOperAct(bean));
			}

		}
		mkBean(bean, getStrSts(sts));
		bean.setOp("");
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * finanmadrid.dominio.activacion.DatosVehiculoActivacionService#mkListOperAct
	 * (finanmadrid.forms.activacion.ActivacionForm)
	 */
	public List<VwMenuActiva> mkListOperAct(ActivacionForm bean) {
		VwMenuActiva act = new VwMenuActiva();
		if (Parser.isCad(bean.getIdProsOper()))
			act.setIdProsOper(new Long(bean.getIdProsOper()));
		if (Parser.isCad(bean.getTxtNombre()))
			act.setNombre(bean.getTxtNombre());
		if (Parser.isCad(bean.getTxtPaterno()))
			act.setPaterno(bean.getTxtPaterno());
		if (Parser.isCad(bean.getTxtMaterno()))
			act.setMaterno(bean.getTxtMaterno());
		return vwMenActDAO.findByEdo(act, getStrSts(sts), bean.getOper().getDatos());
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * finanmadrid.dominio.activacion.DatosVehiculoActivacionService#mkCarSeries
	 * (finanmadrid.beans.activacion.SeriesBean,
	 * finanmadrid.forms.activacion.ActivacionForm)
	 */
	public void mkCarSeries(SeriesBean oper, ActivacionForm bean) {
		if (oper.getVehi() == null)
			return;
		bean.setTxtMotor(oper.getVehi().getNumMotor());
		bean.setTxtSerie(oper.getVehi().getSerie());
		bean.setTxtPlaca(oper.getVehi().getPlacas());
		bean.setTxtFactura(oper.getVehi().getNumFactura());
		bean.setNciRepuve(oper.getVehi().getNciRepuve());
	}

	private void chSeries(ActivacionForm bean, SeriesBean oper) {
		oper.getVehi().setNumMotor(bean.getTxtMotor());
		oper.getVehi().setSerie(bean.getTxtSerie());
		oper.getVehi().setPlacas(bean.getTxtPlaca());
		oper.getVehi().setNumFactura(bean.getTxtFactura());
		oper.getVehi().setNciRepuve(bean.getNciRepuve());
	}

	private void mkCarDB(SeriesBean bean) {
		VwProsVehiculoCotizacion pvc = vpvcDAO.findByPOper(bean.getProsOper().getIdProsOper());
		if (pvc == null)
			return;
		bean.setVehi(pvc.getVehiculos());
	}

	private void mkSeries(SeriesBean oper, ActivacionForm bean) {
		oper.setProsOper(pOperDAO.findById(Parser.mkLong(bean.getIdProsOper())));
		if (oper.getProsOper() == null)
			return;
		mkCarDB(oper);
		if (oper.getVehi() == null) {
			return;
		}
	}

	private void saveSeries(SeriesBean oper, ActivacionForm bean) {
		chSeries(bean, oper);
		if (!Parser.isCad(oper.getVehi().getNumMotor()) || !Parser.isCad(oper.getVehi().getSerie()))
			return;
		Session session = HibernateSessionFactory.getSession();
		session.flush();
		session.clear();
		Transaction tx = session.beginTransaction();
		try {
			vehiDAO.attachDirty(oper.getVehi());
			pOperDAO.attachDirty(oper.getProsOper()/* , bean.getIdUsr() */);
			// bitacoraManejador.logEstatusSolicitud(bean.getIdUsr(),
			// oper.getProsOper());
			tx.commit();
			cataloga("msg.save");
		} catch (Exception e) {
			tx.rollback();
			catalogaSiafaErrorParam(e, "msg.errSaveData");
		} finally {
			session.close();	
		}
		
	}
}
