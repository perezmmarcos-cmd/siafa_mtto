package org.fmm.aop;

import java.util.List;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;

import finanmadrid.constantes.ConstantesContable.DireccionContable;
import finanmadrid.dominio.cobros.ConsultaCobrosService;
import finanmadrid.dominio.consultas.ConsultaDetalleOperacionService;
import finanmadrid.dominio.consultas.EstadoCuentaService;
import finanmadrid.persistencia.pojo.DetCobros;
import finanmadrid.persistencia.pojo.SqlSaldosAmortiza;
import finanmadrid.persistencia.pojo.cobros.SqlCobroAplicado;

/**
 * 
 * @author AMARROQUIN
 *
 */
@Aspect
public class EstadoCuentaAOP {
	
	private EstadoCuentaService estadoCuentaManejador;
	private ConsultaCobrosService consultaCobrosManejador; 
	private ConsultaDetalleOperacionService consultaDetalleOperacionManejador;

	/**
	 * @param pjp
	 * @return
	 * @throws Throwable
	 */
	@Around("execution(* finanmadrid.dominio.cobros.AplicacionCobrosDetalleService.ejecutarAplicacionDeCobro(..)) ")
	public Object registrarCobro(ProceedingJoinPoint pjp) throws Throwable {

		
		Object output = pjp.proceed();
		
		Object[] args = pjp.getArgs();
		DetCobros detCobro = (DetCobros) args[0];
		List<SqlCobroAplicado> cobrosAplicadosList = consultaCobrosManejador.consultarCobrosAplicados(detCobro.getIdDetCobro());
		for (SqlCobroAplicado sqlCobroAplicado : cobrosAplicadosList) {
			estadoCuentaManejador.guardarMovimiento(sqlCobroAplicado, DireccionContable.ORDINARIO.getId());
		}
		return output;
		
	}

	@Around("execution(* finanmadrid.dominio.procesos.cobros.ReversoDetalleCobrosService.ejecutarReverso(..)) ")
	public Object registrarReverso(ProceedingJoinPoint pjp) throws Throwable {
		
		Object[] args = pjp.getArgs();
		Long idDetCobro = (Long) args[1];
		
		List<SqlCobroAplicado> cobrosAplicadosList = consultaCobrosManejador.consultarCobrosAplicados(idDetCobro);		
		
		Object output = pjp.proceed();
		
		if (!cobrosAplicadosList.isEmpty()) {
			for (SqlCobroAplicado sqlCobroAplicado : cobrosAplicadosList) {
				if(sqlCobroAplicado != null){
					SqlSaldosAmortiza sqlSaldosAmortiza = consultaDetalleOperacionManejador.obtenerDatosXnoDevengar(sqlCobroAplicado.getIdOper());
					if (sqlSaldosAmortiza != null) {
						sqlCobroAplicado.setSaldoCapNoVencido(sqlSaldosAmortiza.getNoDevengado());
						sqlCobroAplicado.setSaldoCapVencido(sqlSaldosAmortiza.getVencido());
						estadoCuentaManejador.guardarMovimiento(sqlCobroAplicado, DireccionContable.REVERSO.getId());
					}
				}
			}
		}
		
		return output;
		
	}
	
	
	public Object registrarAlta(ProceedingJoinPoint pjp) throws Throwable {
		Object output = pjp.proceed();
		return output;
	}


	public void setEstadoCuentaManejador(EstadoCuentaService estadoCuentaManejador) {
		this.estadoCuentaManejador = estadoCuentaManejador;
	}

	public void setConsultaCobrosManejador(ConsultaCobrosService consultaCobrosManejador) {
		this.consultaCobrosManejador = consultaCobrosManejador;
	}

	public void setConsultaDetalleOperacionManejador(ConsultaDetalleOperacionService consultaDetalleOperacionManejador) {
		this.consultaDetalleOperacionManejador = consultaDetalleOperacionManejador;
	}
	
}