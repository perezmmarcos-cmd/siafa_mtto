package org.fmm.logger.impl;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang.StringUtils;
import org.apache.struts.action.Action;
import org.apache.struts.actions.DispatchAction;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;

import finanmadrid.actions.HomeAction;
import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.filters.Filter;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.servicios.CatalogosServiceImpl;
import finanmadrid.persistencia.servicios.FilterServiceImpl;

/**
 * 
 * @author AMARROQUIN
 * 
 */
@Aspect
public class LoggerAOP {

	@Around("execution(* finanmadrid..*.*(..))")
	public Object imprimirLog(ProceedingJoinPoint jp) throws Throwable {
		
		Object value = null;
		long time = System.currentTimeMillis();
		Class<?> clase = jp.getSourceLocation().getWithinType();
		
		Object[] args = jp.getArgs();
		value = jp.proceed(args);
		
		String ip = obtenerIP(args);
		String metodo = jp.getSignature().getName();
		String usuario = obtenerUsuario(args);
		
		if (DispatchAction.class.isAssignableFrom(clase) || Action.class.isAssignableFrom(clase)) {
			metodo = metodoAction(clase,metodo, args);
		} else if (FilterServiceImpl.class.equals(clase)) {
			metodo = metodoFilterService(metodo, args);
		} else if (CatalogosServiceImpl.class.equals(clase)) {
			metodo = metodoCatalogoService(metodo, args);
		}
		
		
		Log log = LogFactory.getInstance(clase);
		if (StringUtils.isNotBlank(ip)) {
			log.info(ip, usuario, metodo, time);
		} else {
			log.info(usuario, metodo, time);	
		}
		
		return value;
	}
	
	private String obtenerIP(Object[] args) {
		String ip = null;
		for (Object object : args) {
			if (object instanceof HttpServletRequest) {
				HttpServletRequest request = (HttpServletRequest) object;
				ip = request.getRemoteAddr();
			}
		}
		return ip;
	}
	private String obtenerUsuario(Object[] args) {
		String usuario = "";
		for (Object object : args) {
			if (object instanceof BaseForm) {
				BaseForm forma = (BaseForm) object;

				if (StringUtils.isNotBlank(forma.getUsr())) {
					usuario = forma.getUsr();
				}
			} else if (object instanceof CatUsuarios) {
				usuario = ((CatUsuarios) object).getUsuario(); 
			} 
		}
		return usuario;
	}
	
	private String metodoAction(Class<?> clase, String metodo, Object[] args) {
		String mensaje = metodo;
		
		for (Object object : args) {
			if (object instanceof BaseForm) {
				BaseForm forma = (BaseForm) object;

				if (StringUtils.isNotBlank(forma.getOp())) {
					if (HomeAction.class.isAssignableFrom(clase) && "init".equals(forma.getOp()) && forma.getPantallaBean() != null) {
						mensaje = forma.getOp() + " \""+ forma.getPantallaBean().getTitulo()+ "\""; 
					} else if (StringUtils.isNotBlank(forma.getSubOp())) {
						mensaje = forma.getOp() + " " +forma.getSubOp();
					} else {
						mensaje = forma.getOp();
					}
					
				} 
			}
		}
		return mensaje;
	}
	
	private String metodoCatalogoService(String metodo, Object[] args) {
		String mensaje = metodo;
		for (Object object : args) {
			if (object instanceof Class<?>) {
				mensaje += " " + object.toString().replaceAll("class ",""); 
			}
		}
		return mensaje;
	}
	
	private String metodoFilterService(String metodo, Object[] args) {
		String mensaje = metodo;
		for (Object object : args) {
			if (object instanceof Filter) {
				mensaje += " " + object.getClass().getSimpleName(); 
			}
		}
		return mensaje;
	}


}