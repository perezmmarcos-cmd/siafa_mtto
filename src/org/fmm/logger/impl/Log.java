package org.fmm.logger.impl;

/**
 * 
 * 
 * @author AMARROQUIN
 * @version 1.0.0
 * @since 2015/10/23
 */
public interface Log {

	
	public void info(String mensaje);

	public void info(String mensaje, ProcesosLog proceso);
	
	public void info(String usuario, String mensaje);
	
	public void info(String usuario, String mensaje, long tiempo);
	
	public void info(String ip, String usuario, String mensaje, long tiempo);
	
	public void warn(String mensaje);
	
	public void debug(String mensaje);
	

	/**
	 * 
	 * @param arg0
	 */
	public void error(Object arg0);
	
	/**
	 * 
	 * @param arg0
	 * @param te
	 */
	public void error(Object arg0, Throwable te);

	/**
	 * 
	 * @param arg0
	 */
	public void fatal(Object arg0);

	/**
	 * 
	 * @param arg0
	 */
	public void trace(Object arg0);
}
