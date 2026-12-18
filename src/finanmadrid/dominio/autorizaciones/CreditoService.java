package finanmadrid.dominio.autorizaciones;


import finanmadrid.dominio.SiafaService;
import finanmadrid.exceptions.FinanMadridException;

public interface CreditoService extends SiafaService{
	
	public void guardarCreditoBitacora(Long idProsOper, Long tipoModulo, Long tipoAccion) throws FinanMadridException;
	
	
	/**
	 * 
	 * @param idPersona
	 * @param tipoPersonaFisica
	 * @throws FinanMadridException
	 */
	public void guardarTipoPersonaFisica(Long idPersona,Integer tipoPersonaFisica,Long claveBanxico, Long idProsOper) throws FinanMadridException;
	/**
	 * 
	 * @param idProsOper
	 * @param idTipoScoring
	 * @throws FinanMadridException
	 */
	public void guardarTipoScoring(Long idProsOper,Long idTipoScoring) throws FinanMadridException;
	
	/**
	 * 
	 * @param montoMaximo
	 * @throws FinanMadridException
	 */
	public void guardarMontoMaximoPagosFijosCalculadora(final Double montoMaximo) throws FinanMadridException;
	
	/**
	 * 
	 * @param numeroMops
	 * @throws FinanMadridException
	 */
	public void guardarHistoricoMopsCalculadora(final Long numeroMops) throws FinanMadridException;
	
	/**
	 * 
	 * @param numeroMopsPAgosFijos
	 * @throws FinanMadridException
	 */
	public void guardarHistoricoMopsCalculadoraPagosFijos(final Long numeroMopsPAgosFijos) throws FinanMadridException;
	
	/**
	 * 
	 * @param plazoMinimo
	 * @throws FinanMadridException
	 */
	public void guardarHistoricoMopsCalculadoraPlazoMinimo(final Long plazoMinimo) throws FinanMadridException;
	
	/**
	 * 
	 * @param plazoMaximo
	 * @throws FinanMadridException
	 */
	public void guardarHistoricoMopsCalculadoraPlazoMaximo(final Long plazoMaximo) throws FinanMadridException;
	
	/**
	 * 
	 * @param mesesLaboral
	 * @throws FinanMadridException
	 */
	public void guardarHistoricoMopsCalculadoraMesesLaboral(final Long mesesLaboral) throws FinanMadridException;
	
	/**
	 * 
	 * @param bcScore
	 * @throws FinanMadridException
	 */
	public void guardarHistoricoMopsCalculadoraBcScore(final Long bcScore) throws FinanMadridException;
	
	/**
	 * 
	 * @param capacidadPago
	 * @throws FinanMadridException
	 */
	public void guardarHistoricoMopsCalculadoraCapacidadPago(final Double capacidadPago) throws FinanMadridException;
	
	/**
	 * 
	 * @param aniosMinimo
	 * @throws FinanMadridException
	 */
	public void guardarHistoricoMopsCalculadoraAniosMinimo(final Long aniosMinimo) throws FinanMadridException;
	
	/**
	 * 
	 * @param aniosMaximo
	 * @throws FinanMadridException
	 */
	public void guardarHistoricoMopsCalculadoraAniosMaximo(final Long aniosMaximo) throws FinanMadridException;
	
	/**
	 * 
	 * @param mesesDomi
	 * @throws FinanMadridException
	 */
	public void guardarHistoricoMopsCalculadoraMesesDomi(final Long mesesDomi) throws FinanMadridException;
	
	/**
	 * 
	 * @param montoMaximo
	 * @throws FinanMadridException
	 */
	public void guardarHistoricoMontoMaximoRule1(final Double montoMaximo) throws FinanMadridException;

	/**
	 * 
	 * @param engancheMinimo
	 * @throws FinanMadridException
	 */
	public void guardarHistoricoEngancheMinimoAval(final Double engancheMinimo) throws FinanMadridException;
	
	/**
	 * 
	 * @param engancheMinimo
	 * @throws FinanMadridException
	 */
	public void guardarHistoricoEngancheMinimoRule5(final Double engancheMinimo) throws FinanMadridException;
	
	/**
	 * 
	 * @param mesesLaboral
	 * @throws FinanMadridException
	 */
	public void guardarHistoricoMopsCalculadoraMesesLaboralSinBc(final Long mesesLaboral) throws FinanMadridException;
	
	/**
	 * 
	 * @param cuantosClientes
	 * @throws FinanMadridException
	 */
	public void guardarHistoricoMopsCalculadoraClienteSubprime(final Long cuantosClientes) throws FinanMadridException;
	
	/**
	 * 
	 * @param montoMaximo
	 * @throws FinanMadridException
	 */
	public void calc1AutomotrizHipotecaMopmayora3MontomaximoMayora(final Double montoMaximo) throws FinanMadridException;
	
	/**
	 * 
	 * @param montoMaximo
	 * @throws FinanMadridException
	 */
	public void calc1RevolvPagosfijosMop97MontomaximoMayora(final Double montoMaximo) throws FinanMadridException;
	
	/**
	 * 
	 * @param montoMaximo
	 * @throws FinanMadridException
	 */
	public void calc1RevolvPagosfijosMop97MontomaximoMenora(final Double montoMaximo) throws FinanMadridException;
	
	/**
	 * 
	 * @param montoMaximo
	 * @throws FinanMadridException
	 */
	public void calc1RevolvPagosfijosMop96MontomaximoMayora(final Double montoMaximo) throws FinanMadridException;
	
	/**
	 * 
	 * @param montoMaximo
	 * @throws FinanMadridException
	 */
	public void calc1RevolvPagosfijosMop96MontomaximoMenora(final Double montoMaximo) throws FinanMadridException;
	
	/**
	 * 				
	 * @param montoMaximo
	 * @throws FinanMadridException
	 */
	public void calc1RevolvPagosfijosMopmayor3MontomaximoMayora(final Double montoMaximo) throws FinanMadridException;
	
	/**
	 * 
	 * @param porcentajeEnganche
	 * @throws FinanMadridException
	 */
	public void calcSoportePagosFijosPorcentajeEnganche(final Long porcentajeEnganche) throws FinanMadridException;
	
	/**
	 * 						
	 * @param mesesLaborados
	 * @throws FinanMadridException
	 */
	public void calcValidafinalMesesLaboradosConBcscorecero(final Long mesesLaborados) throws FinanMadridException;
	
	/**
	 * 
	 * @param montoFinanciado
	 * @throws FinanMadridException
	 */
	public void calcValidafinalMontofinanciadoMenor(final Double montoFinanciado) throws FinanMadridException;
	
	/**
	 * 
	 * @param idProsOper
	 * @throws FinanMadridException
	 */
	public void guardarAnalisisIncompleto(final Long idProsOper) throws FinanMadridException;
	
}