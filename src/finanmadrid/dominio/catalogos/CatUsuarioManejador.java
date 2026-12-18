package finanmadrid.dominio.catalogos;

import hildebrando.framework.security.CadenaB64;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.dao.HibernateSessionFactory;
import org.hibernate.Session;
import org.hibernate.Transaction;

import finanmadrid.beans.catalogos.CatUsuarioBean;
import finanmadrid.beans.catalogos.PerfilUserBean;
import finanmadrid.comun.dominio.CatalogosManejador;
import finanmadrid.comun.dominio.Manejador;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.procesos.cobros.Parametros;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.forms.catalogos.CatUsuarioForm;
import finanmadrid.persistencia.DAO.CatCompaniasDAO;
import finanmadrid.persistencia.DAO.CatPaisesDAO;
import finanmadrid.persistencia.DAO.FmatfTBitacoraLogeoDAO;
import finanmadrid.persistencia.ext.dao.CatNivel1ExtDAO;
import finanmadrid.persistencia.ext.dao.CatNivel2ExtDAO;
import finanmadrid.persistencia.ext.dao.CatNivel3ExtDAO;
import finanmadrid.persistencia.ext.dao.CatNivel4ExtDAO;
import finanmadrid.persistencia.ext.dao.CatNivel5ExtDAO;
import finanmadrid.persistencia.ext.dao.CatPerfilesExDAO;
import finanmadrid.persistencia.ext.dao.CatUsuariosExtDAO;
import finanmadrid.persistencia.ext.dao.DatosPerNivelesExtDAO;
import finanmadrid.persistencia.ext.dao.DomiciliosExtDAO;
import finanmadrid.persistencia.ext.dao.IDatosPerNivelesExtDAO;
import finanmadrid.persistencia.ext.dao.RelDatosPerNivDomiciliosExtDAO;
import finanmadrid.persistencia.ext.dao.RelDatosPerNivTelefonosExtDAO;
import finanmadrid.persistencia.ext.dao.RelUsuarioNivelExtDAO;
import finanmadrid.persistencia.ext.dao.RelUsuarioPerfilesExtDAO;
import finanmadrid.persistencia.pojo.CatCiudades;
import finanmadrid.persistencia.pojo.CatCompanias;
import finanmadrid.persistencia.pojo.CatCompaniasId;
import finanmadrid.persistencia.pojo.CatEstados;
import finanmadrid.persistencia.pojo.CatNivel1;
import finanmadrid.persistencia.pojo.CatNivel1Id;
import finanmadrid.persistencia.pojo.CatNivel2;
import finanmadrid.persistencia.pojo.CatNivel2Id;
import finanmadrid.persistencia.pojo.CatNivel3;
import finanmadrid.persistencia.pojo.CatNivel3Id;
import finanmadrid.persistencia.pojo.CatNivel4;
import finanmadrid.persistencia.pojo.CatNivel4Id;
import finanmadrid.persistencia.pojo.CatNivel5;
import finanmadrid.persistencia.pojo.CatNivel5Id;
import finanmadrid.persistencia.pojo.CatStatusUsuario;
import finanmadrid.persistencia.pojo.CatTiposCalle;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.DatosPerNiveles;
import finanmadrid.persistencia.pojo.FmatfTBitacoraEstatus;
import finanmadrid.persistencia.pojo.FmatfTBitacoraLogeo;
import finanmadrid.persistencia.pojo.FmatfTCatAccesoLogeo;
import finanmadrid.persistencia.pojo.FmatfTCatPrimeraVezLogeo;
import finanmadrid.persistencia.pojo.FmatfTCatSesionAbierta;
import finanmadrid.persistencia.pojo.FmatfTCatTipoSesion;
import finanmadrid.persistencia.pojo.RelDatosPerNivDomicilios;
import finanmadrid.persistencia.pojo.RelDatosPerNivDomiciliosId;
import finanmadrid.persistencia.pojo.RelDatosPerNivTelefonos;
import finanmadrid.persistencia.pojo.RelDatosPerNivTelefonosId;
import finanmadrid.persistencia.pojo.RelUsuarioNivel;
import finanmadrid.persistencia.pojo.RelUsuarioPerfiles;
import finanmadrid.persistencia.pojo.RelUsuarioPerfilesId;
import finanmadrid.persistencia.pojo.Telefonos;

public class CatUsuarioManejador extends Manejador {
	private final Log log = LogFactory.getLog(CatUsuarioManejador.class);
	
	private transient final CatalogosManejador catMan = new CatalogosManejador();
	private transient final IDatosPerNivelesExtDAO datPerNivelDAO = new IDatosPerNivelesExtDAO();
	private transient final DomiciliosExtDAO domiciliosExtDAO = new DomiciliosExtDAO();
	
	private transient final CatNivel1ExtDAO catNivel1ExtDAO = new CatNivel1ExtDAO();
	private transient final CatNivel2ExtDAO catNivel2ExtDAO = new CatNivel2ExtDAO();
	private transient final CatNivel3ExtDAO catNivel3ExtDAO = new CatNivel3ExtDAO();
	private transient final CatNivel4ExtDAO catNivel4ExtDAO = new CatNivel4ExtDAO();
	private transient final CatNivel5ExtDAO catNivel5ExtDAO = new CatNivel5ExtDAO();
	private transient final CatCompaniasDAO catCompaniasExtDAO = new CatCompaniasDAO();
	private transient final CatPaisesDAO catPaisesDAO = new CatPaisesDAO();
	private transient final CatUsuariosExtDAO catUsuariosExtDAO = new CatUsuariosExtDAO();
	private transient final CatPerfilesExDAO pdao = new CatPerfilesExDAO();
	private transient final RelUsuarioPerfilesExtDAO relUsuarioPerfilesExtDAO = new RelUsuarioPerfilesExtDAO();
	private transient final RelUsuarioNivelExtDAO relUsuNivelDAO = new RelUsuarioNivelExtDAO();
	private transient final RelDatosPerNivTelefonosExtDAO relTelExtDAO = new RelDatosPerNivTelefonosExtDAO();
	private transient final RelDatosPerNivDomiciliosExtDAO relDomExtDAO = new RelDatosPerNivDomiciliosExtDAO();
	private transient final FmatfTBitacoraLogeoDAO  fmatfTBitacoraLogeoDAO = new FmatfTBitacoraLogeoDAO();
	private final String CVE_PAIS = "1";
	private final String CVE_COMPANIA = "1";
	private final String PASSWORD = "XXXXXXXXXX";

	public void cargarDatos(Object obj) {
		cargaBean(obj);
		vaciaBean(obj);
	}


