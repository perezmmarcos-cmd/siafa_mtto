package finanmadrid.dominio.contabilidad;

import java.io.InputStream;
import java.util.List;

import finanmadrid.beans.procesos.conta.reporte.ContableRptBean;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.pojo.SqlAsientosTxt;
import finanmadrid.persistencia.pojo.SqlCargaContable;


public interface AsientosTxtService  {
	
	/**
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlCargaContable> findCargaPerido() throws FinanMadridException;
	
	/**
	 * 
	 * @param files
	 * @param listaNombre
	 * @return
	 */
	public boolean generaCvs(List<InputStream> files,List<String> listaNombre);
	
	/**
	 * 	
	 * @return
	 */
	public List<SqlAsientosTxt> chLsts();
	
	/**
	 * 
	 * @return
	 */
	public String getPeriodoActual();
	
	/**
	 * Guarda contabilidad en formato txt, proveniente de la tabla asientos_contables
	 * 
	 * @param actividadesList
	 * @param catProcesos
	 * @param usuario
	 * @throws FinanMadridException
	 */
	public void guardarAsientosEnTxt(ContableRptBean contableRptBean, Long[] cveCartera, Long tipoPersona, Long tipoCartera, String usuario) throws FinanMadridException,ValidationException;
	
	/**
	 * 
	 * 
	 * @param periodo
	 * @param nombreArchivo
	 * @throws FinanMadridException
	 */
	public void eliminarContablesTxt(final Long periodo, final String nombreArchivo) throws FinanMadridException;
	
	/**
	 * 
	 * @throws FinanMadridException
	 */
	public void actualizarCarteraXX() throws FinanMadridException;
	
}
