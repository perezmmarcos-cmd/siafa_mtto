package finanmadrid.dominio.reportes.comercial;

import java.util.Date;
import java.util.List;
import java.util.Map;

import finanmadrid.dominio.archivos.ArchivoConstantes.ArchivosExcelHoja;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.reportes.SeguimientoComercialDiarioContratosPagados;
import finanmadrid.persistencia.pojo.reportes.SeguimientoComercialDiarioCuadroAnual;
import finanmadrid.persistencia.pojo.reportes.SeguimientoComercialDiarioCuadroColoAcum;
import finanmadrid.persistencia.pojo.reportes.SeguimientoComercialDiarioCuadroColocacion;
import finanmadrid.persistencia.pojo.reportes.SeguimientoComercialDiarioCuadroDiario;
import finanmadrid.persistencia.pojo.reportes.SeguimientoComercialDiarioCuadroPlazo;
import finanmadrid.persistencia.pojo.reportes.SeguimientoComercialDiarioCuadroProducto;
import finanmadrid.persistencia.pojo.reportes.SeguimientoComercialDiarioCuadroTasa;
import finanmadrid.persistencia.pojo.reportes.SeguimientoComercialDiarioDetalleMarca;
import finanmadrid.persistencia.pojo.reportes.SeguimientoComercialDiarioDetalleSeguros;
import finanmadrid.persistencia.pojo.reportes.SeguimientoComercialDiarioMarcaResumen;
import finanmadrid.persistencia.pojo.reportes.SeguimientoComercialDiarioSegurosFormaDePago;
import finanmadrid.persistencia.pojo.reportes.SeguimientoComercialDiarioSegurosMensual;
import finanmadrid.persistencia.pojo.reportes.SeguimientoComercialDiarioSegurosOficina;
import finanmadrid.persistencia.pojo.reportes.SeguimientoComercialDiarioSegurosOrigen;
import finanmadrid.persistencia.pojo.reportes.SeguimientoComercialDiarioSolicitudes;

/**
 * 
 * @author MCHAVEZ
 *
 */
public interface ReportesDiarioService {

	
	/**
	 * 
	 * @param hoja
	 * @param fechaInicial
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SeguimientoComercialDiarioSolicitudes>  consultarSolicitudes(ArchivosExcelHoja hoja, final Date fechaInicio) throws FinanMadridException;

	/**
	 * 
	 * @param hoja
	 * @param fechaInicial
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SeguimientoComercialDiarioContratosPagados>  consultarContratosPagados(ArchivosExcelHoja hoja, final Date fechaInicio) throws FinanMadridException;

	/**
	 * 
	 * @param hoja
	 * @param fechaInicial
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SeguimientoComercialDiarioCuadroDiario>  consultarCuadroDiario(ArchivosExcelHoja hoja, final Date fechaInicio) throws FinanMadridException;

	/**
	 * 
	 * @param hoja
	 * @param fechaInicial
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SeguimientoComercialDiarioCuadroColocacion>  consultarCuadroColocacion(ArchivosExcelHoja hoja, final Date fechaInicio) throws FinanMadridException;
	
	/**
	 * 
	 * @param hoja
	 * @param fechaInicial
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SeguimientoComercialDiarioCuadroColoAcum>  consultarCuadroColoAcum(ArchivosExcelHoja hoja, final Date fechaInicio) throws FinanMadridException;

	/**
	 * 
	 * @param hoja
	 * @param fechaInicial
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SeguimientoComercialDiarioCuadroPlazo>  consultarCuadroPlazo(ArchivosExcelHoja hoja, final Date fechaInicio) throws FinanMadridException;
	
	/**
	 * 
	 * @param hoja
	 * @param fechaInicial
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SeguimientoComercialDiarioCuadroTasa>  consultarCuadroTasa(ArchivosExcelHoja hoja, final Date fechaInicio) throws FinanMadridException;
	
	/**
	 * 
	 * @param hoja
	 * @param fechaInicial
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SeguimientoComercialDiarioCuadroProducto>  consultarCuadroProducto(ArchivosExcelHoja hoja, final Date fechaInicio) throws FinanMadridException;

	/**
	 * 
	 * @param hoja
	 * @param fechaInicial
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SeguimientoComercialDiarioCuadroAnual>  consultarCuadroAnual(ArchivosExcelHoja hoja, final Date fechaInicio) throws FinanMadridException;
	
	/**
	 * 
	 * @param hoja
	 * @param fechaInicial
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SeguimientoComercialDiarioDetalleMarca>  consultarDetalleMarca(ArchivosExcelHoja hoja, final Date fechaInicio) throws FinanMadridException;

	/**
	 * 
	 * @param hoja
	 * @param fechaInicial
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SeguimientoComercialDiarioMarcaResumen>  consultarMarcaResumen(ArchivosExcelHoja hoja, final Date fechaInicio) throws FinanMadridException;

	/**
	 * 
	 * @param hoja
	 * @param fechaInicial
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SeguimientoComercialDiarioDetalleSeguros>  consultarDetalleSeguros(ArchivosExcelHoja hoja, final Date fechaInicio) throws FinanMadridException;
	
	/**
	 * 
	 * @param hoja
	 * @param fechaInicial
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SeguimientoComercialDiarioSegurosFormaDePago>  consultarSegurosFormaDePago(ArchivosExcelHoja hoja, final Date fechaInicio) throws FinanMadridException;
	
	/**
	 * 
	 * @param hoja
	 * @param fechaInicial
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SeguimientoComercialDiarioSegurosOrigen>  consultarSegurosOrigen(ArchivosExcelHoja hoja, final Date fechaInicio) throws FinanMadridException;
	
	/**
	 * 
	 * @param hoja
	 * @param fechaInicial
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SeguimientoComercialDiarioSegurosOficina>  consultarSegurosOficina(ArchivosExcelHoja hoja, final Date fechaInicio) throws FinanMadridException;
	
	/**
	 * 
	 * @param hoja
	 * @param fechaInicial
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SeguimientoComercialDiarioSegurosMensual>  consultarSegurosMensual(ArchivosExcelHoja hoja, final Date fechaInicio) throws FinanMadridException;
	
	/**
	 * 
	 * @param fechaInicial
	 * @return
	 * @throws FinanMadridException
	 */
	public Map<String,List<?>> consultarReportesDiario(final Date fechaInicio) throws FinanMadridException;
}