	public void guardarUsuario(Object obj,String usuarioForm) {
		CatUsuarioForm forma = (CatUsuarioForm) obj;
		if (!llenarDatos(obj)) {
			return;
		}
		if (!verificaDatos(obj)) {
			return;
		}
		Session session = HibernateSessionFactory.getSession();
		Transaction tx = session.beginTransaction();
		try {
			String nombreUsuario = "";
			
			
			if (forma.getBean() != null) {
				if (forma.getBean().getCatUsuarios() != null) {
					if (forma.getBean().getCatUsuarios().getUsuario() != null) {
						nombreUsuario = forma.getBean().getCatUsuarios().getUsuario();
					}
					if (forma.getBean().getCatUsuarios().getFmatfTCatSesionAbierta() != null) {
						forma.getBean().getCatUsuarios().setFmatfTCatSesionAbierta(new FmatfTCatSesionAbierta(forma.getComboTipoSesion()));
					}
					
				}
			}

			
			// 1.- obtiene usuario y cveStatusUsuario de la forma
			String usuario = usuarioForm;
			Long cveStatusUsuario = forma.getBean().getCatUsuarios().getCatStatusUsuario().getCveStatusUsuario();
			Long idUsuario = forma.getBean().getCatUsuarios().getIdUsuario();
			// 2.- obtener estatusUsuarioBD antes de actualizar catUsuarios
			Long estatusUsuarioBD = null;
			boolean primeraInsercionBitacora = false;
			if(forma.getIdUsuario()!= null){
				if(!"".equals(forma.getIdUsuario())){
					estatusUsuarioBD = catUsuariosExtDAO.obtenerIdStatus(Long.parseLong(forma.getIdUsuario())).longValue();
					primeraInsercionBitacora = true;
				}
			}
			
			// guarda Usuario y relPerfil
			log.info("USUARIO: Modificando Usuario: "+nombreUsuario);
			catUsuariosExtDAO.attachDirty(forma.getBean().getCatUsuarios());
			
			Long idUsuarioPrimeraVez = catUsuariosExtDAO.maxIdUsuario();
			// 3.- guardar en FmatfTBitacoraEstatus
			if(primeraInsercionBitacora){
				if(estatusUsuarioBD != null){
					if(cambioBitacoraEstatus(forma,estatusUsuarioBD)){
						FmatfTBitacoraEstatus fmatfTBitacoraEstatus = new FmatfTBitacoraEstatus();
						fmatfTBitacoraEstatus.setFechaUltimaModificacion(new Date());
						fmatfTBitacoraEstatus.setUsuarioUltimaModificacion(usuario);
						fmatfTBitacoraEstatus.setIdBitacoraEstatus(catUsuariosExtDAO.maxIdBitacoraBitacoraEstatus());
						fmatfTBitacoraEstatus.setCatUsuarios(new CatUsuarios(idUsuario));
						fmatfTBitacoraEstatus.setCatStatusUsuario(new CatStatusUsuario(cveStatusUsuario));
						catUsuariosExtDAO.attachDirtyBitacoraStatus(fmatfTBitacoraEstatus);
					}				
				}
			}
			
			if(primeraInsercionBitacora == false){
						FmatfTBitacoraEstatus fmatfTBitacoraEstatus = new FmatfTBitacoraEstatus();
						fmatfTBitacoraEstatus.setFechaUltimaModificacion(new Date());
						fmatfTBitacoraEstatus.setUsuarioUltimaModificacion(usuario);
						fmatfTBitacoraEstatus.setIdBitacoraEstatus(catUsuariosExtDAO.maxIdBitacoraBitacoraEstatus());
						fmatfTBitacoraEstatus.setCatUsuarios(new CatUsuarios(idUsuarioPrimeraVez-1));
						fmatfTBitacoraEstatus.setCatStatusUsuario(new CatStatusUsuario(cveStatusUsuario));
						catUsuariosExtDAO.attachDirtyBitacoraStatus(fmatfTBitacoraEstatus);
									
			}
			
			
			
			//guarda bitacora de bloqueos de usuarios
			BigDecimal dato = new BigDecimal(0);
			dato = catUsuariosExtDAO.buscarIdPersona(forma.getBeanBitacora().getCatUsuarios().getIdUsuario());
			
			if(dato == null){//si es usuario nuevo
				fmatfTBitacoraLogeoDAO.attachDirty(forma.getBeanBitacora());
			}else{
				if(forma.isCambioPassw())//si cambio el password
					fmatfTBitacoraLogeoDAO.attachDirty(forma.getBeanBitacora());
			}
			
			for (PerfilUserBean perfil : forma.getBean().getPerfiles()) {
				log.info("USUARIO: Modificando Perfil de Usuario: "+nombreUsuario);
				
				if (perfil.isPersiste()) {
					relUsuarioPerfilesExtDAO.attachDirty(perfil.getPerfil());
				} else {
					relUsuarioPerfilesExtDAO.delete(perfil.getPerfil());
				}
			}
			// guarda datos personales
			//mkNivel(forma.getBean()); ya no se guardan los catalogos de niveles
			datPerNivelDAO.attachDirty(forma.getBean().getDatPerNivel());

			// guarda relacion de usuario y datospersonales
			relUsuNivelDAO.attachDirty(forma.getBean().getRelUsuNivel());

			
			// guarda domicilio y relacion con datos personales
			domiciliosExtDAO.attachDirty(forma.getBean().getDomicilio());
			if (forma.getBean().getRelDatosPerNivDomNew() != null && forma.getBean().getRelDatosPerNivDomNew().getId() != null ) {
				relDomExtDAO.attachDirty(forma.getBean().getRelDatosPerNivDomNew());
			} else {
				relDomExtDAO.attachDirty(forma.getBean().getRelDatosPerNivDom());
			}
			
			// guarda telefonos y relacion con datos personales
			forma.setMsg(Parametros.MSJ_EXITO_GUARDAR);
			if (SiafaConstantes.NO_ACTIVO.equals(forma.getRadTipo()) && validaCambioEst(obj)) {
				forma.setMsg(verificaActEstruc(obj));
			}
			
			// guarda tarifas seleccionadas
//			eliminaTarifas(forma.getBean().getLstRelTarifas(),forma.getBean().getLstRelTarifasNew());
//			guardaTarifas(forma.getBean().getLstRelTarifasNew(),forma.getBean().getLstRelTarifas());
			
			
			tx.commit();
			//tx.rollback();
		} catch (Exception e) {
			e.printStackTrace();
			tx.rollback();
			forma.setMsg(Parametros.MSJ_ERROR_GUARDAR);
		} finally {
			session.close();
			cargarDatos(obj);
		}
	}
	
	/**
	 * determina si seteamos o no informacion en el bean
	 * @param forma
	 * @return
	 */
	private boolean cambioBitacoraEstatus(CatUsuarioForm forma,Long estatusUsuarioBD){
		boolean cambioBitacora = false;
		
		Long estatusUsuarioForm =  Long.parseLong(forma.getCboStatusUsuario());
		if(!estatusUsuarioBD.equals(estatusUsuarioForm)){
			if(forma.getBean() != null){
				if(forma.getBean().getCatUsuarios()!=null){
					if(forma.getBean().getCatUsuarios().getCatStatusUsuario()!=null){
						//forma.getBean().getCatUsuarios().setCatStatusUsuario(new CatStatusUsuario(estatusUsuarioForm));
						cambioBitacora = true;
						return cambioBitacora;
					}
				}
			}
		}
		return cambioBitacora;
	}
	
	
	
	
	public boolean llenarDatos(Object obj) {
		try {
			cargaBean(obj);
			llenaDatos(obj);
			return true;
		} catch (Exception e) {
			CatUsuarioForm forma = (CatUsuarioForm) obj;
			catalogaSiafaErrorParam(e, getClass().getName(), "llenarDatos");
			forma.setMsg(Parametros.MSJ_ERROR_GUARDAR);
			return false;
		}
	}

//	private void guardaTarifas(List<RelTarifaUsuario> lstRelTarifasNew,List<RelTarifaUsuario> lstRelTarifas) throws FinanMadridException{
//		if (lstRelTarifasNew == null || lstRelTarifasNew.size() == 0)
//			return;
//		try {
//			for (RelTarifaUsuario relTarNew : lstRelTarifasNew) {
//				boolean is = false;
//				for (RelTarifaUsuario relTarifaUsuario : lstRelTarifas) {
//					if (relTarifaUsuario.getId().getCatTarifas().getCveTarifa().equals(relTarNew.getId().getCatTarifas().getCveTarifa()) &&  relTarifaUsuario.getId().getCatUsuarios().getIdUsuario().equals(relTarNew.getId().getCatUsuarios().getIdUsuario())){
//						is = true;
//					}
//				} 
//				if (!is){
//					relTarifaUsuarioExtDAO.attachDirty(relTarNew);
//				}
//			}
//		} catch (Exception e) {
//			catalogaError(e);
//			throw new FinanMadridException("Error al guardar las tarifas");
//		} 
//	}

//	private void eliminaTarifas(List<RelTarifaUsuario> lstRelTarifas, List<RelTarifaUsuario> lstRelTarifasNew) throws FinanMadridException {
//		if (lstRelTarifas == null || lstRelTarifas.size() == 0)
//			return;
//		try {
//			for (RelTarifaUsuario relTar : lstRelTarifas) {
//				
//				boolean is = false;
//				for (RelTarifaUsuario relTarifaUsuarioNew : lstRelTarifasNew) {
//					if (relTarifaUsuarioNew.getId().getCatTarifas().getCveTarifa().equals(relTar.getId().getCatTarifas().getCveTarifa()) &&  relTarifaUsuarioNew.getId().getCatUsuarios().getIdUsuario().equals(relTar.getId().getCatUsuarios().getIdUsuario())){
//						is = true;
//						break;
//					}
//				} 
//				if (!is){
//					relTarifaUsuarioExtDAO.delete(relTar);
//				}
//			}
//		} catch (Exception e) {
//			e.printStackTrace();
//			throw new FinanMadridException("Error al eliminar las tarifas");
//		} 
//	}

