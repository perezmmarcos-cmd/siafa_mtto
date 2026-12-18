package finanmadrid.dominio.contabilidad;

@SuppressWarnings("unchecked")
public class Provision extends GenerarContables {
//
//	private String idProvision = null;
//	private transient final CatTransaccionExtDAO dao = new CatTransaccionExtDAO();
//	private transient final CatProcesosExtDAO proDAO = new CatProcesosExtDAO();
//
//	/**
//	 * 
//	 * @param idProvision
//	 */
//	public Provision(String idProvision, String tipoMovimiento) {
//		this.idProvision = idProvision;
//	}
//
//	/**
//	 * 
//	 */
//	public Provision() {
//		super();
//	}
//
//	public List<AsientosContables> getProceso(ActivaContaBean bean, Contabilidad conta) {
//		if (bean.getIdProceso() == null)
//			return null;
//		List<AsientosContables> asienta = new ArrayList<AsientosContables>();
//		CatTransacciones tx = new CatTransacciones();
//		tx.setCatProcesos(proDAO.findById(bean.getIdProceso()));
//		List<CatTransacciones> pros = dao.findBy(tx);
//		if (pros != null && pros.size() > 0) {
//			for (CatTransacciones pro : pros) {
//				try {
//					if (!getTransaccion(pro.getIdTransaccion(), bean, conta, asienta))
//						return null;
//				} catch (Exception e) {
//					catalogaError(e);
//					return null;
//				}
//			}
//		}
//		return asienta;
//	}
//
//	private boolean getTransaccion(Long idTransaccion, ActivaContaBean vo, Contabilidad conta, List<AsientosContables> asienta) throws Exception {
//		CatTransacciones transaccion = dao.findById(idTransaccion);
//		Date fecha = null;
//		CatPeriodosContables catPeriodo = getPeriodo();
//		if (catPeriodo == null || !Parser.isCad(catPeriodo.getPeriodo())) {
//			throw new FinanMadridException();
//		}
//		fecha = getFecha(catPeriodo.getPeriodo());
//		dao.setValoresRemplazo(new HashMap<String, String>());
//		dao.getValoresRemplazo().put("__FECHA", Parser.polizaDate(fecha));
//		dao.getValoresRemplazo().put("__ID", vo.getOpera().getIdOper() + "");
//		List<Object[]> objetos = dao.obtenerValores(transaccion);
//		try {
//			for (Object[] o : objetos) {
//				GeneraBean bean = new GeneraBean();
//				bean.setIdTransaccion("" + transaccion.getIdTransaccion());
//
//				bean.setContrato("" + o[0]);
//				bean.setFecha(fecha);
//				bean.setConta(conta);
//
//				if (o.length > 1) {
//					bean.setCondicion("" + o[1]);
//				}
//
//				bean.setTipoMovimiento(vo.getTipoMovimiento());
//				bean.setIdProceso(vo.getOpera().getIdOper() + "");
//				bean.setReferencia(vo.getReferencia());
//				bean.setConta(conta);
//				bean.setCatReferencia(vo.getRef());
//				asiento(bean, asienta);
//			}
//		} catch (Exception e) {
//			Logger.log(Logger.ERROR, Provision.class.getName() + " Error: " + e.getMessage());
//			return false;
//		}
//		return true;
//
//	}
//
//	/**
//	 * @return the idProvision
//	 */
//	public String getIdProvision() {
//		return idProvision;
//	}
//
//	/**
//	 * @param idProvision
//	 *            the idProvision to set
//	 */
//	public void setIdProvision(String idProvision) {
//		this.idProvision = idProvision;
//	}
}
