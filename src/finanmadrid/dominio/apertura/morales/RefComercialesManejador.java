package finanmadrid.dominio.apertura.morales;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.dao.HibernateSessionFactory;
import org.hibernate.Session;
import org.hibernate.Transaction;

import finanmadrid.beans.apertura.pmorales.RefComercialesBean;
import finanmadrid.beans.solicitud.DomicilioBean;
import finanmadrid.beans.solicitud.TelefonoBean;
import finanmadrid.beans.solicitud.moral.RefComercialBean;
import finanmadrid.comun.dominio.Manejador;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes;
import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.AperturaConstantes.TipoAccesorio;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.persistencia.DAO.CatRelacionesComercialesDAO;
import finanmadrid.persistencia.ext.dao.DomiciliosExtDAO;
import finanmadrid.persistencia.ext.dao.ProspectoExtDAO;
import finanmadrid.persistencia.ext.dao.RefComercialesExtDAO;
import finanmadrid.persistencia.ext.dao.TelefonosExtDAO;
import finanmadrid.persistencia.pojo.CatCiudades;
import finanmadrid.persistencia.pojo.CatEstados;
import finanmadrid.persistencia.pojo.CatTipoTelefonos;
import finanmadrid.persistencia.pojo.CatTiposCalle;
import finanmadrid.persistencia.pojo.Domicilios;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.RefComerciales;
import finanmadrid.persistencia.pojo.Telefonos;

/**
 * Clase encargada de proporcionar una base para las clases manejadoras
 *
 * @author Ruben Gutierrez Hernandez
 * @version 1.0.0, 28/06/2007
 * @version 1.0.1,  jbalderas 20/10/2008 
 * @version 1.0.2,  amarroquin 11/11/2009
 */
public class RefComercialesManejador extends Manejador {

	private static final Log log = LogFactory.getLog(RefComercialesManejador.class);
	
	private transient ProspectoExtDAO prospectoExtDAO = new ProspectoExtDAO();
	private transient RefComercialesExtDAO refComercialesDAO = new RefComercialesExtDAO();
	private transient TelefonosExtDAO telefonosDAO = new TelefonosExtDAO();
	private transient DomiciliosExtDAO domiciliosDAO = new DomiciliosExtDAO();
	private transient CatRelacionesComercialesDAO crcDAO = new CatRelacionesComercialesDAO();

	/**
	 * Inserta o actualiza una referencia comercial y sus accesorios a BD
	 * 
	 * @param refComercialesBean
	 */
	public void guardar(RefComercialesBean refComercialesBean) {
		RefComercialBean refComercialBean = new RefComercialBean();
		TelefonoBean telefonoBean = new TelefonoBean();
		DomicilioBean domicilioBean = new DomicilioBean();
		
		Long idProsOper = Parser.mkLong(refComercialesBean.getTxtIdProsOper());
		Long idPersona = Parser.mkLong(refComercialesBean.getTxtIdPersona());
		Long idRefComercial = Parser.mkLong(refComercialesBean.getIdRefComercial());
		
		try {
			if (idRefComercial == null) {
				log.info("[Iniciando] Insercion de Referencia Comercial");
				if (verificaExiste(idProsOper, refComercialesBean.getTxtRazonSocial(),refComercialBean.getRefComercial())) {
					// Obtien los modelos de BD
					obtenerReferenciaComercial(idProsOper, idPersona, idRefComercial, refComercialBean, domicilioBean, telefonoBean);
					// Actualiza la info de los modelos con la info de la forma
					copiaDatos(refComercialesBean, refComercialBean.getRefComercial(), domicilioBean.getDom(), telefonoBean.getTelefono());
					actualizarReferenciaComercial(refComercialBean.getRefComercial(), domicilioBean.getDom(), telefonoBean.getTelefono());
				} else {
					copiaDatos(refComercialesBean, refComercialBean.getRefComercial(), domicilioBean.getDom(), telefonoBean.getTelefono());
					insertarReferenciaComercial(idProsOper, idPersona, refComercialBean.getRefComercial(), domicilioBean.getDom(), telefonoBean.getTelefono());
					borraDatos(refComercialesBean);
				}
				log.info("Insercion de Referencia Comercial [Terminada]");
			} else {
				log.info("[Iniciando] Actualización de Referencia Comercial");
				// Obtien los modelos de BD
				obtenerReferenciaComercial(idProsOper, idPersona, idRefComercial, refComercialBean, domicilioBean, telefonoBean);
				// Actualiza la info de los modelos con la info de la forma
				copiaDatos(refComercialesBean, refComercialBean.getRefComercial(), domicilioBean.getDom(), telefonoBean.getTelefono());
				actualizarReferenciaComercial(refComercialBean.getRefComercial(), domicilioBean.getDom(), telefonoBean.getTelefono());
				log.info("Actualización de Referencia Comercial [Terminanda]");
			}
		} catch (Exception e) {
			catalogaError(e);
			e.printStackTrace();
			log.error("Actualización de Referencia Comercial [Termino con Errores]");
		}
	}
	
