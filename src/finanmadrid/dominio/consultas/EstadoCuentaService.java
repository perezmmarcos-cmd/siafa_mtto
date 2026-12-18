package finanmadrid.dominio.consultas;

import java.util.List;

import finanmadrid.beans.consulta.expediente.EstadoCuentaBean;
import finanmadrid.beans.consulta.expediente.ReporteBean;
import finanmadrid.constantes.ConstantesContable.DireccionContable;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.Amortizaciones;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.DetCobros;
import finanmadrid.persistencia.pojo.FmatfTEstadoCuenta;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.cobros.SqlCobroAplicado;

public interface EstadoCuentaService {

	/**
	 * 
	 * @param sqlCobroAplicado
	 * @throws FinanMadridException
	 */
	public void guardarMovimiento(final SqlCobroAplicado sqlCobroAplicado, final Long direccion) throws FinanMadridException;
	
	/**
	 * lista de encabezados del reporte 
	 * @return
	 */
	public abstract List<String> titlesMovtos();

	/**
	 * 
	 * @param idProsOper
	 * @return
	 */
	public abstract ReporteBean cargar(Long idProsOper);
	public abstract ReporteBean cargarReverso(Long idProsOper,String conjuntoFecha,String conjuntoIdOper);
	/**
	 * @param idOper 
	 * @param idMvto
	 * @param dc
	 * @param rever
	 * @param usr
	 */
	public abstract EstadoCuentaBean registerEdoCuenta(Long idOper, Byte idMvto, DetCobros detCobro, DireccionContable rever, CatUsuarios usr)throws FinanMadridException;

	public void closeMovto(List<FmatfTEstadoCuenta> movtos, Operaciones opera)throws FinanMadridException;
//	public void closeMovto(List<FmatfTEstadoCuenta> movtos, SqlProvisionIntereses provision)throws FinanMadridException;
	/**
	 * termina la transaccion del estado de cuenta
	 * @param bean estado de cuenta
	 */
	public abstract void guardarMovto(EstadoCuentaBean bean)throws FinanMadridException;
	public abstract void addFactura(EstadoCuentaBean bean, Amortizaciones amortiza);
}