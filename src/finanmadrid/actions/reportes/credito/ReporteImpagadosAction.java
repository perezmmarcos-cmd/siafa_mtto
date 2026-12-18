package finanmadrid.actions.reportes.credito;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.fmm.archivos.ArchivoException;

import finanmadrid.actions.MenuSiafaAction;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.reportes.ReportesSiafaForm;
import finanmadrid.persistencia.DAO.VwImpagadosAgrDAO;
import finanmadrid.persistencia.pojo.VwImpagadosAgr;
import finanmadrid.xls.credito.ImpagadosXLS;

/**
 * Controlador de pantalla "Reporte Impagados"
 * 
 * Responsable: Crédito 
 * 
 * @author AMARROQUIN
 *
 */
public class ReporteImpagadosAction extends MenuSiafaAction {

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.MenuSiafaAction#generarArchivo(org.apache.struts.action.ActionMapping, org.apache.struts.action.ActionForm, javax.servlet.http.HttpServletRequest, javax.servlet.http.HttpServletResponse)
	 */
	@Override
	public void generarArchivo(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response)  throws FinanMadridException, ValidationException, ArchivoException {
		ReportesSiafaForm forma = (ReportesSiafaForm) form;
		
		//TODO: Modificar a nueva arquitectura
		VwImpagadosAgrDAO viadao = new VwImpagadosAgrDAO();
		List<VwImpagadosAgr> impagadosList = viadao.findAll();
		
		if (impagadosList == null || impagadosList.isEmpty()) {
			throw new ValidationException("msg.rpt.noRegistros");
		}
		
		ImpagadosXLS xls = new ImpagadosXLS(impagadosList);
		xls.generarExcel(request, response, "", "", "ReporteImpagados");
		
		forma.setForward(null);
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.reportes.ReportesSiafaAction#obtenerDatosInicilizacionPantalla(finanmadrid.forms.reportes.ReportesSiafaForm, javax.servlet.http.HttpServletRequest)
	 */
	@Override
	protected void obtenerDatosInicilizacionPantalla(BaseForm form, HttpServletRequest request) throws FinanMadridException, ValidationException {}

}
