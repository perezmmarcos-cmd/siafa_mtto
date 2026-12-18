package org.fmm.aop;

import javax.servlet.http.HttpServletRequest;

import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionMessage;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.fmm.procesos.ProcesosActivos;

import finanmadrid.constantes.SiafaConstantes.ProcesoNegocio;
import finanmadrid.dominio.procesos.ProcesosActivosService;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.pojo.CatUsuarios;

/**
 * 
 * @author AMARROQUIN
 * 
 */
@Aspect
public class SerializadorProcesosAOP {
	
	private ProcesosActivosService procesosActivosManejador;
	
	@Around("execution(* finanmadrid.dominio.cobros.AplicacionCobrosBatchService.aplicarCobrosEnLote(..)) ")
	public void validarProcesoActivoCobros(ProceedingJoinPoint jp) throws Throwable {
		
		Object[] args = jp.getArgs();
		
		Long idUsuario = obtenerIdUsuario(args);
		ProcesosActivos procesoActivo = procesosActivosManejador.consultarProcesoActivo(ProcesoNegocio.APLICACION_COBROS_LOTE.getId());
		if (procesoActivo != null) {
			throw new ValidationException("error.validacion","El usuario "+ procesoActivo.getCatUsuarios().getUsuario()+" inició la ejecución del proceso a las "+procesoActivo.getInicio()+", intentelo mas tarde.");
		}
		
		procesoActivo = procesosActivosManejador.guardarInicioProceso(ProcesoNegocio.APLICACION_COBROS_LOTE.getId(), idUsuario);
		
		jp.proceed(args);
		
		procesosActivosManejador.guardarFinalizarProceso(procesoActivo.getId());
			
	}
	

	@Around("execution(* finanmadrid.comun.dominio.buroCredito.BuroCreditoService.consultaBuroOriginal(..)) " +
			"||execution(* finanmadrid.comun.dominio.buroCredito.BuroCreditoService.consultaBuroPorAutenticacion(..))")
	public Object validarProcesoActivoConsultaBuro(ProceedingJoinPoint jp) throws Throwable {
		
		Object[] args = jp.getArgs();
		Object value = null;
		BaseForm forma = obtenerForma(args);
		
		Long idUsuario = obtenerIdUsuario(args);
//		System.out.println("Entro  a validar el proceso:");
		
		ProcesosActivos procesoActivo = procesosActivosManejador.consultarProcesoActivo(ProcesoNegocio.CONSULTAR_BURO_CREDITO.getId(),idUsuario);
		if (procesoActivo == null) {
//		System.out.println("no encontro proceso activo ");
			procesoActivo = procesosActivosManejador.guardarInicioProceso(ProcesoNegocio.CONSULTAR_BURO_CREDITO.getId(),"CONSULTA_BC_APERTURA", idUsuario);
			
			value = jp.proceed(args);
			
			procesosActivosManejador.guardarFinalizarProceso(procesoActivo.getId());
		
		} else {
			forma.setOp("Error");
			forma.getErrores().add(ActionErrors.GLOBAL_MESSAGE, new ActionMessage("error.validacion","Se detectó un proceso de generación de reporte previo que no ha concluido, intentar más tarde."));
			value = jp.proceed(args);
		}
		return value;
		
	}
	
	
	
//	@Around("execution(* finanmadrid.actions.MenuSiafaAction.execute(..)) " +
//			"|| execution(* finanmadrid.actions.SiafaBaseAction.execute(..)) ")
	@Around("execution(* finanmadrid.actions.MenuSiafaAction.execute(..)) " +
			"|| execution(* finanmadrid.actions.SiafaBaseAction.execute(..)) ")
	public Object validarProcesoActivoReportes(ProceedingJoinPoint jp) throws Throwable {
		Object value = null;
		Object[] args = jp.getArgs();
		
		BaseForm forma = obtenerForma(args);
		
		if (forma != null && "generarArchivo".equals(forma.getOp())) {
			Long idUsuario = obtenerIdUsuario(args);
			
			ProcesosActivos procesoActivo = procesosActivosManejador.consultarProcesoActivo(ProcesoNegocio.GENERACION_ARCHIVO_EXCEL.getId(),idUsuario);
			if (procesoActivo == null) {
			
				procesoActivo = procesosActivosManejador.guardarInicioProceso(ProcesoNegocio.GENERACION_ARCHIVO_EXCEL.getId(),forma.getSubOp(), idUsuario);
				
				value = jp.proceed(args);				

				procesosActivosManejador.guardarFinalizarProceso(procesoActivo.getId());
			
			} else {
				forma.setOp("ErrorProcesoActivo");
				forma.getErrores().add(ActionErrors.GLOBAL_MESSAGE, new ActionMessage("error.validacion","Se detectó un proceso de generación de reporte previo que no ha concluido, intentar más tarde."));
				value = jp.proceed(args);
			}

		} else {
			value =  jp.proceed(args);
		}
		return value;
	}
	
	private BaseForm obtenerForma(Object[] args) {
		BaseForm forma = null;
		for (Object object : args) {
			if (object instanceof BaseForm) {
				forma = (BaseForm) object;
			} 
		}
		return forma;
	}
	
	
	
	/**
	 * Regresa el identificador del usuario que registro la operacion
	 * 
	 * @param args
	 * @return
	 */
	private Long obtenerIdUsuario(Object[] args) {
		Long idUsuario = null;
		for (Object object : args) {
			if (idUsuario == null && object instanceof BaseForm) {
				BaseForm forma = (BaseForm) object;
				if (forma.getIdUsr() != null) {
					idUsuario = forma.getIdUsr();
					break;
				}
			} 
			
			if (idUsuario == null && object instanceof CatUsuarios) {
				idUsuario = ((CatUsuarios) object).getIdUsuario(); 
				break;
			} 
			
			if (idUsuario == null && object instanceof HttpServletRequest) {
				HttpServletRequest request = (HttpServletRequest) object; 
				CatUsuarios usuarios = (CatUsuarios) request.getSession().getAttribute("ctUsr");
				idUsuario = usuarios.getIdUsuario();
				break;
			}
		}
		return idUsuario;
	}


	public void setProcesosActivosManejador(ProcesosActivosService procesosActivosManejador) {
		this.procesosActivosManejador = procesosActivosManejador;
	}
	


	
}