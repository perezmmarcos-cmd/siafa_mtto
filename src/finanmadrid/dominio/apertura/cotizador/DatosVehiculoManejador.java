package finanmadrid.dominio.apertura.cotizador;

import hildebrando.framework.util.Fechas;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.fmm.dao.HibernateSessionFactory;
import org.hibernate.Session;
import org.hibernate.Transaction;

import finanmadrid.beans.apertura.cotizador.DatosVehiculoBean;
import finanmadrid.beans.solicitud.AccesorioBean;
import finanmadrid.comun.dominio.CatalogosManejador;
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.comun.dominio.Mensajes;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.apertura.AccessManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.forms.apertura.cotizador.DatosVehiculoForm;
import finanmadrid.persistencia.DAO.CatMarcasDAO;
import finanmadrid.persistencia.DAO.CatModelosDAO;
import finanmadrid.persistencia.DAO.CatTipoVehiculoDAO;
import finanmadrid.persistencia.DAO.CatTiposRamoDAO;
import finanmadrid.persistencia.ext.dao.ProspectoExtDAO;
import finanmadrid.persistencia.ext.dao.ProspectoOperacionesExtDAO;
import finanmadrid.persistencia.ext.dao.VehiculosExtDAO;
import finanmadrid.persistencia.pojo.CatCiudades;
import finanmadrid.persistencia.pojo.CatEstados;
import finanmadrid.persistencia.pojo.CatModelos;
import finanmadrid.persistencia.pojo.CatModelosId;
import finanmadrid.persistencia.pojo.CatTipoVehiculo;
import finanmadrid.persistencia.pojo.CatTiposRamo;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.Vehiculos;
import finanmadrid.persistencia.pojo.seguros.FmatfTCatTipoBroker;

/**
 * manejar los vehiculos y las ligas a las operaciones.
 * 
 * @author Ruben Gutierrez Hernandez
 * @version 1.0.0, 03/07/2007 20100526 jbalderas
 */

public class DatosVehiculoManejador extends AccessManejador implements DatosVehiculoService{
	private transient VehiculosExtDAO vehiculosDAO = new VehiculosExtDAO();
	private transient ProspectoExtDAO prospectoExtDAO = new ProspectoExtDAO();
	private transient CatModelosDAO modDAO = new CatModelosDAO();
	private transient CatMarcasDAO marDAO = new CatMarcasDAO();
	private transient CatTipoVehiculoDAO tpVeDAO = new CatTipoVehiculoDAO();
//	private transient CatUsoVehiculoDAO usoVeDAO = new CatUsoVehiculoDAO();
	private transient CatTiposRamoDAO tiposRamoDAO = new CatTiposRamoDAO();
	private transient ProspectoOperacionesExtDAO prospectoOpeDao = new ProspectoOperacionesExtDAO (); 

	public CatModelos mkSModel(String model) {
		String dcars[] = model.split("-");
		if (dcars.length < 4)
			return null;
		Long year = Parser.mkLong(dcars[0]);
		Long cveMarca = Parser.mkLong(dcars[1]);
		Long cveRamo = Parser.mkLong(dcars[3]);
		Long cveModelo = Parser.mkLong(dcars[2]);
		if (year == null || cveMarca == null || cveRamo == null || cveModelo == null)
			return null;
		return mkModelo(year, cveMarca, cveRamo, cveModelo);
	}

	private CatModelos mkModelo(Long year, Long cveMarca, Long cveRamo, Long cveModelo) {
		CatModelosId id = new CatModelosId();
		id.setAnio(year);
		id.setCatMarcas(marDAO.findById(cveMarca));
		id.setCatTiposRamo(tiposRamoDAO.findById(cveRamo));
		id.setCveModelo(cveModelo);
		return modDAO.findById(id);
	}

	
	/**
	 * busca las cotizaciones relacionadas a los vehiculos ha ser desactivados
	 * 
	 * @param accs
	 *            accesorios vehiculos y cotizaciones
	 * @param acc
	 *            accesorio desactivado de la operacion
	 * @param bean
	 */
	private void invalidaCotizas(AccesorioBean racc, DatosVehiculoForm bean) {
		List<AccesorioBean> cotizas = findAccs(prospectoExtDAO.creaProspecto(racc.getMap().getId().getProspectoOperaciones().getIdProsOper(), 
								null, AperturaConstantes.TipoAccesorio.COTIZACION.getIdLong(), null, null, AperturaConstantes.ACTIVO, null));
		for (AccesorioBean cot : cotizas) {
			cot.getMap().setStatusActivo("N");
			bean.getVehiculo().getCotizas().add(cot);
		}
		racc.getMap().setStatusActivo("N");
		bean.setNoCotiza(Mensajes.messages.getMessage("msg.noCotizacion"));
	}

