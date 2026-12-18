package finanmadrid.dominio.solicitud.solicitante.fisico;

import java.util.Date;
import java.util.List;

import finanmadrid.beans.cliente.ClienteBean;
import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.AperturaConstantes.TipoAccesorio;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.pojo.Fisicas;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.ProspectosFisicos;
import finanmadrid.persistencia.pojo.RefBancarias;
import finanmadrid.persistencia.pojo.SqlDomicilios;
import finanmadrid.persistencia.pojo.SqlTelefonos;
import finanmadrid.persistencia.pojo.cliente.SqlProspectosFisicos;

/**
 * 
 * @author amarroqu
 */
public interface SolicitantePFService {

	/**
	 * Regresa persona fisica (Fisicas) filtrado por su RFC
	 * 
	 * @param rfc
	 * @return
	 * @throws FinanMadridException
	 */
	public Fisicas getFisicoByRfc(final String rfc) throws FinanMadridException;

	/**
	 * 
	 * Regresa persona fisica (Fisicas) filtrado por datos de la solicitud
	 * 
	 * @param prospectoOperacion
	 * @param idPersona
	 * @param tipoAccesorio
	 * @param idRol
	 * @return
	 * @throws FinanMadridException
	 */
	public Fisicas getFisico(final Long idProsOper, final Long idPersona, final TipoAccesorio tipoAccesorio, final Rol rol) throws FinanMadridException;

	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public ClienteBean consultarTitular(final Long idProsOper) throws FinanMadridException;
	
		/**
	 * 
	 * Regresa un objeto ClienteBean con información del aval
	 * 
	 * @param idProsOper
	 * @param idPersona
	 * @return
	 * @throws FinanMadridException
	 */
	public ClienteBean consultarAval(final Long idProsOper, final Long idPersona) throws FinanMadridException;
	
	/**
	 * Regresa informacion adicional de persona fisica (ProspectoFisico) filtrado por datos de la solicitud
	 * 
	 * @param prospectoOperacion
	 * @param idPersona
	 * @param idRol
	 * @return
	 * @throws FinanMadridException
	 */
	public ProspectosFisicos consultarProspectosFisico(final ProspectoOperaciones prospectoOperacion, final Long idPersona, final Long idRol) throws FinanMadridException;

	/**
	 * Regresa una lista de referencias bancarias.
	 * 
	 * @param prospectoOperaciones
	 * @param idPersona
	 * @param tipoPersona
	 * @param rol
	 * @return
	 * @throws FinanMadridException
	 */
	public List<RefBancarias> consultarRefBancarias(final ProspectoOperaciones prospectoOperaciones, final Long idPersona, final TipoPersona tipoPersona, final Rol rol) throws FinanMadridException;

	/**
	 * 
	 * @param idProsOper
	 * @param tipoPersona
	 * @param idPersona
	 * @param idPersonaAnterior
	 * @param rol
	 * @throws FinanMadridException
	 */
	public void guardarTraspasoAccesoriosEntreClientes(Long idProsOper, TipoPersona tipoPersona, Long idPersona, Long idPersonaAnterior, Rol rol) throws FinanMadridException;
	
	/**
	 * 
	 * @param prospectoFisicoVO
	 * @return
	 * @throws FinanMadridException
	 */
	public ProspectosFisicos guardarProspectoFisico(SqlProspectosFisicos prospectoFisicoVO) throws FinanMadridException;
	
	/**
	 * 
	 * @param idProsOper
	 * @param rol
	 * @param clienteBean
	 * @param prospectoFisicoVO
	 * @param domicilioVO
	 * @param domicilioAntVO
	 * @param telefonoCasaVO
	 * @param telefonoOtroVO
	 * @param telefonoFaxVO
	 * @return
	 * @throws FinanMadridException
	 */
	public Long guardarSolicitantePF(
			
			
			Long Anios_residencia,
			Date Fecha_vencimi_forma_mig, 
			Date Fecha_vencimi_pasap,
			Long Id_documento_migratorio, 
			Long Id_tipo_residencia,
			String Numero_docum_migratorio, 
			String Num_ident_fiscal,
			String Num_pasaporte, 
			Long IdProsOper, 
			Long Pais_que_asigna,
			String Residencia_en_pais,
			String EstadoExtranjero,
			
			
			
			final Long idProsOper, Rol rol,ClienteBean clienteBean, SqlProspectosFisicos prospectoFisicoVO, SqlDomicilios domicilioVO, SqlDomicilios domicilioAntVO, SqlTelefonos telefonoCasaVO, SqlTelefonos telefonoOtroVO
			, SqlTelefonos telefonoFaxVO, Long idUsurio
			, String isActividadEmpresarial
			, Long claveBanxico
	) throws ValidationException, FinanMadridException;	

















}
