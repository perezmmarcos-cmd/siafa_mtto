package finanmadrid.dominio.cobranza;

import java.util.Date;
import java.util.List;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.SqlReportePromesasPagoCobranza;

public interface CobranzaPromesasService {
	
	/**
	 * 
	 * @param idOper
	 * @param fechaPromesa
	 * @param montoPromesa
	 * @param idUsuario
	 * @param idSeguimiento
	 * @throws FinanMadridException
	 */
	public void guardarPromesaXcobrador(Long idOper, String fechaPromesa, Double montoPromesa, Long idUsuario, String comentario,Long idSeguimiento)throws FinanMadridException;
	

	/**
	 * 
	 * @param contrato
	 * @param fechaPromesaInicial
	 * @param fechaPromesaFinal
	 * @param idCartera
	 * @param idEmpresa
	 * @param idCobrador
	 * @param nombre
	 * @param paterno
	 * @param materno
	 * @param fechaPromesaRealInicial
	 * @param fechaPromesaRealFinal
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlReportePromesasPagoCobranza> consultarPromesasCobranza(String contrato, String fechaPromesaInicial, String fechaPromesaFinal,Long idCartera, Long idEmpresa, Long idCobrador, String nombre, String paterno, String materno, String fechaPromesaRealInicial, String fechaPromesaRealFinal)throws FinanMadridException;
	
	/**
	 * 
	 * @param idOper
	 * @param fechaPromesa
	 * @param idUsuario
	 * @return
	 * @throws FinanMadridException
	 */
	public String consultarDisponibilidadPromesa(Long idOper, Date fechaPromesa, Long idUsuario)throws FinanMadridException;
	
	/**
	 * 
	 * @param idOper
	 * @return
	 * @throws FinanMadridException
	 */
	public String obtenerNumeroContrato(Long idOper)throws FinanMadridException;
	
	/**
	 * 
	 * @param idOper
	 * @return
	 * @throws FinanMadridException
	 */
	public String obtenerPromesa(Long idOper)throws FinanMadridException;
}
