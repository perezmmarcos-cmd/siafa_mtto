package finanmadrid.dominio.consultas;

import java.io.InputStream;
import java.util.List;

import finanmadrid.beans.apertura.cotizador.SqlAccesorioFinanciadoGenerico;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.Campana;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.ResidenciaMovtosCotizacion;
import finanmadrid.persistencia.pojo.SqlAmortizaciones;
import finanmadrid.persistencia.pojo.SqlDatosCotizacion;
import finanmadrid.persistencia.pojo.SqlDatosOperacionCAT;
import finanmadrid.persistencia.pojo.SqlDatosOperacionCotizacion;
import finanmadrid.persistencia.pojo.SqlDatosOperacionDomicilio;
import finanmadrid.persistencia.pojo.SqlDatosOperacionSaldosImpagados;
import finanmadrid.persistencia.pojo.SqlDetalle;
import finanmadrid.persistencia.pojo.SqlCobranza;
import finanmadrid.persistencia.pojo.SqlSaldosAmortiza;
import finanmadrid.persistencia.pojo.Telefonos;
import finanmadrid.persistencia.pojo.Vehiculos;

public interface ConsultaDetalleOperacionService {
	/**
	 * obtenerOperacionesCliente
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public Operaciones obtenerOperacionesCliente(Long idProsOper)throws FinanMadridException;
	/**
	 * obtenerDatosVehiculo
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public Vehiculos obtenerDatosVehiculo(Long idProsOper) throws FinanMadridException;
	/**
	 * obtenerAccesoriosFinanciados
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public List<ResidenciaMovtosCotizacion> obtenerAccesoriosFinanciados(Long idProsOper)throws FinanMadridException;
	/**
	 * obtenerTelefonoTitularCasaOficina
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public List<Telefonos> obtenerTelefonoTitularCasaOficina(Long idProsOper)throws FinanMadridException;
	/**
	 * obtenerNombreCompletoCliente
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public String obtenerNombreCompletoCliente(Long idProsOper)throws FinanMadridException;
	/**
	 * obtenerMontoFinanciado
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public Double obtenerMontoFinanciado(Long idProsOper)throws FinanMadridException;
	/**
	 * obtenerDatosCotizacion
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public SqlDatosOperacionCotizacion obtenerDatosCotizacion(Long idProsOper)throws FinanMadridException;
	/**
	 * obtenerDatosDomicilio
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public SqlDatosOperacionDomicilio obtenerDatosDomicilio(Long idProsOper)throws FinanMadridException;
	/**
	 * obtenerTablaAmortizacion
	 * @param idOper
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlAmortizaciones> obtenerTablaAmortizacion(Long idOper)throws FinanMadridException;
	/**
	 * obtenerTipoPlan
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public List<Campana> obtenerTipoPlan(Long idProsOper)throws FinanMadridException;
	/**
	 * obtenerAccesoriosAuto
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public Double obtenerAccesoriosAuto(Long idProsOper)throws FinanMadridException;
	/**
	 * obtenerCorreoElectronico
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public String obtenerCorreoElectronico(Long idProsOper)throws FinanMadridException;
	/**
	 * obtenerDatosXImpagos
	 * @param idOper
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlDatosOperacionSaldosImpagados> obtenerDatosXImpagos(Long idOper)throws FinanMadridException;
	/**
	 * obtenerDatosXIncidencias
	 * @param idOper
	 * @return
	 * @throws FinanMadridException
	 */
	public Long obtenerDatosXIncidencias(Long idOper)throws FinanMadridException;
	/**
	 * obtenerDatosXfinanciamiento
	 * @param idOper
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlDetalle> obtenerDatosXfinanciamiento(Long idOper)throws FinanMadridException;
	/**
	 * obtenerDatosXnoDevengar
	 * @param idOper
	 * @return
	 * @throws FinanMadridException
	 */
	public SqlSaldosAmortiza obtenerDatosXnoDevengar(Long idOper) throws FinanMadridException;
	
	/**
	 * 
	 * @param idOper
	 * @return
	 * @throws FinanMadridException
	 */
	public SqlCobranza obtenerDatosCobranza(Long idOper)throws FinanMadridException;

	/**
	 * Regresa datos de operacion para calculo de CAT
	 * 
	 * @param idOper
	 * @return
	 * @throws FinanMadridException
	 */
	public SqlDatosOperacionCAT obtenerDatosOperacionCAT(Long idOper) throws FinanMadridException;
	
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public SqlDatosCotizacion obtenerDatosGeneralesCotizacion(Long idProsOper)throws FinanMadridException;
	public List<SqlAccesorioFinanciadoGenerico> obtenerDatosAccesoriosFinan(Long idProsOper)throws FinanMadridException ;
	
	/**
	 * 
	 * @param nombreArchivo
	 * @param contenido
	 * @param idUsuario
	 * @param validadorOguardar
	 * @throws FinanMadridException
	 */
	public void guardarPanelSolarConfiguracionGeneral(String nombreArchivo, 
			InputStream contenido, Long idUsuario, boolean validadorOguardar) throws FinanMadridException;
	/**
	 * 
	 * @param nombreArchivo
	 * @param contenido
	 * @param idUsuario
	 * @param validadorOguardar
	 * @throws FinanMadridException
	 */
	public void guardarPanelSolarMoralesConfiguracionGeneral(String nombreArchivo, 
			InputStream contenido, Long idUsuario, boolean validadorOguardar) throws FinanMadridException;
	
	
	/**
	 * 
	 * @param nombreArchivo
	 * @param contenido
	 * @param idUsuario
	 * @param validadorOguardar
	 * @throws FinanMadridException
	 */
	public void guardarAutoFisicasConfiguracionGeneral(String nombreArchivo, 
			InputStream contenido, Long idUsuario, boolean validadorOguardar) throws FinanMadridException;
	
	/**
	 * 
	 * @param nombreArchivo
	 * @param contenido
	 * @param idUsuario
	 * @param validadorOguardar
	 * @throws FinanMadridException
	 */
	public void guardarAutoMoralesConfiguracionGeneral(String nombreArchivo, 
			InputStream contenido, Long idUsuario, boolean validadorOguardar) throws FinanMadridException;
	
	public void guardarCredPersonalesConfiguracionGeneral(String nombreArchivo, 
			InputStream contenido, Long idUsuario, boolean validadorOguardar) throws FinanMadridException;
		
}
