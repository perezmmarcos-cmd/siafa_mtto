package finanmadrid.dominio.operacionesFinanmadrid;

import java.util.Date;
import java.util.List;

import finanmadrid.beans.amortizador.PagoBean;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.pojo.Amortizaciones;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.FmatfTBitAmortizaModifica;
import finanmadrid.persistencia.pojo.tarifas.CatTarifas;
import finanmadrid.persistencia.pojo.tarifas.RelTarifaUsuario;

/**
 * 
 * @author mchavez
 * @version 1.0.0, 06-02-2014
 */
public interface TarifaService {

	/**
	 * 
	 * @param user
	 * @param year
	 * @param tpPerson
	 * @param idProsOper
	 * @see listTar(CatUsuarios user, Long year, Long tpPerson, Long idProsOper)
	 * @throws FinanMadridException
	 */
//	public List<ClaveDescripcion> listTar(CatUsuarios user, Long year, Long tpPerson, Long idProsOper) throws FinanMadridException;

	/**
	 * 
	 * @param user
	 * @param year
	 * @param tpPerson
	 * @param idProsOper
	 * @see listTar(CatUsuarios user, Long year, Long tpPerson, Long idProsOper)
	 * @throws FinanMadridException
	 */
//	public CatUsuarios bestUser(CatUsuarios user, Long idProsOper) throws FinanMadridException;

	public List<RelTarifaUsuario> listTarVigentes(CatUsuarios user) throws FinanMadridException;
	public List<CatTarifas> listTarDisponibles(CatUsuarios user) throws FinanMadridException ;
	
	/**
	 * 
	 * @param idProsOper
	 * @param mensualidad
	 * @param interesRecibo2
	 * @param plazoCarencia
	 * @param plazoTabla
	 * @return
	 */
	public Double guardarComisionInteresOrigenInterno(
			Long idProsOper,
			Double insoluto, 
			Long plazoCarencia, 
			Long plazoTabla,
			Date fechaInicio,
			Double tasa,
			Double iva);
	/**
	 * 
	 * @param idProsOper
	 * @param mensualidad
	 * @param interesRecibo2
	 * @param plazoCarencia
	 * @param plazoTabla
	 * @return
	 */
	public Double guardarComisionInteresOrigenExterno(
			List<PagoBean> pagos,
			Double insoluto, 
			Long plazoCarencia, 
			Long plazoTabla,
			Date fechaInicio,
			Double tasa,
			Double iva);
	
	/**
	 * 
	 * @param idOper
	 * @param numeroRecibo
	 * @param idBitacoraAmortiza
	 * @param fechaPagoReverso
	 * @param interesInicial
	 * @param reciboComision
	 */
	public void guardarComisionInteresReestructuraReverso(Long idOper, Long numeroRecibo, Integer idBitacoraAmortiza, Date fechaPagoReverso,Double interesInicial, Long reciboComision);

	/**
	 * 
	 * @param idOper
	 * @param numeroRecibo
	 * @param fechaInicio
	 * @param plazoTabla
	 * @param idBitacoraAmortiza
	 */
	public void guardarComisionInteresReverso(Long idOper, Long numeroRecibo, Integer idBitacoraAmortiza, Date fechaPagoReverso,Double interesInicial, Long reciboComision);
	/**
	 * 
	 * @param idOper
	 * @param numeroRecibo
	 * @param fechaInicio
	 * @param plazoTabla
	 * @param idBitacoraAmortiza
	 */
	public void guardarComisionInteresReCalculo(Long idOper, Long numeroRecibo ,Integer idBitacoraAmortiza, Date fechaPago,Double interesInicial, Long primerReciboApagar);
	/**
	 * 
	 * @param idOper
	 * @param numeroRecibo
	 * @return
	 */
	public FmatfTBitAmortizaModifica consultaBitacoraAmortiza(Long idOper, Long numeroRecibo);
	
	/**
	 * 
	 * @param idOper
	 * @return
	 */
	public List<Amortizaciones> consultaTablaAmortizacion(Long idOper);
	
