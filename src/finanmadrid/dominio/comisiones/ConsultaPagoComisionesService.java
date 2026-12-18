package finanmadrid.dominio.comisiones;

import java.util.Date;
import java.util.List;

import org.fmm.archivos.carga.ArchivoCargado;

import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.SqlRptPagoComisiones;
import finanmadrid.persistencia.pojo.SqlRptPagoComisionistasDetalle;


/**
 * 
 * @author amarroqu
 *
 */
public interface ConsultaPagoComisionesService  {

	/**
	 * Regresa resultado del query 
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlRptPagoComisionistasDetalle> consultarPagoComisionistasDetalle(Date fechaInicio, Date fechaFin, Long periodo, String contrato, Propietario propietario, Long tipoCartera) throws FinanMadridException;
	
	/**
	 * 
	 * @param pagoComisionistas
	 * @param fechaInicio
	 * @param fechaFin
	 * @param periodo
	 * @param contrato
	 * @param propietario
	 * @param tipoCartera
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlRptPagoComisiones> consultarPagoComisiones(Date fechaInicio, Date fechaFin, Long periodo, String contrato, Propietario propietario, Long tipoCartera) throws FinanMadridException;
	
	
	/**
	 * 
	 * @param banco
	 * @param fechaIni
	 * @param fechaFin
	 * @return
	 * @throws FinanMadridException
	 */
	public List<String> generarTxtPagoComisionistasBancomer(final Date fechaIni, final Date fechaFin ) throws FinanMadridException;
	
	/**
	 * 
	 * @param banco
	 * @param fechaIni
	 * @param fechaFin
	 * @return
	 * @throws FinanMadridException
	 */
	public List<String> generarTxtPagoComisionistasInterbancario(final Date fechaIni, final Date fechaFin ) throws FinanMadridException;

	
	/**
	 * 
	 * @param contrato
	 * @param rfc
	 * @param cuenta
	 * @param validadorOguardar
	 * @param cargaArchivo
	 * @param comision
	 * @param usuario
	 */
	public void ejecutarMasivoComisiones(String contrato,String rfc,String cuenta,boolean validadorOguardar,
			ArchivoCargado cargaArchivo,Double comision, CatUsuarios usuario)throws FinanMadridException;

	List<String> generarTxtPagoComisionistasCib(final Date fechaIni, final Date fechaFin ) throws FinanMadridException;
	List<String> generarTxtPagoComisionistasStpCib(Date fechaIni, Date fechaFin) throws FinanMadridException;
	
	

}
