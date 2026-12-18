package finanmadrid.persistencia.ext.dao;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.DAO.ArchivoPagoDAO;
import finanmadrid.persistencia.ext.pojo.VwMenuActivaPago;
import finanmadrid.persistencia.pojo.ArchivoPago;
import finanmadrid.persistencia.pojo.VwMenuActiva;

public class VwMenuActivaPagosExtDAO extends BaseHibernateDAO {
	private String ruta;
	private String archivo;

	public List<VwMenuActivaPago> creaVista(List<VwMenuActiva> lstDatos) {

		List<ArchivoPago> lstPago = new ArrayList<ArchivoPago>();
		List<VwMenuActivaPago> nuevalstDatos = new ArrayList<VwMenuActivaPago>(lstDatos.size());

		for (VwMenuActiva listado : lstDatos) {
			ArchivoPagoDAO beanArchPago = new ArchivoPagoDAO();

			VwMenuActivaPago item = new VwMenuActivaPago();
			item.setIdProsOper(listado.getIdProsOper());
			lstPago = beanArchPago.findByProperty("idProsOper", listado.getIdProsOper());
			if (lstPago.size() != 0) {
				item.setArchivo(lstPago.get(0).getArchivo());
				item.setRuta(lstPago.get(0).getRuta());
			} else {
				item.setArchivo("-");
				item.setRuta("/");
			}
			item.setMaterno(listado.getMaterno());
			item.setPaterno(listado.getPaterno());
			item.setNombre(listado.getNombre());
			item.setOperaciones(listado.getOperaciones());
			item.setProspectoOperaciones(listado.getProspectoOperaciones());
			item.setMonto(listado.getMonto());

			nuevalstDatos.add(item);
		}
		return nuevalstDatos;
	}

	public String getRuta() {
		return ruta;
	}

	public void setRuta(String ruta) {
		this.ruta = ruta;
	}

	public String getArchivo() {
		return archivo;
	}

	public void setArchivo(String archivo) {
		this.archivo = archivo;
	}

}
