/**
 * 
 */
package finanmadrid.dominio.regulatorios.eprc;

import java.util.List;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.reportes.eprc.SqlDiasDeAtrasoContratosCliente;
import finanmadrid.persistencia.pojo.reportes.eprc.SqlPorcentajeSaldoSinAtrasos;

/**
 * @author AMARROQUIN
 *
 */
public interface TabuladorEPRCService {
	/**
	 * 
	 * @param idTipoCartera
	 * @param cveTipoTabulacion
	 * @param atrasos
	 * @param valor
	 * @return
	 * @throws FinanMadridException
	 */
	public int evaluarTabuladorInf(final Long idTipoCartera, final Long cveTipoTabulacion, Integer atrasos, final Double valor) throws FinanMadridException;
	
	/**
	 * 
	 * @param idTipoCartera
	 * @param cveTipoTabulacion
	 * @param atrasos
	 * @param valor
	 * @return
	 * @throws FinanMadridException
	 */
	public int evaluarTabuladorSup(final Long idTipoCartera, final Long cveTipoTabulacion, Integer atrasos, final Double valor) throws FinanMadridException;

	public Long evaluarMujeres(Long idOper) throws FinanMadridException;
	
	/**
	 * 
	 * @param cveSector
	 * @param cveIndicador
	 * @param cveTab
	 * @return
	 * @throws FinanMadridException
	 */
	public int evaluarTabulador2022(final Long cveSector, final Long cveIndicador, final Long cveTab) throws FinanMadridException;
	
	/**
	 * @param idPersona
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public SqlDiasDeAtrasoContratosCliente evaluarDiasDeAtrasoPorCliente(final Long idPersona, final Long idPeriodo) throws FinanMadridException;	

	/**
	 * @param idOper
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlPorcentajeSaldoSinAtrasos> porcentajeSaldoSinAtrasos(final Long idOper, final Long idPeriodo) throws FinanMadridException;
	
	/**
	 * @param idPersona
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public SqlDiasDeAtrasoContratosCliente evaluarDiasDeAtrasoPorClienteCi(final Long idPersona, final Long idPeriodo) throws FinanMadridException;	

	/**
	 * @param idOper
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlPorcentajeSaldoSinAtrasos> porcentajeSaldoSinAtrasosCi(final Long idOper, final Long idPeriodo) throws FinanMadridException;	

	/**
	 * @param idPersona
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public SqlDiasDeAtrasoContratosCliente evaluarDiasDeAtrasoPorClienteIpaf(final Long idPersona, final Long idPeriodo) throws FinanMadridException;	

	/**
	 * @param idOper
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlPorcentajeSaldoSinAtrasos> porcentajeSaldoSinAtrasosIpaf(final Long idOper, final Long idPeriodo) throws FinanMadridException;	
	
	/**
	 * @param idPersona
	 * @param idPeriodo
	 * @return
	 * @throws FinanMadridException
	 */
	public SqlDiasDeAtrasoContratosCliente evaluarDiasDeAtrasoPorClienteIpac(final Long idPersona, final Long idPeriodo) throws FinanMadridException;	

	/**
	 * @param idOper
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlPorcentajeSaldoSinAtrasos> porcentajeSaldoSinAtrasosIpac(final Long idOper, final Long idPeriodo) throws FinanMadridException;
	
}