	private void llenaDatos(Object obj) {
		CatUsuarioForm forma = (CatUsuarioForm) obj;
		CatCompanias catCompania = catCompaniasExtDAO.findById(new CatCompaniasId(Parser.mkLong(forma.getCboCompania()), catPaisesDAO.findById(Parser.mkLong(forma.getCboPais()))));
		CadenaB64 cadena = new CadenaB64();
		if(forma.getTxtPassword().equals(PASSWORD))//si se mantuvo la cadena fija no hubo cambio de password
			forma.setCambioPassw(false);
		else{
			if (!cadena.cifra(forma.getTxtPassword()).equals(forma.getBean().getCatUsuarios().getPassword())) {
				forma.setCambioPassw( true);
			}else{
				forma.setCambioPassw( false);
			}	
		}
		llenaUsuario(obj);
		if (forma.isCambioPassw()){//Si cambio el password se setea para que entre como si fuera la primera vez 
			forma.getBeanBitacora().setFmatfTCatPrimeraVezLogeo(new FmatfTCatPrimeraVezLogeo(SiafaConstantes.CERO_LONG));
		}
		llenaDatPer(obj, catCompania);
		if (!(Parser.isCad(forma.getIdDatosPerNivel()) && Parser.isCad(forma.getIdUsuario()))) {
			//llenaEstructura(obj, catCompania); //ya no se llena la estructura de oficina, asesor, etc.
			if (forma.getBean().getDatPerNivel().getIdDatosPerNivel() == null)
				forma.getBean().getDatPerNivel().setIdDatosPerNivel(datPerNivelDAO.maxId());
		} /*else {
			modificaEstructura(obj);
		}*/
		llenaRelUsrNivel(obj);
		llenaRelUsrPerfil(obj);
		llenaDomicilio(forma);
		llenaTelefonos(forma);
//		llenaTarifas(obj);
	}

	private void vaciaBean(Object obj) {
		if (((CatUsuarioForm) obj).getBean().getCatUsuarios() != null){
			vaciaUsuario(obj);
		}
		vaciaDatPer(obj);
		vaciaRelUsrPerfil(obj);
		vaciaDomicilio(obj);
		vaciaTelefonos(obj);
		//verificaDependencia(obj);
//		vaciaTarifas(obj);//ya no se cargan tarifas
	}

	/**
	 * extraer la informacion de la base de datos para los datos seleccionados
	 * en la forma
	 * 
	 * @param obj
	 */
	private void cargaBean(Object obj) {
		CatUsuarioForm forma = (CatUsuarioForm) obj;
		if (forma.getBean() == null)
			forma.setBean(new CatUsuarioBean());
		try {
			if (Parser.isCad(forma.getIdDatosPerNivel()) && Parser.isCad(forma.getIdUsuario())) {
				
				String ultimoUsuarioModificado = "";
				String idUsuarioCadena = forma.getIdUsuario();
				Long   idUsuarioL = Parser.mkLong(idUsuarioCadena);
				
				if(idUsuarioL != null){
					ultimoUsuarioModificado = catUsuariosExtDAO.obtenerUsuarioUltimaModific(idUsuarioL);
				}
				
				if(ultimoUsuarioModificado != null){
					if(!"".equals(ultimoUsuarioModificado)){
						forma.setUsuarioCambioStatus(ultimoUsuarioModificado);
					}
				}else{
					forma.setUsuarioCambioStatus("");
				}
				
				Date fechaCambioStatus = null;
				fechaCambioStatus = catUsuariosExtDAO.obtenerFechaBitacora((Parser.mkLong(forma.getIdUsuario())));
				
				String fechaCambioStatusCadena = "";
				if(fechaCambioStatus!= null){
					if(!"".equals(fechaCambioStatus)){
						fechaCambioStatusCadena = Parser.shDate(fechaCambioStatus);
					}
				}
				
				if(fechaCambioStatusCadena!= null){
					if(!"".equals(fechaCambioStatusCadena)){
						forma.setFechaCambioStatus(fechaCambioStatusCadena);
					}
				}else{
					forma.setFechaCambioStatus("");
				}
				
				forma.getBean().setCatUsuarios(catUsuariosExtDAO.findById(Parser.mkLong(forma.getIdUsuario())));
				
				forma.getBean().setDatPerNivel(datPerNivelDAO.findById(Parser.mkLong(forma.getIdDatosPerNivel())));
				List<RelUsuarioNivel> lstRelUsuNivel = relUsuNivelDAO.findBy(new RelUsuarioNivel(forma.getBean().getSrcDatos().getIdDatosPerNivel(), forma.getBean().getCatUsuarios(), forma.getBean().getSrcDatos()));
				if (lstRelUsuNivel != null && lstRelUsuNivel.size() > 0) {
					forma.getBean().setRelUsuNivel(lstRelUsuNivel.get(0));
				}
				forma.getBean().setPerfiles(new ArrayList<PerfilUserBean>());
				
				for (RelUsuarioPerfiles perfil : relUsuarioPerfilesExtDAO.findByUsr(new RelUsuarioPerfiles(new RelUsuarioPerfilesId(null, forma.getBean().getCatUsuarios())))) {
					PerfilUserBean bean = new PerfilUserBean();
					bean.setPerfil(perfil);
					bean.setPersiste(true);
					forma.getBean().getPerfiles().add(bean);
				}

				List<RelDatosPerNivDomicilios> lstRelDatosDom = relDomExtDAO.findBy(new RelDatosPerNivDomicilios(new RelDatosPerNivDomiciliosId(forma.getBean().getSrcDatos(), null)));
				if (lstRelDatosDom != null && lstRelDatosDom.size() > 0) {
					forma.getBean().setRelDatosPerNivDom(lstRelDatosDom.get(0));
					forma.getBean().setDomicilio(forma.getBean().getRelDatosPerNivDom().getId().getDomicilios());
				}
				
				forma.getBean().setLstRelTel(relTelExtDAO.findBy(new RelDatosPerNivTelefonos(new RelDatosPerNivTelefonosId(forma.getBean().getSrcDatos(), null))));
			}
			ConsultaBitacoraBloqueo(forma);
			
			RelDatosPerNivTelefonos relTel = new RelDatosPerNivTelefonos();
			relTel.setId(new RelDatosPerNivTelefonosId());
			relTel.getId().setTelefonos(new Telefonos());
			relTel.getId().setDatosPerNiveles(new DatosPerNiveles());
			if (forma.getBean().getLstRelTel() == null || forma.getBean().getLstRelTel().size() == 0) {
				forma.getBean().getLstRelTel().add(relTel);
				forma.getBean().getLstRelTel().add(relTel);
			} else if (forma.getBean().getLstRelTel().size() == 1) {
				forma.getBean().getLstRelTel().add(1, relTel);
			}
		} catch (Exception e) {
			catalogaSiafaErrorParam(e, getClass().getName(), "collecta datos db");
		}
	}

