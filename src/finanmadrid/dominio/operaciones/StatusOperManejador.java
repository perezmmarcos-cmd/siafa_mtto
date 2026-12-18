package finanmadrid.dominio.operaciones;

import java.util.List;

import org.fmm.dao.HibernateSessionFactory;
import org.fmm.parametros.IndiceParametros;
import org.fmm.parametros.ParametrosSistema;
import org.hibernate.Session;
import org.hibernate.Transaction;

import finanmadrid.beans.operaciones.OperaStsParams;
import finanmadrid.comun.dominio.DataHard;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.apertura.consultas.MenuAccionistasManejador;
import finanmadrid.dominio.bitacora.BitacoraManejador;
import finanmadrid.persistencia.ext.dao.VwClientesProspectoExtDAO;
import finanmadrid.persistencia.ext.dao.VwConsultaAvalesExtDAO;
import finanmadrid.persistencia.ext.dao.VwMenuAperAvalFisicaExtDAO;
import finanmadrid.persistencia.ext.dao.VwMenuAperAvalMoralExtDAO;
import finanmadrid.persistencia.ext.dao.VwMenuAperFisicaExtDAO;
import finanmadrid.persistencia.ext.dao.VwMenuAperMoralExtDAO;
import finanmadrid.persistencia.ext.dao.VwMenuAperOperaExtDAO;
import finanmadrid.persistencia.ext.dao.VwProsDeposDomExtDAO;
import finanmadrid.persistencia.pojo.CatStatusOperacion;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.pojo.VwConsultaAvales;
import finanmadrid.persistencia.pojo.VwConsultaAvalesId;
import finanmadrid.persistencia.pojo.VwMenuAperAvalFisica;
import finanmadrid.persistencia.pojo.VwMenuAperAvalFisicaId;
import finanmadrid.persistencia.pojo.VwMenuAperAvalMoral;
import finanmadrid.persistencia.pojo.VwMenuAperAvalMoralId;
import finanmadrid.persistencia.pojo.VwMenuAperFisica;
import finanmadrid.persistencia.pojo.VwMenuAperMoral;
import finanmadrid.persistencia.pojo.VwMenuAperMoralId;
import finanmadrid.persistencia.pojo.VwMenuAperOpera;
import finanmadrid.persistencia.pojo.VwProsDeposDom;

public class StatusOperManejador extends OperacionesManejador {
	
	private transient VwClientesProspectoExtDAO vcpDAO = new VwClientesProspectoExtDAO();
	private transient VwProsDeposDomExtDAO vpddDAO = new VwProsDeposDomExtDAO();
	private transient MenuAccionistasManejador menuAccionistasManejador = new MenuAccionistasManejador();
	private volatile static BitacoraManejador bitacoraManejador = null;

	public static BitacoraManejador getBitacoraManejador() {
		if (bitacoraManejador == null) {
			synchronized (BitacoraManejador.class) {
				if (bitacoraManejador == null)
					bitacoraManejador = new BitacoraManejador();
			}
		}
		return bitacoraManejador;
	}

