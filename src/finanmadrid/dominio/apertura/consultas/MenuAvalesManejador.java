package finanmadrid.dominio.apertura.consultas;

import java.io.Serializable;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.fmm.dao.HibernateSessionFactory;
import org.hibernate.Session;
import org.hibernate.Transaction;

import finanmadrid.constantes.AperturaConstantes;
import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.AperturaConstantes.TipoAccesorio;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.apertura.AperturaBaseManejador;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.apertura.consultas.MenuAvalesForm;
import finanmadrid.persistencia.ext.dao.ProspectoExtDAO;
import finanmadrid.persistencia.ext.dao.VwConsultaAvalesExtDAO;
import finanmadrid.persistencia.ext.dao.VwMenuAperAvalFisicaExtDAO;
import finanmadrid.persistencia.ext.dao.VwMenuAperAvalMoralExtDAO;
import finanmadrid.persistencia.pojo.Fisicas;
import finanmadrid.persistencia.pojo.Morales;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.VwConsultaAvales;
import finanmadrid.persistencia.pojo.VwConsultaAvalesId;
import finanmadrid.persistencia.pojo.VwMenuAperAvalFisica;
import finanmadrid.persistencia.pojo.VwMenuAperAvalFisicaId;
import finanmadrid.persistencia.pojo.VwMenuAperAvalMoral;
import finanmadrid.persistencia.pojo.VwMenuAperAvalMoralId;

/**
 * Clase encargada de proporcionar una base para las clases manejadoras
 * 
 * @author Ruben Gutierrez Hernandez
 * @version 1.0.0, 18/07/2007
 */
@SuppressWarnings("unchecked")
public class MenuAvalesManejador extends AperturaBaseManejador {

	private transient VwConsultaAvalesExtDAO vwConsultaAvalesDAO = new VwConsultaAvalesExtDAO();
	private transient VwMenuAperAvalFisicaExtDAO vwMenuAperAvalFisicaDAO = new VwMenuAperAvalFisicaExtDAO();
	private transient VwMenuAperAvalMoralExtDAO vwMenuAperAvalMoralDAO = new VwMenuAperAvalMoralExtDAO();
	
	private static final Integer MAX_AVALES_ACTIVOS = 3;
	private static final Integer MIN_EMPLEOS = 1;
	private static final Integer MIN_INF_ECONOMICA = 1;

	/**
	 *  Cambia el estatus de Activo, S o N, al estatus opuesto. Para un persona física
	 * 
	 * @param prospectoOperacion
	 * @param aval
	 * @throws ValidationException
	 * @throws SQLException
	 */
	public void modificarEstatusAvalFisico(ProspectoOperaciones prospectoOperacion, Fisicas aval) throws ValidationException,SQLException{
		List prospectoAvalList = prospectoDAO.findBy(ProspectoExtDAO.construirProspecto(prospectoOperacion, aval.getIdPersona(), TipoPersona.FISICA.getId(), null, TipoAccesorio.PROSPECTO_FISICO.getIdLong(), Rol.AVAL.getIdLong(), null));
		if (!prospectoAvalList.isEmpty()) {
			Prospecto prospecto = (Prospecto) prospectoAvalList.get(0);
			Prospecto prospectoDepositario = null;
			
			if (AperturaConstantes.ACTIVO.equals(prospecto.getStatusActivo())) {
				prospecto.setStatusActivo(AperturaConstantes.NO_ACTIVO);
				// Se obtiene el prospecto Depositario con Status Activo
				List prospectoDepositarioList = prospectoDAO.findBy(ProspectoExtDAO.construirProspecto(prospectoOperacion, aval.getIdPersona(), TipoPersona.FISICA.getId(), null, TipoAccesorio.DEPOSITARIO.getIdLong(), Rol.AVAL.getIdLong(), AperturaConstantes.ACTIVO));
				if (!prospectoDepositarioList.isEmpty()) {
					prospectoDepositario = (Prospecto) prospectoDepositarioList.get(0);
					// Si el IdAccesorio del Prospecto Depositario es igual al del IdPersona del Prospecto
					if (prospectoDepositario.getId().getIdAccesorio().equals(prospecto.getId().getIdPersona())) {
						// Al Prospecto Depositario se le pone Status Activo "N"
						prospectoDepositario.setStatusActivo(AperturaConstantes.NO_ACTIVO);
					}
				}
			} else {
				// Verifica que el num de Avales activos, asociados a la Operacion, sea menor a 3				
				if (prospectoDAO.obtenNumAval(prospectoOperacion.getIdProsOper(), Rol.AVAL.getIdLong()) < MAX_AVALES_ACTIVOS) {
					// Consulta al Aval Fisica y verifica que tenga toda la informacion capturada
					List acc = consultaVistaAvalFisica(prospectoOperacion.getIdProsOper(), aval.getIdPersona());
					if (!acc.isEmpty()) {
						VwMenuAperAvalFisica vwMenuAperAvalFisica = (VwMenuAperAvalFisica) acc.get(0);
						// Verifica que tenga informacion Laboral e Info Economica
						if (vwMenuAperAvalFisica != null && vwMenuAperAvalFisica.getId().getEmp() >= MIN_EMPLEOS && vwMenuAperAvalFisica.getId().getIfeco() >= MIN_INF_ECONOMICA) {
							prospecto.setStatusActivo(AperturaConstantes.ACTIVO);
						} else {
							throw new ValidationException("validacion.menuAvales.faltan_datos");									
						}
					}
				} else {
					throw new ValidationException("validacion.max", "avales activos", MAX_AVALES_ACTIVOS.toString());
				}
			}
			
			
			// Obtenemos la sesion
			Session session = HibernateSessionFactory.getSession();
			// Se inicializa la transaccion
			Transaction tx = session.beginTransaction();
			try {
				if (prospectoDepositario != null){
					prospectoDAO.attachDirty(prospectoDepositario);
				}
				prospectoDAO.attachDirty(prospecto);
				tx.commit();
			} catch (Exception e) {
				tx.rollback();
				catalogaError(e);
			} finally {
				session.close();
			}
		}
	
	}
	