	/**
	 * inicializa el bean con los datos de los vehiculos
	 * 
	 * @param bean
	 *            objeto donde se carga el bean
	 */
	private void context(DatosVehiculoForm bean) {
		if (bean.getVehiculo() == null) {
			bean.setVehiculo(new DatosVehiculoBean());
		}
		bean.getVehiculo().setAcc(new AccesorioBean());
		bean.getVehiculo().getAcc().setVo(new Vehiculos());
		bean.getVehiculo().getAcc().setPersiste(true);
		copiaDatos(bean, (Vehiculos) bean.getVehiculo().getAcc().getVo());
		bean.getVehiculo().setCotizas(new ArrayList<AccesorioBean>());
		bean.getVehiculo().setVehiculos(findAccs(prospectoExtDAO.creaProspecto(Parser.mkLong(bean.getIdProsOper()), null, 
				AperturaConstantes.TipoAccesorio.VEHICULO.getIdLong(), null, null, AperturaConstantes.ACTIVO, null)));
	}

	/**
	 * administra los objetos vehiculos persistentes de la operacion
	 * 
	 * @param objeto
	 *            de la forma
	 */
	public void inserta(DatosVehiculoForm bean) throws FinanMadridException {
		if (bean.getIdProsOper() == null) {
			throw new FinanMadridException("No Vehiculo" + getClass().getCanonicalName());
		}
		context(bean);
		for (AccesorioBean racc : bean.getVehiculo().getVehiculos()) {
			if (!bean.getVehiculo().getAcc().isPersiste() || verificaCambio((Vehiculos) racc.getVo(), (Vehiculos) bean.getVehiculo().getAcc().getVo())) {
				invalidaCotizas(racc, bean);
			} else {
				bean.getVehiculo().getAcc().setPersiste(false);
			}
		}
		if (bean.getVehiculo().getAcc().isPersiste()) {
			bean.getVehiculo().getAcc().setMap(
					prospectoExtDAO.creaProspecto(Parser.mkLong(bean.getIdProsOper()), Parser.mkLong(bean.getIdPersona()), AperturaConstantes.TipoAccesorio.VEHICULO.getIdLong(), AperturaConstantes.Rol.TITULAR.getIdLong(),
							SiafaConstantes.TipoPersona.FISICA.getId(), AperturaConstantes.ACTIVO, null));
			bean.getVehiculo().getVehiculos().add(bean.getVehiculo().getAcc());
		}
		saveDB(bean);
	}

	private void saveDB(DatosVehiculoForm bean) {
		Session session = HibernateSessionFactory.getSession();
		Transaction tx = session.beginTransaction();
		try {
			for (AccesorioBean racc : bean.getVehiculo().getVehiculos()) {
				if (((Vehiculos) racc.getVo()).getIdVehiculo() == null) {
					((Vehiculos) racc.getVo()).setIdVehiculo(vehiculosDAO.maxId());
					racc.getMap().getId().setIdAccesorio(((Vehiculos) racc.getVo()).getIdVehiculo());
				}
				prospectoExtDAO.attachDirty(racc.getMap());
				vehiculosDAO.attachDirty((Vehiculos) racc.getVo());
			}
			for (AccesorioBean racc : bean.getVehiculo().getCotizas()) {
				prospectoExtDAO.attachDirty(racc.getMap());
			}
			
			//DEBE HACER UN SAVE EN PROSPECTO OPERACIONES			
			ProspectoOperaciones prospectoO = prospectoOpeDao.findById(new Long(bean.getIdProsOper()));
			
			prospectoO.setFmatfTCatTipoBroker(new FmatfTCatTipoBroker(new Long(bean.getRadBroker())));
			prospectoO.setNombreAseguradora("");
			prospectoO.setNombrePaquete("");
			prospectoO.setSeguroGratis("");
			prospectoOpeDao.save(prospectoO);
			
			tx.commit();
		} catch (Exception e) {
			tx.rollback();
			catalogaError(e);
		} finally {
			//session.flush();
			session.clear();
			session.close();
		}
	}
	
