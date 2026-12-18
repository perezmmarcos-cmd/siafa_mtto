/**
 * 
 */
package finanmadrid.dominio.seguros;

import java.util.List;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.apertura.cotizador.CotizadorForm;
import finanmadrid.persistencia.pojo.ResidenciaMovtosCotizacion;
import finanmadrid.persistencia.pojo.SqlCotizacionSeguro;
import finanmadrid.persistencia.pojo.SqlCotizacionSeguro2;
import finanmadrid.persistencia.pojo.SqlPoliza;
import finanmadrid.persistencia.pojo.SqlPolizaSeguro;
import finanmadrid.persistencia.pojo.SqlSeguros;
import finanmadrid.persistencia.pojo.SqlSegurosDetalle;
import finanmadrid.persistencia.pojo.seguros.FmatfTCatAseguradoraBroker;
import finanmadrid.persistencia.pojo.seguros.FmatfTCotizacionSeguro;
import finanmadrid.persistencia.pojo.seguros.FmatfTPolizaSeguros;

/**
 * @author AMARROQUIN
 *
 */
public interface SegurosService {

	/**
	 * 
	 * @param idCotizacion
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlCotizacionSeguro> consultarSegurosXCotizacion(Long idCotizacion) throws FinanMadridException, ValidationException;
	
	/**
	 * 
	 * @param idOper
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlCotizacionSeguro> consultarSegurosXOperacion(Long idOper) throws FinanMadridException, ValidationException;
	
	/**
	 * Regresa los importes de los seguros de vida y auto financiados y no fiananciados
	 * 
	 * @param idOper
	 * @return
	 * @throws FinanMadridException
	 */
	public SqlSeguros obtenerSegurosPorOperacion(Long idOper)throws FinanMadridException, ValidationException;
	
	/**
	 * 
	 * @param idOper
	 * @return
	 * @throws FinanMadridException
	 */
	public SqlSegurosDetalle obtenerdetalleSeguros(Long idOper)throws FinanMadridException, ValidationException;
	
	/**
	 * 
	 * @param idCotizacion
	 * @return
	 * @throws FinanMadridException
	 */
	public SqlSeguros obtenerSegurosPorCotizacion(Long idCotizacion)throws FinanMadridException, ValidationException;
	
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public List<ResidenciaMovtosCotizacion> obtenerSeguroContado(Long idProsOper)throws FinanMadridException;
	
	/**
	 * 
	 * @param idOperArray
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlSeguros> obtenerSegurosPorOperacion(Long[] idOperArray)throws FinanMadridException;
	
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlCotizacionSeguro2> consultarSegurosXSolicitud(Long idProsOper) throws FinanMadridException;
	
	/**
	 * 
	 * @param idProsOper
	 * @param idTipoPoliza
	 * @return
	 * @throws FinanMadridException
	 */
	public FmatfTCotizacionSeguro obtenerUltimaCotizacionSeguro(Long idProsOper, Long idTipoPoliza) throws FinanMadridException;
	
	/**
	 * 
	 * @param idProsOper
	 * @throws FinanMadridException
	 */
	public void guardarEnCotizacionSeguro(final Long idProsOper,CotizadorForm bean)throws FinanMadridException, ValidationException;

	/**
	 * 
	 * @param nombreAseguradora
	 * @return
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	public FmatfTCatAseguradoraBroker identificarCatAseguradora(Long idBroker, String descripcionBroker) throws FinanMadridException, ValidationException;
	
	/**
	 * 
	 * @param idProsOper
	 * @throws FinanMadridException
	 */
	public void guardarPolizasSeguros(final Long idProsOper) throws  FinanMadridException, ValidationException, ValidationException;
	
	/**
	 * 
	 * @param cotizacionSeguro
	 * @return
	 * @throws FinanMadridException
	 */
	public FmatfTCotizacionSeguro guardarCotizacionSeguro(SqlCotizacionSeguro2 cotizacionSeguro) throws FinanMadridException, ValidationException;
	