	/**
	 * Cambia el estatus de Activo, S o N, al estatus opuesto. Para un persona moral
	 * 
	 * @param prospectoOperacion
	 * @param aval
	 * @throws ValidationException
	 * @throws SQLException
	 */
	public void modificarEstatusAvalMoral(ProspectoOperaciones prospectoOperacion, Morales aval) throws ValidationException,SQLException{
		List prospectoAvalList = prospectoDAO.findBy(ProspectoExtDAO.construirProspecto(prospectoOperacion, aval.getIdPersona(), null, null, TipoAccesorio.PROSPECTOS_MORALES.getIdLong(), Rol.AVAL.getIdLong(), null));
		if (!prospectoAvalList.isEmpty()) {
			Prospecto prospecto = (Prospecto) prospectoAvalList.get(0);
			if (AperturaConstantes.ACTIVO.equals(prospecto.getStatusActivo())) {
				prospecto.setStatusActivo(AperturaConstantes.NO_ACTIVO);
			} else {
				// Verifica que el num de Avales activos, asociados a la Operacion, sea menor a 3
				if (prospectoDAO.obtenNumAval(prospectoOperacion.getIdProsOper(), Rol.AVAL.getIdLong()) < MAX_AVALES_ACTIVOS) {
					prospectoAvalList = prospectoDAO.findBy(ProspectoExtDAO.construirProspecto(prospectoOperacion, null, TipoPersona.MORAL.getId(), null, TipoAccesorio.PROSPECTOS_MORALES.getIdLong(), Rol.AVAL.getIdLong(), AperturaConstantes.ACTIVO));
					if (prospectoAvalList.isEmpty()) {
						// Consulta al Aval Moral y verifica que tenga toda la informacion capturada
						List acc = consultaVistaAvalMoral(prospectoOperacion.getIdProsOper(), aval.getIdPersona());
						if (!acc.isEmpty()) {
							VwMenuAperAvalMoral vwMenuAperAvalMoral = (VwMenuAperAvalMoral) acc.get(0);
							// Verifica que tenga Info Economica
							if (vwMenuAperAvalMoral != null && vwMenuAperAvalMoral.getId().getIfecm() != null) {
								prospecto.setStatusActivo(AperturaConstantes.ACTIVO);
							} else {
								throw new ValidationException("validacion.menuAvales.faltan_datos");										
							}
						}
					} else {
						throw new ValidationException("validacion.menuAvales.min_avales_moral");								
					}
				} else {
					throw new ValidationException("validacion.max", "avales activos", MAX_AVALES_ACTIVOS.toString());
				}
			}
			
			
			// Obtenemos la sesion
			Session session = HibernateSessionFactory.getSession();
			// Se inicializa la transaccion
			Transaction tx = session.beginTransaction();
			try {
				prospectoDAO.attachDirty(prospecto);
				tx.commit();
			} catch (Exception e) {
				tx.rollback();
				catalogaError(e);
			} finally {
				session.close();
			}
		}
	}
	