	/**
	 * Inserta una nueva referencia comercial y sus accesorios  a BD
	 * 
	 * @param refComercialesBean
	 */
	public void insertarReferenciaComercial(Long idProsOper, Long idPersona, RefComerciales refComercial,Domicilios domicilio, Telefonos telefono) throws Exception{
		
		Session session = HibernateSessionFactory.getSession();
		Transaction tx = session.beginTransaction();
		try {
			
			refComercialesDAO.attachDirty(refComercial);
			Prospecto prospecto= prospectoExtDAO.creaProspecto(idProsOper, idPersona, TipoAccesorio.REFERENCIAS_COMERCIALES.getIdLong(), Rol.TITULAR.getIdLong(), TipoPersona.FISICA.getId(), AperturaConstantes.ACTIVO, refComercial.getIdRefComercial());
			prospectoExtDAO.attachDirty(prospecto);
			
			//guarda telefono
			telefonosDAO.attachDirty(telefono);
			prospecto = prospectoExtDAO.creaProspecto(idProsOper, refComercial.getIdRefComercial(), TipoAccesorio.TELEFONO.getIdLong(), Rol.REFERENCIA_COMERCIAL.getIdLong(), TipoPersona.MORAL.getId(), AperturaConstantes.ACTIVO, telefono.getIdTelefono());
			prospectoExtDAO.attachDirty(prospecto);
			
			//guarda domicilio
			domiciliosDAO.attachDirty(domicilio);
			prospecto = prospectoExtDAO.creaProspecto(idProsOper, refComercial.getIdRefComercial(), TipoAccesorio.DOMICILIO.getIdLong(), Rol.REFERENCIA_COMERCIAL.getIdLong(), TipoPersona.MORAL.getId(), AperturaConstantes.ACTIVO, domicilio.getIdDomicilio());
			prospectoExtDAO.attachDirty(prospecto);
			
			tx.commit();
		} catch (Exception e) {
			tx.rollback();
			throw e;
		} finally {
			session.close();
		}
	}
	
	/**
	 * Actualiza una referencia comercial y sus accesorios de BD
	 * 
	 * @param refComercial
	 * @param domicilio
	 * @param telefono
	 */
	public void actualizarReferenciaComercial(RefComerciales refComercial,Domicilios domicilio, Telefonos telefono) throws Exception{
		
		Session session = HibernateSessionFactory.getSession();
		Transaction tx = session.beginTransaction();
		try {
			refComercialesDAO.attachDirty(refComercial);
			telefonosDAO.attachDirty(telefono);
			domiciliosDAO.attachDirty(domicilio);
			
			tx.commit();
		} catch (Exception e) {
			tx.rollback();
			throw e;
		} finally {
			session.close();
		}
	}

	/**
	 * Elimina la referecia comercial y sus accesorios. Borra los controles de la forma.
	 * 
	 * @param refComercialBean
	 * @param domicilioBean
	 * @param telefonoBean
	 */
	public void eliminar(RefComercialesBean refComercialesBean){
		RefComercialBean refComercialBean =  new RefComercialBean();
		DomicilioBean domicilioBean =  new DomicilioBean();
		TelefonoBean telefonoBean = new TelefonoBean();
		
		Long idProsOper = Parser.mkLong(refComercialesBean.getTxtIdProsOper());
		Long idPersona = Parser.mkLong(refComercialesBean.getTxtIdPersona());
		Long idRefComercial = Parser.mkLong(refComercialesBean.getIdRefComercial());
		
		try {
			obtenerReferenciaComercial(idProsOper, idPersona, idRefComercial, refComercialBean, domicilioBean, telefonoBean);
			eliminaReferenciaComercial(refComercialBean, domicilioBean, telefonoBean);
			borraDatos(refComercialesBean);	
		} catch (Exception e) {
			catalogaError(e);
		}
	}
	
