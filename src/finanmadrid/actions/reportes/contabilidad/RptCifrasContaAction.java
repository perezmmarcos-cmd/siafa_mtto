package finanmadrid.actions.reportes.contabilidad;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.fmm.archivos.ArchivoException;
import org.hibernate.criterion.Order;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.dominio.archivos.ArchivoConstantes.Archivos;
import finanmadrid.dominio.reportes.finanzas.ReportesContabilidadService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.reportes.contabilidad.ReporteCifrasContaForm;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.CatTipoVehiculo;
import finanmadrid.persistencia.pojo.FmatfTCatPropietario;
import finanmadrid.persistencia.pojo.reportes.contabilidad.SqlCifrasConceptos;
import finanmadrid.persistencia.pojo.reportes.contabilidad.SqlCifrasCuentas;
import finanmadrid.persistencia.pojo.reportes.contabilidad.SqlCifrasCuentasDet;
import finanmadrid.persistencia.pojo.reportes.contabilidad.SqlCifrasFallidos;
import finanmadrid.persistencia.pojo.reportes.contabilidad.SqlCifrasNoVendidos;

/**
 * Controlador de pantalla "Reportes Cifras Contabilidad"
 * 
 * Responsable: Administracion y Finanzas 
 * 
 * @author jevega
 *
 */
public class RptCifrasContaAction extends MenuSiafaAction {
	
	private ReportesContabilidadService reportesContabilidadManejador;
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.MenuSiafaAction#generarArchivo(org.apache.struts.action.ActionMapping, org.apache.struts.action.ActionForm, javax.servlet.http.HttpServletRequest, javax.servlet.http.HttpServletResponse)
	 */
	@Override
	public void generarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException, ArchivoException {
		ReporteCifrasContaForm forma = (ReporteCifrasContaForm) form;
			
		Long propietario = Long.parseLong(forma.getPropietario());
		Long periodo = Long.parseLong(forma.getPeriodo());
		
		if (Archivos.CIFRAS_COBROS_X_CONCEPTOS.getNombreArchivo().equals(forma.getSubOp())) {
			
			List <SqlCifrasConceptos> lista = reportesContabilidadManejador.consultarCifrasCobrosConceptos(periodo, propietario);	
			
			if (lista == null || lista.isEmpty()) {
				throw new ValidationException("msg.rpt.noRegistros");
			}
		
			generadorExcel.generarArchivo(Archivos.CIFRAS_COBROS_X_CONCEPTOS, response, lista);
			
			
		} else if (Archivos.CIFRAS_COBROS_X_CUENTAS.getNombreArchivo().equals(forma.getSubOp())) {

			List <SqlCifrasCuentas> lista = reportesContabilidadManejador.consultarCifrasCobrosCuentas(periodo, propietario);	
			
			if (lista == null || lista.isEmpty()) {
				throw new ValidationException("msg.rpt.noRegistros");
			}
		
			generadorExcel.generarArchivo(Archivos.CIFRAS_COBROS_X_CUENTAS, response, lista);

			
		} else if (Archivos.CIFRAS_COBROS_FALLIDOS.getNombreArchivo().equals(forma.getSubOp())) {

			List <SqlCifrasFallidos> lista = reportesContabilidadManejador.consultarCifrasCobrosFallidos(periodo, propietario);	
			
			if (lista == null || lista.isEmpty()) {
				throw new ValidationException("msg.rpt.noRegistros");
			}
		
			generadorExcel.generarArchivo(Archivos.CIFRAS_COBROS_FALLIDOS, response, lista);

		} else if (Archivos.CIFRAS_COBROS_INT_NO_VENDIDO.getNombreArchivo().equals(forma.getSubOp())) {
			
			List <SqlCifrasNoVendidos> lista = reportesContabilidadManejador.consultarCifrasCobrosNoVendidos(periodo);	
			
			if (lista == null || lista.isEmpty()) {
				throw new ValidationException("msg.rpt.noRegistros");
			}
		
			generadorExcel.generarArchivo(Archivos.CIFRAS_COBROS_INT_NO_VENDIDO, response, lista);
			
		} else if ("CifrasXCuentasDetalle".equals(forma.getSubOp())) {

			List <SqlCifrasCuentasDet> lista = reportesContabilidadManejador.consultarCifrasCobrosCuentasDet(periodo, propietario);	
			
			if (lista == null || lista.isEmpty()) {
				throw new ValidationException("msg.rpt.noRegistros");
			}
		String encabezado="idTipoCartera,idOper,c51400000,c13120200,c13120100,c13533200,c13530300,c13190800," + 
		"c13190500,c13720200,c13720100,c14030002,c14030100,c14040200,c14030200,c13720600,c13720500,c13720800,c13720700";
			generadorExcel.generarArchivoCsv(encabezado, Archivos.CIFRAS_COBROS_X_CUENTAS, response, lista);

			
		}
		
		forma.setForward(null);
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.MenuSiafaAction#obtenerDatosInicilizacionPantalla(finanmadrid.forms.BaseForm, javax.servlet.http.HttpServletRequest)
	 */
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {
		ReporteCifrasContaForm forma = (ReporteCifrasContaForm) form;
		forma.setCmbPeriodo(getCatalogosService().getCatalogoComoClaveDescripcion(CatPeriodosContables.class, "idPeriodo", "periodo", Order.desc("idPeriodo")));
		List<ClaveDescripcion>  listaProps = 
				getCatalogosService().getCatalogoComoClaveDescripcion(FmatfTCatPropietario.class, "idPropietario", "descripcion",Order.asc("idPropietario"));
		
		for (ClaveDescripcion propietario : listaProps) {
			if(propietario.getClave().intValue() > 38) {
				forma.getCmbPropietario().add(propietario);	
			}
		}
	}

	
	public void setReportesContabilidadManejador(ReportesContabilidadService reportesContabilidadManejador) {
		this.reportesContabilidadManejador = reportesContabilidadManejador;
	}
	
}