	/**
	 * 
	 * 
	 * @param idProsOper
	 * @param idPersona
	 * @return
	 */
	public List consultaVistaAvalFisica(Long idProsOper, Long idPersona) {
		if (idProsOper == null)
			return new ArrayList();
		VwMenuAperAvalFisica vwMenuAperAvalFisica = new VwMenuAperAvalFisica();
		vwMenuAperAvalFisica.setId(new VwMenuAperAvalFisicaId());
		vwMenuAperAvalFisica.getId().setIdProsOper(idProsOper);
		vwMenuAperAvalFisica.getId().setIdPersona(idPersona);
		return vwMenuAperAvalFisicaDAO.findBy(vwMenuAperAvalFisica);
	}

	/**
	 * 
	 * @param idProsOper
	 * @param idPersona
	 * @return
	 */
	public List consultaVistaAvalMoral(Long idProsOper, Long idPersona) {
		if (idProsOper == null)
			return new ArrayList();
		VwMenuAperAvalMoral vwMenuAperAvalMoral = new VwMenuAperAvalMoral();
		vwMenuAperAvalMoral.setId(new VwMenuAperAvalMoralId());
		vwMenuAperAvalMoral.getId().setIdProsOper(idProsOper);
		vwMenuAperAvalMoral.getId().setIdPersona(idPersona);
		return vwMenuAperAvalMoralDAO.findBy(vwMenuAperAvalMoral);
	}

	/**
	 * Copia la informacion del aval a la forma
	 * 
	 * @param menuAvalesForm
	 * @param aval
	 */
	public void actualizarForma(MenuAvalesForm menuAvalesForm, Serializable aval) {
		if (aval instanceof Fisicas) {
			Fisicas fisica = (Fisicas) aval;
			cargaDatosFisicas(menuAvalesForm, fisica);
		} else if (aval instanceof Morales) {
			Morales moral = (Morales) aval;
			cargaDatosMorales(menuAvalesForm, moral);
		}
	}

	/**
	 * Consulta los Avales de la operacion
	 * 
	 * @param idProsOper
	 * @return
	 */
	public List ConsultaAvales(Long idProsOper) {
		List result = null;
		VwConsultaAvales vwConsultaAvales = new VwConsultaAvales();
		vwConsultaAvales.setId(new VwConsultaAvalesId());
		vwConsultaAvales.getId().setIdProsOper(idProsOper);
		result = vwConsultaAvalesDAO.findBy(vwConsultaAvales);
		return result;
	}

	/**
	 * Copia la informacion de una persona fisica a la forma
	 * 
	 * @param menuAvalesBean
	 * @param fisicas
	 */
	private void cargaDatosFisicas(MenuAvalesForm menuAvalesBean, Fisicas fisicas) {
		menuAvalesBean.setTxtNombre(fisicas.getNombre());
		menuAvalesBean.setTxtPaterno(fisicas.getPaterno());
		menuAvalesBean.setTxtMaterno(fisicas.getMaterno());
		menuAvalesBean.setTxtRFC(fisicas.getRfc());
		menuAvalesBean.setCboTipoPersona(TipoPersona.FISICA.getId().toString());
		menuAvalesBean.setIdPersonaAval(fisicas.getIdPersona().toString());
	}

	/**
	 * Copia la informacion de una persona moral a la forma
	 * 
	 * @param menuAvalesForm
	 * @param morales
	 */
	private void cargaDatosMorales(MenuAvalesForm menuAvalesForm, Morales morales) {
		menuAvalesForm.setTxtNombre(morales.getRazonSocial());
		menuAvalesForm.setTxtPaterno("");
		menuAvalesForm.setTxtMaterno("");
		menuAvalesForm.setTxtRFC(morales.getRfc());
		menuAvalesForm.setCboTipoPersona(TipoPersona.MORAL.getId().toString());
		menuAvalesForm.setIdPersonaAval(morales.getIdPersona().toString());
	}

}