	private boolean verificaDatos(Object obj) {
		CatUsuarioForm forma = (CatUsuarioForm) obj;
		if (forma.getBean() == null)
			return false;
		if (!(Parser.isCad(forma.getIdDatosPerNivel()) && Parser.isCad(forma.getIdUsuario())) && verificaExisteUsuario(forma.getBean().getCatUsuarios().getUsuario())) {
			forma.setMsg(Parametros.MSJ_ERROR_USUARIO);
			return false;
		}
		if (!forma.getTxtPassword().equals(forma.getTxtConfirmacionPassword())) {
			forma.setMsg(Parametros.MSJ_ERROR_DIF_PASSWORD);
			return false;
		}
		return true;
	}

	private boolean verificaExisteUsuario(String usr) {
		CatUsuarios catUsr = new CatUsuarios();
		catUsr.setUsuario(usr);
		List<CatUsuarios> lstUsuario = catUsuariosExtDAO.find(catUsr);
		if (lstUsuario != null && lstUsuario.size() > 0)
			return true;
		return false;
	}

	private void llenaUsuario(Object obj) {
		CatUsuarioForm forma = (CatUsuarioForm) obj;
		if (forma.getBean() == null)
			return;
		CadenaB64 cifrado = new CadenaB64();
		forma.getBean().getCatUsuarios().setUsuario(forma.getTxtNombreUsuario().trim());
		if(!forma.getTxtPassword().equals(PASSWORD))
			forma.getBean().getCatUsuarios().setPassword(cifrado.cifra(forma.getTxtPassword()));
		
		forma.getBean().getCatUsuarios().setCatStatusUsuario(new CatStatusUsuario());
		forma.getBean().getCatUsuarios().getCatStatusUsuario().setCveStatusUsuario(Parser.mkLong(forma.getCboStatusUsuario()));
		forma.getBean().getCatUsuarios().setFechaAlta(new Date());
		forma.getBean().getCatUsuarios().setUsuarioAlta(forma.getUsr());
		forma.getBean().getCatUsuarios().setFmatfTCatSesionAbierta(new FmatfTCatSesionAbierta(forma.getComboTipoSesion()));
		if (forma.getBean().getCatUsuarios().getIdUsuario() == null){
			forma.getBean().getCatUsuarios().setIdUsuario(catUsuariosExtDAO.maxId());
			llenaBitacoraBloqueo(forma);
		}
	}

	private void ConsultaBitacoraBloqueo(Object obj) {
		CatUsuarioForm forma = (CatUsuarioForm) obj;
		try {
 				if (forma.getBean().getCatUsuarios().getIdUsuario()!= null){//si ya existe el usuario se consulta en bitacora logueo
						forma.setBeanBitacora(consultaBitacora(forma.getBean().getCatUsuarios()) );					
				}
		} catch (FinanMadridException e) {
			e.printStackTrace();
		}
	}
	private void llenaBitacoraBloqueo(Object obj) {
		CatUsuarioForm forma = (CatUsuarioForm) obj;
		forma.getBeanBitacora().setCatUsuarios(new CatUsuarios(forma.getBean().getCatUsuarios().getIdUsuario()));
		forma.getBeanBitacora().setControlConteo(SiafaConstantes.CERO_LONG);
		forma.getBeanBitacora().setFecha(new Date());
		forma.getBeanBitacora().setFmatfTCatAccesoLogeo(new FmatfTCatAccesoLogeo(SiafaConstantes.UNO_LONG));
		forma.getBeanBitacora().setFmatfTCatPrimeraVezLogeo(new FmatfTCatPrimeraVezLogeo(SiafaConstantes.CERO_LONG));
		forma.getBeanBitacora().setFechaUltimoAcceso(new Date());
		forma.getBeanBitacora().setFechaCambioPassword(new Date());
		forma.getBeanBitacora().getFmatfTCatAccesoLogeo().setIdAccesoLogeo(SiafaConstantes.UNO_LONG);
		forma.getBeanBitacora().setIdBitacoraLogeo(catUsuariosExtDAO.maxIdBitacoraLogeo());	
		forma.getBeanBitacora().setFmatfTCatTipoSesion(new FmatfTCatTipoSesion(SiafaConstantes.UNO_LONG));
		forma.getBeanBitacora().setControlSesiones(SiafaConstantes.CERO_LONG);
		
	}
	private void vaciaUsuario(Object obj) {
		CatUsuarioForm forma = (CatUsuarioForm) obj;
		if (forma.getBean() == null)
			return;
		CadenaB64 cifrado = new CadenaB64();
		forma.setTxtNombreUsuario(forma.getBean().getCatUsuarios().getUsuario());
//		forma.setTxtPassword(cifrado.descifra(forma.getBean().getCatUsuarios().getPassword()));
		forma.setTxtPassword(PASSWORD);
		forma.setTxtConfirmacionPassword(PASSWORD);
		forma.setCboStatusUsuario(forma.getBean().getCatUsuarios().getCatStatusUsuario().getCveStatusUsuario().toString());
		forma.setComboTipoSesion(forma.getBean().getCatUsuarios().getFmatfTCatSesionAbierta().getIdSesionAbierta());
		
//		forma.setFechaCambioStatus(forma.getFechaCambioStatus());
//		forma.setUsuarioCambioStatus(forma.getUsuarioCambioStatus());
		
		
		
	}

//	private void llenaEstructura(Object obj, CatCompanias catCompania) {
//		CatUsuarioForm forma = (CatUsuarioForm) obj;
//		if (forma.getBean() == null)
//			return;
//		/* Se elimina la creacion de registro en catNivel1 por default
//			para no crear una oficina  por cada usuario creado mpm*/
//			
//		if (Parser.isCad(forma.getCboNivel1())) {
//			if (!Parser.isCad(forma.getCboNivel2())) {
//				forma.getBean().getCatNivel2().setDescripcion(forma.getTxtNombreUsuario());
//				forma.getBean().getCatNivel2().setVisible(forma.getRadVisible());
//				forma.getBean().getCatNivel2().setId(new CatNivel2Id());
//				forma.getBean().getCatNivel2().getId().setIdNivel2(catNivel2ExtDAO.maxIdNivel2());
//				forma.getBean().getCatNivel2().getId().setCatNivel1(catNivel1ExtDAO.findById(new CatNivel1Id(new Long(forma.getCboNivel1()), catCompania)));
//				forma.getBean().getCatNivel2().setCveNivel2(Parser.lpad(String.valueOf(forma.getBean().getCatNivel2().getId().getIdNivel2()), '0', 3));
//				forma.getBean().getDatPerNivel().setIdNivel1(Parser.mkLong(forma.getCboNivel1()));
//				forma.getBean().getDatPerNivel().setIdNivel2(forma.getBean().getCatNivel2().getId().getIdNivel2());
//			} else if (!Parser.isCad(forma.getCboNivel3())) {
//				forma.getBean().getCatNivel3().setDescripcion(forma.getTxtNombreUsuario());
//				forma.getBean().getCatNivel3().setVisible(forma.getRadVisible());
//				forma.getBean().getCatNivel3().setId(new CatNivel3Id());
//				forma.getBean().getCatNivel3().getId().setIdNivel3(catNivel3ExtDAO.maxIdNivel3());
//				forma.getBean().getCatNivel3().getId().setCatNivel2(catNivel2ExtDAO.findById(new CatNivel2Id(new Long(forma.getCboNivel2()), catNivel1ExtDAO.findById(new CatNivel1Id(new Long(forma.getCboNivel1()), catCompania)))));
//				forma.getBean().getCatNivel3().setCveNivel3(Parser.lpad(String.valueOf(forma.getBean().getCatNivel3().getId().getIdNivel3()), '0', 4));
//				forma.getBean().getDatPerNivel().setIdNivel1(Parser.mkLong(forma.getCboNivel1()));
//				forma.getBean().getDatPerNivel().setIdNivel2(Parser.mkLong(forma.getCboNivel2()));
//				forma.getBean().getDatPerNivel().setIdNivel3(forma.getBean().getCatNivel3().getId().getIdNivel3());
//			} else if (!Parser.isCad(forma.getCboNivel4())) {
//				forma.getBean().getCatNivel4().setDescripcion(forma.getTxtNombreUsuario());
//				forma.getBean().getCatNivel4().setVisible(forma.getRadVisible());
//				forma.getBean().getCatNivel4().setId(new CatNivel4Id());
//				forma.getBean().getCatNivel4().getId().setIdNivel4(catNivel4ExtDAO.maxIdNivel4());
//				forma.getBean().getCatNivel4().getId().setCatNivel3(
//						catNivel3ExtDAO.findById(new CatNivel3Id(new Long(forma.getCboNivel3()), catNivel2ExtDAO.findById(new CatNivel2Id(new Long(forma.getCboNivel2()), catNivel1ExtDAO.findById(new CatNivel1Id(new Long(forma.getCboNivel1()), catCompania)))))));
//				forma.getBean().getCatNivel4().setCveNivel4(Parser.lpad(String.valueOf(forma.getBean().getCatNivel4().getId().getIdNivel4()), '0', 5));
//				forma.getBean().getDatPerNivel().setIdNivel1(Parser.mkLong(forma.getCboNivel1()));
//				forma.getBean().getDatPerNivel().setIdNivel2(Parser.mkLong(forma.getCboNivel2()));
//				forma.getBean().getDatPerNivel().setIdNivel3(Parser.mkLong(forma.getCboNivel3()));
//				forma.getBean().getDatPerNivel().setIdNivel4(forma.getBean().getCatNivel4().getId().getIdNivel4());
//			} else if (!Parser.isCad(forma.getCboNivel5())) {
//				forma.getBean().getCatNivel5().setDescripcion(forma.getTxtNombreUsuario());
//				forma.getBean().getCatNivel5().setVisible(forma.getRadVisible());
//				forma.getBean().getCatNivel5().setId(new CatNivel5Id());
//				forma.getBean().getCatNivel5().getId().setIdNivel5(catNivel5ExtDAO.maxIdNivel5());
//				forma.getBean().getCatNivel5().getId().setCatNivel4(
//						catNivel4ExtDAO.findById(new CatNivel4Id(new Long(forma.getCboNivel4()), catNivel3ExtDAO.findById(new CatNivel3Id(new Long(forma.getCboNivel3()), catNivel2ExtDAO.findById(new CatNivel2Id(new Long(forma.getCboNivel2()), catNivel1ExtDAO.findById(new CatNivel1Id(new Long(forma
//								.getCboNivel1()), catCompania)))))))));
//				forma.getBean().getCatNivel5().setCveNivel5(Parser.lpad(String.valueOf(forma.getBean().getCatNivel5().getId().getIdNivel5()), '0', 6));
//				forma.getBean().getDatPerNivel().setIdNivel1(Parser.mkLong(forma.getCboNivel1()));
//				forma.getBean().getDatPerNivel().setIdNivel2(Parser.mkLong(forma.getCboNivel2()));
//				forma.getBean().getDatPerNivel().setIdNivel3(Parser.mkLong(forma.getCboNivel3()));
//				forma.getBean().getDatPerNivel().setIdNivel4(Parser.mkLong(forma.getCboNivel4()));
//				forma.getBean().getDatPerNivel().setIdNivel5(forma.getBean().getCatNivel5().getId().getIdNivel5());
//			}	
//		}
//	}

