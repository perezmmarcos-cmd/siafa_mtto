package finanmadrid.dominio.apertura;

import java.util.Date;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.beans.apertura.Nivelable;
import finanmadrid.comun.dominio.Manejador;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.EstatusOperacion;
import finanmadrid.forms.apertura.AperturaBaseForm;
import finanmadrid.persistencia.ext.dao.DatosPerNivelesExtDAO;
import finanmadrid.persistencia.ext.dao.FisicasExtDAO;
import finanmadrid.persistencia.ext.dao.MoralesExtDAO;
import finanmadrid.persistencia.ext.dao.ProspectoExtDAO;
import finanmadrid.persistencia.ext.dao.ProspectoOperacionesExtDAO;
import finanmadrid.persistencia.ext.dao.VwClientesProspectoExtDAO;
import finanmadrid.persistencia.pojo.CatStatusOperacion;
import finanmadrid.persistencia.pojo.Fisicas;
import finanmadrid.persistencia.pojo.FmatfTCatStatusFormatopago;
import finanmadrid.persistencia.pojo.Morales;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.VwClientesProspecto;

public class AperturaBaseManejador extends Manejador {
	protected static final Log logBase = LogFactory.getLog(AperturaBaseManejador.class);
	
	protected transient ProspectoExtDAO prospectoDAO = new ProspectoExtDAO();
	protected transient ProspectoOperacionesExtDAO prospectoOperacionesDao = new ProspectoOperacionesExtDAO();
	protected transient DatosPerNivelesExtDAO dpnDAO = new DatosPerNivelesExtDAO();
	protected transient MoralesExtDAO moralesDao = new MoralesExtDAO();
	protected transient FisicasExtDAO fisicasDao = new FisicasExtDAO();
	
/**
 * inicializa la forma base de apertura por el numero de solicitud
 * @param form
 */
	public void setContext(AperturaBaseForm form) {
		form.setProspectoOperacion(getProspectoOperacionesById(Parser.mkLong(form.getIdProsOper())));
		if (form.getProspectoOperacion().getIdProsOper() == null)
			return;
		VwClientesProspectoExtDAO cpdao = new VwClientesProspectoExtDAO();
		VwClientesProspecto cp = cpdao.findById(form.getProspectoOperacion().getIdProsOper());
		if (cp == null)
			return;
		form.setIdPersona(cp.getIdPersona() + "");
		form.setTipoPersona(cp.getTp() + "");
	}
	
	/**
	 * Actualiza la información del prospecto operacion
	 * 
	 * @param prospectoOperaciones
	 * @param nivelableBean
	 * @param rfc
	 * @param estatus
	 * @throws Exception
	 */
	protected void actualizarProspectoOperacion(ProspectoOperaciones prospectoOperaciones, Nivelable nivelableBean, String rfc, EstatusOperacion estatus) throws Exception {
		NivelesManejador handler = new NivelesManejador();
		prospectoOperaciones.setDatosPerNiveles(handler.getDatos(nivelableBean));
		prospectoOperaciones.setRfc(rfc);
		prospectoOperaciones.setCatStatusOperacion(new CatStatusOperacion());
		prospectoOperaciones.getCatStatusOperacion().setCveStatus(estatus.getClave());
		prospectoOperaciones.setFmatfTCatStatusFormatopago(new FmatfTCatStatusFormatopago(SiafaConstantes.ESTATUS_ANALISTACREDITO));
		if (prospectoOperaciones.getFechaEntrada() == null) {
			prospectoOperaciones.setFechaEntrada(new Date());
		}
	}

	/**
	 * Actualiza la información del prospecto operacion
	 * 
	 * @param prospectoOperaciones
	 * @param nivelableBean
	 * @param rfc
	 * @param estatus
	 * @throws Exception
	 */
//	protected void actualizarProspectoOperacion(ProspectoOperaciones prospectoOperaciones, String rfc, EstatusOperacion estatus) throws Exception {
//		prospectoOperaciones.setRfc(rfc);
//		prospectoOperaciones.setCatStatusOperacion(new CatStatusOperacion());
//		prospectoOperaciones.getCatStatusOperacion().setCveStatus(estatus.getClave());
//		prospectoOperaciones.setFmatfTCatStatusFormatopago(new FmatfTCatStatusFormatopago(SiafaConstantes.ESTATUS_ANALISTACREDITO));
//		if (prospectoOperaciones.getFechaEntrada() == null) {
//			prospectoOperaciones.setFechaEntrada(new Date());
//		}
//	}
	
	/**	
	 * Regresa una objecto ProspectoOperaciones mediante su id
	 * 
	 * @param idProsOper
	 * @return
	 */
	public ProspectoOperaciones getProspectoOperacionesById(Long idProsOper)
	{
		if(idProsOper == null)
			return null;
		ProspectoOperaciones prospectoOperaciones = prospectoOperacionesDao.findById(idProsOper);
		return prospectoOperaciones;
	}
	
	/**
	 * Regresa una objecto Morales mediante su id
	 * 
	 * @param idMoral
	 * @return
	 */
	public Morales getPersonaMoralById(Long idMoral){
		logBase.debug("[Iniciando] Consulta de Persona Moral...");
		Morales morales = new Morales();
		morales = moralesDao.findById(idMoral);
		logBase.debug("Consulta de Persona Moral [Terminado] ");
		return morales;
	}
	
	/**
	 * Regresa una objecto Fisicas mediante su id
	 * 
	 * @param idFisca
	 * @return
	 */
	public Fisicas getPersonaFisicaById(Long idFisca){
		Fisicas fisica = new Fisicas();
		fisica = fisicasDao.findById(idFisca);
		return fisica;
	}
	
	
	/**
	 * Regresa una objecto Fisicas mediante su rfc
	 * @param idFisca
	 * @return
	 */
//	public Fisicas getPersonaFisicaByRFC(String rfc){		
//		return fisicasDao.findUniqueByRfc(rfc);
//	}

//	public boolean isCodigoPostal(String cp){
//		List<Cp> listCp = (new CpDAO()).findByCp(cp);
//		return !listCp.isEmpty();
//	}
	
	/**
	 *  Regresa la fecha actual
	 *  
	 * @return
	 */
//	protected String getNowDate() {
//		return Parser.shDate(Calendar.getInstance().getTime());
//	}
	
	
//	public void flush() {
//		HibernateSessionFactory.getSession().flush();
//	}
	
}
