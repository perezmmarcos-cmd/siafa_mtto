package finanmadrid.dominio.regulatorios.cnbv_r04;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.beans.operaciones.OperaStsParams.EstatusCartera;
import finanmadrid.comun.dominio.parser.Reflex;
import finanmadrid.constantes.SiafaConstantes.TipoCartera;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.pojo.FmatfTRptCobranza;
import finanmadrid.persistencia.pojo.reportes.FmatfTRptCnbvGuia;
import finanmadrid.persistencia.pojo.reportes.SqlReporte0411;
import finanmadrid.persistencia.pojo.reportes.SqlReporte0411BaseEtapa1;
import finanmadrid.persistencia.pojo.reportes.SqlReporte0411BaseEtapa2;
import finanmadrid.persistencia.pojo.reportes.SqlReporte0411BaseEtapa3;
import finanmadrid.persistencia.pojo.reportes.SqlReporte0415;
import finanmadrid.persistencia.pojo.reportes.SqlReporte0417;
import finanmadrid.persistencia.pojo.reportes.SqlReporte0419;
import finanmadrid.persistencia.pojo.reportes.SqlReporte0419F;
import finanmadrid.persistencia.pojo.reportes.SqlReporte0419G;
import finanmadrid.persistencia.pojo.reportes.SqlReporte0419H;
import finanmadrid.persistencia.pojo.reportes.SqlReporte0419I;
import finanmadrid.persistencia.pojo.reportes.SqlReporte0419_1;
import finanmadrid.persistencia.pojo.reportes.SqlReporte0419_6;
import finanmadrid.persistencia.pojo.reportes.SqlReporte0419_7;
import finanmadrid.persistencia.pojo.reportes.SqlReporte0420;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424E;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424S;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SEntE1E2;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SEntE1E3;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SEntE2E1;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SEntE2E3;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SEntE3E1;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SEntE3E2;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SEntIntE1;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SEntIntE2;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SEntIntE3;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SEntNvo;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SEntReesE1;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SSalE1E2;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SSalE1E3;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SSalE2E1;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SSalE2E3;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SSalE3E1;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SSalE3E2;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SSalFallE1;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SSalFallE2;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SSalFallE3;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SSalLiqE1;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SSalLiqE2;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SSalLiqE3;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SSalVenE1;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SSalVenE2;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SSalVenE3;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SfE1;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SfE2;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SfE3;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SiE1;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SiE2;
import finanmadrid.persistencia.pojo.reportes.SqlReporte420424SiE3;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTCalificacionCartera;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEprcComercial;
import finanmadrid.persistencia.pojo.reportes.eprc.FmatfTEstReservPrev;

/**
 * 
 * @author AMARROQUIN
 *
 */
@SuppressWarnings("unchecked")
public class ReportesCNBVManejador extends SiafaManejador implements ReportesCNBVService {
	private static Log log = LogFactory.getLog(ReportesCNBVManejador.class);
	