	private void llenaDatPer(Object obj, CatCompanias catCompania) {
		CatUsuarioForm forma = (CatUsuarioForm) obj;
		forma.getBean().getDatPerNivel().setCabecera(forma.getRadCabecera());
		forma.getBean().getDatPerNivel().setCanal(forma.getCboCanal());
		forma.getBean().getDatPerNivel().setIdCompania(catCompania.getId().getIdCompania());
		forma.getBean().getDatPerNivel().setIdPais(catCompania.getId().getCatPaises().getIdPais());
		forma.getBean().getDatPerNivel().setEmail(forma.getTxtEmail());
		if (Parser.isCad(forma.getCboGrupo()))
			forma.getBean().getDatPerNivel().setIdGrupo(new Long(forma.getCboGrupo()));
		forma.getBean().getDatPerNivel().setNombre(forma.getTxtNombre());
		forma.getBean().getDatPerNivel().setPaterno(forma.getTxtPaterno());
		forma.getBean().getDatPerNivel().setMaterno(forma.getTxtMaterno());
		forma.getBean().getDatPerNivel().setRfc(forma.getTxtRfc());
	}

//	private void modificaEstructura(Object obj) {
//		CatUsuarioForm forma = (CatUsuarioForm) obj;
//		if (forma.getBean().getDatPerNivel().getIdNivel5() != null) {
//			forma.getBean().getCatNivel5().setVisible(forma.getRadVisible());
//		} else if (forma.getBean().getDatPerNivel().getIdNivel4() != null) {
//			forma.getBean().getCatNivel4().setVisible(forma.getRadVisible());
//		} else if (forma.getBean().getDatPerNivel().getIdNivel3() != null) {
//			forma.getBean().getCatNivel3().setVisible(forma.getRadVisible());
//		} else if (forma.getBean().getDatPerNivel().getIdNivel2() != null) {
//			forma.getBean().getCatNivel2().setVisible(forma.getRadVisible());
//		} else if (forma.getBean().getDatPerNivel().getIdNivel1() != null) {
//			forma.getBean().getCatNivel1().setVisible(forma.getRadVisible());
//		}
//	}

	private void vaciaDatPer(Object obj) {
		CatUsuarioForm forma = (CatUsuarioForm) obj;
		if (forma.getBean().getDatPerNivel() != null) {
			forma.setRadCabecera(forma.getBean().getDatPerNivel().getCabecera());
			if (forma.getBean().getDatPerNivel().getCanal() != null)
				forma.setCboCanal(forma.getBean().getDatPerNivel().getCanal().trim());
			forma.setTxtEmail(forma.getBean().getDatPerNivel().getEmail());
			if (forma.getBean().getDatPerNivel().getIdGrupo() != null)
				forma.setCboGrupo(forma.getBean().getDatPerNivel().getIdGrupo().toString());
			forma.setTxtNombre(forma.getBean().getDatPerNivel().getNombre() != null ? forma.getBean().getDatPerNivel().getNombre().trim() : "");
			forma.setTxtPaterno(forma.getBean().getDatPerNivel().getPaterno() != null ? forma.getBean().getDatPerNivel().getPaterno().trim() : "");
			forma.setTxtMaterno(forma.getBean().getDatPerNivel().getMaterno() != null ? forma.getBean().getDatPerNivel().getMaterno().trim() : "");
			forma.setTxtRfc(forma.getBean().getDatPerNivel().getRfc() != null ? forma.getBean().getDatPerNivel().getRfc().trim() : "");


		}
		//ya no se cargan los datos de estructura comercial
		/*
		forma.setRadVisible("S");
		if (forma.getBean().getCatNivel1() != null && forma.getBean().getCatNivel1().getId() != null) {
			forma.setCboNivel1(forma.getBean().getCatNivel1().getId().getIdNivel1().toString());
			forma.setRadVisible(forma.getBean().getCatNivel1().getVisible());
		}
		if (forma.getBean().getCatNivel2() != null && forma.getBean().getCatNivel2().getId() != null) {
			forma.setCboNivel2(forma.getBean().getCatNivel2().getId().getIdNivel2().toString());
			forma.setRadVisible(forma.getBean().getCatNivel2().getVisible());
		}
		if (forma.getBean().getCatNivel3() != null && forma.getBean().getCatNivel3().getId() != null) {
			forma.setCboNivel3(forma.getBean().getCatNivel3().getId().getIdNivel3().toString());
			forma.setRadVisible(forma.getBean().getCatNivel3().getVisible());
		}
		if (forma.getBean().getCatNivel4() != null && forma.getBean().getCatNivel4().getId() != null) {
			forma.setCboNivel4(forma.getBean().getCatNivel4().getId().getIdNivel4().toString());
			forma.setRadVisible(forma.getBean().getCatNivel4().getVisible());
		}
		if (forma.getBean().getCatNivel5() != null && forma.getBean().getCatNivel5().getId() != null) {
			forma.setCboNivel5(forma.getBean().getCatNivel5().getId().getIdNivel5().toString());
			forma.setRadVisible(forma.getBean().getCatNivel5().getVisible());
		}
*/
	}

