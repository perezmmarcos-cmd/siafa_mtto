package finanmadrid.dominio.catalogos;

import finanmadrid.exceptions.FinanMadridException;

public interface ControlSesionesService {
	
	
	/**
	 * obtener si la sesion esta ocupada o no
	 * @param idUsuario
	 * @return
	 * @throws FinanMadridException
	 */
//	public Long obtenerTotalSesiones(final Long idUsuario) throws FinanMadridException ;
	
	/**
	 * obtiene el numero de preguntas que ha guadado el usuario
	 * @param idUsuario
	 * @return
	 * @throws FinanMadridException
	 */
	public int obtenerTotalPreguntas(Long idUsuario)throws FinanMadridException;
	
	/**
	 * DETERMINA SI SE GUARDA UN UNO(SESION OCUPADA) EN BASE DE DATOS
	 * @param idUsuario
	 * @param idNumeroSesiones
	 * @return
	 * @throws FinanMadridException
	 */
	public boolean controladorSesiones(Long idUsuario, Long idNumeroSesiones)throws FinanMadridException;
	/**
	 * DETERMINA SI ES POSIBLE ACTUALIZAR A CERO (LIBERA SESION) EN BASE DE DATOS
	 * @param idUsuario
	 * @throws FinanMadridException
	 */
	public void liberarSesiones(Long idUsuario) throws FinanMadridException;
	
	/**
	 * 
	 * @param bitacoraLogeo
	 * @throws FinanMadridException
	 */
//	public void liberarSesiones(FmatfTBitacoraLogeo bitacoraLogeo) throws FinanMadridException;
	
	/**
	 * CONSULTA SI EL NUMERO DEL ATRIBUTO CONTROL_SESIONES ES CERO O UNO EN BD
	 * @param idUsuario
	 * @return
	 * @throws FinanMadridException
	 */
	public Long consultarSesiones(Long idUsuario)throws FinanMadridException;
	/**
	 * GUARDA EL VALOR LONG 1 EN BASE DE DATOS(SESION OCUPADA)
	 * @param idUsuario
	 * @throws FinanMadridException
	 */
	public void guardarSesionesValidas(Long idUsuario, Long idNumeroSesiones)throws FinanMadridException;
	/**
	 * ACTUALIZA EN BASE DE DATOS EL VALOR CERO(SESION DESOCUPADA) EN BASE DE DATOS
	 * @param idUsuario
	 * @throws FinanMadridException
	 */
	public void guardarLimpiandoSesiones(Long idUsuario)throws FinanMadridException;
	/**
	 * UTILIZADO POR CRON PARA QUE EN CASO DE REINICIO DE SERVIDOR DE APLICACIONES SE LIMPIEN TODAS LAS SESIONES
	 * @throws FinanMadridException
	 */
	public void limpiarTotalSesiones()throws FinanMadridException;
	
	/**
	 * GUARDAR UNO O DOS PARA DETERMINAR LA PANTALLA DE PASSWORD X POP-UP(1), CALIFICACION(2), [si el dato es nulo el flujo no paso por estas pantallas]
	 * @param idUsuario
	 * @throws FinanMadridException
	 */
	public void guardarPantallaPassword(Long idUsuario, Long tipoPantalla)throws FinanMadridException;
	
	
	/**
	 * GUARDA NULO PARA DETRMINAR QUE EL PROCESO DE CAMBIO PASSWORD X POO-UP TERMINO
	 * @param idUsuario
	 * @throws FinanMadridException
	 */
	public void guardarPantallaPasswordLimpiar(Long idUsuario)throws FinanMadridException;
	/**
	 * CONSULTA SI EL VALOR DE PANTALLA PASSWORD PARA DETERMINAR SI EL DATO VIENE DE LA CALIFICACION, NO VALIDAR SESION ACTUAL DE USUARIO
	 * @param idUsuario
	 * @return
	 * @throws FinanMadridException
	 */
	public Long consultarPantallaPassword(Long idUsuario)throws FinanMadridException;
	
}
