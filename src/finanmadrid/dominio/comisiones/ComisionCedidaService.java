package finanmadrid.dominio.comisiones;

import java.util.List;

import finanmadrid.dominio.procesos.contables.GuiableOperacion;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.Cotizaciones;
import finanmadrid.persistencia.pojo.SqlComisionCedidaReporte;

/**
 * 
 * @author cchora
 * @author amarroqu
 *
 */
public interface ComisionCedidaService {
	
	
	/**
	 * Regresa las operaciones de la cartera viva con información de la comisión cedida
	 * 
	 * @param periodo
	 * @param idPropietario
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlComisionCedidaReporte> consultarProvisionComisionCedida(final long periodo, final Long[] idPropietario, final Long[] cboCartera) throws FinanMadridException;
	
	/**
	 * 
	 * @throws FinanMadridException
	 */
	public void ejecutarProcesoProvision()throws FinanMadridException;;
	
	/**
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
	public List<GuiableOperacion> consultarOperacionesNoPagadas() throws FinanMadridException;
	
	
	
	/**
	 * 
	 * @param idOper
	 * @param comisionInicial
	 * @throws FinanMadridException
	 */
	public void guardarComisionInicial(final long  idOper, final double comisionInicial) throws FinanMadridException;
	
	/**
	 * 
	 * @param cotizacion
	 * @return
	 * @throws FinanMadridException
	 */
	public Double calcularComision(Cotizaciones cotizacion) throws FinanMadridException;
}
