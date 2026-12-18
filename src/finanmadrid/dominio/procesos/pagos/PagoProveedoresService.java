package finanmadrid.dominio.procesos.pagos;

import java.util.Date;
import java.util.List;
import java.util.Map;

import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.forms.procesos.pagos.PagoProveedoresForm;
import finanmadrid.persistencia.ext.pojo.VwLayoutPagosProv;

/**
 * 
 * @author 
 *
 */
public interface PagoProveedoresService {
 
	public void lstPagos(PagoProveedoresForm bean);
	public void limpiar(Object obj);
	public void btnComision(Object obj);
	public void limpia(Object obj, boolean todo);
	public void consultar(Object obj);
	public void cargaCombos(Object obj);
	public List<NombreValor> llenaHoraMinutos(int i);
	public List<NombreValor> lstTipo();
	public Date obtenerFechaFinMes(Long idPeriodoContable);
	public Date obtenerFechaInicioMes(Long idPeriodoContable);
	public List<VwLayoutPagosProv> consultaDatosProveedores(Date fini, Date ffin, int tipoReporte) throws FinanMadridException ;
	public List<VwLayoutPagosProv> consultaDatosProveedoresBancomer(Date fini, Date ffin, String Accesorios) throws FinanMadridException;
	public List<VwLayoutPagosProv> consultaDatosProveedoresInterbancario(Date fini, Date ffin, String accesorios) throws FinanMadridException;
	public Map<String,List<?>> consultarReportesDiario(final Date fechaInicio) throws FinanMadridException;
	public List<VwLayoutPagosProv> consultaDatosProveedoresCibInterbancario(Date fini, Date ffin,  String accesorios) throws FinanMadridException;
}