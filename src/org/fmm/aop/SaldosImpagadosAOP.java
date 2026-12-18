package org.fmm.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;

import finanmadrid.dominio.SiafaService;
import finanmadrid.dominio.procesos.cobros.SaldosImpagadosService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.pojo.DetCobros;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.SqlSaldosImpagados;

/**
 * 
 * @author AMARROQUIN
 *
 */
@Aspect
public class SaldosImpagadosAOP {
	
	private SaldosImpagadosService saldosImpagadosManejador;
	private SiafaService siafaManejador;
	

	/**
	 * @param pjp
	 * @return
	 * @throws Throwable
	 */
	@Around("execution(* finanmadrid.dominio.cobros.AplicacionCobrosDetalleService.ejecutarAplicacionDeCobro(..)) "
			+ " || execution(* finanmadrid.dominio.procesos.cobros.ReversoDetalleCobrosService.ejecutarReverso(..)) ")
	public Object registrarSaldoImpagado(ProceedingJoinPoint pjp) throws Throwable {
		Object output = pjp.proceed();
		Object[] args = pjp.getArgs();
		
		Long idOper = obtenerIdOper(args);
		
		SqlSaldosImpagados saldosImpagados = saldosImpagadosManejador.consultar(idOper);
		
		if (saldosImpagados == null) {
			saldosImpagadosManejador.eliminar(idOper);
		} else {
			saldosImpagadosManejador.guardar(saldosImpagados);
		}
		return output;
	}

	private Long obtenerIdOper(Object[] args) throws FinanMadridException {
		Long idOper = null;
		Object param = args[0];
		
		if ( param instanceof DetCobros) {
			DetCobros detCobro = (DetCobros) param;
			idOper = (Long) siafaManejador.findUniqueByProperty(UniqueOperation.max("idOper"), "referenciaUnica", detCobro.getReferencia(), Operaciones.class);
		} else {
			idOper = (Long) param;
		}
		return idOper;
	}
	

	public void setSaldosImpagadosManejador(SaldosImpagadosService saldosImpagadosManejador) {
		this.saldosImpagadosManejador = saldosImpagadosManejador;
	}

	public void setSiafaManejador(SiafaService siafaManejador) {
		this.siafaManejador = siafaManejador;
	}
	
}