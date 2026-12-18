package finanmadrid.dominio.expedientes;

import java.util.Date;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;

import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.DetCobros;
import finanmadrid.persistencia.pojo.Operaciones;

/**
 * 
 * @author AMARROQUIN
 * 
 */
@Aspect
public class ExpedientesBitActividadAOP {
	
	private ExpedientesBitActividadService expedientesBitActividadManejador;
	
	/**
	 * 
	 * El idOper es un parametro escencial para el registro de la bitacora y necesariamente tendra que ser ubicacion como 1er parametro para que este aspecto funcione correctamente. 
	 * 
	 * @param jp
	 * @return
	 * @throws Throwable
	 */
	@Around("execution(* finanmadrid.dominio.expedientes.ExpedientesService.guardarExpediente(..)) "
				+ " || execution(* finanmadrid.dominio.expedientes.ExpedientesService.guardarExpedienteCibanco(..)) ")
	public Object registrarCarga(ProceedingJoinPoint jp) throws Throwable {
		
		Object[] args = jp.getArgs();
		Long idUsuario = obtenerIdUsuario(args);
		Long idProsOper = Long.valueOf((String) args[0]);		
		String nombreExpediente = (String) args[2];
		Long idCatExpediente = (Long) args[4];
//		InputStream archivo = (InputStream) args[3];
		int tamanioExpediente = (Integer)args[6];
		
	
		Long idBitacora = expedientesBitActividadManejador.guardarInicioRegistro(idProsOper, idCatExpediente, nombreExpediente, tamanioExpediente, idUsuario);
				
		Object value = jp.proceed(args);
		
		expedientesBitActividadManejador.guardarFinalRegistro(idBitacora);
		
		return value;
	}
	
//	/**
//	 * 
//	 * El idOper es un parametro escencial para el registro de la bitacora y necesariamente tendra que ser ubicacion como 1er parametro para que este aspecto funcione correctamente. 
//	 * 
//	 * @param jp
//	 * @return
//	 * @throws Throwable
//	 */
//	@Around("execution(* finanmadrid.dominio.expedientes.ExpedientesService.descargarExpediente(..)) ")
//	public Object registrarDescarga(ProceedingJoinPoint jp) throws Throwable {
//		
//		Object[] args = jp.getArgs();
//		Long idUsuario = obtenerIdUsuario(args);
//		
//		Long idProsOper = Long.valueOf((String) args[0]);		
//		String nombreExpediente = (String) args[2];
//		String categoria = (String) args[4];
//		InputStream archivo = (InputStream) args[3];
//		Double tamanioExpediente = ArchivoUtil.obtenerTamanioArchivo(archivo);
//		Long idBitacora = expedientesBitActividadManejador.guardarInicioRegistro(idProsOper, categoria, nombreExpediente, tamanioExpediente, idUsuario);
//				
//		Object value = jp.proceed(args);
//		Expediente expediente = (Expediente) value;
//		
//		
//		return value;
//	}
	
	
	/**
	 * Obtiene fecha de cobro de los parametros incluidos en la firma del metodo
	 * 
	 * @param args
	 * @return
	 */
	private Date obtenerFechaCobro(Object[] args) {
		Date fechaCobro = new Date();
		for (Object object : args) {
			 if (object instanceof DetCobros) {
				fechaCobro = ((DetCobros) object).getCobros().getFechaCobro();
				break;
			} 
		}
		return fechaCobro;
	}
	
	/**
	 * Obtiene idOper de los parametros incluidos en la firma del metodo
	 * 
	 * @param args
	 * @return
	 */
	private Long obtenerSolicitu(Object[] args) {
		Long idOper = (Long) args[0];
		
		for (Object object : args) {
			 if (object instanceof Operaciones) {
				 idOper = ((Operaciones) object).getIdOper(); 
				break;
			} 
		}
		return idOper;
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
			if (object instanceof BaseForm) {
				BaseForm forma = (BaseForm) object;
				if (forma.getIdUsr() != null) {
					idUsuario = forma.getIdUsr();
					break;
				}
			} else if (object instanceof CatUsuarios) {
				idUsuario = ((CatUsuarios) object).getIdUsuario(); 
				break;
			} 
		}
		return idUsuario;
	}


	public ExpedientesBitActividadService getExpedientesBitActividadManejador() {
		return expedientesBitActividadManejador;
	}

	public void setExpedientesBitActividadManejador(ExpedientesBitActividadService expedientesBitActividadManejador) {
		this.expedientesBitActividadManejador = expedientesBitActividadManejador;
	}
	
}