	private void llenaRelUsrNivel(Object obj) {
		((CatUsuarioForm) obj).getBean().getRelUsuNivel().setCatUsuarios(((CatUsuarioForm) obj).getBean().getCatUsuarios());
		((CatUsuarioForm) obj).getBean().getRelUsuNivel().setDatosPerNiveles(((CatUsuarioForm) obj).getBean().getSrcDatos());
		((CatUsuarioForm) obj).getBean().getRelUsuNivel().setIdDatosPerNivel(((CatUsuarioForm) obj).getBean().getDatPerNivel().getIdDatosPerNivel());
	}

	/**
	 * busca un perfil en los perfiles persistentes
	 * 
	 * @param perfiles
	 * @param idPerfil
	 * @param set
	 *            (define si seguira persistente)
	 * @return
	 */
	private boolean isPerfil(List<PerfilUserBean> perfiles, Long idPerfil, boolean set) {
		for (PerfilUserBean perfil : perfiles) {
			if (perfil.getPerfil().getId().getCatPerfiles().getCvePerfil().intValue() == idPerfil.intValue()) {
				if (set) {
					perfil.setPersiste(true);
				}
				return true;
			}
		}
		return false;
	}

	private void llenaRelUsrPerfil(Object obj) {
		CatUsuarioForm forma = (CatUsuarioForm) obj;
		Long idPerfil = Parser.mkLong(forma.getCboPerfil());
		if (idPerfil == null)
			return;
		if (forma.getBean().getPerfiles().size() > 0) {
			if (isPerfil(forma.getBean().getPerfiles(), idPerfil, true)) {
				return;
			}
			for (PerfilUserBean perfil : forma.getBean().getPerfiles()) {
				perfil.setPersiste(false);
			}
		}
		PerfilUserBean perfil = new PerfilUserBean();
		perfil.setPerfil(new RelUsuarioPerfiles());
		perfil.getPerfil().setId(new RelUsuarioPerfilesId());
		perfil.getPerfil().getId().setCatUsuarios(forma.getBean().getCatUsuarios());
		perfil.getPerfil().getId().setCatPerfiles(pdao.findById(idPerfil));
		perfil.setPersiste(true);
		forma.getBean().getPerfiles().add(perfil);
	}

	private void vaciaRelUsrPerfil(Object obj) {
		CatUsuarioForm forma = (CatUsuarioForm) obj;
		Long id = null;
		for (PerfilUserBean perfil : forma.getBean().getPerfiles()) {
			if (id == null || perfil.getPerfil().getId().getCatPerfiles().getCvePerfil().intValue() < id.intValue()) {
				forma.setCboPerfil(perfil.getPerfil().getId().getCatPerfiles().getCvePerfil() + "");
				id = perfil.getPerfil().getId().getCatPerfiles().getCvePerfil();
			}
		}
	}

	private void llenaTelefonos(CatUsuarioForm forma) {
		int i = 1;
		for (RelDatosPerNivTelefonos relTelefonos : forma.getBean().getLstRelTel()) {
			if (i == 1 && relTelefonos.getId().getTelefonos().getCatTipoTelefonos() != null) {
				
				relTelefonos.getId().getTelefonos().getCatTipoTelefonos().setCveTipoTelefono(Parser.mkLong(forma.getCboTipoTel1()));
				relTelefonos.getId().getTelefonos().setLada(forma.getTxtLada1());
				relTelefonos.getId().getTelefonos().setTelefono(forma.getTxtTel1());
				
			} else if (i == 2 && relTelefonos.getId().getTelefonos().getCatTipoTelefonos() != null) {
				
				relTelefonos.getId().getTelefonos().getCatTipoTelefonos().setCveTipoTelefono(Parser.mkLong(forma.getCboTipoTel2()));
				relTelefonos.getId().getTelefonos().setLada(forma.getTxtLada2());
				relTelefonos.getId().getTelefonos().setTelefono(forma.getTxtTel2());
			}
			i++;
		}	
	}
	private void llenaDomicilio(CatUsuarioForm forma) {
		
		forma.getBean().getDomicilio().setCalle(forma.getTxtCalle());
		forma.getBean().getDomicilio().setCp(forma.getTxtCp());
		forma.getBean().getDomicilio().setNumeroExt(forma.getTxtNoExt());
		forma.getBean().getDomicilio().setNumeroInt(forma.getTxtNoInt());
		forma.getBean().getDomicilio().setCatCiudades(new CatCiudades(new Long(forma.getCboCiudad())));
		forma.getBean().getDomicilio().setCatEstados(new CatEstados(new Long(forma.getCboEstado())));
		forma.getBean().getDomicilio().setColonia(forma.getCboColonia());
		forma.getBean().getDomicilio().setCatTiposCalle(new CatTiposCalle());
		
		if (Parser.isCad(forma.getCboCalle())) {
			forma.getBean().getDomicilio().getCatTiposCalle().setCveTipoCalle(new Long(forma.getCboCalle()));
		}
		
		if (forma.getBean().getDomicilio().getIdDomicilio() == null) {
			forma.getBean().getDomicilio().setIdDomicilio(domiciliosExtDAO.maxId());
			
			forma.getBean().getRelDatosPerNivDomNew().setId(new RelDatosPerNivDomiciliosId());
			forma.getBean().getRelDatosPerNivDomNew().getId().setDomicilios(forma.getBean().getDomicilio());
			forma.getBean().getRelDatosPerNivDomNew().getId().setDatosPerNiveles(new DatosPerNiveles(forma.getBean().getDatPerNivel().getIdDatosPerNivel()));

		}
	}
	

	private void vaciaDomicilio(Object obj) {
		CatUsuarioForm forma = (CatUsuarioForm) obj;
		if (forma.getBean().getDomicilio() == null)
			return;
		forma.setTxtCalle(forma.getBean().getDomicilio().getCalle());
		forma.setTxtCp(forma.getBean().getDomicilio().getCp());
		forma.setTxtNoExt(forma.getBean().getDomicilio().getNumeroExt());
		forma.setTxtNoInt(forma.getBean().getDomicilio().getNumeroInt());
		if (forma.getBean().getDomicilio().getCatCiudades() != null && forma.getBean().getDomicilio().getCatCiudades().getCveCiudad() != null)
			forma.setCboCiudad(forma.getBean().getDomicilio().getCatCiudades().getCveCiudad() + "");
		if (forma.getBean().getDomicilio().getCatEstados() != null && forma.getBean().getDomicilio().getCatEstados().getCveEstado() != null)
			forma.setCboEstado(forma.getBean().getDomicilio().getCatEstados().getCveEstado() + "");
		forma.setCboColonia(forma.getBean().getDomicilio().getColonia());
		if (forma.getBean().getDomicilio().getCatTiposCalle() != null)
			forma.setCboCalle(forma.getBean().getDomicilio().getCatTiposCalle().getCveTipoCalle() + "");
	}

