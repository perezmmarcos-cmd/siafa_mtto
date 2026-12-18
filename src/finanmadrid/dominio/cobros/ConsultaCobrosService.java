package finanmadrid.dominio.cobros;

import java.util.Date;
import java.util.List;

import finanmadrid.beans.procesos.cobros.CobrosBean;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.procesos.cobros.ConsultaCobrosForm;
import finanmadrid.model.nopersistente.SqlConciliacionCobros;
import finanmadrid.persistencia.pojo.cobros.SqlCobroAplicado;
import finanmadrid.persistencia.pojo.cobros.SqlDatosOperacionCobro;

/**
 * 
 * @author AMARROQUIN
 *
 */
public interface ConsultaCobrosService {

	/**
	 * 
	 * @param idOper
	 * @return
	 * @throws FinanMadridException
	 */
	public SqlDatosOperacionCobro consultarDatosOperacion(final Long idOper) throws FinanMadridException;
	/**
	 * 
	 * @param cobros
	 * @throws FinanMadridException
	 */
	public List<CobrosBean> consultarCobrosNoAplicados(ConsultaCobrosForm cobros) throws FinanMadridException;
	
	/**
	 * 
	 * @param cobros
	 * @throws FinanMadridException
	 */
	public void guardarCobros(ConsultaCobrosForm cobros) throws FinanMadridException;
	
	
	/**
	 * 
	 * @param cobros
	 * @throws FinanMadridException
	 */
	public boolean verificaBancoTipoArchivo(Long cboBancos) throws FinanMadridException;
	
	/**
	 *  Regresa el numero (Long) total de cobros por aplicar
	 *  
	 * @param date
	 * @return
	 * @author amarroqu
	 */
	public Long consultarConteoCobrosPorAplicar(Date dt) throws FinanMadridException;
	
	/**
	 * Regresa una lista con el nombre de los archivos que fueron aplicador y el número total de cobros por archivo 
	 * 
	 * @param date
	 * @return
	 * @author amarroqu
	 */
	public List<SqlConciliacionCobros> consultarConteoCobrosAplicados(final Date date) throws FinanMadridException;
	
	/**
	 * 
	 * @param idDetCobro
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlCobroAplicado> consultarCobrosAplicados(final Long idDetCobro) throws FinanMadridException;
	
	/**
	 * 
	 * @throws ValidationException
	 * @throws FinanMadridException
	 */
	public void guardarCandadoTerminoAplicacionCobros() throws ValidationException, FinanMadridException;
	
	/**
	 * 
	 * @throws FinanMadridException
	 */
	public void guardarIndicadorCierreActivoParaRenovaciones() throws FinanMadridException;
}