	/**
	 * Verifica y Actualiza el Estatus de la solicitud
	 * 
	 * @param idProsOper
	 */
	public void verificaOperacion(Long idProsOper, Long usr) {
		if (idProsOper == null) {
			return;
		}
		VwClientesProspecto vcp = vcpDAO.findById(idProsOper);
		if (vcp == null || vcp.getTp() == null || vcp.getProspectoOperaciones() == null) {
			return;
		}
//		List<Long> stsAper = DataHard.getParamLIds("STS_APERTURA");
		String estatusesApertura = ParametrosSistema.obtenerValor(IndiceParametros.STS_APERTURA);
		
		String[] estatusAperturaArray = estatusesApertura.split(",");
				
		boolean valid = false;
		for (String estatus : estatusAperturaArray) {
//		for (Long stAper : stsAper) {
			if (Parser.mkLong(estatus).intValue() == vcp.getProspectoOperaciones().getCatStatusOperacion().getCveStatus().intValue()) {
				valid = true;
			}
		}
		if (!valid) {
			return;
		}
		VwProsDeposDom vpdd = vpddDAO.findById(idProsOper);
		boolean capturada = false;
		if (vpdd != null) {
			if (vcp.getTp() == 1) {
				if (verificaInfTitularFisica(idProsOper) && verificaDatosOperacion(idProsOper)) {
					capturada = true;
				}
			} else {
				if (verificaInfTitularMoral(idProsOper) && verificaDatosOperacion(idProsOper) && verificaInfAccionistas(idProsOper)) {
					capturada = true;
				}
			}
		}

		if (capturada) {
			Long nextSt = OperaStsParams.RECONSIDERADA;
			if (vcp.getProspectoOperaciones().getCatStatusOperacion().getCveStatus().equals(OperaStsParams.PARCIAL) || vcp.getProspectoOperaciones().getCatStatusOperacion().getCveStatus().equals(OperaStsParams.INGRESADA)
					|| vcp.getProspectoOperaciones().getCatStatusOperacion().getCveStatus().equals(OperaStsParams.ASIGNADA)) {
				nextSt = OperaStsParams.INGRESADA;
			}
			vcp.getProspectoOperaciones().setCatStatusOperacion(new CatStatusOperacion());
			vcp.getProspectoOperaciones().getCatStatusOperacion().setCveStatus(nextSt);
		} else {
			vcp.getProspectoOperaciones().setCatStatusOperacion(new CatStatusOperacion());
			vcp.getProspectoOperaciones().getCatStatusOperacion().setCveStatus(OperaStsParams.PARCIAL);
		}

		if (vcp.getProspectoOperaciones().getCatStatusOperacion().getCveStatus().equals(OperaStsParams.INGRESADA)) {
			mkOperConfia(vcp.getProspectoOperaciones(), usr);
		}

		Session session = HibernateSessionFactory.getSession();
		session.flush();
		session.clear();
		Transaction tx = session.beginTransaction();
		try {
			getBitacoraManejador().logEstatusSolicitud(usr, vcp.getProspectoOperaciones());
			tx.commit();
		} catch (Exception e) {
			tx.rollback();
		} finally {
			session.close();	
		}
		

	}

	/**
	 * Verifica y Actualiza el Estatus de la Operacion
	 * 
	 * @param idProsOper
	 */
	public void verificaOperacion(ProspectoOperaciones prospectoOperacion, TipoPersona tipoPersona, Object usr) {
		if (prospectoOperacion != null && prospectoOperacion.getIdProsOper() != null) {
			VwProsDeposDom vpdd = vpddDAO.findById(prospectoOperacion.getIdProsOper());
			if (vpdd != null) {
				if (TipoPersona.FISICA.equals(tipoPersona)) {
					actualizarEstatusProspectoOperacion(prospectoOperacion, verificaInfTitularFisica(prospectoOperacion.getIdProsOper()) && verificaDatosOperacion(prospectoOperacion.getIdProsOper()));
				} else if (TipoPersona.MORAL.equals(tipoPersona)) {
					actualizarEstatusProspectoOperacion(prospectoOperacion, verificaInfTitularMoral(prospectoOperacion.getIdProsOper()) && verificaDatosOperacion(prospectoOperacion.getIdProsOper()) && verificaInfAccionistas(prospectoOperacion.getIdProsOper()));
				}
			}

			if (prospectoOperacion.getCatStatusOperacion().getCveStatus().equals(OperaStsParams.INGRESADA)) {
				mkOperConfia(prospectoOperacion, usr);
			}

			actualizarProspectoOperacion(prospectoOperacion, usr);
		}
	}

