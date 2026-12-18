package finanmadrid.dominio.regulatorios.eprc.comercial;

import java.util.Date;

import org.apache.commons.beanutils.BeanUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.beans.procesos.reportes.CargaEPRCComercialBean;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.regulatorios.eprc.comercial.m2014.CalculoEPRCComercialService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTCatClasifEntidades;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTCoberturaGarantia;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEprcCibcoComercial;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEprcCibcoComercialPi;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEprcCibcoComercialSp;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEprcComercial;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEprcComercialId;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEprcComercialPi;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEprcComercialSp;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEprcComercialSpId;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEprcIpanCiCom;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEprcIpanCiComPi;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEprcIpanCiComSp;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEprcIpanFnCom;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEprcIpanFnComPi;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEprcIpanFnComSp;
import finanmadrid.persistencia.pojo.reportes.eprc.SqlEPRCBaseComercial;

/**
 * 
 * 
 * @author AMARROQUIN
 *
 */
public class EPRCComercialManejador extends SiafaManejador implements EPRCComercialService  {
	private static Log log = LogFactory.getLog(EPRCComercialManejador.class);
	
	private CalculoEPRCComercialService calculoEPRCComercialManejador;

	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.eprc.comercial.EPRCService#eliminarEPRCm2014(finanmadrid.constantes.SiafaConstantes.TipoCartera, java.lang.Long)
	 */
	@Override
	public void eliminarEPRCm2014(final Long idPeriodo) throws FinanMadridException {
		log.debug("Eliminando EPRC Comercial IPANEMA CI BANCO periodo "+idPeriodo+"...");
		try {
			eliminar(FmatfTEprcComercialSp.class, "catPeriodosContables.idPeriodo = ? ",idPeriodo);
			eliminar(FmatfTEprcComercial.class, "catPeriodosContables.idPeriodo = ? ",idPeriodo);
			eliminar(FmatfTEprcComercialPi.class, "exists ( select fmatfTEprcComercialPi from FmatfTEprcComercial where catPeriodosContables.idPeriodo = ? ) ",idPeriodo);
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al eliminar EPRC comercial periodo "+idPeriodo);
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.eprc.comercial.EPRCService#eliminarEPRCm2014(finanmadrid.constantes.SiafaConstantes.TipoCartera, java.lang.Long)
	 */
	@Override
	public void eliminarEPRCmCi2014(final Long idPeriodo) throws FinanMadridException {
		log.debug("Eliminando EPRC Comercial IPANEMA FINANMADRID periodo "+idPeriodo+"...");
		try {
			eliminar(FmatfTEprcCibcoComercialSp.class, "catPeriodosContables.idPeriodo = ? ",idPeriodo);
			eliminar(FmatfTEprcCibcoComercial.class, "catPeriodosContables.idPeriodo = ? ",idPeriodo);
			eliminar(FmatfTEprcCibcoComercialPi.class, "exists ( select fmatfTEprcCibcoComercialPi from FmatfTEprcCibcoComercial where catPeriodosContables.idPeriodo = ? ) ",idPeriodo);
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al eliminar EPRC comercial periodo "+idPeriodo);
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.eprc.comercial.EPRCService#eliminarEPRCm2014(finanmadrid.constantes.SiafaConstantes.TipoCartera, java.lang.Long)
	 */
	@Override
	public void eliminarEPRCmIpanFn2014(final Long idPeriodo) throws FinanMadridException {
		log.debug("Eliminando EPRC Comercial Standard Oil periodo "+idPeriodo+"...");
		try {
			eliminar(FmatfTEprcIpanFnComSp.class, "catPeriodosContables.idPeriodo = ? ",idPeriodo);
			eliminar(FmatfTEprcIpanFnCom.class, "catPeriodosContables.idPeriodo = ? ",idPeriodo);
			eliminar(FmatfTEprcIpanFnComPi.class, "exists ( select fmatfTEprcComercialPi from FmatfTEprcIpanFnCom where catPeriodosContables.idPeriodo = ? ) ",idPeriodo);
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al eliminar EPRC comercial periodo "+idPeriodo);
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.eprc.comercial.EPRCService#eliminarEPRCm2014(finanmadrid.constantes.SiafaConstantes.TipoCartera, java.lang.Long)
	 */
	@Override
	public void eliminarEPRCmIpanCi2014(final Long idPeriodo) throws FinanMadridException {
		log.debug("Eliminando EPRC Comercial IPANEMA Auto periodo "+idPeriodo+"...");
		try {
			eliminar(FmatfTEprcIpanCiComSp.class, "catPeriodosContables.idPeriodo = ? ",idPeriodo);
			eliminar(FmatfTEprcIpanCiCom.class, "catPeriodosContables.idPeriodo = ? ",idPeriodo);
			eliminar(FmatfTEprcIpanCiComPi.class, "exists ( select fmatfTEprcComercialPi from FmatfTEprcIpanCiCom where catPeriodosContables.idPeriodo = ? ) ",idPeriodo);
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al eliminar EPRC comercial periodo "+idPeriodo);
		}
	}	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.eprc.EPRCService#guardarRegistroEPRCcOmercial(java.lang.Long, finanmadrid.beans.procesos.reportes.CargaEPRCComercialBean)
	 */
	@Override
	public void guardarEPRCm2014(Long idPeriodo, CargaEPRCComercialBean eprcComercialBean) throws FinanMadridException {
		log.debug("Guardando registro EPRC Comercial...");
		try {
			FmatfTEprcComercialPi eprcComecialPI = new FmatfTEprcComercialPi();
			BeanUtils.copyProperties(eprcComecialPI, eprcComercialBean);
			guardar(eprcComecialPI);
			
			FmatfTEprcComercial eprcComecial = new FmatfTEprcComercial();
			eprcComecial.setId(new FmatfTEprcComercialId(idPeriodo, eprcComercialBean.getIdOper()));
			eprcComecial.setFmatfTEprcComercialPi(eprcComecialPI);
			eprcComecial.setCatPeriodosContables(new CatPeriodosContables(idPeriodo));
			eprcComecial.setCveAtrasos(eprcComercialBean.getCveAtrasos().shortValue());
			eprcComecial.setFmatfTCatClasifEntidades(new FmatfTCatClasifEntidades(eprcComercialBean.getCveClasificacion()));
			eprcComecial.setMontoReserva(eprcComercialBean.getMontoReserva());
			eprcComecial.setNumContratos(eprcComercialBean.getNumContratos().doubleValue());
			eprcComecial.setOperaciones(new Operaciones(eprcComercialBean.getIdOper()));
			eprcComecial.setPlazo(eprcComercialBean.getPlazo().shortValue());
			eprcComecial.setReserva(eprcComercialBean.getReserva());
			eprcComecial.setRevocable(eprcComercialBean.getRevocable());
			eprcComecial.setSaldoCartera(eprcComercialBean.getSaldoCartera());
			guardar(eprcComecial);
			
			FmatfTEprcComercialSp eprcComecialSp = new FmatfTEprcComercialSp();
			eprcComecialSp.setId(new FmatfTEprcComercialSpId(idPeriodo, eprcComercialBean.getIdOper()));
			eprcComecialSp.setCatPeriodosContables(new CatPeriodosContables(idPeriodo));
			eprcComecialSp.setCobertura(eprcComercialBean.getCobertura());
			eprcComecialSp.setEi(eprcComercialBean.getEi());
			eprcComecialSp.setFmatfTEprcComercial(eprcComecial);
			eprcComecialSp.setMontoCubierto(eprcComercialBean.getMontoCubierto());
			eprcComecialSp.setMontoExpuesto(eprcComercialBean.getMontoExpuesto());
			eprcComecialSp.setRecuperacion(eprcComercialBean.getRecuperacion());
			eprcComecialSp.setSp(eprcComercialBean.getSp());
			eprcComecialSp.setSpAjustada(eprcComercialBean.getSpAjustada());
			eprcComecialSp.setSpCubierta(eprcComercialBean.getSpCubierta());
			eprcComecialSp.setSpExpuesta(eprcComercialBean.getSpExpuesta());
			eprcComecialSp.setSpInicial(eprcComercialBean.getSpInicial());
			eprcComecialSp.setFmatfTCoberturaGarantia(new FmatfTCoberturaGarantia(eprcComercialBean.getIdGarantia()));
			guardar(eprcComecialSp);
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al guardar registro en EPRC comercial");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.eprc.comercial.EPRCComercialService#guardarEPRCm2014(java.lang.Long, java.lang.Long, finanmadrid.persistencia.pojo.reportes.eprc.SqlEPRCBaseComercial)
	 */
	@Override
	public void guardarEPRCm2014(final Long idPeriodo, final Date fechaFinPeriodo, final Long consecutivo, final SqlEPRCBaseComercial baseComercial) throws FinanMadridException {
		log.debug("Guardando registro en EPRC Comercial...");
		try {
			
			calculoEPRCComercialManejador.guardarReservaComercial(idPeriodo,fechaFinPeriodo, consecutivo.intValue(), baseComercial);	
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al guardar registro en EPRC comercial");
		}
		
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.eprc.comercial.EPRCComercialService#guardarEPRCm2014(java.lang.Long, java.lang.Long, finanmadrid.persistencia.pojo.reportes.eprc.SqlEPRCBaseComercial)
	 */
	@Override
	public void guardarEPRCCim2014(final Long idPeriodo, final Date fechaFinPeriodo, final Long consecutivo, final SqlEPRCBaseComercial baseComercial) throws FinanMadridException {
		log.debug("Guardando registro en EPRC Comercial...");
		try {
			
			calculoEPRCComercialManejador.guardarReservaComercialCi(idPeriodo,fechaFinPeriodo, consecutivo.intValue(), baseComercial);	
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al guardar registro en EPRC comercial");
		}
		
	}	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.eprc.comercial.EPRCComercialService#guardarEPRCm2014(java.lang.Long, java.lang.Long, finanmadrid.persistencia.pojo.reportes.eprc.SqlEPRCBaseComercial)
	 */
	@Override
	public void guardarEPRCIpafm2014(final Long idPeriodo, final Date fechaFinPeriodo, final Long consecutivo, final SqlEPRCBaseComercial baseComercial) throws FinanMadridException {
		log.debug("Guardando registro en EPRC Comercial...");
		try {
			
			calculoEPRCComercialManejador.guardarReservaComercialIpaf(idPeriodo,fechaFinPeriodo, consecutivo.intValue(), baseComercial);	
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al guardar registro en EPRC comercial");
		}
		
	}	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.eprc.comercial.EPRCComercialService#guardarEPRCm2014(java.lang.Long, java.lang.Long, finanmadrid.persistencia.pojo.reportes.eprc.SqlEPRCBaseComercial)
	 */
	@Override
	public void guardarEPRCIpacm2014(final Long idPeriodo, final Date fechaFinPeriodo, final Long consecutivo, final SqlEPRCBaseComercial baseComercial) throws FinanMadridException {
		log.debug("Guardando registro en EPRC Comercial...");
		try {
			
			calculoEPRCComercialManejador.guardarReservaComercialIpac(idPeriodo,fechaFinPeriodo, consecutivo.intValue(), baseComercial);	
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al guardar registro en EPRC comercial");
		}
		
	}	

	public void setCalculoEPRCComercialManejador(CalculoEPRCComercialService calculoEPRCComercialManejador) {
		this.calculoEPRCComercialManejador = calculoEPRCComercialManejador;
	}

	
}