	private void vaciaTelefonos(Object obj) {
		CatUsuarioForm forma = (CatUsuarioForm) obj;
		int i = 1;
		for (RelDatosPerNivTelefonos relTelefonos : forma.getBean().getLstRelTel()) {
			if (i == 1 && relTelefonos.getId().getTelefonos().getCatTipoTelefonos() != null) {
				forma.setCboTipoTel1(relTelefonos.getId().getTelefonos().getCatTipoTelefonos().getCveTipoTelefono().toString());
				forma.setTxtLada1(relTelefonos.getId().getTelefonos().getLada());
				forma.setTxtTel1(relTelefonos.getId().getTelefonos().getTelefono());
			} else if (i == 2 && relTelefonos.getId().getTelefonos().getCatTipoTelefonos() != null) {
				forma.setCboTipoTel2(relTelefonos.getId().getTelefonos().getCatTipoTelefonos().getCveTipoTelefono().toString());
				forma.setTxtLada2(relTelefonos.getId().getTelefonos().getLada());
				forma.setTxtTel2(relTelefonos.getId().getTelefonos().getTelefono());
			}
			i++;
		}	
	}

//	private void llenaTarifas(Object obj) {
//		CatUsuarioForm forma = (CatUsuarioForm) obj;
//		if (!Parser.isCad(forma.getHidLstTarifas()))
//			return;
//		String[] tarifas = forma.getHidLstTarifas().split("\\|");
//		RelTarifaUsuario relTarifa;
//		List<RelTarifaUsuario> lstDatos = new ArrayList<RelTarifaUsuario>();
//		for (String string : tarifas) {
//			relTarifa = new RelTarifaUsuario();
//			relTarifa.setId(new RelTarifaUsuarioId());
//			relTarifa.getId().setCatUsuarios(forma.getBean().getCatUsuarios());
//			relTarifa.getId().setCatTarifas(new CatTarifas());
//			relTarifa.getId().getCatTarifas().setCveTarifa(Parser.mkLong(string));
//			lstDatos.add(relTarifa);
//		}
//		forma.getBean().setLstRelTarifasNew(lstDatos);
//	}

//	private void vaciaTarifas(Object obj) {
//		CatUsuarioForm forma = (CatUsuarioForm) obj;
//		List<NombreValor> lstDatosTarifas = new ArrayList<NombreValor>();
//		for (RelTarifaUsuario relTar : forma.getBean().getLstRelTarifas()) {
//			lstDatosTarifas.add(new NombreValor(relTar.getId().getCatTarifas().getNombre(), relTar.getId().getCatTarifas().getCveTarifa().toString()));
//		}
//		forma.setLstTarifa2(lstDatosTarifas);
//	}

//	private void verificaDependencia(Object obj) {
//		CatUsuarioForm forma = (CatUsuarioForm) obj;
//		RNivelesBean remote = new RNivelesBean();
//		if (forma.getBean().getDatPerNivel().getIdNivel5() != null && forma.getBean().getDatPerNivel().getIdNivel4() != null) {
//			forma.setLstDependencia(remote.getNv5(forma.getBean().getDatPerNivel().getIdNivel4().intValue()));
//			forma.setCboDependencia(forma.getBean().getDatPerNivel().getIdNivel5().toString());
//		} else if (forma.getBean().getDatPerNivel().getIdNivel4() != null && forma.getBean().getDatPerNivel().getIdNivel3() != null) {
//			forma.setLstDependencia(remote.getNv4(forma.getBean().getDatPerNivel().getIdNivel3().intValue()));
//			forma.setCboDependencia(forma.getBean().getDatPerNivel().getIdNivel4().toString());
//		} else if (forma.getBean().getDatPerNivel().getIdNivel3() != null && forma.getBean().getDatPerNivel().getIdNivel2() != null) {
//			forma.setLstDependencia(remote.getNv3(forma.getBean().getDatPerNivel().getIdNivel2().intValue()));
//			forma.setCboDependencia(forma.getBean().getDatPerNivel().getIdNivel3().toString());
//		} else if (forma.getBean().getDatPerNivel().getIdNivel2() != null && forma.getBean().getDatPerNivel().getIdNivel1() != null) {
//			forma.setLstDependencia(remote.getNv2(forma.getBean().getDatPerNivel().getIdNivel1().intValue()));
//			forma.setCboDependencia(forma.getBean().getDatPerNivel().getIdNivel2().toString());
//		} else if (forma.getBean().getDatPerNivel().getIdNivel1() != null) {
//			forma.setLstDependencia(catMan.mkNvl1(forma.getBean().getSrcDatos()));
//			forma.setCboDependencia(forma.getBean().getDatPerNivel().getIdNivel1().toString());
//		}
//	}

	private String verificaActEstruc(Object obj) {
		CatUsuarioForm forma = (CatUsuarioForm) obj;
		List<RelUsuarioNivel> lstUsuarioMove = null;
		List<RelUsuarioNivel> lstUsuarioDep = null;
		DatosPerNiveles dpn = null;
		if (Parser.isCad(forma.getCboNivel5())) {
			dpn = obtenDatosPerNivel5(Parser.mkLong(forma.getCboNivel5()));
			if (dpn != null)
				lstUsuarioMove = relUsuNivelDAO.findBy(new RelUsuarioNivel(null, dpn));
			dpn = obtenDatosPerNivel5(Parser.mkLong(forma.getCboDependencia()));
			if (dpn != null)
				lstUsuarioDep = relUsuNivelDAO.findBy(new RelUsuarioNivel(null, dpn));
		} else if (Parser.isCad(forma.getCboNivel4())) {
			dpn = obtenDatosPerNivel4(Parser.mkLong(forma.getCboNivel4()));
			if (dpn != null)
				lstUsuarioMove = relUsuNivelDAO.findBy(new RelUsuarioNivel(null, dpn));
			dpn = obtenDatosPerNivel5(Parser.mkLong(forma.getCboDependencia()));
			if (dpn != null)
				lstUsuarioDep = relUsuNivelDAO.findBy(new RelUsuarioNivel(null, dpn));
		} else if (Parser.isCad(forma.getCboNivel3())) {
			dpn = obtenDatosPerNivel3(Parser.mkLong(forma.getCboNivel3()));
			if (dpn != null)
				lstUsuarioMove = relUsuNivelDAO.findBy(new RelUsuarioNivel(null, dpn));
			dpn = obtenDatosPerNivel4(Parser.mkLong(forma.getCboDependencia()));
			if (dpn != null)
				lstUsuarioDep = relUsuNivelDAO.findBy(new RelUsuarioNivel(null, dpn));
		} else if (Parser.isCad(forma.getCboNivel2())) {
			dpn = obtenDatosPerNivel2(Parser.mkLong(forma.getCboNivel2()));
			if (dpn != null)
				lstUsuarioMove = relUsuNivelDAO.findBy(new RelUsuarioNivel(null, dpn));
			dpn = obtenDatosPerNivel3(Parser.mkLong(forma.getCboDependencia()));
			if (dpn != null)
				lstUsuarioDep = relUsuNivelDAO.findBy(new RelUsuarioNivel(null, dpn));
		} else if (Parser.isCad(forma.getCboNivel1())) {
			dpn = obtenDatosPerNivel1(Parser.mkLong(forma.getCboNivel1()));
			if (dpn != null)
				lstUsuarioMove = relUsuNivelDAO.findBy(new RelUsuarioNivel(null, dpn));
			dpn = obtenDatosPerNivel2(Parser.mkLong(forma.getCboDependencia()));
			if (dpn != null)
				lstUsuarioDep = relUsuNivelDAO.findBy(new RelUsuarioNivel(null, dpn));
		}

		if (lstUsuarioDep != null && lstUsuarioMove != null) {
			return ejecutaFunction(lstUsuarioMove, lstUsuarioDep, forma);
		}
		return "Error al Verificar Estructura";
	}