	public List<ClaveDescripcion> mkCboTpVehiculo(long ramo) throws FinanMadridException {
		try {
			CatTipoVehiculoDAO tpVeDAO = new CatTipoVehiculoDAO();
			CatalogosManejador cata = new CatalogosManejador();
			List<CatTipoVehiculo> tvs = tpVeDAO.findByProperty("catTiposRamo.cveRamo", ramo);
			return cata.catTiposFRamo(tvs);
		} catch (Exception e) {
			throw new FinanMadridException(e);
		}
	}

	private void copiaDatos(DatosVehiculoForm bean, Vehiculos vehiculos) {
		vehiculos.setUsado(bean.getRadUsado());
		if ("S".equals(vehiculos.getUsado())) {
			vehiculos.setFechaFactura(Fechas.datConvierteFecha(bean.getTxtFechaFact(), "dd/MM/yyyy"));
		}

		vehiculos.setCatCiudades(new CatCiudades());
		vehiculos.getCatCiudades().setCveCiudad(bean.getCboCiudad());
		vehiculos.setCatEstados(new CatEstados());
		vehiculos.getCatEstados().setCveEstado(bean.getCboEstado());
		vehiculos.setUsuario(bean.getUser().getUsuario());
		vehiculos.setFechaCambio(new Date());
		Long ctv = bean.getCboTipoVehiculo();
		if (ctv != null)
			vehiculos.setCatTipoVehiculo(tpVeDAO.findById(ctv));
		Long cuv = bean.getCboUsoVehiculo();
		if (cuv != null){
			vehiculos.setCveUsoVehiculo(cuv);
		}
		vehiculos.setCatModelos(new CatModelos());
		vehiculos.getCatModelos().setId(new CatModelosId());
		Long cvm = bean.getCboMarca();
		if (cvm != null)
			vehiculos.getCatModelos().getId().setCatMarcas(marDAO.findById(cvm));
		vehiculos.getCatModelos().getId().setCveModelo(bean.getCboModelo());
		vehiculos.getCatModelos().getId().setAnio(bean.getCboAnio());
		Long cr = bean.getCboRamo();
		if (cr != null) {
			vehiculos.getCatModelos().getId().setCatTiposRamo((CatTiposRamo)findById(cr,CatTiposRamo.class));
		}
		vehiculos.setCatModelos(modDAO.findById(vehiculos.getCatModelos().getId()));
	}


	private boolean verificaCambio(Vehiculos ant, Vehiculos act) {
		if (!ant.getUsado().equals(act.getUsado()))
			return true;
		if (ant.getCatModelos() == null || act.getCatModelos() == null || !ant.getCatModelos().equals(act.getCatModelos()) || !ant.getCatModelos().getId().getCveModelo().equals(act.getCatModelos().getId().getCveModelo())
				|| ant.getCatModelos().getId().getAnio().equals(act.getCatModelos().getId().getAnio()))
			return true;
		if (ant.getCatTipoVehiculo() == null || act.getCatTipoVehiculo() == null || !ant.getCatTipoVehiculo().equals(act.getCatTipoVehiculo()) || !ant.getCatTipoVehiculo().getCveTipoVehiculo().equals(act.getCatTipoVehiculo().getCveTipoVehiculo()))
			return true;
//		if (ant.getCatUsoVehiculo() == null || act.getCatUsoVehiculo() == null || !ant.getCatUsoVehiculo().equals(act.getCatUsoVehiculo()) || !ant.getCatUsoVehiculo().getCveUsoVehiculo().equals(act.getCatUsoVehiculo().getCveUsoVehiculo()))
//			return true;
		return false; // diferente;
	}

	public Vehiculos mkVehi(String idMod, String idMarca, String anio, String idRamo) {
		Vehiculos vehiculo = new Vehiculos();
		vehiculo = new Vehiculos();
		CatModelosId id = new CatModelosId();
		id.setCveModelo(Parser.mkLong(idMod));
		id.setCatMarcas(marDAO.findById(Parser.mkLong(idMarca)));
		id.setAnio(Parser.mkLong(anio));
		id.setCatTiposRamo((CatTiposRamo)findById(Parser.mkLong(idRamo),CatTiposRamo.class));
		vehiculo.setCatModelos(modDAO.findById(id));
		return vehiculo;
	}

}