	/**
	 * Elimina la referecia comercial, domicilio y telefono de BD
	 * 
	 * @param refComercialesBean
	 * @param refComercial
	 * @param domicilio
	 * @param telefono
	 */
	private void eliminaReferenciaComercial(RefComercialBean refComercialBean,DomicilioBean domicilioBean, TelefonoBean telefonoBean) throws Exception{
		Session session = HibernateSessionFactory.getSession();
		Transaction tx = session.beginTransaction();
		try {
			if (refComercialBean != null) {
				refComercialesDAO.delete(refComercialBean.getRefComercial());
				prospectoExtDAO.delete(refComercialBean.getAccess(),session);
			}
			if (telefonoBean != null) {
				telefonosDAO.delete(telefonoBean.getTelefono());
				prospectoExtDAO.delete(telefonoBean.getAccess(),session);
			}
			if (domicilioBean != null) {
				domiciliosDAO.delete(domicilioBean.getDom());
				prospectoExtDAO.delete(domicilioBean.getPDom(),session);
			}
			tx.commit();
		} catch (Exception e) {
			tx.rollback();
			throw e;
		} finally {
			session.close();
		}
	}
	
	/**
	 * 
	 * 
	 * @param refComercialesBean
	 * @param refComercial
	 * @param domicilio
	 * @param telefono
	 */
	public void obtenerReferenciaComercial(Long idProsOper, Long idPersona, Long idRefComercial, RefComercialBean refComercialBean,DomicilioBean domicilioBean, TelefonoBean telefonoBean) {
		
		List<Prospecto> accesorio = prospectoExtDAO.verificaAccesorio(idProsOper, TipoAccesorio.REFERENCIAS_COMERCIALES.getIdLong(), idPersona, Rol.TITULAR.getIdLong(),idRefComercial);
		Prospecto prospecto = (Prospecto) accesorio.get(0);
		if (accesorio != null && !accesorio.isEmpty()) {
			refComercialBean.setAccess(prospecto);
			refComercialBean.setRefComercial(refComercialesDAO.findById(prospecto.getId().getIdAccesorio()));
		}
		
		accesorio = prospectoExtDAO.verificaAccesorio(idProsOper, TipoAccesorio.DOMICILIO.getIdLong(), idRefComercial, Rol.REFERENCIA_COMERCIAL.getIdLong(), null);
		prospecto = (Prospecto) accesorio.get(0);
		if (accesorio != null && !accesorio.isEmpty()) {
			domicilioBean.setPDom(prospecto);
			domicilioBean.setDom(domiciliosDAO.findById(prospecto.getId().getIdAccesorio()));
		}
		
		accesorio = prospectoExtDAO.verificaAccesorio(idProsOper, TipoAccesorio.TELEFONO.getIdLong(), idRefComercial, Rol.REFERENCIA_COMERCIAL.getIdLong(), null);
		prospecto = (Prospecto) accesorio.get(0);
		if (accesorio != null && !accesorio.isEmpty()) {
			telefonoBean.setAccess(prospecto);
			telefonoBean.setTelefono(telefonosDAO.findById(prospecto.getId().getIdAccesorio()));
		}
	}
	
	/**
	 * Borra los datos del formulario
	 * 
	 * @param refComercialesBean
	 */
	public void limpia(RefComercialesBean refComercialesBean) {
		try {
			borraDatos(refComercialesBean);
		} catch (Exception e) {
			catalogaError(e);
		}
	}