	private ConsultasCNBVService consultasCNBVManejador;

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.cnbv_r04.ReportesCNBVService#validarReporteCobranza(java.lang.Long)
	 */
	@Override
	public void validarReporteCobranza(Long idPeriodo) throws FinanMadridException, ValidationException {
		log.debug("Validando existencia de reporte Cobranza...");
		try {
			Long cobranzaConteo = (Long)  findUniqueByProperties(FmatfTRptCobranza.class, UniqueOperation.count(),"catPeriodosContables.idPeriodo = ?", idPeriodo);
			if (cobranzaConteo == null || cobranzaConteo <= 0) {
				throw new ValidationException("error.validacion", "Es necesario generar o cargar previamente el reporte Cobranza.");
			}
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al validar carga de reporte Cobranza");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.cnbv_r04.ReportesCNBVService#validarReporteEPRCConsumo(java.lang.Long)
	 */
	@Override
	public void validarReporteEPRC(Long idPeriodo, Long tipoCartera) throws FinanMadridException, ValidationException {
		log.debug("Validando existencia de reporte EPRC...");
		try {
			
			
			if (TipoCartera.CONSUMO.getId().equals(tipoCartera)) {
				Long consumoConteo = (Long)  findUniqueByProperties(FmatfTEstReservPrev.class, UniqueOperation.count(),"idPeriodo = ?", idPeriodo);
				if (consumoConteo == null || consumoConteo <= 0) {
					throw new ValidationException("error.validacion", "Es necesario generar o cargar el reporte EPRC previamente.");
				}
			} else if (TipoCartera.COMERCIAL.getId().equals(tipoCartera)) {
				Long comercialConteo = (Long)  findUniqueByProperties(FmatfTEprcComercial.class, UniqueOperation.count(),"catPeriodosContables.idPeriodo = ?", idPeriodo);
				if (comercialConteo == null || comercialConteo <= 0) {
					throw new ValidationException("error.validacion", "Es necesario generar o cargar el reporte EPRC previamente.");
				}
			}
			
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al validar carga EPRC");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.cnbv_r04.ReportesCNBVService#validarReporteCalificacion(java.lang.Long)
	 */
	@Override	
	public void validarReporteCalificacion(Long idPeriodo) throws FinanMadridException, ValidationException {
		log.debug("Validando existencia de reporte EPRC...");
		try {
			
			Long calificacionConteo = (Long)  findUniqueByProperties(FmatfTCalificacionCartera.class, UniqueOperation.count(),"catPeriodosContables.idPeriodo = ? ", idPeriodo);
			if (calificacionConteo == null || calificacionConteo <= 0) {
				throw new ValidationException("error.validacion", "Es necesario generar o cargar el reporte Calificaci�n Cartera previamente.");
			}
			
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al validar carga EPRC");
		}
	}
	
	
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.cnbv_r04.RptCNBVService#obtenerContenido411()
	 */
	@Override
	public List<RptCNBV> generarContenido04411(Long idPeriodo) throws FinanMadridException {
		log.debug("Generar contenido de reporte R04 A-0411...");
		try {
		
			Map<Long,Object> valoresMap = new HashMap<Long, Object>(); 			
			//List<SqlReporte0411> contenidoListSc = consultasCNBVManejador.consultarContenido04411Sc(idPeriodo);
			//List<SqlReporte0411> contenidoListSp = consultasCNBVManejador.consultarContenido04411Sp(idPeriodo);
			//List<SqlReporte0411> contenidoListCon = consultasCNBVManejador.consultarContenido04411EprcCon(idPeriodo);
			//List<SqlReporte0411> contenidoListCom = consultasCNBVManejador.consultarContenido04411EprcCom(idPeriodo);
			List<SqlReporte0411> contenidoList = consultasCNBVManejador.consultarContenido04411(idPeriodo);
			
			SqlReporte0411BaseEtapa1 baseEtapa1 = new SqlReporte0411BaseEtapa1();
			SqlReporte0411BaseEtapa2 baseEtapa2 = new SqlReporte0411BaseEtapa2();
			SqlReporte0411BaseEtapa3 baseEtapa3 = new SqlReporte0411BaseEtapa3();
			SqlReporte0411BaseEtapa1 baseEtapa10 = new SqlReporte0411BaseEtapa1();
			SqlReporte0411BaseEtapa2 baseEtapa20 = new SqlReporte0411BaseEtapa2();
			SqlReporte0411BaseEtapa3 baseEtapa30 = new SqlReporte0411BaseEtapa3();
			SqlReporte0411BaseEtapa1 baseEtapa11 = new SqlReporte0411BaseEtapa1();
			SqlReporte0411BaseEtapa2 baseEtapa22 = new SqlReporte0411BaseEtapa2();
			SqlReporte0411BaseEtapa3 baseEtapa33 = new SqlReporte0411BaseEtapa3();
			
			for (SqlReporte0411 sqlReporte0411 : contenidoList) {
				
				if (Long.valueOf(3).equals(sqlReporte0411.getIdTipoCartera())) {
//					SqlReporte0411BaseEtapa1 baseEtapa1 = new SqlReporte0411BaseEtapa1();
//					SqlReporte0411BaseEtapa2 baseEtapa2 = new SqlReporte0411BaseEtapa2();
//					SqlReporte0411BaseEtapa3 baseEtapa3 = new SqlReporte0411BaseEtapa3();
					
					baseEtapa1.setIdTipoCartera(3L);
					baseEtapa1.setTotalEtapa1(sqlReporte0411.getTotalEtapa1());
					baseEtapa1.setCapitalEtapa1(sqlReporte0411.getCapitalEtapa1());
					baseEtapa1.setInteresEtapa1(sqlReporte0411.getInteresEtapa1());
					baseEtapa1.setInteresMesEtapa1(sqlReporte0411.getInteresMesEtapa1());
					baseEtapa1.setComisionEtapa1(sqlReporte0411.getComisionEtapa1());
					baseEtapa1.setSaldoPromedioEtapa1(sqlReporte0411.getSaldoPromedioEtapa1());

					baseEtapa2.setIdTipoCartera(3L);
					baseEtapa2.setTotalEtapa2(sqlReporte0411.getTotalEtapa2());
					baseEtapa2.setCapitalEtapa2(sqlReporte0411.getCapitalEtapa2());
					baseEtapa2.setInteresEtapa2(sqlReporte0411.getInteresEtapa2());
					baseEtapa2.setInteresMesEtapa2(sqlReporte0411.getInteresMesEtapa2());
					baseEtapa2.setComisionEtapa2(sqlReporte0411.getComisionEtapa2());
					baseEtapa2.setSaldoPromedioEtapa2(sqlReporte0411.getSaldoPromedioEtapa2());
					
					baseEtapa3.setIdTipoCartera(3L);
					baseEtapa3.setTotalEtapa3(sqlReporte0411.getTotalEtapa3());
					baseEtapa3.setCapitalEtapa3(sqlReporte0411.getCapitalEtapa3());
					baseEtapa3.setInteresEtapa3(sqlReporte0411.getInteresEtapa3());
					baseEtapa3.setInteresMesEtapa3(sqlReporte0411.getInteresMesEtapa3());
					baseEtapa3.setComisionEtapa3(sqlReporte0411.getComisionEtapa3());
					baseEtapa3.setSaldoPromedioEtapa3(sqlReporte0411.getSaldoPromedioEtapa3());					
					
//					valoresMap.put(1L, baseEtapa1);
//					valoresMap.put(169L, baseEtapa2);
//					valoresMap.put(245L, baseEtapa3);
				}
				else if (TipoCartera.COMERCIAL.getId().equals(sqlReporte0411.getIdTipoCartera())) {
//					SqlReporte0411BaseEtapa1 baseEtapa10 = new SqlReporte0411BaseEtapa1();
//					SqlReporte0411BaseEtapa2 baseEtapa20 = new SqlReporte0411BaseEtapa2();
//					SqlReporte0411BaseEtapa3 baseEtapa30 = new SqlReporte0411BaseEtapa3();
					
					baseEtapa10.setIdTipoCartera(2L);
					baseEtapa10.setTotalEtapa1(sqlReporte0411.getTotalEtapa1());
					baseEtapa10.setCapitalEtapa1(sqlReporte0411.getCapitalEtapa1());
					baseEtapa10.setInteresEtapa1(sqlReporte0411.getInteresEtapa1());
					baseEtapa10.setInteresMesEtapa1(sqlReporte0411.getInteresMesEtapa1());
					baseEtapa10.setComisionEtapa1(sqlReporte0411.getComisionEtapa1());
					baseEtapa10.setSaldoPromedioEtapa1(sqlReporte0411.getSaldoPromedioEtapa1());

					baseEtapa20.setIdTipoCartera(2L);
					baseEtapa20.setTotalEtapa2(sqlReporte0411.getTotalEtapa2());
					baseEtapa20.setCapitalEtapa2(sqlReporte0411.getCapitalEtapa2());
					baseEtapa20.setInteresEtapa2(sqlReporte0411.getInteresEtapa2());
					baseEtapa20.setInteresMesEtapa2(sqlReporte0411.getInteresMesEtapa2());
					baseEtapa20.setComisionEtapa2(sqlReporte0411.getComisionEtapa2());
					baseEtapa20.setSaldoPromedioEtapa2(sqlReporte0411.getSaldoPromedioEtapa2());
					
					baseEtapa30.setIdTipoCartera(2L);
					baseEtapa30.setTotalEtapa3(sqlReporte0411.getTotalEtapa3());
					baseEtapa30.setCapitalEtapa3(sqlReporte0411.getCapitalEtapa3());
					baseEtapa30.setInteresEtapa3(sqlReporte0411.getInteresEtapa3());
					baseEtapa30.setInteresMesEtapa3(sqlReporte0411.getInteresMesEtapa3());
					baseEtapa30.setComisionEtapa3(sqlReporte0411.getComisionEtapa3());
					baseEtapa30.setSaldoPromedioEtapa3(sqlReporte0411.getSaldoPromedioEtapa3());					
					
					valoresMap.put(2L, baseEtapa10);
					valoresMap.put(3L, baseEtapa10);
					valoresMap.put(4L, baseEtapa10);
					valoresMap.put(22L, baseEtapa10);
					
					valoresMap.put(170L, baseEtapa20);
					valoresMap.put(171L, baseEtapa20);
					valoresMap.put(188L, baseEtapa20);
					
					valoresMap.put(246L, baseEtapa30);
					valoresMap.put(247L, baseEtapa30);
					valoresMap.put(264L, baseEtapa30);					
				}
				else if (TipoCartera.CONSUMO.getId().equals(sqlReporte0411.getIdTipoCartera())) {
//					SqlReporte0411BaseEtapa1 baseEtapa11 = new SqlReporte0411BaseEtapa1();
//					SqlReporte0411BaseEtapa2 baseEtapa22 = new SqlReporte0411BaseEtapa2();
//					SqlReporte0411BaseEtapa3 baseEtapa33 = new SqlReporte0411BaseEtapa3();
					
					baseEtapa11.setIdTipoCartera(1L);
					baseEtapa11.setTotalEtapa1(sqlReporte0411.getTotalEtapa1());
					baseEtapa11.setCapitalEtapa1(sqlReporte0411.getCapitalEtapa1());
					baseEtapa11.setInteresEtapa1(sqlReporte0411.getInteresEtapa1());
					baseEtapa11.setInteresMesEtapa1(sqlReporte0411.getInteresMesEtapa1());
					baseEtapa11.setComisionEtapa1(sqlReporte0411.getComisionEtapa1());
					baseEtapa11.setSaldoPromedioEtapa1(sqlReporte0411.getSaldoPromedioEtapa1());

					baseEtapa22.setIdTipoCartera(1L);
					baseEtapa22.setTotalEtapa2(sqlReporte0411.getTotalEtapa2());
					baseEtapa22.setCapitalEtapa2(sqlReporte0411.getCapitalEtapa2());
					baseEtapa22.setInteresEtapa2(sqlReporte0411.getInteresEtapa2());
					baseEtapa22.setInteresMesEtapa2(sqlReporte0411.getInteresMesEtapa2());
					baseEtapa22.setComisionEtapa2(sqlReporte0411.getComisionEtapa2());
					baseEtapa22.setSaldoPromedioEtapa2(sqlReporte0411.getSaldoPromedioEtapa2());
					
					baseEtapa33.setIdTipoCartera(1L);
					baseEtapa33.setTotalEtapa3(sqlReporte0411.getTotalEtapa3());
					baseEtapa33.setCapitalEtapa3(sqlReporte0411.getCapitalEtapa3());
					baseEtapa33.setInteresEtapa3(sqlReporte0411.getInteresEtapa3());
					baseEtapa33.setInteresMesEtapa3(sqlReporte0411.getInteresMesEtapa3());
					baseEtapa33.setComisionEtapa3(sqlReporte0411.getComisionEtapa3());
					baseEtapa33.setSaldoPromedioEtapa3(sqlReporte0411.getSaldoPromedioEtapa3());					
				
					valoresMap.put(131L, baseEtapa11);
					valoresMap.put(132L, baseEtapa11);
					valoresMap.put(136L, baseEtapa11);
					
					valoresMap.put(228L, baseEtapa22);
					valoresMap.put(232L, baseEtapa22);

					valoresMap.put(304L, baseEtapa33);
					valoresMap.put(308L, baseEtapa33);
				}
			}
			
			baseEtapa1.setIdTipoCartera(3L);
			//baseEtapa1.setTotalEtapa1(baseEtapa10.getTotalEtapa1() + baseEtapa11.getTotalEtapa1());
			//baseEtapa1.setCapitalEtapa1(baseEtapa10.getCapitalEtapa1() + baseEtapa11.getCapitalEtapa1());
			//baseEtapa1.setInteresEtapa1(baseEtapa10.getInteresEtapa1() + baseEtapa11.getInteresEtapa1());
			baseEtapa1.setInteresMesEtapa1(baseEtapa10.getInteresMesEtapa1() + baseEtapa11.getInteresMesEtapa1());
			baseEtapa1.setComisionEtapa1(baseEtapa10.getComisionEtapa1() + baseEtapa11.getComisionEtapa1());
			baseEtapa1.setSaldoPromedioEtapa1(baseEtapa10.getSaldoPromedioEtapa1() + baseEtapa11.getSaldoPromedioEtapa1());

			baseEtapa2.setIdTipoCartera(3L);
			//baseEtapa2.setTotalEtapa2(baseEtapa20.getTotalEtapa2() + baseEtapa22.getTotalEtapa2());
			//baseEtapa2.setCapitalEtapa2(baseEtapa20.getCapitalEtapa2() + baseEtapa22.getCapitalEtapa2());
			//baseEtapa2.setInteresEtapa2(baseEtapa20.getInteresEtapa2() + baseEtapa22.getInteresEtapa2());
			baseEtapa2.setInteresMesEtapa2(baseEtapa20.getInteresMesEtapa2() + baseEtapa22.getInteresMesEtapa2());
			baseEtapa2.setComisionEtapa2(baseEtapa20.getComisionEtapa2() + baseEtapa22.getComisionEtapa2());
			baseEtapa2.setSaldoPromedioEtapa2(baseEtapa20.getSaldoPromedioEtapa2() + baseEtapa22.getSaldoPromedioEtapa2());
			
			baseEtapa3.setIdTipoCartera(3L);
			//baseEtapa3.setTotalEtapa3(baseEtapa30.getTotalEtapa3() + baseEtapa33.getTotalEtapa3());
			//baseEtapa3.setCapitalEtapa3(baseEtapa30.getCapitalEtapa3() + baseEtapa33.getCapitalEtapa3());
			//baseEtapa3.setInteresEtapa3(baseEtapa30.getInteresEtapa3() + baseEtapa33.getInteresEtapa3());
			baseEtapa3.setInteresMesEtapa3(baseEtapa30.getInteresMesEtapa3() + baseEtapa33.getInteresMesEtapa3());
			baseEtapa3.setComisionEtapa3(baseEtapa30.getComisionEtapa3() + baseEtapa33.getComisionEtapa3());
			baseEtapa3.setSaldoPromedioEtapa3(baseEtapa30.getSaldoPromedioEtapa3() + baseEtapa33.getSaldoPromedioEtapa3());
			
			valoresMap.put(1L, baseEtapa1);
			valoresMap.put(169L, baseEtapa2);
			valoresMap.put(245L, baseEtapa3);
			
			List<RptCNBV> cnbvList = generarLayout(411L, valoresMap); 
			return cnbvList;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","al generar contenido de reporte R04 A-0411");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.cnbv_r04.RptCNBVService#generarContenido04415(java.lang.Long)
	 */
	@Override
	public List<RptCNBV> generarContenido04415(Long idPeriodo) throws FinanMadridException {
		log.debug("Generar contenido de reporte R04 A-0415...");
		try {
			Map<Long,Object> valoresMap = new HashMap<Long, Object>();
						
			List<SqlReporte0415> contenidoList = consultasCNBVManejador.consultarContenido04415(idPeriodo,false);
			
			Integer interesTotal = 0;
			Integer comisionesTotal = 0;
			Integer sldoPromTotal = 0;
			
			Integer interesConsumo = 0;
			Integer comisionesConsumo = 0;
			Integer sldoPromConsumo = 0;
			
			Integer interesComercial = 0;
			Integer comisionesComercial = 0;
			Integer sldoPromComercial = 0;
			
			
			for (SqlReporte0415 sqlReporte0415 : contenidoList) {
				
				if (TipoCartera.COMERCIAL.getId().equals(sqlReporte0415.getIdTipoCartera())) {
					
					if (EstatusCartera.VIGENTE.getId().equals(sqlReporte0415.getIdEstatusCartera())) {
						valoresMap.put(5L, sqlReporte0415);
						valoresMap.put(6L, sqlReporte0415);	
						
						interesComercial += sqlReporte0415.getIntereses();
						comisionesComercial += sqlReporte0415.getComisiones();
						sldoPromComercial += sqlReporte0415.getSldoPromedio();
						
					} else if (EstatusCartera.VENCIDO.getId().equals(sqlReporte0415.getIdEstatusCartera())) {
						valoresMap.put(68L, sqlReporte0415);
						valoresMap.put(69L, sqlReporte0415);
						
						interesComercial += sqlReporte0415.getIntereses();
						comisionesComercial += sqlReporte0415.getComisiones();
						sldoPromComercial += sqlReporte0415.getSldoPromedio();
						
					} 
					
				} else if (TipoCartera.CONSUMO.getId().equals(sqlReporte0415.getIdTipoCartera())) {
					
					if (EstatusCartera.VIGENTE.getId().equals(sqlReporte0415.getIdEstatusCartera())) {
						valoresMap.put(34L, sqlReporte0415);
						valoresMap.put(35L, sqlReporte0415);
						
						interesConsumo += sqlReporte0415.getIntereses();
						comisionesConsumo += sqlReporte0415.getComisiones();
						sldoPromConsumo += sqlReporte0415.getSldoPromedio();
						
					} else if (EstatusCartera.VENCIDO.getId().equals(sqlReporte0415.getIdEstatusCartera())) {
						valoresMap.put(114L, sqlReporte0415);
						valoresMap.put(115L, sqlReporte0415);
				
						interesConsumo += sqlReporte0415.getIntereses();
						comisionesConsumo += sqlReporte0415.getComisiones();
						sldoPromConsumo += sqlReporte0415.getSldoPromedio();
					
					} 
				}
			}
			
			SqlReporte0415 sqlReporte0415Comercial = new SqlReporte0415(3L, 3L, new Date(), sldoPromComercial, 0, interesComercial, comisionesComercial);
			valoresMap.put(2L, sqlReporte0415Comercial);
			valoresMap.put(4L, sqlReporte0415Comercial);
			
			SqlReporte0415 sqlReporte0415Consumo = new SqlReporte0415(3L, 3L, new Date(), sldoPromConsumo, 0, interesConsumo, comisionesConsumo);
			valoresMap.put(33L, sqlReporte0415Consumo);
			
			interesTotal = interesComercial + interesConsumo;
			comisionesTotal = comisionesComercial + comisionesConsumo;
			sldoPromTotal = sldoPromComercial + sldoPromConsumo;
			
			SqlReporte0415 sqlReporte0415Total = new SqlReporte0415(3L, 3L, new Date(), sldoPromTotal, 0, interesTotal, comisionesTotal);
			valoresMap.put(1L, sqlReporte0415Total);
			
			return generarLayout(415L, valoresMap);
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","al generar contenido de reporte R04 A-0415");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.cnbv_r04.ReportesCNBVService#generarContenido04417(java.lang.Long)
	 */
	@Override
	public List<RptCNBV> generarContenido04417(Long idPeriodo) throws FinanMadridException {
		log.debug("Generar contenido de reporte R04 A-0417...");
		try {
			Map<Long,Object> valoresMap = new HashMap<Long, Object>();
			List<SqlReporte0417> contenidoList = consultasCNBVManejador.consultarContenido04417(idPeriodo);
			
			SqlReporte0417 contenidoConsumoE1 = new SqlReporte0417();
			SqlReporte0417 contenidoComercialE1 = new SqlReporte0417();
			SqlReporte0417 contenidoConsumoE2 = new SqlReporte0417();
			SqlReporte0417 contenidoComercialE2 = new SqlReporte0417();			
			SqlReporte0417 contenidoConsumoE3 = new SqlReporte0417();
			SqlReporte0417 contenidoComercialE3 = new SqlReporte0417();			
			SqlReporte0417 contenidoTotalE1 = new SqlReporte0417();
			SqlReporte0417 contenidoTotalE2 = new SqlReporte0417();
			SqlReporte0417 contenidoTotalE3 = new SqlReporte0417();
			SqlReporte0417 contenidoTotal = new SqlReporte0417();
			
			BigDecimal carteraBaseConE1 = new BigDecimal("0.0");
			BigDecimal importeReservaConE1 = new BigDecimal("0.0");
			BigDecimal carteraBaseComE1 = new BigDecimal("0.0");
			BigDecimal importeReservaComE1 = new BigDecimal("0.0");
			BigDecimal carteraBaseConE2 = new BigDecimal("0.0");
			BigDecimal importeReservaConE2 = new BigDecimal("0.0");
			BigDecimal carteraBaseComE2 = new BigDecimal("0.0");
			BigDecimal importeReservaComE2 = new BigDecimal("0.0");
			BigDecimal carteraBaseConE3 = new BigDecimal("0.0");
			BigDecimal importeReservaConE3 = new BigDecimal("0.0");
			BigDecimal carteraBaseComE3 = new BigDecimal("0.0");
			BigDecimal importeReservaComE3 = new BigDecimal("0.0");			
			BigDecimal carteraBaseTotE1 = new BigDecimal("0.0");
			BigDecimal importeReservaTotE1 = new BigDecimal("0.0");
			BigDecimal carteraBaseTotE2 = new BigDecimal("0.0");
			BigDecimal importeReservaTotE2 = new BigDecimal("0.0");
			BigDecimal carteraBaseTotE3 = new BigDecimal("0.0");
			BigDecimal importeReservaTotE3 = new BigDecimal("0.0");			
			BigDecimal carteraBaseTot = new BigDecimal("0.0");
			BigDecimal importeReservaTot = new BigDecimal("0.0");
			
			SqlReporte0417 consumoEtapa1A1 = new SqlReporte0417(1L, 1L, "0.0", "0.0", "0.0", "A-1", "0.0");
			SqlReporte0417 consumoEtapa1A2 = new SqlReporte0417(1L, 1L, "0.0", "0.0", "0.0", "A-2", "0.0");
			SqlReporte0417 consumoEtapa1B1 = new SqlReporte0417(1L, 1L, "0.0", "0.0", "0.0", "B-1", "0.0");
			SqlReporte0417 consumoEtapa1B2 = new SqlReporte0417(1L, 1L, "0.0", "0.0", "0.0", "B-2", "0.0");
			SqlReporte0417 consumoEtapa1B3 = new SqlReporte0417(1L, 1L, "0.0", "0.0", "0.0", "B-3", "0.0");
			SqlReporte0417 consumoEtapa1C1 = new SqlReporte0417(1L, 1L, "0.0", "0.0", "0.0", "C-1", "0.0");
			SqlReporte0417 consumoEtapa1C2 = new SqlReporte0417(1L, 1L, "0.0", "0.0", "0.0", "C-2", "0.0");
			SqlReporte0417 consumoEtapa1D = new SqlReporte0417(1L, 1L, "0.0", "0.0", "0.0", "D", "0.0");
			SqlReporte0417 consumoEtapa1E = new SqlReporte0417(1L, 1L, "0.0", "0.0", "0.0", "E", "0.0");
			valoresMap.put(828L, consumoEtapa1A1);
			valoresMap.put(829L, consumoEtapa1A2);
			valoresMap.put(830L, consumoEtapa1B1);
			valoresMap.put(831L, consumoEtapa1B2);
			valoresMap.put(832L, consumoEtapa1B3);
			valoresMap.put(833L, consumoEtapa1C1);
			valoresMap.put(834L, consumoEtapa1C2);
			valoresMap.put(835L, consumoEtapa1D);
			valoresMap.put(836L, consumoEtapa1E);
			SqlReporte0417 consumoEtapa2A1 = new SqlReporte0417(1L, 2L, "0.0", "0.0", "0.0", "A-1", "0.0");
			SqlReporte0417 consumoEtapa2A2 = new SqlReporte0417(1L, 2L, "0.0", "0.0", "0.0", "A-2", "0.0");
			SqlReporte0417 consumoEtapa2B1 = new SqlReporte0417(1L, 2L, "0.0", "0.0", "0.0", "B-1", "0.0");
			SqlReporte0417 consumoEtapa2B2 = new SqlReporte0417(1L, 2L, "0.0", "0.0", "0.0", "B-2", "0.0");
			SqlReporte0417 consumoEtapa2B3 = new SqlReporte0417(1L, 2L, "0.0", "0.0", "0.0", "B-3", "0.0");
			SqlReporte0417 consumoEtapa2C1 = new SqlReporte0417(1L, 2L, "0.0", "0.0", "0.0", "C-1", "0.0");
			SqlReporte0417 consumoEtapa2C2 = new SqlReporte0417(1L, 2L, "0.0", "0.0", "0.0", "C-2", "0.0");
			SqlReporte0417 consumoEtapa2D = new SqlReporte0417(1L, 2L, "0.0", "0.0", "0.0", "D", "0.0");
			SqlReporte0417 consumoEtapa2E = new SqlReporte0417(1L, 2L, "0.0", "0.0", "0.0", "E", "0.0");
			valoresMap.put(1384L, consumoEtapa2A1);
			valoresMap.put(1385L, consumoEtapa2A2);
			valoresMap.put(1386L, consumoEtapa2B1);
			valoresMap.put(1387L, consumoEtapa2B2);
			valoresMap.put(1388L, consumoEtapa2B3);
			valoresMap.put(1389L, consumoEtapa2C1);
			valoresMap.put(1390L, consumoEtapa2C2);
			valoresMap.put(1391L, consumoEtapa2D);
			valoresMap.put(1392L, consumoEtapa2E);			
			SqlReporte0417 consumoEtapa3A1 = new SqlReporte0417(1L, 3L, "0.0", "0.0", "0.0", "A-1", "0.0");
			SqlReporte0417 consumoEtapa3A2 = new SqlReporte0417(1L, 3L, "0.0", "0.0", "0.0", "A-2", "0.0");
			SqlReporte0417 consumoEtapa3B1 = new SqlReporte0417(1L, 3L, "0.0", "0.0", "0.0", "B-1", "0.0");
			SqlReporte0417 consumoEtapa3B2 = new SqlReporte0417(1L, 3L, "0.0", "0.0", "0.0", "B-2", "0.0");
			SqlReporte0417 consumoEtapa3B3 = new SqlReporte0417(1L, 3L, "0.0", "0.0", "0.0", "B-3", "0.0");
			SqlReporte0417 consumoEtapa3C1 = new SqlReporte0417(1L, 3L, "0.0", "0.0", "0.0", "C-1", "0.0");
			SqlReporte0417 consumoEtapa3C2 = new SqlReporte0417(1L, 3L, "0.0", "0.0", "0.0", "C-2", "0.0");
			SqlReporte0417 consumoEtapa3D = new SqlReporte0417(1L, 3L, "0.0", "0.0", "0.0", "D", "0.0");
			SqlReporte0417 consumoEtapa3E = new SqlReporte0417(1L, 3L, "0.0", "0.0", "0.0", "E", "0.0");
			valoresMap.put(1929L, consumoEtapa3A1);
			valoresMap.put(1930L, consumoEtapa3A2);
			valoresMap.put(1931L, consumoEtapa3B1);
			valoresMap.put(1932L, consumoEtapa3B2);
			valoresMap.put(1933L, consumoEtapa3B3);
			valoresMap.put(1934L, consumoEtapa3C1);
			valoresMap.put(1935L, consumoEtapa3C2);
			valoresMap.put(1936L, consumoEtapa3D);
			valoresMap.put(1937L, consumoEtapa3E);			
			

			SqlReporte0417 comercialEtapa1A1 = new SqlReporte0417(2L, 1L, "0.0", "0.0", "0.0", "A-1", "0.0");
			SqlReporte0417 comercialEtapa1A2 = new SqlReporte0417(2L, 1L, "0.0", "0.0", "0.0", "A-2", "0.0");
			SqlReporte0417 comercialEtapa1B1 = new SqlReporte0417(2L, 1L, "0.0", "0.0", "0.0", "B-1", "0.0");
			SqlReporte0417 comercialEtapa1B2 = new SqlReporte0417(2L, 1L, "0.0", "0.0", "0.0", "B-2", "0.0");
			SqlReporte0417 comercialEtapa1B3 = new SqlReporte0417(2L, 1L, "0.0", "0.0", "0.0", "B-3", "0.0");
			SqlReporte0417 comercialEtapa1C1 = new SqlReporte0417(2L, 1L, "0.0", "0.0", "0.0", "C-1", "0.0");
			SqlReporte0417 comercialEtapa1C2 = new SqlReporte0417(2L, 1L, "0.0", "0.0", "0.0", "C-2", "0.0");
			SqlReporte0417 comercialEtapa1D = new SqlReporte0417(2L, 1L, "0.0", "0.0", "0.0", "D", "0.0");
			SqlReporte0417 comercialEtapa1E = new SqlReporte0417(2L, 1L, "0.0", "0.0", "0.0", "E", "0.0");
			valoresMap.put(533L, comercialEtapa1A1);
			valoresMap.put(534L, comercialEtapa1A2);
			valoresMap.put(535L, comercialEtapa1B1);
			valoresMap.put(536L, comercialEtapa1B2);
			valoresMap.put(537L, comercialEtapa1B3);
			valoresMap.put(538L, comercialEtapa1C1);
			valoresMap.put(539L, comercialEtapa1C2);
			valoresMap.put(540L, comercialEtapa1D);
			valoresMap.put(541L, comercialEtapa1E);
			SqlReporte0417 comercialEtapa2A1 = new SqlReporte0417(2L, 2L, "0.0", "0.0", "0.0", "A-1", "0.0");
			SqlReporte0417 comercialEtapa2A2 = new SqlReporte0417(2L, 2L, "0.0", "0.0", "0.0", "A-2", "0.0");
			SqlReporte0417 comercialEtapa2B1 = new SqlReporte0417(2L, 2L, "0.0", "0.0", "0.0", "B-1", "0.0");
			SqlReporte0417 comercialEtapa2B2 = new SqlReporte0417(2L, 2L, "0.0", "0.0", "0.0", "B-2", "0.0");
			SqlReporte0417 comercialEtapa2B3 = new SqlReporte0417(2L, 2L, "0.0", "0.0", "0.0", "B-3", "0.0");
			SqlReporte0417 comercialEtapa2C1 = new SqlReporte0417(2L, 2L, "0.0", "0.0", "0.0", "C-1", "0.0");
			SqlReporte0417 comercialEtapa2C2 = new SqlReporte0417(2L, 2L, "0.0", "0.0", "0.0", "C-2", "0.0");
			SqlReporte0417 comercialEtapa2D = new SqlReporte0417(2L, 2L, "0.0", "0.0", "0.0", "D", "0.0");
			SqlReporte0417 comercialEtapa2E = new SqlReporte0417(2L, 2L, "0.0", "0.0", "0.0", "E", "0.0");
			valoresMap.put(1089L, comercialEtapa2A1);
			valoresMap.put(1090L, comercialEtapa2A2);
			valoresMap.put(1091L, comercialEtapa2B1);
			valoresMap.put(1092L, comercialEtapa2B2);
			valoresMap.put(1093L, comercialEtapa2B3);
			valoresMap.put(1094L, comercialEtapa2C1);
			valoresMap.put(1095L, comercialEtapa2C2);
			valoresMap.put(1096L, comercialEtapa2D);
			valoresMap.put(1097L, comercialEtapa2E);			
			SqlReporte0417 comercialEtapa3A1 = new SqlReporte0417(2L, 3L, "0.0", "0.0", "0.0", "A-1", "0.0");
			SqlReporte0417 comercialEtapa3A2 = new SqlReporte0417(2L, 3L, "0.0", "0.0", "0.0", "A-2", "0.0");
			SqlReporte0417 comercialEtapa3B1 = new SqlReporte0417(2L, 3L, "0.0", "0.0", "0.0", "B-1", "0.0");
			SqlReporte0417 comercialEtapa3B2 = new SqlReporte0417(2L, 3L, "0.0", "0.0", "0.0", "B-2", "0.0");
			SqlReporte0417 comercialEtapa3B3 = new SqlReporte0417(2L, 3L, "0.0", "0.0", "0.0", "B-3", "0.0");
			SqlReporte0417 comercialEtapa3C1 = new SqlReporte0417(2L, 3L, "0.0", "0.0", "0.0", "C-1", "0.0");
			SqlReporte0417 comercialEtapa3C2 = new SqlReporte0417(2L, 3L, "0.0", "0.0", "0.0", "C-2", "0.0");
			SqlReporte0417 comercialEtapa3D = new SqlReporte0417(2L, 3L, "0.0", "0.0", "0.0", "D", "0.0");
			SqlReporte0417 comercialEtapa3E = new SqlReporte0417(2L, 3L, "0.0", "0.0", "0.0", "E", "0.0");
			valoresMap.put(1634L, comercialEtapa3A1);
			valoresMap.put(1635L, comercialEtapa3A2);
			valoresMap.put(1636L, comercialEtapa3B1);
			valoresMap.put(1637L, comercialEtapa3B2);
			valoresMap.put(1638L, comercialEtapa3B3);
			valoresMap.put(1639L, comercialEtapa3C1);
			valoresMap.put(1640L, comercialEtapa3C2);
			valoresMap.put(1641L, comercialEtapa3D);
			valoresMap.put(1642L, comercialEtapa3E);			
			
			for(SqlReporte0417 reporte0417 : contenidoList){
				
				if(reporte0417.getIdTipoCartera().equals(1L) && reporte0417.getEtapa().equals(1L)){
					if(reporte0417.getCalificacion().equals("A-1")){
						valoresMap.put(828L, reporte0417);
					}else if(reporte0417.getCalificacion().equals("A-2")){
						valoresMap.put(829L, reporte0417);
					}else if(reporte0417.getCalificacion().equals("B-1")){
						valoresMap.put(830L, reporte0417);
					}else if(reporte0417.getCalificacion().equals("B-2")){
						valoresMap.put(831L, reporte0417);
					}else if(reporte0417.getCalificacion().equals("B-3")){
						valoresMap.put(832L, reporte0417);
					}else if(reporte0417.getCalificacion().equals("C-1")){
						valoresMap.put(833L, reporte0417);
					}else if(reporte0417.getCalificacion().equals("C-2")){
						valoresMap.put(834L, reporte0417);
					}else if(reporte0417.getCalificacion().equals("D")){
						valoresMap.put(835L, reporte0417);
					}else if(reporte0417.getCalificacion().equals("E")){
						valoresMap.put(836L, reporte0417);
					}
					
					carteraBaseConE1 = carteraBaseConE1.add(new BigDecimal(reporte0417.getCarteraBaseCalificacion()));
					importeReservaConE1 = importeReservaConE1.add(new BigDecimal(reporte0417.getEstimacionPreventivaRiesgosCrediticios()));

				}else if (reporte0417.getIdTipoCartera().equals(2L) && reporte0417.getEtapa().equals(1L)){
					if(reporte0417.getCalificacion().equals("A-1")){
						valoresMap.put(533L, reporte0417);
					}else if(reporte0417.getCalificacion().equals("A-2")){
						valoresMap.put(534L, reporte0417);
					}else if(reporte0417.getCalificacion().equals("B-1")){
						valoresMap.put(535L, reporte0417);
					}else if(reporte0417.getCalificacion().equals("B-2")){
						valoresMap.put(536L, reporte0417);
					}else if(reporte0417.getCalificacion().equals("B-3")){
						valoresMap.put(537L, reporte0417);
					}else if(reporte0417.getCalificacion().equals("C-1")){
						valoresMap.put(538L, reporte0417);
					}else if(reporte0417.getCalificacion().equals("C-2")){
						valoresMap.put(539L, reporte0417);
					}else if(reporte0417.getCalificacion().equals("D")){
						valoresMap.put(540L, reporte0417);
					}else if(reporte0417.getCalificacion().equals("E")){
						valoresMap.put(541L, reporte0417);					
					}
					
					carteraBaseComE1 = carteraBaseComE1.add(new BigDecimal(reporte0417.getCarteraBaseCalificacion()));
					importeReservaComE1 = importeReservaComE1.add(new BigDecimal(reporte0417.getEstimacionPreventivaRiesgosCrediticios()));
					
				}else if (reporte0417.getIdTipoCartera().equals(1L) && reporte0417.getEtapa().equals(2L)){
					if(reporte0417.getCalificacion().equals("A-1")){
						valoresMap.put(1384L, reporte0417);
					}else if(reporte0417.getCalificacion().equals("A-2")){
						valoresMap.put(1385L, reporte0417);
					}else if(reporte0417.getCalificacion().equals("B-1")){
						valoresMap.put(1386L, reporte0417);
					}else if(reporte0417.getCalificacion().equals("B-2")){
						valoresMap.put(1387L, reporte0417);
					}else if(reporte0417.getCalificacion().equals("B-3")){
						valoresMap.put(1388L, reporte0417);
					}else if(reporte0417.getCalificacion().equals("C-1")){
						valoresMap.put(1389L, reporte0417);
					}else if(reporte0417.getCalificacion().equals("C-2")){
						valoresMap.put(1390L, reporte0417);
					}else if(reporte0417.getCalificacion().equals("D")){
						valoresMap.put(1391L, reporte0417);
					}else if(reporte0417.getCalificacion().equals("E")){
						valoresMap.put(1392L, reporte0417);					
					}
					
					carteraBaseConE2 = carteraBaseConE2.add(new BigDecimal(reporte0417.getCarteraBaseCalificacion()));
					importeReservaConE2 = importeReservaConE2.add(new BigDecimal(reporte0417.getEstimacionPreventivaRiesgosCrediticios()));
					
				}else if (reporte0417.getIdTipoCartera().equals(2L) && reporte0417.getEtapa().equals(2L)){
					if(reporte0417.getCalificacion().equals("A-1")){
						valoresMap.put(1089L, reporte0417);
					}else if(reporte0417.getCalificacion().equals("A-2")){
						valoresMap.put(1090L, reporte0417);
					}else if(reporte0417.getCalificacion().equals("B-1")){
						valoresMap.put(1091L, reporte0417);
					}else if(reporte0417.getCalificacion().equals("B-2")){
						valoresMap.put(1092L, reporte0417);
					}else if(reporte0417.getCalificacion().equals("B-3")){
						valoresMap.put(1093L, reporte0417);
					}else if(reporte0417.getCalificacion().equals("C-1")){
						valoresMap.put(1094L, reporte0417);
					}else if(reporte0417.getCalificacion().equals("C-2")){
						valoresMap.put(1095L, reporte0417);
					}else if(reporte0417.getCalificacion().equals("D")){
						valoresMap.put(1096L, reporte0417);
					}else if(reporte0417.getCalificacion().equals("E")){
						valoresMap.put(1097L, reporte0417);					
					}
					
					carteraBaseComE2 = carteraBaseComE2.add(new BigDecimal(reporte0417.getCarteraBaseCalificacion()));
					importeReservaComE2 = importeReservaComE2.add(new BigDecimal(reporte0417.getEstimacionPreventivaRiesgosCrediticios()));
					
				}else if (reporte0417.getIdTipoCartera().equals(1L) && reporte0417.getEtapa().equals(3L)){
					if(reporte0417.getCalificacion().equals("A-1")){
						valoresMap.put(1929L, reporte0417);
					}else if(reporte0417.getCalificacion().equals("A-2")){
						valoresMap.put(1930L, reporte0417);
					}else if(reporte0417.getCalificacion().equals("B-1")){
						valoresMap.put(1931L, reporte0417);
					}else if(reporte0417.getCalificacion().equals("B-2")){
						valoresMap.put(1932L, reporte0417);
					}else if(reporte0417.getCalificacion().equals("B-3")){
						valoresMap.put(1933L, reporte0417);
					}else if(reporte0417.getCalificacion().equals("C-1")){
						valoresMap.put(1934L, reporte0417);
					}else if(reporte0417.getCalificacion().equals("C-2")){
						valoresMap.put(1935L, reporte0417);
					}else if(reporte0417.getCalificacion().equals("D")){
						valoresMap.put(1936L, reporte0417);
					}else if(reporte0417.getCalificacion().equals("E")){
						valoresMap.put(1937L, reporte0417);					
					}
					
					carteraBaseConE3 = carteraBaseConE3.add(new BigDecimal(reporte0417.getCarteraBaseCalificacion()));
					importeReservaConE3 = importeReservaConE3.add(new BigDecimal(reporte0417.getEstimacionPreventivaRiesgosCrediticios()));
					
				}else {
					if(reporte0417.getCalificacion().equals("A-1")){
						valoresMap.put(1634L, reporte0417);
					}else if(reporte0417.getCalificacion().equals("A-2")){
						valoresMap.put(1635L, reporte0417);
					}else if(reporte0417.getCalificacion().equals("B-1")){
						valoresMap.put(1636L, reporte0417);
					}else if(reporte0417.getCalificacion().equals("B-2")){
						valoresMap.put(1637L, reporte0417);
					}else if(reporte0417.getCalificacion().equals("B-3")){
						valoresMap.put(1638L, reporte0417);
					}else if(reporte0417.getCalificacion().equals("C-1")){
						valoresMap.put(1639L, reporte0417);
					}else if(reporte0417.getCalificacion().equals("C-2")){
						valoresMap.put(1640L, reporte0417);
					}else if(reporte0417.getCalificacion().equals("D")){
						valoresMap.put(1641L, reporte0417);
					}else if(reporte0417.getCalificacion().equals("E")){
						valoresMap.put(1642L, reporte0417);					
					}
					
					carteraBaseComE3 = carteraBaseComE3.add(new BigDecimal(reporte0417.getCarteraBaseCalificacion()));
					importeReservaComE3 = importeReservaComE3.add(new BigDecimal(reporte0417.getEstimacionPreventivaRiesgosCrediticios()));
					
				}
				
			}
			
	
			//Consumo Etapa 1
			contenidoConsumoE1.setCarteraBaseCalificacion(carteraBaseConE1.toString());
			contenidoConsumoE1.setEstimacionPreventivaRiesgosCrediticios(importeReservaConE1.toString());
			valoresMap.put(793L, contenidoConsumoE1);
			valoresMap.put(827L, contenidoConsumoE1);
			
			//Comercial Etapa 1
			contenidoComercialE1.setCarteraBaseCalificacion(carteraBaseComE1.toString());
			contenidoComercialE1.setEstimacionPreventivaRiesgosCrediticios(importeReservaComE1.toString());
			valoresMap.put(406L, contenidoComercialE1);
			valoresMap.put(407L, contenidoComercialE1);
			valoresMap.put(532L, contenidoComercialE1);

			//Consumo Etapa 2
			contenidoConsumoE2.setCarteraBaseCalificacion(carteraBaseConE2.toString());
			contenidoConsumoE2.setEstimacionPreventivaRiesgosCrediticios(importeReservaConE2.toString());
			valoresMap.put(1349L, contenidoConsumoE2);
			valoresMap.put(1383L, contenidoConsumoE2);
			
			//Comercial Etapa 2
			contenidoComercialE2.setCarteraBaseCalificacion(carteraBaseComE2.toString());
			contenidoComercialE2.setEstimacionPreventivaRiesgosCrediticios(importeReservaComE2.toString());
			valoresMap.put(962L, contenidoComercialE2);
			valoresMap.put(963L, contenidoComercialE2);
			valoresMap.put(1088L, contenidoComercialE2);
			
			//Consumo Etapa 3
			contenidoConsumoE3.setCarteraBaseCalificacion(carteraBaseConE3.toString());
			contenidoConsumoE3.setEstimacionPreventivaRiesgosCrediticios(importeReservaConE3.toString());
			valoresMap.put(1894L, contenidoConsumoE3);
			valoresMap.put(1928L, contenidoConsumoE3);
			
			//Comercial Etapa 3
			contenidoComercialE3.setCarteraBaseCalificacion(carteraBaseComE3.toString());
			contenidoComercialE3.setEstimacionPreventivaRiesgosCrediticios(importeReservaComE3.toString());
			valoresMap.put(1507L, contenidoComercialE3);
			valoresMap.put(1508L, contenidoComercialE3);
			valoresMap.put(1633L, contenidoComercialE3);			
			
			//Totales por Etapas
			//Totales Etapa 1
			carteraBaseTotE1 = carteraBaseConE1.add(carteraBaseComE1);
			importeReservaTotE1 = importeReservaConE1.add(importeReservaComE1);
			contenidoTotalE1.setCarteraBaseCalificacion(carteraBaseTotE1.toString());
			contenidoTotalE1.setEstimacionPreventivaRiesgosCrediticios(importeReservaTotE1.toString());
			valoresMap.put(405L, contenidoTotalE1);

			//Totales Etapa 2
			carteraBaseTotE2 = carteraBaseConE2.add(carteraBaseComE2);
			importeReservaTotE2 = importeReservaConE2.add(importeReservaComE2);
			contenidoTotalE2.setCarteraBaseCalificacion(carteraBaseTotE2.toString());
			contenidoTotalE2.setEstimacionPreventivaRiesgosCrediticios(importeReservaTotE2.toString());
			valoresMap.put(961L, contenidoTotalE2);
			
			//Totales Etapa 3
			carteraBaseTotE3 = carteraBaseConE3.add(carteraBaseComE3);
			importeReservaTotE3 = importeReservaConE3.add(importeReservaComE3);
			contenidoTotalE3.setCarteraBaseCalificacion(carteraBaseTotE3.toString());
			contenidoTotalE3.setEstimacionPreventivaRiesgosCrediticios(importeReservaTotE3.toString());
			valoresMap.put(1506L, contenidoTotalE3);
			
			importeReservaTot = importeReservaTotE1.add(importeReservaTotE2).add(importeReservaTotE3);
			contenidoTotal.setEstimacionPreventivaRiesgosCrediticios(importeReservaTot.toString());
			valoresMap.put(404L, contenidoTotal);
						
			return generarLayout(417L, valoresMap);
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","al generar contenido de reporte R04 A-0417");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.cnbv_r04.RptCNBVService#generarContenido04419(java.lang.Long)
	 */
	@Override
	public List<RptCNBV> generarContenido04419(Long idPeriodo) throws FinanMadridException {
		log.debug("Generar contenido de reporte R04 A-0419...");
		try {		
			Map<Long,Object> valoresMap = new HashMap<Long, Object>();
			List<SqlReporte0419> contenidoList = consultasCNBVManejador.consultarContenido04419(idPeriodo);
			List<SqlReporte0419> contenidoListCarteras = consultasCNBVManejador.consultarContenido04419A(idPeriodo);
			List<SqlReporte0419_7> contenidoVenta = consultasCNBVManejador.consultarContenido044191(idPeriodo);
			List<SqlReporte0419_6> contenidoFallidos = consultasCNBVManejador.consultarContenido044192(idPeriodo);
			List<SqlReporte0419_1> contenidoCalif = consultasCNBVManejador.consultarContenido044193(idPeriodo);
			List<SqlReporte0419> contenidoCancelacionN = consultasCNBVManejador.consultarContenido044194(idPeriodo);
			List<SqlReporte0419> contenidoCancelacionL = consultasCNBVManejador.consultarContenido044195(idPeriodo);
			//List<SqlReporte0419> contenidoCancelacionB = consultasCNBVManejador.consultarContenido044196(idPeriodo);
			//List<SqlReporte0419> contenidoCancelacionA = consultasCNBVManejador.consultarContenido044197(idPeriodo);
			List<SqlReporte0419> contenidoCancelacion = new ArrayList<SqlReporte0419>();
			SqlReporte0419F reservaAnterior = new SqlReporte0419F();
			SqlReporte0419I reservaActual = new SqlReporte0419I();
			SqlReporte0419F reservaAnteriorCon = new SqlReporte0419F();
			SqlReporte0419I reservaActualCon = new SqlReporte0419I();
			SqlReporte0419F reservaAnteriorCom = new SqlReporte0419F();
			SqlReporte0419I reservaActualCom = new SqlReporte0419I();			
			SqlReporte0419G reservaCeroCargo = new SqlReporte0419G(0L,"0");
			SqlReporte0419H reservaCeroAbono = new SqlReporte0419H(0L,"0");
			SqlReporte0419G reservaVentaTotal = new SqlReporte0419G();
			SqlReporte0419G reservaFallidosTotal = new SqlReporte0419G();
			SqlReporte0419G reservaCalCargoTotal = new SqlReporte0419G();
			SqlReporte0419H reservaCalAbonoTotal = new SqlReporte0419H();
			SqlReporte0419I reservaCancelacionTotal = new SqlReporte0419I();
			SqlReporte0419I reservaCancelacionTotalCon = new SqlReporte0419I();
			SqlReporte0419I reservaCancelacionTotalCom = new SqlReporte0419I();
			SqlReporte0419G reservaCargos = new SqlReporte0419G();
			SqlReporte0419H reservaAbonos = new SqlReporte0419H();
			SqlReporte0419I reservaOtrosAbonos = new SqlReporte0419I();
			SqlReporte0419I reservaOtrosCargos = new SqlReporte0419I();
//			SqlReporte0419F reservaAumentoAbonos = new SqlReporte0419F();
			BigDecimal importeReservaTot = new BigDecimal("0.0");
			BigDecimal importeReservaFallido = new BigDecimal("0.0");
			BigDecimal importeReservaFallidoCon = new BigDecimal("0.0");
			BigDecimal importeReservaFallidoCom = new BigDecimal("0.0");
			BigDecimal importeReservaLiquidacion = new BigDecimal("0.0");
			BigDecimal importeReservaCalCargo = new BigDecimal("0.0");
			BigDecimal importeReservaCalAbono = new BigDecimal("0.0");
			BigDecimal importeReservaCancelacion = new BigDecimal("0.0");
			BigDecimal importeReservaCancelacionCom = new BigDecimal("0.0");
			BigDecimal importeReservaCancelacionCon = new BigDecimal("0.0");
			BigDecimal importeReservaNuevos = new BigDecimal("0.0");
			BigDecimal importeReservaAumento = new BigDecimal("0.0");
			BigDecimal importeReservaAnulado = new BigDecimal("0.0");
			BigDecimal importeReservaAbono = new BigDecimal("0.0");
			//BigDecimal importeReservaAnuladoCon = new BigDecimal("0.0");
			//BigDecimal importeReservaAnuladoCom = new BigDecimal("0.0");
			
			MathContext mc = new MathContext(0);
			
			for(SqlReporte0419 reporte0419 : contenidoList){
				reservaAnterior.setIdTipoCartera(reporte0419.getIdTipoCartera());
				reservaAnterior.setReservaAnterior(reporte0419.getReservaAnterior());
				reservaActual.setIdTipoCartera(reporte0419.getIdTipoCartera());
				reservaActual.setReserva(reporte0419.getReserva());
			}
			
			if(!contenidoVenta.isEmpty()){
				
				for(SqlReporte0419_7 reporteFalta : contenidoVenta){
					if(reporteFalta.getIdTipoCartera().equals(1L)) {
						valoresMap.put(2234L, new SqlReporte0419G(0L,"0.0"));
						valoresMap.put(2235L, new SqlReporte0419G(0L,"0.0"));
						valoresMap.put(2250L, new SqlReporte0419G(0L,"0.0"));
					}else {
						valoresMap.put(2280L, new SqlReporte0419G(0L,"0.0"));
						valoresMap.put(2284L, new SqlReporte0419G(0L,"0.0"));
					}
				}				
				
				for(SqlReporte0419_7 reporte0419 : contenidoVenta){
					if(reporte0419.getIdTipoCartera().equals(1L)){
//						String valor = reporte0419.getReservaAnterior();
//						Long valora = Long.parseLong(valor) + 1L;
//						valor = valora.toString();
						valoresMap.put(2280L, new SqlReporte0419G(reporte0419.getIdTipoCartera(),reporte0419.getReservaAnterior()));
						valoresMap.put(2284L, new SqlReporte0419G(reporte0419.getIdTipoCartera(),reporte0419.getReservaAnterior()));
						importeReservaTot = importeReservaTot.add(new BigDecimal(reporte0419.getReservaAnterior()));
					}else{
						valoresMap.put(2234L, new SqlReporte0419G(reporte0419.getIdTipoCartera(),reporte0419.getReservaAnterior()));
						valoresMap.put(2235L, new SqlReporte0419G(reporte0419.getIdTipoCartera(),reporte0419.getReservaAnterior()));
						valoresMap.put(2250L, new SqlReporte0419G(reporte0419.getIdTipoCartera(),reporte0419.getReservaAnterior()));
						importeReservaTot = importeReservaTot.add(new BigDecimal(reporte0419.getReservaAnterior()));
					}
					importeReservaTot = importeReservaTot.setScale(0, RoundingMode.HALF_UP);
				}
			}else {
				valoresMap.put(2234L, new SqlReporte0419G(0L,"0.0"));
				valoresMap.put(2235L, new SqlReporte0419G(0L,"0.0"));
				valoresMap.put(2250L, new SqlReporte0419G(0L,"0.0"));
				valoresMap.put(2280L, new SqlReporte0419G(0L,"0.0"));
				valoresMap.put(2284L, new SqlReporte0419G(0L,"0.0"));
			}

			//importeReservaTot = importeReservaTot.abs();

			if(!contenidoFallidos.isEmpty()){
				for(SqlReporte0419_6 reporteFalta : contenidoFallidos){
					if(reporteFalta.getSqlReporteId().getIdTipoCartera().equals(1L) && (reporteFalta.getSqlReporteId().getEstatus().equals("58") || reporteFalta.getSqlReporteId().getEstatus().equals("24"))) {
						valoresMap.put(2102L, new SqlReporte0419G(0L,"0.0"));
						valoresMap.put(2103L, new SqlReporte0419G(0L,"0.0"));
						valoresMap.put(2118L, new SqlReporte0419G(0L,"0.0"));
					}else if(reporteFalta.getSqlReporteId().getIdTipoCartera().equals(2L) && (reporteFalta.getSqlReporteId().getEstatus().equals("58") || reporteFalta.getSqlReporteId().getEstatus().equals("24"))) {
						valoresMap.put(2148L, new SqlReporte0419G(0L,"0.0"));
						valoresMap.put(2152L, new SqlReporte0419G(0L,"0.0"));
					}
				}
				for(SqlReporte0419_6 reporte0419 : contenidoFallidos){
					if(reporte0419.getSqlReporteId().getIdTipoCartera().equals(1L) && (reporte0419.getSqlReporteId().getEstatus().equals("58") || reporte0419.getSqlReporteId().getEstatus().equals("24"))){
						importeReservaFallidoCon = importeReservaFallidoCon.add(new BigDecimal(reporte0419.getReserva()));
//						valoresMap.put(2148L, new SqlReporte0419G(reporte0419.getSqlReporteId().getIdTipoCartera(),reporte0419.getReserva()));
//						valoresMap.put(2152L, new SqlReporte0419G(reporte0419.getSqlReporteId().getIdTipoCartera(),reporte0419.getReserva()));
						valoresMap.put(2148L, new SqlReporte0419G(reporte0419.getSqlReporteId().getIdTipoCartera(),importeReservaFallidoCon.toString()));
						valoresMap.put(2152L, new SqlReporte0419G(reporte0419.getSqlReporteId().getIdTipoCartera(),importeReservaFallidoCon.toString()));
					}else if(reporte0419.getSqlReporteId().getIdTipoCartera().equals(2L) && (reporte0419.getSqlReporteId().getEstatus().equals("58") || reporte0419.getSqlReporteId().getEstatus().equals("24"))){
						importeReservaFallidoCom = importeReservaFallidoCom.add(new BigDecimal(reporte0419.getReserva()));
//						valoresMap.put(2102L, new SqlReporte0419G(reporte0419.getSqlReporteId().getIdTipoCartera(),reporte0419.getReserva()));
//						valoresMap.put(2103L, new SqlReporte0419G(reporte0419.getSqlReporteId().getIdTipoCartera(),reporte0419.getReserva()));
//						valoresMap.put(2118L, new SqlReporte0419G(reporte0419.getSqlReporteId().getIdTipoCartera(),reporte0419.getReserva()));
						valoresMap.put(2102L, new SqlReporte0419G(reporte0419.getSqlReporteId().getIdTipoCartera(),importeReservaFallidoCom.toString()));
						valoresMap.put(2103L, new SqlReporte0419G(reporte0419.getSqlReporteId().getIdTipoCartera(),importeReservaFallidoCom.toString()));
						valoresMap.put(2118L, new SqlReporte0419G(reporte0419.getSqlReporteId().getIdTipoCartera(),importeReservaFallidoCom.toString()));
					}
				}
			}else {
				valoresMap.put(2148L, new SqlReporte0419G(0L,"0.0"));
				valoresMap.put(2152L, new SqlReporte0419G(0L,"0.0"));
				valoresMap.put(2102L, new SqlReporte0419G(0L,"0.0"));
				valoresMap.put(2103L, new SqlReporte0419G(0L,"0.0"));
				valoresMap.put(2118L, new SqlReporte0419G(0L,"0.0"));
			}

			importeReservaFallido = importeReservaFallido.add(importeReservaFallidoCom).add(importeReservaFallidoCon);
			importeReservaFallido = importeReservaFallido.setScale(0, RoundingMode.HALF_UP);
//			importeReservaAnulado = importeReservaAnulado.add(importeReservaAnuladoCom).add(importeReservaAnuladoCon);
			
			if(!contenidoCalif.isEmpty()){
				
				for(SqlReporte0419_1 reporteMejoroFalta : contenidoCalif) {
					if(reporteMejoroFalta.getSqlReporteId().getIdTipoCartera().equals(1L) && reporteMejoroFalta.getSqlReporteId().getDiferencia().equals("MEJORO")) {
						valoresMap.put(2364L, new SqlReporte0419G(0L,"0.0"));
						valoresMap.put(2365L, new SqlReporte0419G(0L,"0.0"));
						valoresMap.put(2380L, new SqlReporte0419G(0L,"0.0"));
					}else if(reporteMejoroFalta.getSqlReporteId().getIdTipoCartera().equals(2L) && reporteMejoroFalta.getSqlReporteId().getDiferencia().equals("MEJORO")) {
						valoresMap.put(2410L, new SqlReporte0419G(0L,"0.0"));
						valoresMap.put(2414L, new SqlReporte0419G(0L,"0.0"));
					}
				}
				
				for(SqlReporte0419_1 reporte0419 : contenidoCalif){
					if(reporte0419.getSqlReporteId().getIdTipoCartera().equals(1L) && reporte0419.getSqlReporteId().getDiferencia().equals("MEJORO")){
						valoresMap.put(2410L, new SqlReporte0419G(reporte0419.getSqlReporteId().getIdTipoCartera(),reporte0419.getReserva()));
						valoresMap.put(2414L, new SqlReporte0419G(reporte0419.getSqlReporteId().getIdTipoCartera(),reporte0419.getReserva()));
						importeReservaCalCargo = importeReservaCalCargo.add(new BigDecimal(reporte0419.getReserva()).abs());
						importeReservaCalCargo = importeReservaCalCargo.setScale(0, RoundingMode.HALF_UP);
					}else if(reporte0419.getSqlReporteId().getIdTipoCartera().equals(2L) && reporte0419.getSqlReporteId().getDiferencia().equals("MEJORO")){
						valoresMap.put(2364L, new SqlReporte0419G(reporte0419.getSqlReporteId().getIdTipoCartera(),reporte0419.getReserva()));
						valoresMap.put(2365L, new SqlReporte0419G(reporte0419.getSqlReporteId().getIdTipoCartera(),reporte0419.getReserva()));
						valoresMap.put(2380L, new SqlReporte0419G(reporte0419.getSqlReporteId().getIdTipoCartera(),reporte0419.getReserva()));
						importeReservaCalCargo = importeReservaCalCargo.add(new BigDecimal(reporte0419.getReserva()).abs());
						importeReservaCalCargo = importeReservaCalCargo.setScale(0, RoundingMode.HALF_UP);
					}
					//importeReservaCalCargo = importeReservaCalCargo.add(new BigDecimal(reporte0419.getReserva()));
				}
			}else {
				valoresMap.put(2364L, new SqlReporte0419G(0L,"0.0"));
				valoresMap.put(2365L, new SqlReporte0419G(0L,"0.0"));
				valoresMap.put(2380L, new SqlReporte0419G(0L,"0.0"));
				valoresMap.put(2410L, new SqlReporte0419G(0L,"0.0"));
				valoresMap.put(2414L, new SqlReporte0419G(0L,"0.0"));
			}
			
			if(!contenidoCalif.isEmpty()){
				
				for(SqlReporte0419_1 reporteEmpeoroFalta : contenidoCalif) {
					if(reporteEmpeoroFalta.getSqlReporteId().getIdTipoCartera().equals(1L) && reporteEmpeoroFalta.getSqlReporteId().getDiferencia().equals("EMPEORO")) {
						valoresMap.put(2562L, new SqlReporte0419G(0L,"0.0"));
						valoresMap.put(2563L, new SqlReporte0419G(0L,"0.0"));
						valoresMap.put(2578L, new SqlReporte0419G(0L,"0.0"));
					}else if(reporteEmpeoroFalta.getSqlReporteId().getIdTipoCartera().equals(2L) && reporteEmpeoroFalta.getSqlReporteId().getDiferencia().equals("EMPEORO")) {
						valoresMap.put(2608L, new SqlReporte0419G(0L,"0.0"));
						valoresMap.put(2612L, new SqlReporte0419G(0L,"0.0"));
					}					
				}
				
				for(SqlReporte0419_1 reporte0419 : contenidoCalif){
					if(reporte0419.getSqlReporteId().getIdTipoCartera().equals(1L) && reporte0419.getSqlReporteId().getDiferencia().equals("EMPEORO")){
						valoresMap.put(2608L, new SqlReporte0419H(reporte0419.getSqlReporteId().getIdTipoCartera(),new BigDecimal(reporte0419.getReserva()).toString()));
						valoresMap.put(2612L, new SqlReporte0419H(reporte0419.getSqlReporteId().getIdTipoCartera(),new BigDecimal(reporte0419.getReserva()).toString()));
						importeReservaCalAbono = importeReservaCalAbono.add(new BigDecimal(reporte0419.getReserva()));
						importeReservaCalAbono = importeReservaCalAbono.setScale(0, RoundingMode.HALF_UP);
					}else if(reporte0419.getSqlReporteId().getIdTipoCartera().equals(2L) && reporte0419.getSqlReporteId().getDiferencia().equals("EMPEORO")){
						valoresMap.put(2562L, new SqlReporte0419H(reporte0419.getSqlReporteId().getIdTipoCartera(),new BigDecimal(reporte0419.getReserva()).toString()));
						valoresMap.put(2563L, new SqlReporte0419H(reporte0419.getSqlReporteId().getIdTipoCartera(),new BigDecimal(reporte0419.getReserva()).toString()));
						valoresMap.put(2578L, new SqlReporte0419H(reporte0419.getSqlReporteId().getIdTipoCartera(),new BigDecimal(reporte0419.getReserva()).toString()));
						importeReservaCalAbono = importeReservaCalAbono.add(new BigDecimal(reporte0419.getReserva()));
						importeReservaCalAbono = importeReservaCalAbono.setScale(0, RoundingMode.HALF_UP);
					}
					//importeReservaCalAbono = importeReservaCalAbono.multiply(new BigDecimal(-1));
				}
			}else {
				valoresMap.put(2562L, new SqlReporte0419G(0L,"0.0"));
				valoresMap.put(2563L, new SqlReporte0419G(0L,"0.0"));
				valoresMap.put(2578L, new SqlReporte0419G(0L,"0.0"));
				valoresMap.put(2608L, new SqlReporte0419G(0L,"0.0"));
				valoresMap.put(2612L, new SqlReporte0419G(0L,"0.0"));
			}
			
			if(!contenidoCancelacionL.isEmpty()) {
				for (SqlReporte0419 reporte0419 : contenidoCancelacionL) {
					importeReservaLiquidacion = importeReservaLiquidacion.add(new BigDecimal(reporte0419.getReserva()).abs());
				}
				importeReservaLiquidacion = importeReservaLiquidacion.setScale(0, RoundingMode.HALF_UP);
				valoresMap.put(2166L,new SqlReporte0419G(3L,importeReservaLiquidacion.toString()));
			}else {
				valoresMap.put(2166L,new SqlReporte0419G(3L,importeReservaLiquidacion.toString()));
			}
			
			contenidoCancelacion.addAll(contenidoCancelacionN);
			contenidoCancelacion.addAll(contenidoCancelacionL);
			//contenidoCancelacion.addAll(contenidoCancelacionB);
			
			if(!contenidoCancelacion.isEmpty()){
				for(SqlReporte0419 reporte : contenidoCancelacion){
					if(reporte.getIdTipoCartera().equals(1L)){
						importeReservaCancelacionCon = importeReservaCancelacionCon.add(new BigDecimal(reporte.getReserva()));
					}
					else if(reporte.getIdTipoCartera().equals(2L)){
						importeReservaCancelacionCom = importeReservaCancelacionCom.add(new BigDecimal(reporte.getReserva()));
					}
				}
			}
			
			if(!contenidoCancelacionN.isEmpty()){
				for(SqlReporte0419 reporte : contenidoCancelacionN){
					importeReservaNuevos = importeReservaNuevos.add(new BigDecimal(reporte.getReserva()));
				}
				importeReservaNuevos = importeReservaNuevos.multiply(new BigDecimal(-1));
				//importeReservaNuevos = importeReservaNuevos.add(new BigDecimal(-676988));
				//valoresMap.put(2757L,new SqlReporte0419H(3L,importeReservaNuevos.toString()));
			}
			
//			if(!contenidoCancelacionA.isEmpty()){
//				for(SqlReporte0419 reporte : contenidoCancelacionA){
//					importeReservaAumento = importeReservaAumento.add(new BigDecimal(reporte.getReserva()));
//				}
//			}
			
			if(!importeReservaCancelacionCon.equals("0.0")){
				reservaCancelacionTotalCon.setIdTipoCartera(1L);
				reservaCancelacionTotalCon.setReserva(importeReservaCancelacionCon.toString());
				//valoresMap.put(150L,reservaCancelacionTotalCon);
				//valoresMap.put(151L,reservaCancelacionTotalCon);
			}
			
			if(!importeReservaCancelacionCom.equals("0.0")){
				reservaCancelacionTotalCom.setIdTipoCartera(2L);
				reservaCancelacionTotalCom.setReserva(importeReservaCancelacionCom.toString());
				//valoresMap.put(125L,reservaCancelacionTotalCom);
				//valoresMap.put(191L,reservaCancelacionTotalCom);
				//valoresMap.put(126L,reservaCancelacionTotalCom);
			}
			
			importeReservaCancelacion = importeReservaCancelacion.add(importeReservaCancelacionCom);
			importeReservaCancelacion = importeReservaCancelacion.add(importeReservaCancelacionCon);
			
			//Saldo Inicial/Final Comercial y Consumo
			for (SqlReporte0419 sqlReporte0419 : contenidoListCarteras) {
				if(sqlReporte0419.getIdTipoCartera().equals(1L)) {
					reservaAnteriorCon.setIdTipoCartera(sqlReporte0419.getIdTipoCartera());
					reservaAnteriorCon.setReservaAnterior(sqlReporte0419.getReservaAnterior());
					reservaActualCon.setIdTipoCartera(sqlReporte0419.getIdTipoCartera());
					reservaActualCon.setReserva(sqlReporte0419.getReserva());					
					valoresMap.put(2085L, reservaAnteriorCon);
					valoresMap.put(2089L, reservaAnteriorCon);
					valoresMap.put(2763L, reservaActualCon);
					valoresMap.put(2767L, reservaActualCon);//Cambiar en BD a 2767					
				}else if (sqlReporte0419.getIdTipoCartera().equals(2L)){
					//Long mod = Long.parseLong(sqlReporte0419.getReservaAnterior()) + 1L; 
					reservaAnteriorCom.setIdTipoCartera(sqlReporte0419.getIdTipoCartera());
					reservaAnteriorCom.setReservaAnterior(sqlReporte0419.getReservaAnterior());
					//reservaAnteriorCom.setReservaAnterior(mod.toString());
					reservaActualCom.setIdTipoCartera(sqlReporte0419.getIdTipoCartera());
					reservaActualCom.setReserva(sqlReporte0419.getReserva());					
					valoresMap.put(2081L, reservaAnteriorCom);
					valoresMap.put(2082L, reservaAnteriorCom);
					valoresMap.put(2759L, reservaActualCom);
					valoresMap.put(2760L, reservaActualCom);						
				}
			}
			
			//Validación Totales Reserva Anterior y Actual
			int resAntCon = Integer.parseInt(reservaAnteriorCon.getReservaAnterior());
			int resActCon = Integer.parseInt(reservaActualCon.getReserva());
			int resAntCom = Integer.parseInt(reservaAnteriorCom.getReservaAnterior());
			int resActCom = Integer.parseInt(reservaActualCom.getReserva());
			
			int resAntTot =  resAntCon + resAntCom;
			int resActTot =  resActCon + resActCom;
			
			float reservaAnteriorTotF = Float.parseFloat(reservaAnterior.getReservaAnterior());
			float reservaActualTotF = Float.parseFloat(reservaActual.getReserva());
			
			int reservaAnteriorTot = Math.round(reservaAnteriorTotF);
			int reservaActualTot = Math.round(reservaActualTotF);

			if(resAntTot != reservaAnteriorTot) {
				reservaAnterior.setReservaAnterior(String.valueOf(resAntTot));
			}
			if(resActTot != reservaActualTot) {
				reservaActual.setReserva(String.valueOf(resActTot));
			}			
			
			reservaAnterior.setReservaAnterior(String.valueOf(resAntTot));
			reservaActual.setReserva(String.valueOf(resActTot));
			
			//Saldo inicial y final
			valoresMap.put(2080L, reservaAnterior);
			valoresMap.put(2758L, reservaActual);
			
			//CARGOS
			reservaCargos.setIdTipoCartera(3L);
			reservaCargos.setReservaCargos(importeReservaFallido.add(importeReservaTot).add(importeReservaCalCargo).add(importeReservaLiquidacion).toString());
			//reservaCargos.setReserva(importeReservaFallido.add(importeReservaTot).add(importeReservaCalCargo).add(importeReservaCancelacion).add(importeReservaAnulado).toString());
			valoresMap.put(2100L, reservaCargos);
			
			//Venta de Cartera
			reservaVentaTotal.setIdTipoCartera(3L);
			reservaVentaTotal.setReservaCargos(importeReservaTot.toString());
			valoresMap.put(2233L, reservaVentaTotal);
			
			//Cambio Estatus a Fallidos
			reservaFallidosTotal.setIdTipoCartera(3L);
			reservaFallidosTotal.setReservaCargos(importeReservaFallido.toString());
			valoresMap.put(2101L, reservaFallidosTotal);
			
			//Cancelacion de estimaciones por calificaci�n (CARGOS)
			reservaCalCargoTotal.setIdTipoCartera(3L);
			reservaCalCargoTotal.setReservaCargos(importeReservaCalCargo.toString());
			valoresMap.put(2363L, reservaCalCargoTotal);
			
			//Cancelaci�n de estimaciones por cobro de cartera
			reservaCancelacionTotal.setIdTipoCartera(3L);
			reservaCancelacionTotal.setReserva(importeReservaCancelacion.toString());
			//valoresMap.put(170L,reservaCancelacionTotal);

			//Liquidados
			reservaOtrosCargos.setIdTipoCartera(3L);
			reservaOtrosCargos.setReserva(importeReservaAnulado.toString());
			//valoresMap.put(172L, reservaOtrosCargos);
			
			importeReservaAbono = new BigDecimal(reservaActual.getReserva()).subtract(new BigDecimal(reservaCargos.getReservaCargos())).subtract(new BigDecimal(reservaAnterior.getReservaAnterior()));
			reservaAbonos.setReservaAbonos(importeReservaAbono.toString());
			importeReservaNuevos = importeReservaAbono.subtract(importeReservaCalAbono); 
			
			valoresMap.put(2757L,new SqlReporte0419H(3L,importeReservaNuevos.toString()));
			
			//ABONOS
			reservaAbonos.setIdTipoCartera(3L);
			//reservaAbonos.setReservaAbonos(importeReservaCalAbono.add(importeReservaNuevos).toString());
			//reservaAbonos.setReserva(importeReservaCalAbono.add(importeReservaNuevos).add(importeReservaAumento.abs()).multiply(new BigDecimal(-1)).toString());
			valoresMap.put(2560L, reservaAbonos);
			
			//Creaci�n de estimaciones por calificaci�n (ABONOS)
			reservaCalAbonoTotal.setIdTipoCartera(3L);
			reservaCalAbonoTotal.setReservaAbonos(importeReservaCalAbono.toString());
			valoresMap.put(2561L, reservaCalAbonoTotal);
			
			//Valores a cero
			valoresMap.put(2167L, reservaCeroCargo);
			valoresMap.put(2168L, reservaCeroCargo);
			valoresMap.put(2169L, reservaCeroCargo);
			valoresMap.put(2184L, reservaCeroCargo);
			valoresMap.put(2214L, reservaCeroCargo);
			valoresMap.put(2218L, reservaCeroCargo);
			valoresMap.put(2232L, reservaCeroCargo);
			valoresMap.put(2298L, reservaCeroCargo);
			valoresMap.put(2299L, reservaCeroCargo);
			valoresMap.put(2300L, reservaCeroCargo);
			valoresMap.put(2315L, reservaCeroCargo);
			valoresMap.put(2345L, reservaCeroCargo);
			valoresMap.put(2349L, reservaCeroCargo);
			valoresMap.put(2559L, reservaCeroCargo);
			valoresMap.put(2626L, reservaCeroAbono);
			valoresMap.put(2627L, reservaCeroAbono);
			valoresMap.put(2628L, reservaCeroAbono);
			valoresMap.put(2643L, reservaCeroAbono);
			valoresMap.put(2673L, reservaCeroAbono);
			valoresMap.put(2677L, reservaCeroAbono);			
			
			
			//Otros Abonos
			reservaOtrosAbonos.setIdTipoCartera(3L);
			reservaOtrosAbonos.setReserva(importeReservaNuevos.add(importeReservaAumento.abs()).toString());
			//valoresMap.put(178L, reservaOtrosAbonos);
			
			return generarLayout(419L, valoresMap);
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","al generar contenido de reporte R04 A-0419");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.cnbv_r04.RptCNBVService#generarContenido04420(java.lang.Long)
	 */
	@Override
	public List<RptCNBV> generarContenido04420(Long idPeriodo) throws FinanMadridException {
		log.debug("Generar contenido de reporte R04 A-0420...");
		try {
		
			Map<Long,Object> valoresMap = new HashMap<Long, Object>();
			
			//SALDO INICIAL
			List<SqlReporte420424SiE3> contenidoListSi = new ArrayList<SqlReporte420424SiE3>();
			contenidoListSi = consultasCNBVManejador.consultarContenido04420Si(idPeriodo - 1L,3L);
			
			//SALDOS ENTRADA
			//TRASPASO ETAPA 1 A ETAPA 3
			List<SqlReporte420424SEntE1E3> contenidoListE1E3 = new ArrayList<SqlReporte420424SEntE1E3>();
			contenidoListE1E3 = consultasCNBVManejador.consultarContenido04420SE1E3(idPeriodo);
			
			//TRASPASO ETAPA 2 a ETAPA 3
			List<SqlReporte420424SEntE2E3> contenidoListE2E3 = new ArrayList<SqlReporte420424SEntE2E3>();
			contenidoListE2E3 = consultasCNBVManejador.consultarContenido04420SE2E3(idPeriodo);
			
			//INTERESES DEVENGADOS DE LOS QUE PASARON A ETAPA 3
			List<SqlReporte420424SEntIntE3> contenidoListIntE3 = new ArrayList<SqlReporte420424SEntIntE3>();
			contenidoListIntE3 = consultasCNBVManejador.consultarContenido04420SEntIntE3(idPeriodo);
			
			//SALDOS SALIDA
			//LIQUIDACIONES
			List<SqlReporte420424SSalLiqE3> contenidoListLiqE3 = new ArrayList<SqlReporte420424SSalLiqE3>();
			contenidoListLiqE3 = consultasCNBVManejador.consultarContenido04420SSalLiqE3(idPeriodo);
			
			//FALLIDOS
			List<SqlReporte420424SSalFallE3> contenidoListFallE3 = new ArrayList<SqlReporte420424SSalFallE3>();
			contenidoListFallE3 = consultasCNBVManejador.consultarContenido04420SSalFallE3(idPeriodo);
			
			//VENTA DE CARTERA
			List<SqlReporte420424SSalVenE3> contenidoListVenE3 = new ArrayList<SqlReporte420424SSalVenE3>();
			contenidoListVenE3 = consultasCNBVManejador.consultarContenido04420SSalVenE3(idPeriodo);
			
			//TRASPASO ETAPA 3 A ETAPA 1
			List<SqlReporte420424SSalE3E1> contenidoListE3E1 = new ArrayList<SqlReporte420424SSalE3E1>();
			contenidoListE3E1 = consultasCNBVManejador.consultarContenido04420SSalE3E1(idPeriodo);
			
			//TRASPASO ETAPA 3 A ETAPA 2
			List<SqlReporte420424SSalE3E2> contenidoListE3E2 = new ArrayList<SqlReporte420424SSalE3E2>();
			contenidoListE3E2 = consultasCNBVManejador.consultarContenido04420SSalE3E2(idPeriodo);
			
			//SALDO FINAL
			List<SqlReporte420424SfE3> contenidoListSf = new ArrayList<SqlReporte420424SfE3>();
			contenidoListSf = consultasCNBVManejador.consultarContenido04420Sf(idPeriodo,3L);
			
			Integer importeSaldosInteresE3 = new Integer(0);
			Integer importeSaldosInteresE3Con = new Integer(0);
			Integer importeSaldosInteresE3Com = new Integer(0);
			Integer importeSaldosLiqE3 = new Integer(0);
			Integer importeSaldosLiqE3Con = new Integer(0);
			Integer importeSaldosLiqE3Com = new Integer(0);
			Integer importeSaldosFallE3 = new Integer(0);
			Integer importeSaldosFallE3Con = new Integer(0);
			Integer importeSaldosFallE3Com = new Integer(0);	
			Integer importeSaldosVenE3 = new Integer(0);
			Integer importeSaldosVenE3Com = new Integer(0);
			Integer importeSaldosVenE3Con = new Integer(0);			
			Integer importeSaldosE1E3 = new Integer(0);
			Integer importeSaldosE2E3 = new Integer(0);
			Integer importeSaldosE3E1 = new Integer(0);
			Integer importeSaldosE3E2 = new Integer(0);			
			Integer importeSaldosEntradas = new Integer(0);
			Integer importeSaldosSalidas = new Integer(0);
			Integer importeSaldosTotLiq = new Integer(0);
			
			SqlReporte420424E saldoCeroEntrada = new SqlReporte420424E(0L,0);
			SqlReporte420424S saldoCeroSalida = new SqlReporte420424S(0L,0);
			
			//SALDO INICIAL ETAPA 3
			for (SqlReporte420424SiE3 sqlReporteSaldoInicial : contenidoListSi) {
				if(sqlReporteSaldoInicial.getIdTipoCartera().equals(3L)) {
					valoresMap.put(2778L, sqlReporteSaldoInicial);
				}else if (sqlReporteSaldoInicial.getIdTipoCartera().equals(2L)) {
					valoresMap.put(2779L, sqlReporteSaldoInicial);
					valoresMap.put(2780L, sqlReporteSaldoInicial);
					valoresMap.put(2795L, sqlReporteSaldoInicial);
				}else if (sqlReporteSaldoInicial.getIdTipoCartera().equals(1L)) {
					valoresMap.put(2825L, sqlReporteSaldoInicial);
					valoresMap.put(2829L, sqlReporteSaldoInicial);
				}
			}
			
			//SALDOS ENTRADA ETAPA 3
			for (SqlReporte420424SEntE1E3 sqlReporteSaldoEntE1E3 : contenidoListE1E3) {
				if(sqlReporteSaldoEntE1E3.getIdTipoCartera().equals(3L)) {
					valoresMap.put(2907L, sqlReporteSaldoEntE1E3);
					importeSaldosE1E3 = sqlReporteSaldoEntE1E3.getSaldoEntradas();
				}else if (sqlReporteSaldoEntE1E3.getIdTipoCartera().equals(2L)) {
					valoresMap.put(2908L, sqlReporteSaldoEntE1E3);
					valoresMap.put(2909L, sqlReporteSaldoEntE1E3);
					valoresMap.put(2924L, sqlReporteSaldoEntE1E3);
				}else if (sqlReporteSaldoEntE1E3.getIdTipoCartera().equals(1L)) {
					valoresMap.put(2954L, sqlReporteSaldoEntE1E3);
					valoresMap.put(2958L, sqlReporteSaldoEntE1E3);
				}
			}
			
			for (SqlReporte420424SEntE2E3 sqlReporteSaldoEntE2E3 : contenidoListE2E3) {
				if(sqlReporteSaldoEntE2E3.getIdTipoCartera().equals(3L)) {
					valoresMap.put(2971L, sqlReporteSaldoEntE2E3);
					importeSaldosE2E3 = sqlReporteSaldoEntE2E3.getSaldoEntradas();
				}else if (sqlReporteSaldoEntE2E3.getIdTipoCartera().equals(2L)) {
					valoresMap.put(2972L, sqlReporteSaldoEntE2E3);
					valoresMap.put(2973L, sqlReporteSaldoEntE2E3);
					valoresMap.put(2988L, sqlReporteSaldoEntE2E3);
				}else if (sqlReporteSaldoEntE2E3.getIdTipoCartera().equals(1L)) {
					valoresMap.put(3018L, sqlReporteSaldoEntE2E3);
					valoresMap.put(3022L, sqlReporteSaldoEntE2E3);
				}
			}
			
			if(!contenidoListIntE3.isEmpty()) {
				for (SqlReporte420424SEntIntE3 sqlReporteValida : contenidoListIntE3) {
					if(sqlReporteValida.getIdTipoCartera().equals(1L) && contenidoListIntE3.size() == 1) {
						valoresMap.put(3107L, new SqlReporte420424SEntIntE3(0L,0));
						valoresMap.put(3108L, new SqlReporte420424SEntIntE3(0L,0));
						valoresMap.put(3123L, new SqlReporte420424SEntIntE3(0L,0));						
					}else if (sqlReporteValida.getIdTipoCartera().equals(2L) && contenidoListIntE3.size() == 1) {
						valoresMap.put(3153L, new SqlReporte420424SEntIntE3(0L,0));
						valoresMap.put(3157L, new SqlReporte420424SEntIntE3(0L,0));
					}
				}
				for (SqlReporte420424SEntIntE3 sqlReporteSaldoEntIntE3 : contenidoListIntE3) {
					if(sqlReporteSaldoEntIntE3.getIdTipoCartera().equals(2L)) {
						valoresMap.put(3107L, sqlReporteSaldoEntIntE3);
						valoresMap.put(3108L, sqlReporteSaldoEntIntE3);
						valoresMap.put(3123L, sqlReporteSaldoEntIntE3);
						importeSaldosInteresE3Com = sqlReporteSaldoEntIntE3.getSaldoEntradas();
					}else if (sqlReporteSaldoEntIntE3.getIdTipoCartera().equals(1L)) {
						valoresMap.put(3153L, sqlReporteSaldoEntIntE3);
						valoresMap.put(3157L, sqlReporteSaldoEntIntE3);
						importeSaldosInteresE3Con = sqlReporteSaldoEntIntE3.getSaldoEntradas();
					}
				}				
			}else {
				valoresMap.put(3107L, new SqlReporte420424SEntIntE3(0L,0));
				valoresMap.put(3108L, new SqlReporte420424SEntIntE3(0L,0));
				valoresMap.put(3123L, new SqlReporte420424SEntIntE3(0L,0));
				valoresMap.put(3153L, new SqlReporte420424SEntIntE3(0L,0));
				valoresMap.put(3157L, new SqlReporte420424SEntIntE3(0L,0));
			}
			
			importeSaldosInteresE3 = importeSaldosInteresE3Com + importeSaldosInteresE3Con;
			valoresMap.put(3106L, new SqlReporte420424SEntIntE3(3L,importeSaldosInteresE3));
			
			importeSaldosEntradas = importeSaldosInteresE3 + importeSaldosE1E3 + importeSaldosE2E3;
			valoresMap.put(2842L, new SqlReporte420424SEntIntE3(0L,importeSaldosEntradas));
			
			//SALDOS SALIDAS ETAPA 3
			for (SqlReporte420424SSalE3E1 sqlReporteSaldoSalE3E1 : contenidoListE3E1) {
				if(sqlReporteSaldoSalE3E1.getIdTipoCartera().equals(3L)) {
					valoresMap.put(3748L, sqlReporteSaldoSalE3E1);
					importeSaldosE3E1 = sqlReporteSaldoSalE3E1.getSaldoSalidas();
				}else if (sqlReporteSaldoSalE3E1.getIdTipoCartera().equals(2L)) {
					valoresMap.put(3749L, sqlReporteSaldoSalE3E1);
					valoresMap.put(3750L, sqlReporteSaldoSalE3E1);
					valoresMap.put(3765L, sqlReporteSaldoSalE3E1);
				}else if (sqlReporteSaldoSalE3E1.getIdTipoCartera().equals(1L)) {
					valoresMap.put(3795L, sqlReporteSaldoSalE3E1);
					valoresMap.put(3799L, sqlReporteSaldoSalE3E1);
				}
			}
			
			for (SqlReporte420424SSalE3E2 sqlReporteSaldoSalE3E2 : contenidoListE3E2) {
				if(sqlReporteSaldoSalE3E2.getIdTipoCartera().equals(3L)) {
					valoresMap.put(3812L, sqlReporteSaldoSalE3E2);
					importeSaldosE3E2 = sqlReporteSaldoSalE3E2.getSaldoSalidas();
				}else if (sqlReporteSaldoSalE3E2.getIdTipoCartera().equals(2L)) {
					valoresMap.put(3813L, sqlReporteSaldoSalE3E2);
					valoresMap.put(3814L, sqlReporteSaldoSalE3E2);
					valoresMap.put(3829L, sqlReporteSaldoSalE3E2);
				}else if (sqlReporteSaldoSalE3E2.getIdTipoCartera().equals(1L)) {
					valoresMap.put(3859L, sqlReporteSaldoSalE3E2);
					valoresMap.put(3863L, sqlReporteSaldoSalE3E2);
				}
			}
			
			if(!contenidoListLiqE3.isEmpty()) {
				for (SqlReporte420424SSalLiqE3 sqlReporteValida : contenidoListLiqE3) {
					if(sqlReporteValida.getIdTipoCartera().equals(1L) && contenidoListLiqE3.size() == 1) {
						valoresMap.put(3365L, new SqlReporte420424SSalLiqE3(0L,0));
						valoresMap.put(3366L, new SqlReporte420424SSalLiqE3(0L,0));
						valoresMap.put(3381L, new SqlReporte420424SSalLiqE3(0L,0));						
					}else if (sqlReporteValida.getIdTipoCartera().equals(2L) && contenidoListLiqE3.size() == 1) {
						valoresMap.put(3411L, new SqlReporte420424SSalLiqE3(0L,0));
						valoresMap.put(3415L, new SqlReporte420424SSalLiqE3(0L,0));
					}
				}
				for (SqlReporte420424SSalLiqE3 sqlReporteSaldoSalLiqE3 : contenidoListLiqE3) {
					if(sqlReporteSaldoSalLiqE3.getIdTipoCartera().equals(2L)) {
						valoresMap.put(3365L, sqlReporteSaldoSalLiqE3);
						valoresMap.put(3366L, sqlReporteSaldoSalLiqE3);
						valoresMap.put(3381L, sqlReporteSaldoSalLiqE3);
						importeSaldosLiqE3Com = sqlReporteSaldoSalLiqE3.getSaldoSalidas();
					}else if (sqlReporteSaldoSalLiqE3.getIdTipoCartera().equals(1L)) {
						valoresMap.put(3411L, sqlReporteSaldoSalLiqE3);
						valoresMap.put(3415L, sqlReporteSaldoSalLiqE3);
						importeSaldosLiqE3Con = sqlReporteSaldoSalLiqE3.getSaldoSalidas();
					}
				}				
			}else {
				valoresMap.put(3365L, new SqlReporte420424SSalLiqE3(0L,0));
				valoresMap.put(3366L, new SqlReporte420424SSalLiqE3(0L,0));
				valoresMap.put(3381L, new SqlReporte420424SSalLiqE3(0L,0));
				valoresMap.put(3411L, new SqlReporte420424SSalLiqE3(0L,0));
				valoresMap.put(3415L, new SqlReporte420424SSalLiqE3(0L,0));
			}
			
			if(!contenidoListFallE3.isEmpty()) {
				for (SqlReporte420424SSalFallE3 sqlReporteValida : contenidoListFallE3) {
					if(sqlReporteValida.getIdTipoCartera().equals(1L) && contenidoListFallE3.size() == 1) {
						valoresMap.put(3557L, new SqlReporte420424SSalFallE3(0L,0));
						valoresMap.put(3558L, new SqlReporte420424SSalFallE3(0L,0));
						valoresMap.put(3573L, new SqlReporte420424SSalFallE3(0L,0));						
					}else if (sqlReporteValida.getIdTipoCartera().equals(2L) && contenidoListFallE3.size() == 1) {
						valoresMap.put(3603L, new SqlReporte420424SSalFallE3(0L,0));
						valoresMap.put(3607L, new SqlReporte420424SSalFallE3(0L,0));
					}
				}
				for (SqlReporte420424SSalFallE3 sqlReporteSaldoSalFallE3 : contenidoListFallE3) {
					if(sqlReporteSaldoSalFallE3.getIdTipoCartera().equals(2L)) {
						valoresMap.put(3557L, sqlReporteSaldoSalFallE3);
						valoresMap.put(3558L, sqlReporteSaldoSalFallE3);
						valoresMap.put(3573L, sqlReporteSaldoSalFallE3);
						importeSaldosFallE3Com = sqlReporteSaldoSalFallE3.getSaldoSalidas();
					}else if (sqlReporteSaldoSalFallE3.getIdTipoCartera().equals(1L)) {
						valoresMap.put(3603L, sqlReporteSaldoSalFallE3);
						valoresMap.put(3607L, sqlReporteSaldoSalFallE3);
						importeSaldosFallE3Con = sqlReporteSaldoSalFallE3.getSaldoSalidas();
					}
				}				
			}else {
				valoresMap.put(3557L, new SqlReporte420424SSalFallE3(0L,0));
				valoresMap.put(3558L, new SqlReporte420424SSalFallE3(0L,0));
				valoresMap.put(3573L, new SqlReporte420424SSalFallE3(0L,0));
				valoresMap.put(3603L, new SqlReporte420424SSalFallE3(0L,0));
				valoresMap.put(3607L, new SqlReporte420424SSalFallE3(0L,0));
			}	
			
			
			if(!contenidoListVenE3.isEmpty()) {
				for (SqlReporte420424SSalVenE3 sqlReporteValida : contenidoListVenE3) {
					if(sqlReporteValida.getIdTipoCartera().equals(1L) && contenidoListVenE3.size() == 1) {
						valoresMap.put(3685L, new SqlReporte420424SSalVenE3(0L,0));
						valoresMap.put(3686L, new SqlReporte420424SSalVenE3(0L,0));
						valoresMap.put(3701L, new SqlReporte420424SSalVenE3(0L,0));						
					}else if (sqlReporteValida.getIdTipoCartera().equals(2L) && contenidoListVenE3.size() == 1) {
						valoresMap.put(3731L, new SqlReporte420424SSalVenE3(0L,0));
						valoresMap.put(3735L, new SqlReporte420424SSalVenE3(0L,0));
					}
				}
				for (SqlReporte420424SSalVenE3 sqlReporteSaldoSalVenE3 : contenidoListVenE3) {
					if(sqlReporteSaldoSalVenE3.getIdTipoCartera().equals(2L)) {
						valoresMap.put(3685L, sqlReporteSaldoSalVenE3);
						valoresMap.put(3686L, sqlReporteSaldoSalVenE3);
						valoresMap.put(3701L, sqlReporteSaldoSalVenE3);
						importeSaldosVenE3Com = sqlReporteSaldoSalVenE3.getSaldoSalidas();
					}else if (sqlReporteSaldoSalVenE3.getIdTipoCartera().equals(1L)) {
						valoresMap.put(3731L, sqlReporteSaldoSalVenE3);
						valoresMap.put(3735L, sqlReporteSaldoSalVenE3);
						importeSaldosVenE3Con = sqlReporteSaldoSalVenE3.getSaldoSalidas();
					}
				}				
			}else {
				valoresMap.put(3685L, new SqlReporte420424SSalVenE3(0L,0));
				valoresMap.put(3686L, new SqlReporte420424SSalVenE3(0L,0));
				valoresMap.put(3701L, new SqlReporte420424SSalVenE3(0L,0));
				valoresMap.put(3731L, new SqlReporte420424SSalVenE3(0L,0));
				valoresMap.put(3735L, new SqlReporte420424SSalVenE3(0L,0));
			}			
			
			importeSaldosLiqE3 = importeSaldosLiqE3Com + importeSaldosLiqE3Con;
			valoresMap.put(3364L, new SqlReporte420424SSalLiqE3(3L,importeSaldosLiqE3));
			
			importeSaldosFallE3 = importeSaldosFallE3Com + importeSaldosFallE3Con;
			valoresMap.put(3556L, new SqlReporte420424SSalFallE3(3L,importeSaldosFallE3));
			
			importeSaldosVenE3 = importeSaldosVenE3Com + importeSaldosVenE3Con;
			valoresMap.put(3684L, new SqlReporte420424SSalVenE3(3L,importeSaldosVenE3));			
			
			importeSaldosTotLiq = importeSaldosLiqE3 + importeSaldosFallE3;
			valoresMap.put(3363L, new SqlReporte420424SSalLiqE3(3L,importeSaldosTotLiq));
			
			importeSaldosSalidas = importeSaldosTotLiq + importeSaldosE3E1 + importeSaldosE3E2 + importeSaldosVenE3;
			valoresMap.put(3298L, new SqlReporte420424SSalLiqE3(0L,importeSaldosSalidas));			
			
			//SALDO FINAL ETAPA 3			
			for (SqlReporte420424SfE3 sqlReporteSaldoFinal : contenidoListSf) {
				if(sqlReporteSaldoFinal.getIdTipoCartera().equals(3L)) {
					valoresMap.put(4011L, sqlReporteSaldoFinal);
				}else if (sqlReporteSaldoFinal.getIdTipoCartera().equals(2L)) {
					valoresMap.put(4012L, sqlReporteSaldoFinal);
					valoresMap.put(4013L, sqlReporteSaldoFinal);
					valoresMap.put(4028L, sqlReporteSaldoFinal);
				}else if (sqlReporteSaldoFinal.getIdTipoCartera().equals(1L)) {
					valoresMap.put(4058L, sqlReporteSaldoFinal);
					valoresMap.put(4062L, sqlReporteSaldoFinal);
				}
			}
			
			//VALORES A CERO
			valoresMap.put(2843L, saldoCeroEntrada);
			valoresMap.put(2844L, saldoCeroEntrada);
			valoresMap.put(2845L, saldoCeroEntrada);
			valoresMap.put(2860L, saldoCeroEntrada);
			valoresMap.put(2890L, saldoCeroEntrada);
			valoresMap.put(2894L, saldoCeroEntrada);
			valoresMap.put(3299L, saldoCeroSalida);
			valoresMap.put(3300L, saldoCeroSalida);
			valoresMap.put(3301L, saldoCeroSalida);
			valoresMap.put(3316L, saldoCeroSalida);
			valoresMap.put(3346L, saldoCeroSalida);
			valoresMap.put(3350L, saldoCeroSalida);
			//valoresMap.put(3684L, saldoCeroSalida);
			//valoresMap.put(3685L, saldoCeroSalida);
			//valoresMap.put(3686L, saldoCeroSalida);
			//valoresMap.put(3701L, saldoCeroSalida);
			//valoresMap.put(3731L, saldoCeroSalida);
			//valoresMap.put(3735L, saldoCeroSalida);
			
			return generarLayout(420L, valoresMap);

		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","al generar contenido de reporte R04 A-0420");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.regulatorios.cnbv_r04.RptCNBVService#generarContenido04424(java.lang.Long)
	 */
	@Override
	public List<RptCNBV> generarContenido04424(Long idPeriodo) throws FinanMadridException {
		log.debug("Generar contenido de reporte R04 A-0424...");
		try {
			
			Map<Long,Object> valoresMap = new HashMap<Long, Object>();
				
			//ETAPA 1
			//SALDO INICIAL
			List<SqlReporte420424SiE1> contenidoListSiE1 = new ArrayList<SqlReporte420424SiE1>();
			contenidoListSiE1 = consultasCNBVManejador.consultarContenido04420SiE1(idPeriodo - 1L,1L);

			//SALDOS ENTRADA 
			//NUEVOS ETAPA 1 ETAPA ANTERIOR 0 
			List<SqlReporte420424SEntNvo> contenidoListNvo = new ArrayList<SqlReporte420424SEntNvo>();
			contenidoListNvo = consultasCNBVManejador.consultarContenido04420SEntNvo(idPeriodo);
			
			//INTERESES DEVENGADOS QUE PASARON A ETAPA 1
			List<SqlReporte420424SEntIntE1> contenidoListIntE1 = new ArrayList<SqlReporte420424SEntIntE1>();
			contenidoListIntE1 = consultasCNBVManejador.consultarContenido04420SEntIntE1(idPeriodo);
			
			//REESTRUCTURAS (DESARROLLO)
			List<SqlReporte420424SEntReesE1> contenidoListReesE1 = new ArrayList<SqlReporte420424SEntReesE1>();
			contenidoListReesE1 = consultasCNBVManejador.consultarContenido04420SEntReesE1(idPeriodo);			
			
			//TRASPASO ETAPA 2 A ETAPA 1
			List<SqlReporte420424SEntE2E1> contenidoListEE2E1 = new ArrayList<SqlReporte420424SEntE2E1>();
			contenidoListEE2E1 = consultasCNBVManejador.consultarContenido04420SE2E1(idPeriodo);
			
			//TRASPASO ETAPA 3 A ETAPA 1
			List<SqlReporte420424SEntE3E1> contenidoListE3E1 = new ArrayList<SqlReporte420424SEntE3E1>();
			contenidoListE3E1 = consultasCNBVManejador.consultarContenido04420SE3E1(idPeriodo);			

			//SALDOS SALIDA
			//LIQUIDACIONES
			List<SqlReporte420424SSalLiqE1> contenidoListLiqE1 = new ArrayList<SqlReporte420424SSalLiqE1>();
			contenidoListLiqE1 = consultasCNBVManejador.consultarContenido04420SSalLiqE1(idPeriodo);
			
			//FALLIDOS
			List<SqlReporte420424SSalFallE1> contenidoListFallE1 = new ArrayList<SqlReporte420424SSalFallE1>();
			contenidoListFallE1 = consultasCNBVManejador.consultarContenido04420SSalFallE1(idPeriodo);
			
			//VENTA DE CARTERA
			List<SqlReporte420424SSalVenE1> contenidoListVenE1 = new ArrayList<SqlReporte420424SSalVenE1>();
			contenidoListVenE1 = consultasCNBVManejador.consultarContenido04420SSalVenE1(idPeriodo);
			
			//TRASPASO ETAPA 1 A ETAPA 2
			List<SqlReporte420424SSalE1E2> contenidoListE1E2 = new ArrayList<SqlReporte420424SSalE1E2>();
			contenidoListE1E2 = consultasCNBVManejador.consultarContenido04420SSalE1E2(idPeriodo);
			
			//TRASPASO ETAPA 1 A ETAPA 3
			List<SqlReporte420424SSalE1E3> contenidoListE1E3 = new ArrayList<SqlReporte420424SSalE1E3>();
			contenidoListE1E3 = consultasCNBVManejador.consultarContenido04420SSalE1E3(idPeriodo);			
			
			
			//SALDO FINAL
			List<SqlReporte420424SfE1> contenidoListSfE1 = new ArrayList<SqlReporte420424SfE1>();
			contenidoListSfE1 = consultasCNBVManejador.consultarContenido04420SfE1(idPeriodo,1L);
			
			
			//ETAPA 2
			//SALDO INICIAL
			List<SqlReporte420424SiE2> contenidoListSiE2 = new ArrayList<SqlReporte420424SiE2>();
			contenidoListSiE2 = consultasCNBVManejador.consultarContenido04420SiE2(idPeriodo - 1L,2L);			

			//SALDOS ENTRADA
			//INTERESES DEVENGADOS QUE PASARON A ETAPA 2
			List<SqlReporte420424SEntIntE2> contenidoListIntE2 = new ArrayList<SqlReporte420424SEntIntE2>();
			contenidoListIntE2 = consultasCNBVManejador.consultarContenido04420SEntIntE2(idPeriodo);
			
			//REESTRUCTURAS (DESARROLLO)
			//TRASPASO ETAPA 1 A ETAPA 2
			List<SqlReporte420424SEntE1E2> contenidoListEE1E2 = new ArrayList<SqlReporte420424SEntE1E2>();
			contenidoListEE1E2 = consultasCNBVManejador.consultarContenido04420SE1E2(idPeriodo);
			
			//TRASPASO ETAPA 3 A ETAPA 2
			List<SqlReporte420424SEntE3E2> contenidoListE3E2 = new ArrayList<SqlReporte420424SEntE3E2>();
			contenidoListE3E2 = consultasCNBVManejador.consultarContenido04420SE3E2(idPeriodo);	
			
			//SALDOS SALIDA
			//LIQUIDACIONES
			List<SqlReporte420424SSalLiqE2> contenidoListLiqE2 = new ArrayList<SqlReporte420424SSalLiqE2>();
			contenidoListLiqE2 = consultasCNBVManejador.consultarContenido04420SSalLiqE2(idPeriodo);
			
			//FALLIDOS
			List<SqlReporte420424SSalFallE2> contenidoListFallE2 = new ArrayList<SqlReporte420424SSalFallE2>();
			contenidoListFallE2 = consultasCNBVManejador.consultarContenido04420SSalFallE2(idPeriodo);
			
			//VENTA DE CARTERA
			List<SqlReporte420424SSalVenE2> contenidoListVenE2 = new ArrayList<SqlReporte420424SSalVenE2>();
			contenidoListVenE2 = consultasCNBVManejador.consultarContenido04420SSalVenE2(idPeriodo);			
			
			//TRASPASO ETAPA 2 A ETAPA 1
			List<SqlReporte420424SSalE2E1> contenidoListE2E1 = new ArrayList<SqlReporte420424SSalE2E1>();
			contenidoListE2E1 = consultasCNBVManejador.consultarContenido04420SSalE2E1(idPeriodo);
			
			//TRASPASO ETAPA 2 A ETAPA 3
			List<SqlReporte420424SSalE2E3> contenidoListE2E3 = new ArrayList<SqlReporte420424SSalE2E3>();
			contenidoListE2E3 = consultasCNBVManejador.consultarContenido04420SSalE2E3(idPeriodo);			
			
			//SALDO FINAL
			List<SqlReporte420424SfE2> contenidoListSfE2 = new ArrayList<SqlReporte420424SfE2>();
			contenidoListSfE2 = consultasCNBVManejador.consultarContenido04420SfE2(idPeriodo,2L);			
			
			Integer importeSaldosNvo = new Integer(0);
			Integer importeSaldosInteresE1 = new Integer(0);
			Integer importeSaldosReesE1 = new Integer(0);
			Integer importeSaldosInteresE1Con = new Integer(0);
			Integer importeSaldosInteresE1Com = new Integer(0);
			Integer importeSaldosLiqE1 = new Integer(0);
			Integer importeSaldosLiqE1Con = new Integer(0);
			Integer importeSaldosLiqE1Com = new Integer(0);
			Integer importeSaldosFallE1 = new Integer(0);
			Integer importeSaldosFallE1Con = new Integer(0);
			Integer importeSaldosFallE1Com = new Integer(0);
			Integer importeSaldosVenE1 = new Integer(0);
			Integer importeSaldosVenE1Com = new Integer(0);
			Integer importeSaldosVenE1Con = new Integer(0);
			Integer importeSaldosEE2E1 = new Integer(0);
			Integer importeSaldosEE3E1 = new Integer(0);
			Integer importeSaldosSE1E2 = new Integer(0);
			Integer importeSaldosSE1E3 = new Integer(0);			
			Integer importeSaldosEntradasE1 = new Integer(0);
			Integer importeSaldosSalidasE1 = new Integer(0);
			Integer importeSaldosTotLiqE1 = new Integer(0);
			
			Integer importeSaldosInteresE2 = new Integer(0);
			Integer importeSaldosInteresE2Con = new Integer(0);
			Integer importeSaldosInteresE2Com = new Integer(0);
			Integer importeSaldosLiqE2 = new Integer(0);
			Integer importeSaldosLiqE2Con = new Integer(0);
			Integer importeSaldosLiqE2Com = new Integer(0);
			Integer importeSaldosFallE2 = new Integer(0);
			Integer importeSaldosFallE2Con = new Integer(0);
			Integer importeSaldosFallE2Com = new Integer(0);	
			Integer importeSaldosVenE2 = new Integer(0);
			Integer importeSaldosVenE2Com = new Integer(0);
			Integer importeSaldosVenE2Con = new Integer(0);
			Integer importeSaldosEE1E2 = new Integer(0);
			Integer importeSaldosEE3E2 = new Integer(0);
			Integer importeSaldosSE2E1 = new Integer(0);
			Integer importeSaldosSE2E3 = new Integer(0);			
			Integer importeSaldosEntradasE2 = new Integer(0);
			Integer importeSaldosSalidasE2 = new Integer(0);
			Integer importeSaldosTotLiqE2 = new Integer(0);			
			
			SqlReporte420424E saldoCeroEntrada = new SqlReporte420424E(0L,0);
			SqlReporte420424S saldoCeroSalida = new SqlReporte420424S(0L,0);			
			
			//SALDO INICIAL ETAPA 1
			for (SqlReporte420424SiE1 sqlReporteSaldoInicial : contenidoListSiE1) {
				if(sqlReporteSaldoInicial.getIdTipoCartera().equals(3L)) {
					valoresMap.put(4103L, sqlReporteSaldoInicial);
				}else if (sqlReporteSaldoInicial.getIdTipoCartera().equals(2L)) {
					valoresMap.put(4104L, sqlReporteSaldoInicial);
					valoresMap.put(4105L, sqlReporteSaldoInicial);
					valoresMap.put(4120L, sqlReporteSaldoInicial);
				}else if (sqlReporteSaldoInicial.getIdTipoCartera().equals(1L)) {
					valoresMap.put(4150L, sqlReporteSaldoInicial);
					valoresMap.put(4154L, sqlReporteSaldoInicial);
				}
			}
			
			//SALDOS ENTRADA ETAPA 1
			for (SqlReporte420424SEntNvo sqlReporteSaldoEntNvo : contenidoListNvo) {
				if(sqlReporteSaldoEntNvo.getIdTipoCartera().equals(3L)) {
					valoresMap.put(4169L, sqlReporteSaldoEntNvo);
					importeSaldosNvo = sqlReporteSaldoEntNvo.getSaldoEntradas();
				}else if (sqlReporteSaldoEntNvo.getIdTipoCartera().equals(2L)) {
					valoresMap.put(4170L, sqlReporteSaldoEntNvo);
					valoresMap.put(4171L, sqlReporteSaldoEntNvo);
					valoresMap.put(4186L, sqlReporteSaldoEntNvo);
				}else if (sqlReporteSaldoEntNvo.getIdTipoCartera().equals(1L)) {
					valoresMap.put(4216L, sqlReporteSaldoEntNvo);
					valoresMap.put(4220L, sqlReporteSaldoEntNvo);
				}
			}
			
			for (SqlReporte420424SEntE2E1 sqlReporteSaldoEntE2E1 : contenidoListEE2E1) {
				if(sqlReporteSaldoEntE2E1.getIdTipoCartera().equals(3L)) {
					valoresMap.put(4428L, sqlReporteSaldoEntE2E1);
					importeSaldosEE2E1 = sqlReporteSaldoEntE2E1.getSaldoEntradas();
				}else if (sqlReporteSaldoEntE2E1.getIdTipoCartera().equals(2L)) {
					valoresMap.put(4429L, sqlReporteSaldoEntE2E1);
					valoresMap.put(4430L, sqlReporteSaldoEntE2E1);
					valoresMap.put(4445L, sqlReporteSaldoEntE2E1);
				}else if (sqlReporteSaldoEntE2E1.getIdTipoCartera().equals(1L)) {
					valoresMap.put(4475L, sqlReporteSaldoEntE2E1);
					valoresMap.put(4479L, sqlReporteSaldoEntE2E1);
				}
			}
			
			for (SqlReporte420424SEntE3E1 sqlReporteSaldoEntE3E1 : contenidoListE3E1) {
				if(sqlReporteSaldoEntE3E1.getIdTipoCartera().equals(3L)) {
					valoresMap.put(4492L, sqlReporteSaldoEntE3E1);
					importeSaldosEE3E1 = sqlReporteSaldoEntE3E1.getSaldoEntradas();
				}else if (sqlReporteSaldoEntE3E1.getIdTipoCartera().equals(2L)) {
					valoresMap.put(4493L, sqlReporteSaldoEntE3E1);
					valoresMap.put(4494L, sqlReporteSaldoEntE3E1);
					valoresMap.put(4509L, sqlReporteSaldoEntE3E1);
				}else if (sqlReporteSaldoEntE3E1.getIdTipoCartera().equals(1L)) {
					valoresMap.put(4539L, sqlReporteSaldoEntE3E1);
					valoresMap.put(4543L, sqlReporteSaldoEntE3E1);
				}
			}
			
			if(!contenidoListIntE1.isEmpty()) {
				for (SqlReporte420424SEntIntE1 sqlReporteValida : contenidoListIntE1) {
					if(sqlReporteValida.getIdTipoCartera().equals(1L) && contenidoListIntE1.size() == 1) {
						valoresMap.put(4300L, new SqlReporte420424SEntIntE1(0L,0));
						valoresMap.put(4301L, new SqlReporte420424SEntIntE1(0L,0));
						valoresMap.put(4316L, new SqlReporte420424SEntIntE1(0L,0));						
					}else if (sqlReporteValida.getIdTipoCartera().equals(2L) && contenidoListIntE1.size() == 1) {
						valoresMap.put(4346L, new SqlReporte420424SEntIntE1(0L,0));
						valoresMap.put(4350L, new SqlReporte420424SEntIntE1(0L,0));
					}
				}
				for (SqlReporte420424SEntIntE1 sqlReporteSaldoEntIntE1 : contenidoListIntE1) {
					if(sqlReporteSaldoEntIntE1.getIdTipoCartera().equals(2L)) {
						valoresMap.put(4300L, sqlReporteSaldoEntIntE1);
						valoresMap.put(4301L, sqlReporteSaldoEntIntE1);
						valoresMap.put(4316L, sqlReporteSaldoEntIntE1);
						importeSaldosInteresE1Com = sqlReporteSaldoEntIntE1.getSaldoEntradas();
					}else if (sqlReporteSaldoEntIntE1.getIdTipoCartera().equals(1L)) {
						valoresMap.put(4346L, sqlReporteSaldoEntIntE1);
						valoresMap.put(4350L, sqlReporteSaldoEntIntE1);
						importeSaldosInteresE1Con = sqlReporteSaldoEntIntE1.getSaldoEntradas();
					}
				}				
			}else {
				valoresMap.put(4300L, new SqlReporte420424SEntIntE1(0L,0));
				valoresMap.put(4301L, new SqlReporte420424SEntIntE1(0L,0));
				valoresMap.put(4316L, new SqlReporte420424SEntIntE1(0L,0));
				valoresMap.put(4346L, new SqlReporte420424SEntIntE1(0L,0));
				valoresMap.put(4350L, new SqlReporte420424SEntIntE1(0L,0));
			}
			
			importeSaldosInteresE1 = importeSaldosInteresE1Com + importeSaldosInteresE1Con;
			valoresMap.put(4299L, new SqlReporte420424SEntIntE1(3L,importeSaldosInteresE1));
			

//			if(!contenidoListReesE1.isEmpty()) {
//				for (SqlReporte420424SEntReesE1 sqlReporteValida : contenidoListReesE1) {
//					if(sqlReporteValida.getIdTipoCartera().equals(1L) && contenidoListReesE1.size() == 1) {
//						valoresMap.put(4365L, new SqlReporte420424SEntReesE1(0L,0));
//						valoresMap.put(4366L, new SqlReporte420424SEntReesE1(0L,0));
//						valoresMap.put(4381L, new SqlReporte420424SEntReesE1(0L,0));						
//					}else if (sqlReporteValida.getIdTipoCartera().equals(2L) && contenidoListReesE1.size() == 1) {
//						valoresMap.put(4411L, new SqlReporte420424SEntReesE1(0L,0));
//						valoresMap.put(4415L, new SqlReporte420424SEntReesE1(0L,0));
//					}
//				}
				for (SqlReporte420424SEntReesE1 sqlReporteSaldoEntReesE1 : contenidoListReesE1) {
					if(sqlReporteSaldoEntReesE1.getIdTipoCartera().equals(3L)) {
						valoresMap.put(4364L, sqlReporteSaldoEntReesE1);
						importeSaldosReesE1 = sqlReporteSaldoEntReesE1.getSaldoEntradas();
					}else if(sqlReporteSaldoEntReesE1.getIdTipoCartera().equals(2L)) {
						valoresMap.put(4365L, sqlReporteSaldoEntReesE1);
						valoresMap.put(4366L, sqlReporteSaldoEntReesE1);
						valoresMap.put(4381L, sqlReporteSaldoEntReesE1);
						//importeSaldosReesE1Com = sqlReporteSaldoEntReesE1.getSaldoEntradas();
					}else if (sqlReporteSaldoEntReesE1.getIdTipoCartera().equals(1L)) {
						valoresMap.put(4411L, sqlReporteSaldoEntReesE1);
						valoresMap.put(4415L, sqlReporteSaldoEntReesE1);
						//importeSaldosReesE1Con = sqlReporteSaldoEntReesE1.getSaldoEntradas();
					}
				}
//			}else {
//				valoresMap.put(4365L, new SqlReporte420424SEntReesE1(0L,0));
//				valoresMap.put(4366L, new SqlReporte420424SEntReesE1(0L,0));
//				valoresMap.put(4381L, new SqlReporte420424SEntReesE1(0L,0));
//				valoresMap.put(4411L, new SqlReporte420424SEntReesE1(0L,0));
//				valoresMap.put(4415L, new SqlReporte420424SEntReesE1(0L,0));
//			}
			
			//importeSaldosReesE1 = importeSaldosReesE1Com + importeSaldosReesE1Con;
			//valoresMap.put(4364L, new SqlReporte420424SEntReesE1(3L,importeSaldosReesE1));			
			
			/**REESTRUCTURAS INICIO (DESARROLLO)**/
			//valoresMap.put(4364L, saldoCeroEntrada);
			//valoresMap.put(4365L, saldoCeroEntrada);
			//valoresMap.put(4366L, saldoCeroEntrada);
			//valoresMap.put(4381L, saldoCeroEntrada);
			//valoresMap.put(4411L, saldoCeroEntrada);
			//valoresMap.put(4415L, saldoCeroEntrada);
			/**REESTRUCTURAS FIN (DESARROLLO**/			
			
			
			importeSaldosEntradasE1 = importeSaldosNvo + importeSaldosInteresE1 + importeSaldosEE2E1 + importeSaldosEE3E1 + importeSaldosReesE1;
			valoresMap.put(4168L, new SqlReporte420424SEntIntE1(0L,importeSaldosEntradasE1));
			
			//SALDO SALIDAS ETAPA 1
			if(!contenidoListLiqE1.isEmpty()) {
				for (SqlReporte420424SSalLiqE1 sqlReporteValida : contenidoListLiqE1) {
					if(sqlReporteValida.getIdTipoCartera().equals(1L) && contenidoListLiqE1.size() == 1) {
						valoresMap.put(4631L, new SqlReporte420424SSalLiqE1(0L,0));
						valoresMap.put(4632L, new SqlReporte420424SSalLiqE1(0L,0));
						valoresMap.put(4647L, new SqlReporte420424SSalLiqE1(0L,0));						
					}else if (sqlReporteValida.getIdTipoCartera().equals(2L) && contenidoListLiqE1.size() == 1) {
						valoresMap.put(4677L, new SqlReporte420424SSalLiqE1(0L,0));
						valoresMap.put(4681L, new SqlReporte420424SSalLiqE1(0L,0));
					}
				}
				for (SqlReporte420424SSalLiqE1 sqlReporteSaldoSalLiqE1 : contenidoListLiqE1) {
					if(sqlReporteSaldoSalLiqE1.getIdTipoCartera().equals(2L)) {
						valoresMap.put(4631L, sqlReporteSaldoSalLiqE1);
						valoresMap.put(4632L, sqlReporteSaldoSalLiqE1);
						valoresMap.put(4647L, sqlReporteSaldoSalLiqE1);
						importeSaldosLiqE1Com = sqlReporteSaldoSalLiqE1.getSaldoSalidas();
					}else if (sqlReporteSaldoSalLiqE1.getIdTipoCartera().equals(1L)) {
						valoresMap.put(4677L, sqlReporteSaldoSalLiqE1);
						valoresMap.put(4681L, sqlReporteSaldoSalLiqE1);
						importeSaldosLiqE1Con = sqlReporteSaldoSalLiqE1.getSaldoSalidas();
					}
				}				
			}else {
				valoresMap.put(4631L, new SqlReporte420424SSalLiqE1(0L,0));
				valoresMap.put(4632L, new SqlReporte420424SSalLiqE1(0L,0));
				valoresMap.put(4647L, new SqlReporte420424SSalLiqE1(0L,0));
				valoresMap.put(4677L, new SqlReporte420424SSalLiqE1(0L,0));
				valoresMap.put(4681L, new SqlReporte420424SSalLiqE1(0L,0));
			}
			
			if(!contenidoListFallE1.isEmpty()) {
				for (SqlReporte420424SSalFallE1 sqlReporteValida : contenidoListFallE1) {
					if(sqlReporteValida.getIdTipoCartera().equals(1L) && contenidoListFallE1.size() == 1) {
						valoresMap.put(4826L, new SqlReporte420424SSalFallE1(0L,0));
						valoresMap.put(4827L, new SqlReporte420424SSalFallE1(0L,0));
						valoresMap.put(4842L, new SqlReporte420424SSalFallE1(0L,0));						
					}else if (sqlReporteValida.getIdTipoCartera().equals(2L) && contenidoListFallE1.size() == 1) {
						valoresMap.put(4872L, new SqlReporte420424SSalFallE1(0L,0));
						valoresMap.put(4876L, new SqlReporte420424SSalFallE1(0L,0));
					}
				}
				for (SqlReporte420424SSalFallE1 sqlReporteSaldoSalFallE1 : contenidoListFallE1) {
					if(sqlReporteSaldoSalFallE1.getIdTipoCartera().equals(2L)) {
						valoresMap.put(4826L, sqlReporteSaldoSalFallE1);
						valoresMap.put(4827L, sqlReporteSaldoSalFallE1);
						valoresMap.put(4842L, sqlReporteSaldoSalFallE1);
						importeSaldosFallE1Com = sqlReporteSaldoSalFallE1.getSaldoSalidas();
					}else if (sqlReporteSaldoSalFallE1.getIdTipoCartera().equals(1L)) {
						valoresMap.put(4872L, sqlReporteSaldoSalFallE1);
						valoresMap.put(4876L, sqlReporteSaldoSalFallE1);
						importeSaldosFallE1Con = sqlReporteSaldoSalFallE1.getSaldoSalidas();
					}
				}				
			}else {
				valoresMap.put(4826L, new SqlReporte420424SSalFallE1(0L,0));
				valoresMap.put(4827L, new SqlReporte420424SSalFallE1(0L,0));
				valoresMap.put(4842L, new SqlReporte420424SSalFallE1(0L,0));
				valoresMap.put(4872L, new SqlReporte420424SSalFallE1(0L,0));
				valoresMap.put(4876L, new SqlReporte420424SSalFallE1(0L,0));
			}
			

			if(!contenidoListVenE1.isEmpty()) {
				for (SqlReporte420424SSalVenE1 sqlReporteValida : contenidoListVenE1) {
					if(sqlReporteValida.getIdTipoCartera().equals(1L) && contenidoListVenE1.size() == 1) {
						valoresMap.put(4956L, new SqlReporte420424SSalVenE1(0L,0));
						valoresMap.put(4957L, new SqlReporte420424SSalVenE1(0L,0));
						valoresMap.put(4972L, new SqlReporte420424SSalVenE1(0L,0));						
					}else if (sqlReporteValida.getIdTipoCartera().equals(2L) && contenidoListVenE1.size() == 1) {
						valoresMap.put(5002L, new SqlReporte420424SSalVenE1(0L,0));
						valoresMap.put(5006L, new SqlReporte420424SSalVenE1(0L,0));
					}
				}
				for (SqlReporte420424SSalVenE1 sqlReporteSaldoSalVenE1 : contenidoListVenE1) {
					if(sqlReporteSaldoSalVenE1.getIdTipoCartera().equals(2L)) {
						valoresMap.put(4956L, sqlReporteSaldoSalVenE1);
						valoresMap.put(4957L, sqlReporteSaldoSalVenE1);
						valoresMap.put(4972L, sqlReporteSaldoSalVenE1);
						importeSaldosVenE1Com = sqlReporteSaldoSalVenE1.getSaldoSalidas();
					}else if (sqlReporteSaldoSalVenE1.getIdTipoCartera().equals(1L)) {
						valoresMap.put(5002L, sqlReporteSaldoSalVenE1);
						valoresMap.put(5006L, sqlReporteSaldoSalVenE1);
						importeSaldosVenE1Con = sqlReporteSaldoSalVenE1.getSaldoSalidas();
					}
				}				
			}else {
				valoresMap.put(4956L, new SqlReporte420424SSalVenE1(0L,0));
				valoresMap.put(4957L, new SqlReporte420424SSalVenE1(0L,0));
				valoresMap.put(4972L, new SqlReporte420424SSalVenE1(0L,0));
				valoresMap.put(5002L, new SqlReporte420424SSalVenE1(0L,0));
				valoresMap.put(5006L, new SqlReporte420424SSalVenE1(0L,0));
			}			
			
			
			for (SqlReporte420424SSalE1E2 sqlReporteSaldoSalE1E2 : contenidoListE1E2) {
				if(sqlReporteSaldoSalE1E2.getIdTipoCartera().equals(3L)) {
					valoresMap.put(5020L, sqlReporteSaldoSalE1E2);
					importeSaldosSE1E2 = sqlReporteSaldoSalE1E2.getSaldoSalidas();
				}else if (sqlReporteSaldoSalE1E2.getIdTipoCartera().equals(2L)) {
					valoresMap.put(5021L, sqlReporteSaldoSalE1E2);
					valoresMap.put(5022L, sqlReporteSaldoSalE1E2);
					valoresMap.put(5037L, sqlReporteSaldoSalE1E2);
				}else if (sqlReporteSaldoSalE1E2.getIdTipoCartera().equals(1L)) {
					valoresMap.put(5067L, sqlReporteSaldoSalE1E2);
					valoresMap.put(5071L, sqlReporteSaldoSalE1E2);
				}
			}
			
			for (SqlReporte420424SSalE1E3 sqlReporteSaldoSalE1E3 : contenidoListE1E3) {
				if(sqlReporteSaldoSalE1E3.getIdTipoCartera().equals(3L)) {
					valoresMap.put(5084L, sqlReporteSaldoSalE1E3);
					importeSaldosSE1E3 = sqlReporteSaldoSalE1E3.getSaldoSalidas();
				}else if (sqlReporteSaldoSalE1E3.getIdTipoCartera().equals(2L)) {
					valoresMap.put(5085L, sqlReporteSaldoSalE1E3);
					valoresMap.put(5086L, sqlReporteSaldoSalE1E3);
					valoresMap.put(5101L, sqlReporteSaldoSalE1E3);
				}else if (sqlReporteSaldoSalE1E3.getIdTipoCartera().equals(1L)) {
					valoresMap.put(5131L, sqlReporteSaldoSalE1E3);
					valoresMap.put(5135L, sqlReporteSaldoSalE1E3);
				}
			}			
			
			importeSaldosLiqE1 = importeSaldosLiqE1Com + importeSaldosLiqE1Con;
			valoresMap.put(4630L, new SqlReporte420424SSalLiqE1(3L,importeSaldosLiqE1));
			
			importeSaldosFallE1 = importeSaldosFallE1Com + importeSaldosFallE1Con;
			valoresMap.put(4825L, new SqlReporte420424SSalFallE1(3L,importeSaldosFallE1));
			
			importeSaldosVenE1 = importeSaldosVenE1Com + importeSaldosVenE1Con; 
			valoresMap.put(4955L, new SqlReporte420424SSalVenE1(3L, importeSaldosVenE1));
			
			importeSaldosTotLiqE1 = importeSaldosLiqE1 + importeSaldosFallE1;
			valoresMap.put(4629L, new SqlReporte420424SSalLiqE1(3L,importeSaldosTotLiqE1));
			
			importeSaldosSalidasE1 = importeSaldosSE1E2 + importeSaldosSE1E3 + importeSaldosTotLiqE1 + importeSaldosVenE1;
			valoresMap.put(4563L, new SqlReporte420424SSalLiqE1(0L,importeSaldosSalidasE1));
			
			//SALDO FINAL ETAPA 1			
			for (SqlReporte420424SfE1 sqlReporteSaldoFinal : contenidoListSfE1) {
				if(sqlReporteSaldoFinal.getIdTipoCartera().equals(3L)) {
					valoresMap.put(5285L, sqlReporteSaldoFinal);
				}else if (sqlReporteSaldoFinal.getIdTipoCartera().equals(2L)) {
					valoresMap.put(5286L, sqlReporteSaldoFinal);
					valoresMap.put(5287L, sqlReporteSaldoFinal);
					valoresMap.put(5302L, sqlReporteSaldoFinal);
				}else if (sqlReporteSaldoFinal.getIdTipoCartera().equals(1L)) {
					valoresMap.put(5332L, sqlReporteSaldoFinal);
					valoresMap.put(5336L, sqlReporteSaldoFinal);
				}
			}			
			//SALDO INICIAL ETAPA 2
			for (SqlReporte420424SiE2 sqlReporteSaldoInicial : contenidoListSiE2) {
				if(sqlReporteSaldoInicial.getIdTipoCartera().equals(3L)) {
					valoresMap.put(5350L, sqlReporteSaldoInicial);
				}else if (sqlReporteSaldoInicial.getIdTipoCartera().equals(2L)) {
					valoresMap.put(5351L, sqlReporteSaldoInicial);
					valoresMap.put(5352L, sqlReporteSaldoInicial);
					valoresMap.put(5367L, sqlReporteSaldoInicial);
				}else if (sqlReporteSaldoInicial.getIdTipoCartera().equals(1L)) {
					valoresMap.put(5397L, sqlReporteSaldoInicial);
					valoresMap.put(5401L, sqlReporteSaldoInicial);
				}
			}
			
			//SALDOS ENTRADA ETAPA 2
			for (SqlReporte420424SEntE1E2 sqlReporteSaldoEntE1E2 : contenidoListEE1E2) {
				if(sqlReporteSaldoEntE1E2.getIdTipoCartera().equals(3L)) {
					valoresMap.put(5607L, sqlReporteSaldoEntE1E2);
					importeSaldosEE1E2 = sqlReporteSaldoEntE1E2.getSaldoEntradas();
				}else if (sqlReporteSaldoEntE1E2.getIdTipoCartera().equals(2L)) {
					valoresMap.put(5608L, sqlReporteSaldoEntE1E2);
					valoresMap.put(5609L, sqlReporteSaldoEntE1E2);
					valoresMap.put(5624L, sqlReporteSaldoEntE1E2);
				}else if (sqlReporteSaldoEntE1E2.getIdTipoCartera().equals(1L)) {
					valoresMap.put(5654L, sqlReporteSaldoEntE1E2);
					valoresMap.put(5658L, sqlReporteSaldoEntE1E2);
				}
			}
			
			for (SqlReporte420424SEntE3E2 sqlReporteSaldoEntE3E2 : contenidoListE3E2) {
				if(sqlReporteSaldoEntE3E2.getIdTipoCartera().equals(3L)) {
					valoresMap.put(5671L, sqlReporteSaldoEntE3E2);
					importeSaldosEE3E2 = sqlReporteSaldoEntE3E2.getSaldoEntradas();
				}else if (sqlReporteSaldoEntE3E2.getIdTipoCartera().equals(2L)) {
					valoresMap.put(5672L, sqlReporteSaldoEntE3E2);
					valoresMap.put(5673L, sqlReporteSaldoEntE3E2);
					valoresMap.put(5688L, sqlReporteSaldoEntE3E2);
				}else if (sqlReporteSaldoEntE3E2.getIdTipoCartera().equals(1L)) {
					valoresMap.put(5718L, sqlReporteSaldoEntE3E2);
					valoresMap.put(5722L, sqlReporteSaldoEntE3E2);
				}
			}
			
			if(!contenidoListIntE2.isEmpty()) {
				for (SqlReporte420424SEntIntE2 sqlReporteValida : contenidoListIntE2) {
					if(sqlReporteValida.getIdTipoCartera().equals(1L) && contenidoListIntE2.size() == 1) {
						valoresMap.put(5480L, new SqlReporte420424SEntIntE2(0L,0));
						valoresMap.put(5481L, new SqlReporte420424SEntIntE2(0L,0));
						valoresMap.put(5496L, new SqlReporte420424SEntIntE2(0L,0));						
					}else if (sqlReporteValida.getIdTipoCartera().equals(2L) && contenidoListIntE2.size() == 1) {
						valoresMap.put(5526L, new SqlReporte420424SEntIntE2(0L,0));
						valoresMap.put(5530L, new SqlReporte420424SEntIntE2(0L,0));
					}
				}
				for (SqlReporte420424SEntIntE2 sqlReporteSaldoEntIntE2 : contenidoListIntE2) {
					if(sqlReporteSaldoEntIntE2.getIdTipoCartera().equals(2L)) {
						valoresMap.put(5480L, sqlReporteSaldoEntIntE2);
						valoresMap.put(5481L, sqlReporteSaldoEntIntE2);
						valoresMap.put(5496L, sqlReporteSaldoEntIntE2);
						importeSaldosInteresE2Com = sqlReporteSaldoEntIntE2.getSaldoEntradas();
					}else if (sqlReporteSaldoEntIntE2.getIdTipoCartera().equals(1L)) {
						valoresMap.put(5526L, sqlReporteSaldoEntIntE2);
						valoresMap.put(5530L, sqlReporteSaldoEntIntE2);
						importeSaldosInteresE2Con = sqlReporteSaldoEntIntE2.getSaldoEntradas();
					}
				}				
			}else {
				valoresMap.put(5480L, new SqlReporte420424SEntIntE2(0L,0));
				valoresMap.put(5481L, new SqlReporte420424SEntIntE2(0L,0));
				valoresMap.put(5496L, new SqlReporte420424SEntIntE2(0L,0));
				valoresMap.put(5526L, new SqlReporte420424SEntIntE2(0L,0));
				valoresMap.put(5530L, new SqlReporte420424SEntIntE2(0L,0));
			}
			
			importeSaldosInteresE2 = importeSaldosInteresE2Com + importeSaldosInteresE2Con;
			valoresMap.put(5479L, new SqlReporte420424SEntIntE2(3L,importeSaldosInteresE2));
			
			importeSaldosEntradasE2 = importeSaldosInteresE2 + importeSaldosEE1E2 + importeSaldosEE3E2;
			valoresMap.put(5414L, new SqlReporte420424SEntIntE2(0L,importeSaldosEntradasE2));
			
			//SALDO SALIDAS ETAPA 2
			if(!contenidoListLiqE2.isEmpty()) {
				for (SqlReporte420424SSalLiqE2 sqlReporteValida : contenidoListLiqE2) {
					if(sqlReporteValida.getIdTipoCartera().equals(1L) && contenidoListLiqE2.size() == 1) {
						valoresMap.put(5809L, new SqlReporte420424SSalLiqE2(0L,0));
						valoresMap.put(5810L, new SqlReporte420424SSalLiqE2(0L,0));
						valoresMap.put(5825L, new SqlReporte420424SSalLiqE2(0L,0));						
					}else if (sqlReporteValida.getIdTipoCartera().equals(2L) && contenidoListLiqE2.size() == 1) {
						valoresMap.put(5855L, new SqlReporte420424SSalLiqE2(0L,0));
						valoresMap.put(5859L, new SqlReporte420424SSalLiqE2(0L,0));
					}
				}
				for (SqlReporte420424SSalLiqE2 sqlReporteSaldoSalLiqE2 : contenidoListLiqE2) {
					if(sqlReporteSaldoSalLiqE2.getIdTipoCartera().equals(2L)) {
						valoresMap.put(5809L, sqlReporteSaldoSalLiqE2);
						valoresMap.put(5810L, sqlReporteSaldoSalLiqE2);
						valoresMap.put(5825L, sqlReporteSaldoSalLiqE2);
						importeSaldosLiqE2Com = sqlReporteSaldoSalLiqE2.getSaldoSalidas();
					}else if (sqlReporteSaldoSalLiqE2.getIdTipoCartera().equals(1L)) {
						valoresMap.put(5855L, sqlReporteSaldoSalLiqE2);
						valoresMap.put(5859L, sqlReporteSaldoSalLiqE2);
						importeSaldosLiqE2Con = sqlReporteSaldoSalLiqE2.getSaldoSalidas();
					}
				}				
			}else {
				valoresMap.put(5809L, new SqlReporte420424SSalLiqE2(0L,0));
				valoresMap.put(5810L, new SqlReporte420424SSalLiqE2(0L,0));
				valoresMap.put(5825L, new SqlReporte420424SSalLiqE2(0L,0));
				valoresMap.put(5855L, new SqlReporte420424SSalLiqE2(0L,0));
				valoresMap.put(5859L, new SqlReporte420424SSalLiqE2(0L,0));
			}
			
			if(!contenidoListFallE2.isEmpty()) {
				for (SqlReporte420424SSalFallE2 sqlReporteValida : contenidoListFallE2) {
					if(sqlReporteValida.getIdTipoCartera().equals(1L) && contenidoListFallE2.size() == 1) {
						valoresMap.put(6001L, new SqlReporte420424SSalFallE2(0L,0));
						valoresMap.put(6002L, new SqlReporte420424SSalFallE2(0L,0));
						valoresMap.put(6017L, new SqlReporte420424SSalFallE2(0L,0));						
					}else if (sqlReporteValida.getIdTipoCartera().equals(2L) && contenidoListFallE2.size() == 1) {
						valoresMap.put(6047L, new SqlReporte420424SSalFallE2(0L,0));
						valoresMap.put(6051L, new SqlReporte420424SSalFallE2(0L,0));
					}
				}
				for (SqlReporte420424SSalFallE2 sqlReporteSaldoSalFallE2 : contenidoListFallE2) {
					if(sqlReporteSaldoSalFallE2.getIdTipoCartera().equals(2L)) {
						valoresMap.put(6001L, sqlReporteSaldoSalFallE2);
						valoresMap.put(6002L, sqlReporteSaldoSalFallE2);
						valoresMap.put(6017L, sqlReporteSaldoSalFallE2);
						importeSaldosFallE2Com = sqlReporteSaldoSalFallE2.getSaldoSalidas();
					}else if (sqlReporteSaldoSalFallE2.getIdTipoCartera().equals(1L)) {
						valoresMap.put(6047L, sqlReporteSaldoSalFallE2);
						valoresMap.put(6051L, sqlReporteSaldoSalFallE2);
						importeSaldosFallE2Con = sqlReporteSaldoSalFallE2.getSaldoSalidas();
					}
				}				
			}else {
				valoresMap.put(6001L, new SqlReporte420424SSalFallE2(0L,0));
				valoresMap.put(6002L, new SqlReporte420424SSalFallE2(0L,0));
				valoresMap.put(6017L, new SqlReporte420424SSalFallE2(0L,0));
				valoresMap.put(6047L, new SqlReporte420424SSalFallE2(0L,0));
				valoresMap.put(6051L, new SqlReporte420424SSalFallE2(0L,0));
			}		
			
			
			if(!contenidoListVenE2.isEmpty()) {
				for (SqlReporte420424SSalVenE2 sqlReporteValida : contenidoListVenE2) {
					if(sqlReporteValida.getIdTipoCartera().equals(1L) && contenidoListVenE2.size() == 1) {
						valoresMap.put(6129L, new SqlReporte420424SSalVenE2(0L,0));
						valoresMap.put(6130L, new SqlReporte420424SSalVenE2(0L,0));
						valoresMap.put(6145L, new SqlReporte420424SSalVenE2(0L,0));						
					}else if (sqlReporteValida.getIdTipoCartera().equals(2L) && contenidoListVenE2.size() == 1) {
						valoresMap.put(6175L, new SqlReporte420424SSalVenE2(0L,0));
						valoresMap.put(6179L, new SqlReporte420424SSalVenE2(0L,0));
					}
				}
				for (SqlReporte420424SSalVenE2 sqlReporteSaldoSalVenE2 : contenidoListVenE2) {
					if(sqlReporteSaldoSalVenE2.getIdTipoCartera().equals(2L)) {
						valoresMap.put(6129L, sqlReporteSaldoSalVenE2);
						valoresMap.put(6130L, sqlReporteSaldoSalVenE2);
						valoresMap.put(6145L, sqlReporteSaldoSalVenE2);
						importeSaldosVenE2Com = sqlReporteSaldoSalVenE2.getSaldoSalidas();
					}else if (sqlReporteSaldoSalVenE2.getIdTipoCartera().equals(1L)) {
						valoresMap.put(6175L, sqlReporteSaldoSalVenE2);
						valoresMap.put(6179L, sqlReporteSaldoSalVenE2);
						importeSaldosVenE2Con = sqlReporteSaldoSalVenE2.getSaldoSalidas();
					}
				}				
			}else {
				valoresMap.put(6129L, new SqlReporte420424SSalVenE2(0L,0));
				valoresMap.put(6130L, new SqlReporte420424SSalVenE2(0L,0));
				valoresMap.put(6145L, new SqlReporte420424SSalVenE2(0L,0));
				valoresMap.put(6175L, new SqlReporte420424SSalVenE2(0L,0));
				valoresMap.put(6179L, new SqlReporte420424SSalVenE2(0L,0));
			}			
			
			
			for (SqlReporte420424SSalE2E1 sqlReporteSaldoSalE2E1 : contenidoListE2E1) {
				if(sqlReporteSaldoSalE2E1.getIdTipoCartera().equals(3L)) {
					valoresMap.put(6192L, sqlReporteSaldoSalE2E1);
					importeSaldosSE2E1 = sqlReporteSaldoSalE2E1.getSaldoSalidas();
				}else if (sqlReporteSaldoSalE2E1.getIdTipoCartera().equals(2L)) {
					valoresMap.put(6193L, sqlReporteSaldoSalE2E1);
					valoresMap.put(6194L, sqlReporteSaldoSalE2E1);
					valoresMap.put(6209L, sqlReporteSaldoSalE2E1);
				}else if (sqlReporteSaldoSalE2E1.getIdTipoCartera().equals(1L)) {
					valoresMap.put(6239L, sqlReporteSaldoSalE2E1);
					valoresMap.put(6243L, sqlReporteSaldoSalE2E1);
				}
			}
			
			for (SqlReporte420424SSalE2E3 sqlReporteSaldoSalE2E3 : contenidoListE2E3) {
				if(sqlReporteSaldoSalE2E3.getIdTipoCartera().equals(3L)) {
					valoresMap.put(6256L, sqlReporteSaldoSalE2E3);
					importeSaldosSE2E3 = sqlReporteSaldoSalE2E3.getSaldoSalidas();
				}else if (sqlReporteSaldoSalE2E3.getIdTipoCartera().equals(2L)) {
					valoresMap.put(6257L, sqlReporteSaldoSalE2E3);
					valoresMap.put(6258L, sqlReporteSaldoSalE2E3);
					valoresMap.put(6273L, sqlReporteSaldoSalE2E3);
				}else if (sqlReporteSaldoSalE2E3.getIdTipoCartera().equals(1L)) {
					valoresMap.put(6303L, sqlReporteSaldoSalE2E3);
					valoresMap.put(6307L, sqlReporteSaldoSalE2E3);
				}
			}			
			
			importeSaldosLiqE2 = importeSaldosLiqE2Com + importeSaldosLiqE2Con;
			valoresMap.put(5808L, new SqlReporte420424SSalLiqE2(3L,importeSaldosLiqE2));
			
			importeSaldosFallE2 = importeSaldosFallE2Com + importeSaldosFallE2Con;
			valoresMap.put(6000L, new SqlReporte420424SSalFallE2(3L,importeSaldosFallE2));
			
			importeSaldosVenE2 = importeSaldosVenE2Com + importeSaldosVenE2Con; 
			valoresMap.put(6128L, new SqlReporte420424SSalVenE2(3L, importeSaldosVenE2));
			
			importeSaldosTotLiqE2 = importeSaldosLiqE2 + importeSaldosFallE2;
			valoresMap.put(5807L, new SqlReporte420424SSalLiqE2(3L,importeSaldosTotLiqE2));			
			
			importeSaldosSalidasE2 = importeSaldosSE2E1 + importeSaldosSE2E3 + importeSaldosTotLiqE2 + importeSaldosVenE2;
			valoresMap.put(5742L, new SqlReporte420424SSalLiqE2(0L,importeSaldosSalidasE2));
			
			//SALDO FINAL ETAPA 2			
			for (SqlReporte420424SfE2 sqlReporteSaldoFinal : contenidoListSfE2) {
				if(sqlReporteSaldoFinal.getIdTipoCartera().equals(3L)) {
					valoresMap.put(6455L, sqlReporteSaldoFinal);
				}else if (sqlReporteSaldoFinal.getIdTipoCartera().equals(2L)) {
					valoresMap.put(6456L, sqlReporteSaldoFinal);
					valoresMap.put(6457L, sqlReporteSaldoFinal);
					valoresMap.put(6472L, sqlReporteSaldoFinal);
				}else if (sqlReporteSaldoFinal.getIdTipoCartera().equals(1L)) {
					valoresMap.put(6502L, sqlReporteSaldoFinal);
					valoresMap.put(6506L, sqlReporteSaldoFinal);
				}
			}
			
			//VALORES A CERO ETAPA 1
			valoresMap.put(4564L, saldoCeroSalida);
			valoresMap.put(4565L, saldoCeroSalida);
			valoresMap.put(4566L, saldoCeroSalida);
			valoresMap.put(4581L, saldoCeroSalida);
			valoresMap.put(4611L, saldoCeroSalida);
			valoresMap.put(4615L, saldoCeroSalida);
			
			/**VENTA DE CARTERA INICIO (DESARROLLO)**/
			/*valoresMap.put(4955L, saldoCeroSalida);
			valoresMap.put(4956L, saldoCeroSalida);
			valoresMap.put(4957L, saldoCeroSalida);
			valoresMap.put(4972L, saldoCeroSalida);
			valoresMap.put(5002L, saldoCeroSalida);
			valoresMap.put(5006L, saldoCeroSalida);*/
			/**VENTA DE CARTERA INICIO (DESARROLLO)**/

			//VALORES A CERO ETAPA 2
			valoresMap.put(5415L, saldoCeroEntrada);
			valoresMap.put(5416L, saldoCeroEntrada);
			valoresMap.put(5417L, saldoCeroEntrada);
			valoresMap.put(5432L, saldoCeroEntrada);
			valoresMap.put(5462L, saldoCeroEntrada);
			valoresMap.put(5466L, saldoCeroEntrada);
			valoresMap.put(5543L, saldoCeroEntrada);
			valoresMap.put(5544L, saldoCeroEntrada);
			valoresMap.put(5545L, saldoCeroEntrada);
			valoresMap.put(5560L, saldoCeroEntrada);
			valoresMap.put(5590L, saldoCeroEntrada);
			valoresMap.put(5594L, saldoCeroEntrada);			
			valoresMap.put(5743L, saldoCeroSalida);
			valoresMap.put(5744L, saldoCeroSalida);
			valoresMap.put(5745L, saldoCeroSalida);
			valoresMap.put(5760L, saldoCeroSalida);
			valoresMap.put(5790L, saldoCeroSalida);
			valoresMap.put(5794L, saldoCeroSalida);
			//valoresMap.put(6128L, saldoCeroSalida);
			//valoresMap.put(6129L, saldoCeroSalida);
			//valoresMap.put(6130L, saldoCeroSalida);
			//valoresMap.put(6145L, saldoCeroSalida);
			//valoresMap.put(6175L, saldoCeroSalida);
			//valoresMap.put(6179L, saldoCeroSalida);			
			
			
			return generarLayout(424L, valoresMap);

		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","al generar contenido de reporte R04 A-0424");
		}
	}
	
	
	
	
	/**
	 * 
	 * @param idReporte
	 * @param valoresMap
	 * @return
	 * @throws FinanMadridException
	 */
	private List<RptCNBV> generarLayout(Long idReporte, Map<Long,Object> valoresMap) throws FinanMadridException {
		log.debug("Generar contenido de reportes R04 411 a 424...");
		try {
			
			List<RptCNBV> reporteList = new ArrayList<RptCNBV>();
			
			for (Long cveConcepto : valoresMap.keySet()) {
				Object pojo = valoresMap.get(cveConcepto);
								
				List<FmatfTRptCnbvGuia> guiaList = (List<FmatfTRptCnbvGuia>) findByProperties(FmatfTRptCnbvGuia.class, "fmatfTCatCnbvReportes.cveSubreporte = ? and fmatfTCatCnbvConceptos.idCnbvConceptos = ? and campo is not null order by idCnbvGuia", idReporte, cveConcepto);								
				for (FmatfTRptCnbvGuia catGuia : guiaList) {
					reporteList.add(crearRptCNBV(catGuia, pojo));
				}
			}
			reporteList.addAll(generarLayoutCeros(idReporte));
			return reporteList;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","al Generar contenido de reporte R04 411 a 424...");
		}
	}
	
	
	/**
	 * 
	 * @param idReporte
	 * @return
	 * @throws FinanMadridException
	 */
	private List<RptCNBV> generarLayoutCeros(Long idReporte) throws FinanMadridException {
		log.debug("Generando layout en ceros...");
		try {
			List<RptCNBV> reporteList = new ArrayList<RptCNBV>();
			List<FmatfTRptCnbvGuia> guiaList = (List<FmatfTRptCnbvGuia>) findByProperties(FmatfTRptCnbvGuia.class, "fmatfTCatCnbvReportes.cveSubreporte = ? and campo is null order by idCnbvGuia", idReporte);
			for (FmatfTRptCnbvGuia catGuia : guiaList) {
				reporteList.add(crearRptCNBV(catGuia, null));
			}
			return reporteList;
		} catch (Exception e) {
			log.error(e);
			throw new FinanMadridException(e,"error.general","Al generar layout en ceros");
		}
	}
	
	
	/*
	 * 
	 */
	private RptCNBV crearRptCNBV(FmatfTRptCnbvGuia catGuia, Object pojo) throws FinanMadridException {
		log.debug("Generando layout en ceros...");
		try {
			RptCNBV rptCNBV = new RptCNBV();
			
			StringBuilder concepto = new StringBuilder();
			concepto.append(catGuia.getFmatfTCatCnbvConceptos().getNivel1());
			concepto.append(catGuia.getFmatfTCatCnbvConceptos().getNivel2());
			concepto.append(catGuia.getFmatfTCatCnbvConceptos().getNivel3());
			concepto.append(catGuia.getFmatfTCatCnbvConceptos().getNivel4());
			concepto.append(catGuia.getFmatfTCatCnbvConceptos().getNivel5());					
			rptCNBV.setConcepto(concepto.toString());
			
			rptCNBV.setMoneda(catGuia.getFmatfTCatCnbvMonedas().getCveMoneda());					
			rptCNBV.setSubReporte(catGuia.getFmatfTCatCnbvReportes().getCveSubreporte());
			rptCNBV.setTipoCartera(catGuia.getFmatfTCatCnbvTipoCartera().getCveTipoCartera());
			rptCNBV.setTipoSaldo(catGuia.getFmatfTCatCnbvTipoSaldo().getCveTipoSaldo());
			
			String campo = catGuia.getCampo();
			if (StringUtils.isNotBlank(campo)) {
				Object dato = Reflex.resolverFormula(pojo, campo);
				
				if (dato != null) {
					BigDecimal valor = new BigDecimal((Double)dato);
					rptCNBV.setDato(Long.valueOf(valor.setScale(0, RoundingMode.HALF_UP).longValue()).toString());
				} else {
					
					Object valor = Reflex.getRMth(pojo, campo);
					if (valor instanceof String){
						rptCNBV.setDato((String)valor);	
					}
				}
			} else {
				rptCNBV.setDato("0");
			}
			return rptCNBV;
		} catch (Exception e) {
			log.error(e);
			throw new FinanMadridException(e,"error.general","Al generar layout en ceros");
		}
	}
	
	

	public void setConsultasCNBVManejador(ConsultasCNBVService consultasCNBVManejador) {
		this.consultasCNBVManejador = consultasCNBVManejador;
	}

}
