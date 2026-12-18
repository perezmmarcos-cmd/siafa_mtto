package finanmadrid.dominio.consultas;

import java.io.InputStream;
import java.util.List;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.pojo.Amortizaciones;

public interface ReversoDetalleService {

	/**
	 * 
	 * @param idProsOper
	 * @param recibo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<Amortizaciones> consultarSimuladorReversoIncrementos(Long idOper, Long numeroRecibo, Long idPolizaSeguros)throws FinanMadridException;
	
	
	/**
	 * 
	 * @param idOper
	 * @throws FinanMadridException
	 */
	public boolean consultarRecibosPagados(Long idOper, Long numRecibo)throws FinanMadridException;


	/**
	 * 
	 * @param idOper
	 * @param recibo
	 * @throws FinanMadridException
	 */
	public void guardarEliminacionReverso(Long idOper, Long recibo, Long idPolizaSeguros, Long idUser)throws FinanMadridException;
	
	/**
	 * Carga un lote de contratos para reversar Renovación de Seguros
	 * 
	 * @param nombreArchivo
	 * @param contenido
	 * @param idUsuario
	 * @throws FinanMadridException
	 * @throws ValidationException
	 * @author MCHAVEZ
	 */
	public void cargaReversosRenovacionesSeguros(String nombreArchivo, InputStream contenido, Long idUsuario) throws FinanMadridException, ValidationException;
	
	/**
	 * Ejecuta un reverso de Renovación de Seguros
	 * 
	 * @param contrato
	 * @param idUsuario
	 * @author MCHAVEZ
	 */
	public void ejecutarReversoRenovacion(String contrato, Long idUsuario) throws FinanMadridException, ValidationException;


}
