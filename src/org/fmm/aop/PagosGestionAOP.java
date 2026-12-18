/** Clase que implementa metodo para eliminar la gestion de pagos.
 * 
 * @version 1.0.0 02/12/2011
 */

package org.fmm.aop;

import org.aspectj.lang.annotation.Aspect;

import finanmadrid.dominio.cobranza.SegCobraService;

@Aspect
public class PagosGestionAOP {
	
	private SegCobraService segCobraManejador;
//
//	@Pointcut("execution(* finanmadrid.dominio.cobros.AplicacionCobrosManejador.ejecutarAplicacionCobrosEnLote(..))")
//	public void pagoGestionMethods(){}
//	
//	@After("pagoGestionMethods()")
//	public void provisionPagoTargetMethod(JoinPoint jp)
//	{
//		Logger.log(Logger.INFO, "pagoGestionMethods");
//		segCobraManejador.eliminarGestionPagos();
//	}
//	
	public SegCobraService getSegCobraManejador() {
		return segCobraManejador;
	}

	public void setSegCobraManejador(SegCobraService segCobraManejador) {
		this.segCobraManejador = segCobraManejador;
	}
	
}
