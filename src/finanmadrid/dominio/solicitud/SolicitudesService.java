/**
 * 
 */
package finanmadrid.dominio.solicitud;

import java.util.Date;

import finanmadrid.beans.cliente.ClienteBean;
import finanmadrid.beans.solicitud.PersonaVentasBean;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.SqlDomicilios;
import finanmadrid.persistencia.pojo.SqlTelefonos;
import finanmadrid.persistencia.pojo.cliente.SqlProspectosFisicos;

/**
 * @author AMARROQUIN
 *
 */
public interface SolicitudesService {

	
	
	
	/**
	 * 
	 * 
	 * @param idProsOper
	 * @param idPersonaAnterior
	 * @param prescriptorVO
	 * @param personaFisicaVO
	 * @param prospectoFisicoVO
	 * @param domicilioVO
	 * @param domicilioAntVO
	 * @param telefonoCasaVO
	 * @param telefonoOtroVO
	 * @param telefonoFaxVO
	 * @throws FinanMadridException
	 */
	public Long guardarSolicitud(final Long idProsOper, PersonaVentasBean prescriptorVO, ClienteBean personaFisicaVO, SqlProspectosFisicos prospectoFisicoVO, SqlDomicilios domicilioVO, SqlDomicilios domicilioAntVO, SqlTelefonos telefonoCasaVO, SqlTelefonos telefonoOtroVO, SqlTelefonos telefonoFaxVO
			
			,Long Anios_residencia
			,Date Fecha_vencimi_forma_mig
			,Date Fecha_vencimi_pasap
			,Long Id_documento_migratorio
			,Long Id_tipo_residencia
			,String Numero_docum_migratorio
			,String Num_ident_fiscal
			,String Num_pasaporte
			,Long IdProsOper
			,Long Pais_que_asigna
			,String Residencia_en_pais
			,String EstadoEXtranjero
			,Long idUsuario
			,String isActividadEmpresarial
			,Long claveBanxico
	) throws ValidationException, FinanMadridException;
	
	
	/**
	 * 
	 * @param idProsOper
	 * @param idPersonaVentas
	 * @param rfcCliente
	 * @return
	 * @throws FinanMadridException
	 */
	public ProspectoOperaciones guardarSolicitud(final Long idProsOper, Long idPersonaVentas, String rfcCliente, Long idUsuario) throws FinanMadridException;

	
	
	/**
	 * Verifica y Actualiza el Estatus de la Operacion
	 * 
	 * @param idProsOper
	 * @param tipoPersona
	 * @param idUsuario
	 * @throws FinanMadridException
	 */
	public void guardarCambioEstatusIngresada(Long idProsOper, final TipoPersona tipoPersona, final Long idUsuario) throws FinanMadridException;

	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public boolean verificaInfTitularFisica(final Long idProsOper) throws FinanMadridException;
	
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public boolean verificaInfTitularMoral(final Long idProsOper) throws FinanMadridException;
	
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public boolean verificaDatosOperacion(Long idProsOper) throws FinanMadridException;
	
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public boolean verificaInfAccionistas(Long idProsOper) throws FinanMadridException;

	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public boolean verificaFiadorAvalista(final Long idProsOper) throws FinanMadridException;
	
	/**
	 * Verifica si el rfc dado, ya ha sido registrada en la solicitud 
	 * 
	 * @param idProsOper
	 * @param idPersona
	 * @param tipoPersona
	 * @param rfc
	 * @return
	 * @throws FinanMadridException
	 */
	public  boolean existeEnLaMismaOperacion(Long idProsOper, Long idPersona, Long tipoPersona,String rfc) throws FinanMadridException;
	
	/**
	 * Verifica si el rfc dado, se registró en otra solicitud
	 * 
	 * @param idProsOper
	 * @param tipoPersona
	 * @param rfc
	 * @return
	 * @throws FinanMadridException
	 */
	public  boolean existeEnOtraOperacion(Long idProsOper, Long tipoPersona, String rfc) throws FinanMadridException;


	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public boolean consultarPerfilesRestructuranImpresos(final Long idProsOper) throws FinanMadridException;
	
	/**
	 * 
	 * @param idCotizacionSeguro
	 * @param idProsOper
	 * @throws FinanMadridException
	 */
	public void guardarViculoCotizacionSeguroCotizaciones(Long idCotizacionSeguro, Long idProsOper);
	
	/**
	 * 
	 * @param idCotizacionSeguro
	 * @param idProsOper
	 * @throws FinanMadridException
	 */
	public void guardarVinculoCotizacionSeguroSolicitud(final Long idCotizacionSeguro, final Long idProsOper) ;
	


	
}