	/**
	 * 
	 * @param fmatfTCotizacionSeguro
	 * @param cotizacionSeguro
	 * @return
	 * @throws FinanMadridException
	 */
	public FmatfTCotizacionSeguro guardarCotizacionSeguro(FmatfTCotizacionSeguro fmatfTCotizacionSeguro, SqlCotizacionSeguro2 cotizacionSeguro) throws FinanMadridException, ValidationException;
	
	/**
	 * 
	 * @param sqlPoliza
	 * @return
	 * @throws FinanMadridException
	 */
	public FmatfTPolizaSeguros guardarPolizaSeguro(SqlPoliza sqlPoliza) throws FinanMadridException,ValidationException;
	
	/**
	 * 
	 * @param sqlPoliza
	 * @return
	 * @throws FinanMadridException
	 */
	public FmatfTPolizaSeguros guardarPolizaSeguroRetroactivo(SqlPoliza sqlPoliza) throws FinanMadridException,ValidationException;

	/**
	 * 
	 * @param bean
	 * @param 
	 * @return
	 * @throws FinanMadridException
	 */	
	public void guardaCotProspMovtos(CotizadorForm bean)throws FinanMadridException;
	
	public FmatfTCatAseguradoraBroker identificarCatAseguradora(Long idBroker, String descripcionBroker, Long aseguradoraId) throws FinanMadridException , ValidationException;

	public FmatfTCotizacionSeguro guardarCotizacionSeguro(FmatfTCotizacionSeguro fmatfTCotizacionSeguro, SqlCotizacionSeguro2 cotizacionSeguro, Long aseguradoraID) throws FinanMadridException, ValidationException;
	
	/**
	 * 
	 * @param idProsOper
	 * @param polizaAuto
	 * @param polizaVida
	 * @param urlAuto
	 * @param urlVida
	 * @throws FinanMadridException
	 */
	public void guardarEmisionLorant(Long idProsOper, String polizaAuto, String polizaVida, String urlAuto, String urlVida )throws FinanMadridException;
	
	/**
	 * 
	 * @param idOper
	 * @param idTipoSeguro
	 * @return
	 * @throws FinanMadridException
	 */
	public SqlPolizaSeguro consultarUltimaPolizaAuto(final Long idOper) throws FinanMadridException;
	
	/**
	 * 
	 * @param idOper
	 * @return
	 * @throws FinanMadridException
	 */
	public SqlPolizaSeguro consultarPolizaAutoOriginacion(final Long idOper) throws FinanMadridException;
	
	/**
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
	public String consultarApagarAnualNivelado() throws FinanMadridException;
	
	/**
	 * 
	 * @param idProsOper
	 * @param montoSecuenciales
	 * @param tipoPoliza
	 * @param montoUnitarioVida
	 * @throws FinanMadridException
	 */
	public void guardarMensualidadNivelada(Long idProsOper, Double montoSecuenciales, String tipoPoliza, Double montoUnitarioVida,Double montoUnitarioAuto
			, Double montoTotalVida, Double montoTotalAuto, Double montoTotalMenosReciboUnoVida, Double montoTotalMenosReciboUnoAuto,Double derechoPolizaSubsecuentes, Double ivaPolizaSubsecuentes, Double primaNetaPolizaSubsecuentes) throws FinanMadridException;
	
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public Boolean validarEdadParaSeguroVida(final Long idProsOper) throws FinanMadridException;
	
	/**
	 * 
	 * @param idProsOper
	 * @param idProsOperNuevo
	 * @throws FinanMadridException
	 */
	public void guardarFusionadoFunerarioVidaReestructura(Long idProsOper, Long idProsOperNuevo) throws FinanMadridException;
	
	/**
	 * 
	 * @param idProsOper
	 * @param seguroAuto
	 * @param seguroVida
	 * @param anualidad
	 * @return
	 * @throws FinanMadridException
	 */
	public void guardarAnualidadesAdelantadas(final Long idProsOper, final Double seguroAuto, final Double seguroVida, final Long anualidad) throws FinanMadridException;

	/**
	 * 
	 * @param idProsOper
	 * @throws FinanMadridException
	 */
	public void eliminarAnualidadesAdelantadas(final Long idProsOper) throws FinanMadridException;
}