	/**
	 * 
	 * @param idOper
	 * @param numeroRecibo
	 * @param fechaPago
	 * @param interesInicial
	 * @return
	 */
	public Double guardarComisionInteresReCalculoPrevia(Long idOper, Long numeroRecibo, Date fechaPago,Double interesInicial, Long primerReciboApagar);
	
	/**
	 * 
	 * @param idOper
	 * @param numeroRecibo
	 * @return
	 */
	public Double consultarComisionXRecibo(Long idOper,Long numeroRecibo);
	
	
	/**
	 * 
	 * @param idOper
	 * @param numeroRecibo
	 * @param fechaPago
	 * @param interesInicial
	 * @param primerReciboApagar
	 * @return
	 */
	public Double guardarCovidReCalculoPrevia(Long idOper, Long numeroRecibo, Date fechaPago,Double interesInicial, Long primerReciboApagar)throws ValidationException;
	
	
	
	
	
	public Double guardarReestructuraPrevia(Long idOper, Long numeroRecibo, Date fechaPago,Double interesInicial, Long primerReciboApagar)throws ValidationException;

	/**
	 * 
	 * @param idOper
	 * @param numeroRecibo
	 * @param idBitacoraAmortiza
	 * @param fechaPago
	 * @param interesInicial
	 * @param primerReciboApagar
	 */
	public void guardarCovidReCalculo(Long idOper, Long numeroRecibo, Integer idBitacoraAmortiza, Date fechaPago,Double interesInicial, 
			Long primerReciboApagar)throws ValidationException;
	
	/**
	 * 
	 * @param idOper
	 * @param numeroRecibo
	 * @param idBitacoraAmortiza
	 * @param fechaPago
	 * @param interesInicial
	 * @param primerReciboApagar
	 * @throws ValidationException
	 */
	public void guardarReestructuraCalculo(Long idOper, Long numeroRecibo, Integer idBitacoraAmortiza, Date fechaPago,Double interesInicial, 
			Long primerReciboApagar)throws ValidationException;
	/**
	 * 
	 * @param idOper
	 * @param numeroRecibo
	 * @param idBitacoraAmortiza
	 * @param fechaPagoReverso
	 * @param interesInicial
	 * @param reciboComision
	 */
	public void guardarCovidReverso(Long idOper, Long numeroRecibo, Integer idBitacoraAmortiza
				,Date fechaPagoReverso,Double interesInicial,Long reciboComision)throws ValidationException;
	/**
	 * 
	 * @param idOper
	 * @return
	 */
	public boolean consultaCovidOcarencia(Long idOper);
	
	
	/**
	 * 
	 * @param idProsOper
	 * @param comisionInteresTotal
	 * @param comisionIvaTotal
	 * @param plazoTabla
	 * @param fechaInicio
	 * @param tasa
	 * @param iva
	 * @return
	 */
	public Double guardarComisionInteresReestructura(
			Long idProsOper,
			Double comisionInteresTotal, 
			Double comisionIvaTotal, 
			Long plazoTabla,
			Date fechaInicio,
			Double tasa,
			Double iva);
	/**
	 * 
	 * @param idProsOper
	 * @param comisionInteresTotal
	 * @param comisionIvaTotal
	 * @param plazoTabla
	 * @param fechaInicio
	 * @return
	 */
	public Double consultarComisionInteresReestructura(
			Double comisionInteresTotal,
			Double comisionIvaTotal,
			Long plazoTabla);
	
	/**
	 * 
	 * @param idOper
	 * @return
	 */
	public boolean consultaReestrucuras(Long idOper);
	
	/**
	 * 
	 * @param idProsOper
	 * @param comisionInteresTotal
	 * @param comisionIvaTotal
	 * @param plazoTabla
	 * @param fechaInicio
	 * @param numeroReciboArranque
	 * @return
	 */
	public  void guardarComisionInteresMigracion(final Long idProsOper, final Double comisionInteresTotal, final Double comisionIvaTotal, final Long plazoTabla, final Date fechaInicio,final Long numeroReciboArranque);
	
}