	private String ejecutaFunction(List<RelUsuarioNivel> lstUsuarioMove, List<RelUsuarioNivel> lstUsuarioDep, Object obj) {
		CatUsuarioForm forma = (CatUsuarioForm) obj;
		return (new DatosPerNivelesExtDAO()).ejecutaStrore(
				forma.getBean().getCatUsuarios().getUsuario(), 
				(lstUsuarioDep.get(0)).getCatUsuarios().getUsuario(), 
				forma.getBean().getDatPerNivel().getIdNivel1() != null ? forma.getBean().getDatPerNivel().getIdNivel1() : 0L, 
				forma.getBean().getDatPerNivel().getIdNivel2() != null ? forma.getBean().getDatPerNivel().getIdNivel2() : 0L, 
				forma.getBean().getDatPerNivel().getIdNivel3() != null ? forma.getBean().getDatPerNivel().getIdNivel3() : 0L, 
				forma.getBean().getDatPerNivel().getIdNivel4() != null ? forma.getBean().getDatPerNivel().getIdNivel4() : 0L, 
				forma.getBean().getDatPerNivel().getIdNivel5() != null ? forma.getBean().getDatPerNivel().getIdNivel5() : 0L, 
				(lstUsuarioMove.get(0)).getDatosPerNiveles().getCatNivel1() != null ? (lstUsuarioMove.get(0)).getDatosPerNiveles().getCatNivel1().getId().getIdNivel1() : 0L, 
				(lstUsuarioMove.get(0)).getDatosPerNiveles().getCatNivel2() != null ? (lstUsuarioMove.get(0)).getDatosPerNiveles().getCatNivel2().getId().getIdNivel2() : 0L, 
				(lstUsuarioMove.get(0)).getDatosPerNiveles().getCatNivel3() != null ? (lstUsuarioMove.get(0)).getDatosPerNiveles().getCatNivel3().getId().getIdNivel3() : 0L, 
				(lstUsuarioMove.get(0)).getDatosPerNiveles().getCatNivel4() != null ? (lstUsuarioMove.get(0)).getDatosPerNiveles().getCatNivel4().getId().getIdNivel4() : 0L,
				(lstUsuarioMove.get(0)).getDatosPerNiveles().getCatNivel5() != null ? (lstUsuarioMove.get(0)).getDatosPerNiveles().getCatNivel5().getId().getIdNivel5() : 0L, 
				forma.getUsr());
	}

	private DatosPerNiveles obtenDatosPerNivel1(Long id) {
		List<CatNivel1> lstniv1 = catNivel1ExtDAO.findBy(new CatNivel1(new CatNivel1Id(id, null), null), "S");
		for (CatNivel1 n1 : lstniv1) {
			return (new DatosPerNivelesExtDAO()).findByNv(llenaPerNivel(n1, null, null, null, null));
		}
		return null;
	}

	private DatosPerNiveles obtenDatosPerNivel2(Long id) {
		List<CatNivel2> lstniv2 = catNivel2ExtDAO.findBy(new CatNivel2(new CatNivel2Id(id, null), null), "S");
		for (CatNivel2 n2 : lstniv2) {
			return (new DatosPerNivelesExtDAO()).findByNv(llenaPerNivel(n2.getId().getCatNivel1(), n2, null, null, null));
		}
		return null;
	}

	private DatosPerNiveles obtenDatosPerNivel3(Long id) {
		List<CatNivel3> lstniv3 = catNivel3ExtDAO.findBy(new CatNivel3(new CatNivel3Id(id, null), null), "S");
		for (CatNivel3 n3 : lstniv3) {
			return (new DatosPerNivelesExtDAO()).findByNv(llenaPerNivel(n3.getId().getCatNivel2().getId().getCatNivel1(), n3.getId().getCatNivel2(), n3, null, null));
		}
		return null;
	}

	private DatosPerNiveles obtenDatosPerNivel4(Long id) {
		List<CatNivel4> lstniv4 = catNivel4ExtDAO.findBy(new CatNivel4(new CatNivel4Id(id, null), null), "S");
		for (CatNivel4 n4 : lstniv4) {
			return (new DatosPerNivelesExtDAO()).findByNv(llenaPerNivel(n4.getId().getCatNivel3().getId().getCatNivel2().getId().getCatNivel1(), n4.getId().getCatNivel3().getId().getCatNivel2(), n4.getId().getCatNivel3(), n4, null));
		}
		return null;
	}

	private DatosPerNiveles obtenDatosPerNivel5(Long id) {
		List<CatNivel5> lstniv5 = catNivel5ExtDAO.findBy(new CatNivel5(new CatNivel5Id(id, null), null), "S");
		for (CatNivel5 n5 : lstniv5) {
			return (new DatosPerNivelesExtDAO()).findByNv(
					llenaPerNivel(n5.getId().getCatNivel4().getId().getCatNivel3().getId().getCatNivel2().getId().getCatNivel1(), 
								  n5.getId().getCatNivel4().getId().getCatNivel3().getId().getCatNivel2(), 
								  n5.getId().getCatNivel4().getId().getCatNivel3(), 
								  n5.getId().getCatNivel4(), n5));
		}
		return null;
	}

	private boolean validaCambioEst(Object obj) {
		CatUsuarioForm forma = (CatUsuarioForm) obj;
		String id1 = "", id2 = "", id3 = "", id4 = "", id5 = "";
		if (forma.getBean().getDatPerNivel() == null)
			return false;

		if (!Parser.isCad(forma.getCboDependencia()))
			return false;

		if (forma.getBean().getDatPerNivel().getIdNivel1() != null)
			id1 = convString(forma.getBean().getDatPerNivel().getIdNivel1());
		if (forma.getBean().getDatPerNivel().getIdNivel2() != null)
			id2 = convString(forma.getBean().getDatPerNivel().getIdNivel2());
		if (forma.getBean().getDatPerNivel().getIdNivel3() != null)
			id3 = convString(forma.getBean().getDatPerNivel().getIdNivel3());
		if (forma.getBean().getDatPerNivel().getIdNivel4() != null)
			id4 = convString(forma.getBean().getDatPerNivel().getIdNivel4());
		if (forma.getBean().getDatPerNivel().getIdNivel5() != null)
			id5 = convString(forma.getBean().getDatPerNivel().getIdNivel5());

		if (convString(forma.getCboNivel1()).equals(id1) && convString(forma.getCboNivel2()).equals(id2) && convString(forma.getCboNivel3()).equals(id3) && convString(forma.getCboNivel4()).equals(id4) && convString(forma.getCboNivel5()).equals(id5))
			return false;
		else
			return true;
	}

	private String convString(Object obj) {
		if (obj == null)
			return "";
		else
			return obj.toString();
	}

	private DatosPerNiveles llenaPerNivel(CatNivel1 catNivel1, CatNivel2 catNivel2, CatNivel3 catNivel3, CatNivel4 catNivel4, CatNivel5 catNivel5) {
		DatosPerNiveles datosPerNiveles = new DatosPerNiveles();
		datosPerNiveles.setCatNivel1(catNivel1);
		datosPerNiveles.setCatNivel2(catNivel2);
		datosPerNiveles.setCatNivel3(catNivel3);
		datosPerNiveles.setCatNivel4(catNivel4);
		datosPerNiveles.setCatNivel5(catNivel5);
		return datosPerNiveles;
	}

	public void cargaCombos(CatUsuarioForm forma) {
		forma.setLstStatusUsuario(catMan.lstStatusUsuario());
		forma.setLstCanales(catMan.lstCanales());
		forma.setLstPerfil(catMan.lstPerfiles());
		forma.setLstGrupo(catMan.lstGrupo());
		forma.setTipoSesionList(catMan.tipoSesionList());
		
		forma.setCboCompania(CVE_COMPANIA);
		forma.setCboPais(CVE_PAIS);
		
		forma.setLstCalle(catMan.lstTiposCalles());
		forma.setLstTipoTel1(catMan.lstTiposTel());
		forma.setLstTipoTel2(catMan.lstTiposTel());
	}

	public FmatfTBitacoraLogeo consultaBitacora(CatUsuarios user) throws FinanMadridException {
		log.debug("Obteniendo datos bitacora bloqueo logeo...");
		try{
			FmatfTBitacoraLogeo bitacoraLogeo =(FmatfTBitacoraLogeo)fmatfTBitacoraLogeoDAO.findbyUser(user);
			return bitacoraLogeo ;
		} catch(Exception e){
			throw new FinanMadridException("Error al obtener bitacora bloqueo logeo");
		}
	}

}
