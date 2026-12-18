package finanmadrid.dominio.consultas;

import java.util.List;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.Beneficiarios;
import finanmadrid.persistencia.pojo.InfJuridica;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.VwConsultaAvales;

public interface ActualizarRfcCurpService {
	
	/**
	 * 
	 * @param idProsOPer
	 * @param curp
	 * @throws FinanMadridException
	 */
	public void guardarCurpAvales(Long idProsOPer,String curp, Long idPersona) throws FinanMadridException;
	/**
	 * 
	 * @param idProsOPer
	 * @param curp
	 * @throws FinanMadridException
	 */
	public void guardarCurp(Long idProsOPer, String curp) throws FinanMadridException;


	/**
	 * 
	 * @param idPersona
	 * @param idProsOPer
	 * @param rfc
	 * @param idRol
	 * @throws FinanMadridException
	 */
	public void guardarRfcNaturalFisicoMoral(Long idPersona, Long idProsOPer, String rfc, Long idRol) throws FinanMadridException;
	/**
	 * 
	 * @param idProsOPer
	 * @return
	 * @throws FinanMadridException
	 */
	public String obtenerRfc(Long idProsOPer) throws FinanMadridException;
	/**
	 * 
	 * @param idProsOPer
	 * @return
	 * @throws FinanMadridException
	 */
	public String obtenerCurp(Long idProsOPer) throws FinanMadridException;
	/**
	 * 
	 * @param idProsOPer
	 * @param rfc
	 * @return
	 * @throws FinanMadridException
	 */
	public Long determinarRfcExistenteMorales(String rfc)throws FinanMadridException;
	
	/**
	 * 
	 * @param idProsOPer
	 * @param rfc
	 * @return
	 * @throws FinanMadridException
	 */
	public Long determinarRfcExistenteFisicas(String rfc)throws FinanMadridException;
	
	/**
	 * 
	 * @param idProsOPer
	 * @return
	 * @throws FinanMadridException
	 */
	public Long determinarFisicoMoral(Long idProsOPer)throws FinanMadridException;
	
	/**
	 * 
	 * @param idPersona
	 * @param rfc
	 * @throws FinanMadridException
	 */
	public void guardarRfcProspecto(Long idPersona,String rfc) throws FinanMadridException;
	
	/**
	 * 
	 * @param idProsOper
	 * @param idPersona
	 * @param rfc
	 * @param idPersonaAactualizar
	 * @param listaProspecto
	 * @param idRol
	 * @throws FinanMadridException
	 */
	public void guardarRfcFisicas(Long idProsOper, Long idPersona,String rfc, Long idPersonaAactualizar,List<Prospecto> listaProspecto, Long idRol) throws FinanMadridException;
	
	/**
	 * 
	 * @param idProsOper
	 * @param rfc
	 * @param idPersonaAactualizar
	 * @param listaProspecto
	 * @param idRol
	 * @throws FinanMadridException
	 */
	public void guardarRfcMorales(Long idProsOper, String rfc, Long idPersonaAactualizar,List<Prospecto> listaProspecto, Long idRol) throws FinanMadridException;
	
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public Long consultarIdPersonaActualizarFisicas(Long idProsOper)throws FinanMadridException;
	
	/**
	 * 
	 * @param idProsOper
	 * @param idRol
	 * @return
	 * @throws FinanMadridException
	 */
	public Long consultarIdPersonaActualizarMorales(Long idProsOper, Long idRol)throws FinanMadridException;
	
	/**
	 * 
	 * @param idPersonaAactualizar
	 * @return
	 * @throws FinanMadridException
	 */
	public List<Prospecto> obtenerListaProspectoAeliminar(Long idPersonaAactualizar, Long idRol)throws FinanMadridException;
	/**
	 * 
	 * @param idPersona
	 * @param rfc
	 * @param idPersonaAactualizar
	 * @throws FinanMadridException
	 */
	public void eliminarRfc(Long idPersona,String rfc, Long idPersonaAactualizar, Long idRol) throws FinanMadridException;
	
	/**
	 * 
	 * @param idProsOper
	 * @param idPersona
	 * @return
	 * @throws FinanMadridException
	 */
	public List<VwConsultaAvales> obtenerObligadoSolidario(Long idProsOper)throws FinanMadridException;
	
	/**
	 * 
	 * @param idProsOPer
	 * @param idPersona
	 * @return
	 * @throws FinanMadridException
	 */
	public Long determinarFisicoMoralAval(Long idProsOPer, Long idPersona)throws FinanMadridException;
	
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public List<Beneficiarios> consultarBeneficiario(Long idProsOper)throws FinanMadridException;
	
	/**
	 * 
	 * @param idBeneficiario
	 * @param rfc
	 * @throws FinanMadridException
	 */
	public void guardarBeneficiario(Long idBeneficiario, String rfc)throws FinanMadridException;
	
	/**
	 * 
	 * @param idProsOper
	 * @param rfc
	 * @throws FinanMadridException
	 */
	public void guardarRepresentanteLegal(Long idProsOper, String rfc)throws FinanMadridException;
	
	
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public InfJuridica consultarRepresentanteLegal(Long idProsOper)throws FinanMadridException;

}