	/**
	 * Asigna una estatus al prospecto operacion de acuerdo a la verificación de
	 * elementos
	 * 
	 * @param prospectoOperacion
	 * @param completa
	 */
	public void actualizarEstatusProspectoOperacion(ProspectoOperaciones prospectoOperacion, boolean completa) {
		if (completa) {
			Long nextSt = OperaStsParams.RECONSIDERADA;
			if (prospectoOperacion.getCatStatusOperacion().getCveStatus().equals(OperaStsParams.PARCIAL) || prospectoOperacion.getCatStatusOperacion().getCveStatus().equals(OperaStsParams.INGRESADA) || prospectoOperacion.getCatStatusOperacion().getCveStatus().equals(OperaStsParams.ASIGNADA)) {
				nextSt = OperaStsParams.INGRESADA;
			}
			prospectoOperacion.setCatStatusOperacion(new CatStatusOperacion(nextSt));
		} else {
			prospectoOperacion.setCatStatusOperacion(new CatStatusOperacion(OperaStsParams.PARCIAL));
		}
	}

	/**
	 * Salva un prospectoOperaciones de forma no deseable
	 * 
	 * @param prospectoOperacion
	 */
	private void actualizarProspectoOperacion(ProspectoOperaciones prospectoOperacion, Object usr) {
		Session session = HibernateSessionFactory.getSession();
		session.flush();
		session.clear();
		Transaction tx = session.beginTransaction();
		try {
			getBitacoraManejador().logEstatusSolicitud(usr, prospectoOperacion);
			tx.commit();
		} catch (Exception e) {
			e.printStackTrace();
			tx.rollback();
		} finally {
			session.close();	
		}
		
	}

	/**
	 * 
	 * @param idProsOper
	 * @return
	 */
	public boolean verificaInfTitularFisica(final Long idProsOper) {
		boolean valido = false;
		VwMenuAperFisicaExtDAO vwMenuAperFisicaDAO = new VwMenuAperFisicaExtDAO();
		VwMenuAperFisica accesorio = vwMenuAperFisicaDAO.findUniqueBy(idProsOper);
		if (accesorio != null) {
			valido = (accesorio.getId().getEmp() >= AperturaConstantes.MIN_EMPLEOS && accesorio.getId().getIfeco() >= AperturaConstantes.MIN_INF_ECONOMICA && AperturaConstantes.MAX_REF_PERSONALES.equals(accesorio.getId().getRper()));
		}
		return valido;
	}

	/**
	 * 
	 * @param idProsOper
	 * @return
	 */
	public boolean verificaInfTitularMoral(final Long idProsOper) {
		List<VwMenuAperMoral> accesorio = consultaVistaMoral(idProsOper);
		if (!accesorio.isEmpty()) {
			return (accesorio.get(0).getId().getImeco() >= AperturaConstantes.MIN_INF_ECONOMICA && accesorio.get(0).getId().getRcom().equals(AperturaConstantes.MAX_REF_COMERCIALES));
		}
		return false;
	}

	/**
	 * Verifica que el número mínimo de accionistas agregados se ha cumplido
	 * 
	 * @param idProsOper
	 * @param path
	 * @author amarroquin
	 */
	public boolean verificaInfAccionistas(Long idProsOper) {
		try {
			if(!menuAccionistasManejador.consultarAccionistas(idProsOper).isEmpty() || !menuAccionistasManejador.consultarAccionistasMorales(idProsOper).isEmpty()){
				return true;
			}
			//return !menuAccionistasManejador.consultarAccionistas(idProsOper).isEmpty();
		} catch (Exception e) {
			catalogaSiafaErrorParam(e, getClass().getName(), "verificaInfAccionistas");
		}
		return false;
	}