	/**
	 * 
	 * 
	 * @param refComercialesBean
	 * @param refComercial
	 * @param telefonoBean
	 * @param domicilioBean
	 */
	private void copiaDatos(RefComercialesBean refComercialesBean, RefComerciales refComercial, Domicilios domicilio, Telefonos telefono) {
		//REFERENCIA COMERCIAL
		refComercial.setRazonSocial(refComercialesBean.getTxtRazonSocial());
		refComercial.setCatRelacionesComerciales(crcDAO.findById(Parser.mkLong(refComercialesBean.getCboRelacion())));
		
		//DOMICILIO
		domicilio.setCalle(refComercialesBean.getTxtCalle());
		domicilio.setCp(refComercialesBean.getTxtCP());
		domicilio.setNumeroExt(refComercialesBean.getTxtNoExt());
		domicilio.setNumeroInt(refComercialesBean.getTxtNoInt());
		domicilio.setCatEstados(null);
		if (refComercialesBean.getCboEstado() != null && !refComercialesBean.getCboEstado().equals("")) {
			domicilio.setCatEstados(new CatEstados());
			domicilio.getCatEstados().setCveEstado(Parser.mkLong(refComercialesBean.getCboEstado()));
		}

		domicilio.setCatCiudades(null);
		if (refComercialesBean.getCboCiudad() != null && !refComercialesBean.getCboCiudad().equals("")) {
			domicilio.setCatCiudades(new CatCiudades());
			domicilio.getCatCiudades().setCveCiudad(Parser.mkLong(refComercialesBean.getCboCiudad()));
		}
		if (refComercialesBean.getCboColonia() != null && !refComercialesBean.getCboColonia().equals(""))
			domicilio.setColonia(refComercialesBean.getCboColonia());
		else
			domicilio.setColonia(null);
		if (refComercialesBean.getCboCalle() != null && !refComercialesBean.getCboCalle().equals("")) {
			domicilio.setCatTiposCalle(new CatTiposCalle());
			domicilio.getCatTiposCalle().setCveTipoCalle(Parser.mkLong(refComercialesBean.getCboCalle()));
		} else {
			domicilio.setCatTiposCalle(null);
		}
		
		//TELEFONO
		CatTipoTelefonos catTipoTelefonos = new CatTipoTelefonos();
		catTipoTelefonos.setCveTipoTelefono(Parser.mkLong(refComercialesBean.getCboTipoTel()));
		telefono.setCatTipoTelefonos(catTipoTelefonos);
		telefono.setTelefono(refComercialesBean.getTxtTelefono());
		telefono.setLada(refComercialesBean.getTxtLada());
		telefono.setExtension(refComercialesBean.getTxtExtension());
	}

	/**
	 * Borra datos del formulario
	 * 
	 * 
	 * @param refComercialesBean
	 */
	private void borraDatos(RefComercialesBean refComercialesBean) {
		refComercialesBean.setTxtRazonSocial("");
		refComercialesBean.setCboCalle("");
		refComercialesBean.setTxtCalle("");
		refComercialesBean.setCboColonia("");
		refComercialesBean.setTxtCP("");
		refComercialesBean.setTxtNoExt("");
		refComercialesBean.setTxtNoInt("");
		refComercialesBean.setCboCiudad("");
		refComercialesBean.setCboEstado("");
		refComercialesBean.setCboTipoTel("");
		refComercialesBean.setTxtTelefono("");
		refComercialesBean.setTxtLada("");
		refComercialesBean.setTxtExtension("");
		refComercialesBean.setIdRefComercial("");
		refComercialesBean.setCboRelacion("");
	}

	/**
	 * 
	 * @param refComercialesBean
	 * @param refComerciales
	 * @param telefonos
	 * @param domicilios
	 */
	public void cargaDatos(RefComercialesBean refComercialesBean, RefComerciales refComerciales, Telefonos telefonos, Domicilios domicilios) {
		
		//REFERENCIA COMERCIAL
		refComercialesBean.setIdRefComercial(refComerciales.getIdRefComercial().toString());
		refComercialesBean.setTxtRazonSocial(refComerciales.getRazonSocial().trim());
		refComercialesBean.setCboRelacion(refComerciales.getCatRelacionesComerciales().getCveRelacionComercial() + "");
		
		//DOMICILIOS
		if (domicilios.getCatTiposCalle() != null)
			refComercialesBean.setCboCalle(domicilios.getCatTiposCalle().getCveTipoCalle().toString().trim());
		else
			refComercialesBean.setCboCalle("");
		if (domicilios.getCalle() != null)
			refComercialesBean.setTxtCalle(domicilios.getCalle().trim());
		else
			refComercialesBean.setTxtCalle("");
		if (domicilios.getCp() != null)
			refComercialesBean.setTxtCP(domicilios.getCp().trim());
		else
			refComercialesBean.setTxtCP("");
		if (domicilios.getNumeroExt() != null)
			refComercialesBean.setTxtNoExt(domicilios.getNumeroExt().trim());
		else
			refComercialesBean.setTxtNoExt("");
		if (domicilios.getNumeroInt() != null)
			refComercialesBean.setTxtNoInt(domicilios.getNumeroInt().trim());
		else
			refComercialesBean.setTxtNoInt("");
		if (domicilios.getCatCiudades() != null)
			refComercialesBean.setCboCiudad(domicilios.getCatCiudades().getCveCiudad().toString().trim());
		else
			refComercialesBean.setCboCiudad("");
		if (domicilios.getCatEstados() != null)
			refComercialesBean.setCboEstado(domicilios.getCatEstados().getCveEstado().toString().trim());
		else
			refComercialesBean.setCboEstado("");
		if (domicilios.getColonia() != null)
			refComercialesBean.setCboColonia(domicilios.getColonia().trim());
		else
			refComercialesBean.setCboColonia("");
		
		
		//TELEFONO
		if (telefonos.getCatTipoTelefonos() != null)
			refComercialesBean.setCboTipoTel(telefonos.getCatTipoTelefonos().getCveTipoTelefono() + "");
		refComercialesBean.setTxtTelefono(telefonos.getTelefono());
		refComercialesBean.setTxtLada(telefonos.getLada());
		if (telefonos.getExtension() != null)
			refComercialesBean.setTxtExtension(telefonos.getExtension());
		else
			refComercialesBean.setTxtExtension("");
	}

