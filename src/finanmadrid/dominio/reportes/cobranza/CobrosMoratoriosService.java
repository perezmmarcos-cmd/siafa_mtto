package finanmadrid.dominio.reportes.cobranza;

import java.util.List;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.pojo.Penalizaciones;
import finanmadrid.persistencia.pojo.SqlCobrosMoratorios;
import finanmadrid.persistencia.pojo.SqlPendientes;

public interface CobrosMoratoriosService {
	/**
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlCobrosMoratorios> consultarMoratoriosCobranza()throws FinanMadridException;
	
	/**
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlCobrosMoratorios> consultarMoratoriosCobranzaCondonacion()throws FinanMadridException;
	
	/**
	 * 
	 * @param idUsuario
	 * @return
	 * @throws FinanMadridException
	 */
	public String determinarCondonacionXusuario(Long idUsuario)throws FinanMadridException;
	
	/**
	 * consultar impagados para candidatos de pago a moratorio
	 * @param idOper
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlPendientes> obtenerCandidadosImpagados(Long idOper)throws FinanMadridException;
	
	/**
	 * determinar cuantos dias se suman a la fecha de exigibilidad en moratorios de cobranza
	 * @param idOper
	 * @return
	 * @throws FinanMadridException
	 */
	public Long obtenerDiasMasFechaExigibilidad()throws FinanMadridException;
	
	/**
	 * 
	 * @param idUsuario
	 * @param numeroRecibo
	 * @param idOper
	 * @param pendienteNominal
	 * @param pendienteCovid
	 * @throws FinanMadridException
	 */
	public void guardarMoratorioCalculadoSugerido(Long idUsuario, Long numeroRecibo, Long idOper, Double pendienteNominal, Double pendienteCovid)throws FinanMadridException;

	/**
	 * 
	 * @param penalizaciones
	 * @throws ValidationException
	 * @throws FinanMadridException
	 */
	public void guardarAsignacionPenalizacion(List<Penalizaciones> penalizaciones)throws ValidationException,FinanMadridException;
	
	public void ejecutarAsignacionMoratoriosCtasOrden() throws FinanMadridException, ValidationException;	
}