	/**
	 * 
	 * @param idProsOper
	 * @return
	 */
	public boolean verificaFiadorAvalista(Long idProsOper) {
		List<VwConsultaAvales> accesorio = consultaAvales(idProsOper);
		for (VwConsultaAvales aval : accesorio) {
			if (TipoPersona.FISICA.getId().toString().equals(aval.getId().getTipoPersona())) {
				List<VwMenuAperAvalFisica> avalFisica = consultaVistaAvalFisica(aval.getId().getIdProsOper(), aval.getId().getIdPersona());
				if (!avalFisica.isEmpty()) {
					return (avalFisica.get(0).getId().getEmp() >= AperturaConstantes.MIN_EMPLEOS && avalFisica.get(0).getId().getIfeco() >= AperturaConstantes.MIN_INF_ECONOMICA);
				}
			} else if (TipoPersona.MORAL.getId().toString().equals(aval.getId().getTipoPersona())) {
				List<VwMenuAperAvalMoral> avalMoral = consultaVistaAvalMoral(aval.getId().getIdProsOper(), aval.getId().getIdPersona());
				if (!avalMoral.isEmpty()) {
					return (avalMoral.get(0).getId().getIfecm() >= AperturaConstantes.MIN_INF_ECONOMICA);
				}
			}
		}
		return false;
	}

	/**
	 * 
	 * @param idProsOper
	 * @return
	 */
	public boolean verificaDatosOperacion(Long idProsOper) {
		List<VwMenuAperOpera> accesorio = consultaVistaOpera(idProsOper);
		if (!accesorio.isEmpty()) {
			return (accesorio.get(0).getId().getVehi() >= AperturaConstantes.MIN_VEHICULOS && accesorio.get(0).getId().getCoti() >= AperturaConstantes.MIN_CONTIZACIONES);
		}
		return false;
	}

	private List<VwMenuAperMoral> consultaVistaMoral(Long idProsOper) {
		VwMenuAperMoralExtDAO vwMenuAperMoralDAO = new VwMenuAperMoralExtDAO();
		VwMenuAperMoral vwMenuAperMoral = new VwMenuAperMoral();
		vwMenuAperMoral.setId(new VwMenuAperMoralId());
		vwMenuAperMoral.getId().setIdProsOper(idProsOper);
		return vwMenuAperMoralDAO.findBy(vwMenuAperMoral);
	}

	private List<VwMenuAperOpera> consultaVistaOpera(Long idProsOper) {
		VwMenuAperOperaExtDAO vwMenuAperOperaDAO = new VwMenuAperOperaExtDAO();
		return vwMenuAperOperaDAO.findById(idProsOper);
	}

	private List<VwConsultaAvales> consultaAvales(Long idProsOper) {
		VwConsultaAvalesExtDAO vwConsultaAvalesDAO = new VwConsultaAvalesExtDAO();
		VwConsultaAvales vwConsultaAvales = new VwConsultaAvales();
		vwConsultaAvales.setId(new VwConsultaAvalesId());
		vwConsultaAvales.getId().setIdProsOper(idProsOper);
		return vwConsultaAvalesDAO.findBy(vwConsultaAvales);

	}

	private List<VwMenuAperAvalMoral> consultaVistaAvalMoral(Long idProsOper, Long idPersona) {
		VwMenuAperAvalMoralExtDAO vwMenuAperAvalMoralDAO = new VwMenuAperAvalMoralExtDAO();
		VwMenuAperAvalMoral vwMenuAperAvalMoral = new VwMenuAperAvalMoral();
		vwMenuAperAvalMoral.setId(new VwMenuAperAvalMoralId());
		vwMenuAperAvalMoral.getId().setIdProsOper(idProsOper);
		vwMenuAperAvalMoral.getId().setIdPersona(idPersona);
		return vwMenuAperAvalMoralDAO.findBy(vwMenuAperAvalMoral);
	}

	private List<VwMenuAperAvalFisica> consultaVistaAvalFisica(Long idProsOper, Long idPersona) {
		VwMenuAperAvalFisicaExtDAO vwMenuAperAvalFisicaDAO = new VwMenuAperAvalFisicaExtDAO();
		VwMenuAperAvalFisica vwMenuAperAvalFisica = new VwMenuAperAvalFisica();
		vwMenuAperAvalFisica.setId(new VwMenuAperAvalFisicaId());
		vwMenuAperAvalFisica.getId().setIdProsOper(idProsOper);
		vwMenuAperAvalFisica.getId().setIdPersona(idPersona);
		return vwMenuAperAvalFisicaDAO.findBy(vwMenuAperAvalFisica);
	}

}
