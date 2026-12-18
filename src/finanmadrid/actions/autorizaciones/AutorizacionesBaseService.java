package finanmadrid.actions.autorizaciones;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.autorizaciones.AutorizacionBaseForm;

public interface AutorizacionesBaseService {

	/**
	 * Instrucciones requeridas para preparar el ambiénte de la operación a ejecutar 
	 * 
	 * @param aperturaform
	 * @param session
	 * @param request
	 * @param response
	 * @throws FinanMadridException
	 * @throws Exception
	 */
	 void preOperacion(AutorizacionBaseForm autorizacionBaseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException;
	
	/**
	 * Configura un conjunto de operaciones a seleccionar mediante el atributo op del objecto aperturaform 
	 * 
	 * @param aperturaform
	 * @param session
	 * @param request
	 * @param response
	 * @throws ValidationException
	 * @throws FinanMadridException
	 * @throws Exception
	 */
	void ejecutarOperacion(AutorizacionBaseForm autorizacionBaseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws ValidationException, FinanMadridException;
	
	/**
	 * Instrucciones que cirran la ejecución de la operación 
	 * 
	 * @param aperturaform
	 * @param session
	 * @param request
	 * @param response
	 * @throws FinanMadridException
	 * @throws Exception
	 */
	void postOperacion(AutorizacionBaseForm autorizacionBaseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException;
}