	/**
	 * 
	 * @param refComercialesBean
	 */
	public void consultarPersona(RefComercialesBean refComercialesBean){
		RefComerciales refComercial = new RefComerciales();
		Telefonos telefono = new Telefonos();
		Domicilios domicilio = new Domicilios();
		
		Long idRefComercial = Parser.mkLong(refComercialesBean.getIdRefComercial());
		Long idProsOper = Parser.mkLong(refComercialesBean.getTxtIdProsOper());
		if (refComercial.getIdRefComercial() == null){
			refComercial = refComercialesDAO.findById(idRefComercial);
		}
		List<Prospecto> accesorio = prospectoExtDAO.verificaAccesorio(idProsOper, TipoAccesorio.TELEFONO.getIdLong(), idRefComercial, Rol.REFERENCIA_COMERCIAL.getIdLong(),null);
		if (accesorio != null && !accesorio.isEmpty()) {
			telefono = telefonosDAO.findById(((Prospecto) accesorio.get(0)).getId().getIdAccesorio());
		}
		accesorio = prospectoExtDAO.verificaAccesorio(idProsOper, TipoAccesorio.DOMICILIO.getIdLong(), idRefComercial, Rol.REFERENCIA_COMERCIAL.getIdLong(),null);
		if (accesorio != null && !accesorio.isEmpty()) {
			domicilio = domiciliosDAO.findById(((Prospecto) accesorio.get(0)).getId().getIdAccesorio());
		}
		
		cargaDatos(refComercialesBean, refComercial, telefono, domicilio);
	}
	
	/**
	 * 
	 * @param refComercialesBean
	 * @return
	 */
	public List<RefComerciales> ConsultaRefComerciales(RefComercialesBean refComercialesBean) {
		ArrayList<RefComerciales> valores = new ArrayList<RefComerciales>();
		try {
			// Verifica Accesorio beneficiario
			List<Prospecto> accesorio = prospectoExtDAO.verificaComercial(Parser.mkLong(refComercialesBean.getTxtIdProsOper()));
			for (Prospecto element : accesorio) {
				RefComerciales refComerciales = new RefComerciales();
				refComerciales = refComercialesDAO.findById(element.getId().getIdPersona());
				valores.add(refComerciales);
			}
		} catch (Exception e) {
			catalogaError(e);
		}
		return valores;
	}

	/**
	 * Verifica si la razon social dada existe, si es asi regresa true y guarda la referencia del objeto dado en el parametro dado "refComercial"
	 * 
	 * @param idProsOper
	 * @param razonSocial
	 * @param refComercial
	 * @return
	 */
	public boolean verificaExiste(Long idProsOper, String razonSocial, RefComerciales refComercial) throws Exception{
		boolean encuentra = false;
		List<Prospecto> accesorio = prospectoExtDAO.verificaComercial(idProsOper);
		for (Iterator<Prospecto> iter = accesorio.iterator(); iter.hasNext();) {
			Prospecto element = (Prospecto) iter.next();
			refComercial = refComercialesDAO.findById(element.getId().getIdPersona());
			if (refComercial.getRazonSocial() != null && refComercial.getRazonSocial().trim().equals(razonSocial.trim())) {
				encuentra = true;
				break;
			}
		}
		return encuentra;
	}
}
